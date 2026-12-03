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
public class ChatActivityEnterView extends FrameLayout implements as7, osa, kab, ukb, ta4, ptb {
    public static long X7;
    public static final int Y7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public gz1 A5;
    public tp3 A6;
    public int A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public int B6;
    public bm6 B7;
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
    public l79 D5;
    public boolean D6;
    public float D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final dy1 E2;
    public final cw1 E3;
    public Drawable E4;
    public l79 E5;
    public gy1 E6;
    public final Paint E7;
    public float F;
    public wy1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public long F6;
    public final LinearGradient F7;
    public float G;
    public final e02 G0;
    public k63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public long G6;
    public final Matrix G7;
    public float H;
    public int H0;
    public long H1;
    public pw1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public gk5 H6;
    public final um H7;
    public float I;
    public pw1 I0;
    public boolean I1;
    public int I2;
    public u87 I3;
    public final Rect I4;
    public long I5;
    public boolean I6;
    public final um I7;
    public float J;
    public final y9a J0;
    public boolean J1;
    public ig9 J2;
    public u87 J3;
    public Drawable J4;
    public int J5;
    public final int[] J6;
    public j9d J7;
    public boolean K;
    public final ey1 K0;
    public jm0 K1;
    public Editable K2;
    public rv1 K3;
    public final stb K4;
    public float K5;
    public final int[] K6;
    public x02 K7;
    public TLRPC.UserFull L;
    public int L0;
    public hm0 L1;
    public boolean L2;
    public u87 L3;
    public final boolean L4;
    public f1b L5;
    public final RectF L6;
    public final ua4 L7;
    public gk5 M;
    public ua7 M0;
    public hm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final gy1 M4;
    public float M5;
    public hp3 M6;
    public final dn0 M7;
    public gk5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final tx1 N4;
    public long N5;
    public final RectF N6;
    public final dn0 N7;
    public gk5 O;
    public qy1 O0;
    public float O1;
    public u87 O2;
    public a02 O3;
    public final tx1 O4;
    public Bitmap O5;
    public duc O6;
    public final dn0 O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public sz1 P3;
    public final tx1 P4;
    public float P5;
    public final RectF P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final tx1 Q4;
    public float Q5;
    public String Q6;
    public float Q7;
    public int R;
    public final wx1 R0;
    public final int[] R1;
    public vz1 R2;
    public String R3;
    public final tx1 R4;
    public float R5;
    public long R6;
    public float R7;
    public k5 S;
    public final ImageView S0;
    public fuc S1;
    public TLRPC.ChatFull S2;
    public u87 S3;
    public boolean S4;
    public float S5;
    public px3 S6;
    public final int[] S7;
    public boolean T;
    public yx1 T0;
    public boolean T1;
    public boolean T2;
    public pkc T3;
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
    public pz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public float V6;
    public int V7;
    public ix1 W;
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
    public u87 X3;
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
    public g02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public int Z6;
    public int a;
    public lk1 a0;
    public final a a1;
    public c02 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public final pw1 a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final psa b2;
    public u87 b3;
    public boolean b4;
    public float b5;
    public final pw1 b6;
    public final gy1 b7;
    public a8 c;
    public NumberTextView c0;
    public final cy1 c1;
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
    public final kub e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public l79 e7;
    public String f;
    public c63 f0;
    public ux1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public Runnable g0;
    public tmc g1;
    public final yx1 g2;
    public AnimatorSet g3;
    public final gy1 g4;
    public boolean g5;
    public float g6;
    public final float[] g7;
    public float h;
    public boolean h0;
    public o79 h1;
    public final pc h2;
    public AnimatorSet h3;
    public final eg0 h4;
    public long h5;
    public boolean h6;
    public final int[] h7;
    public boolean i0;
    public gb9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final sy1 i4;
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
    public ix1 j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public final no2[] k7;
    public gw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public boolean l6;
    public long l7;
    public cq0 m0;
    public boolean m1;
    public yx1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public final Paint m6;
    public byte m7;
    public float n;
    public ty1 n0;
    public boolean n1;
    public final ux1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public float n6;
    public byte n7;
    public bq0 o0;
    public boolean o1;
    public final ux1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final Rect o6;
    public boolean o7;
    public boolean p0;
    public Drawable p1;
    public final ux1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public boolean p6;
    public long p7;
    public pda q0;
    public final pw1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public final pw1 q6;
    public Paint q7;
    public float r;
    public ly1 r0;
    public wtc r1;
    public jp9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public a8 r6;
    public Paint r7;
    public float s;
    public pw1 s0;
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
    public ey1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public View u6;
    public int u7;
    public pw1 v0;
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
    public mz1 w2;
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
    public fy1 y2;
    public boolean y3;
    public final g y4;
    public final lj5 y5;
    public jz4 y6;
    public dy5 y7;
    public boolean z0;
    public float z1;
    public yx1 z2;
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
            knc.l(this, mVar);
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
                return zzb.B(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return dq1.v(i, i, i, 1.0f);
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
            stb stbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231514).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = wtb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(this, mutate, i, stbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231522).mutate();
            chatActivityEnterView.E4 = mutate2;
            uub.x(this, mutate2, i, stbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232714).mutate();
            chatActivityEnterView.F4 = mutate3;
            uub.x(this, mutate3, i, stbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231513).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = wtb.Nl;
            uub.x(this, mutate4, i2, stbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231521).mutate();
            chatActivityEnterView.C4 = mutate5;
            uub.x(this, mutate5, i2, stbVar, mode);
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
            float z3 = zzb.z(k2, 0.09f, 1.0f, pl.T1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = pl.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = z3;
                cos = pl.T1(T1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = z3;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float T13 = pl.T1(T12, f17, g);
            float min2 = Math.min(pl.T1((T1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (pl.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, T13 - f23, cos, T13 + f23);
            int f24 = mo2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.I0(wtb.Uf), chatActivityEnterView.I0(wtb.Pe));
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
                gb9 gb9Var = chatActivityEnterView.i1;
                gb9Var.Q.set(rectF);
                gb9Var.R = -1.0f;
                gb9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                gb9 gb9Var2 = chatActivityEnterView.i1;
                gb9Var2.Q.set(rectF2);
                gb9Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                gb9Var2.invalidate();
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
                gb9 gb9Var3 = chatActivityEnterView.i1;
                gb9Var3.Q.set(rectF2);
                gb9Var3.R = f12;
                gb9Var3.invalidate();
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
            int i = wtb.Uf;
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
            ep9.o(textPaint2, pl.M(15.0f));
            int i = wtb.Nl;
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
            String M0 = qf6.M0(2131745026, null);
            this.d = M0;
            String M02 = qf6.M0(2131752562, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = wtb.eg;
            int i2 = ChatActivityEnterView.Y7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = wtb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(I02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            fg0 h0 = wtb.h0(pl.M(60.0f), 0, mo2.o(chatActivityEnterView.I0(i3), 26));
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
                    if (pl.B(chatActivityEnterView.I0(wtb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        I0 = lVar.s.getColor();
                    } else {
                        I0 = chatActivityEnterView.I0(wtb.eg);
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
                        g02 g02Var = chatActivityEnterView.Z0;
                        if (g02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = g02Var.getLeftProperty();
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
                        a02 a02Var = chatActivityEnterView.O3;
                        if (chatActivityEnterView.P) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        a02Var.H1(5, 0, i, chatActivityEnterView.p7, 0L, true);
                        ey1 ey1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.p7 = 0L;
                        ey1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.z0(0);
                        MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    iw6 d0 = iw6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    cw1 cw1Var = chatActivityEnterView.E3;
                    if (cw1Var != null && cw1Var.x4) {
                        j = cw1Var.c();
                    }
                    d0.E1(j2, j, null);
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

    public ChatActivityEnterView(Activity activity, psa psaVar, cw1 cw1Var, boolean z, stb stbVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        a02 a02Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i6 = ygc.t0;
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
        this.q1 = new pw1(this, (byte) 28);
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
        this.g4 = new gy1(this, (byte) 0);
        this.h4 = new eg0(this);
        this.i4 = new sy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new co((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new gy1(this, (byte) 3);
        this.N4 = new tx1(this, (byte) 4);
        this.O4 = new tx1(this, (byte) 0);
        this.P4 = new tx1(this, (byte) 1);
        this.Q4 = new tx1(this, (byte) 2);
        this.R4 = new tx1(this, (byte) 3);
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
        this.y5 = new lj5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new pw1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.j6 = true;
        this.m6 = new Paint();
        this.n6 = 1.0f;
        this.o6 = new Rect();
        this.q6 = new pw1(this, (byte) 7);
        this.t6 = true;
        this.B6 = -1;
        this.J6 = new int[2];
        this.K6 = new int[2];
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.P6 = new RectF();
        this.a7 = new pw1(this, (byte) 11);
        this.b7 = new gy1(this, (byte) 2);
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
        k63 k63Var = k63.h;
        this.H7 = new um(this, 0L, 280L, k63Var);
        this.I7 = new um(this, 0L, 280L, k63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        k63 k63Var2 = qc2.V;
        this.L7 = new ua4(0, this, k63Var2, 250L);
        this.M7 = new dn0(1, this, k63Var2, 250L, false);
        this.N7 = new dn0(2, this, k63Var, 320L, false);
        this.O7 = new dn0(3, this, k63Var, 320L, false);
        this.S7 = new int[2];
        this.T7 = new int[2];
        this.K4 = stbVar;
        this.L4 = z;
        if (z && !pl.E && (cw1Var == null || !cw1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(wtb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        es7.f(this.R).b(this, es7.l2);
        es7.f(this.R).b(this, es7.o2);
        es7.f(this.R).b(this, es7.p2);
        es7.f(this.R).b(this, es7.m2);
        es7.f(this.R).b(this, es7.X5);
        es7.f(this.R).b(this, es7.n2);
        es7.f(this.R).b(this, es7.k2);
        es7.f(this.R).b(this, es7.s);
        es7.f(this.R).b(this, es7.r2);
        es7.f(this.R).b(this, es7.t2);
        es7.f(this.R).b(this, es7.e2);
        es7.f(this.R).b(this, es7.z0);
        es7.f(this.R).b(this, es7.K);
        es7.f(this.R).b(this, es7.n1);
        es7.f(this.R).b(this, es7.s2);
        es7.f(this.R).b(this, es7.S2);
        es7.f(this.R).b(this, es7.Z2);
        es7.f(this.R).b(this, es7.i5);
        es7.f(this.R).b(this, es7.R3);
        es7.e().b(this, es7.l4);
        this.D3 = activity;
        this.E3 = cw1Var;
        if (cw1Var != null) {
            this.v3 = cw1Var.getClassGuid();
        }
        this.b2 = psaVar;
        this.c2 = psaVar;
        psaVar.setDelegate(this);
        this.q3 = ah7.e1().getBoolean("send_by_enter", false);
        ux1 ux1Var = new ux1(this, activity, (byte) 0);
        this.o2 = ux1Var;
        ux1Var.setClipChildren(false);
        ux1Var.setClipToPadding(false);
        ux1Var.setPadding(0, pl.M(1.0f), 0, 0);
        addView(ux1Var, sye.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        ux1 ux1Var2 = new ux1(this, activity, (byte) 1);
        this.n2 = ux1Var2;
        ux1Var2.setClipChildren(false);
        ux1Var.addView(ux1Var2, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        wx1 wx1Var = new wx1(this, activity);
        this.R0 = wx1Var;
        wx1Var.setContentDescription(qf6.M0(2131754880, null));
        wx1Var.setFocusable(true);
        int M = pl.M(7.5f);
        wx1Var.setPadding(M, M, M, M);
        int i7 = wtb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(wx1Var, i7, stbVar, mode);
        int i8 = wtb.i6;
        int I0 = I0(i8);
        int M2 = pl.M(1.0f);
        int M3 = pl.M(3.0f);
        wx1Var.setBackground(wtb.W(pl.M(19.0f), I0, M2, M3, M2, M3));
        wx1Var.setOnClickListener(new sw1(this, (byte) 3));
        ux1Var2.addView(wx1Var, sye.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231792);
        uub.s(imageView, i7, stbVar, mode);
        int I02 = I0(i8);
        int M4 = pl.M(1.0f);
        int M5 = pl.M(3.0f);
        imageView.setBackground(wtb.W(pl.M(19.0f), I02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(qf6.M0(2131754023, null));
        imageView.setOnClickListener(new sc1(this, stbVar, (byte) 10));
        ux1Var2.addView(imageView, sye.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (cw1Var != null) {
                i3 = cw1Var.g4;
            } else {
                i3 = -1;
            }
            kub kubVar = new kub((byte) 3, activity, this);
            this.e2 = kubVar;
            kubVar.setOrientation(0);
            kubVar.setEnabled(false);
            kubVar.setClipChildren(false);
            ux1Var2.addView(kubVar, sye.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                c63 c63Var = new c63(activity, 2131231516, i7);
                this.f0 = c63Var;
                imageView2.setImageDrawable(c63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(qf6.M0(i4, str));
                uub.s(imageView2, i7, stbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                fg0 f0 = wtb.f0(I0(i8), 1, -1);
                qub M6 = uub.M(i8);
                imageView2.setBackground(f0);
                uub.j(imageView2, f0, null, M6, stbVar);
                if (this.W2 && ((a02Var = this.O3) == null || !a02Var.b0())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                kubVar.addView(imageView2, sye.o(44, 44));
                imageView2.setOnClickListener(new xx1(this, cw1Var, activity));
            }
            yx1 yx1Var = new yx1(this, activity, (byte) 0);
            this.g2 = yx1Var;
            yx1Var.setScaleType(scaleType);
            uub.s(yx1Var, i7, stbVar, PorterDuff.Mode.MULTIPLY);
            yx1Var.setImageResource(2131232194);
            fg0 f02 = wtb.f0(I0(i8), 1, -1);
            qub M7 = uub.M(i8);
            yx1Var.setBackground(f02);
            uub.j(yx1Var, f02, null, M7, stbVar);
            ux1Var2.addView(yx1Var, sye.e(44, 44, 85));
            i = 4;
            yx1Var.setOnClickListener(new sw1(this, (byte) 4));
            yx1Var.setContentDescription(qf6.M0(2131754917, null));
            y2(1);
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
        uub.s(imageView3, i7, stbVar, mode2);
        fg0 f03 = wtb.f0(I0(i8), 1, pl.M(16.0f));
        qub M8 = uub.M(i8);
        imageView3.setBackground(f03);
        uub.j(imageView3, f03, null, M8, stbVar);
        ux1Var.addView(imageView3, sye.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(qf6.M0(2131755003, null));
        d5f.a(imageView3);
        imageView3.setOnClickListener(new sw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231563);
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, i7, stbVar, mode2);
        fg0 f04 = wtb.f0(I0(i8), 1, pl.M(16.0f));
        qub M9 = uub.M(i8);
        imageView4.setBackground(f04);
        uub.j(imageView4, f04, null, M9, stbVar);
        ux1Var.addView(imageView4, sye.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(qf6.M0(2131754018, null));
        d5f.a(imageView4);
        imageView4.setOnClickListener(new sw1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(2131232713);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        uub.s(imageView5, wtb.Yl, stbVar, mode);
        ux1Var.addView(imageView5, sye.e(44, 44, 85));
        ux1 ux1Var3 = new ux1(this, activity, (byte) 2);
        this.p2 = ux1Var3;
        ux1Var3.setClipChildren(false);
        ux1Var3.setClipToPadding(false);
        ux1Var.addView(ux1Var3, sye.e(100, 44, 85));
        a aVar = new a(this, activity, stbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        ux1Var3.addView(aVar, sye.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231513).mutate();
        this.B4 = mutate;
        uub.x(this, mutate, i7, stbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231521).mutate();
        this.C4 = mutate2;
        uub.x(this, mutate2, i7, stbVar, mode2);
        cy1 cy1Var = new cy1(this, activity);
        this.c1 = cy1Var;
        cy1Var.setImportantForAccessibility(2);
        int M10 = pl.M(10.0f);
        cy1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(cy1Var, sye.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? il2Var = new il2();
        this.E2 = il2Var;
        imageView6.setImageDrawable(il2Var);
        imageView6.setContentDescription(qf6.M0(2131752562, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        fg0 f05 = wtb.f0(I0(i8), 1, -1);
        qub M11 = uub.M(i8);
        imageView6.setBackground(f05);
        uub.j(imageView6, f05, null, M11, stbVar);
        ux1Var3.addView(imageView6, sye.e(44, 44, 85));
        imageView6.setOnClickListener(new sw1(this, (byte) 11));
        if (c()) {
            i2 = 2131231518;
        } else {
            i2 = 2131232714;
        }
        ey1 ey1Var = new ey1(this, activity, i2, stbVar);
        this.K0 = ey1Var;
        ey1Var.setVisibility(i);
        ey1Var.setContentDescription(qf6.M0(2131745353, null));
        ey1Var.setSoundEffectsEnabled(false);
        ey1Var.setScaleX(0.1f);
        ey1Var.setScaleY(0.1f);
        ey1Var.setAlpha(0.0f);
        ux1Var3.addView(ey1Var, sye.e(100, 44, 85));
        ey1Var.setOnClickListener(new sw1(this, (byte) 12));
        ey1Var.setOnLongClickListener(new lx1(this, (byte) 0));
        if (pl.C1()) {
            ux1Var3.setOnLongClickListener(new lx1(this, (byte) 0));
        }
        y9a y9aVar = new y9a(activity, stbVar);
        this.J0 = y9aVar;
        y9aVar.setVisibility(i);
        y9aVar.setOnClickListener(new sw1(this, (byte) 17));
        ux1Var3.addView(y9aVar, sye.e(44, 44, 85));
        e02 e02Var = new e02(activity);
        ura uraVar = (ura) e02Var.c;
        this.G0 = e02Var;
        uraVar.setTextSize(16);
        e02Var.invalidate();
        e02Var.setVisibility(i);
        e02Var.setSoundEffectsEnabled(false);
        e02Var.setScaleX(0.1f);
        e02Var.setScaleY(0.1f);
        e02Var.setAlpha(0.0f);
        e02Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        uraVar.setGravity(21);
        e02Var.invalidate();
        uraVar.setTextColor(I0(i7));
        e02Var.invalidate();
        ux1Var3.addView(e02Var, sye.e(74, 44, 85));
        e02Var.setOnClickListener(new sw1(this, (byte) 20));
        e02Var.setOnLongClickListener(new lx1(this, (byte) 1));
        SharedPreferences d1 = ah7.d1();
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

    public static int P2(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float Q2(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int R2(int i) {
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

    public static float T2(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return zzb.z(i, 2.0f, 3.0f, i * i);
    }

    public static float U2(float f, float f2, float f3, float f4, float f5, float f6) {
        return zzb.f(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public u87 getThreadMessage() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            return cw1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        u87 u87Var;
        cw1 cw1Var = this.E3;
        if (cw1Var != null && (u87Var = cw1Var.m4) != null) {
            return u87Var.f1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.x4) {
            return this.F3 + "_" + cw1Var.c();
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
        Collections.sort(arrayList, iw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hr4.a(charSequence, false));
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
                            jec jecVar = new jec("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(jecVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            jec jecVar2 = new jec("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(jecVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            qsb qsbVar = new qsb(obj2, 0);
                            int i7 = messageEntity.offset;
                            iw6.f(qsbVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                qsb qsbVar2 = new qsb(obj3, 0);
                                int i8 = messageEntity.offset;
                                iw6.f(qsbVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                qsb qsbVar3 = new qsb(obj4, 0);
                                int i9 = messageEntity.offset;
                                iw6.f(qsbVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                qsb qsbVar4 = new qsb(obj5, 0);
                                int i10 = messageEntity.offset;
                                iw6.f(qsbVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                qsb qsbVar5 = new qsb(obj6, 0);
                                int i11 = messageEntity.offset;
                                iw6.f(qsbVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                iec iecVar = new iec(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(iecVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                hr4 hr4Var = new hr4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(hr4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                qsb qsbVar6 = new qsb(obj8, 0);
                                int i16 = messageEntity.offset;
                                iw6.f(qsbVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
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
                    ve4.g(e, true);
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
                        b79.e(spannableStringBuilder, i21, i24, z4);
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
                b79.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = tx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                ve4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(gk5 gk5Var) {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            gk5Var.l(cw1Var.L);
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
        e02 e02Var = this.G0;
        e02Var.setVisibility(i);
        if (z) {
            if (e02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = pl.M(f);
        } else {
            i2 = 0;
        }
        wy1 wy1Var = this.F0;
        if (wy1Var != null && wy1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, pl.M(9.0f), i2, pl.M(10.0f));
        }
    }

    public final boolean A() {
        vz1 B = B();
        if (!TextUtils.equals(B.a, this.R2.a) || !iw6.M(this.R2.b, B.b)) {
            return true;
        }
        return false;
    }

    public final iz1 A0(u87 u87Var, boolean z) {
        CharSequence textToUse;
        ?? u87Var2 = new u87(u87Var.K1, u87Var.k, true, true);
        if (z) {
            wy1 wy1Var = this.F0;
            if (wy1Var == null) {
                textToUse = "";
            } else {
                textToUse = wy1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = iw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            u87.b(spannableStringBuilder, Y, true, true, false, true, 0);
            u87Var2.z = u87.C5(tx3.m(spannableStringBuilder, wtb.o2.getFontMetricsInt(), false, null, 0), Y, wtb.o2.getFontMetricsInt(), false);
        }
        return u87Var2;
    }

    public final void A1() {
        long j;
        int i;
        gb9 gb9Var = this.i1;
        if (gb9Var != null) {
            gb9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            a02 a02Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            a02Var.H1(2, 0, i, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            u87 u87Var = MediaController.z().v0;
            if (u87Var != null && u87Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (e21.a) {
                ep9.r(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        iw6 d0 = iw6.d0(this.R);
        long j2 = this.F3;
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.x4) {
            j = cw1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.z().F0(0, 0, false, false);
        this.X1 = 0L;
        O0(false);
        Q(true);
    }

    public final void A2() {
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            wy1Var.setTranslationX(this.I + this.H);
        }
    }

    public final vz1 B() {
        CharSequence textToUse;
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            textToUse = "";
        } else {
            textToUse = wy1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {pl.o1(textToUse)};
        ArrayList Y = iw6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final void B0() {
        if (this.A6 == null && this.F0 != null) {
            tp3 tp3Var = new tp3(this.F0);
            this.A6 = tp3Var;
            tp3Var.C = true;
            tp3Var.D = true;
            tp3Var.F = 0.0f;
            tp3Var.E = pl.M(5.0f);
            pb2 F0 = F0();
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
            f1b f1bVar = tp3Var2.c;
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
                        f1bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    f1bVar.b(canvas, 1.0f);
                    f1bVar.a();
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
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            iw6.d0(this.R).U1(cw1Var.a(), cw1Var.N5(cw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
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
        pz1 pz1Var;
        this.B0 = false;
        boolean z7 = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!oe2.v(chat) && (!oe2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = oe2.t(chat);
            boolean q = oe2.q(chat);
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
            if (!this.B0 && (pz1Var = this.V0) != null) {
                pz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = oe2.s(chat);
            this.z0 = oe2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!oe2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && oe2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.U7 && mpe.a(getContext())) {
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
            if (!rp3.h()) {
                rp3.j();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = I0(wtb.Nl);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        cy1 cy1Var = this.c1;
        cy1Var.setColorFilter(porterDuffColorFilter);
        cy1Var.invalidate();
        x2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = ah7.e1().getBoolean("currentModeVideo", false);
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
        c02 c02Var = this.a2;
        if (c02Var != null) {
            c02Var.d(k0());
        }
        cy1Var.invalidate();
    }

    public final float C(boolean z) {
        float f;
        float f2;
        int i;
        dn0 dn0Var = this.M7;
        ua4 ua4Var = this.L7;
        if (z) {
            if (ua4Var.h) {
                f = ua4Var.g;
            } else {
                f = ua4Var.f;
            }
            f2 = dn0Var.f ? 1.0f : 0.0f;
        } else {
            f = ua4Var.f;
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
        tx3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        pm[] pmVarArr = (pm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pm.class);
        if (pmVarArr != null) {
            for (pm pmVar : pmVarArr) {
                pmVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), em.f());
            }
        }
        b79.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public void C2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.C2(int, boolean):void");
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ux1 ux1Var;
        float f3 = 0.0f;
        if (i == 0) {
            fuc fucVar = this.S1;
            if (fucVar != null) {
                fucVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (ux1Var = this.f1) != null && ux1Var.getVisibility() == 0) {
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
                y9a y9aVar = this.J0;
                y9aVar.setAlpha(f);
                y9aVar.setScaleX(pl.T1(0.5f, 1.0f, f));
                y9aVar.setScaleY(pl.T1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                y9aVar.setVisibility(i2);
            } else if (i == 3) {
                float T1 = pl.T1(1.0f, 0.79f, f);
                ux1 ux1Var2 = this.p2;
                ux1Var2.setScaleX(T1);
                ux1Var2.setScaleY(pl.T1(1.0f, 0.79f, f));
                float T12 = pl.T1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(T12);
                imageView.setScaleY(pl.T1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                ey1 ey1Var = this.K0;
                if (ey1Var != null) {
                    ey1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final wtc D0() {
        wtc wtcVar = this.r1;
        if (wtcVar == null) {
            wtc wtcVar2 = new wtc(getContext(), new c(this));
            this.r1 = wtcVar2;
            return wtcVar2;
        }
        return wtcVar;
    }

    public boolean D1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.D1():boolean");
    }

    public final void D2() {
        int I0 = I0(wtb.ag);
        int I02 = I0(wtb.Je);
        int I03 = I0(wtb.Vf);
        o79 o79Var = this.h1;
        if (o79Var != null) {
            o79Var.h(I0, "Cup Red");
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

    public final boolean E() {
        wy1 wy1Var;
        Editable text;
        cw1 cw1Var = this.E3;
        if (cw1Var != null && !cw1Var.y() && !this.l6) {
            dp3 dp3Var = this.j1;
            if (dp3Var == null || !dp3Var.q()) {
                if (this.s2) {
                    if (this.t2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.Q3 == null && (wy1Var = this.F0) != null && (text = wy1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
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

    public final void E2() {
        boolean z;
        jp9 jp9Var = this.r2;
        if (jp9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            ey1 ey1Var = this.K0;
            ImageView imageView = this.S0;
            wx1 wx1Var = this.R0;
            if (z) {
                jp9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                wy1 wy1Var = this.F0;
                if (wy1Var != null) {
                    wy1Var.setVisibility(8);
                }
                wx1Var.setVisibility(8);
                imageView.setVisibility(0);
                ey1Var.setLocked(!ygc.h(this.R).p());
            } else {
                jp9Var.setVisibility(8);
                wy1 wy1Var2 = this.F0;
                if (wy1Var2 != null) {
                    wy1Var2.setVisibility(0);
                }
                wx1Var.setVisibility(0);
                imageView.setVisibility(8);
                ey1Var.setLocked(false);
            }
            v2();
            if (z2 != this.s2) {
                Q(true);
            }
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
            r2();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.setCancelToProgress(0.0f);
        }
        this.O3.a();
        G2(true);
    }

    public final pb2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof pb2) {
                return (pb2) parent;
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
        pz1 pz1Var = this.V0;
        if (pz1Var != null) {
            pz1Var.I(true, z, z2, true);
        }
        N1(false, !this.Y2);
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
        boolean y = vh3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = ah7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = ah7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            if (oe2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                c63 c63Var = this.f0;
                if (c63Var == null) {
                    c63Var = new c63(getContext(), 2131231516, wtb.Nl);
                    this.f0 = c63Var;
                }
                c63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            kub kubVar = this.e2;
            if (kubVar != null) {
                if (kubVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                y2(i3);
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
        fy1 fy1Var = this.y2;
        if (fy1Var != null) {
            if ((fy1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            fy1 fy1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            fy1Var2.setTag(num);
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
            fy1 fy1Var3 = this.y2;
            if (fy1Var3 != null) {
                if (z4) {
                    fy1Var3.setVisibility(0);
                }
                this.y2.setPivotX(pl.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                fy1 fy1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fy1Var4, View.ALPHA, f4);
                fy1 fy1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fy1Var5, View.SCALE_X, f3);
                fy1 fy1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(fy1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new rx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        fy1 fy1Var7 = this.y2;
        if (fy1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fy1Var7.setVisibility(i2);
            fy1 fy1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fy1Var8.setAlpha(f);
            fy1 fy1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            fy1Var9.setScaleX(f2);
            fy1 fy1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            fy1Var10.setScaleY(f5);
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
        gk5 gk5Var = this.M;
        if (gk5Var == null) {
            return;
        }
        gk5Var.u(tx3.o(pl.U2(qf6.a0(null, null, 2131743401, mhc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new pw1(this, (byte) 10)));
        gk5 gk5Var2 = this.M;
        gk5Var2.h = gk5.a(gk5Var2.getText(), this.M.getTextPaint());
    }

    public void G2(boolean z) {
        H2(false, z);
    }

    public final void H() {
        int i;
        if (this.T2 && this.d1) {
            a02 a02Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            a02Var.H1(5, 0, i, this.p7, 0L, true);
            this.p7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.z0(0);
            MediaController.z().F0(0, 0, false, false);
        }
        this.u3 = false;
        C2(2, true);
    }

    public final boolean H0(float[] fArr) {
        ey1 ey1Var = this.K0;
        if (ey1Var != null && ey1Var.p0) {
            ey1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(ey1Var.getTranslationX()), iArr[1] - Math.round(ey1Var.getTranslationY())};
            View rootView = ey1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + ey1Var.k0) - ey1Var.m0 <= rootView.getWidth() && iArr[0] + ey1Var.k0 + ey1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + ey1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + ey1Var.l0;
                fArr[2] = ey1Var.m0;
                fArr[3] = i + ey1Var.n0;
                fArr[4] = i2 + ey1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(bm6 bm6Var, boolean z) {
        this.B7 = bm6Var;
        if (bm6Var.m() == 1 && ((TL_bots.BotInfo) bm6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) bm6Var.n(0);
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
            bq0Var.E(bm6Var);
        }
        s2(z);
        N(z);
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
        wy1 wy1Var;
        pda pdaVar;
        pda pdaVar2;
        AnimatorSet animatorSet;
        ux1 ux1Var;
        if (this.O3 != null) {
            c0();
            if (this.U7) {
                peer2 = this.O3.k();
                chat = null;
            } else {
                TLRPC.Chat M0 = ah7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = ah7.s1(this.R).N0(-this.F3);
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
            cw1 cw1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.x() == null || this.O3.x().peers.size() > 1) && !S0() && !W0() && (((animatorSet = this.i3) == null || !animatorSet.isRunning() || this.Y5) && (((ux1Var = this.f1) == null || ux1Var.getVisibility() != 0) && ((this.U7 || ((!oe2.V(chat) || oe2.k(chat)) && !oe2.p0(chat))) && (cw1Var == null || cw1Var.g4 != 9)))))) {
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
                    TLRPC.Chat M02 = ah7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (pdaVar2 = this.q0) != null) {
                        pdaVar2.setAvatar(M02);
                        this.q0.setContentDescription(qf6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (pdaVar = this.q0) != null) {
                        pdaVar.setAvatar(X1);
                        this.q0.setContentDescription(qf6.a0(null, null, 2131754771, jx2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            pda pdaVar3 = this.q0;
            if (pdaVar3 == null || pdaVar3.getVisibility() != 0) {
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
            pda pdaVar4 = this.q0;
            if (pdaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pdaVar4.getLayoutParams();
                pda pdaVar5 = this.q0;
                if (z3) {
                    f3 = ((-pdaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-pdaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                pda pdaVar6 = this.q0;
                if (pdaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) pdaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                wx1 wx1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (wy1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + wy1Var.getLeft();
                    float translationX2 = wx1Var.getTranslationX() + wx1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    wy1 wy1Var2 = this.F0;
                    wy1Var2.getViewTreeObserver().addOnPreDrawListener(new kz1(this, wy1Var2, translationX, translationX2));
                } else if ((this.U7 || (cw1Var != null && cw1Var.a7() == 0 && cw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    pda pdaVar7 = this.q0;
                    if (pdaVar7 != null) {
                        pdaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    A2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new im(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new lz1(this, z3, f, f8, f7, f6));
                    duration.start();
                    pda pdaVar8 = this.q0;
                    if (pdaVar8 != null) {
                        pdaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    pda pdaVar9 = this.q0;
                    if (pdaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        pdaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    wx1Var.setTranslationX(f5);
                    this.H = f5;
                    A2();
                    pda pdaVar10 = this.q0;
                    if (pdaVar10 != null) {
                        pdaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final void I() {
        yx1 yx1Var;
        cw1 cw1Var;
        if (this.M == null && (yx1Var = this.z2) != null && yx1Var.getRight() != 0 && (cw1Var = this.E3) != null && ok0.d(cw1Var.t8)) {
            SharedPreferences sharedPreferences = ah7.s1(this.R).a4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cw1Var.a(), true)) {
                SharedPreferences.Editor edit = ah7.s1(this.R).a4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + cw1Var.a(), false).apply();
                gk5 gk5Var = new gk5(getContext(), 3);
                this.M = gk5Var;
                gk5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                G1();
                this.M.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, sye.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                gk5 gk5Var2 = this.M;
                gk5Var2.r0 = new ix1(this, (byte) 24);
                gk5Var2.d = 8000L;
                gk5Var2.w();
            }
        }
    }

    public final int I0(int i) {
        if (i == wtb.Uf) {
            i = wtb.Pe;
        }
        stb stbVar = this.K4;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return wtb.w0(null, i, false);
    }

    public final void I1(int i, boolean z, boolean z2) {
        this.d3 = i;
        if (this.e3 == z) {
            return;
        }
        this.e3 = z;
        s2(z2);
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
            y2(this.m7);
        }
        if (this.U7) {
            Y();
            boolean v = v();
            int i3 = this.R;
            if (v) {
                int[] iArr = ah7.s1(i3).W3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = zj5.b(i3, (int) starsPrice, 1);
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
                            i2 = wtb.p7;
                        } else {
                            i2 = wtb.y6;
                        }
                        numberTextView2.setTextColor(I0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sx1(this, (byte) 3));
                }
            }
        }
    }

    public final void J() {
        boolean z;
        wy1 wy1Var = this.F0;
        if ((wy1Var == null || TextUtils.isEmpty(wy1Var.getText())) && !this.o3 && !this.Z3 && !T0()) {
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
                wx1 wx1Var = this.R0;
                Float valueOf = Float.valueOf(wx1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(wx1Var, valueOf);
                wy1 wy1Var2 = this.F0;
                if (wy1Var2 != null) {
                    hashMap.put(wy1Var2, Float.valueOf(wy1Var2.getX()));
                }
            }
        }
    }

    public final boolean J0() {
        if (this.V7 == 3) {
            return true;
        }
        return false;
    }

    public final void J1(defpackage.u87 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J1(u87, boolean, boolean):void");
    }

    public final void J2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J2():void");
    }

    public final void K() {
        cw1 cw1Var = this.E3;
        if (cw1Var == null) {
            return;
        }
        B2(cw1Var.e, cw1Var.t8);
    }

    public final boolean K0() {
        wy1 wy1Var = this.F0;
        if (wy1Var != null && wy1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void K1(u87 u87Var, String str, boolean z, boolean z2) {
        wy1 wy1Var;
        TLRPC.User user;
        bda b;
        String str2;
        if (str != null && getVisibility() == 0 && (wy1Var = this.F0) != null) {
            naa naaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = wy1Var.getText().toString();
                if (u87Var != null && vh3.y(this.F3)) {
                    user2 = ah7.s1(this.S.a).X1(Long.valueOf(u87Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = en4.x(str, "@", mhc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = a10.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                wy1 wy1Var2 = this.F0;
                wy1Var2.setSelection(wy1Var2.getText().length());
                this.G3 = false;
                a02 a02Var = this.O3;
                if (a02Var != null) {
                    a02Var.L0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    n1();
                }
            } else if (this.H0 > 0 && !c()) {
                a02 a02Var2 = this.O3;
                if (a02Var2 != null) {
                    e02 e02Var = this.G0;
                    a02Var2.a1(e02Var, ((ura) e02Var.c).getText(), true);
                }
            } else {
                if (u87Var != null && vh3.y(this.F3)) {
                    user = ah7.s1(this.S.a).X1(Long.valueOf(u87Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = bda.b(en4.x(str, "@", mhc.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = bda.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                cw1 cw1Var = this.E3;
                if (cw1Var != null) {
                    naaVar = cw1Var.X6();
                }
                b.K = naaVar;
                b.O = this.p7;
                this.p7 = 0L;
                this.K0.setEffect(0L);
                t(b);
                dda.B(this.R).q0(b);
            }
        }
    }

    public final void K2() {
        boolean z;
        ey1 ey1Var = this.K0;
        if (ey1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !u1()) {
            z = true;
        } else {
            z = false;
        }
        pw1 pw1Var = this.b6;
        pl.r(pw1Var);
        if (z) {
            pl.f3(pw1Var, 250L);
        } else {
            ey1Var.setIconDimmed(false);
        }
    }

    public final void L() {
        stb stbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        yx1 yx1Var = this.g2;
        wx1 wx1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((stbVar = this.K4) == null ? wtb.I.o() : stbVar.b())) {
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
            this.q7.setColorFilter(new PorterDuffColorFilter(mo2.f(0.2f, -1, I0(wtb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.r7.setAlpha(138);
            this.s7 = true;
            S1(wx1Var, true, this.q7);
            S1(yx1Var, true, this.q7);
            wy1 wy1Var = this.F0;
            if (wy1Var != null && wy1Var.length() == 0) {
                z = true;
            }
            S1(wy1Var, z, this.r7);
        } else if (this.s7) {
            this.s7 = false;
            S1(wx1Var, false, null);
            S1(yx1Var, false, null);
            S1(this.F0, false, null);
        }
    }

    public final void L0() {
        gk5 gk5Var = this.O;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
        gk5 gk5Var2 = this.M;
        if (gk5Var2 != null) {
            gk5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        pl.e3(new ix1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            es7 f = es7.f(this.R);
            int i2 = es7.l2;
            f.n(this, i2);
            es7 f2 = es7.f(this.R);
            int i3 = es7.o2;
            f2.n(this, i3);
            es7 f3 = es7.f(this.R);
            int i4 = es7.p2;
            f3.n(this, i4);
            es7 f4 = es7.f(this.R);
            int i5 = es7.m2;
            f4.n(this, i5);
            es7 f5 = es7.f(this.R);
            int i6 = es7.X5;
            f5.n(this, i6);
            es7 f6 = es7.f(this.R);
            int i7 = es7.n2;
            f6.n(this, i7);
            es7 f7 = es7.f(this.R);
            int i8 = es7.k2;
            f7.n(this, i8);
            es7 f8 = es7.f(this.R);
            int i9 = es7.s;
            f8.n(this, i9);
            es7 f9 = es7.f(this.R);
            int i10 = es7.r2;
            f9.n(this, i10);
            es7 f10 = es7.f(this.R);
            int i11 = es7.t2;
            f10.n(this, i11);
            es7 f11 = es7.f(this.R);
            int i12 = es7.e2;
            f11.n(this, i12);
            es7 f12 = es7.f(this.R);
            int i13 = es7.z0;
            f12.n(this, i13);
            es7 f13 = es7.f(this.R);
            int i14 = es7.K;
            f13.n(this, i14);
            es7 f14 = es7.f(this.R);
            int i15 = es7.n1;
            f14.n(this, i15);
            es7 f15 = es7.f(this.R);
            int i16 = es7.s2;
            f15.n(this, i16);
            es7 f16 = es7.f(this.R);
            int i17 = es7.S2;
            f16.n(this, i17);
            es7 f17 = es7.f(this.R);
            int i18 = es7.Z2;
            f17.n(this, i18);
            es7 f18 = es7.f(this.R);
            int i19 = es7.i5;
            f18.n(this, i19);
            es7 f19 = es7.f(this.R);
            int i20 = es7.R3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            es7.f(this.R).b(this, i2);
            es7.f(this.R).b(this, i3);
            es7.f(this.R).b(this, i4);
            es7.f(this.R).b(this, i5);
            es7.f(this.R).b(this, i6);
            es7.f(this.R).b(this, i7);
            es7.f(this.R).b(this, i8);
            es7.f(this.R).b(this, i9);
            es7.f(this.R).b(this, i10);
            es7.f(this.R).b(this, i11);
            es7.f(this.R).b(this, i12);
            es7.f(this.R).b(this, i13);
            es7.f(this.R).b(this, i14);
            es7.f(this.R).b(this, i15);
            es7.f(this.R).b(this, i16);
            es7.f(this.R).b(this, i17);
            es7.f(this.R).b(this, i18);
            es7.f(this.R).b(this, i19);
            es7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (vh3.y(this.F3)) {
            this.A0 = oe2.q(ah7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        F2(false);
        z2(false);
        P();
        K();
        x2(false);
        if (this.F0 != null) {
            cw1 cw1Var = this.E3;
            if (cw1Var != null && cw1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            G2(z2);
        }
    }

    public final long L2(String str, Runnable runnable) {
        long j;
        ko1 ko1Var;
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
                        H();
                    }
                    ko1Var = new ko1((Object) this, str, (Object) runnable, (byte) 9);
                    if (j > 0 && runnable != null) {
                        ko1Var.run();
                        return j;
                    }
                    pl.f3(ko1Var, j);
                    return j;
                }
            }
            H();
            ko1Var = new ko1((Object) this, str, (Object) runnable, (byte) 9);
            if (j > 0) {
            }
            pl.f3(ko1Var, j);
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

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        u87 u87Var;
        wy1 wy1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        j9d j9dVar;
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
        if (i > pl.M(50.0f) && this.o3 && !pl.E) {
            if (z) {
                this.n3 = i;
                ah7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                ah7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        psa psaVar = this.b2;
        cw1 cw1Var = this.E3;
        if (T0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (cw1Var != null && cw1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) cw1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                mz1 mz1Var = this.w2;
                if (!mz1Var.f) {
                    i2 = Math.min(mz1Var.getKeyboardHeight(), i2);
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
            mz1 mz1Var2 = this.w2;
            if (mz1Var2 != null) {
                mz1Var2.setPanelHeight(i2);
                j9d j9dVar2 = this.J7;
                if (j9dVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((n9d) j9dVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = pl.q.x) || layoutParams.height != i2) && ((j9dVar = this.J7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (j9dVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (psaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        psaVar.requestLayout();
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
                            this.W0.addListener(new sx1(this, (byte) 0));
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
        J();
        if (this.o3 && T0() && this.q4 == null) {
            h2(0, this.U2, true, true);
        } else if (!this.o3 && !T0() && (u87Var = this.b3) != null && this.I3 != u87Var && !J0() && !z() && !org.telegram.ui.ActionBar.e.hasSheets(cw1Var) && (((wy1Var = this.F0) == null || TextUtils.isEmpty(wy1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            hb hbVar = psaVar.I;
            if (hbVar.f) {
                hbVar.j();
            } else {
                hbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !T0()) {
            this.p3 = 0;
            psaVar.requestLayout();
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

    public final void M1(defpackage.u87 r19, defpackage.p87 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(u87, p87, boolean):void");
    }

    public final boolean M2() {
        wy1 wy1Var;
        if (this.T6) {
            return true;
        }
        if (this.s1 && ((wy1Var = this.F0) == null || wy1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        u87 u87Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (r64.g(this.R).e(str, this.B7) > 0 || ((u87Var = this.I3) != null && u87.d3(u87Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        dn0 dn0Var = this.O7;
        if (dn0Var.f != z2) {
            z3 = true;
        }
        dn0Var.a(z2, z);
        ey1 ey1Var = this.K0;
        if (ey1Var != null) {
            ey1Var.y = z2;
            ey1Var.invalidate();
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
                    ah7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Y1(0, true);
                pz1 pz1Var = this.V0;
                if (pz1Var != null) {
                    pz1Var.r(true);
                }
                wy1 wy1Var = this.F0;
                if (wy1Var != null) {
                    wy1Var.requestFocus();
                }
                Z1(false, true, false, true);
                if (this.n4) {
                    Q(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                Y1(0, false);
                this.V0.r(false);
                wy1 wy1Var2 = this.F0;
                if (wy1Var2 != null) {
                    wy1Var2.requestFocus();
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
        i02 i02Var;
        wy1 wy1Var;
        ux1 ux1Var;
        wx1 wx1Var = this.R0;
        if (wx1Var != null) {
            if (this.l3 || ((ux1Var = this.f1) != null && ux1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                w2();
                z2 = false;
            }
            i02 i02Var2 = i02.f;
            i02 i02Var3 = i02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    i02Var = i02.d;
                } else {
                    return;
                }
            } else {
                pz1 pz1Var = this.V0;
                if (pz1Var == null) {
                    currentPage = ah7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = pz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((wy1Var = this.F0) == null || TextUtils.isEmpty(wy1Var.getText())))) {
                    if (currentPage == 1) {
                        i02Var = i02.c;
                    } else {
                        i02Var = i02Var2;
                    }
                } else {
                    i02Var = i02Var3;
                }
            }
            if (!this.A0 && i02Var == i02Var3) {
                i02Var3 = i02Var2;
            } else if (this.b || i02Var == i02Var3) {
                i02Var3 = i02Var;
            }
            wx1Var.j(i02Var3, z2);
            if (i02Var3 == i02Var2 && this.V0 == null) {
                iw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = ah7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    tx3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void N2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || ah7.e1().getBoolean("asr_live_text", true)) {
                wtc wtcVar = this.r1;
                if (wtcVar != null && wtcVar.K && ((b = wtcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        pl.e3(new pw1(this, (byte) 9));
                        return;
                    }
                    wtcVar.k("field: record state " + i, true);
                } else if (wtcVar != null && wtcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        wtcVar.k("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (wtcVar != null) {
                        wtcVar.k("record state " + i, true);
                    }
                } else {
                    pl.e3(new pw1(this, (byte) 9));
                }
            }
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
                ve4.g(e, true);
            }
        }
    }

    public final void O2() {
        if ((this.r1 != null || l9f.a()) && !this.N2 && !this.l1) {
            D0().t();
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
        if (vh3.y(this.F3)) {
            TLRPC.Chat M0 = ah7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            if (oe2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = oe2.s(M0);
            this.z0 = oe2.v(M0);
        } else {
            z = false;
        }
        if (!mka.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (mka.K0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = ah7.e1();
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
        tmc tmcVar = this.g1;
        if (tmcVar != null) {
            tmcVar.a(true);
        }
        gb9 gb9Var = this.i1;
        if (gb9Var != null) {
            gb9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        tmc tmcVar2 = this.g1;
        if (tmcVar2 != null) {
            tmcVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            wy1Var.setAlpha(1.0f);
            this.H = 0.0f;
            A2();
            this.F0.requestFocus();
        }
        ux1 ux1Var = this.f1;
        if (ux1Var != null) {
            ux1Var.setVisibility(8);
        }
        X0();
    }

    public final void P1(CharSequence charSequence, boolean z) {
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            this.G3 = true;
            wy1Var.setText(charSequence);
            this.F0.g(true);
            wy1 wy1Var2 = this.F0;
            wy1Var2.setSelection(wy1Var2.getText().length());
            this.G3 = false;
            a02 a02Var = this.O3;
            if (a02Var != null) {
                a02Var.L0(this.F0.getText(), true, z);
            }
        }
    }

    public final void Q(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q(boolean):void");
    }

    public void Q0(boolean z) {
        if (this.v2 != null && this.U3) {
            ix1 ix1Var = this.W;
            if (ix1Var != null) {
                pl.r(ix1Var);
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
                sy1 sy1Var = this.i4;
                if (i2 > M) {
                    pw1 pw1Var = new pw1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = pw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        j9d j9dVar = this.J7;
                        int i3 = this.s4 - i;
                        if (j9dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, sy1Var, -i3), ObjectAnimator.ofInt(this.V0, sy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(k63.f);
                        animatorSet2.addListener(new v5(this, pw1Var, (byte) 9));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.J7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    wy1 wy1Var = this.F0;
                    if (wy1Var != null) {
                        int selectionStart = wy1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        wy1 wy1Var2 = this.F0;
                        wy1Var2.setText(wy1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    j9d j9dVar2 = this.J7;
                    int i4 = this.s4 - i;
                    if (j9dVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, sy1Var, -i4), ObjectAnimator.ofInt(this.V0, sy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new tw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(k63.f);
                    animatorSet3.addListener(new sx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                j9d j9dVar3 = this.J7;
                if (j9dVar3 != null) {
                    ((n9d) j9dVar3).h(M);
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
        wy1 wy1Var;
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
            int M = pl.M(40.0f);
            pda pdaVar = this.q0;
            if (pdaVar != null && pdaVar.getVisibility() == 0) {
                i = pl.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        o79 o79Var = this.h1;
        if (o79Var != null) {
            o79Var.setTranslationX(f8);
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
        ux1 ux1Var = this.p2;
        ux1Var.setTranslationX(f7);
        this.z1 = f3;
        ux1Var.setAlpha((1.0f - this.y1) * f3);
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
            gb9 gb9Var = this.i1;
            if (gb9Var != null) {
                gb9Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float T1 = pl.T1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(wy1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(T1);
            this.F0.setScaleY(T1);
            this.F0.setHintRightOffset(pl.W1(f3, pl.M(60.0f), 0));
        }
    }

    public final void S() {
        this.Q7 = C(true);
        s0();
        float C = C(false);
        if (this.P7 != C) {
            this.P7 = C;
            e1(C);
        }
    }

    public final boolean S0() {
        if (this.O2 != null) {
            return true;
        }
        return false;
    }

    public final AnimatorSet S2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(k63.g);
        return animatorSet;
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
            ux1 ux1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ux1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = pl.M(9.0f) + i;
            ux1Var.setLayoutParams(layoutParams);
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
        y2(this.m7);
        Q(false);
    }

    public final void U() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            iw6.d0(this.R).U1(cw1Var.a(), cw1Var.N5(cw1Var.F5), "", null, null, null, null, 0L, false, true, null);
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
                ofFloat.addUpdateListener(new tw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(k63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        pb2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        ux1 ux1Var = this.f1;
        if (ux1Var != null) {
            ux1Var.invalidate();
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
        x2(z);
    }

    public final void W() {
        if (this.m2 != null) {
            return;
        }
        yx1 yx1Var = new yx1(this, getContext(), (byte) 2);
        this.m2 = yx1Var;
        ig9 ig9Var = new ig9(getContext());
        this.J2 = ig9Var;
        yx1Var.setImageDrawable(ig9Var);
        ig9 ig9Var2 = this.J2;
        int i = wtb.Nl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        stb stbVar = this.K4;
        uub.x(this, ig9Var2, i, stbVar, mode);
        this.J2.a(2131231503, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        yx1 yx1Var2 = this.m2;
        int i2 = wtb.i6;
        uub.R(yx1Var2, wtb.f0(I0(i2), 1, -1), null, uub.M(i2), stbVar);
        this.m2.setVisibility(8);
        pl.V3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, sye.o(44, 44));
        this.m2.setOnClickListener(new sw1(this, (byte) 19));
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
        i02 i02Var;
        int i;
        String M0;
        String str;
        cy1 cy1Var = this.c1;
        if (cy1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = ah7.e1();
            boolean z3 = false;
            if (vh3.y(this.F3)) {
                TLRPC.Chat M02 = ah7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (oe2.T(M02) && !M02.megagroup) {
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
            i02Var = i02.b;
        } else {
            i02Var = i02.a;
        }
        cy1Var.j(i02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        cy1Var.setContentDescription(qf6.M0(i, null));
        if (k0()) {
            M0 = qf6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = qf6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        c02 c02Var = this.a2;
        if (c02Var != null) {
            c02Var.d(k0());
        }
        cy1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            cq0 cq0Var = new cq0(getContext());
            this.m0 = cq0Var;
            cq0Var.setOnClickListener(new sw1(this, (byte) 10));
            this.n2.addView(this.m0, sye.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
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

    public final void X1(u87 u87Var, rv1 rv1Var, u87 u87Var2) {
        boolean z;
        u87 u87Var3;
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.U7() && this.J3 != u87Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (u87Var != null) {
            if (this.L3 == null && (u87Var3 = this.b3) != this.I3) {
                this.L3 = u87Var3;
            }
            this.I3 = u87Var;
            this.K3 = rv1Var;
            this.J3 = u87Var2;
            if (cw1Var == null || !cw1Var.x4 || cw1Var.m4 != u87Var) {
                J1(u87Var, true, true);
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
        a02 a02Var = this.O3;
        if (a02Var != null) {
            storyItem = a02Var.E0();
        }
        MediaController z2 = MediaController.z();
        u87 threadMessage = getThreadMessage();
        z2.r1 = u87Var;
        z2.s1 = threadMessage;
        z2.t1 = storyItem;
        x2(z);
    }

    public final void Y() {
        if (this.c0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.c0 = numberTextView;
        numberTextView.setVisibility(8);
        this.c0.setTextSize(15);
        this.c0.setTextColor(I0(wtb.y6));
        this.c0.setTypeface(pl.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), sye.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
                pz1 pz1Var = this.V0;
                if (pz1Var != null) {
                    pz1Var.Z();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, (byte) 5));
                this.w0.addListener(new rx1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(k63.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        ey1 ey1Var = new ey1(this, getContext(), this.K4);
        this.u2 = ey1Var;
        ey1Var.setContentDescription(qf6.M0(2131751231, null));
        if (z) {
            d5f.a(this.u2);
        }
        this.o2.addView(this.u2, sye.e(44, 44, 85));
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
                a02 a02Var = this.O3;
                if (a02Var != null) {
                    a02Var.Y0();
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
                sy1 sy1Var = this.i4;
                psa psaVar = this.b2;
                if (z5) {
                    if (z4) {
                        es7.e().k(es7.j1, 1);
                    }
                    int height = psaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - pl.m) - pl.n) - pl.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, pl.M(175.0f) + i);
                    }
                    if (this.J7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    psaVar.requestLayout();
                    if (this.j6) {
                        psaVar.setForeground(new zb1(this));
                    }
                    wy1 wy1Var = this.F0;
                    if (wy1Var != null) {
                        int selectionStart = wy1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        wy1 wy1Var2 = this.F0;
                        wy1Var2.setText(wy1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        j9d j9dVar = this.J7;
                        int i2 = this.s4 - i;
                        if (j9dVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, sy1Var, -i2), ObjectAnimator.ofInt(this.V0, sy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(k63.f);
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
                        animatorSet2.addListener(new sx1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        coVar.d();
                        this.r4 = 0.0f;
                        psaVar.invalidate();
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
                    j9d j9dVar2 = this.J7;
                    if (j9dVar2 != null) {
                        ((n9d) j9dVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        es7.e().k(es7.k1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.J7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, sy1Var, 0), ObjectAnimator.ofInt(this.V0, sy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(k63.f);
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
                        psaVar.invalidate();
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
                        psaVar.requestLayout();
                        psaVar.setForeground(null);
                        psaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    j9d j9dVar3 = this.J7;
                    if (j9dVar3 != null) {
                        ((n9d) j9dVar3).h(i);
                    }
                }
                yx1 yx1Var = this.T0;
                if (yx1Var != null) {
                    if (this.o4) {
                        yx1Var.setContentDescription(qf6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        yx1Var.setContentDescription(qf6.M0(2131754879, "AccDescrExpandPanel"));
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
        pz1 pz1Var = this.V0;
        if (pz1Var != null && pz1Var.d1 != ygc.t0) {
            this.c2.removeView(pz1Var);
            pz1Var = null;
            this.V0 = null;
        }
        if (pz1Var != null) {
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
        pz1 pz1Var2 = new pz1(this, this.E3, z2, context, chatFull, this.b2, z3, this.K4, z4, z);
        this.V0 = pz1Var2;
        pz1Var2.w0 = true;
        if (!this.j6) {
            pz1Var2.updateColors();
        }
        this.V0.I(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.J7 != null) {
            pz1 pz1Var3 = this.V0;
            pz1Var3.x0 = false;
            pz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new tz1(this));
        this.V0.setDragListener(new djc(this));
        pz1 pz1Var4 = this.V0;
        if (pz1Var4 != null) {
            pz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        w();
        K();
    }

    public final void a1(TLRPC.Document document, String str, q87 q87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            a02 a02Var = this.O3;
            if (a02Var != null) {
                e02 e02Var = this.G0;
                a02Var.a1(e02Var, ((ura) e02Var.c).getText(), true);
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
        a02 a02Var2 = this.O3;
        naa naaVar = null;
        if (a02Var2 != null) {
            storyItem = a02Var2.E0();
        } else {
            storyItem = null;
        }
        dda B = dda.B(this.R);
        long j = this.F3;
        u87 u87Var = this.I3;
        u87 threadMessage = getThreadMessage();
        rv1 rv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            naaVar = cw1Var.X6();
        }
        B.t0(document, str, j, u87Var, threadMessage, storyItem, rv1Var, q87Var, z, i, i2, z3, obj, naaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        a02 a02Var3 = this.O3;
        if (a02Var3 != null) {
            a02Var3.w(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        iw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                        int i2 = wtb.Nl;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        stb stbVar = this.K4;
                        uub.s(imageView3, i2, stbVar, mode);
                        this.l2.setImageResource(2131231520);
                        ImageView imageView4 = this.l2;
                        int i3 = wtb.i6;
                        uub.R(imageView4, wtb.f0(I0(i3), 1, -1), null, uub.M(i3), stbVar);
                        if (this.U7) {
                            this.l2.setTranslationX(pl.M(42.0f));
                            this.o2.addView(this.l2, sye.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, sye.o(44, 44));
                        }
                        this.l2.setOnClickListener(new sw1(this, (byte) 1));
                        this.l2.setContentDescription(qf6.M0(2131754917, null));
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
                ofFloat.addUpdateListener(new tw1(this, (byte) 10));
                this.n5.addListener(new rx1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(k63.h);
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
            y2(this.m7);
            if (z3) {
                Q(true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.Vf));
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.Tf));
        hashSet.add(Integer.valueOf(wtb.Sf));
        hashSet.add(Integer.valueOf(wtb.Pe));
    }

    @Override
    public final boolean b() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.M4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        yx1 yx1Var = new yx1(this, getContext(), (byte) 3);
        this.T0 = yx1Var;
        yx1Var.setScaleType(ImageView.ScaleType.CENTER);
        yx1 yx1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(wtb.Nl), false);
        this.u4 = animatedArrowDrawable;
        yx1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        yx1 yx1Var3 = this.T0;
        int i = wtb.i6;
        uub.R(yx1Var3, wtb.f0(I0(i), 1, -1), null, uub.M(i), this.K4);
        this.p2.addView(this.T0, sye.e(44, 44, 85));
        this.T0.setOnClickListener(new sw1(this, (byte) 9));
        this.T0.setContentDescription(qf6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(org.telegram.tgnet.tl.TL_keyboard.KeyboardButton r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.b1(org.telegram.tgnet.tl.TL_keyboard$KeyboardButton):void");
    }

    public final void b2(boolean z, boolean z2) {
        fuc fucVar;
        if (this.J1 && (fucVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                gb9 gb9Var = this.i1;
                float f = 1.0f;
                if (gb9Var != null) {
                    fucVar.c(Math.round(Math.max(1.0f, (gb9Var.w - gb9Var.s) * gb9Var.r)));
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
                    ofFloat.addUpdateListener(new tw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(k63.h);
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
    public final boolean c() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.W7()) {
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
        stb stbVar = this.K4;
        wy1 wy1Var = new wy1(this, context, stbVar);
        this.F0 = wy1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            wy1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new hx1(this));
        cw1 cw1Var = this.E3;
        if (cw1Var != null && cw1Var.getParentLayout() != null && ((ActionBarLayout) cw1Var.getParentLayout()).b) {
            this.F0.setWindowView(cw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (cw1Var != null) {
            encryptedChat = cw1Var.h;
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
        wy1 wy1Var2 = this.F0;
        int inputType = wy1Var2.getInputType() | 147456;
        this.a = inputType;
        wy1Var2.setInputType(inputType);
        x2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, pl.M(9.0f), 0, pl.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        uub.X(this.F0, wtb.Le, stbVar);
        uub.G(this.F0, wtb.Yc, stbVar);
        uub.C(this.F0, wtb.lg, stbVar);
        wy1 wy1Var3 = this.F0;
        int i4 = wtb.Me;
        uub.A(wy1Var3, i4, stbVar);
        uub.D(this.F0, i4, stbVar);
        uub.v(this.F0, wtb.Ne, stbVar);
        uub.y(this.F0, wtb.mg, stbVar);
        wy1 wy1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        ux1 ux1Var = this.n2;
        ux1Var.addView(wy1Var4, 1, d);
        jp9 jp9Var = new jp9(this.R, stbVar, getContext());
        this.r2 = jp9Var;
        jp9Var.setAllowActions(false);
        this.r2.setMaxHeight(pl.M(150.0f));
        this.r2.setMinHeight(pl.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(pl.M(8.0f), pl.M(9.0f), pl.M(8.0f), pl.M(10.0f));
        this.r2.setOnClickListener(new sw1(this, (byte) 13));
        jp9 jp9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        ux1Var.addView(jp9Var2, 2, sye.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new xy1(this));
        this.F0.setOnEditorActionListener(new yy1(this, (byte) 0));
        this.F0.addTextChangedListener(new zy1(this));
        this.F0.addTextChangedListener(new az1(this));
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
        x2(false);
        if (cw1Var == null || !cw1Var.getFragmentBeginToShow()) {
            z = false;
        }
        G2(z);
        if (cw1Var != null) {
            cw1Var.H4(false, false);
        }
        y2(this.m7);
    }

    public final pc c1() {
        pc pcVar = new pc(getContext());
        Drawable drawable = (Drawable) pcVar.b;
        pcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        pl.f3(new oc(pcVar, (byte) 2), 160L);
        return pcVar;
    }

    public final void c2(boolean z) {
        cw1 cw1Var;
        dp3 dp3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (cw1Var = this.E3) != null && !cw1Var.y() && ((dp3Var = this.j1) == null || !dp3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.v6 != z2) {
            if (z2) {
                ah7.s1(this.R).Q1().b();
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
            scaleX.scaleY(f3).setInterpolator(k63.h).setDuration(420L).withEndAction(new yw1(this, z2, (byte) 1)).start();
            if (z2) {
                pc pcVar = this.h2;
                Objects.requireNonNull(pcVar);
                imageView.postDelayed(new oc(pcVar, (byte) 1), 220L);
                gk5 gk5Var = this.N;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    this.N = null;
                }
                if (ah7.e1().getInt("aihintshown", 0) < 3) {
                    gk5 gk5Var2 = new gk5(getContext(), 3);
                    this.N = gk5Var2;
                    gk5Var2.q(true);
                    this.N.u(qf6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + pl.M(4.0f));
                    addView(this.N, sye.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    gk5 gk5Var3 = this.N;
                    gk5Var3.r0 = new ax1(this, gk5Var2, (byte) 1);
                    gk5Var3.d = 4000L;
                    gk5Var3.w();
                    ah7.e1().edit().putInt("aihintshown", ah7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            gk5 gk5Var4 = this.N;
            if (gk5Var4 != null) {
                gk5Var4.f(true);
                this.N = null;
            }
        }
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            wy1Var.addTextChangedListener(textWatcher);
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
        ux1 ux1Var = new ux1(this, getContext(), (byte) 3);
        this.f1 = ux1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        ux1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, sye.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        D2();
        this.h1.setContentDescription(qf6.M0(2131751555, "Delete"));
        o79 o79Var = this.h1;
        int i2 = wtb.i6;
        fg0 f0 = wtb.f0(I0(i2), 1, -1);
        qub M = uub.M(i2);
        stb stbVar = this.K4;
        uub.R(o79Var, f0, null, M, stbVar);
        this.f1.addView(this.h1, sye.c(44.0f, 44));
        this.h1.setOnClickListener(new sw1(this, (byte) 18));
        tmc tmcVar = new tmc(getContext());
        this.g1 = tmcVar;
        tmcVar.setVisibility(4);
        tmc tmcVar2 = this.g1;
        tmcVar2.T = !this.j6;
        tmcVar2.setRoundFrames(true);
        this.g1.setDelegate(new hy1(this, (byte) 0));
        this.f1.addView(this.g1, sye.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(pl.M(14.0f));
        view.b = context.getDrawable(2131232811);
        view.a = wtb.b0(pl.M(5.0f), wtb.w0(null, wtb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        gb9 gb9Var = new gb9(getContext(), stbVar);
        this.i1 = gb9Var;
        this.f1.addView(gb9Var, sye.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        y2(this.m7);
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
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                editable = wy1Var.getText();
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
                SharedPreferences e1 = ah7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    gk5 gk5Var = this.H6;
                    if (gk5Var == null || !gk5Var.W || this.I6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.I6 = z;
                        gk5 gk5Var2 = this.H6;
                        if (gk5Var2 != null) {
                            gk5Var2.f(true);
                            this.H6 = null;
                        }
                        gk5 gk5Var3 = new gk5(getContext(), 3);
                        this.H6 = gk5Var3;
                        gk5Var3.r(13.0f);
                        setHintGlass(gk5Var3);
                        gk5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        gk5Var3.u(pl.U2(qf6.M0(i, null)));
                        addView(gk5Var3, sye.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        v1(gk5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, gk5Var3, (byte) 1));
                        gk5Var3.r0 = new ax1(this, gk5Var3, (byte) 0);
                        gk5Var3.d = 3500L;
                        gk5Var3.w();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ey1 ey1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        yx1 yx1Var;
        long j;
        i02 i02Var;
        int i3;
        int i4 = 0;
        if (i == es7.X5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                p2();
            }
        } else if (i == es7.l4) {
            pz1 pz1Var = this.V0;
            if (pz1Var != null) {
                pz1Var.Q.m1();
            }
            mz1 mz1Var = this.w2;
            if (mz1Var != null) {
                ArrayList arrayList = mz1Var.n;
                while (i4 < arrayList.size()) {
                    ((kr0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                wy1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == es7.k2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    ah7 s1 = ah7.s1(this.S.a);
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
        } else if (i == es7.s) {
            wy1 wy1Var2 = this.F0;
            if (wy1Var2 != null && wy1Var2.isFocused()) {
                pl.v1(this.F0);
            }
        } else {
            int i5 = es7.m2;
            int i6 = es7.n2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == es7.l2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        cy1 cy1Var = this.c1;
                        if (cy1Var != null) {
                            if (booleanValue) {
                                i02Var = i02.a;
                            } else {
                                i02Var = i02.b;
                            }
                            cy1Var.j(i02Var, true);
                        }
                        if (!this.u3) {
                            this.u3 = true;
                            C2(0, true);
                        } else {
                            RecordCircle recordCircle2 = this.C2;
                            if (recordCircle2 != null) {
                                recordCircle2.J = true;
                            }
                        }
                        g02 g02Var = this.Z0;
                        if (g02Var != null) {
                            g02Var.a(this.X1);
                        }
                        c02 c02Var = this.a2;
                        if (c02Var != null) {
                            c02Var.e = false;
                        }
                    }
                } else if (i == es7.o2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.l7 = SystemClock.uptimeMillis() + j;
                    pl.f3(new ix1(this, (byte) 6), j + 16);
                } else if (i == es7.p2) {
                    this.l7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    g02 g02Var2 = this.Z0;
                    if (g02Var2 != null) {
                        g02Var2.a(this.X1);
                    }
                    Q(true);
                    this.u3 = true;
                    C2(0, true);
                } else if (i == es7.r2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.l7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof pkc) {
                            pkc pkcVar = (pkc) obj;
                            this.T3 = pkcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = pkcVar.r;
                            tmc tmcVar = this.g1;
                            if (tmcVar != null) {
                                tmcVar.setVideoPath(str);
                                this.g1.setKeyframes(arrayList2);
                                this.g1.setVisibility(0);
                                this.g1.setMinProgressDiff(1000.0f / ((float) this.T3.r));
                                X0();
                            }
                            C2(3, true);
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
                                long e = ygc.h(this.R).e();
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
                                this.S3 = new u87(ygc.t0, tL_message, false, true);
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
                                if (z && (yx1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    yx1Var.setAlpha(0.0f);
                                    yx1Var.setScaleX(0.0f);
                                    yx1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                gb9 gb9Var = this.i1;
                                String str2 = this.R3;
                                if (!gb9Var.T) {
                                    gb9Var.r = (float) d;
                                    gb9Var.s = f;
                                    gb9Var.w = f2;
                                    gb9Var.x = false;
                                    gb9Var.h.t(pl.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    gb9Var.f.a(false, false);
                                    mlc mlcVar = gb9Var.n;
                                    if (mlcVar == null) {
                                        mlcVar = new mlc();
                                        gb9Var.n = mlcVar;
                                        mlcVar.K = new ap3(gb9Var, (byte) 29);
                                    }
                                    mlcVar.i0(Uri.fromFile(new File(str2)), "other");
                                    gb9Var.i(false);
                                    gb9Var.L = 0;
                                    gb9Var.M = bArr;
                                    Bitmap bitmap = gb9Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        gb9Var.S0 = null;
                                    }
                                    gb9Var.V0 = null;
                                    gb9Var.W0 = false;
                                    gb9Var.P0 = -1;
                                    gb9Var.I0.a();
                                    gb9Var.H0.a();
                                    gb9Var.invalidate();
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
                                C2(3, !z);
                                if (z && ah7.e1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
                                    D0().t();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        a02 a02Var = this.O3;
                        if (a02Var != null) {
                            a02Var.w(null, true, 0, 0, 0L);
                        }
                    }
                } else if (i == es7.t2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == es7.e2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.z().H(this.S3)) {
                        u87 u87Var = MediaController.z().v0;
                        u87 u87Var2 = this.S3;
                        u87Var2.b0 = u87Var.b0;
                        u87Var2.i0 = u87Var.i0;
                    }
                } else if (i == es7.z0) {
                    wx1 wx1Var = this.R0;
                    if (wx1Var != null) {
                        wx1Var.invalidate();
                    }
                } else if (i == es7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !u87.g3(num2.intValue()) && (M0 = ah7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) != null && !oe2.N(M0) && !oe2.h0(M0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == es7.n1) {
                    if (this.S2 != null) {
                        J2();
                    }
                } else if (i == es7.s2) {
                    this.Q3 = null;
                    this.T3 = null;
                    C2(4, true);
                } else if (i == es7.S2) {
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
                        s2(false);
                    }
                } else if (i == es7.Z2) {
                    z2(true);
                } else if (i == es7.i5) {
                    if (this.s2 && (ey1Var = this.K0) != null) {
                        ey1Var.setLocked(!ygc.h(this.R).p());
                    }
                    p0();
                } else if (i == es7.R3) {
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
                            C2(i7, true);
                            return;
                        }
                        return;
                    }
                    C2(2, true);
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gb9 gb9Var;
        pz1 pz1Var = this.V0;
        if (pz1Var != null && pz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, pl.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (gb9Var = this.i1) != null && gb9Var.getTrimProgress() > 0.0f) {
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
        ux1 ux1Var = this.o2;
        if (view != view2 && view != ux1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.L7.f;
            canvas.save();
            if (view == ux1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, boolean z2, int i, int i2) {
        if (this.U7) {
            return;
        }
        rv1 rv1Var = this.K3;
        cw1 cw1Var = this.E3;
        if (rv1Var != null && cw1Var != null && rv1Var.f) {
            cw1Var.tc();
        } else if (c() && i == 0) {
            rj.I(this.D3, cw1Var.a(), new px1(this, document, str, obj, q87Var, z), this.K4);
        } else {
            rj.X(this.R, this.F3, 1, new qx1(this, document, str, q87Var, z2, i, i2, obj, z));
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
        float Q2;
        short s;
        int i6;
        int i7;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i8;
        this.Y5 = false;
        if (this.a2 != null && this.C2 != null && !this.D1 && hc6.e(360928) && this.C2.isShown()) {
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
                float f18 = recordCircle2.K;
                float f19 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, pl.M(10.0f)) * 1.5f) + pl.M(6.0f);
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
                    int I0 = I0(wtb.Uf) | (-16777216);
                    float[] fArr = {-0.24f, -0.17f, -0.11f, -0.06f, -0.02f, 0.03f, 0.08f, 0.13f};
                    int[] iArr4 = new int[8];
                    int i13 = 0;
                    for (int i14 = 8; i13 < i14; i14 = 8) {
                        float f22 = fArr[i13];
                        if (f22 < 0.0f) {
                            f22 = -f22;
                            i8 = -16777216;
                        } else {
                            i8 = -1;
                        }
                        iArr4[i13] = mo2.f(f22, I0, i8);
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
                                iArr6[i16] = R2(i18);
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
                    f1b f1bVar = this.L5;
                    if (f1bVar == null) {
                        f1bVar = new f1b(2400);
                        this.L5 = f1bVar;
                    }
                    f1bVar.a();
                    this.L5.e(false);
                    f1b f1bVar2 = this.L5;
                    f1bVar2.u = iArr4;
                    f1bVar2.t = true;
                    float f23 = 0.12f;
                    if (wtb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    f1bVar2.v = f;
                    float f24 = width;
                    this.L5.U = 0L;
                    float f25 = -pl.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f25, Math.min(f3, f2));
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
                        f23 = 0.2f;
                    }
                    f1b f1bVar3 = this.L5;
                    f1bVar3.T = 0.0f;
                    f1bVar3.S = 0.0f;
                    float f26 = i10;
                    float min = Math.min(1.0f, 1400.0f / f26);
                    float f27 = pl.p;
                    this.R5 = f20;
                    boolean z2 = z;
                    this.S5 = i9 + f20;
                    float[] fArr2 = new float[2400];
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    while (true) {
                        f5 = f24;
                        if (i23 >= i9) {
                            break;
                        }
                        int i26 = 2400;
                        float f28 = 0.3f;
                        if (i24 >= 2400) {
                            break;
                        }
                        float f29 = f18;
                        int i27 = 0;
                        while (i27 < i9 && i24 < i26) {
                            int i28 = iArr3[(i23 * i9) + i27];
                            int i29 = i24;
                            int i30 = i28 >>> 24;
                            if (i30 <= 24) {
                                i7 = i23;
                                f15 = f21;
                            } else {
                                int i31 = i25 + 1;
                                int i32 = i31 * 7;
                                if (Q2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f28) * min) {
                                    i7 = i23;
                                    f15 = f21;
                                    i25 = i31;
                                } else {
                                    float Q22 = Q2(i32 + 11);
                                    float Q23 = Q2(i32 + 12);
                                    float Q24 = Q2(i32 + 14);
                                    float f30 = i27 + f20;
                                    float f31 = Q22 - 0.5f;
                                    i6 = i27;
                                    float f32 = max2;
                                    float f33 = (f31 * f32) + f30;
                                    i7 = i23;
                                    float f34 = Q23 - 0.5f;
                                    float f35 = (f34 * f32) + i23 + f21;
                                    float f36 = this.R5;
                                    f12 = f19;
                                    f13 = f23;
                                    float i33 = Utilities.i((f33 - f36) / (this.S5 - f36), 1.0f, 0.0f);
                                    float f37 = (0.03f * Q24) + (i33 * f13) + 0.04f;
                                    float min2 = (Math.min(f37, 0.09f) * this.M5) + f33;
                                    f14 = f5;
                                    float x = a10.x(f34, 3.0f, f27, f14);
                                    float x2 = a10.x(f31, 2.0f, f27, measuredHeight);
                                    if (z2) {
                                        f17 = U2(min2, f35, x, x2, max3, Q2(i32 + 15));
                                        f15 = f21;
                                        f16 = f20;
                                        this.L5.k(min2, f35, dq1.h(Q22, 0.2f, 0.38f, min2 - x, x), Math.min(f35, measuredHeight) - (((Q24 * 10.0f) + 6.0f) * f27), x, x2, f17, f37, P2(iArr8, R2(i28)));
                                        f1b f1bVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / f17;
                                        f1bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f15 = f21;
                                        f16 = f20;
                                        f17 = zzb.f(i33, 0.16f, 0.92f, (Q2(i32 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f35, dq1.h(Q22, 0.25f, f28, f14 - min2, min2), Math.min(f35, measuredHeight) - (((Q24 * 22.0f) + 8.0f) * f27), x, x2, f17, f37, P2(iArr8, R2(i28)));
                                    }
                                    i24 = i29 + 1;
                                    fArr2[i29] = (f17 * 0.95f) + f37;
                                    i25 = i31;
                                    i27 = i6 + max2;
                                    f5 = f14;
                                    i23 = i7;
                                    f19 = f12;
                                    f23 = f13;
                                    f21 = f15;
                                    f20 = f16;
                                    i26 = 2400;
                                    f28 = 0.3f;
                                }
                            }
                            i6 = i27;
                            f12 = f19;
                            f13 = f23;
                            f16 = f20;
                            f14 = f5;
                            i24 = i29;
                            i27 = i6 + max2;
                            f5 = f14;
                            i23 = i7;
                            f19 = f12;
                            f23 = f13;
                            f21 = f15;
                            f20 = f16;
                            i26 = 2400;
                            f28 = 0.3f;
                        }
                        i23 += max2;
                        f24 = f5;
                        f18 = f29;
                        i24 = i24;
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
                            float f42 = min3;
                            if (i39 > 24) {
                                i35++;
                                int i40 = i35 * 13;
                                if (Q2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f42) {
                                    float Q25 = Q2(i40 + 6);
                                    float Q26 = Q2(i40 + 7);
                                    float Q27 = Q2(i40 + 8);
                                    i = i9;
                                    float f43 = Q25 - 0.5f;
                                    int i41 = i24;
                                    float f44 = max2;
                                    float f45 = (f43 * f44) + f41 + i37;
                                    i2 = i34;
                                    float f46 = Q26 - 0.5f;
                                    float f47 = (f44 * f46) + f38 + i34;
                                    float f48 = f45 - f39;
                                    float f49 = f47 - f40;
                                    i4 = max2;
                                    float sqrt = (float) Math.sqrt((f49 * f49) + (f48 * f48));
                                    if (sqrt < pl.M(1.0f)) {
                                        double d = Q27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f8 = (float) Math.sin(d);
                                        f9 = cos;
                                    } else {
                                        f8 = f49 / sqrt;
                                        f9 = f48 / sqrt;
                                    }
                                    float Q28 = ((Q2(i40 + 9) * 13.0f) + 7.0f) * f27;
                                    if (z2) {
                                        f10 = 0.6f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    float f50 = Q28 * f10;
                                    float f51 = Q27 * 0.05f;
                                    float f52 = f9;
                                    float f53 = f8;
                                    float min4 = (Math.min(f51, 0.09f) * this.M5) + f45;
                                    float x3 = a10.x(f46, 3.0f, f27, f5);
                                    float x4 = a10.x(f43, 2.0f, f27, measuredHeight);
                                    if (z2) {
                                        f7 = max3;
                                        Q2 = U2(min4, f47, x3, x4, max3, Q2(i40 + 10)) * 1.08f;
                                        f11 = f51;
                                        i5 = i35;
                                        this.L5.k(min4, f47, dq1.h(Q25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f47, measuredHeight) - (((Q26 * 10.0f) + 6.0f) * f27), x3, x4, Q2, f11, P2(iArr8, R2(i38)));
                                        f1b f1bVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / Q2;
                                        f1bVar5.f(Math.max(-abs2, Math.min(abs2, f7)));
                                    } else {
                                        f11 = f51;
                                        i5 = i35;
                                        f7 = max3;
                                        Q2 = (Q2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f47, dq1.h(Q25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f47, measuredHeight) - (((Q26 * 22.0f) + 8.0f) * f27), x3, x4, Q2, f11, P2(iArr8, R2(i38)));
                                    }
                                    f1b f1bVar6 = this.L5;
                                    int i42 = f1bVar6.D;
                                    int i43 = ((i42 + s) - 1) % f1bVar6.c;
                                    f1bVar6.x[i43] = f52 * f50;
                                    f1bVar6.y[i43] = f53 * f50;
                                    i3 = i41 + 1;
                                    fArr2[i41] = (Q2 * 0.95f) + f11;
                                    i37 += i4;
                                    max3 = f7;
                                    min3 = f42;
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
                            min3 = f42;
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
                    float f54 = i24;
                    this.U5 = fArr2[Math.min(i45, (int) (0.72f * f54))] * 1000.0f;
                    float f55 = fArr2[Math.min(i45, (int) (f54 * 0.95f))] * 1000.0f;
                    this.V5 = f55;
                    float f56 = this.U5;
                    this.W5 = (Math.max(60.0f, f55 - f56) * 0.7f) + f56;
                    this.O5 = createBitmap;
                    this.P5 = f41;
                    this.Q5 = f38;
                    this.T5 = 0.0f;
                    if (z2) {
                        this.L5.U = this.N5;
                    }
                    this.X5 = true;
                    RecordCircle recordCircle3 = this.C2;
                    recordCircle3.P = true;
                    recordCircle3.invalidate();
                    c02 c02Var = this.a2;
                    c02Var.getClass();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!c02Var.c && !c02Var.e) {
                        if (c02Var.f) {
                            f6 = c02Var.a;
                        } else {
                            long j = c02Var.H;
                            if (j < 0) {
                                j = uptimeMillis;
                            }
                            f6 = c02.a(uptimeMillis - j);
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    c02Var.s = pl.T1(0.85f, 1.0f, f6) * pl.M(5.0f);
                    c02Var.n = true;
                    if (c02Var.G) {
                        uptimeMillis -= 240;
                    }
                    c02Var.r = uptimeMillis;
                    c02Var.y = 0.0f;
                    c02Var.x = 0.0f;
                    c02Var.w = 0.0f;
                    c02Var.c = false;
                    c02Var.d.stop();
                    c02Var.g().P(true, 0.0f);
                    c02Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    w2();
                    float f57 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f57);
                    ofFloat.setDuration(f57);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new uw1(this, this.a2, pl.M(3.0f) + pl.M(12.0f), this.C2));
                    ofFloat.addListener(new rx1(this));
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
        cw1 cw1Var = this.E3;
        if (cw1Var != null && oe2.V(cw1Var.e)) {
            c41.b0(cw1Var).f(ah7.s1(this.R).n4.r1.f(), new pw1(this, (byte) 14)).j();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        psa psaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            psaVar.addView(this.D2, sye.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        psaVar.addView(this.C2, sye.e(-1, -2, 80));
    }

    public final void f1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        wtc wtcVar = this.r1;
        if (wtcVar != null) {
            wtcVar.k("destroy", true);
            ztc ztcVar = wtcVar.h;
            if (ztcVar != null) {
                pl.D2(ztcVar);
                wtcVar.h = null;
            }
            otc otcVar = wtcVar.L;
            if (otcVar != null) {
                pl.D2(otcVar);
                wtcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.b0(this.q1);
        }
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            DictationAsr.b0(dp3Var.n0);
            dp3Var.o();
            jq3 jq3Var = dp3Var.F;
            if (jq3Var != null) {
                jq3Var.a();
            }
            pb2 pb2Var = dp3Var.b0;
            if (pb2Var != null) {
                pb2Var.f = null;
            }
            pl.D2(dp3Var.s);
            pl.D2(dp3Var.w);
            this.j1 = null;
        }
        gb9 gb9Var = this.i1;
        if (gb9Var != null) {
            gb9Var.T = true;
            mlc mlcVar = gb9Var.n;
            if (mlcVar != null) {
                mlcVar.t0(false);
                gb9Var.n.l0();
                gb9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            iw6 d0 = iw6.d0(this.R);
            long j2 = this.F3;
            cw1 cw1Var = this.E3;
            if (cw1Var != null && cw1Var.x4) {
                j = cw1Var.c();
            } else {
                j = 0;
            }
            gb9 gb9Var2 = this.i1;
            if (gb9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = gb9Var2.getAudioLeft();
            }
            float f = audioLeft;
            gb9 gb9Var3 = this.i1;
            if (gb9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = gb9Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        es7.f(this.R).n(this, es7.l2);
        es7.f(this.R).n(this, es7.o2);
        es7.f(this.R).n(this, es7.p2);
        es7.f(this.R).n(this, es7.m2);
        es7.f(this.R).n(this, es7.X5);
        es7.f(this.R).n(this, es7.n2);
        es7.f(this.R).n(this, es7.k2);
        es7.f(this.R).n(this, es7.s);
        es7.f(this.R).n(this, es7.r2);
        es7.f(this.R).n(this, es7.t2);
        es7.f(this.R).n(this, es7.e2);
        es7.f(this.R).n(this, es7.z0);
        es7.f(this.R).n(this, es7.K);
        es7.f(this.R).n(this, es7.n1);
        es7.f(this.R).n(this, es7.s2);
        es7.f(this.R).n(this, es7.S2);
        es7.f(this.R).n(this, es7.Z2);
        es7.f(this.R).n(this, es7.i5);
        es7.f(this.R).n(this, es7.R3);
        es7.e().n(this, es7.l4);
        pz1 pz1Var = this.V0;
        if (pz1Var != null) {
            pz1Var.z();
        }
        pw1 pw1Var = this.I0;
        if (pw1Var != null) {
            pl.r(pw1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            pl.e3(new m9(this.D3, (byte) 1));
        }
        psa psaVar = this.b2;
        if (psaVar != null) {
            psaVar.setDelegate(null);
        }
        ly1 ly1Var = this.r0;
        if (ly1Var != null) {
            ly1Var.e = false;
            ly1Var.dismiss();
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
            this.n2.addView(this.e1, sye.c(44.0f, -1));
            this.e1.setOnTouchListener(new p8((byte) 28));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, sye.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(pl.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            c02 c02Var = new c02(this, getContext());
            this.a2 = c02Var;
            linearLayout2.addView(c02Var, sye.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new sw1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            g02 g02Var = new g02(this, getContext());
            this.Z0 = g02Var;
            linearLayout3.addView(g02Var, sye.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, sye.e(-1, -1, 16));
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

    public gw1 getBotWebViewButton() {
        if (this.l0 == null) {
            gw1 gw1Var = new gw1(getContext());
            this.l0 = gw1Var;
            gw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, sye.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return 0;
        }
        return wy1Var.getSelectionStart();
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
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) wy1Var.getLayoutParams()).bottomMargin - pl.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return null;
        }
        return wy1Var.getText();
    }

    public u87 getEditingMessageObject() {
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
        g02 g02Var = this.Z0;
        if (g02Var != null && g02Var.a) {
            return g02Var.d;
        }
        return 0L;
    }

    public u87 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return pl.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wy1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(pl.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return 0;
        }
        try {
            return wy1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            ve4.g(e, true);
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

    public fb7 getSendMessageSuggestionParams() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            return cw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            return cw1Var.j7();
        }
        return 0L;
    }

    public pda getSenderSelectView() {
        return this.q0;
    }

    public psa getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((ura) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            return cw1Var.getMessagesController().M1(cw1Var.a());
        }
        return ah7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = iw6.d0(ygc.t0).Y(charSequenceArr, true, true);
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

    public nbc getTrendingStickersAlert() {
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
            int i = wtb.Nl;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            stb stbVar = this.K4;
            uub.x(this, mutate, i, stbVar, mode);
            uub.x(this, mutate2, wtb.ag, stbVar, mode);
            qo2 qo2Var = new qo2(mutate, mutate2);
            fy1 fy1Var = new fy1(this, getContext());
            this.y2 = fy1Var;
            fy1Var.setImageDrawable(qo2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(qf6.M0(2131745561, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            fy1 fy1Var2 = this.y2;
            int i2 = wtb.i6;
            uub.R(fy1Var2, wtb.f0(I0(i2), 1, -1), null, uub.M(i2), stbVar);
            this.n2.addView(this.y2, 2, sye.e(44, 44, 85));
            this.y2.setOnClickListener(new sw1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h1() {
        this.Y2 = true;
        wtc wtcVar = this.r1;
        if (wtcVar != null) {
            wtcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        ly1 ly1Var = this.r0;
        if (ly1Var != null) {
            ly1Var.e = false;
            ly1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        ix1 ix1Var = new ix1(this, (byte) 9);
        this.j7 = ix1Var;
        pl.f3(ix1Var, 500L);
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
            gy1 gy1Var = this.M4;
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
                    mz1 mz1Var = this.w2;
                    if (mz1Var != null && mz1Var.getVisibility() != 8) {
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
                    pz1 pz1Var = this.V0;
                    if (pz1Var != null && pz1Var.getVisibility() != 8) {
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
                    ah7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = ah7.d1().getInt("kbd_height", pl.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = ah7.d1().getInt("kbd_height_land3", pl.M(f));
                    this.n3 = i5;
                }
                Point point = pl.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                cw1 cw1Var = this.E3;
                if (cw1Var != null && cw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) cw1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                mz1 mz1Var2 = this.w2;
                if (mz1Var2 != null) {
                    mz1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.J7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!pl.E) {
                    pl.v1(this.F0);
                }
                psa psaVar = this.b2;
                if (psaVar != null) {
                    this.p3 = i5;
                    psaVar.requestLayout();
                    N1(true, true);
                    s2(true);
                    k1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        ix1 ix1Var = new ix1(this, (byte) 0);
                        if (this.w) {
                            this.x = ix1Var;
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
                            this.W0.addListener(new v5(this, ix1Var, (byte) 12));
                            pl.f3(gy1Var, 50L);
                            coVar.d();
                        }
                        requestLayout();
                    }
                }
                j9d j9dVar = this.J7;
                if (j9dVar != null) {
                    ((n9d) j9dVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                pz1 pz1Var2 = this.V0;
                if (pz1Var2 != null) {
                    if (i == 2 && !pl.D && !pl.E) {
                        this.v4 = false;
                        a02 a02Var = this.O3;
                        if (a02Var != null) {
                            a02Var.n(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        pz1Var2.setShowing(false);
                        jx1 jx1Var = new jx1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            j9d j9dVar2 = this.J7;
                            pz1 pz1Var3 = this.V0;
                            if (j9dVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(pz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(pz1Var3, property, pz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            coVar.d();
                            this.W0.addListener(new v5(this, jx1Var, (byte) 13));
                        } else {
                            z3 = false;
                            this.x = jx1Var;
                        }
                        pl.f3(gy1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        a02 a02Var2 = this.O3;
                        if (a02Var2 != null) {
                            a02Var2.n(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    }
                    this.X0 = z5;
                }
                mz1 mz1Var3 = this.w2;
                if (mz1Var3 != null && mz1Var3.getVisibility() == 0) {
                    if (i != 2 || pl.D || pl.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            j9d j9dVar3 = this.J7;
                            mz1 mz1Var4 = this.w2;
                            if (j9dVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(mz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(mz1Var4, property, mz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(hb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new uz1(this, i, b));
                            coVar.d();
                            pl.f3(gy1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    ah7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                s2(true);
                j9d j9dVar4 = this.J7;
                if (j9dVar4 != null) {
                    ((n9d) j9dVar4).i(z2);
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
            x2(z4);
            J();
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        iw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        pz1 pz1Var = this.V0;
        if (pz1Var != null && document != null) {
            boolean isEmpty = pz1Var.j1.isEmpty();
            pz1Var.X();
            if (isEmpty) {
                pz1Var.Y(false);
            }
        }
    }

    public final void i0() {
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new pc0((stb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(pl.M(28.0f));
            paint.setStrokeWidth(pl.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(qf6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new sw1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, sye.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        wy1 wy1Var;
        this.Y2 = false;
        if (ah7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                pl.f3(new ix1(this, (byte) 3), jArr[i]);
            }
        }
        ix1 ix1Var = this.j7;
        if (ix1Var != null) {
            pl.r(ix1Var);
            this.j7 = null;
        }
        if (!J0() || !z()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                a02 a02Var = this.O3;
                if (a02Var != null) {
                    a02Var.W0();
                }
                if (this.G2 == 0 && (wy1Var = this.F0) != null) {
                    wy1Var.requestFocus();
                }
                pl.G3(this.F0);
                if (!pl.D && !this.o3 && !pl.E) {
                    this.Z3 = true;
                    gy1 gy1Var = this.g4;
                    pl.r(gy1Var);
                    pl.f3(gy1Var, 100L);
                }
            }
        }
    }

    public final void i2() {
        a02 a02Var = this.O3;
        if ((a02Var == null || !a02Var.f()) && vh3.y(this.F3)) {
            TLRPC.Chat M0 = ah7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            c41 b0 = c41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (oe2.p(M0)) {
                sb.append(qf6.M0(2131745320, null));
            }
            if (oe2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745317, null));
            }
            if (oe2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745318, null));
            }
            if (oe2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745321, null));
            }
            if (oe2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745322, null));
            }
            if (oe2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745316, null));
            }
            if (oe2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745319, null));
            }
            if (oe2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.M0(2131745323, null));
            }
            b0.G(2131624115, 3, qf6.a0("SendPlainTextRestrictionHint", null, 2131745305, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        pz1 pz1Var = this.V0;
        int i = pz1Var.d1;
        iw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = pz1Var.k1.isEmpty();
        pz1Var.k1 = iw6.d0(i).j0(0, true);
        k44 k44Var = pz1Var.z0;
        if (k44Var != null) {
            k44Var.f();
        }
        if (isEmpty) {
            pz1Var.Y(false);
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
        cw1 cw1Var;
        dp3 dp3Var = this.j1;
        boolean z3 = true;
        if (dp3Var != null && dp3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (cw1Var = this.E3) != null && !cw1Var.y() && this.O2 == null)) {
            ah7.s1(this.R);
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(k63.h);
        if (!z2 && !this.x6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new yw1(this, z3, (byte) 2)).start();
    }

    public final void k(boolean z) {
        cw1 cw1Var;
        if (this.B6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.B6, true);
            this.B6 = -1;
        }
        gy1 gy1Var = this.E6;
        if (gy1Var != null) {
            pl.r(gy1Var);
            this.E6 = null;
        }
        this.C6 = false;
        lc lcVar = this.z6;
        if (lcVar != null) {
            lcVar.e(false);
        }
        m();
        if (z && (cw1Var = this.E3) != null) {
            c41.b0(cw1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        a02 a02Var = this.O3;
        if (a02Var != null) {
            a02Var.C1(height);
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
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || ah7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        gk5 gk5Var = new gk5(getContext(), 3);
        this.O = gk5Var;
        gk5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(qf6.a0(null, null, 2131744059, lr4.i(this.R, this.F3)));
        this.O.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - pl.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, sye.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        gk5 gk5Var2 = this.O;
        gk5Var2.r0 = new ix1(this, (byte) 2);
        gk5Var2.d = 8000L;
        gk5Var2.w();
        ah7.e1().edit().putInt("channelsuggesthint2", ah7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final long l() {
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            return cw1Var.a();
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
        ah7.e1().edit().putInt("aihintshown", 3).apply();
        ah7.s1(this.R).Q1().b();
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            j = cw1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.j1(this.t2);
                b1Var.b2 = new mx1(this, (byte) 1);
                nx1 nx1Var = new nx1(this, j, (byte) 0);
                b1Var.c2 = j;
                b1Var.f2 = nx1Var;
                b1Var.show();
                return;
            }
            return;
        }
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return;
        }
        m1(wy1Var.getText(), new mx1(this, (byte) 2));
    }

    public final void l2() {
        m2(true, false);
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

    public final void m1(CharSequence charSequence, qic qicVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            j = cw1Var.a();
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
        b1Var.G0 = new ox1(this, z, (byte) 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new ix1(this, (byte) 23);
        b1Var.a2 = new y0(this, qicVar, (byte) 29);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.i1(j, z2, new nx1(this, j, (byte) 1));
        b1Var.show();
    }

    public final void m2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            ux1 ux1Var = this.f1;
            if ((ux1Var == null || ux1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !T0()) {
                n1();
                ix1 ix1Var = this.W;
                if (ix1Var != null) {
                    pl.r(ix1Var);
                }
                ix1 ix1Var2 = new ix1(this, (byte) 18);
                this.W = ix1Var2;
                pl.f3(ix1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.M7.a(true, z);
                if (z3) {
                    wy1 wy1Var = this.F0;
                    if (wy1Var != null) {
                        wy1Var.requestFocus();
                    }
                    n1();
                    return;
                }
                return;
            }
            return;
        }
        ux1 ux1Var2 = this.f1;
        if ((ux1Var2 == null || ux1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            n1();
        }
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
            C2(2, true);
            this.D1 = false;
            pl.f3(new ix1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public void n1() {
        if ((!J0() || !z()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            a02 a02Var = this.O3;
            if (a02Var != null) {
                a02Var.W0();
            }
            wy1 wy1Var = this.F0;
            if (wy1Var != null && !pl.G3(wy1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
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
        ofFloat2.setInterpolator(k63.h);
        ofFloat2.setDuration(250L);
        boolean z = mka.a;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        O2();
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof d02) && SystemClock.uptimeMillis() > this.H1) {
            d02 d02Var = (d02) getSendButtonInternal();
            d02Var.q0.e(true, 0.0f);
            d02Var.invalidate();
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
        wy1 wy1Var;
        j0();
        dp3 dp3Var = this.j1;
        boolean z = true;
        if (dp3Var != null && dp3Var.p0 && dp3Var.r == 1) {
            dp3Var.w();
        }
        wy1 wy1Var2 = this.F0;
        if (wy1Var2 != null && wy1Var2.length() > 0) {
            tx1 tx1Var = this.N4;
            tx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = tx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.w2();
            if (this.B0) {
                f = 0.5f;
            }
            tx1 tx1Var2 = this.P4;
            tx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = tx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.w2();
        }
        if (!this.u3 || (wy1Var = this.F0) == null || wy1Var.length() <= 0) {
            z = false;
        }
        this.Y6 = z;
        try {
            n0();
            this.Y6 = false;
            wx1 wx1Var = this.R0;
            if (wx1Var != null) {
                wx1Var.invalidate();
            }
        } catch (Throwable th) {
            this.Y6 = false;
            throw th;
        }
    }

    public final void o1() {
        int i;
        if (!J0() || !z()) {
            cw1 cw1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(cw1Var)) {
                if (!pl.D && !pl.E && ((cw1Var == null || !cw1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                h2(i, 0, true, true);
                a02 a02Var = this.O3;
                if (a02Var != null) {
                    a02Var.W0();
                }
                wy1 wy1Var = this.F0;
                if (wy1Var != null) {
                    wy1Var.requestFocus();
                }
                pl.G3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!pl.D && !this.o3 && !pl.E) {
                    if (cw1Var == null || !cw1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        pz1 pz1Var = this.V0;
                        if (pz1Var != null) {
                            pz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        gy1 gy1Var = this.g4;
                        pl.r(gy1Var);
                        pl.f3(gy1Var, 100L);
                    }
                }
            }
        }
    }

    public final boolean o2() {
        TLRPC.EncryptedChat encryptedChat;
        cw1 cw1Var = this.E3;
        if (cw1Var != null) {
            encryptedChat = cw1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && pl.X0(encryptedChat.layer) < 101) {
            return false;
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ly1 ly1Var = this.r0;
        if (ly1Var != null) {
            ly1Var.e = false;
            ly1Var.dismiss();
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
        ty1 ty1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.z7 != -1 && (ty1Var = this.n0) != null) {
            w86 w86Var = (w86) ty1Var.c.getLayoutManager();
            if (w86Var != null) {
                w86Var.g1(this.z7, this.A7);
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
        ux1 ux1Var = this.o2;
        int measuredHeight = ux1Var.getMeasuredHeight();
        cq0 cq0Var = this.m0;
        ImageView imageView2 = this.S0;
        wx1 wx1Var = this.R0;
        if (cq0Var != null && cq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wx1Var.getLayoutParams();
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
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) wy1Var.getLayoutParams();
                int M3 = pl.M(57.0f);
                cq0 cq0Var4 = this.m0;
                if (cq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = cq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            jp9 jp9Var = this.r2;
            if (jp9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) jp9Var.getLayoutParams();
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
            pda pdaVar = this.q0;
            if (pdaVar != null && pdaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) wx1Var.getLayoutParams()).leftMargin = pl.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pl.M(7.0f) + i3;
                }
                wy1 wy1Var2 = this.F0;
                if (wy1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) wy1Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i3;
                }
                jp9 jp9Var2 = this.r2;
                if (jp9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) jp9Var2.getLayoutParams()).leftMargin = pl.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) wx1Var.getLayoutParams()).leftMargin = pl.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = pl.M(3.0f);
                }
                wy1 wy1Var3 = this.F0;
                if (wy1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) wy1Var3.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
                jp9 jp9Var3 = this.r2;
                if (jp9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) jp9Var3.getLayoutParams()).leftMargin = pl.M(50.0f);
                }
            }
        }
        t2();
        super.onMeasure(i, i2);
        gw1 gw1Var = this.l0;
        if (gw1Var != null) {
            cq0 cq0Var6 = this.m0;
            if (cq0Var6 != null) {
                gw1Var.setMeasuredButtonWidth(cq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - pl.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && ux1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + ux1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(k63.h).setDuration(420L).start();
            }
            gk5 gk5Var = this.N;
            if (gk5Var != null) {
                gk5Var.setTranslationY((gk5Var.getTranslationY() + ux1Var.getMeasuredHeight()) - measuredHeight);
                op8.t(this.N.animate().translationY(0.0f), k63.h, 420L);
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
        tmc tmcVar = this.g1;
        if (tmcVar != null) {
            ArrayList arrayList = tmcVar.w;
            if (tmcVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            qmc qmcVar = tmcVar.x;
            if (qmcVar != null) {
                qmcVar.cancel(true);
                tmcVar.x = null;
            }
            tmcVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        o79 o79Var;
        o79 o79Var2;
        o79 o79Var3 = this.h1;
        if (o79Var3 != null && o79Var3.getAnimatedDrawable() == this.D5) {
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
                this.h1.setPivotX(o79Var.getWidth() / 2.0f);
                this.h1.setPivotY((o79Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + pl.M(3.0f);
                    gb9 gb9Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    f1b f1bVar = gb9Var.I0;
                    f1bVar.S = sin;
                    f1bVar.T = cos;
                    gb9Var.invalidate();
                }
            }
        }
    }

    public final void p0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            dp3 dp3Var = this.j1;
            if (dp3Var == null || !dp3Var.q()) {
                if (this.A0 && !this.U7 && mpe.a(getContext())) {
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
        boolean z;
        ey1 ey1Var = this.K0;
        if (ey1Var != null) {
            if (nc.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            lc lcVar = this.z6;
            if (lcVar == null) {
                if (z) {
                    lcVar = new lc(ey1Var);
                    this.z6 = lcVar;
                    ey1Var.h0 = lcVar;
                    ey1Var.j0 = this;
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
        ofFloat.addUpdateListener(new tw1(this, (byte) 8));
        this.W6.setDuration(220L);
        this.W6.setInterpolator(k63.g);
        this.W6.start();
    }

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        cw1 cw1Var;
        if (this.F0 != null && (cw1Var = this.E3) != null) {
            ah7.s1(this.R);
            boolean z = e21.a;
            hm9 hm9Var = new hm9(str);
            hm9Var.h = charSequence;
            hm9Var.n = charSequence2;
            hm9Var.setResourceProvider(this.K4);
            hm9Var.K = cw1Var;
            hm9Var.s = cw1Var.U;
            hm9Var.w = cw1Var.a0;
            hm9Var.M = new pw1(this, (byte) 18);
            hm9Var.L = new pw1(this, (byte) 19);
            cw1Var.presentFragment(hm9Var);
        }
    }

    public final void q2() {
        float f;
        yx1 yx1Var = this.g2;
        if (yx1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.D7;
        ey1 ey1Var = this.K0;
        if (ey1Var != null) {
            f = ey1Var.getAlpha() * (-a10.d(56.0f, ey1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        yx1Var.setTranslationX(f2 + f);
    }

    public final void r(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        l79 l79Var;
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
        tmc tmcVar = this.g1;
        if (tmcVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tmcVar.getLayoutParams();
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
        o79 o79Var = this.h1;
        if (o79Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) o79Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    l79 l79Var2 = new l79(2131623977, pl.M(28.0f), pl.M(28.0f), false, null);
                    this.D5 = l79Var2;
                    l79Var2.F(true);
                }
                l79Var = this.D5;
            } else {
                l79Var = this.E5;
            }
            if (l79Var != null && this.h1.getAnimatedDrawable() != l79Var) {
                this.h1.setAnimation(l79Var);
                if (l79Var == this.D5) {
                    z3 = false;
                }
                l79Var.p0 = z3;
                D2();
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
        ux1 ux1Var = this.f1;
        if (z2) {
            i3 = pl.M(44.0f);
        } else {
            i3 = 0;
        }
        ux1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new iy1(this));
            if (this.S1 == null) {
                fuc fucVar = new fuc(getContext(), this.K4, new jy1(this));
                this.S1 = fucVar;
                this.f1.addView(fucVar, sye.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            b2(false, false);
            U1(z);
            pl.r(scVar);
            pl.f3(scVar, 700L);
            return;
        }
        U1(false);
        this.i1.setNewStyleDelegate(null);
        fuc fucVar2 = this.S1;
        if (fucVar2 != null) {
            this.f1.removeView(fucVar2);
            this.S1 = null;
        }
    }

    public final boolean r0() {
        dp3 dp3Var;
        wy1 wy1Var;
        if (!this.d7) {
            if (this.l1 && (dp3Var = this.j1) != null && dp3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (wy1Var = this.F0) != null && wy1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1() {
        pw1 pw1Var = new pw1(this, (byte) 3);
        if (!p5f.b(this.R, this.F3) && !ah7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            rj.n(this.E3, ah7.s1(this.R).X1(Long.valueOf(this.F3)), new lk1(this, pw1Var, (byte) 24), new pw1(this, (byte) 4));
            return;
        }
        pw1Var.run();
    }

    public final void r2() {
        float f;
        int i;
        q2();
        kub kubVar = this.e2;
        if (kubVar != null) {
            kubVar.setTranslationX(this.E + this.y + this.D7);
            if (SystemClock.uptimeMillis() < this.C7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            kubVar.setAlpha(f);
            if (kubVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            kubVar.setVisibility(i);
            yx1 yx1Var = this.g2;
            if (yx1Var != null && this.l6) {
                yx1Var.setAlpha(this.k2 * this.G);
            }
        }
        fy1 fy1Var = this.y2;
        if (fy1Var != null) {
            fy1Var.setTranslationX(fy1Var.a);
        }
    }

    public final void s(float f) {
        float f2;
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        if (this.B0) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        this.n = T2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = pl.T1(0.55f, 1.0f, a10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        w2();
        this.R0.setRotation((1.0f - k63.h.getInterpolation(i)) * (-20.0f));
    }

    public final void s0() {
        float f;
        pb2 F0;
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

    public final void s2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.s2(boolean):void");
    }

    public void setAdjustPanLayoutHelper(hb hbVar) {
        this.V = hbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(bm6 bm6Var) {
        H1(bm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            A2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        yx1 yx1Var = this.m2;
        if (yx1Var != null) {
            yx1Var.setTranslationX(f);
        }
    }

    public void setButtons(u87 u87Var) {
        J1(u87Var, true, true);
    }

    public void setCaption(String str) {
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            wy1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        pz1 pz1Var = this.V0;
        if (pz1Var != null) {
            pz1Var.setChatInfo(chatFull);
        }
        e02 e02Var = this.G0;
        if (e02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            e02Var.b = z;
            e02Var.invalidate();
        }
        if (oe2.i0(chatFull)) {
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

    public void setDelegate(a02 a02Var) {
        this.O3 = a02Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        x2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new sw1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(qf6.M0(2131751311, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k63.f).start();
            this.d0 = ah7.s1(this.S.a).t1();
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                textPaint = wy1Var.getPaint();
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
            this.R2 = B();
            F1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.Q0.setVisibility(8);
            this.a1.setVisibility(8);
            kub kubVar = this.e2;
            if (kubVar != null) {
                kubVar.setVisibility(8);
            }
            yx1 yx1Var = this.g2;
            if (yx1Var != null) {
                this.k2 = 0.0f;
                yx1Var.setAlpha(0.0f);
                yx1Var.setScaleX(0.5f);
                yx1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            fy1 fy1Var = this.y2;
            if (fy1Var != null) {
                fy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.p7 = j;
        ey1 ey1Var = this.K0;
        if (ey1Var != null) {
            ey1Var.setEffect(j);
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
                    pw1 pw1Var = new pw1(this, (byte) 26);
                    this.H2 = pw1Var;
                    pl.f3(pw1Var, 600L);
                    return;
                }
                return;
            }
            wy1 wy1Var = this.F0;
            if (wy1Var != null && wy1Var.isFocused()) {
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

    public void setInAppInsetsController(j9d j9dVar) {
        this.J7 = j9dVar;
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
            onLongClickListener = new lx1(this, (byte) 0);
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
        ah7.s1(this.R);
        boolean z = e21.a;
        this.t2 = richMessage;
        E2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            g02 g02Var = this.Z0;
            if (g02Var != null) {
                g02Var.setExternalFrameClock(z);
            }
            c02 c02Var = this.a2;
            if (c02Var != null) {
                c02Var.f = z;
                System.currentTimeMillis();
                c02Var.h = -1L;
                c02Var.invalidate();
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
        wy1 wy1Var = this.F0;
        if (wy1Var == null) {
            return;
        }
        wy1Var.setSelection(i, wy1Var.length());
    }

    public void setSideButtonsForAttach(x02 x02Var) {
        kub kubVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        x02 x02Var2 = this.K7;
        if (x02Var2 != x02Var) {
            if (x02Var2 != null) {
                x02Var2.e(0, false, true);
            }
            this.K7 = x02Var;
            yx1 yx1Var = this.g2;
            if (yx1Var != null && (kubVar = this.e2) != null && kubVar.getVisibility() != 0) {
                if (x02Var != null && R0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (x02Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (x02Var != null) {
                    if (z && !M2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    x02Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = yx1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(k63.h).setDuration(320L);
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
        this.t6 = z;
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            wy1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(dw6 dw6Var) {
        TL_stories.StoryItem storyItem;
        File file;
        String str;
        if (dw6Var != null) {
            boolean z = dw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            a02 a02Var = this.O3;
            if (a02Var != null) {
                storyItem = a02Var.E0();
            } else {
                storyItem = null;
            }
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            u87 u87Var = this.I3;
            u87 threadMessage = getThreadMessage();
            naa naaVar = null;
            int i2 = this.v3;
            cw1 cw1Var = this.E3;
            if (cw1Var != null) {
                naaVar = cw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            fb7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            vq3 vq3Var = z2.N1;
            if (z2.I1) {
                s30 s30Var = z2.G1;
                if (s30Var != null && s30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = dw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = u87Var;
                    z2.s1 = threadMessage;
                    z2.t1 = storyItem;
                    z2.u1 = naaVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    es7.f(z2.i1).k(es7.o2, new Object[0]);
                    es7.f(z2.i1).k(es7.r2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(dw6Var.h), Float.valueOf(dw6Var.i));
                    return;
                } else if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            vq3Var.a(z2.M1);
            vq3Var.b(new er6(z2, i2, dw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, u87Var, storyItem));
        }
    }

    public final void t(bda bdaVar) {
        a02 a02Var = this.O3;
        if (a02Var != null) {
            bdaVar.H = a02Var.E0();
            bdaVar.J = this.O3.J();
        }
    }

    public final boolean t0() {
        if (DictationAsr.J() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!l9f.a() || !ah7.e1().getBoolean("design_voice_live_field", true)) {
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

    public final void t2() {
        int d;
        w86 w86Var;
        int K0;
        View m;
        float f;
        ty1 ty1Var = this.n0;
        if (ty1Var != null) {
            int childCount = ty1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            psa psaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (psaVar.getMeasuredHeight() - i) - pl.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = a10.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = a10.d(162.8f, psaVar.getMeasuredHeight(), 0);
            } else {
                d = a10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, psaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.z7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (w86Var = (w86) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = w86Var.m(K0)) != null) {
                    this.z7 = K0;
                    this.A7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, pl.M(8.0f));
            }
        }
    }

    public final void u(float f) {
        gb9 gb9Var;
        int i;
        this.U1 = f;
        gb9 gb9Var2 = this.i1;
        int i2 = 0;
        if (gb9Var2 != null) {
            gb9Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float T1 = pl.T1(1.0f, 0.94f, f);
            this.i1.setPivotX(pl.M(17.0f));
            this.i1.setPivotY(gb9Var.getHeight() / 2.0f);
            this.i1.setScaleX(T1);
            this.i1.setScaleY(T1);
            this.i1.setTranslationX((-pl.M(20.0f)) * f);
            gb9 gb9Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            gb9Var3.setVisibility(i);
        }
        fuc fucVar = this.S1;
        if (fucVar != null) {
            fucVar.setModeProgress(f);
            fuc fucVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            fucVar2.setVisibility(i2);
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, u87 u87Var, u87 u87Var2, er1 er1Var) {
        cw1 cw1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && u87Var2 != null && ((cw1Var = this.E3) == null || cw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) anb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            naa naaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                pl.g(tL_inlineButtonTypeCopy.copy_text);
                c41.b0(cw1Var).i(qf6.a0(null, null, 2131750841, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    bda b = bda.b(tL_keyboardButton.text, this.F3, u87Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (cw1Var != null) {
                        naaVar = cw1Var.X6();
                    }
                    b.K = naaVar;
                    b.O = this.p7;
                    this.p7 = 0L;
                    this.K0.setEffect(0L);
                    dda.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (l11.A(tL_inlineButtonTypeUrl.url)) {
                    l11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, er1Var);
                    return true;
                }
                rj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, er1Var, null, this.K4);
                return true;
            } else if (anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                cw1Var.Sb(2, u87Var2);
                return true;
            } else if (anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) anb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                cw1Var.ma();
                e51 e51Var = cw1Var.Y1;
                if (e51Var != null) {
                    e51Var.b2 = false;
                    e51Var.B2.setVisibility(8);
                    e51Var.f1(false, bool);
                    return false;
                }
            } else if (anb.b(keyboardButtonProto)) {
                TLRPC.Message message = u87Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                nz1 nz1Var = new nz1(this, u87Var2, j2, keyboardButtonProto, u87Var, ah7.s1(this.R).X1(Long.valueOf(j)));
                if (!p5f.b(this.R, j2) && !ah7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                    rj.n(cw1Var, ah7.s1(this.R).X1(Long.valueOf(this.F3)), new lg2(this, nz1Var, j2, (byte) 16), null);
                    return true;
                }
                nz1Var.run();
                return true;
            } else if (anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = qf6.M0(2131745136, "ShareYouLocationTitle");
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131745138, "ShareYouLocationInfo");
                alertDialog$Builder.j(qf6.M0(2131747545, "OK"), new qe(this, u87Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                cw1Var.showDialog(qdVar);
                return true;
            } else if (!anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!cw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = u87Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = ah7.s1(this.S.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + mhc.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = en4.j(1, "onlySelect", "dialogsType", true);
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
                            sl3 sl3Var = new sl3(j5);
                            sl3Var.E2 = new qe(this, u87Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            cw1Var.presentFragment(sl3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (ah7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        cw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && u87Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().i();
                            } else {
                                X1 = ah7.s1(this.R).X1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                q23.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new jv0(this, u87Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            rw1 rw1Var = new rw1(this, u87Var2, tL_buttonTypeRequestPeer);
                            rm7 rm7Var = rm7.l2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || rm7.l2 != null) {
                                return false;
                            }
                            rm7 rm7Var2 = new rm7(Q, i, bool2, bool3, rw1Var);
                            rm7Var2.show();
                            rm7.l2 = rm7Var2;
                            return false;
                        } else {
                            Bundle j6 = en4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = u87Var2.k;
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
                                ve4.g(e, true);
                            }
                            sl3 sl3Var2 = new sl3(j6);
                            sl3Var2.E2 = new rw1(this, u87Var2, tL_buttonTypeRequestPeer);
                            cw1Var.presentFragment(sl3Var2);
                            return false;
                        }
                    } else {
                        ve4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                dda.B(this.R).m0(true, u87Var2, keyboardButtonProto, null, null, cw1Var);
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

    public final void u2(boolean z) {
        if (this.V7 != 1 && this.F3 > 0) {
            X();
        }
        cq0 cq0Var = this.m0;
        if (cq0Var != null) {
            cq0Var.setWebView(J0());
        }
        s2(z);
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        stb stbVar = this.K4;
        try {
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                uub.l(wy1Var, 34, wtb.Me, stbVar);
                uub.v(this.F0, wtb.Ne, stbVar);
                uub.y(this.F0, wtb.mg, stbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(wtb.Sf));
            }
            e02 e02Var = this.G0;
            if (e02Var != null) {
                ((ura) e02Var.c).setTextColor(I0(wtb.Nl));
                e02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(wtb.Nl));
                animatedArrowDrawable.invalidateSelf();
            }
            ey1 ey1Var = this.K0;
            if (ey1Var != null && this.L0 != 0 && ey1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Y0()) {
                    i2 = wtb.Nl;
                } else {
                    i2 = wtb.Pe;
                }
                int I0 = I0(i2);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    wtb.F1(ey1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        L();
        dp3 dp3Var = this.j1;
        if (dp3Var != null) {
            dp3Var.P();
        }
        D2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        c02 c02Var = this.a2;
        if (c02Var != null) {
            c02Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        g02 g02Var = this.Z0;
        if (g02Var != null && (textPaint = g02Var.G) != null) {
            textPaint.setColor(g02Var.J.I0(wtb.G6));
        }
        tmc tmcVar = this.g1;
        if (tmcVar != null) {
            tmcVar.e.setColor(wtb.w0(null, wtb.a7, false));
            tmcVar.M = 0;
            rmc rmcVar = tmcVar.Q;
            if (rmcVar != null) {
                rmcVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(wtb.p7));
            } else {
                numberTextView.setTextColor(I0(wtb.y6));
            }
        }
        I0(wtb.Tf);
        ty1 ty1Var = this.n0;
        if (ty1Var != null) {
            ty1Var.d.setColor(wtb.w0(null, wtb.zj, false));
            hm0 hm0Var = ty1Var.r;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            ty1Var.invalidate();
        }
        mz1 mz1Var = this.w2;
        if (mz1Var != null) {
            mz1Var.c();
        }
        if (this.b1) {
            i = I0(wtb.Nl);
        } else {
            i = -1;
        }
        cy1 cy1Var = this.c1;
        if (cy1Var != null && (!this.v7 || i != this.t7)) {
            this.v7 = true;
            this.t7 = i;
            cy1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int I02 = I0(wtb.i6);
        if (!this.w7 || I02 != this.u7) {
            this.w7 = true;
            this.u7 = I02;
            wx1 wx1Var = this.R0;
            if (wx1Var != null) {
                wx1Var.setBackground(wtb.f0(I02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = pl.M(1.0f);
                int M2 = pl.M(3.0f);
                imageView.setBackground(wtb.W(pl.M(19.0f), I02, M, M2, M, M2));
            }
        }
    }

    public boolean v() {
        return false;
    }

    public final void v0() {
        CharSequence textToUse;
        y87 y87Var;
        fb7 b;
        TLRPC.Chat chat;
        int i;
        fb7 b2;
        u87 u87Var = this.O2;
        if (u87Var != null) {
            boolean q5 = u87Var.q5();
            cw1 cw1Var = this.E3;
            if (q5 && !oe2.z(this.R, 24, u87.B0(this.O2.k))) {
                if (cw1Var == null || (b2 = cw1Var.y5) == null) {
                    b2 = fb7.b(this.O2.k.suggested_post);
                }
                if (!c3b.R(this.R, b2.a)) {
                    if (cw1Var != null) {
                        cw1Var.vc(b2);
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
                if (!ah7.s1(this.R).N3() && ah7.s1(this.R).n4.r1.f() > this.e0) {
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
                    pl.f3(new pw1(this, (byte) 0), 200L);
                }
            }
            wy1 wy1Var = this.F0;
            if (wy1Var == null) {
                textToUse = "";
            } else {
                textToUse = wy1Var.getTextToUse();
            }
            u87 u87Var2 = this.O2;
            if (u87Var2 == null || u87Var2.D != 19) {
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
            ArrayList Y = iw6.d0(this.R).Y(charSequenceArr, o2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                u87 u87Var3 = this.O2;
                u87Var3.y1 = charSequenceArr[0];
                u87Var3.z1 = Y;
                u87Var3.A1 = this.N3;
                if (cw1Var != null && (chat = cw1Var.e) != null && (((i = u87Var3.D) == 0 || i == 19) && !oe2.m(chat))) {
                    u87 u87Var4 = this.O2;
                    u87Var4.A1 = false;
                    TLRPC.Message message = u87Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (cw1Var != null && (y87Var = cw1Var.x5) != null) {
                    if (cw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        u87 u87Var5 = this.O2;
                        u87Var5.A1 = false;
                        int i2 = u87Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            u87Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = y87Var.v;
                        u87 u87Var6 = this.O2;
                        if (webPage != null) {
                            u87Var6.A1 = false;
                            TLRPC.Message message2 = u87Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = cw1Var.x5.v;
                        } else {
                            u87Var6.A1 = false;
                            int i3 = u87Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = u87Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    y87 y87Var2 = cw1Var.x5;
                    message4.invert_media = y87Var2.r;
                    if (y87Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = y87Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    u87 u87Var7 = this.O2;
                    u87Var7.A1 = false;
                    int i4 = u87Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = u87Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.q5()) {
                    bda a = bda.a(u87.B0(this.O2.k), this.O2.y1.toString());
                    if (cw1Var == null || (b = cw1Var.y5) == null) {
                        b = fb7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = vh3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    u87 u87Var8 = this.O2;
                    a.r = u87Var8;
                    a.D = u87Var8;
                    boolean z2 = u87Var8.F0() instanceof TLRPC.TL_document;
                    u87 u87Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) u87Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = u87Var9.k.media;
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
                    dda.B(this.R).q0(a);
                } else {
                    dda B = dda.B(this.R);
                    u87 u87Var10 = this.O2;
                    B.s(u87Var10, null, null, null, null, null, null, null, false, u87Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(gk5 gk5Var) {
        Editable editable;
        int[] iArr;
        float f;
        ey1 ey1Var = this.K0;
        if (ey1Var != null && getWidth() != 0) {
            wy1 wy1Var = this.F0;
            if (wy1Var != null) {
                editable = wy1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.J6);
                boolean z = ey1Var.getParent() instanceof View;
                int[] iArr2 = this.K6;
                if (z) {
                    ((View) ey1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = ey1Var.getLeft() + iArr2[0];
                    iArr2[1] = ey1Var.getTop() + iArr2[1];
                } else {
                    ey1Var.getLocationInWindow(iArr2);
                }
                float width = ey1Var.getWidth() / 2.0f;
                RectF rectF = this.L6;
                ey1Var.e(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = ey1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - pl.M(5.0f);
                int max = Math.max(0, Math.min(pl.M(8.0f), (int) Math.floor((getWidth() - f3) - pl.M(28.0f))));
                if (gk5Var.getPaddingRight() != max) {
                    gk5Var.setPadding(pl.M(8.0f), 0, max, 0);
                }
                gk5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - pl.M(200.0f);
                if (Math.abs(gk5Var.getTranslationY() - M2) > 0.5f) {
                    gk5Var.setTranslationY(M2);
                }
            } else if (gk5Var.W) {
                gk5Var.f(true);
            }
        }
    }

    public final void v2() {
        boolean z;
        wy1 wy1Var = this.F0;
        boolean z2 = false;
        if (wy1Var != null && wy1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        c2(z);
        wy1 wy1Var2 = this.F0;
        if (wy1Var2 != null && wy1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        j2(z2);
    }

    public final void w() {
        if (this.V0.getParent() == null) {
            j9d j9dVar = this.J7;
            ViewGroup viewGroup = this.c2;
            pz1 pz1Var = this.V0;
            if (j9dVar == null) {
                viewGroup.addView(pz1Var);
            } else {
                viewGroup.addView(pz1Var, sye.c(-1.0f, -1));
            }
        }
    }

    public final void w0(Canvas canvas, boolean z) {
        Paint paint;
        if (!this.j6) {
            return;
        }
        int z2 = (int) en4.z(1.0f, this.n6, wtb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + z2);
        }
        int intrinsicHeight = wtb.i3.getIntrinsicHeight() + z2;
        if (z) {
            wtb.i3.setAlpha((int) (this.n6 * 255.0f));
            wtb.i3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
            wtb.i3.draw(canvas);
        }
        if (this.i6) {
            int I0 = I0(wtb.Je);
            Paint paint2 = this.m6;
            paint2.setColor(I0);
            if (mka.f() && this.b2 != null) {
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
        stb stbVar = this.K4;
        if (stbVar != null) {
            paint = stbVar.e("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = wtb.T0("paintChatComposeBackground");
        }
        canvas.drawRect(0.0f, f, width, height, paint);
    }

    public final void w1() {
        boolean z;
        kub kubVar = this.e2;
        if (kubVar != null) {
            if (this.F >= 0.05f && kubVar.getVisibility() == 0 && kubVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                r2();
            }
            if (z && this.y > pl.M(8.0f)) {
                this.y = pl.M(8.0f);
                r2();
            }
            if (z) {
                kubVar.setPivotX(kubVar.getWidth());
                kubVar.setPivotY(kubVar.getHeight() / 2.0f);
                kubVar.setScaleX(0.88f);
                kubVar.setScaleY(0.88f);
            }
        }
    }

    public final void w2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = pl.T1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        wx1 wx1Var = this.R0;
        wx1Var.setScaleX(this.r * this.h * f);
        wx1Var.setScaleY(this.r * this.h * f);
        wx1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public final boolean x(boolean z) {
        if (SystemClock.uptimeMillis() >= this.C7 && !z && this.Q3 == null && !W0() && !M2()) {
            return false;
        }
        return true;
    }

    public final boolean x0(Canvas canvas, iic iicVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.H7.d(this.F0.canScrollVertically(-1));
        float d2 = this.I7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) iicVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + pl.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + pl.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) iicVar.run()).booleanValue();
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
                tx3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            ve4.g(e, true);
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
        u87 u87Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        wy1 wy1Var = this.F0;
        if (wy1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                wy1Var.s(charSequence, z);
                wy1 wy1Var2 = this.F0;
                String str3 = this.f;
                sv3 sv3Var = wy1Var2.v0;
                if (sv3Var != null) {
                    if (!qf6.a0 && z) {
                        z6 = true;
                    }
                    sv3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(qf6.M0(2131746935, "PlainTextRestrictedHint")));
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
                I2();
                cw1 cw1Var = this.E3;
                if (cw1Var != null && cw1Var.g4 == 8 && cw1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (cw1Var != null) {
                    j = cw1Var.getMessagesController().M1(cw1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (cw1Var != null) {
                    i = cw1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(qf6.M0(2131742437, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(cw1Var.f4)) {
                        this.F0.setHintText(qf6.M0(2131752740, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(cw1Var.f4);
                    wy1 wy1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        wy1Var3.setHintText(qf6.M0(2131752809, null));
                    } else {
                        wy1Var3.setHintText(qf6.M0(2131752645, null));
                    }
                } else {
                    no2[] no2VarArr = this.k7;
                    if (z2) {
                        if (j > 0) {
                            a0 = f5b.T0(qf6.a0(null, null, 2131744040, qf6.E((int) j, ','), no2VarArr));
                        } else {
                            a0 = qf6.a0(null, null, 2131744041, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        no2 no2Var = no2VarArr[0];
                        if (no2Var != null) {
                            no2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(qf6.M0(2131752679, null));
                    } else {
                        u87 u87Var2 = this.I3;
                        if (u87Var2 != null && (replyMarkup2 = u87Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.s(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            wy1 wy1Var4 = this.F0;
                            if (this.P2) {
                                M0 = qf6.M0(2131752534, null);
                            } else {
                                M0 = qf6.M0(2131743567, null);
                            }
                            wy1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(f5b.Z0(false, qf6.a0(null, null, 2131743565, qf6.E((int) j, ',')), no2VarArr));
                            no2 no2Var2 = no2VarArr[0];
                            if (no2Var2 != null) {
                                no2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (u87Var = this.b3) != null && (replyMarkup = u87Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.s(this.b3.k.reply_markup.placeholder, z);
                        } else if (cw1Var != null && cw1Var.U7()) {
                            u87 u87Var3 = this.J3;
                            if (u87Var3 != null && (tL_forumTopic = u87Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.s(qf6.a0(null, null, 2131743564, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = ah7.s1(this.R).j4.f(cw1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.s(qf6.a0(null, null, 2131743564, str), z);
                            } else {
                                this.F0.s(qf6.M0(2131743567, null), z);
                            }
                        } else {
                            if (vh3.y(this.F3)) {
                                TLRPC.Chat M02 = ah7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = ah7.s1(this.S.a).N0(-this.F3);
                                z4 = oe2.V(M02);
                                if (!z4 && oe2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(qf6.M0(2131745351, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = ah7.s1(this.S.a).X1(Long.valueOf(this.F3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && cw1Var != null && !cw1Var.x4) {
                                this.F0.setHintText(qf6.M0(2131745346, null));
                            } else if (cw1Var != null && cw1Var.j8() && !cw1Var.x4) {
                                if (cw1Var.m4 == null || !cw1Var.v4) {
                                    z5 = false;
                                }
                                wy1 wy1Var5 = this.F0;
                                if (z5) {
                                    wy1Var5.setHintText(qf6.M0(2131751962, null));
                                } else {
                                    wy1Var5.setHintText(qf6.M0(2131745975, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                wy1 wy1Var6 = this.F0;
                                if (z7) {
                                    wy1Var6.s(qf6.M0(2131752249, "ChannelSilentBroadcast"), z);
                                } else {
                                    wy1Var6.s(qf6.M0(2131752413, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(qf6.M0(2131743567, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final AnimatorSet y() {
        AnimatorSet animatorSet = new AnimatorSet();
        kub kubVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(kubVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(kubVar, View.SCALE_Y, 1.0f));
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
        cy1 cy1Var = this.c1;
        if (cy1Var != null) {
            cy1Var.setVisibility(0);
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

    public final void y2(int i) {
        ImageView imageView;
        fy1 fy1Var;
        int M;
        fy1 fy1Var2;
        yx1 yx1Var;
        dp3 dp3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.m7 = i;
        if (this.F0 != null) {
            u87 u87Var = this.O2;
            if (u87Var == null || u87Var.q5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.l6;
                ey1 ey1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.U7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, ey1Var.l() - pl.M(44.0f)) + pl.M(f);
                } else if ((i != 1 && i != 2) || (this.l1 && (dp3Var = this.j1) != null && dp3Var.r())) {
                    fy1 fy1Var3 = this.y2;
                    if (fy1Var3 != null && fy1Var3.getTag() != null) {
                        layoutParams.rightMargin = pl.M(50.0f);
                    } else {
                        layoutParams.rightMargin = pl.M(2.0f);
                    }
                } else {
                    yx1 yx1Var2 = this.m2;
                    if (yx1Var2 != null && yx1Var2.getVisibility() == 0 && (fy1Var2 = this.y2) != null && fy1Var2.getVisibility() == 0 && (yx1Var = this.g2) != null && yx1Var.getVisibility() == 0) {
                        M = pl.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        yx1 yx1Var3 = this.m2;
                        if ((yx1Var3 != null && yx1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((fy1Var = this.y2) != null && fy1Var.getTag() != null))) {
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
                    wy1 wy1Var = this.F0;
                    if (wy1Var == null) {
                        view = null;
                    } else {
                        view = (View) wy1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        ux1 ux1Var = this.p2;
                        if (ux1Var != null && ux1Var.getWidth() > 0 && view.getParent() == ux1Var.getParent() && aVar.getParent() == ux1Var) {
                            M2 = Math.max(pl.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + ux1Var.getLeft())) - pl.O(41.0f)) - pl.M(8.0f))));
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
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, ey1Var.l() - pl.M(44.0f)));
                ey1 ey1Var2 = this.u2;
                if (ey1Var2 != null && ey1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - pl.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                ux1 ux1Var2 = this.f1;
                if (ux1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ux1Var2.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = a10.d(44.0f, ey1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean z() {
        cq0 cq0Var = this.m0;
        if (cq0Var != null && cq0Var.w) {
            return true;
        }
        return false;
    }

    public final void z0(boolean z) {
        yx1 yx1Var = this.g2;
        if (yx1Var != null) {
            yx1Var.invalidate();
        }
        kub kubVar = this.e2;
        if (kubVar != null && !this.N2 && !this.u3 && !M2() && this.Q3 == null) {
            wy1 wy1Var = this.F0;
            if (wy1Var == null || wy1Var.length() <= 0) {
                this.C7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    r2();
                }
                w1();
                this.y = 0.0f;
                this.D7 = pl.M(8.0f);
                r2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pl.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new tw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(kubVar, this.O4, 1.0f), ofFloat, y());
                if (yx1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || yx1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        yx1Var.setAlpha(0.0f);
                        yx1Var.setScaleX(0.88f);
                        yx1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(yx1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(yx1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(yx1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(k63.h);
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
            fuc fucVar = this.S1;
            if (fucVar != null) {
                if (fucVar.c.hasFocus()) {
                    pl.v1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            u(0.0f);
            gb9 gb9Var = this.i1;
            if (gb9Var != null) {
                gb9Var.setVisibility(8);
            }
            o79 o79Var = this.h1;
            if (o79Var != null) {
                o79Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.R7);
            }
            ey1 ey1Var = this.K0;
            if (ey1Var != null) {
                pl.r(this.b6);
                ey1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.z2(boolean):void");
    }

    @Override
    public aw3 getEditField() {
        return this.F0;
    }

    @Override
    public cw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override
    public final void G(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
