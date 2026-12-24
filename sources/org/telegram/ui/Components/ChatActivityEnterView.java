package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.io.File;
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
public class ChatActivityEnterView extends FrameLayout implements tw7, nya, kgb, lrb, nb4, h0c {
    public static long U7;
    public static final int V7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public dz1 A5;
    public boolean A6;
    public float A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public final Paint B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public ey1 C6;
    public final LinearGradient C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public cd9 D5;
    public long D6;
    public final Matrix D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final by1 E2;
    public final zv1 E3;
    public Drawable E4;
    public cd9 E5;
    public long E6;
    public final gn E7;
    public float F;
    public ty1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public in5 F6;
    public final gn F7;
    public float G;
    public final c02 G0;
    public a73 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public ghd G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public v02 H7;
    public float I;
    public ow1 I0;
    public boolean I1;
    public int I2;
    public fc7 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public final ob4 I7;
    public float J;
    public final kfa J0;
    public boolean J1;
    public vl9 J2;
    public fc7 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final mn0 J7;
    public boolean K;
    public final cy1 K0;
    public sm0 K1;
    public Editable K2;
    public ov1 K3;
    public final k0c K4;
    public float K5;
    public gq3 K6;
    public final mn0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public qm0 L1;
    public boolean L2;
    public fc7 L3;
    public final boolean L4;
    public e7b L5;
    public final RectF L6;
    public final mn0 L7;
    public in5 M;
    public fe7 M0;
    public qm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ey1 M4;
    public float M5;
    public x1d M6;
    public float M7;
    public in5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final rx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public in5 O;
    public oy1 O0;
    public float O1;
    public fc7 O2;
    public xz1 O3;
    public final rx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public pz1 P3;
    public final rx1 P4;
    public float P5;
    public boolean P6;
    public final int[] P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final rx1 Q4;
    public float Q5;
    public boolean Q6;
    public final int[] Q7;
    public int R;
    public final ux1 R0;
    public final int[] R1;
    public sz1 R2;
    public String R3;
    public final rx1 R4;
    public float R5;
    public float R6;
    public boolean R7;
    public k5 S;
    public final ImageView S0;
    public z1d S1;
    public TLRPC.ChatFull S2;
    public fc7 S3;
    public boolean S4;
    public float S5;
    public ValueAnimator S6;
    public int S7;
    public boolean T;
    public wx1 T0;
    public boolean T1;
    public boolean T2;
    public fsc T3;
    public long T4;
    public float T5;
    public byte T6;
    public int T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public boolean U6;
    public kb V;
    public mz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public int V6;
    public gx1 W;
    public AnimatorSet W0;
    public final vc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public final ow1 W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public fc7 X3;
    public float X4;
    public boolean X5;
    public final ey1 X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public ValueAnimator Y6;
    public e02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public boolean Z6;
    public int a;
    public ek1 a0;
    public final a a1;
    public zz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public cd9 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final oya b2;
    public fc7 b3;
    public boolean b4;
    public float b5;
    public final ow1 b6;
    public final float[] b7;
    public c8 c;
    public NumberTextView c0;
    public final ay1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public final float[] c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public final int[] d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final d1c e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public boolean e7;
    public String f;
    public s63 f0;
    public sx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public gx1 f7;
    public Runnable g0;
    public luc g1;
    public final wx1 g2;
    public AnimatorSet g3;
    public final ey1 g4;
    public boolean g5;
    public float g6;
    public final gp2[] g7;
    public float h;
    public boolean h0;
    public fd9 h1;
    public final sc h2;
    public AnimatorSet h3;
    public final pg0 h4;
    public long h5;
    public boolean h6;
    public long h7;
    public boolean i0;
    public vg9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final qy1 i4;
    public boolean i5;
    public boolean i6;
    public byte i7;
    public String j0;
    public cq3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public byte j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public boolean k7;
    public ew1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public long l7;
    public lq0 m0;
    public boolean m1;
    public wx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public Paint m7;
    public float n;
    public ry1 n0;
    public boolean n1;
    public final sx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public Paint n7;
    public kq0 o0;
    public boolean o1;
    public final sx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final ow1 o6;
    public boolean o7;
    public boolean p0;
    public Drawable p1;
    public final sx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public final ArrayList p7;
    public bja q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public int q7;
    public float r;
    public jy1 r0;
    public q1d r1;
    public su9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public View s6;
    public boolean s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public boolean t6;
    public boolean t7;
    public int u0;
    public float u1;
    public cy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public b00 u7;
    public ow1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public g16 v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public jz1 w2;
    public boolean w3;
    public boolean w4;
    public qm0 w5;
    public y15 w6;
    public int w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public qm0 x5;
    public oc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public dy1 y2;
    public boolean y3;
    public final g y4;
    public final nm5 y5;
    public tq3 y6;
    public kp6 y7;
    public boolean z0;
    public float z1;
    public wx1 z2;
    public boolean z3;
    public final qo z4;
    public boolean z5;
    public int z6;
    public long z7;

    public class RecordCircle extends View {
        public int E;
        public final float F;
        public float G;
        public float H;
        public float I;
        public boolean J;
        public float K;
        public float L;
        public float M;
        public boolean N;
        public boolean O;
        public boolean P;
        public float Q;
        public final Paint R;
        private final Path S;
        public final Paint T;
        public final RectF U;
        public final int[] V;
        public final int[] W;
        public float a;
        public final float[] a0;
        public float b;
        public final float[] b0;
        public float c;
        public final int[] c0;
        public long d;
        public float d0;
        public float e;
        public float e0;
        public float f;
        public long f0;
        public long g0;
        public final pl0 h;
        public float h0;
        public float i0;
        public final pl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            pl0 pl0Var = new pl0(11, 360928);
            this.h = pl0Var;
            pl0 pl0Var2 = new pl0(12, 360928);
            this.n = pl0Var2;
            this.r = bm.O(41.0f);
            this.s = bm.M(30.0f);
            this.w = new RectF();
            this.I = 0.0f;
            this.J = true;
            this.R = new Paint(1);
            this.S = new Path();
            this.T = new Paint(1);
            this.U = new RectF();
            this.V = new int[2];
            this.W = new int[2];
            this.a0 = new float[5];
            this.b0 = new float[5];
            this.c0 = new int[2];
            this.h0 = 1.0f;
            this.i0 = -1.0f;
            m mVar = new m(this, this);
            this.y = mVar;
            cvc.l(this, mVar);
            pl0Var.a = bm.M(47.0f);
            pl0Var.b = bm.M(55.0f);
            pl0Var.b();
            pl0Var2.a = bm.M(47.0f);
            pl0Var2.b = bm.M(55.0f);
            pl0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.F = scaledTouchSlop * scaledTouchSlop;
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
                return m0c.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return xr1.i(i, i, i, 1.0f);
        }

        public static float k(float f, float f2) {
            if (f <= 0.0f) {
                return 0.0f;
            }
            return (float) (Math.sin(f * 3.141592653589793d * 2.0d * f2) * Math.exp((-f) * 8.5d));
        }

        public final void a() {
            ChatActivityEnterView.this.i5 = true;
            this.i0 = -1.0f;
        }

