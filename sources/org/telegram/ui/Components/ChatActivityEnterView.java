package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class ChatActivityEnterView extends FrameLayout implements f38, h6b, fob, gzb, hg4, e8c {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final m93 z9 = new m93(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public io0 A5;
    public qd A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public f02 B2;
    public boolean B3;
    public final g B4;
    public final wuf B5;
    public lu3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public xz1 C2;
    public boolean C3;
    public final rp C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public c12 D5;
    public boolean D6;
    public final RectF D7;
    public boolean D8;
    public boolean E0;
    public int E1;
    public AnimatorSet E2;
    public boolean E3;
    public Drawable E4;
    public AnimatorSet E5;
    public boolean E6;
    public String E7;
    public final RectF E8;
    public final HashMap F0;
    public final SparseArray F1;
    public RecordCircle F2;
    public final int[] F3;
    public Drawable F4;
    public boolean F5;
    public g02 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public vj9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final d02 H2;
    public final yx1 H3;
    public Drawable H4;
    public vj9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public w02 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ws5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final h22 J0;
    public m93 J1;
    public byte J2;
    public boolean J3;
    public final RectF J4;
    public float J5;
    public boolean J6;
    public float J7;
    public boolean J8;
    public float K;
    public int K0;
    public long K1;
    public my1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public iz1 L0;
    public boolean L1;
    public int L2;
    public fi7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final ana M0;
    public boolean M1;
    public ps9 M2;
    public fi7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final e02 N0;
    public ko0 N1;
    public Editable N2;
    public nx1 N3;
    public final h8c N4;
    public float N5;
    public yt3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public TLRPC.UserFull O;
    public int O0;
    public io0 O1;
    public boolean O2;
    public fi7 O3;
    public final boolean O4;
    public bfb O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ws5 P;
    public fk7 P0;
    public io0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final g02 P4;
    public float P5;
    public lbd P6;
    public ValueAnimator P7;
    public g10 P8;
    public ws5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final sz1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public g76 Q8;
    public ws5 R;
    public r02 R0;
    public float R1;
    public fi7 R2;
    public a22 R3;
    public final sz1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public t12 S3;
    public final sz1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final sz1 T4;
    public float T5;
    public boolean T6;
    public x1d T7;
    public int T8;
    public int U;
    public final vz1 U0;
    public final int[] U1;
    public v12 U2;
    public String U3;
    public final sz1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public k5 V;
    public final ImageView V0;
    public nbd V1;
    public TLRPC.ChatFull V2;
    public fi7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public io0 V7;
    public mv6 V8;
    public boolean W;
    public xz1 W0;
    public boolean W1;
    public boolean W2;
    public n0d W3;
    public long W4;
    public float W5;
    public byte W6;
    public final RectF W7;
    public long W8;
    public boolean X0;
    public float X1;
    public int X2;
    public boolean X3;
    public float X4;
    public float X5;
    public boolean X6;
    public final RectF X7;
    public float X8;
    public q12 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public final RectF Y7;
    public final Paint Y8;
    public AnimatorSet Z0;
    public final wd Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final my1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public fi7 a4;
    public float a5;
    public boolean a6;
    public final g02 a7;
    public final RectF a8;
    public final Matrix a9;
    public boolean b;
    public kb b0;
    public boolean b1;
    public boolean b2;
    public boolean b3;
    public TL_keyboard.KeyboardButtonProto b4;
    public float b5;
    public boolean b6;
    public ValueAnimator b7;
    public final Paint b8;
    public final io b9;
    public c8 c;
    public iz1 c0;
    public j22 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final io c9;
    public LinearLayout d;
    public dl1 d0;
    public final a d1;
    public f22 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public vj9 d7;
    public final int[] d8;
    public wqd d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final i6b e2;
    public fi7 e3;
    public boolean e4;
    public float e5;
    public final my1 e6;
    public final float[] e7;
    public Drawable e8;
    public b32 e9;
    public String f;
    public NumberTextView f0;
    public final c02 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final ig4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final fp0 g9;
    public float h;
    public int h0;
    public b6 h1;
    public final z8c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final fp0 h9;
    public e93 i0;
    public tz1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public iz1 i7;
    public ValueAnimator i8;
    public final fp0 i9;
    public Runnable j0;
    public h02 j1;
    public final xz1 j2;
    public AnimatorSet j3;
    public final g02 j4;
    public boolean j5;
    public float j6;
    public yc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public yj9 k1;
    public final ud k2;
    public AnimatorSet k3;
    public final bi0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public pn9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final s02 l4;
    public boolean l5;
    public boolean l6;
    public final my1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public ut3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final io m7;
    public final Rect m8;
    public final int[] m9;
    public float n;
    public String n0;
    public boolean n1;
    public float n2;
    public byte n3;
    public final d n4;
    public int n5;
    public boolean n6;
    public final io n7;
    private final Path n8;
    public final int[] n9;
    public dy1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public ds0 p0;
    public boolean p1;
    public xz1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public u02 q0;
    public boolean q1;
    public final tz1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public cs0 r0;
    public boolean r1;
    public final tz1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final my1 r6;
    public final pr2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final tz1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public qqa t0;
    public final iz1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public vj9 t8;
    public m02 u0;
    public ebd u1;
    public l1a u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public my1 v0;
    public boolean v1;
    public boolean v2;
    public float v3;
    public int v4;
    private final Path v5;
    public View v6;
    public final int[] v7;
    public boolean v8;
    public boolean w;
    public int w0;
    public boolean w1;
    public TL_iv.RichMessage w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public e02 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public my1 y0;
    public float y1;
    public View y2;
    public int y3;
    public boolean y4;
    public final int[] y5;
    public boolean y6;
    public final Paint y7;
    public final RectF y8;
    public ValueAnimator z0;
    public float z1;
    public n12 z2;
    public boolean z3;
    public boolean z4;
    public io0 z5;
    public z65 z6;
    public final Paint z7;
    public final RectF z8;

    public class RecordCircle extends View {
        public int H;
        public final float I;
        public float J;
        public float K;
        public float L;
        public boolean M;
        public float N;
        public float O;
        public float P;
        public boolean Q;
        public boolean R;
        public boolean S;
        public boolean T;
        public float U;
        public float V;
        public float W;
        public float a;
        public float a0;
        public float b;
        public final Paint b0;
        public float c;
        private final Path c0;
        public long d;
        public final Paint d0;
        public float e;
        public final RectF e0;
        public float f;
        public final int[] f0;
        public final int[] g0;
        public final hn0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final hn0 n;
        public long n0;
        public float o0;
        public float p0;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            hn0 hn0Var = new hn0(11, 360928);
            this.h = hn0Var;
            hn0 hn0Var2 = new hn0(12, 360928);
            this.n = hn0Var2;
            this.r = cn.O(41.0f);
            this.s = cn.M(30.0f);
            this.w = new RectF();
            this.L = 0.0f;
            this.M = true;
            this.b0 = new Paint(1);
            this.c0 = new Path();
            this.d0 = new Paint(1);
            this.e0 = new RectF();
            this.f0 = new int[2];
            this.g0 = new int[2];
            this.h0 = new float[5];
            this.i0 = new float[5];
            this.j0 = new int[2];
            this.o0 = 1.0f;
            this.p0 = -1.0f;
            m mVar = new m(this, this);
            this.y = mVar;
            m4d.l(this, mVar);
            hn0Var.a = cn.M(47.0f);
            hn0Var.b = cn.M(55.0f);
            hn0Var.b();
            hn0Var2.a = cn.M(47.0f);
            hn0Var2.b = cn.M(55.0f);
            hn0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.I = scaledTouchSlop * scaledTouchSlop;
            j();
        }

        public static float c(float f) {
            if (Float.isNaN(f) || f < 0.0f) {
                return 0.0f;
            }
            if (f > 1.0f) {
                return 1.0f;
            }
            return f;
        }

        public static float f(float f) {
            float i = Utilities.i(f, 1.0f, 0.0f);
            if (i < 0.5f) {
                return xyb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return ds1.f(i, i, i, 1.0f);
        }

        public static float k(float f, float f2) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            return (float) (Math.sin(f * 3.141592653589793d * 2.0d * f2) * Math.exp((-f) * 8.5d));
        }

        public final void a() {
            ChatActivityEnterView.this.l5 = true;
            this.p0 = -1.0f;
        }

        public final void b() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            h8c h8cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231517).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = l8c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(this, mutate, i, h8cVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231525).mutate();
            chatActivityEnterView.H4 = mutate2;
            n9c.x(this, mutate2, i, h8cVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232725).mutate();
            chatActivityEnterView.I4 = mutate3;
            n9c.x(this, mutate3, i, h8cVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231516).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = l8c.Fl;
            n9c.x(this, mutate4, i2, h8cVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231524).mutate();
            chatActivityEnterView.F4 = mutate5;
            n9c.x(this, mutate5, i2, h8cVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            float f2;
            int i2;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (drawable == chatActivityEnterView.I4) {
                f2 = (this.k0 * 0.1f) + 1.0f;
            } else {
                f2 = 1.0f;
            }
            if (f2 != 1.0f) {
                i2 = canvas.save();
            } else {
                i2 = -1;
            }
            if (i2 >= 0) {
                canvas.scale(f2, f2, drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
            }
            b();
            if (f != 0.0f && f != 1.0f && drawable2 != null) {
                int save = canvas.save();
                canvas.scale(f, f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                float f3 = i;
                drawable.setAlpha((int) (f3 * f));
                drawable.draw(canvas);
                canvas.restoreToCount(save);
                int save2 = canvas.save();
                float f4 = 1.0f - f;
                canvas.scale(f4, f4, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                drawable2.setAlpha((int) (f3 * f4));
                drawable2.draw(canvas);
                canvas.restoreToCount(save2);
            } else {
                boolean z = chatActivityEnterView.l5;
                a aVar = chatActivityEnterView.d1;
                if (z) {
                    float f5 = chatActivityEnterView.a5;
                    if (f5 == 1.0f) {
                        chatActivityEnterView.f1.setAlpha(1.0f);
                        if (aVar != null) {
                            aVar.setAlpha(1.0f);
                            aVar.setScaleX(1.0f);
                            aVar.setScaleY(1.0f);
                        }
                        setVisibility(8);
                    } else if (f5 < 1.0f) {
                        drawable.setAlpha(255);
                        drawable.draw(canvas);
                    }
                } else {
                    drawable.setAlpha(i);
                    drawable.draw(canvas);
                }
            }
            if (i2 >= 0) {
                canvas.restoreToCount(i2);
            }
        }

        @Override
        public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
            if (!super.dispatchHoverEvent(motionEvent) && !this.y.f(motionEvent)) {
                return false;
            }
            return true;
        }

        public final void e(Canvas canvas, float f, float f2, float f3, Drawable drawable, Drawable drawable2) {
            float f4;
            float f5;
            boolean z;
            int[] iArr;
            float f6;
            float cos;
            int[] iArr2;
            int[] iArr3;
            float f7;
            float f8;
            Paint paint;
            boolean z2;
            int[] iArr4;
            int[] iArr5;
            Canvas canvas2;
            float f9;
            Paint paint2;
            float f10;
            float f11;
            float f12;
            float f13;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int[] iArr6 = chatActivityEnterView.U1;
            int[] iArr7 = chatActivityEnterView.T1;
            a aVar = chatActivityEnterView.d1;
            float f14 = chatActivityEnterView.g5;
            View view = (View) chatActivityEnterView.l1.getParent();
            float f15 = 0.0f;
            float f16 = 0.0f;
            while (view != null && view != getParent()) {
                f15 += view.getY();
                f16 += view.getX();
                if (view.getParent() instanceof View) {
                    view = (View) view.getParent();
                } else {
                    view = null;
                }
            }
            float y = (chatActivityEnterView.l1.getY() + f15) - getY();
            float measuredHeight = chatActivityEnterView.l1.getMeasuredHeight() + y;
            float x = ((chatActivityEnterView.l1.getX() + f16) - getX()) + chatActivityEnterView.M;
            float x2 = (((chatActivityEnterView.l1.getX() + chatActivityEnterView.l1.getMeasuredWidth()) + f16) - getX()) - chatActivityEnterView.M;
            float min = Math.min(measuredHeight - y, cn.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = cn.O(19.0f);
            float[] fArr = this.h0;
            boolean L0 = chatActivityEnterView.L0(fArr);
            int[] iArr8 = this.f0;
            if (L0) {
                getLocationInWindow(iArr8);
                f4 = fArr[0] - iArr8[0];
                float f18 = fArr[1] - iArr8[1];
                O = fArr[2];
                f5 = f18;
                z = true;
            } else {
                if (aVar != null && aVar.getWidth() > 0) {
                    getLocationInWindow(iArr8);
                    aVar.getLocationInWindow(this.g0);
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - cn.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - cn.O(3.0f)) - O;
                } else {
                    f4 = f;
                    f5 = f2;
                }
                z = false;
            }
            float f19 = f(f14 / 0.62f);
            float f20 = f14 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f20);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * cn.V1(f3, O, f19);
            float V1 = cn.V1(f, f4, f19);
            float V12 = cn.V1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = xyb.B(k2, 0.09f, 1.0f, cn.V1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = cn.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = cn.V1(V1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = cn.V1(V12, f17, g);
            float min2 = Math.min(cn.V1((V1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (cn.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V13 - f23, cos, V13 + f23);
            int f24 = or2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.M0(l8c.Of), chatActivityEnterView.M0(l8c.Je));
            Paint paint3 = this.d0;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.H * 1.0f));
            this.c0.rewind();
            Path path = this.c0;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(V1, V12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(cn.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.c0;
                float f26 = V1 - f25;
                if (f26 <= 0.0f) {
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                    f7 = V1;
                    f8 = V12;
                } else {
                    double i2 = (Utilities.i(1.0f - (((f26 - f23) - f21) / (f23 + f21)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i2);
                    double radians2 = (float) Math.toRadians(i2);
                    float cos2 = (((float) Math.cos(radians2)) * f23) + f25;
                    float sin = V13 - (((float) Math.sin(radians2)) * f23);
                    f8 = V12;
                    float sin2 = (((float) Math.sin(radians2)) * f23) + V13;
                    double d = radians;
                    float cos3 = V1 - (((float) Math.cos(d)) * f21);
                    iArr3 = iArr7;
                    float sin3 = f8 - (((float) Math.sin(d)) * f21);
                    f7 = V1;
                    float sin4 = (((float) Math.sin(d)) * f21) + f8;
                    float f27 = (cos2 + cos3) / 2.0f;
                    float f28 = (V13 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f29 = f28 - max2;
                    iArr2 = iArr6;
                    path2.cubicTo(cn.V1(cos2, f27, 0.55f), cn.V1(sin, f29, 0.9f), cn.V1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(cn.V1(f27, cos3, 0.3f), f29, cn.V1(cos3, f27, 0.55f), cn.V1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(cn.V1(cos3, f27, 0.55f), cn.V1(sin4, f30, 0.9f), cn.V1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(cn.V1(f27, cos2, 0.3f), f30, cn.V1(cos2, f27, 0.55f), cn.V1(sin2, f30, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr2 = iArr6;
                iArr3 = iArr7;
                f7 = V1;
                f8 = V12;
                paint = paint3;
            }
            if (f14 >= 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            RectF rectF2 = this.w;
            if (!z2) {
                this.c0.addRoundRect(rectF, f23, f23, direction);
                pn9 pn9Var = chatActivityEnterView.l1;
                pn9Var.T.set(rectF);
                pn9Var.U = -1.0f;
                pn9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.l1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                pn9 pn9Var2 = chatActivityEnterView.l1;
                pn9Var2.T.set(rectF2);
                pn9Var2.U = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                pn9Var2.invalidate();
            }
            float f31 = 1.0f - f((f14 - 0.72f) / 0.28f);
            if (f31 < 1.0f) {
                int alpha = paint.getAlpha();
                paint2 = paint;
                paint2.setAlpha((int) (alpha * f31));
                canvas2 = canvas;
                f9 = f8;
                f10 = f7;
                canvas2.drawCircle(f10, f9, f21, paint2);
                paint2.setAlpha(alpha);
                this.c0.rewind();
                if (!z2) {
                    this.c0.addRoundRect(rectF, f23, f23, direction);
                }
            } else {
                canvas2 = canvas;
                f9 = f8;
                paint2 = paint;
                f10 = f7;
            }
            canvas2.drawPath(this.c0, paint2);
            if (f14 < 1.0f) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            if (f11 > 0.0f) {
                int save = canvas2.save();
                float centerX = f10 - drawable.getBounds().centerX();
                float f32 = f9 - f2;
                if (z) {
                    float f33 = (fArr[3] - iArr8[0]) - drawable.getBounds().left;
                    float f34 = (fArr[4] - iArr8[1]) - drawable.getBounds().top;
                    f13 = f19;
                    centerX = cn.V1(centerX, f33, f13);
                    f32 = cn.V1(f32, f34, f13);
                } else {
                    f13 = f19;
                }
                canvas2.translate(centerX, f32);
                f12 = 1.0f;
                this.k0 = Math.min(this.k0, 1.0f - f13);
                Canvas canvas3 = canvas2;
                d(canvas3, drawable, drawable2, this.f, (int) (f11 * 255.0f));
                canvas3.restoreToCount(save);
            } else {
                f12 = 1.0f;
            }
            if (f14 >= f12) {
                pn9 pn9Var3 = chatActivityEnterView.l1;
                pn9Var3.T.set(rectF2);
                pn9Var3.U = f12;
                pn9Var3.invalidate();
            }
        }

        public float getControlsScale() {
            return ChatActivityEnterView.this.Z4;
        }

        public float getScale() {
            return ChatActivityEnterView.this.Y4;
        }

        public float getTransformToSeekbarProgressStep3() {
            return this.e;
        }

        public final void h(boolean z) {
            this.S = false;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f = 1.0f;
            if (!z) {
                chatActivityEnterView.m5 = false;
                chatActivityEnterView.c5 = -1.0f;
                chatActivityEnterView.b5 = -1.0f;
                chatActivityEnterView.a5 = 1.0f;
                chatActivityEnterView.h5 = 1.0f;
                chatActivityEnterView.i5 = 1.0f;
                chatActivityEnterView.j5 = true;
                chatActivityEnterView.k5 = 0L;
                chatActivityEnterView.e5 = 0.0f;
                chatActivityEnterView.Z4 = 0.0f;
            }
            invalidate();
            chatActivityEnterView.g5 = 0.0f;
            chatActivityEnterView.d1();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y4 = 0.0f;
            chatActivityEnterView.X4 = 0.0f;
            chatActivityEnterView.V4 = false;
            if (!z || !chatActivityEnterView.G7) {
                f = 0.0f;
            }
            this.f = f;
            chatActivityEnterView.l5 = false;
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void i() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.m5 = false;
            invalidate();
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        @Override
        public final void invalidate() {
            super.invalidate();
            l lVar = ChatActivityEnterView.this.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void j() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            Paint paint = chatActivityEnterView.D4;
            int i = l8c.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(or2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(or2.p(chatActivityEnterView.M0(i), 76));
            this.H = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r51) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > cn.M(140.0f)) {
                measuredWidth = cn.M(140.0f);
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.n5 = (int) ((1.0f - chatActivityEnterView.a5) * (-measuredWidth));
        }

        public void setAmplitude(double d) {
            this.n.d(true, (float) (Math.min(1800.0d, d) / 1800.0d));
            this.h.d(false, (float) (Math.min(1800.0d, d) / 1800.0d));
            float min = (float) (Math.min(1800.0d, d) / 1800.0d);
            this.b = min;
            this.c = (min - this.a) / 375.0f;
            invalidate();
        }

        public void setControlsScale(float f) {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.Z4 = f;
            l lVar = chatActivityEnterView.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public void setScale(float f) {
            ChatActivityEnterView.this.Y4 = f;
            invalidate();
        }

        public void setTransformToSeekbar(float f) {
            ChatActivityEnterView.this.g5 = f;
            invalidate();
        }
    }

    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public l4a M;
        public int N;
        public final boolean O;
        public final TextPaint a;
        public final TextPaint b;
        public final Paint c;
        public final String d;
        public final String e;
        public float f;
        public float h;
        public float n;
        public float r;
        public float s;
        public float w;
        public final int x;
        Path y;

        public SlideTextView(Context context) {
            super(context);
            boolean z;
            float f;
            float f2;
            Paint paint = new Paint(1);
            this.c = paint;
            this.w = 0.0f;
            this.y = new Path();
            this.L = new Rect();
            if (cn.q.x <= cn.M(320.0f)) {
                z = true;
            } else {
                z = false;
            }
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            if (z) {
                f = 13.0f;
            } else {
                f = 15.0f;
            }
            textPaint.setTextSize(cn.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            dg9.p(textPaint2, cn.M(15.0f));
            int i = l8c.Fl;
            float f3 = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(cn.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = xo6.M0(2131744837, null);
            this.d = M0;
            String M02 = xo6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = l8c.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = l8c.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(M02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            l4a g0 = l8c.g0(cn.M(60.0f), 0, or2.p(chatActivityEnterView.M0(i2), 26));
            this.M = g0;
            g0.setCallback(this);
        }

        @Override
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            this.M.setState(getDrawableState());
        }

        public float getSlideToCancelWidth() {
            return this.f;
        }

        @Override
        public final void jumpDrawablesToCurrentState() {
            super.jumpDrawablesToCurrentState();
            l4a l4aVar = this.M;
            if (l4aVar != null) {
                l4aVar.jumpToCurrentState();
            }
        }

        @Override
        public final void onDraw(Canvas canvas) {
            StaticLayout staticLayout;
            int M0;
            float f;
            float f2;
            boolean z;
            float f3;
            float f4;
            float M;
            float f5;
            float f6;
            float f7;
            float f8;
            Canvas canvas2;
            int i;
            float M2;
            float f9;
            Paint paint;
            float f10;
            int i2;
            float f11;
            float leftProperty;
            l lVar;
            if (this.H != null && (staticLayout = this.I) != null) {
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                if (chatActivityEnterView.F2 != null) {
                    int M3 = cn.M(16.0f) + staticLayout.getWidth();
                    if (cn.B(chatActivityEnterView.M0(l8c.X5)) < 0.5f && (lVar = chatActivityEnterView.G2) != null) {
                        M0 = lVar.s.getColor();
                    } else {
                        M0 = chatActivityEnterView.M0(l8c.Yf);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(M0);
                    boolean o3 = chatActivityEnterView.o3();
                    float alpha = Color.alpha(M0);
                    float f12 = this.n;
                    if (o3) {
                        f = Utilities.i(1.0f - (f12 / 0.4f), 1.0f, 0.0f);
                    } else {
                        f = 1.0f - f12;
                    }
                    textPaint.setAlpha((int) (alpha * f * this.r));
                    float f13 = this.s;
                    float f14 = this.n;
                    if (o3) {
                        f14 = Utilities.i((f14 - 0.4f) / 0.6f, 1.0f, 0.0f);
                    }
                    this.b.setAlpha((int) (f13 * f14));
                    int color = textPaint.getColor();
                    Paint paint2 = this.c;
                    paint2.setColor(color);
                    boolean z2 = this.O;
                    if (z2) {
                        this.w = cn.M(16.0f);
                    } else {
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        if (this.n == 0.0f && this.r > 0.8f) {
                            float currentTimeMillis = ((float) (System.currentTimeMillis() % 2000)) / 2000.0f;
                            if (currentTimeMillis < 0.5f) {
                                f2 = (currentTimeMillis * 4.0f) - 1.0f;
                            } else {
                                f2 = 3.0f - (currentTimeMillis * 4.0f);
                            }
                            this.w = (-cn.M(6.0f)) * f2;
                        }
                    }
                    int i3 = this.x;
                    if (i3 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = cn.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                    int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                    if (z) {
                        float primaryHorizontal = this.H.getPrimaryHorizontal(i3);
                        f3 = (M4 + primaryHorizontal) - measuredWidth;
                        f4 = primaryHorizontal;
                    } else {
                        f3 = 0.0f;
                        f4 = 0.0f;
                    }
                    float f15 = M4;
                    float f16 = this.w;
                    float f17 = this.n;
                    float M5 = (((((1.0f - f17) * f16) * this.r) + f15) - (f3 * f17)) + cn.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * cn.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        boolean o32 = chatActivityEnterView.o3();
                        float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                        if (o32) {
                            float min = Math.min(0.0f, translationX);
                            float M6 = cn.M(110.0f);
                            float f18 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                            float f19 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f18;
                            textPaint.setAlpha((int) (textPaint.getAlpha() * ds1.v(f18, cn.M(140.0f), 1.0f, 0.0f)));
                            paint2.setAlpha(textPaint.getAlpha());
                            f9 = f19;
                        } else {
                            f9 = translationX;
                        }
                        if (chatActivityEnterView.J8) {
                            paint = chatActivityEnterView.H8;
                        } else {
                            paint = null;
                        }
                        Paint paint3 = paint;
                        if (paint3 != null) {
                            f5 = 1.0f;
                            f6 = M5;
                            f8 = 16.0f;
                            i = measuredWidth;
                            f10 = 4.0f;
                            f7 = M;
                            canvas2 = canvas;
                            i2 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
                        } else {
                            f5 = 1.0f;
                            f6 = M5;
                            f8 = 16.0f;
                            f10 = 4.0f;
                            f7 = M;
                            i = measuredWidth;
                            canvas2 = canvas;
                            i2 = -1;
                        }
                        canvas2.save();
                        if (!o32) {
                            j22 j22Var = chatActivityEnterView.c1;
                            if (j22Var == null) {
                                leftProperty = 0.0f;
                            } else {
                                leftProperty = j22Var.getLeftProperty();
                            }
                            canvas2.clipRect(leftProperty + cn.M(f10), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        }
                        canvas2.save();
                        int i4 = (int) f6;
                        if (z2) {
                            f11 = 7.0f;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas2.translate((i4 - cn.M(f11)) + f9, f7);
                        canvas2.drawPath(this.y, paint2);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.translate(i4 + f9, ((getMeasuredHeight() - this.H.getHeight()) / 2.0f) + f7);
                        this.H.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                        if (i2 >= 0) {
                            canvas2.restoreToCount(i2);
                        }
                    } else {
                        f5 = 1.0f;
                        f6 = M5;
                        f7 = M;
                        f8 = 16.0f;
                        canvas2 = canvas;
                        i = measuredWidth;
                    }
                    float measuredHeight = (getMeasuredHeight() - this.I.getHeight()) / 2.0f;
                    if (!z) {
                        measuredHeight -= cn.M(12.0f) - f7;
                        M2 = i;
                    } else {
                        M2 = (f6 + f4) - (cn.M(f8) * this.n);
                    }
                    Rect rect = this.L;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.I.getWidth() + M2), (int) (this.I.getHeight() + measuredHeight));
                    rect.inset(-cn.M(f8), -cn.M(f8));
                    if (this.n > 0.0f) {
                        this.M.setBounds((getMeasuredWidth() / 2) - M3, (getMeasuredHeight() / 2) - M3, (getMeasuredWidth() / 2) + M3, (getMeasuredHeight() / 2) + M3);
                        this.M.draw(canvas2);
                        canvas2.save();
                        canvas2.translate(M2, measuredHeight);
                        this.I.draw(canvas2);
                        canvas2.restore();
                    } else {
                        setPressed(false);
                    }
                    if (this.n != f5 && !this.K) {
                        invalidate();
                    }
                }
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
            if (this.N != measuredHeight) {
                this.N = measuredHeight;
                String str = this.d;
                TextPaint textPaint = this.a;
                this.f = textPaint.measureText(str);
                String str2 = this.e;
                TextPaint textPaint2 = this.b;
                this.h = textPaint2.measureText(str2);
                System.currentTimeMillis();
                int measuredHeight2 = getMeasuredHeight() >> 1;
                this.y.reset();
                Path path = this.y;
                if (this.O) {
                    float f = measuredHeight2;
                    path.setLastPoint(cn.O(2.5f), f - cn.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(cn.O(2.5f), cn.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(cn.O(4.0f), f2 - cn.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(cn.O(4.0f), cn.O(5.0f) + f2);
                }
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.H = new StaticLayout(this.d, textPaint, (int) this.f, alignment, 1.0f, 0.0f, false);
                this.I = new StaticLayout(this.e, textPaint2, (int) this.h, alignment, 1.0f, 0.0f, false);
            }
        }

        @Override
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            int i;
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                setPressed(false);
            }
            if (this.n == 0.0f || !isEnabled()) {
                return false;
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            Rect rect = this.L;
            if (action == 0) {
                boolean contains = rect.contains(x, y);
                this.J = contains;
                if (contains) {
                    this.M.setHotspot(x, y);
                    setPressed(true);
                }
                return this.J;
            }
            boolean z = this.J;
            if (z) {
                if (motionEvent.getAction() == 2 && !rect.contains(x, y)) {
                    setPressed(false);
                    return false;
                }
                if (motionEvent.getAction() == 1 && rect.contains(x, y)) {
                    ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                    long j = 0;
                    if (chatActivityEnterView.W2 && chatActivityEnterView.g1) {
                        a22 a22Var = chatActivityEnterView.R3;
                        if (chatActivityEnterView.S) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        a22Var.w1(5, 0, i, chatActivityEnterView.G8, 0L, true);
                        e02 e02Var = chatActivityEnterView.N0;
                        chatActivityEnterView.G8 = 0L;
                        e02Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.R3.v0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.V3 = null;
                    chatActivityEnterView.W3 = null;
                    chatActivityEnterView.a2 = 0L;
                    chatActivityEnterView.x3 = false;
                    x57 e0 = x57.e0(chatActivityEnterView.U);
                    long j2 = chatActivityEnterView.I3;
                    yx1 yx1Var = chatActivityEnterView.H3;
                    if (yx1Var != null && yx1Var.B4) {
                        j = yx1Var.c();
                    }
                    e0.F1(j2, j, null);
                    chatActivityEnterView.K2(2, true);
                    chatActivityEnterView.R(true);
                }
                return true;
            }
            return z;
        }

        public void setCancelToProgress(float f) {
            this.n = f;
        }

        @Override
        public final boolean verifyDrawable(Drawable drawable) {
            if (this.M != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
            return true;
        }
    }

    public ChatActivityEnterView(Activity activity, i6b i6bVar, yx1 yx1Var, boolean z, h8c h8cVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        a22 a22Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        this.N = true;
        int i5 = hwc.w0;
        this.U = i5;
        this.V = k5.a(i5);
        this.a0 = 1;
        this.g0 = -1;
        this.p9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        this.G0 = false;
        this.H0 = false;
        this.t1 = new iz1(this, (byte) 1);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new wd(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = cn.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new g02(this, (byte) 0);
        this.k4 = new bi0(this);
        this.l4 = new s02(Integer.class, "translationY", (byte) 0);
        this.m4 = new Property(Float.class, "scale");
        this.n4 = new Property(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new rp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new g02(this, (byte) 3);
        this.Q4 = new sz1(this, (byte) 4);
        this.R4 = new sz1(this, (byte) 0);
        this.S4 = new sz1(this, (byte) 1);
        this.T4 = new sz1(this, (byte) 2);
        this.U4 = new sz1(this, (byte) 3);
        this.i5 = 1.0f;
        this.j5 = true;
        this.r5 = new TextPaint(1);
        this.s5 = new Paint(1);
        this.t5 = new Paint(1);
        this.u5 = new Path();
        this.v5 = new Path();
        this.w5 = new RectF();
        this.x5 = new int[2];
        this.y5 = new int[2];
        this.B5 = new wuf((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new my1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new my1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new my1(this, (byte) 15);
        this.a7 = new g02(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new my1(this, (byte) 23);
        m93 m93Var = m93.h;
        this.m7 = new io(this, 0L, 280L, m93Var);
        this.n7 = new io(this, 0L, 280L, m93Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new pr2[1];
        this.v7 = new int[2];
        this.x7 = new TextPaint(1);
        this.y7 = new Paint(1);
        this.z7 = new Paint(1);
        this.A7 = new Paint(3);
        this.B7 = new Path();
        this.C7 = new Path();
        this.D7 = new RectF();
        this.F7 = -1L;
        this.M7 = 1.0f;
        this.W7 = new RectF();
        this.X7 = new RectF();
        this.Y7 = new RectF();
        this.Z7 = new RectF();
        this.a8 = new RectF();
        this.b8 = new Paint(1);
        this.c8 = new int[2];
        this.d8 = new int[2];
        this.j8 = new Paint(3);
        this.k8 = new RectF();
        this.l8 = new RectF();
        this.m8 = new Rect();
        this.n8 = new Path();
        this.q8 = new Paint();
        this.r8 = new Rect();
        this.s8 = new RectF();
        this.y8 = new RectF();
        this.z8 = new RectF();
        this.A8 = new Paint(2);
        this.B8 = Float.NaN;
        this.C8 = new int[2];
        this.E8 = new RectF();
        this.q9 = 1;
        this.K8 = new ArrayList();
        this.T8 = -1;
        Paint paint = new Paint(1);
        this.Y8 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.Z8 = linearGradient;
        this.a9 = new Matrix();
        this.b9 = new io(this, 0L, 280L, m93Var);
        this.c9 = new io(this, 0L, 280L, m93Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        m93 m93Var2 = gf2.V;
        this.f9 = new ig4(0, this, m93Var2, 250L);
        this.g9 = new fp0(1, this, m93Var2, 250L, false);
        this.h9 = new fp0(2, this, m93Var, 320L, false);
        this.i9 = new fp0(3, this, m93Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = h8cVar;
        this.O4 = z;
        if (z && !cn.E && (yx1Var == null || !yx1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a3 = z2;
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(l8c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        j38.f(this.U).b(this, j38.n2);
        j38.f(this.U).b(this, j38.q2);
        j38.f(this.U).b(this, j38.r2);
        j38.f(this.U).b(this, j38.o2);
        j38.f(this.U).b(this, j38.d6);
        j38.f(this.U).b(this, j38.g4);
        j38.f(this.U).b(this, j38.p2);
        j38.f(this.U).b(this, j38.m2);
        j38.f(this.U).b(this, j38.s);
        j38.f(this.U).b(this, j38.t2);
        j38.f(this.U).b(this, j38.v2);
        j38.f(this.U).b(this, j38.g2);
        j38.f(this.U).b(this, j38.B0);
        j38.f(this.U).b(this, j38.K);
        j38.f(this.U).b(this, j38.p1);
        j38.f(this.U).b(this, j38.u2);
        j38.f(this.U).b(this, j38.U2);
        j38.f(this.U).b(this, j38.b3);
        j38.f(this.U).b(this, j38.o5);
        j38.f(this.U).b(this, j38.W3);
        j38.e().b(this, j38.r4);
        this.G3 = activity;
        this.H3 = yx1Var;
        if (yx1Var != null) {
            this.y3 = yx1Var.getClassGuid();
        }
        this.e2 = i6bVar;
        this.f2 = i6bVar;
        i6bVar.setDelegate(this);
        this.t3 = pq7.f1().getBoolean("send_by_enter", false);
        tz1 tz1Var = new tz1(this, activity, (byte) 0);
        this.r2 = tz1Var;
        tz1Var.setClipChildren(false);
        tz1Var.setClipToPadding(false);
        tz1Var.setPadding(0, cn.M(1.0f), 0, 0);
        addView(tz1Var, mgf.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        tz1 tz1Var2 = new tz1(this, activity, (byte) 1);
        this.q2 = tz1Var2;
        tz1Var2.setClipChildren(false);
        tz1Var.addView(tz1Var2, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        vz1 vz1Var = new vz1(this, activity);
        this.U0 = vz1Var;
        vz1Var.setContentDescription(xo6.M0(2131754880, null));
        vz1Var.setFocusable(true);
        int M = cn.M(7.5f);
        vz1Var.setPadding(M, M, M, M);
        int i6 = l8c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(vz1Var, i6, h8cVar, mode);
        int i7 = l8c.c6;
        int M0 = M0(i7);
        int M2 = cn.M(1.0f);
        int M3 = cn.M(3.0f);
        vz1Var.setBackground(l8c.U(cn.M(19.0f), M0, M2, M3, M2, M3));
        vz1Var.setOnClickListener(new uy1(this, (byte) 3));
        tz1Var2.addView(vz1Var, mgf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231798);
        n9c.s(imageView, i6, h8cVar, mode);
        int M02 = M0(i7);
        int M4 = cn.M(1.0f);
        int M5 = cn.M(3.0f);
        imageView.setBackground(l8c.U(cn.M(19.0f), M02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(xo6.M0(2131753991, null));
        imageView.setOnClickListener(new ve1(this, h8cVar, (byte) 10));
        tz1Var2.addView(imageView, mgf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (yx1Var != null) {
                i2 = yx1Var.k4;
            } else {
                i2 = -1;
            }
            z8c z8cVar = new z8c((byte) 3, activity, this);
            this.h2 = z8cVar;
            z8cVar.setOrientation(0);
            z8cVar.setEnabled(false);
            z8cVar.setClipChildren(false);
            tz1Var2.addView(z8cVar, mgf.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i2 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                e93 e93Var = new e93(activity, 2131231519);
                this.i0 = e93Var;
                imageView2.setImageDrawable(e93Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i3 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i3 = 2131754903;
                }
                imageView2.setContentDescription(xo6.M0(i3, str));
                n9c.s(imageView2, i6, h8cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                l4a d0 = l8c.d0(M0(i7), 1, -1);
                j9c M6 = n9c.M(i7);
                imageView2.setBackground(d0);
                n9c.j(imageView2, d0, null, M6, h8cVar);
                if (this.Z2 && ((a22Var = this.R3) == null || !a22Var.a0())) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                imageView2.setVisibility(i4);
                z8cVar.addView(imageView2, mgf.o(44, 44));
                imageView2.setOnClickListener(new wz1(this, yx1Var, activity));
            }
            xz1 xz1Var = new xz1(this, activity, (byte) 0);
            this.j2 = xz1Var;
            xz1Var.setScaleType(scaleType);
            n9c.s(xz1Var, i6, h8cVar, PorterDuff.Mode.MULTIPLY);
            xz1Var.setImageResource(2131232201);
            l4a d02 = l8c.d0(M0(i7), 1, -1);
            j9c M7 = n9c.M(i7);
            xz1Var.setBackground(d02);
            n9c.j(xz1Var, d02, null, M7, h8cVar);
            tz1Var2.addView(xz1Var, mgf.e(44, 44, 85));
            xz1Var.setOnClickListener(new uy1(this, (byte) 4));
            xz1Var.setContentDescription(xo6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        ud udVar = new ud(activity);
        this.k2 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView3, i6, h8cVar, mode2);
        l4a d03 = l8c.d0(M0(i7), 1, cn.M(16.0f));
        j9c M8 = n9c.M(i7);
        imageView3.setBackground(d03);
        n9c.j(imageView3, d03, null, M8, h8cVar);
        tz1Var.addView(imageView3, mgf.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(xo6.M0(2131755003, null));
        anf.a(imageView3);
        imageView3.setOnClickListener(new uy1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(2131231566);
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, i6, h8cVar, mode2);
        l4a d04 = l8c.d0(M0(i7), 1, cn.M(16.0f));
        j9c M9 = n9c.M(i7);
        imageView4.setBackground(d04);
        n9c.j(imageView4, d04, null, M9, h8cVar);
        tz1Var.addView(imageView4, mgf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(xo6.M0(2131753986, null));
        anf.a(imageView4);
        imageView4.setOnClickListener(new uy1(this, (byte) 10));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            e0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(2131232724);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        n9c.s(imageView5, l8c.Ql, h8cVar, mode);
        tz1Var.addView(imageView5, mgf.e(44, 44, 85));
        tz1 tz1Var3 = new tz1(this, activity, (byte) 2);
        this.s2 = tz1Var3;
        tz1Var3.setClipChildren(false);
        tz1Var3.setClipToPadding(false);
        tz1Var.addView(tz1Var3, mgf.e(100, 44, 85));
        a aVar = new a(this, activity, h8cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        tz1Var3.addView(aVar, mgf.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231516).mutate();
        this.E4 = mutate;
        n9c.x(this, mutate, i6, h8cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231524).mutate();
        this.F4 = mutate2;
        n9c.x(this, mutate2, i6, h8cVar, mode2);
        c02 c02Var = new c02(this, activity);
        this.f1 = c02Var;
        c02Var.setImportantForAccessibility(2);
        int M10 = cn.M(10.0f);
        c02Var.setPadding(M10, M10, M10, M10);
        aVar.addView(c02Var, mgf.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? io2Var = new io2();
        this.H2 = io2Var;
        imageView6.setImageDrawable(io2Var);
        imageView6.setContentDescription(xo6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        l4a d05 = l8c.d0(M0(i7), 1, -1);
        j9c M11 = n9c.M(i7);
        imageView6.setBackground(d05);
        n9c.j(imageView6, d05, null, M11, h8cVar);
        tz1Var3.addView(imageView6, mgf.e(44, 44, 85));
        imageView6.setOnClickListener(new uy1(this, (byte) 12));
        if (d()) {
            i = 2131231521;
        } else {
            i = 2131232725;
        }
        e02 e02Var = new e02(this, activity, i, h8cVar);
        this.N0 = e02Var;
        e02Var.setVisibility(4);
        e02Var.setContentDescription(xo6.M0(2131745193, null));
        e02Var.setSoundEffectsEnabled(false);
        e02Var.setScaleX(0.1f);
        e02Var.setScaleY(0.1f);
        e02Var.setAlpha(0.0f);
        tz1Var3.addView(e02Var, mgf.e(100, 44, 85));
        e02Var.setOnClickListener(new uy1(this, (byte) 16));
        e02Var.setOnLongClickListener(new sy1(this, (byte) 1));
        if (cn.E1()) {
            tz1Var3.setOnLongClickListener(new sy1(this, (byte) 1));
        }
        ana anaVar = new ana(activity, h8cVar);
        this.M0 = anaVar;
        anaVar.setVisibility(4);
        anaVar.setOnClickListener(new uy1(this, (byte) 19));
        tz1Var3.addView(anaVar, mgf.e(44, 44, 85));
        h22 h22Var = new h22(activity);
        p5b p5bVar = (p5b) h22Var.c;
        this.J0 = h22Var;
        p5bVar.setTextSize(16);
        h22Var.invalidate();
        h22Var.setVisibility(4);
        h22Var.setSoundEffectsEnabled(false);
        h22Var.setScaleX(0.1f);
        h22Var.setScaleY(0.1f);
        h22Var.setAlpha(0.0f);
        h22Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        p5bVar.setGravity(21);
        h22Var.invalidate();
        p5bVar.setTextColor(M0(i6));
        h22Var.invalidate();
        tz1Var3.addView(h22Var, mgf.e(74, 44, 85));
        h22Var.setOnClickListener(new uy1(this, (byte) 22));
        h22Var.setOnLongClickListener(new sy1(this, (byte) 0));
        SharedPreferences e1 = pq7.e1();
        this.p3 = e1.getInt("kbd_height", cn.M(200.0f));
        this.q3 = e1.getInt("kbd_height_land3", cn.M(200.0f));
        d2(false, false);
        R(false);
        L();
        d0();
    }

    public static boolean O(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.O(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static void Z1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public fi7 getThreadMessage() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.q4;
        }
        return null;
    }

    public int getThreadMessageId() {
        fi7 fi7Var;
        yx1 yx1Var = this.H3;
        if (yx1Var != null && (fi7Var = yx1Var.q4) != null) {
            return fi7Var.i1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.B4) {
            return this.I3 + "_" + yx1Var.c();
        }
        return String.valueOf(this.I3);
    }

    public static ValueAnimator i3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration(1000.0f * f5);
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() {
            @Override
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = v1d.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float j3(View view) {
        float f;
        if (view == null || !view.isShown()) {
            return 0.0f;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            f = 0.0f;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    f = Math.max(f, childAt.getAlpha());
                }
            }
        } else {
            f = 1.0f;
        }
        while (view != null) {
            f *= view.getAlpha();
            if (view.getParent() instanceof View) {
                view = (View) view.getParent();
            } else {
                view = null;
            }
        }
        return Utilities.i(f, 1.0f, 0.0f);
    }

    public static CharSequence s(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        co coVar;
        Collections.sort(arrayList, x57.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lx4.a(charSequence, false));
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
        if (spans != null && spans.length > 0) {
            for (Object obj : spans) {
                spannableStringBuilder.removeSpan(obj);
            }
        }
        boolean z3 = true;
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                try {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i4);
                    if (messageEntity.offset + messageEntity.length <= spannableStringBuilder.length()) {
                        if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            otc otcVar = new otc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(otcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            otc otcVar2 = new otc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(otcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            d7c d7cVar = new d7c(obj2, 0);
                            int i7 = messageEntity.offset;
                            x57.f(d7cVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                d7c d7cVar2 = new d7c(obj3, 0);
                                int i8 = messageEntity.offset;
                                x57.f(d7cVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                d7c d7cVar3 = new d7c(obj4, 0);
                                int i9 = messageEntity.offset;
                                x57.f(d7cVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                d7c d7cVar4 = new d7c(obj5, 0);
                                int i10 = messageEntity.offset;
                                x57.f(d7cVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                d7c d7cVar5 = new d7c(obj6, 0);
                                int i11 = messageEntity.offset;
                                x57.f(d7cVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                ntc ntcVar = new ntc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(ntcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                lx4 lx4Var = new lx4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(lx4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                d7c d7cVar6 = new d7c(obj8, 0);
                                int i16 = messageEntity.offset;
                                x57.f(d7cVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    coVar = new co(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    coVar = new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(coVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i18);
                if (messageEntity2.offset + messageEntity2.length <= spannableStringBuilder.length()) {
                    int i19 = messageEntity2.offset;
                    int i20 = messageEntity2.length + i19;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBlockquote) {
                        treeSet.add(Integer.valueOf(i19));
                        treeSet.add(Integer.valueOf(i20));
                        Integer valueOf = Integer.valueOf(i19);
                        if (hashMap.containsKey(Integer.valueOf(i19))) {
                            i = ((Integer) hashMap.get(Integer.valueOf(i19))).intValue();
                        } else {
                            i = 0;
                        }
                        if (messageEntity2.collapsed) {
                            i2 = 16;
                        } else {
                            i2 = 1;
                        }
                        hashMap.put(valueOf, Integer.valueOf(i | i2));
                        Integer valueOf2 = Integer.valueOf(i20);
                        if (hashMap.containsKey(Integer.valueOf(i20))) {
                            i3 = ((Integer) hashMap.get(Integer.valueOf(i20))).intValue();
                        } else {
                            i3 = 0;
                        }
                        hashMap.put(valueOf2, Integer.valueOf(i3 | 2));
                    }
                }
            }
            Iterator it = treeSet.iterator();
            int i21 = 0;
            int i22 = 0;
            boolean z4 = false;
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if (i21 != intValue) {
                    int i23 = intValue - 1;
                    z2 = z3;
                    int i24 = (i23 >= 0 && i23 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i23) == '\n') ? intValue - 1 : intValue;
                    if (i22 > 0) {
                        lj9.e(spannableStringBuilder, i21, i24, z4);
                    }
                    i21 = intValue + 1;
                    if (i21 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                        i21 = intValue;
                    }
                } else {
                    z2 = z3;
                }
                if ((intValue2 & 2) != 0) {
                    i22--;
                }
                if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                    i22++;
                    if ((intValue2 & 16) != 0) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                }
                z3 = z2;
            }
            z = z3;
            if (i21 < spannableStringBuilder.length() && i22 > 0) {
                lj9.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = u24.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
        if (arrayList != null) {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    TLRPC.MessageEntity messageEntity3 = (TLRPC.MessageEntity) arrayList.get(size);
                    if ((messageEntity3 instanceof TLRPC.TL_messageEntityPre) && messageEntity3.offset + messageEntity3.length <= m.length()) {
                        if (!(m instanceof Spannable)) {
                            m = new SpannableStringBuilder(m);
                        }
                        ((SpannableStringBuilder) m).insert(messageEntity3.offset + messageEntity3.length, (CharSequence) "```\n");
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) m;
                        int i25 = messageEntity3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = messageEntity3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i25, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, z);
            }
        }
        return m;
    }

    public void setHintGlass(ws5 ws5Var) {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            ws5Var.l(yx1Var.P, null);
        }
    }

    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2;
        float f;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        h22 h22Var = this.J0;
        h22Var.setVisibility(i);
        if (z) {
            if (h22Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = cn.M(f);
        } else {
            i2 = 0;
        }
        w02 w02Var = this.I0;
        if (w02Var != null && w02Var.getPaddingRight() != i2) {
            this.I0.setPadding(0, cn.M(9.0f), i2, cn.M(10.0f));
        }
    }

    public static int u3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float v3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int w3(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static float y3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return xyb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float z3(float f, float f2, float f3, float f4, float f5, float f6) {
        return xyb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final boolean A(boolean z) {
        if (SystemClock.uptimeMillis() >= this.W8 && !z && this.T3 == null && !c1() && !r3()) {
            return false;
        }
        return true;
    }

    public final void A0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.A0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public boolean A1() {
        return true;
    }

    public final void A2(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.A2(boolean):void");
    }

    public final AnimatorSet B() {
        AnimatorSet animatorSet = new AnimatorSet();
        z8c z8cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(z8cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(z8cVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void B0(android.graphics.Canvas r20, defpackage.h02 r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B0(android.graphics.Canvas, h02):void");
    }

    public final boolean B1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    public final void B2() {
        int d;
        di6 di6Var;
        int K0;
        View m;
        float f;
        u02 u02Var = this.q0;
        if (u02Var != null) {
            int childCount = u02Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            i6b i6bVar = this.e2;
            if (i > 0) {
                int measuredHeight = (i6bVar.getMeasuredHeight() - i) - cn.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = y50.d(f, measuredHeight, 0);
            } else if (this.r0.c.size() > 4) {
                d = y50.d(162.8f, i6bVar.getMeasuredHeight(), 0);
            } else {
                d = y50.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, i6bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (di6Var = (di6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = di6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cn.M(8.0f));
            }
        }
    }

    public final boolean C() {
        ds0 ds0Var = this.p0;
        if (ds0Var != null && ds0Var.w) {
            return true;
        }
        return false;
    }

    public final void C0(boolean z) {
        xz1 xz1Var = this.j2;
        if (xz1Var != null) {
            xz1Var.invalidate();
        }
        z8c z8cVar = this.h2;
        if (z8cVar != null && !this.Q2 && !this.x3 && !r3() && this.T3 == null) {
            w02 w02Var = this.I0;
            if (w02Var == null || w02Var.length() <= 0) {
                this.W8 = 0L;
                if (z) {
                    this.I = 0.0f;
                    z2();
                }
                D1();
                this.y = 0.0f;
                this.X8 = cn.M(8.0f);
                z2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cn.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new qy1(this, (byte) 18));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(z8cVar, this.R4, 1.0f), ofFloat, B());
                if (xz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    if (z || xz1Var.getAlpha() < 0.05f) {
                        this.n2 = 0.0f;
                        xz1Var.setAlpha(0.0f);
                        xz1Var.setScaleX(0.88f);
                        xz1Var.setScaleY(0.88f);
                    }
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(xz1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(xz1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xz1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(m93.h);
                animatorSet.start();
            }
        }
    }

    public final void C1(ws5 ws5Var) {
        Editable editable;
        int[] iArr;
        float f;
        e02 e02Var = this.N0;
        if (e02Var != null && getWidth() != 0) {
            w02 w02Var = this.I0;
            if (w02Var != null) {
                editable = w02Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.K6);
                boolean z = e02Var.getParent() instanceof View;
                int[] iArr2 = this.L6;
                if (z) {
                    ((View) e02Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = e02Var.getLeft() + iArr2[0];
                    iArr2[1] = e02Var.getTop() + iArr2[1];
                } else {
                    e02Var.getLocationInWindow(iArr2);
                }
                float width = e02Var.getWidth() / 2.0f;
                RectF rectF = this.M6;
                e02Var.d(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = e02Var.B0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - cn.M(5.0f);
                int max = Math.max(0, Math.min(cn.M(8.0f), (int) Math.floor((getWidth() - f3) - cn.M(28.0f))));
                if (ws5Var.getPaddingRight() != max) {
                    ws5Var.setPadding(cn.M(8.0f), 0, max, 0);
                }
                ws5Var.q(1.0f, -((getWidth() - max) - f3));
                float M2 = M - cn.M(200.0f);
                if (Math.abs(ws5Var.getTranslationY() - M2) > 0.5f) {
                    ws5Var.setTranslationY(M2);
                }
            } else if (ws5Var.c0) {
                ws5Var.f(true);
            }
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        ds0 ds0Var = this.p0;
        if (ds0Var != null) {
            ds0Var.setWebView(N0());
        }
        A2(z);
    }

    public final boolean D() {
        v12 E = E();
        if (!TextUtils.equals(E.a, this.U2.a) || !x57.N(this.U2.b, E.b)) {
            return true;
        }
        return false;
    }

    public final j12 D0(fi7 fi7Var, boolean z) {
        CharSequence textToUse;
        ?? fi7Var2 = new fi7(fi7Var.K1, fi7Var.k, true, true);
        if (z) {
            w02 w02Var = this.I0;
            if (w02Var == null) {
                textToUse = "";
            } else {
                textToUse = w02Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Z = x57.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            fi7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            fi7Var2.z = fi7.O5(u24.m(spannableStringBuilder, l8c.i2.getFontMetricsInt(), false, null, 0), Z, l8c.i2.getFontMetricsInt(), false);
        }
        return fi7Var2;
    }

    public final void D1() {
        boolean z;
        z8c z8cVar = this.h2;
        if (z8cVar != null) {
            if (this.I >= 0.05f && z8cVar.getVisibility() == 0 && z8cVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                z2();
            }
            if (z && this.y > cn.M(8.0f)) {
                this.y = cn.M(8.0f);
                z2();
            }
            if (z) {
                z8cVar.setPivotX(z8cVar.getWidth());
                z8cVar.setPivotY(z8cVar.getHeight() / 2.0f);
                z8cVar.setScaleX(0.88f);
                z8cVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        boolean z;
        w02 w02Var = this.I0;
        boolean z2 = false;
        if (w02Var != null && w02Var.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        j2(z);
        w02 w02Var2 = this.I0;
        if (w02Var2 != null && w02Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z2 = true;
        }
        q2(z2);
    }

    public final v12 E() {
        CharSequence textToUse;
        w02 w02Var = this.I0;
        if (w02Var == null) {
            textToUse = "";
        } else {
            textToUse = w02Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {cn.q1(textToUse)};
        ArrayList Z = x57.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        ?? obj = new Object();
        obj.a = charSequence.toString();
        obj.b = Z;
        return obj;
    }

    public final void E0() {
        if (this.B6 == null && this.I0 != null) {
            lu3 lu3Var = new lu3(this.I0);
            this.B6 = lu3Var;
            lu3Var.C = true;
            lu3Var.D = true;
            lu3Var.F = 0.0f;
            lu3Var.E = cn.M(5.0f);
            ee2 I0 = I0();
            if (I0 != null) {
                if (this.N6 == null) {
                    this.N6 = new yt3();
                }
                if (I0.n == null) {
                    I0.n = new g31(this, I0, (byte) 20);
                }
            }
            int max = Math.max(this.I0.getWidth(), cn.q.x);
            lu3 lu3Var2 = this.B6;
            int M = cn.M(160.0f);
            lu3Var2.getClass();
            bfb bfbVar = lu3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (cn.M(4.0f) + max) * M;
                int[] iArr = lu3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        lu3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(cn.M(24.0f), cn.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = lu3Var2.w;
                    int i2 = lu3Var2.x;
                    lu3Var2.w = 0;
                    lu3Var2.x = createBitmap.getHeight();
                    int f = lu3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = lu3Var2.i;
                        int i4 = i3 * 3;
                        bfbVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    bfbVar.b(canvas, 1.0f);
                    bfbVar.a();
                    lu3Var2.k = 0;
                    lu3Var2.w = i;
                    lu3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void E1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                u24.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void E2() {
        float f;
        float f2 = (1.0f - this.D1) * this.B1;
        if (f2 > 0.0f) {
            f = cn.V1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        vz1 vz1Var = this.U0;
        vz1Var.setScaleX(this.r * this.h * f);
        vz1Var.setScaleY(this.r * this.h * f);
        vz1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final float F(boolean z) {
        float f;
        float f2;
        int i;
        fp0 fp0Var = this.g9;
        ig4 ig4Var = this.f9;
        if (z) {
            if (ig4Var.h) {
                f = ig4Var.g;
            } else {
                f = ig4Var.f;
            }
            f2 = fp0Var.f ? 1.0f : 0.0f;
        } else {
            f = ig4Var.f;
            f2 = fp0Var.e;
        }
        View view = this.y2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final ut3 F0() {
        ut3 ut3Var = this.m1;
        if (ut3Var == null) {
            ut3 ut3Var2 = new ut3(getContext(), new e(this));
            this.m1 = ut3Var2;
            return ut3Var2;
        }
        return ut3Var;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        c02 c02Var = this.f1;
        if (c02Var != null) {
            c02Var.setVisibility(0);
        }
        this.c3 = true;
        d1();
        H();
        T0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void F2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        fi7 fi7Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        w02 w02Var = this.I0;
        if (w02Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                w02Var.s(charSequence, z);
                w02 w02Var2 = this.I0;
                String str3 = this.f;
                l04 l04Var = w02Var2.y0;
                if (l04Var != null) {
                    if (!xo6.a0 && z) {
                        z6 = true;
                    }
                    l04Var.t(str3, z6, true);
                }
            } else if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(xo6.M0(2131746782, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new pr2(2131232258, 0), 1, 2, 0);
                this.I0.s(spannableStringBuilder, z);
                this.I0.setText((CharSequence) null);
                this.I0.setEnabled(false);
                this.I0.setInputType(1);
            } else {
                this.I0.setEnabled(true);
                int inputType = this.I0.getInputType();
                int i2 = this.a;
                if (inputType != i2) {
                    this.I0.setInputType(i2);
                }
                Q2();
                yx1 yx1Var = this.H3;
                if (yx1Var != null && yx1Var.k4 == 8 && yx1Var.m4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (yx1Var != null) {
                    j = yx1Var.getMessagesController().P1(yx1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (yx1Var != null) {
                    i = yx1Var.k4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.I0.setHintText(xo6.M0(2131742238, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(yx1Var.j4)) {
                        this.I0.setHintText(xo6.M0(2131752710, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(yx1Var.j4);
                    w02 w02Var3 = this.I0;
                    if (equalsIgnoreCase) {
                        w02Var3.setHintText(xo6.M0(2131752779, null));
                    } else {
                        w02Var3.setHintText(xo6.M0(2131752615, null));
                    }
                } else {
                    pr2[] pr2VarArr = this.r7;
                    if (z2) {
                        if (j > 0) {
                            a0 = djb.b1(xo6.a0(null, null, 2131743849, xo6.E((int) j, ','), pr2VarArr));
                        } else {
                            a0 = xo6.a0(null, null, 2131743850, new Object[0]);
                        }
                        this.I0.setHintText(a0);
                        pr2 pr2Var = pr2VarArr[0];
                        if (pr2Var != null) {
                            pr2Var.K = 0.9f;
                        }
                    } else if (this.T2 != null) {
                        this.I0.setHintText(xo6.M0(2131752649, null));
                    } else {
                        fi7 fi7Var2 = this.L3;
                        if (fi7Var2 != null && (replyMarkup2 = fi7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.I0.s(this.L3.k.reply_markup.placeholder, z);
                        } else if (this.R2 != null) {
                            w02 w02Var4 = this.I0;
                            if (this.S2) {
                                M0 = xo6.M0(2131752504, null);
                            } else {
                                M0 = xo6.M0(2131743374, null);
                            }
                            w02Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.I0.setHintText(djb.h1(false, xo6.a0(null, null, 2131743372, xo6.E((int) j, ',')), pr2VarArr));
                            pr2 pr2Var2 = pr2VarArr[0];
                            if (pr2Var2 != null) {
                                pr2Var2.K = 0.9f;
                            }
                        } else if (this.b1 && (fi7Var = this.e3) != null && (replyMarkup = fi7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.I0.s(this.e3.k.reply_markup.placeholder, z);
                        } else if (yx1Var != null && yx1Var.Z7()) {
                            fi7 fi7Var3 = this.M3;
                            if (fi7Var3 != null && (tL_forumTopic = fi7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.I0.s(xo6.a0(null, null, 2131743371, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic g = pq7.v1(this.U).m4.g(yx1Var.e.id, 1L);
                            if (g != null && (str = g.title) != null) {
                                this.I0.s(xo6.a0(null, null, 2131743371, str), z);
                            } else {
                                this.I0.s(xo6.M0(2131743374, null), z);
                            }
                        } else {
                            if (km3.y(this.I3)) {
                                TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
                                TLRPC.ChatFull O0 = pq7.v1(this.V.a).O0(-this.I3);
                                z4 = hh2.V(N0);
                                if (!z4 && hh2.M(N0, O0, false) == (-this.I3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.I0.setHintText(xo6.M0(2131745191, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User a2 = pq7.v1(this.V.a).a2(Long.valueOf(this.I3));
                            if (a2 != null && a2.bot_forum_view && !a2.bot_forum_can_manage_topics && yx1Var != null && !yx1Var.B4) {
                                this.I0.setHintText(xo6.M0(2131745186, null));
                            } else if (yx1Var != null && yx1Var.q8() && !yx1Var.B4) {
                                if (yx1Var.q4 == null || !yx1Var.z4) {
                                    z5 = false;
                                }
                                w02 w02Var5 = this.I0;
                                if (z5) {
                                    w02Var5.setHintText(xo6.M0(2131751928, null));
                                } else {
                                    w02Var5.setHintText(xo6.M0(2131745822, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.Y2;
                                w02 w02Var6 = this.I0;
                                if (z7) {
                                    w02Var6.s(xo6.M0(2131752216, "ChannelSilentBroadcast"), z);
                                } else {
                                    w02Var6.s(xo6.M0(2131752383, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.I0.setHintText(xo6.M0(2131743374, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean G() {
        w02 w02Var;
        Editable text;
        yx1 yx1Var = this.H3;
        if (yx1Var != null && !yx1Var.B() && !this.n6) {
            ut3 ut3Var = this.m1;
            if (ut3Var == null || !ut3Var.q()) {
                if (this.v2) {
                    if (this.w2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.T3 == null && (w02Var = this.I0) != null && (text = w02Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final ebd G0() {
        ebd ebdVar = this.u1;
        if (ebdVar == null) {
            ebd ebdVar2 = new ebd(getContext(), new c(this));
            this.u1 = ebdVar2;
            return ebdVar2;
        }
        return ebdVar;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            cn.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            nbd nbdVar = this.V1;
            if (nbdVar != null) {
                if (nbdVar.c.hasFocus()) {
                    cn.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            x(0.0f);
            pn9 pn9Var = this.l1;
            if (pn9Var != null) {
                pn9Var.setVisibility(8);
            }
            yj9 yj9Var = this.k1;
            if (yj9Var != null) {
                yj9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            e02 e02Var = this.N0;
            if (e02Var != null) {
                cn.r(this.e6);
                e02Var.setIconDimmed(false);
            }
        }
    }

    public final void G2(int i) {
        ImageView imageView;
        f02 f02Var;
        int M;
        f02 f02Var2;
        xz1 xz1Var;
        ut3 ut3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.t7 = i;
        if (this.I0 != null) {
            fi7 fi7Var = this.R2;
            if (fi7Var == null || fi7Var.D5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                e02 e02Var = this.N0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.o9) {
                    if (!this.p5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, e02Var.l() - cn.M(44.0f)) + cn.M(f);
                } else if ((i != 1 && i != 2) || (this.o1 && (ut3Var = this.m1) != null && ut3Var.r())) {
                    f02 f02Var3 = this.B2;
                    if (f02Var3 != null && f02Var3.getTag() != null) {
                        layoutParams.rightMargin = cn.M(50.0f);
                    } else {
                        layoutParams.rightMargin = cn.M(2.0f);
                    }
                } else {
                    xz1 xz1Var2 = this.p2;
                    if (xz1Var2 != null && xz1Var2.getVisibility() == 0 && (f02Var2 = this.B2) != null && f02Var2.getVisibility() == 0 && (xz1Var = this.j2) != null && xz1Var.getVisibility() == 0) {
                        M = cn.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        xz1 xz1Var3 = this.p2;
                        if ((xz1Var3 != null && xz1Var3.getVisibility() == 0) || (((imageView = this.A2) != null && imageView.getVisibility() == 0) || ((f02Var = this.B2) != null && f02Var.getTag() != null))) {
                            M = cn.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = cn.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = cn.M(48.0f) + M;
                    }
                }
                if (l0() && this.x3) {
                    w02 w02Var = this.I0;
                    if (w02Var == null) {
                        view = null;
                    } else {
                        view = (View) w02Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.d1) != null && aVar.getWidth() != 0) {
                        tz1 tz1Var = this.s2;
                        if (tz1Var != null && tz1Var.getWidth() > 0 && view.getParent() == tz1Var.getParent() && aVar.getParent() == tz1Var) {
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + tz1Var.getLeft())) - cn.O(41.0f)) - cn.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - cn.O(41.0f)) - cn.M(8.0f))));
                        } else {
                            M2 = cn.M(28.0f);
                        }
                    } else {
                        M2 = cn.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                if (W0()) {
                    layoutParams.rightMargin = cn.M(14.0f) - cn.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, e02Var.l() - cn.M(44.0f)));
                    e02 e02Var2 = this.x2;
                    if (e02Var2 != null && e02Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cn.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                tz1 tz1Var2 = this.i1;
                if (tz1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tz1Var2.getLayoutParams();
                    if (this.R2 == null) {
                        i3 = y50.d(44.0f, e02Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void H() {
        b6 b6Var = this.h1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.l3 = null;
        this.b6 = false;
        d1();
        if (this.h2 != null) {
            this.y = 0.0f;
            z2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.a();
        O2(true);
    }

    public final void H1() {
        long j;
        int i;
        if (this.G7 && this.H7) {
            k3();
            this.x8 = SystemClock.uptimeMillis();
        }
        g3(true);
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            a22 a22Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            a22Var.w1(2, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null && fi7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (g41.a) {
                dg9.s(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        x57 e0 = x57.e0(this.U);
        long j2 = this.I3;
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.B4) {
            j = yx1Var.c();
        } else {
            j = 0;
        }
        e0.F1(j2, j, null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        S0(false);
        R(true);
    }

    public final void H2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H2(boolean):void");
    }

    public final void I() {
        int i;
        if (this.W2 && this.g1) {
            a22 a22Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            a22Var.w1(5, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.v0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final ee2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ee2) {
                return (ee2) parent;
            }
        }
        return null;
    }

    public final void I1(TL_iv.RichMessage richMessage) {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            x57.e0(this.U).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void I2() {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        xz1 xz1Var;
        yx1 yx1Var;
        if (this.P == null && (xz1Var = this.C2) != null && xz1Var.getRight() != 0 && (yx1Var = this.H3) != null && km0.d(yx1Var.y8)) {
            SharedPreferences sharedPreferences = pq7.v1(this.U).d4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yx1Var.a(), true)) {
                SharedPreferences.Editor edit = pq7.v1(this.U).d4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yx1Var.a(), false).apply();
                ws5 ws5Var = new ws5(getContext(), 3);
                this.P = ws5Var;
                ws5Var.s(13.0f);
                setHintGlass(this.P);
                this.P.r(true);
                N1();
                this.P.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                this.P.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
                addView(this.P, mgf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ws5 ws5Var2 = this.P;
                ws5Var2.u0 = new my1(this, (byte) 0);
                ws5Var2.d = 8000L;
                ws5Var2.y();
            }
        }
    }

    public final long J0() {
        if (this.I1 > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = this.I1;
            if (uptimeMillis < j) {
                return Math.max(16L, j - SystemClock.uptimeMillis());
            }
            return 250L;
        }
        return 250L;
    }

    public final void J1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        u24.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        co[] coVarArr = (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class);
        if (coVarArr != null) {
            for (co coVar : coVarArr) {
                coVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rn.f());
            }
        }
        lj9.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        L1(z, i, i2, 0L, true);
    }

    public final void J2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        q12 q12Var;
        this.E0 = false;
        boolean z7 = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!hh2.v(chat) && (!hh2.s(chat) || !this.W2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.e1 = z5;
            this.b = hh2.t(chat);
            boolean q = hh2.q(chat);
            this.D0 = q;
            if (!this.b && !q) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.E0 = z6;
            if (z6) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            this.n = f;
            E2();
            if (!this.E0 && (q12Var = this.Y0) != null) {
                q12Var.J(-this.I3, !this.D0, !this.b);
            }
            this.B0 = hh2.s(chat);
            this.C0 = hh2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            if (chat != null) {
                if (!hh2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.n1 = z;
            if (chat != null && hh2.s(chat) && this.W2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r1 = z2;
        }
        if (this.n1 && this.D0 && !this.o9 && j7f.a(getContext())) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.o1 = z3;
        if (this.q1 && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.e1 = z4;
        n0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!ju3.h()) {
                ju3.k();
            }
        }
        if (this.e1) {
            f2 = 0.5f;
        }
        a aVar = this.d1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.e1) {
            i = M0(l8c.Fl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        c02 c02Var = this.f1;
        c02Var.setColorFilter(porterDuffColorFilter);
        c02Var.invalidate();
        F2(false);
        boolean z8 = this.g1;
        if (!this.B0 && z8) {
            z8 = false;
        }
        if (this.o1 && this.r1) {
            z8 = pq7.f1().getBoolean("currentModeVideo", false);
        }
        if (!this.C0 && !z8 && !this.o1) {
            if (!this.W2) {
                z7 = false;
            }
        } else {
            z7 = z8;
        }
        if (this.o1 && !this.r1) {
            z7 = false;
        }
        d2(z7, false);
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.e(l0());
        }
        c02Var.invalidate();
    }

    public final void K() {
        boolean z;
        w02 w02Var = this.I0;
        if ((w02Var == null || TextUtils.isEmpty(w02Var.getText())) && !this.r3 && !this.c4 && !Z0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Y();
        }
        ds0 ds0Var = this.p0;
        if (ds0Var != null) {
            boolean z2 = ds0Var.f;
            if (z2 != z) {
                ds0Var.f = z;
                ds0Var.requestLayout();
                ds0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                vz1 vz1Var = this.U0;
                Float valueOf = Float.valueOf(vz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(vz1Var, valueOf);
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    hashMap.put(w02Var2, Float.valueOf(w02Var2.getX()));
                }
            }
        }
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - cn.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - cn.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - cn.N(26.0f)) - cn.M(12.0f);
        iArr[1] = (cn.M(170.0f) + iArr2[1]) - cn.M(97.0f);
        return true;
    }

    public boolean K1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.K1():boolean");
    }

    public void K2(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        ?? r14;
        boolean z2;
        int i5;
        char c;
        float f;
        int i6;
        ?? r142;
        boolean z3;
        m22 m22Var;
        char c2;
        int i7;
        ValueAnimator valueAnimator;
        boolean z4;
        ?? r42;
        long j;
        float f2;
        float f3;
        long j2;
        long j3;
        long j4;
        int i8;
        char c3;
        long j5;
        int i9;
        char c4;
        long j6;
        long j7;
        j22 j22Var;
        j22 j22Var2;
        int i10;
        boolean z5;
        float f4;
        m22 m22Var2;
        float f5;
        float f6;
        float f7;
        ?? r143;
        int i11;
        long j8;
        long j9;
        float f8;
        float f9;
        m22 m22Var3;
        float f10;
        int i12;
        char c5;
        char c6;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        int i13;
        boolean z6;
        long j10;
        long j11;
        long j12;
        m22 m22Var4;
        float f11;
        m22 m22Var5;
        int i14;
        ?? r5;
        int i15;
        ?? r8;
        float f12;
        float f13;
        int i16;
        long j13;
        m22 m22Var6 = m22.a;
        m22 m22Var7 = m22.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            h3();
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i == 0 && this.G7 && this.H7) {
                T2(false);
                i3 = 4;
                i4 = 1;
                i2 = 2;
                r14 = 0;
                Z2(0.0f, 0L, 160L);
            } else {
                i2 = 2;
                i3 = 4;
                boolean z7 = true;
                boolean z8 = false;
                r14 = z8;
                i4 = z7;
                if (i == 3) {
                    r14 = z8;
                    i4 = z7;
                    if (this.G7) {
                        Z2(0.0f, 640L, 120L);
                        r14 = z8;
                        i4 = z7;
                    }
                }
            }
        } else {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            g3(z);
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        s3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            cn.r(runnable);
            this.j0 = null;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.Q = r14;
        }
        boolean z10 = this.x3;
        Property property = View.TRANSLATION_X;
        float f14 = 0.5f;
        Property property2 = View.ALPHA;
        Property property3 = View.SCALE_X;
        Property property4 = View.SCALE_Y;
        if (z10) {
            if (this.o3 == i4) {
                this.u7 = i;
                return;
            }
            if (this.u7 == 3) {
                r5 = i4;
            } else {
                r5 = r14;
            }
            if (r5 == false) {
                this.S = r14;
                this.w7 = r14;
                l lVar = this.G2;
                if (lVar != null) {
                    lVar.H.f(i4, r14, r14);
                }
                x57 e0 = x57.e0(this.U);
                long j14 = this.I3;
                yx1 yx1Var = this.H3;
                if (yx1Var != null && yx1Var.B4) {
                    j13 = yx1Var.c();
                } else {
                    j13 = 0;
                }
                e0.i2(j14, j13, this.S);
                this.a2 = 0L;
            }
            e0();
            this.o3 = i4;
            ?? r0 = this.Y0;
            if (r0 != 0) {
                r0.setEnabled(r14);
            }
            try {
                if (this.i3 == null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(536870918, "telegram:audio_record_lock");
                    this.i3 = newWakeLock;
                    newWakeLock.acquire();
                }
            } catch (Exception e) {
                tk4.f(e);
            }
            cn.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.v0(r14);
            }
            AnimatorSet animatorSet = this.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.m3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            h0();
            ?? r03 = this.h1;
            if (r03 != 0) {
                r03.setVisibility(r14);
            }
            g0();
            ?? r04 = this.F2;
            if (r04 != 0) {
                r04.Q = r14;
                r04.setVisibility(r14);
                this.F2.setAmplitude(0.0d);
            }
            ?? r05 = this.G2;
            if (r05 != 0) {
                r05.setVisibility(r14);
            }
            f22 f22Var = this.d2;
            if (f22Var != null) {
                f22Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            j22 j22Var3 = this.c1;
            if (l0()) {
                i15 = i3;
            } else {
                i15 = r14;
            }
            j22Var3.setVisibility(i15);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                if (l0()) {
                    i16 = i3;
                } else {
                    i16 = r14;
                }
                slideTextView.setVisibility(i16);
            }
            f22 f22Var2 = this.d2;
            if (f22Var2 != null) {
                f22Var2.e(l0());
            }
            this.c1.setTranslationX(cn.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(cn.M(20.0f));
                this.c2.setAlpha(0.0f);
                this.c2.setCancelToProgress(0.0f);
                this.c2.a();
                this.c2.setEnabled(i4);
            } else {
                slideTextView2.setTranslationX(0.0f);
                this.c2.setAlpha(0.0f);
                this.c2.setCancelToProgress(1.0f);
                this.c2.setEnabled(i4);
            }
            ?? r06 = this.F2;
            if (this.u7 == 3) {
                r8 = i4;
            } else {
                r8 = r14;
            }
            r06.h(r8);
            this.c3 = r14;
            d1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            vz1 vz1Var = this.U0;
            sz1 sz1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vz1Var, sz1Var, fArr);
            vz1 vz1Var2 = this.U0;
            sz1 sz1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vz1Var2, sz1Var2, fArr2);
            f22 f22Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(f22Var3, property4, fArr3);
            f22 f22Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(f22Var4, property3, fArr4);
            j22 j22Var4 = this.c1;
            boolean z11 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z11 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(j22Var4, property, fArr5);
            j22 j22Var5 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(j22Var5, property2, fArr6);
            Animator[] animatorArr = new Animator[6];
            animatorArr[z11 ? 1 : 0] = ofFloat;
            animatorArr[i4] = ofFloat2;
            animatorArr[i2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[i3] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorSet3.playTogether(animatorArr);
            SlideTextView slideTextView3 = this.c2;
            float[] fArr7 = new float[i4];
            fArr7[z11 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(slideTextView3, property, fArr7);
            Animator[] animatorArr2 = new Animator[i4];
            animatorArr2[z11 ? 1 : 0] = ofFloat7;
            animatorSet3.playTogether(animatorArr2);
            SlideTextView slideTextView4 = this.c2;
            float[] fArr8 = new float[i4];
            fArr8[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(slideTextView4, property2, fArr8);
            Animator[] animatorArr3 = new Animator[i4];
            animatorArr3[z11 ? 1 : 0] = ofFloat8;
            animatorSet3.playTogether(animatorArr3);
            l lVar2 = this.G2;
            if (lVar2 != null) {
                float[] fArr9 = new float[i4];
                fArr9[z11 ? 1 : 0] = 1.0f;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lVar2, property2, fArr9);
                Animator[] animatorArr4 = new Animator[i4];
                animatorArr4[z11 ? 1 : 0] = ofFloat9;
                animatorSet3.playTogether(animatorArr4);
            }
            if (this.f1 != null) {
                a aVar = this.d1;
                float[] fArr10 = new float[i4];
                f12 = 0.0f;
                fArr10[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(aVar, property2, fArr10);
                Animator[] animatorArr5 = new Animator[i4];
                animatorArr5[z11 ? 1 : 0] = ofFloat10;
                animatorSet3.playTogether(animatorArr5);
            } else {
                f12 = 0.0f;
            }
            ds0 ds0Var = this.p0;
            if (ds0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ds0Var, property4, fArr11);
                ds0 ds0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(ds0Var2, property3, fArr12);
                ds0 ds0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(ds0Var3, property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z11 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            w02 w02Var = this.I0;
            if (l0()) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            float[] fArr14 = new float[i4];
            fArr14[z11 ? 1 : 0] = f13;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(w02Var, property2, fArr14);
            tz1 tz1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(tz1Var, property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z11 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                w02 w02Var2 = this.I0;
                sz1 sz1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z11 ? 1 : 0] = cn.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(w02Var2, sz1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z11 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                pn9 pn9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(pn9Var, property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z11 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                yj9 yj9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(yj9Var, property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z11 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                yj9 yj9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(yj9Var2, property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z11 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                yj9 yj9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(yj9Var3, property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z11 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean o3 = o3();
                h02 h02Var = this.j1;
                if (o3) {
                    h02Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(m93.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z11 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(h02Var, property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z11 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(cn.M(30.0f));
                f02 f02Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(f02Var, property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z11 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                sz1 sz1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z11 ? 1 : 0] = cn.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(z8cVar, sz1Var4, fArr23);
                z8c z8cVar2 = this.h2;
                sz1 sz1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(z8cVar2, sz1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z11 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                xz1 xz1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(xz1Var, property2, fArr25);
                xz1 xz1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(xz1Var2, property3, fArr26);
                xz1 xz1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(xz1Var3, property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z11 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            b32 b32Var = this.e9;
            if (b32Var != null) {
                b32Var.e(z11 ? 1 : 0, z11, i4);
            }
            if (r5 != false && o3()) {
                animatorSet3.setStartDelay(110L);
            }
            AnimatorSet animatorSet5 = this.l3;
            AnimatorSet duration = animatorSet3.setDuration(150L);
            AnimatorSet duration2 = animatorSet4.setDuration(150L);
            RecordCircle recordCircle2 = this.F2;
            b bVar = this.m4;
            float[] fArr28 = new float[i4];
            fArr28[0] = 1.0f;
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(recordCircle2, bVar, fArr28).setDuration(300L);
            Animator[] animatorArr17 = new Animator[3];
            animatorArr17[0] = duration;
            animatorArr17[i4] = duration2;
            animatorArr17[2] = duration3;
            animatorSet5.playTogether(animatorArr17);
            if (r5 == false) {
                AnimatorSet animatorSet6 = this.l3;
                RecordCircle recordCircle3 = this.F2;
                d dVar = this.n4;
                float[] fArr29 = new float[i4];
                fArr29[0] = 1.0f;
                Animator[] animatorArr18 = new Animator[i4];
                animatorArr18[0] = ObjectAnimator.ofFloat(recordCircle3, dVar, fArr29).setDuration(300L);
                animatorSet6.playTogether(animatorArr18);
            }
            this.l3.addListener(new h(this, r5));
            this.l3.setInterpolator(new DecelerateInterpolator());
            this.l3.start();
            this.c1.b(this.a2);
        } else if (!this.c3 || i != 3) {
            PowerManager.WakeLock wakeLock = this.i3;
            if (wakeLock != null) {
                try {
                    wakeLock.release();
                    this.i3 = null;
                } catch (Exception e2) {
                    tk4.f(e2);
                }
            }
            cn.O3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().T4(this.I3, getThreadMessageId());
            this.o3 = false;
            q12 q12Var = this.Y0;
            if (q12Var != null) {
                q12Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                c02 c02Var = this.f1;
                if (c02Var != null) {
                    c02Var.setScaleX(1.0f);
                    this.f1.setScaleY(1.0f);
                }
                this.l3.removeAllListeners();
                this.l3.cancel();
            } else {
                z2 = false;
            }
            AnimatorSet animatorSet8 = this.m3;
            if (animatorSet8 != null) {
                animatorSet8.cancel();
            }
            w02 w02Var3 = this.I0;
            if (w02Var3 != null) {
                w02Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (!z2 && i != i3) {
                long j15 = 490;
                if (i == 3) {
                    e0();
                    g0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        pn9 pn9Var2 = this.l1;
                        if (pn9Var2 != null) {
                            pn9Var2.setVisibility(8);
                        }
                        tz1 tz1Var2 = this.i1;
                        if (tz1Var2 != null) {
                            tz1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        yj9 yj9Var4 = this.k1;
                        if (yj9Var4 != null) {
                            yj9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f10 = 1.0f;
                    } else {
                        h02 h02Var2 = this.j1;
                        if (h02Var2 != null) {
                            h02Var2.setVisibility(8);
                            d1();
                        }
                        tz1 tz1Var3 = this.i1;
                        if (tz1Var3 != null) {
                            i12 = 0;
                            tz1Var3.setVisibility(0);
                            f10 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f10 = 1.0f;
                            i12 = 0;
                        }
                        pn9 pn9Var3 = this.l1;
                        if (pn9Var3 != null) {
                            pn9Var3.setVisibility(i12);
                            this.l1.setAlpha(0.0f);
                        }
                    }
                    this.m5 = i4;
                    this.e5 = f10;
                    this.c5 = this.b5;
                    this.a5 = f10;
                    SlideTextView slideTextView6 = this.c2;
                    if (slideTextView6 != null) {
                        slideTextView6.setCancelToProgress(f10);
                    }
                    l lVar3 = this.G2;
                    if (lVar3 != null) {
                        lVar3.invalidate();
                    }
                    yj9 yj9Var5 = this.k1;
                    if (yj9Var5 != null) {
                        yj9Var5.setAlpha(0.0f);
                        this.k1.setScaleX(0.0f);
                        this.k1.setScaleY(0.0f);
                        this.k1.setProgress(0.0f);
                        this.k1.i();
                    }
                    if (!this.g1 && !this.m6) {
                        viewGroup = (ViewGroup) this.i1.getParent();
                        layoutParams = this.i1.getLayoutParams();
                        viewGroup.removeView(this.i1);
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        c5 = '\t';
                        c6 = 7;
                        if (this.R2 == null) {
                            i14 = y50.d(44.0f, this.N0.l(), 0);
                        } else {
                            i14 = 0;
                        }
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(measuredWidth - i14, cn.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = cn.M(7.0f);
                        layoutParams2.rightMargin = cn.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    } else {
                        c5 = '\t';
                        c6 = 7;
                        this.j1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    }
                    d1();
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    if (!z) {
                        h0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f15 = this.g5;
                            if (f15 != 0.0f && this.l1 != null) {
                                float interpolation = m93.j.getInterpolation(Math.max(0.0f, ((f15 - 0.38f) - 0.25f) / 0.37f));
                                pn9 pn9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                pn9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-cn.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        c02 c02Var2 = this.f1;
                        if (c02Var2 != null) {
                            if (this.g1) {
                                m22Var5 = m22Var7;
                            } else {
                                m22Var5 = m22Var6;
                            }
                            c02Var2.j(m22Var5, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        ds0 ds0Var4 = this.p0;
                        if (ds0Var4 != null) {
                            ds0Var4.setAlpha(0.0f);
                            this.p0.setScaleX(0.0f);
                            this.p0.setScaleY(0.0f);
                        }
                        if (this.g1) {
                            this.j1.setAlpha(1.0f);
                        }
                        if (viewGroup != null) {
                            this.e2.removeView(this.i1);
                            viewGroup.addView(this.i1, layoutParams);
                        }
                        this.i1.setAlpha(1.0f);
                        this.l1.setAlpha(1.0f);
                        this.h = 0.0f;
                        this.n = 0.0f;
                        E2();
                        d1();
                    } else {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat28 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat28.addUpdateListener(new qy1(this, (byte) 15));
                        ofFloat28.addListener(new i(this));
                        if (!this.g1) {
                            if (this.M1) {
                                j15 = 560;
                            } else {
                                j15 = 580;
                            }
                        }
                        ofFloat28.setDuration(j15);
                        if (this.M1 && !this.g1) {
                            ofFloat28.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet10 = new AnimatorSet();
                        f22 f22Var5 = this.d2;
                        float[] fArr30 = new float[i4];
                        fArr30[0] = 0.0f;
                        ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(f22Var5, property4, fArr30);
                        f22 f22Var6 = this.d2;
                        float[] fArr31 = new float[i4];
                        fArr31[0] = 0.0f;
                        ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(f22Var6, property3, fArr31);
                        j22 j22Var6 = this.c1;
                        float[] fArr32 = new float[i4];
                        fArr32[0] = 0.0f;
                        ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(j22Var6, property2, fArr32);
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.c1, property, -cn.M(20.0f));
                        ObjectAnimator ofFloat33 = ObjectAnimator.ofFloat(this.c2, property2, 0.0f);
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(this.k1, property2, 1.0f);
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(this.k1, property4, 1.0f);
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(this.k1, property3, 1.0f);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.I0, property2, 0.0f);
                        Animator[] animatorArr19 = new Animator[11];
                        animatorArr19[0] = ofFloat29;
                        animatorArr19[1] = ofFloat30;
                        animatorArr19[2] = ofFloat31;
                        animatorArr19[3] = ofFloat32;
                        animatorArr19[4] = ofFloat33;
                        animatorArr19[5] = ofFloat34;
                        animatorArr19[6] = ofFloat35;
                        animatorArr19[c6] = ofFloat36;
                        animatorArr19[8] = ofFloat37;
                        animatorArr19[c5] = ofFloat38;
                        animatorArr19[10] = ofFloat39;
                        animatorSet10.playTogether(animatorArr19);
                        if (this.k1 != null) {
                            if (o3() && this.g1) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f11);
                            this.k1.setScaleY(f11);
                        }
                        if (this.f1 != null) {
                            i13 = 1;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.d1, property3, 1.0f), ObjectAnimator.ofFloat(this.d1, property4, 1.0f));
                            c02 c02Var3 = this.f1;
                            if (this.g1) {
                                m22Var4 = m22Var7;
                            } else {
                                m22Var4 = m22Var6;
                            }
                            c02Var3.j(m22Var4, true);
                        } else {
                            i13 = 1;
                        }
                        ds0 ds0Var5 = this.p0;
                        if (ds0Var5 != null) {
                            float[] fArr33 = new float[i13];
                            fArr33[0] = 0.0f;
                            ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(ds0Var5, property2, fArr33);
                            ds0 ds0Var6 = this.p0;
                            float[] fArr34 = new float[i13];
                            fArr34[0] = 0.0f;
                            ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(ds0Var6, property3, fArr34);
                            ds0 ds0Var7 = this.p0;
                            float[] fArr35 = new float[i13];
                            fArr35[0] = 0.0f;
                            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(ds0Var7, property4, fArr35);
                            Animator[] animatorArr20 = new Animator[3];
                            animatorArr20[0] = ofFloat40;
                            animatorArr20[i13] = ofFloat41;
                            animatorArr20[2] = ofFloat42;
                            animatorSet10.playTogether(animatorArr20);
                        }
                        animatorSet10.addListener(new rz1(this, (byte) 11));
                        if (this.M1 && !this.g1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        long j16 = 120;
                        if (z6) {
                            j10 = 120;
                        } else {
                            j10 = 150;
                        }
                        animatorSet10.setDuration(j10);
                        if (z6) {
                            j11 = 0;
                        } else {
                            j11 = 150;
                        }
                        animatorSet10.setStartDelay(j11);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet9.playTogether(ObjectAnimator.ofFloat(this.j1, property2, 1.0f));
                            if (o3()) {
                                j12 = 220;
                            } else {
                                j12 = 150;
                            }
                            animatorSet9.setDuration(j12);
                            if (!o3()) {
                                j16 = 430;
                            }
                            animatorSet9.setStartDelay(j16);
                        }
                        this.l3.playTogether(animatorSet10, ofFloat28, animatorSet9);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    }
                } else if (i != 2 && i != 5) {
                    c02 c02Var4 = this.f1;
                    if (c02Var4 != null) {
                        c02Var4.setVisibility(0);
                    }
                    AnimatorSet animatorSet11 = new AnimatorSet();
                    ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                    vz1 vz1Var3 = this.U0;
                    sz1 sz1Var6 = this.S4;
                    if (!this.E0) {
                        f14 = 1.0f;
                    }
                    animatorSet11.playTogether(ofFloat43, ObjectAnimator.ofFloat(vz1Var3, sz1Var6, f14), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                    l lVar4 = this.G2;
                    if (lVar4 != null) {
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(lVar4, property2, 0.0f));
                        this.G2.h();
                    }
                    ds0 ds0Var8 = this.p0;
                    if (ds0Var8 != null) {
                        f7 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(ds0Var8, property4, 1.0f), ObjectAnimator.ofFloat(this.p0, property3, 1.0f), ObjectAnimator.ofFloat(this.p0, property2, 1.0f));
                    } else {
                        f7 = 1.0f;
                    }
                    c02 c02Var5 = this.f1;
                    if (c02Var5 != null) {
                        c02Var5.setScaleX(f7);
                        this.f1.setScaleY(f7);
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f7));
                        c02 c02Var6 = this.f1;
                        if (this.g1) {
                            m22Var3 = m22Var7;
                        } else {
                            m22Var3 = m22Var6;
                        }
                        c02Var6.j(m22Var3, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        D1();
                        z8c z8cVar3 = this.h2;
                        sz1 sz1Var7 = this.R4;
                        if (!r3() && !this.X6) {
                            f9 = 1.0f;
                        } else {
                            f9 = 0.0f;
                        }
                        i11 = 1;
                        r143 = 0;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(z8cVar3, sz1Var7, f9), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet11.playTogether(B());
                        xz1 xz1Var4 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(xz1Var4, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    f02 f02Var2 = this.B2;
                    if (f02Var2 != null) {
                        if (this.X6) {
                            f8 = 0.0f;
                        } else {
                            f8 = 1.0f;
                        }
                        float[] fArr36 = new float[i11];
                        fArr36[r143] = f8;
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(f02Var2, property2, fArr36);
                        ValueAnimator p2 = p(0.0f);
                        Animator[] animatorArr21 = new Animator[2];
                        animatorArr21[r143] = ofFloat44;
                        animatorArr21[i11] = p2;
                        animatorSet11.playTogether(animatorArr21);
                    }
                    animatorSet11.setDuration(150L);
                    animatorSet11.setStartDelay(200L);
                    AnimatorSet animatorSet12 = new AnimatorSet();
                    j22 j22Var7 = this.c1;
                    float[] fArr37 = new float[i11];
                    fArr37[r143] = 0.0f;
                    ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(j22Var7, property2, fArr37);
                    j22 j22Var8 = this.c1;
                    float[] fArr38 = new float[i11];
                    fArr38[r143] = cn.M(40.0f);
                    ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(j22Var8, property, fArr38);
                    SlideTextView slideTextView7 = this.c2;
                    float[] fArr39 = new float[i11];
                    fArr39[r143] = 0.0f;
                    ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(slideTextView7, property2, fArr39);
                    SlideTextView slideTextView8 = this.c2;
                    float[] fArr40 = new float[i11];
                    fArr40[r143] = cn.M(40.0f);
                    ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(slideTextView8, property, fArr40);
                    Animator[] animatorArr22 = new Animator[4];
                    animatorArr22[r143] = ofFloat45;
                    animatorArr22[i11] = ofFloat46;
                    animatorArr22[2] = ofFloat47;
                    animatorArr22[3] = ofFloat48;
                    animatorSet12.playTogether(animatorArr22);
                    animatorSet12.setDuration(150L);
                    float[] fArr41 = new float[i11];
                    fArr41[r143] = 1.0f;
                    ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this, "exitTransition", fArr41);
                    if (this.k0) {
                        j8 = 220;
                    } else {
                        j8 = 360;
                    }
                    ofFloat49.setDuration(j8);
                    this.K = 0.0f;
                    I2();
                    w02 w02Var4 = this.I0;
                    float[] fArr42 = new float[i11];
                    fArr42[r143] = 1.0f;
                    ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(w02Var4, property2, fArr42);
                    if (this.s == 1.0f) {
                        j9 = 150;
                    } else {
                        j9 = 450;
                    }
                    ofFloat50.setStartDelay(j9);
                    ofFloat50.setDuration(200L);
                    this.l3.playTogether(animatorSet11, animatorSet12, ofFloat50, ofFloat49);
                } else {
                    c02 c02Var7 = this.f1;
                    if (c02Var7 != null) {
                        c02Var7.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        cn.h3(new iz1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                        vz1 vz1Var4 = this.U0;
                        sz1 sz1Var8 = this.S4;
                        if (this.E0) {
                            f6 = 0.5f;
                        } else {
                            f6 = 1.0f;
                        }
                        i7 = 1;
                        animatorSet13.playTogether(ofFloat51, ObjectAnimator.ofFloat(vz1Var4, sz1Var8, f6), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f));
                    } else {
                        c2 = 0;
                        i7 = 1;
                    }
                    l lVar5 = this.G2;
                    int i17 = i7;
                    if (lVar5 != null) {
                        float[] fArr43 = new float[i17];
                        fArr43[c2] = 0.0f;
                        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(lVar5, property2, fArr43);
                        ofFloat52.setDuration(160L);
                        ofFloat52.setInterpolator(m93.g);
                        AnimatorSet animatorSet14 = this.l3;
                        Animator[] animatorArr23 = new Animator[i17];
                        animatorArr23[c2] = ofFloat52;
                        animatorSet14.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    ds0 ds0Var9 = this.p0;
                    if (ds0Var9 != null) {
                        float[] fArr44 = new float[i17];
                        fArr44[c2] = 1.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(ds0Var9, property4, fArr44);
                        ds0 ds0Var10 = this.p0;
                        float[] fArr45 = new float[i17];
                        fArr45[c2] = 1.0f;
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(ds0Var10, property3, fArr45);
                        ds0 ds0Var11 = this.p0;
                        float[] fArr46 = new float[i17];
                        fArr46[c2] = 1.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(ds0Var11, property2, fArr46);
                        Animator[] animatorArr24 = new Animator[3];
                        animatorArr24[c2] = ofFloat53;
                        animatorArr24[i17] = ofFloat54;
                        animatorArr24[2] = ofFloat55;
                        animatorSet13.playTogether(animatorArr24);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (f0 != null) {
                        SlideTextView slideTextView9 = this.c2;
                        float[] fArr47 = new float[i17];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(slideTextView9, property2, fArr47);
                        Animator[] animatorArr25 = new Animator[i17];
                        animatorArr25[c2] = ofFloat56;
                        animatorSet15.playTogether(animatorArr25);
                        valueAnimator = f0;
                    } else {
                        j22 j22Var9 = this.c1;
                        float[] fArr48 = new float[i17];
                        fArr48[c2] = 0.0f;
                        ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(j22Var9, property2, fArr48);
                        j22 j22Var10 = this.c1;
                        float[] fArr49 = new float[i17];
                        fArr49[c2] = -cn.M(20.0f);
                        ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(j22Var10, property, fArr49);
                        SlideTextView slideTextView10 = this.c2;
                        float[] fArr50 = new float[i17];
                        fArr50[c2] = 0.0f;
                        ObjectAnimator ofFloat59 = ObjectAnimator.ofFloat(slideTextView10, property2, fArr50);
                        SlideTextView slideTextView11 = this.c2;
                        valueAnimator = f0;
                        float[] fArr51 = new float[1];
                        fArr51[c2] = -cn.M(20.0f);
                        ObjectAnimator ofFloat60 = ObjectAnimator.ofFloat(slideTextView11, property, fArr51);
                        Animator[] animatorArr26 = new Animator[4];
                        animatorArr26[c2] = ofFloat57;
                        animatorArr26[1] = ofFloat58;
                        animatorArr26[2] = ofFloat59;
                        animatorArr26[3] = ofFloat60;
                        animatorSet15.playTogether(animatorArr26);
                    }
                    if (i != 5) {
                        this.d1.setScaleX(0.0f);
                        this.d1.setScaleY(0.0f);
                        xz1 xz1Var5 = this.j2;
                        if (xz1Var5 != null && xz1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        xz1 xz1Var6 = this.p2;
                        if (xz1Var6 != null && xz1Var6.getVisibility() == 0) {
                            this.p2.setScaleX(0.0f);
                            this.p2.setScaleY(0.0f);
                        }
                        animatorSet13.playTogether(ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f), ObjectAnimator.ofFloat(this.d1, property3, 1.0f), ObjectAnimator.ofFloat(this.d1, property4, 1.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                        if (this.h2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            D1();
                            z8c z8cVar4 = this.h2;
                            sz1 sz1Var9 = this.R4;
                            if (!r3() && !this.X6) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            i10 = 1;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(z8cVar4, sz1Var9, f5), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet13.playTogether(B());
                            xz1 xz1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(xz1Var7, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        b32 b32Var2 = this.e9;
                        boolean z12 = z5;
                        if (b32Var2 != null) {
                            b32Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        xz1 xz1Var8 = this.p2;
                        if (xz1Var8 != null) {
                            float[] fArr52 = new float[i10];
                            fArr52[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(xz1Var8, property3, fArr52);
                            xz1 xz1Var9 = this.p2;
                            float[] fArr53 = new float[i10];
                            fArr53[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(xz1Var9, property4, fArr53);
                            Animator[] animatorArr27 = new Animator[2];
                            animatorArr27[z12 ? 1 : 0] = ofFloat61;
                            animatorArr27[i10] = ofFloat62;
                            animatorSet13.playTogether(animatorArr27);
                        }
                        if (this.f1 != null) {
                            a aVar2 = this.d1;
                            float[] fArr54 = new float[i10];
                            fArr54[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(aVar2, property2, fArr54);
                            Animator[] animatorArr28 = new Animator[i10];
                            animatorArr28[z12 ? 1 : 0] = ofFloat63;
                            animatorSet13.playTogether(animatorArr28);
                            a aVar3 = this.d1;
                            float[] fArr55 = new float[i10];
                            fArr55[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(aVar3, property3, fArr55);
                            Animator[] animatorArr29 = new Animator[i10];
                            animatorArr29[z12 ? 1 : 0] = ofFloat64;
                            animatorSet13.playTogether(animatorArr29);
                            a aVar4 = this.d1;
                            float[] fArr56 = new float[i10];
                            fArr56[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(aVar4, property4, fArr56);
                            Animator[] animatorArr30 = new Animator[i10];
                            animatorArr30[z12 ? 1 : 0] = ofFloat65;
                            animatorSet13.playTogether(animatorArr30);
                            c02 c02Var8 = this.f1;
                            if (this.g1) {
                                m22Var2 = m22Var7;
                            } else {
                                m22Var2 = m22Var6;
                            }
                            c02Var8.j(m22Var2, i10);
                        }
                        f02 f02Var3 = this.B2;
                        if (f02Var3 != null) {
                            if (this.X6) {
                                f4 = 0.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            float[] fArr57 = new float[i10];
                            fArr57[0] = f4;
                            ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(f02Var3, property2, fArr57);
                            ValueAnimator p3 = p(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat66;
                            animatorArr31[i10] = p3;
                            animatorSet13.playTogether(animatorArr31);
                        }
                        j = 150;
                    } else {
                        AnimatorSet animatorSet16 = new AnimatorSet();
                        if (i != 5) {
                            animatorSet16.playTogether(ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                        }
                        if (this.h2 != null) {
                            ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                            if (viewPropertyAnimator4 != null) {
                                viewPropertyAnimator4.cancel();
                                this.i2 = null;
                            }
                            D1();
                            ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                            z8c z8cVar5 = this.h2;
                            sz1 sz1Var10 = this.R4;
                            if (!r3() && !this.X6) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            r42 = true;
                            animatorSet16.playTogether(ofFloat67, ObjectAnimator.ofFloat(z8cVar5, sz1Var10, f3));
                            animatorSet16.playTogether(B());
                            xz1 xz1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet16.playTogether(ObjectAnimator.ofFloat(xz1Var10, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        b32 b32Var3 = this.e9;
                        boolean z13 = z4;
                        int i18 = r42;
                        if (b32Var3 != null) {
                            b32Var3.e(z13 ? 1 : 0, z13, i18);
                        }
                        f02 f02Var4 = this.B2;
                        if (f02Var4 != null) {
                            if (this.X6) {
                                f2 = 0.0f;
                            } else {
                                f2 = 1.0f;
                            }
                            float[] fArr58 = new float[i18];
                            fArr58[z13 ? 1 : 0] = f2;
                            ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(f02Var4, property2, fArr58);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat68;
                            animatorArr32[i18] = p4;
                            animatorSet16.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet16.setDuration(150L);
                        animatorSet16.setStartDelay(110L);
                        animatorSet16.addListener(new rz1(this, (byte) 12));
                        AnimatorSet animatorSet17 = this.l3;
                        Animator[] animatorArr33 = new Animator[i18];
                        animatorArr33[0] = animatorSet16;
                        animatorSet17.playTogether(animatorArr33);
                    }
                    animatorSet13.setDuration(j);
                    if (this.G1) {
                        j2 = 0;
                    } else {
                        j2 = 700;
                    }
                    animatorSet13.setStartDelay(j2);
                    if (this.G1) {
                        j3 = 110;
                    } else if (valueAnimator != null) {
                        j3 = 140;
                    } else {
                        j3 = 200;
                    }
                    animatorSet15.setDuration(j3);
                    if (!this.G1 && valueAnimator == null) {
                        j4 = 200;
                    } else {
                        j4 = 0;
                    }
                    animatorSet15.setStartDelay(j4);
                    if (valueAnimator != null && (j22Var = this.c1) != null) {
                        j22Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(j22Var2.getHeight() / 2.0f);
                        AnimatorSet animatorSet18 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(this.c1, property2, 0.0f);
                        j22 j22Var11 = this.c1;
                        animatorSet18.playTogether(ofFloat69, ObjectAnimator.ofFloat(j22Var11, property, j22Var11.getTranslationX() - cn.M(6.0f)), ObjectAnimator.ofFloat(this.c1, property3, 0.94f), ObjectAnimator.ofFloat(this.c1, property4, 0.94f));
                        animatorSet18.setDuration(140L);
                        animatorSet18.setInterpolator(m93.g);
                        this.l3.playTogether(animatorSet18);
                    } else {
                        i8 = 1;
                        c3 = 0;
                    }
                    this.K = 0.0f;
                    I2();
                    w02 w02Var5 = this.I0;
                    float[] fArr59 = new float[i8];
                    fArr59[c3] = 1.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(w02Var5, property2, fArr59);
                    if (this.G1) {
                        j5 = 110;
                    } else if (this.s == 1.0f) {
                        j5 = 300;
                    } else {
                        j5 = 700;
                    }
                    ofFloat70.setStartDelay(j5);
                    ofFloat70.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat70.setStartDelay(Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat70.setDuration(320L);
                        ofFloat70.setInterpolator(m93.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet x3 = x3();
                        if (x3 != null) {
                            this.l3.playTogether(x3);
                        }
                    } else {
                        i9 = 1;
                        c4 = 0;
                    }
                    AnimatorSet animatorSet19 = this.l3;
                    float[] fArr60 = new float[i9];
                    fArr60[c4] = this.b5;
                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", fArr60).setDuration(200L);
                    Animator[] animatorArr34 = new Animator[4];
                    animatorArr34[c4] = animatorSet13;
                    animatorArr34[i9] = animatorSet15;
                    animatorArr34[2] = ofFloat70;
                    animatorArr34[3] = duration4;
                    animatorSet19.playTogether(animatorArr34);
                    if (i == 5) {
                        this.F2.a();
                        float[] fArr61 = new float[i9];
                        fArr61[c4] = 1.0f;
                        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", fArr61).setDuration(200L);
                        duration5.setInterpolator(m93.j);
                        AnimatorSet animatorSet20 = this.l3;
                        Animator[] animatorArr35 = new Animator[i9];
                        animatorArr35[c4] = duration5;
                        animatorSet20.playTogether(animatorArr35);
                    } else {
                        float[] fArr62 = new float[i9];
                        fArr62[c4] = 1.0f;
                        ObjectAnimator ofFloat71 = ObjectAnimator.ofFloat(this, "exitTransition", fArr62);
                        if (this.G1) {
                            j6 = 280;
                        } else {
                            j6 = 360;
                        }
                        ofFloat71.setDuration(j6);
                        if (this.G1) {
                            j7 = 0;
                        } else {
                            j7 = 490;
                        }
                        ofFloat71.setStartDelay(j7);
                        this.l3.playTogether(ofFloat71);
                    }
                    f22 f22Var7 = this.d2;
                    if (f22Var7 != null) {
                        if (this.G1) {
                            f22Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean o32 = o3();
                            f22 f22Var8 = this.d2;
                            if (o32) {
                                f22Var8.c();
                            } else {
                                f22Var8.b();
                            }
                        }
                    }
                }
            } else {
                float f16 = 0.5f;
                c02 c02Var9 = this.f1;
                if (c02Var9 != null) {
                    c02Var9.setVisibility(0);
                }
                AnimatorSet animatorSet21 = this.l3;
                ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                vz1 vz1Var5 = this.U0;
                sz1 sz1Var11 = this.S4;
                if (!this.E0) {
                    f16 = 1.0f;
                }
                animatorSet21.playTogether(ofFloat72, ObjectAnimator.ofFloat(vz1Var5, sz1Var11, f16), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.c1, property2, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
                l lVar6 = this.G2;
                if (lVar6 != null) {
                    i5 = 1;
                    c = 0;
                    this.l3.playTogether(ObjectAnimator.ofFloat(lVar6, property2, 0.0f));
                    this.G2.h();
                } else {
                    i5 = 1;
                    c = 0;
                }
                ds0 ds0Var12 = this.p0;
                if (ds0Var12 != null) {
                    AnimatorSet animatorSet22 = this.l3;
                    float[] fArr63 = new float[i5];
                    f = 1.0f;
                    fArr63[c] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(ds0Var12, property4, fArr63);
                    ds0 ds0Var13 = this.p0;
                    float[] fArr64 = new float[i5];
                    fArr64[c] = 1.0f;
                    ObjectAnimator ofFloat74 = ObjectAnimator.ofFloat(ds0Var13, property3, fArr64);
                    ds0 ds0Var14 = this.p0;
                    float[] fArr65 = new float[i5];
                    fArr65[c] = 1.0f;
                    ObjectAnimator ofFloat75 = ObjectAnimator.ofFloat(ds0Var14, property2, fArr65);
                    Animator[] animatorArr36 = new Animator[3];
                    animatorArr36[c] = ofFloat73;
                    animatorArr36[i5] = ofFloat74;
                    animatorArr36[2] = ofFloat75;
                    animatorSet22.playTogether(animatorArr36);
                } else {
                    f = 1.0f;
                }
                c02 c02Var10 = this.f1;
                if (c02Var10 != null) {
                    c02Var10.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f));
                    c02 c02Var11 = this.f1;
                    if (this.g1) {
                        m22Var = m22Var7;
                    } else {
                        m22Var = m22Var6;
                    }
                    c02Var11.j(m22Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet23 = this.l3;
                    ValueAnimator p5 = p(0.0f);
                    f02 f02Var5 = this.B2;
                    float[] fArr66 = new float[i6];
                    fArr66[0] = 1.0f;
                    ObjectAnimator ofFloat76 = ObjectAnimator.ofFloat(f02Var5, property2, fArr66);
                    Animator[] animatorArr37 = new Animator[2];
                    animatorArr37[0] = p5;
                    animatorArr37[i6] = ofFloat76;
                    animatorSet23.playTogether(animatorArr37);
                }
                if (this.h2 != null) {
                    ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                    if (viewPropertyAnimator5 != null) {
                        viewPropertyAnimator5.cancel();
                        this.i2 = null;
                    }
                    D1();
                    AnimatorSet animatorSet24 = this.l3;
                    z3 = true;
                    r142 = 0;
                    float f17 = 0.0f;
                    ObjectAnimator ofFloat77 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                    z8c z8cVar6 = this.h2;
                    sz1 sz1Var12 = this.R4;
                    if (!r3()) {
                        f17 = 1.0f;
                    }
                    animatorSet24.playTogether(ofFloat77, ObjectAnimator.ofFloat(z8cVar6, sz1Var12, f17));
                    this.l3.playTogether(B());
                    AnimatorSet animatorSet25 = this.l3;
                    xz1 xz1Var11 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet25.playTogether(ObjectAnimator.ofFloat(xz1Var11, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r07 = this.e9;
                if (r07 != 0) {
                    r07.e(r142, r142, z3);
                }
                this.c3 = z3;
                d1();
                this.l3.setDuration(150L);
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            j22 j22Var12 = this.c1;
            if (j22Var12 != null) {
                j22Var12.c();
            }
        } else {
            return;
        }
        this.R3.a();
        O2(true);
        this.u7 = i;
        t0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        yx1 yx1Var = this.H3;
        if (yx1Var == null) {
            return;
        }
        J2(yx1Var.e, yx1Var.y8);
    }

    public final boolean L0(float[] fArr) {
        e02 e02Var = this.N0;
        if (e02Var != null && e02Var.s0) {
            e02Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(e02Var.getTranslationX()), iArr[1] - Math.round(e02Var.getTranslationY())};
            View rootView = e02Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + e02Var.n0) - e02Var.p0 <= rootView.getWidth() && iArr[0] + e02Var.n0 + e02Var.p0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + e02Var.n0;
                int i2 = iArr[1];
                fArr[1] = i2 + e02Var.o0;
                fArr[2] = e02Var.p0;
                fArr[3] = i + e02Var.q0;
                fArr[4] = i2 + e02Var.r0;
                return true;
            }
        }
        return false;
    }

    public boolean L1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1(boolean, int, int, long, boolean):boolean");
    }

    public final void L2() {
        int M0 = M0(l8c.Uf);
        int M02 = M0(l8c.De);
        int M03 = M0(l8c.Pf);
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.h(M0, "Cup Red");
            this.k1.h(M0, "Box Red");
            this.k1.h(M03, "Cup Grey");
            this.k1.h(M03, "Box Grey");
            this.k1.h(M03, "Box_Grey 2");
            this.k1.h(M03, "Line 1");
            this.k1.h(M03, "Line 2");
            this.k1.h(M03, "Line 3");
            this.k1.h(M02, "Line 1 Dup");
            this.k1.h(M02, "Line 2 Dup");
            this.k1.h(M02, "Line 3 Dup");
        }
    }

    public final void M() {
        h8c h8cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        xz1 xz1Var = this.j2;
        vz1 vz1Var = this.U0;
        boolean z = false;
        if (i >= 29 && ((h8cVar = this.N4) == null ? l8c.I.o() : h8cVar.a())) {
            if (this.H8 == null) {
                this.H8 = new Paint();
            }
            Paint paint = this.I8;
            if (paint == null) {
                paint = new Paint();
                this.I8 = paint;
            }
            Paint[] paintArr = {this.H8, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.H8.setAlpha(179);
            this.H8.setColorFilter(new PorterDuffColorFilter(or2.f(0.2f, -1, M0(l8c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.I8.setAlpha(138);
            this.J8 = true;
            Z1(vz1Var, true, this.H8);
            Z1(xz1Var, true, this.H8);
            boolean h1 = l8c.h1(h8cVar);
            Z1(this.p2, h1, this.H8);
            Z1(imageView, h1, this.H8);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Z1((View) obj, h1, this.H8);
            }
            w02 w02Var = this.I0;
            if (w02Var != null && w02Var.length() == 0) {
                z = true;
            }
            Z1(w02Var, z, this.I8);
        } else if (this.J8) {
            this.J8 = false;
            Z1(vz1Var, false, null);
            Z1(xz1Var, false, null);
            Z1(this.p2, false, null);
            Z1(imageView, false, null);
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                Z1((View) obj2, false, null);
            }
            Z1(this.I0, false, null);
        }
    }

    public final int M0(int i) {
        if (i == l8c.Of) {
            i = l8c.Je;
        }
        h8c h8cVar = this.N4;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    public final void M1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                Q0(false);
            } else if (z3) {
                v1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.H(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        boolean z;
        l1a l1aVar = this.u2;
        if (l1aVar != null) {
            boolean z2 = this.v2;
            if (this.w2 != null && this.R2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.v2 = z;
            e02 e02Var = this.N0;
            ImageView imageView = this.V0;
            vz1 vz1Var = this.U0;
            if (z) {
                l1aVar.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.setVisibility(8);
                }
                vz1Var.setVisibility(8);
                imageView.setVisibility(0);
                e02Var.setLocked(!hwc.h(this.U).p());
            } else {
                l1aVar.setVisibility(8);
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    w02Var2.setVisibility(0);
                }
                vz1Var.setVisibility(0);
                imageView.setVisibility(8);
                e02Var.setLocked(false);
            }
            D2();
            if (z2 != this.v2) {
                R(true);
            }
        }
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        fi7 fi7Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.I3 < 0 && this.O4 && this.R2 == null && (qb4.g(this.U).e(str, this.V8) > 0 || ((fi7Var = this.L3) != null && fi7.o3(fi7Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        fp0 fp0Var = this.i9;
        if (fp0Var.f != z2) {
            z3 = true;
        }
        fp0Var.a(z2, z);
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.y = z2;
            e02Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final boolean N0() {
        if (this.p9 == 3) {
            return true;
        }
        return false;
    }

    public final void N1() {
        ws5 ws5Var = this.P;
        if (ws5Var == null) {
            return;
        }
        ws5Var.v(u24.p(cn.W2(xo6.a0(null, null, 2131743208, uwc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new my1(this, (byte) 11)));
        ws5 ws5Var2 = this.P;
        ws5Var2.h = ws5.a(ws5Var2.getText(), this.P.getTextPaint());
    }

    public final void N2(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        Integer num;
        int i3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = km3.y(this.I3);
        ImageView imageView = this.A2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            this.Y2 = pq7.v1(this.U).c4.getBoolean("silent_" + this.I3, false);
            if (hh2.T(N0) && ((N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !N0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z2 = z2;
            if (imageView != null) {
                e93 e93Var = this.i0;
                if (e93Var == null) {
                    e93Var = new e93(getContext(), 2131231519);
                    this.i0 = e93Var;
                }
                e93Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                if (z8cVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                G2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.R3 != null && !d() && this.R3.a0()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !this.D2 && !this.x3) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            i0();
        }
        f02 f02Var = this.B2;
        if (f02Var != null) {
            if ((f02Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
                if (imageView != null) {
                    if (z3 || !z2 || this.B2.getVisibility() == 0) {
                        i4 = 8;
                    }
                    if (i4 != imageView.getVisibility()) {
                        imageView.setVisibility(i4);
                        return;
                    }
                    return;
                }
                return;
            }
            f02 f02Var2 = this.B2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            f02Var2.setTag(num);
        } else if (imageView != null) {
            if (!z3 && z2) {
                i = 0;
            } else {
                i = 8;
            }
            if (i != imageView.getVisibility()) {
                imageView.setVisibility(i);
            }
        }
        AnimatorSet animatorSet = this.E2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.E2 = null;
        }
        float f4 = 0.0f;
        float f5 = 0.1f;
        if (z && !z2) {
            f02 f02Var3 = this.B2;
            if (f02Var3 != null) {
                if (z4) {
                    f02Var3.setVisibility(0);
                }
                this.B2.setPivotX(cn.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                f02 f02Var4 = this.B2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f02Var4, View.ALPHA, f4);
                f02 f02Var5 = this.B2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f02Var5, View.SCALE_X, f3);
                f02 f02Var6 = this.B2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(f02Var6, View.SCALE_Y, f5));
                this.E2.setDuration(180L);
                this.E2.addListener(new qz1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        f02 f02Var7 = this.B2;
        if (f02Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f02Var7.setVisibility(i2);
            f02 f02Var8 = this.B2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            f02Var8.setAlpha(f);
            f02 f02Var9 = this.B2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            f02Var9.setScaleX(f2);
            f02 f02Var10 = this.B2;
            if (z4) {
                f5 = 1.0f;
            }
            f02Var10.setScaleY(f5);
            if (imageView != null) {
                if (!z2 || this.B2.getVisibility() == 0) {
                    i4 = 8;
                }
                imageView.setVisibility(i4);
            }
            this.B2.setTranslationX(0.0f);
        } else if (imageView != null) {
            if (!z2) {
                i4 = 8;
            }
            imageView.setVisibility(i4);
        }
    }

    public final boolean O0() {
        w02 w02Var = this.I0;
        if (w02Var != null && w02Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void O1(mv6 mv6Var, boolean z) {
        this.V8 = mv6Var;
        if (mv6Var.m() == 1 && ((TL_bots.BotInfo) mv6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) mv6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.m0 = tL_botMenuButton.text;
                this.n0 = tL_botMenuButton.url;
                this.p9 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.p9 = 2;
            } else {
                this.p9 = 1;
            }
        } else {
            this.p9 = 1;
        }
        cs0 cs0Var = this.r0;
        if (cs0Var != null) {
            cs0Var.E(mv6Var);
        }
        A2(z);
        N(z);
    }

    public void O2(boolean z) {
        P2(false, z);
    }

    public final void P() {
        boolean z;
        boolean z2;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            d2(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (km3.y(this.I3)) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            if (hh2.T(N0) && !N0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = hh2.s(N0);
            this.C0 = hh2.v(N0);
        } else {
            z = false;
        }
        if (!yxa.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (yxa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences f1 = pq7.f1();
            if (z) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            z2 = f1.getBoolean(str, z);
        } else {
            z2 = false;
        }
        if (!this.B0 && z2) {
            z2 = false;
        }
        if (!this.C0 && !z2) {
            if (!this.W2) {
                z3 = false;
            }
        } else {
            z3 = z2;
        }
        d2(z3, false);
    }

    public final void P0() {
        ws5 ws5Var = this.R;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = this.P;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
    }

    public final void P1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        A2(z2);
    }

    public final void P2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        w02 w02Var;
        qqa qqaVar;
        qqa qqaVar2;
        AnimatorSet animatorSet;
        tz1 tz1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                peer2 = this.R3.g();
                chat = null;
            } else {
                TLRPC.Chat N0 = pq7.v1(this.U).N0(Long.valueOf(-this.I3));
                TLRPC.ChatFull O0 = pq7.v1(this.U).O0(-this.I3);
                if (O0 != null) {
                    peer = O0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = N0;
                peer2 = peer3;
            }
            if (peer2 == null && this.R3.r() != null && !this.R3.r().peers.isEmpty()) {
                peer2 = this.R3.r().peers.get(0).peer;
            }
            yx1 yx1Var = this.H3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.R3.r() == null || this.R3.r().peers.size() > 1) && !Y0() && !c1() && (((animatorSet = this.l3) == null || !animatorSet.isRunning() || this.b6) && (((tz1Var = this.i1) == null || tz1Var.getVisibility() != 0) && ((this.o9 || ((!hh2.V(chat) || hh2.k(chat)) && !hh2.p0(chat))) && (yx1Var == null || yx1Var.k4 != 9)))))) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j0();
            }
            if (peer2 != null) {
                int i = (peer2.channel_id > 0L ? 1 : (peer2.channel_id == 0L ? 0 : -1));
                int i2 = this.U;
                if (i != 0) {
                    TLRPC.Chat N02 = pq7.v1(i2).N0(Long.valueOf(peer2.channel_id));
                    if (N02 != null && (qqaVar2 = this.t0) != null) {
                        qqaVar2.setAvatar(N02);
                        this.t0.setContentDescription(xo6.a0(null, null, 2131754771, N02.title));
                    }
                } else {
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(peer2.user_id));
                    if (a2 != null && (qqaVar = this.t0) != null) {
                        qqaVar.setAvatar(a2);
                        this.t0.setContentDescription(xo6.a0(null, null, 2131754771, j03.m(0, a2.first_name, a2.last_name)));
                    }
                }
            }
            qqa qqaVar3 = this.t0;
            if (qqaVar3 == null || qqaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = cn.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            qqa qqaVar4 = this.t0;
            if (qqaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qqaVar4.getLayoutParams();
                qqa qqaVar5 = this.t0;
                if (z3) {
                    f3 = ((-qqaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-qqaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                qqa qqaVar6 = this.t0;
                if (qqaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) qqaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                int i3 = 8;
                vz1 vz1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (w02Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + w02Var.getLeft();
                    float translationX2 = vz1Var.getTranslationX() + vz1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    w02 w02Var2 = this.I0;
                    w02Var2.getViewTreeObserver().addOnPreDrawListener(new l12(this, w02Var2, translationX, translationX2));
                } else if ((this.o9 || (yx1Var != null && yx1Var.h7() == 0 && yx1Var.k6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    qqa qqaVar7 = this.t0;
                    if (qqaVar7 != null) {
                        qqaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new ry1(this, f8, f6, f, f7, (byte) 1));
                    duration.addListener(new m12(this, z3, f, f8, f7, f6));
                    duration.start();
                    qqa qqaVar8 = this.t0;
                    if (qqaVar8 != null) {
                        qqaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        j0();
                    }
                    qqa qqaVar9 = this.t0;
                    if (qqaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        qqaVar9.setVisibility(i3);
                        this.t0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    vz1Var.setTranslationX(f5);
                    this.K = f5;
                    I2();
                    qqa qqaVar10 = this.t0;
                    if (qqaVar10 != null) {
                        qqaVar10.setAlpha(f9);
                        this.t0.setTag(null);
                    }
                }
            }
        }
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        fi7 fi7Var;
        w02 w02Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        wqd wqdVar;
        boolean z4 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            if (i > 0) {
                z4 = true;
            }
            this.r3 = z4;
            K();
            return;
        }
        if (i > cn.M(50.0f) && this.r3 && !cn.E) {
            if (z) {
                this.q3 = i;
                pq7.e1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                pq7.e1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        i6b i6bVar = this.e2;
        yx1 yx1Var = this.H3;
        if (Z0) {
            if (z) {
                i2 = this.q3;
            } else {
                i2 = this.p3;
            }
            if (yx1Var != null && yx1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) yx1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                n12 n12Var = this.z2;
                if (!n12Var.f) {
                    i2 = Math.min(n12Var.getKeyboardHeight(), i2);
                }
            }
            int i5 = this.X2;
            if (i5 == 0) {
                view = this.Y0;
            } else if (i5 == 1) {
                view = this.z2;
            } else {
                view = null;
            }
            n12 n12Var2 = this.z2;
            if (n12Var2 != null) {
                n12Var2.setPanelHeight(i2);
                wqd wqdVar2 = this.d9;
                if (wqdVar2 != null && i2 > 0 && this.X2 == 1) {
                    ((zqd) wqdVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i3 = layoutParams.width) != (i4 = cn.q.x) || layoutParams.height != i2) && ((wqdVar = this.d9) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (wqdVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (i6bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        i6bVar.requestLayout();
                        r1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && A1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new rz1(this, (byte) 0));
                            cn.h3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            r1();
            return;
        }
        this.D3 = i;
        this.E3 = z;
        boolean z5 = this.r3;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r3 = z2;
        K();
        if (this.r3 && Z0() && this.t4 == null) {
            o2(0, this.X2, true, true);
        } else if (!this.r3 && !Z0() && (fi7Var = this.e3) != null && this.L3 != fi7Var && !N0() && !C() && !org.telegram.ui.ActionBar.e.hasSheets(yx1Var) && (((w02Var = this.I0) == null || TextUtils.isEmpty(w02Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = i6bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z3 = this.r3) && z3 != z5 && !Z0()) {
            this.s3 = 0;
            i6bVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            cn.r(this.j4);
        }
        r1();
    }

    public final void Q0(boolean z) {
        R0(z, false, true);
    }

    public final void Q1(defpackage.fi7 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q1(fi7, boolean, boolean):void");
    }

    public final void Q2() {
        int b;
        int i;
        int i2;
        long starsPrice = getStarsPrice();
        if (starsPrice > 0) {
            starsPrice *= getMessagesCount();
        }
        boolean z = true;
        if (this.o5 != starsPrice) {
            View sendButtonInternal = getSendButtonInternal();
            this.o5 = starsPrice;
            View sendButtonInternal2 = getSendButtonInternal();
            if (sendButtonInternal != sendButtonInternal2) {
                sendButtonInternal2.setVisibility(sendButtonInternal.getVisibility());
                sendButtonInternal2.setAlpha(sendButtonInternal.getAlpha());
                sendButtonInternal2.setScaleX(sendButtonInternal.getScaleX());
                sendButtonInternal2.setScaleY(sendButtonInternal.getScaleY());
                sendButtonInternal.setVisibility(8);
            }
            this.N0.i(1, starsPrice, true);
            G2(this.t7);
        }
        if (this.o9) {
            Z();
            boolean y = y();
            int i3 = this.U;
            if (y) {
                int[] iArr = pq7.v1(i3).Z3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = ps5.b(i3, (int) starsPrice, 1);
            }
            if (this.g0 != b) {
                this.g0 = b;
                if (b > 0) {
                    int i4 = b - this.h0;
                    if (this.o9) {
                        i = 5;
                    } else {
                        i = 100;
                    }
                    if (i4 <= i) {
                        if (i4 < -9999) {
                            i4 = -9999;
                        }
                        Z();
                        NumberTextView numberTextView = this.f0;
                        if (numberTextView.getVisibility() != 0) {
                            z = false;
                        }
                        numberTextView.a(i4, z);
                        if (this.f0.getVisibility() != 0) {
                            this.f0.setVisibility(0);
                            this.f0.setAlpha(0.0f);
                            this.f0.setScaleX(0.5f);
                            this.f0.setScaleY(0.5f);
                        }
                        this.f0.animate().setListener(null).cancel();
                        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                        NumberTextView numberTextView2 = this.f0;
                        if (i4 < 0) {
                            i2 = l8c.j7;
                        } else {
                            i2 = l8c.s6;
                        }
                        numberTextView2.setTextColor(M0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.f0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rz1(this, (byte) 3));
                }
            }
        }
    }

    public final void R(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R(boolean):void");
    }

    public final boolean R0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (Z0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    pq7.v1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                q12 q12Var = this.Y0;
                if (q12Var != null) {
                    q12Var.r(true);
                }
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.requestFocus();
                }
                g2(false, true, false, true);
                if (this.q4) {
                    R(true);
                    return true;
                }
            } else if (this.J2 != 0) {
                f2(0, false);
                this.Y0.r(false);
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    w02Var2.requestFocus();
                }
            } else if (this.r4) {
                g2(false, true, false, true);
                return true;
            } else {
                if (z3 && !z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                o2(0, 0, true, z4);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void R1(fi7 fi7Var, String str, boolean z, boolean z2) {
        w02 w02Var;
        TLRPC.User user;
        cqa b;
        String str2;
        if (str != null && getVisibility() == 0 && (w02Var = this.I0) != null) {
            pna pnaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = w02Var.getText().toString();
                if (fi7Var != null && km3.y(this.I3)) {
                    user2 = pq7.v1(this.V.a).a2(Long.valueOf(fi7Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.g3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = yz6.m(str, "@", uwc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = y50.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.J3 = true;
                this.I0.setText(str2);
                w02 w02Var2 = this.I0;
                w02Var2.setSelection(w02Var2.getText().length());
                this.J3 = false;
                a22 a22Var = this.R3;
                if (a22Var != null) {
                    a22Var.D0(this.I0.getText(), true, false);
                }
                if (!this.r3 && this.X2 == -1) {
                    u1();
                }
            } else if (this.K0 > 0 && !d()) {
                a22 a22Var2 = this.R3;
                if (a22Var2 != null) {
                    h22 h22Var = this.J0;
                    a22Var2.N0(h22Var, ((p5b) h22Var.c).getText(), true);
                }
            } else {
                if (fi7Var != null && km3.y(this.I3)) {
                    user = pq7.v1(this.V.a).a2(Long.valueOf(fi7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.g3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = cqa.b(yz6.m(str, "@", uwc.p(user)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = cqa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                yx1 yx1Var = this.H3;
                if (yx1Var != null) {
                    pnaVar = yx1Var.e7();
                }
                b.K = pnaVar;
                b.Q = this.G8;
                this.G8 = 0L;
                this.N0.setEffect(0L);
                v(b);
                eqa.B(this.U).q0(b);
            }
        }
    }

    public final void R2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R2():void");
    }

    public final void S() {
        int i;
        if (this.Y0 != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                i = this.q3;
            } else {
                i = this.p3;
            }
            int M = ((((this.g2 - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, cn.M(175.0f) + i);
            }
            int i2 = this.Y0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.t4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.t4 = null;
                }
                this.v4 = M;
                s02 s02Var = this.l4;
                if (i2 > M) {
                    iz1 iz1Var = new iz1(this, (byte) 0);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = iz1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wqd wqdVar = this.d9;
                        int i3 = this.v4 - i;
                        if (wqdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, s02Var, -i3), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new qy1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(m93.f);
                        animatorSet2.addListener(new v5(this, iz1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    w02 w02Var = this.I0;
                    if (w02Var != null) {
                        int selectionStart = w02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        w02 w02Var2 = this.I0;
                        w02Var2.setText(w02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wqd wqdVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (wqdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, s02Var, -i4), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new qy1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(m93.f);
                    animatorSet3.addListener(new rz1(this, (byte) 1));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                wqd wqdVar3 = this.d9;
                if (wqdVar3 != null) {
                    ((zqd) wqdVar3).h(M);
                }
            }
        }
    }

    public final void S0(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.S0(boolean):void");
    }

    public final void S1(int i, long j) {
        this.I3 = j;
        cn.g3(new iz1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            j38 f = j38.f(this.U);
            int i2 = j38.n2;
            f.n(this, i2);
            j38 f2 = j38.f(this.U);
            int i3 = j38.q2;
            f2.n(this, i3);
            j38 f3 = j38.f(this.U);
            int i4 = j38.r2;
            f3.n(this, i4);
            j38 f4 = j38.f(this.U);
            int i5 = j38.o2;
            f4.n(this, i5);
            j38 f5 = j38.f(this.U);
            int i6 = j38.d6;
            f5.n(this, i6);
            j38 f6 = j38.f(this.U);
            int i7 = j38.g4;
            f6.n(this, i7);
            j38 f7 = j38.f(this.U);
            int i8 = j38.p2;
            f7.n(this, i8);
            j38 f8 = j38.f(this.U);
            int i9 = j38.m2;
            f8.n(this, i9);
            j38 f9 = j38.f(this.U);
            int i10 = j38.s;
            f9.n(this, i10);
            j38 f10 = j38.f(this.U);
            int i11 = j38.t2;
            f10.n(this, i11);
            j38 f11 = j38.f(this.U);
            int i12 = j38.v2;
            f11.n(this, i12);
            j38 f12 = j38.f(this.U);
            int i13 = j38.g2;
            f12.n(this, i13);
            j38 f13 = j38.f(this.U);
            int i14 = j38.B0;
            f13.n(this, i14);
            j38 f14 = j38.f(this.U);
            int i15 = j38.K;
            f14.n(this, i15);
            j38 f15 = j38.f(this.U);
            int i16 = j38.p1;
            f15.n(this, i16);
            j38 f16 = j38.f(this.U);
            int i17 = j38.u2;
            f16.n(this, i17);
            j38 f17 = j38.f(this.U);
            int i18 = j38.U2;
            f17.n(this, i18);
            j38 f18 = j38.f(this.U);
            int i19 = j38.b3;
            f18.n(this, i19);
            j38 f19 = j38.f(this.U);
            int i20 = j38.o5;
            f19.n(this, i20);
            j38 f20 = j38.f(this.U);
            int i21 = j38.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            j38.f(this.U).b(this, i2);
            j38.f(this.U).b(this, i3);
            j38.f(this.U).b(this, i4);
            j38.f(this.U).b(this, i5);
            j38.f(this.U).b(this, i6);
            j38.f(this.U).b(this, i7);
            j38.f(this.U).b(this, i8);
            j38.f(this.U).b(this, i9);
            j38.f(this.U).b(this, i10);
            j38.f(this.U).b(this, i11);
            j38.f(this.U).b(this, i12);
            j38.f(this.U).b(this, i13);
            j38.f(this.U).b(this, i14);
            j38.f(this.U).b(this, i15);
            j38.f(this.U).b(this, i16);
            j38.f(this.U).b(this, i17);
            j38.f(this.U).b(this, i18);
            j38.f(this.U).b(this, i19);
            j38.f(this.U).b(this, i20);
            j38.f(this.U).b(this, i21);
        }
        boolean z = true;
        this.D0 = true;
        if (km3.y(this.I3)) {
            this.D0 = hh2.q(pq7.v1(this.V.a).N0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        P();
        L();
        F2(false);
        if (this.I0 != null) {
            yx1 yx1Var = this.H3;
            if (yx1Var == null || !yx1Var.getFragmentBeginToShow()) {
                z = false;
            }
            O2(z);
        }
    }

    public final void S2() {
        boolean z;
        e02 e02Var = this.N0;
        if (e02Var == null) {
            return;
        }
        if (this.M1 && this.W1 && !this.x3 && !B1()) {
            z = true;
        } else {
            z = false;
        }
        my1 my1Var = this.e6;
        cn.r(my1Var);
        if (z) {
            cn.h3(my1Var, 250L);
        } else {
            e02Var.setIconDimmed(false);
        }
    }

    public final void T() {
        this.k9 = F(true);
        t0();
        float F = F(false);
        if (this.j9 != F) {
            this.j9 = F;
            l1(F);
        }
    }

    public final void T0() {
        G1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        h02 h02Var = this.j1;
        if (h02Var != null) {
            h02Var.a(true);
        }
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        h02 h02Var2 = this.j1;
        if (h02Var2 != null) {
            h02Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        tz1 tz1Var = this.i1;
        if (tz1Var != null) {
            tz1Var.setVisibility(8);
        }
        d1();
    }

    public final void T1(defpackage.fi7 r19, defpackage.ai7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.T1(fi7, ai7, boolean):void");
    }

    public final void T2(boolean z) {
        m93 m93Var;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        long j;
        long j2;
        l lVar;
        if (z != this.H7 || !this.G7) {
            float f6 = 1.0f;
            if (z && !this.G7) {
                if (c3(true)) {
                    this.G7 = true;
                    this.M7 = 1.0f;
                    m3(true);
                    ValueAnimator valueAnimator = this.R7;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ee2 I0 = I0();
                    if (I0 != null) {
                        I0.setInputBubbleExtraAlpha(0.0f);
                    }
                    e02 e02Var = this.N0;
                    if (e02Var != null) {
                        e02Var.invalidate();
                    }
                } else {
                    return;
                }
            }
            if (this.G7) {
                this.H7 = z;
                if (!z && (lVar = this.G2) != null) {
                    lVar.h();
                }
                if (z) {
                    m93Var = m93.g;
                    f = 1.0f;
                } else {
                    m93Var = m93.h;
                    f = 0.0f;
                }
                LinearLayout linearLayout = this.d;
                long j3 = 180;
                long j4 = 110;
                if (linearLayout != null) {
                    ViewPropertyAnimator animate = linearLayout.animate();
                    if (z) {
                        f5 = 0.0f;
                    } else {
                        f5 = 1.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f5);
                    if (z) {
                        j = 0;
                    } else {
                        j = 110;
                    }
                    ViewPropertyAnimator startDelay = alpha.setStartDelay(j);
                    c = 1;
                    f2 = f;
                    if (z) {
                        j2 = 80;
                    } else {
                        j2 = 180;
                    }
                    startDelay.setDuration(j2).setInterpolator(m93Var).start();
                } else {
                    c = 1;
                    f2 = f;
                }
                SlideTextView slideTextView = this.c2;
                if (slideTextView != null) {
                    ViewPropertyAnimator animate2 = slideTextView.animate();
                    if (z) {
                        f6 = 0.0f;
                    }
                    ViewPropertyAnimator alpha2 = animate2.alpha(f6);
                    if (z) {
                        j4 = 0;
                    }
                    ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j4);
                    if (z) {
                        j3 = 80;
                    }
                    startDelay2.setDuration(j3).setInterpolator(m93Var).start();
                }
                if (z) {
                    this.S7 = AnimationUtils.currentAnimationTimeMillis();
                    ValueAnimator valueAnimator2 = this.N7;
                    ValueAnimator valueAnimator3 = this.O7;
                    ValueAnimator valueAnimator4 = this.P7;
                    ValueAnimator valueAnimator5 = this.Q7;
                    ValueAnimator[] valueAnimatorArr = new ValueAnimator[4];
                    valueAnimatorArr[0] = valueAnimator2;
                    valueAnimatorArr[c] = valueAnimator3;
                    valueAnimatorArr[2] = valueAnimator4;
                    valueAnimatorArr[3] = valueAnimator5;
                    for (int i = 0; i < 4; i++) {
                        ValueAnimator valueAnimator6 = valueAnimatorArr[i];
                        if (valueAnimator6 != null) {
                            valueAnimator6.cancel();
                        }
                    }
                    this.Q7 = null;
                    this.P7 = null;
                    this.O7 = null;
                    float f7 = this.I7;
                    float f8 = this.J7;
                    float f9 = this.K7;
                    float f10 = this.L7;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new ry1(this, f7, f8, f9, f10, (byte) 0));
                    ofFloat.setDuration(360L);
                    ofFloat.setInterpolator(z9);
                    ofFloat.start();
                    this.N7 = ofFloat;
                    return;
                }
                float f11 = f2;
                this.N7 = i3(this.N7, this.I7, f11, 0.3f, 0.06f, new qy1(this, (byte) 2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = i3(this.O7, this.J7, f11, 0.4f, 0.06f, new qy1(this, (byte) 3));
                ValueAnimator valueAnimator7 = this.P7;
                float f12 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = i3(valueAnimator7, f12, f11, f3, f4, new qy1(this, (byte) 4));
                ValueAnimator i3 = i3(this.Q7, this.L7, f11, 0.46f, 0.2f, new qy1(this, (byte) 5));
                this.Q7 = i3;
                if (!z) {
                    i3.addListener(new rz1(this, (byte) 13));
                }
            }
        }
    }

    public final void U() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.g9.e;
        if (this.y2 != null) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            this.y2.setTranslationY(measuredHeight - (view.getMeasuredHeight() * f));
            View view2 = this.y2;
            if (f > 0.0f) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.h7 != z) {
            tz1 tz1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tz1Var.getLayoutParams();
            if (z) {
                i = this.y2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = cn.M(9.0f) + i;
            tz1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            int M = cn.M(44.0f);
            if (z) {
                i2 = this.y2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(M + i2);
            if (this.r4) {
                if (this.J2 == 0) {
                    g2(false, true, false, true);
                } else {
                    S();
                }
            }
        }
    }

    public void U0(boolean z) {
        if (this.y2 != null && this.X3) {
            iz1 iz1Var = this.c0;
            if (iz1Var != null) {
                cn.r(iz1Var);
            }
            this.X3 = false;
            this.Y3 = false;
            if (this.Z3) {
                this.g9.a(false, z);
            }
        }
    }

    public final void U1(boolean z, boolean z2) {
        int currentPage;
        m22 m22Var;
        w02 w02Var;
        tz1 tz1Var;
        vz1 vz1Var = this.U0;
        if (vz1Var != null) {
            if (this.o3 || ((tz1Var = this.i1) != null && tz1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            m22 m22Var2 = m22.f;
            m22 m22Var3 = m22.e;
            if (z && this.X2 == 0) {
                if (this.D0) {
                    m22Var = m22.d;
                } else {
                    return;
                }
            } else {
                q12 q12Var = this.Y0;
                if (q12Var == null) {
                    currentPage = pq7.e1().getInt("selected_page", 0);
                } else {
                    currentPage = q12Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.B3 || this.C3) && ((w02Var = this.I0) == null || TextUtils.isEmpty(w02Var.getText())))) {
                    if (currentPage == 1) {
                        m22Var = m22.c;
                    } else {
                        m22Var = m22Var2;
                    }
                } else {
                    m22Var = m22Var3;
                }
            }
            if (!this.D0 && m22Var == m22Var3) {
                m22Var3 = m22Var2;
            } else if (this.b || m22Var == m22Var3) {
                m22Var3 = m22Var;
            }
            vz1Var.j(m22Var3, z2);
            if (m22Var3 == m22Var2 && this.Y0 == null) {
                x57.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = pq7.v1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    u24.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void U2() {
        boolean z;
        boolean z2;
        io0 io0Var;
        ee2 I0 = I0();
        if (cn.B(M0(l8c.X5)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        if (s9 > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (I0 != null) {
            io0Var = I0.r;
        } else {
            io0Var = null;
        }
        io0[] io0VarArr = {io0Var, this.V7, null};
        for (int i = 0; i < 3; i++) {
            io0 io0Var2 = io0VarArr[i];
            if (io0Var2 != null) {
                ao0 ao0Var = io0Var2.w;
                if (z2 && ao0Var != null && !(ao0Var instanceof k22)) {
                    io0Var2.q(new k22(ao0Var, z));
                } else if (!z2 && (ao0Var instanceof k22)) {
                    io0Var2.q(((k22) ao0Var).a);
                }
                io0Var2.updateColors();
            }
        }
        if (I0 != null) {
            I0.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
    }

    public final void V() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            x57.e0(this.U).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean V0() {
        if (this.I3 > 0 && qc.c(this.U).f(this.I3)) {
            return true;
        }
        return false;
    }

    public final void V1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.I0.requestFocus();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final boolean V2() {
        if (this.J7 >= 0.999f && this.K7 >= 0.999f) {
            return true;
        }
        return false;
    }

    public final void W() {
        cn.x1(this.I0);
    }

    public final boolean W0() {
        yc ycVar = this.j7;
        if (ycVar != null && ycVar.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            this.J3 = true;
            w02Var.setText(charSequence);
            this.I0.g(true);
            w02 w02Var2 = this.I0;
            w02Var2.setSelection(w02Var2.getText().length());
            this.J3 = false;
            a22 a22Var = this.R3;
            if (a22Var != null) {
                a22Var.D0(this.I0.getText(), true, z);
            }
        }
    }

    public final float W2() {
        if (this.v8) {
            return m93.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f));
        }
        return Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        xz1 xz1Var = new xz1(this, getContext(), (byte) 2);
        this.p2 = xz1Var;
        ps9 ps9Var = new ps9(getContext());
        this.M2 = ps9Var;
        xz1Var.setImageDrawable(ps9Var);
        xz1 xz1Var2 = this.p2;
        int i = l8c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        h8c h8cVar = this.N4;
        n9c.s(xz1Var2, i, h8cVar, mode);
        this.M2.a(2131231506, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        xz1 xz1Var3 = this.p2;
        int i2 = l8c.c6;
        n9c.R(xz1Var3, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
        this.p2.setVisibility(8);
        cn.X3(this.p2, false, 0.1f, true, false);
        if (this.J8 && l8c.h1(h8cVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, mgf.o(44, 44));
        this.p2.setOnClickListener(new uy1(this, (byte) 18));
    }

    public final boolean X0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.X0():boolean");
    }

    public final void X1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final void X2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(l8c.Je);
        Paint paint = this.b8;
        paint.setColor(M0);
        int i = (int) (f2 * 255.0f);
        paint.setAlpha(i);
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        canvas.drawRoundRect(rectF, min, min, paint);
        Drawable drawable = this.e8;
        if (drawable == null) {
            drawable = getResources().getDrawable(2131232725).mutate();
            this.e8 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        float intrinsicWidth = this.e8.getIntrinsicWidth() * f;
        float f3 = intrinsicWidth / 2.0f;
        float intrinsicHeight = (this.e8.getIntrinsicHeight() * f) / 2.0f;
        this.e8.setBounds((int) (rectF.centerX() - f3), (int) (rectF.centerY() - intrinsicHeight), (int) (rectF.centerX() + f3), (int) (rectF.centerY() + intrinsicHeight));
        this.e8.setAlpha(i);
        this.e8.draw(canvas);
    }

    public final void Y() {
        if (this.p0 == null) {
            ds0 ds0Var = new ds0(getContext());
            this.p0 = ds0Var;
            ds0Var.setOnClickListener(new uy1(this, (byte) 9));
            this.q2.addView(this.p0, mgf.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cn.X3(this.p0, false, 1.0f, true, false);
            ds0 ds0Var2 = this.p0;
            if (!ds0Var2.f) {
                ds0Var2.f = true;
                ds0Var2.h = 1.0f;
                ds0Var2.requestLayout();
                ds0Var2.invalidate();
            }
        }
    }

    public final boolean Y0() {
        if (this.R2 != null) {
            return true;
        }
        return false;
    }

    public void Y1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        w02 w02Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        E2();
        float f8 = -f6;
        this.U0.setTranslationX(f8);
        if (this.I0 == null) {
            i2 = 0;
        } else {
            int M = cn.M(40.0f);
            qqa qqaVar = this.t0;
            if (qqaVar != null && qqaVar.getVisibility() == 0) {
                i = cn.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.L = f8 - (i2 * f5);
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.setTranslationX(f8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setTranslationX(f7);
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setTranslationX(f7);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setTranslationX(f8);
        }
        tz1 tz1Var = this.s2;
        tz1Var.setTranslationX(f7);
        this.C1 = f3;
        tz1Var.setAlpha((1.0f - this.B1) * f3);
        ImageView imageView = this.o2;
        if (imageView != null) {
            if (imageView.getScaleX() > 0.7f) {
                f4 = f3;
            } else {
                f4 = 0.0f;
            }
            imageView.setAlpha(f4);
        }
        boolean z2 = true;
        if (z && f3 != 1.0f) {
            z2 = false;
        }
        this.N = z2;
        this.H = f7;
        this.J = f3;
        z2();
        I2();
        float f9 = f6 * f5;
        if (this.M != f9) {
            this.M = f9;
            pn9 pn9Var = this.l1;
            if (pn9Var != null) {
                pn9Var.setTranslationX(f9);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = cn.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(w02Var.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(cn.Y1(f3, cn.M(60.0f), 0));
        }
    }

    public final void Y2(Canvas canvas, float f, float f2) {
        float f3;
        float min;
        if (this.t8 == null) {
            vj9 vj9Var = new vj9(2131623977, cn.M(28.0f), cn.M(28.0f), false, null);
            this.t8 = vj9Var;
            vj9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(l8c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            if (uptimeMillis < 130) {
                min = m93.g.getInterpolation(((float) uptimeMillis) / 130.0f) * 8.0f;
            } else if (uptimeMillis < 1000) {
                min = yz6.b((float) (uptimeMillis - 130), 22.0f, 870.0f, 8.0f);
            } else {
                min = Math.min(52.0f, ((((float) (uptimeMillis - 1000)) * 22.0f) / 250.0f) + 30.0f);
            }
            f3 = min / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = cn.M(28.0f) * f2;
        vj9 vj9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        vj9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 > 0.0f && f3 < 1.0f) {
            invalidate();
        }
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(l8c.s6));
        this.f0.setTypeface(cn.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), mgf.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        if (!this.a1 && !this.b1) {
            return false;
        }
        return true;
    }

    public final void Z2(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new qy1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(m93.h);
        this.i8.start();
    }

    @Override
    public final boolean a() {
        ut3 ut3Var = this.m1;
        if (ut3Var != null && ut3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        e02 e02Var = new e02(this, getContext(), this.N4);
        this.x2 = e02Var;
        e02Var.setContentDescription(xo6.M0(2131751197, null));
        if (z) {
            anf.a(this.x2);
        }
        this.r2.addView(this.x2, mgf.e(44, 44, 85));
    }

    public final boolean a1(View view) {
        if (view != this.z2 && view != this.Y0) {
            return false;
        }
        return true;
    }

    public final void a2(boolean z) {
        int i;
        int i2;
        if (this.o9 == z) {
            return;
        }
        this.o9 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.j2.setVisibility(i);
        if (z) {
            cn.F2(this.A2);
            i2 = 4;
        } else {
            i2 = 1;
        }
        a aVar = this.d1;
        aVar.setImportantForAccessibility(i2);
        aVar.invalidate();
        if (z) {
            this.f1.setVisibility(8);
        } else {
            F1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        G2(this.t7);
        R(false);
    }

    public final void a3() {
        vz1 vz1Var = this.U0;
        if (vz1Var != null && vz1Var.getAlpha() != 1.0f) {
            vz1Var.setAlpha(1.0f);
        }
        m3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            U2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        f3();
        this.v8 = false;
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        ee2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.animate().cancel();
            this.d.setAlpha(1.0f);
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.animate().cancel();
            this.c2.setAlpha(1.0f);
        }
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.invalidate();
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
        post(new my1(this, (byte) 9));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.Pf));
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Nf));
        hashSet.add(Integer.valueOf(l8c.Mf));
        hashSet.add(Integer.valueOf(l8c.Je));
    }

    @Override
    public final boolean b() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.S4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        boolean z;
        q12 q12Var = this.Y0;
        if (q12Var != null && q12Var.g1 != hwc.w0) {
            this.f2.removeView(q12Var);
            q12Var = null;
            this.Y0 = null;
        }
        if (q12Var != null) {
            return;
        }
        boolean z2 = this.A3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.V2;
        boolean z3 = this.l6;
        boolean z4 = this.X0;
        if (this.d9 != null) {
            z = true;
        } else {
            z = false;
        }
        q12 q12Var2 = new q12(this, this.H3, z2, context, chatFull, this.e2, z3, this.N4, z4, z);
        this.Y0 = q12Var2;
        q12Var2.z0 = true;
        if (!this.l6) {
            q12Var2.updateColors();
        }
        this.Y0.H(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            q12 q12Var3 = this.Y0;
            q12Var3.A0 = false;
            q12Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new u12(this));
        this.Y0.setDragListener(new xyc(this));
        q12 q12Var4 = this.Y0;
        if (q12Var4 != null) {
            q12Var4.J(-this.I3, !this.D0, !this.b);
        }
        z();
        L();
    }

    public final boolean b1() {
        if (this.x3 && ChatActivityEnterView.this.m5) {
            return true;
        }
        return false;
    }

    public final void b2(boolean z) {
        ValueAnimator valueAnimator = this.S1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S1 = null;
        }
        if (z) {
            float f = this.R1;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.S1 = ofFloat;
                ofFloat.addUpdateListener(new qy1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(m93.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        ee2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        tz1 tz1Var = this.i1;
        if (tz1Var != null) {
            tz1Var.invalidate();
        }
    }

    public final void b3() {
        if (o3() && this.G2 != null) {
            ValueAnimator valueAnimator = this.f8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            l lVar = this.G2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
            this.f8 = ofFloat;
            ofFloat.addUpdateListener(new jm(lVar, (byte) 1));
            this.f8.setDuration(120L);
            this.f8.setInterpolator(m93.h);
            this.f8.start();
        }
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.t6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.t6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void c0() {
        if (this.W0 != null) {
            return;
        }
        xz1 xz1Var = new xz1(this, getContext(), (byte) 3);
        this.W0 = xz1Var;
        xz1Var.setScaleType(ImageView.ScaleType.CENTER);
        xz1 xz1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(l8c.Fl), false);
        this.x4 = animatedArrowDrawable;
        xz1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        xz1 xz1Var3 = this.W0;
        int i = l8c.c6;
        n9c.R(xz1Var3, l8c.d0(M0(i), 1, -1), null, n9c.M(i), this.N4);
        this.s2.addView(this.W0, mgf.e(44, 44, 85));
        this.W0.setOnClickListener(new uy1(this, (byte) 7));
        this.W0.setContentDescription(xo6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean c1() {
        if (!this.x3) {
            AnimatorSet animatorSet = this.l3;
            if (animatorSet == null || !animatorSet.isRunning() || this.c3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c2(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        F2(z);
    }

    public final boolean c3(boolean z) {
        a aVar;
        ee2 I0 = I0();
        if (I0 == null || I0.r == null || (aVar = this.d1) == null || !(aVar.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.c8;
        getLocationInWindow(iArr);
        RectF rectF = this.W7;
        int[] iArr2 = this.d8;
        if (z) {
            I0.getLocationInWindow(iArr2);
            rectF.set(I0.r.V.m);
            rectF.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
        ((View) aVar.getParent()).getLocationInWindow(iArr2);
        float width = (aVar.getWidth() / 2.0f) + aVar.getLeft() + (iArr2[0] - iArr[0]);
        int i = iArr2[1];
        int i2 = iArr[1];
        aVar.getTop();
        aVar.getHeight();
        float centerY = rectF.centerY();
        float M = rectF.left + cn.M(24.0f);
        yj9 yj9Var = this.k1;
        if (yj9Var != null && yj9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = cn.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, cn.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - cn.M(19.0f), centerY - cn.M(19.0f), width + cn.M(19.0f), centerY + cn.M(19.0f));
        return true;
    }

    @Override
    public final boolean d() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.b8()) {
            return true;
        }
        return false;
    }

    public final void d0() {
        TLRPC.EncryptedChat encryptedChat;
        int i;
        float f;
        int i2;
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        h8c h8cVar = this.N4;
        w02 w02Var = new w02(this, context, h8cVar);
        this.I0 = w02Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            w02Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new jz1(this));
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.getParentLayout() != null && ((ActionBarLayout) yx1Var.getParentLayout()).b) {
            this.I0.setWindowView(yx1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        }
        if (yx1Var != null) {
            encryptedChat = yx1Var.h;
        } else {
            encryptedChat = null;
        }
        this.I0.setAllowTextEntitiesIntersection(u2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i);
        w02 w02Var2 = this.I0;
        int inputType = w02Var2.getInputType() | 147456;
        this.a = inputType;
        w02Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        boolean z = true;
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cn.M(9.0f), 0, cn.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        n9c.X(this.I0, l8c.Fe, h8cVar);
        n9c.G(this.I0, l8c.Sc, h8cVar);
        n9c.C(this.I0, l8c.fg, h8cVar);
        w02 w02Var3 = this.I0;
        int i4 = l8c.Ge;
        n9c.A(w02Var3, i4, h8cVar);
        n9c.D(this.I0, i4, h8cVar);
        n9c.v(this.I0, l8c.He, h8cVar);
        n9c.y(this.I0, l8c.gg, h8cVar);
        w02 w02Var4 = this.I0;
        boolean z2 = this.O4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        tz1 tz1Var = this.q2;
        tz1Var.addView(w02Var4, 1, d);
        l1a l1aVar = new l1a(this.U, h8cVar, getContext());
        this.u2 = l1aVar;
        l1aVar.setAllowActions(false);
        this.u2.setMaxHeight(cn.M(150.0f));
        this.u2.setMinHeight(cn.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cn.M(8.0f), cn.M(9.0f), cn.M(8.0f), cn.M(10.0f));
        this.u2.setOnClickListener(new uy1(this, (byte) 11));
        l1a l1aVar2 = this.u2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        tz1Var.addView(l1aVar2, 2, mgf.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new x02(this));
        this.I0.setOnEditorActionListener(new y02(this, (byte) 0));
        this.I0.addTextChangedListener(new z02(this));
        this.I0.addTextChangedListener(new a12(this));
        this.I0.addTextChangedListener(new bk());
        this.I0.setEnabled(this.u6);
        ArrayList arrayList = this.t6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                this.I0.addTextChangedListener((TextWatcher) obj);
            }
            this.t6.clear();
        }
        F2(false);
        if (yx1Var == null || !yx1Var.getFragmentBeginToShow()) {
            z = false;
        }
        O2(z);
        if (yx1Var != null) {
            yx1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final void d2(boolean z, boolean z2) {
        m22 m22Var;
        int i;
        String M0;
        String str;
        c02 c02Var = this.f1;
        if (c02Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences f1 = pq7.f1();
            if (km3.y(this.I3)) {
                TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
                if (hh2.T(N0) && !N0.megagroup) {
                    z3 = true;
                }
            }
            SharedPreferences.Editor edit = f1.edit();
            if (z3) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            edit.putBoolean(str, z).apply();
        }
        if (this.g1) {
            m22Var = m22.b;
        } else {
            m22Var = m22.a;
        }
        c02Var.j(m22Var, z2);
        int i2 = 2131754729;
        if (this.g1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        c02Var.setContentDescription(xo6.M0(i, null));
        if (l0()) {
            M0 = xo6.M0(2131754870, null);
        } else {
            if (this.g1) {
                i2 = 2131754731;
            }
            M0 = xo6.M0(i2, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.e(l0());
        }
        c02Var.sendAccessibilityEvent(8);
    }

    public final boolean d3() {
        a22 a22Var;
        if (o3() && (a22Var = this.R3) != null && !a22Var.F0() && this.I3 == hwc.h(this.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r17, int r18, java.lang.Object... r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = false;
        tz1 tz1Var = this.r2;
        if (view == tz1Var && this.v8 && this.G7) {
            float max = Math.max(W2(), n3());
            vz1 vz1Var = this.U0;
            if (vz1Var != null) {
                vz1Var.setAlpha(W2());
            }
            if (max < 1.0f) {
                invalidate();
            }
            if (max <= 0.001f) {
                return false;
            }
            int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
            canvas.translate(0.0f, (1.0f - max) * cn.M(6.0f));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(saveLayerAlpha);
            return drawChild;
        }
        z = (view == this.y2 || view == tz1Var) ? true : true;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            canvas.save();
            if (view == tz1Var) {
                canvas.clipRect(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            }
            if (view == this.y2) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
            }
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild2;
    }

    @Override
    public final void e(TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        nx1 nx1Var = this.N3;
        yx1 yx1Var = this.H3;
        if (nx1Var != null && yx1Var != null && nx1Var.f) {
            yx1Var.Fc();
        } else if (d() && i == 0) {
            el.I(this.G3, yx1Var.a(), new ny1(this, document, str, obj, bi7Var, z), this.N4);
        } else {
            el.X(this.U, this.I3, 1, new oy1(this, document, str, bi7Var, z2, i, i2, obj, z));
        }
    }

    public final void e0() {
        int i;
        if (this.i1 != null) {
            return;
        }
        tz1 tz1Var = new tz1(this, getContext(), (byte) 3);
        this.i1 = tz1Var;
        if (this.T3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        tz1Var.setVisibility(i);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, mgf.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.k1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(2131623975, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(xo6.M0(2131751521, "Delete"));
        yj9 yj9Var = this.k1;
        int i2 = l8c.c6;
        l4a d0 = l8c.d0(M0(i2), 1, -1);
        j9c M = n9c.M(i2);
        h8c h8cVar = this.N4;
        n9c.R(yj9Var, d0, null, M, h8cVar);
        this.i1.addView(this.k1, mgf.c(44.0f, 44));
        this.k1.setOnClickListener(new uy1(this, (byte) 17));
        h02 h02Var = new h02(this, getContext());
        this.j1 = h02Var;
        h02Var.setVisibility(4);
        h02 h02Var2 = this.j1;
        h02Var2.W = !this.l6;
        h02Var2.setRoundFrames(true);
        this.j1.setDelegate(new i02(this, (byte) 0));
        this.i1.addView(this.j1, mgf.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(cn.M(14.0f));
        view.b = context.getDrawable(2131232823);
        view.a = l8c.Z(cn.M(5.0f), l8c.v0(null, l8c.bg, false));
        view.b();
        view.setTime(0);
        this.j1.setTimeHintView(view);
        this.e2.addView((View) view, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        pn9 pn9Var = new pn9(getContext(), h8cVar);
        this.l1 = pn9Var;
        this.i1.addView(pn9Var, mgf.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        G2(this.t7);
    }

    public final boolean e1(View view) {
        if (view != null && view.getVisibility() == 0) {
            if (view != this.j2) {
                if (view.getAlpha() > 0.01f && view.getScaleX() > 0.01f) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void e2(fi7 fi7Var, nx1 nx1Var, fi7 fi7Var2) {
        boolean z;
        fi7 fi7Var3;
        yx1 yx1Var = this.H3;
        if (yx1Var != null && yx1Var.Z7() && this.M3 != fi7Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (fi7Var != null) {
            if (this.O3 == null && (fi7Var3 = this.e3) != this.L3) {
                this.O3 = fi7Var3;
            }
            this.L3 = fi7Var;
            this.N3 = nx1Var;
            this.M3 = fi7Var2;
            if (yx1Var == null || !yx1Var.B4 || yx1Var.q4 != fi7Var) {
                Q1(fi7Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            Q1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        N(true);
        a22 a22Var = this.R3;
        if (a22Var != null) {
            storyItem = a22Var.y0();
        }
        MediaController x = MediaController.x();
        fi7 threadMessage = getThreadMessage();
        x.q1 = fi7Var;
        x.r1 = threadMessage;
        x.s1 = storyItem;
        F2(z);
    }

    public final boolean e3() {
        if (d3()) {
            return this.w7;
        }
        return this.S;
    }

    public final ValueAnimator f0() {
        int[] iArr;
        int[] iArr2;
        float f;
        float f2;
        float f3;
        boolean z;
        float f4;
        float f5;
        float f6;
        int i;
        int i2;
        float f7;
        int i3;
        int i4;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float v3;
        short s;
        int i5;
        int i6;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float A;
        int i7;
        this.b6 = false;
        if (this.d2 != null && this.F2 != null && !this.G1 && ol6.e(360928) && this.F2.isShown()) {
            RecordCircle recordCircle = this.F2;
            if (!recordCircle.R && recordCircle.getWidth() > 0) {
                if (this.d2.getVisibility() != 0) {
                    this.d2.setVisibility(0);
                }
                this.d2.animate().cancel();
                this.d2.setScaleX(1.0f);
                this.d2.setScaleY(1.0f);
                this.d2.getLocationInWindow(new int[2]);
                this.F2.getLocationInWindow(new int[2]);
                float width = (this.d2.getWidth() / 2.0f) + (iArr[0] - iArr2[0]);
                float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - cn.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.F2;
                float f19 = recordCircle2.N;
                float f20 = recordCircle2.O;
                float max = (Math.max(recordCircle2.P, cn.M(10.0f)) * 1.5f) + cn.M(6.0f);
                int ceil = (int) Math.ceil(max * 2.0f);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
                    float f21 = f19 - max;
                    float f22 = f20 - max;
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.translate(-f21, -f22);
                    this.F2.draw(canvas);
                    int[] iArr3 = new int[ceil * ceil];
                    createBitmap.getPixels(iArr3, 0, ceil, 0, 0, ceil, ceil);
                    int i8 = ceil;
                    int max2 = Math.max(1, Math.round(cn.p * 0.75f));
                    int i9 = 0;
                    for (int i10 = 0; i10 < i8; i10 += max2) {
                        for (int i11 = 0; i11 < i8; i11 += max2) {
                            if ((iArr3[(i10 * i8) + i11] >>> 24) > 24) {
                                i9++;
                            }
                        }
                    }
                    if (i9 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    int M0 = M0(l8c.Of) | (-16777216);
                    float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
                    int[] iArr4 = new int[8];
                    int i12 = 0;
                    for (int i13 = 8; i12 < i13; i13 = 8) {
                        float f23 = fArr[i12];
                        if (f23 < 0.0f) {
                            f23 = -f23;
                            i7 = -16777216;
                        } else {
                            i7 = -1;
                        }
                        iArr4[i12] = or2.f(f23, M0, i7);
                        i12++;
                    }
                    int[] iArr5 = new int[i9];
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < i8) {
                        int i16 = 0;
                        while (i16 < i8) {
                            int i17 = iArr3[(i14 * i8) + i16];
                            int[] iArr6 = iArr5;
                            int i18 = i14;
                            if ((i17 >>> 24) > 24) {
                                iArr6[i15] = w3(i17);
                                i15++;
                            }
                            i16 += max2;
                            iArr5 = iArr6;
                            i14 = i18;
                        }
                        i14 += max2;
                    }
                    int[] iArr7 = iArr5;
                    Arrays.sort(iArr7);
                    int[] iArr8 = new int[8];
                    int i19 = 0;
                    for (int i20 = 8; i19 < i20; i20 = i20) {
                        int i21 = i19 + 1;
                        iArr8[i19] = iArr7[Math.min(i9 - 1, (i21 * i9) / 8)];
                        i19 = i21;
                    }
                    bfb bfbVar = this.O5;
                    if (bfbVar == null) {
                        bfbVar = new bfb(2400);
                        this.O5 = bfbVar;
                    }
                    bfbVar.a();
                    this.O5.e(false);
                    bfb bfbVar2 = this.O5;
                    bfbVar2.u = iArr4;
                    bfbVar2.t = true;
                    if (l8c.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    bfbVar2.v = f;
                    this.O5.U = 0L;
                    float f24 = -cn.M(2400.0f);
                    int i22 = i9;
                    if (SystemClock.uptimeMillis() - this.L5 < 80) {
                        f2 = this.N5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-cn.M(150.0f))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        f4 = max3;
                    } else {
                        f4 = 0.0f;
                    }
                    this.P5 = f4;
                    this.Q5 = AnimationUtils.currentAnimationTimeMillis();
                    if (z) {
                        f5 = 0.12f;
                    } else {
                        f5 = 0.2f;
                    }
                    bfb bfbVar3 = this.O5;
                    bfbVar3.T = 0.0f;
                    bfbVar3.S = 0.0f;
                    float f25 = i22;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = cn.p;
                    this.U5 = f21;
                    boolean z2 = z;
                    this.V5 = i8 + f21;
                    float[] fArr2 = new float[2400];
                    float f27 = width;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    while (true) {
                        f6 = f19;
                        if (i23 >= i8) {
                            break;
                        }
                        int i26 = 2400;
                        float f28 = 0.3f;
                        if (i24 >= 2400) {
                            break;
                        }
                        float f29 = f20;
                        int i27 = 0;
                        while (i27 < i8 && i24 < i26) {
                            int i28 = iArr3[(i23 * i8) + i27];
                            int i29 = i24;
                            int i30 = i28 >>> 24;
                            if (i30 <= 24) {
                                i6 = i23;
                                f17 = f22;
                            } else {
                                int i31 = i25 + 1;
                                int i32 = i31 * 7;
                                if (v3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f28) * min) {
                                    i6 = i23;
                                    f17 = f22;
                                    i25 = i31;
                                } else {
                                    float v32 = v3(i32 + 11);
                                    float v33 = v3(i32 + 12);
                                    float v34 = v3(i32 + 14);
                                    float f30 = i27 + f21;
                                    float f31 = v32 - 0.5f;
                                    i5 = i27;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i6 = i23;
                                    float f34 = v33 - 0.5f;
                                    float f35 = (f34 * f32) + i23 + f22;
                                    float f36 = this.U5;
                                    f14 = f5;
                                    f15 = min;
                                    float i33 = Utilities.i((f33 - f36) / (this.V5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * v34) + (i33 * f14) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.P5) + f33;
                                    f16 = f27;
                                    float y = y50.y(f34, 3.0f, f26, f16);
                                    float y2 = y50.y(f31, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        A = z3(min2, f35, y, y2, max3, v3(i32 + 15));
                                        f17 = f22;
                                        f18 = f21;
                                        this.O5.k(min2, f35, ds1.g(v32, 0.2f, 0.38f, min2 - y, y), Math.min(f35, measuredHeight) - (((v34 * 10.0f) + 6.0f) * f26), y, y2, A, f37, u3(iArr8, w3(i28)));
                                        bfb bfbVar4 = this.O5;
                                        float abs = (Math.abs(y - min2) * 1.35f) / A;
                                        bfbVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f17 = f22;
                                        f18 = f21;
                                        A = xyb.A(i33, 0.16f, 0.92f, (v3(i32 + 15) * 0.16f) + 0.5f);
                                        this.O5.k(min2, f35, ds1.g(v32, 0.25f, f28, f16 - min2, min2), Math.min(f35, measuredHeight) - (((v34 * 22.0f) + 8.0f) * f26), y, y2, A, f37, u3(iArr8, w3(i28)));
                                    }
                                    i24 = i29 + 1;
                                    fArr2[i29] = (A * 0.95f) + f37;
                                    i25 = i31;
                                    i27 = i5 + max2;
                                    f27 = f16;
                                    i23 = i6;
                                    f5 = f14;
                                    min = f15;
                                    f22 = f17;
                                    f21 = f18;
                                    i26 = 2400;
                                    f28 = 0.3f;
                                }
                            }
                            i5 = i27;
                            f14 = f5;
                            f15 = min;
                            f18 = f21;
                            f16 = f27;
                            i24 = i29;
                            i27 = i5 + max2;
                            f27 = f16;
                            i23 = i6;
                            f5 = f14;
                            min = f15;
                            f22 = f17;
                            f21 = f18;
                            i26 = 2400;
                            f28 = 0.3f;
                        }
                        i23 += max2;
                        f27 = f27;
                        f19 = f6;
                        f20 = f29;
                        i24 = i24;
                        f5 = f5;
                        min = min;
                        f22 = f22;
                        f21 = f21;
                    }
                    float f38 = f22;
                    float f39 = f20;
                    float f40 = f21;
                    float f41 = f27;
                    float min3 = Math.min(1.0f, 650.0f / f25);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < i8) {
                        if (i24 >= 2400) {
                            break;
                        }
                        int i36 = 0;
                        for (int i37 = 2400; i36 < i8 && i24 < i37; i37 = 2400) {
                            int i38 = iArr3[(i34 * i8) + i36];
                            int i39 = i38 >>> 24;
                            float f42 = min3;
                            if (i39 > 24) {
                                i35++;
                                int i40 = i35 * 13;
                                if (v3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f42) {
                                    float v35 = v3(i40 + 6);
                                    float v36 = v3(i40 + 7);
                                    float v37 = v3(i40 + 8);
                                    i = i8;
                                    float f43 = v35 - 0.5f;
                                    int i41 = i24;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f40 + i36;
                                    i3 = max2;
                                    i2 = i34;
                                    float f46 = v36 - 0.5f;
                                    float f47 = (f44 * f46) + f38 + i34;
                                    float f48 = f45 - f6;
                                    float f49 = f47 - f39;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < cn.M(1.0f)) {
                                        double d = v37 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f9 = (float) Math.sin(d);
                                        f10 = cos;
                                    } else {
                                        f9 = f49 / sqrt;
                                        f10 = f48 / sqrt;
                                    }
                                    float v38 = ((v3(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z2) {
                                        f11 = 0.6f;
                                    } else {
                                        f11 = 1.0f;
                                    }
                                    float f50 = v38 * f11;
                                    float f51 = v37 * 0.05f;
                                    float f52 = f10;
                                    float min4 = (Math.min(f51, 0.09f) * this.P5) + f45;
                                    float y3 = y50.y(f46, 3.0f, f26, f41);
                                    float y4 = y50.y(f43, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        f12 = f51;
                                        f8 = max3;
                                        v3 = z3(min4, f47, y3, y4, max3, v3(i40 + 10)) * 1.08f;
                                        f7 = f26;
                                        f13 = f9;
                                        this.O5.k(min4, f47, ds1.g(v35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f47, measuredHeight) - (((v36 * 10.0f) + 6.0f) * f7), y3, y4, v3, f12, u3(iArr8, w3(i38)));
                                        bfb bfbVar5 = this.O5;
                                        float abs2 = (Math.abs(y3 - min4) * 1.35f) / v3;
                                        bfbVar5.f(Math.max(-abs2, Math.min(abs2, f8)));
                                    } else {
                                        f12 = f51;
                                        f7 = f26;
                                        f13 = f9;
                                        f8 = max3;
                                        v3 = (v3(i40 + 10) * 0.2f) + 0.56f;
                                        this.O5.k(min4, f47, ds1.g(v35, 0.25f, 0.3f, f41 - min4, min4), Math.min(f47, measuredHeight) - (((v36 * 22.0f) + 8.0f) * f7), y3, y4, v3, f12, u3(iArr8, w3(i38)));
                                    }
                                    bfb bfbVar6 = this.O5;
                                    int i42 = bfbVar6.D;
                                    int i43 = ((i42 + s) - 1) % bfbVar6.c;
                                    bfbVar6.x[i43] = f52 * f50;
                                    bfbVar6.y[i43] = f13 * f50;
                                    i4 = i41 + 1;
                                    fArr2[i41] = (v3 * 0.95f) + f12;
                                    i36 += i3;
                                    i24 = i4;
                                    max3 = f8;
                                    f26 = f7;
                                    min3 = f42;
                                    i8 = i;
                                    max2 = i3;
                                    i34 = i2;
                                }
                            }
                            i = i8;
                            i2 = i34;
                            f7 = f26;
                            i3 = max2;
                            i4 = i24;
                            f8 = max3;
                            i36 += i3;
                            i24 = i4;
                            max3 = f8;
                            f26 = f7;
                            min3 = f42;
                            i8 = i;
                            max2 = i3;
                            i34 = i2;
                        }
                        int i44 = max2;
                        i34 += i44;
                        max3 = max3;
                        f26 = f26;
                        min3 = min3;
                        i8 = i8;
                        i24 = i24;
                        max2 = i44;
                    }
                    if (i24 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    Arrays.sort(fArr2, 0, i24);
                    int i45 = i24 - 1;
                    float f53 = i24;
                    this.X5 = fArr2[Math.min(i45, (int) (0.72f * f53))] * 1000.0f;
                    float f54 = fArr2[Math.min(i45, (int) (f53 * 0.95f))] * 1000.0f;
                    this.Y5 = f54;
                    float f55 = this.X5;
                    this.Z5 = (Math.max(60.0f, f54 - f55) * 0.7f) + f55;
                    this.R5 = createBitmap;
                    this.S5 = f40;
                    this.T5 = f38;
                    this.W5 = 0.0f;
                    if (z2) {
                        this.O5.U = this.Q5;
                    }
                    this.a6 = true;
                    RecordCircle recordCircle3 = this.F2;
                    recordCircle3.S = true;
                    recordCircle3.invalidate();
                    this.d2.f();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    E2();
                    float f56 = this.Y5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new vy1(this, this.d2, cn.M(3.0f) + cn.M(12.0f), this.F2));
                    ofFloat.addListener(new qz1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean f1() {
        if (!d() && !this.i9.f) {
            return false;
        }
        return true;
    }

    public final void f2(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.J2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            ValueAnimator valueAnimator = this.z0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.z0.cancel();
            }
            float f = 0.0f;
            if (!z) {
                if (z2) {
                    f = 1.0f;
                }
                this.A0 = f;
                q12 q12Var = this.Y0;
                if (q12Var != null) {
                    q12Var.Y();
                }
            } else {
                float f2 = this.A0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.z0 = ofFloat;
                ofFloat.addUpdateListener(new qy1(this, (byte) 11));
                this.z0.addListener(new qz1(this, z2, (byte) 0));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(m93.f);
                this.z0.start();
            }
        }
        this.J2 = i;
    }

    public final void f3() {
        ArrayList arrayList = this.o8;
        if (arrayList != null && this.p8) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Bitmap) obj).recycle();
            }
        }
        this.o8 = null;
        this.p8 = false;
    }

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        i6b i6bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            i6bVar.addView(this.G2, mgf.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        i6bVar.addView(this.F2, mgf.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        i6bVar.addView(nVar, i6bVar.indexOfChild(this.F2), mgf.e(186, 186, 51));
    }

    public final boolean g1() {
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void g2(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        kb kbVar = this.b0;
        if ((kbVar == null || !kbVar.f) && !this.d4 && this.Y0 != null) {
            if (z3 || this.r4 != z) {
                this.r4 = z;
                a22 a22Var = this.R3;
                if (a22Var != null) {
                    a22Var.K0();
                }
                Point point = cn.q;
                if (point.x > point.y) {
                    i = this.q3;
                } else {
                    i = this.p3;
                }
                AnimatorSet animatorSet = this.t4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.t4 = null;
                }
                boolean z5 = this.r4;
                rp rpVar = this.C4;
                s02 s02Var = this.l4;
                i6b i6bVar = this.e2;
                if (z5) {
                    if (z4) {
                        j38.e().k(j38.l1, 1);
                    }
                    int height = i6bVar.getHeight();
                    this.g2 = height;
                    int M = ((((height - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.v4 = M;
                    if (this.J2 == 2) {
                        this.v4 = Math.min(M, cn.M(175.0f) + i);
                    }
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    i6bVar.requestLayout();
                    if (this.l6) {
                        i6bVar.setForeground(new ce1(this));
                    }
                    w02 w02Var = this.I0;
                    if (w02Var != null) {
                        int selectionStart = w02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        w02 w02Var2 = this.I0;
                        w02Var2.setText(w02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wqd wqdVar = this.d9;
                        int i2 = this.v4 - i;
                        if (wqdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, s02Var, -i2), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(m93.f);
                        if (this.d9 == null) {
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final ChatActivityEnterView b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r3;
                                    int i3 = i;
                                    ChatActivityEnterView chatActivityEnterView = this.b;
                                    switch (b) {
                                        case 0:
                                            float f = ChatActivityEnterView.s9;
                                            chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                        default:
                                            float f2 = ChatActivityEnterView.s9;
                                            chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new rz1(this, (byte) 2));
                        this.t4 = animatorSet2;
                        this.Y0.setLayerType(2, null);
                        rpVar.d();
                        this.u4 = 0.0f;
                        i6bVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.u4 = 1.0f;
                        if (this.d9 == null) {
                            setTranslationY(-(this.v4 - i));
                            this.Y0.setTranslationY(-(this.v4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.x4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    wqd wqdVar2 = this.d9;
                    if (wqdVar2 != null) {
                        ((zqd) wqdVar2).h(this.v4);
                    }
                } else {
                    if (z4) {
                        j38.e().k(j38.m1, 1);
                    }
                    if (z2) {
                        this.s4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.d9 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, s02Var, 0), ObjectAnimator.ofInt(this.Y0, s02Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(m93.f);
                        if (this.d9 == null) {
                            ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final ChatActivityEnterView b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r3;
                                    int i3 = i;
                                    ChatActivityEnterView chatActivityEnterView = this.b;
                                    switch (b) {
                                        case 0:
                                            float f = ChatActivityEnterView.s9;
                                            chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                        default:
                                            float f2 = ChatActivityEnterView.s9;
                                            chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new fp(this, i, (byte) 3));
                        this.u4 = 1.0f;
                        i6bVar.invalidate();
                        this.t4 = animatorSet3;
                        this.Y0.setLayerType(2, null);
                        rpVar.d();
                        animatorSet3.start();
                    } else {
                        this.u4 = 0.0f;
                        if (this.d9 == null) {
                            setTranslationY(0.0f);
                            this.Y0.setTranslationY(0.0f);
                            this.Y0.getLayoutParams().height = i;
                        }
                        i6bVar.requestLayout();
                        i6bVar.setForeground(null);
                        i6bVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    wqd wqdVar3 = this.d9;
                    if (wqdVar3 != null) {
                        ((zqd) wqdVar3).h(i);
                    }
                }
                xz1 xz1Var = this.W0;
                if (xz1Var != null) {
                    if (this.r4) {
                        xz1Var.setContentDescription(xo6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        xz1Var.setContentDescription(xo6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    public final void g3(boolean z) {
        if (!this.G7) {
            return;
        }
        ValueAnimator[] valueAnimatorArr = {this.N7, this.O7, this.P7, this.Q7};
        for (int i = 0; i < 4; i++) {
            ValueAnimator valueAnimator = valueAnimatorArr[i];
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        if (!z) {
            a3();
            return;
        }
        ee2 I0 = I0();
        if (I0 != null && !this.v8) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        long j = 0;
        if (this.v8) {
            j = Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8));
        }
        l3(j);
    }

    public kb getAdjustPanLayoutHelper() {
        return this.b0;
    }

    public int getAnimatedTop() {
        return this.L2;
    }

    public ImageView getAttachButton() {
        return this.j2;
    }

    public View getAudioVideoButtonContainer() {
        return this.d1;
    }

    public int getBackgroundTop() {
        int top = getTop();
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return top + this.y2.getLayoutParams().height;
        }
        return top;
    }

    public dy1 getBotWebViewButton() {
        if (this.o0 == null) {
            dy1 dy1Var = new dy1(getContext());
            this.o0 = dy1Var;
            dy1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, mgf.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return 0;
        }
        return w02Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.R2 != null) {
            if (!TextUtils.isEmpty(this.N2)) {
                return this.N2;
            }
            return null;
        } else if (this.I0 != null && O0()) {
            return this.I0.getText();
        } else {
            return null;
        }
    }

    @Override
    public float getEditFieldBottomOffset() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) w02Var.getLayoutParams()).bottomMargin - cn.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return null;
        }
        return w02Var.getText();
    }

    public fi7 getEditingMessageObject() {
        return this.R2;
    }

    public long getEffectId() {
        return this.G8;
    }

    public View getEmojiButton() {
        return this.U0;
    }

    public int getEmojiPadding() {
        return this.s3;
    }

    public p94 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override
    public CharSequence getFieldText() {
        if (this.I0 != null && O0()) {
            return this.I0.getText();
        }
        return null;
    }

    public int getHeightWithTopView() {
        int measuredHeight = getMeasuredHeight();
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return (int) (measuredHeight - ((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height));
        }
        return measuredHeight;
    }

    public long getLineAnimationDelay() {
        return 0L;
    }

    public float getLockAnimatedTranslation() {
        return this.c5;
    }

    public int getMessagesCount() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.getMessagesCount():int");
    }

    public RecordCircle getRecordCircle() {
        return this.F2;
    }

    public long getRecordTimerStartTime() {
        j22 j22Var = this.c1;
        if (j22Var != null && j22Var.a) {
            return j22Var.d;
        }
        return 0L;
    }

    public fi7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return cn.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w02Var.getLayoutParams();
        int paddingTop = this.I0.getPaddingTop();
        return Math.max(cn.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return 0;
        }
        try {
            return w02Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            tk4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        if (getSendButtonInternal().getVisibility() == 0) {
            return getSendButtonInternal();
        }
        return this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public uk7 getSendMessageSuggestionParams() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.C5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.q7();
        }
        return 0L;
    }

    public qqa getSenderSelectView() {
        return this.t0;
    }

    public i6b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((p5b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.getMessagesController().P1(yx1Var.a());
        }
        return pq7.v1(this.U).P1(this.I3);
    }

    public Drawable getStickersArrowDrawable() {
        return this.x4;
    }

    public int getStickersExpandedHeight() {
        return this.v4;
    }

    public ImageView getSuggestButton() {
        return this.o2;
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {new SpannableStringBuilder(getEditText())};
        tL_textWithEntities.entities = x57.e0(hwc.w0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.g9.e;
    }

    public float getTopViewHeight() {
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return this.y2.getLayoutParams().height;
        }
        return 0.0f;
    }

    public float getTopViewTranslation() {
        View view = this.y2;
        if (view != null && view.getVisibility() != 8) {
            return this.y2.getTranslationY();
        }
        return 0.0f;
    }

    public vqc getTrendingStickersAlert() {
        return this.S3;
    }

    public int getVisibleEmojiPadding() {
        if (this.a1) {
            return this.s3;
        }
        return 0;
    }

    public float getVisualHeight() {
        float f = this.L2;
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            f += (1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height;
        }
        return getMeasuredHeight() - f;
    }

    public float getVmButtonSlide() {
        int i = this.n5;
        if (i != 0) {
            this.R8 = i;
            this.S8 = SystemClock.uptimeMillis();
            return this.n5;
        } else if (SystemClock.uptimeMillis() - this.S8 < 700) {
            return this.R8;
        } else {
            return 0.0f;
        }
    }

    public final void h0() {
        if (this.h1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.h1 = b6Var;
            b6Var.setClipChildren(false);
            this.h1.setVisibility(8);
            this.q2.addView(this.h1, mgf.c(44.0f, -1));
            this.h1.setOnTouchListener(new s8((byte) 26));
            b6 b6Var2 = this.h1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.c2 = slideTextView;
            b6Var2.addView(slideTextView, mgf.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(cn.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            f22 f22Var = new f22(this, getContext());
            this.d2 = f22Var;
            linearLayout2.addView(f22Var, mgf.t(28, 28, 16, 0, 0, 0, 0));
            this.d2.e(l0());
            this.d2.setOnClickListener(new uy1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            j22 j22Var = new j22(this, getContext());
            this.c1 = j22Var;
            linearLayout3.addView(j22Var, mgf.t(-1, -1, 16, 6, 0, 0, 0));
            this.h1.addView(this.d, mgf.e(-1, -1, 16));
        }
    }

    public final void h1(TLRPC.Document document, String str, bi7 bi7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.K0 > 0 && !d()) {
            a22 a22Var = this.R3;
            if (a22Var != null) {
                h22 h22Var = this.J0;
                a22Var.N0(h22Var, ((p5b) h22Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            f2(0, true);
            this.Y0.r(true);
            this.Y0.z();
        }
        g2(false, true, false, true);
        a22 a22Var2 = this.R3;
        pna pnaVar = null;
        if (a22Var2 != null) {
            storyItem = a22Var2.y0();
        } else {
            storyItem = null;
        }
        eqa B = eqa.B(this.U);
        long j = this.I3;
        fi7 fi7Var = this.L3;
        fi7 threadMessage = getThreadMessage();
        nx1 nx1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            pnaVar = yx1Var.e7();
        }
        B.t0(document, str, j, fi7Var, threadMessage, storyItem, nx1Var, bi7Var, z, i, i2, z3, obj, pnaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        a22 a22Var3 = this.R3;
        if (a22Var3 != null) {
            a22Var3.p(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        x57.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void h2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.p5 != z || !z2) {
            ImageView imageView = this.o2;
            int i = 0;
            if (imageView == null) {
                if (z || this.o9) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.o2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.o2;
                        int i2 = l8c.Fl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        h8c h8cVar = this.N4;
                        n9c.s(imageView3, i2, h8cVar, mode);
                        this.o2.setImageResource(2131231523);
                        ImageView imageView4 = this.o2;
                        int i3 = l8c.c6;
                        n9c.R(imageView4, l8c.d0(M0(i3), 1, -1), null, n9c.M(i3), h8cVar);
                        if (this.o9) {
                            this.o2.setTranslationX(cn.M(42.0f));
                            this.r2.addView(this.o2, mgf.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.h2.addView(this.o2, 0, mgf.o(44, 44));
                        }
                        this.o2.setOnClickListener(new uy1(this, (byte) 1));
                        this.o2.setContentDescription(xo6.M0(2131754917, null));
                    }
                } else {
                    return;
                }
            }
            if (this.p5 != z) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.p5 = z;
            if (z) {
                f2 = 1.0f;
                f = 1.0f;
            } else {
                f = 0.6f;
                f2 = 0.0f;
            }
            this.o2.setEnabled(z);
            this.o2.setClickable(z);
            ValueAnimator valueAnimator = this.q5;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.q5 = null;
            }
            if (z2) {
                if (this.o9) {
                    this.o2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o2.getAlpha(), f2);
                this.q5 = ofFloat;
                ofFloat.addUpdateListener(new qy1(this, (byte) 16));
                this.q5.addListener(new qz1(this, z, (byte) 1));
                this.q5.setDuration(220L);
                this.q5.setInterpolator(m93.h);
                this.q5.start();
            } else {
                this.o2.setScaleX(f);
                this.o2.setScaleY(f);
                this.o2.setAlpha(f2);
                if (this.o9) {
                    ImageView imageView5 = this.o2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            G2(this.t7);
            if (z3) {
                R(true);
            }
        }
    }

    public final void h3() {
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8 = null;
        }
        l lVar = this.G2;
        if (lVar != null && lVar.getAlpha() != 1.0f) {
            this.G2.setAlpha(1.0f);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.B2 == null && this.H3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231507).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231508).mutate();
            int i = l8c.Fl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            h8c h8cVar = this.N4;
            n9c.x(this, mutate, i, h8cVar, mode);
            n9c.x(this, mutate2, l8c.Uf, h8cVar, mode);
            sr2 sr2Var = new sr2(mutate, mutate2);
            f02 f02Var = new f02(this, getContext());
            this.B2 = f02Var;
            f02Var.setImageDrawable(sr2Var);
            this.B2.setVisibility(8);
            this.B2.setContentDescription(xo6.M0(2131745407, null));
            this.B2.setScaleType(ImageView.ScaleType.CENTER);
            f02 f02Var2 = this.B2;
            int i2 = l8c.c6;
            n9c.R(f02Var2, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
            this.q2.addView(this.B2, 2, mgf.e(44, 44, 85));
            this.B2.setOnClickListener(new uy1(this, (byte) 5));
            this.B2.setTranslationX(0.0f);
        }
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        fi7 fi7Var;
        yx1 yx1Var;
        if (this.L3 != null && (yx1Var = this.H3) != null && yx1Var.B4 && yx1Var.c() == this.L3.i1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.L3 != null && !z) || vs0.d(this.U, this.I3)) {
            fi7Var = this.L3;
        } else if (km3.y(this.I3)) {
            fi7Var = this.e3;
        } else {
            fi7Var = null;
        }
        fi7 fi7Var2 = this.L3;
        if (fi7Var2 == null || z) {
            fi7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, fi7Var, fi7Var2, null);
        if (this.L3 != null && !z) {
            v1();
            Q1(this.O3, true, false);
        } else {
            fi7 fi7Var3 = this.e3;
            if (fi7Var3 != null && fi7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                pq7.v1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.i1()).commit();
            }
        }
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.p(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        nbd nbdVar;
        if (this.M1 && (nbdVar = this.V1) != null) {
            if (this.W1 != z || !z2) {
                this.W1 = z;
                pn9 pn9Var = this.l1;
                float f = 1.0f;
                if (pn9Var != null) {
                    nbdVar.c(Math.round(Math.max(1.0f, (pn9Var.w - pn9Var.s) * pn9Var.r)));
                }
                if (z) {
                    cn.r(this.Z1);
                } else if (this.V1.c.hasFocus()) {
                    cn.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(!z);
                this.V1.animate().cancel();
                this.V1.setAlpha(1.0f);
                this.V1.setVisibility(0);
                ValueAnimator valueAnimator = this.Y1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Y1 = null;
                }
                if (!z) {
                    f = 0.0f;
                }
                if (!z2) {
                    x(f);
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, f);
                    this.Y1 = ofFloat;
                    ofFloat.addUpdateListener(new qy1(this, (byte) 17));
                    this.Y1.setDuration(360L);
                    this.Y1.setInterpolator(m93.h);
                    this.Y1.start();
                }
                S2();
                l lVar = this.G2;
                if (lVar != null) {
                    lVar.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        this.W1 = false;
    }

    public final void j(TLRPC.Document document) {
        x57.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        q12 q12Var = this.Y0;
        if (q12Var != null && document != null) {
            boolean isEmpty = q12Var.m1.isEmpty();
            q12Var.W();
            if (isEmpty) {
                q12Var.X(false);
            }
        }
    }

    public final void j0() {
        if (this.t0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new le0((h8c) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.p0(cn.M(28.0f));
            paint.setStrokeWidth(cn.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(xo6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.t0 = view;
            view.setOnClickListener(new uy1(this, (byte) 2));
            this.t0.setVisibility(8);
            this.q2.addView(this.t0, mgf.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final ud j1() {
        ud udVar = new ud(getContext());
        Drawable drawable = (Drawable) udVar.b;
        udVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        cn.h3(new td(udVar, (byte) 2), 160L);
        return udVar;
    }

    public final void j2(boolean z) {
        yx1 yx1Var;
        ut3 ut3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.v2) && (yx1Var = this.H3) != null && !yx1Var.B() && (((ut3Var = this.m1) == null || !ut3Var.q()) && !W0())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.w6 != z2) {
            if (z2) {
                pq7.v1(this.U).T1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            float f3 = 1.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z2) {
                f3 = 0.6f;
            }
            scaleX.scaleY(f3).setInterpolator(m93.h).setDuration(420L).withEndAction(new wy1(this, z2, (byte) 1)).start();
            if (z2) {
                ud udVar = this.k2;
                Objects.requireNonNull(udVar);
                imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                ws5 ws5Var = this.Q;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    this.Q = null;
                }
                if (pq7.f1().getInt("aihintshown", 0) < 3) {
                    ws5 ws5Var2 = new ws5(getContext(), 3);
                    this.Q = ws5Var2;
                    ws5Var2.r(true);
                    this.Q.v(xo6.M0(2131754989, null));
                    setHintGlass(this.Q);
                    this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cn.M(4.0f));
                    addView(this.Q, mgf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ws5 ws5Var3 = this.Q;
                    ws5Var3.u0 = new cz1(this, ws5Var2, (byte) 1);
                    ws5Var3.d = 4000L;
                    ws5Var3.y();
                    pq7.f1().edit().putInt("aihintshown", pq7.f1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ws5 ws5Var4 = this.Q;
            if (ws5Var4 != null) {
                ws5Var4.f(true);
                this.Q = null;
            }
        }
    }

    public final void k(TLRPC.Document document) {
        b0();
        q12 q12Var = this.Y0;
        int i = q12Var.g1;
        x57.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = q12Var.n1.isEmpty();
        q12Var.n1 = x57.e0(i).k0(0, true);
        h94 h94Var = q12Var.C0;
        if (h94Var != null) {
            h94Var.f();
        }
        if (isEmpty) {
            q12Var.X(false);
        }
    }

    public final void k0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.x3) {
            r0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.K1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final float k1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.f9.f;
        float f = 0.0f;
        ChatActivityEnterView chatActivityEnterView = frameLayout;
        while (chatActivityEnterView != null) {
            if (chatActivityEnterView != this) {
                f += chatActivityEnterView.getTranslationY() + chatActivityEnterView.getTop();
                if (chatActivityEnterView.getParent() instanceof View) {
                    chatActivityEnterView = (View) chatActivityEnterView.getParent();
                } else {
                    chatActivityEnterView = 0;
                }
            } else {
                return measuredHeight - f;
            }
        }
        return frameLayout.getHeight() - cn.M(44.0f);
    }

    public final void k2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.Q2 && this.N0 != null && getWidth() != 0) {
            w02 w02Var = this.I0;
            if (w02Var != null) {
                editable = w02Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.T3 == null && !c1()) {
                if (z) {
                    str = "airewritehint_on_";
                } else {
                    str = "airewritehint_off_";
                }
                StringBuilder sb = new StringBuilder(str);
                long j = r9;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        r9 = j;
                    } catch (Exception unused) {
                        j = 1;
                        r9 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences f1 = pq7.f1();
                if (f1.getInt(sb2, 0) < 2) {
                    ws5 ws5Var = this.I6;
                    if (ws5Var == null || !ws5Var.c0 || this.J6 != z) {
                        f1.edit().putInt(sb2, f1.getInt(sb2, 0) + 1).apply();
                        this.J6 = z;
                        ws5 ws5Var2 = this.I6;
                        if (ws5Var2 != null) {
                            ws5Var2.f(true);
                            this.I6 = null;
                        }
                        ws5 ws5Var3 = new ws5(getContext(), 3);
                        this.I6 = ws5Var3;
                        ws5Var3.s(13.0f);
                        setHintGlass(ws5Var3);
                        ws5Var3.r(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        ws5Var3.v(cn.W2(xo6.M0(i, null)));
                        addView(ws5Var3, mgf.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        C1(ws5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.y(this, ws5Var3, (byte) 1));
                        ws5Var3.u0 = new cz1(this, ws5Var3, (byte) 0);
                        ws5Var3.d = 3500L;
                        ws5Var3.y();
                    }
                }
            }
        }
    }

    public final void k3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        h02 h02Var = this.j1;
        if (h02Var != null && h02Var.getWidth() > 0 && h02Var.getHeight() > 0 && h02Var.isShown()) {
            try {
                this.w8 = Bitmap.createBitmap(h02Var.getWidth(), h02Var.getHeight(), Bitmap.Config.ARGB_8888);
                h02Var.draw(new Canvas(this.w8));
                h02Var.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                int i = iArr2[0] - iArr[0];
                rectF2.set(i, iArr2[1] - iArr[1], i + h02Var.getWidth(), (iArr2[1] - iArr[1]) + h02Var.getHeight());
                rectF.set(rectF2);
                if (h02Var.a0) {
                    h02Var.g(rectF);
                    float e = h02Var.e();
                    rectF.left = e;
                    rectF.right = Math.max(e, h02Var.f());
                    rectF.offset(rectF2.left, rectF2.top);
                }
            } catch (Throwable unused) {
                this.w8 = null;
            }
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (!arrayList.contains(imageView)) {
                arrayList.add(imageView);
                if (this.J8 && l8c.h1(this.N4)) {
                    imageView.setLayerType(2, this.H8);
                }
            }
        }
    }

    public final boolean l0() {
        if (this.o1) {
            if (!this.W2 || !this.g1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l2() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null && hh2.V(yx1Var.e)) {
            d61.b0(yx1Var).f(pq7.v1(this.U).r4.w1.f(), new my1(this, (byte) 13)).j();
        }
    }

    public final void l3(long j) {
        long j2;
        m93 m93Var;
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new qy1(this, (byte) 0));
        this.R7.setStartDelay(j);
        ValueAnimator valueAnimator2 = this.R7;
        if (this.v8) {
            j2 = 250;
        } else {
            j2 = 200;
        }
        valueAnimator2.setDuration(j2);
        ValueAnimator valueAnimator3 = this.R7;
        if (this.v8) {
            m93Var = m93.j;
        } else {
            m93Var = m93.h;
        }
        valueAnimator3.setInterpolator(m93Var);
        this.R7.addListener(new rz1(this, (byte) 14));
        this.R7.start();
    }

    public final void m(boolean z) {
        yx1 yx1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        g02 g02Var = this.F6;
        if (g02Var != null) {
            cn.r(g02Var);
            this.F6 = null;
        }
        this.D6 = false;
        qd qdVar = this.A6;
        if (qdVar != null) {
            qdVar.e(false);
        }
        o();
        if (z && (yx1Var = this.H3) != null) {
            d61.b0(yx1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
        }
    }

    public final boolean m0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.g7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final void m1() {
        long j;
        float audioLeft;
        float audioRight;
        m(false);
        ebd ebdVar = this.u1;
        if (ebdVar != null) {
            ebdVar.j("destroy", true);
            hbd hbdVar = ebdVar.h;
            if (hbdVar != null) {
                cn.F2(hbdVar);
                ebdVar.h = null;
            }
            vad vadVar = ebdVar.R;
            if (vadVar != null) {
                cn.F2(vadVar);
                ebdVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        ut3 ut3Var = this.m1;
        if (ut3Var != null) {
            DictationAsr.t0(ut3Var.q0);
            ut3Var.n();
            cv3 cv3Var = ut3Var.I;
            if (cv3Var != null) {
                cv3Var.a();
            }
            ee2 ee2Var = ut3Var.e0;
            if (ee2Var != null) {
                ee2Var.f = null;
            }
            cn.F2(ut3Var.s);
            cn.F2(ut3Var.w);
            this.m1 = null;
        }
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.W = true;
            m2d m2dVar = pn9Var.n;
            if (m2dVar != null) {
                m2dVar.t0(false);
                pn9Var.n.l0();
                pn9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            x57 e0 = x57.e0(this.U);
            long j2 = this.I3;
            yx1 yx1Var = this.H3;
            if (yx1Var != null && yx1Var.B4) {
                j = yx1Var.c();
            } else {
                j = 0;
            }
            long j3 = j;
            pn9 pn9Var2 = this.l1;
            if (pn9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = pn9Var2.getAudioLeft();
            }
            float f = audioLeft;
            pn9 pn9Var3 = this.l1;
            if (pn9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = pn9Var3.getAudioRight();
            }
            e0.f2(f, audioRight, j2, j3);
        }
        this.Q2 = true;
        j38.f(this.U).n(this, j38.n2);
        j38.f(this.U).n(this, j38.q2);
        j38.f(this.U).n(this, j38.r2);
        j38.f(this.U).n(this, j38.o2);
        j38.f(this.U).n(this, j38.d6);
        j38.f(this.U).n(this, j38.g4);
        j38.f(this.U).n(this, j38.p2);
        j38.f(this.U).n(this, j38.m2);
        j38.f(this.U).n(this, j38.s);
        j38.f(this.U).n(this, j38.t2);
        j38.f(this.U).n(this, j38.v2);
        j38.f(this.U).n(this, j38.g2);
        j38.f(this.U).n(this, j38.B0);
        j38.f(this.U).n(this, j38.K);
        j38.f(this.U).n(this, j38.p1);
        j38.f(this.U).n(this, j38.u2);
        j38.f(this.U).n(this, j38.U2);
        j38.f(this.U).n(this, j38.b3);
        j38.f(this.U).n(this, j38.o5);
        j38.f(this.U).n(this, j38.W3);
        j38.e().n(this, j38.r4);
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.A();
        }
        iz1 iz1Var = this.L0;
        if (iz1Var != null) {
            cn.r(iz1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cn.g3(new p9(this.G3, (byte) 1));
        }
        i6b i6bVar = this.e2;
        if (i6bVar != null) {
            i6bVar.setDelegate(null);
        }
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(boolean z) {
        float f;
        float f2;
        h02 h02Var = this.j1;
        if (h02Var != null && (h02Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
            if (!z && !this.M1) {
                f = 56.0f;
            } else {
                f = 45.0f;
            }
            int M = cn.M(f);
            if (!z && !this.M1) {
                f2 = 8.0f;
            } else {
                f2 = 5.0f;
            }
            int M2 = cn.M(f2);
            if (layoutParams.leftMargin != M || layoutParams.rightMargin != M2) {
                layoutParams.leftMargin = M;
                layoutParams.rightMargin = M2;
                this.j1.setLayoutParams(layoutParams);
            }
        }
    }

    public final long n() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.a();
        }
        return this.I3;
    }

    public final void n0() {
        int i;
        b6 b6Var = this.h1;
        if (b6Var != null && (b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
            if (l0()) {
                i = 80;
            } else {
                i = 0;
            }
            if (layoutParams.gravity != i) {
                layoutParams.gravity = i;
                this.h1.setLayoutParams(layoutParams);
            }
        }
    }

    public final void n2() {
        o2(1, 0, true, true);
    }

    public final float n3() {
        return m93.f.getInterpolation(Utilities.i((((float) (SystemClock.uptimeMillis() - this.u8)) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    public final void o() {
        qd qdVar = this.A6;
        if (qdVar != null && qdVar.d) {
            qdVar.d = false;
            qdVar.d();
        }
    }

    public final void o0() {
        RecordCircle recordCircle;
        if (!this.x3 && ((recordCircle = this.F2) == null || !ChatActivityEnterView.this.m5)) {
            return;
        }
        this.x3 = false;
        this.a2 = 0L;
        this.G1 = true;
        try {
            K2(2, true);
            this.G1 = false;
            cn.h3(new iz1(this, (byte) 20), 120L);
        } catch (Throwable th) {
            this.G1 = false;
            throw th;
        }
    }

    public final void o1() {
        this.b3 = true;
        ebd ebdVar = this.u1;
        if (ebdVar != null) {
            ebdVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        iz1 iz1Var = new iz1(this, (byte) 12);
        this.i7 = iz1Var;
        cn.h3(iz1Var, 500L);
    }

    public final void o2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            rp rpVar = this.C4;
            g02 g02Var = this.P4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.G3 == null && this.Y0 == null) {
                        return;
                    }
                    b0();
                }
                if (i2 == 0) {
                    z();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    n12 n12Var = this.z2;
                    if (n12Var != null && n12Var.getVisibility() != 8) {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    } else {
                        i3 = 0;
                    }
                    this.Y0.setShowing(true);
                    viewGroup = this.Y0;
                    this.g4 = 0;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    q12 q12Var = this.Y0;
                    if (q12Var != null && q12Var.getVisibility() != 8) {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    } else {
                        i4 = 0;
                    }
                    this.z2.setVisibility(0);
                    ViewGroup viewGroup2 = this.z2;
                    this.g4 = 1;
                    pq7.v1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = pq7.e1().getInt("kbd_height_land3", cn.M(f));
                    this.q3 = i5;
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                yx1 yx1Var = this.H3;
                if (yx1Var != null && yx1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) yx1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                n12 n12Var2 = this.z2;
                if (n12Var2 != null) {
                    n12Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cn.E) {
                    cn.x1(this.I0);
                }
                i6b i6bVar = this.e2;
                if (i6bVar != null) {
                    this.s3 = i5;
                    i6bVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        iz1 iz1Var = new iz1(this, (byte) 3);
                        if (this.w) {
                            this.x = iz1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.Z0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new v5(this, iz1Var, (byte) 10));
                            cn.h3(g02Var, 50L);
                            rpVar.d();
                        }
                        requestLayout();
                    }
                }
                wqd wqdVar = this.d9;
                if (wqdVar != null) {
                    ((zqd) wqdVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                q12 q12Var2 = this.Y0;
                if (q12Var2 != null) {
                    if (i == 2 && !cn.D && !cn.E) {
                        this.y4 = false;
                        a22 a22Var = this.R3;
                        if (a22Var != null) {
                            a22Var.i(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (this.a3 && !this.r3 && !this.r4) {
                        this.a1 = true;
                        this.g4 = 0;
                        q12Var2.setShowing(false);
                        kz1 kz1Var = new kz1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            wqd wqdVar2 = this.d9;
                            q12 q12Var3 = this.Y0;
                            if (wqdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(q12Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(q12Var3, property, q12Var3.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            rpVar.d();
                            this.Z0.addListener(new v5(this, kz1Var, (byte) 11));
                        } else {
                            z3 = false;
                            this.x = kz1Var;
                        }
                        cn.h3(g02Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        a22 a22Var2 = this.R3;
                        if (a22Var2 != null) {
                            a22Var2.i(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    }
                    this.a1 = z5;
                }
                n12 n12Var3 = this.z2;
                if (n12Var3 != null && n12Var3.getVisibility() == 0) {
                    if (i != 2 || cn.D || cn.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            wqd wqdVar3 = this.d9;
                            n12 n12Var4 = this.z2;
                            if (wqdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(n12Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(n12Var4, property, n12Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new pz1(this, i, b));
                            rpVar.d();
                            cn.h3(g02Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    pq7.v1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
                A2(true);
                wqd wqdVar4 = this.d9;
                if (wqdVar4 != null) {
                    ((zqd) wqdVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                R(true);
            }
            if (this.r4 && i != 1) {
                z4 = false;
                g2(false, false, false, true);
            } else {
                z4 = false;
            }
            F2(z4);
            K();
        }
    }

    public final boolean o3() {
        if (this.g1 && this.W2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        y0(canvas, true);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = cn.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u02 u02Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 != -1 && (u02Var = this.q0) != null) {
            di6 di6Var = (di6) u02Var.c.getLayoutManager();
            if (di6Var != null) {
                di6Var.g1(this.T8, this.U8);
            }
            this.T8 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        tz1 tz1Var = this.r2;
        int measuredHeight = tz1Var.getMeasuredHeight();
        ds0 ds0Var = this.p0;
        ImageView imageView2 = this.V0;
        vz1 vz1Var = this.U0;
        if (ds0Var != null && ds0Var.getTag() != null) {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams();
            int M = cn.M(10.0f);
            ds0 ds0Var2 = this.p0;
            if (ds0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = ds0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = cn.M(10.0f);
                ds0 ds0Var3 = this.p0;
                if (ds0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = ds0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            w02 w02Var = this.I0;
            if (w02Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) w02Var.getLayoutParams();
                int M3 = cn.M(57.0f);
                ds0 ds0Var4 = this.p0;
                if (ds0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = ds0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            l1a l1aVar = this.u2;
            if (l1aVar != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) l1aVar.getLayoutParams();
                int M4 = cn.M(57.0f);
                ds0 ds0Var5 = this.p0;
                if (ds0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = ds0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            qqa qqaVar = this.t0;
            if (qqaVar != null && qqaVar.getVisibility() == 0) {
                int i3 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin = cn.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cn.M(7.0f) + i3;
                }
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) w02Var2.getLayoutParams()).leftMargin = cn.M(54.0f) + i3;
                }
                l1a l1aVar2 = this.u2;
                if (l1aVar2 != null) {
                    ((ViewGroup.MarginLayoutParams) l1aVar2.getLayoutParams()).leftMargin = cn.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin = cn.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cn.M(3.0f);
                }
                w02 w02Var3 = this.I0;
                if (w02Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) w02Var3.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
                l1a l1aVar3 = this.u2;
                if (l1aVar3 != null) {
                    ((ViewGroup.MarginLayoutParams) l1aVar3.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = cn.M(48.0f) + ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin;
            w02 w02Var4 = this.I0;
            if (w02Var4 != null) {
                ((ViewGroup.MarginLayoutParams) w02Var4.getLayoutParams()).leftMargin = cn.M(14.0f);
            }
            l1a l1aVar4 = this.u2;
            if (l1aVar4 != null) {
                ((ViewGroup.MarginLayoutParams) l1aVar4.getLayoutParams()).leftMargin = cn.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        dy1 dy1Var = this.o0;
        if (dy1Var != null) {
            ds0 ds0Var6 = this.p0;
            if (ds0Var6 != null) {
                dy1Var.setMeasuredButtonWidth(ds0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cn.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight > 0 && tz1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.l2;
                } else {
                    imageView = this.m2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + tz1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(m93.h).setDuration(420L).start();
            }
            ws5 ws5Var = this.Q;
            if (ws5Var != null) {
                ws5Var.setTranslationY((ws5Var.getTranslationY() + tz1Var.getMeasuredHeight()) - measuredHeight);
                j19.u(this.Q.animate().translationY(0.0f), m93.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            f2(0, false);
            this.Y0.r(false);
            g2(false, false, false, true);
        }
        h02 h02Var = this.j1;
        if (h02Var != null) {
            ArrayList arrayList = h02Var.w;
            if (h02Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            h02Var.i0 = -1;
            arrayList.clear();
            s3d s3dVar = h02Var.x;
            if (s3dVar != null) {
                s3dVar.cancel(true);
                h02Var.x = null;
            }
            h02Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new qy1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        w02 w02Var;
        k0();
        ut3 ut3Var = this.m1;
        boolean z = true;
        if (ut3Var != null && ut3Var.s0 && ut3Var.r == 1) {
            ut3Var.w();
        }
        w02 w02Var2 = this.I0;
        if (w02Var2 != null && w02Var2.length() > 0) {
            sz1 sz1Var = this.Q4;
            sz1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = sz1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            if (this.E0) {
                f = 0.5f;
            }
            sz1 sz1Var2 = this.S4;
            sz1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = sz1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        if (!this.x3 || (w02Var = this.I0) == null || w02Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            o0();
            this.X6 = false;
            vz1 vz1Var = this.U0;
            if (vz1Var != null) {
                vz1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        w02 w02Var;
        this.b3 = false;
        if (pq7.f1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cn.h3(new iz1(this, (byte) 6), jArr[i]);
            }
        }
        iz1 iz1Var = this.i7;
        if (iz1Var != null) {
            cn.r(iz1Var);
            this.i7 = null;
        }
        if (!N0() || !C()) {
            getVisibility();
            if (this.d3 && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
                this.d3 = false;
                a22 a22Var = this.R3;
                if (a22Var != null) {
                    a22Var.J0();
                }
                if (this.J2 == 0 && (w02Var = this.I0) != null) {
                    w02Var.requestFocus();
                }
                cn.I3(this.I0);
                if (!cn.D && !this.r3 && !cn.E) {
                    this.c4 = true;
                    g02 g02Var = this.j4;
                    cn.r(g02Var);
                    cn.h3(g02Var, 100L);
                }
            }
        }
    }

    public final void p2() {
        a22 a22Var = this.R3;
        if ((a22Var == null || !a22Var.d()) && km3.y(this.I3)) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            d61 b0 = d61.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (hh2.p(N0)) {
                sb.append(xo6.M0(2131745160, null));
            }
            if (hh2.u(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745157, null));
            }
            if (hh2.t(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745158, null));
            }
            if (hh2.o(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745161, null));
            }
            if (hh2.l(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745162, null));
            }
            if (hh2.v(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745156, null));
            }
            if (hh2.s(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745159, null));
            }
            if (hh2.m(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745163, null));
            }
            b0.G(2131624133, 3, xo6.a0("SendPlainTextRestrictionHint", null, 2131745145, sb.toString())).j();
        }
    }

    public final long p3(String str, Runnable runnable) {
        long j;
        jr1 jr1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                H1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        I();
                    }
                    jr1Var = new jr1(this, str, runnable, (byte) 6);
                    if (j > 0 && runnable != null) {
                        jr1Var.run();
                        return j;
                    }
                    cn.h3(jr1Var, j);
                    return j;
                }
            }
            I();
            jr1Var = new jr1(this, str, runnable, (byte) 6);
            if (j > 0) {
            }
            cn.h3(jr1Var, j);
            return j;
        } finally {
            this.G1 = false;
        }
        j = 0;
        if (!this.x3) {
        }
        this.a2 = 0L;
        this.G1 = true;
    }

    public final ValueAnimator q(boolean z) {
        final float f;
        final float f2;
        final float f3;
        final float alpha = getSendButtonInternal().getAlpha();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        final float scaleX = getSendButtonInternal().getScaleX();
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        final float scaleY = getSendButtonInternal().getScaleY();
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof g22) && SystemClock.uptimeMillis() > this.K1) {
            g22 g22Var = (g22) getSendButtonInternal();
            g22Var.t0.f(true, 0.0f);
            g22Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(cn.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(cn.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(cn.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        boolean z;
        if (this.n1 && !this.Q2 && !this.x3) {
            ut3 ut3Var = this.m1;
            if (ut3Var == null || !ut3Var.q()) {
                if (this.D0 && !this.o9 && j7f.a(getContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.o1) {
                    this.t1.run();
                }
            }
        }
    }

    public final boolean q1(android.view.View r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.q1(android.view.View):boolean");
    }

    public final void q2(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.q2(boolean):void");
    }

    public final void q3() {
        String str;
        xu3 xu3Var;
        if (this.u1 != null && !this.S && !km3.B(this.I3)) {
            ?? obj = new Object();
            ebd ebdVar = this.u1;
            hj2 hj2Var = new hj2(obj, (byte) 15);
            if (ebdVar.Q && ebdVar.c == 2) {
                if (ebdVar.L != null) {
                    ebdVar.h(true);
                }
                if (!pq7.f1().getBoolean("voice_field_save_text", true)) {
                    hj2Var.a(null);
                } else {
                    n7 n7Var = ebdVar.e0;
                    if (n7Var == null && ebdVar.m0 == null && (xu3Var = ebdVar.f) != null) {
                        ebdVar.f = null;
                        if (orf.a == ebdVar) {
                            orf.a = null;
                        }
                        lt3 lt3Var = ebdVar.d;
                        if (lt3Var != null) {
                            lt3Var.d();
                        }
                        ebdVar.K = xu3Var;
                        ebdVar.L = hj2Var;
                        xu3Var.p();
                        cn.h3(ebdVar.M, 1200L);
                        tk4.b("VoiceLive: field: sent while listening, waiting for the last words");
                    } else {
                        if (n7Var != null && n7Var.getText() != null) {
                            str = ebdVar.e0.getText().toString();
                        } else {
                            str = ebdVar.n;
                        }
                        hj2Var.a(ebdVar.n(0L, -1L, str));
                    }
                }
                MediaController.x().L1 = obj;
            }
        }
    }

    public final void r() {
        float min;
        float i;
        yj9 yj9Var;
        yj9 yj9Var2;
        yj9 yj9Var3 = this.k1;
        if (yj9Var3 != null && yj9Var3.getAnimatedDrawable() == this.G5) {
            float f = this.K5;
            if (f < 0.72f) {
                float f2 = this.J5;
                min = ((f / 0.72f) * 22.0f * f2) + (8.0f * f2);
            } else {
                min = (Math.min(1.0f, (f - 0.72f) / 0.22999996f) * 14.0f) + 30.0f;
            }
            this.k1.setProgress(min / 52.0f);
            if (this.k1 != null) {
                float f3 = this.K5;
                if (f3 < 0.72f) {
                    i = this.J5;
                } else {
                    i = 1.0f - Utilities.i((f3 - 0.72f) / 0.22999996f, 1.0f, 0.0f);
                }
                float f4 = (3.0f - (i * 2.0f)) * i * i * 12.0f;
                float M = cn.M(12.0f);
                this.k1.setPivotX(yj9Var.getWidth() / 2.0f);
                this.k1.setPivotY((yj9Var2.getHeight() / 2.0f) + M);
                this.k1.setRotation(f4);
                if (this.l1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + cn.M(3.0f);
                    pn9 pn9Var = this.l1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    bfb bfbVar = pn9Var.L0;
                    bfbVar.S = sin;
                    bfbVar.T = cos;
                    pn9Var.invalidate();
                }
            }
        }
    }

    public final void r0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        this.T6 = z;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null && this.x3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.U6 = f;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.invalidate();
            }
            RecordCircle recordCircle2 = this.F2;
            if (recordCircle2 != null) {
                recordCircle2.invalidate();
                return;
            }
            return;
        }
        float f2 = this.U6;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.V6 = ofFloat;
        ofFloat.addUpdateListener(new qy1(this, (byte) 14));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(m93.g);
        this.V6.start();
    }

    public final void r1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.m1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.M(72.0f);
            boolean z = this.Z3;
            fp0 fp0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        fp0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.Z3 = true;
                if (this.Y3) {
                    fp0Var.a(true, false);
                }
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || pq7.f1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ws5 ws5Var = new ws5(getContext(), 3);
        this.R = ws5Var;
        ws5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(xo6.a0(null, null, 2131743868, px4.h(this.U, this.I3)));
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, mgf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ws5 ws5Var2 = this.R;
        ws5Var2.u0 = new iz1(this, (byte) 5);
        ws5Var2.d = 8000L;
        ws5Var2.y();
        pq7.f1().edit().putInt("channelsuggesthint2", pq7.f1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final boolean r3() {
        w02 w02Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((w02Var = this.I0) == null || w02Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final boolean s0() {
        ut3 ut3Var;
        w02 w02Var;
        if (!this.c7) {
            if (this.o1 && (ut3Var = this.m1) != null && ut3Var.r() && !this.x3) {
                if ((!this.m1.s() || this.m1.r == 2) && (w02Var = this.I0) != null && w02Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void s1() {
        long j;
        pq7.f1().edit().putInt("aihintshown", 3).apply();
        pq7.v1(this.U).T1().b();
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            j = yx1Var.a();
        } else {
            j = this.I3;
        }
        if (this.v2) {
            if (this.w2 != null) {
                a1 a1Var = new a1(getContext(), this.N4);
                a1Var.k1(this.w2);
                a1Var.e2 = new mz1(this, (byte) 1);
                nz1 nz1Var = new nz1(this, j, (byte) 0);
                a1Var.f2 = j;
                a1Var.i2 = nz1Var;
                a1Var.show();
                return;
            }
            return;
        }
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return;
        }
        t1(w02Var.getText(), new mz1(this, (byte) 2));
    }

    public final void s2(boolean z, boolean z2) {
        boolean z3;
        if (this.y2 != null && !this.X3 && getVisibility() == 0) {
            tz1 tz1Var = this.i1;
            if ((tz1Var == null || tz1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.r3 && !Z0()) {
                u1();
                iz1 iz1Var = this.c0;
                if (iz1Var != null) {
                    cn.r(iz1Var);
                }
                iz1 iz1Var2 = new iz1(this, (byte) 21);
                this.c0 = iz1Var2;
                cn.h3(iz1Var2, 200L);
                return;
            }
            this.Y3 = true;
            this.X3 = true;
            if (this.Z3) {
                this.g9.a(true, z);
                if (z3) {
                    w02 w02Var = this.I0;
                    if (w02Var != null) {
                        w02Var.requestFocus();
                    }
                    u1();
                    return;
                }
                return;
            }
            return;
        }
        tz1 tz1Var2 = this.i1;
        if ((tz1Var2 == null || tz1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
            u1();
        }
    }

    public final void s3(int i) {
        byte b;
        if (!this.o1) {
            if (this.u1 != null || pq7.f1().getBoolean("asr_live_text", true)) {
                ebd ebdVar = this.u1;
                if (ebdVar != null && ebdVar.Q && ((b = ebdVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        cn.g3(new my1(this, (byte) 10));
                        return;
                    }
                    ebdVar.j("field: record state " + i, true);
                } else if (ebdVar != null && ebdVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        ebdVar.j("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (ebdVar != null) {
                        ebdVar.j("record state " + i, true);
                    }
                } else {
                    cn.g3(new my1(this, (byte) 10));
                }
            }
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(mv6 mv6Var) {
        O1(mv6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        xz1 xz1Var = this.p2;
        if (xz1Var != null) {
            xz1Var.setTranslationX(f);
        }
    }

    public void setButtons(fi7 fi7Var) {
        Q1(fi7Var, true, true);
    }

    public void setCaption(String str) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.V2 = chatFull;
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.setChatInfo(chatFull);
        }
        h22 h22Var = this.J0;
        if (h22Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            h22Var.b = z;
            h22Var.invalidate();
        }
        if (hh2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(a22 a22Var) {
        this.R3 = a22Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        F2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new uy1(this, (byte) 6));
            TextPaint textPaint = null;
            this.x2.setContentDescription(xo6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).start();
            this.g0 = pq7.v1(this.V.a).w1();
            w02 w02Var = this.I0;
            if (w02Var != null) {
                textPaint = w02Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(cn.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.T2.entities;
            if (arrayList != null && (str = tL_businessChatLink.message) != null) {
                setFieldText(s(arrayList, str, fontMetricsInt));
            } else {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            }
            this.U2 = E();
            M1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                z8cVar.setVisibility(8);
            }
            xz1 xz1Var = this.j2;
            if (xz1Var != null) {
                this.n2 = 0.0f;
                xz1Var.setAlpha(0.0f);
                xz1Var.setScaleX(0.5f);
                xz1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            f02 f02Var = this.B2;
            if (f02Var != null) {
                f02Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.setEffect(j);
        }
    }

    public void setExitTransition(float f) {
        this.d5 = f;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setFieldFocused(boolean z) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            if (z && org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
                z = false;
            }
            if (z) {
                if (this.J2 == 0 && !this.I0.isFocused()) {
                    my1 my1Var = new my1(this, (byte) 29);
                    this.K2 = my1Var;
                    cn.h3(my1Var, 600L);
                    return;
                }
                return;
            }
            w02 w02Var = this.I0;
            if (w02Var != null && w02Var.isFocused()) {
                if (!this.r3 || this.b3) {
                    this.I0.clearFocus();
                }
            }
        }
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setInAppInsetsController(wqd wqdVar) {
        this.d9 = wqdVar;
    }

    public void setLockAnimatedTranslation(float f) {
        this.c5 = f;
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setOnSendButtonLongClick(View.OnLongClickListener onLongClickListener) {
        if (onLongClickListener == null) {
            onLongClickListener = new sy1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        c2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.u2 == null) {
            return;
        }
        pq7.v1(this.U);
        boolean z = g41.a;
        this.w2 = richMessage;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            j22 j22Var = this.c1;
            if (j22Var != null) {
                j22Var.setExternalFrameClock(z);
            }
            f22 f22Var = this.d2;
            if (f22Var != null) {
                f22Var.f = z;
                System.currentTimeMillis();
                f22Var.h = -1L;
                f22Var.invalidate();
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.K = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
        }
    }

    public void setSelection(int i) {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return;
        }
        w02Var.setSelection(i, w02Var.length());
    }

    public void setSideButtonsForAttach(b32 b32Var) {
        z8c z8cVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        b32 b32Var2 = this.e9;
        if (b32Var2 != b32Var) {
            if (b32Var2 != null) {
                b32Var2.e(0, false, true);
            }
            this.e9 = b32Var;
            xz1 xz1Var = this.j2;
            if (xz1Var != null && (z8cVar = this.h2) != null && z8cVar.getVisibility() != 0) {
                if (b32Var != null && X0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (b32Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (b32Var != null) {
                    if (z && !r3()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    b32Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = xz1Var.animate();
                float f3 = 1.0f;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.n2 = f;
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.5f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z2) {
                    f3 = 0.5f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(m93.h).setDuration(320L);
                this.i2 = duration;
                duration.start();
            }
        }
    }

    public void setSlideToCancelProgress(float r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.setSlideToCancelProgress(float):void");
    }

    public void setSlowModeTimer(int i) {
        this.K0 = i;
        R2();
    }

    public void setSnapAnimationProgress(float f) {
        this.e5 = f;
        invalidate();
    }

    public void setTextTransitionIsRunning(boolean z) {
        this.l0 = z;
        this.s2.invalidate();
    }

    public void setViewParentForEmoji(ViewGroup viewGroup) {
        this.f2 = viewGroup;
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.u6 = z;
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(s57 s57Var) {
        TL_stories.StoryItem storyItem;
        pna pnaVar;
        boolean z;
        long i2;
        File file;
        File file2;
        String str;
        String str2;
        if (s57Var != null) {
            boolean z2 = s57Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            a22 a22Var = this.R3;
            if (a22Var != null) {
                storyItem = a22Var.y0();
            } else {
                storyItem = null;
            }
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            fi7 fi7Var = this.L3;
            fi7 threadMessage = getThreadMessage();
            int i3 = this.y3;
            yx1 yx1Var = this.H3;
            if (yx1Var != null) {
                pnaVar = yx1Var.e7();
            } else {
                pnaVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            uk7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                s57 s57Var2 = x.F1;
                z = true;
                if (s57Var2 != null && (str2 = s57Var.a) != null && str2.equals(s57Var2.a)) {
                    x.F1 = s57Var;
                    x.i1 = i3;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pnaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                } else if (x.z1 != null && x.z1.b() && x.h1 != null && (file2 = x.k1) != null && (str = s57Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    x.i1 = i3;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pnaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    j38.f(x.j1).k(j38.q2, new Object[0]);
                    j38.f(x.j1).k(j38.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(s57Var.d), Float.valueOf(s57Var.e));
                    return;
                } else if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            if (threadMessage == null) {
                i2 = 0;
            } else {
                i2 = fi7.i2(i, threadMessage.k, false, false);
            }
            if (s57Var.a == null) {
                file = null;
            } else {
                file = new File(s57Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j2 = s57Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = s57Var.c;
                    x.F1 = s57Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i3;
                    x.m1 = j;
                    long j3 = i2;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pnaVar;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = yxa.p();
                    x.h1.user_id = hwc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    yxa.z();
                    x.k1 = file3;
                    Set set = n90.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n90.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new m50(org.telegram.messenger.a.b, ok4.B(1), new l17(x));
                        if (x.z1.c(s57Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        tk4.e("AudioRecorderV2 draft restore failed", e);
                        x57.e0(i).F1(j, j3, null);
                        if (x.z1 != null) {
                            m50 m50Var = x.z1;
                            m50Var.b.q();
                            m50Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            n90.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            tk4.d("voice draft is unusable: path=" + s57Var.a + ", durationMs=" + s57Var.b);
            x57.e0(i).F1(j, i2, null);
        }
    }

    public final void t(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        vj9 vj9Var;
        boolean z3 = true;
        if (!this.g1 && this.l1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d6 = z2;
        boolean z4 = this.M1;
        wd wdVar = this.Z1;
        if (z4 == z2) {
            if (z2) {
                if (this.V1 != null) {
                    i2(false, false);
                    b2(z);
                    cn.r(wdVar);
                    cn.h3(wdVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = cn.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = cn.M(6.0f);
        } else {
            i2 = 0;
        }
        layoutParams.bottomMargin = i2;
        float f3 = 45.0f;
        if (z2) {
            f = 45.0f;
        } else {
            f = 44.0f;
        }
        layoutParams.leftMargin = cn.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = cn.M(f2);
        this.l1.setLayoutParams(layoutParams);
        h02 h02Var = this.j1;
        if (h02Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) h02Var.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = cn.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = cn.M(f4);
            this.j1.setLayoutParams(layoutParams2);
        }
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yj9Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    vj9 vj9Var2 = new vj9(2131623977, cn.M(28.0f), cn.M(28.0f), false, null);
                    this.G5 = vj9Var2;
                    vj9Var2.F(true);
                }
                vj9Var = this.G5;
            } else {
                vj9Var = this.H5;
            }
            if (vj9Var != null && this.k1.getAnimatedDrawable() != vj9Var) {
                this.k1.setAnimation(vj9Var);
                if (vj9Var == this.G5) {
                    z3 = false;
                }
                vj9Var.q0 = z3;
                L2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = cn.M(44.0f);
        }
        layoutParams4.height = M;
        this.i1.setLayoutParams(layoutParams4);
        tz1 tz1Var = this.i1;
        if (z2) {
            i3 = cn.M(44.0f);
        } else {
            i3 = 0;
        }
        tz1Var.setMinimumHeight(i3);
        if (z2) {
            this.l1.setNewStyleDelegate(new j02(this));
            if (this.V1 == null) {
                nbd nbdVar = new nbd(getContext(), this.N4, new k02(this));
                this.V1 = nbdVar;
                this.i1.addView(nbdVar, mgf.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            i2(false, false);
            b2(z);
            cn.r(wdVar);
            cn.h3(wdVar, 700L);
            return;
        }
        b2(false);
        this.l1.setNewStyleDelegate(null);
        nbd nbdVar2 = this.V1;
        if (nbdVar2 != null) {
            this.i1.removeView(nbdVar2);
            this.V1 = null;
        }
    }

    public final void t0() {
        float f;
        ee2 I0;
        int[] iArr;
        int[] iArr2;
        if (this.G2 != null) {
            if (l0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + iArr2[1]) - cn.M(8.0f)) - cn.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
                    if (Math.abs(f - this.l9) >= 0.5f && (f != 0.0f || this.l9 == 0.0f)) {
                        return;
                    }
                    this.l9 = f;
                    this.G2.setTranslationY(this.f6 + this.g6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.l9) >= 0.5f) {
            }
            this.l9 = f;
            this.G2.setTranslationY(this.f6 + this.g6 + f);
        }
    }

    public final void t1(CharSequence charSequence, kyc kycVar) {
        long j;
        boolean z;
        if (this.I0 == null) {
            return;
        }
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            j = yx1Var.a();
        } else {
            j = this.I3;
        }
        boolean z2 = false;
        if (sd.b(this.U, n()) != null) {
            z = true;
        } else {
            z = false;
        }
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new oz1(this, z, (byte) 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new iz1(this, (byte) 26);
        a1Var.d2 = new ww1(this, kycVar, (byte) 1);
        if (this.R2 != null) {
            z2 = true;
        }
        a1Var.j1(j, z2, new nz1(this, j, (byte) 1));
        a1Var.show();
    }

    public final void t2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(m93.h);
        ofFloat2.setDuration(250L);
        boolean z = yxa.a;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        t3();
    }

    public final void t3() {
        if ((this.u1 != null || mrf.a()) && !this.Q2 && !this.o1) {
            G0().v();
        }
    }

    public final void u(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.E0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = y3(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cn.V1(0.55f, 1.0f, y50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - m93.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean u0() {
        if (DictationAsr.Z() && this.H3 != null && this.I0 != null) {
            if ((!this.W2 || !this.g1) && this.C0 && !this.o1) {
                if (!mrf.a() || !pq7.f1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void u1() {
        if ((!N0() || !C()) && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            a22 a22Var = this.R3;
            if (a22Var != null) {
                a22Var.J0();
            }
            w02 w02Var = this.I0;
            if (w02Var != null && !cn.I3(w02Var)) {
                this.I0.clearFocus();
                this.I0.requestFocus();
            }
        }
    }

    public final boolean u2() {
        TLRPC.EncryptedChat encryptedChat;
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            encryptedChat = yx1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && cn.Z0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        h8c h8cVar = this.N4;
        try {
            w02 w02Var = this.I0;
            if (w02Var != null) {
                n9c.l(w02Var, 34, l8c.Ge, h8cVar);
                n9c.v(this.I0, l8c.He, h8cVar);
                n9c.y(this.I0, l8c.gg, h8cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(l8c.Mf));
            }
            h22 h22Var = this.J0;
            if (h22Var != null) {
                ((p5b) h22Var.c).setTextColor(M0(l8c.Fl));
                h22Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(l8c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            e02 e02Var = this.N0;
            if (e02Var != null && this.O0 != 0 && e02Var.getBackground() != null) {
                if (this.K0 == Integer.MAX_VALUE && !f1()) {
                    i2 = l8c.Fl;
                } else {
                    i2 = l8c.Je;
                }
                int M0 = M0(i2);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    l8c.G1(e02Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        M();
        ut3 ut3Var = this.m1;
        if (ut3Var != null) {
            ut3Var.P();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        j22 j22Var = this.c1;
        if (j22Var != null && (textPaint = j22Var.J) != null) {
            textPaint.setColor(j22Var.P.M0(l8c.A6));
        }
        h02 h02Var = this.j1;
        if (h02Var != null) {
            h02Var.e.setColor(l8c.v0(null, l8c.U6, false));
            h02Var.P = 0;
            t3d t3dVar = h02Var.T;
            if (t3dVar != null) {
                t3dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(l8c.j7));
            } else {
                numberTextView.setTextColor(M0(l8c.s6));
            }
        }
        M0(l8c.Nf);
        u02 u02Var = this.q0;
        if (u02Var != null) {
            u02Var.d.setColor(l8c.v0(null, l8c.rj, false));
            io0 io0Var = u02Var.r;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            u02Var.invalidate();
        }
        n12 n12Var = this.z2;
        if (n12Var != null) {
            n12Var.d();
        }
        if (this.e1) {
            i = M0(l8c.Fl);
        } else {
            i = -1;
        }
        c02 c02Var = this.f1;
        if (c02Var != null && (!this.N8 || i != this.L8)) {
            this.N8 = true;
            this.L8 = i;
            c02Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int M02 = M0(l8c.c6);
        if (!this.O8 || M02 != this.M8) {
            this.O8 = true;
            this.M8 = M02;
            vz1 vz1Var = this.U0;
            if (vz1Var != null) {
                vz1Var.setBackground(l8c.d0(M02, 1, -1));
            }
            ImageView imageView = this.V0;
            if (imageView != null) {
                int M = cn.M(1.0f);
                int M2 = cn.M(3.0f);
                imageView.setBackground(l8c.U(cn.M(19.0f), M02, M, M2, M, M2));
            }
        }
    }

    public final void v(cqa cqaVar) {
        a22 a22Var = this.R3;
        if (a22Var != null) {
            cqaVar.H = a22Var.y0();
            cqaVar.J = this.R3.K();
        }
    }

    public final void v1() {
        int i;
        if (!N0() || !C()) {
            yx1 yx1Var = this.H3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(yx1Var)) {
                if (!cn.D && !cn.E && ((yx1Var == null || !yx1Var.isInBubbleMode()) && !this.b3)) {
                    i = 2;
                } else {
                    i = 0;
                }
                o2(i, 0, true, true);
                a22 a22Var = this.R3;
                if (a22Var != null) {
                    a22Var.J0();
                }
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.requestFocus();
                }
                cn.I3(this.I0);
                if (this.b3) {
                    this.d3 = true;
                } else if (!cn.D && !this.r3 && !cn.E) {
                    if (yx1Var == null || !yx1Var.isInBubbleMode()) {
                        this.c4 = true;
                        q12 q12Var = this.Y0;
                        if (q12Var != null) {
                            q12Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        g02 g02Var = this.j4;
                        cn.r(g02Var);
                        cn.h3(g02Var, 100L);
                    }
                }
            }
        }
    }

    public final void v2() {
        int i;
        if (this.I0 != null) {
            if (W0() && !this.p7) {
                i = 38;
            } else {
                i = 0;
            }
            int M = cn.M(1.5f + i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            l1a l1aVar = this.u2;
            if (l1aVar != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) l1aVar.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        tz1 tz1Var;
        float f3 = 0.0f;
        if (i == 0) {
            nbd nbdVar = this.V1;
            if (nbdVar != null) {
                nbdVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (tz1Var = this.i1) != null && tz1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - cn.M(44.0f));
                }
                this.f6 = f3;
                this.G2.setTranslationY(f3 + this.g6 + this.l9);
            }
            T();
            U();
        } else if (i == 1) {
            T();
            U();
        } else {
            int i2 = 0;
            if (i == 2) {
                ana anaVar = this.M0;
                anaVar.setAlpha(f);
                anaVar.setScaleX(cn.V1(0.5f, 1.0f, f));
                anaVar.setScaleY(cn.V1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                anaVar.setVisibility(i2);
            } else if (i == 3) {
                float V1 = cn.V1(1.0f, 0.79f, f);
                tz1 tz1Var2 = this.s2;
                tz1Var2.setScaleX(V1);
                tz1Var2.setScaleY(cn.V1(1.0f, 0.79f, f));
                float V12 = cn.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(cn.V1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                e02 e02Var = this.N0;
                if (e02Var != null) {
                    e02Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, fi7 fi7Var, fi7 fi7Var2, ct1 ct1Var) {
        yx1 yx1Var;
        int i;
        TLRPC.User a2;
        int i2 = 0;
        if (keyboardButtonProto != null && fi7Var2 != null && ((yx1Var = this.H3) == null || yx1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) p1c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            pna pnaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                cn.g(tL_inlineButtonTypeCopy.copy_text);
                d61.b0(yx1Var).i(xo6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    cqa b = cqa.b(tL_keyboardButton.text, this.I3, fi7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (yx1Var != null) {
                        pnaVar = yx1Var.e7();
                    }
                    b.K = pnaVar;
                    b.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    eqa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (m31.A(tL_inlineButtonTypeUrl.url)) {
                    m31.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, ct1Var);
                    return true;
                }
                el.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, ct1Var, null, this.N4);
                return true;
            } else if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                yx1Var.cc(2, fi7Var2);
                return true;
            } else if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) p1c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                yx1Var.ta();
                f71 f71Var = yx1Var.c2;
                if (f71Var != null) {
                    f71Var.e2 = false;
                    f71Var.E2.setVisibility(8);
                    f71Var.f1(false, bool);
                    return false;
                }
            } else if (p1c.b(keyboardButtonProto)) {
                TLRPC.Message message = fi7Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                o12 o12Var = new o12(this, fi7Var2, j2, keyboardButtonProto, fi7Var, pq7.v1(this.U).a2(Long.valueOf(j)));
                if (!nnf.b(this.U, j2) && !pq7.v1(this.U).Y3.contains(Long.valueOf(j2))) {
                    el.n(yx1Var, pq7.v1(this.U).a2(Long.valueOf(this.I3)), new ij2(this, o12Var, j2, (byte) 16), null);
                    return true;
                }
                o12Var.run();
                return true;
            } else if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = xo6.M0(2131744976, "ShareYouLocationTitle");
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131744978, "ShareYouLocationInfo");
                alertDialog$Builder.j(xo6.M0(2131747393, "OK"), new eg(this, fi7Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                yx1Var.showDialog(efVar);
                return true;
            } else if (!p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!yx1Var.bb(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = fi7Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User a22 = pq7.v1(this.V.a).a2(Long.valueOf(j3));
                            if (a22 != null) {
                                setFieldText("@" + uwc.p(a22) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle k = rl4.k(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                k.putBoolean("allowGroups", false);
                                k.putBoolean("allowMegagroups", false);
                                k.putBoolean("allowLegacyGroups", false);
                                k.putBoolean("allowUsers", false);
                                k.putBoolean("allowChannels", false);
                                k.putBoolean("allowBots", false);
                                ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i2);
                                    i2++;
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                                    if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                        k.putBoolean("allowUsers", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                        k.putBoolean("allowBots", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                        k.putBoolean("allowChannels", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                        k.putBoolean("allowLegacyGroups", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                        k.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            gq3 gq3Var = new gq3(k);
                            gq3Var.H2 = new eg(this, fi7Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            yx1Var.presentFragment(gq3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (pq7.v1(this.U).a2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        yx1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && fi7Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                a2 = getParentFragment().j();
                            } else {
                                a2 = pq7.v1(this.U).a2(Long.valueOf(this.I3));
                            }
                            TLRPC.User user = a2;
                            if (user != null) {
                                s53.e(getContext(), this.U, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new gx0(this, fi7Var2, tL_buttonTypeRequestPeer, user), this.N4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            ty1 ty1Var = new ty1(this, fi7Var2, tL_buttonTypeRequestPeer);
                            kw7 kw7Var = kw7.o2;
                            org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                            if (R == null || kw7.o2 != null) {
                                return false;
                            }
                            kw7 kw7Var2 = new kw7(R, i, bool2, bool3, ty1Var);
                            kw7Var2.show();
                            kw7.o2 = kw7Var2;
                            return false;
                        } else {
                            Bundle k2 = rl4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = fi7Var2.k;
                            if (message3 != null) {
                                TLRPC.Peer peer = message3.from_id;
                                if (peer instanceof TLRPC.TL_peerUser) {
                                    k2.putLong("requestPeerBotId", peer.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                k2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                            gq3 gq3Var2 = new gq3(k2);
                            gq3Var2.H2 = new ty1(this, fi7Var2, tL_buttonTypeRequestPeer);
                            yx1Var.presentFragment(gq3Var2);
                            return false;
                        }
                    } else {
                        tk4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                eqa.B(this.U).m0(true, fi7Var2, keyboardButtonProto, null, null, yx1Var);
                return true;
            }
        }
        return false;
    }

    public final void w1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.w1():void");
    }

    public final void w2() {
        tz1 tz1Var;
        boolean z;
        TL_agent.settings settingsVar;
        if (this.I0 != null && (tz1Var = this.q2) != null) {
            qc c = qc.c(this.U);
            long j = this.I3;
            if (j > 0 && c.f(j) && !c.e) {
                c.h();
            }
            int i = this.U;
            long j2 = this.I3;
            int i2 = yc.h;
            qc c2 = qc.c(i);
            boolean z2 = true;
            if (j2 > 0 && c2.f(j2) && (settingsVar = c2.d) != null && !TextUtils.isEmpty(settingsVar.active_provider)) {
                z = true;
            } else {
                z = false;
            }
            int i3 = 8;
            if (z && this.j7 == null) {
                yc ycVar = new yc(getContext(), this.U, this.H3, this.N4);
                this.j7 = ycVar;
                ycVar.setVisibility(8);
                tz1Var.addView(this.j7, mgf.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
            }
            yc ycVar2 = this.j7;
            if (ycVar2 != null) {
                if (ycVar2.getVisibility() != 0) {
                    z2 = false;
                }
                if (z2 != z) {
                    yc ycVar3 = this.j7;
                    if (z) {
                        i3 = 0;
                    }
                    ycVar3.setVisibility(i3);
                    gc gcVar = this.o7;
                    if (z) {
                        j2(false);
                        q2(false);
                        getViewTreeObserver().addOnPreDrawListener(gcVar);
                    } else {
                        getViewTreeObserver().removeOnPreDrawListener(gcVar);
                    }
                    G2(this.t7);
                    requestLayout();
                }
            }
            v2();
        }
    }

    public final void x(float f) {
        pn9 pn9Var;
        int i;
        this.X1 = f;
        pn9 pn9Var2 = this.l1;
        int i2 = 0;
        if (pn9Var2 != null) {
            pn9Var2.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = cn.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(cn.M(17.0f));
            this.l1.setPivotY(pn9Var.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-cn.M(20.0f)) * f);
            pn9 pn9Var3 = this.l1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            pn9Var3.setVisibility(i);
        }
        nbd nbdVar = this.V1;
        if (nbdVar != null) {
            nbdVar.setModeProgress(f);
            nbd nbdVar2 = this.V1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            nbdVar2.setVisibility(i2);
        }
    }

    public final void x0() {
        CharSequence textToUse;
        ji7 ji7Var;
        uk7 b;
        TLRPC.Chat chat;
        int i;
        uk7 b2;
        fi7 fi7Var = this.R2;
        if (fi7Var != null) {
            boolean D5 = fi7Var.D5();
            yx1 yx1Var = this.H3;
            if (D5 && !hh2.z(this.U, 24, fi7.E0(this.R2.k))) {
                if (yx1Var == null || (b2 = yx1Var.C5) == null) {
                    b2 = uk7.b(this.R2.k.suggested_post);
                }
                if (!ygb.R(this.U, b2.a)) {
                    if (yx1Var != null) {
                        yx1Var.Hc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cn.E3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!pq7.v1(this.U).R3() && pq7.v1(this.U).r4.w1.f() > this.h0) {
                    l2();
                    return;
                }
                return;
            }
            if (this.J2 != 0) {
                f2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    g2(false, true, false, true);
                    this.d4 = true;
                    cn.h3(new my1(this, (byte) 1), 200L);
                }
            }
            w02 w02Var = this.I0;
            if (w02Var == null) {
                textToUse = "";
            } else {
                textToUse = w02Var.getTextToUse();
            }
            fi7 fi7Var2 = this.R2;
            if (fi7Var2 == null || fi7Var2.D != 19) {
                textToUse = cn.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cn.E3(-3.0f, this.I0, null);
                    tz0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Z = x57.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                fi7 fi7Var3 = this.R2;
                fi7Var3.y1 = charSequenceArr[0];
                fi7Var3.z1 = Z;
                fi7Var3.A1 = this.Q3;
                if (yx1Var != null && (chat = yx1Var.e) != null && (((i = fi7Var3.D) == 0 || i == 19) && !hh2.m(chat))) {
                    fi7 fi7Var4 = this.R2;
                    fi7Var4.A1 = false;
                    TLRPC.Message message = fi7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (yx1Var != null && (ji7Var = yx1Var.B5) != null) {
                    if (yx1Var.c6 instanceof TLRPC.TL_webPagePending) {
                        fi7 fi7Var5 = this.R2;
                        fi7Var5.A1 = false;
                        int i2 = fi7Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            fi7Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = ji7Var.v;
                        fi7 fi7Var6 = this.R2;
                        if (webPage != null) {
                            fi7Var6.A1 = false;
                            TLRPC.Message message2 = fi7Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = yx1Var.B5.v;
                        } else {
                            fi7Var6.A1 = false;
                            int i3 = fi7Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = fi7Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.R2.k;
                    ji7 ji7Var2 = yx1Var.B5;
                    message4.invert_media = ji7Var2.r;
                    if (ji7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = ji7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    fi7 fi7Var7 = this.R2;
                    fi7Var7.A1 = false;
                    int i4 = fi7Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = fi7Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.R2.D5()) {
                    cqa a = cqa.a(fi7.E0(this.R2.k), this.R2.y1.toString());
                    if (yx1Var == null || (b = yx1Var.C5) == null) {
                        b = uk7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = km3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.C2();
                    fi7 fi7Var8 = this.R2;
                    a.r = fi7Var8;
                    a.D = fi7Var8;
                    boolean z2 = fi7Var8.I0() instanceof TLRPC.TL_document;
                    fi7 fi7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) fi7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = fi7Var9.k.media;
                        if (messageMedia3 != null && !(messageMedia3 instanceof TLRPC.TL_messageMediaEmpty)) {
                            TLRPC.Photo photo = messageMedia3.photo;
                            if (photo instanceof TLRPC.TL_photo) {
                                a.d = (TLRPC.TL_photo) photo;
                            } else {
                                a.c = messageMedia3;
                            }
                            a.b = a.a;
                            a.a = null;
                        }
                    }
                    eqa.B(this.U).q0(a);
                } else {
                    eqa B = eqa.B(this.U);
                    fi7 fi7Var10 = this.R2;
                    B.s(fi7Var10, null, null, null, null, null, null, null, false, fi7Var10.C2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        yx1 yx1Var;
        if (this.I0 != null && (yx1Var = this.H3) != null) {
            pq7.v1(this.U);
            boolean z = g41.a;
            ly9 ly9Var = new ly9(str);
            ly9Var.h = charSequence;
            ly9Var.n = charSequence2;
            ly9Var.setResourceProvider(this.N4);
            ly9Var.N = yx1Var;
            ly9Var.s = yx1Var.Y;
            ly9Var.w = yx1Var.e0;
            ly9Var.P = new my1(this, (byte) 20);
            ly9Var.O = new my1(this, (byte) 21);
            yx1Var.presentFragment(ly9Var);
        }
    }

    public final void x2() {
        boolean z;
        e02 e02Var = this.N0;
        if (e02Var != null) {
            if (sd.b(this.U, n()) != null) {
                z = true;
            } else {
                z = false;
            }
            qd qdVar = this.A6;
            if (qdVar == null) {
                if (z) {
                    qdVar = new qd(e02Var);
                    this.A6 = qdVar;
                    e02Var.k0 = qdVar;
                    e02Var.m0 = this;
                } else {
                    return;
                }
            }
            if (qdVar.b != z) {
                qdVar.b = z;
                qdVar.d();
            }
            if (z) {
                E0();
            }
        }
    }

    public final AnimatorSet x3() {
        c02 c02Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (z && (c02Var = this.f1) != null) {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            c02Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(c02Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(c02Var, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(c02Var, property, 0.6f, 1.0f));
            animatorSet.addListener(new q01(c02Var, (byte) 13));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, property, 0.6f, 1.0f));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(m93.g);
        return animatorSet;
    }

    public boolean y() {
        return false;
    }

    public final void y0(Canvas canvas, boolean z) {
        if (!this.l6) {
            return;
        }
        int z2 = (int) rl4.z(1.0f, this.p6, l8c.c3.getIntrinsicHeight(), this.L2);
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
        }
        int intrinsicHeight = l8c.c3.getIntrinsicHeight() + z2;
        if (z) {
            l8c.c3.setAlpha((int) (this.p6 * 255.0f));
            l8c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
            l8c.c3.draw(canvas);
        }
        int M0 = M0(l8c.De);
        Paint paint = this.o6;
        paint.setColor(M0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void y1() {
        my1 my1Var = new my1(this, (byte) 4);
        if (!nnf.b(this.U, this.I3) && !pq7.v1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            el.n(this.H3, pq7.v1(this.U).a2(Long.valueOf(this.I3)), new dl1(this, my1Var, (byte) 25), new my1(this, (byte) 5));
            return;
        }
        my1Var.run();
    }

    public final void y2() {
        float f;
        xz1 xz1Var = this.j2;
        if (xz1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        e02 e02Var = this.N0;
        if (e02Var != null) {
            f = e02Var.getAlpha() * (-y50.d(56.0f, e02Var.l(), 0));
        } else {
            f = 0.0f;
        }
        xz1Var.setTranslationX(f2 + f);
    }

    public final void z() {
        if (this.Y0.getParent() == null) {
            wqd wqdVar = this.d9;
            ViewGroup viewGroup = this.f2;
            q12 q12Var = this.Y0;
            if (wqdVar == null) {
                viewGroup.addView(q12Var);
            } else {
                viewGroup.addView(q12Var, mgf.c(-1.0f, -1));
            }
        }
    }

    public final boolean z0(Canvas canvas, cyc cycVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) cycVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) cycVar.run()).booleanValue();
        canvas.save();
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (i > 0) {
            RectF rectF = cn.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - cn.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.L2 + cn.M(13.0f));
            matrix.reset();
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRect(rectF, paint);
        } else {
            f = 0.0f;
            f2 = 5.0f;
            f3 = 255.0f;
            f4 = 16.0f;
        }
        if (e2 > f) {
            RectF rectF2 = cn.P;
            rectF2.set(this.I0.getX() - cn.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - cn.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f) + 1.0f);
            matrix.reset();
            matrix.postScale(1.0f, rectF2.height() / f4);
            matrix.postRotate(180.0f);
            matrix.postTranslate(rectF2.left, rectF2.bottom);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (e2 * f3));
            canvas.drawRect(rectF2, paint);
        }
        canvas.restore();
        canvas.restore();
        return booleanValue;
    }

    public final boolean z1() {
        if (this.Z0 != null) {
            return true;
        }
        return false;
    }

    public final void z2() {
        float f;
        int i;
        y2();
        z8c z8cVar = this.h2;
        if (z8cVar != null) {
            z8cVar.setTranslationX(this.H + this.y + this.X8);
            if (SystemClock.uptimeMillis() < this.W8) {
                f = 0.0f;
            } else {
                f = this.I * this.J;
            }
            z8cVar.setAlpha(f);
            if (z8cVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            z8cVar.setVisibility(i);
            xz1 xz1Var = this.j2;
            if (xz1Var != null && this.n6) {
                xz1Var.setAlpha(this.n2 * this.J);
            }
        }
        f02 f02Var = this.B2;
        if (f02Var != null) {
            f02Var.setTranslationX(f02Var.a);
        }
    }

    @Override
    public t04 getEditField() {
        return this.I0;
    }

    @Override
    public yx1 getParentFragment() {
        return this.H3;
    }

    public void d1() {
    }

    public void H0(Menu menu) {
    }

    public void l1(float f) {
    }

    public void n1(int i, int i2) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
