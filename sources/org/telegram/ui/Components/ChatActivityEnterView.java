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
public class ChatActivityEnterView extends FrameLayout implements nt7, aua, wbb, hmb, sa4, evb {
    public static long X7;
    public static final int Y7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public fz1 A5;
    public tp3 A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public int B6;
    public lm6 B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public boolean C6;
    public long C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public u89 D5;
    public boolean D6;
    public float D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final cy1 E2;
    public final bw1 E3;
    public Drawable E4;
    public u89 E5;
    public fy1 E6;
    public final Paint E7;
    public float F;
    public vy1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public final LinearGradient F7;
    public float G;
    public final d02 G0;
    public j63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public long G6;
    public final Matrix G7;
    public float H;
    public int H0;
    public long H1;
    public ow1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public ok5 H6;
    public final um H7;
    public float I;
    public ow1 I0;
    public boolean I1;
    public int I2;
    public e97 I3;
    public final Rect I4;
    public long I5;
    public boolean I6;
    public final um I7;
    public float J;
    public final gba J0;
    public boolean J1;
    public nh9 J2;
    public e97 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public zad J7;
    public boolean K;
    public final dy1 K0;
    public jm0 K1;
    public Editable K2;
    public qv1 K3;
    public final hvb K4;
    public float K5;
    public final int[] K6;
    public w02 K7;
    public TLRPC.UserFull L;
    public int L0;
    public hm0 L1;
    public boolean L2;
    public e97 L3;
    public final boolean L4;
    public s2b L5;
    public final RectF L6;
    public final ta4 L7;
    public ok5 M;
    public eb7 M0;
    public hm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final fy1 M4;
    public float M5;
    public hp3 M6;
    public final dn0 M7;
    public ok5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final sx1 N4;
    public long N5;
    public final RectF N6;
    public final dn0 N7;
    public ok5 O;
    public py1 O0;
    public float O1;
    public e97 O2;
    public zz1 O3;
    public final sx1 O4;
    public Bitmap O5;
    public svc O6;
    public final dn0 O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public rz1 P3;
    public final sx1 P4;
    public float P5;
    public final RectF P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final sx1 Q4;
    public float Q5;
    public String Q6;
    public float Q7;
    public int R;
    public final vx1 R0;
    public final int[] R1;
    public uz1 R2;
    public String R3;
    public final sx1 R4;
    public float R5;
    public long R6;
    public float R7;
    public k5 S;
    public final ImageView S0;
    public uvc S1;
    public TLRPC.ChatFull S2;
    public e97 S3;
    public boolean S4;
    public float S5;
    public qx3 S6;
    public final int[] S7;
    public boolean T;
    public xx1 T0;
    public boolean T1;
    public boolean T2;
    public emc T3;
    public long T4;
    public float T5;
    public boolean T6;
    public final int[] T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public boolean U6;
    public boolean U7;
    public hb V;
    public oz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public float V6;
    public int V7;
    public hx1 W;
    public AnimatorSet W0;
    public final sc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public ValueAnimator W6;
    public int W7;
    public boolean X0;
    public long X1;
    public boolean X2;
    public e97 X3;
    public float X4;
    public boolean X5;
    public byte X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public boolean Y6;
    public f02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public int Z6;
    public int a;
    public kk1 a0;
    public final a a1;
    public b02 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public final ow1 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final bua b2;
    public e97 b3;
    public boolean b4;
    public float b5;
    public final ow1 b6;
    public final fy1 b7;
    public b8 c;
    public NumberTextView c0;
    public final by1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public ValueAnimator c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public boolean d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final zvb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public u89 e7;
    public String f;
    public b63 f0;
    public tx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public ioc g1;
    public final xx1 g2;
    public AnimatorSet g3;
    public final fy1 g4;
    public boolean g5;
    public float g6;
    public final float[] g7;
    public float h;
    public boolean h0;
    public x89 h1;
    public final pc h2;
    public AnimatorSet h3;
    public final eg0 h4;
    public long h5;
    public boolean h6;
    public final int[] h7;
    public boolean i0;
    public oc9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final ry1 i4;
    public boolean i5;
    public boolean i6;
    public boolean i7;
    public String j0;
    public dp3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public hx1 j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public final no2[] k7;
    public fw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public boolean l6;
    public long l7;
    public cq0 m0;
    public boolean m1;
    public xx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public final Paint m6;
    public byte m7;
    public float n;
    public sy1 n0;
    public boolean n1;
    public final tx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public float n6;
    public byte n7;
    public bq0 o0;
    public boolean o1;
    public final tx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final Rect o6;
    public boolean o7;
    public boolean p0;
    public Drawable p1;
    public final tx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public boolean p6;
    public long p7;
    public wea q0;
    public final ow1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public final ow1 q6;
    public Paint q7;
    public float r;
    public ky1 r0;
    public lvc r1;
    public nq9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public b8 r6;
    public Paint r7;
    public float s;
    public ow1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public ArrayList s6;
    public boolean s7;
    public int t0;
    public boolean t1;
    public TL_iv.RichMessage t2;
    public float t3;
    public boolean t4;
    public final RectF t5;
    public boolean t6;
    public int t7;
    public int u0;
    public float u1;
    public dy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public View u6;
    public int u7;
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
    public lz1 w2;
    public boolean w3;
    public boolean w4;
    public hm0 w5;
    public boolean w6;
    public boolean w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public hm0 x5;
    public boolean x6;
    public pz x7;
    public float y;
    public boolean y0;
    public float y1;
    public ey1 y2;
    public boolean y3;
    public final g y4;
    public final tj5 y5;
    public rz4 y6;
    public ny5 y7;
    public boolean z0;
    public float z1;
    public xx1 z2;
    public boolean z3;
    public final co z4;
    public boolean z5;
    public lc z6;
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
        public final el0 h;
        public float h0;
        public float i0;
        public final el0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            el0 el0Var = new el0(11, 360928);
            this.h = el0Var;
            el0 el0Var2 = new el0(12, 360928);
            this.n = el0Var2;
            this.r = pl.O(41.0f);
            this.s = pl.M(30.0f);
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
            zoc.l(this, mVar);
            el0Var.a = pl.M(47.0f);
            el0Var.b = pl.M(55.0f);
            el0Var.b();
            el0Var2.a = pl.M(47.0f);
            el0Var2.b = pl.M(55.0f);
            el0Var2.b();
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
                return wub.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return cq1.g(i, i, i, 1.0f);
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
            hvb hvbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231514).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = lvb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            jwb.x(this, mutate, i, hvbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231522).mutate();
            chatActivityEnterView.E4 = mutate2;
            jwb.x(this, mutate2, i, hvbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232718).mutate();
            chatActivityEnterView.F4 = mutate3;
            jwb.x(this, mutate3, i, hvbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231513).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = lvb.Nl;
            jwb.x(this, mutate4, i2, hvbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231521).mutate();
            chatActivityEnterView.C4 = mutate5;
            jwb.x(this, mutate5, i2, hvbVar, mode);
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
            float min = Math.min(measuredHeight - y, pl.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = pl.O(19.0f);
            float[] fArr = this.a0;
            boolean H0 = chatActivityEnterView.H0(fArr);
            int[] iArr8 = this.V;
            if (H0) {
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - pl.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - pl.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * pl.T1(f3, O, f19);
            float T1 = pl.T1(f, f4, f19);
            float T12 = pl.T1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = wub.B(k2, 0.09f, 1.0f, pl.T1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = pl.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = pl.T1(T1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float T13 = pl.T1(T12, f17, g);
            float min2 = Math.min(pl.T1((T1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (pl.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, T13 - f23, cos, T13 + f23);
            int f24 = mo2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.I0(lvb.Uf), chatActivityEnterView.I0(lvb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(T1, T12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(pl.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.S;
                float f26 = T1 - f25;
                if (f26 <= 0.0f) {
                    iArr2 = iArr6;
                    iArr3 = iArr7;
                    f7 = T1;
                    f8 = T12;
                } else {
                    double i2 = (Utilities.i(1.0f - (((f26 - f23) - f21) / (f23 + f21)), 1.0f, 0.15f) * 45.0f) + 25.0f;
                    float radians = (float) Math.toRadians(i2);
                    double radians2 = (float) Math.toRadians(i2);
                    float cos2 = (((float) Math.cos(radians2)) * f23) + f25;
                    float sin = T13 - (((float) Math.sin(radians2)) * f23);
                    f8 = T12;
                    float sin2 = (((float) Math.sin(radians2)) * f23) + T13;
                    double d = radians;
                    float cos3 = T1 - (((float) Math.cos(d)) * f21);
                    iArr3 = iArr7;
                    float sin3 = f8 - (((float) Math.sin(d)) * f21);
                    f7 = T1;
                    float sin4 = (((float) Math.sin(d)) * f21) + f8;
                    float f27 = (cos2 + cos3) / 2.0f;
                    float f28 = (T13 + f8) / 2.0f;
                    path2.moveTo(cos2, sin);
                    float f29 = f28 - max2;
                    iArr2 = iArr6;
                    path2.cubicTo(pl.T1(cos2, f27, 0.55f), pl.T1(sin, f29, 0.9f), pl.T1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(pl.T1(f27, cos3, 0.3f), f29, pl.T1(cos3, f27, 0.55f), pl.T1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(pl.T1(cos3, f27, 0.55f), pl.T1(sin4, f30, 0.9f), pl.T1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(pl.T1(f27, cos2, 0.3f), f30, pl.T1(cos2, f27, 0.55f), pl.T1(sin2, f30, 0.9f), cos2, sin2);
                    path2.close();
                }
            } else {
                iArr2 = iArr6;
                iArr3 = iArr7;
                f7 = T1;
                f8 = T12;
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
                oc9 oc9Var = chatActivityEnterView.i1;
                oc9Var.Q.set(rectF);
                oc9Var.R = -1.0f;
                oc9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                oc9 oc9Var2 = chatActivityEnterView.i1;
                oc9Var2.Q.set(rectF2);
                oc9Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                oc9Var2.invalidate();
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
                    centerX = pl.T1(centerX, f33, f13);
                    f32 = pl.T1(f32, f34, f13);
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
                oc9 oc9Var3 = chatActivityEnterView.i1;
                oc9Var3.Q.set(rectF2);
                oc9Var3.R = f12;
                oc9Var3.invalidate();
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
            chatActivityEnterView.X0();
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
            int i = lvb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(mo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(mo2.o(chatActivityEnterView.I0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > pl.M(140.0f)) {
                measuredWidth = pl.M(140.0f);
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
        public fg0 J;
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
            if (pl.q.x <= pl.M(320.0f)) {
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
            textPaint.setTextSize(pl.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            io9.o(textPaint2, pl.M(15.0f));
            int i = lvb.Nl;
            int i2 = ChatActivityEnterView.Y7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(pl.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = ag6.M0(2131744985, null);
            this.d = M0;
            String M02 = ag6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = lvb.eg;
            int i2 = ChatActivityEnterView.Y7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = lvb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(I02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            fg0 h0 = lvb.h0(pl.M(60.0f), 0, mo2.o(chatActivityEnterView.I0(i3), 26));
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
            fg0 fg0Var = this.J;
            if (fg0Var != null) {
                fg0Var.jumpToCurrentState();
            }
        }

        @Override
        public final void onDraw(Canvas canvas) {
            StaticLayout staticLayout;
            int I0;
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
                    int M3 = pl.M(16.0f) + staticLayout.getWidth();
                    if (pl.B(chatActivityEnterView.I0(lvb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        I0 = lVar.s.getColor();
                    } else {
                        I0 = chatActivityEnterView.I0(lvb.eg);
                    }
                    TextPaint textPaint = this.a;
                    textPaint.setColor(I0);
                    textPaint.setAlpha((int) ((1.0f - this.n) * Color.alpha(I0) * this.r));
                    this.b.setAlpha((int) (this.s * this.n));
                    int color = textPaint.getColor();
                    Paint paint2 = this.c;
                    paint2.setColor(color);
                    boolean z2 = this.L;
                    if (z2) {
                        this.w = pl.M(16.0f);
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
                            this.w = (-pl.M(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = pl.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                    float M5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + pl.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * pl.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                        if (chatActivityEnterView.s7) {
                            paint = chatActivityEnterView.q7;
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
                        f02 f02Var = chatActivityEnterView.Z0;
                        if (f02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = f02Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + pl.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - pl.M(f9)) + i2, f4);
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
                        measuredHeight -= pl.M(12.0f) - f4;
                        M2 = i;
                    } else {
                        M2 = (f7 + f3) - (pl.M(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.F.getWidth() + M2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-pl.M(f5), -pl.M(f5));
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
                    path.setLastPoint(pl.O(2.5f), f - pl.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(pl.O(2.5f), pl.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(pl.O(4.0f), f2 - pl.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(pl.O(4.0f), pl.O(5.0f) + f2);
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
                        zz1 zz1Var = chatActivityEnterView.O3;
                        if (chatActivityEnterView.P) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        zz1Var.F1(5, 0, i, chatActivityEnterView.p7, 0L, true);
                        dy1 dy1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.p7 = 0L;
                        dy1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.z0(0);
                        MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    sw6 d0 = sw6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    bw1 bw1Var = chatActivityEnterView.E3;
                    if (bw1Var != null && bw1Var.x4) {
                        j = bw1Var.c();
                    }
                    d0.E1(j2, j, null);
                    chatActivityEnterView.B2(2, true);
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

    public ChatActivityEnterView(Activity activity, bua buaVar, bw1 bw1Var, boolean z, hvb hvbVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        zz1 zz1Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i6 = nic.t0;
        this.R = i6;
        this.S = k5.a(i6);
        this.U = 1;
        this.d0 = -1;
        this.V7 = 1;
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
        this.W1 = new sc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = pl.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new fy1(this, (byte) 0);
        this.h4 = new eg0(this);
        this.i4 = new ry1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new co((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new fy1(this, (byte) 3);
        this.N4 = new sx1(this, (byte) 4);
        this.O4 = new sx1(this, (byte) 0);
        this.P4 = new sx1(this, (byte) 1);
        this.Q4 = new sx1(this, (byte) 2);
        this.R4 = new sx1(this, (byte) 3);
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
        this.y5 = new tj5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new ow1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.j6 = true;
        this.m6 = new Paint();
        this.n6 = 1.0f;
        this.o6 = new Rect();
        this.q6 = new ow1(this, (byte) 7);
        this.t6 = true;
        this.B6 = -1;
        this.J6 = new int[2];
        this.K6 = new int[2];
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.P6 = new RectF();
        this.a7 = new ow1(this, (byte) 11);
        this.b7 = new fy1(this, (byte) 2);
        this.f7 = new float[2];
        this.g7 = new float[2];
        this.h7 = new int[2];
        this.k7 = new no2[1];
        this.W7 = 1;
        this.z7 = -1;
        Paint paint = new Paint(1);
        this.E7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F7 = linearGradient;
        this.G7 = new Matrix();
        j63 j63Var = j63.h;
        this.H7 = new um(this, 0L, 280L, j63Var);
        this.I7 = new um(this, 0L, 280L, j63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        j63 j63Var2 = pc2.V;
        this.L7 = new ta4(0, this, j63Var2, 250L);
        this.M7 = new dn0(1, this, j63Var2, 250L, false);
        this.N7 = new dn0(2, this, j63Var, 320L, false);
        this.O7 = new dn0(3, this, j63Var, 320L, false);
        this.S7 = new int[2];
        this.T7 = new int[2];
        this.K4 = hvbVar;
        this.L4 = z;
        if (z && !pl.E && (bw1Var == null || !bw1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(lvb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        rt7.f(this.R).b(this, rt7.n2);
        rt7.f(this.R).b(this, rt7.q2);
        rt7.f(this.R).b(this, rt7.r2);
        rt7.f(this.R).b(this, rt7.o2);
        rt7.f(this.R).b(this, rt7.Z5);
        rt7.f(this.R).b(this, rt7.p2);
        rt7.f(this.R).b(this, rt7.m2);
        rt7.f(this.R).b(this, rt7.s);
        rt7.f(this.R).b(this, rt7.t2);
        rt7.f(this.R).b(this, rt7.v2);
        rt7.f(this.R).b(this, rt7.g2);
        rt7.f(this.R).b(this, rt7.B0);
        rt7.f(this.R).b(this, rt7.K);
        rt7.f(this.R).b(this, rt7.p1);
        rt7.f(this.R).b(this, rt7.u2);
        rt7.f(this.R).b(this, rt7.U2);
        rt7.f(this.R).b(this, rt7.b3);
        rt7.f(this.R).b(this, rt7.k5);
        rt7.f(this.R).b(this, rt7.T3);
        rt7.e().b(this, rt7.n4);
        this.D3 = activity;
        this.E3 = bw1Var;
        if (bw1Var != null) {
            this.v3 = bw1Var.getClassGuid();
        }
        this.b2 = buaVar;
        this.c2 = buaVar;
        buaVar.setDelegate(this);
        this.q3 = kh7.e1().getBoolean("send_by_enter", false);
        tx1 tx1Var = new tx1(this, activity, (byte) 0);
        this.o2 = tx1Var;
        tx1Var.setClipChildren(false);
        tx1Var.setClipToPadding(false);
        tx1Var.setPadding(0, pl.M(1.0f), 0, 0);
        addView(tx1Var, j0f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        tx1 tx1Var2 = new tx1(this, activity, (byte) 1);
        this.n2 = tx1Var2;
        tx1Var2.setClipChildren(false);
        tx1Var.addView(tx1Var2, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        vx1 vx1Var = new vx1(this, activity);
        this.R0 = vx1Var;
        vx1Var.setContentDescription(ag6.M0(2131754880, null));
        vx1Var.setFocusable(true);
        int M = pl.M(7.5f);
        vx1Var.setPadding(M, M, M, M);
        int i7 = lvb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(vx1Var, i7, hvbVar, mode);
        int i8 = lvb.i6;
        int I0 = I0(i8);
        int M2 = pl.M(1.0f);
        int M3 = pl.M(3.0f);
        vx1Var.setBackground(lvb.W(pl.M(19.0f), I0, M2, M3, M2, M3));
        vx1Var.setOnClickListener(new rw1(this, (byte) 3));
        tx1Var2.addView(vx1Var, j0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231792);
        jwb.s(imageView, i7, hvbVar, mode);
        int I02 = I0(i8);
        int M4 = pl.M(1.0f);
        int M5 = pl.M(3.0f);
        imageView.setBackground(lvb.W(pl.M(19.0f), I02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(ag6.M0(2131754023, null));
        imageView.setOnClickListener(new sc1(this, hvbVar, (byte) 10));
        tx1Var2.addView(imageView, j0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (bw1Var != null) {
                i3 = bw1Var.g4;
            } else {
                i3 = -1;
            }
            zvb zvbVar = new zvb((byte) 3, activity, this);
            this.e2 = zvbVar;
            zvbVar.setOrientation(0);
            zvbVar.setEnabled(false);
            zvbVar.setClipChildren(false);
            tx1Var2.addView(zvbVar, j0f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                b63 b63Var = new b63(activity, 2131231516, i7);
                this.f0 = b63Var;
                imageView2.setImageDrawable(b63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(ag6.M0(i4, str));
                jwb.s(imageView2, i7, hvbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                fg0 f0 = lvb.f0(I0(i8), 1, -1);
                fwb M6 = jwb.M(i8);
                imageView2.setBackground(f0);
                jwb.j(imageView2, f0, null, M6, hvbVar);
                if (this.W2 && ((zz1Var = this.O3) == null || !zz1Var.b0())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                zvbVar.addView(imageView2, j0f.o(44, 44));
                imageView2.setOnClickListener(new wx1(this, bw1Var, activity));
            }
            xx1 xx1Var = new xx1(this, activity, (byte) 0);
            this.g2 = xx1Var;
            xx1Var.setScaleType(scaleType);
            jwb.s(xx1Var, i7, hvbVar, PorterDuff.Mode.MULTIPLY);
            xx1Var.setImageResource(2131232194);
            fg0 f02 = lvb.f0(I0(i8), 1, -1);
            fwb M7 = jwb.M(i8);
            xx1Var.setBackground(f02);
            jwb.j(xx1Var, f02, null, M7, hvbVar);
            tx1Var2.addView(xx1Var, j0f.e(44, 44, 85));
            i = 4;
            xx1Var.setOnClickListener(new rw1(this, (byte) 4));
            xx1Var.setContentDescription(ag6.M0(2131754917, null));
            x2(1);
        } else {
            i = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        pc pcVar = new pc(activity);
        this.h2 = pcVar;
        imageView3.setImageDrawable(pcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView3, i7, hvbVar, mode2);
        fg0 f03 = lvb.f0(I0(i8), 1, pl.M(16.0f));
        fwb M8 = jwb.M(i8);
        imageView3.setBackground(f03);
        jwb.j(imageView3, f03, null, M8, hvbVar);
        tx1Var.addView(imageView3, j0f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(ag6.M0(2131755003, null));
        x6f.a(imageView3);
        imageView3.setOnClickListener(new rw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231563);
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i7, hvbVar, mode2);
        fg0 f04 = lvb.f0(I0(i8), 1, pl.M(16.0f));
        fwb M9 = jwb.M(i8);
        imageView4.setBackground(f04);
        jwb.j(imageView4, f04, null, M9, hvbVar);
        tx1Var.addView(imageView4, j0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(ag6.M0(2131754018, null));
        x6f.a(imageView4);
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
        imageView5.setImageResource(2131232717);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        jwb.s(imageView5, lvb.Yl, hvbVar, mode);
        tx1Var.addView(imageView5, j0f.e(44, 44, 85));
        tx1 tx1Var3 = new tx1(this, activity, (byte) 2);
        this.p2 = tx1Var3;
        tx1Var3.setClipChildren(false);
        tx1Var3.setClipToPadding(false);
        tx1Var.addView(tx1Var3, j0f.e(100, 44, 85));
        a aVar = new a(this, activity, hvbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        tx1Var3.addView(aVar, j0f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231513).mutate();
        this.B4 = mutate;
        jwb.x(this, mutate, i7, hvbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231521).mutate();
        this.C4 = mutate2;
        jwb.x(this, mutate2, i7, hvbVar, mode2);
        by1 by1Var = new by1(this, activity);
        this.c1 = by1Var;
        by1Var.setImportantForAccessibility(2);
        int M10 = pl.M(10.0f);
        by1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(by1Var, j0f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? hl2Var = new hl2();
        this.E2 = hl2Var;
        imageView6.setImageDrawable(hl2Var);
        imageView6.setContentDescription(ag6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        fg0 f05 = lvb.f0(I0(i8), 1, -1);
        fwb M11 = jwb.M(i8);
        imageView6.setBackground(f05);
        jwb.j(imageView6, f05, null, M11, hvbVar);
        tx1Var3.addView(imageView6, j0f.e(44, 44, 85));
        imageView6.setOnClickListener(new rw1(this, (byte) 11));
        if (c()) {
            i2 = 2131231518;
        } else {
            i2 = 2131232718;
        }
        dy1 dy1Var = new dy1(this, activity, i2, hvbVar);
        this.K0 = dy1Var;
        dy1Var.setVisibility(i);
        dy1Var.setContentDescription(ag6.M0(2131745312, null));
        dy1Var.setSoundEffectsEnabled(false);
        dy1Var.setScaleX(0.1f);
        dy1Var.setScaleY(0.1f);
        dy1Var.setAlpha(0.0f);
        tx1Var3.addView(dy1Var, j0f.e(100, 44, 85));
        dy1Var.setOnClickListener(new rw1(this, (byte) 12));
        dy1Var.setOnLongClickListener(new kx1(this, (byte) 0));
        if (pl.C1()) {
            tx1Var3.setOnLongClickListener(new kx1(this, (byte) 0));
        }
        gba gbaVar = new gba(activity, hvbVar);
        this.J0 = gbaVar;
        gbaVar.setVisibility(i);
        gbaVar.setOnClickListener(new rw1(this, (byte) 17));
        tx1Var3.addView(gbaVar, j0f.e(44, 44, 85));
        d02 d02Var = new d02(activity);
        gta gtaVar = (gta) d02Var.c;
        this.G0 = d02Var;
        gtaVar.setTextSize(16);
        d02Var.invalidate();
        d02Var.setVisibility(i);
        d02Var.setSoundEffectsEnabled(false);
        d02Var.setScaleX(0.1f);
        d02Var.setScaleY(0.1f);
        d02Var.setAlpha(0.0f);
        d02Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        gtaVar.setGravity(21);
        d02Var.invalidate();
        gtaVar.setTextColor(I0(i7));
        d02Var.invalidate();
        tx1Var3.addView(d02Var, j0f.e(74, 44, 85));
        d02Var.setOnClickListener(new rw1(this, (byte) 20));
        d02Var.setOnLongClickListener(new kx1(this, (byte) 1));
        SharedPreferences d1 = kh7.d1();
        this.m3 = d1.getInt("kbd_height", pl.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", pl.M(200.0f));
        W1(false, false);
        Q(false);
        K();
        c0();
    }

    public static boolean O(int r20, long r21, org.telegram.ui.ActionBar.e r23, java.lang.CharSequence r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.O(int, long, org.telegram.ui.ActionBar.e, java.lang.CharSequence):boolean");
    }

    public static int O2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float P2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int Q2(int i) {
        int green = Color.green(i) * 6;
        return (Color.blue(i) + (green + (Color.red(i) * 3))) / 10;
    }

    public static void S1(View view, boolean z, Paint paint) {
        if (view != null) {
            if (z) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 0) {
                view.setLayerType(0, null);
            }
        }
    }

    public static float S2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return wub.B(i, 2.0f, 3.0f, i * i);
    }

    public static float T2(float f, float f2, float f3, float f4, float f5, float f6) {
        return wub.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public e97 getThreadMessage() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        e97 e97Var;
        bw1 bw1Var = this.E3;
        if (bw1Var != null && (e97Var = bw1Var.m4) != null) {
            return e97Var.f1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.x4) {
            return this.F3 + "_" + bw1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence q(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        pm pmVar;
        Collections.sort(arrayList, sw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pr4.a(charSequence, false));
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
                            yfc yfcVar = new yfc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(yfcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            yfc yfcVar2 = new yfc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(yfcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            dub dubVar = new dub(obj2, 0);
                            int i7 = messageEntity.offset;
                            sw6.f(dubVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                dub dubVar2 = new dub(obj3, 0);
                                int i8 = messageEntity.offset;
                                sw6.f(dubVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                dub dubVar3 = new dub(obj4, 0);
                                int i9 = messageEntity.offset;
                                sw6.f(dubVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                dub dubVar4 = new dub(obj5, 0);
                                int i10 = messageEntity.offset;
                                sw6.f(dubVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                dub dubVar5 = new dub(obj6, 0);
                                int i11 = messageEntity.offset;
                                sw6.f(dubVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                xfc xfcVar = new xfc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(xfcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                pr4 pr4Var = new pr4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(pr4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                dub dubVar6 = new dub(obj8, 0);
                                int i16 = messageEntity.offset;
                                sw6.f(dubVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    pmVar = new pm(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    pmVar = new pm(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(pmVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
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
                        k89.e(spannableStringBuilder, i21, i24, z4);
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
                k89.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = ux3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                ef4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(ok5 ok5Var) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            ok5Var.l(bw1Var.L);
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
        d02 d02Var = this.G0;
        d02Var.setVisibility(i);
        if (z) {
            if (d02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = pl.M(f);
        } else {
            i2 = 0;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null && vy1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, pl.M(9.0f), i2, pl.M(10.0f));
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        tx1 tx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            uvc uvcVar = this.S1;
            if (uvcVar != null) {
                uvcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (tx1Var = this.f1) != null && tx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - pl.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.R7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            int i2 = 0;
            if (i == 2) {
                gba gbaVar = this.J0;
                gbaVar.setAlpha(f);
                gbaVar.setScaleX(pl.T1(0.5f, 1.0f, f));
                gbaVar.setScaleY(pl.T1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                gbaVar.setVisibility(i2);
            } else if (i == 3) {
                float T1 = pl.T1(1.0f, 0.79f, f);
                tx1 tx1Var2 = this.p2;
                tx1Var2.setScaleX(T1);
                tx1Var2.setScaleY(pl.T1(1.0f, 0.79f, f));
                float T12 = pl.T1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(T12);
                imageView.setScaleY(pl.T1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                dy1 dy1Var = this.K0;
                if (dy1Var != null) {
                    dy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final hz1 A0(e97 e97Var, boolean z) {
        CharSequence textToUse;
        ?? e97Var2 = new e97(e97Var.K1, e97Var.k, true, true);
        if (z) {
            vy1 vy1Var = this.F0;
            if (vy1Var == null) {
                textToUse = "";
            } else {
                textToUse = vy1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            e97.b(spannableStringBuilder, Y, true, true, false, true, 0);
            e97Var2.z = e97.C5(ux3.m(spannableStringBuilder, lvb.o2.getFontMetricsInt(), false, null, 0), Y, lvb.o2.getFontMetricsInt(), false);
        }
        return e97Var2;
    }

    public final void A1() {
        long j;
        int i;
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            zz1 zz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            zz1Var.F1(2, 0, i, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            e97 e97Var = MediaController.z().v0;
            if (e97Var != null && e97Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (e21.a) {
                io9.r(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        sw6 d0 = sw6.d0(this.R);
        long j2 = this.F3;
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.x4) {
            j = bw1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        O0(false);
        Q(true);
    }

    public final void A2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        float f;
        oz1 oz1Var;
        this.B0 = false;
        boolean z7 = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!ne2.v(chat) && (!ne2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = ne2.t(chat);
            boolean q = ne2.q(chat);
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
            v2();
            if (!this.B0 && (oz1Var = this.V0) != null) {
                oz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = ne2.s(chat);
            this.z0 = ne2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!ne2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && ne2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.U7 && cre.a(getContext())) {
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
            DictationAsr.j(this.q1);
            if (!rp3.h()) {
                rp3.k();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = I0(lvb.Nl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        by1 by1Var = this.c1;
        by1Var.setColorFilter(porterDuffColorFilter);
        by1Var.invalidate();
        w2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = kh7.e1().getBoolean("currentModeVideo", false);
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
        W1(z7, false);
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.invalidate();
    }

    public final boolean B() {
        uz1 C = C();
        if (!TextUtils.equals(C.a, this.R2.a) || !sw6.M(this.R2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final void B0() {
        if (this.A6 == null && this.F0 != null) {
            tp3 tp3Var = new tp3(this.F0);
            this.A6 = tp3Var;
            tp3Var.C = true;
            tp3Var.D = true;
            tp3Var.F = 0.0f;
            tp3Var.E = pl.M(5.0f);
            ob2 F0 = F0();
            if (F0 != null) {
                if (this.M6 == null) {
                    this.M6 = new hp3();
                }
                if (F0.n == null) {
                    F0.n = new g11(this, F0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), pl.q.x);
            tp3 tp3Var2 = this.A6;
            int M = pl.M(160.0f);
            tp3Var2.getClass();
            s2b s2bVar = tp3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (pl.M(4.0f) + max) * M;
                int[] iArr = tp3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        tp3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(pl.M(24.0f), pl.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = tp3Var2.w;
                    int i2 = tp3Var2.x;
                    tp3Var2.w = 0;
                    tp3Var2.x = createBitmap.getHeight();
                    int f = tp3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = tp3Var2.i;
                        int i4 = i3 * 3;
                        s2bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    s2bVar.b(canvas, 1.0f);
                    s2bVar.a();
                    tp3Var2.k = 0;
                    tp3Var2.w = i;
                    tp3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            sw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public void B2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B2(int, boolean):void");
    }

    public final uz1 C() {
        CharSequence textToUse;
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            textToUse = "";
        } else {
            textToUse = vy1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {pl.o1(textToUse)};
        ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final dp3 C0() {
        dp3 dp3Var = this.j1;
        if (dp3Var == null) {
            dp3 dp3Var2 = new dp3(getContext(), new d(this));
            this.j1 = dp3Var2;
            return dp3Var2;
        }
        return dp3Var;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        ux3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        pm[] pmVarArr = (pm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pm.class);
        if (pmVarArr != null) {
            for (pm pmVar : pmVarArr) {
                pmVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), em.f());
            }
        }
        k89.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(lvb.ag);
        int I02 = I0(lvb.Je);
        int I03 = I0(lvb.Vf);
        x89 x89Var = this.h1;
        if (x89Var != null) {
            x89Var.h(I0, "Cup Red");
            this.h1.h(I0, "Box Red");
            this.h1.h(I03, "Cup Grey");
            this.h1.h(I03, "Box Grey");
            this.h1.h(I03, "Box_Grey 2");
            this.h1.h(I03, "Line 1");
            this.h1.h(I03, "Line 2");
            this.h1.h(I03, "Line 3");
            this.h1.h(I02, "Line 1 Dup");
            this.h1.h(I02, "Line 2 Dup");
            this.h1.h(I02, "Line 3 Dup");
        }
    }

    public final float D(boolean z) {
        float f;
        float f2;
        int i;
        dn0 dn0Var = this.M7;
        ta4 ta4Var = this.L7;
        if (z) {
            if (ta4Var.h) {
                f = ta4Var.g;
            } else {
                f = ta4Var.f;
            }
            f2 = dn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ta4Var.f;
            f2 = dn0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final lvc D0() {
        lvc lvcVar = this.r1;
        if (lvcVar == null) {
            lvc lvcVar2 = new lvc(getContext(), new c(this));
            this.r1 = lvcVar2;
            return lvcVar2;
        }
        return lvcVar;
    }

    public boolean D1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.D1():boolean");
    }

    public final void D2() {
        boolean z;
        nq9 nq9Var = this.r2;
        if (nq9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            dy1 dy1Var = this.K0;
            ImageView imageView = this.S0;
            vx1 vx1Var = this.R0;
            if (z) {
                nq9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.setVisibility(8);
                }
                vx1Var.setVisibility(8);
                imageView.setVisibility(0);
                dy1Var.setLocked(!nic.h(this.R).p());
            } else {
                nq9Var.setVisibility(8);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    vy1Var2.setVisibility(0);
                }
                vx1Var.setVisibility(0);
                imageView.setVisibility(8);
                dy1Var.setLocked(false);
            }
            u2();
            if (z2 != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean E() {
        vy1 vy1Var;
        Editable text;
        bw1 bw1Var = this.E3;
        if (bw1Var != null && !bw1Var.y() && !this.l6) {
            dp3 dp3Var = this.j1;
            if (dp3Var == null || !dp3Var.q()) {
                if (this.s2) {
                    if (this.t2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.Q3 == null && (vy1Var = this.F0) != null && (text = vy1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public boolean E1(final boolean r38, final int r39, final int r40, long r41, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.E1(boolean, int, int, long, boolean):boolean");
    }

    public final void E2(boolean z) {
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
        boolean y = uh3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = kh7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            if (ne2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                b63 b63Var = this.f0;
                if (b63Var == null) {
                    b63Var = new b63(getContext(), 2131231516, lvb.Nl);
                    this.f0 = b63Var;
                }
                b63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            zvb zvbVar = this.e2;
            if (zvbVar != null) {
                if (zvbVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                x2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.O3 != null && !c() && this.O3.b0()) {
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
        ey1 ey1Var = this.y2;
        if (ey1Var != null) {
            if ((ey1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            ey1 ey1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            ey1Var2.setTag(num);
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
            ey1 ey1Var3 = this.y2;
            if (ey1Var3 != null) {
                if (z4) {
                    ey1Var3.setVisibility(0);
                }
                this.y2.setPivotX(pl.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                ey1 ey1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ey1Var4, View.ALPHA, f4);
                ey1 ey1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ey1Var5, View.SCALE_X, f3);
                ey1 ey1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ey1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new qx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        ey1 ey1Var7 = this.y2;
        if (ey1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ey1Var7.setVisibility(i2);
            ey1 ey1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ey1Var8.setAlpha(f);
            ey1 ey1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            ey1Var9.setScaleX(f2);
            ey1 ey1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            ey1Var10.setScaleY(f5);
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
        this.Y5 = false;
        X0();
        if (this.e2 != null) {
            this.y = 0.0f;
            q2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.c();
        F2(true);
    }

    public final ob2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ob2) {
                return (ob2) parent;
            }
        }
        return null;
    }

    public final void F1(boolean z, boolean z2, boolean z3) {
        if ((this.y3 != z || this.z3 != z2) && this.V0 != null) {
            if (this.X0 && !z3) {
                this.v4 = true;
                M0(false);
            } else if (z3) {
                o1();
            }
        }
        this.x3 = true;
        this.y3 = z;
        this.z3 = z2;
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.H(true, z, z2, true);
        }
        N1(false, !this.Y2);
    }

    public void F2(boolean z) {
        G2(false, z);
    }

    public final void G() {
        int i;
        if (this.T2 && this.d1) {
            zz1 zz1Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            zz1Var.F1(5, 0, i, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        B2(2, true);
    }

    public final long G0() {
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

    public final void G1() {
        ok5 ok5Var = this.M;
        if (ok5Var == null) {
            return;
        }
        ok5Var.u(ux3.o(pl.U2(ag6.a0(null, null, 2131743358, bjc.k(this.E3.h(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new ow1(this, (byte) 10)));
        ok5 ok5Var2 = this.M;
        ok5Var2.h = ok5.a(ok5Var2.getText(), this.M.getTextPaint());
    }

    public final void G2(boolean z, boolean z2) {
        TLRPC.Peer peer;
        TLRPC.Chat chat;
        TLRPC.Peer peer2;
        boolean z3;
        float f;
        float f2;
        float f3;
        ValueAnimator valueAnimator;
        vy1 vy1Var;
        wea weaVar;
        wea weaVar2;
        AnimatorSet animatorSet;
        tx1 tx1Var;
        if (this.O3 != null) {
            c0();
            if (this.U7) {
                peer2 = this.O3.k();
                chat = null;
            } else {
                TLRPC.Chat M0 = kh7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = kh7.s1(this.R).N0(-this.F3);
                if (N0 != null) {
                    peer = N0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = M0;
                peer2 = peer3;
            }
            if (peer2 == null && this.O3.x() != null && !this.O3.x().peers.isEmpty()) {
                peer2 = this.O3.x().peers.get(0).peer;
            }
            bw1 bw1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.x() == null || this.O3.x().peers.size() > 1) && !S0() && !W0() && (((animatorSet = this.i3) == null || !animatorSet.isRunning() || this.Y5) && (((tx1Var = this.f1) == null || tx1Var.getVisibility() != 0) && ((this.U7 || ((!ne2.V(chat) || ne2.k(chat)) && !ne2.p0(chat))) && (bw1Var == null || bw1Var.g4 != 9)))))) {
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
                    TLRPC.Chat M02 = kh7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (weaVar2 = this.q0) != null) {
                        weaVar2.setAvatar(M02);
                        this.q0.setContentDescription(ag6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (weaVar = this.q0) != null) {
                        weaVar.setAvatar(X1);
                        this.q0.setContentDescription(ag6.a0(null, null, 2131754771, ix2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            wea weaVar3 = this.q0;
            if (weaVar3 == null || weaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = pl.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            wea weaVar4 = this.q0;
            if (weaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) weaVar4.getLayoutParams();
                wea weaVar5 = this.q0;
                if (z3) {
                    f3 = ((-weaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-weaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                wea weaVar6 = this.q0;
                if (weaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) weaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                vx1 vx1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (vy1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + vy1Var.getLeft();
                    float translationX2 = vx1Var.getTranslationX() + vx1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    vy1 vy1Var2 = this.F0;
                    vy1Var2.getViewTreeObserver().addOnPreDrawListener(new jz1(this, vy1Var2, translationX, translationX2));
                } else if ((this.U7 || (bw1Var != null && bw1Var.a7() == 0 && bw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    wea weaVar7 = this.q0;
                    if (weaVar7 != null) {
                        weaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new im(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new kz1(this, z3, f, f8, f7, f6));
                    duration.start();
                    wea weaVar8 = this.q0;
                    if (weaVar8 != null) {
                        weaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    wea weaVar9 = this.q0;
                    if (weaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        weaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    vx1Var.setTranslationX(f5);
                    this.H = f5;
                    z2();
                    wea weaVar10 = this.q0;
                    if (weaVar10 != null) {
                        weaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final void H() {
        xx1 xx1Var;
        bw1 bw1Var;
        if (this.M == null && (xx1Var = this.z2) != null && xx1Var.getRight() != 0 && (bw1Var = this.E3) != null && ok0.d(bw1Var.t8)) {
            SharedPreferences sharedPreferences = kh7.s1(this.R).a4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), true)) {
                SharedPreferences.Editor edit = kh7.s1(this.R).a4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + bw1Var.a(), false).apply();
                ok5 ok5Var = new ok5(getContext(), 3);
                this.M = ok5Var;
                ok5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                G1();
                this.M.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, j0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                ok5 ok5Var2 = this.M;
                ok5Var2.r0 = new hx1(this, (byte) 24);
                ok5Var2.d = 8000L;
                ok5Var2.w();
            }
        }
    }

    public final boolean H0(float[] fArr) {
        dy1 dy1Var = this.K0;
        if (dy1Var != null && dy1Var.p0) {
            dy1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(dy1Var.getTranslationX()), iArr[1] - Math.round(dy1Var.getTranslationY())};
            View rootView = dy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + dy1Var.k0) - dy1Var.m0 <= rootView.getWidth() && iArr[0] + dy1Var.k0 + dy1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + dy1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + dy1Var.l0;
                fArr[2] = dy1Var.m0;
                fArr[3] = i + dy1Var.n0;
                fArr[4] = i2 + dy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(lm6 lm6Var, boolean z) {
        this.B7 = lm6Var;
        if (lm6Var.m() == 1 && ((TL_bots.BotInfo) lm6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) lm6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.V7 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.V7 = 2;
            } else {
                this.V7 = 1;
            }
        } else {
            this.V7 = 1;
        }
        bq0 bq0Var = this.o0;
        if (bq0Var != null) {
            bq0Var.E(lm6Var);
        }
        r2(z);
        N(z);
    }

    public final void H2() {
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
            x2(this.m7);
        }
        if (this.U7) {
            Y();
            boolean v = v();
            int i3 = this.R;
            if (v) {
                int[] iArr = kh7.s1(i3).W3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = hk5.b(i3, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i4 = b - this.e0;
                    if (this.U7) {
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
                            i2 = lvb.p7;
                        } else {
                            i2 = lvb.y6;
                        }
                        numberTextView2.setTextColor(I0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rx1(this, (byte) 3));
                }
            }
        }
    }

    public final void I() {
        boolean z;
        vy1 vy1Var = this.F0;
        if ((vy1Var == null || TextUtils.isEmpty(vy1Var.getText())) && !this.o3 && !this.Z3 && !T0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X();
        }
        cq0 cq0Var = this.m0;
        if (cq0Var != null) {
            boolean z2 = cq0Var.f;
            if (z2 != z) {
                cq0Var.f = z;
                cq0Var.requestLayout();
                cq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                vx1 vx1Var = this.R0;
                Float valueOf = Float.valueOf(vx1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(vx1Var, valueOf);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    hashMap.put(vy1Var2, Float.valueOf(vy1Var2.getX()));
                }
            }
        }
    }

    public final int I0(int i) {
        if (i == lvb.Uf) {
            i = lvb.Pe;
        }
        hvb hvbVar = this.K4;
        if (hvbVar != null) {
            return hvbVar.i(i);
        }
        return lvb.w0(null, i, false);
    }

    public final void I1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        r2(z2);
    }

    public final void I2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.I2():void");
    }

    public final boolean J0() {
        if (this.V7 == 3) {
            return true;
        }
        return false;
    }

    public final void J1(defpackage.e97 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J1(e97, boolean, boolean):void");
    }

    public final void J2() {
        boolean z;
        dy1 dy1Var = this.K0;
        if (dy1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !u1()) {
            z = true;
        } else {
            z = false;
        }
        ow1 ow1Var = this.b6;
        pl.r(ow1Var);
        if (z) {
            pl.f3(ow1Var, 250L);
        } else {
            dy1Var.setIconDimmed(false);
        }
    }

    public final void K() {
        bw1 bw1Var = this.E3;
        if (bw1Var == null) {
            return;
        }
        A2(bw1Var.e, bw1Var.t8);
    }

    public final boolean K0() {
        vy1 vy1Var = this.F0;
        if (vy1Var != null && vy1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void K1(e97 e97Var, String str, boolean z, boolean z2) {
        vy1 vy1Var;
        TLRPC.User user;
        iea b;
        String str2;
        if (str != null && getVisibility() == 0 && (vy1Var = this.F0) != null) {
            vba vbaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = vy1Var.getText().toString();
                if (e97Var != null && uh3.y(this.F3)) {
                    user2 = kh7.s1(this.S.a).X1(Long.valueOf(e97Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = wx6.o(str, "@", bjc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = a10.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                vy1 vy1Var2 = this.F0;
                vy1Var2.setSelection(vy1Var2.getText().length());
                this.G3 = false;
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    zz1Var.I0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    n1();
                }
            } else if (this.H0 > 0 && !c()) {
                zz1 zz1Var2 = this.O3;
                if (zz1Var2 != null) {
                    d02 d02Var = this.G0;
                    zz1Var2.a1(d02Var, ((gta) d02Var.c).getText(), true);
                }
            } else {
                if (e97Var != null && uh3.y(this.F3)) {
                    user = kh7.s1(this.S.a).X1(Long.valueOf(e97Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = iea.b(wx6.o(str, "@", bjc.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = iea.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                bw1 bw1Var = this.E3;
                if (bw1Var != null) {
                    vbaVar = bw1Var.X6();
                }
                b.K = vbaVar;
                b.O = this.p7;
                this.p7 = 0L;
                this.K0.setEffect(0L);
                t(b);
                kea.B(this.R).q0(b);
            }
        }
    }

    public final long K2(String str, Runnable runnable) {
        long j;
        no1 no1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.T6 = true;
        }
        try {
            if (!this.u3 && this.Q3 != null) {
                A1();
                if (runnable == null) {
                    j = 420;
                    if (!this.u3 || ((recordCircle = this.C2) != null && ChatActivityEnterView.this.j5)) {
                        this.X1 = 0L;
                        this.D1 = true;
                        G();
                    }
                    no1Var = new no1(this, str, runnable, (byte) 9);
                    if (j > 0 && runnable != null) {
                        no1Var.run();
                        return j;
                    }
                    pl.f3(no1Var, j);
                    return j;
                }
            }
            G();
            no1Var = new no1(this, str, runnable, (byte) 9);
            if (j > 0) {
            }
            pl.f3(no1Var, j);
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

    public final void L() {
        hvb hvbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        xx1 xx1Var = this.g2;
        vx1 vx1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((hvbVar = this.K4) == null ? lvb.I.o() : hvbVar.b())) {
            if (this.q7 == null) {
                this.q7 = new Paint();
            }
            Paint paint = this.r7;
            if (paint == null) {
                paint = new Paint();
                this.r7 = paint;
            }
            Paint[] paintArr = {this.q7, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.q7.setAlpha(179);
            this.q7.setColorFilter(new PorterDuffColorFilter(mo2.f(0.2f, -1, I0(lvb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.r7.setAlpha(138);
            this.s7 = true;
            S1(vx1Var, true, this.q7);
            S1(xx1Var, true, this.q7);
            vy1 vy1Var = this.F0;
            if (vy1Var != null && vy1Var.length() == 0) {
                z = true;
            }
            S1(vy1Var, z, this.r7);
        } else if (this.s7) {
            this.s7 = false;
            S1(vx1Var, false, null);
            S1(xx1Var, false, null);
            S1(this.F0, false, null);
        }
    }

    public final void L0() {
        ok5 ok5Var = this.O;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = this.M;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        pl.e3(new hx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            rt7 f = rt7.f(this.R);
            int i2 = rt7.n2;
            f.n(this, i2);
            rt7 f2 = rt7.f(this.R);
            int i3 = rt7.q2;
            f2.n(this, i3);
            rt7 f3 = rt7.f(this.R);
            int i4 = rt7.r2;
            f3.n(this, i4);
            rt7 f4 = rt7.f(this.R);
            int i5 = rt7.o2;
            f4.n(this, i5);
            rt7 f5 = rt7.f(this.R);
            int i6 = rt7.Z5;
            f5.n(this, i6);
            rt7 f6 = rt7.f(this.R);
            int i7 = rt7.p2;
            f6.n(this, i7);
            rt7 f7 = rt7.f(this.R);
            int i8 = rt7.m2;
            f7.n(this, i8);
            rt7 f8 = rt7.f(this.R);
            int i9 = rt7.s;
            f8.n(this, i9);
            rt7 f9 = rt7.f(this.R);
            int i10 = rt7.t2;
            f9.n(this, i10);
            rt7 f10 = rt7.f(this.R);
            int i11 = rt7.v2;
            f10.n(this, i11);
            rt7 f11 = rt7.f(this.R);
            int i12 = rt7.g2;
            f11.n(this, i12);
            rt7 f12 = rt7.f(this.R);
            int i13 = rt7.B0;
            f12.n(this, i13);
            rt7 f13 = rt7.f(this.R);
            int i14 = rt7.K;
            f13.n(this, i14);
            rt7 f14 = rt7.f(this.R);
            int i15 = rt7.p1;
            f14.n(this, i15);
            rt7 f15 = rt7.f(this.R);
            int i16 = rt7.u2;
            f15.n(this, i16);
            rt7 f16 = rt7.f(this.R);
            int i17 = rt7.U2;
            f16.n(this, i17);
            rt7 f17 = rt7.f(this.R);
            int i18 = rt7.b3;
            f17.n(this, i18);
            rt7 f18 = rt7.f(this.R);
            int i19 = rt7.k5;
            f18.n(this, i19);
            rt7 f19 = rt7.f(this.R);
            int i20 = rt7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            rt7.f(this.R).b(this, i2);
            rt7.f(this.R).b(this, i3);
            rt7.f(this.R).b(this, i4);
            rt7.f(this.R).b(this, i5);
            rt7.f(this.R).b(this, i6);
            rt7.f(this.R).b(this, i7);
            rt7.f(this.R).b(this, i8);
            rt7.f(this.R).b(this, i9);
            rt7.f(this.R).b(this, i10);
            rt7.f(this.R).b(this, i11);
            rt7.f(this.R).b(this, i12);
            rt7.f(this.R).b(this, i13);
            rt7.f(this.R).b(this, i14);
            rt7.f(this.R).b(this, i15);
            rt7.f(this.R).b(this, i16);
            rt7.f(this.R).b(this, i17);
            rt7.f(this.R).b(this, i18);
            rt7.f(this.R).b(this, i19);
            rt7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (uh3.y(this.F3)) {
            this.A0 = ne2.q(kh7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            bw1 bw1Var = this.E3;
            if (bw1Var != null && bw1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            F2(z2);
        }
    }

    public final boolean L2() {
        vy1 vy1Var;
        if (this.T6) {
            return true;
        }
        if (this.s1 && ((vy1Var = this.F0) == null || vy1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        e97 e97Var;
        vy1 vy1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        zad zadVar;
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
        if (i > pl.M(50.0f) && this.o3 && !pl.E) {
            if (z) {
                this.n3 = i;
                kh7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                kh7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        bua buaVar = this.b2;
        bw1 bw1Var = this.E3;
        if (T0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (bw1Var != null && bw1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) bw1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                lz1 lz1Var = this.w2;
                if (!lz1Var.f) {
                    i2 = Math.min(lz1Var.getKeyboardHeight(), i2);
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
            lz1 lz1Var2 = this.w2;
            if (lz1Var2 != null) {
                lz1Var2.setPanelHeight(i2);
                zad zadVar2 = this.J7;
                if (zadVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((cbd) zadVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = pl.q.x) || layoutParams.height != i2) && ((zadVar = this.J7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (zadVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (buaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        buaVar.requestLayout();
                        k1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && t1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.J7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new rx1(this, (byte) 0));
                            pl.f3(this.M4, 50L);
                            this.z4.d();
                            requestLayout();
                        }
                    }
                }
            }
        }
        if (this.A3 == i && this.B3 == z) {
            k1();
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
        if (this.o3 && T0() && this.q4 == null) {
            h2(0, this.U2, true, true);
        } else if (!this.o3 && !T0() && (e97Var = this.b3) != null && this.I3 != e97Var && !J0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(bw1Var) && (((vy1Var = this.F0) == null || TextUtils.isEmpty(vy1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = buaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !T0()) {
            this.p3 = 0;
            buaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            pl.r(this.g4);
        }
        k1();
    }

    public final void M0(boolean z) {
        N0(z, false, true);
    }

    public final void M1(defpackage.e97 r19, defpackage.z87 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(e97, z87, boolean):void");
    }

    public final void M2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || kh7.e1().getBoolean("asr_live_text", true)) {
                lvc lvcVar = this.r1;
                if (lvcVar != null && lvcVar.K && ((b = lvcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        pl.e3(new ow1(this, (byte) 9));
                        return;
                    }
                    lvcVar.i("field: record state " + i, true);
                } else if (lvcVar != null && lvcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        lvcVar.i("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (lvcVar != null) {
                        lvcVar.i("record state " + i, true);
                    }
                } else {
                    pl.e3(new ow1(this, (byte) 9));
                }
            }
        }
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        e97 e97Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (q64.g(this.R).e(str, this.B7) > 0 || ((e97Var = this.I3) != null && e97.d3(e97Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        dn0 dn0Var = this.O7;
        if (dn0Var.f != z2) {
            z3 = true;
        }
        dn0Var.a(z2, z);
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            dy1Var.y = z2;
            dy1Var.invalidate();
        }
        if (z3) {
            Q(z);
        }
    }

    public final boolean N0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (T0()) {
            if (this.U2 == 1 && (tL_replyKeyboardMarkup = this.c3) != null && z && this.b3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    kh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Y1(0, true);
                oz1 oz1Var = this.V0;
                if (oz1Var != null) {
                    oz1Var.r(true);
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
                }
                Z1(false, true, false, true);
                if (this.n4) {
                    Q(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                Y1(0, false);
                this.V0.r(false);
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    vy1Var2.requestFocus();
                }
            } else if (this.o4) {
                Z1(false, true, false, true);
                return true;
            } else {
                if (z3 && !z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                h2(0, 0, true, z4);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void N1(boolean z, boolean z2) {
        int currentPage;
        h02 h02Var;
        vy1 vy1Var;
        tx1 tx1Var;
        vx1 vx1Var = this.R0;
        if (vx1Var != null) {
            if (this.l3 || ((tx1Var = this.f1) != null && tx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            h02 h02Var2 = h02.f;
            h02 h02Var3 = h02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    h02Var = h02.d;
                } else {
                    return;
                }
            } else {
                oz1 oz1Var = this.V0;
                if (oz1Var == null) {
                    currentPage = kh7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = oz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((vy1Var = this.F0) == null || TextUtils.isEmpty(vy1Var.getText())))) {
                    if (currentPage == 1) {
                        h02Var = h02.c;
                    } else {
                        h02Var = h02Var2;
                    }
                } else {
                    h02Var = h02Var3;
                }
            }
            if (!this.A0 && h02Var == h02Var3) {
                h02Var3 = h02Var2;
            } else if (this.b || h02Var == h02Var3) {
                h02Var3 = h02Var;
            }
            vx1Var.j(h02Var3, z2);
            if (h02Var3 == h02Var2 && this.V0 == null) {
                sw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = kh7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    ux3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void N2() {
        if ((this.r1 != null || dbf.a()) && !this.N2 && !this.l1) {
            D0().t();
        }
    }

    public final void O0(boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.O0(boolean):void");
    }

    public final void O1() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.D3.getSystemService("accessibility");
        if (this.F0 != null && !accessibilityManager.isTouchExplorationEnabled()) {
            try {
                this.F0.requestFocus();
            } catch (Exception e) {
                ef4.g(e, true);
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
            W1(false, false);
            return;
        }
        boolean z3 = true;
        this.T2 = true;
        this.y0 = true;
        this.z0 = true;
        if (uh3.y(this.F3)) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            if (ne2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = ne2.s(M0);
            this.z0 = ne2.v(M0);
        } else {
            z = false;
        }
        if (!tla.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (tla.K0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = kh7.e1();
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
        W1(z3, false);
    }

    public final void P0() {
        z1();
        this.R3 = null;
        this.Q3 = null;
        this.S3 = null;
        this.T3 = null;
        ioc iocVar = this.g1;
        if (iocVar != null) {
            iocVar.a(true);
        }
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        ioc iocVar2 = this.g1;
        if (iocVar2 != null) {
            iocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.setVisibility(8);
        }
        X0();
    }

    public final void P1(CharSequence charSequence, boolean z) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            this.G3 = true;
            vy1Var.setText(charSequence);
            this.F0.g(true);
            vy1 vy1Var2 = this.F0;
            vy1Var2.setSelection(vy1Var2.getText().length());
            this.G3 = false;
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                zz1Var.I0(this.F0.getText(), true, z);
            }
        }
    }

    public final void Q(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q(boolean):void");
    }

    public void Q0(boolean z) {
        if (this.v2 != null && this.U3) {
            hx1 hx1Var = this.W;
            if (hx1Var != null) {
                pl.r(hx1Var);
            }
            this.U3 = false;
            this.V3 = false;
            if (this.W3) {
                this.M7.a(false, z);
            }
        }
    }

    public final void Q1(boolean z, boolean z2) {
        this.w3 = z;
        Q(z2);
    }

    public final void R() {
        int i;
        if (this.V0 != null) {
            Point point = pl.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int M = ((((this.d2 - pl.m) - pl.n) - pl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, pl.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                ry1 ry1Var = this.i4;
                if (i2 > M) {
                    ow1 ow1Var = new ow1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = ow1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        zad zadVar = this.J7;
                        int i3 = this.s4 - i;
                        if (zadVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i3), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(j63.f);
                        animatorSet2.addListener(new v5(this, ow1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.J7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    vy1 vy1Var = this.F0;
                    if (vy1Var != null) {
                        int selectionStart = vy1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        vy1 vy1Var2 = this.F0;
                        vy1Var2.setText(vy1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    zad zadVar2 = this.J7;
                    int i4 = this.s4 - i;
                    if (zadVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i4), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new sw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(j63.f);
                    animatorSet3.addListener(new rx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                zad zadVar3 = this.J7;
                if (zadVar3 != null) {
                    ((cbd) zadVar3).h(M);
                }
            }
        }
    }

    public final boolean R0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.R0():boolean");
    }

    public void R1(float f, float f2, float f3, boolean z) {
        int i;
        int i2;
        vy1 vy1Var;
        float f4;
        float f5 = 1.0f - f3;
        float f6 = f * f5;
        float f7 = f2 * f5;
        this.r = (f3 * 0.5f) + 0.5f;
        this.s = f3;
        v2();
        float f8 = -f6;
        this.R0.setTranslationX(f8);
        if (this.F0 == null) {
            i2 = 0;
        } else {
            int M = pl.M(40.0f);
            wea weaVar = this.q0;
            if (weaVar != null && weaVar.getVisibility() == 0) {
                i = pl.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        x89 x89Var = this.h1;
        if (x89Var != null) {
            x89Var.setTranslationX(f8);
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
        tx1 tx1Var = this.p2;
        tx1Var.setTranslationX(f7);
        this.z1 = f3;
        tx1Var.setAlpha((1.0f - this.y1) * f3);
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
        q2();
        z2();
        float f9 = f6 * f5;
        if (this.J != f9) {
            this.J = f9;
            oc9 oc9Var = this.i1;
            if (oc9Var != null) {
                oc9Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float T1 = pl.T1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(vy1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(T1);
            this.F0.setScaleY(T1);
            this.F0.setHintRightOffset(pl.W1(f3, pl.M(60.0f), 0));
        }
    }

    public final AnimatorSet R2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(j63.g);
        return animatorSet;
    }

    public final void S() {
        this.Q7 = D(true);
        s0();
        float D = D(false);
        if (this.P7 != D) {
            this.P7 = D;
            e1(D);
        }
    }

    public final boolean S0() {
        if (this.O2 != null) {
            return true;
        }
        return false;
    }

    public final void T() {
        boolean z;
        int i;
        int i2;
        View view;
        int i3;
        float f = this.M7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.L7.f;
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
        if (this.i7 != z) {
            tx1 tx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tx1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = pl.M(9.0f) + i;
            tx1Var.setLayoutParams(layoutParams);
            this.i7 = z;
            int M = pl.M(44.0f);
            if (z) {
                i2 = this.v2.getLayoutParams().height;
            } else {
                i2 = 0;
            }
            setMinimumHeight(M + i2);
            if (this.o4) {
                if (this.G2 == 0) {
                    Z1(false, true, false, true);
                } else {
                    R();
                }
            }
        }
    }

    public final boolean T0() {
        if (!this.X0 && !this.Y0) {
            return false;
        }
        return true;
    }

    public final void T1(boolean z) {
        int i;
        int i2;
        if (this.U7 == z) {
            return;
        }
        this.U7 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g2.setVisibility(i);
        if (z) {
            pl.D2(this.x2);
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
            y1();
            this.d0 = -1;
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                numberTextView.setVisibility(8);
            }
        }
        x2(this.m7);
        Q(false);
    }

    public final void U() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            sw6.d0(this.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, true, null);
        }
        setRichDraftPreview(null);
    }

    public final boolean U0(View view) {
        if (view != this.w2 && view != this.V0) {
            return false;
        }
        return true;
    }

    public final void U1(boolean z) {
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
                this.P1.setInterpolator(j63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        ob2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        tx1 tx1Var = this.f1;
        if (tx1Var != null) {
            tx1Var.invalidate();
        }
    }

    public final void V() {
        pl.v1(this.F0);
    }

    public final boolean V0() {
        if (this.u3 && ChatActivityEnterView.this.j5) {
            return true;
        }
        return false;
    }

    public final void V1(CharSequence charSequence, boolean z) {
        this.e = charSequence;
        this.f = null;
        w2(z);
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        xx1 xx1Var = new xx1(this, getContext(), (byte) 2);
        this.m2 = xx1Var;
        nh9 nh9Var = new nh9(getContext());
        this.J2 = nh9Var;
        xx1Var.setImageDrawable(nh9Var);
        nh9 nh9Var2 = this.J2;
        int i = lvb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hvb hvbVar = this.K4;
        jwb.x(this, nh9Var2, i, hvbVar, mode);
        this.J2.a(2131231503, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        xx1 xx1Var2 = this.m2;
        int i2 = lvb.i6;
        jwb.R(xx1Var2, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
        this.m2.setVisibility(8);
        pl.V3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, j0f.o(44, 44));
        this.m2.setOnClickListener(new rw1(this, (byte) 19));
    }

    public final boolean W0() {
        if (!this.u3) {
            AnimatorSet animatorSet = this.i3;
            if (animatorSet == null || !animatorSet.isRunning() || this.Z2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void W1(boolean z, boolean z2) {
        h02 h02Var;
        int i;
        String M0;
        String str;
        by1 by1Var = this.c1;
        if (by1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = kh7.e1();
            boolean z3 = false;
            if (uh3.y(this.F3)) {
                TLRPC.Chat M02 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (ne2.T(M02) && !M02.megagroup) {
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
            h02Var = h02.b;
        } else {
            h02Var = h02.a;
        }
        by1Var.j(h02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        by1Var.setContentDescription(ag6.M0(i, null));
        if (k0()) {
            M0 = ag6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = ag6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.d(k0());
        }
        by1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            cq0 cq0Var = new cq0(getContext());
            this.m0 = cq0Var;
            cq0Var.setOnClickListener(new rw1(this, (byte) 10));
            this.n2.addView(this.m0, j0f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            pl.V3(this.m0, false, 1.0f, true, false);
            cq0 cq0Var2 = this.m0;
            if (!cq0Var2.f) {
                cq0Var2.f = true;
                cq0Var2.h = 1.0f;
                cq0Var2.requestLayout();
                cq0Var2.invalidate();
            }
        }
    }

    public final void X1(e97 e97Var, qv1 qv1Var, e97 e97Var2) {
        boolean z;
        e97 e97Var3;
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.U7() && this.J3 != e97Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (e97Var != null) {
            if (this.L3 == null && (e97Var3 = this.b3) != this.I3) {
                this.L3 = e97Var3;
            }
            this.I3 = e97Var;
            this.K3 = qv1Var;
            this.J3 = e97Var2;
            if (bw1Var == null || !bw1Var.x4 || bw1Var.m4 != e97Var) {
                J1(e97Var, true, true);
            }
        } else if (this.I3 == this.b3) {
            this.I3 = null;
            this.J3 = null;
            this.K3 = null;
            J1(this.L3, true, false);
            this.L3 = null;
        } else {
            this.I3 = null;
            this.K3 = null;
            this.J3 = null;
        }
        N(true);
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            storyItem = zz1Var.E0();
        }
        MediaController z2 = MediaController.z();
        e97 threadMessage = getThreadMessage();
        z2.r1 = e97Var;
        z2.s1 = threadMessage;
        z2.t1 = storyItem;
        w2(z);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(I0(lvb.y6));
        this.c0.setTypeface(pl.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), j0f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        if (!c() && !this.O7.f) {
            return false;
        }
        return true;
    }

    public final void Y1(int i, boolean z) {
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
                oz1 oz1Var = this.V0;
                if (oz1Var != null) {
                    oz1Var.Z();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new sw1(this, (byte) 5));
                this.w0.addListener(new qx1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(j63.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        dy1 dy1Var = new dy1(this, getContext(), this.K4);
        this.u2 = dy1Var;
        dy1Var.setContentDescription(ag6.M0(2131751231, null));
        if (z) {
            x6f.a(this.u2);
        }
        this.o2.addView(this.u2, j0f.e(44, 44, 85));
    }

    public final boolean Z0() {
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Z1(boolean z, boolean z2, boolean z3, boolean z4) {
        final int i;
        hb hbVar = this.V;
        if ((hbVar == null || !hbVar.f) && !this.a4 && this.V0 != null) {
            if (z3 || this.o4 != z) {
                this.o4 = z;
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    zz1Var.Y0();
                }
                Point point = pl.q;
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
                co coVar = this.z4;
                ry1 ry1Var = this.i4;
                bua buaVar = this.b2;
                if (z5) {
                    if (z4) {
                        rt7.e().k(rt7.l1, 1);
                    }
                    int height = buaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - pl.m) - pl.n) - pl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, pl.M(175.0f) + i);
                    }
                    if (this.J7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    buaVar.requestLayout();
                    if (this.j6) {
                        buaVar.setForeground(new zb1(this));
                    }
                    vy1 vy1Var = this.F0;
                    if (vy1Var != null) {
                        int selectionStart = vy1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        vy1 vy1Var2 = this.F0;
                        vy1Var2.setText(vy1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        zad zadVar = this.J7;
                        int i2 = this.s4 - i;
                        if (zadVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, ry1Var, -i2), ObjectAnimator.ofInt(this.V0, ry1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(j63.f);
                        if (this.J7 == null) {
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
                                            int i4 = ChatActivityEnterView.Y7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.Y7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new rx1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        coVar.d();
                        this.r4 = 0.0f;
                        buaVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.r4 = 1.0f;
                        if (this.J7 == null) {
                            setTranslationY(-(this.s4 - i));
                            this.V0.setTranslationY(-(this.s4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    zad zadVar2 = this.J7;
                    if (zadVar2 != null) {
                        ((cbd) zadVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        rt7.e().k(rt7.m1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.J7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, ry1Var, 0), ObjectAnimator.ofInt(this.V0, ry1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(j63.f);
                        if (this.J7 == null) {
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
                                            int i4 = ChatActivityEnterView.Y7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.Y7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new qn(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        buaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        coVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.J7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        buaVar.requestLayout();
                        buaVar.setForeground(null);
                        buaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    zad zadVar3 = this.J7;
                    if (zadVar3 != null) {
                        ((cbd) zadVar3).h(i);
                    }
                }
                xx1 xx1Var = this.T0;
                if (xx1Var != null) {
                    if (this.o4) {
                        xx1Var.setContentDescription(ag6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        xx1Var.setContentDescription(ag6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final boolean a() {
        dp3 dp3Var = this.j1;
        if (dp3Var != null && dp3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.d1 != nic.t0) {
            this.c2.removeView(oz1Var);
            oz1Var = null;
            this.V0 = null;
        }
        if (oz1Var != null) {
            return;
        }
        boolean z2 = this.x3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.S2;
        boolean z3 = this.j6;
        boolean z4 = this.U0;
        if (this.J7 != null) {
            z = true;
        } else {
            z = false;
        }
        oz1 oz1Var2 = new oz1(this, this.E3, z2, context, chatFull, this.b2, z3, this.K4, z4, z);
        this.V0 = oz1Var2;
        oz1Var2.w0 = true;
        if (!this.j6) {
            oz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.J7 != null) {
            oz1 oz1Var3 = this.V0;
            oz1Var3.x0 = false;
            oz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new sz1(this));
        this.V0.setDragListener(new skc(this));
        oz1 oz1Var4 = this.V0;
        if (oz1Var4 != null) {
            oz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        w();
        K();
    }

    public final void a1(TLRPC.Document document, String str, a97 a97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                d02 d02Var = this.G0;
                zz1Var.a1(d02Var, ((gta) d02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Y1(0, true);
            this.V0.r(true);
            this.V0.y();
        }
        Z1(false, true, false, true);
        zz1 zz1Var2 = this.O3;
        vba vbaVar = null;
        if (zz1Var2 != null) {
            storyItem = zz1Var2.E0();
        } else {
            storyItem = null;
        }
        kea B = kea.B(this.R);
        long j = this.F3;
        e97 e97Var = this.I3;
        e97 threadMessage = getThreadMessage();
        qv1 qv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            vbaVar = bw1Var.X6();
        }
        B.t0(document, str, j, e97Var, threadMessage, storyItem, qv1Var, a97Var, z, i, i2, z3, obj, vbaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        zz1 zz1Var3 = this.O3;
        if (zz1Var3 != null) {
            zz1Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        sw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void a2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.m5 != z || !z2) {
            ImageView imageView = this.l2;
            int i = 0;
            if (imageView == null) {
                if (z || this.U7) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.l2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.l2;
                        int i2 = lvb.Nl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        hvb hvbVar = this.K4;
                        jwb.s(imageView3, i2, hvbVar, mode);
                        this.l2.setImageResource(2131231520);
                        ImageView imageView4 = this.l2;
                        int i3 = lvb.i6;
                        jwb.R(imageView4, lvb.f0(I0(i3), 1, -1), null, jwb.M(i3), hvbVar);
                        if (this.U7) {
                            this.l2.setTranslationX(pl.M(42.0f));
                            this.o2.addView(this.l2, j0f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, j0f.o(44, 44));
                        }
                        this.l2.setOnClickListener(new rw1(this, (byte) 1));
                        this.l2.setContentDescription(ag6.M0(2131754917, null));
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
                if (this.U7) {
                    this.l2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
                this.n5 = ofFloat;
                ofFloat.addUpdateListener(new sw1(this, (byte) 10));
                this.n5.addListener(new qx1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(j63.h);
                this.n5.start();
            } else {
                this.l2.setScaleX(f);
                this.l2.setScaleY(f);
                this.l2.setAlpha(f2);
                if (this.U7) {
                    ImageView imageView5 = this.l2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            x2(this.m7);
            if (z3) {
                Q(true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Je));
        hashSet.add(Integer.valueOf(lvb.Vf));
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.Tf));
        hashSet.add(Integer.valueOf(lvb.Sf));
        hashSet.add(Integer.valueOf(lvb.Pe));
    }

    @Override
    public final boolean b() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.M4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        xx1 xx1Var = new xx1(this, getContext(), (byte) 3);
        this.T0 = xx1Var;
        xx1Var.setScaleType(ImageView.ScaleType.CENTER);
        xx1 xx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(lvb.Nl), false);
        this.u4 = animatedArrowDrawable;
        xx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        xx1 xx1Var3 = this.T0;
        int i = lvb.i6;
        jwb.R(xx1Var3, lvb.f0(I0(i), 1, -1), null, jwb.M(i), this.K4);
        this.p2.addView(this.T0, j0f.e(44, 44, 85));
        this.T0.setOnClickListener(new rw1(this, (byte) 9));
        this.T0.setContentDescription(ag6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        e97 e97Var;
        bw1 bw1Var;
        if (this.I3 != null && (bw1Var = this.E3) != null && bw1Var.x4 && bw1Var.c() == this.I3.f1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.I3 != null && !z) || uq0.d(this.R, this.F3)) {
            e97Var = this.I3;
        } else if (uh3.y(this.F3)) {
            e97Var = this.b3;
        } else {
            e97Var = null;
        }
        e97 e97Var2 = this.I3;
        if (e97Var2 == null || z) {
            e97Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, e97Var, e97Var2, null);
        if (this.I3 != null && !z) {
            o1();
            J1(this.L3, true, false);
        } else {
            e97 e97Var3 = this.b3;
            if (e97Var3 != null && e97Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                kh7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
            }
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, 0, 0, 0L);
        }
    }

    public final void b2(boolean z, boolean z2) {
        uvc uvcVar;
        if (this.J1 && (uvcVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                oc9 oc9Var = this.i1;
                float f = 1.0f;
                if (oc9Var != null) {
                    uvcVar.c(Math.round(Math.max(1.0f, (oc9Var.w - oc9Var.s) * oc9Var.r)));
                }
                if (z) {
                    pl.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    pl.v1(this.S1.c);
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
                    ofFloat.addUpdateListener(new sw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(j63.h);
                    this.V1.start();
                }
                J2();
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
    public final boolean c() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.W7()) {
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
        hvb hvbVar = this.K4;
        vy1 vy1Var = new vy1(this, context, hvbVar);
        this.F0 = vy1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            vy1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new gx1(this));
        bw1 bw1Var = this.E3;
        if (bw1Var != null && bw1Var.getParentLayout() != null && ((ActionBarLayout) bw1Var.getParentLayout()).b) {
            this.F0.setWindowView(bw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (bw1Var != null) {
            encryptedChat = bw1Var.h;
        } else {
            encryptedChat = null;
        }
        this.F0.setAllowTextEntitiesIntersection(n2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        if ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) {
            i = 285212672;
        } else {
            i = 268435456;
        }
        this.F0.setIncludeFontPadding(false);
        this.F0.setImeOptions(i);
        vy1 vy1Var2 = this.F0;
        int inputType = vy1Var2.getInputType() | 147456;
        this.a = inputType;
        vy1Var2.setInputType(inputType);
        w2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, pl.M(9.0f), 0, pl.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        jwb.X(this.F0, lvb.Le, hvbVar);
        jwb.G(this.F0, lvb.Yc, hvbVar);
        jwb.C(this.F0, lvb.lg, hvbVar);
        vy1 vy1Var3 = this.F0;
        int i4 = lvb.Me;
        jwb.A(vy1Var3, i4, hvbVar);
        jwb.D(this.F0, i4, hvbVar);
        jwb.v(this.F0, lvb.Ne, hvbVar);
        jwb.y(this.F0, lvb.mg, hvbVar);
        vy1 vy1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        tx1 tx1Var = this.n2;
        tx1Var.addView(vy1Var4, 1, d);
        nq9 nq9Var = new nq9(this.R, hvbVar, getContext());
        this.r2 = nq9Var;
        nq9Var.setAllowActions(false);
        this.r2.setMaxHeight(pl.M(150.0f));
        this.r2.setMinHeight(pl.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(pl.M(8.0f), pl.M(9.0f), pl.M(8.0f), pl.M(10.0f));
        this.r2.setOnClickListener(new rw1(this, (byte) 13));
        nq9 nq9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        tx1Var.addView(nq9Var2, 2, j0f.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new wy1(this));
        this.F0.setOnEditorActionListener(new xy1(this, (byte) 0));
        this.F0.addTextChangedListener(new yy1(this));
        this.F0.addTextChangedListener(new zy1(this));
        this.F0.addTextChangedListener(new oi());
        this.F0.setEnabled(this.t6);
        ArrayList arrayList = this.s6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                this.F0.addTextChangedListener((TextWatcher) obj);
            }
            this.s6.clear();
        }
        w2(false);
        if (bw1Var == null || !bw1Var.getFragmentBeginToShow()) {
            z = false;
        }
        F2(z);
        if (bw1Var != null) {
            bw1Var.H4(false, false);
        }
        x2(this.m7);
    }

    public final pc c1() {
        pc pcVar = new pc(getContext());
        Drawable drawable = (Drawable) pcVar.b;
        pcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pl.f3(new oc(pcVar, (byte) 2), 160L);
        return pcVar;
    }

    public final void c2(boolean z) {
        bw1 bw1Var;
        dp3 dp3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (bw1Var = this.E3) != null && !bw1Var.y() && ((dp3Var = this.j1) == null || !dp3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.v6 != z2) {
            if (z2) {
                kh7.s1(this.R).Q1().b();
            }
            this.v6 = z2;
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
            scaleX.scaleY(f3).setInterpolator(j63.h).setDuration(420L).withEndAction(new xw1(this, z2, (byte) 1)).start();
            if (z2) {
                pc pcVar = this.h2;
                Objects.requireNonNull(pcVar);
                imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
                ok5 ok5Var = this.N;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    this.N = null;
                }
                if (kh7.e1().getInt("aihintshown", 0) < 3) {
                    ok5 ok5Var2 = new ok5(getContext(), 3);
                    this.N = ok5Var2;
                    ok5Var2.q(true);
                    this.N.u(ag6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + pl.M(4.0f));
                    addView(this.N, j0f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    ok5 ok5Var3 = this.N;
                    ok5Var3.r0 = new zw1(this, ok5Var2, (byte) 1);
                    ok5Var3.d = 4000L;
                    ok5Var3.w();
                    kh7.e1().edit().putInt("aihintshown", kh7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            ok5 ok5Var4 = this.N;
            if (ok5Var4 != null) {
                ok5Var4.f(true);
                this.N = null;
            }
        }
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.addTextChangedListener(textWatcher);
            return;
        }
        ArrayList arrayList = this.s6;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.s6 = arrayList;
        }
        arrayList.add(textWatcher);
    }

    public final void d0() {
        int i;
        if (this.f1 != null) {
            return;
        }
        tx1 tx1Var = new tx1(this, getContext(), (byte) 3);
        this.f1 = tx1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        tx1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, j0f.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(ag6.M0(2131751555, "Delete"));
        x89 x89Var = this.h1;
        int i2 = lvb.i6;
        fg0 f0 = lvb.f0(I0(i2), 1, -1);
        fwb M = jwb.M(i2);
        hvb hvbVar = this.K4;
        jwb.R(x89Var, f0, null, M, hvbVar);
        this.f1.addView(this.h1, j0f.c(44.0f, 44));
        this.h1.setOnClickListener(new rw1(this, (byte) 18));
        ioc iocVar = new ioc(getContext());
        this.g1 = iocVar;
        iocVar.setVisibility(4);
        ioc iocVar2 = this.g1;
        iocVar2.T = !this.j6;
        iocVar2.setRoundFrames(true);
        this.g1.setDelegate(new gy1(this, (byte) 0));
        this.f1.addView(this.g1, j0f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(pl.M(14.0f));
        view.b = context.getDrawable(2131232815);
        view.a = lvb.b0(pl.M(5.0f), lvb.w0(null, lvb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, j0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        oc9 oc9Var = new oc9(getContext(), hvbVar);
        this.i1 = oc9Var;
        this.f1.addView(oc9Var, j0f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        x2(this.m7);
    }

    public final float d1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.L7.f;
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
        return frameLayout.getHeight() - pl.M(44.0f);
    }

    public final void d2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.N2 && this.K0 != null && getWidth() != 0) {
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                editable = vy1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim()) && this.Q3 == null && !W0()) {
                if (z) {
                    str = "airewritehint_on_";
                } else {
                    str = "airewritehint_off_";
                }
                StringBuilder sb = new StringBuilder(str);
                long j = X7;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        X7 = j;
                    } catch (Exception unused) {
                        j = 1;
                        X7 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences e1 = kh7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    ok5 ok5Var = this.H6;
                    if (ok5Var == null || !ok5Var.W || this.I6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.I6 = z;
                        ok5 ok5Var2 = this.H6;
                        if (ok5Var2 != null) {
                            ok5Var2.f(true);
                            this.H6 = null;
                        }
                        ok5 ok5Var3 = new ok5(getContext(), 3);
                        this.H6 = ok5Var3;
                        ok5Var3.r(13.0f);
                        setHintGlass(ok5Var3);
                        ok5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        ok5Var3.u(pl.U2(ag6.M0(i, null)));
                        addView(ok5Var3, j0f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        v1(ok5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, ok5Var3, (byte) 1));
                        ok5Var3.r0 = new zw1(this, ok5Var3, (byte) 0);
                        ok5Var3.d = 3500L;
                        ok5Var3.w();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dy1 dy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        xx1 xx1Var;
        long j;
        h02 h02Var;
        int i3;
        int i4 = 0;
        if (i == rt7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
            }
        } else if (i == rt7.n4) {
            oz1 oz1Var = this.V0;
            if (oz1Var != null) {
                oz1Var.Q.l1();
            }
            lz1 lz1Var = this.w2;
            if (lz1Var != null) {
                ArrayList arrayList = lz1Var.n;
                while (i4 < arrayList.size()) {
                    ((kr0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                vy1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == rt7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    kh7 s1 = kh7.s1(this.S.a);
                    long j2 = this.F3;
                    long threadMessageId = getThreadMessageId();
                    if (this.d1) {
                        i3 = 7;
                    } else {
                        i3 = 1;
                    }
                    s1.Q4(i3, 0, j2, threadMessageId, null);
                }
                RecordCircle recordCircle = this.C2;
                if (recordCircle != null) {
                    recordCircle.setAmplitude(((Double) objArr[1]).doubleValue());
                }
            }
        } else if (i == rt7.s) {
            vy1 vy1Var2 = this.F0;
            if (vy1Var2 != null && vy1Var2.isFocused()) {
                pl.v1(this.F0);
            }
        } else {
            int i5 = rt7.o2;
            int i6 = rt7.p2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == rt7.n2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        by1 by1Var = this.c1;
                        if (by1Var != null) {
                            if (booleanValue) {
                                h02Var = h02.a;
                            } else {
                                h02Var = h02.b;
                            }
                            by1Var.j(h02Var, true);
                        }
                        if (!this.u3) {
                            this.u3 = true;
                            B2(0, true);
                        } else {
                            RecordCircle recordCircle2 = this.C2;
                            if (recordCircle2 != null) {
                                recordCircle2.J = true;
                            }
                        }
                        f02 f02Var = this.Z0;
                        if (f02Var != null) {
                            f02Var.a(this.X1);
                        }
                        b02 b02Var = this.a2;
                        if (b02Var != null) {
                            b02Var.e = false;
                        }
                    }
                } else if (i == rt7.q2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.l7 = SystemClock.uptimeMillis() + j;
                    pl.f3(new hx1(this, (byte) 6), j + 16);
                } else if (i == rt7.r2) {
                    this.l7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    f02 f02Var2 = this.Z0;
                    if (f02Var2 != null) {
                        f02Var2.a(this.X1);
                    }
                    Q(true);
                    this.u3 = true;
                    B2(0, true);
                } else if (i == rt7.t2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.l7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof emc) {
                            emc emcVar = (emc) obj;
                            this.T3 = emcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = emcVar.r;
                            ioc iocVar = this.g1;
                            if (iocVar != null) {
                                iocVar.setVideoPath(str);
                                this.g1.setKeyframes(arrayList2);
                                this.g1.setVisibility(0);
                                this.g1.setMinProgressDiff(1000.0f / ((float) this.T3.r));
                                X0();
                            }
                            B2(3, true);
                            Q(false);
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
                                long e = nic.h(this.R).e();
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
                                this.S3 = new e97(nic.t0, tL_message, false, true);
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
                                if (z && (xx1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    xx1Var.setAlpha(0.0f);
                                    xx1Var.setScaleX(0.0f);
                                    xx1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                oc9 oc9Var = this.i1;
                                String str2 = this.R3;
                                if (!oc9Var.T) {
                                    oc9Var.r = (float) d;
                                    oc9Var.s = f;
                                    oc9Var.w = f2;
                                    oc9Var.x = false;
                                    oc9Var.h.t(pl.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    oc9Var.f.a(false, false);
                                    bnc bncVar = oc9Var.n;
                                    if (bncVar == null) {
                                        bncVar = new bnc();
                                        oc9Var.n = bncVar;
                                        bncVar.K = new mc9(oc9Var, (byte) 0);
                                    }
                                    bncVar.i0(Uri.fromFile(new File(str2)), "other");
                                    oc9Var.i(false);
                                    oc9Var.L = 0;
                                    oc9Var.M = bArr;
                                    Bitmap bitmap = oc9Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        oc9Var.S0 = null;
                                    }
                                    oc9Var.V0 = null;
                                    oc9Var.W0 = false;
                                    oc9Var.P0 = -1;
                                    oc9Var.I0.a();
                                    oc9Var.H0.a();
                                    oc9Var.invalidate();
                                }
                                Q(false);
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
                                B2(3, !z);
                                if (z && kh7.e1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
                                    D0().t();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        zz1 zz1Var = this.O3;
                        if (zz1Var != null) {
                            zz1Var.w(null, true, 0, 0, 0L);
                        }
                    }
                } else if (i == rt7.v2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == rt7.g2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.z().H(this.S3)) {
                        e97 e97Var = MediaController.z().v0;
                        e97 e97Var2 = this.S3;
                        e97Var2.b0 = e97Var.b0;
                        e97Var2.i0 = e97Var.i0;
                    }
                } else if (i == rt7.B0) {
                    vx1 vx1Var = this.R0;
                    if (vx1Var != null) {
                        vx1Var.invalidate();
                    }
                } else if (i == rt7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !e97.g3(num2.intValue()) && (M0 = kh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) != null && !ne2.N(M0) && !ne2.h0(M0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == rt7.p1) {
                    if (this.S2 != null) {
                        I2();
                    }
                } else if (i == rt7.u2) {
                    this.Q3 = null;
                    this.T3 = null;
                    B2(4, true);
                } else if (i == rt7.U2) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
                    if (longValue2 == this.F3) {
                        if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                            TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                            this.j0 = tL_botMenuButton.text;
                            this.k0 = tL_botMenuButton.url;
                            this.V7 = 3;
                        } else if (!this.e3) {
                            this.V7 = 1;
                        } else {
                            this.V7 = 2;
                        }
                        r2(false);
                    }
                } else if (i == rt7.b3) {
                    y2(true);
                } else if (i == rt7.k5) {
                    if (this.s2 && (dy1Var = this.K0) != null) {
                        dy1Var.setLocked(!nic.h(this.R).p());
                    }
                    p0();
                } else if (i == rt7.T3) {
                    p0();
                }
            } else if (((Integer) objArr[0]).intValue() == this.v3) {
                this.l7 = 0L;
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
                            B2(i7, true);
                            return;
                        }
                        return;
                    }
                    B2(2, true);
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        oc9 oc9Var;
        oz1 oz1Var = this.V0;
        if (oz1Var != null && oz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, pl.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (oc9Var = this.i1) != null && oc9Var.getTrimProgress() > 0.0f) {
            int[] iArr = this.v5;
            getLocationInWindow(iArr);
            float f = iArr[1];
            y0(this, canvas, iArr[0], f, f, 100000.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2 = this.v2;
        tx1 tx1Var = this.o2;
        if (view != view2 && view != tx1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.L7.f;
            canvas.save();
            if (view == tx1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, boolean z2, int i, int i2) {
        if (this.U7) {
            return;
        }
        qv1 qv1Var = this.K3;
        bw1 bw1Var = this.E3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
        } else if (c() && i == 0) {
            rj.I(this.D3, bw1Var.a(), new ox1(this, document, str, obj, a97Var, z), this.K4);
        } else {
            rj.X(this.R, this.F3, 1, new px1(this, document, str, a97Var, z2, i, i2, obj, z));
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
        float P2;
        short s;
        int i6;
        int i7;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float A;
        int i8;
        this.Y5 = false;
        if (this.a2 != null && this.C2 != null && !this.D1 && rc6.e(360928) && this.C2.isShown()) {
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
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - pl.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f17 = recordCircle2.K;
                float f18 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, pl.M(10.0f)) * 1.5f) + pl.M(6.0f);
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
                    int max2 = Math.max(1, Math.round(pl.p * 0.75f));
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
                    int I0 = I0(lvb.Uf) | (-16777216);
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
                        iArr4[i13] = mo2.f(f21, I0, i8);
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
                                iArr6[i16] = Q2(i18);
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
                    s2b s2bVar = this.L5;
                    if (s2bVar == null) {
                        s2bVar = new s2b(2400);
                        this.L5 = s2bVar;
                    }
                    s2bVar.a();
                    this.L5.e(false);
                    s2b s2bVar2 = this.L5;
                    s2bVar2.u = iArr4;
                    s2bVar2.t = true;
                    float f22 = 0.12f;
                    if (lvb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    s2bVar2.v = f;
                    float f23 = width;
                    this.L5.U = 0L;
                    float f24 = -pl.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-pl.M(150.0f))) {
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
                    s2b s2bVar3 = this.L5;
                    s2bVar3.T = 0.0f;
                    s2bVar3.S = 0.0f;
                    float f25 = i10;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = pl.p;
                    this.R5 = f19;
                    boolean z2 = z;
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
                                if (P2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f27) * min) {
                                    i7 = i23;
                                    f15 = f20;
                                    i25 = i31;
                                } else {
                                    float P22 = P2(i32 + 11);
                                    float P23 = P2(i32 + 12);
                                    float P24 = P2(i32 + 14);
                                    float f29 = i27 + f19;
                                    float f30 = P22 - 0.5f;
                                    i6 = i27;
                                    float f31 = max2;
                                    float f32 = (f30 * f31) + f29;
                                    i7 = i23;
                                    float f33 = P23 - 0.5f;
                                    float f34 = (f33 * f31) + i23 + f20;
                                    float f35 = this.R5;
                                    f12 = f18;
                                    f13 = f22;
                                    float i33 = Utilities.i((f32 - f35) / (this.S5 - f35), 1.0f, 0.0f);
                                    float f36 = (0.03f * P24) + (i33 * f13) + 0.04f;
                                    float min2 = (Math.min(f36, 0.09f) * this.M5) + f32;
                                    f14 = f5;
                                    float x = a10.x(f33, 3.0f, f26, f14);
                                    float x2 = a10.x(f30, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        A = T2(min2, f34, x, x2, max3, P2(i32 + 15));
                                        f15 = f20;
                                        f16 = f19;
                                        this.L5.k(min2, f34, cq1.h(P22, 0.2f, 0.38f, min2 - x, x), Math.min(f34, measuredHeight) - (((P24 * 10.0f) + 6.0f) * f26), x, x2, A, f36, O2(iArr8, Q2(i28)));
                                        s2b s2bVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / A;
                                        s2bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f15 = f20;
                                        f16 = f19;
                                        A = wub.A(i33, 0.16f, 0.92f, (P2(i32 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f34, cq1.h(P22, 0.25f, f27, f14 - min2, min2), Math.min(f34, measuredHeight) - (((P24 * 22.0f) + 8.0f) * f26), x, x2, A, f36, O2(iArr8, Q2(i28)));
                                    }
                                    i24 = i29 + 1;
                                    fArr2[i29] = (A * 0.95f) + f36;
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
                                if (P2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f41) {
                                    float P25 = P2(i40 + 6);
                                    float P26 = P2(i40 + 7);
                                    float P27 = P2(i40 + 8);
                                    i = i9;
                                    float f42 = P25 - 0.5f;
                                    int i41 = i24;
                                    float f43 = max2;
                                    float f44 = (f42 * f43) + f40 + i37;
                                    i2 = i34;
                                    float f45 = P26 - 0.5f;
                                    float f46 = (f43 * f45) + f37 + i34;
                                    float f47 = f44 - f38;
                                    float f48 = f46 - f39;
                                    i4 = max2;
                                    float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                                    if (sqrt < pl.M(1.0f)) {
                                        double d = P27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f8 = (float) Math.sin(d);
                                        f9 = cos;
                                    } else {
                                        f8 = f48 / sqrt;
                                        f9 = f47 / sqrt;
                                    }
                                    float P28 = ((P2(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z2) {
                                        f10 = 0.6f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    float f49 = P28 * f10;
                                    float f50 = P27 * 0.05f;
                                    float f51 = f9;
                                    float f52 = f8;
                                    float min4 = (Math.min(f50, 0.09f) * this.M5) + f44;
                                    float x3 = a10.x(f45, 3.0f, f26, f5);
                                    float x4 = a10.x(f42, 2.0f, f26, measuredHeight);
                                    if (z2) {
                                        f7 = max3;
                                        P2 = T2(min4, f46, x3, x4, max3, P2(i40 + 10)) * 1.08f;
                                        f11 = f50;
                                        i5 = i35;
                                        this.L5.k(min4, f46, cq1.h(P25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f46, measuredHeight) - (((P26 * 10.0f) + 6.0f) * f26), x3, x4, P2, f11, O2(iArr8, Q2(i38)));
                                        s2b s2bVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / P2;
                                        s2bVar5.f(Math.max(-abs2, Math.min(abs2, f7)));
                                    } else {
                                        f11 = f50;
                                        i5 = i35;
                                        f7 = max3;
                                        P2 = (P2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f46, cq1.h(P25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f46, measuredHeight) - (((P26 * 22.0f) + 8.0f) * f26), x3, x4, P2, f11, O2(iArr8, Q2(i38)));
                                    }
                                    s2b s2bVar6 = this.L5;
                                    int i42 = s2bVar6.D;
                                    int i43 = ((i42 + s) - 1) % s2bVar6.c;
                                    s2bVar6.x[i43] = f51 * f49;
                                    s2bVar6.y[i43] = f52 * f49;
                                    i3 = i41 + 1;
                                    fArr2[i41] = (P2 * 0.95f) + f11;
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
                    if (z2) {
                        this.L5.U = this.N5;
                    }
                    this.X5 = true;
                    RecordCircle recordCircle3 = this.C2;
                    recordCircle3.P = true;
                    recordCircle3.invalidate();
                    b02 b02Var = this.a2;
                    b02Var.getClass();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!b02Var.c && !b02Var.e) {
                        if (b02Var.f) {
                            f6 = b02Var.a;
                        } else {
                            long j = b02Var.H;
                            if (j < 0) {
                                j = uptimeMillis;
                            }
                            f6 = b02.a(uptimeMillis - j);
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    b02Var.s = pl.T1(0.85f, 1.0f, f6) * pl.M(5.0f);
                    b02Var.n = true;
                    if (b02Var.G) {
                        uptimeMillis -= 240;
                    }
                    b02Var.r = uptimeMillis;
                    b02Var.y = 0.0f;
                    b02Var.x = 0.0f;
                    b02Var.w = 0.0f;
                    b02Var.c = false;
                    b02Var.d.stop();
                    b02Var.g().P(true, 0.0f);
                    b02Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    v2();
                    float f56 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new tw1(this, this.a2, pl.M(3.0f) + pl.M(12.0f), this.C2));
                    ofFloat.addListener(new qx1(this));
                    return ofFloat;
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final void e2() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null && ne2.V(bw1Var.e)) {
            c41.b0(bw1Var).f(kh7.s1(this.R).n4.s1.f(), new ow1(this, (byte) 14)).j();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        bua buaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            buaVar.addView(this.D2, j0f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        buaVar.addView(this.C2, j0f.e(-1, -2, 80));
    }

    public final void f1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        lvc lvcVar = this.r1;
        if (lvcVar != null) {
            lvcVar.i("destroy", true);
            ovc ovcVar = lvcVar.h;
            if (ovcVar != null) {
                pl.D2(ovcVar);
                lvcVar.h = null;
            }
            dvc dvcVar = lvcVar.L;
            if (dvcVar != null) {
                pl.D2(dvcVar);
                lvcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            DictationAsr.e0(dp3Var.n0);
            dp3Var.o();
            jq3 jq3Var = dp3Var.F;
            if (jq3Var != null) {
                jq3Var.a();
            }
            ob2 ob2Var = dp3Var.b0;
            if (ob2Var != null) {
                ob2Var.f = null;
            }
            pl.D2(dp3Var.s);
            pl.D2(dp3Var.w);
            this.j1 = null;
        }
        oc9 oc9Var = this.i1;
        if (oc9Var != null) {
            oc9Var.T = true;
            bnc bncVar = oc9Var.n;
            if (bncVar != null) {
                bncVar.t0(false);
                oc9Var.n.l0();
                oc9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            sw6 d0 = sw6.d0(this.R);
            long j2 = this.F3;
            bw1 bw1Var = this.E3;
            if (bw1Var != null && bw1Var.x4) {
                j = bw1Var.c();
            } else {
                j = 0;
            }
            oc9 oc9Var2 = this.i1;
            if (oc9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = oc9Var2.getAudioLeft();
            }
            float f = audioLeft;
            oc9 oc9Var3 = this.i1;
            if (oc9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = oc9Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        rt7.f(this.R).n(this, rt7.n2);
        rt7.f(this.R).n(this, rt7.q2);
        rt7.f(this.R).n(this, rt7.r2);
        rt7.f(this.R).n(this, rt7.o2);
        rt7.f(this.R).n(this, rt7.Z5);
        rt7.f(this.R).n(this, rt7.p2);
        rt7.f(this.R).n(this, rt7.m2);
        rt7.f(this.R).n(this, rt7.s);
        rt7.f(this.R).n(this, rt7.t2);
        rt7.f(this.R).n(this, rt7.v2);
        rt7.f(this.R).n(this, rt7.g2);
        rt7.f(this.R).n(this, rt7.B0);
        rt7.f(this.R).n(this, rt7.K);
        rt7.f(this.R).n(this, rt7.p1);
        rt7.f(this.R).n(this, rt7.u2);
        rt7.f(this.R).n(this, rt7.U2);
        rt7.f(this.R).n(this, rt7.b3);
        rt7.f(this.R).n(this, rt7.k5);
        rt7.f(this.R).n(this, rt7.T3);
        rt7.e().n(this, rt7.n4);
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.z();
        }
        ow1 ow1Var = this.I0;
        if (ow1Var != null) {
            pl.r(ow1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            pl.e3(new n9(this.D3, (byte) 1));
        }
        bua buaVar = this.b2;
        if (buaVar != null) {
            buaVar.setDelegate(null);
        }
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
    }

    public boolean f2(Runnable runnable) {
        return false;
    }

    public final void g0() {
        if (this.e1 == null && getContext() != null) {
            b6 b6Var = new b6(getContext(), (byte) 5);
            this.e1 = b6Var;
            b6Var.setClipChildren(false);
            this.e1.setVisibility(8);
            this.n2.addView(this.e1, j0f.c(44.0f, -1));
            this.e1.setOnTouchListener(new q8((byte) 28));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, j0f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(pl.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            b02 b02Var = new b02(this, getContext());
            this.a2 = b02Var;
            linearLayout2.addView(b02Var, j0f.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new rw1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            f02 f02Var = new f02(this, getContext());
            this.Z0 = f02Var;
            linearLayout3.addView(f02Var, j0f.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, j0f.e(-1, -1, 16));
        }
    }

    public final void g2() {
        h2(1, 0, true, true);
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

    public fw1 getBotWebViewButton() {
        if (this.l0 == null) {
            fw1 fw1Var = new fw1(getContext());
            this.l0 = fw1Var;
            fw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, j0f.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0;
        }
        return vy1Var.getSelectionStart();
    }

    public CharSequence getDraftMessage() {
        if (this.O2 != null) {
            if (!TextUtils.isEmpty(this.K2)) {
                return this.K2;
            }
            return null;
        } else if (this.F0 != null && K0()) {
            return this.F0.getText();
        } else {
            return null;
        }
    }

    @Override
    public float getEditFieldBottomOffset() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) vy1Var.getLayoutParams()).bottomMargin - pl.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return null;
        }
        return vy1Var.getText();
    }

    public e97 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.p7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public s44 getEmojiView() {
        return this.V0;
    }

    public float getExitTransition() {
        return this.a5;
    }

    @Override
    public CharSequence getFieldText() {
        if (this.F0 != null && K0()) {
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
        f02 f02Var = this.Z0;
        if (f02Var != null && f02Var.a) {
            return f02Var.d;
        }
        return 0L;
    }

    public e97 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return pl.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vy1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(pl.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return 0;
        }
        try {
            return vy1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            ef4.g(e, true);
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

    public qb7 getSendMessageSuggestionParams() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.j7();
        }
        return 0L;
    }

    public wea getSenderSelectView() {
        return this.q0;
    }

    public bua getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((gta) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.getMessagesController().M1(bw1Var.a());
        }
        return kh7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = sw6.d0(nic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.M7.e;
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

    public cdc getTrendingStickersAlert() {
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
            Drawable mutate = getContext().getResources().getDrawable(2131231504).mutate();
            Drawable mutate2 = getContext().getResources().getDrawable(2131231505).mutate();
            int i = lvb.Nl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hvb hvbVar = this.K4;
            jwb.x(this, mutate, i, hvbVar, mode);
            jwb.x(this, mutate2, lvb.ag, hvbVar, mode);
            qo2 qo2Var = new qo2(mutate, mutate2);
            ey1 ey1Var = new ey1(this, getContext());
            this.y2 = ey1Var;
            ey1Var.setImageDrawable(qo2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(ag6.M0(2131745520, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            ey1 ey1Var2 = this.y2;
            int i2 = lvb.i6;
            jwb.R(ey1Var2, lvb.f0(I0(i2), 1, -1), null, jwb.M(i2), hvbVar);
            this.n2.addView(this.y2, 2, j0f.e(44, 44, 85));
            this.y2.setOnClickListener(new rw1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h1() {
        this.Y2 = true;
        lvc lvcVar = this.r1;
        if (lvcVar != null) {
            lvcVar.i("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        hx1 hx1Var = new hx1(this, (byte) 9);
        this.j7 = hx1Var;
        pl.f3(hx1Var, 500L);
    }

    public final void h2(int i, int i2, boolean z, boolean z2) {
        byte b;
        boolean z3;
        boolean z4;
        int i3;
        ViewGroup viewGroup;
        int i4;
        float f;
        if (i != 2) {
            co coVar = this.z4;
            fy1 fy1Var = this.M4;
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
                    lz1 lz1Var = this.w2;
                    if (lz1Var != null && lz1Var.getVisibility() != 8) {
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
                    oz1 oz1Var = this.V0;
                    if (oz1Var != null && oz1Var.getVisibility() != 8) {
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
                    kh7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = kh7.d1().getInt("kbd_height_land3", pl.M(f));
                    this.n3 = i5;
                }
                Point point = pl.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                bw1 bw1Var = this.E3;
                if (bw1Var != null && bw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) bw1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                lz1 lz1Var2 = this.w2;
                if (lz1Var2 != null) {
                    lz1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.J7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!pl.E) {
                    pl.v1(this.F0);
                }
                bua buaVar = this.b2;
                if (buaVar != null) {
                    this.p3 = i5;
                    buaVar.requestLayout();
                    N1(true, true);
                    r2(true);
                    k1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        hx1 hx1Var = new hx1(this, (byte) 0);
                        if (this.w) {
                            this.x = hx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.J7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, hx1Var, (byte) 12));
                            pl.f3(fy1Var, 50L);
                            coVar.d();
                        }
                        requestLayout();
                    }
                }
                zad zadVar = this.J7;
                if (zadVar != null) {
                    ((cbd) zadVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                oz1 oz1Var2 = this.V0;
                if (oz1Var2 != null) {
                    if (i == 2 && !pl.D && !pl.E) {
                        this.v4 = false;
                        zz1 zz1Var = this.O3;
                        if (zz1Var != null) {
                            zz1Var.n(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        oz1Var2.setShowing(false);
                        ix1 ix1Var = new ix1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            zad zadVar2 = this.J7;
                            oz1 oz1Var3 = this.V0;
                            if (zadVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(oz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(oz1Var3, property, oz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            coVar.d();
                            this.W0.addListener(new v5(this, ix1Var, (byte) 13));
                        } else {
                            z3 = false;
                            this.x = ix1Var;
                        }
                        pl.f3(fy1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        zz1 zz1Var2 = this.O3;
                        if (zz1Var2 != null) {
                            zz1Var2.n(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    }
                    this.X0 = z5;
                }
                lz1 lz1Var3 = this.w2;
                if (lz1Var3 != null && lz1Var3.getVisibility() == 0) {
                    if (i != 2 || pl.D || pl.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            zad zadVar3 = this.J7;
                            lz1 lz1Var4 = this.w2;
                            if (zadVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(lz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(lz1Var4, property, lz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new tz1(this, i, b));
                            coVar.d();
                            pl.f3(fy1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    kh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                zad zadVar4 = this.J7;
                if (zadVar4 != null) {
                    ((cbd) zadVar4).i(z2);
                }
            }
            if (this.m4 || this.n4) {
                Q(true);
            }
            if (this.o4 && i != 1) {
                z4 = false;
                Z1(false, false, false, true);
            } else {
                z4 = false;
            }
            w2(z4);
            I();
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        sw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        oz1 oz1Var = this.V0;
        if (oz1Var != null && document != null) {
            boolean isEmpty = oz1Var.j1.isEmpty();
            oz1Var.X();
            if (isEmpty) {
                oz1Var.Y(false);
            }
        }
    }

    public final void i0() {
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new pc0((hvb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(pl.M(28.0f));
            paint.setStrokeWidth(pl.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(ag6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new rw1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, j0f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        vy1 vy1Var;
        this.Y2 = false;
        if (kh7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pl.f3(new hx1(this, (byte) 3), jArr[i]);
            }
        }
        hx1 hx1Var = this.j7;
        if (hx1Var != null) {
            pl.r(hx1Var);
            this.j7 = null;
        }
        if (!J0() || !z()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    zz1Var.W0();
                }
                if (this.G2 == 0 && (vy1Var = this.F0) != null) {
                    vy1Var.requestFocus();
                }
                pl.G3(this.F0);
                if (!pl.D && !this.o3 && !pl.E) {
                    this.Z3 = true;
                    fy1 fy1Var = this.g4;
                    pl.r(fy1Var);
                    pl.f3(fy1Var, 100L);
                }
            }
        }
    }

    public final void i2() {
        zz1 zz1Var = this.O3;
        if ((zz1Var == null || !zz1Var.i()) && uh3.y(this.F3)) {
            TLRPC.Chat M0 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            c41 b0 = c41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (ne2.p(M0)) {
                sb.append(ag6.M0(2131745279, null));
            }
            if (ne2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745276, null));
            }
            if (ne2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745277, null));
            }
            if (ne2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745280, null));
            }
            if (ne2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745281, null));
            }
            if (ne2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745275, null));
            }
            if (ne2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745278, null));
            }
            if (ne2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.M0(2131745282, null));
            }
            b0.G(2131624115, 3, ag6.a0("SendPlainTextRestrictionHint", null, 2131745264, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        oz1 oz1Var = this.V0;
        int i = oz1Var.d1;
        sw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = oz1Var.k1.isEmpty();
        oz1Var.k1 = sw6.d0(i).j0(0, true);
        k44 k44Var = oz1Var.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        if (isEmpty) {
            oz1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.W6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.U6) {
            this.V6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.U6 = false;
    }

    public final boolean j1(android.view.View r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.j1(android.view.View):boolean");
    }

    public final void j2(boolean z) {
        boolean z2;
        float f;
        float f2;
        long j;
        bw1 bw1Var;
        dp3 dp3Var = this.j1;
        boolean z3 = true;
        if (dp3Var != null && dp3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (bw1Var = this.E3) != null && !bw1Var.y() && this.O2 == null)) {
            kh7.s1(this.R);
            boolean z4 = e21.a;
        } else {
            z3 = false;
        }
        if (this.w6 == z3) {
            return;
        }
        this.w6 = z3;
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(j63.h);
        if (!z2 && !this.x6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new xw1(this, z3, (byte) 2)).start();
    }

    public final void k(boolean z) {
        bw1 bw1Var;
        if (this.B6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.B6, true);
            this.B6 = -1;
        }
        fy1 fy1Var = this.E6;
        if (fy1Var != null) {
            pl.r(fy1Var);
            this.E6 = null;
        }
        this.C6 = false;
        lc lcVar = this.z6;
        if (lcVar != null) {
            lcVar.e(false);
        }
        m();
        if (z && (bw1Var = this.E3) != null) {
            c41.b0(bw1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        int height = this.b2.getHeight();
        if (!this.o3) {
            height -= this.p3;
        }
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            zz1Var.C1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pl.M(72.0f);
            boolean z = this.W3;
            dn0 dn0Var = this.M7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        dn0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    dn0Var.a(true, false);
                }
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || kh7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ok5 ok5Var = new ok5(getContext(), 3);
        this.O = ok5Var;
        ok5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(ag6.a0(null, null, 2131744016, tr4.i(this.R, this.F3)));
        this.O.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, j0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ok5 ok5Var2 = this.O;
        ok5Var2.r0 = new hx1(this, (byte) 2);
        ok5Var2.d = 8000L;
        ok5Var2.w();
        kh7.e1().edit().putInt("channelsuggesthint2", kh7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final long l() {
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            return bw1Var.a();
        }
        return this.F3;
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.h7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final void l1() {
        long j;
        kh7.e1().edit().putInt("aihintshown", 3).apply();
        kh7.s1(this.R).Q1().b();
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            j = bw1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.j1(this.t2);
                b1Var.b2 = new lx1(this, (byte) 1);
                mx1 mx1Var = new mx1(this, j, (byte) 0);
                b1Var.c2 = j;
                b1Var.f2 = mx1Var;
                b1Var.show();
                return;
            }
            return;
        }
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return;
        }
        m1(vy1Var.getText(), new lx1(this, (byte) 2));
    }

    public final void l2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            tx1 tx1Var = this.f1;
            if ((tx1Var == null || tx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !T0()) {
                n1();
                hx1 hx1Var = this.W;
                if (hx1Var != null) {
                    pl.r(hx1Var);
                }
                hx1 hx1Var2 = new hx1(this, (byte) 18);
                this.W = hx1Var2;
                pl.f3(hx1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.M7.a(true, z);
                if (z3) {
                    vy1 vy1Var = this.F0;
                    if (vy1Var != null) {
                        vy1Var.requestFocus();
                    }
                    n1();
                    return;
                }
                return;
            }
            return;
        }
        tx1 tx1Var2 = this.f1;
        if ((tx1Var2 == null || tx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            n1();
        }
    }

    public final void m() {
        lc lcVar = this.z6;
        if (lcVar != null && lcVar.d) {
            lcVar.d = false;
            lcVar.d();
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

    public final void m1(CharSequence charSequence, fkc fkcVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            j = bw1Var.a();
        } else {
            j = this.F3;
        }
        boolean z2 = false;
        if (nc.b(this.R, l()) != null) {
            z = true;
        } else {
            z = false;
        }
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new nx1(this, z, (byte) 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new hx1(this, (byte) 23);
        b1Var.a2 = new y0(this, fkcVar, (byte) 29);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.i1(j, z2, new mx1(this, j, (byte) 1));
        b1Var.show();
    }

    public final void m2() {
        AnimatorSet animatorSet = new AnimatorSet();
        try {
            performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "lockAnimatedTranslation", this.Y4);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(350L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "snapAnimationProgress", 1.0f);
        ofFloat2.setInterpolator(j63.h);
        ofFloat2.setDuration(250L);
        boolean z = tla.a;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        N2();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new sw1(this, (byte) 6));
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
            B2(2, true);
            this.D1 = false;
            pl.f3(new hx1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public void n1() {
        if ((!J0() || !z()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                zz1Var.W0();
            }
            vy1 vy1Var = this.F0;
            if (vy1Var != null && !pl.G3(vy1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final boolean n2() {
        TLRPC.EncryptedChat encryptedChat;
        bw1 bw1Var = this.E3;
        if (bw1Var != null) {
            encryptedChat = bw1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && pl.X0(encryptedChat.layer) < 101) {
            return false;
        }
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof c02) && SystemClock.uptimeMillis() > this.H1) {
            c02 c02Var = (c02) getSendButtonInternal();
            c02Var.q0.e(true, 0.0f);
            c02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.Y7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(pl.T1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(pl.T1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(pl.T1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        vy1 vy1Var;
        j0();
        dp3 dp3Var = this.j1;
        boolean z = true;
        if (dp3Var != null && dp3Var.p0 && dp3Var.r == 1) {
            dp3Var.w();
        }
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.length() > 0) {
            sx1 sx1Var = this.N4;
            sx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = sx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            if (this.B0) {
                f = 0.5f;
            }
            sx1 sx1Var2 = this.P4;
            sx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = sx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.v2();
        }
        if (!this.u3 || (vy1Var = this.F0) == null || vy1Var.length() <= 0) {
            z = false;
        }
        this.Y6 = z;
        try {
            n0();
            this.Y6 = false;
            vx1 vx1Var = this.R0;
            if (vx1Var != null) {
                vx1Var.invalidate();
            }
        } catch (Throwable th) {
            this.Y6 = false;
            throw th;
        }
    }

    public final void o1() {
        int i;
        if (!J0() || !z()) {
            bw1 bw1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(bw1Var)) {
                if (!pl.D && !pl.E && ((bw1Var == null || !bw1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                h2(i, 0, true, true);
                zz1 zz1Var = this.O3;
                if (zz1Var != null) {
                    zz1Var.W0();
                }
                vy1 vy1Var = this.F0;
                if (vy1Var != null) {
                    vy1Var.requestFocus();
                }
                pl.G3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!pl.D && !this.o3 && !pl.E) {
                    if (bw1Var == null || !bw1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        oz1 oz1Var = this.V0;
                        if (oz1Var != null) {
                            oz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        fy1 fy1Var = this.g4;
                        pl.r(fy1Var);
                        pl.f3(fy1Var, 100L);
                    }
                }
            }
        }
    }

    public final void o2() {
        boolean z;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            if (nc.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            lc lcVar = this.z6;
            if (lcVar == null) {
                if (z) {
                    lcVar = new lc(dy1Var);
                    this.z6 = lcVar;
                    dy1Var.h0 = lcVar;
                    dy1Var.j0 = this;
                } else {
                    return;
                }
            }
            if (lcVar.b != z) {
                lcVar.b = z;
                lcVar.d();
            }
            if (z) {
                B0();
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
        ky1 ky1Var = this.r0;
        if (ky1Var != null) {
            ky1Var.e = false;
            ky1Var.dismiss();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w0(canvas, true);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View Y;
        if (this.u3) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0 && (Y = pl.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sy1 sy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.z7 != -1 && (sy1Var = this.n0) != null) {
            g96 g96Var = (g96) sy1Var.c.getLayoutManager();
            if (g96Var != null) {
                g96Var.g1(this.z7, this.A7);
            }
            this.z7 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        tx1 tx1Var = this.o2;
        int measuredHeight = tx1Var.getMeasuredHeight();
        cq0 cq0Var = this.m0;
        ImageView imageView2 = this.S0;
        vx1 vx1Var = this.R0;
        if (cq0Var != null && cq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams();
            int M = pl.M(10.0f);
            cq0 cq0Var2 = this.m0;
            if (cq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = cq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = pl.M(10.0f);
                cq0 cq0Var3 = this.m0;
                if (cq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = cq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) vy1Var.getLayoutParams();
                int M3 = pl.M(57.0f);
                cq0 cq0Var4 = this.m0;
                if (cq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = cq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            nq9 nq9Var = this.r2;
            if (nq9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) nq9Var.getLayoutParams();
                int M4 = pl.M(57.0f);
                cq0 cq0Var5 = this.m0;
                if (cq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = cq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            wea weaVar = this.q0;
            if (weaVar != null && weaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = pl.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pl.M(7.0f) + i3;
                }
                vy1 vy1Var2 = this.F0;
                if (vy1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i3;
                }
                nq9 nq9Var2 = this.r2;
                if (nq9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) nq9Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) vx1Var.getLayoutParams()).leftMargin = pl.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pl.M(3.0f);
                }
                vy1 vy1Var3 = this.F0;
                if (vy1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) vy1Var3.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
                nq9 nq9Var3 = this.r2;
                if (nq9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) nq9Var3.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
            }
        }
        s2();
        super.onMeasure(i, i2);
        fw1 fw1Var = this.l0;
        if (fw1Var != null) {
            cq0 cq0Var6 = this.m0;
            if (cq0Var6 != null) {
                fw1Var.setMeasuredButtonWidth(cq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - pl.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && tx1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + tx1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(j63.h).setDuration(420L).start();
            }
            ok5 ok5Var = this.N;
            if (ok5Var != null) {
                ok5Var.setTranslationY((ok5Var.getTranslationY() + tx1Var.getMeasuredHeight()) - measuredHeight);
                xq8.t(this.N.animate().translationY(0.0f), j63.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Y1(0, false);
            this.V0.r(false);
            Z1(false, false, false, true);
        }
        ioc iocVar = this.g1;
        if (iocVar != null) {
            ArrayList arrayList = iocVar.w;
            if (iocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            foc focVar = iocVar.x;
            if (focVar != null) {
                focVar.cancel(true);
                iocVar.x = null;
            }
            iocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        x89 x89Var;
        x89 x89Var2;
        x89 x89Var3 = this.h1;
        if (x89Var3 != null && x89Var3.getAnimatedDrawable() == this.D5) {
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
                float M = pl.M(12.0f);
                this.h1.setPivotX(x89Var.getWidth() / 2.0f);
                this.h1.setPivotY((x89Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + pl.M(3.0f);
                    oc9 oc9Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    s2b s2bVar = oc9Var.I0;
                    s2bVar.S = sin;
                    s2bVar.T = cos;
                    oc9Var.invalidate();
                }
            }
        }
    }

    public final void p0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            dp3 dp3Var = this.j1;
            if (dp3Var == null || !dp3Var.q()) {
                if (this.A0 && !this.U7 && cre.a(getContext())) {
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

    public final void p1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.p1():void");
    }

    public final void p2() {
        float f;
        xx1 xx1Var = this.g2;
        if (xx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.D7;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            f = dy1Var.getAlpha() * (-a10.d(56.0f, dy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        xx1Var.setTranslationX(f2 + f);
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.W6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W6 = null;
        }
        this.U6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.V6 = f;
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
        float f2 = this.V6;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.W6 = ofFloat;
        ofFloat.addUpdateListener(new sw1(this, (byte) 8));
        this.W6.setDuration(220L);
        this.W6.setInterpolator(j63.g);
        this.W6.start();
    }

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        bw1 bw1Var;
        if (this.F0 != null && (bw1Var = this.E3) != null) {
            kh7.s1(this.R);
            boolean z = e21.a;
            nn9 nn9Var = new nn9(str);
            nn9Var.h = charSequence;
            nn9Var.n = charSequence2;
            nn9Var.setResourceProvider(this.K4);
            nn9Var.K = bw1Var;
            nn9Var.s = bw1Var.U;
            nn9Var.w = bw1Var.a0;
            nn9Var.M = new ow1(this, (byte) 18);
            nn9Var.L = new ow1(this, (byte) 19);
            bw1Var.presentFragment(nn9Var);
        }
    }

    public final void q2() {
        float f;
        int i;
        p2();
        zvb zvbVar = this.e2;
        if (zvbVar != null) {
            zvbVar.setTranslationX(this.E + this.y + this.D7);
            if (SystemClock.uptimeMillis() < this.C7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            zvbVar.setAlpha(f);
            if (zvbVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            zvbVar.setVisibility(i);
            xx1 xx1Var = this.g2;
            if (xx1Var != null && this.l6) {
                xx1Var.setAlpha(this.k2 * this.G);
            }
        }
        ey1 ey1Var = this.y2;
        if (ey1Var != null) {
            ey1Var.setTranslationX(ey1Var.a);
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
        u89 u89Var;
        boolean z3 = true;
        if (!this.d1 && this.i1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a6 = z2;
        boolean z4 = this.J1;
        sc scVar = this.W1;
        if (z4 == z2) {
            if (z2) {
                if (this.S1 != null) {
                    b2(false, false);
                    U1(z);
                    pl.r(scVar);
                    pl.f3(scVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = pl.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = pl.M(6.0f);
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
        layoutParams.leftMargin = pl.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = pl.M(f2);
        this.i1.setLayoutParams(layoutParams);
        ioc iocVar = this.g1;
        if (iocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) iocVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = pl.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = pl.M(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        x89 x89Var = this.h1;
        if (x89Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) x89Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    u89 u89Var2 = new u89(2131623977, pl.M(28.0f), pl.M(28.0f), false, null);
                    this.D5 = u89Var2;
                    u89Var2.F(true);
                }
                u89Var = this.D5;
            } else {
                u89Var = this.E5;
            }
            if (u89Var != null && this.h1.getAnimatedDrawable() != u89Var) {
                this.h1.setAnimation(u89Var);
                if (u89Var == this.D5) {
                    z3 = false;
                }
                u89Var.p0 = z3;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = pl.M(44.0f);
        }
        layoutParams4.height = M;
        this.f1.setLayoutParams(layoutParams4);
        tx1 tx1Var = this.f1;
        if (z2) {
            i3 = pl.M(44.0f);
        } else {
            i3 = 0;
        }
        tx1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new hy1(this));
            if (this.S1 == null) {
                uvc uvcVar = new uvc(getContext(), this.K4, new iy1(this));
                this.S1 = uvcVar;
                this.f1.addView(uvcVar, j0f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            b2(false, false);
            U1(z);
            pl.r(scVar);
            pl.f3(scVar, 700L);
            return;
        }
        U1(false);
        this.i1.setNewStyleDelegate(null);
        uvc uvcVar2 = this.S1;
        if (uvcVar2 != null) {
            this.f1.removeView(uvcVar2);
            this.S1 = null;
        }
    }

    public final boolean r0() {
        dp3 dp3Var;
        vy1 vy1Var;
        if (!this.d7) {
            if (this.l1 && (dp3Var = this.j1) != null && dp3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (vy1Var = this.F0) != null && vy1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1() {
        ow1 ow1Var = new ow1(this, (byte) 3);
        if (!j7f.b(this.R, this.F3) && !kh7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            rj.n(this.E3, kh7.s1(this.R).X1(Long.valueOf(this.F3)), new kk1(this, ow1Var, (byte) 24), new ow1(this, (byte) 4));
            return;
        }
        ow1Var.run();
    }

    public final void r2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.r2(boolean):void");
    }

    public final void s(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.B0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = S2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pl.T1(0.55f, 1.0f, a10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - j63.h.getInterpolation(i)) * (-20.0f));
    }

    public final void s0() {
        float f;
        ob2 F0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.S7);
                    F0.getLocationInWindow(this.T7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + iArr2[1]) - pl.M(8.0f)) - pl.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.R7) >= 0.5f && (f != 0.0f || this.R7 == 0.0f)) {
                        return;
                    }
                    this.R7 = f;
                    this.D2.setTranslationY(this.c6 + this.d6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.R7) >= 0.5f) {
            }
            this.R7 = f;
            this.D2.setTranslationY(this.c6 + this.d6 + f);
        }
    }

    public final boolean s1() {
        if (this.W0 != null) {
            return true;
        }
        return false;
    }

    public final void s2() {
        int d;
        g96 g96Var;
        int K0;
        View m;
        float f;
        sy1 sy1Var = this.n0;
        if (sy1Var != null) {
            int childCount = sy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            bua buaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (buaVar.getMeasuredHeight() - i) - pl.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = a10.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = a10.d(162.8f, buaVar.getMeasuredHeight(), 0);
            } else {
                d = a10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, buaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.z7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (g96Var = (g96) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = g96Var.m(K0)) != null) {
                    this.z7 = K0;
                    this.A7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, pl.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(lm6 lm6Var) {
        H1(lm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        xx1 xx1Var = this.m2;
        if (xx1Var != null) {
            xx1Var.setTranslationX(f);
        }
    }

    public void setButtons(e97 e97Var) {
        J1(e97Var, true, true);
    }

    public void setCaption(String str) {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        oz1 oz1Var = this.V0;
        if (oz1Var != null) {
            oz1Var.setChatInfo(chatFull);
        }
        d02 d02Var = this.G0;
        if (d02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            d02Var.b = z;
            d02Var.invalidate();
        }
        if (ne2.i0(chatFull)) {
            return;
        }
        setSlowModeTimer(chatFull.slowmode_next_send_date);
    }

    public void setComposeShadowAlpha(float f) {
        this.n6 = f;
        invalidate();
    }

    public void setCustomWindowView(View view) {
        this.u6 = view;
        this.F0.setWindowView(view);
    }

    public void setDelegate(zz1 zz1Var) {
        this.O3 = zz1Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        w2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new rw1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(ag6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
            this.d0 = kh7.s1(this.S.a).t1();
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                textPaint = vy1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(pl.M(18.0f));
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
            F1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            zvb zvbVar = this.e2;
            if (zvbVar != null) {
                zvbVar.setVisibility(8);
            }
            xx1 xx1Var = this.g2;
            if (xx1Var != null) {
                this.k2 = 0.0f;
                xx1Var.setAlpha(0.0f);
                xx1Var.setScaleX(0.5f);
                xx1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            ey1 ey1Var = this.y2;
            if (ey1Var != null) {
                ey1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.p7 = j;
        dy1 dy1Var = this.K0;
        if (dy1Var != null) {
            dy1Var.setEffect(j);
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
                    pl.f3(ow1Var, 600L);
                    return;
                }
                return;
            }
            vy1 vy1Var = this.F0;
            if (vy1Var != null && vy1Var.isFocused()) {
                if (!this.o3 || this.Y2) {
                    this.F0.clearFocus();
                }
            }
        }
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        P1(charSequence, false);
    }

    public void setInAppInsetsController(zad zadVar) {
        this.J7 = zadVar;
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
            onLongClickListener = new kx1(this, (byte) 0);
        }
        this.K0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        V1(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(TL_iv.RichMessage richMessage) {
        if (this.r2 == null) {
            return;
        }
        kh7.s1(this.R);
        boolean z = e21.a;
        this.t2 = richMessage;
        D2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            f02 f02Var = this.Z0;
            if (f02Var != null) {
                f02Var.setExternalFrameClock(z);
            }
            b02 b02Var = this.a2;
            if (b02Var != null) {
                b02Var.f = z;
                System.currentTimeMillis();
                b02Var.h = -1L;
                b02Var.invalidate();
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
        vy1 vy1Var = this.F0;
        if (vy1Var == null) {
            return;
        }
        vy1Var.setSelection(i, vy1Var.length());
    }

    public void setSideButtonsForAttach(w02 w02Var) {
        zvb zvbVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        w02 w02Var2 = this.K7;
        if (w02Var2 != w02Var) {
            if (w02Var2 != null) {
                w02Var2.e(0, false, true);
            }
            this.K7 = w02Var;
            xx1 xx1Var = this.g2;
            if (xx1Var != null && (zvbVar = this.e2) != null && zvbVar.getVisibility() != 0) {
                if (w02Var != null && R0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (w02Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (w02Var != null) {
                    if (z && !L2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    w02Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = xx1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(j63.h).setDuration(320L);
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
        I2();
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
        this.t6 = z;
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(nw6 nw6Var) {
        TL_stories.StoryItem storyItem;
        File file;
        String str;
        if (nw6Var != null) {
            boolean z = nw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            zz1 zz1Var = this.O3;
            if (zz1Var != null) {
                storyItem = zz1Var.E0();
            } else {
                storyItem = null;
            }
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            e97 e97Var = this.I3;
            e97 threadMessage = getThreadMessage();
            vba vbaVar = null;
            int i2 = this.v3;
            bw1 bw1Var = this.E3;
            if (bw1Var != null) {
                vbaVar = bw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            qb7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            vq3 vq3Var = z2.N1;
            if (z2.I1) {
                s30 s30Var = z2.G1;
                if (s30Var != null && s30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = nw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = e97Var;
                    z2.s1 = threadMessage;
                    z2.t1 = storyItem;
                    z2.u1 = vbaVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    rt7.f(z2.i1).k(rt7.q2, new Object[0]);
                    rt7.f(z2.i1).k(rt7.t2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(nw6Var.h), Float.valueOf(nw6Var.i));
                    return;
                } else if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            vq3Var.a(z2.M1);
            vq3Var.b(new pr6(z2, i2, nw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, e97Var, storyItem));
        }
    }

    public final void t(iea ieaVar) {
        zz1 zz1Var = this.O3;
        if (zz1Var != null) {
            ieaVar.H = zz1Var.E0();
            ieaVar.J = this.O3.J();
        }
    }

    public final boolean t0() {
        if (DictationAsr.M() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!dbf.a() || !kh7.e1().getBoolean("design_voice_live_field", true)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean t1() {
        return true;
    }

    public final void t2(boolean z) {
        if (this.V7 != 1 && this.F3 > 0) {
            X();
        }
        cq0 cq0Var = this.m0;
        if (cq0Var != null) {
            cq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(float f) {
        oc9 oc9Var;
        int i;
        this.U1 = f;
        oc9 oc9Var2 = this.i1;
        int i2 = 0;
        if (oc9Var2 != null) {
            oc9Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float T1 = pl.T1(1.0f, 0.94f, f);
            this.i1.setPivotX(pl.M(17.0f));
            this.i1.setPivotY(oc9Var.getHeight() / 2.0f);
            this.i1.setScaleX(T1);
            this.i1.setScaleY(T1);
            this.i1.setTranslationX((-pl.M(20.0f)) * f);
            oc9 oc9Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            oc9Var3.setVisibility(i);
        }
        uvc uvcVar = this.S1;
        if (uvcVar != null) {
            uvcVar.setModeProgress(f);
            uvc uvcVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            uvcVar2.setVisibility(i2);
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, e97 e97Var, e97 e97Var2, dr1 dr1Var) {
        bw1 bw1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && e97Var2 != null && ((bw1Var = this.E3) == null || bw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) nob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            vba vbaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                pl.g(tL_inlineButtonTypeCopy.copy_text);
                c41.b0(bw1Var).i(ag6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    iea b = iea.b(tL_keyboardButton.text, this.F3, e97Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (bw1Var != null) {
                        vbaVar = bw1Var.X6();
                    }
                    b.K = vbaVar;
                    b.O = this.p7;
                    this.p7 = 0L;
                    this.K0.setEffect(0L);
                    kea.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (l11.A(tL_inlineButtonTypeUrl.url)) {
                    l11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, dr1Var);
                    return true;
                }
                rj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, dr1Var, null, this.K4);
                return true;
            } else if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                bw1Var.Tb(2, e97Var2);
                return true;
            } else if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) nob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                bw1Var.ma();
                e51 e51Var = bw1Var.Y1;
                if (e51Var != null) {
                    e51Var.b2 = false;
                    e51Var.B2.setVisibility(8);
                    e51Var.f1(false, bool);
                    return false;
                }
            } else if (nob.b(keyboardButtonProto)) {
                TLRPC.Message message = e97Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                mz1 mz1Var = new mz1(this, e97Var2, j2, keyboardButtonProto, e97Var, kh7.s1(this.R).X1(Long.valueOf(j)));
                if (!j7f.b(this.R, j2) && !kh7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                    rj.n(bw1Var, kh7.s1(this.R).X1(Long.valueOf(this.F3)), new kg2(this, mz1Var, j2, (byte) 16), null);
                    return true;
                }
                mz1Var.run();
                return true;
            } else if (nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = ag6.M0(2131745095, "ShareYouLocationTitle");
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131745097, "ShareYouLocationInfo");
                alertDialog$Builder.j(ag6.M0(2131747505, "OK"), new qe(this, e97Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                bw1Var.showDialog(qdVar);
                return true;
            } else if (!nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!bw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = e97Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = kh7.s1(this.S.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + bjc.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = tg4.j(1, "onlySelect", "dialogsType", true);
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
                            rl3 rl3Var = new rl3(j5);
                            rl3Var.E2 = new qe(this, e97Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            bw1Var.presentFragment(rl3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (kh7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        bw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && e97Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().h();
                            } else {
                                X1 = kh7.s1(this.R).X1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                p23.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new jv0(this, e97Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            qw1 qw1Var = new qw1(this, e97Var2, tL_buttonTypeRequestPeer);
                            cn7 cn7Var = cn7.l2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || cn7.l2 != null) {
                                return false;
                            }
                            cn7 cn7Var2 = new cn7(Q, i, bool2, bool3, qw1Var);
                            cn7Var2.show();
                            cn7.l2 = cn7Var2;
                            return false;
                        } else {
                            Bundle j6 = tg4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = e97Var2.k;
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
                                ef4.g(e, true);
                            }
                            rl3 rl3Var2 = new rl3(j6);
                            rl3Var2.E2 = new qw1(this, e97Var2, tL_buttonTypeRequestPeer);
                            bw1Var.presentFragment(rl3Var2);
                            return false;
                        }
                    } else {
                        ef4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                kea.B(this.R).m0(true, e97Var2, keyboardButtonProto, null, null, bw1Var);
                return true;
            }
        }
        return false;
    }

    public final boolean u1() {
        if (this.l7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.l7) {
            return true;
        }
        this.l7 = 0L;
        return false;
    }

    public final void u2() {
        boolean z;
        vy1 vy1Var = this.F0;
        boolean z2 = false;
        if (vy1Var != null && vy1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        c2(z);
        vy1 vy1Var2 = this.F0;
        if (vy1Var2 != null && vy1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        j2(z2);
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        hvb hvbVar = this.K4;
        try {
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                jwb.l(vy1Var, 34, lvb.Me, hvbVar);
                jwb.v(this.F0, lvb.Ne, hvbVar);
                jwb.y(this.F0, lvb.mg, hvbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(lvb.Sf));
            }
            d02 d02Var = this.G0;
            if (d02Var != null) {
                ((gta) d02Var.c).setTextColor(I0(lvb.Nl));
                d02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(lvb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null && this.L0 != 0 && dy1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Y0()) {
                    i2 = lvb.Nl;
                } else {
                    i2 = lvb.Pe;
                }
                int I0 = I0(i2);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    lvb.F1(dy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        L();
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            dp3Var.P();
        }
        C2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        b02 b02Var = this.a2;
        if (b02Var != null) {
            b02Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        f02 f02Var = this.Z0;
        if (f02Var != null && (textPaint = f02Var.G) != null) {
            textPaint.setColor(f02Var.J.I0(lvb.G6));
        }
        ioc iocVar = this.g1;
        if (iocVar != null) {
            iocVar.e.setColor(lvb.w0(null, lvb.a7, false));
            iocVar.M = 0;
            goc gocVar = iocVar.Q;
            if (gocVar != null) {
                gocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(lvb.p7));
            } else {
                numberTextView.setTextColor(I0(lvb.y6));
            }
        }
        I0(lvb.Tf);
        sy1 sy1Var = this.n0;
        if (sy1Var != null) {
            sy1Var.d.setColor(lvb.w0(null, lvb.zj, false));
            hm0 hm0Var = sy1Var.r;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            sy1Var.invalidate();
        }
        lz1 lz1Var = this.w2;
        if (lz1Var != null) {
            lz1Var.c();
        }
        if (this.b1) {
            i = I0(lvb.Nl);
        } else {
            i = -1;
        }
        by1 by1Var = this.c1;
        if (by1Var != null && (!this.v7 || i != this.t7)) {
            this.v7 = true;
            this.t7 = i;
            by1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int I02 = I0(lvb.i6);
        if (!this.w7 || I02 != this.u7) {
            this.w7 = true;
            this.u7 = I02;
            vx1 vx1Var = this.R0;
            if (vx1Var != null) {
                vx1Var.setBackground(lvb.f0(I02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = pl.M(1.0f);
                int M2 = pl.M(3.0f);
                imageView.setBackground(lvb.W(pl.M(19.0f), I02, M, M2, M, M2));
            }
        }
    }

    public boolean v() {
        return false;
    }

    public final void v0() {
        CharSequence textToUse;
        i97 i97Var;
        qb7 b;
        TLRPC.Chat chat;
        int i;
        qb7 b2;
        e97 e97Var = this.O2;
        if (e97Var != null) {
            boolean q5 = e97Var.q5();
            bw1 bw1Var = this.E3;
            if (q5 && !ne2.z(this.R, 24, e97.B0(this.O2.k))) {
                if (bw1Var == null || (b2 = bw1Var.y5) == null) {
                    b2 = qb7.b(this.O2.k.suggested_post);
                }
                if (!o4b.R(this.R, b2.a)) {
                    if (bw1Var != null) {
                        bw1Var.wc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    pl.C3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!kh7.s1(this.R).N3() && kh7.s1(this.R).n4.s1.f() > this.e0) {
                    e2();
                    return;
                }
                return;
            }
            if (this.G2 != 0) {
                Y1(0, true);
                this.V0.r(false);
                if (this.o4) {
                    Z1(false, true, false, true);
                    this.a4 = true;
                    pl.f3(new ow1(this, (byte) 0), 200L);
                }
            }
            vy1 vy1Var = this.F0;
            if (vy1Var == null) {
                textToUse = "";
            } else {
                textToUse = vy1Var.getTextToUse();
            }
            e97 e97Var2 = this.O2;
            if (e97Var2 == null || e97Var2.D != 19) {
                textToUse = pl.o1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    pl.C3(-3.0f, this.F0, null);
                    wx0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = sw6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                e97 e97Var3 = this.O2;
                e97Var3.y1 = charSequenceArr[0];
                e97Var3.z1 = Y;
                e97Var3.A1 = this.N3;
                if (bw1Var != null && (chat = bw1Var.e) != null && (((i = e97Var3.D) == 0 || i == 19) && !ne2.m(chat))) {
                    e97 e97Var4 = this.O2;
                    e97Var4.A1 = false;
                    TLRPC.Message message = e97Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (bw1Var != null && (i97Var = bw1Var.x5) != null) {
                    if (bw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        e97 e97Var5 = this.O2;
                        e97Var5.A1 = false;
                        int i2 = e97Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            e97Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = i97Var.v;
                        e97 e97Var6 = this.O2;
                        if (webPage != null) {
                            e97Var6.A1 = false;
                            TLRPC.Message message2 = e97Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = bw1Var.x5.v;
                        } else {
                            e97Var6.A1 = false;
                            int i3 = e97Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = e97Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    i97 i97Var2 = bw1Var.x5;
                    message4.invert_media = i97Var2.r;
                    if (i97Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = i97Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    e97 e97Var7 = this.O2;
                    e97Var7.A1 = false;
                    int i4 = e97Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = e97Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.q5()) {
                    iea a = iea.a(e97.B0(this.O2.k), this.O2.y1.toString());
                    if (bw1Var == null || (b = bw1Var.y5) == null) {
                        b = qb7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = uh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    e97 e97Var8 = this.O2;
                    a.r = e97Var8;
                    a.D = e97Var8;
                    boolean z2 = e97Var8.F0() instanceof TLRPC.TL_document;
                    e97 e97Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) e97Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = e97Var9.k.media;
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
                    kea.B(this.R).q0(a);
                } else {
                    kea B = kea.B(this.R);
                    e97 e97Var10 = this.O2;
                    B.s(e97Var10, null, null, null, null, null, null, null, false, e97Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(ok5 ok5Var) {
        Editable editable;
        int[] iArr;
        float f;
        dy1 dy1Var = this.K0;
        if (dy1Var != null && getWidth() != 0) {
            vy1 vy1Var = this.F0;
            if (vy1Var != null) {
                editable = vy1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.J6);
                boolean z = dy1Var.getParent() instanceof View;
                int[] iArr2 = this.K6;
                if (z) {
                    ((View) dy1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = dy1Var.getLeft() + iArr2[0];
                    iArr2[1] = dy1Var.getTop() + iArr2[1];
                } else {
                    dy1Var.getLocationInWindow(iArr2);
                }
                float width = dy1Var.getWidth() / 2.0f;
                RectF rectF = this.L6;
                dy1Var.e(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = dy1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - pl.M(5.0f);
                int max = Math.max(0, Math.min(pl.M(8.0f), (int) Math.floor((getWidth() - f3) - pl.M(28.0f))));
                if (ok5Var.getPaddingRight() != max) {
                    ok5Var.setPadding(pl.M(8.0f), 0, max, 0);
                }
                ok5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - pl.M(200.0f);
                if (Math.abs(ok5Var.getTranslationY() - M2) > 0.5f) {
                    ok5Var.setTranslationY(M2);
                }
            } else if (ok5Var.W) {
                ok5Var.f(true);
            }
        }
    }

    public final void v2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = pl.T1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        vx1 vx1Var = this.R0;
        vx1Var.setScaleX(this.r * this.h * f);
        vx1Var.setScaleY(this.r * this.h * f);
        vx1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            zad zadVar = this.J7;
            ViewGroup viewGroup = this.c2;
            oz1 oz1Var = this.V0;
            if (zadVar == null) {
                viewGroup.addView(oz1Var);
            } else {
                viewGroup.addView(oz1Var, j0f.c(-1.0f, -1));
            }
        }
    }

    public final void w0(Canvas canvas, boolean z) {
        Paint paint;
        if (!this.j6) {
            return;
        }
        int A = (int) tg4.A(1.0f, this.n6, lvb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = lvb.i3.getIntrinsicHeight() + A;
        if (z) {
            lvb.i3.setAlpha((int) (this.n6 * 255.0f));
            lvb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            lvb.i3.draw(canvas);
        }
        if (this.i6) {
            int I0 = I0(lvb.Je);
            Paint paint2 = this.m6;
            paint2.setColor(I0);
            if (tla.f() && this.b2 != null) {
                this.o6.set(0, intrinsicHeight, getWidth(), getHeight());
                this.b2.I(canvas, getTop(), this.o6, paint2, false);
                return;
            }
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint2);
            return;
        }
        float f = intrinsicHeight;
        float width = getWidth();
        float height = getHeight();
        hvb hvbVar = this.K4;
        if (hvbVar != null) {
            paint = hvbVar.e("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = lvb.T0("paintChatComposeBackground");
        }
        canvas.drawRect(0.0f, f, width, height, paint);
    }

    public final void w1() {
        boolean z;
        zvb zvbVar = this.e2;
        if (zvbVar != null) {
            if (this.F >= 0.05f && zvbVar.getVisibility() == 0 && zvbVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > pl.M(8.0f)) {
                this.y = pl.M(8.0f);
                q2();
            }
            if (z) {
                zvbVar.setPivotX(zvbVar.getWidth());
                zvbVar.setPivotY(zvbVar.getHeight() / 2.0f);
                zvbVar.setScaleX(0.88f);
                zvbVar.setScaleY(0.88f);
            }
        }
    }

    public final void w2(boolean z) {
        boolean z2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        String str2;
        e97 e97Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                vy1Var.s(charSequence, z);
                vy1 vy1Var2 = this.F0;
                String str3 = this.f;
                tv3 tv3Var = vy1Var2.v0;
                if (tv3Var != null) {
                    if (!ag6.a0 && z) {
                        z6 = true;
                    }
                    tv3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(ag6.M0(2131746895, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new no2(2131232251, 0), 1, 2, 0);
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
                H2();
                bw1 bw1Var = this.E3;
                if (bw1Var != null && bw1Var.g4 == 8 && bw1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bw1Var != null) {
                    j = bw1Var.getMessagesController().M1(bw1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (bw1Var != null) {
                    i = bw1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(ag6.M0(2131742394, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(bw1Var.f4)) {
                        this.F0.setHintText(ag6.M0(2131752740, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(bw1Var.f4);
                    vy1 vy1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        vy1Var3.setHintText(ag6.M0(2131752809, null));
                    } else {
                        vy1Var3.setHintText(ag6.M0(2131752645, null));
                    }
                } else {
                    no2[] no2VarArr = this.k7;
                    if (z2) {
                        if (j > 0) {
                            a0 = t6b.T0(ag6.a0(null, null, 2131743997, ag6.E((int) j, ','), no2VarArr));
                        } else {
                            a0 = ag6.a0(null, null, 2131743998, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        no2 no2Var = no2VarArr[0];
                        if (no2Var != null) {
                            no2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(ag6.M0(2131752679, null));
                    } else {
                        e97 e97Var2 = this.I3;
                        if (e97Var2 != null && (replyMarkup2 = e97Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.s(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            vy1 vy1Var4 = this.F0;
                            if (this.P2) {
                                M0 = ag6.M0(2131752534, null);
                            } else {
                                M0 = ag6.M0(2131743524, null);
                            }
                            vy1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(t6b.Z0(false, ag6.a0(null, null, 2131743522, ag6.E((int) j, ',')), no2VarArr));
                            no2 no2Var2 = no2VarArr[0];
                            if (no2Var2 != null) {
                                no2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (e97Var = this.b3) != null && (replyMarkup = e97Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.s(this.b3.k.reply_markup.placeholder, z);
                        } else if (bw1Var != null && bw1Var.U7()) {
                            e97 e97Var3 = this.J3;
                            if (e97Var3 != null && (tL_forumTopic = e97Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.s(ag6.a0(null, null, 2131743521, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = kh7.s1(this.R).j4.f(bw1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.s(ag6.a0(null, null, 2131743521, str), z);
                            } else {
                                this.F0.s(ag6.M0(2131743524, null), z);
                            }
                        } else {
                            if (uh3.y(this.F3)) {
                                TLRPC.Chat M02 = kh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = kh7.s1(this.S.a).N0(-this.F3);
                                z4 = ne2.V(M02);
                                if (!z4 && ne2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(ag6.M0(2131745310, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = kh7.s1(this.S.a).X1(Long.valueOf(this.F3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && bw1Var != null && !bw1Var.x4) {
                                this.F0.setHintText(ag6.M0(2131745305, null));
                            } else if (bw1Var != null && bw1Var.j8() && !bw1Var.x4) {
                                if (bw1Var.m4 == null || !bw1Var.v4) {
                                    z5 = false;
                                }
                                vy1 vy1Var5 = this.F0;
                                if (z5) {
                                    vy1Var5.setHintText(ag6.M0(2131751962, null));
                                } else {
                                    vy1Var5.setHintText(ag6.M0(2131745935, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                vy1 vy1Var6 = this.F0;
                                if (z7) {
                                    vy1Var6.s(ag6.M0(2131752249, "ChannelSilentBroadcast"), z);
                                } else {
                                    vy1Var6.s(ag6.M0(2131752413, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(ag6.M0(2131743524, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean x(boolean z) {
        if (SystemClock.uptimeMillis() >= this.C7 && !z && this.Q3 == null && !W0() && !L2()) {
            return false;
        }
        return true;
    }

    public final boolean x0(Canvas canvas, xjc xjcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.H7.d(this.F0.canScrollVertically(-1));
        float d2 = this.I7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) xjcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + pl.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) xjcVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.F7;
        Paint paint = this.E7;
        Matrix matrix = this.G7;
        if (i > 0) {
            RectF rectF = pl.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - pl.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(5.0f), this.F0.getY() + this.I2 + pl.M(13.0f));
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
            RectF rectF2 = pl.P;
            rectF2.set(this.F0.getX() - pl.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - pl.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + pl.M(2.0f) + 1.0f);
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

    public final void x1(int i, int i2, CharSequence charSequence, boolean z) {
        if (this.F0 == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F0.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ux3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void x2(int i) {
        ImageView imageView;
        ey1 ey1Var;
        int M;
        ey1 ey1Var2;
        xx1 xx1Var;
        dp3 dp3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.m7 = i;
        if (this.F0 != null) {
            e97 e97Var = this.O2;
            if (e97Var == null || e97Var.q5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.l6;
                dy1 dy1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.U7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, dy1Var.l() - pl.M(44.0f)) + pl.M(f);
                } else if ((i != 1 && i != 2) || (this.l1 && (dp3Var = this.j1) != null && dp3Var.r())) {
                    ey1 ey1Var3 = this.y2;
                    if (ey1Var3 != null && ey1Var3.getTag() != null) {
                        layoutParams.rightMargin = pl.M(50.0f);
                    } else {
                        layoutParams.rightMargin = pl.M(2.0f);
                    }
                } else {
                    xx1 xx1Var2 = this.m2;
                    if (xx1Var2 != null && xx1Var2.getVisibility() == 0 && (ey1Var2 = this.y2) != null && ey1Var2.getVisibility() == 0 && (xx1Var = this.g2) != null && xx1Var.getVisibility() == 0) {
                        M = pl.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        xx1 xx1Var3 = this.m2;
                        if ((xx1Var3 != null && xx1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((ey1Var = this.y2) != null && ey1Var.getTag() != null))) {
                            M = pl.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = pl.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = pl.M(48.0f) + M;
                    }
                }
                if (k0() && this.u3) {
                    vy1 vy1Var = this.F0;
                    if (vy1Var == null) {
                        view = null;
                    } else {
                        view = (View) vy1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        tx1 tx1Var = this.p2;
                        if (tx1Var != null && tx1Var.getWidth() > 0 && view.getParent() == tx1Var.getParent() && aVar.getParent() == tx1Var) {
                            M2 = Math.max(pl.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + tx1Var.getLeft())) - pl.O(41.0f)) - pl.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(pl.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - pl.O(41.0f)) - pl.M(8.0f))));
                        } else {
                            M2 = pl.M(28.0f);
                        }
                    } else {
                        M2 = pl.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, dy1Var.l() - pl.M(44.0f)));
                dy1 dy1Var2 = this.u2;
                if (dy1Var2 != null && dy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - pl.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                tx1 tx1Var2 = this.f1;
                if (tx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tx1Var2.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = a10.d(44.0f, dy1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        zvb zvbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(zvbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zvbVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void y0(android.widget.FrameLayout r30, android.graphics.Canvas r31, float r32, float r33, float r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.y0(android.widget.FrameLayout, android.graphics.Canvas, float, float, float, float):void");
    }

    public final void y1() {
        Z1(false, true, false, true);
        h2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.u3 = false;
        by1 by1Var = this.c1;
        if (by1Var != null) {
            by1Var.setVisibility(0);
        }
        this.Z2 = true;
        X0();
        F();
        P0();
        l lVar = this.D2;
        if (lVar != null) {
            lVar.setVisibility(8);
        }
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.i();
        }
    }

    public final void y2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.y2(boolean):void");
    }

    public final boolean z() {
        cq0 cq0Var = this.m0;
        if (cq0Var != null && cq0Var.w) {
            return true;
        }
        return false;
    }

    public final void z0(boolean z) {
        xx1 xx1Var = this.g2;
        if (xx1Var != null) {
            xx1Var.invalidate();
        }
        zvb zvbVar = this.e2;
        if (zvbVar != null && !this.N2 && !this.u3 && !L2() && this.Q3 == null) {
            vy1 vy1Var = this.F0;
            if (vy1Var == null || vy1Var.length() <= 0) {
                this.C7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    q2();
                }
                w1();
                this.y = 0.0f;
                this.D7 = pl.M(8.0f);
                q2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pl.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new sw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(zvbVar, this.O4, 1.0f), ofFloat, y());
                if (xx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || xx1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        xx1Var.setAlpha(0.0f);
                        xx1Var.setScaleX(0.88f);
                        xx1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(xx1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(xx1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xx1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(j63.h);
                animatorSet.start();
            }
        }
    }

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            pl.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            uvc uvcVar = this.S1;
            if (uvcVar != null) {
                if (uvcVar.c.hasFocus()) {
                    pl.v1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            u(0.0f);
            oc9 oc9Var = this.i1;
            if (oc9Var != null) {
                oc9Var.setVisibility(8);
            }
            x89 x89Var = this.h1;
            if (x89Var != null) {
                x89Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.R7);
            }
            dy1 dy1Var = this.K0;
            if (dy1Var != null) {
                pl.r(this.b6);
                dy1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2() {
        vy1 vy1Var = this.F0;
        if (vy1Var != null) {
            vy1Var.setTranslationX(this.I + this.H);
        }
    }

    @Override
    public bw3 getEditField() {
        return this.F0;
    }

    @Override
    public bw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override
    public final void J(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
