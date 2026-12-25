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
public class ChatActivityEnterView extends FrameLayout implements r28, i5b, gnb, ayb, fg4, w6c {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final k93 z9 = new k93(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public ho0 A5;
    public qd A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public d02 B2;
    public boolean B3;
    public final g B4;
    public final ntf B5;
    public ju3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public vz1 C2;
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
    public a12 D5;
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
    public e02 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public vi9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final b02 H2;
    public final wx1 H3;
    public Drawable H4;
    public vi9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public u02 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ss5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final f22 J0;
    public k93 J1;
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
    public ky1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public gz1 L0;
    public boolean L1;
    public int L2;
    public qh7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final ama M0;
    public boolean M1;
    public pr9 M2;
    public qh7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final c02 N0;
    public jo0 N1;
    public Editable N2;
    public lx1 N3;
    public final z6c N4;
    public float N5;
    public wt3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public TLRPC.UserFull O;
    public int O0;
    public ho0 O1;
    public boolean O2;
    public qh7 O3;
    public final boolean O4;
    public ceb O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ss5 P;
    public qj7 P0;
    public ho0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final e02 P4;
    public float P5;
    public bad P6;
    public ValueAnimator P7;
    public g10 P8;
    public ss5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final qz1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public d76 Q8;
    public ss5 R;
    public p02 R0;
    public float R1;
    public qh7 R2;
    public y12 R3;
    public final qz1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public r12 S3;
    public final qz1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final qz1 T4;
    public float T5;
    public boolean T6;
    public l0d T7;
    public int T8;
    public int U;
    public final tz1 U0;
    public final int[] U1;
    public t12 U2;
    public String U3;
    public final qz1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public k5 V;
    public final ImageView V0;
    public dad V1;
    public TLRPC.ChatFull V2;
    public qh7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public ho0 V7;
    public jv6 V8;
    public boolean W;
    public vz1 W0;
    public boolean W1;
    public boolean W2;
    public bzc W3;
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
    public o12 Y0;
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
    public final ky1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public qh7 a4;
    public float a5;
    public boolean a6;
    public final e02 a7;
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
    public gz1 c0;
    public h22 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final io c9;
    public LinearLayout d;
    public bl1 d0;
    public final a d1;
    public d22 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public vi9 d7;
    public final int[] d8;
    public npd d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final j5b e2;
    public qh7 e3;
    public boolean e4;
    public float e5;
    public final ky1 e6;
    public final float[] e7;
    public Drawable e8;
    public z22 e9;
    public String f;
    public NumberTextView f0;
    public final a02 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final gg4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final ep0 g9;
    public float h;
    public int h0;
    public b6 h1;
    public final r7c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final ep0 h9;
    public c93 i0;
    public rz1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public gz1 i7;
    public ValueAnimator i8;
    public final ep0 i9;
    public Runnable j0;
    public f02 j1;
    public final vz1 j2;
    public AnimatorSet j3;
    public final e02 j4;
    public boolean j5;
    public float j6;
    public yc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public yi9 k1;
    public final ud k2;
    public AnimatorSet k3;
    public final bi0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public pm9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final q02 l4;
    public boolean l5;
    public boolean l6;
    public final ky1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public st3 m1;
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
    public by1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public cs0 p0;
    public boolean p1;
    public vz1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public s02 q0;
    public boolean q1;
    public final rz1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public bs0 r0;
    public boolean r1;
    public final rz1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final ky1 r6;
    public final nr2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final rz1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public qpa t0;
    public final gz1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public vi9 t8;
    public k02 u0;
    public u9d u1;
    public k0a u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public ky1 v0;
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
    public c02 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public ky1 y0;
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
    public l12 z2;
    public boolean z3;
    public boolean z4;
    public ho0 z5;
    public w65 z6;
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
        public final gn0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final gn0 n;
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
            gn0 gn0Var = new gn0(11, 360928);
            this.h = gn0Var;
            gn0 gn0Var2 = new gn0(12, 360928);
            this.n = gn0Var2;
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
            b3d.l(this, mVar);
            gn0Var.a = cn.M(47.0f);
            gn0Var.b = cn.M(55.0f);
            gn0Var.b();
            gn0Var2.a = cn.M(47.0f);
            gn0Var2.b = cn.M(55.0f);
            gn0Var2.b();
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
                return bxb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return bs1.f(i, i, i, 1.0f);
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
            z6c z6cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231517).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = d7c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(this, mutate, i, z6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231525).mutate();
            chatActivityEnterView.H4 = mutate2;
            f8c.x(this, mutate2, i, z6cVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232725).mutate();
            chatActivityEnterView.I4 = mutate3;
            f8c.x(this, mutate3, i, z6cVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231516).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = d7c.Fl;
            f8c.x(this, mutate4, i2, z6cVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231524).mutate();
            chatActivityEnterView.F4 = mutate5;
            f8c.x(this, mutate5, i2, z6cVar, mode);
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
            float B = bxb.B(k2, 0.09f, 1.0f, cn.V1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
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
            int f24 = mr2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.M0(d7c.Of), chatActivityEnterView.M0(d7c.Je));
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
                pm9 pm9Var = chatActivityEnterView.l1;
                pm9Var.T.set(rectF);
                pm9Var.U = -1.0f;
                pm9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.l1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                pm9 pm9Var2 = chatActivityEnterView.l1;
                pm9Var2.T.set(rectF2);
                pm9Var2.U = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                pm9Var2.invalidate();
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
                pm9 pm9Var3 = chatActivityEnterView.l1;
                pm9Var3.T.set(rectF2);
                pm9Var3.U = f12;
                pm9Var3.invalidate();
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
            int i = d7c.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(mr2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(mr2.p(chatActivityEnterView.M0(i), 76));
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
        public k3a M;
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
            hd9.o(textPaint2, cn.M(15.0f));
            int i = d7c.Fl;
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
            String M0 = uo6.M0(2131744840, null);
            this.d = M0;
            String M02 = uo6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = d7c.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = d7c.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(M02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            k3a g0 = d7c.g0(cn.M(60.0f), 0, mr2.p(chatActivityEnterView.M0(i2), 26));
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
            k3a k3aVar = this.M;
            if (k3aVar != null) {
                k3aVar.jumpToCurrentState();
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
                    if (cn.B(chatActivityEnterView.M0(d7c.X5)) < 0.5f && (lVar = chatActivityEnterView.G2) != null) {
                        M0 = lVar.s.getColor();
                    } else {
                        M0 = chatActivityEnterView.M0(d7c.Yf);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(M0);
                    boolean p3 = chatActivityEnterView.p3();
                    float alpha = Color.alpha(M0);
                    float f12 = this.n;
                    if (p3) {
                        f = Utilities.i(1.0f - (f12 / 0.4f), 1.0f, 0.0f);
                    } else {
                        f = 1.0f - f12;
                    }
                    textPaint.setAlpha((int) (alpha * f * this.r));
                    float f13 = this.s;
                    float f14 = this.n;
                    if (p3) {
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
                        boolean p32 = chatActivityEnterView.p3();
                        float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                        if (p32) {
                            float min = Math.min(0.0f, translationX);
                            float M6 = cn.M(110.0f);
                            float f18 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                            float f19 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f18;
                            textPaint.setAlpha((int) (textPaint.getAlpha() * bs1.v(f18, cn.M(140.0f), 1.0f, 0.0f)));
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
                        if (!p32) {
                            h22 h22Var = chatActivityEnterView.c1;
                            if (h22Var == null) {
                                leftProperty = 0.0f;
                            } else {
                                leftProperty = h22Var.getLeftProperty();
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
                        y12 y12Var = chatActivityEnterView.R3;
                        if (chatActivityEnterView.S) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        y12Var.v1(5, 0, i, chatActivityEnterView.G8, 0L, true);
                        c02 c02Var = chatActivityEnterView.N0;
                        chatActivityEnterView.G8 = 0L;
                        c02Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.R3.u0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.V3 = null;
                    chatActivityEnterView.W3 = null;
                    chatActivityEnterView.a2 = 0L;
                    chatActivityEnterView.x3 = false;
                    i57 e0 = i57.e0(chatActivityEnterView.U);
                    long j2 = chatActivityEnterView.I3;
                    wx1 wx1Var = chatActivityEnterView.H3;
                    if (wx1Var != null && wx1Var.B4) {
                        j = wx1Var.c();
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

    public ChatActivityEnterView(Activity activity, j5b j5bVar, wx1 wx1Var, boolean z, z6c z6cVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        y12 y12Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        this.N = true;
        int i5 = yuc.w0;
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
        this.t1 = new gz1(this, (byte) 1);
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
        this.j4 = new e02(this, (byte) 0);
        this.k4 = new bi0(this);
        this.l4 = new q02(Integer.class, "translationY", (byte) 0);
        this.m4 = new Property(Float.class, "scale");
        this.n4 = new Property(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new rp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new e02(this, (byte) 3);
        this.Q4 = new qz1(this, (byte) 4);
        this.R4 = new qz1(this, (byte) 0);
        this.S4 = new qz1(this, (byte) 1);
        this.T4 = new qz1(this, (byte) 2);
        this.U4 = new qz1(this, (byte) 3);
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
        this.B5 = new ntf((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new ky1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new ky1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new ky1(this, (byte) 15);
        this.a7 = new e02(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new ky1(this, (byte) 23);
        k93 k93Var = k93.h;
        this.m7 = new io(this, 0L, 280L, k93Var);
        this.n7 = new io(this, 0L, 280L, k93Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new nr2[1];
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
        this.b9 = new io(this, 0L, 280L, k93Var);
        this.c9 = new io(this, 0L, 280L, k93Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        k93 k93Var2 = ff2.V;
        this.f9 = new gg4(0, this, k93Var2, 250L);
        this.g9 = new ep0(1, this, k93Var2, 250L, false);
        this.h9 = new ep0(2, this, k93Var, 320L, false);
        this.i9 = new ep0(3, this, k93Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = z6cVar;
        this.O4 = z;
        if (z && !cn.E && (wx1Var == null || !wx1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a3 = z2;
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(d7c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        v28.f(this.U).b(this, v28.n2);
        v28.f(this.U).b(this, v28.q2);
        v28.f(this.U).b(this, v28.r2);
        v28.f(this.U).b(this, v28.o2);
        v28.f(this.U).b(this, v28.d6);
        v28.f(this.U).b(this, v28.g4);
        v28.f(this.U).b(this, v28.p2);
        v28.f(this.U).b(this, v28.m2);
        v28.f(this.U).b(this, v28.s);
        v28.f(this.U).b(this, v28.t2);
        v28.f(this.U).b(this, v28.v2);
        v28.f(this.U).b(this, v28.g2);
        v28.f(this.U).b(this, v28.B0);
        v28.f(this.U).b(this, v28.K);
        v28.f(this.U).b(this, v28.p1);
        v28.f(this.U).b(this, v28.u2);
        v28.f(this.U).b(this, v28.U2);
        v28.f(this.U).b(this, v28.b3);
        v28.f(this.U).b(this, v28.o5);
        v28.f(this.U).b(this, v28.W3);
        v28.e().b(this, v28.r4);
        this.G3 = activity;
        this.H3 = wx1Var;
        if (wx1Var != null) {
            this.y3 = wx1Var.getClassGuid();
        }
        this.e2 = j5bVar;
        this.f2 = j5bVar;
        j5bVar.setDelegate(this);
        this.t3 = cq7.g1().getBoolean("send_by_enter", false);
        rz1 rz1Var = new rz1(this, activity, (byte) 0);
        this.r2 = rz1Var;
        rz1Var.setClipChildren(false);
        rz1Var.setClipToPadding(false);
        rz1Var.setPadding(0, cn.M(1.0f), 0, 0);
        addView(rz1Var, eff.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        rz1 rz1Var2 = new rz1(this, activity, (byte) 1);
        this.q2 = rz1Var2;
        rz1Var2.setClipChildren(false);
        rz1Var.addView(rz1Var2, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        tz1 tz1Var = new tz1(this, activity);
        this.U0 = tz1Var;
        tz1Var.setContentDescription(uo6.M0(2131754880, null));
        tz1Var.setFocusable(true);
        int M = cn.M(7.5f);
        tz1Var.setPadding(M, M, M, M);
        int i6 = d7c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(tz1Var, i6, z6cVar, mode);
        int i7 = d7c.c6;
        int M0 = M0(i7);
        int M2 = cn.M(1.0f);
        int M3 = cn.M(3.0f);
        tz1Var.setBackground(d7c.U(cn.M(19.0f), M0, M2, M3, M2, M3));
        tz1Var.setOnClickListener(new sy1(this, (byte) 3));
        rz1Var2.addView(tz1Var, eff.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231798);
        f8c.s(imageView, i6, z6cVar, mode);
        int M02 = M0(i7);
        int M4 = cn.M(1.0f);
        int M5 = cn.M(3.0f);
        imageView.setBackground(d7c.U(cn.M(19.0f), M02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(uo6.M0(2131753991, null));
        imageView.setOnClickListener(new te1(this, z6cVar, (byte) 10));
        rz1Var2.addView(imageView, eff.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (wx1Var != null) {
                i2 = wx1Var.k4;
            } else {
                i2 = -1;
            }
            r7c r7cVar = new r7c((byte) 3, activity, this);
            this.h2 = r7cVar;
            r7cVar.setOrientation(0);
            r7cVar.setEnabled(false);
            r7cVar.setClipChildren(false);
            rz1Var2.addView(r7cVar, eff.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i2 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                c93 c93Var = new c93(activity, 2131231519);
                this.i0 = c93Var;
                imageView2.setImageDrawable(c93Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i3 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i3 = 2131754903;
                }
                imageView2.setContentDescription(uo6.M0(i3, str));
                f8c.s(imageView2, i6, z6cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                k3a d0 = d7c.d0(M0(i7), 1, -1);
                b8c M6 = f8c.M(i7);
                imageView2.setBackground(d0);
                f8c.j(imageView2, d0, null, M6, z6cVar);
                if (this.Z2 && ((y12Var = this.R3) == null || !y12Var.Z())) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                imageView2.setVisibility(i4);
                r7cVar.addView(imageView2, eff.o(44, 44));
                imageView2.setOnClickListener(new uz1(this, wx1Var, activity));
            }
            vz1 vz1Var = new vz1(this, activity, (byte) 0);
            this.j2 = vz1Var;
            vz1Var.setScaleType(scaleType);
            f8c.s(vz1Var, i6, z6cVar, PorterDuff.Mode.MULTIPLY);
            vz1Var.setImageResource(2131232201);
            k3a d02 = d7c.d0(M0(i7), 1, -1);
            b8c M7 = f8c.M(i7);
            vz1Var.setBackground(d02);
            f8c.j(vz1Var, d02, null, M7, z6cVar);
            rz1Var2.addView(vz1Var, eff.e(44, 44, 85));
            vz1Var.setOnClickListener(new sy1(this, (byte) 4));
            vz1Var.setContentDescription(uo6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        ud udVar = new ud(activity);
        this.k2 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView3, i6, z6cVar, mode2);
        k3a d03 = d7c.d0(M0(i7), 1, cn.M(16.0f));
        b8c M8 = f8c.M(i7);
        imageView3.setBackground(d03);
        f8c.j(imageView3, d03, null, M8, z6cVar);
        rz1Var.addView(imageView3, eff.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView3);
        imageView3.setOnClickListener(new sy1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(2131231566);
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i6, z6cVar, mode2);
        k3a d04 = d7c.d0(M0(i7), 1, cn.M(16.0f));
        b8c M9 = f8c.M(i7);
        imageView4.setBackground(d04);
        f8c.j(imageView4, d04, null, M9, z6cVar);
        rz1Var.addView(imageView4, eff.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(uo6.M0(2131753986, null));
        slf.a(imageView4);
        imageView4.setOnClickListener(new sy1(this, (byte) 10));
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
        f8c.s(imageView5, d7c.Ql, z6cVar, mode);
        rz1Var.addView(imageView5, eff.e(44, 44, 85));
        rz1 rz1Var3 = new rz1(this, activity, (byte) 2);
        this.s2 = rz1Var3;
        rz1Var3.setClipChildren(false);
        rz1Var3.setClipToPadding(false);
        rz1Var.addView(rz1Var3, eff.e(100, 44, 85));
        a aVar = new a(this, activity, z6cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        rz1Var3.addView(aVar, eff.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231516).mutate();
        this.E4 = mutate;
        f8c.x(this, mutate, i6, z6cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231524).mutate();
        this.F4 = mutate2;
        f8c.x(this, mutate2, i6, z6cVar, mode2);
        a02 a02Var = new a02(this, activity);
        this.f1 = a02Var;
        a02Var.setImportantForAccessibility(2);
        int M10 = cn.M(10.0f);
        a02Var.setPadding(M10, M10, M10, M10);
        aVar.addView(a02Var, eff.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? go2Var = new go2();
        this.H2 = go2Var;
        imageView6.setImageDrawable(go2Var);
        imageView6.setContentDescription(uo6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        k3a d05 = d7c.d0(M0(i7), 1, -1);
        b8c M11 = f8c.M(i7);
        imageView6.setBackground(d05);
        f8c.j(imageView6, d05, null, M11, z6cVar);
        rz1Var3.addView(imageView6, eff.e(44, 44, 85));
        imageView6.setOnClickListener(new sy1(this, (byte) 12));
        if (d()) {
            i = 2131231521;
        } else {
            i = 2131232725;
        }
        c02 c02Var = new c02(this, activity, i, z6cVar);
        this.N0 = c02Var;
        c02Var.setVisibility(4);
        c02Var.setContentDescription(uo6.M0(2131745196, null));
        c02Var.setSoundEffectsEnabled(false);
        c02Var.setScaleX(0.1f);
        c02Var.setScaleY(0.1f);
        c02Var.setAlpha(0.0f);
        rz1Var3.addView(c02Var, eff.e(100, 44, 85));
        c02Var.setOnClickListener(new sy1(this, (byte) 16));
        c02Var.setOnLongClickListener(new qy1(this, (byte) 1));
        if (cn.E1()) {
            rz1Var3.setOnLongClickListener(new qy1(this, (byte) 1));
        }
        ama amaVar = new ama(activity, z6cVar);
        this.M0 = amaVar;
        amaVar.setVisibility(4);
        amaVar.setOnClickListener(new sy1(this, (byte) 19));
        rz1Var3.addView(amaVar, eff.e(44, 44, 85));
        f22 f22Var = new f22(activity);
        q4b q4bVar = (q4b) f22Var.c;
        this.J0 = f22Var;
        q4bVar.setTextSize(16);
        f22Var.invalidate();
        f22Var.setVisibility(4);
        f22Var.setSoundEffectsEnabled(false);
        f22Var.setScaleX(0.1f);
        f22Var.setScaleY(0.1f);
        f22Var.setAlpha(0.0f);
        f22Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        q4bVar.setGravity(21);
        f22Var.invalidate();
        q4bVar.setTextColor(M0(i6));
        f22Var.invalidate();
        rz1Var3.addView(f22Var, eff.e(74, 44, 85));
        f22Var.setOnClickListener(new sy1(this, (byte) 22));
        f22Var.setOnLongClickListener(new qy1(this, (byte) 0));
        SharedPreferences f1 = cq7.f1();
        this.p3 = f1.getInt("kbd_height", cn.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", cn.M(200.0f));
        d2(false, false);
        R(false);
        L();
        d0();
    }

    public static float A3(float f, float f2, float f3, float f4, float f5, float f6) {
        return bxb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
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

    public qh7 getThreadMessage() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.q4;
        }
        return null;
    }

    public int getThreadMessageId() {
        qh7 qh7Var;
        wx1 wx1Var = this.H3;
        if (wx1Var != null && (qh7Var = wx1Var.q4) != null) {
            return qh7Var.i1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.B4) {
            return this.I3 + "_" + wx1Var.c();
        }
        return String.valueOf(this.I3);
    }

    public static ValueAnimator j3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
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
                float d = j0d.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float k3(View view) {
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
        Collections.sort(arrayList, i57.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jx4.a(charSequence, false));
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
                            fsc fscVar = new fsc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fscVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            fsc fscVar2 = new fsc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fscVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            w5c w5cVar = new w5c(obj2, 0);
                            int i7 = messageEntity.offset;
                            i57.f(w5cVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                w5c w5cVar2 = new w5c(obj3, 0);
                                int i8 = messageEntity.offset;
                                i57.f(w5cVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                w5c w5cVar3 = new w5c(obj4, 0);
                                int i9 = messageEntity.offset;
                                i57.f(w5cVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                w5c w5cVar4 = new w5c(obj5, 0);
                                int i10 = messageEntity.offset;
                                i57.f(w5cVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                w5c w5cVar5 = new w5c(obj6, 0);
                                int i11 = messageEntity.offset;
                                i57.f(w5cVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                esc escVar = new esc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(escVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                jx4 jx4Var = new jx4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(jx4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                w5c w5cVar6 = new w5c(obj8, 0);
                                int i16 = messageEntity.offset;
                                i57.f(w5cVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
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
                    rk4.g(e, true);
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
                        li9.e(spannableStringBuilder, i21, i24, z4);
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
                li9.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = s24.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                rk4.g(e2, z);
            }
        }
        return m;
    }

    public void setHintGlass(ss5 ss5Var) {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            ss5Var.l(wx1Var.P, null);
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
        f22 f22Var = this.J0;
        f22Var.setVisibility(i);
        if (z) {
            if (f22Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = cn.M(f);
        } else {
            i2 = 0;
        }
        u02 u02Var = this.I0;
        if (u02Var != null && u02Var.getPaddingRight() != i2) {
            this.I0.setPadding(0, cn.M(9.0f), i2, cn.M(10.0f));
        }
    }

    public static int v3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float w3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int x3(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static float z3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return bxb.B(i, 2.0f, 3.0f, i * i);
    }

    public final boolean A(boolean z) {
        if (SystemClock.uptimeMillis() >= this.W8 && !z && this.T3 == null && !c1() && !s3()) {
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
        r7c r7cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(r7cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(r7cVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void B0(android.graphics.Canvas r20, defpackage.f02 r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B0(android.graphics.Canvas, f02):void");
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
        bi6 bi6Var;
        int K0;
        View m;
        float f;
        s02 s02Var = this.q0;
        if (s02Var != null) {
            int childCount = s02Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            j5b j5bVar = this.e2;
            if (i > 0) {
                int measuredHeight = (j5bVar.getMeasuredHeight() - i) - cn.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = y50.d(f, measuredHeight, 0);
            } else if (this.r0.c.size() > 4) {
                d = y50.d(162.8f, j5bVar.getMeasuredHeight(), 0);
            } else {
                d = y50.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, j5bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (bi6Var = (bi6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = bi6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cn.M(8.0f));
            }
        }
    }

    public final boolean C() {
        cs0 cs0Var = this.p0;
        if (cs0Var != null && cs0Var.w) {
            return true;
        }
        return false;
    }

    public final void C0(boolean z) {
        vz1 vz1Var = this.j2;
        if (vz1Var != null) {
            vz1Var.invalidate();
        }
        r7c r7cVar = this.h2;
        if (r7cVar != null && !this.Q2 && !this.x3 && !s3() && this.T3 == null) {
            u02 u02Var = this.I0;
            if (u02Var == null || u02Var.length() <= 0) {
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
                ofFloat.addUpdateListener(new oy1(this, (byte) 18));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(r7cVar, this.R4, 1.0f), ofFloat, B());
                if (vz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    if (z || vz1Var.getAlpha() < 0.05f) {
                        this.n2 = 0.0f;
                        vz1Var.setAlpha(0.0f);
                        vz1Var.setScaleX(0.88f);
                        vz1Var.setScaleY(0.88f);
                    }
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(vz1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(vz1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(vz1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(k93.h);
                animatorSet.start();
            }
        }
    }

    public final void C1(ss5 ss5Var) {
        Editable editable;
        int[] iArr;
        float f;
        c02 c02Var = this.N0;
        if (c02Var != null && getWidth() != 0) {
            u02 u02Var = this.I0;
            if (u02Var != null) {
                editable = u02Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.K6);
                boolean z = c02Var.getParent() instanceof View;
                int[] iArr2 = this.L6;
                if (z) {
                    ((View) c02Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = c02Var.getLeft() + iArr2[0];
                    iArr2[1] = c02Var.getTop() + iArr2[1];
                } else {
                    c02Var.getLocationInWindow(iArr2);
                }
                float width = c02Var.getWidth() / 2.0f;
                RectF rectF = this.M6;
                c02Var.d(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = c02Var.B0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - cn.M(5.0f);
                int max = Math.max(0, Math.min(cn.M(8.0f), (int) Math.floor((getWidth() - f3) - cn.M(28.0f))));
                if (ss5Var.getPaddingRight() != max) {
                    ss5Var.setPadding(cn.M(8.0f), 0, max, 0);
                }
                ss5Var.q(1.0f, -((getWidth() - max) - f3));
                float M2 = M - cn.M(200.0f);
                if (Math.abs(ss5Var.getTranslationY() - M2) > 0.5f) {
                    ss5Var.setTranslationY(M2);
                }
            } else if (ss5Var.c0) {
                ss5Var.f(true);
            }
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        cs0 cs0Var = this.p0;
        if (cs0Var != null) {
            cs0Var.setWebView(N0());
        }
        A2(z);
    }

    public final boolean D() {
        t12 E = E();
        if (!TextUtils.equals(E.a, this.U2.a) || !i57.N(this.U2.b, E.b)) {
            return true;
        }
        return false;
    }

    public final h12 D0(qh7 qh7Var, boolean z) {
        CharSequence textToUse;
        ?? qh7Var2 = new qh7(qh7Var.K1, qh7Var.k, true, true);
        if (z) {
            u02 u02Var = this.I0;
            if (u02Var == null) {
                textToUse = "";
            } else {
                textToUse = u02Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Z = i57.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            qh7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            qh7Var2.z = qh7.O5(s24.m(spannableStringBuilder, d7c.i2.getFontMetricsInt(), false, null, 0), Z, d7c.i2.getFontMetricsInt(), false);
        }
        return qh7Var2;
    }

    public final void D1() {
        boolean z;
        r7c r7cVar = this.h2;
        if (r7cVar != null) {
            if (this.I >= 0.05f && r7cVar.getVisibility() == 0 && r7cVar.getAlpha() >= 0.05f) {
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
                r7cVar.setPivotX(r7cVar.getWidth());
                r7cVar.setPivotY(r7cVar.getHeight() / 2.0f);
                r7cVar.setScaleX(0.88f);
                r7cVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        boolean z;
        u02 u02Var = this.I0;
        boolean z2 = false;
        if (u02Var != null && u02Var.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        j2(z);
        u02 u02Var2 = this.I0;
        if (u02Var2 != null && u02Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z2 = true;
        }
        q2(z2);
    }

    public final t12 E() {
        CharSequence textToUse;
        u02 u02Var = this.I0;
        if (u02Var == null) {
            textToUse = "";
        } else {
            textToUse = u02Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {cn.q1(textToUse)};
        ArrayList Z = i57.e0(this.U).Z(charSequenceArr, true, true);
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
            ju3 ju3Var = new ju3(this.I0);
            this.B6 = ju3Var;
            ju3Var.C = true;
            ju3Var.D = true;
            ju3Var.F = 0.0f;
            ju3Var.E = cn.M(5.0f);
            de2 I0 = I0();
            if (I0 != null) {
                if (this.N6 == null) {
                    this.N6 = new wt3();
                }
                if (I0.n == null) {
                    I0.n = new e31(this, I0, (byte) 20);
                }
            }
            int max = Math.max(this.I0.getWidth(), cn.q.x);
            ju3 ju3Var2 = this.B6;
            int M = cn.M(160.0f);
            ju3Var2.getClass();
            ceb cebVar = ju3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (cn.M(4.0f) + max) * M;
                int[] iArr = ju3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        ju3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(cn.M(24.0f), cn.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = ju3Var2.w;
                    int i2 = ju3Var2.x;
                    ju3Var2.w = 0;
                    ju3Var2.x = createBitmap.getHeight();
                    int f = ju3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = ju3Var2.i;
                        int i4 = i3 * 3;
                        cebVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    cebVar.b(canvas, 1.0f);
                    cebVar.a();
                    ju3Var2.k = 0;
                    ju3Var2.w = i;
                    ju3Var2.x = i2;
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
                s24.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            rk4.g(e, true);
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
        tz1 tz1Var = this.U0;
        tz1Var.setScaleX(this.r * this.h * f);
        tz1Var.setScaleY(this.r * this.h * f);
        tz1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final float F(boolean z) {
        float f;
        float f2;
        int i;
        ep0 ep0Var = this.g9;
        gg4 gg4Var = this.f9;
        if (z) {
            if (gg4Var.h) {
                f = gg4Var.g;
            } else {
                f = gg4Var.f;
            }
            f2 = ep0Var.f ? 1.0f : 0.0f;
        } else {
            f = gg4Var.f;
            f2 = ep0Var.e;
        }
        View view = this.y2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final st3 F0() {
        st3 st3Var = this.m1;
        if (st3Var == null) {
            st3 st3Var2 = new st3(getContext(), new e(this));
            this.m1 = st3Var2;
            return st3Var2;
        }
        return st3Var;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        a02 a02Var = this.f1;
        if (a02Var != null) {
            a02Var.setVisibility(0);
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
        qh7 qh7Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        u02 u02Var = this.I0;
        if (u02Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                u02Var.s(charSequence, z);
                u02 u02Var2 = this.I0;
                String str3 = this.f;
                j04 j04Var = u02Var2.y0;
                if (j04Var != null) {
                    if (!uo6.a0 && z) {
                        z6 = true;
                    }
                    j04Var.t(str3, z6, true);
                }
            } else if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(uo6.M0(2131746785, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new nr2(2131232258, 0), 1, 2, 0);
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
                R2();
                wx1 wx1Var = this.H3;
                if (wx1Var != null && wx1Var.k4 == 8 && wx1Var.m4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wx1Var != null) {
                    j = wx1Var.getMessagesController().Q1(wx1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (wx1Var != null) {
                    i = wx1Var.k4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.I0.setHintText(uo6.M0(2131742241, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(wx1Var.j4)) {
                        this.I0.setHintText(uo6.M0(2131752710, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(wx1Var.j4);
                    u02 u02Var3 = this.I0;
                    if (equalsIgnoreCase) {
                        u02Var3.setHintText(uo6.M0(2131752779, null));
                    } else {
                        u02Var3.setHintText(uo6.M0(2131752615, null));
                    }
                } else {
                    nr2[] nr2VarArr = this.r7;
                    if (z2) {
                        if (j > 0) {
                            a0 = eib.b1(uo6.a0(null, null, 2131743852, uo6.E((int) j, ','), nr2VarArr));
                        } else {
                            a0 = uo6.a0(null, null, 2131743853, new Object[0]);
                        }
                        this.I0.setHintText(a0);
                        nr2 nr2Var = nr2VarArr[0];
                        if (nr2Var != null) {
                            nr2Var.K = 0.9f;
                        }
                    } else if (this.T2 != null) {
                        this.I0.setHintText(uo6.M0(2131752649, null));
                    } else {
                        qh7 qh7Var2 = this.L3;
                        if (qh7Var2 != null && (replyMarkup2 = qh7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.I0.s(this.L3.k.reply_markup.placeholder, z);
                        } else if (this.R2 != null) {
                            u02 u02Var4 = this.I0;
                            if (this.S2) {
                                M0 = uo6.M0(2131752504, null);
                            } else {
                                M0 = uo6.M0(2131743377, null);
                            }
                            u02Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.I0.setHintText(eib.h1(false, uo6.a0(null, null, 2131743375, uo6.E((int) j, ',')), nr2VarArr));
                            nr2 nr2Var2 = nr2VarArr[0];
                            if (nr2Var2 != null) {
                                nr2Var2.K = 0.9f;
                            }
                        } else if (this.b1 && (qh7Var = this.e3) != null && (replyMarkup = qh7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.I0.s(this.e3.k.reply_markup.placeholder, z);
                        } else if (wx1Var != null && wx1Var.a8()) {
                            qh7 qh7Var3 = this.M3;
                            if (qh7Var3 != null && (tL_forumTopic = qh7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.I0.s(uo6.a0(null, null, 2131743374, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic g = cq7.w1(this.U).m4.g(wx1Var.e.id, 1L);
                            if (g != null && (str = g.title) != null) {
                                this.I0.s(uo6.a0(null, null, 2131743374, str), z);
                            } else {
                                this.I0.s(uo6.M0(2131743377, null), z);
                            }
                        } else {
                            if (im3.y(this.I3)) {
                                TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                                TLRPC.ChatFull P0 = cq7.w1(this.V.a).P0(-this.I3);
                                z4 = fh2.V(O0);
                                if (!z4 && fh2.M(O0, P0, false) == (-this.I3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.I0.setHintText(uo6.M0(2131745194, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User b2 = cq7.w1(this.V.a).b2(Long.valueOf(this.I3));
                            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && wx1Var != null && !wx1Var.B4) {
                                this.I0.setHintText(uo6.M0(2131745189, null));
                            } else if (wx1Var != null && wx1Var.r8() && !wx1Var.B4) {
                                if (wx1Var.q4 == null || !wx1Var.z4) {
                                    z5 = false;
                                }
                                u02 u02Var5 = this.I0;
                                if (z5) {
                                    u02Var5.setHintText(uo6.M0(2131751928, null));
                                } else {
                                    u02Var5.setHintText(uo6.M0(2131745825, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.Y2;
                                u02 u02Var6 = this.I0;
                                if (z7) {
                                    u02Var6.s(uo6.M0(2131752216, "ChannelSilentBroadcast"), z);
                                } else {
                                    u02Var6.s(uo6.M0(2131752383, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.I0.setHintText(uo6.M0(2131743377, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean G() {
        u02 u02Var;
        Editable text;
        wx1 wx1Var = this.H3;
        if (wx1Var != null && !wx1Var.B() && !this.n6) {
            st3 st3Var = this.m1;
            if (st3Var == null || !st3Var.q()) {
                if (this.v2) {
                    if (this.w2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.T3 == null && (u02Var = this.I0) != null && (text = u02Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final u9d G0() {
        u9d u9dVar = this.u1;
        if (u9dVar == null) {
            u9d u9dVar2 = new u9d(getContext(), new c(this));
            this.u1 = u9dVar2;
            return u9dVar2;
        }
        return u9dVar;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            cn.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            dad dadVar = this.V1;
            if (dadVar != null) {
                if (dadVar.c.hasFocus()) {
                    cn.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            x(0.0f);
            pm9 pm9Var = this.l1;
            if (pm9Var != null) {
                pm9Var.setVisibility(8);
            }
            yi9 yi9Var = this.k1;
            if (yi9Var != null) {
                yi9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            c02 c02Var = this.N0;
            if (c02Var != null) {
                cn.r(this.e6);
                c02Var.setIconDimmed(false);
            }
        }
    }

    public final void G2(int i) {
        ImageView imageView;
        d02 d02Var;
        int M;
        d02 d02Var2;
        vz1 vz1Var;
        st3 st3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.t7 = i;
        if (this.I0 != null) {
            qh7 qh7Var = this.R2;
            if (qh7Var == null || qh7Var.D5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                c02 c02Var = this.N0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.o9) {
                    if (!this.p5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, c02Var.l() - cn.M(44.0f)) + cn.M(f);
                } else if ((i != 1 && i != 2) || (this.o1 && (st3Var = this.m1) != null && st3Var.r())) {
                    d02 d02Var3 = this.B2;
                    if (d02Var3 != null && d02Var3.getTag() != null) {
                        layoutParams.rightMargin = cn.M(50.0f);
                    } else {
                        layoutParams.rightMargin = cn.M(2.0f);
                    }
                } else {
                    vz1 vz1Var2 = this.p2;
                    if (vz1Var2 != null && vz1Var2.getVisibility() == 0 && (d02Var2 = this.B2) != null && d02Var2.getVisibility() == 0 && (vz1Var = this.j2) != null && vz1Var.getVisibility() == 0) {
                        M = cn.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        vz1 vz1Var3 = this.p2;
                        if ((vz1Var3 != null && vz1Var3.getVisibility() == 0) || (((imageView = this.A2) != null && imageView.getVisibility() == 0) || ((d02Var = this.B2) != null && d02Var.getTag() != null))) {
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
                    u02 u02Var = this.I0;
                    if (u02Var == null) {
                        view = null;
                    } else {
                        view = (View) u02Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.d1) != null && aVar.getWidth() != 0) {
                        rz1 rz1Var = this.s2;
                        if (rz1Var != null && rz1Var.getWidth() > 0 && view.getParent() == rz1Var.getParent() && aVar.getParent() == rz1Var) {
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + rz1Var.getLeft())) - cn.O(41.0f)) - cn.M(8.0f))));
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
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, c02Var.l() - cn.M(44.0f)));
                    c02 c02Var2 = this.x2;
                    if (c02Var2 != null && c02Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cn.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                rz1 rz1Var2 = this.i1;
                if (rz1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rz1Var2.getLayoutParams();
                    if (this.R2 == null) {
                        i3 = y50.d(44.0f, c02Var.l(), 0);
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
        P2(true);
    }

    public final void H1() {
        long j;
        int i;
        if (this.G7 && this.H7) {
            l3();
            this.x8 = SystemClock.uptimeMillis();
        }
        h3(true);
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            y12 y12Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            y12Var.v1(2, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var != null && qh7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (e41.a) {
                hd9.r(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        i57 e0 = i57.e0(this.U);
        long j2 = this.I3;
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.B4) {
            j = wx1Var.c();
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
            y12 y12Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            y12Var.v1(5, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.u0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final de2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof de2) {
                return (de2) parent;
            }
        }
        return null;
    }

    public final void I1(TL_iv.RichMessage richMessage) {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            i57.e0(this.U).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void I2() {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        vz1 vz1Var;
        wx1 wx1Var;
        if (this.P == null && (vz1Var = this.C2) != null && vz1Var.getRight() != 0 && (wx1Var = this.H3) != null && km0.d(wx1Var.y8)) {
            SharedPreferences sharedPreferences = cq7.w1(this.U).d4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wx1Var.a(), true)) {
                SharedPreferences.Editor edit = cq7.w1(this.U).d4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wx1Var.a(), false).apply();
                ss5 ss5Var = new ss5(getContext(), 3);
                this.P = ss5Var;
                ss5Var.s(13.0f);
                setHintGlass(this.P);
                this.P.r(true);
                N1();
                this.P.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                this.P.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
                addView(this.P, eff.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ss5 ss5Var2 = this.P;
                ss5Var2.u0 = new ky1(this, (byte) 0);
                ss5Var2.d = 8000L;
                ss5Var2.y();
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
        s24.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        co[] coVarArr = (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class);
        if (coVarArr != null) {
            for (co coVar : coVarArr) {
                coVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rn.f());
            }
        }
        li9.c(spannableStringBuilder2);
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
        o12 o12Var;
        this.E0 = false;
        boolean z7 = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!fh2.v(chat) && (!fh2.s(chat) || !this.W2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.e1 = z5;
            this.b = fh2.t(chat);
            boolean q = fh2.q(chat);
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
            if (!this.E0 && (o12Var = this.Y0) != null) {
                o12Var.J(-this.I3, !this.D0, !this.b);
            }
            this.B0 = fh2.s(chat);
            this.C0 = fh2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            if (chat != null) {
                if (!fh2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.n1 = z;
            if (chat != null && fh2.s(chat) && this.W2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r1 = z2;
        }
        if (this.n1 && this.D0 && !this.o9 && b6f.a(getContext())) {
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
            if (!hu3.h()) {
                hu3.k();
            }
        }
        if (this.e1) {
            f2 = 0.5f;
        }
        a aVar = this.d1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.e1) {
            i = M0(d7c.Fl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        a02 a02Var = this.f1;
        a02Var.setColorFilter(porterDuffColorFilter);
        a02Var.invalidate();
        F2(false);
        boolean z8 = this.g1;
        if (!this.B0 && z8) {
            z8 = false;
        }
        if (this.o1 && this.r1) {
            z8 = cq7.g1().getBoolean("currentModeVideo", false);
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
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.e(l0());
        }
        a02Var.invalidate();
    }

    public final void K() {
        boolean z;
        u02 u02Var = this.I0;
        if ((u02Var == null || TextUtils.isEmpty(u02Var.getText())) && !this.r3 && !this.c4 && !Z0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Y();
        }
        cs0 cs0Var = this.p0;
        if (cs0Var != null) {
            boolean z2 = cs0Var.f;
            if (z2 != z) {
                cs0Var.f = z;
                cs0Var.requestLayout();
                cs0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                tz1 tz1Var = this.U0;
                Float valueOf = Float.valueOf(tz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tz1Var, valueOf);
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    hashMap.put(u02Var2, Float.valueOf(u02Var2.getX()));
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
        k22 k22Var;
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
        h22 h22Var;
        h22 h22Var2;
        int i10;
        boolean z5;
        float f4;
        k22 k22Var2;
        float f5;
        float f6;
        float f7;
        ?? r143;
        int i11;
        long j8;
        long j9;
        float f8;
        float f9;
        k22 k22Var3;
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
        k22 k22Var4;
        float f11;
        k22 k22Var5;
        int i14;
        ?? r5;
        int i15;
        ?? r8;
        float f12;
        float f13;
        int i16;
        long j13;
        k22 k22Var6 = k22.a;
        k22 k22Var7 = k22.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            i3();
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i == 0 && this.G7 && this.H7) {
                U2(false);
                i3 = 4;
                i4 = 1;
                i2 = 2;
                r14 = 0;
                a3(0.0f, 0L, 160L);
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
                        a3(0.0f, 640L, 120L);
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
            h3(z);
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        t3(i);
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
                i57 e0 = i57.e0(this.U);
                long j14 = this.I3;
                wx1 wx1Var = this.H3;
                if (wx1Var != null && wx1Var.B4) {
                    j13 = wx1Var.c();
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
                rk4.f(e);
            }
            cn.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.u0(r14);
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
            d22 d22Var = this.d2;
            if (d22Var != null) {
                d22Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            h22 h22Var3 = this.c1;
            if (l0()) {
                i15 = i3;
            } else {
                i15 = r14;
            }
            h22Var3.setVisibility(i15);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                if (l0()) {
                    i16 = i3;
                } else {
                    i16 = r14;
                }
                slideTextView.setVisibility(i16);
            }
            d22 d22Var2 = this.d2;
            if (d22Var2 != null) {
                d22Var2.e(l0());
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
            tz1 tz1Var = this.U0;
            qz1 qz1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tz1Var, qz1Var, fArr);
            tz1 tz1Var2 = this.U0;
            qz1 qz1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tz1Var2, qz1Var2, fArr2);
            d22 d22Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d22Var3, property4, fArr3);
            d22 d22Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d22Var4, property3, fArr4);
            h22 h22Var4 = this.c1;
            boolean z11 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z11 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h22Var4, property, fArr5);
            h22 h22Var5 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(h22Var5, property2, fArr6);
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
            cs0 cs0Var = this.p0;
            if (cs0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(cs0Var, property4, fArr11);
                cs0 cs0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(cs0Var2, property3, fArr12);
                cs0 cs0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(cs0Var3, property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z11 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            u02 u02Var = this.I0;
            if (l0()) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            float[] fArr14 = new float[i4];
            fArr14[z11 ? 1 : 0] = f13;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(u02Var, property2, fArr14);
            rz1 rz1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(rz1Var, property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z11 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                u02 u02Var2 = this.I0;
                qz1 qz1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z11 ? 1 : 0] = cn.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(u02Var2, qz1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z11 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                pm9 pm9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(pm9Var, property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z11 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                yi9 yi9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(yi9Var, property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z11 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                yi9 yi9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(yi9Var2, property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z11 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                yi9 yi9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(yi9Var3, property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z11 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean p3 = p3();
                f02 f02Var = this.j1;
                if (p3) {
                    f02Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(k93.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z11 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(f02Var, property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z11 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(cn.M(30.0f));
                d02 d02Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(d02Var, property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z11 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                qz1 qz1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z11 ? 1 : 0] = cn.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(r7cVar, qz1Var4, fArr23);
                r7c r7cVar2 = this.h2;
                qz1 qz1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(r7cVar2, qz1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z11 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                vz1 vz1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(vz1Var, property2, fArr25);
                vz1 vz1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(vz1Var2, property3, fArr26);
                vz1 vz1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(vz1Var3, property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z11 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            z22 z22Var = this.e9;
            if (z22Var != null) {
                z22Var.e(z11 ? 1 : 0, z11, i4);
            }
            if (r5 != false && p3()) {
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
                    rk4.f(e2);
                }
            }
            cn.O3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().U4(this.I3, getThreadMessageId());
            this.o3 = false;
            o12 o12Var = this.Y0;
            if (o12Var != null) {
                o12Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                a02 a02Var = this.f1;
                if (a02Var != null) {
                    a02Var.setScaleX(1.0f);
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
            u02 u02Var3 = this.I0;
            if (u02Var3 != null) {
                u02Var3.setVisibility(0);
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
                        pm9 pm9Var2 = this.l1;
                        if (pm9Var2 != null) {
                            pm9Var2.setVisibility(8);
                        }
                        rz1 rz1Var2 = this.i1;
                        if (rz1Var2 != null) {
                            rz1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        yi9 yi9Var4 = this.k1;
                        if (yi9Var4 != null) {
                            yi9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f10 = 1.0f;
                    } else {
                        f02 f02Var2 = this.j1;
                        if (f02Var2 != null) {
                            f02Var2.setVisibility(8);
                            d1();
                        }
                        rz1 rz1Var3 = this.i1;
                        if (rz1Var3 != null) {
                            i12 = 0;
                            rz1Var3.setVisibility(0);
                            f10 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f10 = 1.0f;
                            i12 = 0;
                        }
                        pm9 pm9Var3 = this.l1;
                        if (pm9Var3 != null) {
                            pm9Var3.setVisibility(i12);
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
                    yi9 yi9Var5 = this.k1;
                    if (yi9Var5 != null) {
                        yi9Var5.setAlpha(0.0f);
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
                                float interpolation = k93.j.getInterpolation(Math.max(0.0f, ((f15 - 0.38f) - 0.25f) / 0.37f));
                                pm9 pm9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                pm9Var4.setAlpha(interpolation);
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
                        a02 a02Var2 = this.f1;
                        if (a02Var2 != null) {
                            if (this.g1) {
                                k22Var5 = k22Var7;
                            } else {
                                k22Var5 = k22Var6;
                            }
                            a02Var2.j(k22Var5, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        cs0 cs0Var4 = this.p0;
                        if (cs0Var4 != null) {
                            cs0Var4.setAlpha(0.0f);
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
                        ofFloat28.addUpdateListener(new oy1(this, (byte) 15));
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
                        d22 d22Var5 = this.d2;
                        float[] fArr30 = new float[i4];
                        fArr30[0] = 0.0f;
                        ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(d22Var5, property4, fArr30);
                        d22 d22Var6 = this.d2;
                        float[] fArr31 = new float[i4];
                        fArr31[0] = 0.0f;
                        ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(d22Var6, property3, fArr31);
                        h22 h22Var6 = this.c1;
                        float[] fArr32 = new float[i4];
                        fArr32[0] = 0.0f;
                        ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(h22Var6, property2, fArr32);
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
                            if (p3() && this.g1) {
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
                            a02 a02Var3 = this.f1;
                            if (this.g1) {
                                k22Var4 = k22Var7;
                            } else {
                                k22Var4 = k22Var6;
                            }
                            a02Var3.j(k22Var4, true);
                        } else {
                            i13 = 1;
                        }
                        cs0 cs0Var5 = this.p0;
                        if (cs0Var5 != null) {
                            float[] fArr33 = new float[i13];
                            fArr33[0] = 0.0f;
                            ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(cs0Var5, property2, fArr33);
                            cs0 cs0Var6 = this.p0;
                            float[] fArr34 = new float[i13];
                            fArr34[0] = 0.0f;
                            ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(cs0Var6, property3, fArr34);
                            cs0 cs0Var7 = this.p0;
                            float[] fArr35 = new float[i13];
                            fArr35[0] = 0.0f;
                            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(cs0Var7, property4, fArr35);
                            Animator[] animatorArr20 = new Animator[3];
                            animatorArr20[0] = ofFloat40;
                            animatorArr20[i13] = ofFloat41;
                            animatorArr20[2] = ofFloat42;
                            animatorSet10.playTogether(animatorArr20);
                        }
                        animatorSet10.addListener(new pz1(this, (byte) 11));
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
                            if (p3()) {
                                j12 = 220;
                            } else {
                                j12 = 150;
                            }
                            animatorSet9.setDuration(j12);
                            if (!p3()) {
                                j16 = 430;
                            }
                            animatorSet9.setStartDelay(j16);
                        }
                        this.l3.playTogether(animatorSet10, ofFloat28, animatorSet9);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    }
                } else if (i != 2 && i != 5) {
                    a02 a02Var4 = this.f1;
                    if (a02Var4 != null) {
                        a02Var4.setVisibility(0);
                    }
                    AnimatorSet animatorSet11 = new AnimatorSet();
                    ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                    tz1 tz1Var3 = this.U0;
                    qz1 qz1Var6 = this.S4;
                    if (!this.E0) {
                        f14 = 1.0f;
                    }
                    animatorSet11.playTogether(ofFloat43, ObjectAnimator.ofFloat(tz1Var3, qz1Var6, f14), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                    l lVar4 = this.G2;
                    if (lVar4 != null) {
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(lVar4, property2, 0.0f));
                        this.G2.h();
                    }
                    cs0 cs0Var8 = this.p0;
                    if (cs0Var8 != null) {
                        f7 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(cs0Var8, property4, 1.0f), ObjectAnimator.ofFloat(this.p0, property3, 1.0f), ObjectAnimator.ofFloat(this.p0, property2, 1.0f));
                    } else {
                        f7 = 1.0f;
                    }
                    a02 a02Var5 = this.f1;
                    if (a02Var5 != null) {
                        a02Var5.setScaleX(f7);
                        this.f1.setScaleY(f7);
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f7));
                        a02 a02Var6 = this.f1;
                        if (this.g1) {
                            k22Var3 = k22Var7;
                        } else {
                            k22Var3 = k22Var6;
                        }
                        a02Var6.j(k22Var3, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        D1();
                        r7c r7cVar3 = this.h2;
                        qz1 qz1Var7 = this.R4;
                        if (!s3() && !this.X6) {
                            f9 = 1.0f;
                        } else {
                            f9 = 0.0f;
                        }
                        i11 = 1;
                        r143 = 0;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(r7cVar3, qz1Var7, f9), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet11.playTogether(B());
                        vz1 vz1Var4 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(vz1Var4, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    d02 d02Var2 = this.B2;
                    if (d02Var2 != null) {
                        if (this.X6) {
                            f8 = 0.0f;
                        } else {
                            f8 = 1.0f;
                        }
                        float[] fArr36 = new float[i11];
                        fArr36[r143] = f8;
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(d02Var2, property2, fArr36);
                        ValueAnimator p2 = p(0.0f);
                        Animator[] animatorArr21 = new Animator[2];
                        animatorArr21[r143] = ofFloat44;
                        animatorArr21[i11] = p2;
                        animatorSet11.playTogether(animatorArr21);
                    }
                    animatorSet11.setDuration(150L);
                    animatorSet11.setStartDelay(200L);
                    AnimatorSet animatorSet12 = new AnimatorSet();
                    h22 h22Var7 = this.c1;
                    float[] fArr37 = new float[i11];
                    fArr37[r143] = 0.0f;
                    ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(h22Var7, property2, fArr37);
                    h22 h22Var8 = this.c1;
                    float[] fArr38 = new float[i11];
                    fArr38[r143] = cn.M(40.0f);
                    ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(h22Var8, property, fArr38);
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
                    u02 u02Var4 = this.I0;
                    float[] fArr42 = new float[i11];
                    fArr42[r143] = 1.0f;
                    ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(u02Var4, property2, fArr42);
                    if (this.s == 1.0f) {
                        j9 = 150;
                    } else {
                        j9 = 450;
                    }
                    ofFloat50.setStartDelay(j9);
                    ofFloat50.setDuration(200L);
                    this.l3.playTogether(animatorSet11, animatorSet12, ofFloat50, ofFloat49);
                } else {
                    a02 a02Var7 = this.f1;
                    if (a02Var7 != null) {
                        a02Var7.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        cn.h3(new gz1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                        tz1 tz1Var4 = this.U0;
                        qz1 qz1Var8 = this.S4;
                        if (this.E0) {
                            f6 = 0.5f;
                        } else {
                            f6 = 1.0f;
                        }
                        i7 = 1;
                        animatorSet13.playTogether(ofFloat51, ObjectAnimator.ofFloat(tz1Var4, qz1Var8, f6), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f));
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
                        ofFloat52.setInterpolator(k93.g);
                        AnimatorSet animatorSet14 = this.l3;
                        Animator[] animatorArr23 = new Animator[i17];
                        animatorArr23[c2] = ofFloat52;
                        animatorSet14.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    cs0 cs0Var9 = this.p0;
                    if (cs0Var9 != null) {
                        float[] fArr44 = new float[i17];
                        fArr44[c2] = 1.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(cs0Var9, property4, fArr44);
                        cs0 cs0Var10 = this.p0;
                        float[] fArr45 = new float[i17];
                        fArr45[c2] = 1.0f;
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(cs0Var10, property3, fArr45);
                        cs0 cs0Var11 = this.p0;
                        float[] fArr46 = new float[i17];
                        fArr46[c2] = 1.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(cs0Var11, property2, fArr46);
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
                        h22 h22Var9 = this.c1;
                        float[] fArr48 = new float[i17];
                        fArr48[c2] = 0.0f;
                        ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(h22Var9, property2, fArr48);
                        h22 h22Var10 = this.c1;
                        float[] fArr49 = new float[i17];
                        fArr49[c2] = -cn.M(20.0f);
                        ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(h22Var10, property, fArr49);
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
                        vz1 vz1Var5 = this.j2;
                        if (vz1Var5 != null && vz1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        vz1 vz1Var6 = this.p2;
                        if (vz1Var6 != null && vz1Var6.getVisibility() == 0) {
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
                            r7c r7cVar4 = this.h2;
                            qz1 qz1Var9 = this.R4;
                            if (!s3() && !this.X6) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            i10 = 1;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(r7cVar4, qz1Var9, f5), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet13.playTogether(B());
                            vz1 vz1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(vz1Var7, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        z22 z22Var2 = this.e9;
                        boolean z12 = z5;
                        if (z22Var2 != null) {
                            z22Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        vz1 vz1Var8 = this.p2;
                        if (vz1Var8 != null) {
                            float[] fArr52 = new float[i10];
                            fArr52[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(vz1Var8, property3, fArr52);
                            vz1 vz1Var9 = this.p2;
                            float[] fArr53 = new float[i10];
                            fArr53[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(vz1Var9, property4, fArr53);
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
                            a02 a02Var8 = this.f1;
                            if (this.g1) {
                                k22Var2 = k22Var7;
                            } else {
                                k22Var2 = k22Var6;
                            }
                            a02Var8.j(k22Var2, i10);
                        }
                        d02 d02Var3 = this.B2;
                        if (d02Var3 != null) {
                            if (this.X6) {
                                f4 = 0.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            float[] fArr57 = new float[i10];
                            fArr57[0] = f4;
                            ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(d02Var3, property2, fArr57);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat66;
                            animatorArr31[i10] = p4;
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
                            r7c r7cVar5 = this.h2;
                            qz1 qz1Var10 = this.R4;
                            if (!s3() && !this.X6) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            r42 = true;
                            animatorSet16.playTogether(ofFloat67, ObjectAnimator.ofFloat(r7cVar5, qz1Var10, f3));
                            animatorSet16.playTogether(B());
                            vz1 vz1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet16.playTogether(ObjectAnimator.ofFloat(vz1Var10, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        z22 z22Var3 = this.e9;
                        boolean z13 = z4;
                        int i18 = r42;
                        if (z22Var3 != null) {
                            z22Var3.e(z13 ? 1 : 0, z13, i18);
                        }
                        d02 d02Var4 = this.B2;
                        if (d02Var4 != null) {
                            if (this.X6) {
                                f2 = 0.0f;
                            } else {
                                f2 = 1.0f;
                            }
                            float[] fArr58 = new float[i18];
                            fArr58[z13 ? 1 : 0] = f2;
                            ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(d02Var4, property2, fArr58);
                            ValueAnimator p5 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat68;
                            animatorArr32[i18] = p5;
                            animatorSet16.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet16.setDuration(150L);
                        animatorSet16.setStartDelay(110L);
                        animatorSet16.addListener(new pz1(this, (byte) 12));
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
                    if (valueAnimator != null && (h22Var = this.c1) != null) {
                        h22Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(h22Var2.getHeight() / 2.0f);
                        AnimatorSet animatorSet18 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(this.c1, property2, 0.0f);
                        h22 h22Var11 = this.c1;
                        animatorSet18.playTogether(ofFloat69, ObjectAnimator.ofFloat(h22Var11, property, h22Var11.getTranslationX() - cn.M(6.0f)), ObjectAnimator.ofFloat(this.c1, property3, 0.94f), ObjectAnimator.ofFloat(this.c1, property4, 0.94f));
                        animatorSet18.setDuration(140L);
                        animatorSet18.setInterpolator(k93.g);
                        this.l3.playTogether(animatorSet18);
                    } else {
                        i8 = 1;
                        c3 = 0;
                    }
                    this.K = 0.0f;
                    I2();
                    u02 u02Var5 = this.I0;
                    float[] fArr59 = new float[i8];
                    fArr59[c3] = 1.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(u02Var5, property2, fArr59);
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
                        ofFloat70.setInterpolator(k93.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet y3 = y3();
                        if (y3 != null) {
                            this.l3.playTogether(y3);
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
                        duration5.setInterpolator(k93.j);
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
                    d22 d22Var7 = this.d2;
                    if (d22Var7 != null) {
                        if (this.G1) {
                            d22Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean p32 = p3();
                            d22 d22Var8 = this.d2;
                            if (p32) {
                                d22Var8.c();
                            } else {
                                d22Var8.b();
                            }
                        }
                    }
                }
            } else {
                float f16 = 0.5f;
                a02 a02Var9 = this.f1;
                if (a02Var9 != null) {
                    a02Var9.setVisibility(0);
                }
                AnimatorSet animatorSet21 = this.l3;
                ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                tz1 tz1Var5 = this.U0;
                qz1 qz1Var11 = this.S4;
                if (!this.E0) {
                    f16 = 1.0f;
                }
                animatorSet21.playTogether(ofFloat72, ObjectAnimator.ofFloat(tz1Var5, qz1Var11, f16), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.c1, property2, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                cs0 cs0Var12 = this.p0;
                if (cs0Var12 != null) {
                    AnimatorSet animatorSet22 = this.l3;
                    float[] fArr63 = new float[i5];
                    f = 1.0f;
                    fArr63[c] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(cs0Var12, property4, fArr63);
                    cs0 cs0Var13 = this.p0;
                    float[] fArr64 = new float[i5];
                    fArr64[c] = 1.0f;
                    ObjectAnimator ofFloat74 = ObjectAnimator.ofFloat(cs0Var13, property3, fArr64);
                    cs0 cs0Var14 = this.p0;
                    float[] fArr65 = new float[i5];
                    fArr65[c] = 1.0f;
                    ObjectAnimator ofFloat75 = ObjectAnimator.ofFloat(cs0Var14, property2, fArr65);
                    Animator[] animatorArr36 = new Animator[3];
                    animatorArr36[c] = ofFloat73;
                    animatorArr36[i5] = ofFloat74;
                    animatorArr36[2] = ofFloat75;
                    animatorSet22.playTogether(animatorArr36);
                } else {
                    f = 1.0f;
                }
                a02 a02Var10 = this.f1;
                if (a02Var10 != null) {
                    a02Var10.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f));
                    a02 a02Var11 = this.f1;
                    if (this.g1) {
                        k22Var = k22Var7;
                    } else {
                        k22Var = k22Var6;
                    }
                    a02Var11.j(k22Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet23 = this.l3;
                    ValueAnimator p6 = p(0.0f);
                    d02 d02Var5 = this.B2;
                    float[] fArr66 = new float[i6];
                    fArr66[0] = 1.0f;
                    ObjectAnimator ofFloat76 = ObjectAnimator.ofFloat(d02Var5, property2, fArr66);
                    Animator[] animatorArr37 = new Animator[2];
                    animatorArr37[0] = p6;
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
                    r7c r7cVar6 = this.h2;
                    qz1 qz1Var12 = this.R4;
                    if (!s3()) {
                        f17 = 1.0f;
                    }
                    animatorSet24.playTogether(ofFloat77, ObjectAnimator.ofFloat(r7cVar6, qz1Var12, f17));
                    this.l3.playTogether(B());
                    AnimatorSet animatorSet25 = this.l3;
                    vz1 vz1Var11 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet25.playTogether(ObjectAnimator.ofFloat(vz1Var11, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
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
            h22 h22Var12 = this.c1;
            if (h22Var12 != null) {
                h22Var12.c();
            }
        } else {
            return;
        }
        this.R3.a();
        O2();
        this.u7 = i;
        t0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        wx1 wx1Var = this.H3;
        if (wx1Var == null) {
            return;
        }
        J2(wx1Var.e, wx1Var.y8);
    }

    public final boolean L0(float[] fArr) {
        c02 c02Var = this.N0;
        if (c02Var != null && c02Var.s0) {
            c02Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(c02Var.getTranslationX()), iArr[1] - Math.round(c02Var.getTranslationY())};
            View rootView = c02Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + c02Var.n0) - c02Var.p0 <= rootView.getWidth() && iArr[0] + c02Var.n0 + c02Var.p0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + c02Var.n0;
                int i2 = iArr[1];
                fArr[1] = i2 + c02Var.o0;
                fArr[2] = c02Var.p0;
                fArr[3] = i + c02Var.q0;
                fArr[4] = i2 + c02Var.r0;
                return true;
            }
        }
        return false;
    }

    public boolean L1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1(boolean, int, int, long, boolean):boolean");
    }

    public final void L2() {
        int M0 = M0(d7c.Uf);
        int M02 = M0(d7c.De);
        int M03 = M0(d7c.Pf);
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.h(M0, "Cup Red");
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
        z6c z6cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        vz1 vz1Var = this.j2;
        tz1 tz1Var = this.U0;
        boolean z = false;
        if (i >= 29 && ((z6cVar = this.N4) == null ? d7c.I.o() : z6cVar.a())) {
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
            this.H8.setColorFilter(new PorterDuffColorFilter(mr2.f(0.2f, -1, M0(d7c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.I8.setAlpha(138);
            this.J8 = true;
            Z1(tz1Var, true, this.H8);
            Z1(vz1Var, true, this.H8);
            boolean h1 = d7c.h1(z6cVar);
            Z1(this.p2, h1, this.H8);
            Z1(imageView, h1, this.H8);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Z1((View) obj, h1, this.H8);
            }
            u02 u02Var = this.I0;
            if (u02Var != null && u02Var.length() == 0) {
                z = true;
            }
            Z1(u02Var, z, this.I8);
        } else if (this.J8) {
            this.J8 = false;
            Z1(tz1Var, false, null);
            Z1(vz1Var, false, null);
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
        if (i == d7c.Of) {
            i = d7c.Je;
        }
        z6c z6cVar = this.N4;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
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
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.H(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        boolean z;
        k0a k0aVar = this.u2;
        if (k0aVar != null) {
            boolean z2 = this.v2;
            if (this.w2 != null && this.R2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.v2 = z;
            c02 c02Var = this.N0;
            ImageView imageView = this.V0;
            tz1 tz1Var = this.U0;
            if (z) {
                k0aVar.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.setVisibility(8);
                }
                tz1Var.setVisibility(8);
                imageView.setVisibility(0);
                c02Var.setLocked(!yuc.h(this.U).p());
            } else {
                k0aVar.setVisibility(8);
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    u02Var2.setVisibility(0);
                }
                tz1Var.setVisibility(0);
                imageView.setVisibility(8);
                c02Var.setLocked(false);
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
        qh7 qh7Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.I3 < 0 && this.O4 && this.R2 == null && (ob4.g(this.U).e(str, this.V8) > 0 || ((qh7Var = this.L3) != null && qh7.o3(qh7Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        ep0 ep0Var = this.i9;
        if (ep0Var.f != z2) {
            z3 = true;
        }
        ep0Var.a(z2, z);
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.y = z2;
            c02Var.invalidate();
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
        ss5 ss5Var = this.P;
        if (ss5Var == null) {
            return;
        }
        ss5Var.v(s24.p(cn.W2(uo6.a0(null, null, 2131743211, lvc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new ky1(this, (byte) 11)));
        ss5 ss5Var2 = this.P;
        ss5Var2.h = ss5.a(ss5Var2.getText(), this.P.getTextPaint());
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
        boolean y = im3.y(this.I3);
        ImageView imageView = this.A2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = cq7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            if (fh2.T(O0) && ((O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !O0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z2 = z2;
            if (imageView != null) {
                c93 c93Var = this.i0;
                if (c93Var == null) {
                    c93Var = new c93(getContext(), 2131231519);
                    this.i0 = c93Var;
                }
                c93Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                if (r7cVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                G2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.R3 != null && !d() && this.R3.Z()) {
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
        d02 d02Var = this.B2;
        if (d02Var != null) {
            if ((d02Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            d02 d02Var2 = this.B2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            d02Var2.setTag(num);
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
            d02 d02Var3 = this.B2;
            if (d02Var3 != null) {
                if (z4) {
                    d02Var3.setVisibility(0);
                }
                this.B2.setPivotX(cn.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                d02 d02Var4 = this.B2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d02Var4, View.ALPHA, f4);
                d02 d02Var5 = this.B2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d02Var5, View.SCALE_X, f3);
                d02 d02Var6 = this.B2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(d02Var6, View.SCALE_Y, f5));
                this.E2.setDuration(180L);
                this.E2.addListener(new oz1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        d02 d02Var7 = this.B2;
        if (d02Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d02Var7.setVisibility(i2);
            d02 d02Var8 = this.B2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            d02Var8.setAlpha(f);
            d02 d02Var9 = this.B2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            d02Var9.setScaleX(f2);
            d02 d02Var10 = this.B2;
            if (z4) {
                f5 = 1.0f;
            }
            d02Var10.setScaleY(f5);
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
        u02 u02Var = this.I0;
        if (u02Var != null && u02Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void O1(jv6 jv6Var, boolean z) {
        this.V8 = jv6Var;
        if (jv6Var.m() == 1 && ((TL_bots.BotInfo) jv6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) jv6Var.n(0);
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
        bs0 bs0Var = this.r0;
        if (bs0Var != null) {
            bs0Var.E(jv6Var);
        }
        A2(z);
        N(z);
    }

    public final void O2() {
        P2(true);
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
        if (im3.y(this.I3)) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            if (fh2.T(O0) && !O0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = fh2.s(O0);
            this.C0 = fh2.v(O0);
        } else {
            z = false;
        }
        if (!xwa.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (xwa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences g1 = cq7.g1();
            if (z) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            z2 = g1.getBoolean(str, z);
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
        ss5 ss5Var = this.R;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = this.P;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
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

    public void P2(boolean z) {
        Q2(false, z);
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        qh7 qh7Var;
        u02 u02Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        npd npdVar;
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
                cq7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                cq7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        j5b j5bVar = this.e2;
        wx1 wx1Var = this.H3;
        if (Z0) {
            if (z) {
                i2 = this.q3;
            } else {
                i2 = this.p3;
            }
            if (wx1Var != null && wx1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) wx1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                l12 l12Var = this.z2;
                if (!l12Var.f) {
                    i2 = Math.min(l12Var.getKeyboardHeight(), i2);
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
            l12 l12Var2 = this.z2;
            if (l12Var2 != null) {
                l12Var2.setPanelHeight(i2);
                npd npdVar2 = this.d9;
                if (npdVar2 != null && i2 > 0 && this.X2 == 1) {
                    ((qpd) npdVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i3 = layoutParams.width) != (i4 = cn.q.x) || layoutParams.height != i2) && ((npdVar = this.d9) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (npdVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (j5bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        j5bVar.requestLayout();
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
                            this.Z0.addListener(new pz1(this, (byte) 0));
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
        } else if (!this.r3 && !Z0() && (qh7Var = this.e3) != null && this.L3 != qh7Var && !N0() && !C() && !org.telegram.ui.ActionBar.e.hasSheets(wx1Var) && (((u02Var = this.I0) == null || TextUtils.isEmpty(u02Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = j5bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z3 = this.r3) && z3 != z5 && !Z0()) {
            this.s3 = 0;
            j5bVar.requestLayout();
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

    public final void Q1(defpackage.qh7 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q1(qh7, boolean, boolean):void");
    }

    public final void Q2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        u02 u02Var;
        qpa qpaVar;
        qpa qpaVar2;
        AnimatorSet animatorSet;
        rz1 rz1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                peer2 = this.R3.g();
                chat = null;
            } else {
                TLRPC.Chat O0 = cq7.w1(this.U).O0(Long.valueOf(-this.I3));
                TLRPC.ChatFull P0 = cq7.w1(this.U).P0(-this.I3);
                if (P0 != null) {
                    peer = P0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = O0;
                peer2 = peer3;
            }
            if (peer2 == null && this.R3.r() != null && !this.R3.r().peers.isEmpty()) {
                peer2 = this.R3.r().peers.get(0).peer;
            }
            wx1 wx1Var = this.H3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.R3.r() == null || this.R3.r().peers.size() > 1) && !Y0() && !c1() && (((animatorSet = this.l3) == null || !animatorSet.isRunning() || this.b6) && (((rz1Var = this.i1) == null || rz1Var.getVisibility() != 0) && ((this.o9 || ((!fh2.V(chat) || fh2.k(chat)) && !fh2.p0(chat))) && (wx1Var == null || wx1Var.k4 != 9)))))) {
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
                    TLRPC.Chat O02 = cq7.w1(i2).O0(Long.valueOf(peer2.channel_id));
                    if (O02 != null && (qpaVar2 = this.t0) != null) {
                        qpaVar2.setAvatar(O02);
                        this.t0.setContentDescription(uo6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(peer2.user_id));
                    if (b2 != null && (qpaVar = this.t0) != null) {
                        qpaVar.setAvatar(b2);
                        this.t0.setContentDescription(uo6.a0(null, null, 2131754771, h03.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            qpa qpaVar3 = this.t0;
            if (qpaVar3 == null || qpaVar3.getVisibility() != 0) {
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
            qpa qpaVar4 = this.t0;
            if (qpaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qpaVar4.getLayoutParams();
                qpa qpaVar5 = this.t0;
                if (z3) {
                    f3 = ((-qpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-qpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                qpa qpaVar6 = this.t0;
                if (qpaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) qpaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                int i3 = 8;
                tz1 tz1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (u02Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + u02Var.getLeft();
                    float translationX2 = tz1Var.getTranslationX() + tz1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    u02 u02Var2 = this.I0;
                    u02Var2.getViewTreeObserver().addOnPreDrawListener(new j12(this, u02Var2, translationX, translationX2));
                } else if ((this.o9 || (wx1Var != null && wx1Var.h7() == 0 && wx1Var.k6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    qpa qpaVar7 = this.t0;
                    if (qpaVar7 != null) {
                        qpaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new py1(this, f8, f6, f, f7, (byte) 1));
                    duration.addListener(new k12(this, z3, f, f8, f7, f6));
                    duration.start();
                    qpa qpaVar8 = this.t0;
                    if (qpaVar8 != null) {
                        qpaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        j0();
                    }
                    qpa qpaVar9 = this.t0;
                    if (qpaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        qpaVar9.setVisibility(i3);
                        this.t0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    tz1Var.setTranslationX(f5);
                    this.K = f5;
                    I2();
                    qpa qpaVar10 = this.t0;
                    if (qpaVar10 != null) {
                        qpaVar10.setAlpha(f9);
                        this.t0.setTag(null);
                    }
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
                    cq7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                o12 o12Var = this.Y0;
                if (o12Var != null) {
                    o12Var.r(true);
                }
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.requestFocus();
                }
                g2(false, true, false, true);
                if (this.q4) {
                    R(true);
                    return true;
                }
            } else if (this.J2 != 0) {
                f2(0, false);
                this.Y0.r(false);
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    u02Var2.requestFocus();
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

    public final void R1(qh7 qh7Var, String str, boolean z, boolean z2) {
        u02 u02Var;
        TLRPC.User user;
        cpa b;
        String str2;
        if (str != null && getVisibility() == 0 && (u02Var = this.I0) != null) {
            pma pmaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = u02Var.getText().toString();
                if (qh7Var != null && im3.y(this.I3)) {
                    user2 = cq7.w1(this.V.a).b2(Long.valueOf(qh7Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.g3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = jz6.n(str, "@", lvc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = y50.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.J3 = true;
                this.I0.setText(str2);
                u02 u02Var2 = this.I0;
                u02Var2.setSelection(u02Var2.getText().length());
                this.J3 = false;
                y12 y12Var = this.R3;
                if (y12Var != null) {
                    y12Var.C0(this.I0.getText(), true, false);
                }
                if (!this.r3 && this.X2 == -1) {
                    u1();
                }
            } else if (this.K0 > 0 && !d()) {
                y12 y12Var2 = this.R3;
                if (y12Var2 != null) {
                    f22 f22Var = this.J0;
                    y12Var2.M0(f22Var, ((q4b) f22Var.c).getText(), true);
                }
            } else {
                if (qh7Var != null && im3.y(this.I3)) {
                    user = cq7.w1(this.V.a).b2(Long.valueOf(qh7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.g3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = cpa.b(jz6.n(str, "@", lvc.p(user)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = cpa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                wx1 wx1Var = this.H3;
                if (wx1Var != null) {
                    pmaVar = wx1Var.e7();
                }
                b.K = pmaVar;
                b.Q = this.G8;
                this.G8 = 0L;
                this.N0.setEffect(0L);
                v(b);
                epa.B(this.U).q0(b);
            }
        }
    }

    public final void R2() {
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
                int[] iArr = cq7.w1(i3).Z3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = ls5.b(i3, (int) starsPrice, 1);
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
                            i2 = d7c.j7;
                        } else {
                            i2 = d7c.s6;
                        }
                        numberTextView2.setTextColor(M0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.f0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new pz1(this, (byte) 3));
                }
            }
        }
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
                q02 q02Var = this.l4;
                if (i2 > M) {
                    gz1 gz1Var = new gz1(this, (byte) 0);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = gz1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        npd npdVar = this.d9;
                        int i3 = this.v4 - i;
                        if (npdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, q02Var, -i3), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new oy1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(k93.f);
                        animatorSet2.addListener(new v5(this, gz1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    u02 u02Var = this.I0;
                    if (u02Var != null) {
                        int selectionStart = u02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        u02 u02Var2 = this.I0;
                        u02Var2.setText(u02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    npd npdVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (npdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, q02Var, -i4), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new oy1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(k93.f);
                    animatorSet3.addListener(new pz1(this, (byte) 1));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                npd npdVar3 = this.d9;
                if (npdVar3 != null) {
                    ((qpd) npdVar3).h(M);
                }
            }
        }
    }

    public final void S0(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.S0(boolean):void");
    }

    public final void S1(int i, long j) {
        this.I3 = j;
        cn.g3(new gz1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            v28 f = v28.f(this.U);
            int i2 = v28.n2;
            f.n(this, i2);
            v28 f2 = v28.f(this.U);
            int i3 = v28.q2;
            f2.n(this, i3);
            v28 f3 = v28.f(this.U);
            int i4 = v28.r2;
            f3.n(this, i4);
            v28 f4 = v28.f(this.U);
            int i5 = v28.o2;
            f4.n(this, i5);
            v28 f5 = v28.f(this.U);
            int i6 = v28.d6;
            f5.n(this, i6);
            v28 f6 = v28.f(this.U);
            int i7 = v28.g4;
            f6.n(this, i7);
            v28 f7 = v28.f(this.U);
            int i8 = v28.p2;
            f7.n(this, i8);
            v28 f8 = v28.f(this.U);
            int i9 = v28.m2;
            f8.n(this, i9);
            v28 f9 = v28.f(this.U);
            int i10 = v28.s;
            f9.n(this, i10);
            v28 f10 = v28.f(this.U);
            int i11 = v28.t2;
            f10.n(this, i11);
            v28 f11 = v28.f(this.U);
            int i12 = v28.v2;
            f11.n(this, i12);
            v28 f12 = v28.f(this.U);
            int i13 = v28.g2;
            f12.n(this, i13);
            v28 f13 = v28.f(this.U);
            int i14 = v28.B0;
            f13.n(this, i14);
            v28 f14 = v28.f(this.U);
            int i15 = v28.K;
            f14.n(this, i15);
            v28 f15 = v28.f(this.U);
            int i16 = v28.p1;
            f15.n(this, i16);
            v28 f16 = v28.f(this.U);
            int i17 = v28.u2;
            f16.n(this, i17);
            v28 f17 = v28.f(this.U);
            int i18 = v28.U2;
            f17.n(this, i18);
            v28 f18 = v28.f(this.U);
            int i19 = v28.b3;
            f18.n(this, i19);
            v28 f19 = v28.f(this.U);
            int i20 = v28.o5;
            f19.n(this, i20);
            v28 f20 = v28.f(this.U);
            int i21 = v28.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            v28.f(this.U).b(this, i2);
            v28.f(this.U).b(this, i3);
            v28.f(this.U).b(this, i4);
            v28.f(this.U).b(this, i5);
            v28.f(this.U).b(this, i6);
            v28.f(this.U).b(this, i7);
            v28.f(this.U).b(this, i8);
            v28.f(this.U).b(this, i9);
            v28.f(this.U).b(this, i10);
            v28.f(this.U).b(this, i11);
            v28.f(this.U).b(this, i12);
            v28.f(this.U).b(this, i13);
            v28.f(this.U).b(this, i14);
            v28.f(this.U).b(this, i15);
            v28.f(this.U).b(this, i16);
            v28.f(this.U).b(this, i17);
            v28.f(this.U).b(this, i18);
            v28.f(this.U).b(this, i19);
            v28.f(this.U).b(this, i20);
            v28.f(this.U).b(this, i21);
        }
        boolean z = true;
        this.D0 = true;
        if (im3.y(this.I3)) {
            this.D0 = fh2.q(cq7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        P();
        L();
        F2(false);
        if (this.I0 != null) {
            wx1 wx1Var = this.H3;
            if (wx1Var == null || !wx1Var.getFragmentBeginToShow()) {
                z = false;
            }
            P2(z);
        }
    }

    public final void S2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.S2():void");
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
        f02 f02Var = this.j1;
        if (f02Var != null) {
            f02Var.a(true);
        }
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        f02 f02Var2 = this.j1;
        if (f02Var2 != null) {
            f02Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        rz1 rz1Var = this.i1;
        if (rz1Var != null) {
            rz1Var.setVisibility(8);
        }
        d1();
    }

    public final void T1(defpackage.qh7 r19, defpackage.lh7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.T1(qh7, lh7, boolean):void");
    }

    public final void T2() {
        boolean z;
        c02 c02Var = this.N0;
        if (c02Var == null) {
            return;
        }
        if (this.M1 && this.W1 && !this.x3 && !B1()) {
            z = true;
        } else {
            z = false;
        }
        ky1 ky1Var = this.e6;
        cn.r(ky1Var);
        if (z) {
            cn.h3(ky1Var, 250L);
        } else {
            c02Var.setIconDimmed(false);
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
            rz1 rz1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rz1Var.getLayoutParams();
            if (z) {
                i = this.y2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = cn.M(9.0f) + i;
            rz1Var.setLayoutParams(layoutParams);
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
            gz1 gz1Var = this.c0;
            if (gz1Var != null) {
                cn.r(gz1Var);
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
        k22 k22Var;
        u02 u02Var;
        rz1 rz1Var;
        tz1 tz1Var = this.U0;
        if (tz1Var != null) {
            if (this.o3 || ((rz1Var = this.i1) != null && rz1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            k22 k22Var2 = k22.f;
            k22 k22Var3 = k22.e;
            if (z && this.X2 == 0) {
                if (this.D0) {
                    k22Var = k22.d;
                } else {
                    return;
                }
            } else {
                o12 o12Var = this.Y0;
                if (o12Var == null) {
                    currentPage = cq7.f1().getInt("selected_page", 0);
                } else {
                    currentPage = o12Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.B3 || this.C3) && ((u02Var = this.I0) == null || TextUtils.isEmpty(u02Var.getText())))) {
                    if (currentPage == 1) {
                        k22Var = k22.c;
                    } else {
                        k22Var = k22Var2;
                    }
                } else {
                    k22Var = k22Var3;
                }
            }
            if (!this.D0 && k22Var == k22Var3) {
                k22Var3 = k22Var2;
            } else if (this.b || k22Var == k22Var3) {
                k22Var3 = k22Var;
            }
            tz1Var.j(k22Var3, z2);
            if (k22Var3 == k22Var2 && this.Y0 == null) {
                i57.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = cq7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    s24.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void U2(boolean z) {
        k93 k93Var;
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
                if (d3(true)) {
                    this.G7 = true;
                    this.M7 = 1.0f;
                    n3(true);
                    ValueAnimator valueAnimator = this.R7;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    de2 I0 = I0();
                    if (I0 != null) {
                        I0.setInputBubbleExtraAlpha(0.0f);
                    }
                    c02 c02Var = this.N0;
                    if (c02Var != null) {
                        c02Var.invalidate();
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
                    k93Var = k93.g;
                    f = 1.0f;
                } else {
                    k93Var = k93.h;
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
                    startDelay.setDuration(j2).setInterpolator(k93Var).start();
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
                    startDelay2.setDuration(j3).setInterpolator(k93Var).start();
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
                    ofFloat.addUpdateListener(new py1(this, f7, f8, f9, f10, (byte) 0));
                    ofFloat.setDuration(360L);
                    ofFloat.setInterpolator(z9);
                    ofFloat.start();
                    this.N7 = ofFloat;
                    return;
                }
                float f11 = f2;
                this.N7 = j3(this.N7, this.I7, f11, 0.3f, 0.06f, new oy1(this, (byte) 2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = j3(this.O7, this.J7, f11, 0.4f, 0.06f, new oy1(this, (byte) 3));
                ValueAnimator valueAnimator7 = this.P7;
                float f12 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = j3(valueAnimator7, f12, f11, f3, f4, new oy1(this, (byte) 4));
                ValueAnimator j32 = j3(this.Q7, this.L7, f11, 0.46f, 0.2f, new oy1(this, (byte) 5));
                this.Q7 = j32;
                if (!z) {
                    j32.addListener(new pz1(this, (byte) 13));
                }
            }
        }
    }

    public final void V() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            i57.e0(this.U).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), "", null, null, null, null, 0L, false, true, null);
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
                rk4.g(e, true);
            }
        }
    }

    public final void V2() {
        boolean z;
        boolean z2;
        ho0 ho0Var;
        de2 I0 = I0();
        if (cn.B(M0(d7c.X5)) < 0.5f) {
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
            ho0Var = I0.r;
        } else {
            ho0Var = null;
        }
        ho0[] ho0VarArr = {ho0Var, this.V7, null};
        for (int i = 0; i < 3; i++) {
            ho0 ho0Var2 = ho0VarArr[i];
            if (ho0Var2 != null) {
                zn0 zn0Var = ho0Var2.w;
                if (z2 && zn0Var != null && !(zn0Var instanceof i22)) {
                    ho0Var2.q(new i22(zn0Var, z));
                } else if (!z2 && (zn0Var instanceof i22)) {
                    ho0Var2.q(((i22) zn0Var).a);
                }
                ho0Var2.updateColors();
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
        u02 u02Var = this.I0;
        if (u02Var != null) {
            this.J3 = true;
            u02Var.setText(charSequence);
            this.I0.g(true);
            u02 u02Var2 = this.I0;
            u02Var2.setSelection(u02Var2.getText().length());
            this.J3 = false;
            y12 y12Var = this.R3;
            if (y12Var != null) {
                y12Var.C0(this.I0.getText(), true, z);
            }
        }
    }

    public final boolean W2() {
        if (this.J7 >= 0.999f && this.K7 >= 0.999f) {
            return true;
        }
        return false;
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        vz1 vz1Var = new vz1(this, getContext(), (byte) 2);
        this.p2 = vz1Var;
        pr9 pr9Var = new pr9(getContext());
        this.M2 = pr9Var;
        vz1Var.setImageDrawable(pr9Var);
        vz1 vz1Var2 = this.p2;
        int i = d7c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z6c z6cVar = this.N4;
        f8c.s(vz1Var2, i, z6cVar, mode);
        this.M2.a(2131231506, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        vz1 vz1Var3 = this.p2;
        int i2 = d7c.c6;
        f8c.R(vz1Var3, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
        this.p2.setVisibility(8);
        cn.X3(this.p2, false, 0.1f, true, false);
        if (this.J8 && d7c.h1(z6cVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, eff.o(44, 44));
        this.p2.setOnClickListener(new sy1(this, (byte) 18));
    }

    public final boolean X0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.X0():boolean");
    }

    public final void X1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final float X2() {
        if (this.v8) {
            return k93.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f));
        }
        return Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void Y() {
        if (this.p0 == null) {
            cs0 cs0Var = new cs0(getContext());
            this.p0 = cs0Var;
            cs0Var.setOnClickListener(new sy1(this, (byte) 9));
            this.q2.addView(this.p0, eff.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cn.X3(this.p0, false, 1.0f, true, false);
            cs0 cs0Var2 = this.p0;
            if (!cs0Var2.f) {
                cs0Var2.f = true;
                cs0Var2.h = 1.0f;
                cs0Var2.requestLayout();
                cs0Var2.invalidate();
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
        u02 u02Var;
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
            qpa qpaVar = this.t0;
            if (qpaVar != null && qpaVar.getVisibility() == 0) {
                i = cn.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.L = f8 - (i2 * f5);
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.setTranslationX(f8);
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
        rz1 rz1Var = this.s2;
        rz1Var.setTranslationX(f7);
        this.C1 = f3;
        rz1Var.setAlpha((1.0f - this.B1) * f3);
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
            pm9 pm9Var = this.l1;
            if (pm9Var != null) {
                pm9Var.setTranslationX(f9);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = cn.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(u02Var.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(cn.Y1(f3, cn.M(60.0f), 0));
        }
    }

    public final void Y2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(d7c.Je);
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

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(d7c.s6));
        this.f0.setTypeface(cn.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), eff.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        if (!this.a1 && !this.b1) {
            return false;
        }
        return true;
    }

    public final void Z2(Canvas canvas, float f, float f2) {
        float f3;
        float min;
        if (this.t8 == null) {
            vi9 vi9Var = new vi9(2131623977, cn.M(28.0f), cn.M(28.0f), false, null);
            this.t8 = vi9Var;
            vi9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(d7c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            if (uptimeMillis < 130) {
                min = k93.g.getInterpolation(((float) uptimeMillis) / 130.0f) * 8.0f;
            } else if (uptimeMillis < 1000) {
                min = jz6.c((float) (uptimeMillis - 130), 22.0f, 870.0f, 8.0f);
            } else {
                min = Math.min(52.0f, ((((float) (uptimeMillis - 1000)) * 22.0f) / 250.0f) + 30.0f);
            }
            f3 = min / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = cn.M(28.0f) * f2;
        vi9 vi9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        vi9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 > 0.0f && f3 < 1.0f) {
            invalidate();
        }
    }

    @Override
    public final boolean a() {
        st3 st3Var = this.m1;
        if (st3Var != null && st3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        c02 c02Var = new c02(this, getContext(), this.N4);
        this.x2 = c02Var;
        c02Var.setContentDescription(uo6.M0(2131751197, null));
        if (z) {
            slf.a(this.x2);
        }
        this.r2.addView(this.x2, eff.e(44, 44, 85));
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

    public final void a3(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new oy1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(k93.h);
        this.i8.start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.De));
        hashSet.add(Integer.valueOf(d7c.Pf));
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.Nf));
        hashSet.add(Integer.valueOf(d7c.Mf));
        hashSet.add(Integer.valueOf(d7c.Je));
    }

    @Override
    public final boolean b() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.S4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        boolean z;
        o12 o12Var = this.Y0;
        if (o12Var != null && o12Var.g1 != yuc.w0) {
            this.f2.removeView(o12Var);
            o12Var = null;
            this.Y0 = null;
        }
        if (o12Var != null) {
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
        o12 o12Var2 = new o12(this, this.H3, z2, context, chatFull, this.e2, z3, this.N4, z4, z);
        this.Y0 = o12Var2;
        o12Var2.z0 = true;
        if (!this.l6) {
            o12Var2.updateColors();
        }
        this.Y0.H(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            o12 o12Var3 = this.Y0;
            o12Var3.A0 = false;
            o12Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new s12(this));
        this.Y0.setDragListener(new pxc(this));
        o12 o12Var4 = this.Y0;
        if (o12Var4 != null) {
            o12Var4.J(-this.I3, !this.D0, !this.b);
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
                ofFloat.addUpdateListener(new oy1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(k93.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        de2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        rz1 rz1Var = this.i1;
        if (rz1Var != null) {
            rz1Var.invalidate();
        }
    }

    public final void b3() {
        tz1 tz1Var = this.U0;
        if (tz1Var != null && tz1Var.getAlpha() != 1.0f) {
            tz1Var.setAlpha(1.0f);
        }
        n3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            V2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        g3();
        this.v8 = false;
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            yi9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        de2 I0 = I0();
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
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.invalidate();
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
        post(new ky1(this, (byte) 9));
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.addTextChangedListener(textWatcher);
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
        vz1 vz1Var = new vz1(this, getContext(), (byte) 3);
        this.W0 = vz1Var;
        vz1Var.setScaleType(ImageView.ScaleType.CENTER);
        vz1 vz1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(d7c.Fl), false);
        this.x4 = animatedArrowDrawable;
        vz1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        vz1 vz1Var3 = this.W0;
        int i = d7c.c6;
        f8c.R(vz1Var3, d7c.d0(M0(i), 1, -1), null, f8c.M(i), this.N4);
        this.s2.addView(this.W0, eff.e(44, 44, 85));
        this.W0.setOnClickListener(new sy1(this, (byte) 7));
        this.W0.setContentDescription(uo6.M0(2131754879, "AccDescrExpandPanel"));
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

    public final void c3() {
        if (p3() && this.G2 != null) {
            ValueAnimator valueAnimator = this.f8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            l lVar = this.G2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
            this.f8 = ofFloat;
            ofFloat.addUpdateListener(new jm(lVar, (byte) 1));
            this.f8.setDuration(120L);
            this.f8.setInterpolator(k93.h);
            this.f8.start();
        }
    }

    @Override
    public final boolean d() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.c8()) {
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
        z6c z6cVar = this.N4;
        u02 u02Var = new u02(this, context, z6cVar);
        this.I0 = u02Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            u02Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new hz1(this));
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.getParentLayout() != null && ((ActionBarLayout) wx1Var.getParentLayout()).b) {
            this.I0.setWindowView(wx1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        }
        if (wx1Var != null) {
            encryptedChat = wx1Var.h;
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
        u02 u02Var2 = this.I0;
        int inputType = u02Var2.getInputType() | 147456;
        this.a = inputType;
        u02Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        boolean z = true;
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cn.M(9.0f), 0, cn.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        f8c.X(this.I0, d7c.Fe, z6cVar);
        f8c.G(this.I0, d7c.Sc, z6cVar);
        f8c.C(this.I0, d7c.fg, z6cVar);
        u02 u02Var3 = this.I0;
        int i4 = d7c.Ge;
        f8c.A(u02Var3, i4, z6cVar);
        f8c.D(this.I0, i4, z6cVar);
        f8c.v(this.I0, d7c.He, z6cVar);
        f8c.y(this.I0, d7c.gg, z6cVar);
        u02 u02Var4 = this.I0;
        boolean z2 = this.O4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        rz1 rz1Var = this.q2;
        rz1Var.addView(u02Var4, 1, d);
        k0a k0aVar = new k0a(this.U, z6cVar, getContext());
        this.u2 = k0aVar;
        k0aVar.setAllowActions(false);
        this.u2.setMaxHeight(cn.M(150.0f));
        this.u2.setMinHeight(cn.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cn.M(8.0f), cn.M(9.0f), cn.M(8.0f), cn.M(10.0f));
        this.u2.setOnClickListener(new sy1(this, (byte) 11));
        k0a k0aVar2 = this.u2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        rz1Var.addView(k0aVar2, 2, eff.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new v02(this));
        this.I0.setOnEditorActionListener(new w02(this, (byte) 0));
        this.I0.addTextChangedListener(new x02(this));
        this.I0.addTextChangedListener(new y02(this));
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
        if (wx1Var == null || !wx1Var.getFragmentBeginToShow()) {
            z = false;
        }
        P2(z);
        if (wx1Var != null) {
            wx1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final void d2(boolean z, boolean z2) {
        k22 k22Var;
        int i;
        String M0;
        String str;
        a02 a02Var = this.f1;
        if (a02Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = cq7.g1();
            if (im3.y(this.I3)) {
                TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (fh2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            SharedPreferences.Editor edit = g1.edit();
            if (z3) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            edit.putBoolean(str, z).apply();
        }
        if (this.g1) {
            k22Var = k22.b;
        } else {
            k22Var = k22.a;
        }
        a02Var.j(k22Var, z2);
        int i2 = 2131754729;
        if (this.g1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        a02Var.setContentDescription(uo6.M0(i, null));
        if (l0()) {
            M0 = uo6.M0(2131754870, null);
        } else {
            if (this.g1) {
                i2 = 2131754731;
            }
            M0 = uo6.M0(i2, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.e(l0());
        }
        a02Var.sendAccessibilityEvent(8);
    }

    public final boolean d3(boolean z) {
        a aVar;
        de2 I0 = I0();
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
        yi9 yi9Var = this.k1;
        if (yi9Var != null && yi9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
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
        rz1 rz1Var = this.r2;
        if (view == rz1Var && this.v8 && this.G7) {
            float max = Math.max(X2(), o3());
            tz1 tz1Var = this.U0;
            if (tz1Var != null) {
                tz1Var.setAlpha(X2());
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
        z = (view == this.y2 || view == rz1Var) ? true : true;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            canvas.save();
            if (view == rz1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        lx1 lx1Var = this.N3;
        wx1 wx1Var = this.H3;
        if (lx1Var != null && wx1Var != null && lx1Var.f) {
            wx1Var.Gc();
        } else if (d() && i == 0) {
            el.I(this.G3, wx1Var.a(), new ly1(this, document, str, obj, mh7Var, z), this.N4);
        } else {
            el.X(this.U, this.I3, 1, new my1(this, document, str, mh7Var, z2, i, i2, obj, z));
        }
    }

    public final void e0() {
        int i;
        if (this.i1 != null) {
            return;
        }
        rz1 rz1Var = new rz1(this, getContext(), (byte) 3);
        this.i1 = rz1Var;
        if (this.T3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        rz1Var.setVisibility(i);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, eff.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.k1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(2131623975, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(uo6.M0(2131751521, "Delete"));
        yi9 yi9Var = this.k1;
        int i2 = d7c.c6;
        k3a d0 = d7c.d0(M0(i2), 1, -1);
        b8c M = f8c.M(i2);
        z6c z6cVar = this.N4;
        f8c.R(yi9Var, d0, null, M, z6cVar);
        this.i1.addView(this.k1, eff.c(44.0f, 44));
        this.k1.setOnClickListener(new sy1(this, (byte) 17));
        f02 f02Var = new f02(this, getContext());
        this.j1 = f02Var;
        f02Var.setVisibility(4);
        f02 f02Var2 = this.j1;
        f02Var2.W = !this.l6;
        f02Var2.setRoundFrames(true);
        this.j1.setDelegate(new g02(this, (byte) 0));
        this.i1.addView(this.j1, eff.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(cn.M(14.0f));
        view.b = context.getDrawable(2131232823);
        view.a = d7c.Z(cn.M(5.0f), d7c.v0(null, d7c.bg, false));
        view.b();
        view.setTime(0);
        this.j1.setTimeHintView(view);
        this.e2.addView((View) view, eff.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        pm9 pm9Var = new pm9(getContext(), z6cVar);
        this.l1 = pm9Var;
        this.i1.addView(pm9Var, eff.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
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

    public final void e2(qh7 qh7Var, lx1 lx1Var, qh7 qh7Var2) {
        boolean z;
        qh7 qh7Var3;
        wx1 wx1Var = this.H3;
        if (wx1Var != null && wx1Var.a8() && this.M3 != qh7Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (qh7Var != null) {
            if (this.O3 == null && (qh7Var3 = this.e3) != this.L3) {
                this.O3 = qh7Var3;
            }
            this.L3 = qh7Var;
            this.N3 = lx1Var;
            this.M3 = qh7Var2;
            if (wx1Var == null || !wx1Var.B4 || wx1Var.q4 != qh7Var) {
                Q1(qh7Var, true, true);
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
        y12 y12Var = this.R3;
        if (y12Var != null) {
            storyItem = y12Var.x0();
        }
        MediaController x = MediaController.x();
        qh7 threadMessage = getThreadMessage();
        x.q1 = qh7Var;
        x.r1 = threadMessage;
        x.s1 = storyItem;
        F2(z);
    }

    public final boolean e3() {
        y12 y12Var;
        if (p3() && (y12Var = this.R3) != null && !y12Var.E0() && this.I3 == yuc.h(this.U).e()) {
            return true;
        }
        return false;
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
        float w3;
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
        if (this.d2 != null && this.F2 != null && !this.G1 && ml6.e(360928) && this.F2.isShown()) {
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
                    int M0 = M0(d7c.Of) | (-16777216);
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
                        iArr4[i12] = mr2.f(f23, M0, i7);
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
                                iArr6[i15] = x3(i17);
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
                    ceb cebVar = this.O5;
                    if (cebVar == null) {
                        cebVar = new ceb(2400);
                        this.O5 = cebVar;
                    }
                    cebVar.a();
                    this.O5.e(false);
                    ceb cebVar2 = this.O5;
                    cebVar2.u = iArr4;
                    cebVar2.t = true;
                    if (d7c.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    cebVar2.v = f;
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
                    ceb cebVar3 = this.O5;
                    cebVar3.T = 0.0f;
                    cebVar3.S = 0.0f;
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
                                if (w3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f28) * min) {
                                    i6 = i23;
                                    f17 = f22;
                                    i25 = i31;
                                } else {
                                    float w32 = w3(i32 + 11);
                                    float w33 = w3(i32 + 12);
                                    float w34 = w3(i32 + 14);
                                    float f30 = i27 + f21;
                                    float f31 = w32 - 0.5f;
                                    i5 = i27;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i6 = i23;
                                    float f34 = w33 - 0.5f;
                                    float f35 = (f34 * f32) + i23 + f22;
                                    float f36 = this.U5;
                                    f14 = f5;
                                    f15 = min;
                                    float i33 = Utilities.i((f33 - f36) / (this.V5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * w34) + (i33 * f14) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.P5) + f33;
                                    f16 = f27;
                                    float y = y50.y(f34, 3.0f, f26, f16);
                                    float y2 = y50.y(f31, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        A = A3(min2, f35, y, y2, max3, w3(i32 + 15));
                                        f17 = f22;
                                        f18 = f21;
                                        this.O5.k(min2, f35, bs1.g(w32, 0.2f, 0.38f, min2 - y, y), Math.min(f35, measuredHeight) - (((w34 * 10.0f) + 6.0f) * f26), y, y2, A, f37, v3(iArr8, x3(i28)));
                                        ceb cebVar4 = this.O5;
                                        float abs = (Math.abs(y - min2) * 1.35f) / A;
                                        cebVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f17 = f22;
                                        f18 = f21;
                                        A = bxb.A(i33, 0.16f, 0.92f, (w3(i32 + 15) * 0.16f) + 0.5f);
                                        this.O5.k(min2, f35, bs1.g(w32, 0.25f, f28, f16 - min2, min2), Math.min(f35, measuredHeight) - (((w34 * 22.0f) + 8.0f) * f26), y, y2, A, f37, v3(iArr8, x3(i28)));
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
                                if (w3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f42) {
                                    float w35 = w3(i40 + 6);
                                    float w36 = w3(i40 + 7);
                                    float w37 = w3(i40 + 8);
                                    i = i8;
                                    float f43 = w35 - 0.5f;
                                    int i41 = i24;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f40 + i36;
                                    i3 = max2;
                                    i2 = i34;
                                    float f46 = w36 - 0.5f;
                                    float f47 = (f44 * f46) + f38 + i34;
                                    float f48 = f45 - f6;
                                    float f49 = f47 - f39;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < cn.M(1.0f)) {
                                        double d = w37 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f9 = (float) Math.sin(d);
                                        f10 = cos;
                                    } else {
                                        f9 = f49 / sqrt;
                                        f10 = f48 / sqrt;
                                    }
                                    float w38 = ((w3(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z2) {
                                        f11 = 0.6f;
                                    } else {
                                        f11 = 1.0f;
                                    }
                                    float f50 = w38 * f11;
                                    float f51 = w37 * 0.05f;
                                    float f52 = f10;
                                    float min4 = (Math.min(f51, 0.09f) * this.P5) + f45;
                                    float y3 = y50.y(f46, 3.0f, f26, f41);
                                    float y4 = y50.y(f43, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        f12 = f51;
                                        f8 = max3;
                                        w3 = A3(min4, f47, y3, y4, max3, w3(i40 + 10)) * 1.08f;
                                        f7 = f26;
                                        f13 = f9;
                                        this.O5.k(min4, f47, bs1.g(w35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f47, measuredHeight) - (((w36 * 10.0f) + 6.0f) * f7), y3, y4, w3, f12, v3(iArr8, x3(i38)));
                                        ceb cebVar5 = this.O5;
                                        float abs2 = (Math.abs(y3 - min4) * 1.35f) / w3;
                                        cebVar5.f(Math.max(-abs2, Math.min(abs2, f8)));
                                    } else {
                                        f12 = f51;
                                        f7 = f26;
                                        f13 = f9;
                                        f8 = max3;
                                        w3 = (w3(i40 + 10) * 0.2f) + 0.56f;
                                        this.O5.k(min4, f47, bs1.g(w35, 0.25f, 0.3f, f41 - min4, min4), Math.min(f47, measuredHeight) - (((w36 * 22.0f) + 8.0f) * f7), y3, y4, w3, f12, v3(iArr8, x3(i38)));
                                    }
                                    ceb cebVar6 = this.O5;
                                    int i42 = cebVar6.D;
                                    int i43 = ((i42 + s) - 1) % cebVar6.c;
                                    cebVar6.x[i43] = f52 * f50;
                                    cebVar6.y[i43] = f13 * f50;
                                    i4 = i41 + 1;
                                    fArr2[i41] = (w3 * 0.95f) + f12;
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
                    ofFloat.addUpdateListener(new ty1(this, this.d2, cn.M(3.0f) + cn.M(12.0f), this.F2));
                    ofFloat.addListener(new oz1(this));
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
                o12 o12Var = this.Y0;
                if (o12Var != null) {
                    o12Var.Y();
                }
            } else {
                float f2 = this.A0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.z0 = ofFloat;
                ofFloat.addUpdateListener(new oy1(this, (byte) 11));
                this.z0.addListener(new oz1(this, z2, (byte) 0));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(k93.f);
                this.z0.start();
            }
        }
        this.J2 = i;
    }

    public final boolean f3() {
        if (e3()) {
            return this.w7;
        }
        return this.S;
    }

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        j5b j5bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            j5bVar.addView(this.G2, eff.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        j5bVar.addView(this.F2, eff.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        j5bVar.addView(nVar, j5bVar.indexOfChild(this.F2), eff.e(186, 186, 51));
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
                y12 y12Var = this.R3;
                if (y12Var != null) {
                    y12Var.J0();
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
                q02 q02Var = this.l4;
                j5b j5bVar = this.e2;
                if (z5) {
                    if (z4) {
                        v28.e().k(v28.l1, 1);
                    }
                    int height = j5bVar.getHeight();
                    this.g2 = height;
                    int M = ((((height - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.v4 = M;
                    if (this.J2 == 2) {
                        this.v4 = Math.min(M, cn.M(175.0f) + i);
                    }
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    j5bVar.requestLayout();
                    if (this.l6) {
                        j5bVar.setForeground(new ae1(this));
                    }
                    u02 u02Var = this.I0;
                    if (u02Var != null) {
                        int selectionStart = u02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        u02 u02Var2 = this.I0;
                        u02Var2.setText(u02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        npd npdVar = this.d9;
                        int i2 = this.v4 - i;
                        if (npdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, q02Var, -i2), ObjectAnimator.ofInt(this.Y0, q02Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(k93.f);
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
                        animatorSet2.addListener(new pz1(this, (byte) 2));
                        this.t4 = animatorSet2;
                        this.Y0.setLayerType(2, null);
                        rpVar.d();
                        this.u4 = 0.0f;
                        j5bVar.invalidate();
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
                    npd npdVar2 = this.d9;
                    if (npdVar2 != null) {
                        ((qpd) npdVar2).h(this.v4);
                    }
                } else {
                    if (z4) {
                        v28.e().k(v28.m1, 1);
                    }
                    if (z2) {
                        this.s4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.d9 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, q02Var, 0), ObjectAnimator.ofInt(this.Y0, q02Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(k93.f);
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
                        j5bVar.invalidate();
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
                        j5bVar.requestLayout();
                        j5bVar.setForeground(null);
                        j5bVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    npd npdVar3 = this.d9;
                    if (npdVar3 != null) {
                        ((qpd) npdVar3).h(i);
                    }
                }
                vz1 vz1Var = this.W0;
                if (vz1Var != null) {
                    if (this.r4) {
                        vz1Var.setContentDescription(uo6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        vz1Var.setContentDescription(uo6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    public final void g3() {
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

    public by1 getBotWebViewButton() {
        if (this.o0 == null) {
            by1 by1Var = new by1(getContext());
            this.o0 = by1Var;
            by1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, eff.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return 0;
        }
        return u02Var.getSelectionStart();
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
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) u02Var.getLayoutParams()).bottomMargin - cn.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return null;
        }
        return u02Var.getText();
    }

    public qh7 getEditingMessageObject() {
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

    public n94 getEmojiView() {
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
        h22 h22Var = this.c1;
        if (h22Var != null && h22Var.a) {
            return h22Var.d;
        }
        return 0L;
    }

    public qh7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return cn.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u02Var.getLayoutParams();
        int paddingTop = this.I0.getPaddingTop();
        return Math.max(cn.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return 0;
        }
        try {
            return u02Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            rk4.g(e, true);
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

    public fk7 getSendMessageSuggestionParams() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.C5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.q7();
        }
        return 0L;
    }

    public qpa getSenderSelectView() {
        return this.t0;
    }

    public j5b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((q4b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.getMessagesController().Q1(wx1Var.a());
        }
        return cq7.w1(this.U).Q1(this.I3);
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
        tL_textWithEntities.entities = i57.e0(yuc.w0).Z(charSequenceArr, true, true);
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

    public mpc getTrendingStickersAlert() {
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
            this.q2.addView(this.h1, eff.c(44.0f, -1));
            this.h1.setOnTouchListener(new s8((byte) 26));
            b6 b6Var2 = this.h1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.c2 = slideTextView;
            b6Var2.addView(slideTextView, eff.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(cn.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            d22 d22Var = new d22(this, getContext());
            this.d2 = d22Var;
            linearLayout2.addView(d22Var, eff.t(28, 28, 16, 0, 0, 0, 0));
            this.d2.e(l0());
            this.d2.setOnClickListener(new sy1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            h22 h22Var = new h22(this, getContext());
            this.c1 = h22Var;
            linearLayout3.addView(h22Var, eff.t(-1, -1, 16, 6, 0, 0, 0));
            this.h1.addView(this.d, eff.e(-1, -1, 16));
        }
    }

    public final void h1(TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.K0 > 0 && !d()) {
            y12 y12Var = this.R3;
            if (y12Var != null) {
                f22 f22Var = this.J0;
                y12Var.M0(f22Var, ((q4b) f22Var.c).getText(), true);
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
        y12 y12Var2 = this.R3;
        pma pmaVar = null;
        if (y12Var2 != null) {
            storyItem = y12Var2.x0();
        } else {
            storyItem = null;
        }
        epa B = epa.B(this.U);
        long j = this.I3;
        qh7 qh7Var = this.L3;
        qh7 threadMessage = getThreadMessage();
        lx1 lx1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            pmaVar = wx1Var.e7();
        }
        B.t0(document, str, j, qh7Var, threadMessage, storyItem, lx1Var, mh7Var, z, i, i2, z3, obj, pmaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        y12 y12Var3 = this.R3;
        if (y12Var3 != null) {
            y12Var3.p(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        i57.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                        int i2 = d7c.Fl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        z6c z6cVar = this.N4;
                        f8c.s(imageView3, i2, z6cVar, mode);
                        this.o2.setImageResource(2131231523);
                        ImageView imageView4 = this.o2;
                        int i3 = d7c.c6;
                        f8c.R(imageView4, d7c.d0(M0(i3), 1, -1), null, f8c.M(i3), z6cVar);
                        if (this.o9) {
                            this.o2.setTranslationX(cn.M(42.0f));
                            this.r2.addView(this.o2, eff.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.h2.addView(this.o2, 0, eff.o(44, 44));
                        }
                        this.o2.setOnClickListener(new sy1(this, (byte) 1));
                        this.o2.setContentDescription(uo6.M0(2131754917, null));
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
                ofFloat.addUpdateListener(new oy1(this, (byte) 16));
                this.q5.addListener(new oz1(this, z, (byte) 1));
                this.q5.setDuration(220L);
                this.q5.setInterpolator(k93.h);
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

    public final void h3(boolean z) {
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
            b3();
            return;
        }
        de2 I0 = I0();
        if (I0 != null && !this.v8) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        long j = 0;
        if (this.v8) {
            j = Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8));
        }
        m3(j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.B2 == null && this.H3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231507).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231508).mutate();
            int i = d7c.Fl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            z6c z6cVar = this.N4;
            f8c.x(this, mutate, i, z6cVar, mode);
            f8c.x(this, mutate2, d7c.Uf, z6cVar, mode);
            qr2 qr2Var = new qr2(mutate, mutate2);
            d02 d02Var = new d02(this, getContext());
            this.B2 = d02Var;
            d02Var.setImageDrawable(qr2Var);
            this.B2.setVisibility(8);
            this.B2.setContentDescription(uo6.M0(2131745410, null));
            this.B2.setScaleType(ImageView.ScaleType.CENTER);
            d02 d02Var2 = this.B2;
            int i2 = d7c.c6;
            f8c.R(d02Var2, d7c.d0(M0(i2), 1, -1), null, f8c.M(i2), z6cVar);
            this.q2.addView(this.B2, 2, eff.e(44, 44, 85));
            this.B2.setOnClickListener(new sy1(this, (byte) 5));
            this.B2.setTranslationX(0.0f);
        }
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        qh7 qh7Var;
        wx1 wx1Var;
        if (this.L3 != null && (wx1Var = this.H3) != null && wx1Var.B4 && wx1Var.c() == this.L3.i1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.L3 != null && !z) || us0.d(this.U, this.I3)) {
            qh7Var = this.L3;
        } else if (im3.y(this.I3)) {
            qh7Var = this.e3;
        } else {
            qh7Var = null;
        }
        qh7 qh7Var2 = this.L3;
        if (qh7Var2 == null || z) {
            qh7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, qh7Var, qh7Var2, null);
        if (this.L3 != null && !z) {
            v1();
            Q1(this.O3, true, false);
        } else {
            qh7 qh7Var3 = this.e3;
            if (qh7Var3 != null && qh7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                cq7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.i1()).commit();
            }
        }
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.p(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        dad dadVar;
        if (this.M1 && (dadVar = this.V1) != null) {
            if (this.W1 != z || !z2) {
                this.W1 = z;
                pm9 pm9Var = this.l1;
                float f = 1.0f;
                if (pm9Var != null) {
                    dadVar.c(Math.round(Math.max(1.0f, (pm9Var.w - pm9Var.s) * pm9Var.r)));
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
                    ofFloat.addUpdateListener(new oy1(this, (byte) 17));
                    this.Y1.setDuration(360L);
                    this.Y1.setInterpolator(k93.h);
                    this.Y1.start();
                }
                T2();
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

    public final void i3() {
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

    public final void j(TLRPC.Document document) {
        i57.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        o12 o12Var = this.Y0;
        if (o12Var != null && document != null) {
            boolean isEmpty = o12Var.m1.isEmpty();
            o12Var.W();
            if (isEmpty) {
                o12Var.X(false);
            }
        }
    }

    public final void j0() {
        if (this.t0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new le0((z6c) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.p0(cn.M(28.0f));
            paint.setStrokeWidth(cn.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(uo6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.t0 = view;
            view.setOnClickListener(new sy1(this, (byte) 2));
            this.t0.setVisibility(8);
            this.q2.addView(this.t0, eff.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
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
        wx1 wx1Var;
        st3 st3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.v2) && (wx1Var = this.H3) != null && !wx1Var.B() && (((st3Var = this.m1) == null || !st3Var.q()) && !W0())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.w6 != z2) {
            if (z2) {
                cq7.w1(this.U).U1().b();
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
            scaleX.scaleY(f3).setInterpolator(k93.h).setDuration(420L).withEndAction(new uy1(this, z2, (byte) 1)).start();
            if (z2) {
                ud udVar = this.k2;
                Objects.requireNonNull(udVar);
                imageView.postDelayed(new td(udVar, (byte) 1), 220L);
                ss5 ss5Var = this.Q;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    this.Q = null;
                }
                if (cq7.g1().getInt("aihintshown", 0) < 3) {
                    ss5 ss5Var2 = new ss5(getContext(), 3);
                    this.Q = ss5Var2;
                    ss5Var2.r(true);
                    this.Q.v(uo6.M0(2131754989, null));
                    setHintGlass(this.Q);
                    this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cn.M(4.0f));
                    addView(this.Q, eff.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ss5 ss5Var3 = this.Q;
                    ss5Var3.u0 = new az1(this, ss5Var2, (byte) 1);
                    ss5Var3.d = 4000L;
                    ss5Var3.y();
                    cq7.g1().edit().putInt("aihintshown", cq7.g1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ss5 ss5Var4 = this.Q;
            if (ss5Var4 != null) {
                ss5Var4.f(true);
                this.Q = null;
            }
        }
    }

    public final void k(TLRPC.Document document) {
        b0();
        o12 o12Var = this.Y0;
        int i = o12Var.g1;
        i57.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = o12Var.n1.isEmpty();
        o12Var.n1 = i57.e0(i).k0(0, true);
        f94 f94Var = o12Var.C0;
        if (f94Var != null) {
            f94Var.f();
        }
        if (isEmpty) {
            o12Var.X(false);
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
            u02 u02Var = this.I0;
            if (u02Var != null) {
                editable = u02Var.getText();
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
                SharedPreferences g1 = cq7.g1();
                if (g1.getInt(sb2, 0) < 2) {
                    ss5 ss5Var = this.I6;
                    if (ss5Var == null || !ss5Var.c0 || this.J6 != z) {
                        g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
                        this.J6 = z;
                        ss5 ss5Var2 = this.I6;
                        if (ss5Var2 != null) {
                            ss5Var2.f(true);
                            this.I6 = null;
                        }
                        ss5 ss5Var3 = new ss5(getContext(), 3);
                        this.I6 = ss5Var3;
                        ss5Var3.s(13.0f);
                        setHintGlass(ss5Var3);
                        ss5Var3.r(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        ss5Var3.v(cn.W2(uo6.M0(i, null)));
                        addView(ss5Var3, eff.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        C1(ss5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.y(this, ss5Var3, (byte) 1));
                        ss5Var3.u0 = new az1(this, ss5Var3, (byte) 0);
                        ss5Var3.d = 3500L;
                        ss5Var3.y();
                    }
                }
            }
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (!arrayList.contains(imageView)) {
                arrayList.add(imageView);
                if (this.J8 && d7c.h1(this.N4)) {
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
        wx1 wx1Var = this.H3;
        if (wx1Var != null && fh2.V(wx1Var.e)) {
            b61.b0(wx1Var).f(cq7.w1(this.U).r4.w1.f(), new ky1(this, (byte) 13)).j();
        }
    }

    public final void l3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        f02 f02Var = this.j1;
        if (f02Var != null && f02Var.getWidth() > 0 && f02Var.getHeight() > 0 && f02Var.isShown()) {
            try {
                this.w8 = Bitmap.createBitmap(f02Var.getWidth(), f02Var.getHeight(), Bitmap.Config.ARGB_8888);
                f02Var.draw(new Canvas(this.w8));
                f02Var.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                int i = iArr2[0] - iArr[0];
                rectF2.set(i, iArr2[1] - iArr[1], i + f02Var.getWidth(), (iArr2[1] - iArr[1]) + f02Var.getHeight());
                rectF.set(rectF2);
                if (f02Var.a0) {
                    f02Var.g(rectF);
                    float e = f02Var.e();
                    rectF.left = e;
                    rectF.right = Math.max(e, f02Var.f());
                    rectF.offset(rectF2.left, rectF2.top);
                }
            } catch (Throwable unused) {
                this.w8 = null;
            }
        }
    }

    public final void m(boolean z) {
        wx1 wx1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        e02 e02Var = this.F6;
        if (e02Var != null) {
            cn.r(e02Var);
            this.F6 = null;
        }
        this.D6 = false;
        qd qdVar = this.A6;
        if (qdVar != null) {
            qdVar.e(false);
        }
        o();
        if (z && (wx1Var = this.H3) != null) {
            b61.b0(wx1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        u9d u9dVar = this.u1;
        if (u9dVar != null) {
            u9dVar.j("destroy", true);
            x9d x9dVar = u9dVar.h;
            if (x9dVar != null) {
                cn.F2(x9dVar);
                u9dVar.h = null;
            }
            j9d j9dVar = u9dVar.R;
            if (j9dVar != null) {
                cn.F2(j9dVar);
                u9dVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        st3 st3Var = this.m1;
        if (st3Var != null) {
            DictationAsr.t0(st3Var.q0);
            st3Var.n();
            av3 av3Var = st3Var.I;
            if (av3Var != null) {
                av3Var.a();
            }
            de2 de2Var = st3Var.e0;
            if (de2Var != null) {
                de2Var.f = null;
            }
            cn.F2(st3Var.s);
            cn.F2(st3Var.w);
            this.m1 = null;
        }
        pm9 pm9Var = this.l1;
        if (pm9Var != null) {
            pm9Var.W = true;
            a1d a1dVar = pm9Var.n;
            if (a1dVar != null) {
                a1dVar.t0(false);
                pm9Var.n.l0();
                pm9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            i57 e0 = i57.e0(this.U);
            long j2 = this.I3;
            wx1 wx1Var = this.H3;
            if (wx1Var != null && wx1Var.B4) {
                j = wx1Var.c();
            } else {
                j = 0;
            }
            long j3 = j;
            pm9 pm9Var2 = this.l1;
            if (pm9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = pm9Var2.getAudioLeft();
            }
            float f = audioLeft;
            pm9 pm9Var3 = this.l1;
            if (pm9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = pm9Var3.getAudioRight();
            }
            e0.f2(f, audioRight, j2, j3);
        }
        this.Q2 = true;
        v28.f(this.U).n(this, v28.n2);
        v28.f(this.U).n(this, v28.q2);
        v28.f(this.U).n(this, v28.r2);
        v28.f(this.U).n(this, v28.o2);
        v28.f(this.U).n(this, v28.d6);
        v28.f(this.U).n(this, v28.g4);
        v28.f(this.U).n(this, v28.p2);
        v28.f(this.U).n(this, v28.m2);
        v28.f(this.U).n(this, v28.s);
        v28.f(this.U).n(this, v28.t2);
        v28.f(this.U).n(this, v28.v2);
        v28.f(this.U).n(this, v28.g2);
        v28.f(this.U).n(this, v28.B0);
        v28.f(this.U).n(this, v28.K);
        v28.f(this.U).n(this, v28.p1);
        v28.f(this.U).n(this, v28.u2);
        v28.f(this.U).n(this, v28.U2);
        v28.f(this.U).n(this, v28.b3);
        v28.f(this.U).n(this, v28.o5);
        v28.f(this.U).n(this, v28.W3);
        v28.e().n(this, v28.r4);
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.A();
        }
        gz1 gz1Var = this.L0;
        if (gz1Var != null) {
            cn.r(gz1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cn.g3(new p9(this.G3, (byte) 1));
        }
        j5b j5bVar = this.e2;
        if (j5bVar != null) {
            j5bVar.setDelegate(null);
        }
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(long j) {
        long j2;
        k93 k93Var;
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new oy1(this, (byte) 0));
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
            k93Var = k93.j;
        } else {
            k93Var = k93.h;
        }
        valueAnimator3.setInterpolator(k93Var);
        this.R7.addListener(new pz1(this, (byte) 14));
        this.R7.start();
    }

    public final long n() {
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            return wx1Var.a();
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

    public final void n3(boolean z) {
        float f;
        float f2;
        f02 f02Var = this.j1;
        if (f02Var != null && (f02Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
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
            cn.h3(new gz1(this, (byte) 20), 120L);
        } catch (Throwable th) {
            this.G1 = false;
            throw th;
        }
    }

    public final void o1() {
        this.b3 = true;
        u9d u9dVar = this.u1;
        if (u9dVar != null) {
            u9dVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        gz1 gz1Var = new gz1(this, (byte) 12);
        this.i7 = gz1Var;
        cn.h3(gz1Var, 500L);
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
            e02 e02Var = this.P4;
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
                    l12 l12Var = this.z2;
                    if (l12Var != null && l12Var.getVisibility() != 8) {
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
                    o12 o12Var = this.Y0;
                    if (o12Var != null && o12Var.getVisibility() != 8) {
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
                    cq7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = cq7.f1().getInt("kbd_height_land3", cn.M(f));
                    this.q3 = i5;
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                wx1 wx1Var = this.H3;
                if (wx1Var != null && wx1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) wx1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                l12 l12Var2 = this.z2;
                if (l12Var2 != null) {
                    l12Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cn.E) {
                    cn.x1(this.I0);
                }
                j5b j5bVar = this.e2;
                if (j5bVar != null) {
                    this.s3 = i5;
                    j5bVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        gz1 gz1Var = new gz1(this, (byte) 3);
                        if (this.w) {
                            this.x = gz1Var;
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
                            this.Z0.addListener(new v5(this, gz1Var, (byte) 10));
                            cn.h3(e02Var, 50L);
                            rpVar.d();
                        }
                        requestLayout();
                    }
                }
                npd npdVar = this.d9;
                if (npdVar != null) {
                    ((qpd) npdVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                o12 o12Var2 = this.Y0;
                if (o12Var2 != null) {
                    if (i == 2 && !cn.D && !cn.E) {
                        this.y4 = false;
                        y12 y12Var = this.R3;
                        if (y12Var != null) {
                            y12Var.i(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (this.a3 && !this.r3 && !this.r4) {
                        this.a1 = true;
                        this.g4 = 0;
                        o12Var2.setShowing(false);
                        iz1 iz1Var = new iz1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            npd npdVar2 = this.d9;
                            o12 o12Var3 = this.Y0;
                            if (npdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(o12Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(o12Var3, property, o12Var3.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            rpVar.d();
                            this.Z0.addListener(new v5(this, iz1Var, (byte) 11));
                        } else {
                            z3 = false;
                            this.x = iz1Var;
                        }
                        cn.h3(e02Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        y12 y12Var2 = this.R3;
                        if (y12Var2 != null) {
                            y12Var2.i(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    }
                    this.a1 = z5;
                }
                l12 l12Var3 = this.z2;
                if (l12Var3 != null && l12Var3.getVisibility() == 0) {
                    if (i != 2 || cn.D || cn.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            npd npdVar3 = this.d9;
                            l12 l12Var4 = this.z2;
                            if (npdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(l12Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(l12Var4, property, l12Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new nz1(this, i, b));
                            rpVar.d();
                            cn.h3(e02Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    cq7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
                A2(true);
                npd npdVar4 = this.d9;
                if (npdVar4 != null) {
                    ((qpd) npdVar4).i(z2);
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

    public final float o3() {
        return k93.f.getInterpolation(Utilities.i((((float) (SystemClock.uptimeMillis() - this.u8)) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k02 k02Var = this.u0;
        if (k02Var != null) {
            k02Var.e = false;
            k02Var.dismiss();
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
        s02 s02Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 != -1 && (s02Var = this.q0) != null) {
            bi6 bi6Var = (bi6) s02Var.c.getLayoutManager();
            if (bi6Var != null) {
                bi6Var.g1(this.T8, this.U8);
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
        rz1 rz1Var = this.r2;
        int measuredHeight = rz1Var.getMeasuredHeight();
        cs0 cs0Var = this.p0;
        ImageView imageView2 = this.V0;
        tz1 tz1Var = this.U0;
        if (cs0Var != null && cs0Var.getTag() != null) {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams();
            int M = cn.M(10.0f);
            cs0 cs0Var2 = this.p0;
            if (cs0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = cs0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = cn.M(10.0f);
                cs0 cs0Var3 = this.p0;
                if (cs0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = cs0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            u02 u02Var = this.I0;
            if (u02Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) u02Var.getLayoutParams();
                int M3 = cn.M(57.0f);
                cs0 cs0Var4 = this.p0;
                if (cs0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = cs0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            k0a k0aVar = this.u2;
            if (k0aVar != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) k0aVar.getLayoutParams();
                int M4 = cn.M(57.0f);
                cs0 cs0Var5 = this.p0;
                if (cs0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = cs0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            qpa qpaVar = this.t0;
            if (qpaVar != null && qpaVar.getVisibility() == 0) {
                int i3 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin = cn.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cn.M(7.0f) + i3;
                }
                u02 u02Var2 = this.I0;
                if (u02Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) u02Var2.getLayoutParams()).leftMargin = cn.M(54.0f) + i3;
                }
                k0a k0aVar2 = this.u2;
                if (k0aVar2 != null) {
                    ((ViewGroup.MarginLayoutParams) k0aVar2.getLayoutParams()).leftMargin = cn.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin = cn.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cn.M(3.0f);
                }
                u02 u02Var3 = this.I0;
                if (u02Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) u02Var3.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
                k0a k0aVar3 = this.u2;
                if (k0aVar3 != null) {
                    ((ViewGroup.MarginLayoutParams) k0aVar3.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = cn.M(48.0f) + ((ViewGroup.MarginLayoutParams) tz1Var.getLayoutParams()).leftMargin;
            u02 u02Var4 = this.I0;
            if (u02Var4 != null) {
                ((ViewGroup.MarginLayoutParams) u02Var4.getLayoutParams()).leftMargin = cn.M(14.0f);
            }
            k0a k0aVar4 = this.u2;
            if (k0aVar4 != null) {
                ((ViewGroup.MarginLayoutParams) k0aVar4.getLayoutParams()).leftMargin = cn.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        by1 by1Var = this.o0;
        if (by1Var != null) {
            cs0 cs0Var6 = this.p0;
            if (cs0Var6 != null) {
                by1Var.setMeasuredButtonWidth(cs0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cn.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight > 0 && rz1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.l2;
                } else {
                    imageView = this.m2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + rz1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(k93.h).setDuration(420L).start();
            }
            ss5 ss5Var = this.Q;
            if (ss5Var != null) {
                ss5Var.setTranslationY((ss5Var.getTranslationY() + rz1Var.getMeasuredHeight()) - measuredHeight);
                k09.u(this.Q.animate().translationY(0.0f), k93.h, 420L);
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
        f02 f02Var = this.j1;
        if (f02Var != null) {
            ArrayList arrayList = f02Var.w;
            if (f02Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            f02Var.i0 = -1;
            arrayList.clear();
            h2d h2dVar = f02Var.x;
            if (h2dVar != null) {
                h2dVar.cancel(true);
                f02Var.x = null;
            }
            f02Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new oy1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        u02 u02Var;
        k0();
        st3 st3Var = this.m1;
        boolean z = true;
        if (st3Var != null && st3Var.s0 && st3Var.r == 1) {
            st3Var.w();
        }
        u02 u02Var2 = this.I0;
        if (u02Var2 != null && u02Var2.length() > 0) {
            qz1 qz1Var = this.Q4;
            qz1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = qz1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            if (this.E0) {
                f = 0.5f;
            }
            qz1 qz1Var2 = this.S4;
            qz1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = qz1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        if (!this.x3 || (u02Var = this.I0) == null || u02Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            o0();
            this.X6 = false;
            tz1 tz1Var = this.U0;
            if (tz1Var != null) {
                tz1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        u02 u02Var;
        this.b3 = false;
        if (cq7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cn.h3(new gz1(this, (byte) 6), jArr[i]);
            }
        }
        gz1 gz1Var = this.i7;
        if (gz1Var != null) {
            cn.r(gz1Var);
            this.i7 = null;
        }
        if (!N0() || !C()) {
            getVisibility();
            if (this.d3 && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
                this.d3 = false;
                y12 y12Var = this.R3;
                if (y12Var != null) {
                    y12Var.I0();
                }
                if (this.J2 == 0 && (u02Var = this.I0) != null) {
                    u02Var.requestFocus();
                }
                cn.I3(this.I0);
                if (!cn.D && !this.r3 && !cn.E) {
                    this.c4 = true;
                    e02 e02Var = this.j4;
                    cn.r(e02Var);
                    cn.h3(e02Var, 100L);
                }
            }
        }
    }

    public final void p2() {
        y12 y12Var = this.R3;
        if ((y12Var == null || !y12Var.d()) && im3.y(this.I3)) {
            TLRPC.Chat O0 = cq7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            b61 b0 = b61.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (fh2.p(O0)) {
                sb.append(uo6.M0(2131745163, null));
            }
            if (fh2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745160, null));
            }
            if (fh2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745161, null));
            }
            if (fh2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745164, null));
            }
            if (fh2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745165, null));
            }
            if (fh2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745159, null));
            }
            if (fh2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745162, null));
            }
            if (fh2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745166, null));
            }
            b0.G(2131624133, 3, uo6.a0("SendPlainTextRestrictionHint", null, 2131745148, sb.toString())).j();
        }
    }

    public final boolean p3() {
        if (this.g1 && this.W2) {
            return true;
        }
        return false;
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof e22) && SystemClock.uptimeMillis() > this.K1) {
            e22 e22Var = (e22) getSendButtonInternal();
            e22Var.t0.f(true, 0.0f);
            e22Var.invalidate();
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
            st3 st3Var = this.m1;
            if (st3Var == null || !st3Var.q()) {
                if (this.D0 && !this.o9 && b6f.a(getContext())) {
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

    public final long q3(String str, Runnable runnable) {
        long j;
        hr1 hr1Var;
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
                    hr1Var = new hr1(this, str, runnable, (byte) 6);
                    if (j > 0 && runnable != null) {
                        hr1Var.run();
                        return j;
                    }
                    cn.h3(hr1Var, j);
                    return j;
                }
            }
            I();
            hr1Var = new hr1(this, str, runnable, (byte) 6);
            if (j > 0) {
            }
            cn.h3(hr1Var, j);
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

    public final void r() {
        float min;
        float i;
        yi9 yi9Var;
        yi9 yi9Var2;
        yi9 yi9Var3 = this.k1;
        if (yi9Var3 != null && yi9Var3.getAnimatedDrawable() == this.G5) {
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
                this.k1.setPivotX(yi9Var.getWidth() / 2.0f);
                this.k1.setPivotY((yi9Var2.getHeight() / 2.0f) + M);
                this.k1.setRotation(f4);
                if (this.l1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + cn.M(3.0f);
                    pm9 pm9Var = this.l1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    ceb cebVar = pm9Var.L0;
                    cebVar.S = sin;
                    cebVar.T = cos;
                    pm9Var.invalidate();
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
        ofFloat.addUpdateListener(new oy1(this, (byte) 14));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(k93.g);
        this.V6.start();
    }

    public final void r1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        y12 y12Var = this.R3;
        if (y12Var != null) {
            y12Var.l1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.M(72.0f);
            boolean z = this.Z3;
            ep0 ep0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        ep0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.Z3 = true;
                if (this.Y3) {
                    ep0Var.a(true, false);
                }
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || cq7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ss5 ss5Var = new ss5(getContext(), 3);
        this.R = ss5Var;
        ss5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(uo6.a0(null, null, 2131743871, nx4.h(this.U, this.I3)));
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, eff.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ss5 ss5Var2 = this.R;
        ss5Var2.u0 = new gz1(this, (byte) 5);
        ss5Var2.d = 8000L;
        ss5Var2.y();
        cq7.g1().edit().putInt("channelsuggesthint2", cq7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void r3() {
        String str;
        vu3 vu3Var;
        if (this.u1 != null && !this.S && !im3.B(this.I3)) {
            ?? obj = new Object();
            u9d u9dVar = this.u1;
            fj2 fj2Var = new fj2(obj, (byte) 15);
            if (u9dVar.Q && u9dVar.c == 2) {
                if (u9dVar.L != null) {
                    u9dVar.h(true);
                }
                if (!cq7.g1().getBoolean("voice_field_save_text", true)) {
                    fj2Var.a(null);
                } else {
                    n7 n7Var = u9dVar.e0;
                    if (n7Var == null && u9dVar.m0 == null && (vu3Var = u9dVar.f) != null) {
                        u9dVar.f = null;
                        if (gqf.a == u9dVar) {
                            gqf.a = null;
                        }
                        jt3 jt3Var = u9dVar.d;
                        if (jt3Var != null) {
                            jt3Var.d();
                        }
                        u9dVar.K = vu3Var;
                        u9dVar.L = fj2Var;
                        vu3Var.p();
                        cn.h3(u9dVar.M, 1200L);
                        rk4.b("VoiceLive: field: sent while listening, waiting for the last words");
                    } else {
                        if (n7Var != null && n7Var.getText() != null) {
                            str = u9dVar.e0.getText().toString();
                        } else {
                            str = u9dVar.n;
                        }
                        fj2Var.a(u9dVar.n(0L, -1L, str));
                    }
                }
                MediaController.x().L1 = obj;
            }
        }
    }

    public final boolean s0() {
        st3 st3Var;
        u02 u02Var;
        if (!this.c7) {
            if (this.o1 && (st3Var = this.m1) != null && st3Var.r() && !this.x3) {
                if ((!this.m1.s() || this.m1.r == 2) && (u02Var = this.I0) != null && u02Var.length() > 0) {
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
        cq7.g1().edit().putInt("aihintshown", 3).apply();
        cq7.w1(this.U).U1().b();
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            j = wx1Var.a();
        } else {
            j = this.I3;
        }
        if (this.v2) {
            if (this.w2 != null) {
                a1 a1Var = new a1(getContext(), this.N4);
                a1Var.k1(this.w2);
                a1Var.e2 = new kz1(this, (byte) 1);
                lz1 lz1Var = new lz1(this, j, (byte) 0);
                a1Var.f2 = j;
                a1Var.i2 = lz1Var;
                a1Var.show();
                return;
            }
            return;
        }
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return;
        }
        t1(u02Var.getText(), new kz1(this, (byte) 2));
    }

    public final void s2(boolean z, boolean z2) {
        boolean z3;
        if (this.y2 != null && !this.X3 && getVisibility() == 0) {
            rz1 rz1Var = this.i1;
            if ((rz1Var == null || rz1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.r3 && !Z0()) {
                u1();
                gz1 gz1Var = this.c0;
                if (gz1Var != null) {
                    cn.r(gz1Var);
                }
                gz1 gz1Var2 = new gz1(this, (byte) 21);
                this.c0 = gz1Var2;
                cn.h3(gz1Var2, 200L);
                return;
            }
            this.Y3 = true;
            this.X3 = true;
            if (this.Z3) {
                this.g9.a(true, z);
                if (z3) {
                    u02 u02Var = this.I0;
                    if (u02Var != null) {
                        u02Var.requestFocus();
                    }
                    u1();
                    return;
                }
                return;
            }
            return;
        }
        rz1 rz1Var2 = this.i1;
        if ((rz1Var2 == null || rz1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
            u1();
        }
    }

    public final boolean s3() {
        u02 u02Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((u02Var = this.I0) == null || u02Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(jv6 jv6Var) {
        O1(jv6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        vz1 vz1Var = this.p2;
        if (vz1Var != null) {
            vz1Var.setTranslationX(f);
        }
    }

    public void setButtons(qh7 qh7Var) {
        Q1(qh7Var, true, true);
    }

    public void setCaption(String str) {
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.V2 = chatFull;
        o12 o12Var = this.Y0;
        if (o12Var != null) {
            o12Var.setChatInfo(chatFull);
        }
        f22 f22Var = this.J0;
        if (f22Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            f22Var.b = z;
            f22Var.invalidate();
        }
        if (fh2.i0(chatFull)) {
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

    public void setDelegate(y12 y12Var) {
        this.R3 = y12Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        F2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new sy1(this, (byte) 6));
            TextPaint textPaint = null;
            this.x2.setContentDescription(uo6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).start();
            this.g0 = cq7.w1(this.V.a).x1();
            u02 u02Var = this.I0;
            if (u02Var != null) {
                textPaint = u02Var.getPaint();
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
            r7c r7cVar = this.h2;
            if (r7cVar != null) {
                r7cVar.setVisibility(8);
            }
            vz1 vz1Var = this.j2;
            if (vz1Var != null) {
                this.n2 = 0.0f;
                vz1Var.setAlpha(0.0f);
                vz1Var.setScaleX(0.5f);
                vz1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            d02 d02Var = this.B2;
            if (d02Var != null) {
                d02Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        c02 c02Var = this.N0;
        if (c02Var != null) {
            c02Var.setEffect(j);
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
                    ky1 ky1Var = new ky1(this, (byte) 29);
                    this.K2 = ky1Var;
                    cn.h3(ky1Var, 600L);
                    return;
                }
                return;
            }
            u02 u02Var = this.I0;
            if (u02Var != null && u02Var.isFocused()) {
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

    public void setInAppInsetsController(npd npdVar) {
        this.d9 = npdVar;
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
            onLongClickListener = new qy1(this, (byte) 1);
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
        cq7.w1(this.U);
        boolean z = e41.a;
        this.w2 = richMessage;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            h22 h22Var = this.c1;
            if (h22Var != null) {
                h22Var.setExternalFrameClock(z);
            }
            d22 d22Var = this.d2;
            if (d22Var != null) {
                d22Var.f = z;
                System.currentTimeMillis();
                d22Var.h = -1L;
                d22Var.invalidate();
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.K = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
            n nVar = this.U7;
            if (nVar != null && nVar.d) {
                nVar.invalidate();
            }
        }
    }

    public void setSelection(int i) {
        u02 u02Var = this.I0;
        if (u02Var == null) {
            return;
        }
        u02Var.setSelection(i, u02Var.length());
    }

    public void setSideButtonsForAttach(z22 z22Var) {
        r7c r7cVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        z22 z22Var2 = this.e9;
        if (z22Var2 != z22Var) {
            if (z22Var2 != null) {
                z22Var2.e(0, false, true);
            }
            this.e9 = z22Var;
            vz1 vz1Var = this.j2;
            if (vz1Var != null && (r7cVar = this.h2) != null && r7cVar.getVisibility() != 0) {
                if (z22Var != null && X0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z22Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z22Var != null) {
                    if (z && !s3()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z22Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = vz1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(k93.h).setDuration(320L);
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
        S2();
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
        u02 u02Var = this.I0;
        if (u02Var != null) {
            u02Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(d57 d57Var) {
        TL_stories.StoryItem storyItem;
        pma pmaVar;
        boolean z;
        long i2;
        File file;
        File file2;
        String str;
        String str2;
        if (d57Var != null) {
            boolean z2 = d57Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            y12 y12Var = this.R3;
            if (y12Var != null) {
                storyItem = y12Var.x0();
            } else {
                storyItem = null;
            }
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            qh7 qh7Var = this.L3;
            qh7 threadMessage = getThreadMessage();
            int i3 = this.y3;
            wx1 wx1Var = this.H3;
            if (wx1Var != null) {
                pmaVar = wx1Var.e7();
            } else {
                pmaVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            fk7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                d57 d57Var2 = x.F1;
                z = true;
                if (d57Var2 != null && (str2 = d57Var.a) != null && str2.equals(d57Var2.a)) {
                    x.F1 = d57Var;
                    x.i1 = i3;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pmaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                } else if (x.z1 != null && x.z1.b() && x.h1 != null && (file2 = x.k1) != null && (str = d57Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    x.i1 = i3;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pmaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    v28.f(x.j1).k(v28.q2, new Object[0]);
                    v28.f(x.j1).k(v28.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(d57Var.d), Float.valueOf(d57Var.e));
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
                i2 = qh7.i2(i, threadMessage.k, false, false);
            }
            if (d57Var.a == null) {
                file = null;
            } else {
                file = new File(d57Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j2 = d57Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = d57Var.c;
                    x.F1 = d57Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i3;
                    x.m1 = j;
                    long j3 = i2;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = qh7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = pmaVar;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = xwa.p();
                    x.h1.user_id = yuc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    xwa.z();
                    x.k1 = file3;
                    Set set = n90.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n90.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new m50(org.telegram.messenger.a.b, mk4.B(1), new w07(x));
                        if (x.z1.c(d57Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        rk4.e("AudioRecorderV2 draft restore failed", e);
                        i57.e0(i).F1(j, j3, null);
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
            rk4.d("voice draft is unusable: path=" + d57Var.a + ", durationMs=" + d57Var.b);
            i57.e0(i).F1(j, i2, null);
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
        vi9 vi9Var;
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
        f02 f02Var = this.j1;
        if (f02Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) f02Var.getLayoutParams();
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
        yi9 yi9Var = this.k1;
        if (yi9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yi9Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    vi9 vi9Var2 = new vi9(2131623977, cn.M(28.0f), cn.M(28.0f), false, null);
                    this.G5 = vi9Var2;
                    vi9Var2.F(true);
                }
                vi9Var = this.G5;
            } else {
                vi9Var = this.H5;
            }
            if (vi9Var != null && this.k1.getAnimatedDrawable() != vi9Var) {
                this.k1.setAnimation(vi9Var);
                if (vi9Var == this.G5) {
                    z3 = false;
                }
                vi9Var.q0 = z3;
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
        rz1 rz1Var = this.i1;
        if (z2) {
            i3 = cn.M(44.0f);
        } else {
            i3 = 0;
        }
        rz1Var.setMinimumHeight(i3);
        if (z2) {
            this.l1.setNewStyleDelegate(new h02(this));
            if (this.V1 == null) {
                dad dadVar = new dad(getContext(), this.N4, new i02(this));
                this.V1 = dadVar;
                this.i1.addView(dadVar, eff.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            i2(false, false);
            b2(z);
            cn.r(wdVar);
            cn.h3(wdVar, 700L);
            return;
        }
        b2(false);
        this.l1.setNewStyleDelegate(null);
        dad dadVar2 = this.V1;
        if (dadVar2 != null) {
            this.i1.removeView(dadVar2);
            this.V1 = null;
        }
    }

    public final void t0() {
        float f;
        de2 I0;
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

    public final void t1(CharSequence charSequence, cxc cxcVar) {
        long j;
        boolean z;
        if (this.I0 == null) {
            return;
        }
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            j = wx1Var.a();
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
        a1Var.J0 = new mz1(this, z, (byte) 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new gz1(this, (byte) 26);
        a1Var.d2 = new uw1(this, cxcVar, (byte) 1);
        if (this.R2 != null) {
            z2 = true;
        }
        a1Var.j1(j, z2, new lz1(this, j, (byte) 1));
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
        ofFloat2.setInterpolator(k93.h);
        ofFloat2.setDuration(250L);
        boolean z = xwa.a;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        u3();
    }

    public final void t3(int i) {
        byte b;
        if (!this.o1) {
            if (this.u1 != null || cq7.g1().getBoolean("asr_live_text", true)) {
                u9d u9dVar = this.u1;
                if (u9dVar != null && u9dVar.Q && ((b = u9dVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        cn.g3(new ky1(this, (byte) 10));
                        return;
                    }
                    u9dVar.j("field: record state " + i, true);
                } else if (u9dVar != null && u9dVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        u9dVar.j("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (u9dVar != null) {
                        u9dVar.j("record state " + i, true);
                    }
                } else {
                    cn.g3(new ky1(this, (byte) 10));
                }
            }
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
        this.n = z3(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cn.V1(0.55f, 1.0f, y50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - k93.h.getInterpolation(i)) * (-20.0f));
    }

    public void u1() {
        if ((!N0() || !C()) && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            y12 y12Var = this.R3;
            if (y12Var != null) {
                y12Var.I0();
            }
            u02 u02Var = this.I0;
            if (u02Var != null && !cn.I3(u02Var)) {
                this.I0.clearFocus();
                this.I0.requestFocus();
            }
        }
    }

    public final boolean u2() {
        TLRPC.EncryptedChat encryptedChat;
        wx1 wx1Var = this.H3;
        if (wx1Var != null) {
            encryptedChat = wx1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && cn.Z0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    public final void u3() {
        if ((this.u1 != null || fqf.a()) && !this.Q2 && !this.o1) {
            G0().v();
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        z6c z6cVar = this.N4;
        try {
            u02 u02Var = this.I0;
            if (u02Var != null) {
                f8c.l(u02Var, 34, d7c.Ge, z6cVar);
                f8c.v(this.I0, d7c.He, z6cVar);
                f8c.y(this.I0, d7c.gg, z6cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(d7c.Mf));
            }
            f22 f22Var = this.J0;
            if (f22Var != null) {
                ((q4b) f22Var.c).setTextColor(M0(d7c.Fl));
                f22Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(d7c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            c02 c02Var = this.N0;
            if (c02Var != null && this.O0 != 0 && c02Var.getBackground() != null) {
                if (this.K0 == Integer.MAX_VALUE && !f1()) {
                    i2 = d7c.Fl;
                } else {
                    i2 = d7c.Je;
                }
                int M0 = M0(i2);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    d7c.G1(c02Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        M();
        st3 st3Var = this.m1;
        if (st3Var != null) {
            st3Var.P();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        d22 d22Var = this.d2;
        if (d22Var != null) {
            d22Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        h22 h22Var = this.c1;
        if (h22Var != null && (textPaint = h22Var.J) != null) {
            textPaint.setColor(h22Var.P.M0(d7c.A6));
        }
        f02 f02Var = this.j1;
        if (f02Var != null) {
            f02Var.e.setColor(d7c.v0(null, d7c.U6, false));
            f02Var.P = 0;
            i2d i2dVar = f02Var.T;
            if (i2dVar != null) {
                i2dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(d7c.j7));
            } else {
                numberTextView.setTextColor(M0(d7c.s6));
            }
        }
        M0(d7c.Nf);
        s02 s02Var = this.q0;
        if (s02Var != null) {
            s02Var.d.setColor(d7c.v0(null, d7c.rj, false));
            ho0 ho0Var = s02Var.r;
            if (ho0Var != null) {
                ho0Var.updateColors();
            }
            s02Var.invalidate();
        }
        l12 l12Var = this.z2;
        if (l12Var != null) {
            l12Var.d();
        }
        if (this.e1) {
            i = M0(d7c.Fl);
        } else {
            i = -1;
        }
        a02 a02Var = this.f1;
        if (a02Var != null && (!this.N8 || i != this.L8)) {
            this.N8 = true;
            this.L8 = i;
            a02Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int M02 = M0(d7c.c6);
        if (!this.O8 || M02 != this.M8) {
            this.O8 = true;
            this.M8 = M02;
            tz1 tz1Var = this.U0;
            if (tz1Var != null) {
                tz1Var.setBackground(d7c.d0(M02, 1, -1));
            }
            ImageView imageView = this.V0;
            if (imageView != null) {
                int M = cn.M(1.0f);
                int M2 = cn.M(3.0f);
                imageView.setBackground(d7c.U(cn.M(19.0f), M02, M, M2, M, M2));
            }
        }
    }

    public final void v(cpa cpaVar) {
        y12 y12Var = this.R3;
        if (y12Var != null) {
            cpaVar.H = y12Var.x0();
            cpaVar.J = this.R3.K();
        }
    }

    public final boolean v0() {
        if (DictationAsr.Z() && this.H3 != null && this.I0 != null) {
            if ((!this.W2 || !this.g1) && this.C0 && !this.o1) {
                if (!fqf.a() || !cq7.g1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void v1() {
        int i;
        if (!N0() || !C()) {
            wx1 wx1Var = this.H3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(wx1Var)) {
                if (!cn.D && !cn.E && ((wx1Var == null || !wx1Var.isInBubbleMode()) && !this.b3)) {
                    i = 2;
                } else {
                    i = 0;
                }
                o2(i, 0, true, true);
                y12 y12Var = this.R3;
                if (y12Var != null) {
                    y12Var.I0();
                }
                u02 u02Var = this.I0;
                if (u02Var != null) {
                    u02Var.requestFocus();
                }
                cn.I3(this.I0);
                if (this.b3) {
                    this.d3 = true;
                } else if (!cn.D && !this.r3 && !cn.E) {
                    if (wx1Var == null || !wx1Var.isInBubbleMode()) {
                        this.c4 = true;
                        o12 o12Var = this.Y0;
                        if (o12Var != null) {
                            o12Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        e02 e02Var = this.j4;
                        cn.r(e02Var);
                        cn.h3(e02Var, 100L);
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
            k0a k0aVar = this.u2;
            if (k0aVar != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) k0aVar.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        rz1 rz1Var;
        float f3 = 0.0f;
        if (i == 0) {
            dad dadVar = this.V1;
            if (dadVar != null) {
                dadVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (rz1Var = this.i1) != null && rz1Var.getVisibility() == 0) {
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
                ama amaVar = this.M0;
                amaVar.setAlpha(f);
                amaVar.setScaleX(cn.V1(0.5f, 1.0f, f));
                amaVar.setScaleY(cn.V1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                amaVar.setVisibility(i2);
            } else if (i == 3) {
                float V1 = cn.V1(1.0f, 0.79f, f);
                rz1 rz1Var2 = this.s2;
                rz1Var2.setScaleX(V1);
                rz1Var2.setScaleY(cn.V1(1.0f, 0.79f, f));
                float V12 = cn.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(cn.V1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                c02 c02Var = this.N0;
                if (c02Var != null) {
                    c02Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, qh7 qh7Var, qh7 qh7Var2, at1 at1Var) {
        wx1 wx1Var;
        int i;
        TLRPC.User b2;
        int i2 = 0;
        if (keyboardButtonProto != null && qh7Var2 != null && ((wx1Var = this.H3) == null || wx1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) i0c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            pma pmaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                cn.g(tL_inlineButtonTypeCopy.copy_text);
                b61.b0(wx1Var).i(uo6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    cpa b = cpa.b(tL_keyboardButton.text, this.I3, qh7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (wx1Var != null) {
                        pmaVar = wx1Var.e7();
                    }
                    b.K = pmaVar;
                    b.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    epa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (k31.A(tL_inlineButtonTypeUrl.url)) {
                    k31.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, at1Var);
                    return true;
                }
                el.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, at1Var, null, this.N4);
                return true;
            } else if (i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                wx1Var.dc(2, qh7Var2);
                return true;
            } else if (i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) i0c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                wx1Var.ua();
                d71 d71Var = wx1Var.c2;
                if (d71Var != null) {
                    d71Var.e2 = false;
                    d71Var.E2.setVisibility(8);
                    d71Var.f1(false, bool);
                    return false;
                }
            } else if (i0c.b(keyboardButtonProto)) {
                TLRPC.Message message = qh7Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                m12 m12Var = new m12(this, qh7Var2, j2, keyboardButtonProto, qh7Var, cq7.w1(this.U).b2(Long.valueOf(j)));
                if (!fmf.b(this.U, j2) && !cq7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                    el.n(wx1Var, cq7.w1(this.U).b2(Long.valueOf(this.I3)), new gj2(this, m12Var, j2, (byte) 16), null);
                    return true;
                }
                m12Var.run();
                return true;
            } else if (i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = uo6.M0(2131744979, "ShareYouLocationTitle");
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131744981, "ShareYouLocationInfo");
                alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new eg(this, qh7Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                wx1Var.showDialog(efVar);
                return true;
            } else if (!i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!wx1Var.cb(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = qh7Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User b22 = cq7.w1(this.V.a).b2(Long.valueOf(j3));
                            if (b22 != null) {
                                setFieldText("@" + lvc.p(b22) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle k = pl4.k(1, "onlySelect", "dialogsType", true);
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
                            eq3 eq3Var = new eq3(k);
                            eq3Var.H2 = new eg(this, qh7Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            wx1Var.presentFragment(eq3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (cq7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        wx1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && qh7Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                b2 = getParentFragment().j();
                            } else {
                                b2 = cq7.w1(this.U).b2(Long.valueOf(this.I3));
                            }
                            TLRPC.User user = b2;
                            if (user != null) {
                                q53.e(getContext(), this.U, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new fx0(this, qh7Var2, tL_buttonTypeRequestPeer, user, false, (byte) 3), this.N4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            ry1 ry1Var = new ry1(this, qh7Var2, tL_buttonTypeRequestPeer);
                            wv7 wv7Var = wv7.o2;
                            org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                            if (R == null || wv7.o2 != null) {
                                return false;
                            }
                            wv7 wv7Var2 = new wv7(R, i, bool2, bool3, ry1Var);
                            wv7Var2.show();
                            wv7.o2 = wv7Var2;
                            return false;
                        } else {
                            Bundle k2 = pl4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = qh7Var2.k;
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
                                rk4.g(e, true);
                            }
                            eq3 eq3Var2 = new eq3(k2);
                            eq3Var2.H2 = new ry1(this, qh7Var2, tL_buttonTypeRequestPeer);
                            wx1Var.presentFragment(eq3Var2);
                            return false;
                        }
                    } else {
                        rk4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                epa.B(this.U).m0(true, qh7Var2, keyboardButtonProto, null, null, wx1Var);
                return true;
            }
        }
        return false;
    }

    public final void w1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.w1():void");
    }

    public final void w2() {
        rz1 rz1Var;
        boolean z;
        TL_agent.settings settingsVar;
        if (this.I0 != null && (rz1Var = this.q2) != null) {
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
                rz1Var.addView(this.j7, eff.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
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
        pm9 pm9Var;
        int i;
        this.X1 = f;
        pm9 pm9Var2 = this.l1;
        int i2 = 0;
        if (pm9Var2 != null) {
            pm9Var2.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = cn.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(cn.M(17.0f));
            this.l1.setPivotY(pm9Var.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-cn.M(20.0f)) * f);
            pm9 pm9Var3 = this.l1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            pm9Var3.setVisibility(i);
        }
        dad dadVar = this.V1;
        if (dadVar != null) {
            dadVar.setModeProgress(f);
            dad dadVar2 = this.V1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            dadVar2.setVisibility(i2);
        }
    }

    public final void x0() {
        CharSequence textToUse;
        uh7 uh7Var;
        fk7 b;
        TLRPC.Chat chat;
        int i;
        fk7 b2;
        qh7 qh7Var = this.R2;
        if (qh7Var != null) {
            boolean D5 = qh7Var.D5();
            wx1 wx1Var = this.H3;
            if (D5 && !fh2.z(this.U, 24, qh7.E0(this.R2.k))) {
                if (wx1Var == null || (b2 = wx1Var.C5) == null) {
                    b2 = fk7.b(this.R2.k.suggested_post);
                }
                if (!zfb.R(this.U, b2.a)) {
                    if (wx1Var != null) {
                        wx1Var.Ic(b2);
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
                if (!cq7.w1(this.U).S3() && cq7.w1(this.U).r4.w1.f() > this.h0) {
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
                    cn.h3(new ky1(this, (byte) 1), 200L);
                }
            }
            u02 u02Var = this.I0;
            if (u02Var == null) {
                textToUse = "";
            } else {
                textToUse = u02Var.getTextToUse();
            }
            qh7 qh7Var2 = this.R2;
            if (qh7Var2 == null || qh7Var2.D != 19) {
                textToUse = cn.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cn.E3(-3.0f, this.I0, null);
                    sz0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Z = i57.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                qh7 qh7Var3 = this.R2;
                qh7Var3.y1 = charSequenceArr[0];
                qh7Var3.z1 = Z;
                qh7Var3.A1 = this.Q3;
                if (wx1Var != null && (chat = wx1Var.e) != null && (((i = qh7Var3.D) == 0 || i == 19) && !fh2.m(chat))) {
                    qh7 qh7Var4 = this.R2;
                    qh7Var4.A1 = false;
                    TLRPC.Message message = qh7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (wx1Var != null && (uh7Var = wx1Var.B5) != null) {
                    if (wx1Var.c6 instanceof TLRPC.TL_webPagePending) {
                        qh7 qh7Var5 = this.R2;
                        qh7Var5.A1 = false;
                        int i2 = qh7Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            qh7Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = uh7Var.v;
                        qh7 qh7Var6 = this.R2;
                        if (webPage != null) {
                            qh7Var6.A1 = false;
                            TLRPC.Message message2 = qh7Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = wx1Var.B5.v;
                        } else {
                            qh7Var6.A1 = false;
                            int i3 = qh7Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = qh7Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.R2.k;
                    uh7 uh7Var2 = wx1Var.B5;
                    message4.invert_media = uh7Var2.r;
                    if (uh7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = uh7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    qh7 qh7Var7 = this.R2;
                    qh7Var7.A1 = false;
                    int i4 = qh7Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = qh7Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.R2.D5()) {
                    cpa a = cpa.a(qh7.E0(this.R2.k), this.R2.y1.toString());
                    if (wx1Var == null || (b = wx1Var.C5) == null) {
                        b = fk7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = im3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.C2();
                    qh7 qh7Var8 = this.R2;
                    a.r = qh7Var8;
                    a.D = qh7Var8;
                    boolean z2 = qh7Var8.I0() instanceof TLRPC.TL_document;
                    qh7 qh7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) qh7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = qh7Var9.k.media;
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
                    epa.B(this.U).q0(a);
                } else {
                    epa B = epa.B(this.U);
                    qh7 qh7Var10 = this.R2;
                    B.s(qh7Var10, null, null, null, null, null, null, null, false, qh7Var10.C2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        wx1 wx1Var;
        if (this.I0 != null && (wx1Var = this.H3) != null) {
            cq7.w1(this.U);
            boolean z = e41.a;
            kx9 kx9Var = new kx9(str);
            kx9Var.h = charSequence;
            kx9Var.n = charSequence2;
            kx9Var.setResourceProvider(this.N4);
            kx9Var.N = wx1Var;
            kx9Var.s = wx1Var.Y;
            kx9Var.w = wx1Var.e0;
            kx9Var.P = new ky1(this, (byte) 20);
            kx9Var.O = new ky1(this, (byte) 21);
            wx1Var.presentFragment(kx9Var);
        }
    }

    public final void x2() {
        boolean z;
        c02 c02Var = this.N0;
        if (c02Var != null) {
            if (sd.b(this.U, n()) != null) {
                z = true;
            } else {
                z = false;
            }
            qd qdVar = this.A6;
            if (qdVar == null) {
                if (z) {
                    qdVar = new qd(c02Var);
                    this.A6 = qdVar;
                    c02Var.k0 = qdVar;
                    c02Var.m0 = this;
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

    public boolean y() {
        return false;
    }

    public final void y0(Canvas canvas, boolean z) {
        if (!this.l6) {
            return;
        }
        int z2 = (int) pl4.z(1.0f, this.p6, d7c.c3.getIntrinsicHeight(), this.L2);
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
        }
        int intrinsicHeight = d7c.c3.getIntrinsicHeight() + z2;
        if (z) {
            d7c.c3.setAlpha((int) (this.p6 * 255.0f));
            d7c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
            d7c.c3.draw(canvas);
        }
        int M0 = M0(d7c.De);
        Paint paint = this.o6;
        paint.setColor(M0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void y1() {
        ky1 ky1Var = new ky1(this, (byte) 4);
        if (!fmf.b(this.U, this.I3) && !cq7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            el.n(this.H3, cq7.w1(this.U).b2(Long.valueOf(this.I3)), new bl1(this, ky1Var, (byte) 25), new ky1(this, (byte) 5));
            return;
        }
        ky1Var.run();
    }

    public final void y2() {
        float f;
        vz1 vz1Var = this.j2;
        if (vz1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        c02 c02Var = this.N0;
        if (c02Var != null) {
            f = c02Var.getAlpha() * (-y50.d(56.0f, c02Var.l(), 0));
        } else {
            f = 0.0f;
        }
        vz1Var.setTranslationX(f2 + f);
    }

    public final AnimatorSet y3() {
        a02 a02Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (z && (a02Var = this.f1) != null) {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            a02Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(a02Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(a02Var, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(a02Var, property, 0.6f, 1.0f));
            animatorSet.addListener(new p01(a02Var, (byte) 13));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, property, 0.6f, 1.0f));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(k93.g);
        return animatorSet;
    }

    public final void z() {
        if (this.Y0.getParent() == null) {
            npd npdVar = this.d9;
            ViewGroup viewGroup = this.f2;
            o12 o12Var = this.Y0;
            if (npdVar == null) {
                viewGroup.addView(o12Var);
            } else {
                viewGroup.addView(o12Var, eff.c(-1.0f, -1));
            }
        }
    }

    public final boolean z0(Canvas canvas, uwc uwcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) uwcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) uwcVar.run()).booleanValue();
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
        r7c r7cVar = this.h2;
        if (r7cVar != null) {
            r7cVar.setTranslationX(this.H + this.y + this.X8);
            if (SystemClock.uptimeMillis() < this.W8) {
                f = 0.0f;
            } else {
                f = this.I * this.J;
            }
            r7cVar.setAlpha(f);
            if (r7cVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            r7cVar.setVisibility(i);
            vz1 vz1Var = this.j2;
            if (vz1Var != null && this.n6) {
                vz1Var.setAlpha(this.n2 * this.J);
            }
        }
        d02 d02Var = this.B2;
        if (d02Var != null) {
            d02Var.setTranslationX(d02Var.a);
        }
    }

    @Override
    public r04 getEditField() {
        return this.I0;
    }

    @Override
    public wx1 getParentFragment() {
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
    public final void u0(float f, int i) {
    }
}