        public final void b() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            k0c k0cVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231516).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = p0c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.x(this, mutate, i, k0cVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231524).mutate();
            chatActivityEnterView.E4 = mutate2;
            r1c.x(this, mutate2, i, k0cVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232724).mutate();
            chatActivityEnterView.F4 = mutate3;
            r1c.x(this, mutate3, i, k0cVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231515).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = p0c.Fl;
            r1c.x(this, mutate4, i2, k0cVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231523).mutate();
            chatActivityEnterView.C4 = mutate5;
            r1c.x(this, mutate5, i2, k0cVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            float f2;
            int i2;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (drawable == chatActivityEnterView.F4) {
                f2 = (this.d0 * 0.1f) + 1.0f;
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
                boolean z = chatActivityEnterView.i5;
                a aVar = chatActivityEnterView.a1;
                if (z) {
                    float f5 = chatActivityEnterView.X4;
                    if (f5 == 1.0f) {
                        chatActivityEnterView.c1.setAlpha(1.0f);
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
            int[] iArr6 = chatActivityEnterView.R1;
            int[] iArr7 = chatActivityEnterView.Q1;
            a aVar = chatActivityEnterView.a1;
            float f14 = chatActivityEnterView.d5;
            View view = (View) chatActivityEnterView.i1.getParent();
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
            float y = (chatActivityEnterView.i1.getY() + f15) - getY();
            float measuredHeight = chatActivityEnterView.i1.getMeasuredHeight() + y;
            float x = ((chatActivityEnterView.i1.getX() + f16) - getX()) + chatActivityEnterView.J;
            float x2 = (((chatActivityEnterView.i1.getX() + chatActivityEnterView.i1.getMeasuredWidth()) + f16) - getX()) - chatActivityEnterView.J;
            float min = Math.min(measuredHeight - y, bm.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = bm.O(19.0f);
            float[] fArr = this.a0;
            boolean I0 = chatActivityEnterView.I0(fArr);
            int[] iArr8 = this.V;
            if (I0) {
                getLocationInWindow(iArr8);
                f4 = fArr[0] - iArr8[0];
                float f18 = fArr[1] - iArr8[1];
                O = fArr[2];
                f5 = f18;
                z = true;
            } else {
                if (aVar != null && aVar.getWidth() > 0) {
                    getLocationInWindow(iArr8);
                    aVar.getLocationInWindow(this.W);
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - bm.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - bm.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * bm.V1(f3, O, f19);
            float V1 = bm.V1(f, f4, f19);
            float V12 = bm.V1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = m0c.B(k2, 0.09f, 1.0f, bm.V1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = bm.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = bm.V1(V1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = bm.V1(V12, f17, g);
            float min2 = Math.min(bm.V1((V1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (bm.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, V13 - f23, cos, V13 + f23);
            int f24 = fp2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.J0(p0c.Of), chatActivityEnterView.J0(p0c.Je));
            Paint paint3 = this.T;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(V1, V12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(bm.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.S;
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
                    path2.cubicTo(bm.V1(cos2, f27, 0.55f), bm.V1(sin, f29, 0.9f), bm.V1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(bm.V1(f27, cos3, 0.3f), f29, bm.V1(cos3, f27, 0.55f), bm.V1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(bm.V1(cos3, f27, 0.55f), bm.V1(sin4, f30, 0.9f), bm.V1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(bm.V1(f27, cos2, 0.3f), f30, bm.V1(cos2, f27, 0.55f), bm.V1(sin2, f30, 0.9f), cos2, sin2);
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
                this.S.addRoundRect(rectF, f23, f23, direction);
                vg9 vg9Var = chatActivityEnterView.i1;
                vg9Var.Q.set(rectF);
                vg9Var.R = -1.0f;
                vg9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                vg9 vg9Var2 = chatActivityEnterView.i1;
                vg9Var2.Q.set(rectF2);
                vg9Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                vg9Var2.invalidate();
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
                this.S.rewind();
                if (!z2) {
                    this.S.addRoundRect(rectF, f23, f23, direction);
                }
            } else {
                canvas2 = canvas;
                f9 = f8;
                paint2 = paint;
                f10 = f7;
            }
            canvas2.drawPath(this.S, paint2);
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
                    centerX = bm.V1(centerX, f33, f13);
                    f32 = bm.V1(f32, f34, f13);
                } else {
                    f13 = f19;
                }
                canvas2.translate(centerX, f32);
                f12 = 1.0f;
                this.d0 = Math.min(this.d0, 1.0f - f13);
                Canvas canvas3 = canvas2;
                d(canvas3, drawable, drawable2, this.f, (int) (f11 * 255.0f));
                canvas3.restoreToCount(save);
            } else {
                f12 = 1.0f;
            }
            if (f14 >= f12) {
                vg9 vg9Var3 = chatActivityEnterView.i1;
                vg9Var3.Q.set(rectF2);
                vg9Var3.R = f12;
                vg9Var3.invalidate();
            }
        }

        public float getControlsScale() {
            return ChatActivityEnterView.this.W4;
        }

        public float getScale() {
            return ChatActivityEnterView.this.V4;
        }

        public float getTransformToSeekbarProgressStep3() {
            return this.e;
        }

        public final void h(boolean z) {
            this.P = false;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (!z) {
                chatActivityEnterView.j5 = false;
                chatActivityEnterView.Z4 = -1.0f;
                chatActivityEnterView.Y4 = -1.0f;
                chatActivityEnterView.X4 = 1.0f;
                chatActivityEnterView.e5 = 1.0f;
                chatActivityEnterView.f5 = 1.0f;
                chatActivityEnterView.g5 = true;
                chatActivityEnterView.h5 = 0L;
                chatActivityEnterView.b5 = 0.0f;
                chatActivityEnterView.W4 = 0.0f;
            }
            invalidate();
            chatActivityEnterView.d5 = 0.0f;
            chatActivityEnterView.Y0();
            chatActivityEnterView.a5 = 0.0f;
            chatActivityEnterView.V4 = 0.0f;
            chatActivityEnterView.U4 = 0.0f;
            chatActivityEnterView.S4 = false;
            this.f = 0.0f;
            chatActivityEnterView.i5 = false;
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void i() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.j5 = false;
            invalidate();
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        @Override
        public final void invalidate() {
            super.invalidate();
            l lVar = ChatActivityEnterView.this.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public final void j() {
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            Paint paint = chatActivityEnterView.A4;
            int i = p0c.Of;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(fp2.p(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(fp2.p(chatActivityEnterView.J0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > bm.M(140.0f)) {
                measuredWidth = bm.M(140.0f);
            }
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            chatActivityEnterView.k5 = (int) ((1.0f - chatActivityEnterView.X4) * (-measuredWidth));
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
            chatActivityEnterView.W4 = f;
            l lVar = chatActivityEnterView.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
        }

        public void setScale(float f) {
            ChatActivityEnterView.this.V4 = f;
            invalidate();
        }

        public void setTransformToSeekbar(float f) {
            ChatActivityEnterView.this.d5 = f;
            invalidate();
        }
    }

    public class SlideTextView extends View {
        public StaticLayout E;
        public StaticLayout F;
        public boolean G;
        public boolean H;
        public final Rect I;
        public tx9 J;
        public int K;
        public final boolean L;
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
            this.I = new Rect();
            if (bm.q.x <= bm.M(320.0f)) {
                z = true;
            } else {
                z = false;
            }
            this.L = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            if (z) {
                f = 13.0f;
            } else {
                f = 15.0f;
            }
            textPaint.setTextSize(bm.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            nu9.p(textPaint2, bm.M(15.0f));
            int i = p0c.Fl;
            int i2 = ChatActivityEnterView.V7;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(bm.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = wi6.M0(2131744868, null);
            this.d = M0;
            String M02 = wi6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = p0c.Yf;
            int i2 = ChatActivityEnterView.V7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = p0c.Xf;
            int J02 = chatActivityEnterView.J0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(J02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            tx9 g0 = p0c.g0(bm.M(60.0f), 0, fp2.p(chatActivityEnterView.J0(i3), 26));
            this.J = g0;
            g0.setCallback(this);
        }

        @Override
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            this.J.setState(getDrawableState());
        }

        public float getSlideToCancelWidth() {
            return this.f;
        }

        @Override
        public final void jumpDrawablesToCurrentState() {
            super.jumpDrawablesToCurrentState();
            tx9 tx9Var = this.J;
            if (tx9Var != null) {
                tx9Var.jumpToCurrentState();
            }
        }

        @Override
        public final void onDraw(Canvas canvas) {
            StaticLayout staticLayout;
            int J0;
            float f;
            boolean z;
            float f2;
            float f3;
            float M;
            float f4;
            float f5;
            float f6;
            Canvas canvas2;
            int i;
            float f7;
            float M2;
            Paint paint;
            int i2;
            float f8;
            int i3;
            float leftProperty;
            float f9;
            l lVar;
            if (this.E != null && (staticLayout = this.F) != null) {
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                if (chatActivityEnterView.C2 != null) {
                    int M3 = bm.M(16.0f) + staticLayout.getWidth();
                    if (bm.B(chatActivityEnterView.J0(p0c.X5)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        J0 = lVar.s.getColor();
                    } else {
                        J0 = chatActivityEnterView.J0(p0c.Yf);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(J0);
                    textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(J0) * this.r));
                    this.b.setAlpha((int) (this.s * this.n));
                    int color = textPaint.getColor();
                    Paint paint2 = this.c;
                    paint2.setColor(color);
                    boolean z2 = this.L;
                    if (z2) {
                        this.w = bm.M(16.0f);
                    } else {
                        System.currentTimeMillis();
                        System.currentTimeMillis();
                        if (this.n == 0.0f && this.r > 0.8f) {
                            float currentTimeMillis = ((float) (System.currentTimeMillis() % 2000)) / 2000.0f;
                            if (currentTimeMillis < 0.5f) {
                                f = (currentTimeMillis * 4.0f) - 1.0f;
                            } else {
                                f = 3.0f - (currentTimeMillis * 4.0f);
                            }
                            this.w = (-bm.M(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = bm.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                    int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                    if (z) {
                        float primaryHorizontal = this.E.getPrimaryHorizontal(i4);
                        f2 = (M4 + primaryHorizontal) - measuredWidth;
                        f3 = primaryHorizontal;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float f10 = M4;
                    float f11 = this.w;
                    float f12 = this.n;
                    float M5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + bm.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * bm.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                        if (chatActivityEnterView.o7) {
                            paint = chatActivityEnterView.m7;
                        } else {
                            paint = null;
                        }
                        if (paint != null) {
                            f5 = 16.0f;
                            i = measuredWidth;
                            f6 = 1.0f;
                            f7 = M5;
                            i2 = translationX;
                            f8 = 4.0f;
                            f4 = M;
                            canvas2 = canvas;
                            i3 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                        } else {
                            i2 = translationX;
                            f5 = 16.0f;
                            f6 = 1.0f;
                            f8 = 4.0f;
                            f4 = M;
                            i = measuredWidth;
                            f7 = M5;
                            canvas2 = canvas;
                            i3 = -1;
                        }
                        canvas2.save();
                        e02 e02Var = chatActivityEnterView.Z0;
                        if (e02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = e02Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + bm.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - bm.M(f9)) + i2, f4);
                        canvas2.drawPath(this.y, paint2);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.translate(i5 + i2, ((getMeasuredHeight() - this.E.getHeight()) / 2.0f) + f4);
                        this.E.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                        if (i3 >= 0) {
                            canvas2.restoreToCount(i3);
                        }
                    } else {
                        f4 = M;
                        f5 = 16.0f;
                        f6 = 1.0f;
                        canvas2 = canvas;
                        i = measuredWidth;
                        f7 = M5;
                    }
                    float measuredHeight = (getMeasuredHeight() - this.F.getHeight()) / 2.0f;
                    if (!z) {
                        measuredHeight -= bm.M(12.0f) - f4;
                        M2 = i;
                    } else {
                        M2 = (f7 + f3) - (bm.M(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.F.getWidth() + M2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-bm.M(f5), -bm.M(f5));
                    if (this.n > 0.0f) {
                        this.J.setBounds((getMeasuredWidth() / 2) - M3, (getMeasuredHeight() / 2) - M3, (getMeasuredWidth() / 2) + M3, (getMeasuredHeight() / 2) + M3);
                        this.J.draw(canvas2);
                        canvas2.save();
                        canvas2.translate(M2, measuredHeight);
                        this.F.draw(canvas2);
                        canvas2.restore();
                    } else {
                        setPressed(false);
                    }
                    if (this.n != f6 && !this.H) {
                        invalidate();
                    }
                }
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
            if (this.K != measuredHeight) {
                this.K = measuredHeight;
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
                if (this.L) {
                    float f = measuredHeight2;
                    path.setLastPoint(bm.O(2.5f), f - bm.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(bm.O(2.5f), bm.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(bm.O(4.0f), f2 - bm.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(bm.O(4.0f), bm.O(5.0f) + f2);
                }
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.E = new StaticLayout(this.d, textPaint, (int) this.f, alignment, 1.0f, 0.0f, false);
                this.F = new StaticLayout(this.e, textPaint2, (int) this.h, alignment, 1.0f, 0.0f, false);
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
            Rect rect = this.I;
            if (action == 0) {
                boolean contains = rect.contains(x, y);
                this.G = contains;
                if (contains) {
                    this.J.setHotspot(x, y);
                    setPressed(true);
                }
                return this.G;
            }
            boolean z = this.G;
            if (z) {
                if (motionEvent.getAction() == 2 && !rect.contains(x, y)) {
                    setPressed(false);
                    return false;
                }
                if (motionEvent.getAction() == 1 && rect.contains(x, y)) {
                    ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                    long j = 0;
                    if (chatActivityEnterView.T2 && chatActivityEnterView.d1) {
                        xz1 xz1Var = chatActivityEnterView.O3;
                        if (chatActivityEnterView.P) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        xz1Var.u1(5, 0, i, chatActivityEnterView.l7, 0L, true);
                        cy1 cy1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.l7 = 0L;
                        cy1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.j0(0);
                        MediaController.y().A0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    uz6 e0 = uz6.e0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    zv1 zv1Var = chatActivityEnterView.E3;
                    if (zv1Var != null && zv1Var.y4) {
                        j = zv1Var.c();
                    }
                    e0.F1(j2, j, null);
                    chatActivityEnterView.C2(2, true);
                    chatActivityEnterView.Q(true);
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
            if (this.J != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
            return true;
        }
    }

    public ChatActivityEnterView(Activity activity, oya oyaVar, zv1 zv1Var, boolean z, k0c k0cVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        xz1 xz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i6 = znc.t0;
        this.R = i6;
        this.S = k5.a(i6);
        this.U = 1;
        this.d0 = -1;
        this.S7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new ow1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new vc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = bm.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ey1(this, (byte) 0);
        this.h4 = new pg0(this);
        this.i4 = new qy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new qo((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ey1(this, (byte) 3);
        this.N4 = new rx1(this, (byte) 4);
        this.O4 = new rx1(this, (byte) 0);
        this.P4 = new rx1(this, (byte) 1);
        this.Q4 = new rx1(this, (byte) 2);
        this.R4 = new rx1(this, (byte) 3);
        this.f5 = 1.0f;
        this.g5 = true;
        this.o5 = new TextPaint(1);
        this.p5 = new Paint(1);
        this.q5 = new Paint(1);
        this.r5 = new Path();
        this.s5 = new Path();
        this.t5 = new RectF();
        this.u5 = new int[2];
        this.v5 = new int[2];
        this.y5 = new nm5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new ow1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new ow1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.W6 = new ow1(this, (byte) 11);
        this.X6 = new ey1(this, (byte) 2);
        this.b7 = new float[2];
        this.c7 = new float[2];
        this.d7 = new int[2];
        this.g7 = new gp2[1];
        this.T7 = 1;
        this.p7 = new ArrayList();
        this.w7 = -1;
        Paint paint = new Paint(1);
        this.B7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.C7 = linearGradient;
        this.D7 = new Matrix();
        a73 a73Var = a73.h;
        this.E7 = new gn(this, 0L, 280L, a73Var);
        this.F7 = new gn(this, 0L, 280L, a73Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        a73 a73Var2 = bd2.V;
        this.I7 = new ob4(0, this, a73Var2, 250L);
        this.J7 = new mn0(1, this, a73Var2, 250L, false);
        this.K7 = new mn0(2, this, a73Var, 320L, false);
        this.L7 = new mn0(3, this, a73Var, 320L, false);
        this.P7 = new int[2];
        this.Q7 = new int[2];
        this.K4 = k0cVar;
        this.L4 = z;
        if (z && !bm.E && (zv1Var == null || !zv1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(p0c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        xw7.f(this.R).b(this, xw7.n2);
        xw7.f(this.R).b(this, xw7.q2);
        xw7.f(this.R).b(this, xw7.r2);
        xw7.f(this.R).b(this, xw7.o2);
        xw7.f(this.R).b(this, xw7.c6);
        xw7.f(this.R).b(this, xw7.p2);
        xw7.f(this.R).b(this, xw7.m2);
        xw7.f(this.R).b(this, xw7.s);
        xw7.f(this.R).b(this, xw7.t2);
        xw7.f(this.R).b(this, xw7.v2);
        xw7.f(this.R).b(this, xw7.g2);
        xw7.f(this.R).b(this, xw7.B0);
        xw7.f(this.R).b(this, xw7.K);
        xw7.f(this.R).b(this, xw7.p1);
        xw7.f(this.R).b(this, xw7.u2);
        xw7.f(this.R).b(this, xw7.U2);
        xw7.f(this.R).b(this, xw7.b3);
        xw7.f(this.R).b(this, xw7.n5);
        xw7.f(this.R).b(this, xw7.W3);
        xw7.e().b(this, xw7.q4);
        this.D3 = activity;
        this.E3 = zv1Var;
        if (zv1Var != null) {
            this.v3 = zv1Var.getClassGuid();
        }
        this.b2 = oyaVar;
        this.c2 = oyaVar;
        oyaVar.setDelegate(this);
        this.q3 = pk7.e1().getBoolean("send_by_enter", false);
        sx1 sx1Var = new sx1(this, activity, (byte) 0);
        this.o2 = sx1Var;
        sx1Var.setClipChildren(false);
        sx1Var.setClipToPadding(false);
        sx1Var.setPadding(0, bm.M(1.0f), 0, 0);
        addView(sx1Var, n6f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        sx1 sx1Var2 = new sx1(this, activity, (byte) 1);
        this.n2 = sx1Var2;
        sx1Var2.setClipChildren(false);
        sx1Var.addView(sx1Var2, n6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ux1 ux1Var = new ux1(this, activity);
        this.R0 = ux1Var;
        ux1Var.setContentDescription(wi6.M0(2131754880, null));
        ux1Var.setFocusable(true);
        int M = bm.M(7.5f);
        ux1Var.setPadding(M, M, M, M);
        int i7 = p0c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(ux1Var, i7, k0cVar, mode);
        int i8 = p0c.c6;
        int J0 = J0(i8);
        int M2 = bm.M(1.0f);
        int M3 = bm.M(3.0f);
        ux1Var.setBackground(p0c.U(bm.M(19.0f), J0, M2, M3, M2, M3));
        ux1Var.setOnClickListener(new rw1(this, (byte) 3));
        sx1Var2.addView(ux1Var, n6f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        O1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231797);
        r1c.s(imageView, i7, k0cVar, mode);
        int J02 = J0(i8);
        int M4 = bm.M(1.0f);
        int M5 = bm.M(3.0f);
        imageView.setBackground(p0c.U(bm.M(19.0f), J02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(wi6.M0(2131754023, null));
        imageView.setOnClickListener(new cd1(this, k0cVar, (byte) 10));
        sx1Var2.addView(imageView, n6f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (zv1Var != null) {
                i3 = zv1Var.h4;
            } else {
                i3 = -1;
            }
            d1c d1cVar = new d1c((byte) 3, activity, this);
            this.e2 = d1cVar;
            d1cVar.setOrientation(0);
            d1cVar.setEnabled(false);
            d1cVar.setClipChildren(false);
            sx1Var2.addView(d1cVar, n6f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                s63 s63Var = new s63(activity, 2131231518);
                this.f0 = s63Var;
                imageView2.setImageDrawable(s63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(wi6.M0(i4, str));
                r1c.s(imageView2, i7, k0cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                tx9 d0 = p0c.d0(J0(i8), 1, -1);
                n1c M6 = r1c.M(i8);
                imageView2.setBackground(d0);
                r1c.j(imageView2, d0, null, M6, k0cVar);
                if (this.W2 && ((xz1Var = this.O3) == null || !xz1Var.M())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                d1cVar.addView(imageView2, n6f.o(44, 44));
                imageView2.setOnClickListener(new vx1(this, zv1Var, activity));
            }
            wx1 wx1Var = new wx1(this, activity, (byte) 0);
            this.g2 = wx1Var;
            wx1Var.setScaleType(scaleType);
            r1c.s(wx1Var, i7, k0cVar, PorterDuff.Mode.MULTIPLY);
            wx1Var.setImageResource(2131232200);
            tx9 d02 = p0c.d0(J0(i8), 1, -1);
            n1c M7 = r1c.M(i8);
            wx1Var.setBackground(d02);
            r1c.j(wx1Var, d02, null, M7, k0cVar);
            sx1Var2.addView(wx1Var, n6f.e(44, 44, 85));
            i = 4;
            wx1Var.setOnClickListener(new rw1(this, (byte) 4));
            wx1Var.setContentDescription(wi6.M0(2131754917, null));
            y2(1);
        } else {
            i = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        sc scVar = new sc(activity);
        this.h2 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView3, i7, k0cVar, mode2);
        tx9 d03 = p0c.d0(J0(i8), 1, bm.M(16.0f));
        n1c M8 = r1c.M(i8);
        imageView3.setBackground(d03);
        r1c.j(imageView3, d03, null, M8, k0cVar);
        sx1Var.addView(imageView3, n6f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(wi6.M0(2131755003, null));
        bdf.a(imageView3);
        imageView3.setOnClickListener(new rw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231565);
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, i7, k0cVar, mode2);
        tx9 d04 = p0c.d0(J0(i8), 1, bm.M(16.0f));
        n1c M9 = r1c.M(i8);
        imageView4.setBackground(d04);
        r1c.j(imageView4, d04, null, M9, k0cVar);
        sx1Var.addView(imageView4, n6f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(wi6.M0(2131754018, null));
        bdf.a(imageView4);
        imageView4.setOnClickListener(new rw1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(2131232723);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        r1c.s(imageView5, p0c.Ql, k0cVar, mode);
        sx1Var.addView(imageView5, n6f.e(44, 44, 85));
        sx1 sx1Var3 = new sx1(this, activity, (byte) 2);
        this.p2 = sx1Var3;
        sx1Var3.setClipChildren(false);
        sx1Var3.setClipToPadding(false);
        sx1Var.addView(sx1Var3, n6f.e(100, 44, 85));
        a aVar = new a(this, activity, k0cVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        sx1Var3.addView(aVar, n6f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231515).mutate();
        this.B4 = mutate;
        r1c.x(this, mutate, i7, k0cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231523).mutate();
        this.C4 = mutate2;
        r1c.x(this, mutate2, i7, k0cVar, mode2);
        ay1 ay1Var = new ay1(this, activity);
        this.c1 = ay1Var;
        ay1Var.setImportantForAccessibility(2);
        int M10 = bm.M(10.0f);
        ay1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(ay1Var, n6f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? cm2Var = new cm2();
        this.E2 = cm2Var;
        imageView6.setImageDrawable(cm2Var);
        imageView6.setContentDescription(wi6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        tx9 d05 = p0c.d0(J0(i8), 1, -1);
        n1c M11 = r1c.M(i8);
        imageView6.setBackground(d05);
        r1c.j(imageView6, d05, null, M11, k0cVar);
        sx1Var3.addView(imageView6, n6f.e(44, 44, 85));
        imageView6.setOnClickListener(new rw1(this, (byte) 11));
        if (c()) {
            i2 = 2131231520;
        } else {
            i2 = 2131232724;
        }
        cy1 cy1Var = new cy1(this, activity, i2, k0cVar);
        this.K0 = cy1Var;
        cy1Var.setVisibility(i);
        cy1Var.setContentDescription(wi6.M0(2131745224, null));
        cy1Var.setSoundEffectsEnabled(false);
        cy1Var.setScaleX(0.1f);
        cy1Var.setScaleY(0.1f);
        cy1Var.setAlpha(0.0f);
        sx1Var3.addView(cy1Var, n6f.e(100, 44, 85));
        cy1Var.setOnClickListener(new rw1(this, (byte) 12));
        cy1Var.setOnLongClickListener(new jx1(this, (byte) 0));
        if (bm.E1()) {
            sx1Var3.setOnLongClickListener(new jx1(this, (byte) 0));
        }
        kfa kfaVar = new kfa(activity, k0cVar);
        this.J0 = kfaVar;
        kfaVar.setVisibility(i);
        kfaVar.setOnClickListener(new rw1(this, (byte) 17));
        sx1Var3.addView(kfaVar, n6f.e(44, 44, 85));
        c02 c02Var = new c02(activity);
        xxa xxaVar = (xxa) c02Var.c;
        this.G0 = c02Var;
        xxaVar.setTextSize(16);
        c02Var.invalidate();
        c02Var.setVisibility(i);
        c02Var.setSoundEffectsEnabled(false);
        c02Var.setScaleX(0.1f);
        c02Var.setScaleY(0.1f);
        c02Var.setAlpha(0.0f);
        c02Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        xxaVar.setGravity(21);
        c02Var.invalidate();
        xxaVar.setTextColor(J0(i7));
        c02Var.invalidate();
        sx1Var3.addView(c02Var, n6f.e(74, 44, 85));
        c02Var.setOnClickListener(new rw1(this, (byte) 20));
        c02Var.setOnLongClickListener(new jx1(this, (byte) 1));
        SharedPreferences d1 = pk7.d1();
        this.m3 = d1.getInt("kbd_height", bm.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", bm.M(200.0f));
        X1(false, false);
        Q(false);
        K();
        c0();
    }

    public static boolean O(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.O(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static int Q2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float R2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int S2(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static void T1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static float U2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return m0c.B(i, 2.0f, 3.0f, i * i);
    }

    public static float V2(float f, float f2, float f3, float f4, float f5, float f6) {
        return m0c.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public fc7 getThreadMessage() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.n4;
        }
        return null;
    }

    public int getThreadMessageId() {
        fc7 fc7Var;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && (fc7Var = zv1Var.n4) != null) {
            return fc7Var.i1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.y4) {
            return this.F3 + "_" + zv1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence r(ArrayList arrayList, CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        bn bnVar;
        Collections.sort(arrayList, uz6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ls4.a(charSequence, false));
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
                            flc flcVar = new flc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(flcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            flc flcVar2 = new flc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(flcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            hzb hzbVar = new hzb(obj2, 0);
                            int i7 = messageEntity.offset;
                            uz6.f(hzbVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                hzb hzbVar2 = new hzb(obj3, 0);
                                int i8 = messageEntity.offset;
                                uz6.f(hzbVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                hzb hzbVar3 = new hzb(obj4, 0);
                                int i9 = messageEntity.offset;
                                uz6.f(hzbVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                hzb hzbVar4 = new hzb(obj5, 0);
                                int i10 = messageEntity.offset;
                                uz6.f(hzbVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                hzb hzbVar5 = new hzb(obj6, 0);
                                int i11 = messageEntity.offset;
                                uz6.f(hzbVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                elc elcVar = new elc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(elcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                ls4 ls4Var = new ls4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(ls4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                hzb hzbVar6 = new hzb(obj8, 0);
                                int i16 = messageEntity.offset;
                                uz6.f(hzbVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    bnVar = new bn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    bnVar = new bn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(bnVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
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
                        rc9.e(spannableStringBuilder, i21, i24, z4);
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
                rc9.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = sy3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                zf4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(in5 in5Var) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            in5Var.l(zv1Var.M);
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
        c02 c02Var = this.G0;
        c02Var.setVisibility(i);
        if (z) {
            if (c02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = bm.M(f);
        } else {
            i2 = 0;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, bm.M(9.0f), i2, bm.M(10.0f));
        }
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        d1c d1cVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(d1cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(d1cVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void A0(boolean z) {
        wx1 wx1Var = this.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        d1c d1cVar = this.e2;
        if (d1cVar != null && !this.N2 && !this.u3 && !N2() && this.Q3 == null) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null || ty1Var.length() <= 0) {
                this.z7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    r2();
                }
                x1();
                this.y = 0.0f;
                this.A7 = bm.M(8.0f);
                r2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(bm.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new sw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(d1cVar, this.O4, 1.0f), ofFloat, A());
                if (wx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || wx1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        wx1Var.setAlpha(0.0f);
                        wx1Var.setScaleX(0.88f);
                        wx1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(wx1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(wx1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(wx1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(a73.h);
                animatorSet.start();
            }
        }
    }

    public final void A1() {
        if (this.J1 || this.S1 != null) {
            bm.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            z1d z1dVar = this.S1;
            if (z1dVar != null) {
                if (z1dVar.c.hasFocus()) {
                    bm.x1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            V1(false);
            v(0.0f);
            vg9 vg9Var = this.i1;
            if (vg9Var != null) {
                vg9Var.setVisibility(8);
            }
            fd9 fd9Var = this.h1;
            if (fd9Var != null) {
                fd9Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.O7);
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null) {
                bm.r(this.b6);
                cy1Var.setIconDimmed(false);
            }
        }
    }

    public final void A2() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setTranslationX(this.I + this.H);
        }
    }

    public final boolean B() {
        lq0 lq0Var = this.m0;
        if (lq0Var != null && lq0Var.w) {
            return true;
        }
        return false;
    }

    public final fz1 B0(fc7 fc7Var, boolean z) {
        CharSequence textToUse;
        ?? fc7Var2 = new fc7(fc7Var.K1, fc7Var.k, true, true);
        if (z) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                textToUse = "";
            } else {
                textToUse = ty1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            fc7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            fc7Var2.z = fc7.M5(sy3.m(spannableStringBuilder, p0c.i2.getFontMetricsInt(), false, null, 0), Z, p0c.i2.getFontMetricsInt(), false);
        }
        return fc7Var2;
    }

    public final void B1() {
        long j;
        int i;
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            xz1 xz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            xz1Var.u1(2, 0, i, this.l7, 0L, true);
            this.l7 = 0L;
            this.K0.setEffect(0L);
        } else {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null && fc7Var == this.S3) {
                MediaController.y().l(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (l21.a) {
                nu9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.y().i(true);
        uz6 e0 = uz6.e0(this.R);
        long j2 = this.F3;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.y4) {
            j = zv1Var.c();
        } else {
            j = 0;
        }
        e0.F1(j2, j, null);
        MediaController.y().A0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        Q(true);
    }

    public final void B2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        mz1 mz1Var;
        this.B0 = false;
        boolean z7 = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!bf2.v(chat) && (!bf2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = bf2.t(chat);
            boolean q = bf2.q(chat);
            this.A0 = q;
            if (!this.b && !q) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.B0 = z6;
            if (z6) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            this.n = f;
            w2();
            if (!this.B0 && (mz1Var = this.V0) != null) {
                mz1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = bf2.s(chat);
            this.z0 = bf2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!bf2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && bf2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.R7 && gxe.a(getContext())) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l1 = z3;
        if (this.n1 && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.b1 = z4;
        m0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.p(this.q1);
            if (!rq3.h()) {
                rq3.k();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = J0(p0c.Fl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ay1 ay1Var = this.c1;
        ay1Var.setColorFilter(porterDuffColorFilter);
        ay1Var.invalidate();
        x2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = pk7.e1().getBoolean("currentModeVideo", false);
        }
        if (!this.z0 && !z8 && !this.l1) {
            if (!this.T2) {
                z7 = false;
            }
        } else {
            z7 = z8;
        }
        if (this.l1 && !this.o1) {
            z7 = false;
        }
        X1(z7, false);
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.invalidate();
    }

    public final boolean C() {
        sz1 D = D();
        if (!TextUtils.equals(D.a, this.R2.a) || !uz6.N(this.R2.b, D.b)) {
            return true;
        }
        return false;
    }

    public final void C0() {
        if (this.y6 == null && this.F0 != null) {
            tq3 tq3Var = new tq3(this.F0);
            this.y6 = tq3Var;
            tq3Var.C = true;
            tq3Var.D = true;
            tq3Var.F = 0.0f;
            tq3Var.E = bm.M(5.0f);
            zb2 G0 = G0();
            if (G0 != null) {
                if (this.K6 == null) {
                    this.K6 = new gq3();
                }
                if (G0.n == null) {
                    G0.n = new n11(this, G0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), bm.q.x);
            tq3 tq3Var2 = this.y6;
            int M = bm.M(160.0f);
            tq3Var2.getClass();
            e7b e7bVar = tq3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (bm.M(4.0f) + max) * M;
                int[] iArr = tq3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        tq3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(bm.M(24.0f), bm.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = tq3Var2.w;
                    int i2 = tq3Var2.x;
                    tq3Var2.w = 0;
                    tq3Var2.x = createBitmap.getHeight();
                    int f = tq3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = tq3Var2.i;
                        int i4 = i3 * 3;
                        e7bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    e7bVar.b(canvas, 1.0f);
                    e7bVar.a();
                    tq3Var2.k = 0;
                    tq3Var2.w = i;
                    tq3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void C1(TL_iv.RichMessage richMessage) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            uz6.e0(this.R).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public void C2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.C2(int, boolean):void");
    }

    public final sz1 D() {
        CharSequence textToUse;
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            textToUse = "";
        } else {
            textToUse = ty1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {bm.q1(textToUse)};
        ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, true, true);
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

    public final cq3 D0() {
        cq3 cq3Var = this.j1;
        if (cq3Var == null) {
            cq3 cq3Var2 = new cq3(getContext(), new d(this));
            this.j1 = cq3Var2;
            return cq3Var2;
        }
        return cq3Var;
    }

    public final void D1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        sy3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        bn[] bnVarArr = (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class);
        if (bnVarArr != null) {
            for (bn bnVar : bnVarArr) {
                bnVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), qm.f());
            }
        }
        rc9.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        F1(z, i, i2, 0L, true);
    }

    public final void D2() {
        int J0 = J0(p0c.Uf);
        int J02 = J0(p0c.De);
        int J03 = J0(p0c.Pf);
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            fd9Var.h(J0, "Cup Red");
            this.h1.h(J0, "Box Red");
            this.h1.h(J03, "Cup Grey");
            this.h1.h(J03, "Box Grey");
            this.h1.h(J03, "Box_Grey 2");
            this.h1.h(J03, "Line 1");
            this.h1.h(J03, "Line 2");
            this.h1.h(J03, "Line 3");
            this.h1.h(J02, "Line 1 Dup");
            this.h1.h(J02, "Line 2 Dup");
            this.h1.h(J02, "Line 3 Dup");
        }
    }

    public final float E(boolean z) {
        float f;
        float f2;
        int i;
        mn0 mn0Var = this.J7;
        ob4 ob4Var = this.I7;
        if (z) {
            if (ob4Var.h) {
                f = ob4Var.g;
            } else {
                f = ob4Var.f;
            }
            f2 = mn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ob4Var.f;
            f2 = mn0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final q1d E0() {
        q1d q1dVar = this.r1;
        if (q1dVar == null) {
            q1d q1dVar2 = new q1d(getContext(), new c(this));
            this.r1 = q1dVar2;
            return q1dVar2;
        }
        return q1dVar;
    }

    public boolean E1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.E1():boolean");
    }

    public final void E2() {
        boolean z;
        su9 su9Var = this.r2;
        if (su9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            cy1 cy1Var = this.K0;
            ImageView imageView = this.S0;
            ux1 ux1Var = this.R0;
            if (z) {
                su9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.setVisibility(8);
                }
                ux1Var.setVisibility(8);
                imageView.setVisibility(0);
                cy1Var.setLocked(!znc.h(this.R).p());
            } else {
                su9Var.setVisibility(8);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setVisibility(0);
                }
                ux1Var.setVisibility(0);
                imageView.setVisibility(8);
                cy1Var.setLocked(false);
            }
            v2();
            if (z2 != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean F() {
        ty1 ty1Var;
        Editable text;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && !zv1Var.z() && !this.k6) {
            cq3 cq3Var = this.j1;
            if (cq3Var == null || !cq3Var.q()) {
                if (this.s2) {
                    if (this.t2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.Q3 == null && (ty1Var = this.F0) != null && (text = ty1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public boolean F1(final boolean r40, final int r41, final int r42, long r43, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.F1(boolean, int, int, long, boolean):boolean");
    }

    public final void F2(boolean z) {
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
        boolean y = qi3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = pk7.u1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            if (bf2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                s63 s63Var = this.f0;
                if (s63Var == null) {
                    s63Var = new s63(getContext(), 2131231518);
                    this.f0 = s63Var;
                }
                s63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            d1c d1cVar = this.e2;
            if (d1cVar != null) {
                if (d1cVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                y2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.O3 != null && !c() && this.O3.M()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !this.A2 && !this.u3) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            h0();
        }
        dy1 dy1Var = this.y2;
        if (dy1Var != null) {
            if ((dy1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
                if (imageView != null) {
                    if (z3 || !z2 || this.y2.getVisibility() == 0) {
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
            dy1 dy1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            dy1Var2.setTag(num);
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
        AnimatorSet animatorSet = this.B2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B2 = null;
        }
        float f4 = 0.0f;
        float f5 = 0.1f;
        if (z && !z2) {
            dy1 dy1Var3 = this.y2;
            if (dy1Var3 != null) {
                if (z4) {
                    dy1Var3.setVisibility(0);
                }
                this.y2.setPivotX(bm.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                dy1 dy1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dy1Var4, View.ALPHA, f4);
                dy1 dy1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dy1Var5, View.SCALE_X, f3);
                dy1 dy1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(dy1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new px1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        dy1 dy1Var7 = this.y2;
        if (dy1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dy1Var7.setVisibility(i2);
            dy1 dy1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dy1Var8.setAlpha(f);
            dy1 dy1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            dy1Var9.setScaleX(f2);
            dy1 dy1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            dy1Var10.setScaleY(f5);
            if (imageView != null) {
                if (!z2 || this.y2.getVisibility() == 0) {
                    i4 = 8;
                }
                imageView.setVisibility(i4);
            }
            this.y2.setTranslationX(0.0f);
        } else if (imageView != null) {
            if (!z2) {
                i4 = 8;
            }
            imageView.setVisibility(i4);
        }
    }

    public final void G() {
        b6 b6Var = this.e1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.i3 = null;
        this.Y5 = false;
        Y0();
        if (this.e2 != null) {
            this.y = 0.0f;
            r2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.c();
        G2(true);
    }

    public final zb2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof zb2) {
                return (zb2) parent;
            }
        }
        return null;
    }

    public final void G1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                N0(false);
            } else if (z3) {
                p1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.H(true, z, z2, true);
        }
        O1(false, !this.Y2);
    }

    public void G2(boolean z) {
        H2(false, z);
    }

    public final void H() {
        int i;
        if (this.T2 && this.d1) {
            xz1 xz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            xz1Var.u1(5, 0, i, this.l7, 0L, true);
            this.l7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.j0(0);
            MediaController.y().A0(0, 0, false, false);
        }
        this.u3 = false;
        C2(2, true);
    }

    public final long H0() {
        if (this.F1 > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = this.F1;
            if (uptimeMillis < j) {
                return Math.max(16L, j - SystemClock.uptimeMillis());
            }
            return 250L;
        }
        return 250L;
    }

    public final void H1() {
        in5 in5Var = this.M;
        if (in5Var == null) {
            return;
        }
        in5Var.u(sy3.p(bm.W2(wi6.a0(null, null, 2131743239, moc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 10)));
        in5 in5Var2 = this.M;
        in5Var2.h = in5.a(in5Var2.getText(), this.M.getTextPaint());
    }

    public final void H2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        ty1 ty1Var;
        bja bjaVar;
        bja bjaVar2;
        AnimatorSet animatorSet;
        sx1 sx1Var;
        if (this.O3 != null) {
            c0();
            if (this.R7) {
                peer2 = this.O3.h();
                chat = null;
            } else {
                TLRPC.Chat M0 = pk7.u1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = pk7.u1(this.R).N0(-this.F3);
                if (N0 != null) {
                    peer = N0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = M0;
                peer2 = peer3;
            }
            if (peer2 == null && this.O3.v() != null && !this.O3.v().peers.isEmpty()) {
                peer2 = this.O3.v().peers.get(0).peer;
            }
            zv1 zv1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.v() == null || this.O3.v().peers.size() > 1) && !T0() && !X0() && (((animatorSet = this.i3) == null || !animatorSet.isRunning() || this.Y5) && (((sx1Var = this.f1) == null || sx1Var.getVisibility() != 0) && ((this.R7 || ((!bf2.V(chat) || bf2.k(chat)) && !bf2.p0(chat))) && (zv1Var == null || zv1Var.h4 != 9)))))) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                i0();
            }
            if (peer2 != null) {
                int i = (peer2.channel_id > 0L ? 1 : (peer2.channel_id == 0L ? 0 : -1));
                int i2 = this.R;
                if (i != 0) {
                    TLRPC.Chat M02 = pk7.u1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (bjaVar2 = this.q0) != null) {
                        bjaVar2.setAvatar(M02);
                        this.q0.setContentDescription(wi6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(peer2.user_id));
                    if (Z1 != null && (bjaVar = this.q0) != null) {
                        bjaVar.setAvatar(Z1);
                        this.q0.setContentDescription(wi6.a0(null, null, 2131754771, yx2.m(0, Z1.first_name, Z1.last_name)));
                    }
                }
            }
            bja bjaVar3 = this.q0;
            if (bjaVar3 == null || bjaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = bm.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            bja bjaVar4 = this.q0;
            if (bjaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bjaVar4.getLayoutParams();
                bja bjaVar5 = this.q0;
                if (z3) {
                    f3 = ((-bjaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-bjaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                bja bjaVar6 = this.q0;
                if (bjaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) bjaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                ux1 ux1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (ty1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + ty1Var.getLeft();
                    float translationX2 = ux1Var.getTranslationX() + ux1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    ty1 ty1Var2 = this.F0;
                    ty1Var2.getViewTreeObserver().addOnPreDrawListener(new hz1(this, ty1Var2, translationX, translationX2));
                } else if ((this.R7 || (zv1Var != null && zv1Var.Z6() == 0 && zv1Var.h6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    bja bjaVar7 = this.q0;
                    if (bjaVar7 != null) {
                        bjaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    A2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new um(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new iz1(this, z3, f, f8, f7, f6));
                    duration.start();
                    bja bjaVar8 = this.q0;
                    if (bjaVar8 != null) {
                        bjaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    bja bjaVar9 = this.q0;
                    if (bjaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        bjaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    ux1Var.setTranslationX(f5);
                    this.H = f5;
                    A2();
                    bja bjaVar10 = this.q0;
                    if (bjaVar10 != null) {
                        bjaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final void I() {
        wx1 wx1Var;
        zv1 zv1Var;
        if (this.M == null && (wx1Var = this.z2) != null && wx1Var.getRight() != 0 && (zv1Var = this.E3) != null && yk0.d(zv1Var.v8)) {
            SharedPreferences sharedPreferences = pk7.u1(this.R).a4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), true)) {
                SharedPreferences.Editor edit = pk7.u1(this.R).a4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), false).apply();
                in5 in5Var = new in5(getContext(), 3);
                this.M = in5Var;
                in5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                H1();
                this.M.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - bm.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, n6f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                in5 in5Var2 = this.M;
                in5Var2.r0 = new gx1(this, (byte) 24);
                in5Var2.d = 8000L;
                in5Var2.x();
            }
        }
    }

    public final boolean I0(float[] fArr) {
        cy1 cy1Var = this.K0;
        if (cy1Var != null && cy1Var.p0) {
            cy1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(cy1Var.getTranslationX()), iArr[1] - Math.round(cy1Var.getTranslationY())};
            View rootView = cy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + cy1Var.k0) - cy1Var.m0 <= rootView.getWidth() && iArr[0] + cy1Var.k0 + cy1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + cy1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + cy1Var.l0;
                fArr[2] = cy1Var.m0;
                fArr[3] = i + cy1Var.n0;
                fArr[4] = i2 + cy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void I1(kp6 kp6Var, boolean z) {
        this.y7 = kp6Var;
        if (kp6Var.m() == 1 && ((TL_bots.BotInfo) kp6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) kp6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.S7 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.S7 = 2;
            } else {
                this.S7 = 1;
            }
        } else {
            this.S7 = 1;
        }
        kq0 kq0Var = this.o0;
        if (kq0Var != null) {
            kq0Var.E(kp6Var);
        }
        s2(z);
        N(z);
    }

    public final void I2() {
        int b;
        int i;
        int i2;
        long starsPrice = getStarsPrice();
        if (starsPrice > 0) {
            starsPrice *= getMessagesCount();
        }
        boolean z = true;
        if (this.l5 != starsPrice) {
            View sendButtonInternal = getSendButtonInternal();
            this.l5 = starsPrice;
            View sendButtonInternal2 = getSendButtonInternal();
            if (sendButtonInternal != sendButtonInternal2) {
                sendButtonInternal2.setVisibility(sendButtonInternal.getVisibility());
                sendButtonInternal2.setAlpha(sendButtonInternal.getAlpha());
                sendButtonInternal2.setScaleX(sendButtonInternal.getScaleX());
                sendButtonInternal2.setScaleY(sendButtonInternal.getScaleY());
                sendButtonInternal.setVisibility(8);
            }
            this.K0.i(1, starsPrice, true);
            y2(this.i7);
        }
        if (this.R7) {
            Y();
            boolean w = w();
            int i3 = this.R;
            if (w) {
                int[] iArr = pk7.u1(i3).W3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = bn5.b(i3, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i4 = b - this.e0;
                    if (this.R7) {
                        i = 5;
                    } else {
                        i = 100;
                    }
                    if (i4 <= i) {
                        if (i4 < -9999) {
                            i4 = -9999;
                        }
                        Y();
                        NumberTextView numberTextView = this.c0;
                        if (numberTextView.getVisibility() != 0) {
                            z = false;
                        }
                        numberTextView.a(i4, z);
                        if (this.c0.getVisibility() != 0) {
                            this.c0.setVisibility(0);
                            this.c0.setAlpha(0.0f);
                            this.c0.setScaleX(0.5f);
                            this.c0.setScaleY(0.5f);
                        }
                        this.c0.animate().setListener(null).cancel();
                        this.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                        NumberTextView numberTextView2 = this.c0;
                        if (i4 < 0) {
                            i2 = p0c.j7;
                        } else {
                            i2 = p0c.s6;
                        }
                        numberTextView2.setTextColor(J0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qx1(this, (byte) 3));
                }
            }
        }
    }

    public final void J() {
        boolean z;
        ty1 ty1Var = this.F0;
        if ((ty1Var == null || TextUtils.isEmpty(ty1Var.getText())) && !this.o3 && !this.Z3 && !U0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X();
        }
        lq0 lq0Var = this.m0;
        if (lq0Var != null) {
            boolean z2 = lq0Var.f;
            if (z2 != z) {
                lq0Var.f = z;
                lq0Var.requestLayout();
                lq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ux1 ux1Var = this.R0;
                Float valueOf = Float.valueOf(ux1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ux1Var, valueOf);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    hashMap.put(ty1Var2, Float.valueOf(ty1Var2.getX()));
                }
            }
        }
    }

    public final int J0(int i) {
        if (i == p0c.Of) {
            i = p0c.Je;
        }
        k0c k0cVar = this.K4;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    public final void J1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        s2(z2);
    }

    public final void J2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J2():void");
    }

    public final void K() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null) {
            return;
        }
        B2(zv1Var.e, zv1Var.v8);
    }

    public final boolean K0() {
        if (this.S7 == 3) {
            return true;
        }
        return false;
    }

    public final void K1(defpackage.fc7 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.K1(fc7, boolean, boolean):void");
    }

    public final void K2() {
        boolean z;
        cy1 cy1Var = this.K0;
        if (cy1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !v1()) {
            z = true;
        } else {
            z = false;
        }
        ow1 ow1Var = this.b6;
        bm.r(ow1Var);
        if (z) {
            bm.h3(ow1Var, 250L);
        } else {
            cy1Var.setIconDimmed(false);
        }
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        fc7 fc7Var;
        ty1 ty1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        ghd ghdVar;
        boolean z4 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            if (i > 0) {
                z4 = true;
            }
            this.o3 = z4;
            J();
            return;
        }
        if (i > bm.M(50.0f) && this.o3 && !bm.E) {
            if (z) {
                this.n3 = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                pk7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean U0 = U0();
        oya oyaVar = this.b2;
        zv1 zv1Var = this.E3;
        if (U0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (zv1Var != null && zv1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) zv1Var.getParentLayout()).t(false);
            }
            if (this.U2 == 1) {
                jz1 jz1Var = this.w2;
                if (!jz1Var.f) {
                    i2 = Math.min(jz1Var.getKeyboardHeight(), i2);
                }
            }
            int i5 = this.U2;
            if (i5 == 0) {
                view = this.V0;
            } else if (i5 == 1) {
                view = this.w2;
            } else {
                view = null;
            }
            jz1 jz1Var2 = this.w2;
            if (jz1Var2 != null) {
                jz1Var2.setPanelHeight(i2);
                ghd ghdVar2 = this.G7;
                if (ghdVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((jhd) ghdVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = bm.q.x) || layoutParams.height != i2) && ((ghdVar = this.G7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (ghdVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (oyaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        oyaVar.requestLayout();
                        l1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && u1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.G7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new qx1(this, (byte) 0));
                            bm.h3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            l1();
            return;
        }
        this.A3 = i;
        this.B3 = z;
        boolean z5 = this.o3;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o3 = z2;
        J();
        if (this.o3 && U0() && this.q4 == null) {
            i2(0, this.U2, true, true);
        } else if (!this.o3 && !U0() && (fc7Var = this.b3) != null && this.I3 != fc7Var && !K0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(zv1Var) && (((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = oyaVar.I;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            i2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !U0()) {
            this.p3 = 0;
            oyaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            bm.r(this.g4);
        }
        l1();
    }

    public final boolean L0() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void L1(fc7 fc7Var, String str, boolean z, boolean z2) {
        ty1 ty1Var;
        TLRPC.User user;
        nia b;
        String str2;
        if (str != null && getVisibility() == 0 && (ty1Var = this.F0) != null) {
            zfa zfaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = ty1Var.getText().toString();
                if (fc7Var != null && qi3.y(this.F3)) {
                    user2 = pk7.u1(this.S.a).Z1(Long.valueOf(fc7Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = ho4.x(str, "@", moc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder m = o40.m(str, " ");
                    m.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = m.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                ty1 ty1Var2 = this.F0;
                ty1Var2.setSelection(ty1Var2.getText().length());
                this.G3 = false;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.D0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    o1();
                }
            } else if (this.H0 > 0 && !c()) {
                xz1 xz1Var2 = this.O3;
                if (xz1Var2 != null) {
                    c02 c02Var = this.G0;
                    xz1Var2.N0(c02Var, ((xxa) c02Var.c).getText(), true);
                }
            } else {
                if (fc7Var != null && qi3.y(this.F3)) {
                    user = pk7.u1(this.S.a).Z1(Long.valueOf(fc7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = nia.b(ho4.x(str, "@", moc.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = nia.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null) {
                    zfaVar = zv1Var.W6();
                }
                b.K = zfaVar;
                b.Q = this.l7;
                this.l7 = 0L;
                this.K0.setEffect(0L);
                u(b);
                pia.B(this.R).q0(b);
            }
        }
    }

    public final long L2(String str, Runnable runnable) {
        long j;
        op1 op1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.P6 = true;
        }
        try {
            if (!this.u3 && this.Q3 != null) {
                B1();
                if (runnable == null) {
                    j = 420;
                    if (!this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
                        this.X1 = 0L;
                        this.D1 = true;
                        H();
                    }
                    op1Var = new op1(this, str, runnable, (byte) 6);
                    if (j > 0 && runnable != null) {
                        op1Var.run();
                        return j;
                    }
                    bm.h3(op1Var, j);
                    return j;
                }
            }
            H();
            op1Var = new op1(this, str, runnable, (byte) 6);
            if (j > 0) {
            }
            bm.h3(op1Var, j);
            return j;
        } finally {
            this.D1 = false;
        }
        j = 0;
        if (!this.u3) {
        }
        this.X1 = 0L;
        this.D1 = true;
    }

    public final void M() {
        k0c k0cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.p7;
        ImageView imageView = this.x2;
        wx1 wx1Var = this.g2;
        ux1 ux1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((k0cVar = this.K4) == null ? p0c.I.o() : k0cVar.a())) {
            if (this.m7 == null) {
                this.m7 = new Paint();
            }
            Paint paint = this.n7;
            if (paint == null) {
                paint = new Paint();
                this.n7 = paint;
            }
            Paint[] paintArr = {this.m7, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.m7.setAlpha(179);
            this.m7.setColorFilter(new PorterDuffColorFilter(fp2.f(0.2f, -1, J0(p0c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.n7.setAlpha(138);
            this.o7 = true;
            T1(ux1Var, true, this.m7);
            T1(wx1Var, true, this.m7);
            boolean g1 = p0c.g1(k0cVar);
            T1(this.m2, g1, this.m7);
            T1(imageView, g1, this.m7);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                T1((View) obj, g1, this.m7);
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null && ty1Var.length() == 0) {
                z = true;
            }
            T1(ty1Var, z, this.n7);
        } else if (this.o7) {
            this.o7 = false;
            T1(ux1Var, false, null);
            T1(wx1Var, false, null);
            T1(this.m2, false, null);
            T1(imageView, false, null);
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                T1((View) obj2, false, null);
            }
            T1(this.F0, false, null);
        }
    }

    public final void M0() {
        in5 in5Var = this.O;
        if (in5Var != null) {
            in5Var.f(true);
        }
        in5 in5Var2 = this.M;
        if (in5Var2 != null) {
            in5Var2.f(true);
        }
    }

    public final void M1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        bm.g3(new gx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            xw7 f = xw7.f(this.R);
            int i2 = xw7.n2;
            f.n(this, i2);
            xw7 f2 = xw7.f(this.R);
            int i3 = xw7.q2;
            f2.n(this, i3);
            xw7 f3 = xw7.f(this.R);
            int i4 = xw7.r2;
            f3.n(this, i4);
            xw7 f4 = xw7.f(this.R);
            int i5 = xw7.o2;
            f4.n(this, i5);
            xw7 f5 = xw7.f(this.R);
            int i6 = xw7.c6;
            f5.n(this, i6);
            xw7 f6 = xw7.f(this.R);
            int i7 = xw7.p2;
            f6.n(this, i7);
            xw7 f7 = xw7.f(this.R);
            int i8 = xw7.m2;
            f7.n(this, i8);
            xw7 f8 = xw7.f(this.R);
            int i9 = xw7.s;
            f8.n(this, i9);
            xw7 f9 = xw7.f(this.R);
            int i10 = xw7.t2;
            f9.n(this, i10);
            xw7 f10 = xw7.f(this.R);
            int i11 = xw7.v2;
            f10.n(this, i11);
            xw7 f11 = xw7.f(this.R);
            int i12 = xw7.g2;
            f11.n(this, i12);
            xw7 f12 = xw7.f(this.R);
            int i13 = xw7.B0;
            f12.n(this, i13);
            xw7 f13 = xw7.f(this.R);
            int i14 = xw7.K;
            f13.n(this, i14);
            xw7 f14 = xw7.f(this.R);
            int i15 = xw7.p1;
            f14.n(this, i15);
            xw7 f15 = xw7.f(this.R);
            int i16 = xw7.u2;
            f15.n(this, i16);
            xw7 f16 = xw7.f(this.R);
            int i17 = xw7.U2;
            f16.n(this, i17);
            xw7 f17 = xw7.f(this.R);
            int i18 = xw7.b3;
            f17.n(this, i18);
            xw7 f18 = xw7.f(this.R);
            int i19 = xw7.n5;
            f18.n(this, i19);
            xw7 f19 = xw7.f(this.R);
            int i20 = xw7.W3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            xw7.f(this.R).b(this, i2);
            xw7.f(this.R).b(this, i3);
            xw7.f(this.R).b(this, i4);
            xw7.f(this.R).b(this, i5);
            xw7.f(this.R).b(this, i6);
            xw7.f(this.R).b(this, i7);
            xw7.f(this.R).b(this, i8);
            xw7.f(this.R).b(this, i9);
            xw7.f(this.R).b(this, i10);
            xw7.f(this.R).b(this, i11);
            xw7.f(this.R).b(this, i12);
            xw7.f(this.R).b(this, i13);
            xw7.f(this.R).b(this, i14);
            xw7.f(this.R).b(this, i15);
            xw7.f(this.R).b(this, i16);
            xw7.f(this.R).b(this, i17);
            xw7.f(this.R).b(this, i18);
            xw7.f(this.R).b(this, i19);
            xw7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (qi3.y(this.F3)) {
            this.A0 = bf2.q(pk7.u1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        F2(false);
        z2(false);
        P();
        K();
        x2(false);
        if (this.F0 != null) {
            zv1 zv1Var = this.E3;
            if (zv1Var != null && zv1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            G2(z2);
        }
    }

    public final void M2() {
        String str;
        fr3 fr3Var;
        if (this.r1 != null && !this.P && !qi3.B(this.F3)) {
            ?? obj = new Object();
            q1d q1dVar = this.r1;
            ah2 ah2Var = new ah2(obj, (byte) 16);
            if (q1dVar.N && q1dVar.c == 2) {
                if (q1dVar.I != null) {
                    q1dVar.k(true);
                }
                if (!pk7.e1().getBoolean("voice_field_save_text", true)) {
                    ah2Var.a(null);
                } else {
                    n7 n7Var = q1dVar.b0;
                    if (n7Var == null && q1dVar.j0 == null && (fr3Var = q1dVar.f) != null) {
                        q1dVar.f = null;
                        if (jhf.a == q1dVar) {
                            jhf.a = null;
                        }
                        tp3 tp3Var = q1dVar.d;
                        if (tp3Var != null) {
                            tp3Var.d();
                        }
                        q1dVar.H = fr3Var;
                        q1dVar.I = ah2Var;
                        fr3Var.p();
                        bm.h3(q1dVar.J, 1200L);
                        zf4.b("VoiceLive: field: sent while listening, waiting for the last words");
                    } else {
                        if (n7Var != null && n7Var.getText() != null) {
                            str = q1dVar.b0.getText().toString();
                        } else {
                            str = q1dVar.n;
                        }
                        ah2Var.a(q1dVar.o(0L, -1L, str));
                    }
                }
                MediaController.y().I1 = obj;
            }
        }
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        fc7 fc7Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (l74.g(this.R).e(str, this.y7) > 0 || ((fc7Var = this.I3) != null && fc7.m3(fc7Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        mn0 mn0Var = this.L7;
        if (mn0Var.f != z2) {
            z3 = true;
        }
        mn0Var.a(z2, z);
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.y = z2;
            cy1Var.invalidate();
        }
        if (z3) {
            Q(z);
        }
    }

    public final void N0(boolean z) {
        O0(z, false, true);
    }

    public final void N1(defpackage.fc7 r19, defpackage.ac7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.N1(fc7, ac7, boolean):void");
    }

    public final boolean N2() {
        ty1 ty1Var;
        if (this.P6) {
            return true;
        }
        if (this.s1 && ((ty1Var = this.F0) == null || ty1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (U0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    pk7.u1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.i1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Z1(0, true);
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.r(true);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                a2(false, true, false, true);
                if (this.n4) {
                    Q(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                Z1(0, false);
                this.V0.r(false);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                }
            } else if (this.o4) {
                a2(false, true, false, true);
                return true;
            } else {
                if (z3 && !z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                i2(0, 0, true, z4);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void O1(boolean z, boolean z2) {
        int currentPage;
        g02 g02Var;
        ty1 ty1Var;
        sx1 sx1Var;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            if (this.l3 || ((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                w2();
                z2 = false;
            }
            g02 g02Var2 = g02.f;
            g02 g02Var3 = g02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    g02Var = g02.d;
                } else {
                    return;
                }
            } else {
                mz1 mz1Var = this.V0;
                if (mz1Var == null) {
                    currentPage = pk7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = mz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())))) {
                    if (currentPage == 1) {
                        g02Var = g02.c;
                    } else {
                        g02Var = g02Var2;
                    }
                } else {
                    g02Var = g02Var3;
                }
            }
            if (!this.A0 && g02Var == g02Var3) {
                g02Var3 = g02Var2;
            } else if (this.b || g02Var == g02Var3) {
                g02Var3 = g02Var;
            }
            ux1Var.j(g02Var3, z2);
            if (g02Var3 == g02Var2 && this.V0 == null) {
                uz6.e0(this.R).Z0(true, true, false, 0);
                ArrayList arrayList = pk7.u1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    sy3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void O2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || pk7.e1().getBoolean("asr_live_text", true)) {
                q1d q1dVar = this.r1;
                if (q1dVar != null && q1dVar.N && ((b = q1dVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        bm.g3(new ow1(this, (byte) 9));
                        return;
                    }
                    q1dVar.l("field: record state " + i, true);
                } else if (q1dVar != null && q1dVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        q1dVar.l("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (q1dVar != null) {
                        q1dVar.l("record state " + i, true);
                    }
                } else {
                    bm.g3(new ow1(this, (byte) 9));
                }
            }
        }
    }

    public final void P() {
        boolean z;
        boolean z2;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.T2) {
            return;
        }
        if (this.e2 == null) {
            this.T2 = false;
            X1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (qi3.y(this.F3)) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            if (bf2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = bf2.s(M0);
            this.z0 = bf2.v(M0);
        } else {
            z = false;
        }
        if (!hqa.t0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (hqa.M0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = pk7.e1();
            if (z) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            z2 = e1.getBoolean(str, z);
        } else {
            z2 = false;
        }
        if (!this.y0 && z2) {
            z2 = false;
        }
        if (!this.z0 && !z2) {
            if (!this.T2) {
                z3 = false;
            }
        } else {
            z3 = z2;
        }
        X1(z3, false);
    }

    public final void P0(boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P0(boolean):void");
    }

    public final void P1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.F0.requestFocus();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void P2() {
        if ((this.r1 != null || ihf.a()) && !this.N2 && !this.l1) {
            E0().v();
        }
    }

    public final void Q(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q(boolean):void");
    }

    public final void Q0() {
        A1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        luc lucVar = this.g1;
        if (lucVar != null) {
            lucVar.a(true);
        }
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        luc lucVar2 = this.g1;
        if (lucVar2 != null) {
            lucVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setAlpha(1.0f);
            this.H = 0.0f;
            A2();
            this.F0.requestFocus();
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.setVisibility(8);
        }
        Y0();
    }

    public final void Q1(CharSequence charSequence, boolean z) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            this.G3 = true;
            ty1Var.setText(charSequence);
            this.F0.g(true);
            ty1 ty1Var2 = this.F0;
            ty1Var2.setSelection(ty1Var2.getText().length());
            this.G3 = false;
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.D0(this.F0.getText(), true, z);
            }
        }
    }

    public final void R() {
        int i;
        if (this.V0 != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int M = ((((this.d2 - bm.m) - bm.n) - bm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, bm.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                qy1 qy1Var = this.i4;
                if (i2 > M) {
                    ow1 ow1Var = new ow1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ghd ghdVar = this.G7;
                        int i3 = this.s4 - i;
                        if (ghdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i3), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(a73.f);
                        animatorSet2.addListener(new v5(this, ow1Var, (byte) 10));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.G7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    ty1 ty1Var = this.F0;
                    if (ty1Var != null) {
                        int selectionStart = ty1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        ty1 ty1Var2 = this.F0;
                        ty1Var2.setText(ty1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    ghd ghdVar2 = this.G7;
                    int i4 = this.s4 - i;
                    if (ghdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i4), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(a73.f);
                    animatorSet3.addListener(new qx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                ghd ghdVar3 = this.G7;
                if (ghdVar3 != null) {
                    ((jhd) ghdVar3).h(M);
                }
            }
        }
    }

    public void R0(boolean z) {
        if (this.v2 != null && this.U3) {
            gx1 gx1Var = this.W;
            if (gx1Var != null) {
                bm.r(gx1Var);
            }
            this.U3 = false;
            this.V3 = false;
            if (this.W3) {
                this.J7.a(false, z);
            }
        }
    }

    public final void R1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void S() {
        this.N7 = E(true);
        t0();
        float E = E(false);
        if (this.M7 != E) {
            this.M7 = E;
            f1(E);
        }
    }

    public final boolean S0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.S0():boolean");
    }

    public void S1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        ty1 ty1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        w2();
        float f8 = -f6;
        this.R0.setTranslationX(f8);
        if (this.F0 == null) {
            i2 = 0;
        } else {
            int M = bm.M(40.0f);
            bja bjaVar = this.q0;
            if (bjaVar != null && bjaVar.getVisibility() == 0) {
                i = bm.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            fd9Var.setTranslationX(f8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setTranslationX(f7);
        }
        l lVar = this.D2;
        if (lVar != null) {
            lVar.setTranslationX(f7);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.setTranslationX(f8);
        }
        sx1 sx1Var = this.p2;
        sx1Var.setTranslationX(f7);
        this.z1 = f3;
        sx1Var.setAlpha((1.0f - this.y1) * f3);
        ImageView imageView = this.l2;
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
        this.K = z2;
        this.E = f7;
        this.G = f3;
        r2();
        A2();
        float f9 = f6 * f5;
        if (this.J != f9) {
            this.J = f9;
            vg9 vg9Var = this.i1;
            if (vg9Var != null) {
                vg9Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float V1 = bm.V1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(ty1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(V1);
            this.F0.setScaleY(V1);
            this.F0.setHintRightOffset(bm.Y1(f3, bm.M(60.0f), 0));
        }
    }

    public final void T() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.J7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.I7.f;
            this.v2.setTranslationY(measuredHeight - (view.getMeasuredHeight() * f));
            View view2 = this.v2;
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
        if (this.e7 != z) {
            sx1 sx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = bm.M(9.0f) + i;
            sx1Var.setLayoutParams(layoutParams);
            this.e7 = z;
            int M = bm.M(44.0f);
            if (z) {
                i2 = this.v2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(M + i2);
            if (this.o4) {
                if (this.G2 == 0) {
                    a2(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public final boolean T0() {
        if (this.O2 != null) {
            return true;
        }
        return false;
    }

    public final AnimatorSet T2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(a73.g);
        return animatorSet;
    }

    public final void U() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            uz6.e0(this.R).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0() {
        if (!this.X0 && !this.Y0) {
            return false;
        }
        return true;
    }

    public final void U1(boolean z) {
        int i;
        int i2;
        if (this.R7 == z) {
            return;
        }
        this.R7 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g2.setVisibility(i);
        if (z) {
            bm.F2(this.x2);
            i2 = 4;
        } else {
            i2 = 1;
        }
        a aVar = this.a1;
        aVar.setImportantForAccessibility(i2);
        aVar.invalidate();
        if (z) {
            this.c1.setVisibility(8);
        } else {
            z1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        y2(this.i7);
        Q(false);
    }

    public final void V() {
        bm.x1(this.F0);
    }

    public final boolean V0(View view) {
        if (view != this.w2 && view != this.V0) {
            return false;
        }
        return true;
    }

    public final void V1(boolean z) {
        ValueAnimator valueAnimator = this.P1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P1 = null;
        }
        if (z) {
            float f = this.O1;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.P1 = ofFloat;
                ofFloat.addUpdateListener(new sw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(a73.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        zb2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.invalidate();
        }
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 2);
        this.m2 = wx1Var;
        vl9 vl9Var = new vl9(getContext());
        this.J2 = vl9Var;
        wx1Var.setImageDrawable(vl9Var);
        wx1 wx1Var2 = this.m2;
        int i = p0c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        k0c k0cVar = this.K4;
        r1c.s(wx1Var2, i, k0cVar, mode);
        this.J2.a(2131231505, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var3 = this.m2;
        int i2 = p0c.c6;
        r1c.R(wx1Var3, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
        this.m2.setVisibility(8);
        bm.X3(this.m2, false, 0.1f, true, false);
        if (this.o7 && p0c.g1(k0cVar)) {
            T1(this.m2, true, this.m7);
        }
        this.e2.addView(this.m2, 0, n6f.o(44, 44));
        this.m2.setOnClickListener(new rw1(this, (byte) 19));
    }

    public final boolean W0() {
        if (this.u3 && ChatActivityEnterView.this.j5) {
            return true;
        }
        return false;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        x2(z);
    }

    public final void X() {
        if (this.m0 == null) {
            lq0 lq0Var = new lq0(getContext());
            this.m0 = lq0Var;
            lq0Var.setOnClickListener(new rw1(this, (byte) 10));
            this.n2.addView(this.m0, n6f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            bm.X3(this.m0, false, 1.0f, true, false);
            lq0 lq0Var2 = this.m0;
            if (!lq0Var2.f) {
                lq0Var2.f = true;
                lq0Var2.h = 1.0f;
                lq0Var2.requestLayout();
                lq0Var2.invalidate();
            }
        }
    }

    public final boolean X0() {
        if (!this.u3) {
            AnimatorSet animatorSet = this.i3;
            if (animatorSet == null || !animatorSet.isRunning() || this.Z2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void X1(boolean z, boolean z2) {
        g02 g02Var;
        int i;
        String M0;
        String str;
        ay1 ay1Var = this.c1;
        if (ay1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = pk7.e1();
            boolean z3 = false;
            if (qi3.y(this.F3)) {
                TLRPC.Chat M02 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
                if (bf2.T(M02) && !M02.megagroup) {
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
        if (this.d1) {
            g02Var = g02.b;
        } else {
            g02Var = g02.a;
        }
        ay1Var.j(g02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        ay1Var.setContentDescription(wi6.M0(i, null));
        if (k0()) {
            M0 = wi6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = wi6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.sendAccessibilityEvent(8);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(p0c.s6));
        this.c0.setTypeface(bm.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), n6f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final void Y1(fc7 fc7Var, ov1 ov1Var, fc7 fc7Var2) {
        boolean z;
        fc7 fc7Var3;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.S7() && this.J3 != fc7Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (fc7Var != null) {
            if (this.L3 == null && (fc7Var3 = this.b3) != this.I3) {
                this.L3 = fc7Var3;
            }
            this.I3 = fc7Var;
            this.K3 = ov1Var;
            this.J3 = fc7Var2;
            if (zv1Var == null || !zv1Var.y4 || zv1Var.n4 != fc7Var) {
                K1(fc7Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            K1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        N(true);
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            storyItem = xz1Var.o0();
        }
        MediaController y = MediaController.y();
        fc7 threadMessage = getThreadMessage();
        y.n1 = fc7Var;
        y.o1 = threadMessage;
        y.p1 = storyItem;
        x2(z);
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), this.K4);
        this.u2 = cy1Var;
        cy1Var.setContentDescription(wi6.M0(2131751230, null));
        if (z) {
            bdf.a(this.u2);
        }
        this.o2.addView(this.u2, n6f.e(44, 44, 85));
    }

    public final boolean Z0() {
        if (!c() && !this.L7.f) {
            return false;
        }
        return true;
    }

    public final void Z1(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.G2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            ValueAnimator valueAnimator = this.w0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.w0.cancel();
            }
            float f = 0.0f;
            if (!z) {
                if (z2) {
                    f = 1.0f;
                }
                this.x0 = f;
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.Y();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new sw1(this, (byte) 5));
                this.w0.addListener(new px1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(a73.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    @Override
    public final boolean a() {
        cq3 cq3Var = this.j1;
        if (cq3Var != null && cq3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.d1 != znc.t0) {
            this.c2.removeView(mz1Var);
            mz1Var = null;
            this.V0 = null;
        }
        if (mz1Var != null) {
            return;
        }
        boolean z2 = this.x3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.S2;
        boolean z3 = this.i6;
        boolean z4 = this.U0;
        if (this.G7 != null) {
            z = true;
        } else {
            z = false;
        }
        mz1 mz1Var2 = new mz1(this, this.E3, z2, context, chatFull, this.b2, z3, this.K4, z4, z);
        this.V0 = mz1Var2;
        mz1Var2.w0 = true;
        if (!this.i6) {
            mz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.G7 != null) {
            mz1 mz1Var3 = this.V0;
            mz1Var3.x0 = false;
            mz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new qz1(this));
        this.V0.setDragListener(new pqc(this));
        mz1 mz1Var4 = this.V0;
        if (mz1Var4 != null) {
            mz1Var4.J(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final boolean a1() {
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void a2(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        kb kbVar = this.V;
        if ((kbVar == null || !kbVar.f) && !this.a4 && this.V0 != null) {
            if (z3 || this.o4 != z) {
                this.o4 = z;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.M0();
                }
                Point point = bm.q;
                if (point.x > point.y) {
                    i = this.n3;
                } else {
                    i = this.m3;
                }
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                boolean z5 = this.o4;
                qo qoVar = this.z4;
                qy1 qy1Var = this.i4;
                oya oyaVar = this.b2;
                if (z5) {
                    if (z4) {
                        xw7.e().k(xw7.l1, 1);
                    }
                    int height = oyaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - bm.m) - bm.n) - bm.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, bm.M(175.0f) + i);
                    }
                    if (this.G7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    oyaVar.requestLayout();
                    if (this.i6) {
                        oyaVar.setForeground(new jc1(this));
                    }
                    ty1 ty1Var = this.F0;
                    if (ty1Var != null) {
                        int selectionStart = ty1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        ty1 ty1Var2 = this.F0;
                        ty1Var2.setText(ty1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ghd ghdVar = this.G7;
                        int i2 = this.s4 - i;
                        if (ghdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i2), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(a73.f);
                        if (this.G7 == null) {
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
                                            int i4 = ChatActivityEnterView.V7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.V7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new qx1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        qoVar.d();
                        this.r4 = 0.0f;
                        oyaVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.r4 = 1.0f;
                        if (this.G7 == null) {
                            setTranslationY(-(this.s4 - i));
                            this.V0.setTranslationY(-(this.s4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    ghd ghdVar2 = this.G7;
                    if (ghdVar2 != null) {
                        ((jhd) ghdVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        xw7.e().k(xw7.m1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.G7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, 0), ObjectAnimator.ofInt(this.V0, qy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(a73.f);
                        if (this.G7 == null) {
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
                                            int i4 = ChatActivityEnterView.V7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.V7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new eo(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        oyaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        qoVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.G7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        oyaVar.requestLayout();
                        oyaVar.setForeground(null);
                        oyaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    ghd ghdVar3 = this.G7;
                    if (ghdVar3 != null) {
                        ((jhd) ghdVar3).h(i);
                    }
                }
                wx1 wx1Var = this.T0;
                if (wx1Var != null) {
                    if (this.o4) {
                        wx1Var.setContentDescription(wi6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        wx1Var.setContentDescription(wi6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.De));
        hashSet.add(Integer.valueOf(p0c.Pf));
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.Nf));
        hashSet.add(Integer.valueOf(p0c.Mf));
        hashSet.add(Integer.valueOf(p0c.Je));
    }

    @Override
    public final boolean b() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.L4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 3);
        this.T0 = wx1Var;
        wx1Var.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(p0c.Fl), false);
        this.u4 = animatedArrowDrawable;
        wx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        wx1 wx1Var3 = this.T0;
        int i = p0c.c6;
        r1c.R(wx1Var3, p0c.d0(J0(i), 1, -1), null, r1c.M(i), this.K4);
        this.p2.addView(this.T0, n6f.e(44, 44, 85));
        this.T0.setOnClickListener(new rw1(this, (byte) 9));
        this.T0.setContentDescription(wi6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TLRPC.Document document, String str, bc7 bc7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                c02 c02Var = this.G0;
                xz1Var.N0(c02Var, ((xxa) c02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Z1(0, true);
            this.V0.r(true);
            this.V0.z();
        }
        a2(false, true, false, true);
        xz1 xz1Var2 = this.O3;
        zfa zfaVar = null;
        if (xz1Var2 != null) {
            storyItem = xz1Var2.o0();
        } else {
            storyItem = null;
        }
        pia B = pia.B(this.R);
        long j = this.F3;
        fc7 fc7Var = this.I3;
        fc7 threadMessage = getThreadMessage();
        ov1 ov1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            zfaVar = zv1Var.W6();
        }
        B.t0(document, str, j, fc7Var, threadMessage, storyItem, ov1Var, bc7Var, z, i, i2, z3, obj, zfaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        xz1 xz1Var3 = this.O3;
        if (xz1Var3 != null) {
            xz1Var3.u(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        uz6.e0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void b2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.m5 != z || !z2) {
            ImageView imageView = this.l2;
            int i = 0;
            if (imageView == null) {
                if (z || this.R7) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.l2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.l2;
                        int i2 = p0c.Fl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        k0c k0cVar = this.K4;
                        r1c.s(imageView3, i2, k0cVar, mode);
                        this.l2.setImageResource(2131231522);
                        ImageView imageView4 = this.l2;
                        int i3 = p0c.c6;
                        r1c.R(imageView4, p0c.d0(J0(i3), 1, -1), null, r1c.M(i3), k0cVar);
                        if (this.R7) {
                            this.l2.setTranslationX(bm.M(42.0f));
                            this.o2.addView(this.l2, n6f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, n6f.o(44, 44));
                        }
                        this.l2.setOnClickListener(new rw1(this, (byte) 1));
                        this.l2.setContentDescription(wi6.M0(2131754917, null));
                    }
                } else {
                    return;
                }
            }
            if (this.m5 != z) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.m5 = z;
            if (z) {
                f2 = 1.0f;
                f = 1.0f;
            } else {
                f = 0.6f;
                f2 = 0.0f;
            }
            this.l2.setEnabled(z);
            this.l2.setClickable(z);
            ValueAnimator valueAnimator = this.n5;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n5 = null;
            }
            if (z2) {
                if (this.R7) {
                    this.l2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
                this.n5 = ofFloat;
                ofFloat.addUpdateListener(new sw1(this, (byte) 10));
                this.n5.addListener(new px1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(a73.h);
                this.n5.start();
            } else {
                this.l2.setScaleX(f);
                this.l2.setScaleY(f);
                this.l2.setAlpha(f2);
                if (this.R7) {
                    ImageView imageView5 = this.l2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            y2(this.i7);
            if (z3) {
                Q(true);
            }
        }
    }

    @Override
    public final boolean c() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.U7()) {
            return true;
        }
        return false;
    }

    public final void c0() {
        TLRPC.EncryptedChat encryptedChat;
        int i;
        float f;
        int i2;
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        k0c k0cVar = this.K4;
        ty1 ty1Var = new ty1(this, context, k0cVar);
        this.F0 = ty1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            ty1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new fx1(this));
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.getParentLayout() != null && ((ActionBarLayout) zv1Var.getParentLayout()).b) {
            this.F0.setWindowView(zv1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (zv1Var != null) {
            encryptedChat = zv1Var.h;
        } else {
            encryptedChat = null;
        }
        this.F0.setAllowTextEntitiesIntersection(o2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i);
        ty1 ty1Var2 = this.F0;
        int inputType = ty1Var2.getInputType() | 147456;
        this.a = inputType;
        ty1Var2.setInputType(inputType);
        x2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, bm.M(9.0f), 0, bm.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        r1c.X(this.F0, p0c.Fe, k0cVar);
        r1c.G(this.F0, p0c.Sc, k0cVar);
        r1c.C(this.F0, p0c.fg, k0cVar);
        ty1 ty1Var3 = this.F0;
        int i4 = p0c.Ge;
        r1c.A(ty1Var3, i4, k0cVar);
        r1c.D(this.F0, i4, k0cVar);
        r1c.v(this.F0, p0c.He, k0cVar);
        r1c.y(this.F0, p0c.gg, k0cVar);
        ty1 ty1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = n6f.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        sx1 sx1Var = this.n2;
        sx1Var.addView(ty1Var4, 1, d);
        su9 su9Var = new su9(this.R, k0cVar, getContext());
        this.r2 = su9Var;
        su9Var.setAllowActions(false);
        this.r2.setMaxHeight(bm.M(150.0f));
        this.r2.setMinHeight(bm.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(bm.M(8.0f), bm.M(9.0f), bm.M(8.0f), bm.M(10.0f));
        this.r2.setOnClickListener(new rw1(this, (byte) 13));
        su9 su9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        sx1Var.addView(su9Var2, 2, n6f.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new uy1(this));
        this.F0.setOnEditorActionListener(new vy1(this, (byte) 0));
        this.F0.addTextChangedListener(new wy1(this));
        this.F0.addTextChangedListener(new xy1(this));
        this.F0.addTextChangedListener(new aj());
        this.F0.setEnabled(this.r6);
        ArrayList arrayList = this.q6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.q6.clear();
        }
        x2(false);
        if (zv1Var == null || !zv1Var.getFragmentBeginToShow()) {
            z = false;
        }
        G2(z);
        if (zv1Var != null) {
            zv1Var.G4(false, false);
        }
        y2(this.i7);
    }

    public final void c1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        fc7 fc7Var;
        zv1 zv1Var;
        if (this.I3 != null && (zv1Var = this.E3) != null && zv1Var.y4 && zv1Var.c() == this.I3.i1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.I3 != null && !z) || dr0.d(this.R, this.F3)) {
            fc7Var = this.I3;
        } else if (qi3.y(this.F3)) {
            fc7Var = this.b3;
        } else {
            fc7Var = null;
        }
        fc7 fc7Var2 = this.I3;
        if (fc7Var2 == null || z) {
            fc7Var2 = this.b3;
        }
        boolean v0 = v0(keyboardButton, fc7Var, fc7Var2, null);
        if (this.I3 != null && !z) {
            p1();
            K1(this.L3, true, false);
        } else {
            fc7 fc7Var3 = this.b3;
            if (fc7Var3 != null && fc7Var3.k.reply_markup.single_use) {
                if (v0) {
                    p1();
                } else {
                    i2(0, 0, true, true);
                }
                pk7.u1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.i1()).commit();
            }
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.u(null, true, 0, 0, 0L);
        }
    }

    public final void c2(boolean z, boolean z2) {
        z1d z1dVar;
        if (this.J1 && (z1dVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                vg9 vg9Var = this.i1;
                float f = 1.0f;
                if (vg9Var != null) {
                    z1dVar.c(Math.round(Math.max(1.0f, (vg9Var.w - vg9Var.s) * vg9Var.r)));
                }
                if (z) {
                    bm.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    bm.x1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(!z);
                this.S1.animate().cancel();
                this.S1.setAlpha(1.0f);
                this.S1.setVisibility(0);
                ValueAnimator valueAnimator = this.V1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V1 = null;
                }
                if (!z) {
                    f = 0.0f;
                }
                if (!z2) {
                    v(f);
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U1, f);
                    this.V1 = ofFloat;
                    ofFloat.addUpdateListener(new sw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(a73.h);
                    this.V1.start();
                }
                K2();
                l lVar = this.D2;
                if (lVar != null) {
                    lVar.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        this.T1 = false;
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.q6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.q6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void d0() {
        int i;
        if (this.f1 != null) {
            return;
        }
        sx1 sx1Var = new sx1(this, getContext(), (byte) 3);
        this.f1 = sx1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        sx1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, n6f.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().n0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        D2();
        this.h1.setContentDescription(wi6.M0(2131751554, "Delete"));
        fd9 fd9Var = this.h1;
        int i2 = p0c.c6;
        tx9 d0 = p0c.d0(J0(i2), 1, -1);
        n1c M = r1c.M(i2);
        k0c k0cVar = this.K4;
        r1c.R(fd9Var, d0, null, M, k0cVar);
        this.f1.addView(this.h1, n6f.c(44.0f, 44));
        this.h1.setOnClickListener(new rw1(this, (byte) 18));
        luc lucVar = new luc(getContext());
        this.g1 = lucVar;
        lucVar.setVisibility(4);
        luc lucVar2 = this.g1;
        lucVar2.T = !this.i6;
        lucVar2.setRoundFrames(true);
        this.g1.setDelegate(new fy1(this, (byte) 0));
        this.f1.addView(this.g1, n6f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(bm.M(14.0f));
        view.b = context.getDrawable(2131232822);
        view.a = p0c.Z(bm.M(5.0f), p0c.v0(null, p0c.bg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, n6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        vg9 vg9Var = new vg9(getContext(), k0cVar);
        this.i1 = vg9Var;
        this.f1.addView(vg9Var, n6f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        y2(this.i7);
    }

    public final sc d1() {
        sc scVar = new sc(getContext());
        Drawable drawable = (Drawable) scVar.b;
        scVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        bm.h3(new rc(scVar, (byte) 2), 160L);
        return scVar;
    }

    public final void d2(boolean z) {
        zv1 zv1Var;
        cq3 cq3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (zv1Var = this.E3) != null && !zv1Var.z() && ((cq3Var = this.j1) == null || !cq3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.t6 != z2) {
            if (z2) {
                pk7.u1(this.R).S1().b();
            }
            this.t6 = z2;
            ImageView imageView = this.i2;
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
            scaleX.scaleY(f3).setInterpolator(a73.h).setDuration(420L).withEndAction(new ww1(this, z2, (byte) 1)).start();
            if (z2) {
                sc scVar = this.h2;
                Objects.requireNonNull(scVar);
                imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
                in5 in5Var = this.N;
                if (in5Var != null) {
                    in5Var.f(true);
                    this.N = null;
                }
                if (pk7.e1().getInt("aihintshown", 0) < 3) {
                    in5 in5Var2 = new in5(getContext(), 3);
                    this.N = in5Var2;
                    in5Var2.q(true);
                    this.N.u(wi6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + bm.M(4.0f));
                    addView(this.N, n6f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    in5 in5Var3 = this.N;
                    in5Var3.r0 = new zw1(this, in5Var2, (byte) 1);
                    in5Var3.d = 4000L;
                    in5Var3.x();
                    pk7.e1().edit().putInt("aihintshown", pk7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            in5 in5Var4 = this.N;
            if (in5Var4 != null) {
                in5Var4.f(true);
                this.N = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r19, int r20, java.lang.Object... r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vg9 vg9Var;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, bm.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (vg9Var = this.i1) != null && vg9Var.getTrimProgress() > 0.0f) {
            int[] iArr = this.v5;
            getLocationInWindow(iArr);
            float f = iArr[1];
            z0(this, canvas, iArr[0], f, f, 100000.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2 = this.v2;
        sx1 sx1Var = this.o2;
        if (view != view2 && view != sx1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.I7.f;
            canvas.save();
            if (view == sx1Var) {
                canvas.clipRect(0.0f, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            }
            if (view == this.v2) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
            }
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void e(TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, boolean z2, int i, int i2) {
        if (this.R7) {
            return;
        }
        ov1 ov1Var = this.K3;
        zv1 zv1Var = this.E3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.wc();
        } else if (c() && i == 0) {
            dk.I(this.D3, zv1Var.a(), new ox1(this, document, str, obj, bc7Var, z), this.K4);
        } else {
            dk.X(this.R, this.F3, 1, new nw1(this, document, str, bc7Var, z2, i, i2, obj, z));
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
        int i3;
        int i4;
        int i5;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float R2;
        short s;
        int i6;
        int i7;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float z2;
        int i8;
        this.Y5 = false;
        if (this.a2 != null && this.C2 != null && !this.D1 && nf6.e(360928) && this.C2.isShown()) {
            RecordCircle recordCircle = this.C2;
            if (!recordCircle.O && recordCircle.getWidth() > 0) {
                if (this.a2.getVisibility() != 0) {
                    this.a2.setVisibility(0);
                }
                this.a2.animate().cancel();
                this.a2.setScaleX(1.0f);
                this.a2.setScaleY(1.0f);
                this.a2.getLocationInWindow(new int[2]);
                this.C2.getLocationInWindow(new int[2]);
                float width = (this.a2.getWidth() / 2.0f) + (iArr[0] - iArr2[0]);
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - bm.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f17 = recordCircle2.K;
                float f18 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, bm.M(10.0f)) * 1.5f) + bm.M(6.0f);
                int ceil = (int) Math.ceil(max * 2.0f);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
                    float f19 = f17 - max;
                    float f20 = f18 - max;
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.translate(-f19, -f20);
                    this.C2.draw(canvas);
                    int[] iArr3 = new int[ceil * ceil];
                    createBitmap.getPixels(iArr3, 0, ceil, 0, 0, ceil, ceil);
                    int i9 = ceil;
                    int max2 = Math.max(1, Math.round(bm.p * 0.75f));
                    int i10 = 0;
                    for (int i11 = 0; i11 < i9; i11 += max2) {
                        for (int i12 = 0; i12 < i9; i12 += max2) {
                            if ((iArr3[(i11 * i9) + i12] >>> 24) > 24) {
                                i10++;
                            }
                        }
                    }
                    if (i10 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    int J0 = J0(p0c.Of) | (-16777216);
                    float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
                    int[] iArr4 = new int[8];
                    int i13 = 0;
                    for (int i14 = 8; i13 < i14; i14 = 8) {
                        float f21 = fArr[i13];
                        if (f21 < 0.0f) {
                            f21 = -f21;
                            i8 = -16777216;
                        } else {
                            i8 = -1;
                        }
                        iArr4[i13] = fp2.f(f21, J0, i8);
                        i13++;
                    }
                    int[] iArr5 = new int[i10];
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < i9) {
                        int i17 = 0;
                        while (i17 < i9) {
                            int i18 = iArr3[(i15 * i9) + i17];
                            int[] iArr6 = iArr5;
                            int i19 = i15;
                            if ((i18 >>> 24) > 24) {
                                iArr6[i16] = S2(i18);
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
                    e7b e7bVar = this.L5;
                    if (e7bVar == null) {
                        e7bVar = new e7b(2400);
                        this.L5 = e7bVar;
                    }
                    e7bVar.a();
                    this.L5.e(false);
                    e7b e7bVar2 = this.L5;
                    e7bVar2.u = iArr4;
                    e7bVar2.t = true;
                    float f22 = 0.12f;
                    if (p0c.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    e7bVar2.v = f;
                    float f23 = width;
                    this.L5.U = 0L;
                    float f24 = -bm.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-bm.M(150.0f))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        f4 = max3;
                    } else {
                        f4 = 0.0f;
                    }
                    this.M5 = f4;
                    this.N5 = AnimationUtils.currentAnimationTimeMillis();
                    if (!z) {
                        f22 = 0.2f;
                    }
                    e7b e7bVar3 = this.L5;
                    e7bVar3.T = 0.0f;
                    e7bVar3.S = 0.0f;
                    float f25 = i10;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = bm.p;
                    this.R5 = f19;
                    boolean z3 = z;
                    this.S5 = i9 + f19;
                    float[] fArr2 = new float[2400];
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    while (true) {
                        f5 = f23;
                        if (i23 >= i9) {
                            break;
                        }
                        int i26 = 2400;
                        float f27 = 0.3f;
                        if (i24 >= 2400) {
                            break;
                        }
                        float f28 = f17;
                        int i27 = 0;
                        while (i27 < i9 && i24 < i26) {
                            int i28 = iArr3[(i23 * i9) + i27];
                            int i29 = i24;
                            int i30 = i28 >>> 24;
                            if (i30 <= 24) {
                                i7 = i23;
                                f15 = f20;
                            } else {
                                int i31 = i25 + 1;
                                int i32 = i31 * 7;
                                if (R2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f27) * min) {
                                    i7 = i23;
                                    f15 = f20;
                                    i25 = i31;
                                } else {
                                    float R22 = R2(i32 + 11);
                                    float R23 = R2(i32 + 12);
                                    float R24 = R2(i32 + 14);
                                    float f29 = i27 + f19;
                                    float f30 = R22 - 0.5f;
                                    i6 = i27;
                                    float f31 = max2;
                                    float f32 = (f30 * f31) + f29;
                                    i7 = i23;
                                    float f33 = R23 - 0.5f;
                                    float f34 = (f33 * f31) + i23 + f20;
                                    float f35 = this.R5;
                                    f12 = f18;
                                    f13 = f22;
                                    float i33 = Utilities.i((f32 - f35) / (this.S5 - f35), 1.0f, 0.0f);
                                    float f36 = (0.03f * R24) + (i33 * f13) + 0.04f;
                                    float min2 = (Math.min(f36, 0.09f) * this.M5) + f32;
                                    f14 = f5;
                                    float y = o40.y(f33, 3.0f, f26, f14);
                                    float y2 = o40.y(f30, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        z2 = V2(min2, f34, y, y2, max3, R2(i32 + 15));
                                        f15 = f20;
                                        f16 = f19;
                                        this.L5.k(min2, f34, xr1.j(R22, 0.2f, 0.38f, min2 - y, y), Math.min(f34, measuredHeight) - (((R24 * 10.0f) + 6.0f) * f26), y, y2, z2, f36, Q2(iArr8, S2(i28)));
                                        e7b e7bVar4 = this.L5;
                                        float abs = (Math.abs(y - min2) * 1.35f) / z2;
                                        e7bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f15 = f20;
                                        f16 = f19;
                                        z2 = m0c.z(i33, 0.16f, 0.92f, (R2(i32 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f34, xr1.j(R22, 0.25f, f27, f14 - min2, min2), Math.min(f34, measuredHeight) - (((R24 * 22.0f) + 8.0f) * f26), y, y2, z2, f36, Q2(iArr8, S2(i28)));
                                    }
                                    i24 = i29 + 1;
                                    fArr2[i29] = (z2 * 0.95f) + f36;
                                    i25 = i31;
                                    i27 = i6 + max2;
                                    f5 = f14;
                                    i23 = i7;
                                    f18 = f12;
                                    f22 = f13;
                                    f20 = f15;
                                    f19 = f16;
                                    i26 = 2400;
                                    f27 = 0.3f;
                                }
                            }
                            i6 = i27;
                            f12 = f18;
                            f13 = f22;
                            f16 = f19;
                            f14 = f5;
                            i24 = i29;
                            i27 = i6 + max2;
                            f5 = f14;
                            i23 = i7;
                            f18 = f12;
                            f22 = f13;
                            f20 = f15;
                            f19 = f16;
                            i26 = 2400;
                            f27 = 0.3f;
                        }
                        i23 += max2;
                        f23 = f5;
                        f17 = f28;
                        i24 = i24;
                        f18 = f18;
                        f22 = f22;
                        f20 = f20;
                        f19 = f19;
                    }
                    float f37 = f20;
                    float f38 = f17;
                    float f39 = f18;
                    float f40 = f19;
                    float min3 = Math.min(1.0f, 650.0f / f25);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < i9) {
                        int i36 = 2400;
                        if (i24 >= 2400) {
                            break;
                        }
                        int i37 = 0;
                        while (i37 < i9 && i24 < i36) {
                            int i38 = iArr3[(i34 * i9) + i37];
                            int i39 = i38 >>> 24;
                            float f41 = min3;
                            if (i39 > 24) {
                                i35++;
                                int i40 = i35 * 13;
                                if (R2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f41) {
                                    float R25 = R2(i40 + 6);
                                    float R26 = R2(i40 + 7);
                                    float R27 = R2(i40 + 8);
                                    i = i9;
                                    float f42 = R25 - 0.5f;
                                    int i41 = i24;
                                    float f43 = max2;
                                    float f44 = (f42 * f43) + f40 + i37;
                                    i2 = i34;
                                    float f45 = R26 - 0.5f;
                                    float f46 = (f43 * f45) + f37 + i34;
                                    float f47 = f44 - f38;
                                    float f48 = f46 - f39;
                                    i4 = max2;
                                    float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                                    if (sqrt < bm.M(1.0f)) {
                                        double d = R27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f8 = (float) Math.sin(d);
                                        f9 = cos;
                                    } else {
                                        f8 = f48 / sqrt;
                                        f9 = f47 / sqrt;
                                    }
                                    float R28 = ((R2(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z3) {
                                        f10 = 0.6f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    float f49 = R28 * f10;
                                    float f50 = R27 * 0.05f;
                                    float f51 = f9;
                                    float f52 = f8;
                                    float min4 = (Math.min(f50, 0.09f) * this.M5) + f44;
                                    float y3 = o40.y(f45, 3.0f, f26, f5);
                                    float y4 = o40.y(f42, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        f7 = max3;
                                        R2 = V2(min4, f46, y3, y4, max3, R2(i40 + 10)) * 1.08f;
                                        f11 = f50;
                                        i5 = i35;
                                        this.L5.k(min4, f46, xr1.j(R25, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((R26 * 10.0f) + 6.0f) * f26), y3, y4, R2, f11, Q2(iArr8, S2(i38)));
                                        e7b e7bVar5 = this.L5;
                                        float abs2 = (Math.abs(y3 - min4) * 1.35f) / R2;
                                        e7bVar5.f(Math.max(-abs2, Math.min(abs2, f7)));
                                    } else {
                                        f11 = f50;
                                        i5 = i35;
                                        f7 = max3;
                                        R2 = (R2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f46, xr1.j(R25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f46, measuredHeight) - (((R26 * 22.0f) + 8.0f) * f26), y3, y4, R2, f11, Q2(iArr8, S2(i38)));
                                    }
                                    e7b e7bVar6 = this.L5;
                                    int i42 = e7bVar6.D;
                                    int i43 = ((i42 + s) - 1) % e7bVar6.c;
                                    e7bVar6.x[i43] = f51 * f49;
                                    e7bVar6.y[i43] = f52 * f49;
                                    i3 = i41 + 1;
                                    fArr2[i41] = (R2 * 0.95f) + f11;
                                    i37 += i4;
                                    max3 = f7;
                                    min3 = f41;
                                    i35 = i5;
                                    i34 = i2;
                                    max2 = i4;
                                    i36 = 2400;
                                    i24 = i3;
                                    i9 = i;
                                }
                            }
                            i = i9;
                            i2 = i34;
                            i3 = i24;
                            i4 = max2;
                            i5 = i35;
                            f7 = max3;
                            i37 += i4;
                            max3 = f7;
                            min3 = f41;
                            i35 = i5;
                            i34 = i2;
                            max2 = i4;
                            i36 = 2400;
                            i24 = i3;
                            i9 = i;
                        }
                        int i44 = max2;
                        i34 += i44;
                        max3 = max3;
                        min3 = min3;
                        i9 = i9;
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
                    this.U5 = fArr2[Math.min(i45, (int) (0.72f * f53))] * 1000.0f;
                    float f54 = fArr2[Math.min(i45, (int) (f53 * 0.95f))] * 1000.0f;
                    this.V5 = f54;
                    float f55 = this.U5;
                    this.W5 = (Math.max(60.0f, f54 - f55) * 0.7f) + f55;
                    this.O5 = createBitmap;
                    this.P5 = f40;
                    this.Q5 = f37;
                    this.T5 = 0.0f;
                    if (z3) {
                        this.L5.U = this.N5;
                    }
                    this.X5 = true;
                    RecordCircle recordCircle3 = this.C2;
                    recordCircle3.P = true;
                    recordCircle3.invalidate();
                    zz1 zz1Var = this.a2;
                    zz1Var.getClass();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!zz1Var.c && !zz1Var.e) {
                        if (zz1Var.f) {
                            f6 = zz1Var.a;
                        } else {
                            long j = zz1Var.H;
                            if (j < 0) {
                                j = uptimeMillis;
                            }
                            f6 = zz1.a(uptimeMillis - j);
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    zz1Var.s = bm.V1(0.85f, 1.0f, f6) * bm.M(5.0f);
                    zz1Var.n = true;
                    if (zz1Var.G) {
                        uptimeMillis -= 240;
                    }
                    zz1Var.r = uptimeMillis;
                    zz1Var.y = 0.0f;
                    zz1Var.x = 0.0f;
                    zz1Var.w = 0.0f;
                    zz1Var.c = false;
                    zz1Var.d.stop();
                    zz1Var.g().P(true, 0.0f);
                    zz1Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    w2();
                    float f56 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new tw1(this, this.a2, bm.M(3.0f) + bm.M(12.0f), this.C2));
                    ofFloat.addListener(new px1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final float e1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.I7.f;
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
        return frameLayout.getHeight() - bm.M(44.0f);
    }

    public final void e2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.N2 && this.K0 != null && getWidth() != 0) {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                editable = ty1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.Q3 == null && !X0()) {
                if (z) {
                    str = "airewritehint_on_";
                } else {
                    str = "airewritehint_off_";
                }
                StringBuilder sb = new StringBuilder(str);
                long j = U7;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        U7 = j;
                    } catch (Exception unused) {
                        j = 1;
                        U7 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences e1 = pk7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    in5 in5Var = this.F6;
                    if (in5Var == null || !in5Var.W || this.G6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.G6 = z;
                        in5 in5Var2 = this.F6;
                        if (in5Var2 != null) {
                            in5Var2.f(true);
                            this.F6 = null;
                        }
                        in5 in5Var3 = new in5(getContext(), 3);
                        this.F6 = in5Var3;
                        in5Var3.r(13.0f);
                        setHintGlass(in5Var3);
                        in5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        in5Var3.u(bm.W2(wi6.M0(i, null)));
                        addView(in5Var3, n6f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        w1(in5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, in5Var3, (byte) 1));
                        in5Var3.r0 = new zw1(this, in5Var3, (byte) 0);
                        in5Var3.d = 3500L;
                        in5Var3.x();
                    }
                }
            }
        }
    }

    public final void f0() {
        l lVar = this.D2;
        oya oyaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            oyaVar.addView(this.D2, n6f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        oyaVar.addView(this.C2, n6f.e(-1, -2, 80));
    }

    public final void f2() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && bf2.V(zv1Var.e)) {
            j41.b0(zv1Var).f(pk7.u1(this.R).n4.w1.f(), new ow1(this, (byte) 14)).j();
        }
    }

    public final void g0() {
        if (this.e1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.e1 = b6Var;
            b6Var.setClipChildren(false);
            this.e1.setVisibility(8);
            this.n2.addView(this.e1, n6f.c(44.0f, -1));
            this.e1.setOnTouchListener(new s8((byte) 26));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, n6f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(bm.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            zz1 zz1Var = new zz1(this, getContext());
            this.a2 = zz1Var;
            linearLayout2.addView(zz1Var, n6f.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new rw1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            e02 e02Var = new e02(this, getContext());
            this.Z0 = e02Var;
            linearLayout3.addView(e02Var, n6f.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, n6f.e(-1, -1, 16));
        }
    }

    public final void g1() {
        long j;
        float audioLeft;
        float audioRight;
        l(false);
        q1d q1dVar = this.r1;
        if (q1dVar != null) {
            q1dVar.l("destroy", true);
            t1d t1dVar = q1dVar.h;
            if (t1dVar != null) {
                bm.F2(t1dVar);
                q1dVar.h = null;
            }
            h1d h1dVar = q1dVar.O;
            if (h1dVar != null) {
                bm.F2(h1dVar);
                q1dVar.O = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.t0(this.q1);
        }
        cq3 cq3Var = this.j1;
        if (cq3Var != null) {
            DictationAsr.t0(cq3Var.n0);
            cq3Var.o();
            kr3 kr3Var = cq3Var.F;
            if (kr3Var != null) {
                kr3Var.a();
            }
            zb2 zb2Var = cq3Var.b0;
            if (zb2Var != null) {
                zb2Var.f = null;
            }
            bm.F2(cq3Var.s);
            bm.F2(cq3Var.w);
            this.j1 = null;
        }
        vg9 vg9Var = this.i1;
        if (vg9Var != null) {
            vg9Var.T = true;
            ctc ctcVar = vg9Var.n;
            if (ctcVar != null) {
                ctcVar.t0(false);
                vg9Var.n.l0();
                vg9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            uz6 e0 = uz6.e0(this.R);
            long j2 = this.F3;
            zv1 zv1Var = this.E3;
            if (zv1Var != null && zv1Var.y4) {
                j = zv1Var.c();
            } else {
                j = 0;
            }
            long j3 = j;
            vg9 vg9Var2 = this.i1;
            if (vg9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = vg9Var2.getAudioLeft();
            }
            float f = audioLeft;
            vg9 vg9Var3 = this.i1;
            if (vg9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = vg9Var3.getAudioRight();
            }
            e0.f2(f, audioRight, j2, j3);
        }
        this.N2 = true;
        xw7.f(this.R).n(this, xw7.n2);
        xw7.f(this.R).n(this, xw7.q2);
        xw7.f(this.R).n(this, xw7.r2);
        xw7.f(this.R).n(this, xw7.o2);
        xw7.f(this.R).n(this, xw7.c6);
        xw7.f(this.R).n(this, xw7.p2);
        xw7.f(this.R).n(this, xw7.m2);
        xw7.f(this.R).n(this, xw7.s);
        xw7.f(this.R).n(this, xw7.t2);
        xw7.f(this.R).n(this, xw7.v2);
        xw7.f(this.R).n(this, xw7.g2);
        xw7.f(this.R).n(this, xw7.B0);
        xw7.f(this.R).n(this, xw7.K);
        xw7.f(this.R).n(this, xw7.p1);
        xw7.f(this.R).n(this, xw7.u2);
        xw7.f(this.R).n(this, xw7.U2);
        xw7.f(this.R).n(this, xw7.b3);
        xw7.f(this.R).n(this, xw7.n5);
        xw7.f(this.R).n(this, xw7.W3);
        xw7.e().n(this, xw7.q4);
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.A();
        }
        ow1 ow1Var = this.I0;
        if (ow1Var != null) {
            bm.r(ow1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            bm.g3(new p9(this.D3, (byte) 1));
        }
        oya oyaVar = this.b2;
        if (oyaVar != null) {
            oyaVar.setDelegate(null);
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    public boolean g2(Runnable runnable) {
        return false;
    }

    public kb getAdjustPanLayoutHelper() {
        return this.V;
    }

    public int getAnimatedTop() {
        return this.I2;
    }

    public ImageView getAttachButton() {
        return this.g2;
    }

    public View getAudioVideoButtonContainer() {
        return this.a1;
    }

    public int getBackgroundTop() {
        int top = getTop();
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return top + this.v2.getLayoutParams().height;
        }
        return top;
    }

    public ew1 getBotWebViewButton() {
        if (this.l0 == null) {
            ew1 ew1Var = new ew1(getContext());
            this.l0 = ew1Var;
            ew1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, n6f.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        return ty1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.O2 != null) {
            if (!TextUtils.isEmpty(this.K2)) {
                return this.K2;
            }
            return null;
        } else if (this.F0 != null && L0()) {
            return this.F0.getText();
        } else {
            return null;
        }
    }

    @Override
    public float getEditFieldBottomOffset() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) ty1Var.getLayoutParams()).bottomMargin - bm.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return null;
        }
        return ty1Var.getText();
    }

    public fc7 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.l7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public n54 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override
    public CharSequence getFieldText() {
        if (this.F0 != null && L0()) {
            return this.F0.getText();
        }
        return null;
    }

    public int getHeightWithTopView() {
        int measuredHeight = getMeasuredHeight();
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return (int) (measuredHeight - ((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height));
        }
        return measuredHeight;
    }

    public long getLineAnimationDelay() {
        return 0L;
    }

    public float getLockAnimatedTranslation() {
        return this.Z4;
    }

    public int getMessagesCount() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.getMessagesCount():int");
    }

    public RecordCircle getRecordCircle() {
        return this.C2;
    }

    public long getRecordTimerStartTime() {
        e02 e02Var = this.Z0;
        if (e02Var != null && e02Var.a) {
            return e02Var.d;
        }
        return 0L;
    }

    public fc7 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return bm.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(bm.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        try {
            return ty1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            zf4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        if (getSendButtonInternal().getVisibility() == 0) {
            return getSendButtonInternal();
        }
        return this.a1;
    }

    public View getSendButtonInternal() {
        return this.K0;
    }

    public te7 getSendMessageSuggestionParams() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.z5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.i7();
        }
        return 0L;
    }

    public bja getSenderSelectView() {
        return this.q0;
    }

    public oya getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((xxa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.getMessagesController().O1(zv1Var.a());
        }
        return pk7.u1(this.R).O1(this.F3);
    }

    public Drawable getStickersArrowDrawable() {
        return this.u4;
    }

    public int getStickersExpandedHeight() {
        return this.s4;
    }

    public ImageView getSuggestButton() {
        return this.l2;
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {new SpannableStringBuilder(getEditText())};
        tL_textWithEntities.entities = uz6.e0(znc.t0).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.J7.e;
    }

    public float getTopViewHeight() {
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return this.v2.getLayoutParams().height;
        }
        return 0.0f;
    }

    public float getTopViewTranslation() {
        View view = this.v2;
        if (view != null && view.getVisibility() != 8) {
            return this.v2.getTranslationY();
        }
        return 0.0f;
    }

    public pic getTrendingStickersAlert() {
        return this.P3;
    }

    public int getVisibleEmojiPadding() {
        if (this.X0) {
            return this.p3;
        }
        return 0;
    }

    public float getVisualHeight() {
        float f = this.I2;
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            f += (1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height;
        }
        return getMeasuredHeight() - f;
    }

    public final void h0() {
        if (this.y2 == null && this.E3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231506).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231507).mutate();
            int i = p0c.Fl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            k0c k0cVar = this.K4;
            r1c.x(this, mutate, i, k0cVar, mode);
            r1c.x(this, mutate2, p0c.Uf, k0cVar, mode);
            jp2 jp2Var = new jp2(mutate, mutate2);
            dy1 dy1Var = new dy1(this, getContext());
            this.y2 = dy1Var;
            dy1Var.setImageDrawable(jp2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(wi6.M0(2131745438, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            dy1 dy1Var2 = this.y2;
            int i2 = p0c.c6;
            r1c.R(dy1Var2, p0c.d0(J0(i2), 1, -1), null, r1c.M(i2), k0cVar);
            this.n2.addView(this.y2, 2, n6f.e(44, 44, 85));
            this.y2.setOnClickListener(new rw1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h2() {
        i2(1, 0, true, true);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        uz6.e0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        mz1 mz1Var = this.V0;
        if (mz1Var != null && document != null) {
            boolean isEmpty = mz1Var.j1.isEmpty();
            mz1Var.W();
            if (isEmpty) {
                mz1Var.X(false);
            }
        }
    }

    public final void i0() {
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new ad0((k0c) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.o0(bm.M(28.0f));
            paint.setStrokeWidth(bm.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(wi6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new rw1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, n6f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        this.Y2 = true;
        q1d q1dVar = this.r1;
        if (q1dVar != null) {
            q1dVar.l("chat paused", true);
        }
        if (k0() && this.u3) {
            p0();
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        gx1 gx1Var = new gx1(this, (byte) 9);
        this.f7 = gx1Var;
        bm.h3(gx1Var, 500L);
    }

    public final void i2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            qo qoVar = this.z4;
            ey1 ey1Var = this.M4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.D3 == null && this.V0 == null) {
                        return;
                    }
                    a0();
                }
                if (i2 == 0) {
                    x();
                    if (this.X0) {
                        this.V0.getVisibility();
                    }
                    this.V0.setVisibility(0);
                    this.X0 = true;
                    jz1 jz1Var = this.w2;
                    if (jz1Var != null && jz1Var.getVisibility() != 8) {
                        this.w2.setVisibility(8);
                        this.Y0 = false;
                        i3 = this.w2.getMeasuredHeight();
                    } else {
                        i3 = 0;
                    }
                    this.V0.setShowing(true);
                    viewGroup = this.V0;
                    this.d4 = 0;
                } else if (i2 == 1) {
                    if (this.Y0) {
                        this.w2.getVisibility();
                    }
                    this.Y0 = true;
                    mz1 mz1Var = this.V0;
                    if (mz1Var != null && mz1Var.getVisibility() != 8) {
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                        this.X0 = false;
                        i4 = this.V0.getMeasuredHeight();
                    } else {
                        i4 = 0;
                    }
                    this.w2.setVisibility(0);
                    ViewGroup viewGroup2 = this.w2;
                    this.d4 = 1;
                    pk7.u1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = pk7.d1().getInt("kbd_height_land3", bm.M(f));
                    this.n3 = i5;
                }
                Point point = bm.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zv1Var.getParentLayout()).t(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                jz1 jz1Var2 = this.w2;
                if (jz1Var2 != null) {
                    jz1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.G7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!bm.E) {
                    bm.x1(this.F0);
                }
                oya oyaVar = this.b2;
                if (oyaVar != null) {
                    this.p3 = i5;
                    oyaVar.requestLayout();
                    O1(true, true);
                    s2(true);
                    l1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        gx1 gx1Var = new gx1(this, (byte) 0);
                        if (this.w) {
                            this.x = gx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.G7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, gx1Var, (byte) 13));
                            bm.h3(ey1Var, 50L);
                            qoVar.d();
                        }
                        requestLayout();
                    }
                }
                ghd ghdVar = this.G7;
                if (ghdVar != null) {
                    ((jhd) ghdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    O1(false, true);
                }
                this.U2 = -1;
                mz1 mz1Var2 = this.V0;
                if (mz1Var2 != null) {
                    if (i == 2 && !bm.D && !bm.E) {
                        this.v4 = false;
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.m(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        mz1Var2.setShowing(false);
                        hx1 hx1Var = new hx1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            ghd ghdVar2 = this.G7;
                            mz1 mz1Var3 = this.V0;
                            if (ghdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(mz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(mz1Var3, property, mz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            qoVar.d();
                            this.W0.addListener(new v5(this, hx1Var, (byte) 14));
                        } else {
                            z3 = false;
                            this.x = hx1Var;
                        }
                        bm.h3(ey1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        xz1 xz1Var2 = this.O3;
                        if (xz1Var2 != null) {
                            xz1Var2.m(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    }
                    this.X0 = z5;
                }
                jz1 jz1Var3 = this.w2;
                if (jz1Var3 != null && jz1Var3.getVisibility() == 0) {
                    if (i != 2 || bm.D || bm.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            ghd ghdVar3 = this.G7;
                            jz1 jz1Var4 = this.w2;
                            if (ghdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(jz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(jz1Var4, property, jz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(kb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rz1(this, i, b));
                            qoVar.d();
                            bm.h3(ey1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    pk7.u1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.i1()).apply();
                }
                s2(true);
                ghd ghdVar4 = this.G7;
                if (ghdVar4 != null) {
                    ((jhd) ghdVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                Q(true);
            }
            if (this.o4 && i != 1) {
                z4 = false;
                a2(false, false, false, true);
            } else {
                z4 = false;
            }
            x2(z4);
            J();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        mz1 mz1Var = this.V0;
        int i = mz1Var.d1;
        uz6.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = mz1Var.k1.isEmpty();
        mz1Var.k1 = uz6.e0(i).k0(0, true);
        f54 f54Var = mz1Var.z0;
        if (f54Var != null) {
            f54Var.f();
        }
        if (isEmpty) {
            mz1Var.X(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.S6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S6 = null;
        }
        if (!this.u3) {
            r0(false, false);
            return;
        }
        if (this.Q6) {
            this.R6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.Q6 = false;
    }

    public final void j1() {
        ty1 ty1Var;
        this.Y2 = false;
        if (pk7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                bm.h3(new gx1(this, (byte) 3), jArr[i]);
            }
        }
        gx1 gx1Var = this.f7;
        if (gx1Var != null) {
            bm.r(gx1Var);
            this.f7 = null;
        }
        if (!K0() || !B()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.K0();
                }
                if (this.G2 == 0 && (ty1Var = this.F0) != null) {
                    ty1Var.requestFocus();
                }
                bm.I3(this.F0);
                if (!bm.D && !this.o3 && !bm.E) {
                    this.Z3 = true;
                    ey1 ey1Var = this.g4;
                    bm.r(ey1Var);
                    bm.h3(ey1Var, 100L);
                }
            }
        }
    }

    public final void j2() {
        xz1 xz1Var = this.O3;
        if ((xz1Var == null || !xz1Var.f()) && qi3.y(this.F3)) {
            TLRPC.Chat M0 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
            j41 b0 = j41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (bf2.p(M0)) {
                sb.append(wi6.M0(2131745191, null));
            }
            if (bf2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745188, null));
            }
            if (bf2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745189, null));
            }
            if (bf2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745192, null));
            }
            if (bf2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745193, null));
            }
            if (bf2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745187, null));
            }
            if (bf2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745190, null));
            }
            if (bf2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745194, null));
            }
            b0.G(2131624117, 3, wi6.a0("SendPlainTextRestrictionHint", null, 2131745176, sb.toString())).j();
        }
    }

    public final void k(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.p7;
            if (!arrayList.contains(imageView)) {
                arrayList.add(imageView);
                if (this.o7 && p0c.g1(this.K4)) {
                    imageView.setLayerType(2, this.m7);
                }
            }
        }
    }

    public final boolean k0() {
        if (this.l1) {
            if (!this.T2 || !this.d1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean k1(android.view.View r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.k1(android.view.View):boolean");
    }

    public final void k2(boolean z) {
        boolean z2;
        float f;
        float f2;
        long j;
        zv1 zv1Var;
        cq3 cq3Var = this.j1;
        boolean z3 = true;
        if (cq3Var != null && cq3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (zv1Var = this.E3) != null && !zv1Var.z() && this.O2 == null)) {
            pk7.u1(this.R);
            boolean z4 = l21.a;
        } else {
            z3 = false;
        }
        if (this.u6 == z3) {
            return;
        }
        this.u6 = z3;
        ImageView imageView = this.j2;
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(a73.h);
        if (!z2 && !this.v6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new ww1(this, z3, (byte) 2)).start();
    }

    public final void l(boolean z) {
        zv1 zv1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ey1 ey1Var = this.C6;
        if (ey1Var != null) {
            bm.r(ey1Var);
            this.C6 = null;
        }
        this.A6 = false;
        oc ocVar = this.x6;
        if (ocVar != null) {
            ocVar.e(false);
        }
        n();
        if (z && (zv1Var = this.E3) != null) {
            j41.b0(zv1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
        }
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.d7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final void l1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.l1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.M(72.0f);
            boolean z = this.W3;
            mn0 mn0Var = this.J7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        mn0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    mn0Var.a(true, false);
                }
            }
        }
    }

    public final boolean l2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || pk7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        in5 in5Var = new in5(getContext(), 3);
        this.O = in5Var;
        in5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(wi6.a0(null, null, 2131743899, ps4.h(this.R, this.F3)));
        this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - bm.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, n6f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        in5 in5Var2 = this.O;
        in5Var2.r0 = new gx1(this, (byte) 2);
        in5Var2.d = 8000L;
        in5Var2.x();
        pk7.e1().edit().putInt("channelsuggesthint2", pk7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final long m() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.a();
        }
        return this.F3;
    }

    public final void m0() {
        int i;
        b6 b6Var = this.e1;
        if (b6Var != null && (b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e1.getLayoutParams();
            if (k0()) {
                i = 80;
            } else {
                i = 0;
            }
            if (layoutParams.gravity != i) {
                layoutParams.gravity = i;
                this.e1.setLayoutParams(layoutParams);
            }
        }
    }

    public final void m1() {
        long j;
        pk7.e1().edit().putInt("aihintshown", 3).apply();
        pk7.u1(this.R).S1().b();
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            j = zv1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.k1(this.t2);
                b1Var.b2 = new kx1(this, (byte) 1);
                lx1 lx1Var = new lx1(this, j, (byte) 0);
                b1Var.c2 = j;
                b1Var.f2 = lx1Var;
                b1Var.show();
                return;
            }
            return;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return;
        }
        n1(ty1Var.getText(), new kx1(this, (byte) 2));
    }

    public final void m2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            sx1 sx1Var = this.f1;
            if ((sx1Var == null || sx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !U0()) {
                o1();
                gx1 gx1Var = this.W;
                if (gx1Var != null) {
                    bm.r(gx1Var);
                }
                gx1 gx1Var2 = new gx1(this, (byte) 18);
                this.W = gx1Var2;
                bm.h3(gx1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.J7.a(true, z);
                if (z3) {
                    ty1 ty1Var = this.F0;
                    if (ty1Var != null) {
                        ty1Var.requestFocus();
                    }
                    o1();
                    return;
                }
                return;
            }
            return;
        }
        sx1 sx1Var2 = this.f1;
        if ((sx1Var2 == null || sx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            o1();
        }
    }

    public final void n() {
        oc ocVar = this.x6;
        if (ocVar != null && ocVar.d) {
            ocVar.d = false;
            ocVar.d();
        }
    }

    public final void n0() {
        RecordCircle recordCircle;
        if (!this.u3 && ((recordCircle = this.C2) == null || !ChatActivityEnterView.this.j5)) {
            return;
        }
        this.u3 = false;
        this.X1 = 0L;
        this.D1 = true;
        try {
            C2(2, true);
            this.D1 = false;
            bm.h3(new gx1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public final void n1(CharSequence charSequence, cqc cqcVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            j = zv1Var.a();
        } else {
            j = this.F3;
        }
        boolean z2 = false;
        if (qc.b(this.R, m()) != null) {
            z = true;
        } else {
            z = false;
        }
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new mx1(this, z, (byte) 0);
        b1Var.l1(charSequence);
        b1Var.P2 = new gx1(this, (byte) 23);
        b1Var.a2 = new nx1(this, cqcVar, (byte) 0);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.j1(j, z2, new lx1(this, j, (byte) 1));
        b1Var.show();
    }

    public final void n2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(a73.h);
        ofFloat2.setDuration(250L);
        boolean z = hqa.a;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        P2();
    }

    public final ValueAnimator o(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new sw1(this, (byte) 6));
        return ofFloat;
    }

    public void o1() {
        if ((!K0() || !B()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.K0();
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null && !bm.I3(ty1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final boolean o2() {
        TLRPC.EncryptedChat encryptedChat;
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            encryptedChat = zv1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && bm.Z0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        x0(canvas, true);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = bm.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ry1 ry1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.w7 != -1 && (ry1Var = this.n0) != null) {
            cc6 cc6Var = (cc6) ry1Var.c.getLayoutManager();
            if (cc6Var != null) {
                cc6Var.g1(this.w7, this.x7);
            }
            this.w7 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        sx1 sx1Var = this.o2;
        int measuredHeight = sx1Var.getMeasuredHeight();
        lq0 lq0Var = this.m0;
        ImageView imageView2 = this.S0;
        ux1 ux1Var = this.R0;
        if (lq0Var != null && lq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
            int M = bm.M(10.0f);
            lq0 lq0Var2 = this.m0;
            if (lq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = lq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = bm.M(10.0f);
                lq0 lq0Var3 = this.m0;
                if (lq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = lq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ty1Var.getLayoutParams();
                int M3 = bm.M(57.0f);
                lq0 lq0Var4 = this.m0;
                if (lq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = lq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            su9 su9Var = this.r2;
            if (su9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) su9Var.getLayoutParams();
                int M4 = bm.M(57.0f);
                lq0 lq0Var5 = this.m0;
                if (lq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = lq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            bja bjaVar = this.q0;
            if (bjaVar != null && bjaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = bm.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = bm.M(7.0f) + i3;
                }
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var2.getLayoutParams()).leftMargin = bm.M(54.0f) + i3;
                }
                su9 su9Var2 = this.r2;
                if (su9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) su9Var2.getLayoutParams()).leftMargin = bm.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = bm.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = bm.M(3.0f);
                }
                ty1 ty1Var3 = this.F0;
                if (ty1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var3.getLayoutParams()).leftMargin = bm.M(50.0f);
                }
                su9 su9Var3 = this.r2;
                if (su9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) su9Var3.getLayoutParams()).leftMargin = bm.M(50.0f);
                }
            }
        }
        t2();
        super.onMeasure(i, i2);
        ew1 ew1Var = this.l0;
        if (ew1Var != null) {
            lq0 lq0Var6 = this.m0;
            if (lq0Var6 != null) {
                ew1Var.setMeasuredButtonWidth(lq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - bm.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && sx1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(a73.h).setDuration(420L).start();
            }
            in5 in5Var = this.N;
            if (in5Var != null) {
                in5Var.setTranslationY((in5Var.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
                vu8.u(this.N.animate().translationY(0.0f), a73.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Z1(0, false);
            this.V0.r(false);
            a2(false, false, false, true);
        }
        luc lucVar = this.g1;
        if (lucVar != null) {
            ArrayList arrayList = lucVar.w;
            if (lucVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            iuc iucVar = lucVar.x;
            if (iucVar != null) {
                iucVar.cancel(true);
                lucVar.x = null;
            }
            lucVar.invalidate();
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof b02) && SystemClock.uptimeMillis() > this.H1) {
            b02 b02Var = (b02) getSendButtonInternal();
            b02Var.q0.f(true, 0.0f);
            b02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.V7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(bm.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(bm.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(bm.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void p0() {
        ty1 ty1Var;
        j0();
        cq3 cq3Var = this.j1;
        boolean z = true;
        if (cq3Var != null && cq3Var.p0 && cq3Var.r == 1) {
            cq3Var.w();
        }
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.length() > 0) {
            rx1 rx1Var = this.N4;
            rx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = rx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.w2();
            if (this.B0) {
                f = 0.5f;
            }
            rx1 rx1Var2 = this.P4;
            rx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = rx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.w2();
        }
        if (!this.u3 || (ty1Var = this.F0) == null || ty1Var.length() <= 0) {
            z = false;
        }
        this.U6 = z;
        try {
            n0();
            this.U6 = false;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.invalidate();
            }
        } catch (Throwable th) {
            this.U6 = false;
            throw th;
        }
    }

    public final void p1() {
        int i;
        if (!K0() || !B()) {
            zv1 zv1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(zv1Var)) {
                if (!bm.D && !bm.E && ((zv1Var == null || !zv1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                i2(i, 0, true, true);
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.K0();
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                bm.I3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!bm.D && !this.o3 && !bm.E) {
                    if (zv1Var == null || !zv1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        mz1 mz1Var = this.V0;
                        if (mz1Var != null) {
                            mz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        ey1 ey1Var = this.g4;
                        bm.r(ey1Var);
                        bm.h3(ey1Var, 100L);
                    }
                }
            }
        }
    }

    public final void p2() {
        boolean z;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            if (qc.b(this.R, m()) != null) {
                z = true;
            } else {
                z = false;
            }
            oc ocVar = this.x6;
            if (ocVar == null) {
                if (z) {
                    ocVar = new oc(cy1Var);
                    this.x6 = ocVar;
                    cy1Var.h0 = ocVar;
                    cy1Var.j0 = this;
                } else {
                    return;
                }
            }
            if (ocVar.b != z) {
                ocVar.b = z;
                ocVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    public final void q() {
        float min;
        float i;
        fd9 fd9Var;
        fd9 fd9Var2;
        fd9 fd9Var3 = this.h1;
        if (fd9Var3 != null && fd9Var3.getAnimatedDrawable() == this.D5) {
            float f = this.H5;
            if (f < 0.72f) {
                float f2 = this.G5;
                min = ((f / 0.72f) * 22.0f * f2) + (8.0f * f2);
            } else {
                min = (Math.min(1.0f, (f - 0.72f) / 0.22999996f) * 14.0f) + 30.0f;
            }
            this.h1.setProgress(min / 52.0f);
            if (this.h1 != null) {
                float f3 = this.H5;
                if (f3 < 0.72f) {
                    i = this.G5;
                } else {
                    i = 1.0f - Utilities.i((f3 - 0.72f) / 0.22999996f, 1.0f, 0.0f);
                }
                float f4 = (3.0f - (i * 2.0f)) * i * i * 12.0f;
                float M = bm.M(12.0f);
                this.h1.setPivotX(fd9Var.getWidth() / 2.0f);
                this.h1.setPivotY((fd9Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + bm.M(3.0f);
                    vg9 vg9Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    e7b e7bVar = vg9Var.I0;
                    e7bVar.S = sin;
                    e7bVar.T = cos;
                    vg9Var.invalidate();
                }
            }
        }
    }

    public final void q0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            cq3 cq3Var = this.j1;
            if (cq3Var == null || !cq3Var.q()) {
                if (this.A0 && !this.R7 && gxe.a(getContext())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.l1) {
                    this.q1.run();
                }
            }
        }
    }

    public final void q1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.q1():void");
    }

    public final void q2() {
        float f;
        wx1 wx1Var = this.g2;
        if (wx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.A7;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            f = cy1Var.getAlpha() * (-o40.d(56.0f, cy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        wx1Var.setTranslationX(f2 + f);
    }

    public final void r0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.S6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S6 = null;
        }
        this.Q6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.R6 = f;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.invalidate();
            }
            RecordCircle recordCircle2 = this.C2;
            if (recordCircle2 != null) {
                recordCircle2.invalidate();
                return;
            }
            return;
        }
        float f2 = this.R6;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.S6 = ofFloat;
        ofFloat.addUpdateListener(new sw1(this, (byte) 8));
        this.S6.setDuration(220L);
        this.S6.setInterpolator(a73.g);
        this.S6.start();
    }

    public final void r1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zv1 zv1Var;
        if (this.F0 != null && (zv1Var = this.E3) != null) {
            pk7.u1(this.R);
            boolean z = l21.a;
            sr9 sr9Var = new sr9(str);
            sr9Var.h = charSequence;
            sr9Var.n = charSequence2;
            sr9Var.setResourceProvider(this.K4);
            sr9Var.K = zv1Var;
            sr9Var.s = zv1Var.V;
            sr9Var.w = zv1Var.b0;
            sr9Var.M = new ow1(this, (byte) 18);
            sr9Var.L = new ow1(this, (byte) 19);
            zv1Var.presentFragment(sr9Var);
        }
    }

    public final void r2() {
        float f;
        int i;
        q2();
        d1c d1cVar = this.e2;
        if (d1cVar != null) {
            d1cVar.setTranslationX(this.E + this.y + this.A7);
            if (SystemClock.uptimeMillis() < this.z7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            d1cVar.setAlpha(f);
            if (d1cVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            d1cVar.setVisibility(i);
            wx1 wx1Var = this.g2;
            if (wx1Var != null && this.k6) {
                wx1Var.setAlpha(this.k2 * this.G);
            }
        }
        dy1 dy1Var = this.y2;
        if (dy1Var != null) {
            dy1Var.setTranslationX(dy1Var.a);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        cd9 cd9Var;
        boolean z3 = true;
        if (!this.d1 && this.i1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a6 = z2;
        boolean z4 = this.J1;
        vc vcVar = this.W1;
        if (z4 == z2) {
            if (z2) {
                if (this.S1 != null) {
                    c2(false, false);
                    V1(z);
                    bm.r(vcVar);
                    bm.h3(vcVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = bm.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = bm.M(6.0f);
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
        layoutParams.leftMargin = bm.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = bm.M(f2);
        this.i1.setLayoutParams(layoutParams);
        luc lucVar = this.g1;
        if (lucVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lucVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = bm.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = bm.M(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        fd9 fd9Var = this.h1;
        if (fd9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fd9Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    cd9 cd9Var2 = new cd9(2131623977, bm.M(28.0f), bm.M(28.0f), false, null);
                    this.D5 = cd9Var2;
                    cd9Var2.F(true);
                }
                cd9Var = this.D5;
            } else {
                cd9Var = this.E5;
            }
            if (cd9Var != null && this.h1.getAnimatedDrawable() != cd9Var) {
                this.h1.setAnimation(cd9Var);
                if (cd9Var == this.D5) {
                    z3 = false;
                }
                cd9Var.n0 = z3;
                D2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = bm.M(44.0f);
        }
        layoutParams4.height = M;
        this.f1.setLayoutParams(layoutParams4);
        sx1 sx1Var = this.f1;
        if (z2) {
            i3 = bm.M(44.0f);
        } else {
            i3 = 0;
        }
        sx1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new gy1(this));
            if (this.S1 == null) {
                z1d z1dVar = new z1d(getContext(), this.K4, new hy1(this));
                this.S1 = z1dVar;
                this.f1.addView(z1dVar, n6f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            c2(false, false);
            V1(z);
            bm.r(vcVar);
            bm.h3(vcVar, 700L);
            return;
        }
        V1(false);
        this.i1.setNewStyleDelegate(null);
        z1d z1dVar2 = this.S1;
        if (z1dVar2 != null) {
            this.f1.removeView(z1dVar2);
            this.S1 = null;
        }
    }

    public final boolean s0() {
        cq3 cq3Var;
        ty1 ty1Var;
        if (!this.Z6) {
            if (this.l1 && (cq3Var = this.j1) != null && cq3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (ty1Var = this.F0) != null && ty1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void s1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (!ndf.b(this.R, this.F3) && !pk7.u1(this.R).V3.contains(Long.valueOf(this.F3))) {
            dk.n(this.E3, pk7.u1(this.R).Z1(Long.valueOf(this.F3)), new ek1(this, ow1Var, (byte) 23), new ow1(this, (byte) 4));
            return;
        }
        ow1Var.run();
    }

    public final void s2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.s2(boolean):void");
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.V = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(kp6 kp6Var) {
        I1(kp6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            A2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        wx1 wx1Var = this.m2;
        if (wx1Var != null) {
            wx1Var.setTranslationX(f);
        }
    }

    public void setButtons(fc7 fc7Var) {
        K1(fc7Var, true, true);
    }

    public void setCaption(String str) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.setChatInfo(chatFull);
        }
        c02 c02Var = this.G0;
        if (c02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            c02Var.b = z;
            c02Var.invalidate();
        }
        if (bf2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.m6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.s6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(xz1 xz1Var) {
        this.O3 = xz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        x2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new rw1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(wi6.M0(2131751310, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).start();
            this.d0 = pk7.u1(this.S.a).v1();
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                textPaint = ty1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(bm.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList != null && (str = tL_businessChatLink.message) != null) {
                setFieldText(r(arrayList, str, fontMetricsInt));
            } else {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            }
            this.R2 = D();
            G1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            d1c d1cVar = this.e2;
            if (d1cVar != null) {
                d1cVar.setVisibility(8);
            }
            wx1 wx1Var = this.g2;
            if (wx1Var != null) {
                this.k2 = 0.0f;
                wx1Var.setAlpha(0.0f);
                wx1Var.setScaleX(0.5f);
                wx1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            dy1 dy1Var = this.y2;
            if (dy1Var != null) {
                dy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.l7 = j;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.setEffect(j);
        }
    }

    public void setExitTransition(float f) {
        this.a5 = f;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setFieldFocused(boolean z) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            if (z && org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                z = false;
            }
            if (z) {
                if (this.G2 == 0 && !this.F0.isFocused()) {
                    ow1 ow1Var = new ow1(this, (byte) 26);
                    this.H2 = ow1Var;
                    bm.h3(ow1Var, 600L);
                    return;
                }
                return;
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null && ty1Var.isFocused()) {
                if (!this.o3 || this.Y2) {
                    this.F0.clearFocus();
                }
            }
        }
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        Q1(charSequence, false);
    }

    public void setInAppInsetsController(ghd ghdVar) {
        this.G7 = ghdVar;
    }

    public void setLockAnimatedTranslation(float f) {
        this.Z4 = f;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.invalidate();
        }
    }

    public void setOnSendButtonLongClick(View.OnLongClickListener onLongClickListener) {
        if (onLongClickListener == null) {
            onLongClickListener = new jx1(this, (byte) 0);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        pk7.u1(this.R);
        boolean z = l21.a;
        this.t2 = richMessage;
        E2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            e02 e02Var = this.Z0;
            if (e02Var != null) {
                e02Var.setExternalFrameClock(z);
            }
            zz1 zz1Var = this.a2;
            if (zz1Var != null) {
                zz1Var.f = z;
                System.currentTimeMillis();
                zz1Var.h = -1L;
                zz1Var.invalidate();
            }
            SlideTextView slideTextView = this.Z1;
            if (slideTextView != null) {
                slideTextView.H = z;
                System.currentTimeMillis();
                slideTextView.invalidate();
            }
        }
    }

    public void setSelection(int i) {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return;
        }
        ty1Var.setSelection(i, ty1Var.length());
    }

    public void setSideButtonsForAttach(v02 v02Var) {
        d1c d1cVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        v02 v02Var2 = this.H7;
        if (v02Var2 != v02Var) {
            if (v02Var2 != null) {
                v02Var2.e(0, false, true);
            }
            this.H7 = v02Var;
            wx1 wx1Var = this.g2;
            if (wx1Var != null && (d1cVar = this.e2) != null && d1cVar.getVisibility() != 0) {
                if (v02Var != null && S0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (v02Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (v02Var != null) {
                    if (z && !N2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    v02Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = wx1Var.animate();
                float f3 = 1.0f;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.k2 = f;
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(a73.h).setDuration(320L);
                this.f2 = duration;
                duration.start();
            }
        }
    }

    public void setSlideToCancelProgress(float r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.setSlideToCancelProgress(float):void");
    }

    public void setSlowModeTimer(int i) {
        this.H0 = i;
        J2();
    }

    public void setSnapAnimationProgress(float f) {
        this.b5 = f;
        invalidate();
    }

    public void setTextTransitionIsRunning(boolean z) {
        this.i0 = z;
        this.p2.invalidate();
    }

    public void setViewParentForEmoji(ViewGroup viewGroup) {
        this.c2 = viewGroup;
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
        this.r6 = z;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(pz6 pz6Var) {
        TL_stories.StoryItem storyItem;
        zfa zfaVar;
        boolean z;
        long f2;
        File file;
        File file2;
        String str;
        String str2;
        if (pz6Var != null) {
            boolean z2 = pz6Var.c;
            this.P = z2;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z2, true);
            }
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                storyItem = xz1Var.o0();
            } else {
                storyItem = null;
            }
            MediaController y = MediaController.y();
            int i = this.R;
            long j = this.F3;
            fc7 fc7Var = this.I3;
            fc7 threadMessage = getThreadMessage();
            int i2 = this.v3;
            zv1 zv1Var = this.E3;
            if (zv1Var != null) {
                zfaVar = zv1Var.W6();
            } else {
                zfaVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            te7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (y.y1) {
                pz6 pz6Var2 = y.C1;
                z = true;
                if (pz6Var2 != null && (str2 = pz6Var.a) != null && str2.equals(pz6Var2.a)) {
                    y.C1 = pz6Var;
                    y.f1 = i2;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = zfaVar;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    return;
                } else if (y.w1 != null && y.w1.b() && y.e1 != null && (file2 = y.h1) != null && (str = pz6Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    y.f1 = i2;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = zfaVar;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    xw7.f(y.g1).k(xw7.q2, new Object[0]);
                    xw7.f(y.g1).k(xw7.t2, Integer.valueOf(y.f1), y.e1, y.h1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(pz6Var.d), Float.valueOf(pz6Var.e));
                    return;
                } else if (!y.V()) {
                    return;
                }
            } else {
                z = true;
            }
            if (threadMessage == null) {
                f2 = 0;
            } else {
                f2 = fc7.f2(i, threadMessage.k, false, false);
            }
            if (pz6Var.a == null) {
                file = null;
            } else {
                file = new File(pz6Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j2 = pz6Var.b;
                if (j2 > 0) {
                    y.y1 = z;
                    y.z1 = false;
                    y.A1 = pz6Var.c;
                    y.C1 = pz6Var;
                    y.y0 = false;
                    y.s1 = (byte) 0;
                    y.g1 = i;
                    y.f1 = i2;
                    y.j1 = j;
                    long j3 = f2;
                    y.k1 = j3;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    y.n1 = fc7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = zfaVar;
                    y.i1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    y.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = hqa.p();
                    y.e1.user_id = znc.h(i).e();
                    y.e1.mime_type = "audio/ogg";
                    hqa.z();
                    y.h1 = file3;
                    Set set = c80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        c80.a.add(absolutePath);
                    }
                    try {
                        y.w1 = new b40(org.telegram.messenger.a.b, uf4.B(1), new gv6(y));
                        if (y.w1.c(pz6Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        zf4.e("AudioRecorderV2 draft restore failed", e);
                        uz6.e0(i).F1(j, j3, null);
                        if (y.w1 != null) {
                            b40 b40Var = y.w1;
                            b40Var.b.q();
                            b40Var.i = true;
                            y.w1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            c80.a.remove(absolutePath2);
                        }
                        y.X();
                        return;
                    }
                }
            }
            zf4.d("voice draft is unusable: path=" + pz6Var.a + ", durationMs=" + pz6Var.b);
            uz6.e0(i).F1(j, f2, null);
        }
    }

    public final void t(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.B0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = U2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = bm.V1(0.55f, 1.0f, o40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        w2();
        this.R0.setRotation((1.0f - a73.h.getInterpolation(i)) * (-20.0f));
    }

    public final void t0() {
        float f;
        zb2 G0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.P7);
                    G0.getLocationInWindow(this.Q7);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + iArr2[1]) - bm.M(8.0f)) - bm.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.O7) >= 0.5f && (f != 0.0f || this.O7 == 0.0f)) {
                        return;
                    }
                    this.O7 = f;
                    this.D2.setTranslationY(this.c6 + this.d6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.O7) >= 0.5f) {
            }
            this.O7 = f;
            this.D2.setTranslationY(this.c6 + this.d6 + f);
        }
    }

    public final boolean t1() {
        if (this.W0 != null) {
            return true;
        }
        return false;
    }

    public final void t2() {
        int d;
        cc6 cc6Var;
        int K0;
        View m;
        float f;
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            int childCount = ry1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            oya oyaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (oyaVar.getMeasuredHeight() - i) - bm.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = o40.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = o40.d(162.8f, oyaVar.getMeasuredHeight(), 0);
            } else {
                d = o40.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, oyaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.w7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (cc6Var = (cc6) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = cc6Var.m(K0)) != null) {
                    this.w7 = K0;
                    this.x7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, bm.M(8.0f));
            }
        }
    }

    public final void u(nia niaVar) {
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            niaVar.H = xz1Var.o0();
            niaVar.J = this.O3.I();
        }
    }

    public final boolean u0() {
        if (DictationAsr.Z() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!ihf.a() || !pk7.e1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean u1() {
        return true;
    }

    public final void u2(boolean z) {
        if (this.S7 != 1 && this.F3 > 0) {
            X();
        }
        lq0 lq0Var = this.m0;
        if (lq0Var != null) {
            lq0Var.setWebView(K0());
        }
        s2(z);
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        k0c k0cVar = this.K4;
        try {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                r1c.l(ty1Var, 34, p0c.Ge, k0cVar);
                r1c.v(this.F0, p0c.He, k0cVar);
                r1c.y(this.F0, p0c.gg, k0cVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(p0c.Mf));
            }
            c02 c02Var = this.G0;
            if (c02Var != null) {
                ((xxa) c02Var.c).setTextColor(J0(p0c.Fl));
                c02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(p0c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null && this.L0 != 0 && cy1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Z0()) {
                    i2 = p0c.Fl;
                } else {
                    i2 = p0c.Je;
                }
                int J0 = J0(i2);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    p0c.F1(cy1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        M();
        cq3 cq3Var = this.j1;
        if (cq3Var != null) {
            cq3Var.P();
        }
        D2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        e02 e02Var = this.Z0;
        if (e02Var != null && (textPaint = e02Var.G) != null) {
            textPaint.setColor(e02Var.J.J0(p0c.A6));
        }
        luc lucVar = this.g1;
        if (lucVar != null) {
            lucVar.e.setColor(p0c.v0(null, p0c.U6, false));
            lucVar.M = 0;
            juc jucVar = lucVar.Q;
            if (jucVar != null) {
                jucVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(p0c.j7));
            } else {
                numberTextView.setTextColor(J0(p0c.s6));
            }
        }
        J0(p0c.Nf);
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            ry1Var.d.setColor(p0c.v0(null, p0c.rj, false));
            qm0 qm0Var = ry1Var.r;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            ry1Var.invalidate();
        }
        jz1 jz1Var = this.w2;
        if (jz1Var != null) {
            jz1Var.e();
        }
        if (this.b1) {
            i = J0(p0c.Fl);
        } else {
            i = -1;
        }
        ay1 ay1Var = this.c1;
        if (ay1Var != null && (!this.s7 || i != this.q7)) {
            this.s7 = true;
            this.q7 = i;
            ay1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int J02 = J0(p0c.c6);
        if (!this.t7 || J02 != this.r7) {
            this.t7 = true;
            this.r7 = J02;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.setBackground(p0c.d0(J02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = bm.M(1.0f);
                int M2 = bm.M(3.0f);
                imageView.setBackground(p0c.U(bm.M(19.0f), J02, M, M2, M, M2));
            }
        }
    }

    public final void v(float f) {
        vg9 vg9Var;
        int i;
        this.U1 = f;
        vg9 vg9Var2 = this.i1;
        int i2 = 0;
        if (vg9Var2 != null) {
            vg9Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = bm.V1(1.0f, 0.94f, f);
            this.i1.setPivotX(bm.M(17.0f));
            this.i1.setPivotY(vg9Var.getHeight() / 2.0f);
            this.i1.setScaleX(V1);
            this.i1.setScaleY(V1);
            this.i1.setTranslationX((-bm.M(20.0f)) * f);
            vg9 vg9Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            vg9Var3.setVisibility(i);
        }
        z1d z1dVar = this.S1;
        if (z1dVar != null) {
            z1dVar.setModeProgress(f);
            z1d z1dVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            z1dVar2.setVisibility(i2);
        }
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, fc7 fc7Var, fc7 fc7Var2, er1 er1Var) {
        zv1 zv1Var;
        int i;
        TLRPC.User Z1;
        int i2 = 0;
        if (keyboardButtonProto != null && fc7Var2 != null && ((zv1Var = this.E3) == null || zv1Var.h4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) rtb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            zfa zfaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                bm.g(tL_inlineButtonTypeCopy.copy_text);
                j41.b0(zv1Var).i(wi6.a0(null, null, 2131750840, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    nia b = nia.b(tL_keyboardButton.text, this.F3, fc7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (zv1Var != null) {
                        zfaVar = zv1Var.W6();
                    }
                    b.K = zfaVar;
                    b.Q = this.l7;
                    this.l7 = 0L;
                    this.K0.setEffect(0L);
                    pia.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (s11.A(tL_inlineButtonTypeUrl.url)) {
                    s11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, er1Var);
                    return true;
                }
                dk.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, er1Var, null, this.K4);
                return true;
            } else if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zv1Var.Ub(2, fc7Var2);
                return true;
            } else if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) rtb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                zv1Var.la();
                l51 l51Var = zv1Var.Z1;
                if (l51Var != null) {
                    l51Var.b2 = false;
                    l51Var.B2.setVisibility(8);
                    l51Var.f1(false, bool);
                    return false;
                }
            } else if (rtb.b(keyboardButtonProto)) {
                TLRPC.Message message = fc7Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                kz1 kz1Var = new kz1(this, fc7Var2, j2, keyboardButtonProto, fc7Var, pk7.u1(this.R).Z1(Long.valueOf(j)));
                if (!ndf.b(this.R, j2) && !pk7.u1(this.R).V3.contains(Long.valueOf(j2))) {
                    dk.n(zv1Var, pk7.u1(this.R).Z1(Long.valueOf(this.F3)), new bh2(this, kz1Var, j2, (byte) 16), null);
                    return true;
                }
                kz1Var.run();
                return true;
            } else if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = wi6.M0(2131745007, "ShareYouLocationTitle");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745009, "ShareYouLocationInfo");
                alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new cf(this, fc7Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                zv1Var.showDialog(deVar);
                return true;
            } else if (!rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zv1Var.Ta(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = fc7Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User Z12 = pk7.u1(this.S.a).Z1(Long.valueOf(j3));
                            if (Z12 != null) {
                                setFieldText("@" + moc.p(Z12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = ho4.j(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                j5.putBoolean("allowGroups", false);
                                j5.putBoolean("allowMegagroups", false);
                                j5.putBoolean("allowLegacyGroups", false);
                                j5.putBoolean("allowUsers", false);
                                j5.putBoolean("allowChannels", false);
                                j5.putBoolean("allowBots", false);
                                ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i2);
                                    i2++;
                                    TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                                    if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                        j5.putBoolean("allowUsers", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                        j5.putBoolean("allowBots", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                        j5.putBoolean("allowChannels", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                        j5.putBoolean("allowLegacyGroups", true);
                                    } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                        j5.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            om3 om3Var = new om3(j5);
                            om3Var.E2 = new cf(this, fc7Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zv1Var.presentFragment(om3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (pk7.u1(this.R).Z1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && fc7Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                Z1 = getParentFragment().i();
                            } else {
                                Z1 = pk7.u1(this.R).Z1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = Z1;
                            if (user != null) {
                                i33.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new pv0(this, fc7Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            qw1 qw1Var = new qw1(this, fc7Var2, tL_buttonTypeRequestPeer);
                            gq7 gq7Var = gq7.l2;
                            org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                            if (R == null || gq7.l2 != null) {
                                return false;
                            }
                            gq7 gq7Var2 = new gq7(R, i, bool2, bool3, qw1Var);
                            gq7Var2.show();
                            gq7.l2 = gq7Var2;
                            return false;
                        } else {
                            Bundle j6 = ho4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = fc7Var2.k;
                            if (message3 != null) {
                                TLRPC.Peer peer = message3.from_id;
                                if (peer instanceof TLRPC.TL_peerUser) {
                                    j6.putLong("requestPeerBotId", peer.user_id);
                                }
                            }
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j6.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            om3 om3Var2 = new om3(j6);
                            om3Var2.E2 = new qw1(this, fc7Var2, tL_buttonTypeRequestPeer);
                            zv1Var.presentFragment(om3Var2);
                            return false;
                        }
                    } else {
                        zf4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                pia.B(this.R).m0(true, fc7Var2, keyboardButtonProto, null, null, zv1Var);
                return true;
            }
        }
        return false;
    }

    public final boolean v1() {
        if (this.h7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.h7) {
            return true;
        }
        this.h7 = 0L;
        return false;
    }

    public final void v2() {
        boolean z;
        ty1 ty1Var = this.F0;
        boolean z2 = false;
        if (ty1Var != null && ty1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        d2(z);
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        k2(z2);
    }

    public boolean w() {
        return false;
    }

    public final void w0() {
        CharSequence textToUse;
        jc7 jc7Var;
        te7 b;
        TLRPC.Chat chat;
        int i;
        te7 b2;
        fc7 fc7Var = this.O2;
        if (fc7Var != null) {
            boolean B5 = fc7Var.B5();
            zv1 zv1Var = this.E3;
            if (B5 && !bf2.z(this.R, 24, fc7.E0(this.O2.k))) {
                if (zv1Var == null || (b2 = zv1Var.z5) == null) {
                    b2 = te7.b(this.O2.k.suggested_post);
                }
                if (!a9b.R(this.R, b2.a)) {
                    if (zv1Var != null) {
                        zv1Var.yc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    bm.E3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!pk7.u1(this.R).P3() && pk7.u1(this.R).n4.w1.f() > this.e0) {
                    f2();
                    return;
                }
                return;
            }
            if (this.G2 != 0) {
                Z1(0, true);
                this.V0.r(false);
                if (this.o4) {
                    a2(false, true, false, true);
                    this.a4 = true;
                    bm.h3(new ow1(this, (byte) 0), 200L);
                }
            }
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                textToUse = "";
            } else {
                textToUse = ty1Var.getTextToUse();
            }
            fc7 fc7Var2 = this.O2;
            if (fc7Var2 == null || fc7Var2.D != 19) {
                textToUse = bm.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    bm.E3(-3.0f, this.F0, null);
                    cy0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Z = uz6.e0(this.R).Z(charSequenceArr, o2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Z != null && !Z.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                fc7 fc7Var3 = this.O2;
                fc7Var3.y1 = charSequenceArr[0];
                fc7Var3.z1 = Z;
                fc7Var3.A1 = this.N3;
                if (zv1Var != null && (chat = zv1Var.e) != null && (((i = fc7Var3.D) == 0 || i == 19) && !bf2.m(chat))) {
                    fc7 fc7Var4 = this.O2;
                    fc7Var4.A1 = false;
                    TLRPC.Message message = fc7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zv1Var != null && (jc7Var = zv1Var.y5) != null) {
                    if (zv1Var.Z5 instanceof TLRPC.TL_webPagePending) {
                        fc7 fc7Var5 = this.O2;
                        fc7Var5.A1 = false;
                        int i2 = fc7Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            fc7Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = jc7Var.v;
                        fc7 fc7Var6 = this.O2;
                        if (webPage != null) {
                            fc7Var6.A1 = false;
                            TLRPC.Message message2 = fc7Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = zv1Var.y5.v;
                        } else {
                            fc7Var6.A1 = false;
                            int i3 = fc7Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = fc7Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    jc7 jc7Var2 = zv1Var.y5;
                    message4.invert_media = jc7Var2.r;
                    if (jc7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = jc7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    fc7 fc7Var7 = this.O2;
                    fc7Var7.A1 = false;
                    int i4 = fc7Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = fc7Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.B5()) {
                    nia a = nia.a(fc7.E0(this.O2.k), this.O2.y1.toString());
                    if (zv1Var == null || (b = zv1Var.z5) == null) {
                        b = te7.b(this.O2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = qi3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.y2();
                    fc7 fc7Var8 = this.O2;
                    a.r = fc7Var8;
                    a.D = fc7Var8;
                    boolean z2 = fc7Var8.I0() instanceof TLRPC.TL_document;
                    fc7 fc7Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) fc7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = fc7Var9.k.media;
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
                    pia.B(this.R).q0(a);
                } else {
                    pia B = pia.B(this.R);
                    fc7 fc7Var10 = this.O2;
                    B.s(fc7Var10, null, null, null, null, null, null, null, false, fc7Var10.y2(), null);
                }
            }
            N1(null, null, false);
        }
    }

    public final void w1(in5 in5Var) {
        Editable editable;
        int[] iArr;
        float f;
        cy1 cy1Var = this.K0;
        if (cy1Var != null && getWidth() != 0) {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                editable = ty1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.H6);
                boolean z = cy1Var.getParent() instanceof View;
                int[] iArr2 = this.I6;
                if (z) {
                    ((View) cy1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = cy1Var.getLeft() + iArr2[0];
                    iArr2[1] = cy1Var.getTop() + iArr2[1];
                } else {
                    cy1Var.getLocationInWindow(iArr2);
                }
                float width = cy1Var.getWidth() / 2.0f;
                RectF rectF = this.J6;
                cy1Var.e(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = cy1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - bm.M(5.0f);
                int max = Math.max(0, Math.min(bm.M(8.0f), (int) Math.floor((getWidth() - f3) - bm.M(28.0f))));
                if (in5Var.getPaddingRight() != max) {
                    in5Var.setPadding(bm.M(8.0f), 0, max, 0);
                }
                in5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - bm.M(200.0f);
                if (Math.abs(in5Var.getTranslationY() - M2) > 0.5f) {
                    in5Var.setTranslationY(M2);
                }
            } else if (in5Var.W) {
                in5Var.f(true);
            }
        }
    }

    public final void w2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = bm.V1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        ux1 ux1Var = this.R0;
        ux1Var.setScaleX(this.r * this.h * f);
        ux1Var.setScaleY(this.r * this.h * f);
        ux1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            ghd ghdVar = this.G7;
            ViewGroup viewGroup = this.c2;
            mz1 mz1Var = this.V0;
            if (ghdVar == null) {
                viewGroup.addView(mz1Var);
            } else {
                viewGroup.addView(mz1Var, n6f.c(-1.0f, -1));
            }
        }
    }

    public final void x0(Canvas canvas, boolean z) {
        if (!this.i6) {
            return;
        }
        int z2 = (int) ho4.z(1.0f, this.m6, p0c.c3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + z2);
        }
        int intrinsicHeight = p0c.c3.getIntrinsicHeight() + z2;
        if (z) {
            p0c.c3.setAlpha((int) (this.m6 * 255.0f));
            p0c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
            p0c.c3.draw(canvas);
        }
        int J0 = J0(p0c.De);
        Paint paint = this.l6;
        paint.setColor(J0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void x1() {
        boolean z;
        d1c d1cVar = this.e2;
        if (d1cVar != null) {
            if (this.F >= 0.05f && d1cVar.getVisibility() == 0 && d1cVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                r2();
            }
            if (z && this.y > bm.M(8.0f)) {
                this.y = bm.M(8.0f);
                r2();
            }
            if (z) {
                d1cVar.setPivotX(d1cVar.getWidth());
                d1cVar.setPivotY(d1cVar.getHeight() / 2.0f);
                d1cVar.setScaleX(0.88f);
                d1cVar.setScaleY(0.88f);
            }
        }
    }

    public final void x2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        fc7 fc7Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                ty1Var.s(charSequence, z);
                ty1 ty1Var2 = this.F0;
                String str3 = this.f;
                rw3 rw3Var = ty1Var2.v0;
                if (rw3Var != null) {
                    if (!wi6.a0 && z) {
                        z6 = true;
                    }
                    rw3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !T0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(wi6.M0(2131746813, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new gp2(2131232257, 0), 1, 2, 0);
                this.F0.s(spannableStringBuilder, z);
                this.F0.setText((CharSequence) null);
                this.F0.setEnabled(false);
                this.F0.setInputType(1);
            } else {
                this.F0.setEnabled(true);
                int inputType = this.F0.getInputType();
                int i2 = this.a;
                if (inputType != i2) {
                    this.F0.setInputType(i2);
                }
                I2();
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.h4 == 8 && zv1Var.j4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zv1Var != null) {
                    j = zv1Var.getMessagesController().O1(zv1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (zv1Var != null) {
                    i = zv1Var.h4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(wi6.M0(2131742269, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(zv1Var.g4)) {
                        this.F0.setHintText(wi6.M0(2131752742, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(zv1Var.g4);
                    ty1 ty1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        ty1Var3.setHintText(wi6.M0(2131752811, null));
                    } else {
                        ty1Var3.setHintText(wi6.M0(2131752647, null));
                    }
                } else {
                    gp2[] gp2VarArr = this.g7;
                    if (z2) {
                        if (j > 0) {
                            a0 = fbb.U0(wi6.a0(null, null, 2131743880, wi6.E((int) j, ','), gp2VarArr));
                        } else {
                            a0 = wi6.a0(null, null, 2131743881, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        gp2 gp2Var = gp2VarArr[0];
                        if (gp2Var != null) {
                            gp2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(wi6.M0(2131752681, null));
                    } else {
                        fc7 fc7Var2 = this.I3;
                        if (fc7Var2 != null && (replyMarkup2 = fc7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.s(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            ty1 ty1Var4 = this.F0;
                            if (this.P2) {
                                M0 = wi6.M0(2131752536, null);
                            } else {
                                M0 = wi6.M0(2131743405, null);
                            }
                            ty1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(fbb.a1(false, wi6.a0(null, null, 2131743403, wi6.E((int) j, ',')), gp2VarArr));
                            gp2 gp2Var2 = gp2VarArr[0];
                            if (gp2Var2 != null) {
                                gp2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (fc7Var = this.b3) != null && (replyMarkup = fc7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.s(this.b3.k.reply_markup.placeholder, z);
                        } else if (zv1Var != null && zv1Var.S7()) {
                            fc7 fc7Var3 = this.J3;
                            if (fc7Var3 != null && (tL_forumTopic = fc7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.s(wi6.a0(null, null, 2131743402, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic g = pk7.u1(this.R).j4.g(zv1Var.e.id, 1L);
                            if (g != null && (str = g.title) != null) {
                                this.F0.s(wi6.a0(null, null, 2131743402, str), z);
                            } else {
                                this.F0.s(wi6.M0(2131743405, null), z);
                            }
                        } else {
                            if (qi3.y(this.F3)) {
                                TLRPC.Chat M02 = pk7.u1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = pk7.u1(this.S.a).N0(-this.F3);
                                z4 = bf2.V(M02);
                                if (!z4 && bf2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(wi6.M0(2131745222, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User Z1 = pk7.u1(this.S.a).Z1(Long.valueOf(this.F3));
                            if (Z1 != null && Z1.bot_forum_view && !Z1.bot_forum_can_manage_topics && zv1Var != null && !zv1Var.y4) {
                                this.F0.setHintText(wi6.M0(2131745217, null));
                            } else if (zv1Var != null && zv1Var.i8() && !zv1Var.y4) {
                                if (zv1Var.n4 == null || !zv1Var.w4) {
                                    z5 = false;
                                }
                                ty1 ty1Var5 = this.F0;
                                if (z5) {
                                    ty1Var5.setHintText(wi6.M0(2131751961, null));
                                } else {
                                    ty1Var5.setHintText(wi6.M0(2131745853, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                ty1 ty1Var6 = this.F0;
                                if (z7) {
                                    ty1Var6.s(wi6.M0(2131752248, "ChannelSilentBroadcast"), z);
                                } else {
                                    ty1Var6.s(wi6.M0(2131752415, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(wi6.M0(2131743405, null));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        sx1 sx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            z1d z1dVar = this.S1;
            if (z1dVar != null) {
                z1dVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - bm.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.O7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            int i2 = 0;
            if (i == 2) {
                kfa kfaVar = this.J0;
                kfaVar.setAlpha(f);
                kfaVar.setScaleX(bm.V1(0.5f, 1.0f, f));
                kfaVar.setScaleY(bm.V1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                kfaVar.setVisibility(i2);
            } else if (i == 3) {
                float V1 = bm.V1(1.0f, 0.79f, f);
                sx1 sx1Var2 = this.p2;
                sx1Var2.setScaleX(V1);
                sx1Var2.setScaleY(bm.V1(1.0f, 0.79f, f));
                float V12 = bm.V1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(V12);
                imageView.setScaleY(bm.V1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                cy1 cy1Var = this.K0;
                if (cy1Var != null) {
                    cy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean y0(Canvas canvas, upc upcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.E7.e(this.F0.canScrollVertically(-1));
        float e2 = this.F7.e(this.F0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) upcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + bm.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) upcVar.run()).booleanValue();
        canvas.save();
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.C7;
        Paint paint = this.B7;
        Matrix matrix = this.D7;
        if (i > 0) {
            RectF rectF = bm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - bm.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(5.0f), this.F0.getY() + this.I2 + bm.M(13.0f));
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
            RectF rectF2 = bm.P;
            rectF2.set(this.F0.getX() - bm.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - bm.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + bm.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + bm.M(2.0f) + 1.0f);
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

    public final void y1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sy3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void y2(int i) {
        ImageView imageView;
        dy1 dy1Var;
        int M;
        dy1 dy1Var2;
        wx1 wx1Var;
        cq3 cq3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.i7 = i;
        if (this.F0 != null) {
            fc7 fc7Var = this.O2;
            if (fc7Var == null || fc7Var.B5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                cy1 cy1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.R7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, cy1Var.l() - bm.M(44.0f)) + bm.M(f);
                } else if ((i != 1 && i != 2) || (this.l1 && (cq3Var = this.j1) != null && cq3Var.r())) {
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 != null && dy1Var3.getTag() != null) {
                        layoutParams.rightMargin = bm.M(50.0f);
                    } else {
                        layoutParams.rightMargin = bm.M(2.0f);
                    }
                } else {
                    wx1 wx1Var2 = this.m2;
                    if (wx1Var2 != null && wx1Var2.getVisibility() == 0 && (dy1Var2 = this.y2) != null && dy1Var2.getVisibility() == 0 && (wx1Var = this.g2) != null && wx1Var.getVisibility() == 0) {
                        M = bm.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        wx1 wx1Var3 = this.m2;
                        if ((wx1Var3 != null && wx1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((dy1Var = this.y2) != null && dy1Var.getTag() != null))) {
                            M = bm.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = bm.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = bm.M(48.0f) + M;
                    }
                }
                if (k0() && this.u3) {
                    ty1 ty1Var = this.F0;
                    if (ty1Var == null) {
                        view = null;
                    } else {
                        view = (View) ty1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        sx1 sx1Var = this.p2;
                        if (sx1Var != null && sx1Var.getWidth() > 0 && view.getParent() == sx1Var.getParent() && aVar.getParent() == sx1Var) {
                            M2 = Math.max(bm.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + sx1Var.getLeft())) - bm.O(41.0f)) - bm.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(bm.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - bm.O(41.0f)) - bm.M(8.0f))));
                        } else {
                            M2 = bm.M(28.0f);
                        }
                    } else {
                        M2 = bm.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cy1Var.l() - bm.M(44.0f)));
                cy1 cy1Var2 = this.u2;
                if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - bm.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                sx1 sx1Var2 = this.f1;
                if (sx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var2.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = o40.d(44.0f, cy1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean z(boolean z) {
        if (SystemClock.uptimeMillis() >= this.z7 && !z && this.Q3 == null && !X0() && !N2()) {
            return false;
        }
        return true;
    }

    public final void z0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.z0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public final void z1() {
        a2(false, true, false, true);
        i2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        ay1 ay1Var = this.c1;
        if (ay1Var != null) {
            ay1Var.setVisibility(0);
        }
        this.Z2 = true;
        Y0();
        G();
        Q0();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void z2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.z2(boolean):void");
    }

    @Override
    public zw3 getEditField() {
        return this.F0;
    }

    @Override
    public zv1 getParentFragment() {
        return this.E3;
    }

    public void Y0() {
    }

    public void F0(Menu menu) {
    }

    public void f1(float f) {
    }

    public void h1(int i, int i2) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
