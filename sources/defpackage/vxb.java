package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.View;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class vxb {
    public static int A;
    public static TextPaint A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static final int A5;
    public static final int A6;
    public static final int A7;
    public static final int A8;
    public static final int A9;
    public static final int Aa;
    public static final int Ab;
    public static final int Ac;
    public static final int Ad;
    public static final int Ae;
    public static final int Af;
    public static final int Ag;
    public static final int Ah;
    public static final int Ai;
    public static final int Aj;
    public static final int Ak;
    public static final int Al;
    public static final Paint Am;
    public static int B;
    public static TextPaint B0;
    public static int B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static final int B5;
    public static final int B6;
    public static final int B7;
    public static final int B8;
    public static final int B9;
    public static final int Ba;
    public static final int Bb;
    public static final int Bc;
    public static final int Bd;
    public static final int Be;
    public static final int Bf;
    public static final int Bg;
    public static final int Bh;
    public static final int Bi;
    public static final int Bj;
    public static final int Bk;
    public static final int Bl;
    public static final Paint Bm;
    public static TextPaint[] C0;
    public static int C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static final int C5;
    public static final int C6;
    public static final int C7;
    public static final int C8;
    public static final int C9;
    public static final int Ca;
    public static final int Cb;
    public static final int Cc;
    public static final int Cd;
    public static final int Ce;
    public static final int Cf;
    public static final int Cg;
    public static final int Ch;
    public static final int Ci;
    public static final int Cj;
    public static final int Ck;
    public static final int Cl;
    public static TextPaint D0;
    public static long D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static final int D5;
    public static final int D6;
    public static final int D7;
    public static final int D8;
    public static final int D9;
    public static final int Da;
    public static final int Db;
    public static final int Dc;
    public static final int Dd;
    public static final int De;
    public static final int Df;
    public static final int Dg;
    public static final int Dh;
    public static final int Di;
    public static final int Dj;
    public static final int Dk;
    public static final int Dl;
    public static TextPaint[] E0;
    public static boolean E1;
    public static TextPaint E2;
    public static Drawable E3;
    public static final int E5;
    public static final int E6;
    public static final int E7;
    public static final int E8;
    public static final int E9;
    public static final int Ea;
    public static final int Eb;
    public static final int Ec;
    public static final int Ed;
    public static final int Ee;
    public static final int Ef;
    public static final int Eg;
    public static final int Eh;
    public static final int Ei;
    public static final int Ej;
    public static final int Ek;
    public static final int El;
    public static final ArrayList F;
    public static TextPaint F0;
    public static ab9 F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static final int F5;
    public static final int F6;
    public static final int F7;
    public static final int F8;
    public static final int F9;
    public static final int Fa;
    public static final int Fb;
    public static final int Fc;
    public static final int Fd;
    public static final int Fe;
    public static final int Ff;
    public static final int Fg;
    public static final int Fh;
    public static final int Fi;
    public static final int Fj;
    public static final int Fk;
    public static final int Fl;
    public static final ArrayList G;
    public static TextPaint G0;
    public static ab9 G1;
    public static TextPaint G2;
    public static Drawable G3;
    public static final int G5;
    public static final int G6;
    public static final int G7;
    public static final int G8;
    public static final int G9;
    public static final int Ga;
    public static final int Gb;
    public static final int Gc;
    public static final int Gd;
    public static final int Ge;
    public static final int Gf;
    public static final int Gg;
    public static final int Gh;
    public static final int Gi;
    public static final int Gj;
    public static final int Gk;
    public static final int Gl;
    public static final HashMap H;
    public static TextPaint H0;
    public static ab9 H1;
    public static TextPaint H2;
    public static Drawable H3;
    public static final int H5;
    public static final int H6;
    public static final int H7;
    public static final int H8;
    public static final int H9;
    public static final int Ha;
    public static final int Hb;
    public static final int Hc;
    public static final int Hd;
    public static final int He;
    public static final int Hf;
    public static final int Hg;
    public static final int Hh;
    public static final int Hi;
    public static final int Hj;
    public static final int Hk;
    public static final int Hl;
    public static uxb I;
    public static TextPaint I0;
    public static ab9 I1;
    public static TextPaint I2;
    public static Drawable I3;
    public static Drawable I4;
    public static final int I5;
    public static final int I6;
    public static final int I7;
    public static final int I8;
    public static final int I9;
    public static final int Ia;
    public static final int Ib;
    public static final int Ic;
    public static final int Id;
    public static final int Ie;
    public static final int If;
    public static final int Ig;
    public static final int Ih;
    public static final int Ii;
    public static final int Ij;
    public static final int Ik;
    public static final int Il;
    public static uxb J;
    public static TextPaint J0;
    public static ab9 J1;
    public static TextPaint J2;
    public static Drawable J3;
    public static Drawable J4;
    public static final int J5;
    public static final int J6;
    public static final int J7;
    public static final int J8;
    public static final int J9;
    public static final int Ja;
    public static final int Jb;
    public static final int Jc;
    public static final int Jd;
    public static final int Je;
    public static final int Jf;
    public static final int Jg;
    public static final int Jh;
    public static final int Ji;
    public static final int Jj;
    public static final int Jk;
    public static final int Jl;
    public static uxb K;
    public static TextPaint K0;
    public static ab9 K1;
    public static TextPaint K2;
    public static Drawable K3;
    public static Drawable K4;
    public static final int K5;
    public static final int K6;
    public static final int K7;
    public static final int K8;
    public static final int K9;
    public static final int Ka;
    public static final int Kb;
    public static final int Kc;
    public static final int Kd;
    public static final int Ke;
    public static final int Kf;
    public static final int Kg;
    public static final int Kh;
    public static final int Ki;
    public static final int Kj;
    public static final int Kk;
    public static final int Kl;
    public static final uxb L;
    public static TextPaint L0;
    public static ab9 L1;
    public static TextPaint L2;
    public static Drawable L3;
    public static Drawable L4;
    public static final int L5;
    public static final int L6;
    public static final int L7;
    public static final int L8;
    public static final int L9;
    public static final int La;
    public static final int Lb;
    public static final int Lc;
    public static final int Ld;
    public static final int Le;
    public static final int Lf;
    public static final int Lg;
    public static final int Lh;
    public static final int Li;
    public static final int Lj;
    public static final int Lk;
    public static final int Ll;
    public static uxb M;
    public static TextPaint M0;
    public static ab9 M1;
    public static TextPaint M2;
    public static Drawable M3;
    public static final int M5;
    public static final int M6;
    public static final int M7;
    public static final int M8;
    public static final int M9;
    public static final int Ma;
    public static final int Mb;
    public static final int Mc;
    public static final int Md;
    public static final int Me;
    public static final int Mf;
    public static final int Mg;
    public static final int Mh;
    public static final int Mi;
    public static final int Mj;
    public static final int Mk;
    public static final int Ml;
    public static boolean N;
    public static TextPaint N0;
    public static TextPaint N1;
    public static TextPaint N2;
    public static Drawable N3;
    public static final int N5;
    public static final int N6;
    public static final int N7;
    public static final int N8;
    public static final int N9;
    public static final int Na;
    public static final int Nb;
    public static final int Nc;
    public static final int Nd;
    public static final int Ne;
    public static final int Nf;
    public static final int Ng;
    public static final int Nh;
    public static final int Ni;
    public static final int Nj;
    public static final int Nk;
    public static final int Nl;
    public static boolean O;
    public static TextPaint O0;
    public static Drawable O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static final int O5;
    public static final int O6;
    public static final int O7;
    public static final int O8;
    public static final int O9;
    public static final int Oa;
    public static final int Ob;
    public static final int Oc;
    public static final int Od;
    public static final int Oe;
    public static final int Of;
    public static final int Og;
    public static final int Oh;
    public static final int Oi;
    public static final int Oj;
    public static final int Ok;
    public static final int Ol;
    public static boolean P;
    public static Drawable P0;
    public static Drawable P1;
    public static TextPaint P2;
    public static Drawable P3;
    public static Drawable P4;
    public static final int P5;
    public static final int P6;
    public static final int P7;
    public static final int P8;
    public static final int P9;
    public static final int Pa;
    public static final int Pb;
    public static final int Pc;
    public static final int Pd;
    public static final int Pe;
    public static final int Pf;
    public static final int Pg;
    public static final int Ph;
    public static final int Pi;
    public static final int Pj;
    public static final int Pk;
    public static final int Pl;
    public static boolean Q;
    public static Drawable Q0;
    public static Paint Q1;
    public static TextPaint Q2;
    public static Drawable Q3;
    public static Drawable Q4;
    public static final int Q5;
    public static final int Q6;
    public static final int Q7;
    public static final int Q8;
    public static final int Q9;
    public static final int Qa;
    public static final int Qb;
    public static final int Qc;
    public static final int Qd;
    public static final int Qe;
    public static final int Qf;
    public static final int Qg;
    public static final int Qh;
    public static final int Qi;
    public static final int Qj;
    public static final int Qk;
    public static final int Ql;
    public static boolean R;
    public static Drawable R0;
    public static Paint R1;
    public static TextPaint R2;
    public static Drawable R3;
    public static Drawable R4;
    public static final int R5;
    public static final int R6;
    public static final int R7;
    public static final int R8;
    public static final int R9;
    public static final int Ra;
    public static final int Rb;
    public static final int Rc;
    public static final int Rd;
    public static final int Re;
    public static final int Rf;
    public static final int Rg;
    public static final int Rh;
    public static final int Ri;
    public static final int Rj;
    public static final int Rk;
    public static final int Rl;
    public static int S;
    public static Drawable S0;
    public static Paint S1;
    public static TextPaint S2;
    public static Drawable S3;
    public static Drawable S4;
    public static final int S5;
    public static final int S6;
    public static final int S7;
    public static final int S8;
    public static final int S9;
    public static final int Sa;
    public static final int Sb;
    public static final int Sc;
    public static final int Sd;
    public static final int Se;
    public static final int Sf;
    public static final int Sg;
    public static final int Sh;
    public static final int Si;
    public static final int Sj;
    public static final int Sk;
    public static final int Sl;
    public static int T;
    public static Drawable T0;
    public static Paint T1;
    public static TextPaint T2;
    public static Drawable T3;
    public static final int T5;
    public static final int T6;
    public static final int T7;
    public static final int T8;
    public static final int T9;
    public static final int Ta;
    public static final int Tb;
    public static final int Tc;
    public static final int Td;
    public static final int Te;
    public static final int Tf;
    public static final int Tg;
    public static final int Th;
    public static final int Ti;
    public static final int Tj;
    public static final int Tk;
    public static final int Tl;
    public static long U;
    public static qo7 U0;
    public static Paint U1;
    public static TextPaint U2;
    public static Drawable U3;
    public static final int U5;
    public static final int U6;
    public static final int U7;
    public static final int U8;
    public static final int U9;
    public static final int Ua;
    public static final int Ub;
    public static final int Uc;
    public static final int Ud;
    public static final int Ue;
    public static final int Uf;
    public static final int Ug;
    public static final int Uh;
    public static final int Ui;
    public static final int Uj;
    public static final int Uk;
    public static final int Ul;
    public static boolean V;
    public static Drawable V0;
    public static Paint V1;
    public static TextPaint V2;
    public static Drawable V3;
    public static Drawable V4;
    public static final int V5;
    public static final int V6;
    public static final int V7;
    public static final int V8;
    public static final int V9;
    public static final int Va;
    public static final int Vb;
    public static final int Vc;
    public static final int Vd;
    public static final int Ve;
    public static final int Vf;
    public static final int Vg;
    public static final int Vh;
    public static final int Vi;
    public static final int Vj;
    public static final int Vk;
    public static final HashMap Vl;
    public static int W;
    public static Drawable W0;
    public static Paint W1;
    public static TextPaint W2;
    public static Drawable W3;
    public static Drawable W4;
    public static final int W5;
    public static final int W6;
    public static final int W7;
    public static final int W8;
    public static final int W9;
    public static final int Wa;
    public static final int Wb;
    public static final int Wc;
    public static final int Wd;
    public static final int We;
    public static final int Wf;
    public static final int Wg;
    public static final int Wh;
    public static final int Wi;
    public static final int Wj;
    public static final int Wk;
    public static final HashMap Wl;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static x50 X4;
    public static final int X5;
    public static final int X6;
    public static final int X7;
    public static final int X8;
    public static final int X9;
    public static final int Xa;
    public static final int Xb;
    public static final int Xc;
    public static final int Xd;
    public static final int Xe;
    public static final int Xf;
    public static final int Xg;
    public static final int Xh;
    public static final int Xi;
    public static final int Xj;
    public static final int Xk;
    public static final HashMap Xl;
    public static int Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static HashMap Y4;
    public static final int Y5;
    public static final int Y6;
    public static final int Y7;
    public static final int Y8;
    public static final int Y9;
    public static final int Ya;
    public static final int Yb;
    public static final int Yc;
    public static final int Yd;
    public static final int Ye;
    public static final int Yf;
    public static final int Yg;
    public static final int Yh;
    public static final int Yi;
    public static final int Yj;
    public static final int Yk;
    public static final HashMap Yl;
    public static int Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
    public static final int Z4;
    public static final int Z5;
    public static final int Z6;
    public static final int Z7;
    public static final int Z8;
    public static final int Z9;
    public static final int Za;
    public static final int Zb;
    public static final int Zc;
    public static final int Zd;
    public static final int Ze;
    public static final int Zf;
    public static final int Zg;
    public static final int Zh;
    public static final int Zi;
    public static final int Zj;
    public static final int Zk;
    public static final int[] Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
    public static final int a5;
    public static final int a6;
    public static final int a7;
    public static final int a8;
    public static final int a9;
    public static final int aa;
    public static final int ab;
    public static final int ac;
    public static final int ad;
    public static final int ae;
    public static final int af;
    public static final int ag;
    public static final int ah;
    public static final int ai;
    public static final int aj;
    public static final int ak;
    public static final int al;
    public static final SparseIntArray am;
    public static boolean b;
    public static Drawable b0;
    public static Drawable b1;
    public static Paint b2;
    public static Drawable b3;
    public static Drawable b4;
    public static final int b5;
    public static final int b6;
    public static final int b7;
    public static final int b8;
    public static final int b9;
    public static final int ba;
    public static final int bb;
    public static final int bc;
    public static final int bd;
    public static final int be;
    public static final int bf;
    public static final int bg;
    public static final int bh;
    public static final int bi;
    public static final int bj;
    public static final int bk;
    public static final int bl;
    public static final HashSet bm;
    public static Drawable c0;
    public static Drawable c1;
    public static Paint c2;
    public static Drawable c3;
    public static Drawable c4;
    public static final int c5;
    public static final int c6;
    public static final int c7;
    public static final int c8;
    public static final int c9;
    public static final int ca;
    public static final int cb;
    public static final int cc;
    public static final int cd;
    public static final int ce;
    public static final int cf;
    public static final int cg;
    public static final int ch;
    public static final int ci;
    public static final int cj;
    public static final int ck;
    public static final int cl;
    public static SparseIntArray cm;
    public static ox6 d;
    public static int d0;
    public static s2a d1;
    public static Paint d2;
    public static Drawable d3;
    public static Drawable d4;
    public static final int d5;
    public static final int d6;
    public static final int d7;
    public static final int d8;
    public static final int d9;
    public static final int da;
    public static final int db;
    public static final int dc;
    public static final int dd;
    public static final int de;
    public static final int df;
    public static final int dg;
    public static final int dh;
    public static final int di;
    public static final int dj;
    public static final int dk;
    public static final int dl;
    public static SparseIntArray dm;
    public static SensorManager e;
    public static String e0;
    public static s2a e1;
    public static Paint e2;
    public static gy9 e3;
    public static Drawable e4;
    public static final int e5;
    public static final int e6;
    public static final int e7;
    public static final int e8;
    public static final int e9;
    public static final int ea;
    public static final int eb;
    public static final int ec;
    public static final int ed;
    public static final int ee;
    public static final int ef;
    public static final int eg;
    public static final int eh;
    public static final int ei;
    public static final int ej;
    public static final int ek;
    public static final int el;
    public static SparseIntArray em;
    public static Sensor f;
    public static boolean f0;
    public static s2a f1;
    public static Paint f2;
    public static Drawable f3;
    public static Drawable f4;
    public static final int f5;
    public static final int f6;
    public static final int f7;
    public static final int f8;
    public static final int f9;
    public static final int fa;
    public static final int fb;
    public static final int fc;
    public static final int fd;
    public static final int fe;
    public static final int ff;
    public static final int fg;
    public static final int fh;
    public static final int fi;
    public static final int fj;
    public static final int fk;
    public static final int fl;
    public static boolean fm;
    public static boolean g;
    public static boolean g0;
    public static Drawable g1;
    public static Paint g2;
    public static w97 g3;
    public static Drawable g4;
    public static final int g5;
    public static final int g6;
    public static final int g7;
    public static final int g8;
    public static final int g9;
    public static final int ga;
    public static final int gb;
    public static final int gc;
    public static final int gd;
    public static final int ge;
    public static final int gf;
    public static final int gg;
    public static final int gh;
    public static final int gi;
    public static final int gj;
    public static final int gk;
    public static final int gl;
    public static final ThreadLocal gm;
    public static Paint h0;
    public static Drawable h1;
    public static Paint h2;
    public static w97 h3;
    public static Drawable h4;
    public static final int h5;
    public static final int h6;
    public static final int h7;
    public static final int h8;
    public static final int h9;
    public static final int ha;
    public static final int hb;
    public static final int hc;
    public static final int hd;
    public static final int he;
    public static final int hf;
    public static final int hg;
    public static final int hh;
    public static final int hi;
    public static final int hj;
    public static final int hk;
    public static final int hl;
    public static final ThreadLocal hm;
    public static long i;
    public static Paint i0;
    public static Drawable i1;
    public static TextPaint i2;
    public static w97 i3;
    public static Drawable i4;
    public static final int i5;
    public static final int i6;
    public static final int i7;
    public static final int i8;
    public static final int i9;
    public static final int ia;
    public static final int ib;
    public static final int ic;
    public static final int id;
    public static final int ie;
    public static final int ig;
    public static final int ih;
    public static final int ii;
    public static final int ij;
    public static final int ik;
    public static final int il;
    public static final ThreadLocal im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static TextPaint j2;
    public static w97 j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int[] j8;
    public static final int j9;
    public static final int ja;
    public static final int jb;
    public static final int jc;
    public static final int jd;
    public static final int je;
    public static final int jf;
    public static final int jg;
    public static final int jh;
    public static final int ji;
    public static final int jj;
    public static final int jk;
    public static final int jl;
    public static final ThreadLocal jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static TextPaint k2;
    public static w97 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int[] k8;
    public static final int k9;
    public static final int ka;
    public static final int kb;
    public static final int kc;
    public static final int kd;
    public static final int ke;
    public static final int kf;
    public static final int kg;
    public static final int kh;
    public static final int ki;
    public static final int kj;
    public static final int[] kk;
    public static final int kl;
    public static final ThreadLocal km;
    public static Paint l0;
    public static Drawable l1;
    public static TextPaint l2;
    public static w97 l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int[] l8;
    public static final int l9;
    public static final int la;
    public static final int lb;
    public static final int lc;
    public static final int ld;
    public static final int le;
    public static final int lf;
    public static final int lg;
    public static final int lh;
    public static final int li;
    public static final int lj;
    public static final int lk;
    public static final int ll;
    public static q lm;
    public static Paint m0;
    public static Drawable m1;
    public static TextPaint m2;
    public static w97 m3;
    public static Drawable m4;
    public static final int m5;
    public static final int m6;
    public static final int m7;
    public static final int m8;
    public static final int m9;
    public static final int ma;
    public static final int mb;
    public static final int mc;
    public static final int md;
    public static final int me;
    public static final int mf;
    public static final int mg;
    public static final int mh;
    public static final int mi;
    public static final int mj;
    public static final int mk;
    public static final int ml;
    public static ym9 mm;
    public static Paint n0;
    public static Drawable n1;
    public static TextPaint n2;
    public static w97 n3;
    public static Drawable n4;
    public static final int n5;
    public static final int n6;
    public static final int n7;
    public static final int n8;
    public static final int n9;
    public static final int na;
    public static final int nb;
    public static final int nc;
    public static final int nd;
    public static final int ne;
    public static final int nf;
    public static final int ng;
    public static final int nh;
    public static final int ni;
    public static final int nj;
    public static final int nk;
    public static final int nl;
    public static Method nm;
    public static int o;
    public static Drawable o1;
    public static TextPaint o2;
    public static Drawable o4;
    public static final int o5;
    public static final int o6;
    public static final int o7;
    public static final int o8;
    public static final int o9;
    public static final int oa;
    public static final int ob;
    public static final int oc;
    public static final int od;
    public static final int oe;
    public static final int of;
    public static final int og;
    public static final int oh;
    public static final int oi;
    public static final int oj;
    public static final int ok;
    public static final int ol;
    public static int om;
    public static boolean p;
    public static Drawable p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static PorterDuffColorFilter p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int p8;
    public static final int p9;
    public static final int pa;
    public static final int pb;
    public static final int pc;
    public static final int pd;
    public static final int pe;
    public static final int pf;
    public static final int pg;
    public static final int ph;
    public static final int pi;
    public static final int pj;
    public static final int pk;
    public static final int pl;
    public static float[] pm;
    public static float q;
    public static Paint q0;
    public static Drawable q1;
    public static TextPaint q2;
    public static PorterDuffColorFilter q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int q8;
    public static final int q9;
    public static final int qa;
    public static final int qb;
    public static final int qc;
    public static final int qd;
    public static final int qe;
    public static final int qf;
    public static final int qg;
    public static final int qh;
    public static final int qi;
    public static final int qj;
    public static final int qk;
    public static final int[] ql;
    public static final ixb qm;
    public static int r;
    public static Paint r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static ca8 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int r8;
    public static final int r9;
    public static final int ra;
    public static final int rb;
    public static final int rc;
    public static final int rd;
    public static final int re;
    public static final int rf;
    public static final int rg;
    public static final int rh;
    public static final int ri;
    public static final int rj;
    public static final int rk;
    public static final int rl;
    public static final int[] rm;
    public static int s;
    public static Paint s0;
    public static ab9 s1;
    public static TextPaint[] s2;
    public static Drawable s3;
    public static Drawable s4;
    public static final int s5;
    public static final int s6;
    public static final int s7;
    public static final int s8;
    public static final int s9;
    public static final int sa;
    public static final int sb;
    public static final int sc;
    public static final int sd;
    public static final int se;
    public static final int sf;
    public static final int sg;
    public static final int sh;
    public static final int si;
    public static final int sj;
    public static final int sk;
    public static final int sl;
    public static WeakReference sm;
    public static int t;
    public static Paint t0;
    public static ab9 t1;
    public static TextPaint t2;
    public static Drawable t3;
    public static Drawable t4;
    public static final int t5;
    public static final int t6;
    public static final int t7;
    public static final int t8;
    public static final int t9;
    public static final int ta;
    public static final int tb;
    public static final int tc;
    public static final int td;
    public static final int te;
    public static final int tf;
    public static final int tg;
    public static final int th;
    public static final int ti;
    public static final int tj;
    public static final int tk;
    public static final int tl;
    public static Bitmap tm;
    public static int u;
    public static Paint u0;
    public static ab9 u1;
    public static TextPaint u2;
    public static Drawable u3;
    public static Drawable u4;
    public static final int u5;
    public static final int u6;
    public static final int u7;
    public static final int u8;
    public static final int u9;
    public static final int ua;
    public static final int ub;
    public static final int uc;
    public static final int ud;
    public static final int ue;
    public static final int uf;
    public static final int ug;
    public static final int uh;
    public static final int ui;
    public static final int uj;
    public static final int uk;
    public static final int ul;
    public static int[] um;
    public static int v;
    public static Paint v0;
    public static ab9 v1;
    public static TextPaint v2;
    public static Drawable v3;
    public static Drawable v4;
    public static final int v5;
    public static final int v6;
    public static final int v7;
    public static final int v8;
    public static final int v9;
    public static final int va;
    public static final int vb;
    public static final int vc;
    public static final int vd;
    public static final int ve;
    public static final int vf;
    public static final int vg;
    public static final int vh;
    public static final int vi;
    public static final int vj;
    public static final int vk;
    public static final int vl;
    public static final HashSet vm;
    public static String w;
    public static Paint w0;
    public static ab9 w1;
    public static TextPaint w2;
    public static Drawable w3;
    public static Drawable w4;
    public static final int w5;
    public static final int w6;
    public static final int w7;
    public static final int w8;
    public static final int w9;
    public static final int wa;
    public static final int wb;
    public static final int wc;
    public static final int wd;
    public static final int we;
    public static final int wf;
    public static final int wg;
    public static final int wh;
    public static final int wi;
    public static final int wj;
    public static final int wk;
    public static final int wl;
    public static int wm;
    public static double x;
    public static Paint x0;
    public static ab9 x1;
    public static TextPaint x2;
    public static Drawable x3;
    public static Drawable x4;
    public static final int x5;
    public static final int x6;
    public static final int x7;
    public static final int x8;
    public static final int x9;
    public static final int xa;
    public static final int xb;
    public static final int xc;
    public static final int xd;
    public static final int xe;
    public static final int xf;
    public static final int xg;
    public static final int xh;
    public static final int xi;
    public static final int xj;
    public static final int xk;
    public static final int xl;
    public static final Paint xm;
    public static double y;
    public static TextPaint[] y0;
    public static boolean y1;
    public static TextPaint y2;
    public static qo7 y3;
    public static Drawable y4;
    public static final int y5;
    public static final int y6;
    public static final int y7;
    public static final int y8;
    public static final int y9;
    public static final int ya;
    public static final int yb;
    public static final int yc;
    public static final int yd;
    public static final int ye;
    public static final int yf;
    public static final int yg;
    public static final int yh;
    public static final int yi;
    public static final int yj;
    public static final int yk;
    public static final int yl;
    public static final Paint ym;
    public static TextPaint[] z0;
    public static boolean z1;
    public static TextPaint z2;
    public static Drawable z3;
    public static Drawable z4;
    public static final int z5;
    public static final int z6;
    public static final int z7;
    public static final int z8;
    public static final int z9;
    public static final int za;
    public static final int zb;
    public static final int zc;
    public static final int zd;
    public static final int ze;
    public static final int zf;
    public static final int zg;
    public static final int zh;
    public static final int zi;
    public static final int zj;
    public static final int zk;
    public static final int zl;
    public static final Paint zm;
    public static final int a = hp2.o(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final pw l = new pw((byte) 11);
    public static final pw m = new pw((byte) 12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final sha X = new sha();
    public static final Drawable[] o0 = new Drawable[25];
    public static final wbb[] o3 = new wbb[6];
    public static final Drawable[] A4 = new Drawable[2];
    public static final Drawable[] B4 = new Drawable[2];
    public static final Drawable[] C4 = new Drawable[2];
    public static final Drawable[] D4 = new Drawable[2];
    public static final Drawable[] E4 = new Drawable[2];
    public static final Drawable[] F4 = new Drawable[2];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[][] O4 = (Drawable[][]) Array.newInstance(Drawable.class, 5, 2);
    public static Path[] T4 = new Path[2];
    public static Path[] U4 = new Path[3];

    static {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.<clinit>():void");
    }

    public static int A(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        int min;
        int min2;
        float[] fArr3 = pm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            pm = fArr3;
        }
        Color.colorToHSV(i10, fArr3);
        int i12 = 0;
        float f10 = fArr3[0];
        float f11 = fArr[0];
        float f12 = f10 - f11;
        if (f12 <= 0.0f) {
            f12 = -f12;
        }
        float f13 = (f10 - f11) - 360.0f;
        if (f13 <= 0.0f) {
            f13 = -f13;
        }
        if (Math.min(f12, f13) > 30.0f) {
            return i11;
        }
        float min3 = Math.min((fArr3[1] * 1.5f) / fArr[1], 1.0f);
        fArr3[0] = (fArr3[0] + fArr2[0]) - fArr[0];
        fArr3[1] = (fArr3[1] * fArr2[1]) / fArr[1];
        fArr3[2] = (((min3 * fArr2[2]) / fArr[2]) + (1.0f - min3)) * fArr3[2];
        int HSVToColor = Color.HSVToColor(Color.alpha(i10), fArr3);
        float B10 = bm.B(i10);
        float B11 = bm.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float A10 = go4.A(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * A10);
        int green = (int) (Color.green(HSVToColor) * A10);
        int blue = (int) (Color.blue(HSVToColor) * A10);
        if (red < 0) {
            min = 0;
        } else {
            min = Math.min(red, 255);
        }
        if (green < 0) {
            min2 = 0;
        } else {
            min2 = Math.min(green, 255);
        }
        if (blue >= 0) {
            i12 = Math.min(blue, 255);
        }
        return Color.argb(Color.alpha(HSVToColor), min, min2, i12);
    }

    public static uxb A0() {
        uxb uxbVar = K;
        if (uxbVar != null) {
            return uxbVar;
        }
        return L;
    }

    public static void A1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof wbb) {
            ((wbb) drawable).b(i10);
        } else if (drawable instanceof qo7) {
            ((qo7) drawable).a(i10);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof s2a) {
            ((s2a) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static void B(boolean z10) {
        if (M == null && !N) {
            if (!z10 && T > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = elapsedRealtime - U;
                U = elapsedRealtime;
                int i10 = (int) (T - j10);
                T = i10;
                if (i10 > 0) {
                    return;
                }
            }
            boolean z11 = false;
            if (z10) {
                if (k) {
                    k = false;
                    bm.r(m);
                }
                if (j) {
                    j = false;
                    bm.r(l);
                }
            }
            x();
            int q12 = q1();
            if (q12 != 0) {
                if (q12 == 2) {
                    z11 = true;
                }
                l(z11);
            }
            if (z10) {
                i = 0L;
            }
        }
    }

    public static int B0(int i10) {
        int indexOfKey = cm.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = cm.valueAt(indexOfKey);
        txb i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] N02 = N0(1);
        float[] N03 = N0(2);
        Color.colorToHSV(I.Y, N02);
        Color.colorToHSV(i11.c, N03);
        return A(N02, N03, valueAt, I.o(), valueAt);
    }

    public static void B1(int i10, Drawable drawable) {
        A1(v0(null, i10, false), drawable);
    }

    public static void C(boolean z10) {
        uxb uxbVar;
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (i11 == 0) {
                        uxbVar = K;
                    } else {
                        uxbVar = J;
                    }
                    if (uxbVar != null && wkc.h(uxbVar.F).o()) {
                        txb i12 = uxbVar.i(false);
                        TLRPC.TL_theme tL_theme = uxbVar.G;
                        if (tL_theme != null) {
                            i10 = uxbVar.F;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = wkc.t0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TL_account.getTheme gettheme = new TL_account.getTheme();
                            gettheme.document_id = tL_theme.document.id;
                            gettheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            gettheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(gettheme, new ew8(i12, uxbVar, tL_theme, (byte) 27));
                        }
                    }
                }
            }
        }
    }

    public static int C0(int i10) {
        int i11 = Zl[i10];
        if (i11 == 0) {
            int i12 = am.get(i10, -1);
            if (i12 != -1) {
                return C0(i12);
            }
            if ((i10 < kb || i10 >= rb) && i10 != x9 && i10 != H9 && i10 != y9 && i10 != Ae && i10 != Be) {
                return -65536;
            }
            return 0;
        }
        return i11;
    }

    public static void C1(Drawable drawable, int i10, boolean z10) {
        Drawable M02;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    M02 = M0(0, drawable);
                } else {
                    M02 = M0(1, drawable);
                }
                if (M02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) M02).getPaint().setColor(i10);
                } else {
                    M02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void D(SparseIntArray sparseIntArray, uxb uxbVar) {
        if (uxbVar != null && uxbVar.k0 == -1) {
            int i10 = X5;
            if (hp2.h(hp2.f(0.5f, F0(sparseIntArray, i10), F0(sparseIntArray, i10))) < 0.5d) {
                uxbVar.k0 = 1;
            } else {
                uxbVar.k0 = 0;
            }
        }
    }

    public static q D0() {
        q qVar = lm;
        if (qVar == null) {
            q qVar2 = new q();
            lm = qVar2;
            return qVar2;
        }
        return qVar;
    }

    public static void D1(tv9 tv9Var, float f10, float f11, float f12, float f13) {
        if (zs8.B(tv9Var)) {
            int numberOfLayers = tv9Var.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = tv9Var.getDrawable(i10);
                if (drawable instanceof sxb) {
                    sxb sxbVar = (sxb) drawable;
                    float[] fArr = sxbVar.b;
                    float M10 = bm.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = bm.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = bm.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    sxbVar.c = true;
                    sxbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static defpackage.mo2 E(defpackage.uxb r18, defpackage.qxb r19, android.util.SparseIntArray r20, java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, boolean r26, boolean r27, boolean r28, boolean r29, org.telegram.tgnet.TLRPC.Document r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.E(uxb, qxb, android.util.SparseIntArray, java.lang.String, java.lang.String, int, int, int, boolean, boolean, boolean, boolean, org.telegram.tgnet.TLRPC$Document, boolean):mo2");
    }

    public static int E0(int i10) {
        return v0(null, i10, true);
    }

    public static void E1(tv9 tv9Var, int i10, int i11) {
        if (zs8.B(tv9Var)) {
            int numberOfLayers = tv9Var.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = tv9Var.getDrawable(i12);
                if (drawable instanceof sxb) {
                    sxb sxbVar = (sxb) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = sxbVar.b;
                    float M10 = bm.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = bm.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    sxbVar.c = true;
                    sxbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static mo2 F(uxb uxbVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        boolean z11;
        String str2;
        boolean z12;
        float f10;
        float f11;
        if (uxbVar.T && uxbVar.Z == n) {
            z11 = true;
        } else {
            z11 = false;
        }
        txb i11 = uxbVar.i(false);
        if (i11 != null) {
            str2 = i11.o;
        } else {
            str2 = null;
        }
        if (i11 != null && i11.q) {
            z12 = true;
        } else {
            z12 = false;
        }
        qxb qxbVar = uxbVar.j0;
        if (qxbVar != null) {
            f11 = qxbVar.k;
        } else if (i11 != null) {
            f11 = i11.p;
        } else {
            f10 = uxbVar.E;
            return E(uxbVar, qxbVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
        }
        f10 = f11 * 100.0f;
        return E(uxbVar, qxbVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static int F0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        return Zl[i10];
    }

    public static boolean F1(Drawable drawable, int i10, boolean z10) {
        Drawable M02;
        boolean z11;
        boolean z12 = true;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    Drawable M03 = M0(0, drawable);
                    if (M03 instanceof ShapeDrawable) {
                        if (((ShapeDrawable) M03).getPaint().getColor() == i10) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        try {
                            ((ShapeDrawable) M03).getPaint().setColor(i10);
                        } catch (Throwable unused) {
                            return z11;
                        }
                    } else {
                        M03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                        z11 = false;
                    }
                    M02 = M0(1, drawable);
                } else {
                    M02 = M0(2, drawable);
                    z11 = false;
                }
                if (M02 instanceof ShapeDrawable) {
                    if (((ShapeDrawable) M02).getPaint().getColor() == i10 && !z11) {
                        z12 = false;
                    }
                    try {
                        ((ShapeDrawable) M02).getPaint().setColor(i10);
                        return z12;
                    } catch (Throwable unused2) {
                        return z12;
                    }
                }
                M02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            } catch (Throwable unused3) {
                return false;
            }
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            if (z10) {
                rippleDrawable.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}));
                return false;
            } else if (rippleDrawable.getNumberOfLayers() > 0) {
                Drawable drawable2 = rippleDrawable.getDrawable(0);
                if (drawable2 instanceof ShapeDrawable) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) drawable2;
                    if (shapeDrawable.getPaint().getColor() == i10) {
                        z12 = false;
                    }
                    shapeDrawable.getPaint().setColor(i10);
                    return z12;
                }
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
        return false;
    }

    public static void G(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        float f12;
        Drawable[] drawableArr;
        L();
        if (!z10 && g3 == null) {
            Resources resources = context.getResources();
            b3 = resources.getDrawable(2131232831);
            f3 = resources.getDrawable(2131231755).mutate();
            g3 = new w97(0, false, false, null);
            h3 = new w97(0, false, true, null);
            i3 = new w97(0, true, false, null);
            j3 = new w97(0, true, true, null);
            k3 = new w97(1, false, false, null);
            l3 = new w97(1, false, true, null);
            m3 = new w97(1, true, false, null);
            n3 = new w97(1, true, true, null);
            ca8 ca8Var = new ca8();
            r3 = ca8Var;
            ca8Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            r3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            r3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            r3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            r3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            r3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            r3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            s3 = resources.getDrawable(2131232101).mutate();
            t3 = resources.getDrawable(2131232101).mutate();
            u3 = resources.getDrawable(2131232101).mutate();
            v3 = resources.getDrawable(2131232101).mutate();
            z3 = resources.getDrawable(2131232101).mutate();
            B3 = resources.getDrawable(2131232101).mutate();
            w3 = resources.getDrawable(2131232187).mutate();
            x3 = resources.getDrawable(2131232187).mutate();
            A3 = resources.getDrawable(2131232188).mutate();
            C3 = resources.getDrawable(2131232188).mutate();
            y3 = new qo7();
            F3 = resources.getDrawable(2131231316).mutate();
            G3 = resources.getDrawable(2131232434).mutate();
            H3 = resources.getDrawable(2131232434).mutate();
            I3 = resources.getDrawable(2131232434).mutate();
            J3 = resources.getDrawable(2131232434).mutate();
            K3 = resources.getDrawable(2131232342).mutate();
            L3 = resources.getDrawable(2131232342).mutate();
            M3 = resources.getDrawable(2131232342).mutate();
            N3 = resources.getDrawable(2131232342).mutate();
            O3 = resources.getDrawable(2131232306).mutate();
            P3 = resources.getDrawable(2131232306).mutate();
            Q3 = resources.getDrawable(2131232306).mutate();
            R3 = resources.getDrawable(2131232306).mutate();
            T3 = resources.getDrawable(2131232306).mutate();
            S3 = resources.getDrawable(2131232306).mutate();
            U3 = resources.getDrawable(2131232434).mutate();
            V3 = resources.getDrawable(2131232342).mutate();
            D3 = resources.getDrawable(2131232434).mutate();
            E3 = resources.getDrawable(2131232342).mutate();
            W3 = resources.getDrawable(2131232051).mutate();
            X3 = resources.getDrawable(2131232051).mutate();
            Y3 = resources.getDrawable(2131232051).mutate();
            Z3 = resources.getDrawable(2131232051).mutate();
            a4 = resources.getDrawable(2131232829);
            b4 = resources.getDrawable(2131232200).mutate();
            c4 = resources.getDrawable(2131232200).mutate();
            d4 = resources.getDrawable(2131232446);
            e4 = resources.getDrawable(2131231632).mutate();
            f4 = resources.getDrawable(2131231316);
            Drawable mutate = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr2 = A4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr3 = B4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr4 = C4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr5 = D4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(2131230996).mutate();
            drawableArr3[1] = resources.getDrawable(2131230996).mutate();
            drawableArr4[1] = resources.getDrawable(2131230996).mutate();
            drawableArr5[1] = resources.getDrawable(2131230996).mutate();
            I4 = resources.getDrawable(2131230995).mutate();
            J4 = resources.getDrawable(2131230994).mutate();
            K4 = resources.getDrawable(2131230994).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = G4;
                if (i10 >= 2) {
                    break;
                }
                E4[i10] = resources.getDrawable(2131232588).mutate();
                F4[i10] = resources.getDrawable(2131232589).mutate();
                drawableArr[i10] = resources.getDrawable(2131232132).mutate();
                H4[i10] = resources.getDrawable(2131232327).mutate();
                i10++;
            }
            P4 = resources.getDrawable(2131231943).mutate();
            Q4 = resources.getDrawable(2131231943).mutate();
            R4 = resources.getDrawable(2131231941).mutate();
            S4 = resources.getDrawable(2131231941).mutate();
            g4 = resources.getDrawable(2131230896);
            h4 = resources.getDrawable(2131230901);
            i4 = resources.getDrawable(2131230900);
            p4 = resources.getDrawable(2131230899);
            r4 = resources.getDrawable(2131230898);
            q4 = resources.getDrawable(2131230895);
            s4 = resources.getDrawable(2131230902);
            t4 = resources.getDrawable(2131230897);
            u4 = resources.getDrawable(2131232539);
            v4 = resources.getDrawable(2131232263);
            w4 = resources.getDrawable(2131232264);
            x4 = resources.getDrawable(2131232069);
            y4 = resources.getDrawable(2131231232);
            z4 = resources.getDrawable(2131231233);
            j4 = resources.getDrawable(2131231243).mutate();
            L4 = resources.getDrawable(2131232477);
            k4 = resources.getDrawable(2131231093).mutate();
            l4 = resources.getDrawable(2131231092);
            m4 = resources.getDrawable(2131232444).mutate();
            n4 = resources.getDrawable(2131231757).mutate();
            o4 = resources.getDrawable(2131231138);
            int M10 = bm.M(2.0f);
            RectF rectF = new RectF();
            T4[0] = new Path();
            T4[0].moveTo(bm.M(7.0f), bm.M(3.0f));
            T4[0].lineTo(bm.M(14.0f), bm.M(3.0f));
            f10 = 14.0f;
            T4[0].lineTo(bm.M(21.0f), bm.M(10.0f));
            T4[0].lineTo(bm.M(21.0f), bm.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(bm.M(21.0f) - i11, bm.M(19.0f) - M10, bm.M(21.0f), bm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 0.0f, 90.0f, false);
            T4[0].lineTo(bm.M(6.0f), bm.M(21.0f));
            rectF.set(bm.M(5.0f), bm.M(19.0f) - M10, bm.M(5.0f) + i11, bm.M(19.0f) + M10);
            T4[0].arcTo(rectF, 90.0f, 90.0f, false);
            T4[0].lineTo(bm.M(5.0f), bm.M(4.0f));
            rectF.set(bm.M(5.0f), bm.M(3.0f), bm.M(5.0f) + i11, bm.M(3.0f) + i11);
            T4[0].arcTo(rectF, 180.0f, 90.0f, false);
            T4[0].close();
            T4[1] = new Path();
            T4[1].moveTo(bm.M(14.0f), bm.M(5.0f));
            T4[1].lineTo(bm.M(19.0f), bm.M(10.0f));
            T4[1].lineTo(bm.M(14.0f), bm.M(10.0f));
            T4[1].close();
            V4 = resources.getDrawable(2131231113).mutate();
            W4 = resources.getDrawable(2131232355).mutate();
            Drawable[][] drawableArr6 = O4;
            drawableArr6[0][0] = J(bm.M(44.0f), 2131232358);
            drawableArr6[0][1] = J(bm.M(44.0f), 2131232358);
            drawableArr6[1][0] = J(bm.M(44.0f), 2131232357);
            drawableArr6[1][1] = J(bm.M(44.0f), 2131232357);
            drawableArr6[2][0] = J(bm.M(44.0f), 2131232356);
            drawableArr6[2][1] = J(bm.M(44.0f), 2131232356);
            drawableArr6[3][0] = J(bm.M(44.0f), 2131232354);
            drawableArr6[3][1] = J(bm.M(44.0f), 2131232354);
            drawableArr6[4][0] = J(bm.M(44.0f), 2131232353);
            drawableArr6[4][1] = J(bm.M(44.0f), 2131232353);
            lp2 J10 = J(bm.M(44.0f), 2131232108);
            Drawable[] drawableArr7 = N4;
            drawableArr7[0] = J10;
            drawableArr7[1] = J(bm.M(44.0f), 2131232108);
            Drawable mutate5 = resources.getDrawable(2131232219).mutate();
            Drawable[] drawableArr8 = M4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(2131232219).mutate();
            c3 = o40.e(context, 2131231035);
            d3 = o40.e(context, 2131232755);
            gy9 gy9Var = new gy9((byte) 0);
            Paint paint = new Paint(1);
            gy9Var.b = paint;
            paint.setShadowLayer(bm.M(4.0f), 0.0f, 0.0f, 1593835520);
            e3 = gy9Var;
            Vl.clear();
            Wl.clear();
            Drawable drawable = r4;
            int i12 = Vc;
            c("drawableBotInline", drawable, i12);
            c("drawableBotWebView", s4, i12);
            c("drawableBotLock", u4, i12);
            c("drawableBotLink", p4, i12);
            c("drawable_botInvite", t4, i12);
            c("drawableGoIcon", o4, i12);
            c("drawableCommentSticker", w4, i12);
            c("drawableMsgError", d4, rd);
            c("drawableMsgIn", g3, -1);
            c("drawableMsgInSelected", h3, -1);
            c("drawableMsgInMedia", k3, -1);
            c("drawableMsgInMediaSelected", l3, -1);
            c("drawableMsgInInstant", b4, od);
            c("drawableMsgOut", i3, -1);
            c("drawableMsgOutSelected", j3, -1);
            c("drawableMsgOutMedia", m3, -1);
            c("drawableMsgOutMediaSelected", n3, -1);
            Drawable drawable2 = drawableArr4[0];
            int i13 = Gb;
            c("drawableMsgOutCallAudio", drawable2, i13);
            Drawable drawable3 = drawableArr5[0];
            int i14 = Hb;
            c("drawableMsgOutCallAudioSelected", drawable3, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", s3, ub);
            c("drawableMsgOutCheckSelected", t3, vb);
            Drawable drawable4 = u3;
            int i15 = wb;
            c("drawableMsgOutCheckRead", drawable4, i15);
            Drawable drawable5 = v3;
            int i16 = xb;
            c("drawableMsgOutCheckReadSelected", drawable5, i16);
            c("drawableMsgOutHalfCheck", w3, i15);
            c("drawableMsgOutHalfCheckSelected", x3, i16);
            c("drawableMsgOutInstant", c4, i13);
            c("drawableMsgOutMenu", Y3, Eb);
            c("drawableMsgOutMenuSelected", Z3, Fb);
            Drawable drawable6 = Q3;
            int i17 = Cb;
            c("drawableMsgOutPinned", drawable6, i17);
            Drawable drawable7 = R3;
            int i18 = Db;
            c("drawableMsgOutPinnedSelected", drawable7, i18);
            c("drawableMsgOutReplies", M3, i17);
            c("drawableMsgOutReplies", N3, i18);
            c("drawableMsgOutViews", I3, i17);
            c("drawableMsgOutViewsSelected", J3, i18);
            Drawable drawable8 = B3;
            int i19 = Tc;
            c("drawableMsgStickerCheck", drawable8, i19);
            c("drawableMsgStickerHalfCheck", C3, i19);
            c("drawableMsgStickerPinned", S3, i19);
            c("drawableMsgStickerReplies", E3, i19);
            c("drawableMsgStickerViews", D3, i19);
            c("drawableReplyIcon", l4, i12);
            c("drawableCloseIcon", m4, i12);
            c("drawableMoreIcon", n4, i12);
            c("drawableShareIcon", k4, i12);
            c("drawableMuteIcon", e4, Zc);
            c("drawableLockIcon", f4, ad);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ib);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], vd);
            j(z10, false);
        } else {
            f10 = 14.0f;
            f11 = 3.0f;
        }
        if (!z10 && (textPaint = w2) != null) {
            textPaint.setTextSize(bm.M(12.0f));
            x2.setTextSize(bm.M(12.0f));
            y2.setTextSize(bm.M(11.0f));
            A2.setTextSize(bm.M(15.0f));
            B2.setTextSize(bm.M(15.0f));
            C2.setTextSize(bm.M(13.0f));
            H2.setTextSize(bm.M(12.0f));
            z2.setTextSize(bm.M(12.0f));
            I2.setTextSize(bm.M(16.0f));
            J2.setTextSize(bm.M(15.0f));
            K2.setTextSize(bm.M(15.0f));
            L2.setTextSize(bm.M(15.0f));
            M2.setTextSize(bm.M(13.0f));
            D2.setTextSize(bm.M(12.0f));
            Q2.setTextSize(bm.M(f12));
            S2.setTextSize(bm.M(f12));
            T2.setTextSize(bm.M(f12));
            float f13 = (((doa.S0 << 1) + 10) / f11) - 1.0f;
            X2.setTextSize(bm.M(f13));
            R2.setTextSize(bm.M(f12));
            O2.setTextSize(bm.M(f13));
            P2.setTextSize(bm.M(12.0f));
            N2.setTextSize(bm.M(12.0f));
            E2.setTextSize(bm.M(13.0f));
            F2.setTextSize(bm.M(13.0f));
            G2.setTextSize(bm.M(13.0f));
            V1.setStrokeWidth(bm.M(1.0f));
            X1.setStrokeWidth(bm.M(1.1f));
            m2.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
            n2.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
            o2.setTextSize(bm.M(Math.max(16, doa.S0) - 3));
            p2.setTextSize(bm.M(Math.max(16, doa.S0)));
            Z2.setTextSize(bm.M(15.0f));
            a3.setTextSize(bm.M(13.0f));
            e2.setStrokeWidth(bm.M(f11));
            f2.setStrokeWidth(bm.M(2.33f));
            Y2.setTextSize(bm.M(f10));
            Y2.setTypeface(bm.o());
        }
    }

    public static tv9 G0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, Y(i10, -1));
    }

    public static void G1(View view, View view2, uha uhaVar) {
        if (view != null && view2 != null) {
            int[] iArr = rm;
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            view2.getLocationOnScreen(iArr);
            if (view2 instanceof f0c) {
                Bitmap bitmap = L0(uhaVar.b).a[0].g;
                if (bitmap != null && L0(uhaVar.b).a[0].h == null) {
                    float width = bitmap.getWidth();
                    i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) - ((f0c) view2).J) + i10);
                } else {
                    i10 = (int) (i10 + (-((f0c) view2).J));
                }
                i11 = (int) (i11 + (-((f0c) view2).K));
            }
            uhaVar.c(view2.getMeasuredWidth(), view2.getMeasuredHeight(), i10 - iArr[0], i11 - iArr[1]);
        }
    }

    public static ShapeDrawable H(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static String H0() {
        qxb qxbVar = I.j0;
        if (qxbVar != null) {
            return qxbVar.c;
        }
        if (e1()) {
            return "t";
        }
        return "d";
    }

    public static void H1(uxb uxbVar, txb txbVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        TLRPC.ThemeSettings themeSettings;
        String str;
        boolean z11;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z12;
        if (tL_theme != null) {
            if (tL_theme.settings.size() > 0) {
                themeSettings = tL_theme.settings.get(0);
            } else {
                themeSettings = null;
            }
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (uxbVar == null) {
                    String o02 = o0(themeSettings);
                    if (o02 != null && (uxbVar = (uxb) hashMap.get(o02)) != null) {
                        txbVar = (txb) uxbVar.d0.get(tL_theme.id);
                    } else {
                        return;
                    }
                }
                if (txbVar != null) {
                    TLRPC.TL_theme tL_theme2 = txbVar.r;
                    if (tL_theme2 != null) {
                        uxbVar.d0.remove(tL_theme2.id);
                    }
                    txbVar.r = tL_theme;
                    txbVar.t = i10;
                    uxbVar.d0.put(tL_theme.id, txbVar);
                    if (!uxb.a(txbVar, themeSettings)) {
                        uxb.g(txbVar, themeSettings);
                        uxb uxbVar2 = I;
                        if (uxbVar2 == uxbVar && uxbVar2.Z == txbVar.a) {
                            r1(false, false);
                            uxb uxbVar3 = I;
                            if (J == uxbVar3) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            J1(uxbVar3, z12, -1, null);
                        }
                    }
                    TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                    if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.motion) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    txbVar.q = z11;
                    uxbVar.U = false;
                } else {
                    return;
                }
            } else {
                if (uxbVar != null) {
                    str = uxbVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    uxbVar = (uxb) hashMap.get(str);
                }
                if (uxbVar == null) {
                    return;
                }
                uxbVar.G = tL_theme;
                uxbVar.a = tL_theme.title;
                File file = new File(uxbVar.b);
                File file2 = new File(a.h(), go4.o(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        bm.E(file, file2);
                        uxbVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        zf4.g(e10, true);
                    }
                }
                if (z10) {
                    uxbVar.H = false;
                    uxbVar.h0 = null;
                    uxbVar.i0 = null;
                    ov7.f(uxbVar.F).a(uxbVar, ov7.a2);
                    ov7.f(uxbVar.F).a(uxbVar, ov7.b2);
                    uf4 H10 = uf4.H(uxbVar.F);
                    TLRPC.TL_theme tL_theme3 = uxbVar.G;
                    H10.Z(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    uxbVar.U = false;
                }
                hashMap.put(uxbVar.k(), uxbVar);
            }
            w1(true, false);
        }
    }

    public static ShapeDrawable I(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static tv9 I0(int i10, int i11, rxb rxbVar) {
        if (i11 >= 0) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(u0(i11, rxbVar)), new ColorDrawable(-1));
        }
        return c0(i10, 2, -1);
    }

    public static void I1(uxb uxbVar) {
        Collections.sort(uxbVar.c0, new kna((byte) 9));
    }

    public static lp2 J(int i10, int i11) {
        Drawable drawable;
        if (i11 != 0) {
            drawable = o40.e(a.b, i11);
        } else {
            drawable = null;
        }
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        lp2 lp2Var = new lp2(shapeDrawable, drawable);
        lp2Var.h = i10;
        lp2Var.n = i10;
        return lp2Var;
    }

    public static tv9 J0(rxb rxbVar, boolean z10) {
        int u02 = u0(c6, rxbVar);
        if (z10) {
            return I0(u02, X5, rxbVar);
        }
        return c0(u02, 2, -1);
    }

    public static void J1(uxb uxbVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view != null && view.isAttachedToWindow()) {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        } else {
            iArr[0] = bm.q.x / 2;
            iArr[1] = 0;
        }
        ov7.e().k(ov7.y4, uxbVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static tv9 K(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new hxb(i11, i12));
    }

    public static tv9 K0(boolean z10) {
        int v02 = v0(null, c6, false);
        if (z10) {
            return I0(v02, X5, null);
        }
        return c0(v02, 2, -1);
    }

    public static int K1(SparseIntArray sparseIntArray) {
        int i10 = pb;
        int i11 = qb;
        int i12 = lb;
        int[] iArr = {i12, ob, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, Zl[i18]);
                int red = Color.red(i19) + i13;
                int green = Color.green(i19) + i15;
                i14++;
                i16 = Color.blue(i19) + i16;
                i15 = green;
                i13 = red;
            }
        }
        return Color.rgb(i13 / i14, i15 / i14, i16 / i14);
    }

    public static void L() {
        M();
        if (w2 == null) {
            w2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            x2 = textPaint;
            TextPaint h10 = ms9.h(textPaint, 1);
            y2 = h10;
            TextPaint h11 = ms9.h(h10, 1);
            A2 = h11;
            h11.setTypeface(bm.o());
            Q1 = new Paint(1);
            Paint paint = new Paint(1);
            R1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = R1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            B2 = textPaint2;
            C2 = ms9.h(textPaint2, 1);
            Paint paint3 = new Paint();
            S1 = paint3;
            paint3.setPathEffect(tc6.c());
            Paint paint4 = new Paint();
            T1 = paint4;
            paint4.setPathEffect(tc6.c());
            Paint paint5 = new Paint();
            U1 = paint5;
            paint5.setPathEffect(tc6.c());
            Paint paint6 = new Paint(1);
            e2 = paint6;
            paint6.setStrokeCap(cap);
            e2.setStyle(style);
            e2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            f2 = paint7;
            paint7.setStrokeCap(cap);
            f2.setStyle(style);
            H2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            z2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            I2 = textPaint4;
            J2 = ms9.h(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            K2 = textPaint5;
            TextPaint h12 = ms9.h(textPaint5, 1);
            L2 = h12;
            M2 = ms9.h(h12, 1);
            D2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            E2 = textPaint6;
            F2 = ms9.h(textPaint6, 1);
            N2 = new TextPaint(1);
            O2 = new TextPaint(1);
            P2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            Q2 = textPaint7;
            R2 = ms9.h(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            S2 = textPaint8;
            T2 = ms9.h(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            X2 = textPaint9;
            W2 = ms9.h(textPaint9, 1);
            Y2 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            G2 = textPaint10;
            textPaint10.setTypeface(bm.o());
            Paint paint8 = new Paint(1);
            V1 = paint8;
            paint8.setStyle(style);
            V1.setStrokeCap(cap);
            W1 = new Paint(1);
            Paint paint9 = new Paint(1);
            X1 = paint9;
            paint9.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Z1 = new Paint(1);
            a2 = new Paint(1);
            Paint paint10 = new Paint(1);
            b2 = paint10;
            paint10.setStyle(style);
            b2.setStrokeCap(cap);
            m2 = new TextPaint(1);
            n2 = new TextPaint(1);
            o2 = new TextPaint(1);
            TextPaint h13 = ms9.h(m2, 1);
            p2 = h13;
            h13.setTypeface(bm.o());
            c2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            Z2 = textPaint11;
            a3 = ms9.h(textPaint11, 1);
            d2 = new Paint();
            new Paint(1);
            g2 = new Paint(1);
            h2 = new Paint(1);
            TextPaint textPaint12 = m2;
            int i10 = Tc;
            d(i10, textPaint12, "paintChatActionText");
            d(i10, n2, "paintChatActionText2");
            d(i10, o2, "paintChatActionText3");
            d(yd, K2, "paintChatBotButton");
            d(De, d2, "paintChatComposeBackground");
            d(hd, c2, "paintChatTimeBackground");
        }
    }

    public static sha L0(rxb rxbVar) {
        if (rxbVar != null) {
            return rxbVar.d();
        }
        return X;
    }

    public static void L1(e eVar) {
        String M02;
        if (o != 0) {
            if (eVar != null) {
                try {
                    m41 b02 = m41.b0(eVar);
                    if (o == 3) {
                        M02 = fi6.M0(2131753771, "AutoNightSystemModeOff");
                    } else {
                        M02 = fi6.M0(2131753776, "AutoNightModeOff");
                    }
                    b02.J(2131623938, M02, fi6.M0(2131745129, "Settings"), 5000, false, new e19(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    zf4.g(e10, true);
                }
            }
            o = 0;
            u1();
            x();
        }
    }

    public static void M() {
        synchronized (c) {
            if (i2 == null) {
                i2 = new TextPaint(1);
                r2 = new TextPaint(1);
                s2 = new TextPaint[6];
                t2 = new TextPaint(1);
                u2 = new TextPaint(1);
                v2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                q2 = textPaint;
                textPaint.setTypeface(bm.o());
                TextPaint textPaint2 = new TextPaint(1);
                Q2 = textPaint2;
                textPaint2.setTypeface(bm.o());
                TextPaint textPaint3 = new TextPaint(1);
                S2 = textPaint3;
                textPaint3.setTypeface(bm.o());
                T2 = new TextPaint(1);
                U2 = new TextPaint(1);
                V2 = new TextPaint(1);
                W2 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                X2 = textPaint4;
                textPaint4.setTypeface(bm.o());
                R2 = new TextPaint(1);
                O2 = new TextPaint(1);
                N2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                j2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                k2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                l2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                P2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = s2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    s2[i10].setTextSize(bm.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    t2.setTextSize(bm.M(46.0f));
                    u2.setTextSize(bm.M(38.0f));
                    v2.setTextSize(bm.M(30.0f));
                    i2.setTextSize(bm.M(doa.S0));
                    r2.setTextSize(bm.M(14.0f));
                    q2.setTextSize(bm.M(15.0f));
                    float f10 = ((doa.S0 << 1) + 10) / 3.0f;
                    Q2.setTextSize(bm.M(f10));
                    S2.setTextSize(bm.M(f10));
                    T2.setTextSize(bm.M(f10));
                    float f11 = f10 - 1.0f;
                    U2.setTextSize(bm.M(f11));
                    V2.setTextSize(bm.M(f10));
                    P2.setTextSize(bm.M(12.0f));
                    X2.setTextSize(bm.M(f11));
                    W2.setTextSize(bm.M(f10 - 2.0f));
                    R2.setTextSize(bm.M(f10));
                    O2.setTextSize(bm.M(f11));
                    j2.setTextSize(bm.M(Math.max(Math.min(10, doa.S0 - 1), doa.S0 - 2)));
                    k2.setTextSize(bm.M(Math.max(Math.min(10, doa.S0 - 2), doa.S0 - 3)));
                    l2.setTextSize(bm.M(Math.max(Math.min(10, doa.S0 - 2), doa.S0 - 5)));
                }
            }
        }
    }

    public static Drawable M0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (nm == null) {
            try {
                nm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = nm;
        if (method != null) {
            try {
                return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static void M1(xa7 xa7Var) {
        x50 x50Var = X4;
        if (x50Var == null) {
            return;
        }
        if (x50Var.i != null && xa7Var != null) {
            HashMap hashMap = Y4;
            if (hashMap == null) {
                hashMap = new HashMap();
                Y4 = hashMap;
            }
            hashMap.put(xa7Var, X4);
            X4.d(false, null);
            bm.g3(new iu1(xa7Var, (byte) 3), 200L);
            X4 = null;
            return;
        }
        x50Var.i = null;
    }

    public static void N(Context context) {
        if (h0 == null) {
            Paint paint = new Paint();
            h0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            i0 = paint2;
            paint2.setStrokeWidth(1.0f);
            n0 = new Paint(1);
            Paint paint3 = new Paint(1);
            l0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            l0.setStrokeWidth(bm.M(2.0f));
            l0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            k0 = paint4;
            paint4.setColor(0);
            k0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            m0 = new Paint(1);
            Paint paint5 = new Paint();
            j0 = paint5;
            paint5.setPathEffect(tc6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(2131231005);
            Drawable[] drawableArr = o0;
            drawableArr[0] = drawable;
            drawableArr[1] = resources.getDrawable(2131231220);
            drawableArr[2] = resources.getDrawable(2131232172);
            drawableArr[3] = resources.getDrawable(2131232174);
            drawableArr[4] = resources.getDrawable(2131232170);
            drawableArr[5] = resources.getDrawable(2131232169);
            drawableArr[6] = resources.getDrawable(2131232168);
            drawableArr[7] = resources.getDrawable(2131232171);
            drawableArr[8] = resources.getDrawable(2131232173);
            drawableArr[9] = resources.getDrawable(2131232167);
            drawableArr[10] = resources.getDrawable(2131232172);
            drawableArr[11] = resources.getDrawable(2131231004);
            drawableArr[12] = resources.getDrawable(2131232498);
            drawableArr[13] = resources.getDrawable(2131232396);
            drawableArr[14] = resources.getDrawable(2131231121);
            drawableArr[15] = resources.getDrawable(2131231186);
            drawableArr[16] = resources.getDrawable(2131231184);
            drawableArr[17] = resources.getDrawable(2131231622);
            drawableArr[18] = resources.getDrawable(2131231615);
            drawableArr[19] = resources.getDrawable(2131231620);
            drawableArr[20] = resources.getDrawable(2131231115);
            drawableArr[21] = resources.getDrawable(2131231114);
            drawableArr[22] = resources.getDrawable(2131231128);
            drawableArr[23] = resources.getDrawable(2131231129);
            drawableArr[24] = resources.getDrawable(2131231181);
            ab9 ab9Var = s1;
            if (ab9Var != null) {
                ab9Var.setCallback(null);
                s1.y(false);
            }
            ab9 ab9Var2 = t1;
            if (ab9Var2 != null) {
                ab9Var2.y(false);
            }
            ab9 ab9Var3 = u1;
            if (ab9Var3 != null) {
                ab9Var3.y(false);
            }
            ab9 ab9Var4 = v1;
            if (ab9Var4 != null) {
                ab9Var4.y(false);
            }
            ab9 ab9Var5 = w1;
            if (ab9Var5 != null) {
                ab9Var5.y(false);
            }
            ab9 ab9Var6 = x1;
            if (ab9Var6 != null) {
                ab9Var6.y(false);
            }
            s1 = new ab9(2131623979, bm.M(36.0f), bm.M(36.0f), false, null);
            t1 = new ab9(2131623978, bm.M(36.0f), bm.M(36.0f), false, null);
            u1 = new ab9(2131623984, bm.M(36.0f), bm.M(36.0f), false, null);
            v1 = new ab9(2131623981, bm.M(36.0f), bm.M(36.0f), false, null);
            w1 = new ab9(2131623985, bm.M(36.0f), bm.M(36.0f), false, null);
            x1 = new ab9(2131623974, bm.M(30.0f), bm.M(30.0f), false, null);
            F1 = new ab9(2131624243, bm.M(36.0f), bm.M(36.0f), false, null);
            G1 = new ab9(2131624246, bm.M(36.0f), bm.M(36.0f), false, null);
            J1 = new ab9(2131624245, bm.M(36.0f), bm.M(36.0f), false, null);
            K1 = new ab9(2131624248, bm.M(36.0f), bm.M(36.0f), false, null);
            H1 = new ab9(2131624241, bm.M(36.0f), bm.M(36.0f), false, null);
            M1 = new ab9(2131624247, bm.M(36.0f), bm.M(36.0f), false, null);
            L1 = new ab9(2131624244, bm.M(36.0f), bm.M(36.0f), false, null);
            I1 = new ab9(2131624240, bm.M(28.0f), bm.M(28.0f), false, null);
            k();
        }
    }

    public static float[] N0(int i10) {
        ThreadLocal threadLocal;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        threadLocal = km;
                    } else {
                        threadLocal = jm;
                    }
                } else {
                    threadLocal = im;
                }
            } else {
                threadLocal = hm;
            }
        } else {
            threadLocal = gm;
        }
        float[] fArr = (float[]) threadLocal.get();
        if (fArr == null) {
            float[] fArr2 = new float[3];
            threadLocal.set(fArr2);
            return fArr2;
        }
        return fArr;
    }

    public static boolean N1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        float red2 = ((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f);
        float green2 = (((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f;
        float blue2 = (((Color.blue(i11) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f;
        float f10 = blue * 0.0722f;
        float f11 = f10 + (green * 0.7152f) + (red * 0.2126f);
        if (blue2 + green2 + (red2 * 0.2126f) <= 0.705f && f11 <= 0.705f) {
            return false;
        }
        return true;
    }

    public static un7 O(int i10, int i11) {
        int i12;
        int i13;
        un7 un7Var = new un7(false, -2368069, -9722489, -2762611, -7817084);
        Bitmap bitmap = null;
        if (i10 > 0 && i11 > 0) {
            i13 = i10;
            i12 = i11;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            n5d c10 = b6d.c();
            if (c10 != null) {
                bitmap = c10.a;
            }
            i12 = max;
            i13 = min;
        }
        if (bitmap == null) {
            bitmap = bqb.c(1.0f, 2131623998, i13, i12, -16777216, 2);
        }
        un7Var.v(34, bitmap);
        un7Var.w(un7Var.f());
        return un7Var;
    }

    public static uxb O0(String str) {
        return (uxb) H.get(str);
    }

    public static void P(Context context) {
        N(context);
        if (I0 == null) {
            TextPaint textPaint = new TextPaint(1);
            I0 = textPaint;
            TextPaint h10 = ms9.h(textPaint, 1);
            J0 = h10;
            h10.setTypeface(bm.o());
            t0 = new Paint(1);
            q0 = new Paint(1);
            x0 = new Paint(1);
        }
        I0.setTextSize(bm.M(12.0f));
        J0.setTextSize(bm.M(13.0f));
        if (y0 == null) {
            Resources resources = context.getResources();
            y0 = new TextPaint[2];
            z0 = new TextPaint[2];
            C0 = new TextPaint[2];
            E0 = new TextPaint[2];
            for (int i10 = 0; i10 < 2; i10++) {
                y0[i10] = new TextPaint(1);
                y0[i10].setTypeface(bm.o());
                z0[i10] = new TextPaint(1);
                z0[i10].setTypeface(bm.o());
                C0[i10] = new TextPaint(1);
                E0[i10] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            A0 = textPaint2;
            TextPaint h11 = ms9.h(textPaint2, 1);
            B0 = h11;
            TextPaint h12 = ms9.h(h11, 1);
            D0 = h12;
            F0 = ms9.h(h12, 1);
            G0 = new TextPaint(1);
            H0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            K0 = textPaint3;
            TextPaint h13 = ms9.h(textPaint3, 1);
            L0 = h13;
            M0 = ms9.h(h13, 1);
            N0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            O0 = textPaint4;
            textPaint4.setTypeface(bm.o());
            r0 = new Paint();
            s0 = new Paint(1);
            v0 = new Paint(1);
            u0 = new Paint(1);
            w0 = new Paint(1);
            X0 = resources.getDrawable(2131231635);
            Y0 = resources.getDrawable(2131232252);
            Q0 = resources.getDrawable(2131231629).mutate();
            P0 = resources.getDrawable(2131231033).mutate();
            R0 = resources.getDrawable(2131231993).mutate();
            S0 = resources.getDrawable(2131231629).mutate();
            T0 = resources.getDrawable(2131231631);
            U0 = new qo7();
            V0 = resources.getDrawable(2131231638);
            W0 = resources.getDrawable(2131231634).mutate();
            Z0 = resources.getDrawable(2131231632).mutate();
            a1 = resources.getDrawable(2131231637).mutate();
            b1 = resources.getDrawable(2131231951).mutate();
            c1 = resources.getDrawable(2131232826).mutate();
            d1 = new s2a(0);
            e1 = new s2a(1);
            f1 = new s2a(2);
            g1 = resources.getDrawable(2131232827).mutate();
            k1 = resources.getDrawable(2131231103).mutate();
            l1 = resources.getDrawable(2131231105).mutate();
            m1 = resources.getDrawable(2131231104).mutate();
            n1 = resources.getDrawable(2131231103).mutate();
            o1 = resources.getDrawable(2131231105).mutate();
            p1 = resources.getDrawable(2131231104).mutate();
            h1 = resources.getDrawable(2131231633);
            i1 = resources.getDrawable(2131232306).mutate();
            j1 = resources.getDrawable(2131232306).mutate();
            r1 = resources.getDrawable(2131232251);
            p0 = resources.getDrawable(2131232600);
            RectF rectF = new RectF();
            U4[0] = new Path();
            U4[2] = new Path();
            float M10 = bm.M(12.0f);
            float M11 = bm.M(12.0f);
            rectF.set(M10 - bm.M(5.0f), M11 - bm.M(5.0f), bm.M(5.0f) + M10, bm.M(5.0f) + M11);
            U4[2].arcTo(rectF, -160.0f, -110.0f, true);
            U4[2].arcTo(rectF, 20.0f, -110.0f, true);
            U4[0].moveTo(M10, bm.M(8.0f) + M11);
            U4[0].lineTo(M10, bm.M(2.0f) + M11);
            U4[0].lineTo(bm.M(3.0f) + M10, bm.M(5.0f) + M11);
            U4[0].close();
            U4[0].moveTo(M10, M11 - bm.M(8.0f));
            U4[0].lineTo(M10, M11 - bm.M(2.0f));
            U4[0].lineTo(M10 - bm.M(3.0f), M11 - bm.M(5.0f));
            U4[0].close();
            n();
        }
        D0.setTextSize(bm.M(14.0f));
        F0.setTextSize(bm.M(12.0f));
        G0.setTextSize(bm.M(12.0f));
        G0.setTypeface(bm.o());
        H0.setTextSize(bm.M(12.0f));
        H0.setTypeface(bm.o());
        K0.setTextSize(bm.M(13.0f));
        L0.setTextSize(bm.M(11.0f));
        M0.setTextSize(bm.M(15.0f));
        N0.setTextSize(bm.M(15.0f));
        O0.setTextSize(bm.M(10.0f));
        A0.setTextSize(bm.M(16.0f));
        B0.setTextSize(bm.M(16.0f));
    }

    public static Drawable P0(String str) {
        return (Drawable) Vl.get(str);
    }

    public static kxb Q(Context context) {
        return R(context, v0(null, o5, false), v0(null, p5, false));
    }

    public static Drawable Q0(String str, rxb rxbVar) {
        Drawable drawable;
        if (rxbVar != null) {
            drawable = rxbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return (Drawable) Vl.get(str);
    }

    public static kxb R(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(2131232709).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(2131232710).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, 16842908}, mutate2);
        stateListDrawable.addState(new int[]{16842908}, mutate2);
        stateListDrawable.addState(StateSet.WILD_CARD, mutate);
        return stateListDrawable;
    }

    public static SparseIntArray R0(File file, String str, String[] strArr) {
        boolean z10;
        File file2;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            if (str != null) {
                file2 = n0(str);
            } else {
                file2 = file;
            }
            fileInputStream = new FileInputStream(file2);
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == i10) {
                        break;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = i12;
                    while (true) {
                        if (i13 >= read) {
                            break;
                        }
                        if (bArr[i13] == 10) {
                            int i16 = i13 - i14;
                            int i17 = i16 + 1;
                            String str2 = new String(bArr, i14, i16);
                            if (str2.startsWith("WLS=")) {
                                if (strArr != null && strArr.length > 0) {
                                    strArr[0] = str2.substring(4);
                                }
                            } else if (str2.startsWith("WPS")) {
                                i11 = i15 + i17;
                                z11 = true;
                                break;
                            } else {
                                int indexOf = str2.indexOf(61);
                                if (indexOf != i10) {
                                    String substring = str2.substring(0, indexOf);
                                    String substring2 = str2.substring(indexOf + 1);
                                    if (substring2.length() > 0 && substring2.charAt(0) == '#') {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    } else {
                                        intValue = Utilities.z(substring2).intValue();
                                    }
                                    int d10 = fbf.d(substring);
                                    if (d10 >= 0) {
                                        sparseIntArray.put(d10, intValue);
                                    }
                                }
                            }
                            i14 += i17;
                            i15 += i17;
                        }
                        i13++;
                        i10 = -1;
                    }
                    if (i12 == i15) {
                        break;
                    }
                    fileInputStream.getChannel().position(i15);
                    if (z11) {
                        break;
                    }
                    i12 = i15;
                    i10 = -1;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    z10 = true;
                    try {
                        zf4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                zf4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } catch (Throwable th3) {
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e11) {
                                zf4.g(e11, true);
                            }
                        }
                        throw th3;
                    }
                }
            }
            sparseIntArray.put(a5, i11);
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            z10 = true;
            zf4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static kxb S(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.setEnterFadeDuration(1);
        stateListDrawable.setExitFadeDuration(200);
        stateListDrawable.addState(new int[]{16842913}, mutate2);
        stateListDrawable.addState(new int[0], mutate);
        return stateListDrawable;
    }

    public static float S0(float f10) {
        if (f10 < 0.0f && !I.o()) {
            return -f10;
        }
        return f10;
    }

    public static tv9 T(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new mxb(i11, i12, i13, i14, f10));
    }

    public static Paint T0(rxb rxbVar) {
        Paint c10;
        if (rxbVar != null && (c10 = rxbVar.c("paintDivider")) != null) {
            return c10;
        }
        return U0("paintDivider");
    }

    public static void U(Context context) {
        if (O1 == null) {
            N1 = new TextPaint(1);
            Resources resources = context.getResources();
            O1 = resources.getDrawable(2131232826).mutate();
            P1 = resources.getDrawable(2131232827).mutate();
            p();
        }
        N1.setTextSize(bm.M(16.0f));
    }

    public static Paint U0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return h0;
        }
        int i10 = 0;
        if (str != null) {
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2115747302:
                    if (str.equals("paintChatMessageBackgroundSelected")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 561929466:
                    if (str.equals("paintChatActionBackground")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1897339317:
                    if (str.equals("paintChatActionBackgroundSelected")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    i10 = 3;
                    break;
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    i10 = 2;
                    break;
            }
        }
        if (i10 != 0) {
            return X.c(i10);
        }
        return (Paint) Xl.get(str);
    }

    public static tv9 V(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new sxb(i11, i12));
    }

    public static Drawable V0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = o40.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static tv9 W(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), Z(bm.M(f10), bm.M(f11), i10), new sxb(f10, f11));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        return V0(context, i10, v0(null, i11, false));
    }

    public static tv9 X(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new sxb(i11, i12, i13, i14));
    }

    public static android.graphics.drawable.Drawable X0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.X0(boolean):android.graphics.drawable.Drawable");
    }

    public static ShapeDrawable Y(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static int Y0(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static ShapeDrawable Z(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static String Z0(qxb qxbVar) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (qxbVar == null || TextUtils.isEmpty(qxbVar.c) || qxbVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (qxbVar.i) {
            sb2.append("blur");
        }
        if (qxbVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = qxbVar.d;
        if (i10 == 0) {
            str3 = "https://attheme.org?slug=" + qxbVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (qxbVar.d >> 8)) & 255), Byte.valueOf((byte) (qxbVar.d & 255))).toLowerCase();
            int i11 = qxbVar.e;
            if (i11 != 0) {
                str = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (qxbVar.e >> 8)) & 255), Byte.valueOf((byte) (qxbVar.e & 255))).toLowerCase();
            } else {
                str = null;
            }
            int i12 = qxbVar.f;
            if (i12 != 0) {
                str2 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (qxbVar.f >> 8)) & 255), Byte.valueOf((byte) (qxbVar.f & 255))).toLowerCase();
            } else {
                str2 = null;
            }
            int i13 = qxbVar.g;
            if (i13 != 0) {
                str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (qxbVar.g >> 8)) & 255), Byte.valueOf((byte) (qxbVar.g & 255))).toLowerCase();
            }
            if (str != null) {
                if (str2 != null) {
                    if (str4 != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(lowerCase);
                        sb3.append("~");
                        sb3.append(str);
                        sb3.append("~");
                        sb3.append(str2);
                        lowerCase = o40.l(sb3, "~", str4);
                    } else {
                        lowerCase = lowerCase + "~" + str + "~" + str2;
                    }
                } else {
                    StringBuilder m10 = o40.m(go4.p(lowerCase, "-", str), "&rotation=");
                    m10.append(qxbVar.h);
                    lowerCase = m10.toString();
                }
            }
            str3 = "https://attheme.org?slug=" + qxbVar.c + "&intensity=" + ((int) (qxbVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() > 0) {
            StringBuilder m11 = o40.m(str3, "&mode=");
            m11.append(sb2.toString());
            return m11.toString();
        }
        return str3;
    }

    public static int a(float f10, float f11, int i10) {
        float[] N02 = N0(5);
        Color.colorToHSV(i10, N02);
        float f12 = N02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            N02[1] = c4f.a(f12 + f10, 0.0f, 1.0f);
        }
        N02[2] = c4f.a(N02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static InsetDrawable a0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(bm.O(2.0f), 0.0f, bm.O(0.33f), p1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
    }

    public static rxb a1(rxb rxbVar) {
        if (rxbVar == null) {
            return null;
        }
        return rxbVar.h();
    }

    public static int b(int i10, int i11) {
        float[] N02 = N0(5);
        Color.colorToHSV(i11, N02);
        float f10 = N02[0];
        float f11 = N02[1];
        Color.colorToHSV(i10, N02);
        N02[0] = f10;
        N02[1] = bm.U1(N02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static tv9 b0(int i10, int i11) {
        return c0(i10, i11, -1);
    }

    public static boolean b1() {
        if (P && I.j0 != null) {
            return true;
        }
        return false;
    }

    public static void c(String str, Drawable drawable, int i10) {
        Vl.put(str, drawable);
        Wl.put(str, Integer.valueOf(i10));
    }

    public static defpackage.tv9 c0(int r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.c0(int, int, int):tv9");
    }

    public static boolean c1(int i10) {
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        float f10 = N02[1];
        if (f10 > 0.1f && f10 < 0.9f) {
            return true;
        }
        return false;
    }

    public static void d(int i10, Paint paint, String str) {
        Xl.put(str, paint);
        Yl.put(str, Integer.valueOf(i10));
    }

    public static tv9 d0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean d1(int i10) {
        if (dm.indexOfKey(i10) >= 0) {
            return true;
        }
        return false;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = gl;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, p1(0.1f, -1));
            }
        }
        int[] iArr = Zl;
        int i11 = la;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int K12 = K1(sparseIntArray2);
        int i13 = il;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, t(i12, z10, false));
        }
        int i14 = jl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, t(i12, z10, true));
        }
        int i15 = kl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, t(K12, z10, false));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, t(K12, z10, true));
        }
        int i17 = ml;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, u(z10, false, true, i12));
        }
        int i18 = nl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, u(z10, true, true, K12));
        }
        int i19 = ol;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, u(z10, false, false, i12));
        }
        int i20 = pl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, u(z10, true, false, K12));
        }
    }

    public static e3a e0(int i10, View view, View view2, rxb rxbVar) {
        return new e3a(view, view2, new uha(rxbVar), i10);
    }

    public static boolean e1() {
        uxb uxbVar = I;
        if (!uxbVar.T || uxbVar.Z != n) {
            if (dm.indexOfKey(ye) < 0 && d0 <= 0 && TextUtils.isEmpty(e0)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = Zl;
        int i10 = la;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int K12 = K1(sparseIntArray2);
        int i12 = al;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, v(i11, z10, false));
        }
        int i13 = bl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, v(K12, z10, true));
        }
        int i14 = cl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i11, z10, false));
        }
        int i15 = dl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(K12, z10, true));
        }
        int i16 = fl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Lb;
            sparseIntArray2.put(i16, p1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = el;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Jd;
                sparseIntArray2.put(i18, p1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static tv9 f0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean f1() {
        if (em != null) {
            return true;
        }
        return false;
    }

    public static void g(Drawable drawable) {
        boolean z10;
        int i10 = dm.get(sd);
        if ((drawable instanceof un7) && i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 0) {
            i10 = 1073741824;
        }
        sha shaVar = X;
        shaVar.i(3).c.a(i10);
        if (z10) {
            un7 un7Var = (un7) drawable;
            Bitmap bitmap = un7Var.h;
            int i11 = jwa.T;
            shaVar.g(3, bitmap, new hx8(un7Var, (byte) 17));
            ColorMatrix colorMatrix = new ColorMatrix();
            bm.i(colorMatrix, 2.5f);
            bm.o2(colorMatrix, 0.75f);
            shaVar.f(3, colorMatrix, 64);
            return;
        }
        shaVar.g(3, null, null);
        shaVar.f(3, null, 255);
    }

    public static tv9 g0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        float f10 = i10;
        float f11 = i11;
        float f12 = i12;
        float f13 = i13;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setPadding(0, 0, 0, 0);
        shapeDrawable.getPaint().setColor(i14);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable2.getPaint().setColor(i16);
        shapeDrawable2.setPadding(0, 0, 0, 0);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean g1(rxb rxbVar) {
        if (rxbVar != null) {
            return rxbVar.e();
        }
        return doa.C0;
    }

    public static void h() {
        Drawable drawable = b0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static boolean h0(uxb uxbVar, txb txbVar, boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (txbVar == null || uxbVar == null || uxbVar.c0 == null) {
            return false;
        }
        int i10 = txbVar.a;
        if (i10 == uxbVar.Z) {
            z11 = true;
        } else {
            z11 = false;
        }
        uxbVar.b0.remove(i10);
        uxbVar.c0.remove(txbVar);
        TLRPC.TL_theme tL_theme = txbVar.r;
        if (tL_theme != null) {
            uxbVar.d0.remove(tL_theme.id);
        }
        qxb qxbVar = txbVar.y;
        if (qxbVar != null) {
            qxbVar.a();
        }
        if (z11) {
            uxbVar.u(((txb) uxbVar.c0.get(0)).a);
        }
        if (z10) {
            x1(uxbVar, true, false, false, false, false);
            if (txbVar.r != null) {
                ij7 s12 = ij7.s1(txbVar.t);
                if (z11 && uxbVar == J) {
                    z12 = true;
                }
                s12.J4(uxbVar, txbVar, z12, true);
            }
        }
        return z11;
    }

    public static boolean h1() {
        return I.o();
    }

    public static void i(Drawable drawable) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        float f11;
        float f12;
        float f13;
        boolean z10;
        Bitmap bitmap;
        hx8 hx8Var;
        if (m2 == null) {
            return;
        }
        W = Z;
        Y = a0;
        boolean z11 = doa.C0;
        int i17 = Wc;
        if (z11) {
            int v02 = v0(null, oa, false);
            int v03 = v0(null, ya, false);
            i11 = hp2.k(v03, v02);
            i12 = hp2.k(hp2.o(v03, Math.min(255, Color.alpha(v03) << 1)), v02);
            W = i11;
            Y = i12;
        } else {
            int indexOfKey = dm.indexOfKey(i17);
            if (indexOfKey >= 0) {
                i10 = dm.valueAt(indexOfKey);
            } else {
                i10 = W;
            }
            i11 = i10;
            int indexOfKey2 = dm.indexOfKey(Xc);
            if (indexOfKey2 >= 0) {
                i12 = dm.valueAt(indexOfKey2);
            } else {
                i12 = Y;
            }
        }
        sha shaVar = X;
        if (!z11 && ((((z10 = drawable instanceof un7)) || (drawable instanceof BitmapDrawable)) && we6.e(32))) {
            if (z10) {
                un7 un7Var = (un7) drawable;
                bitmap = un7Var.h;
                int i18 = jwa.T;
                hx8Var = new hx8(un7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                WeakReference weakReference = sm;
                if (weakReference != null && weakReference.get() == drawable) {
                    bitmap = tm;
                } else {
                    WeakReference weakReference2 = sm;
                    if (weakReference2 != null) {
                        weakReference2.clear();
                    }
                    sm = null;
                    if (drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
                        sm = new WeakReference(drawable);
                        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                        bitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                        drawable.setBounds(0, 0, intrinsicWidth, 24);
                        ColorFilter colorFilter = drawable.getColorFilter();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.3f);
                        bm.o2(colorMatrix, 0.94f);
                        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        drawable.draw(new Canvas(bitmap));
                        drawable.setColorFilter(colorFilter);
                        Utilities.blurBitmap(bitmap, 3);
                        tm = bitmap;
                    } else {
                        tm = null;
                        bitmap = null;
                    }
                }
                hx8Var = null;
            } else {
                bitmap = null;
                hx8Var = null;
            }
            shaVar.g(1, bitmap, hx8Var);
            shaVar.g(2, bitmap, hx8Var);
            A1(-1, S3);
            A1(-1, B3);
            A1(-1, C3);
            A1(-1, D3);
            A1(-1, E3);
            m2.setColor(-1);
            n2.setColor(-1);
            o2.setColor(-1);
            m2.linkColor = -1;
            p2.setColor(-1);
            K2.setColor(-1);
            A1(-1, w4);
            A1(-1, k4);
            A1(-1, l4);
            A1(-1, o4);
            A1(-1, r4);
            A1(-1, s4);
            A1(-1, u4);
            A1(-1, t4);
            A1(-1, p4);
        } else {
            shaVar.g(1, null, null);
            shaVar.g(2, null, null);
            if (z11) {
                i15 = za;
                i13 = Aa;
                i14 = i15;
            } else {
                int i19 = Tc;
                int i20 = Uc;
                i13 = Vc;
                i14 = i19;
                i15 = i20;
            }
            B1(i14, S3);
            B1(i14, B3);
            B1(i14, C3);
            B1(i14, D3);
            B1(i14, E3);
            m2.setColor(v0(null, i14, false));
            n2.setColor(v0(null, i14, false));
            o2.setColor(v0(null, i14, false));
            m2.linkColor = v0(null, i15, false);
            p2.setColor(v0(null, i14, false));
            B1(i13, w4);
            B1(i13, k4);
            B1(i13, l4);
            B1(i13, o4);
            B1(i13, r4);
            B1(i13, s4);
            B1(i13, u4);
            B1(i13, t4);
            B1(i13, p4);
            TextPaint textPaint = K2;
            if (z11) {
                i16 = Ba;
            } else {
                i16 = yd;
            }
            textPaint.setColor(v0(null, i16, false));
            Drawable drawable2 = m4;
            if (z11) {
                B1(i13, drawable2);
                B1(i13, n4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = n4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        }
        shaVar.i(1).c.a(i11);
        shaVar.i(2).c.a(i12);
        if (shaVar.a[0].g != null && (dm.indexOfKey(i17) < 0 || (drawable instanceof un7) || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (drawable instanceof un7) {
                float f14 = -0.06f;
                if (((un7) drawable).s >= 0.0f) {
                    colorMatrix2.setSaturation(1.6f);
                    if (I.o()) {
                        f13 = 0.97f;
                    } else {
                        f13 = 0.92f;
                    }
                    bm.o2(colorMatrix2, f13);
                    if (I.o()) {
                        f14 = 0.12f;
                    }
                    bm.h(colorMatrix2, f14);
                } else {
                    colorMatrix2.setSaturation(1.1f);
                    if (I.o()) {
                        f12 = 0.4f;
                    } else {
                        f12 = 0.8f;
                    }
                    bm.o2(colorMatrix2, f12);
                    if (I.o()) {
                        f14 = 0.08f;
                    }
                    bm.h(colorMatrix2, f14);
                }
            } else {
                colorMatrix2.setSaturation(1.6f);
                if (I.o()) {
                    f10 = 0.9f;
                } else {
                    f10 = 0.84f;
                }
                bm.o2(colorMatrix2, f10);
                if (I.o()) {
                    f11 = -0.04f;
                } else {
                    f11 = 0.06f;
                }
                bm.h(colorMatrix2, f11);
            }
            shaVar.f(1, colorMatrix2, 255);
            ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
            bm.i(colorMatrix3, 0.26f);
            bm.o2(colorMatrix3, 0.92f);
            shaVar.f(2, colorMatrix3, 255);
            return;
        }
        shaVar.f(1, null, 255);
        shaVar.f(2, null, 255);
    }

    public static uxb i0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            uxb uxbVar = new uxb();
            uxbVar.a = str;
            uxbVar.G = tL_theme;
            uxbVar.b = file.getAbsolutePath();
            uxbVar.F = wkc.t0;
            String[] strArr = new String[1];
            D(R0(new File(uxbVar.b), null, strArr), uxbVar);
            if (!TextUtils.isEmpty(strArr[0])) {
                String str2 = strArr[0];
                uxbVar.c = t5d.d(str2).getAbsolutePath();
                Uri parse = Uri.parse(str2);
                uxbVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            uxbVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            uxbVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            uxbVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && bm.T1(queryParameter3.charAt(6))) {
                                uxbVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && bm.T1(queryParameter3.charAt(13))) {
                                uxbVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && bm.T1(queryParameter3.charAt(20))) {
                                uxbVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            uxbVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        uxbVar.E = Utilities.z(queryParameter2).intValue();
                    }
                    if (uxbVar.E == 0) {
                        uxbVar.E = 50;
                    }
                }
                return uxbVar;
            }
            e0 = null;
            return uxbVar;
        } catch (Exception e10) {
            zf4.g(e10, true);
            return null;
        }
    }

    public static boolean i1() {
        return !I.o();
    }

    public static void j(boolean z10, boolean z11) {
        if (i2 != null && g3 != null && !z10) {
            E2.setColor(v0(null, ud, false));
            D2.setColor(v0(null, td, false));
            K2.setColor(v0(null, yd, false));
            S1.setColor(v0(null, we, false));
            T1.setColor(v0(null, xc, false));
            U1.setColor(v0(null, xe, false));
            Z1.setColor(v0(null, qd, false));
            Paint paint = a2;
            int i10 = ja;
            paint.setColor(v0(null, i10, false));
            b2.setColor(v0(null, i10, false));
            TextPaint textPaint = m2;
            int i11 = Tc;
            textPaint.setColor(v0(null, i11, false));
            n2.setColor(v0(null, i11, false));
            o2.setColor(v0(null, i11, false));
            m2.linkColor = v0(null, Uc, false);
            p2.setColor(v0(null, i11, false));
            Z2.setColor(v0(null, A6, false));
            Paint paint2 = d2;
            int i12 = De;
            paint2.setColor(v0(null, i12, false));
            c2.setColor(v0(null, hd, false));
            B1(Vd, b3);
            w97 w97Var = g3;
            int i13 = la;
            B1(i13, w97Var);
            w97 w97Var2 = h3;
            int i14 = Oc;
            B1(i14, w97Var2);
            B1(i13, k3);
            B1(i14, l3);
            B1(ub, s3);
            B1(vb, t3);
            Drawable drawable = u3;
            int i15 = wb;
            B1(i15, drawable);
            Drawable drawable2 = v3;
            int i16 = xb;
            B1(i16, drawable2);
            B1(i15, w3);
            B1(i16, x3);
            Drawable drawable3 = z3;
            int i17 = dd;
            B1(i17, drawable3);
            B1(i17, A3);
            B1(i11, B3);
            B1(i11, C3);
            B1(i11, D3);
            B1(i11, E3);
            B1(i11, F3);
            Drawable drawable4 = k4;
            int i18 = Vc;
            B1(i18, drawable4);
            B1(i18, l4);
            B1(i18, o4);
            B1(i18, r4);
            B1(i18, s4);
            Drawable drawable5 = u4;
            int i19 = ad;
            B1(i19, drawable5);
            B1(i18, t4);
            B1(i18, p4);
            Drawable drawable6 = G3;
            int i20 = id;
            B1(i20, drawable6);
            Drawable drawable7 = H3;
            int i21 = jd;
            B1(i21, drawable7);
            Drawable drawable8 = I3;
            int i22 = Cb;
            B1(i22, drawable8);
            Drawable drawable9 = J3;
            int i23 = Db;
            B1(i23, drawable9);
            B1(i20, K3);
            B1(i21, L3);
            B1(i22, M3);
            B1(i23, N3);
            B1(i20, O3);
            B1(i21, P3);
            B1(i22, Q3);
            B1(i23, R3);
            Drawable drawable10 = T3;
            int i24 = kd;
            B1(i24, drawable10);
            B1(i11, S3);
            B1(i24, U3);
            B1(i24, V3);
            B1(ld, W3);
            B1(md, X3);
            B1(Eb, Y3);
            B1(Fb, Z3);
            B1(nd, a4);
            Drawable drawable11 = c4;
            int i25 = Gb;
            B1(i25, drawable11);
            Drawable drawable12 = b4;
            int i26 = od;
            B1(i26, drawable12);
            B1(rd, d4);
            B1(Zc, e4);
            B1(i19, f4);
            Drawable drawable13 = g4;
            int i27 = sf;
            B1(i27, drawable13);
            B1(i27, h4);
            B1(i27, i4);
            B1(i26, v4);
            B1(i18, w4);
            B1(i26, x4);
            Drawable drawable14 = y4;
            int i28 = nf;
            B1(i28, drawable14);
            B1(i28, z4);
            for (int i29 = 0; i29 < 2; i29++) {
                B1(i26, A4[i29]);
                B1(pd, B4[i29]);
                B1(i25, C4[i29]);
                B1(Hb, D4[i29]);
            }
            B1(tb, I4);
            Drawable drawable15 = J4;
            int i30 = l7;
            B1(i30, drawable15);
            B1(ka, K4);
            B1(i30, P4);
            Drawable drawable16 = Q4;
            int i31 = mj;
            B1(i31, drawable16);
            B1(i30, R4);
            B1(i31, S4);
            int i32 = 0;
            while (true) {
                wbb[] wbbVarArr = o3;
                if (i32 >= wbbVarArr.length) {
                    break;
                }
                B1(j9, wbbVarArr[i32]);
                i32++;
            }
            for (int i33 = 0; i33 < 5; i33++) {
                Drawable[][] drawableArr = O4;
                z1(drawableArr[i33][0], v0(null, Te, false), false);
                z1(drawableArr[i33][0], v0(null, fd, false), true);
                z1(drawableArr[i33][1], v0(null, Ue, false), false);
                z1(drawableArr[i33][1], v0(null, gd, false), true);
            }
            Drawable[] drawableArr2 = N4;
            z1(drawableArr2[0], v0(null, cf, false), false);
            z1(drawableArr2[0], v0(null, df, false), true);
            z1(drawableArr2[1], v0(null, Bc, false), false);
            z1(drawableArr2[1], v0(null, Cc, false), true);
            Drawable[] drawableArr3 = M4;
            A1(v0(null, bf, false), drawableArr3[0]);
            A1(v0(null, Ac, false), drawableArr3[1]);
            Drawable[] drawableArr4 = G4;
            A1(v0(null, vd, false), drawableArr4[0]);
            A1(v0(null, Ib, false), drawableArr4[1]);
            Drawable[] drawableArr5 = H4;
            A1(v0(null, i20, false), drawableArr5[0]);
            A1(v0(null, i22, false), drawableArr5[1]);
            B1(Ee, c3);
            B1(i12, d3);
            int i34 = -1;
            if (v0(null, kc, false) == -1) {
                i34 = v0(null, lb, false);
            }
            A1(i34, E4[1]);
            A1(i34, F4[1]);
            A1(v0(null, X9, false), L4);
            if (!z11 && !b) {
                h();
                g(b0);
            } else if (doa.C0 && !b) {
                h();
            }
        }
    }

    public static Paint j0(int i10) {
        Paint paint = xm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static boolean j1(txb txbVar) {
        uxb uxbVar = txbVar.b;
        if (uxbVar != null) {
            if (uxbVar.k().equals("Blue") && txbVar.a == 99) {
                return true;
            }
            if (txbVar.b.k().equals("Day") && txbVar.a == 9) {
                return true;
            }
            if ((txbVar.b.k().equals("Night") || txbVar.b.k().equals("Dark Blue")) && txbVar.a == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void k() {
        Paint paint = h0;
        if (paint == null) {
            return;
        }
        paint.setColor(v0(null, X6, false));
        j0.setColor(v0(null, E6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = o0;
            int length = drawableArr.length;
            int i11 = D7;
            if (i10 < length) {
                B1(i11, drawableArr[i10]);
                i10++;
            } else {
                ab9 ab9Var = s1;
                ab9Var.a0 = true;
                int i12 = G7;
                ab9Var.M(v0(null, i12, true), "Arrow1");
                s1.M(v0(null, i12, true), "Arrow2");
                s1.M(v0(null, i11, true), "Box2");
                s1.M(v0(null, i11, true), "Box1");
                s1.j();
                A1 = false;
                s1.F(true);
                ab9 ab9Var2 = v1;
                ab9Var2.a0 = true;
                int i13 = Y8;
                ab9Var2.M(v0(null, i13, true), "Arrow");
                v1.M(v0(null, i13, true), "Line");
                v1.j();
                ab9 ab9Var3 = w1;
                ab9Var3.a0 = true;
                ab9Var3.M(v0(null, i13, true), "Arrow");
                w1.M(v0(null, i13, true), "Line");
                w1.j();
                ab9 ab9Var4 = x1;
                ab9Var4.a0 = true;
                int i14 = W8;
                ab9Var4.M(v0(null, i14, true), "Line 1");
                x1.M(v0(null, i14, true), "Line 2");
                x1.M(v0(null, i14, true), "Line 3");
                x1.M(v0(null, i13, true), "Cup Red");
                x1.M(v0(null, i13, true), "Box");
                x1.j();
                z1 = false;
                ab9 ab9Var5 = t1;
                ab9Var5.a0 = true;
                ab9Var5.M(v0(null, i14, true), "Arrow");
                t1.M(v0(null, i13, true), "Box2");
                t1.M(v0(null, i13, true), "Box1");
                t1.j();
                y1 = false;
                ab9 ab9Var6 = u1;
                ab9Var6.a0 = true;
                ab9Var6.M(v0(null, i13, true), "Arrow1");
                u1.M(v0(null, X8, true), "Arrow2");
                u1.M(v0(null, i13, true), "Box2");
                u1.M(v0(null, i13, true), "Box1");
                u1.j();
                int v02 = v0(null, A6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                p3 = new PorterDuffColorFilter(v02, mode);
                q3 = new PorterDuffColorFilter(v0(null, Qc, false), mode);
                st8.d().b();
                return;
            }
        }
    }

    public static Bitmap k0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        wo5 c10 = wo5.c(str);
        n5d d10 = b6d.d(str);
        if (d10 == null && document != null) {
            uf4.H(wkc.t0);
            File L10 = uf4.L(document, null, true, true);
            if (L10.exists()) {
                d10 = b6d.e(c10, new thb(L10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = wkc.t0;
        gxb gxbVar = new gxb(z10, str, (byte) 0);
        rr3 rr3Var = z5d.e;
        bm.f3(new g3c(i10, str, gxbVar, (byte) 8));
        return null;
    }

    public static void k1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (!zArr[i10]) {
            if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && wkc.h(i10).o()) {
                zArr[i10] = true;
                TL_account.getThemes getthemes = new TL_account.getThemes();
                getthemes.format = "android";
                if (!my6.d0(i10).B0.isEmpty()) {
                    getthemes.hash = E[i10];
                }
                if (o21.a) {
                    Log.i("theme", "loading remote themes, hash " + getthemes.hash);
                }
                ConnectionsManager.getInstance(i10).sendRequest(getthemes, new nx0(i10, (byte) 6));
            }
        }
    }

    public static void l(boolean z10) {
        uxb uxbVar;
        if (M == null) {
            if (z10) {
                uxb uxbVar2 = I;
                uxb uxbVar3 = J;
                if (uxbVar2 != uxbVar3) {
                    if (uxbVar2 == null || (uxbVar3 != null && uxbVar2.o() != J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        J1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            uxb uxbVar4 = K;
            if (uxbVar4 != null && uxbVar4.o() && o != 0 && (uxbVar = L) != null) {
                uxbVar4 = uxbVar;
            }
            uxb uxbVar5 = I;
            if (uxbVar5 != uxbVar4) {
                if (uxbVar5 == null || (uxbVar4 != null && uxbVar5.o() != uxbVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    J1(uxbVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static ColorFilter l0(rxb rxbVar) {
        if (rxbVar != null) {
            return rxbVar.b();
        }
        return p3;
    }

    public static Bitmap l1(FileInputStream fileInputStream, int i10) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            long j10 = i10;
            fileInputStream.getChannel().position(j10);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                Point point = bm.q;
                long j11 = (point.x << 1) * point.y;
                int i11 = 1;
                while ((options.outWidth / i11) * (options.outHeight / i11) > j11) {
                    i11 <<= 1;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = i11;
                fileInputStream.getChannel().position(j10);
                return BitmapFactory.decodeStream(fileInputStream, null, options);
            }
            try {
                fileInputStream.close();
            } catch (Exception unused) {
            }
            return null;
        } catch (Throwable th2) {
            try {
                zf4.g(th2, true);
                try {
                    fileInputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            } finally {
                try {
                    fileInputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33f), a);
    }

    public static x50 m0(xa7 xa7Var) {
        HashMap hashMap = Y4;
        if (hashMap != null && xa7Var != null) {
            return (x50) hashMap.get(xa7Var);
        }
        return null;
    }

    public static void m1(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.m1(boolean):void");
    }

    public static void n() {
        if (y0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = j9;
            int i12 = a9;
            int i13 = T8;
            int i14 = R8;
            if (i10 < 2) {
                y0[i10].setColor(v0(null, i14, false));
                z0[i10].setColor(v0(null, i13, false));
                TextPaint textPaint = C0[i10];
                int v02 = v0(null, i12, false);
                textPaint.linkColor = v02;
                textPaint.setColor(v02);
                E0[i10].setColor(v0(null, i11, false));
                i10++;
            } else {
                A0.setColor(v0(null, i14, false));
                B0.setColor(v0(null, i13, false));
                TextPaint textPaint2 = D0;
                int v03 = v0(null, g9, false);
                textPaint2.linkColor = v03;
                textPaint2.setColor(v03);
                r0.setColor(v0(null, n9, false));
                s0.setColor(v0(null, m9, false));
                F0.setColor(v0(null, k9, false));
                G0.setColor(v0(null, l9, false));
                TextPaint textPaint3 = H0;
                int i15 = Rl;
                textPaint3.setColor(v0(null, i15, false));
                TextPaint textPaint4 = I0;
                int i16 = Q8;
                textPaint4.setColor(v0(null, i16, false));
                J0.setColor(v0(null, i16, false));
                TextPaint textPaint5 = K0;
                int i17 = Z8;
                textPaint5.setColor(v0(null, i17, false));
                L0.setColor(v0(null, i17, false));
                Paint paint = t0;
                int i18 = O8;
                paint.setColor(v0(null, i18, false));
                Paint paint2 = v0;
                int i19 = P8;
                paint2.setColor(v0(null, i19, false));
                w0.setColor(v0(null, i11, false));
                u0.setColor(v0(null, r9, false));
                M0.setColor(v0(null, j6, false));
                N0.setColor(v0(null, u6, false));
                B1(U8, X0);
                Drawable drawable = Y0;
                int i20 = V8;
                B1(i20, drawable);
                B1(o9, Q0);
                B1(A6, P0);
                Drawable drawable2 = S0;
                int i21 = p9;
                B1(i21, drawable2);
                B1(i21, T0);
                B1(q9, U0);
                B1(s9, V0);
                B1(i20, h1);
                B1(i20, i1);
                B1(i15, j1);
                B1(i20, W0);
                Drawable drawable3 = Z0;
                int i22 = v9;
                B1(i22, drawable3);
                B1(i22, a1);
                B1(i22, b1);
                B1(i18, k1);
                B1(T5, l1);
                B1(ik, m1);
                B1(i19, n1);
                B1(i19, o1);
                B1(i19, p1);
                B1(i12, r1);
                B1(t9, c1);
                B1(u9, g1);
                B1(u8, q1);
                s2a s2aVar = d1;
                int i23 = d9;
                B1(i23, s2aVar);
                B1(i23, e1);
                B1(i23, f1);
                return;
            }
        }
    }

    public static File n0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            zf4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                Typeface typeface = bm.a;
                bm.D(open2, new FileOutputStream(file));
                open2.close();
            } catch (Exception e11) {
                zf4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable n1(qxb qxbVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        Drawable drawable;
        mo2 E10 = E(I, qxbVar, dm, str, e0, d0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) E10.d;
        if (bool != null) {
            z12 = bool.booleanValue();
        } else {
            z12 = f0;
        }
        f0 = z12;
        Boolean bool2 = (Boolean) E10.e;
        if (bool2 != null) {
            z13 = bool2.booleanValue();
        } else {
            z13 = g0;
        }
        g0 = z13;
        Boolean bool3 = (Boolean) E10.f;
        if (bool3 != null) {
            z14 = bool3.booleanValue();
        } else {
            z14 = V;
        }
        V = z14;
        Drawable drawable2 = (Drawable) E10.b;
        if (drawable2 != null) {
            drawable = drawable2;
        } else {
            drawable = b0;
        }
        b0 = drawable;
        int[] q10 = bm.q(drawable2);
        int i11 = q10[0];
        Z = i11;
        W = i11;
        int i12 = q10[1];
        a0 = i12;
        Y = i12;
        h();
        return drawable2;
    }

    public static void o() {
        uxb uxbVar;
        uxb uxbVar2 = M;
        if (uxbVar2 == null) {
            return;
        }
        O = false;
        if (R && (uxbVar = J) != null) {
            q(uxbVar, true, true);
        } else if (!P) {
            q(uxbVar2, true, false);
        }
        P = false;
        M = null;
        B(false);
    }

    public static String o0(TLRPC.ThemeSettings themeSettings) {
        if (themeSettings == null) {
            return null;
        }
        TLRPC.BaseTheme baseTheme = themeSettings.base_theme;
        if (baseTheme instanceof TLRPC.TL_baseThemeClassic) {
            return "Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeDay) {
            return "Day";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeTinted) {
            return "Dark Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeArctic) {
            return "Arctic Blue";
        }
        if (!(baseTheme instanceof TLRPC.TL_baseThemeNight)) {
            return null;
        }
        return "Night";
    }

    public static void o1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            um[i12] = (i10 << 16) | i11;
        }
    }

    public static void p() {
        if (O1 == null) {
            return;
        }
        N1.setColor(v0(null, A6, false));
        N1.linkColor = v0(null, D6, false);
        B1(ii, O1);
        B1(ji, P1);
    }

    public static Drawable p0() {
        Drawable q02 = q0();
        if (q02 == null && d != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Utilities.i.b(new iq3(countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
            } catch (Exception e10) {
                zf4.g(e10, true);
            }
            return q0();
        }
        return q02;
    }

    public static int p1(float f10, int i10) {
        if (f10 == 1.0f) {
            return i10;
        }
        return hp2.o(i10, c4f.b((int) (Color.alpha(i10) * f10), 0, 255));
    }

    public static void q(uxb uxbVar, boolean z10, boolean z11) {
        SparseIntArray R02;
        String[] split;
        boolean z12;
        if (uxbVar != null) {
            om++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (uxbVar.b == null && uxbVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = ij7.e1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    cm.clear();
                    d0 = 0;
                    e0 = null;
                    b0 = null;
                    c0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = ij7.e1().edit();
                        edit2.putString("theme", uxbVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = uxbVar.d;
                    if (str != null) {
                        R02 = R0(null, str, null);
                        cm = R02;
                    } else {
                        R02 = R0(new File(uxbVar.b), null, strArr);
                        cm = R02;
                    }
                    d0 = R02.get(a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        e0 = str2;
                        String absolutePath = t5d.d(str2).getAbsolutePath();
                        try {
                            String str3 = uxbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        uxbVar.c = absolutePath;
                        Uri parse = Uri.parse(e0);
                        uxbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i10 = 0; i10 < split.length; i10++) {
                                if ("blur".equals(split[i10])) {
                                    uxbVar.h = true;
                                } else if ("motion".equals(split[i10])) {
                                    uxbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        uxbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                uxbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                    uxbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                    uxbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                    uxbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                uxbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (uxbVar.c != null) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        uxbVar.c = null;
                        e0 = null;
                    }
                }
                if (!z11 && M == null) {
                    K = uxbVar;
                    if (I == J) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        bm.g3(new in6((byte) 4), 2100L);
                    }
                }
                I = uxbVar;
                r1(false, false);
            } catch (Exception e10) {
                zf4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                ij7.s1(uxbVar.F).J4(uxbVar, uxbVar.i(false), z11, false);
            }
        }
    }

    public static Drawable q0() {
        Drawable drawable = c0;
        if (drawable != null) {
            return drawable;
        }
        return b0;
    }

    public static int q1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.q1():int");
    }

    public static uxb r(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                ov7.e().k(ov7.z4, new Object[0]);
                uxb uxbVar = new uxb();
                uxbVar.a = str;
                uxbVar.G = tL_theme;
                uxbVar.b = file.getAbsolutePath();
                uxbVar.F = wkc.t0;
                M = A0();
                O = true;
                P = false;
                q(uxbVar, false, false);
                return uxbVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!bm.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            uxb uxbVar2 = (uxb) hashMap.get(str2);
            if (uxbVar2 == null) {
                uxbVar2 = new uxb();
                uxbVar2.a = str;
                uxbVar2.F = wkc.t0;
                ArrayList arrayList = F;
                arrayList.add(uxbVar2);
                G.add(uxbVar2);
                Collections.sort(arrayList, new kna((byte) 10));
            } else {
                hashMap.remove(str2);
            }
            uxbVar2.G = tL_theme;
            uxbVar2.b = file2.getAbsolutePath();
            hashMap.put(uxbVar2.k(), uxbVar2);
            w1(true, false);
            q(uxbVar2, true, false);
            return uxbVar2;
        } catch (Exception e10) {
            zf4.g(e10, true);
            return null;
        }
    }

    public static int r0(rxb rxbVar) {
        boolean z10 = rxbVar instanceof f09;
        int i10 = X5;
        if (z10) {
            ProfileActivity profileActivity = ((f09) rxbVar).a;
            int u02 = u0(i10, profileActivity.A0);
            float f10 = profileActivity.K5;
            if (f10 <= 0.0f) {
                return u02;
            }
            return hp2.f(f10, u02, 318767103);
        }
        return u0(i10, rxbVar);
    }

    public static void r1(boolean z10, boolean z11) {
        boolean z12;
        SparseIntArray clone = cm.clone();
        txb i10 = I.i(false);
        if (i10 != null) {
            z12 = i10.d(cm, clone);
        } else {
            z12 = true;
        }
        f(cm, clone, I.o());
        e(cm, clone, I.o());
        fm = z12;
        dm = clone;
        if (!z11) {
            s1(!(LaunchActivity.Q() instanceof gw1));
        }
        k();
        n();
        p();
        j(false, z10);
        bm.f3(new ep3((byte) 5, !O));
    }

    public static int s(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static wbb s0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        wbb[] wbbVarArr = o3;
        wbb wbbVar = wbbVarArr[i10];
        if (wbbVar != null) {
            return wbbVar;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                wbbVarArr[5] = new rj2();
                            }
                        } else {
                            wbbVarArr[4] = new yv9(true);
                        }
                    } else {
                        wbbVarArr[3] = new gp8(null, true);
                    }
                } else {
                    wbbVarArr[2] = new bha(true);
                }
            } else {
                wbbVarArr[1] = new rj2(true);
            }
        } else {
            wbbVarArr[0] = new xhc(true);
        }
        wbb wbbVar2 = wbbVarArr[i10];
        wbbVar2.d();
        wbbVar2.b(v0(null, j9, false));
        return wbbVar2;
    }

    public static void s1(boolean z10) {
        Drawable drawable = b0;
        if (drawable instanceof un7) {
            S = ((un7) drawable).g;
        } else {
            S = 0;
        }
        b0 = null;
        c0 = null;
        m1(z10);
    }

    public static int t(int i10, boolean z10, boolean z11) {
        int i11;
        float f10;
        if (z10) {
            if (z11) {
                f10 = 0.22f;
            } else {
                f10 = 0.12f;
            }
            return p1(f10, -1);
        }
        if (z11) {
            i11 = -3813931;
        } else {
            i11 = -1972501;
        }
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (N02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int t0(int i10) {
        return v0(null, i10, false);
    }

    public static void t1(boolean z10) {
        if (z10) {
            P = false;
            s1(true);
            return;
        }
        I.v(null);
    }

    public static int u(boolean z10, boolean z11, boolean z12, int i10) {
        int i11;
        float f10;
        if (z10) {
            if (z12) {
                f10 = 0.62f;
            } else {
                f10 = 0.18f;
            }
            return p1(f10, -1);
        }
        if (z12) {
            i11 = -6380376;
        } else {
            i11 = -2565928;
        }
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (z11 && N02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int u0(int i10, rxb rxbVar) {
        Integer x02;
        if (rxbVar != null) {
            if (rxbVar.e() && (x02 = x0(i10, rxbVar)) != null) {
                return x02.intValue();
            }
            return rxbVar.i(i10);
        }
        return v0(null, i10, false);
    }

    public static void u1() {
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putInt("selectedAutoNightType", o);
        edit.putBoolean("autoNightScheduleByLocation", p);
        edit.putFloat("autoNightBrighnessThreshold", q);
        edit.putInt("autoNightDayStartTime", r);
        edit.putInt("autoNightDayEndTime", s);
        edit.putInt("autoNightSunriseTime", v);
        edit.putString("autoNightCityName", w);
        edit.putInt("autoNightSunsetTime", t);
        edit.putLong("autoNightLocationLatitude3", Double.doubleToRawLongBits(x));
        edit.putLong("autoNightLocationLongitude3", Double.doubleToRawLongBits(y));
        edit.putInt("autoNightLastSunCheckDay", u);
        uxb uxbVar = J;
        if (uxbVar != null) {
            edit.putString("nighttheme", uxbVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int v(int i10, boolean z10, boolean z11) {
        float f10;
        if (z10 && z11) {
            return p1(0.07f, -1);
        }
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (z10) {
            N02[2] = Math.min(1.0f, N02[2] + 0.07f);
            if (z11) {
                N02[1] = Math.min(1.0f, N02[1] + 0.02f);
            }
        } else {
            float f11 = N02[2];
            if (z11) {
                f10 = 0.06f;
            } else {
                f10 = 0.03f;
            }
            N02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = N02[1];
                if (f12 > 0.02f) {
                    N02[1] = Math.min(1.0f, f12 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static int v0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer x02;
        if (doa.C0 && (x02 = x0(i10, null)) != null) {
            return x02.intValue();
        }
        if (!z10 && (sparseIntArray = em) != null && (indexOfKey = sparseIntArray.indexOfKey(i10)) >= 0) {
            return em.valueAt(indexOfKey);
        }
        return w0(dm, i10, zArr);
    }

    public static void v1(defpackage.uxb r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.v1(uxb, boolean, boolean, boolean):void");
    }

    public static int w(int i10, boolean z10, boolean z11) {
        float f10 = 0.14f;
        if (z10 && z11) {
            return p1(0.14f, -1);
        }
        float[] N02 = N0(3);
        Color.colorToHSV(i10, N02);
        if (z10) {
            N02[2] = Math.min(1.0f, N02[2] + 0.14f);
            if (z11) {
                N02[1] = Math.min(1.0f, N02[1] + 0.03f);
            }
        } else {
            float f11 = N02[2];
            if (!z11) {
                f10 = 0.12f;
            }
            N02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = N02[1];
                if (f12 > 0.02f) {
                    N02[1] = Math.min(1.0f, f12 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static int w0(android.util.SparseIntArray r7, int r8, boolean[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.w0(android.util.SparseIntArray, int, boolean[]):int");
    }

    public static void w1(boolean z10, boolean z11) {
        String str;
        boolean z12;
        ArrayList arrayList;
        Integer num;
        JSONObject jSONObject;
        int i10 = 0;
        SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
        if (z10) {
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            while (true) {
                ArrayList arrayList2 = G;
                if (i11 >= arrayList2.size()) {
                    break;
                }
                uxb uxbVar = (uxb) arrayList2.get(i11);
                uxbVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", uxbVar.a);
                    jSONObject.put("path", uxbVar.b);
                    jSONObject.put("account", uxbVar.F);
                    TLRPC.TL_theme tL_theme = uxbVar.G;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        uxbVar.G.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", uxbVar.H);
                } catch (Exception e10) {
                    zf4.g(e10, true);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
                i11++;
            }
            edit.putString("themes2", jSONArray.toString());
        }
        for (int i12 = 0; i12 < 4; i12++) {
            StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
            Object obj = "";
            if (i12 == 0) {
                num = "";
            } else {
                num = Integer.valueOf(i12);
            }
            sb2.append(num);
            edit.putLong(sb2.toString(), E[i12]);
            StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
            if (i12 != 0) {
                obj = Integer.valueOf(i12);
            }
            sb3.append(obj);
            edit.putInt(sb3.toString(), D[i12]);
        }
        edit.putInt("lastLoadingCurrentThemeTime", B);
        edit.commit();
        if (z10) {
            while (i10 < 5) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                str = "Night";
                            } else {
                                str = "Day";
                            }
                        } else {
                            str = "Arctic Blue";
                        }
                    } else {
                        str = "Dark Blue";
                    }
                } else {
                    str = "Blue";
                }
                uxb uxbVar2 = (uxb) H.get(str);
                if (uxbVar2 != null && (arrayList = uxbVar2.c0) != null && !arrayList.isEmpty()) {
                    z12 = z11;
                    x1(uxbVar2, true, false, false, false, z12);
                } else {
                    z12 = z11;
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static void x() {
        if (o != 2) {
            if (k) {
                k = false;
                bm.r(m);
            }
            if (j) {
                j = false;
                bm.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(qm, f);
                g = false;
                if (o21.a) {
                    zf4.b("light sensor unregistered");
                }
            }
        }
    }

    public static Integer x0(int i10, rxb rxbVar) {
        int i11;
        if (g1(rxbVar) && i10 >= 0 && i10 < (i11 = Z4)) {
            if (um == null) {
                um = new int[i11];
                o1(2, Ga, dc, Yb, Cb, Db);
                o1(3, La, Yd, Zd, id, jd);
                o1(1, Ha, ub, vb, wb, xb, yb, zb);
                o1(1, Ja, Lb, Mb);
                o1(1, Ka, Nb, Ob, Pb, Qb);
                o1(1, Va, Gb, Hb, Ib, Jb, Kb, Kc, Sb, Tb, ec, qc, Ac, Eb, Fb, Ed, Rb, Zb, ac);
                o1(1, Wa, yc, zc, Bc, kc, nc);
                o1(1, Xa, Ab, Bb, Cc, bc, cc);
                o1(2, Ya, rc, sc, vc, wc, fc, gc);
                o1(2, Za, hc, jc, lc, mc, oc, pc, tc, uc, bl, kl);
                o1(2, ab, dl, fl);
                o1(1, Oa, de, ee);
                o1(1, Pa, le);
                o1(1, Qa, je, ke);
                o1(1, Ra, lk);
                o1(1, Sa, Dc);
                o1(1, za, xd, Cd, Id, Md);
            }
            int i12 = um[i10];
            if (i12 != 0) {
                int i13 = 65535 & i12;
                int i14 = i12 >> 16;
                int i15 = oa;
                if (i14 != 2) {
                    if (i14 != 3) {
                        return Integer.valueOf(u0(i13, rxbVar));
                    }
                    return Integer.valueOf(hp2.k(u0(i13, rxbVar), u0(i15, rxbVar)));
                }
                return Integer.valueOf(hp2.k(u0(i13, rxbVar), hp2.k(u0(Fa, rxbVar), u0(i15, rxbVar))));
            }
            return null;
        }
        return null;
    }

    public static void x1(uxb uxbVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = uxbVar.c0.size();
                int max = Math.max(0, size - uxbVar.X);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    txb txbVar = (txb) uxbVar.c0.get(i10);
                    int i11 = txbVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(txbVar.c);
                        serializedData.writeInt32(txbVar.d);
                        serializedData.writeInt32(txbVar.e);
                        serializedData.writeInt32(txbVar.f);
                        serializedData.writeInt32(txbVar.g);
                        serializedData.writeInt32(txbVar.h);
                        serializedData.writeBool(txbVar.i);
                        serializedData.writeInt64(txbVar.j);
                        serializedData.writeInt64(txbVar.k);
                        serializedData.writeInt64(txbVar.l);
                        serializedData.writeInt64(txbVar.m);
                        serializedData.writeInt32(txbVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(txbVar.p);
                        serializedData.writeBool(txbVar.q);
                        serializedData.writeString(txbVar.o);
                        if (txbVar.r != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        serializedData.writeBool(z15);
                        if (txbVar.r != null) {
                            serializedData.writeInt32(txbVar.t);
                            txbVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + uxbVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    ov7.e().k(ov7.v4, new Object[0]);
                }
                if (z13) {
                    ij7.s1(wkc.t0).K4(uxbVar, uxbVar.i(false));
                }
            }
            edit.putInt("accent_current_" + uxbVar.d, uxbVar.Z);
            edit.commit();
        } else {
            if (uxbVar.a0 != -1) {
                if (z11) {
                    txb txbVar2 = (txb) uxbVar.b0.get(uxbVar.Z);
                    uxbVar.b0.remove(txbVar2.a);
                    uxbVar.c0.remove(txbVar2);
                    TLRPC.TL_theme tL_theme = txbVar2.r;
                    if (tL_theme != null) {
                        uxbVar.d0.remove(tL_theme.id);
                    }
                }
                uxbVar.Z = uxbVar.a0;
                txb i12 = uxbVar.i(false);
                if (i12 != null) {
                    uxbVar.j0 = i12.y;
                } else {
                    uxbVar.j0 = null;
                }
            }
            if (I == uxbVar) {
                r1(false, false);
            }
        }
        uxbVar.a0 = -1;
    }

    public static int y(uxb uxbVar, int i10, int i11) {
        int i12;
        if (i10 != 0 && (i12 = uxbVar.Y) != 0 && i10 != i12 && (!uxbVar.T || uxbVar.Z != n)) {
            float[] N02 = N0(3);
            float[] N03 = N0(4);
            Color.colorToHSV(uxbVar.Y, N02);
            Color.colorToHSV(i10, N03);
            return A(N02, N03, i11, uxbVar.o(), i11);
        }
        return i11;
    }

    public static android.graphics.drawable.Drawable y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vxb.y0():android.graphics.drawable.Drawable");
    }

    public static void y1(int i10, int i11, boolean z10) {
        int i12 = m8;
        int i13 = U6;
        int i14 = Be;
        int i15 = Ae;
        int i16 = ze;
        int i17 = ye;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == X5 || i10 == i13 || i10 == i12 || i10 == G8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = dm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == sd) {
            g(b0);
        } else if (i10 != Wc && i10 != Xc) {
            if (i10 != i17 && i10 != i16 && i10 != i15 && i10 != i14 && i10 != Ce) {
                int i18 = ov7.w4;
                if (i10 == i12) {
                    ov7.e().k(i18, new Object[0]);
                    return;
                } else if (i10 == i13 && Build.VERSION.SDK_INT >= 26) {
                    ov7.e().k(i18, new Object[0]);
                    return;
                } else {
                    return;
                }
            }
            s1(true);
        } else {
            h();
        }
    }

    public static int z(boolean z10, int i10, int i11, int i12, int i13) {
        float[] N02 = N0(3);
        float[] N03 = N0(4);
        Color.colorToHSV(i10, N02);
        Color.colorToHSV(i11, N03);
        return A(N02, N03, i12, z10, i13);
    }

    public static String z0() {
        uxb uxbVar = J;
        if (uxbVar == null) {
            return "";
        }
        String l10 = uxbVar.l();
        if (l10.toLowerCase().endsWith(".attheme")) {
            return l10.substring(0, l10.lastIndexOf(46));
        }
        return l10;
    }

    public static void z1(Drawable drawable, int i10, boolean z10) {
        Drawable drawable2;
        if (!(drawable instanceof lp2)) {
            return;
        }
        if (z10) {
            drawable2 = ((lp2) drawable).b;
        } else {
            drawable2 = ((lp2) drawable).a;
        }
        if (drawable2 instanceof ColorDrawable) {
            ((ColorDrawable) drawable2).setColor(i10);
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }
}
