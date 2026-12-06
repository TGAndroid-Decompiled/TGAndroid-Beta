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
public class ChatActivityEnterView extends FrameLayout implements ut7, jua, fcb, pmb, wa4, kvb {
    public static long V7;
    public static final int W7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public kz1 A5;
    public boolean A6;
    public long A7;
    public boolean B0;
    public int B1;
    public AnimatorSet B2;
    public boolean B3;
    public Drawable B4;
    public AnimatorSet B5;
    public boolean B6;
    public float B7;
    public final HashMap C0;
    public final SparseArray C1;
    public RecordCircle C2;
    public final int[] C3;
    public Drawable C4;
    public boolean C5;
    public ky1 C6;
    public final Paint C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public d99 D5;
    public long D6;
    public final LinearGradient D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final hy1 E2;
    public final gw1 E3;
    public Drawable E4;
    public d99 E5;
    public long E6;
    public final Matrix E7;
    public float F;
    public az1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public uk5 F6;
    public final zm F7;
    public float G;
    public final i02 G0;
    public n63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public final zm G7;
    public float H;
    public int H0;
    public long H1;
    public tw1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public fbd H7;
    public float I;
    public tw1 I0;
    public boolean I1;
    public int I2;
    public k97 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public b12 I7;
    public float J;
    public final rba J0;
    public boolean J1;
    public yh9 J2;
    public k97 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final xa4 J7;
    public boolean K;
    public final iy1 K0;
    public nm0 K1;
    public Editable K2;
    public vv1 K3;
    public final nvb K4;
    public float K5;
    public mp3 K6;
    public final in0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public lm0 L1;
    public boolean L2;
    public k97 L3;
    public final boolean L4;
    public b3b L5;
    public final RectF L6;
    public final in0 L7;
    public uk5 M;
    public kb7 M0;
    public lm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ky1 M4;
    public float M5;
    public zvc M6;
    public final in0 M7;
    public uk5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final xx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public uk5 O;
    public uy1 O0;
    public float O1;
    public k97 O2;
    public e02 O3;
    public final xx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public wz1 P3;
    public final xx1 P4;
    public float P5;
    public long P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final xx1 Q4;
    public float Q5;
    public ux3 Q6;
    public final int[] Q7;
    public int R;
    public final ay1 R0;
    public final int[] R1;
    public zz1 R2;
    public String R3;
    public final xx1 R4;
    public float R5;
    public boolean R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public bwc S1;
    public TLRPC.ChatFull S2;
    public k97 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public boolean S7;
    public boolean T;
    public cy1 T0;
    public boolean T1;
    public boolean T2;
    public lmc T3;
    public long T4;
    public float T5;
    public float T6;
    public int T7;
    public int U;
    public boolean U0;
    public float U1;
    public int U2;
    public boolean U3;
    public float U4;
    public float U5;
    public ValueAnimator U6;
    public int U7;
    public jb V;
    public tz1 V0;
    public ValueAnimator V1;
    public boolean V2;
    public boolean V3;
    public float V4;
    public float V5;
    public byte V6;
    public mx1 W;
    public AnimatorSet W0;
    public final uc W1;
    public boolean W2;
    public boolean W3;
    public float W4;
    public float W5;
    public boolean W6;
    public boolean X0;
    public long X1;
    public boolean X2;
    public k97 X3;
    public float X4;
    public boolean X5;
    public int X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public final tw1 Y6;
    public k02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public final ky1 Z6;
    public int a;
    public qk1 a0;
    public final a a1;
    public g02 a2;
    public boolean a3;
    public boolean a4;
    public float a5;
    public boolean a6;
    public ValueAnimator a7;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public final kua b2;
    public k97 b3;
    public boolean b4;
    public float b5;
    public final tw1 b6;
    public boolean b7;
    public c8 c;
    public NumberTextView c0;
    public final gy1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public d99 c7;
    public LinearLayout d;
    public int d0;
    public boolean d1;
    public int d2;
    public int d3;
    public int d4;
    public float d5;
    public float d6;
    public final float[] d7;
    public CharSequence e;
    public int e0;
    public b6 e1;
    public final gwb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public f63 f0;
    public yx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final int[] f7;
    public Runnable g0;
    public poc g1;
    public final cy1 g2;
    public AnimatorSet g3;
    public final ky1 g4;
    public boolean g5;
    public float g6;
    public boolean g7;
    public float h;
    public boolean h0;
    public g99 h1;
    public final rc h2;
    public AnimatorSet h3;
    public final jg0 h4;
    public long h5;
    public boolean h6;
    public mx1 h7;
    public boolean i0;
    public wc9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final wy1 i4;
    public boolean i5;
    public boolean i6;
    public final ro2[] i7;
    public String j0;
    public ip3 j1;
    public final ImageView j2;
    public AnimatorSet j3;
    public final b j4;
    public boolean j5;
    public boolean j6;
    public long j7;
    public String k0;
    public boolean k1;
    public float k2;
    public byte k3;
    public final e k4;
    public int k5;
    public boolean k6;
    public byte k7;
    public kw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public hq0 m0;
    public boolean m1;
    public cy1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public boolean m7;
    public float n;
    public xy1 n0;
    public boolean n1;
    public final yx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public long n7;
    public gq0 o0;
    public boolean o1;
    public final yx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final tw1 o6;
    public Paint o7;
    public boolean p0;
    public Drawable p1;
    public final yx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public Paint p7;
    public hfa q0;
    public final tw1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public boolean q7;
    public float r;
    public py1 r0;
    public svc r1;
    public yq9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public tw1 s0;
    public boolean s1;
    public boolean s2;
    public float s3;
    public int s4;
    private final Path s5;
    public View s6;
    public int s7;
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
    public iy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public tw1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public uz v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public qz1 w2;
    public boolean w3;
    public boolean w4;
    public lm0 w5;
    public xz4 w6;
    public sy5 w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public lm0 x5;
    public nc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public jy1 y2;
    public boolean y3;
    public final g y4;
    public final zj5 y5;
    public yp3 y6;
    public int y7;
    public boolean z0;
    public float z1;
    public cy1 z2;
    public boolean z3;
    public final io z4;
    public boolean z5;
    public int z6;
    public qm6 z7;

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
        public final kl0 h;
        public float h0;
        public float i0;
        public final kl0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            kl0 kl0Var = new kl0(11, 360928);
            this.h = kl0Var;
            kl0 kl0Var2 = new kl0(12, 360928);
            this.n = kl0Var2;
            this.r = ul.O(41.0f);
            this.s = ul.M(30.0f);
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
            gpc.l(this, mVar);
            kl0Var.a = ul.M(47.0f);
            kl0Var.b = ul.M(55.0f);
            kl0Var.b();
            kl0Var2.a = ul.M(47.0f);
            kl0Var2.b = ul.M(55.0f);
            kl0Var2.b();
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
                return pvb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return iq1.h(i, i, i, 1.0f);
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
            nvb nvbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231514).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = svb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(this, mutate, i, nvbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231522).mutate();
            chatActivityEnterView.E4 = mutate2;
            qwb.x(this, mutate2, i, nvbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232718).mutate();
            chatActivityEnterView.F4 = mutate3;
            qwb.x(this, mutate3, i, nvbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231513).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = svb.Ll;
            qwb.x(this, mutate4, i2, nvbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231521).mutate();
            chatActivityEnterView.C4 = mutate5;
            qwb.x(this, mutate5, i2, nvbVar, mode);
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
            float min = Math.min(measuredHeight - y, ul.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = ul.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - ul.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - ul.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * ul.T1(f3, O, f19);
            float T1 = ul.T1(f, f4, f19);
            float T12 = ul.T1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = pvb.B(k2, 0.09f, 1.0f, ul.T1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = ul.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = ul.T1(T1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float T13 = ul.T1(T12, f17, g);
            float min2 = Math.min(ul.T1((T1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (ul.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, T13 - f23, cos, T13 + f23);
            int f24 = qo2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.I0(svb.Uf), chatActivityEnterView.I0(svb.Pe));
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
                float max2 = Math.max(ul.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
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
                    path2.cubicTo(ul.T1(cos2, f27, 0.55f), ul.T1(sin, f29, 0.9f), ul.T1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(ul.T1(f27, cos3, 0.3f), f29, ul.T1(cos3, f27, 0.55f), ul.T1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(ul.T1(cos3, f27, 0.55f), ul.T1(sin4, f30, 0.9f), ul.T1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(ul.T1(f27, cos2, 0.3f), f30, ul.T1(cos2, f27, 0.55f), ul.T1(sin2, f30, 0.9f), cos2, sin2);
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
                wc9 wc9Var = chatActivityEnterView.i1;
                wc9Var.Q.set(rectF);
                wc9Var.R = -1.0f;
                wc9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                wc9 wc9Var2 = chatActivityEnterView.i1;
                wc9Var2.Q.set(rectF2);
                wc9Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                wc9Var2.invalidate();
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
                    centerX = ul.T1(centerX, f33, f13);
                    f32 = ul.T1(f32, f34, f13);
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
                wc9 wc9Var3 = chatActivityEnterView.i1;
                wc9Var3.Q.set(rectF2);
                wc9Var3.R = f12;
                wc9Var3.invalidate();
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
            int i = svb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(qo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(qo2.o(chatActivityEnterView.I0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > ul.M(140.0f)) {
                measuredWidth = ul.M(140.0f);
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
        public kg0 J;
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
            if (ul.q.x <= ul.M(320.0f)) {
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
            textPaint.setTextSize(ul.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            to9.p(textPaint2, ul.M(15.0f));
            int i = svb.Ll;
            int i2 = ChatActivityEnterView.W7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(ul.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = fg6.M0(2131744986, null);
            this.d = M0;
            String M02 = fg6.M0(2131752563, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = svb.eg;
            int i2 = ChatActivityEnterView.W7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = svb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(I02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            kg0 h0 = svb.h0(ul.M(60.0f), 0, qo2.o(chatActivityEnterView.I0(i3), 26));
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
            kg0 kg0Var = this.J;
            if (kg0Var != null) {
                kg0Var.jumpToCurrentState();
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
                    int M3 = ul.M(16.0f) + staticLayout.getWidth();
                    if (ul.B(chatActivityEnterView.I0(svb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        I0 = lVar.s.getColor();
                    } else {
                        I0 = chatActivityEnterView.I0(svb.eg);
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
                        this.w = ul.M(16.0f);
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
                            this.w = (-ul.M(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = ul.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                    float M5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + ul.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * ul.M(12.0f);
                    }
                    if (this.n != 1.0f) {
                        int translationX = (int) ((chatActivityEnterView.C2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4)));
                        if (chatActivityEnterView.q7) {
                            paint = chatActivityEnterView.o7;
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
                        k02 k02Var = chatActivityEnterView.Z0;
                        if (k02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = k02Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + ul.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - ul.M(f9)) + i2, f4);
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
                        measuredHeight -= ul.M(12.0f) - f4;
                        M2 = i;
                    } else {
                        M2 = (f7 + f3) - (ul.M(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.F.getWidth() + M2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-ul.M(f5), -ul.M(f5));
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
                    path.setLastPoint(ul.O(2.5f), f - ul.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(ul.O(2.5f), ul.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(ul.O(4.0f), f2 - ul.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(ul.O(4.0f), ul.O(5.0f) + f2);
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
                        e02 e02Var = chatActivityEnterView.O3;
                        if (chatActivityEnterView.P) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        e02Var.R1(5, 0, i, chatActivityEnterView.n7, 0L, true);
                        iy1 iy1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.n7 = 0L;
                        iy1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.C0(0);
                        MediaController.z().F0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    yw6 d0 = yw6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    gw1 gw1Var = chatActivityEnterView.E3;
                    if (gw1Var != null && gw1Var.x4) {
                        j = gw1Var.c();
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

    public ChatActivityEnterView(Activity activity, kua kuaVar, gw1 gw1Var, boolean z, nvb nvbVar) {
        super(activity);
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        e02 e02Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.F = 1.0f;
        this.G = 1.0f;
        this.J = 0.0f;
        this.K = true;
        int i6 = uic.t0;
        this.R = i6;
        this.S = k5.a(i6);
        this.U = 1;
        this.d0 = -1;
        this.T7 = 1;
        this.y0 = true;
        this.z0 = true;
        this.A0 = true;
        this.C0 = new HashMap();
        this.D0 = false;
        this.E0 = false;
        this.q1 = new tw1(this, (byte) 28);
        this.z1 = 1.0f;
        this.C1 = new SparseArray();
        this.N1 = new Paint(1);
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.W1 = new uc(this, (byte) 19);
        this.k2 = 1.0f;
        this.U2 = -1;
        this.Y2 = true;
        this.s3 = -1.0f;
        this.t3 = ul.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ky1(this, (byte) 0);
        this.h4 = new jg0(this);
        this.i4 = new wy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new io((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ky1(this, (byte) 3);
        this.N4 = new xx1(this, (byte) 4);
        this.O4 = new xx1(this, (byte) 0);
        this.P4 = new xx1(this, (byte) 1);
        this.Q4 = new xx1(this, (byte) 2);
        this.R4 = new xx1(this, (byte) 3);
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
        this.y5 = new zj5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new tw1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new tw1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.Y6 = new tw1(this, (byte) 11);
        this.Z6 = new ky1(this, (byte) 2);
        this.d7 = new float[2];
        this.e7 = new float[2];
        this.f7 = new int[2];
        this.i7 = new ro2[1];
        this.U7 = 1;
        this.x7 = -1;
        Paint paint = new Paint(1);
        this.C7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.D7 = linearGradient;
        this.E7 = new Matrix();
        n63 n63Var = n63.h;
        this.F7 = new zm(this, 0L, 280L, n63Var);
        this.G7 = new zm(this, 0L, 280L, n63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        n63 n63Var2 = uc2.V;
        this.J7 = new xa4(0, this, n63Var2, 250L);
        this.K7 = new in0(1, this, n63Var2, 250L, false);
        this.L7 = new in0(2, this, n63Var, 320L, false);
        this.M7 = new in0(3, this, n63Var, 320L, false);
        this.Q7 = new int[2];
        this.R7 = new int[2];
        this.K4 = nvbVar;
        this.L4 = z;
        if (z && !ul.E && (gw1Var == null || !gw1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(svb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        yt7.f(this.R).b(this, yt7.n2);
        yt7.f(this.R).b(this, yt7.q2);
        yt7.f(this.R).b(this, yt7.r2);
        yt7.f(this.R).b(this, yt7.o2);
        yt7.f(this.R).b(this, yt7.Z5);
        yt7.f(this.R).b(this, yt7.p2);
        yt7.f(this.R).b(this, yt7.m2);
        yt7.f(this.R).b(this, yt7.s);
        yt7.f(this.R).b(this, yt7.t2);
        yt7.f(this.R).b(this, yt7.v2);
        yt7.f(this.R).b(this, yt7.g2);
        yt7.f(this.R).b(this, yt7.B0);
        yt7.f(this.R).b(this, yt7.K);
        yt7.f(this.R).b(this, yt7.p1);
        yt7.f(this.R).b(this, yt7.u2);
        yt7.f(this.R).b(this, yt7.U2);
        yt7.f(this.R).b(this, yt7.b3);
        yt7.f(this.R).b(this, yt7.k5);
        yt7.f(this.R).b(this, yt7.T3);
        yt7.e().b(this, yt7.n4);
        this.D3 = activity;
        this.E3 = gw1Var;
        if (gw1Var != null) {
            this.v3 = gw1Var.getClassGuid();
        }
        this.b2 = kuaVar;
        this.c2 = kuaVar;
        kuaVar.setDelegate(this);
        this.q3 = qh7.e1().getBoolean("send_by_enter", false);
        yx1 yx1Var = new yx1(this, activity, (byte) 0);
        this.o2 = yx1Var;
        yx1Var.setClipChildren(false);
        yx1Var.setClipToPadding(false);
        yx1Var.setPadding(0, ul.M(1.0f), 0, 0);
        addView(yx1Var, n0f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        yx1 yx1Var2 = new yx1(this, activity, (byte) 1);
        this.n2 = yx1Var2;
        yx1Var2.setClipChildren(false);
        yx1Var.addView(yx1Var2, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        ay1 ay1Var = new ay1(this, activity);
        this.R0 = ay1Var;
        ay1Var.setContentDescription(fg6.M0(2131754880, null));
        ay1Var.setFocusable(true);
        int M = ul.M(7.5f);
        ay1Var.setPadding(M, M, M, M);
        int i7 = svb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(ay1Var, i7, nvbVar, mode);
        int i8 = svb.i6;
        int I0 = I0(i8);
        int M2 = ul.M(1.0f);
        int M3 = ul.M(3.0f);
        ay1Var.setBackground(svb.W(ul.M(19.0f), I0, M2, M3, M2, M3));
        ay1Var.setOnClickListener(new ww1(this, (byte) 3));
        yx1Var2.addView(ay1Var, n0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231792);
        qwb.s(imageView, i7, nvbVar, mode);
        int I02 = I0(i8);
        int M4 = ul.M(1.0f);
        int M5 = ul.M(3.0f);
        imageView.setBackground(svb.W(ul.M(19.0f), I02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(fg6.M0(2131754023, null));
        imageView.setOnClickListener(new xc1(this, nvbVar, (byte) 10));
        yx1Var2.addView(imageView, n0f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (gw1Var != null) {
                i3 = gw1Var.g4;
            } else {
                i3 = -1;
            }
            gwb gwbVar = new gwb((byte) 3, activity, this);
            this.e2 = gwbVar;
            gwbVar.setOrientation(0);
            gwbVar.setEnabled(false);
            gwbVar.setClipChildren(false);
            yx1Var2.addView(gwbVar, n0f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                f63 f63Var = new f63(activity, 2131231516, i7);
                this.f0 = f63Var;
                imageView2.setImageDrawable(f63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(fg6.M0(i4, str));
                qwb.s(imageView2, i7, nvbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                kg0 f0 = svb.f0(I0(i8), 1, -1);
                mwb M6 = qwb.M(i8);
                imageView2.setBackground(f0);
                qwb.j(imageView2, f0, null, M6, nvbVar);
                if (this.W2 && ((e02Var = this.O3) == null || !e02Var.e0())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                gwbVar.addView(imageView2, n0f.o(44, 44));
                imageView2.setOnClickListener(new by1(this, gw1Var, activity));
            }
            cy1 cy1Var = new cy1(this, activity, (byte) 0);
            this.g2 = cy1Var;
            cy1Var.setScaleType(scaleType);
            qwb.s(cy1Var, i7, nvbVar, PorterDuff.Mode.MULTIPLY);
            cy1Var.setImageResource(2131232194);
            kg0 f02 = svb.f0(I0(i8), 1, -1);
            mwb M7 = qwb.M(i8);
            cy1Var.setBackground(f02);
            qwb.j(cy1Var, f02, null, M7, nvbVar);
            yx1Var2.addView(cy1Var, n0f.e(44, 44, 85));
            i = 4;
            cy1Var.setOnClickListener(new ww1(this, (byte) 4));
            cy1Var.setContentDescription(fg6.M0(2131754917, null));
            x2(1);
        } else {
            i = 4;
        }
        ImageView imageView3 = new ImageView(activity);
        this.i2 = imageView3;
        rc rcVar = new rc(activity);
        this.h2 = rcVar;
        imageView3.setImageDrawable(rcVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView3, i7, nvbVar, mode2);
        kg0 f03 = svb.f0(I0(i8), 1, ul.M(16.0f));
        mwb M8 = qwb.M(i8);
        imageView3.setBackground(f03);
        qwb.j(imageView3, f03, null, M8, nvbVar);
        yx1Var.addView(imageView3, n0f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(fg6.M0(2131755003, null));
        b7f.a(imageView3);
        imageView3.setOnClickListener(new ww1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231563);
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i7, nvbVar, mode2);
        kg0 f04 = svb.f0(I0(i8), 1, ul.M(16.0f));
        mwb M9 = qwb.M(i8);
        imageView4.setBackground(f04);
        qwb.j(imageView4, f04, null, M9, nvbVar);
        yx1Var.addView(imageView4, n0f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(fg6.M0(2131754018, null));
        b7f.a(imageView4);
        imageView4.setOnClickListener(new ww1(this, (byte) 6));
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
        qwb.s(imageView5, svb.Wl, nvbVar, mode);
        yx1Var.addView(imageView5, n0f.e(44, 44, 85));
        yx1 yx1Var3 = new yx1(this, activity, (byte) 2);
        this.p2 = yx1Var3;
        yx1Var3.setClipChildren(false);
        yx1Var3.setClipToPadding(false);
        yx1Var.addView(yx1Var3, n0f.e(100, 44, 85));
        a aVar = new a(this, activity, nvbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        yx1Var3.addView(aVar, n0f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231513).mutate();
        this.B4 = mutate;
        qwb.x(this, mutate, i7, nvbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231521).mutate();
        this.C4 = mutate2;
        qwb.x(this, mutate2, i7, nvbVar, mode2);
        gy1 gy1Var = new gy1(this, activity);
        this.c1 = gy1Var;
        gy1Var.setImportantForAccessibility(2);
        int M10 = ul.M(10.0f);
        gy1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(gy1Var, n0f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? ml2Var = new ml2();
        this.E2 = ml2Var;
        imageView6.setImageDrawable(ml2Var);
        imageView6.setContentDescription(fg6.M0(2131752563, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        kg0 f05 = svb.f0(I0(i8), 1, -1);
        mwb M11 = qwb.M(i8);
        imageView6.setBackground(f05);
        qwb.j(imageView6, f05, null, M11, nvbVar);
        yx1Var3.addView(imageView6, n0f.e(44, 44, 85));
        imageView6.setOnClickListener(new ww1(this, (byte) 11));
        if (c()) {
            i2 = 2131231518;
        } else {
            i2 = 2131232718;
        }
        iy1 iy1Var = new iy1(this, activity, i2, nvbVar);
        this.K0 = iy1Var;
        iy1Var.setVisibility(i);
        iy1Var.setContentDescription(fg6.M0(2131745313, null));
        iy1Var.setSoundEffectsEnabled(false);
        iy1Var.setScaleX(0.1f);
        iy1Var.setScaleY(0.1f);
        iy1Var.setAlpha(0.0f);
        yx1Var3.addView(iy1Var, n0f.e(100, 44, 85));
        iy1Var.setOnClickListener(new ww1(this, (byte) 12));
        iy1Var.setOnLongClickListener(new px1(this, (byte) 0));
        if (ul.C1()) {
            yx1Var3.setOnLongClickListener(new px1(this, (byte) 0));
        }
        rba rbaVar = new rba(activity, nvbVar);
        this.J0 = rbaVar;
        rbaVar.setVisibility(i);
        rbaVar.setOnClickListener(new ww1(this, (byte) 17));
        yx1Var3.addView(rbaVar, n0f.e(44, 44, 85));
        i02 i02Var = new i02(activity);
        tta ttaVar = (tta) i02Var.c;
        this.G0 = i02Var;
        ttaVar.setTextSize(16);
        i02Var.invalidate();
        i02Var.setVisibility(i);
        i02Var.setSoundEffectsEnabled(false);
        i02Var.setScaleX(0.1f);
        i02Var.setScaleY(0.1f);
        i02Var.setAlpha(0.0f);
        i02Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        ttaVar.setGravity(21);
        i02Var.invalidate();
        ttaVar.setTextColor(I0(i7));
        i02Var.invalidate();
        yx1Var3.addView(i02Var, n0f.e(74, 44, 85));
        i02Var.setOnClickListener(new ww1(this, (byte) 20));
        i02Var.setOnLongClickListener(new px1(this, (byte) 1));
        SharedPreferences d1 = qh7.d1();
        this.m3 = d1.getInt("kbd_height", ul.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", ul.M(200.0f));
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
        return pvb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float T2(float f, float f2, float f3, float f4, float f5, float f6) {
        return pvb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public k97 getThreadMessage() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        k97 k97Var;
        gw1 gw1Var = this.E3;
        if (gw1Var != null && (k97Var = gw1Var.m4) != null) {
            return k97Var.f1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.x4) {
            return this.F3 + "_" + gw1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence r(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        um umVar;
        Collections.sort(arrayList, yw6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rr4.a(charSequence, false));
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
                            fgc fgcVar = new fgc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fgcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            fgc fgcVar2 = new fgc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(fgcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            kub kubVar = new kub(obj2, 0);
                            int i7 = messageEntity.offset;
                            yw6.f(kubVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                kub kubVar2 = new kub(obj3, 0);
                                int i8 = messageEntity.offset;
                                yw6.f(kubVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                kub kubVar3 = new kub(obj4, 0);
                                int i9 = messageEntity.offset;
                                yw6.f(kubVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                kub kubVar4 = new kub(obj5, 0);
                                int i10 = messageEntity.offset;
                                yw6.f(kubVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                kub kubVar5 = new kub(obj6, 0);
                                int i11 = messageEntity.offset;
                                yw6.f(kubVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                egc egcVar = new egc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(egcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                rr4 rr4Var = new rr4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(rr4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                kub kubVar6 = new kub(obj8, 0);
                                int i16 = messageEntity.offset;
                                yw6.f(kubVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    umVar = new um(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    umVar = new um(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(umVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    if4.g(e, true);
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
                        t89.e(spannableStringBuilder, i21, i24, z4);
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
                t89.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = yx3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                if4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(uk5 uk5Var) {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            uk5Var.l(gw1Var.L);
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
        i02 i02Var = this.G0;
        i02Var.setVisibility(i);
        if (z) {
            if (i02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = ul.M(f);
        } else {
            i2 = 0;
        }
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, ul.M(9.0f), i2, ul.M(10.0f));
        }
    }

    public final boolean A() {
        hq0 hq0Var = this.m0;
        if (hq0Var != null && hq0Var.w) {
            return true;
        }
        return false;
    }

    public final mz1 A0(k97 k97Var, boolean z) {
        CharSequence textToUse;
        ?? k97Var2 = new k97(k97Var.K1, k97Var.k, true, true);
        if (z) {
            az1 az1Var = this.F0;
            if (az1Var == null) {
                textToUse = "";
            } else {
                textToUse = az1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            k97.b(spannableStringBuilder, Y, true, true, false, true, 0);
            k97Var2.z = k97.C5(yx3.m(spannableStringBuilder, svb.o2.getFontMetricsInt(), false, null, 0), Y, svb.o2.getFontMetricsInt(), false);
        }
        return k97Var2;
    }

    public final void A1() {
        long j;
        int i;
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            e02 e02Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            e02Var.R1(2, 0, i, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null && k97Var == this.S3) {
                MediaController.z().m(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (j21.a) {
                to9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.z().j(true);
        yw6 d0 = yw6.d0(this.R);
        long j2 = this.F3;
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.x4) {
            j = gw1Var.c();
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
        tz1 tz1Var;
        this.B0 = false;
        boolean z7 = true;
        this.b = true;
        this.A0 = true;
        this.y0 = true;
        this.z0 = true;
        float f2 = 1.0f;
        if (chat != null) {
            if (!se2.v(chat) && (!se2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = se2.t(chat);
            boolean q = se2.q(chat);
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
            if (!this.B0 && (tz1Var = this.V0) != null) {
                tz1Var.K(-this.F3, !this.A0, !this.b);
            }
            this.y0 = se2.s(chat);
            this.z0 = se2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!se2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && se2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.S7 && hre.a(getContext())) {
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
            if (!wp3.h()) {
                wp3.k();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = I0(svb.Ll);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        gy1 gy1Var = this.c1;
        gy1Var.setColorFilter(porterDuffColorFilter);
        gy1Var.invalidate();
        w2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = qh7.e1().getBoolean("currentModeVideo", false);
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
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        gy1Var.invalidate();
    }

    public final boolean B() {
        zz1 C = C();
        if (!TextUtils.equals(C.a, this.R2.a) || !yw6.M(this.R2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final void B0() {
        if (this.y6 == null && this.F0 != null) {
            yp3 yp3Var = new yp3(this.F0);
            this.y6 = yp3Var;
            yp3Var.C = true;
            yp3Var.D = true;
            yp3Var.F = 0.0f;
            yp3Var.E = ul.M(5.0f);
            tb2 F0 = F0();
            if (F0 != null) {
                if (this.K6 == null) {
                    this.K6 = new mp3();
                }
                if (F0.n == null) {
                    F0.n = new l11(this, F0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), ul.q.x);
            yp3 yp3Var2 = this.y6;
            int M = ul.M(160.0f);
            yp3Var2.getClass();
            b3b b3bVar = yp3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (ul.M(4.0f) + max) * M;
                int[] iArr = yp3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        yp3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(ul.M(24.0f), ul.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = yp3Var2.w;
                    int i2 = yp3Var2.x;
                    yp3Var2.w = 0;
                    yp3Var2.x = createBitmap.getHeight();
                    int f = yp3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = yp3Var2.i;
                        int i4 = i3 * 3;
                        b3bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    b3bVar.b(canvas, 1.0f);
                    b3bVar.a();
                    yp3Var2.k = 0;
                    yp3Var2.w = i;
                    yp3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            yw6.d0(this.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public void B2(int r41, boolean r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.B2(int, boolean):void");
    }

    public final zz1 C() {
        CharSequence textToUse;
        az1 az1Var = this.F0;
        if (az1Var == null) {
            textToUse = "";
        } else {
            textToUse = az1Var.getTextToUse();
        }
        CharSequence[] charSequenceArr = {ul.o1(textToUse)};
        ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final ip3 C0() {
        ip3 ip3Var = this.j1;
        if (ip3Var == null) {
            ip3 ip3Var2 = new ip3(getContext(), new d(this));
            this.j1 = ip3Var2;
            return ip3Var2;
        }
        return ip3Var;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        yx3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        um[] umVarArr = (um[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), um.class);
        if (umVarArr != null) {
            for (um umVar : umVarArr) {
                umVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), jm.f());
            }
        }
        t89.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(svb.ag);
        int I02 = I0(svb.Je);
        int I03 = I0(svb.Vf);
        g99 g99Var = this.h1;
        if (g99Var != null) {
            g99Var.h(I0, "Cup Red");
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
        in0 in0Var = this.K7;
        xa4 xa4Var = this.J7;
        if (z) {
            if (xa4Var.h) {
                f = xa4Var.g;
            } else {
                f = xa4Var.f;
            }
            f2 = in0Var.f ? 1.0f : 0.0f;
        } else {
            f = xa4Var.f;
            f2 = in0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final svc D0() {
        svc svcVar = this.r1;
        if (svcVar == null) {
            svc svcVar2 = new svc(getContext(), new c(this));
            this.r1 = svcVar2;
            return svcVar2;
        }
        return svcVar;
    }

    public boolean D1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.D1():boolean");
    }

    public final void D2() {
        boolean z;
        yq9 yq9Var = this.r2;
        if (yq9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            iy1 iy1Var = this.K0;
            ImageView imageView = this.S0;
            ay1 ay1Var = this.R0;
            if (z) {
                yq9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.setVisibility(8);
                }
                ay1Var.setVisibility(8);
                imageView.setVisibility(0);
                iy1Var.setLocked(!uic.h(this.R).p());
            } else {
                yq9Var.setVisibility(8);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.setVisibility(0);
                }
                ay1Var.setVisibility(0);
                imageView.setVisibility(8);
                iy1Var.setLocked(false);
            }
            u2();
            if (z2 != this.s2) {
                Q(true);
            }
        }
    }

    public final boolean E() {
        az1 az1Var;
        Editable text;
        gw1 gw1Var = this.E3;
        if (gw1Var != null && !gw1Var.z() && !this.k6) {
            ip3 ip3Var = this.j1;
            if (ip3Var == null || !ip3Var.q()) {
                if (this.s2) {
                    if (this.t2 != null) {
                        return true;
                    }
                    return false;
                } else if (this.Q3 == null && (az1Var = this.F0) != null && (text = az1Var.getText()) != null && !TextUtils.isEmpty(text.toString().trim())) {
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
        boolean y = ai3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = qh7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            if (se2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                f63 f63Var = this.f0;
                if (f63Var == null) {
                    f63Var = new f63(getContext(), 2131231516, svb.Ll);
                    this.f0 = f63Var;
                }
                f63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            gwb gwbVar = this.e2;
            if (gwbVar != null) {
                if (gwbVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                x2(i3);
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
            h0();
        }
        jy1 jy1Var = this.y2;
        if (jy1Var != null) {
            if ((jy1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            jy1 jy1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            jy1Var2.setTag(num);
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
            jy1 jy1Var3 = this.y2;
            if (jy1Var3 != null) {
                if (z4) {
                    jy1Var3.setVisibility(0);
                }
                this.y2.setPivotX(ul.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                jy1 jy1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jy1Var4, View.ALPHA, f4);
                jy1 jy1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jy1Var5, View.SCALE_X, f3);
                jy1 jy1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(jy1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new vx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        jy1 jy1Var7 = this.y2;
        if (jy1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jy1Var7.setVisibility(i2);
            jy1 jy1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            jy1Var8.setAlpha(f);
            jy1 jy1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            jy1Var9.setScaleX(f2);
            jy1 jy1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            jy1Var10.setScaleY(f5);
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

    public final tb2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tb2) {
                return (tb2) parent;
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
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.H(true, z, z2, true);
        }
        N1(false, !this.Y2);
    }

    public void F2(boolean z) {
        G2(false, z);
    }

    public final void G() {
        int i;
        if (this.T2 && this.d1) {
            e02 e02Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            e02Var.R1(5, 0, i, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.C0(0);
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
        uk5 uk5Var = this.M;
        if (uk5Var == null) {
            return;
        }
        uk5Var.u(yx3.o(ul.U2(fg6.a0(null, null, 2131743359, ijc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new tw1(this, (byte) 10)));
        uk5 uk5Var2 = this.M;
        uk5Var2.h = uk5.a(uk5Var2.getText(), this.M.getTextPaint());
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
        az1 az1Var;
        hfa hfaVar;
        hfa hfaVar2;
        AnimatorSet animatorSet;
        yx1 yx1Var;
        if (this.O3 != null) {
            c0();
            if (this.S7) {
                peer2 = this.O3.j();
                chat = null;
            } else {
                TLRPC.Chat M0 = qh7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = qh7.s1(this.R).N0(-this.F3);
                if (N0 != null) {
                    peer = N0.default_send_as;
                } else {
                    peer = null;
                }
                TLRPC.Peer peer3 = peer;
                chat = M0;
                peer2 = peer3;
            }
            if (peer2 == null && this.O3.w() != null && !this.O3.w().peers.isEmpty()) {
                peer2 = this.O3.w().peers.get(0).peer;
            }
            gw1 gw1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.w() == null || this.O3.w().peers.size() > 1) && !S0() && !W0() && (((animatorSet = this.i3) == null || !animatorSet.isRunning() || this.Y5) && (((yx1Var = this.f1) == null || yx1Var.getVisibility() != 0) && ((this.S7 || ((!se2.V(chat) || se2.k(chat)) && !se2.p0(chat))) && (gw1Var == null || gw1Var.g4 != 9)))))) {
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
                    TLRPC.Chat M02 = qh7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (hfaVar2 = this.q0) != null) {
                        hfaVar2.setAvatar(M02);
                        this.q0.setContentDescription(fg6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (hfaVar = this.q0) != null) {
                        hfaVar.setAvatar(X1);
                        this.q0.setContentDescription(fg6.a0(null, null, 2131754771, nx2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            hfa hfaVar3 = this.q0;
            if (hfaVar3 == null || hfaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = ul.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            hfa hfaVar4 = this.q0;
            if (hfaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hfaVar4.getLayoutParams();
                hfa hfaVar5 = this.q0;
                if (z3) {
                    f3 = ((-hfaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-hfaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                hfa hfaVar6 = this.q0;
                if (hfaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) hfaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                ay1 ay1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (az1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + az1Var.getLeft();
                    float translationX2 = ay1Var.getTranslationX() + ay1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    az1 az1Var2 = this.F0;
                    az1Var2.getViewTreeObserver().addOnPreDrawListener(new oz1(this, az1Var2, translationX, translationX2));
                } else if ((this.S7 || (gw1Var != null && gw1Var.a7() == 0 && gw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    hfa hfaVar7 = this.q0;
                    if (hfaVar7 != null) {
                        hfaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new nm(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new pz1(this, z3, f, f8, f7, f6));
                    duration.start();
                    hfa hfaVar8 = this.q0;
                    if (hfaVar8 != null) {
                        hfaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    hfa hfaVar9 = this.q0;
                    if (hfaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        hfaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    ay1Var.setTranslationX(f5);
                    this.H = f5;
                    z2();
                    hfa hfaVar10 = this.q0;
                    if (hfaVar10 != null) {
                        hfaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final void H() {
        cy1 cy1Var;
        gw1 gw1Var;
        if (this.M == null && (cy1Var = this.z2) != null && cy1Var.getRight() != 0 && (gw1Var = this.E3) != null && tk0.d(gw1Var.t8)) {
            SharedPreferences sharedPreferences = qh7.s1(this.R).a4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + gw1Var.a(), true)) {
                SharedPreferences.Editor edit = qh7.s1(this.R).a4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + gw1Var.a(), false).apply();
                uk5 uk5Var = new uk5(getContext(), 3);
                this.M = uk5Var;
                uk5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                G1();
                this.M.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - ul.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, n0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                uk5 uk5Var2 = this.M;
                uk5Var2.r0 = new mx1(this, (byte) 24);
                uk5Var2.d = 8000L;
                uk5Var2.w();
            }
        }
    }

    public final boolean H0(float[] fArr) {
        iy1 iy1Var = this.K0;
        if (iy1Var != null && iy1Var.p0) {
            iy1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(iy1Var.getTranslationX()), iArr[1] - Math.round(iy1Var.getTranslationY())};
            View rootView = iy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + iy1Var.k0) - iy1Var.m0 <= rootView.getWidth() && iArr[0] + iy1Var.k0 + iy1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + iy1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + iy1Var.l0;
                fArr[2] = iy1Var.m0;
                fArr[3] = i + iy1Var.n0;
                fArr[4] = i2 + iy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(qm6 qm6Var, boolean z) {
        this.z7 = qm6Var;
        if (qm6Var.m() == 1 && ((TL_bots.BotInfo) qm6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) qm6Var.n(0);
            TL_bots.BotMenuButton botMenuButton = botInfo.menu_button;
            if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                this.j0 = tL_botMenuButton.text;
                this.k0 = tL_botMenuButton.url;
                this.T7 = 3;
            } else if (!botInfo.commands.isEmpty()) {
                this.T7 = 2;
            } else {
                this.T7 = 1;
            }
        } else {
            this.T7 = 1;
        }
        gq0 gq0Var = this.o0;
        if (gq0Var != null) {
            gq0Var.E(qm6Var);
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
            x2(this.k7);
        }
        if (this.S7) {
            Y();
            boolean w = w();
            int i3 = this.R;
            if (w) {
                int[] iArr = qh7.s1(i3).W3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = nk5.b(i3, (int) starsPrice, 1);
            }
            if (this.d0 != b) {
                this.d0 = b;
                if (b > 0) {
                    int i4 = b - this.e0;
                    if (this.S7) {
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
                            i2 = svb.p7;
                        } else {
                            i2 = svb.y6;
                        }
                        numberTextView2.setTextColor(I0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new wx1(this, (byte) 3));
                }
            }
        }
    }

    public final void I() {
        boolean z;
        az1 az1Var = this.F0;
        if ((az1Var == null || TextUtils.isEmpty(az1Var.getText())) && !this.o3 && !this.Z3 && !T0()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X();
        }
        hq0 hq0Var = this.m0;
        if (hq0Var != null) {
            boolean z2 = hq0Var.f;
            if (z2 != z) {
                hq0Var.f = z;
                hq0Var.requestLayout();
                hq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                ay1 ay1Var = this.R0;
                Float valueOf = Float.valueOf(ay1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(ay1Var, valueOf);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    hashMap.put(az1Var2, Float.valueOf(az1Var2.getX()));
                }
            }
        }
    }

    public final int I0(int i) {
        if (i == svb.Uf) {
            i = svb.Pe;
        }
        nvb nvbVar = this.K4;
        if (nvbVar != null) {
            return nvbVar.j(i);
        }
        return svb.x0(null, i, false);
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
        if (this.T7 == 3) {
            return true;
        }
        return false;
    }

    public final void J1(defpackage.k97 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J1(k97, boolean, boolean):void");
    }

    public final void J2() {
        boolean z;
        iy1 iy1Var = this.K0;
        if (iy1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !u1()) {
            z = true;
        } else {
            z = false;
        }
        tw1 tw1Var = this.b6;
        ul.r(tw1Var);
        if (z) {
            ul.f3(tw1Var, 250L);
        } else {
            iy1Var.setIconDimmed(false);
        }
    }

    public final void K() {
        gw1 gw1Var = this.E3;
        if (gw1Var == null) {
            return;
        }
        A2(gw1Var.e, gw1Var.t8);
    }

    public final boolean K0() {
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void K1(k97 k97Var, String str, boolean z, boolean z2) {
        az1 az1Var;
        TLRPC.User user;
        tea b;
        String str2;
        if (str != null && getVisibility() == 0 && (az1Var = this.F0) != null) {
            gca gcaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = az1Var.getText().toString();
                if (k97Var != null && ai3.y(this.F3)) {
                    user2 = qh7.s1(this.S.a).X1(Long.valueOf(k97Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = xg4.y(str, "@", ijc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = f10.l(str, " ");
                    l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
                    str2 = l.toString();
                }
                this.G3 = true;
                this.F0.setText(str2);
                az1 az1Var2 = this.F0;
                az1Var2.setSelection(az1Var2.getText().length());
                this.G3 = false;
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.T0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    n1();
                }
            } else if (this.H0 > 0 && !c()) {
                e02 e02Var2 = this.O3;
                if (e02Var2 != null) {
                    i02 i02Var = this.G0;
                    e02Var2.d1(i02Var, ((tta) i02Var.c).getText(), true);
                }
            } else {
                if (k97Var != null && ai3.y(this.F3)) {
                    user = qh7.s1(this.S.a).X1(Long.valueOf(k97Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = tea.b(xg4.y(str, "@", ijc.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = tea.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                gw1 gw1Var = this.E3;
                if (gw1Var != null) {
                    gcaVar = gw1Var.X6();
                }
                b.K = gcaVar;
                b.O = this.n7;
                this.n7 = 0L;
                this.K0.setEffect(0L);
                u(b);
                vea.B(this.R).q0(b);
            }
        }
    }

    public final long K2(String str, Runnable runnable) {
        long j;
        to1 to1Var;
        RecordCircle recordCircle;
        if (!TextUtils.isEmpty(str)) {
            this.R6 = true;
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
                    to1Var = new to1(this, str, runnable, (byte) 9);
                    if (j > 0 && runnable != null) {
                        to1Var.run();
                        return j;
                    }
                    ul.f3(to1Var, j);
                    return j;
                }
            }
            G();
            to1Var = new to1(this, str, runnable, (byte) 9);
            if (j > 0) {
            }
            ul.f3(to1Var, j);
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
        nvb nvbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        cy1 cy1Var = this.g2;
        ay1 ay1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((nvbVar = this.K4) == null ? svb.I.o() : nvbVar.b())) {
            if (this.o7 == null) {
                this.o7 = new Paint();
            }
            Paint paint = this.p7;
            if (paint == null) {
                paint = new Paint();
                this.p7 = paint;
            }
            Paint[] paintArr = {this.o7, paint};
            for (int i2 = 0; i2 < 2; i2++) {
                Paint paint2 = paintArr[i2];
                blendMode = BlendMode.PLUS;
                paint2.setBlendMode(blendMode);
                paint2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.o7.setAlpha(179);
            this.o7.setColorFilter(new PorterDuffColorFilter(qo2.f(0.2f, -1, I0(svb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.p7.setAlpha(138);
            this.q7 = true;
            S1(ay1Var, true, this.o7);
            S1(cy1Var, true, this.o7);
            az1 az1Var = this.F0;
            if (az1Var != null && az1Var.length() == 0) {
                z = true;
            }
            S1(az1Var, z, this.p7);
        } else if (this.q7) {
            this.q7 = false;
            S1(ay1Var, false, null);
            S1(cy1Var, false, null);
            S1(this.F0, false, null);
        }
    }

    public final void L0() {
        uk5 uk5Var = this.O;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = this.M;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        ul.e3(new mx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            yt7 f = yt7.f(this.R);
            int i2 = yt7.n2;
            f.n(this, i2);
            yt7 f2 = yt7.f(this.R);
            int i3 = yt7.q2;
            f2.n(this, i3);
            yt7 f3 = yt7.f(this.R);
            int i4 = yt7.r2;
            f3.n(this, i4);
            yt7 f4 = yt7.f(this.R);
            int i5 = yt7.o2;
            f4.n(this, i5);
            yt7 f5 = yt7.f(this.R);
            int i6 = yt7.Z5;
            f5.n(this, i6);
            yt7 f6 = yt7.f(this.R);
            int i7 = yt7.p2;
            f6.n(this, i7);
            yt7 f7 = yt7.f(this.R);
            int i8 = yt7.m2;
            f7.n(this, i8);
            yt7 f8 = yt7.f(this.R);
            int i9 = yt7.s;
            f8.n(this, i9);
            yt7 f9 = yt7.f(this.R);
            int i10 = yt7.t2;
            f9.n(this, i10);
            yt7 f10 = yt7.f(this.R);
            int i11 = yt7.v2;
            f10.n(this, i11);
            yt7 f11 = yt7.f(this.R);
            int i12 = yt7.g2;
            f11.n(this, i12);
            yt7 f12 = yt7.f(this.R);
            int i13 = yt7.B0;
            f12.n(this, i13);
            yt7 f13 = yt7.f(this.R);
            int i14 = yt7.K;
            f13.n(this, i14);
            yt7 f14 = yt7.f(this.R);
            int i15 = yt7.p1;
            f14.n(this, i15);
            yt7 f15 = yt7.f(this.R);
            int i16 = yt7.u2;
            f15.n(this, i16);
            yt7 f16 = yt7.f(this.R);
            int i17 = yt7.U2;
            f16.n(this, i17);
            yt7 f17 = yt7.f(this.R);
            int i18 = yt7.b3;
            f17.n(this, i18);
            yt7 f18 = yt7.f(this.R);
            int i19 = yt7.k5;
            f18.n(this, i19);
            yt7 f19 = yt7.f(this.R);
            int i20 = yt7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            yt7.f(this.R).b(this, i2);
            yt7.f(this.R).b(this, i3);
            yt7.f(this.R).b(this, i4);
            yt7.f(this.R).b(this, i5);
            yt7.f(this.R).b(this, i6);
            yt7.f(this.R).b(this, i7);
            yt7.f(this.R).b(this, i8);
            yt7.f(this.R).b(this, i9);
            yt7.f(this.R).b(this, i10);
            yt7.f(this.R).b(this, i11);
            yt7.f(this.R).b(this, i12);
            yt7.f(this.R).b(this, i13);
            yt7.f(this.R).b(this, i14);
            yt7.f(this.R).b(this, i15);
            yt7.f(this.R).b(this, i16);
            yt7.f(this.R).b(this, i17);
            yt7.f(this.R).b(this, i18);
            yt7.f(this.R).b(this, i19);
            yt7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (ai3.y(this.F3)) {
            this.A0 = se2.q(qh7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            gw1 gw1Var = this.E3;
            if (gw1Var != null && gw1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            F2(z2);
        }
    }

    public final boolean L2() {
        az1 az1Var;
        if (this.R6) {
            return true;
        }
        if (this.s1 && ((az1Var = this.F0) == null || az1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        k97 k97Var;
        az1 az1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        fbd fbdVar;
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
        if (i > ul.M(50.0f) && this.o3 && !ul.E) {
            if (z) {
                this.n3 = i;
                qh7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                qh7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        kua kuaVar = this.b2;
        gw1 gw1Var = this.E3;
        if (T0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (gw1Var != null && gw1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) gw1Var.getParentLayout()).u(false);
            }
            if (this.U2 == 1) {
                qz1 qz1Var = this.w2;
                if (!qz1Var.f) {
                    i2 = Math.min(qz1Var.getKeyboardHeight(), i2);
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
            qz1 qz1Var2 = this.w2;
            if (qz1Var2 != null) {
                qz1Var2.setPanelHeight(i2);
                fbd fbdVar2 = this.H7;
                if (fbdVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((ibd) fbdVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = ul.q.x) || layoutParams.height != i2) && ((fbdVar = this.H7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (fbdVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (kuaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        kuaVar.requestLayout();
                        k1();
                        if (this.X2 && !this.o3 && i6 != this.p3 && t1()) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            if (this.H7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(this.p3 - i6, 0.0f));
                            } else {
                                animatorSet.playTogether(ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, this.p3 - i6, 0.0f));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new wx1(this, (byte) 0));
                            ul.f3(this.M4, 50L);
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
        } else if (!this.o3 && !T0() && (k97Var = this.b3) != null && this.I3 != k97Var && !J0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(gw1Var) && (((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            jb jbVar = kuaVar.I;
            if (jbVar.f) {
                jbVar.j();
            } else {
                jbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !T0()) {
            this.p3 = 0;
            kuaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            ul.r(this.g4);
        }
        k1();
    }

    public final void M0(boolean z) {
        N0(z, false, true);
    }

    public final void M1(defpackage.k97 r19, defpackage.f97 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(k97, f97, boolean):void");
    }

    public final void M2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || qh7.e1().getBoolean("asr_live_text", true)) {
                svc svcVar = this.r1;
                if (svcVar != null && svcVar.K && ((b = svcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        ul.e3(new tw1(this, (byte) 9));
                        return;
                    }
                    svcVar.k("field: record state " + i, true);
                } else if (svcVar != null && svcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        svcVar.k("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (svcVar != null) {
                        svcVar.k("record state " + i, true);
                    }
                } else {
                    ul.e3(new tw1(this, (byte) 9));
                }
            }
        }
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        k97 k97Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (u64.g(this.R).e(str, this.z7) > 0 || ((k97Var = this.I3) != null && k97.d3(k97Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        in0 in0Var = this.M7;
        if (in0Var.f != z2) {
            z3 = true;
        }
        in0Var.a(z2, z);
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            iy1Var.y = z2;
            iy1Var.invalidate();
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
                    qh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
            }
            if ((z && this.G2 != 0) || z2) {
                Y1(0, true);
                tz1 tz1Var = this.V0;
                if (tz1Var != null) {
                    tz1Var.s(true);
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                }
                Z1(false, true, false, true);
                if (this.n4) {
                    Q(true);
                    return true;
                }
            } else if (this.G2 != 0) {
                Y1(0, false);
                this.V0.s(false);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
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
        m02 m02Var;
        az1 az1Var;
        yx1 yx1Var;
        ay1 ay1Var = this.R0;
        if (ay1Var != null) {
            if (this.l3 || ((yx1Var = this.f1) != null && yx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            m02 m02Var2 = m02.f;
            m02 m02Var3 = m02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    m02Var = m02.d;
                } else {
                    return;
                }
            } else {
                tz1 tz1Var = this.V0;
                if (tz1Var == null) {
                    currentPage = qh7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = tz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())))) {
                    if (currentPage == 1) {
                        m02Var = m02.c;
                    } else {
                        m02Var = m02Var2;
                    }
                } else {
                    m02Var = m02Var3;
                }
            }
            if (!this.A0 && m02Var == m02Var3) {
                m02Var3 = m02Var2;
            } else if (this.b || m02Var == m02Var3) {
                m02Var3 = m02Var;
            }
            ay1Var.j(m02Var3, z2);
            if (m02Var3 == m02Var2 && this.V0 == null) {
                yw6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = qh7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    yx3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void N2() {
        if ((this.r1 != null || jbf.a()) && !this.N2 && !this.l1) {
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
                if4.g(e, true);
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
        if (ai3.y(this.F3)) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            if (se2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = se2.s(M0);
            this.z0 = se2.v(M0);
        } else {
            z = false;
        }
        if (!fma.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (fma.K0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = qh7.e1();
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
        poc pocVar = this.g1;
        if (pocVar != null) {
            pocVar.a(true);
        }
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        poc pocVar2 = this.g1;
        if (pocVar2 != null) {
            pocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        yx1 yx1Var = this.f1;
        if (yx1Var != null) {
            yx1Var.setVisibility(8);
        }
        X0();
    }

    public final void P1(CharSequence charSequence, boolean z) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            this.G3 = true;
            az1Var.setText(charSequence);
            this.F0.g(true);
            az1 az1Var2 = this.F0;
            az1Var2.setSelection(az1Var2.getText().length());
            this.G3 = false;
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.T0(this.F0.getText(), true, z);
            }
        }
    }

    public final void Q(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.Q(boolean):void");
    }

    public void Q0(boolean z) {
        if (this.v2 != null && this.U3) {
            mx1 mx1Var = this.W;
            if (mx1Var != null) {
                ul.r(mx1Var);
            }
            this.U3 = false;
            this.V3 = false;
            if (this.W3) {
                this.K7.a(false, z);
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
            Point point = ul.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int M = ((((this.d2 - ul.m) - ul.n) - ul.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, ul.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                wy1 wy1Var = this.i4;
                if (i2 > M) {
                    tw1 tw1Var = new tw1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = tw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        fbd fbdVar = this.H7;
                        int i3 = this.s4 - i;
                        if (fbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i3), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new xw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(n63.f);
                        animatorSet2.addListener(new v5(this, tw1Var, (byte) 10));
                        this.q4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.H7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    this.b2.requestLayout();
                    az1 az1Var = this.F0;
                    if (az1Var != null) {
                        int selectionStart = az1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        az1 az1Var2 = this.F0;
                        az1Var2.setText(az1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    fbd fbdVar2 = this.H7;
                    int i4 = this.s4 - i;
                    if (fbdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i4), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new xw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(n63.f);
                    animatorSet3.addListener(new wx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                fbd fbdVar3 = this.H7;
                if (fbdVar3 != null) {
                    ((ibd) fbdVar3).h(M);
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
        az1 az1Var;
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
            int M = ul.M(40.0f);
            hfa hfaVar = this.q0;
            if (hfaVar != null && hfaVar.getVisibility() == 0) {
                i = ul.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        g99 g99Var = this.h1;
        if (g99Var != null) {
            g99Var.setTranslationX(f8);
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
        yx1 yx1Var = this.p2;
        yx1Var.setTranslationX(f7);
        this.z1 = f3;
        yx1Var.setAlpha((1.0f - this.y1) * f3);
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
            wc9 wc9Var = this.i1;
            if (wc9Var != null) {
                wc9Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float T1 = ul.T1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(az1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(T1);
            this.F0.setScaleY(T1);
            this.F0.setHintRightOffset(ul.W1(f3, ul.M(60.0f), 0));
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
        animatorSet.setInterpolator(n63.g);
        return animatorSet;
    }

    public final void S() {
        this.O7 = D(true);
        s0();
        float D = D(false);
        if (this.N7 != D) {
            this.N7 = D;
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
        float f = this.K7.e;
        if (this.v2 != null) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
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
        if (this.g7 != z) {
            yx1 yx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yx1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = ul.M(9.0f) + i;
            yx1Var.setLayoutParams(layoutParams);
            this.g7 = z;
            int M = ul.M(44.0f);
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
        if (this.S7 == z) {
            return;
        }
        this.S7 = z;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.g2.setVisibility(i);
        if (z) {
            ul.D2(this.x2);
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
        x2(this.k7);
        Q(false);
    }

    public final void U() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            yw6.d0(this.R).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), "", null, null, null, null, 0L, false, true, null);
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
                ofFloat.addUpdateListener(new xw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(n63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        tb2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        yx1 yx1Var = this.f1;
        if (yx1Var != null) {
            yx1Var.invalidate();
        }
    }

    public final void V() {
        ul.v1(this.F0);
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
        cy1 cy1Var = new cy1(this, getContext(), (byte) 2);
        this.m2 = cy1Var;
        yh9 yh9Var = new yh9(getContext());
        this.J2 = yh9Var;
        cy1Var.setImageDrawable(yh9Var);
        yh9 yh9Var2 = this.J2;
        int i = svb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nvb nvbVar = this.K4;
        qwb.x(this, yh9Var2, i, nvbVar, mode);
        this.J2.a(2131231503, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        cy1 cy1Var2 = this.m2;
        int i2 = svb.i6;
        qwb.R(cy1Var2, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
        this.m2.setVisibility(8);
        ul.V3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, n0f.o(44, 44));
        this.m2.setOnClickListener(new ww1(this, (byte) 19));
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
        m02 m02Var;
        int i;
        String M0;
        String str;
        gy1 gy1Var = this.c1;
        if (gy1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = qh7.e1();
            boolean z3 = false;
            if (ai3.y(this.F3)) {
                TLRPC.Chat M02 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (se2.T(M02) && !M02.megagroup) {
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
            m02Var = m02.b;
        } else {
            m02Var = m02.a;
        }
        gy1Var.j(m02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        gy1Var.setContentDescription(fg6.M0(i, null));
        if (k0()) {
            M0 = fg6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = fg6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        gy1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            hq0 hq0Var = new hq0(getContext());
            this.m0 = hq0Var;
            hq0Var.setOnClickListener(new ww1(this, (byte) 10));
            this.n2.addView(this.m0, n0f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            ul.V3(this.m0, false, 1.0f, true, false);
            hq0 hq0Var2 = this.m0;
            if (!hq0Var2.f) {
                hq0Var2.f = true;
                hq0Var2.h = 1.0f;
                hq0Var2.requestLayout();
                hq0Var2.invalidate();
            }
        }
    }

    public final void X1(k97 k97Var, vv1 vv1Var, k97 k97Var2) {
        boolean z;
        k97 k97Var3;
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.U7() && this.J3 != k97Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (k97Var != null) {
            if (this.L3 == null && (k97Var3 = this.b3) != this.I3) {
                this.L3 = k97Var3;
            }
            this.I3 = k97Var;
            this.K3 = vv1Var;
            this.J3 = k97Var2;
            if (gw1Var == null || !gw1Var.x4 || gw1Var.m4 != k97Var) {
                J1(k97Var, true, true);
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
        e02 e02Var = this.O3;
        if (e02Var != null) {
            storyItem = e02Var.K0();
        }
        MediaController z2 = MediaController.z();
        k97 threadMessage = getThreadMessage();
        z2.r1 = k97Var;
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
        this.c0.setTextColor(I0(svb.y6));
        this.c0.setTypeface(ul.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), n0f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Y0() {
        if (!c() && !this.M7.f) {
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
                tz1 tz1Var = this.V0;
                if (tz1Var != null) {
                    tz1Var.Z();
                }
            } else {
                float f2 = this.x0;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.w0 = ofFloat;
                ofFloat.addUpdateListener(new xw1(this, (byte) 5));
                this.w0.addListener(new vx1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(n63.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        iy1 iy1Var = new iy1(this, getContext(), this.K4);
        this.u2 = iy1Var;
        iy1Var.setContentDescription(fg6.M0(2131751232, null));
        if (z) {
            b7f.a(this.u2);
        }
        this.o2.addView(this.u2, n0f.e(44, 44, 85));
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
        jb jbVar = this.V;
        if ((jbVar == null || !jbVar.f) && !this.a4 && this.V0 != null) {
            if (z3 || this.o4 != z) {
                this.o4 = z;
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.b1();
                }
                Point point = ul.q;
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
                io ioVar = this.z4;
                wy1 wy1Var = this.i4;
                kua kuaVar = this.b2;
                if (z5) {
                    if (z4) {
                        yt7.e().k(yt7.l1, 1);
                    }
                    int height = kuaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - ul.m) - ul.n) - ul.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, ul.M(175.0f) + i);
                    }
                    if (this.H7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    kuaVar.requestLayout();
                    if (this.i6) {
                        kuaVar.setForeground(new ec1(this));
                    }
                    az1 az1Var = this.F0;
                    if (az1Var != null) {
                        int selectionStart = az1Var.getSelectionStart();
                        int selectionEnd = this.F0.getSelectionEnd();
                        az1 az1Var2 = this.F0;
                        az1Var2.setText(az1Var2.getText());
                        this.F0.setSelection(selectionStart, selectionEnd);
                    }
                    if (z2) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        fbd fbdVar = this.H7;
                        int i2 = this.s4 - i;
                        if (fbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, wy1Var, -i2), ObjectAnimator.ofInt(this.V0, wy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(n63.f);
                        if (this.H7 == null) {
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
                                            int i4 = ChatActivityEnterView.W7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.W7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet2.addListener(new wx1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        ioVar.d();
                        this.r4 = 0.0f;
                        kuaVar.invalidate();
                        animatorSet2.start();
                    } else {
                        this.r4 = 1.0f;
                        if (this.H7 == null) {
                            setTranslationY(-(this.s4 - i));
                            this.V0.setTranslationY(-(this.s4 - i));
                        }
                        AnimatedArrowDrawable animatedArrowDrawable = this.u4;
                        if (animatedArrowDrawable != null) {
                            animatedArrowDrawable.setAnimationProgress(1.0f);
                        }
                    }
                    fbd fbdVar2 = this.H7;
                    if (fbdVar2 != null) {
                        ((ibd) fbdVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        yt7.e().k(yt7.m1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.H7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, wy1Var, 0), ObjectAnimator.ofInt(this.V0, wy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(n63.f);
                        if (this.H7 == null) {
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
                                            int i4 = ChatActivityEnterView.W7;
                                            chatActivityEnterView.r4 = Math.abs(chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3)));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                        default:
                                            int i5 = ChatActivityEnterView.W7;
                                            chatActivityEnterView.r4 = chatActivityEnterView.getTranslationY() / (-(chatActivityEnterView.s4 - i3));
                                            chatActivityEnterView.b2.invalidate();
                                            return;
                                    }
                                }
                            });
                        }
                        animatorSet3.addListener(new vn(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        kuaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        ioVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.H7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        kuaVar.requestLayout();
                        kuaVar.setForeground(null);
                        kuaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    fbd fbdVar3 = this.H7;
                    if (fbdVar3 != null) {
                        ((ibd) fbdVar3).h(i);
                    }
                }
                cy1 cy1Var = this.T0;
                if (cy1Var != null) {
                    if (this.o4) {
                        cy1Var.setContentDescription(fg6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        cy1Var.setContentDescription(fg6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final boolean a() {
        ip3 ip3Var = this.j1;
        if (ip3Var != null && ip3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.d1 != uic.t0) {
            this.c2.removeView(tz1Var);
            tz1Var = null;
            this.V0 = null;
        }
        if (tz1Var != null) {
            return;
        }
        boolean z2 = this.x3;
        Context context = getContext();
        TLRPC.ChatFull chatFull = this.S2;
        boolean z3 = this.i6;
        boolean z4 = this.U0;
        if (this.H7 != null) {
            z = true;
        } else {
            z = false;
        }
        tz1 tz1Var2 = new tz1(this, this.E3, z2, context, chatFull, this.b2, z3, this.K4, z4, z);
        this.V0 = tz1Var2;
        tz1Var2.w0 = true;
        if (!this.i6) {
            tz1Var2.updateColors();
        }
        this.V0.H(true, this.y3, this.z3, true);
        this.V0.setVisibility(8);
        this.V0.setShowing(false);
        if (this.H7 != null) {
            tz1 tz1Var3 = this.V0;
            tz1Var3.x0 = false;
            tz1Var3.setShouldDrawBackground(false);
            this.V0.W0 = true;
        }
        this.V0.setDelegate(new xz1(this));
        this.V0.setDragListener(new zkc(this));
        tz1 tz1Var4 = this.V0;
        if (tz1Var4 != null) {
            tz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final void a1(TLRPC.Document document, String str, g97 g97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                i02 i02Var = this.G0;
                e02Var.d1(i02Var, ((tta) i02Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.G2 != 0) {
            Y1(0, true);
            this.V0.s(true);
            this.V0.z();
        }
        Z1(false, true, false, true);
        e02 e02Var2 = this.O3;
        gca gcaVar = null;
        if (e02Var2 != null) {
            storyItem = e02Var2.K0();
        } else {
            storyItem = null;
        }
        vea B = vea.B(this.R);
        long j = this.F3;
        k97 k97Var = this.I3;
        k97 threadMessage = getThreadMessage();
        vv1 vv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            gcaVar = gw1Var.X6();
        }
        B.t0(document, str, j, k97Var, threadMessage, storyItem, vv1Var, g97Var, z, i, i2, z3, obj, gcaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        e02 e02Var3 = this.O3;
        if (e02Var3 != null) {
            e02Var3.v(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        yw6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
    }

    public final void a2(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.m5 != z || !z2) {
            ImageView imageView = this.l2;
            int i = 0;
            if (imageView == null) {
                if (z || this.S7) {
                    if (imageView == null) {
                        ImageView imageView2 = new ImageView(getContext());
                        this.l2 = imageView2;
                        imageView2.setScaleType(ImageView.ScaleType.CENTER);
                        ImageView imageView3 = this.l2;
                        int i2 = svb.Ll;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        nvb nvbVar = this.K4;
                        qwb.s(imageView3, i2, nvbVar, mode);
                        this.l2.setImageResource(2131231520);
                        ImageView imageView4 = this.l2;
                        int i3 = svb.i6;
                        qwb.R(imageView4, svb.f0(I0(i3), 1, -1), null, qwb.M(i3), nvbVar);
                        if (this.S7) {
                            this.l2.setTranslationX(ul.M(42.0f));
                            this.o2.addView(this.l2, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, n0f.o(44, 44));
                        }
                        this.l2.setOnClickListener(new ww1(this, (byte) 1));
                        this.l2.setContentDescription(fg6.M0(2131754917, null));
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
                if (this.S7) {
                    this.l2.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2.getAlpha(), f2);
                this.n5 = ofFloat;
                ofFloat.addUpdateListener(new xw1(this, (byte) 10));
                this.n5.addListener(new vx1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(n63.h);
                this.n5.start();
            } else {
                this.l2.setScaleX(f);
                this.l2.setScaleY(f);
                this.l2.setAlpha(f2);
                if (this.S7) {
                    ImageView imageView5 = this.l2;
                    if (!z) {
                        i = 8;
                    }
                    imageView5.setVisibility(i);
                }
            }
            x2(this.k7);
            if (z3) {
                Q(true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Je));
        hashSet.add(Integer.valueOf(svb.Vf));
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.Tf));
        hashSet.add(Integer.valueOf(svb.Sf));
        hashSet.add(Integer.valueOf(svb.Pe));
    }

    @Override
    public final boolean b() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.M4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        cy1 cy1Var = new cy1(this, getContext(), (byte) 3);
        this.T0 = cy1Var;
        cy1Var.setScaleType(ImageView.ScaleType.CENTER);
        cy1 cy1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(svb.Ll), false);
        this.u4 = animatedArrowDrawable;
        cy1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        cy1 cy1Var3 = this.T0;
        int i = svb.i6;
        qwb.R(cy1Var3, svb.f0(I0(i), 1, -1), null, qwb.M(i), this.K4);
        this.p2.addView(this.T0, n0f.e(44, 44, 85));
        this.T0.setOnClickListener(new ww1(this, (byte) 9));
        this.T0.setContentDescription(fg6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        k97 k97Var;
        gw1 gw1Var;
        if (this.I3 != null && (gw1Var = this.E3) != null && gw1Var.x4 && gw1Var.c() == this.I3.f1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.I3 != null && !z) || zq0.d(this.R, this.F3)) {
            k97Var = this.I3;
        } else if (ai3.y(this.F3)) {
            k97Var = this.b3;
        } else {
            k97Var = null;
        }
        k97 k97Var2 = this.I3;
        if (k97Var2 == null || z) {
            k97Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, k97Var, k97Var2, null);
        if (this.I3 != null && !z) {
            o1();
            J1(this.L3, true, false);
        } else {
            k97 k97Var3 = this.b3;
            if (k97Var3 != null && k97Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                qh7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
            }
        }
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.v(null, true, 0, 0, 0L);
        }
    }

    public final void b2(boolean z, boolean z2) {
        bwc bwcVar;
        if (this.J1 && (bwcVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                wc9 wc9Var = this.i1;
                float f = 1.0f;
                if (wc9Var != null) {
                    bwcVar.c(Math.round(Math.max(1.0f, (wc9Var.w - wc9Var.s) * wc9Var.r)));
                }
                if (z) {
                    ul.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    ul.v1(this.S1.c);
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
                    ofFloat.addUpdateListener(new xw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(n63.h);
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
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.W7()) {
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
        nvb nvbVar = this.K4;
        az1 az1Var = new az1(this, context, nvbVar);
        this.F0 = az1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            az1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new lx1(this));
        gw1 gw1Var = this.E3;
        if (gw1Var != null && gw1Var.getParentLayout() != null && ((ActionBarLayout) gw1Var.getParentLayout()).b) {
            this.F0.setWindowView(gw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (gw1Var != null) {
            encryptedChat = gw1Var.h;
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
        az1 az1Var2 = this.F0;
        int inputType = az1Var2.getInputType() | 147456;
        this.a = inputType;
        az1Var2.setInputType(inputType);
        w2(false);
        this.F0.setSingleLine(false);
        this.F0.setMaxLines(6);
        boolean z = true;
        this.F0.setTextSize(1, 18.0f);
        this.F0.setGravity(80);
        this.F0.setPadding(0, ul.M(9.0f), 0, ul.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        qwb.X(this.F0, svb.Le, nvbVar);
        qwb.G(this.F0, svb.Yc, nvbVar);
        qwb.C(this.F0, svb.lg, nvbVar);
        az1 az1Var3 = this.F0;
        int i4 = svb.Me;
        qwb.A(az1Var3, i4, nvbVar);
        qwb.D(this.F0, i4, nvbVar);
        qwb.v(this.F0, svb.Ne, nvbVar);
        qwb.y(this.F0, svb.mg, nvbVar);
        az1 az1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = n0f.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        yx1 yx1Var = this.n2;
        yx1Var.addView(az1Var4, 1, d);
        yq9 yq9Var = new yq9(this.R, nvbVar, getContext());
        this.r2 = yq9Var;
        yq9Var.setAllowActions(false);
        this.r2.setMaxHeight(ul.M(150.0f));
        this.r2.setMinHeight(ul.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(ul.M(8.0f), ul.M(9.0f), ul.M(8.0f), ul.M(10.0f));
        this.r2.setOnClickListener(new ww1(this, (byte) 13));
        yq9 yq9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        yx1Var.addView(yq9Var2, 2, n0f.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new bz1(this));
        this.F0.setOnEditorActionListener(new cz1(this, (byte) 0));
        this.F0.addTextChangedListener(new dz1(this));
        this.F0.addTextChangedListener(new ez1(this));
        this.F0.addTextChangedListener(new ui());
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
        w2(false);
        if (gw1Var == null || !gw1Var.getFragmentBeginToShow()) {
            z = false;
        }
        F2(z);
        if (gw1Var != null) {
            gw1Var.H4(false, false);
        }
        x2(this.k7);
    }

    public final rc c1() {
        rc rcVar = new rc(getContext());
        Drawable drawable = (Drawable) rcVar.b;
        rcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ul.f3(new qc(rcVar, (byte) 2), 160L);
        return rcVar;
    }

    public final void c2(boolean z) {
        gw1 gw1Var;
        ip3 ip3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (gw1Var = this.E3) != null && !gw1Var.z() && ((ip3Var = this.j1) == null || !ip3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.t6 != z2) {
            if (z2) {
                qh7.s1(this.R).Q1().b();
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
            scaleX.scaleY(f3).setInterpolator(n63.h).setDuration(420L).withEndAction(new cx1(this, z2, (byte) 1)).start();
            if (z2) {
                rc rcVar = this.h2;
                Objects.requireNonNull(rcVar);
                imageView.postDelayed(new qc(rcVar, (byte) 1), 220L);
                uk5 uk5Var = this.N;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    this.N = null;
                }
                if (qh7.e1().getInt("aihintshown", 0) < 3) {
                    uk5 uk5Var2 = new uk5(getContext(), 3);
                    this.N = uk5Var2;
                    uk5Var2.q(true);
                    this.N.u(fg6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + ul.M(4.0f));
                    addView(this.N, n0f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    uk5 uk5Var3 = this.N;
                    uk5Var3.r0 = new ex1(this, uk5Var2, (byte) 1);
                    uk5Var3.d = 4000L;
                    uk5Var3.w();
                    qh7.e1().edit().putInt("aihintshown", qh7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            uk5 uk5Var4 = this.N;
            if (uk5Var4 != null) {
                uk5Var4.f(true);
                this.N = null;
            }
        }
    }

    @Override
    public final void d(TextWatcher textWatcher) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.addTextChangedListener(textWatcher);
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
        yx1 yx1Var = new yx1(this, getContext(), (byte) 3);
        this.f1 = yx1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        yx1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, n0f.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(fg6.M0(2131751556, "Delete"));
        g99 g99Var = this.h1;
        int i2 = svb.i6;
        kg0 f0 = svb.f0(I0(i2), 1, -1);
        mwb M = qwb.M(i2);
        nvb nvbVar = this.K4;
        qwb.R(g99Var, f0, null, M, nvbVar);
        this.f1.addView(this.h1, n0f.c(44.0f, 44));
        this.h1.setOnClickListener(new ww1(this, (byte) 18));
        poc pocVar = new poc(getContext());
        this.g1 = pocVar;
        pocVar.setVisibility(4);
        poc pocVar2 = this.g1;
        pocVar2.T = !this.i6;
        pocVar2.setRoundFrames(true);
        this.g1.setDelegate(new ly1(this, (byte) 0));
        this.f1.addView(this.g1, n0f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(ul.M(14.0f));
        view.b = context.getDrawable(2131232815);
        view.a = svb.b0(ul.M(5.0f), svb.x0(null, svb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        wc9 wc9Var = new wc9(getContext(), nvbVar);
        this.i1 = wc9Var;
        this.f1.addView(wc9Var, n0f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        x2(this.k7);
    }

    public final float d1(FrameLayout frameLayout) {
        float measuredHeight = getMeasuredHeight() - this.J7.f;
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
        return frameLayout.getHeight() - ul.M(44.0f);
    }

    public final void d2(boolean z) {
        Editable editable;
        String str;
        int i;
        if (!this.N2 && this.K0 != null && getWidth() != 0) {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                editable = az1Var.getText();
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
                long j = V7;
                if (j == 0) {
                    try {
                        j = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0).lastUpdateTime;
                        V7 = j;
                    } catch (Exception unused) {
                        j = 1;
                        V7 = 1L;
                    }
                }
                sb.append(j);
                String sb2 = sb.toString();
                SharedPreferences e1 = qh7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    uk5 uk5Var = this.F6;
                    if (uk5Var == null || !uk5Var.W || this.G6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.G6 = z;
                        uk5 uk5Var2 = this.F6;
                        if (uk5Var2 != null) {
                            uk5Var2.f(true);
                            this.F6 = null;
                        }
                        uk5 uk5Var3 = new uk5(getContext(), 3);
                        this.F6 = uk5Var3;
                        uk5Var3.r(13.0f);
                        setHintGlass(uk5Var3);
                        uk5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        uk5Var3.u(ul.U2(fg6.M0(i, null)));
                        addView(uk5Var3, n0f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        v1(uk5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, uk5Var3, (byte) 1));
                        uk5Var3.r0 = new ex1(this, uk5Var3, (byte) 0);
                        uk5Var3.d = 3500L;
                        uk5Var3.w();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        iy1 iy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        cy1 cy1Var;
        long j;
        m02 m02Var;
        int i3;
        int i4 = 0;
        if (i == yt7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
            }
        } else if (i == yt7.n4) {
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.Q.m1();
            }
            qz1 qz1Var = this.w2;
            if (qz1Var != null) {
                ArrayList arrayList = qz1Var.n;
                while (i4 < arrayList.size()) {
                    ((pr0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            az1 az1Var = this.F0;
            if (az1Var != null) {
                az1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == yt7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    qh7 s1 = qh7.s1(this.S.a);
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
        } else if (i == yt7.s) {
            az1 az1Var2 = this.F0;
            if (az1Var2 != null && az1Var2.isFocused()) {
                ul.v1(this.F0);
            }
        } else {
            int i5 = yt7.o2;
            int i6 = yt7.p2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == yt7.n2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        gy1 gy1Var = this.c1;
                        if (gy1Var != null) {
                            if (booleanValue) {
                                m02Var = m02.a;
                            } else {
                                m02Var = m02.b;
                            }
                            gy1Var.j(m02Var, true);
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
                        k02 k02Var = this.Z0;
                        if (k02Var != null) {
                            k02Var.a(this.X1);
                        }
                        g02 g02Var = this.a2;
                        if (g02Var != null) {
                            g02Var.e = false;
                        }
                    }
                } else if (i == yt7.q2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.j7 = SystemClock.uptimeMillis() + j;
                    ul.f3(new mx1(this, (byte) 6), j + 16);
                } else if (i == yt7.r2) {
                    this.j7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    k02 k02Var2 = this.Z0;
                    if (k02Var2 != null) {
                        k02Var2.a(this.X1);
                    }
                    Q(true);
                    this.u3 = true;
                    B2(0, true);
                } else if (i == yt7.t2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.j7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof lmc) {
                            lmc lmcVar = (lmc) obj;
                            this.T3 = lmcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = lmcVar.r;
                            poc pocVar = this.g1;
                            if (pocVar != null) {
                                pocVar.setVideoPath(str);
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
                                long e = uic.h(this.R).e();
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
                                this.S3 = new k97(uic.t0, tL_message, false, true);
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
                                if (z && (cy1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    cy1Var.setAlpha(0.0f);
                                    cy1Var.setScaleX(0.0f);
                                    cy1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                wc9 wc9Var = this.i1;
                                String str2 = this.R3;
                                if (!wc9Var.T) {
                                    wc9Var.r = (float) d;
                                    wc9Var.s = f;
                                    wc9Var.w = f2;
                                    wc9Var.x = false;
                                    wc9Var.h.t(ul.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    wc9Var.f.a(false, false);
                                    inc incVar = wc9Var.n;
                                    if (incVar == null) {
                                        incVar = new inc();
                                        wc9Var.n = incVar;
                                        incVar.K = new pm4(wc9Var);
                                    }
                                    incVar.i0(Uri.fromFile(new File(str2)), "other");
                                    wc9Var.i(false);
                                    wc9Var.L = 0;
                                    wc9Var.M = bArr;
                                    Bitmap bitmap = wc9Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        wc9Var.S0 = null;
                                    }
                                    wc9Var.V0 = null;
                                    wc9Var.W0 = false;
                                    wc9Var.P0 = -1;
                                    wc9Var.I0.a();
                                    wc9Var.H0.a();
                                    wc9Var.invalidate();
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
                                if (z && qh7.e1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
                                    D0().t();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.v(null, true, 0, 0, 0L);
                        }
                    }
                } else if (i == yt7.v2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == yt7.g2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.z().H(this.S3)) {
                        k97 k97Var = MediaController.z().v0;
                        k97 k97Var2 = this.S3;
                        k97Var2.b0 = k97Var.b0;
                        k97Var2.i0 = k97Var.i0;
                    }
                } else if (i == yt7.B0) {
                    ay1 ay1Var = this.R0;
                    if (ay1Var != null) {
                        ay1Var.invalidate();
                    }
                } else if (i == yt7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !k97.g3(num2.intValue()) && (M0 = qh7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) != null && !se2.N(M0) && !se2.h0(M0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == yt7.p1) {
                    if (this.S2 != null) {
                        I2();
                    }
                } else if (i == yt7.u2) {
                    this.Q3 = null;
                    this.T3 = null;
                    B2(4, true);
                } else if (i == yt7.U2) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    TL_bots.BotMenuButton botMenuButton = (TL_bots.BotMenuButton) objArr[1];
                    if (longValue2 == this.F3) {
                        if (botMenuButton instanceof TL_bots.TL_botMenuButton) {
                            TL_bots.TL_botMenuButton tL_botMenuButton = (TL_bots.TL_botMenuButton) botMenuButton;
                            this.j0 = tL_botMenuButton.text;
                            this.k0 = tL_botMenuButton.url;
                            this.T7 = 3;
                        } else if (!this.e3) {
                            this.T7 = 1;
                        } else {
                            this.T7 = 2;
                        }
                        r2(false);
                    }
                } else if (i == yt7.b3) {
                    y2(true);
                } else if (i == yt7.k5) {
                    if (this.s2 && (iy1Var = this.K0) != null) {
                        iy1Var.setLocked(!uic.h(this.R).p());
                    }
                    p0();
                } else if (i == yt7.T3) {
                    p0();
                }
            } else if (((Integer) objArr[0]).intValue() == this.v3) {
                this.j7 = 0L;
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
        wc9 wc9Var;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, ul.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (wc9Var = this.i1) != null && wc9Var.getTrimProgress() > 0.0f) {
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
        yx1 yx1Var = this.o2;
        if (view != view2 && view != yx1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
            canvas.save();
            if (view == yx1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, boolean z2, int i, int i2) {
        if (this.S7) {
            return;
        }
        vv1 vv1Var = this.K3;
        gw1 gw1Var = this.E3;
        if (vv1Var != null && gw1Var != null && vv1Var.f) {
            gw1Var.vc();
        } else if (c() && i == 0) {
            xj.I(this.D3, gw1Var.a(), new tx1(this, document, str, obj, g97Var, z), this.K4);
        } else {
            xj.X(this.R, this.F3, 1, new ux1(this, document, str, g97Var, z2, i, i2, obj, z));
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
        float z2;
        int i8;
        this.Y5 = false;
        if (this.a2 != null && this.C2 != null && !this.D1 && wc6.e(360928) && this.C2.isShown()) {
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
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - ul.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f17 = recordCircle2.K;
                float f18 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, ul.M(10.0f)) * 1.5f) + ul.M(6.0f);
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
                    int max2 = Math.max(1, Math.round(ul.p * 0.75f));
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
                    int I0 = I0(svb.Uf) | (-16777216);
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
                        iArr4[i13] = qo2.f(f21, I0, i8);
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
                    b3b b3bVar = this.L5;
                    if (b3bVar == null) {
                        b3bVar = new b3b(2400);
                        this.L5 = b3bVar;
                    }
                    b3bVar.a();
                    this.L5.e(false);
                    b3b b3bVar2 = this.L5;
                    b3bVar2.u = iArr4;
                    b3bVar2.t = true;
                    float f22 = 0.12f;
                    if (svb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    b3bVar2.v = f;
                    float f23 = width;
                    this.L5.U = 0L;
                    float f24 = -ul.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-ul.M(150.0f))) {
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
                    b3b b3bVar3 = this.L5;
                    b3bVar3.T = 0.0f;
                    b3bVar3.S = 0.0f;
                    float f25 = i10;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = ul.p;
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
                                    float x = f10.x(f33, 3.0f, f26, f14);
                                    float x2 = f10.x(f30, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        z2 = T2(min2, f34, x, x2, max3, P2(i32 + 15));
                                        f15 = f20;
                                        f16 = f19;
                                        this.L5.k(min2, f34, iq1.i(P22, 0.2f, 0.38f, min2 - x, x), Math.min(f34, measuredHeight) - (((P24 * 10.0f) + 6.0f) * f26), x, x2, z2, f36, O2(iArr8, Q2(i28)));
                                        b3b b3bVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / z2;
                                        b3bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f15 = f20;
                                        f16 = f19;
                                        z2 = pvb.z(i33, 0.16f, 0.92f, (P2(i32 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f34, iq1.i(P22, 0.25f, f27, f14 - min2, min2), Math.min(f34, measuredHeight) - (((P24 * 22.0f) + 8.0f) * f26), x, x2, z2, f36, O2(iArr8, Q2(i28)));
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
                                    if (sqrt < ul.M(1.0f)) {
                                        double d = P27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f8 = (float) Math.sin(d);
                                        f9 = cos;
                                    } else {
                                        f8 = f48 / sqrt;
                                        f9 = f47 / sqrt;
                                    }
                                    float P28 = ((P2(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z3) {
                                        f10 = 0.6f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    float f49 = P28 * f10;
                                    float f50 = P27 * 0.05f;
                                    float f51 = f9;
                                    float f52 = f8;
                                    float min4 = (Math.min(f50, 0.09f) * this.M5) + f44;
                                    float x3 = f10.x(f45, 3.0f, f26, f5);
                                    float x4 = f10.x(f42, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        f7 = max3;
                                        P2 = T2(min4, f46, x3, x4, max3, P2(i40 + 10)) * 1.08f;
                                        f11 = f50;
                                        i5 = i35;
                                        this.L5.k(min4, f46, iq1.i(P25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f46, measuredHeight) - (((P26 * 10.0f) + 6.0f) * f26), x3, x4, P2, f11, O2(iArr8, Q2(i38)));
                                        b3b b3bVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / P2;
                                        b3bVar5.f(Math.max(-abs2, Math.min(abs2, f7)));
                                    } else {
                                        f11 = f50;
                                        i5 = i35;
                                        f7 = max3;
                                        P2 = (P2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f46, iq1.i(P25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f46, measuredHeight) - (((P26 * 22.0f) + 8.0f) * f26), x3, x4, P2, f11, O2(iArr8, Q2(i38)));
                                    }
                                    b3b b3bVar6 = this.L5;
                                    int i42 = b3bVar6.D;
                                    int i43 = ((i42 + s) - 1) % b3bVar6.c;
                                    b3bVar6.x[i43] = f51 * f49;
                                    b3bVar6.y[i43] = f52 * f49;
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
                    if (z3) {
                        this.L5.U = this.N5;
                    }
                    this.X5 = true;
                    RecordCircle recordCircle3 = this.C2;
                    recordCircle3.P = true;
                    recordCircle3.invalidate();
                    g02 g02Var = this.a2;
                    g02Var.getClass();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!g02Var.c && !g02Var.e) {
                        if (g02Var.f) {
                            f6 = g02Var.a;
                        } else {
                            long j = g02Var.H;
                            if (j < 0) {
                                j = uptimeMillis;
                            }
                            f6 = g02.a(uptimeMillis - j);
                        }
                    } else {
                        f6 = 1.0f;
                    }
                    g02Var.s = ul.T1(0.85f, 1.0f, f6) * ul.M(5.0f);
                    g02Var.n = true;
                    if (g02Var.G) {
                        uptimeMillis -= 240;
                    }
                    g02Var.r = uptimeMillis;
                    g02Var.y = 0.0f;
                    g02Var.x = 0.0f;
                    g02Var.w = 0.0f;
                    g02Var.c = false;
                    g02Var.d.stop();
                    g02Var.g().P(true, 0.0f);
                    g02Var.invalidate();
                    this.n = 0.0f;
                    this.h = 0.55f;
                    v2();
                    float f56 = this.V5 + 260.0f + 16.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f56);
                    ofFloat.setDuration(f56);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new yw1(this, this.a2, ul.M(3.0f) + ul.M(12.0f), this.C2));
                    ofFloat.addListener(new vx1(this));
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
        gw1 gw1Var = this.E3;
        if (gw1Var != null && se2.V(gw1Var.e)) {
            h41.b0(gw1Var).f(qh7.s1(this.R).n4.s1.f(), new tw1(this, (byte) 14)).j();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        kua kuaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            kuaVar.addView(this.D2, n0f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        kuaVar.addView(this.C2, n0f.e(-1, -2, 80));
    }

    public final void f1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        svc svcVar = this.r1;
        if (svcVar != null) {
            svcVar.k("destroy", true);
            vvc vvcVar = svcVar.h;
            if (vvcVar != null) {
                ul.D2(vvcVar);
                svcVar.h = null;
            }
            kvc kvcVar = svcVar.L;
            if (kvcVar != null) {
                ul.D2(kvcVar);
                svcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        ip3 ip3Var = this.j1;
        if (ip3Var != null) {
            DictationAsr.e0(ip3Var.n0);
            ip3Var.o();
            oq3 oq3Var = ip3Var.F;
            if (oq3Var != null) {
                oq3Var.a();
            }
            tb2 tb2Var = ip3Var.b0;
            if (tb2Var != null) {
                tb2Var.f = null;
            }
            ul.D2(ip3Var.s);
            ul.D2(ip3Var.w);
            this.j1 = null;
        }
        wc9 wc9Var = this.i1;
        if (wc9Var != null) {
            wc9Var.T = true;
            inc incVar = wc9Var.n;
            if (incVar != null) {
                incVar.t0(false);
                wc9Var.n.l0();
                wc9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            yw6 d0 = yw6.d0(this.R);
            long j2 = this.F3;
            gw1 gw1Var = this.E3;
            if (gw1Var != null && gw1Var.x4) {
                j = gw1Var.c();
            } else {
                j = 0;
            }
            wc9 wc9Var2 = this.i1;
            if (wc9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = wc9Var2.getAudioLeft();
            }
            float f = audioLeft;
            wc9 wc9Var3 = this.i1;
            if (wc9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = wc9Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        yt7.f(this.R).n(this, yt7.n2);
        yt7.f(this.R).n(this, yt7.q2);
        yt7.f(this.R).n(this, yt7.r2);
        yt7.f(this.R).n(this, yt7.o2);
        yt7.f(this.R).n(this, yt7.Z5);
        yt7.f(this.R).n(this, yt7.p2);
        yt7.f(this.R).n(this, yt7.m2);
        yt7.f(this.R).n(this, yt7.s);
        yt7.f(this.R).n(this, yt7.t2);
        yt7.f(this.R).n(this, yt7.v2);
        yt7.f(this.R).n(this, yt7.g2);
        yt7.f(this.R).n(this, yt7.B0);
        yt7.f(this.R).n(this, yt7.K);
        yt7.f(this.R).n(this, yt7.p1);
        yt7.f(this.R).n(this, yt7.u2);
        yt7.f(this.R).n(this, yt7.U2);
        yt7.f(this.R).n(this, yt7.b3);
        yt7.f(this.R).n(this, yt7.k5);
        yt7.f(this.R).n(this, yt7.T3);
        yt7.e().n(this, yt7.n4);
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.A();
        }
        tw1 tw1Var = this.I0;
        if (tw1Var != null) {
            ul.r(tw1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            ul.e3(new o9(this.D3, (byte) 1));
        }
        kua kuaVar = this.b2;
        if (kuaVar != null) {
            kuaVar.setDelegate(null);
        }
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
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
            this.n2.addView(this.e1, n0f.c(44.0f, -1));
            this.e1.setOnTouchListener(new r8((byte) 28));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, n0f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(ul.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            g02 g02Var = new g02(this, getContext());
            this.a2 = g02Var;
            linearLayout2.addView(g02Var, n0f.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new ww1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            k02 k02Var = new k02(this, getContext());
            this.Z0 = k02Var;
            linearLayout3.addView(k02Var, n0f.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, n0f.e(-1, -1, 16));
        }
    }

    public final void g2() {
        h2(1, 0, true, true);
    }

    public jb getAdjustPanLayoutHelper() {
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

    public kw1 getBotWebViewButton() {
        if (this.l0 == null) {
            kw1 kw1Var = new kw1(getContext());
            this.l0 = kw1Var;
            kw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, n0f.e(-1, -1, 80));
        }
        return this.l0;
    }

    public int getCursorPosition() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        return az1Var.getSelectionStart();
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
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) az1Var.getLayoutParams()).bottomMargin - ul.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return null;
        }
        return az1Var.getText();
    }

    public k97 getEditingMessageObject() {
        return this.O2;
    }

    public long getEffectId() {
        return this.n7;
    }

    public View getEmojiButton() {
        return this.R0;
    }

    public int getEmojiPadding() {
        return this.p3;
    }

    public w44 getEmojiView() {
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
        k02 k02Var = this.Z0;
        if (k02Var != null && k02Var.a) {
            return k02Var.d;
        }
        return 0L;
    }

    public k97 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return ul.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) az1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(ul.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        try {
            return az1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            if4.g(e, true);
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

    public wb7 getSendMessageSuggestionParams() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.j7();
        }
        return 0L;
    }

    public hfa getSenderSelectView() {
        return this.q0;
    }

    public kua getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((tta) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.getMessagesController().M1(gw1Var.a());
        }
        return qh7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = yw6.d0(uic.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    public float getTopViewEnterProgress() {
        return this.K7.e;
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

    public hdc getTrendingStickersAlert() {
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
            int i = svb.Ll;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nvb nvbVar = this.K4;
            qwb.x(this, mutate, i, nvbVar, mode);
            qwb.x(this, mutate2, svb.ag, nvbVar, mode);
            uo2 uo2Var = new uo2(mutate, mutate2);
            jy1 jy1Var = new jy1(this, getContext());
            this.y2 = jy1Var;
            jy1Var.setImageDrawable(uo2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(fg6.M0(2131745521, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            jy1 jy1Var2 = this.y2;
            int i2 = svb.i6;
            qwb.R(jy1Var2, svb.f0(I0(i2), 1, -1), null, qwb.M(i2), nvbVar);
            this.n2.addView(this.y2, 2, n0f.e(44, 44, 85));
            this.y2.setOnClickListener(new ww1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h1() {
        this.Y2 = true;
        svc svcVar = this.r1;
        if (svcVar != null) {
            svcVar.k("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        mx1 mx1Var = new mx1(this, (byte) 9);
        this.h7 = mx1Var;
        ul.f3(mx1Var, 500L);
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
            io ioVar = this.z4;
            ky1 ky1Var = this.M4;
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
                    qz1 qz1Var = this.w2;
                    if (qz1Var != null && qz1Var.getVisibility() != 8) {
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
                    tz1 tz1Var = this.V0;
                    if (tz1Var != null && tz1Var.getVisibility() != 8) {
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
                    qh7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = qh7.d1().getInt("kbd_height_land3", ul.M(f));
                    this.n3 = i5;
                }
                Point point = ul.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                gw1 gw1Var = this.E3;
                if (gw1Var != null && gw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) gw1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.w2.getKeyboardHeight(), i5);
                }
                qz1 qz1Var2 = this.w2;
                if (qz1Var2 != null) {
                    qz1Var2.setPanelHeight(i5);
                }
                if (viewGroup != null && this.H7 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!ul.E) {
                    ul.v1(this.F0);
                }
                kua kuaVar = this.b2;
                if (kuaVar != null) {
                    this.p3 = i5;
                    kuaVar.requestLayout();
                    N1(true, true);
                    r2(true);
                    k1();
                    if (this.X2 && !this.o3 && i5 != i3 && z) {
                        mx1 mx1Var = new mx1(this, (byte) 0);
                        if (this.w) {
                            this.x = mx1Var;
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.W0 = animatorSet;
                            float f2 = i5 - i3;
                            if (this.H7 != null) {
                                animatorSet.playTogether(ValueAnimator.ofFloat(f2, 0.0f));
                            } else {
                                viewGroup.setTranslationY(f2);
                                this.W0.playTogether(ObjectAnimator.ofFloat(viewGroup, property, f2, 0.0f));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new v5(this, mx1Var, (byte) 13));
                            ul.f3(ky1Var, 50L);
                            ioVar.d();
                        }
                        requestLayout();
                    }
                }
                fbd fbdVar = this.H7;
                if (fbdVar != null) {
                    ((ibd) fbdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                tz1 tz1Var2 = this.V0;
                if (tz1Var2 != null) {
                    if (i == 2 && !ul.D && !ul.E) {
                        this.v4 = false;
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.n(0.0f);
                        }
                        this.c2.removeView(this.V0);
                        this.V0 = null;
                    } else if (this.X2 && !this.o3 && !this.o4) {
                        this.X0 = true;
                        this.d4 = 0;
                        tz1Var2.setShowing(false);
                        nx1 nx1Var = new nx1(this, i, (byte) 0);
                        if (!this.w) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.W0 = animatorSet2;
                            fbd fbdVar2 = this.H7;
                            tz1 tz1Var3 = this.V0;
                            if (fbdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(tz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(tz1Var3, property, tz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            ioVar.d();
                            this.W0.addListener(new v5(this, nx1Var, (byte) 14));
                        } else {
                            z3 = false;
                            this.x = nx1Var;
                        }
                        ul.f3(ky1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        e02 e02Var2 = this.O3;
                        if (e02Var2 != null) {
                            e02Var2.n(0.0f);
                        }
                        z5 = false;
                        this.p3 = 0;
                        this.c2.removeView(this.V0);
                        this.V0.setVisibility(8);
                        this.V0.setShowing(false);
                    }
                    this.X0 = z5;
                }
                qz1 qz1Var3 = this.w2;
                if (qz1Var3 != null && qz1Var3.getVisibility() == 0) {
                    if (i != 2 || ul.D || ul.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            fbd fbdVar3 = this.H7;
                            qz1 qz1Var4 = this.w2;
                            if (fbdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(qz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(qz1Var4, property, qz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new yz1(this, i, b));
                            ioVar.d();
                            ul.f3(ky1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    qh7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                fbd fbdVar4 = this.H7;
                if (fbdVar4 != null) {
                    ((ibd) fbdVar4).i(z2);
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
        yw6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
        tz1 tz1Var = this.V0;
        if (tz1Var != null && document != null) {
            boolean isEmpty = tz1Var.j1.isEmpty();
            tz1Var.X();
            if (isEmpty) {
                tz1Var.Y(false);
            }
        }
    }

    public final void i0() {
        if (this.q0 == null && getContext() != null) {
            ?? view = new View(getContext());
            ImageReceiver imageReceiver = new ImageReceiver(view);
            view.a = imageReceiver;
            view.b = new uc0((nvb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(ul.M(28.0f));
            paint.setStrokeWidth(ul.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(fg6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new ww1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, n0f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        az1 az1Var;
        this.Y2 = false;
        if (qh7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                ul.f3(new mx1(this, (byte) 3), jArr[i]);
            }
        }
        mx1 mx1Var = this.h7;
        if (mx1Var != null) {
            ul.r(mx1Var);
            this.h7 = null;
        }
        if (!J0() || !A()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.Z0();
                }
                if (this.G2 == 0 && (az1Var = this.F0) != null) {
                    az1Var.requestFocus();
                }
                ul.G3(this.F0);
                if (!ul.D && !this.o3 && !ul.E) {
                    this.Z3 = true;
                    ky1 ky1Var = this.g4;
                    ul.r(ky1Var);
                    ul.f3(ky1Var, 100L);
                }
            }
        }
    }

    public final void i2() {
        e02 e02Var = this.O3;
        if ((e02Var == null || !e02Var.e()) && ai3.y(this.F3)) {
            TLRPC.Chat M0 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            h41 b0 = h41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (se2.p(M0)) {
                sb.append(fg6.M0(2131745280, null));
            }
            if (se2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745277, null));
            }
            if (se2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745278, null));
            }
            if (se2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745281, null));
            }
            if (se2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745282, null));
            }
            if (se2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745276, null));
            }
            if (se2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745279, null));
            }
            if (se2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745283, null));
            }
            b0.G(2131624116, 3, fg6.a0("SendPlainTextRestrictionHint", null, 2131745265, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        tz1 tz1Var = this.V0;
        int i = tz1Var.d1;
        yw6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = tz1Var.k1.isEmpty();
        tz1Var.k1 = yw6.d0(i).j0(0, true);
        o44 o44Var = tz1Var.z0;
        if (o44Var != null) {
            o44Var.f();
        }
        if (isEmpty) {
            tz1Var.Y(false);
        }
    }

    public final void j0() {
        ValueAnimator valueAnimator = this.U6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U6 = null;
        }
        if (!this.u3) {
            q0(false, false);
            return;
        }
        if (this.S6) {
            this.T6 = 1.0f;
            this.H1 = SystemClock.uptimeMillis() + 1500;
        }
        this.S6 = false;
    }

    public final boolean j1(android.view.View r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.j1(android.view.View):boolean");
    }

    public final void j2(boolean z) {
        boolean z2;
        float f;
        float f2;
        long j;
        gw1 gw1Var;
        ip3 ip3Var = this.j1;
        boolean z3 = true;
        if (ip3Var != null && ip3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (gw1Var = this.E3) != null && !gw1Var.z() && this.O2 == null)) {
            qh7.s1(this.R);
            boolean z4 = j21.a;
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(n63.h);
        if (!z2 && !this.v6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new cx1(this, z3, (byte) 2)).start();
    }

    public final void k(boolean z) {
        gw1 gw1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ky1 ky1Var = this.C6;
        if (ky1Var != null) {
            ul.r(ky1Var);
            this.C6 = null;
        }
        this.A6 = false;
        nc ncVar = this.x6;
        if (ncVar != null) {
            ncVar.e(false);
        }
        m();
        if (z && (gw1Var = this.E3) != null) {
            h41.b0(gw1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.N1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.M(72.0f);
            boolean z = this.W3;
            in0 in0Var = this.K7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        in0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    in0Var.a(true, false);
                }
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || qh7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        uk5 uk5Var = new uk5(getContext(), 3);
        this.O = uk5Var;
        uk5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(fg6.a0(null, null, 2131744017, vr4.i(this.R, this.F3)));
        this.O.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - ul.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, n0f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        uk5 uk5Var2 = this.O;
        uk5Var2.r0 = new mx1(this, (byte) 2);
        uk5Var2.d = 8000L;
        uk5Var2.w();
        qh7.e1().edit().putInt("channelsuggesthint2", qh7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final long l() {
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            return gw1Var.a();
        }
        return this.F3;
    }

    public final boolean l0(View view, float[] fArr) {
        if (view == null || view.getWidth() <= 0 || !(view.getParent() instanceof View)) {
            return false;
        }
        int[] iArr = this.f7;
        ((View) view.getParent()).getLocationInWindow(iArr);
        fArr[0] = (view.getWidth() / 2.0f) + view.getX() + iArr[0];
        fArr[1] = (view.getHeight() / 2.0f) + view.getY() + iArr[1];
        return true;
    }

    public final void l1() {
        long j;
        qh7.e1().edit().putInt("aihintshown", 3).apply();
        qh7.s1(this.R).Q1().b();
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            j = gw1Var.a();
        } else {
            j = this.F3;
        }
        if (this.s2) {
            if (this.t2 != null) {
                b1 b1Var = new b1(getContext(), this.K4);
                b1Var.j1(this.t2);
                b1Var.b2 = new qx1(this, (byte) 1);
                rx1 rx1Var = new rx1(this, j, (byte) 0);
                b1Var.c2 = j;
                b1Var.f2 = rx1Var;
                b1Var.show();
                return;
            }
            return;
        }
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return;
        }
        m1(az1Var.getText(), new qx1(this, (byte) 2));
    }

    public final void l2(boolean z, boolean z2) {
        boolean z3;
        if (this.v2 != null && !this.U3 && getVisibility() == 0) {
            yx1 yx1Var = this.f1;
            if ((yx1Var == null || yx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !T0()) {
                n1();
                mx1 mx1Var = this.W;
                if (mx1Var != null) {
                    ul.r(mx1Var);
                }
                mx1 mx1Var2 = new mx1(this, (byte) 18);
                this.W = mx1Var2;
                ul.f3(mx1Var2, 200L);
                return;
            }
            this.V3 = true;
            this.U3 = true;
            if (this.W3) {
                this.K7.a(true, z);
                if (z3) {
                    az1 az1Var = this.F0;
                    if (az1Var != null) {
                        az1Var.requestFocus();
                    }
                    n1();
                    return;
                }
                return;
            }
            return;
        }
        yx1 yx1Var2 = this.f1;
        if ((yx1Var2 == null || yx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
            n1();
        }
    }

    public final void m() {
        nc ncVar = this.x6;
        if (ncVar != null && ncVar.d) {
            ncVar.d = false;
            ncVar.d();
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

    public final void m1(CharSequence charSequence, mkc mkcVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            j = gw1Var.a();
        } else {
            j = this.F3;
        }
        boolean z2 = false;
        if (pc.b(this.R, l()) != null) {
            z = true;
        } else {
            z = false;
        }
        b1 b1Var = new b1(getContext(), this.K4);
        b1Var.G0 = new sx1(this, z, (byte) 0);
        b1Var.k1(charSequence);
        b1Var.P2 = new mx1(this, (byte) 23);
        b1Var.a2 = new y0(this, mkcVar, (byte) 29);
        if (this.O2 != null) {
            z2 = true;
        }
        b1Var.i1(j, z2, new rx1(this, j, (byte) 1));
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
        ofFloat2.setInterpolator(n63.h);
        ofFloat2.setDuration(250L);
        boolean z = fma.a;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        N2();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new xw1(this, (byte) 6));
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
            ul.f3(new mx1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public void n1() {
        if ((!J0() || !A()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.Z0();
            }
            az1 az1Var = this.F0;
            if (az1Var != null && !ul.G3(az1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final boolean n2() {
        TLRPC.EncryptedChat encryptedChat;
        gw1 gw1Var = this.E3;
        if (gw1Var != null) {
            encryptedChat = gw1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && ul.X0(encryptedChat.layer) < 101) {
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof h02) && SystemClock.uptimeMillis() > this.H1) {
            h02 h02Var = (h02) getSendButtonInternal();
            h02Var.q0.e(true, 0.0f);
            h02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(ul.T1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(ul.T1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(ul.T1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        az1 az1Var;
        j0();
        ip3 ip3Var = this.j1;
        boolean z = true;
        if (ip3Var != null && ip3Var.p0 && ip3Var.r == 1) {
            ip3Var.w();
        }
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.length() > 0) {
            xx1 xx1Var = this.N4;
            xx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = xx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            if (this.B0) {
                f = 0.5f;
            }
            xx1 xx1Var2 = this.P4;
            xx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = xx1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.v2();
        }
        if (!this.u3 || (az1Var = this.F0) == null || az1Var.length() <= 0) {
            z = false;
        }
        this.W6 = z;
        try {
            n0();
            this.W6 = false;
            ay1 ay1Var = this.R0;
            if (ay1Var != null) {
                ay1Var.invalidate();
            }
        } catch (Throwable th) {
            this.W6 = false;
            throw th;
        }
    }

    public final void o1() {
        int i;
        if (!J0() || !A()) {
            gw1 gw1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(gw1Var)) {
                if (!ul.D && !ul.E && ((gw1Var == null || !gw1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                h2(i, 0, true, true);
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.Z0();
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                }
                ul.G3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!ul.D && !this.o3 && !ul.E) {
                    if (gw1Var == null || !gw1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        tz1 tz1Var = this.V0;
                        if (tz1Var != null) {
                            tz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        ky1 ky1Var = this.g4;
                        ul.r(ky1Var);
                        ul.f3(ky1Var, 100L);
                    }
                }
            }
        }
    }

    public final void o2() {
        boolean z;
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            if (pc.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            nc ncVar = this.x6;
            if (ncVar == null) {
                if (z) {
                    ncVar = new nc(iy1Var);
                    this.x6 = ncVar;
                    iy1Var.h0 = ncVar;
                    iy1Var.j0 = this;
                } else {
                    return;
                }
            }
            if (ncVar.b != z) {
                ncVar.b = z;
                ncVar.d();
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
        py1 py1Var = this.r0;
        if (py1Var != null) {
            py1Var.e = false;
            py1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = ul.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xy1 xy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.x7 != -1 && (xy1Var = this.n0) != null) {
            l96 l96Var = (l96) xy1Var.c.getLayoutManager();
            if (l96Var != null) {
                l96Var.g1(this.x7, this.y7);
            }
            this.x7 = -1;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        yx1 yx1Var = this.o2;
        int measuredHeight = yx1Var.getMeasuredHeight();
        hq0 hq0Var = this.m0;
        ImageView imageView2 = this.S0;
        ay1 ay1Var = this.R0;
        if (hq0Var != null && hq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams();
            int M = ul.M(10.0f);
            hq0 hq0Var2 = this.m0;
            if (hq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = hq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = ul.M(10.0f);
                hq0 hq0Var3 = this.m0;
                if (hq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = hq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            az1 az1Var = this.F0;
            if (az1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) az1Var.getLayoutParams();
                int M3 = ul.M(57.0f);
                hq0 hq0Var4 = this.m0;
                if (hq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = hq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            yq9 yq9Var = this.r2;
            if (yq9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) yq9Var.getLayoutParams();
                int M4 = ul.M(57.0f);
                hq0 hq0Var5 = this.m0;
                if (hq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = hq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            hfa hfaVar = this.q0;
            if (hfaVar != null && hfaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams()).leftMargin = ul.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = ul.M(7.0f) + i3;
                }
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var2.getLayoutParams()).leftMargin = ul.M(54.0f) + i3;
                }
                yq9 yq9Var2 = this.r2;
                if (yq9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) yq9Var2.getLayoutParams()).leftMargin = ul.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) ay1Var.getLayoutParams()).leftMargin = ul.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = ul.M(3.0f);
                }
                az1 az1Var3 = this.F0;
                if (az1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var3.getLayoutParams()).leftMargin = ul.M(50.0f);
                }
                yq9 yq9Var3 = this.r2;
                if (yq9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) yq9Var3.getLayoutParams()).leftMargin = ul.M(50.0f);
                }
            }
        }
        s2();
        super.onMeasure(i, i2);
        kw1 kw1Var = this.l0;
        if (kw1Var != null) {
            hq0 hq0Var6 = this.m0;
            if (hq0Var6 != null) {
                kw1Var.setMeasuredButtonWidth(hq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - ul.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && yx1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + yx1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(n63.h).setDuration(420L).start();
            }
            uk5 uk5Var = this.N;
            if (uk5Var != null) {
                uk5Var.setTranslationY((uk5Var.getTranslationY() + yx1Var.getMeasuredHeight()) - measuredHeight);
                er8.t(this.N.animate().translationY(0.0f), n63.h, 420L);
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && this.o4) {
            Y1(0, false);
            this.V0.s(false);
            Z1(false, false, false, true);
        }
        poc pocVar = this.g1;
        if (pocVar != null) {
            ArrayList arrayList = pocVar.w;
            if (pocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            moc mocVar = pocVar.x;
            if (mocVar != null) {
                mocVar.cancel(true);
                pocVar.x = null;
            }
            pocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        g99 g99Var;
        g99 g99Var2;
        g99 g99Var3 = this.h1;
        if (g99Var3 != null && g99Var3.getAnimatedDrawable() == this.D5) {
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
                float M = ul.M(12.0f);
                this.h1.setPivotX(g99Var.getWidth() / 2.0f);
                this.h1.setPivotY((g99Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + ul.M(3.0f);
                    wc9 wc9Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    b3b b3bVar = wc9Var.I0;
                    b3bVar.S = sin;
                    b3bVar.T = cos;
                    wc9Var.invalidate();
                }
            }
        }
    }

    public final void p0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            ip3 ip3Var = this.j1;
            if (ip3Var == null || !ip3Var.q()) {
                if (this.A0 && !this.S7 && hre.a(getContext())) {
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
        cy1 cy1Var = this.g2;
        if (cy1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.B7;
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            f = iy1Var.getAlpha() * (-f10.d(56.0f, iy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        cy1Var.setTranslationX(f2 + f);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        yx1 yx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            bwc bwcVar = this.S1;
            if (bwcVar != null) {
                bwcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (yx1Var = this.f1) != null && yx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - ul.M(44.0f));
                }
                this.c6 = f3;
                this.D2.setTranslationY(f3 + this.d6 + this.P7);
            }
            S();
            T();
        } else if (i == 1) {
            S();
            T();
        } else {
            int i2 = 0;
            if (i == 2) {
                rba rbaVar = this.J0;
                rbaVar.setAlpha(f);
                rbaVar.setScaleX(ul.T1(0.5f, 1.0f, f));
                rbaVar.setScaleY(ul.T1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                rbaVar.setVisibility(i2);
            } else if (i == 3) {
                float T1 = ul.T1(1.0f, 0.79f, f);
                yx1 yx1Var2 = this.p2;
                yx1Var2.setScaleX(T1);
                yx1Var2.setScaleY(ul.T1(1.0f, 0.79f, f));
                float T12 = ul.T1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(T12);
                imageView.setScaleY(ul.T1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                iy1 iy1Var = this.K0;
                if (iy1Var != null) {
                    iy1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final void q0(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.U6;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U6 = null;
        }
        this.S6 = z;
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null && this.u3 && z) {
            recordCircle.setAmplitude(0.0d);
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.T6 = f;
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
        float f2 = this.T6;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.U6 = ofFloat;
        ofFloat.addUpdateListener(new xw1(this, (byte) 8));
        this.U6.setDuration(220L);
        this.U6.setInterpolator(n63.g);
        this.U6.start();
    }

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        gw1 gw1Var;
        if (this.F0 != null && (gw1Var = this.E3) != null) {
            qh7.s1(this.R);
            boolean z = j21.a;
            yn9 yn9Var = new yn9(str);
            yn9Var.h = charSequence;
            yn9Var.n = charSequence2;
            yn9Var.setResourceProvider(this.K4);
            yn9Var.K = gw1Var;
            yn9Var.s = gw1Var.U;
            yn9Var.w = gw1Var.a0;
            yn9Var.M = new tw1(this, (byte) 18);
            yn9Var.L = new tw1(this, (byte) 19);
            gw1Var.presentFragment(yn9Var);
        }
    }

    public final void q2() {
        float f;
        int i;
        p2();
        gwb gwbVar = this.e2;
        if (gwbVar != null) {
            gwbVar.setTranslationX(this.E + this.y + this.B7);
            if (SystemClock.uptimeMillis() < this.A7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            gwbVar.setAlpha(f);
            if (gwbVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            gwbVar.setVisibility(i);
            cy1 cy1Var = this.g2;
            if (cy1Var != null && this.k6) {
                cy1Var.setAlpha(this.k2 * this.G);
            }
        }
        jy1 jy1Var = this.y2;
        if (jy1Var != null) {
            jy1Var.setTranslationX(jy1Var.a);
        }
    }

    public final boolean r0() {
        ip3 ip3Var;
        az1 az1Var;
        if (!this.b7) {
            if (this.l1 && (ip3Var = this.j1) != null && ip3Var.r() && !this.u3) {
                if ((!this.j1.s() || this.j1.r == 2) && (az1Var = this.F0) != null && az1Var.length() > 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1() {
        tw1 tw1Var = new tw1(this, (byte) 3);
        if (!n7f.b(this.R, this.F3) && !qh7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            xj.n(this.E3, qh7.s1(this.R).X1(Long.valueOf(this.F3)), new qk1(this, tw1Var, (byte) 24), new tw1(this, (byte) 4));
            return;
        }
        tw1Var.run();
    }

    public final void r2(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.r2(boolean):void");
    }

    public final void s(boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        float f2;
        int M;
        int i3;
        d99 d99Var;
        boolean z3 = true;
        if (!this.d1 && this.i1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a6 = z2;
        boolean z4 = this.J1;
        uc ucVar = this.W1;
        if (z4 == z2) {
            if (z2) {
                if (this.S1 != null) {
                    b2(false, false);
                    U1(z);
                    ul.r(ucVar);
                    ul.f3(ucVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = ul.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = ul.M(6.0f);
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
        layoutParams.leftMargin = ul.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = ul.M(f2);
        this.i1.setLayoutParams(layoutParams);
        poc pocVar = this.g1;
        if (pocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pocVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = ul.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = ul.M(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        g99 g99Var = this.h1;
        if (g99Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) g99Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    d99 d99Var2 = new d99(2131623977, ul.M(28.0f), ul.M(28.0f), false, null);
                    this.D5 = d99Var2;
                    d99Var2.F(true);
                }
                d99Var = this.D5;
            } else {
                d99Var = this.E5;
            }
            if (d99Var != null && this.h1.getAnimatedDrawable() != d99Var) {
                this.h1.setAnimation(d99Var);
                if (d99Var == this.D5) {
                    z3 = false;
                }
                d99Var.p0 = z3;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = ul.M(44.0f);
        }
        layoutParams4.height = M;
        this.f1.setLayoutParams(layoutParams4);
        yx1 yx1Var = this.f1;
        if (z2) {
            i3 = ul.M(44.0f);
        } else {
            i3 = 0;
        }
        yx1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new my1(this));
            if (this.S1 == null) {
                bwc bwcVar = new bwc(getContext(), this.K4, new ny1(this));
                this.S1 = bwcVar;
                this.f1.addView(bwcVar, n0f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            b2(false, false);
            U1(z);
            ul.r(ucVar);
            ul.f3(ucVar, 700L);
            return;
        }
        U1(false);
        this.i1.setNewStyleDelegate(null);
        bwc bwcVar2 = this.S1;
        if (bwcVar2 != null) {
            this.f1.removeView(bwcVar2);
            this.S1 = null;
        }
    }

    public final void s0() {
        float f;
        tb2 F0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.Q7);
                    F0.getLocationInWindow(this.R7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + iArr2[1]) - ul.M(8.0f)) - ul.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
                    if (Math.abs(f - this.P7) >= 0.5f && (f != 0.0f || this.P7 == 0.0f)) {
                        return;
                    }
                    this.P7 = f;
                    this.D2.setTranslationY(this.c6 + this.d6 + f);
                }
            }
            f = 0.0f;
            if (Math.abs(f - this.P7) >= 0.5f) {
            }
            this.P7 = f;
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
        l96 l96Var;
        int K0;
        View m;
        float f;
        xy1 xy1Var = this.n0;
        if (xy1Var != null) {
            int childCount = xy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            kua kuaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (kuaVar.getMeasuredHeight() - i) - ul.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = f10.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = f10.d(162.8f, kuaVar.getMeasuredHeight(), 0);
            } else {
                d = f10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, kuaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.x7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (l96Var = (l96) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = l96Var.m(K0)) != null) {
                    this.x7 = K0;
                    this.y7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, ul.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(jb jbVar) {
        this.V = jbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(qm6 qm6Var) {
        H1(qm6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        cy1 cy1Var = this.m2;
        if (cy1Var != null) {
            cy1Var.setTranslationX(f);
        }
    }

    public void setButtons(k97 k97Var) {
        J1(k97Var, true, true);
    }

    public void setCaption(String str) {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setCaption(str);
            Q(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        this.S2 = chatFull;
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.setChatInfo(chatFull);
        }
        i02 i02Var = this.G0;
        if (i02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            i02Var.b = z;
            i02Var.invalidate();
        }
        if (se2.i0(chatFull)) {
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

    public void setDelegate(e02 e02Var) {
        this.O3 = e02Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.Q2 = tL_businessChatLink;
        w2(false);
        if (this.Q2 != null) {
            Z(true);
            this.u2.setOnClickListener(new ww1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(fg6.M0(2131751312, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).start();
            this.d0 = qh7.s1(this.S.a).t1();
            az1 az1Var = this.F0;
            if (az1Var != null) {
                textPaint = az1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(ul.M(18.0f));
            }
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            ArrayList<TLRPC.MessageEntity> arrayList = this.Q2.entities;
            if (arrayList != null && (str = tL_businessChatLink.message) != null) {
                setFieldText(r(fontMetricsInt, str, arrayList));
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
            gwb gwbVar = this.e2;
            if (gwbVar != null) {
                gwbVar.setVisibility(8);
            }
            cy1 cy1Var = this.g2;
            if (cy1Var != null) {
                this.k2 = 0.0f;
                cy1Var.setAlpha(0.0f);
                cy1Var.setScaleX(0.5f);
                cy1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            jy1 jy1Var = this.y2;
            if (jy1Var != null) {
                jy1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.n7 = j;
        iy1 iy1Var = this.K0;
        if (iy1Var != null) {
            iy1Var.setEffect(j);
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
                    tw1 tw1Var = new tw1(this, (byte) 26);
                    this.H2 = tw1Var;
                    ul.f3(tw1Var, 600L);
                    return;
                }
                return;
            }
            az1 az1Var = this.F0;
            if (az1Var != null && az1Var.isFocused()) {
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

    public void setInAppInsetsController(fbd fbdVar) {
        this.H7 = fbdVar;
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
            onLongClickListener = new px1(this, (byte) 0);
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
        qh7.s1(this.R);
        boolean z = j21.a;
        this.t2 = richMessage;
        D2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            k02 k02Var = this.Z0;
            if (k02Var != null) {
                k02Var.setExternalFrameClock(z);
            }
            g02 g02Var = this.a2;
            if (g02Var != null) {
                g02Var.f = z;
                System.currentTimeMillis();
                g02Var.h = -1L;
                g02Var.invalidate();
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
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return;
        }
        az1Var.setSelection(i, az1Var.length());
    }

    public void setSideButtonsForAttach(b12 b12Var) {
        gwb gwbVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        b12 b12Var2 = this.I7;
        if (b12Var2 != b12Var) {
            if (b12Var2 != null) {
                b12Var2.e(0, false, true);
            }
            this.I7 = b12Var;
            cy1 cy1Var = this.g2;
            if (cy1Var != null && (gwbVar = this.e2) != null && gwbVar.getVisibility() != 0) {
                if (b12Var != null && R0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (b12Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (b12Var != null) {
                    if (z && !L2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    b12Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = cy1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(n63.h).setDuration(320L);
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
        this.r6 = z;
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(tw6 tw6Var) {
        TL_stories.StoryItem storyItem;
        File file;
        String str;
        if (tw6Var != null) {
            boolean z = tw6Var.g;
            this.P = z;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z, true);
            }
            e02 e02Var = this.O3;
            if (e02Var != null) {
                storyItem = e02Var.K0();
            } else {
                storyItem = null;
            }
            MediaController z2 = MediaController.z();
            int i = this.R;
            long j = this.F3;
            k97 k97Var = this.I3;
            k97 threadMessage = getThreadMessage();
            gca gcaVar = null;
            int i2 = this.v3;
            gw1 gw1Var = this.E3;
            if (gw1Var != null) {
                gcaVar = gw1Var.X6();
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            wb7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            ar3 ar3Var = z2.N1;
            if (z2.I1) {
                x30 x30Var = z2.G1;
                if (x30Var != null && x30Var.b() && z2.g1 != null && (file = z2.k1) != null && (str = tw6Var.a) != null && str.equals(file.getAbsolutePath())) {
                    z2.h1 = i2;
                    z2.r1 = k97Var;
                    z2.s1 = threadMessage;
                    z2.t1 = storyItem;
                    z2.u1 = gcaVar;
                    z2.p1 = sendMonoForumPeerId;
                    z2.q1 = sendMessageSuggestionParams;
                    yt7.f(z2.i1).k(yt7.q2, new Object[0]);
                    yt7.f(z2.i1).k(yt7.t2, Integer.valueOf(z2.h1), z2.g1, z2.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(tw6Var.h), Float.valueOf(tw6Var.i));
                    return;
                } else if (!z2.a0()) {
                    return;
                }
            }
            z2.y0 = false;
            z2.b0(true);
            ar3Var.a(z2.M1);
            ar3Var.b(new vr6(z2, i2, tw6Var, i, j, sendMonoForumPeerId, sendMessageSuggestionParams, threadMessage, k97Var, storyItem));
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
        this.n = S2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = ul.T1(0.55f, 1.0f, f10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - n63.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (DictationAsr.M() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!jbf.a() || !qh7.e1().getBoolean("design_voice_live_field", true)) {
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
        if (this.T7 != 1 && this.F3 > 0) {
            X();
        }
        hq0 hq0Var = this.m0;
        if (hq0Var != null) {
            hq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(tea teaVar) {
        e02 e02Var = this.O3;
        if (e02Var != null) {
            teaVar.H = e02Var.K0();
            teaVar.J = this.O3.D();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, k97 k97Var, k97 k97Var2, jr1 jr1Var) {
        gw1 gw1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && k97Var2 != null && ((gw1Var = this.E3) == null || gw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) vob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            gca gcaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                ul.g(tL_inlineButtonTypeCopy.copy_text);
                h41.b0(gw1Var).i(fg6.a0(null, null, 2131750842, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    tea b = tea.b(tL_keyboardButton.text, this.F3, k97Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (gw1Var != null) {
                        gcaVar = gw1Var.X6();
                    }
                    b.K = gcaVar;
                    b.O = this.n7;
                    this.n7 = 0L;
                    this.K0.setEffect(0L);
                    vea.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (q11.A(tL_inlineButtonTypeUrl.url)) {
                    q11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, jr1Var);
                    return true;
                }
                xj.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, jr1Var, null, this.K4);
                return true;
            } else if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                gw1Var.Tb(2, k97Var2);
                return true;
            } else if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) vob.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                gw1Var.ma();
                j51 j51Var = gw1Var.Y1;
                if (j51Var != null) {
                    j51Var.b2 = false;
                    j51Var.B2.setVisibility(8);
                    j51Var.f1(false, bool);
                    return false;
                }
            } else if (vob.b(keyboardButtonProto)) {
                TLRPC.Message message = k97Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                rz1 rz1Var = new rz1(this, k97Var2, j2, keyboardButtonProto, k97Var, qh7.s1(this.R).X1(Long.valueOf(j)));
                if (!n7f.b(this.R, j2) && !qh7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                    xj.n(gw1Var, qh7.s1(this.R).X1(Long.valueOf(this.F3)), new pg2(this, rz1Var, j2, (byte) 16), null);
                    return true;
                }
                rz1Var.run();
                return true;
            } else if (vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = fg6.M0(2131745096, "ShareYouLocationTitle");
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131745098, "ShareYouLocationInfo");
                alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new we(this, k97Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                gw1Var.showDialog(wdVar);
                return true;
            } else if (!vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!gw1Var.Ua(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = k97Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = qh7.s1(this.S.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + ijc.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = xg4.j(1, "onlySelect", "dialogsType", true);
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
                            xl3 xl3Var = new xl3(j5);
                            xl3Var.E2 = new we(this, k97Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            gw1Var.presentFragment(xl3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (qh7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        gw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && k97Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().i();
                            } else {
                                X1 = qh7.s1(this.R).X1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                u23.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new ov0(this, k97Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            vw1 vw1Var = new vw1(this, k97Var2, tL_buttonTypeRequestPeer);
                            in7 in7Var = in7.l2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || in7.l2 != null) {
                                return false;
                            }
                            in7 in7Var2 = new in7(Q, i, bool2, bool3, vw1Var);
                            in7Var2.show();
                            in7.l2 = in7Var2;
                            return false;
                        } else {
                            Bundle j6 = xg4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = k97Var2.k;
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
                                if4.g(e, true);
                            }
                            xl3 xl3Var2 = new xl3(j6);
                            xl3Var2.E2 = new vw1(this, k97Var2, tL_buttonTypeRequestPeer);
                            gw1Var.presentFragment(xl3Var2);
                            return false;
                        }
                    } else {
                        if4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                vea.B(this.R).m0(true, k97Var2, keyboardButtonProto, null, null, gw1Var);
                return true;
            }
        }
        return false;
    }

    public final boolean u1() {
        if (this.j7 == 0) {
            return false;
        }
        if (SystemClock.uptimeMillis() < this.j7) {
            return true;
        }
        this.j7 = 0L;
        return false;
    }

    public final void u2() {
        boolean z;
        az1 az1Var = this.F0;
        boolean z2 = false;
        if (az1Var != null && az1Var.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z = true;
        } else {
            z = false;
        }
        c2(z);
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.getLineCount() > 2 && this.F0.getText() != null && !TextUtils.isEmpty(this.F0.getText().toString().trim())) {
            z2 = true;
        }
        j2(z2);
    }

    @Override
    public final void updateColors() {
        int i;
        TextPaint textPaint;
        int i2;
        nvb nvbVar = this.K4;
        try {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                qwb.l(az1Var, 34, svb.Me, nvbVar);
                qwb.v(this.F0, svb.Ne, nvbVar);
                qwb.y(this.F0, svb.mg, nvbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(svb.Sf));
            }
            i02 i02Var = this.G0;
            if (i02Var != null) {
                ((tta) i02Var.c).setTextColor(I0(svb.Ll));
                i02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(svb.Ll));
                animatedArrowDrawable.invalidateSelf();
            }
            iy1 iy1Var = this.K0;
            if (iy1Var != null && this.L0 != 0 && iy1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Y0()) {
                    i2 = svb.Ll;
                } else {
                    i2 = svb.Pe;
                }
                int I0 = I0(i2);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    svb.H1(iy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        L();
        ip3 ip3Var = this.j1;
        if (ip3Var != null) {
            ip3Var.P();
        }
        C2();
        RecordCircle recordCircle = this.C2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.f();
        }
        SlideTextView slideTextView = this.Z1;
        if (slideTextView != null) {
            slideTextView.b();
        }
        k02 k02Var = this.Z0;
        if (k02Var != null && (textPaint = k02Var.G) != null) {
            textPaint.setColor(k02Var.J.I0(svb.G6));
        }
        poc pocVar = this.g1;
        if (pocVar != null) {
            pocVar.e.setColor(svb.x0(null, svb.a7, false));
            pocVar.M = 0;
            noc nocVar = pocVar.Q;
            if (nocVar != null) {
                nocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(svb.p7));
            } else {
                numberTextView.setTextColor(I0(svb.y6));
            }
        }
        I0(svb.Tf);
        xy1 xy1Var = this.n0;
        if (xy1Var != null) {
            xy1Var.d.setColor(svb.x0(null, svb.xj, false));
            lm0 lm0Var = xy1Var.r;
            if (lm0Var != null) {
                lm0Var.updateColors();
            }
            xy1Var.invalidate();
        }
        qz1 qz1Var = this.w2;
        if (qz1Var != null) {
            qz1Var.d();
        }
        if (this.b1) {
            i = I0(svb.Ll);
        } else {
            i = -1;
        }
        gy1 gy1Var = this.c1;
        if (gy1Var != null && (!this.t7 || i != this.r7)) {
            this.t7 = true;
            this.r7 = i;
            gy1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int I02 = I0(svb.i6);
        if (!this.u7 || I02 != this.s7) {
            this.u7 = true;
            this.s7 = I02;
            ay1 ay1Var = this.R0;
            if (ay1Var != null) {
                ay1Var.setBackground(svb.f0(I02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = ul.M(1.0f);
                int M2 = ul.M(3.0f);
                imageView.setBackground(svb.W(ul.M(19.0f), I02, M, M2, M, M2));
            }
        }
    }

    public final void v(float f) {
        wc9 wc9Var;
        int i;
        this.U1 = f;
        wc9 wc9Var2 = this.i1;
        int i2 = 0;
        if (wc9Var2 != null) {
            wc9Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float T1 = ul.T1(1.0f, 0.94f, f);
            this.i1.setPivotX(ul.M(17.0f));
            this.i1.setPivotY(wc9Var.getHeight() / 2.0f);
            this.i1.setScaleX(T1);
            this.i1.setScaleY(T1);
            this.i1.setTranslationX((-ul.M(20.0f)) * f);
            wc9 wc9Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            wc9Var3.setVisibility(i);
        }
        bwc bwcVar = this.S1;
        if (bwcVar != null) {
            bwcVar.setModeProgress(f);
            bwc bwcVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            bwcVar2.setVisibility(i2);
        }
    }

    public final void v0() {
        CharSequence textToUse;
        o97 o97Var;
        wb7 b;
        TLRPC.Chat chat;
        int i;
        wb7 b2;
        k97 k97Var = this.O2;
        if (k97Var != null) {
            boolean q5 = k97Var.q5();
            gw1 gw1Var = this.E3;
            if (q5 && !se2.z(this.R, 24, k97.B0(this.O2.k))) {
                if (gw1Var == null || (b2 = gw1Var.y5) == null) {
                    b2 = wb7.b(this.O2.k.suggested_post);
                }
                if (!x4b.R(this.R, b2.a)) {
                    if (gw1Var != null) {
                        gw1Var.xc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    ul.C3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!qh7.s1(this.R).N3() && qh7.s1(this.R).n4.s1.f() > this.e0) {
                    e2();
                    return;
                }
                return;
            }
            if (this.G2 != 0) {
                Y1(0, true);
                this.V0.s(false);
                if (this.o4) {
                    Z1(false, true, false, true);
                    this.a4 = true;
                    ul.f3(new tw1(this, (byte) 0), 200L);
                }
            }
            az1 az1Var = this.F0;
            if (az1Var == null) {
                textToUse = "";
            } else {
                textToUse = az1Var.getTextToUse();
            }
            k97 k97Var2 = this.O2;
            if (k97Var2 == null || k97Var2.D != 19) {
                textToUse = ul.o1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    ul.C3(-3.0f, this.F0, null);
                    by0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = yw6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                k97 k97Var3 = this.O2;
                k97Var3.y1 = charSequenceArr[0];
                k97Var3.z1 = Y;
                k97Var3.A1 = this.N3;
                if (gw1Var != null && (chat = gw1Var.e) != null && (((i = k97Var3.D) == 0 || i == 19) && !se2.m(chat))) {
                    k97 k97Var4 = this.O2;
                    k97Var4.A1 = false;
                    TLRPC.Message message = k97Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (gw1Var != null && (o97Var = gw1Var.x5) != null) {
                    if (gw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        k97 k97Var5 = this.O2;
                        k97Var5.A1 = false;
                        int i2 = k97Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            k97Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = o97Var.v;
                        k97 k97Var6 = this.O2;
                        if (webPage != null) {
                            k97Var6.A1 = false;
                            TLRPC.Message message2 = k97Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = gw1Var.x5.v;
                        } else {
                            k97Var6.A1 = false;
                            int i3 = k97Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = k97Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    o97 o97Var2 = gw1Var.x5;
                    message4.invert_media = o97Var2.r;
                    if (o97Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = o97Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    k97 k97Var7 = this.O2;
                    k97Var7.A1 = false;
                    int i4 = k97Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = k97Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.q5()) {
                    tea a = tea.a(k97.B0(this.O2.k), this.O2.y1.toString());
                    if (gw1Var == null || (b = gw1Var.y5) == null) {
                        b = wb7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = ai3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    k97 k97Var8 = this.O2;
                    a.r = k97Var8;
                    a.D = k97Var8;
                    boolean z2 = k97Var8.F0() instanceof TLRPC.TL_document;
                    k97 k97Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) k97Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = k97Var9.k.media;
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
                    vea.B(this.R).q0(a);
                } else {
                    vea B = vea.B(this.R);
                    k97 k97Var10 = this.O2;
                    B.s(k97Var10, null, null, null, null, null, null, null, false, k97Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(uk5 uk5Var) {
        Editable editable;
        int[] iArr;
        float f;
        iy1 iy1Var = this.K0;
        if (iy1Var != null && getWidth() != 0) {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                editable = az1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.H6);
                boolean z = iy1Var.getParent() instanceof View;
                int[] iArr2 = this.I6;
                if (z) {
                    ((View) iy1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = iy1Var.getLeft() + iArr2[0];
                    iArr2[1] = iy1Var.getTop() + iArr2[1];
                } else {
                    iy1Var.getLocationInWindow(iArr2);
                }
                float width = iy1Var.getWidth() / 2.0f;
                RectF rectF = this.J6;
                iy1Var.d(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = iy1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - ul.M(5.0f);
                int max = Math.max(0, Math.min(ul.M(8.0f), (int) Math.floor((getWidth() - f3) - ul.M(28.0f))));
                if (uk5Var.getPaddingRight() != max) {
                    uk5Var.setPadding(ul.M(8.0f), 0, max, 0);
                }
                uk5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - ul.M(200.0f);
                if (Math.abs(uk5Var.getTranslationY() - M2) > 0.5f) {
                    uk5Var.setTranslationY(M2);
                }
            } else if (uk5Var.W) {
                uk5Var.f(true);
            }
        }
    }

    public final void v2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = ul.T1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        ay1 ay1Var = this.R0;
        ay1Var.setScaleX(this.r * this.h * f);
        ay1Var.setScaleY(this.r * this.h * f);
        ay1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (!this.i6) {
            return;
        }
        int A = (int) xg4.A(1.0f, this.m6, svb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = svb.i3.getIntrinsicHeight() + A;
        if (z) {
            svb.i3.setAlpha((int) (this.m6 * 255.0f));
            svb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            svb.i3.draw(canvas);
        }
        int I0 = I0(svb.Je);
        Paint paint = this.l6;
        paint.setColor(I0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void w1() {
        boolean z;
        gwb gwbVar = this.e2;
        if (gwbVar != null) {
            if (this.F >= 0.05f && gwbVar.getVisibility() == 0 && gwbVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > ul.M(8.0f)) {
                this.y = ul.M(8.0f);
                q2();
            }
            if (z) {
                gwbVar.setPivotX(gwbVar.getWidth());
                gwbVar.setPivotY(gwbVar.getHeight() / 2.0f);
                gwbVar.setScaleX(0.88f);
                gwbVar.setScaleY(0.88f);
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
        k97 k97Var;
        TLRPC.ReplyMarkup replyMarkup;
        String M0;
        TLRPC.ReplyMarkup replyMarkup2;
        CharSequence a0;
        az1 az1Var = this.F0;
        if (az1Var != null) {
            CharSequence charSequence = this.e;
            boolean z5 = true;
            boolean z6 = false;
            if (charSequence != null) {
                az1Var.s(charSequence, z);
                az1 az1Var2 = this.F0;
                String str3 = this.f;
                xv3 xv3Var = az1Var2.v0;
                if (xv3Var != null) {
                    if (!fg6.a0 && z) {
                        z6 = true;
                    }
                    xv3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(fg6.M0(2131746896, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new ro2(2131232251, 0), 1, 2, 0);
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
                gw1 gw1Var = this.E3;
                if (gw1Var != null && gw1Var.g4 == 8 && gw1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (gw1Var != null) {
                    j = gw1Var.getMessagesController().M1(gw1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (gw1Var != null) {
                    i = gw1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(fg6.M0(2131742395, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(gw1Var.f4)) {
                        this.F0.setHintText(fg6.M0(2131752741, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(gw1Var.f4);
                    az1 az1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        az1Var3.setHintText(fg6.M0(2131752810, null));
                    } else {
                        az1Var3.setHintText(fg6.M0(2131752646, null));
                    }
                } else {
                    ro2[] ro2VarArr = this.i7;
                    if (z2) {
                        if (j > 0) {
                            a0 = c7b.T0(fg6.a0(null, null, 2131743998, fg6.E((int) j, ','), ro2VarArr));
                        } else {
                            a0 = fg6.a0(null, null, 2131743999, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        ro2 ro2Var = ro2VarArr[0];
                        if (ro2Var != null) {
                            ro2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(fg6.M0(2131752680, null));
                    } else {
                        k97 k97Var2 = this.I3;
                        if (k97Var2 != null && (replyMarkup2 = k97Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.s(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            az1 az1Var4 = this.F0;
                            if (this.P2) {
                                M0 = fg6.M0(2131752535, null);
                            } else {
                                M0 = fg6.M0(2131743525, null);
                            }
                            az1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(c7b.Z0(false, fg6.a0(null, null, 2131743523, fg6.E((int) j, ',')), ro2VarArr));
                            ro2 ro2Var2 = ro2VarArr[0];
                            if (ro2Var2 != null) {
                                ro2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (k97Var = this.b3) != null && (replyMarkup = k97Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.s(this.b3.k.reply_markup.placeholder, z);
                        } else if (gw1Var != null && gw1Var.U7()) {
                            k97 k97Var3 = this.J3;
                            if (k97Var3 != null && (tL_forumTopic = k97Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.s(fg6.a0(null, null, 2131743522, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = qh7.s1(this.R).j4.f(gw1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.s(fg6.a0(null, null, 2131743522, str), z);
                            } else {
                                this.F0.s(fg6.M0(2131743525, null), z);
                            }
                        } else {
                            if (ai3.y(this.F3)) {
                                TLRPC.Chat M02 = qh7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = qh7.s1(this.S.a).N0(-this.F3);
                                z4 = se2.V(M02);
                                if (!z4 && se2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(fg6.M0(2131745311, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = qh7.s1(this.S.a).X1(Long.valueOf(this.F3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && gw1Var != null && !gw1Var.x4) {
                                this.F0.setHintText(fg6.M0(2131745306, null));
                            } else if (gw1Var != null && gw1Var.j8() && !gw1Var.x4) {
                                if (gw1Var.m4 == null || !gw1Var.v4) {
                                    z5 = false;
                                }
                                az1 az1Var5 = this.F0;
                                if (z5) {
                                    az1Var5.setHintText(fg6.M0(2131751963, null));
                                } else {
                                    az1Var5.setHintText(fg6.M0(2131745936, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                az1 az1Var6 = this.F0;
                                if (z7) {
                                    az1Var6.s(fg6.M0(2131752250, "ChannelSilentBroadcast"), z);
                                } else {
                                    az1Var6.s(fg6.M0(2131752414, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(fg6.M0(2131743525, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            fbd fbdVar = this.H7;
            ViewGroup viewGroup = this.c2;
            tz1 tz1Var = this.V0;
            if (fbdVar == null) {
                viewGroup.addView(tz1Var);
            } else {
                viewGroup.addView(tz1Var, n0f.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, ekc ekcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.F7.d(this.F0.canScrollVertically(-1));
        float d2 = this.G7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) ekcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + ul.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) ekcVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.D7;
        Paint paint = this.C7;
        Matrix matrix = this.E7;
        if (i > 0) {
            RectF rectF = ul.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - ul.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(5.0f), this.F0.getY() + this.I2 + ul.M(13.0f));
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
            RectF rectF2 = ul.P;
            rectF2.set(this.F0.getX() - ul.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - ul.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + ul.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + ul.M(2.0f) + 1.0f);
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
                yx3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void x2(int i) {
        ImageView imageView;
        jy1 jy1Var;
        int M;
        jy1 jy1Var2;
        cy1 cy1Var;
        ip3 ip3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.k7 = i;
        if (this.F0 != null) {
            k97 k97Var = this.O2;
            if (k97Var == null || k97Var.q5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                iy1 iy1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.S7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, iy1Var.l() - ul.M(44.0f)) + ul.M(f);
                } else if ((i != 1 && i != 2) || (this.l1 && (ip3Var = this.j1) != null && ip3Var.r())) {
                    jy1 jy1Var3 = this.y2;
                    if (jy1Var3 != null && jy1Var3.getTag() != null) {
                        layoutParams.rightMargin = ul.M(50.0f);
                    } else {
                        layoutParams.rightMargin = ul.M(2.0f);
                    }
                } else {
                    cy1 cy1Var2 = this.m2;
                    if (cy1Var2 != null && cy1Var2.getVisibility() == 0 && (jy1Var2 = this.y2) != null && jy1Var2.getVisibility() == 0 && (cy1Var = this.g2) != null && cy1Var.getVisibility() == 0) {
                        M = ul.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        cy1 cy1Var3 = this.m2;
                        if ((cy1Var3 != null && cy1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((jy1Var = this.y2) != null && jy1Var.getTag() != null))) {
                            M = ul.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = ul.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = ul.M(48.0f) + M;
                    }
                }
                if (k0() && this.u3) {
                    az1 az1Var = this.F0;
                    if (az1Var == null) {
                        view = null;
                    } else {
                        view = (View) az1Var.getParent();
                    }
                    if (view != null && view.getWidth() != 0 && (aVar = this.a1) != null && aVar.getWidth() != 0) {
                        yx1 yx1Var = this.p2;
                        if (yx1Var != null && yx1Var.getWidth() > 0 && view.getParent() == yx1Var.getParent() && aVar.getParent() == yx1Var) {
                            M2 = Math.max(ul.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + yx1Var.getLeft())) - ul.O(41.0f)) - ul.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(ul.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - ul.O(41.0f)) - ul.M(8.0f))));
                        } else {
                            M2 = ul.M(28.0f);
                        }
                    } else {
                        M2 = ul.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, iy1Var.l() - ul.M(44.0f)));
                iy1 iy1Var2 = this.u2;
                if (iy1Var2 != null && iy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - ul.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                yx1 yx1Var2 = this.f1;
                if (yx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yx1Var2.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = f10.d(44.0f, iy1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean y(boolean z) {
        if (SystemClock.uptimeMillis() >= this.A7 && !z && this.Q3 == null && !W0() && !L2()) {
            return false;
        }
        return true;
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
        gy1 gy1Var = this.c1;
        if (gy1Var != null) {
            gy1Var.setVisibility(0);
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

    public final AnimatorSet z() {
        AnimatorSet animatorSet = new AnimatorSet();
        gwb gwbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(gwbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(gwbVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z0(boolean z) {
        cy1 cy1Var = this.g2;
        if (cy1Var != null) {
            cy1Var.invalidate();
        }
        gwb gwbVar = this.e2;
        if (gwbVar != null && !this.N2 && !this.u3 && !L2() && this.Q3 == null) {
            az1 az1Var = this.F0;
            if (az1Var == null || az1Var.length() <= 0) {
                this.A7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    q2();
                }
                w1();
                this.y = 0.0f;
                this.B7 = ul.M(8.0f);
                q2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ul.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new xw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(gwbVar, this.O4, 1.0f), ofFloat, z());
                if (cy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || cy1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        cy1Var.setAlpha(0.0f);
                        cy1Var.setScaleX(0.88f);
                        cy1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(cy1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(cy1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(cy1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(n63.h);
                animatorSet.start();
            }
        }
    }

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            ul.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            bwc bwcVar = this.S1;
            if (bwcVar != null) {
                if (bwcVar.c.hasFocus()) {
                    ul.v1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            v(0.0f);
            wc9 wc9Var = this.i1;
            if (wc9Var != null) {
                wc9Var.setVisibility(8);
            }
            g99 g99Var = this.h1;
            if (g99Var != null) {
                g99Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.P7);
            }
            iy1 iy1Var = this.K0;
            if (iy1Var != null) {
                ul.r(this.b6);
                iy1Var.setIconDimmed(false);
            }
        }
    }

    public final void z2() {
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setTranslationX(this.I + this.H);
        }
    }

    @Override
    public fw3 getEditField() {
        return this.F0;
    }

    @Override
    public gw1 getParentFragment() {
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
