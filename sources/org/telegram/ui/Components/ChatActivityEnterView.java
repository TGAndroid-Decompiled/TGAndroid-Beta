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
public class ChatActivityEnterView extends FrameLayout implements r18, k4b, imb, exb, df4, c6c {
    public static long i9 = 0;
    public static float j9 = 0.0f;
    public static WeakReference k9 = null;
    public static WeakReference l9 = null;
    public static LinearGradient m9 = null;
    public static float n9 = Float.NaN;
    public static float o9;
    public static boolean p9;
    public static final i83 q9 = new i83(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public hn0 A5;
    public oc A6;
    public float A7;
    public Paint A8;
    public boolean B0;
    public float B1;
    public hz1 B2;
    public boolean B3;
    public final g B4;
    public final jsf B5;
    public et3 B6;
    public float B7;
    public boolean B8;
    public boolean C0;
    public float C1;
    public zy1 C2;
    public boolean C3;
    public final ro C4;
    public boolean C5;
    public int C6;
    public float C7;
    public int C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public e02 D5;
    public boolean D6;
    public float D7;
    public int D8;
    public boolean E0;
    public int E1;
    public AnimatorSet E2;
    public boolean E3;
    public Drawable E4;
    public AnimatorSet E5;
    public boolean E6;
    public float E7;
    public boolean E8;
    public final HashMap F0;
    public final SparseArray F1;
    public RecordCircle F2;
    public final int[] F3;
    public Drawable F4;
    public boolean F5;
    public iz1 F6;
    public ValueAnimator F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public bi9 G5;
    public long G6;
    public ValueAnimator G7;
    public g00 G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final fz1 H2;
    public final zw1 H3;
    public Drawable H4;
    public bi9 H5;
    public long H6;
    public ValueAnimator H7;
    public y56 H8;
    public float I;
    public yz1 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public pr5 I6;
    public ValueAnimator I7;
    public float I8;
    public float J;
    public final k12 J0;
    public i83 J1;
    public byte J2;
    public boolean J3;
    public final RectF J4;
    public float J5;
    public boolean J6;
    public ValueAnimator J7;
    public long J8;
    public float K;
    public int K0;
    public long K1;
    public ox1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public long K7;
    public int K8;
    public float L;
    public iy1 L0;
    public boolean L1;
    public int L2;
    public ug7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public mzc L7;
    public int L8;
    public float M;
    public final jla M0;
    public boolean M1;
    public xq9 M2;
    public ug7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public n M7;
    public cu6 M8;
    public boolean N;
    public final gz1 N0;
    public jn0 N1;
    public Editable N2;
    public ow1 N3;
    public final f6c N4;
    public float N5;
    public rs3 N6;
    public hn0 N7;
    public long N8;
    public TLRPC.UserFull O;
    public int O0;
    public hn0 O1;
    public boolean O2;
    public ug7 O3;
    public final boolean O4;
    public edb O5;
    public final RectF O6;
    public final RectF O7;
    public float O8;
    public pr5 P;
    public ui7 P0;
    public hn0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final iz1 P4;
    public float P5;
    public z8d P6;
    public final RectF P7;
    public final Paint P8;
    public pr5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final uy1 Q4;
    public long Q5;
    public final RectF Q6;
    public final RectF Q7;
    public final LinearGradient Q8;
    public pr5 R;
    public tz1 R0;
    public float R1;
    public ug7 R2;
    public c12 R3;
    public final uy1 R4;
    public Bitmap R5;
    public String R6;
    public final RectF R7;
    public final Matrix R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public v02 S3;
    public final uy1 S4;
    public float S5;
    public boolean S6;
    public final RectF S7;
    public final hn S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final uy1 T4;
    public float T5;
    public boolean T6;
    public final Paint T7;
    public final hn T8;
    public int U;
    public final xy1 U0;
    public final int[] U1;
    public x02 U2;
    public String U3;
    public final uy1 U4;
    public float U5;
    public float U6;
    public final int[] U7;
    public hod U8;
    public k5 V;
    public final ImageView V0;
    public b9d V1;
    public TLRPC.ChatFull V2;
    public ug7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public final int[] V7;
    public e22 V8;
    public boolean W;
    public zy1 W0;
    public boolean W1;
    public boolean W2;
    public byc W3;
    public long W4;
    public float W5;
    public byte W6;
    public Drawable W7;
    public final ef4 W8;
    public boolean X0;
    public float X1;
    public int X2;
    public boolean X3;
    public float X4;
    public float X5;
    public boolean X6;
    public ValueAnimator X7;
    public final fo0 X8;
    public s02 Y0;
    public ValueAnimator Y1;
    public boolean Y2;
    public boolean Y3;
    public float Y4;
    public float Y5;
    public int Y6;
    public Bitmap Y7;
    public final fo0 Y8;
    public AnimatorSet Z0;
    public final vc Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public float Z5;
    public final ox1 Z6;
    public float Z7;
    public final fo0 Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public ug7 a4;
    public float a5;
    public boolean a6;
    public final iz1 a7;
    public ValueAnimator a8;
    public float a9;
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
    public float b9;
    public c8 c;
    public iy1 c0;
    public m12 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final RectF c8;
    public float c9;
    public LinearLayout d;
    public bl1 d0;
    public final a d1;
    public i12 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public bi9 d7;
    public final RectF d8;
    public final int[] d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final l4b e2;
    public ug7 e3;
    public boolean e4;
    public float e5;
    public final ox1 e6;
    public final float[] e7;
    public final Rect e8;
    public final int[] e9;
    public String f;
    public NumberTextView f0;
    public final ez1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    private final Path f8;
    public boolean f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public ArrayList g8;
    public int g9;
    public float h;
    public int h0;
    public b6 h1;
    public final y6c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public boolean h8;
    public int h9;
    public a83 i0;
    public vy1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public iy1 i7;
    public final Paint i8;
    public Runnable j0;
    public jz1 j1;
    public final zy1 j2;
    public AnimatorSet j3;
    public final iz1 j4;
    public boolean j5;
    public float j6;
    public final mq2[] j7;
    public final Rect j8;
    public boolean k0;
    public ei9 k1;
    public final sc k2;
    public AnimatorSet k3;
    public final ah0 k4;
    public long k5;
    public boolean k6;
    public long k7;
    public final RectF k8;
    public boolean l0;
    public vl9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final uz1 l4;
    public boolean l5;
    public boolean l6;
    public byte l7;
    public bi9 l8;
    public String m0;
    public ns3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public byte m7;
    public long m8;
    public float n;
    public String n0;
    public boolean n1;
    public float n2;
    public byte n3;
    public final d n4;
    public int n5;
    public boolean n6;
    public final int[] n7;
    public boolean n8;
    public ex1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public boolean o7;
    public Bitmap o8;
    public dr0 p0;
    public boolean p1;
    public zy1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public final TextPaint p7;
    public long p8;
    public wz1 q0;
    public boolean q1;
    public final vy1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public final Paint q7;
    public final RectF q8;
    public float r;
    public cr0 r0;
    public boolean r1;
    public final vy1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final ox1 r6;
    public final Paint r7;
    public final RectF r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final vy1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public final Paint s7;
    public final Paint s8;
    public zoa t0;
    public final ox1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    private final Path t7;
    public float t8;
    public oz1 u0;
    public s8d u1;
    public uz9 u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    private final Path u7;
    public final int[] u8;
    public ox1 v0;
    public boolean v1;
    public boolean v2;
    public float v3;
    public int v4;
    private final Path v5;
    public View v6;
    public final RectF v7;
    public boolean v8;
    public boolean w;
    public int w0;
    public boolean w1;
    public TL_iv.RichMessage w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public String w7;
    public final RectF w8;
    public Runnable x;
    public int x0;
    public float x1;
    public gz1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public long x7;
    public boolean x8;
    public float y;
    public ox1 y0;
    public float y1;
    public View y2;
    public int y3;
    public boolean y4;
    public final int[] y5;
    public boolean y6;
    public boolean y7;
    public long y8;
    public ValueAnimator z0;
    public float z1;
    public p02 z2;
    public boolean z3;
    public boolean z4;
    public hn0 z5;
    public s55 z6;
    public boolean z7;
    public Paint z8;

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
        public final gm0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final gm0 n;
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
            gm0 gm0Var = new gm0(11, 360928);
            this.h = gm0Var;
            gm0 gm0Var2 = new gm0(12, 360928);
            this.n = gm0Var2;
            this.r = cm.O(41.0f);
            this.s = cm.M(30.0f);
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
            c2d.l(this, mVar);
            gm0Var.a = cm.M(47.0f);
            gm0Var.b = cm.M(55.0f);
            gm0Var.b();
            gm0Var2.a = cm.M(47.0f);
            gm0Var2.b = cm.M(55.0f);
            gm0Var2.b();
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
                return cyb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return fr1.f(i, i, i, 1.0f);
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
            f6c f6cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231516).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = j6c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(this, mutate, i, f6cVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231524).mutate();
            chatActivityEnterView.H4 = mutate2;
            m7c.x(this, mutate2, i, f6cVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232724).mutate();
            chatActivityEnterView.I4 = mutate3;
            m7c.x(this, mutate3, i, f6cVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231515).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = j6c.Fl;
            m7c.x(this, mutate4, i2, f6cVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231523).mutate();
            chatActivityEnterView.F4 = mutate5;
            m7c.x(this, mutate5, i2, f6cVar, mode);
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
            float min = Math.min(measuredHeight - y, cm.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = cm.O(19.0f);
            float[] fArr = this.h0;
            boolean K0 = chatActivityEnterView.K0(fArr);
            int[] iArr8 = this.f0;
            if (K0) {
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - cm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - cm.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * cm.U1(f3, O, f19);
            float U1 = cm.U1(f, f4, f19);
            float U12 = cm.U1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = cyb.B(k2, 0.09f, 1.0f, cm.U1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = cm.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = cm.U1(U1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float U13 = cm.U1(U12, f17, g);
            float min2 = Math.min(cm.U1((U1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (cm.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, U13 - f23, cos, U13 + f23);
            int f24 = lq2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.L0(j6c.Of), chatActivityEnterView.L0(j6c.Je));
            Paint paint3 = this.d0;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.H * 1.0f));
            this.c0.rewind();
            Path path = this.c0;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(U1, U12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(cm.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.c0;
                float f26 = U1 - f25;
                if (f26 <= 0.0f) {
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                    f7 = U1;
                    f8 = U12;
                } else {
                    double i2 = (Utilities.i(1.0f - (((f26 - f23) - f21) / (f23 + f21)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i2);
                    double radians2 = (float) Math.toRadians(i2);
                    float cos2 = (((float) Math.cos(radians2)) * f23) + f25;
                    float sin = U13 - (((float) Math.sin(radians2)) * f23);
                    f8 = U12;
                    float sin2 = (((float) Math.sin(radians2)) * f23) + U13;
                    double d = radians;
                    float cos3 = U1 - (((float) Math.cos(d)) * f21);
                    iArr3 = iArr7;
                    float sin3 = f8 - (((float) Math.sin(d)) * f21);
                    f7 = U1;
                    float sin4 = (((float) Math.sin(d)) * f21) + f8;
                    float f27 = (cos2 + cos3) / 2.0f;
                    float f28 = (U13 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f29 = f28 - max2;
                    iArr2 = iArr6;
                    path2.cubicTo(cm.U1(cos2, f27, 0.55f), cm.U1(sin, f29, 0.9f), cm.U1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(cm.U1(f27, cos3, 0.3f), f29, cm.U1(cos3, f27, 0.55f), cm.U1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(cm.U1(cos3, f27, 0.55f), cm.U1(sin4, f30, 0.9f), cm.U1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(cm.U1(f27, cos2, 0.3f), f30, cm.U1(cos2, f27, 0.55f), cm.U1(sin2, f30, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr2 = iArr6;
                iArr3 = iArr7;
                f7 = U1;
                f8 = U12;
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
                vl9 vl9Var = chatActivityEnterView.l1;
                vl9Var.T.set(rectF);
                vl9Var.U = -1.0f;
                vl9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.l1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                vl9 vl9Var2 = chatActivityEnterView.l1;
                vl9Var2.T.set(rectF2);
                vl9Var2.U = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                vl9Var2.invalidate();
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
                    centerX = cm.U1(centerX, f33, f13);
                    f32 = cm.U1(f32, f34, f13);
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
                vl9 vl9Var3 = chatActivityEnterView.l1;
                vl9Var3.T.set(rectF2);
                vl9Var3.U = f12;
                vl9Var3.invalidate();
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
            chatActivityEnterView.a1();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y4 = 0.0f;
            chatActivityEnterView.X4 = 0.0f;
            chatActivityEnterView.V4 = false;
            if (!z || !chatActivityEnterView.y7) {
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
            int i = j6c.Of;
            paint.setColor(chatActivityEnterView.L0(i));
            this.h.d.setColor(lq2.o(chatActivityEnterView.L0(i), 38));
            this.n.d.setColor(lq2.o(chatActivityEnterView.L0(i), 76));
            this.H = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r51) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > cm.M(140.0f)) {
                measuredWidth = cm.M(140.0f);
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
        public w2a M;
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
            if (cm.q.x <= cm.M(320.0f)) {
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
            textPaint.setTextSize(cm.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            le9.p(textPaint2, cm.M(15.0f));
            int i = j6c.Fl;
            float f3 = ChatActivityEnterView.j9;
            paint.setColor(ChatActivityEnterView.this.L0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(cm.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = on6.M0(2131744911, null);
            this.d = M0;
            String M02 = on6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = j6c.Yf;
            float f = ChatActivityEnterView.j9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int L0 = chatActivityEnterView.L0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(L0);
            int i2 = j6c.Xf;
            int L02 = chatActivityEnterView.L0(i2);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(L02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            w2a f0 = j6c.f0(cm.M(60.0f), 0, lq2.o(chatActivityEnterView.L0(i2), 26));
            this.M = f0;
            f0.setCallback(this);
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
            w2a w2aVar = this.M;
            if (w2aVar != null) {
                w2aVar.jumpToCurrentState();
            }
        }

        @Override
        public final void onDraw(Canvas canvas) {
            StaticLayout staticLayout;
            int L0;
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
                    int M3 = cm.M(16.0f) + staticLayout.getWidth();
                    if (cm.B(chatActivityEnterView.L0(j6c.X5)) < 0.5f && (lVar = chatActivityEnterView.G2) != null) {
                        L0 = lVar.s.getColor();
                    } else {
                        L0 = chatActivityEnterView.L0(j6c.Yf);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(L0);
                    boolean i3 = chatActivityEnterView.i3();
                    float alpha = Color.alpha(L0);
                    float f12 = this.n;
                    if (i3) {
                        f = Utilities.i(1.0f - (f12 / 0.4f), 1.0f, 0.0f);
                    } else {
                        f = 1.0f - f12;
                    }
                    textPaint.setAlpha((int) (alpha * f * this.r));
                    float f13 = this.s;
                    float f14 = this.n;
                    if (i3) {
                        f14 = Utilities.i((f14 - 0.4f) / 0.6f, 1.0f, 0.0f);
                    }
                    this.b.setAlpha((int) (f13 * f14));
                    int color = textPaint.getColor();
                    Paint paint2 = this.c;
                    paint2.setColor(color);
                    boolean z2 = this.O;
                    if (z2) {
                        this.w = cm.M(16.0f);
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
                            this.w = (-cm.M(6.0f)) * f2;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = cm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                    int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                    if (z) {
                        float primaryHorizontal = this.H.getPrimaryHorizontal(i4);
                        f3 = (M4 + primaryHorizontal) - measuredWidth;
                        f4 = primaryHorizontal;
                    } else {
                        f3 = 0.0f;
                        f4 = 0.0f;
                    }
                    float f15 = M4;
                    float f16 = this.w;
                    float f17 = this.n;
                    float M5 = (((((1.0f - f17) * f16) * this.r) + f15) - (f3 * f17)) + cm.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * cm.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        boolean i32 = chatActivityEnterView.i3();
                        float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                        if (i32) {
                            float min = Math.min(0.0f, translationX);
                            float M6 = cm.M(110.0f);
                            float f18 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                            float f19 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f18;
                            textPaint.setAlpha((int) (textPaint.getAlpha() * fr1.v(f18, cm.M(140.0f), 1.0f, 0.0f)));
                            paint2.setAlpha(textPaint.getAlpha());
                            f9 = f19;
                        } else {
                            f9 = translationX;
                        }
                        if (chatActivityEnterView.B8) {
                            paint = chatActivityEnterView.z8;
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
                        if (!i32) {
                            m12 m12Var = chatActivityEnterView.c1;
                            if (m12Var == null) {
                                leftProperty = 0.0f;
                            } else {
                                leftProperty = m12Var.getLeftProperty();
                            }
                            canvas2.clipRect(leftProperty + cm.M(f10), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        }
                        canvas2.save();
                        int i5 = (int) f6;
                        if (z2) {
                            f11 = 7.0f;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas2.translate((i5 - cm.M(f11)) + f9, f7);
                        canvas2.drawPath(this.y, paint2);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.translate(i5 + f9, ((getMeasuredHeight() - this.H.getHeight()) / 2.0f) + f7);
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
                        measuredHeight -= cm.M(12.0f) - f7;
                        M2 = i;
                    } else {
                        M2 = (f6 + f4) - (cm.M(f8) * this.n);
                    }
                    Rect rect = this.L;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.I.getWidth() + M2), (int) (this.I.getHeight() + measuredHeight));
                    rect.inset(-cm.M(f8), -cm.M(f8));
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
                    path.setLastPoint(cm.O(2.5f), f - cm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(cm.O(2.5f), cm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(cm.O(4.0f), f2 - cm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(cm.O(4.0f), cm.O(5.0f) + f2);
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
                        c12 c12Var = chatActivityEnterView.R3;
                        if (chatActivityEnterView.S) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        c12Var.w1(5, 0, i, chatActivityEnterView.y8, 0L, true);
                        gz1 gz1Var = chatActivityEnterView.N0;
                        chatActivityEnterView.y8 = 0L;
                        gz1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.R3.s0(0);
                        MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                    }
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.V3 = null;
                    chatActivityEnterView.W3 = null;
                    chatActivityEnterView.a2 = 0L;
                    chatActivityEnterView.x3 = false;
                    l47 d0 = l47.d0(chatActivityEnterView.U);
                    long j2 = chatActivityEnterView.I3;
                    zw1 zw1Var = chatActivityEnterView.H3;
                    if (zw1Var != null && zw1Var.A4) {
                        j = zw1Var.c();
                    }
                    d0.E1(j2, j, null);
                    chatActivityEnterView.E2(2, true);
                    chatActivityEnterView.P(true);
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

    public ChatActivityEnterView(Activity activity, l4b l4bVar, zw1 zw1Var, boolean z, f6c f6cVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        c12 c12Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        this.N = true;
        int i6 = ztc.w0;
        this.U = i6;
        this.V = k5.a(i6);
        this.a0 = 1;
        this.g0 = -1;
        this.g9 = 1;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.F0 = new HashMap();
        this.G0 = false;
        this.H0 = false;
        this.t1 = new ox1(this, (byte) 29);
        this.C1 = 1.0f;
        this.F1 = new SparseArray();
        this.Q1 = new Paint(1);
        this.T1 = new int[2];
        this.U1 = new int[2];
        this.Z1 = new vc(this, (byte) 19);
        this.n2 = 1.0f;
        this.X2 = -1;
        this.b3 = true;
        this.v3 = -1.0f;
        this.w3 = cm.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new iz1(this, (byte) 0);
        this.k4 = new ah0(this);
        this.l4 = new uz1(Integer.class, "translationY", (byte) 0);
        this.m4 = new Property(Float.class, "scale");
        this.n4 = new Property(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new ro((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new iz1(this, (byte) 3);
        this.Q4 = new uy1(this, (byte) 4);
        this.R4 = new uy1(this, (byte) 0);
        this.S4 = new uy1(this, (byte) 1);
        this.T4 = new uy1(this, (byte) 2);
        this.U4 = new uy1(this, (byte) 3);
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
        this.B5 = new jsf((byte) 15);
        this.c6 = new Paint(2);
        this.e6 = new ox1(this, (byte) 1);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new ox1(this, (byte) 6);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new ox1(this, (byte) 9);
        this.a7 = new iz1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.j7 = new mq2[1];
        this.n7 = new int[2];
        this.p7 = new TextPaint(1);
        this.q7 = new Paint(1);
        this.r7 = new Paint(1);
        this.s7 = new Paint(3);
        this.t7 = new Path();
        this.u7 = new Path();
        this.v7 = new RectF();
        this.x7 = -1L;
        this.E7 = 1.0f;
        this.O7 = new RectF();
        this.P7 = new RectF();
        this.Q7 = new RectF();
        this.R7 = new RectF();
        this.S7 = new RectF();
        this.T7 = new Paint(1);
        this.U7 = new int[2];
        this.V7 = new int[2];
        this.b8 = new Paint(3);
        this.c8 = new RectF();
        this.d8 = new RectF();
        this.e8 = new Rect();
        this.f8 = new Path();
        this.i8 = new Paint();
        this.j8 = new Rect();
        this.k8 = new RectF();
        this.q8 = new RectF();
        this.r8 = new RectF();
        this.s8 = new Paint(2);
        this.t8 = Float.NaN;
        this.u8 = new int[2];
        this.w8 = new RectF();
        this.h9 = 1;
        this.K8 = -1;
        Paint paint = new Paint(1);
        this.P8 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.Q8 = linearGradient;
        this.R8 = new Matrix();
        i83 i83Var = i83.h;
        this.S8 = new hn(this, 0L, 280L, i83Var);
        this.T8 = new hn(this, 0L, 280L, i83Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        i83 i83Var2 = fe2.V;
        this.W8 = new ef4(0, this, i83Var2, 250L);
        this.X8 = new fo0(1, this, i83Var2, 250L, false);
        this.Y8 = new fo0(2, this, i83Var, 320L, false);
        this.Z8 = new fo0(3, this, i83Var, 320L, false);
        this.d9 = new int[2];
        this.e9 = new int[2];
        this.N4 = f6cVar;
        this.O4 = z;
        if (z && !cm.E && (zw1Var == null || !zw1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a3 = z2;
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(L0(j6c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        v18.f(this.U).b(this, v18.n2);
        v18.f(this.U).b(this, v18.q2);
        v18.f(this.U).b(this, v18.r2);
        v18.f(this.U).b(this, v18.o2);
        v18.f(this.U).b(this, v18.Z5);
        v18.f(this.U).b(this, v18.p2);
        v18.f(this.U).b(this, v18.m2);
        v18.f(this.U).b(this, v18.s);
        v18.f(this.U).b(this, v18.t2);
        v18.f(this.U).b(this, v18.v2);
        v18.f(this.U).b(this, v18.g2);
        v18.f(this.U).b(this, v18.B0);
        v18.f(this.U).b(this, v18.K);
        v18.f(this.U).b(this, v18.p1);
        v18.f(this.U).b(this, v18.u2);
        v18.f(this.U).b(this, v18.U2);
        v18.f(this.U).b(this, v18.b3);
        v18.f(this.U).b(this, v18.k5);
        v18.f(this.U).b(this, v18.T3);
        v18.e().b(this, v18.n4);
        this.G3 = activity;
        this.H3 = zw1Var;
        if (zw1Var != null) {
            this.y3 = zw1Var.getClassGuid();
        }
        this.e2 = l4bVar;
        this.f2 = l4bVar;
        l4bVar.setDelegate(this);
        this.t3 = ep7.e1().getBoolean("send_by_enter", false);
        vy1 vy1Var = new vy1(this, activity, (byte) 0);
        this.r2 = vy1Var;
        vy1Var.setClipChildren(false);
        vy1Var.setClipToPadding(false);
        vy1Var.setPadding(0, cm.M(1.0f), 0, 0);
        addView(vy1Var, zdf.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        vy1 vy1Var2 = new vy1(this, activity, (byte) 1);
        this.q2 = vy1Var2;
        vy1Var2.setClipChildren(false);
        vy1Var.addView(vy1Var2, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        xy1 xy1Var = new xy1(this, activity);
        this.U0 = xy1Var;
        xy1Var.setContentDescription(on6.M0(2131754880, null));
        xy1Var.setFocusable(true);
        int M = cm.M(7.5f);
        xy1Var.setPadding(M, M, M, M);
        int i7 = j6c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(xy1Var, i7, f6cVar, mode);
        int i8 = j6c.c6;
        int L0 = L0(i8);
        int M2 = cm.M(1.0f);
        int M3 = cm.M(3.0f);
        xy1Var.setBackground(j6c.T(cm.M(19.0f), L0, M2, M3, M2, M3));
        xy1Var.setOnClickListener(new tx1(this, (byte) 3));
        vy1Var2.addView(xy1Var, zdf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        Q1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231797);
        m7c.s(imageView, i7, f6cVar, mode);
        int L02 = L0(i8);
        int M4 = cm.M(1.0f);
        int M5 = cm.M(3.0f);
        imageView.setBackground(j6c.T(cm.M(19.0f), L02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(on6.M0(2131754023, null));
        imageView.setOnClickListener(new wd1(this, f6cVar, (byte) 10));
        vy1Var2.addView(imageView, zdf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (zw1Var != null) {
                i3 = zw1Var.j4;
            } else {
                i3 = -1;
            }
            y6c y6cVar = new y6c((byte) 3, activity, this);
            this.h2 = y6cVar;
            y6cVar.setOrientation(0);
            y6cVar.setEnabled(false);
            y6cVar.setClipChildren(false);
            vy1Var2.addView(y6cVar, zdf.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                a83 a83Var = new a83(activity, 2131231518, i7);
                this.i0 = a83Var;
                imageView2.setImageDrawable(a83Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(on6.M0(i4, str));
                m7c.s(imageView2, i7, f6cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                w2a c0 = j6c.c0(L0(i8), 1, -1);
                i7c M6 = m7c.M(i8);
                imageView2.setBackground(c0);
                m7c.j(imageView2, c0, null, M6, f6cVar);
                if (this.Z2 && ((c12Var = this.R3) == null || !c12Var.N())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                y6cVar.addView(imageView2, zdf.o(44, 44));
                imageView2.setOnClickListener(new yy1(this, zw1Var, activity));
            }
            zy1 zy1Var = new zy1(this, activity, (byte) 0);
            this.j2 = zy1Var;
            zy1Var.setScaleType(scaleType);
            m7c.s(zy1Var, i7, f6cVar, PorterDuff.Mode.MULTIPLY);
            zy1Var.setImageResource(2131232200);
            w2a c02 = j6c.c0(L0(i8), 1, -1);
            i7c M7 = m7c.M(i8);
            zy1Var.setBackground(c02);
            m7c.j(zy1Var, c02, null, M7, f6cVar);
            vy1Var2.addView(zy1Var, zdf.e(44, 44, 85));
            i = 4;
            zy1Var.setOnClickListener(new tx1(this, (byte) 4));
            zy1Var.setContentDescription(on6.M0(2131754917, null));
            A2(1);
        } else {
            i = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        sc scVar = new sc(activity);
        this.k2 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView3, i7, f6cVar, mode2);
        w2a c03 = j6c.c0(L0(i8), 1, cm.M(16.0f));
        i7c M8 = m7c.M(i8);
        imageView3.setBackground(c03);
        m7c.j(imageView3, c03, null, M8, f6cVar);
        vy1Var.addView(imageView3, zdf.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(on6.M0(2131755003, null));
        nkf.a(imageView3);
        imageView3.setOnClickListener(new tx1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(2131231565);
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, i7, f6cVar, mode2);
        w2a c04 = j6c.c0(L0(i8), 1, cm.M(16.0f));
        i7c M9 = m7c.M(i8);
        imageView4.setBackground(c04);
        m7c.j(imageView4, c04, null, M9, f6cVar);
        vy1Var.addView(imageView4, zdf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(on6.M0(2131754018, null));
        nkf.a(imageView4);
        imageView4.setOnClickListener(new tx1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(2131232723);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        m7c.s(imageView5, j6c.Ql, f6cVar, mode);
        vy1Var.addView(imageView5, zdf.e(44, 44, 85));
        vy1 vy1Var3 = new vy1(this, activity, (byte) 2);
        this.s2 = vy1Var3;
        vy1Var3.setClipChildren(false);
        vy1Var3.setClipToPadding(false);
        vy1Var.addView(vy1Var3, zdf.e(100, 44, 85));
        a aVar = new a(this, activity, f6cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        vy1Var3.addView(aVar, zdf.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231515).mutate();
        this.E4 = mutate;
        m7c.x(this, mutate, i7, f6cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231523).mutate();
        this.F4 = mutate2;
        m7c.x(this, mutate2, i7, f6cVar, mode2);
        ez1 ez1Var = new ez1(this, activity);
        this.f1 = ez1Var;
        ez1Var.setImportantForAccessibility(2);
        int M10 = cm.M(10.0f);
        ez1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(ez1Var, zdf.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? fn2Var = new fn2();
        this.H2 = fn2Var;
        imageView6.setImageDrawable(fn2Var);
        imageView6.setContentDescription(on6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        w2a c05 = j6c.c0(L0(i8), 1, -1);
        i7c M11 = m7c.M(i8);
        imageView6.setBackground(c05);
        m7c.j(imageView6, c05, null, M11, f6cVar);
        vy1Var3.addView(imageView6, zdf.e(44, 44, 85));
        imageView6.setOnClickListener(new tx1(this, (byte) 11));
        if (d()) {
            i2 = 2131231520;
        } else {
            i2 = 2131232724;
        }
        gz1 gz1Var = new gz1(this, activity, i2, f6cVar);
        this.N0 = gz1Var;
        gz1Var.setVisibility(i);
        gz1Var.setContentDescription(on6.M0(2131745238, null));
        gz1Var.setSoundEffectsEnabled(false);
        gz1Var.setScaleX(0.1f);
        gz1Var.setScaleY(0.1f);
        gz1Var.setAlpha(0.0f);
        vy1Var3.addView(gz1Var, zdf.e(100, 44, 85));
        gz1Var.setOnClickListener(new tx1(this, (byte) 12));
        gz1Var.setOnLongClickListener(new ly1(this, (byte) 0));
        if (cm.D1()) {
            vy1Var3.setOnLongClickListener(new ly1(this, (byte) 0));
        }
        jla jlaVar = new jla(activity, f6cVar);
        this.M0 = jlaVar;
        jlaVar.setVisibility(i);
        jlaVar.setOnClickListener(new tx1(this, (byte) 17));
        vy1Var3.addView(jlaVar, zdf.e(44, 44, 85));
        k12 k12Var = new k12(activity);
        t3b t3bVar = (t3b) k12Var.c;
        this.J0 = k12Var;
        t3bVar.setTextSize(16);
        k12Var.invalidate();
        k12Var.setVisibility(i);
        k12Var.setSoundEffectsEnabled(false);
        k12Var.setScaleX(0.1f);
        k12Var.setScaleY(0.1f);
        k12Var.setAlpha(0.0f);
        k12Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        t3bVar.setGravity(21);
        k12Var.invalidate();
        t3bVar.setTextColor(L0(i7));
        k12Var.invalidate();
        vy1Var3.addView(k12Var, zdf.e(74, 44, 85));
        k12Var.setOnClickListener(new tx1(this, (byte) 20));
        k12Var.setOnLongClickListener(new ly1(this, (byte) 1));
        SharedPreferences d1 = ep7.d1();
        this.p3 = d1.getInt("kbd_height", cm.M(200.0f));
        this.q3 = d1.getInt("kbd_height_land3", cm.M(200.0f));
        Z1(false, false);
        P(false);
        J();
        c0();
    }

    public static boolean N(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.N(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static void V1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static ValueAnimator c3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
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
                float f8 = ChatActivityEnterView.j9;
                float d = kzc.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float d3(View view) {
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

    public ug7 getThreadMessage() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.p4;
        }
        return null;
    }

    public int getThreadMessageId() {
        ug7 ug7Var;
        zw1 zw1Var = this.H3;
        if (zw1Var != null && (ug7Var = zw1Var.p4) != null) {
            return ug7Var.f1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.A4) {
            return this.I3 + "_" + zw1Var.c();
        }
        return String.valueOf(this.I3);
    }

    public static int o3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float p3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int q3(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static CharSequence r(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        cn cnVar;
        Collections.sort(arrayList, l47.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hw4.a(charSequence, false));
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
                            grc grcVar = new grc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(grcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            grc grcVar2 = new grc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(grcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            b5c b5cVar = new b5c(obj2, 0);
                            int i7 = messageEntity.offset;
                            l47.f(b5cVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                b5c b5cVar2 = new b5c(obj3, 0);
                                int i8 = messageEntity.offset;
                                l47.f(b5cVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                b5c b5cVar3 = new b5c(obj4, 0);
                                int i10 = messageEntity.offset;
                                l47.f(b5cVar3, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                b5c b5cVar4 = new b5c(obj5, 0);
                                int i11 = messageEntity.offset;
                                l47.f(b5cVar4, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                b5c b5cVar5 = new b5c(obj6, 0);
                                int i12 = messageEntity.offset;
                                l47.f(b5cVar5, i12, messageEntity.length + i12, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                frc frcVar = new frc(messageEntity.url, null);
                                int i13 = messageEntity.offset;
                                spannableStringBuilder.setSpan(frcVar, i13, messageEntity.length + i13, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i14 = messageEntity.offset;
                                obj7.b = i14;
                                obj7.c = i14 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i15 = messageEntity.offset;
                                hw4 hw4Var = new hw4(spannableStringBuilder.subSequence(i15, messageEntity.length + i15).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i16 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hw4Var, i16, messageEntity.length + i16, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                b5c b5cVar6 = new b5c(obj8, 0);
                                int i17 = messageEntity.offset;
                                l47.f(b5cVar6, i17, messageEntity.length + i17, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    cnVar = new cn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    cnVar = new cn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i18 = messageEntity.offset;
                                spannableStringBuilder.setSpan(cnVar, i18, messageEntity.length + i18, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        if (arrayList != null) {
            TreeSet treeSet = new TreeSet();
            HashMap hashMap = new HashMap();
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) arrayList.get(i19);
                if (messageEntity2.offset + messageEntity2.length <= spannableStringBuilder.length()) {
                    int i20 = messageEntity2.offset;
                    int i21 = messageEntity2.length + i20;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBlockquote) {
                        treeSet.add(Integer.valueOf(i20));
                        treeSet.add(Integer.valueOf(i21));
                        Integer valueOf = Integer.valueOf(i20);
                        if (hashMap.containsKey(Integer.valueOf(i20))) {
                            i = ((Integer) hashMap.get(Integer.valueOf(i20))).intValue();
                        } else {
                            i = 0;
                        }
                        if (messageEntity2.collapsed) {
                            i2 = 16;
                        } else {
                            i2 = 1;
                        }
                        hashMap.put(valueOf, Integer.valueOf(i | i2));
                        Integer valueOf2 = Integer.valueOf(i21);
                        if (hashMap.containsKey(Integer.valueOf(i21))) {
                            i3 = ((Integer) hashMap.get(Integer.valueOf(i21))).intValue();
                        } else {
                            i3 = 0;
                        }
                        hashMap.put(valueOf2, Integer.valueOf(i3 | 2));
                    }
                }
            }
            Iterator it = treeSet.iterator();
            int i22 = 0;
            int i23 = 0;
            boolean z4 = false;
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                int intValue2 = ((Integer) hashMap.get(num)).intValue();
                if (i22 != intValue) {
                    int i24 = intValue - 1;
                    z2 = z3;
                    int i25 = (i24 >= 0 && i24 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i24) == '\n') ? intValue - 1 : intValue;
                    if (i23 > 0) {
                        rh9.e(spannableStringBuilder, i22, i25, z4);
                    }
                    i22 = intValue + 1;
                    if (i22 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(intValue) != '\n') {
                        i22 = intValue;
                    }
                } else {
                    z2 = z3;
                }
                if ((intValue2 & 2) != 0) {
                    i23--;
                }
                if ((intValue2 & 1) != 0 || (intValue2 & 16) != 0) {
                    i23++;
                    if ((intValue2 & 16) != 0) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                }
                z3 = z2;
            }
            z = z3;
            if (i22 < spannableStringBuilder.length() && i23 > 0) {
                rh9.e(spannableStringBuilder, i22, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = m14.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                        int i26 = messageEntity3.offset;
                        StringBuilder sb = new StringBuilder();
                        sb.append("```");
                        String str = messageEntity3.language;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        sb.append("\n");
                        spannableStringBuilder2.insert(i26, (CharSequence) sb.toString());
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, z);
            }
        }
        return m;
    }

    public static float s3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return cyb.B(i, 2.0f, 3.0f, i * i);
    }

    public void setHintGlass(pr5 pr5Var) {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            pr5Var.l(zw1Var.O, null);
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
        k12 k12Var = this.J0;
        k12Var.setVisibility(i);
        if (z) {
            if (k12Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = cm.M(f);
        } else {
            i2 = 0;
        }
        yz1 yz1Var = this.I0;
        if (yz1Var != null && yz1Var.getPaddingRight() != i2) {
            this.I0.setPadding(0, cm.M(9.0f), i2, cm.M(10.0f));
        }
    }

    public static float t3(float f, float f2, float f3, float f4, float f5, float f6) {
        return cyb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final boolean A() {
        dr0 dr0Var = this.p0;
        if (dr0Var != null && dr0Var.w) {
            return true;
        }
        return false;
    }

    public final void A0(android.graphics.Canvas r20, defpackage.jz1 r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.A0(android.graphics.Canvas, jz1):void");
    }

    public final void A1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.I0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                m14.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void A2(int i) {
        ImageView imageView;
        hz1 hz1Var;
        int M;
        hz1 hz1Var2;
        zy1 zy1Var;
        ns3 ns3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.l7 = i;
        if (this.I0 != null) {
            ug7 ug7Var = this.R2;
            if (ug7Var == null || ug7Var.w5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                gz1 gz1Var = this.N0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.f9) {
                    if (!this.p5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, gz1Var.l() - cm.M(44.0f)) + cm.M(f);
                } else if ((i != 1 && i != 2) || (this.o1 && (ns3Var = this.m1) != null && ns3Var.r())) {
                    hz1 hz1Var3 = this.B2;
                    if (hz1Var3 != null && hz1Var3.getTag() != null) {
                        layoutParams.rightMargin = cm.M(50.0f);
                    } else {
                        layoutParams.rightMargin = cm.M(2.0f);
                    }
                } else {
                    zy1 zy1Var2 = this.p2;
                    if (zy1Var2 != null && zy1Var2.getVisibility() == 0 && (hz1Var2 = this.B2) != null && hz1Var2.getVisibility() == 0 && (zy1Var = this.j2) != null && zy1Var.getVisibility() == 0) {
                        M = cm.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        zy1 zy1Var3 = this.p2;
                        if ((zy1Var3 != null && zy1Var3.getVisibility() == 0) || (((imageView = this.A2) != null && imageView.getVisibility() == 0) || ((hz1Var = this.B2) != null && hz1Var.getTag() != null))) {
                            M = cm.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = cm.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = cm.M(48.0f) + M;
                    }
                }
                if (k0() && this.x3) {
                    yz1 yz1Var = this.I0;
                    if (yz1Var == null) {
                        view = null;
                    } else {
                        view = (View) yz1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.d1) != null && aVar.getWidth() != 0) {
                        vy1 vy1Var = this.s2;
                        if (vy1Var != null && vy1Var.getWidth() > 0 && view.getParent() == vy1Var.getParent() && aVar.getParent() == vy1Var) {
                            M2 = Math.max(cm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + vy1Var.getLeft())) - cm.O(41.0f)) - cm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(cm.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - cm.O(41.0f)) - cm.M(8.0f))));
                        } else {
                            M2 = cm.M(28.0f);
                        }
                    } else {
                        M2 = cm.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, gz1Var.l() - cm.M(44.0f)));
                gz1 gz1Var2 = this.x2;
                if (gz1Var2 != null && gz1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cm.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                vy1 vy1Var2 = this.i1;
                if (vy1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vy1Var2.getLayoutParams();
                    if (this.R2 == null) {
                        i3 = y40.d(44.0f, gz1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean B() {
        x02 C = C();
        if (!TextUtils.equals(C.a, this.U2.a) || !l47.M(this.U2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final void B0(boolean z) {
        zy1 zy1Var = this.j2;
        if (zy1Var != null) {
            zy1Var.invalidate();
        }
        y6c y6cVar = this.h2;
        if (y6cVar != null && !this.Q2 && !this.x3 && !l3() && this.T3 == null) {
            yz1 yz1Var = this.I0;
            if (yz1Var == null || yz1Var.length() <= 0) {
                this.N8 = 0L;
                if (z) {
                    this.I = 0.0f;
                    t2();
                }
                z1();
                this.y = 0.0f;
                this.O8 = cm.M(8.0f);
                t2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cm.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new qx1(this, (byte) 18));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(y6cVar, this.R4, 1.0f), ofFloat, z());
                if (zy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    if (z || zy1Var.getAlpha() < 0.05f) {
                        this.n2 = 0.0f;
                        zy1Var.setAlpha(0.0f);
                        zy1Var.setScaleX(0.88f);
                        zy1Var.setScaleY(0.88f);
                    }
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(zy1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(zy1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zy1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(i83.h);
                animatorSet.start();
            }
        }
    }

    public final void B1() {
        c2(false, true, false, true);
        k2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        ez1 ez1Var = this.f1;
        if (ez1Var != null) {
            ez1Var.setVisibility(0);
        }
        this.c3 = true;
        a1();
        F();
        S0();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void B2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B2(boolean):void");
    }

    public final x02 C() {
        CharSequence textToUse;
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            textToUse = "";
        } else {
            textToUse = yz1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {cm.p1(textToUse)};
        ArrayList Y = l47.d0(this.U).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Y.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Y.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        ?? obj = new Object();
        obj.a = charSequence.toString();
        obj.b = Y;
        return obj;
    }

    public final l02 C0(ug7 ug7Var, boolean z) {
        CharSequence textToUse;
        ?? ug7Var2 = new ug7(ug7Var.K1, ug7Var.k, true, true);
        if (z) {
            yz1 yz1Var = this.I0;
            if (yz1Var == null) {
                textToUse = "";
            } else {
                textToUse = yz1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = l47.d0(this.U).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            ug7.b(spannableStringBuilder, Y, true, true, false, true, 0);
            ug7Var2.z = ug7.H5(m14.m(spannableStringBuilder, j6c.i2.getFontMetricsInt(), false, null, 0), Y, j6c.i2.getFontMetricsInt(), false);
        }
        return ug7Var2;
    }

    public final void C1() {
        if (this.M1 || this.V1 != null) {
            cm.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            b9d b9dVar = this.V1;
            if (b9dVar != null) {
                if (b9dVar.c.hasFocus()) {
                    cm.w1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            X1(false);
            v(0.0f);
            vl9 vl9Var = this.l1;
            if (vl9Var != null) {
                vl9Var.setVisibility(8);
            }
            ei9 ei9Var = this.k1;
            if (ei9Var != null) {
                ei9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.c9);
            }
            gz1 gz1Var = this.N0;
            if (gz1Var != null) {
                cm.r(this.e6);
                gz1Var.setIconDimmed(false);
            }
        }
    }

    public final void C2() {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setTranslationX(this.L + this.K);
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        int i;
        fo0 fo0Var = this.X8;
        ef4 ef4Var = this.W8;
        if (z) {
            if (ef4Var.h) {
                f = ef4Var.g;
            } else {
                f = ef4Var.f;
            }
            f2 = fo0Var.f ? 1.0f : 0.0f;
        } else {
            f = ef4Var.f;
            f2 = fo0Var.e;
        }
        View view = this.y2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final void D0() {
        if (this.B6 == null && this.I0 != null) {
            et3 et3Var = new et3(this.I0);
            this.B6 = et3Var;
            et3Var.C = true;
            et3Var.D = true;
            et3Var.F = 0.0f;
            et3Var.E = cm.M(5.0f);
            dd2 H0 = H0();
            if (H0 != null) {
                if (this.N6 == null) {
                    this.N6 = new rs3();
                }
                if (H0.n == null) {
                    H0.n = new g21(this, H0, (byte) 20);
                }
            }
            int max = Math.max(this.I0.getWidth(), cm.q.x);
            et3 et3Var2 = this.B6;
            int M = cm.M(160.0f);
            et3Var2.getClass();
            edb edbVar = et3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (cm.M(4.0f) + max) * M;
                int[] iArr = et3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        et3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(cm.M(24.0f), cm.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = et3Var2.w;
                    int i2 = et3Var2.x;
                    et3Var2.w = 0;
                    et3Var2.x = createBitmap.getHeight();
                    int f = et3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = et3Var2.i;
                        int i4 = i3 * 3;
                        edbVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    edbVar.b(canvas, 1.0f);
                    edbVar.a();
                    et3Var2.k = 0;
                    et3Var2.w = i;
                    et3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void D1() {
        long j;
        int i;
        if (this.y7 && this.z7) {
            e3();
            this.p8 = SystemClock.uptimeMillis();
        }
        a3(true);
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            c12 c12Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            c12Var.w1(2, 0, i, this.y8, 0L, true);
            this.y8 = 0L;
            this.N0.setEffect(0L);
        } else {
            ug7 ug7Var = MediaController.x().y0;
            if (ug7Var != null && ug7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (g31.a) {
                le9.s(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        l47 d0 = l47.d0(this.U);
        long j2 = this.I3;
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.A4) {
            j = zw1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        R0(false);
        P(true);
    }

    public final void D2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        s02 s02Var;
        this.E0 = false;
        boolean z7 = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!dg2.v(chat) && (!dg2.s(chat) || !this.W2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.e1 = z5;
            this.b = dg2.t(chat);
            boolean q = dg2.q(chat);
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
            y2();
            if (!this.E0 && (s02Var = this.Y0) != null) {
                s02Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = dg2.s(chat);
            this.C0 = dg2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            if (chat != null) {
                if (!dg2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.n1 = z;
            if (chat != null && dg2.s(chat) && this.W2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r1 = z2;
        }
        if (this.n1 && this.D0 && !this.f9 && w4f.a(getContext())) {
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
        m0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.j(this.t1);
            if (!ct3.h()) {
                ct3.k();
            }
        }
        if (this.e1) {
            f2 = 0.5f;
        }
        a aVar = this.d1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.e1) {
            i = L0(j6c.Fl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ez1 ez1Var = this.f1;
        ez1Var.setColorFilter(porterDuffColorFilter);
        ez1Var.invalidate();
        z2(false);
        boolean z8 = this.g1;
        if (!this.B0 && z8) {
            z8 = false;
        }
        if (this.o1 && this.r1) {
            z8 = ep7.e1().getBoolean("currentModeVideo", false);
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
        Z1(z7, false);
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.e(k0());
        }
        ez1Var.invalidate();
    }

    public final boolean E() {
        yz1 yz1Var;
        Editable text;
        zw1 zw1Var = this.H3;
        if (zw1Var != null && !zw1Var.B() && !this.n6) {
            ns3 ns3Var = this.m1;
            if (ns3Var == null || !ns3Var.q()) {
                if (this.v2) {
                    if (this.w2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.T3 == null && (yz1Var = this.I0) != null && (text = yz1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final ns3 E0() {
        ns3 ns3Var = this.m1;
        if (ns3Var == null) {
            ns3 ns3Var2 = new ns3(getContext(), new e(this));
            this.m1 = ns3Var2;
            return ns3Var2;
        }
        return ns3Var;
    }

    public final void E1(TL_iv.RichMessage richMessage) {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            l47.d0(this.U).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public void E2(int i, boolean z) {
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
        p12 p12Var;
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
        int i10;
        char c4;
        long j6;
        long j7;
        m12 m12Var;
        m12 m12Var2;
        int i11;
        boolean z5;
        float f4;
        p12 p12Var2;
        float f5;
        float f6;
        float f7;
        ?? r143;
        int i12;
        long j8;
        long j10;
        float f8;
        float f9;
        p12 p12Var3;
        float f10;
        int i13;
        char c5;
        char c6;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        int i14;
        boolean z6;
        long j11;
        long j12;
        long j13;
        p12 p12Var4;
        float f11;
        p12 p12Var5;
        int i15;
        ?? r5;
        int i16;
        ?? r8;
        float f12;
        float f13;
        int i17;
        long j14;
        p12 p12Var6 = p12.a;
        p12 p12Var7 = p12.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            b3();
        }
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i == 0 && this.y7 && this.z7) {
                N2(false);
                i3 = 4;
                i4 = 1;
                i2 = 2;
                r14 = 0;
                T2(0.0f, 0L, 160L);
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
                    if (this.y7) {
                        T2(0.0f, 640L, 120L);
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
            a3(z);
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        m3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            cm.r(runnable);
            this.j0 = null;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.Q = r14;
        }
        boolean z9 = this.x3;
        Property property = View.TRANSLATION_X;
        float f14 = 0.5f;
        Property property2 = View.ALPHA;
        Property property3 = View.SCALE_X;
        Property property4 = View.SCALE_Y;
        if (z9) {
            if (this.o3 == i4) {
                this.m7 = i;
                return;
            }
            if (this.m7 == 3) {
                r5 = i4;
            } else {
                r5 = r14;
            }
            if (r5 == false) {
                this.S = r14;
                this.o7 = r14;
                l lVar = this.G2;
                if (lVar != null) {
                    lVar.H.f(i4, r14, r14);
                }
                l47 d0 = l47.d0(this.U);
                long j15 = this.I3;
                zw1 zw1Var = this.H3;
                if (zw1Var != null && zw1Var.A4) {
                    j14 = zw1Var.c();
                } else {
                    j14 = 0;
                }
                d0.h2(j15, j14, this.S);
                this.a2 = 0L;
            }
            d0();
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
                pj4.f(e);
            }
            cm.g2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.s0(r14);
            }
            AnimatorSet animatorSet = this.l3;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.m3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            g0();
            ?? r03 = this.h1;
            if (r03 != 0) {
                r03.setVisibility(r14);
            }
            f0();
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
            i12 i12Var = this.d2;
            if (i12Var != null) {
                i12Var.d();
                this.d2.i();
                this.d2.setScaleX(0.0f);
                this.d2.setScaleY(0.0f);
                this.d2.e = i4;
            }
            this.l3 = new AnimatorSet();
            m12 m12Var3 = this.c1;
            if (k0()) {
                i16 = i3;
            } else {
                i16 = r14;
            }
            m12Var3.setVisibility(i16);
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                if (k0()) {
                    i17 = i3;
                } else {
                    i17 = r14;
                }
                slideTextView.setVisibility(i17);
            }
            i12 i12Var2 = this.d2;
            if (i12Var2 != null) {
                i12Var2.e(k0());
            }
            this.c1.setTranslationX(cm.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.m7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(cm.M(20.0f));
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
            if (this.m7 == 3) {
                r8 = i4;
            } else {
                r8 = r14;
            }
            r06.h(r8);
            this.c3 = r14;
            a1();
            AnimatorSet animatorSet3 = new AnimatorSet();
            xy1 xy1Var = this.U0;
            uy1 uy1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xy1Var, uy1Var, fArr);
            xy1 xy1Var2 = this.U0;
            uy1 uy1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xy1Var2, uy1Var2, fArr2);
            i12 i12Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i12Var3, property4, fArr3);
            i12 i12Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(i12Var4, property3, fArr4);
            m12 m12Var4 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(m12Var4, property, fArr5);
            m12 m12Var5 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(m12Var5, property2, fArr6);
            Animator[] animatorArr = new Animator[6];
            animatorArr[z10 ? 1 : 0] = ofFloat;
            animatorArr[i4] = ofFloat2;
            animatorArr[i2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[i3] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorSet3.playTogether(animatorArr);
            SlideTextView slideTextView3 = this.c2;
            float[] fArr7 = new float[i4];
            fArr7[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(slideTextView3, property, fArr7);
            Animator[] animatorArr2 = new Animator[i4];
            animatorArr2[z10 ? 1 : 0] = ofFloat7;
            animatorSet3.playTogether(animatorArr2);
            SlideTextView slideTextView4 = this.c2;
            float[] fArr8 = new float[i4];
            fArr8[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(slideTextView4, property2, fArr8);
            Animator[] animatorArr3 = new Animator[i4];
            animatorArr3[z10 ? 1 : 0] = ofFloat8;
            animatorSet3.playTogether(animatorArr3);
            l lVar2 = this.G2;
            if (lVar2 != null) {
                float[] fArr9 = new float[i4];
                fArr9[z10 ? 1 : 0] = 1.0f;
                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lVar2, property2, fArr9);
                Animator[] animatorArr4 = new Animator[i4];
                animatorArr4[z10 ? 1 : 0] = ofFloat9;
                animatorSet3.playTogether(animatorArr4);
            }
            if (this.f1 != null) {
                a aVar = this.d1;
                float[] fArr10 = new float[i4];
                f12 = 0.0f;
                fArr10[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(aVar, property2, fArr10);
                Animator[] animatorArr5 = new Animator[i4];
                animatorArr5[z10 ? 1 : 0] = ofFloat10;
                animatorSet3.playTogether(animatorArr5);
            } else {
                f12 = 0.0f;
            }
            dr0 dr0Var = this.p0;
            if (dr0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f12;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(dr0Var, property4, fArr11);
                dr0 dr0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f12;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(dr0Var2, property3, fArr12);
                dr0 dr0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f12;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(dr0Var3, property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            yz1 yz1Var = this.I0;
            if (k0()) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = f13;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(yz1Var, property2, fArr14);
            vy1 vy1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(vy1Var, property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!k0()) {
                yz1 yz1Var2 = this.I0;
                uy1 uy1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = cm.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(yz1Var2, uy1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                vl9 vl9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(vl9Var, property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                ei9 ei9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(ei9Var, property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                ei9 ei9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(ei9Var2, property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                ei9 ei9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(ei9Var3, property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean i32 = i3();
                jz1 jz1Var = this.j1;
                if (i32) {
                    jz1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(i83.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(jz1Var, property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator o = o(cm.M(30.0f));
                hz1 hz1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(hz1Var, property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = o;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                uy1 uy1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = cm.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(y6cVar, uy1Var4, fArr23);
                y6c y6cVar2 = this.h2;
                uy1 uy1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(y6cVar2, uy1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                zy1 zy1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(zy1Var, property2, fArr25);
                zy1 zy1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(zy1Var2, property3, fArr26);
                zy1 zy1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(zy1Var3, property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            e22 e22Var = this.V8;
            if (e22Var != null) {
                e22Var.e(z10 ? 1 : 0, z10, i4);
            }
            if (r5 != false && i3()) {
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
                    pj4.f(e2);
                }
            }
            cm.N3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.m7 = i;
                return;
            }
            this.V.b().P4(this.I3, getThreadMessageId());
            this.o3 = false;
            s02 s02Var = this.Y0;
            if (s02Var != null) {
                s02Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                ez1 ez1Var = this.f1;
                if (ez1Var != null) {
                    ez1Var.setScaleX(1.0f);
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
            yz1 yz1Var3 = this.I0;
            if (yz1Var3 != null) {
                yz1Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (!z2 && i != i3) {
                long j16 = 490;
                if (i == 3) {
                    d0();
                    f0();
                    s(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        vl9 vl9Var2 = this.l1;
                        if (vl9Var2 != null) {
                            vl9Var2.setVisibility(8);
                        }
                        vy1 vy1Var2 = this.i1;
                        if (vy1Var2 != null) {
                            vy1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        ei9 ei9Var4 = this.k1;
                        if (ei9Var4 != null) {
                            ei9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f10 = 1.0f;
                    } else {
                        jz1 jz1Var2 = this.j1;
                        if (jz1Var2 != null) {
                            jz1Var2.setVisibility(8);
                            a1();
                        }
                        vy1 vy1Var3 = this.i1;
                        if (vy1Var3 != null) {
                            i13 = 0;
                            vy1Var3.setVisibility(0);
                            f10 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f10 = 1.0f;
                            i13 = 0;
                        }
                        vl9 vl9Var3 = this.l1;
                        if (vl9Var3 != null) {
                            vl9Var3.setVisibility(i13);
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
                    ei9 ei9Var5 = this.k1;
                    if (ei9Var5 != null) {
                        ei9Var5.setAlpha(0.0f);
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
                            i15 = y40.d(44.0f, this.N0.l(), 0);
                        } else {
                            i15 = 0;
                        }
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(measuredWidth - i15, cm.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = cm.M(7.0f);
                        layoutParams2.rightMargin = cm.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    } else {
                        c5 = '\t';
                        c6 = 7;
                        this.j1.setVisibility(0);
                        viewGroup = null;
                        layoutParams = null;
                    }
                    a1();
                    AnimatorSet animatorSet9 = new AnimatorSet();
                    if (!z) {
                        g0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f15 = this.g5;
                            if (f15 != 0.0f && this.l1 != null) {
                                float interpolation = i83.j.getInterpolation(Math.max(0.0f, ((f15 - 0.38f) - 0.25f) / 0.37f));
                                vl9 vl9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                vl9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-cm.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        ez1 ez1Var2 = this.f1;
                        if (ez1Var2 != null) {
                            if (this.g1) {
                                p12Var5 = p12Var7;
                            } else {
                                p12Var5 = p12Var6;
                            }
                            ez1Var2.j(p12Var5, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        dr0 dr0Var4 = this.p0;
                        if (dr0Var4 != null) {
                            dr0Var4.setAlpha(0.0f);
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
                        y2();
                        a1();
                    } else {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat28 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat28.addUpdateListener(new qx1(this, (byte) 15));
                        ofFloat28.addListener(new i(this));
                        if (!this.g1) {
                            if (this.M1) {
                                j16 = 560;
                            } else {
                                j16 = 580;
                            }
                        }
                        ofFloat28.setDuration(j16);
                        if (this.M1 && !this.g1) {
                            ofFloat28.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet10 = new AnimatorSet();
                        i12 i12Var5 = this.d2;
                        float[] fArr30 = new float[i4];
                        fArr30[0] = 0.0f;
                        ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(i12Var5, property4, fArr30);
                        i12 i12Var6 = this.d2;
                        float[] fArr31 = new float[i4];
                        fArr31[0] = 0.0f;
                        ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(i12Var6, property3, fArr31);
                        m12 m12Var6 = this.c1;
                        float[] fArr32 = new float[i4];
                        fArr32[0] = 0.0f;
                        ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(m12Var6, property2, fArr32);
                        ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(this.c1, property, -cm.M(20.0f));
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
                            if (i3() && this.g1) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f11);
                            this.k1.setScaleY(f11);
                        }
                        if (this.f1 != null) {
                            i14 = 1;
                            animatorSet10.playTogether(ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.d1, property3, 1.0f), ObjectAnimator.ofFloat(this.d1, property4, 1.0f));
                            ez1 ez1Var3 = this.f1;
                            if (this.g1) {
                                p12Var4 = p12Var7;
                            } else {
                                p12Var4 = p12Var6;
                            }
                            ez1Var3.j(p12Var4, true);
                        } else {
                            i14 = 1;
                        }
                        dr0 dr0Var5 = this.p0;
                        if (dr0Var5 != null) {
                            float[] fArr33 = new float[i14];
                            fArr33[0] = 0.0f;
                            ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(dr0Var5, property2, fArr33);
                            dr0 dr0Var6 = this.p0;
                            float[] fArr34 = new float[i14];
                            fArr34[0] = 0.0f;
                            ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(dr0Var6, property3, fArr34);
                            dr0 dr0Var7 = this.p0;
                            float[] fArr35 = new float[i14];
                            fArr35[0] = 0.0f;
                            ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(dr0Var7, property4, fArr35);
                            Animator[] animatorArr20 = new Animator[3];
                            animatorArr20[0] = ofFloat40;
                            animatorArr20[i14] = ofFloat41;
                            animatorArr20[2] = ofFloat42;
                            animatorSet10.playTogether(animatorArr20);
                        }
                        animatorSet10.addListener(new ty1(this, (byte) 11));
                        if (this.M1 && !this.g1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        long j17 = 120;
                        if (z6) {
                            j11 = 120;
                        } else {
                            j11 = 150;
                        }
                        animatorSet10.setDuration(j11);
                        if (z6) {
                            j12 = 0;
                        } else {
                            j12 = 150;
                        }
                        animatorSet10.setStartDelay(j12);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet9.playTogether(ObjectAnimator.ofFloat(this.j1, property2, 1.0f));
                            if (i3()) {
                                j13 = 220;
                            } else {
                                j13 = 150;
                            }
                            animatorSet9.setDuration(j13);
                            if (!i3()) {
                                j17 = 430;
                            }
                            animatorSet9.setStartDelay(j17);
                        }
                        this.l3.playTogether(animatorSet10, ofFloat28, animatorSet9);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    }
                } else if (i != 2 && i != 5) {
                    ez1 ez1Var4 = this.f1;
                    if (ez1Var4 != null) {
                        ez1Var4.setVisibility(0);
                    }
                    AnimatorSet animatorSet11 = new AnimatorSet();
                    ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                    xy1 xy1Var3 = this.U0;
                    uy1 uy1Var6 = this.S4;
                    if (!this.E0) {
                        f14 = 1.0f;
                    }
                    animatorSet11.playTogether(ofFloat43, ObjectAnimator.ofFloat(xy1Var3, uy1Var6, f14), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f));
                    l lVar4 = this.G2;
                    if (lVar4 != null) {
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(lVar4, property2, 0.0f));
                        this.G2.h();
                    }
                    dr0 dr0Var8 = this.p0;
                    if (dr0Var8 != null) {
                        f7 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(dr0Var8, property4, 1.0f), ObjectAnimator.ofFloat(this.p0, property3, 1.0f), ObjectAnimator.ofFloat(this.p0, property2, 1.0f));
                    } else {
                        f7 = 1.0f;
                    }
                    ez1 ez1Var5 = this.f1;
                    if (ez1Var5 != null) {
                        ez1Var5.setScaleX(f7);
                        this.f1.setScaleY(f7);
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f7));
                        ez1 ez1Var6 = this.f1;
                        if (this.g1) {
                            p12Var3 = p12Var7;
                        } else {
                            p12Var3 = p12Var6;
                        }
                        ez1Var6.j(p12Var3, true);
                    }
                    if (this.h2 != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        z1();
                        y6c y6cVar3 = this.h2;
                        uy1 uy1Var7 = this.R4;
                        if (!l3() && !this.X6) {
                            f9 = 1.0f;
                        } else {
                            f9 = 0.0f;
                        }
                        i12 = 1;
                        r143 = 0;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(y6cVar3, uy1Var7, f9), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet11.playTogether(z());
                        zy1 zy1Var4 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet11.playTogether(ObjectAnimator.ofFloat(zy1Var4, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                    } else {
                        r143 = 0;
                        i12 = 1;
                    }
                    ?? r3 = this.V8;
                    if (r3 != 0) {
                        r3.e(r143, r143, i12);
                    }
                    hz1 hz1Var2 = this.B2;
                    if (hz1Var2 != null) {
                        if (this.X6) {
                            f8 = 0.0f;
                        } else {
                            f8 = 1.0f;
                        }
                        float[] fArr36 = new float[i12];
                        fArr36[r143] = f8;
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(hz1Var2, property2, fArr36);
                        ValueAnimator o2 = o(0.0f);
                        Animator[] animatorArr21 = new Animator[2];
                        animatorArr21[r143] = ofFloat44;
                        animatorArr21[i12] = o2;
                        animatorSet11.playTogether(animatorArr21);
                    }
                    animatorSet11.setDuration(150L);
                    animatorSet11.setStartDelay(200L);
                    AnimatorSet animatorSet12 = new AnimatorSet();
                    m12 m12Var7 = this.c1;
                    float[] fArr37 = new float[i12];
                    fArr37[r143] = 0.0f;
                    ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(m12Var7, property2, fArr37);
                    m12 m12Var8 = this.c1;
                    float[] fArr38 = new float[i12];
                    fArr38[r143] = cm.M(40.0f);
                    ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(m12Var8, property, fArr38);
                    SlideTextView slideTextView7 = this.c2;
                    float[] fArr39 = new float[i12];
                    fArr39[r143] = 0.0f;
                    ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(slideTextView7, property2, fArr39);
                    SlideTextView slideTextView8 = this.c2;
                    float[] fArr40 = new float[i12];
                    fArr40[r143] = cm.M(40.0f);
                    ObjectAnimator ofFloat48 = ObjectAnimator.ofFloat(slideTextView8, property, fArr40);
                    Animator[] animatorArr22 = new Animator[4];
                    animatorArr22[r143] = ofFloat45;
                    animatorArr22[i12] = ofFloat46;
                    animatorArr22[2] = ofFloat47;
                    animatorArr22[3] = ofFloat48;
                    animatorSet12.playTogether(animatorArr22);
                    animatorSet12.setDuration(150L);
                    float[] fArr41 = new float[i12];
                    fArr41[r143] = 1.0f;
                    ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(this, "exitTransition", fArr41);
                    if (this.k0) {
                        j8 = 220;
                    } else {
                        j8 = 360;
                    }
                    ofFloat49.setDuration(j8);
                    this.K = 0.0f;
                    C2();
                    yz1 yz1Var4 = this.I0;
                    float[] fArr42 = new float[i12];
                    fArr42[r143] = 1.0f;
                    ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(yz1Var4, property2, fArr42);
                    if (this.s == 1.0f) {
                        j10 = 150;
                    } else {
                        j10 = 450;
                    }
                    ofFloat50.setStartDelay(j10);
                    ofFloat50.setDuration(200L);
                    this.l3.playTogether(animatorSet11, animatorSet12, ofFloat50, ofFloat49);
                } else {
                    ez1 ez1Var7 = this.f1;
                    if (ez1Var7 != null) {
                        ez1Var7.setVisibility(0);
                    }
                    this.c3 = true;
                    a1();
                    ValueAnimator e0 = e0();
                    if (e0 != null) {
                        cm.g3(new iy1(this, (byte) 21), 80L);
                    }
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (e0 == null) {
                        c2 = 0;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                        xy1 xy1Var4 = this.U0;
                        uy1 uy1Var8 = this.S4;
                        if (this.E0) {
                            f6 = 0.5f;
                        } else {
                            f6 = 1.0f;
                        }
                        i7 = 1;
                        animatorSet13.playTogether(ofFloat51, ObjectAnimator.ofFloat(xy1Var4, uy1Var8, f6), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f));
                    } else {
                        c2 = 0;
                        i7 = 1;
                    }
                    l lVar5 = this.G2;
                    int i18 = i7;
                    if (lVar5 != null) {
                        float[] fArr43 = new float[i18];
                        fArr43[c2] = 0.0f;
                        ObjectAnimator ofFloat52 = ObjectAnimator.ofFloat(lVar5, property2, fArr43);
                        ofFloat52.setDuration(160L);
                        ofFloat52.setInterpolator(i83.g);
                        AnimatorSet animatorSet14 = this.l3;
                        Animator[] animatorArr23 = new Animator[i18];
                        animatorArr23[c2] = ofFloat52;
                        animatorSet14.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    dr0 dr0Var9 = this.p0;
                    if (dr0Var9 != null) {
                        float[] fArr44 = new float[i18];
                        fArr44[c2] = 1.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(dr0Var9, property4, fArr44);
                        dr0 dr0Var10 = this.p0;
                        float[] fArr45 = new float[i18];
                        fArr45[c2] = 1.0f;
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(dr0Var10, property3, fArr45);
                        dr0 dr0Var11 = this.p0;
                        float[] fArr46 = new float[i18];
                        fArr46[c2] = 1.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(dr0Var11, property2, fArr46);
                        Animator[] animatorArr24 = new Animator[3];
                        animatorArr24[c2] = ofFloat53;
                        animatorArr24[i18] = ofFloat54;
                        animatorArr24[2] = ofFloat55;
                        animatorSet13.playTogether(animatorArr24);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (e0 != null) {
                        SlideTextView slideTextView9 = this.c2;
                        float[] fArr47 = new float[i18];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat56 = ObjectAnimator.ofFloat(slideTextView9, property2, fArr47);
                        Animator[] animatorArr25 = new Animator[i18];
                        animatorArr25[c2] = ofFloat56;
                        animatorSet15.playTogether(animatorArr25);
                        valueAnimator = e0;
                    } else {
                        m12 m12Var9 = this.c1;
                        float[] fArr48 = new float[i18];
                        fArr48[c2] = 0.0f;
                        ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(m12Var9, property2, fArr48);
                        m12 m12Var10 = this.c1;
                        float[] fArr49 = new float[i18];
                        fArr49[c2] = -cm.M(20.0f);
                        ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(m12Var10, property, fArr49);
                        SlideTextView slideTextView10 = this.c2;
                        float[] fArr50 = new float[i18];
                        fArr50[c2] = 0.0f;
                        ObjectAnimator ofFloat59 = ObjectAnimator.ofFloat(slideTextView10, property2, fArr50);
                        SlideTextView slideTextView11 = this.c2;
                        valueAnimator = e0;
                        float[] fArr51 = new float[1];
                        fArr51[c2] = -cm.M(20.0f);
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
                        zy1 zy1Var5 = this.j2;
                        if (zy1Var5 != null && zy1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        zy1 zy1Var6 = this.p2;
                        if (zy1Var6 != null && zy1Var6.getVisibility() == 0) {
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
                            z1();
                            y6c y6cVar4 = this.h2;
                            uy1 uy1Var9 = this.R4;
                            if (!l3() && !this.X6) {
                                f5 = 1.0f;
                            } else {
                                f5 = 0.0f;
                            }
                            i11 = 1;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(y6cVar4, uy1Var9, f5), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet13.playTogether(z());
                            zy1 zy1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(zy1Var7, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            i11 = 1;
                            z5 = false;
                        }
                        e22 e22Var2 = this.V8;
                        boolean z11 = z5;
                        if (e22Var2 != null) {
                            e22Var2.e(z11 ? 1 : 0, z11, i11);
                        }
                        zy1 zy1Var8 = this.p2;
                        if (zy1Var8 != null) {
                            float[] fArr52 = new float[i11];
                            fArr52[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat61 = ObjectAnimator.ofFloat(zy1Var8, property3, fArr52);
                            zy1 zy1Var9 = this.p2;
                            float[] fArr53 = new float[i11];
                            fArr53[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(zy1Var9, property4, fArr53);
                            Animator[] animatorArr27 = new Animator[2];
                            animatorArr27[z11 ? 1 : 0] = ofFloat61;
                            animatorArr27[i11] = ofFloat62;
                            animatorSet13.playTogether(animatorArr27);
                        }
                        if (this.f1 != null) {
                            a aVar2 = this.d1;
                            float[] fArr54 = new float[i11];
                            fArr54[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(aVar2, property2, fArr54);
                            Animator[] animatorArr28 = new Animator[i11];
                            animatorArr28[z11 ? 1 : 0] = ofFloat63;
                            animatorSet13.playTogether(animatorArr28);
                            a aVar3 = this.d1;
                            float[] fArr55 = new float[i11];
                            fArr55[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(aVar3, property3, fArr55);
                            Animator[] animatorArr29 = new Animator[i11];
                            animatorArr29[z11 ? 1 : 0] = ofFloat64;
                            animatorSet13.playTogether(animatorArr29);
                            a aVar4 = this.d1;
                            float[] fArr56 = new float[i11];
                            fArr56[z11 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(aVar4, property4, fArr56);
                            Animator[] animatorArr30 = new Animator[i11];
                            animatorArr30[z11 ? 1 : 0] = ofFloat65;
                            animatorSet13.playTogether(animatorArr30);
                            ez1 ez1Var8 = this.f1;
                            if (this.g1) {
                                p12Var2 = p12Var7;
                            } else {
                                p12Var2 = p12Var6;
                            }
                            ez1Var8.j(p12Var2, i11);
                        }
                        hz1 hz1Var3 = this.B2;
                        if (hz1Var3 != null) {
                            if (this.X6) {
                                f4 = 0.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            float[] fArr57 = new float[i11];
                            fArr57[0] = f4;
                            ObjectAnimator ofFloat66 = ObjectAnimator.ofFloat(hz1Var3, property2, fArr57);
                            ValueAnimator o3 = o(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat66;
                            animatorArr31[i11] = o3;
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
                            z1();
                            ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                            y6c y6cVar5 = this.h2;
                            uy1 uy1Var10 = this.R4;
                            if (!l3() && !this.X6) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            r42 = true;
                            animatorSet16.playTogether(ofFloat67, ObjectAnimator.ofFloat(y6cVar5, uy1Var10, f3));
                            animatorSet16.playTogether(z());
                            zy1 zy1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet16.playTogether(ObjectAnimator.ofFloat(zy1Var10, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        e22 e22Var3 = this.V8;
                        boolean z12 = z4;
                        int i19 = r42;
                        if (e22Var3 != null) {
                            e22Var3.e(z12 ? 1 : 0, z12, i19);
                        }
                        hz1 hz1Var4 = this.B2;
                        if (hz1Var4 != null) {
                            if (this.X6) {
                                f2 = 0.0f;
                            } else {
                                f2 = 1.0f;
                            }
                            float[] fArr58 = new float[i19];
                            fArr58[z12 ? 1 : 0] = f2;
                            ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(hz1Var4, property2, fArr58);
                            ValueAnimator o4 = o(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z12 ? 1 : 0] = ofFloat68;
                            animatorArr32[i19] = o4;
                            animatorSet16.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet16.setDuration(150L);
                        animatorSet16.setStartDelay(110L);
                        animatorSet16.addListener(new ty1(this, (byte) 12));
                        AnimatorSet animatorSet17 = this.l3;
                        Animator[] animatorArr33 = new Animator[i19];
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
                    if (valueAnimator != null && (m12Var = this.c1) != null) {
                        m12Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(m12Var2.getHeight() / 2.0f);
                        AnimatorSet animatorSet18 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(this.c1, property2, 0.0f);
                        m12 m12Var11 = this.c1;
                        animatorSet18.playTogether(ofFloat69, ObjectAnimator.ofFloat(m12Var11, property, m12Var11.getTranslationX() - cm.M(6.0f)), ObjectAnimator.ofFloat(this.c1, property3, 0.94f), ObjectAnimator.ofFloat(this.c1, property4, 0.94f));
                        animatorSet18.setDuration(140L);
                        animatorSet18.setInterpolator(i83.g);
                        this.l3.playTogether(animatorSet18);
                    } else {
                        i8 = 1;
                        c3 = 0;
                    }
                    this.K = 0.0f;
                    C2();
                    yz1 yz1Var5 = this.I0;
                    float[] fArr59 = new float[i8];
                    fArr59[c3] = 1.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(yz1Var5, property2, fArr59);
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
                        ofFloat70.setInterpolator(i83.g);
                        i10 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet r32 = r3();
                        if (r32 != null) {
                            this.l3.playTogether(r32);
                        }
                    } else {
                        i10 = 1;
                        c4 = 0;
                    }
                    AnimatorSet animatorSet19 = this.l3;
                    float[] fArr60 = new float[i10];
                    fArr60[c4] = this.b5;
                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", fArr60).setDuration(200L);
                    Animator[] animatorArr34 = new Animator[4];
                    animatorArr34[c4] = animatorSet13;
                    animatorArr34[i10] = animatorSet15;
                    animatorArr34[2] = ofFloat70;
                    animatorArr34[3] = duration4;
                    animatorSet19.playTogether(animatorArr34);
                    if (i == 5) {
                        this.F2.a();
                        float[] fArr61 = new float[i10];
                        fArr61[c4] = 1.0f;
                        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this, "slideToCancelProgress", fArr61).setDuration(200L);
                        duration5.setInterpolator(i83.j);
                        AnimatorSet animatorSet20 = this.l3;
                        Animator[] animatorArr35 = new Animator[i10];
                        animatorArr35[c4] = duration5;
                        animatorSet20.playTogether(animatorArr35);
                    } else {
                        float[] fArr62 = new float[i10];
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
                    i12 i12Var7 = this.d2;
                    if (i12Var7 != null) {
                        if (this.G1) {
                            i12Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean i33 = i3();
                            i12 i12Var8 = this.d2;
                            if (i33) {
                                i12Var8.c();
                            } else {
                                i12Var8.b();
                            }
                        }
                    }
                }
            } else {
                float f16 = 0.5f;
                ez1 ez1Var9 = this.f1;
                if (ez1Var9 != null) {
                    ez1Var9.setVisibility(0);
                }
                AnimatorSet animatorSet21 = this.l3;
                ObjectAnimator ofFloat72 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                xy1 xy1Var5 = this.U0;
                uy1 uy1Var11 = this.S4;
                if (!this.E0) {
                    f16 = 1.0f;
                }
                animatorSet21.playTogether(ofFloat72, ObjectAnimator.ofFloat(xy1Var5, uy1Var11, f16), ObjectAnimator.ofFloat(this.d2, property4, 0.0f), ObjectAnimator.ofFloat(this.d2, property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.c1, property2, 0.0f), ObjectAnimator.ofFloat(this.d1, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                dr0 dr0Var12 = this.p0;
                if (dr0Var12 != null) {
                    AnimatorSet animatorSet22 = this.l3;
                    float[] fArr63 = new float[i5];
                    f = 1.0f;
                    fArr63[c] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(dr0Var12, property4, fArr63);
                    dr0 dr0Var13 = this.p0;
                    float[] fArr64 = new float[i5];
                    fArr64[c] = 1.0f;
                    ObjectAnimator ofFloat74 = ObjectAnimator.ofFloat(dr0Var13, property3, fArr64);
                    dr0 dr0Var14 = this.p0;
                    float[] fArr65 = new float[i5];
                    fArr65[c] = 1.0f;
                    ObjectAnimator ofFloat75 = ObjectAnimator.ofFloat(dr0Var14, property2, fArr65);
                    Animator[] animatorArr36 = new Animator[3];
                    animatorArr36[c] = ofFloat73;
                    animatorArr36[i5] = ofFloat74;
                    animatorArr36[2] = ofFloat75;
                    animatorSet22.playTogether(animatorArr36);
                } else {
                    f = 1.0f;
                }
                ez1 ez1Var10 = this.f1;
                if (ez1Var10 != null) {
                    ez1Var10.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, property2, f));
                    ez1 ez1Var11 = this.f1;
                    if (this.g1) {
                        p12Var = p12Var7;
                    } else {
                        p12Var = p12Var6;
                    }
                    ez1Var11.j(p12Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet23 = this.l3;
                    ValueAnimator o5 = o(0.0f);
                    hz1 hz1Var5 = this.B2;
                    float[] fArr66 = new float[i6];
                    fArr66[0] = 1.0f;
                    ObjectAnimator ofFloat76 = ObjectAnimator.ofFloat(hz1Var5, property2, fArr66);
                    Animator[] animatorArr37 = new Animator[2];
                    animatorArr37[0] = o5;
                    animatorArr37[i6] = ofFloat76;
                    animatorSet23.playTogether(animatorArr37);
                }
                if (this.h2 != null) {
                    ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                    if (viewPropertyAnimator5 != null) {
                        viewPropertyAnimator5.cancel();
                        this.i2 = null;
                    }
                    z1();
                    AnimatorSet animatorSet24 = this.l3;
                    z3 = true;
                    r142 = 0;
                    float f17 = 0.0f;
                    ObjectAnimator ofFloat77 = ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f);
                    y6c y6cVar6 = this.h2;
                    uy1 uy1Var12 = this.R4;
                    if (!l3()) {
                        f17 = 1.0f;
                    }
                    animatorSet24.playTogether(ofFloat77, ObjectAnimator.ofFloat(y6cVar6, uy1Var12, f17));
                    this.l3.playTogether(z());
                    AnimatorSet animatorSet25 = this.l3;
                    zy1 zy1Var11 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet25.playTogether(ObjectAnimator.ofFloat(zy1Var11, property2, 1.0f), ObjectAnimator.ofFloat(this.j2, property3, 1.0f), ObjectAnimator.ofFloat(this.j2, property4, 1.0f));
                } else {
                    r142 = 0;
                    z3 = true;
                }
                ?? r07 = this.V8;
                if (r07 != 0) {
                    r07.e(r142, r142, z3);
                }
                this.c3 = z3;
                a1();
                this.l3.setDuration(150L);
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            m12 m12Var12 = this.c1;
            if (m12Var12 != null) {
                m12Var12.c();
            }
        } else {
            return;
        }
        this.R3.a();
        I2(true);
        this.m7 = i;
        s0();
        if (this.o1) {
            A2(this.l7);
        }
    }

    public final void F() {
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
        a1();
        if (this.h2 != null) {
            this.y = 0.0f;
            t2();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.R3.a();
        I2(true);
    }

    public final s8d F0() {
        s8d s8dVar = this.u1;
        if (s8dVar == null) {
            s8d s8dVar2 = new s8d(getContext(), new c(this));
            this.u1 = s8dVar2;
            return s8dVar2;
        }
        return s8dVar;
    }

    public final void F1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        m14.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        cn[] cnVarArr = (cn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cn.class);
        if (cnVarArr != null) {
            for (cn cnVar : cnVarArr) {
                cnVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rm.f());
            }
        }
        rh9.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        H1(z, i, i2, 0L, true);
    }

    public final void F2() {
        int L0 = L0(j6c.Uf);
        int L02 = L0(j6c.De);
        int L03 = L0(j6c.Pf);
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.h(L0, "Cup Red");
            this.k1.h(L0, "Box Red");
            this.k1.h(L03, "Cup Grey");
            this.k1.h(L03, "Box Grey");
            this.k1.h(L03, "Box_Grey 2");
            this.k1.h(L03, "Line 1");
            this.k1.h(L03, "Line 2");
            this.k1.h(L03, "Line 3");
            this.k1.h(L02, "Line 1 Dup");
            this.k1.h(L02, "Line 2 Dup");
            this.k1.h(L02, "Line 3 Dup");
        }
    }

    public final void G() {
        int i;
        if (this.W2 && this.g1) {
            c12 c12Var = this.R3;
            if (this.S) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            c12Var.w1(5, 0, i, this.y8, 0L, true);
            this.y8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.s0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        E2(2, true);
    }

    public boolean G1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.G1():boolean");
    }

    public final void G2() {
        boolean z;
        uz9 uz9Var = this.u2;
        if (uz9Var != null) {
            boolean z2 = this.v2;
            if (this.w2 != null && this.R2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.v2 = z;
            gz1 gz1Var = this.N0;
            ImageView imageView = this.V0;
            xy1 xy1Var = this.U0;
            if (z) {
                uz9Var.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.setVisibility(8);
                }
                xy1Var.setVisibility(8);
                imageView.setVisibility(0);
                gz1Var.setLocked(!ztc.h(this.U).p());
            } else {
                uz9Var.setVisibility(8);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    yz1Var2.setVisibility(0);
                }
                xy1Var.setVisibility(0);
                imageView.setVisibility(8);
                gz1Var.setLocked(false);
            }
            x2();
            if (z2 != this.v2) {
                P(true);
            }
        }
    }

    public final void H() {
        zy1 zy1Var;
        zw1 zw1Var;
        if (this.P == null && (zy1Var = this.C2) != null && zy1Var.getRight() != 0 && (zw1Var = this.H3) != null && kl0.d(zw1Var.w8)) {
            SharedPreferences sharedPreferences = ep7.s1(this.U).d4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zw1Var.a(), true)) {
                SharedPreferences.Editor edit = ep7.s1(this.U).d4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zw1Var.a(), false).apply();
                pr5 pr5Var = new pr5(getContext(), 3);
                this.P = pr5Var;
                pr5Var.s(13.0f);
                setHintGlass(this.P);
                this.P.r(true);
                J1();
                this.P.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                this.P.q(1.0f, -((getWidth() - cm.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
                addView(this.P, zdf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                pr5 pr5Var2 = this.P;
                pr5Var2.u0 = new iy1(this, (byte) 25);
                pr5Var2.d = 8000L;
                pr5Var2.x();
            }
        }
    }

    public final dd2 H0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof dd2) {
                return (dd2) parent;
            }
        }
        return null;
    }

    public boolean H1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H1(boolean, int, int, long, boolean):boolean");
    }

    public final void H2(boolean z) {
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
        boolean y = gl3.y(this.I3);
        ImageView imageView = this.A2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            this.Y2 = ep7.s1(this.U).c4.getBoolean("silent_" + this.I3, false);
            if (dg2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z2 = z2;
            if (imageView != null) {
                a83 a83Var = this.i0;
                if (a83Var == null) {
                    a83Var = new a83(getContext(), 2131231518, j6c.Fl);
                    this.i0 = a83Var;
                }
                a83Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                if (y6cVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                A2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.R3 != null && !d() && this.R3.N()) {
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
            h0();
        }
        hz1 hz1Var = this.B2;
        if (hz1Var != null) {
            if ((hz1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            hz1 hz1Var2 = this.B2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            hz1Var2.setTag(num);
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
            hz1 hz1Var3 = this.B2;
            if (hz1Var3 != null) {
                if (z4) {
                    hz1Var3.setVisibility(0);
                }
                this.B2.setPivotX(cm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                hz1 hz1Var4 = this.B2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hz1Var4, View.ALPHA, f4);
                hz1 hz1Var5 = this.B2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hz1Var5, View.SCALE_X, f3);
                hz1 hz1Var6 = this.B2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(hz1Var6, View.SCALE_Y, f5));
                this.E2.setDuration(180L);
                this.E2.addListener(new sy1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        hz1 hz1Var7 = this.B2;
        if (hz1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            hz1Var7.setVisibility(i2);
            hz1 hz1Var8 = this.B2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            hz1Var8.setAlpha(f);
            hz1 hz1Var9 = this.B2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            hz1Var9.setScaleX(f2);
            hz1 hz1Var10 = this.B2;
            if (z4) {
                f5 = 1.0f;
            }
            hz1Var10.setScaleY(f5);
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

    public final void I() {
        boolean z;
        yz1 yz1Var = this.I0;
        if ((yz1Var == null || TextUtils.isEmpty(yz1Var.getText())) && !this.r3 && !this.c4 && !W0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X();
        }
        dr0 dr0Var = this.p0;
        if (dr0Var != null) {
            boolean z2 = dr0Var.f;
            if (z2 != z) {
                dr0Var.f = z;
                dr0Var.requestLayout();
                dr0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                xy1 xy1Var = this.U0;
                Float valueOf = Float.valueOf(xy1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(xy1Var, valueOf);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    hashMap.put(yz1Var2, Float.valueOf(yz1Var2.getX()));
                }
            }
        }
    }

    public final long I0() {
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

    public final void I1(boolean z, boolean z2, boolean z3) {
        if ((this.B3 != z || this.C3 != z2) && this.Y0 != null) {
            if (this.a1 && !z3) {
                this.y4 = true;
                P0(false);
            } else if (z3) {
                r1();
            }
        }
        this.A3 = true;
        this.B3 = z;
        this.C3 = z2;
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.G(true, z, z2, true);
        }
        Q1(false, !this.b3);
    }

    public void I2(boolean z) {
        J2(false, z);
    }

    public final void J() {
        zw1 zw1Var = this.H3;
        if (zw1Var == null) {
            return;
        }
        D2(zw1Var.e, zw1Var.w8);
    }

    public final boolean J0(int[] iArr) {
        int[] iArr2 = this.n7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - cm.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - cm.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - cm.N(26.0f)) - cm.M(12.0f);
        iArr[1] = (cm.M(170.0f) + iArr2[1]) - cm.M(97.0f);
        return true;
    }

    public final void J1() {
        pr5 pr5Var = this.P;
        if (pr5Var == null) {
            return;
        }
        pr5Var.v(m14.p(cm.V2(on6.a0(null, null, 2131743284, muc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new ox1(this, (byte) 12)));
        pr5 pr5Var2 = this.P;
        pr5Var2.h = pr5.a(pr5Var2.getText(), this.P.getTextPaint());
    }

    public final void J2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        yz1 yz1Var;
        zoa zoaVar;
        zoa zoaVar2;
        AnimatorSet animatorSet;
        vy1 vy1Var;
        if (this.R3 != null) {
            c0();
            if (this.f9) {
                peer2 = this.R3.f();
                chat = null;
            } else {
                TLRPC.Chat M0 = ep7.s1(this.U).M0(Long.valueOf(-this.I3));
                TLRPC.ChatFull N0 = ep7.s1(this.U).N0(-this.I3);
                if (N0 != null) {
                    peer = N0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = M0;
                peer2 = peer3;
            }
            if (peer2 == null && this.R3.q() != null && !this.R3.q().peers.isEmpty()) {
                peer2 = this.R3.q().peers.get(0).peer;
            }
            zw1 zw1Var = this.H3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.R3.q() == null || this.R3.q().peers.size() > 1) && !V0() && !Z0() && (((animatorSet = this.l3) == null || !animatorSet.isRunning() || this.b6) && (((vy1Var = this.i1) == null || vy1Var.getVisibility() != 0) && ((this.f9 || ((!dg2.V(chat) || dg2.k(chat)) && !dg2.p0(chat))) && (zw1Var == null || zw1Var.j4 != 9)))))) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                i0();
            }
            if (peer2 != null) {
                int i = (peer2.channel_id > 0L ? 1 : (peer2.channel_id == 0L ? 0 : -1));
                int i2 = this.U;
                if (i != 0) {
                    TLRPC.Chat M02 = ep7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (zoaVar2 = this.t0) != null) {
                        zoaVar2.setAvatar(M02);
                        this.t0.setContentDescription(on6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (zoaVar = this.t0) != null) {
                        zoaVar.setAvatar(X1);
                        this.t0.setContentDescription(on6.a0(null, null, 2131754771, gz2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            zoa zoaVar3 = this.t0;
            if (zoaVar3 == null || zoaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = cm.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            zoa zoaVar4 = this.t0;
            if (zoaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zoaVar4.getLayoutParams();
                zoa zoaVar5 = this.t0;
                if (z3) {
                    f3 = ((-zoaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-zoaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                zoa zoaVar6 = this.t0;
                if (zoaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) zoaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                int i3 = 8;
                xy1 xy1Var = this.U0;
                if (!z3 && this.t0 != null && k0() && this.x3 && (yz1Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + yz1Var.getLeft();
                    float translationX2 = xy1Var.getTranslationX() + xy1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    yz1 yz1Var2 = this.I0;
                    yz1Var2.getViewTreeObserver().addOnPreDrawListener(new n02(this, yz1Var2, translationX, translationX2));
                } else if ((this.f9 || (zw1Var != null && zw1Var.g7() == 0 && zw1Var.j6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    zoa zoaVar7 = this.t0;
                    if (zoaVar7 != null) {
                        zoaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    C2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new rx1(this, f8, f6, f, f7, (byte) 1));
                    duration.addListener(new o02(this, z3, f, f8, f7, f6));
                    duration.start();
                    zoa zoaVar8 = this.t0;
                    if (zoaVar8 != null) {
                        zoaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    zoa zoaVar9 = this.t0;
                    if (zoaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        zoaVar9.setVisibility(i3);
                        this.t0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    xy1Var.setTranslationX(f5);
                    this.K = f5;
                    C2();
                    zoa zoaVar10 = this.t0;
                    if (zoaVar10 != null) {
                        zoaVar10.setAlpha(f9);
                        this.t0.setTag(null);
                    }
                }
            }
        }
    }

    public final void K() {
        f6c f6cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        zy1 zy1Var = this.j2;
        xy1 xy1Var = this.U0;
        boolean z = false;
        if (i >= 29 && ((f6cVar = this.N4) == null ? j6c.I.o() : f6cVar.a())) {
            if (this.z8 == null) {
                this.z8 = new Paint();
            }
            Paint paint = this.A8;
            if (paint == null) {
                paint = new Paint();
                this.A8 = paint;
            }
            Paint[] paintArr = {this.z8, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.z8.setAlpha(179);
            this.z8.setColorFilter(new PorterDuffColorFilter(lq2.f(0.2f, -1, L0(j6c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.A8.setAlpha(138);
            this.B8 = true;
            V1(xy1Var, true, this.z8);
            V1(zy1Var, true, this.z8);
            yz1 yz1Var = this.I0;
            if (yz1Var != null && yz1Var.length() == 0) {
                z = true;
            }
            V1(yz1Var, z, this.A8);
        } else if (this.B8) {
            this.B8 = false;
            V1(xy1Var, false, null);
            V1(zy1Var, false, null);
            V1(this.I0, false, null);
        }
    }

    public final boolean K0(float[] fArr) {
        gz1 gz1Var = this.N0;
        if (gz1Var != null && gz1Var.s0) {
            gz1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(gz1Var.getTranslationX()), iArr[1] - Math.round(gz1Var.getTranslationY())};
            View rootView = gz1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + gz1Var.n0) - gz1Var.p0 <= rootView.getWidth() && iArr[0] + gz1Var.n0 + gz1Var.p0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + gz1Var.n0;
                int i2 = iArr[1];
                fArr[1] = i2 + gz1Var.o0;
                fArr[2] = gz1Var.p0;
                fArr[3] = i + gz1Var.q0;
                fArr[4] = i2 + gz1Var.r0;
                return true;
            }
        }
        return false;
    }

    public final void K1(cu6 cu6Var, boolean z) {
        this.M8 = cu6Var;
        if (cu6Var.m() == 1 && ((TL_bots.BotInfo) cu6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) cu6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.m0 = tL_botMenuButton.text;
                this.n0 = tL_botMenuButton.url;
                this.g9 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.g9 = 2;
            } else {
                this.g9 = 1;
            }
        } else {
            this.g9 = 1;
        }
        cr0 cr0Var = this.r0;
        if (cr0Var != null) {
            cr0Var.E(cu6Var);
        }
        u2(z);
        M(z);
    }

    public final void K2() {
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
            A2(this.l7);
        }
        if (this.f9) {
            Y();
            boolean w = w();
            int i3 = this.U;
            if (w) {
                int[] iArr = ep7.s1(i3).Z3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = ir5.b(i3, (int) starsPrice, 1);
            }
            if (this.g0 != b) {
                this.g0 = b;
                if (b > 0) {
                    int i4 = b - this.h0;
                    if (this.f9) {
                        i = 5;
                    } else {
                        i = 100;
                    }
                    if (i4 <= i) {
                        if (i4 < -9999) {
                            i4 = -9999;
                        }
                        Y();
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
                            i2 = j6c.j7;
                        } else {
                            i2 = j6c.s6;
                        }
                        numberTextView2.setTextColor(L0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.f0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ty1(this, (byte) 3));
                }
            }
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        vy1 vy1Var;
        float f3 = 0.0f;
        if (i == 0) {
            b9d b9dVar = this.V1;
            if (b9dVar != null) {
                b9dVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (vy1Var = this.i1) != null && vy1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - cm.M(44.0f));
                }
                this.f6 = f3;
                this.G2.setTranslationY(f3 + this.g6 + this.c9);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            int i2 = 0;
            if (i == 2) {
                jla jlaVar = this.M0;
                jlaVar.setAlpha(f);
                jlaVar.setScaleX(cm.U1(0.5f, 1.0f, f));
                jlaVar.setScaleY(cm.U1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                jlaVar.setVisibility(i2);
            } else if (i == 3) {
                float U1 = cm.U1(1.0f, 0.79f, f);
                vy1 vy1Var2 = this.s2;
                vy1Var2.setScaleX(U1);
                vy1Var2.setScaleY(cm.U1(1.0f, 0.79f, f));
                float U12 = cm.U1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(U12);
                imageView.setScaleY(cm.U1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                gz1 gz1Var = this.N0;
                if (gz1Var != null) {
                    gz1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final int L0(int i) {
        if (i == j6c.Of) {
            i = j6c.Je;
        }
        f6c f6cVar = this.N4;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    public final void L1(int i, boolean z, boolean z2) {
        this.g3 = i;
        if (this.h3 == z) {
            return;
        }
        this.h3 = z;
        u2(z2);
    }

    public final void L2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L2():void");
    }

    public final void M(boolean z) {
        String str;
        boolean z2;
        ug7 ug7Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.I3 < 0 && this.O4 && this.R2 == null && (ja4.g(this.U).e(str, this.M8) > 0 || ((ug7Var = this.L3) != null && ug7.h3(ug7Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        fo0 fo0Var = this.Z8;
        if (fo0Var.f != z2) {
            z3 = true;
        }
        fo0Var.a(z2, z);
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.y = z2;
            gz1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final boolean M0() {
        if (this.g9 == 3) {
            return true;
        }
        return false;
    }

    public final void M1(defpackage.ug7 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(ug7, boolean, boolean):void");
    }

    public final void M2() {
        boolean z;
        gz1 gz1Var = this.N0;
        if (gz1Var == null) {
            return;
        }
        if (this.M1 && this.W1 && !this.x3 && !x1()) {
            z = true;
        } else {
            z = false;
        }
        ox1 ox1Var = this.e6;
        cm.r(ox1Var);
        if (z) {
            cm.g3(ox1Var, 250L);
        } else {
            gz1Var.setIconDimmed(false);
        }
    }

    public final boolean N0() {
        yz1 yz1Var = this.I0;
        if (yz1Var != null && yz1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void N1(ug7 ug7Var, String str, boolean z, boolean z2) {
        yz1 yz1Var;
        TLRPC.User user;
        loa b;
        String str2;
        if (str != null && getVisibility() == 0 && (yz1Var = this.I0) != null) {
            yla ylaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = yz1Var.getText().toString();
                if (ug7Var != null && gl3.y(this.I3)) {
                    user2 = ep7.s1(this.V.a).X1(Long.valueOf(ug7Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.g3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = ny6.m(str, "@", muc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = y40.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.J3 = true;
                this.I0.setText(str2);
                yz1 yz1Var2 = this.I0;
                yz1Var2.setSelection(yz1Var2.getText().length());
                this.J3 = false;
                c12 c12Var = this.R3;
                if (c12Var != null) {
                    c12Var.C0(this.I0.getText(), true, false);
                }
                if (!this.r3 && this.X2 == -1) {
                    q1();
                }
            } else if (this.K0 > 0 && !d()) {
                c12 c12Var2 = this.R3;
                if (c12Var2 != null) {
                    k12 k12Var = this.J0;
                    c12Var2.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                }
            } else {
                if (ug7Var != null && gl3.y(this.I3)) {
                    user = ep7.s1(this.V.a).X1(Long.valueOf(ug7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.g3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = loa.b(ny6.m(str, "@", muc.p(user)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = loa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                zw1 zw1Var = this.H3;
                if (zw1Var != null) {
                    ylaVar = zw1Var.d7();
                }
                b.K = ylaVar;
                b.Q = this.y8;
                this.y8 = 0L;
                this.N0.setEffect(0L);
                u(b);
                noa.B(this.U).q0(b);
            }
        }
    }

    public final void N2(boolean z) {
        i83 i83Var;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        long j;
        long j2;
        l lVar;
        if (z != this.z7 || !this.y7) {
            float f6 = 1.0f;
            if (z && !this.y7) {
                if (W2(true)) {
                    this.y7 = true;
                    this.E7 = 1.0f;
                    g3(true);
                    ValueAnimator valueAnimator = this.J7;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    dd2 H0 = H0();
                    if (H0 != null) {
                        H0.setInputBubbleExtraAlpha(0.0f);
                    }
                    gz1 gz1Var = this.N0;
                    if (gz1Var != null) {
                        gz1Var.invalidate();
                    }
                } else {
                    return;
                }
            }
            if (this.y7) {
                this.z7 = z;
                if (!z && (lVar = this.G2) != null) {
                    lVar.h();
                }
                if (z) {
                    i83Var = i83.g;
                    f = 1.0f;
                } else {
                    i83Var = i83.h;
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
                    startDelay.setDuration(j2).setInterpolator(i83Var).start();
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
                    startDelay2.setDuration(j3).setInterpolator(i83Var).start();
                }
                if (z) {
                    this.K7 = AnimationUtils.currentAnimationTimeMillis();
                    ValueAnimator valueAnimator2 = this.F7;
                    ValueAnimator valueAnimator3 = this.G7;
                    ValueAnimator valueAnimator4 = this.H7;
                    ValueAnimator valueAnimator5 = this.I7;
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
                    this.I7 = null;
                    this.H7 = null;
                    this.G7 = null;
                    float f7 = this.A7;
                    float f8 = this.B7;
                    float f9 = this.C7;
                    float f10 = this.D7;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new rx1(this, f7, f8, f9, f10, (byte) 0));
                    ofFloat.setDuration(360L);
                    ofFloat.setInterpolator(q9);
                    ofFloat.start();
                    this.F7 = ofFloat;
                    return;
                }
                float f11 = f2;
                this.F7 = c3(this.F7, this.A7, f11, 0.3f, 0.06f, new qx1(this, (byte) 2));
                this.K7 = AnimationUtils.currentAnimationTimeMillis();
                this.G7 = c3(this.G7, this.B7, f11, 0.4f, 0.06f, new qx1(this, (byte) 3));
                ValueAnimator valueAnimator7 = this.H7;
                float f12 = this.C7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.H7 = c3(valueAnimator7, f12, f11, f3, f4, new qx1(this, (byte) 4));
                ValueAnimator c3 = c3(this.I7, this.D7, f11, 0.46f, 0.2f, new qx1(this, (byte) 5));
                this.I7 = c3;
                if (!z) {
                    c3.addListener(new ty1(this, (byte) 13));
                }
            }
        }
    }

    public final void O() {
        boolean z;
        boolean z2;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.W2) {
            return;
        }
        if (this.h2 == null) {
            this.W2 = false;
            Z1(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (gl3.y(this.I3)) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            if (dg2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = dg2.s(M0);
            this.C0 = dg2.v(M0);
        } else {
            z = false;
        }
        if (!hwa.u0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (hwa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = ep7.e1();
            if (z) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            z2 = e1.getBoolean(str, z);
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
        Z1(z3, false);
    }

    public final void O0() {
        pr5 pr5Var = this.R;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = this.P;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
    }

    public final void O1(int i, long j) {
        this.I3 = j;
        cm.f3(new iy1(this, (byte) 2));
        if (this.U != i) {
            this.C4.e();
            v18 f = v18.f(this.U);
            int i2 = v18.n2;
            f.n(this, i2);
            v18 f2 = v18.f(this.U);
            int i3 = v18.q2;
            f2.n(this, i3);
            v18 f3 = v18.f(this.U);
            int i4 = v18.r2;
            f3.n(this, i4);
            v18 f4 = v18.f(this.U);
            int i5 = v18.o2;
            f4.n(this, i5);
            v18 f5 = v18.f(this.U);
            int i6 = v18.Z5;
            f5.n(this, i6);
            v18 f6 = v18.f(this.U);
            int i7 = v18.p2;
            f6.n(this, i7);
            v18 f7 = v18.f(this.U);
            int i8 = v18.m2;
            f7.n(this, i8);
            v18 f8 = v18.f(this.U);
            int i10 = v18.s;
            f8.n(this, i10);
            v18 f9 = v18.f(this.U);
            int i11 = v18.t2;
            f9.n(this, i11);
            v18 f10 = v18.f(this.U);
            int i12 = v18.v2;
            f10.n(this, i12);
            v18 f11 = v18.f(this.U);
            int i13 = v18.g2;
            f11.n(this, i13);
            v18 f12 = v18.f(this.U);
            int i14 = v18.B0;
            f12.n(this, i14);
            v18 f13 = v18.f(this.U);
            int i15 = v18.K;
            f13.n(this, i15);
            v18 f14 = v18.f(this.U);
            int i16 = v18.p1;
            f14.n(this, i16);
            v18 f15 = v18.f(this.U);
            int i17 = v18.u2;
            f15.n(this, i17);
            v18 f16 = v18.f(this.U);
            int i18 = v18.U2;
            f16.n(this, i18);
            v18 f17 = v18.f(this.U);
            int i19 = v18.b3;
            f17.n(this, i19);
            v18 f18 = v18.f(this.U);
            int i20 = v18.k5;
            f18.n(this, i20);
            v18 f19 = v18.f(this.U);
            int i21 = v18.T3;
            f19.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            v18.f(this.U).b(this, i2);
            v18.f(this.U).b(this, i3);
            v18.f(this.U).b(this, i4);
            v18.f(this.U).b(this, i5);
            v18.f(this.U).b(this, i6);
            v18.f(this.U).b(this, i7);
            v18.f(this.U).b(this, i8);
            v18.f(this.U).b(this, i10);
            v18.f(this.U).b(this, i11);
            v18.f(this.U).b(this, i12);
            v18.f(this.U).b(this, i13);
            v18.f(this.U).b(this, i14);
            v18.f(this.U).b(this, i15);
            v18.f(this.U).b(this, i16);
            v18.f(this.U).b(this, i17);
            v18.f(this.U).b(this, i18);
            v18.f(this.U).b(this, i19);
            v18.f(this.U).b(this, i20);
            v18.f(this.U).b(this, i21);
        }
        boolean z = true;
        this.D0 = true;
        if (gl3.y(this.I3)) {
            this.D0 = dg2.q(ep7.s1(this.V.a).M0(Long.valueOf(-this.I3)));
        }
        H2(false);
        B2(false);
        O();
        J();
        z2(false);
        if (this.I0 != null) {
            zw1 zw1Var = this.H3;
            if (zw1Var == null || !zw1Var.getFragmentBeginToShow()) {
                z = false;
            }
            I2(z);
        }
    }

    public final void O2() {
        boolean z;
        boolean z2;
        hn0 hn0Var;
        dd2 H0 = H0();
        if (cm.B(L0(j6c.X5)) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        if (j9 > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (H0 != null) {
            hn0Var = H0.r;
        } else {
            hn0Var = null;
        }
        hn0[] hn0VarArr = {hn0Var, this.N7, null};
        for (int i = 0; i < 3; i++) {
            hn0 hn0Var2 = hn0VarArr[i];
            if (hn0Var2 != null) {
                zm0 zm0Var = hn0Var2.w;
                if (z2 && zm0Var != null && !(zm0Var instanceof n12)) {
                    hn0Var2.q(new n12(zm0Var, z));
                } else if (!z2 && (zm0Var instanceof n12)) {
                    hn0Var2.q(((n12) zm0Var).a);
                }
                hn0Var2.updateColors();
            }
        }
        if (H0 != null) {
            H0.invalidate();
        }
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
        invalidate();
    }

    public final void P(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P(boolean):void");
    }

    public final void P0(boolean z) {
        Q0(z, false, true);
    }

    public final void P1(defpackage.ug7 r19, defpackage.pg7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P1(ug7, pg7, boolean):void");
    }

    public final boolean P2() {
        if (this.B7 >= 0.999f && this.C7 >= 0.999f) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        ug7 ug7Var;
        yz1 yz1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        hod hodVar;
        boolean z4 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            if (i > 0) {
                z4 = true;
            }
            this.r3 = z4;
            I();
            return;
        }
        if (i > cm.M(50.0f) && this.r3 && !cm.E) {
            if (z) {
                this.q3 = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                ep7.d1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean W0 = W0();
        l4b l4bVar = this.e2;
        zw1 zw1Var = this.H3;
        if (W0) {
            if (z) {
                i2 = this.q3;
            } else {
                i2 = this.p3;
            }
            if (zw1Var != null && zw1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) zw1Var.getParentLayout()).t(false);
            }
            if (this.X2 == 1) {
                p02 p02Var = this.z2;
                if (!p02Var.f) {
                    i2 = Math.min(p02Var.getKeyboardHeight(), i2);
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
            p02 p02Var2 = this.z2;
            if (p02Var2 != null) {
                p02Var2.setPanelHeight(i2);
                hod hodVar2 = this.U8;
                if (hodVar2 != null && i2 > 0 && this.X2 == 1) {
                    ((kod) hodVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i3 = layoutParams.width) != (i4 = cm.q.x) || layoutParams.height != i2) && ((hodVar = this.U8) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (hodVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (l4bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        l4bVar.requestLayout();
                        n1();
                        if (this.a3 && !this.r3 && i6 != this.s3 && w1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            if (this.U8 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.s3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.s3 - i6, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new ty1(this, (byte) 0));
                            cm.g3(this.P4, 50L);
                            this.C4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.D3 == i && this.E3 == z) {
            n1();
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
        I();
        if (this.r3 && W0() && this.t4 == null) {
            k2(0, this.X2, true, true);
        } else if (!this.r3 && !W0() && (ug7Var = this.e3) != null && this.L3 != ug7Var && !M0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(zw1Var) && (((yz1Var = this.I0) == null || TextUtils.isEmpty(yz1Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = l4bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            k2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z3 = this.r3) && z3 != z5 && !W0()) {
            this.s3 = 0;
            l4bVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            cm.r(this.j4);
        }
        n1();
    }

    public final boolean Q0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (W0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ep7.s1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.f1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                b2(0, true);
                s02 s02Var = this.Y0;
                if (s02Var != null) {
                    s02Var.r(true);
                }
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                }
                c2(false, true, false, true);
                if (this.q4) {
                    P(true);
                    return true;
                }
            } else if (this.J2 != 0) {
                b2(0, false);
                this.Y0.r(false);
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    yz1Var2.requestFocus();
                }
            } else if (this.r4) {
                c2(false, true, false, true);
                return true;
            } else {
                if (z3 && !z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                k2(0, 0, true, z4);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void Q1(boolean z, boolean z2) {
        int currentPage;
        p12 p12Var;
        yz1 yz1Var;
        vy1 vy1Var;
        xy1 xy1Var = this.U0;
        if (xy1Var != null) {
            if (this.o3 || ((vy1Var = this.i1) != null && vy1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                y2();
                z2 = false;
            }
            p12 p12Var2 = p12.f;
            p12 p12Var3 = p12.e;
            if (z && this.X2 == 0) {
                if (this.D0) {
                    p12Var = p12.d;
                } else {
                    return;
                }
            } else {
                s02 s02Var = this.Y0;
                if (s02Var == null) {
                    currentPage = ep7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = s02Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.B3 || this.C3) && ((yz1Var = this.I0) == null || TextUtils.isEmpty(yz1Var.getText())))) {
                    if (currentPage == 1) {
                        p12Var = p12.c;
                    } else {
                        p12Var = p12Var2;
                    }
                } else {
                    p12Var = p12Var3;
                }
            }
            if (!this.D0 && p12Var == p12Var3) {
                p12Var3 = p12Var2;
            } else if (this.b || p12Var == p12Var3) {
                p12Var3 = p12Var;
            }
            xy1Var.j(p12Var3, z2);
            if (p12Var3 == p12Var2 && this.Y0 == null) {
                l47.d0(this.U).Y0(true, true, false, 0);
                ArrayList arrayList = ep7.s1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    m14.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final float Q2() {
        if (this.n8) {
            return i83.g.getInterpolation(Math.min(1.0f, (1.0f - this.E7) * 1.6f));
        }
        return Math.min(1.0f, (1.0f - this.E7) * 3.0f);
    }

    public final void R() {
        int i;
        if (this.Y0 != null) {
            Point point = cm.q;
            if (point.x > point.y) {
                i = this.q3;
            } else {
                i = this.p3;
            }
            int M = ((((this.g2 - cm.m) - cm.n) - cm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, cm.M(175.0f) + i);
            }
            int i2 = this.Y0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.t4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.t4 = null;
                }
                this.v4 = M;
                uz1 uz1Var = this.l4;
                if (i2 > M) {
                    ox1 ox1Var = new ox1(this, (byte) 28);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ox1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        hod hodVar = this.U8;
                        int i3 = this.v4 - i;
                        if (hodVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i3), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new qx1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(i83.f);
                        animatorSet2.addListener(new v5(this, ox1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.U8 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    yz1 yz1Var = this.I0;
                    if (yz1Var != null) {
                        int selectionStart = yz1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        yz1 yz1Var2 = this.I0;
                        yz1Var2.setText(yz1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    hod hodVar2 = this.U8;
                    int i4 = this.v4 - i;
                    if (hodVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i4), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new qx1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(i83.f);
                    animatorSet3.addListener(new ty1(this, (byte) 1));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                hod hodVar3 = this.U8;
                if (hodVar3 != null) {
                    ((kod) hodVar3).h(M);
                }
            }
        }
    }

    public final void R0(boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R0(boolean):void");
    }

    public final void R1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.G3.getSystemService("accessibility");
        if (this.I0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.I0.requestFocus();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void R2(Canvas canvas, RectF rectF, float f, float f2) {
        int L0 = L0(j6c.Je);
        Paint paint = this.T7;
        paint.setColor(L0);
        int i = (int) (f2 * 255.0f);
        paint.setAlpha(i);
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        canvas.drawRoundRect(rectF, min, min, paint);
        Drawable drawable = this.W7;
        if (drawable == null) {
            drawable = getResources().getDrawable(2131232724).mutate();
            this.W7 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        float intrinsicWidth = this.W7.getIntrinsicWidth() * f;
        float f3 = intrinsicWidth / 2.0f;
        float intrinsicHeight = (this.W7.getIntrinsicHeight() * f) / 2.0f;
        this.W7.setBounds((int) (rectF.centerX() - f3), (int) (rectF.centerY() - intrinsicHeight), (int) (rectF.centerX() + f3), (int) (rectF.centerY() + intrinsicHeight));
        this.W7.setAlpha(i);
        this.W7.draw(canvas);
    }

    public final void S() {
        this.b9 = D(true);
        s0();
        float D = D(false);
        if (this.a9 != D) {
            this.a9 = D;
            h1(D);
        }
    }

    public final void S0() {
        C1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            jz1Var.a(true);
        }
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        jz1 jz1Var2 = this.j1;
        if (jz1Var2 != null) {
            jz1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setAlpha(1.0f);
            this.K = 0.0f;
            C2();
            this.I0.requestFocus();
        }
        vy1 vy1Var = this.i1;
        if (vy1Var != null) {
            vy1Var.setVisibility(8);
        }
        a1();
    }

    public final void S1(CharSequence charSequence, boolean z) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            this.J3 = true;
            yz1Var.setText(charSequence);
            this.I0.g(true);
            yz1 yz1Var2 = this.I0;
            yz1Var2.setSelection(yz1Var2.getText().length());
            this.J3 = false;
            c12 c12Var = this.R3;
            if (c12Var != null) {
                c12Var.C0(this.I0.getText(), true, z);
            }
        }
    }

    public final void S2(Canvas canvas, float f, float f2) {
        float f3;
        float min;
        if (this.l8 == null) {
            bi9 bi9Var = new bi9(2131623977, cm.M(28.0f), cm.M(28.0f), false, null);
            this.l8 = bi9Var;
            bi9Var.F(true);
            this.l8.setCallback(this);
        }
        this.l8.setColorFilter(new PorterDuffColorFilter(L0(j6c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.n8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.m8;
            if (uptimeMillis < 130) {
                min = i83.g.getInterpolation(((float) uptimeMillis) / 130.0f) * 8.0f;
            } else if (uptimeMillis < 1000) {
                min = ny6.b((float) (uptimeMillis - 130), 22.0f, 870.0f, 8.0f);
            } else {
                min = Math.min(52.0f, ((((float) (uptimeMillis - 1000)) * 22.0f) / 250.0f) + 30.0f);
            }
            f3 = min / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.l8.P(false, f3);
        float M = cm.M(28.0f) * f2;
        bi9 bi9Var2 = this.l8;
        RectF rectF = this.Q7;
        float f4 = M / 2.0f;
        bi9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.l8.setAlpha((int) (f * 255.0f));
        this.l8.draw(canvas);
        if (f3 > 0.0f && f3 < 1.0f) {
            invalidate();
        }
    }

    public final void T() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.X8.e;
        if (this.y2 != null) {
            float measuredHeight = getMeasuredHeight() - this.W8.f;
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
            vy1 vy1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var.getLayoutParams();
            if (z) {
                i = this.y2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = cm.M(9.0f) + i;
            vy1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            int M = cm.M(44.0f);
            if (z) {
                i2 = this.y2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(M + i2);
            if (this.r4) {
                if (this.J2 == 0) {
                    c2(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public void T0(boolean z) {
        if (this.y2 != null && this.X3) {
            iy1 iy1Var = this.c0;
            if (iy1Var != null) {
                cm.r(iy1Var);
            }
            this.X3 = false;
            this.Y3 = false;
            if (this.Z3) {
                this.X8.a(false, z);
            }
        }
    }

    public final void T1(boolean z, boolean z2) {
        this.z3 = z;
        P(z2);
    }

    public final void T2(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.a8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z7, f);
        this.a8 = ofFloat;
        ofFloat.addUpdateListener(new qx1(this, (byte) 1));
        this.a8.setStartDelay(j);
        this.a8.setDuration(j2);
        this.a8.setInterpolator(i83.h);
        this.a8.start();
    }

    public final void U() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            l47.d0(this.U).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.U0():boolean");
    }

    public void U1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        yz1 yz1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        y2();
        float f8 = -f6;
        this.U0.setTranslationX(f8);
        if (this.I0 == null) {
            i2 = 0;
        } else {
            int M = cm.M(40.0f);
            zoa zoaVar = this.t0;
            if (zoaVar != null && zoaVar.getVisibility() == 0) {
                i = cm.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.L = f8 - (i2 * f5);
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.setTranslationX(f8);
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
        vy1 vy1Var = this.s2;
        vy1Var.setTranslationX(f7);
        this.C1 = f3;
        vy1Var.setAlpha((1.0f - this.B1) * f3);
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
        t2();
        C2();
        float f9 = f6 * f5;
        if (this.M != f9) {
            this.M = f9;
            vl9 vl9Var = this.l1;
            if (vl9Var != null) {
                vl9Var.setTranslationX(f9);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float U1 = cm.U1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(yz1Var.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(U1);
            this.I0.setScaleY(U1);
            this.I0.setHintRightOffset(cm.X1(f3, cm.M(60.0f), 0));
        }
    }

    public final void U2() {
        xy1 xy1Var = this.U0;
        if (xy1Var != null && xy1Var.getAlpha() != 1.0f) {
            xy1Var.setAlpha(1.0f);
        }
        g3(false);
        if (j9 != 0.0f) {
            j9 = 0.0f;
            O2();
        }
        this.y7 = false;
        this.z7 = false;
        this.D7 = 0.0f;
        this.C7 = 0.0f;
        this.B7 = 0.0f;
        this.A7 = 0.0f;
        this.Z7 = 0.0f;
        Z2();
        this.n8 = false;
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            ei9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.a8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.E7 = 1.0f;
        dd2 H0 = H0();
        if (H0 != null) {
            H0.setInputBubbleExtraAlpha(1.0f);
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
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.invalidate();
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
        post(new ox1(this, (byte) 10));
    }

    public final void V() {
        cm.w1(this.I0);
    }

    public final boolean V0() {
        if (this.R2 != null) {
            return true;
        }
        return false;
    }

    public final void V2() {
        if (i3() && this.G2 != null) {
            ValueAnimator valueAnimator = this.X7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            l lVar = this.G2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
            this.X7 = ofFloat;
            ofFloat.addUpdateListener(new jl(lVar, (byte) 1));
            this.X7.setDuration(120L);
            this.X7.setInterpolator(i83.h);
            this.X7.start();
        }
    }

    public final void W() {
        if (this.p2 != null) {
            return;
        }
        zy1 zy1Var = new zy1(this, getContext(), (byte) 2);
        this.p2 = zy1Var;
        xq9 xq9Var = new xq9(getContext());
        this.M2 = xq9Var;
        zy1Var.setImageDrawable(xq9Var);
        xq9 xq9Var2 = this.M2;
        int i = j6c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f6c f6cVar = this.N4;
        m7c.x(this, xq9Var2, i, f6cVar, mode);
        this.M2.a(2131231505, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        zy1 zy1Var2 = this.p2;
        int i2 = j6c.c6;
        m7c.R(zy1Var2, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
        this.p2.setVisibility(8);
        cm.W3(this.p2, false, 0.1f, true, false);
        this.h2.addView(this.p2, 0, zdf.o(44, 44));
        this.p2.setOnClickListener(new tx1(this, (byte) 19));
    }

    public final boolean W0() {
        if (!this.a1 && !this.b1) {
            return false;
        }
        return true;
    }

    public final void W1(boolean z) {
        int i;
        int i2;
        if (this.f9 == z) {
            return;
        }
        this.f9 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.j2.setVisibility(i);
        if (z) {
            cm.E2(this.A2);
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
            B1();
            this.g0 = -1;
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        A2(this.l7);
        P(false);
    }

    public final boolean W2(boolean z) {
        a aVar;
        dd2 H0 = H0();
        if (H0 == null || H0.r == null || (aVar = this.d1) == null || !(aVar.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.U7;
        getLocationInWindow(iArr);
        RectF rectF = this.O7;
        int[] iArr2 = this.V7;
        if (z) {
            H0.getLocationInWindow(iArr2);
            rectF.set(H0.r.W.m);
            rectF.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
        ((View) aVar.getParent()).getLocationInWindow(iArr2);
        float width = (aVar.getWidth() / 2.0f) + aVar.getLeft() + (iArr2[0] - iArr[0]);
        int i = iArr2[1];
        int i2 = iArr[1];
        aVar.getTop();
        aVar.getHeight();
        float centerY = rectF.centerY();
        float M = rectF.left + cm.M(24.0f);
        ei9 ei9Var = this.k1;
        if (ei9Var != null && ei9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = cm.M(14.0f);
        this.Q7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.R7.set(rectF.left, rectF.top, cm.M(22.0f) + width, rectF.bottom);
        this.S7.set(width - cm.M(19.0f), centerY - cm.M(19.0f), width + cm.M(19.0f), centerY + cm.M(19.0f));
        return true;
    }

    public final void X() {
        if (this.p0 == null) {
            dr0 dr0Var = new dr0(getContext());
            this.p0 = dr0Var;
            dr0Var.setOnClickListener(new tx1(this, (byte) 10));
            this.q2.addView(this.p0, zdf.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cm.W3(this.p0, false, 1.0f, true, false);
            dr0 dr0Var2 = this.p0;
            if (!dr0Var2.f) {
                dr0Var2.f = true;
                dr0Var2.h = 1.0f;
                dr0Var2.requestLayout();
                dr0Var2.invalidate();
            }
        }
    }

    public final boolean X0(View view) {
        if (view != this.z2 && view != this.Y0) {
            return false;
        }
        return true;
    }

    public final void X1(boolean z) {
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
                ofFloat.addUpdateListener(new qx1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(i83.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        dd2 H0 = H0();
        if (H0 != null) {
            H0.setInputBubbleExtraAlpha(1.0f);
        }
        vy1 vy1Var = this.i1;
        if (vy1Var != null) {
            vy1Var.invalidate();
        }
    }

    public final boolean X2() {
        c12 c12Var;
        if (i3() && (c12Var = this.R3) != null && !c12Var.F0() && this.I3 == ztc.h(this.U).e()) {
            return true;
        }
        return false;
    }

    public final void Y() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(L0(j6c.s6));
        this.f0.setTypeface(cm.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), zdf.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        if (this.x3 && ChatActivityEnterView.this.m5) {
            return true;
        }
        return false;
    }

    public final void Y1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        z2(z);
    }

    public final boolean Y2() {
        if (X2()) {
            return this.o7;
        }
        return this.S;
    }

    public final void Z(boolean z) {
        if (this.x2 != null) {
            return;
        }
        gz1 gz1Var = new gz1(this, getContext(), this.N4);
        this.x2 = gz1Var;
        gz1Var.setContentDescription(on6.M0(2131751233, null));
        if (z) {
            nkf.a(this.x2);
        }
        this.r2.addView(this.x2, zdf.e(44, 44, 85));
    }

    public final boolean Z0() {
        if (!this.x3) {
            AnimatorSet animatorSet = this.l3;
            if (animatorSet == null || !animatorSet.isRunning() || this.c3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Z1(boolean z, boolean z2) {
        p12 p12Var;
        int i;
        String M0;
        String str;
        ez1 ez1Var = this.f1;
        if (ez1Var == null) {
            return;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences e1 = ep7.e1();
            boolean z3 = false;
            if (gl3.y(this.I3)) {
                TLRPC.Chat M02 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
                if (dg2.T(M02) && !M02.megagroup) {
                    z3 = true;
                }
            }
            SharedPreferences.Editor edit = e1.edit();
            if (z3) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            edit.putBoolean(str, z).apply();
        }
        if (this.g1) {
            p12Var = p12.b;
        } else {
            p12Var = p12.a;
        }
        ez1Var.j(p12Var, z2);
        int i2 = 2131754729;
        if (this.g1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        ez1Var.setContentDescription(on6.M0(i, null));
        if (k0()) {
            M0 = on6.M0(2131754870, null);
        } else {
            if (this.g1) {
                i2 = 2131754731;
            }
            M0 = on6.M0(i2, null);
        }
        this.d1.setContentDescription(M0);
        m0();
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.e(k0());
        }
        ez1Var.sendAccessibilityEvent(8);
    }

    public final void Z2() {
        ArrayList arrayList = this.g8;
        if (arrayList != null && this.h8) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Bitmap) obj).recycle();
            }
        }
        this.g8 = null;
        this.h8 = false;
    }

    @Override
    public final boolean a() {
        ns3 ns3Var = this.m1;
        if (ns3Var != null && ns3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        s02 s02Var = this.Y0;
        if (s02Var != null && s02Var.g1 != ztc.w0) {
            this.f2.removeView(s02Var);
            s02Var = null;
            this.Y0 = null;
        }
        if (s02Var != null) {
            return;
        }
        boolean z2 = this.A3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.V2;
        boolean z3 = this.l6;
        boolean z4 = this.X0;
        if (this.U8 != null) {
            z = true;
        } else {
            z = false;
        }
        s02 s02Var2 = new s02(this, this.H3, z2, context, chatFull, this.e2, z3, this.N4, z4, z);
        this.Y0 = s02Var2;
        s02Var2.z0 = true;
        if (!this.l6) {
            s02Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.U8 != null) {
            s02 s02Var3 = this.Y0;
            s02Var3.A0 = false;
            s02Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new w02(this));
        this.Y0.setDragListener(new lwc(this));
        s02 s02Var4 = this.Y0;
        if (s02Var4 != null) {
            s02Var4.I(-this.I3, !this.D0, !this.b);
        }
        x();
        J();
    }

    public final void a2(ug7 ug7Var, ow1 ow1Var, ug7 ug7Var2) {
        boolean z;
        ug7 ug7Var3;
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.Y7() && this.M3 != ug7Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (ug7Var != null) {
            if (this.O3 == null && (ug7Var3 = this.e3) != this.L3) {
                this.O3 = ug7Var3;
            }
            this.L3 = ug7Var;
            this.N3 = ow1Var;
            this.M3 = ug7Var2;
            if (zw1Var == null || !zw1Var.A4 || zw1Var.p4 != ug7Var) {
                M1(ug7Var, true, true);
            }
        } else if (this.L3 == this.e3) {
            this.L3 = null;
            this.M3 = null;
            this.N3 = null;
            M1(this.O3, true, false);
            this.O3 = null;
        } else {
            this.L3 = null;
            this.N3 = null;
            this.M3 = null;
        }
        M(true);
        c12 c12Var = this.R3;
        if (c12Var != null) {
            storyItem = c12Var.x0();
        }
        MediaController x = MediaController.x();
        ug7 threadMessage = getThreadMessage();
        x.q1 = ug7Var;
        x.r1 = threadMessage;
        x.s1 = storyItem;
        z2(z);
    }

    public final void a3(boolean z) {
        if (!this.y7) {
            return;
        }
        ValueAnimator[] valueAnimatorArr = {this.F7, this.G7, this.H7, this.I7};
        for (int i = 0; i < 4; i++) {
            ValueAnimator valueAnimator = valueAnimatorArr[i];
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        if (!z) {
            U2();
            return;
        }
        dd2 H0 = H0();
        if (H0 != null && !this.n8) {
            H0.setInputBubbleExtraAlpha(1.0f);
        }
        long j = 0;
        if (this.n8) {
            j = Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.m8));
        }
        f3(j);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.Pf));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Nf));
        hashSet.add(Integer.valueOf(j6c.Mf));
        hashSet.add(Integer.valueOf(j6c.Je));
    }

    @Override
    public final boolean b() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.S4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.W0 != null) {
            return;
        }
        zy1 zy1Var = new zy1(this, getContext(), (byte) 3);
        this.W0 = zy1Var;
        zy1Var.setScaleType(ImageView.ScaleType.CENTER);
        zy1 zy1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(L0(j6c.Fl), false);
        this.x4 = animatedArrowDrawable;
        zy1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        zy1 zy1Var3 = this.W0;
        int i = j6c.c6;
        m7c.R(zy1Var3, j6c.c0(L0(i), 1, -1), null, m7c.M(i), this.N4);
        this.s2.addView(this.W0, zdf.e(44, 44, 85));
        this.W0.setOnClickListener(new tx1(this, (byte) 9));
        this.W0.setContentDescription(on6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean b1() {
        if (!d() && !this.Z8.f) {
            return false;
        }
        return true;
    }

    public final void b2(int i, boolean z) {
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
                s02 s02Var = this.Y0;
                if (s02Var != null) {
                    s02Var.Y();
                }
            } else {
                float f2 = this.A0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.z0 = ofFloat;
                ofFloat.addUpdateListener(new qx1(this, (byte) 11));
                this.z0.addListener(new sy1(this, z2, (byte) 0));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(i83.f);
                this.z0.start();
            }
        }
        this.J2 = i;
    }

    public final void b3() {
        ValueAnimator valueAnimator = this.X7;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X7 = null;
        }
        l lVar = this.G2;
        if (lVar != null && lVar.getAlpha() != 1.0f) {
            this.G2.setAlpha(1.0f);
        }
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.addTextChangedListener(textWatcher);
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
        TLRPC.EncryptedChat encryptedChat;
        int i;
        float f;
        int i2;
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        f6c f6cVar = this.N4;
        yz1 yz1Var = new yz1(this, context, f6cVar);
        this.I0 = yz1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            yz1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new hy1(this));
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.getParentLayout() != null && ((ActionBarLayout) zw1Var.getParentLayout()).b) {
            this.I0.setWindowView(zw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        }
        if (zw1Var != null) {
            encryptedChat = zw1Var.h;
        } else {
            encryptedChat = null;
        }
        this.I0.setAllowTextEntitiesIntersection(q2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i);
        yz1 yz1Var2 = this.I0;
        int inputType = yz1Var2.getInputType() | 147456;
        this.a = inputType;
        yz1Var2.setInputType(inputType);
        z2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        boolean z = true;
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cm.M(9.0f), 0, cm.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        m7c.X(this.I0, j6c.Fe, f6cVar);
        m7c.G(this.I0, j6c.Sc, f6cVar);
        m7c.C(this.I0, j6c.fg, f6cVar);
        yz1 yz1Var3 = this.I0;
        int i4 = j6c.Ge;
        m7c.A(yz1Var3, i4, f6cVar);
        m7c.D(this.I0, i4, f6cVar);
        m7c.v(this.I0, j6c.He, f6cVar);
        m7c.y(this.I0, j6c.gg, f6cVar);
        yz1 yz1Var4 = this.I0;
        boolean z2 = this.O4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        vy1 vy1Var = this.q2;
        vy1Var.addView(yz1Var4, 1, d);
        uz9 uz9Var = new uz9(this.U, f6cVar, getContext());
        this.u2 = uz9Var;
        uz9Var.setAllowActions(false);
        this.u2.setMaxHeight(cm.M(150.0f));
        this.u2.setMinHeight(cm.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cm.M(8.0f), cm.M(9.0f), cm.M(8.0f), cm.M(10.0f));
        this.u2.setOnClickListener(new tx1(this, (byte) 13));
        uz9 uz9Var2 = this.u2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        vy1Var.addView(uz9Var2, 2, zdf.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.I0.setOnKeyListener(new zz1(this));
        this.I0.setOnEditorActionListener(new a02(this, (byte) 0));
        this.I0.addTextChangedListener(new b02(this));
        this.I0.addTextChangedListener(new c02(this));
        this.I0.addTextChangedListener(new bj());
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
        z2(false);
        if (zw1Var == null || !zw1Var.getFragmentBeginToShow()) {
            z = false;
        }
        I2(z);
        if (zw1Var != null) {
            zw1Var.N4(false, false);
        }
        A2(this.l7);
    }

    public final boolean c1() {
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void c2(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        kb kbVar = this.b0;
        if ((kbVar == null || !kbVar.f) && !this.d4 && this.Y0 != null) {
            if (z3 || this.r4 != z) {
                this.r4 = z;
                c12 c12Var = this.R3;
                if (c12Var != null) {
                    c12Var.K0();
                }
                Point point = cm.q;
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
                ro roVar = this.C4;
                uz1 uz1Var = this.l4;
                l4b l4bVar = this.e2;
                if (z5) {
                    if (z4) {
                        v18.e().k(v18.l1, 1);
                    }
                    int height = l4bVar.getHeight();
                    this.g2 = height;
                    int M = ((((height - cm.m) - cm.n) - cm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.v4 = M;
                    if (this.J2 == 2) {
                        this.v4 = Math.min(M, cm.M(175.0f) + i);
                    }
                    if (this.U8 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    l4bVar.requestLayout();
                    if (this.l6) {
                        l4bVar.setForeground(new dd1(this));
                    }
                    yz1 yz1Var = this.I0;
                    if (yz1Var != null) {
                        int selectionStart = yz1Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        yz1 yz1Var2 = this.I0;
                        yz1Var2.setText(yz1Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        hod hodVar = this.U8;
                        int i2 = this.v4 - i;
                        if (hodVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, uz1Var, -i2), ObjectAnimator.ofInt(this.Y0, uz1Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(i83.f);
                        if (this.U8 == null) {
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
                                            float f = ChatActivityEnterView.j9;
                                            chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                        default:
                                            float f2 = ChatActivityEnterView.j9;
                                            chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new ty1(this, (byte) 2));
                        this.t4 = animatorSet2;
                        this.Y0.setLayerType(2, null);
                        roVar.d();
                        this.u4 = 0.0f;
                        l4bVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.u4 = 1.0f;
                        if (this.U8 == null) {
                            setTranslationY(-(this.v4 - i));
                            this.Y0.setTranslationY(-(this.v4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.x4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    hod hodVar2 = this.U8;
                    if (hodVar2 != null) {
                        ((kod) hodVar2).h(this.v4);
                    }
                } else {
                    if (z4) {
                        v18.e().k(v18.m1, 1);
                    }
                    if (z2) {
                        this.s4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.U8 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, uz1Var, 0), ObjectAnimator.ofInt(this.Y0, uz1Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(i83.f);
                        if (this.U8 == null) {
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
                                            float f = ChatActivityEnterView.j9;
                                            chatActivityEnterView.u4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3)));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                        default:
                                            float f2 = ChatActivityEnterView.j9;
                                            chatActivityEnterView.u4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.v4 - i3));
                                            chatActivityEnterView.e2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new fo(this, i, (byte) 3));
                        this.u4 = 1.0f;
                        l4bVar.invalidate();
                        this.t4 = animatorSet3;
                        this.Y0.setLayerType(2, null);
                        roVar.d();
                        animatorSet3.start();
                    } else {
                        this.u4 = 0.0f;
                        if (this.U8 == null) {
                            setTranslationY(0.0f);
                            this.Y0.setTranslationY(0.0f);
                            this.Y0.getLayoutParams().height = i;
                        }
                        l4bVar.requestLayout();
                        l4bVar.setForeground(null);
                        l4bVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    hod hodVar3 = this.U8;
                    if (hodVar3 != null) {
                        ((kod) hodVar3).h(i);
                    }
                }
                zy1 zy1Var = this.W0;
                if (zy1Var != null) {
                    if (this.r4) {
                        zy1Var.setContentDescription(on6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        zy1Var.setContentDescription(on6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null && zw1Var.a8()) {
            return true;
        }
        return false;
    }

    public final void d0() {
        int i;
        if (this.i1 != null) {
            return;
        }
        vy1 vy1Var = new vy1(this, getContext(), (byte) 3);
        this.i1 = vy1Var;
        if (this.T3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        vy1Var.setVisibility(i);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, zdf.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.k1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(2131623975, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        F2();
        this.k1.setContentDescription(on6.M0(2131751557, "Delete"));
        ei9 ei9Var = this.k1;
        int i2 = j6c.c6;
        w2a c0 = j6c.c0(L0(i2), 1, -1);
        i7c M = m7c.M(i2);
        f6c f6cVar = this.N4;
        m7c.R(ei9Var, c0, null, M, f6cVar);
        this.i1.addView(this.k1, zdf.c(44.0f, 44));
        this.k1.setOnClickListener(new tx1(this, (byte) 18));
        jz1 jz1Var = new jz1(this, getContext());
        this.j1 = jz1Var;
        jz1Var.setVisibility(4);
        jz1 jz1Var2 = this.j1;
        jz1Var2.W = !this.l6;
        jz1Var2.setRoundFrames(true);
        this.j1.setDelegate(new kz1(this, (byte) 0));
        this.i1.addView(this.j1, zdf.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(cm.M(14.0f));
        view.b = context.getDrawable(2131232822);
        view.a = j6c.Y(cm.M(5.0f), j6c.v0(null, j6c.bg, false));
        view.b();
        view.setTime(0);
        this.j1.setTimeHintView(view);
        this.e2.addView((View) view, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        vl9 vl9Var = new vl9(getContext(), f6cVar);
        this.l1 = vl9Var;
        this.i1.addView(vl9Var, zdf.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        A2(this.l7);
    }

    public final void d1(TLRPC.Document document, String str, qg7 qg7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.K0 > 0 && !d()) {
            c12 c12Var = this.R3;
            if (c12Var != null) {
                k12 k12Var = this.J0;
                c12Var.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            b2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        c2(false, true, false, true);
        c12 c12Var2 = this.R3;
        yla ylaVar = null;
        if (c12Var2 != null) {
            storyItem = c12Var2.x0();
        } else {
            storyItem = null;
        }
        noa B = noa.B(this.U);
        long j = this.I3;
        ug7 ug7Var = this.L3;
        ug7 threadMessage = getThreadMessage();
        ow1 ow1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            ylaVar = zw1Var.d7();
        }
        B.t0(document, str, j, ug7Var, threadMessage, storyItem, ow1Var, qg7Var, z, i, i2, z3, obj, ylaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        c12 c12Var3 = this.R3;
        if (c12Var3 != null) {
            c12Var3.o(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        l47.d0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void d2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.p5 != z || !z2) {
            ImageView imageView = this.o2;
            int i = 0;
            if (imageView == null) {
                if (z || this.f9) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.o2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.o2;
                        int i2 = j6c.Fl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        f6c f6cVar = this.N4;
                        m7c.s(imageView3, i2, f6cVar, mode);
                        this.o2.setImageResource(2131231522);
                        ImageView imageView4 = this.o2;
                        int i3 = j6c.c6;
                        m7c.R(imageView4, j6c.c0(L0(i3), 1, -1), null, m7c.M(i3), f6cVar);
                        if (this.f9) {
                            this.o2.setTranslationX(cm.M(42.0f));
                            this.r2.addView(this.o2, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.h2.addView(this.o2, 0, zdf.o(44, 44));
                        }
                        this.o2.setOnClickListener(new tx1(this, (byte) 1));
                        this.o2.setContentDescription(on6.M0(2131754917, null));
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
                if (this.f9) {
                    this.o2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.o2.getAlpha(), f2);
                this.q5 = ofFloat;
                ofFloat.addUpdateListener(new qx1(this, (byte) 16));
                this.q5.addListener(new sy1(this, z, (byte) 1));
                this.q5.setDuration(220L);
                this.q5.setInterpolator(i83.h);
                this.q5.start();
            } else {
                this.o2.setScaleX(f);
                this.o2.setScaleY(f);
                this.o2.setAlpha(f2);
                if (this.f9) {
                    ImageView imageView5 = this.o2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            A2(this.l7);
            if (z3) {
                P(true);
            }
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
        vy1 vy1Var = this.r2;
        if (view == vy1Var && this.n8 && this.y7) {
            float max = Math.max(Q2(), h3());
            xy1 xy1Var = this.U0;
            if (xy1Var != null) {
                xy1Var.setAlpha(Q2());
            }
            if (max < 1.0f) {
                invalidate();
            }
            if (max <= 0.001f) {
                return false;
            }
            int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
            canvas.translate(0.0f, (1.0f - max) * cm.M(6.0f));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(saveLayerAlpha);
            return drawChild;
        }
        z = (view == this.y2 || view == vy1Var) ? true : true;
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.W8.f;
            canvas.save();
            if (view == vy1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, boolean z2, int i, int i2) {
        if (this.f9) {
            return;
        }
        ow1 ow1Var = this.N3;
        zw1 zw1Var = this.H3;
        if (ow1Var != null && zw1Var != null && ow1Var.f) {
            zw1Var.Ac();
        } else if (d() && i == 0) {
            ek.I(this.G3, zw1Var.a(), new qy1(this, document, str, obj, qg7Var, z), this.N4);
        } else {
            ek.X(this.U, this.I3, 1, new nx1(this, document, str, qg7Var, z2, i, i2, obj, z));
        }
    }

    public final ValueAnimator e0() {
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
        float p3;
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
        if (this.d2 != null && this.F2 != null && !this.G1 && fk6.e(360928) && this.F2.isShown()) {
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
                float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - cm.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.F2;
                float f19 = recordCircle2.N;
                float f20 = recordCircle2.O;
                float max = (Math.max(recordCircle2.P, cm.M(10.0f)) * 1.5f) + cm.M(6.0f);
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
                    int max2 = Math.max(1, Math.round(cm.p * 0.75f));
                    int i10 = 0;
                    for (int i11 = 0; i11 < i8; i11 += max2) {
                        for (int i12 = 0; i12 < i8; i12 += max2) {
                            if ((iArr3[(i11 * i8) + i12] >>> 24) > 24) {
                                i10++;
                            }
                        }
                    }
                    if (i10 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    int L0 = L0(j6c.Of) | (-16777216);
                    float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
                    int[] iArr4 = new int[8];
                    int i13 = 0;
                    for (int i14 = 8; i13 < i14; i14 = 8) {
                        float f23 = fArr[i13];
                        if (f23 < 0.0f) {
                            f23 = -f23;
                            i7 = -16777216;
                        } else {
                            i7 = -1;
                        }
                        iArr4[i13] = lq2.f(f23, L0, i7);
                        i13++;
                    }
                    int[] iArr5 = new int[i10];
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < i8) {
                        int i17 = 0;
                        while (i17 < i8) {
                            int i18 = iArr3[(i15 * i8) + i17];
                            int[] iArr6 = iArr5;
                            int i19 = i15;
                            if ((i18 >>> 24) > 24) {
                                iArr6[i16] = q3(i18);
                                i16++;
                            }
                            i17 += max2;
                            iArr5 = iArr6;
                            i15 = i19;
                        }
                        i15 += max2;
                    }
                    int[] iArr7 = iArr5;
                    Arrays.sort(iArr7);
                    int[] iArr8 = new int[8];
                    int i20 = 0;
                    for (int i21 = 8; i20 < i21; i21 = i21) {
                        int i22 = i20 + 1;
                        iArr8[i20] = iArr7[Math.min(i10 - 1, (i22 * i10) / 8)];
                        i20 = i22;
                    }
                    edb edbVar = this.O5;
                    if (edbVar == null) {
                        edbVar = new edb(2400);
                        this.O5 = edbVar;
                    }
                    edbVar.a();
                    this.O5.e(false);
                    edb edbVar2 = this.O5;
                    edbVar2.u = iArr4;
                    edbVar2.t = true;
                    if (j6c.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    edbVar2.v = f;
                    this.O5.U = 0L;
                    float f24 = -cm.M(2400.0f);
                    int i23 = i10;
                    if (SystemClock.uptimeMillis() - this.L5 < 80) {
                        f2 = this.N5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-cm.M(150.0f))) {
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
                    edb edbVar3 = this.O5;
                    edbVar3.T = 0.0f;
                    edbVar3.S = 0.0f;
                    float f25 = i23;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = cm.p;
                    this.U5 = f21;
                    boolean z2 = z;
                    this.V5 = i8 + f21;
                    float[] fArr2 = new float[2400];
                    float f27 = width;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    while (true) {
                        f6 = f19;
                        if (i24 >= i8) {
                            break;
                        }
                        int i27 = 2400;
                        float f28 = 0.3f;
                        if (i25 >= 2400) {
                            break;
                        }
                        float f29 = f20;
                        int i28 = 0;
                        while (i28 < i8 && i25 < i27) {
                            int i29 = iArr3[(i24 * i8) + i28];
                            int i30 = i25;
                            int i31 = i29 >>> 24;
                            if (i31 <= 24) {
                                i6 = i24;
                                f17 = f22;
                            } else {
                                int i32 = i26 + 1;
                                int i33 = i32 * 7;
                                if (p3(i33 + 3) > (((i31 * 0.7f) / 255.0f) + f28) * min) {
                                    i6 = i24;
                                    f17 = f22;
                                    i26 = i32;
                                } else {
                                    float p32 = p3(i33 + 11);
                                    float p33 = p3(i33 + 12);
                                    float p34 = p3(i33 + 14);
                                    float f30 = i28 + f21;
                                    float f31 = p32 - 0.5f;
                                    i5 = i28;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i6 = i24;
                                    float f34 = p33 - 0.5f;
                                    float f35 = (f34 * f32) + i24 + f22;
                                    float f36 = this.U5;
                                    f14 = f5;
                                    f15 = min;
                                    float i34 = Utilities.i((f33 - f36) / (this.V5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * p34) + (i34 * f14) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.P5) + f33;
                                    f16 = f27;
                                    float y = y40.y(f34, 3.0f, f26, f16);
                                    float y2 = y40.y(f31, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        A = t3(min2, f35, y, y2, max3, p3(i33 + 15));
                                        f17 = f22;
                                        f18 = f21;
                                        this.O5.k(min2, f35, fr1.g(p32, 0.2f, 0.38f, min2 - y, y), Math.min(f35, measuredHeight) - (((p34 * 10.0f) + 6.0f) * f26), y, y2, A, f37, o3(iArr8, q3(i29)));
                                        edb edbVar4 = this.O5;
                                        float abs = (Math.abs(y - min2) * 1.35f) / A;
                                        edbVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f17 = f22;
                                        f18 = f21;
                                        A = cyb.A(i34, 0.16f, 0.92f, (p3(i33 + 15) * 0.16f) + 0.5f);
                                        this.O5.k(min2, f35, fr1.g(p32, 0.25f, f28, f16 - min2, min2), Math.min(f35, measuredHeight) - (((p34 * 22.0f) + 8.0f) * f26), y, y2, A, f37, o3(iArr8, q3(i29)));
                                    }
                                    i25 = i30 + 1;
                                    fArr2[i30] = (A * 0.95f) + f37;
                                    i26 = i32;
                                    i28 = i5 + max2;
                                    f27 = f16;
                                    i24 = i6;
                                    f5 = f14;
                                    min = f15;
                                    f22 = f17;
                                    f21 = f18;
                                    i27 = 2400;
                                    f28 = 0.3f;
                                }
                            }
                            i5 = i28;
                            f14 = f5;
                            f15 = min;
                            f18 = f21;
                            f16 = f27;
                            i25 = i30;
                            i28 = i5 + max2;
                            f27 = f16;
                            i24 = i6;
                            f5 = f14;
                            min = f15;
                            f22 = f17;
                            f21 = f18;
                            i27 = 2400;
                            f28 = 0.3f;
                        }
                        i24 += max2;
                        f27 = f27;
                        f19 = f6;
                        f20 = f29;
                        i25 = i25;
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
                    int i35 = 0;
                    int i36 = 0;
                    while (i35 < i8) {
                        if (i25 >= 2400) {
                            break;
                        }
                        int i37 = 0;
                        for (int i38 = 2400; i37 < i8 && i25 < i38; i38 = 2400) {
                            int i39 = iArr3[(i35 * i8) + i37];
                            int i40 = i39 >>> 24;
                            float f42 = min3;
                            if (i40 > 24) {
                                i36++;
                                int i41 = i36 * 13;
                                if (p3(i41 + 5) <= (((i40 * 0.7f) / 255.0f) + 0.3f) * f42) {
                                    float p35 = p3(i41 + 6);
                                    float p36 = p3(i41 + 7);
                                    float p37 = p3(i41 + 8);
                                    i = i8;
                                    float f43 = p35 - 0.5f;
                                    int i42 = i25;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f40 + i37;
                                    i3 = max2;
                                    i2 = i35;
                                    float f46 = p36 - 0.5f;
                                    float f47 = (f44 * f46) + f38 + i35;
                                    float f48 = f45 - f6;
                                    float f49 = f47 - f39;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < cm.M(1.0f)) {
                                        double d = p37 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f9 = (float) Math.sin(d);
                                        f10 = cos;
                                    } else {
                                        f9 = f49 / sqrt;
                                        f10 = f48 / sqrt;
                                    }
                                    float p38 = ((p3(i41 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z2) {
                                        f11 = 0.6f;
                                    } else {
                                        f11 = 1.0f;
                                    }
                                    float f50 = p38 * f11;
                                    float f51 = p37 * 0.05f;
                                    float f52 = f10;
                                    float min4 = (Math.min(f51, 0.09f) * this.P5) + f45;
                                    float y3 = y40.y(f46, 3.0f, f26, f41);
                                    float y4 = y40.y(f43, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        f12 = f51;
                                        f8 = max3;
                                        p3 = t3(min4, f47, y3, y4, max3, p3(i41 + 10)) * 1.08f;
                                        f7 = f26;
                                        f13 = f9;
                                        this.O5.k(min4, f47, fr1.g(p35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f47, measuredHeight) - (((p36 * 10.0f) + 6.0f) * f7), y3, y4, p3, f12, o3(iArr8, q3(i39)));
                                        edb edbVar5 = this.O5;
                                        float abs2 = (Math.abs(y3 - min4) * 1.35f) / p3;
                                        edbVar5.f(Math.max(-abs2, Math.min(abs2, f8)));
                                    } else {
                                        f12 = f51;
                                        f7 = f26;
                                        f13 = f9;
                                        f8 = max3;
                                        p3 = (p3(i41 + 10) * 0.2f) + 0.56f;
                                        this.O5.k(min4, f47, fr1.g(p35, 0.25f, 0.3f, f41 - min4, min4), Math.min(f47, measuredHeight) - (((p36 * 22.0f) + 8.0f) * f7), y3, y4, p3, f12, o3(iArr8, q3(i39)));
                                    }
                                    edb edbVar6 = this.O5;
                                    int i43 = edbVar6.D;
                                    int i44 = ((i43 + s) - 1) % edbVar6.c;
                                    edbVar6.x[i44] = f52 * f50;
                                    edbVar6.y[i44] = f13 * f50;
                                    i4 = i42 + 1;
                                    fArr2[i42] = (p3 * 0.95f) + f12;
                                    i37 += i3;
                                    i25 = i4;
                                    max3 = f8;
                                    f26 = f7;
                                    min3 = f42;
                                    i8 = i;
                                    max2 = i3;
                                    i35 = i2;
                                }
                            }
                            i = i8;
                            i2 = i35;
                            f7 = f26;
                            i3 = max2;
                            i4 = i25;
                            f8 = max3;
                            i37 += i3;
                            i25 = i4;
                            max3 = f8;
                            f26 = f7;
                            min3 = f42;
                            i8 = i;
                            max2 = i3;
                            i35 = i2;
                        }
                        int i45 = max2;
                        i35 += i45;
                        max3 = max3;
                        f26 = f26;
                        min3 = min3;
                        i8 = i8;
                        i25 = i25;
                        max2 = i45;
                    }
                    if (i25 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    Arrays.sort(fArr2, 0, i25);
                    int i46 = i25 - 1;
                    float f53 = i25;
                    this.X5 = fArr2[Math.min(i46, (int) (0.72f * f53))] * 1000.0f;
                    float f54 = fArr2[Math.min(i46, (int) (f53 * 0.95f))] * 1000.0f;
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
                    y2();
                    float f56 = this.Y5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new ux1(this, this.d2, cm.M(3.0f) + cm.M(12.0f), this.F2));
                    ofFloat.addListener(new sy1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final void e1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        ug7 ug7Var;
        zw1 zw1Var;
        if (this.L3 != null && (zw1Var = this.H3) != null && zw1Var.A4 && zw1Var.c() == this.L3.f1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.L3 != null && !z) || vr0.d(this.U, this.I3)) {
            ug7Var = this.L3;
        } else if (gl3.y(this.I3)) {
            ug7Var = this.e3;
        } else {
            ug7Var = null;
        }
        ug7 ug7Var2 = this.L3;
        if (ug7Var2 == null || z) {
            ug7Var2 = this.e3;
        }
        boolean u0 = u0(keyboardButton, ug7Var, ug7Var2, null);
        if (this.L3 != null && !z) {
            r1();
            M1(this.O3, true, false);
        } else {
            ug7 ug7Var3 = this.e3;
            if (ug7Var3 != null && ug7Var3.k.reply_markup.single_use) {
                if (u0) {
                    r1();
                } else {
                    k2(0, 0, true, true);
                }
                ep7.s1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.f1()).commit();
            }
        }
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.o(null, true, 0, 0, 0L);
        }
    }

    public final void e2(boolean z, boolean z2) {
        b9d b9dVar;
        if (this.M1 && (b9dVar = this.V1) != null) {
            if (this.W1 != z || !z2) {
                this.W1 = z;
                vl9 vl9Var = this.l1;
                float f = 1.0f;
                if (vl9Var != null) {
                    b9dVar.c(Math.round(Math.max(1.0f, (vl9Var.w - vl9Var.s) * vl9Var.r)));
                }
                if (z) {
                    cm.r(this.Z1);
                } else if (this.V1.c.hasFocus()) {
                    cm.w1(this.V1.c);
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
                    v(f);
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X1, f);
                    this.Y1 = ofFloat;
                    ofFloat.addUpdateListener(new qx1(this, (byte) 17));
                    this.Y1.setDuration(360L);
                    this.Y1.setInterpolator(i83.h);
                    this.Y1.start();
                }
                M2();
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

    public final void e3() {
        RectF rectF = this.r8;
        RectF rectF2 = this.q8;
        int[] iArr = this.U7;
        int[] iArr2 = this.V7;
        Bitmap bitmap = this.o8;
        if (bitmap != null) {
            bitmap.recycle();
            this.o8 = null;
        }
        jz1 jz1Var = this.j1;
        if (jz1Var != null && jz1Var.getWidth() > 0 && jz1Var.getHeight() > 0 && jz1Var.isShown()) {
            try {
                this.o8 = Bitmap.createBitmap(jz1Var.getWidth(), jz1Var.getHeight(), Bitmap.Config.ARGB_8888);
                jz1Var.draw(new Canvas(this.o8));
                jz1Var.getLocationInWindow(iArr2);
                getLocationInWindow(iArr);
                int i = iArr2[0] - iArr[0];
                rectF2.set(i, iArr2[1] - iArr[1], i + jz1Var.getWidth(), (iArr2[1] - iArr[1]) + jz1Var.getHeight());
                rectF.set(rectF2);
                if (jz1Var.a0) {
                    jz1Var.g(rectF);
                    float e = jz1Var.e();
                    rectF.left = e;
                    rectF.right = Math.max(e, jz1Var.f());
                    rectF.offset(rectF2.left, rectF2.top);
                }
            } catch (Throwable unused) {
                this.o8 = null;
            }
        }
    }

    public final void f0() {
        k9 = new WeakReference(this);
        l lVar = this.G2;
        l4b l4bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            l4bVar.addView(this.G2, zdf.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        l4bVar.addView(this.F2, zdf.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.M7 = nVar;
        l4bVar.addView(nVar, l4bVar.indexOfChild(this.F2), zdf.e(186, 186, 51));
    }

    public final sc f1() {
        sc scVar = new sc(getContext());
        Drawable drawable = (Drawable) scVar.b;
        scVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        cm.g3(new rc(scVar, (byte) 2), 160L);
        return scVar;
    }

    public final void f2(boolean z) {
        zw1 zw1Var;
        ns3 ns3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.v2) && (zw1Var = this.H3) != null && !zw1Var.B() && ((ns3Var = this.m1) == null || !ns3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.w6 != z2) {
            if (z2) {
                ep7.s1(this.U).Q1().b();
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
            scaleX.scaleY(f3).setInterpolator(i83.h).setDuration(420L).withEndAction(new xx1(this, z2, (byte) 1)).start();
            if (z2) {
                sc scVar = this.k2;
                Objects.requireNonNull(scVar);
                imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
                pr5 pr5Var = this.Q;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    this.Q = null;
                }
                if (ep7.e1().getInt("aihintshown", 0) < 3) {
                    pr5 pr5Var2 = new pr5(getContext(), 3);
                    this.Q = pr5Var2;
                    pr5Var2.r(true);
                    this.Q.v(on6.M0(2131754989, null));
                    setHintGlass(this.Q);
                    this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cm.M(4.0f));
                    addView(this.Q, zdf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    pr5 pr5Var3 = this.Q;
                    pr5Var3.u0 = new by1(this, pr5Var2, (byte) 1);
                    pr5Var3.d = 4000L;
                    pr5Var3.x();
                    ep7.e1().edit().putInt("aihintshown", ep7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            pr5 pr5Var4 = this.Q;
            if (pr5Var4 != null) {
                pr5Var4.f(true);
                this.Q = null;
            }
        }
    }

    public final void f3(long j) {
        long j2;
        i83 i83Var;
        ValueAnimator valueAnimator = this.J7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.J7.removeAllUpdateListeners();
            this.J7.cancel();
        }
        this.E7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.J7 = ofFloat;
        ofFloat.addUpdateListener(new qx1(this, (byte) 0));
        this.J7.setStartDelay(j);
        ValueAnimator valueAnimator2 = this.J7;
        if (this.n8) {
            j2 = 250;
        } else {
            j2 = 200;
        }
        valueAnimator2.setDuration(j2);
        ValueAnimator valueAnimator3 = this.J7;
        if (this.n8) {
            i83Var = i83.j;
        } else {
            i83Var = i83.h;
        }
        valueAnimator3.setInterpolator(i83Var);
        this.J7.addListener(new ty1(this, (byte) 14));
        this.J7.start();
    }

    public final void g0() {
        if (this.h1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.h1 = b6Var;
            b6Var.setClipChildren(false);
            this.h1.setVisibility(8);
            this.q2.addView(this.h1, zdf.c(44.0f, -1));
            this.h1.setOnTouchListener(new s8((byte) 26));
            b6 b6Var2 = this.h1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.c2 = slideTextView;
            b6Var2.addView(slideTextView, zdf.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(cm.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            i12 i12Var = new i12(this, getContext());
            this.d2 = i12Var;
            linearLayout2.addView(i12Var, zdf.t(28, 28, 16, 0, 0, 0, 0));
            this.d2.e(k0());
            this.d2.setOnClickListener(new tx1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            m12 m12Var = new m12(this, getContext());
            this.c1 = m12Var;
            linearLayout3.addView(m12Var, zdf.t(-1, -1, 16, 6, 0, 0, 0));
            this.h1.addView(this.d, zdf.e(-1, -1, 16));
        }
    }

    public final float g1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.W8.f;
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
        return frameLayout.getHeight() - cm.M(44.0f);
    }

    public final void g2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.Q2 && this.N0 != null && getWidth() != 0) {
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                editable = yz1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.T3 == null && !Z0()) {
                if (z) {
                    str = "airewritehint_on_";
                } else {
                    str = "airewritehint_off_";
                }
                StringBuilder sb = new StringBuilder(str);
                long j = i9;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        i9 = j;
                    } catch (Exception unused) {
                        j = 1;
                        i9 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences e1 = ep7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    pr5 pr5Var = this.I6;
                    if (pr5Var == null || !pr5Var.c0 || this.J6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.J6 = z;
                        pr5 pr5Var2 = this.I6;
                        if (pr5Var2 != null) {
                            pr5Var2.f(true);
                            this.I6 = null;
                        }
                        pr5 pr5Var3 = new pr5(getContext(), 3);
                        this.I6 = pr5Var3;
                        pr5Var3.s(13.0f);
                        setHintGlass(pr5Var3);
                        pr5Var3.r(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        pr5Var3.v(cm.V2(on6.M0(i, null)));
                        addView(pr5Var3, zdf.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        y1(pr5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.y(this, pr5Var3, (byte) 1));
                        pr5Var3.u0 = new by1(this, pr5Var3, (byte) 0);
                        pr5Var3.d = 3500L;
                        pr5Var3.x();
                    }
                }
            }
        }
    }

    public final void g3(boolean z) {
        float f;
        float f2;
        jz1 jz1Var = this.j1;
        if (jz1Var != null && (jz1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
            if (!z && !this.M1) {
                f = 56.0f;
            } else {
                f = 45.0f;
            }
            int M = cm.M(f);
            if (!z && !this.M1) {
                f2 = 8.0f;
            } else {
                f2 = 5.0f;
            }
            int M2 = cm.M(f2);
            if (layoutParams.leftMargin != M || layoutParams.rightMargin != M2) {
                layoutParams.leftMargin = M;
                layoutParams.rightMargin = M2;
                this.j1.setLayoutParams(layoutParams);
            }
        }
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

    public ex1 getBotWebViewButton() {
        if (this.o0 == null) {
            ex1 ex1Var = new ex1(getContext());
            this.o0 = ex1Var;
            ex1Var.setVisibility(8);
            X();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, zdf.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return 0;
        }
        return yz1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.R2 != null) {
            if (!TextUtils.isEmpty(this.N2)) {
                return this.N2;
            }
            return null;
        } else if (this.I0 != null && N0()) {
            return this.I0.getText();
        } else {
            return null;
        }
    }

    @Override
    public float getEditFieldBottomOffset() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) yz1Var.getLayoutParams()).bottomMargin - cm.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return null;
        }
        return yz1Var.getText();
    }

    public ug7 getEditingMessageObject() {
        return this.R2;
    }

    public long getEffectId() {
        return this.y8;
    }

    public View getEmojiButton() {
        return this.U0;
    }

    public int getEmojiPadding() {
        return this.s3;
    }

    public i84 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override
    public CharSequence getFieldText() {
        if (this.I0 != null && N0()) {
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
        m12 m12Var = this.c1;
        if (m12Var != null && m12Var.a) {
            return m12Var.d;
        }
        return 0L;
    }

    public ug7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return cm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yz1Var.getLayoutParams();
        int paddingTop = this.I0.getPaddingTop();
        return Math.max(cm.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return 0;
        }
        try {
            return yz1Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            pj4.g(e, true);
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

    public ij7 getSendMessageSuggestionParams() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.B5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.p7();
        }
        return 0L;
    }

    public zoa getSenderSelectView() {
        return this.t0;
    }

    public l4b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((t3b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.getMessagesController().M1(zw1Var.a());
        }
        return ep7.s1(this.U).M1(this.I3);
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
        tL_textWithEntities.entities = l47.d0(ztc.w0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.X8.e;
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

    public qoc getTrendingStickersAlert() {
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
            this.I8 = i;
            this.J8 = SystemClock.uptimeMillis();
            return this.n5;
        } else if (SystemClock.uptimeMillis() - this.J8 < 700) {
            return this.I8;
        } else {
            return 0.0f;
        }
    }

    public final void h0() {
        if (this.B2 == null && this.H3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231506).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231507).mutate();
            int i = j6c.Fl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f6c f6cVar = this.N4;
            m7c.x(this, mutate, i, f6cVar, mode);
            m7c.x(this, mutate2, j6c.Uf, f6cVar, mode);
            pq2 pq2Var = new pq2(mutate, mutate2);
            hz1 hz1Var = new hz1(this, getContext());
            this.B2 = hz1Var;
            hz1Var.setImageDrawable(pq2Var);
            this.B2.setVisibility(8);
            this.B2.setContentDescription(on6.M0(2131745452, null));
            this.B2.setScaleType(ImageView.ScaleType.CENTER);
            hz1 hz1Var2 = this.B2;
            int i2 = j6c.c6;
            m7c.R(hz1Var2, j6c.c0(L0(i2), 1, -1), null, m7c.M(i2), f6cVar);
            this.q2.addView(this.B2, 2, zdf.e(44, 44, 85));
            this.B2.setOnClickListener(new tx1(this, (byte) 7));
            this.B2.setTranslationX(0.0f);
        }
    }

    public final void h2() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null && dg2.V(zw1Var.e)) {
            d51.b0(zw1Var).f(ep7.s1(this.U).q4.r1.f(), new ox1(this, (byte) 15)).j();
        }
    }

    public final float h3() {
        return i83.f.getInterpolation(Utilities.i((((float) (SystemClock.uptimeMillis() - this.m8)) - 60.0f) / 220.0f, 1.0f, 0.0f));
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.t0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new ld0((f6c) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.p0(cm.M(28.0f));
            paint.setStrokeWidth(cm.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(on6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.t0 = view;
            view.setOnClickListener(new tx1(this, (byte) 2));
            this.t0.setVisibility(8);
            this.q2.addView(this.t0, zdf.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        long j;
        float audioLeft;
        float audioRight;
        l(false);
        s8d s8dVar = this.u1;
        if (s8dVar != null) {
            s8dVar.j("destroy", true);
            v8d v8dVar = s8dVar.h;
            if (v8dVar != null) {
                cm.E2(v8dVar);
                s8dVar.h = null;
            }
            j8d j8dVar = s8dVar.R;
            if (j8dVar != null) {
                cm.E2(j8dVar);
                s8dVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.i0(this.t1);
        }
        ns3 ns3Var = this.m1;
        if (ns3Var != null) {
            DictationAsr.i0(ns3Var.q0);
            ns3Var.o();
            vt3 vt3Var = ns3Var.I;
            if (vt3Var != null) {
                vt3Var.a();
            }
            dd2 dd2Var = ns3Var.e0;
            if (dd2Var != null) {
                dd2Var.f = null;
            }
            cm.E2(ns3Var.s);
            cm.E2(ns3Var.w);
            this.m1 = null;
        }
        vl9 vl9Var = this.l1;
        if (vl9Var != null) {
            vl9Var.W = true;
            b0d b0dVar = vl9Var.n;
            if (b0dVar != null) {
                b0dVar.t0(false);
                vl9Var.n.l0();
                vl9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            l47 d0 = l47.d0(this.U);
            long j2 = this.I3;
            zw1 zw1Var = this.H3;
            if (zw1Var != null && zw1Var.A4) {
                j = zw1Var.c();
            } else {
                j = 0;
            }
            vl9 vl9Var2 = this.l1;
            if (vl9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = vl9Var2.getAudioLeft();
            }
            float f = audioLeft;
            vl9 vl9Var3 = this.l1;
            if (vl9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = vl9Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.Q2 = true;
        v18.f(this.U).n(this, v18.n2);
        v18.f(this.U).n(this, v18.q2);
        v18.f(this.U).n(this, v18.r2);
        v18.f(this.U).n(this, v18.o2);
        v18.f(this.U).n(this, v18.Z5);
        v18.f(this.U).n(this, v18.p2);
        v18.f(this.U).n(this, v18.m2);
        v18.f(this.U).n(this, v18.s);
        v18.f(this.U).n(this, v18.t2);
        v18.f(this.U).n(this, v18.v2);
        v18.f(this.U).n(this, v18.g2);
        v18.f(this.U).n(this, v18.B0);
        v18.f(this.U).n(this, v18.K);
        v18.f(this.U).n(this, v18.p1);
        v18.f(this.U).n(this, v18.u2);
        v18.f(this.U).n(this, v18.U2);
        v18.f(this.U).n(this, v18.b3);
        v18.f(this.U).n(this, v18.k5);
        v18.f(this.U).n(this, v18.T3);
        v18.e().n(this, v18.n4);
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.z();
        }
        iy1 iy1Var = this.L0;
        if (iy1Var != null) {
            cm.r(iy1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cm.f3(new p9(this.G3, (byte) 1));
        }
        l4b l4bVar = this.e2;
        if (l4bVar != null) {
            l4bVar.setDelegate(null);
        }
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
    }

    public boolean i2(Runnable runnable) {
        return false;
    }

    public final boolean i3() {
        if (this.g1 && this.W2) {
            return true;
        }
        return false;
    }

    public final void j(TLRPC.Document document) {
        l47.d0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        s02 s02Var = this.Y0;
        if (s02Var != null && document != null) {
            boolean isEmpty = s02Var.m1.isEmpty();
            s02Var.W();
            if (isEmpty) {
                s02Var.X(false);
            }
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.x3) {
            q0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.K1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void j2() {
        k2(1, 0, true, true);
    }

    public final long j3(String str, Runnable runnable) {
        long j;
        hq1 hq1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        try {
            if (!this.x3 && this.T3 != null) {
                D1();
                if (runnable == null) {
                    j = 420;
                    if (!this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
                        this.a2 = 0L;
                        this.G1 = true;
                        G();
                    }
                    hq1Var = new hq1(this, str, runnable, (byte) 6);
                    if (j > 0 && runnable != null) {
                        hq1Var.run();
                        return j;
                    }
                    cm.g3(hq1Var, j);
                    return j;
                }
            }
            G();
            hq1Var = new hq1(this, str, runnable, (byte) 6);
            if (j > 0) {
            }
            cm.g3(hq1Var, j);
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

    public final void k(TLRPC.Document document) {
        a0();
        s02 s02Var = this.Y0;
        int i = s02Var.g1;
        l47.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = s02Var.n1.isEmpty();
        s02Var.n1 = l47.d0(i).j0(0, true);
        a84 a84Var = s02Var.C0;
        if (a84Var != null) {
            a84Var.f();
        }
        if (isEmpty) {
            s02Var.X(false);
        }
    }

    public final boolean k0() {
        if (this.o1) {
            if (!this.W2 || !this.g1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k1() {
        this.b3 = true;
        s8d s8dVar = this.u1;
        if (s8dVar != null) {
            s8dVar.j("chat paused", true);
        }
        if (k0() && this.x3) {
            o0();
        }
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        iy1 iy1Var = new iy1(this, (byte) 10);
        this.i7 = iy1Var;
        cm.g3(iy1Var, 500L);
    }

    public final void k2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            ro roVar = this.C4;
            iz1 iz1Var = this.P4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.G3 == null && this.Y0 == null) {
                        return;
                    }
                    a0();
                }
                if (i2 == 0) {
                    x();
                    if (this.a1) {
                        this.Y0.getVisibility();
                    }
                    this.Y0.setVisibility(0);
                    this.a1 = true;
                    p02 p02Var = this.z2;
                    if (p02Var != null && p02Var.getVisibility() != 8) {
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
                    s02 s02Var = this.Y0;
                    if (s02Var != null && s02Var.getVisibility() != 8) {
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
                    ep7.s1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = ep7.d1().getInt("kbd_height_land3", cm.M(f));
                    this.q3 = i5;
                }
                Point point = cm.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                zw1 zw1Var = this.H3;
                if (zw1Var != null && zw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zw1Var.getParentLayout()).t(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                p02 p02Var2 = this.z2;
                if (p02Var2 != null) {
                    p02Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.U8 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cm.E) {
                    cm.w1(this.I0);
                }
                l4b l4bVar = this.e2;
                if (l4bVar != null) {
                    this.s3 = i5;
                    l4bVar.requestLayout();
                    Q1(true, true);
                    u2(true);
                    n1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        iy1 iy1Var = new iy1(this, (byte) 1);
                        if (this.w) {
                            this.x = iy1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.Z0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.U8 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.Z0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new v5(this, iy1Var, (byte) 10));
                            cm.g3(iz1Var, 50L);
                            roVar.d();
                        }
                        requestLayout();
                    }
                }
                hod hodVar = this.U8;
                if (hodVar != null) {
                    ((kod) hodVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    Q1(false, true);
                }
                this.X2 = -1;
                s02 s02Var2 = this.Y0;
                if (s02Var2 != null) {
                    if (i == 2 && !cm.D && !cm.E) {
                        this.y4 = false;
                        c12 c12Var = this.R3;
                        if (c12Var != null) {
                            c12Var.h(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (this.a3 && !this.r3 && !this.r4) {
                        this.a1 = true;
                        this.g4 = 0;
                        s02Var2.setShowing(false);
                        jy1 jy1Var = new jy1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            hod hodVar2 = this.U8;
                            s02 s02Var3 = this.Y0;
                            if (hodVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(s02Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(s02Var3, property, s02Var3.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            roVar.d();
                            this.Z0.addListener(new v5(this, jy1Var, (byte) 11));
                        } else {
                            z3 = false;
                            this.x = jy1Var;
                        }
                        cm.g3(iz1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        c12 c12Var2 = this.R3;
                        if (c12Var2 != null) {
                            c12Var2.h(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    }
                    this.a1 = z5;
                }
                p02 p02Var3 = this.z2;
                if (p02Var3 != null && p02Var3.getVisibility() == 0) {
                    if (i != 2 || cm.D || cm.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            hod hodVar3 = this.U8;
                            p02 p02Var4 = this.z2;
                            if (hodVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(p02Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(p02Var4, property, p02Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new ry1(this, i, b));
                            roVar.d();
                            cm.g3(iz1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    ep7.s1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.f1()).apply();
                }
                u2(true);
                hod hodVar4 = this.U8;
                if (hodVar4 != null) {
                    ((kod) hodVar4).i(z2);
                }
            }
            if (this.p4 || this.q4) {
                P(true);
            }
            if (this.r4 && i != 1) {
                z4 = false;
                c2(false, false, false, true);
            } else {
                z4 = false;
            }
            z2(z4);
            I();
        }
    }

    public final void k3() {
        String str;
        qt3 qt3Var;
        if (this.u1 != null && !this.S && !gl3.B(this.I3)) {
            ?? obj = new Object();
            s8d s8dVar = this.u1;
            di2 di2Var = new di2(obj, (byte) 15);
            if (s8dVar.Q && s8dVar.c == 2) {
                if (s8dVar.L != null) {
                    s8dVar.h(true);
                }
                if (!ep7.e1().getBoolean("voice_field_save_text", true)) {
                    di2Var.a(null);
                } else {
                    n7 n7Var = s8dVar.e0;
                    if (n7Var == null && s8dVar.m0 == null && (qt3Var = s8dVar.f) != null) {
                        s8dVar.f = null;
                        if (bpf.a == s8dVar) {
                            bpf.a = null;
                        }
                        es3 es3Var = s8dVar.d;
                        if (es3Var != null) {
                            es3Var.d();
                        }
                        s8dVar.K = qt3Var;
                        s8dVar.L = di2Var;
                        qt3Var.p();
                        cm.g3(s8dVar.M, 1200L);
                        pj4.b("VoiceLive: field: sent while listening, waiting for the last words");
                    } else {
                        if (n7Var != null && n7Var.getText() != null) {
                            str = s8dVar.e0.getText().toString();
                        } else {
                            str = s8dVar.n;
                        }
                        di2Var.a(s8dVar.o(0L, -1L, str));
                    }
                }
                MediaController.x().L1 = obj;
            }
        }
    }

    public final void l(boolean z) {
        zw1 zw1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        iz1 iz1Var = this.F6;
        if (iz1Var != null) {
            cm.r(iz1Var);
            this.F6 = null;
        }
        this.D6 = false;
        oc ocVar = this.A6;
        if (ocVar != null) {
            ocVar.e(false);
        }
        n();
        if (z && (zw1Var = this.H3) != null) {
            d51.b0(zw1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
        }
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.g7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final void l1() {
        yz1 yz1Var;
        this.b3 = false;
        if (ep7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cm.g3(new iy1(this, (byte) 4), jArr[i]);
            }
        }
        iy1 iy1Var = this.i7;
        if (iy1Var != null) {
            cm.r(iy1Var);
            this.i7 = null;
        }
        if (!M0() || !A()) {
            getVisibility();
            if (this.d3 && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
                this.d3 = false;
                c12 c12Var = this.R3;
                if (c12Var != null) {
                    c12Var.J0();
                }
                if (this.J2 == 0 && (yz1Var = this.I0) != null) {
                    yz1Var.requestFocus();
                }
                cm.H3(this.I0);
                if (!cm.D && !this.r3 && !cm.E) {
                    this.c4 = true;
                    iz1 iz1Var = this.j4;
                    cm.r(iz1Var);
                    cm.g3(iz1Var, 100L);
                }
            }
        }
    }

    public final void l2() {
        c12 c12Var = this.R3;
        if ((c12Var == null || !c12Var.d()) && gl3.y(this.I3)) {
            TLRPC.Chat M0 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
            d51 b0 = d51.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (dg2.p(M0)) {
                sb.append(on6.M0(2131745205, null));
            }
            if (dg2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745202, null));
            }
            if (dg2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745203, null));
            }
            if (dg2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745206, null));
            }
            if (dg2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745207, null));
            }
            if (dg2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745201, null));
            }
            if (dg2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745204, null));
            }
            if (dg2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.M0(2131745208, null));
            }
            b0.G(2131624132, 3, on6.a0("SendPlainTextRestrictionHint", null, 2131745190, sb.toString())).j();
        }
    }

    public final boolean l3() {
        yz1 yz1Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((yz1Var = this.I0) == null || yz1Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final long m() {
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            return zw1Var.a();
        }
        return this.I3;
    }

    public final void m0() {
        int i;
        b6 b6Var = this.h1;
        if (b6Var != null && (b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
            if (k0()) {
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

    public final boolean m1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.m1(android.view.View):boolean");
    }

    public final void m2(boolean z) {
        boolean z2;
        float f;
        float f2;
        long j;
        zw1 zw1Var;
        ns3 ns3Var = this.m1;
        boolean z3 = true;
        if (ns3Var != null && ns3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.v2 || z) && (zw1Var = this.H3) != null && !zw1Var.B() && this.R2 == null)) {
            ep7.s1(this.U);
            boolean z4 = g31.a;
        } else {
            z3 = false;
        }
        if (this.x6 == z3) {
            return;
        }
        this.x6 = z3;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        ViewPropertyAnimator animate = imageView.animate();
        float f3 = 1.0f;
        if (z3) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z3) {
            f2 = 1.0f;
        } else if (z2) {
            f2 = 0.85f;
        } else {
            f2 = 0.6f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z3) {
            if (z2) {
                f3 = 0.85f;
            } else {
                f3 = 0.6f;
            }
        }
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(i83.h);
        if (!z2 && !this.y6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new xx1(this, z3, (byte) 2)).start();
    }

    public final void m3(int i) {
        byte b;
        if (!this.o1) {
            if (this.u1 != null || ep7.e1().getBoolean("asr_live_text", true)) {
                s8d s8dVar = this.u1;
                if (s8dVar != null && s8dVar.Q && ((b = s8dVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        cm.f3(new ox1(this, (byte) 11));
                        return;
                    }
                    s8dVar.j("field: record state " + i, true);
                } else if (s8dVar != null && s8dVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        s8dVar.j("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (s8dVar != null) {
                        s8dVar.j("record state " + i, true);
                    }
                } else {
                    cm.f3(new ox1(this, (byte) 11));
                }
            }
        }
    }

    public final void n() {
        oc ocVar = this.A6;
        if (ocVar != null && ocVar.d) {
            ocVar.d = false;
            ocVar.d();
        }
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (!this.x3 && ((recordCircle = this.F2) == null || !ChatActivityEnterView.this.m5)) {
            return;
        }
        this.x3 = false;
        this.a2 = 0L;
        this.G1 = true;
        try {
            E2(2, true);
            this.G1 = false;
            cm.g3(new iy1(this, (byte) 18), 120L);
        } catch (Throwable th) {
            this.G1 = false;
            throw th;
        }
    }

    public final void n1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        c12 c12Var = this.R3;
        if (c12Var != null) {
            c12Var.m1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.M(72.0f);
            boolean z = this.Z3;
            fo0 fo0Var = this.X8;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        fo0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.Z3 = true;
                if (this.Y3) {
                    fo0Var.a(true, false);
                }
            }
        }
    }

    public final boolean n2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || ep7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        pr5 pr5Var = new pr5(getContext(), 3);
        this.R = pr5Var;
        pr5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(on6.a0(null, null, 2131743942, lw4.h(this.U, this.I3)));
        this.R.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cm.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, zdf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        pr5 pr5Var2 = this.R;
        pr5Var2.u0 = new iy1(this, (byte) 3);
        pr5Var2.d = 8000L;
        pr5Var2.x();
        ep7.e1().edit().putInt("channelsuggesthint2", ep7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void n3() {
        if ((this.u1 != null || zof.a()) && !this.Q2 && !this.o1) {
            F0().v();
        }
    }

    public final ValueAnimator o(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new qx1(this, (byte) 12));
        return ofFloat;
    }

    public final void o0() {
        yz1 yz1Var;
        j0();
        ns3 ns3Var = this.m1;
        boolean z = true;
        if (ns3Var != null && ns3Var.s0 && ns3Var.r == 1) {
            ns3Var.w();
        }
        yz1 yz1Var2 = this.I0;
        if (yz1Var2 != null && yz1Var2.length() > 0) {
            uy1 uy1Var = this.Q4;
            uy1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = uy1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.y2();
            if (this.E0) {
                f = 0.5f;
            }
            uy1 uy1Var2 = this.S4;
            uy1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = uy1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.y2();
        }
        if (!this.x3 || (yz1Var = this.I0) == null || yz1Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            n0();
            this.X6 = false;
            xy1 xy1Var = this.U0;
            if (xy1Var != null) {
                xy1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void o1() {
        long j;
        ep7.e1().edit().putInt("aihintshown", 3).apply();
        ep7.s1(this.U).Q1().b();
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            j = zw1Var.a();
        } else {
            j = this.I3;
        }
        if (this.v2) {
            if (this.w2 != null) {
                a1 a1Var = new a1(getContext(), this.N4);
                a1Var.j1(this.w2);
                a1Var.e2 = new my1(this, (byte) 1);
                ny1 ny1Var = new ny1(this, j, (byte) 0);
                a1Var.f2 = j;
                a1Var.i2 = ny1Var;
                a1Var.show();
                return;
            }
            return;
        }
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return;
        }
        p1(yz1Var.getText(), new my1(this, (byte) 2));
    }

    public final void o2(boolean z, boolean z2) {
        boolean z3;
        if (this.y2 != null && !this.X3 && getVisibility() == 0) {
            vy1 vy1Var = this.i1;
            if ((vy1Var == null || vy1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.r3 && !W0()) {
                q1();
                iy1 iy1Var = this.c0;
                if (iy1Var != null) {
                    cm.r(iy1Var);
                }
                iy1 iy1Var2 = new iy1(this, (byte) 19);
                this.c0 = iy1Var2;
                cm.g3(iy1Var2, 200L);
                return;
            }
            this.Y3 = true;
            this.X3 = true;
            if (this.Z3) {
                this.X8.a(true, z);
                if (z3) {
                    yz1 yz1Var = this.I0;
                    if (yz1Var != null) {
                        yz1Var.requestFocus();
                    }
                    q1();
                    return;
                }
                return;
            }
            return;
        }
        vy1 vy1Var2 = this.i1;
        if ((vy1Var2 == null || vy1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
            q1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oz1 oz1Var = this.u0;
        if (oz1Var != null) {
            oz1Var.e = false;
            oz1Var.dismiss();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w0(canvas, true);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.x3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = cm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            O0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wz1 wz1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.K8 != -1 && (wz1Var = this.q0) != null) {
            ug6 ug6Var = (ug6) wz1Var.c.getLayoutManager();
            if (ug6Var != null) {
                ug6Var.g1(this.K8, this.L8);
            }
            this.K8 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        vy1 vy1Var = this.r2;
        int measuredHeight = vy1Var.getMeasuredHeight();
        dr0 dr0Var = this.p0;
        ImageView imageView2 = this.V0;
        xy1 xy1Var = this.U0;
        if (dr0Var != null && dr0Var.getTag() != null) {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams();
            int M = cm.M(10.0f);
            dr0 dr0Var2 = this.p0;
            if (dr0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = dr0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = cm.M(10.0f);
                dr0 dr0Var3 = this.p0;
                if (dr0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = dr0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) yz1Var.getLayoutParams();
                int M3 = cm.M(57.0f);
                dr0 dr0Var4 = this.p0;
                if (dr0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = dr0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            uz9 uz9Var = this.u2;
            if (uz9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) uz9Var.getLayoutParams();
                int M4 = cm.M(57.0f);
                dr0 dr0Var5 = this.p0;
                if (dr0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = dr0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            zoa zoaVar = this.t0;
            if (zoaVar != null && zoaVar.getVisibility() == 0) {
                int i3 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams()).leftMargin = cm.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cm.M(7.0f) + i3;
                }
                yz1 yz1Var2 = this.I0;
                if (yz1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) yz1Var2.getLayoutParams()).leftMargin = cm.M(54.0f) + i3;
                }
                uz9 uz9Var2 = this.u2;
                if (uz9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) uz9Var2.getLayoutParams()).leftMargin = cm.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) xy1Var.getLayoutParams()).leftMargin = cm.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = cm.M(3.0f);
                }
                yz1 yz1Var3 = this.I0;
                if (yz1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) yz1Var3.getLayoutParams()).leftMargin = cm.M(50.0f);
                }
                uz9 uz9Var3 = this.u2;
                if (uz9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) uz9Var3.getLayoutParams()).leftMargin = cm.M(50.0f);
                }
            }
        }
        v2();
        super.onMeasure(i, i2);
        ex1 ex1Var = this.o0;
        if (ex1Var != null) {
            dr0 dr0Var6 = this.p0;
            if (dr0Var6 != null) {
                ex1Var.setMeasuredButtonWidth(dr0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cm.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && vy1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.l2;
                } else {
                    imageView = this.m2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + vy1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(i83.h).setDuration(420L).start();
            }
            pr5 pr5Var = this.Q;
            if (pr5Var != null) {
                pr5Var.setTranslationY((pr5Var.getTranslationY() + vy1Var.getMeasuredHeight()) - measuredHeight);
                wz8.u(this.Q.animate().translationY(0.0f), i83.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.r4) {
            b2(0, false);
            this.Y0.r(false);
            c2(false, false, false, true);
        }
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            ArrayList arrayList = jz1Var.w;
            if (jz1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            jz1Var.i0 = -1;
            arrayList.clear();
            i1d i1dVar = jz1Var.x;
            if (i1dVar != null) {
                i1dVar.cancel(true);
                jz1Var.x = null;
            }
            jz1Var.invalidate();
        }
    }

    public final ValueAnimator p(boolean z) {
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof j12) && SystemClock.uptimeMillis() > this.K1) {
            j12 j12Var = (j12) getSendButtonInternal();
            j12Var.t0.e(true, 0.0f);
            j12Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.j9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(cm.U1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(cm.U1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(cm.U1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void p0() {
        boolean z;
        if (this.n1 && !this.Q2 && !this.x3) {
            ns3 ns3Var = this.m1;
            if (ns3Var == null || !ns3Var.q()) {
                if (this.D0 && !this.f9 && w4f.a(getContext())) {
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

    public final void p1(CharSequence charSequence, yvc yvcVar) {
        long j;
        boolean z;
        if (this.I0 == null) {
            return;
        }
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            j = zw1Var.a();
        } else {
            j = this.I3;
        }
        boolean z2 = false;
        if (qc.b(this.U, m()) != null) {
            z = true;
        } else {
            z = false;
        }
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new oy1(this, z, (byte) 0);
        a1Var.k1(charSequence);
        a1Var.S2 = new iy1(this, (byte) 24);
        a1Var.d2 = new py1(this, yvcVar, (byte) 0);
        if (this.R2 != null) {
            z2 = true;
        }
        a1Var.i1(j, z2, new ny1(this, j, (byte) 1));
        a1Var.show();
    }

    public final void p2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.b5);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(i83.h);
        ofFloat2.setDuration(250L);
        boolean z = hwa.a;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        n3();
    }

    public final void q() {
        float min;
        float i;
        ei9 ei9Var;
        ei9 ei9Var2;
        ei9 ei9Var3 = this.k1;
        if (ei9Var3 != null && ei9Var3.getAnimatedDrawable() == this.G5) {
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
                float M = cm.M(12.0f);
                this.k1.setPivotX(ei9Var.getWidth() / 2.0f);
                this.k1.setPivotY((ei9Var2.getHeight() / 2.0f) + M);
                this.k1.setRotation(f4);
                if (this.l1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + cm.M(3.0f);
                    vl9 vl9Var = this.l1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    edb edbVar = vl9Var.L0;
                    edbVar.S = sin;
                    edbVar.T = cos;
                    vl9Var.invalidate();
                }
            }
        }
    }

    public final void q0(boolean z, boolean z2) {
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
        ofFloat.addUpdateListener(new qx1(this, (byte) 14));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(i83.g);
        this.V6.start();
    }

    public void q1() {
        if ((!M0() || !A()) && !org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            c12 c12Var = this.R3;
            if (c12Var != null) {
                c12Var.J0();
            }
            yz1 yz1Var = this.I0;
            if (yz1Var != null && !cm.H3(yz1Var)) {
                this.I0.clearFocus();
                this.I0.requestFocus();
            }
        }
    }

    public final boolean q2() {
        TLRPC.EncryptedChat encryptedChat;
        zw1 zw1Var = this.H3;
        if (zw1Var != null) {
            encryptedChat = zw1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && cm.Y0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    public final boolean r0() {
        ns3 ns3Var;
        yz1 yz1Var;
        if (!this.c7) {
            if (this.o1 && (ns3Var = this.m1) != null && ns3Var.r() && !this.x3) {
                if ((!this.m1.s() || this.m1.r == 2) && (yz1Var = this.I0) != null && yz1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1() {
        int i;
        if (!M0() || !A()) {
            zw1 zw1Var = this.H3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(zw1Var)) {
                if (!cm.D && !cm.E && ((zw1Var == null || !zw1Var.isInBubbleMode()) && !this.b3)) {
                    i = 2;
                } else {
                    i = 0;
                }
                k2(i, 0, true, true);
                c12 c12Var = this.R3;
                if (c12Var != null) {
                    c12Var.J0();
                }
                yz1 yz1Var = this.I0;
                if (yz1Var != null) {
                    yz1Var.requestFocus();
                }
                cm.H3(this.I0);
                if (this.b3) {
                    this.d3 = true;
                } else if (!cm.D && !this.r3 && !cm.E) {
                    if (zw1Var == null || !zw1Var.isInBubbleMode()) {
                        this.c4 = true;
                        s02 s02Var = this.Y0;
                        if (s02Var != null) {
                            s02Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        iz1 iz1Var = this.j4;
                        cm.r(iz1Var);
                        cm.g3(iz1Var, 100L);
                    }
                }
            }
        }
    }

    public final void r2() {
        boolean z;
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            if (qc.b(this.U, m()) != null) {
                z = true;
            } else {
                z = false;
            }
            oc ocVar = this.A6;
            if (ocVar == null) {
                if (z) {
                    ocVar = new oc(gz1Var);
                    this.A6 = ocVar;
                    gz1Var.k0 = ocVar;
                    gz1Var.m0 = this;
                } else {
                    return;
                }
            }
            if (ocVar.b != z) {
                ocVar.b = z;
                ocVar.d();
            }
            if (z) {
                D0();
            }
        }
    }

    public final AnimatorSet r3() {
        ez1 ez1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (z && (ez1Var = this.f1) != null) {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            ez1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(ez1Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(ez1Var, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(ez1Var, property, 0.6f, 1.0f));
            animatorSet.addListener(new fa1(ez1Var, (byte) 11));
        } else {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, property, 0.6f, 1.0f));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(i83.g);
        return animatorSet;
    }

    public final void s(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        bi9 bi9Var;
        boolean z3 = true;
        if (!this.g1 && this.l1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d6 = z2;
        boolean z4 = this.M1;
        vc vcVar = this.Z1;
        if (z4 == z2) {
            if (z2) {
                if (this.V1 != null) {
                    e2(false, false);
                    X1(z);
                    cm.r(vcVar);
                    cm.g3(vcVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = cm.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = cm.M(6.0f);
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
        layoutParams.leftMargin = cm.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = cm.M(f2);
        this.l1.setLayoutParams(layoutParams);
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jz1Var.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = cm.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = cm.M(f4);
            this.j1.setLayoutParams(layoutParams2);
        }
        ei9 ei9Var = this.k1;
        if (ei9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ei9Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    bi9 bi9Var2 = new bi9(2131623977, cm.M(28.0f), cm.M(28.0f), false, null);
                    this.G5 = bi9Var2;
                    bi9Var2.F(true);
                }
                bi9Var = this.G5;
            } else {
                bi9Var = this.H5;
            }
            if (bi9Var != null && this.k1.getAnimatedDrawable() != bi9Var) {
                this.k1.setAnimation(bi9Var);
                if (bi9Var == this.G5) {
                    z3 = false;
                }
                bi9Var.q0 = z3;
                F2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = cm.M(44.0f);
        }
        layoutParams4.height = M;
        this.i1.setLayoutParams(layoutParams4);
        vy1 vy1Var = this.i1;
        if (z2) {
            i3 = cm.M(44.0f);
        } else {
            i3 = 0;
        }
        vy1Var.setMinimumHeight(i3);
        if (z2) {
            this.l1.setNewStyleDelegate(new lz1(this));
            if (this.V1 == null) {
                b9d b9dVar = new b9d(getContext(), this.N4, new mz1(this));
                this.V1 = b9dVar;
                this.i1.addView(b9dVar, zdf.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            e2(false, false);
            X1(z);
            cm.r(vcVar);
            cm.g3(vcVar, 700L);
            return;
        }
        X1(false);
        this.l1.setNewStyleDelegate(null);
        b9d b9dVar2 = this.V1;
        if (b9dVar2 != null) {
            this.i1.removeView(b9dVar2);
            this.V1 = null;
        }
    }

    public final void s0() {
        float f;
        dd2 H0;
        int[] iArr;
        int[] iArr2;
        if (this.G2 != null) {
            if (k0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (H0 = H0()) != null) {
                    this.G2.getLocationInWindow(this.d9);
                    H0.getLocationInWindow(this.e9);
                    f = Math.min(0.0f, (((H0.getInputBubbleTop() + iArr2[1]) - cm.M(8.0f)) - cm.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
                    if (Math.abs(f - this.c9) >= 0.5f && (f != 0.0f || this.c9 == 0.0f)) {
                        return;
                    }
                    this.c9 = f;
                    this.G2.setTranslationY(this.f6 + this.g6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.c9) >= 0.5f) {
            }
            this.c9 = f;
            this.G2.setTranslationY(this.f6 + this.g6 + f);
        }
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.s1():void");
    }

    public final void s2() {
        float f;
        zy1 zy1Var = this.j2;
        if (zy1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.O8;
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            f = gz1Var.getAlpha() * (-y40.d(56.0f, gz1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        zy1Var.setTranslationX(f2 + f);
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(cu6 cu6Var) {
        K1(cu6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            C2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        zy1 zy1Var = this.p2;
        if (zy1Var != null) {
            zy1Var.setTranslationX(f);
        }
    }

    public void setButtons(ug7 ug7Var) {
        M1(ug7Var, true, true);
    }

    public void setCaption(String str) {
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.V2 = chatFull;
        s02 s02Var = this.Y0;
        if (s02Var != null) {
            s02Var.setChatInfo(chatFull);
        }
        k12 k12Var = this.J0;
        if (k12Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            k12Var.b = z;
            k12Var.invalidate();
        }
        if (dg2.i0(chatFull)) {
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

    public void setDelegate(c12 c12Var) {
        this.R3 = c12Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        z2(false);
        if (this.T2 != null) {
            Z(true);
            this.x2.setOnClickListener(new tx1(this, (byte) 8));
            TextPaint textPaint = null;
            this.x2.setContentDescription(on6.M0(2131751313, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).start();
            this.g0 = ep7.s1(this.V.a).t1();
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                textPaint = yz1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(cm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.T2.entities;
            if (arrayList != null && (str = tL_businessChatLink.message) != null) {
                setFieldText(r(arrayList, str, fontMetricsInt));
            } else {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            }
            this.U2 = C();
            I1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            y6c y6cVar = this.h2;
            if (y6cVar != null) {
                y6cVar.setVisibility(8);
            }
            zy1 zy1Var = this.j2;
            if (zy1Var != null) {
                this.n2 = 0.0f;
                zy1Var.setAlpha(0.0f);
                zy1Var.setScaleX(0.5f);
                zy1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            hz1 hz1Var = this.B2;
            if (hz1Var != null) {
                hz1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.y8 = j;
        gz1 gz1Var = this.N0;
        if (gz1Var != null) {
            gz1Var.setEffect(j);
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
                    ox1 ox1Var = new ox1(this, (byte) 27);
                    this.K2 = ox1Var;
                    cm.g3(ox1Var, 600L);
                    return;
                }
                return;
            }
            yz1 yz1Var = this.I0;
            if (yz1Var != null && yz1Var.isFocused()) {
                if (!this.r3 || this.b3) {
                    this.I0.clearFocus();
                }
            }
        }
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        S1(charSequence, false);
    }

    public void setInAppInsetsController(hod hodVar) {
        this.U8 = hodVar;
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
            onLongClickListener = new ly1(this, (byte) 0);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        Y1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.u2 == null) {
            return;
        }
        ep7.s1(this.U);
        boolean z = g31.a;
        this.w2 = richMessage;
        G2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            m12 m12Var = this.c1;
            if (m12Var != null) {
                m12Var.setExternalFrameClock(z);
            }
            i12 i12Var = this.d2;
            if (i12Var != null) {
                i12Var.f = z;
                System.currentTimeMillis();
                i12Var.h = -1L;
                i12Var.invalidate();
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
        yz1 yz1Var = this.I0;
        if (yz1Var == null) {
            return;
        }
        yz1Var.setSelection(i, yz1Var.length());
    }

    public void setSideButtonsForAttach(e22 e22Var) {
        y6c y6cVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        e22 e22Var2 = this.V8;
        if (e22Var2 != e22Var) {
            if (e22Var2 != null) {
                e22Var2.e(0, false, true);
            }
            this.V8 = e22Var;
            zy1 zy1Var = this.j2;
            if (zy1Var != null && (y6cVar = this.h2) != null && y6cVar.getVisibility() != 0) {
                if (e22Var != null && U0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (e22Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (e22Var != null) {
                    if (z && !l3()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    e22Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = zy1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(i83.h).setDuration(320L);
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
        L2();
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
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            yz1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(g47 g47Var) {
        TL_stories.StoryItem storyItem;
        yla ylaVar;
        boolean z;
        long e2;
        File file;
        File file2;
        String str;
        String str2;
        if (g47Var != null) {
            boolean z2 = g47Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            c12 c12Var = this.R3;
            if (c12Var != null) {
                storyItem = c12Var.x0();
            } else {
                storyItem = null;
            }
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            ug7 ug7Var = this.L3;
            ug7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            zw1 zw1Var = this.H3;
            if (zw1Var != null) {
                ylaVar = zw1Var.d7();
            } else {
                ylaVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            ij7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                g47 g47Var2 = x.F1;
                z = true;
                if (g47Var2 != null && (str2 = g47Var.a) != null && str2.equals(g47Var2.a)) {
                    x.F1 = g47Var;
                    x.i1 = i2;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = ylaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                } else if (x.z1 != null && x.z1.b() && x.h1 != null && (file2 = x.k1) != null && (str = g47Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = ylaVar;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    v18.f(x.j1).k(v18.q2, new Object[0]);
                    v18.f(x.j1).k(v18.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(g47Var.d), Float.valueOf(g47Var.e));
                    return;
                } else if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            if (threadMessage == null) {
                e2 = 0;
            } else {
                e2 = ug7.e2(i, threadMessage.k, false, false);
            }
            if (g47Var.a == null) {
                file = null;
            } else {
                file = new File(g47Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j2 = g47Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = g47Var.c;
                    x.F1 = g47Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j3 = e2;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = ug7Var;
                    x.r1 = threadMessage;
                    x.s1 = storyItem;
                    x.t1 = ylaVar;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = hwa.p();
                    x.h1.user_id = ztc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    hwa.x();
                    x.k1 = file3;
                    Set set = n80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n80.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new l40(org.telegram.messenger.a.b, kj4.A(1), new a07(x));
                        if (x.z1.c(g47Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        pj4.e("AudioRecorderV2 draft restore failed", e);
                        l47.d0(i).E1(j, j3, null);
                        if (x.z1 != null) {
                            l40 l40Var = x.z1;
                            l40Var.b.q();
                            l40Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            n80.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            pj4.d("voice draft is unusable: path=" + g47Var.a + ", durationMs=" + g47Var.b);
            l47.d0(i).E1(j, e2, null);
        }
    }

    public final void t(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.E0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = s3(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cm.U1(0.55f, 1.0f, y40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        y2();
        this.U0.setRotation((1.0f - i83.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (DictationAsr.P() && this.H3 != null && this.I0 != null) {
            if ((!this.W2 || !this.g1) && this.C0 && !this.o1) {
                if (!zof.a() || !ep7.e1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void t1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zw1 zw1Var;
        if (this.I0 != null && (zw1Var = this.H3) != null) {
            ep7.s1(this.U);
            boolean z = g31.a;
            tw9 tw9Var = new tw9(str);
            tw9Var.h = charSequence;
            tw9Var.n = charSequence2;
            tw9Var.setResourceProvider(this.N4);
            tw9Var.N = zw1Var;
            tw9Var.s = zw1Var.X;
            tw9Var.w = zw1Var.d0;
            tw9Var.P = new ox1(this, (byte) 19);
            tw9Var.O = new ox1(this, (byte) 20);
            zw1Var.presentFragment(tw9Var);
        }
    }

    public final void t2() {
        float f;
        int i;
        s2();
        y6c y6cVar = this.h2;
        if (y6cVar != null) {
            y6cVar.setTranslationX(this.H + this.y + this.O8);
            if (SystemClock.uptimeMillis() < this.N8) {
                f = 0.0f;
            } else {
                f = this.I * this.J;
            }
            y6cVar.setAlpha(f);
            if (y6cVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            y6cVar.setVisibility(i);
            zy1 zy1Var = this.j2;
            if (zy1Var != null && this.n6) {
                zy1Var.setAlpha(this.n2 * this.J);
            }
        }
        hz1 hz1Var = this.B2;
        if (hz1Var != null) {
            hz1Var.setTranslationX(hz1Var.a);
        }
    }

    public final void u(loa loaVar) {
        c12 c12Var = this.R3;
        if (c12Var != null) {
            loaVar.H = c12Var.x0();
            loaVar.J = this.R3.F();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, ug7 ug7Var, ug7 ug7Var2, es1 es1Var) {
        zw1 zw1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && ug7Var2 != null && ((zw1Var = this.H3) == null || zw1Var.j4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) nzb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            yla ylaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                cm.g(tL_inlineButtonTypeCopy.copy_text);
                d51.b0(zw1Var).i(on6.a0(null, null, 2131750843, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    loa b = loa.b(tL_keyboardButton.text, this.I3, ug7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (zw1Var != null) {
                        ylaVar = zw1Var.d7();
                    }
                    b.K = ylaVar;
                    b.Q = this.y8;
                    this.y8 = 0L;
                    this.N0.setEffect(0L);
                    noa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (l21.A(tL_inlineButtonTypeUrl.url)) {
                    l21.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, es1Var);
                    return true;
                }
                ek.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, es1Var, null, this.N4);
                return true;
            } else if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zw1Var.Zb(2, ug7Var2);
                return true;
            } else if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) nzb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                zw1Var.qa();
                f61 f61Var = zw1Var.b2;
                if (f61Var != null) {
                    f61Var.e2 = false;
                    f61Var.E2.setVisibility(8);
                    f61Var.f1(false, bool);
                    return false;
                }
            } else if (nzb.b(keyboardButtonProto)) {
                TLRPC.Message message = ug7Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                q02 q02Var = new q02(this, ug7Var2, j2, keyboardButtonProto, ug7Var, ep7.s1(this.U).X1(Long.valueOf(j)));
                if (!alf.b(this.U, j2) && !ep7.s1(this.U).Y3.contains(Long.valueOf(j2))) {
                    ek.n(zw1Var, ep7.s1(this.U).X1(Long.valueOf(this.I3)), new ei2(this, q02Var, j2, (byte) 16), null);
                    return true;
                }
                q02Var.run();
                return true;
            } else if (nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = on6.M0(2131745021, "ShareYouLocationTitle");
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745023, "ShareYouLocationInfo");
                alertDialog$Builder.j(on6.M0(2131747437, "OK"), new df(this, ug7Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                zw1Var.showDialog(eeVar);
                return true;
            } else if (!nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zw1Var.Ya(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = ug7Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = ep7.s1(this.V.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + muc.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle k = nk4.k(1, "onlySelect", "dialogsType", true);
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
                            bp3 bp3Var = new bp3(k);
                            bp3Var.H2 = new df(this, ug7Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zw1Var.presentFragment(bp3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ep7.s1(this.U).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && ug7Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().j();
                            } else {
                                X1 = ep7.s1(this.U).X1(Long.valueOf(this.I3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                q43.e(getContext(), this.U, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new hw0(this, ug7Var2, tL_buttonTypeRequestPeer, user), this.N4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            sx1 sx1Var = new sx1(this, ug7Var2, tL_buttonTypeRequestPeer);
                            zu7 zu7Var = zu7.o2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || zu7.o2 != null) {
                                return false;
                            }
                            zu7 zu7Var2 = new zu7(Q, i, bool2, bool3, sx1Var);
                            zu7Var2.show();
                            zu7.o2 = zu7Var2;
                            return false;
                        } else {
                            Bundle k2 = nk4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = ug7Var2.k;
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
                                pj4.g(e, true);
                            }
                            bp3 bp3Var2 = new bp3(k2);
                            bp3Var2.H2 = new sx1(this, ug7Var2, tL_buttonTypeRequestPeer);
                            zw1Var.presentFragment(bp3Var2);
                            return false;
                        }
                    } else {
                        pj4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                noa.B(this.U).m0(true, ug7Var2, keyboardButtonProto, null, null, zw1Var);
                return true;
            }
        }
        return false;
    }

    public final void u1() {
        ox1 ox1Var = new ox1(this, (byte) 4);
        if (!alf.b(this.U, this.I3) && !ep7.s1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            ek.n(this.H3, ep7.s1(this.U).X1(Long.valueOf(this.I3)), new bl1(this, ox1Var, (byte) 24), new ox1(this, (byte) 5));
            return;
        }
        ox1Var.run();
    }

    public final void u2(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.u2(boolean):void");
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        f6c f6cVar = this.N4;
        try {
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                m7c.l(yz1Var, 34, j6c.Ge, f6cVar);
                m7c.v(this.I0, j6c.He, f6cVar);
                m7c.y(this.I0, j6c.gg, f6cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(L0(j6c.Mf));
            }
            k12 k12Var = this.J0;
            if (k12Var != null) {
                ((t3b) k12Var.c).setTextColor(L0(j6c.Fl));
                k12Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(L0(j6c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            gz1 gz1Var = this.N0;
            if (gz1Var != null && this.O0 != 0 && gz1Var.getBackground() != null) {
                if (this.K0 == Integer.MAX_VALUE && !b1()) {
                    i2 = j6c.Fl;
                } else {
                    i2 = j6c.Je;
                }
                int L0 = L0(i2);
                if (L0 != this.O0) {
                    this.O0 = L0;
                    j6c.F1(gz1Var.getBackground(), Color.argb(24, Color.red(L0), Color.green(L0), Color.blue(L0)), true);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        K();
        ns3 ns3Var = this.m1;
        if (ns3Var != null) {
            ns3Var.P();
        }
        F2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        i12 i12Var = this.d2;
        if (i12Var != null) {
            i12Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        m12 m12Var = this.c1;
        if (m12Var != null && (textPaint = m12Var.J) != null) {
            textPaint.setColor(m12Var.P.L0(j6c.A6));
        }
        jz1 jz1Var = this.j1;
        if (jz1Var != null) {
            jz1Var.e.setColor(j6c.v0(null, j6c.U6, false));
            jz1Var.P = 0;
            j1d j1dVar = jz1Var.T;
            if (j1dVar != null) {
                j1dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(L0(j6c.j7));
            } else {
                numberTextView.setTextColor(L0(j6c.s6));
            }
        }
        L0(j6c.Nf);
        wz1 wz1Var = this.q0;
        if (wz1Var != null) {
            wz1Var.d.setColor(j6c.v0(null, j6c.rj, false));
            hn0 hn0Var = wz1Var.r;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            wz1Var.invalidate();
        }
        p02 p02Var = this.z2;
        if (p02Var != null) {
            p02Var.d();
        }
        if (this.e1) {
            i = L0(j6c.Fl);
        } else {
            i = -1;
        }
        ez1 ez1Var = this.f1;
        if (ez1Var != null && (!this.E8 || i != this.C8)) {
            this.E8 = true;
            this.C8 = i;
            ez1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int L02 = L0(j6c.c6);
        if (!this.F8 || L02 != this.D8) {
            this.F8 = true;
            this.D8 = L02;
            xy1 xy1Var = this.U0;
            if (xy1Var != null) {
                xy1Var.setBackground(j6c.c0(L02, 1, -1));
            }
            ImageView imageView = this.V0;
            if (imageView != null) {
                int M = cm.M(1.0f);
                int M2 = cm.M(3.0f);
                imageView.setBackground(j6c.T(cm.M(19.0f), L02, M, M2, M, M2));
            }
        }
    }

    public final void v(float f) {
        vl9 vl9Var;
        int i;
        this.X1 = f;
        vl9 vl9Var2 = this.l1;
        int i2 = 0;
        if (vl9Var2 != null) {
            vl9Var2.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float U1 = cm.U1(1.0f, 0.94f, f);
            this.l1.setPivotX(cm.M(17.0f));
            this.l1.setPivotY(vl9Var.getHeight() / 2.0f);
            this.l1.setScaleX(U1);
            this.l1.setScaleY(U1);
            this.l1.setTranslationX((-cm.M(20.0f)) * f);
            vl9 vl9Var3 = this.l1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            vl9Var3.setVisibility(i);
        }
        b9d b9dVar = this.V1;
        if (b9dVar != null) {
            b9dVar.setModeProgress(f);
            b9d b9dVar2 = this.V1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            b9dVar2.setVisibility(i2);
        }
    }

    public final void v0() {
        CharSequence textToUse;
        yg7 yg7Var;
        ij7 b;
        TLRPC.Chat chat;
        int i;
        ij7 b2;
        ug7 ug7Var = this.R2;
        if (ug7Var != null) {
            boolean w5 = ug7Var.w5();
            zw1 zw1Var = this.H3;
            if (w5 && !dg2.z(this.U, 24, ug7.B0(this.R2.k))) {
                if (zw1Var == null || (b2 = zw1Var.B5) == null) {
                    b2 = ij7.b(this.R2.k.suggested_post);
                }
                if (!afb.R(this.U, b2.a)) {
                    if (zw1Var != null) {
                        zw1Var.Cc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    cm.D3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!ep7.s1(this.U).N3() && ep7.s1(this.U).q4.r1.f() > this.h0) {
                    h2();
                    return;
                }
                return;
            }
            if (this.J2 != 0) {
                b2(0, true);
                this.Y0.r(false);
                if (this.r4) {
                    c2(false, true, false, true);
                    this.d4 = true;
                    cm.g3(new ox1(this, (byte) 0), 200L);
                }
            }
            yz1 yz1Var = this.I0;
            if (yz1Var == null) {
                textToUse = "";
            } else {
                textToUse = yz1Var.getTextToUse();
            }
            ug7 ug7Var2 = this.R2;
            if (ug7Var2 == null || ug7Var2.D != 19) {
                textToUse = cm.p1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cm.D3(-3.0f, this.I0, null);
                    uy0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = l47.d0(this.U).Y(charSequenceArr, q2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Y != null && !Y.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                ug7 ug7Var3 = this.R2;
                ug7Var3.y1 = charSequenceArr[0];
                ug7Var3.z1 = Y;
                ug7Var3.A1 = this.Q3;
                if (zw1Var != null && (chat = zw1Var.e) != null && (((i = ug7Var3.D) == 0 || i == 19) && !dg2.m(chat))) {
                    ug7 ug7Var4 = this.R2;
                    ug7Var4.A1 = false;
                    TLRPC.Message message = ug7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zw1Var != null && (yg7Var = zw1Var.A5) != null) {
                    if (zw1Var.b6 instanceof TLRPC.TL_webPagePending) {
                        ug7 ug7Var5 = this.R2;
                        ug7Var5.A1 = false;
                        int i2 = ug7Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            ug7Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = yg7Var.v;
                        ug7 ug7Var6 = this.R2;
                        if (webPage != null) {
                            ug7Var6.A1 = false;
                            TLRPC.Message message2 = ug7Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = zw1Var.A5.v;
                        } else {
                            ug7Var6.A1 = false;
                            int i3 = ug7Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = ug7Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.R2.k;
                    yg7 yg7Var2 = zw1Var.A5;
                    message4.invert_media = yg7Var2.r;
                    if (yg7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = yg7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    ug7 ug7Var7 = this.R2;
                    ug7Var7.A1 = false;
                    int i4 = ug7Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = ug7Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.R2.w5()) {
                    loa a = loa.a(ug7.B0(this.R2.k), this.R2.y1.toString());
                    if (zw1Var == null || (b = zw1Var.B5) == null) {
                        b = ij7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = gl3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.x2();
                    ug7 ug7Var8 = this.R2;
                    a.r = ug7Var8;
                    a.D = ug7Var8;
                    boolean z2 = ug7Var8.F0() instanceof TLRPC.TL_document;
                    ug7 ug7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) ug7Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = ug7Var9.k.media;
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
                    noa.B(this.U).q0(a);
                } else {
                    noa B = noa.B(this.U);
                    ug7 ug7Var10 = this.R2;
                    B.s(ug7Var10, null, null, null, null, null, null, null, false, ug7Var10.x2(), null);
                }
            }
            P1(null, null, false);
        }
    }

    public final boolean v1() {
        if (this.Z0 != null) {
            return true;
        }
        return false;
    }

    public final void v2() {
        int d;
        ug6 ug6Var;
        int K0;
        View m;
        float f;
        wz1 wz1Var = this.q0;
        if (wz1Var != null) {
            int childCount = wz1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            l4b l4bVar = this.e2;
            if (i > 0) {
                int measuredHeight = (l4bVar.getMeasuredHeight() - i) - cm.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = y40.d(f, measuredHeight, 0);
            } else if (this.r0.c.size() > 4) {
                d = y40.d(162.8f, l4bVar.getMeasuredHeight(), 0);
            } else {
                d = y40.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, l4bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.K8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (ug6Var = (ug6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = ug6Var.m(K0)) != null) {
                    this.K8 = K0;
                    this.L8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cm.M(8.0f));
            }
        }
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (!this.l6) {
            return;
        }
        int z2 = (int) nk4.z(1.0f, this.p6, j6c.c3.getIntrinsicHeight(), this.L2);
        View view = this.y2;
        if (view != null && view.getVisibility() == 0) {
            z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
        }
        int intrinsicHeight = j6c.c3.getIntrinsicHeight() + z2;
        if (z) {
            j6c.c3.setAlpha((int) (this.p6 * 255.0f));
            j6c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
            j6c.c3.draw(canvas);
        }
        int L0 = L0(j6c.De);
        Paint paint = this.o6;
        paint.setColor(L0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public boolean w1() {
        return true;
    }

    public final void w2(boolean z) {
        if (this.g9 != 1 && this.I3 > 0) {
            X();
        }
        dr0 dr0Var = this.p0;
        if (dr0Var != null) {
            dr0Var.setWebView(M0());
        }
        u2(z);
    }

    public final void x() {
        if (this.Y0.getParent() == null) {
            hod hodVar = this.U8;
            ViewGroup viewGroup = this.f2;
            s02 s02Var = this.Y0;
            if (hodVar == null) {
                viewGroup.addView(s02Var);
            } else {
                viewGroup.addView(s02Var, zdf.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, qvc qvcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.S8.d(this.I0.canScrollVertically(-1));
        float d2 = this.T8.d(this.I0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) qvcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cm.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) qvcVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.Q8;
        Paint paint = this.P8;
        Matrix matrix = this.R8;
        if (i > 0) {
            RectF rectF = cm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - cm.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(5.0f), this.I0.getY() + this.L2 + cm.M(13.0f));
            matrix.reset();
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRect(rectF, paint);
        } else {
            f = 0.0f;
            f2 = 5.0f;
            f3 = 255.0f;
            f4 = 16.0f;
        }
        if (d2 > f) {
            RectF rectF2 = cm.P;
            rectF2.set(this.I0.getX() - cm.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - cm.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + cm.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + cm.M(2.0f) + 1.0f);
            matrix.reset();
            matrix.postScale(1.0f, rectF2.height() / f4);
            matrix.postRotate(180.0f);
            matrix.postTranslate(rectF2.left, rectF2.bottom);
            linearGradient.setLocalMatrix(matrix);
            paint.setAlpha((int) (d2 * f3));
            canvas.drawRect(rectF2, paint);
        }
        canvas.restore();
        canvas.restore();
        return booleanValue;
    }

    public final boolean x1() {
        if (this.k7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.k7) {
            return true;
        }
        this.k7 = 0L;
        return false;
    }

    public final void x2() {
        boolean z;
        yz1 yz1Var = this.I0;
        boolean z2 = false;
        if (yz1Var != null && yz1Var.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        f2(z);
        yz1 yz1Var2 = this.I0;
        if (yz1Var2 != null && yz1Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z2 = true;
        }
        m2(z2);
    }

    public final boolean y(boolean z) {
        if (SystemClock.uptimeMillis() >= this.N8 && !z && this.T3 == null && !Z0() && !l3()) {
            return false;
        }
        return true;
    }

    public final void y0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.y0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public final void y1(pr5 pr5Var) {
        Editable editable;
        int[] iArr;
        float f;
        gz1 gz1Var = this.N0;
        if (gz1Var != null && getWidth() != 0) {
            yz1 yz1Var = this.I0;
            if (yz1Var != null) {
                editable = yz1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.K6);
                boolean z = gz1Var.getParent() instanceof View;
                int[] iArr2 = this.L6;
                if (z) {
                    ((View) gz1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = gz1Var.getLeft() + iArr2[0];
                    iArr2[1] = gz1Var.getTop() + iArr2[1];
                } else {
                    gz1Var.getLocationInWindow(iArr2);
                }
                float width = gz1Var.getWidth() / 2.0f;
                RectF rectF = this.M6;
                gz1Var.d(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = gz1Var.B0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - cm.M(5.0f);
                int max = Math.max(0, Math.min(cm.M(8.0f), (int) Math.floor((getWidth() - f3) - cm.M(28.0f))));
                if (pr5Var.getPaddingRight() != max) {
                    pr5Var.setPadding(cm.M(8.0f), 0, max, 0);
                }
                pr5Var.q(1.0f, -((getWidth() - max) - f3));
                float M2 = M - cm.M(200.0f);
                if (Math.abs(pr5Var.getTranslationY() - M2) > 0.5f) {
                    pr5Var.setTranslationY(M2);
                }
            } else if (pr5Var.c0) {
                pr5Var.f(true);
            }
        }
    }

    public final void y2() {
        float f;
        float f2 = (1.0f - this.D1) * this.B1;
        if (f2 > 0.0f) {
            f = cm.U1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        xy1 xy1Var = this.U0;
        xy1Var.setScaleX(this.r * this.h * f);
        xy1Var.setScaleY(this.r * this.h * f);
        xy1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        y6c y6cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(y6cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(y6cVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z1() {
        boolean z;
        y6c y6cVar = this.h2;
        if (y6cVar != null) {
            if (this.I >= 0.05f && y6cVar.getVisibility() == 0 && y6cVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                t2();
            }
            if (z && this.y > cm.M(8.0f)) {
                this.y = cm.M(8.0f);
                t2();
            }
            if (z) {
                y6cVar.setPivotX(y6cVar.getWidth());
                y6cVar.setPivotY(y6cVar.getHeight() / 2.0f);
                y6cVar.setScaleX(0.88f);
                y6cVar.setScaleY(0.88f);
            }
        }
    }

    public final void z2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        ug7 ug7Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        yz1 yz1Var = this.I0;
        if (yz1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                yz1Var.s(charSequence, z);
                yz1 yz1Var2 = this.I0;
                String str3 = this.f;
                dz3 dz3Var = yz1Var2.y0;
                if (dz3Var != null) {
                    if (!on6.a0 && z) {
                        z6 = true;
                    }
                    dz3Var.t(str3, z6, true);
                }
            } else if (!this.D0 && !V0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(on6.M0(2131746827, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new mq2(2131232257, 0), 1, 2, 0);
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
                K2();
                zw1 zw1Var = this.H3;
                if (zw1Var != null && zw1Var.j4 == 8 && zw1Var.l4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zw1Var != null) {
                    j = zw1Var.getMessagesController().M1(zw1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (zw1Var != null) {
                    i = zw1Var.j4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.I0.setHintText(on6.M0(2131742314, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(zw1Var.i4)) {
                        this.I0.setHintText(on6.M0(2131752742, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(zw1Var.i4);
                    yz1 yz1Var3 = this.I0;
                    if (equalsIgnoreCase) {
                        yz1Var3.setHintText(on6.M0(2131752811, null));
                    } else {
                        yz1Var3.setHintText(on6.M0(2131752647, null));
                    }
                } else {
                    mq2[] mq2VarArr = this.j7;
                    if (z2) {
                        if (j > 0) {
                            a0 = fhb.b1(on6.a0(null, null, 2131743923, on6.E((int) j, ','), mq2VarArr));
                        } else {
                            a0 = on6.a0(null, null, 2131743924, new Object[0]);
                        }
                        this.I0.setHintText(a0);
                        mq2 mq2Var = mq2VarArr[0];
                        if (mq2Var != null) {
                            mq2Var.K = 0.9f;
                        }
                    } else if (this.T2 != null) {
                        this.I0.setHintText(on6.M0(2131752681, null));
                    } else {
                        ug7 ug7Var2 = this.L3;
                        if (ug7Var2 != null && (replyMarkup2 = ug7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.I0.s(this.L3.k.reply_markup.placeholder, z);
                        } else if (this.R2 != null) {
                            yz1 yz1Var4 = this.I0;
                            if (this.S2) {
                                M0 = on6.M0(2131752536, null);
                            } else {
                                M0 = on6.M0(2131743450, null);
                            }
                            yz1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.I0.setHintText(fhb.h1(false, on6.a0(null, null, 2131743448, on6.E((int) j, ',')), mq2VarArr));
                            mq2 mq2Var2 = mq2VarArr[0];
                            if (mq2Var2 != null) {
                                mq2Var2.K = 0.9f;
                            }
                        } else if (this.b1 && (ug7Var = this.e3) != null && (replyMarkup = ug7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.I0.s(this.e3.k.reply_markup.placeholder, z);
                        } else if (zw1Var != null && zw1Var.Y7()) {
                            ug7 ug7Var3 = this.M3;
                            if (ug7Var3 != null && (tL_forumTopic = ug7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.I0.s(on6.a0(null, null, 2131743447, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = ep7.s1(this.U).m4.f(zw1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.I0.s(on6.a0(null, null, 2131743447, str), z);
                            } else {
                                this.I0.s(on6.M0(2131743450, null), z);
                            }
                        } else {
                            if (gl3.y(this.I3)) {
                                TLRPC.Chat M02 = ep7.s1(this.V.a).M0(Long.valueOf(-this.I3));
                                TLRPC.ChatFull N0 = ep7.s1(this.V.a).N0(-this.I3);
                                z4 = dg2.V(M02);
                                if (!z4 && dg2.M(M02, N0, false) == (-this.I3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.I0.setHintText(on6.M0(2131745236, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = ep7.s1(this.V.a).X1(Long.valueOf(this.I3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && zw1Var != null && !zw1Var.A4) {
                                this.I0.setHintText(on6.M0(2131745231, null));
                            } else if (zw1Var != null && zw1Var.n8() && !zw1Var.A4) {
                                if (zw1Var.p4 == null || !zw1Var.y4) {
                                    z5 = false;
                                }
                                yz1 yz1Var5 = this.I0;
                                if (z5) {
                                    yz1Var5.setHintText(on6.M0(2131751964, null));
                                } else {
                                    yz1Var5.setHintText(on6.M0(2131745867, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.Y2;
                                yz1 yz1Var6 = this.I0;
                                if (z7) {
                                    yz1Var6.s(on6.M0(2131752251, "ChannelSilentBroadcast"), z);
                                } else {
                                    yz1Var6.s(on6.M0(2131752415, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.I0.setHintText(on6.M0(2131743450, null));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public lz3 getEditField() {
        return this.I0;
    }

    @Override
    public zw1 getParentFragment() {
        return this.H3;
    }

    public void a1() {
    }

    public void G0(Menu menu) {
    }

    public void h1(float f) {
    }

    public void j1(int i, int i2) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
