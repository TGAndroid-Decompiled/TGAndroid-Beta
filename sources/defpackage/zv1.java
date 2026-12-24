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
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.telegram.ui.p;
public class zv1 extends e implements tw7, im3, yj6, r42, k02, ap4, vx5, nb4 {
    public static int Sd = 22;
    public static float Td = 1.4f;
    public static int Ud = 10;
    public static Pattern Vd;
    public static Pattern Wd;
    public static Pattern Xd;
    public static final int[] Yd = {xw7.x, xw7.y, xw7.z, xw7.A, xw7.b0, xw7.E0, xw7.v0, xw7.Y0, xw7.g1, xw7.V1, xw7.F, xw7.s, xw7.W, xw7.G0, xw7.H0, xw7.H4, xw7.m3, xw7.x4, xw7.K};
    public static boolean Zd = false;
    public static final Rect ae = new Rect();
    public vx9 A0;
    public boolean A1;
    public in5 A2;
    public boolean A3;
    public boolean A4;
    public fc7 A5;
    public final ArrayList A6;
    public boolean A7;
    public long A8;
    public boolean A9;
    public final hq1 Aa;
    public boolean Ab;
    public int Ac;
    public d7b Ad;
    public yr1 B0;
    public int B1;
    public in5 B2;
    public boolean B3;
    public int B4;
    public ac7 B5;
    public boolean B6;
    public boolean B7;
    public String B8;
    public boolean B9;
    public jc9 Ba;
    public String Bb;
    public int Bc;
    public boolean Bd;
    public as1 C0;
    public int C1;
    public in5 C2;
    public boolean C3;
    public int C4;
    public ac7 C5;
    public int C6;
    public int C7;
    public boolean C8;
    public boolean C9;
    public dg2 Ca;
    public String Cb;
    public CharacterStyle Cc;
    public boolean Cd;
    public bs1 D0;
    public b41 D1;
    public in5 D2;
    public boolean D3;
    public int D4;
    public fc7 D5;
    public int D6;
    public boolean D7;
    public boolean D8;
    public float D9;
    public e9a Da;
    public boolean Db;
    public String Dc;
    public float Dd;
    public mr1 E;
    public iu1 E0;
    public at1 E1;
    public in5 E2;
    public TLRPC.User E3;
    public ym1 E4;
    public ov1 E5;
    public int E6;
    public boolean E7;
    public String E8;
    public float E9;
    public boolean Ea;
    public final an1 Eb;
    public r11 Ec;
    public float Ed;
    public mr1 F;
    public us1 F0;
    public ns1 F1;
    public yd2 F2;
    public TLRPC.Chat F3;
    public final SparseArray F4;
    public boolean F5;
    public boolean F6;
    public boolean F7;
    public String F8;
    public VelocityTracker F9;
    public vg2 Fa;
    public fc7 Fb;
    public boolean Fc;
    public final mn0 Fd;
    public final oj9 G;
    public boolean G0;
    public ks1 G1;
    public int G2;
    public vf9 G3;
    public final ArrayList G4;
    public fc7 G5;
    public final ArrayList G6;
    public int G7;
    public fc7 G8;
    public boolean G9;
    public xv1 Ga;
    public boolean Gb;
    public yz Gc;
    public final mn0 Gd;
    public final oj9 H;
    public ud6 H0;
    public byte H1;
    public int H2;
    public boolean H3;
    public int H4;
    public int H5;
    public final SparseArray[] H6;
    public int H7;
    public fc7 H8;
    public boolean H9;
    public zv1 Ha;
    public boolean Hb;
    public boolean Hc;
    public final mn0 Hd;
    public final wt3 I;
    public TextView I0;
    public boolean I1;
    public in5 I2;
    public boolean I3;
    public boolean I4;
    public fc7 I5;
    public final SparseArray I6;
    public boolean I7;
    public int I8;
    public st1 I9;
    public xv1 Ia;
    public int Ib;
    public boolean Ic;
    public final mn0 Id;
    public final int J;
    public jy0 J0;
    public tl5 J1;
    public in5 J2;
    public String J3;
    public boolean J4;
    public boolean J5;
    public final SparseArray J6;
    public an1 J7;
    public boolean J8;
    public boolean J9;
    public p02 Ja;
    public int Jb;
    public final RectF Jc;
    public final mn0 Jd;
    public final y55 K;
    public RadialProgressView K0;
    public de K1;
    public in5 K2;
    public String K3;
    public int K4;
    public boolean K5;
    public final HashMap K6;
    public String K7;
    public boolean K8;
    public float K9;
    public final ie2 Ka;
    public int Kb;
    public de Kc;
    public final mn0 Kd;
    public final y55 L;
    public int L0;
    public in5 L1;
    public t0d L2;
    public int L3;
    public final ArrayList L4;
    public boolean L5;
    public final SparseArray L6;
    public boolean L7;
    public String L8;
    public is1 L9;
    public TLRPC.TL_channels_sendAsPeers La;
    public boolean Lb;
    public long Lc;
    public final mn0 Ld;
    public sm0 M;
    public int M0;
    public in5 M1;
    public View M2;
    public int M3;
    public final HashMap M4;
    public boolean M5;
    public final kp6 M6;
    public boolean M7;
    public ss1 M8;
    public yd2 M9;
    public TL_account.resolvedBusinessChatLinks Ma;
    public yz0 Mb;
    public final an1 Mc;
    public final kzf Md;
    public sm0 N;
    public int N0;
    public in5 N1;
    public mt1 N2;
    public int N3;
    public fc7 N4;
    public int N5;
    public final ArrayList N6;
    public int N7;
    public yd2 N8;
    public on4 N9;
    public boolean Na;
    public ee4 Nb;
    public int Nc;
    public final Rect Nd;
    public final z55 O;
    public int O0;
    public in5 O1;
    public k91 O2;
    public UndoView O3;
    public int O4;
    public boolean O5;
    public final SparseArray O6;
    public int O7;
    public gy O8;
    public boolean O9;
    public boolean Oa;
    public xcd Ob;
    public boolean Oc;
    public final List Od;
    public sm0 P;
    public int P0;
    public in5 P1;
    public uo8 P2;
    public lt1 P3;
    public int P4;
    public TLRPC.PhotoSize P5;
    public final kp6 P6;
    public int P7;
    public TextureView P8;
    public boolean P9;
    public float Pa;
    public boolean Pb;
    public Pattern Pc;
    public boolean Pd;
    public de Q;
    public Drawable Q0;
    public in5 Q1;
    public boolean Q2;
    public b41 Q3;
    public final ArrayList Q4;
    public TLRPC.PhotoSize Q5;
    public final kp6 Q6;
    public int Q7;
    public boolean Q8;
    public ValueAnimator Q9;
    public final ht0 Qa;
    public int Qb;
    public fc7 Qc;
    public kr8 Qd;
    public boolean R;
    public Drawable R0;
    public yt1 R1;
    public final mf0[] R2;
    public boolean R3;
    public an1 R4;
    public TLObject R5;
    public final int[] R6;
    public int R7;
    private Path R8;
    public ValueAnimator R9;
    public final dt1 Ra;
    public int Rb;
    public cn1 Rc;
    public final Rect Rd;
    public FrameLayout S;
    public Drawable S0;
    public float S1;
    public final yv1[] S2;
    public int S3;
    public boolean S4;
    public int S5;
    public final int[] S6;
    public int S7;
    public final an1 S8;
    public boolean S9;
    public int Sa;
    public boolean Sb;
    public ArrayList Sc;
    public es1 T;
    public boolean T0;
    public TL_stories.TL_premium_boostsStatus T1;
    public final xxa[] T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public int T7;
    public final t55 T8;
    public float T9;
    public int Ta;
    public boolean Tb;
    public final vj2 Tc;
    public ss1 U;
    public int U0;
    public fi1 U1;
    public final nv1[] U2;
    public b64 U3;
    public boolean U4;
    public boolean U5;
    public final int[] U6;
    public int U7;
    public sm0 U8;
    public float U9;
    public ko1 Ua;
    public kp6 Ub;
    public final jw1 Uc;
    public zb2 V;
    public final Set V0;
    public boolean V1;
    public NumberTextView V2;
    public boolean V3;
    public byte V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public boolean V7;
    public Bitmap V8;
    public int V9;
    public boolean Va;
    public kp6 Vb;
    public boolean Vc;
    public View W;
    public final Set W0;
    public yz W1;
    public int W2;
    public fc7 W3;
    public ArrayList W4;
    public TLRPC.PhotoSize W5;
    public final boolean[] W6;
    public int W7;
    public BitmapShader W8;
    public int W9;
    public boolean Wa;
    public boolean Wb;
    public boolean Wc;
    public FrameLayout X;
    public AnimatorSet X0;
    public ImageView X1;
    public final AnimatorSet[] X2;
    public boolean X3;
    public int X4;
    public TLObject X5;
    public final boolean[] X6;
    public boolean X7;
    public Paint X8;
    public float X9;
    public long Xa;
    public boolean Xb;
    public boolean Xc;
    public FrameLayout Y;
    public boolean Y0;
    public hs1 Y1;
    public boolean Y2;
    public fc7 Y3;
    public HashMap Y4;
    public int Y5;
    public boolean Y6;
    public int Y7;
    public Matrix Y8;
    public float Y9;
    public int Ya;
    public boolean Yb;
    public long Yc;
    public final j9d Z;
    public in5 Z0;
    public l51 Z1;
    public ImageView Z2;
    public fc7 Z3;
    public final SparseArray Z4;
    public TLRPC.WebPage Z5;
    public boolean Z6;
    public boolean Z7;
    public Paint Z8;
    public boolean Z9;
    public int Za;
    public Paint Zb;
    public boolean Zc;
    public int a;
    public j02 a0;
    public in5 a1;
    public m7 a2;
    public RadialProgressView a3;
    public kd a4;
    public int a5;
    public ArrayList a6;
    public boolean a7;
    public boolean a8;
    public final Paint a9;
    public boolean aa;
    public xs1 ab;
    public long ac;
    public boolean ad;
    public boolean b;
    public ps1 b0;
    public in5 b1;
    public TextView b2;
    public ImageView b3;
    public cv b4;
    public final int[] b5;
    public String b6;
    public boolean b7;
    public boolean b8;
    public float b9;
    public int ba;
    public zs1 bb;
    public gt1 bc;
    public boolean bd;
    public boolean c;
    public qs1 c0;
    public w02 c1;
    public boolean c2;
    public AnimatorSet c3;
    public tk7 c4;
    public int c5;
    public dx4 c6;
    public int c7;
    public int c8;
    public boolean c9;
    public long ca;
    public boolean cb;
    public boolean cc;
    public boolean cd;
    public boolean d;
    public kd d0;
    public boolean d1;
    public TextView d2;
    public FrameLayout d3;
    public s02 d4;
    public boolean d5;
    public TLRPC.ChatInvite d6;
    public int d7;
    public boolean d8;
    public View d9;
    public float da;
    public float db;
    public boolean dc;
    public boolean dd;
    public TLRPC.Chat e;
    public int e0;
    public ts1 e1;
    public TextView e2;
    public hq1 e3;
    public int e4;
    public int e5;
    public eq1 e6;
    public long e7;
    public fc7 e8;
    public float e9;
    public float ea;
    public int eb;
    public boolean ec;
    public TextView ed;
    public TLRPC.User f;
    public r7 f0;
    public aw1 f1;
    public bt1 f2;
    public TextView f3;
    public TL_account.TL_businessChatLink f4;
    public int f5;
    public final LongSparseIntArray f6;
    public boolean f7;
    public fc7 f8;
    public float f9;
    public TLRPC.Document fa;
    public int fb;
    public ArrayList fc;
    public boolean fd;
    public ht2 g0;
    public FrameLayout g1;
    public TextView g2;
    public TextView g3;
    public String g4;
    public boolean g5;
    public boolean g6;
    public long g7;
    public int g8;
    public Integer g9;
    public boolean ga;
    public b57 gb;
    public ValueAnimator gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public r6 h0;
    public LinearLayout h1;
    public kec h2;
    public ss1 h3;
    public int h4;
    public boolean h5;
    public boolean h6;
    public final ArrayList h7;
    public boolean h8;
    public int h9;
    public boolean ha;
    public ValueAnimator hb;
    public boolean hc;
    public dz hd;
    public r7 i0;
    public yb2 i1;
    public d51 i2;
    public ImageView i3;
    public int i4;
    public AnimatorSet i5;
    public long i6;
    public final Paint i7;
    public boolean i8;
    public boolean i9;
    public long ia;
    public float ib;
    public Boolean ic;
    public int id;
    public r7 j0;
    public im1 j1;
    public ud6 j2;
    public ImageView j3;
    public boolean j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final Paint j7;
    public long j8;
    public AnimatorSet j9;
    public int ja;
    public kt1 jb;
    public boolean jc;
    public TLRPC.DraftMessage jd;
    public t7 k0;
    public dc9 k1;
    public ImageView k2;
    public jo k3;
    public String k4;
    public final SparseIntArray k5;
    public boolean k6;
    public final ColorMatrix k7;
    public String k8;
    public o8 k9;
    public int ka;
    public final tt1 kb;
    public final int[] kc;
    public boolean kd;
    public t7 l0;
    public y51 l1;
    public up0 l2;
    public jo l3;
    public byte[] l4;
    public boolean l5;
    public boolean l6;
    public final db7 l7;
    public Integer l8;
    public boolean l9;
    public int la;
    public final zt1 lb;
    public yd2 lc;
    public ValueAnimator ld;
    public t7 m0;
    public rwc m1;
    public TextView m2;
    public jo m3;
    public String m4;
    public boolean m5;
    public long m6;
    public final eb7 m7;
    public byte[] m8;
    public int m9;
    public int ma;
    public ArrayList mb;
    public yd2 mc;
    public br1 md;
    public boolean n;
    public t7 n0;
    public nu1 n1;
    public js1 n2;
    public gs1 n3;
    public fc7 n4;
    public boolean n5;
    public Long n6;
    public long n7;
    public int n8;
    public int n9;
    public boolean na;
    public final oq1 nb;
    public int nc;
    public boolean nd;
    public ldc o0;
    public ba2 o1;
    public FrameLayout o2;
    public fs1 o3;
    public fc7 o4;
    public boolean o5;
    public int o6;
    public int o7;
    public int o8;
    public c8[] o9;
    public boolean oa;
    public final vq1 ob;
    public boolean oc;
    public int od;
    public r7 p0;
    public final ArrayList p1;
    public js1 p2;
    public im1 p3;
    public boolean p4;
    public boolean p5;
    public final SparseArray[] p6;
    public int p7;
    public yz p8;
    public c8 p9;
    public boolean pa;
    public final lr1 pb;
    public int pc;
    public int pd;
    public t7 q0;
    public sr1 q1;
    public FrameLayout q2;
    public short q3;
    public ArrayList q4;
    public boolean q5;
    public final SparseArray[] q6;
    public final Matrix q7;
    public String q8;
    public final ms1 q9;
    public gb7 qa;
    public final kv1 qb;
    public HashMap qc;
    public int qd;
    public long r;
    public r6 r0;
    public jo r1;
    public TextView r2;
    public r r3;
    public fc7 r4;
    public long r5;
    public final SparseArray[] r6;
    public LinearGradient r7;
    public ze2 r8;
    public ju1 r9;
    public float ra;
    public final an1 rb;
    public an1 rc;
    public int rd;
    public final HashMap s;
    public boolean s0;
    public uo1 s1;
    public po4 s2;
    public View s3;
    public TLRPC.TL_forumTopic s4;
    public boolean s5;
    public boolean s6;
    public int s7;
    public boolean s8;
    public vs1 s9;
    public float sa;
    public final an1 sb;
    public byte sc;
    public int sd;
    public RadialProgressView t0;
    public nrb t1;
    public teb t2;
    public boolean t3;
    public long t4;
    public boolean t5;
    public int t6;
    public int t7;
    public boolean t8;
    public int t9;
    public hf2 ta;
    public boolean tb;
    public de tc;
    public boolean td;
    public r7 u0;
    public r7 u1;
    public in5 u2;
    public boolean u3;
    public int u4;
    public boolean u5;
    public int u6;
    public final Paint u7;
    public TLRPC.ChatFull u8;
    public int u9;
    public Animator ua;
    public boolean ub;
    public int uc;
    public long ud;
    public r7 v0;
    public r7 v1;
    public in5 v2;
    public boolean v3;
    public TLRPC.Chat v4;
    public fc7 v5;
    public int v6;
    public final Matrix v7;
    public TLRPC.UserFull v8;
    public int v9;
    public boolean va;
    public long vb;
    public int vc;
    public TLRPC.TL_messages_discussionMessage vd;
    public final zy w;
    public r7 w0;
    public r7 w1;
    public in5 w2;
    public AnimatorSet w3;
    public boolean w4;
    public fc7 w5;
    public int w6;
    public LinearGradient w7;
    public m39 w8;
    public boolean w9;
    public boolean wa;
    public f10 wb;
    public boolean wc;
    public TLRPC.messages_Messages wd;
    public mr1 x;
    public r7 x0;
    public r7 x1;
    public boolean x2;
    public ValueAnimator x3;
    public boolean x4;
    public ac7 x5;
    public int x6;
    public boolean x7;
    public d39 x8;
    public boolean x9;
    public zv1 xa;
    public b41 xb;
    public boolean xc;
    public boolean xd;
    public mr1 y;
    public ClippingImageView y0;
    public se2 y1;
    public in5 y2;
    public float y3;
    public boolean y4;
    public jc7 y5;
    public int y6;
    public boolean y7;
    public final kp6 y8;
    public ou1 y9;
    public float ya;
    public boolean yb;
    public boolean yc;
    public qv1 yd;
    public wzb z0;
    public v02 z1;
    public boolean z2;
    public boolean z3;
    public boolean z4;
    public te7 z5;
    public int z6;
    public byte z7;
    public String z8;
    public View z9;
    public AnimatorSet za;
    public boolean zb;
    public int zc;
    public jv1 zd;

    public zv1(Bundle bundle) {
        super(bundle);
        sm0 sm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new zy(this, new an1(this, (byte) 5), (byte) 1);
        oj9 oj9Var = new oj9(0, false);
        this.G = oj9Var;
        oj9 oj9Var2 = new oj9(0, false);
        this.H = oj9Var2;
        this.Z = new j9d();
        this.L0 = p0c.Bi;
        this.U0 = -1;
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.W0 = Collections.newSetFromMap(new WeakHashMap());
        this.p1 = new ArrayList();
        this.R2 = new mf0[2];
        this.S2 = new yv1[2];
        this.T2 = new xxa[2];
        this.U2 = new nv1[2];
        this.X2 = new AnimatorSet[2];
        this.Y2 = false;
        this.q3 = (short) 500;
        this.f4 = null;
        this.i4 = -1;
        this.p4 = true;
        this.F4 = new SparseArray();
        this.G4 = new ArrayList();
        this.L4 = new ArrayList();
        this.M4 = new HashMap();
        this.O4 = -1;
        this.P4 = 0;
        this.Q4 = new ArrayList(10);
        this.W4 = new ArrayList();
        this.Y4 = new HashMap();
        this.Z4 = new SparseArray();
        this.b5 = new int[1];
        this.j5 = new SparseIntArray();
        this.k5 = new SparseIntArray();
        this.s5 = true;
        this.u5 = true;
        this.J5 = true;
        this.M5 = true;
        this.f6 = new LongSparseIntArray();
        this.o6 = 1;
        this.p6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.q6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.r6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.A6 = new ArrayList();
        this.B6 = true;
        this.D6 = Integer.MIN_VALUE;
        this.G6 = new ArrayList();
        this.H6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.I6 = new SparseArray();
        this.J6 = new SparseArray();
        this.K6 = new HashMap();
        this.L6 = new SparseArray();
        this.M6 = new kp6();
        this.N6 = new ArrayList();
        this.O6 = new SparseArray();
        this.P6 = new kp6();
        this.Q6 = new kp6();
        this.R6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.S6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.T6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.U6 = new int[2];
        this.V6 = new boolean[2];
        this.W6 = new boolean[2];
        this.X6 = new boolean[]{true, true};
        this.Z6 = true;
        this.a7 = true;
        this.d7 = 0;
        this.h7 = new ArrayList();
        this.i7 = new Paint(1);
        this.j7 = new Paint(1);
        this.k7 = new ColorMatrix();
        this.l7 = new db7();
        this.m7 = new eb7(0, false, false, new zd(this, (byte) 2));
        this.q7 = new Matrix();
        Paint paint = new Paint(1);
        this.u7 = paint;
        this.v7 = new Matrix();
        this.G7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.S7 = Integer.MAX_VALUE;
        this.T7 = -1;
        this.b8 = true;
        this.g8 = Integer.MAX_VALUE;
        this.n8 = -1;
        this.o8 = -10000;
        this.y8 = new kp6();
        this.S8 = new an1(this, (byte) 6);
        t55 t55Var = new t55();
        this.T8 = t55Var;
        this.U8 = new sm0(t55Var, t55Var, t55Var);
        this.a9 = new Paint(1);
        this.b9 = 0.0f;
        this.e9 = 1.0f;
        this.f9 = 0.0f;
        this.l9 = true;
        this.q9 = new ms1(this);
        this.O9 = true;
        this.Aa = new hq1(this, (byte) 1);
        this.Ka = new ie2(this);
        this.Qa = new ht0(this, (byte) 2);
        this.Ra = new dt1(this);
        this.Ta = -1;
        this.kb = new tt1(this);
        this.lb = new zt1(this);
        this.nb = new oq1(this);
        this.ob = new vq1(this);
        this.pb = new lr1(this);
        this.qb = new kv1(this);
        this.rb = new an1(this, (byte) 13);
        this.sb = new an1(this, (byte) 17);
        this.Eb = new an1(this, (byte) 18);
        this.Jb = Integer.MIN_VALUE;
        this.kc = new int[2];
        this.Jc = new RectF();
        this.Mc = new an1(this, (byte) 19);
        this.Tc = new vj2((byte) 10);
        this.Uc = new Object();
        this.nd = false;
        a73 a73Var = a73.h;
        this.Fd = new mn0(0, this, a73Var, 320L, false);
        this.Gd = new mn0(1, this, a73Var, 520L, false);
        this.Hd = new mn0(2, this, a73Var, 520L, false);
        this.Id = new mn0(3, this, a73Var, 320L, false);
        this.Jd = new mn0(4, this, a73Var, 320L, false);
        this.Kd = new mn0(5, this, a73Var, 320L, false);
        this.Ld = new mn0(6, this, a73Var, 320L, false);
        this.Md = new kzf(new an1(this, (byte) 23));
        Rect rect = new Rect();
        this.Nd = rect;
        this.Od = Collections.singletonList(rect);
        this.Rd = new Rect();
        ?? obj = new Object();
        this.O = obj;
        if (Build.VERSION.SDK_INT >= 31 && hqa.f()) {
            wt3 wt3Var = new wt3(false);
            this.I = wt3Var;
            this.J = Math.max(0, bm.M(48.0f) - Math.min(bm.n, bm.m));
            y55 y55Var = new y55(obj);
            this.L = y55Var;
            y55Var.d = wt3Var;
            y55Var.e = -3;
            y55Var.f = obj;
            sm0 sm0Var2 = new sm0(y55Var, y55Var, y55Var);
            this.N = sm0Var2;
            sm0Var2.k = true;
            if (nf6.e(262144)) {
                y55 y55Var2 = new y55(obj);
                this.K = y55Var2;
                y55Var2.d = wt3Var;
                y55Var2.e = -2;
                y55Var2.f = obj;
                sm0Var = new sm0(y55Var2, y55Var2, y55Var2);
                this.M = sm0Var;
                sm0Var.k = true;
            } else {
                this.K = null;
                sm0Var = this.N;
                this.M = sm0Var;
            }
        } else {
            this.I = null;
            this.J = 0;
            this.K = null;
            this.L = null;
            sm0Var = new sm0(obj, obj, obj);
            this.M = sm0Var;
            this.N = new sm0(obj, obj, obj);
        }
        sm0 sm0Var3 = new sm0(obj, obj, obj);
        this.P = sm0Var3;
        sm0Var3.g = oj9Var;
        sm0Var.g = oj9Var;
        this.N.g = oj9Var;
        this.U8.g = new oj9(0, false);
        this.P.f = oj9Var2;
        this.M.f = oj9Var2;
        this.N.f = oj9Var2;
        this.U8.f = oj9Var2;
    }

    public static void D6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, wi6.M0(2131746032, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, wi6.M0(2131744743, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131748759, null));
        spannableStringBuilder2.setSpan(new vkc(bm.r1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(wi6.M0(2131748012, null));
            spannableStringBuilder3.setSpan(new vkc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || bm.Z0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(wi6.M0(2131743914, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new hzb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(wi6.M0(2131743366, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new hzb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, wi6.M0(2131751700, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, wi6.M0(2131750541, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, wi6.M0(2131745929, null));
    }

    public static int F2(zv1 zv1Var) {
        return zv1Var.currentAccount;
    }

    public static Integer J6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message N5(TLRPC.Message message) {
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

    public static void Pb(float f, int i, View view) {
        fc7 fc7Var;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.ub = i;
            if (yd2Var.tb != f) {
                yd2Var.tb = f;
                if (!yd2Var.L5.isEmpty() || (yd2Var.p2() && (fc7Var = yd2Var.T5) != null && fc7Var.b6())) {
                    yd2Var.invalidate();
                }
            }
        } else if (view instanceof im1) {
            ((im1) view).g0(f, i);
        } else if (view instanceof cd2) {
            cd2 cd2Var = (cd2) view;
            if (cd2Var.e != f) {
                cd2Var.invalidate();
            }
            cd2Var.e = f;
            cd2Var.f = i;
        } else if (view instanceof hoc) {
            hoc hocVar = (hoc) view;
            if (Math.abs(hocVar.O - f) > 0.01f || i != hocVar.P) {
                hocVar.invalidate();
            }
            hocVar.P = i;
            hocVar.O = f;
        } else if (view instanceof vp0) {
            vp0 vp0Var = (vp0) view;
            vp0Var.d = i;
            vp0Var.e = f;
        }
    }

    public static boolean Q7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList U5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            oia oiaVar = (oia) arrayList.get(i);
            String str = oiaVar.c;
            if (str == null) {
                if (oiaVar.a != null) {
                    try {
                        File r0 = bm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(oiaVar.a);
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
                        zf4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair P0 = bm.P0(str2);
                xv6 xv6Var = new xv6(0, str2, ((Integer) P0.first).intValue(), oiaVar.o, 0, 0);
                xv6Var.m(P0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    xv6Var.a = charSequence;
                }
                arrayList2.add(xv6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence V6(fc7 fc7Var, ac7 ac7Var, int[] iArr) {
        if (fc7Var != null) {
            String G1 = pk7.u1(fc7Var.K1).G1(fc7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(G1)) {
                return G1;
            }
            if (fc7Var.d5() && !tfc.o(fc7Var)) {
                return fc7Var.m2();
            }
            CharSequence charSequence = fc7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (ac7Var != null) {
                ArrayList arrayList = ac7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    fc7 fc7Var2 = (fc7) arrayList.get(i);
                    CharSequence charSequence3 = fc7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = fc7Var2.i1();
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

    public static SpannableStringBuilder X6(long j, fc7 fc7Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long d1 = fc7Var.d1();
            int i = fc7Var.K1;
            if (j != d1) {
                int i2 = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(d1));
                    if (Z1 != null) {
                        spannableStringBuilder.append((CharSequence) yx2.m(0, Z1.first_name, Z1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = pk7.u1(i).M0(Long.valueOf(-d1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String G1 = pk7.u1(fc7Var.K1).G1(fc7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(G1)) {
            spannableStringBuilder.append((CharSequence) G1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = fc7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(fc7Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Y5(Activity activity, k0c k0cVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(bm.M(48.0f));
        frameLayout.setPadding(bm.M(14.0f), bm.M(4.0f), bm.M(14.0f), bm.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(acVar, p0c.y8, k0cVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(bm.M(170.0f));
        acVar.setText(charSequence);
        if (wi6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, o6f.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static boolean Y7(int i, ArrayList arrayList) {
        int i2;
        int i3;
        if (i >= 0 && (i2 = i + 1) < arrayList.size()) {
            fc7 fc7Var = (fc7) arrayList.get(i);
            fc7 fc7Var2 = (fc7) arrayList.get(i2);
            if (!fc7Var.W2() || (fc7Var.g1() != 0 && fc7Var.g1() == fc7Var2.g1())) {
                long k7 = k7((fc7) arrayList.get(i));
                if (Math.abs(k7 - k7((fc7) arrayList.get(i2))) < 2) {
                    int i4 = 0;
                    while (i4 < 60 && (i3 = i2 + 1) < arrayList.size()) {
                        fc7 fc7Var3 = (fc7) arrayList.get(i3);
                        fc7 fc7Var4 = (fc7) arrayList.get(i2);
                        if (fc7Var3 == null || fc7Var4 == null || fc7Var3.l0 || fc7Var4.l0 || (fc7Var3.k instanceof TLRPC.TL_messageService) || (fc7Var4.k instanceof TLRPC.TL_messageService) || fc7Var3.Y3() != fc7Var4.Y3() || fc7Var3.V1() != fc7Var4.V1() || Math.abs(k7(fc7Var4) - k7(fc7Var3)) >= 2) {
                            break;
                        }
                        i4++;
                        i2 = i3;
                    }
                    long k72 = k7((fc7) arrayList.get(i2));
                    for (int i5 = i2 - 1; i5 > i; i5--) {
                        long k73 = k7((fc7) arrayList.get(i5));
                        if (k73 - k72 >= 5) {
                            k72 = k73;
                        }
                    }
                    if (k7 - k72 < 5) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static zv1 ea(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new zv1(bundle);
    }

    public static zv1 fa(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new zv1(bundle);
    }

    public static long k7(fc7 fc7Var) {
        long j;
        return (fc7Var.k.date + (TimeZone.getDefault().getOffset(1000 * j) / 1000)) / 60;
    }

    public static int x2(zv1 zv1Var) {
        return zv1Var.currentAccount;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void A4() {
        if (getParentLayout() == null) {
            return;
        }
        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.m6, this.Za, this.Ya);
    }

    public final void A5() {
        int i;
        float f = this.Ld.e;
        tl5 tl5Var = this.J1;
        int i2 = 8;
        if (tl5Var != null) {
            tl5Var.setAlpha(f);
            tl5 tl5Var2 = this.J1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            tl5Var2.setVisibility(i);
        }
        cv cvVar = this.b4;
        if (cvVar != null) {
            float f2 = 1.0f - f;
            cvVar.setAlpha(f2);
            cv cvVar2 = this.b4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            cvVar2.setVisibility(i2);
        }
    }

    public final void A6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        fc7 fc7Var = this.I5;
        if (fc7Var != null && (message = fc7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void A7() {
        if (getUserConfig().p()) {
            j41.b0(this).c(wi6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            Za(this.w5);
            bb(this.w5);
            return;
        }
        showDialog(new lv8((e) this, 3, true));
    }

    public final void A8(int i) {
        this.actionBar.setSubtitle(wi6.G(i, "messages", new Object[0]));
    }

    public final void A9(CharSequence charSequence, pk7 pk7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        elc[] elcVarArr;
        if (this.Y5 != 0) {
            getConnectionsManager().cancelRequest(this.Y5, true);
            this.Y5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = bm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (elcVarArr = (elc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), elc.class)) != null && elcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (elc elcVar : elcVarArr) {
                    arrayList.add(elcVar.getURL());
                }
            }
            if (arrayList != null && this.a6 != null && arrayList.size() == this.a6.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.a6.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.a6 = arrayList;
        } catch (Exception e) {
            zf4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                bm.g3(new ko1(this, (byte) 7));
                return;
            }
        }
        if (arrayList == null) {
            bm.g3(new ko1(this, (byte) 6));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && pk7Var.B2 == 2) {
            bm.g3(new ln1(this, pk7Var, charSequence, z));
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
        TLRPC.WebPage webPage = this.Z5;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.pc + 1;
            this.pc = i2;
            vo1 vo1Var = new vo1(this, i2, tLMethod_messages_getWebPagePreview, (byte) 0);
            HashMap hashMap = this.qc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.qc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(tLMethod_messages_getWebPagePreview.message);
            if (webPage2 != null) {
                vo1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, tLMethod_messages_getWebPagePreview, vo1Var, (byte) 6);
            if (this.Y5 != 0) {
                getConnectionsManager().cancelRequest(this.Y5, true);
            }
            this.Y5 = getConnectionsManager().sendRequestTyped(tLMethod_messages_getWebPagePreview, new tc((byte) 0), new xg2(this, pVar, (byte) 5));
            getConnectionsManager().bindRequestToGuid(this.Y5, this.classGuid);
        }
    }

    public final void Aa(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        in5 in5Var = this.L1;
        if (in5Var != null && in5Var.W) {
            in5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        in5 in5Var2 = this.M1;
        if (in5Var2 != null && in5Var2.W) {
            in5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.h3(new mm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Kd.a(true, true);
            t7 t7Var2 = this.k0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.h0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ht2 ht2Var = this.g0;
            if (ht2Var != null) {
                ht2Var.b(false);
            }
            if ((this.t4 == 0 || (i2 = this.h4) == 3 || i2 == 8) && (t7Var = this.l0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.q0;
            if (t7Var3 != null && this.oa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.r0;
            if (r6Var2 != null && this.pa) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.m0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.s0 = true;
            sd(0, 0, -1);
            Sc(false);
        }
        if ((this.t4 == 0 || this.y4 || (i = this.h4) == 3 || i == 8) && !moc.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l5 = z2;
            t7 t7Var6 = this.l0;
            if (t7Var6 != null) {
                t7Var6.G(z2);
            }
        }
        t7 t7Var7 = this.l0;
        if (t7Var7 != null) {
            t7Var7.P(str, false);
        }
        uz6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.J3 = str2;
        mediaDataController.b2(str2, this.m6, this.e7, this.classGuid, 0, this.t4, false, this.E3, this.F3, !TextUtils.isEmpty(str), this.G3);
        ld(0, true);
    }

    public final void Ab(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (q5()) {
            if (!TextUtils.isEmpty(str)) {
                nia b = nia.b(str, this.m6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = W6();
                b.Q = j;
                b.L = z2;
                b.S = 0L;
                b.T = i7();
                b.V = this.z5;
                pia.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                nia g = nia.g((TLRPC.User) obj, this.m6, null, null, null, null, z, i, 0);
                g.K = W6();
                g.Q = j2;
                g.L = z2;
                g.S = 0L;
                g.T = i7();
                g.V = this.z5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            D4();
        }
    }

    public final void Ac(fc7 fc7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().F2(fc7.E0(fc7Var.k))) {
            TLRPC.Message message = fc7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = fc7Var.C2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = fc7Var.v;
                    if (fc7Var.C2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = fc7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && hqa.H <= 2 && !this.J9 && this.K9 <= this.b0.getTop() - bm.M(60.0f)) {
                    this.J9 = true;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    int i = hqa.H + 1;
                    hqa.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.I9 == null) {
                        st1 st1Var = new st1(this, this.Ia, getParentActivity());
                        this.I9 = st1Var;
                        this.n1.addView(st1Var, o6f.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.I9.c();
                }
            }
        }
    }

    public final void Ad(boolean z, boolean z2) {
        boolean z3;
        fc7 fc7Var;
        v2d v2dVar;
        if (this.fragmentView != null && !this.J5) {
            int childCount = this.B0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.B0.getChildAt(i);
                    if (childAt instanceof im1) {
                        im1 im1Var = (im1) childAt;
                        fc7 messageObject = im1Var.getMessageObject();
                        if (this.g8 != Integer.MAX_VALUE && messageObject != null && messageObject.i1() == this.g8 && (im1Var instanceof li2)) {
                            li2 li2Var = (li2) im1Var;
                            if (li2Var.l0()) {
                                x2d x2dVar = li2Var.E0;
                                if (!x2dVar.h0 && (x2dVar.e0 == 0 || (v2dVar = x2dVar.d0) == null || v2dVar.c())) {
                                    x2dVar.n();
                                    v2d v2dVar2 = x2dVar.d0;
                                    v2dVar2.v = 600L;
                                    v2dVar2.b = -1L;
                                    v2dVar2.c = -1L;
                                    x2dVar.e0 = SystemClock.elapsedRealtime();
                                    x2dVar.f0 = false;
                                    x2dVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        fc7 messageObject2 = yd2Var.getMessageObject();
                        if (this.M8 != null && ((messageObject2.q4() || fc7.V4(messageObject2.k)) && !messageObject2.d5() && MediaController.y().H(messageObject2))) {
                            ImageReceiver photoImage = yd2Var.getPhotoImage();
                            this.M8.setTranslationX(yd2Var.getX() + photoImage.L0);
                            this.M8.setTranslationY((this.B0.getY() + ((yd2Var.getY() + yd2Var.getPaddingTop()) + photoImage.M0)) - this.M8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.M8.getLayoutParams();
                            boolean q4 = messageObject2.q4();
                            ss1 ss1Var = this.M8;
                            if (q4) {
                                ss1Var.setTag(2131296593, null);
                                if (layoutParams.width != bm.f3(d8(), R7()) || layoutParams.height != bm.f3(d8(), R7())) {
                                    int f3 = bm.f3(d8(), R7());
                                    layoutParams.height = f3;
                                    layoutParams.width = f3;
                                    this.O8.setResizeMode(0);
                                    this.M8.setLayoutParams(layoutParams);
                                }
                                float f32 = (bm.f3(d8(), R7()) + (bm.x << 1)) / bm.f3(d8(), R7());
                                float f33 = yd2Var.getPhotoImage().N0 / bm.f3(d8(), R7());
                                if (this.M8.getScaleX() != f33) {
                                    this.M8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.M8.setPivotX(0.0f);
                                this.M8.setPivotY(0.0f);
                                this.M8.setScaleX(f33);
                                this.M8.setScaleY(f33);
                                this.P8.setScaleX(f32);
                                this.P8.setScaleY(f32);
                            } else {
                                ss1Var.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.N0 || layoutParams.height != photoImage.O0) {
                                    this.O8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.N0;
                                    layoutParams.height = (int) photoImage.O0;
                                    this.M8.setLayoutParams(layoutParams);
                                }
                                this.P8.setScaleX(1.0f);
                                this.P8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.M8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.M8 != null && (fc7Var = MediaController.y().v0) != null && fc7Var.T == 0) {
                if (!z3) {
                    if (this.C3 && fc7.V4(fc7Var.k)) {
                        MediaController.y().l(true, true, false, false);
                        return;
                    }
                    this.M8.setTranslationY((-bm.f3(d8(), R7())) - 100);
                    this.fragmentView.invalidate();
                    if (fc7Var.q4() || fc7.V4(fc7Var.k)) {
                        if (!this.C3 && MediaController.y().I0 == null) {
                            if (z2) {
                                k(fc7Var.i1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.y().i0(false);
                        return;
                    }
                    return;
                }
                MediaController.y().i0(true);
                if (!fc7Var.q4() && !this.Q8) {
                    this.B0.invalidate();
                }
            }
        }
    }

    public final void B4(fc7 fc7Var, boolean z) {
        C4(fc7Var, z, true);
    }

    public final void B5() {
        if (this.n1 == null) {
            return;
        }
        this.Dd = J4(false);
        this.Ed = J4(true);
        this.V.setInputBubbleHeight(this.Dd);
        jd();
        Rc();
        x5();
        u5();
        z5();
        y5();
    }

    public final ldc B6() {
        long c;
        boolean z;
        if (this.o0 == null && getParentActivity() != null && this.n1 != null) {
            ldc ldcVar = new ldc(getParentActivity(), this.currentAccount, a(), this.Ia, new et1(this));
            this.o0 = ldcVar;
            this.n1.addView(ldcVar, o6f.c(-1.0f, -1));
        }
        ldc ldcVar2 = this.o0;
        if (ldcVar2 != null) {
            if (b8()) {
                c = d7();
            } else {
                c = c();
            }
            ldcVar2.setCurrentTopic(c);
            ldc ldcVar3 = this.o0;
            if (this.k0 != null) {
                z = true;
            } else {
                z = false;
            }
            ldcVar3.setMenuAvailable(z);
        }
        return this.o0;
    }

    public final void B7(boolean z) {
        dc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void B8(int i) {
        if (i != 0) {
            bm.g3(new zm1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(wi6.M0(2131747789, null));
        }
    }

    public final void B9(int i, fc7 fc7Var) {
        if (i == 1) {
            TLMethod_contacts_acceptContact tLMethod_contacts_acceptContact = new TLMethod_contacts_acceptContact();
            tLMethod_contacts_acceptContact.id = getMessagesController().s1(this.f);
            getConnectionsManager().sendRequest(tLMethod_contacts_acceptContact, new bo1(this, (byte) 2));
            return;
        }
        nia g = nia.g(getUserConfig().f(), this.m6, fc7Var, this.n4, null, null, true, 0, 0);
        g.K = W6();
        pia.B(this.currentAccount).q0(g);
        if (this.h4 == 0) {
            ca(false);
        }
        B7(false);
    }

    public final void Ba(TLRPC.User user) {
        boolean z;
        in5 in5Var = this.L1;
        if (in5Var != null && in5Var.W) {
            in5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        in5 in5Var2 = this.M1;
        if (in5Var2 != null && in5Var2.W) {
            in5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.h3(new no1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Kd.a(true, true);
            t7 t7Var = this.k0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.h0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ht2 ht2Var = this.g0;
            if (ht2Var != null) {
                ht2Var.b(false);
            }
            t7 t7Var2 = this.l0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.q0;
            if (t7Var3 != null && this.oa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.r0;
            if (r6Var2 != null && this.pa) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.m0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.s0 = true;
            sd(0, 0, -1);
            Sc(false);
            ImageView imageView = this.i3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.j3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.l0;
        if (t7Var6 != null) {
            this.nd = true;
            this.l5 = false;
            t7Var6.G(false);
            this.nd = false;
        }
        ub(null, user);
        ld(0, true);
    }

    public final void Bb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                xv6 xv6Var = (xv6) obj;
                ?? obj2 = new Object();
                if (!xv6Var.b && (str2 = xv6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = xv6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = xv6Var.c;
                obj2.f = xv6Var.g;
                obj2.p = xv6Var.d();
                obj2.o = xv6Var.b;
                obj2.q = xv6Var.i();
                obj2.z = xv6Var.m;
                obj2.A = xv6Var.P;
                CharSequence charSequence = xv6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = xv6Var.n;
                obj2.j = xv6Var.r;
                obj2.h = xv6Var.x;
                obj2.k = xv6Var.s;
                obj2.r = xv6Var.L;
                obj2.x = xv6Var.c();
                arrayList2.add(obj2);
                xv6Var.e();
            }
            E6(((oia) arrayList2.get(0)).d, ((oia) arrayList2.get(0)).i);
            pia.W(getAccountInstance(), arrayList2, this.m6, this.G5, this.n4, null, this.E5, z2, true, null, null, z, i, 0, ((oia) arrayList2.get(0)).t, null, W6(), 0L, false, 0L, i7(), this.z5, null, false);
            D4();
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.i4;
            if (i4 == -1) {
                this.i4 = 0;
            } else {
                i2 = i4;
            }
            this.i4 = arrayList.size() + i2;
            rd(true);
        }
    }

    public final void Bc(boolean z, boolean z2) {
        ps1 ps1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.I2 != null) && this.h4 == 0 && (ps1Var = this.b0) != null && ps1Var.getAudioVideoButtonContainer() != null && this.b0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                in5 in5Var = this.I2;
                if (in5Var == null) {
                    int indexOfChild = this.n1.indexOfChild(this.V);
                    if (indexOfChild != -1) {
                        in5Var = w4(310.0f, 3, indexOfChild + 1, false);
                        this.I2 = in5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    in5Var.f(true);
                    return;
                }
                if (this.b0.T2) {
                    if (z2) {
                        i = 2131748962;
                    } else {
                        i = 2131748964;
                    }
                    in5Var.u(wi6.M0(i, null));
                } else {
                    in5Var.u(wi6.M0(2131748963, null));
                }
                this.I2.z(this.b0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Bd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Bd(boolean):void");
    }

    public final void C4(defpackage.fc7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.C4(fc7, boolean, boolean):void");
    }

    public final void C5() {
        int i;
        zv1 zv1Var = this.Ha;
        if (zv1Var != null) {
            zv1Var.C5();
        }
        int M = bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m + ((int) q7(bm.M(7.0f)));
        at1 at1Var = this.E1;
        if (at1Var != null) {
            i = bm.M(at1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int M2 = bm.M(T6() * 43.0f) + M + i;
        int M3 = bm.M(60.0f) + ((int) this.w.d());
        cv cvVar = this.b4;
        if (cvVar != null) {
            cvVar.setPadding(0, M2, 0, M3);
        }
        tl5 tl5Var = this.J1;
        if (tl5Var != null) {
            tl5Var.e.setPadding(0, M2, 0, M3);
            tl5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        kd kdVar = this.a4;
        if (kdVar != null) {
            j02 j02Var = (j02) kdVar.b;
            j02Var.setFadeZoneTop(M2);
            j02Var.setFadeZoneBottom(M3);
        }
        po4 po4Var = this.s2;
        if (po4Var != null) {
            po4Var.setTranslationY(M2);
        }
        teb tebVar = this.t2;
        if (tebVar != null) {
            tebVar.a.setTranslationY(((M2 - M3) / 2.0f) + bm.M(32.0f));
        }
    }

    public final void C6() {
        hc7 hc7Var;
        te7 te7Var = this.z5;
        if (te7Var != null) {
            hc(te7Var);
            return;
        }
        TLRPC.WebPage webPage = this.Z5;
        if (webPage != null) {
            ic(true, webPage, false);
            return;
        }
        ov1 ov1Var = this.E5;
        fc7 fc7Var = this.G5;
        if (ov1Var != null) {
            gc(fc7Var, ov1Var);
        } else if (fc7Var != null && fc7Var != this.n4) {
            fc(fc7Var);
        } else {
            jc7 jc7Var = this.y5;
            if (jc7Var != null && (hc7Var = jc7Var.b) != null) {
                ec(hc7Var.e);
                return;
            }
            fc7 fc7Var2 = this.I5;
            if (fc7Var2 != null) {
                cc(true, null, fc7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                ic(false, null, true);
            }
        }
    }

    public final void C7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.v3) {
                this.n3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.w3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.w3.playTogether(ObjectAnimator.ofFloat(this.n3, View.ALPHA, 0.0f));
                    this.w3.addListener(new gq1(this, (byte) 6));
                    this.w3.setStartDelay(this.q3);
                    this.w3.start();
                } else {
                    AnimatorSet animatorSet2 = this.w3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.w3 = null;
                    }
                    this.n3.setAlpha(0.0f);
                }
                this.q3 = (short) 500;
            }
        }
    }

    public final void C8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
                tLMethod_messages_getHistory.peer = getMessagesController().l1(this.m6);
                tLMethod_messages_getHistory.offset_date = this.Q7 + 86400;
                tLMethod_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new km(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(wi6.M0(2131747789, null));
        }
    }

    public final void C9() {
        this.Fa = null;
        this.B0.setOnInterceptTouchListener(null);
        Ib(this.n1, true);
        hh2.e(this.currentAccount).a.clear();
    }

    public final void Ca(g16 g16Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) g16Var.H;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new vj2(this, g16Var, false, (byte) 14), getResourceProvider());
        se2Var.e(this.m6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(se2Var.f);
        g16Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final bh2 Cb(fc7 fc7Var) {
        if (fc7Var != null && !fc7Var.X3() && fc7Var.u4() && fc7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(fc7Var.i1(), this.m6);
            fc7Var.I0 = true;
            if (fc7Var.Y3() || (!fc7Var.p4() && !fc7Var.c5())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(fc7Var);
                gd(arrayList, true);
            }
            return new bh2(this, T, fc7Var, (byte) 14);
        }
        return null;
    }

    public final boolean Cc(fc7 fc7Var) {
        if (this.h4 == 0 && fc7Var != null && fc7Var.l5()) {
            return true;
        }
        return false;
    }

    public final void Cd() {
        Dd(false);
    }

    @Override
    public final oya D() {
        return this.n1;
    }

    public final void D4() {
        this.z5 = null;
        if (this.t4 == 0 || this.y4) {
            if (this.y4) {
                this.G5 = this.n4;
            } else {
                this.G5 = null;
            }
            this.E5 = null;
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.Y1(null, null, null);
            }
        }
        B7(false);
        if (this.h4 == 0) {
            getMediaDataController().G(this.m6, this.t4, true);
        }
    }

    public final void D5() {
        int i;
        float f = (1.0f - this.Jd.e) * (1.0f - this.Hd.e);
        this.z1.setTranslationX((1.0f - f) * bm.M(80.0f));
        this.z1.setAlpha(f);
        v02 v02Var = this.z1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        v02Var.setVisibility(i);
    }

    public final void D7(boolean z) {
        if (this.o3.getTag() != null && !this.u3) {
            if (!this.A3 || this.v3) {
                this.o3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y3, 0.0f);
                    this.x3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.x3.addUpdateListener(new vm1(this, (byte) 0));
                    this.x3.addListener(new gq1(this, (byte) 8));
                    this.x3.setStartDelay(this.q3);
                    this.x3.start();
                } else {
                    ValueAnimator valueAnimator = this.x3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.x3 = null;
                    }
                    this.y3 = 0.0f;
                    Yc();
                }
                this.q3 = (short) 500;
            }
        }
    }

    public final qe2 D8(Context context) {
        se2 se2Var = new se2(context, this.currentAccount, this.k0.getPopupLayout().getSwipeBack(), false, new ur1(this), getResourceProvider());
        this.y1 = se2Var;
        se2Var.e(this.m6, c(), null);
        return this.y1.f;
    }

    public final void D9() {
        TLRPC.ChatFull chatFull = this.u8;
        if (chatFull != null && !this.J5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = l21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    km1 km1Var = new km1(this, (byte) 13);
                    km1 km1Var2 = new km1(this, (byte) 14);
                    Pattern pattern = dk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String z2 = bm.z2(null, 2131624040);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new sj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(usb.e(bm.M(320.0f), bm.M(127.17949f), z2)));
                    frameLayout.addView(view, o6f.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    de deVar = alertDialog$Builder.a;
                    deVar.W = frameLayout;
                    deVar.M0 = 0.3974359f;
                    deVar.S = wi6.M0(2131749253, null);
                    deVar.U = bm.W2(wi6.M0(2131749254, null));
                    alertDialog$Builder.j(wi6.M0(2131749255, null), km1Var);
                    alertDialog$Builder.g(wi6.M0(2131752564, null), km1Var2);
                    showDialog(deVar);
                }
            }
        }
    }

    public final void Da(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.q1.e(true, false);
            } else if (getMessagesController().p2(j)) {
                showDialog(new gr2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new zv1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.q1.e(true, false);
                return;
            }
            e f0 = vs0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = j47.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.m6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.L3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final kn1 Db(fc7 fc7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (fc7Var != null && !fc7Var.X3() && fc7Var.u4()) {
            TLRPC.Message message = fc7Var.k;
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
                        getMessagesController().z3(this.m6, i2, fc7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().A3(this.m6, fc7Var.i1(), null, i2, 0L, z2);
                    return null;
                }
                return new kn1(this, fc7Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Dc(float f) {
        View view = this.z9;
        if (view instanceof yd2) {
            ((yd2) view).setSlidingOffset(f);
        } else if (view instanceof li2) {
            ((li2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Dd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        xv1 xv1Var;
        if (this.q1 != null) {
            int i = this.h4;
            if (i == 0 || i == 8) {
                boolean r2 = getMessagesController().r2(this.m6, c(), null);
                if (z) {
                    r2 = !r2;
                }
                this.S0 = null;
                if (!bf2.e0(this.currentAccount, this.e) && !bf2.f0(this.currentAccount, this.f)) {
                    if (!moc.B(this.f) && ((!i8() || this.y4) && r2)) {
                        if (R7() && (xv1Var = this.Ia) != null && xv1Var.a()) {
                            mutate = getParentActivity().getResources().getDrawable(2131231634).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(p0c.v8), PorterDuff.Mode.SRC_IN));
                        } else {
                            mutate = getThemedDrawable("drawableMuteIcon");
                        }
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231954).mutate();
                    int i2 = p0c.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.S0 = mutate;
                    this.P0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.q1.c(qi3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !moc.D(user)) {
                            drawable = this.q1.c(qi3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.q1.j(drawable, mutate);
                if (!z && (r7Var = this.u1) != null) {
                    byte b = r7Var.m;
                    if (r2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.u1.d(wi6.M0(2131743326, null));
                        this.u1.b(2131232270);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean s2 = getMessagesController().s2(this.m6, c());
                        r7 r7Var2 = this.u1;
                        if (s2) {
                            r7Var2.d(wi6.M0(2131747976, null));
                            this.u1.b(2131232426);
                        } else {
                            r7Var2.d(wi6.M0(2131747976, null));
                            this.u1.b(2131232380);
                        }
                    }
                }
                se2 se2Var = this.y1;
                if (se2Var != null) {
                    se2Var.e(this.m6, c(), null);
                }
            }
        }
    }

    @Override
    public final List E() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (bf2.T(this.e)) {
            arrayList.add(new zo4(wi6.M0(2131751568, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = wi6.M0(2131751565, null);
                } else {
                    M0 = wi6.M0(2131751566, null);
                }
            } else {
                M0 = wi6.M0(2131751567, null);
            }
            arrayList.add(new zo4(wi6.a0(null, null, 2131751564, M0), new ko1(this, (byte) 8)));
            arrayList.add(new zo4(wi6.M0(2131751563, null), new ko1(this, (byte) 9)));
        }
        if (this.f == null) {
            arrayList.add(new zo4(wi6.M0(2131751573, null)));
            arrayList.add(new zo4(wi6.M0(2131751572, null), 0.0f, 255.0f, new pn("", (byte) 6)));
            arrayList.add(new zo4(wi6.M0(2131751571, null), 1.0f, 10.0f, new c30(this)));
        }
        return arrayList;
    }

    public final void E4(fc7 fc7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        if (fc7Var.D == 3) {
            deVar.U = wi6.M0(2131747775, null);
        } else {
            deVar.U = wi6.a0("NoHandleAppInstalled", null, 2131747802, fc7Var.I0().mime_type);
        }
        showDialog(deVar);
    }

    public final void E5() {
        zv1 zv1Var = this.Ha;
        if (zv1Var != null) {
            zv1Var.E5();
        }
        float f = 0.0f;
        if (!this.tb) {
            f = bm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float q7 = q7(bm.M(7.0f)) + f;
        if (this.h2 != null) {
            q7 += r7(gec.a);
        }
        if (this.E1 != null) {
            q7 += bm.M(35.0f) * this.E1.F;
        }
        this.a0.setFadeZoneTop((int) ((T6() * bm.M(43.0f)) + q7));
    }

    public final void E6(CharSequence charSequence, ArrayList arrayList) {
        if (this.I5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            fc7 fc7Var = this.I5;
            if (!isEmpty) {
                fc7Var.y1 = charSequence;
                fc7Var.z1 = arrayList;
            } else if (fc7Var.P3()) {
                fc7 fc7Var2 = this.I5;
                fc7Var2.y1 = "";
                fc7Var2.z1 = new ArrayList();
            } else {
                ps1 ps1Var = this.b0;
                if (ps1Var != null) {
                    this.I5.y1 = ps1Var.getFieldText();
                    fc7 fc7Var3 = this.I5;
                    if (fc7Var3.y1 == null && !TextUtils.isEmpty(fc7Var3.k.message)) {
                        this.I5.y1 = "";
                    }
                }
            }
        }
    }

    public final void E7(boolean z) {
        if (!z) {
            in5 in5Var = this.C2;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = this.w2;
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
            in5 in5Var3 = this.y2;
            if (in5Var3 != null) {
                in5Var3.f(true);
            }
        }
        in5 in5Var4 = this.B2;
        if (in5Var4 != null) {
            in5Var4.f(true);
        }
        in5 in5Var5 = this.A2;
        if (in5Var5 != null) {
            in5Var5.f(true);
        }
        in5 in5Var6 = this.J2;
        if (in5Var6 != null) {
            in5Var6.f(true);
        }
        in5 in5Var7 = this.K2;
        if (in5Var7 != null) {
            in5Var7.f(true);
        }
        in5 in5Var8 = this.D2;
        if (in5Var8 != null) {
            in5Var8.f(true);
        }
        in5 in5Var9 = this.E2;
        if (in5Var9 != null) {
            in5Var9.f(true);
        }
        t0d t0dVar = this.L2;
        if (t0dVar != null) {
            t0dVar.f(true);
        }
        in5 in5Var10 = this.Z0;
        if (in5Var10 != null) {
            in5Var10.f(true);
        }
        in5 in5Var11 = this.b1;
        if (in5Var11 != null) {
            in5Var11.f(true);
        }
        in5 in5Var12 = this.a1;
        if (in5Var12 != null) {
            in5Var12.f(true);
        }
    }

    public final void E8() {
        if (pk7.u1(this.currentAccount).r2(this.m6, c(), null)) {
            Dd(true);
            bm.h3(new yz(this, (byte) 13), 150L);
            this.k0.U(null, null);
            if (getParentActivity() != null) {
                j41.z(this, 4, 0, this.Ia).j();
                return;
            }
            return;
        }
        View view = this.u1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void E9(TLRPC.TL_game tL_game, fc7 fc7Var, String str, long j) {
        qc(tL_game, fc7Var, str, false, j);
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ea(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = pia.q(1, str);
            PhotoViewer.s0().U1(null, this, this.Ia);
            ArrayList arrayList = new ArrayList();
            xv6 xv6Var = new xv6(0, str, 0, true, 0, 0);
            xv6Var.a = charSequence;
            arrayList.add(xv6Var);
            if (PhotoViewer.s0().W0()) {
                PhotoViewer.s0().C(false, false);
            }
            PhotoViewer.s0().p1(arrayList, 0, 0, false, new ut1(this, q, arrayList), this);
            return;
        }
        E6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.m6;
        fc7 fc7Var = this.G5;
        fc7 fc7Var2 = this.n4;
        pia.a0(0, 0, j, 0L, 0L, i7(), accountInstance, this.E5, fc7Var, fc7Var2, this.I5, this.z5, W6(), null, null, str, null, null, null, null, true, false, false);
        D4();
    }

    public final void Eb(int i, ArrayList arrayList, boolean z) {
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
                    zf4.g(e, true);
                }
            }
            if (!l21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String V0 = bm.V0(uri);
                if (V0 == null) {
                    String uri3 = uri.toString();
                    String p = MediaController.p(-1L, uri, "file");
                    if (p == null) {
                        Wb();
                    } else {
                        str = uri3;
                        V0 = p;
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
        F6();
        pia.U(i, this.m6, 0L, 0L, 0L, getAccountInstance(), this.E5, null, this.G5, this.n4, this.I5, null, null, W6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        B7(false);
    }

    public final void Ec(fc7 fc7Var) {
        Fc(fc7Var, false);
    }

    public final void Ed(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ed(boolean):void");
    }

    public final void F4() {
        long j;
        hf2 hf2Var = this.ta;
        if (hf2Var != null) {
            if (this.y4) {
                if (hf2Var.I != null) {
                    if (getParentLayout() != null) {
                        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.s4, this.m6, this.Za, this.Ya);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.ta.I;
                    long j2 = this.m6;
                    int i = this.Ya;
                    int i2 = this.Za;
                    if (getParentLayout() != null) {
                        oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.ta.a);
                    bundle.putInt("dialog_filter_id", this.ta.b);
                    bundle.putBoolean("pulled", true);
                    zv1 g = ps4.g(this, -this.m6, this.ta.I, 0, bundle);
                    g.va = true;
                    Zd = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = hf2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                A4();
                hf2 hf2Var2 = this.ta;
                TLRPC.Chat chat3 = hf2Var2.H;
                long j4 = hf2Var2.a0;
                int i3 = hf2Var2.a;
                int i4 = hf2Var2.b;
                if (getParentLayout() != null) {
                    oe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.ta.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.ta.a);
                bundle2.putInt("dialog_filter_id", this.ta.b);
                bundle2.putBoolean("pulled", true);
                pk7.u1(this.currentAccount).Z3.edit().remove("diditem" + this.ta.a0).apply();
                zv1 zv1Var = new zv1(bundle2);
                ArrayList arrayList = this.fc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.fc;
                    zv1Var.fc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                zv1Var.va = true;
                Zd = true;
                presentFragment(zv1Var, true);
            }
        }
    }

    public final void F5() {
        if (this.c1 != null) {
            this.c1.setPadding(bm.M(7.0f) + ((int) ((1.0f - T6()) * (1.0f - this.Jd.e) * m7())), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        }
    }

    public final void F6() {
        CharSequence charSequence;
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            charSequence = ps1Var.getFieldText();
        } else {
            charSequence = null;
        }
        E6(charSequence, null);
    }

    public final void F7() {
        ValueAnimator valueAnimator = this.gc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        im1 im1Var = this.p3;
        if (im1Var != null && im1Var.getTag() != null) {
            this.p3.setTag(null);
            im1 im1Var2 = this.p3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new rm1(this, im1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, im1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.gc = ofFloat;
            ofFloat.start();
        }
    }

    public final void F8() {
        if (this.n3.getAlpha() != 0.0f && !this.actionBar.C() && !a8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.n3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            k8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void F9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Fa() {
        this.h6 = true;
        this.fragmentBeginToShow = true;
        this.za = null;
        this.n1.invalidate();
        this.n1.setSkipBackgroundDrawing(false);
        this.wa = false;
        this.fragmentView.setAlpha(1.0f);
        this.q1.setTranslationY(0.0f);
        this.q1.getAvatarImageView().setScaleX(1.0f);
        this.q1.getAvatarImageView().setScaleY(1.0f);
        this.q1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Fb(fc7 fc7Var, yd2 yd2Var, int i, boolean z) {
        boolean z2;
        ac7 s7 = s7(fc7Var);
        boolean z3 = false;
        if (s7 != null) {
            ArrayList arrayList = s7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.p6[i].indexOfKey(((fc7) arrayList.get(i2)).i1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    s7 = null;
                    break;
                }
            }
        }
        if (s7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        yd2Var.setDrawSelectionBackground(z2);
        if (s7 == null) {
            z3 = true;
        }
        yd2Var.z3(true, z3, z);
    }

    public final void Fc(fc7 fc7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (fc7Var != null && getParentActivity() != null) {
            dg2 dg2Var = this.Ca;
            if (dg2Var != null && dg2Var.d()) {
                this.Ca.setHiddenByScroll(true);
            }
            if (this.l0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.r(true);
                    this.b0.P1();
                }
            }
            TLRPC.Message message = fc7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                sr9 sr9Var = new sr9(richMessage);
                sr9Var.K = this;
                sr9Var.r = fc7Var;
                presentFragment(sr9Var);
                return;
            }
            this.Y1.getAdapter().g0 = false;
            this.b0.setVisibility(0);
            cc(true, null, fc7Var, null, null, true, 0, null, false, 0L, null, true);
            Sc(false);
            if (!z) {
                Y4();
            } else {
                this.z5 = te7.b(fc7Var.k.suggested_post);
            }
            this.b0.G1(false, false, true);
            ld(0, true);
            Ld(false);
            if (!z && !fc7Var.r1 && !fc7.k4(fc7Var.k) && this.h4 != 9) {
                TLMethod_messages_getMessageEditData tLMethod_messages_getMessageEditData = new TLMethod_messages_getMessageEditData();
                tLMethod_messages_getMessageEditData.peer = getMessagesController().l1(this.m6);
                tLMethod_messages_getMessageEditData.id = fc7Var.i1();
                this.H5 = getConnectionsManager().sendRequest(tLMethod_messages_getMessageEditData, new bo1(this, (byte) 1));
                return;
            }
            ps1 ps1Var = this.b0;
            cy1 cy1Var = ps1Var.u2;
            if (cy1Var != null) {
                cy1Var.setEnabled(true);
                ps1Var.u2.h(false);
            }
        }
    }

    public final void Fd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.x0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && bf2.i(this.currentAccount, chat, this.s4) && (tL_forumTopic = this.s4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    @Override
    public final void G(final xv6 xv6Var, final fsc fscVar, final boolean z, final int i, final boolean z2, long j) {
        if (xv6Var == null) {
            return;
        }
        this.Gd.a(false, true);
        fc7 fc7Var = this.I5;
        if (fc7Var != null && fc7Var.B5() && !bf2.z(this.currentAccount, 24, fc7.E0(this.I5.k))) {
            te7 te7Var = this.z5;
            if (te7Var == null) {
                te7Var = te7.b(this.I5.k.suggested_post);
            }
            if (!a9b.R(this.currentAccount, te7Var.a)) {
                yc(te7Var);
                return;
            }
        }
        if (fscVar != null && fscVar.s) {
            an1 an1Var = new an1(this, (byte) 16);
            this.J7 = an1Var;
            bm.h3(an1Var, 3000L);
        }
        E6(xv6Var.a, xv6Var.n);
        dk.Y(this.currentAccount, a(), 1, new cqc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                zv1 zv1Var = zv1.this;
                fc7 fc7Var2 = zv1Var.I5;
                xv6 xv6Var2 = xv6Var;
                fsc fscVar2 = fscVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (fc7Var2 != null && fc7Var2.B5()) {
                    te7 te7Var2 = zv1Var.z5;
                    if (te7Var2 == null) {
                        te7Var2 = te7.b(zv1Var.I5.k.suggested_post);
                    }
                    te7 te7Var3 = te7Var2;
                    if (xv6Var2.b) {
                        k5 accountInstance = zv1Var.getAccountInstance();
                        String str = xv6Var2.I;
                        String str2 = xv6Var2.g;
                        TLRPC.Photo photo = xv6Var2.e;
                        long j2 = zv1Var.m6;
                        fc7 fc7Var3 = zv1Var.I5;
                        fc7 fc7Var4 = zv1Var.n4;
                        ov1 ov1Var = zv1Var.E5;
                        ArrayList arrayList = xv6Var2.n;
                        int i3 = xv6Var2.x;
                        boolean z5 = xv6Var2.M;
                        CharSequence charSequence = xv6Var2.a;
                        pia.a0(i3, i2, j2, xv6Var2.y, l.longValue(), zv1Var.i7(), accountInstance, ov1Var, fc7Var3, fc7Var4, null, te7Var3, zv1Var.W6(), fscVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (xv6Var2.h != null) {
                        pia.Y(zv1Var.getAccountInstance(), xv6Var2.h, xv6Var2.c, null, zv1Var.m6, zv1Var.I5, zv1Var.n4, zv1Var.E5, xv6Var2.n, xv6Var2.r, null, xv6Var2.x, null, fscVar2, z3, i2, z4, xv6Var2.a, zv1Var.W6(), xv6Var2.y, l.longValue(), zv1Var.i7(), te7Var3);
                    } else if (xv6Var2.I != null) {
                        pia.Y(zv1Var.getAccountInstance(), xv6Var2.I, xv6Var2.c, null, zv1Var.m6, zv1Var.I5, zv1Var.n4, zv1Var.E5, xv6Var2.n, xv6Var2.r, null, xv6Var2.x, null, fscVar2, z3, i2, z4, xv6Var2.a, zv1Var.W6(), xv6Var2.y, l.longValue(), zv1Var.i7(), te7Var3);
                    }
                } else if (xv6Var2.b) {
                    k5 accountInstance2 = zv1Var.getAccountInstance();
                    String str3 = xv6Var2.I;
                    String str4 = xv6Var2.g;
                    TLRPC.Photo photo2 = xv6Var2.e;
                    long j3 = zv1Var.m6;
                    fc7 fc7Var5 = zv1Var.G5;
                    fc7 fc7Var6 = zv1Var.n4;
                    ov1 ov1Var2 = zv1Var.E5;
                    ArrayList arrayList2 = xv6Var2.n;
                    int i4 = xv6Var2.x;
                    fc7 fc7Var7 = zv1Var.I5;
                    boolean z6 = xv6Var2.M;
                    CharSequence charSequence2 = xv6Var2.a;
                    pia.a0(i4, i2, j3, xv6Var2.y, l.longValue(), zv1Var.i7(), accountInstance2, ov1Var2, fc7Var5, fc7Var6, fc7Var7, zv1Var.z5, zv1Var.W6(), fscVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (xv6Var2.h != null) {
                    pia.Y(zv1Var.getAccountInstance(), xv6Var2.h, xv6Var2.c, null, zv1Var.m6, zv1Var.G5, zv1Var.n4, zv1Var.E5, xv6Var2.n, xv6Var2.r, null, xv6Var2.x, zv1Var.I5, fscVar2, z3, i2, z4, xv6Var2.a, zv1Var.W6(), xv6Var2.y, l.longValue(), zv1Var.i7(), zv1Var.z5);
                } else if (xv6Var2.I != null) {
                    pia.Y(zv1Var.getAccountInstance(), xv6Var2.I, xv6Var2.c, null, zv1Var.m6, zv1Var.G5, zv1Var.n4, zv1Var.E5, xv6Var2.n, xv6Var2.r, null, xv6Var2.x, zv1Var.I5, fscVar2, z3, i2, z4, xv6Var2.a, zv1Var.W6(), xv6Var2.y, l.longValue(), zv1Var.i7(), zv1Var.z5);
                }
                zv1Var.D4();
            }
        }, j);
    }

    public final void G4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage U;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        fc7 fc7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message2;
        fc7 fc7Var2;
        String str;
        int Z;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        bn bnVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.b0 != null) {
            int i2 = this.h4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == d7())) {
                long j6 = 0;
                if (this.h4 == 8) {
                    if (bf2.p0(this.e)) {
                        if (this.t4 == 0 && bf2.A(this.currentAccount, this.e, 24)) {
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
                if (S7()) {
                    kp6 kp6Var = (kp6) getMediaDataController().u1.f(this.m6);
                    if (kp6Var != null && kp6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(kp6Var.j(0)), kp6Var.n(0));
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
                    uz6 mediaDataController = getMediaDataController();
                    long j7 = this.m6;
                    if (this.h4 == 3) {
                        j = 0;
                    } else {
                        j = this.t4;
                    }
                    U = mediaDataController.U(j7, j);
                    l = null;
                }
                ps1 ps1Var = this.b0;
                if (U != null) {
                    richMessage = U.rich_message;
                } else {
                    richMessage = null;
                }
                ps1Var.setRichDraftPreview(richMessage);
                pz6 V = uz6.e0(this.currentAccount).V(this.m6, c());
                if (U != null && (inputReplyTo = U.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    uz6 mediaDataController2 = getMediaDataController();
                    long j8 = this.m6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.t4;
                    }
                    kp6 kp6Var2 = (kp6) mediaDataController2.v1.f(j8);
                    if (kp6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) kp6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || U == null) && this.b0.getFieldText() != null && (this.h4 != 0 || getUserConfig().e() != a() || U == null || this.id >= U.date)) {
                    if (z && U == null) {
                        this.b0.setFieldText("");
                        this.b0.setEffectId(0L);
                        B7(true);
                    }
                } else if (V != null) {
                    this.b0.setVoiceDraft(V);
                } else if (U != null) {
                    this.id = U.date;
                    ps1 ps1Var2 = this.b0;
                    ps1Var2.M3 = null;
                    ps1Var2.N3 = !U.no_webpage;
                    boolean isEmpty = U.entities.isEmpty();
                    ?? r11 = U.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(U.entities, uz6.g2);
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
                                            hzb hzbVar = new hzb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            uz6.f(hzbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            hzb hzbVar2 = new hzb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            uz6.f(hzbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            hzb hzbVar3 = new hzb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            uz6.f(hzbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            hzb hzbVar4 = new hzb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            uz6.f(hzbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            elc elcVar = new elc(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(elcVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            hzb hzbVar5 = new hzb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            uz6.f(hzbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            rc9.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.b0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                zf4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                bnVar = new bn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                bnVar = new bn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(bnVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        hzb hzbVar6 = new hzb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        uz6.f(hzbVar6, i13, messageEntity.length + i13, r11, true);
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
                            flc flcVar = new flc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(flcVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.b0.Q1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.b0.setSelection(U.message.indexOf(10) + 1);
                        bm.h3(new eq1(this, (byte) 3), 700L);
                    }
                    this.b0.setEffectId(U.effect);
                    if (U != null && (suggestedPost = U.suggested_post) != null) {
                        te7 b = te7.b(suggestedPost);
                        this.z5 = b;
                        hc(b);
                    }
                    fc7Var = this.G5;
                    if (fc7Var != null || this.n4 == fc7Var) {
                        if (message == null && ((fc7Var2 = this.n4) == null || fc7Var2.i1() != message.id)) {
                            fc7 fc7Var3 = new fc7(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.G5 = fc7Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = U.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            fc7.E0(fc7Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = fc7Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            ov1Var2 = obj7;
                                        }
                                        this.E5 = ov1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = fc7Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Z = fc7.Z(i16, str, str2)) >= 0) {
                                            fc7.E0(fc7Var3.k);
                                            ov1Var = new ov1(Z, str2.length() + Z, fc7Var3);
                                        }
                                        this.E5 = ov1Var;
                                    }
                                }
                            }
                            g5(false);
                            ov1 ov1Var3 = this.E5;
                            fc7 fc7Var4 = this.G5;
                            if (ov1Var3 != null) {
                                gc(fc7Var4, ov1Var3);
                            } else {
                                fc(fc7Var4);
                            }
                            Sc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (g = getMessagesController().j4.g(this.e.id, l.longValue())) != null && (message2 = g.topicStartMessage) != null) {
                            fc7 fc7Var5 = new fc7(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.G5 = fc7Var5;
                            fc7Var5.j1 = g;
                            fc(fc7Var5);
                            Sc(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (U != null) {
                    te7 b2 = te7.b(suggestedPost);
                    this.z5 = b2;
                    hc(b2);
                }
                fc7Var = this.G5;
                if (fc7Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void G5() {
        float f = this.X9;
        at1 at1Var = this.E1;
        if (at1Var != null) {
            at1Var.setTranslationY(f);
            f += bm.M(35.0f) * this.E1.F;
        }
        ns1 ns1Var = this.F1;
        if (ns1Var != null) {
            ns1Var.setTranslationY(f);
        }
        float T6 = (T6() * bm.M(43.0f)) + f;
        kec kecVar = this.h2;
        gec gecVar = gec.a;
        if (kecVar != null) {
            kecVar.setSideMenuBackgroundMarginTop((T6() * q7(bm.M(7.0f))) + T6);
            float r7 = r7(gecVar);
            float a = kze.a(this.Jd.e);
            float T62 = T6();
            T6 += kze.a(Math.min(u7f.a(kze.a(a), 0.0f, 1.0f), u7f.a(kze.a(T62), 0.0f, 1.0f))) * r7;
        }
        w02 w02Var = this.c1;
        if (w02Var != null) {
            w02Var.setTranslationY((T6 - bm.M(5.0f)) - (T6() * r7(gecVar)));
        }
    }

    public final void G6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.u8 != null && !bf2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.u8;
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
                int size = this.u8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.u8.participants.participants.get(i);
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

    public final boolean G7(boolean z) {
        mt1 mt1Var;
        mt1 mt1Var2 = this.N2;
        if (mt1Var2 == null || mt1Var2.getTag() != null) {
            return false;
        }
        w02 w02Var = this.c1;
        if (w02Var != null && (mt1Var = this.N2) != null) {
            w02Var.j(mt1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.X2;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.Q2 = false;
                this.N2.setTag(1);
                return true;
            }
        }
    }

    public final void G8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        pia.B(this.currentAccount).t0(tL_document, str, this.m6, this.G5, this.n4, null, this.E5, null, z, i, 0, false, obj, W6(), 0L, i7(), this.z5);
    }

    public final void G9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.m6;
        xv1 xv1Var = this.Ia;
        int i4 = yb2.J;
        ry0 ry0Var = new ry0(1, (k0c) xv1Var, (Context) parentActivity, false);
        ry0Var.H(p0c.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624080, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i5 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i5, xv1Var));
        n1c M2 = r1c.M(i5);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, xv1Var);
        linearLayout.addView((View) imageView, o6f.t(80, 80, 1, 0, 16, 0, 16));
        boolean P3 = pk7.u1(i3).P3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i6 = p0c.d5;
        r1c.X(textView, i6, xv1Var);
        textView.setTextSize(1, 20.0f);
        if (P3) {
            i = 2131746630;
        } else {
            i = 2131746631;
        }
        textView.setText(wi6.M0(i, null));
        linearLayout.addView(textView, o6f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        r1c.X(textView2, i6, xv1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = moc.k(pk7.u1(i3).Z1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (P3) {
            i2 = 2131746628;
        } else {
            i2 = 2131746629;
        }
        nu9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, o6f.t(-1, -2, 1, 12, 9, 12, 19));
        if (!P3) {
            cv8 cv8Var = new cv8(xv1Var, parentActivity, true);
            cv8Var.setOnClickListener(new lh(ry0Var, (byte) 4));
            cv8Var.c(wi6.M0(2131746632, null), false, false);
            linearLayout.addView(cv8Var, o6f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        ry0Var.N = linearLayout;
        ry0Var.show();
    }

    public final void Ga(long j, boolean z) {
        if (this.h2 != null && moc.w(this.f)) {
            this.h2.setAllTopicsHidden(true);
        }
        this.f6.put(j, 1);
        h6();
        UndoView undoView = this.O3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.m6, 0, new yo1(this, j, z), new ep0(this, j, (byte) 2));
        this.E0.J(false);
    }

    public final void Gb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Bb;
        if (str2 != null && !str2.equals(str) && this.F0.isAttachedToWindow() && this.F0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Cb = this.Bb;
        this.Bb = str;
        us1 us1Var = this.F0;
        if (z) {
            a73 a73Var = a73.h;
            us1Var.O = (short) 320;
            us1Var.P = a73Var;
            us1Var.Q = 12.0f;
            us1Var.setRollChangedWords(!"add_chats".equals(str));
            us1 us1Var2 = this.F0;
            if ("add_chats".equals(this.Cb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            us1Var2.setReplaceOutEnd(f);
            this.F0.a(spannableStringBuilder, true);
            this.F0.setRollChangedWords(false);
            return;
        }
        us1Var.setText(spannableStringBuilder);
    }

    public final void Gc() {
        on4 on4Var = this.N9;
        if (on4Var != null && !on4Var.c) {
            on4Var.c(false);
            try {
                this.N9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Gd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        sr1 sr1Var = this.q1;
        if (sr1Var != null && (tL_forumTopic = this.s4) != null) {
            sr1Var.setTitle(tL_forumTopic.title);
        }
        Hd();
    }

    @Override
    public final boolean H() {
        return false;
    }

    public final boolean H4() {
        if (!bf2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!moc.w(user) || !user.bot_forum_sidebar) {
                if (!moc.w(this.f) && !bf2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void H5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        fc7 fc7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.O6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            kp6 kp6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.N6;
                if (i3 >= size) {
                    break;
                }
                fc7 fc7Var2 = (fc7) sparseArray.valueAt(i3);
                if (fc7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(fc7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = fc7Var2.C.k.fwd_from) != null && fc7.F1(messageFwdHeader.saved_from_peer) == this.m6 && (i = fc7Var2.C.k.fwd_from.channel_post) != 0 && (fc7Var = (fc7) this.H6[i2].get(i)) != null && (messageReplies = fc7Var.k.replies) != null) {
                        messageReplies.replies++;
                        fc7Var.k1 = true;
                        TLRPC.Message message = fc7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (fc7.F1(fc7Var.k.replies.recent_repliers.get(i4)) == fc7.F1(peer)) {
                                fc7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        fc7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!fc7Var2.X3()) {
                            fc7Var.k.replies.max_id = fc7Var2.i1();
                        }
                        en7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int i1 = fc7Var.i1();
                        TLRPC.MessageReplies messageReplies2 = fc7Var.k.replies;
                        messagesStorage.a.b(new al7(messagesStorage, i1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (fc7Var.F2()) {
                            ac7 ac7Var = (ac7) this.Q6.f(fc7Var.g1());
                            if (ac7Var != null) {
                                ArrayList arrayList4 = ac7Var.d;
                                if (kp6Var == null) {
                                    kp6Var = new kp6();
                                }
                                kp6Var.k(ac7Var.a, ac7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((fc7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.E0 != null && (indexOf = arrayList.indexOf(fc7Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.E0.K));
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
            if (this.E0 != null) {
                if (kp6Var != null) {
                    int m = kp6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        ac7 ac7Var2 = (ac7) kp6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((fc7) o40.h(1, ac7Var2.d));
                        if (indexOf2 >= 0) {
                            iu1 iu1Var = this.E0;
                            if (!iu1Var.O) {
                                iu1Var.m(indexOf2 + iu1Var.K, ac7Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.E0.O) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.E0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void H6(defpackage.fc7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.H6(fc7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void H7() {
        gt1 gt1Var = this.bc;
        if (gt1Var == null) {
            return;
        }
        this.bc = null;
        gt1Var.b();
        if (gt1Var.getReactionsWindow() != null && gt1Var.getReactionsWindow().a != null) {
            gt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        gt1Var.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new ek1(this, gt1Var, (byte) 18)).setDuration(180L).start();
    }

    public final void H8(int i, View view) {
        bn bnVar;
        TLRPC.User user;
        char c;
        ss1 ss1Var;
        ss1 ss1Var2;
        if (i != 0) {
            b97 adapter = this.Y1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.Y1.getAdapter().J(i2);
            int i3 = this.Y1.getAdapter().Y;
            int i4 = this.Y1.getAdapter().Z;
            if (this.Y1.getAdapter().G != null && i2 == 1) {
                this.b0.y1(i3, i4, this.Y1.getAdapter().G + "@" + bf2.K(this.e, false) + " ", false);
            } else if (this.Y1.getAdapter().G != null && i2 == 0) {
                this.b0.y1(i3, i4, o40.l(new StringBuilder(), this.Y1.getAdapter().G, " "), false);
            } else if (J instanceof ac9) {
                if (!getUserConfig().p()) {
                    showDialog(new lv8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                ac9 ac9Var = (ac9) J;
                dk.X(this.currentAccount, this.m6, Math.max(1, ac9Var.a()), new y0(this, ac9Var, (byte) 19));
            } else {
                bc7 bc7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.h4 != 0 || !p5(view)) {
                        if (view instanceof oeb) {
                            bc7Var = ((oeb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        dk.X(this.currentAccount, a(), 1, new mv0(this, tL_document, fc7.V(tL_document), this.Y1.getAdapter().L(i2), bc7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.D3 && (ss1Var2 = this.h3) != null && ss1Var2.getVisibility() == 0) {
                        ub(chat, null);
                        return;
                    }
                    String K = bf2.K(chat, false);
                    if (K != null) {
                        this.b0.y1(i3, i4, ho4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.D3 && (ss1Var = this.h3) != null && ss1Var.getVisibility() == 0) {
                        ub(null, user2);
                    } else if (moc.p(user2) != null) {
                        this.b0.y1(i3, i4, "@" + moc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ho4.o(moc.k(user2, false), " "));
                        spannableString.setSpan(new flc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.b0.y1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof y87) {
                    if (this.Y1.getAdapter().K != null && this.h4 != 1) {
                        y87 y87Var = (y87) J;
                        nia b = nia.b(y87Var.a, this.m6, this.G5, this.n4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = W6();
                        b.Z = y87Var.b;
                        b.T = i7();
                        b.V = this.z5;
                        getSendMessagesHelper().q0(b);
                        this.b0.setFieldText("");
                        B7(false);
                    }
                } else if (J instanceof String) {
                    if (this.Y1.getAdapter().K != null) {
                        if (this.h4 == 1) {
                            dk.I(getParentActivity(), this.m6, new n11(this, (String) J, (byte) 12), this.Ia);
                            return;
                        } else if (!p5(view)) {
                            dk.X(this.currentAccount, this.m6, 1, new y0(this, (String) J, (byte) 20));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.b0.y1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.b0.getFieldText() != null) {
                        if (this.h4 == 1 || !p5(view)) {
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
                                    String M0 = wi6.M0(2131745180, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    if (c == 1) {
                                        deVar.U = wi6.M0(2131750389, null);
                                    } else {
                                        deVar.U = wi6.M0(2131748775, null);
                                    }
                                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    showDialog(deVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.Y1.getAdapter().S);
                                this.mb = arrayList;
                                PhotoViewer.s0().U1(null, this, this.Ia);
                                PhotoViewer.s0().p1(arrayList, this.Y1.getAdapter().M(i2), 3, false, this.nb, this);
                                return;
                            }
                            dk.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 21));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    ek1 ek1Var = new ek1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 6);
                    if (this.jc) {
                        ek1Var.run();
                    } else {
                        qbd.a(getParentActivity(), new y0(this, ek1Var, (byte) 24), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    hs1 hs1Var = this.Y1;
                    if (hs1Var != null && (user = hs1Var.getAdapter().x0) != null) {
                        this.b0.setFieldText("");
                        long j = this.m6;
                        if (j == user.id) {
                            this.A8 = j;
                            getMessagesController().P4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.m6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new zv1(bundle));
                        }
                    }
                } else if (J instanceof qz6) {
                    String str = ((qz6) J).a;
                    ps1 ps1Var = this.b0;
                    ps1Var.a0();
                    ps1Var.V0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.b0.y1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.b0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                zf4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = qm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(fc7.V(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            this.b0.y1(i3, i4, spannableString2, false);
                            this.Y1.o(false);
                        }
                    }
                    this.b0.y1(i3, i4, str, true);
                    this.Y1.o(false);
                }
            }
        }
    }

    public final void H9(long j) {
        if (a9b.v(this.currentAccount, false).m().amount < j) {
            new uab(getParentActivity(), getResourceProvider(), j, 13, qi3.s(a()), new ko1(this, (byte) 4), a()).show();
        } else {
            new vab(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ha() {
        if (this.W4.size() != 1 || this.o4 == null || ((Integer) this.W4.get(0)).intValue() != this.o4.i1()) {
            return false;
        }
        return true;
    }

    public final void Hb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ia != null && this.Ga == null) {
            w1c c = w1c.c(chatTheme);
            hh2 e = hh2.e(this.currentAccount);
            e.q(this.m6, w1c.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                e24 g = e.g(c);
                if (g == null) {
                    g = new e24(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                e24 e24Var = g;
                xv1 xv1Var = this.Ia;
                TLRPC.WallPaper wallPaper = xv1Var.g;
                if (this.i6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xv1Var.q(e24Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                km1 km1Var = new km1(this, (byte) 23);
                String str = c.b;
                if (c.b()) {
                    km1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    e24 e24Var2 = (e24) e.e.get(str);
                    if (e24Var2 != null) {
                        e24Var2.k();
                        km1Var.onComplete(e24Var2);
                    } else {
                        km1Var.onComplete(null);
                    }
                } else {
                    e.o(new fh2(c, km1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.m6);
            xv1 xv1Var2 = this.Ia;
            e24 e24Var3 = xv1Var2.f;
            if (this.i6 != 0) {
                z = true;
            } else {
                z = false;
            }
            xv1Var2.q(e24Var3, c2, z, null, false);
        }
    }

    public final void Hc() {
        long j;
        yz yzVar = this.p8;
        if (yzVar != null) {
            bm.r(yzVar);
        }
        yz yzVar2 = new yz(this, (byte) 7);
        this.p8 = yzVar2;
        if (this.k8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        bm.h3(yzVar2, j);
    }

    public final void Hd() {
        sr1 sr1Var;
        sr1 sr1Var2;
        if (moc.w(this.f) && (sr1Var2 = this.q1) != null) {
            sr1Var2.getAvatarImageView().setVisibility(0);
            this.q1.b();
        } else if (this.s4 != null && (sr1Var = this.q1) != null) {
            sr1Var.getAvatarImageView().setVisibility(0);
            ps4.p(this.q1.getAvatarImageView(), this.s4, true, true, this.Ia);
        }
    }

    public final int I4(int i) {
        fc7 messageObject;
        int i2;
        int height = this.B0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View b1 = this.B0.b1(i);
            if (b1 == null) {
                break;
            }
            if (b1 instanceof yd2) {
                yd2 yd2Var = (yd2) b1;
                messageObject = yd2Var.getMessageObject();
                i2 = yd2Var.getAdditionalPaddingHeight();
            } else if (b1 instanceof im1) {
                messageObject = ((im1) b1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long g1 = messageObject.g1();
                boolean X3 = messageObject.X3();
                if (j != 0 && j != g1) {
                    break;
                }
                height = Math.min(height, b1.getTop());
                i3 = Math.max(i3, b1.getBottom() - i2);
                if (!X3) {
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

    public final void I5(boolean z) {
        boolean z2;
        Xa();
        if (this.Gb) {
            this.Gb = false;
            this.Hb = false;
            bs1 bs1Var = this.D0;
            if (bs1Var != null) {
                bs1Var.G = true;
            }
        }
        this.N6.clear();
        this.K6.clear();
        this.L6.clear();
        this.A6.clear();
        this.Q6.b();
        this.z4 = false;
        iu1 iu1Var = this.E0;
        if (iu1Var != null) {
            if (iu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            uc(z2);
        }
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            yr1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.H6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.S6;
            int[] iArr2 = this.R6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.T6[i] = Integer.MIN_VALUE;
            this.U6[i] = 0;
            this.V6[i] = false;
            this.W6[i] = false;
            this.X6[i] = true;
        }
        if (z) {
            this.b8 = true;
            this.a7 = true;
            this.Z6 = true;
            this.d8 = false;
        }
        this.m5 = false;
        this.N7 = 0;
        this.M7 = false;
        this.d7 = 0;
        this.e8 = null;
        this.Y7 = 0;
        this.Z7 = false;
        this.V7 = false;
        iu1 iu1Var2 = this.E0;
        if (iu1Var2 != null && !iu1Var2.O) {
            iu1Var2.J(false);
        }
    }

    public final int I6() {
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
        ArrayList arrayList3 = this.N6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.e8);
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
            fc7 fc7Var = (fc7) arrayList3.get(i12);
            Integer num = fc7Var.h3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = fc7Var.D;
                if (i16 == 0) {
                    int j6 = fc7Var.j6();
                    if ((fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (fc7.r1(fc7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = bm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = j6 + i11;
                    if (fc7Var.n4()) {
                        i10 = bm.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = bm.b1(z);
                    } else if (i16 == 2) {
                        i10 = bm.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = bm.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = bm.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = bm.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = bm.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = bm.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = bm.u;
                                } else if (i16 == 19) {
                                    i6 = bm.M(30.0f) + fc7Var.j6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (bm.S1()) {
                                        min = bm.S0() * 0.7f;
                                    } else {
                                        Point point = bm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = bm.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > bm.b1(z2)) {
                                        i17 = bm.b1(z2);
                                    }
                                    if (M2 > bm.b1(z2)) {
                                        M2 = bm.b1(z2);
                                    }
                                    ArrayList arrayList8 = fc7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) fc7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = bm.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < bm.M(120.0f)) {
                                                M2 = bm.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = bm.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = bm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (bm.S1()) {
                                        i7 = bm.S0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document I0 = fc7Var.I0();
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
                                        i9 = bm.M(100.0f) + i8;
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
                                    i6 = bm.M(14.0f) + i8;
                                    fc7Var.h3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = bm.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = bm.M(30.0f);
                        }
                        i6 = M;
                        fc7Var.h3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                fc7Var.h3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (fc7Var.A4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (fc7Var.G2()) {
                if (!hashSet.contains(Long.valueOf(fc7Var.g1()))) {
                    hashSet.add(Long.valueOf(fc7Var.g1()));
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
            fc7 fc7Var2 = (fc7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (fc7Var2.G2()) {
                if (!hashSet.contains(Long.valueOf(fc7Var2.g1()))) {
                    hashSet.add(Long.valueOf(fc7Var2.g1()));
                }
                if (fc7Var2.A4() && !fc7Var2.G2() && fc7Var2 != this.e8) {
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
                        if (Math.abs(i24 - indexOf) > this.Nc + 1 && Math.abs(i25 - i3) > this.Nc + 1 && Math.abs(i26 - (i15 + i30)) > bm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Nc + 1 && Math.abs(i28 - i3) > this.Nc + 1 && Math.abs(i27 - i15) > bm.q.y)) {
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
            if (fc7Var2.A4()) {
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
            fc7 fc7Var3 = (fc7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!fc7Var3.G2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(fc7Var3.g1()))) {
                hashSet.add(Long.valueOf(fc7Var3.g1()));
                i32++;
            }
            if (!fc7Var3.A4() && !fc7Var3.G2() && fc7Var3 != this.e8) {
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
                    if (Math.abs(i39 - i34) >= this.Nc + 1 && Math.abs(i40 - i32) >= this.Nc + 1 && Math.abs(i41 - (intValue3 + i33)) > bm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Nc + 1 && Math.abs(i38 - i32) >= this.Nc + 1 && Math.abs(i37 - i33) > bm.q.y)) {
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

    public final void I7() {
        UndoView undoView = this.O3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        b41 b41Var = this.Q3;
        if (b41Var != null) {
            b41Var.c(0L, false);
        }
        lt1 lt1Var = this.P3;
        if (lt1Var != null) {
            lt1Var.d(0, true);
        }
    }

    public final void I8(int i) {
        if (this.h4 == 7) {
            Object E = this.c4.E(i);
            if (i == 0) {
                this.c4.getClass();
            }
            if (E instanceof fc7) {
                ta((fc7) E);
            }
        } else if (this.G3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                fc7 fc7Var = (fc7) getMediaDataController().Z0.get(i);
                this.H3 = false;
                Lb(false, true, false);
                uz6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                sd(getMediaDataController().f0(), getMediaDataController().f1, getMediaDataController().l0());
                bm.g3(new kn1(this, fc7Var, (byte) 1));
            }
        } else {
            uz6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                fc7 fc7Var2 = (fc7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(xw7.J0, Integer.valueOf(i2), Integer.valueOf(fc7Var2.i1()), Integer.valueOf(mediaDataController2.f0()), Long.valueOf(fc7.E0(fc7Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.l0()), Boolean.TRUE);
            }
            pc(false);
        }
    }

    public final void I9(long j) {
        if (a9b.v(this.currentAccount, false).m().amount < j) {
            new uab(getParentActivity(), getResourceProvider(), j, 13, qi3.s(a()), new ko1(this, (byte) 4), a()).show();
        } else {
            new vab(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ia() {
        yd2 yd2Var;
        this.Hd.a(false, true);
        kr8 kr8Var = this.Qd;
        if (kr8Var != null && (yd2Var = kr8Var.n) != null && yd2Var.getDelegate() != null) {
            kr8Var.n.getDelegate().t1(kr8Var.n, false);
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            ps1Var.G1(true, true, false);
            this.b0.u7 = null;
        }
    }

    public final void Ib(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Ib(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.B0 && view != this.n1) {
            view.setEnabled(z);
        }
    }

    public final void Ic(int i) {
        int i2;
        boolean z;
        if (!this.tb && (i2 = i - this.E0.K) >= 0) {
            ArrayList arrayList = this.N6;
            if (i2 < arrayList.size()) {
                fc7 fc7Var = (fc7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.p6;
                if (sparseArrayArr[0].get(fc7Var.i1(), null) == null && sparseArrayArr[1].get(fc7Var.i1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (fc7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (fc7) sparseArrayArr[1].valueAt(i4));
                }
                bi9 bi9Var = this.B0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!bi9Var.c2) {
                    bi9Var.l2 = new int[2];
                    bi9Var.w1(bi9Var, true);
                    bi9Var.g2 = obj;
                    bi9Var.c2 = true;
                    bi9Var.f2 = i;
                    bi9Var.e2 = i;
                }
            }
        }
    }

    public final void Id() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.n0 == null) {
            return;
        }
        int i2 = 0;
        if (j8() && !this.s0 && ((aVar = this.actionBar) == null || !aVar.C())) {
            z = true;
        } else {
            z = false;
        }
        t7 t7Var = this.n0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var.setVisibility(i);
        t7 t7Var2 = this.k0;
        if (t7Var2 != null && (t7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.k0.getLayoutParams();
            if (!z) {
                i2 = bm.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.k0.setLayoutParams(layoutParams);
            }
            t7 t7Var3 = this.k0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            t7Var3.setAlpha(f);
            this.k0.setClickable(!z);
        }
        zd();
    }

    public final float J4(boolean z) {
        float f;
        float f2;
        float f3;
        ps1 ps1Var = this.b0;
        float f4 = 0.0f;
        if (ps1Var != null) {
            if (z) {
                f = ps1Var.N7;
            } else {
                f = ps1Var.M7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, bm.M(44.0f));
        float M = bm.M(44.0f);
        mn0 mn0Var = this.Hd;
        kzf kzfVar = this.Md;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(kzfVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(kzfVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (mn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) kzfVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = mn0Var.e;
            f3 = f5;
        }
        if (!this.tb && !isInPreviewMode()) {
            return bm.V1(Math.max(bm.V1(M, max, f3) * f2, bm.M(44.0f)), -bm.M(7.0f), f4);
        }
        return bm.V1(M, max, f3) * f2;
    }

    public final void J5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.S6;
        if (z) {
            if (l21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.a7);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                o40.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.Y7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.X6[0] = false;
            this.Y6 = false;
            iu1 iu1Var = this.E0;
            if (iu1Var != null && iu1Var.G < 0) {
                iu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.C6 = i3;
            this.E6 = dialog2.unread_mentions_count;
            if (this.D6 != i3) {
                v02 v02Var = this.z1;
                if (v02Var != null) {
                    v02Var.c(1, i3, this.g6);
                }
                this.D6 = this.C6;
                id();
            }
            int i4 = this.E6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.E6 = i5;
                if (i5 <= 0) {
                    this.E6 = 0;
                    this.F6 = true;
                    oc(false);
                } else {
                    v02 v02Var2 = this.z1;
                    if (v02Var2 != null) {
                        v02Var2.c(2, i5, true);
                    }
                    oc(true);
                }
            }
            l5(false);
            return;
        }
        this.N6.clear();
        this.A6.clear();
        this.K6.clear();
        this.L6.clear();
        this.Q6.b();
        this.z4 = false;
        for (int i6 = 1; i6 >= 0; i6--) {
            this.H6[i6].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr2 = this.R6;
            if (encryptedChat == null) {
                iArr2[i6] = Integer.MAX_VALUE;
                iArr[i6] = Integer.MIN_VALUE;
            } else {
                iArr2[i6] = Integer.MIN_VALUE;
                iArr[i6] = Integer.MAX_VALUE;
            }
            this.T6[i6] = Integer.MIN_VALUE;
            this.U6[i6] = 0;
            this.p6[i6].clear();
            this.q6[i6].clear();
            this.r6[i6].clear();
        }
        z7();
        ld(0, true);
        if (this.G8 != null) {
            this.G8 = null;
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.K1(null, true, false);
            }
        }
        if (this.S != null) {
            uc(false);
            T5(false);
            this.B0.setEmptyView(this.g1);
        }
        iu1 iu1Var2 = this.E0;
        if (iu1Var2 != null) {
            iu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.z8 == null) {
            this.z8 = "";
            Sc(false);
        }
    }

    public final void J7() {
        boolean z;
        sd(0, 0, -1);
        getMediaDataController().b2(this.J3, this.m6, this.e7, this.classGuid, 0, this.t4, false, this.E3, this.F3, true, this.G3);
        if (TextUtils.isEmpty(this.J3) && this.G3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.I3 = z;
        this.s0 = z;
        Sc(false);
        vd();
    }

    public final void J8(boolean[] zArr, Context context) {
        fc7 fc7Var;
        fc7 fc7Var2 = this.G5;
        if (fc7Var2 == null || !fc7.m3(fc7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.sc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.m6;
                te7 te7Var = this.z5;
                if (te7Var == null) {
                    te7Var = te7.a();
                }
                new se7(context, i, j, te7Var, this, getResourceProvider(), 0, new lm1(this, (byte) 2)).show();
            } else if (b == 1 && (fc7Var = this.I5) != null) {
                if (fc7Var.B5() && !z) {
                    te7 te7Var2 = this.z5;
                    if (te7Var2 == null) {
                        te7Var2 = te7.a();
                    }
                    yc(te7Var2);
                } else if (this.I5.t() && this.H5 == 0) {
                    if (this.Z1 == null) {
                        R5();
                    }
                    this.Z1.U0(-1, this.I5);
                    la();
                } else {
                    k(this.I5.i1(), 0, true, 0, true, 0);
                }
            } else if (this.y5 != null) {
                if (b == 2) {
                    if (!qi3.B(this.m6) && !this.y5.u && this.h4 != 5) {
                        boolean z2 = hqa.a;
                        SharedPreferences.Editor edit = pk7.e1().edit();
                        hqa.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        qa(0);
                        return;
                    }
                    fc7 fc7Var3 = this.G5;
                    if (fc7Var3 != null) {
                        k(fc7Var3.i1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = hqa.a;
                    SharedPreferences.Editor edit2 = pk7.e1().edit();
                    hqa.N = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    qa(1);
                } else if (b == 4) {
                    qa(2);
                }
            }
        }
    }

    public final void J9(String str) {
        Uri parse = Uri.parse(str);
        mi5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ja(yd2 yd2Var) {
        kr8 kr8Var;
        if (this.Hd.f && (kr8Var = this.Qd) != null && kr8Var.n == yd2Var) {
            Editable text = kr8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().n4.a0.f()) {
                pia B = pia.B(this.currentAccount);
                fc7 messageObject = yd2Var.getMessageObject();
                mr8 attachedMedia = this.Qd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia q1 = fc7.q1(messageObject);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        long E0 = fc7.E0(messageObject.k);
                        messageObject.i1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) q1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Z(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof qr8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((qr8) attachedMedia).c);
                            pia.W(B.getAccountInstance(), arrayList, E0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof wr8) {
                            wr8 wr8Var = (wr8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) wr8Var.b, null, null, null, false, false, wr8Var.c);
                        } else if (attachedMedia instanceof tr8) {
                            tL_inputPollAnswer.input_media = c6c.h(((tr8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof rr8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((rr8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ia();
                return;
            }
            bm.D3(this.Qd.a);
        }
    }

    public final void Jb(int i, View view) {
        view.setBackground(p0c.f0(i, view, this.n1, this.Ia));
        this.m1.d(view, this.n1, new yn0((byte) 24), false);
    }

    public final void Jc() {
        bm.e0(this.B0, new va((byte) 2, this, P7()));
    }

    public final void Jd() {
        int i;
        r7 r7Var = this.p0;
        if (r7Var == null) {
            return;
        }
        if (getMessagesController().l4.z(a()) && getMessagesController().l4.t(a())) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.e(i);
    }

    @Override
    public final boolean K() {
        return this.D8;
    }

    public final boolean K4(fc7 fc7Var) {
        if (!X7()) {
            TLRPC.Message message = fc7Var.k;
            if ((message == null || !message.noforwards) && !fc7Var.p4() && !fc7Var.c5()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.p6[i].clear();
            this.q6[i].clear();
            this.r6[i].clear();
        }
        z7();
        ld(0, true);
        Ld(z);
        yd();
    }

    public final rg0 K6(int i, boolean z) {
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            int childCount = yr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.B0.getChildAt(i2);
                fc7 a = hae.a(childAt);
                if (a != null && a.i1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.T9 - this.V9) - bm.M(4.0f) || childAt.getY() > this.B0.getMeasuredHeight() - this.fb) {
                            return null;
                        }
                    }
                    return (rg0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void K7(int i) {
        wt3 wt3Var;
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.I) != null) {
            if (q7e.a(i, 4)) {
                h55 e = this.glassEngine.e();
                float M = bm.M(48.0f);
                float M2 = bm.M(48.0f);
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
                e.b(this.B0.getY(), this.B0.getWidth(), this.B0.getY() + this.B0.getHeight());
                wt3Var.h(e);
            }
            nu1 nu1Var = this.n1;
            wt3Var.e(nu1Var.h0, nu1Var.getWidth(), this.n1.getHeight());
        }
    }

    public final void K8() {
        fc7 fc7Var;
        fc7 fc7Var2;
        hc7 hc7Var;
        ArrayList arrayList;
        String a0;
        this.z5 = null;
        byte b = this.sc;
        if (b == 2) {
            this.E5 = null;
            this.G5 = null;
            jc7 jc7Var = this.y5;
            if (jc7Var != null) {
                jc7Var.f(null, null, this.m6, null);
            }
            C6();
        } else if (b == 3) {
            jc7 jc7Var2 = this.y5;
            if (jc7Var2 != null && !jc7Var2.c() && (hc7Var = this.y5.b) != null && (arrayList = hc7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    fc7 fc7Var3 = (fc7) this.y5.b.e.get(i);
                    if (j == 0) {
                        j2 = fc7.E0(fc7Var3.k);
                        j = fc7Var3.d1();
                    } else if (j != fc7Var3.d1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.G0 = true;
                if (j2 > 0) {
                    TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
                    if (Z1 != null) {
                        a0 = wi6.a0("CancelForwardPrivate", null, 2131752558, wi6.G(this.y5.b.e.size(), "MessagesBold", new Object[0]), yx2.m(0, Z1.first_name, Z1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = wi6.a0("CancelForwardChat", null, 2131752559, wi6.G(this.y5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                deVar.U = bm.W2(a0);
                deVar.S = wi6.G(this.y5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(wi6.M0(2131752557, null), new km1(this, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131744927, null), new km1(this, (byte) 1));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Z5 = null;
            jc7 jc7Var3 = this.y5;
            if (jc7Var3 != null) {
                int i2 = this.currentAccount;
                fc7 fc7Var4 = this.G5;
                if (fc7Var4 == this.n4) {
                    fc7Var2 = null;
                } else {
                    fc7Var2 = fc7Var4;
                }
                jc7Var3.e(i2, null, null, fc7Var2, this.E5, this.I5);
            }
            ps1 ps1Var = this.b0;
            ps1Var.M3 = null;
            ps1Var.N3 = false;
            A6();
            C6();
        } else {
            if (bf2.c0(this.e) && !this.y4 && (fc7Var = this.G5) != null) {
                long f2 = fc7.f2(this.currentAccount, fc7Var.k, true, false);
                if (f2 != 0) {
                    getMediaDataController().G(this.m6, f2, false);
                }
            }
            cc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void K9(g16 g16Var) {
        if (this.Qc == null) {
            return;
        }
        g16Var.v();
        X9(this.Qc, false, true);
        s11.t(getParentActivity(), Uri.parse(this.Qc.T0), true, false, false, null, null, false, pk7.u1(this.currentAccount).n4.P2.f, false, false);
    }

    public final void Ka(yd2 yd2Var) {
        jr8 jr8Var;
        int i;
        if (this.b0 != null) {
            mn0 mn0Var = this.Hd;
            if (!mn0Var.f && yd2Var.getMessageObject() != null) {
                nu1 nu1Var = this.n1;
                RectF rectF = bm.P;
                rwc.c(yd2Var, nu1Var, rectF);
                Rect rect = bm.Q;
                ee2 ee2Var = yd2Var.x2;
                if (ee2Var != null && (jr8Var = ee2Var.l) != null && ee2Var.s) {
                    rect.set(jr8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.n1.getMeasuredHeight() - this.B0.getPaddingBottom()) + this.Dd) - bm.M(2.0f)));
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (this.Qd == null) {
                        this.Qd = new kr8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.n1.indexOfChild(this.B0);
                        nu1 nu1Var2 = this.n1;
                        kr8 kr8Var = this.Qd;
                        if (indexOfChild >= 0) {
                            nu1Var2.addView(kr8Var, indexOfChild + 1, o6f.g());
                        } else {
                            nu1Var2.addView(kr8Var, o6f.g());
                        }
                    }
                    if (messageObject.Y3()) {
                        if (yd2Var.J2()) {
                            i = p0c.Yb;
                        } else {
                            i = p0c.dc;
                        }
                        this.U0 = i;
                    } else {
                        if (yd2Var.J2()) {
                            i = p0c.Zd;
                        } else {
                            i = p0c.Yd;
                        }
                        this.U0 = i;
                    }
                    this.Qd.setColor(getThemedColor(i));
                    this.Qd.setCellToWatch(yd2Var);
                    ((mn0) this.Qd.b.b).a(false, false);
                    this.Qd.setAnimatedVisibility(mn0Var.e);
                    this.Qd.b.setOnClickListener(new v17(new ko1(this, (byte) 12), (byte) 24));
                    kr8 kr8Var2 = this.Qd;
                    kr8Var2.s = new ko1(this, (byte) 13);
                    b00 b00Var = kr8Var2.a;
                    b00Var.setOnKeyListener(new y6(this, (byte) 1));
                    b00Var.setOnEditorActionListener(new t6(this, (byte) 5));
                    this.b0.u7 = b00Var;
                    bm.h3(new um7(this, measuredHeight, b00Var, (byte) 12), 100L);
                    mn0Var.a(true, true);
                }
            }
        }
    }

    public final void Kb(boolean z) {
        Lb(z, false, true);
    }

    public final void Kc(boolean z) {
        if (!getMessagesController().r2(this.m6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.m6, c(), true);
                return;
            }
            ry0 C = dk.C(this.m6, c(), this.Ia, this);
            boolean V7 = V7();
            C.g0 = V7;
            C.h = V7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.m6, c(), false);
        if (!z) {
            j41.z(this, 4, 0, this.Ia).j();
        }
    }

    public final void Kd(dqc dqcVar) {
        int i;
        int i2;
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            if (!this.S4 && this.e8 != null) {
                int childCount = yr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.B0.getChildAt(i3);
                    if (childAt instanceof yd2) {
                        fc7 messageObject = ((yd2) childAt).getMessageObject();
                        fc7 fc7Var = this.e8;
                        if (messageObject == fc7Var) {
                            ArrayList arrayList = this.N6;
                            if (arrayList.indexOf(fc7Var) >= 0) {
                                i = arrayList.indexOf(this.e8) + this.E0.K;
                                i2 = g7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.B0.getChildCount();
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.B0.getChildAt(i4);
                if (childAt2 instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt2;
                    fc7 messageObject2 = yd2Var.getMessageObject();
                    if (((Boolean) dqcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        yd2Var.L3(messageObject2, yd2Var.getCurrentMessagesGroup(), yd2Var.U2(), yd2Var.V2(), yd2Var.L2(), yd2Var.P2());
                        iu1 iu1Var = this.E0;
                        this.B0.getClass();
                        iu1Var.L(RecyclerView.U(yd2Var));
                    }
                }
            }
            if (i != -1) {
                this.D0.g1(i, i2);
            }
        }
    }

    public final boolean L4() {
        if (!Z7() && !getMessagesController().C2(a())) {
            if ((!getMessagesController().w2(a()) || this.y4) && getMessagesController().O1(a()) <= 0 && this.h == null) {
                ts1 ts1Var = this.e1;
                if (ts1Var == null || ts1Var.getVisibility() != 0) {
                    if (!i8() || this.y4) {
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

    public final void L5(boolean z) {
        this.l9 = z;
        o8 o8Var = this.k9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.ld;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.ld.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.ld = ofFloat;
            ofFloat.addUpdateListener(new vm1(this, (byte) 4));
            this.ld.setDuration(150L);
            this.ld.start();
        }
    }

    public final li2 L6(TL_wallet.walletTransaction wallettransaction) {
        if (this.B0 != null && this.E0 != null) {
            for (int i = 0; i < this.B0.getChildCount(); i++) {
                View childAt = this.B0.getChildAt(i);
                if (childAt instanceof li2) {
                    li2 li2Var = (li2) childAt;
                    if (li2Var.E0 != null && c.W(li2Var.getMessageObject(), wallettransaction)) {
                        return li2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.N6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.W((fc7) arrayList.get(i2), wallettransaction)) {
                    this.B0.I0();
                    this.D0.g1(this.E0.K + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void L7() {
        if (!this.ha) {
            this.ha = true;
            nu1 nu1Var = this.n1;
            if (nu1Var != null) {
                nu1Var.invalidate();
            }
            yr1 yr1Var = this.B0;
            if (yr1Var != null) {
                yr1Var.invalidate();
            }
        }
        UndoView undoView = this.O3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(r7(gec.c) + this.V.getInputBubbleHeight() + this.w.d() + bm.M(16.0f));
        }
        G5();
    }

    public final void L8(defpackage.rs1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.L8(rs1, boolean[]):void");
    }

    public final boolean L9() {
        fc7 fc7Var = this.Qc;
        if (fc7Var == null) {
            return false;
        }
        if (bm.g(fc7Var.T0)) {
            new j41(u21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void La(rg0 rg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        vf9 d = vf9.d(reactionCount.reaction);
        if (hae.c(rg0Var)) {
            fc7 b = hae.b(rg0Var);
            vb(rg0Var, b, null, null, f, f2, d, false, false, false, false);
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
                boolean z3 = this.E0.O;
                if (z3) {
                    fc7 fc7Var = (fc7) this.H6[0].get(b.i1());
                    if (fc7Var != null && (message = fc7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.G3 != null) {
                    Wc(false);
                }
            }
            if (this.E0.O && !b.A2(this.G3)) {
                ac7 s7 = s7(b);
                if (s7 != null) {
                    ArrayList arrayList = s7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().R1(((fc7) arrayList.get(i)).i1());
                    }
                } else {
                    getMediaDataController().R1(b.i1());
                }
                tk7 tk7Var = this.c4;
                if (tk7Var != null) {
                    tk7Var.f();
                }
                Wc(true);
            }
        }
    }

    public final void Lb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Lb(boolean, boolean, boolean):void");
    }

    public final void Lc(r7 r7Var, boolean z) {
        Set set;
        if (r7Var != null) {
            if (z) {
                set = this.W0;
            } else {
                set = this.V0;
            }
            set.add(r7Var);
        }
    }

    public final void Ld(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ld(boolean):void");
    }

    @Override
    public final long M() {
        return this.e7;
    }

    public final boolean M4() {
        if (this.h == null) {
            ts1 ts1Var = this.e1;
            if (ts1Var == null || ts1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long M5(fc7 fc7Var) {
        if (this.h4 == 3) {
            return 0L;
        }
        if (bf2.c0(this.e) && !this.y4 && fc7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = fc7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return fc7.f2(this.currentAccount, fc7Var.k, bf2.c0(this.e), false);
        }
        return this.t4;
    }

    public final void M6() {
        TLRPC.User Z1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        de deVar;
        if (this.D7) {
            return;
        }
        this.D7 = true;
        yz yzVar = new yz(this, (byte) 23);
        pk7 messagesController = getMessagesController();
        long j = this.m6;
        an1 an1Var = new an1(this, (byte) 28);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(-j));
            if (M0 != null) {
                arrayList = M0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (Z1 = messagesController.Z1(Long.valueOf(j))) != null) {
                arrayList = Z1.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.J2(arrayList) && !messagesController.P4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = bm.X(LaunchActivity.L1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.L1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                deVar = null;
            } else {
                deVar = new de(3, null, parentActivity);
            }
            if (deVar != null) {
                deVar.r(200L);
            }
            messagesController.R0(new jz5(messagesController, deVar, this, an1Var, j, yzVar));
            return;
        }
        yzVar.run();
    }

    public final void M7() {
        boolean z;
        Rect rect;
        if (this.n1 != null) {
            if (this.Qb <= 0 && this.Rb <= 0) {
                z = false;
            } else {
                z = true;
            }
            zy zyVar = this.w;
            float c = zyVar.c();
            nqc nqcVar = zyVar.b;
            int max = (int) Math.max(0.0f, (c * nqcVar.a) - bm.M(29.0f));
            nu1 nu1Var = this.n1;
            lya lyaVar = nu1Var.M;
            Rect rect2 = this.Rd;
            if (lyaVar != null) {
                rect2.set(0, 0, nu1Var.getMeasuredWidth(), this.n1.getMeasuredHeight() - max);
                this.n1.M.setClipBounds(rect2);
            }
            if (this.B0 != null) {
                rect2.set(0, 0, this.n1.getMeasuredWidth(), this.n1.getMeasuredHeight() - max);
                rect2.offset(0, -this.B0.getTop());
                yr1 yr1Var = this.B0;
                if (yr1Var.f1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                yr1Var.setClipBounds(rect);
            }
            if (this.a0 != null) {
                rect2.set(0, 0, this.n1.getMeasuredWidth(), this.n1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(zyVar.w, zyVar.c() * nqcVar.a) - bm.M(29.0f))));
                j02 j02Var = this.a0;
                if (z) {
                    rect2 = null;
                }
                j02Var.setClipBounds(rect2);
            }
        }
    }

    public final void M8() {
        kn5.h.a();
        showDialog(new a45(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void M9() {
        if (bm.g(this.Qc.W0)) {
            new j41(u21.a(getParentActivity()), this.resourceProvider).i(wi6.M0(2131743671, null)).j();
        }
    }

    public final void Ma(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ma(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Mb(int i, int i2, String str) {
        this.g8 = i;
        this.i8 = true;
        this.j8 = 0L;
        this.k8 = str;
        this.n8 = i2;
        this.h8 = true;
    }

    public final void Mc(fc7 fc7Var) {
        if (fc7Var == null) {
            return;
        }
        b41 b41Var = this.Q3;
        if (b41Var != null) {
            b41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.w5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(fc7Var.i1()));
        int i = this.f5;
        getNotificationCenter().k(xw7.v0, Long.valueOf(this.m6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.f5 - 1), Boolean.valueOf(this.h5));
        this.Q3 = j41.B(this, false, new rw6(this, arrayList2, arrayList, i, (byte) 11), new kn1(this, fc7Var, (byte) 2), this.Ia).j();
    }

    public final boolean N4(fc7 fc7Var) {
        if (this.h4 != 8) {
            if (fc7Var != null) {
                if (bf2.c0(this.e)) {
                    TLRPC.TL_forumTopic g = getMessagesController().j4.g(this.e.id, fc7.f2(this.currentAccount, fc7Var.k, true, false));
                    if (this.h4 == 8 || (g != null && (!g.closed || bf2.i(this.currentAccount, this.e, g)))) {
                        return true;
                    }
                    return false;
                } else if (!bf2.p0(this.e) || !bf2.A(this.currentAccount, this.e, 24) || fc7.y1(fc7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean N6() {
        boolean z;
        ac7 currentMessagesGroup;
        int childCount = this.B0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.B0.getChildAt(i);
            if ((childAt instanceof yd2) && (currentMessagesGroup = ((yd2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.N6.indexOf((fc7) o40.h(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        iu1 iu1Var = this.E0;
                        iu1Var.m(indexOf + iu1Var.K, currentMessagesGroup.d.size());
                        this.B0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!bm.S1()) {
            return true;
        }
        if (bm.R1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && !tr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new pe0(z));
        return false;
    }

    public final void N7() {
        this.Va = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void N8() {
        if (this.h4 == 0 && getMessagesController().n4.n3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void N9() {
        if (bm.g(this.Qc.X0)) {
            new j41(u21.a(getParentActivity()), this.resourceProvider).i(wi6.M0(2131743671, null)).j();
        }
    }

    public final void Na(int i, String str, CharacterStyle characterStyle, yd2 yd2Var, boolean z) {
        boolean z2;
        gzb gzbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String L0 = bm.L0(str, false);
            if ((this.h == null || getMessagesController().B2 == 1) && getMessagesController().n4.Q3.f.contains(L0)) {
                pia sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                tLMethod_messages_requestUrlAuth.url = str;
                tLMethod_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_requestUrlAuth, new qi2(sendMessagesHelper, tLMethod_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (!z && !bm.H3(str)) {
            if (i == 0) {
                s11.s(getParentActivity(), Uri.parse(str), true, true, Y9(yd2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.A8 == 0) {
                    z4 = true;
                }
                s11.s(parentActivity, parse, z4, true, Y9(yd2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.A8 == 0) {
                    z4 = true;
                }
                s11.s(parentActivity2, parse2, z4, true, Y9(yd2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(this, str, true, true, false, false, Y9(yd2Var, characterStyle), null, this.Ia);
            }
        } else {
            if ((characterStyle instanceof elc) && (gzbVar = ((elc) characterStyle).a) != null && (gzbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dk.o0(this, str, true, true, true, z2, Y9(yd2Var, characterStyle), null, this.Ia);
        }
    }

    public final void Nb(long j) {
        this.t4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new fc7(this.currentAccount, tL_message, false, false);
    }

    public final void Nc() {
        boolean a8 = a8();
        SparseArray[] sparseArrayArr = this.p6;
        if (!a8) {
            if (this.actionBar.C() && this.r1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.r1.c(wi6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        us1 us1Var = this.F0;
        if (size == 0) {
            us1Var.setText(wi6.M0(2131745803, null));
            this.F0.setAlpha(0.5f);
            this.F0.setEnabled(false);
            return;
        }
        us1Var.setText(wi6.a0(null, null, 2131745804, wi6.G(size, "messages", new Object[0])));
        this.F0.setAlpha(1.0f);
        this.F0.setEnabled(true);
    }

    public final void O4(final boolean z, final boolean z2, final boolean z3) {
        TLMethod_channels_editChannelNews tLMethod_channels_editChannelNews;
        if (!this.yb && W7()) {
            this.yb = true;
            if (z2) {
                this.zb = true;
            }
            this.F0.setEnabled(false);
            Yb(true, true);
            final long j = this.e.id;
            if (z2) {
                TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                tLMethod_channels_leaveChannel.channel = getMessagesController().h1(j);
                tLMethod_channels_editChannelNews = tLMethod_channels_leaveChannel;
            } else {
                TLMethod_channels_editChannelNews tLMethod_channels_editChannelNews2 = new TLMethod_channels_editChannelNews();
                tLMethod_channels_editChannelNews2.channel = getMessagesController().h1(j);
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
                        zv1Var.getMessagesController().b4(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLMethod tLMethod = tLMethod_channels_editChannelNews3;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            zv1.this.n8(z8, tL_error, tLObject, j2, z9, z6, z10, tLMethod);
                        }
                    });
                }
            });
        }
    }

    public final void O5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.O5():void");
    }

    public final void O6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && q5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.h4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.P9 = true;
                iu1 iu1Var = this.E0;
                if (iu1Var != null) {
                    iu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.m6, z, z2, z3, i, 0, this.n4, -1, j, i7(), this.z5);
            dk.q0(p0, this.Ia, this);
            if (p0 != 0) {
                bm.g3(new an1(this, (byte) 15));
            }
        }
    }

    public final void O7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.N6.isEmpty();
            if (getMessagesController().Q2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().m2(this.classGuid, a());
            }
        }
    }

    public final void O8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        pk7.u1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.m6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (bf2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = j36.p1;
            j36.A0(context, this, j41.b0(this), z);
        }
        Yb(false, true);
    }

    public final void O9(final defpackage.uk5[] r20, final defpackage.g16 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.O9(uk5[], g16):void");
    }

    public final void Oa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.fc7 r16, final org.telegram.tlgen.TLMethod_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.fc7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Oa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, fc7, org.telegram.tlgen.TLMethod_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, fc7):void");
    }

    public final void Ob(View view) {
        View view2 = this.d9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof im1)) {
                ((im1) view2).setInvalidateWithParent(null);
            }
            this.d9 = view;
            if (view instanceof im1) {
                ((im1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Oc() {
        Drawable q0;
        nu1 nu1Var = this.n1;
        if (nu1Var != null && this.Ga == null) {
            if (this.Ia.h == null || nu1Var.getBackgroundImage() == null) {
                if (this.n1.getBackgroundImage() == null || bm.S1()) {
                    if (R7()) {
                        q0 = this.n1.getCompactBackground();
                    } else {
                        q0 = p0c.q0();
                    }
                    nu1 nu1Var2 = this.n1;
                    if (!R7()) {
                        int i = p0c.a;
                    }
                    nu1Var2.P(q0);
                }
            }
        }
    }

    public final SpannableStringBuilder P4(boolean z) {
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
        } else if (getMessagesController().r2(this.m6, 0L, null)) {
            i2 = 2131232470;
        } else {
            i2 = 2131232474;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            gp2 gp2Var = new gp2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            gp2Var.c(bm.M(f));
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) wi6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            gp2 gp2Var2 = new gp2(2131232467, 2);
            gp2Var2.c(bm.M(18.0f));
            spannableStringBuilder.setSpan(gp2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void P5() {
        if (this.g2 == null && getParentActivity() != null) {
            e6();
            if (this.c1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.g2 = textView;
                textView.setGravity(17);
                this.g2.setTextSize(1, 14.0f);
                this.g2.setTypeface(bm.o());
                TextView textView2 = this.g2;
                int i = p0c.xi;
                r1c.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new gp2(2131232507, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) wi6.M0(2131745100, null));
                this.g2.setText(spannableStringBuilder);
                TextView textView3 = this.g2;
                int p1 = p0c.p1(0.1f, getThemedColor(i));
                int M = bm.M(3.0f);
                r1c.R(textView3, p0c.U(bm.M(15.0f), p1, M, M, M, M), null, r1c.K(0.1f, i), getResourceProvider());
                this.g2.setOnClickListener(new qm1(this, (byte) 15));
                cdf.b(this.g2, 0.04f, 1.5f);
                this.c1.addView(this.g2, o6f.r(-1, 36, 83));
                this.c1.i(12, this.g2);
                this.c1.h(this.g2);
            }
        }
    }

    public final bhd P6(bhd bhdVar) {
        l51 l51Var;
        rgd ngdVar;
        if (bhdVar != null && (l51Var = this.Z1) != null && ((l51Var.isShowing() && !this.Z1.N) || this.Z1.D1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ngdVar = new qgd(bhdVar);
            } else if (i >= 30) {
                ngdVar = new pgd(bhdVar);
            } else if (i >= 29) {
                ngdVar = new ogd(bhdVar);
            } else {
                ngdVar = new ngd(bhdVar);
            }
            ngdVar.c(8, hx5.e);
            ngdVar.j(8, false);
            return ngdVar.b();
        }
        return bhdVar;
    }

    public final boolean P7() {
        if (this.h2 != null && this.t4 == 0) {
            return true;
        }
        return false;
    }

    public final void P8(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        sm0 sm0Var;
        v55 v55Var;
        im0 k;
        w02 w02Var;
        String str;
        if (getParentActivity() != null && this.ra == 0.0f) {
            if (this.h4 == 3) {
                Bundle bundle = new Bundle();
                long d7 = d7();
                if (d7 >= 0) {
                    bundle.putLong("user_id", d7);
                } else {
                    bundle.putLong("chat_id", -d7);
                }
                presentFragment(new zv1(bundle));
                return;
            }
            boolean z4 = false;
            if (a8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.p6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                Yb(true, true);
                byte[] bArr = this.l4;
                String str2 = this.m4;
                lm1 lm1Var = new lm1(this, (byte) 0);
                int i6 = mm9.r1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    mm9.z0(currentAccount, parentActivity, a, false, false, arrayList, j41.b0(this), getResourceProvider(), bArr, str2, lm1Var);
                }
            } else if (this.h4 == 2) {
                finishFragment();
                ju1 ju1Var = this.r9;
                if (this.F0.getTag() == null) {
                    z4 = true;
                }
                ju1Var.t(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Kc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.z8;
                            this.z8 = null;
                            getMessagesController().w5(new mm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
                        String M0 = wi6.M0(2131754050, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        alertDialog$Builder.j(wi6.M0(2131747424, null), new km1(this, (byte) 2));
                        deVar.S = wi6.M0(2131689472, null);
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        showDialog(deVar);
                        return;
                    }
                }
                if (moc.B(user)) {
                    Kc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.z8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().P4(this.z8, this.f);
                    } else {
                        getSendMessagesHelper().q0(nia.b("/start", this.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.z8 = null;
                    Sc(false);
                    return;
                }
                if (bf2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.yb) {
                            if (bf2.r0(chat) && (!W7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Yb(true, true);
                                    pk7.u1(this.currentAccount).j(this.e.id, znc.h(this.currentAccount).f(), 0, null, null, true, new yz(this, (byte) 5), new n11(this, context, (byte) 11), null, W7());
                                    return;
                                }
                                eq1 eq1Var = this.e6;
                                if (eq1Var != null) {
                                    bm.r(eq1Var);
                                    this.e6 = null;
                                }
                                boolean W7 = W7();
                                Yb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new om1(this, W7, (byte) 0), null, null, W7);
                                xw7.e().k(xw7.Q4, new Object[0]);
                                m7 m7Var = this.a2;
                                if (m7Var != null && (w02Var = this.c1) != null && w02Var.e(m7Var) && this.d2.getVisibility() != 8 && this.d2.getTag(2131296587) != null) {
                                    pk7.u1(this.currentAccount).Z3.edit().putInt("dialog_bar_vis3" + this.m6, 3).commit();
                                    getNotificationCenter().k(xw7.S0, Long.valueOf(this.m6));
                                    return;
                                }
                                return;
                            } else if (W7() && this.Ab && this.e.in_news) {
                                this.Ab = false;
                                bm.r(this.Eb);
                                this.Db = true;
                                O4(false, false, false);
                                return;
                            } else if (W7()) {
                                if (W7() && !this.yb && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean r2 = getMessagesController().r2(this.m6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(this.m6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    f10 f10Var = this.wb;
                                    if (f10Var == null || !((mxa) f10Var.d).e(f10Var)) {
                                        b41 b41Var = this.xb;
                                        if (b41Var != null) {
                                            if (b41Var.m) {
                                                b41Var.b();
                                            }
                                            this.xb = null;
                                        }
                                        f10 f10Var2 = this.wb;
                                        if (f10Var2 == null) {
                                            mxa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                y55 y55Var = this.L;
                                                if (y55Var != null) {
                                                    y55 y55Var2 = this.K;
                                                    if (y55Var2 == null) {
                                                        y55Var2 = y55Var;
                                                    }
                                                    v55 v55Var2 = new v55(y55Var2, y55Var);
                                                    sm0Var = new sm0(v55Var2, v55Var2, v55Var2);
                                                    sm0Var.k = true;
                                                    sm0Var.j = R6();
                                                    rwc rwcVar = this.m1;
                                                    zv1 zv1Var = this.Ha;
                                                    if (zv1Var == null) {
                                                        zv1Var = this;
                                                    }
                                                    nu1 nu1Var = zv1Var.n1;
                                                    sm0Var.h = rwcVar;
                                                    sm0Var.i = nu1Var;
                                                    sm0Var.g = this.G;
                                                    v55Var = v55Var2;
                                                } else {
                                                    sm0Var = this.N;
                                                    v55Var = null;
                                                }
                                                sm0 sm0Var2 = sm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = v7e.k(this.Ia);
                                                }
                                                f10Var2 = new f10(this.e1, new ys1(this), simpleMenuOverlay, sm0Var2, v55Var, k, this.x, this.Ia);
                                                this.wb = f10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) f10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (r2) {
                                                i3 = 2131232276;
                                                i4 = 2131752302;
                                            } else {
                                                i3 = 2131231517;
                                                i4 = 2131752380;
                                            }
                                            f10Var2.d(i3, wi6.M0(i4, null), false, new om1(this, r2, (byte) 1));
                                        }
                                        if (z5) {
                                            f10Var2.d(2131232035, wi6.M0(2131752498, null), false, new an1(this, (byte) 7));
                                            f10Var2.d(2131232209, wi6.M0(2131752274, null), true, new an1(this, (byte) 8));
                                        } else {
                                            if (z3) {
                                                i = 2131232423;
                                                i2 = 2131743392;
                                            } else {
                                                i = 2131232065;
                                                i2 = 2131754157;
                                            }
                                            f10Var2.d(i, wi6.M0(i2, null), false, new om1(this, z3, (byte) 2));
                                            f10Var2.d(2131232104, wi6.M0(2131752275, null), true, new an1(this, (byte) 9));
                                        }
                                        ts1 ts1Var = (ts1) f10Var2.b;
                                        mxa mxaVar = (mxa) f10Var2.d;
                                        if (!mxaVar.e(f10Var2) && ts1Var.getContainer().isAttachedToWindow() && ts1Var.getContainer().getWidth() != 0) {
                                            f10Var2.w = null;
                                            mxaVar.setOnClosed(new ys0(f10Var2, (byte) 28));
                                            mxaVar.f(f10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Kc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.u8;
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
                dk.r(this, false, chat2, user3, z2, true, false, z, new km1(this, (byte) 3));
            }
        }
    }

    public final void P9() {
        if (this.Qc == null) {
            return;
        }
        uk5[] uk5VarArr = {uk5.V0(getParentActivity(), this, this.resourceProvider, new y0(this, uk5VarArr, (byte) 18))};
    }

    public final void Pa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Pa(java.util.ArrayList, boolean):void");
    }

    public final void Pc() {
        TLRPC.User user;
        boolean z;
        if (this.k0 != null && (user = this.f) != null && this.h == null && user.bot) {
            kp6 kp6Var = this.y8;
            boolean z2 = false;
            if (kp6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < kp6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) kp6Var.n(i);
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
            t7 t7Var = this.k0;
            if (z2) {
                t7Var.S(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.k0;
            if (z) {
                t7Var2.S(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    public final void Q4(boolean z) {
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.h4 != 0 || this.t4 != 0 || (chatFull = this.u8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (moc.z(user) || (this.h == null && ((userFull = this.v8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.f0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            sr1 sr1Var = this.q1;
            if (sr1Var != null) {
                sr1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.f0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            sr1 sr1Var2 = this.q1;
            if (sr1Var2 != null) {
                sr1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.w0;
        if (r7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        sr1 sr1Var3 = this.q1;
        if (sr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            sr1Var3.setCommunityItemVisible(z2);
            final sr1 sr1Var4 = this.q1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = sr1Var4.F;
            ImageView imageView2 = sr1Var4.E;
            if (imageView2 != null && imageView != null) {
                sr1Var4.n0 = z3;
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
                                    sr1 sr1Var5 = sr1Var4;
                                    if (!z5) {
                                        sr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sr1 sr1Var6 = sr1Var4;
                                    if (!z6) {
                                        sr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var6.getClass();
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
                                    sr1 sr1Var5 = sr1Var4;
                                    if (!z5) {
                                        sr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    sr1 sr1Var6 = sr1Var4;
                                    if (!z6) {
                                        sr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        sr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.q1.g(encryptedChat2.ttl, z);
            } else {
                TLRPC.UserFull userFull2 = this.v8;
                if (userFull2 != null) {
                    this.q1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.u8;
                    if (chatFull3 != null) {
                        this.q1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.v0 != null && (chatFull2 = this.u8) != null) {
            if (!chatFull2.can_delete_channel && bf2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || bf2.t0(chat4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.v0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        s();
    }

    public final void Q5() {
        if (this.c1 != null && this.l2 == null && getParentActivity() != null) {
            up0 up0Var = new up0(getParentActivity(), this.Ia);
            this.l2 = up0Var;
            this.c1.addView(up0Var, o6f.o(-1, -2));
            this.c1.i(10, this.l2);
            this.c1.h(this.l2);
        }
    }

    public final ArrayList Q6() {
        iu1 iu1Var = this.E0;
        if (iu1Var != null) {
            return iu1Var.Q;
        }
        return null;
    }

    public final void Q8(ArrayList arrayList, long j, g5a g5aVar, boolean z, int i) {
        if (z) {
            pia.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            bm.h3(new ep0(this, j, (byte) 5), 400L);
            g5aVar.dismiss();
        }
    }

    public final void Q9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        yv8 yv8Var = new yv8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            yv8Var.u2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        mf0 mf0Var = new mf0(getParentActivity());
        om omVar = new om(bm.M(160.0f), 4, mf0Var, false);
        mf0Var.setImageDrawable(omVar);
        mf0Var.addOnAttachStateChangeListener(new lq1(omVar, (byte) 0));
        omVar.j(j, false);
        yv8Var.v2 = true;
        yv8Var.s2 = mf0Var;
        showDialog(yv8Var);
    }

    public final void Qa(View view, float f, float f2, boolean z) {
        fc7 fc7Var;
        int i;
        int i2;
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            fc7Var = yd2Var.getMessageObject();
            yd2Var.h1 = f;
            yd2Var.i1 = f2;
            wa7 wa7Var = yd2Var.lb;
            float f3 = yd2Var.i1;
            wa7Var.h = yd2Var.getTranslationX() + f;
            wa7Var.i = f3;
            wa7Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof im1) {
            fc7Var = ((im1) view).getMessageObject();
        } else {
            fc7Var = null;
        }
        int Y6 = Y6(fc7Var);
        if ((fc7Var == null || ((i2 = fc7Var.D) != 30 && i2 != 18 && i2 != 25)) && Y6 >= 2 && Y6 != 20 && Y6 != 21) {
            if (fc7Var == null || ((i = fc7Var.D) != 27 && i != 30 && !fc7Var.h5() && !fc7Var.A4() && !fc7.m3(fc7Var.k))) {
                C4(fc7Var, z, true);
                Nc();
                Ld(false);
            }
        }
    }

    public final void Qb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.s4 = tL_forumTopic;
        this.q4 = arrayList;
        fc7 fc7Var = (fc7) o40.h(1, arrayList);
        this.n4 = fc7Var;
        this.G5 = fc7Var;
        this.B4 = i2;
        this.C4 = i3;
        this.D4 = Math.max(1, i2);
        this.t4 = this.n4.i1();
        this.u4 = i;
        this.v4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.y4 = z;
        fc7 fc7Var2 = this.G5;
        TLRPC.MessageFwdHeader messageFwdHeader = fc7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.w4 = z2;
        if (z) {
            fc7Var2.p = true;
        }
        md();
        Ed(false);
        Sc(false);
    }

    public final void Qc(lr0 lr0Var) {
        String charSequence;
        if (pk7.u1(this.currentAccount).l4.s()) {
            CharSequence text = lr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            f6f.b(charSequence, new cf(this, lr0Var, text, (byte) 10), new bf1(lr0Var, (byte) 4), false);
            return;
        }
        lr0Var.setClickable(false);
    }

    public final void R4() {
        if (this.tb) {
            return;
        }
        if (a8()) {
            bm.Y2(getParentActivity(), this.classGuid);
        } else {
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    public final void R5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Z1 == null) {
            l51 l51Var = new l51(this, getParentActivity(), this, this.Ia, (byte) 1);
            this.Z1 = l51Var;
            l51Var.a1 = a();
            l51 l51Var2 = this.Z1;
            l51Var2.o1 = true;
            l51Var2.d3 = new rt1(this);
        }
    }

    public final x45 R6() {
        zv1 zv1Var = this.Ha;
        if (zv1Var != null) {
            return zv1Var.R6();
        }
        return this.glassEngine;
    }

    public final boolean R7() {
        if (!hqa.B0) {
            if (!this.Wb || hqa.E0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void R8(tw0 tw0Var, String str) {
        if (pk7.u1(this.currentAccount).S2(true)) {
            tw0Var.run();
            s11.o(getParentActivity(), str, false, null);
            return;
        }
        dk.l0(getParentActivity(), this.Ia, str, true, new so1((byte) 0, tw0Var, this, str));
    }

    public final void R9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        a9b v = a9b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Ra(int i) {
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
                File r0 = bm.r0(null, false);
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
                    this.q8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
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
                if (bf2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                ei8 ei8Var = new ei8(0, z, true, this);
                if (this.h4 == 9) {
                    ei8Var.J = (byte) 1;
                    ei8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !bf2.N(chat) && this.e.slowmode_enabled) {
                        ei8Var.J = (byte) 10;
                        ei8Var.K = true;
                    } else {
                        if (this.I5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        ei8Var.J = b;
                        ei8Var.K = z2;
                    }
                }
                ei8Var.Y = new vx9(this, (byte) 20);
                presentFragment(ei8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = bm.t0(false);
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
                        this.q8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Rb(ViewGroup viewGroup) {
        if (this.k0 != null && !this.inPreviewMode && !this.tb && this.Ha == null && (this.fragmentView instanceof FrameLayout)) {
            y55 y55Var = this.L;
            if (y55Var != null) {
                y55 y55Var2 = this.K;
                if (y55Var2 == null) {
                    y55Var2 = y55Var;
                }
                v55 v55Var = new v55(y55Var2, y55Var);
                sm0 sm0Var = new sm0(v55Var, v55Var, v55Var);
                sm0Var.k = true;
                sm0Var.j = R6();
                sm0Var.h = this.m1;
                sm0Var.i = viewGroup;
                sm0Var.g = this.G;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = sm0Var;
                aVar.Y0 = v55Var;
            }
            this.actionBar.setMenuRise(bm.M(8.0f));
            this.k0.setSubMenuOverlayProvider(new pm1(this, (byte) 0));
        }
    }

    public final void Rc() {
        if (this.h2 == null) {
            return;
        }
        float d = this.w.d();
        this.h2.setSideMenuBackgroundMarginBottom(((this.V.getInputBubbleHeight() + bm.M(9.0f)) - bm.M(5.0f)) + d);
    }

    public final void S4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.S4():void");
    }

    public final void S5(fc7 fc7Var, ac7 ac7Var, boolean z) {
        an1 an1Var;
        if (fc7Var == null) {
            SparseArray[] sparseArrayArr = this.p6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.u8;
        long j = this.e7;
        int c = (int) c();
        int i = this.h4;
        an1 an1Var2 = new an1(this, (byte) 21);
        if (z) {
            an1Var = new an1(this, (byte) 22);
        } else {
            an1Var = null;
        }
        an1 an1Var3 = an1Var;
        dk.y(this, user, chat, encryptedChat, chatFull, j, fc7Var, this.p6, ac7Var, c, i, null, an1Var2, an1Var3, this.Ia);
    }

    public final ac7 S6(long j) {
        return (ac7) this.Q6.f(j);
    }

    public final boolean S7() {
        if (!bf2.c0(this.e) || this.y4) {
            if (bf2.p0(this.e) && c() == 0 && !this.j4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void S8(tw0 tw0Var, String str) {
        if (pk7.u1(this.currentAccount).S2(false)) {
            tw0Var.run();
            getParentActivity();
            s11.p(str);
            return;
        }
        dk.l0(getParentActivity(), this.Ia, str, false, new so1((byte) 1, tw0Var, this, str));
    }

    public final void S9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = wi6.M0(2131745883, null);
        if (bf2.p0(this.e)) {
            i = 2131745887;
        } else {
            i = 2131745888;
        }
        SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, i, qi3.s(j)));
        if (l.longValue() > 0) {
            str = wi6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        dk.f0(parentActivity, M0, W2, str, wi6.M0(2131751773, null), new ap1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Sa(int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Sa(int):void");
    }

    public final void Sb() {
        bm.E3(5.0f, this.B0, null);
        cy0.APP_ERROR.a();
        ps1 ps1Var = this.b0;
        for (int i = 0; i < ps1Var.getChildCount(); i++) {
            bm.E3(5.0f, ps1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            bm.E3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Sc(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Sc(boolean):void");
    }

    public final void T4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Md.b)[i];
            float f2 = (1.0f - this.Hd.e) * (1.0f - this.Fd.e) * f;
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

    public final void T5(boolean z) {
        TLRPC.User user;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.User user2;
        TLRPC.Chat chat;
        int i;
        TL_account.TL_businessIntro tL_businessIntro2;
        if ((this.g1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.g1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.g1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.n1.addView(this.g1, 3, o6f.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.g1.setTranslationX(m7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.E0.O) {
                TextView textView = new TextView(getParentActivity());
                this.r2 = textView;
                textView.setText(wi6.M0(2131747807, null));
                this.r2.setTextSize(1, 14.0f);
                this.r2.setGravity(17);
                r1c.X(this.r2, p0c.Tc, getResourceProvider());
                Jb(bm.M(6.0f), this.r2);
                this.r2.setTypeface(bm.o());
                this.r2.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(3.0f));
                this.g1.addView(this.r2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (Z7()) {
                dc9 dc9Var = new dc9(getParentActivity(), this.h4, this.t4, this.g4, getResourceProvider());
                this.k1 = dc9Var;
                Jb(bm.M(24.0f), dc9Var);
                this.g1.addView(this.k1, o6f.e(-2, -2, 17));
            } else if (this.h4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.f4;
                k0c resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i3 = p0c.Tc;
                p0c.u0(i3, resourceProvider);
                p0c.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, o6f.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                r1c.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(bm.M(208.0f));
                textView2.setText(bm.W2(wi6.M0(2131752677, null)));
                linearLayout.addView(textView2, o6f.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                r1c.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(bm.M(208.0f));
                String str2 = tL_businessChatLink.link;
                x51[] x51VarArr = x51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(p0c.X(503316480, 503316480, 5, 5));
                textView3.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, o6f.t(-2, -2, 49, 17, 0, 17, 17));
                this.l1 = linearLayout;
                Jb(bm.M(24.0f), linearLayout);
                this.g1.addView(this.l1, o6f.e(-2, -2, 17));
            } else if ((this.fa != null && this.f != null && !this.n) || (this.v8 != null && a() != getUserConfig().e() && ((this.v8.contact_require_premium && !getUserConfig().p()) || this.v8.send_paid_messages_stars > a9b.v(this.currentAccount, false).m().amount))) {
                yb2 yb2Var = new yb2(getParentActivity(), this.currentAccount, this.fa, this.Ia);
                this.i1 = yb2Var;
                Jb(bm.M(16.0f), yb2Var);
                ad();
                this.i1.setListener(new aq1(this, (byte) 4));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.h1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.h1.setGravity(17);
                this.h1.addView(this.i1, o6f.e(-2, -2, 17));
                this.g1.addView(this.h1, o6f.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.v8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.i1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.i1.setSticker(this.v8.business_intro.sticker);
                }
                Zc();
            } else if (this.h == null) {
                if (this.y4 && this.h4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    nu1 nu1Var = this.n1;
                    xv1 xv1Var = this.Ia;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    linearLayout3.setBackground(p0c.f0(bm.M(18.0f), linearLayout3, nu1Var, xv1Var));
                    linearLayout3.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                    linearLayout3.setOrientation(1);
                    mf0 mf0Var = new mf0(parentActivity2);
                    if (p0c.g1(xv1Var)) {
                        i = p0c.Da;
                    } else {
                        i = p0c.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    vu8.w(textView4, 1, 15.0f);
                    r1c.X(textView4, i, xv1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(bm.M(210.0f));
                    textView4.setText(wi6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    r1c.X(textView5, i, xv1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(bm.M(160.0f));
                    textView5.setText(wi6.M0(2131743498, null));
                    linearLayout3.addView(mf0Var, o6f.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, o6f.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, o6f.r(-2, -2, 1));
                    TLRPC.Document W = uz6.e0(znc.t0).W("🥳");
                    if (W != null) {
                        tsb d = os3.d(W.thumbs, p0c.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        mf0Var.o(gu5.b(W), null, "tgs", d, null);
                    }
                    this.g1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!i8() && this.h4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !bf2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    nu1 nu1Var2 = this.n1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    ba2 ba2Var = new ba2(parentActivity3, nu1Var2, i2, this.Ia);
                    this.o1 = ba2Var;
                    this.g1.addView(ba2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.o1.setStatusText(bm.W2(wi6.M0(2131749110, null)));
                    }
                } else {
                    if (i8() && this.h4 == 0) {
                        str = this.w4 ? wi6.M0(2131747823, null) : wi6.M0(2131747765, null);
                    } else if (this.h4 == 1) {
                        str = wi6.M0(2131747758, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && pk7.L2(user3)) {
                                str = wi6.M0(2131749221, null);
                            }
                        }
                        if (this.h4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = wi6.M0(2131747790, null);
                        }
                    }
                    if (str == null) {
                        yb2 yb2Var2 = new yb2(getParentActivity(), this.currentAccount, this.fa, this.Ia);
                        this.i1 = yb2Var2;
                        Jb(bm.M(16.0f), yb2Var2);
                        ad();
                        this.i1.setListener(new aq1(this, (byte) 5));
                        TLRPC.UserFull userFull2 = this.v8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.i1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.i1.setSticker(this.v8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.h1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.h1.setGravity(17);
                        this.h1.addView(this.i1, o6f.e(-2, -2, 17));
                        this.g1.addView(this.h1, o6f.e(-1, -2, 17));
                        Zc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.r2 = textView6;
                    textView6.setText(str);
                    this.r2.setTextSize(1, 14.0f);
                    this.r2.setGravity(17);
                    r1c.X(this.r2, p0c.Tc, getResourceProvider());
                    Jb(bm.M(30.0f), this.r2);
                    this.r2.setTypeface(bm.o());
                    this.r2.setPadding(bm.M(9.0f), bm.M(2.0f), bm.M(9.0f), bm.M(3.0f));
                    this.g1.addView(this.r2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.o1 = new ba2(getParentActivity(), this.n1, 0, this.Ia);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                ba2 ba2Var2 = this.o1;
                TLRPC.User user4 = this.f;
                if (i4 == 0) {
                    ba2Var2.setStatusText(wi6.a0(null, null, 2131751089, moc.k(user4, true)));
                } else {
                    ba2Var2.setStatusText(wi6.a0(null, null, 2131751090, moc.k(user4, true)));
                }
                this.g1.addView(this.o1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float T6() {
        zv1 zv1Var = this.Ha;
        if (zv1Var != null) {
            this = zv1Var;
        }
        ns1 ns1Var = this.F1;
        if (ns1Var == null) {
            return 0.0f;
        }
        return ns1Var.b;
    }

    public final boolean T7() {
        return moc.w(this.f);
    }

    public final void T8(java.lang.String r9, defpackage.fc7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.T8(java.lang.String, fc7, boolean):void");
    }

    public final void T9(long j, long j2) {
        a9b.v(this.currentAccount, false).z(j, j2, new jo1(this, j, j2, (byte) 0));
    }

    public final boolean Ta(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.A8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.A8 == this.m6) {
                this.A8 = 0L;
                this.b0.setFieldText(str);
                return true;
            }
            getMediaDataController().V1(this.A8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof zv1) && ((zv1) eVar).m6 == this.A8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = qi3.B(this.A8);
                long j = this.A8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = qi3.D(j);
                    long j2 = this.A8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                A4();
                presentFragment(new zv1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Tb() {
        fc7 fc7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.p6;
            if (fc7Var == null && sparseArrayArr[i].size() != 0) {
                fc7Var = (fc7) this.H6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.q6[i].clear();
            this.r6[i].clear();
        }
        if (getParentActivity() != null && fc7Var != null && ((fc7.b5(fc7Var.k) || fc7Var.q4()) && fc7Var.I0() != null)) {
            TLRPC.Document I0 = fc7Var.I0();
            uf4.I(this.currentAccount);
            File M = uf4.M(I0, null, false, true);
            TLRPC.Message message = fc7Var.k;
            if (message != null && message.attachPath != null && (M == null || !M.exists())) {
                M = new File(fc7Var.k.attachPath);
            }
            if (M != null && M.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!fc7.V4(fc7Var.k) && !fc7Var.q4()) {
                    intent.setType(fc7Var.x1());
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
                        zf4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(M));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, null)), 500);
            }
        }
        z7();
        ld(0, true);
        Ld(false);
        yd();
    }

    public final void Tc() {
        Sc(false);
    }

    public final boolean U4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.u8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bm.x1(getParentActivity().getCurrentFocus());
            qb6.j1(this, this.T1, this.U1, this.m6, false);
        }
        return z;
    }

    public final int U6(fc7 fc7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        yd2 yd2Var = this.M9;
        if (yd2Var == null) {
            yd2 yd2Var2 = new yd2(getParentActivity(), this.currentAccount, true, this.gb, this.Ia);
            this.M9 = yd2Var2;
            yd2Var = yd2Var2;
        }
        if (this.e == null && !moc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        yd2Var.i6 = z2;
        yd2 yd2Var3 = this.M9;
        int i = this.h4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        yd2Var3.k6 = z3;
        if (i == 3 && this.tb) {
            z4 = true;
        } else {
            z4 = false;
        }
        yd2Var3.l6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        yd2Var3.m6 = z5;
        if (bf2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        yd2Var3.n6 = z6;
        this.M9.b7 = P7();
        this.M9.c7 = d8();
        this.M9.d7 = c8();
        return this.M9.r0(fc7Var, (ac7) this.Q6.f(fc7Var.g1()), z);
    }

    public final boolean U7() {
        if (this.h4 == 1) {
            return true;
        }
        return false;
    }

    public final void U8(String str) {
        o.c(str, this.currentAccount, this.n1, null, this.Ia);
    }

    public final void U9(ArrayList arrayList) {
        kec kecVar;
        if (arrayList != null && (kecVar = this.h2) != null && kecVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                fc7 fc7Var = (fc7) arrayList.get(i);
                if (fc7Var != null && fc7Var.D == 36) {
                    TLRPC.MessageMedia r1 = fc7.r1(fc7Var.k);
                    ConcurrentHashMap concurrentHashMap = zed.a;
                    if (r1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!fc7Var.X2) {
                            fc7Var.X2 = true;
                            fc7Var.o0(null);
                        }
                    }
                }
                if (fc7Var != null && fc7Var.Y2() && !fc7Var.Y3() && fc7Var.g1() != 0 && !fc7Var.X2) {
                    fc7Var.X2 = true;
                    fc7Var.o0(null);
                }
            }
        }
    }

    public final void Ua(int i, fc7 fc7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = wi6.u(fc7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(fc7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        fc7 fc7Var2 = new fc7(this.currentAccount, tL_message, false, false);
        fc7Var2.D = 10;
        fc7Var2.U = ac2.b;
        fc7Var2.l0 = true;
        fc7Var2.m1 = p7(fc7Var.X);
        this.E0.Q.add(i, fc7Var2);
    }

    public final void Ub(int i, fc7 fc7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
        String M0 = wi6.M0(2131745004, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                deVar.U = wi6.M0(2131754054, null);
            } else {
                String k = m0c.k(new StringBuilder("+"), getUserConfig().f().phone, mh8.g());
                TLRPC.User user2 = this.f;
                deVar.U = bm.W2(wi6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, k, yx2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            deVar.U = wi6.M0(2131754055, null);
        }
        alertDialog$Builder.j(wi6.M0(2131745045, null), new wf(this, i, fc7Var, (byte) 3));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        showDialog(deVar);
    }

    public final void Uc() {
        float f;
        int i;
        float f2;
        f31 f31Var;
        bt1 bt1Var;
        ps1 ps1Var;
        if (this.ha && this.B0 != null) {
            if (this.Ta <= 0 || this.ib != 0.0f) {
                float q7 = q7(bm.M(7.0f));
                if (this.Lb) {
                    f = bm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(q7, f);
                at1 at1Var = this.E1;
                if (at1Var != null) {
                    i = bm.M(at1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float T6 = (T6() * bm.M(43.0f)) + max + i;
                float f3 = this.T9;
                this.U9 = T6;
                this.T9 = r7(gec.a) + bm.M(4.0f) + this.W9 + T6;
                if (this.actionBar.getVisibility() == 0 || this.Ha != null) {
                    this.T9 += this.actionBar.getMeasuredHeight();
                }
                this.V9 = 0;
                this.T9 = this.T9 + this.eb + this.X9;
                if (this.ib != 0.0f && (ps1Var = this.b0) != null && ps1Var.getVisibility() == 0) {
                    float f4 = this.T9;
                    f2 = this.ib * (this.b0.getMeasuredHeight() - bm.M(44.0f));
                    this.T9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                im1 im1Var = this.p3;
                if (im1Var != null) {
                    im1Var.setTranslationY(((this.B0.getTranslationY() + this.T9) + this.ea) - bm.M(30.0f));
                    float f5 = this.T9;
                    float f6 = this.ea;
                    this.T9 = f5 + f6;
                    this.V9 = (int) (this.V9 + f6);
                }
                gs1 gs1Var = this.n3;
                if (gs1Var != null) {
                    gs1Var.setTranslationY((((this.B0.getTranslationY() - f2) + this.T9) + this.Y9) - bm.M(4.0f));
                    Xc();
                }
                Yc();
                yr1 yr1Var = this.B0;
                if (yr1Var != null && this.D0 != null && this.E0 != null) {
                    int paddingTop = yr1Var.getPaddingTop();
                    int paddingBottom = this.B0.getPaddingBottom();
                    y5();
                    if (this.B0.getPaddingTop() != paddingTop || this.B0.getPaddingBottom() != paddingBottom) {
                        N7();
                    }
                    this.B0.setTopGlowOffset((int) ((this.T9 - this.V9) - bm.M(4.0f)));
                    if (this.ba != 0) {
                        if (SystemClock.elapsedRealtime() > this.ca) {
                            this.ba = 0;
                        } else if (this.T9 > f3) {
                            int childCount = this.B0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.B0.getChildAt(i2);
                                if (childAt instanceof yd2) {
                                    yd2 yd2Var = (yd2) childAt;
                                    if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() == this.ba) {
                                        float f7 = this.T9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - yd2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.B0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.T9 && this.Ib == 0) {
                        int childCount2 = this.B0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.B0.getChildAt(i3);
                            this.B0.getClass();
                            if (RecyclerView.U(childAt2) == this.E0.b() - 1) {
                                float f8 = this.T9;
                                if (childAt2.getTop() > f8) {
                                    this.B0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!i8() && !this.S4 && this.Ib == 0 && this.e8 != null && this.B0 != null && ((bt1Var = this.f2) == null || bt1Var.getVisibility() != 0)) {
                        this.B0.scrollBy(0, (int) (f3 - this.T9));
                    }
                }
                this.ha = false;
                b41 b41Var = b41.x;
                if (b41Var != null && (f31Var = b41Var.e) != null) {
                    f31Var.updatePosition();
                }
                y5();
            }
        }
    }

    public final void V4() {
        yd2 yd2Var;
        yt1 yt1Var;
        int i;
        if (!this.Vc && this.V3 && this.B0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.B0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.B0.getChildAt(childCount);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().k != null && yd2Var.getMessageObject().k.video_processing_pending) {
                            if (yd2Var.getCurrentPosition() != null) {
                                if (yd2Var.getMessageObject() != null && (yd2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = yd2Var.getCurrentPosition().l;
                                    if (yd2Var.getMessageObject().Y3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            yd2Var.getLocationInWindow(iArr);
                            float timeY = yd2Var.getTimeY() + iArr[1];
                            if (timeY >= bm.M(240.0f) && timeY <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yd2Var = null;
                    break;
                }
            }
            if (yd2Var != null) {
                this.Vc = true;
                yt1 yt1Var2 = new yt1(this, getParentActivity());
                yt1Var2.q(true);
                yt1Var2.L = Layout.Alignment.ALIGN_CENTER;
                yt1Var2.d = 3500L;
                yt1Var2.U = true;
                yt1Var2.e = true;
                yt1Var2.h = bm.M(150.0f);
                yt1Var2.r(8.0f);
                this.R1 = yt1Var2;
                yt1Var2.u(wi6.M0(2131743075, null));
                this.R1.l(this.M);
                this.n1.addView(this.R1, o6f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                yd2Var.getLocationInWindow(iArr);
                this.S1 = yd2Var.getTimeY() + iArr[1];
                this.R1.setTranslationY(((-yt1Var.getTop()) - bm.M(120.0f)) + this.S1);
                this.R1.p(0.0f, (yd2Var.S9 / 2.0f) + (-bm.M(16.0f)) + iArr[0] + yd2Var.U9);
                this.R1.x();
                return;
            }
            bm.r(new yz(this, (byte) 12));
            bm.h3(new yz(this, (byte) 12), 2000L);
        }
    }

    public final void V5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.h4;
        if (i == 3) {
            tL_message.message = wi6.M0(2131745484, null);
        } else if (i == 9) {
            tL_message.message = wi6.M0(2131742267, null);
        } else {
            tL_message.message = wi6.M0(2131752646, null);
        }
        tL_message.id = 0;
        fc7 fc7Var = new fc7(this.currentAccount, tL_message, false, false);
        this.Y3 = fc7Var;
        fc7Var.D = 10;
        fc7Var.U = ac2.b;
    }

    public boolean V7() {
        if (this.n1.getKeyboardHeight() > bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void V8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", yx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void V9() {
        this.S4 = true;
        if (this.F6) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new w40(messagesStorage, c(), this.m6, new go1(this, (byte) 1), (byte) 11));
            return;
        }
        en7 messagesStorage2 = getMessagesStorage();
        TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions = new TLMethod_messages_getUnreadMentions();
        tLMethod_messages_getUnreadMentions.peer = getMessagesController().l1(this.m6);
        tLMethod_messages_getUnreadMentions.limit = 1;
        if (this.y4) {
            tLMethod_messages_getUnreadMentions.top_msg_id = (int) this.t4;
            tLMethod_messages_getUnreadMentions.flags |= 1;
        }
        tLMethod_messages_getUnreadMentions.add_offset = this.E6 - 1;
        getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions, new km(this, messagesStorage2, (byte) 15));
    }

    public final void Va(Bundle bundle, fc7 fc7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && bf2.V(chat) && !bf2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !bf2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                pk7 messagesController = getMessagesController();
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
        TLRPC.Message message = fc7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = qi3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final boolean Vb() {
        if (S7() && this.G5 == null && this.I5 == null) {
            if (this.h4 != 8 && S7() && this.e != null) {
                TLRPC.TL_forumTopic g = getMessagesController().j4.g(this.e.id, 1L);
                if (this.h4 != 8) {
                    if (g != null) {
                        if (g.closed && !bf2.i(this.currentAccount, this.e, g)) {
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

    public final void Vc() {
        FrameLayout frameLayout;
        ps1 ps1Var;
        sx1 sx1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.X) != null) {
            int width = frameLayout.getWidth();
            int height = this.X.getHeight();
            Rect rect = this.Nd;
            if (width > 0 && height > 0 && (ps1Var = this.b0) != null && ps1Var.getVisibility() == 0 && this.b0.getAlpha() > 0.0f && (sx1Var = this.b0.p2) != null && sx1Var.getVisibility() == 0) {
                View audioVideoButtonContainer = this.b0.getAudioVideoButtonContainer();
                View sendButtonInternal = this.b0.getSendButtonInternal();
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
                    FrameLayout frameLayout2 = this.b0.p2;
                    int i = 0;
                    while (frameLayout2 != null && frameLayout2 != this.X) {
                        i += Math.round(frameLayout2.getTranslationY()) + frameLayout2.getTop();
                        ViewParent parent = frameLayout2.getParent();
                        if (parent instanceof View) {
                            frameLayout2 = (View) parent;
                        } else {
                            frameLayout2 = null;
                        }
                    }
                    if (frameLayout2 == this.X) {
                        int M = bm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof b02)) {
                            M = Math.max(M, ((b02) sendButtonInternal).l());
                        }
                        int d = o40.d(4.0f, (width - (width - this.b0.getRight())) - M, 0);
                        int d2 = o40.d(4.0f, i, 0);
                        int min = Math.min(height, bm.M(4.0f) + this.b0.p2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Pd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.X.setSystemGestureExclusionRects(this.Od);
                                this.Pd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Pd) {
                rect.setEmpty();
                this.X.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Pd = false;
            }
        }
    }

    public final void W4(boolean z) {
        if (this.g7 == 0) {
            if (z && !this.h7.isEmpty()) {
                this.g7 = System.currentTimeMillis();
            } else {
                this.g7 = 1L;
            }
            f8();
            yr1 yr1Var = this.B0;
            if (yr1Var != null) {
                yr1Var.invalidate();
            }
        }
    }

    public final void W5() {
        if (this.Z3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = wi6.M0(2131742268, null);
        tL_message.id = 0;
        fc7 fc7Var = new fc7(this.currentAccount, tL_message, false, false);
        this.Z3 = fc7Var;
        fc7Var.D = 10;
        fc7Var.U = ac2.b;
    }

    public final zfa W6() {
        ?? obj = new Object();
        int i = this.h4;
        if (i == 9) {
            obj.b = this.Xa;
        }
        if (i == 5) {
            String str = this.g4;
            int c7 = c7();
            obj.c = str;
            obj.a = c7;
        }
        return new zfa(obj);
    }

    public final boolean W7() {
        if (bf2.V(this.e) && !i8() && this.h4 == 0 && getMessagesController().H3()) {
            return true;
        }
        return false;
    }

    public final void W8(TLRPC.ReactionCount reactionCount) {
        L5(true);
        k7a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ia);
    }

    public final void W9(boolean z) {
        TLRPC.Chat chat;
        if (this.La == null && (chat = this.e) != null && bf2.k(chat) && this.b0 != null && !bf2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers N1 = getMessagesController().N1(this.m6, false);
            this.La = N1;
            if (N1 != null) {
                this.b0.H2(false, z);
            }
        }
    }

    public final boolean Wa(View view, RectF rectF) {
        if (rectF != null && this.B0 != null && view != null) {
            RectF rectF2 = this.Jc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Wb() {
        if (getParentActivity() == null) {
            return;
        }
        j41.b0(this).t(wi6.M0(2131743310, null), this.Ia).j();
    }

    public final void Wc(boolean z) {
        kp6 kp6Var;
        ArrayList arrayList;
        boolean z2;
        iu1 iu1Var;
        iu1 iu1Var2;
        ac7 ac7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        fc7 fc7Var;
        ArrayList arrayList2 = new ArrayList(uz6.e0(this.currentAccount).Z0);
        if (this.Vb == null) {
            this.Vb = new kp6();
        }
        kp6 kp6Var2 = this.Ub;
        if (kp6Var2 == null) {
            this.Ub = new kp6();
        } else {
            kp6Var2.b();
        }
        this.E0.Q.clear();
        this.Vb.b();
        kp6 kp6Var3 = null;
        kp6 kp6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            kp6Var = this.Q6;
            arrayList = this.N6;
            z2 = true;
            if (i >= size) {
                break;
            }
            fc7 fc7Var2 = (fc7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    fc7Var = (fc7) arrayList.get(i2);
                    if (fc7.E0(fc7Var.k) == fc7.E0(fc7Var2.k) && fc7Var.i1() == fc7Var2.i1()) {
                        break;
                    }
                    i2++;
                } else {
                    fc7Var = null;
                    break;
                }
            }
            if (fc7Var2.m1 == 0) {
                if (fc7Var == null) {
                    fc7Var2.L(true);
                } else {
                    fc7Var2.z0 = fc7Var.z0;
                    fc7Var2.y0 = fc7Var.y0;
                }
            }
            if (fc7Var != null) {
                fc7Var2.o2 = fc7Var.o2;
                if (this.E0.O && fc7Var2.m1 != 0) {
                    fc7Var.O(fc7Var2);
                } else {
                    fc7Var2.O(fc7Var);
                }
            } else if (fc7Var2.m1 == 0) {
                int i3 = Ud;
                Ud = i3 + 1;
                fc7Var2.m1 = i3;
            }
            fc7Var2.d3 = null;
            TLRPC.Message message2 = fc7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            fc7Var2.Y3();
            if (fc7Var2.F2()) {
                ac7 ac7Var2 = (ac7) kp6Var.f(fc7Var2.h1());
                if (ac7Var2 == null) {
                    ac7Var2 = new ac7();
                    ac7Var2.n = this.ub;
                    long g1 = fc7Var2.g1();
                    ac7Var2.a = g1;
                    kp6Var.k(g1, ac7Var2);
                } else if (kp6Var3 == null || kp6Var3.h(fc7Var2.g1()) < 0) {
                    if (kp6Var4 == null) {
                        kp6Var4 = new kp6();
                    }
                    kp6Var4.k(fc7Var2.g1(), ac7Var2);
                }
                ArrayList arrayList3 = ac7Var2.d;
                if (kp6Var3 == null) {
                    kp6Var3 = new kp6();
                }
                kp6Var3.k(ac7Var2.a, ac7Var2);
                if (ac7Var2.e(fc7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((fc7) arrayList3.get(i4)).i1() != fc7Var2.i1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(fc7Var2);
                            break;
                        }
                    }
                }
            } else if (fc7Var2.h1() != 0) {
                fc7Var2.k.grouped_id = 0L;
                fc7Var2.e = 0L;
            }
            this.E0.Q.add(fc7Var2);
            this.Vb.k(fc7Var2.i1(), fc7Var2);
            i++;
        }
        if (kp6Var3 != null) {
            for (int i5 = 0; i5 < kp6Var3.m(); i5++) {
                ac7 ac7Var3 = (ac7) kp6Var3.n(i5);
                Collections.sort(ac7Var3.d, new wa((byte) 20));
                ac7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.G3 != null && TextUtils.isEmpty(this.J3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                fc7 fc7Var3 = (fc7) arrayList.get(i6);
                if (fc7Var3 != null && (message = fc7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= fc7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.G3.f(fc7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(fc7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            fc7 fc7Var4 = (fc7) arrayList4.get(i8);
            if (!this.Vb.d(fc7Var4.i1())) {
                fc7Var4.d3 = null;
                TLRPC.Message message3 = fc7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.E0.Q.add(fc7Var4);
                this.Vb.k(fc7Var4.i1(), fc7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.E0.Q.size();
            iu1Var = this.E0;
            if (i9 >= size2) {
                break;
            }
            fc7 fc7Var5 = (fc7) iu1Var.Q.get(i9);
            if (fc7Var5.F2() && (ac7Var = (ac7) kp6Var.f(fc7Var5.g1())) != null) {
                ArrayList arrayList5 = ac7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    fc7 fc7Var6 = (fc7) arrayList5.get(size3);
                    if (fc7Var6 != fc7Var5 && !this.Vb.d(fc7Var6.i1())) {
                        this.E0.Q.add(i9, fc7Var6);
                        this.Vb.k(fc7Var6.i1(), fc7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(iu1Var.Q, new wa((byte) 21));
        fc7 fc7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.E0.Q.size();
            iu1Var2 = this.E0;
            if (i10 >= size4) {
                break;
            }
            fc7 fc7Var8 = (fc7) iu1Var2.Q.get(i10);
            if (this.ub && fc7Var8 != null && i10 == 0) {
                Ua(i10, fc7Var8);
                i10++;
            }
            if (!this.ub && fc7Var7 != null && fc7Var8.X != fc7Var7.X) {
                Ua(i10, fc7Var7);
                i10++;
            }
            kp6 kp6Var5 = this.Ub;
            int i11 = fc7Var8.X;
            ArrayList arrayList6 = (ArrayList) kp6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = ho4.s(this.Ub, i11);
            }
            arrayList6.add(fc7Var8);
            if (this.ub && fc7Var7 != null && i11 != fc7Var7.X) {
                Ua(i10, fc7Var8);
                i10++;
            }
            if (!this.ub && i10 >= this.E0.Q.size() - 1) {
                Ua(this.E0.Q.size(), fc7Var8);
                i10++;
            }
            i10++;
            fc7Var7 = fc7Var8;
        }
        iu1Var2.P = uz6.e0(this.currentAccount).a2();
        if (z) {
            this.E0.O();
            this.E0.J(true);
            if (this.E0.O ? getMediaDataController().M0 == 0 || !this.E0.Q.isEmpty() : !this.Z6 || !arrayList.isEmpty() || this.E0.x >= 0) {
                z2 = false;
            }
            uc(z2);
            if (this.B0 != null) {
                T5(false);
                if (this.E0.O ? getMediaDataController().M0 != 0 || !this.E0.Q.isEmpty() : this.Z6 || !arrayList.isEmpty() || this.E0.x >= 0) {
                    this.g1.setVisibility(8);
                    this.B0.setEmptyView(null);
                    return;
                }
                this.B0.setEmptyView(this.g1);
                yr1 yr1Var = this.B0;
                yr1Var.R0(yr1Var.E1());
            }
        }
    }

    public final void X4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        fc7 fc7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        fc7 fc7Var2 = this.I5;
        if (fc7Var2 != null && (message = fc7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.y5 != null && fc7Var2 != null) {
            int i = fc7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Z5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            bm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (jc7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                if (z) {
                    this.Z5 = null;
                    ps1 ps1Var = this.b0;
                    if (ps1Var != null) {
                        ps1Var.M3 = null;
                        ps1Var.N3 = true;
                    }
                    jc7 jc7Var = this.y5;
                    if (jc7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ps1Var.getFieldText();
                        fc7 fc7Var3 = this.G5;
                        if (fc7Var3 == this.n4) {
                            fc7Var = null;
                        } else {
                            fc7Var = fc7Var3;
                        }
                        jc7Var.e(i2, null, fieldText, fc7Var, this.E5, this.I5);
                    }
                    A6();
                    C6();
                }
            }
        }
    }

    public final boolean X5(android.view.View r90, boolean r91, boolean r92, float r93, float r94, boolean r95, boolean r96, boolean r97) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.X5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean X7() {
        if (this.e != null) {
            return getMessagesController().o2(this.e);
        }
        pk7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.v8;
        messagesController.getClass();
        return pk7.R2(userFull);
    }

    public final void X8(yd2 yd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        g16 L = g16.L(this, yd2Var);
        g5a g5aVar = new g5a(getParentActivity(), this.Ia);
        L.p = new in1(g5aVar, (byte) 0);
        if (z && getMessagesController().n4.B0.f) {
            L.b(2131231283, wi6.M0(2131742467, null), new mm1(this, str, (byte) 4), false);
        }
        L.b(2131232117, wi6.M0(2131742623, null), new qn1(this, g5aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232368, wi6.M0(2131742337, null), new mm1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new ek1(this, userArr, (byte) 5));
            } else {
                L.p(13, -1, wi6.M0(2131742670, null));
            }
        }
        g5aVar.e(L);
        g5aVar.f(yd2Var, characterStyle, null, false);
        showDialog(g5aVar);
    }

    public final void X9(fc7 fc7Var, boolean z, boolean z2) {
        if (fc7Var != null && fc7Var.A4()) {
            TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
            tLMethod_messages_clickSponsoredMessage.random_id = fc7Var.R0;
            tLMethod_messages_clickSponsoredMessage.media = z;
            tLMethod_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tLMethod_messages_clickSponsoredMessage, null);
        }
    }

    public final void Xa() {
        bs1 bs1Var;
        if (this.Ib != 0 && !this.Gb && (bs1Var = this.D0) != null) {
            bs1Var.G = true;
        }
        if (this.Lb) {
            this.Lb = false;
            L7();
        }
        this.Ib = 0;
        this.Jb = Integer.MIN_VALUE;
    }

    public final void Xb(yd2 yd2Var) {
        if (getParentActivity() != null && yd2Var != null && yd2Var.R9 != null && yd2Var.getPrimaryMessageObject() != null && yd2Var.getPrimaryMessageObject().k != null && yd2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().a4.getBoolean("bizbothint", false)) {
            getMessagesController().a4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Tb) {
                this.Tb = true;
                if (this.P1 != null) {
                    return;
                }
                in5 in5Var = new in5(getParentActivity(), 3);
                in5Var.q(true);
                in5Var.L = Layout.Alignment.ALIGN_NORMAL;
                in5Var.d = -1L;
                in5Var.U = true;
                in5Var.e = true;
                in5Var.j(true);
                in5Var.r(8.0f);
                this.P1 = in5Var;
                in5Var.u(bm.W2(wi6.M0(2131748267, null)));
                this.P1.l(this.M);
                in5 in5Var2 = this.P1;
                in5Var2.h = in5.a(in5Var2.getText(), this.P1.getTextPaint());
                this.n1.addView(this.P1, o6f.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.n1.post(new ek1(this, yd2Var, (byte) 4));
            }
        }
    }

    public final void Xc() {
        float j7 = j7(this.n3.getY()) - this.B0.getY();
        int backgroundSizeY = this.n1.getBackgroundSizeY();
        gs1 gs1Var = this.n3;
        float translationX = gs1Var.getTranslationX();
        if (gs1Var.R && gs1Var.O == j7 && gs1Var.P == translationX && gs1Var.Q == backgroundSizeY) {
            return;
        }
        gs1 gs1Var2 = this.n3;
        gs1Var2.f0(j7, gs1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    public final void Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Y4():void");
    }

    public final int Y6(defpackage.fc7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Y6(fc7):int");
    }

    public final void Y8(Object[] objArr, ngb ngbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                j41 j41Var = new j41(ngbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744325;
                } else {
                    i = 2131744326;
                }
                b41 q = j41Var.q(document, wi6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final er1 Y9(yd2 yd2Var, CharacterStyle characterStyle) {
        r11 r11Var = this.Ec;
        if (r11Var != null) {
            r11Var.a(true);
            this.Ec = null;
        }
        if (characterStyle != null && yd2Var != null && yd2Var.getMessageObject() != null) {
            er1 er1Var = new er1(this, yd2Var.getMessageObject().i1(), characterStyle, yd2Var, (byte) 0);
            this.Ec = er1Var;
            return er1Var;
        }
        this.Ec = null;
        return null;
    }

    public final void Ya() {
        int i;
        this.W4.clear();
        this.Y4.clear();
        this.a5 = 0;
        this.e5 = 0;
        this.f5 = 0;
        ld(0, true);
        uz6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.u8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.U0(0, i, a);
        this.g5 = true;
        md();
    }

    public final void Yb(boolean z, boolean z2) {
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
        if (this.K0 != null && W7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && bf2.r0(chat)) {
                i3 = p0c.Bi;
            } else {
                i3 = p0c.xi;
            }
            this.L0 = i3;
            this.K0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.K0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.X0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.X0 = null;
        }
        RadialProgressView radialProgressView = this.K0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.X0 = new AnimatorSet();
            if (z) {
                this.K0.setVisibility(0);
                AnimatorSet animatorSet2 = this.X0;
                us1 us1Var = this.F0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(us1Var, property, 0.1f);
                us1 us1Var2 = this.F0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(us1Var2, property2, 0.1f);
                us1 us1Var3 = this.F0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(us1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.K0, property, 1.0f), ObjectAnimator.ofFloat(this.K0, property2, 1.0f), ObjectAnimator.ofFloat(this.K0, property3, 1.0f));
                this.X0.setStartDelay(200L);
            } else {
                if (this.G0) {
                    view = this.H0;
                } else {
                    view = this.F0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.X0;
                RadialProgressView radialProgressView2 = this.K0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.K0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.K0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.X0.addListener(new a8((byte) 13, this, z));
            this.X0.setDuration(150L);
            this.X0.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.K0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.K0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.K0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.K0.setAlpha(1.0f);
        us1 us1Var4 = this.F0;
        if (!z && !this.G0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        us1Var4.setVisibility(i2);
        ud6 ud6Var = this.H0;
        if (z || !this.G0) {
            i4 = 4;
        }
        ud6Var.setVisibility(i4);
        us1 us1Var5 = this.F0;
        if (!z && !this.G0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        us1Var5.setScaleX(f3);
        ud6 ud6Var2 = this.H0;
        if (!z && this.G0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        ud6Var2.setScaleX(f4);
        us1 us1Var6 = this.F0;
        if (!z && !this.G0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        us1Var6.setScaleY(f5);
        ud6 ud6Var3 = this.H0;
        if (!z && this.G0) {
            f8 = 1.0f;
        }
        ud6Var3.setScaleY(f8);
        us1 us1Var7 = this.F0;
        if (!z && !this.G0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        us1Var7.setAlpha(f6);
        ud6 ud6Var4 = this.H0;
        if (!z && this.G0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        ud6Var4.setAlpha(f7);
    }

    public final void Yc() {
        int i;
        fs1 fs1Var = this.o3;
        if (fs1Var == null) {
            return;
        }
        fs1Var.setTranslationX(m7() / 2.0f);
        this.o3.setTranslationY((((this.B0.getTranslationY() + this.T9) + this.da) - bm.M(4.0f)) + bm.M(28.0f));
        float i2 = Utilities.i(bm.B1(this.da, -this.o3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.o3.setAlpha(this.y3 * i2);
        fs1 fs1Var2 = this.o3;
        if (this.y3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        fs1Var2.setVisibility(i);
        float V1 = bm.V1(0.5f, 1.0f, i2);
        this.o3.setScaleX(V1);
        this.o3.setScaleY(V1);
    }

    public final void Z4(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        ze2 ze2Var = this.r8;
        if (ze2Var != null && (((str = this.B8) != null || this.C8) && this.g6)) {
            syc.l(this.e, str, this.t8, Boolean.valueOf(!ze2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.B8 = null;
            this.C8 = false;
            return;
        }
        if (this.B8 != null && z && (chatFull = this.u8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            xu2.u(null, 2131748582, j41.b0(this), 2131624082, 36);
            this.B8 = null;
        }
        this.s8 = !this.g6;
    }

    public final mo8 Z5(View view, uj1 uj1Var) {
        sm0 sm0Var;
        v55 v55Var;
        im0 k;
        mxa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        y55 y55Var = this.L;
        if (y55Var != null) {
            y55 y55Var2 = this.K;
            if (y55Var2 == null) {
                y55Var2 = y55Var;
            }
            v55 v55Var2 = new v55(y55Var2, y55Var);
            sm0Var = new sm0(v55Var2, v55Var2, v55Var2);
            sm0Var.k = true;
            sm0Var.j = R6();
            rwc rwcVar = this.m1;
            zv1 zv1Var = this.Ha;
            if (zv1Var == null) {
                zv1Var = this;
            }
            nu1 nu1Var = zv1Var.n1;
            sm0Var.h = rwcVar;
            sm0Var.i = nu1Var;
            sm0Var.g = this.G;
            v55Var = v55Var2;
        } else {
            sm0Var = this.N;
            v55Var = null;
        }
        sm0 sm0Var2 = sm0Var;
        if (sm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = v7e.k(this.Ia);
        }
        return new mo8(getParentActivity(), view, uj1Var, simpleMenuOverlay, sm0Var2, v55Var, k, this.x, this.Ia);
    }

    public final int Z6() {
        tr5 tr5Var = this.parentLayout;
        int i = 0;
        if (tr5Var == null || tr5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof zv1) && ((zv1) eVar).m6 == this.m6) {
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

    public final boolean Z7() {
        int i = this.h4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void Z8(int i) {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null) {
            return;
        }
        e backgroundFragment = tr5Var.getBackgroundFragment();
        if (backgroundFragment instanceof zv1) {
            zv1 zv1Var = (zv1) backgroundFragment;
            if (zv1Var.a() == this.m6) {
                finishFragment();
                zv1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(ea(i, this.m6));
    }

    public final void Z9(fc7 fc7Var) {
        if (fc7Var != null && fc7Var.A4() && !fc7Var.u0) {
            fc7Var.u0 = true;
            TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
            tLMethod_messages_viewSponsoredMessage.random_id = fc7Var.R0;
            getConnectionsManager().sendRequest(tLMethod_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void Za(fc7 fc7Var) {
        if (fc7Var == this.Qc) {
            this.Qc = null;
            Ed(true);
            return;
        }
        mk7 P1 = getMessagesController().P1(this.m6);
        if (P1 != null) {
            P1.a.remove(fc7Var);
        }
    }

    public final void Zb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131752688, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752689, null);
        alertDialog$Builder.j(wi6.M0(2131751362, null), new oe(runnable, (byte) 5));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, getResourceProvider());
        }
    }

    public final void Zc() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.v8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.v8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.h1 != null) {
            if (z && this.j1 == null) {
                im1 im1Var = new im1(getResourceProvider(), getParentActivity(), false);
                this.j1 = im1Var;
                this.m1.d(im1Var, this.n1, new km1(this, (byte) 10), false);
                cdf.b(this.j1, 0.02f, 1.2f);
                this.j1.setOnClickListener(new qm1(this, (byte) 14));
            }
            im1 im1Var2 = this.j1;
            if (im1Var2 != null) {
                if (!z) {
                    im1Var2.setVisibility(8);
                    return;
                }
                im1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.v8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.v8.business_intro.title)) {
                    i = 2131749173;
                } else {
                    i = 2131749174;
                }
                String a0 = wi6.a0(null, null, i, moc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    z29 z29Var = new z29(a0.substring(indexOf2, indexOf));
                    if (z29Var.c != -1) {
                        z29Var.c = -1;
                        z29Var.invalidateSelf();
                    }
                    z29Var.a(503316480);
                    z29Var.setBounds(0, 0, z29Var.getIntrinsicWidth(), bm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(z29Var), indexOf2, indexOf, 33);
                }
                this.j1.setCustomText(spannableStringBuilder);
                this.j1.setOverrideTextMaxWidth(in5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.j1.getParent() != null && (!z || this.j1.getParent() != this.h1)) {
                    ((ViewGroup) this.j1.getParent()).removeView(this.j1);
                }
                if (z) {
                    ViewParent parent = this.j1.getParent();
                    LinearLayout linearLayout = this.h1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.j1, o6f.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public long a() {
        return this.m6;
    }

    public final void a5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        if (this.O1 == null && bf2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.b0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            ts1 ts1Var = this.e1;
            if (ts1Var == null || ts1Var.getVisibility() != 0) {
                kn5 kn5Var = kn5.n;
                if (kn5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (b0 = getMediaDataController().b0(stickerSet)) != null && !b0.documents.isEmpty()) {
                        j = b0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        kn5Var.b();
                        in5 in5Var = new in5(getParentActivity(), 3);
                        this.O1 = in5Var;
                        in5Var.j(true);
                        this.O1.q(true);
                        in5 in5Var2 = this.O1;
                        in5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        in5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new bn(j, this.O1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new vkc(bm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.O1.u(bm.K2(wi6.M0(2131749114, null), spannableStringBuilder, "%s"));
                        in5 in5Var3 = this.O1;
                        in5Var3.h = in5.a(in5Var3.getText(), this.O1.getTextPaint());
                        in5 in5Var4 = this.O1;
                        in5Var4.d = -1L;
                        in5Var4.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                        this.O1.l(this.M);
                        bm.h3(new eq1(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void a6() {
        if (this.h == null && this.N2 == null && getParentActivity() != null) {
            mt1 mt1Var = new mt1(this, getParentActivity());
            this.N2 = mt1Var;
            mt1Var.setTag(1);
            this.c1.addView(this.N2, o6f.o(-1, 48));
            this.c1.i(1, this.N2);
            this.c1.h(this.N2);
            this.N2.setOnClickListener(new qm1(this, (byte) 11));
            this.N2.setEnabled(!isInPreviewMode());
            this.N2.setBackground(p0c.L0(false));
            uo8 uo8Var = new uo8(getParentActivity(), this.Ia);
            this.P2 = uo8Var;
            this.N2.addView(uo8Var, o6f.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.N2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.V2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.V2.setTextColor(getThemedColor(p0c.Qe));
            this.V2.setTypeface(bm.o());
            this.N2.addView(this.V2, o6f.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                yv1 yv1Var = new yv1(this, getParentActivity());
                yv1[] yv1VarArr = this.S2;
                yv1VarArr[i] = yv1Var;
                yv1Var.setTextSize(14);
                r1c.W(yv1VarArr[i], p0c.Qe, getResourceProvider());
                yv1VarArr[i].setTypeface(bm.o());
                this.N2.addView(yv1VarArr[i], o6f.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                nt1 nt1Var = new nt1((byte) 0, getParentActivity(), this);
                xxa[] xxaVarArr = this.T2;
                xxaVarArr[i] = nt1Var;
                nt1Var.setTextSize(14);
                r1c.W(xxaVarArr[i], p0c.Re, getResourceProvider());
                this.N2.addView(xxaVarArr[i], o6f.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                nv1 nv1Var = new nv1(this, getParentActivity());
                nv1[] nv1VarArr = this.U2;
                nv1VarArr[i] = nv1Var;
                this.N2.addView(nv1Var, o6f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                ot1 ot1Var = new ot1(getParentActivity());
                mf0[] mf0VarArr = this.R2;
                mf0VarArr[i] = ot1Var;
                ot1Var.setBlurAllowed(true);
                mf0VarArr[i].setRoundRadius(bm.M(2.0f));
                this.N2.addView(mf0VarArr[i], o6f.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    yv1VarArr[i].setVisibility(4);
                    nv1VarArr[i].setVisibility(4);
                    xxaVarArr[i].setVisibility(4);
                    mf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.b3 = imageView;
            imageView.setImageResource(2131232311);
            ImageView imageView2 = this.b3;
            int i2 = p0c.Oe;
            k0c resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.b3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.b3.setContentDescription(wi6.M0(2131754718, null));
            this.b3.setVisibility(4);
            this.b3.setAlpha(0.0f);
            this.b3.setScaleX(0.4f);
            this.b3.setScaleY(0.4f);
            ImageView imageView4 = this.b3;
            int i3 = p0c.r7;
            r1c.R(imageView4, p0c.d0(getThemedColor(i3) & 436207615, 1, -1), null, r1c.g(i3, 25), getResourceProvider());
            this.N2.addView(this.b3, o6f.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.b3.setOnClickListener(new qm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Z2 = imageView5;
            imageView5.setImageResource(2131231996);
            r1c.s(this.Z2, i2, getResourceProvider(), mode);
            this.Z2.setScaleType(scaleType);
            this.Z2.setVisibility(8);
            this.Z2.setContentDescription(wi6.M0(2131751997, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ia);
            this.a3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.a3.setSize(bm.M(16.0f));
            this.a3.setStrokeWidth(2.0f);
            this.a3.setProgressColor(getThemedColor(p0c.Pe));
            this.N2.addView(this.a3, o6f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            r1c.R(this.Z2, p0c.d0(getThemedColor(i3) & 436207615, 1, bm.M(14.0f)), null, r1c.g(i3, 25), getResourceProvider());
            this.N2.addView(this.Z2, o6f.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Z2.setOnClickListener(new qm1(this, (byte) 13));
            kd(false);
        }
    }

    public final int a7() {
        return Math.max(this.e5, this.f5);
    }

    public final boolean a8() {
        return !TextUtils.isEmpty(this.k4);
    }

    public final void a9(int i) {
        if (this.fragmentView != null) {
            rg0 K6 = K6(i, false);
            if (K6 instanceof yd2) {
                yd2 yd2Var = (yd2) K6;
                wf9 wf9Var = yd2Var.O;
                TLRPC.MessagePeerReaction O1 = yd2Var.getMessageObject().O1();
                if (O1 != null && (wf9Var.H || O1.big)) {
                    rf9.d(this, null, K6, null, 0.0f, 0.0f, vf9.d(O1.reaction), this.currentAccount, !O1.big ? 1 : 0);
                    rf9.f();
                }
                wf9Var.H = false;
                fc7 fc7Var = yd2Var.T5;
                if (fc7Var != null) {
                    fc7Var.t5();
                }
            } else if (K6 instanceof im1) {
                im1 im1Var = (im1) K6;
                wf9 wf9Var2 = im1Var.a0;
                TLRPC.MessagePeerReaction O12 = im1Var.getMessageObject().O1();
                if (O12 != null && (wf9Var2.H || O12.big)) {
                    rf9.d(this, null, K6, null, 0.0f, 0.0f, vf9.d(O12.reaction), this.currentAccount, !O12.big ? 1 : 0);
                    rf9.f();
                }
                wf9Var2.H = false;
                fc7 fc7Var2 = im1Var.d0;
                if (fc7Var2 != null) {
                    fc7Var2.t5();
                }
            }
        }
    }

    public final boolean aa() {
        fc7 fc7Var;
        fn fnVar;
        fc7 fc7Var2;
        ImageReceiver photoImage;
        fn l;
        boolean z;
        yd2 yd2Var;
        boolean z2;
        if (this.B0 != null && ((fc7Var = MediaController.y().v0) == null || fc7.V4(fc7Var.k))) {
            in5 in5Var = this.J2;
            ArrayList arrayList = null;
            if (in5Var != null && in5Var.W && (yd2Var = this.lc) != null) {
                ImageReceiver photoImage2 = yd2Var.getPhotoImage();
                fnVar = photoImage2.l();
                if (fnVar != null) {
                    fc7Var2 = yd2Var.getMessageObject();
                    if (photoImage2.w() + yd2Var.getTop() > this.B0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.Q8 = z2;
                } else {
                    fc7Var2 = null;
                }
            } else {
                fnVar = null;
                fc7Var2 = null;
            }
            if (fc7Var2 == null) {
                int childCount = this.B0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.B0.getChildAt(i);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var2 = (yd2) childAt;
                        fc7 messageObject = yd2Var2.getMessageObject();
                        boolean q4 = messageObject.q4();
                        if (!messageObject.p4() && !messageObject.c5() && ((fc7.V4(messageObject.k) || q4) && messageObject.r0 == null && (l = (photoImage = yd2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.B0.getMeasuredHeight()) {
                                if (fc7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.B0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.Q8 = z;
                                if (top >= 0.0f && f <= this.B0.getMeasuredHeight()) {
                                    fc7Var2 = messageObject;
                                    fnVar = l;
                                    break;
                                }
                                fc7Var2 = messageObject;
                                fnVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (fc7Var2 != null && !MediaController.y().H(fc7Var2)) {
                E7(true);
                if (fc7Var2.q4()) {
                    boolean Q = MediaController.y().Q(fc7Var2);
                    MediaController y = MediaController.y();
                    if (Q) {
                        arrayList = i6(fc7Var2, false);
                    }
                    y.q0(arrayList, false);
                    return Q;
                }
                hqa.E(true);
                fc7Var2.b0 = fnVar.n();
                fc7Var2.d0 = fnVar.o();
                fnVar.stop();
                if (PhotoViewer.P0(fc7Var2)) {
                    PhotoViewer.m9.M();
                }
                return MediaController.y().Q(fc7Var2);
            }
        }
        return false;
    }

    public final void ab(fc7 fc7Var) {
        ArrayList arrayList = this.N6;
        int indexOf = arrayList.indexOf(fc7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iu1 iu1Var = this.E0;
            if (iu1Var != null && !iu1Var.O) {
                iu1Var.s(iu1Var.K + indexOf);
            }
        }
    }

    public final void ac(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            nu9.p(textPaint, bm.M(15.0f));
            SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, bm.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752427) {
                i2 = 2131623980;
            } else if (i == 2131752231) {
                i2 = 2131623984;
            } else if (i == 2131752379) {
                i2 = 2131624056;
            } else if (i == 2131752301) {
                i2 = 2131624062;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                j41 b0 = j41.b0(this);
                b0.getClass();
                jo8 jo8Var = new jo8(b0.X(), b0.c, null, W2);
                jo8Var.c.f(i2, 24, 24, null);
                b41 b = b0.b(jo8Var, 1780);
                b.l = true;
                f31 f31Var = b.e;
                f31Var.pillStyle = true;
                f31Var.f();
                b.a = 1313167187;
                this.xb = b;
                b.j();
                return;
            }
            if (i == 2131752270) {
                i3 = 2131232473;
            } else if (i == 2131752490) {
                i3 = 2131232459;
            } else {
                i3 = 2131232462;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            j41 b02 = j41.b0(this);
            b02.getClass();
            b41 b2 = b02.b(new jo8(b02.X(), b02.c, mutate, W2), 1780);
            f31 f31Var2 = b2.e;
            b2.l = true;
            f31Var2.pillStyle = true;
            f31Var2.f();
            b2.a = 1313167187;
            if (f31Var2 instanceof jo8) {
                jo8 jo8Var2 = (jo8) f31Var2;
                jo8Var2.x = true;
                jo8Var2.a.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) jo8Var2.b.getLayoutParams()).leftMargin = bm.M(10.0f);
                jo8Var2.requestLayout();
            }
            this.xb = b2;
            b2.j();
        }
    }

    public final void ad() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.i1 == null) {
            return;
        }
        String str = null;
        if (bf2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().w1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !bf2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = wi6.a0(null, null, 2131743826, qi3.s(-j2), wi6.E(j, ','));
                } else {
                    a0 = wi6.a0(null, null, 2131743809, qi3.s(-j2));
                }
                SpannableStringBuilder U2 = bm.U2(fbb.V0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = wi6.M0(2131748141, null);
                }
                this.i1.b(true, true, U2, str, new View.OnClickListener(this) {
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
                                zv1Var.H9(j3);
                                return;
                            default:
                                zv1Var.I9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.i1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.v8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    yb2 yb2Var = this.i1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().P3()) {
                        i = 2131748250;
                    } else {
                        i = 2131748251;
                    }
                    yb2Var.b(z2, false, bm.W2(wi6.a0(null, null, i, qi3.s(this.m6))), wi6.M0(2131748207, null), new f20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    yb2 yb2Var2 = this.i1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yb2Var2.b(z, false, bm.U2(fbb.V0(wi6.a0(null, null, 2131748249, qi3.s(this.m6), wi6.E(this.v8.send_paid_messages_stars, ',')), 1.0f, null)), wi6.M0(2131748141, null), new View.OnClickListener(this) {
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
                                    zv1Var.H9(j32);
                                    return;
                                default:
                                    zv1Var.I9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.i1.b(false, false, null, null, null);
        } else {
            this.i1.b(false, false, null, null, null);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.E5));
        hashSet.add(Integer.valueOf(p0c.u5));
        hashSet.add(Integer.valueOf(p0c.k5));
        hashSet.add(Integer.valueOf(p0c.c5));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.R9));
        hashSet.add(Integer.valueOf(p0c.X9));
        hashSet.add(Integer.valueOf(p0c.ia));
        hashSet.add(Integer.valueOf(p0c.ca));
        hashSet.add(Integer.valueOf(p0c.ha));
        hashSet.add(Integer.valueOf(p0c.ga));
        hashSet.add(Integer.valueOf(p0c.fa));
        hashSet.add(Integer.valueOf(p0c.ea));
        hashSet.add(Integer.valueOf(p0c.da));
        hashSet.add(Integer.valueOf(p0c.Wc));
        hashSet.add(Integer.valueOf(p0c.ag));
        hashSet.add(Integer.valueOf(p0c.Ud));
        hashSet.add(Integer.valueOf(p0c.Td));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.sf));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.of));
        hashSet.add(Integer.valueOf(p0c.qf));
        hashSet.add(Integer.valueOf(p0c.pf));
        hashSet.add(Integer.valueOf(p0c.De));
        hashSet.add(Integer.valueOf(p0c.eg));
        hashSet.add(Integer.valueOf(p0c.Gl));
        hashSet.add(Integer.valueOf(p0c.gf));
        hashSet.add(Integer.valueOf(p0c.Pe));
        hashSet.add(Integer.valueOf(p0c.n7));
        hashSet.add(Integer.valueOf(p0c.q7));
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.tf));
        hashSet.add(Integer.valueOf(p0c.Mf));
        hashSet.add(Integer.valueOf(p0c.Uf));
        hashSet.add(Integer.valueOf(p0c.Me));
        hashSet.add(Integer.valueOf(p0c.Nf));
        hashSet.add(Integer.valueOf(p0c.Je));
        hashSet.add(Integer.valueOf(p0c.He));
        hashSet.add(Integer.valueOf(p0c.Fe));
        hashSet.add(Integer.valueOf(p0c.Ee));
        hashSet.add(Integer.valueOf(p0c.p9));
        hashSet.add(Integer.valueOf(p0c.o9));
        hashSet.add(Integer.valueOf(p0c.k9));
        hashSet.add(Integer.valueOf(p0c.j9));
        hashSet.add(Integer.valueOf(p0c.i9));
        hashSet.add(Integer.valueOf(p0c.e9));
        hashSet.add(Integer.valueOf(p0c.g9));
        hashSet.add(Integer.valueOf(p0c.c9));
        hashSet.add(Integer.valueOf(p0c.d9));
        hashSet.add(Integer.valueOf(p0c.U8));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.O8));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.Cb));
        hashSet.add(Integer.valueOf(p0c.id));
        hashSet.add(Integer.valueOf(p0c.Ib));
        hashSet.add(Integer.valueOf(p0c.vd));
        hashSet.add(Integer.valueOf(p0c.ba));
        hashSet.add(Integer.valueOf(p0c.aa));
        hashSet.add(Integer.valueOf(p0c.Z9));
        hashSet.add(Integer.valueOf(p0c.Y9));
        hashSet.add(Integer.valueOf(p0c.Ac));
        hashSet.add(Integer.valueOf(p0c.bf));
        hashSet.add(Integer.valueOf(p0c.Cc));
        hashSet.add(Integer.valueOf(p0c.Bc));
        hashSet.add(Integer.valueOf(p0c.df));
        hashSet.add(Integer.valueOf(p0c.cf));
        hashSet.add(Integer.valueOf(p0c.gd));
        hashSet.add(Integer.valueOf(p0c.Ue));
        hashSet.add(Integer.valueOf(p0c.fd));
        hashSet.add(Integer.valueOf(p0c.Te));
        hashSet.add(Integer.valueOf(p0c.Bb));
        hashSet.add(Integer.valueOf(p0c.zc));
        hashSet.add(Integer.valueOf(p0c.Ab));
        hashSet.add(Integer.valueOf(p0c.yc));
        hashSet.add(Integer.valueOf(p0c.Fd));
        hashSet.add(Integer.valueOf(p0c.Lb));
        hashSet.add(Integer.valueOf(p0c.we));
        hashSet.add(Integer.valueOf(p0c.ve));
        hashSet.add(Integer.valueOf(p0c.wc));
        hashSet.add(Integer.valueOf(p0c.ue));
        hashSet.add(Integer.valueOf(p0c.vc));
        hashSet.add(Integer.valueOf(p0c.te));
        hashSet.add(Integer.valueOf(p0c.uc));
        hashSet.add(Integer.valueOf(p0c.se));
        hashSet.add(Integer.valueOf(p0c.tc));
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.sc));
        hashSet.add(Integer.valueOf(p0c.qe));
        hashSet.add(Integer.valueOf(p0c.rc));
        hashSet.add(Integer.valueOf(p0c.pe));
        hashSet.add(Integer.valueOf(p0c.qc));
        hashSet.add(Integer.valueOf(p0c.oe));
        hashSet.add(Integer.valueOf(p0c.pc));
        hashSet.add(Integer.valueOf(p0c.ne));
        hashSet.add(Integer.valueOf(p0c.oc));
        hashSet.add(Integer.valueOf(p0c.me));
        hashSet.add(Integer.valueOf(p0c.nc));
        hashSet.add(Integer.valueOf(p0c.le));
        hashSet.add(Integer.valueOf(p0c.mc));
        hashSet.add(Integer.valueOf(p0c.ke));
        hashSet.add(Integer.valueOf(p0c.lc));
        hashSet.add(Integer.valueOf(p0c.je));
        hashSet.add(Integer.valueOf(p0c.kc));
        hashSet.add(Integer.valueOf(p0c.ge));
        hashSet.add(Integer.valueOf(p0c.ie));
        hashSet.add(Integer.valueOf(p0c.he));
        hashSet.add(Integer.valueOf(p0c.fe));
        hashSet.add(Integer.valueOf(p0c.gc));
        hashSet.add(Integer.valueOf(p0c.ee));
        hashSet.add(Integer.valueOf(p0c.fc));
        hashSet.add(Integer.valueOf(p0c.de));
        hashSet.add(Integer.valueOf(p0c.ec));
        hashSet.add(Integer.valueOf(p0c.ce));
        hashSet.add(Integer.valueOf(p0c.Xb));
        hashSet.add(Integer.valueOf(p0c.Wb));
        hashSet.add(Integer.valueOf(p0c.be));
        hashSet.add(Integer.valueOf(p0c.ae));
        hashSet.add(Integer.valueOf(p0c.Yb));
        hashSet.add(Integer.valueOf(p0c.ac));
        hashSet.add(Integer.valueOf(p0c.Zb));
        hashSet.add(Integer.valueOf(p0c.Xd));
        hashSet.add(Integer.valueOf(p0c.Wd));
        hashSet.add(Integer.valueOf(p0c.Zd));
        hashSet.add(Integer.valueOf(p0c.dc));
        hashSet.add(Integer.valueOf(p0c.Yd));
        hashSet.add(Integer.valueOf(p0c.Vd));
        hashSet.add(Integer.valueOf(p0c.cc));
        hashSet.add(Integer.valueOf(p0c.bc));
        hashSet.add(Integer.valueOf(p0c.Sd));
        hashSet.add(Integer.valueOf(p0c.Rd));
        hashSet.add(Integer.valueOf(p0c.Sb));
        hashSet.add(Integer.valueOf(p0c.Od));
        hashSet.add(Integer.valueOf(p0c.Rb));
        hashSet.add(Integer.valueOf(p0c.Nd));
        hashSet.add(Integer.valueOf(p0c.Md));
        hashSet.add(Integer.valueOf(p0c.Qb));
        hashSet.add(Integer.valueOf(p0c.Ld));
        hashSet.add(Integer.valueOf(p0c.Pb));
        hashSet.add(Integer.valueOf(p0c.Kd));
        hashSet.add(Integer.valueOf(p0c.Ob));
        hashSet.add(Integer.valueOf(p0c.Jd));
        hashSet.add(Integer.valueOf(p0c.Id));
        hashSet.add(Integer.valueOf(p0c.Gd));
        hashSet.add(Integer.valueOf(p0c.Cd));
        hashSet.add(Integer.valueOf(p0c.Kb));
        hashSet.add(Integer.valueOf(p0c.Bd));
        hashSet.add(Integer.valueOf(p0c.Kc));
        hashSet.add(Integer.valueOf(p0c.Ad));
        hashSet.add(Integer.valueOf(p0c.Jb));
        hashSet.add(Integer.valueOf(p0c.zd));
        hashSet.add(Integer.valueOf(p0c.hd));
        hashSet.add(Integer.valueOf(p0c.yd));
        hashSet.add(Integer.valueOf(p0c.xd));
        hashSet.add(Integer.valueOf(p0c.wd));
        hashSet.add(Integer.valueOf(p0c.ud));
        hashSet.add(Integer.valueOf(p0c.td));
        hashSet.add(Integer.valueOf(p0c.sd));
        hashSet.add(Integer.valueOf(p0c.rd));
        hashSet.add(Integer.valueOf(p0c.qd));
        hashSet.add(Integer.valueOf(p0c.ka));
        hashSet.add(Integer.valueOf(p0c.l7));
        hashSet.add(Integer.valueOf(p0c.tb));
        hashSet.add(Integer.valueOf(p0c.pd));
        hashSet.add(Integer.valueOf(p0c.od));
        hashSet.add(Integer.valueOf(p0c.Gb));
        hashSet.add(Integer.valueOf(p0c.nd));
        hashSet.add(Integer.valueOf(p0c.md));
        hashSet.add(Integer.valueOf(p0c.ld));
        hashSet.add(Integer.valueOf(p0c.Fb));
        hashSet.add(Integer.valueOf(p0c.Eb));
        hashSet.add(Integer.valueOf(p0c.kd));
        hashSet.add(Integer.valueOf(p0c.jd));
        hashSet.add(Integer.valueOf(p0c.Db));
        hashSet.add(Integer.valueOf(p0c.ed));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.zb));
        hashSet.add(Integer.valueOf(p0c.yb));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Sc));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.Pc));
        hashSet.add(Integer.valueOf(p0c.Xc));
        hashSet.add(Integer.valueOf(p0c.Vc));
        hashSet.add(Integer.valueOf(p0c.Uc));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.i8));
        hashSet.add(Integer.valueOf(p0c.h8));
        hashSet.add(Integer.valueOf(p0c.g8));
        hashSet.add(Integer.valueOf(p0c.f8));
        hashSet.add(Integer.valueOf(p0c.e8));
        hashSet.add(Integer.valueOf(p0c.d8));
        hashSet.add(Integer.valueOf(p0c.c8));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.ad));
        hashSet.add(Integer.valueOf(p0c.Zc));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.ja));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.v8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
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
        nia d = nia.d(messageMedia, this.m6, this.G5, this.n4, null, null, z, i2);
        d.K = W6();
        d.S = j;
        d.T = i7();
        d.V = this.z5;
        getSendMessagesHelper().q0(d);
        if (this.h4 == 0) {
            ca(false);
        }
        if (i == 0 || i == 1) {
            D4();
        }
        if (this.J5) {
            this.j6 = true;
        }
    }

    public final void b5() {
        ArrayList arrayList;
        int i;
        if (this.ub) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.N6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long h1 = ((fc7) arrayList.get(i3)).h1();
                if (j != h1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((fc7) arrayList.remove(i2));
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
                    arrayList3.add((fc7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void b6() {
        int i;
        int i2;
        if (this.h3 == null && getParentActivity() != null) {
            ss1 ss1Var = new ss1(this, getParentActivity(), (byte) 1);
            this.h3 = ss1Var;
            ss1Var.setClickable(false);
            this.h3.setWillNotDraw(false);
            this.Md.s(4, false, false);
            this.h3.setClipToPadding(false);
            jo joVar = new jo(getParentActivity(), true, true, true);
            this.k3 = joVar;
            a73 a73Var = a73.h;
            joVar.b(0.25f, 280L, a73Var);
            this.k3.setTextSize(bm.M(15.0f));
            this.k3.setTypeface(bm.o());
            r1c.U(this.k3, p0c.kf, getResourceProvider());
            this.k3.setGravity(3);
            this.h3.addView(this.k3, o6f.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.X.addView(this.h3, o6f.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            jo joVar2 = new jo(getParentActivity(), true, false, true);
            this.l3 = joVar2;
            joVar2.b(0.0f, 420L, a73Var);
            this.l3.setScaleProperty(0.7f);
            this.l3.setTextSize(bm.M(15.0f));
            this.l3.setGravity(5);
            this.l3.setTypeface(bm.o());
            r1c.U(this.l3, p0c.i6, getResourceProvider());
            jo joVar3 = this.l3;
            if (this.Jd.f) {
                i = 2131745408;
            } else {
                i = 2131745407;
            }
            joVar3.setText(wi6.M0(i, null));
            jo joVar4 = this.l3;
            joVar4.n = false;
            joVar4.setPadding(bm.M(15.33f), 0, bm.M(15.33f), 0);
            this.l3.setOnClickListener(new qm1(this, (byte) 2));
            this.l3.setAlpha(0.5f);
            this.l3.setClickable(false);
            this.h3.addView(this.l3, o6f.e(-2, -1, 117));
            jo joVar5 = new jo(getParentActivity(), true, true, true);
            this.m3 = joVar5;
            joVar5.setGravity(17);
            this.m3.setTypeface(bm.o());
            r1c.U(this.m3, p0c.mf, getResourceProvider());
            this.m3.setTextSize(bm.M(15.0f));
            jo joVar6 = this.m3;
            int i3 = p0c.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = p0c.c6;
            r1c.R(joVar6, p0c.e0(themedColor, p0c.s(themedColor2, getThemedColor(i4))), r1c.M(i3), r1c.p(i3, i4), getResourceProvider());
            jo joVar7 = this.m3;
            if (this.E0.O) {
                i2 = 2131745473;
            } else {
                i2 = 2131745456;
            }
            joVar7.setText(wi6.M0(i2, null));
            this.m3.setOnClickListener(new qm1(this, (byte) 3));
            this.m3.setVisibility(8);
            this.m3.setAlpha(0.0f);
            this.h3.addView(this.m3, o6f.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!bf2.T(chat) || this.e.megagroup) && this.h4 != 7 && !bf2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.j3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.j3.setImageResource(2131232431);
                r1c.s(this.j3, p0c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.j3;
                int i5 = p0c.t8;
                r1c.R(imageView2, p0c.d0(getThemedColor(i5), 1, -1), null, r1c.M(i5), getResourceProvider());
                this.h3.addView(this.j3, o6f.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.j3.setOnClickListener(new qm1(this, (byte) 4));
                this.j3.setContentDescription(wi6.M0(2131754775, null));
            }
            if (this.h4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.i3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232090);
                r1c.s(this.i3, p0c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.i3;
                int i6 = p0c.t8;
                r1c.R(imageView4, p0c.d0(getThemedColor(i6), 1, -1), null, r1c.M(i6), getResourceProvider());
                this.h3.addView(this.i3, o6f.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new qm1(this, (byte) 5));
                this.i3.setContentDescription(wi6.M0(2131748737, null));
            }
        }
    }

    public final defpackage.rn8 b7(defpackage.fc7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.b7(fc7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rn8");
    }

    public final boolean b8() {
        int i = this.h4;
        if (((i == 0 && this.t4 == 0) || i == 3) && this.m6 == getUserConfig().e() && !a8()) {
            return true;
        }
        return false;
    }

    public final void b9(long j, boolean z, boolean z2) {
        if (!bm.G1(getParentActivity())) {
            return;
        }
        gwb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ba(fc7 fc7Var) {
        e eVar;
        zv1 zv1Var;
        tr5 tr5Var = this.parentLayout;
        if (tr5Var == null) {
            return;
        }
        long j = fc7Var.k.action.channel_id;
        if (tr5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        tr5 tr5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof zv1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = tr5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) tr5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof zv1) {
                    ((ActionBarLayout) tr5Var2).b(indexOf, new zv1(j47.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) tr5Var2).b(indexOf, new ProfileActivity(j47.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof eb2) {
                    ((ActionBarLayout) tr5Var2).b(indexOf, new eb2(j47.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ji2) {
                    if (((ji2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) tr5Var2).b(indexOf, new ji2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            zv1Var = this;
        } else {
            zv1Var = this;
            bm.g3(new og7(zv1Var, eVar, fc7Var, tr5Var2, (byte) 27));
        }
        bm.h3(new ep0(zv1Var, j, (byte) 1), 1000L);
    }

    public final void bb(fc7 fc7Var) {
        ArrayList arrayList = this.N6;
        int indexOf = arrayList.indexOf(fc7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iu1 iu1Var = this.E0;
            if (iu1Var != null && !iu1Var.O) {
                iu1Var.K(iu1Var.K + indexOf, true);
            }
        }
    }

    public final void bc() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = bf2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (bf2.N(chat2)) {
                    bj5 bj5Var = new bj5(a());
                    bj5Var.m0 = this;
                    presentFragment(bj5Var);
                    return;
                }
                return;
            } else if (bf2.w(1, chat2)) {
                fj1 fj1Var = new fj1(a());
                fj1Var.m0 = this;
                presentFragment(fj1Var);
                return;
            } else {
                return;
            }
        }
        this.Fa = new vg2(this, this.Ia);
        this.B0.setOnInterceptTouchListener(new yn0((byte) 23));
        Ib(this.n1, false);
        showDialog(this.Fa, new nm1(this, (byte) 1));
    }

    public final void bd(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.bd(boolean):void");
    }

    @Override
    public final long c() {
        int i;
        if (!this.y4 && (i = this.h4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.t4;
    }

    public final void c5(boolean z) {
        tk7 tk7Var;
        if (this.e4 == 2 && (tk7Var = this.c4) != null) {
            String str = this.K3;
            hb7 hb7Var = tk7Var.F;
            if (!TextUtils.equals(tk7Var.y, str)) {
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
                bm.r(hb7Var);
                mhb mhbVar = tk7Var.E;
                if (mhbVar != null && mhbVar.I != 0) {
                    ConnectionsManager.getInstance(mhbVar.c).cancelRequest(mhbVar.I, true);
                    mhbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    tk7Var.y = str;
                    tk7Var.E = new mhb(tk7Var.r, str2, trim);
                    if (z) {
                        hb7Var.run();
                    } else {
                        bm.h3(hb7Var, 1000L);
                    }
                }
                mhb mhbVar2 = tk7Var.E;
                if (mhbVar2 != null && mhbVar2.J > 0) {
                    tk7Var.f();
                }
            }
        }
    }

    public final void c6() {
        if (this.t2 == null && this.J1 == null) {
            po4 po4Var = new po4(getParentActivity(), this.Ia);
            this.s2 = po4Var;
            po4Var.setViewType(7);
            teb tebVar = new teb(getParentActivity(), this.s2, 1, null);
            this.t2 = tebVar;
            tebVar.setClickable(true);
            this.t2.d.setText(wi6.M0(2131747764, null));
            this.t2.setVisibility(8);
            this.t2.addView(this.s2, 0);
            this.t2.e(true, false);
            this.a4.addView(this.t2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            tl5 tl5Var = new tl5(this.currentAccount, this.resourceProvider, parentActivity);
            this.J1 = tl5Var;
            tl5Var.setOnHashtagClickListener(new lm1(this, (byte) 1));
            this.J1.setOnScrollListener(new y(this, (byte) 15));
            this.J1.setVisibility(8);
            this.a4.addView(this.J1, -1, -1);
            C5();
            A5();
        }
    }

    public final int c7() {
        if (this.h4 == 5) {
            return (int) this.t4;
        }
        return 0;
    }

    public final boolean c8() {
        kec kecVar = this.h2;
        if (kecVar != null && kecVar.U && kecVar.a.f) {
            return true;
        }
        return false;
    }

    public final void c9() {
        T5(false);
        boolean z = this.fragmentBeginToShow;
        yr1 yr1Var = this.B0;
        if (!z) {
            yr1Var.X1 = false;
            yr1Var.Y1 = false;
            yr1Var.setEmptyView(this.g1);
            yr1 yr1Var2 = this.B0;
            yr1Var2.X1 = true;
            yr1Var2.Y1 = true;
            return;
        }
        yr1Var.setEmptyView(this.g1);
    }

    public final void ca(boolean z) {
        int i;
        if (this.B0 != null) {
            ArrayList arrayList = this.N6;
            if (!arrayList.isEmpty() && !this.ab.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((fc7) arrayList.get(i)).A4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.D0.g1(i, 0);
                this.B0.I0();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        ldc ldcVar;
        jc9 jc9Var;
        sx1 sx1Var;
        if ((this.h4 != 5 || (!this.N6.isEmpty() && this.t4 != 0)) && (((ldcVar = this.o0) == null || (ldcVar.y <= 0.0f && !ldcVar.c0)) && !this.C9 && !this.Jd.f && this.O9)) {
            ps1 ps1Var = this.b0;
            if (!ps1Var.u3 && ((!ps1Var.d1 || (sx1Var = ps1Var.f1) == null || sx1Var.getVisibility() != 0) && ((!ps1Var.K0() || !ps1Var.m0.w) && !e.hasSheets(ps1Var.E3) && this.ra == 0.0f && ((jc9Var = this.Ba) == null || !jc9Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb() {
        if (this.k8 == null && this.l8 == null && this.m8 == null) {
            yz yzVar = this.p8;
            if (yzVar != null) {
                bm.r(yzVar);
                this.p8 = null;
            }
            this.g8 = Integer.MAX_VALUE;
            this.i8 = false;
            this.j8 = 0L;
            this.k8 = null;
            this.l8 = null;
            this.m8 = null;
        }
    }

    public final void cc(boolean r31, defpackage.fc7 r32, defpackage.fc7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.ov1 r38, boolean r39, long r40, defpackage.te7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.cc(boolean, fc7, fc7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, ov1, boolean, long, te7, boolean):void");
    }

    public final void cd() {
        fc7 fc7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                yr1 yr1Var = this.B0;
                if (yr1Var != null) {
                    int childCount = yr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.B0.getChildAt(i);
                        if (childAt instanceof yd2) {
                            fc7Var = ((yd2) childAt).getMessageObject();
                        } else {
                            fc7Var = null;
                        }
                        if (fc7Var != null && fc7Var.i1() < 0) {
                            long j = fc7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.y();
                return;
            }
            fc7 fc7Var2 = SecretMediaViewer.d().g0;
            if (fc7Var2 != null && !fc7Var2.X3()) {
                MediaController.y();
                fc7Var2.i1();
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        this.V.d();
        jd();
        Rc();
        x5();
        u5();
        z5();
        y5();
        C5();
        M7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Sb != z) {
            this.Sb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView d6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        bm.r(this.S8);
        if (this.M8 == null) {
            ss1 ss1Var = new ss1(this, getParentActivity(), (byte) 2);
            this.M8 = ss1Var;
            ss1Var.setOutlineProvider(new km0(this, (byte) 3));
            this.M8.setClipToOutline(true);
            this.M8.setWillNotDraw(false);
            gy gyVar = new gy(getParentActivity());
            this.O8 = gyVar;
            gyVar.setBackgroundColor(0);
            if (z) {
                this.M8.addView(this.O8, o6f.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.P8 = textureView;
            textureView.setOpaque(false);
            this.O8.addView(this.P8, o6f.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.M8.getParent();
        if (viewGroup != null && viewGroup != this.n1) {
            viewGroup.removeView(this.M8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            nu1 nu1Var = this.n1;
            nu1Var.addView(this.M8, nu1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(bm.f3(d8(), R7()), bm.f3(d8(), R7())));
        }
        this.M8.setTag(null);
        this.O8.setDrawingReady(false);
        return this.P8;
    }

    public final long d7() {
        if (this.h4 == 3) {
            return this.t4;
        }
        return 0L;
    }

    public final boolean d8() {
        kec kecVar = this.h2;
        if (kecVar != null) {
            return kecVar.c;
        }
        if (bf2.c0(this.e) && H4()) {
            return true;
        }
        return false;
    }

    public final void d9() {
        long j;
        Integer valueOf = Integer.valueOf(this.o6);
        ArrayList arrayList = this.A6;
        arrayList.add(valueOf);
        if (this.h4 == 7) {
            am5 a = am5.a(this.currentAccount);
            String str = this.K3;
            int i = this.classGuid;
            int i2 = this.e4;
            int i3 = this.o6;
            this.o6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.Q7 != 0) {
            pk7 messagesController = getMessagesController();
            long j2 = this.m6;
            long j3 = this.e7;
            int i4 = this.Q7;
            int i5 = this.classGuid;
            int i6 = this.h4;
            long j4 = this.t4;
            int i7 = this.D4;
            int i8 = this.o6;
            this.o6 = i8 + 1;
            messagesController.i3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.y4);
        } else if (this.N7 != 0 && (!i8() || this.N7 == this.g8 || this.y4)) {
            this.R7 = this.N7;
            int i9 = this.C7;
            if (i9 != 0) {
                this.e7 = i9;
                pk7 messagesController2 = getMessagesController();
                long j5 = this.e7;
                boolean z = this.A7;
                byte b = this.z7;
                int i10 = this.N7;
                int i11 = this.classGuid;
                int i12 = this.h4;
                long j6 = this.t4;
                int i13 = this.D4;
                int i14 = this.o6;
                this.o6 = i14 + 1;
                messagesController2.i3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.y4);
            } else {
                pk7 messagesController3 = getMessagesController();
                long j7 = this.m6;
                long j8 = this.e7;
                boolean z2 = this.A7;
                byte b2 = this.z7;
                int i15 = this.N7;
                int i16 = this.classGuid;
                int i17 = this.h4;
                long j9 = this.t4;
                int i18 = this.D4;
                int i19 = this.o6;
                this.o6 = i19 + 1;
                messagesController3.i3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.y4);
            }
        } else if (this.B7) {
            this.o6++;
        } else {
            pk7 messagesController4 = getMessagesController();
            long j10 = this.m6;
            long j11 = this.e7;
            boolean z3 = this.A7;
            byte b3 = this.z7;
            int i20 = this.N7;
            int i21 = this.classGuid;
            int i22 = this.h4;
            long j12 = this.t4;
            int i23 = this.D4;
            int i24 = this.o6;
            this.o6 = i24 + 1;
            messagesController4.i3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.y4);
        }
        int i25 = this.h4;
        if (i25 == 0 || (i25 == 3 && d7() == getUserConfig().e())) {
            if (i8() && !this.y4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.o6));
            pk7 messagesController5 = getMessagesController();
            long j13 = this.m6;
            long j14 = this.e7;
            int i26 = this.classGuid;
            if (this.h4 == 3) {
                j = 0;
            } else {
                j = this.t4;
            }
            long j15 = j;
            int i27 = this.D4;
            int i28 = this.o6;
            this.o6 = i28 + 1;
            messagesController5.i3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.y4);
        }
    }

    public final boolean da() {
        ps1 ps1Var = this.b0;
        boolean z = ps1Var.o3;
        if (z) {
            ps1Var.h2();
            this.T3 = true;
        }
        bm.k3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void db(boolean z) {
        fc7 fc7Var = this.e8;
        if (fc7Var != null) {
            if (z) {
                boolean[] zArr = this.X6;
                zArr[1] = true;
                zArr[0] = true;
                this.c8 = 0;
                this.d7 = 0;
            }
            this.Y7 = 0;
            this.Z7 = false;
            ab(fc7Var);
            this.e8 = null;
        }
    }

    public final void dc(boolean z, fc7 fc7Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, ov1 ov1Var, boolean z3, long j, boolean z4) {
        cc(z, fc7Var, null, arrayList, webPage, z2, i, ov1Var, z3, j, null, z4);
    }

    public final void dd(fc7 fc7Var, boolean z) {
        if (this.E0 == null) {
            return;
        }
        getNotificationCenter().d(new vh7(this, fc7Var, z, (byte) 9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        fc7 fc7Var;
        TLRPC.MessageReplies messageReplies;
        fc7 fc7Var2;
        tr5 tr5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull a2;
        TLRPC.User Z1;
        boolean z;
        TLRPC.User Z12;
        sr1 sr1Var;
        ps1 ps1Var;
        TLRPC.Chat chat;
        zw3 editField;
        boolean z2;
        boolean z3;
        ngb ngbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ps1 ps1Var2;
        zv1 zv1Var = this;
        if (i == xw7.C) {
            zv1Var.t6(objArr);
            return;
        }
        if (i == xw7.r4) {
            yr1 yr1Var = zv1Var.B0;
            if (yr1Var != null) {
                yr1Var.n1();
            }
            gb7 gb7Var = zv1Var.qa;
            if (gb7Var != null) {
                gb7Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == xw7.H) {
                if (((Integer) objArr[0]).intValue() == zv1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        zv1Var.finishFragment();
                        i5.b(zv1Var.currentAccount);
                    }
                }
            } else if (i == xw7.y3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                l51 l51Var = zv1Var.Z1;
                if (l51Var != null && l51Var.isShowing()) {
                    zv1Var.Z1.V(true);
                }
                if (z2 && (ps1Var2 = zv1Var.b0) != null && ps1Var2.U0()) {
                    zv1Var.b0.N0(true);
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
                        if ((dialog instanceof ngb) && (tL_messages_stickerSet = (ngbVar = (ngb) dialog).I1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            ngbVar.I1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (ngbVar.j1 != null) {
                                ngbVar.R0();
                                ngbVar.P0();
                                ngbVar.j1.f();
                            }
                            ngbVar.O0();
                            uz6.e0(ngbVar.a).t1(ngbVar.I1);
                            ngbVar.z0();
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
                                    j41 j41Var = new j41(ngbVar.c, zv1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744325;
                                    } else {
                                        i3 = 2131744326;
                                    }
                                    b41 q = j41Var.q(document, wi6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final ngb ngbVar2 = new ngb(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.b0, zv1Var.Ia);
                            final boolean z6 = z3;
                            zv1Var = this;
                            ngbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    zv1.this.Y8(objArr, ngbVar2, z6, stickerSet2);
                                }
                            });
                            zv1Var.showDialog(ngbVar2);
                        }
                    }
                }
            } else if (i == xw7.q4) {
                yr1 yr1Var2 = zv1Var.B0;
                if (yr1Var2 != null) {
                    yr1Var2.n1();
                }
                TextView textView = zv1Var.g3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    xxa xxaVar = zv1Var.T2[i5];
                    if (xxaVar != null) {
                        xxaVar.invalidate();
                    }
                }
                hs1 hs1Var = zv1Var.Y1;
                if (hs1Var != null) {
                    hs1Var.getListView().n1();
                }
                cv cvVar = zv1Var.b4;
                if (cvVar != null) {
                    cvVar.n1();
                }
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ps1 ps1Var3 = zv1Var.b0;
                if (ps1Var3 != null && (editField = ps1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                nv1[] nv1VarArr = zv1Var.U2;
                nv1 nv1Var = nv1VarArr[0];
                if (nv1Var != null) {
                    nv1Var.invalidate();
                }
                nv1 nv1Var2 = nv1VarArr[1];
                if (nv1Var2 != null) {
                    nv1Var2.invalidate();
                }
            } else if (i == xw7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == xw7.i1) {
                Long l = (Long) objArr[0];
                if (zv1Var.u8 != null && (chat = zv1Var.e) != null && chat.id == l.longValue()) {
                    zv1Var.u8.online_count = ((Integer) objArr[1]).intValue();
                    sr1 sr1Var2 = zv1Var.q1;
                    if (sr1Var2 != null) {
                        sr1Var2.m();
                        zv1Var.q1.n(false);
                    }
                }
            } else if (i == xw7.F) {
                if (((Long) objArr[0]).longValue() == zv1Var.m6 && (ps1Var = zv1Var.b0) != null) {
                    ps1Var.H2(false, true);
                }
            } else if (i == xw7.o3) {
                ps1 ps1Var4 = zv1Var.b0;
                if (ps1Var4 != null) {
                    ps1Var4.I2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = pk7.w5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (zv1Var.e != null) {
                        TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(zv1Var.e.id));
                        if (M0 != null) {
                            zv1Var.e = M0;
                        }
                    } else if (zv1Var.f != null && (Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.f.id))) != null) {
                        zv1Var.f = Z1;
                    }
                    zv1Var.Bd(true);
                }
                if (!zv1Var.i8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (zv1Var.e != null && (sr1Var = zv1Var.q1) != null) {
                        sr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    zv1Var.s();
                    zv1Var.Ld(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && zv1Var.e != null) {
                    zv1Var.X7();
                    TLRPC.Chat M02 = zv1Var.getMessagesController().M0(Long.valueOf(zv1Var.e.id));
                    if (M02 != null) {
                        zv1Var.e = M02;
                        zv1Var.X7();
                        z = !zv1Var.i8();
                        zv1Var.Sc(false);
                        ps1 ps1Var5 = zv1Var.b0;
                        if (ps1Var5 != null) {
                            ps1Var5.M1(zv1Var.currentAccount, zv1Var.m6);
                        }
                        b64 b64Var = zv1Var.U3;
                        if (b64Var != null) {
                            b64Var.i();
                        }
                    }
                }
                TLRPC.User user = zv1Var.f;
                if (user != null && moc.w(user) && (Z12 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.f.id))) != null) {
                    zv1Var.f = Z12;
                }
                if (zv1Var.h2 != null) {
                    boolean H4 = zv1Var.H4();
                    kec kecVar = zv1Var.h2;
                    if (kecVar.c != H4) {
                        kecVar.setTabsEnabled(H4);
                        if (zv1Var.o0 != null && !zv1Var.j8()) {
                            zv1Var.o0.d();
                        }
                        zv1Var.Id();
                    }
                }
                sr1 sr1Var3 = zv1Var.q1;
                if (sr1Var3 != null && z) {
                    sr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    zv1Var.Ed(true);
                }
                t7 t7Var = zv1Var.k0;
                if (t7Var != null) {
                    if (bf2.T(zv1Var.e) && !bf2.p0(zv1Var.e)) {
                        long j2 = zv1Var.e.linked_monoforum_id;
                        if (j2 != 0 && bf2.z(zv1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                zf4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!zv1Var.tb) {
                    if (longValue == zv1Var.m6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = zv1Var.h4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !zv1Var.isPaused && LaunchActivity.T() == zv1Var && zv1Var.y5 == null && !arrayList.isEmpty() && ((fc7) arrayList.get(0)).i1() < 0) {
                                int i1 = ((fc7) arrayList.get(0)).i1();
                                if (((fc7) arrayList.get(0)).k != null && ((fc7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                zv1Var.ya(i1, z5);
                            }
                            zf4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !zv1Var.Bd && zv1Var.f != null && zv1Var.a() != zv1Var.getUserConfig().e() && (a2 = zv1Var.getMessagesController().a2(zv1Var.f.id)) != null && a2.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    fc7 fc7Var3 = (fc7) arrayList.get(i4);
                                    if (fc7Var3.i1() > 0 && !fc7Var3.X3() && !fc7Var3.A4()) {
                                        zv1Var.Bd = true;
                                        zv1Var.getMessagesController().h3(zv1Var.f, zv1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            zv1Var.Pa(arrayList, true);
                        }
                    } else if (bf2.T(zv1Var.e) && !zv1Var.e.megagroup && (chatFull = zv1Var.u8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            fc7 fc7Var4 = (fc7) arrayList.get(i9);
                            if (fc7Var4.n4()) {
                                zv1Var.O6.put(fc7Var4.i1(), fc7Var4);
                            }
                        }
                        zv1Var.H5();
                    }
                    zf4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == xw7.E) {
                zv1Var.W9(true);
            } else if (i == xw7.D) {
                zv1Var.y4();
            } else if (i == xw7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == zv1Var.m6) {
                        zv1Var.finishFragment();
                    }
                } else if (bm.S1() && (tr5Var = zv1Var.parentLayout) != null && tr5Var.getFragmentStack().size() > 1) {
                    zv1Var.finishFragment();
                } else {
                    zv1Var.removeSelfFromStack(true);
                }
            } else if (i == xw7.t) {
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
                int i10 = xw7.A;
                SparseArray[] sparseArrayArr = zv1Var.H6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = zv1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (fc7Var2 = (fc7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && fc7Var2.C2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (zv1Var.J5) {
                            ym1 ym1Var = zv1Var.E4;
                            if (ym1Var != null) {
                                bm.r(ym1Var);
                                zv1Var.E4 = null;
                            }
                            fc7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            ym1 ym1Var2 = new ym1(zv1Var, fc7Var2, intValue3);
                            zv1Var.E4 = ym1Var2;
                            bm.h3(ym1Var2, 500L);
                        }
                    }
                } else if (i == xw7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = zv1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (fc7Var = (fc7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = fc7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer A1 = zv1Var.getMessagesController().A1(bf2.M(zv1Var.e, zv1Var.getMessagesController().N0(zv1Var.e.id), false));
                            int size3 = fc7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (fc7.F1(fc7Var.k.replies.recent_repliers.get(i11)) == fc7.F1(A1)) {
                                    fc7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            fc7Var.k.replies.recent_repliers.add(0, A1);
                        }
                        TLRPC.MessageReplies messageReplies2 = fc7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = xw7.z;
                    int i13 = xw7.y;
                    if ((i == i13 || i == i12) && zv1Var.m6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = zv1Var.t4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = zv1Var.B4;
                            ArrayList arrayList2 = zv1Var.N6;
                            if (intValue4 > i14) {
                                zv1Var.B4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    fc7 fc7Var5 = (fc7) arrayList2.get(i15);
                                    int i16 = fc7Var5.i1();
                                    if (!fc7Var5.X3() && i16 > 0 && i16 <= zv1Var.B4) {
                                        if (!fc7Var5.P4()) {
                                            break;
                                        }
                                        fc7Var5.U5();
                                        iu1 iu1Var = zv1Var.E0;
                                        if (iu1Var != null) {
                                            iu1Var.H(fc7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > zv1Var.C4) {
                                zv1Var.C4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i17 = 0; i17 < size5; i17++) {
                                    fc7 fc7Var6 = (fc7) arrayList2.get(i17);
                                    int i18 = fc7Var6.i1();
                                    if (fc7Var6.X3() && i18 > 0 && i18 <= zv1Var.C4) {
                                        if (!fc7Var6.P4()) {
                                            break;
                                        }
                                        fc7Var6.U5();
                                        iu1 iu1Var2 = zv1Var.E0;
                                        if (iu1Var2 != null) {
                                            iu1Var2.M(fc7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        zv1Var.o6(i, objArr);
        zv1Var.p6(i, objArr);
        zv1Var.q6(i, objArr);
        zv1Var.r6(i, objArr);
        zv1Var.s6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        l51 l51Var = this.Z1;
        if (l51Var != null && this.visibleDialog == l51Var) {
            l51Var.p1.r0(false);
            this.Z1.d();
            this.Z1.p1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Z1 && dialog != this.Fa && !(dialog instanceof by0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e5() {
        TLRPC.Chat M0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
            if (Z1 != null) {
                Aa("");
                ImageView imageView = this.j3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                ub(null, Z1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            Aa("");
            ImageView imageView2 = this.j3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            ub(M0, null);
        }
    }

    public final void e6() {
        if (this.n1 != null && this.a2 == null && getParentActivity() != null) {
            this.a2 = new m7((byte) 1, getParentActivity(), this);
            L7();
            TextView textView = new TextView(getParentActivity());
            this.ed = textView;
            int i = p0c.Re;
            r1c.X(textView, i, getResourceProvider());
            this.ed.setTextSize(1, 14.0f);
            this.ed.setGravity(17);
            this.ed.setPadding(bm.M(16.0f), bm.M(10.0f), bm.M(16.0f), bm.M(10.0f));
            this.ed.setText(wi6.M0(2131744828, null));
            this.c1.addView(this.ed, o6f.o(-1, -2));
            this.c1.i(2, this.ed);
            this.c1.h(this.ed);
            this.c1.j(this.ed, false, false);
            this.a2.setClickable(true);
            this.c1.addView(this.a2, o6f.o(-1, 44));
            this.c1.i(2, this.a2);
            this.c1.h(this.a2);
            TextView textView2 = new TextView(getParentActivity());
            this.d2 = textView2;
            int i2 = p0c.k7;
            r1c.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.d2;
            float M = bm.M(18.0f);
            int M2 = bm.M(4.0f);
            r1c.R(textView3, p0c.U(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, r1c.g(i2, 25), getResourceProvider());
            this.d2.setTag(Integer.valueOf(i2));
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(bm.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setGravity(17);
            this.a2.addView(this.d2, o6f.e(-1, -1, 51));
            this.d2.setOnClickListener(new qm1(this, (byte) 7));
            ud6 ud6Var = new ud6(getParentActivity(), this.Ia);
            this.j2 = ud6Var;
            r1c.X(ud6Var, i, getResourceProvider());
            this.j2.setTextSize(1, 13.3f);
            this.j2.setDisablePaddingsOffset(true);
            r1c.G(this.j2, p0c.Rl, getResourceProvider());
            this.j2.setGravity(17);
            this.j2.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
            this.c1.addView(this.j2, o6f.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.c1.i(8, this.j2);
            this.c1.h(this.j2);
            TextView textView4 = new TextView(getParentActivity());
            this.b2 = textView4;
            int i3 = p0c.Se;
            r1c.X(textView4, i3, getResourceProvider());
            this.b2.setVisibility(8);
            this.b2.setTextSize(1, 14.0f);
            this.b2.setTypeface(bm.o());
            this.b2.setSingleLine(true);
            this.b2.setMaxLines(1);
            this.b2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            this.b2.setGravity(17);
            TextView textView5 = this.b2;
            float M3 = bm.M(18.0f);
            int M4 = bm.M(4.0f);
            r1c.R(textView5, p0c.U(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, r1c.g(i3, 25), getResourceProvider());
            this.a2.addView(this.b2, o6f.e(-1, -1, 51));
            this.b2.setOnClickListener(new qm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.e2 = textView6;
            r1c.X(textView6, i3, getResourceProvider());
            this.e2.setVisibility(8);
            this.e2.setTextSize(1, 14.0f);
            this.e2.setTypeface(bm.o());
            this.e2.setSingleLine(true);
            this.e2.setMaxLines(1);
            this.e2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            this.e2.setGravity(17);
            this.e2.setText(wi6.M0(2131745673, null));
            r1c.R(this.e2, p0c.d0(getThemedColor(i3) & 436207615, 3, -1), null, r1c.g(i3, 25), getResourceProvider());
            this.c1.addView(this.e2, o6f.o(-1, 48));
            this.c1.i(4, this.e2);
            this.c1.h(this.e2);
            this.e2.setOnClickListener(new qm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.k2 = imageView;
            imageView.setImageResource(2131231996);
            this.k2.setContentDescription(wi6.M0(2131751997, null));
            ImageView imageView2 = this.k2;
            int i4 = p0c.c6;
            r1c.R(imageView2, p0c.L(getThemedColor(i4), 0, 0), null, r1c.M(i4), getResourceProvider());
            r1c.s(this.k2, p0c.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.k2.setScaleType(ImageView.ScaleType.CENTER);
            this.a2.addView(this.k2, o6f.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.k2.setOnClickListener(new qm1(this, (byte) 10));
        }
    }

    public final int e7(int i) {
        return (int) xu2.B((((this.B0.getMeasuredHeight() - this.fb) - this.T9) - this.w.e()) - bm.M(53.0f), i, 2.0f, -bm.M(2.0f));
    }

    public final boolean e8() {
        if (this.n0 != null && j8()) {
            return true;
        }
        return false;
    }

    public final void e9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.k9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = bm.m;
            int i4 = this.n9;
            if (height > 0) {
                i2 = bm.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.n9) {
                zArr[0] = true;
                int i5 = this.m9;
                this.n9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void eb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.eb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void ec(ArrayList arrayList) {
        dc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void ed(fc7 fc7Var, boolean z) {
        fc7 fc7Var2;
        if (this.E0 != null && this.fragmentView != null) {
            ac7 ac7Var = (ac7) this.Q6.f(fc7Var.g1());
            if (ac7Var != null) {
                ArrayList arrayList = ac7Var.d;
                as1 as1Var = this.C0;
                if (as1Var != null) {
                    as1Var.U(ac7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((fc7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((fc7) arrayList.get(i)).H = true;
                    }
                }
                this.E0.J(true);
                return;
            }
            fc7 fc7Var3 = (fc7) this.H6[0].get(fc7Var.i1());
            if (z) {
                fc7Var.M1 = true;
                fc7Var.H = true;
            }
            if (this.E0.O) {
                kp6 kp6Var = this.Vb;
                if (kp6Var != null) {
                    fc7Var2 = (fc7) kp6Var.f(fc7Var.i1());
                } else {
                    fc7Var2 = null;
                }
                int indexOf = this.E0.Q.indexOf(fc7Var2);
                if (fc7Var2 != null && z) {
                    fc7Var2.M1 = true;
                    fc7Var2.H = true;
                }
                if (indexOf >= 0) {
                    iu1 iu1Var = this.E0;
                    iu1Var.g(iu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.N6.indexOf(fc7Var3);
            if (indexOf2 >= 0) {
                iu1 iu1Var2 = this.E0;
                iu1Var2.g(iu1Var2.K + indexOf2);
            }
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.extendActionMode(android.view.Menu):boolean");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.e;
    }

    public final void f5() {
        fc7 fc7Var;
        if (!this.S4 && (fc7Var = this.e8) != null) {
            if (this.N6.indexOf(fc7Var) >= 0) {
                this.T4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.R4 != null) {
        } else {
            an1 an1Var = new an1(this, (byte) 14);
            this.R4 = an1Var;
            bm.g3(an1Var);
        }
    }

    public final void f6() {
        int i;
        if (this.h2 == null && getParentActivity() != null) {
            if (this.N2 == null) {
                a6();
            }
            kec kecVar = new kec(getParentActivity(), this, this.currentAccount, a(), H4(), getResourceProvider());
            this.h2 = kecVar;
            kecVar.S = new eq1(this, (byte) 4);
            kecVar.setSideMenuBackgroundDrawable(this.M.c(kecVar, v7e.p(this.Ia), false));
            kec kecVar2 = this.h2;
            kecVar2.setTopMenuBackgroundDrawable(this.M.c(kecVar2, v7e.p(this.Ia), false));
            this.h2.setCurrentTopic(c());
            this.h2.setOnNewTopicSelected(new eq1(this, (byte) 5));
            this.h2.setOnTopicSelected(new um1(this, (byte) 3));
            this.h2.setOnDialogSelected(new um1(this, (byte) 4));
            int indexOfChild = this.n1.indexOfChild(this.a0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.n1.addView(this.h2, i, o6f.f(-1.0f, -1, 51, 0, -bm.M(5.0f), 0, 0));
            this.h2.m();
            Id();
            hs1 hs1Var = this.Y1;
            if (hs1Var != null) {
                hs1Var.bringToFront();
            }
        }
    }

    public final int f7(fc7 fc7Var) {
        return e7(U6(fc7Var, !TextUtils.isEmpty(this.k8))) - pb(fc7Var);
    }

    public final boolean f8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.B0 != null && hqa.c()) {
            Boolean bool = this.ic;
            if (bool == null) {
                bool = Boolean.valueOf(nf6.e(360928));
                this.ic = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.B0.getChildCount(); i3++) {
                    i2 += this.B0.getChildAt(i3).getHeight();
                    int top = this.B0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.T9) {
                    W4(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.V6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.N6;
                if ((!z3 || ((this.e7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Z6 && f2 > this.T9 && (!arrayList.isEmpty() ? i2 != 0 : this.hc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.g1) == null || frameLayout.getVisibility() != 0 || this.g1.getChildCount() <= 0) {
                    if (!z && this.g7 == 0) {
                        W4(this.fragmentBeginToShow);
                    }
                    if (hqa.o() != 0 && !this.va && this.fragmentBeginToShow) {
                        if (z && this.g7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Ia.l();
                        nu1 nu1Var = this.n1;
                        if (nu1Var != null) {
                            l = nu1Var.getBackgroundImage();
                        }
                        if (l instanceof cp7) {
                            cp7 cp7Var = (cp7) l;
                            if (cp7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    cp7Var.d();
                                    if (cp7Var.F) {
                                        cp7Var.f = 1.0f - ((cp7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        cp7Var.d = true;
                                    }
                                }
                                cp7Var.F = z2;
                                cp7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                cp7Var.E = f3;
                                cp7Var.A();
                            } else if (z2) {
                                cp7Var.A();
                            }
                        }
                    }
                    if (z || (this.g7 != 0 && System.currentTimeMillis() - this.g7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void f9(long j) {
        getMediaDataController().K0(j, j, true, this.classGuid, null);
    }

    public final void fb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.N7 = 0;
        this.D7 = false;
        this.E7 = true;
        this.A6.clear();
    }

    public final void fc(fc7 fc7Var) {
        dc(true, fc7Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void fd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        yr1 yr1Var = this.B0;
        hs1 hs1Var = this.Y1;
        if ((hs1Var != null && hs1Var.K) || ((o8Var = this.k9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        yr1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.k9;
        if (o8Var != null) {
            o8Var.e = false;
            L5(true);
        }
    }

    public final void g5(boolean z) {
        if (this.G5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.N6;
                if (i < arrayList.size()) {
                    fc7 fc7Var = (fc7) arrayList.get(i);
                    if (fc7Var != null && fc7Var.i1() == this.G5.i1() && fc7.E0(fc7Var.k) == fc7.E0(this.G5.k)) {
                        this.G5 = fc7Var;
                        ov1 ov1Var = this.E5;
                        if (ov1Var != null) {
                            ov1Var.a(fc7Var);
                        }
                        if (z) {
                            jc7 jc7Var = this.y5;
                            if (jc7Var != null) {
                                fc7 fc7Var2 = this.G5;
                                ac7 ac7Var = this.C5;
                                if (ac7Var == null) {
                                    ac7Var = S6(fc7Var2.g1());
                                }
                                jc7Var.f(fc7Var2, ac7Var, this.m6, this.E5);
                            }
                            C6();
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

    public final void g6() {
        if (this.f2 == null && getParentActivity() != null) {
            e6();
            if (this.c1 != null) {
                bt1 bt1Var = new bt1(this, getParentActivity(), this, this.Ia);
                this.f2 = bt1Var;
                this.c1.addView(bt1Var, o6f.r(-1, 36, 83));
                this.c1.i(12, this.f2);
                this.c1.h(this.f2);
            }
        }
    }

    public final int g7(View view) {
        zf4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.B0.getMeasuredHeight() - view.getBottom()) - this.B0.getPaddingBottom()) + "} chatHeight=" + this.B0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.B0.getPaddingBottom());
        return (this.B0.getMeasuredHeight() - view.getBottom()) - this.B0.getPaddingBottom();
    }

    public final boolean g8() {
        if (this.f != null && this.h == null && this.h4 == 0 && getMessagesController().t2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void g9() {
        if (this.p5) {
            this.p5 = false;
            MediaController y = MediaController.y();
            if (y.I() && !y.J() && y.f1 == this.classGuid) {
                y.B0(false);
            }
        }
    }

    public final void ga() {
        T4(5, this.f1, true);
        T4(1, this.b0, false);
        T4(4, this.h3, true);
        T4(3, this.e1, false);
        T4(2, this.U, false);
        float f = this.Hd.e;
        kzf kzfVar = this.Md;
        float z = j47.z(1.0f, f, 1.0f - ((float[]) kzfVar.b)[5], 1.0f);
        aw1 aw1Var = this.f1;
        if (aw1Var != null) {
            aw1Var.setTotalVisibilityFactor(z);
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            ps1Var.setTranslationY(bm.M(54.0f) * z);
        }
        ss1 ss1Var = this.h3;
        if (ss1Var != null) {
            ss1Var.setTranslationY(bm.M(54.0f) * z);
        }
        ts1 ts1Var = this.e1;
        if (ts1Var != null) {
            ts1Var.setTranslationY(bm.M(54.0f) * z);
        }
        ss1 ss1Var2 = this.U;
        if (ss1Var2 != null) {
            ss1Var2.setTranslationY(bm.M(54.0f) * z);
        }
        zb2 zb2Var = this.V;
        if (zb2Var != null) {
            zb2Var.setInputBubbleAlpha((int) ((1.0f - z) * 255.0f));
            this.V.setInputBubbleTranslationY(bm.M(54.0f) * z);
        }
        Vc();
        ts1 ts1Var2 = this.e1;
        mn0 mn0Var = this.Fd;
        if (ts1Var2 != null) {
            ts1Var2.setTotalVisibilityFactor((1.0f - mn0Var.e) * ((float[]) kzfVar.b)[3]);
        }
        hf2 hf2Var = this.ta;
        if (hf2Var != null) {
            float f2 = mn0Var.e;
            if (hf2Var.T != f2) {
                hf2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        B5();
    }

    public final void gb() {
        this.Cc = null;
        this.Ac = 0;
        this.Bc = -1;
        this.Dc = null;
        this.Ec = null;
        this.z1.d(false);
    }

    public final void gc(fc7 fc7Var, ov1 ov1Var) {
        dc(true, fc7Var, null, null, true, 0, ov1Var, false, 0L, true);
    }

    public final void gd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.E0.M((fc7) arrayList.get(i), false, z);
        }
    }

    @Override
    public final or5 getBackButtonState() {
        return or5.a;
    }

    @Override
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override
    public final ze2 getGroupCall() {
        ze2 ze2Var;
        if (this.h4 == 0 && (ze2Var = this.r8) != null && (ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return ze2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.h4 == 2) {
            ArrayList arrayList = this.N6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.M(80.0f) + U6((fc7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public k0c getResourceProvider() {
        return this.Ia;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        xxa xxaVar;
        xxa xxaVar2;
        View view;
        n54 n54Var;
        n54 n54Var2;
        n54 n54Var3;
        n54 n54Var4;
        n54 n54Var5;
        n54 n54Var6;
        n54 n54Var7;
        n54 n54Var8;
        n54 n54Var9;
        n54 n54Var10;
        n54 n54Var11;
        n54 n54Var12;
        View view2;
        if (this.x7) {
            return null;
        }
        int i = 0;
        if (this.Ea) {
            this.Ea = false;
            return null;
        }
        b20 b20Var = new b20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ye));
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ze));
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ae));
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Be));
        a8();
        arrayList.add(new t1c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.A8));
        arrayList.add(new t1c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.z8));
        sr1 sr1Var = this.q1;
        if (sr1Var != null) {
            xxaVar = sr1Var.getTitleTextView();
        } else {
            xxaVar = null;
        }
        arrayList.add(new t1c(xxaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.u8));
        sr1 sr1Var2 = this.q1;
        if (sr1Var2 != null) {
            xxaVar2 = sr1Var2.getTitleTextView();
        } else {
            xxaVar2 = null;
        }
        int i2 = p0c.v8;
        arrayList.add(new t1c(xxaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        sr1 sr1Var3 = this.q1;
        if (sr1Var3 != null) {
            view = sr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new t1c(i2, view));
        arrayList.add(new t1c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = p0c.x8;
        arrayList.add(new t1c(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.r8));
        eb7 eb7Var = (eb7) getThemedDrawable("drawableMsgIn");
        eb7 eb7Var2 = (eb7) getThemedDrawable("drawableMsgInMedia");
        eb7 eb7Var3 = (eb7) getThemedDrawable("drawableMsgInSelected");
        eb7 eb7Var4 = (eb7) getThemedDrawable("drawableMsgInMediaSelected");
        eb7 eb7Var5 = (eb7) getThemedDrawable("drawableMsgOut");
        eb7 eb7Var6 = (eb7) getThemedDrawable("drawableMsgOutMedia");
        eb7 eb7Var7 = (eb7) getThemedDrawable("drawableMsgOutSelected");
        eb7 eb7Var8 = (eb7) getThemedDrawable("drawableMsgOutMediaSelected");
        if (eb7Var != null) {
            Drawable[] drawableArr = eb7Var.A;
            int i4 = p0c.na;
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, drawableArr, (s1c) null, i4));
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, eb7Var2.A, (s1c) null, i4));
            Drawable[] drawableArr2 = eb7Var5.A;
            int i5 = p0c.nb;
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, drawableArr2, (s1c) null, i5));
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, eb7Var6.A, (s1c) null, i5));
        }
        if (!this.Ia.p(false)) {
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{eb7Var5, eb7Var6}, (s1c) null, p0c.ob));
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{eb7Var5, eb7Var6}, (s1c) null, p0c.pb));
            arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{eb7Var5, eb7Var6}, (s1c) null, p0c.qb));
        }
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{eb7Var7, eb7Var8}, (s1c) null, p0c.Mc));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.bd));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.cd));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pd));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Tb));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qd));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ub));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Vb));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hc));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.jc));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ic));
        arrayList.add(new t1c(this.B0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.af));
        this.Ia.getClass();
        ss1 ss1Var = this.h3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = p0c.De;
        arrayList.add(new t1c(ss1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (s1c) null, i6));
        arrayList.add(new t1c(this.U, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (s1c) null, i6));
        arrayList.add(new t1c(this.b0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (s1c) null, p0c.Gl));
        arrayList.add(new t1c(this.b0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ke));
        arrayList.add(new t1c(this.b0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Le));
        arrayList.add(new t1c(this.b0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (s1c) null, p0c.Vf));
        arrayList.add(new t1c(this.b0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yf));
        ps1 ps1Var = this.b0;
        int i7 = p0c.Xf;
        arrayList.add(new t1c(ps1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        arrayList.add(new t1c(this.b0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        arrayList.add(new t1c(this.b0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (s1c) null, p0c.Zf));
        arrayList.add(new t1c(this.b0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (s1c) null, p0c.Of));
        arrayList.add(new t1c(this.b0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Rf));
        ps1 ps1Var2 = this.b0;
        if (ps1Var2 != null) {
            n54Var = ps1Var2.getEmojiView();
        } else {
            n54Var = null;
        }
        arrayList.add(new t1c(n54Var, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.wf));
        ps1 ps1Var3 = this.b0;
        if (ps1Var3 != null) {
            n54Var2 = ps1Var3.getEmojiView();
        } else {
            n54Var2 = null;
        }
        arrayList.add(new t1c(n54Var2, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.xf));
        ps1 ps1Var4 = this.b0;
        if (ps1Var4 != null) {
            n54Var3 = ps1Var4.getEmojiView();
        } else {
            n54Var3 = null;
        }
        arrayList.add(new t1c(n54Var3, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.yf));
        ps1 ps1Var5 = this.b0;
        if (ps1Var5 != null) {
            n54Var4 = ps1Var5.getEmojiView();
        } else {
            n54Var4 = null;
        }
        arrayList.add(new t1c(n54Var4, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Af));
        ps1 ps1Var6 = this.b0;
        if (ps1Var6 != null) {
            n54Var5 = ps1Var6.getEmojiView();
        } else {
            n54Var5 = null;
        }
        arrayList.add(new t1c(n54Var5, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Bf));
        ps1 ps1Var7 = this.b0;
        if (ps1Var7 != null) {
            n54Var6 = ps1Var7.getEmojiView();
        } else {
            n54Var6 = null;
        }
        arrayList.add(new t1c(n54Var6, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Df));
        ps1 ps1Var8 = this.b0;
        if (ps1Var8 != null) {
            n54Var7 = ps1Var8.getEmojiView();
        } else {
            n54Var7 = null;
        }
        arrayList.add(new t1c(n54Var7, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Ef));
        ps1 ps1Var9 = this.b0;
        if (ps1Var9 != null) {
            n54Var8 = ps1Var9.getEmojiView();
        } else {
            n54Var8 = null;
        }
        arrayList.add(new t1c(n54Var8, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.If));
        ps1 ps1Var10 = this.b0;
        if (ps1Var10 != null) {
            n54Var9 = ps1Var10.getEmojiView();
        } else {
            n54Var9 = null;
        }
        arrayList.add(new t1c(n54Var9, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.zf));
        ps1 ps1Var11 = this.b0;
        if (ps1Var11 != null) {
            n54Var10 = ps1Var11.getEmojiView();
        } else {
            n54Var10 = null;
        }
        arrayList.add(new t1c(n54Var10, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.vf));
        ps1 ps1Var12 = this.b0;
        if (ps1Var12 != null) {
            n54Var11 = ps1Var12.getEmojiView();
        } else {
            n54Var11 = null;
        }
        arrayList.add(new t1c(n54Var11, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Gf));
        ps1 ps1Var13 = this.b0;
        if (ps1Var13 != null) {
            n54Var12 = ps1Var13.getEmojiView();
        } else {
            n54Var12 = null;
        }
        arrayList.add(new t1c(n54Var12, 0, new Class[]{n54.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.Cf));
        ps1 ps1Var14 = this.b0;
        if (ps1Var14 != null) {
            pic trendingStickersAlert = ps1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.P());
            }
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.b0.getStickersArrowDrawable()}, (s1c) null, p0c.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.O3;
            } else {
                view2 = this.P3;
            }
            arrayList.add(new t1c(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.oj));
        }
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Jf));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Kf));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Lf));
        arrayList.add(new t1c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.p7));
        arrayList.add(new t1c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.o7));
        arrayList.add(new t1c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (s1c) null, p0c.u7));
        arrayList.add(new t1c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.s7));
        arrayList.add(new t1c(this.P2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.X5));
        NumberTextView numberTextView = this.V2;
        int i9 = p0c.Qe;
        arrayList.add(new t1c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i9));
        ImageView imageView = this.i3;
        int i10 = p0c.t8;
        arrayList.add(new t1c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i10));
        arrayList.add(new t1c(this.j3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i10));
        arrayList.add(new t1c(this.o1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Tc));
        arrayList.add(new t1c(this.B0, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (s1c) null, p0c.rf));
        es1 es1Var = this.T;
        int i11 = p0c.Wc;
        arrayList.add(new t1c(es1Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i11));
        arrayList.add(new t1c(this.r2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i11));
        arrayList.add(new t1c(this.o1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i11));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.E6));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gc));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.fg));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.gg));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ch));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Dh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Eh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Fh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Gh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ih));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Jh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Kh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Lh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Oh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Rh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Sh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Th));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ph));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qh));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.U6));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Dc));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.lk));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.nk));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.mk));
        int i12 = p0c.ok;
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i12));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i12));
        p02 p02Var = this.Ja;
        if (p02Var != null) {
            arrayList.add(new t1c(p02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i9));
            arrayList.add(new t1c(p02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t1c) obj).n = this.Ia;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ia.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Ia.c(str);
        if (c != null) {
            return c;
        }
        return p0c.V0(str);
    }

    public final void h5() {
        ts1 ts1Var;
        ss1 ss1Var;
        ss1 ss1Var2;
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.o4) {
            MediaController.y().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !bf2.v(chat)) {
            MediaController.y().O = false;
        } else if (!a.x && (((ts1Var = this.e1) == null || ts1Var.getVisibility() != 0) && (((ss1Var = this.U) == null || ss1Var.getVisibility() != 0) && ((ss1Var2 = this.h3) == null || ss1Var2.getVisibility() != 0)))) {
            MediaController.y().O = true;
        } else {
            MediaController.y().O = false;
        }
    }

    public final void h6() {
        if (this.O3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ia);
            this.O3 = undoView;
            undoView.setAdditionalTranslationY(bm.M(51.0f));
            this.n1.addView(this.O3, o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final qv1 h7() {
        qv1 qv1Var = this.yd;
        if (qv1Var == null) {
            qv1 qv1Var2 = new qv1(this);
            this.yd = qv1Var2;
            return qv1Var2;
        }
        return qv1Var;
    }

    public final boolean h8() {
        if (getUserConfig().e() == a() && !getMessagesController().H1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void h9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            uz6.e0(this.currentAccount).I0(false, true, null);
            ka(user.id, this.F8, false);
        }
    }

    public final void ha(boolean z, boolean z2) {
        if (this.T3) {
            bm.h3(new yz(this, (byte) 18), 200L);
            if (z2) {
                this.T3 = false;
            }
        }
        if (z && !this.tb) {
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    public final void hb(defpackage.yd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.hb(yd2):void");
    }

    public final void hc(te7 te7Var) {
        cc(true, null, null, null, null, true, 0, null, false, 0L, te7Var, true);
    }

    public final void hd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.hd():void");
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        fc7 fc7Var = this.n4;
        if (fc7Var != null && fc7Var.Q1() == 0 && bf2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final boolean i5(boolean z, boolean z2) {
        ps1 ps1Var = this.b0;
        if (ps1Var == null || !ps1Var.W0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
            boolean z3 = this.b0.d1;
            de deVar = alertDialog$Builder.a;
            if (z3) {
                deVar.S = wi6.M0(2131751351, null);
                deVar.U = wi6.M0(2131751352, null);
            } else {
                deVar.S = wi6.M0(2131751348, null);
                deVar.U = wi6.M0(2131751349, null);
            }
            alertDialog$Builder.j(wi6.M0(2131751350, null), new z51((byte) 2, this, z2));
            alertDialog$Builder.g(wi6.M0(2131751727, null), null);
            showDialog(deVar);
            return true;
        }
        return true;
    }

    public final ArrayList i6(fc7 fc7Var, boolean z) {
        ArrayList t = ho4.t(fc7Var);
        int i1 = fc7Var.i1();
        fc7Var.D0();
        if (i1 != 0) {
            ArrayList arrayList = this.N6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                fc7 fc7Var2 = (fc7) arrayList.get(size);
                if ((fc7.E0(fc7Var2.k) != this.e7 || fc7.E0(fc7Var.k) == this.e7) && (((this.h == null && fc7Var2.i1() > i1) || (this.h != null && fc7Var2.i1() < i1)) && ((fc7.b5(fc7Var2.k) || fc7Var2.q4()) && !fc7Var2.c5() && !fc7Var2.p4() && (!z || (fc7Var2.k.media_unread && !fc7Var2.X3()))))) {
                    t.add(fc7Var2);
                }
            }
        }
        return t;
    }

    public final long i7() {
        fc7 fc7Var;
        TLRPC.Message message;
        fc7 fc7Var2;
        TLRPC.Message message2;
        if (!bf2.p0(this.e) || !bf2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.t4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (fc7Var2 = this.I5) != null && (message2 = fc7Var2.k) != null) {
            return qi3.n(message2.saved_peer_id);
        }
        if (i == 0 && (fc7Var = this.G5) != null && (message = fc7Var.k) != null) {
            return qi3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean i8() {
        if (this.n4 != null) {
            return true;
        }
        return false;
    }

    public final void i9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(this.currentAccount).q1(user.id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new tp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ia() {
        this.S4 = true;
        ou1 ou1Var = this.y9;
        bm.r(ou1Var.f0);
        ou1Var.z = false;
        ko1 ko1Var = new ko1(this, (byte) 3);
        int i = this.Y7;
        if (i != 0) {
            sb(i, 0, false, this.X7 ? 1 : 0, true, 0, null, null, ko1Var);
            return;
        }
        int i2 = this.W7;
        if (i2 > 0) {
            sb(i2, 0, true, this.X7 ? 1 : 0, true, 0, null, null, ko1Var);
            return;
        }
        rb(!this.cc, ko1Var);
        this.cc = false;
        if (!this.W4.isEmpty()) {
            this.d5 = true;
            this.c5 = ((Integer) this.W4.get(0)).intValue();
        }
    }

    public final void ib() {
        cp7 j;
        xv1 xv1Var = this.Ia;
        if (xv1Var != null) {
            Drawable l = xv1Var.l();
            if (this.fragmentView != null) {
                l = this.n1.getBackgroundImage();
            }
            if (l instanceof aa2) {
                l = ((aa2) l).c(true);
            }
            if (l instanceof cp7) {
                ((cp7) l).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof eb7) && (j = ((eb7) themedDrawable).j()) != null) {
                j.y(false);
            }
        }
    }

    public final void ic(boolean z, TLRPC.WebPage webPage, boolean z2) {
        dc(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void id() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.z1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.H9 && !y7() && !this.b0.X0() && !this.tb && (!this.I3 || getMediaDataController().Z0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.i6 != 0 && SystemClock.elapsedRealtime() >= this.i6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.A1 = false;
        } else {
            this.W7 = 0;
            this.C6 = 0;
            z2 = true;
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        v02 v02Var = this.z1;
        if (z && !z3) {
            z4 = true;
        }
        v02Var.e(1, z4, z2);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (a8()) {
            k0c resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(p0c.q8);
            } else {
                v0 = p0c.v0(null, p0c.q8, true);
            }
            if (fp2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = p0c.I.o();
        } else {
            z = this.Hc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ldc ldcVar;
        kt1 kt1Var;
        jc9 jc9Var;
        if ((this.h4 == 5 && (this.N6.isEmpty() || this.t4 == 0)) || (((ldcVar = this.o0) != null && (ldcVar.y > 0.0f || ldcVar.c0)) || this.C9 || this.Jd.f || !this.O9 || (((kt1Var = this.jb) != null && kt1Var.s) || ((jc9Var = this.Ba) != null && jc9Var.a())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        if (!this.Wc) {
            this.Wc = true;
            if (!this.Xc && this.h4 == 0 && !getMessagesController().H1().b && getMessagesController().H1().c() > 2) {
                if (this.L1 != null && pk7.e1().getInt("savedhint", 0) < 1) {
                    this.L1.x();
                    this.Xc = true;
                    pk7.e1().edit().putInt("savedhint", pk7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", pk7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.M1 != null && pk7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.M1.x();
                    this.Xc = true;
                    pk7.e1().edit().putInt("savedsearchhint", pk7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    k5();
                }
            }
        }
    }

    public final void j6(final int i, final int i2, final boolean z) {
        this.E0.N.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.N6;
            if (i3 >= arrayList.size()) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList.get(i3);
            int i4 = fc7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.E0.N.add(fc7Var);
            }
            i3++;
        }
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            yr1Var.setEmptyView(null);
        }
        if (this.E0.N.isEmpty()) {
            uc(true);
        }
        iu1 iu1Var = this.E0;
        iu1Var.M = true;
        iu1Var.J(true);
        h6();
        UndoView undoView = this.O3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.m6, 81, new Runnable() {
            @Override
            public final void run() {
                long j;
                zv1 zv1Var = zv1.this;
                pk7 messagesController = zv1Var.getMessagesController();
                long j2 = zv1Var.m6;
                if (bf2.T(zv1Var.e)) {
                    j = zv1Var.m6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, i, i2, z, new ko1(zv1Var, (byte) 25));
            }
        }, new ko1(this, (byte) 21));
    }

    public final float j7(float f) {
        return (this.B0.getY() + f) - this.n1.getBackgroundTranslationY();
    }

    public final boolean j8() {
        if (b8()) {
            return getMessagesController().H1().e();
        }
        kec kecVar = this.h2;
        if (kecVar == null || !kecVar.a.f) {
            return false;
        }
        if (!bf2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!moc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void j9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            uz6.e0(this.currentAccount).I0(false, true, null);
            ka(user.id, this.F8, false);
        }
    }

    public final void jb() {
        boolean z;
        fc7 fc7Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        ts1 ts1Var;
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.n5 && ps1Var != null && (ts1Var = this.e1) != null && ts1Var.getVisibility() != 0) {
            fc7Var = this.G5;
            charSequence = bm.q1(this.b0.getDraftMessage());
            z = this.b0.N3;
        } else {
            z = true;
            fc7Var = null;
            charSequence = null;
        }
        if (this.F5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        uz6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && bm.Z0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Z = mediaDataController.Z(charSequenceArr, z2, false);
        long M5 = M5(fc7Var);
        TLRPC.DraftMessage U = getMediaDataController().U(this.m6, M5);
        if (U != null) {
            richMessage = U.rich_message;
        } else {
            richMessage = null;
        }
        uz6 mediaDataController2 = getMediaDataController();
        long j2 = this.m6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (fc7Var != null && !fc7Var.p && fc7Var.j1 == null && !this.F5) {
            message = fc7Var.k;
        } else {
            message = null;
        }
        ov1 ov1Var = this.E5;
        te7 te7Var = this.z5;
        if (te7Var != null) {
            suggestedPost = te7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ps1 ps1Var2 = this.b0;
        if (ps1Var2 != null) {
            j = ps1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.V1(j2, M5, charSequence2, Z, message, ov1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void jc(boolean z) {
        if (this.n3 != null && !Z7() && !this.Z9) {
            if (this.n3.getTag() == null) {
                AnimatorSet animatorSet = this.w3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.n3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.w3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.w3.playTogether(ObjectAnimator.ofFloat(this.n3, View.ALPHA, 1.0f));
                this.w3.addListener(new gq1(this, (byte) 5));
                this.w3.start();
            }
            if (!z) {
                N7();
                this.q3 = (short) 1000;
            }
        }
    }

    public final void jd() {
        v02 v02Var = this.z1;
        zy zyVar = this.w;
        if (v02Var != null) {
            this.z1.setTranslationY((((-zyVar.d()) - this.V.getInputBubbleHeight()) - r7(gec.c)) - bm.M(13.0f));
        }
        if (this.t1 != null) {
            this.t1.setTranslationY((-zyVar.d()) - bm.M(16.0f));
        }
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        sb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void k5() {
        yd2 yd2Var;
        in5 in5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        in5 in5Var2 = this.N1;
        if (in5Var2 != null && !in5Var2.W && !this.Zc && this.Wc && !this.Jd.f && System.currentTimeMillis() - this.Yc > 1800 && pk7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.B0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.B0.getChildAt(childCount);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        wf9 wf9Var = yd2Var.O;
                        fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !wf9Var.s.isEmpty()) {
                            yd2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + wf9Var.c;
                            if (f >= bm.M(240.0f) && f <= (bm.q.y - bm.M(25.0f)) - bm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    yd2Var = null;
                    break;
                }
            }
            if (yd2Var != null) {
                wf9 wf9Var2 = yd2Var.O;
                this.Zc = true;
                yd2Var.getLocationInWindow(iArr);
                this.N1.setTranslationY(((iArr[1] - in5Var.getTop()) - bm.M(120.0f)) + wf9Var2.c);
                this.N1.p(0.0f, (((tf9) wf9Var2.s.get(0)).z / 2.0f) + (-bm.M(16.0f)) + iArr[0] + wf9Var2.b);
                this.N1.x();
                pk7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            bm.r(new yz(this, (byte) 17));
            bm.h3(new yz(this, (byte) 17), 2000L);
        }
    }

    public final void k6(yd2 yd2Var, fc7 fc7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        yd2 yd2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        fc7 fc7Var2 = fc7Var;
        final tw0 tw0Var = new tw0(this, fc7Var2, characterStyle, (byte) 23);
        g16 L = g16.L(this, yd2Var);
        g5a g5aVar = new g5a(getParentActivity(), this.Ia);
        L.p = new in1(g5aVar, (byte) 0);
        if (!str.startsWith("video?") && !s11.g(Uri.parse(str), false, null)) {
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
            i = 2131232279;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            yd2Var2 = yd2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231937;
            } else {
                i3 = 2131232279;
            }
            if (z2 && !z3) {
                i4 = 2131747384;
            } else {
                i4 = 2131747410;
            }
            String M0 = wi6.M0(i4, null);
            z4 = z;
            i = 2131232279;
            str2 = "mailto:";
            qh7 qh7Var = new qh7(this, str, characterStyle, fc7Var2, yd2Var, z2, z3, tw0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            fc7Var2 = fc7Var2;
            z6 = z2;
            yd2Var2 = yd2Var;
            L.b(i3, M0, qh7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, wi6.M0(2131747386, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tw0 tw0Var2 = tw0Var;
                    zv1 zv1Var = this;
                    switch (b) {
                        case 0:
                            zv1Var.R8(tw0Var2, str3);
                            return;
                        default:
                            zv1Var.S8(tw0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !U2) {
            L.b(2131231937, wi6.M0(2131747384, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tw0 tw0Var2 = tw0Var;
                    zv1 zv1Var = this;
                    switch (b) {
                        case 0:
                            zv1Var.R8(tw0Var2, str3);
                            return;
                        default:
                            zv1Var.S8(tw0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia q1 = fc7.q1(fc7Var2);
        if ((q1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = q1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231846, wi6.M0(2131747383, null), new kn1(this, fc7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751719;
        } else if (startsWith) {
            i2 = 2131751717;
        } else {
            i2 = 2131751718;
        }
        L.b(2131232117, wi6.M0(i2, null), new fh(this, str, fc7Var2, startsWith, (byte) 5), false);
        if (U2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232534, wi6.M0(2131742315, null), new mm1(this, str, (byte) 2), false);
        }
        g5aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            g5aVar.f(yd2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof elc) {
            String d = s11.d(((elc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            g5aVar.f(yd2Var2, characterStyle2, spannableString2, false);
        } else {
            g5aVar.f(yd2Var2, characterStyle2, null, false);
        }
        showDialog(g5aVar);
    }

    public final void k8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.N6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            fc7 fc7Var = (fc7) o40.h(1, arrayList);
            if ((((fc7) arrayList.get(0)).k.date >= i && fc7Var.k.date <= i) || (fc7Var.k.date >= i && this.V6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fc7 fc7Var2 = (fc7) arrayList.get(size);
                    if (fc7Var2.k.date >= i && fc7Var2.i1() != 0) {
                        int i1 = fc7Var2.i1();
                        if (fc7.E0(fc7Var2.k) != this.e7) {
                            i4 = 0;
                        }
                        k(i1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!qi3.B(this.m6)) {
                int M0 = this.D0.M0();
                int K0 = this.D0.K0();
                while (true) {
                    if (K0 <= M0) {
                        iu1 iu1Var = this.E0;
                        int i5 = iu1Var.K;
                        if (K0 >= i5 && K0 < iu1Var.L && (message = ((fc7) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (z()) {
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
                this.s9.e(i2);
                de deVar = this.tc;
                if (deVar != null) {
                    deVar.dismiss();
                }
                kd(false);
                de deVar2 = new de(3, this.Ia, getParentActivity());
                this.tc = deVar2;
                deVar2.setOnCancelListener(this.Qa);
                this.tc.r(1000L);
                int i6 = this.o6;
                this.u9 = i6;
                this.w9 = false;
                this.A6.add(Integer.valueOf(i6));
                this.v9 = 0;
                this.x9 = false;
                pk7 messagesController = getMessagesController();
                long j = this.m6;
                long j2 = this.e7;
                int i7 = this.classGuid;
                int i8 = this.h4;
                long j3 = this.t4;
                int i9 = this.D4;
                int i10 = this.o6;
                this.o6 = i10 + 1;
                messagesController.i3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.y4);
                this.n3.setAlpha(0.0f);
                this.n3.setTag(null);
                this.y3 = 0.0f;
                Yc();
                this.o3.setTag(null);
            }
        }
    }

    public final void k9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(this.currentAccount).q1(user.id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new tp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ka(long j, String str, boolean z) {
        la();
        l51 l51Var = this.Z1;
        if (l51Var != null) {
            l51Var.a1(j, str, z, false);
        }
    }

    public final void kb() {
        yd2 yd2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.B0.getChildCount()) {
                break;
            }
            View childAt = this.B0.getChildAt(i);
            if ((childAt instanceof jh2) && childAt.getBottom() > 0 && childAt.getTop() < this.B0.getHeight()) {
                yd2Var = childAt;
                break;
            }
            if (childAt instanceof yd2) {
                yd2 yd2Var2 = (yd2) childAt;
                int min = Math.min(yd2Var2.getBottom(), this.B0.getHeight()) - Math.max(0, yd2Var2.getTop());
                if (min > i2) {
                    yd2Var = yd2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (yd2Var != null) {
            bs1 bs1Var = this.D0;
            this.B0.getClass();
            bs1Var.h1(RecyclerView.U(yd2Var), yd2Var.getTop() - ((int) this.T9), false);
        }
    }

    public final void kc(boolean z) {
        if (this.o3 != null && !Z7()) {
            if (this.o3.getTag() == null) {
                ValueAnimator valueAnimator = this.x3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.o3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y3, 1.0f);
                this.x3 = ofFloat;
                ofFloat.setDuration(150L);
                this.x3.addUpdateListener(new vm1(this, (byte) 3));
                this.x3.addListener(new gq1(this, (byte) 7));
                this.x3.start();
            }
            if (!z) {
                N7();
                this.q3 = (short) 1000;
            }
        }
    }

    public final void kd(boolean z) {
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
        if ((!i8() || this.y4) && this.b3 != null) {
            if (!this.h6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.W4.size() > 1 && !this.Y2) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.b3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.a3.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.Z2.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.Fc && !this.Y2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Fc && !this.Y2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Fc && !this.Y2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.c3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.c3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.b3.setVisibility(0);
                    } else if (z5) {
                        this.Z2.setVisibility(0);
                    }
                    if (z7) {
                        this.a3.setVisibility(0);
                        this.a3.setAlpha(0.0f);
                        this.a3.setScaleX(0.4f);
                        this.a3.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.c3 = animatorSet2;
                    ImageView imageView = this.b3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.b3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.b3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.Z2;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.Z2;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.Z2;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.a3;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.a3;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.a3;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.c3.setInterpolator(a73.h);
                    this.c3.setDuration(360L);
                    this.c3.addListener(new iq1(this, z5, z6, z7));
                    this.c3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.Z2;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.Z2;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.Z2;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.Z2;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.b3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.b3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.b3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.b3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.a3;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.a3;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.a3;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.a3;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.Z2;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.b3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.a3;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.P2 != null) {
                if (i8() && !this.y4) {
                    boolean z9 = z8;
                    this.P2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.P2.c((this.W4.size() - 1) - Collections.binarySearch(this.W4, Integer.valueOf(this.a5), Comparator$CC.reverseOrder()), this.W4.size(), z2);
            }
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        E6(str, null);
        if (q5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                nia b = nia.b(str, this.m6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = W6();
                z3 = z2;
                b.L = z3;
                b.S = j2;
                b.T = i7();
                b.V = this.z5;
                pia.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.m6, false, false, true, 0, 0, null, -1, j2, i7(), this.z5);
            k5 accountInstance = getAccountInstance();
            pia.U(i, this.m6, j, j2, i7(), accountInstance, this.E5, null, this.G5, this.n4, this.I5, this.z5, null, W6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            D4();
        }
    }

    public final void l5(boolean z) {
        int i;
        if (this.D0 != null && !this.J5 && !this.E0.M && !this.y7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.B0.getChildCount(); i5++) {
                int U = RecyclerView.U(this.B0.getChildAt(i5));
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
            iu1 iu1Var = this.E0;
            if (iu1Var.O) {
                int i6 = iu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().S0();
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
            if (this.h4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.Z6 && !this.V6[0]) {
                    this.Z6 = true;
                    this.A6.add(Integer.valueOf(this.o6));
                    am5 a = am5.a(this.currentAccount);
                    String str = this.K3;
                    int i8 = this.classGuid;
                    int i9 = this.e4;
                    int i10 = this.o6;
                    this.o6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            bm.g3(new Runnable() {
                @Override
                public final void run() {
                    zv1.this.o8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void l6(CharacterStyle characterStyle, boolean z, fc7 fc7Var, yd2 yd2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        fc7 fc7Var2;
        fc7 fc7Var3;
        fc7 fc7Var4;
        TLRPC.WebPage webPage2;
        fc7 fc7Var5;
        yd2 yd2Var2;
        fc7 messageObject;
        ArrayList arrayList;
        ac7 ac7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!X7() && (fc7Var == null || (message = fc7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            yd2 yd2Var3 = null;
            if (characterStyle instanceof blc) {
                if (objArr == null || a() == 489000) {
                    ((blc) characterStyle).a();
                    h6();
                    UndoView undoView = this.O3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && yd2Var != null) {
                    yd2Var.t3(-1);
                }
            } else if (characterStyle instanceof flc) {
                TLRPC.User Z1 = getMessagesController().Z1(Utilities.A(((flc) characterStyle).getURL()));
                if (Z1 != null) {
                    pk7.u1(this.currentAccount).L3(Z1, null, this, 0);
                }
                if (z && yd2Var != null) {
                    yd2Var.t3(-1);
                }
                X9(fc7Var, false, false);
            } else if (characterStyle instanceof ls4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((ls4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = yd2Var.getMessageObject()) == null) {
                    yd2Var2 = yd2Var;
                } else {
                    if (messageObject.g1() != 0 && (ac7Var = (ac7) this.Q6.f(messageObject.g1())) != null) {
                        arrayList = ac7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ho4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = wi6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    g16 L = g16.L(this, yd2Var);
                    g5a g5aVar = new g5a(getParentActivity(), this.Ia);
                    L.p = new in1(g5aVar, (byte) 0);
                    L.b(2131232117, wi6.M0(2131745924, null), new qn1(this, g5aVar, A, (byte) 0), false);
                    yd2Var2 = yd2Var;
                    L.b(2131232091, wi6.M0(2131745925, null), new li7(this, L, messageObject, yd2Var, A, tL_messageEntityFormattedDate, g5aVar, (byte) 5), false);
                    L.b(2131232276, wi6.M0(2131745923, null), new rn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, g5aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    g5aVar.e(L);
                    g5aVar.f(yd2Var2, characterStyle, spannableString, false);
                    showDialog(g5aVar);
                }
                if (yd2Var2 != null) {
                    yd2Var2.t3(-1);
                }
            } else if (characterStyle instanceof clc) {
                String url = ((clc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    m6(yd2Var, characterStyle, url.substring(4));
                    if (z && yd2Var != null) {
                        yd2Var.t3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.H6;
                if (fc7Var != null) {
                    if (url.startsWith("/")) {
                        if (zkc.h) {
                            ps1 ps1Var = this.b0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ps1Var.L1(fc7Var, url, z, z4);
                            if (!z && this.b0.getFieldText() == null) {
                                B7(false);
                            }
                        }
                        if (z && yd2Var != null) {
                            yd2Var.t3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (fc7Var.o5()) {
                            webPage2 = fc7Var.k.media.webpage;
                            fc7Var4 = fc7Var;
                        } else {
                            fc7 fc7Var6 = fc7Var.C;
                            if (fc7Var6 != null && fc7Var6.o5()) {
                                fc7Var4 = fc7Var.C;
                                webPage2 = fc7Var4.k.media.webpage;
                            } else {
                                fc7Var4 = fc7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            ly3.E0(this, fc7Var4, this.kb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, V7());
                            return;
                        }
                        if (!fc7.V4(fc7Var4.k) && (fc7Var5 = fc7Var4.C) != null) {
                            if (fc7.E0(fc7Var5.k) == this.m6) {
                                c = 0;
                            }
                            fc7 fc7Var7 = (fc7) sparseArrayArr[c].get(fc7Var4.C.i1());
                            if (fc7Var7 == null) {
                                fc7Var4 = fc7Var4.C;
                            } else {
                                fc7Var4 = fc7Var7;
                            }
                        } else {
                            yd2Var3 = yd2Var;
                        }
                        fc7Var4.c0 = intValue / ((float) fc7Var4.P0());
                        va(yd2Var3, fc7Var4);
                        return;
                    }
                }
                if (fc7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!fc7Var.S3() && (fc7Var3 = fc7Var.C) != null) {
                        if (fc7.E0(fc7Var3.k) == this.m6) {
                            c2 = 0;
                        }
                        fc7Var2 = (fc7) sparseArrayArr[c2].get(fc7Var.C.i1());
                    } else {
                        fc7Var2 = fc7Var;
                    }
                    if (fc7Var2 != null) {
                        float f = intValue2;
                        float P0 = f / ((float) fc7Var2.P0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(fc7Var2)) {
                            fc7Var2.b0 = P0;
                            mediaController.f0(fc7Var2, P0);
                            if (mediaController.G()) {
                                mediaController.Q(fc7Var2);
                            }
                        } else {
                            fc7Var2.c0 = f / ((float) fc7Var2.P0());
                            mediaController.Q(fc7Var2);
                        }
                        if (z && yd2Var != null) {
                            yd2Var.t3(-1);
                        }
                        if (!fc7.b5(fc7Var2.k)) {
                            showDialog(new p30(getParentActivity(), this.Ia));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c F = c.F(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    kha khaVar = new kha(this, yd2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        er1 Y9 = Y9(yd2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (Y9 != null) {
                            Y9.b = new sn1(zArr, (byte) 0);
                            Y9.d();
                        }
                        F.p0(new tn1(this, zArr, Y9, userArr, khaVar, (byte) 0), substring);
                    } else {
                        khaVar.run();
                    }
                    if (yd2Var != null) {
                        yd2Var.t3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    er1 Y92 = Y9(yd2Var, characterStyle);
                    TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
                    tLMethod_payments_getBankCardData.number = substring2;
                    Y92.b = new zm1(this, getConnectionsManager().sendRequest(tLMethod_payments_getBankCardData, new po0(this, Y92, yd2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().u3, 1, true), (byte) 4);
                    Y92.d();
                    yd2Var.t3(-1);
                } else {
                    na(characterStyle, url, z, yd2Var, fc7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    m6(yd2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    k6(yd2Var, fc7Var, characterStyle, url2);
                    if (yd2Var != null) {
                        yd2Var.t3(-1);
                    }
                } else {
                    X9(fc7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        s11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof elc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || bm.H3(url2)) {
                        if (fc7Var != null) {
                            i2 = fc7Var.i1();
                        } else {
                            i2 = 0;
                        }
                        if (sa(url2, yd2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (fc7Var != null) {
                            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = fc7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || s11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    be4.h.V(url2);
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var) == null) {
                                        createArticleViewer(false).L(fc7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (fc7Var != null) {
                            i = fc7Var.i1();
                        } else {
                            i = 0;
                        }
                        if (!sa(url2, yd2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (s11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Na(2, url2, characterStyle, yd2Var, z2);
                }
            }
        }
    }

    public final float l7() {
        kec kecVar = this.h2;
        if (kecVar != null) {
            return kecVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void l8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final di7 di7Var = new di7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(di7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new yl1(di7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void l9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            pk7.u1(this.currentAccount).m4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!uz6.w(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    m0c.x(null, 2131753091, j41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    m0c.x(null, 2131753094, j41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    m0c.x(null, 2131753090, j41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !bf2.V(chat)) {
                        m0c.x(null, 2131753092, j41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && bf2.V(chat2)) {
                        m0c.x(null, 2131753093, j41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ka(user.id, this.F8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                vy vyVar = new vy(getParentActivity());
                vyVar.setColor(p0c.v0(null, p0c.ca, false));
                r1c.h(p0c.F5, null, vyVar);
                vyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.W = vyVar;
                deVar.U = bm.W2(wi6.a0("BotRequestAttachPermission", null, 2131752971, moc.r(user)));
                alertDialog$Builder.j(wi6.M0(2131753140, null), new mu(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    dj2 dj2Var = new dj2(5, getResourceProvider(), getParentActivity());
                    dj2Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                    dj2Var.setBackground(p0c.L0(false));
                    dj2Var.setMultiline(true);
                    dj2Var.e(bm.W2(wi6.a0(null, null, 2131747373, moc.r(user))), "", true, false, false);
                    if (wi6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (wi6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var.setPadding(M, 0, M2, 0);
                    dj2Var.setOnClickListener(new cd1(dj2Var, atomicBoolean, (byte) 7));
                    deVar.H = (byte) 6;
                    alertDialog$Builder.n(dj2Var);
                }
                alertDialog$Builder.o();
            } else {
                qbd.a(getParentActivity(), new rd(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void la() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ps1 ps1Var = this.b0;
            if (ps1Var == null || TextUtils.isEmpty(ps1Var.getSlowModeTimer())) {
                ps1 ps1Var2 = this.b0;
                if (ps1Var2 != null && ps1Var2.L7.f) {
                    z = true;
                } else {
                    z = false;
                }
                R5();
                l51 l51Var = this.Z1;
                if (!z && this.h4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                l51Var.V2 = z2;
                l51Var.p1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.z5 == null) && !z && this.h4 != 9) {
                    if (chat != null && !bf2.N(chat) && this.e.slowmode_enabled) {
                        this.Z1.X0(10, true);
                    } else {
                        this.Z1.X0(-1, true);
                    }
                } else {
                    this.Z1.X0(1, true);
                }
                l51 l51Var2 = this.Z1;
                l51Var2.b2 = true;
                l51Var2.B2.setVisibility(0);
                l51Var2.Z1 = (byte) 0;
                l51Var2.G0 = false;
                l51Var2.H0 = false;
                l51Var2.o1 = true;
                l51Var2.K0 = null;
                t7 t7Var = l51Var2.w2;
                if (t7Var != null) {
                    l51Var2.v2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.Z1.v0();
                this.Z1.i0().setText(this.b0.getFieldText());
                l51 l51Var3 = this.Z1;
                l51Var3.z0 = this.Ia;
                showDialog(l51Var3);
            }
        }
    }

    public final void lb(defpackage.fc7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.lb(fc7):void");
    }

    public final boolean lc() {
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.getVisibility() == 0) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.u2 == null) {
                    if (!this.u5) {
                        ps1 ps1Var2 = this.b0;
                        if (ps1Var2 != null) {
                            ps1Var2.a0();
                            uz6.e0(ps1Var2.R).Z0(true, true, false, 0);
                            mz1 mz1Var = ps1Var2.V0;
                            mz1Var.K(false, false);
                            mz1Var.P(false, false);
                            mz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        nu1 nu1Var = this.n1;
                        int indexOfChild = nu1Var.indexOfChild(this.V);
                        if (indexOfChild != -1) {
                            ps1 ps1Var3 = this.b0;
                            ps1Var3.a0();
                            uz6.e0(ps1Var3.R).Z0(true, true, false, 0);
                            mz1 mz1Var2 = ps1Var3.V0;
                            mz1Var2.K(false, false);
                            mz1Var2.P(false, false);
                            mz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.M2 = view;
                            view.setBackgroundResource(2131232704);
                            int i = indexOfChild + 1;
                            nu1Var.addView(this.M2, i, o6f.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            in5 w4 = w4(310.0f, 3, i, false);
                            this.u2 = w4;
                            w4.d = 2300L;
                            w4.u(wi6.M0(2131743745, null));
                            this.M2.setAlpha(0.0f);
                            this.M2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.b0.getEmojiButton();
                            if (emojiButton != null) {
                                this.u2.z(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void ld(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.ld(int, boolean):void");
    }

    public final void m5(fc7 fc7Var) {
        if (fc7Var.D == 4 && !this.K8) {
            boolean z = hqa.a;
            if (!pk7.e1().contains("mapPreviewType")) {
                this.K8 = true;
                dk.p0(getParentActivity(), this.currentAccount, new an1(this, (byte) 11), true, this.Ia);
            }
        }
    }

    public final void m6(yd2 yd2Var, CharacterStyle characterStyle, String str) {
        er1 Y9 = Y9(yd2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(mh8.i(str, false));
        mv0 mv0Var = new mv0(this, yd2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(tL_contact.user_id));
            if (Z1 != null) {
                mv0Var.a(Z1);
                return;
            } else {
                getMessagesStorage().a.b(new tw0(this, tL_contact, mv0Var, (byte) 24));
                return;
            }
        }
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = mh8.i(str, false);
        Y9.b = new zm1(this, getConnectionsManager().sendRequest(tLMethod_contacts_resolvePhone, new mo0(this, Y9, mv0Var, (byte) 15)), (byte) 2);
        Y9.d();
    }

    public final int m7() {
        return (int) (l7() * bm.M(71.0f));
    }

    public final boolean m8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.m8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void m9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLMethod_messages_getAttachMenuBot tLMethod_messages_getAttachMenuBot = new TLMethod_messages_getAttachMenuBot();
                    tLMethod_messages_getAttachMenuBot.bot = pk7.u1(this.currentAccount).q1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getAttachMenuBot, new km(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ma() {
        fz2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        R5();
        this.Z1.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.Z1.X0(1, false);
        l51 l51Var = this.Z1;
        l51Var.Y2 = true;
        l51Var.a0(null);
        this.Z1.v0();
        l51 l51Var2 = this.Z1;
        l51Var2.z0 = this.Ia;
        if (this.visibleDialog != null) {
            l51Var2.show();
        } else {
            showDialog(l51Var2);
        }
    }

    public final void mb(long j) {
        bs1 bs1Var;
        fc7 messageObject;
        int g7;
        int abs;
        int i = -1;
        if (this.B0 != null && (bs1Var = this.D0) != null && bs1Var.y < 0) {
            int i2 = 0;
            if (this.X6[0] && bs1Var.K0() == 0) {
                this.G7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.B0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.B0.getChildAt(childCount);
                this.B0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof yd2) && (messageObject = ((yd2) childAt).getMessageObject()) != null && messageObject.c2() == j && (abs = Math.abs((g7 = g7(childAt)))) < i3) {
                    i = messageObject.i1();
                    i2 = g7;
                    i3 = abs;
                }
            }
            this.G7 = i;
            this.H7 = i2;
            return;
        }
        this.G7 = -1;
    }

    public final void mc() {
        TLRPC.ChatFull chatFull = this.u8;
        if (chatFull != null && !this.J5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                bm.h3(new yz(this, (byte) 6), 1000L);
            }
        }
    }

    public final void md() {
        fc7 fc7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.y4 && !this.Y4.isEmpty() && this.W4.size() == 1 && ((Integer) this.W4.get(0)).intValue() == c() + 1) {
            fc7Var = (fc7) this.Y4.get(this.W4.get(0));
        } else {
            fc7Var = null;
        }
        this.o4 = fc7Var;
        if (this.y4 && fc7Var != null && (message = fc7Var.k) != null && (tL_forumTopic = this.s4) != null && !fc7.H5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.o4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (bf2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!bf2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.o4 = null;
        }
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        E6(((oia) arrayList.get(0)).d, ((oia) arrayList.get(0)).i);
        pia.W(getAccountInstance(), arrayList, this.m6, this.G5, this.n4, null, this.E5, true, false, this.I5, null, z, i, 0, ((oia) arrayList.get(0)).t, null, W6(), 0L, false, j, i7(), this.z5, null, false);
        D4();
        if (i != 0) {
            int i2 = this.i4;
            if (i2 == -1) {
                this.i4 = 0;
                i2 = 0;
            }
            this.i4 = arrayList.size() + i2;
            rd(true);
        }
    }

    public final void n5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.n5(boolean):void");
    }

    public final void n6(defpackage.rg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.n6(rg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final t7 n7() {
        t7 t7Var = this.n0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.n0.getWidth() != 0 && this.actionBar != null && (this.n0.getParent() instanceof View)) {
            return this.n0;
        }
        return null;
    }

    public final void n8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLMethod tLMethod) {
        int i;
        boolean z5;
        this.yb = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.zb = false;
            }
            if (tL_error != null) {
                dk.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().m4(updates.users, false);
                getMessagesController().f4(updates.chats, false);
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
            getNotificationCenter().k(xw7.Q, Long.valueOf(j));
            getMessagesController().k5(null);
            getNotificationCenter().k(xw7.r, new Object[0]);
            xw7 notificationCenter = getNotificationCenter();
            int i2 = pk7.w5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && W7() && !isFinishing()) {
                this.Ab = true;
                an1 an1Var = this.Eb;
                bm.r(an1Var);
                bm.h3(an1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752490;
                } else if (z3) {
                    i = 2131752270;
                } else if (z2) {
                    i = 2131752271;
                } else {
                    i = 2131752492;
                }
                ac(i);
            }
        }
        if (this.F0 != null) {
            Yb(false, true);
            if (!this.Ab && !this.Db) {
                z6 = false;
            }
            Sc(z6);
            this.Db = false;
        }
    }

    public final void n9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.fc7 r11, defpackage.yd2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.n9(java.lang.String, android.text.style.CharacterStyle, fc7, yd2, int, int):void");
    }

    public final void na(final CharacterStyle characterStyle, final String str, boolean z, final yd2 yd2Var, final fc7 fc7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (yd2Var != null) {
                    yd2Var.t3(-1);
                }
                String substring = str.substring(1);
                er1 Y9 = Y9(yd2Var, characterStyle);
                TLObject e2 = getMessagesController().e2(substring);
                tn1 tn1Var = new tn1(this, Y9, yd2Var, substring, characterStyle);
                TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                tLMethod_account_checkUsername.username = substring;
                Y9.b = new zm1(this, getConnectionsManager().sendRequest(tLMethod_account_checkUsername, new po0(this, e2, tn1Var, substring, Y9, (byte) 4)), (byte) 7);
                Y9.d();
                return;
            } else if (characterStyle == null) {
                ry0 ry0Var = new ry0(1, (k0c) this.Ia, (Context) getParentActivity(), false);
                ry0Var.F();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    ry0Var.O = bm.h0(i2, false, false);
                    ry0Var.P = false;
                } else {
                    ry0Var.O = s11.d(str, true);
                    ry0Var.P = false;
                    ry0Var.Q = true;
                }
                CharSequence[] charSequenceArr = (X7() || !(fc7Var == null || (message = fc7Var.k) == null || !message.noforwards)) ? new CharSequence[]{wi6.M0(2131747410, null)} : new CharSequence[]{wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        zv1.this.n9(str, characterStyle, fc7Var, yd2Var, i2, i3);
                    }
                };
                ry0Var.L = charSequenceArr;
                ry0Var.K = onClickListener;
                ry0Var.G0 = new o1(yd2Var, (byte) 12);
                showDialog(ry0Var);
                return;
            } else {
                if (yd2Var != null) {
                    yd2Var.t3(-1);
                }
                k6(yd2Var, fc7Var, characterStyle, str);
                return;
            }
        }
        X9(fc7Var, false, false);
        String c = s11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!bf2.O(lowerCase, this.e) && !moc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().K3(lowerCase, this, 0, Y9(yd2Var, characterStyle));
                    return;
                } else {
                    Na(0, str, characterStyle, yd2Var, false);
                    return;
                }
            }
            sr1 sr1Var = this.q1;
            if (sr1Var != null) {
                sr1Var.e(false, false);
            } else {
                Sb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Na(0, str, characterStyle, yd2Var, false);
        } else {
            int i3 = this.h4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new rl5(str, this.resourceProvider));
                    return;
                } else {
                    ra(str, false);
                    return;
                }
            }
            this.r9.x(str);
            if (this.h4 != 7) {
                finishFragment();
            }
        }
    }

    public final void nb() {
        int i;
        int i2;
        yr1 yr1Var = this.B0;
        if (yr1Var != null && this.D0 != null) {
            for (int childCount = yr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.B0.getChildAt(childCount);
                this.B0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && hae.d(childAt)) {
                    i = g7(childAt);
                    break;
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.D0.g1(i2, i);
        }
    }

    public final void nc(fc7 fc7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        b41 G = j41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new om1(this, i);
        G.k(true);
        this.W3 = fc7Var;
        this.X3 = i;
    }

    public final void nd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.C1 > 0 && ((i = this.h4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z1.e(4, z2, z);
        this.z1.c(4, this.C1, z);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.h4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof zv1) && ((zv1) eVar).V7()) {
                return false;
            }
        }
        if (this.a7 && !this.Gb) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return this.S9;
    }

    @Override
    public final void o0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            kr8 kr8Var = this.Qd;
            if (kr8Var != null) {
                this.n1.removeView(kr8Var);
                this.Qd = null;
            }
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.o1();
            }
        }
    }

    public final void o5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o5():void");
    }

    public final void o6(int r40, java.lang.Object... r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o6(int, java.lang.Object[]):void");
    }

    public final int o7(int i) {
        SparseIntArray sparseIntArray = this.k5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Ud;
            Ud = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void o8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.A6;
        if (i5 <= i4 && !this.Z6) {
            boolean[] zArr = this.V6;
            boolean z = zArr[0];
            int[] iArr = this.R6;
            int[] iArr2 = this.U6;
            boolean[] zArr2 = this.W6;
            if (!z) {
                this.Z6 = true;
                arrayList.add(Integer.valueOf(this.o6));
                if (this.K6.size() != 0) {
                    pk7 messagesController = getMessagesController();
                    long j2 = this.m6;
                    j = 0;
                    long j3 = this.e7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.h4;
                    long j4 = this.t4;
                    int i10 = this.D4;
                    int i11 = this.o6;
                    c = 0;
                    this.o6 = i11 + 1;
                    messagesController.i3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.y4);
                } else {
                    c = 0;
                    j = 0;
                    pk7 messagesController2 = getMessagesController();
                    long j5 = this.m6;
                    long j6 = this.e7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.h4;
                    long j7 = this.t4;
                    int i15 = this.D4;
                    int i16 = this.o6;
                    this.o6 = i16 + 1;
                    messagesController2.i3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.y4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.e7 != 0 && !zArr[1]) {
                    this.Z6 = true;
                    arrayList.add(Integer.valueOf(this.o6));
                    pk7 messagesController3 = getMessagesController();
                    long j8 = this.e7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.h4;
                    long j9 = this.t4;
                    int i21 = this.D4;
                    int i22 = this.o6;
                    this.o6 = i22 + 1;
                    messagesController3.i3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.y4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.d8 && i2 <= 10) {
            int i23 = (this.e7 > j ? 1 : (this.e7 == j ? 0 : -1));
            int[] iArr3 = this.T6;
            int[] iArr4 = this.S6;
            boolean[] zArr3 = this.X6;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.o6));
                pk7 messagesController4 = getMessagesController();
                long j10 = this.e7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.h4;
                long j11 = this.t4;
                int i28 = this.D4;
                int i29 = this.o6;
                this.o6 = i29 + 1;
                messagesController4.i3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.y4);
                this.d8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.o6));
                pk7 messagesController5 = getMessagesController();
                long j12 = this.m6;
                long j13 = this.e7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.h4;
                long j14 = this.t4;
                int i34 = this.D4;
                int i35 = this.o6;
                this.o6 = i35 + 1;
                messagesController5.i3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.y4);
                this.d8 = true;
            }
        }
    }

    public final void o9(long j, boolean z) {
        if (!this.W4.isEmpty()) {
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
            edit.putInt("pin_" + this.m6, ((Integer) this.W4.get(0)).intValue()).commit();
            this.W4.clear();
            this.Y4.clear();
            this.a5 = 0;
            this.e5 = 0;
            this.f5 = 0;
            ld(0, true);
        }
        if (bf2.p0(this.e) && bf2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new il7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().l1(-this.e.id));
                getMessagesController().j4.t(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.m6, z);
            en7 messagesStorage2 = getMessagesStorage();
            long j2 = this.m6;
            messagesStorage2.getClass();
            messagesStorage2.J(new gm7(messagesStorage2, j2, (byte) 0));
            sbc sbcVar = getMessagesController().j4;
            sbcVar.getClass();
            bm.g3(new mr2((Object) sbcVar, -this.m6, true, (byte) 4));
        }
        this.f6.put(j, 0);
        kec kecVar = this.h2;
        if (kecVar != null) {
            kecVar.setAllTopicsHidden(false);
        }
        if (j == this.t4) {
            J5(false, null);
            this.E0.J(false);
        }
    }

    public final void oa(long j, final fc7 fc7Var, int i, final long j2, final int i2, final int i3, final fc7 fc7Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage = new TLMethod_messages_getDiscussionMessage();
        tLMethod_messages_getDiscussionMessage.peer = pk7.n1(M0);
        tLMethod_messages_getDiscussionMessage.msg_id = i4;
        if (l21.a) {
            zf4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.sd = 0;
        this.td = false;
        this.vd = null;
        this.wd = null;
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            yr1Var.n1();
        }
        if (this.rd != -1) {
            getConnectionsManager().cancelRequest(this.rd, false);
        }
        if (this.qd != -1) {
            getConnectionsManager().cancelRequest(this.qd, false);
        }
        if (fc7Var2 != null) {
            i4 = fc7Var2.i1();
        }
        this.sd = i4;
        this.td = false;
        this.ud = System.currentTimeMillis();
        yr1 yr1Var2 = this.B0;
        if (yr1Var2 != null) {
            yr1Var2.n1();
        }
        final int i5 = this.od + 1;
        this.od = i5;
        this.qd = getConnectionsManager().sendRequest(tLMethod_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final zv1 zv1Var = zv1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final fc7 fc7Var3 = fc7Var2;
                final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage2 = tLMethod_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final fc7 fc7Var4 = fc7Var;
                bm.g3(new ek1(zv1Var, new Runnable(i6, i7, j3, tLObject, i8, fc7Var3, tLMethod_messages_getDiscussionMessage2, chat, fc7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final fc7 f;
                    public final TLMethod_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final fc7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = fc7Var3;
                        this.h = tLMethod_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = fc7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final zv1 zv1Var2 = zv1.this;
                        if (this.b != zv1Var2.od) {
                            return;
                        }
                        zv1Var2.qd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            zv1Var2.vd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            zv1Var2.getMessagesController().m4(zv1Var2.vd.users, false);
                            zv1Var2.getMessagesController().f4(zv1Var2.vd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = zv1Var2.vd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < zv1Var2.vd.messages.size(); i10++) {
                                TLRPC.Message message = zv1Var2.vd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final fc7 fc7Var5 = this.f;
                        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final fc7 fc7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLMethod_messages_getReplies tLMethod_messages_getReplies = new TLMethod_messages_getReplies();
                            tLMethod_messages_getReplies.peer = zv1Var2.getMessagesController().o1(message2.peer_id);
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
                            final int i13 = zv1Var2.pd + 1;
                            zv1Var2.pd = i13;
                            zv1Var2.rd = zv1Var2.getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    bm.g3(new wp1(zv1.this, i13, tLObject3, tL_error2, i11, fc7Var5, tLMethod_messages_getDiscussionMessage3, chat2, i12, fc7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        zv1Var2.Oa(zv1Var2.vd, zv1Var2.wd, i11, fc7Var5, tLMethod_messages_getDiscussionMessage3, chat2, i12, fc7Var6);
                    }
                }, (byte) 11));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.qd, this.classGuid);
    }

    public final boolean ob() {
        ps1 ps1Var = this.b0;
        if (ps1Var != null && ps1Var.X0() && !this.b0.d1 && !MediaController.y().J()) {
            this.p5 = true;
            ps1 ps1Var2 = this.b0;
            this.q5 = ps1Var2.P;
            this.r5 = ps1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void oc(boolean z) {
        boolean z2;
        v02 v02Var = this.z1;
        if (v02Var != null) {
            if (z && !bf2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            v02Var.e(2, z2, true);
            if (!z) {
                this.W7 = 0;
            }
        }
    }

    public final void od(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.B1 > 0 && ((i = this.h4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z1.e(3, z2, z);
        this.z1.c(3, this.B1, z);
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
        H7();
        if (!getMessagesController().P3() && getMessagesController().J3 <= 0 && getMessagesController().d4 < 2 && !getUserConfig().p() && (arrayList = this.N6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                fc7 fc7Var = (fc7) arrayList.get(i);
                if (fc7Var != null && !fc7Var.Y3() && ((fc7.b5(fc7Var.k) || fc7Var.q4()) && !fc7Var.P4() && (fc7Var.k.media_unread || bf2.V(this.e)))) {
                    tfc.z(fc7Var, false);
                }
            }
        }
        this.V3 = false;
        I7();
        ArrayList arrayList2 = tfc.S;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        r11 r11Var = this.Ec;
        if (r11Var != null) {
            r11Var.a(false);
            this.Ec = null;
        }
        this.U3.g();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.V3 = true;
        super.onBecomeFullyVisible();
        if (this.R) {
            showDialog(this.Q);
        }
        if (this.ec) {
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.p1();
                ps1 ps1Var2 = this.b0;
                ps1Var2.U0 = false;
                mz1 mz1Var = ps1Var2.V0;
                if (mz1Var != null) {
                    mz1Var.s(false);
                }
            }
            this.ec = false;
        }
        if (this.L1 != null) {
            bm.h3(new eq1(this, (byte) 1), 600L);
        }
        if (this.I4 && !this.J4) {
            this.J4 = true;
            b41 I = j41.b0(this).I(2131623993, wi6.M0(2131743074, null), wi6.M0(2131743076, null));
            I.j = 5000;
            I.w = new eq1(this, (byte) 2);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        dg2 dg2Var = this.Ca;
        if (dg2Var != null && dg2Var.d()) {
            this.Ca.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        fc7 fc7Var;
        long j;
        long j2;
        long j3;
        sr1 sr1Var = this.q1;
        if (sr1Var != null) {
            ViewTreeObserver viewTreeObserver = sr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new mq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        L5(true);
        if (!bm.S1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.D0() || !PhotoViewer.s0().W0()) && (fc7Var = MediaController.y().v0) != null && fc7.V4(fc7Var.k)) {
                    PhotoViewer.s0().U1(null, this, this.Ia);
                    getFileLoader().f0(fc7Var.I0(), false);
                    MediaController.y().l(true, true, false, true);
                    PhotoViewer s0 = PhotoViewer.s0();
                    if (fc7Var.D != 0) {
                        j = this.m6;
                        j2 = this.e7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (s0.n1(fc7Var, null, null, null, null, null, null, 0, this.kb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.s0().k4 = this;
                    }
                    E7(false);
                    MediaController.y().w0 = null;
                }
            } else if (PhotoViewer.D0() && PhotoViewer.s0().m2) {
                PhotoViewer s02 = PhotoViewer.s0();
                if (s02.G2.c0()) {
                    if (s02.Z2) {
                        s02.G2.r0(false);
                    }
                    MediaController y = MediaController.y();
                    ctc ctcVar = s02.G2;
                    fc7 fc7Var2 = s02.S4;
                    if (ctcVar != null && fc7Var2 != null) {
                        int i = fc7Var2.K1;
                        uf4.I(i).f0(fc7Var2.I0(), true);
                        y.G0 = false;
                        y.m();
                        y.F0 = ctcVar;
                        y.v0 = fc7Var2;
                        int i2 = y.n0 + 1;
                        y.n0 = i2;
                        ctcVar.K = new kv6(y, i2, fc7Var2, (byte) 0);
                        y.Q0 = false;
                        TextureView textureView = y.H0;
                        if (textureView != null) {
                            ctcVar.z0(textureView);
                        }
                        y.d(fc7Var2);
                        y.l0();
                        y.h0 = false;
                        fc7 fc7Var3 = y.v0;
                        y.v0 = fc7Var2;
                        if (!hqa.k(true)) {
                            y.v0(y.s);
                        }
                        y.u0(y.v0);
                        xw7.f(i).k(xw7.j2, fc7Var2, fc7Var3);
                    }
                    s02.G2 = null;
                }
                PhotoViewer.s0().C(false, true);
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
        hq1 hq1Var = this.Aa;
        float f = 0.0f;
        if (z && this.va && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof zv1) {
                this.S4 = true;
                zv1 zv1Var = (zv1) eVar;
                zv1Var.xa = this;
                this.fragmentView.setAlpha(0.0f);
                this.n1.setSkipBackgroundDrawing(true);
                this.q1.setTranslationY(bm.M(8.0f));
                this.q1.getAvatarImageView().setAlpha(0.0f);
                this.q1.getAvatarImageView().setTranslationY(-bm.M(8.0f));
                this.wa = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ps1 ps1Var = this.b0;
                if (ps1Var != null) {
                    ps1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
                }
                ss1 ss1Var = this.U;
                if (ss1Var != null) {
                    ss1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), -2146483649);
                }
                ps1 ps1Var2 = this.b0;
                if (ps1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ps1Var2.getMeasuredHeight();
                }
                ss1 ss1Var2 = this.U;
                if (ss1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = ss1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ps1 ps1Var3 = zv1Var.b0;
                if (ps1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ps1Var3.getMeasuredHeight();
                }
                ss1 ss1Var3 = this.U;
                if (ss1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = ss1Var3.getMeasuredHeight();
                }
                this.sa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new fl(this, zv1Var, (byte) 6));
                Uc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.za = animatorSet;
                animatorSet.addListener(new gr1(this, zv1Var, runnable));
                this.za.setDuration(300L);
                this.za.setInterpolator(a73.f);
                this.za.playTogether(ofFloat2);
                bm.h3(hq1Var, 200L);
                return this.za;
            }
        }
        if (this.Na && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof scc) {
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
                this.Pa = f;
                ofFloat.addUpdateListener(new lf0(this, (byte) 1));
                this.Oa = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                nu1 nu1Var = this.n1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.za = animatorSet2;
                animatorSet2.addListener(new hr1(this, z, runnable));
                this.za.setDuration(150L);
                this.za.playTogether(ofFloat);
                if (z) {
                    bm.h3(hq1Var, 200L);
                } else {
                    this.za.start();
                }
                return this.za;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        de deVar = this.Q;
        if (deVar != null && dialog == deVar) {
            getMessagesController().V(0, this.m6, false);
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && !tr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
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
        cua cuaVar;
        bm.r(this.Eb);
        f10 f10Var = this.wb;
        if (f10Var != null) {
            f10Var.w = null;
            mxa mxaVar = (mxa) f10Var.d;
            if (mxaVar.e(f10Var)) {
                mxaVar.a(false);
            }
        }
        long j = this.m6;
        int[] iArr = tfc.P;
        ArrayList arrayList = new ArrayList(tfc.U.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fc7 fc7Var = (fc7) obj;
            if (fc7.E0(fc7Var.k) == j) {
                tfc.B(fc7Var);
            }
        }
        getMessagesController().G4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        s02 s02Var = this.d4;
        if (s02Var != null) {
            bm.r(s02Var.f);
            s02Var.I = false;
            ke4 ke4Var = s02Var.h;
            ke4Var.e &= ke4Var.d;
            ke4Var.b();
            ae4 ae4Var = s02Var.G;
            if (ae4Var != null) {
                ae4Var.a.b(false);
                ae4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) be4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            ps1Var.g1();
        }
        sr1 sr1Var = this.q1;
        if (sr1Var != null && (cuaVar = sr1Var.d0) != null) {
            cuaVar.b(sr1Var.H);
        }
        hs1 hs1Var = this.Y1;
        if (hs1Var != null && hs1Var.getAdapter() != null) {
            this.Y1.getAdapter().P();
        }
        l51 l51Var = this.Z1;
        if (l51Var != null) {
            l51Var.d();
        }
        r rVar = this.r3;
        if (rVar != null) {
            rVar.j();
        }
        fz2 e = fz2.e();
        if (e.l == this.L9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.ja);
        xw7.e().j(this.ka);
        getNotificationCenter().j(this.la);
        getNotificationCenter().j(this.ma);
        I7();
        eq1 eq1Var = this.e6;
        if (eq1Var != null) {
            bm.r(eq1Var);
            this.e6 = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        dt1 dt1Var = this.Ra;
        notificationCenter.getClass();
        boolean z2 = l21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(dt1Var)) {
                notificationCenter.o();
            }
            pk7 messagesController = getMessagesController();
            long j2 = this.m6;
            if (this.h4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.b5(j2, z, false);
            if (this.x4) {
                this.x4 = false;
                getMessagesController().o4(this.m6);
            }
            xcd xcdVar = this.Ob;
            if (xcdVar != null) {
                xcdVar.a();
                this.Ob = null;
            }
            getNotificationCenter().n(this, xw7.s);
            if (this.h4 == 0 && bm.S1()) {
                getNotificationCenter().k(xw7.j0, Long.valueOf(this.m6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController y = MediaController.y();
                if (y.G1 == null) {
                    y.G1 = new pw(y, (byte) 9);
                }
                a.d.postDelayed(y.G1, 5000L);
            }
            b64 b64Var = this.U3;
            if (b64Var != null) {
                b64Var.g();
            }
            if (this.f != null) {
                getMessagesController().j1.remove(Long.valueOf(this.f.id));
            }
            bm.C2(getParentActivity(), this.classGuid);
            l51 l51Var2 = this.Z1;
            if (l51Var2 != null) {
                l51Var2.C0();
                this.Z1 = null;
            }
            bm.O3(getParentActivity());
            if (bf2.T(this.e)) {
                getMessagesController().m5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.u8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().m5(getMessagesController().M0(Long.valueOf(this.u8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            ou1 ou1Var = this.y9;
            if (ou1Var != null) {
                ou1Var.e(false);
            }
            as1 as1Var = this.C0;
            if (as1Var != null) {
                as1Var.N();
            }
            xs1 xs1Var = this.ab;
            if (xs1Var != null) {
                xs1Var.c();
            }
            this.Fa = null;
            tr5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Zd ? 1 : 0);
                tr5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ne0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Zd = false;
            r11 r11Var = this.Ec;
            if (r11Var != null) {
                r11Var.a(false);
                this.Ec = null;
            }
            ie2 ie2Var = this.Ka;
            zv1 zv1Var = ie2Var.a;
            ArrayList arrayList2 = ie2Var.f;
            ArrayList arrayList3 = ie2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            d39 d39Var = this.x8;
            if (d39Var != null) {
                d39Var.b(true);
                this.x8 = null;
            }
            d7b d7bVar = this.Ad;
            if (d7bVar != null) {
                d7bVar.setMessageCell(null);
                bm.F2(this.Ad);
                this.Ad = null;
                return;
            }
            return;
        }
        nm4.j("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.oc = true;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7.V4(fc7Var.k)) {
            MediaController.y().l(true, true, false, false);
        } else {
            MediaController.y().o0(this.P8, null, null, false);
        }
        d7b d7bVar = this.Ad;
        if (d7bVar != null) {
            d7bVar.setMessageCell(null);
            bm.F2(this.Ad);
            this.Ad = null;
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
        u22 u22Var;
        ps1 ps1Var = this.b0;
        boolean z4 = false;
        if (ps1Var != null && i == 2 && ps1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                pia.B(ps1Var.R).n0(ps1Var.X3, ps1Var.Y3);
            }
            ps1Var.Y3 = null;
            ps1Var.X3 = null;
        }
        hs1 hs1Var = this.Y1;
        if (hs1Var != null && hs1Var.getAdapter() != null) {
            b97 adapter = this.Y1.getAdapter();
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
            l51 l51Var3 = this.Z1;
            if (l51Var3 != null) {
                l51Var3.p1.p0();
            }
            vg2 vg2Var = this.Fa;
            if (vg2Var != null && (u22Var = vg2Var.N1) != null) {
                u22Var.p1.p0();
            }
        } else if ((i == 5 || i == 30) && (l51Var = this.Z1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                l51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (l51Var2 = this.Z1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l51Var2.p1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.k0(z4);
            this.Z1.p1.p0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
                String M0 = wi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131746905, null);
                alertDialog$Builder.g(wi6.M0(2131746893, null), new aq1(this, (byte) 3));
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ra(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ra(2);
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
                    syc.l(this.e, null, this.t8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.v8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                syc.m(user2, z2, z3, getParentActivity(), getMessagesController().a2(this.f.id), getAccountInstance());
                return;
            }
            syc.h(getParentActivity(), null, i);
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
            y55 y55Var = this.K;
            if (y55Var != null) {
                Iterator it = y55Var.w.iterator();
                while (it.hasNext()) {
                    om0 om0Var = ((qm0) it.next()).h0;
                    if (om0Var != null) {
                        om0Var.h = true;
                    }
                }
            }
            y55 y55Var2 = this.L;
            if (y55Var2 != null) {
                Iterator it2 = y55Var2.w.iterator();
                while (it2.hasNext()) {
                    om0 om0Var2 = ((qm0) it2.next()).h0;
                    if (om0Var2 != null) {
                        om0Var2.h = true;
                    }
                }
            }
            Paint paint = this.a9;
            if (paint != null) {
                paint.setColor(getThemedColor(p0c.m8));
            }
            RadialProgressView radialProgressView = this.t0;
            if (radialProgressView != null) {
                if (R7()) {
                    i2 = p0c.Ea;
                } else {
                    i2 = p0c.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            ts1 ts1Var = this.e1;
            if (ts1Var != null) {
                ts1Var.setAccentColor(getThemedColor(p0c.xi));
            }
            jy0 jy0Var = this.J0;
            if (jy0Var != null && jy0Var.getBackground() != null && ((themedColor4 = getThemedColor(p0c.xi)) != this.M0 || this.dc != p0c.I.o())) {
                this.M0 = themedColor4;
                this.dc = p0c.I.o();
                Drawable background = this.J0.getBackground();
                p0c.F1(background, themedColor4, false);
                p0c.F1(background, g0c.b(themedColor4), true);
            }
            wb();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        Set<r7> set = this.W0;
        Set<r7> set2 = this.V0;
        try {
            RadialProgressView radialProgressView2 = this.K0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.L0));
            }
            NumberTextView numberTextView = this.V2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(p0c.Qe));
            }
            RadialProgressView radialProgressView3 = this.a3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(p0c.Pe));
            }
            ud6 ud6Var = this.j2;
            if (ud6Var != null && this.T0) {
                ud6Var.setEmojiColor(getThemedColor(p0c.Re));
            }
            if (this.Q0 != null && (themedColor3 = getThemedColor(p0c.s6)) != this.N0) {
                this.N0 = themedColor3;
                this.Q0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.R0 != null && (themedColor2 = getThemedColor(p0c.xi)) != this.O0) {
                this.O0 = themedColor2;
                this.R0.setTint(themedColor2);
            }
            if (this.S0 != null && (themedColor = getThemedColor(p0c.B6)) != this.P0) {
                this.P0 = themedColor;
                this.S0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            kr8 kr8Var = this.Qd;
            if (kr8Var != null && (i = this.U0) >= 0) {
                kr8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(p0c.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = p0c.v0(null, p0c.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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
        int i = xw7.r;
        int i2 = xw7.L2;
        int i3 = xw7.I0;
        int i4 = xw7.s;
        if (z) {
            if (!this.h6) {
                this.h6 = true;
                hd();
            }
            iArr = this.ja == 0 ? new int[]{i, i4, i3, i2, xw7.C} : new int[]{i, i4, i3, i2};
            this.g6 = false;
            if (!z2) {
                this.i6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = moc.D(this.f) ? new int[]{i, i4, i3, i2, xw7.X} : null;
            ps1 ps1Var = this.b0;
            if (ps1Var != null && (ow1Var = ps1Var.H2) != null) {
                bm.r(ow1Var);
                ps1Var.H2 = null;
            }
        }
        o5();
        this.ja = getNotificationCenter().p(iArr, this.ja, true);
    }

    public final boolean p5(View view) {
        CharSequence slowModeTimer = this.b0.getSlowModeTimer();
        if (slowModeTimer != null) {
            xc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void p6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.p6(int, java.lang.Object[]):void");
    }

    public final int p7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Ud;
            Ud = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void p8(ik ikVar, Runnable runnable) {
        if (!this.isFinished) {
            if (ik.n(a9b.u(this.currentAccount, ikVar.a).m()).b < ikVar.b) {
                jk jkVar = ikVar.a;
                if (jkVar == jk.a) {
                    new uab(getParentActivity(), getResourceProvider(), ikVar.a(), 13, ps4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (jkVar == jk.b) {
                    new gub(getParentActivity(), getResourceProvider(), ikVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void p9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.Y1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        sdd b = sdd.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, i7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && launchActivity.P() != null && LaunchActivity.L1.P().l(b) != null) {
            return;
        }
        String G1 = pk7.u1(this.currentAccount).G1(user.restriction_reason);
        if (!TextUtils.isEmpty(G1)) {
            pk7.u1(this.currentAccount);
            pk7.i5(G1, this);
            return;
        }
        by0 by0Var = new by0(getParentActivity(), getResourceProvider());
        by0Var.B(false);
        by0Var.C0 = true;
        by0Var.m0 = getParentActivity();
        by0Var.x(this, b);
        by0Var.show();
    }

    public final void pa(boolean z) {
        CharSequence M0;
        if (!X7() && !x7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.p6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    fc7 fc7Var = (fc7) sparseArrayArr[i2].valueAt(i3);
                    if (fc7Var.M4()) {
                        i = 3;
                    } else if (fc7Var.c4()) {
                        if (fc7Var.i4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (fc7Var.J3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            dg2 dg2Var = this.Ca;
            if (dg2Var != null && dg2Var.d()) {
                this.Ca.setHiddenByScroll(true);
            }
            Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.v6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = this;
            presentFragment(om3Var);
            return;
        }
        if (X7()) {
            if (a() > 0) {
                M0 = wi6.M0(2131750485, null);
            } else if (bf2.T(this.e) && !this.e.megagroup) {
                M0 = wi6.M0(2131750487, null);
            } else {
                M0 = wi6.M0(2131750486, null);
            }
        } else {
            M0 = wi6.M0(2131750488, null);
        }
        if (z) {
            in5 in5Var = this.A2;
            if (in5Var == null) {
                int indexOfChild = this.n1.indexOfChild(this.V);
                if (indexOfChild != -1) {
                    in5Var = w4(310.0f, 1, indexOfChild + 1, false);
                    this.A2 = in5Var;
                } else {
                    return;
                }
            }
            in5Var.u(M0);
            this.A2.z(this.actionBar.getActionMode().i(11), true);
            return;
        }
        in5 in5Var2 = this.B2;
        if (in5Var2 == null) {
            int indexOfChild2 = this.n1.indexOfChild(this.V);
            if (indexOfChild2 == -1) {
                return;
            }
            in5Var2 = w4(310.0f, 3, indexOfChild2 + 1, false);
            this.B2 = in5Var2;
        }
        in5Var2.u(M0);
        this.B2.z(this.f1.getForwardButton(), true);
    }

    public final int pb(defpackage.fc7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.pb(fc7):int");
    }

    public final void pc(boolean z) {
        int i;
        if (this.a4 != null) {
            mn0 mn0Var = this.Jd;
            if (mn0Var.f != z) {
                mn0Var.a(z, true);
                if (!z && this.h4 == 7) {
                    cc6 cc6Var = (cc6) this.b4.getLayoutManager();
                    Object E = this.c4.E((cc6Var.M0() + cc6Var.K0()) / 2);
                    Object E2 = this.c4.E(cc6Var.K0());
                    Object E3 = this.c4.E(cc6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.E0.G();
                        int K0 = this.D0.K0();
                        int M0 = this.D0.M0();
                        int i2 = ((fc7) E).k.id;
                        int i3 = ((fc7) E2).k.id;
                        int i4 = ((fc7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((fc7) G.get(i6)).k.id == i3) {
                                int i7 = this.E0.K + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((fc7) G.get(i6)).k.id == i4) {
                                int i8 = this.E0.K + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((fc7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.D0.g1(this.E0.K + i5, (this.B0.getHeight() - U6((fc7) G.get(i5), true)) / 2);
                        }
                    }
                }
                jo joVar = this.l3;
                if (joVar != null) {
                    if (mn0Var.f) {
                        i = 2131745408;
                    } else {
                        i = 2131745407;
                    }
                    joVar.c(wi6.M0(i, null), !wi6.a0, true);
                }
                in5 in5Var = this.N1;
                if (in5Var != null && in5Var.W) {
                    in5Var.f(true);
                }
                yt1 yt1Var = this.R1;
                if (yt1Var != null && yt1Var.W) {
                    yt1Var.f(true);
                }
                ps1 ps1Var = this.b0;
                if (ps1Var != null) {
                    ps1Var.M0();
                }
                td();
            }
        }
    }

    public final void pd(boolean z) {
        String M0;
        if (this.h4 != 3 && !moc.w(this.f)) {
            sr1 sr1Var = this.q1;
            if (sr1Var != null && this.t4 != 0) {
                if (this.y4) {
                    Gd();
                } else {
                    boolean z2 = this.w4;
                    fc7 fc7Var = this.n4;
                    if (z2) {
                        if (fc7Var != null && fc7Var.C2()) {
                            this.q1.setTitle(wi6.G(this.n4.Q1(), "Comments", new Object[0]));
                        } else {
                            this.q1.setTitle(wi6.M0(2131751952, null));
                        }
                    } else if (fc7Var != null) {
                        sr1Var.setTitle(wi6.G(fc7Var.Q1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.r4 != null) {
                if (this.n4.Q1() == 0) {
                    if (this.w4) {
                        M0 = wi6.M0(2131747823, null);
                    } else {
                        M0 = wi6.M0(2131747765, null);
                    }
                } else {
                    M0 = wi6.M0(2131751331, null);
                }
                fc7 fc7Var2 = this.r4;
                fc7Var2.k.message = M0;
                fc7Var2.v = M0;
                if (z) {
                    this.E0.M(fc7Var2, true, false);
                }
            }
        }
    }

    @Override
    public final z92 q() {
        return this.q1;
    }

    public final boolean q5() {
        CharSequence slowModeTimer = this.b0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131744865, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0("SlowModeHint", null, 2131744866, slowModeTimer));
        o40.v(null, 2131747424, alertDialog$Builder, null);
        return false;
    }

    public final void q6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.q6(int, java.lang.Object[]):void");
    }

    public final float q7(float f) {
        zv1 zv1Var = this.Ha;
        if (zv1Var != null) {
            this = zv1Var;
        }
        w02 w02Var = this.c1;
        if (w02Var == null) {
            return 0.0f;
        }
        return w02Var.c(f);
    }

    public final void q8(TLRPC.Document document) {
        this.M4.put(document, 0);
        pia.B(this.currentAccount).t0(document, null, this.m6, null, null, null, this.E5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.z5);
    }

    public final void q9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, final int i, fc7 fc7Var, int i2, int i3, fc7 fc7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.td = true;
            this.B0.n1();
            Bundle bundle = new Bundle();
            final long E0 = fc7.E0(((fc7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -E0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            zv1 zv1Var = new zv1(bundle);
            zv1Var.Qb(arrayList, chat, tLMethod_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                zv1Var.g8 = i;
            }
            if (fc7Var != null && (messageReplies = fc7Var.k.replies) != null && (messageReplies2 = zv1Var.n4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (fc7Var != null && (tL_messageReactions = fc7Var.k.reactions) != null) {
                zv1Var.n4.k.reactions = tL_messageReactions;
            }
            rw6 rw6Var = new rw6(this, new boolean[]{false}, i2, zv1Var, (byte) 12);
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
                xw7.f(this.currentAccount).a(new dr1(this, classGuid, rw6Var, zv1Var), xw7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        zv1 zv1Var2 = zv1.this;
                        pk7 messagesController = zv1Var2.getMessagesController();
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
                        messagesController.X3(messages_messages2, size2, E0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((fc7) o40.h(1, arrayList)).i1(), 1, false, 0, true, zv1Var2.y4, null);
                    }
                });
                return;
            }
            rw6Var.run();
            return;
        }
        this.sd = 0;
        this.td = false;
        this.B0.n1();
        if (fc7Var2 != null) {
            ua(fc7Var2);
        } else if (getParentActivity() != null) {
            j41.b0(this).t(wi6.M0(2131752291, null), this.Ia).j();
        }
    }

    public final void qa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        fc7 fc7Var;
        jc7 jc7Var = this.y5;
        if (jc7Var != null && this.jb == null) {
            TLRPC.Peer peer = null;
            if (jc7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Z5;
                CharSequence fieldText = this.b0.getFieldText();
                fc7 fc7Var2 = this.G5;
                if (fc7Var2 == this.n4) {
                    fc7Var = null;
                } else {
                    fc7Var = fc7Var2;
                }
                jc7Var.e(i2, webPage, fieldText, fc7Var, this.E5, this.I5);
            }
            if (!this.y5.c()) {
                this.ec = this.b0.o3;
                Context context = this.n1.getContext();
                sm0 sm0Var = this.U8;
                jc7 jc7Var2 = this.y5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                xv1 xv1Var = this.Ia;
                ov1 ov1Var = this.E5;
                if (ov1Var != null && ov1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                kt1 kt1Var = new kt1(this, context, this, sm0Var, jc7Var2, user, chat, i3, xv1Var, i, z);
                this.jb = kt1Var;
                this.y5.x = kt1Var;
                TLRPC.ChatFull chatFull = this.u8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.La) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.La.peers.get(0).peer;
                }
                this.jb.setSendAsPeer(peer);
                o5();
                this.n1.addView(this.jb);
                if (this.ec) {
                    ps1 ps1Var = this.b0;
                    ps1Var.U0 = true;
                    mz1 mz1Var = ps1Var.V0;
                    if (mz1Var != null) {
                        mz1Var.s(true);
                    }
                    this.b0.h2();
                    this.T3 = true;
                }
                bm.k3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void qb() {
        rb(false, null);
    }

    public final void qc(TLRPC.TL_game tL_game, fc7 fc7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
            String M0 = wi6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (Z1 != null) {
                str3 = yx2.m(0, Z1.first_name, Z1.last_name);
            }
            deVar.U = wi6.a0(null, null, 2131752993, str3);
            alertDialog$Builder.j(wi6.M0(2131747424, null), new up1(this, tL_game, fc7Var, str, j));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            showDialog(deVar);
            return;
        }
        String p = moc.p(Z1);
        if (!bm.S1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (Z1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new vdd(str, str2, tL_game.title, tL_game.short_name, fc7Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (Z1 != null && p != null) {
            str3 = p;
        }
        vdd.a0(str, fc7Var, parentActivity, str6, str3);
    }

    public final void qd(int i, fc7 fc7Var) {
        fc7 fc7Var2;
        SparseArray sparseArray = this.J6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (fc7Var == null) {
            fc7Var2 = new fc7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            fc7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fc7 fc7Var3 = (fc7) this.H6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (fc7Var3 != null) {
                if (fc7Var == null) {
                    fc7Var3.C = fc7Var2;
                } else {
                    fc7Var3.C = fc7Var;
                }
                iu1 iu1Var = this.E0;
                if (iu1Var != null) {
                    iu1Var.M(fc7Var3, true, false);
                }
            }
        }
        if (fc7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final boolean r(final defpackage.om3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.scc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, scc):boolean");
    }

    public final void r5(Runnable runnable, ik ikVar, boolean z) {
        if (ikVar != null && z) {
            tw0 tw0Var = new tw0(this, ikVar, runnable, (byte) 28);
            a9b u = a9b.u(this.currentAccount, ikVar.a);
            if (!u.e) {
                u.n(tw0Var, true, true);
                return;
            } else {
                tw0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void r6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.r6(int, java.lang.Object[]):void");
    }

    public final float r7(gec gecVar) {
        float f;
        kec kecVar = this.h2;
        if (kecVar != null) {
            float M = bm.M(7.0f);
            float h = kecVar.h(gecVar);
            if (gecVar == gec.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (bm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void r8(TLRPC.Document document) {
        this.M4.put(document, 0);
        pia.B(this.currentAccount).t0(document, null, this.m6, null, null, null, this.E5, null, true, 0, 0, false, null, W6(), 0L, i7(), this.z5);
    }

    public final void r9(long j, long j2) {
        dr0.b(this.currentAccount).i(j, j2, false);
        this.Rc = null;
    }

    public final void ra(String str, boolean z) {
        boolean z2;
        ns1 ns1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                c6();
                in5 in5Var = this.L1;
                if (in5Var != null && in5Var.W) {
                    in5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                in5 in5Var2 = this.M1;
                if (in5Var2 != null && in5Var2.W) {
                    in5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    bm.h3(new mm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.K3 = str;
                this.J3 = str;
                boolean contains = str.contains("@");
                c5(true);
                if (!this.actionBar.o0) {
                    this.Kd.a(true, true);
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.h0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    ht2 ht2Var = this.g0;
                    if (ht2Var != null) {
                        ht2Var.b(false);
                    }
                    if ((this.t4 == 0 || (i = this.h4) == 3 || i == 8) && (t7Var = this.l0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.q0;
                    if (t7Var3 != null && this.oa) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.r0;
                    if (r6Var2 != null && this.pa) {
                        r6Var2.e(8);
                    }
                    t7 t7Var4 = this.m0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = this.n0;
                    if (t7Var5 != null) {
                        t7Var5.setVisibility(8);
                    }
                    this.s0 = true;
                    sd(0, 0, -1);
                    Sc(false);
                }
                at1 at1Var = this.E1;
                if (at1Var != null && at1Var.F > 0.5f) {
                    at1Var.g(false);
                }
                ImageView imageView = this.j3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!bf2.V(this.e) || !bf2.t0(this.e) || this.K3 == null)) {
                    this.H1 = (byte) 0;
                } else {
                    this.H1 = (byte) 2;
                }
                this.l5 = false;
                int i2 = this.e4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    am5.a(i3).b(3).a();
                } else {
                    am5 a = am5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                ks1 ks1Var = this.G1;
                if (ks1Var != null) {
                    ks1Var.h.clear();
                }
                t7 t7Var6 = this.l0;
                if (t7Var6 != null) {
                    this.nd = true;
                    t7Var6.G(false);
                    this.nd = false;
                }
                t7 t7Var7 = this.l0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.l0.P(str, false);
                    this.l0.setSearchFieldHint(wi6.M0(2131745353, null));
                }
                getMediaDataController().b2(this.J3, this.m6, this.e7, this.classGuid, 0, this.t4, false, this.E3, this.F3, false, this.G3);
                ld(0, true);
                this.t2.e(true, true);
                pc(true);
                ns1 ns1Var2 = this.F1;
                if (ns1Var2 != null) {
                    ns1Var2.b(!contains);
                    ud();
                }
                if ((contains || z) && this.K3 != null && (ns1Var = this.F1) != null) {
                    int currentPosition = ns1Var.a.getCurrentPosition();
                    byte b = this.H1;
                    if (currentPosition != b) {
                        this.F1.a.f(b, b);
                    }
                }
                am5.a(this.currentAccount).c(this.K3);
                this.J1.f.O(true);
                View currentView = this.G1.getCurrentView();
                if (currentView instanceof iw1) {
                    ((iw1) currentView).a.wd(this.K3);
                }
            }
        }
    }

    public final void rb(boolean z, ko1 ko1Var) {
        ArrayList arrayList;
        int i;
        if (this.B0.W1) {
            return;
        }
        Xa();
        this.c5 = 0;
        this.uc = 0;
        this.d5 = false;
        this.s9.e(0);
        if (this.X6[0] && this.c8 == 0 && this.N7 == 0) {
            this.z1.d(false);
            if (this.D0.H0() == 0) {
                this.H9 = false;
                id();
                cb();
                Ld(false);
                return;
            }
            this.E0.O();
            kv1 kv1Var = this.qb;
            kv1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.N6;
                if (i2 >= arrayList.size() || !((fc7) arrayList.get(i2)).A4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long g1 = ((fc7) arrayList.get(i2)).g1();
                while (g1 != 0 && (i = i2 + 1) < arrayList.size() && g1 == ((fc7) arrayList.get(i)).g1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            vs1 vs1Var = this.s9;
            kv1Var.b = i2;
            kv1Var.d = 0;
            boolean z2 = !z;
            kv1Var.c = z2;
            vs1Var.d(i2, 0, z2, true);
            this.H9 = false;
            id();
            return;
        }
        de deVar = this.tc;
        if (deVar != null) {
            deVar.dismiss();
        }
        kd(false);
        if (ko1Var != null) {
            ko1Var.run();
        } else {
            gb();
            de deVar2 = new de(3, this.Ia, getParentActivity());
            this.tc = deVar2;
            deVar2.setOnCancelListener(this.Qa);
            this.tc.r(1000L);
        }
        this.u9 = this.o6;
        this.w9 = false;
        this.v9 = 0;
        this.x9 = false;
        ArrayList arrayList2 = this.A6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.o6));
        bm.h3(new ko1(this, (byte) 2), 0L);
    }

    public final void rc(boolean z) {
        yz yzVar = this.Gc;
        if (z) {
            if (yzVar == null) {
                yz yzVar2 = new yz(this, (byte) 3);
                this.Gc = yzVar2;
                bm.h3(yzVar2, 100L);
                return;
            }
            return;
        }
        if (yzVar != null) {
            bm.r(yzVar);
        }
        this.Gc = null;
        this.Fc = false;
        kd(true);
    }

    public final void rd(boolean z) {
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            ps1Var.F2(z);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.q8 = bundle.getString("path");
    }

    @Override
    public final void s() {
        if (!this.y4) {
            if (this.f != null) {
                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.f.id));
                if (Z1 != null) {
                    this.f = Z1;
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
            sr1 sr1Var = this.q1;
            if (sr1Var != null) {
                sr1Var.b();
            }
        }
    }

    public final void s5() {
        if (this.P3 != null) {
            return;
        }
        lt1 lt1Var = new lt1(this, getParentActivity(), this, this.Ia);
        this.P3 = lt1Var;
        this.n1.addView(lt1Var, 17, o6f.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void s6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.s6(int, java.lang.Object[]):void");
    }

    public final ac7 s7(fc7 fc7Var) {
        if (fc7Var.g1() != 0) {
            ac7 ac7Var = (ac7) this.Q6.f(fc7Var.g1());
            if (ac7Var == null || (ac7Var.d.size() > 1 && ac7Var.e(fc7Var) != null)) {
                return ac7Var;
            }
            return null;
        }
        return null;
    }

    public final void s8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fbb.o1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void s9(fc7 fc7Var, Long l, Runnable runnable) {
        a9b.v(this.currentAccount, false).k0(fc7Var, l.longValue(), runnable, false);
    }

    public final boolean sa(String str, yd2 yd2Var, CharacterStyle characterStyle, int i, int i2) {
        zv1 zv1Var;
        vn1 vn1Var;
        boolean z;
        zv1 zv1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic g;
        if (this.e == null || str == null || this.h4 != 0) {
            return false;
        }
        if (yd2Var != null && (characterStyle != null || i2 != 1)) {
            zv1Var = this;
            vn1Var = new vn1(zv1Var, i, i2, characterStyle, yd2Var);
        } else {
            zv1Var = this;
            vn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (bf2.K(zv1Var.e, false) != null) {
                try {
                    if (Vd == null) {
                        Vd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Wd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Vd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (bf2.O(matcher.group(2), zv1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g2 = vr8.g(parse);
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
                                if (bf2.c0(zv1Var.e) && i3 != zv1Var.c()) {
                                    return false;
                                }
                                zv1Var.M7 = true;
                                if (zv1Var.h4 == 2) {
                                    zv1Var.r9.D(parseInt);
                                    zv1Var.finishFragment();
                                    return true;
                                }
                                int V = LaunchActivity.V(parse);
                                zv1Var.T7 = V;
                                if (V >= 0) {
                                    zv1Var.U7 = parseInt;
                                }
                                zv1Var.sb(parseInt, i, true, 0, false, 0, num, g2, vn1Var);
                                return true;
                            }
                            zv1Var2 = zv1Var;
                        } catch (Exception e) {
                            e = e;
                            zf4.g(e, true);
                            return z;
                        }
                    } else {
                        zv1Var2 = zv1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Wd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (bf2.O(matcher2.group(2), zv1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        zv1Var2.B8 = queryParameter2;
                                        zv1Var2.Z4(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (bf2.O(lowerCase, zv1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (zv1Var2.h4 == 2) {
                            zv1Var2.r9.D(intValue3);
                            zv1Var2.finishFragment();
                            return true;
                        }
                        zv1Var2.sb(intValue3, i, true, 0, false, 0, null, null, vn1Var);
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
                    Pattern pattern = Xd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Xd = pattern;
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
                    byte[] g3 = vr8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (bf2.c0(zv1Var3.e) && (g = zv1Var3.getMessagesController().j4.g(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = zv1Var3.s4;
                        if (tL_forumTopic == null || tL_forumTopic.id != g.id) {
                            return false;
                        }
                        return true;
                    }
                    zv1Var3.M7 = true;
                    if (zv1Var3.h4 == 2) {
                        zv1Var3.r9.D(parseInt2);
                        zv1Var3.finishFragment();
                        return true;
                    }
                    zv1Var3.sb(parseInt2, i, true, 0, false, 0, num2, g3, vn1Var);
                    return true;
                } catch (Exception e4) {
                    zf4.g(e4, true);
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
                oa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            zv1 zv1Var4 = zv1Var;
            zv1Var4.M7 = true;
            if (zv1Var4.h4 == 2) {
                zv1Var4.r9.D(intValue9);
                zv1Var4.finishFragment();
                return true;
            }
            zv1Var4.sb(intValue9, i, true, 0, false, 0, null, null, vn1Var);
            return true;
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        ko1 ko1Var = this.Ua;
        if (ko1Var != null) {
            bm.r(ko1Var);
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null && this.n1 != null && ps1Var.getAdjustPanLayoutHelper() != null && !this.b0.getAdjustPanLayoutHelper().f) {
            this.Ta = this.n1.getKeyboardHeight();
        } else {
            this.Ta = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.q8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.sb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void sc(yd2 yd2Var, int i, int i2, int i3) {
        if (!this.D2.W || this.mc != yd2Var || this.nc != i3) {
            fc7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null && (fc7.q1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fc7.q1(messageObject);
                if (fc7.g5(tL_messageMediaPoll) && !fc7.e5(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.D2.u(wi6.M0(2131746751, null));
                        this.mc = yd2Var;
                        this.nc = i3;
                        this.D2.y(t7(yd2Var, i2), u7(yd2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.D2.u(wi6.M0(2131746750, null));
                this.mc = yd2Var;
                this.nc = i3;
                this.D2.y(t7(yd2Var, i2), u7(yd2Var, i3), true);
            }
        }
    }

    public final void sd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        v02 v02Var = this.z1;
        boolean z3 = false;
        if (v02Var != null) {
            int i5 = 2;
            if (this.ub) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            v02Var.b(6).c = z;
            b57 b57Var = v02Var.e[6];
            if (b57Var != null) {
                ((dw1) b57Var.b).b(z, true);
            }
            v02 v02Var2 = this.z1;
            if (this.ub) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            v02Var2.b(5).c = z2;
            b57 b57Var2 = v02Var2.e[5];
            if (b57Var2 != null) {
                ((dw1) b57Var2.b).b(z2, true);
            }
        }
        this.M3 = i3;
        this.N3 = i2;
        td();
        jo joVar = this.l3;
        if (joVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            joVar.setClickable(z3);
            ViewPropertyAnimator animate = this.l3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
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
        yr1 yr1Var;
        TLRPC.Message message;
        long j;
        pe0 pe0Var;
        float f;
        float f2;
        ps1 ps1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.r0 != null) {
            TLRPC.UserFull a2 = getMessagesController().a2(this.f.id);
            if (a2 != null && a2.phone_calls_available) {
                this.pa = !this.inPreviewMode;
                this.r0.e(0);
            } else {
                this.pa = false;
                this.r0.e(8);
            }
        }
        sr1 sr1Var = this.q1;
        float f4 = 0.0f;
        if (sr1Var != null) {
            sr1Var.setOccupyStatusBar(!z);
            sr1 sr1Var2 = this.q1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            sr1Var2.setLayoutParams(o6f.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ps1 ps1Var2 = this.b0;
        if (ps1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ps1Var2.setVisibility(i);
        }
        nrb nrbVar = this.t1;
        if (nrbVar != null) {
            if (this.s5 && !z && ((ps1Var = this.b0) == null || !ps1Var.o4)) {
                i2 = 0;
            }
            nrbVar.setVisibility(i2);
        }
        hs1 hs1Var = this.Y1;
        if (hs1Var != null) {
            ViewPropertyAnimator animate = hs1Var.animate();
            if (!this.b0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(a73.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                pe0Var = new pe0(false);
            } else {
                pe0Var = null;
            }
            aVar.setBackButtonDrawable(pe0Var);
            t7 t7Var = this.k0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            r6 r6Var = this.h0;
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
        yr1 yr1Var2 = this.B0;
        if (yr1Var2 != null) {
            int childCount = yr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                yr1Var = this.B0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = yr1Var.getChildAt(i3);
                fc7 a = hae.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!fc7.b5(message) && !a.q4()) {
                        int i4 = this.E6 - 1;
                        this.E6 = i4;
                        if (i4 <= 0) {
                            this.E6 = 0;
                            this.F6 = true;
                            oc(false);
                        } else {
                            this.z1.c(2, i4, true);
                        }
                        pk7 messagesController = getMessagesController();
                        int i1 = a.i1();
                        if (bf2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.x3(j, i1, this.m6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        yd2Var.setHighlighted(false);
                        yd2Var.C3();
                    }
                }
                i3++;
            }
            yr1Var.setItemAnimator(null);
        }
        Sc(false);
        xd();
        js1 js1Var = this.n2;
        if (js1Var != null) {
            if (!z && !this.tb) {
                z3 = true;
            } else {
                z3 = false;
            }
            js1Var.setEnabled(z3);
        }
        js1 js1Var2 = this.p2;
        if (js1Var2 != null) {
            if (!z && !this.tb) {
                z2 = true;
            } else {
                z2 = false;
            }
            js1Var2.setEnabled(z2);
        }
        mt1 mt1Var = this.N2;
        if (mt1Var != null) {
            mt1Var.setEnabled(!isInPreviewMode());
        }
        nu1 nu1Var = this.n1;
        if (nu1Var != null) {
            if (this.inBubbleMode || this.tb || this.inPreviewMode) {
                z4 = false;
            }
            nu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    public final void t5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Lc > 1000) {
            z = true;
        }
        an1 an1Var = this.Mc;
        bm.r(an1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        bm.h3(an1Var, j);
    }

    public final void t6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.t6(java.lang.Object[]):void");
    }

    public final float t7(yd2 yd2Var, float f) {
        int[] iArr = this.kc;
        yd2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.n1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void t8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, lp1 lp1Var) {
        String str4;
        hgc hgcVar;
        if (this.w5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            ko1 ko1Var = new ko1(this, (byte) 18);
            String[] strArr = qgc.N1;
            if (parentActivity == null) {
                hgcVar = null;
            } else {
                hgc hgcVar2 = new hgc(parentActivity, str, str4, inputPeer, i2, richMessage, ko1Var);
                hgcVar2.K0(z);
                hgcVar2.I1 = this;
                hgcVar2.J1 = lp1Var;
                if (getParentActivity() != null) {
                    showDialog(hgcVar2);
                }
                hgcVar = hgcVar2;
            }
            hgcVar.n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Ed(true);
            }
        }
    }

    public final void t9(TLRPC.TL_error tL_error, TLMethod_messages_editMessage tLMethod_messages_editMessage) {
        dk.c0(this.currentAccount, tL_error, this, tLMethod_messages_editMessage, new Object[0]);
    }

    public final void ta(fc7 fc7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = fc7Var.k.peer_id;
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
        bundle.putInt("message_id", fc7Var.P1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zv1(bundle));
        }
    }

    public final void tb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.tb(java.lang.CharSequence, boolean):void");
    }

    public final void tc(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= pk7.u1(this.currentAccount).n4.y2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!znc.h(this.currentAccount).p() && !pk7.u1(this.currentAccount).P3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = pk7.u1(i3).n4.E3.i;
                } else {
                    d = pk7.u1(i3).n4.F3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    j41 b0 = j41.b0(this);
                    if (z) {
                        i = 2131743279;
                    } else {
                        i = 2131751304;
                    }
                    String M0 = wi6.M0(i, null);
                    if (z) {
                        i2 = 2131743278;
                    } else {
                        i2 = 2131751303;
                    }
                    b41 I = b0.I(2131624209, M0, bm.K2(bm.R2(wi6.M0(i2, null), -1, 2, new yz(this, (byte) 22), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void td() {
        jo joVar = this.k3;
        if (joVar != null) {
            boolean z = !wi6.a0;
            int i = this.M3;
            if (i < 0) {
                joVar.c("", z, true);
            } else if (i == 0) {
                joVar.c(wi6.M0(2131747764, null), z, true);
            } else if (this.H3) {
                joVar.c(wi6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.h4 != 7 && !this.Jd.f) {
                joVar.c(wi6.a0(null, null, 2131747422, Integer.valueOf(this.N3 + 1), Integer.valueOf(this.M3)), z, true);
            } else {
                joVar.c(wi6.G(i, "SearchMessagesResultCount", wi6.E(i, ' ')), z, true);
            }
        }
    }

    public final void u5() {
        int r7 = (int) (r7(gec.c) + this.V.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        this.a0.setFadeZoneBottom(r7);
        int b = u7f.b(bm.M(36.0f) + (this.n1.getMeasuredHeight() - r7), 0, this.n1.getMeasuredHeight());
        int measuredWidth = this.n1.getMeasuredWidth();
        Rect rect = ae;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.eb, this.B0.getMeasuredWidth(), bm.M(36.0f) + ((this.B0.getMeasuredHeight() - this.fb) - r7));
    }

    public final void u6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        zv1 zv1Var;
        int i2;
        zv1 zv1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && zv1Var2.q5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    oia oiaVar = (oia) arrayList3.get(i3);
                    if (oiaVar.m == null && oiaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((oia) arrayList3.get(0)).d)) {
                    nia b = nia.b(((oia) arrayList3.get(0)).d, zv1Var2.m6, zv1Var2.G5, zv1Var2.n4, null, false, ((oia) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = zv1Var2.W6();
                    pia.B(zv1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                oia oiaVar2 = (oia) arrayList3.get(i4);
                if (oiaVar2.m != null && oiaVar2.k == null) {
                    k5 accountInstance = zv1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = oiaVar2.m;
                    HashMap hashMap = oiaVar2.n;
                    int i5 = i4;
                    pia.R(i, zv1Var2.m6, 0L, zv1Var2.i7(), accountInstance, zv1Var2.E5, zv1Var2.G5, zv1Var2.n4, zv1Var2.W6(), hashMap, botInlineResult, null, zv1Var2, z);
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
                zv1Var3.E6(((oia) arrayList4.get(0)).d, ((oia) arrayList4.get(0)).i);
                pia.W(zv1Var3.getAccountInstance(), arrayList4, zv1Var3.m6, zv1Var3.G5, zv1Var3.n4, null, zv1Var3.E5, false, true, zv1Var3.I5, null, z, i, 0, ((oia) arrayList4.get(0)).t, null, zv1Var3.W6(), 0L, false, 0L, zv1Var3.i7(), zv1Var3.z5, null, false);
                D4();
                if (i != 0) {
                    int i6 = this.i4;
                    if (i6 == -1) {
                        this.i4 = 0;
                        i6 = 0;
                    }
                    this.i4 = arrayList.size() + i6;
                    rd(true);
                }
            }
        }
    }

    public final float u7(yd2 yd2Var, float f) {
        int[] iArr = this.kc;
        yd2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.n1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void u8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, lp1 lp1Var) {
        String str4;
        if (this.w5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            qgc.M0(getParentActivity(), this, inputPeer, iArr[0], this.w5.N2, str, str4, charSequence, z, lp1Var, new ko1(this, (byte) 17)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ed(true);
            }
        }
    }

    public final void u9(TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages) {
        long j;
        xw7 f = xw7.f(this.currentAccount);
        ArrayList<Integer> arrayList = tLMethod_messages_sendScheduledMessages.id;
        long e = getUserConfig().e();
        long j2 = this.m6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(xw7.v, arrayList, valueOf, bool, bool);
    }

    public final void ua(fc7 fc7Var) {
        if (moc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                k(messageFwdHeader.saved_from_msg_id, fc7Var.i1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = fc7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", fc7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zv1(bundle));
        }
    }

    public final void ub(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.E3 = user;
        this.F3 = chat;
        if (this.l0 != null && this.Y1 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.E3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.D3 = false;
                String M0 = wi6.M0(2131745356, null);
                SpannableString spannableString = new SpannableString(ho4.x(M0, " ", str));
                spannableString.setSpan(new fs4(p0c.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.l0.setSearchFieldCaption(spannableString);
                this.Y1.getAdapter().U(null, 0, null, false, true);
                this.l0.setSearchFieldHint(null);
                this.l0.o();
                uz6 mediaDataController = getMediaDataController();
                this.J3 = "";
                mediaDataController.b2("", this.m6, this.e7, this.classGuid, 0, this.t4, false, this.E3, this.F3, true, this.G3);
            }
        }
    }

    public final void uc(boolean z) {
        if (this.S != null) {
            if (!bm.S1() && !this.w4 && this.f == null) {
                Boolean bool = this.ic;
                if (bool == null) {
                    bool = Boolean.valueOf(nf6.e(360928));
                    this.ic = bool;
                }
                if (bool.booleanValue()) {
                    this.hc = z;
                    return;
                }
            }
            int i = 4;
            if (this.h6 && hqa.c()) {
                if (z == this.hc) {
                    return;
                }
                this.hc = z;
                FrameLayout frameLayout = this.S;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.S.setVisibility(0);
                        this.S.setAlpha(0.0f);
                        this.S.setScaleX(0.3f);
                        this.S.setScaleY(0.3f);
                    }
                    this.S.animate().setListener(null).cancel();
                    this.S.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new gq1(this, (byte) 4)).start();
                return;
            }
            this.hc = z;
            FrameLayout frameLayout2 = this.S;
            if (z) {
                i = 0;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void ud() {
        c6();
        String str = this.K3;
        if (str != null) {
            this.t2.e.setText(wi6.a0(null, null, 2131749026, str));
            this.b4.setEmptyView(this.t2);
            return;
        }
        this.b4.setEmptyView(null);
        this.t2.setVisibility(8);
    }

    public final void v5() {
        int i;
        if (this.q1 != null) {
            float actionModeFactor = (1.0f - this.Kd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float V1 = bm.V1(0.95f, 1.0f, actionModeFactor);
            this.q1.setScaleX(V1);
            this.q1.setScaleY(V1);
            this.q1.setAlpha(actionModeFactor);
            sr1 sr1Var = this.q1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            sr1Var.setVisibility(i);
        }
    }

    public final void v6(View view) {
        w6(view, false);
    }

    public final void v7(boolean z) {
        int i;
        int i2;
        if (this.h4 == 7) {
            am5 a = am5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.L3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            zl5 b = a.b(this.e4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                xw7.f(a.a).k(xw7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((fc7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        uz6 mediaDataController = getMediaDataController();
        long j = this.m6;
        long j2 = this.e7;
        int i6 = this.classGuid;
        boolean z2 = this.ub;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.b2(null, j, j2, i6, i, this.t4, false, this.E3, this.F3, true, this.G3);
        pc(false);
    }

    public final void v8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, lp1 lp1Var) {
        String str3;
        if (this.w5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            qgc.M0(getParentActivity(), this, inputPeer, iArr[0], this.w5.N2, strArr[0], str3, charSequence, z, lp1Var, new ko1(this, (byte) 22)).n0 = false;
            L5(false);
            SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ed(true);
            }
        }
    }

    public final void v9() {
        if (!p5(this.b0.getSendButton())) {
            if (getMediaController().H(this.w5)) {
                getMediaController().l(true, true, false, false);
            }
            TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = new TLMethod_messages_sendScheduledMessages();
            tLMethod_messages_sendScheduledMessages.peer = getMessagesController().l1(this.m6);
            if (this.x5 != null) {
                for (int i = 0; i < this.x5.d.size(); i++) {
                    tLMethod_messages_sendScheduledMessages.id.add(Integer.valueOf(((fc7) this.x5.d.get(i)).i1()));
                }
            } else {
                tLMethod_messages_sendScheduledMessages.id.add(Integer.valueOf(this.w5.i1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_sendScheduledMessages, new km(this, tLMethod_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean va(yd2 yd2Var, fc7 fc7Var) {
        yd2 yd2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean m1;
        fn l;
        Bitmap m;
        if (yd2Var == null) {
            int childCount = this.B0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.B0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2Var2 = (yd2) childAt;
                    if (yd2Var2.getMessageObject().U(fc7Var)) {
                        break;
                    }
                }
            }
        }
        yd2Var2 = yd2Var;
        if (fc7.V4(fc7Var.k)) {
            Db(fc7Var, true);
        }
        if (fc7.V4(fc7Var.k) && !fc7Var.J2(true) && hqa.v0 && fc7Var.B() && !qi3.B(fc7.E0(fc7Var.k)) && !fc7Var.z0 && !fc7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            uf4 fileLoader = getFileLoader();
            TLRPC.Document I0 = fc7Var.I0();
            fileLoader.getClass();
            uf4.K.b(new n13(fileLoader, I0, fc7Var, (byte) 26));
        }
        PhotoViewer.s0().U1(null, this, this.Ia);
        fc7 fc7Var2 = MediaController.y().v0;
        if (yd2Var2 != null && fc7Var2 != null && fc7.V4(fc7Var2.k)) {
            getFileLoader().f0(fc7Var2.I0(), false);
            if (fc7Var2.U(fc7Var) && (l = yd2Var2.getPhotoImage().l()) != null && this.P8 != null && this.M8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.P8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
            MediaController.y().l(true, true, false, fc7Var2.U(fc7Var));
        }
        if (this.h4 == 1 && (fc7.V4(fc7Var.k) || fc7Var.D == 1)) {
            PhotoViewer.s0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.N6.size();
            for (int i2 = 0; i2 < size; i2++) {
                fc7 fc7Var3 = (fc7) this.N6.get(i2);
                if (fc7.V4(fc7Var3.k) || fc7Var3.D == 1) {
                    arrayList.add(0, fc7Var3);
                }
            }
            m1 = PhotoViewer.s0().o1(arrayList, arrayList.indexOf(fc7Var), this.m6, 0L, c(), this.kb);
        } else {
            PhotoViewer s0 = PhotoViewer.s0();
            if (fc7Var.D != 0) {
                j = this.m6;
                j2 = this.e7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            m1 = s0.m1(fc7Var, this, j, j2, j3, this.kb);
            if (!m1 && z) {
                getFileLoader().g(fc7Var.I0());
            }
        }
        E7(false);
        MediaController.y().w0 = null;
        return m1;
    }

    public final void vb(View view, fc7 fc7Var, hf9 hf9Var, View view2, float f, float f2, vf9 vf9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        vf9 vf9Var2;
        String str;
        TLRPC.Document e;
        fc7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        rg0 rg0Var;
        d7b d7bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!U7() && fc7Var != null) {
            if (getMessagesController().y2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (vf9Var != null && vf9Var.a) {
                L5(true);
                if (view == null) {
                    rg0Var = K6(fc7Var.i1(), true);
                } else {
                    rg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (rg0Var != null) {
                        try {
                            rg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = fc7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -t8b.b(fc7Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        j41 b0 = j41.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624225, 36, bm.W2(wi6.a0(null, null, 2131744513, str2))).k(true);
                        return;
                    }
                    y8b y8bVar = a9b.v(this.currentAccount, false).B;
                    if (y8bVar != null) {
                        y8bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.m6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    wbb wbbVar = new wbb(parentActivity, i3, j2, this, fc7Var, arrayList, z6, false, 0L, this.Ia);
                    fc7Var.i1();
                    wbbVar.L1 = this;
                    wbbVar.M1 = rg0Var;
                    wbbVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -t8b.b(fc7Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    j41 b02 = j41.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624225, 36, bm.W2(wi6.a0(null, null, 2131744513, str2))).k(true);
                    return;
                }
                y8b c0 = a9b.v(this.currentAccount, false).c0(fc7Var, this, 1L, true, true, null);
                if (c0 != null && (rg0Var instanceof rg0)) {
                    if (this.Ad == null) {
                        this.Ad = new d7b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        d7bVar = null;
                    } else {
                        ViewParent parent = this.Ad.getParent();
                        d7b d7bVar2 = this.Ad;
                        if (parent != layoutContainer) {
                            bm.F2(d7bVar2);
                            layoutContainer.addView(this.Ad, o6f.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(d7bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Ad.bringToFront();
                        }
                        d7bVar = this.Ad;
                    }
                    d7bVar.setMessageCell((rg0) rg0Var);
                    c0.o = d7bVar;
                    d7bVar.J = false;
                    d7bVar.b(1.0f, null);
                    rg0Var.getLocationInWindow(new int[2]);
                    d7bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (rg0Var instanceof yd2) {
                        i = ((yd2) rg0Var).W;
                    } else {
                        i = 0;
                    }
                    d7bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = fc7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new lv8((e) this, 24, true).show();
            } else {
                if (fc7Var.B2() && vf9Var != null) {
                    for (int i4 = 0; i4 < fc7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = fc7Var.k.reactions.results.get(i4);
                        if (vf9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !bf2.V(chat) && !bf2.w(26, this.e)) {
                    xu2.u(null, 2131745175, j41.b0(this), 2131624007, 36);
                    return;
                }
                rf9.b(false);
                int size = fc7Var.z0().size();
                boolean T5 = fc7Var.T5(vf9Var, z2);
                int i1 = fc7Var.i1();
                long g1 = fc7Var.g1();
                kp6 kp6Var = this.Q6;
                if (kp6Var.f(g1) != null && (b = ((ac7) kp6Var.f(fc7Var.g1())).b(9)) != null) {
                    i1 = b.i1();
                }
                int i5 = i1;
                if (T5) {
                    rg0 K6 = K6(i5, true);
                    if (!hqa.t1 && K6 != null && vf9Var != null && !getUserConfig().p() && size == 1) {
                        hqa.D(true);
                        long j4 = vf9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i7).r.get(vf9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = qm.e(i7, j4);
                        }
                        if (e != null) {
                            b41 q = j41.b0(this).q(e, wi6.M0(2131752174, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (hf9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        rf9.d(this, hf9Var, K6, view2, f, f2, vf9Var, i8, i2);
                    }
                }
                if (T5 && vf9Var != null && (str = vf9Var.f) != null) {
                    bm.k2(wi6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(fc7Var.z0());
                pia sendMessagesHelper = getSendMessagesHelper();
                if (T5) {
                    vf9Var2 = vf9Var;
                } else {
                    vf9Var2 = null;
                }
                br1 br1Var = new br1(this, z4, z, i5, T5, hf9Var, f, f2, vf9Var, fc7Var);
                this.md = br1Var;
                sendMessagesHelper.r0(fc7Var, arrayList2, vf9Var2, z2, z3, this, br1Var);
                if (z || z4) {
                    dd(fc7Var, true);
                    this.md.run();
                }
                if (!z4) {
                    bm.h3(this.md, 50L);
                }
            }
        }
    }

    public final void vc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131752632, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752633, null);
        alertDialog$Builder.j(wi6.M0(2131745913, null), new km1(this, (byte) 4));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        showDialog(deVar);
    }

    public final void vd() {
        boolean z;
        if (this.z1 == null) {
            return;
        }
        if ((!getMediaDataController().Z0.isEmpty() && this.I3 && !this.H3) || (this.h4 == 7 && this.e4 == 2 && !this.N6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.z1.e(6, z, true);
        this.z1.e(5, z, true);
        if (z) {
            this.z1.e(1, false, true);
        } else {
            this.W7 = 0;
        }
        this.n1.invalidate();
    }

    public final in5 w4(float f, int i, int i2, boolean z) {
        long j;
        in5 in5Var = new in5(getParentActivity(), i);
        in5Var.q(true);
        in5Var.h = bm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        in5Var.d = j;
        in5Var.U = true;
        in5Var.e = true;
        in5Var.j(z);
        in5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        in5Var.v0 = bm.M(4.0f);
        in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        in5Var.l(this.M);
        FrameLayout.LayoutParams e = o6f.e(-1, 150, 55);
        nu1 nu1Var = this.n1;
        if (i2 >= 0) {
            nu1Var.addView(in5Var, i2, e);
            return in5Var;
        }
        nu1Var.addView(in5Var, e);
        return in5Var;
    }

    public final void w5() {
        boolean z;
        ks1 ks1Var;
        if (this.Ha != null) {
            return;
        }
        int i = 0;
        if (this.Jd.e >= 1.0f && ((ks1Var = this.G1) == null || ks1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        lya lyaVar = this.n1.M;
        if (!z) {
            i = 4;
        }
        lyaVar.setVisibility(i);
    }

    public final void w6(View view, boolean z) {
        boolean z2;
        Ob(view);
        if (view != this.z1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x6(z, z2, 0.2f);
    }

    public final void w7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.w7():void");
    }

    public final void w8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (bf2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.v8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ia, getParentActivity());
                String M0 = wi6.M0(2131743319, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131743320, null);
                alertDialog$Builder.j(wi6.M0(2131743321, null), new km1(this, (byte) 24));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
            } else if (!this.W4.isEmpty()) {
                pk7.u1(this.currentAccount).Z3.edit().putInt("pin_" + this.m6, ((Integer) this.W4.get(0)).intValue()).commit();
                ld(0, true);
            }
        }
    }

    public final void w9(ac7 ac7Var, fc7 fc7Var, int i, int i2) {
        if (ac7Var != null) {
            ArrayList arrayList = ac7Var.d;
            if (!arrayList.isEmpty()) {
                pia.B(this.currentAccount).t((fc7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        pia.B(this.currentAccount).t(fc7Var, this, i, i2);
    }

    public final void wa(boolean z) {
        tr5 tr5Var;
        int i;
        if (getParentActivity() != null && (tr5Var = this.parentLayout) != null && tr5Var.getLastFragment() == this && !this.W4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            zv1 zv1Var = new zv1(bundle);
            zv1Var.W4 = new ArrayList(this.W4);
            zv1Var.Y4 = new HashMap(this.Y4);
            int size = this.W4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.W4.get(i2);
                fc7 fc7Var = (fc7) this.Y4.get(num);
                fc7 fc7Var2 = (fc7) this.H6[0].get(num.intValue());
                if (fc7Var == null) {
                    fc7Var = fc7Var2;
                } else if (fc7Var2 != null) {
                    fc7Var.z0 = fc7Var2.z0;
                    fc7Var.y0 = fc7Var2.y0;
                }
                if (fc7Var != null) {
                    zv1Var.Y4.put(num, fc7Var);
                    zv1Var.md();
                }
            }
            zv1Var.e5 = this.e5;
            if (this.y4) {
                i = this.W4.size();
            } else {
                i = this.f5;
            }
            zv1Var.f5 = i;
            zv1Var.h5 = this.h5;
            zv1Var.v8 = this.v8;
            zv1Var.u8 = this.u8;
            zv1Var.r9 = new qt1(this, zv1Var);
            if (z) {
                presentFragmentAsPreview(zv1Var);
                o5();
                return;
            }
            presentFragment(zv1Var, false);
        }
    }

    public final void wb() {
        b57[] b57VarArr;
        dw1 dw1Var;
        cw1 cw1Var;
        lya lyaVar;
        lw1[] lw1VarArr;
        xv1 xv1Var = this.Ia;
        if (xv1Var != null) {
            xv1Var.s();
        }
        mr1 mr1Var = this.E;
        if (mr1Var != null) {
            mr1Var.d();
        }
        mr1 mr1Var2 = this.y;
        if (mr1Var2 != null) {
            mr1Var2.d();
        }
        mr1 mr1Var3 = this.x;
        if (mr1Var3 != null) {
            mr1Var3.d();
        }
        mr1 mr1Var4 = this.F;
        if (mr1Var4 != null) {
            mr1Var4.d();
        }
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            ps1Var.updateColors();
        }
        l51 l51Var = this.Z1;
        if (l51Var != null) {
            l51Var.N();
        }
        yr1 yr1Var = this.B0;
        if (yr1Var != null) {
            int childCount = yr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.B0.getChildAt(i);
                if (childAt instanceof yd2) {
                    ((yd2) childAt).B0(0);
                } else if (childAt instanceof im1) {
                    ((im1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.k9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.k9.getContentView();
            int themedColor = getThemedColor(p0c.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        uo8 uo8Var = this.P2;
        if (uo8Var != null) {
            uo8Var.d();
        }
        qs1 qs1Var = this.c0;
        if (qs1Var != null && qs1Var.getEditView() != null) {
            for (lw1 lw1Var : this.c0.getEditView().a) {
                if (lw1Var != null) {
                    lw1Var.d();
                }
            }
        }
        t7 t7Var = this.k0;
        if (t7Var != null) {
            t7Var.V();
        }
        js1 js1Var = this.n2;
        if (js1Var != null) {
            js1Var.updateColors();
        }
        sr1 sr1Var = this.q1;
        if (sr1Var != null) {
            sr1Var.updateColors();
        }
        nu1 nu1Var = this.n1;
        if (nu1Var != null && (lyaVar = nu1Var.M) != null) {
            lyaVar.invalidate();
        }
        w02 w02Var = this.c1;
        if (w02Var != null) {
            qm0 qm0Var = w02Var.s;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            p0c.v0(null, p0c.X5, false);
            w02Var.invalidate();
        }
        nrb nrbVar = this.t1;
        if (nrbVar != null) {
            nrbVar.updateColors();
        }
        sr1 sr1Var2 = this.q1;
        if (sr1Var2 != null && sr1Var2.getTimeItem() != null) {
            this.q1.getTimeItem().invalidate();
        }
        zb2 zb2Var = this.V;
        if (zb2Var != null) {
            zb2Var.updateColors();
        }
        v02 v02Var = this.z1;
        if (v02Var != null) {
            for (b57 b57Var : v02Var.e) {
                if (b57Var != null && (cw1Var = (dw1Var = (dw1) b57Var.b).b) != null) {
                    cw1Var.updateColors();
                    dw1Var.invalidate();
                }
            }
        }
        ts1 ts1Var = this.e1;
        if (ts1Var != null) {
            ts1Var.updateColors();
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
        this.n1.invalidate();
        Iterator it2 = this.G.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void wc() {
        String str;
        if (this.Kc != null) {
            return;
        }
        if (this.G5 != null) {
            str = getMessagesController().c1(this.G5.V1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131743288, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0(null, null, 2131743289, str));
        alertDialog$Builder.j(wi6.M0(2131751291, null), new km1(this, (byte) 15));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new km1(this, (byte) 16));
        deVar.setOnDismissListener(new nm1(this, (byte) 7));
        this.Kc = alertDialog$Builder.o();
    }

    public final void wd(String str) {
        if (this.h4 == 7 && !TextUtils.equals(this.K3, str)) {
            c6();
            pc(true);
            this.K3 = str;
            this.J3 = str;
            c5(false);
            I5(true);
            this.g7 = 0L;
            this.D7 = false;
            am5.a(this.currentAccount).b(this.e4).a();
            this.c4.f();
            this.b4.requestLayout();
            if (this.b4.getLayoutManager() != null) {
                this.b4.getLayoutManager().m0(0);
            }
            ud();
            this.t2.e(true, true);
            M6();
        }
    }

    public final void x4(fc7 fc7Var, Integer num) {
        fc7 fc7Var2 = fc7Var.C;
        if (fc7Var2 != null) {
            int i1 = fc7Var2.i1();
            SparseArray sparseArray = this.J6;
            ArrayList arrayList = (ArrayList) sparseArray.get(i1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(i1, arrayList);
            }
            int i12 = fc7Var.i1();
            if (!arrayList.contains(Integer.valueOf(i12))) {
                arrayList.add(Integer.valueOf(i12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void x5() {
        float f;
        ry1 ry1Var;
        float inputBubbleHeight = this.V.getInputBubbleHeight() + bm.M(15.0f) + r7(gec.c) + this.w.d();
        ps1 ps1Var = this.b0;
        if (ps1Var != null && (ry1Var = ps1Var.n0) != null) {
            ry1Var.setTranslationY(-inputBubbleHeight);
        }
        hs1 hs1Var = this.Y1;
        if (hs1Var != null) {
            if (hs1Var.g()) {
                f = bm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            hs1Var.setTranslationY(f);
        }
    }

    public final void x6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        v02 v02Var;
        yd2 yd2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.d9;
        if (view instanceof yd2) {
            yd2 yd2Var2 = (yd2) view;
            yd2Var2.setInvalidatesParent(z3);
            if (z3) {
                hb(yd2Var2);
            }
        }
        this.n1.invalidate();
        this.B0.invalidate();
        AnimatorSet animatorSet = this.j9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.j9.cancel();
        }
        this.j9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.b9, f);
        float f2 = 1.0f;
        if (z3) {
            this.e9 = 1.0f;
            this.f9 = 0.0f;
            ValueAnimator valueAnimator = this.ld;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                g5a.d(new um1(this, (byte) 1));
            }
        } else {
            float f3 = this.b9;
            this.f9 = f3 / max;
            this.c9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new un1(this, max, (byte) 0));
        if ((!z3 || z2) && (v02Var = this.z1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(v02Var, property, f2));
        }
        this.j9.playTogether(arrayList);
        this.j9.setInterpolator(a73.h);
        this.j9.setDuration(320L);
        View view2 = this.d9;
        if (view2 instanceof yd2) {
            yd2Var = (yd2) view2;
        } else {
            yd2Var = null;
        }
        this.j9.addListener(new nx(this, z3, yd2Var, (byte) 1));
        if (this.d9 != null && this.e9 <= 0.0f) {
            Ob(null);
        }
        this.j9.start();
    }

    public final boolean x7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.p6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    fc7 fc7Var = (fc7) sparseArrayArr[i].valueAt(i2);
                    if (fc7Var != null && (message = fc7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void x8() {
        if (this.b2.getTag() != null && ((Integer) this.b2.getTag()).intValue() == 5) {
            if (!this.fd) {
                this.fd = true;
                pk7 messagesController = getMessagesController();
                long j = this.m6;
                um1 um1Var = new um1(this, (byte) 2);
                messagesController.getClass();
                TLMethod_messages_reportNotSpam tLMethod_messages_reportNotSpam = new TLMethod_messages_reportNotSpam();
                TLRPC.InputPeer l1 = messagesController.l1(j);
                tLMethod_messages_reportNotSpam.peer = l1;
                if (l1 instanceof TLRPC.TL_inputPeerEmpty) {
                    um1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tLMethod_messages_reportNotSpam, new ig7(messagesController, j, um1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.c2) {
            getMessagesController().b(0, 0, this.m6);
            h6();
            this.O3.j(23, this.m6, null);
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
            edit.putBoolean("dialog_bar_archived" + this.m6, false);
            edit.putBoolean("dialog_bar_block" + this.m6, false);
            edit.putBoolean("dialog_bar_report" + this.m6, false);
            edit.commit();
            Ed(false);
            vy7 notificationsController = getNotificationsController();
            long j2 = this.m6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = vy7.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().J1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().T.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.b2.getTag() != null && ((Integer) this.b2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.u8;
            if (chatFull != null && chatFull.participants != null) {
                kp6 kp6Var = new kp6();
                while (true) {
                    int size = this.u8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.u8;
                    if (i < size) {
                        kp6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        k06 k06Var = new k06(getParentActivity(), this.currentAccount, kp6Var, this.u8.id, this, this.Ia);
                        k06Var.b2 = new km1(this, (byte) 21);
                        k06Var.show();
                        return;
                    }
                }
            }
        } else if (this.b2.getTag() != null) {
            Ub(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            qw2 qw2Var = new qw2(bundle);
            qw2Var.P = new km1(this, (byte) 22);
            presentFragment(qw2Var);
        }
    }

    public final void x9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            kp6 kp6Var = new kp6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new fc7(this.currentAccount, tL_message, false, false));
            kp6Var.k(qi3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().Q1().k.c(kp6Var, new ek1(kp6Var, pVar, (byte) 15), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void xa(long j) {
        int i;
        boolean z;
        g4a g4aVar;
        if (j != d7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            jb();
            this.y5 = null;
            this.N7 = 0;
            this.G7 = -1;
            this.D7 = false;
            this.E7 = true;
            this.A6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.h4 = i;
            this.t4 = j;
            if (i == 3) {
                h4a H1 = getMessagesController().H1();
                long c = c();
                ArrayList arrayList = H1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        g4aVar = (g4a) arrayList.get(i2);
                        if (g4aVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        g4aVar = null;
                        break;
                    }
                }
                if (g4aVar != null && !g4aVar.i) {
                    H1.f(c, null);
                }
            }
            M6();
            Bd(true);
            sr1 sr1Var = this.q1;
            if (sr1Var != null) {
                sr1Var.n(true);
                this.q1.b();
            }
            ldc ldcVar = this.o0;
            if (ldcVar != null) {
                ldcVar.setCurrentTopic(j);
                ldc ldcVar2 = this.o0;
                if (this.k0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                ldcVar2.setMenuAvailable(z);
            }
            Ed(true);
            Sc(true);
            C7(true);
            B7(true);
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.N0(false);
                this.b0.x2(true);
            }
            G4(true, true);
            qv1 qv1Var = this.yd;
            if (qv1Var != null && this.actionBar.o0) {
                qv1Var.k(null);
            }
        }
    }

    public final void xb(TLRPC.Document document) {
        String W;
        if (document == null || (W = fc7.W(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = W.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        nia b = nia.b(W, this.m6, this.G5, this.n4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = W6();
        pia.B(this.currentAccount).q0(b);
        D4();
    }

    public final void xc(View view, CharSequence charSequence, boolean z) {
        in5 in5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((in5Var = this.C2) != null && in5Var.W)) {
                this.C2.u(bm.W2(wi6.a0("SlowModeHint", null, 2131744866, charSequence)));
                if (z) {
                    this.C2.z(view, true);
                }
            }
        }
    }

    public final void xd() {
        ps1 ps1Var;
        if (this.U != null) {
            this.I0.setBackground(null);
            this.I0.setOnClickListener(null);
            boolean z = true;
            if (this.h4 == 3 && d7() == 2666000) {
                this.I0.setText(wi6.M0(2131753868, null));
                this.U.setVisibility(0);
                this.Y1.setVisibility(8);
                this.Y1.setTag(null);
                fd();
                nrb nrbVar = this.t1;
                if (nrbVar != null) {
                    nrbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !bf2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!bf2.p(chat2) && !bf2.u(chat2) && !bf2.s(chat2) && !bf2.v(chat2) && !bf2.l(chat2) && !bf2.o(chat2) && !bf2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!bf2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (bf2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = p0c.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.R0 = mutate;
                                    this.O0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
                                    jp2 jp2Var = new jp2(null, mutate, bm.M(-6.0f), bm.M(-6.0f));
                                    int M = bm.M(14.0f);
                                    int M2 = bm.M(14.0f);
                                    jp2Var.e = M;
                                    jp2Var.f = M2;
                                    int M3 = bm.M(14.0f);
                                    int M4 = bm.M(14.0f);
                                    jp2Var.h = M3;
                                    jp2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(wi6.M0(2131753568, null)));
                                    spannableStringBuilder.setSpan(new fs4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(jp2Var, 1), 0, 1, 33);
                                    TextView textView = this.I0;
                                    int i2 = p0c.c6;
                                    r1c.R(textView, p0c.e0(0, p0c.v0(null, i2, false)), null, r1c.M(i2), null);
                                    this.I0.setText(spannableStringBuilder);
                                    this.I0.setOnClickListener(new qm1(this, (byte) 1));
                                } else {
                                    this.I0.setText(wi6.M0(2131749223, null));
                                }
                            } else {
                                boolean F1 = bm.F1(chat4.banned_rights);
                                TextView textView2 = this.I0;
                                if (F1) {
                                    textView2.setText(wi6.M0(2131745181, null));
                                } else {
                                    textView2.setText(wi6.a0("SendMessageRestricted", null, 2131745182, wi6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.U.setVisibility(0);
                            this.Y1.setVisibility(8);
                            this.Y1.setTag(null);
                            fd();
                            nrb nrbVar2 = this.t1;
                            if (nrbVar2 != null) {
                                nrbVar2.f();
                            }
                        }
                    }
                }
                T5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.o1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.I0.setText(wi6.M0(2131751085, null));
                        this.U.setVisibility(0);
                        this.b0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        nu9.r("AwaitingEncryption", null, 2131753743, new Object[]{o40.l(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.I0);
                        this.U.setVisibility(0);
                        this.b0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.I0.setText(wi6.M0(2131751084, null));
                        this.U.setVisibility(0);
                        this.b0.setVisibility(4);
                        this.b0.setFieldText("");
                        getMediaDataController().G(this.m6, this.t4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.U.setVisibility(4);
                            if (!this.inPreviewMode && !this.tb && this.h4 != 3) {
                                this.b0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    h5();
                    Q4(false);
                } else {
                    this.U.setVisibility(4);
                    if (this.t1 != null && (ps1Var = this.b0) != null && ps1Var.L0()) {
                        this.t1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.U.setVisibility(4);
            }
            if (z) {
                this.b0.N0(false);
                if (getParentActivity() != null) {
                    bm.x1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ga();
            return;
        }
        boolean z2 = true;
        int i4 = 4;
        int i5 = 0;
        if (i == 1) {
            View view = this.W;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.W;
                if (f > 0.0f) {
                    i4 = 0;
                }
                view2.setVisibility(i4);
            }
        } else if (i == 2) {
            ga();
            D5();
            kr8 kr8Var = this.Qd;
            if (kr8Var != null) {
                kr8Var.setAnimatedVisibility(this.Hd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                mn0 mn0Var = this.Id;
                float f3 = 1.0f - mn0Var.e;
                this.c1.setAlpha(f3);
                w02 w02Var = this.c1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                w02Var.setVisibility(i3);
                float f4 = 1.0f - mn0Var.e;
                kec kecVar = this.h2;
                if (kecVar != null) {
                    kecVar.setAlpha(f4);
                    kec kecVar2 = this.h2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    kecVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                kd kdVar = this.a4;
                mn0 mn0Var2 = this.Jd;
                if (kdVar != null) {
                    float f5 = mn0Var2.e;
                    kdVar.setAlpha(f5);
                    kd kdVar2 = this.a4;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    kdVar2.setVisibility(i6);
                }
                if (mn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                j02 j02Var = this.a0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                j02Var.setVisibility(i2);
                w5();
                if (mn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                yr1 yr1Var = this.B0;
                if (z2) {
                    i4 = 0;
                }
                yr1Var.setVisibility(i4);
                D5();
                G5();
                F5();
                this.glassEngine.g();
            } else if (i == 5) {
                v5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                A5();
            }
        }
    }

    public final void y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.y4():void");
    }

    public final void y5() {
        float d;
        boolean z;
        if (this.B0 != null) {
            if (this.tb && this.Ha == null) {
                d = bm.n;
            } else {
                d = this.w.d() + r7(gec.c) + bm.M(16.0f) + this.fb + this.Dd;
            }
            int i = (int) this.T9;
            kec kecVar = this.h2;
            if (kecVar != null) {
                kecVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            vx9 vx9Var = this.A0;
            if (!this.B0.W1 && this.Ib == 0) {
                z = true;
            } else {
                z = false;
            }
            yr1 yr1Var = (yr1) vx9Var.b;
            int i2 = (int) d;
            int paddingTop = yr1Var.getPaddingTop();
            int paddingBottom = yr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = yr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = yr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        bm.K(yr1Var, new be(vx9Var, i3, (byte) 27));
                    }
                }
                yr1Var.setPadding(yr1Var.getPaddingLeft(), i, yr1Var.getPaddingRight(), i2);
            }
            s02 s02Var = this.d4;
            if (s02Var != null) {
                RectF rectF = s02Var.b;
                rectF.set(r7(gec.b), i - this.J, 0.0f, d - this.fb);
                s02Var.c.set(rectF.left, rectF.top, s02Var.getMeasuredWidth() - rectF.right, s02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void y6(Runnable runnable) {
        xw7.f(this.currentAccount).d(runnable);
    }

    public final boolean y7() {
        ou1 ou1Var = this.y9;
        if (ou1Var != null && ou1Var.w()) {
            return true;
        }
        return false;
    }

    public final void y8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        zv1 zv1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic g;
        if (num.intValue() != c()) {
            this.xd = false;
            cn1 cn1Var = this.Rc;
            if (cn1Var != null) {
                bm.r(cn1Var);
                this.Rc.run();
                this.Rc = null;
            }
            jw1 jw1Var = this.Uc;
            if (jw1Var != null && num.intValue() == 0) {
                jw1Var.b(0, 0L);
            }
            kec kecVar = this.h2;
            long intValue = num.intValue();
            ArrayList m = pk7.u1(kecVar.e).j4.m(-kecVar.f);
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
            if (message == null && tL_forumTopic != null && (g = getMessagesController().j4.g(-a(), tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.ac = SystemClock.uptimeMillis();
                this.I7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    mb(c());
                } else if (c() == 0) {
                    mb(num.intValue());
                } else {
                    this.G7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                jb();
                this.y5 = null;
                this.N7 = 0;
                this.D7 = false;
                this.E7 = true;
                this.b8 = true;
                this.c8 = 0;
                this.e8 = null;
                this.A6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new fc7(getCurrentAccount(), message, false, false));
                    zv1Var = this;
                    zv1Var.Qb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    zv1Var = this;
                    zv1Var.s4 = null;
                    zv1Var.q4 = null;
                    zv1Var.n4 = null;
                    zv1Var.G5 = null;
                    zv1Var.B4 = 0;
                    zv1Var.C4 = 0;
                    zv1Var.D4 = 0;
                    zv1Var.t4 = 0L;
                    zv1Var.u4 = 0;
                    zv1Var.v4 = null;
                    zv1Var.y4 = false;
                    zv1Var.w4 = false;
                }
                iu1 iu1Var = zv1Var.E0;
                if (iu1Var != null) {
                    if (iu1Var.J >= 0 && !iu1Var.I()) {
                        iu1 iu1Var2 = zv1Var.E0;
                        iu1Var2.s(iu1Var2.J);
                    } else {
                        iu1 iu1Var3 = zv1Var.E0;
                        if (iu1Var3.J < 0 && iu1Var3.I()) {
                            zv1Var.E0.i(0);
                        }
                    }
                    zv1Var.E0.O();
                }
                zv1Var.M6();
                zv1Var.Bd(true);
                zv1Var.q1.n(true);
                if (tL_forumTopic2 != null) {
                    zv1Var.Hd();
                } else {
                    zv1Var.q1.b();
                }
                zv1Var.h2.setCurrentTopic(zv1Var.c());
                zv1Var.Ed(true);
                zv1Var.Sc(true);
                zv1Var.getMessagesController().a5(-zv1Var.a(), zv1Var.c());
                zv1Var.Ya();
                zv1Var.C7(true);
                zv1Var.B7(true);
                zv1Var.G4(true, true);
                if (zv1Var.b0 != null) {
                    if (!moc.w(zv1Var.f)) {
                        zv1Var.b0.N0(false);
                    }
                    zv1Var.b0.x2(true);
                }
                if (tL_forumTopic2 != null) {
                    zv1Var.getMessagesController().j4.l(zv1Var.m6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                zv1Var.B1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                zv1Var.C1 = i2;
                zv1Var.od(false);
                zv1Var.nd(false);
                zv1Var.Fd();
                qv1 qv1Var = zv1Var.yd;
                if (qv1Var != null && zv1Var.actionBar.o0) {
                    qv1Var.k(null);
                }
                if (moc.w(zv1Var.f)) {
                    zv1Var.getMediaDataController().M0(dn7.a(zv1Var.m6, num.intValue()), true);
                }
            }
        }
    }

    public final void y9() {
        pk7 messagesController = getMessagesController();
        long j = this.m6;
        long j2 = this.e7;
        int i = this.classGuid;
        int i2 = this.h4;
        long j3 = this.t4;
        int i3 = this.D4;
        int i4 = this.o6;
        this.o6 = i4 + 1;
        messagesController.i3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.y4);
    }

    public final void ya(int i, boolean z) {
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && tr5Var.getLastFragment() == this) {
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
            if (this.y4) {
                ps4.a(zv1Var, dn7.a(a(), c()));
            }
            zv1Var.r9 = new tr1(this);
            presentFragment(zv1Var, false);
        }
    }

    public final void yb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        hs1 hs1Var = this.Y1;
        if (hs1Var == null) {
            return;
        }
        TLRPC.User user = hs1Var.getAdapter().x0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.Y1.getAdapter().x0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.m6;
        fc7 fc7Var = this.G5;
        fc7 fc7Var2 = this.n4;
        pia.R(i, j3, j, i7(), accountInstance, this.E5, fc7Var, fc7Var2, W6(), hashMap, botInlineResult, null, this, z);
        this.b0.setFieldText("");
        B7(false);
        getMediaDataController().x0(j2, false);
    }

    public final void yc(te7 te7Var) {
        if (this.I5 == null) {
            return;
        }
        new se7(getParentActivity(), this.currentAccount, this.m6, te7Var, this, getResourceProvider(), 0, new lm1(this, (byte) 8)).show();
    }

    public final void yd() {
        boolean z;
        int i;
        int i2;
        xb7 xb7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.p6;
        if (i3 == 0) {
            ArrayList<fc7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    fc7 fc7Var = (fc7) sparseArrayArr[i4].valueAt(i5);
                    if (fc7Var.F2()) {
                        ac7 s7 = s7(fc7Var);
                        if (s7 != null) {
                            xb7Var = s7.e(fc7Var);
                        } else {
                            xb7Var = null;
                        }
                        if (xb7Var != null) {
                            if (!xb7Var.h) {
                            }
                        }
                    }
                    arrayList.add(fc7Var);
                }
            }
            gt1 gt1Var = this.bc;
            if (gt1Var != null) {
                gt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.bc.getSelectedReactions().isEmpty();
                z = !isEmpty;
                gt1 gt1Var2 = this.bc;
                if (isEmpty) {
                    i2 = 2131745462;
                } else {
                    i2 = 2131745461;
                }
                gt1Var2.setHint(wi6.M0(i2, null));
                bm.h3(new yz(this, (byte) 4), 120L);
            } else {
                z = !hf9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.t(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231910;
                } else {
                    i = 2131231912;
                }
                fd9 fd9Var = i6.y;
                if (fd9Var != null && i6.E != i) {
                    i6.E = i;
                    bm.P3(fd9Var, i);
                }
            }
        }
        if (this.Ca != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((fc7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((fc7) sparseArray2.valueAt(i8));
            }
            this.Ca.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final boolean z() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void z4(fc7 fc7Var, fc7 fc7Var2) {
        long H1 = fc7Var.H1();
        if (H1 != 0) {
            kp6 kp6Var = this.P6;
            ArrayList arrayList = (ArrayList) kp6Var.f(H1);
            if (arrayList == null) {
                arrayList = ho4.s(kp6Var, H1);
            }
            arrayList.add(fc7Var);
            if (fc7Var2 != null) {
                arrayList.remove(fc7Var2);
            }
        }
    }

    public final void z5() {
        FrameLayout frameLayout = this.g1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.V.getInputBubbleHeight() + c + bm.M(9.0f)) * (-0.5f));
        }
    }

    public final void z6(Canvas canvas) {
        float f;
        t7 n7 = n7();
        if (n7 == null) {
            return;
        }
        View view = (View) n7.getParent();
        float x = this.actionBar.getX();
        ldc ldcVar = this.o0;
        if (ldcVar != null) {
            f = ldcVar.getProgress() * this.o0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (n7.getX() + (view.getX() + (x - f))) - this.o0.getX();
        float y = (n7.getY() + (view.getY() + this.actionBar.getY())) - this.o0.getY();
        Paint paint = this.Zb;
        if (paint == null) {
            paint = new Paint(1);
            this.Zb = paint;
        }
        paint.setColor(p0c.p1(this.o0.getProgress(), getThemedColor(p0c.X5)));
        canvas.drawCircle((n7.getWidth() / 2.0f) + x2, (n7.getHeight() / 2.0f) + y, bm.M(23.0f), this.Zb);
        canvas.save();
        canvas.translate(x2, y);
        n7.draw(canvas);
        canvas.restore();
    }

    public final void z7() {
        zw3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.C()) {
                this.Md.s(5, false, true);
                this.actionBar.B();
            } else {
                return;
            }
        }
        this.t6 = 0;
        this.w6 = 0;
        this.u6 = 0;
        this.y6 = 0;
        this.z6 = 0;
        this.x6 = 0;
        ps1 ps1Var = this.b0;
        if (ps1Var != null && (editField = ps1Var.getEditField()) != null) {
            if (this.b0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        ou1 ou1Var = this.y9;
        if (ou1Var != null) {
            ou1Var.e(true);
            SparseArray sparseArray = this.y9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        st1 st1Var = this.I9;
        if (st1Var != null) {
            bm.r(st1Var.I);
            st1Var.a();
        }
        ps1 ps1Var2 = this.b0;
        if (ps1Var2 != null) {
            ps1Var2.b0 = false;
        }
        this.J9 = false;
        if (this.bc != null) {
            H7();
        }
    }

    public final void z8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.ac = SystemClock.uptimeMillis();
            this.I7 = bool.booleanValue();
            if (l.longValue() == 0) {
                mb(c());
            } else if (c() == 0) {
                mb(l.longValue());
            } else {
                this.G7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            jb();
            this.y5 = null;
            this.N7 = 0;
            this.D7 = false;
            this.E7 = true;
            this.b8 = true;
            this.c8 = 0;
            this.e8 = null;
            this.A6.clear();
            this.t4 = l.longValue();
            TLRPC.TL_forumTopic g = getMessagesController().j4.g(-a(), l.longValue());
            if (l.longValue() != 0 && g != null) {
                int i3 = g.read_inbox_max_id;
                this.B4 = i3;
                this.C4 = g.read_outbox_max_id;
                this.D4 = Math.max(1, i3);
                getMessagesController().j4.l(this.m6, qi3.n(g.from_id));
            } else {
                this.s4 = null;
                this.q4 = null;
                this.n4 = null;
                this.G5 = null;
                this.B4 = 0;
                this.C4 = 0;
                this.D4 = 0;
                this.t4 = 0L;
                this.u4 = 0;
                this.v4 = null;
                this.y4 = false;
                this.w4 = false;
            }
            M6();
            Bd(true);
            this.q1.n(true);
            this.q1.b();
            this.h2.setCurrentTopic(l.longValue());
            Ed(true);
            Sc(true);
            getMessagesController().a5(-a(), c());
            D7(true);
            B7(true);
            ps1 ps1Var = this.b0;
            if (ps1Var != null) {
                ps1Var.N0(false);
                this.b0.x2(true);
            }
            G4(true, true);
            if (g != null) {
                i = g.unread_reactions_count;
            } else {
                i = 0;
            }
            this.B1 = i;
            if (g != null) {
                i2 = g.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.C1 = i2;
            od(false);
            nd(false);
            Fd();
            qv1 qv1Var = this.yd;
            if (qv1Var != null && this.actionBar.o0) {
                qv1Var.k(null);
            }
        }
    }

    public final void z9(int i, Boolean bool, TLRPC.WebPage webPage, TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview) {
        fc7 fc7Var;
        fc7 fc7Var2;
        if (this.pc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Z5 = webPage;
            String str = tLMethod_messages_getWebPagePreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Z5 = null;
                jc7 jc7Var = this.y5;
                if (jc7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.b0.getFieldText();
                    fc7 fc7Var3 = this.G5;
                    if (fc7Var3 == this.n4) {
                        fc7Var2 = null;
                    } else {
                        fc7Var2 = fc7Var3;
                    }
                    jc7Var.e(i2, null, fieldText, fc7Var2, this.E5, this.I5);
                }
                C6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.b6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            jc7 jc7Var2 = this.y5;
            if (jc7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.b0.getFieldText();
                fc7 fc7Var4 = this.G5;
                if (fc7Var4 == this.n4) {
                    fc7Var = null;
                } else {
                    fc7Var = fc7Var4;
                }
                jc7Var2.e(i3, null, fieldText2, fc7Var, this.E5, this.I5);
            }
            ic(true, this.Z5, false);
            return;
        }
        this.Z5 = null;
        C6();
    }

    public final void za(TLRPC.Chat chat) {
        boolean z;
        in5 in5Var = this.L1;
        if (in5Var != null && in5Var.W) {
            in5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        in5 in5Var2 = this.M1;
        if (in5Var2 != null && in5Var2.W) {
            in5Var2.f(true);
            z = true;
        }
        if (z) {
            bm.h3(new ek1(this, chat, (byte) 14), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.Kd.a(true, true);
            t7 t7Var = this.k0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.h0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ht2 ht2Var = this.g0;
            if (ht2Var != null) {
                ht2Var.b(false);
            }
            t7 t7Var2 = this.l0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.q0;
            if (t7Var3 != null && this.oa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.r0;
            if (r6Var2 != null && this.pa) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.m0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.s0 = true;
            sd(0, 0, -1);
            Sc(false);
            ImageView imageView = this.i3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.j3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.l0;
        if (t7Var6 != null) {
            this.nd = true;
            this.l5 = false;
            t7Var6.G(false);
            this.nd = false;
        }
        ub(chat, null);
        ld(0, true);
    }

    public final void zb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.I5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Eb(i, arrayList, z);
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
        Eb(i, arrayList2, z);
    }

    public final void zc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.bc == null) {
            gt1 gt1Var = new gt1(this, this, getParentActivity(), this.currentAccount, this.Ia);
            this.bc = gt1Var;
            gt1Var.setPadding(bm.M(4.0f), bm.M(24.0f), bm.M(4.0f), bm.M(0.0f));
            this.bc.setDelegate(new ht1(this));
            this.bc.setTop(true);
            int i2 = 0;
            this.bc.setClipChildren(false);
            this.bc.setClipToPadding(false);
            this.bc.setVisibility(0);
            gt1 gt1Var2 = this.bc;
            if (gt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745462;
            } else {
                i = 2131745461;
            }
            gt1Var2.setHint(wi6.M0(i, null));
            this.n1.addView(this.bc, o6f.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.bc.m(null, null, true);
            this.bc.setTranslationY(-bm.M(12.0f));
            this.bc.setScaleY(0.4f);
            this.bc.setScaleX(0.4f);
            this.bc.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(a73.h).start();
            yd();
            gt1 gt1Var3 = this.bc;
            float f = this.X9;
            at1 at1Var = this.E1;
            if (at1Var != null) {
                i2 = at1Var.getCurrentHeight();
            }
            gt1Var3.setTranslationY(f + i2);
        }
    }

    public final void zd() {
        v02 v02Var;
        r6 r6Var;
        ps1 ps1Var = this.b0;
        if (ps1Var != null) {
            if (this.h4 != 1 && !this.w4 && !e8()) {
                v02Var = null;
            } else {
                v02Var = this.z1;
            }
            ps1Var.setSideButtonsForAttach(v02Var);
            boolean e8 = e8();
            if (this.Yb != e8) {
                this.Yb = e8;
                t7 t7Var = this.k0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.h0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.C()) {
                        if (this.b0.L0() && TextUtils.isEmpty(this.b0.getSlowModeTimer()) && !e8()) {
                            r6 r6Var2 = this.h0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.k0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            ht2 ht2Var = this.g0;
                            if (ht2Var != null) {
                                ht2Var.b(true);
                            }
                        } else {
                            r6 r6Var3 = this.h0;
                            if (r6Var3 != null) {
                                r6Var3.e(8);
                            }
                            t7 t7Var3 = this.k0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            ht2 ht2Var2 = this.g0;
                            if (ht2Var2 != null) {
                                ht2Var2.b(false);
                            }
                        }
                        sr1 sr1Var = this.q1;
                        if (sr1Var != null) {
                            sr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void S() {
    }

    public void ja(boolean z) {
    }
}
