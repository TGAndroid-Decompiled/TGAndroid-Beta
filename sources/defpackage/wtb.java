package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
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
public abstract class wtb {
    public static int A;
    public static TextPaint[] A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static Drawable A4;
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
    public static WeakReference Am;
    public static int B;
    public static TextPaint[] B0;
    public static boolean B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static Drawable B4;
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
    public static Bitmap Bm;
    public static TextPaint C0;
    public static boolean C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static Drawable C4;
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
    public static int[] Cm;
    public static TextPaint D0;
    public static int D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static Drawable D4;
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
    public static final HashSet Dm;
    public static TextPaint[] E0;
    public static int E1;
    public static TextPaint E2;
    public static im7 E3;
    public static Drawable E4;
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
    public static int Em;
    public static final ArrayList F;
    public static TextPaint F0;
    public static long F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static Drawable F4;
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
    public static final Paint Fm;
    public static final ArrayList G;
    public static TextPaint[] G0;
    public static boolean G1;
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
    public static final Paint Gm;
    public static final HashMap H;
    public static TextPaint H0;
    public static k79 H1;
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
    public static final Paint Hm;
    public static vtb I;
    public static TextPaint I0;
    public static k79 I1;
    public static TextPaint I2;
    public static Drawable I3;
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
    public static final Paint Im;
    public static vtb J;
    public static TextPaint J0;
    public static k79 J1;
    public static TextPaint J2;
    public static Drawable J3;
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
    public static final Paint Jm;
    public static vtb K;
    public static TextPaint K0;
    public static k79 K1;
    public static TextPaint K2;
    public static Drawable K3;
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
    public static final vtb L;
    public static TextPaint L0;
    public static k79 L1;
    public static TextPaint L2;
    public static Drawable L3;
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
    public static vtb M;
    public static TextPaint M0;
    public static k79 M1;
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
    public static k79 N1;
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
    public static k79 O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static Drawable O4;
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
    public static TextPaint P0;
    public static TextPaint P1;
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
    public static TextPaint Q0;
    public static Drawable Q1;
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
    public static Drawable R1;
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
    public static Drawable U0;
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
    public static final int Vl;
    public static int W;
    public static im7 W0;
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
    public static final int Wl;
    public static Bitmap X;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static Drawable X4;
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
    public static final int Xl;
    public static BitmapShader Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static Drawable Y4;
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
    public static final int Yl;
    public static Matrix Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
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
    public static final int Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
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
    public static final int am;
    public static boolean b;
    public static int b0;
    public static Drawable b1;
    public static Paint b2;
    public static TextPaint b3;
    public static Drawable b4;
    public static Drawable b5;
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
    public static final int bm;
    public static int c0;
    public static Drawable c1;
    public static Paint c2;
    public static TextPaint c3;
    public static Drawable c4;
    public static Drawable c5;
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
    public static final int cm;
    public static iv6 d;
    public static Drawable d0;
    public static Drawable d1;
    public static Paint d2;
    public static TextPaint d3;
    public static Drawable d4;
    public static l50 d5;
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
    public static final HashMap dm;
    public static SensorManager e;
    public static Drawable e0;
    public static Drawable e1;
    public static Paint e2;
    public static TextPaint e3;
    public static Drawable e4;
    public static HashMap e5;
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
    public static final HashMap em;
    public static Sensor f;
    public static int f0;
    public static hz9 f1;
    public static Paint f2;
    public static TextPaint f3;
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
    public static final HashMap fm;
    public static boolean g;
    public static String g0;
    public static hz9 g1;
    public static Paint g2;
    public static TextPaint g3;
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
    public static final HashMap gm;
    public static boolean h0;
    public static hz9 h1;
    public static Paint h2;
    public static Drawable h3;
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
    public static final int[] hm;
    public static long i;
    public static boolean i0;
    public static Drawable i1;
    public static Paint i2;
    public static Drawable i3;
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
    public static final SparseIntArray im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static Paint j2;
    public static Drawable j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int j8;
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
    public static final HashSet jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static Paint k2;
    public static uu9 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int k8;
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
    public static final int kk;
    public static final int kl;
    public static SparseIntArray km;
    public static Paint l0;
    public static Drawable l1;
    public static Paint l2;
    public static Drawable l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int l8;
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
    public static SparseIntArray lm;
    public static Paint m0;
    public static Drawable m1;
    public static Paint m2;
    public static r77 m3;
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
    public static SparseIntArray mm;
    public static Paint n0;
    public static Drawable n1;
    public static Paint n2;
    public static r77 n3;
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
    public static boolean nm;
    public static int o;
    public static Paint o0;
    public static Drawable o1;
    public static TextPaint o2;
    public static r77 o3;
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
    public static final ThreadLocal om;
    public static boolean p;
    public static Paint p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static r77 p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int[] p8;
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
    public static final ThreadLocal pm;
    public static float q;
    public static Drawable q1;
    public static TextPaint q2;
    public static r77 q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int[] q8;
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
    public static final int ql;
    public static final ThreadLocal qm;
    public static int r;
    public static Drawable r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static r77 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int[] r8;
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
    public static final ThreadLocal rm;
    public static int s;
    public static Paint s0;
    public static Drawable s1;
    public static TextPaint s2;
    public static r77 s3;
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
    public static final int[] sk;
    public static final int sl;
    public static final ThreadLocal sm;
    public static int t;
    public static Paint t0;
    public static Drawable t1;
    public static TextPaint t2;
    public static r77 t3;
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
    public static q tm;
    public static int u;
    public static Paint u0;
    public static k79 u1;
    public static TextPaint u2;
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
    public static xs9 um;
    public static int v;
    public static Paint v0;
    public static k79 v1;
    public static TextPaint v2;
    public static PorterDuffColorFilter v3;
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
    public static Method vm;
    public static String w;
    public static Paint w0;
    public static k79 w1;
    public static TextPaint w2;
    public static PorterDuffColorFilter w3;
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
    public static k79 x1;
    public static TextPaint x2;
    public static o68 x3;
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
    public static float[] xm;
    public static double y;
    public static Paint y0;
    public static k79 y1;
    public static TextPaint[] y2;
    public static Drawable y3;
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
    public static final int[] yl;
    public static final itb ym;
    public static Paint z0;
    public static k79 z1;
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
    public static final int[] zm;
    public static final int a = lo2.o(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final ew l = new ew((byte) 11);
    public static final ew m = new ew((byte) 12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final Drawable[] q0 = new Drawable[25];
    public static final v7b[] u3 = new v7b[6];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] I4 = new Drawable[2];
    public static final Drawable[] J4 = new Drawable[2];
    public static final Drawable[] K4 = new Drawable[2];
    public static final Drawable[] L4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[] S4 = new Drawable[2];
    public static final Drawable[] T4 = new Drawable[2];
    public static final Drawable[][] U4 = (Drawable[][]) Array.newInstance(Drawable.class, 5, 2);
    public static Path[] Z4 = new Path[2];
    public static Path[] a5 = new Path[3];

    static {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.<clinit>():void");
    }

    public static void A() {
        if (o != 2) {
            if (k) {
                k = false;
                ol.r(m);
            }
            if (j) {
                j = false;
                ol.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(ym, f);
                g = false;
                if (d21.a) {
                    ue4.b("light sensor unregistered");
                }
            }
        }
    }

    public static String A0() {
        vtb vtbVar = J;
        if (vtbVar == null) {
            return "";
        }
        String l10 = vtbVar.l();
        if (l10.toLowerCase().endsWith(".attheme")) {
            return l10.substring(0, l10.lastIndexOf(46));
        }
        return l10;
    }

    public static void A1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof v7b) {
            ((v7b) drawable).b(i10);
        } else if (drawable instanceof im7) {
            ((im7) drawable).a(i10);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof hz9) {
            ((hz9) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static int B(vtb vtbVar, int i10, int i11) {
        int i12;
        if (i10 != 0 && (i12 = vtbVar.Y) != 0 && i10 != i12 && (!vtbVar.T || vtbVar.Z != n)) {
            float[] N02 = N0(3);
            float[] N03 = N0(4);
            Color.colorToHSV(vtbVar.Y, N02);
            Color.colorToHSV(i10, N03);
            return D(N02, N03, i11, vtbVar.o(), i11);
        }
        return i11;
    }

    public static vtb B0() {
        vtb vtbVar = K;
        if (vtbVar != null) {
            return vtbVar;
        }
        return L;
    }

    public static void B1(int i10, Drawable drawable) {
        A1(w0(null, i10, false), drawable);
    }

    public static int C(boolean z10, int i10, int i11, int i12, int i13) {
        float[] N02 = N0(3);
        float[] N03 = N0(4);
        Color.colorToHSV(i10, N02);
        Color.colorToHSV(i11, N03);
        return D(N02, N03, i12, z10, i13);
    }

    public static int C0(int i10) {
        int indexOfKey = km.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = km.valueAt(indexOfKey);
        utb i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] N02 = N0(1);
        float[] N03 = N0(2);
        Color.colorToHSV(I.Y, N02);
        Color.colorToHSV(i11.c, N03);
        return D(N02, N03, valueAt, I.o(), valueAt);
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

    public static int D(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        int min;
        int min2;
        float[] fArr3 = xm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            xm = fArr3;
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
        float B10 = ol.B(i10);
        float B11 = ol.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float d10 = my6.d(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * d10);
        int green = (int) (Color.green(HSVToColor) * d10);
        int blue = (int) (Color.blue(HSVToColor) * d10);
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

    public static int D0(int i10) {
        int i11 = hm[i10];
        if (i11 == 0) {
            int i12 = im.get(i10, -1);
            if (i12 != -1) {
                return D0(i12);
            }
            if ((i10 < qb || i10 >= xb) && i10 != D9 && i10 != N9 && i10 != E9 && i10 != Ge && i10 != He) {
                return -65536;
            }
            return 0;
        }
        return i11;
    }

    public static void D1(eg0 eg0Var, float f10, float f11, float f12, float f13) {
        if (np8.A(eg0Var)) {
            int numberOfLayers = eg0Var.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = eg0Var.getDrawable(i10);
                if (drawable instanceof stb) {
                    stb stbVar = (stb) drawable;
                    float[] fArr = stbVar.b;
                    float M10 = ol.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = ol.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = ol.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = ol.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    stbVar.c = true;
                    stbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static void E(boolean z10) {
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
                    ol.r(m);
                }
                if (j) {
                    j = false;
                    ol.r(l);
                }
            }
            A();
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

    public static q E0() {
        q qVar = tm;
        if (qVar == null) {
            q qVar2 = new q();
            tm = qVar2;
            return qVar2;
        }
        return qVar;
    }

    public static void E1(eg0 eg0Var, int i10, int i11) {
        if (np8.A(eg0Var)) {
            int numberOfLayers = eg0Var.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = eg0Var.getDrawable(i12);
                if (drawable instanceof stb) {
                    stb stbVar = (stb) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = stbVar.b;
                    float M10 = ol.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = ol.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    stbVar.c = true;
                    stbVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static void F(boolean z10) {
        vtb vtbVar;
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (i11 == 0) {
                        vtbVar = K;
                    } else {
                        vtbVar = J;
                    }
                    if (vtbVar != null && xgc.h(vtbVar.F).o()) {
                        utb i12 = vtbVar.i(false);
                        TLRPC.TL_theme tL_theme = vtbVar.G;
                        if (tL_theme != null) {
                            i10 = vtbVar.F;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = xgc.t0;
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
                            ConnectionsManager.getInstance(i10).sendRequest(gettheme, new ss8(i12, vtbVar, tL_theme, (byte) 25));
                        }
                    }
                }
            }
        }
    }

    public static int F0(int i10) {
        return w0(null, i10, true);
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

    public static void G(SparseIntArray sparseIntArray, vtb vtbVar) {
        if (vtbVar != null && vtbVar.k0 == -1) {
            int i10 = d6;
            if (lo2.h(lo2.f(0.5f, G0(sparseIntArray, i10), G0(sparseIntArray, i10))) < 0.5d) {
                vtbVar.k0 = 1;
            } else {
                vtbVar.k0 = 0;
            }
        }
    }

    public static int G0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        return hm[i10];
    }

    public static void G1(vtb vtbVar, utb utbVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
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
                if (vtbVar == null) {
                    String q02 = q0(themeSettings);
                    if (q02 != null && (vtbVar = (vtb) hashMap.get(q02)) != null) {
                        utbVar = (utb) vtbVar.d0.get(tL_theme.id);
                    } else {
                        return;
                    }
                }
                if (utbVar != null) {
                    TLRPC.TL_theme tL_theme2 = utbVar.r;
                    if (tL_theme2 != null) {
                        vtbVar.d0.remove(tL_theme2.id);
                    }
                    utbVar.r = tL_theme;
                    utbVar.t = i10;
                    vtbVar.d0.put(tL_theme.id, utbVar);
                    if (!vtb.a(utbVar, themeSettings)) {
                        vtb.g(utbVar, themeSettings);
                        vtb vtbVar2 = I;
                        if (vtbVar2 == vtbVar && vtbVar2.Z == utbVar.a) {
                            r1(false, false);
                            vtb vtbVar3 = I;
                            if (J == vtbVar3) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            I1(vtbVar3, z12, -1, null);
                        }
                    }
                    TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                    if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.motion) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    utbVar.q = z11;
                    vtbVar.U = false;
                } else {
                    return;
                }
            } else {
                if (vtbVar != null) {
                    str = vtbVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    vtbVar = (vtb) hashMap.get(str);
                }
                if (vtbVar == null) {
                    return;
                }
                vtbVar.G = tL_theme;
                vtbVar.a = tL_theme.title;
                File file = new File(vtbVar.b);
                File file2 = new File(a.h(), ig4.o(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        ol.E(file, file2);
                        vtbVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        ue4.g(e10, true);
                    }
                }
                if (z10) {
                    vtbVar.H = false;
                    vtbVar.h0 = null;
                    vtbVar.i0 = null;
                    ds7.f(vtbVar.F).a(vtbVar, ds7.Y1);
                    ds7.f(vtbVar.F).a(vtbVar, ds7.Z1);
                    pe4 H10 = pe4.H(vtbVar.F);
                    TLRPC.TL_theme tL_theme3 = vtbVar.G;
                    H10.Z(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    vtbVar.U = false;
                }
                hashMap.put(vtbVar.k(), vtbVar);
            }
            w1(true, false);
        }
    }

    public static defpackage.rn2 H(defpackage.vtb r18, defpackage.qtb r19, android.util.SparseIntArray r20, java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, boolean r26, boolean r27, boolean r28, boolean r29, org.telegram.tgnet.TLRPC.Document r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.H(vtb, qtb, android.util.SparseIntArray, java.lang.String, java.lang.String, int, int, int, boolean, boolean, boolean, boolean, org.telegram.tgnet.TLRPC$Document, boolean):rn2");
    }

    public static eg0 H0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, b0(i10, -1));
    }

    public static void H1(vtb vtbVar) {
        Collections.sort(vtbVar.c0, new xsa((byte) 6));
    }

    public static rn2 I(vtb vtbVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        boolean z11;
        String str2;
        boolean z12;
        float f10;
        float f11;
        if (vtbVar.T && vtbVar.Z == n) {
            z11 = true;
        } else {
            z11 = false;
        }
        utb i11 = vtbVar.i(false);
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
        qtb qtbVar = vtbVar.j0;
        if (qtbVar != null) {
            f11 = qtbVar.k;
        } else if (i11 != null) {
            f11 = i11.p;
        } else {
            f10 = vtbVar.E;
            return H(vtbVar, qtbVar, sparseIntArray, str2, str, km.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
        }
        f10 = f11 * 100.0f;
        return H(vtbVar, qtbVar, sparseIntArray, str2, str, km.get(g5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static String I0() {
        qtb qtbVar = I.j0;
        if (qtbVar != null) {
            return qtbVar.c;
        }
        if (e1()) {
            return "t";
        }
        return "d";
    }

    public static void I1(vtb vtbVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view != null && view.isAttachedToWindow()) {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        } else {
            iArr[0] = ol.q.x / 2;
            iArr[1] = 0;
        }
        ds7.e().k(ds7.w4, vtbVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static void J(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        float f12;
        Drawable[] drawableArr;
        O();
        if (!z10 && m3 == null) {
            Resources resources = context.getResources();
            h3 = resources.getDrawable(2131232824);
            l3 = resources.getDrawable(2131231754).mutate();
            m3 = new r77(0, false, false, null);
            n3 = new r77(0, false, true, null);
            o3 = new r77(0, true, false, null);
            p3 = new r77(0, true, true, null);
            q3 = new r77(1, false, false, null);
            r3 = new r77(1, false, true, null);
            s3 = new r77(1, true, false, null);
            t3 = new r77(1, true, true, null);
            o68 o68Var = new o68();
            x3 = o68Var;
            o68Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            x3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            x3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            x3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            x3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            x3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            x3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            y3 = resources.getDrawable(2131232099).mutate();
            z3 = resources.getDrawable(2131232099).mutate();
            A3 = resources.getDrawable(2131232099).mutate();
            B3 = resources.getDrawable(2131232099).mutate();
            F3 = resources.getDrawable(2131232099).mutate();
            H3 = resources.getDrawable(2131232099).mutate();
            C3 = resources.getDrawable(2131232185).mutate();
            D3 = resources.getDrawable(2131232185).mutate();
            G3 = resources.getDrawable(2131232186).mutate();
            I3 = resources.getDrawable(2131232186).mutate();
            E3 = new im7();
            L3 = resources.getDrawable(2131231316).mutate();
            M3 = resources.getDrawable(2131232432).mutate();
            N3 = resources.getDrawable(2131232432).mutate();
            O3 = resources.getDrawable(2131232432).mutate();
            P3 = resources.getDrawable(2131232432).mutate();
            Q3 = resources.getDrawable(2131232340).mutate();
            R3 = resources.getDrawable(2131232340).mutate();
            S3 = resources.getDrawable(2131232340).mutate();
            T3 = resources.getDrawable(2131232340).mutate();
            U3 = resources.getDrawable(2131232304).mutate();
            V3 = resources.getDrawable(2131232304).mutate();
            W3 = resources.getDrawable(2131232304).mutate();
            X3 = resources.getDrawable(2131232304).mutate();
            Z3 = resources.getDrawable(2131232304).mutate();
            Y3 = resources.getDrawable(2131232304).mutate();
            a4 = resources.getDrawable(2131232432).mutate();
            b4 = resources.getDrawable(2131232340).mutate();
            J3 = resources.getDrawable(2131232432).mutate();
            K3 = resources.getDrawable(2131232340).mutate();
            c4 = resources.getDrawable(2131232049).mutate();
            d4 = resources.getDrawable(2131232049).mutate();
            e4 = resources.getDrawable(2131232049).mutate();
            f4 = resources.getDrawable(2131232049).mutate();
            g4 = resources.getDrawable(2131232822);
            h4 = resources.getDrawable(2131232198).mutate();
            i4 = resources.getDrawable(2131232198).mutate();
            j4 = resources.getDrawable(2131232444);
            k4 = resources.getDrawable(2131231632).mutate();
            l4 = resources.getDrawable(2131231316);
            Drawable mutate = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr2 = G4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr3 = H4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr4 = I4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(2131230997).mutate();
            Drawable[] drawableArr5 = J4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(2131230996).mutate();
            drawableArr3[1] = resources.getDrawable(2131230996).mutate();
            drawableArr4[1] = resources.getDrawable(2131230996).mutate();
            drawableArr5[1] = resources.getDrawable(2131230996).mutate();
            O4 = resources.getDrawable(2131230995).mutate();
            P4 = resources.getDrawable(2131230994).mutate();
            Q4 = resources.getDrawable(2131230994).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = M4;
                if (i10 >= 2) {
                    break;
                }
                K4[i10] = resources.getDrawable(2131232582).mutate();
                L4[i10] = resources.getDrawable(2131232583).mutate();
                drawableArr[i10] = resources.getDrawable(2131232130).mutate();
                N4[i10] = resources.getDrawable(2131232325).mutate();
                i10++;
            }
            V4 = resources.getDrawable(2131231942).mutate();
            W4 = resources.getDrawable(2131231942).mutate();
            X4 = resources.getDrawable(2131231940).mutate();
            Y4 = resources.getDrawable(2131231940).mutate();
            m4 = resources.getDrawable(2131230896);
            n4 = resources.getDrawable(2131230901);
            o4 = resources.getDrawable(2131230900);
            v4 = resources.getDrawable(2131230899);
            x4 = resources.getDrawable(2131230898);
            w4 = resources.getDrawable(2131230895);
            y4 = resources.getDrawable(2131230902);
            z4 = resources.getDrawable(2131230897);
            A4 = resources.getDrawable(2131232533);
            B4 = resources.getDrawable(2131232261);
            C4 = resources.getDrawable(2131232262);
            D4 = resources.getDrawable(2131232067);
            E4 = resources.getDrawable(2131231232);
            F4 = resources.getDrawable(2131231233);
            p4 = resources.getDrawable(2131231243).mutate();
            R4 = resources.getDrawable(2131232471);
            q4 = resources.getDrawable(2131231093).mutate();
            r4 = resources.getDrawable(2131231092);
            s4 = resources.getDrawable(2131232442).mutate();
            t4 = resources.getDrawable(2131231756).mutate();
            u4 = resources.getDrawable(2131231138);
            int M10 = ol.M(2.0f);
            RectF rectF = new RectF();
            Z4[0] = new Path();
            Z4[0].moveTo(ol.M(7.0f), ol.M(3.0f));
            Z4[0].lineTo(ol.M(14.0f), ol.M(3.0f));
            f10 = 14.0f;
            Z4[0].lineTo(ol.M(21.0f), ol.M(10.0f));
            Z4[0].lineTo(ol.M(21.0f), ol.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(ol.M(21.0f) - i11, ol.M(19.0f) - M10, ol.M(21.0f), ol.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 0.0f, 90.0f, false);
            Z4[0].lineTo(ol.M(6.0f), ol.M(21.0f));
            rectF.set(ol.M(5.0f), ol.M(19.0f) - M10, ol.M(5.0f) + i11, ol.M(19.0f) + M10);
            Z4[0].arcTo(rectF, 90.0f, 90.0f, false);
            Z4[0].lineTo(ol.M(5.0f), ol.M(4.0f));
            rectF.set(ol.M(5.0f), ol.M(3.0f), ol.M(5.0f) + i11, ol.M(3.0f) + i11);
            Z4[0].arcTo(rectF, 180.0f, 90.0f, false);
            Z4[0].close();
            Z4[1] = new Path();
            Z4[1].moveTo(ol.M(14.0f), ol.M(5.0f));
            Z4[1].lineTo(ol.M(19.0f), ol.M(10.0f));
            Z4[1].lineTo(ol.M(14.0f), ol.M(10.0f));
            Z4[1].close();
            b5 = resources.getDrawable(2131231113).mutate();
            c5 = resources.getDrawable(2131232353).mutate();
            Drawable[][] drawableArr6 = U4;
            drawableArr6[0][0] = M(ol.M(44.0f), 2131232356);
            drawableArr6[0][1] = M(ol.M(44.0f), 2131232356);
            drawableArr6[1][0] = M(ol.M(44.0f), 2131232355);
            drawableArr6[1][1] = M(ol.M(44.0f), 2131232355);
            drawableArr6[2][0] = M(ol.M(44.0f), 2131232354);
            drawableArr6[2][1] = M(ol.M(44.0f), 2131232354);
            drawableArr6[3][0] = M(ol.M(44.0f), 2131232352);
            drawableArr6[3][1] = M(ol.M(44.0f), 2131232352);
            drawableArr6[4][0] = M(ol.M(44.0f), 2131232351);
            drawableArr6[4][1] = M(ol.M(44.0f), 2131232351);
            po2 M11 = M(ol.M(44.0f), 2131232106);
            Drawable[] drawableArr7 = T4;
            drawableArr7[0] = M11;
            drawableArr7[1] = M(ol.M(44.0f), 2131232106);
            Drawable mutate5 = resources.getDrawable(2131232217).mutate();
            Drawable[] drawableArr8 = S4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(2131232217).mutate();
            i3 = z00.e(context, 2131231035);
            j3 = z00.e(context, 2131232748);
            uu9 uu9Var = new uu9((byte) 0);
            Paint paint = new Paint(1);
            uu9Var.b = paint;
            paint.setShadowLayer(ol.M(4.0f), 0.0f, 0.0f, 1593835520);
            k3 = uu9Var;
            dm.clear();
            em.clear();
            Drawable drawable = x4;
            int i12 = bd;
            c("drawableBotInline", drawable, i12);
            c("drawableBotWebView", y4, i12);
            c("drawableBotLock", A4, i12);
            c("drawableBotLink", v4, i12);
            c("drawable_botInvite", z4, i12);
            c("drawableGoIcon", u4, i12);
            c("drawableCommentSticker", C4, i12);
            c("drawableMsgError", j4, xd);
            c("drawableMsgIn", m3, -1);
            c("drawableMsgInSelected", n3, -1);
            c("drawableMsgInMedia", q3, -1);
            c("drawableMsgInMediaSelected", r3, -1);
            c("drawableMsgInInstant", h4, ud);
            c("drawableMsgOut", o3, -1);
            c("drawableMsgOutSelected", p3, -1);
            c("drawableMsgOutMedia", s3, -1);
            c("drawableMsgOutMediaSelected", t3, -1);
            Drawable drawable2 = drawableArr4[0];
            int i13 = Mb;
            c("drawableMsgOutCallAudio", drawable2, i13);
            Drawable drawable3 = drawableArr5[0];
            int i14 = Nb;
            c("drawableMsgOutCallAudioSelected", drawable3, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", y3, Ab);
            c("drawableMsgOutCheckSelected", z3, Bb);
            Drawable drawable4 = A3;
            int i15 = Cb;
            c("drawableMsgOutCheckRead", drawable4, i15);
            Drawable drawable5 = B3;
            int i16 = Db;
            c("drawableMsgOutCheckReadSelected", drawable5, i16);
            c("drawableMsgOutHalfCheck", C3, i15);
            c("drawableMsgOutHalfCheckSelected", D3, i16);
            c("drawableMsgOutInstant", i4, i13);
            c("drawableMsgOutMenu", e4, Kb);
            c("drawableMsgOutMenuSelected", f4, Lb);
            Drawable drawable6 = W3;
            int i17 = Ib;
            c("drawableMsgOutPinned", drawable6, i17);
            Drawable drawable7 = X3;
            int i18 = Jb;
            c("drawableMsgOutPinnedSelected", drawable7, i18);
            c("drawableMsgOutReplies", S3, i17);
            c("drawableMsgOutReplies", T3, i18);
            c("drawableMsgOutViews", O3, i17);
            c("drawableMsgOutViewsSelected", P3, i18);
            Drawable drawable8 = H3;
            int i19 = Zc;
            c("drawableMsgStickerCheck", drawable8, i19);
            c("drawableMsgStickerHalfCheck", I3, i19);
            c("drawableMsgStickerPinned", Y3, i19);
            c("drawableMsgStickerReplies", K3, i19);
            c("drawableMsgStickerViews", J3, i19);
            c("drawableReplyIcon", r4, i12);
            c("drawableCloseIcon", s4, i12);
            c("drawableMoreIcon", t4, i12);
            c("drawableShareIcon", q4, i12);
            c("drawableMuteIcon", k4, fd);
            c("drawableLockIcon", l4, gd);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ob);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], Bd);
            j(z10, false);
        } else {
            f10 = 14.0f;
            f11 = 3.0f;
        }
        if (!z10 && (textPaint = C2) != null) {
            textPaint.setTextSize(ol.M(12.0f));
            D2.setTextSize(ol.M(12.0f));
            E2.setTextSize(ol.M(11.0f));
            G2.setTextSize(ol.M(15.0f));
            H2.setTextSize(ol.M(15.0f));
            I2.setTextSize(ol.M(13.0f));
            N2.setTextSize(ol.M(12.0f));
            F2.setTextSize(ol.M(12.0f));
            O2.setTextSize(ol.M(16.0f));
            P2.setTextSize(ol.M(15.0f));
            Q2.setTextSize(ol.M(15.0f));
            R2.setTextSize(ol.M(15.0f));
            S2.setTextSize(ol.M(13.0f));
            J2.setTextSize(ol.M(12.0f));
            W2.setTextSize(ol.M(f12));
            Y2.setTextSize(ol.M(f12));
            Z2.setTextSize(ol.M(f12));
            float f13 = (((lka.R0 << 1) + 10) / f11) - 1.0f;
            d3.setTextSize(ol.M(f13));
            X2.setTextSize(ol.M(f12));
            U2.setTextSize(ol.M(f13));
            V2.setTextSize(ol.M(12.0f));
            T2.setTextSize(ol.M(12.0f));
            K2.setTextSize(ol.M(13.0f));
            L2.setTextSize(ol.M(13.0f));
            M2.setTextSize(ol.M(13.0f));
            X1.setStrokeWidth(ol.M(1.0f));
            Z1.setStrokeWidth(ol.M(1.1f));
            s2.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
            t2.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
            u2.setTextSize(ol.M(Math.max(16, lka.R0) - 3));
            v2.setTextSize(ol.M(Math.max(16, lka.R0)));
            f3.setTextSize(ol.M(15.0f));
            g3.setTextSize(ol.M(13.0f));
            k2.setStrokeWidth(ol.M(f11));
            l2.setStrokeWidth(ol.M(2.33f));
            e3.setTextSize(ol.M(f10));
            e3.setTypeface(ol.o());
        }
    }

    public static eg0 J0(int i10, int i11, rtb rtbVar) {
        if (i11 >= 0) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(v0(i11, rtbVar)), new ColorDrawable(-1));
        }
        return f0(i10, 2, -1);
    }

    public static int J1(SparseIntArray sparseIntArray) {
        int i10 = vb;
        int i11 = wb;
        int i12 = rb;
        int[] iArr = {i12, ub, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, hm[i18]);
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

    public static ShapeDrawable K(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static eg0 K0(rtb rtbVar, boolean z10) {
        int v02 = v0(i6, rtbVar);
        if (z10) {
            return J0(v02, d6, rtbVar);
        }
        return f0(v02, 2, -1);
    }

    public static void K1(e eVar) {
        String M02;
        if (o != 0) {
            if (eVar != null) {
                try {
                    b41 b02 = b41.b0(eVar);
                    if (o == 3) {
                        M02 = of6.M0(2131753770, "AutoNightSystemModeOff");
                    } else {
                        M02 = of6.M0(2131753775, "AutoNightModeOff");
                    }
                    b02.J(2131623938, M02, of6.M0(2131745210, "Settings"), 5000, false, new mx8(eVar, (byte) 27)).j();
                } catch (Exception e10) {
                    ue4.g(e10, true);
                }
            }
            o = 0;
            u1();
            A();
        }
    }

    public static ShapeDrawable L(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static eg0 L0(boolean z10) {
        int w02 = w0(null, i6, false);
        if (z10) {
            return J0(w02, d6, null);
        }
        return f0(w02, 2, -1);
    }

    public static void L1(s87 s87Var) {
        l50 l50Var = d5;
        if (l50Var == null) {
            return;
        }
        if (l50Var.i != null && s87Var != null) {
            HashMap hashMap = e5;
            if (hashMap == null) {
                hashMap = new HashMap();
                e5 = hashMap;
            }
            hashMap.put(s87Var, d5);
            d5.d(false, null);
            ol.e3(new du1(s87Var, (byte) 3), 200L);
            d5 = null;
            return;
        }
        l50Var.i = null;
    }

    public static po2 M(int i10, int i11) {
        Drawable drawable;
        if (i11 != 0) {
            drawable = z00.e(a.b, i11);
        } else {
            drawable = null;
        }
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        po2 po2Var = new po2(shapeDrawable, drawable);
        po2Var.h = i10;
        po2Var.n = i10;
        return po2Var;
    }

    public static Drawable M0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (vm == null) {
            try {
                vm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = vm;
        if (method != null) {
            try {
                return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static boolean M1(int i10, int i11) {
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

    public static eg0 N(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new htb(i11, i12));
    }

    public static float[] N0(int i10) {
        ThreadLocal threadLocal;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        threadLocal = sm;
                    } else {
                        threadLocal = rm;
                    }
                } else {
                    threadLocal = qm;
                }
            } else {
                threadLocal = pm;
            }
        } else {
            threadLocal = om;
        }
        float[] fArr = (float[]) threadLocal.get();
        if (fArr == null) {
            float[] fArr2 = new float[3];
            threadLocal.set(fArr2);
            return fArr2;
        }
        return fArr;
    }

    public static void O() {
        P();
        if (C2 == null) {
            C2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            D2 = textPaint;
            TextPaint i10 = cn9.i(textPaint, 1);
            E2 = i10;
            TextPaint i11 = cn9.i(i10, 1);
            G2 = i11;
            i11.setTypeface(ol.o());
            S1 = new Paint(1);
            Paint paint = new Paint(1);
            T1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = T1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            H2 = textPaint2;
            I2 = cn9.i(textPaint2, 1);
            Paint paint3 = new Paint();
            U1 = paint3;
            paint3.setPathEffect(ca6.c());
            Paint paint4 = new Paint();
            V1 = paint4;
            paint4.setPathEffect(ca6.c());
            Paint paint5 = new Paint();
            W1 = paint5;
            paint5.setPathEffect(ca6.c());
            Paint paint6 = new Paint(1);
            k2 = paint6;
            paint6.setStrokeCap(cap);
            k2.setStyle(style);
            k2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            l2 = paint7;
            paint7.setStrokeCap(cap);
            l2.setStyle(style);
            N2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            F2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            O2 = textPaint4;
            P2 = cn9.i(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            Q2 = textPaint5;
            TextPaint i12 = cn9.i(textPaint5, 1);
            R2 = i12;
            S2 = cn9.i(i12, 1);
            J2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            K2 = textPaint6;
            L2 = cn9.i(textPaint6, 1);
            T2 = new TextPaint(1);
            U2 = new TextPaint(1);
            V2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            W2 = textPaint7;
            X2 = cn9.i(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            Y2 = textPaint8;
            Z2 = cn9.i(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            d3 = textPaint9;
            c3 = cn9.i(textPaint9, 1);
            e3 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            M2 = textPaint10;
            textPaint10.setTypeface(ol.o());
            Paint paint8 = new Paint(1);
            X1 = paint8;
            paint8.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Paint paint9 = new Paint(1);
            Z1 = paint9;
            paint9.setStyle(style);
            Z1.setStrokeCap(cap);
            a2 = new Paint(1);
            b2 = new Paint(1);
            c2 = new Paint(1);
            Paint paint10 = new Paint(1);
            d2 = paint10;
            paint10.setStyle(style);
            d2.setStrokeCap(cap);
            s2 = new TextPaint(1);
            t2 = new TextPaint(1);
            u2 = new TextPaint(1);
            TextPaint i13 = cn9.i(s2, 1);
            v2 = i13;
            i13.setTypeface(ol.o());
            Paint paint11 = new Paint(1);
            h2 = paint11;
            paint11.setColor(352321536);
            i2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            f3 = textPaint11;
            g3 = cn9.i(textPaint11, 1);
            j2 = new Paint();
            new Paint(1);
            m2 = new Paint(1);
            n2 = new Paint(1);
            e2 = new Paint(1);
            f2 = new Paint(7);
            g2 = new Paint(7);
            d(yd, e2, "paintChatMessageBackgroundSelected");
            Paint paint12 = f2;
            int i14 = cd;
            d(i14, paint12, "paintChatActionBackground");
            d(i14, h2, "paintChatActionBackgroundDarken");
            d(dd, g2, "paintChatActionBackgroundSelected");
            TextPaint textPaint12 = s2;
            int i15 = Zc;
            d(i15, textPaint12, "paintChatActionText");
            d(i15, t2, "paintChatActionText2");
            d(i15, u2, "paintChatActionText3");
            d(Ed, Q2, "paintChatBotButton");
            d(Je, j2, "paintChatComposeBackground");
            d(nd, i2, "paintChatTimeBackground");
        }
    }

    public static vtb O0(String str) {
        return (vtb) H.get(str);
    }

    public static void P() {
        synchronized (c) {
            if (o2 == null) {
                o2 = new TextPaint(1);
                x2 = new TextPaint(1);
                y2 = new TextPaint[6];
                z2 = new TextPaint(1);
                A2 = new TextPaint(1);
                B2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                w2 = textPaint;
                textPaint.setTypeface(ol.o());
                TextPaint textPaint2 = new TextPaint(1);
                W2 = textPaint2;
                textPaint2.setTypeface(ol.o());
                TextPaint textPaint3 = new TextPaint(1);
                Y2 = textPaint3;
                textPaint3.setTypeface(ol.o());
                Z2 = new TextPaint(1);
                a3 = new TextPaint(1);
                b3 = new TextPaint(1);
                c3 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                d3 = textPaint4;
                textPaint4.setTypeface(ol.o());
                X2 = new TextPaint(1);
                U2 = new TextPaint(1);
                T2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                p2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                q2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                r2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                V2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = y2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    y2[i10].setTextSize(ol.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    z2.setTextSize(ol.M(46.0f));
                    A2.setTextSize(ol.M(38.0f));
                    B2.setTextSize(ol.M(30.0f));
                    o2.setTextSize(ol.M(lka.R0));
                    x2.setTextSize(ol.M(14.0f));
                    w2.setTextSize(ol.M(15.0f));
                    float f10 = ((lka.R0 << 1) + 10) / 3.0f;
                    W2.setTextSize(ol.M(f10));
                    Y2.setTextSize(ol.M(f10));
                    Z2.setTextSize(ol.M(f10));
                    float f11 = f10 - 1.0f;
                    a3.setTextSize(ol.M(f11));
                    b3.setTextSize(ol.M(f10));
                    V2.setTextSize(ol.M(12.0f));
                    d3.setTextSize(ol.M(f11));
                    c3.setTextSize(ol.M(f10 - 2.0f));
                    X2.setTextSize(ol.M(f10));
                    U2.setTextSize(ol.M(f11));
                    p2.setTextSize(ol.M(Math.max(Math.min(10, lka.R0 - 1), lka.R0 - 2)));
                    q2.setTextSize(ol.M(Math.max(Math.min(10, lka.R0 - 2), lka.R0 - 3)));
                    r2.setTextSize(ol.M(Math.max(Math.min(10, lka.R0 - 2), lka.R0 - 5)));
                }
            }
        }
    }

    public static Drawable P0(String str) {
        return (Drawable) dm.get(str);
    }

    public static void Q(Context context) {
        if (j0 == null) {
            Paint paint = new Paint();
            j0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            k0 = paint2;
            paint2.setStrokeWidth(1.0f);
            p0 = new Paint(1);
            Paint paint3 = new Paint(1);
            n0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            n0.setStrokeWidth(ol.M(2.0f));
            n0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            m0 = paint4;
            paint4.setColor(0);
            m0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            o0 = new Paint(1);
            Paint paint5 = new Paint();
            l0 = paint5;
            paint5.setPathEffect(ca6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(2131231005);
            Drawable[] drawableArr = q0;
            drawableArr[0] = drawable;
            drawableArr[1] = resources.getDrawable(2131231220);
            drawableArr[2] = resources.getDrawable(2131232170);
            drawableArr[3] = resources.getDrawable(2131232172);
            drawableArr[4] = resources.getDrawable(2131232168);
            drawableArr[5] = resources.getDrawable(2131232167);
            drawableArr[6] = resources.getDrawable(2131232166);
            drawableArr[7] = resources.getDrawable(2131232169);
            drawableArr[8] = resources.getDrawable(2131232171);
            drawableArr[9] = resources.getDrawable(2131232165);
            drawableArr[10] = resources.getDrawable(2131232170);
            drawableArr[11] = resources.getDrawable(2131231004);
            drawableArr[12] = resources.getDrawable(2131232492);
            drawableArr[13] = resources.getDrawable(2131232394);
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
            k79 k79Var = u1;
            if (k79Var != null) {
                k79Var.setCallback(null);
                u1.y(false);
            }
            k79 k79Var2 = v1;
            if (k79Var2 != null) {
                k79Var2.y(false);
            }
            k79 k79Var3 = w1;
            if (k79Var3 != null) {
                k79Var3.y(false);
            }
            k79 k79Var4 = x1;
            if (k79Var4 != null) {
                k79Var4.y(false);
            }
            k79 k79Var5 = y1;
            if (k79Var5 != null) {
                k79Var5.y(false);
            }
            k79 k79Var6 = z1;
            if (k79Var6 != null) {
                k79Var6.y(false);
            }
            u1 = new k79(2131623979, ol.M(36.0f), ol.M(36.0f), false, null);
            v1 = new k79(2131623978, ol.M(36.0f), ol.M(36.0f), false, null);
            w1 = new k79(2131623984, ol.M(36.0f), ol.M(36.0f), false, null);
            x1 = new k79(2131623981, ol.M(36.0f), ol.M(36.0f), false, null);
            y1 = new k79(2131623985, ol.M(36.0f), ol.M(36.0f), false, null);
            z1 = new k79(2131623974, ol.M(30.0f), ol.M(30.0f), false, null);
            H1 = new k79(2131624242, ol.M(36.0f), ol.M(36.0f), false, null);
            I1 = new k79(2131624245, ol.M(36.0f), ol.M(36.0f), false, null);
            L1 = new k79(2131624244, ol.M(36.0f), ol.M(36.0f), false, null);
            M1 = new k79(2131624247, ol.M(36.0f), ol.M(36.0f), false, null);
            J1 = new k79(2131624240, ol.M(36.0f), ol.M(36.0f), false, null);
            O1 = new k79(2131624246, ol.M(36.0f), ol.M(36.0f), false, null);
            N1 = new k79(2131624243, ol.M(36.0f), ol.M(36.0f), false, null);
            K1 = new k79(2131624239, ol.M(28.0f), ol.M(28.0f), false, null);
            k();
        }
    }

    public static Drawable Q0(String str, rtb rtbVar) {
        Drawable drawable;
        if (rtbVar != null) {
            drawable = rtbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return (Drawable) dm.get(str);
    }

    public static ml7 R(int i10, int i11) {
        int i12;
        int i13;
        ml7 ml7Var = new ml7(false, -2368069, -9722489, -2762611, -7817084);
        Bitmap bitmap = null;
        if (i10 > 0 && i11 > 0) {
            i13 = i10;
            i12 = i11;
        } else {
            Point point = ol.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            l1d c10 = z1d.c();
            if (c10 != null) {
                bitmap = c10.a;
            }
            i12 = max;
            i13 = min;
        }
        if (bitmap == null) {
            bitmap = cmb.c(1.0f, 2131623998, i13, i12, -16777216, 2);
        }
        ml7Var.u(34, bitmap);
        ml7Var.v(ml7Var.e());
        return ml7Var;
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
                file2 = p0(str);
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
                                    int d10 = y6f.d(substring);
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
                        ue4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                ue4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } catch (Throwable th3) {
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e11) {
                                ue4.g(e11, true);
                            }
                        }
                        throw th3;
                    }
                }
            }
            sparseIntArray.put(g5, i11);
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            z10 = true;
            ue4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static void S(Context context) {
        Q(context);
        if (K0 == null) {
            TextPaint textPaint = new TextPaint(1);
            K0 = textPaint;
            TextPaint i10 = cn9.i(textPaint, 1);
            L0 = i10;
            i10.setTypeface(ol.o());
            v0 = new Paint(1);
            s0 = new Paint(1);
            z0 = new Paint(1);
        }
        K0.setTextSize(ol.M(12.0f));
        L0.setTextSize(ol.M(13.0f));
        if (A0 == null) {
            Resources resources = context.getResources();
            A0 = new TextPaint[2];
            B0 = new TextPaint[2];
            E0 = new TextPaint[2];
            G0 = new TextPaint[2];
            for (int i11 = 0; i11 < 2; i11++) {
                A0[i11] = new TextPaint(1);
                A0[i11].setTypeface(ol.o());
                B0[i11] = new TextPaint(1);
                B0[i11].setTypeface(ol.o());
                E0[i11] = new TextPaint(1);
                G0[i11] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            C0 = textPaint2;
            TextPaint i12 = cn9.i(textPaint2, 1);
            D0 = i12;
            TextPaint i13 = cn9.i(i12, 1);
            F0 = i13;
            H0 = cn9.i(i13, 1);
            I0 = new TextPaint(1);
            J0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            M0 = textPaint3;
            TextPaint i14 = cn9.i(textPaint3, 1);
            N0 = i14;
            O0 = cn9.i(i14, 1);
            P0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            Q0 = textPaint4;
            textPaint4.setTypeface(ol.o());
            t0 = new Paint();
            u0 = new Paint(1);
            x0 = new Paint(1);
            w0 = new Paint(1);
            y0 = new Paint(1);
            Z0 = resources.getDrawable(2131231635);
            a1 = resources.getDrawable(2131232250);
            S0 = resources.getDrawable(2131231629).mutate();
            R0 = resources.getDrawable(2131231033).mutate();
            T0 = resources.getDrawable(2131231991).mutate();
            U0 = resources.getDrawable(2131231629).mutate();
            V0 = resources.getDrawable(2131231631);
            W0 = new im7();
            X0 = resources.getDrawable(2131231638);
            Y0 = resources.getDrawable(2131231634).mutate();
            b1 = resources.getDrawable(2131231632).mutate();
            c1 = resources.getDrawable(2131231637).mutate();
            d1 = resources.getDrawable(2131231950).mutate();
            e1 = resources.getDrawable(2131232819).mutate();
            f1 = new hz9(0);
            g1 = new hz9(1);
            h1 = new hz9(2);
            i1 = resources.getDrawable(2131232820).mutate();
            m1 = resources.getDrawable(2131231103).mutate();
            n1 = resources.getDrawable(2131231105).mutate();
            o1 = resources.getDrawable(2131231104).mutate();
            p1 = resources.getDrawable(2131231103).mutate();
            q1 = resources.getDrawable(2131231105).mutate();
            r1 = resources.getDrawable(2131231104).mutate();
            j1 = resources.getDrawable(2131231633);
            k1 = resources.getDrawable(2131232304).mutate();
            l1 = resources.getDrawable(2131232304).mutate();
            t1 = resources.getDrawable(2131232249);
            r0 = resources.getDrawable(2131232594);
            RectF rectF = new RectF();
            a5[0] = new Path();
            a5[2] = new Path();
            float M10 = ol.M(12.0f);
            float M11 = ol.M(12.0f);
            rectF.set(M10 - ol.M(5.0f), M11 - ol.M(5.0f), ol.M(5.0f) + M10, ol.M(5.0f) + M11);
            a5[2].arcTo(rectF, -160.0f, -110.0f, true);
            a5[2].arcTo(rectF, 20.0f, -110.0f, true);
            a5[0].moveTo(M10, ol.M(8.0f) + M11);
            a5[0].lineTo(M10, ol.M(2.0f) + M11);
            a5[0].lineTo(ol.M(3.0f) + M10, ol.M(5.0f) + M11);
            a5[0].close();
            a5[0].moveTo(M10, M11 - ol.M(8.0f));
            a5[0].lineTo(M10, M11 - ol.M(2.0f));
            a5[0].lineTo(M10 - ol.M(3.0f), M11 - ol.M(5.0f));
            a5[0].close();
            n();
        }
        F0.setTextSize(ol.M(14.0f));
        H0.setTextSize(ol.M(12.0f));
        I0.setTextSize(ol.M(12.0f));
        I0.setTypeface(ol.o());
        J0.setTextSize(ol.M(12.0f));
        J0.setTypeface(ol.o());
        M0.setTextSize(ol.M(13.0f));
        N0.setTextSize(ol.M(11.0f));
        O0.setTextSize(ol.M(15.0f));
        P0.setTextSize(ol.M(15.0f));
        Q0.setTextSize(ol.M(10.0f));
        C0.setTextSize(ol.M(16.0f));
        D0.setTextSize(ol.M(16.0f));
    }

    public static float S0(float f10) {
        if (f10 < 0.0f && !I.o()) {
            return -f10;
        }
        return f10;
    }

    public static ktb T(Context context) {
        return U(context, w0(null, u5, false), w0(null, v5, false));
    }

    public static Paint T0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return j0;
        }
        return (Paint) fm.get(str);
    }

    public static ktb U(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(2131232703).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(2131232704).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, 16842908}, mutate2);
        stateListDrawable.addState(new int[]{16842908}, mutate2);
        stateListDrawable.addState(StateSet.WILD_CARD, mutate);
        return stateListDrawable;
    }

    public static Paint U0(String str, rtb rtbVar) {
        Paint e10;
        if (rtbVar != null && (e10 = rtbVar.e(str)) != null) {
            return e10;
        }
        return T0(str);
    }

    public static ktb V(Context context, int i10, int i11, int i12) {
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

    public static Drawable V0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = z00.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static eg0 W(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new mtb(i11, i12, i13, i14, f10));
    }

    public static Drawable W0(Context context, int i10, int i11) {
        return V0(context, i10, w0(null, i11, false));
    }

    public static void X(Context context) {
        if (Q1 == null) {
            P1 = new TextPaint(1);
            Resources resources = context.getResources();
            Q1 = resources.getDrawable(2131232819).mutate();
            R1 = resources.getDrawable(2131232820).mutate();
            p();
        }
        P1.setTextSize(ol.M(16.0f));
    }

    public static android.graphics.drawable.Drawable X0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.X0(boolean):android.graphics.drawable.Drawable");
    }

    public static eg0 Y(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new stb(i11, i12));
    }

    public static int Y0(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static eg0 Z(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), c0(ol.M(f10), ol.M(f11), i10), new stb(f10, f11));
    }

