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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class ChatActivityEnterView extends FrameLayout implements ss7, bqa, i7b, zhb, ka4, tue {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final t43 z9 = new t43(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public cn0 A5;
    public od A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public dx1 B2;
    public boolean B3;
    public final g B4;
    public final jri B5;
    public pp3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public vw1 C2;
    public boolean C3;
    public final ep C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public ay1 D5;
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
    public ex1 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public a79 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final bx1 H2;
    public final wu1 H3;
    public Drawable H4;
    public a79 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public ux1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public wj5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final cz1 J0;
    public t43 J1;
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
    public jv1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public fw1 L0;
    public boolean L1;
    public int L2;
    public z77 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final i8a M0;
    public boolean M1;
    public mf9 M2;
    public z77 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final cx1 N0;
    public en0 N1;
    public Editable N2;
    public nu1 N3;
    public final wue N4;
    public float N5;
    public bp3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public t8d O;
    public int O0;
    public cn0 O1;
    public boolean O2;
    public z77 O3;
    public final boolean O4;
    public oya O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public wj5 P;
    public w97 P0;
    public cn0 P1;
    public boolean P2;
    public tcd P3;
    public final ex1 P4;
    public float P5;
    public cxf P6;
    public ValueAnimator P7;
    public l00 P8;
    public wj5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final qw1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public wx5 Q8;
    public wj5 R;
    public px1 R0;
    public float R1;
    public z77 R2;
    public vy1 R3;
    public final qw1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public qy1 S3;
    public final qw1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public lnb T2;
    public TLRPC.TL_document T3;
    public final qw1 T4;
    public float T5;
    public boolean T6;
    public mnf T7;
    public int T8;
    public int U;
    public final tw1 U0;
    public final int[] U1;
    public uh2 U2;
    public String U3;
    public final qw1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public l5 V;
    public final ImageView V0;
    public exf V1;
    public lqb V2;
    public z77 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public cn0 V7;
    public bm6 V8;
    public boolean W;
    public vw1 W0;
    public boolean W1;
    public boolean W2;
    public bmf W3;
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
    public ny1 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public final RectF Y7;
    public final Paint Y8;
    public AnimatorSet Z0;
    public final ud Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final jv1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public z77 a4;
    public float a5;
    public boolean a6;
    public final ex1 a7;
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
    public final un b9;
    public c8 c;
    public fw1 c0;
    public ez1 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final un c9;
    public LinearLayout d;
    public xi1 d0;
    public final a d1;
    public az1 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public a79 d7;
    public final int[] d8;
    public vbg d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final cqa e2;
    public z77 e3;
    public boolean e4;
    public float e5;
    public final jv1 e6;
    public final float[] e7;
    public Drawable e8;
    public wz1 e9;
    public String f;
    public NumberTextView f0;
    public final ax1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final la4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final zn0 g9;
    public float h;
    public int h0;
    public c6 h1;
    public final nve h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final zn0 h9;
    public l43 i0;
    public rw1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public fw1 i7;
    public ValueAnimator i8;
    public final zn0 i9;
    public Runnable j0;
    public fx1 j1;
    public final vw1 j2;
    public AnimatorSet j3;
    public final ex1 j4;
    public boolean j5;
    public float j6;
    public wc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public d79 k1;
    public final sd k2;
    public AnimatorSet k3;
    public final zg0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public ma9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final qx1 l4;
    public boolean l5;
    public boolean l6;
    public final jv1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public xo3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final un m7;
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
    public final un n7;
    private final Path n8;
    public final int[] n9;
    public bv1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public sq0 p0;
    public boolean p1;
    public vw1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public sx1 q0;
    public boolean q1;
    public final rw1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public rq0 r0;
    public boolean r1;
    public final rw1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final jv1 r6;
    public final fn2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final rw1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public sba t0;
    public final fw1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public a79 t8;
    public kx1 u0;
    public vwf u1;
    public xn9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public jv1 v0;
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
    public trc w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public cx1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public jv1 y0;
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
    public ky1 z2;
    public boolean z3;
    public boolean z4;
    public cn0 z5;
    public d05 z6;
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
        public final bm0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final bm0 n;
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
            bm0 bm0Var = new bm0(11, 360928);
            this.h = bm0Var;
            bm0 bm0Var2 = new bm0(12, 360928);
            this.n = bm0Var2;
            this.r = pm.O(41.0f);
            this.s = pm.M(30.0f);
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
            fqf.l(this, mVar);
            bm0Var.a = pm.M(47.0f);
            bm0Var.b = pm.M(55.0f);
            bm0Var.b();
            bm0Var2.a = pm.M(47.0f);
            bm0Var2.b = pm.M(55.0f);
            bm0Var2.b();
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
                return loa.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return vp1.f(i, i, i, 1.0f);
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
            wue wueVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231517).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = ave.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(this, mutate, i, wueVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231525).mutate();
            chatActivityEnterView.H4 = mutate2;
            bwe.x(this, mutate2, i, wueVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232725).mutate();
            chatActivityEnterView.I4 = mutate3;
            bwe.x(this, mutate3, i, wueVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231516).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = ave.Fl;
            bwe.x(this, mutate4, i2, wueVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231524).mutate();
            chatActivityEnterView.F4 = mutate5;
            bwe.x(this, mutate5, i2, wueVar, mode);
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
            float min = Math.min(measuredHeight - y, pm.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = pm.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - pm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - pm.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * pm.V1(f3, O, f19);
            float V1 = pm.V1(f, f4, f19);
            float V12 = pm.V1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = loa.B(k2, 0.09f, 1.0f, pm.V1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = pm.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = pm.V1(V1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = pm.V1(V12, f17, g);
            float min2 = Math.min(pm.V1((V1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (pm.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V13 - f23, cos, V13 + f23);
            int f24 = en2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.M0(ave.Of), chatActivityEnterView.M0(ave.Je));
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
                float max2 = Math.max(pm.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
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
                    path2.cubicTo(pm.V1(cos2, f27, 0.55f), pm.V1(sin, f29, 0.9f), pm.V1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(pm.V1(f27, cos3, 0.3f), f29, pm.V1(cos3, f27, 0.55f), pm.V1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(pm.V1(cos3, f27, 0.55f), pm.V1(sin4, f30, 0.9f), pm.V1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(pm.V1(f27, cos2, 0.3f), f30, pm.V1(cos2, f27, 0.55f), pm.V1(sin2, f30, 0.9f), cos2, sin2);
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
                ma9 ma9Var = chatActivityEnterView.l1;
                ma9Var.T.set(rectF);
                ma9Var.U = -1.0f;
                ma9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.l1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                ma9 ma9Var2 = chatActivityEnterView.l1;
                ma9Var2.T.set(rectF2);
                ma9Var2.U = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                ma9Var2.invalidate();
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
                    centerX = pm.V1(centerX, f33, f13);
                    f32 = pm.V1(f32, f34, f13);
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
                ma9 ma9Var3 = chatActivityEnterView.l1;
                ma9Var3.T.set(rectF2);
                ma9Var3.U = f12;
                ma9Var3.invalidate();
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
            chatActivityEnterView.e1();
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
            int i = ave.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(en2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(en2.p(chatActivityEnterView.M0(i), 76));
            this.H = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r51) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > pm.M(140.0f)) {
                measuredWidth = pm.M(140.0f);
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
        public rq9 M;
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
            if (pm.q.x <= pm.M(320.0f)) {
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
            textPaint.setTextSize(pm.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            dd8.n(textPaint2, pm.M(15.0f));
            int i = ave.Fl;
            float f3 = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(pm.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = rf6.M0(2131744805, null);
            this.d = M0;
            String M02 = rf6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = ave.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = ave.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(M02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            rq9 g0 = ave.g0(pm.M(60.0f), 0, en2.p(chatActivityEnterView.M0(i2), 26));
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
            rq9 rq9Var = this.M;
            if (rq9Var != null) {
                rq9Var.jumpToCurrentState();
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
                    int M3 = pm.M(16.0f) + staticLayout.getWidth();
                    if (pm.B(chatActivityEnterView.M0(ave.X5)) < 0.5f && (lVar = chatActivityEnterView.G2) != null) {
                        M0 = lVar.s.getColor();
                    } else {
                        M0 = chatActivityEnterView.M0(ave.Yf);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(M0);
                    boolean q3 = chatActivityEnterView.q3();
                    float alpha = Color.alpha(M0);
                    float f12 = this.n;
                    if (q3) {
                        f = Utilities.i(1.0f - (f12 / 0.4f), 1.0f, 0.0f);
                    } else {
                        f = 1.0f - f12;
                    }
                    textPaint.setAlpha((int) (alpha * f * this.r));
                    float f13 = this.s;
                    float f14 = this.n;
                    if (q3) {
                        f14 = Utilities.i((f14 - 0.4f) / 0.6f, 1.0f, 0.0f);
                    }
                    this.b.setAlpha((int) (f13 * f14));
                    int color = textPaint.getColor();
                    Paint paint2 = this.c;
                    paint2.setColor(color);
                    boolean z2 = this.O;
                    if (z2) {
                        this.w = pm.M(16.0f);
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
                            this.w = (-pm.M(6.0f)) * f2;
                        }
                    }
                    int i3 = this.x;
                    if (i3 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = pm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                    float M5 = (((((1.0f - f17) * f16) * this.r) + f15) - (f3 * f17)) + pm.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * pm.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        boolean q32 = chatActivityEnterView.q3();
                        float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                        if (q32) {
                            float min = Math.min(0.0f, translationX);
                            float M6 = pm.M(110.0f);
                            float f18 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                            float f19 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f18;
                            textPaint.setAlpha((int) (textPaint.getAlpha() * vp1.v(f18, pm.M(140.0f), 1.0f, 0.0f)));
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
                        if (!q32) {
                            ez1 ez1Var = chatActivityEnterView.c1;
                            if (ez1Var == null) {
                                leftProperty = 0.0f;
                            } else {
                                leftProperty = ez1Var.getLeftProperty();
                            }
                            canvas2.clipRect(leftProperty + pm.M(f10), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        }
                        canvas2.save();
                        int i4 = (int) f6;
                        if (z2) {
                            f11 = 7.0f;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas2.translate((i4 - pm.M(f11)) + f9, f7);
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
                        measuredHeight -= pm.M(12.0f) - f7;
                        M2 = i;
                    } else {
                        M2 = (f6 + f4) - (pm.M(f8) * this.n);
                    }
                    Rect rect = this.L;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.I.getWidth() + M2), (int) (this.I.getHeight() + measuredHeight));
                    rect.inset(-pm.M(f8), -pm.M(f8));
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
                    path.setLastPoint(pm.O(2.5f), f - pm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(pm.O(2.5f), pm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(pm.O(4.0f), f2 - pm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(pm.O(4.0f), pm.O(5.0f) + f2);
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
                        vy1 vy1Var = chatActivityEnterView.R3;
                        if (chatActivityEnterView.S) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        vy1Var.c1(5, 0, i, chatActivityEnterView.G8, 0L, true);
                        cx1 cx1Var = chatActivityEnterView.N0;
                        chatActivityEnterView.G8 = 0L;
                        cx1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.R3.m0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.V3 = null;
                    chatActivityEnterView.W3 = null;
                    chatActivityEnterView.a2 = 0L;
                    chatActivityEnterView.x3 = false;
                    cw6 e0 = cw6.e0(chatActivityEnterView.U);
                    long j2 = chatActivityEnterView.I3;
                    wu1 wu1Var = chatActivityEnterView.H3;
                    if (wu1Var != null && wu1Var.B4) {
                        j = wu1Var.b();
                    }
                    e0.F1(j2, j, null);
                    chatActivityEnterView.L2(2, true);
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

    public ChatActivityEnterView(Activity activity, cqa cqaVar, wu1 wu1Var, boolean z, wue wueVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        vy1 vy1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        this.N = true;
        int i5 = zhf.w0;
        this.U = i5;
        this.V = l5.a(i5);
        this.a0 = 1;
        this.g0 = -1;
        this.p9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        this.G0 = false;
        this.H0 = false;
        this.t1 = new fw1(this, (byte) 1);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new ud(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = pm.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new ex1(this, (byte) 0);
        this.k4 = new zg0(this);
        this.l4 = new qx1(Integer.class, "translationY", (byte) 0);
        this.m4 = new Property(Float.class, "scale");
        this.n4 = new Property(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new ep((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new ex1(this, (byte) 3);
        this.Q4 = new qw1(this, (byte) 4);
        this.R4 = new qw1(this, (byte) 0);
        this.S4 = new qw1(this, (byte) 1);
        this.T4 = new qw1(this, (byte) 2);
        this.U4 = new qw1(this, (byte) 3);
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
        this.B5 = new jri((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new jv1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new jv1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new jv1(this, (byte) 15);
        this.a7 = new ex1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new jv1(this, (byte) 23);
        t43 t43Var = t43.h;
        this.m7 = new un(this, 0L, 280L, t43Var);
        this.n7 = new un(this, 0L, 280L, t43Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new fn2[1];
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
        this.b9 = new un(this, 0L, 280L, t43Var);
        this.c9 = new un(this, 0L, 280L, t43Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        t43 t43Var2 = jb2.V;
        this.f9 = new la4(0, this, t43Var2, 250L);
        this.g9 = new zn0(1, this, t43Var2, 250L, false);
        this.h9 = new zn0(2, this, t43Var, 320L, false);
        this.i9 = new zn0(3, this, t43Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = wueVar;
        this.O4 = z;
        if (z && !pm.E && (wu1Var == null || !wu1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a3 = z2;
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(ave.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        ws7.f(this.U).b(this, ws7.n2);
        ws7.f(this.U).b(this, ws7.q2);
        ws7.f(this.U).b(this, ws7.r2);
        ws7.f(this.U).b(this, ws7.o2);
        ws7.f(this.U).b(this, ws7.d6);
        ws7.f(this.U).b(this, ws7.g4);
        ws7.f(this.U).b(this, ws7.p2);
        ws7.f(this.U).b(this, ws7.m2);
        ws7.f(this.U).b(this, ws7.s);
        ws7.f(this.U).b(this, ws7.t2);
        ws7.f(this.U).b(this, ws7.v2);
        ws7.f(this.U).b(this, ws7.g2);
        ws7.f(this.U).b(this, ws7.B0);
        ws7.f(this.U).b(this, ws7.K);
        ws7.f(this.U).b(this, ws7.p1);
        ws7.f(this.U).b(this, ws7.u2);
        ws7.f(this.U).b(this, ws7.U2);
        ws7.f(this.U).b(this, ws7.b3);
        ws7.f(this.U).b(this, ws7.o5);
        ws7.f(this.U).b(this, ws7.W3);
        ws7.e().b(this, ws7.r4);
        this.G3 = activity;
        this.H3 = wu1Var;
        if (wu1Var != null) {
            this.y3 = wu1Var.getClassGuid();
        }
        this.e2 = cqaVar;
        this.f2 = cqaVar;
        cqaVar.setDelegate(this);
        this.t3 = gg7.g1().getBoolean("send_by_enter", false);
        rw1 rw1Var = new rw1(this, activity, (byte) 0);
        this.r2 = rw1Var;
        rw1Var.setClipChildren(false);
        rw1Var.setClipToPadding(false);
        rw1Var.setPadding(0, pm.M(1.0f), 0, 0);
        addView(rw1Var, g2i.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        rw1 rw1Var2 = new rw1(this, activity, (byte) 1);
        this.q2 = rw1Var2;
        rw1Var2.setClipChildren(false);
        rw1Var.addView(rw1Var2, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        tw1 tw1Var = new tw1(this, activity);
        this.U0 = tw1Var;
        tw1Var.setContentDescription(rf6.M0(2131754880, null));
        tw1Var.setFocusable(true);
        int M = pm.M(7.5f);
        tw1Var.setPadding(M, M, M, M);
        int i6 = ave.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(tw1Var, i6, wueVar, mode);
        int i7 = ave.c6;
        int M0 = M0(i7);
        int M2 = pm.M(1.0f);
        int M3 = pm.M(3.0f);
        tw1Var.setBackground(ave.U(pm.M(19.0f), M0, M2, M3, M2, M3));
        tw1Var.setOnClickListener(new rv1(this, (byte) 3));
        rw1Var2.addView(tw1Var, g2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        V1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231798);
        bwe.s(imageView, i6, wueVar, mode);
        int M02 = M0(i7);
        int M4 = pm.M(1.0f);
        int M5 = pm.M(3.0f);
        imageView.setBackground(ave.U(pm.M(19.0f), M02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(rf6.M0(2131753991, null));
        imageView.setOnClickListener(new sc1(this, wueVar, (byte) 9));
        rw1Var2.addView(imageView, g2i.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (wu1Var != null) {
                i2 = wu1Var.k4;
            } else {
                i2 = -1;
            }
            nve nveVar = new nve((byte) 3, activity, this);
            this.h2 = nveVar;
            nveVar.setOrientation(0);
            nveVar.setEnabled(false);
            nveVar.setClipChildren(false);
            rw1Var2.addView(nveVar, g2i.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i2 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                l43 l43Var = new l43(activity, 2131231519);
                this.i0 = l43Var;
                imageView2.setImageDrawable(l43Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i3 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i3 = 2131754903;
                }
                imageView2.setContentDescription(rf6.M0(i3, str));
                bwe.s(imageView2, i6, wueVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                rq9 d0 = ave.d0(M0(i7), 1, -1);
                xve M6 = bwe.M(i7);
                imageView2.setBackground(d0);
                bwe.j(imageView2, d0, null, M6, wueVar);
                if (this.Z2 && ((vy1Var = this.R3) == null || !vy1Var.e0())) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                imageView2.setVisibility(i4);
                nveVar.addView(imageView2, g2i.o(44, 44));
                imageView2.setOnClickListener(new uw1(this, wu1Var, activity, (byte) 0));
            }
            vw1 vw1Var = new vw1(this, activity, (byte) 0);
            this.j2 = vw1Var;
            vw1Var.setScaleType(scaleType);
            bwe.s(vw1Var, i6, wueVar, PorterDuff.Mode.MULTIPLY);
            vw1Var.setImageResource(2131232201);
            rq9 d02 = ave.d0(M0(i7), 1, -1);
            xve M7 = bwe.M(i7);
            vw1Var.setBackground(d02);
            bwe.j(vw1Var, d02, null, M7, wueVar);
            rw1Var2.addView(vw1Var, g2i.e(44, 44, 85));
            vw1Var.setOnClickListener(new rv1(this, (byte) 4));
            vw1Var.setContentDescription(rf6.M0(2131754917, null));
            H2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        sd sdVar = new sd(activity);
        this.k2 = sdVar;
        imageView3.setImageDrawable(sdVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView3, i6, wueVar, mode2);
        rq9 d03 = ave.d0(M0(i7), 1, pm.M(16.0f));
        xve M8 = bwe.M(i7);
        imageView3.setBackground(d03);
        bwe.j(imageView3, d03, null, M8, wueVar);
        rw1Var.addView(imageView3, g2i.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(rf6.M0(2131755003, null));
        u8i.a(imageView3);
        imageView3.setOnClickListener(new rv1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(2131231566);
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, i6, wueVar, mode2);
        rq9 d04 = ave.d0(M0(i7), 1, pm.M(16.0f));
        xve M9 = bwe.M(i7);
        imageView4.setBackground(d04);
        bwe.j(imageView4, d04, null, M9, wueVar);
        rw1Var.addView(imageView4, g2i.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(rf6.M0(2131753986, null));
        u8i.a(imageView4);
        imageView4.setOnClickListener(new rv1(this, (byte) 10));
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
        bwe.s(imageView5, ave.Ql, wueVar, mode);
        rw1Var.addView(imageView5, g2i.e(44, 44, 85));
        rw1 rw1Var3 = new rw1(this, activity, (byte) 2);
        this.s2 = rw1Var3;
        rw1Var3.setClipChildren(false);
        rw1Var3.setClipToPadding(false);
        rw1Var.addView(rw1Var3, g2i.e(100, 44, 85));
        a aVar = new a(this, activity, wueVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        rw1Var3.addView(aVar, g2i.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231516).mutate();
        this.E4 = mutate;
        bwe.x(this, mutate, i6, wueVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231524).mutate();
        this.F4 = mutate2;
        bwe.x(this, mutate2, i6, wueVar, mode2);
        ax1 ax1Var = new ax1(this, activity);
        this.f1 = ax1Var;
        ax1Var.setImportantForAccessibility(2);
        int M10 = pm.M(10.0f);
        ax1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(ax1Var, g2i.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? zj2Var = new zj2();
        this.H2 = zj2Var;
        imageView6.setImageDrawable(zj2Var);
        imageView6.setContentDescription(rf6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        rq9 d05 = ave.d0(M0(i7), 1, -1);
        xve M11 = bwe.M(i7);
        imageView6.setBackground(d05);
        bwe.j(imageView6, d05, null, M11, wueVar);
        rw1Var3.addView(imageView6, g2i.e(44, 44, 85));
        imageView6.setOnClickListener(new rv1(this, (byte) 12));
        if (e()) {
            i = 2131231521;
        } else {
            i = 2131232725;
        }
        cx1 cx1Var = new cx1(this, activity, i, wueVar);
        this.N0 = cx1Var;
        cx1Var.setVisibility(4);
        cx1Var.setContentDescription(rf6.M0(2131745163, null));
        cx1Var.setSoundEffectsEnabled(false);
        cx1Var.setScaleX(0.1f);
        cx1Var.setScaleY(0.1f);
        cx1Var.setAlpha(0.0f);
        rw1Var3.addView(cx1Var, g2i.e(100, 44, 85));
        cx1Var.setOnClickListener(new rv1(this, (byte) 16));
        cx1Var.setOnLongClickListener(new pv1(this, (byte) 1));
        if (pm.E1()) {
            rw1Var3.setOnLongClickListener(new pv1(this, (byte) 1));
        }
        i8a i8aVar = new i8a(activity, wueVar);
        this.M0 = i8aVar;
        i8aVar.setVisibility(4);
        i8aVar.setOnClickListener(new rv1(this, (byte) 19));
        rw1Var3.addView(i8aVar, g2i.e(44, 44, 85));
        cz1 cz1Var = new cz1(activity);
        kpa kpaVar = (kpa) cz1Var.c;
        this.J0 = cz1Var;
        kpaVar.setTextSize(16);
        cz1Var.invalidate();
        cz1Var.setVisibility(4);
        cz1Var.setSoundEffectsEnabled(false);
        cz1Var.setScaleX(0.1f);
        cz1Var.setScaleY(0.1f);
        cz1Var.setAlpha(0.0f);
        cz1Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        kpaVar.setGravity(21);
        cz1Var.invalidate();
        kpaVar.setTextColor(M0(i6));
        cz1Var.invalidate();
        rw1Var3.addView(cz1Var, g2i.e(74, 44, 85));
        cz1Var.setOnClickListener(new rv1(this, (byte) 22));
        cz1Var.setOnLongClickListener(new pv1(this, (byte) 0));
        SharedPreferences f1 = gg7.f1();
        this.p3 = f1.getInt("kbd_height", pm.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", pm.M(200.0f));
        e2(false, false);
        R(false);
        K();
        d0();
    }

    public static float A3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return loa.B(i, 2.0f, 3.0f, i * i);
    }

    public static float B3(float f, float f2, float f3, float f4, float f5, float f6) {
        return loa.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public static boolean N(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.N(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static void a2(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public z77 getThreadMessage() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.q4;
        }
        return null;
    }

    public int getThreadMessageId() {
        z77 z77Var;
        wu1 wu1Var = this.H3;
        if (wu1Var != null && (z77Var = wu1Var.q4) != null) {
            return z77Var.j1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.B4) {
            return this.I3 + "_" + wu1Var.b();
        }
        return String.valueOf(this.I3);
    }

    public static ValueAnimator k3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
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
                float d = knf.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float l3(View view) {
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
        pn pnVar;
        Collections.sort(arrayList, cw6.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tq4.a(charSequence, false));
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
                    fec fecVar = (fec) arrayList.get(i4);
                    if (fecVar.offset + fecVar.length <= spannableStringBuilder.length()) {
                        if (fecVar instanceof gec) {
                            if (fecVar.offset + fecVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(fecVar.offset + fecVar.length) == ' ') {
                                fecVar.length++;
                            }
                            hff hffVar = new hff("" + ((gec) fecVar).user_id.user_id, 3, null);
                            int i5 = fecVar.offset;
                            spannableStringBuilder.setSpan(hffVar, i5, fecVar.length + i5, 33);
                        } else if (fecVar instanceof wec) {
                            if (fecVar.offset + fecVar.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(fecVar.offset + fecVar.length) == ' ') {
                                fecVar.length++;
                            }
                            hff hffVar2 = new hff("" + ((wec) fecVar).user_id, 3, null);
                            int i6 = fecVar.offset;
                            spannableStringBuilder.setSpan(hffVar2, i6, fecVar.length + i6, 33);
                        } else if (fecVar instanceof mec) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            rte rteVar = new rte(obj2, 0);
                            int i7 = fecVar.offset;
                            cw6.f(rteVar, i7, fecVar.length + i7, spannableStringBuilder, true);
                        } else if (!(fecVar instanceof yec)) {
                            if (fecVar instanceof jec) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                rte rteVar2 = new rte(obj3, 0);
                                int i8 = fecVar.offset;
                                cw6.f(rteVar2, i8, fecVar.length + i8, spannableStringBuilder, true);
                            } else if (fecVar instanceof uec) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                rte rteVar3 = new rte(obj4, 0);
                                int i9 = fecVar.offset;
                                cw6.f(rteVar3, i9, fecVar.length + i9, spannableStringBuilder, true);
                            } else if (fecVar instanceof afc) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                rte rteVar4 = new rte(obj5, 0);
                                int i10 = fecVar.offset;
                                cw6.f(rteVar4, i10, fecVar.length + i10, spannableStringBuilder, true);
                            } else if (fecVar instanceof dfc) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                rte rteVar5 = new rte(obj6, 0);
                                int i11 = fecVar.offset;
                                cw6.f(rteVar5, i11, fecVar.length + i11, spannableStringBuilder, true);
                            } else if (fecVar instanceof bfc) {
                                gff gffVar = new gff(fecVar.url, null);
                                int i12 = fecVar.offset;
                                spannableStringBuilder.setSpan(gffVar, i12, fecVar.length + i12, 33);
                            } else if (fecVar instanceof sec) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = fecVar.offset;
                                obj7.b = i13;
                                obj7.c = i13 + fecVar.length;
                                obj7.d = fecVar;
                                int i14 = fecVar.offset;
                                tq4 tq4Var = new tq4(spannableStringBuilder.subSequence(i14, fecVar.length + i14).toString(), obj7, (sec) fecVar);
                                int i15 = fecVar.offset;
                                spannableStringBuilder.setSpan(tq4Var, i15, fecVar.length + i15, 33);
                            } else if (fecVar instanceof zec) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                rte rteVar6 = new rte(obj8, 0);
                                int i16 = fecVar.offset;
                                cw6.f(rteVar6, i16, fecVar.length + i16, spannableStringBuilder, true);
                            } else if (fecVar instanceof nec) {
                                nec necVar = (nec) fecVar;
                                if (necVar.document != null) {
                                    pnVar = new pn(necVar.document, fontMetricsInt);
                                } else {
                                    pnVar = new pn(necVar.document_id, fontMetricsInt);
                                }
                                int i17 = fecVar.offset;
                                spannableStringBuilder.setSpan(pnVar, i17, fecVar.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                fec fecVar2 = (fec) arrayList.get(i18);
                if (fecVar2.offset + fecVar2.length <= spannableStringBuilder.length()) {
                    int i19 = fecVar2.offset;
                    int i20 = fecVar2.length + i19;
                    if (fecVar2 instanceof iec) {
                        treeSet.add(Integer.valueOf(i19));
                        treeSet.add(Integer.valueOf(i20));
                        Integer valueOf = Integer.valueOf(i19);
                        if (hashMap.containsKey(Integer.valueOf(i19))) {
                            i = ((Integer) hashMap.get(Integer.valueOf(i19))).intValue();
                        } else {
                            i = 0;
                        }
                        if (fecVar2.collapsed) {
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
                        q69.e(spannableStringBuilder, i21, i24, z4);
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
                q69.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = wx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
        if (arrayList != null) {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fec fecVar3 = (fec) arrayList.get(size);
                    if ((fecVar3 instanceof yec) && fecVar3.offset + fecVar3.length <= m.length()) {
                        if (!(m instanceof Spannable)) {
                            m = new SpannableStringBuilder(m);
                        }
                        ((SpannableStringBuilder) m).insert(fecVar3.offset + fecVar3.length, (CharSequence) "```\n");
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) m;
                        int i25 = fecVar3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = fecVar3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i25, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, z);
            }
        }
        return m;
    }

    public void setHintGlass(wj5 wj5Var) {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            wj5Var.l(wu1Var.P, null);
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
        cz1 cz1Var = this.J0;
        cz1Var.setVisibility(i);
        if (z) {
            if (cz1Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = pm.M(f);
        } else {
            i2 = 0;
        }
        ux1 ux1Var = this.I0;
        if (ux1Var != null && ux1Var.getPaddingRight() != i2) {
            this.I0.setPadding(0, pm.M(9.0f), i2, pm.M(10.0f));
        }
    }

    public static int w3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float x3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int y3(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        nve nveVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(nveVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(nveVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void A0(android.graphics.Canvas r20, defpackage.fx1 r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.A0(android.graphics.Canvas, fx1):void");
    }

    public final boolean A1() {
        if (this.Z0 != null) {
            return true;
        }
        return false;
    }

    public final void A2() {
        float f;
        int i;
        z2();
        nve nveVar = this.h2;
        if (nveVar != null) {
            nveVar.setTranslationX(this.H + this.y + this.X8);
            if (SystemClock.uptimeMillis() < this.W8) {
                f = 0.0f;
            } else {
                f = this.I * this.J;
            }
            nveVar.setAlpha(f);
            if (nveVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            nveVar.setVisibility(i);
            vw1 vw1Var = this.j2;
            if (vw1Var != null && this.n6) {
                vw1Var.setAlpha(this.n2 * this.J);
            }
        }
        dx1 dx1Var = this.B2;
        if (dx1Var != null) {
            dx1Var.setTranslationX(dx1Var.a);
        }
    }

    public final boolean B() {
        sq0 sq0Var = this.p0;
        if (sq0Var != null && sq0Var.w) {
            return true;
        }
        return false;
    }

    public final void B0(boolean z) {
        vw1 vw1Var = this.j2;
        if (vw1Var != null) {
            vw1Var.invalidate();
        }
        nve nveVar = this.h2;
        if (nveVar != null && !this.Q2 && !this.x3 && !t3() && this.T3 == null) {
            ux1 ux1Var = this.I0;
            if (ux1Var == null || ux1Var.length() <= 0) {
                this.W8 = 0L;
                if (z) {
                    this.I = 0.0f;
                    A2();
                }
                E1();
                this.y = 0.0f;
                this.X8 = pm.M(8.0f);
                A2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pm.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new nv1(this, (byte) 18));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(nveVar, this.R4, 1.0f), ofFloat, A());
                if (vw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    if (z || vw1Var.getAlpha() < 0.05f) {
                        this.n2 = 0.0f;
                        vw1Var.setAlpha(0.0f);
                        vw1Var.setScaleX(0.88f);
                        vw1Var.setScaleY(0.88f);
                    }
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(vw1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(vw1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(vw1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(t43.h);
                animatorSet.start();
            }
        }
    }

    public boolean B1() {
        return true;
    }

    public final void B2(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B2(boolean):void");
    }

    public final boolean C() {
        uh2 D = D();
        if (!TextUtils.equals((String) D.b, (String) this.U2.b) || !cw6.N((ArrayList) this.U2.c, (ArrayList) D.c)) {
            return true;
        }
        return false;
    }

    public final ps0 C0(z77 z77Var, boolean z) {
        CharSequence textToUse;
        ps0 ps0Var = new ps0(z77Var.K1, z77Var.k, true, true, (byte) 5);
        if (z) {
            ux1 ux1Var = this.I0;
            if (ux1Var == null) {
                textToUse = "";
            } else {
                textToUse = ux1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            z77.b(spannableStringBuilder, Z, true, true, false, true, 0);
            ps0Var.z = z77.Q5(wx3.m(spannableStringBuilder, ave.i2.getFontMetricsInt(), false, null, 0), Z, ave.i2.getFontMetricsInt(), false);
        }
        return ps0Var;
    }

    public final boolean C1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    public final void C2() {
        int d;
        l86 l86Var;
        int K0;
        View m;
        float f;
        sx1 sx1Var = this.q0;
        if (sx1Var != null) {
            int childCount = sx1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            cqa cqaVar = this.e2;
            if (i > 0) {
                int measuredHeight = (cqaVar.getMeasuredHeight() - i) - pm.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = c50.d(f, measuredHeight, 0);
            } else if (((ArrayList) this.r0.d).size() > 4) {
                d = c50.d(162.8f, cqaVar.getMeasuredHeight(), 0);
            } else {
                d = c50.d((Math.max(1, Math.min(4, ((ArrayList) this.r0.d).size())) * 36) + 8, cqaVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (l86Var = (l86) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = l86Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, pm.M(8.0f));
            }
        }
    }

    public final uh2 D() {
        CharSequence textToUse;
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            textToUse = "";
        } else {
            textToUse = ux1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {pm.q1(textToUse)};
        ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            fec fecVar = (fec) Z.get(i);
            if (fecVar.offset + fecVar.length > charSequence.length()) {
                fecVar.length = charSequence.length() - fecVar.offset;
            }
        }
        uh2 uh2Var = new uh2((byte) 15, false);
        uh2Var.b = charSequence.toString();
        uh2Var.c = Z;
        return uh2Var;
    }

    public final void D0() {
        if (this.B6 == null && this.I0 != null) {
            pp3 pp3Var = new pp3(this.I0);
            this.B6 = pp3Var;
            pp3Var.C = true;
            pp3Var.D = true;
            pp3Var.F = 0.0f;
            pp3Var.E = pm.M(5.0f);
            ma2 I0 = I0();
            if (I0 != null) {
                if (this.N6 == null) {
                    this.N6 = new bp3();
                }
                if (I0.n == null) {
                    I0.n = new o11(this, I0, (byte) 20);
                }
            }
            int max = Math.max(this.I0.getWidth(), pm.q.x);
            pp3 pp3Var2 = this.B6;
            int M = pm.M(160.0f);
            pp3Var2.getClass();
            oya oyaVar = pp3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (pm.M(4.0f) + max) * M;
                int[] iArr = pp3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        pp3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(pm.M(24.0f), pm.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = pp3Var2.w;
                    int i2 = pp3Var2.x;
                    pp3Var2.w = 0;
                    pp3Var2.x = createBitmap.getHeight();
                    int f = pp3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = pp3Var2.i;
                        int i4 = i3 * 3;
                        oyaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    oyaVar.b(canvas, 1.0f);
                    oyaVar.a();
                    pp3Var2.k = 0;
                    pp3Var2.w = i;
                    pp3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void D1(wj5 wj5Var) {
        Editable editable;
        int[] iArr;
        float f;
        cx1 cx1Var = this.N0;
        if (cx1Var != null && getWidth() != 0) {
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                editable = ux1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.K6);
                boolean z = cx1Var.getParent() instanceof View;
                int[] iArr2 = this.L6;
                if (z) {
                    ((View) cx1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = cx1Var.getLeft() + iArr2[0];
                    iArr2[1] = cx1Var.getTop() + iArr2[1];
                } else {
                    cx1Var.getLocationInWindow(iArr2);
                }
                float width = cx1Var.getWidth() / 2.0f;
                RectF rectF = this.M6;
                cx1Var.c(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = cx1Var.B0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - pm.M(5.0f);
                int max = Math.max(0, Math.min(pm.M(8.0f), (int) Math.floor((getWidth() - f3) - pm.M(28.0f))));
                if (wj5Var.getPaddingRight() != max) {
                    wj5Var.setPadding(pm.M(8.0f), 0, max, 0);
                }
                wj5Var.q(1.0f, -((getWidth() - max) - f3));
                float M2 = M - pm.M(200.0f);
                if (Math.abs(wj5Var.getTranslationY() - M2) > 0.5f) {
                    wj5Var.setTranslationY(M2);
                }
            } else if (wj5Var.c0) {
                wj5Var.f(true);
            }
        }
    }

    public final void D2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        sq0 sq0Var = this.p0;
        if (sq0Var != null) {
            sq0Var.setWebView(N0());
        }
        B2(z);
    }

    public final float E(boolean z) {
        float f;
        float f2;
        int i;
        zn0 zn0Var = this.g9;
        la4 la4Var = this.f9;
        if (z) {
            if (la4Var.h) {
                f = la4Var.g;
            } else {
                f = la4Var.f;
            }
            f2 = zn0Var.f ? 1.0f : 0.0f;
        } else {
            f = la4Var.f;
            f2 = zn0Var.e;
        }
        View view = this.y2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final xo3 E0() {
        xo3 xo3Var = this.m1;
        if (xo3Var == null) {
            xo3 xo3Var2 = new xo3(getContext(), new e(this));
            this.m1 = xo3Var2;
            return xo3Var2;
        }
        return xo3Var;
    }

    public final void E1() {
        boolean z;
        nve nveVar = this.h2;
        if (nveVar != null) {
            if (this.I >= 0.05f && nveVar.getVisibility() == 0 && nveVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                A2();
            }
            if (z && this.y > pm.M(8.0f)) {
                this.y = pm.M(8.0f);
                A2();
            }
            if (z) {
                nveVar.setPivotX(nveVar.getWidth());
                nveVar.setPivotY(nveVar.getHeight() / 2.0f);
                nveVar.setScaleX(0.88f);
                nveVar.setScaleY(0.88f);
            }
        }
    }

    public final void E2() {
        boolean z;
        ux1 ux1Var = this.I0;
        boolean z2 = false;
        if (ux1Var != null && ux1Var.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        k2(z);
        ux1 ux1Var2 = this.I0;
        if (ux1Var2 != null && ux1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z2 = true;
        }
        r2(z2);
    }

    public final boolean F() {
        ux1 ux1Var;
        Editable text;
        wu1 wu1Var = this.H3;
        if (wu1Var != null && !wu1Var.B() && !this.n6) {
            xo3 xo3Var = this.m1;
            if (xo3Var == null || !xo3Var.q()) {
                if (this.v2) {
                    if (this.w2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.T3 == null && (ux1Var = this.I0) != null && (text = ux1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final vwf F0() {
        vwf vwfVar = this.u1;
        if (vwfVar == null) {
            vwf vwfVar2 = new vwf(getContext(), new c(this));
            this.u1 = vwfVar2;
            return vwfVar2;
        }
        return vwfVar;
    }

    public final void F1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                wx3.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void F2() {
        float f;
        float f2 = (1.0f - this.D1) * this.B1;
        if (f2 > 0.0f) {
            f = pm.V1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        tw1 tw1Var = this.U0;
        tw1Var.setScaleX(this.r * this.h * f);
        tw1Var.setScaleY(this.r * this.h * f);
        tw1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final void G() {
        c6 c6Var = this.h1;
        if (c6Var != null) {
            c6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.l3 = null;
        this.b6 = false;
        e1();
        if (this.h2 != null) {
            this.y = 0.0f;
            A2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.i();
        Q2(true);
    }

    public final void G1() {
        h2(false, true, false, true);
        p2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ax1 ax1Var = this.f1;
        if (ax1Var != null) {
            ax1Var.setVisibility(0);
        }
        this.c3 = true;
        e1();
        G();
        U0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void G2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        fyb fybVar;
        String str2;
        z77 z77Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                ux1Var.s(charSequence, z);
                ux1 ux1Var2 = this.I0;
                String str3 = this.f;
                ov3 ov3Var = ux1Var2.y0;
                if (ov3Var != null) {
                    if (!rf6.a0 && z) {
                        z6 = true;
                    }
                    ov3Var.t(str3, z6, true);
                }
            } else if (!this.D0 && !Z0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(rf6.M0(2131746752, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new fn2(2131232258, 0), 1, 2, 0);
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
                S2();
                wu1 wu1Var = this.H3;
                if (wu1Var != null && wu1Var.k4 == 8 && wu1Var.m4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wu1Var != null) {
                    j = wu1Var.getMessagesController().Q1(wu1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (wu1Var != null) {
                    i = wu1Var.k4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.I0.setHintText(rf6.M0(2131742204, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(wu1Var.j4)) {
                        this.I0.setHintText(rf6.M0(2131752710, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(wu1Var.j4);
                    ux1 ux1Var3 = this.I0;
                    if (equalsIgnoreCase) {
                        ux1Var3.setHintText(rf6.M0(2131752779, null));
                    } else {
                        ux1Var3.setHintText(rf6.M0(2131752615, null));
                    }
                } else {
                    fn2[] fn2VarArr = this.r7;
                    if (z2) {
                        if (j > 0) {
                            a0 = n2b.c1(rf6.a0(null, null, 2131743816, rf6.E((int) j, ','), fn2VarArr));
                        } else {
                            a0 = rf6.a0(null, null, 2131743817, new Object[0]);
                        }
                        this.I0.setHintText(a0);
                        fn2 fn2Var = fn2VarArr[0];
                        if (fn2Var != null) {
                            fn2Var.K = 0.9f;
                        }
                    } else if (this.T2 != null) {
                        this.I0.setHintText(rf6.M0(2131752649, null));
                    } else {
                        z77 z77Var2 = this.L3;
                        if (z77Var2 != null && (replyMarkup2 = z77Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.I0.s(this.L3.k.reply_markup.placeholder, z);
                        } else if (this.R2 != null) {
                            ux1 ux1Var4 = this.I0;
                            if (this.S2) {
                                M0 = rf6.M0(2131752504, null);
                            } else {
                                M0 = rf6.M0(2131743341, null);
                            }
                            ux1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.I0.setHintText(n2b.h1(false, rf6.a0(null, null, 2131743339, rf6.E((int) j, ',')), fn2VarArr));
                            fn2 fn2Var2 = fn2VarArr[0];
                            if (fn2Var2 != null) {
                                fn2Var2.K = 0.9f;
                            }
                        } else if (this.b1 && (z77Var = this.e3) != null && (replyMarkup = z77Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.I0.s(this.e3.k.reply_markup.placeholder, z);
                        } else if (wu1Var != null && wu1Var.d8()) {
                            z77 z77Var3 = this.M3;
                            if (z77Var3 != null && (fybVar = z77Var3.j1) != null && (str2 = fybVar.title) != null) {
                                this.I0.s(rf6.a0(null, null, 2131743338, str2), z);
                                return;
                            }
                            fyb g = gg7.w1(this.U).m4.g(wu1Var.e.id, 1L);
                            if (g != null && (str = g.title) != null) {
                                this.I0.s(rf6.a0(null, null, 2131743338, str), z);
                            } else {
                                this.I0.s(rf6.M0(2131743341, null), z);
                            }
                        } else {
                            if (nth.y(this.I3)) {
                                iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                                lqb P0 = gg7.w1(this.V.a).P0(-this.I3);
                                z4 = gd2.V(O0);
                                if (!z4 && gd2.M(O0, P0, false) == (-this.I3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.I0.setHintText(rf6.M0(2131745161, "SendAnonymously"));
                                return;
                            }
                            s8d b2 = gg7.w1(this.V.a).b2(Long.valueOf(this.I3));
                            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && wu1Var != null && !wu1Var.B4) {
                                this.I0.setHintText(rf6.M0(2131745156, null));
                            } else if (wu1Var != null && wu1Var.u8() && !wu1Var.B4) {
                                if (wu1Var.q4 == null || !wu1Var.z4) {
                                    z5 = false;
                                }
                                ux1 ux1Var5 = this.I0;
                                if (z5) {
                                    ux1Var5.setHintText(rf6.M0(2131751928, null));
                                } else {
                                    ux1Var5.setHintText(rf6.M0(2131745792, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.Y2;
                                ux1 ux1Var6 = this.I0;
                                if (z7) {
                                    ux1Var6.s(rf6.M0(2131752216, "ChannelSilentBroadcast"), z);
                                } else {
                                    ux1Var6.s(rf6.M0(2131752383, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.I0.setHintText(rf6.M0(2131743341, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void H() {
        int i;
        if (this.W2 && this.g1) {
            vy1 vy1Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            vy1Var.c1(5, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.m0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        L2(2, true);
    }

    public final void H1() {
        if (this.M1 || this.V1 != null) {
            pm.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            exf exfVar = this.V1;
            if (exfVar != null) {
                if (exfVar.c.hasFocus()) {
                    pm.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            c2(false);
            w(0.0f);
            ma9 ma9Var = this.l1;
            if (ma9Var != null) {
                ma9Var.setVisibility(8);
            }
            d79 d79Var = this.k1;
            if (d79Var != null) {
                d79Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            cx1 cx1Var = this.N0;
            if (cx1Var != null) {
                pm.r(this.e6);
                cx1Var.setIconDimmed(false);
            }
        }
    }

    public final void H2(int i) {
        ImageView imageView;
        dx1 dx1Var;
        int M;
        dx1 dx1Var2;
        vw1 vw1Var;
        xo3 xo3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.t7 = i;
        if (this.I0 != null) {
            z77 z77Var = this.R2;
            if (z77Var == null || z77Var.F5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                cx1 cx1Var = this.N0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.o9) {
                    if (!this.p5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, cx1Var.l() - pm.M(44.0f)) + pm.M(f);
                } else if ((i != 1 && i != 2) || (this.o1 && (xo3Var = this.m1) != null && xo3Var.r())) {
                    dx1 dx1Var3 = this.B2;
                    if (dx1Var3 != null && dx1Var3.getTag() != null) {
                        layoutParams.rightMargin = pm.M(50.0f);
                    } else {
                        layoutParams.rightMargin = pm.M(2.0f);
                    }
                } else {
                    vw1 vw1Var2 = this.p2;
                    if (vw1Var2 != null && vw1Var2.getVisibility() == 0 && (dx1Var2 = this.B2) != null && dx1Var2.getVisibility() == 0 && (vw1Var = this.j2) != null && vw1Var.getVisibility() == 0) {
                        M = pm.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        vw1 vw1Var3 = this.p2;
                        if ((vw1Var3 != null && vw1Var3.getVisibility() == 0) || (((imageView = this.A2) != null && imageView.getVisibility() == 0) || ((dx1Var = this.B2) != null && dx1Var.getTag() != null))) {
                            M = pm.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = pm.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = pm.M(48.0f) + M;
                    }
                }
                if (l0() && this.x3) {
                    ux1 ux1Var = this.I0;
                    if (ux1Var == null) {
                        view = null;
                    } else {
                        view = (View) ux1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.d1) != null && aVar.getWidth() != 0) {
                        rw1 rw1Var = this.s2;
                        if (rw1Var != null && rw1Var.getWidth() > 0 && view.getParent() == rw1Var.getParent() && aVar.getParent() == rw1Var) {
                            M2 = Math.max(pm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + rw1Var.getLeft())) - pm.O(41.0f)) - pm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(pm.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - pm.O(41.0f)) - pm.M(8.0f))));
                        } else {
                            M2 = pm.M(28.0f);
                        }
                    } else {
                        M2 = pm.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                if (X0()) {
                    layoutParams.rightMargin = pm.M(14.0f) - pm.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cx1Var.l() - pm.M(44.0f)));
                    cx1 cx1Var2 = this.x2;
                    if (cx1Var2 != null && cx1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - pm.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                rw1 rw1Var2 = this.i1;
                if (rw1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rw1Var2.getLayoutParams();
                    if (this.R2 == null) {
                        i3 = c50.d(44.0f, cx1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void I() {
        vw1 vw1Var;
        wu1 wu1Var;
        if (this.P == null && (vw1Var = this.C2) != null && vw1Var.getRight() != 0 && (wu1Var = this.H3) != null && gl0.e(wu1Var.z8)) {
            SharedPreferences sharedPreferences = gg7.w1(this.U).d4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wu1Var.a(), true)) {
                SharedPreferences.Editor edit = gg7.w1(this.U).d4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + wu1Var.a(), false).apply();
                wj5 wj5Var = new wj5(getContext(), 3);
                this.P = wj5Var;
                wj5Var.s(13.0f);
                setHintGlass(this.P);
                this.P.r(true);
                O1();
                this.P.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                this.P.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
                addView(this.P, g2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                wj5 wj5Var2 = this.P;
                wj5Var2.u0 = new jv1(this, (byte) 0);
                wj5Var2.d = 8000L;
                wj5Var2.y();
            }
        }
    }

    public final ma2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ma2) {
                return (ma2) parent;
            }
        }
        return null;
    }

    public final void I1() {
        long j;
        int i;
        if (this.G7 && this.H7) {
            m3();
            this.x8 = SystemClock.uptimeMillis();
        }
        i3(true);
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            vy1 vy1Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            vy1Var.c1(2, 0, i, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null && z77Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (n21.a) {
                dd8.q(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        cw6 e0 = cw6.e0(this.U);
        long j2 = this.I3;
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.B4) {
            j = wu1Var.b();
        } else {
            j = 0;
        }
        e0.F1(j2, j, null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        T0(false);
        R(true);
    }

    public final void I2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.I2(boolean):void");
    }

    public final void J() {
        boolean z;
        ux1 ux1Var = this.I0;
        if ((ux1Var == null || TextUtils.isEmpty(ux1Var.getText())) && !this.r3 && !this.c4 && !a1()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Y();
        }
        sq0 sq0Var = this.p0;
        if (sq0Var != null) {
            boolean z2 = sq0Var.f;
            if (z2 != z) {
                sq0Var.f = z;
                sq0Var.requestLayout();
                sq0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                tw1 tw1Var = this.U0;
                Float valueOf = Float.valueOf(tw1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(tw1Var, valueOf);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    hashMap.put(ux1Var2, Float.valueOf(ux1Var2.getX()));
                }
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

    public final void J1(trc trcVar) {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            cw6.e0(this.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), "", null, null, null, null, 0L, false, false, trcVar);
        }
        setRichDraftPreview(trcVar);
    }

    public final void J2() {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setTranslationX(this.L + this.K);
        }
    }

    public final void K() {
        wu1 wu1Var = this.H3;
        if (wu1Var == null) {
            return;
        }
        K2(wu1Var.e, wu1Var.z8);
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - pm.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - pm.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - pm.N(26.0f)) - pm.M(12.0f);
        iArr[1] = (pm.M(170.0f) + iArr2[1]) - pm.M(97.0f);
        return true;
    }

    public final void K1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        wx3.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        pn[] pnVarArr = (pn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pn.class);
        if (pnVarArr != null) {
            for (pn pnVar : pnVarArr) {
                pnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), en.f());
            }
        }
        q69.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        M1(z, i, i2, 0L, true);
    }

    public final void K2(iqb iqbVar, t8d t8dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        ny1 ny1Var;
        this.E0 = false;
        boolean z7 = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        float f2 = 1.0f;
        if (iqbVar != null) {
            if (!gd2.v(iqbVar) && (!gd2.s(iqbVar) || !this.W2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.e1 = z5;
            this.b = gd2.t(iqbVar);
            boolean q = gd2.q(iqbVar);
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
            F2();
            if (!this.E0 && (ny1Var = this.Y0) != null) {
                ny1Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = gd2.s(iqbVar);
            this.C0 = gd2.v(iqbVar);
        } else if (t8dVar != null) {
            this.e1 = t8dVar.voice_messages_forbidden;
            this.O = t8dVar;
        }
        if (iqbVar != null || t8dVar != null) {
            this.q1 = this.e1;
            if (iqbVar != null) {
                if (!gd2.v(iqbVar)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = t8dVar.voice_messages_forbidden;
            }
            this.n1 = z;
            if (iqbVar != null && gd2.s(iqbVar) && this.W2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r1 = z2;
        }
        if (this.n1 && this.D0 && !this.o9 && wth.a(getContext())) {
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
            if (!np3.h()) {
                np3.k();
            }
        }
        if (this.e1) {
            f2 = 0.5f;
        }
        a aVar = this.d1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.e1) {
            i = M0(ave.Fl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ax1 ax1Var = this.f1;
        ax1Var.setColorFilter(porterDuffColorFilter);
        ax1Var.invalidate();
        G2(false);
        boolean z8 = this.g1;
        if (!this.B0 && z8) {
            z8 = false;
        }
        if (this.o1 && this.r1) {
            z8 = gg7.g1().getBoolean("currentModeVideo", false);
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
        e2(z7, false);
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.e(l0());
        }
        ax1Var.invalidate();
    }

    public final void L() {
        wue wueVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        vw1 vw1Var = this.j2;
        tw1 tw1Var = this.U0;
        boolean z = false;
        if (i >= 29 && ((wueVar = this.N4) == null ? ave.I.o() : wueVar.a())) {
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
            this.H8.setColorFilter(new PorterDuffColorFilter(en2.f(0.2f, -1, M0(ave.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.I8.setAlpha(138);
            this.J8 = true;
            a2(tw1Var, true, this.H8);
            a2(vw1Var, true, this.H8);
            boolean h1 = ave.h1(wueVar);
            a2(this.p2, h1, this.H8);
            a2(imageView, h1, this.H8);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                a2((View) obj, h1, this.H8);
            }
            ux1 ux1Var = this.I0;
            if (ux1Var != null && ux1Var.length() == 0) {
                z = true;
            }
            a2(ux1Var, z, this.I8);
        } else if (this.J8) {
            this.J8 = false;
            a2(tw1Var, false, null);
            a2(vw1Var, false, null);
            a2(this.p2, false, null);
            a2(imageView, false, null);
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                a2((View) obj2, false, null);
            }
            a2(this.I0, false, null);
        }
    }

    public final boolean L0(float[] fArr) {
        cx1 cx1Var = this.N0;
        if (cx1Var != null && cx1Var.s0) {
            cx1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(cx1Var.getTranslationX()), iArr[1] - Math.round(cx1Var.getTranslationY())};
            View rootView = cx1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + cx1Var.n0) - cx1Var.p0 <= rootView.getWidth() && iArr[0] + cx1Var.n0 + cx1Var.p0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + cx1Var.n0;
                int i2 = iArr[1];
                fArr[1] = i2 + cx1Var.o0;
                fArr[2] = cx1Var.p0;
                fArr[3] = i + cx1Var.q0;
                fArr[4] = i2 + cx1Var.r0;
                return true;
            }
        }
        return false;
    }

    public boolean L1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1():boolean");
    }

    public void L2(int i, boolean z) {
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
        hz1 hz1Var;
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
        ez1 ez1Var;
        ez1 ez1Var2;
        int i10;
        boolean z5;
        float f4;
        hz1 hz1Var2;
        float f5;
        float f6;
        float f7;
        ?? r143;
        int i11;
        long j8;
        long j9;
        float f8;
        float f9;
        hz1 hz1Var3;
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
        hz1 hz1Var4;
        float f11;
        hz1 hz1Var5;
        int i14;
        ?? r5;
        int i15;
        ?? r8;
        float f12;
        float f13;
        int i16;
        long j13;
        hz1 hz1Var6 = hz1.a;
        hz1 hz1Var7 = hz1.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            j3();
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i == 0 && this.G7 && this.H7) {
                V2(false);
                i3 = 4;
                i4 = 1;
                i2 = 2;
                r14 = 0;
                b3(0.0f, 0L, 160L);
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
                        b3(0.0f, 640L, 120L);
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
            i3(z);
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        u3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            pm.r(runnable);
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
                cw6 e0 = cw6.e0(this.U);
                long j14 = this.I3;
                wu1 wu1Var = this.H3;
                if (wu1Var != null && wu1Var.B4) {
                    j13 = wu1Var.b();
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
                qe4.f(e);
            }
            pm.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.m0(r14);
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
            az1 az1Var = this.d2;
            if (az1Var != null) {
                az1Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            ez1 ez1Var3 = this.c1;
            if (l0()) {
                i15 = i3;
            } else {
                i15 = r14;
            }
            ez1Var3.setVisibility(i15);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                if (l0()) {
                    i16 = i3;
                } else {
                    i16 = r14;
                }
                slideTextView.setVisibility(i16);
            }
            az1 az1Var2 = this.d2;
            if (az1Var2 != null) {
                az1Var2.e(l0());
            }
            this.c1.setTranslationX(pm.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(pm.M(20.0f));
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
            e1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            tw1 tw1Var = this.U0;
            qw1 qw1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tw1Var, qw1Var, fArr);
            tw1 tw1Var2 = this.U0;
            qw1 qw1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tw1Var2, qw1Var2, fArr2);
            az1 az1Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(az1Var3, property4, fArr3);
            az1 az1Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(az1Var4, property3, fArr4);
            ez1 ez1Var4 = this.c1;
            boolean z11 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z11 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ez1Var4, property, fArr5);
            ez1 ez1Var5 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ez1Var5, property2, fArr6);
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
            sq0 sq0Var = this.p0;
            if (sq0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(sq0Var, property4, fArr11);
                sq0 sq0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(sq0Var2, property3, fArr12);
                sq0 sq0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z11 ? 1 : 0] = f12;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(sq0Var3, property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z11 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            ux1 ux1Var = this.I0;
            if (l0()) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            float[] fArr14 = new float[i4];
            fArr14[z11 ? 1 : 0] = f13;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(ux1Var, property2, fArr14);
            rw1 rw1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z11 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(rw1Var, property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z11 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                ux1 ux1Var2 = this.I0;
                qw1 qw1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z11 ? 1 : 0] = pm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(ux1Var2, qw1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z11 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                ma9 ma9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(ma9Var, property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z11 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                d79 d79Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(d79Var, property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z11 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                d79 d79Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(d79Var2, property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z11 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                d79 d79Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(d79Var3, property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z11 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean q3 = q3();
                fx1 fx1Var = this.j1;
                if (q3) {
                    fx1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(t43.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z11 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(fx1Var, property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z11 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(pm.M(30.0f));
                dx1 dx1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(dx1Var, property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z11 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            nve nveVar = this.h2;
            if (nveVar != null) {
                qw1 qw1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z11 ? 1 : 0] = pm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(nveVar, qw1Var4, fArr23);
                nve nveVar2 = this.h2;
                qw1 qw1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(nveVar2, qw1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z11 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                vw1 vw1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z11 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(vw1Var, property2, fArr25);
                vw1 vw1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(vw1Var2, property3, fArr26);
                vw1 vw1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z11 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(vw1Var3, property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z11 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            wz1 wz1Var = this.e9;
            if (wz1Var != null) {
                wz1Var.e(z11 ? 1 : 0, z11, i4);
            }
            if (r5 != false && q3()) {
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
                    qe4.f(e2);
                }
            }
            pm.P3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().T4(this.I3, getThreadMessageId());
            this.o3 = false;
            ny1 ny1Var = this.Y0;
            if (ny1Var != null) {
                ny1Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ax1 ax1Var = this.f1;
                if (ax1Var != null) {
                    ax1Var.setScaleX(1.0f);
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
            ux1 ux1Var3 = this.I0;
            if (ux1Var3 != null) {
                ux1Var3.setVisibility(0);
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
                        ma9 ma9Var2 = this.l1;
                        if (ma9Var2 != null) {
                            ma9Var2.setVisibility(8);
                        }
                        rw1 rw1Var2 = this.i1;
                        if (rw1Var2 != null) {
                            rw1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        d79 d79Var4 = this.k1;
                        if (d79Var4 != null) {
                            d79Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f10 = 1.0f;
                    } else {
                        fx1 fx1Var2 = this.j1;
                        if (fx1Var2 != null) {
                            fx1Var2.setVisibility(8);
                            e1();
                        }
                        rw1 rw1Var3 = this.i1;
                        if (rw1Var3 != null) {
                            i12 = 0;
                            rw1Var3.setVisibility(0);
                            f10 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f10 = 1.0f;
                            i12 = 0;
                        }
                        ma9 ma9Var3 = this.l1;
                        if (ma9Var3 != null) {
                            ma9Var3.setVisibility(i12);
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
                    d79 d79Var5 = this.k1;
                    if (d79Var5 != null) {
                        d79Var5.setAlpha(0.0f);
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
                            i14 = c50.d(44.0f, this.N0.l(), 0);
                        } else {
                            i14 = 0;
                        }
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(measuredWidth - i14, pm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = pm.M(7.0f);
                        layoutParams2.rightMargin = pm.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    } else {
                        c5 = '\t';
                        c6 = 7;
                        this.j1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    }
                    e1();
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    if (!z) {
                        h0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f15 = this.g5;
                            if (f15 != 0.0f && this.l1 != null) {
                                float interpolation = t43.j.getInterpolation(Math.max(0.0f, ((f15 - 0.38f) - 0.25f) / 0.37f));
                                ma9 ma9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                ma9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-pm.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        ax1 ax1Var2 = this.f1;
                        if (ax1Var2 != null) {
                            if (this.g1) {
                                hz1Var5 = hz1Var7;
                            } else {
                                hz1Var5 = hz1Var6;
                            }
                            ax1Var2.j(hz1Var5, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        sq0 sq0Var4 = this.p0;
                        if (sq0Var4 != null) {
                            sq0Var4.setAlpha(0.0f);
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
                        F2();
                        e1();
                    } else {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat28 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat28.addUpdateListener(new nv1(this, (byte) 15));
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
                        az1 az1Var5 = this.d2;
                        float[] fArr30 = new float[i4];
                        fArr30[0] = 0.0f;
                        ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(az1Var5, property4, fArr30);
                        az1 az1Var6 = this.d2;
                        float[] fArr31 = new float[i4];
                        fArr31[0] = 0.0f;
                        ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(az1Var6, property3, fArr31);
                        ez1 ez1Var6 = this.c1;
                        float[] fArr32 = new float[i4];
                        fArr32[0] = 0.0f;
                        ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(ez1Var6, property2, fArr32);
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.c1, property, -pm.M(20.0f));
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
                            if (q3() && this.g1) {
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
                            ax1 ax1Var3 = this.f1;
                            if (this.g1) {
                                hz1Var4 = hz1Var7;
                            } else {
                                hz1Var4 = hz1Var6;
                            }
                            ax1Var3.j(hz1Var4, true);
                        } else {
                            i13 = 1;
                        }
                        sq0 sq0Var5 = this.p0;
                        if (sq0Var5 != null) {
                            float[] fArr33 = new float[i13];
                            fArr33[0] = 0.0f;
                            ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(sq0Var5, property2, fArr33);
                            sq0 sq0Var6 = this.p0;
                            float[] fArr34 = new float[i13];
                            fArr34[0] = 0.0f;
                            ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(sq0Var6, property3, fArr34);
                            sq0 sq0Var7 = this.p0;
                            float[] fArr35 = new float[i13];
                            fArr35[0] = 0.0f;
                            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(sq0Var7, property4, fArr35);
                            Animator[] animatorArr20 = new Animator[3];
                            animatorArr20[0] = ofFloat40;
                            animatorArr20[i13] = ofFloat41;
                            animatorArr20[2] = ofFloat42;
                            animatorSet10.playTogether(animatorArr20);
                        }
                        animatorSet10.addListener(new pw1(this, (byte) 11));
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
                            if (q3()) {
                                j12 = 220;
                            } else {
                                j12 = 150;
                            }
                            animatorSet9.setDuration(j12);
                            if (!q3()) {
                                j16 = 430;
                            }
                            animatorSet9.setStartDelay(j16);
                        }
                        this.l3.playTogether(animatorSet10, ofFloat28, animatorSet9);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 4));
                    }
                } else if (i != 2 && i != 5) {
                    ax1 ax1Var4 = this.f1;
                    if (ax1Var4 != null) {
                        ax1Var4.setVisibility(0);
                    }
                    AnimatorSet animatorSet11 = new AnimatorSet();
                    ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                    tw1 tw1Var3 = this.U0;
                    qw1 qw1Var6 = this.S4;
                    if (!this.E0) {
                        f14 = 1.0f;
                    }
                    animatorSet11.playTogether(ofFloat43, ObjectAnimator.ofFloat(tw1Var3, qw1Var6, f14), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                    l lVar4 = this.G2;
                    if (lVar4 != null) {
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(lVar4, property2, 0.0f));
                        this.G2.h();
                    }
                    sq0 sq0Var8 = this.p0;
                    if (sq0Var8 != null) {
                        f7 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(sq0Var8, property4, 1.0f), ObjectAnimator.ofFloat(this.p0, property3, 1.0f), ObjectAnimator.ofFloat(this.p0, property2, 1.0f));
                    } else {
                        f7 = 1.0f;
                    }
                    ax1 ax1Var5 = this.f1;
                    if (ax1Var5 != null) {
                        ax1Var5.setScaleX(f7);
                        this.f1.setScaleY(f7);
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f7));
                        ax1 ax1Var6 = this.f1;
                        if (this.g1) {
                            hz1Var3 = hz1Var7;
                        } else {
                            hz1Var3 = hz1Var6;
                        }
                        ax1Var6.j(hz1Var3, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        E1();
                        nve nveVar3 = this.h2;
                        qw1 qw1Var7 = this.R4;
                        if (!t3() && !this.X6) {
                            f9 = 1.0f;
                        } else {
                            f9 = 0.0f;
                        }
                        i11 = 1;
                        r143 = 0;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(nveVar3, qw1Var7, f9), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet11.playTogether(A());
                        vw1 vw1Var4 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(vw1Var4, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    dx1 dx1Var2 = this.B2;
                    if (dx1Var2 != null) {
                        if (this.X6) {
                            f8 = 0.0f;
                        } else {
                            f8 = 1.0f;
                        }
                        float[] fArr36 = new float[i11];
                        fArr36[r143] = f8;
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(dx1Var2, property2, fArr36);
                        ValueAnimator p2 = p(0.0f);
                        Animator[] animatorArr21 = new Animator[2];
                        animatorArr21[r143] = ofFloat44;
                        animatorArr21[i11] = p2;
                        animatorSet11.playTogether(animatorArr21);
                    }
                    animatorSet11.setDuration(150L);
                    animatorSet11.setStartDelay(200L);
                    AnimatorSet animatorSet12 = new AnimatorSet();
                    ez1 ez1Var7 = this.c1;
                    float[] fArr37 = new float[i11];
                    fArr37[r143] = 0.0f;
                    ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(ez1Var7, property2, fArr37);
                    ez1 ez1Var8 = this.c1;
                    float[] fArr38 = new float[i11];
                    fArr38[r143] = pm.M(40.0f);
                    ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(ez1Var8, property, fArr38);
                    SlideTextView slideTextView7 = this.c2;
                    float[] fArr39 = new float[i11];
                    fArr39[r143] = 0.0f;
                    ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(slideTextView7, property2, fArr39);
                    SlideTextView slideTextView8 = this.c2;
                    float[] fArr40 = new float[i11];
                    fArr40[r143] = pm.M(40.0f);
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
                    J2();
                    ux1 ux1Var4 = this.I0;
                    float[] fArr42 = new float[i11];
                    fArr42[r143] = 1.0f;
                    ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(ux1Var4, property2, fArr42);
                    if (this.s == 1.0f) {
                        j9 = 150;
                    } else {
                        j9 = 450;
                    }
                    ofFloat50.setStartDelay(j9);
                    ofFloat50.setDuration(200L);
                    this.l3.playTogether(animatorSet11, animatorSet12, ofFloat50, ofFloat49);
                } else {
                    ax1 ax1Var7 = this.f1;
                    if (ax1Var7 != null) {
                        ax1Var7.setVisibility(0);
                    }
                    this.c3 = true;
                    e1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        pm.i3(new fw1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                        tw1 tw1Var4 = this.U0;
                        qw1 qw1Var8 = this.S4;
                        if (this.E0) {
                            f6 = 0.5f;
                        } else {
                            f6 = 1.0f;
                        }
                        i7 = 1;
                        animatorSet13.playTogether(ofFloat51, ObjectAnimator.ofFloat(tw1Var4, qw1Var8, f6), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f));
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
                        ofFloat52.setInterpolator(t43.g);
                        AnimatorSet animatorSet14 = this.l3;
                        Animator[] animatorArr23 = new Animator[i17];
                        animatorArr23[c2] = ofFloat52;
                        animatorSet14.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    sq0 sq0Var9 = this.p0;
                    if (sq0Var9 != null) {
                        float[] fArr44 = new float[i17];
                        fArr44[c2] = 1.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(sq0Var9, property4, fArr44);
                        sq0 sq0Var10 = this.p0;
                        float[] fArr45 = new float[i17];
                        fArr45[c2] = 1.0f;
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(sq0Var10, property3, fArr45);
                        sq0 sq0Var11 = this.p0;
                        float[] fArr46 = new float[i17];
                        fArr46[c2] = 1.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(sq0Var11, property2, fArr46);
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
                        ez1 ez1Var9 = this.c1;
                        float[] fArr48 = new float[i17];
                        fArr48[c2] = 0.0f;
                        ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(ez1Var9, property2, fArr48);
                        ez1 ez1Var10 = this.c1;
                        float[] fArr49 = new float[i17];
                        fArr49[c2] = -pm.M(20.0f);
                        ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(ez1Var10, property, fArr49);
                        SlideTextView slideTextView10 = this.c2;
                        float[] fArr50 = new float[i17];
                        fArr50[c2] = 0.0f;
                        ObjectAnimator ofFloat59 = ObjectAnimator.ofFloat(slideTextView10, property2, fArr50);
                        SlideTextView slideTextView11 = this.c2;
                        valueAnimator = f0;
                        float[] fArr51 = new float[1];
                        fArr51[c2] = -pm.M(20.0f);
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
                        vw1 vw1Var5 = this.j2;
                        if (vw1Var5 != null && vw1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        vw1 vw1Var6 = this.p2;
                        if (vw1Var6 != null && vw1Var6.getVisibility() == 0) {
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
                            E1();
                            nve nveVar4 = this.h2;
                            qw1 qw1Var9 = this.R4;
                            if (!t3() && !this.X6) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            i10 = 1;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(nveVar4, qw1Var9, f5), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet13.playTogether(A());
                            vw1 vw1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(vw1Var7, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        wz1 wz1Var2 = this.e9;
                        boolean z12 = z5;
                        if (wz1Var2 != null) {
                            wz1Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        vw1 vw1Var8 = this.p2;
                        if (vw1Var8 != null) {
                            float[] fArr52 = new float[i10];
                            fArr52[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(vw1Var8, property3, fArr52);
                            vw1 vw1Var9 = this.p2;
                            float[] fArr53 = new float[i10];
                            fArr53[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(vw1Var9, property4, fArr53);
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
                            ax1 ax1Var8 = this.f1;
                            if (this.g1) {
                                hz1Var2 = hz1Var7;
                            } else {
                                hz1Var2 = hz1Var6;
                            }
                            ax1Var8.j(hz1Var2, i10);
                        }
                        dx1 dx1Var3 = this.B2;
                        if (dx1Var3 != null) {
                            if (this.X6) {
                                f4 = 0.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            float[] fArr57 = new float[i10];
                            fArr57[0] = f4;
                            ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(dx1Var3, property2, fArr57);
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
                            E1();
                            ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                            nve nveVar5 = this.h2;
                            qw1 qw1Var10 = this.R4;
                            if (!t3() && !this.X6) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            r42 = true;
                            animatorSet16.playTogether(ofFloat67, ObjectAnimator.ofFloat(nveVar5, qw1Var10, f3));
                            animatorSet16.playTogether(A());
                            vw1 vw1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet16.playTogether(ObjectAnimator.ofFloat(vw1Var10, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        wz1 wz1Var3 = this.e9;
                        boolean z13 = z4;
                        int i18 = r42;
                        if (wz1Var3 != null) {
                            wz1Var3.e(z13 ? 1 : 0, z13, i18);
                        }
                        dx1 dx1Var4 = this.B2;
                        if (dx1Var4 != null) {
                            if (this.X6) {
                                f2 = 0.0f;
                            } else {
                                f2 = 1.0f;
                            }
                            float[] fArr58 = new float[i18];
                            fArr58[z13 ? 1 : 0] = f2;
                            ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(dx1Var4, property2, fArr58);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat68;
                            animatorArr32[i18] = p4;
                            animatorSet16.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet16.setDuration(150L);
                        animatorSet16.setStartDelay(110L);
                        animatorSet16.addListener(new pw1(this, (byte) 12));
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
                    if (valueAnimator != null && (ez1Var = this.c1) != null) {
                        ez1Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(ez1Var2.getHeight() / 2.0f);
                        AnimatorSet animatorSet18 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(this.c1, property2, 0.0f);
                        ez1 ez1Var11 = this.c1;
                        animatorSet18.playTogether(ofFloat69, ObjectAnimator.ofFloat(ez1Var11, property, ez1Var11.getTranslationX() - pm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, property3, 0.94f), ObjectAnimator.ofFloat(this.c1, property4, 0.94f));
                        animatorSet18.setDuration(140L);
                        animatorSet18.setInterpolator(t43.g);
                        this.l3.playTogether(animatorSet18);
                    } else {
                        i8 = 1;
                        c3 = 0;
                    }
                    this.K = 0.0f;
                    J2();
                    ux1 ux1Var5 = this.I0;
                    float[] fArr59 = new float[i8];
                    fArr59[c3] = 1.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(ux1Var5, property2, fArr59);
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
                        ofFloat70.setInterpolator(t43.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet z32 = z3();
                        if (z32 != null) {
                            this.l3.playTogether(z32);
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
                        duration5.setInterpolator(t43.j);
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
                    az1 az1Var7 = this.d2;
                    if (az1Var7 != null) {
                        if (this.G1) {
                            az1Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean q32 = q3();
                            az1 az1Var8 = this.d2;
                            if (q32) {
                                az1Var8.c();
                            } else {
                                az1Var8.b();
                            }
                        }
                    }
                }
            } else {
                float f16 = 0.5f;
                ax1 ax1Var9 = this.f1;
                if (ax1Var9 != null) {
                    ax1Var9.setVisibility(0);
                }
                AnimatorSet animatorSet21 = this.l3;
                ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                tw1 tw1Var5 = this.U0;
                qw1 qw1Var11 = this.S4;
                if (!this.E0) {
                    f16 = 1.0f;
                }
                animatorSet21.playTogether(ofFloat72, ObjectAnimator.ofFloat(tw1Var5, qw1Var11, f16), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.c1, property2, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                sq0 sq0Var12 = this.p0;
                if (sq0Var12 != null) {
                    AnimatorSet animatorSet22 = this.l3;
                    float[] fArr63 = new float[i5];
                    f = 1.0f;
                    fArr63[c] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(sq0Var12, property4, fArr63);
                    sq0 sq0Var13 = this.p0;
                    float[] fArr64 = new float[i5];
                    fArr64[c] = 1.0f;
                    ObjectAnimator ofFloat74 = ObjectAnimator.ofFloat(sq0Var13, property3, fArr64);
                    sq0 sq0Var14 = this.p0;
                    float[] fArr65 = new float[i5];
                    fArr65[c] = 1.0f;
                    ObjectAnimator ofFloat75 = ObjectAnimator.ofFloat(sq0Var14, property2, fArr65);
                    Animator[] animatorArr36 = new Animator[3];
                    animatorArr36[c] = ofFloat73;
                    animatorArr36[i5] = ofFloat74;
                    animatorArr36[2] = ofFloat75;
                    animatorSet22.playTogether(animatorArr36);
                } else {
                    f = 1.0f;
                }
                ax1 ax1Var10 = this.f1;
                if (ax1Var10 != null) {
                    ax1Var10.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f));
                    ax1 ax1Var11 = this.f1;
                    if (this.g1) {
                        hz1Var = hz1Var7;
                    } else {
                        hz1Var = hz1Var6;
                    }
                    ax1Var11.j(hz1Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet23 = this.l3;
                    ValueAnimator p5 = p(0.0f);
                    dx1 dx1Var5 = this.B2;
                    float[] fArr66 = new float[i6];
                    fArr66[0] = 1.0f;
                    ObjectAnimator ofFloat76 = ObjectAnimator.ofFloat(dx1Var5, property2, fArr66);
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
                    E1();
                    AnimatorSet animatorSet24 = this.l3;
                    z3 = true;
                    r142 = 0;
                    float f17 = 0.0f;
                    ObjectAnimator ofFloat77 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                    nve nveVar6 = this.h2;
                    qw1 qw1Var12 = this.R4;
                    if (!t3()) {
                        f17 = 1.0f;
                    }
                    animatorSet24.playTogether(ofFloat77, ObjectAnimator.ofFloat(nveVar6, qw1Var12, f17));
                    this.l3.playTogether(A());
                    AnimatorSet animatorSet25 = this.l3;
                    vw1 vw1Var11 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet25.playTogether(ObjectAnimator.ofFloat(vw1Var11, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r07 = this.e9;
                if (r07 != 0) {
                    r07.e(r142, r142, z3);
                }
                this.c3 = z3;
                e1();
                this.l3.setDuration(150L);
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            ez1 ez1Var12 = this.c1;
            if (ez1Var12 != null) {
                ez1Var12.c();
            }
        } else {
            return;
        }
        this.R3.i();
        P2();
        this.u7 = i;
        t0();
        if (this.o1) {
            H2(this.t7);
        }
    }

    public final void M(boolean z) {
        String str;
        boolean z2;
        z77 z77Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.I3 < 0 && this.O4 && this.R2 == null && (u54.g(this.U).e(str, this.V8) > 0 || ((z77Var = this.L3) != null && z77.q3(z77Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        zn0 zn0Var = this.i9;
        if (zn0Var.f != z2) {
            z3 = true;
        }
        zn0Var.a(z2, z);
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.y = z2;
            cx1Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final int M0(int i) {
        if (i == ave.Of) {
            i = ave.Je;
        }
        wue wueVar = this.N4;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    public boolean M1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(boolean, int, int, long, boolean):boolean");
    }

    public final void M2() {
        int M0 = M0(ave.Uf);
        int M02 = M0(ave.De);
        int M03 = M0(ave.Pf);
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.h(M0, "Cup Red");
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

    public final boolean N0() {
        if (this.p9 == 3) {
            return true;
        }
        return false;
    }

    public final void N1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                R0(false);
            } else if (z3) {
                w1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.G(true, z, z2, true);
        }
        V1(false, !this.b3);
    }

    public final void N2() {
        boolean z;
        xn9 xn9Var = this.u2;
        if (xn9Var != null) {
            boolean z2 = this.v2;
            if (this.w2 != null && this.R2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.v2 = z;
            cx1 cx1Var = this.N0;
            ImageView imageView = this.V0;
            tw1 tw1Var = this.U0;
            if (z) {
                xn9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.setVisibility(8);
                }
                tw1Var.setVisibility(8);
                imageView.setVisibility(0);
                cx1Var.setLocked(!zhf.h(this.U).p());
            } else {
                xn9Var.setVisibility(8);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ux1Var2.setVisibility(0);
                }
                tw1Var.setVisibility(0);
                imageView.setVisibility(8);
                cx1Var.setLocked(false);
            }
            E2();
            if (z2 != this.v2) {
                R(true);
            }
        }
    }

    public final void O() {
        boolean z;
        boolean z2;
        String str;
        jqb jqbVar;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            e2(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (nth.y(this.I3)) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            if (gd2.T(O0) && !O0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !O0.creator && ((jqbVar = O0.admin_rights) == null || !jqbVar.post_messages)) {
                this.W2 = false;
            }
            this.B0 = gd2.s(O0);
            this.C0 = gd2.v(O0);
        } else {
            z = false;
        }
        if (!oia.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (oia.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences g1 = gg7.g1();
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
        e2(z3, false);
    }

    public final boolean O0() {
        ux1 ux1Var = this.I0;
        if (ux1Var != null && ux1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void O1() {
        wj5 wj5Var = this.P;
        if (wj5Var == null) {
            return;
        }
        wj5Var.v(wx3.p(pm.X2(rf6.a0(null, null, 2131743175, iif.k(this.H3.h(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new jv1(this, (byte) 11)));
        wj5 wj5Var2 = this.P;
        wj5Var2.h = wj5.a(wj5Var2.getText(), this.P.getTextPaint());
    }

    public final void O2(boolean z) {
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
        jqb jqbVar;
        boolean y = nth.y(this.I3);
        ImageView imageView = this.A2;
        int i4 = 0;
        if (y) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = gg7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            if (gd2.T(O0) && ((O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.post_messages)) && !O0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z2 = z2;
            if (imageView != null) {
                l43 l43Var = this.i0;
                if (l43Var == null) {
                    l43Var = new l43(getContext(), 2131231519);
                    this.i0 = l43Var;
                }
                l43Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            nve nveVar = this.h2;
            if (nveVar != null) {
                if (nveVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                H2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.R3 != null && !e() && this.R3.e0()) {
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
        dx1 dx1Var = this.B2;
        if (dx1Var != null) {
            if ((dx1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            dx1 dx1Var2 = this.B2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            dx1Var2.setTag(num);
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
            dx1 dx1Var3 = this.B2;
            if (dx1Var3 != null) {
                if (z4) {
                    dx1Var3.setVisibility(0);
                }
                this.B2.setPivotX(pm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                dx1 dx1Var4 = this.B2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dx1Var4, View.ALPHA, f4);
                dx1 dx1Var5 = this.B2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dx1Var5, View.SCALE_X, f3);
                dx1 dx1Var6 = this.B2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(dx1Var6, View.SCALE_Y, f5));
                this.E2.setDuration(180L);
                this.E2.addListener(new ow1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        dx1 dx1Var7 = this.B2;
        if (dx1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dx1Var7.setVisibility(i2);
            dx1 dx1Var8 = this.B2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dx1Var8.setAlpha(f);
            dx1 dx1Var9 = this.B2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            dx1Var9.setScaleX(f2);
            dx1 dx1Var10 = this.B2;
            if (z4) {
                f5 = 1.0f;
            }
            dx1Var10.setScaleY(f5);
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

    @Override
    public final void P(int i, boolean z) {
        boolean z2;
        z77 z77Var;
        ux1 ux1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        vbg vbgVar;
        boolean z4 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            if (i > 0) {
                z4 = true;
            }
            this.r3 = z4;
            J();
            return;
        }
        if (i > pm.M(50.0f) && this.r3 && !pm.E) {
            if (z) {
                this.q3 = i;
                gg7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                gg7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean a1 = a1();
        cqa cqaVar = this.e2;
        wu1 wu1Var = this.H3;
        if (a1) {
            if (z) {
                i2 = this.q3;
            } else {
                i2 = this.p3;
            }
            if (wu1Var != null && wu1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) wu1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                ky1 ky1Var = this.z2;
                if (!ky1Var.f) {
                    i2 = Math.min(ky1Var.getKeyboardHeight(), i2);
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
            ky1 ky1Var2 = this.z2;
            if (ky1Var2 != null) {
                ky1Var2.setPanelHeight(i2);
                vbg vbgVar2 = this.d9;
                if (vbgVar2 != null && i2 > 0 && this.X2 == 1) {
                    ((ybg) vbgVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i3 = layoutParams.width) != (i4 = pm.q.x) || layoutParams.height != i2) && ((vbgVar = this.d9) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (vbgVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (cqaVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        cqaVar.requestLayout();
                        s1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && B1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.d9 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new pw1(this, (byte) 0));
                            pm.i3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            s1();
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
        J();
        if (this.r3 && a1() && this.t4 == null) {
            p2(0, this.X2, true, true);
        } else if (!this.r3 && !a1() && (z77Var = this.e3) != null && this.L3 != z77Var && !N0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(wu1Var) && (((ux1Var = this.I0) == null || TextUtils.isEmpty(ux1Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = cqaVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            p2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z3 = this.r3) && z3 != z5 && !a1()) {
            this.s3 = 0;
            cqaVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            pm.r(this.j4);
        }
        s1();
    }

    public final void P0() {
        wj5 wj5Var = this.R;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = this.P;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
    }

    public final void P1(bm6 bm6Var, boolean z) {
        this.V8 = bm6Var;
        if (bm6Var.m() == 1 && ((qlb) bm6Var.n(0)).user_id == this.I3) {
            qlb qlbVar = (qlb) bm6Var.n(0);
            tmb tmbVar = qlbVar.menu_button;
            if (tmbVar instanceof umb) {
                umb umbVar = (umb) tmbVar;
                this.m0 = umbVar.text;
                this.n0 = umbVar.url;
                this.p9 = 3;
            } else if (!qlbVar.commands.isEmpty()) {
                this.p9 = 2;
            } else {
                this.p9 = 1;
            }
        } else {
            this.p9 = 1;
        }
        rq0 rq0Var = this.r0;
        if (rq0Var != null) {
            rq0Var.F(bm6Var);
        }
        B2(z);
        M(z);
    }

    public final void P2() {
        Q2(true);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        rw1 rw1Var;
        float f3 = 0.0f;
        if (i == 0) {
            exf exfVar = this.V1;
            if (exfVar != null) {
                exfVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (rw1Var = this.i1) != null && rw1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - pm.M(44.0f));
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
                i8a i8aVar = this.M0;
                i8aVar.setAlpha(f);
                i8aVar.setScaleX(pm.V1(0.5f, 1.0f, f));
                i8aVar.setScaleY(pm.V1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                i8aVar.setVisibility(i2);
            } else if (i == 3) {
                float V1 = pm.V1(1.0f, 0.79f, f);
                rw1 rw1Var2 = this.s2;
                rw1Var2.setScaleX(V1);
                rw1Var2.setScaleY(pm.V1(1.0f, 0.79f, f));
                float V12 = pm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(pm.V1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                cx1 cx1Var = this.N0;
                if (cx1Var != null) {
                    cx1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final void Q0() {
        S0(true, false, true);
    }

    public final void Q1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        B2(z2);
    }

    public void Q2(boolean z) {
        R2(false, z);
    }

    public final void R(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R(boolean):void");
    }

    public final void R0(boolean z) {
        S0(z, false, true);
    }

    public final void R1(defpackage.z77 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R1(z77, boolean, boolean):void");
    }

    public final void R2(boolean z, boolean z2) {
        bnc bncVar;
        iqb iqbVar;
        bnc bncVar2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        ux1 ux1Var;
        sba sbaVar;
        sba sbaVar2;
        AnimatorSet animatorSet;
        rw1 rw1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                bncVar2 = this.R3.t();
                iqbVar = null;
            } else {
                iqb O0 = gg7.w1(this.U).O0(Long.valueOf(-this.I3));
                lqb P0 = gg7.w1(this.U).P0(-this.I3);
                if (P0 != null) {
                    bncVar = P0.default_send_as;
                } else {
                    bncVar = null;
                }
                bnc bncVar3 = bncVar;
                iqbVar = O0;
                bncVar2 = bncVar3;
            }
            if (bncVar2 == null && this.R3.L() != null && !this.R3.L().peers.isEmpty()) {
                bncVar2 = this.R3.L().peers.get(0).peer;
            }
            wu1 wu1Var = this.H3;
            boolean z4 = true;
            if (!z && bncVar2 != null && ((this.R3.L() == null || this.R3.L().peers.size() > 1) && !Z0() && !d1() && (((animatorSet = this.l3) == null || !animatorSet.isRunning() || this.b6) && (((rw1Var = this.i1) == null || rw1Var.getVisibility() != 0) && ((this.o9 || ((!gd2.V(iqbVar) || gd2.k(iqbVar)) && !gd2.p0(iqbVar))) && (wu1Var == null || wu1Var.k4 != 9)))))) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j0();
            }
            if (bncVar2 != null) {
                int i = (bncVar2.channel_id > 0L ? 1 : (bncVar2.channel_id == 0L ? 0 : -1));
                int i2 = this.U;
                if (i != 0) {
                    iqb O02 = gg7.w1(i2).O0(Long.valueOf(bncVar2.channel_id));
                    if (O02 != null && (sbaVar2 = this.t0) != null) {
                        sbaVar2.setAvatar(O02);
                        this.t0.setContentDescription(rf6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(bncVar2.user_id));
                    if (b2 != null && (sbaVar = this.t0) != null) {
                        sbaVar.setAvatar(b2);
                        this.t0.setContentDescription(rf6.a0(null, null, 2131754771, uv2.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            sba sbaVar3 = this.t0;
            if (sbaVar3 == null || sbaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = pm.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            sba sbaVar4 = this.t0;
            if (sbaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sbaVar4.getLayoutParams();
                sba sbaVar5 = this.t0;
                if (z3) {
                    f3 = ((-sbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-sbaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                sba sbaVar6 = this.t0;
                if (sbaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) sbaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                int i3 = 8;
                tw1 tw1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (ux1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + ux1Var.getLeft();
                    float translationX2 = tw1Var.getTranslationX() + tw1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    ux1 ux1Var2 = this.I0;
                    ux1Var2.getViewTreeObserver().addOnPreDrawListener(new iy1(this, ux1Var2, translationX, translationX2));
                } else if ((this.o9 || (wu1Var != null && wu1Var.k7() == 0 && wu1Var.l6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    sba sbaVar7 = this.t0;
                    if (sbaVar7 != null) {
                        sbaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    J2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new ov1(this, f8, f6, f, f7, (byte) 1));
                    duration.addListener(new jy1(this, z3, f, f8, f7, f6));
                    duration.start();
                    sba sbaVar8 = this.t0;
                    if (sbaVar8 != null) {
                        sbaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        j0();
                    }
                    sba sbaVar9 = this.t0;
                    if (sbaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        sbaVar9.setVisibility(i3);
                        this.t0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    tw1Var.setTranslationX(f5);
                    this.K = f5;
                    J2();
                    sba sbaVar10 = this.t0;
                    if (sbaVar10 != null) {
                        sbaVar10.setAlpha(f9);
                        this.t0.setTag(null);
                    }
                }
            }
        }
    }

    public final void S() {
        int i;
        if (this.Y0 != null) {
            Point point = pm.q;
            if (point.x > point.y) {
                i = this.q3;
            } else {
                i = this.p3;
            }
            int M = ((((this.g2 - pm.m) - pm.n) - pm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, pm.M(175.0f) + i);
            }
            int i2 = this.Y0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.t4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.t4 = null;
                }
                this.v4 = M;
                qx1 qx1Var = this.l4;
                if (i2 > M) {
                    fw1 fw1Var = new fw1(this, (byte) 0);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = fw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vbg vbgVar = this.d9;
                        int i3 = this.v4 - i;
                        if (vbgVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i3), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new nv1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(t43.f);
                        animatorSet2.addListener(new w5(this, fw1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    ux1 ux1Var = this.I0;
                    if (ux1Var != null) {
                        int selectionStart = ux1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        ux1 ux1Var2 = this.I0;
                        ux1Var2.setText(ux1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    vbg vbgVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (vbgVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i4), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new nv1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(t43.f);
                    animatorSet3.addListener(new pw1(this, (byte) 1));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                vbg vbgVar3 = this.d9;
                if (vbgVar3 != null) {
                    ((ybg) vbgVar3).h(M);
                }
            }
        }
    }

    public final boolean S0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (a1()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    gg7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                g2(0, true);
                ny1 ny1Var = this.Y0;
                if (ny1Var != null) {
                    ny1Var.r(true);
                }
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                }
                h2(false, true, false, true);
                if (this.q4) {
                    R(true);
                    return true;
                }
            } else if (this.J2 != 0) {
                g2(0, false);
                this.Y0.r(false);
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ux1Var2.requestFocus();
                }
            } else if (this.r4) {
                h2(false, true, false, true);
                return true;
            } else {
                if (z3 && !z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                p2(0, 0, true, z4);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void S1(z77 z77Var, String str, boolean z, boolean z2) {
        ux1 ux1Var;
        s8d s8dVar;
        fba d;
        String str2;
        if (str != null && getVisibility() == 0 && (ux1Var = this.I0) != null) {
            v8a v8aVar = null;
            r16 = null;
            s8d s8dVar2 = null;
            if (z) {
                String obj = ux1Var.getText().toString();
                if (z77Var != null && nth.y(this.I3)) {
                    s8dVar2 = gg7.w1(this.V.a).b2(Long.valueOf(z77Var.k.from_id.user_id));
                }
                s8d s8dVar3 = s8dVar2;
                if ((this.g3 != 1 || z2) && s8dVar3 != null && s8dVar3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = zo6.o(str, "@", iif.p(s8dVar3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = c50.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.J3 = true;
                this.I0.setText(str2);
                ux1 ux1Var2 = this.I0;
                ux1Var2.setSelection(ux1Var2.getText().length());
                this.J3 = false;
                vy1 vy1Var = this.R3;
                if (vy1Var != null) {
                    vy1Var.w0(this.I0.getText(), true, false);
                }
                if (!this.r3 && this.X2 == -1) {
                    v1();
                }
            } else if (this.K0 > 0 && !e()) {
                vy1 vy1Var2 = this.R3;
                if (vy1Var2 != null) {
                    cz1 cz1Var = this.J0;
                    vy1Var2.H0(cz1Var, ((kpa) cz1Var.c).getText(), true);
                }
            } else {
                if (z77Var != null && nth.y(this.I3)) {
                    s8dVar = gg7.w1(this.V.a).b2(Long.valueOf(z77Var.k.from_id.user_id));
                } else {
                    s8dVar = null;
                }
                if ((this.g3 != 1 || z2) && s8dVar != null && s8dVar.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    d = fba.d(zo6.o(str, "@", iif.p(s8dVar)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    d = fba.d(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                wu1 wu1Var = this.H3;
                if (wu1Var != null) {
                    v8aVar = wu1Var.h7();
                }
                d.K = v8aVar;
                d.Q = this.G8;
                this.G8 = 0L;
                this.N0.setEffect(0L);
                v(d);
                hba.B(this.U).q0(d);
            }
        }
    }

    public final void S2() {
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
            H2(this.t7);
        }
        if (this.o9) {
            Z();
            boolean x = x();
            int i3 = this.U;
            if (x) {
                int[] iArr = gg7.w1(i3).Z3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = pj5.b(i3, (int) starsPrice, 1);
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
                            i2 = ave.j7;
                        } else {
                            i2 = ave.s6;
                        }
                        numberTextView2.setTextColor(M0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.f0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new pw1(this, (byte) 3));
                }
            }
        }
    }

    public final void T() {
        this.k9 = E(true);
        t0();
        float E = E(false);
        if (this.j9 != E) {
            this.j9 = E;
            m1(E);
        }
    }

    public final void T0(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.T0(boolean):void");
    }

    public final void T1(int i, long j) {
        this.I3 = j;
        pm.h3(new fw1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            ws7 f = ws7.f(this.U);
            int i2 = ws7.n2;
            f.n(this, i2);
            ws7 f2 = ws7.f(this.U);
            int i3 = ws7.q2;
            f2.n(this, i3);
            ws7 f3 = ws7.f(this.U);
            int i4 = ws7.r2;
            f3.n(this, i4);
            ws7 f4 = ws7.f(this.U);
            int i5 = ws7.o2;
            f4.n(this, i5);
            ws7 f5 = ws7.f(this.U);
            int i6 = ws7.d6;
            f5.n(this, i6);
            ws7 f6 = ws7.f(this.U);
            int i7 = ws7.g4;
            f6.n(this, i7);
            ws7 f7 = ws7.f(this.U);
            int i8 = ws7.p2;
            f7.n(this, i8);
            ws7 f8 = ws7.f(this.U);
            int i9 = ws7.m2;
            f8.n(this, i9);
            ws7 f9 = ws7.f(this.U);
            int i10 = ws7.s;
            f9.n(this, i10);
            ws7 f10 = ws7.f(this.U);
            int i11 = ws7.t2;
            f10.n(this, i11);
            ws7 f11 = ws7.f(this.U);
            int i12 = ws7.v2;
            f11.n(this, i12);
            ws7 f12 = ws7.f(this.U);
            int i13 = ws7.g2;
            f12.n(this, i13);
            ws7 f13 = ws7.f(this.U);
            int i14 = ws7.B0;
            f13.n(this, i14);
            ws7 f14 = ws7.f(this.U);
            int i15 = ws7.K;
            f14.n(this, i15);
            ws7 f15 = ws7.f(this.U);
            int i16 = ws7.p1;
            f15.n(this, i16);
            ws7 f16 = ws7.f(this.U);
            int i17 = ws7.u2;
            f16.n(this, i17);
            ws7 f17 = ws7.f(this.U);
            int i18 = ws7.U2;
            f17.n(this, i18);
            ws7 f18 = ws7.f(this.U);
            int i19 = ws7.b3;
            f18.n(this, i19);
            ws7 f19 = ws7.f(this.U);
            int i20 = ws7.o5;
            f19.n(this, i20);
            ws7 f20 = ws7.f(this.U);
            int i21 = ws7.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = l5.a(i);
            ws7.f(this.U).b(this, i2);
            ws7.f(this.U).b(this, i3);
            ws7.f(this.U).b(this, i4);
            ws7.f(this.U).b(this, i5);
            ws7.f(this.U).b(this, i6);
            ws7.f(this.U).b(this, i7);
            ws7.f(this.U).b(this, i8);
            ws7.f(this.U).b(this, i9);
            ws7.f(this.U).b(this, i10);
            ws7.f(this.U).b(this, i11);
            ws7.f(this.U).b(this, i12);
            ws7.f(this.U).b(this, i13);
            ws7.f(this.U).b(this, i14);
            ws7.f(this.U).b(this, i15);
            ws7.f(this.U).b(this, i16);
            ws7.f(this.U).b(this, i17);
            ws7.f(this.U).b(this, i18);
            ws7.f(this.U).b(this, i19);
            ws7.f(this.U).b(this, i20);
            ws7.f(this.U).b(this, i21);
        }
        boolean z = true;
        this.D0 = true;
        if (nth.y(this.I3)) {
            this.D0 = gd2.q(gg7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        O2(false);
        I2(false);
        x2();
        O();
        K();
        G2(false);
        if (this.I0 != null) {
            wu1 wu1Var = this.H3;
            if (wu1Var == null || !wu1Var.getFragmentBeginToShow()) {
                z = false;
            }
            Q2(z);
        }
    }

    public final void T2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.T2():void");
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
            rw1 rw1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rw1Var.getLayoutParams();
            if (z) {
                i = this.y2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = pm.M(9.0f) + i;
            rw1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            int M = pm.M(44.0f);
            if (z) {
                i2 = this.y2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(M + i2);
            if (this.r4) {
                if (this.J2 == 0) {
                    h2(false, true, false, true);
                } else {
                    S();
                }
            }
        }
    }

    public final void U0() {
        H1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            fx1Var.a(true);
        }
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        fx1 fx1Var2 = this.j1;
        if (fx1Var2 != null) {
            fx1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setAlpha(1.0f);
            this.K = 0.0f;
            J2();
            this.I0.requestFocus();
        }
        rw1 rw1Var = this.i1;
        if (rw1Var != null) {
            rw1Var.setVisibility(8);
        }
        e1();
    }

    public final void U1(defpackage.z77 r19, defpackage.u77 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.U1(z77, u77, boolean):void");
    }

    public final void U2() {
        boolean z;
        cx1 cx1Var = this.N0;
        if (cx1Var == null) {
            return;
        }
        if (this.M1 && this.W1 && !this.x3 && !C1()) {
            z = true;
        } else {
            z = false;
        }
        jv1 jv1Var = this.e6;
        pm.r(jv1Var);
        if (z) {
            pm.i3(jv1Var, 250L);
        } else {
            cx1Var.setIconDimmed(false);
        }
    }

    public final void V() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            cw6.e0(this.U).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public void V0(boolean z) {
        if (this.y2 != null && this.X3) {
            fw1 fw1Var = this.c0;
            if (fw1Var != null) {
                pm.r(fw1Var);
            }
            this.X3 = false;
            this.Y3 = false;
            if (this.Z3) {
                this.g9.a(false, z);
            }
        }
    }

    public final void V1(boolean z, boolean z2) {
        int currentPage;
        hz1 hz1Var;
        ux1 ux1Var;
        rw1 rw1Var;
        tw1 tw1Var = this.U0;
        if (tw1Var != null) {
            if (this.o3 || ((rw1Var = this.i1) != null && rw1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                F2();
                z2 = false;
            }
            hz1 hz1Var2 = hz1.f;
            hz1 hz1Var3 = hz1.e;
            if (z && this.X2 == 0) {
                if (this.D0) {
                    hz1Var = hz1.d;
                } else {
                    return;
                }
            } else {
                ny1 ny1Var = this.Y0;
                if (ny1Var == null) {
                    currentPage = gg7.f1().getInt("selected_page", 0);
                } else {
                    currentPage = ny1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.B3 || this.C3) && ((ux1Var = this.I0) == null || TextUtils.isEmpty(ux1Var.getText())))) {
                    if (currentPage == 1) {
                        hz1Var = hz1.c;
                    } else {
                        hz1Var = hz1Var2;
                    }
                } else {
                    hz1Var = hz1Var3;
                }
            }
            if (!this.D0 && hz1Var == hz1Var3) {
                hz1Var3 = hz1Var2;
            } else if (this.b || hz1Var == hz1Var3) {
                hz1Var3 = hz1Var;
            }
            tw1Var.j(hz1Var3, z2);
            if (hz1Var3 == hz1Var2 && this.Y0 == null) {
                cw6.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = gg7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    wx3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void V2(boolean z) {
        t43 t43Var;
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
                if (e3(true)) {
                    this.G7 = true;
                    this.M7 = 1.0f;
                    o3(true);
                    ValueAnimator valueAnimator = this.R7;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ma2 I0 = I0();
                    if (I0 != null) {
                        I0.setInputBubbleExtraAlpha(0.0f);
                    }
                    cx1 cx1Var = this.N0;
                    if (cx1Var != null) {
                        cx1Var.invalidate();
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
                    t43Var = t43.g;
                    f = 1.0f;
                } else {
                    t43Var = t43.h;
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
                    startDelay.setDuration(j2).setInterpolator(t43Var).start();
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
                    startDelay2.setDuration(j3).setInterpolator(t43Var).start();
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
                    ofFloat.addUpdateListener(new ov1(this, f7, f8, f9, f10, (byte) 0));
                    ofFloat.setDuration(360L);
                    ofFloat.setInterpolator(z9);
                    ofFloat.start();
                    this.N7 = ofFloat;
                    return;
                }
                float f11 = f2;
                this.N7 = k3(this.N7, this.I7, f11, 0.3f, 0.06f, new nv1(this, (byte) 2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = k3(this.O7, this.J7, f11, 0.4f, 0.06f, new nv1(this, (byte) 3));
                ValueAnimator valueAnimator7 = this.P7;
                float f12 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = k3(valueAnimator7, f12, f11, f3, f4, new nv1(this, (byte) 4));
                ValueAnimator k3 = k3(this.Q7, this.L7, f11, 0.46f, 0.2f, new nv1(this, (byte) 5));
                this.Q7 = k3;
                if (!z) {
                    k3.addListener(new pw1(this, (byte) 13));
                }
            }
        }
    }

    public final void W() {
        pm.x1(this.I0);
    }

    public final boolean W0() {
        if (this.I3 > 0 && oc.c(this.U).f(this.I3)) {
            return true;
        }
        return false;
    }

    public final void W1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.I0.requestFocus();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void W2() {
        boolean z;
        boolean z2;
        cn0 cn0Var;
        ma2 I0 = I0();
        if (pm.B(M0(ave.X5)) < 0.5f) {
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
            cn0Var = I0.r;
        } else {
            cn0Var = null;
        }
        cn0[] cn0VarArr = {cn0Var, this.V7, null};
        for (int i = 0; i < 3; i++) {
            cn0 cn0Var2 = cn0VarArr[i];
            if (cn0Var2 != null) {
                um0 um0Var = cn0Var2.w;
                if (z2 && um0Var != null && !(um0Var instanceof fz1)) {
                    cn0Var2.q(new fz1(um0Var, z));
                } else if (!z2 && (um0Var instanceof fz1)) {
                    cn0Var2.q(((fz1) um0Var).a);
                }
                cn0Var2.updateColors();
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

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        vw1 vw1Var = new vw1(this, getContext(), (byte) 2);
        this.p2 = vw1Var;
        mf9 mf9Var = new mf9(getContext());
        this.M2 = mf9Var;
        vw1Var.setImageDrawable(mf9Var);
        vw1 vw1Var2 = this.p2;
        int i = ave.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wue wueVar = this.N4;
        bwe.s(vw1Var2, i, wueVar, mode);
        this.M2.a(2131231506, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        vw1 vw1Var3 = this.p2;
        int i2 = ave.c6;
        bwe.R(vw1Var3, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
        this.p2.setVisibility(8);
        pm.Y3(this.p2, false, 0.1f, true, false);
        if (this.J8 && ave.h1(wueVar)) {
            a2(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, g2i.o(44, 44));
        this.p2.setOnClickListener(new rv1(this, (byte) 18));
    }

    public final boolean X0() {
        wc wcVar = this.j7;
        if (wcVar != null && wcVar.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void X1(CharSequence charSequence, boolean z) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            this.J3 = true;
            ux1Var.setText(charSequence);
            this.I0.g(true);
            ux1 ux1Var2 = this.I0;
            ux1Var2.setSelection(ux1Var2.getText().length());
            this.J3 = false;
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                vy1Var.w0(this.I0.getText(), true, z);
            }
        }
    }

    public final boolean X2() {
        if (this.J7 >= 0.999f && this.K7 >= 0.999f) {
            return true;
        }
        return false;
    }

    public final void Y() {
        if (this.p0 == null) {
            sq0 sq0Var = new sq0(getContext());
            this.p0 = sq0Var;
            sq0Var.setOnClickListener(new rv1(this, (byte) 9));
            this.q2.addView(this.p0, g2i.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            pm.Y3(this.p0, false, 1.0f, true, false);
            sq0 sq0Var2 = this.p0;
            if (!sq0Var2.f) {
                sq0Var2.f = true;
                sq0Var2.h = 1.0f;
                sq0Var2.requestLayout();
                sq0Var2.invalidate();
            }
        }
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Y0():boolean");
    }

    public final void Y1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final float Y2() {
        if (this.v8) {
            return t43.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f));
        }
        return Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(ave.s6));
        this.f0.setTypeface(pm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), g2i.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        if (this.R2 != null) {
            return true;
        }
        return false;
    }

    public void Z1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        ux1 ux1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        F2();
        float f8 = -f6;
        this.U0.setTranslationX(f8);
        if (this.I0 == null) {
            i2 = 0;
        } else {
            int M = pm.M(40.0f);
            sba sbaVar = this.t0;
            if (sbaVar != null && sbaVar.getVisibility() == 0) {
                i = pm.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.L = f8 - (i2 * f5);
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.setTranslationX(f8);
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
        rw1 rw1Var = this.s2;
        rw1Var.setTranslationX(f7);
        this.C1 = f3;
        rw1Var.setAlpha((1.0f - this.B1) * f3);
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
        A2();
        J2();
        float f9 = f6 * f5;
        if (this.M != f9) {
            this.M = f9;
            ma9 ma9Var = this.l1;
            if (ma9Var != null) {
                ma9Var.setTranslationX(f9);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = pm.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(ux1Var.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(pm.Y1(f3, pm.M(60.0f), 0));
        }
    }

    public final void Z2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(ave.Je);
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

    @Override
    public final boolean a() {
        xo3 xo3Var = this.m1;
        if (xo3Var != null && xo3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        cx1 cx1Var = new cx1(this, getContext(), this.N4);
        this.x2 = cx1Var;
        cx1Var.setContentDescription(rf6.M0(2131751197, null));
        if (z) {
            u8i.a(this.x2);
        }
        this.r2.addView(this.x2, g2i.e(44, 44, 85));
    }

    public final boolean a1() {
        if (!this.a1 && !this.b1) {
            return false;
        }
        return true;
    }

    public final void a3(Canvas canvas, float f, float f2) {
        float f3;
        float min;
        if (this.t8 == null) {
            a79 a79Var = new a79(2131623977, pm.M(28.0f), pm.M(28.0f), false, null);
            this.t8 = a79Var;
            a79Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(ave.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            if (uptimeMillis < 130) {
                min = t43.g.getInterpolation(((float) uptimeMillis) / 130.0f) * 8.0f;
            } else if (uptimeMillis < 1000) {
                min = zo6.e((float) (uptimeMillis - 130), 22.0f, 870.0f, 8.0f);
            } else {
                min = Math.min(52.0f, ((((float) (uptimeMillis - 1000)) * 22.0f) / 250.0f) + 30.0f);
            }
            f3 = min / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = pm.M(28.0f) * f2;
        a79 a79Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        a79Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 > 0.0f && f3 < 1.0f) {
            invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.Pf));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Nf));
        hashSet.add(Integer.valueOf(ave.Mf));
        hashSet.add(Integer.valueOf(ave.Je));
    }

    @Override
    public final boolean b() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.T4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        boolean z;
        ny1 ny1Var = this.Y0;
        if (ny1Var != null && ny1Var.g1 != zhf.w0) {
            this.f2.removeView(ny1Var);
            ny1Var = null;
            this.Y0 = null;
        }
        if (ny1Var != null) {
            return;
        }
        boolean z2 = this.A3;
        Context context = getContext();
        lqb lqbVar = this.V2;
        boolean z3 = this.l6;
        boolean z4 = this.X0;
        if (this.d9 != null) {
            z = true;
        } else {
            z = false;
        }
        ny1 ny1Var2 = new ny1(this, this.H3, z2, context, lqbVar, this.e2, z3, this.N4, z4, z);
        this.Y0 = ny1Var2;
        ny1Var2.z0 = true;
        if (!this.l6) {
            ny1Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            ny1 ny1Var3 = this.Y0;
            ny1Var3.A0 = false;
            ny1Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new ry1(this));
        this.Y0.setDragListener(new lkf(this));
        ny1 ny1Var4 = this.Y0;
        if (ny1Var4 != null) {
            ny1Var4.I(-this.I3, !this.D0, !this.b);
        }
        y();
        K();
    }

    public final boolean b1(View view) {
        if (view != this.z2 && view != this.Y0) {
            return false;
        }
        return true;
    }

    public final void b2(boolean z) {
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
            pm.F2(this.A2);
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
            G1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        H2(this.t7);
        R(false);
    }

    public final void b3(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new nv1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(t43.h);
        this.i8.start();
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.addTextChangedListener(textWatcher);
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
        vw1 vw1Var = new vw1(this, getContext(), (byte) 3);
        this.W0 = vw1Var;
        vw1Var.setScaleType(ImageView.ScaleType.CENTER);
        vw1 vw1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(ave.Fl), false);
        this.x4 = animatedArrowDrawable;
        vw1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        vw1 vw1Var3 = this.W0;
        int i = ave.c6;
        bwe.R(vw1Var3, ave.d0(M0(i), 1, -1), null, bwe.M(i), this.N4);
        this.s2.addView(this.W0, g2i.e(44, 44, 85));
        this.W0.setOnClickListener(new rv1(this, (byte) 7));
        this.W0.setContentDescription(rf6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean c1() {
        if (this.x3 && ChatActivityEnterView.this.m5) {
            return true;
        }
        return false;
    }

    public final void c2(boolean z) {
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
                ofFloat.addUpdateListener(new nv1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(t43.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        ma2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        rw1 rw1Var = this.i1;
        if (rw1Var != null) {
            rw1Var.invalidate();
        }
    }

    public final void c3() {
        tw1 tw1Var = this.U0;
        if (tw1Var != null && tw1Var.getAlpha() != 1.0f) {
            tw1Var.setAlpha(1.0f);
        }
        o3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            W2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        h3();
        this.v8 = false;
        d79 d79Var = this.k1;
        if (d79Var != null) {
            d79Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        ma2 I0 = I0();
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
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.invalidate();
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
        post(new jv1(this, (byte) 9));
    }

    @Override
    public final void d(TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        nu1 nu1Var = this.N3;
        wu1 wu1Var = this.H3;
        if (nu1Var != null && wu1Var != null && nu1Var.f) {
            wu1Var.Lc();
        } else if (e() && i == 0) {
            sk.I(this.G3, wu1Var.a(), new kv1(this, document, str, obj, v77Var, z), this.N4);
        } else {
            sk.X(this.U, this.I3, 1, new lv1(this, document, str, v77Var, z2, i, i2, obj, z));
        }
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
        wue wueVar = this.N4;
        ux1 ux1Var = new ux1(this, context, wueVar);
        this.I0 = ux1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            ux1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new gw1(this));
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.getParentLayout() != null && ((ActionBarLayout) wu1Var.getParentLayout()).b) {
            this.I0.setWindowView(wu1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        }
        if (wu1Var != null) {
            encryptedChat = wu1Var.h;
        } else {
            encryptedChat = null;
        }
        this.I0.setAllowTextEntitiesIntersection(v2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i);
        ux1 ux1Var2 = this.I0;
        int inputType = ux1Var2.getInputType() | 147456;
        this.a = inputType;
        ux1Var2.setInputType(inputType);
        G2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        boolean z = true;
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, pm.M(9.0f), 0, pm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        bwe.X(this.I0, ave.Fe, wueVar);
        bwe.G(this.I0, ave.Sc, wueVar);
        bwe.C(this.I0, ave.fg, wueVar);
        ux1 ux1Var3 = this.I0;
        int i4 = ave.Ge;
        bwe.A(ux1Var3, i4, wueVar);
        bwe.D(this.I0, i4, wueVar);
        bwe.v(this.I0, ave.He, wueVar);
        bwe.y(this.I0, ave.gg, wueVar);
        ux1 ux1Var4 = this.I0;
        boolean z2 = this.O4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        rw1 rw1Var = this.q2;
        rw1Var.addView(ux1Var4, 1, d);
        xn9 xn9Var = new xn9(this.U, wueVar, getContext());
        this.u2 = xn9Var;
        xn9Var.setAllowActions(false);
        this.u2.setMaxHeight(pm.M(150.0f));
        this.u2.setMinHeight(pm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(pm.M(8.0f), pm.M(9.0f), pm.M(8.0f), pm.M(10.0f));
        this.u2.setOnClickListener(new rv1(this, (byte) 11));
        xn9 xn9Var2 = this.u2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        rw1Var.addView(xn9Var2, 2, g2i.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        x2();
        this.I0.setOnKeyListener(new vx1(this));
        this.I0.setOnEditorActionListener(new wx1(this, (byte) 0));
        this.I0.addTextChangedListener(new xx1(this));
        this.I0.addTextChangedListener(new yx1(this));
        this.I0.addTextChangedListener(new tj());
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
        G2(false);
        if (wu1Var == null || !wu1Var.getFragmentBeginToShow()) {
            z = false;
        }
        Q2(z);
        if (wu1Var != null) {
            wu1Var.N4(false, false);
        }
        H2(this.t7);
    }

    public final boolean d1() {
        if (!this.x3) {
            AnimatorSet animatorSet = this.l3;
            if (animatorSet == null || !animatorSet.isRunning() || this.c3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void d2(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        G2(z);
    }

    public final void d3() {
        if (q3() && this.G2 != null) {
            ValueAnimator valueAnimator = this.f8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            l lVar = this.G2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
            this.f8 = ofFloat;
            ofFloat.addUpdateListener(new wl(lVar, (byte) 1));
            this.f8.setDuration(120L);
            this.f8.setInterpolator(t43.h);
            this.f8.start();
        }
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
        rw1 rw1Var = this.r2;
        if (view == rw1Var && this.v8 && this.G7) {
            float max = Math.max(Y2(), p3());
            tw1 tw1Var = this.U0;
            if (tw1Var != null) {
                tw1Var.setAlpha(Y2());
            }
            if (max < 1.0f) {
                invalidate();
            }
            if (max <= 0.001f) {
                return false;
            }
            int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
            canvas.translate(0.0f, (1.0f - max) * pm.M(6.0f));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(saveLayerAlpha);
            return drawChild;
        }
        z = (view == this.y2 || view == rw1Var) ? true : true;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.f9.f;
            canvas.save();
            if (view == rw1Var) {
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
    public final boolean e() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.f8()) {
            return true;
        }
        return false;
    }

    public final void e0() {
        int i;
        if (this.i1 != null) {
            return;
        }
        rw1 rw1Var = new rw1(this, getContext(), (byte) 3);
        this.i1 = rw1Var;
        if (this.T3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        rw1Var.setVisibility(i);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, g2i.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.k1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(2131623975, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        M2();
        this.k1.setContentDescription(rf6.M0(2131751521, "Delete"));
        d79 d79Var = this.k1;
        int i2 = ave.c6;
        rq9 d0 = ave.d0(M0(i2), 1, -1);
        xve M = bwe.M(i2);
        wue wueVar = this.N4;
        bwe.R(d79Var, d0, null, M, wueVar);
        this.i1.addView(this.k1, g2i.c(44.0f, 44));
        this.k1.setOnClickListener(new rv1(this, (byte) 17));
        fx1 fx1Var = new fx1(this, getContext());
        this.j1 = fx1Var;
        fx1Var.setVisibility(4);
        fx1 fx1Var2 = this.j1;
        fx1Var2.W = !this.l6;
        fx1Var2.setRoundFrames(true);
        this.j1.setDelegate(new gx1(this, (byte) 0));
        this.i1.addView(this.j1, g2i.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(pm.M(14.0f));
        view.b = context.getDrawable(2131232823);
        view.a = ave.Z(pm.M(5.0f), ave.v0(null, ave.bg, false));
        view.b();
        view.setTime(0);
        this.j1.setTimeHintView(view);
        this.e2.addView((View) view, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        ma9 ma9Var = new ma9(getContext(), wueVar);
        this.l1 = ma9Var;
        this.i1.addView(ma9Var, g2i.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        H2(this.t7);
    }

    public final void e2(boolean z, boolean z2) {
        hz1 hz1Var;
        int i;
        String M0;
        String str;
        ax1 ax1Var = this.f1;
        if (ax1Var == null) {
            return;
        }
        boolean z3 = false;
        if (W0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = gg7.g1();
            if (nth.y(this.I3)) {
                iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (gd2.T(O0) && !O0.megagroup) {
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
            hz1Var = hz1.b;
        } else {
            hz1Var = hz1.a;
        }
        ax1Var.j(hz1Var, z2);
        int i2 = 2131754729;
        if (this.g1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        ax1Var.setContentDescription(rf6.M0(i, null));
        if (l0()) {
            M0 = rf6.M0(2131754870, null);
        } else {
            if (this.g1) {
                i2 = 2131754731;
            }
            M0 = rf6.M0(i2, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.e(l0());
        }
        ax1Var.sendAccessibilityEvent(8);
    }

    public final boolean e3(boolean z) {
        a aVar;
        ma2 I0 = I0();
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
        float M = rectF.left + pm.M(24.0f);
        d79 d79Var = this.k1;
        if (d79Var != null && d79Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = pm.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, pm.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - pm.M(19.0f), centerY - pm.M(19.0f), width + pm.M(19.0f), centerY + pm.M(19.0f));
        return true;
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
        float x3;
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
        if (this.d2 != null && this.F2 != null && !this.G1 && a3i.e(360928) && this.F2.isShown()) {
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
                float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - pm.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.F2;
                float f19 = recordCircle2.N;
                float f20 = recordCircle2.O;
                float max = (Math.max(recordCircle2.P, pm.M(10.0f)) * 1.5f) + pm.M(6.0f);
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
                    int max2 = Math.max(1, Math.round(pm.p * 0.75f));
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
                    int M0 = M0(ave.Of) | (-16777216);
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
                        iArr4[i12] = en2.f(f23, M0, i7);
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
                                iArr6[i15] = y3(i17);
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
                    oya oyaVar = this.O5;
                    if (oyaVar == null) {
                        oyaVar = new oya(2400);
                        this.O5 = oyaVar;
                    }
                    oyaVar.a();
                    this.O5.e(false);
                    oya oyaVar2 = this.O5;
                    oyaVar2.u = iArr4;
                    oyaVar2.t = true;
                    if (ave.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    oyaVar2.v = f;
                    this.O5.U = 0L;
                    float f24 = -pm.M(2400.0f);
                    int i22 = i9;
                    if (SystemClock.uptimeMillis() - this.L5 < 80) {
                        f2 = this.N5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-pm.M(150.0f))) {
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
                    oya oyaVar3 = this.O5;
                    oyaVar3.T = 0.0f;
                    oyaVar3.S = 0.0f;
                    float f25 = i22;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = pm.p;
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
                                if (x3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f28) * min) {
                                    i6 = i23;
                                    f17 = f22;
                                    i25 = i31;
                                } else {
                                    float x32 = x3(i32 + 11);
                                    float x33 = x3(i32 + 12);
                                    float x34 = x3(i32 + 14);
                                    float f30 = i27 + f21;
                                    float f31 = x32 - 0.5f;
                                    i5 = i27;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i6 = i23;
                                    float f34 = x33 - 0.5f;
                                    float f35 = (f34 * f32) + i23 + f22;
                                    float f36 = this.U5;
                                    f14 = f5;
                                    f15 = min;
                                    float i33 = Utilities.i((f33 - f36) / (this.V5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * x34) + (i33 * f14) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.P5) + f33;
                                    f16 = f27;
                                    float y = c50.y(f34, 3.0f, f26, f16);
                                    float y2 = c50.y(f31, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        A = B3(min2, f35, y, y2, max3, x3(i32 + 15));
                                        f17 = f22;
                                        f18 = f21;
                                        this.O5.k(min2, f35, vp1.g(x32, 0.2f, 0.38f, min2 - y, y), Math.min(f35, measuredHeight) - (((x34 * 10.0f) + 6.0f) * f26), y, y2, A, f37, w3(iArr8, y3(i28)));
                                        oya oyaVar4 = this.O5;
                                        float abs = (Math.abs(y - min2) * 1.35f) / A;
                                        oyaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f17 = f22;
                                        f18 = f21;
                                        A = loa.A(i33, 0.16f, 0.92f, (x3(i32 + 15) * 0.16f) + 0.5f);
                                        this.O5.k(min2, f35, vp1.g(x32, 0.25f, f28, f16 - min2, min2), Math.min(f35, measuredHeight) - (((x34 * 22.0f) + 8.0f) * f26), y, y2, A, f37, w3(iArr8, y3(i28)));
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
                                if (x3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f42) {
                                    float x35 = x3(i40 + 6);
                                    float x36 = x3(i40 + 7);
                                    float x37 = x3(i40 + 8);
                                    i = i8;
                                    float f43 = x35 - 0.5f;
                                    int i41 = i24;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f40 + i36;
                                    i3 = max2;
                                    i2 = i34;
                                    float f46 = x36 - 0.5f;
                                    float f47 = (f44 * f46) + f38 + i34;
                                    float f48 = f45 - f6;
                                    float f49 = f47 - f39;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < pm.M(1.0f)) {
                                        double d = x37 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f9 = (float) Math.sin(d);
                                        f10 = cos;
                                    } else {
                                        f9 = f49 / sqrt;
                                        f10 = f48 / sqrt;
                                    }
                                    float x38 = ((x3(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z2) {
                                        f11 = 0.6f;
                                    } else {
                                        f11 = 1.0f;
                                    }
                                    float f50 = x38 * f11;
                                    float f51 = x37 * 0.05f;
                                    float f52 = f10;
                                    float min4 = (Math.min(f51, 0.09f) * this.P5) + f45;
                                    float y3 = c50.y(f46, 3.0f, f26, f41);
                                    float y4 = c50.y(f43, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        f12 = f51;
                                        f8 = max3;
                                        x3 = B3(min4, f47, y3, y4, max3, x3(i40 + 10)) * 1.08f;
                                        f7 = f26;
                                        f13 = f9;
                                        this.O5.k(min4, f47, vp1.g(x35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f47, measuredHeight) - (((x36 * 10.0f) + 6.0f) * f7), y3, y4, x3, f12, w3(iArr8, y3(i38)));
                                        oya oyaVar5 = this.O5;
                                        float abs2 = (Math.abs(y3 - min4) * 1.35f) / x3;
                                        oyaVar5.f(Math.max(-abs2, Math.min(abs2, f8)));
                                    } else {
                                        f12 = f51;
                                        f7 = f26;
                                        f13 = f9;
                                        f8 = max3;
                                        x3 = (x3(i40 + 10) * 0.2f) + 0.56f;
                                        this.O5.k(min4, f47, vp1.g(x35, 0.25f, 0.3f, f41 - min4, min4), Math.min(f47, measuredHeight) - (((x36 * 22.0f) + 8.0f) * f7), y3, y4, x3, f12, w3(iArr8, y3(i38)));
                                    }
                                    oya oyaVar6 = this.O5;
                                    int i42 = oyaVar6.D;
                                    int i43 = ((i42 + s) - 1) % oyaVar6.c;
                                    oyaVar6.x[i43] = f52 * f50;
                                    oyaVar6.y[i43] = f13 * f50;
                                    i4 = i41 + 1;
                                    fArr2[i41] = (x3 * 0.95f) + f12;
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
                    F2();
                    float f56 = this.Y5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new sv1(this, this.d2, pm.M(3.0f) + pm.M(12.0f), this.F2));
                    ofFloat.addListener(new ow1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean f1(View view) {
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

    public final void f2(z77 z77Var, nu1 nu1Var, z77 z77Var2) {
        boolean z;
        z77 z77Var3;
        wu1 wu1Var = this.H3;
        if (wu1Var != null && wu1Var.d8() && this.M3 != z77Var2) {
            z = true;
        } else {
            z = false;
        }
        e0d e0dVar = null;
        if (z77Var != null) {
            if (this.O3 == null && (z77Var3 = this.e3) != this.L3) {
                this.O3 = z77Var3;
            }
            this.L3 = z77Var;
            this.N3 = nu1Var;
            this.M3 = z77Var2;
            if (wu1Var == null || !wu1Var.B4 || wu1Var.q4 != z77Var) {
                R1(z77Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            R1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        M(true);
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            e0dVar = vy1Var.r0();
        }
        MediaController x = MediaController.x();
        z77 threadMessage = getThreadMessage();
        x.q1 = z77Var;
        x.r1 = threadMessage;
        x.s1 = e0dVar;
        G2(z);
    }

    public final boolean f3() {
        vy1 vy1Var;
        if (q3() && (vy1Var = this.R3) != null && !vy1Var.y0() && this.I3 == zhf.h(this.U).e()) {
            return true;
        }
        return false;
    }

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        cqa cqaVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            cqaVar.addView(this.G2, g2i.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        cqaVar.addView(this.F2, g2i.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        cqaVar.addView(nVar, cqaVar.indexOfChild(this.F2), g2i.e(186, 186, 51));
    }

    public final boolean g1() {
        if (!e() && !this.i9.f) {
            return false;
        }
        return true;
    }

    public final void g2(int i, boolean z) {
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
                ny1 ny1Var = this.Y0;
                if (ny1Var != null) {
                    ny1Var.Y();
                }
            } else {
                float f2 = this.A0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.z0 = ofFloat;
                ofFloat.addUpdateListener(new nv1(this, (byte) 11));
                this.z0.addListener(new ow1(this, z2, (byte) 0));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(t43.f);
                this.z0.start();
            }
        }
        this.J2 = i;
    }

    public final boolean g3() {
        if (f3()) {
            return this.w7;
        }
        return this.S;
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

    public bv1 getBotWebViewButton() {
        if (this.o0 == null) {
            bv1 bv1Var = new bv1(getContext());
            this.o0 = bv1Var;
            bv1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, g2i.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return 0;
        }
        return ux1Var.getSelectionStart();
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
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) ux1Var.getLayoutParams()).bottomMargin - pm.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return null;
        }
        return ux1Var.getText();
    }

    public z77 getEditingMessageObject() {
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

    public w34 getEmojiView() {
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
        ez1 ez1Var = this.c1;
        if (ez1Var != null && ez1Var.a) {
            return ez1Var.d;
        }
        return 0L;
    }

    public z77 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return pm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ux1Var.getLayoutParams();
        int paddingTop = this.I0.getPaddingTop();
        return Math.max(pm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return 0;
        }
        try {
            return ux1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            qe4.g(e, true);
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

    public ha7 getSendMessageSuggestionParams() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.D5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.t7();
        }
        return 0L;
    }

    public sba getSenderSelectView() {
        return this.t0;
    }

    public cqa getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((kpa) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.getMessagesController().Q1(wu1Var.a());
        }
        return gg7.w1(this.U).Q1(this.I3);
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
        tL_textWithEntities.entities = cw6.e0(zhf.w0).Z(charSequenceArr, true, true);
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

    public vcf getTrendingStickersAlert() {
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
            c6 c6Var = new c6(getContext(), (byte) 6);
            this.h1 = c6Var;
            c6Var.setClipChildren(false);
            this.h1.setVisibility(8);
            this.q2.addView(this.h1, g2i.c(44.0f, -1));
            this.h1.setOnTouchListener(new s8((byte) 26));
            c6 c6Var2 = this.h1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.c2 = slideTextView;
            c6Var2.addView(slideTextView, g2i.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(pm.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            az1 az1Var = new az1(this, getContext());
            this.d2 = az1Var;
            linearLayout2.addView(az1Var, g2i.t(28, 28, 16, 0, 0, 0, 0));
            this.d2.e(l0());
            this.d2.setOnClickListener(new rv1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            ez1 ez1Var = new ez1(this, getContext());
            this.c1 = ez1Var;
            linearLayout3.addView(ez1Var, g2i.t(-1, -1, 16, 6, 0, 0, 0));
            this.h1.addView(this.d, g2i.e(-1, -1, 16));
        }
    }

    public final boolean h1() {
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void h2(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        kb kbVar = this.b0;
        if ((kbVar == null || !kbVar.f) && !this.d4 && this.Y0 != null) {
            if (z3 || this.r4 != z) {
                this.r4 = z;
                vy1 vy1Var = this.R3;
                if (vy1Var != null) {
                    vy1Var.E0();
                }
                Point point = pm.q;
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
                ep epVar = this.C4;
                qx1 qx1Var = this.l4;
                cqa cqaVar = this.e2;
                if (z5) {
                    if (z4) {
                        ws7.e().k(ws7.l1, 1);
                    }
                    int height = cqaVar.getHeight();
                    this.g2 = height;
                    int M = ((((height - pm.m) - pm.n) - pm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.v4 = M;
                    if (this.J2 == 2) {
                        this.v4 = Math.min(M, pm.M(175.0f) + i);
                    }
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    cqaVar.requestLayout();
                    if (this.l6) {
                        cqaVar.setForeground(new ac1(this));
                    }
                    ux1 ux1Var = this.I0;
                    if (ux1Var != null) {
                        int selectionStart = ux1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        ux1 ux1Var2 = this.I0;
                        ux1Var2.setText(ux1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        vbg vbgVar = this.d9;
                        int i2 = this.v4 - i;
                        if (vbgVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qx1Var, -i2), ObjectAnimator.ofInt(this.Y0, qx1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(t43.f);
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
                        animatorSet2.addListener(new pw1(this, (byte) 2));
                        this.t4 = animatorSet2;
                        this.Y0.setLayerType(2, null);
                        epVar.d();
                        this.u4 = 0.0f;
                        cqaVar.invalidate();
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
                    vbg vbgVar2 = this.d9;
                    if (vbgVar2 != null) {
                        ((ybg) vbgVar2).h(this.v4);
                    }
                } else {
                    if (z4) {
                        ws7.e().k(ws7.m1, 1);
                    }
                    if (z2) {
                        this.s4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.d9 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, qx1Var, 0), ObjectAnimator.ofInt(this.Y0, qx1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(t43.f);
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
                        animatorSet3.addListener(new so(this, i, (byte) 3));
                        this.u4 = 1.0f;
                        cqaVar.invalidate();
                        this.t4 = animatorSet3;
                        this.Y0.setLayerType(2, null);
                        epVar.d();
                        animatorSet3.start();
                    } else {
                        this.u4 = 0.0f;
                        if (this.d9 == null) {
                            setTranslationY(0.0f);
                            this.Y0.setTranslationY(0.0f);
                            this.Y0.getLayoutParams().height = i;
                        }
                        cqaVar.requestLayout();
                        cqaVar.setForeground(null);
                        cqaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    vbg vbgVar3 = this.d9;
                    if (vbgVar3 != null) {
                        ((ybg) vbgVar3).h(i);
                    }
                }
                vw1 vw1Var = this.W0;
                if (vw1Var != null) {
                    if (this.r4) {
                        vw1Var.setContentDescription(rf6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        vw1Var.setContentDescription(rf6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    public final void h3() {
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

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.B2 == null && this.H3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231507).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231508).mutate();
            int i = ave.Fl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            wue wueVar = this.N4;
            bwe.x(this, mutate, i, wueVar, mode);
            bwe.x(this, mutate2, ave.Uf, wueVar, mode);
            in2 in2Var = new in2(mutate, mutate2);
            dx1 dx1Var = new dx1(this, getContext());
            this.B2 = dx1Var;
            dx1Var.setImageDrawable(in2Var);
            this.B2.setVisibility(8);
            this.B2.setContentDescription(rf6.M0(2131745377, null));
            this.B2.setScaleType(ImageView.ScaleType.CENTER);
            dx1 dx1Var2 = this.B2;
            int i2 = ave.c6;
            bwe.R(dx1Var2, ave.d0(M0(i2), 1, -1), null, bwe.M(i2), wueVar);
            this.q2.addView(this.B2, 2, g2i.e(44, 44, 85));
            this.B2.setOnClickListener(new rv1(this, (byte) 5));
            this.B2.setTranslationX(0.0f);
        }
    }

    public final void i1(TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        e0d e0dVar;
        if (this.K0 > 0 && !e()) {
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                cz1 cz1Var = this.J0;
                vy1Var.H0(cz1Var, ((kpa) cz1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            g2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        h2(false, true, false, true);
        vy1 vy1Var2 = this.R3;
        v8a v8aVar = null;
        if (vy1Var2 != null) {
            e0dVar = vy1Var2.r0();
        } else {
            e0dVar = null;
        }
        hba B = hba.B(this.U);
        long j = this.I3;
        z77 z77Var = this.L3;
        z77 threadMessage = getThreadMessage();
        nu1 nu1Var = this.N3;
        boolean z3 = obj instanceof dpd;
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            v8aVar = wu1Var.h7();
        }
        B.t0(document, str, j, z77Var, threadMessage, e0dVar, nu1Var, v77Var, z, i, i2, z3, obj, v8aVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        vy1 vy1Var3 = this.R3;
        if (vy1Var3 != null) {
            vy1Var3.K(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        cw6.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void i2(boolean z, boolean z2) {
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
                        int i2 = ave.Fl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        wue wueVar = this.N4;
                        bwe.s(imageView3, i2, wueVar, mode);
                        this.o2.setImageResource(2131231523);
                        ImageView imageView4 = this.o2;
                        int i3 = ave.c6;
                        bwe.R(imageView4, ave.d0(M0(i3), 1, -1), null, bwe.M(i3), wueVar);
                        if (this.o9) {
                            this.o2.setTranslationX(pm.M(42.0f));
                            this.r2.addView(this.o2, g2i.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.h2.addView(this.o2, 0, g2i.o(44, 44));
                        }
                        this.o2.setOnClickListener(new rv1(this, (byte) 1));
                        this.o2.setContentDescription(rf6.M0(2131754917, null));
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
                ofFloat.addUpdateListener(new nv1(this, (byte) 16));
                this.q5.addListener(new ow1(this, z, (byte) 1));
                this.q5.setDuration(220L);
                this.q5.setInterpolator(t43.h);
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
            H2(this.t7);
            if (z3) {
                R(true);
            }
        }
    }

    public final void i3(boolean z) {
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
            c3();
            return;
        }
        ma2 I0 = I0();
        if (I0 != null && !this.v8) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        long j = 0;
        if (this.v8) {
            j = Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8));
        }
        n3(j);
    }

    public final void j(TLRPC.Document document) {
        cw6.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        ny1 ny1Var = this.Y0;
        if (ny1Var != null && document != null) {
            boolean isEmpty = ny1Var.m1.isEmpty();
            ny1Var.W();
            if (isEmpty) {
                ny1Var.X(false);
            }
        }
    }

    public final void j0() {
        if (this.t0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new nd0((wue) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.o0(pm.M(28.0f));
            paint.setStrokeWidth(pm.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(rf6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.t0 = view;
            view.setOnClickListener(new rv1(this, (byte) 2));
            this.t0.setVisibility(8);
            this.q2.addView(this.t0, g2i.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void j1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        z77 z77Var;
        wu1 wu1Var;
        if (this.L3 != null && (wu1Var = this.H3) != null && wu1Var.B4 && wu1Var.b() == this.L3.j1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.L3 != null && !z) || kr0.d(this.U, this.I3)) {
            z77Var = this.L3;
        } else if (nth.y(this.I3)) {
            z77Var = this.e3;
        } else {
            z77Var = null;
        }
        z77 z77Var2 = this.L3;
        if (z77Var2 == null || z) {
            z77Var2 = this.e3;
        }
        boolean v0 = v0(keyboardButton, z77Var, z77Var2, null);
        if (this.L3 != null && !z) {
            w1();
            R1(this.O3, true, false);
        } else {
            z77 z77Var3 = this.e3;
            if (z77Var3 != null && z77Var3.k.reply_markup.single_use) {
                if (v0) {
                    w1();
                } else {
                    p2(0, 0, true, true);
                }
                gg7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.j1()).commit();
            }
        }
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, 0, 0, 0L);
        }
    }

    public final void j2(boolean z, boolean z2) {
        exf exfVar;
        if (this.M1 && (exfVar = this.V1) != null) {
            if (this.W1 != z || !z2) {
                this.W1 = z;
                ma9 ma9Var = this.l1;
                float f = 1.0f;
                if (ma9Var != null) {
                    exfVar.c(Math.round(Math.max(1.0f, (ma9Var.w - ma9Var.s) * ma9Var.r)));
                }
                if (z) {
                    pm.r(this.Z1);
                } else if (this.V1.c.hasFocus()) {
                    pm.x1(this.V1.c);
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
                    w(f);
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, f);
                    this.Y1 = ofFloat;
                    ofFloat.addUpdateListener(new nv1(this, (byte) 17));
                    this.Y1.setDuration(360L);
                    this.Y1.setInterpolator(t43.h);
                    this.Y1.start();
                }
                U2();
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

    public final void j3() {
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

    public final void k(TLRPC.Document document) {
        b0();
        ny1 ny1Var = this.Y0;
        int i = ny1Var.g1;
        cw6.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = ny1Var.n1.isEmpty();
        ny1Var.n1 = cw6.e0(i).k0(0, true);
        p34 p34Var = ny1Var.C0;
        if (p34Var != null) {
            p34Var.f();
        }
        if (isEmpty) {
            ny1Var.X(false);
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

    public final sd k1() {
        sd sdVar = new sd(getContext());
        Drawable drawable = (Drawable) sdVar.b;
        sdVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pm.i3(new rd(sdVar, (byte) 2), 160L);
        return sdVar;
    }

    public final void k2(boolean z) {
        wu1 wu1Var;
        xo3 xo3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.v2) && (wu1Var = this.H3) != null && !wu1Var.B() && (((xo3Var = this.m1) == null || !xo3Var.q()) && !X0())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.w6 != z2) {
            if (z2) {
                gg7.w1(this.U).U1().b();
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
            scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(420L).withEndAction(new tv1(this, z2, (byte) 1)).start();
            if (z2) {
                sd sdVar = this.k2;
                Objects.requireNonNull(sdVar);
                imageView.postDelayed(new rd(sdVar, (byte) 1), 220L);
                wj5 wj5Var = this.Q;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    this.Q = null;
                }
                if (gg7.g1().getInt("aihintshown", 0) < 3) {
                    wj5 wj5Var2 = new wj5(getContext(), 3);
                    this.Q = wj5Var2;
                    wj5Var2.r(true);
                    this.Q.v(rf6.M0(2131754989, null));
                    setHintGlass(this.Q);
                    this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + pm.M(4.0f));
                    addView(this.Q, g2i.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    wj5 wj5Var3 = this.Q;
                    wj5Var3.u0 = new zv1(this, wj5Var2, (byte) 1);
                    wj5Var3.d = 4000L;
                    wj5Var3.y();
                    gg7.g1().edit().putInt("aihintshown", gg7.g1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            wj5 wj5Var4 = this.Q;
            if (wj5Var4 != null) {
                wj5Var4.f(true);
                this.Q = null;
            }
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (!arrayList.contains(imageView)) {
                arrayList.add(imageView);
                if (this.J8 && ave.h1(this.N4)) {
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

    public final float l1(FrameLayout frameLayout) {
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
        return frameLayout.getHeight() - pm.M(44.0f);
    }

    public final void l2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.Q2 && this.N0 != null && getWidth() != 0) {
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                editable = ux1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.T3 == null && !d1()) {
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
                SharedPreferences g1 = gg7.g1();
                if (g1.getInt(sb2, 0) < 2) {
                    wj5 wj5Var = this.I6;
                    if (wj5Var == null || !wj5Var.c0 || this.J6 != z) {
                        g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
                        this.J6 = z;
                        wj5 wj5Var2 = this.I6;
                        if (wj5Var2 != null) {
                            wj5Var2.f(true);
                            this.I6 = null;
                        }
                        wj5 wj5Var3 = new wj5(getContext(), 3);
                        this.I6 = wj5Var3;
                        wj5Var3.s(13.0f);
                        setHintGlass(wj5Var3);
                        wj5Var3.r(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        wj5Var3.v(pm.X2(rf6.M0(i, null)));
                        addView(wj5Var3, g2i.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        D1(wj5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.y(this, wj5Var3, (byte) 1));
                        wj5Var3.u0 = new zv1(this, wj5Var3, (byte) 0);
                        wj5Var3.d = 3500L;
                        wj5Var3.y();
                    }
                }
            }
        }
    }

    public final void m(boolean z) {
        wu1 wu1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        ex1 ex1Var = this.F6;
        if (ex1Var != null) {
            pm.r(ex1Var);
            this.F6 = null;
        }
        this.D6 = false;
        od odVar = this.A6;
        if (odVar != null) {
            odVar.e(false);
        }
        o();
        if (z && (wu1Var = this.H3) != null) {
            j41.b0(wu1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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

    public final void m2() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null && gd2.V(wu1Var.e)) {
            j41.b0(wu1Var).f(gg7.w1(this.U).r4.z1.f(), new jv1(this, (byte) 13)).j();
        }
    }

    public final void m3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        fx1 fx1Var = this.j1;
        if (fx1Var != null && fx1Var.getWidth() > 0 && fx1Var.getHeight() > 0 && fx1Var.isShown()) {
            try {
                this.w8 = Bitmap.createBitmap(fx1Var.getWidth(), fx1Var.getHeight(), Bitmap.Config.ARGB_8888);
                fx1Var.draw(new Canvas(this.w8));
                fx1Var.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                int i = iArr2[0] - iArr[0];
                rectF2.set(i, iArr2[1] - iArr[1], i + fx1Var.getWidth(), (iArr2[1] - iArr[1]) + fx1Var.getHeight());
                rectF.set(rectF2);
                if (fx1Var.a0) {
                    fx1Var.g(rectF);
                    float e = fx1Var.e();
                    rectF.left = e;
                    rectF.right = Math.max(e, fx1Var.f());
                    rectF.offset(rectF2.left, rectF2.top);
                }
            } catch (Throwable unused) {
                this.w8 = null;
            }
        }
    }

    public final long n() {
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            return wu1Var.a();
        }
        return this.I3;
    }

    public final void n0() {
        int i;
        c6 c6Var = this.h1;
        if (c6Var != null && (c6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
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

    public final void n1() {
        long j;
        float audioLeft;
        float audioRight;
        m(false);
        vwf vwfVar = this.u1;
        if (vwfVar != null) {
            vwfVar.j("destroy", true);
            ywf ywfVar = vwfVar.h;
            if (ywfVar != null) {
                pm.F2(ywfVar);
                vwfVar.h = null;
            }
            lwf lwfVar = vwfVar.R;
            if (lwfVar != null) {
                pm.F2(lwfVar);
                vwfVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        xo3 xo3Var = this.m1;
        if (xo3Var != null) {
            DictationAsr.t0(xo3Var.q0);
            xo3Var.n();
            gq3 gq3Var = xo3Var.I;
            if (gq3Var != null) {
                gq3Var.a();
            }
            ma2 ma2Var = xo3Var.e0;
            if (ma2Var != null) {
                ma2Var.f = null;
            }
            pm.F2(xo3Var.s);
            pm.F2(xo3Var.w);
            this.m1 = null;
        }
        ma9 ma9Var = this.l1;
        if (ma9Var != null) {
            ma9Var.W = true;
            bof bofVar = ma9Var.n;
            if (bofVar != null) {
                bofVar.t0(false);
                ma9Var.n.l0();
                ma9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            cw6 e0 = cw6.e0(this.U);
            long j2 = this.I3;
            wu1 wu1Var = this.H3;
            if (wu1Var != null && wu1Var.B4) {
                j = wu1Var.b();
            } else {
                j = 0;
            }
            long j3 = j;
            ma9 ma9Var2 = this.l1;
            if (ma9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = ma9Var2.getAudioLeft();
            }
            float f = audioLeft;
            ma9 ma9Var3 = this.l1;
            if (ma9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = ma9Var3.getAudioRight();
            }
            e0.f2(f, audioRight, j2, j3);
        }
        this.Q2 = true;
        ws7.f(this.U).n(this, ws7.n2);
        ws7.f(this.U).n(this, ws7.q2);
        ws7.f(this.U).n(this, ws7.r2);
        ws7.f(this.U).n(this, ws7.o2);
        ws7.f(this.U).n(this, ws7.d6);
        ws7.f(this.U).n(this, ws7.g4);
        ws7.f(this.U).n(this, ws7.p2);
        ws7.f(this.U).n(this, ws7.m2);
        ws7.f(this.U).n(this, ws7.s);
        ws7.f(this.U).n(this, ws7.t2);
        ws7.f(this.U).n(this, ws7.v2);
        ws7.f(this.U).n(this, ws7.g2);
        ws7.f(this.U).n(this, ws7.B0);
        ws7.f(this.U).n(this, ws7.K);
        ws7.f(this.U).n(this, ws7.p1);
        ws7.f(this.U).n(this, ws7.u2);
        ws7.f(this.U).n(this, ws7.U2);
        ws7.f(this.U).n(this, ws7.b3);
        ws7.f(this.U).n(this, ws7.o5);
        ws7.f(this.U).n(this, ws7.W3);
        ws7.e().n(this, ws7.r4);
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.z();
        }
        fw1 fw1Var = this.L0;
        if (fw1Var != null) {
            pm.r(fw1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            pm.h3(new p9(this.G3, (byte) 1));
        }
        cqa cqaVar = this.e2;
        if (cqaVar != null) {
            cqaVar.setDelegate(null);
        }
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
    }

    public boolean n2(Runnable runnable) {
        return false;
    }

    public final void n3(long j) {
        long j2;
        t43 t43Var;
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new nv1(this, (byte) 0));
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
            t43Var = t43.j;
        } else {
            t43Var = t43.h;
        }
        valueAnimator3.setInterpolator(t43Var);
        this.R7.addListener(new pw1(this, (byte) 14));
        this.R7.start();
    }

    public final void o() {
        od odVar = this.A6;
        if (odVar != null && odVar.d) {
            odVar.d = false;
            odVar.d();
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
            L2(2, true);
            this.G1 = false;
            pm.i3(new fw1(this, (byte) 20), 120L);
        } catch (Throwable th) {
            this.G1 = false;
            throw th;
        }
    }

    public final void o2() {
        p2(1, 0, true, true);
    }

    public final void o3(boolean z) {
        float f;
        float f2;
        fx1 fx1Var = this.j1;
        if (fx1Var != null && (fx1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
            if (!z && !this.M1) {
                f = 56.0f;
            } else {
                f = 45.0f;
            }
            int M = pm.M(f);
            if (!z && !this.M1) {
                f2 = 8.0f;
            } else {
                f2 = 5.0f;
            }
            int M2 = pm.M(f2);
            if (layoutParams.leftMargin != M || layoutParams.rightMargin != M2) {
                layoutParams.leftMargin = M;
                layoutParams.rightMargin = M2;
                this.j1.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        x0(canvas, true);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = pm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sx1 sx1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 != -1 && (sx1Var = this.q0) != null) {
            l86 l86Var = (l86) sx1Var.c.getLayoutManager();
            if (l86Var != null) {
                l86Var.g1(this.T8, this.U8);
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
        rw1 rw1Var = this.r2;
        int measuredHeight = rw1Var.getMeasuredHeight();
        sq0 sq0Var = this.p0;
        ImageView imageView2 = this.V0;
        tw1 tw1Var = this.U0;
        if (sq0Var != null && sq0Var.getTag() != null) {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams();
            int M = pm.M(10.0f);
            sq0 sq0Var2 = this.p0;
            if (sq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = sq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = pm.M(10.0f);
                sq0 sq0Var3 = this.p0;
                if (sq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = sq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
                int M3 = pm.M(57.0f);
                sq0 sq0Var4 = this.p0;
                if (sq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = sq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            xn9 xn9Var = this.u2;
            if (xn9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) xn9Var.getLayoutParams();
                int M4 = pm.M(57.0f);
                sq0 sq0Var5 = this.p0;
                if (sq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = sq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            sba sbaVar = this.t0;
            if (sbaVar != null && sbaVar.getVisibility() == 0) {
                int i3 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin = pm.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pm.M(7.0f) + i3;
                }
                ux1 ux1Var2 = this.I0;
                if (ux1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ux1Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i3;
                }
                xn9 xn9Var2 = this.u2;
                if (xn9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) xn9Var2.getLayoutParams()).leftMargin = pm.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin = pm.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pm.M(3.0f);
                }
                ux1 ux1Var3 = this.I0;
                if (ux1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) ux1Var3.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
                xn9 xn9Var3 = this.u2;
                if (xn9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) xn9Var3.getLayoutParams()).leftMargin = pm.M(50.0f);
                }
            }
        }
        if (X0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = pm.M(48.0f) + ((ViewGroup.MarginLayoutParams) tw1Var.getLayoutParams()).leftMargin;
            ux1 ux1Var4 = this.I0;
            if (ux1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) ux1Var4.getLayoutParams()).leftMargin = pm.M(14.0f);
            }
            xn9 xn9Var4 = this.u2;
            if (xn9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) xn9Var4.getLayoutParams()).leftMargin = pm.M(6.0f);
            }
        }
        C2();
        super.onMeasure(i, i2);
        bv1 bv1Var = this.o0;
        if (bv1Var != null) {
            sq0 sq0Var6 = this.p0;
            if (sq0Var6 != null) {
                bv1Var.setMeasuredButtonWidth(sq0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - pm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight > 0 && rw1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.l2;
                } else {
                    imageView = this.m2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + rw1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(t43.h).setDuration(420L).start();
            }
            wj5 wj5Var = this.Q;
            if (wj5Var != null) {
                wj5Var.setTranslationY((wj5Var.getTranslationY() + rw1Var.getMeasuredHeight()) - measuredHeight);
                qp8.u(this.Q.animate().translationY(0.0f), t43.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            g2(0, false);
            this.Y0.r(false);
            h2(false, false, false, true);
        }
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            ArrayList arrayList = fx1Var.w;
            if (fx1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            fx1Var.i0 = -1;
            arrayList.clear();
            lpf lpfVar = fx1Var.x;
            if (lpfVar != null) {
                lpfVar.cancel(true);
                fx1Var.x = null;
            }
            fx1Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new nv1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        ux1 ux1Var;
        k0();
        xo3 xo3Var = this.m1;
        boolean z = true;
        if (xo3Var != null && xo3Var.s0 && xo3Var.r == 1) {
            xo3Var.x();
        }
        ux1 ux1Var2 = this.I0;
        if (ux1Var2 != null && ux1Var2.length() > 0) {
            qw1 qw1Var = this.Q4;
            qw1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = qw1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.F2();
            if (this.E0) {
                f = 0.5f;
            }
            qw1 qw1Var2 = this.S4;
            qw1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = qw1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.F2();
        }
        if (!this.x3 || (ux1Var = this.I0) == null || ux1Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            o0();
            this.X6 = false;
            tw1 tw1Var = this.U0;
            if (tw1Var != null) {
                tw1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        this.b3 = true;
        vwf vwfVar = this.u1;
        if (vwfVar != null) {
            vwfVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        kx1 kx1Var = this.u0;
        if (kx1Var != null) {
            kx1Var.e = false;
            kx1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        fw1 fw1Var = new fw1(this, (byte) 12);
        this.i7 = fw1Var;
        pm.i3(fw1Var, 500L);
    }

    public final void p2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            ep epVar = this.C4;
            ex1 ex1Var = this.P4;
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
                    y();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    ky1 ky1Var = this.z2;
                    if (ky1Var != null && ky1Var.getVisibility() != 8) {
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
                    ny1 ny1Var = this.Y0;
                    if (ny1Var != null && ny1Var.getVisibility() != 8) {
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
                    gg7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = gg7.f1().getInt("kbd_height_land3", pm.M(f));
                    this.q3 = i5;
                }
                Point point = pm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                wu1 wu1Var = this.H3;
                if (wu1Var != null && wu1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) wu1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                ky1 ky1Var2 = this.z2;
                if (ky1Var2 != null) {
                    ky1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!pm.E) {
                    pm.x1(this.I0);
                }
                cqa cqaVar = this.e2;
                if (cqaVar != null) {
                    this.s3 = i5;
                    cqaVar.requestLayout();
                    V1(true, true);
                    B2(true);
                    s1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        fw1 fw1Var = new fw1(this, (byte) 3);
                        if (this.w) {
                            this.x = fw1Var;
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
                            this.Z0.addListener(new w5(this, fw1Var, (byte) 10));
                            pm.i3(ex1Var, 50L);
                            epVar.d();
                        }
                        requestLayout();
                    }
                }
                vbg vbgVar = this.d9;
                if (vbgVar != null) {
                    ((ybg) vbgVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    V1(false, true);
                }
                this.X2 = -1;
                ny1 ny1Var2 = this.Y0;
                if (ny1Var2 != null) {
                    if (i == 2 && !pm.D && !pm.E) {
                        this.y4 = false;
                        vy1 vy1Var = this.R3;
                        if (vy1Var != null) {
                            vy1Var.v(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (this.a3 && !this.r3 && !this.r4) {
                        this.a1 = true;
                        this.g4 = 0;
                        ny1Var2.setShowing(false);
                        hw1 hw1Var = new hw1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            vbg vbgVar2 = this.d9;
                            ny1 ny1Var3 = this.Y0;
                            if (vbgVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(ny1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(ny1Var3, property, ny1Var3.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            epVar.d();
                            this.Z0.addListener(new w5(this, hw1Var, (byte) 11));
                        } else {
                            z3 = false;
                            this.x = hw1Var;
                        }
                        pm.i3(ex1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        vy1 vy1Var2 = this.R3;
                        if (vy1Var2 != null) {
                            vy1Var2.v(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    }
                    this.a1 = z5;
                }
                ky1 ky1Var3 = this.z2;
                if (ky1Var3 != null && ky1Var3.getVisibility() == 0) {
                    if (i != 2 || pm.D || pm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            vbg vbgVar3 = this.d9;
                            ky1 ky1Var4 = this.z2;
                            if (vbgVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(ky1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(ky1Var4, property, ky1Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new nw1(this, i, b));
                            epVar.d();
                            pm.i3(ex1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    gg7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.j1()).apply();
                }
                B2(true);
                vbg vbgVar4 = this.d9;
                if (vbgVar4 != null) {
                    ((ybg) vbgVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                R(true);
            }
            if (this.r4 && i != 1) {
                z4 = false;
                h2(false, false, false, true);
            } else {
                z4 = false;
            }
            G2(z4);
            J();
        }
    }

    public final float p3() {
        return t43.f.getInterpolation(Utilities.i((((float) (SystemClock.uptimeMillis() - this.u8)) - 60.0f) / 220.0f, 1.0f, 0.0f));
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof bz1) && SystemClock.uptimeMillis() > this.K1) {
            bz1 bz1Var = (bz1) getSendButtonInternal();
            bz1Var.t0.f(true, 0.0f);
            bz1Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(pm.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(pm.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(pm.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        boolean z;
        if (this.n1 && !this.Q2 && !this.x3) {
            xo3 xo3Var = this.m1;
            if (xo3Var == null || !xo3Var.q()) {
                if (this.D0 && !this.o9 && wth.a(getContext())) {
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

    public final void q1() {
        ux1 ux1Var;
        this.b3 = false;
        if (gg7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pm.i3(new fw1(this, (byte) 6), jArr[i]);
            }
        }
        fw1 fw1Var = this.i7;
        if (fw1Var != null) {
            pm.r(fw1Var);
            this.i7 = null;
        }
        if (!N0() || !B()) {
            getVisibility();
            if (this.d3 && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
                this.d3 = false;
                vy1 vy1Var = this.R3;
                if (vy1Var != null) {
                    vy1Var.B0();
                }
                if (this.J2 == 0 && (ux1Var = this.I0) != null) {
                    ux1Var.requestFocus();
                }
                pm.J3(this.I0);
                if (!pm.D && !this.r3 && !pm.E) {
                    this.c4 = true;
                    ex1 ex1Var = this.j4;
                    pm.r(ex1Var);
                    pm.i3(ex1Var, 100L);
                }
            }
        }
    }

    public final void q2() {
        vy1 vy1Var = this.R3;
        if ((vy1Var == null || !vy1Var.n()) && nth.y(this.I3)) {
            iqb O0 = gg7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            j41 b0 = j41.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (gd2.p(O0)) {
                sb.append(rf6.M0(2131745130, null));
            }
            if (gd2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745127, null));
            }
            if (gd2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745128, null));
            }
            if (gd2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745131, null));
            }
            if (gd2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745132, null));
            }
            if (gd2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745126, null));
            }
            if (gd2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745129, null));
            }
            if (gd2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745133, null));
            }
            b0.G(2131624133, 3, rf6.a0("SendPlainTextRestrictionHint", null, 2131745115, sb.toString())).j();
        }
    }

    public final boolean q3() {
        if (this.g1 && this.W2) {
            return true;
        }
        return false;
    }

    public final void r() {
        float min;
        float i;
        d79 d79Var;
        d79 d79Var2;
        d79 d79Var3 = this.k1;
        if (d79Var3 != null && d79Var3.getAnimatedDrawable() == this.G5) {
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
                float M = pm.M(12.0f);
                this.k1.setPivotX(d79Var.getWidth() / 2.0f);
                this.k1.setPivotY((d79Var2.getHeight() / 2.0f) + M);
                this.k1.setRotation(f4);
                if (this.l1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + pm.M(3.0f);
                    ma9 ma9Var = this.l1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    oya oyaVar = ma9Var.L0;
                    oyaVar.S = sin;
                    oyaVar.T = cos;
                    ma9Var.invalidate();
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
        ofFloat.addUpdateListener(new nv1(this, (byte) 14));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(t43.g);
        this.V6.start();
    }

    public final boolean r1(android.view.View r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.r1(android.view.View):boolean");
    }

    public final void r2(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.r2(boolean):void");
    }

    public final long r3(String str, Runnable runnable) {
        long j;
        qo1 qo1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                I1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        H();
                    }
                    qo1Var = new qo1((Object) this, str, (Object) runnable, (byte) 7);
                    if (j > 0 && runnable != null) {
                        qo1Var.run();
                        return j;
                    }
                    pm.i3(qo1Var, j);
                    return j;
                }
            }
            H();
            qo1Var = new qo1((Object) this, str, (Object) runnable, (byte) 7);
            if (j > 0) {
            }
            pm.i3(qo1Var, j);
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

    public final boolean s0() {
        xo3 xo3Var;
        ux1 ux1Var;
        if (!this.c7) {
            if (this.o1 && (xo3Var = this.m1) != null && xo3Var.r() && !this.x3) {
                if ((!this.m1.s() || this.m1.r == 2) && (ux1Var = this.I0) != null && ux1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void s1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            vy1Var.X0(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.M(72.0f);
            boolean z = this.Z3;
            zn0 zn0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        zn0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.Z3 = true;
                if (this.Y3) {
                    zn0Var.a(true, false);
                }
            }
        }
    }

    public final boolean s2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || gg7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        wj5 wj5Var = new wj5(getContext(), 3);
        this.R = wj5Var;
        wj5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(rf6.a0(null, null, 2131743835, xq4.h(this.U, this.I3)));
        this.R.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - pm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, g2i.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        wj5 wj5Var2 = this.R;
        wj5Var2.u0 = new fw1(this, (byte) 5);
        wj5Var2.d = 8000L;
        wj5Var2.y();
        gg7.g1().edit().putInt("channelsuggesthint2", gg7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void s3() {
        String str;
        bq3 bq3Var;
        if (this.u1 != null && !this.S && !nth.B(this.I3)) {
            gk4 gk4Var = new gk4((byte) 12, false);
            vwf vwfVar = this.u1;
            af2 af2Var = new af2(gk4Var, (byte) 15);
            if (vwfVar.Q && vwfVar.c == 2) {
                if (vwfVar.L != null) {
                    vwfVar.f(true);
                }
                if (!gg7.g1().getBoolean("voice_field_save_text", true)) {
                    af2Var.a(null);
                } else {
                    n7 n7Var = vwfVar.e0;
                    if (n7Var == null && vwfVar.m0 == null && (bq3Var = vwfVar.f) != null) {
                        vwfVar.f = null;
                        if (rei.a == vwfVar) {
                            rei.a = null;
                        }
                        oo3 oo3Var = vwfVar.d;
                        if (oo3Var != null) {
                            oo3Var.d();
                        }
                        vwfVar.K = bq3Var;
                        vwfVar.L = af2Var;
                        bq3Var.p();
                        pm.i3(vwfVar.M, 1200L);
                        qe4.b("VoiceLive: field: sent while listening, waiting for the last words");
                    } else {
                        if (n7Var != null && n7Var.getText() != null) {
                            str = vwfVar.e0.getText().toString();
                        } else {
                            str = vwfVar.n;
                        }
                        af2Var.a(vwfVar.n(0L, -1L, str));
                    }
                }
                MediaController.x().L1 = gk4Var;
            }
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(bm6 bm6Var) {
        P1(bm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            J2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        vw1 vw1Var = this.p2;
        if (vw1Var != null) {
            vw1Var.setTranslationX(f);
        }
    }

    public void setButtons(z77 z77Var) {
        R1(z77Var, true, true);
    }

    public void setCaption(String str) {
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(lqb lqbVar) {
        boolean z;
        this.V2 = lqbVar;
        ny1 ny1Var = this.Y0;
        if (ny1Var != null) {
            ny1Var.setChatInfo(lqbVar);
        }
        cz1 cz1Var = this.J0;
        if (cz1Var != null) {
            if (lqbVar != null && lqbVar.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            cz1Var.b = z;
            cz1Var.invalidate();
        }
        if (gd2.i0(lqbVar)) {
            return;
        }
        setSlowModeTimer(lqbVar.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.p6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.v6 = view;
        this.I0.setWindowView(view);
    }

    public void setDelegate(vy1 vy1Var) {
        this.R3 = vy1Var;
    }

    public void setEditingBusinessLink(lnb lnbVar) {
        String str;
        this.T2 = lnbVar;
        G2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new rv1(this, (byte) 6));
            TextPaint textPaint = null;
            this.x2.setContentDescription(rf6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
            this.g0 = gg7.w1(this.V.a).x1();
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                textPaint = ux1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(pm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<fec> arrayList = this.T2.entities;
            if (arrayList != null && (str = lnbVar.message) != null) {
                setFieldText(s(arrayList, str, fontMetricsInt));
            } else {
                String str2 = lnbVar.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            }
            this.U2 = D();
            N1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            nve nveVar = this.h2;
            if (nveVar != null) {
                nveVar.setVisibility(8);
            }
            vw1 vw1Var = this.j2;
            if (vw1Var != null) {
                this.n2 = 0.0f;
                vw1Var.setAlpha(0.0f);
                vw1Var.setScaleX(0.5f);
                vw1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            dx1 dx1Var = this.B2;
            if (dx1Var != null) {
                dx1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            cx1Var.setEffect(j);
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
                    jv1 jv1Var = new jv1(this, (byte) 29);
                    this.K2 = jv1Var;
                    pm.i3(jv1Var, 600L);
                    return;
                }
                return;
            }
            ux1 ux1Var = this.I0;
            if (ux1Var != null && ux1Var.isFocused()) {
                if (!this.r3 || this.b3) {
                    this.I0.clearFocus();
                }
            }
        }
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        X1(charSequence, false);
    }

    public void setInAppInsetsController(vbg vbgVar) {
        this.d9 = vbgVar;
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
            onLongClickListener = new pv1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        d2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(trc trcVar) {
        if (this.u2 == null) {
            return;
        }
        gg7.w1(this.U);
        boolean z = n21.a;
        this.w2 = trcVar;
        N2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            ez1 ez1Var = this.c1;
            if (ez1Var != null) {
                ez1Var.setExternalFrameClock(z);
            }
            az1 az1Var = this.d2;
            if (az1Var != null) {
                az1Var.f = z;
                System.currentTimeMillis();
                az1Var.h = -1L;
                az1Var.invalidate();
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
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return;
        }
        ux1Var.setSelection(i, ux1Var.length());
    }

    public void setSideButtonsForAttach(wz1 wz1Var) {
        nve nveVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        wz1 wz1Var2 = this.e9;
        if (wz1Var2 != wz1Var) {
            if (wz1Var2 != null) {
                wz1Var2.e(0, false, true);
            }
            this.e9 = wz1Var;
            vw1 vw1Var = this.j2;
            if (vw1Var != null && (nveVar = this.h2) != null && nveVar.getVisibility() != 0) {
                if (wz1Var != null && Y0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (wz1Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wz1Var != null) {
                    if (z && !t3()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    wz1Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = vw1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(320L);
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
        T2();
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
        ux1 ux1Var = this.I0;
        if (ux1Var != null) {
            ux1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(xv6 xv6Var) {
        e0d e0dVar;
        v8a v8aVar;
        boolean z;
        long j2;
        File file;
        File file2;
        String str;
        String str2;
        if (xv6Var != null) {
            boolean z2 = xv6Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                e0dVar = vy1Var.r0();
            } else {
                e0dVar = null;
            }
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            z77 z77Var = this.L3;
            z77 threadMessage = getThreadMessage();
            int i2 = this.y3;
            wu1 wu1Var = this.H3;
            if (wu1Var != null) {
                v8aVar = wu1Var.h7();
            } else {
                v8aVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            ha7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                xv6 xv6Var2 = x.F1;
                z = true;
                if (xv6Var2 != null && (str2 = xv6Var.a) != null && str2.equals(xv6Var2.a)) {
                    x.F1 = xv6Var;
                    x.i1 = i2;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = e0dVar;
                    x.t1 = v8aVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                } else if (x.z1 != null && x.z1.b() && x.h1 != null && (file2 = x.k1) != null && (str = xv6Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = e0dVar;
                    x.t1 = v8aVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    ws7.f(x.j1).k(ws7.q2, new Object[0]);
                    ws7.f(x.j1).k(ws7.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(xv6Var.d), Float.valueOf(xv6Var.e));
                    return;
                } else if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            if (threadMessage == null) {
                j2 = 0;
            } else {
                j2 = z77.j2(i, threadMessage.k, false, false);
            }
            if (xv6Var.a == null) {
                file = null;
            } else {
                file = new File(xv6Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j3 = xv6Var.b;
                if (j3 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = xv6Var.c;
                    x.F1 = xv6Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j4 = j2;
                    x.n1 = j4;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = z77Var;
                    x.r1 = threadMessage;
                    x.s1 = e0dVar;
                    x.t1 = v8aVar;
                    x.l1 = j3;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = oia.p();
                    x.h1.user_id = zhf.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    oia.z();
                    x.k1 = file3;
                    Set set = q80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        q80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new q40(org.telegram.messenger.a.b, le4.B(1), new pr6(x));
                        if (x.z1.c(xv6Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        qe4.e("AudioRecorderV2 draft restore failed", e);
                        cw6.e0(i).F1(j, j4, null);
                        if (x.z1 != null) {
                            q40 q40Var = x.z1;
                            q40Var.b.q();
                            q40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            q80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            qe4.d("voice draft is unusable: path=" + xv6Var.a + ", durationMs=" + xv6Var.b);
            cw6.e0(i).F1(j, j2, null);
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
        a79 a79Var;
        boolean z3 = true;
        if (!this.g1 && this.l1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d6 = z2;
        boolean z4 = this.M1;
        ud udVar = this.Z1;
        if (z4 == z2) {
            if (z2) {
                if (this.V1 != null) {
                    j2(false, false);
                    c2(z);
                    pm.r(udVar);
                    pm.i3(udVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = pm.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = pm.M(6.0f);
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
        layoutParams.leftMargin = pm.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = pm.M(f2);
        this.l1.setLayoutParams(layoutParams);
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fx1Var.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = pm.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = pm.M(f4);
            this.j1.setLayoutParams(layoutParams2);
        }
        d79 d79Var = this.k1;
        if (d79Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) d79Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    a79 a79Var2 = new a79(2131623977, pm.M(28.0f), pm.M(28.0f), false, null);
                    this.G5 = a79Var2;
                    a79Var2.F(true);
                }
                a79Var = this.G5;
            } else {
                a79Var = this.H5;
            }
            if (a79Var != null && this.k1.getAnimatedDrawable() != a79Var) {
                this.k1.setAnimation(a79Var);
                if (a79Var == this.G5) {
                    z3 = false;
                }
                a79Var.q0 = z3;
                M2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = pm.M(44.0f);
        }
        layoutParams4.height = M;
        this.i1.setLayoutParams(layoutParams4);
        rw1 rw1Var = this.i1;
        if (z2) {
            i3 = pm.M(44.0f);
        } else {
            i3 = 0;
        }
        rw1Var.setMinimumHeight(i3);
        if (z2) {
            this.l1.setNewStyleDelegate(new hx1(this));
            if (this.V1 == null) {
                exf exfVar = new exf(getContext(), this.N4, new ix1(this));
                this.V1 = exfVar;
                this.i1.addView(exfVar, g2i.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            j2(false, false);
            c2(z);
            pm.r(udVar);
            pm.i3(udVar, 700L);
            return;
        }
        c2(false);
        this.l1.setNewStyleDelegate(null);
        exf exfVar2 = this.V1;
        if (exfVar2 != null) {
            this.i1.removeView(exfVar2);
            this.V1 = null;
        }
    }

    public final void t0() {
        float f;
        ma2 I0;
        int[] iArr;
        int[] iArr2;
        if (this.G2 != null) {
            if (l0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + iArr2[1]) - pm.M(8.0f)) - pm.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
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

    public final void t1() {
        long j;
        gg7.g1().edit().putInt("aihintshown", 3).apply();
        gg7.w1(this.U).U1().b();
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            j = wu1Var.a();
        } else {
            j = this.I3;
        }
        if (this.v2) {
            if (this.w2 != null) {
                a1 a1Var = new a1(getContext(), this.N4);
                a1Var.k1(this.w2);
                a1Var.e2 = new jw1(this, (byte) 1);
                kw1 kw1Var = new kw1(this, j, (byte) 0);
                a1Var.f2 = j;
                a1Var.i2 = kw1Var;
                a1Var.show();
                return;
            }
            return;
        }
        ux1 ux1Var = this.I0;
        if (ux1Var == null) {
            return;
        }
        u1(ux1Var.getText(), new jw1(this, (byte) 2));
    }

    public final void t2(boolean z, boolean z2) {
        boolean z3;
        if (this.y2 != null && !this.X3 && getVisibility() == 0) {
            rw1 rw1Var = this.i1;
            if ((rw1Var == null || rw1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.r3 && !a1()) {
                v1();
                fw1 fw1Var = this.c0;
                if (fw1Var != null) {
                    pm.r(fw1Var);
                }
                fw1 fw1Var2 = new fw1(this, (byte) 21);
                this.c0 = fw1Var2;
                pm.i3(fw1Var2, 200L);
                return;
            }
            this.Y3 = true;
            this.X3 = true;
            if (this.Z3) {
                this.g9.a(true, z);
                if (z3) {
                    ux1 ux1Var = this.I0;
                    if (ux1Var != null) {
                        ux1Var.requestFocus();
                    }
                    v1();
                    return;
                }
                return;
            }
            return;
        }
        rw1 rw1Var2 = this.i1;
        if ((rw1Var2 == null || rw1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
            v1();
        }
    }

    public final boolean t3() {
        ux1 ux1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((ux1Var = this.I0) == null || ux1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final void u(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.E0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = A3(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pm.V1(0.55f, 1.0f, c50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        F2();
        this.U0.setRotation((1.0f - t43.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean u0() {
        if (DictationAsr.Z() && this.H3 != null && this.I0 != null) {
            if ((!this.W2 || !this.g1) && this.C0 && !this.o1) {
                if (!qei.a() || !gg7.g1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void u1(CharSequence charSequence, yjf yjfVar) {
        long j;
        boolean z;
        if (this.I0 == null) {
            return;
        }
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            j = wu1Var.a();
        } else {
            j = this.I3;
        }
        boolean z2 = false;
        if (qd.b(this.U, n()) != null) {
            z = true;
        } else {
            z = false;
        }
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new lw1(this, z, (byte) 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new fw1(this, (byte) 26);
        a1Var.d2 = new mw1(this, yjfVar, (byte) 0);
        if (this.R2 != null) {
            z2 = true;
        }
        a1Var.j1(j, z2, new kw1(this, j, (byte) 1));
        a1Var.show();
    }

    public final void u2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(t43.h);
        ofFloat2.setDuration(250L);
        boolean z = oia.a;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        v3();
    }

    public final void u3(int i) {
        byte b;
        if (!this.o1) {
            if (this.u1 != null || gg7.g1().getBoolean("asr_live_text", true)) {
                vwf vwfVar = this.u1;
                if (vwfVar != null && vwfVar.Q && ((b = vwfVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        pm.h3(new jv1(this, (byte) 10));
                        return;
                    }
                    vwfVar.j("field: record state " + i, true);
                } else if (vwfVar != null && vwfVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        vwfVar.j("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (vwfVar != null) {
                        vwfVar.j("record state " + i, true);
                    }
                } else {
                    pm.h3(new jv1(this, (byte) 10));
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        wue wueVar = this.N4;
        try {
            ux1 ux1Var = this.I0;
            if (ux1Var != null) {
                bwe.l(ux1Var, 34, ave.Ge, wueVar);
                bwe.v(this.I0, ave.He, wueVar);
                bwe.y(this.I0, ave.gg, wueVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(ave.Mf));
            }
            cz1 cz1Var = this.J0;
            if (cz1Var != null) {
                ((kpa) cz1Var.c).setTextColor(M0(ave.Fl));
                cz1Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(ave.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            cx1 cx1Var = this.N0;
            if (cx1Var != null && this.O0 != 0 && cx1Var.getBackground() != null) {
                if (this.K0 == Integer.MAX_VALUE && !g1()) {
                    i2 = ave.Fl;
                } else {
                    i2 = ave.Je;
                }
                int M0 = M0(i2);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    ave.G1(cx1Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        L();
        xo3 xo3Var = this.m1;
        if (xo3Var != null) {
            xo3Var.Q();
        }
        M2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        az1 az1Var = this.d2;
        if (az1Var != null) {
            az1Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        ez1 ez1Var = this.c1;
        if (ez1Var != null && (textPaint = ez1Var.J) != null) {
            textPaint.setColor(ez1Var.P.M0(ave.A6));
        }
        fx1 fx1Var = this.j1;
        if (fx1Var != null) {
            fx1Var.e.setColor(ave.v0(null, ave.U6, false));
            fx1Var.P = 0;
            mpf mpfVar = fx1Var.T;
            if (mpfVar != null) {
                mpfVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(ave.j7));
            } else {
                numberTextView.setTextColor(M0(ave.s6));
            }
        }
        M0(ave.Nf);
        sx1 sx1Var = this.q0;
        if (sx1Var != null) {
            sx1Var.d.setColor(ave.v0(null, ave.rj, false));
            cn0 cn0Var = sx1Var.r;
            if (cn0Var != null) {
                cn0Var.updateColors();
            }
            sx1Var.invalidate();
        }
        ky1 ky1Var = this.z2;
        if (ky1Var != null) {
            ky1Var.d();
        }
        if (this.e1) {
            i = M0(ave.Fl);
        } else {
            i = -1;
        }
        ax1 ax1Var = this.f1;
        if (ax1Var != null && (!this.N8 || i != this.L8)) {
            this.N8 = true;
            this.L8 = i;
            ax1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int M02 = M0(ave.c6);
        if (!this.O8 || M02 != this.M8) {
            this.O8 = true;
            this.M8 = M02;
            tw1 tw1Var = this.U0;
            if (tw1Var != null) {
                tw1Var.setBackground(ave.d0(M02, 1, -1));
            }
            ImageView imageView = this.V0;
            if (imageView != null) {
                int M = pm.M(1.0f);
                int M2 = pm.M(3.0f);
                imageView.setBackground(ave.U(pm.M(19.0f), M02, M, M2, M, M2));
            }
        }
    }

    public final void v(fba fbaVar) {
        vy1 vy1Var = this.R3;
        if (vy1Var != null) {
            fbaVar.H = vy1Var.r0();
            fbaVar.J = this.R3.X();
        }
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, z77 z77Var, z77 z77Var2, tq1 tq1Var) {
        wu1 wu1Var;
        int i;
        s8d b2;
        int i2 = 0;
        if (keyboardButtonProto != null && z77Var2 != null && ((wu1Var = this.H3) == null || wu1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) jvd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            v8a v8aVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                pm.g(tL_inlineButtonTypeCopy.copy_text);
                j41.b0(wu1Var).i(rf6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    fba d = fba.d(tL_keyboardButton.text, this.I3, z77Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (wu1Var != null) {
                        v8aVar = wu1Var.h7();
                    }
                    d.K = v8aVar;
                    d.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    hba.B(this.U).q0(d);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (j4h.A(tL_inlineButtonTypeUrl.url)) {
                    j4h.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, tq1Var);
                    return true;
                }
                sk.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, tq1Var, null, this.N4);
                return true;
            } else if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                wu1Var.ic(2, z77Var2);
                return true;
            } else if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) jvd.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                wu1Var.xa();
                l51 l51Var = wu1Var.c2;
                if (l51Var != null) {
                    l51Var.e2 = false;
                    l51Var.E2.setVisibility(8);
                    l51Var.f1(false, bool);
                    return false;
                }
            } else if (jvd.b(keyboardButtonProto)) {
                fac facVar = z77Var2.k;
                long j = facVar.via_bot_id;
                if (j == 0) {
                    j = facVar.from_id.user_id;
                }
                long j2 = j;
                ly1 ly1Var = new ly1(this, z77Var2, j2, keyboardButtonProto, z77Var, gg7.w1(this.U).b2(Long.valueOf(j)));
                if (!i9i.b(this.U, j2) && !gg7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                    sk.m(wu1Var, gg7.w1(this.U).b2(Long.valueOf(this.I3)), new bf2(this, ly1Var, j2, (byte) 16), null);
                    return true;
                }
                ly1Var.run();
                return true;
            } else if (jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = rf6.M0(2131744946, "ShareYouLocationTitle");
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131744948, "ShareYouLocationInfo");
                alertDialog$Builder.j(rf6.M0(2131747363, "OK"), new cg(this, z77Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                wu1Var.showDialog(bfVar);
                return true;
            } else if (!jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!wu1Var.fb(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            fac facVar2 = z77Var2.k;
                            long j3 = facVar2.from_id.user_id;
                            long j4 = facVar2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            s8d b22 = gg7.w1(this.V.a).b2(Long.valueOf(j3));
                            if (b22 != null) {
                                setFieldText("@" + iif.p(b22) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle l = of4.l(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                l.putBoolean("allowGroups", false);
                                l.putBoolean("allowMegagroups", false);
                                l.putBoolean("allowLegacyGroups", false);
                                l.putBoolean("allowUsers", false);
                                l.putBoolean("allowChannels", false);
                                l.putBoolean("allowBots", false);
                                ArrayList<jzb> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    jzb jzbVar = arrayList.get(i2);
                                    i2++;
                                    jzb jzbVar2 = jzbVar;
                                    if (jzbVar2 == jzb.inlineQueryPeerTypePM) {
                                        l.putBoolean("allowUsers", true);
                                    } else if (jzbVar2 == jzb.inlineQueryPeerTypeBotPM) {
                                        l.putBoolean("allowBots", true);
                                    } else if (jzbVar2 == jzb.inlineQueryPeerTypeBroadcast) {
                                        l.putBoolean("allowChannels", true);
                                    } else if (jzbVar2 == jzb.inlineQueryPeerTypeChat) {
                                        l.putBoolean("allowLegacyGroups", true);
                                    } else if (jzbVar2 == jzb.inlineQueryPeerTypeMegagroup) {
                                        l.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            jl3 jl3Var = new jl3(l);
                            jl3Var.H2 = new cg(this, z77Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            wu1Var.presentFragment(jl3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (gg7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        wu1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && z77Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                b2 = getParentFragment().h();
                            } else {
                                b2 = gg7.w1(this.U).b2(Long.valueOf(this.I3));
                            }
                            s8d s8dVar = b2;
                            if (s8dVar != null) {
                                b13.e(getContext(), this.U, s8dVar, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new qv0(this, z77Var2, tL_buttonTypeRequestPeer, s8dVar, false, (byte) 3), this.N4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            qv1 qv1Var = new qv1(this, z77Var2, tL_buttonTypeRequestPeer);
                            bm7 bm7Var = bm7.o2;
                            org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                            if (R == null || bm7.o2 != null) {
                                return false;
                            }
                            bm7 bm7Var2 = new bm7(R, i, bool2, bool3, qv1Var);
                            bm7Var2.show();
                            bm7.o2 = bm7Var2;
                            return false;
                        } else {
                            Bundle l2 = of4.l(15, "onlySelect", "dialogsType", true);
                            fac facVar3 = z77Var2.k;
                            if (facVar3 != null) {
                                bnc bncVar = facVar3.from_id;
                                if (bncVar instanceof wnc) {
                                    l2.putLong("requestPeerBotId", bncVar.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                l2.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            jl3 jl3Var2 = new jl3(l2);
                            jl3Var2.H2 = new qv1(this, z77Var2, tL_buttonTypeRequestPeer);
                            wu1Var.presentFragment(jl3Var2);
                            return false;
                        }
                    } else {
                        qe4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                hba.B(this.U).m0(true, z77Var2, keyboardButtonProto, null, null, wu1Var);
                return true;
            }
        }
        return false;
    }

    public void v1() {
        if ((!N0() || !B()) && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            vy1 vy1Var = this.R3;
            if (vy1Var != null) {
                vy1Var.B0();
            }
            ux1 ux1Var = this.I0;
            if (ux1Var != null && !pm.J3(ux1Var)) {
                this.I0.clearFocus();
                this.I0.requestFocus();
            }
        }
    }

    public final boolean v2() {
        TLRPC.EncryptedChat encryptedChat;
        wu1 wu1Var = this.H3;
        if (wu1Var != null) {
            encryptedChat = wu1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && pm.Z0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    public final void v3() {
        if ((this.u1 != null || qei.a()) && !this.Q2 && !this.o1) {
            F0().v();
        }
    }

    public final void w(float f) {
        ma9 ma9Var;
        int i;
        this.X1 = f;
        ma9 ma9Var2 = this.l1;
        int i2 = 0;
        if (ma9Var2 != null) {
            ma9Var2.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = pm.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(pm.M(17.0f));
            this.l1.setPivotY(ma9Var.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-pm.M(20.0f)) * f);
            ma9 ma9Var3 = this.l1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            ma9Var3.setVisibility(i);
        }
        exf exfVar = this.V1;
        if (exfVar != null) {
            exfVar.setModeProgress(f);
            exf exfVar2 = this.V1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            exfVar2.setVisibility(i2);
        }
    }

    public final void w0() {
        CharSequence textToUse;
        d87 d87Var;
        ha7 b;
        iqb iqbVar;
        int i;
        ha7 b2;
        z77 z77Var = this.R2;
        if (z77Var != null) {
            boolean F5 = z77Var.F5();
            wu1 wu1Var = this.H3;
            if (F5 && !gd2.z(this.U, 24, z77.E0(this.R2.k))) {
                if (wu1Var == null || (b2 = wu1Var.D5) == null) {
                    b2 = ha7.b(this.R2.k.suggested_post);
                }
                if (!l0b.R(this.U, b2.a)) {
                    if (wu1Var != null) {
                        wu1Var.Nc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    pm.F3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!gg7.w1(this.U).R3() && gg7.w1(this.U).r4.z1.f() > this.h0) {
                    m2();
                    return;
                }
                return;
            }
            if (this.J2 != 0) {
                g2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    h2(false, true, false, true);
                    this.d4 = true;
                    pm.i3(new jv1(this, (byte) 1), 200L);
                }
            }
            ux1 ux1Var = this.I0;
            if (ux1Var == null) {
                textToUse = "";
            } else {
                textToUse = ux1Var.getTextToUse();
            }
            z77 z77Var2 = this.R2;
            if (z77Var2 == null || z77Var2.D != 19) {
                textToUse = pm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                mfc mfcVar = this.R2.k.media;
                if ((mfcVar instanceof ogc) || (mfcVar instanceof vfc) || mfcVar == null) {
                    pm.F3(-3.0f, this.I0, null);
                    dy0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Z = cw6.e0(this.U).Z(charSequenceArr, v2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof ogc))) {
                z77 z77Var3 = this.R2;
                z77Var3.y1 = charSequenceArr[0];
                z77Var3.z1 = Z;
                z77Var3.A1 = this.Q3;
                if (wu1Var != null && (iqbVar = wu1Var.e) != null && (((i = z77Var3.D) == 0 || i == 19) && !gd2.m(iqbVar))) {
                    z77 z77Var4 = this.R2;
                    z77Var4.A1 = false;
                    fac facVar = z77Var4.k;
                    facVar.flags &= -513;
                    facVar.media = null;
                } else if (wu1Var != null && (d87Var = wu1Var.C5) != null) {
                    if (wu1Var.d6 instanceof jdd) {
                        z77 z77Var5 = this.R2;
                        z77Var5.A1 = false;
                        int i2 = z77Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            z77Var5.k.media = new mfc();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        tcd tcdVar = d87Var.v;
                        z77 z77Var6 = this.R2;
                        if (tcdVar != null) {
                            z77Var6.A1 = false;
                            fac facVar2 = z77Var6.k;
                            facVar2.flags |= 512;
                            facVar2.media = new mfc();
                            this.R2.k.media.webpage = wu1Var.C5.v;
                        } else {
                            z77Var6.A1 = false;
                            int i3 = z77Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                fac facVar3 = z77Var6.k;
                                facVar3.flags |= 512;
                                facVar3.media = new mfc();
                            }
                        }
                    }
                    fac facVar4 = this.R2.k;
                    d87 d87Var2 = wu1Var.C5;
                    facVar4.invert_media = d87Var2.r;
                    if (d87Var2.o) {
                        mfc mfcVar2 = facVar4.media;
                        if (mfcVar2 instanceof ogc) {
                            boolean z = d87Var2.q;
                            mfcVar2.force_small_media = z;
                            mfcVar2.force_large_media = !z;
                        }
                    }
                } else {
                    z77 z77Var7 = this.R2;
                    z77Var7.A1 = false;
                    int i4 = z77Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        fac facVar5 = z77Var7.k;
                        facVar5.flags |= 512;
                        facVar5.media = new mfc();
                    }
                }
                if (this.R2.F5()) {
                    fba a = fba.a(z77.E0(this.R2.k), this.R2.y1.toString());
                    if (wu1Var == null || (b = wu1Var.D5) == null) {
                        b = ha7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = nth.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.E2();
                    z77 z77Var8 = this.R2;
                    a.r = z77Var8;
                    a.D = z77Var8;
                    boolean z2 = z77Var8.I0() instanceof TLRPC.TL_document;
                    z77 z77Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) z77Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        mfc mfcVar3 = z77Var9.k.media;
                        if (mfcVar3 != null && !(mfcVar3 instanceof vfc)) {
                            TLRPC.Photo photo = mfcVar3.photo;
                            if (photo instanceof TLRPC.TL_photo) {
                                a.d = (TLRPC.TL_photo) photo;
                            } else {
                                a.c = mfcVar3;
                            }
                            a.b = a.a;
                            a.a = null;
                        }
                    }
                    hba.B(this.U).q0(a);
                } else {
                    hba B = hba.B(this.U);
                    z77 z77Var10 = this.R2;
                    B.s(z77Var10, null, null, null, null, null, null, null, false, z77Var10.E2(), null);
                }
            }
            U1(null, null, false);
        }
    }

    public final void w1() {
        int i;
        if (!N0() || !B()) {
            wu1 wu1Var = this.H3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(wu1Var)) {
                if (!pm.D && !pm.E && ((wu1Var == null || !wu1Var.isInBubbleMode()) && !this.b3)) {
                    i = 2;
                } else {
                    i = 0;
                }
                p2(i, 0, true, true);
                vy1 vy1Var = this.R3;
                if (vy1Var != null) {
                    vy1Var.B0();
                }
                ux1 ux1Var = this.I0;
                if (ux1Var != null) {
                    ux1Var.requestFocus();
                }
                pm.J3(this.I0);
                if (this.b3) {
                    this.d3 = true;
                } else if (!pm.D && !this.r3 && !pm.E) {
                    if (wu1Var == null || !wu1Var.isInBubbleMode()) {
                        this.c4 = true;
                        ny1 ny1Var = this.Y0;
                        if (ny1Var != null) {
                            ny1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        ex1 ex1Var = this.j4;
                        pm.r(ex1Var);
                        pm.i3(ex1Var, 100L);
                    }
                }
            }
        }
    }

    public final void w2() {
        int i;
        if (this.I0 != null) {
            if (X0() && !this.p7) {
                i = 38;
            } else {
                i = 0;
            }
            int M = pm.M(1.5f + i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            xn9 xn9Var = this.u2;
            if (xn9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xn9Var.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public boolean x() {
        return false;
    }

    public final void x0(Canvas canvas, boolean z) {
        if (!this.l6) {
            return;
        }
        int A = (int) of4.A(1.0f, this.p6, ave.c3.getIntrinsicHeight(), this.L2);
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = ave.c3.getIntrinsicHeight() + A;
        if (z) {
            ave.c3.setAlpha((int) (this.p6 * 255.0f));
            ave.c3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            ave.c3.draw(canvas);
        }
        int M0 = M0(ave.De);
        Paint paint = this.o6;
        paint.setColor(M0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void x1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.x1():void");
    }

    public final void x2() {
        rw1 rw1Var;
        boolean z;
        agd agdVar;
        if (this.I0 != null && (rw1Var = this.q2) != null) {
            oc c = oc.c(this.U);
            long j = this.I3;
            if (j > 0 && c.f(j) && !c.e) {
                c.h();
            }
            int i = this.U;
            long j2 = this.I3;
            int i2 = wc.h;
            oc c2 = oc.c(i);
            boolean z2 = true;
            if (j2 > 0 && c2.f(j2) && (agdVar = (agd) c2.h) != null && !TextUtils.isEmpty(agdVar.active_provider)) {
                z = true;
            } else {
                z = false;
            }
            int i3 = 8;
            if (z && this.j7 == null) {
                wc wcVar = new wc(getContext(), this.U, this.H3, this.N4);
                this.j7 = wcVar;
                wcVar.setVisibility(8);
                rw1Var.addView(this.j7, g2i.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
            }
            wc wcVar2 = this.j7;
            if (wcVar2 != null) {
                if (wcVar2.getVisibility() != 0) {
                    z2 = false;
                }
                if (z2 != z) {
                    wc wcVar3 = this.j7;
                    if (z) {
                        i3 = 0;
                    }
                    wcVar3.setVisibility(i3);
                    gc gcVar = this.o7;
                    if (z) {
                        k2(false);
                        r2(false);
                        getViewTreeObserver().addOnPreDrawListener(gcVar);
                    } else {
                        getViewTreeObserver().removeOnPreDrawListener(gcVar);
                    }
                    H2(this.t7);
                    requestLayout();
                }
            }
            w2();
        }
    }

    public final void y() {
        if (this.Y0.getParent() == null) {
            vbg vbgVar = this.d9;
            ViewGroup viewGroup = this.f2;
            ny1 ny1Var = this.Y0;
            if (vbgVar == null) {
                viewGroup.addView(ny1Var);
            } else {
                viewGroup.addView(ny1Var, g2i.c(-1.0f, -1));
            }
        }
    }

    public final boolean y0(Canvas canvas, qjf qjfVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) qjfVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + pm.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) qjfVar.run()).booleanValue();
        canvas.save();
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (i > 0) {
            RectF rectF = pm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - pm.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(5.0f), this.I0.getY() + this.L2 + pm.M(13.0f));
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
            RectF rectF2 = pm.P;
            rectF2.set(this.I0.getX() - pm.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - pm.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + pm.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + pm.M(2.0f) + 1.0f);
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

    public final void y1(CharSequence charSequence, CharSequence charSequence2, String str) {
        wu1 wu1Var;
        if (this.I0 != null && (wu1Var = this.H3) != null) {
            gg7.w1(this.U);
            boolean z = n21.a;
            zk9 zk9Var = new zk9(str);
            zk9Var.h = charSequence;
            zk9Var.n = charSequence2;
            zk9Var.setResourceProvider(this.N4);
            zk9Var.N = wu1Var;
            zk9Var.s = wu1Var.Y;
            zk9Var.w = wu1Var.e0;
            zk9Var.P = new jv1(this, (byte) 21);
            zk9Var.O = new jv1(this, (byte) 22);
            wu1Var.presentFragment(zk9Var);
        }
    }

    public final void y2() {
        boolean z;
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            if (qd.b(this.U, n()) != null) {
                z = true;
            } else {
                z = false;
            }
            od odVar = this.A6;
            if (odVar == null) {
                if (z) {
                    odVar = new od(cx1Var);
                    this.A6 = odVar;
                    cx1Var.k0 = odVar;
                    cx1Var.m0 = this;
                } else {
                    return;
                }
            }
            if (odVar.b != z) {
                odVar.b = z;
                odVar.d();
            }
            if (z) {
                D0();
            }
        }
    }

    public final boolean z(boolean z) {
        if (SystemClock.uptimeMillis() >= this.W8 && !z && this.T3 == null && !d1() && !t3()) {
            return false;
        }
        return true;
    }

    public final void z0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.z0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public final void z1() {
        jv1 jv1Var = new jv1(this, (byte) 4);
        if (!i9i.b(this.U, this.I3) && !gg7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            sk.m(this.H3, gg7.w1(this.U).b2(Long.valueOf(this.I3)), new xi1(this, jv1Var, (byte) 25), new jv1(this, (byte) 5));
            return;
        }
        jv1Var.run();
    }

    public final void z2() {
        float f;
        vw1 vw1Var = this.j2;
        if (vw1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        cx1 cx1Var = this.N0;
        if (cx1Var != null) {
            f = cx1Var.getAlpha() * (-c50.d(56.0f, cx1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        vw1Var.setTranslationX(f2 + f);
    }

    public final AnimatorSet z3() {
        ax1 ax1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (z && (ax1Var = this.f1) != null) {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ax1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ax1Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ax1Var, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ax1Var, property, 0.6f, 1.0f));
            animatorSet.addListener(new hz0(ax1Var, (byte) 12));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, property, 0.6f, 1.0f));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(t43.g);
        return animatorSet;
    }

    @Override
    public xv3 getEditField() {
        return this.I0;
    }

    @Override
    public wu1 getParentFragment() {
        return this.H3;
    }

    public void e1() {
    }

    public void H0(Menu menu) {
    }

    public void m1(float f) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    public void o1(int i, int i2) {
    }
}
