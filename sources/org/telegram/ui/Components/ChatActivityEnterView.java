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
public class ChatActivityEnterView extends FrameLayout implements ap7, ipa, f7b, ohb, b94, hqb {
    public static long W7;
    public static final int X7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public gy1 A5;
    public int A6;
    public ej6 A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public long B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public float C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public j49 D5;
    public gx1 D6;
    public final Paint D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final dx1 E2;
    public final cv1 E3;
    public Drawable E4;
    public j49 E5;
    public long E6;
    public final LinearGradient E7;
    public float F;
    public wx1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public final Matrix F7;
    public float G;
    public final fz1 G0;
    public t43 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public jh5 G6;
    public final lm G7;
    public float H;
    public int H0;
    public long H1;
    public pv1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public boolean H6;
    public final lm H7;
    public float I;
    public pv1 I0;
    public boolean I1;
    public int I2;
    public y57 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public o5d I7;
    public float J;
    public final y6a J0;
    public boolean J1;
    public gd9 J2;
    public y57 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public yz1 J7;
    public boolean K;
    public final ex1 K0;
    public ll0 K1;
    public Editable K2;
    public ru1 K3;
    public final kqb K4;
    public float K5;
    public final RectF K6;
    public final c94 K7;
    public TLRPC.UserFull L;
    public int L0;
    public jl0 L1;
    public boolean L2;
    public y57 L3;
    public final boolean L4;
    public aya L5;
    public qn3 L6;
    public final fm0 L7;
    public jh5 M;
    public x77 M0;
    public jl0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final gx1 M4;
    public float M5;
    public final RectF M6;
    public final fm0 M7;
    public jh5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final tw1 N4;
    public long N5;
    public tqc N6;
    public final fm0 N7;
    public jh5 O;
    public qx1 O0;
    public float O1;
    public y57 O2;
    public az1 O3;
    public final tw1 O4;
    public Bitmap O5;
    public final RectF O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public sy1 P3;
    public final tw1 P4;
    public float P5;
    public String P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final tw1 Q4;
    public float Q5;
    public long Q6;
    public float Q7;
    public int R;
    public final ww1 R0;
    public final int[] R1;
    public vy1 R2;
    public String R3;
    public final tw1 R4;
    public float R5;
    public uv3 R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public vqc S1;
    public TLRPC.ChatFull S2;
    public y57 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public final int[] S7;
    public boolean T;
    public yw1 T0;
    public boolean T1;
    public boolean T2;
    public fhc T3;
    public long T4;
    public float T5;
    public boolean T6;
    public boolean T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public float U6;
    public int U7;
    public gb V;
    public py1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public ValueAnimator V6;
    public int V7;
    public iw1 W;
    public AnimatorSet W0;
    public final jc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public byte W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public y57 X3;
    public float X4;
    public boolean X5;
    public boolean X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public final Paint Y5;
    public int Y6;
    public hz1 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public boolean Z5;
    public final pv1 Z6;
    public int a;
    public lj1 a0;
    public final a a1;
    public cz1 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public final pv1 a6;
    public final gx1 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final jpa b2;
    public y57 b3;
    public boolean b4;
    public float b5;
    public float b6;
    public ValueAnimator b7;
    public a8 c;
    public NumberTextView c0;
    public final cx1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public boolean c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public j49 d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final drb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public l43 f0;
    public uw1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public hjc g1;
    public final yw1 g2;
    public AnimatorSet g3;
    public final gx1 g4;
    public boolean g5;
    public boolean g6;
    public final int[] g7;
    public float h;
    public boolean h0;
    public m49 h1;
    public final gc h2;
    public AnimatorSet h3;
    public final gf0 h4;
    public long h5;
    public boolean h6;
    public boolean h7;
    public boolean i0;
    public f89 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final sx1 i4;
    public boolean i5;
    public boolean i6;
    public iw1 i7;
    public String j0;
    public ln3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public final fn2[] j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public long k7;
    public gv1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public ep0 m0;
    public boolean m1;
    public yw1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public byte m7;
    public float n;
    public tx1 n0;
    public boolean n1;
    public final uw1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public final Rect n6;
    public boolean n7;
    public dp0 o0;
    public boolean o1;
    public final uw1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public boolean o6;
    public long o7;
    public boolean p0;
    public Drawable p1;
    public final uw1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public final pv1 p6;
    public Paint p7;
    public paa q0;
    public final pv1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public a8 q6;
    public Paint q7;
    public float r;
    public lx1 r0;
    public mqc r1;
    public hm9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public ArrayList r6;
    public boolean r7;
    public float s;
    public pv1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public boolean s6;
    public int s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public View t6;
    public int t7;
    public int u0;
    public float u1;
    public ex1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public pv1 v0;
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
    public my1 w2;
    public boolean w3;
    public boolean w4;
    public jl0 w5;
    public boolean w6;
    public py w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public jl0 x5;
    public ww4 x6;
    public gv5 x7;
    public float y;
    public boolean y0;
    public float y1;
    public fx1 y2;
    public boolean y3;
    public final g y4;
    public final og5 y5;
    public cc y6;
    public int y7;
    public boolean z0;
    public float z1;
    public yw1 z2;
    public boolean z3;
    public final on z4;
    public boolean z5;
    public co3 z6;
    public int z7;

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
        public final gk0 h;
        public float h0;
        public float i0;
        public final gk0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            gk0 gk0Var = new gk0(11, 360928);
            this.h = gk0Var;
            gk0 gk0Var2 = new gk0(12, 360928);
            this.n = gk0Var2;
            this.r = gl.O(41.0f);
            this.s = gl.M(30.0f);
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
            zjc.l(this, mVar);
            gk0Var.a = gl.M(47.0f);
            gk0Var.b = gl.M(55.0f);
            gk0Var.b();
            gk0Var2.a = gl.M(47.0f);
            gk0Var2.b = gl.M(55.0f);
            gk0Var2.b();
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
                return mqb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return dp1.v(i, i, i, 1.0f);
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
            kqb kqbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231514).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = pqb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.x(this, mutate, i, kqbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231522).mutate();
            chatActivityEnterView.E4 = mutate2;
            nrb.x(this, mutate2, i, kqbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232713).mutate();
            chatActivityEnterView.F4 = mutate3;
            nrb.x(this, mutate3, i, kqbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231513).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = pqb.Nl;
            nrb.x(this, mutate4, i2, kqbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231521).mutate();
            chatActivityEnterView.C4 = mutate5;
            nrb.x(this, mutate5, i2, kqbVar, mode);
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
            float min = Math.min(measuredHeight - y, gl.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = gl.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - gl.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - gl.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * gl.S1(f3, O, f19);
            float S1 = gl.S1(f, f4, f19);
            float S12 = gl.S1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = mqb.B(k2, 0.09f, 1.0f, gl.S1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = gl.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = gl.S1(S1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float S13 = gl.S1(S12, f17, g);
            float min2 = Math.min(gl.S1((S1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (gl.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, S13 - f23, cos, S13 + f23);
            int f24 = en2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.J0(pqb.Uf), chatActivityEnterView.J0(pqb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(S1, S12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(gl.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f26 = S1 - f25;
                if (f26 <= 0.0f) {
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                    f7 = S1;
                    f8 = S12;
                } else {
                    double i2 = (Utilities.i(1.0f - (((f26 - f23) - f21) / (f23 + f21)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i2);
                    double radians2 = (float) Math.toRadians(i2);
                    float cos2 = (((float) Math.cos(radians2)) * f23) + f25;
                    float sin = S13 - (((float) Math.sin(radians2)) * f23);
                    f8 = S12;
                    float sin2 = (((float) Math.sin(radians2)) * f23) + S13;
                    double d = radians;
                    float cos3 = S1 - (((float) Math.cos(d)) * f21);
                    iArr3 = iArr7;
                    float sin3 = f8 - (((float) Math.sin(d)) * f21);
                    f7 = S1;
                    float sin4 = (((float) Math.sin(d)) * f21) + f8;
                    float f27 = (cos2 + cos3) / 2.0f;
                    float f28 = (S13 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f29 = f28 - max2;
                    iArr2 = iArr6;
                    path2.cubicTo(gl.S1(cos2, f27, 0.55f), gl.S1(sin, f29, 0.9f), gl.S1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(gl.S1(f27, cos3, 0.3f), f29, gl.S1(cos3, f27, 0.55f), gl.S1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(gl.S1(cos3, f27, 0.55f), gl.S1(sin4, f30, 0.9f), gl.S1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(gl.S1(f27, cos2, 0.3f), f30, gl.S1(cos2, f27, 0.55f), gl.S1(sin2, f30, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr2 = iArr6;
                iArr3 = iArr7;
                f7 = S1;
                f8 = S12;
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
                f89 f89Var = chatActivityEnterView.i1;
                f89Var.Q.set(rectF);
                f89Var.R = -1.0f;
                f89Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                f89 f89Var2 = chatActivityEnterView.i1;
                f89Var2.Q.set(rectF2);
                f89Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                f89Var2.invalidate();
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
                    centerX = gl.S1(centerX, f33, f13);
                    f32 = gl.S1(f32, f34, f13);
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
                f89 f89Var3 = chatActivityEnterView.i1;
                f89Var3.Q.set(rectF2);
                f89Var3.R = f12;
                f89Var3.invalidate();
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
            int i = pqb.Uf;
            paint.setColor(chatActivityEnterView.J0(i));
            this.h.d.setColor(en2.o(chatActivityEnterView.J0(i), 38));
            this.n.d.setColor(en2.o(chatActivityEnterView.J0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > gl.M(140.0f)) {
                measuredWidth = gl.M(140.0f);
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
        public hf0 J;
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
            if (gl.q.x <= gl.M(320.0f)) {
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
            textPaint.setTextSize(gl.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            ck9.p(textPaint2, gl.M(15.0f));
            int i = pqb.Nl;
            int i2 = ChatActivityEnterView.X7;
            paint.setColor(ChatActivityEnterView.this.J0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(gl.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = sc6.M0(2131745033, null);
            this.d = M0;
            String M02 = sc6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = pqb.eg;
            int i2 = ChatActivityEnterView.X7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int J0 = chatActivityEnterView.J0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(J0);
            int i3 = pqb.dg;
            int J02 = chatActivityEnterView.J0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(J02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            hf0 h0 = pqb.h0(gl.M(60.0f), 0, en2.o(chatActivityEnterView.J0(i3), 26));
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
            hf0 hf0Var = this.J;
            if (hf0Var != null) {
                hf0Var.jumpToCurrentState();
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
                    int M3 = gl.M(16.0f) + staticLayout.getWidth();
                    if (gl.B(chatActivityEnterView.J0(pqb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        J0 = lVar.s.getColor();
                    } else {
                        J0 = chatActivityEnterView.J0(pqb.eg);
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
                        this.w = gl.M(16.0f);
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
                            this.w = (-gl.M(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = gl.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                    float M5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + gl.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * gl.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                        if (chatActivityEnterView.r7) {
                            paint = chatActivityEnterView.p7;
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
                        hz1 hz1Var = chatActivityEnterView.Z0;
                        if (hz1Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = hz1Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + gl.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - gl.M(f9)) + i2, f4);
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
                        measuredHeight -= gl.M(12.0f) - f4;
                        M2 = i;
                    } else {
                        M2 = (f7 + f3) - (gl.M(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.F.getWidth() + M2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-gl.M(f5), -gl.M(f5));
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
                    path.setLastPoint(gl.O(2.5f), f - gl.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(gl.O(2.5f), gl.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(gl.O(4.0f), f2 - gl.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(gl.O(4.0f), gl.O(5.0f) + f2);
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
                        az1 az1Var = chatActivityEnterView.O3;
                        if (chatActivityEnterView.P) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        az1Var.H1(5, 0, i, chatActivityEnterView.o7, 0L, true);
                        ex1 ex1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.o7 = 0L;
                        ex1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.z0(0);
                        MediaController.z().G0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    ot6 d0 = ot6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    cv1 cv1Var = chatActivityEnterView.E3;
                    if (cv1Var != null && cv1Var.x4) {
                        j = cv1Var.c();
                    }
                    d0.E1(j2, j, null);
                    chatActivityEnterView.D2(2, true);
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

    public ChatActivityEnterView(Activity activity, jpa jpaVar, cv1 cv1Var, boolean z, kqb kqbVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        az1 az1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i6 = pdc.t0;
        this.R = i6;
        this.S = k5.a(i6);
        this.U = 1;
        this.d0 = -1;
        this.U7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new pv1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new jc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = gl.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new gx1(this, (byte) 0);
        this.h4 = new gf0(this);
        this.i4 = new sx1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new on(null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new gx1(this, (byte) 3);
        this.N4 = new tw1(this, (byte) 4);
        this.O4 = new tw1(this, (byte) 0);
        this.P4 = new tw1(this, (byte) 1);
        this.Q4 = new tw1(this, (byte) 2);
        this.R4 = new tw1(this, (byte) 3);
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
        this.y5 = new og5((byte) 15);
        this.Y5 = new Paint(2);
        this.a6 = new pv1(this, (byte) 5);
        this.d6 = 1.0f;
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.h6 = true;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.n6 = new Rect();
        this.p6 = new pv1(this, (byte) 7);
        this.s6 = true;
        this.A6 = -1;
        this.I6 = new int[2];
        this.J6 = new int[2];
        this.K6 = new RectF();
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Z6 = new pv1(this, (byte) 11);
        this.a7 = new gx1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.j7 = new fn2[1];
        this.V7 = 1;
        this.y7 = -1;
        Paint paint = new Paint(1);
        this.D7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.E7 = linearGradient;
        this.F7 = new Matrix();
        t43 t43Var = t43.h;
        this.G7 = new lm(this, 0L, 280L, t43Var);
        this.H7 = new lm(this, 0L, 280L, t43Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        t43 t43Var2 = ib2.V;
        this.K7 = new c94(0, this, t43Var2, 250L);
        this.L7 = new fm0(1, this, t43Var2, 250L, false);
        this.M7 = new fm0(2, this, t43Var, 320L, false);
        this.N7 = new fm0(3, this, t43Var, 320L, false);
        this.R7 = new int[2];
        this.S7 = new int[2];
        this.K4 = kqbVar;
        this.L4 = z;
        if (z && !gl.E && (cv1Var == null || !cv1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(J0(pqb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        ep7.f(this.R).b(this, ep7.l2);
        ep7.f(this.R).b(this, ep7.o2);
        ep7.f(this.R).b(this, ep7.p2);
        ep7.f(this.R).b(this, ep7.m2);
        ep7.f(this.R).b(this, ep7.X5);
        ep7.f(this.R).b(this, ep7.n2);
        ep7.f(this.R).b(this, ep7.k2);
        ep7.f(this.R).b(this, ep7.s);
        ep7.f(this.R).b(this, ep7.s2);
        ep7.f(this.R).b(this, ep7.u2);
        ep7.f(this.R).b(this, ep7.e2);
        ep7.f(this.R).b(this, ep7.z0);
        ep7.f(this.R).b(this, ep7.K);
        ep7.f(this.R).b(this, ep7.n1);
        ep7.f(this.R).b(this, ep7.t2);
        ep7.f(this.R).b(this, ep7.T2);
        ep7.f(this.R).b(this, ep7.a3);
        ep7.f(this.R).b(this, ep7.i5);
        ep7.f(this.R).b(this, ep7.S3);
        ep7.e().b(this, ep7.l4);
        this.D3 = activity;
        this.E3 = cv1Var;
        if (cv1Var != null) {
            this.v3 = cv1Var.getClassGuid();
        }
        this.b2 = jpaVar;
        this.c2 = jpaVar;
        jpaVar.setDelegate(this);
        this.q3 = ce7.e1().getBoolean("send_by_enter", false);
        uw1 uw1Var = new uw1(this, activity, (byte) 0);
        this.o2 = uw1Var;
        uw1Var.setClipChildren(false);
        uw1Var.setClipToPadding(false);
        uw1Var.setPadding(0, gl.M(1.0f), 0, 0);
        addView(uw1Var, que.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        uw1 uw1Var2 = new uw1(this, activity, (byte) 1);
        this.n2 = uw1Var2;
        uw1Var2.setClipChildren(false);
        uw1Var.addView(uw1Var2, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ww1 ww1Var = new ww1(this, activity);
        this.R0 = ww1Var;
        ww1Var.setContentDescription(sc6.M0(2131754880, null));
        ww1Var.setFocusable(true);
        int M = gl.M(7.5f);
        ww1Var.setPadding(M, M, M, M);
        int i7 = pqb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(ww1Var, i7, kqbVar, mode);
        int i8 = pqb.i6;
        int J0 = J0(i8);
        int M2 = gl.M(1.0f);
        int M3 = gl.M(3.0f);
        ww1Var.setBackground(pqb.W(gl.M(19.0f), J0, M2, M3, M2, M3));
        ww1Var.setOnClickListener(new sv1(this, (byte) 3));
        uw1Var2.addView(ww1Var, que.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        O1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231792);
        nrb.s(imageView, i7, kqbVar, mode);
        int J02 = J0(i8);
        int M4 = gl.M(1.0f);
        int M5 = gl.M(3.0f);
        imageView.setBackground(pqb.W(gl.M(19.0f), J02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(sc6.M0(2131754023, null));
        imageView.setOnClickListener(new ub1(this, kqbVar, (byte) 10));
        uw1Var2.addView(imageView, que.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (cv1Var != null) {
                i3 = cv1Var.g4;
            } else {
                i3 = -1;
            }
            drb drbVar = new drb((byte) 3, activity, this);
            this.e2 = drbVar;
            drbVar.setOrientation(0);
            drbVar.setEnabled(false);
            drbVar.setClipChildren(false);
            uw1Var2.addView(drbVar, que.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                l43 l43Var = new l43(activity, 2131231516, i7);
                this.f0 = l43Var;
                imageView2.setImageDrawable(l43Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(sc6.M0(i4, str));
                nrb.s(imageView2, i7, kqbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                hf0 f0 = pqb.f0(J0(i8), 1, -1);
                jrb M6 = nrb.M(i8);
                imageView2.setBackground(f0);
                nrb.j(imageView2, f0, null, M6, kqbVar);
                if (this.W2 && ((az1Var = this.O3) == null || !az1Var.e0())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                drbVar.addView(imageView2, que.o(44, 44));
                imageView2.setOnClickListener(new xw1(this, cv1Var, activity));
            }
            yw1 yw1Var = new yw1(this, activity, (byte) 0);
            this.g2 = yw1Var;
            yw1Var.setScaleType(scaleType);
            nrb.s(yw1Var, i7, kqbVar, PorterDuff.Mode.MULTIPLY);
            yw1Var.setImageResource(2131232194);
            hf0 f02 = pqb.f0(J0(i8), 1, -1);
            jrb M7 = nrb.M(i8);
            yw1Var.setBackground(f02);
            nrb.j(yw1Var, f02, null, M7, kqbVar);
            uw1Var2.addView(yw1Var, que.e(44, 44, 85));
            i = 4;
            yw1Var.setOnClickListener(new sv1(this, (byte) 4));
            yw1Var.setContentDescription(sc6.M0(2131754917, null));
            z2(1);
        } else {
            i = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        gc gcVar = new gc(activity);
        this.h2 = gcVar;
        imageView3.setImageDrawable(gcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView3, i7, kqbVar, mode2);
        hf0 f03 = pqb.f0(J0(i8), 1, gl.M(16.0f));
        jrb M8 = nrb.M(i8);
        imageView3.setBackground(f03);
        nrb.j(imageView3, f03, null, M8, kqbVar);
        uw1Var.addView(imageView3, que.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(sc6.M0(2131755003, null));
        g1f.a(imageView3);
        imageView3.setOnClickListener(new sv1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231563);
        imageView4.setScaleType(scaleType);
        nrb.s(imageView4, i7, kqbVar, mode2);
        hf0 f04 = pqb.f0(J0(i8), 1, gl.M(16.0f));
        jrb M9 = nrb.M(i8);
        imageView4.setBackground(f04);
        nrb.j(imageView4, f04, null, M9, kqbVar);
        uw1Var.addView(imageView4, que.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(sc6.M0(2131754018, null));
        g1f.a(imageView4);
        imageView4.setOnClickListener(new sv1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            c0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(2131232712);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        nrb.s(imageView5, pqb.Yl, kqbVar, mode);
        uw1Var.addView(imageView5, que.e(44, 44, 85));
        uw1 uw1Var3 = new uw1(this, activity, (byte) 2);
        this.p2 = uw1Var3;
        uw1Var3.setClipChildren(false);
        uw1Var3.setClipToPadding(false);
        uw1Var.addView(uw1Var3, que.e(100, 44, 85));
        a aVar = new a(this, activity, kqbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        uw1Var3.addView(aVar, que.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231513).mutate();
        this.B4 = mutate;
        nrb.x(this, mutate, i7, kqbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231521).mutate();
        this.C4 = mutate2;
        nrb.x(this, mutate2, i7, kqbVar, mode2);
        cx1 cx1Var = new cx1(this, activity);
        this.c1 = cx1Var;
        cx1Var.setImportantForAccessibility(2);
        int M10 = gl.M(10.0f);
        cx1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(cx1Var, que.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? ak2Var = new ak2();
        this.E2 = ak2Var;
        imageView6.setImageDrawable(ak2Var);
        imageView6.setContentDescription(sc6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        hf0 f05 = pqb.f0(J0(i8), 1, -1);
        jrb M11 = nrb.M(i8);
        imageView6.setBackground(f05);
        nrb.j(imageView6, f05, null, M11, kqbVar);
        uw1Var3.addView(imageView6, que.e(44, 44, 85));
        imageView6.setOnClickListener(new sv1(this, (byte) 11));
        if (c()) {
            i2 = 2131231518;
        } else {
            i2 = 2131232713;
        }
        ex1 ex1Var = new ex1(this, activity, i2, kqbVar);
        this.K0 = ex1Var;
        ex1Var.setVisibility(i);
        ex1Var.setContentDescription(sc6.M0(2131745360, null));
        ex1Var.setSoundEffectsEnabled(false);
        ex1Var.setScaleX(0.1f);
        ex1Var.setScaleY(0.1f);
        ex1Var.setAlpha(0.0f);
        uw1Var3.addView(ex1Var, que.e(100, 44, 85));
        ex1Var.setOnClickListener(new sv1(this, (byte) 12));
        ex1Var.setOnLongClickListener(new lw1(this, (byte) 0));
        if (gl.B1()) {
            uw1Var3.setOnLongClickListener(new lw1(this, (byte) 0));
        }
        y6a y6aVar = new y6a(activity, kqbVar);
        this.J0 = y6aVar;
        y6aVar.setVisibility(i);
        y6aVar.setOnClickListener(new sv1(this, (byte) 17));
        uw1Var3.addView(y6aVar, que.e(44, 44, 85));
        fz1 fz1Var = new fz1(activity);
        qoa qoaVar = (qoa) fz1Var.c;
        this.G0 = fz1Var;
        qoaVar.setTextSize(16);
        fz1Var.invalidate();
        fz1Var.setVisibility(i);
        fz1Var.setSoundEffectsEnabled(false);
        fz1Var.setScaleX(0.1f);
        fz1Var.setScaleY(0.1f);
        fz1Var.setAlpha(0.0f);
        fz1Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        qoaVar.setGravity(21);
        fz1Var.invalidate();
        qoaVar.setTextColor(J0(i7));
        fz1Var.invalidate();
        uw1Var3.addView(fz1Var, que.e(74, 44, 85));
        fz1Var.setOnClickListener(new sv1(this, (byte) 20));
        fz1Var.setOnLongClickListener(new lw1(this, (byte) 1));
        SharedPreferences d1 = ce7.d1();
        this.m3 = d1.getInt("kbd_height", gl.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", gl.M(200.0f));
        X1(false, false);
        P(false);
        J();
        b0();
    }

    public static boolean N(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.N(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static int R2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float S2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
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

    public static int T2(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static float V2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return mqb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float W2(float f, float f2, float f3, float f4, float f5, float f6) {
        return mqb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public y57 getThreadMessage() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        y57 y57Var;
        cv1 cv1Var = this.E3;
        if (cv1Var != null && (y57Var = cv1Var.m4) != null) {
            return y57Var.e1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.x4) {
            return this.F3 + "_" + cv1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        gm gmVar;
        Collections.sort(arrayList, ot6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lp4.a(charSequence, false));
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
                            abc abcVar = new abc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(abcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            abc abcVar2 = new abc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(abcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            ipb ipbVar = new ipb(obj2, 0);
                            int i7 = messageEntity.offset;
                            ot6.f(ipbVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                ipb ipbVar2 = new ipb(obj3, 0);
                                int i8 = messageEntity.offset;
                                ot6.f(ipbVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                ipb ipbVar3 = new ipb(obj4, 0);
                                int i9 = messageEntity.offset;
                                ot6.f(ipbVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                ipb ipbVar4 = new ipb(obj5, 0);
                                int i10 = messageEntity.offset;
                                ot6.f(ipbVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                ipb ipbVar5 = new ipb(obj6, 0);
                                int i11 = messageEntity.offset;
                                ot6.f(ipbVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                zac zacVar = new zac(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(zacVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                lp4 lp4Var = new lp4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(lp4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                ipb ipbVar6 = new ipb(obj8, 0);
                                int i16 = messageEntity.offset;
                                ot6.f(ipbVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    gmVar = new gm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    gmVar = new gm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(gmVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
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
                        z39.e(spannableStringBuilder, i21, i24, z4);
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
                z39.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = yv3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                yc4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(jh5 jh5Var) {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            jh5Var.l(cv1Var.L);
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
        fz1 fz1Var = this.G0;
        fz1Var.setVisibility(i);
        if (z) {
            if (fz1Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = gl.M(f);
        } else {
            i2 = 0;
        }
        wx1 wx1Var = this.F0;
        if (wx1Var != null && wx1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, gl.M(9.0f), i2, gl.M(10.0f));
        }
    }

    public final boolean A() {
        ep0 ep0Var = this.m0;
        if (ep0Var != null && ep0Var.w) {
            return true;
        }
        return false;
    }

    public final void A0(boolean z) {
        yw1 yw1Var = this.g2;
        if (yw1Var != null) {
            yw1Var.invalidate();
        }
        drb drbVar = this.e2;
        if (drbVar != null && !this.N2 && !this.u3 && !O2() && this.Q3 == null) {
            wx1 wx1Var = this.F0;
            if (wx1Var == null || wx1Var.length() <= 0) {
                this.B7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    s2();
                }
                x1();
                this.y = 0.0f;
                this.C7 = gl.M(8.0f);
                s2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gl.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new tv1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(drbVar, this.O4, 1.0f), ofFloat, z());
                if (yw1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || yw1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        yw1Var.setAlpha(0.0f);
                        yw1Var.setScaleX(0.88f);
                        yw1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(yw1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(yw1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(yw1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(t43.h);
                animatorSet.start();
            }
        }
    }

    public final void A1() {
        if (this.J1 || this.S1 != null) {
            gl.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            vqc vqcVar = this.S1;
            if (vqcVar != null) {
                if (vqcVar.c.hasFocus()) {
                    gl.u1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.Z5 = false;
            V1(false);
            v(0.0f);
            f89 f89Var = this.i1;
            if (f89Var != null) {
                f89Var.setVisibility(8);
            }
            m49 m49Var = this.h1;
            if (m49Var != null) {
                m49Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.b6 = 0.0f;
                lVar.setTranslationY(this.c6 + this.Q7);
            }
            ex1 ex1Var = this.K0;
            if (ex1Var != null) {
                gl.r(this.a6);
                ex1Var.setIconDimmed(false);
            }
        }
    }

    public final void A2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.A2(boolean):void");
    }

    public final boolean B() {
        vy1 C = C();
        if (!TextUtils.equals(C.a, this.R2.a) || !ot6.M(this.R2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final iy1 B0(y57 y57Var, boolean z) {
        CharSequence textToUse;
        ?? y57Var2 = new y57(y57Var.K1, y57Var.k, true, true);
        if (z) {
            wx1 wx1Var = this.F0;
            if (wx1Var == null) {
                textToUse = "";
            } else {
                textToUse = wx1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = ot6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            y57.b(spannableStringBuilder, Y, true, true, false, true, 0);
            y57Var2.z = y57.A5(yv3.m(spannableStringBuilder, pqb.o2.getFontMetricsInt(), false, null, 0), Y, pqb.o2.getFontMetricsInt(), false);
        }
        return y57Var2;
    }

    public final void B1() {
        long j;
        int i;
        f89 f89Var = this.i1;
        if (f89Var != null) {
            f89Var.setPlaying(false);
        }
        if (this.T3 != null) {
            az1 az1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            az1Var.H1(2, 0, i, this.o7, 0L, true);
            this.o7 = 0L;
            this.K0.setEffect(0L);
        } else {
            y57 y57Var = MediaController.z().v0;
            if (y57Var != null && y57Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (g11.a) {
                ck9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        ot6 d0 = ot6.d0(this.R);
        long j2 = this.F3;
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.x4) {
            j = cv1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.z().G0(0, 0, false, false);
        this.X1 = 0L;
        P0(false);
        P(true);
    }

    public final void B2() {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setTranslationX(this.I + this.H);
        }
    }

    public final vy1 C() {
        CharSequence textToUse;
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            textToUse = "";
        } else {
            textToUse = wx1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {gl.n1(textToUse)};
        ArrayList Y = ot6.d0(this.R).Y(charSequenceArr, true, true);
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
            co3 co3Var = new co3(this.F0);
            this.z6 = co3Var;
            co3Var.C = true;
            co3Var.D = true;
            co3Var.F = 0.0f;
            co3Var.E = gl.M(5.0f);
            ga2 G0 = G0();
            if (G0 != null) {
                if (this.L6 == null) {
                    this.L6 = new qn3();
                }
                if (G0.n == null) {
                    G0.n = new i01(this, G0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), gl.q.x);
            co3 co3Var2 = this.z6;
            int M = gl.M(160.0f);
            co3Var2.getClass();
            aya ayaVar = co3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (gl.M(4.0f) + max) * M;
                int[] iArr = co3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        co3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(gl.M(24.0f), gl.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = co3Var2.w;
                    int i2 = co3Var2.x;
                    co3Var2.w = 0;
                    co3Var2.x = createBitmap.getHeight();
                    int f = co3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = co3Var2.i;
                        int i4 = i3 * 3;
                        ayaVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    ayaVar.b(canvas, 1.0f);
                    ayaVar.a();
                    co3Var2.k = 0;
                    co3Var2.w = i;
                    co3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void C1(TL_iv.RichMessage richMessage) {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            ot6.d0(this.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void C2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        py1 py1Var;
        this.B0 = false;
        boolean z7 = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!fd2.v(chat) && (!fd2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = fd2.t(chat);
            boolean q = fd2.q(chat);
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
            x2();
            if (!this.B0 && (py1Var = this.V0) != null) {
                py1Var.J(-this.F3, !this.A0, !this.b);
            }
            this.y0 = fd2.s(chat);
            this.z0 = fd2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!fd2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && fd2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.T7 && mle.a(getContext())) {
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
        l0();
        if (this.k1 && !this.m1) {
            this.m1 = true;
            DictationAsr.i(this.q1);
            if (!ao3.h()) {
                ao3.j();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = J0(pqb.Nl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        cx1 cx1Var = this.c1;
        cx1Var.setColorFilter(porterDuffColorFilter);
        cx1Var.invalidate();
        y2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = ce7.e1().getBoolean("currentModeVideo", false);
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
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.d(j0());
        }
        cx1Var.invalidate();
    }

    public final float D(boolean z) {
        float f;
        float f2;
        int i;
        fm0 fm0Var = this.L7;
        c94 c94Var = this.K7;
        if (z) {
            if (c94Var.h) {
                f = c94Var.g;
            } else {
                f = c94Var.f;
            }
            f2 = fm0Var.f ? 1.0f : 0.0f;
        } else {
            f = c94Var.f;
            f2 = fm0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final ln3 D0() {
        ln3 ln3Var = this.j1;
        if (ln3Var == null) {
            ln3 ln3Var2 = new ln3(getContext(), new d(this));
            this.j1 = ln3Var2;
            return ln3Var2;
        }
        return ln3Var;
    }

    public final void D1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        yv3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        gm[] gmVarArr = (gm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), gm.class);
        if (gmVarArr != null) {
            for (gm gmVar : gmVarArr) {
                gmVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), vl.f());
            }
        }
        z39.c(spannableStringBuilder2);
        T();
        setFieldText(spannableStringBuilder2);
        F1(z, i, i2, 0L, true);
    }

    public void D2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.D2(int, boolean):void");
    }

    public final boolean E() {
        wx1 wx1Var;
        Editable text;
        cv1 cv1Var = this.E3;
        if (cv1Var != null && !cv1Var.y() && !this.k6) {
            ln3 ln3Var = this.j1;
            if (ln3Var == null || !ln3Var.q()) {
                if (this.s2) {
                    if (this.t2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.Q3 == null && (wx1Var = this.F0) != null && (text = wx1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final mqc E0() {
        mqc mqcVar = this.r1;
        if (mqcVar == null) {
            mqc mqcVar2 = new mqc(getContext(), new c(this));
            this.r1 = mqcVar2;
            return mqcVar2;
        }
        return mqcVar;
    }

    public boolean E1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.E1():boolean");
    }

    public final void E2() {
        int J0 = J0(pqb.ag);
        int J02 = J0(pqb.Je);
        int J03 = J0(pqb.Vf);
        m49 m49Var = this.h1;
        if (m49Var != null) {
            m49Var.h(J0, "Cup Red");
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
        Y0();
        if (this.e2 != null) {
            this.y = 0.0f;
            s2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.a();
        I2(true);
    }

    public boolean F1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.F1(boolean, int, int, long, boolean):boolean");
    }

    public final void F2() {
        boolean z;
        hm9 hm9Var = this.r2;
        if (hm9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            ex1 ex1Var = this.K0;
            ImageView imageView = this.S0;
            ww1 ww1Var = this.R0;
            if (z) {
                hm9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.setVisibility(8);
                }
                ww1Var.setVisibility(8);
                imageView.setVisibility(0);
                ex1Var.setLocked(!pdc.h(this.R).p());
            } else {
                hm9Var.setVisibility(8);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    wx1Var2.setVisibility(0);
                }
                ww1Var.setVisibility(0);
                imageView.setVisibility(8);
                ex1Var.setLocked(false);
            }
            w2();
            if (z2 != this.s2) {
                P(true);
            }
        }
    }

    public final void G() {
        int i;
        if (this.T2 && this.d1) {
            az1 az1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            az1Var.H1(5, 0, i, this.o7, 0L, true);
            this.o7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
            MediaController.z().G0(0, 0, false, false);
        }
        this.u3 = false;
        D2(2, true);
    }

    public final ga2 G0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ga2) {
                return (ga2) parent;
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
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.H(true, z, z2, true);
        }
        O1(false, !this.Y2);
    }

    public final void G2(boolean z) {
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
        boolean y = fg3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = ce7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = ce7.s1(this.R).X3.getBoolean("silent_" + this.F3, false);
            if (fd2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                l43 l43Var = this.f0;
                if (l43Var == null) {
                    l43Var = new l43(getContext(), 2131231516, pqb.Nl);
                    this.f0 = l43Var;
                }
                l43Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            drb drbVar = this.e2;
            if (drbVar != null) {
                if (drbVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                z2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.O3 != null && !c() && this.O3.e0()) {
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
            g0();
        }
        fx1 fx1Var = this.y2;
        if (fx1Var != null) {
            if ((fx1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            fx1 fx1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            fx1Var2.setTag(num);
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
            fx1 fx1Var3 = this.y2;
            if (fx1Var3 != null) {
                if (z4) {
                    fx1Var3.setVisibility(0);
                }
                this.y2.setPivotX(gl.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                fx1 fx1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fx1Var4, View.ALPHA, f4);
                fx1 fx1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fx1Var5, View.SCALE_X, f3);
                fx1 fx1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(fx1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new rw1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        fx1 fx1Var7 = this.y2;
        if (fx1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fx1Var7.setVisibility(i2);
            fx1 fx1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fx1Var8.setAlpha(f);
            fx1 fx1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            fx1Var9.setScaleX(f2);
            fx1 fx1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            fx1Var10.setScaleY(f5);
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

    public final void H() {
        yw1 yw1Var;
        cv1 cv1Var;
        if (this.M == null && (yw1Var = this.z2) != null && yw1Var.getRight() != 0 && (cv1Var = this.E3) != null && pj0.d(cv1Var.s8)) {
            SharedPreferences sharedPreferences = ce7.s1(this.R).Y3;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cv1Var.a(), true)) {
                SharedPreferences.Editor edit = ce7.s1(this.R).Y3.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cv1Var.a(), false).apply();
                jh5 jh5Var = new jh5(getContext(), 3);
                this.M = jh5Var;
                jh5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                H1();
                this.M.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - gl.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, que.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                jh5 jh5Var2 = this.M;
                jh5Var2.r0 = new iw1(this, (byte) 24);
                jh5Var2.d = 8000L;
                jh5Var2.w();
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

    public final void H1() {
        jh5 jh5Var = this.M;
        if (jh5Var == null) {
            return;
        }
        jh5Var.u(yv3.o(gl.T2(sc6.a0(null, null, 2131743409, cec.k(this.E3.h(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new pv1(this, (byte) 10)));
        jh5 jh5Var2 = this.M;
        jh5Var2.h = jh5.a(jh5Var2.getText(), this.M.getTextPaint());
    }

    public final void H2() {
        I2(true);
    }

    public final void I() {
        boolean z;
        wx1 wx1Var = this.F0;
        if ((wx1Var == null || TextUtils.isEmpty(wx1Var.getText())) && !this.o3 && !this.Z3 && !U0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            W();
        }
        ep0 ep0Var = this.m0;
        if (ep0Var != null) {
            boolean z2 = ep0Var.f;
            if (z2 != z) {
                ep0Var.f = z;
                ep0Var.requestLayout();
                ep0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ww1 ww1Var = this.R0;
                Float valueOf = Float.valueOf(ww1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ww1Var, valueOf);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    hashMap.put(wx1Var2, Float.valueOf(wx1Var2.getX()));
                }
            }
        }
    }

    public final boolean I0(float[] fArr) {
        ex1 ex1Var = this.K0;
        if (ex1Var != null && ex1Var.p0) {
            ex1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(ex1Var.getTranslationX()), iArr[1] - Math.round(ex1Var.getTranslationY())};
            View rootView = ex1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + ex1Var.k0) - ex1Var.m0 <= rootView.getWidth() && iArr[0] + ex1Var.k0 + ex1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + ex1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + ex1Var.l0;
                fArr[2] = ex1Var.m0;
                fArr[3] = i + ex1Var.n0;
                fArr[4] = i2 + ex1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void I1(ej6 ej6Var, boolean z) {
        this.A7 = ej6Var;
        if (ej6Var.m() == 1 && ((TL_bots.BotInfo) ej6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ej6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.U7 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.U7 = 2;
            } else {
                this.U7 = 1;
            }
        } else {
            this.U7 = 1;
        }
        dp0 dp0Var = this.o0;
        if (dp0Var != null) {
            dp0Var.E(ej6Var);
        }
        t2(z);
        M(z);
    }

    public void I2(boolean z) {
        J2(false, z);
    }

    public final void J() {
        cv1 cv1Var = this.E3;
        if (cv1Var == null) {
            return;
        }
        C2(cv1Var.e, cv1Var.s8);
    }

    public final int J0(int i) {
        if (i == pqb.Uf) {
            i = pqb.Pe;
        }
        kqb kqbVar = this.K4;
        if (kqbVar != null) {
            return kqbVar.h(i);
        }
        return pqb.w0(null, i, false);
    }

    public final void J1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        t2(z2);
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
        wx1 wx1Var;
        paa paaVar;
        paa paaVar2;
        uw1 uw1Var;
        if (this.O3 != null) {
            b0();
            if (this.T7) {
                peer2 = this.O3.k();
                chat = null;
            } else {
                TLRPC.Chat M0 = ce7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = ce7.s1(this.R).N0(-this.F3);
                if (N0 != null) {
                    peer = N0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = M0;
                peer2 = peer3;
            }
            if (peer2 == null && this.O3.y() != null && !this.O3.y().peers.isEmpty()) {
                peer2 = this.O3.y().peers.get(0).peer;
            }
            cv1 cv1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.y() == null || this.O3.y().peers.size() > 1) && !T0() && !X0() && (((uw1Var = this.f1) == null || uw1Var.getVisibility() != 0) && ((this.T7 || ((!fd2.V(chat) || fd2.k(chat)) && !fd2.p0(chat))) && (cv1Var == null || cv1Var.g4 != 9))))) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                h0();
            }
            if (peer2 != null) {
                int i = (peer2.channel_id > 0L ? 1 : (peer2.channel_id == 0L ? 0 : -1));
                int i2 = this.R;
                if (i != 0) {
                    TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (paaVar2 = this.q0) != null) {
                        paaVar2.setAvatar(M02);
                        this.q0.setContentDescription(sc6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (paaVar = this.q0) != null) {
                        paaVar.setAvatar(X1);
                        this.q0.setContentDescription(sc6.a0(null, null, 2131754771, uv2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            paa paaVar3 = this.q0;
            if (paaVar3 == null || paaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = gl.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            paa paaVar4 = this.q0;
            if (paaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) paaVar4.getLayoutParams();
                paa paaVar5 = this.q0;
                if (z3) {
                    f3 = ((-paaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-paaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                paa paaVar6 = this.q0;
                if (paaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) paaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                ww1 ww1Var = this.R0;
                if (!z3 && this.q0 != null && j0() && this.u3 && (wx1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + wx1Var.getLeft();
                    float translationX2 = ww1Var.getTranslationX() + ww1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    wx1 wx1Var2 = this.F0;
                    wx1Var2.getViewTreeObserver().addOnPreDrawListener(new ky1(this, wx1Var2, translationX, translationX2));
                } else if ((this.T7 || (cv1Var != null && cv1Var.a7() == 0 && cv1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    paa paaVar7 = this.q0;
                    if (paaVar7 != null) {
                        paaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    B2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new zl(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new ly1(this, z3, f, f8, f7, f6));
                    duration.start();
                    paa paaVar8 = this.q0;
                    if (paaVar8 != null) {
                        paaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        h0();
                    }
                    paa paaVar9 = this.q0;
                    if (paaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        paaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    ww1Var.setTranslationX(f5);
                    this.H = f5;
                    B2();
                    paa paaVar10 = this.q0;
                    if (paaVar10 != null) {
                        paaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        y57 y57Var;
        wx1 wx1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        o5d o5dVar;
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
        if (i > gl.M(50.0f) && this.o3 && !gl.E) {
            if (z) {
                this.n3 = i;
                ce7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                ce7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean U0 = U0();
        jpa jpaVar = this.b2;
        cv1 cv1Var = this.E3;
        if (U0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (cv1Var != null && cv1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) cv1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                my1 my1Var = this.w2;
                if (!my1Var.f) {
                    i2 = Math.min(my1Var.getKeyboardHeight(), i2);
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
            my1 my1Var2 = this.w2;
            if (my1Var2 != null) {
                my1Var2.setPanelHeight(i2);
                o5d o5dVar2 = this.I7;
                if (o5dVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((s5d) o5dVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = gl.q.x) || layoutParams.height != i2) && ((o5dVar = this.I7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (o5dVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (jpaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        jpaVar.requestLayout();
                        l1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && u1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.I7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(gb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new sw1(this, (byte) 0));
                            gl.e3(this.M4, 50L);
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
        I();
        if (this.o3 && U0() && this.q4 == null) {
            i2(0, this.U2, true, true);
        } else if (!this.o3 && !U0() && (y57Var = this.b3) != null && this.I3 != y57Var && !K0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(cv1Var) && (((wx1Var = this.F0) == null || TextUtils.isEmpty(wx1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            gb gbVar = jpaVar.I;
            if (gbVar.f) {
                gbVar.j();
            } else {
                gbVar.v = true;
            }
            i2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !U0()) {
            this.p3 = 0;
            jpaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            gl.r(this.g4);
        }
        l1();
    }

    public final boolean K0() {
        if (this.U7 == 3) {
            return true;
        }
        return false;
    }

    public final void K1(defpackage.y57 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.K1(y57, boolean, boolean):void");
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
            z2(this.l7);
        }
        if (this.T7) {
            X();
            boolean w = w();
            int i3 = this.R;
            if (w) {
                int[] iArr = ce7.s1(i3).U3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = ch5.b(i3, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i4 = b - this.e0;
                    if (this.T7) {
                        i = 5;
                    } else {
                        i = 100;
                    }
                    if (i4 <= i) {
                        if (i4 < -9999) {
                            i4 = -9999;
                        }
                        X();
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
                            i2 = pqb.p7;
                        } else {
                            i2 = pqb.y6;
                        }
                        numberTextView2.setTextColor(J0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sw1(this, (byte) 3));
                }
            }
        }
    }

    public final void L() {
        kqb kqbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        yw1 yw1Var = this.g2;
        ww1 ww1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((kqbVar = this.K4) == null ? pqb.I.o() : kqbVar.a())) {
            if (this.p7 == null) {
                this.p7 = new Paint();
            }
            Paint paint = this.q7;
            if (paint == null) {
                paint = new Paint();
                this.q7 = paint;
            }
            Paint[] paintArr = {this.p7, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.p7.setAlpha(179);
            this.p7.setColorFilter(new PorterDuffColorFilter(en2.f(0.2f, -1, J0(pqb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.q7.setAlpha(138);
            this.r7 = true;
            T1(ww1Var, true, this.p7);
            T1(yw1Var, true, this.p7);
            wx1 wx1Var = this.F0;
            if (wx1Var != null && wx1Var.length() == 0) {
                z = true;
            }
            T1(wx1Var, z, this.q7);
        } else if (this.r7) {
            this.r7 = false;
            T1(ww1Var, false, null);
            T1(yw1Var, false, null);
            T1(this.F0, false, null);
        }
    }

    public final boolean L0() {
        wx1 wx1Var = this.F0;
        if (wx1Var != null && wx1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void L1(y57 y57Var, String str, boolean z, boolean z2) {
        wx1 wx1Var;
        TLRPC.User user;
        caa b;
        String str2;
        if (str != null && getVisibility() == 0 && (wx1Var = this.F0) != null) {
            n7a n7aVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = wx1Var.getText().toString();
                if (y57Var != null && fg3.y(this.F3)) {
                    user2 = ce7.s1(this.S.a).X1(Long.valueOf(y57Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = me4.y(str, "@", cec.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = b00.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                wx1 wx1Var2 = this.F0;
                wx1Var2.setSelection(wx1Var2.getText().length());
                this.G3 = false;
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    az1Var.R0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    o1();
                }
            } else if (this.H0 > 0 && !c()) {
                az1 az1Var2 = this.O3;
                if (az1Var2 != null) {
                    fz1 fz1Var = this.G0;
                    az1Var2.b1(fz1Var, ((qoa) fz1Var.c).getText(), true);
                }
            } else {
                if (y57Var != null && fg3.y(this.F3)) {
                    user = ce7.s1(this.S.a).X1(Long.valueOf(y57Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = caa.b(me4.y(str, "@", cec.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = caa.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                cv1 cv1Var = this.E3;
                if (cv1Var != null) {
                    n7aVar = cv1Var.W6();
                }
                b.K = n7aVar;
                b.O = this.o7;
                this.o7 = 0L;
                this.K0.setEffect(0L);
                u(b);
                eaa.B(this.R).q0(b);
            }
        }
    }

    public final void L2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L2():void");
    }

    public final void M(boolean z) {
        String str;
        boolean z2;
        y57 y57Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (x44.g(this.R).e(str, this.A7) > 0 || ((y57Var = this.I3) != null && y57.c3(y57Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        fm0 fm0Var = this.N7;
        if (fm0Var.f != z2) {
            z3 = true;
        }
        fm0Var.a(z2, z);
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            ex1Var.y = z2;
            ex1Var.invalidate();
        }
        if (z3) {
            P(z);
        }
    }

    public final void M0() {
        jh5 jh5Var = this.O;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
        jh5 jh5Var2 = this.M;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
    }

    public final void M1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        gl.d3(new iw1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            ep7 f = ep7.f(this.R);
            int i2 = ep7.l2;
            f.n(this, i2);
            ep7 f2 = ep7.f(this.R);
            int i3 = ep7.o2;
            f2.n(this, i3);
            ep7 f3 = ep7.f(this.R);
            int i4 = ep7.p2;
            f3.n(this, i4);
            ep7 f4 = ep7.f(this.R);
            int i5 = ep7.m2;
            f4.n(this, i5);
            ep7 f5 = ep7.f(this.R);
            int i6 = ep7.X5;
            f5.n(this, i6);
            ep7 f6 = ep7.f(this.R);
            int i7 = ep7.n2;
            f6.n(this, i7);
            ep7 f7 = ep7.f(this.R);
            int i8 = ep7.k2;
            f7.n(this, i8);
            ep7 f8 = ep7.f(this.R);
            int i9 = ep7.s;
            f8.n(this, i9);
            ep7 f9 = ep7.f(this.R);
            int i10 = ep7.s2;
            f9.n(this, i10);
            ep7 f10 = ep7.f(this.R);
            int i11 = ep7.u2;
            f10.n(this, i11);
            ep7 f11 = ep7.f(this.R);
            int i12 = ep7.e2;
            f11.n(this, i12);
            ep7 f12 = ep7.f(this.R);
            int i13 = ep7.z0;
            f12.n(this, i13);
            ep7 f13 = ep7.f(this.R);
            int i14 = ep7.K;
            f13.n(this, i14);
            ep7 f14 = ep7.f(this.R);
            int i15 = ep7.n1;
            f14.n(this, i15);
            ep7 f15 = ep7.f(this.R);
            int i16 = ep7.t2;
            f15.n(this, i16);
            ep7 f16 = ep7.f(this.R);
            int i17 = ep7.T2;
            f16.n(this, i17);
            ep7 f17 = ep7.f(this.R);
            int i18 = ep7.a3;
            f17.n(this, i18);
            ep7 f18 = ep7.f(this.R);
            int i19 = ep7.i5;
            f18.n(this, i19);
            ep7 f19 = ep7.f(this.R);
            int i20 = ep7.S3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            ep7.f(this.R).b(this, i2);
            ep7.f(this.R).b(this, i3);
            ep7.f(this.R).b(this, i4);
            ep7.f(this.R).b(this, i5);
            ep7.f(this.R).b(this, i6);
            ep7.f(this.R).b(this, i7);
            ep7.f(this.R).b(this, i8);
            ep7.f(this.R).b(this, i9);
            ep7.f(this.R).b(this, i10);
            ep7.f(this.R).b(this, i11);
            ep7.f(this.R).b(this, i12);
            ep7.f(this.R).b(this, i13);
            ep7.f(this.R).b(this, i14);
            ep7.f(this.R).b(this, i15);
            ep7.f(this.R).b(this, i16);
            ep7.f(this.R).b(this, i17);
            ep7.f(this.R).b(this, i18);
            ep7.f(this.R).b(this, i19);
            ep7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (fg3.y(this.F3)) {
            this.A0 = fd2.q(ce7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        G2(false);
        A2(false);
        O();
        J();
        y2(false);
        if (this.F0 != null) {
            cv1 cv1Var = this.E3;
            if (cv1Var != null && cv1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            I2(z2);
        }
    }

    public final void M2() {
        boolean z;
        ex1 ex1Var = this.K0;
        if (ex1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !v1()) {
            z = true;
        } else {
            z = false;
        }
        pv1 pv1Var = this.a6;
        gl.r(pv1Var);
        if (z) {
            gl.e3(pv1Var, 250L);
        } else {
            ex1Var.setIconDimmed(false);
        }
    }

    public final void N0(boolean z) {
        O0(z, false, true);
    }

    public final void N1(defpackage.y57 r19, defpackage.t57 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.N1(y57, t57, boolean):void");
    }

    public final long N2(String str, Runnable runnable) {
        long j;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.S6 = true;
        }
        if (!this.u3 && this.Q3 != null) {
            B1();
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
        gl.e3(new qn1(this, str, runnable, (byte) 9), j);
        return j;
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
            X1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (fg3.y(this.F3)) {
            TLRPC.Chat M0 = ce7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            if (fd2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = fd2.s(M0);
            this.z0 = fd2.v(M0);
        } else {
            z = false;
        }
        if (!kha.v0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (kha.L0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = ce7.e1();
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

    public final boolean O0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (U0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    ce7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Z1(0, true);
                py1 py1Var = this.V0;
                if (py1Var != null) {
                    py1Var.r(true);
                }
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                }
                a2(false, true, false, true);
                if (this.n4) {
                    P(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                Z1(0, false);
                this.V0.r(false);
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    wx1Var2.requestFocus();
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
        jz1 jz1Var;
        wx1 wx1Var;
        uw1 uw1Var;
        ww1 ww1Var = this.R0;
        if (ww1Var != null) {
            if (this.l3 || ((uw1Var = this.f1) != null && uw1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                x2();
                z2 = false;
            }
            jz1 jz1Var2 = jz1.f;
            jz1 jz1Var3 = jz1.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    jz1Var = jz1.d;
                } else {
                    return;
                }
            } else {
                py1 py1Var = this.V0;
                if (py1Var == null) {
                    currentPage = ce7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = py1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((wx1Var = this.F0) == null || TextUtils.isEmpty(wx1Var.getText())))) {
                    if (currentPage == 1) {
                        jz1Var = jz1.c;
                    } else {
                        jz1Var = jz1Var2;
                    }
                } else {
                    jz1Var = jz1Var3;
                }
            }
            if (!this.A0 && jz1Var == jz1Var3) {
                jz1Var3 = jz1Var2;
            } else if (this.b || jz1Var == jz1Var3) {
                jz1Var3 = jz1Var;
            }
            ww1Var.j(jz1Var3, z2);
            if (jz1Var3 == jz1Var2 && this.V0 == null) {
                ot6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = ce7.s1(this.R).y3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    yv3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final boolean O2() {
        wx1 wx1Var;
        if (this.S6) {
            return true;
        }
        if (this.s1 && ((wx1Var = this.F0) == null || wx1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void P(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.P(boolean):void");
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
                yc4.g(e, true);
            }
        }
    }

    public final void P2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || ce7.e1().getBoolean("asr_live_text", true)) {
                mqc mqcVar = this.r1;
                if (mqcVar != null && mqcVar.K && ((b = mqcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        gl.d3(new pv1(this, (byte) 9));
                        return;
                    }
                    mqcVar.k("field: record state " + i, true);
                } else if (mqcVar != null && mqcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        mqcVar.k("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (mqcVar != null) {
                        mqcVar.k("record state " + i, true);
                    }
                } else {
                    gl.d3(new pv1(this, (byte) 9));
                }
            }
        }
    }

    public final void Q() {
        int i;
        if (this.V0 != null) {
            Point point = gl.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int M = ((((this.d2 - gl.m) - gl.n) - gl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, gl.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                sx1 sx1Var = this.i4;
                if (i2 > M) {
                    pv1 pv1Var = new pv1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = pv1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        o5d o5dVar = this.I7;
                        int i3 = this.s4 - i;
                        if (o5dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i3), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new tv1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(t43.f);
                        animatorSet2.addListener(new v5(this, pv1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.I7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    wx1 wx1Var = this.F0;
                    if (wx1Var != null) {
                        int selectionStart = wx1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        wx1 wx1Var2 = this.F0;
                        wx1Var2.setText(wx1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    o5d o5dVar2 = this.I7;
                    int i4 = this.s4 - i;
                    if (o5dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i4), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new tv1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(t43.f);
                    animatorSet3.addListener(new sw1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                o5d o5dVar3 = this.I7;
                if (o5dVar3 != null) {
                    ((s5d) o5dVar3).h(M);
                }
            }
        }
    }

    public final void Q0() {
        A1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        hjc hjcVar = this.g1;
        if (hjcVar != null) {
            hjcVar.a(true);
        }
        f89 f89Var = this.i1;
        if (f89Var != null) {
            f89Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        hjc hjcVar2 = this.g1;
        if (hjcVar2 != null) {
            hjcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setAlpha(1.0f);
            this.H = 0.0f;
            B2();
            this.F0.requestFocus();
        }
        uw1 uw1Var = this.f1;
        if (uw1Var != null) {
            uw1Var.setVisibility(8);
        }
        Y0();
    }

    public final void Q1(CharSequence charSequence, boolean z) {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            this.G3 = true;
            wx1Var.setText(charSequence);
            this.F0.g(true);
            wx1 wx1Var2 = this.F0;
            wx1Var2.setSelection(wx1Var2.getText().length());
            this.G3 = false;
            az1 az1Var = this.O3;
            if (az1Var != null) {
                az1Var.R0(this.F0.getText(), true, z);
            }
        }
    }

    public final void Q2() {
        if ((this.r1 != null || o5f.a()) && !this.N2 && !this.l1) {
            E0().u();
        }
    }

    public final void R() {
        this.P7 = D(true);
        s0();
        float D = D(false);
        if (this.O7 != D) {
            this.O7 = D;
            f1(D);
        }
    }

    public void R0(boolean z) {
        if (this.v2 != null && this.U3) {
            iw1 iw1Var = this.W;
            if (iw1Var != null) {
                gl.r(iw1Var);
            }
            this.U3 = false;
            this.V3 = false;
            if (this.W3) {
                this.L7.a(false, z);
            }
        }
    }

    public final void R1(boolean z, boolean z2) {
        this.w3 = z;
        P(z2);
    }

    public final void S() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.L7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.K7.f;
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
            uw1 uw1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uw1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = gl.M(9.0f) + i;
            uw1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            int M = gl.M(44.0f);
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
                    Q();
                }
            }
        }
    }

    public final boolean S0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.S0():boolean");
    }

    public void S1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        wx1 wx1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        x2();
        float f8 = -f6;
        this.R0.setTranslationX(f8);
        if (this.F0 == null) {
            i2 = 0;
        } else {
            int M = gl.M(40.0f);
            paa paaVar = this.q0;
            if (paaVar != null && paaVar.getVisibility() == 0) {
                i = gl.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        m49 m49Var = this.h1;
        if (m49Var != null) {
            m49Var.setTranslationX(f8);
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
        uw1 uw1Var = this.p2;
        uw1Var.setTranslationX(f7);
        this.z1 = f3;
        uw1Var.setAlpha((1.0f - this.y1) * f3);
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
        s2();
        B2();
        float f9 = f6 * f5;
        if (this.J != f9) {
            this.J = f9;
            f89 f89Var = this.i1;
            if (f89Var != null) {
                f89Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float S1 = gl.S1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(wx1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(S1);
            this.F0.setScaleY(S1);
            this.F0.setHintRightOffset(gl.V1(f3, gl.M(60.0f), 0));
        }
    }

    public final void T() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            ot6.d0(this.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean T0() {
        if (this.O2 != null) {
            return true;
        }
        return false;
    }

    public final void U() {
        gl.u1(this.F0);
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
        if (this.T7 == z) {
            return;
        }
        this.T7 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g2.setVisibility(i);
        if (z) {
            gl.C2(this.x2);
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
        z2(this.l7);
        P(false);
    }

    public final AnimatorSet U2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(t43.g);
        return animatorSet;
    }

    public final void V() {
        if (this.m2 != null) {
            return;
        }
        yw1 yw1Var = new yw1(this, getContext(), (byte) 2);
        this.m2 = yw1Var;
        gd9 gd9Var = new gd9(getContext());
        this.J2 = gd9Var;
        yw1Var.setImageDrawable(gd9Var);
        gd9 gd9Var2 = this.J2;
        int i = pqb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        kqb kqbVar = this.K4;
        nrb.x(this, gd9Var2, i, kqbVar, mode);
        this.J2.a(2131231503, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        yw1 yw1Var2 = this.m2;
        int i2 = pqb.i6;
        nrb.R(yw1Var2, pqb.f0(J0(i2), 1, -1), null, nrb.M(i2), kqbVar);
        this.m2.setVisibility(8);
        gl.U3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, que.o(44, 44));
        this.m2.setOnClickListener(new sv1(this, (byte) 19));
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
                ofFloat.addUpdateListener(new tv1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(t43.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        ga2 G0 = G0();
        if (G0 != null) {
            G0.setInputBubbleExtraAlpha(1.0f);
        }
        uw1 uw1Var = this.f1;
        if (uw1Var != null) {
            uw1Var.invalidate();
        }
    }

    public final void W() {
        if (this.m0 == null) {
            ep0 ep0Var = new ep0(getContext());
            this.m0 = ep0Var;
            ep0Var.setOnClickListener(new sv1(this, (byte) 10));
            this.n2.addView(this.m0, que.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            gl.U3(this.m0, false, 1.0f, true, false);
            ep0 ep0Var2 = this.m0;
            if (!ep0Var2.f) {
                ep0Var2.f = true;
                ep0Var2.h = 1.0f;
                ep0Var2.requestLayout();
                ep0Var2.invalidate();
            }
        }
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
        y2(z);
    }

    public final void X() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(J0(pqb.y6));
        this.c0.setTypeface(gl.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), que.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
        jz1 jz1Var;
        int i;
        String M0;
        String str;
        cx1 cx1Var = this.c1;
        if (cx1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = ce7.e1();
            boolean z3 = false;
            if (fg3.y(this.F3)) {
                TLRPC.Chat M02 = ce7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (fd2.T(M02) && !M02.megagroup) {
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
            jz1Var = jz1.b;
        } else {
            jz1Var = jz1.a;
        }
        cx1Var.j(jz1Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        cx1Var.setContentDescription(sc6.M0(i, null));
        if (j0()) {
            M0 = sc6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = sc6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        l0();
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.d(j0());
        }
        cx1Var.sendAccessibilityEvent(8);
    }

    public final void Y(boolean z) {
        if (this.u2 != null) {
            return;
        }
        ex1 ex1Var = new ex1(this, getContext(), this.K4);
        this.u2 = ex1Var;
        ex1Var.setContentDescription(sc6.M0(2131751231, null));
        if (z) {
            g1f.a(this.u2);
        }
        this.o2.addView(this.u2, que.e(44, 44, 85));
    }

    public final void Y1(y57 y57Var, ru1 ru1Var, y57 y57Var2) {
        boolean z;
        y57 y57Var3;
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.U7() && this.J3 != y57Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (y57Var != null) {
            if (this.L3 == null && (y57Var3 = this.b3) != this.I3) {
                this.L3 = y57Var3;
            }
            this.I3 = y57Var;
            this.K3 = ru1Var;
            this.J3 = y57Var2;
            if (cv1Var == null || !cv1Var.x4 || cv1Var.m4 != y57Var) {
                K1(y57Var, true, true);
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
        M(true);
        az1 az1Var = this.O3;
        if (az1Var != null) {
            storyItem = az1Var.F0();
        }
        MediaController z2 = MediaController.z();
        y57 threadMessage = getThreadMessage();
        z2.r1 = y57Var;
        z2.s1 = threadMessage;
        z2.t1 = storyItem;
        y2(z);
    }

    public final void Z() {
        boolean z;
        py1 py1Var = this.V0;
        if (py1Var != null && py1Var.d1 != pdc.t0) {
            this.c2.removeView(py1Var);
            py1Var = null;
            this.V0 = null;
        }
        if (py1Var != null) {
            return;
        }
        boolean z2 = this.x3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.S2;
        boolean z3 = this.i6;
        boolean z4 = this.U0;
        if (this.I7 != null) {
            z = true;
        } else {
            z = false;
        }
        py1 py1Var2 = new py1(this, this.E3, z2, context, chatFull, this.b2, z3, this.K4, z4, z);
        this.V0 = py1Var2;
        py1Var2.w0 = true;
        if (!this.i6) {
            py1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.I7 != null) {
            py1 py1Var3 = this.V0;
            py1Var3.x0 = false;
            py1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new ty1(this));
        this.V0.setDragListener(new tfc(this));
        py1 py1Var4 = this.V0;
        if (py1Var4 != null) {
            py1Var4.J(-this.F3, !this.A0, !this.b);
        }
        x();
        J();
    }

    public final boolean Z0() {
        if (!c() && !this.N7.f) {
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
                py1 py1Var = this.V0;
                if (py1Var != null) {
                    py1Var.Y();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new tv1(this, (byte) 5));
                this.w0.addListener(new rw1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(t43.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    @Override
    public final boolean a() {
        ln3 ln3Var = this.j1;
        if (ln3Var != null && ln3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        if (this.T0 != null) {
            return;
        }
        yw1 yw1Var = new yw1(this, getContext(), (byte) 3);
        this.T0 = yw1Var;
        yw1Var.setScaleType(ImageView.ScaleType.CENTER);
        yw1 yw1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(J0(pqb.Nl), false);
        this.u4 = animatedArrowDrawable;
        yw1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        yw1 yw1Var3 = this.T0;
        int i = pqb.i6;
        nrb.R(yw1Var3, pqb.f0(J0(i), 1, -1), null, nrb.M(i), this.K4);
        this.p2.addView(this.T0, que.e(44, 44, 85));
        this.T0.setOnClickListener(new sv1(this, (byte) 9));
        this.T0.setContentDescription(sc6.M0(2131754879, "AccDescrExpandPanel"));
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
        gb gbVar = this.V;
        if ((gbVar == null || !gbVar.f) && !this.a4 && this.V0 != null) {
            if (z3 || this.o4 != z) {
                this.o4 = z;
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    az1Var.Z0();
                }
                Point point = gl.q;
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
                on onVar = this.z4;
                sx1 sx1Var = this.i4;
                jpa jpaVar = this.b2;
                if (z5) {
                    if (z4) {
                        ep7.e().k(ep7.j1, 1);
                    }
                    int height = jpaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - gl.m) - gl.n) - gl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, gl.M(175.0f) + i);
                    }
                    if (this.I7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    jpaVar.requestLayout();
                    if (this.i6) {
                        jpaVar.setForeground(new ab1(this));
                    }
                    wx1 wx1Var = this.F0;
                    if (wx1Var != null) {
                        int selectionStart = wx1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        wx1 wx1Var2 = this.F0;
                        wx1Var2.setText(wx1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        o5d o5dVar = this.I7;
                        int i2 = this.s4 - i;
                        if (o5dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, sx1Var, -i2), ObjectAnimator.ofInt(this.V0, sx1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(t43.f);
                        if (this.I7 == null) {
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
                                            int i4 = ChatActivityEnterView.X7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.X7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new sw1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        onVar.d();
                        this.r4 = 0.0f;
                        jpaVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.r4 = 1.0f;
                        if (this.I7 == null) {
                            setTranslationY(-(this.s4 - i));
                            this.V0.setTranslationY(-(this.s4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    o5d o5dVar2 = this.I7;
                    if (o5dVar2 != null) {
                        ((s5d) o5dVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        ep7.e().k(ep7.k1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.I7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, sx1Var, 0), ObjectAnimator.ofInt(this.V0, sx1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(t43.f);
                        if (this.I7 == null) {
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
                                            int i4 = ChatActivityEnterView.X7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.X7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new cn(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        jpaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        onVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.I7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        jpaVar.requestLayout();
                        jpaVar.setForeground(null);
                        jpaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    o5d o5dVar3 = this.I7;
                    if (o5dVar3 != null) {
                        ((s5d) o5dVar3).h(i);
                    }
                }
                yw1 yw1Var = this.T0;
                if (yw1Var != null) {
                    if (this.o4) {
                        yw1Var.setContentDescription(sc6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        yw1Var.setContentDescription(sc6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Je));
        hashSet.add(Integer.valueOf(pqb.Vf));
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.Tf));
        hashSet.add(Integer.valueOf(pqb.Sf));
        hashSet.add(Integer.valueOf(pqb.Pe));
    }

    @Override
    public final boolean b() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.L4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        TLRPC.EncryptedChat encryptedChat;
        int i;
        float f;
        int i2;
        if (this.F0 != null) {
            return;
        }
        Context context = getContext();
        kqb kqbVar = this.K4;
        wx1 wx1Var = new wx1(this, context, kqbVar);
        this.F0 = wx1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            wx1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new hw1(this));
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.getParentLayout() != null && ((ActionBarLayout) cv1Var.getParentLayout()).b) {
            this.F0.setWindowView(cv1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (cv1Var != null) {
            encryptedChat = cv1Var.h;
        } else {
            encryptedChat = null;
        }
        this.F0.setAllowTextEntitiesIntersection(p2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i);
        wx1 wx1Var2 = this.F0;
        int inputType = wx1Var2.getInputType() | 147456;
        this.a = inputType;
        wx1Var2.setInputType(inputType);
        y2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, gl.M(9.0f), 0, gl.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        nrb.X(this.F0, pqb.Le, kqbVar);
        nrb.G(this.F0, pqb.Yc, kqbVar);
        nrb.C(this.F0, pqb.lg, kqbVar);
        wx1 wx1Var3 = this.F0;
        int i4 = pqb.Me;
        nrb.A(wx1Var3, i4, kqbVar);
        nrb.D(this.F0, i4, kqbVar);
        nrb.v(this.F0, pqb.Ne, kqbVar);
        nrb.y(this.F0, pqb.mg, kqbVar);
        wx1 wx1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = que.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        uw1 uw1Var = this.n2;
        uw1Var.addView(wx1Var4, 1, d);
        hm9 hm9Var = new hm9(this.R, kqbVar, getContext());
        this.r2 = hm9Var;
        hm9Var.setAllowActions(false);
        this.r2.setMaxHeight(gl.M(150.0f));
        this.r2.setMinHeight(gl.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(gl.M(8.0f), gl.M(9.0f), gl.M(8.0f), gl.M(10.0f));
        this.r2.setOnClickListener(new sv1(this, (byte) 13));
        hm9 hm9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        uw1Var.addView(hm9Var2, 2, que.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new xx1(this));
        this.F0.setOnEditorActionListener(new yx1(this, (byte) 0));
        this.F0.addTextChangedListener(new zx1(this));
        this.F0.addTextChangedListener(new ay1(this));
        this.F0.addTextChangedListener(new fi());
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
        y2(false);
        if (cv1Var == null || !cv1Var.getFragmentBeginToShow()) {
            z = false;
        }
        I2(z);
        if (cv1Var != null) {
            cv1Var.G4(false, false);
        }
        z2(this.l7);
    }

    public final void b1(TLRPC.Document document, String str, u57 u57Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            az1 az1Var = this.O3;
            if (az1Var != null) {
                fz1 fz1Var = this.G0;
                az1Var.b1(fz1Var, ((qoa) fz1Var.c).getText(), true);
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
        az1 az1Var2 = this.O3;
        n7a n7aVar = null;
        if (az1Var2 != null) {
            storyItem = az1Var2.F0();
        } else {
            storyItem = null;
        }
        eaa B = eaa.B(this.R);
        long j = this.F3;
        y57 y57Var = this.I3;
        y57 threadMessage = getThreadMessage();
        ru1 ru1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            n7aVar = cv1Var.W6();
        }
        B.t0(document, str, j, y57Var, threadMessage, storyItem, ru1Var, u57Var, z, i, i2, z3, obj, n7aVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        az1 az1Var3 = this.O3;
        if (az1Var3 != null) {
            az1Var3.x(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        ot6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void b2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.m5 != z || !z2) {
            ImageView imageView = this.l2;
            int i = 0;
            if (imageView == null) {
                if (z || this.T7) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.l2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.l2;
                        int i2 = pqb.Nl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        kqb kqbVar = this.K4;
                        nrb.s(imageView3, i2, kqbVar, mode);
                        this.l2.setImageResource(2131231520);
                        ImageView imageView4 = this.l2;
                        int i3 = pqb.i6;
                        nrb.R(imageView4, pqb.f0(J0(i3), 1, -1), null, nrb.M(i3), kqbVar);
                        if (this.T7) {
                            this.l2.setTranslationX(gl.M(42.0f));
                            this.o2.addView(this.l2, que.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, que.o(44, 44));
                        }
                        this.l2.setOnClickListener(new sv1(this, (byte) 1));
                        this.l2.setContentDescription(sc6.M0(2131754917, null));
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
                if (this.T7) {
                    this.l2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
                this.n5 = ofFloat;
                ofFloat.addUpdateListener(new tv1(this, (byte) 10));
                this.n5.addListener(new rw1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(t43.h);
                this.n5.start();
            } else {
                this.l2.setScaleX(f);
                this.l2.setScaleY(f);
                this.l2.setAlpha(f2);
                if (this.T7) {
                    ImageView imageView5 = this.l2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            z2(this.l7);
            if (z3) {
                P(true);
            }
        }
    }

    @Override
    public final boolean c() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null && cv1Var.W7()) {
            return true;
        }
        return false;
    }

    public final void c0() {
        int i;
        if (this.f1 != null) {
            return;
        }
        uw1 uw1Var = new uw1(this, getContext(), (byte) 3);
        this.f1 = uw1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        uw1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, que.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        E2();
        this.h1.setContentDescription(sc6.M0(2131751555, "Delete"));
        m49 m49Var = this.h1;
        int i2 = pqb.i6;
        hf0 f0 = pqb.f0(J0(i2), 1, -1);
        jrb M = nrb.M(i2);
        kqb kqbVar = this.K4;
        nrb.R(m49Var, f0, null, M, kqbVar);
        this.f1.addView(this.h1, que.c(44.0f, 44));
        this.h1.setOnClickListener(new sv1(this, (byte) 18));
        hjc hjcVar = new hjc(getContext());
        this.g1 = hjcVar;
        hjcVar.setVisibility(4);
        hjc hjcVar2 = this.g1;
        hjcVar2.T = !this.i6;
        hjcVar2.setRoundFrames(true);
        this.g1.setDelegate(new hx1(this, (byte) 0));
        this.f1.addView(this.g1, que.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(gl.M(14.0f));
        view.b = context.getDrawable(2131232810);
        view.a = pqb.b0(gl.M(5.0f), pqb.w0(null, pqb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, que.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        f89 f89Var = new f89(getContext(), kqbVar);
        this.i1 = f89Var;
        this.f1.addView(f89Var, que.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        z2(this.l7);
    }

    public final void c1(org.telegram.tgnet.tl.TL_keyboard.KeyboardButton r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.c1(org.telegram.tgnet.tl.TL_keyboard$KeyboardButton):void");
    }

    public final void c2(boolean z, boolean z2) {
        vqc vqcVar;
        if (this.J1 && (vqcVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                f89 f89Var = this.i1;
                float f = 1.0f;
                if (f89Var != null) {
                    vqcVar.c(Math.round(Math.max(1.0f, (f89Var.w - f89Var.s) * f89Var.r)));
                }
                if (z) {
                    gl.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    gl.u1(this.S1.c);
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
                    ofFloat.addUpdateListener(new tv1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(t43.h);
                    this.V1.start();
                }
                M2();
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
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.r6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.r6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final ValueAnimator d0() {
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
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float S2;
        short s;
        int i5;
        int i6;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float z2;
        int i7;
        if (this.a2 != null && this.C2 != null && !this.D1 && l96.e(360928) && this.C2.isShown()) {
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
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - gl.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f18 = recordCircle2.K;
                float f19 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, gl.M(10.0f)) * 1.5f) + gl.M(6.0f);
                int ceil = (int) Math.ceil(max * 2.0f);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(ceil, ceil, Bitmap.Config.ARGB_8888);
                    float f20 = f18 - max;
                    float f21 = f19 - max;
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.translate(-f20, -f21);
                    this.C2.draw(canvas);
                    int[] iArr3 = new int[ceil * ceil];
                    createBitmap.getPixels(iArr3, 0, ceil, 0, 0, ceil, ceil);
                    int i8 = ceil;
                    int max2 = Math.max(1, Math.round(gl.p * 0.75f));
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
                    int J0 = J0(pqb.Uf) | (-16777216);
                    float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
                    int[] iArr4 = new int[8];
                    int i12 = 0;
                    for (int i13 = 8; i12 < i13; i13 = 8) {
                        float f22 = fArr[i12];
                        if (f22 < 0.0f) {
                            f22 = -f22;
                            i7 = -16777216;
                        } else {
                            i7 = -1;
                        }
                        iArr4[i12] = en2.f(f22, J0, i7);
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
                                iArr6[i15] = T2(i17);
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
                    aya ayaVar = this.L5;
                    if (ayaVar == null) {
                        ayaVar = new aya(2400);
                        this.L5 = ayaVar;
                    }
                    ayaVar.a();
                    this.L5.e(false);
                    aya ayaVar2 = this.L5;
                    ayaVar2.u = iArr4;
                    ayaVar2.t = true;
                    float f23 = 0.12f;
                    if (pqb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    ayaVar2.v = f;
                    float f24 = width;
                    this.L5.U = 0L;
                    float f25 = -gl.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f25, Math.min(f3, f2));
                    if (max3 < (-gl.M(150.0f))) {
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
                        f23 = 0.2f;
                    }
                    aya ayaVar3 = this.L5;
                    ayaVar3.T = 0.0f;
                    ayaVar3.S = 0.0f;
                    float f26 = i9;
                    float min = Math.min(1.0f, 1400.0f / f26);
                    float f27 = gl.p;
                    this.R5 = f20;
                    boolean z3 = z;
                    this.S5 = i8 + f20;
                    float[] fArr2 = new float[2400];
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    while (true) {
                        f5 = f24;
                        if (i22 >= i8) {
                            break;
                        }
                        int i25 = 2400;
                        float f28 = 0.3f;
                        if (i23 >= 2400) {
                            break;
                        }
                        float f29 = f18;
                        int i26 = 0;
                        while (i26 < i8 && i23 < i25) {
                            int i27 = iArr3[(i22 * i8) + i26];
                            int i28 = i23;
                            int i29 = i27 >>> 24;
                            if (i29 <= 24) {
                                i6 = i22;
                                f16 = f21;
                            } else {
                                int i30 = i24 + 1;
                                int i31 = i30 * 7;
                                if (S2(i31 + 3) > (((i29 * 0.7f) / 255.0f) + f28) * min) {
                                    i6 = i22;
                                    f16 = f21;
                                    i24 = i30;
                                } else {
                                    float S22 = S2(i31 + 11);
                                    float S23 = S2(i31 + 12);
                                    float S24 = S2(i31 + 14);
                                    float f30 = i26 + f20;
                                    float f31 = S22 - 0.5f;
                                    i5 = i26;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i6 = i22;
                                    float f34 = S23 - 0.5f;
                                    float f35 = (f34 * f32) + i22 + f21;
                                    float f36 = this.R5;
                                    f13 = f19;
                                    f14 = f23;
                                    float i32 = Utilities.i((f33 - f36) / (this.S5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * S24) + (i32 * f14) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.M5) + f33;
                                    f15 = f5;
                                    float x = b00.x(f34, 3.0f, f27, f15);
                                    float x2 = b00.x(f31, 2.0f, f27, measuredHeight);
                                    if (z3) {
                                        z2 = W2(min2, f35, x, x2, max3, S2(i31 + 15));
                                        f16 = f21;
                                        f17 = f20;
                                        this.L5.k(min2, f35, dp1.g(S22, 0.2f, 0.38f, min2 - x, x), Math.min(f35, measuredHeight) - (((S24 * 10.0f) + 6.0f) * f27), x, x2, z2, f37, R2(iArr8, T2(i27)));
                                        aya ayaVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / z2;
                                        ayaVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f16 = f21;
                                        f17 = f20;
                                        z2 = mqb.z(i32, 0.16f, 0.92f, (S2(i31 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f35, dp1.g(S22, 0.25f, f28, f15 - min2, min2), Math.min(f35, measuredHeight) - (((S24 * 22.0f) + 8.0f) * f27), x, x2, z2, f37, R2(iArr8, T2(i27)));
                                    }
                                    i23 = i28 + 1;
                                    fArr2[i28] = (z2 * 0.95f) + f37;
                                    i24 = i30;
                                    i26 = i5 + max2;
                                    f5 = f15;
                                    i22 = i6;
                                    f19 = f13;
                                    f23 = f14;
                                    f21 = f16;
                                    f20 = f17;
                                    i25 = 2400;
                                    f28 = 0.3f;
                                }
                            }
                            i5 = i26;
                            f13 = f19;
                            f14 = f23;
                            f17 = f20;
                            f15 = f5;
                            i23 = i28;
                            i26 = i5 + max2;
                            f5 = f15;
                            i22 = i6;
                            f19 = f13;
                            f23 = f14;
                            f21 = f16;
                            f20 = f17;
                            i25 = 2400;
                            f28 = 0.3f;
                        }
                        i22 += max2;
                        f24 = f5;
                        f18 = f29;
                        i23 = i23;
                        f19 = f19;
                        f23 = f23;
                        f21 = f21;
                        f20 = f20;
                    }
                    float f38 = f21;
                    float f39 = f18;
                    float f40 = f19;
                    float f41 = f20;
                    float min3 = Math.min(1.0f, 650.0f / f26);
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
                                if (S2(i40 + 5) <= (((i38 * 0.7f) / 255.0f) + 0.3f) * min3) {
                                    float S25 = S2(i40 + 6);
                                    float S26 = S2(i40 + 7);
                                    float S27 = S2(i40 + 8);
                                    f7 = min3;
                                    float f42 = S25 - 0.5f;
                                    int i41 = i23;
                                    float f43 = max2;
                                    float f44 = (f42 * f43) + f41 + i36;
                                    i = i33;
                                    float f45 = S26 - 0.5f;
                                    float f46 = (f43 * f45) + f38 + i33;
                                    float f47 = f44 - f39;
                                    float f48 = f46 - f40;
                                    i3 = max2;
                                    float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                                    if (sqrt < gl.M(1.0f)) {
                                        double d = S27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f9 = (float) Math.sin(d);
                                        f10 = cos;
                                    } else {
                                        f9 = f48 / sqrt;
                                        f10 = f47 / sqrt;
                                    }
                                    float S28 = ((S2(i40 + 9) * 13.0f) + 7.0f) * f27;
                                    if (z3) {
                                        f11 = 0.6f;
                                    } else {
                                        f11 = 1.0f;
                                    }
                                    float f49 = S28 * f11;
                                    float f50 = S27 * 0.05f;
                                    float f51 = f10;
                                    float f52 = f9;
                                    float min4 = (Math.min(f50, 0.09f) * this.M5) + f44;
                                    float x3 = b00.x(f45, 3.0f, f27, f5);
                                    float x4 = b00.x(f42, 2.0f, f27, measuredHeight);
                                    if (z3) {
                                        f8 = max3;
                                        S2 = W2(min4, f46, x3, x4, max3, S2(i40 + 10)) * 1.08f;
                                        f12 = f50;
                                        i4 = i34;
                                        this.L5.k(min4, f46, dp1.g(S25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f46, measuredHeight) - (((S26 * 10.0f) + 6.0f) * f27), x3, x4, S2, f12, R2(iArr8, T2(i37)));
                                        aya ayaVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / S2;
                                        ayaVar5.f(Math.max(-abs2, Math.min(abs2, f8)));
                                    } else {
                                        f12 = f50;
                                        i4 = i34;
                                        f8 = max3;
                                        S2 = (S2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f46, dp1.g(S25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f46, measuredHeight) - (((S26 * 22.0f) + 8.0f) * f27), x3, x4, S2, f12, R2(iArr8, T2(i37)));
                                    }
                                    aya ayaVar6 = this.L5;
                                    int i42 = ayaVar6.D;
                                    int i43 = ((i42 + s) - 1) % ayaVar6.c;
                                    ayaVar6.x[i43] = f51 * f49;
                                    ayaVar6.y[i43] = f52 * f49;
                                    i2 = i41 + 1;
                                    fArr2[i41] = (S2 * 0.95f) + f12;
                                    i36 += i3;
                                    max3 = f8;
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
                            f8 = max3;
                            i36 += i3;
                            max3 = f8;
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
                    float f53 = i23;
                    this.U5 = fArr2[Math.min(i45, (int) (0.72f * f53))] * 1000.0f;
                    float f54 = fArr2[Math.min(i45, (int) (f53 * 0.95f))] * 1000.0f;
                    this.V5 = f54;
                    float f55 = this.U5;
                    this.W5 = (Math.max(60.0f, f54 - f55) * 0.7f) + f55;
                    this.O5 = createBitmap;
                    this.P5 = f41;
                    this.Q5 = f38;
                    this.T5 = 0.0f;
                    if (z3) {
                        this.L5.U = this.N5;
                    }
                    this.X5 = true;
                    RecordCircle recordCircle3 = this.C2;
                    recordCircle3.P = true;
                    recordCircle3.invalidate();
                    cz1 cz1Var = this.a2;
                    cz1Var.getClass();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!cz1Var.c && !cz1Var.e) {
                        if (cz1Var.f) {
                            f6 = cz1Var.a;
                        } else {
                            long j = cz1Var.H;
                            if (j < 0) {
                                j = uptimeMillis;
                            }
                            f6 = cz1.a(uptimeMillis - j);
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    cz1Var.s = gl.S1(0.85f, 1.0f, f6) * gl.M(5.0f);
                    cz1Var.n = true;
                    if (cz1Var.G) {
                        uptimeMillis -= 240;
                    }
                    cz1Var.r = uptimeMillis;
                    cz1Var.y = 0.0f;
                    cz1Var.x = 0.0f;
                    cz1Var.w = 0.0f;
                    cz1Var.c = false;
                    cz1Var.d.stop();
                    cz1Var.g().O(true, 0.0f);
                    cz1Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    x2();
                    float f56 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new uv1(this, this.a2, gl.M(3.0f) + gl.M(12.0f), this.C2));
                    ofFloat.addListener(new rw1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final gc d1() {
        gc gcVar = new gc(getContext());
        Drawable drawable = (Drawable) gcVar.b;
        gcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        gl.e3(new fc(gcVar, (byte) 2), 160L);
        return gcVar;
    }

    public final void d2(boolean z) {
        cv1 cv1Var;
        ln3 ln3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (cv1Var = this.E3) != null && !cv1Var.y() && ((ln3Var = this.j1) == null || !ln3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.u6 != z2) {
            if (z2) {
                ce7.s1(this.R).Q1().b();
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
            scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(420L).withEndAction(new yv1(this, z2, (byte) 1)).start();
            if (z2) {
                gc gcVar = this.h2;
                Objects.requireNonNull(gcVar);
                imageView.postDelayed(new fc(gcVar, (byte) 1), 220L);
                jh5 jh5Var = this.N;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    this.N = null;
                }
                if (ce7.e1().getInt("aihintshown", 0) < 3) {
                    jh5 jh5Var2 = new jh5(getContext(), 3);
                    this.N = jh5Var2;
                    jh5Var2.q(true);
                    this.N.u(sc6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + gl.M(4.0f));
                    addView(this.N, que.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    jh5 jh5Var3 = this.N;
                    jh5Var3.r0 = new aw1(this, jh5Var2, (byte) 1);
                    jh5Var3.d = 4000L;
                    jh5Var3.w();
                    ce7.e1().edit().putInt("aihintshown", ce7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            jh5 jh5Var4 = this.N;
            if (jh5Var4 != null) {
                jh5Var4.f(true);
                this.N = null;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ex1 ex1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        yw1 yw1Var;
        long j;
        jz1 jz1Var;
        int i3;
        int i4 = 0;
        if (i == ep7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                q2();
            }
        } else if (i == ep7.l4) {
            py1 py1Var = this.V0;
            if (py1Var != null) {
                py1Var.Q.k1();
            }
            my1 my1Var = this.w2;
            if (my1Var != null) {
                ArrayList arrayList = my1Var.n;
                while (i4 < arrayList.size()) {
                    ((mq0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                wx1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == ep7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    ce7 s1 = ce7.s1(this.S.a);
                    long j2 = this.F3;
                    long threadMessageId = getThreadMessageId();
                    if (this.d1) {
                        i3 = 7;
                    } else {
                        i3 = 1;
                    }
                    s1.P4(i3, 0, j2, threadMessageId, null);
                }
                RecordCircle recordCircle = this.C2;
                if (recordCircle != null) {
                    recordCircle.setAmplitude(((Double) objArr[1]).doubleValue());
                }
            }
        } else if (i == ep7.s) {
            wx1 wx1Var2 = this.F0;
            if (wx1Var2 != null && wx1Var2.isFocused()) {
                gl.u1(this.F0);
            }
        } else {
            int i5 = ep7.m2;
            int i6 = ep7.n2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == ep7.l2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        cx1 cx1Var = this.c1;
                        if (cx1Var != null) {
                            if (booleanValue) {
                                jz1Var = jz1.a;
                            } else {
                                jz1Var = jz1.b;
                            }
                            cx1Var.j(jz1Var, true);
                        }
                        if (!this.u3) {
                            this.u3 = true;
                            D2(0, true);
                        } else {
                            RecordCircle recordCircle2 = this.C2;
                            if (recordCircle2 != null) {
                                recordCircle2.J = true;
                            }
                        }
                        hz1 hz1Var = this.Z0;
                        if (hz1Var != null) {
                            hz1Var.a(this.X1);
                        }
                        cz1 cz1Var = this.a2;
                        if (cz1Var != null) {
                            cz1Var.e = false;
                        }
                    }
                } else if (i == ep7.o2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.k7 = SystemClock.uptimeMillis() + j;
                    gl.e3(new iw1(this, (byte) 6), j + 16);
                } else if (i == ep7.p2) {
                    this.k7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    hz1 hz1Var2 = this.Z0;
                    if (hz1Var2 != null) {
                        hz1Var2.a(this.X1);
                    }
                    P(true);
                    this.u3 = true;
                    D2(0, true);
                } else if (i == ep7.s2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.k7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof fhc) {
                            fhc fhcVar = (fhc) obj;
                            this.T3 = fhcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = fhcVar.r;
                            hjc hjcVar = this.g1;
                            if (hjcVar != null) {
                                hjcVar.setVideoPath(str);
                                this.g1.setKeyframes(arrayList2);
                                this.g1.setVisibility(0);
                                this.g1.setMinProgressDiff(1000.0f / ((float) this.T3.r));
                                Y0();
                            }
                            D2(3, true);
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
                            c0();
                            if (this.f1 != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = 0;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = pdc.h(this.R).e();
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
                                this.S3 = new y57(pdc.t0, tL_message, false, true);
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
                                if (z && (yw1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    yw1Var.setAlpha(0.0f);
                                    yw1Var.setScaleX(0.0f);
                                    yw1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                f89 f89Var = this.i1;
                                String str2 = this.R3;
                                if (!f89Var.T) {
                                    f89Var.r = (float) d;
                                    f89Var.s = f;
                                    f89Var.w = f2;
                                    f89Var.x = false;
                                    f89Var.h.t(gl.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    f89Var.f.a(false, false);
                                    bic bicVar = f89Var.n;
                                    if (bicVar == null) {
                                        bicVar = new bic();
                                        f89Var.n = bicVar;
                                        bicVar.K = new us8(f89Var, (byte) 3);
                                    }
                                    bicVar.i0(Uri.fromFile(new File(str2)), "other");
                                    f89Var.i(false);
                                    f89Var.L = 0;
                                    f89Var.M = bArr;
                                    Bitmap bitmap = f89Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        f89Var.S0 = null;
                                    }
                                    f89Var.V0 = null;
                                    f89Var.W0 = false;
                                    f89Var.P0 = -1;
                                    f89Var.I0.a();
                                    f89Var.H0.a();
                                    f89Var.invalidate();
                                }
                                P(false);
                                if (z) {
                                    e0();
                                    f0();
                                    c0();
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
                                D2(3, !z);
                                if (z && ce7.e1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
                                    E0().u();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        az1 az1Var = this.O3;
                        if (az1Var != null) {
                            az1Var.x(null, true, 0, 0, 0L);
                        }
                    }
                } else if (i == ep7.u2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == ep7.e2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.z().H(this.S3)) {
                        y57 y57Var = MediaController.z().v0;
                        y57 y57Var2 = this.S3;
                        y57Var2.b0 = y57Var.b0;
                        y57Var2.i0 = y57Var.i0;
                    }
                } else if (i == ep7.z0) {
                    ww1 ww1Var = this.R0;
                    if (ww1Var != null) {
                        ww1Var.invalidate();
                    }
                } else if (i == ep7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !y57.f3(num2.intValue()) && (M0 = ce7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) != null && !fd2.N(M0) && !fd2.h0(M0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == ep7.n1) {
                    if (this.S2 != null) {
                        L2();
                    }
                } else if (i == ep7.t2) {
                    this.Q3 = null;
                    this.T3 = null;
                    D2(4, true);
                } else if (i == ep7.T2) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
                    if (longValue2 == this.F3) {
                        if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                            TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                            this.j0 = tL_botMenuButton.text;
                            this.k0 = tL_botMenuButton.url;
                            this.U7 = 3;
                        } else if (!this.e3) {
                            this.U7 = 1;
                        } else {
                            this.U7 = 2;
                        }
                        t2(false);
                    }
                } else if (i == ep7.a3) {
                    A2(true);
                } else if (i == ep7.i5) {
                    if (this.s2 && (ex1Var = this.K0) != null) {
                        ex1Var.setLocked(!pdc.h(this.R).p());
                    }
                    o0();
                } else if (i == ep7.S3) {
                    o0();
                }
            } else if (((Integer) objArr[0]).intValue() == this.v3) {
                this.k7 = 0L;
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
                            D2(i7, true);
                            return;
                        }
                        return;
                    }
                    D2(2, true);
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f89 f89Var;
        py1 py1Var = this.V0;
        if (py1Var != null && py1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, gl.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (f89Var = this.i1) != null && f89Var.getTrimProgress() > 0.0f) {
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
        uw1 uw1Var = this.o2;
        if (view != view2 && view != uw1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.K7.f;
            canvas.save();
            if (view == uw1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, boolean z2, int i, int i2) {
        if (this.T7) {
            return;
        }
        ru1 ru1Var = this.K3;
        cv1 cv1Var = this.E3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
        } else if (c() && i == 0) {
            ij.J(this.D3, cv1Var.a(), new pw1(this, document, str, obj, u57Var, z), this.K4);
        } else {
            ij.X(this.R, this.F3, 1, new qw1(this, document, str, u57Var, z2, i, i2, obj, z));
        }
    }

    public final void e0() {
        l lVar = this.D2;
        jpa jpaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            jpaVar.addView(this.D2, que.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        jpaVar.addView(this.C2, que.e(-1, -2, 80));
    }

    public final float e1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.K7.f;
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
        return frameLayout.getHeight() - gl.M(44.0f);
    }

    public final void e2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.N2 && this.K0 != null && getWidth() != 0) {
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                editable = wx1Var.getText();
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
                long j = W7;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        W7 = j;
                    } catch (Exception unused) {
                        j = 1;
                        W7 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences e1 = ce7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    jh5 jh5Var = this.G6;
                    if (jh5Var == null || !jh5Var.W || this.H6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.H6 = z;
                        jh5 jh5Var2 = this.G6;
                        if (jh5Var2 != null) {
                            jh5Var2.f(true);
                            this.G6 = null;
                        }
                        jh5 jh5Var3 = new jh5(getContext(), 3);
                        this.G6 = jh5Var3;
                        jh5Var3.r(13.0f);
                        setHintGlass(jh5Var3);
                        jh5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        jh5Var3.u(gl.T2(sc6.M0(i, null)));
                        addView(jh5Var3, que.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        w1(jh5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, jh5Var3, (byte) 1));
                        jh5Var3.r0 = new aw1(this, jh5Var3, (byte) 0);
                        jh5Var3.d = 3500L;
                        jh5Var3.w();
                    }
                }
            }
        }
    }

    public final void f0() {
        if (this.e1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.e1 = b6Var;
            b6Var.setClipChildren(false);
            this.e1.setVisibility(8);
            this.n2.addView(this.e1, que.c(44.0f, -1));
            this.e1.setOnTouchListener(new p8((byte) 28));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, que.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(gl.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            cz1 cz1Var = new cz1(this, getContext());
            this.a2 = cz1Var;
            linearLayout2.addView(cz1Var, que.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(j0());
            this.a2.setOnClickListener(new sv1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            hz1 hz1Var = new hz1(this, getContext());
            this.Z0 = hz1Var;
            linearLayout3.addView(hz1Var, que.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, que.e(-1, -1, 16));
        }
    }

    public final void f2() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null && fd2.V(cv1Var.e)) {
            e31.b0(cv1Var).f(ce7.s1(this.R).l4.p1.f(), new pv1(this, (byte) 14)).j();
        }
    }

    public final void g0() {
        if (this.y2 == null && this.E3 != null) {
            Drawable mutate = getContext().getResources().getDrawable(2131231504).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231505).mutate();
            int i = pqb.Nl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            kqb kqbVar = this.K4;
            nrb.x(this, mutate, i, kqbVar, mode);
            nrb.x(this, mutate2, pqb.ag, kqbVar, mode);
            in2 in2Var = new in2(mutate, mutate2);
            fx1 fx1Var = new fx1(this, getContext());
            this.y2 = fx1Var;
            fx1Var.setImageDrawable(in2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(sc6.M0(2131745568, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            fx1 fx1Var2 = this.y2;
            int i2 = pqb.i6;
            nrb.R(fx1Var2, pqb.f0(J0(i2), 1, -1), null, nrb.M(i2), kqbVar);
            this.n2.addView(this.y2, 2, que.e(44, 44, 85));
            this.y2.setOnClickListener(new sv1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void g1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        mqc mqcVar = this.r1;
        if (mqcVar != null) {
            mqcVar.k("destroy", true);
            pqc pqcVar = mqcVar.h;
            if (pqcVar != null) {
                gl.C2(pqcVar);
                mqcVar.h = null;
            }
            eqc eqcVar = mqcVar.L;
            if (eqcVar != null) {
                gl.C2(eqcVar);
                mqcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.V(this.q1);
        }
        ln3 ln3Var = this.j1;
        if (ln3Var != null) {
            DictationAsr.V(ln3Var.n0);
            ln3Var.o();
            ro3 ro3Var = ln3Var.F;
            if (ro3Var != null) {
                ro3Var.a();
            }
            ga2 ga2Var = ln3Var.b0;
            if (ga2Var != null) {
                ga2Var.f = null;
            }
            gl.C2(ln3Var.s);
            gl.C2(ln3Var.w);
            this.j1 = null;
        }
        f89 f89Var = this.i1;
        if (f89Var != null) {
            f89Var.T = true;
            bic bicVar = f89Var.n;
            if (bicVar != null) {
                bicVar.t0(false);
                f89Var.n.l0();
                f89Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            ot6 d0 = ot6.d0(this.R);
            long j2 = this.F3;
            cv1 cv1Var = this.E3;
            if (cv1Var != null && cv1Var.x4) {
                j = cv1Var.c();
            } else {
                j = 0;
            }
            f89 f89Var2 = this.i1;
            if (f89Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = f89Var2.getAudioLeft();
            }
            float f = audioLeft;
            f89 f89Var3 = this.i1;
            if (f89Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = f89Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        ep7.f(this.R).n(this, ep7.l2);
        ep7.f(this.R).n(this, ep7.o2);
        ep7.f(this.R).n(this, ep7.p2);
        ep7.f(this.R).n(this, ep7.m2);
        ep7.f(this.R).n(this, ep7.X5);
        ep7.f(this.R).n(this, ep7.n2);
        ep7.f(this.R).n(this, ep7.k2);
        ep7.f(this.R).n(this, ep7.s);
        ep7.f(this.R).n(this, ep7.s2);
        ep7.f(this.R).n(this, ep7.u2);
        ep7.f(this.R).n(this, ep7.e2);
        ep7.f(this.R).n(this, ep7.z0);
        ep7.f(this.R).n(this, ep7.K);
        ep7.f(this.R).n(this, ep7.n1);
        ep7.f(this.R).n(this, ep7.t2);
        ep7.f(this.R).n(this, ep7.T2);
        ep7.f(this.R).n(this, ep7.a3);
        ep7.f(this.R).n(this, ep7.i5);
        ep7.f(this.R).n(this, ep7.S3);
        ep7.e().n(this, ep7.l4);
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.A();
        }
        pv1 pv1Var = this.I0;
        if (pv1Var != null) {
            gl.r(pv1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            gl.d3(new m9(this.D3, (byte) 1));
        }
        jpa jpaVar = this.b2;
        if (jpaVar != null) {
            jpaVar.setDelegate(null);
        }
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
        }
    }

    public boolean g2(Runnable runnable) {
        return false;
    }

    public gb getAdjustPanLayoutHelper() {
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

    public gv1 getBotWebViewButton() {
        if (this.l0 == null) {
            gv1 gv1Var = new gv1(getContext());
            this.l0 = gv1Var;
            gv1Var.setVisibility(8);
            W();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, que.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return 0;
        }
        return wx1Var.getSelectionStart();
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
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) wx1Var.getLayoutParams()).bottomMargin - gl.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return null;
        }
        return wx1Var.getText();
    }

    public y57 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.o7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public x24 getEmojiView() {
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
        hz1 hz1Var = this.Z0;
        if (hz1Var != null && hz1Var.a) {
            return hz1Var.d;
        }
        return 0L;
    }

    public y57 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return gl.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wx1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(gl.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return 0;
        }
        try {
            return wx1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            yc4.g(e, true);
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

    public i87 getSendMessageSuggestionParams() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.j7();
        }
        return 0L;
    }

    public paa getSenderSelectView() {
        return this.q0;
    }

    public jpa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((qoa) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.getMessagesController().M1(cv1Var.a());
        }
        return ce7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = ot6.d0(pdc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.L7.e;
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

    public f8c getTrendingStickersAlert() {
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
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new rb0((kqb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(gl.M(28.0f));
            paint.setStrokeWidth(gl.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(sc6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new sv1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, que.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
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
        ot6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        py1 py1Var = this.V0;
        if (py1Var != null && document != null) {
            boolean isEmpty = py1Var.j1.isEmpty();
            py1Var.W();
            if (isEmpty) {
                py1Var.X(false);
            }
        }
    }

    public final void i0() {
        ValueAnimator valueAnimator = this.V6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V6 = null;
        }
        if (!this.u3) {
            p0(false, false);
            return;
        }
        if (this.T6) {
            this.U6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.T6 = false;
    }

    public final void i1() {
        this.Y2 = true;
        mqc mqcVar = this.r1;
        if (mqcVar != null) {
            mqcVar.k("chat paused", true);
        }
        if (j0() && this.u3) {
            n0();
        }
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        iw1 iw1Var = new iw1(this, (byte) 9);
        this.i7 = iw1Var;
        gl.e3(iw1Var, 500L);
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
            on onVar = this.z4;
            gx1 gx1Var = this.M4;
            Property property = View.TRANSLATION_Y;
            boolean z5 = false;
            if (i == 1) {
                if (i2 == 0) {
                    if (this.D3 == null && this.V0 == null) {
                        return;
                    }
                    Z();
                }
                if (i2 == 0) {
                    x();
                    if (this.X0) {
                        this.V0.getVisibility();
                    }
                    this.V0.setVisibility(0);
                    this.X0 = true;
                    my1 my1Var = this.w2;
                    if (my1Var != null && my1Var.getVisibility() != 8) {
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
                    py1 py1Var = this.V0;
                    if (py1Var != null && py1Var.getVisibility() != 8) {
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
                    ce7.s1(this.R).Y3.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = ce7.d1().getInt("kbd_height", gl.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = ce7.d1().getInt("kbd_height_land3", gl.M(f));
                    this.n3 = i5;
                }
                Point point = gl.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                cv1 cv1Var = this.E3;
                if (cv1Var != null && cv1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) cv1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                my1 my1Var2 = this.w2;
                if (my1Var2 != null) {
                    my1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.I7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!gl.E) {
                    gl.u1(this.F0);
                }
                jpa jpaVar = this.b2;
                if (jpaVar != null) {
                    this.p3 = i5;
                    jpaVar.requestLayout();
                    O1(true, true);
                    t2(true);
                    l1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        iw1 iw1Var = new iw1(this, (byte) 0);
                        if (this.w) {
                            this.x = iw1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.I7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(gb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, iw1Var, (byte) 12));
                            gl.e3(gx1Var, 50L);
                            onVar.d();
                        }
                        requestLayout();
                    }
                }
                o5d o5dVar = this.I7;
                if (o5dVar != null) {
                    ((s5d) o5dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    O1(false, true);
                }
                this.U2 = -1;
                py1 py1Var2 = this.V0;
                if (py1Var2 != null) {
                    if (i == 2 && !gl.D && !gl.E) {
                        this.v4 = false;
                        az1 az1Var = this.O3;
                        if (az1Var != null) {
                            az1Var.o(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        py1Var2.setShowing(false);
                        jw1 jw1Var = new jw1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            o5d o5dVar2 = this.I7;
                            py1 py1Var3 = this.V0;
                            if (o5dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(py1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(py1Var3, property, py1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(gb.w);
                            this.W0.setDuration(250L);
                            onVar.d();
                            this.W0.addListener(new v5(this, jw1Var, (byte) 13));
                        } else {
                            z3 = false;
                            this.x = jw1Var;
                        }
                        gl.e3(gx1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        az1 az1Var2 = this.O3;
                        if (az1Var2 != null) {
                            az1Var2.o(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    }
                    this.X0 = z5;
                }
                my1 my1Var3 = this.w2;
                if (my1Var3 != null && my1Var3.getVisibility() == 0) {
                    if (i != 2 || gl.D || gl.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            o5d o5dVar3 = this.I7;
                            my1 my1Var4 = this.w2;
                            if (o5dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(my1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(my1Var4, property, my1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(gb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new uy1(this, i, b));
                            onVar.d();
                            gl.e3(gx1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    ce7.s1(this.R).Y3.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.e1()).apply();
                }
                t2(true);
                o5d o5dVar4 = this.I7;
                if (o5dVar4 != null) {
                    ((s5d) o5dVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                P(true);
            }
            if (this.o4 && i != 1) {
                z4 = false;
                a2(false, false, false, true);
            } else {
                z4 = false;
            }
            y2(z4);
            I();
        }
    }

    public final void j(TLRPC.Document document) {
        Z();
        py1 py1Var = this.V0;
        int i = py1Var.d1;
        ot6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = py1Var.k1.isEmpty();
        py1Var.k1 = ot6.d0(i).j0(0, true);
        p24 p24Var = py1Var.z0;
        if (p24Var != null) {
            p24Var.f();
        }
        if (isEmpty) {
            py1Var.X(false);
        }
    }

    public final boolean j0() {
        if (this.l1) {
            if (!this.T2 || !this.d1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j1() {
        wx1 wx1Var;
        this.Y2 = false;
        if (ce7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                gl.e3(new iw1(this, (byte) 3), jArr[i]);
            }
        }
        iw1 iw1Var = this.i7;
        if (iw1Var != null) {
            gl.r(iw1Var);
            this.i7 = null;
        }
        if (!K0() || !A()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    az1Var.X0();
                }
                if (this.G2 == 0 && (wx1Var = this.F0) != null) {
                    wx1Var.requestFocus();
                }
                gl.F3(this.F0);
                if (!gl.D && !this.o3 && !gl.E) {
                    this.Z3 = true;
                    gx1 gx1Var = this.g4;
                    gl.r(gx1Var);
                    gl.e3(gx1Var, 100L);
                }
            }
        }
    }

    public final void j2() {
        az1 az1Var = this.O3;
        if ((az1Var == null || !az1Var.g()) && fg3.y(this.F3)) {
            TLRPC.Chat M0 = ce7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            e31 b0 = e31.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (fd2.p(M0)) {
                sb.append(sc6.M0(2131745327, null));
            }
            if (fd2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745324, null));
            }
            if (fd2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745325, null));
            }
            if (fd2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745328, null));
            }
            if (fd2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745329, null));
            }
            if (fd2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745323, null));
            }
            if (fd2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745326, null));
            }
            if (fd2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(sc6.M0(2131745330, null));
            }
            b0.G(2131624115, 3, sc6.a0("SendPlainTextRestrictionHint", null, 2131745312, sb.toString())).j();
        }
    }

    public final void k(boolean z) {
        cv1 cv1Var;
        if (this.A6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.A6, true);
            this.A6 = -1;
        }
        gx1 gx1Var = this.D6;
        if (gx1Var != null) {
            gl.r(gx1Var);
            this.D6 = null;
        }
        this.B6 = false;
        cc ccVar = this.y6;
        if (ccVar != null) {
            ccVar.e(false);
        }
        m();
        if (z && (cv1Var = this.E3) != null) {
            e31.b0(cv1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
        }
    }

    public final boolean k0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.g7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final boolean k1(android.view.View r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.k1(android.view.View):boolean");
    }

    public final void k2(boolean z) {
        boolean z2;
        float f;
        float f2;
        long j;
        cv1 cv1Var;
        ln3 ln3Var = this.j1;
        boolean z3 = true;
        if (ln3Var != null && ln3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (cv1Var = this.E3) != null && !cv1Var.y() && this.O2 == null)) {
            ce7.s1(this.R);
            boolean z4 = g11.a;
        } else {
            z3 = false;
        }
        if (this.v6 == z3) {
            return;
        }
        this.v6 = z3;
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(t43.h);
        if (!z2 && !this.w6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new yv1(this, z3, (byte) 2)).start();
    }

    public final long l() {
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            return cv1Var.a();
        }
        return this.F3;
    }

    public final void l0() {
        int i;
        b6 b6Var = this.e1;
        if (b6Var != null && (b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e1.getLayoutParams();
            if (j0()) {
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

    public final void l1() {
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        az1 az1Var = this.O3;
        if (az1Var != null) {
            az1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.M(72.0f);
            boolean z = this.W3;
            fm0 fm0Var = this.L7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        fm0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    fm0Var.a(true, false);
                }
            }
        }
    }

    public final boolean l2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || ce7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        jh5 jh5Var = new jh5(getContext(), 3);
        this.O = jh5Var;
        jh5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(sc6.a0(null, null, 2131744067, pp4.i(this.R, this.F3)));
        this.O.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - gl.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, que.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        jh5 jh5Var2 = this.O;
        jh5Var2.r0 = new iw1(this, (byte) 2);
        jh5Var2.d = 8000L;
        jh5Var2.w();
        ce7.e1().edit().putInt("channelsuggesthint2", ce7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final void m() {
        cc ccVar = this.y6;
        if (ccVar != null && ccVar.d) {
            ccVar.d = false;
            ccVar.d();
        }
    }

    public final void m0() {
        RecordCircle recordCircle;
        if (!this.u3 && ((recordCircle = this.C2) == null || !ChatActivityEnterView.this.j5)) {
            return;
        }
        this.u3 = false;
        this.X1 = 0L;
        this.D1 = true;
        try {
            D2(2, true);
            this.D1 = false;
            gl.e3(new iw1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public final void m1() {
        long j;
        ce7.e1().edit().putInt("aihintshown", 3).apply();
        ce7.s1(this.R).Q1().b();
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            j = cv1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.p1(this.t2);
                b1Var.f2 = new mw1(this, (byte) 1);
                nw1 nw1Var = new nw1(this, j, (byte) 0);
                b1Var.g2 = j;
                b1Var.j2 = nw1Var;
                b1Var.show();
                return;
            }
            return;
        }
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return;
        }
        n1(wx1Var.getText(), new mw1(this, (byte) 2));
    }

    public final void m2() {
        n2(true, false);
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new tv1(this, (byte) 6));
        return ofFloat;
    }

    public final void n0() {
        wx1 wx1Var;
        i0();
        ln3 ln3Var = this.j1;
        boolean z = true;
        if (ln3Var != null && ln3Var.p0 && ln3Var.r == 1) {
            ln3Var.w();
        }
        wx1 wx1Var2 = this.F0;
        if (wx1Var2 != null && wx1Var2.length() > 0) {
            tw1 tw1Var = this.N4;
            tw1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = tw1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.x2();
            if (this.B0) {
                f = 0.5f;
            }
            tw1 tw1Var2 = this.P4;
            tw1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = tw1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.x2();
        }
        if (!this.u3 || (wx1Var = this.F0) == null || wx1Var.length() <= 0) {
            z = false;
        }
        this.X6 = z;
        try {
            m0();
            this.X6 = false;
            ww1 ww1Var = this.R0;
            if (ww1Var != null) {
                ww1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void n1(CharSequence charSequence, gfc gfcVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            j = cv1Var.a();
        } else {
            j = this.F3;
        }
        boolean z2 = false;
        if (ec.b(this.R, l()) != null) {
            z = true;
        } else {
            z = false;
        }
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.I0 = new ow1(this, z, (byte) 0);
        b1Var.q1(charSequence);
        b1Var.T2 = new iw1(this, (byte) 23);
        b1Var.e2 = new y0(this, gfcVar, (byte) 29);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.o1(j, z2, new nw1(this, j, (byte) 1));
        b1Var.show();
    }

    public final void n2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            uw1 uw1Var = this.f1;
            if ((uw1Var == null || uw1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !U0()) {
                o1();
                iw1 iw1Var = this.W;
                if (iw1Var != null) {
                    gl.r(iw1Var);
                }
                iw1 iw1Var2 = new iw1(this, (byte) 18);
                this.W = iw1Var2;
                gl.e3(iw1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.L7.a(true, z);
                if (z3) {
                    wx1 wx1Var = this.F0;
                    if (wx1Var != null) {
                        wx1Var.requestFocus();
                    }
                    o1();
                    return;
                }
                return;
            }
            return;
        }
        uw1 uw1Var2 = this.f1;
        if ((uw1Var2 == null || uw1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            o1();
        }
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof ez1) && SystemClock.uptimeMillis() > this.H1) {
            ez1 ez1Var = (ez1) getSendButtonInternal();
            ez1Var.q0.e(true, 0.0f);
            ez1Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.X7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(gl.S1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(gl.S1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(gl.S1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            ln3 ln3Var = this.j1;
            if (ln3Var == null || !ln3Var.q()) {
                if (this.A0 && !this.T7 && mle.a(getContext())) {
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

    public void o1() {
        if ((!K0() || !A()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            az1 az1Var = this.O3;
            if (az1Var != null) {
                az1Var.X0();
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null && !gl.F3(wx1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final void o2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(t43.h);
        ofFloat2.setDuration(250L);
        boolean z = kha.a;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        Q2();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        lx1 lx1Var = this.r0;
        if (lx1Var != null) {
            lx1Var.e = false;
            lx1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = gl.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            M0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tx1 tx1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.y7 != -1 && (tx1Var = this.n0) != null) {
            a66 a66Var = (a66) tx1Var.c.getLayoutManager();
            if (a66Var != null) {
                a66Var.g1(this.y7, this.z7);
            }
            this.y7 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        uw1 uw1Var = this.o2;
        int measuredHeight = uw1Var.getMeasuredHeight();
        ep0 ep0Var = this.m0;
        ImageView imageView2 = this.S0;
        ww1 ww1Var = this.R0;
        if (ep0Var != null && ep0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams();
            int M = gl.M(10.0f);
            ep0 ep0Var2 = this.m0;
            if (ep0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = ep0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = gl.M(10.0f);
                ep0 ep0Var3 = this.m0;
                if (ep0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = ep0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) wx1Var.getLayoutParams();
                int M3 = gl.M(57.0f);
                ep0 ep0Var4 = this.m0;
                if (ep0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = ep0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            hm9 hm9Var = this.r2;
            if (hm9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) hm9Var.getLayoutParams();
                int M4 = gl.M(57.0f);
                ep0 ep0Var5 = this.m0;
                if (ep0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = ep0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            paa paaVar = this.q0;
            if (paaVar != null && paaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams()).leftMargin = gl.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = gl.M(7.0f) + i3;
                }
                wx1 wx1Var2 = this.F0;
                if (wx1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) wx1Var2.getLayoutParams()).leftMargin = gl.M(54.0f) + i3;
                }
                hm9 hm9Var2 = this.r2;
                if (hm9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) hm9Var2.getLayoutParams()).leftMargin = gl.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) ww1Var.getLayoutParams()).leftMargin = gl.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = gl.M(3.0f);
                }
                wx1 wx1Var3 = this.F0;
                if (wx1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) wx1Var3.getLayoutParams()).leftMargin = gl.M(50.0f);
                }
                hm9 hm9Var3 = this.r2;
                if (hm9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) hm9Var3.getLayoutParams()).leftMargin = gl.M(50.0f);
                }
            }
        }
        u2();
        super.onMeasure(i, i2);
        gv1 gv1Var = this.l0;
        if (gv1Var != null) {
            ep0 ep0Var6 = this.m0;
            if (ep0Var6 != null) {
                gv1Var.setMeasuredButtonWidth(ep0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - gl.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        R();
        S();
        if (measuredHeight > 0 && uw1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + uw1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(t43.h).setDuration(420L).start();
            }
            jh5 jh5Var = this.N;
            if (jh5Var != null) {
                jh5Var.setTranslationY((jh5Var.getTranslationY() + uw1Var.getMeasuredHeight()) - measuredHeight);
                km8.t(this.N.animate().translationY(0.0f), t43.h, 420L);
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
        hjc hjcVar = this.g1;
        if (hjcVar != null) {
            ArrayList arrayList = hjcVar.w;
            if (hjcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            ejc ejcVar = hjcVar.x;
            if (ejcVar != null) {
                ejcVar.cancel(true);
                hjcVar.x = null;
            }
            hjcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        m49 m49Var;
        m49 m49Var2;
        m49 m49Var3 = this.h1;
        if (m49Var3 != null && m49Var3.getAnimatedDrawable() == this.D5) {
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
                float M = gl.M(12.0f);
                this.h1.setPivotX(m49Var.getWidth() / 2.0f);
                this.h1.setPivotY((m49Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + gl.M(3.0f);
                    f89 f89Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    aya ayaVar = f89Var.I0;
                    ayaVar.S = sin;
                    ayaVar.T = cos;
                    f89Var.invalidate();
                }
            }
        }
    }

    public final void p0(boolean z, boolean z2) {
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
        ofFloat.addUpdateListener(new tv1(this, (byte) 8));
        this.V6.setDuration(220L);
        this.V6.setInterpolator(t43.g);
        this.V6.start();
    }

    public final void p1() {
        int i;
        if (!K0() || !A()) {
            cv1 cv1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(cv1Var)) {
                if (!gl.D && !gl.E && ((cv1Var == null || !cv1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                i2(i, 0, true, true);
                az1 az1Var = this.O3;
                if (az1Var != null) {
                    az1Var.X0();
                }
                wx1 wx1Var = this.F0;
                if (wx1Var != null) {
                    wx1Var.requestFocus();
                }
                gl.F3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!gl.D && !this.o3 && !gl.E) {
                    if (cv1Var == null || !cv1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        py1 py1Var = this.V0;
                        if (py1Var != null) {
                            py1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        gx1 gx1Var = this.g4;
                        gl.r(gx1Var);
                        gl.e3(gx1Var, 100L);
                    }
                }
            }
        }
    }

    public final boolean p2() {
        TLRPC.EncryptedChat encryptedChat;
        cv1 cv1Var = this.E3;
        if (cv1Var != null) {
            encryptedChat = cv1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && gl.X0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    public final boolean q0() {
        ln3 ln3Var;
        wx1 wx1Var;
        if (!this.c7) {
            if (this.l1 && (ln3Var = this.j1) != null && ln3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (wx1Var = this.F0) != null && wx1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void q1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.q1():void");
    }

    public final void q2() {
        boolean z;
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            if (ec.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            cc ccVar = this.y6;
            if (ccVar == null) {
                if (z) {
                    ccVar = new cc(ex1Var);
                    this.y6 = ccVar;
                    ex1Var.h0 = ccVar;
                    ex1Var.j0 = this;
                } else {
                    return;
                }
            }
            if (ccVar.b != z) {
                ccVar.b = z;
                ccVar.d();
            }
            if (z) {
                C0();
            }
        }
    }

    public final void r(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        j49 j49Var;
        boolean z3 = true;
        if (!this.d1 && this.i1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Z5 = z2;
        boolean z4 = this.J1;
        jc jcVar = this.W1;
        if (z4 == z2) {
            if (z2) {
                if (this.S1 != null) {
                    c2(false, false);
                    V1(z);
                    gl.r(jcVar);
                    gl.e3(jcVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = gl.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = gl.M(6.0f);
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
        layoutParams.leftMargin = gl.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = gl.M(f2);
        this.i1.setLayoutParams(layoutParams);
        hjc hjcVar = this.g1;
        if (hjcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hjcVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = gl.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = gl.M(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        m49 m49Var = this.h1;
        if (m49Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) m49Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    j49 j49Var2 = new j49(2131623977, gl.M(28.0f), gl.M(28.0f), false, null);
                    this.D5 = j49Var2;
                    j49Var2.E(true);
                }
                j49Var = this.D5;
            } else {
                j49Var = this.E5;
            }
            if (j49Var != null && this.h1.getAnimatedDrawable() != j49Var) {
                this.h1.setAnimation(j49Var);
                if (j49Var == this.D5) {
                    z3 = false;
                }
                j49Var.p0 = z3;
                E2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = gl.M(44.0f);
        }
        layoutParams4.height = M;
        this.f1.setLayoutParams(layoutParams4);
        uw1 uw1Var = this.f1;
        if (z2) {
            i3 = gl.M(44.0f);
        } else {
            i3 = 0;
        }
        uw1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new ix1(this));
            if (this.S1 == null) {
                vqc vqcVar = new vqc(getContext(), this.K4, new jx1(this));
                this.S1 = vqcVar;
                this.f1.addView(vqcVar, que.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            c2(false, false);
            V1(z);
            gl.r(jcVar);
            gl.e3(jcVar, 700L);
            return;
        }
        V1(false);
        this.i1.setNewStyleDelegate(null);
        vqc vqcVar2 = this.S1;
        if (vqcVar2 != null) {
            this.f1.removeView(vqcVar2);
            this.S1 = null;
        }
    }

    public final boolean r0() {
        ln3 ln3Var;
        if (this.l1 && (ln3Var = this.j1) != null && ln3Var.r()) {
            return true;
        }
        return false;
    }

    public final void r1(CharSequence charSequence, CharSequence charSequence2, String str) {
        cv1 cv1Var;
        if (this.F0 != null && (cv1Var = this.E3) != null) {
            ce7.s1(this.R);
            boolean z = g11.a;
            gj9 gj9Var = new gj9(str);
            gj9Var.h = charSequence;
            gj9Var.n = charSequence2;
            gj9Var.setResourceProvider(this.K4);
            gj9Var.K = cv1Var;
            gj9Var.s = cv1Var.U;
            gj9Var.w = cv1Var.a0;
            gj9Var.M = new pv1(this, (byte) 18);
            gj9Var.L = new pv1(this, (byte) 19);
            cv1Var.presentFragment(gj9Var);
        }
    }

    public final void r2() {
        float f;
        yw1 yw1Var = this.g2;
        if (yw1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.C7;
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            f = ex1Var.getAlpha() * (-b00.d(56.0f, ex1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        yw1Var.setTranslationX(f2 + f);
    }

    public final void s(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.B0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = V2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = gl.S1(0.55f, 1.0f, b00.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        x2();
        this.R0.setRotation((1.0f - t43.h.getInterpolation(i)) * (-20.0f));
    }

    public final void s0() {
        float f;
        ga2 G0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (j0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (G0 = G0()) != null) {
                    this.D2.getLocationInWindow(this.R7);
                    G0.getLocationInWindow(this.S7);
                    f = Math.min(0.0f, (((G0.getInputBubbleTop() + iArr2[1]) - gl.M(8.0f)) - gl.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.b6) + this.c6)));
                    if (Math.abs(f - this.Q7) >= 0.5f && (f != 0.0f || this.Q7 == 0.0f)) {
                        return;
                    }
                    this.Q7 = f;
                    this.D2.setTranslationY(this.b6 + this.c6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.Q7) >= 0.5f) {
            }
            this.Q7 = f;
            this.D2.setTranslationY(this.b6 + this.c6 + f);
        }
    }

    public final void s1() {
        pv1 pv1Var = new pv1(this, (byte) 3);
        if (!t1f.b(this.R, this.F3) && !ce7.s1(this.R).T3.contains(Long.valueOf(this.F3))) {
            ij.n(this.E3, ce7.s1(this.R).X1(Long.valueOf(this.F3)), new lj1(this, pv1Var, (byte) 24), new pv1(this, (byte) 4));
            return;
        }
        pv1Var.run();
    }

    public final void s2() {
        float f;
        int i;
        r2();
        drb drbVar = this.e2;
        if (drbVar != null) {
            drbVar.setTranslationX(this.E + this.y + this.C7);
            if (SystemClock.uptimeMillis() < this.B7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            drbVar.setAlpha(f);
            if (drbVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            drbVar.setVisibility(i);
            yw1 yw1Var = this.g2;
            if (yw1Var != null && this.k6) {
                yw1Var.setAlpha(this.k2 * this.G);
            }
        }
        fx1 fx1Var = this.y2;
        if (fx1Var != null) {
            fx1Var.setTranslationX(fx1Var.a);
        }
    }

    public void setAdjustPanLayoutHelper(gb gbVar) {
        this.V = gbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(ej6 ej6Var) {
        I1(ej6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            B2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        yw1 yw1Var = this.m2;
        if (yw1Var != null) {
            yw1Var.setTranslationX(f);
        }
    }

    public void setButtons(y57 y57Var) {
        K1(y57Var, true, true);
    }

    public void setCaption(String str) {
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setCaption(str);
            P(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        py1 py1Var = this.V0;
        if (py1Var != null) {
            py1Var.setChatInfo(chatFull);
        }
        fz1 fz1Var = this.G0;
        if (fz1Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            fz1Var.b = z;
            fz1Var.invalidate();
        }
        if (fd2.i0(chatFull)) {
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

    public void setDelegate(az1 az1Var) {
        this.O3 = az1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        y2(false);
        if (this.Q2 != null) {
            Y(true);
            this.u2.setOnClickListener(new sv1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(sc6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
            this.d0 = ce7.s1(this.S.a).t1();
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                textPaint = wx1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(gl.M(18.0f));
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
            G1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            drb drbVar = this.e2;
            if (drbVar != null) {
                drbVar.setVisibility(8);
            }
            yw1 yw1Var = this.g2;
            if (yw1Var != null) {
                this.k2 = 0.0f;
                yw1Var.setAlpha(0.0f);
                yw1Var.setScaleX(0.5f);
                yw1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            fx1 fx1Var = this.y2;
            if (fx1Var != null) {
                fx1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.o7 = j;
        ex1 ex1Var = this.K0;
        if (ex1Var != null) {
            ex1Var.setEffect(j);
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
                    pv1 pv1Var = new pv1(this, (byte) 26);
                    this.H2 = pv1Var;
                    gl.e3(pv1Var, 600L);
                    return;
                }
                return;
            }
            wx1 wx1Var = this.F0;
            if (wx1Var != null && wx1Var.isFocused()) {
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

    public void setInAppInsetsController(o5d o5dVar) {
        this.I7 = o5dVar;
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
            onLongClickListener = new lw1(this, (byte) 0);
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
        ce7.s1(this.R);
        boolean z = g11.a;
        this.t2 = richMessage;
        F2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            hz1 hz1Var = this.Z0;
            if (hz1Var != null) {
                hz1Var.setExternalFrameClock(z);
            }
            cz1 cz1Var = this.a2;
            if (cz1Var != null) {
                cz1Var.f = z;
                System.currentTimeMillis();
                cz1Var.h = -1L;
                cz1Var.invalidate();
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
        wx1 wx1Var = this.F0;
        if (wx1Var == null) {
            return;
        }
        wx1Var.setSelection(i, wx1Var.length());
    }

    public void setSideButtonsForAttach(yz1 yz1Var) {
        drb drbVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        yz1 yz1Var2 = this.J7;
        if (yz1Var2 != yz1Var) {
            if (yz1Var2 != null) {
                yz1Var2.e(0, false, true);
            }
            this.J7 = yz1Var;
            yw1 yw1Var = this.g2;
            if (yw1Var != null && (drbVar = this.e2) != null && drbVar.getVisibility() != 0) {
                if (yz1Var != null && S0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (yz1Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (yz1Var != null) {
                    if (z && !O2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    yz1Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = yw1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(320L);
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
        L2();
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
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            wx1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(jt6 jt6Var) {
        TL_stories.StoryItem storyItem;
        File file;
        String str;
        if (jt6Var != null) {
            boolean z = jt6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            az1 az1Var = this.O3;
            if (az1Var != null) {
                storyItem = az1Var.F0();
            } else {
                storyItem = null;
            }
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            y57 y57Var = this.I3;
            y57 threadMessage = getThreadMessage();
            n7a n7aVar = null;
            int i2 = this.v3;
            cv1 cv1Var = this.E3;
            if (cv1Var != null) {
                n7aVar = cv1Var.W6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            i87 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            dp3 dp3Var = z2.N1;
            if (z2.I1) {
                u20 u20Var = z2.G1;
                if (u20Var != null && u20Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = jt6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = y57Var;
                    z2.s1 = threadMessage;
                    z2.t1 = storyItem;
                    z2.u1 = n7aVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    ep7.f(z2.i1).k(ep7.o2, new Object[0]);
                    ep7.f(z2.i1).k(ep7.s2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(jt6Var.h), Float.valueOf(jt6Var.i));
                    return;
                } else if (!z2.b0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.c0(true);
            dp3Var.a(z2.M1);
            dp3Var.c(new jo6(z2, i2, jt6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, y57Var, storyItem));
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        uw1 uw1Var;
        float f3 = 0.0f;
        if (i == 0) {
            vqc vqcVar = this.S1;
            if (vqcVar != null) {
                vqcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.Z5 && (uw1Var = this.f1) != null && uw1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - gl.M(44.0f));
                }
                this.b6 = f3;
                this.D2.setTranslationY(f3 + this.c6 + this.Q7);
            }
            R();
            S();
        } else if (i == 1) {
            R();
            S();
        } else {
            int i2 = 0;
            if (i == 2) {
                y6a y6aVar = this.J0;
                y6aVar.setAlpha(f);
                y6aVar.setScaleX(gl.S1(0.5f, 1.0f, f));
                y6aVar.setScaleY(gl.S1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                y6aVar.setVisibility(i2);
            } else if (i == 3) {
                float S1 = gl.S1(1.0f, 0.79f, f);
                uw1 uw1Var2 = this.p2;
                uw1Var2.setScaleX(S1);
                uw1Var2.setScaleY(gl.S1(1.0f, 0.79f, f));
                float S12 = gl.S1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(S12);
                imageView.setScaleY(gl.S1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                ex1 ex1Var = this.K0;
                if (ex1Var != null) {
                    ex1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean t0() {
        if (DictationAsr.G() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!o5f.a() || !ce7.e1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean t1() {
        if (this.W0 != null) {
            return true;
        }
        return false;
    }

    public final void t2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.t2(boolean):void");
    }

    public final void u(caa caaVar) {
        az1 az1Var = this.O3;
        if (az1Var != null) {
            caaVar.H = az1Var.F0();
            caaVar.J = this.O3.R();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, y57 y57Var, y57 y57Var2, eq1 eq1Var) {
        cv1 cv1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && y57Var2 != null && ((cv1Var = this.E3) == null || cv1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) ujb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            n7a n7aVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                gl.g(tL_inlineButtonTypeCopy.copy_text);
                e31.b0(cv1Var).i(sc6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    caa b = caa.b(tL_keyboardButton.text, this.F3, y57Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (cv1Var != null) {
                        n7aVar = cv1Var.W6();
                    }
                    b.K = n7aVar;
                    b.O = this.o7;
                    this.o7 = 0L;
                    this.K0.setEffect(0L);
                    eaa.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (n01.A(tL_inlineButtonTypeUrl.url)) {
                    n01.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, eq1Var);
                    return true;
                }
                ij.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, eq1Var, null, this.K4);
                return true;
            } else if (ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                cv1Var.Rb(2, y57Var2);
                return true;
            } else if (ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) ujb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                cv1Var.ma();
                g41 g41Var = cv1Var.Y1;
                if (g41Var != null) {
                    g41Var.P2 = false;
                    g41Var.u3.setVisibility(8);
                    g41Var.D1(false, bool);
                    return false;
                }
            } else if (ujb.b(keyboardButtonProto)) {
                TLRPC.Message message = y57Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                ny1 ny1Var = new ny1(this, y57Var2, j2, keyboardButtonProto, y57Var, ce7.s1(this.R).X1(Long.valueOf(j)));
                if (!t1f.b(this.R, j2) && !ce7.s1(this.R).T3.contains(Long.valueOf(j2))) {
                    ij.n(cv1Var, ce7.s1(this.R).X1(Long.valueOf(this.F3)), new df2(this, ny1Var, j2, (byte) 16), null);
                    return true;
                }
                ny1Var.run();
                return true;
            } else if (ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = sc6.M0(2131745143, "ShareYouLocationTitle");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745145, "ShareYouLocationInfo");
                alertDialog$Builder.j(sc6.M0(2131747550, "OK"), new he(this, y57Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                cv1Var.showDialog(hdVar);
                return true;
            } else if (!ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!cv1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = y57Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = ce7.s1(this.S.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + cec.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = me4.j(1, "onlySelect", "dialogsType", true);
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
                            dk3 dk3Var = new dk3(j5);
                            dk3Var.E2 = new he(this, y57Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            cv1Var.presentFragment(dk3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ce7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        cv1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && y57Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().h();
                            } else {
                                X1 = ce7.s1(this.R).X1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                c13.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new ku0(this, y57Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            rv1 rv1Var = new rv1(this, y57Var2, tL_buttonTypeRequestPeer);
                            zj7 zj7Var = zj7.p2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || zj7.p2 != null) {
                                return false;
                            }
                            zj7 zj7Var2 = new zj7(Q, i, bool2, bool3, rv1Var);
                            zj7Var2.show();
                            zj7.p2 = zj7Var2;
                            return false;
                        } else {
                            Bundle j6 = me4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = y57Var2.k;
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
                                yc4.g(e, true);
                            }
                            dk3 dk3Var2 = new dk3(j6);
                            dk3Var2.E2 = new rv1(this, y57Var2, tL_buttonTypeRequestPeer);
                            cv1Var.presentFragment(dk3Var2);
                            return false;
                        }
                    } else {
                        yc4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                eaa.B(this.R).m0(true, y57Var2, keyboardButtonProto, null, null, cv1Var);
                return true;
            }
        }
        return false;
    }

    public boolean u1() {
        return true;
    }

    public final void u2() {
        int d;
        a66 a66Var;
        int K0;
        View m;
        float f;
        tx1 tx1Var = this.n0;
        if (tx1Var != null) {
            int childCount = tx1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            jpa jpaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (jpaVar.getMeasuredHeight() - i) - gl.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = b00.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = b00.d(162.8f, jpaVar.getMeasuredHeight(), 0);
            } else {
                d = b00.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, jpaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.y7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (a66Var = (a66) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = a66Var.m(K0)) != null) {
                    this.y7 = K0;
                    this.z7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, gl.M(8.0f));
            }
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        kqb kqbVar = this.K4;
        try {
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                nrb.l(wx1Var, 34, pqb.Me, kqbVar);
                nrb.v(this.F0, pqb.Ne, kqbVar);
                nrb.y(this.F0, pqb.mg, kqbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(J0(pqb.Sf));
            }
            fz1 fz1Var = this.G0;
            if (fz1Var != null) {
                ((qoa) fz1Var.c).setTextColor(J0(pqb.Nl));
                fz1Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(J0(pqb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            ex1 ex1Var = this.K0;
            if (ex1Var != null && this.L0 != 0 && ex1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Z0()) {
                    i2 = pqb.Nl;
                } else {
                    i2 = pqb.Pe;
                }
                int J0 = J0(i2);
                if (J0 != this.L0) {
                    this.L0 = J0;
                    pqb.F1(ex1Var.getBackground(), Color.argb(24, Color.red(J0), Color.green(J0), Color.blue(J0)), true);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        L();
        ln3 ln3Var = this.j1;
        if (ln3Var != null) {
            ln3Var.P();
        }
        E2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        cz1 cz1Var = this.a2;
        if (cz1Var != null) {
            cz1Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        hz1 hz1Var = this.Z0;
        if (hz1Var != null && (textPaint = hz1Var.G) != null) {
            textPaint.setColor(hz1Var.J.J0(pqb.G6));
        }
        hjc hjcVar = this.g1;
        if (hjcVar != null) {
            hjcVar.e.setColor(pqb.w0(null, pqb.a7, false));
            hjcVar.M = 0;
            fjc fjcVar = hjcVar.Q;
            if (fjcVar != null) {
                fjcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(J0(pqb.p7));
            } else {
                numberTextView.setTextColor(J0(pqb.y6));
            }
        }
        J0(pqb.Tf);
        tx1 tx1Var = this.n0;
        if (tx1Var != null) {
            tx1Var.d.setColor(pqb.w0(null, pqb.zj, false));
            jl0 jl0Var = tx1Var.r;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            tx1Var.invalidate();
        }
        my1 my1Var = this.w2;
        if (my1Var != null) {
            my1Var.d();
        }
        if (this.b1) {
            i = J0(pqb.Nl);
        } else {
            i = -1;
        }
        cx1 cx1Var = this.c1;
        if (cx1Var != null && (!this.u7 || i != this.s7)) {
            this.u7 = true;
            this.s7 = i;
            cx1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int J02 = J0(pqb.i6);
        if (!this.v7 || J02 != this.t7) {
            this.v7 = true;
            this.t7 = J02;
            ww1 ww1Var = this.R0;
            if (ww1Var != null) {
                ww1Var.setBackground(pqb.f0(J02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = gl.M(1.0f);
                int M2 = gl.M(3.0f);
                imageView.setBackground(pqb.W(gl.M(19.0f), J02, M, M2, M, M2));
            }
        }
    }

    public final void v(float f) {
        f89 f89Var;
        int i;
        this.U1 = f;
        f89 f89Var2 = this.i1;
        int i2 = 0;
        if (f89Var2 != null) {
            f89Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float S1 = gl.S1(1.0f, 0.94f, f);
            this.i1.setPivotX(gl.M(17.0f));
            this.i1.setPivotY(f89Var.getHeight() / 2.0f);
            this.i1.setScaleX(S1);
            this.i1.setScaleY(S1);
            this.i1.setTranslationX((-gl.M(20.0f)) * f);
            f89 f89Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            f89Var3.setVisibility(i);
        }
        vqc vqcVar = this.S1;
        if (vqcVar != null) {
            vqcVar.setModeProgress(f);
            vqc vqcVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            vqcVar2.setVisibility(i2);
        }
    }

    public final boolean v1() {
        if (this.k7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.k7) {
            return true;
        }
        this.k7 = 0L;
        return false;
    }

    public final void v2(boolean z) {
        if (this.U7 != 1 && this.F3 > 0) {
            W();
        }
        ep0 ep0Var = this.m0;
        if (ep0Var != null) {
            ep0Var.setWebView(K0());
        }
        t2(z);
    }

    public boolean w() {
        return false;
    }

    public final void w0() {
        CharSequence textToUse;
        c67 c67Var;
        i87 b;
        TLRPC.Chat chat;
        int i;
        i87 b2;
        y57 y57Var = this.O2;
        if (y57Var != null) {
            boolean o5 = y57Var.o5();
            cv1 cv1Var = this.E3;
            if (o5 && !fd2.z(this.R, 24, y57.B0(this.O2.k))) {
                if (cv1Var == null || (b2 = cv1Var.y5) == null) {
                    b2 = i87.b(this.O2.k.suggested_post);
                }
                if (!wza.R(this.R, b2.a)) {
                    if (cv1Var != null) {
                        cv1Var.vc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    gl.B3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!ce7.s1(this.R).M3() && ce7.s1(this.R).l4.p1.f() > this.e0) {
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
                    gl.e3(new pv1(this, (byte) 0), 200L);
                }
            }
            wx1 wx1Var = this.F0;
            if (wx1Var == null) {
                textToUse = "";
            } else {
                textToUse = wx1Var.getTextToUse();
            }
            y57 y57Var2 = this.O2;
            if (y57Var2 == null || y57Var2.D != 19) {
                textToUse = gl.n1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    gl.B3(-3.0f, this.F0, null);
                    yw0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = ot6.d0(this.R).Y(charSequenceArr, p2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                y57 y57Var3 = this.O2;
                y57Var3.y1 = charSequenceArr[0];
                y57Var3.z1 = Y;
                y57Var3.A1 = this.N3;
                if (cv1Var != null && (chat = cv1Var.e) != null && (((i = y57Var3.D) == 0 || i == 19) && !fd2.m(chat))) {
                    y57 y57Var4 = this.O2;
                    y57Var4.A1 = false;
                    TLRPC.Message message = y57Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (cv1Var != null && (c67Var = cv1Var.x5) != null) {
                    if (cv1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        y57 y57Var5 = this.O2;
                        y57Var5.A1 = false;
                        int i2 = y57Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            y57Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = c67Var.v;
                        y57 y57Var6 = this.O2;
                        if (webPage != null) {
                            y57Var6.A1 = false;
                            TLRPC.Message message2 = y57Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = cv1Var.x5.v;
                        } else {
                            y57Var6.A1 = false;
                            int i3 = y57Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = y57Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    c67 c67Var2 = cv1Var.x5;
                    message4.invert_media = c67Var2.r;
                    if (c67Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = c67Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    y57 y57Var7 = this.O2;
                    y57Var7.A1 = false;
                    int i4 = y57Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = y57Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.o5()) {
                    caa a = caa.a(y57.B0(this.O2.k), this.O2.y1.toString());
                    if (cv1Var == null || (b = cv1Var.y5) == null) {
                        b = i87.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = fg3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.t2();
                    y57 y57Var8 = this.O2;
                    a.r = y57Var8;
                    a.D = y57Var8;
                    boolean z2 = y57Var8.F0() instanceof TLRPC.TL_document;
                    y57 y57Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) y57Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = y57Var9.k.media;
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
                    eaa.B(this.R).q0(a);
                } else {
                    eaa B = eaa.B(this.R);
                    y57 y57Var10 = this.O2;
                    B.s(y57Var10, null, null, null, null, null, null, null, false, y57Var10.t2(), null);
                }
            }
            N1(null, null, false);
        }
    }

    public final void w1(jh5 jh5Var) {
        Editable editable;
        int[] iArr;
        float f;
        ex1 ex1Var = this.K0;
        if (ex1Var != null && getWidth() != 0) {
            wx1 wx1Var = this.F0;
            if (wx1Var != null) {
                editable = wx1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.I6);
                boolean z = ex1Var.getParent() instanceof View;
                int[] iArr2 = this.J6;
                if (z) {
                    ((View) ex1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = ex1Var.getLeft() + iArr2[0];
                    iArr2[1] = ex1Var.getTop() + iArr2[1];
                } else {
                    ex1Var.getLocationInWindow(iArr2);
                }
                float width = ex1Var.getWidth() / 2.0f;
                RectF rectF = this.K6;
                ex1Var.e(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = ex1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - gl.M(5.0f);
                int max = Math.max(0, Math.min(gl.M(8.0f), (int) Math.floor((getWidth() - f3) - gl.M(28.0f))));
                if (jh5Var.getPaddingRight() != max) {
                    jh5Var.setPadding(gl.M(8.0f), 0, max, 0);
                }
                jh5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - gl.M(200.0f);
                if (Math.abs(jh5Var.getTranslationY() - M2) > 0.5f) {
                    jh5Var.setTranslationY(M2);
                }
            } else if (jh5Var.W) {
                jh5Var.f(true);
            }
        }
    }

    public final void w2() {
        boolean z;
        wx1 wx1Var = this.F0;
        boolean z2 = false;
        if (wx1Var != null && wx1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        d2(z);
        wx1 wx1Var2 = this.F0;
        if (wx1Var2 != null && wx1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        k2(z2);
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            o5d o5dVar = this.I7;
            ViewGroup viewGroup = this.c2;
            py1 py1Var = this.V0;
            if (o5dVar == null) {
                viewGroup.addView(py1Var);
            } else {
                viewGroup.addView(py1Var, que.c(-1.0f, -1));
            }
        }
    }

    public final void x0(Canvas canvas, boolean z) {
        Paint paint;
        if (!this.i6) {
            return;
        }
        int A = (int) me4.A(1.0f, this.m6, pqb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = pqb.i3.getIntrinsicHeight() + A;
        if (z) {
            pqb.i3.setAlpha((int) (this.m6 * 255.0f));
            pqb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            pqb.i3.draw(canvas);
        }
        if (this.h6) {
            int J0 = J0(pqb.Je);
            Paint paint2 = this.l6;
            paint2.setColor(J0);
            if (kha.f() && this.b2 != null) {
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
        kqb kqbVar = this.K4;
        if (kqbVar != null) {
            paint = kqbVar.d("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = pqb.T0("paintChatComposeBackground");
        }
        canvas.drawRect(0.0f, f, width, height, paint);
    }

    public final void x1() {
        boolean z;
        drb drbVar = this.e2;
        if (drbVar != null) {
            if (this.F >= 0.05f && drbVar.getVisibility() == 0 && drbVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                s2();
            }
            if (z && this.y > gl.M(8.0f)) {
                this.y = gl.M(8.0f);
                s2();
            }
            if (z) {
                drbVar.setPivotX(drbVar.getWidth());
                drbVar.setPivotY(drbVar.getHeight() / 2.0f);
                drbVar.setScaleX(0.88f);
                drbVar.setScaleY(0.88f);
            }
        }
    }

    public final void x2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = gl.S1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        ww1 ww1Var = this.R0;
        ww1Var.setScaleX(this.r * this.h * f);
        ww1Var.setScaleY(this.r * this.h * f);
        ww1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final boolean y(boolean z) {
        if (SystemClock.uptimeMillis() >= this.B7 && !z && this.Q3 == null && !X0() && !O2()) {
            return false;
        }
        return true;
    }

    public final boolean y0(Canvas canvas, yec yecVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.G7.d(this.F0.canScrollVertically(-1));
        float d2 = this.H7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) yecVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + gl.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + gl.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) yecVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.E7;
        Paint paint = this.D7;
        Matrix matrix = this.F7;
        if (i > 0) {
            RectF rectF = gl.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - gl.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + gl.M(5.0f), this.F0.getY() + this.I2 + gl.M(13.0f));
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
            RectF rectF2 = gl.P;
            rectF2.set(this.F0.getX() - gl.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - gl.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + gl.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + gl.M(2.0f) + 1.0f);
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

    public final void y1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yv3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void y2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        y57 y57Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        wx1 wx1Var = this.F0;
        if (wx1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                wx1Var.r(charSequence, z);
                wx1 wx1Var2 = this.F0;
                String str3 = this.f;
                zt3 zt3Var = wx1Var2.v0;
                if (zt3Var != null) {
                    if (!sc6.a0 && z) {
                        z6 = true;
                    }
                    zt3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !T0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(sc6.M0(2131746940, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new fn2(2131232251, 0), 1, 2, 0);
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
                K2();
                cv1 cv1Var = this.E3;
                if (cv1Var != null && cv1Var.g4 == 8 && cv1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (cv1Var != null) {
                    j = cv1Var.getMessagesController().M1(cv1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (cv1Var != null) {
                    i = cv1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(sc6.M0(2131742518, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(cv1Var.f4)) {
                        this.F0.setHintText(sc6.M0(2131752740, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(cv1Var.f4);
                    wx1 wx1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        wx1Var3.setHintText(sc6.M0(2131752809, null));
                    } else {
                        wx1Var3.setHintText(sc6.M0(2131752645, null));
                    }
                } else {
                    fn2[] fn2VarArr = this.j7;
                    if (z2) {
                        if (j > 0) {
                            a0 = b2b.S0(sc6.a0(null, null, 2131744048, sc6.E((int) j, ','), fn2VarArr));
                        } else {
                            a0 = sc6.a0(null, null, 2131744049, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        fn2 fn2Var = fn2VarArr[0];
                        if (fn2Var != null) {
                            fn2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(sc6.M0(2131752679, null));
                    } else {
                        y57 y57Var2 = this.I3;
                        if (y57Var2 != null && (replyMarkup2 = y57Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.r(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            wx1 wx1Var4 = this.F0;
                            if (this.P2) {
                                M0 = sc6.M0(2131752534, null);
                            } else {
                                M0 = sc6.M0(2131743575, null);
                            }
                            wx1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(b2b.Y0(false, sc6.a0(null, null, 2131743573, sc6.E((int) j, ',')), fn2VarArr));
                            fn2 fn2Var2 = fn2VarArr[0];
                            if (fn2Var2 != null) {
                                fn2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (y57Var = this.b3) != null && (replyMarkup = y57Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.r(this.b3.k.reply_markup.placeholder, z);
                        } else if (cv1Var != null && cv1Var.U7()) {
                            y57 y57Var3 = this.J3;
                            if (y57Var3 != null && (tL_forumTopic = y57Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.r(sc6.a0(null, null, 2131743572, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = ce7.s1(this.R).h4.f(cv1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.r(sc6.a0(null, null, 2131743572, str), z);
                            } else {
                                this.F0.r(sc6.M0(2131743575, null), z);
                            }
                        } else {
                            if (fg3.y(this.F3)) {
                                TLRPC.Chat M02 = ce7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = ce7.s1(this.S.a).N0(-this.F3);
                                z4 = fd2.V(M02);
                                if (!z4 && fd2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(sc6.M0(2131745358, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = ce7.s1(this.S.a).X1(Long.valueOf(this.F3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && cv1Var != null && !cv1Var.x4) {
                                this.F0.setHintText(sc6.M0(2131745353, null));
                            } else if (cv1Var != null && cv1Var.j8() && !cv1Var.x4) {
                                if (cv1Var.m4 == null || !cv1Var.v4) {
                                    z5 = false;
                                }
                                wx1 wx1Var5 = this.F0;
                                if (z5) {
                                    wx1Var5.setHintText(sc6.M0(2131751962, null));
                                } else {
                                    wx1Var5.setHintText(sc6.M0(2131745982, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                wx1 wx1Var6 = this.F0;
                                if (z7) {
                                    wx1Var6.r(sc6.M0(2131752249, "ChannelSilentBroadcast"), z);
                                } else {
                                    wx1Var6.r(sc6.M0(2131752413, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(sc6.M0(2131743575, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        drb drbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(drbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(drbVar, View.SCALE_Y, 1.0f));
        return animatorSet;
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
        cx1 cx1Var = this.c1;
        if (cx1Var != null) {
            cx1Var.setVisibility(0);
        }
        this.Z2 = true;
        Y0();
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

    public final void z2(int i) {
        ImageView imageView;
        fx1 fx1Var;
        int M;
        fx1 fx1Var2;
        yw1 yw1Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.l7 = i;
        if (this.F0 != null) {
            y57 y57Var = this.O2;
            if (y57Var == null || y57Var.o5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                ex1 ex1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.T7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, ex1Var.l() - gl.M(44.0f)) + gl.M(f);
                } else if ((i == 1 || i == 2) && !r0()) {
                    yw1 yw1Var2 = this.m2;
                    if (yw1Var2 != null && yw1Var2.getVisibility() == 0 && (fx1Var2 = this.y2) != null && fx1Var2.getVisibility() == 0 && (yw1Var = this.g2) != null && yw1Var.getVisibility() == 0) {
                        M = gl.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        yw1 yw1Var3 = this.m2;
                        if ((yw1Var3 != null && yw1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((fx1Var = this.y2) != null && fx1Var.getTag() != null))) {
                            M = gl.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = gl.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = gl.M(48.0f) + M;
                    }
                } else {
                    fx1 fx1Var3 = this.y2;
                    if (fx1Var3 != null && fx1Var3.getTag() != null) {
                        layoutParams.rightMargin = gl.M(50.0f);
                    } else {
                        layoutParams.rightMargin = gl.M(2.0f);
                    }
                }
                if (r0() || (j0() && this.u3)) {
                    wx1 wx1Var = this.F0;
                    if (wx1Var == null) {
                        view = null;
                    } else {
                        view = (View) wx1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        view.getLocationInWindow(new int[2]);
                        aVar.getLocationInWindow(new int[2]);
                        M2 = Math.max(gl.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - gl.O(41.0f)) - gl.M(8.0f))));
                    } else {
                        M2 = gl.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, ex1Var.l() - gl.M(44.0f)));
                ex1 ex1Var2 = this.u2;
                if (ex1Var2 != null && ex1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - gl.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                uw1 uw1Var = this.f1;
                if (uw1Var != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uw1Var.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = b00.d(44.0f, ex1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override
    public hu3 getEditField() {
        return this.F0;
    }

    @Override
    public cv1 getParentFragment() {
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
    public final void v0(float f, int i) {
    }
}