    public static String Z0(qtb qtbVar) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (qtbVar == null || TextUtils.isEmpty(qtbVar.c) || qtbVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (qtbVar.i) {
            sb2.append("blur");
        }
        if (qtbVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = qtbVar.d;
        if (i10 == 0) {
            str3 = "https://attheme.org?slug=" + qtbVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (qtbVar.d >> 8)) & 255), Byte.valueOf((byte) (qtbVar.d & 255))).toLowerCase();
            int i11 = qtbVar.e;
            if (i11 != 0) {
                str = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (qtbVar.e >> 8)) & 255), Byte.valueOf((byte) (qtbVar.e & 255))).toLowerCase();
            } else {
                str = null;
            }
            int i12 = qtbVar.f;
            if (i12 != 0) {
                str2 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (qtbVar.f >> 8)) & 255), Byte.valueOf((byte) (qtbVar.f & 255))).toLowerCase();
            } else {
                str2 = null;
            }
            int i13 = qtbVar.g;
            if (i13 != 0) {
                str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (qtbVar.g >> 8)) & 255), Byte.valueOf((byte) (qtbVar.g & 255))).toLowerCase();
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
                        lowerCase = z00.k(sb3, "~", str4);
                    } else {
                        lowerCase = lowerCase + "~" + str + "~" + str2;
                    }
                } else {
                    StringBuilder l10 = z00.l(ig4.p(lowerCase, "-", str), "&rotation=");
                    l10.append(qtbVar.h);
                    lowerCase = l10.toString();
                }
            }
            str3 = "https://attheme.org?slug=" + qtbVar.c + "&intensity=" + ((int) (qtbVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() > 0) {
            StringBuilder l11 = z00.l(str3, "&mode=");
            l11.append(sb2.toString());
            return l11.toString();
        }
        return str3;
    }

    public static int a(float f10, float f11, int i10) {
        float[] N02 = N0(5);
        Color.colorToHSV(i10, N02);
        float f12 = N02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            N02[1] = yze.a(f12 + f10, 0.0f, 1.0f);
        }
        N02[2] = yze.a(N02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static eg0 a0(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new stb(i11, i12, i13, i14));
    }

    public static boolean a1() {
        if (P && I.j0 != null) {
            return true;
        }
        return false;
    }

    public static int b(int i10, int i11) {
        float[] N02 = N0(5);
        Color.colorToHSV(i11, N02);
        float f10 = N02[0];
        float f11 = N02[1];
        Color.colorToHSV(i10, N02);
        N02[0] = f10;
        N02[1] = ol.S1(N02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), N02);
    }

    public static ShapeDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static boolean b1() {
        if (Y != null) {
            return true;
        }
        return false;
    }

    public static void c(String str, Drawable drawable, int i10) {
        dm.put(str, drawable);
        em.put(str, Integer.valueOf(i10));
    }

    public static ShapeDrawable c0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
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
        fm.put(str, paint);
        gm.put(str, Integer.valueOf(i10));
    }

    public static InsetDrawable d0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(ol.O(2.0f), 0.0f, ol.O(0.33f), p1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
    }

    public static boolean d1(int i10) {
        if (lm.indexOfKey(i10) >= 0) {
            return true;
        }
        return false;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = ol;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, p1(0.1f, -1));
            }
        }
        int[] iArr = hm;
        int i11 = ra;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int J12 = J1(sparseIntArray2);
        int i13 = ql;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, w(i12, z10, false));
        }
        int i14 = rl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i12, z10, true));
        }
        int i15 = sl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(J12, z10, false));
        }
        int i16 = tl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, w(J12, z10, true));
        }
        int i17 = ul;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, x(z10, false, true, i12));
        }
        int i18 = vl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, x(z10, true, true, J12));
        }
        int i19 = wl;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, x(z10, false, false, i12));
        }
        int i20 = xl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, x(z10, true, false, J12));
        }
    }

    public static eg0 e0(int i10, int i11) {
        return f0(i10, i11, -1);
    }

    public static boolean e1() {
        vtb vtbVar = I;
        if (!vtbVar.T || vtbVar.Z != n) {
            if (lm.indexOfKey(Ee) < 0 && f0 <= 0 && TextUtils.isEmpty(g0)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = hm;
        int i10 = ra;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int J12 = J1(sparseIntArray2);
        int i12 = il;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, y(i11, z10, false));
        }
        int i13 = jl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, y(J12, z10, true));
        }
        int i14 = kl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, z(i11, z10, false));
        }
        int i15 = ll;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, z(J12, z10, true));
        }
        int i16 = nl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Rb;
            sparseIntArray2.put(i16, p1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = ml;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Pd;
                sparseIntArray2.put(i18, p1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static defpackage.eg0 f0(int r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.f0(int, int, int):eg0");
    }

    public static boolean f1() {
        if (mm != null) {
            return true;
        }
        return false;
    }

    public static void g(Drawable drawable) {
        boolean z10;
        Bitmap bitmap;
        if (e2 == null) {
            return;
        }
        int i10 = lm.get(yd);
        if ((drawable instanceof ml7) && lka.o() != 0 && i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && X != (bitmap = ((ml7) drawable).h)) {
            X = bitmap;
            Bitmap bitmap2 = X;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Y = new BitmapShader(bitmap2, tileMode, tileMode);
            if (Z == null) {
                Z = new Matrix();
            }
        }
        if (Y != null && i10 == 0 && z10) {
            ColorMatrix colorMatrix = new ColorMatrix();
            ol.i(colorMatrix, 2.5f);
            ol.m2(colorMatrix, 0.75f);
            e2.setShader(Y);
            e2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            e2.setAlpha(64);
            return;
        }
        Paint paint = e2;
        if (i10 == 0) {
            i10 = 1073741824;
        }
        paint.setColor(i10);
        e2.setColorFilter(null);
        e2.setShader(null);
    }

    public static eg0 g0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean g1(rtb rtbVar) {
        if (rtbVar != null) {
            return rtbVar.f();
        }
        return lka.C0;
    }

    public static void h() {
        Drawable drawable = d0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static eg0 h0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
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
        if (f2 == null) {
            return;
        }
        W = b0;
        a0 = c0;
        boolean z11 = lka.C0;
        int i17 = cd;
        int i18 = 0;
        if (z11) {
            int w02 = w0(null, ua, false);
            int w03 = w0(null, Ea, false);
            i11 = lo2.k(w03, w02);
            i12 = lo2.k(lo2.o(w03, Math.min(255, Color.alpha(w03) << 1)), w02);
            W = i11;
            a0 = i12;
        } else {
            int indexOfKey = lm.indexOfKey(i17);
            if (indexOfKey >= 0) {
                i10 = lm.valueAt(indexOfKey);
            } else {
                i10 = W;
            }
            i11 = i10;
            int indexOfKey2 = lm.indexOfKey(dd);
            if (indexOfKey2 >= 0) {
                i12 = lm.valueAt(indexOfKey2);
            } else {
                i12 = a0;
            }
        }
        if (!z11 && ((((z10 = drawable instanceof ml7)) || (drawable instanceof BitmapDrawable)) && lka.o() != 0 && fc6.e(32))) {
            if (z10) {
                bitmap = ((ml7) drawable).h;
            } else {
                if (drawable instanceof BitmapDrawable) {
                    WeakReference weakReference = Am;
                    if (weakReference != null && weakReference.get() == drawable) {
                        bitmap = Bm;
                    } else {
                        WeakReference weakReference2 = Am;
                        if (weakReference2 != null) {
                            weakReference2.clear();
                        }
                        Am = null;
                        if (drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
                            Am = new WeakReference(drawable);
                            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                            drawable.setBounds(0, 0, intrinsicWidth, 24);
                            ColorFilter colorFilter = drawable.getColorFilter();
                            ColorMatrix colorMatrix = new ColorMatrix();
                            colorMatrix.setSaturation(1.3f);
                            ol.m2(colorMatrix, 0.94f);
                            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                            drawable.draw(new Canvas(createBitmap));
                            drawable.setColorFilter(colorFilter);
                            Utilities.blurBitmap(createBitmap, 3);
                            Bm = createBitmap;
                            bitmap = createBitmap;
                        } else {
                            Bm = null;
                        }
                    }
                }
                bitmap = null;
            }
            if (X != bitmap) {
                X = bitmap;
                Bitmap bitmap2 = X;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                Y = new BitmapShader(bitmap2, tileMode, tileMode);
                if (Build.VERSION.SDK_INT >= 33) {
                    Y.setFilterMode(2);
                }
                if (Z == null) {
                    Z = new Matrix();
                }
            }
            A1(-1, Y3);
            A1(-1, H3);
            A1(-1, I3);
            A1(-1, J3);
            A1(-1, K3);
            s2.setColor(-1);
            t2.setColor(-1);
            u2.setColor(-1);
            s2.linkColor = -1;
            v2.setColor(-1);
            Q2.setColor(-1);
            A1(-1, C4);
            A1(-1, q4);
            A1(-1, r4);
            A1(-1, u4);
            A1(-1, x4);
            A1(-1, y4);
            A1(-1, A4);
            A1(-1, z4);
            A1(-1, v4);
        } else {
            X = null;
            Y = null;
            if (z11) {
                i15 = Fa;
                i13 = Ga;
                i14 = i15;
            } else {
                int i19 = Zc;
                int i20 = ad;
                i13 = bd;
                i14 = i19;
                i15 = i20;
            }
            B1(i14, Y3);
            B1(i14, H3);
            B1(i14, I3);
            B1(i14, J3);
            B1(i14, K3);
            s2.setColor(w0(null, i14, false));
            t2.setColor(w0(null, i14, false));
            u2.setColor(w0(null, i14, false));
            s2.linkColor = w0(null, i15, false);
            v2.setColor(w0(null, i14, false));
            B1(i13, C4);
            B1(i13, q4);
            B1(i13, r4);
            B1(i13, u4);
            B1(i13, x4);
            B1(i13, y4);
            B1(i13, A4);
            B1(i13, z4);
            B1(i13, v4);
            TextPaint textPaint = Q2;
            if (z11) {
                i16 = Ha;
            } else {
                i16 = Ed;
            }
            textPaint.setColor(w0(null, i16, false));
            Drawable drawable2 = s4;
            if (z11) {
                B1(i13, drawable2);
                B1(i13, t4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = t4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        }
        f2.setColor(i11);
        g2.setColor(i12);
        if (Y != null && (lm.indexOfKey(i17) < 0 || (drawable instanceof ml7) || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (drawable instanceof ml7) {
                float f14 = -0.06f;
                if (((ml7) drawable).o >= 0.0f) {
                    colorMatrix2.setSaturation(1.6f);
                    if (I.o()) {
                        f13 = 0.97f;
                    } else {
                        f13 = 0.92f;
                    }
                    ol.m2(colorMatrix2, f13);
                    if (I.o()) {
                        f14 = 0.12f;
                    }
                    ol.h(colorMatrix2, f14);
                } else {
                    colorMatrix2.setSaturation(1.1f);
                    if (I.o()) {
                        f12 = 0.4f;
                    } else {
                        f12 = 0.8f;
                    }
                    ol.m2(colorMatrix2, f12);
                    if (I.o()) {
                        f14 = 0.08f;
                    }
                    ol.h(colorMatrix2, f14);
                }
            } else {
                colorMatrix2.setSaturation(1.6f);
                if (I.o()) {
                    f10 = 0.9f;
                } else {
                    f10 = 0.84f;
                }
                ol.m2(colorMatrix2, f10);
                if (I.o()) {
                    f11 = -0.04f;
                } else {
                    f11 = 0.06f;
                }
                ol.h(colorMatrix2, f11);
            }
            f2.setFilterBitmap(true);
            f2.setShader(Y);
            f2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
            f2.setAlpha(255);
            g2.setFilterBitmap(true);
            g2.setShader(Y);
            ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
            ol.i(colorMatrix3, 0.26f);
            h1();
            ol.m2(colorMatrix3, 0.92f);
            g2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
            g2.setAlpha(255);
            h2.setAlpha(0);
            return;
        }
        f2.setColorFilter(null);
        f2.setShader(null);
        g2.setColorFilter(null);
        g2.setShader(null);
        Paint paint = h2;
        if (!z11) {
            i18 = 21;
        }
        paint.setAlpha(i18);
    }

    public static eg0 i0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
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

    public static boolean i1() {
        return !I.o();
    }

    public static void j(boolean z10, boolean z11) {
        if (o2 != null && m3 != null && !z10) {
            K2.setColor(w0(null, Ad, false));
            J2.setColor(w0(null, zd, false));
            Q2.setColor(w0(null, Ed, false));
            U1.setColor(w0(null, Ce, false));
            V1.setColor(w0(null, Dc, false));
            W1.setColor(w0(null, De, false));
            b2.setColor(w0(null, wd, false));
            Paint paint = c2;
            int i10 = pa;
            paint.setColor(w0(null, i10, false));
            d2.setColor(w0(null, i10, false));
            TextPaint textPaint = s2;
            int i11 = Zc;
            textPaint.setColor(w0(null, i11, false));
            t2.setColor(w0(null, i11, false));
            u2.setColor(w0(null, i11, false));
            s2.linkColor = w0(null, ad, false);
            v2.setColor(w0(null, i11, false));
            f3.setColor(w0(null, G6, false));
            Paint paint2 = j2;
            int i12 = Je;
            paint2.setColor(w0(null, i12, false));
            i2.setColor(w0(null, nd, false));
            B1(be, h3);
            r77 r77Var = m3;
            int i13 = ra;
            B1(i13, r77Var);
            r77 r77Var2 = n3;
            int i14 = Uc;
            B1(i14, r77Var2);
            B1(i13, q3);
            B1(i14, r3);
            B1(Ab, y3);
            B1(Bb, z3);
            Drawable drawable = A3;
            int i15 = Cb;
            B1(i15, drawable);
            Drawable drawable2 = B3;
            int i16 = Db;
            B1(i16, drawable2);
            B1(i15, C3);
            B1(i16, D3);
            Drawable drawable3 = F3;
            int i17 = jd;
            B1(i17, drawable3);
            B1(i17, G3);
            B1(i11, H3);
            B1(i11, I3);
            B1(i11, J3);
            B1(i11, K3);
            B1(i11, L3);
            Drawable drawable4 = q4;
            int i18 = bd;
            B1(i18, drawable4);
            B1(i18, r4);
            B1(i18, u4);
            B1(i18, x4);
            B1(i18, y4);
            Drawable drawable5 = A4;
            int i19 = gd;
            B1(i19, drawable5);
            B1(i18, z4);
            B1(i18, v4);
            Drawable drawable6 = M3;
            int i20 = od;
            B1(i20, drawable6);
            Drawable drawable7 = N3;
            int i21 = pd;
            B1(i21, drawable7);
            Drawable drawable8 = O3;
            int i22 = Ib;
            B1(i22, drawable8);
            Drawable drawable9 = P3;
            int i23 = Jb;
            B1(i23, drawable9);
            B1(i20, Q3);
            B1(i21, R3);
            B1(i22, S3);
            B1(i23, T3);
            B1(i20, U3);
            B1(i21, V3);
            B1(i22, W3);
            B1(i23, X3);
            Drawable drawable10 = Z3;
            int i24 = qd;
            B1(i24, drawable10);
            B1(i11, Y3);
            B1(i24, a4);
            B1(i24, b4);
            B1(rd, c4);
            B1(sd, d4);
            B1(Kb, e4);
            B1(Lb, f4);
            B1(td, g4);
            Drawable drawable11 = i4;
            int i25 = Mb;
            B1(i25, drawable11);
            Drawable drawable12 = h4;
            int i26 = ud;
            B1(i26, drawable12);
            B1(xd, j4);
            B1(fd, k4);
            B1(i19, l4);
            Drawable drawable13 = m4;
            int i27 = yf;
            B1(i27, drawable13);
            B1(i27, n4);
            B1(i27, o4);
            B1(i26, B4);
            B1(i18, C4);
            B1(i26, D4);
            Drawable drawable14 = E4;
            int i28 = tf;
            B1(i28, drawable14);
            B1(i28, F4);
            for (int i29 = 0; i29 < 2; i29++) {
                B1(i26, G4[i29]);
                B1(vd, H4[i29]);
                B1(i25, I4[i29]);
                B1(Nb, J4[i29]);
            }
            B1(zb, O4);
            Drawable drawable15 = P4;
            int i30 = r7;
            B1(i30, drawable15);
            B1(qa, Q4);
            B1(i30, V4);
            Drawable drawable16 = W4;
            int i31 = uj;
            B1(i31, drawable16);
            B1(i30, X4);
            B1(i31, Y4);
            int i32 = 0;
            while (true) {
                v7b[] v7bVarArr = u3;
                if (i32 >= v7bVarArr.length) {
                    break;
                }
                B1(p9, v7bVarArr[i32]);
                i32++;
            }
            for (int i33 = 0; i33 < 5; i33++) {
                Drawable[][] drawableArr = U4;
                z1(drawableArr[i33][0], w0(null, Ze, false), false);
                z1(drawableArr[i33][0], w0(null, ld, false), true);
                z1(drawableArr[i33][1], w0(null, af, false), false);
                z1(drawableArr[i33][1], w0(null, md, false), true);
            }
            Drawable[] drawableArr2 = T4;
            z1(drawableArr2[0], w0(null, jf, false), false);
            z1(drawableArr2[0], w0(null, kf, false), true);
            z1(drawableArr2[1], w0(null, Hc, false), false);
            z1(drawableArr2[1], w0(null, Ic, false), true);
            Drawable[] drawableArr3 = S4;
            A1(w0(null, hf, false), drawableArr3[0]);
            A1(w0(null, Gc, false), drawableArr3[1]);
            Drawable[] drawableArr4 = M4;
            A1(w0(null, Bd, false), drawableArr4[0]);
            A1(w0(null, Ob, false), drawableArr4[1]);
            Drawable[] drawableArr5 = N4;
            A1(w0(null, i20, false), drawableArr5[0]);
            A1(w0(null, i22, false), drawableArr5[1]);
            B1(Ke, i3);
            B1(i12, j3);
            int i34 = -1;
            if (w0(null, qc, false) == -1) {
                i34 = w0(null, rb, false);
            }
            A1(i34, K4[1]);
            A1(i34, L4[1]);
            A1(w0(null, da, false), R4);
            if (!z11 && !b) {
                h();
                g(d0);
            } else if (lka.C0 && !b) {
                h();
            }
        }
    }

    public static boolean j0(vtb vtbVar, utb utbVar, boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (utbVar == null || vtbVar == null || vtbVar.c0 == null) {
            return false;
        }
        int i10 = utbVar.a;
        if (i10 == vtbVar.Z) {
            z11 = true;
        } else {
            z11 = false;
        }
        vtbVar.b0.remove(i10);
        vtbVar.c0.remove(utbVar);
        TLRPC.TL_theme tL_theme = utbVar.r;
        if (tL_theme != null) {
            vtbVar.d0.remove(tL_theme.id);
        }
        qtb qtbVar = utbVar.y;
        if (qtbVar != null) {
            qtbVar.a();
        }
        if (z11) {
            vtbVar.u(((utb) vtbVar.c0.get(0)).a);
        }
        if (z10) {
            x1(vtbVar, true, false, false, false, false);
            if (utbVar.r != null) {
                yg7 s12 = yg7.s1(utbVar.t);
                if (z11 && vtbVar == J) {
                    z12 = true;
                }
                s12.H4(vtbVar, utbVar, z12, true);
            }
        }
        return z11;
    }

    public static boolean j1(utb utbVar) {
        vtb vtbVar = utbVar.b;
        if (vtbVar != null) {
            if (vtbVar.k().equals("Blue") && utbVar.a == 99) {
                return true;
            }
            if (utbVar.b.k().equals("Day") && utbVar.a == 9) {
                return true;
            }
            if ((utbVar.b.k().equals("Night") || utbVar.b.k().equals("Dark Blue")) && utbVar.a == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void k() {
        Paint paint = j0;
        if (paint == null) {
            return;
        }
        paint.setColor(w0(null, d7, false));
        l0.setColor(w0(null, K6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = q0;
            int length = drawableArr.length;
            int i11 = J7;
            if (i10 < length) {
                B1(i11, drawableArr[i10]);
                i10++;
            } else {
                k79 k79Var = u1;
                k79Var.a0 = true;
                int i12 = M7;
                k79Var.M(w0(null, i12, true), "Arrow1");
                u1.M(w0(null, i12, true), "Arrow2");
                u1.M(w0(null, i11, true), "Box2");
                u1.M(w0(null, i11, true), "Box1");
                u1.j();
                C1 = false;
                u1.F(true);
                k79 k79Var2 = x1;
                k79Var2.a0 = true;
                int i13 = e9;
                k79Var2.M(w0(null, i13, true), "Arrow");
                x1.M(w0(null, i13, true), "Line");
                x1.j();
                k79 k79Var3 = y1;
                k79Var3.a0 = true;
                k79Var3.M(w0(null, i13, true), "Arrow");
                y1.M(w0(null, i13, true), "Line");
                y1.j();
                k79 k79Var4 = z1;
                k79Var4.a0 = true;
                int i14 = c9;
                k79Var4.M(w0(null, i14, true), "Line 1");
                z1.M(w0(null, i14, true), "Line 2");
                z1.M(w0(null, i14, true), "Line 3");
                z1.M(w0(null, i13, true), "Cup Red");
                z1.M(w0(null, i13, true), "Box");
                z1.j();
                B1 = false;
                k79 k79Var5 = v1;
                k79Var5.a0 = true;
                k79Var5.M(w0(null, i14, true), "Arrow");
                v1.M(w0(null, i13, true), "Box2");
                v1.M(w0(null, i13, true), "Box1");
                v1.j();
                A1 = false;
                k79 k79Var6 = w1;
                k79Var6.a0 = true;
                k79Var6.M(w0(null, i13, true), "Arrow1");
                w1.M(w0(null, d9, true), "Arrow2");
                w1.M(w0(null, i13, true), "Box2");
                w1.M(w0(null, i13, true), "Box1");
                w1.j();
                int w02 = w0(null, G6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                v3 = new PorterDuffColorFilter(w02, mode);
                w3 = new PorterDuffColorFilter(w0(null, Wc, false), mode);
                gq8.d().b();
                return;
            }
        }
    }

    public static vtb k0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            vtb vtbVar = new vtb();
            vtbVar.a = str;
            vtbVar.G = tL_theme;
            vtbVar.b = file.getAbsolutePath();
            vtbVar.F = xgc.t0;
            String[] strArr = new String[1];
            G(R0(new File(vtbVar.b), null, strArr), vtbVar);
            if (!TextUtils.isEmpty(strArr[0])) {
                String str2 = strArr[0];
                vtbVar.c = r1d.d(str2).getAbsolutePath();
                Uri parse = Uri.parse(str2);
                vtbVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            vtbVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            vtbVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            vtbVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && ol.R1(queryParameter3.charAt(6))) {
                                vtbVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && ol.R1(queryParameter3.charAt(13))) {
                                vtbVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && ol.R1(queryParameter3.charAt(20))) {
                                vtbVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            vtbVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        vtbVar.E = Utilities.z(queryParameter2).intValue();
                    }
                    if (vtbVar.E == 0) {
                        vtbVar.E = 50;
                    }
                }
                return vtbVar;
            }
            g0 = null;
            return vtbVar;
        } catch (Exception e10) {
            ue4.g(e10, true);
            return null;
        }
    }

    public static void k1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (!zArr[i10]) {
            if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && xgc.h(i10).o()) {
                zArr[i10] = true;
                TL_account.getThemes getthemes = new TL_account.getThemes();
                getthemes.format = "android";
                if (!gw6.d0(i10).B0.isEmpty()) {
                    getthemes.hash = E[i10];
                }
                if (d21.a) {
                    Log.i("theme", "loading remote themes, hash " + getthemes.hash);
                }
                ConnectionsManager.getInstance(i10).sendRequest(getthemes, new cx0(i10, (byte) 4));
            }
        }
    }

    public static void l(boolean z10) {
        vtb vtbVar;
        if (M == null) {
            if (z10) {
                vtb vtbVar2 = I;
                vtb vtbVar3 = J;
                if (vtbVar2 != vtbVar3) {
                    if (vtbVar2 == null || (vtbVar3 != null && vtbVar2.o() != J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        I1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            vtb vtbVar4 = K;
            if (vtbVar4 != null && vtbVar4.o() && o != 0 && (vtbVar = L) != null) {
                vtbVar4 = vtbVar;
            }
            vtb vtbVar5 = I;
            if (vtbVar5 != vtbVar4) {
                if (vtbVar5 == null || (vtbVar4 != null && vtbVar5.o() != vtbVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    I1(vtbVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Paint l0(int i10) {
        Paint paint = Fm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static Bitmap l1(FileInputStream fileInputStream, int i10) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            long j10 = i10;
            fileInputStream.getChannel().position(j10);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                Point point = ol.q;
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
                ue4.g(th2, true);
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
        paint.setShadowLayer(ol.O(1.0f), 0.0f, ol.O(0.33f), a);
    }

    public static Bitmap m0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        jm5 c10 = jm5.c(str);
        l1d d10 = z1d.d(str);
        if (d10 == null && document != null) {
            pe4.H(xgc.t0);
            File L10 = pe4.L(document, null, true, true);
            if (L10.exists()) {
                d10 = z1d.e(c10, new sdb(L10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = xgc.t0;
        gtb gtbVar = new gtb(z10, str, (byte) 0);
        vq3 vq3Var = x1d.e;
        ol.d3(new ihc(i10, str, gtbVar));
        return null;
    }

    public static void m1(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.m1(boolean):void");
    }

    public static void n() {
        if (A0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = p9;
            int i12 = g9;
            int i13 = Z8;
            int i14 = X8;
            if (i10 < 2) {
                A0[i10].setColor(w0(null, i14, false));
                B0[i10].setColor(w0(null, i13, false));
                TextPaint textPaint = E0[i10];
                int w02 = w0(null, i12, false);
                textPaint.linkColor = w02;
                textPaint.setColor(w02);
                G0[i10].setColor(w0(null, i11, false));
                i10++;
            } else {
                C0.setColor(w0(null, i14, false));
                D0.setColor(w0(null, i13, false));
                TextPaint textPaint2 = F0;
                int w03 = w0(null, m9, false);
                textPaint2.linkColor = w03;
                textPaint2.setColor(w03);
                t0.setColor(w0(null, t9, false));
                u0.setColor(w0(null, s9, false));
                H0.setColor(w0(null, q9, false));
                I0.setColor(w0(null, r9, false));
                TextPaint textPaint3 = J0;
                int i15 = Zl;
                textPaint3.setColor(w0(null, i15, false));
                TextPaint textPaint4 = K0;
                int i16 = W8;
                textPaint4.setColor(w0(null, i16, false));
                L0.setColor(w0(null, i16, false));
                TextPaint textPaint5 = M0;
                int i17 = f9;
                textPaint5.setColor(w0(null, i17, false));
                N0.setColor(w0(null, i17, false));
                Paint paint = v0;
                int i18 = U8;
                paint.setColor(w0(null, i18, false));
                Paint paint2 = x0;
                int i19 = V8;
                paint2.setColor(w0(null, i19, false));
                y0.setColor(w0(null, i11, false));
                w0.setColor(w0(null, x9, false));
                O0.setColor(w0(null, p6, false));
                P0.setColor(w0(null, A6, false));
                B1(a9, Z0);
                Drawable drawable = a1;
                int i20 = b9;
                B1(i20, drawable);
                B1(u9, S0);
                B1(G6, R0);
                Drawable drawable2 = U0;
                int i21 = v9;
                B1(i21, drawable2);
                B1(i21, V0);
                B1(w9, W0);
                B1(y9, X0);
                B1(i20, j1);
                B1(i20, k1);
                B1(i15, l1);
                B1(i20, Y0);
                Drawable drawable3 = b1;
                int i22 = B9;
                B1(i22, drawable3);
                B1(i22, c1);
                B1(i22, d1);
                B1(i18, m1);
                B1(Z5, n1);
                B1(qk, o1);
                B1(i19, p1);
                B1(i19, q1);
                B1(i19, r1);
                B1(i12, t1);
                B1(z9, e1);
                B1(A9, i1);
                B1(A8, s1);
                hz9 hz9Var = f1;
                int i23 = j9;
                B1(i23, hz9Var);
                B1(i23, g1);
                B1(i23, h1);
                return;
            }
        }
    }

    public static ColorFilter n0(rtb rtbVar) {
        if (rtbVar != null) {
            return rtbVar.d();
        }
        return v3;
    }

    public static Drawable n1(qtb qtbVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        Drawable drawable;
        rn2 H10 = H(I, qtbVar, lm, str, g0, f0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) H10.d;
        if (bool != null) {
            z12 = bool.booleanValue();
        } else {
            z12 = h0;
        }
        h0 = z12;
        Boolean bool2 = (Boolean) H10.e;
        if (bool2 != null) {
            z13 = bool2.booleanValue();
        } else {
            z13 = i0;
        }
        i0 = z13;
        Boolean bool3 = (Boolean) H10.f;
        if (bool3 != null) {
            z14 = bool3.booleanValue();
        } else {
            z14 = V;
        }
        V = z14;
        Drawable drawable2 = (Drawable) H10.b;
        if (drawable2 != null) {
            drawable = drawable2;
        } else {
            drawable = d0;
        }
        d0 = drawable;
        int[] q10 = ol.q(drawable2);
        int i11 = q10[0];
        b0 = i11;
        W = i11;
        int i12 = q10[1];
        c0 = i12;
        a0 = i12;
        h();
        return drawable2;
    }

    public static void o() {
        vtb vtbVar;
        vtb vtbVar2 = M;
        if (vtbVar2 == null) {
            return;
        }
        O = false;
        if (R && (vtbVar = J) != null) {
            t(vtbVar, true, true);
        } else if (!P) {
            t(vtbVar2, true, false);
        }
        P = false;
        M = null;
        E(false);
    }

    public static l50 o0(s87 s87Var) {
        HashMap hashMap = e5;
        if (hashMap != null && s87Var != null) {
            return (l50) hashMap.get(s87Var);
        }
        return null;
    }

    public static void o1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            Cm[i12] = (i10 << 16) | i11;
        }
    }

    public static void p() {
        if (Q1 == null) {
            return;
        }
        P1.setColor(w0(null, G6, false));
        P1.linkColor = w0(null, J6, false);
        B1(qi, Q1);
        B1(ri, R1);
    }

    public static File p0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            ue4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                Typeface typeface = ol.a;
                ol.D(open2, new FileOutputStream(file));
                open2.close();
            } catch (Exception e11) {
                ue4.g(e11, true);
            }
        }
        return file;
    }

    public static int p1(float f10, int i10) {
        if (f10 == 1.0f) {
            return i10;
        }
        return lo2.o(i10, yze.b((int) (Color.alpha(i10) * f10), 0, 255));
    }

    public static void q(float f10, float f11, int i10, int i11) {
        r(X, Y, Z, i10, i11, f10, f11);
    }

    public static String q0(TLRPC.ThemeSettings themeSettings) {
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

    public static int q1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.q1():int");
    }

    public static void r(Bitmap bitmap, BitmapShader bitmapShader, Matrix matrix, int i10, int i11, float f10, float f11) {
        if (bitmapShader != null && matrix != null) {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            float f12 = i10;
            float f13 = i11;
            float max = Math.max(f12 / width, f13 / height);
            matrix.reset();
            matrix.setTranslate(((f12 - (width * max)) / 2.0f) - f10, ((f13 - (height * max)) / 2.0f) - f11);
            matrix.preScale(max, max);
            bitmapShader.setLocalMatrix(matrix);
        }
    }

    public static Drawable r0() {
        Drawable s02 = s0();
        if (s02 == null && d != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Utilities.i.c(new np3(countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
            } catch (Exception e10) {
                ue4.g(e10, true);
            }
            return s0();
        }
        return s02;
    }

    public static void r1(boolean z10, boolean z11) {
        boolean z12;
        SparseIntArray clone = km.clone();
        utb i10 = I.i(false);
        if (i10 != null) {
            z12 = i10.d(km, clone);
        } else {
            z12 = true;
        }
        f(km, clone, I.o());
        e(km, clone, I.o());
        nm = z12;
        lm = clone;
        if (!z11) {
            s1(!(LaunchActivity.Q() instanceof bw1));
        }
        k();
        n();
        p();
        j(false, z10);
        ol.d3(new qk4((byte) 4, !O));
    }

    public static void s(View view, View view2, rtb rtbVar) {
        if (view != null && view2 != null) {
            int[] iArr = zm;
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            view2.getLocationOnScreen(iArr);
            if (view2 instanceof cwb) {
                Bitmap bitmap = X;
                if (bitmap != null) {
                    float width = bitmap.getWidth();
                    i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / X.getHeight()) * width)) / 2.0f) - ((cwb) view2).J) + i10);
                } else {
                    i10 = (int) (i10 + (-((cwb) view2).J));
                }
                i11 = (int) (i11 + (-((cwb) view2).K));
            }
            if (rtbVar != null) {
                rtbVar.c(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
                return;
            }
            q(i10, i11 - iArr[1], view2.getMeasuredWidth(), view2.getMeasuredHeight());
        }
    }

    public static Drawable s0() {
        Drawable drawable = e0;
        if (drawable != null) {
            return drawable;
        }
        return d0;
    }

    public static void s1(boolean z10) {
        Drawable drawable = d0;
        if (drawable instanceof ml7) {
            S = ((ml7) drawable).g;
        } else {
            S = 0;
        }
        d0 = null;
        e0 = null;
        m1(z10);
    }

    public static void t(vtb vtbVar, boolean z10, boolean z11) {
        SparseIntArray R02;
        String[] split;
        boolean z12;
        if (vtbVar != null) {
            wm++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (vtbVar.b == null && vtbVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = yg7.e1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    km.clear();
                    f0 = 0;
                    g0 = null;
                    d0 = null;
                    e0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = yg7.e1().edit();
                        edit2.putString("theme", vtbVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = vtbVar.d;
                    if (str != null) {
                        R02 = R0(null, str, null);
                        km = R02;
                    } else {
                        R02 = R0(new File(vtbVar.b), null, strArr);
                        km = R02;
                    }
                    f0 = R02.get(g5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        g0 = str2;
                        String absolutePath = r1d.d(str2).getAbsolutePath();
                        try {
                            String str3 = vtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        vtbVar.c = absolutePath;
                        Uri parse = Uri.parse(g0);
                        vtbVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i10 = 0; i10 < split.length; i10++) {
                                if ("blur".equals(split[i10])) {
                                    vtbVar.h = true;
                                } else if ("motion".equals(split[i10])) {
                                    vtbVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        vtbVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                vtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && ol.R1(queryParameter2.charAt(6))) {
                                    vtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && ol.R1(queryParameter2.charAt(13))) {
                                    vtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && ol.R1(queryParameter2.charAt(20))) {
                                    vtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                vtbVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (vtbVar.c != null) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        vtbVar.c = null;
                        g0 = null;
                    }
                }
                if (!z11 && M == null) {
                    K = vtbVar;
                    if (I == J) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        ol.e3(new qk6((byte) 4), 2100L);
                    }
                }
                I = vtbVar;
                r1(false, false);
            } catch (Exception e10) {
                ue4.g(e10, true);
            }
            float f10 = vl0.i1;
            vl0.k1 = 1.0f - (Color.alpha(w0(null, og, true)) / 255.0f);
            if (M == null && z10 && !Q) {
                yg7.s1(vtbVar.F).H4(vtbVar, vtbVar.i(false), z11, false);
            }
        }
    }

    public static v7b t0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        v7b[] v7bVarArr = u3;
        v7b v7bVar = v7bVarArr[i10];
        if (v7bVar != null) {
            return v7bVar;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                v7bVarArr[5] = new wi2();
                            }
                        } else {
                            v7bVarArr[4] = new ns9(true);
                        }
                    } else {
                        v7bVarArr[3] = new ul8(null, true);
                    }
                } else {
                    v7bVarArr[2] = new qda(true);
                }
            } else {
                v7bVarArr[1] = new wi2(true);
            }
        } else {
            v7bVarArr[0] = new zdc(true);
        }
        v7b v7bVar2 = v7bVarArr[i10];
        v7bVar2.d();
        v7bVar2.b(w0(null, p9, false));
        return v7bVar2;
    }

    public static void t1(boolean z10) {
        if (z10) {
            P = false;
            s1(true);
            return;
        }
        I.v(null);
    }

    public static vtb u(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                ds7.e().k(ds7.x4, new Object[0]);
                vtb vtbVar = new vtb();
                vtbVar.a = str;
                vtbVar.G = tL_theme;
                vtbVar.b = file.getAbsolutePath();
                vtbVar.F = xgc.t0;
                M = B0();
                O = true;
                P = false;
                t(vtbVar, false, false);
                return vtbVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!ol.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            vtb vtbVar2 = (vtb) hashMap.get(str2);
            if (vtbVar2 == null) {
                vtbVar2 = new vtb();
                vtbVar2.a = str;
                vtbVar2.F = xgc.t0;
                ArrayList arrayList = F;
                arrayList.add(vtbVar2);
                G.add(vtbVar2);
                Collections.sort(arrayList, new xsa((byte) 7));
            } else {
                hashMap.remove(str2);
            }
            vtbVar2.G = tL_theme;
            vtbVar2.b = file2.getAbsolutePath();
            hashMap.put(vtbVar2.k(), vtbVar2);
            w1(true, false);
            t(vtbVar2, true, false);
            return vtbVar2;
        } catch (Exception e10) {
            ue4.g(e10, true);
            return null;
        }
    }

    public static int u0(int i10) {
        return w0(null, i10, false);
    }

    public static void u1() {
        SharedPreferences.Editor edit = yg7.e1().edit();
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
        vtb vtbVar = J;
        if (vtbVar != null) {
            edit.putString("nighttheme", vtbVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int v(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static int v0(int i10, rtb rtbVar) {
        Integer y02;
        if (rtbVar != null) {
            if (rtbVar.f() && (y02 = y0(i10, rtbVar)) != null) {
                return y02.intValue();
            }
            return rtbVar.i(i10);
        }
        return w0(null, i10, false);
    }

    public static void v1(defpackage.vtb r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.v1(vtb, boolean, boolean, boolean):void");
    }

    public static int w(int i10, boolean z10, boolean z11) {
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

    public static int w0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer y02;
        if (lka.C0 && (y02 = y0(i10, null)) != null) {
            return y02.intValue();
        }
        if (!z10 && (sparseIntArray = mm) != null && (indexOfKey = sparseIntArray.indexOfKey(i10)) >= 0) {
            return mm.valueAt(indexOfKey);
        }
        return x0(lm, i10, zArr);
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
                vtb vtbVar = (vtb) arrayList2.get(i11);
                vtbVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", vtbVar.a);
                    jSONObject.put("path", vtbVar.b);
                    jSONObject.put("account", vtbVar.F);
                    TLRPC.TL_theme tL_theme = vtbVar.G;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        vtbVar.G.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", vtbVar.H);
                } catch (Exception e10) {
                    ue4.g(e10, true);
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
                vtb vtbVar2 = (vtb) H.get(str);
                if (vtbVar2 != null && (arrayList = vtbVar2.c0) != null && !arrayList.isEmpty()) {
                    z12 = z11;
                    x1(vtbVar2, true, false, false, false, z12);
                } else {
                    z12 = z11;
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static int x(boolean z10, boolean z11, boolean z12, int i10) {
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

    public static int x0(android.util.SparseIntArray r7, int r8, boolean[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.x0(android.util.SparseIntArray, int, boolean[]):int");
    }

    public static void x1(vtb vtbVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = vtbVar.c0.size();
                int max = Math.max(0, size - vtbVar.X);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    utb utbVar = (utb) vtbVar.c0.get(i10);
                    int i11 = utbVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(utbVar.c);
                        serializedData.writeInt32(utbVar.d);
                        serializedData.writeInt32(utbVar.e);
                        serializedData.writeInt32(utbVar.f);
                        serializedData.writeInt32(utbVar.g);
                        serializedData.writeInt32(utbVar.h);
                        serializedData.writeBool(utbVar.i);
                        serializedData.writeInt64(utbVar.j);
                        serializedData.writeInt64(utbVar.k);
                        serializedData.writeInt64(utbVar.l);
                        serializedData.writeInt64(utbVar.m);
                        serializedData.writeInt32(utbVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(utbVar.p);
                        serializedData.writeBool(utbVar.q);
                        serializedData.writeString(utbVar.o);
                        if (utbVar.r != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        serializedData.writeBool(z15);
                        if (utbVar.r != null) {
                            serializedData.writeInt32(utbVar.t);
                            utbVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + vtbVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    ds7.e().k(ds7.t4, new Object[0]);
                }
                if (z13) {
                    yg7.s1(xgc.t0).I4(vtbVar, vtbVar.i(false));
                }
            }
            edit.putInt("accent_current_" + vtbVar.d, vtbVar.Z);
            edit.commit();
        } else {
            if (vtbVar.a0 != -1) {
                if (z11) {
                    utb utbVar2 = (utb) vtbVar.b0.get(vtbVar.Z);
                    vtbVar.b0.remove(utbVar2.a);
                    vtbVar.c0.remove(utbVar2);
                    TLRPC.TL_theme tL_theme = utbVar2.r;
                    if (tL_theme != null) {
                        vtbVar.d0.remove(tL_theme.id);
                    }
                }
                vtbVar.Z = vtbVar.a0;
                utb i12 = vtbVar.i(false);
                if (i12 != null) {
                    vtbVar.j0 = i12.y;
                } else {
                    vtbVar.j0 = null;
                }
            }
            if (I == vtbVar) {
                r1(false, false);
            }
        }
        vtbVar.a0 = -1;
    }

    public static int y(int i10, boolean z10, boolean z11) {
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

    public static Integer y0(int i10, rtb rtbVar) {
        int i11;
        if (g1(rtbVar) && i10 >= 0 && i10 < (i11 = f5)) {
            if (Cm == null) {
                Cm = new int[i11];
                o1(2, Ma, jc, ec, Ib, Jb);
                o1(3, Ra, ee, fe, od, pd);
                o1(1, Na, Ab, Bb, Cb, Db, Eb, Fb);
                o1(1, Pa, Rb, Sb);
                o1(1, Qa, Tb, Ub, Vb, Wb);
                o1(1, bb, Mb, Nb, Ob, Pb, Qb, Qc, Yb, Zb, kc, wc, Gc, Kb, Lb, Kd, Xb, fc, gc);
                o1(1, cb, Ec, Fc, Hc, qc, tc);
                o1(1, db, Gb, Hb, Ic, hc, ic);
                o1(2, eb, xc, yc, Bc, Cc, lc, mc);
                o1(2, fb, nc, pc, rc, sc, uc, vc, zc, Ac, jl, sl);
                o1(2, gb, ll, nl);
                o1(1, Ua, je, ke);
                o1(1, Va, re);
                o1(1, Wa, pe, qe);
                o1(1, Xa, tk);
                o1(1, Ya, Jc);
                o1(1, Fa, Dd, Id, Od, Sd);
            }
            int i12 = Cm[i10];
            if (i12 != 0) {
                int i13 = 65535 & i12;
                int i14 = i12 >> 16;
                int i15 = ua;
                if (i14 != 2) {
                    if (i14 != 3) {
                        return Integer.valueOf(v0(i13, rtbVar));
                    }
                    return Integer.valueOf(lo2.k(v0(i13, rtbVar), v0(i15, rtbVar)));
                }
                return Integer.valueOf(lo2.k(v0(i13, rtbVar), lo2.k(v0(La, rtbVar), v0(i15, rtbVar))));
            }
            return null;
        }
        return null;
    }

    public static void y1(int i10, int i11, boolean z10) {
        int i12 = s8;
        int i13 = a7;
        int i14 = He;
        int i15 = Ge;
        int i16 = Fe;
        int i17 = Ee;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == d6 || i10 == i13 || i10 == i12 || i10 == M8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = lm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == yd) {
            g(d0);
        } else if (i10 != cd && i10 != dd) {
            if (i10 != i17 && i10 != i16 && i10 != i15 && i10 != i14 && i10 != Ie) {
                int i18 = ds7.u4;
                if (i10 == i12) {
                    ds7.e().k(i18, new Object[0]);
                    return;
                } else if (i10 == i13 && Build.VERSION.SDK_INT >= 26) {
                    ds7.e().k(i18, new Object[0]);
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

    public static int z(int i10, boolean z10, boolean z11) {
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

    public static android.graphics.drawable.Drawable z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtb.z0():android.graphics.drawable.Drawable");
    }

    public static void z1(Drawable drawable, int i10, boolean z10) {
        Drawable drawable2;
        if (!(drawable instanceof po2)) {
            return;
        }
        if (z10) {
            drawable2 = ((po2) drawable).b;
        } else {
            drawable2 = ((po2) drawable).a;
        }
        if (drawable2 instanceof ColorDrawable) {
            ((ColorDrawable) drawable2).setColor(i10);
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }
}
