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
public class ChatActivityEnterView extends FrameLayout implements kp7, qpa, m7b, yhb, v94, tqb {
    public static long e8;
    public static final int f8 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public zy1 A5;
    public int A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public int B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public boolean C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public q49 D5;
    public ey1 D6;
    public boolean D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final by1 E2;
    public final zv1 E3;
    public Drawable E4;
    public q49 E5;
    public long E6;
    public pz E7;
    public float F;
    public ty1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public bw5 F7;
    public float G;
    public final b02 G0;
    public r53 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public ei5 G6;
    public int G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public boolean H6;
    public int H7;
    public float I;
    public ix1 I0;
    public boolean I1;
    public int I2;
    public s67 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public zj6 I7;
    public float J;
    public final f7a J0;
    public boolean J1;
    public qd9 J2;
    public s67 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public long J7;
    public boolean K;
    public final cy1 K0;
    public lm0 K1;
    public Editable K2;
    public ov1 K3;
    public final wqb K4;
    public float K5;
    public final RectF K6;
    public float K7;
    public TLRPC.UserFull L;
    public int L0;
    public jm0 L1;
    public boolean L2;
    public s67 L3;
    public final boolean L4;
    public hya L5;
    public no3 L6;
    public final Paint L7;
    public ei5 M;
    public r87 M0;
    public jm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ey1 M4;
    public float M5;
    public final RectF M6;
    public final LinearGradient M7;
    public ei5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final rx1 N4;
    public long N5;
    public drc N6;
    public final Matrix N7;
    public ei5 O;
    public oy1 O0;
    public float O1;
    public s67 O2;
    public xz1 O3;
    public final rx1 O4;
    public Bitmap O5;
    public final RectF O6;
    public final mn O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public pz1 P3;
    public final rx1 P4;
    public float P5;
    public String P6;
    public final mn P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final rx1 Q4;
    public float Q5;
    public long Q6;
    public z5d Q7;
    public int R;
    public final ux1 R0;
    public final int[] R1;
    public sz1 R2;
    public String R3;
    public final rx1 R4;
    public float R5;
    public qw3 R6;
    public u02 R7;
    public k5 S;
    public final ImageView S0;
    public frc S1;
    public TLRPC.ChatFull S2;
    public s67 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public final w94 S7;
    public boolean T;
    public wx1 T0;
    public boolean T1;
    public boolean T2;
    public qhc T3;
    public long T4;
    public float T5;
    public boolean T6;
    public final fn0 T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public float U6;
    public final fn0 U7;
    public hb V;
    public mz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public ValueAnimator V6;
    public final fn0 V7;
    public ix1 W;
    public AnimatorSet W0;
    public final kd W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public byte W6;
    public float W7;
    public boolean X0;
    public long X1;
    public boolean X2;
    public s67 X3;
    public float X4;
    public boolean X5;
    public boolean X6;
    public float X7;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public final Paint Y5;
    public int Y6;
    public float Y7;
    public d02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public boolean Z5;
    public final ow1 Z6;
    public final int[] Z7;
    public int a;
    public vj1 a0;
    public final a a1;
    public zz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public final ow1 a6;
    public final ey1 a7;
    public final int[] a8;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final rpa b2;
    public s67 b3;
    public boolean b4;
    public float b5;
    public float b6;
    public ValueAnimator b7;
    public boolean b8;
    public a8 c;
    public NumberTextView c0;
    public final ay1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public boolean c7;
    public int c8;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public q49 d7;
    public int d8;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final qrb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public j53 f0;
    public sx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public sjc g1;
    public final wx1 g2;
    public AnimatorSet g3;
    public final ey1 g4;
    public boolean g5;
    public boolean g6;
    public final int[] g7;
    public float h;
    public boolean h0;
    public t49 h1;
    public final id h2;
    public AnimatorSet h3;
    public final gg0 h4;
    public long h5;
    public boolean h6;
    public boolean h7;
    public boolean i0;
    public m89 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final qy1 i4;
    public boolean i5;
    public boolean i6;
    public ix1 i7;
    public String j0;
    public io3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public uc j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public boolean k7;
    public dw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public final ow1 l7;
    public eq0 m0;
    public boolean m1;
    public wx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public final mn m7;
    public float n;
    public ry1 n0;
    public boolean n1;
    public final sx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public final Rect n6;
    public final mn n7;
    public dq0 o0;
    public boolean o1;
    public final sx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public boolean o6;
    public final dc o7;
    public boolean p0;
    public Drawable p1;
    public final sx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public final ow1 p6;
    public boolean p7;
    public vaa q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public a8 q6;
    public boolean q7;
    public float r;
    public jy1 r0;
    public wqc r1;
    public rm9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public ArrayList r6;
    public final do2[] r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public boolean s6;
    public long s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public View t6;
    public byte t7;
    public int u0;
    public float u1;
    public cy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public byte u7;
    public ow1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public boolean v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public jz1 w2;
    public boolean w3;
    public boolean w4;
    public jm0 w5;
    public boolean w6;
    public long w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public jm0 x5;
    public rx4 x6;
    public Paint x7;
    public float y;
    public boolean y0;
    public float y1;
    public dy1 y2;
    public boolean y3;
    public final g y4;
    public final jh5 y5;
    public ed y6;
    public Paint y7;
    public boolean z0;
    public float z1;
    public wx1 z2;
    public boolean z3;
    public final qo z4;
    public boolean z5;
    public zo3 z6;
    public boolean z7;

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
        public final gl0 h;
        public float h0;
        public float i0;
        public final gl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            gl0 gl0Var = new gl0(11, 360928);
            this.h = gl0Var;
            gl0 gl0Var2 = new gl0(12, 360928);
            this.n = gl0Var2;
            this.r = hm.N(41.0f);
            this.s = hm.L(30.0f);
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
            lkc.l(this, mVar);
            gl0Var.a = hm.L(47.0f);
            gl0Var.b = hm.L(55.0f);
            gl0Var.b();
            gl0Var2.a = hm.L(47.0f);
            gl0Var2.b = hm.L(55.0f);
            gl0Var2.b();
            float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.F = scaledTouchSlop * scaledTouchSlop;
            j();
        }

        public static float c(float f) {
            if (f < 0.0f) {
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
                return yqb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return bq1.v(i, i, i, 1.0f);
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
            wqb wqbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231512).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = brb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(this, mutate, i, wqbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231520).mutate();
            chatActivityEnterView.E4 = mutate2;
            asb.x(this, mutate2, i, wqbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232711).mutate();
            chatActivityEnterView.F4 = mutate3;
            asb.x(this, mutate3, i, wqbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231511).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = brb.Nl;
            asb.x(this, mutate4, i2, wqbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231519).mutate();
            chatActivityEnterView.C4 = mutate5;
            asb.x(this, mutate5, i2, wqbVar, mode);
        }

        public final void d(Canvas canvas, Drawable drawable, Drawable drawable2, float f, int i) {
            float f2;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            if (drawable == chatActivityEnterView.F4) {
                f2 = (this.d0 * 0.1f) + 1.0f;
            } else {
                f2 = 1.0f;
            }
            int i2 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            if (i2 != 0) {
                canvas.save();
                canvas.scale(f2, f2, drawable.getBounds().exactCenterX(), drawable.getBounds().exactCenterY());
            }
            b();
            if (f != 0.0f && f != 1.0f && drawable2 != null) {
                canvas.save();
                canvas.scale(f, f, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                float f3 = i;
                drawable.setAlpha((int) (f3 * f));
                drawable.draw(canvas);
                canvas.restore();
                canvas.save();
                float f4 = 1.0f - f;
                canvas.scale(f4, f4, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                drawable2.setAlpha((int) (f3 * f4));
                drawable2.draw(canvas);
                canvas.restore();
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
            if (i2 != 0) {
                canvas.restore();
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
            float min = Math.min(measuredHeight - y, hm.L(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float N = hm.N(19.0f);
            float[] fArr = this.a0;
            boolean I0 = chatActivityEnterView.I0(fArr);
            int[] iArr8 = this.V;
            if (I0) {
                getLocationInWindow(iArr8);
                f4 = fArr[0] - iArr8[0];
                float f18 = fArr[1] - iArr8[1];
                N = fArr[2];
                f5 = f18;
                z = true;
            } else {
                if (aVar != null && aVar.getWidth() > 0) {
                    getLocationInWindow(iArr8);
                    aVar.getLocationInWindow(this.W);
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - hm.N(3.0f)) - N;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - hm.N(3.0f)) - N;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * hm.R1(f3, N, f19);
            float R1 = hm.R1(f, f4, f19);
            float R12 = hm.R1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = yqb.B(k2, 0.09f, 1.0f, hm.R1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float L = hm.L(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = hm.R1(R1 - (f21 * 0.35f), x2 - L, g(f22));
            } else {
                f6 = B;
                cos = x2 - (L * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float R13 = hm.R1(R12, f17, g);
            float min2 = Math.min(hm.R1((R1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (hm.L(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, R13 - f23, cos, R13 + f23);
            int f24 = co2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.J0(brb.Uf), chatActivityEnterView.J0(brb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(R1, R12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(hm.N(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f26 = R1 - f25;
                if (f26 <= 0.0f) {
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                    f7 = R1;
                    f8 = R12;
                } else {
                    double i2 = (Utilities.i(1.0f - (((f26 - f23) - f21) / (f23 + f21)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i2);
                    double radians2 = (float) Math.toRadians(i2);
                    float cos2 = (((float) Math.cos(radians2)) * f23) + f25;
                    float sin = R13 - (((float) Math.sin(radians2)) * f23);
                    f8 = R12;
                    float sin2 = (((float) Math.sin(radians2)) * f23) + R13;
                    double d = radians;
                    float cos3 = R1 - (((float) Math.cos(d)) * f21);
                    iArr3 = iArr7;
                    float sin3 = f8 - (((float) Math.sin(d)) * f21);
                    f7 = R1;
                    float sin4 = (((float) Math.sin(d)) * f21) + f8;
                    float f27 = (cos2 + cos3) / 2.0f;
                    float f28 = (R13 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f29 = f28 - max2;
                    iArr2 = iArr6;
                    path2.cubicTo(hm.R1(cos2, f27, 0.55f), hm.R1(sin, f29, 0.9f), hm.R1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(hm.R1(f27, cos3, 0.3f), f29, hm.R1(cos3, f27, 0.55f), hm.R1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(hm.R1(cos3, f27, 0.55f), hm.R1(sin4, f30, 0.9f), hm.R1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(hm.R1(f27, cos2, 0.3f), f30, hm.R1(cos2, f27, 0.55f), hm.R1(sin2, f30, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr2 = iArr6;
                iArr3 = iArr7;
                f7 = R1;
                f8 = R12;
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
                m89 m89Var = chatActivityEnterView.i1;
                m89Var.Q.set(rectF);
                m89Var.R = -1.0f;
                m89Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                m89 m89Var2 = chatActivityEnterView.i1;
                m89Var2.Q.set(rectF2);
                m89Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                m89Var2.invalidate();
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
                canvas2.save();
                float centerX = f10 - drawable.getBounds().centerX();
                float f32 = f9 - f2;
                if (z) {
                    float f33 = (fArr[3] - iArr8[0]) - drawable.getBounds().left;
                    float f34 = (fArr[4] - iArr8[1]) - drawable.getBounds().top;
                    f13 = f19;
                    centerX = hm.R1(centerX, f33, f13);
                    f32 = hm.R1(f32, f34, f13);
                } else {
                    f13 = f19;
                }
                canvas2.translate(centerX, f32);
                f12 = 1.0f;
                this.d0 = Math.min(this.d0, 1.0f - f13);
                d(canvas2, drawable, drawable2, this.f, (int) (f11 * 255.0f));
                canvas.restore();
            } else {
                f12 = 1.0f;
            }
            if (f14 >= f12) {
                m89 m89Var3 = chatActivityEnterView.i1;
                m89Var3.Q.set(rectF2);
                m89Var3.R = f12;
                m89Var3.invalidate();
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
            chatActivityEnterView.Z0();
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
            int i = brb.Uf;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(co2.p(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(co2.p(chatActivityEnterView.J0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > hm.L(140.0f)) {
                measuredWidth = hm.L(140.0f);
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
        public hg0 J;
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
            if (hm.q.x <= hm.L(320.0f)) {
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
            textPaint.setTextSize(hm.L(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            mk9.p(textPaint2, hm.L(15.0f));
            int i = brb.Nl;
            int i2 = ChatActivityEnterView.f8;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(hm.N(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = nd6.M0(2131745009, null);
            this.d = M0;
            String M02 = nd6.M0(2131752538, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = brb.eg;
            int i2 = ChatActivityEnterView.f8;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = brb.dg;
            int J02 = chatActivityEnterView.J0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(J02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            hg0 h0 = brb.h0(hm.L(60.0f), 0, co2.p(chatActivityEnterView.J0(i3), 26));
            this.J = h0;
            h0.setCallback(this);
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
            hg0 hg0Var = this.J;
            if (hg0Var != null) {
                hg0Var.jumpToCurrentState();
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
            float L;
            float f4;
            float f5;
            float f6;
            Canvas canvas2;
            int i;
            float f7;
            float L2;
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
                    int L3 = hm.L(16.0f) + staticLayout.getWidth();
                    if (hm.B(chatActivityEnterView.J0(brb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        J0 = lVar.s.getColor();
                    } else {
                        J0 = chatActivityEnterView.J0(brb.eg);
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
                        this.w = hm.L(16.0f);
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
                            this.w = (-hm.L(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int L4 = hm.L(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
                    int measuredWidth = (int) ((getMeasuredWidth() - this.h) / 2.0f);
                    if (z) {
                        float primaryHorizontal = this.E.getPrimaryHorizontal(i4);
                        f2 = (L4 + primaryHorizontal) - measuredWidth;
                        f3 = primaryHorizontal;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float f10 = L4;
                    float f11 = this.w;
                    float f12 = this.n;
                    float L5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + hm.L(16.0f);
                    if (z) {
                        L = 0.0f;
                    } else {
                        L = this.n * hm.L(12.0f);
                    }
                    if (this.n != 1.0f) {
                        int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                        if (chatActivityEnterView.z7) {
                            paint = chatActivityEnterView.x7;
                        } else {
                            paint = null;
                        }
                        if (paint != null) {
                            f5 = 16.0f;
                            i = measuredWidth;
                            f6 = 1.0f;
                            f7 = L5;
                            i2 = translationX;
                            f8 = 4.0f;
                            f4 = L;
                            canvas2 = canvas;
                            i3 = canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                        } else {
                            i2 = translationX;
                            f5 = 16.0f;
                            f6 = 1.0f;
                            f8 = 4.0f;
                            f4 = L;
                            i = measuredWidth;
                            f7 = L5;
                            canvas2 = canvas;
                            i3 = -1;
                        }
                        canvas2.save();
                        d02 d02Var = chatActivityEnterView.Z0;
                        if (d02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = d02Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + hm.L(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - hm.L(f9)) + i2, f4);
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
                        f4 = L;
                        f5 = 16.0f;
                        f6 = 1.0f;
                        canvas2 = canvas;
                        i = measuredWidth;
                        f7 = L5;
                    }
                    float measuredHeight = (getMeasuredHeight() - this.F.getHeight()) / 2.0f;
                    if (!z) {
                        measuredHeight -= hm.L(12.0f) - f4;
                        L2 = i;
                    } else {
                        L2 = (f7 + f3) - (hm.L(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) L2, (int) measuredHeight, (int) (this.F.getWidth() + L2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-hm.L(f5), -hm.L(f5));
                    if (this.n > 0.0f) {
                        this.J.setBounds((getMeasuredWidth() / 2) - L3, (getMeasuredHeight() / 2) - L3, (getMeasuredWidth() / 2) + L3, (getMeasuredHeight() / 2) + L3);
                        this.J.draw(canvas2);
                        canvas2.save();
                        canvas2.translate(L2, measuredHeight);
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
                    path.setLastPoint(hm.N(2.5f), f - hm.N(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(hm.N(2.5f), hm.N(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(hm.N(4.0f), f2 - hm.N(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(hm.N(4.0f), hm.N(5.0f) + f2);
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
                        xz1Var.H1(5, 0, i, chatActivityEnterView.w7, 0L, true);
                        cy1 cy1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.w7 = 0L;
                        cy1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.v0(0);
                        MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    iu6 d0 = iu6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    zv1 zv1Var = chatActivityEnterView.E3;
                    if (zv1Var != null && zv1Var.x4) {
                        j = zv1Var.c();
                    }
                    d0.E1(j2, j, null);
                    chatActivityEnterView.H2(2, true);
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
            if (this.J != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
            return true;
        }
    }

    public ChatActivityEnterView(Activity activity, rpa rpaVar, zv1 zv1Var, boolean z, wqb wqbVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        xz1 xz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i5 = aec.t0;
        this.R = i5;
        this.S = k5.a(i5);
        this.U = 1;
        this.d0 = -1;
        this.c8 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new ow1(this, (byte) 29);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new kd(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = hm.L(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ey1(this, (byte) 0);
        this.h4 = new gg0(this);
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
        this.y5 = new jh5((byte) 15);
        this.Y5 = new Paint(2);
        this.a6 = new ow1(this, (byte) 9);
        this.d6 = 1.0f;
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.h6 = true;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.n6 = new Rect();
        this.p6 = new ow1(this, (byte) 14);
        this.s6 = true;
        this.A6 = -1;
        this.I6 = new int[2];
        this.J6 = new int[2];
        this.K6 = new RectF();
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Z6 = new ow1(this, (byte) 20);
        this.a7 = new ey1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new ow1(this, (byte) 26);
        r53 r53Var = r53.h;
        this.m7 = new mn(this, 0L, 280L, r53Var);
        this.n7 = new mn(this, 0L, 280L, r53Var);
        this.o7 = new dc(this, (byte) 2);
        this.r7 = new do2[1];
        this.d8 = 1;
        this.G7 = -1;
        Paint paint = new Paint(1);
        this.L7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.M7 = linearGradient;
        this.N7 = new Matrix();
        this.O7 = new mn(this, 0L, 280L, r53Var);
        this.P7 = new mn(this, 0L, 280L, r53Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        r53 r53Var2 = fc2.V;
        this.S7 = new w94(0, this, r53Var2, 250L);
        this.T7 = new fn0(1, this, r53Var2, 250L, false);
        this.U7 = new fn0(2, this, r53Var, 320L, false);
        this.V7 = new fn0(3, this, r53Var, 320L, false);
        this.Z7 = new int[2];
        this.a8 = new int[2];
        this.K4 = wqbVar;
        this.L4 = z;
        if (z && !hm.E && (zv1Var == null || !zv1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(brb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        op7.f(this.R).b(this, op7.l2);
        op7.f(this.R).b(this, op7.o2);
        op7.f(this.R).b(this, op7.p2);
        op7.f(this.R).b(this, op7.m2);
        op7.f(this.R).b(this, op7.X5);
        op7.f(this.R).b(this, op7.b4);
        op7.f(this.R).b(this, op7.n2);
        op7.f(this.R).b(this, op7.k2);
        op7.f(this.R).b(this, op7.s);
        op7.f(this.R).b(this, op7.r2);
        op7.f(this.R).b(this, op7.t2);
        op7.f(this.R).b(this, op7.e2);
        op7.f(this.R).b(this, op7.z0);
        op7.f(this.R).b(this, op7.K);
        op7.f(this.R).b(this, op7.n1);
        op7.f(this.R).b(this, op7.s2);
        op7.f(this.R).b(this, op7.S2);
        op7.f(this.R).b(this, op7.Z2);
        op7.f(this.R).b(this, op7.i5);
        op7.f(this.R).b(this, op7.R3);
        op7.e().b(this, op7.l4);
        this.D3 = activity;
        this.E3 = zv1Var;
        if (zv1Var != null) {
            this.v3 = zv1Var.getClassGuid();
        }
        this.b2 = rpaVar;
        this.c2 = rpaVar;
        rpaVar.setDelegate(this);
        this.q3 = ye7.f1().getBoolean("send_by_enter", false);
        sx1 sx1Var = new sx1(this, activity, (byte) 0);
        this.o2 = sx1Var;
        sx1Var.setClipChildren(false);
        sx1Var.setClipToPadding(false);
        sx1Var.setPadding(0, hm.L(1.0f), 0, 0);
        addView(sx1Var, dve.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        sx1 sx1Var2 = new sx1(this, activity, (byte) 1);
        this.n2 = sx1Var2;
        sx1Var2.setClipChildren(false);
        sx1Var.addView(sx1Var2, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ux1 ux1Var = new ux1(this, activity);
        this.R0 = ux1Var;
        ux1Var.setContentDescription(nd6.M0(2131754880, null));
        ux1Var.setFocusable(true);
        int L = hm.L(7.5f);
        ux1Var.setPadding(L, L, L, L);
        int i6 = brb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(ux1Var, i6, wqbVar, mode);
        int i7 = brb.i6;
        int J0 = J0(i7);
        int L2 = hm.L(1.0f);
        int L3 = hm.L(3.0f);
        ux1Var.setBackground(brb.W(hm.L(19.0f), J0, L2, L3, L2, L3));
        ux1Var.setOnClickListener(new sw1(this, (byte) 3));
        sx1Var2.addView(ux1Var, dve.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        Q1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231790);
        asb.s(imageView, i6, wqbVar, mode);
        int J02 = J0(i7);
        int L4 = hm.L(1.0f);
        int L5 = hm.L(3.0f);
        imageView.setBackground(brb.W(hm.L(19.0f), J02, L4, L5, L4, L5));
        imageView.setVisibility(8);
        imageView.setContentDescription(nd6.M0(2131753999, null));
        imageView.setOnClickListener(new tc1(this, wqbVar, (byte) 10));
        sx1Var2.addView(imageView, dve.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (zv1Var != null) {
                i2 = zv1Var.g4;
            } else {
                i2 = -1;
            }
            qrb qrbVar = new qrb((byte) 3, activity, this);
            this.e2 = qrbVar;
            qrbVar.setOrientation(0);
            qrbVar.setEnabled(false);
            qrbVar.setClipChildren(false);
            sx1Var2.addView(qrbVar, dve.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i2 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                j53 j53Var = new j53(activity, 2131231514, i6);
                this.f0 = j53Var;
                imageView2.setImageDrawable(j53Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i3 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i3 = 2131754903;
                }
                imageView2.setContentDescription(nd6.M0(i3, str));
                asb.s(imageView2, i6, wqbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                hg0 f0 = brb.f0(J0(i7), 1, -1);
                wrb M = asb.M(i7);
                imageView2.setBackground(f0);
                asb.j(imageView2, f0, null, M, wqbVar);
                if (this.W2 && ((xz1Var = this.O3) == null || !xz1Var.V())) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                imageView2.setVisibility(i4);
                qrbVar.addView(imageView2, dve.o(44, 44));
                imageView2.setOnClickListener(new vx1(this, zv1Var, activity));
            }
            wx1 wx1Var = new wx1(this, activity, (byte) 0);
            this.g2 = wx1Var;
            wx1Var.setScaleType(scaleType);
            asb.s(wx1Var, i6, wqbVar, PorterDuff.Mode.MULTIPLY);
            wx1Var.setImageResource(2131232192);
            hg0 f02 = brb.f0(J0(i7), 1, -1);
            wrb M2 = asb.M(i7);
            wx1Var.setBackground(f02);
            asb.j(wx1Var, f02, null, M2, wqbVar);
            sx1Var2.addView(wx1Var, dve.e(44, 44, 85));
            wx1Var.setOnClickListener(new sw1(this, (byte) 4));
            wx1Var.setContentDescription(nd6.M0(2131754917, null));
            D2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        id idVar = new id(activity);
        this.h2 = idVar;
        imageView3.setImageDrawable(idVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView3, i6, wqbVar, mode2);
        hg0 f03 = brb.f0(J0(i7), 1, hm.L(16.0f));
        wrb M3 = asb.M(i7);
        imageView3.setBackground(f03);
        asb.j(imageView3, f03, null, M3, wqbVar);
        sx1Var.addView(imageView3, dve.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(nd6.M0(2131755003, null));
        s1f.a(imageView3);
        imageView3.setOnClickListener(new sw1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231561);
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, i6, wqbVar, mode2);
        hg0 f04 = brb.f0(J0(i7), 1, hm.L(16.0f));
        wrb M4 = asb.M(i7);
        imageView4.setBackground(f04);
        asb.j(imageView4, f04, null, M4, wqbVar);
        sx1Var.addView(imageView4, dve.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(nd6.M0(2131753994, null));
        s1f.a(imageView4);
        imageView4.setOnClickListener(new sw1(this, (byte) 10));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(2131232710);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        asb.s(imageView5, brb.Yl, wqbVar, mode);
        sx1Var.addView(imageView5, dve.e(44, 44, 85));
        sx1 sx1Var3 = new sx1(this, activity, (byte) 2);
        this.p2 = sx1Var3;
        sx1Var3.setClipChildren(false);
        sx1Var3.setClipToPadding(false);
        sx1Var.addView(sx1Var3, dve.e(100, 44, 85));
        a aVar = new a(this, activity, wqbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        sx1Var3.addView(aVar, dve.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231511).mutate();
        this.B4 = mutate;
        asb.x(this, mutate, i6, wqbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231519).mutate();
        this.C4 = mutate2;
        asb.x(this, mutate2, i6, wqbVar, mode2);
        ay1 ay1Var = new ay1(this, activity);
        this.c1 = ay1Var;
        ay1Var.setImportantForAccessibility(2);
        int L6 = hm.L(10.0f);
        ay1Var.setPadding(L6, L6, L6, L6);
        aVar.addView(ay1Var, dve.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? zk2Var = new zk2();
        this.E2 = zk2Var;
        imageView6.setImageDrawable(zk2Var);
        imageView6.setContentDescription(nd6.M0(2131752538, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        hg0 f05 = brb.f0(J0(i7), 1, -1);
        wrb M5 = asb.M(i7);
        imageView6.setBackground(f05);
        asb.j(imageView6, f05, null, M5, wqbVar);
        sx1Var3.addView(imageView6, dve.e(44, 44, 85));
        imageView6.setOnClickListener(new sw1(this, (byte) 12));
        if (c()) {
            i = 2131231516;
        } else {
            i = 2131232711;
        }
        cy1 cy1Var = new cy1(this, activity, i, wqbVar);
        this.K0 = cy1Var;
        cy1Var.setVisibility(4);
        cy1Var.setContentDescription(nd6.M0(2131745336, null));
        cy1Var.setSoundEffectsEnabled(false);
        cy1Var.setScaleX(0.1f);
        cy1Var.setScaleY(0.1f);
        cy1Var.setAlpha(0.0f);
        sx1Var3.addView(cy1Var, dve.e(100, 44, 85));
        cy1Var.setOnClickListener(new sw1(this, (byte) 16));
        cy1Var.setOnLongClickListener(new qw1(this, (byte) 1));
        if (hm.A1()) {
            sx1Var3.setOnLongClickListener(new qw1(this, (byte) 1));
        }
        f7a f7aVar = new f7a(activity, wqbVar);
        this.J0 = f7aVar;
        f7aVar.setVisibility(4);
        f7aVar.setOnClickListener(new sw1(this, (byte) 19));
        sx1Var3.addView(f7aVar, dve.e(44, 44, 85));
        b02 b02Var = new b02(activity);
        yoa yoaVar = (yoa) b02Var.c;
        this.G0 = b02Var;
        yoaVar.setTextSize(16);
        b02Var.invalidate();
        b02Var.setVisibility(4);
        b02Var.setSoundEffectsEnabled(false);
        b02Var.setScaleX(0.1f);
        b02Var.setScaleY(0.1f);
        b02Var.setAlpha(0.0f);
        b02Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        yoaVar.setGravity(21);
        b02Var.invalidate();
        yoaVar.setTextColor(J0(i6));
        b02Var.invalidate();
        sx1Var3.addView(b02Var, dve.e(74, 44, 85));
        b02Var.setOnClickListener(new sw1(this, (byte) 22));
        b02Var.setOnLongClickListener(new qw1(this, (byte) 0));
        SharedPreferences e1 = ye7.e1();
        this.m3 = e1.getInt("kbd_height", hm.L(200.0f));
        this.n3 = e1.getInt("kbd_height_land3", hm.L(200.0f));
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

    public static int V2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float W2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int X2(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static float Z2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return yqb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float a3(float f, float f2, float f3, float f4, float f5, float f6) {
        return yqb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public s67 getThreadMessage() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        s67 s67Var;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && (s67Var = zv1Var.m4) != null) {
            return s67Var.e1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.x4) {
            return this.F3 + "_" + zv1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        hn hnVar;
        Collections.sort(arrayList, iu6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qp4.a(charSequence, false));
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
                            lbc lbcVar = new lbc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(lbcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            lbc lbcVar2 = new lbc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(lbcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            tpb tpbVar = new tpb(obj2, 0);
                            int i7 = messageEntity.offset;
                            iu6.f(tpbVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                tpb tpbVar2 = new tpb(obj3, 0);
                                int i8 = messageEntity.offset;
                                iu6.f(tpbVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                tpb tpbVar3 = new tpb(obj4, 0);
                                int i9 = messageEntity.offset;
                                iu6.f(tpbVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                tpb tpbVar4 = new tpb(obj5, 0);
                                int i10 = messageEntity.offset;
                                iu6.f(tpbVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                tpb tpbVar5 = new tpb(obj6, 0);
                                int i11 = messageEntity.offset;
                                iu6.f(tpbVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                kbc kbcVar = new kbc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(kbcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                qp4 qp4Var = new qp4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(qp4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                tpb tpbVar6 = new tpb(obj8, 0);
                                int i16 = messageEntity.offset;
                                iu6.f(tpbVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    hnVar = new hn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    hnVar = new hn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hnVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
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
                        g49.e(spannableStringBuilder, i21, i24, z4);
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
                g49.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = uw3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                fd4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ei5 ei5Var) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            ei5Var.l(zv1Var.L);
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
        b02 b02Var = this.G0;
        b02Var.setVisibility(i);
        if (z) {
            if (b02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = hm.L(f);
        } else {
            i2 = 0;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, hm.L(9.0f), i2, hm.L(10.0f));
        }
    }

    public final boolean A() {
        sz1 C = C();
        if (!TextUtils.equals(C.a, this.R2.a) || !iu6.M(this.R2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final void A0(boolean z) {
        wx1 wx1Var = this.g2;
        if (wx1Var != null) {
            wx1Var.invalidate();
        }
        qrb qrbVar = this.e2;
        if (qrbVar != null && !this.N2 && !this.u3 && !S2() && this.Q3 == null) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null || ty1Var.length() <= 0) {
                this.J7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    w2();
                }
                z1();
                this.y = 0.0f;
                this.K7 = hm.L(8.0f);
                w2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hm.L(8.0f), 0.0f);
                ofFloat.addUpdateListener(new tw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(qrbVar, this.O4, 1.0f), ofFloat, y());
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
                animatorSet.setInterpolator(r53.h);
                animatorSet.start();
            }
        }
    }

    public final void A1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                uw3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void A2() {
        boolean z;
        ty1 ty1Var = this.F0;
        boolean z2 = false;
        if (ty1Var != null && ty1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        f2(z);
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        m2(z2);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        sx1 sx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            frc frcVar = this.S1;
            if (frcVar != null) {
                frcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.Z5 && (sx1Var = this.f1) != null && sx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - hm.L(44.0f));
                }
                this.b6 = f3;
                this.D2.setTranslationY(f3 + this.c6 + this.Y7);
            }
            R();
            S();
        } else if (i == 1) {
            R();
            S();
        } else {
            int i2 = 0;
            if (i == 2) {
                f7a f7aVar = this.J0;
                f7aVar.setAlpha(f);
                f7aVar.setScaleX(hm.R1(0.5f, 1.0f, f));
                f7aVar.setScaleY(hm.R1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                f7aVar.setVisibility(i2);
            } else if (i == 3) {
                float R1 = hm.R1(1.0f, 0.79f, f);
                sx1 sx1Var2 = this.p2;
                sx1Var2.setScaleX(R1);
                sx1Var2.setScaleY(hm.R1(1.0f, 0.79f, f));
                float R12 = hm.R1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(R12);
                imageView.setScaleY(hm.R1(0.79f, 1.0f, f));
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

    public final fz1 B0(s67 s67Var, boolean z) {
        CharSequence textToUse;
        ?? s67Var2 = new s67(s67Var.K1, s67Var.k, true, true);
        if (z) {
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                textToUse = "";
            } else {
                textToUse = ty1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            s67.b(spannableStringBuilder, Y, true, true, false, true, 0);
            s67Var2.z = s67.A5(uw3.m(spannableStringBuilder, brb.o2.getFontMetricsInt(), false, null, 0), Y, brb.o2.getFontMetricsInt(), false);
        }
        return s67Var2;
    }

    public final void B1() {
        c2(false, true, false, true);
        k2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        ay1 ay1Var = this.c1;
        if (ay1Var != null) {
            ay1Var.setVisibility(0);
        }
        this.Z2 = true;
        Z0();
        F();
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

    public final void B2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = hm.R1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        ux1 ux1Var = this.R0;
        ux1Var.setScaleX(this.r * this.h * f);
        ux1Var.setScaleY(this.r * this.h * f);
        ux1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final sz1 C() {
        CharSequence textToUse;
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            textToUse = "";
        } else {
            textToUse = ty1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {hm.m1(textToUse)};
        ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final void C0() {
        if (this.z6 == null && this.F0 != null) {
            zo3 zo3Var = new zo3(this.F0);
            this.z6 = zo3Var;
            zo3Var.C = true;
            zo3Var.D = true;
            zo3Var.F = 0.0f;
            zo3Var.E = hm.L(5.0f);
            db2 G0 = G0();
            if (G0 != null) {
                if (this.L6 == null) {
                    this.L6 = new no3();
                }
                if (G0.n == null) {
                    G0.n = new h11(this, G0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), hm.q.x);
            zo3 zo3Var2 = this.z6;
            int L = hm.L(160.0f);
            zo3Var2.getClass();
            hya hyaVar = zo3Var2.c;
            if (max > 0 && L > 0) {
                int L2 = (hm.L(4.0f) + max) * L;
                int[] iArr = zo3Var2.G;
                if (iArr == null || iArr.length < L2) {
                    try {
                        zo3Var2.G = new int[L2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(hm.L(24.0f), hm.L(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = zo3Var2.w;
                    int i2 = zo3Var2.x;
                    zo3Var2.w = 0;
                    zo3Var2.x = createBitmap.getHeight();
                    int f = zo3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = zo3Var2.i;
                        int i4 = i3 * 3;
                        hyaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    hyaVar.b(canvas, 1.0f);
                    hyaVar.a();
                    zo3Var2.k = 0;
                    zo3Var2.w = i;
                    zo3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void C1() {
        if (this.J1 || this.S1 != null) {
            hm.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            frc frcVar = this.S1;
            if (frcVar != null) {
                if (frcVar.c.hasFocus()) {
                    hm.t1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.Z5 = false;
            X1(false);
            u(0.0f);
            m89 m89Var = this.i1;
            if (m89Var != null) {
                m89Var.setVisibility(8);
            }
            t49 t49Var = this.h1;
            if (t49Var != null) {
                t49Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.b6 = 0.0f;
                lVar.setTranslationY(this.c6 + this.Y7);
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null) {
                hm.r(this.a6);
                cy1Var.setIconDimmed(false);
            }
        }
    }

    public final void C2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        s67 s67Var;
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
                ty1Var.r(charSequence, z);
                ty1 ty1Var2 = this.F0;
                String str3 = this.f;
                yu3 yu3Var = ty1Var2.v0;
                if (yu3Var != null) {
                    if (!nd6.a0 && z) {
                        z6 = true;
                    }
                    yu3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !U0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(nd6.M0(2131746916, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new do2(2131232249, 0), 1, 2, 0);
                this.F0.r(spannableStringBuilder, z);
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
                O2();
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.g4 == 8 && zv1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zv1Var != null) {
                    j = zv1Var.getMessagesController().N1(zv1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (zv1Var != null) {
                    i = zv1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(nd6.M0(2131742494, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(zv1Var.f4)) {
                        this.F0.setHintText(nd6.M0(2131752716, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(zv1Var.f4);
                    ty1 ty1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        ty1Var3.setHintText(nd6.M0(2131752785, null));
                    } else {
                        ty1Var3.setHintText(nd6.M0(2131752621, null));
                    }
                } else {
                    do2[] do2VarArr = this.r7;
                    if (z2) {
                        if (j > 0) {
                            a0 = h2b.T0(nd6.a0(null, null, 2131744024, nd6.E((int) j, ','), do2VarArr));
                        } else {
                            a0 = nd6.a0(null, null, 2131744025, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        do2 do2Var = do2VarArr[0];
                        if (do2Var != null) {
                            do2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(nd6.M0(2131752655, null));
                    } else {
                        s67 s67Var2 = this.I3;
                        if (s67Var2 != null && (replyMarkup2 = s67Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.r(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            ty1 ty1Var4 = this.F0;
                            if (this.P2) {
                                M0 = nd6.M0(2131752510, null);
                            } else {
                                M0 = nd6.M0(2131743551, null);
                            }
                            ty1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(h2b.Z0(false, nd6.a0(null, null, 2131743549, nd6.E((int) j, ',')), do2VarArr));
                            do2 do2Var2 = do2VarArr[0];
                            if (do2Var2 != null) {
                                do2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (s67Var = this.b3) != null && (replyMarkup = s67Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.r(this.b3.k.reply_markup.placeholder, z);
                        } else if (zv1Var != null && zv1Var.V7()) {
                            s67 s67Var3 = this.J3;
                            if (s67Var3 != null && (tL_forumTopic = s67Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.r(nd6.a0(null, null, 2131743548, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = ye7.t1(this.R).h4.f(zv1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.r(nd6.a0(null, null, 2131743548, str), z);
                            } else {
                                this.F0.r(nd6.M0(2131743551, null), z);
                            }
                        } else {
                            if (fh3.y(this.F3)) {
                                TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull O0 = ye7.t1(this.S.a).O0(-this.F3);
                                z4 = de2.V(N0);
                                if (!z4 && de2.M(N0, O0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(nd6.M0(2131745334, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User Y1 = ye7.t1(this.S.a).Y1(Long.valueOf(this.F3));
                            if (Y1 != null && Y1.bot_forum_view && !Y1.bot_forum_can_manage_topics && zv1Var != null && !zv1Var.x4) {
                                this.F0.setHintText(nd6.M0(2131745329, null));
                            } else if (zv1Var != null && zv1Var.k8() && !zv1Var.x4) {
                                if (zv1Var.m4 == null || !zv1Var.v4) {
                                    z5 = false;
                                }
                                ty1 ty1Var5 = this.F0;
                                if (z5) {
                                    ty1Var5.setHintText(nd6.M0(2131751938, null));
                                } else {
                                    ty1Var5.setHintText(nd6.M0(2131745958, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                ty1 ty1Var6 = this.F0;
                                if (z7) {
                                    ty1Var6.r(nd6.M0(2131752225, "ChannelSilentBroadcast"), z);
                                } else {
                                    ty1Var6.r(nd6.M0(2131752389, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(nd6.M0(2131743551, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        int i;
        fn0 fn0Var = this.T7;
        w94 w94Var = this.S7;
        if (z) {
            if (w94Var.h) {
                f = w94Var.g;
            } else {
                f = w94Var.f;
            }
            f2 = fn0Var.f ? 1.0f : 0.0f;
        } else {
            f = w94Var.f;
            f2 = fn0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final io3 D0() {
        io3 io3Var = this.j1;
        if (io3Var == null) {
            io3 io3Var2 = new io3(getContext(), new d(this));
            this.j1 = io3Var2;
            return io3Var2;
        }
        return io3Var;
    }

    public final void D1() {
        long j;
        int i;
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.setPlaying(false);
        }
        if (this.T3 != null) {
            xz1 xz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            xz1Var.H1(2, 0, i, this.w7, 0L, true);
            this.w7 = 0L;
            this.K0.setEffect(0L);
        } else {
            s67 s67Var = MediaController.z().v0;
            if (s67Var != null && s67Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (f21.a) {
                mk9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        iu6 d0 = iu6.d0(this.R);
        long j2 = this.F3;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.x4) {
            j = zv1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        P(true);
    }

    public final void D2(int i) {
        ImageView imageView;
        dy1 dy1Var;
        int L;
        dy1 dy1Var2;
        wx1 wx1Var;
        View view;
        int L2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.t7 = i;
        if (this.F0 != null) {
            s67 s67Var = this.O2;
            if (s67Var == null || s67Var.o5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                cy1 cy1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.b8) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, cy1Var.l() - hm.L(44.0f)) + hm.L(f);
                } else if ((i == 1 || i == 2) && !s0()) {
                    wx1 wx1Var2 = this.m2;
                    if (wx1Var2 != null && wx1Var2.getVisibility() == 0 && (dy1Var2 = this.y2) != null && dy1Var2.getVisibility() == 0 && (wx1Var = this.g2) != null && wx1Var.getVisibility() == 0) {
                        L = hm.L(146.0f);
                        layoutParams.rightMargin = L;
                    } else {
                        wx1 wx1Var3 = this.m2;
                        if ((wx1Var3 != null && wx1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((dy1Var = this.y2) != null && dy1Var.getTag() != null))) {
                            L = hm.L(98.0f);
                            layoutParams.rightMargin = L;
                        } else {
                            L = hm.L(50.0f);
                            layoutParams.rightMargin = L;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = hm.L(48.0f) + L;
                    }
                } else {
                    dy1 dy1Var3 = this.y2;
                    if (dy1Var3 != null && dy1Var3.getTag() != null) {
                        layoutParams.rightMargin = hm.L(50.0f);
                    } else {
                        layoutParams.rightMargin = hm.L(2.0f);
                    }
                }
                if (s0() || (k0() && this.u3)) {
                    ty1 ty1Var = this.F0;
                    if (ty1Var == null) {
                        view = null;
                    } else {
                        view = (View) ty1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        view.getLocationInWindow(new int[2]);
                        aVar.getLocationInWindow(new int[2]);
                        L2 = Math.max(hm.L(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - hm.N(41.0f)) - hm.L(8.0f))));
                    } else {
                        L2 = hm.L(28.0f);
                    }
                    layoutParams.rightMargin = L2;
                }
                if (S0()) {
                    layoutParams.rightMargin = hm.L(14.0f) - hm.L(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, cy1Var.l() - hm.L(44.0f)));
                    cy1 cy1Var2 = this.u2;
                    if (cy1Var2 != null && cy1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - hm.L(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                sx1 sx1Var = this.f1;
                if (sx1Var != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = b10.d(44.0f, cy1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean E() {
        ty1 ty1Var;
        Editable text;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && !zv1Var.x() && !this.k6) {
            io3 io3Var = this.j1;
            if (io3Var == null || !io3Var.q()) {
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

    public final wqc E0() {
        wqc wqcVar = this.r1;
        if (wqcVar == null) {
            wqc wqcVar2 = new wqc(getContext(), new c(this));
            this.r1 = wqcVar2;
            return wqcVar2;
        }
        return wqcVar;
    }

    public final void E1(TL_iv.RichMessage richMessage) {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            iu6.d0(this.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void E2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.E2(boolean):void");
    }

    public final void F() {
        b6 b6Var = this.e1;
        if (b6Var != null) {
            b6Var.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.setVisibility(8);
        }
        this.i3 = null;
        Z0();
        if (this.e2 != null) {
            this.y = 0.0f;
            w2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.a();
        M2(true);
    }

    public final void F1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        uw3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        hn[] hnVarArr = (hn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hn.class);
        if (hnVarArr != null) {
            for (hn hnVar : hnVarArr) {
                hnVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), wm.f());
            }
        }
        g49.c(spannableStringBuilder2);
        T();
        setFieldText(spannableStringBuilder2);
        H1(z, i, i2, 0L, true);
    }

    public final void F2() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setTranslationX(this.I + this.H);
        }
    }

    public final void G() {
        int i;
        if (this.T2 && this.d1) {
            xz1 xz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            xz1Var.H1(5, 0, i, this.w7, 0L, true);
            this.w7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.v0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        H2(2, true);
    }

    public final db2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof db2) {
                return (db2) parent;
            }
        }
        return null;
    }

    public boolean G1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.G1():boolean");
    }

    public final void G2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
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
            if (!de2.v(chat) && (!de2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = de2.t(chat);
            boolean q = de2.q(chat);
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
            B2();
            if (!this.B0 && (mz1Var = this.V0) != null) {
                mz1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = de2.s(chat);
            this.z0 = de2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!de2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && de2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.b8 && zle.a(getContext())) {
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
            DictationAsr.i(this.q1);
            if (!xo3.h()) {
                xo3.j();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = J0(brb.Nl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ay1 ay1Var = this.c1;
        ay1Var.setColorFilter(porterDuffColorFilter);
        ay1Var.invalidate();
        C2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = ye7.f1().getBoolean("currentModeVideo", false);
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
        Z1(z7, false);
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.invalidate();
    }

    public final void H() {
        wx1 wx1Var;
        zv1 zv1Var;
        if (this.M == null && (wx1Var = this.z2) != null && wx1Var.getRight() != 0 && (zv1Var = this.E3) != null && pk0.d(zv1Var.s8)) {
            SharedPreferences sharedPreferences = ye7.t1(this.R).Y3;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), true)) {
                SharedPreferences.Editor edit = ye7.t1(this.R).Y3.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + zv1Var.a(), false).apply();
                ei5 ei5Var = new ei5(getContext(), 3);
                this.M = ei5Var;
                ei5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                J1();
                this.M.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - hm.L(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, dve.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ei5 ei5Var2 = this.M;
                ei5Var2.r0 = new ix1(this, (byte) 25);
                ei5Var2.d = 8000L;
                ei5Var2.w();
            }
        }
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

    public boolean H1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H1(boolean, int, int, long, boolean):boolean");
    }

    public void H2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.H2(int, boolean):void");
    }

    public final void I() {
        boolean z;
        ty1 ty1Var = this.F0;
        if ((ty1Var == null || TextUtils.isEmpty(ty1Var.getText())) && !this.o3 && !this.Z3 && !V0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            W();
        }
        eq0 eq0Var = this.m0;
        if (eq0Var != null) {
            boolean z2 = eq0Var.f;
            if (z2 != z) {
                eq0Var.f = z;
                eq0Var.requestLayout();
                eq0Var.invalidate();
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

    public final void I1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                N0(false);
            } else if (z3) {
                r1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.H(true, z, z2, true);
        }
        Q1(false, !this.Y2);
    }

    public final void I2() {
        int J0 = J0(brb.ag);
        int J02 = J0(brb.Je);
        int J03 = J0(brb.Vf);
        t49 t49Var = this.h1;
        if (t49Var != null) {
            t49Var.h(J0, "Cup Red");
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

    public final void J() {
        zv1 zv1Var = this.E3;
        if (zv1Var == null) {
            return;
        }
        G2(zv1Var.e, zv1Var.s8);
    }

    public final int J0(int i) {
        if (i == brb.Uf) {
            i = brb.Pe;
        }
        wqb wqbVar = this.K4;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    public final void J1() {
        ei5 ei5Var = this.M;
        if (ei5Var == null) {
            return;
        }
        ei5Var.u(uw3.o(hm.S2(nd6.a0(null, null, 2131743385, nec.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 8)));
        ei5 ei5Var2 = this.M;
        ei5Var2.h = ei5.a(ei5Var2.getText(), this.M.getTextPaint());
    }

    public final void J2() {
        boolean z;
        rm9 rm9Var = this.r2;
        if (rm9Var != null) {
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
                rm9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.setVisibility(8);
                }
                ux1Var.setVisibility(8);
                imageView.setVisibility(0);
                cy1Var.setLocked(!aec.h(this.R).p());
            } else {
                rm9Var.setVisibility(8);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.setVisibility(0);
                }
                ux1Var.setVisibility(0);
                imageView.setVisibility(8);
                cy1Var.setLocked(false);
            }
            A2();
            if (z2 != this.s2) {
                P(true);
            }
        }
    }

    public final void K() {
        wqb wqbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        wx1 wx1Var = this.g2;
        ux1 ux1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((wqbVar = this.K4) == null ? brb.I.o() : wqbVar.a())) {
            if (this.x7 == null) {
                this.x7 = new Paint();
            }
            Paint paint = this.y7;
            if (paint == null) {
                paint = new Paint();
                this.y7 = paint;
            }
            Paint[] paintArr = {this.x7, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.x7.setAlpha(179);
            this.x7.setColorFilter(new PorterDuffColorFilter(co2.f(0.2f, -1, J0(brb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.y7.setAlpha(138);
            this.z7 = true;
            V1(ux1Var, true, this.x7);
            V1(wx1Var, true, this.x7);
            ty1 ty1Var = this.F0;
            if (ty1Var != null && ty1Var.length() == 0) {
                z = true;
            }
            V1(ty1Var, z, this.y7);
        } else if (this.z7) {
            this.z7 = false;
            V1(ux1Var, false, null);
            V1(wx1Var, false, null);
            V1(this.F0, false, null);
        }
    }

    public final boolean K0() {
        if (this.c8 == 3) {
            return true;
        }
        return false;
    }

    public final void K1(zj6 zj6Var, boolean z) {
        this.I7 = zj6Var;
        if (zj6Var.m() == 1 && ((TL_bots.BotInfo) zj6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) zj6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.c8 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.c8 = 2;
            } else {
                this.c8 = 1;
            }
        } else {
            this.c8 = 1;
        }
        dq0 dq0Var = this.o0;
        if (dq0Var != null) {
            dq0Var.E(zj6Var);
        }
        x2(z);
        M(z);
    }

    public final void K2(boolean z) {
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
        boolean y = fh3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            this.V2 = ye7.t1(this.R).X3.getBoolean("silent_" + this.F3, false);
            if (de2.T(N0) && ((N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !N0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                j53 j53Var = this.f0;
                if (j53Var == null) {
                    j53Var = new j53(getContext(), 2131231514, brb.Nl);
                    this.f0 = j53Var;
                }
                j53Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            qrb qrbVar = this.e2;
            if (qrbVar != null) {
                if (qrbVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                D2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.O3 != null && !c() && this.O3.V()) {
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
                this.y2.setPivotX(hm.L(24.0f));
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

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        s67 s67Var;
        ty1 ty1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        z5d z5dVar;
        boolean z4 = false;
        if (this.G2 != 0) {
            this.A3 = i;
            this.B3 = z;
            if (i > 0) {
                z4 = true;
            }
            this.o3 = z4;
            I();
            return;
        }
        if (i > hm.L(50.0f) && this.o3 && !hm.E) {
            if (z) {
                this.n3 = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                ye7.e1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean V0 = V0();
        rpa rpaVar = this.b2;
        zv1 zv1Var = this.E3;
        if (V0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (zv1Var != null && zv1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) zv1Var.getParentLayout()).u(false);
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
                z5d z5dVar2 = this.Q7;
                if (z5dVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((d6d) z5dVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = hm.q.x) || layoutParams.height != i2) && ((z5dVar = this.Q7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (z5dVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (rpaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        rpaVar.requestLayout();
                        n1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && w1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.Q7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new qx1(this, (byte) 0));
                            hm.d3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            n1();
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
        I();
        if (this.o3 && V0() && this.q4 == null) {
            k2(0, this.U2, true, true);
        } else if (!this.o3 && !V0() && (s67Var = this.b3) != null && this.I3 != s67Var && !K0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(zv1Var) && (((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = rpaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            k2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !V0()) {
            this.p3 = 0;
            rpaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            hm.r(this.g4);
        }
        n1();
    }

    public final boolean L0() {
        ty1 ty1Var = this.F0;
        if (ty1Var != null && ty1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void L1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        x2(z2);
    }

    public final void L2() {
        M2(true);
    }

    public final void M(boolean z) {
        String str;
        boolean z2;
        s67 s67Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (t54.g(this.R).e(str, this.I7) > 0 || ((s67Var = this.I3) != null && s67.c3(s67Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        fn0 fn0Var = this.V7;
        if (fn0Var.f != z2) {
            z3 = true;
        }
        fn0Var.a(z2, z);
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            cy1Var.y = z2;
            cy1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final void M0() {
        ei5 ei5Var = this.O;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = this.M;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
    }

    public final void M1(defpackage.s67 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(s67, boolean, boolean):void");
    }

    public void M2(boolean z) {
        N2(false, z);
    }

    public final void N0(boolean z) {
        O0(z, false, true);
    }

    public final void N1(s67 s67Var, String str, boolean z, boolean z2) {
        ty1 ty1Var;
        TLRPC.User user;
        haa b;
        String str2;
        if (str != null && getVisibility() == 0 && (ty1Var = this.F0) != null) {
            u7a u7aVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = ty1Var.getText().toString();
                if (s67Var != null && fh3.y(this.F3)) {
                    user2 = ye7.t1(this.S.a).Y1(Long.valueOf(s67Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = te4.y(str, "@", nec.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = b10.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                ty1 ty1Var2 = this.F0;
                ty1Var2.setSelection(ty1Var2.getText().length());
                this.G3 = false;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.L0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    q1();
                }
            } else if (this.H0 > 0 && !c()) {
                xz1 xz1Var2 = this.O3;
                if (xz1Var2 != null) {
                    b02 b02Var = this.G0;
                    xz1Var2.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                }
            } else {
                if (s67Var != null && fh3.y(this.F3)) {
                    user = ye7.t1(this.S.a).Y1(Long.valueOf(s67Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = haa.b(te4.y(str, "@", nec.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = haa.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null) {
                    u7aVar = zv1Var.X6();
                }
                b.K = u7aVar;
                b.O = this.w7;
                this.w7 = 0L;
                this.K0.setEffect(0L);
                t(b);
                jaa.B(this.R).q0(b);
            }
        }
    }

    public final void N2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        ty1 ty1Var;
        vaa vaaVar;
        vaa vaaVar2;
        sx1 sx1Var;
        if (this.O3 != null) {
            c0();
            if (this.b8) {
                peer2 = this.O3.l();
                chat = null;
            } else {
                TLRPC.Chat N0 = ye7.t1(this.R).N0(Long.valueOf(-this.F3));
                TLRPC.ChatFull O0 = ye7.t1(this.R).O0(-this.F3);
                if (O0 != null) {
                    peer = O0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = N0;
                peer2 = peer3;
            }
            if (peer2 == null && this.O3.x() != null && !this.O3.x().peers.isEmpty()) {
                peer2 = this.O3.x().peers.get(0).peer;
            }
            zv1 zv1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.x() == null || this.O3.x().peers.size() > 1) && !U0() && !Y0() && (((sx1Var = this.f1) == null || sx1Var.getVisibility() != 0) && ((this.b8 || ((!de2.V(chat) || de2.k(chat)) && !de2.p0(chat))) && (zv1Var == null || zv1Var.g4 != 9))))) {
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
                    TLRPC.Chat N02 = ye7.t1(i2).N0(Long.valueOf(peer2.channel_id));
                    if (N02 != null && (vaaVar2 = this.q0) != null) {
                        vaaVar2.setAvatar(N02);
                        this.q0.setContentDescription(nd6.a0(null, null, 2131754771, N02.title));
                    }
                } else {
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(peer2.user_id));
                    if (Y1 != null && (vaaVar = this.q0) != null) {
                        vaaVar.setAvatar(Y1);
                        this.q0.setContentDescription(nd6.a0(null, null, 2131754771, rw2.m(0, Y1.first_name, Y1.last_name)));
                    }
                }
            }
            vaa vaaVar3 = this.q0;
            if (vaaVar3 == null || vaaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int L = hm.L(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            vaa vaaVar4 = this.q0;
            if (vaaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaaVar4.getLayoutParams();
                vaa vaaVar5 = this.q0;
                if (z3) {
                    f3 = ((-vaaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - L;
                    f2 = 0.0f;
                } else {
                    f2 = ((-vaaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - L;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                vaa vaaVar6 = this.q0;
                if (vaaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) vaaVar6.getTag();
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
                } else if ((this.b8 || (zv1Var != null && zv1Var.b7() == 0 && zv1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    vaa vaaVar7 = this.q0;
                    if (vaaVar7 != null) {
                        vaaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    F2();
                    float f6 = f2;
                    float f7 = f4;
                    float f9 = f3;
                    duration.addUpdateListener(new an(this, f9, f6, f, f7, (byte) 2));
                    duration.addListener(new iz1(this, z3, f, f9, f7, f6));
                    duration.start();
                    vaa vaaVar8 = this.q0;
                    if (vaaVar8 != null) {
                        vaaVar8.setTag(duration);
                    }
                } else {
                    float f10 = f4;
                    boolean z5 = z3;
                    float f11 = f2;
                    if (z5) {
                        i0();
                    }
                    vaa vaaVar9 = this.q0;
                    if (vaaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        vaaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f11);
                    }
                    if (z5) {
                        f5 = f11;
                    }
                    ux1Var.setTranslationX(f5);
                    this.H = f5;
                    F2();
                    vaa vaaVar10 = this.q0;
                    if (vaaVar10 != null) {
                        vaaVar10.setAlpha(f10);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final void O() {
        boolean z;
        boolean z2;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (this.T2) {
            return;
        }
        if (this.e2 == null) {
            this.T2 = false;
            Z1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (fh3.y(this.F3)) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            if (de2.T(N0) && !N0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = de2.s(N0);
            this.z0 = de2.v(N0);
        } else {
            z = false;
        }
        if (!rha.v0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (rha.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences f1 = ye7.f1();
            if (z) {
                str = "currentModeVideoChannel";
            } else {
                str = "currentModeVideo";
            }
            z2 = f1.getBoolean(str, z);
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
        Z1(z3, false);
    }

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (V0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ye7.t1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                b2(0, true);
                mz1 mz1Var = this.V0;
                if (mz1Var != null) {
                    mz1Var.r(true);
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                c2(false, true, false, true);
                if (this.n4) {
                    P(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                b2(0, false);
                this.V0.r(false);
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                }
            } else if (this.o4) {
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

    public final void O1(int i, long j) {
        this.F3 = j;
        hm.c3(new ix1(this, (byte) 2));
        if (this.R != i) {
            this.z4.e();
            op7 f = op7.f(this.R);
            int i2 = op7.l2;
            f.n(this, i2);
            op7 f2 = op7.f(this.R);
            int i3 = op7.o2;
            f2.n(this, i3);
            op7 f3 = op7.f(this.R);
            int i4 = op7.p2;
            f3.n(this, i4);
            op7 f4 = op7.f(this.R);
            int i5 = op7.m2;
            f4.n(this, i5);
            op7 f5 = op7.f(this.R);
            int i6 = op7.X5;
            f5.n(this, i6);
            op7 f6 = op7.f(this.R);
            int i7 = op7.b4;
            f6.n(this, i7);
            op7 f7 = op7.f(this.R);
            int i8 = op7.n2;
            f7.n(this, i8);
            op7 f9 = op7.f(this.R);
            int i9 = op7.k2;
            f9.n(this, i9);
            op7 f10 = op7.f(this.R);
            int i10 = op7.s;
            f10.n(this, i10);
            op7 f11 = op7.f(this.R);
            int i11 = op7.r2;
            f11.n(this, i11);
            op7 f12 = op7.f(this.R);
            int i12 = op7.t2;
            f12.n(this, i12);
            op7 f13 = op7.f(this.R);
            int i13 = op7.e2;
            f13.n(this, i13);
            op7 f14 = op7.f(this.R);
            int i14 = op7.z0;
            f14.n(this, i14);
            op7 f15 = op7.f(this.R);
            int i15 = op7.K;
            f15.n(this, i15);
            op7 f16 = op7.f(this.R);
            int i16 = op7.n1;
            f16.n(this, i16);
            op7 f17 = op7.f(this.R);
            int i17 = op7.s2;
            f17.n(this, i17);
            op7 f18 = op7.f(this.R);
            int i18 = op7.S2;
            f18.n(this, i18);
            op7 f19 = op7.f(this.R);
            int i19 = op7.Z2;
            f19.n(this, i19);
            op7 f20 = op7.f(this.R);
            int i20 = op7.i5;
            f20.n(this, i20);
            op7 f21 = op7.f(this.R);
            int i21 = op7.R3;
            f21.n(this, i21);
            this.R = i;
            this.S = k5.a(i);
            op7.f(this.R).b(this, i2);
            op7.f(this.R).b(this, i3);
            op7.f(this.R).b(this, i4);
            op7.f(this.R).b(this, i5);
            op7.f(this.R).b(this, i6);
            op7.f(this.R).b(this, i7);
            op7.f(this.R).b(this, i8);
            op7.f(this.R).b(this, i9);
            op7.f(this.R).b(this, i10);
            op7.f(this.R).b(this, i11);
            op7.f(this.R).b(this, i12);
            op7.f(this.R).b(this, i13);
            op7.f(this.R).b(this, i14);
            op7.f(this.R).b(this, i15);
            op7.f(this.R).b(this, i16);
            op7.f(this.R).b(this, i17);
            op7.f(this.R).b(this, i18);
            op7.f(this.R).b(this, i19);
            op7.f(this.R).b(this, i20);
            op7.f(this.R).b(this, i21);
        }
        boolean z = true;
        this.A0 = true;
        if (fh3.y(this.F3)) {
            this.A0 = de2.q(ye7.t1(this.S.a).N0(Long.valueOf(-this.F3)));
        }
        K2(false);
        E2(false);
        t2();
        O();
        J();
        C2(false);
        if (this.F0 != null) {
            zv1 zv1Var = this.E3;
            if (zv1Var == null || !zv1Var.getFragmentBeginToShow()) {
                z = false;
            }
            M2(z);
        }
    }

    public final void O2() {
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
            D2(this.t7);
        }
        if (this.b8) {
            Y();
            boolean v = v();
            int i3 = this.R;
            if (v) {
                int[] iArr = ye7.t1(i3).U3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = xh5.b(i3, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i4 = b - this.e0;
                    if (this.b8) {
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
                            i2 = brb.p7;
                        } else {
                            i2 = brb.y6;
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

    public final void P(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P(boolean):void");
    }

    public final void P0(boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P0(boolean):void");
    }

    public final void P1(defpackage.s67 r19, defpackage.n67 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P1(s67, n67, boolean):void");
    }

    public final void P2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P2():void");
    }

    public final void Q() {
        int i;
        if (this.V0 != null) {
            Point point = hm.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int L = ((((this.d2 - hm.m) - hm.n) - hm.L(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                L = Math.min(L, hm.L(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != L) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = L;
                qy1 qy1Var = this.i4;
                if (i2 > L) {
                    ow1 ow1Var = new ow1(this, (byte) 28);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        z5d z5dVar = this.Q7;
                        int i3 = this.s4 - i;
                        if (z5dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i3), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r53.f);
                        animatorSet2.addListener(new v5(this, ow1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.Q7 == null) {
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
                    z5d z5dVar2 = this.Q7;
                    int i4 = this.s4 - i;
                    if (z5dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i4), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r53.f);
                    animatorSet3.addListener(new qx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                z5d z5dVar3 = this.Q7;
                if (z5dVar3 != null) {
                    ((d6d) z5dVar3).h(L);
                }
            }
        }
    }

    public final void Q0() {
        C1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            sjcVar.a(true);
        }
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        sjc sjcVar2 = this.g1;
        if (sjcVar2 != null) {
            sjcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setAlpha(1.0f);
            this.H = 0.0f;
            F2();
            this.F0.requestFocus();
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.setVisibility(8);
        }
        Z0();
    }

    public final void Q1(boolean z, boolean z2) {
        int currentPage;
        f02 f02Var;
        ty1 ty1Var;
        sx1 sx1Var;
        ux1 ux1Var = this.R0;
        if (ux1Var != null) {
            if (this.l3 || ((sx1Var = this.f1) != null && sx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                B2();
                z2 = false;
            }
            f02 f02Var2 = f02.f;
            f02 f02Var3 = f02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    f02Var = f02.d;
                } else {
                    return;
                }
            } else {
                mz1 mz1Var = this.V0;
                if (mz1Var == null) {
                    currentPage = ye7.e1().getInt("selected_page", 0);
                } else {
                    currentPage = mz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((ty1Var = this.F0) == null || TextUtils.isEmpty(ty1Var.getText())))) {
                    if (currentPage == 1) {
                        f02Var = f02.c;
                    } else {
                        f02Var = f02Var2;
                    }
                } else {
                    f02Var = f02Var3;
                }
            }
            if (!this.A0 && f02Var == f02Var3) {
                f02Var3 = f02Var2;
            } else if (this.b || f02Var == f02Var3) {
                f02Var3 = f02Var;
            }
            ux1Var.j(f02Var3, z2);
            if (f02Var3 == f02Var2 && this.V0 == null) {
                iu6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = ye7.t1(this.R).y3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    uw3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void Q2() {
        boolean z;
        cy1 cy1Var = this.K0;
        if (cy1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !x1()) {
            z = true;
        } else {
            z = false;
        }
        ow1 ow1Var = this.a6;
        hm.r(ow1Var);
        if (z) {
            hm.d3(ow1Var, 250L);
        } else {
            cy1Var.setIconDimmed(false);
        }
    }

    public final void R() {
        this.X7 = D(true);
        t0();
        float D = D(false);
        if (this.W7 != D) {
            this.W7 = D;
            h1(D);
        }
    }

    public void R0(boolean z) {
        if (this.v2 != null && this.U3) {
            ix1 ix1Var = this.W;
            if (ix1Var != null) {
                hm.r(ix1Var);
            }
            this.U3 = false;
            this.V3 = false;
            if (this.W3) {
                this.T7.a(false, z);
            }
        }
    }

    public final void R1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.F0.requestFocus();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final long R2(String str, Runnable runnable) {
        long j;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        if (!this.u3 && this.Q3 != null) {
            D1();
            j = 420;
        } else {
            j = 0;
        }
        if (this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
            this.X1 = 0L;
            this.D1 = true;
            try {
                G();
            } finally {
                this.D1 = false;
            }
        }
        hm.d3(new oo1(this, str, runnable, (byte) 9), j);
        return j;
    }

    public final void S() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.T7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.S7.f;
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
        if (this.h7 != z) {
            sx1 sx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = hm.L(9.0f) + i;
            sx1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            int L = hm.L(44.0f);
            if (z) {
                i2 = this.v2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(L + i2);
            if (this.o4) {
                if (this.G2 == 0) {
                    c2(false, true, false, true);
                } else {
                    Q();
                }
            }
        }
    }

    public final boolean S0() {
        uc ucVar = this.j7;
        if (ucVar != null && ucVar.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void S1(CharSequence charSequence, boolean z) {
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
                xz1Var.L0(this.F0.getText(), true, z);
            }
        }
    }

    public final boolean S2() {
        ty1 ty1Var;
        if (this.S6) {
            return true;
        }
        if (this.s1 && ((ty1Var = this.F0) == null || ty1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void T() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            iu6.d0(this.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean T0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.T0():boolean");
    }

    public final void T1(boolean z, boolean z2) {
        this.w3 = z;
        P(z2);
    }

    public final void T2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || ye7.f1().getBoolean("asr_live_text", true)) {
                wqc wqcVar = this.r1;
                if (wqcVar != null && wqcVar.K && ((b = wqcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        hm.c3(new ow1(this, (byte) 7));
                        return;
                    }
                    wqcVar.k("field: record state " + i, true);
                } else if (wqcVar != null && wqcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        wqcVar.k("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (wqcVar != null) {
                        wqcVar.k("record state " + i, true);
                    }
                } else {
                    hm.c3(new ow1(this, (byte) 7));
                }
            }
        }
    }

    public final void U() {
        hm.t1(this.F0);
    }

    public final boolean U0() {
        if (this.O2 != null) {
            return true;
        }
        return false;
    }

    public void U1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        ty1 ty1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        B2();
        float f9 = -f6;
        this.R0.setTranslationX(f9);
        if (this.F0 == null) {
            i2 = 0;
        } else {
            int L = hm.L(40.0f);
            vaa vaaVar = this.q0;
            if (vaaVar != null && vaaVar.getVisibility() == 0) {
                i = hm.L(18.0f);
            } else {
                i = 0;
            }
            i2 = L + i;
        }
        this.I = f9 - (i2 * f5);
        t49 t49Var = this.h1;
        if (t49Var != null) {
            t49Var.setTranslationX(f9);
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
            linearLayout.setTranslationX(f9);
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
        w2();
        F2();
        float f10 = f6 * f5;
        if (this.J != f10) {
            this.J = f10;
            m89 m89Var = this.i1;
            if (m89Var != null) {
                m89Var.setTranslationX(f10);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float R1 = hm.R1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(ty1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(R1);
            this.F0.setScaleY(R1);
            this.F0.setHintRightOffset(hm.U1(f3, hm.L(60.0f), 0));
        }
    }

    public final void U2() {
        if ((this.r1 != null || a6f.a()) && !this.N2 && !this.l1) {
            E0().u();
        }
    }

    public final void V() {
        if (this.m2 != null) {
            return;
        }
        wx1 wx1Var = new wx1(this, getContext(), (byte) 2);
        this.m2 = wx1Var;
        qd9 qd9Var = new qd9(getContext());
        this.J2 = qd9Var;
        wx1Var.setImageDrawable(qd9Var);
        qd9 qd9Var2 = this.J2;
        int i = brb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wqb wqbVar = this.K4;
        asb.x(this, qd9Var2, i, wqbVar, mode);
        this.J2.a(2131231501, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        wx1 wx1Var2 = this.m2;
        int i2 = brb.i6;
        asb.R(wx1Var2, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
        this.m2.setVisibility(8);
        hm.T3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, dve.o(44, 44));
        this.m2.setOnClickListener(new sw1(this, (byte) 18));
    }

    public final boolean V0() {
        if (!this.X0 && !this.Y0) {
            return false;
        }
        return true;
    }

    public final void W() {
        if (this.m0 == null) {
            eq0 eq0Var = new eq0(getContext());
            this.m0 = eq0Var;
            eq0Var.setOnClickListener(new sw1(this, (byte) 9));
            this.n2.addView(this.m0, dve.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            hm.T3(this.m0, false, 1.0f, true, false);
            eq0 eq0Var2 = this.m0;
            if (!eq0Var2.f) {
                eq0Var2.f = true;
                eq0Var2.h = 1.0f;
                eq0Var2.requestLayout();
                eq0Var2.invalidate();
            }
        }
    }

    public final boolean W0(View view) {
        if (view != this.w2 && view != this.V0) {
            return false;
        }
        return true;
    }

    public final void W1(boolean z) {
        int i;
        int i2;
        if (this.b8 == z) {
            return;
        }
        this.b8 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g2.setVisibility(i);
        if (z) {
            hm.B2(this.x2);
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
            B1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        D2(this.t7);
        P(false);
    }

    public final boolean X0() {
        if (this.u3 && ChatActivityEnterView.this.j5) {
            return true;
        }
        return false;
    }

    public final void X1(boolean z) {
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
                ofFloat.addUpdateListener(new tw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(r53.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        db2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        sx1 sx1Var = this.f1;
        if (sx1Var != null) {
            sx1Var.invalidate();
        }
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(brb.y6));
        this.c0.setTypeface(hm.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), dve.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        if (!this.u3) {
            AnimatorSet animatorSet = this.i3;
            if (animatorSet == null || !animatorSet.isRunning() || this.Z2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Y1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        C2(z);
    }

    public final AnimatorSet Y2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(r53.g);
        return animatorSet;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), this.K4);
        this.u2 = cy1Var;
        cy1Var.setContentDescription(nd6.M0(2131751207, null));
        if (z) {
            s1f.a(this.u2);
        }
        this.o2.addView(this.u2, dve.e(44, 44, 85));
    }

    public final void Z1(boolean z, boolean z2) {
        f02 f02Var;
        int i;
        String M0;
        String str;
        ay1 ay1Var = this.c1;
        if (ay1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences f1 = ye7.f1();
            boolean z3 = false;
            if (fh3.y(this.F3)) {
                TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
                if (de2.T(N0) && !N0.megagroup) {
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
        if (this.d1) {
            f02Var = f02.b;
        } else {
            f02Var = f02.a;
        }
        ay1Var.j(f02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        ay1Var.setContentDescription(nd6.M0(i, null));
        if (k0()) {
            M0 = nd6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = nd6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        zz1 zz1Var = this.a2;
        if (zz1Var != null) {
            zz1Var.d(k0());
        }
        ay1Var.sendAccessibilityEvent(8);
    }

    @Override
    public final boolean a() {
        io3 io3Var = this.j1;
        if (io3Var != null && io3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.d1 != aec.t0) {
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
        if (this.Q7 != null) {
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
        if (this.Q7 != null) {
            mz1 mz1Var3 = this.V0;
            mz1Var3.x0 = false;
            mz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new qz1(this));
        this.V0.setDragListener(new egc(this));
        mz1 mz1Var4 = this.V0;
        if (mz1Var4 != null) {
            mz1Var4.J(-this.F3, !this.A0, !this.b);
        }
        w();
        J();
    }

    public final boolean a1(View view) {
        if (view != null && view.getVisibility() == 0) {
            if (view != this.g2) {
                if (view.getAlpha() > 0.01f && view.getScaleX() > 0.01f) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void a2(s67 s67Var, ov1 ov1Var, s67 s67Var2) {
        boolean z;
        s67 s67Var3;
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.V7() && this.J3 != s67Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (s67Var != null) {
            if (this.L3 == null && (s67Var3 = this.b3) != this.I3) {
                this.L3 = s67Var3;
            }
            this.I3 = s67Var;
            this.K3 = ov1Var;
            this.J3 = s67Var2;
            if (zv1Var == null || !zv1Var.x4 || zv1Var.m4 != s67Var) {
                M1(s67Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            M1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        M(true);
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            storyItem = xz1Var.E0();
        }
        MediaController z2 = MediaController.z();
        s67 threadMessage = getThreadMessage();
        z2.r1 = s67Var;
        z2.s1 = threadMessage;
        z2.t1 = storyItem;
        C2(z);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.Vf));
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Tf));
        hashSet.add(Integer.valueOf(brb.Sf));
        hashSet.add(Integer.valueOf(brb.Pe));
    }

    @Override
    public final boolean b() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.M4()) {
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
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(brb.Nl), false);
        this.u4 = animatedArrowDrawable;
        wx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        wx1 wx1Var3 = this.T0;
        int i = brb.i6;
        asb.R(wx1Var3, brb.f0(J0(i), 1, -1), null, asb.M(i), this.K4);
        this.p2.addView(this.T0, dve.e(44, 44, 85));
        this.T0.setOnClickListener(new sw1(this, (byte) 7));
        this.T0.setContentDescription(nd6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final boolean b1() {
        if (!c() && !this.V7.f) {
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
                    mz1Var.Z();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, (byte) 5));
                this.w0.addListener(new px1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(r53.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    @Override
    public final boolean c() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && zv1Var.X7()) {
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
        wqb wqbVar = this.K4;
        ty1 ty1Var = new ty1(this, context, wqbVar);
        this.F0 = ty1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            ty1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new hx1(this));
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
        this.F0.setAllowTextEntitiesIntersection(r2());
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
        C2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, hm.L(9.0f), 0, hm.L(10.0f));
        this.F0.setBackgroundDrawable(null);
        asb.X(this.F0, brb.Le, wqbVar);
        asb.G(this.F0, brb.Yc, wqbVar);
        asb.C(this.F0, brb.lg, wqbVar);
        ty1 ty1Var3 = this.F0;
        int i4 = brb.Me;
        asb.A(ty1Var3, i4, wqbVar);
        asb.D(this.F0, i4, wqbVar);
        asb.v(this.F0, brb.Ne, wqbVar);
        asb.y(this.F0, brb.mg, wqbVar);
        ty1 ty1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = dve.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        sx1 sx1Var = this.n2;
        sx1Var.addView(ty1Var4, 1, d);
        rm9 rm9Var = new rm9(this.R, wqbVar, getContext());
        this.r2 = rm9Var;
        rm9Var.setAllowActions(false);
        this.r2.setMaxHeight(hm.L(150.0f));
        this.r2.setMinHeight(hm.L(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(hm.L(8.0f), hm.L(9.0f), hm.L(8.0f), hm.L(10.0f));
        this.r2.setOnClickListener(new sw1(this, (byte) 11));
        rm9 rm9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        sx1Var.addView(rm9Var2, 2, dve.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        t2();
        this.F0.setOnKeyListener(new uy1(this));
        this.F0.setOnEditorActionListener(new vy1(this, (byte) 0));
        this.F0.addTextChangedListener(new wy1(this));
        this.F0.addTextChangedListener(new xy1(this));
        this.F0.addTextChangedListener(new gj());
        this.F0.setEnabled(this.s6);
        ArrayList arrayList = this.r6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.r6.clear();
        }
        C2(false);
        if (zv1Var == null || !zv1Var.getFragmentBeginToShow()) {
            z = false;
        }
        M2(z);
        if (zv1Var != null) {
            zv1Var.H4(false, false);
        }
        D2(this.t7);
    }

    public final boolean c1() {
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void c2(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        hb hbVar = this.V;
        if ((hbVar == null || !hbVar.f) && !this.a4 && this.V0 != null) {
            if (z3 || this.o4 != z) {
                this.o4 = z;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.Y0();
                }
                Point point = hm.q;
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
                rpa rpaVar = this.b2;
                if (z5) {
                    if (z4) {
                        op7.e().k(op7.j1, 1);
                    }
                    int height = rpaVar.getHeight();
                    this.d2 = height;
                    int L = ((((height - hm.m) - hm.n) - hm.L(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = L;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(L, hm.L(175.0f) + i);
                    }
                    if (this.Q7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    rpaVar.requestLayout();
                    if (this.i6) {
                        rpaVar.setForeground(new ac1(this));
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
                        z5d z5dVar = this.Q7;
                        int i2 = this.s4 - i;
                        if (z5dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, qy1Var, -i2), ObjectAnimator.ofInt(this.V0, qy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r53.f);
                        if (this.Q7 == null) {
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
                                            int i4 = ChatActivityEnterView.f8;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.f8;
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
                        rpaVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.r4 = 1.0f;
                        if (this.Q7 == null) {
                            setTranslationY(-(this.s4 - i));
                            this.V0.setTranslationY(-(this.s4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    z5d z5dVar2 = this.Q7;
                    if (z5dVar2 != null) {
                        ((d6d) z5dVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        op7.e().k(op7.k1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.Q7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, qy1Var, 0), ObjectAnimator.ofInt(this.V0, qy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(r53.f);
                        if (this.Q7 == null) {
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
                                            int i4 = ChatActivityEnterView.f8;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.f8;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new eo(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        rpaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        qoVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.Q7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        rpaVar.requestLayout();
                        rpaVar.setForeground(null);
                        rpaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    z5d z5dVar3 = this.Q7;
                    if (z5dVar3 != null) {
                        ((d6d) z5dVar3).h(i);
                    }
                }
                wx1 wx1Var = this.T0;
                if (wx1Var != null) {
                    if (this.o4) {
                        wx1Var.setContentDescription(nd6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        wx1Var.setContentDescription(nd6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.r6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.r6 = arrayList;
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
        this.n2.addView(this.f1, dve.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        I2();
        this.h1.setContentDescription(nd6.M0(2131751531, "Delete"));
        t49 t49Var = this.h1;
        int i2 = brb.i6;
        hg0 f0 = brb.f0(J0(i2), 1, -1);
        wrb M = asb.M(i2);
        wqb wqbVar = this.K4;
        asb.R(t49Var, f0, null, M, wqbVar);
        this.f1.addView(this.h1, dve.c(44.0f, 44));
        this.h1.setOnClickListener(new sw1(this, (byte) 17));
        sjc sjcVar = new sjc(getContext());
        this.g1 = sjcVar;
        sjcVar.setVisibility(4);
        sjc sjcVar2 = this.g1;
        sjcVar2.T = !this.i6;
        sjcVar2.setRoundFrames(true);
        this.g1.setDelegate(new fy1(this, (byte) 0));
        this.f1.addView(this.g1, dve.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(hm.L(14.0f));
        view.b = context.getDrawable(2131232808);
        view.a = brb.b0(hm.L(5.0f), brb.w0(null, brb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        m89 m89Var = new m89(getContext(), wqbVar);
        this.i1 = m89Var;
        this.f1.addView(m89Var, dve.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        D2(this.t7);
    }

    public final void d1(TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                b02 b02Var = this.G0;
                xz1Var.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            b2(0, true);
            this.V0.r(true);
            this.V0.y();
        }
        c2(false, true, false, true);
        xz1 xz1Var2 = this.O3;
        u7a u7aVar = null;
        if (xz1Var2 != null) {
            storyItem = xz1Var2.E0();
        } else {
            storyItem = null;
        }
        jaa B = jaa.B(this.R);
        long j = this.F3;
        s67 s67Var = this.I3;
        s67 threadMessage = getThreadMessage();
        ov1 ov1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            u7aVar = zv1Var.X6();
        }
        B.t0(document, str, j, s67Var, threadMessage, storyItem, ov1Var, o67Var, z, i, i2, z3, obj, u7aVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        xz1 xz1Var3 = this.O3;
        if (xz1Var3 != null) {
            xz1Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        iu6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void d2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.m5 != z || !z2) {
            ImageView imageView = this.l2;
            int i = 0;
            if (imageView == null) {
                if (z || this.b8) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.l2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.l2;
                        int i2 = brb.Nl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        wqb wqbVar = this.K4;
                        asb.s(imageView3, i2, wqbVar, mode);
                        this.l2.setImageResource(2131231518);
                        ImageView imageView4 = this.l2;
                        int i3 = brb.i6;
                        asb.R(imageView4, brb.f0(J0(i3), 1, -1), null, asb.M(i3), wqbVar);
                        if (this.b8) {
                            this.l2.setTranslationX(hm.L(42.0f));
                            this.o2.addView(this.l2, dve.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, dve.o(44, 44));
                        }
                        this.l2.setOnClickListener(new sw1(this, (byte) 1));
                        this.l2.setContentDescription(nd6.M0(2131754917, null));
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
                if (this.b8) {
                    this.l2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
                this.n5 = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, (byte) 10));
                this.n5.addListener(new px1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(r53.h);
                this.n5.start();
            } else {
                this.l2.setScaleX(f);
                this.l2.setScaleY(f);
                this.l2.setAlpha(f2);
                if (this.b8) {
                    ImageView imageView5 = this.l2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            D2(this.t7);
            if (z3) {
                P(true);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cy1 cy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat N0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        wx1 wx1Var;
        long j;
        f02 f02Var;
        int i3;
        if (i == op7.b4) {
            if (i2 == this.R) {
                t2();
                return;
            }
            return;
        }
        int i4 = 0;
        if (i == op7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                u2();
            }
        } else if (i == op7.l4) {
            mz1 mz1Var = this.V0;
            if (mz1Var != null) {
                mz1Var.Q.j1();
            }
            jz1 jz1Var = this.w2;
            if (jz1Var != null) {
                ArrayList arrayList = jz1Var.n;
                while (i4 < arrayList.size()) {
                    ((mr0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                ty1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == op7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    ye7 t1 = ye7.t1(this.S.a);
                    long j2 = this.F3;
                    long threadMessageId = getThreadMessageId();
                    if (this.d1) {
                        i3 = 7;
                    } else {
                        i3 = 1;
                    }
                    t1.Q4(i3, 0, j2, threadMessageId, null);
                }
                RecordCircle recordCircle = this.C2;
                if (recordCircle != null) {
                    recordCircle.setAmplitude(((Double) objArr[1]).doubleValue());
                }
            }
        } else if (i == op7.s) {
            ty1 ty1Var2 = this.F0;
            if (ty1Var2 != null && ty1Var2.isFocused()) {
                hm.t1(this.F0);
            }
        } else {
            int i5 = op7.m2;
            int i6 = op7.n2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == op7.l2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        ay1 ay1Var = this.c1;
                        if (ay1Var != null) {
                            if (booleanValue) {
                                f02Var = f02.a;
                            } else {
                                f02Var = f02.b;
                            }
                            ay1Var.j(f02Var, true);
                        }
                        if (!this.u3) {
                            this.u3 = true;
                            H2(0, true);
                        } else {
                            RecordCircle recordCircle2 = this.C2;
                            if (recordCircle2 != null) {
                                recordCircle2.J = true;
                            }
                        }
                        d02 d02Var = this.Z0;
                        if (d02Var != null) {
                            d02Var.a(this.X1);
                        }
                        zz1 zz1Var = this.a2;
                        if (zz1Var != null) {
                            zz1Var.e = false;
                        }
                    }
                } else if (i == op7.o2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.s7 = SystemClock.uptimeMillis() + j;
                    hm.d3(new ix1(this, (byte) 7), j + 16);
                } else if (i == op7.p2) {
                    this.s7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    d02 d02Var2 = this.Z0;
                    if (d02Var2 != null) {
                        d02Var2.a(this.X1);
                    }
                    P(true);
                    this.u3 = true;
                    H2(0, true);
                } else if (i == op7.r2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.s7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof qhc) {
                            qhc qhcVar = (qhc) obj;
                            this.T3 = qhcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = qhcVar.r;
                            sjc sjcVar = this.g1;
                            if (sjcVar != null) {
                                sjcVar.setVideoPath(str);
                                this.g1.setKeyframes(arrayList2);
                                this.g1.setVisibility(0);
                                this.g1.setMinProgressDiff(1000.0f / ((float) this.T3.r));
                                Z0();
                            }
                            H2(3, true);
                            P(false);
                            return;
                        }
                        this.Q3 = (TLRPC.TL_document) obj;
                        this.R3 = (String) objArr[2];
                        if (objArr.length >= 4 && ((Boolean) objArr[3]).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (objArr.length >= 5) {
                            f = ((Float) objArr[4]).floatValue();
                        } else {
                            f = 0.0f;
                        }
                        if (objArr.length >= 6) {
                            f2 = ((Float) objArr[5]).floatValue();
                        } else {
                            f2 = 1.0f;
                        }
                        if (this.Q3 != null) {
                            d0();
                            if (this.f1 != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = 0;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(this.R).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = this.R3;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = this.Q3;
                                tL_message.flags |= 768;
                                this.S3 = new s67(aec.t0, tL_message, false, true);
                                this.f1.setAlpha(1.0f);
                                this.f1.setVisibility(0);
                                this.h1.setVisibility(0);
                                this.h1.setAlpha(0.0f);
                                this.h1.setScaleY(0.0f);
                                this.h1.setScaleX(0.0f);
                                int i8 = 0;
                                while (true) {
                                    if (i8 < this.Q3.attributes.size()) {
                                        TLRPC.DocumentAttribute documentAttribute = this.Q3.attributes.get(i8);
                                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                            d = documentAttribute.duration;
                                            break;
                                        }
                                        i8++;
                                    } else {
                                        d = 0.0d;
                                        break;
                                    }
                                }
                                int i9 = 0;
                                while (true) {
                                    if (i9 < this.Q3.attributes.size()) {
                                        TLRPC.DocumentAttribute documentAttribute2 = this.Q3.attributes.get(i9);
                                        if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                            bArr = documentAttribute2.waveform;
                                            if (bArr == null || bArr.length == 0) {
                                                bArr = MediaController.getWaveform(this.R3);
                                                documentAttribute2.waveform = bArr;
                                            }
                                        } else {
                                            i9++;
                                        }
                                    } else {
                                        bArr = null;
                                        break;
                                    }
                                }
                                if (z && (wx1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    wx1Var.setAlpha(0.0f);
                                    wx1Var.setScaleX(0.0f);
                                    wx1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                m89 m89Var = this.i1;
                                String str2 = this.R3;
                                if (!m89Var.T) {
                                    m89Var.r = (float) d;
                                    m89Var.s = f;
                                    m89Var.w = f2;
                                    m89Var.x = false;
                                    m89Var.h.t(hm.g0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    m89Var.f.a(false, false);
                                    mic micVar = m89Var.n;
                                    if (micVar == null) {
                                        micVar = new mic();
                                        m89Var.n = micVar;
                                        micVar.K = new et8(m89Var, (byte) 3);
                                    }
                                    micVar.i0(Uri.fromFile(new File(str2)), "other");
                                    m89Var.i(false);
                                    m89Var.L = 0;
                                    m89Var.M = bArr;
                                    Bitmap bitmap = m89Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        m89Var.S0 = null;
                                    }
                                    m89Var.V0 = null;
                                    m89Var.W0 = false;
                                    m89Var.P0 = -1;
                                    m89Var.I0.a();
                                    m89Var.H0.a();
                                    m89Var.invalidate();
                                }
                                P(false);
                                if (z) {
                                    f0();
                                    g0();
                                    d0();
                                    this.l3 = true;
                                    this.C2.h(false);
                                    RecordCircle recordCircle3 = this.C2;
                                    this.k4.getClass();
                                    recordCircle3.setControlsScale(1.0f);
                                    l lVar = this.D2;
                                    if (lVar != null) {
                                        lVar.setVisibility(0);
                                        this.D2.setAlpha(1.0f);
                                    }
                                }
                                H2(3, !z);
                                if (z && ye7.f1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
                                    E0().u();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.w(null, true, 0, 0, 0L);
                        }
                    }
                } else if (i == op7.t2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == op7.e2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.z().H(this.S3)) {
                        s67 s67Var = MediaController.z().v0;
                        s67 s67Var2 = this.S3;
                        s67Var2.b0 = s67Var.b0;
                        s67Var2.i0 = s67Var.i0;
                    }
                } else if (i == op7.z0) {
                    ux1 ux1Var = this.R0;
                    if (ux1Var != null) {
                        ux1Var.invalidate();
                    }
                } else if (i == op7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !s67.f3(num2.intValue()) && (N0 = ye7.t1(this.S.a).N0(Long.valueOf(this.S2.id))) != null && !de2.N(N0) && !de2.h0(N0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == op7.n1) {
                    if (this.S2 != null) {
                        P2();
                    }
                } else if (i == op7.s2) {
                    this.Q3 = null;
                    this.T3 = null;
                    H2(4, true);
                } else if (i == op7.S2) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
                    if (longValue2 == this.F3) {
                        if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                            TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                            this.j0 = tL_botMenuButton.text;
                            this.k0 = tL_botMenuButton.url;
                            this.c8 = 3;
                        } else if (!this.e3) {
                            this.c8 = 1;
                        } else {
                            this.c8 = 2;
                        }
                        x2(false);
                    }
                } else if (i == op7.Z2) {
                    E2(true);
                } else if (i == op7.i5) {
                    if (this.s2 && (cy1Var = this.K0) != null) {
                        cy1Var.setLocked(!aec.h(this.R).p());
                    }
                    p0();
                } else if (i == op7.R3) {
                    p0();
                }
            } else if (((Integer) objArr[0]).intValue() == this.v3) {
                this.s7 = 0L;
                if (this.u3) {
                    this.u3 = false;
                    if (i == i6) {
                        Integer num3 = (Integer) objArr[1];
                        if (num3.intValue() == 4) {
                            i7 = 4;
                        } else if (this.d1 && num3.intValue() == 5) {
                            i7 = 1;
                        } else if (num3.intValue() != 0) {
                            if (num3.intValue() == 6) {
                                i7 = 2;
                            } else {
                                i7 = 3;
                            }
                        }
                        if (i7 != 3) {
                            H2(i7, true);
                            return;
                        }
                        return;
                    }
                    H2(2, true);
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m89 m89Var;
        mz1 mz1Var = this.V0;
        if (mz1Var != null && mz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, hm.L(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (m89Var = this.i1) != null && m89Var.getTrimProgress() > 0.0f) {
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
            float measuredHeight = getMeasuredHeight() - this.S7.f;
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
    public final void e(TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, boolean z2, int i, int i2) {
        if (this.b8) {
            return;
        }
        ov1 ov1Var = this.K3;
        zv1 zv1Var = this.E3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.vc();
        } else if (c() && i == 0) {
            jk.J(this.D3, zv1Var.a(), new mw1(this, document, str, obj, o67Var, z), this.K4);
        } else {
            jk.X(this.R, this.F3, 1, new nw1(this, document, str, o67Var, z2, i, i2, obj, z));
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
        float f7;
        int i;
        int i2;
        int i3;
        int i4;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float W2;
        short s;
        int i5;
        int i6;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float z2;
        int i7;
        if (this.a2 != null && this.C2 != null && !this.D1 && ga6.e(360928) && this.C2.isShown()) {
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
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - hm.L(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f19 = recordCircle2.K;
                float f20 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, hm.L(10.0f)) * 1.5f) + hm.L(6.0f);
                int ceil = (int) Math.ceil(max * 2.0f);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
                    float f21 = f19 - max;
                    float f22 = f20 - max;
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.translate(-f21, -f22);
                    this.C2.draw(canvas);
                    int[] iArr3 = new int[ceil * ceil];
                    createBitmap.getPixels(iArr3, 0, ceil, 0, 0, ceil, ceil);
                    int i8 = ceil;
                    int max2 = Math.max(1, Math.round(hm.p * 0.75f));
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
                    int J0 = J0(brb.Uf) | (-16777216);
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
                        iArr4[i12] = co2.f(f23, J0, i7);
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
                                iArr6[i15] = X2(i17);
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
                    hya hyaVar = this.L5;
                    if (hyaVar == null) {
                        hyaVar = new hya(2400);
                        this.L5 = hyaVar;
                    }
                    hyaVar.a();
                    this.L5.e(false);
                    hya hyaVar2 = this.L5;
                    hyaVar2.u = iArr4;
                    hyaVar2.t = true;
                    float f24 = 0.12f;
                    if (brb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    hyaVar2.v = f;
                    float f25 = width;
                    this.L5.U = 0L;
                    float f26 = -hm.L(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f26, Math.min(f3, f2));
                    if (max3 < (-hm.L(150.0f))) {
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
                        f24 = 0.2f;
                    }
                    hya hyaVar3 = this.L5;
                    hyaVar3.T = 0.0f;
                    hyaVar3.S = 0.0f;
                    float f27 = i9;
                    float min = Math.min(1.0f, 1400.0f / f27);
                    float f28 = hm.p;
                    this.R5 = f21;
                    boolean z3 = z;
                    this.S5 = i8 + f21;
                    float[] fArr2 = new float[2400];
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    while (true) {
                        f5 = f25;
                        if (i22 >= i8) {
                            break;
                        }
                        int i25 = 2400;
                        float f29 = 0.3f;
                        if (i23 >= 2400) {
                            break;
                        }
                        float f30 = f19;
                        int i26 = 0;
                        while (i26 < i8 && i23 < i25) {
                            int i27 = iArr3[(i22 * i8) + i26];
                            int i28 = i23;
                            int i29 = i27 >>> 24;
                            if (i29 <= 24) {
                                i6 = i22;
                                f17 = f22;
                            } else {
                                int i30 = i24 + 1;
                                int i31 = i30 * 7;
                                if (W2(i31 + 3) > (((i29 * 0.7f) / 255.0f) + f29) * min) {
                                    i6 = i22;
                                    f17 = f22;
                                    i24 = i30;
                                } else {
                                    float W22 = W2(i31 + 11);
                                    float W23 = W2(i31 + 12);
                                    float W24 = W2(i31 + 14);
                                    float f31 = i26 + f21;
                                    float f32 = W22 - 0.5f;
                                    i5 = i26;
                                    float f33 = max2;
                                    float f34 = (f32 * f33) + f31;
                                    i6 = i22;
                                    float f35 = W23 - 0.5f;
                                    float f36 = (f35 * f33) + i22 + f22;
                                    float f37 = this.R5;
                                    f14 = f20;
                                    f15 = f24;
                                    float i32 = Utilities.i((f34 - f37) / (this.S5 - f37), 1.0f, 0.0f);
                                    float f38 = (0.03f * W24) + (i32 * f15) + 0.04f;
                                    float min2 = (Math.min(f38, 0.09f) * this.M5) + f34;
                                    f16 = f5;
                                    float x = b10.x(f35, 3.0f, f28, f16);
                                    float x2 = b10.x(f32, 2.0f, f28, measuredHeight);
                                    if (z3) {
                                        z2 = a3(min2, f36, x, x2, max3, W2(i31 + 15));
                                        f17 = f22;
                                        f18 = f21;
                                        this.L5.k(min2, f36, bq1.g(W22, 0.2f, 0.38f, min2 - x, x), Math.min(f36, measuredHeight) - (((W24 * 10.0f) + 6.0f) * f28), x, x2, z2, f38, V2(iArr8, X2(i27)));
                                        hya hyaVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / z2;
                                        hyaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f17 = f22;
                                        f18 = f21;
                                        z2 = yqb.z(i32, 0.16f, 0.92f, (W2(i31 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f36, bq1.g(W22, 0.25f, f29, f16 - min2, min2), Math.min(f36, measuredHeight) - (((W24 * 22.0f) + 8.0f) * f28), x, x2, z2, f38, V2(iArr8, X2(i27)));
                                    }
                                    i23 = i28 + 1;
                                    fArr2[i28] = (z2 * 0.95f) + f38;
                                    i24 = i30;
                                    i26 = i5 + max2;
                                    f5 = f16;
                                    i22 = i6;
                                    f20 = f14;
                                    f24 = f15;
                                    f22 = f17;
                                    f21 = f18;
                                    i25 = 2400;
                                    f29 = 0.3f;
                                }
                            }
                            i5 = i26;
                            f14 = f20;
                            f15 = f24;
                            f18 = f21;
                            f16 = f5;
                            i23 = i28;
                            i26 = i5 + max2;
                            f5 = f16;
                            i22 = i6;
                            f20 = f14;
                            f24 = f15;
                            f22 = f17;
                            f21 = f18;
                            i25 = 2400;
                            f29 = 0.3f;
                        }
                        i22 += max2;
                        f25 = f5;
                        f19 = f30;
                        i23 = i23;
                        f20 = f20;
                        f24 = f24;
                        f22 = f22;
                        f21 = f21;
                    }
                    float f39 = f22;
                    float f40 = f19;
                    float f41 = f20;
                    float f42 = f21;
                    float min3 = Math.min(1.0f, 650.0f / f27);
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < i8) {
                        int i35 = 2400;
                        if (i23 >= 2400) {
                            break;
                        }
                        int i36 = 0;
                        while (i36 < i8 && i23 < i35) {
                            int i37 = iArr3[(i33 * i8) + i36];
                            int i38 = i37 >>> 24;
                            int i39 = i8;
                            if (i38 > 24) {
                                i34++;
                                int i40 = i34 * 13;
                                if (W2(i40 + 5) <= (((i38 * 0.7f) / 255.0f) + 0.3f) * min3) {
                                    float W25 = W2(i40 + 6);
                                    float W26 = W2(i40 + 7);
                                    float W27 = W2(i40 + 8);
                                    f7 = min3;
                                    float f43 = W25 - 0.5f;
                                    int i41 = i23;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f42 + i36;
                                    i = i33;
                                    float f46 = W26 - 0.5f;
                                    float f47 = (f44 * f46) + f39 + i33;
                                    float f48 = f45 - f40;
                                    float f49 = f47 - f41;
                                    i3 = max2;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < hm.L(1.0f)) {
                                        double d = W27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f10 = (float) Math.sin(d);
                                        f11 = cos;
                                    } else {
                                        f10 = f49 / sqrt;
                                        f11 = f48 / sqrt;
                                    }
                                    float W28 = ((W2(i40 + 9) * 13.0f) + 7.0f) * f28;
                                    if (z3) {
                                        f12 = 0.6f;
                                    } else {
                                        f12 = 1.0f;
                                    }
                                    float f50 = W28 * f12;
                                    float f51 = W27 * 0.05f;
                                    float f52 = f11;
                                    float f53 = f10;
                                    float min4 = (Math.min(f51, 0.09f) * this.M5) + f45;
                                    float x3 = b10.x(f46, 3.0f, f28, f5);
                                    float x4 = b10.x(f43, 2.0f, f28, measuredHeight);
                                    if (z3) {
                                        f9 = max3;
                                        W2 = a3(min4, f47, x3, x4, max3, W2(i40 + 10)) * 1.08f;
                                        f13 = f51;
                                        i4 = i34;
                                        this.L5.k(min4, f47, bq1.g(W25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f47, measuredHeight) - (((W26 * 10.0f) + 6.0f) * f28), x3, x4, W2, f13, V2(iArr8, X2(i37)));
                                        hya hyaVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / W2;
                                        hyaVar5.f(Math.max(-abs2, Math.min(abs2, f9)));
                                    } else {
                                        f13 = f51;
                                        i4 = i34;
                                        f9 = max3;
                                        W2 = (W2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f47, bq1.g(W25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f47, measuredHeight) - (((W26 * 22.0f) + 8.0f) * f28), x3, x4, W2, f13, V2(iArr8, X2(i37)));
                                    }
                                    hya hyaVar6 = this.L5;
                                    int i42 = hyaVar6.D;
                                    int i43 = ((i42 + s) - 1) % hyaVar6.c;
                                    hyaVar6.x[i43] = f52 * f50;
                                    hyaVar6.y[i43] = f53 * f50;
                                    i2 = i41 + 1;
                                    fArr2[i41] = (W2 * 0.95f) + f13;
                                    i36 += i3;
                                    max3 = f9;
                                    i8 = i39;
                                    i34 = i4;
                                    i33 = i;
                                    max2 = i3;
                                    i35 = 2400;
                                    i23 = i2;
                                    min3 = f7;
                                }
                            }
                            f7 = min3;
                            i = i33;
                            i2 = i23;
                            i3 = max2;
                            i4 = i34;
                            f9 = max3;
                            i36 += i3;
                            max3 = f9;
                            i8 = i39;
                            i34 = i4;
                            i33 = i;
                            max2 = i3;
                            i35 = 2400;
                            i23 = i2;
                            min3 = f7;
                        }
                        int i44 = max2;
                        i33 += i44;
                        max3 = max3;
                        i8 = i8;
                        min3 = min3;
                        i23 = i23;
                        max2 = i44;
                    }
                    if (i23 == 0) {
                        createBitmap.recycle();
                        return null;
                    }
                    Arrays.sort(fArr2, 0, i23);
                    int i45 = i23 - 1;
                    float f54 = i23;
                    this.U5 = fArr2[Math.min(i45, (int) (0.72f * f54))] * 1000.0f;
                    float f55 = fArr2[Math.min(i45, (int) (f54 * 0.95f))] * 1000.0f;
                    this.V5 = f55;
                    float f56 = this.U5;
                    this.W5 = (Math.max(60.0f, f55 - f56) * 0.7f) + f56;
                    this.O5 = createBitmap;
                    this.P5 = f42;
                    this.Q5 = f39;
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
                    zz1Var.s = hm.R1(0.85f, 1.0f, f6) * hm.L(5.0f);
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
                    zz1Var.g().O(true, 0.0f);
                    zz1Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    B2();
                    float f57 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f57);
                    ofFloat.setDuration(f57);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new uw1(this, this.a2, hm.L(3.0f) + hm.L(12.0f), this.C2));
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

    public final void e1(org.telegram.tgnet.tl.TL_keyboard.KeyboardButton r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.e1(org.telegram.tgnet.tl.TL_keyboard$KeyboardButton):void");
    }

    public final void e2(boolean z, boolean z2) {
        frc frcVar;
        if (this.J1 && (frcVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                m89 m89Var = this.i1;
                float f = 1.0f;
                if (m89Var != null) {
                    frcVar.c(Math.round(Math.max(1.0f, (m89Var.w - m89Var.s) * m89Var.r)));
                }
                if (z) {
                    hm.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    hm.t1(this.S1.c);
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
                    u(f);
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U1, f);
                    this.V1 = ofFloat;
                    ofFloat.addUpdateListener(new tw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(r53.h);
                    this.V1.start();
                }
                Q2();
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

    public final void f0() {
        l lVar = this.D2;
        rpa rpaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            rpaVar.addView(this.D2, dve.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        rpaVar.addView(this.C2, dve.e(-1, -2, 80));
    }

    public final id f1() {
        id idVar = new id(getContext());
        Drawable drawable = (Drawable) idVar.b;
        idVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        hm.d3(new hd(idVar, (byte) 2), 160L);
        return idVar;
    }

    public final void f2(boolean z) {
        zv1 zv1Var;
        io3 io3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (zv1Var = this.E3) != null && !zv1Var.x() && (((io3Var = this.j1) == null || !io3Var.q()) && !S0())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.u6 != z2) {
            if (z2) {
                ye7.t1(this.R).R1().b();
            }
            this.u6 = z2;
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
            scaleX.scaleY(f3).setInterpolator(r53.h).setDuration(420L).withEndAction(new vw1(this, z2, (byte) 1)).start();
            if (z2) {
                id idVar = this.h2;
                Objects.requireNonNull(idVar);
                imageView.postDelayed(new hd(idVar, (byte) 1), 220L);
                ei5 ei5Var = this.N;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    this.N = null;
                }
                if (ye7.f1().getInt("aihintshown", 0) < 3) {
                    ei5 ei5Var2 = new ei5(getContext(), 3);
                    this.N = ei5Var2;
                    ei5Var2.q(true);
                    this.N.u(nd6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + hm.L(4.0f));
                    addView(this.N, dve.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ei5 ei5Var3 = this.N;
                    ei5Var3.r0 = new ax1(this, ei5Var2, (byte) 1);
                    ei5Var3.d = 4000L;
                    ei5Var3.w();
                    ye7.f1().edit().putInt("aihintshown", ye7.f1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ei5 ei5Var4 = this.N;
            if (ei5Var4 != null) {
                ei5Var4.f(true);
                this.N = null;
            }
        }
    }

    public final void g0() {
        if (this.e1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.e1 = b6Var;
            b6Var.setClipChildren(false);
            this.e1.setVisibility(8);
            this.n2.addView(this.e1, dve.c(44.0f, -1));
            this.e1.setOnTouchListener(new p8((byte) 28));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, dve.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(hm.L(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            zz1 zz1Var = new zz1(this, getContext());
            this.a2 = zz1Var;
            linearLayout2.addView(zz1Var, dve.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new sw1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            d02 d02Var = new d02(this, getContext());
            this.Z0 = d02Var;
            linearLayout3.addView(d02Var, dve.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, dve.e(-1, -1, 16));
        }
    }

    public final float g1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.S7.f;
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
        return frameLayout.getHeight() - hm.L(44.0f);
    }

    public final void g2(boolean z) {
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
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.Q3 == null && !Y0()) {
                if (z) {
                    str = "airewritehint_on_";
                } else {
                    str = "airewritehint_off_";
                }
                StringBuilder sb = new StringBuilder(str);
                long j = e8;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        e8 = j;
                    } catch (Exception unused) {
                        j = 1;
                        e8 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences f1 = ye7.f1();
                if (f1.getInt(sb2, 0) < 2) {
                    ei5 ei5Var = this.G6;
                    if (ei5Var == null || !ei5Var.W || this.H6 != z) {
                        f1.edit().putInt(sb2, f1.getInt(sb2, 0) + 1).apply();
                        this.H6 = z;
                        ei5 ei5Var2 = this.G6;
                        if (ei5Var2 != null) {
                            ei5Var2.f(true);
                            this.G6 = null;
                        }
                        ei5 ei5Var3 = new ei5(getContext(), 3);
                        this.G6 = ei5Var3;
                        ei5Var3.r(13.0f);
                        setHintGlass(ei5Var3);
                        ei5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        ei5Var3.u(hm.S2(nd6.M0(i, null)));
                        addView(ei5Var3, dve.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        y1(ei5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, ei5Var3, (byte) 1));
                        ei5Var3.r0 = new ax1(this, ei5Var3, (byte) 0);
                        ei5Var3.d = 3500L;
                        ei5Var3.w();
                    }
                }
            }
        }
    }

    public hb getAdjustPanLayoutHelper() {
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

    public dw1 getBotWebViewButton() {
        if (this.l0 == null) {
            dw1 dw1Var = new dw1(getContext());
            this.l0 = dw1Var;
            dw1Var.setVisibility(8);
            W();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, dve.e(-1, -1, 80));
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
        return ((FrameLayout.LayoutParams) ty1Var.getLayoutParams()).bottomMargin - hm.L(1.5f);
    }

    @Override
    public Editable getEditText() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return null;
        }
        return ty1Var.getText();
    }

    public s67 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.w7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public t34 getEmojiView() {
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
        d02 d02Var = this.Z0;
        if (d02Var != null && d02Var.a) {
            return d02Var.d;
        }
        return 0L;
    }

    public s67 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return hm.L(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ty1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(hm.L(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return 0;
        }
        try {
            return ty1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            fd4.g(e, true);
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

    public e97 getSendMessageSuggestionParams() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.k7();
        }
        return 0L;
    }

    public vaa getSenderSelectView() {
        return this.q0;
    }

    public rpa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((yoa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.getMessagesController().N1(zv1Var.a());
        }
        return ye7.t1(this.R).N1(this.F3);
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
        tL_textWithEntities.entities = iu6.d0(aec.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.T7.e;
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

    public p8c getTrendingStickersAlert() {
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
            Drawable mutate = getContext().getResources().getDrawable(2131231502).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231503).mutate();
            int i = brb.Nl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            wqb wqbVar = this.K4;
            asb.x(this, mutate, i, wqbVar, mode);
            asb.x(this, mutate2, brb.ag, wqbVar, mode);
            go2 go2Var = new go2(mutate, mutate2);
            dy1 dy1Var = new dy1(this, getContext());
            this.y2 = dy1Var;
            dy1Var.setImageDrawable(go2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(nd6.M0(2131745544, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            dy1 dy1Var2 = this.y2;
            int i2 = brb.i6;
            asb.R(dy1Var2, brb.f0(J0(i2), 1, -1), null, asb.M(i2), wqbVar);
            this.n2.addView(this.y2, 2, dve.e(44, 44, 85));
            this.y2.setOnClickListener(new sw1(this, (byte) 5));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h2() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null && de2.V(zv1Var.e)) {
            d41.b0(zv1Var).f(ye7.t1(this.R).m4.p1.f(), new ow1(this, (byte) 10)).j();
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        iu6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        mz1 mz1Var = this.V0;
        if (mz1Var != null && document != null) {
            boolean isEmpty = mz1Var.j1.isEmpty();
            mz1Var.W();
            if (isEmpty) {
                mz1Var.Y(false);
            }
        }
    }

    public final void i0() {
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new rc0((wqb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(hm.L(28.0f));
            paint.setStrokeWidth(hm.L(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(nd6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new sw1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, dve.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        wqc wqcVar = this.r1;
        if (wqcVar != null) {
            wqcVar.k("destroy", true);
            zqc zqcVar = wqcVar.h;
            if (zqcVar != null) {
                hm.B2(zqcVar);
                wqcVar.h = null;
            }
            oqc oqcVar = wqcVar.L;
            if (oqcVar != null) {
                hm.B2(oqcVar);
                wqcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.V(this.q1);
        }
        io3 io3Var = this.j1;
        if (io3Var != null) {
            DictationAsr.V(io3Var.n0);
            io3Var.o();
            op3 op3Var = io3Var.F;
            if (op3Var != null) {
                op3Var.a();
            }
            db2 db2Var = io3Var.b0;
            if (db2Var != null) {
                db2Var.f = null;
            }
            hm.B2(io3Var.s);
            hm.B2(io3Var.w);
            this.j1 = null;
        }
        m89 m89Var = this.i1;
        if (m89Var != null) {
            m89Var.T = true;
            mic micVar = m89Var.n;
            if (micVar != null) {
                micVar.t0(false);
                m89Var.n.l0();
                m89Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            iu6 d0 = iu6.d0(this.R);
            long j2 = this.F3;
            zv1 zv1Var = this.E3;
            if (zv1Var != null && zv1Var.x4) {
                j = zv1Var.c();
            } else {
                j = 0;
            }
            m89 m89Var2 = this.i1;
            if (m89Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = m89Var2.getAudioLeft();
            }
            float f = audioLeft;
            m89 m89Var3 = this.i1;
            if (m89Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = m89Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        op7.f(this.R).n(this, op7.l2);
        op7.f(this.R).n(this, op7.o2);
        op7.f(this.R).n(this, op7.p2);
        op7.f(this.R).n(this, op7.m2);
        op7.f(this.R).n(this, op7.X5);
        op7.f(this.R).n(this, op7.b4);
        op7.f(this.R).n(this, op7.n2);
        op7.f(this.R).n(this, op7.k2);
        op7.f(this.R).n(this, op7.s);
        op7.f(this.R).n(this, op7.r2);
        op7.f(this.R).n(this, op7.t2);
        op7.f(this.R).n(this, op7.e2);
        op7.f(this.R).n(this, op7.z0);
        op7.f(this.R).n(this, op7.K);
        op7.f(this.R).n(this, op7.n1);
        op7.f(this.R).n(this, op7.s2);
        op7.f(this.R).n(this, op7.S2);
        op7.f(this.R).n(this, op7.Z2);
        op7.f(this.R).n(this, op7.i5);
        op7.f(this.R).n(this, op7.R3);
        op7.e().n(this, op7.l4);
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.z();
        }
        ix1 ix1Var = this.I0;
        if (ix1Var != null) {
            hm.r(ix1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            hm.c3(new m9(this.D3, (byte) 1));
        }
        rpa rpaVar = this.b2;
        if (rpaVar != null) {
            rpaVar.setDelegate(null);
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
    }

    public boolean i2(Runnable runnable) {
        return false;
    }

    public final void j(TLRPC.Document document) {
        a0();
        mz1 mz1Var = this.V0;
        int i = mz1Var.d1;
        iu6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = mz1Var.k1.isEmpty();
        mz1Var.k1 = iu6.d0(i).j0(0, true);
        l34 l34Var = mz1Var.z0;
        if (l34Var != null) {
            l34Var.f();
        }
        if (isEmpty) {
            mz1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void j2() {
        k2(1, 0, true, true);
    }

    public final void k(boolean z) {
        zv1 zv1Var;
        if (this.A6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.A6, true);
            this.A6 = -1;
        }
        ey1 ey1Var = this.D6;
        if (ey1Var != null) {
            hm.r(ey1Var);
            this.D6 = null;
        }
        this.B6 = false;
        ed edVar = this.y6;
        if (edVar != null) {
            edVar.e(false);
        }
        m();
        if (z && (zv1Var = this.E3) != null) {
            d41.b0(zv1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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

    public final void k1() {
        this.Y2 = true;
        wqc wqcVar = this.r1;
        if (wqcVar != null) {
            wqcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        jy1 jy1Var = this.r0;
        if (jy1Var != null) {
            jy1Var.e = false;
            jy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        ix1 ix1Var = new ix1(this, (byte) 10);
        this.i7 = ix1Var;
        hm.d3(ix1Var, 500L);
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
                    w();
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
                    ye7.t1(this.R).Y3.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = ye7.e1().getInt("kbd_height_land3", hm.L(f));
                    this.n3 = i5;
                }
                Point point = hm.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                zv1 zv1Var = this.E3;
                if (zv1Var != null && zv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) zv1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                jz1 jz1Var2 = this.w2;
                if (jz1Var2 != null) {
                    jz1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.Q7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!hm.E) {
                    hm.t1(this.F0);
                }
                rpa rpaVar = this.b2;
                if (rpaVar != null) {
                    this.p3 = i5;
                    rpaVar.requestLayout();
                    Q1(true, true);
                    x2(true);
                    n1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        ix1 ix1Var = new ix1(this, (byte) 1);
                        if (this.w) {
                            this.x = ix1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.Q7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, ix1Var, (byte) 12));
                            hm.d3(ey1Var, 50L);
                            qoVar.d();
                        }
                        requestLayout();
                    }
                }
                z5d z5dVar = this.Q7;
                if (z5dVar != null) {
                    ((d6d) z5dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    Q1(false, true);
                }
                this.U2 = -1;
                mz1 mz1Var2 = this.V0;
                if (mz1Var2 != null) {
                    if (i == 2 && !hm.D && !hm.E) {
                        this.v4 = false;
                        xz1 xz1Var = this.O3;
                        if (xz1Var != null) {
                            xz1Var.o(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        mz1Var2.setShowing(false);
                        jx1 jx1Var = new jx1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            z5d z5dVar2 = this.Q7;
                            mz1 mz1Var3 = this.V0;
                            if (z5dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(mz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(mz1Var3, property, mz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            qoVar.d();
                            this.W0.addListener(new v5(this, jx1Var, (byte) 13));
                        } else {
                            z3 = false;
                            this.x = jx1Var;
                        }
                        hm.d3(ey1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        xz1 xz1Var2 = this.O3;
                        if (xz1Var2 != null) {
                            xz1Var2.o(0.0f);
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
                    if (i != 2 || hm.D || hm.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            z5d z5dVar3 = this.Q7;
                            jz1 jz1Var4 = this.w2;
                            if (z5dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(jz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(jz1Var4, property, jz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rz1(this, i, b));
                            qoVar.d();
                            hm.d3(ey1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    ye7.t1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
                x2(true);
                z5d z5dVar4 = this.Q7;
                if (z5dVar4 != null) {
                    ((d6d) z5dVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                P(true);
            }
            if (this.o4 && i != 1) {
                z4 = false;
                c2(false, false, false, true);
            } else {
                z4 = false;
            }
            C2(z4);
            I();
        }
    }

    public final long l() {
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            return zv1Var.a();
        }
        return this.F3;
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
        ty1 ty1Var;
        this.Y2 = false;
        if (ye7.f1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                hm.d3(new ix1(this, (byte) 4), jArr[i]);
            }
        }
        ix1 ix1Var = this.i7;
        if (ix1Var != null) {
            hm.r(ix1Var);
            this.i7 = null;
        }
        if (!K0() || !z()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.W0();
                }
                if (this.G2 == 0 && (ty1Var = this.F0) != null) {
                    ty1Var.requestFocus();
                }
                hm.E3(this.F0);
                if (!hm.D && !this.o3 && !hm.E) {
                    this.Z3 = true;
                    ey1 ey1Var = this.g4;
                    hm.r(ey1Var);
                    hm.d3(ey1Var, 100L);
                }
            }
        }
    }

    public final void l2() {
        xz1 xz1Var = this.O3;
        if ((xz1Var == null || !xz1Var.g()) && fh3.y(this.F3)) {
            TLRPC.Chat N0 = ye7.t1(this.S.a).N0(Long.valueOf(-this.F3));
            d41 b0 = d41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (de2.p(N0)) {
                sb.append(nd6.M0(2131745303, null));
            }
            if (de2.u(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745300, null));
            }
            if (de2.t(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745301, null));
            }
            if (de2.o(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745304, null));
            }
            if (de2.l(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745305, null));
            }
            if (de2.v(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745299, null));
            }
            if (de2.s(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745302, null));
            }
            if (de2.m(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745306, null));
            }
            b0.G(2131624113, 3, nd6.a0("SendPlainTextRestrictionHint", null, 2131745288, sb.toString())).j();
        }
    }

    public final void m() {
        ed edVar = this.y6;
        if (edVar != null && edVar.d) {
            edVar.d = false;
            edVar.d();
        }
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

    public final boolean m1(android.view.View r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.m1(android.view.View):boolean");
    }

    public final void m2(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.m2(boolean):void");
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new tw1(this, (byte) 6));
        return ofFloat;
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
            H2(2, true);
            this.D1 = false;
            hm.d3(new ix1(this, (byte) 18), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public final void n1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            xz1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.L(72.0f);
            boolean z = this.W3;
            fn0 fn0Var = this.T7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        fn0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    fn0Var.a(true, false);
                }
            }
        }
    }

    public final boolean n2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || ye7.f1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ei5 ei5Var = new ei5(getContext(), 3);
        this.O = ei5Var;
        ei5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(nd6.a0(null, null, 2131744043, up4.i(this.R, this.F3)));
        this.O.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - hm.L(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, dve.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ei5 ei5Var2 = this.O;
        ei5Var2.r0 = new ix1(this, (byte) 3);
        ei5Var2.d = 8000L;
        ei5Var2.w();
        ye7.f1().edit().putInt("channelsuggesthint2", ye7.f1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final ValueAnimator o(boolean z) {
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof a02) && SystemClock.uptimeMillis() > this.H1) {
            a02 a02Var = (a02) getSendButtonInternal();
            a02Var.q0.e(true, 0.0f);
            a02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.f8;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(hm.R1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(hm.R1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(hm.R1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        ty1 ty1Var;
        j0();
        io3 io3Var = this.j1;
        boolean z = true;
        if (io3Var != null && io3Var.p0 && io3Var.r == 1) {
            io3Var.w();
        }
        ty1 ty1Var2 = this.F0;
        if (ty1Var2 != null && ty1Var2.length() > 0) {
            rx1 rx1Var = this.N4;
            rx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = rx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.B2();
            if (this.B0) {
                f = 0.5f;
            }
            rx1 rx1Var2 = this.P4;
            rx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = rx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.B2();
        }
        if (!this.u3 || (ty1Var = this.F0) == null || ty1Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            n0();
            this.X6 = false;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void o1() {
        long j;
        ye7.f1().edit().putInt("aihintshown", 3).apply();
        ye7.t1(this.R).R1().b();
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            j = zv1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.p1(this.t2);
                b1Var.f2 = new lx1(this, (byte) 1);
                mx1 mx1Var = new mx1(this, j, (byte) 0);
                b1Var.g2 = j;
                b1Var.j2 = mx1Var;
                b1Var.show();
                return;
            }
            return;
        }
        ty1 ty1Var = this.F0;
        if (ty1Var == null) {
            return;
        }
        p1(ty1Var.getText(), new lx1(this, (byte) 2));
    }

    public final void o2() {
        p2(true, false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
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
        View X;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (X = hm.X(this, motionEvent.getX(), motionEvent.getY())) != this.M && X != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ry1 ry1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.G7 != -1 && (ry1Var = this.n0) != null) {
            v66 v66Var = (v66) ry1Var.c.getLayoutManager();
            if (v66Var != null) {
                v66Var.g1(this.G7, this.H7);
            }
            this.G7 = -1;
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
        eq0 eq0Var = this.m0;
        ImageView imageView2 = this.S0;
        ux1 ux1Var = this.R0;
        if (eq0Var != null && eq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams();
            int L = hm.L(10.0f);
            eq0 eq0Var2 = this.m0;
            if (eq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = eq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = L + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int L2 = hm.L(10.0f);
                eq0 eq0Var3 = this.m0;
                if (eq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = eq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = L2 + measuredWidth4;
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ty1Var.getLayoutParams();
                int L3 = hm.L(57.0f);
                eq0 eq0Var4 = this.m0;
                if (eq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = eq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = L3 + measuredWidth3;
            }
            rm9 rm9Var = this.r2;
            if (rm9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) rm9Var.getLayoutParams();
                int L4 = hm.L(57.0f);
                eq0 eq0Var5 = this.m0;
                if (eq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = eq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = L4 + measuredWidth2;
            }
        } else {
            vaa vaaVar = this.q0;
            if (vaaVar != null && vaaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = hm.L(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = hm.L(7.0f) + i3;
                }
                ty1 ty1Var2 = this.F0;
                if (ty1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var2.getLayoutParams()).leftMargin = hm.L(54.0f) + i3;
                }
                rm9 rm9Var2 = this.r2;
                if (rm9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) rm9Var2.getLayoutParams()).leftMargin = hm.L(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin = hm.L(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = hm.L(3.0f);
                }
                ty1 ty1Var3 = this.F0;
                if (ty1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) ty1Var3.getLayoutParams()).leftMargin = hm.L(50.0f);
                }
                rm9 rm9Var3 = this.r2;
                if (rm9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) rm9Var3.getLayoutParams()).leftMargin = hm.L(50.0f);
                }
            }
        }
        if (S0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = hm.L(48.0f) + ((ViewGroup.MarginLayoutParams) ux1Var.getLayoutParams()).leftMargin;
            ty1 ty1Var4 = this.F0;
            if (ty1Var4 != null) {
                ((ViewGroup.MarginLayoutParams) ty1Var4.getLayoutParams()).leftMargin = hm.L(14.0f);
            }
            rm9 rm9Var4 = this.r2;
            if (rm9Var4 != null) {
                ((ViewGroup.MarginLayoutParams) rm9Var4.getLayoutParams()).leftMargin = hm.L(6.0f);
            }
        }
        y2();
        super.onMeasure(i, i2);
        dw1 dw1Var = this.l0;
        if (dw1Var != null) {
            eq0 eq0Var6 = this.m0;
            if (eq0Var6 != null) {
                dw1Var.setMeasuredButtonWidth(eq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - hm.L(2.0f);
            measureChild(this.l0, i, i2);
        }
        R();
        S();
        if (measuredHeight > 0 && sx1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(r53.h).setDuration(420L).start();
            }
            ei5 ei5Var = this.N;
            if (ei5Var != null) {
                ei5Var.setTranslationY((ei5Var.getTranslationY() + sx1Var.getMeasuredHeight()) - measuredHeight);
                um8.t(this.N.animate().translationY(0.0f), r53.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            b2(0, false);
            this.V0.r(false);
            c2(false, false, false, true);
        }
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            ArrayList arrayList = sjcVar.w;
            if (sjcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            pjc pjcVar = sjcVar.x;
            if (pjcVar != null) {
                pjcVar.cancel(true);
                sjcVar.x = null;
            }
            sjcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        t49 t49Var;
        t49 t49Var2;
        t49 t49Var3 = this.h1;
        if (t49Var3 != null && t49Var3.getAnimatedDrawable() == this.D5) {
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
                float L = hm.L(12.0f);
                this.h1.setPivotX(t49Var.getWidth() / 2.0f);
                this.h1.setPivotY((t49Var2.getHeight() / 2.0f) + L);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float L2 = L + hm.L(3.0f);
                    m89 m89Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * L2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * L2;
                    hya hyaVar = m89Var.I0;
                    hyaVar.S = sin;
                    hyaVar.T = cos;
                    m89Var.invalidate();
                }
            }
        }
    }

    public final void p0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            io3 io3Var = this.j1;
            if (io3Var == null || !io3Var.q()) {
                if (this.A0 && !this.b8 && zle.a(getContext())) {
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

    public final void p1(CharSequence charSequence, rfc rfcVar) {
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
        if (gd.b(this.R, l()) != null) {
            z = true;
        } else {
            z = false;
        }
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.I0 = new nx1(this, z, (byte) 0);
        b1Var.q1(charSequence);
        b1Var.T2 = new ix1(this, (byte) 24);
        b1Var.e2 = new ox1(this, rfcVar, (byte) 0);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.o1(j, z2, new mx1(this, j, (byte) 1));
        b1Var.show();
    }

    public final void p2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            sx1 sx1Var = this.f1;
            if ((sx1Var == null || sx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !V0()) {
                q1();
                ix1 ix1Var = this.W;
                if (ix1Var != null) {
                    hm.r(ix1Var);
                }
                ix1 ix1Var2 = new ix1(this, (byte) 19);
                this.W = ix1Var2;
                hm.d3(ix1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.T7.a(true, z);
                if (z3) {
                    ty1 ty1Var = this.F0;
                    if (ty1Var != null) {
                        ty1Var.requestFocus();
                    }
                    q1();
                    return;
                }
                return;
            }
            return;
        }
        sx1 sx1Var2 = this.f1;
        if ((sx1Var2 == null || sx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            q1();
        }
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        this.T6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.U6 = f;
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
        float f2 = this.U6;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.V6 = ofFloat;
        ofFloat.addUpdateListener(new tw1(this, (byte) 8));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(r53.g);
        this.V6.start();
    }

    public void q1() {
        if ((!K0() || !z()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                xz1Var.W0();
            }
            ty1 ty1Var = this.F0;
            if (ty1Var != null && !hm.E3(ty1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final void q2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(r53.h);
        ofFloat2.setDuration(250L);
        boolean z = rha.a;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        U2();
    }

    public final void r(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int L;
        int i3;
        q49 q49Var;
        boolean z3 = true;
        if (!this.d1 && this.i1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Z5 = z2;
        boolean z4 = this.J1;
        kd kdVar = this.W1;
        if (z4 == z2) {
            if (z2) {
                if (this.S1 != null) {
                    e2(false, false);
                    X1(z);
                    hm.r(kdVar);
                    hm.d3(kdVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = hm.L(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = hm.L(6.0f);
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
        layoutParams.leftMargin = hm.L(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = hm.L(f2);
        this.i1.setLayoutParams(layoutParams);
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sjcVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = hm.L(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = hm.L(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        t49 t49Var = this.h1;
        if (t49Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) t49Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    q49 q49Var2 = new q49(2131623977, hm.L(28.0f), hm.L(28.0f), false, null);
                    this.D5 = q49Var2;
                    q49Var2.E(true);
                }
                q49Var = this.D5;
            } else {
                q49Var = this.E5;
            }
            if (q49Var != null && this.h1.getAnimatedDrawable() != q49Var) {
                this.h1.setAnimation(q49Var);
                if (q49Var == this.D5) {
                    z3 = false;
                }
                q49Var.p0 = z3;
                I2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            L = -2;
        } else {
            L = hm.L(44.0f);
        }
        layoutParams4.height = L;
        this.f1.setLayoutParams(layoutParams4);
        sx1 sx1Var = this.f1;
        if (z2) {
            i3 = hm.L(44.0f);
        } else {
            i3 = 0;
        }
        sx1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new gy1(this));
            if (this.S1 == null) {
                frc frcVar = new frc(getContext(), this.K4, new hy1(this));
                this.S1 = frcVar;
                this.f1.addView(frcVar, dve.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            e2(false, false);
            X1(z);
            hm.r(kdVar);
            hm.d3(kdVar, 700L);
            return;
        }
        X1(false);
        this.i1.setNewStyleDelegate(null);
        frc frcVar2 = this.S1;
        if (frcVar2 != null) {
            this.f1.removeView(frcVar2);
            this.S1 = null;
        }
    }

    public final boolean r0() {
        io3 io3Var;
        ty1 ty1Var;
        if (!this.c7) {
            if (this.l1 && (io3Var = this.j1) != null && io3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (ty1Var = this.F0) != null && ty1Var.length() > 0) {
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
        if (!K0() || !z()) {
            zv1 zv1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(zv1Var)) {
                if (!hm.D && !hm.E && ((zv1Var == null || !zv1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                k2(i, 0, true, true);
                xz1 xz1Var = this.O3;
                if (xz1Var != null) {
                    xz1Var.W0();
                }
                ty1 ty1Var = this.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                }
                hm.E3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!hm.D && !this.o3 && !hm.E) {
                    if (zv1Var == null || !zv1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        mz1 mz1Var = this.V0;
                        if (mz1Var != null) {
                            mz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        ey1 ey1Var = this.g4;
                        hm.r(ey1Var);
                        hm.d3(ey1Var, 100L);
                    }
                }
            }
        }
    }

    public final boolean r2() {
        TLRPC.EncryptedChat encryptedChat;
        zv1 zv1Var = this.E3;
        if (zv1Var != null) {
            encryptedChat = zv1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && hm.W0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    public final void s(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.B0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = Z2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = hm.R1(0.55f, 1.0f, b10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        B2();
        this.R0.setRotation((1.0f - r53.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean s0() {
        io3 io3Var;
        if (this.l1 && (io3Var = this.j1) != null && io3Var.r()) {
            return true;
        }
        return false;
    }

    public final void s1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.s1():void");
    }

    public final void s2() {
        int i;
        if (this.F0 != null) {
            if (S0() && !this.p7) {
                i = 38;
            } else {
                i = 0;
            }
            int L = hm.L(1.5f + i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
            if (layoutParams.bottomMargin != L) {
                layoutParams.bottomMargin = L;
                this.F0.setLayoutParams(layoutParams);
            }
            rm9 rm9Var = this.r2;
            if (rm9Var != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rm9Var.getLayoutParams();
                if (layoutParams2.bottomMargin != L) {
                    layoutParams2.bottomMargin = L;
                    this.r2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(zj6 zj6Var) {
        K1(zj6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            F2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        wx1 wx1Var = this.m2;
        if (wx1Var != null) {
            wx1Var.setTranslationX(f);
        }
    }

    public void setButtons(s67 s67Var) {
        M1(s67Var, true, true);
    }

    public void setCaption(String str) {
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        mz1 mz1Var = this.V0;
        if (mz1Var != null) {
            mz1Var.setChatInfo(chatFull);
        }
        b02 b02Var = this.G0;
        if (b02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            b02Var.b = z;
            b02Var.invalidate();
        }
        if (de2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.m6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.t6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(xz1 xz1Var) {
        this.O3 = xz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        C2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new sw1(this, (byte) 6));
            TextPaint textPaint = null;
            this.u2.setContentDescription(nd6.M0(2131751287, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).start();
            this.d0 = ye7.t1(this.S.a).u1();
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                textPaint = ty1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(hm.L(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList != null && (str = tL_businessChatLink.message) != null) {
                setFieldText(q(fontMetricsInt, str, arrayList));
            } else {
                String str2 = tL_businessChatLink.message;
                if (str2 != null) {
                    setFieldText(str2);
                }
            }
            this.R2 = C();
            I1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            qrb qrbVar = this.e2;
            if (qrbVar != null) {
                qrbVar.setVisibility(8);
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
        this.w7 = j;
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
                    ow1 ow1Var = new ow1(this, (byte) 27);
                    this.H2 = ow1Var;
                    hm.d3(ow1Var, 600L);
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
        S1(charSequence, false);
    }

    public void setInAppInsetsController(z5d z5dVar) {
        this.Q7 = z5dVar;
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
            onLongClickListener = new qw1(this, (byte) 1);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        Y1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        ye7.t1(this.R);
        boolean z = f21.a;
        this.t2 = richMessage;
        J2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            d02 d02Var = this.Z0;
            if (d02Var != null) {
                d02Var.setExternalFrameClock(z);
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

    public void setSideButtonsForAttach(u02 u02Var) {
        qrb qrbVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        u02 u02Var2 = this.R7;
        if (u02Var2 != u02Var) {
            if (u02Var2 != null) {
                u02Var2.e(0, false, true);
            }
            this.R7 = u02Var;
            wx1 wx1Var = this.g2;
            if (wx1Var != null && (qrbVar = this.e2) != null && qrbVar.getVisibility() != 0) {
                if (u02Var != null && T0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (u02Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (u02Var != null) {
                    if (z && !S2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    u02Var.e(0, z3, true);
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(r53.h).setDuration(320L);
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
        P2();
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
        this.s6 = z;
        ty1 ty1Var = this.F0;
        if (ty1Var != null) {
            ty1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(du6 du6Var) {
        TL_stories.StoryItem storyItem;
        File file;
        String str;
        if (du6Var != null) {
            boolean z = du6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            xz1 xz1Var = this.O3;
            if (xz1Var != null) {
                storyItem = xz1Var.E0();
            } else {
                storyItem = null;
            }
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            s67 s67Var = this.I3;
            s67 threadMessage = getThreadMessage();
            u7a u7aVar = null;
            int i2 = this.v3;
            zv1 zv1Var = this.E3;
            if (zv1Var != null) {
                u7aVar = zv1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            e97 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            aq3 aq3Var = z2.N1;
            if (z2.I1) {
                u30 u30Var = z2.G1;
                if (u30Var != null && u30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = du6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = s67Var;
                    z2.s1 = threadMessage;
                    z2.t1 = storyItem;
                    z2.u1 = u7aVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    op7.f(z2.i1).k(op7.o2, new Object[0]);
                    op7.f(z2.i1).k(op7.r2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(du6Var.h), Float.valueOf(du6Var.i));
                    return;
                } else if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            aq3Var.a(z2.M1);
            aq3Var.c(new dp6(z2, i2, du6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, s67Var, storyItem));
        }
    }

    public final void t(haa haaVar) {
        xz1 xz1Var = this.O3;
        if (xz1Var != null) {
            haaVar.H = xz1Var.E0();
            haaVar.J = this.O3.J();
        }
    }

    public final void t0() {
        float f;
        db2 G0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.Z7);
                    G0.getLocationInWindow(this.a8);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + iArr2[1]) - hm.L(8.0f)) - hm.L(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.b6) + this.c6)));
                    if (Math.abs(f - this.Y7) >= 0.5f && (f != 0.0f || this.Y7 == 0.0f)) {
                        return;
                    }
                    this.Y7 = f;
                    this.D2.setTranslationY(this.b6 + this.c6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.Y7) >= 0.5f) {
            }
            this.Y7 = f;
            this.D2.setTranslationY(this.b6 + this.c6 + f);
        }
    }

    public final void t1(CharSequence charSequence, CharSequence charSequence2, String str) {
        zv1 zv1Var;
        if (this.F0 != null && (zv1Var = this.E3) != null) {
            ye7.t1(this.R);
            boolean z = f21.a;
            qj9 qj9Var = new qj9(str);
            qj9Var.h = charSequence;
            qj9Var.n = charSequence2;
            qj9Var.setResourceProvider(this.K4);
            qj9Var.K = zv1Var;
            qj9Var.s = zv1Var.U;
            qj9Var.w = zv1Var.a0;
            qj9Var.M = new ow1(this, (byte) 17);
            qj9Var.L = new ow1(this, (byte) 18);
            zv1Var.presentFragment(qj9Var);
        }
    }

    public final void t2() {
        sx1 sx1Var;
        boolean z;
        TL_agent.settings settingsVar;
        if (this.F0 != null && (sx1Var = this.n2) != null) {
            nc c = nc.c(this.R);
            long j = this.F3;
            if (j > 0 && c.f(j) && !c.e) {
                c.h();
            }
            int i = this.R;
            long j2 = this.F3;
            int i2 = uc.h;
            nc c2 = nc.c(i);
            boolean z2 = true;
            if (j2 > 0 && c2.f(j2) && (settingsVar = c2.d) != null && !TextUtils.isEmpty(settingsVar.active_provider)) {
                z = true;
            } else {
                z = false;
            }
            int i3 = 8;
            if (z && this.j7 == null) {
                uc ucVar = new uc(getContext(), this.R, this.E3, this.K4);
                this.j7 = ucVar;
                ucVar.setVisibility(8);
                sx1Var.addView(this.j7, dve.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
            }
            uc ucVar2 = this.j7;
            if (ucVar2 != null) {
                if (ucVar2.getVisibility() != 0) {
                    z2 = false;
                }
                if (z2 != z) {
                    uc ucVar3 = this.j7;
                    if (z) {
                        i3 = 0;
                    }
                    ucVar3.setVisibility(i3);
                    dc dcVar = this.o7;
                    if (z) {
                        f2(false);
                        m2(false);
                        getViewTreeObserver().addOnPreDrawListener(dcVar);
                    } else {
                        getViewTreeObserver().removeOnPreDrawListener(dcVar);
                    }
                    D2(this.t7);
                    requestLayout();
                }
            }
            s2();
        }
    }

    public final void u(float f) {
        m89 m89Var;
        int i;
        this.U1 = f;
        m89 m89Var2 = this.i1;
        int i2 = 0;
        if (m89Var2 != null) {
            m89Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float R1 = hm.R1(1.0f, 0.94f, f);
            this.i1.setPivotX(hm.L(17.0f));
            this.i1.setPivotY(m89Var.getHeight() / 2.0f);
            this.i1.setScaleX(R1);
            this.i1.setScaleY(R1);
            this.i1.setTranslationX((-hm.L(20.0f)) * f);
            m89 m89Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            m89Var3.setVisibility(i);
        }
        frc frcVar = this.S1;
        if (frcVar != null) {
            frcVar.setModeProgress(f);
            frc frcVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            frcVar2.setVisibility(i2);
        }
    }

    public final boolean u0() {
        if (DictationAsr.G() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!a6f.a() || !ye7.f1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void u1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (!f2f.b(this.R, this.F3) && !ye7.t1(this.R).T3.contains(Long.valueOf(this.F3))) {
            jk.n(this.E3, ye7.t1(this.R).Y1(Long.valueOf(this.F3)), new vj1(this, ow1Var, (byte) 25), new ow1(this, (byte) 4));
            return;
        }
        ow1Var.run();
    }

    public final void u2() {
        boolean z;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            if (gd.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            ed edVar = this.y6;
            if (edVar == null) {
                if (z) {
                    edVar = new ed(cy1Var);
                    this.y6 = edVar;
                    cy1Var.h0 = edVar;
                    cy1Var.j0 = this;
                } else {
                    return;
                }
            }
            if (edVar.b != z) {
                edVar.b = z;
                edVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        wqb wqbVar = this.K4;
        try {
            ty1 ty1Var = this.F0;
            if (ty1Var != null) {
                asb.l(ty1Var, 34, brb.Me, wqbVar);
                asb.v(this.F0, brb.Ne, wqbVar);
                asb.y(this.F0, brb.mg, wqbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(brb.Sf));
            }
            b02 b02Var = this.G0;
            if (b02Var != null) {
                ((yoa) b02Var.c).setTextColor(J0(brb.Nl));
                b02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(brb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            cy1 cy1Var = this.K0;
            if (cy1Var != null && this.L0 != 0 && cy1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !b1()) {
                    i2 = brb.Nl;
                } else {
                    i2 = brb.Pe;
                }
                int J0 = J0(i2);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    brb.F1(cy1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        K();
        io3 io3Var = this.j1;
        if (io3Var != null) {
            io3Var.P();
        }
        I2();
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
        d02 d02Var = this.Z0;
        if (d02Var != null && (textPaint = d02Var.G) != null) {
            textPaint.setColor(d02Var.J.J0(brb.G6));
        }
        sjc sjcVar = this.g1;
        if (sjcVar != null) {
            sjcVar.e.setColor(brb.w0(null, brb.a7, false));
            sjcVar.M = 0;
            qjc qjcVar = sjcVar.Q;
            if (qjcVar != null) {
                qjcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(brb.p7));
            } else {
                numberTextView.setTextColor(J0(brb.y6));
            }
        }
        J0(brb.Tf);
        ry1 ry1Var = this.n0;
        if (ry1Var != null) {
            ry1Var.d.setColor(brb.w0(null, brb.zj, false));
            jm0 jm0Var = ry1Var.r;
            if (jm0Var != null) {
                jm0Var.updateColors();
            }
            ry1Var.invalidate();
        }
        jz1 jz1Var = this.w2;
        if (jz1Var != null) {
            jz1Var.d();
        }
        if (this.b1) {
            i = J0(brb.Nl);
        } else {
            i = -1;
        }
        ay1 ay1Var = this.c1;
        if (ay1Var != null && (!this.C7 || i != this.A7)) {
            this.C7 = true;
            this.A7 = i;
            ay1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int J02 = J0(brb.i6);
        if (!this.D7 || J02 != this.B7) {
            this.D7 = true;
            this.B7 = J02;
            ux1 ux1Var = this.R0;
            if (ux1Var != null) {
                ux1Var.setBackground(brb.f0(J02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int L = hm.L(1.0f);
                int L2 = hm.L(3.0f);
                imageView.setBackground(brb.W(hm.L(19.0f), J02, L, L2, L, L2));
            }
        }
    }

    public boolean v() {
        return false;
    }

    public final boolean v0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, s67 s67Var, s67 s67Var2, cr1 cr1Var) {
        zv1 zv1Var;
        int i;
        TLRPC.User Y1;
        int i2 = 0;
        if (keyboardButtonProto != null && s67Var2 != null && ((zv1Var = this.E3) == null || zv1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) ekb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            u7a u7aVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                hm.g(tL_inlineButtonTypeCopy.copy_text);
                d41.b0(zv1Var).i(nd6.a0(null, null, 2131750817, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    haa b = haa.b(tL_keyboardButton.text, this.F3, s67Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (zv1Var != null) {
                        u7aVar = zv1Var.X6();
                    }
                    b.K = u7aVar;
                    b.O = this.w7;
                    this.w7 = 0L;
                    this.K0.setEffect(0L);
                    jaa.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (m11.A(tL_inlineButtonTypeUrl.url)) {
                    m11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, cr1Var);
                    return true;
                }
                jk.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, cr1Var, null, this.K4);
                return true;
            } else if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                zv1Var.Sb(2, s67Var2);
                return true;
            } else if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) ekb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                zv1Var.na();
                f51 f51Var = zv1Var.Y1;
                if (f51Var != null) {
                    f51Var.P2 = false;
                    f51Var.u3.setVisibility(8);
                    f51Var.D1(false, bool);
                    return false;
                }
            } else if (ekb.b(keyboardButtonProto)) {
                TLRPC.Message message = s67Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                kz1 kz1Var = new kz1(this, s67Var2, j2, keyboardButtonProto, s67Var, ye7.t1(this.R).Y1(Long.valueOf(j)));
                if (!f2f.b(this.R, j2) && !ye7.t1(this.R).T3.contains(Long.valueOf(j2))) {
                    jk.n(zv1Var, ye7.t1(this.R).Y1(Long.valueOf(this.F3)), new ag2(this, kz1Var, j2, (byte) 16), null);
                    return true;
                }
                kz1Var.run();
                return true;
            } else if (ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = nd6.M0(2131745119, "ShareYouLocationTitle");
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745121, "ShareYouLocationInfo");
                alertDialog$Builder.j(nd6.M0(2131747526, "OK"), new jf(this, s67Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                zv1Var.showDialog(ieVar);
                return true;
            } else if (!ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!zv1Var.Va(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = s67Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User Y12 = ye7.t1(this.S.a).Y1(Long.valueOf(j3));
                            if (Y12 != null) {
                                setFieldText("@" + nec.p(Y12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = te4.j(1, "onlySelect", "dialogsType", true);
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
                            bl3 bl3Var = new bl3(j5);
                            bl3Var.E2 = new jf(this, s67Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            zv1Var.presentFragment(bl3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ye7.t1(this.R).Y1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        zv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && s67Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                Y1 = getParentFragment().i();
                            } else {
                                Y1 = ye7.t1(this.R).Y1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = Y1;
                            if (user != null) {
                                y13.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new kv0(this, s67Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            rw1 rw1Var = new rw1(this, s67Var2, tL_buttonTypeRequestPeer);
                            uk7 uk7Var = uk7.p2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || uk7.p2 != null) {
                                return false;
                            }
                            uk7 uk7Var2 = new uk7(Q, i, bool2, bool3, rw1Var);
                            uk7Var2.show();
                            uk7.p2 = uk7Var2;
                            return false;
                        } else {
                            Bundle j6 = te4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = s67Var2.k;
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
                                fd4.g(e, true);
                            }
                            bl3 bl3Var2 = new bl3(j6);
                            bl3Var2.E2 = new rw1(this, s67Var2, tL_buttonTypeRequestPeer);
                            zv1Var.presentFragment(bl3Var2);
                            return false;
                        }
                    } else {
                        fd4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                jaa.B(this.R).m0(true, s67Var2, keyboardButtonProto, null, null, zv1Var);
                return true;
            }
        }
        return false;
    }

    public final boolean v1() {
        if (this.W0 != null) {
            return true;
        }
        return false;
    }

    public final void v2() {
        float f;
        wx1 wx1Var = this.g2;
        if (wx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.K7;
        cy1 cy1Var = this.K0;
        if (cy1Var != null) {
            f = cy1Var.getAlpha() * (-b10.d(56.0f, cy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        wx1Var.setTranslationX(f2 + f);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            z5d z5dVar = this.Q7;
            ViewGroup viewGroup = this.c2;
            mz1 mz1Var = this.V0;
            if (z5dVar == null) {
                viewGroup.addView(mz1Var);
            } else {
                viewGroup.addView(mz1Var, dve.c(-1.0f, -1));
            }
        }
    }

    public final void w0() {
        CharSequence textToUse;
        w67 w67Var;
        e97 b;
        TLRPC.Chat chat;
        int i;
        e97 b2;
        s67 s67Var = this.O2;
        if (s67Var != null) {
            boolean o5 = s67Var.o5();
            zv1 zv1Var = this.E3;
            if (o5 && !de2.z(this.R, 24, s67.B0(this.O2.k))) {
                if (zv1Var == null || (b2 = zv1Var.y5) == null) {
                    b2 = e97.b(this.O2.k.suggested_post);
                }
                if (!e0b.R(this.R, b2.a)) {
                    if (zv1Var != null) {
                        zv1Var.xc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    hm.A3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!ye7.t1(this.R).N3() && ye7.t1(this.R).m4.p1.f() > this.e0) {
                    h2();
                    return;
                }
                return;
            }
            if (this.G2 != 0) {
                b2(0, true);
                this.V0.r(false);
                if (this.o4) {
                    c2(false, true, false, true);
                    this.a4 = true;
                    hm.d3(new ow1(this, (byte) 0), 200L);
                }
            }
            ty1 ty1Var = this.F0;
            if (ty1Var == null) {
                textToUse = "";
            } else {
                textToUse = ty1Var.getTextToUse();
            }
            s67 s67Var2 = this.O2;
            if (s67Var2 == null || s67Var2.D != 19) {
                textToUse = hm.m1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    hm.A3(-3.0f, this.F0, null);
                    xx0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = iu6.d0(this.R).Y(charSequenceArr, r2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                s67 s67Var3 = this.O2;
                s67Var3.y1 = charSequenceArr[0];
                s67Var3.z1 = Y;
                s67Var3.A1 = this.N3;
                if (zv1Var != null && (chat = zv1Var.e) != null && (((i = s67Var3.D) == 0 || i == 19) && !de2.m(chat))) {
                    s67 s67Var4 = this.O2;
                    s67Var4.A1 = false;
                    TLRPC.Message message = s67Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (zv1Var != null && (w67Var = zv1Var.x5) != null) {
                    if (zv1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        s67 s67Var5 = this.O2;
                        s67Var5.A1 = false;
                        int i2 = s67Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            s67Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = w67Var.v;
                        s67 s67Var6 = this.O2;
                        if (webPage != null) {
                            s67Var6.A1 = false;
                            TLRPC.Message message2 = s67Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = zv1Var.x5.v;
                        } else {
                            s67Var6.A1 = false;
                            int i3 = s67Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = s67Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    w67 w67Var2 = zv1Var.x5;
                    message4.invert_media = w67Var2.r;
                    if (w67Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = w67Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    s67 s67Var7 = this.O2;
                    s67Var7.A1 = false;
                    int i4 = s67Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = s67Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.o5()) {
                    haa a = haa.a(s67.B0(this.O2.k), this.O2.y1.toString());
                    if (zv1Var == null || (b = zv1Var.y5) == null) {
                        b = e97.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = fh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.t2();
                    s67 s67Var8 = this.O2;
                    a.r = s67Var8;
                    a.D = s67Var8;
                    boolean z2 = s67Var8.F0() instanceof TLRPC.TL_document;
                    s67 s67Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) s67Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = s67Var9.k.media;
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
                    jaa.B(this.R).q0(a);
                } else {
                    jaa B = jaa.B(this.R);
                    s67 s67Var10 = this.O2;
                    B.s(s67Var10, null, null, null, null, null, null, null, false, s67Var10.t2(), null);
                }
            }
            P1(null, null, false);
        }
    }

    public boolean w1() {
        return true;
    }

    public final void w2() {
        float f;
        int i;
        v2();
        qrb qrbVar = this.e2;
        if (qrbVar != null) {
            qrbVar.setTranslationX(this.E + this.y + this.K7);
            if (SystemClock.uptimeMillis() < this.J7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            qrbVar.setAlpha(f);
            if (qrbVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            qrbVar.setVisibility(i);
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

    public final boolean x(boolean z) {
        if (SystemClock.uptimeMillis() >= this.J7 && !z && this.Q3 == null && !Y0() && !S2()) {
            return false;
        }
        return true;
    }

    public final void x0(Canvas canvas, boolean z) {
        Paint paint;
        if (!this.i6) {
            return;
        }
        int A = (int) te4.A(1.0f, this.m6, brb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = brb.i3.getIntrinsicHeight() + A;
        if (z) {
            brb.i3.setAlpha((int) (this.m6 * 255.0f));
            brb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            brb.i3.draw(canvas);
        }
        if (this.h6) {
            int J0 = J0(brb.Je);
            Paint paint2 = this.l6;
            paint2.setColor(J0);
            if (rha.f() && this.b2 != null) {
                this.n6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.H(canvas, getTop(), this.n6, paint2, false);
                return;
            }
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint2);
            return;
        }
        float f = intrinsicHeight;
        float width = getWidth();
        float height = getHeight();
        wqb wqbVar = this.K4;
        if (wqbVar != null) {
            paint = wqbVar.d("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = brb.T0("paintChatComposeBackground");
        }
        canvas.drawRect(0.0f, f, width, height, paint);
    }

    public final boolean x1() {
        if (this.s7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.s7) {
            return true;
        }
        this.s7 = 0L;
        return false;
    }

    public final void x2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.x2(boolean):void");
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        qrb qrbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(qrbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(qrbVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final boolean y0(Canvas canvas, jfc jfcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.O7.d(this.F0.canScrollVertically(-1));
        float d2 = this.P7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) jfcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + hm.L(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) jfcVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.M7;
        Paint paint = this.L7;
        Matrix matrix = this.N7;
        if (i > 0) {
            RectF rectF = hm.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - hm.L(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(5.0f), this.F0.getY() + this.I2 + hm.L(13.0f));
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
            RectF rectF2 = hm.P;
            rectF2.set(this.F0.getX() - hm.L(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - hm.L(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + hm.L(f2), this.F0.getY() + this.F0.getMeasuredHeight() + hm.L(2.0f) + 1.0f);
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

    public final void y1(ei5 ei5Var) {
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
                getLocationInWindow(this.I6);
                boolean z = cy1Var.getParent() instanceof View;
                int[] iArr2 = this.J6;
                if (z) {
                    ((View) cy1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = cy1Var.getLeft() + iArr2[0];
                    iArr2[1] = cy1Var.getTop() + iArr2[1];
                } else {
                    cy1Var.getLocationInWindow(iArr2);
                }
                float width = cy1Var.getWidth() / 2.0f;
                RectF rectF = this.K6;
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
                float L = ((iArr2[1] - iArr[1]) + f) - hm.L(5.0f);
                int max = Math.max(0, Math.min(hm.L(8.0f), (int) Math.floor((getWidth() - f3) - hm.L(28.0f))));
                if (ei5Var.getPaddingRight() != max) {
                    ei5Var.setPadding(hm.L(8.0f), 0, max, 0);
                }
                ei5Var.p(1.0f, -((getWidth() - max) - f3));
                float L2 = L - hm.L(200.0f);
                if (Math.abs(ei5Var.getTranslationY() - L2) > 0.5f) {
                    ei5Var.setTranslationY(L2);
                }
            } else if (ei5Var.W) {
                ei5Var.f(true);
            }
        }
    }

    public final void y2() {
        int d;
        v66 v66Var;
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
            rpa rpaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (rpaVar.getMeasuredHeight() - i) - hm.L(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = b10.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = b10.d(162.8f, rpaVar.getMeasuredHeight(), 0);
            } else {
                d = b10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, rpaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.G7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (v66Var = (v66) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = v66Var.m(K0)) != null) {
                    this.G7 = K0;
                    this.H7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, hm.L(8.0f));
            }
        }
    }

    public final boolean z() {
        eq0 eq0Var = this.m0;
        if (eq0Var != null && eq0Var.w) {
            return true;
        }
        return false;
    }

    public final void z0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.z0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public final void z1() {
        boolean z;
        qrb qrbVar = this.e2;
        if (qrbVar != null) {
            if (this.F >= 0.05f && qrbVar.getVisibility() == 0 && qrbVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                w2();
            }
            if (z && this.y > hm.L(8.0f)) {
                this.y = hm.L(8.0f);
                w2();
            }
            if (z) {
                qrbVar.setPivotX(qrbVar.getWidth());
                qrbVar.setPivotY(qrbVar.getHeight() / 2.0f);
                qrbVar.setScaleX(0.88f);
                qrbVar.setScaleY(0.88f);
            }
        }
    }

    public final void z2(boolean z) {
        if (this.c8 != 1 && this.F3 > 0) {
            W();
        }
        eq0 eq0Var = this.m0;
        if (eq0Var != null) {
            eq0Var.setWebView(K0());
        }
        x2(z);
    }

    @Override
    public gv3 getEditField() {
        return this.F0;
    }

    @Override
    public zv1 getParentFragment() {
        return this.E3;
    }

    public void Z0() {
    }

    public void F0(Menu menu) {
    }

    public void h1(float f) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public void j1(int i, int i2) {
    }
}
