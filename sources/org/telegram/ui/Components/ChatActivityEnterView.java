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
public class ChatActivityEnterView extends FrameLayout implements nu7, ava, xcb, hnb, za4, bwb {
    public static long V7;
    public static final int W7 = 0;
    public boolean A0;
    public float A1;
    public boolean A2;
    public int A3;
    public final Paint A4;
    public gz1 A5;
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
    public ly1 C6;
    public final Paint C7;
    public boolean D0;
    public boolean D1;
    public l D2;
    public final Activity D3;
    public Drawable D4;
    public z99 D5;
    public long D6;
    public final LinearGradient D7;
    public float E;
    public boolean E0;
    public boolean E1;
    public final iy1 E2;
    public final hw1 E3;
    public Drawable E4;
    public z99 E5;
    public long E6;
    public final Matrix E7;
    public float F;
    public az1 F0;
    public long F1;
    public final Paint F2;
    public long F3;
    public Drawable F4;
    public ValueAnimator F5;
    public xl5 F6;
    public final fn F7;
    public float G;
    public final j02 G0;
    public r63 G1;
    public byte G2;
    public boolean G3;
    public final RectF G4;
    public float G5;
    public boolean G6;
    public final fn G7;
    public float H;
    public int H0;
    public long H1;
    public uw1 H2;
    public byte H3;
    public final Rect H4;
    public float H5;
    public final int[] H6;
    public pbd H7;
    public float I;
    public uw1 I0;
    public boolean I1;
    public int I2;
    public ca7 I3;
    public final Rect I4;
    public long I5;
    public final int[] I6;
    public c12 I7;
    public float J;
    public final eca J0;
    public boolean J1;
    public si9 J2;
    public ca7 J3;
    public Drawable J4;
    public int J5;
    public final RectF J6;
    public final ab4 J7;
    public boolean K;
    public final jy1 K0;
    public tm0 K1;
    public Editable K2;
    public wv1 K3;
    public final ewb K4;
    public float K5;
    public op3 K6;
    public final on0 K7;
    public TLRPC.UserFull L;
    public int L0;
    public rm0 L1;
    public boolean L2;
    public ca7 L3;
    public final boolean L4;
    public s3b L5;
    public final RectF L6;
    public final on0 L7;
    public xl5 M;
    public dc7 M0;
    public rm0 M1;
    public boolean M2;
    public TLRPC.WebPage M3;
    public final ly1 M4;
    public float M5;
    public kwc M6;
    public final on0 M7;
    public xl5 N;
    public long N0;
    public final Paint N1;
    public boolean N2;
    public boolean N3;
    public final yx1 N4;
    public long N5;
    public final RectF N6;
    public float N7;
    public xl5 O;
    public vy1 O0;
    public float O1;
    public ca7 O2;
    public e02 O3;
    public final yx1 O4;
    public Bitmap O5;
    public String O6;
    public float O7;
    public boolean P;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P0;
    public ValueAnimator P1;
    public boolean P2;
    public wz1 P3;
    public final yx1 P4;
    public float P5;
    public long P6;
    public float P7;
    public boolean Q;
    public final ImageView Q0;
    public final int[] Q1;
    public TL_account.TL_businessChatLink Q2;
    public TLRPC.TL_document Q3;
    public final yx1 Q4;
    public float Q5;
    public wx3 Q6;
    public final int[] Q7;
    public int R;
    public final by1 R0;
    public final int[] R1;
    public zz1 R2;
    public String R3;
    public final yx1 R4;
    public float R5;
    public boolean R6;
    public final int[] R7;
    public k5 S;
    public final ImageView S0;
    public mwc S1;
    public TLRPC.ChatFull S2;
    public ca7 S3;
    public boolean S4;
    public float S5;
    public boolean S6;
    public boolean S7;
    public boolean T;
    public dy1 T0;
    public boolean T1;
    public boolean T2;
    public wmc T3;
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
    public ca7 X3;
    public float X4;
    public boolean X5;
    public int X6;
    public boolean Y0;
    public boolean Y1;
    public boolean Y2;
    public TL_keyboard.KeyboardButtonProto Y3;
    public float Y4;
    public boolean Y5;
    public final uw1 Y6;
    public l02 Z0;
    public SlideTextView Z1;
    public boolean Z2;
    public boolean Z3;
    public float Z4;
    public final Paint Z5;
    public final ly1 Z6;
    public int a;
    public ek1 a0;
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
    public final bva b2;
    public ca7 b3;
    public boolean b4;
    public float b5;
    public final uw1 b6;
    public boolean b7;
    public c8 c;
    public NumberTextView c0;
    public final hy1 c1;
    public ViewGroup c2;
    public TLRPC.TL_replyKeyboardMarkup c3;
    public boolean c4;
    public float c5;
    public float c6;
    public z99 c7;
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
    public final xwb e2;
    public boolean e3;
    public boolean e4;
    public float e5;
    public float e6;
    public final float[] e7;
    public String f;
    public j63 f0;
    public zx1 f1;
    public ViewPropertyAnimator f2;
    public PowerManager.WakeLock f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final int[] f7;
    public Runnable g0;
    public zoc g1;
    public final dy1 g2;
    public AnimatorSet g3;
    public final ly1 g4;
    public boolean g5;
    public float g6;
    public boolean g7;
    public float h;
    public boolean h0;
    public ca9 h1;
    public final rc h2;
    public AnimatorSet h3;
    public final og0 h4;
    public long h5;
    public boolean h6;
    public mx1 h7;
    public boolean i0;
    public sd9 i1;
    public final ImageView i2;
    public AnimatorSet i3;
    public final xy1 i4;
    public boolean i5;
    public boolean i6;
    public final wo2[] i7;
    public String j0;
    public kp3 j1;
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
    public lw1 l0;
    public boolean l1;
    public ImageView l2;
    public boolean l3;
    public final Paint l4;
    public long l5;
    public final Paint l6;
    public byte l7;
    public nq0 m0;
    public boolean m1;
    public dy1 m2;
    public int m3;
    public boolean m4;
    public boolean m5;
    public float m6;
    public boolean m7;
    public float n;
    public yy1 n0;
    public boolean n1;
    public final zx1 n2;
    public int n3;
    public boolean n4;
    public ValueAnimator n5;
    public boolean n6;
    public long n7;
    public mq0 o0;
    public boolean o1;
    public final zx1 o2;
    public boolean o3;
    public boolean o4;
    public final TextPaint o5;
    public final uw1 o6;
    public Paint o7;
    public boolean p0;
    public Drawable p1;
    public final zx1 p2;
    public int p3;
    public boolean p4;
    public final Paint p5;
    public c8 p6;
    public Paint p7;
    public ufa q0;
    public final uw1 q1;
    public final ImageView q2;
    public final boolean q3;
    public AnimatorSet q4;
    public final Paint q5;
    public ArrayList q6;
    public boolean q7;
    public float r;
    public qy1 r0;
    public dwc r1;
    public mr9 r2;
    public long r3;
    public float r4;
    private final Path r5;
    public boolean r6;
    public int r7;
    public float s;
    public uw1 s0;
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
    public jy1 u2;
    public boolean u3;
    public AnimatedArrowDrawable u4;
    public final int[] u5;
    public boolean u6;
    public boolean u7;
    public uw1 v0;
    public float v1;
    public View v2;
    public int v3;
    public boolean v4;
    public final int[] v5;
    public boolean v6;
    public zz v7;
    public boolean w;
    public ValueAnimator w0;
    public float w1;
    public qz1 w2;
    public boolean w3;
    public boolean w4;
    public rm0 w5;
    public w05 w6;
    public uz5 w7;
    public Runnable x;
    public float x0;
    public boolean x1;
    public final ImageView x2;
    public boolean x3;
    public boolean x4;
    public rm0 x5;
    public nc x6;
    public int x7;
    public float y;
    public boolean y0;
    public float y1;
    public ky1 y2;
    public boolean y3;
    public final g y4;
    public final cl5 y5;
    public aq3 y6;
    public int y7;
    public boolean z0;
    public float z1;
    public dy1 z2;
    public boolean z3;
    public final po z4;
    public boolean z5;
    public int z6;
    public vn6 z7;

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
        public final ql0 h;
        public float h0;
        public float i0;
        public final ql0 n;
        public final float r;
        public final float s;
        public final RectF w;
        public boolean x;
        public final m y;

        public RecordCircle(Context context) {
            super(context);
            ql0 ql0Var = new ql0(11, 360928);
            this.h = ql0Var;
            ql0 ql0Var2 = new ql0(12, 360928);
            this.n = ql0Var2;
            this.r = am.O(41.0f);
            this.s = am.M(30.0f);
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
            qpc.l(this, mVar);
            ql0Var.a = am.M(47.0f);
            ql0Var.b = am.M(55.0f);
            ql0Var.b();
            ql0Var2.a = am.M(47.0f);
            ql0Var2.b = am.M(55.0f);
            ql0Var2.b();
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
                return gwb.C(i, 4.0f, i, i);
            }
            return 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return kq1.h(i, i, i, 1.0f);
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
            ewb ewbVar = chatActivityEnterView.K4;
            if (chatActivityEnterView.D4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(2131231514).mutate();
            chatActivityEnterView.D4 = mutate;
            int i = jwb.Tf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(this, mutate, i, ewbVar, mode);
            Drawable mutate2 = getResources().getDrawable(2131231522).mutate();
            chatActivityEnterView.E4 = mutate2;
            hxb.x(this, mutate2, i, ewbVar, mode);
            Drawable mutate3 = getResources().getDrawable(2131232720).mutate();
            chatActivityEnterView.F4 = mutate3;
            hxb.x(this, mutate3, i, ewbVar, mode);
            Drawable mutate4 = getResources().getDrawable(2131231513).mutate();
            chatActivityEnterView.B4 = mutate4;
            int i2 = jwb.Ll;
            hxb.x(this, mutate4, i2, ewbVar, mode);
            Drawable mutate5 = getResources().getDrawable(2131231521).mutate();
            chatActivityEnterView.C4 = mutate5;
            hxb.x(this, mutate5, i2, ewbVar, mode);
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
            float min = Math.min(measuredHeight - y, am.M(32.0f));
            float f17 = (y + measuredHeight) / 2.0f;
            float O = am.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (iArr[0] - iArr8[0])) - am.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (iArr[1] - iArr8[1])) - am.O(3.0f)) - O;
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
            float f21 = ((0.07f * k * (1.0f - f(f20 / 0.32f))) + 1.0f) * am.U1(f3, O, f19);
            float U1 = am.U1(f, f4, f19);
            float U12 = am.U1(f2, f5, f19);
            float g = g(f14 / 0.58f);
            float f22 = f14 / 0.5f;
            float B = gwb.B(k2, 0.09f, 1.0f, am.U1(Math.min(min, f21 * 1.1f) * 0.8f, min, g(f22)));
            float M = am.M(16.0f);
            int i = (f14 > 0.5f ? 1 : (f14 == 0.5f ? 0 : -1));
            if (i < 0) {
                f6 = B;
                cos = am.U1(U1 - (f21 * 0.35f), x2 - M, g(f22));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float U13 = am.U1(U12, f17, g);
            float min2 = Math.min(am.U1((U1 - (f21 * 0.35f)) - f6, x, f((f14 - 0.16f) / 0.6f)) - (am.M(5.0f) * k2), cos - f6);
            float f23 = f6 / 2.0f;
            RectF rectF = this.U;
            rectF.set(min2, U13 - f23, cos, U13 + f23);
            int f24 = vo2.f(f((f14 - 0.6f) / 0.4f), chatActivityEnterView.I0(jwb.Uf), chatActivityEnterView.I0(jwb.Pe));
            Paint paint3 = this.T;
            paint3.setColor(f24);
            paint3.setAlpha((int) (this.E * 1.0f));
            this.S.rewind();
            Path path = this.S;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(U1, U12, f21, direction);
            float f25 = cos - f23;
            if (i < 0) {
                paint = paint3;
                float max2 = Math.max(am.O(0.6f), 0.85f * f23 * ((float) Math.pow(1.0d - Math.pow(f22, 1.4d), 1.2d)));
                Path path2 = this.S;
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
                    path2.cubicTo(am.U1(cos2, f27, 0.55f), am.U1(sin, f29, 0.9f), am.U1(f27, cos2, 0.3f), f29, f27, f29);
                    path2.cubicTo(am.U1(f27, cos3, 0.3f), f29, am.U1(cos3, f27, 0.55f), am.U1(sin3, f29, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f30 = f28 + max2;
                    path2.cubicTo(am.U1(cos3, f27, 0.55f), am.U1(sin4, f30, 0.9f), am.U1(f27, cos3, 0.3f), f30, f27, f30);
                    path2.cubicTo(am.U1(f27, cos2, 0.3f), f30, am.U1(cos2, f27, 0.55f), am.U1(sin2, f30, 0.9f), cos2, sin2);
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
                this.S.addRoundRect(rectF, f23, f23, direction);
                sd9 sd9Var = chatActivityEnterView.i1;
                sd9Var.Q.set(rectF);
                sd9Var.R = -1.0f;
                sd9Var.invalidate();
            } else {
                getLocationInWindow(iArr3);
                chatActivityEnterView.i1.getLocationInWindow(iArr2);
                rectF2.set(rectF);
                rectF2.offset(iArr4[0] - iArr5[0], iArr4[1] - iArr5[1]);
                sd9 sd9Var2 = chatActivityEnterView.i1;
                sd9Var2.Q.set(rectF2);
                sd9Var2.R = (g(f20 / 0.5f) * 0.65f) + 0.35f;
                sd9Var2.invalidate();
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
                    centerX = am.U1(centerX, f33, f13);
                    f32 = am.U1(f32, f34, f13);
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
                sd9 sd9Var3 = chatActivityEnterView.i1;
                sd9Var3.Q.set(rectF2);
                sd9Var3.R = f12;
                sd9Var3.invalidate();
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
            int i = jwb.Uf;
            paint.setColor(chatActivityEnterView.I0(i));
            this.h.d.setColor(vo2.o(chatActivityEnterView.I0(i), 38));
            this.n.d.setColor(vo2.o(chatActivityEnterView.I0(i), 76));
            this.E = paint.getAlpha();
        }

        @Override
        public final void onDraw(android.graphics.Canvas r50) {
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.RecordCircle.onDraw(android.graphics.Canvas):void");
        }

        @Override
        public final void onMeasure(int i, int i2) {
            View.MeasureSpec.getSize(i);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(194.0f), 1073741824));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > am.M(140.0f)) {
                measuredWidth = am.M(140.0f);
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
        public pg0 J;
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
            if (am.q.x <= am.M(320.0f)) {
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
            textPaint.setTextSize(am.M(f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            gp9.p(textPaint2, am.M(15.0f));
            int i = jwb.Ll;
            int i2 = ChatActivityEnterView.W7;
            paint.setColor(ChatActivityEnterView.this.I0(i));
            paint.setStyle(Paint.Style.STROKE);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.6f;
            }
            paint.setStrokeWidth(am.O(f2));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = jh6.M0(2131744963, null);
            this.d = M0;
            String M02 = jh6.M0(2131752564, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = jwb.eg;
            int i2 = ChatActivityEnterView.W7;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int I0 = chatActivityEnterView.I0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(I0);
            int i3 = jwb.dg;
            int I02 = chatActivityEnterView.I0(i3);
            TextPaint textPaint2 = this.b;
            textPaint2.setColor(I02);
            textPaint.getAlpha();
            this.s = textPaint2.getAlpha();
            pg0 h0 = jwb.h0(am.M(60.0f), 0, vo2.o(chatActivityEnterView.I0(i3), 26));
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
            pg0 pg0Var = this.J;
            if (pg0Var != null) {
                pg0Var.jumpToCurrentState();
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
                    int M3 = am.M(16.0f) + staticLayout.getWidth();
                    if (am.B(chatActivityEnterView.I0(jwb.d6)) < 0.5f && (lVar = chatActivityEnterView.D2) != null) {
                        I0 = lVar.s.getColor();
                    } else {
                        I0 = chatActivityEnterView.I0(jwb.eg);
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
                        this.w = am.M(16.0f);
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
                            this.w = (-am.M(6.0f)) * f;
                        }
                    }
                    int i4 = this.x;
                    if (i4 >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int M4 = am.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                    float M5 = (((((1.0f - f12) * f11) * this.r) + f10) - (f2 * f12)) + am.M(16.0f);
                    if (z) {
                        M = 0.0f;
                    } else {
                        M = this.n * am.M(12.0f);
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
                        l02 l02Var = chatActivityEnterView.Z0;
                        if (l02Var == null) {
                            leftProperty = 0.0f;
                        } else {
                            leftProperty = l02Var.getLeftProperty();
                        }
                        canvas2.clipRect(leftProperty + am.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        canvas2.save();
                        int i5 = (int) f7;
                        if (z2) {
                            f9 = 7.0f;
                        } else {
                            f9 = 10.0f;
                        }
                        canvas2.translate((i5 - am.M(f9)) + i2, f4);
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
                        measuredHeight -= am.M(12.0f) - f4;
                        M2 = i;
                    } else {
                        M2 = (f7 + f3) - (am.M(f5) * this.n);
                    }
                    Rect rect = this.I;
                    rect.set((int) M2, (int) measuredHeight, (int) (this.F.getWidth() + M2), (int) (this.F.getHeight() + measuredHeight));
                    rect.inset(-am.M(f5), -am.M(f5));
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
                    path.setLastPoint(am.O(2.5f), f - am.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(am.O(2.5f), am.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(am.O(4.0f), f2 - am.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(am.O(4.0f), am.O(5.0f) + f2);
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
                        e02Var.S1(5, 0, i, chatActivityEnterView.n7, 0L, true);
                        jy1 jy1Var = chatActivityEnterView.K0;
                        chatActivityEnterView.n7 = 0L;
                        jy1Var.setEffect(0L);
                    } else {
                        chatActivityEnterView.O3.D0(0);
                        MediaController.y().B0(0, 0, false, chatActivityEnterView.P);
                    }
                    chatActivityEnterView.Q3 = null;
                    chatActivityEnterView.S3 = null;
                    chatActivityEnterView.T3 = null;
                    chatActivityEnterView.X1 = 0L;
                    chatActivityEnterView.u3 = false;
                    rx6 d0 = rx6.d0(chatActivityEnterView.R);
                    long j2 = chatActivityEnterView.F3;
                    hw1 hw1Var = chatActivityEnterView.E3;
                    if (hw1Var != null && hw1Var.x4) {
                        j = hw1Var.c();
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

    public ChatActivityEnterView(Activity activity, bva bvaVar, hw1 hw1Var, boolean z, ewb ewbVar) {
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
        int i6 = djc.t0;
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
        this.q1 = new uw1(this, (byte) 28);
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
        this.t3 = am.M(80.0f);
        this.C3 = new int[2];
        this.N3 = true;
        this.d4 = -1;
        this.f4 = true;
        this.g4 = new ly1(this, (byte) 0);
        this.h4 = new og0(this);
        this.i4 = new xy1(Integer.class, "translationY", (byte) 0);
        this.j4 = new Property(Float.class, "scale");
        this.k4 = new Property(Float.class, "controlsScale");
        this.l4 = new Paint(1);
        this.y4 = new g(this);
        this.z4 = new po((int[]) null);
        this.A4 = new Paint(1);
        this.G4 = new RectF();
        this.H4 = new Rect();
        this.I4 = new Rect();
        this.M4 = new ly1(this, (byte) 3);
        this.N4 = new yx1(this, (byte) 4);
        this.O4 = new yx1(this, (byte) 0);
        this.P4 = new yx1(this, (byte) 1);
        this.Q4 = new yx1(this, (byte) 2);
        this.R4 = new yx1(this, (byte) 3);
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
        this.y5 = new cl5((byte) 15);
        this.Z5 = new Paint(2);
        this.b6 = new uw1(this, (byte) 5);
        this.e6 = 1.0f;
        this.f6 = 1.0f;
        this.g6 = 1.0f;
        this.i6 = true;
        this.l6 = new Paint();
        this.m6 = 1.0f;
        this.o6 = new uw1(this, (byte) 7);
        this.r6 = true;
        this.z6 = -1;
        this.H6 = new int[2];
        this.I6 = new int[2];
        this.J6 = new RectF();
        this.L6 = new RectF();
        this.N6 = new RectF();
        this.Y6 = new uw1(this, (byte) 11);
        this.Z6 = new ly1(this, (byte) 2);
        this.d7 = new float[2];
        this.e7 = new float[2];
        this.f7 = new int[2];
        this.i7 = new wo2[1];
        this.U7 = 1;
        this.x7 = -1;
        Paint paint = new Paint(1);
        this.C7 = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.D7 = linearGradient;
        this.E7 = new Matrix();
        r63 r63Var = r63.h;
        this.F7 = new fn(this, 0L, 280L, r63Var);
        this.G7 = new fn(this, 0L, 280L, r63Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        r63 r63Var2 = xc2.V;
        this.J7 = new ab4(0, this, r63Var2, 250L);
        this.K7 = new on0(1, this, r63Var2, 250L, false);
        this.L7 = new on0(2, this, r63Var, 320L, false);
        this.M7 = new on0(3, this, r63Var, 320L, false);
        this.Q7 = new int[2];
        this.R7 = new int[2];
        this.K4 = ewbVar;
        this.L4 = z;
        if (z && !am.E && (hw1Var == null || !hw1Var.isInBubbleMode())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.X2 = z2;
        Paint paint2 = new Paint(1);
        this.F2 = paint2;
        paint2.setColor(I0(jwb.Sf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setWillNotDraw(false);
        setClipChildren(false);
        ru7.f(this.R).b(this, ru7.n2);
        ru7.f(this.R).b(this, ru7.q2);
        ru7.f(this.R).b(this, ru7.r2);
        ru7.f(this.R).b(this, ru7.o2);
        ru7.f(this.R).b(this, ru7.Z5);
        ru7.f(this.R).b(this, ru7.p2);
        ru7.f(this.R).b(this, ru7.m2);
        ru7.f(this.R).b(this, ru7.s);
        ru7.f(this.R).b(this, ru7.t2);
        ru7.f(this.R).b(this, ru7.v2);
        ru7.f(this.R).b(this, ru7.g2);
        ru7.f(this.R).b(this, ru7.B0);
        ru7.f(this.R).b(this, ru7.K);
        ru7.f(this.R).b(this, ru7.p1);
        ru7.f(this.R).b(this, ru7.u2);
        ru7.f(this.R).b(this, ru7.U2);
        ru7.f(this.R).b(this, ru7.b3);
        ru7.f(this.R).b(this, ru7.k5);
        ru7.f(this.R).b(this, ru7.T3);
        ru7.e().b(this, ru7.n4);
        this.D3 = activity;
        this.E3 = hw1Var;
        if (hw1Var != null) {
            this.v3 = hw1Var.getClassGuid();
        }
        this.b2 = bvaVar;
        this.c2 = bvaVar;
        bvaVar.setDelegate(this);
        this.q3 = li7.e1().getBoolean("send_by_enter", false);
        zx1 zx1Var = new zx1(this, activity, (byte) 0);
        this.o2 = zx1Var;
        zx1Var.setClipChildren(false);
        zx1Var.setClipToPadding(false);
        zx1Var.setPadding(0, am.M(1.0f), 0, 0);
        addView(zx1Var, b1f.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        zx1 zx1Var2 = new zx1(this, activity, (byte) 1);
        this.n2 = zx1Var2;
        zx1Var2.setClipChildren(false);
        zx1Var.addView(zx1Var2, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        by1 by1Var = new by1(this, activity);
        this.R0 = by1Var;
        by1Var.setContentDescription(jh6.M0(2131754880, null));
        by1Var.setFocusable(true);
        int M = am.M(7.5f);
        by1Var.setPadding(M, M, M, M);
        int i7 = jwb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(by1Var, i7, ewbVar, mode);
        int i8 = jwb.i6;
        int I0 = I0(i8);
        int M2 = am.M(1.0f);
        int M3 = am.M(3.0f);
        by1Var.setBackground(jwb.W(am.M(19.0f), I0, M2, M3, M2, M3));
        by1Var.setOnClickListener(new xw1(this, (byte) 3));
        zx1Var2.addView(by1Var, b1f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        N1(false, false);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231793);
        hxb.s(imageView, i7, ewbVar, mode);
        int I02 = I0(i8);
        int M4 = am.M(1.0f);
        int M5 = am.M(3.0f);
        imageView.setBackground(jwb.W(am.M(19.0f), I02, M4, M5, M4, M5));
        imageView.setVisibility(8);
        imageView.setContentDescription(jh6.M0(2131754023, null));
        imageView.setOnClickListener(new cd1(this, ewbVar, (byte) 10));
        zx1Var2.addView(imageView, b1f.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            if (hw1Var != null) {
                i3 = hw1Var.g4;
            } else {
                i3 = -1;
            }
            xwb xwbVar = new xwb((byte) 3, activity, this);
            this.e2 = xwbVar;
            xwbVar.setOrientation(0);
            xwbVar.setEnabled(false);
            xwbVar.setClipChildren(false);
            zx1Var2.addView(xwbVar, b1f.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i3 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.x2 = imageView2;
                j63 j63Var = new j63(activity, 2131231516, i7);
                this.f0 = j63Var;
                imageView2.setImageDrawable(j63Var);
                this.f0.a(this.V2, false);
                if (this.V2) {
                    str = "AccDescrChanSilentOn";
                    i4 = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i4 = 2131754903;
                }
                imageView2.setContentDescription(jh6.M0(i4, str));
                hxb.s(imageView2, i7, ewbVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                pg0 f0 = jwb.f0(I0(i8), 1, -1);
                dxb M6 = hxb.M(i8);
                imageView2.setBackground(f0);
                hxb.j(imageView2, f0, null, M6, ewbVar);
                if (this.W2 && ((e02Var = this.O3) == null || !e02Var.a0())) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                imageView2.setVisibility(i5);
                xwbVar.addView(imageView2, b1f.o(44, 44));
                imageView2.setOnClickListener(new cy1(this, hw1Var, activity));
            }
            dy1 dy1Var = new dy1(this, activity, (byte) 0);
            this.g2 = dy1Var;
            dy1Var.setScaleType(scaleType);
            hxb.s(dy1Var, i7, ewbVar, PorterDuff.Mode.MULTIPLY);
            dy1Var.setImageResource(2131232196);
            pg0 f02 = jwb.f0(I0(i8), 1, -1);
            dxb M7 = hxb.M(i8);
            dy1Var.setBackground(f02);
            hxb.j(dy1Var, f02, null, M7, ewbVar);
            zx1Var2.addView(dy1Var, b1f.e(44, 44, 85));
            i = 4;
            dy1Var.setOnClickListener(new xw1(this, (byte) 4));
            dy1Var.setContentDescription(jh6.M0(2131754917, null));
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
        hxb.s(imageView3, i7, ewbVar, mode2);
        pg0 f03 = jwb.f0(I0(i8), 1, am.M(16.0f));
        dxb M8 = hxb.M(i8);
        imageView3.setBackground(f03);
        hxb.j(imageView3, f03, null, M8, ewbVar);
        zx1Var.addView(imageView3, b1f.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(jh6.M0(2131755003, null));
        n7f.a(imageView3);
        imageView3.setOnClickListener(new xw1(this, (byte) 5));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.j2 = imageView4;
        imageView4.setImageResource(2131231563);
        imageView4.setScaleType(scaleType);
        hxb.s(imageView4, i7, ewbVar, mode2);
        pg0 f04 = jwb.f0(I0(i8), 1, am.M(16.0f));
        dxb M9 = hxb.M(i8);
        imageView4.setBackground(f04);
        hxb.j(imageView4, f04, null, M9, ewbVar);
        zx1Var.addView(imageView4, b1f.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(jh6.M0(2131754018, null));
        n7f.a(imageView4);
        imageView4.setOnClickListener(new xw1(this, (byte) 6));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.Q3 != null) {
            d0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.q2 = imageView5;
        imageView5.setImageResource(2131232719);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        hxb.s(imageView5, jwb.Wl, ewbVar, mode);
        zx1Var.addView(imageView5, b1f.e(44, 44, 85));
        zx1 zx1Var3 = new zx1(this, activity, (byte) 2);
        this.p2 = zx1Var3;
        zx1Var3.setClipChildren(false);
        zx1Var3.setClipToPadding(false);
        zx1Var.addView(zx1Var3, b1f.e(100, 44, 85));
        a aVar = new a(this, activity, ewbVar);
        this.a1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        zx1Var3.addView(aVar, b1f.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(2131231513).mutate();
        this.B4 = mutate;
        hxb.x(this, mutate, i7, ewbVar, mode2);
        Drawable mutate2 = getResources().getDrawable(2131231521).mutate();
        this.C4 = mutate2;
        hxb.x(this, mutate2, i7, ewbVar, mode2);
        hy1 hy1Var = new hy1(this, activity);
        this.c1 = hy1Var;
        hy1Var.setImportantForAccessibility(2);
        int M10 = am.M(10.0f);
        hy1Var.setPadding(M10, M10, M10, M10);
        aVar.addView(hy1Var, b1f.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.Q0 = imageView6;
        imageView6.setVisibility(i);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ?? ql2Var = new ql2();
        this.E2 = ql2Var;
        imageView6.setImageDrawable(ql2Var);
        imageView6.setContentDescription(jh6.M0(2131752564, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        pg0 f05 = jwb.f0(I0(i8), 1, -1);
        dxb M11 = hxb.M(i8);
        imageView6.setBackground(f05);
        hxb.j(imageView6, f05, null, M11, ewbVar);
        zx1Var3.addView(imageView6, b1f.e(44, 44, 85));
        imageView6.setOnClickListener(new xw1(this, (byte) 11));
        if (c()) {
            i2 = 2131231518;
        } else {
            i2 = 2131232720;
        }
        jy1 jy1Var = new jy1(this, activity, i2, ewbVar);
        this.K0 = jy1Var;
        jy1Var.setVisibility(i);
        jy1Var.setContentDescription(jh6.M0(2131745290, null));
        jy1Var.setSoundEffectsEnabled(false);
        jy1Var.setScaleX(0.1f);
        jy1Var.setScaleY(0.1f);
        jy1Var.setAlpha(0.0f);
        zx1Var3.addView(jy1Var, b1f.e(100, 44, 85));
        jy1Var.setOnClickListener(new xw1(this, (byte) 12));
        jy1Var.setOnLongClickListener(new px1(this, (byte) 0));
        if (am.D1()) {
            zx1Var3.setOnLongClickListener(new px1(this, (byte) 0));
        }
        eca ecaVar = new eca(activity, ewbVar);
        this.J0 = ecaVar;
        ecaVar.setVisibility(i);
        ecaVar.setOnClickListener(new xw1(this, (byte) 17));
        zx1Var3.addView(ecaVar, b1f.e(44, 44, 85));
        j02 j02Var = new j02(activity);
        kua kuaVar = (kua) j02Var.c;
        this.G0 = j02Var;
        kuaVar.setTextSize(16);
        j02Var.invalidate();
        j02Var.setVisibility(i);
        j02Var.setSoundEffectsEnabled(false);
        j02Var.setScaleX(0.1f);
        j02Var.setScaleY(0.1f);
        j02Var.setAlpha(0.0f);
        j02Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        kuaVar.setGravity(21);
        j02Var.invalidate();
        kuaVar.setTextColor(I0(i7));
        j02Var.invalidate();
        zx1Var3.addView(j02Var, b1f.e(74, 44, 85));
        j02Var.setOnClickListener(new xw1(this, (byte) 20));
        j02Var.setOnLongClickListener(new px1(this, (byte) 1));
        SharedPreferences d1 = li7.d1();
        this.m3 = d1.getInt("kbd_height", am.M(200.0f));
        this.n3 = d1.getInt("kbd_height_land3", am.M(200.0f));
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
        return gwb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float U2(float f, float f2, float f3, float f4, float f5, float f6) {
        return gwb.z(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public ca7 getThreadMessage() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.m4;
        }
        return null;
    }

    public int getThreadMessageId() {
        ca7 ca7Var;
        hw1 hw1Var = this.E3;
        if (hw1Var != null && (ca7Var = hw1Var.m4) != null) {
            return ca7Var.f1();
        }
        return 0;
    }

    private String getTopicKeyString() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.x4) {
            return this.F3 + "_" + hw1Var.c();
        }
        return String.valueOf(this.F3);
    }

    public static CharSequence r(Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        an anVar;
        Collections.sort(arrayList, rx6.g2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vr4.a(charSequence, false));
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
                            ngc ngcVar = new ngc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i5 = messageEntity.offset;
                            spannableStringBuilder.setSpan(ngcVar, i5, messageEntity.length + i5, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            ngc ngcVar2 = new ngc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i6 = messageEntity.offset;
                            spannableStringBuilder.setSpan(ngcVar2, i6, messageEntity.length + i6, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            ?? obj2 = new Object();
                            obj2.a |= 4;
                            cvb cvbVar = new cvb(obj2, 0);
                            int i7 = messageEntity.offset;
                            rx6.f(cvbVar, i7, messageEntity.length + i7, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                ?? obj3 = new Object();
                                obj3.a |= 1;
                                cvb cvbVar2 = new cvb(obj3, 0);
                                int i8 = messageEntity.offset;
                                rx6.f(cvbVar2, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                ?? obj4 = new Object();
                                obj4.a |= 2;
                                cvb cvbVar3 = new cvb(obj4, 0);
                                int i9 = messageEntity.offset;
                                rx6.f(cvbVar3, i9, messageEntity.length + i9, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                ?? obj5 = new Object();
                                obj5.a |= 8;
                                cvb cvbVar4 = new cvb(obj5, 0);
                                int i10 = messageEntity.offset;
                                rx6.f(cvbVar4, i10, messageEntity.length + i10, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                ?? obj6 = new Object();
                                obj6.a |= 16;
                                cvb cvbVar5 = new cvb(obj6, 0);
                                int i11 = messageEntity.offset;
                                rx6.f(cvbVar5, i11, messageEntity.length + i11, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                mgc mgcVar = new mgc(messageEntity.url, null);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(mgcVar, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                ?? obj7 = new Object();
                                obj7.a |= 128;
                                int i13 = messageEntity.offset;
                                obj7.b = i13;
                                obj7.c = i13 + messageEntity.length;
                                obj7.d = messageEntity;
                                int i14 = messageEntity.offset;
                                vr4 vr4Var = new vr4(spannableStringBuilder.subSequence(i14, messageEntity.length + i14).toString(), obj7, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i15 = messageEntity.offset;
                                spannableStringBuilder.setSpan(vr4Var, i15, messageEntity.length + i15, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                ?? obj8 = new Object();
                                obj8.a |= 256;
                                cvb cvbVar6 = new cvb(obj8, 0);
                                int i16 = messageEntity.offset;
                                rx6.f(cvbVar6, i16, messageEntity.length + i16, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                if (tL_messageEntityCustomEmoji.document != null) {
                                    anVar = new an(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                } else {
                                    anVar = new an(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                }
                                int i17 = messageEntity.offset;
                                spannableStringBuilder.setSpan(anVar, i17, messageEntity.length + i17, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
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
                        p99.e(spannableStringBuilder, i21, i24, z4);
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
                p99.e(spannableStringBuilder, i21, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = ay3.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                lf4.g(e2, z);
            }
        }
        return m;
    }

    private void setHintGlass(xl5 xl5Var) {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            xl5Var.l(hw1Var.L);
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
        j02 j02Var = this.G0;
        j02Var.setVisibility(i);
        if (z) {
            if (j02Var.b) {
                f = 26.0f;
            } else {
                f = 16.0f;
            }
            i2 = am.M(f);
        } else {
            i2 = 0;
        }
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.getPaddingRight() != i2) {
            this.F0.setPadding(0, am.M(9.0f), i2, am.M(10.0f));
        }
    }

    public final boolean A() {
        nq0 nq0Var = this.m0;
        if (nq0Var != null && nq0Var.w) {
            return true;
        }
        return false;
    }

    public final mz1 A0(ca7 ca7Var, boolean z) {
        CharSequence textToUse;
        ?? ca7Var2 = new ca7(ca7Var.K1, ca7Var.k, true, true);
        if (z) {
            az1 az1Var = this.F0;
            if (az1Var == null) {
                textToUse = "";
            } else {
                textToUse = az1Var.getTextToUse();
            }
            CharSequence[] charSequenceArr = {textToUse};
            ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            ca7.b(spannableStringBuilder, Y, true, true, false, true, 0);
            ca7Var2.z = ca7.D5(ay3.m(spannableStringBuilder, jwb.o2.getFontMetricsInt(), false, null, 0), Y, jwb.o2.getFontMetricsInt(), false);
        }
        return ca7Var2;
    }

    public final void A1() {
        long j;
        int i;
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.setPlaying(false);
        }
        if (this.T3 != null) {
            e02 e02Var = this.O3;
            if (this.P) {
                i = Integer.MAX_VALUE;
            } else {
                i = 0;
            }
            e02Var.S1(2, 0, i, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null && ca7Var == this.S3) {
                MediaController.y().l(true, true, false, false);
            }
        }
        if (this.R3 != null) {
            if (o21.a) {
                gp9.s(this.R3, new StringBuilder("delete file "));
            }
            new File(this.R3).delete();
        }
        MediaController.y().i(true);
        rx6 d0 = rx6.d0(this.R);
        long j2 = this.F3;
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.x4) {
            j = hw1Var.c();
        } else {
            j = 0;
        }
        d0.E1(j2, j, null);
        MediaController.y().B0(0, 0, false, false);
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
            if (!ve2.v(chat) && (!ve2.s(chat) || !this.T2)) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.b1 = z5;
            this.b = ve2.t(chat);
            boolean q = ve2.q(chat);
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
            this.y0 = ve2.s(chat);
            this.z0 = ve2.v(chat);
        } else if (userFull != null) {
            this.b1 = userFull.voice_messages_forbidden;
            this.L = userFull;
        }
        if (chat != null || userFull != null) {
            this.n1 = this.b1;
            if (chat != null) {
                if (!ve2.v(chat)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = userFull.voice_messages_forbidden;
            }
            this.k1 = z;
            if (chat != null && ve2.s(chat) && this.T2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o1 = z2;
        }
        if (this.k1 && this.A0 && !this.S7 && sre.a(getContext())) {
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
            if (!yp3.h()) {
                yp3.k();
            }
        }
        if (this.b1) {
            f2 = 0.5f;
        }
        a aVar = this.a1;
        aVar.setAlpha(f2);
        aVar.invalidate();
        if (this.b1) {
            i = I0(jwb.Ll);
        } else {
            i = -1;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        hy1 hy1Var = this.c1;
        hy1Var.setColorFilter(porterDuffColorFilter);
        hy1Var.invalidate();
        w2(false);
        boolean z8 = this.d1;
        if (!this.y0 && z8) {
            z8 = false;
        }
        if (this.l1 && this.o1) {
            z8 = li7.e1().getBoolean("currentModeVideo", false);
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
        hy1Var.invalidate();
    }

    public final boolean B() {
        zz1 C = C();
        if (!TextUtils.equals(C.a, this.R2.a) || !rx6.M(this.R2.b, C.b)) {
            return true;
        }
        return false;
    }

    public final void B0() {
        if (this.y6 == null && this.F0 != null) {
            aq3 aq3Var = new aq3(this.F0);
            this.y6 = aq3Var;
            aq3Var.C = true;
            aq3Var.D = true;
            aq3Var.F = 0.0f;
            aq3Var.E = am.M(5.0f);
            wb2 F0 = F0();
            if (F0 != null) {
                if (this.K6 == null) {
                    this.K6 = new op3();
                }
                if (F0.n == null) {
                    F0.n = new q11(this, F0, (byte) 20);
                }
            }
            int max = Math.max(this.F0.getWidth(), am.q.x);
            aq3 aq3Var2 = this.y6;
            int M = am.M(160.0f);
            aq3Var2.getClass();
            s3b s3bVar = aq3Var2.c;
            if (max > 0 && M > 0) {
                int M2 = (am.M(4.0f) + max) * M;
                int[] iArr = aq3Var2.G;
                if (iArr == null || iArr.length < M2) {
                    try {
                        aq3Var2.G = new int[M2];
                    } catch (Throwable unused) {
                    }
                }
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(am.M(24.0f), am.M(12.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    int i = aq3Var2.w;
                    int i2 = aq3Var2.x;
                    aq3Var2.w = 0;
                    aq3Var2.x = createBitmap.getHeight();
                    int f = aq3Var2.f(64, createBitmap, true);
                    for (int i3 = 0; i3 < f; i3++) {
                        float[] fArr = aq3Var2.i;
                        int i4 = i3 * 3;
                        s3bVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
                    }
                    s3bVar.b(canvas, 1.0f);
                    s3bVar.a();
                    aq3Var2.k = 0;
                    aq3Var2.w = i;
                    aq3Var2.x = i2;
                    createBitmap.recycle();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void B1(TL_iv.RichMessage richMessage) {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            rx6.d0(this.R).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), "", null, null, null, null, 0L, false, false, richMessage);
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
        CharSequence[] charSequenceArr = {am.p1(textToUse)};
        ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, true, true);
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

    public final kp3 C0() {
        kp3 kp3Var = this.j1;
        if (kp3Var == null) {
            kp3 kp3Var2 = new kp3(getContext(), new d(this));
            this.j1 = kp3Var2;
            return kp3Var2;
        }
        return kp3Var;
    }

    public final void C1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.F0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        ay3.m(spannableStringBuilder2, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
        an[] anVarArr = (an[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), an.class);
        if (anVarArr != null) {
            for (an anVar : anVarArr) {
                anVar.applyFontMetrics(this.F0.getPaint().getFontMetricsInt(), pm.f());
            }
        }
        p99.c(spannableStringBuilder2);
        U();
        setFieldText(spannableStringBuilder2);
        E1(z, i, i2, 0L, true);
    }

    public final void C2() {
        int I0 = I0(jwb.ag);
        int I02 = I0(jwb.Je);
        int I03 = I0(jwb.Vf);
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            ca9Var.h(I0, "Cup Red");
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
        on0 on0Var = this.K7;
        ab4 ab4Var = this.J7;
        if (z) {
            if (ab4Var.h) {
                f = ab4Var.g;
            } else {
                f = ab4Var.f;
            }
            f2 = on0Var.f ? 1.0f : 0.0f;
        } else {
            f = ab4Var.f;
            f2 = on0Var.e;
        }
        View view = this.v2;
        if (view != null) {
            i = view.getMeasuredHeight();
        } else {
            i = 0;
        }
        return (i * f2) + f;
    }

    public final dwc D0() {
        dwc dwcVar = this.r1;
        if (dwcVar == null) {
            dwc dwcVar2 = new dwc(getContext(), new c(this));
            this.r1 = dwcVar2;
            return dwcVar2;
        }
        return dwcVar;
    }

    public boolean D1() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.D1():boolean");
    }

    public final void D2() {
        boolean z;
        mr9 mr9Var = this.r2;
        if (mr9Var != null) {
            boolean z2 = this.s2;
            if (this.t2 != null && this.O2 == null) {
                z = true;
            } else {
                z = false;
            }
            this.s2 = z;
            jy1 jy1Var = this.K0;
            ImageView imageView = this.S0;
            by1 by1Var = this.R0;
            if (z) {
                mr9Var.setResourcesProvider(this.K4);
                this.r2.set(this.t2);
                this.r2.setVisibility(0);
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.setVisibility(8);
                }
                by1Var.setVisibility(8);
                imageView.setVisibility(0);
                jy1Var.setLocked(!djc.h(this.R).p());
            } else {
                mr9Var.setVisibility(8);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    az1Var2.setVisibility(0);
                }
                by1Var.setVisibility(0);
                imageView.setVisibility(8);
                jy1Var.setLocked(false);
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
        hw1 hw1Var = this.E3;
        if (hw1Var != null && !hw1Var.z() && !this.k6) {
            kp3 kp3Var = this.j1;
            if (kp3Var == null || !kp3Var.q()) {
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
        boolean y = fi3.y(this.F3);
        ImageView imageView = this.x2;
        int i4 = 0;
        if (y) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            this.V2 = li7.s1(this.R).Z3.getBoolean("silent_" + this.F3, false);
            if (ve2.T(M0) && ((M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !M0.megagroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W2 = z2;
            if (imageView != null) {
                j63 j63Var = this.f0;
                if (j63Var == null) {
                    j63Var = new j63(getContext(), 2131231516, jwb.Ll);
                    this.f0 = j63Var;
                }
                j63Var.a(this.V2, false);
                imageView.setImageDrawable(this.f0);
            } else {
                z2 = false;
            }
            xwb xwbVar = this.e2;
            if (xwbVar != null) {
                if (xwbVar.getVisibility() == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                x2(i3);
            }
        } else {
            z2 = false;
        }
        if (this.O3 != null && !c() && this.O3.a0()) {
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
        ky1 ky1Var = this.y2;
        if (ky1Var != null) {
            if ((ky1Var.getTag() != null && z4) || (this.y2.getTag() == null && !z4)) {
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
            ky1 ky1Var2 = this.y2;
            if (z4) {
                num = 1;
            } else {
                num = null;
            }
            ky1Var2.setTag(num);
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
            ky1 ky1Var3 = this.y2;
            if (ky1Var3 != null) {
                if (z4) {
                    ky1Var3.setVisibility(0);
                }
                this.y2.setPivotX(am.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.B2 = animatorSet2;
                ky1 ky1Var4 = this.y2;
                if (z4) {
                    f4 = 1.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ky1Var4, View.ALPHA, f4);
                ky1 ky1Var5 = this.y2;
                if (z4) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.1f;
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ky1Var5, View.SCALE_X, f3);
                ky1 ky1Var6 = this.y2;
                if (z4) {
                    f5 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ky1Var6, View.SCALE_Y, f5));
                this.B2.setDuration(180L);
                this.B2.addListener(new wx1(this, z4, (byte) 4));
                this.B2.start();
                return;
            }
            return;
        }
        ky1 ky1Var7 = this.y2;
        if (ky1Var7 != null) {
            if (z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ky1Var7.setVisibility(i2);
            ky1 ky1Var8 = this.y2;
            if (z4) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ky1Var8.setAlpha(f);
            ky1 ky1Var9 = this.y2;
            if (z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.1f;
            }
            ky1Var9.setScaleX(f2);
            ky1 ky1Var10 = this.y2;
            if (z4) {
                f5 = 1.0f;
            }
            ky1Var10.setScaleY(f5);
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
        G2(true);
    }

    public final wb2 F0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wb2) {
                return (wb2) parent;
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

    public final void F2() {
        G2(true);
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
            e02Var.S1(5, 0, i, this.n7, 0L, true);
            this.n7 = 0L;
            this.K0.setEffect(0L);
        } else {
            this.O3.D0(0);
            MediaController.y().B0(0, 0, false, false);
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
        xl5 xl5Var = this.M;
        if (xl5Var == null) {
            return;
        }
        xl5Var.u(ay3.o(am.V2(jh6.a0(null, null, 2131743336, rjc.k(this.E3.i(), true))), this.M.getTextPaint().getFontMetricsInt(), 20, new uw1(this, (byte) 10)));
        xl5 xl5Var2 = this.M;
        xl5Var2.h = xl5.a(xl5Var2.getText(), this.M.getTextPaint());
    }

    public void G2(boolean z) {
        H2(false, z);
    }

    public final void H() {
        dy1 dy1Var;
        hw1 hw1Var;
        if (this.M == null && (dy1Var = this.z2) != null && dy1Var.getRight() != 0 && (hw1Var = this.E3) != null && zk0.d(hw1Var.t8)) {
            SharedPreferences sharedPreferences = li7.s1(this.R).a4;
            if (sharedPreferences.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + hw1Var.a(), true)) {
                SharedPreferences.Editor edit = li7.s1(this.R).a4.edit();
                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + hw1Var.a(), false).apply();
                xl5 xl5Var = new xl5(getContext(), 3);
                this.M = xl5Var;
                xl5Var.r(13.0f);
                setHintGlass(this.M);
                this.M.q(true);
                G1();
                this.M.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                this.M.p(1.0f, -((getWidth() - am.M(12.0f)) - ((this.z2.getMeasuredWidth() / 2.0f) + (this.z2.getX() + (this.e2.getX() + this.n2.getX())))));
                addView(this.M, b1f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
                xl5 xl5Var2 = this.M;
                xl5Var2.r0 = new mx1(this, (byte) 24);
                xl5Var2.d = 8000L;
                xl5Var2.w();
            }
        }
    }

    public final boolean H0(float[] fArr) {
        jy1 jy1Var = this.K0;
        if (jy1Var != null && jy1Var.p0) {
            jy1Var.getLocationInWindow(r2);
            int[] iArr = {iArr[0] - Math.round(jy1Var.getTranslationX()), iArr[1] - Math.round(jy1Var.getTranslationY())};
            View rootView = jy1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + jy1Var.k0) - jy1Var.m0 <= rootView.getWidth() && iArr[0] + jy1Var.k0 + jy1Var.m0 >= 0.0f)) {
                int i = iArr[0];
                fArr[0] = i + jy1Var.k0;
                int i2 = iArr[1];
                fArr[1] = i2 + jy1Var.l0;
                fArr[2] = jy1Var.m0;
                fArr[3] = i + jy1Var.n0;
                fArr[4] = i2 + jy1Var.o0;
                return true;
            }
        }
        return false;
    }

    public final void H1(vn6 vn6Var, boolean z) {
        this.z7 = vn6Var;
        if (vn6Var.m() == 1 && ((TL_bots.BotInfo) vn6Var.n(0)).user_id == this.F3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) vn6Var.n(0);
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
        mq0 mq0Var = this.o0;
        if (mq0Var != null) {
            mq0Var.E(vn6Var);
        }
        r2(z);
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
        az1 az1Var;
        ufa ufaVar;
        ufa ufaVar2;
        AnimatorSet animatorSet;
        zx1 zx1Var;
        if (this.O3 != null) {
            c0();
            if (this.S7) {
                peer2 = this.O3.j();
                chat = null;
            } else {
                TLRPC.Chat M0 = li7.s1(this.R).M0(Long.valueOf(-this.F3));
                TLRPC.ChatFull N0 = li7.s1(this.R).N0(-this.F3);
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
            hw1 hw1Var = this.E3;
            boolean z4 = true;
            if (!z && peer2 != null && ((this.O3.w() == null || this.O3.w().peers.size() > 1) && !S0() && !W0() && (((animatorSet = this.i3) == null || !animatorSet.isRunning() || this.Y5) && (((zx1Var = this.f1) == null || zx1Var.getVisibility() != 0) && ((this.S7 || ((!ve2.V(chat) || ve2.k(chat)) && !ve2.p0(chat))) && (hw1Var == null || hw1Var.g4 != 9)))))) {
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
                    TLRPC.Chat M02 = li7.s1(i2).M0(Long.valueOf(peer2.channel_id));
                    if (M02 != null && (ufaVar2 = this.q0) != null) {
                        ufaVar2.setAvatar(M02);
                        this.q0.setContentDescription(jh6.a0(null, null, 2131754771, M02.title));
                    }
                } else {
                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(peer2.user_id));
                    if (X1 != null && (ufaVar = this.q0) != null) {
                        ufaVar.setAvatar(X1);
                        this.q0.setContentDescription(jh6.a0(null, null, 2131754771, px2.m(0, X1.first_name, X1.last_name)));
                    }
                }
            }
            ufa ufaVar3 = this.q0;
            if (ufaVar3 == null || ufaVar3.getVisibility() != 0) {
                z4 = false;
            }
            int M = am.M(2.0f);
            float f4 = 1.0f;
            float f5 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            ufa ufaVar4 = this.q0;
            if (ufaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ufaVar4.getLayoutParams();
                ufa ufaVar5 = this.q0;
                if (z3) {
                    f3 = ((-ufaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-ufaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                ufa ufaVar6 = this.q0;
                if (ufaVar6 == null) {
                    valueAnimator = null;
                } else {
                    valueAnimator = (ValueAnimator) ufaVar6.getTag();
                }
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0.setTag(null);
                }
                int i3 = 8;
                by1 by1Var = this.R0;
                if (!z3 && this.q0 != null && k0() && this.u3 && (az1Var = this.F0) != null && z2) {
                    float translationX = this.F0.getTranslationX() + az1Var.getLeft();
                    float translationX2 = by1Var.getTranslationX() + by1Var.getLeft();
                    this.q0.setVisibility(8);
                    this.q0.setTranslationX(0.0f);
                    this.q0.setAlpha(0.0f);
                    az1 az1Var2 = this.F0;
                    az1Var2.getViewTreeObserver().addOnPreDrawListener(new oz1(this, az1Var2, translationX, translationX2));
                } else if ((this.S7 || (hw1Var != null && hw1Var.b7() == 0 && hw1Var.g6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    ufa ufaVar7 = this.q0;
                    if (ufaVar7 != null) {
                        ufaVar7.setTranslationX(f3);
                    }
                    this.H = f3;
                    z2();
                    float f6 = f2;
                    float f7 = f4;
                    float f8 = f3;
                    duration.addUpdateListener(new tm(this, f8, f6, f, f7, (byte) 2));
                    duration.addListener(new pz1(this, z3, f, f8, f7, f6));
                    duration.start();
                    ufa ufaVar8 = this.q0;
                    if (ufaVar8 != null) {
                        ufaVar8.setTag(duration);
                    }
                } else {
                    float f9 = f4;
                    boolean z5 = z3;
                    float f10 = f2;
                    if (z5) {
                        i0();
                    }
                    ufa ufaVar9 = this.q0;
                    if (ufaVar9 != null) {
                        if (z5) {
                            i3 = 0;
                        }
                        ufaVar9.setVisibility(i3);
                        this.q0.setTranslationX(f10);
                    }
                    if (z5) {
                        f5 = f10;
                    }
                    by1Var.setTranslationX(f5);
                    this.H = f5;
                    z2();
                    ufa ufaVar10 = this.q0;
                    if (ufaVar10 != null) {
                        ufaVar10.setAlpha(f9);
                        this.q0.setTag(null);
                    }
                }
            }
        }
    }

    public final int I0(int i) {
        if (i == jwb.Uf) {
            i = jwb.Pe;
        }
        ewb ewbVar = this.K4;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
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
                int[] iArr = li7.s1(i3).W3;
                if (iArr != null && iArr.length > 2) {
                    b = iArr[2];
                } else {
                    b = 400;
                }
            } else {
                b = ql5.b(i3, (int) starsPrice, 1);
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
                            i2 = jwb.p7;
                        } else {
                            i2 = jwb.y6;
                        }
                        numberTextView2.setTextColor(I0(i2));
                        return;
                    }
                }
                NumberTextView numberTextView3 = this.c0;
                if (numberTextView3 != null) {
                    numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xx1(this, (byte) 3));
                }
            }
        }
    }

    public final void J() {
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
        nq0 nq0Var = this.m0;
        if (nq0Var != null) {
            boolean z2 = nq0Var.f;
            if (z2 != z) {
                nq0Var.f = z;
                nq0Var.requestLayout();
                nq0Var.invalidate();
            }
            if (z2 != this.m0.f) {
                by1 by1Var = this.R0;
                Float valueOf = Float.valueOf(by1Var.getX());
                HashMap hashMap = this.C0;
                hashMap.put(by1Var, valueOf);
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    hashMap.put(az1Var2, Float.valueOf(az1Var2.getX()));
                }
            }
        }
    }

    public final boolean J0() {
        if (this.T7 == 3) {
            return true;
        }
        return false;
    }

    public final void J1(defpackage.ca7 r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J1(ca7, boolean, boolean):void");
    }

    public final void J2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.J2():void");
    }

    public final void K() {
        hw1 hw1Var = this.E3;
        if (hw1Var == null) {
            return;
        }
        A2(hw1Var.e, hw1Var.t8);
    }

    public final boolean K0() {
        az1 az1Var = this.F0;
        if (az1Var != null && az1Var.length() > 0) {
            return true;
        }
        return false;
    }

    public final void K1(ca7 ca7Var, String str, boolean z, boolean z2) {
        az1 az1Var;
        TLRPC.User user;
        gfa b;
        String str2;
        if (str != null && getVisibility() == 0 && (az1Var = this.F0) != null) {
            tca tcaVar = null;
            r16 = null;
            TLRPC.User user2 = null;
            if (z) {
                String obj = az1Var.getText().toString();
                if (ca7Var != null && fi3.y(this.F3)) {
                    user2 = li7.s1(this.S.a).X1(Long.valueOf(ca7Var.k.from_id.user_id));
                }
                TLRPC.User user3 = user2;
                if ((this.d3 != 1 || z2) && user3 != null && user3.bot && !str.contains("@")) {
                    Locale locale = Locale.US;
                    str2 = ah4.y(str, "@", rjc.p(user3)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
                } else {
                    StringBuilder l = j10.l(str, " ");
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
                    e02Var.U0(this.F0.getText(), true, false);
                }
                if (!this.o3 && this.U2 == -1) {
                    n1();
                }
            } else if (this.H0 > 0 && !c()) {
                e02 e02Var2 = this.O3;
                if (e02Var2 != null) {
                    j02 j02Var = this.G0;
                    e02Var2.e1(j02Var, ((kua) j02Var.c).getText(), true);
                }
            } else {
                if (ca7Var != null && fi3.y(this.F3)) {
                    user = li7.s1(this.S.a).X1(Long.valueOf(ca7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if ((this.d3 != 1 || z2) && user != null && user.bot && !str.contains("@")) {
                    Locale locale2 = Locale.US;
                    b = gfa.b(ah4.y(str, "@", rjc.p(user)), this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                } else {
                    b = gfa.b(str, this.F3, this.I3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                }
                hw1 hw1Var = this.E3;
                if (hw1Var != null) {
                    tcaVar = hw1Var.Y6();
                }
                b.K = tcaVar;
                b.O = this.n7;
                this.n7 = 0L;
                this.K0.setEffect(0L);
                u(b);
                ifa.B(this.R).q0(b);
            }
        }
    }

    public final void K2() {
        boolean z;
        jy1 jy1Var = this.K0;
        if (jy1Var == null) {
            return;
        }
        if (this.J1 && this.T1 && !this.u3 && !u1()) {
            z = true;
        } else {
            z = false;
        }
        uw1 uw1Var = this.b6;
        am.r(uw1Var);
        if (z) {
            am.g3(uw1Var, 250L);
        } else {
            jy1Var.setIconDimmed(false);
        }
    }

    public final void L() {
        ewb ewbVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        dy1 dy1Var = this.g2;
        by1 by1Var = this.R0;
        boolean z = false;
        if (i >= 29 && ((ewbVar = this.K4) == null ? jwb.I.o() : ewbVar.b())) {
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
            this.o7.setColorFilter(new PorterDuffColorFilter(vo2.f(0.2f, -1, I0(jwb.Pe) | (-16777216)), PorterDuff.Mode.SRC_IN));
            this.p7.setAlpha(138);
            this.q7 = true;
            S1(by1Var, true, this.o7);
            S1(dy1Var, true, this.o7);
            az1 az1Var = this.F0;
            if (az1Var != null && az1Var.length() == 0) {
                z = true;
            }
            S1(az1Var, z, this.p7);
        } else if (this.q7) {
            this.q7 = false;
            S1(by1Var, false, null);
            S1(dy1Var, false, null);
            S1(this.F0, false, null);
        }
    }

    public final void L0() {
        xl5 xl5Var = this.O;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = this.M;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
    }

    public final void L1(int i, long j) {
        boolean z;
        boolean z2;
        this.F3 = j;
        am.f3(new mx1(this, (byte) 1));
        if (this.R != i) {
            this.z4.e();
            ru7 f = ru7.f(this.R);
            int i2 = ru7.n2;
            f.n(this, i2);
            ru7 f2 = ru7.f(this.R);
            int i3 = ru7.q2;
            f2.n(this, i3);
            ru7 f3 = ru7.f(this.R);
            int i4 = ru7.r2;
            f3.n(this, i4);
            ru7 f4 = ru7.f(this.R);
            int i5 = ru7.o2;
            f4.n(this, i5);
            ru7 f5 = ru7.f(this.R);
            int i6 = ru7.Z5;
            f5.n(this, i6);
            ru7 f6 = ru7.f(this.R);
            int i7 = ru7.p2;
            f6.n(this, i7);
            ru7 f7 = ru7.f(this.R);
            int i8 = ru7.m2;
            f7.n(this, i8);
            ru7 f8 = ru7.f(this.R);
            int i9 = ru7.s;
            f8.n(this, i9);
            ru7 f9 = ru7.f(this.R);
            int i10 = ru7.t2;
            f9.n(this, i10);
            ru7 f10 = ru7.f(this.R);
            int i11 = ru7.v2;
            f10.n(this, i11);
            ru7 f11 = ru7.f(this.R);
            int i12 = ru7.g2;
            f11.n(this, i12);
            ru7 f12 = ru7.f(this.R);
            int i13 = ru7.B0;
            f12.n(this, i13);
            ru7 f13 = ru7.f(this.R);
            int i14 = ru7.K;
            f13.n(this, i14);
            ru7 f14 = ru7.f(this.R);
            int i15 = ru7.p1;
            f14.n(this, i15);
            ru7 f15 = ru7.f(this.R);
            int i16 = ru7.u2;
            f15.n(this, i16);
            ru7 f16 = ru7.f(this.R);
            int i17 = ru7.U2;
            f16.n(this, i17);
            ru7 f17 = ru7.f(this.R);
            int i18 = ru7.b3;
            f17.n(this, i18);
            ru7 f18 = ru7.f(this.R);
            int i19 = ru7.k5;
            f18.n(this, i19);
            ru7 f19 = ru7.f(this.R);
            int i20 = ru7.T3;
            f19.n(this, i20);
            this.R = i;
            this.S = k5.a(i);
            ru7.f(this.R).b(this, i2);
            ru7.f(this.R).b(this, i3);
            ru7.f(this.R).b(this, i4);
            ru7.f(this.R).b(this, i5);
            ru7.f(this.R).b(this, i6);
            ru7.f(this.R).b(this, i7);
            ru7.f(this.R).b(this, i8);
            ru7.f(this.R).b(this, i9);
            ru7.f(this.R).b(this, i10);
            ru7.f(this.R).b(this, i11);
            ru7.f(this.R).b(this, i12);
            ru7.f(this.R).b(this, i13);
            ru7.f(this.R).b(this, i14);
            ru7.f(this.R).b(this, i15);
            ru7.f(this.R).b(this, i16);
            ru7.f(this.R).b(this, i17);
            ru7.f(this.R).b(this, i18);
            ru7.f(this.R).b(this, i19);
            ru7.f(this.R).b(this, i20);
            z = true;
        } else {
            z = true;
        }
        this.A0 = z;
        if (fi3.y(this.F3)) {
            this.A0 = ve2.q(li7.s1(this.S.a).M0(Long.valueOf(-this.F3)));
        }
        E2(false);
        y2(false);
        P();
        K();
        w2(false);
        if (this.F0 != null) {
            hw1 hw1Var = this.E3;
            if (hw1Var != null && hw1Var.getFragmentBeginToShow()) {
                z2 = z;
            } else {
                z2 = false;
            }
            G2(z2);
        }
    }

    public final long L2(String str, Runnable runnable) {
        long j;
        wo1 wo1Var;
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
                    wo1Var = new wo1((Object) this, str, (Object) runnable, (byte) 8);
                    if (j > 0 && runnable != null) {
                        wo1Var.run();
                        return j;
                    }
                    am.g3(wo1Var, j);
                    return j;
                }
            }
            G();
            wo1Var = new wo1((Object) this, str, (Object) runnable, (byte) 8);
            if (j > 0) {
            }
            am.g3(wo1Var, j);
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
        ca7 ca7Var;
        az1 az1Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z3;
        int i2;
        View view;
        int i3;
        int i4;
        pbd pbdVar;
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
        if (i > am.M(50.0f) && this.o3 && !am.E) {
            if (z) {
                this.n3 = i;
                li7.d1().edit().putInt("kbd_height_land3", this.n3).commit();
            } else {
                this.m3 = i;
                li7.d1().edit().putInt("kbd_height", this.m3).commit();
            }
        }
        if (this.o3 && this.X0 && this.V0 == null) {
            this.X0 = false;
        }
        boolean T0 = T0();
        bva bvaVar = this.b2;
        hw1 hw1Var = this.E3;
        if (T0) {
            if (z) {
                i2 = this.n3;
            } else {
                i2 = this.m3;
            }
            if (hw1Var != null && hw1Var.getParentLayout() != null) {
                i2 -= ((ActionBarLayout) hw1Var.getParentLayout()).t(false);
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
                pbd pbdVar2 = this.H7;
                if (pbdVar2 != null && i2 > 0 && this.U2 == 1) {
                    ((tbd) pbdVar2).h(i2);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.p4 && !this.o4 && (((i3 = layoutParams.width) != (i4 = am.q.x) || layoutParams.height != i2) && ((pbdVar = this.H7) == null || i3 != -1 || layoutParams.height != -1))) {
                    if (pbdVar == null) {
                        layoutParams.width = i4;
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                    if (bvaVar != null) {
                        int i6 = this.p3;
                        this.p3 = layoutParams.height;
                        bvaVar.requestLayout();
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
                            this.W0.addListener(new xx1(this, (byte) 0));
                            am.g3(this.M4, 50L);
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
        } else if (!this.o3 && !T0() && (ca7Var = this.b3) != null && this.I3 != ca7Var && !J0() && !A() && !org.telegram.ui.ActionBar.e.hasSheets(hw1Var) && (((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())) && (tL_replyKeyboardMarkup = this.c3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            jb jbVar = bvaVar.I;
            if (jbVar.f) {
                jbVar.j();
            } else {
                jbVar.v = true;
            }
            h2(1, 1, false, true);
        }
        if (this.p3 != 0 && !(z3 = this.o3) && z3 != z5 && !T0()) {
            this.p3 = 0;
            bvaVar.requestLayout();
        }
        if (this.o3 && this.Z3) {
            this.Z3 = false;
            if (this.e4) {
                this.e4 = false;
                this.w2.setButtons(this.c3);
            }
            am.r(this.g4);
        }
        k1();
    }

    public final void M0(boolean z) {
        N0(z, false, true);
    }

    public final void M1(defpackage.ca7 r19, defpackage.x97 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.M1(ca7, x97, boolean):void");
    }

    public final boolean M2() {
        az1 az1Var;
        if (this.R6) {
            return true;
        }
        if (this.s1 && ((az1Var = this.F0) == null || az1Var.length() == 0)) {
            this.s1 = false;
        }
        return this.s1;
    }

    public final void N(boolean z) {
        String str;
        boolean z2;
        ca7 ca7Var;
        if (getEditText() != null) {
            str = getEditText().toString();
        } else {
            str = null;
        }
        boolean z3 = false;
        if (this.F3 < 0 && this.L4 && this.O2 == null && (x64.g(this.R).e(str, this.z7) > 0 || ((ca7Var = this.I3) != null && ca7.d3(ca7Var.k)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        on0 on0Var = this.M7;
        if (on0Var.f != z2) {
            z3 = true;
        }
        on0Var.a(z2, z);
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            jy1Var.y = z2;
            jy1Var.invalidate();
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
                    li7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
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
        n02 n02Var;
        az1 az1Var;
        zx1 zx1Var;
        by1 by1Var = this.R0;
        if (by1Var != null) {
            if (this.l3 || ((zx1Var = this.f1) != null && zx1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                v2();
                z2 = false;
            }
            n02 n02Var2 = n02.f;
            n02 n02Var3 = n02.e;
            if (z && this.U2 == 0) {
                if (this.A0) {
                    n02Var = n02.d;
                } else {
                    return;
                }
            } else {
                tz1 tz1Var = this.V0;
                if (tz1Var == null) {
                    currentPage = li7.d1().getInt("selected_page", 0);
                } else {
                    currentPage = tz1Var.getCurrentPage();
                }
                if (currentPage != 0 && ((this.y3 || this.z3) && ((az1Var = this.F0) == null || TextUtils.isEmpty(az1Var.getText())))) {
                    if (currentPage == 1) {
                        n02Var = n02.c;
                    } else {
                        n02Var = n02Var2;
                    }
                } else {
                    n02Var = n02Var3;
                }
            }
            if (!this.A0 && n02Var == n02Var3) {
                n02Var3 = n02Var2;
            } else if (this.b || n02Var == n02Var3) {
                n02Var3 = n02Var;
            }
            by1Var.j(n02Var3, z2);
            if (n02Var3 == n02Var2 && this.V0 == null) {
                rx6.d0(this.R).Y0(true, true, false, 0);
                ArrayList arrayList = li7.s1(this.R).A3;
                int min = Math.min(10, arrayList.size());
                for (int i = 0; i < min; i++) {
                    ay3.k((CharSequence) arrayList.get(i));
                }
            }
        }
    }

    public final void N2(int i) {
        byte b;
        if (!this.l1) {
            if (this.r1 != null || li7.e1().getBoolean("asr_live_text", true)) {
                dwc dwcVar = this.r1;
                if (dwcVar != null && dwcVar.K && ((b = dwcVar.c) == 2 || b == 4)) {
                    if (i != 1 && i != 2 && i != 4 && i != 5) {
                        am.f3(new uw1(this, (byte) 9));
                        return;
                    }
                    dwcVar.i("field: record state " + i, true);
                } else if (dwcVar != null && dwcVar.c == 3) {
                    if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                        dwcVar.i("review: record state " + i, true);
                    }
                } else if (i != 0) {
                    if (dwcVar != null) {
                        dwcVar.i("record state " + i, true);
                    }
                } else {
                    am.f3(new uw1(this, (byte) 9));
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
                lf4.g(e, true);
            }
        }
    }

    public final void O2() {
        if ((this.r1 != null || vbf.a()) && !this.N2 && !this.l1) {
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
        if (fi3.y(this.F3)) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            if (ve2.T(M0) && !M0.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (z && !M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.T2 = false;
            }
            this.y0 = ve2.s(M0);
            this.z0 = ve2.v(M0);
        } else {
            z = false;
        }
        if (!uma.u0) {
            this.T2 = false;
        }
        if (this.T2) {
            if (uma.K0) {
                CameraController.getInstance().initCamera(null);
            }
            SharedPreferences e1 = li7.e1();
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
        zoc zocVar = this.g1;
        if (zocVar != null) {
            zocVar.a(true);
        }
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.setAlpha(1.0f);
            this.i1.setTranslationX(0.0f);
        }
        zoc zocVar2 = this.g1;
        if (zocVar2 != null) {
            zocVar2.setAlpha(1.0f);
            this.g1.setTranslationX(0.0f);
        }
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setAlpha(1.0f);
            this.H = 0.0f;
            z2();
            this.F0.requestFocus();
        }
        zx1 zx1Var = this.f1;
        if (zx1Var != null) {
            zx1Var.setVisibility(8);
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
                e02Var.U0(this.F0.getText(), true, z);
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
                am.r(mx1Var);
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
            Point point = am.q;
            if (point.x > point.y) {
                i = this.n3;
            } else {
                i = this.m3;
            }
            int M = ((((this.d2 - am.m) - am.n) - am.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.G2 == 2) {
                M = Math.min(M, am.M(175.0f) + i);
            }
            int i2 = this.V0.getLayoutParams().height;
            if (i2 != M) {
                AnimatorSet animatorSet = this.q4;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q4 = null;
                }
                this.s4 = M;
                xy1 xy1Var = this.i4;
                if (i2 > M) {
                    uw1 uw1Var = new uw1(this, (byte) 27);
                    this.V0.setLayerType(2, null);
                    if (this.w) {
                        this.x = uw1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        pbd pbdVar = this.H7;
                        int i3 = this.s4 - i;
                        if (pbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.s4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i3), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new yw1(this, (byte) 3));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r63.f);
                        animatorSet2.addListener(new v5(this, uw1Var, (byte) 10));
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
                    pbd pbdVar2 = this.H7;
                    int i4 = this.s4 - i;
                    if (pbdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.s4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i4), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new yw1(this, (byte) 4));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(r63.f);
                    animatorSet3.addListener(new xx1(this, (byte) 1));
                    this.q4 = animatorSet3;
                    this.V0.setLayerType(2, null);
                    animatorSet3.start();
                }
                pbd pbdVar3 = this.H7;
                if (pbdVar3 != null) {
                    ((tbd) pbdVar3).h(M);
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
            int M = am.M(40.0f);
            ufa ufaVar = this.q0;
            if (ufaVar != null && ufaVar.getVisibility() == 0) {
                i = am.M(18.0f);
            } else {
                i = 0;
            }
            i2 = M + i;
        }
        this.I = f8 - (i2 * f5);
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            ca9Var.setTranslationX(f8);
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
        zx1 zx1Var = this.p2;
        zx1Var.setTranslationX(f7);
        this.z1 = f3;
        zx1Var.setAlpha((1.0f - this.y1) * f3);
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
            sd9 sd9Var = this.i1;
            if (sd9Var != null) {
                sd9Var.setTranslationX(f9);
                this.i1.invalidate();
            }
        }
        if (this.F0 != null) {
            float U1 = am.U1(0.88f, 1.0f, f3);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(az1Var.getMeasuredHeight() / 2.0f);
            this.F0.setScaleX(U1);
            this.F0.setScaleY(U1);
            this.F0.setHintRightOffset(am.X1(f3, am.M(60.0f), 0));
        }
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

    public final AnimatorSet S2() {
        a aVar = this.a1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_X, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, View.SCALE_Y, 0.6f, 1.0f));
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(r63.g);
        return animatorSet;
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
            zx1 zx1Var = this.o2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zx1Var.getLayoutParams();
            if (z) {
                i = this.v2.getLayoutParams().height;
            } else {
                i = 0;
            }
            layoutParams.topMargin = i;
            layoutParams.topMargin = am.M(9.0f) + i;
            zx1Var.setLayoutParams(layoutParams);
            this.g7 = z;
            int M = am.M(44.0f);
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
            am.E2(this.x2);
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
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            rx6.d0(this.R).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), "", null, null, null, null, 0L, false, true, null);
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
                ofFloat.addUpdateListener(new yw1(this, (byte) 1));
                this.P1.setDuration(200L);
                this.P1.setInterpolator(r63.g);
                this.P1.start();
                return;
            }
        }
        this.O1 = 0.0f;
        wb2 F0 = F0();
        if (F0 != null) {
            F0.setInputBubbleExtraAlpha(1.0f);
        }
        zx1 zx1Var = this.f1;
        if (zx1Var != null) {
            zx1Var.invalidate();
        }
    }

    public final void V() {
        am.w1(this.F0);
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
        dy1 dy1Var = new dy1(this, getContext(), (byte) 2);
        this.m2 = dy1Var;
        si9 si9Var = new si9(getContext());
        this.J2 = si9Var;
        dy1Var.setImageDrawable(si9Var);
        si9 si9Var2 = this.J2;
        int i = jwb.Ll;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ewb ewbVar = this.K4;
        hxb.x(this, si9Var2, i, ewbVar, mode);
        this.J2.a(2131231503, false);
        this.m2.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.m2;
        int i2 = jwb.i6;
        hxb.R(dy1Var2, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
        this.m2.setVisibility(8);
        am.W3(this.m2, false, 0.1f, true, false);
        this.e2.addView(this.m2, 0, b1f.o(44, 44));
        this.m2.setOnClickListener(new xw1(this, (byte) 19));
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
        n02 n02Var;
        int i;
        String M0;
        String str;
        hy1 hy1Var = this.c1;
        if (hy1Var == null) {
            return;
        }
        this.d1 = z;
        if (z2) {
            SharedPreferences e1 = li7.e1();
            boolean z3 = false;
            if (fi3.y(this.F3)) {
                TLRPC.Chat M02 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                if (ve2.T(M02) && !M02.megagroup) {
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
            n02Var = n02.b;
        } else {
            n02Var = n02.a;
        }
        hy1Var.j(n02Var, z2);
        int i2 = 2131754729;
        if (this.d1) {
            i = 2131754731;
        } else {
            i = 2131754729;
        }
        hy1Var.setContentDescription(jh6.M0(i, null));
        if (k0()) {
            M0 = jh6.M0(2131754870, null);
        } else {
            if (this.d1) {
                i2 = 2131754731;
            }
            M0 = jh6.M0(i2, null);
        }
        this.a1.setContentDescription(M0);
        m0();
        g02 g02Var = this.a2;
        if (g02Var != null) {
            g02Var.d(k0());
        }
        hy1Var.sendAccessibilityEvent(8);
    }

    public final void X() {
        if (this.m0 == null) {
            nq0 nq0Var = new nq0(getContext());
            this.m0 = nq0Var;
            nq0Var.setOnClickListener(new xw1(this, (byte) 10));
            this.n2.addView(this.m0, b1f.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            am.W3(this.m0, false, 1.0f, true, false);
            nq0 nq0Var2 = this.m0;
            if (!nq0Var2.f) {
                nq0Var2.f = true;
                nq0Var2.h = 1.0f;
                nq0Var2.requestLayout();
                nq0Var2.invalidate();
            }
        }
    }

    public final void X1(ca7 ca7Var, wv1 wv1Var, ca7 ca7Var2) {
        boolean z;
        ca7 ca7Var3;
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.V7() && this.J3 != ca7Var2) {
            z = true;
        } else {
            z = false;
        }
        TL_stories.StoryItem storyItem = null;
        if (ca7Var != null) {
            if (this.L3 == null && (ca7Var3 = this.b3) != this.I3) {
                this.L3 = ca7Var3;
            }
            this.I3 = ca7Var;
            this.K3 = wv1Var;
            this.J3 = ca7Var2;
            if (hw1Var == null || !hw1Var.x4 || hw1Var.m4 != ca7Var) {
                J1(ca7Var, true, true);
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
            storyItem = e02Var.L0();
        }
        MediaController y = MediaController.y();
        ca7 threadMessage = getThreadMessage();
        y.n1 = ca7Var;
        y.o1 = threadMessage;
        y.p1 = storyItem;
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
        this.c0.setTextColor(I0(jwb.y6));
        this.c0.setTypeface(am.o());
        this.c0.setCenterAlign(true);
        addView(this.c0, Math.min(2, getChildCount()), b1f.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
                ofFloat.addUpdateListener(new yw1(this, (byte) 5));
                this.w0.addListener(new wx1(this, z2, (byte) 0));
                this.w0.setDuration(220L);
                this.w0.setInterpolator(r63.f);
                this.w0.start();
            }
        }
        this.G2 = i;
    }

    public final void Z(boolean z) {
        if (this.u2 != null) {
            return;
        }
        jy1 jy1Var = new jy1(this, getContext(), this.K4);
        this.u2 = jy1Var;
        jy1Var.setContentDescription(jh6.M0(2131751233, null));
        if (z) {
            n7f.a(this.u2);
        }
        this.o2.addView(this.u2, b1f.e(44, 44, 85));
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
                    e02Var.c1();
                }
                Point point = am.q;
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
                po poVar = this.z4;
                xy1 xy1Var = this.i4;
                bva bvaVar = this.b2;
                if (z5) {
                    if (z4) {
                        ru7.e().k(ru7.l1, 1);
                    }
                    int height = bvaVar.getHeight();
                    this.d2 = height;
                    int M = ((((height - am.m) - am.n) - am.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                    this.s4 = M;
                    if (this.G2 == 2) {
                        this.s4 = Math.min(M, am.M(175.0f) + i);
                    }
                    if (this.H7 == null) {
                        this.V0.getLayoutParams().height = this.s4;
                    }
                    bvaVar.requestLayout();
                    if (this.i6) {
                        bvaVar.setForeground(new jc1(this));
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
                        pbd pbdVar = this.H7;
                        int i2 = this.s4 - i;
                        if (pbdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, xy1Var, -i2), ObjectAnimator.ofInt(this.V0, xy1Var, -(this.s4 - i)), ObjectAnimator.ofFloat(this.u4, "animationProgress", 1.0f));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(r63.f);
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
                        animatorSet2.addListener(new xx1(this, (byte) 2));
                        this.q4 = animatorSet2;
                        this.V0.setLayerType(2, null);
                        poVar.d();
                        this.r4 = 0.0f;
                        bvaVar.invalidate();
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
                    pbd pbdVar2 = this.H7;
                    if (pbdVar2 != null) {
                        ((tbd) pbdVar2).h(this.s4);
                    }
                } else {
                    if (z4) {
                        ru7.e().k(ru7.m1, 1);
                    }
                    if (z2) {
                        this.p4 = true;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        if (this.H7 != null) {
                            animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        } else {
                            animatorSet3.playTogether(ObjectAnimator.ofInt(this, xy1Var, 0), ObjectAnimator.ofInt(this.V0, xy1Var, 0), ObjectAnimator.ofFloat(this.u4, "animationProgress", 0.0f));
                        }
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(r63.f);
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
                        animatorSet3.addListener(new co(this, i, (byte) 3));
                        this.r4 = 1.0f;
                        bvaVar.invalidate();
                        this.q4 = animatorSet3;
                        this.V0.setLayerType(2, null);
                        poVar.d();
                        animatorSet3.start();
                    } else {
                        this.r4 = 0.0f;
                        if (this.H7 == null) {
                            setTranslationY(0.0f);
                            this.V0.setTranslationY(0.0f);
                            this.V0.getLayoutParams().height = i;
                        }
                        bvaVar.requestLayout();
                        bvaVar.setForeground(null);
                        bvaVar.setWillNotDraw(false);
                        AnimatedArrowDrawable animatedArrowDrawable2 = this.u4;
                        if (animatedArrowDrawable2 != null) {
                            animatedArrowDrawable2.setAnimationProgress(0.0f);
                        }
                    }
                    pbd pbdVar3 = this.H7;
                    if (pbdVar3 != null) {
                        ((tbd) pbdVar3).h(i);
                    }
                }
                dy1 dy1Var = this.T0;
                if (dy1Var != null) {
                    if (this.o4) {
                        dy1Var.setContentDescription(jh6.M0(2131754889, "AccDescrCollapsePanel"));
                    } else {
                        dy1Var.setContentDescription(jh6.M0(2131754879, "AccDescrExpandPanel"));
                    }
                }
            }
        }
    }

    @Override
    public final boolean a() {
        kp3 kp3Var = this.j1;
        if (kp3Var != null && kp3Var.s()) {
            return true;
        }
        return false;
    }

    public final void a0() {
        boolean z;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.d1 != djc.t0) {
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
        this.V0.setDragListener(new klc(this));
        tz1 tz1Var4 = this.V0;
        if (tz1Var4 != null) {
            tz1Var4.K(-this.F3, !this.A0, !this.b);
        }
        x();
        K();
    }

    public final void a1(TLRPC.Document document, String str, y97 y97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        TL_stories.StoryItem storyItem;
        if (this.H0 > 0 && !c()) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                j02 j02Var = this.G0;
                e02Var.e1(j02Var, ((kua) j02Var.c).getText(), true);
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
        tca tcaVar = null;
        if (e02Var2 != null) {
            storyItem = e02Var2.L0();
        } else {
            storyItem = null;
        }
        ifa B = ifa.B(this.R);
        long j = this.F3;
        ca7 ca7Var = this.I3;
        ca7 threadMessage = getThreadMessage();
        wv1 wv1Var = this.K3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            tcaVar = hw1Var.Y6();
        }
        B.t0(document, str, j, ca7Var, threadMessage, storyItem, wv1Var, y97Var, z, i, i2, z3, obj, tcaVar, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        e02 e02Var3 = this.O3;
        if (e02Var3 != null) {
            e02Var3.v(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        rx6.d0(this.R).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                        int i2 = jwb.Ll;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        ewb ewbVar = this.K4;
                        hxb.s(imageView3, i2, ewbVar, mode);
                        this.l2.setImageResource(2131231520);
                        ImageView imageView4 = this.l2;
                        int i3 = jwb.i6;
                        hxb.R(imageView4, jwb.f0(I0(i3), 1, -1), null, hxb.M(i3), ewbVar);
                        if (this.S7) {
                            this.l2.setTranslationX(am.M(42.0f));
                            this.o2.addView(this.l2, b1f.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                        } else {
                            this.e2.addView(this.l2, 0, b1f.o(44, 44));
                        }
                        this.l2.setOnClickListener(new xw1(this, (byte) 1));
                        this.l2.setContentDescription(jh6.M0(2131754917, null));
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
                ofFloat.addUpdateListener(new yw1(this, (byte) 10));
                this.n5.addListener(new wx1(this, z, (byte) 1));
                this.n5.setDuration(220L);
                this.n5.setInterpolator(r63.h);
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
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.Vf));
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.Tf));
        hashSet.add(Integer.valueOf(jwb.Sf));
        hashSet.add(Integer.valueOf(jwb.Pe));
    }

    @Override
    public final boolean b() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.N4()) {
            return true;
        }
        return false;
    }

    public final void b0() {
        if (this.T0 != null) {
            return;
        }
        dy1 dy1Var = new dy1(this, getContext(), (byte) 3);
        this.T0 = dy1Var;
        dy1Var.setScaleType(ImageView.ScaleType.CENTER);
        dy1 dy1Var2 = this.T0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(I0(jwb.Ll), false);
        this.u4 = animatedArrowDrawable;
        dy1Var2.setImageDrawable(animatedArrowDrawable);
        this.T0.setVisibility(8);
        this.T0.setScaleX(0.1f);
        this.T0.setScaleY(0.1f);
        this.T0.setAlpha(0.0f);
        dy1 dy1Var3 = this.T0;
        int i = jwb.i6;
        hxb.R(dy1Var3, jwb.f0(I0(i), 1, -1), null, hxb.M(i), this.K4);
        this.p2.addView(this.T0, b1f.e(44, 44, 85));
        this.T0.setOnClickListener(new xw1(this, (byte) 9));
        this.T0.setContentDescription(jh6.M0(2131754879, "AccDescrExpandPanel"));
    }

    public final void b1(TL_keyboard.KeyboardButton keyboardButton) {
        boolean z;
        ca7 ca7Var;
        hw1 hw1Var;
        if (this.I3 != null && (hw1Var = this.E3) != null && hw1Var.x4 && hw1Var.c() == this.I3.f1()) {
            z = true;
        } else {
            z = false;
        }
        if ((this.I3 != null && !z) || fr0.d(this.R, this.F3)) {
            ca7Var = this.I3;
        } else if (fi3.y(this.F3)) {
            ca7Var = this.b3;
        } else {
            ca7Var = null;
        }
        ca7 ca7Var2 = this.I3;
        if (ca7Var2 == null || z) {
            ca7Var2 = this.b3;
        }
        boolean u0 = u0(keyboardButton, ca7Var, ca7Var2, null);
        if (this.I3 != null && !z) {
            o1();
            J1(this.L3, true, false);
        } else {
            ca7 ca7Var3 = this.b3;
            if (ca7Var3 != null && ca7Var3.k.reply_markup.single_use) {
                if (u0) {
                    o1();
                } else {
                    h2(0, 0, true, true);
                }
                li7.s1(this.R).a4.edit().putInt("answered_" + getTopicKeyString(), this.b3.f1()).commit();
            }
        }
        e02 e02Var = this.O3;
        if (e02Var != null) {
            e02Var.v(null, true, 0, 0, 0L);
        }
    }

    public final void b2(boolean z, boolean z2) {
        mwc mwcVar;
        if (this.J1 && (mwcVar = this.S1) != null) {
            if (this.T1 != z || !z2) {
                this.T1 = z;
                sd9 sd9Var = this.i1;
                float f = 1.0f;
                if (sd9Var != null) {
                    mwcVar.c(Math.round(Math.max(1.0f, (sd9Var.w - sd9Var.s) * sd9Var.r)));
                }
                if (z) {
                    am.r(this.W1);
                } else if (this.S1.c.hasFocus()) {
                    am.w1(this.S1.c);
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
                    ofFloat.addUpdateListener(new yw1(this, (byte) 11));
                    this.V1.setDuration(360L);
                    this.V1.setInterpolator(r63.h);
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
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.X7()) {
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
        ewb ewbVar = this.K4;
        az1 az1Var = new az1(this, context, ewbVar);
        this.F0 = az1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            az1Var.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            this.F0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.F0.setDelegate(new lx1(this));
        hw1 hw1Var = this.E3;
        if (hw1Var != null && hw1Var.getParentLayout() != null && ((ActionBarLayout) hw1Var.getParentLayout()).b) {
            this.F0.setWindowView(hw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            this.F0.setWindowView(this.D3.getWindow().getDecorView());
        }
        if (hw1Var != null) {
            encryptedChat = hw1Var.h;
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
        this.F0.setPadding(0, am.M(9.0f), 0, am.M(10.0f));
        this.F0.setBackgroundDrawable(null);
        hxb.X(this.F0, jwb.Le, ewbVar);
        hxb.G(this.F0, jwb.Yc, ewbVar);
        hxb.C(this.F0, jwb.lg, ewbVar);
        az1 az1Var3 = this.F0;
        int i4 = jwb.Me;
        hxb.A(az1Var3, i4, ewbVar);
        hxb.D(this.F0, i4, ewbVar);
        hxb.v(this.F0, jwb.Ne, ewbVar);
        hxb.y(this.F0, jwb.mg, ewbVar);
        az1 az1Var4 = this.F0;
        boolean z2 = this.L4;
        if (z2) {
            f = 50.0f;
        } else {
            f = 2.0f;
        }
        FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 80, 52.0f, 0.0f, f, 1.5f);
        zx1 zx1Var = this.n2;
        zx1Var.addView(az1Var4, 1, d);
        mr9 mr9Var = new mr9(this.R, ewbVar, getContext());
        this.r2 = mr9Var;
        mr9Var.setAllowActions(false);
        this.r2.setMaxHeight(am.M(150.0f));
        this.r2.setMinHeight(am.M(88.0f));
        this.r2.setVisibility(8);
        this.r2.setPadding(am.M(8.0f), am.M(9.0f), am.M(8.0f), am.M(10.0f));
        this.r2.setOnClickListener(new xw1(this, (byte) 13));
        mr9 mr9Var2 = this.r2;
        if (z2) {
            i2 = 50;
        } else {
            i2 = 2;
        }
        zx1Var.addView(mr9Var2, 2, b1f.d(-1, -2.0f, 80, 44.0f, 0.0f, i2 - 8, 1.5f));
        this.F0.setOnKeyListener(new bz1(this));
        this.F0.setOnEditorActionListener(new cz1(this, (byte) 0));
        this.F0.addTextChangedListener(new dz1(this));
        this.F0.addTextChangedListener(new ez1(this));
        this.F0.addTextChangedListener(new zi());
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
        if (hw1Var == null || !hw1Var.getFragmentBeginToShow()) {
            z = false;
        }
        G2(z);
        if (hw1Var != null) {
            hw1Var.I4(false, false);
        }
        x2(this.k7);
    }

    public final rc c1() {
        rc rcVar = new rc(getContext());
        Drawable drawable = (Drawable) rcVar.b;
        rcVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        am.g3(new qc(rcVar, (byte) 2), 160L);
        return rcVar;
    }

    public final void c2(boolean z) {
        hw1 hw1Var;
        kp3 kp3Var;
        boolean z2;
        float f;
        float f2;
        if ((z || this.s2) && (hw1Var = this.E3) != null && !hw1Var.z() && ((kp3Var = this.j1) == null || !kp3Var.q())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.t6 != z2) {
            if (z2) {
                li7.s1(this.R).Q1().b();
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
            scaleX.scaleY(f3).setInterpolator(r63.h).setDuration(420L).withEndAction(new dx1(this, z2, (byte) 1)).start();
            if (z2) {
                rc rcVar = this.h2;
                Objects.requireNonNull(rcVar);
                imageView.postDelayed(new qc(rcVar, (byte) 1), 220L);
                xl5 xl5Var = this.N;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    this.N = null;
                }
                if (li7.e1().getInt("aihintshown", 0) < 3) {
                    xl5 xl5Var2 = new xl5(getContext(), 3);
                    this.N = xl5Var2;
                    xl5Var2.q(true);
                    this.N.u(jh6.M0(2131754989, null));
                    setHintGlass(this.N);
                    this.N.p(0.0f, (imageView.getWidth() / 2.0f) + am.M(4.0f));
                    addView(this.N, b1f.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                    xl5 xl5Var3 = this.N;
                    xl5Var3.r0 = new fx1(this, xl5Var2, (byte) 1);
                    xl5Var3.d = 4000L;
                    xl5Var3.w();
                    li7.e1().edit().putInt("aihintshown", li7.e1().getInt("aihintshown", 0) + 1).apply();
                    return;
                }
                return;
            }
            xl5 xl5Var4 = this.N;
            if (xl5Var4 != null) {
                xl5Var4.f(true);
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
        zx1 zx1Var = new zx1(this, getContext(), (byte) 3);
        this.f1 = zx1Var;
        if (this.Q3 == null) {
            i = 8;
        } else {
            i = 0;
        }
        zx1Var.setVisibility(i);
        this.f1.setFocusable(true);
        this.f1.setFocusableInTouchMode(true);
        this.f1.setClickable(true);
        this.n2.addView(this.f1, b1f.e(-1, 44, 80));
        ?? imageView = new ImageView(getContext());
        this.h1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.h1.f(2131623975, 28, 28, null);
        this.h1.getAnimatedDrawable().p0 = true;
        this.E5 = this.h1.getAnimatedDrawable();
        C2();
        this.h1.setContentDescription(jh6.M0(2131751557, "Delete"));
        ca9 ca9Var = this.h1;
        int i2 = jwb.i6;
        pg0 f0 = jwb.f0(I0(i2), 1, -1);
        dxb M = hxb.M(i2);
        ewb ewbVar = this.K4;
        hxb.R(ca9Var, f0, null, M, ewbVar);
        this.f1.addView(this.h1, b1f.c(44.0f, 44));
        this.h1.setOnClickListener(new xw1(this, (byte) 18));
        zoc zocVar = new zoc(getContext());
        this.g1 = zocVar;
        zocVar.setVisibility(4);
        zoc zocVar2 = this.g1;
        zocVar2.T = !this.i6;
        zocVar2.setRoundFrames(true);
        this.g1.setDelegate(new my1(this, (byte) 0));
        this.f1.addView(this.g1, b1f.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.d = textPaint;
        view.e = -1L;
        textPaint.setTextSize(am.M(14.0f));
        view.b = context.getDrawable(2131232818);
        view.a = jwb.b0(am.M(5.0f), jwb.x0(null, jwb.hg, false));
        view.b();
        view.setTime(0);
        this.g1.setTimeHintView(view);
        this.b2.addView((View) view, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        sd9 sd9Var = new sd9(getContext(), ewbVar);
        this.i1 = sd9Var;
        this.f1.addView(sd9Var, b1f.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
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
        return frameLayout.getHeight() - am.M(44.0f);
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
                SharedPreferences e1 = li7.e1();
                if (e1.getInt(sb2, 0) < 2) {
                    xl5 xl5Var = this.F6;
                    if (xl5Var == null || !xl5Var.W || this.G6 != z) {
                        e1.edit().putInt(sb2, e1.getInt(sb2, 0) + 1).apply();
                        this.G6 = z;
                        xl5 xl5Var2 = this.F6;
                        if (xl5Var2 != null) {
                            xl5Var2.f(true);
                            this.F6 = null;
                        }
                        xl5 xl5Var3 = new xl5(getContext(), 3);
                        this.F6 = xl5Var3;
                        xl5Var3.r(13.0f);
                        setHintGlass(xl5Var3);
                        xl5Var3.q(true);
                        if (z) {
                            i = 2131755005;
                        } else {
                            i = 2131755006;
                        }
                        xl5Var3.u(am.V2(jh6.M0(i, null)));
                        addView(xl5Var3, b1f.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
                        v1(xl5Var3);
                        getViewTreeObserver().addOnPreDrawListener(new defpackage.z(this, xl5Var3, (byte) 1));
                        xl5Var3.r0 = new fx1(this, xl5Var3, (byte) 0);
                        xl5Var3.d = 3500L;
                        xl5Var3.w();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jy1 jy1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat M0;
        boolean z;
        float f;
        float f2;
        double d;
        byte[] bArr;
        dy1 dy1Var;
        long j;
        n02 n02Var;
        int i3;
        int i4 = 0;
        if (i == ru7.Z5) {
            if (i2 == this.R && objArr.length > 0 && ((Long) objArr[0]).longValue() == l()) {
                o2();
            }
        } else if (i == ru7.n4) {
            tz1 tz1Var = this.V0;
            if (tz1Var != null) {
                tz1Var.Q.m1();
            }
            qz1 qz1Var = this.w2;
            if (qz1Var != null) {
                ArrayList arrayList = qz1Var.n;
                while (i4 < arrayList.size()) {
                    ((vr0) arrayList.get(i4)).invalidate();
                    i4++;
                }
            }
            az1 az1Var = this.F0;
            if (az1Var != null) {
                az1Var.postInvalidate();
                this.F0.q();
            }
        } else if (i == ru7.m2) {
            if (((Integer) objArr[0]).intValue() == this.v3) {
                if (this.l3 && !this.b4 && !c()) {
                    this.b4 = true;
                    li7 s1 = li7.s1(this.S.a);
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
        } else if (i == ru7.s) {
            az1 az1Var2 = this.F0;
            if (az1Var2 != null && az1Var2.isFocused()) {
                am.w1(this.F0);
            }
        } else {
            int i5 = ru7.o2;
            int i6 = ru7.p2;
            int i7 = 5;
            if (i != i5 && i != i6) {
                if (i == ru7.n2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                        this.d1 = !booleanValue;
                        hy1 hy1Var = this.c1;
                        if (hy1Var != null) {
                            if (booleanValue) {
                                n02Var = n02.a;
                            } else {
                                n02Var = n02.b;
                            }
                            hy1Var.j(n02Var, true);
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
                        l02 l02Var = this.Z0;
                        if (l02Var != null) {
                            l02Var.a(this.X1);
                        }
                        g02 g02Var = this.a2;
                        if (g02Var != null) {
                            g02Var.e = false;
                        }
                    }
                } else if (i == ru7.q2) {
                    this.u3 = false;
                    this.Q3 = null;
                    this.T3 = null;
                    if (this.d1) {
                        j = 1500;
                    } else {
                        j = 800;
                    }
                    this.j7 = SystemClock.uptimeMillis() + j;
                    am.g3(new mx1(this, (byte) 6), j + 16);
                } else if (i == ru7.r2) {
                    this.j7 = 0L;
                    this.Q3 = null;
                    this.T3 = null;
                    l02 l02Var2 = this.Z0;
                    if (l02Var2 != null) {
                        l02Var2.a(this.X1);
                    }
                    Q(true);
                    this.u3 = true;
                    B2(0, true);
                } else if (i == ru7.t2) {
                    if (((Integer) objArr[0]).intValue() == this.v3) {
                        this.j7 = 0L;
                        this.X1 = 0L;
                        Object obj = objArr[1];
                        if (obj instanceof wmc) {
                            wmc wmcVar = (wmc) obj;
                            this.T3 = wmcVar;
                            String str = (String) objArr[2];
                            this.R3 = str;
                            ArrayList<Bitmap> arrayList2 = (ArrayList) objArr[3];
                            this.X1 = wmcVar.r;
                            zoc zocVar = this.g1;
                            if (zocVar != null) {
                                zocVar.setVideoPath(str);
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
                                long e = djc.h(this.R).e();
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
                                this.S3 = new ca7(djc.t0, tL_message, false, true);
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
                                if (z && (dy1Var = this.g2) != null) {
                                    this.k2 = 0.0f;
                                    dy1Var.setAlpha(0.0f);
                                    dy1Var.setScaleX(0.0f);
                                    dy1Var.setScaleY(0.0f);
                                }
                                this.X1 = (long) (1000.0d * d);
                                sd9 sd9Var = this.i1;
                                String str2 = this.R3;
                                if (!sd9Var.T) {
                                    sd9Var.r = (float) d;
                                    sd9Var.s = f;
                                    sd9Var.w = f2;
                                    sd9Var.x = false;
                                    sd9Var.h.t(am.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                                    sd9Var.f.a(false, false);
                                    tnc tncVar = sd9Var.n;
                                    if (tncVar == null) {
                                        tncVar = new tnc();
                                        sd9Var.n = tncVar;
                                        tncVar.K = new av4(sd9Var);
                                    }
                                    tncVar.i0(Uri.fromFile(new File(str2)), "other");
                                    sd9Var.i(false);
                                    sd9Var.L = 0;
                                    sd9Var.M = bArr;
                                    Bitmap bitmap = sd9Var.S0;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        sd9Var.S0 = null;
                                    }
                                    sd9Var.V0 = null;
                                    sd9Var.W0 = false;
                                    sd9Var.P0 = -1;
                                    sd9Var.I0.a();
                                    sd9Var.H0.a();
                                    sd9Var.invalidate();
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
                                if (z && li7.e1().getBoolean("design_voice_live_field", true) && !this.N2 && this.Q3 != null) {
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
                } else if (i == ru7.v2) {
                    Activity activity = this.D3;
                    if (activity != null) {
                        if (!((Boolean) objArr[0]).booleanValue()) {
                            i4 = Integer.MIN_VALUE;
                        }
                        activity.setVolumeControlStream(i4);
                    }
                } else if (i == ru7.g2) {
                    Integer num = (Integer) objArr[0];
                    if (this.S3 != null && MediaController.y().I(this.S3)) {
                        ca7 ca7Var = MediaController.y().v0;
                        ca7 ca7Var2 = this.S3;
                        ca7Var2.b0 = ca7Var.b0;
                        ca7Var2.i0 = ca7Var.i0;
                    }
                } else if (i == ru7.B0) {
                    by1 by1Var = this.R0;
                    if (by1Var != null) {
                        by1Var.invalidate();
                    }
                } else if (i == ru7.K) {
                    if (!((Boolean) objArr[6]).booleanValue()) {
                        long longValue = ((Long) objArr[3]).longValue();
                        Integer num2 = (Integer) objArr[1];
                        if (longValue == this.F3 && (chatFull = this.S2) != null && chatFull.slowmode_seconds != 0 && !ca7.g3(num2.intValue()) && (M0 = li7.s1(this.S.a).M0(Long.valueOf(this.S2.id))) != null && !ve2.N(M0) && !ve2.h0(M0)) {
                            TLRPC.ChatFull chatFull2 = this.S2;
                            int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
                            TLRPC.ChatFull chatFull3 = this.S2;
                            chatFull2.slowmode_next_send_date = currentTime + chatFull3.slowmode_seconds;
                            chatFull3.flags |= 262144;
                            setSlowModeTimer(chatFull3.slowmode_next_send_date);
                        }
                    }
                } else if (i == ru7.p1) {
                    if (this.S2 != null) {
                        J2();
                    }
                } else if (i == ru7.u2) {
                    this.Q3 = null;
                    this.T3 = null;
                    B2(4, true);
                } else if (i == ru7.U2) {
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
                } else if (i == ru7.b3) {
                    y2(true);
                } else if (i == ru7.k5) {
                    if (this.s2 && (jy1Var = this.K0) != null) {
                        jy1Var.setLocked(!djc.h(this.R).p());
                    }
                    p0();
                } else if (i == ru7.T3) {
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
        sd9 sd9Var;
        tz1 tz1Var = this.V0;
        if (tz1Var != null && tz1Var.getVisibility() == 0 && this.V0.getStickersExpandOffset() != 0.0f) {
            canvas.save();
            canvas.clipRect(0, am.M(2.0f), getMeasuredWidth(), getMeasuredHeight());
            canvas.translate(0.0f, -this.V0.getStickersExpandOffset());
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
        if (this.J1 && (sd9Var = this.i1) != null && sd9Var.getTrimProgress() > 0.0f) {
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
        zx1 zx1Var = this.o2;
        if (view != view2 && view != zx1Var) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            float measuredHeight = getMeasuredHeight() - this.J7.f;
            canvas.save();
            if (view == zx1Var) {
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
    public final void e(TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, boolean z2, int i, int i2) {
        if (this.S7) {
            return;
        }
        wv1 wv1Var = this.K3;
        hw1 hw1Var = this.E3;
        if (wv1Var != null && hw1Var != null && wv1Var.f) {
            hw1Var.wc();
        } else if (c() && i == 0) {
            ck.I(this.D3, hw1Var.a(), new ux1(this, document, str, obj, y97Var, z), this.K4);
        } else {
            ck.X(this.R, this.F3, 1, new vx1(this, document, str, y97Var, z2, i, i2, obj, z));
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
        float z2;
        int i8;
        this.Y5 = false;
        if (this.a2 != null && this.C2 != null && !this.D1 && ae6.e(360928) && this.C2.isShown()) {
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
                float measuredHeight = ((this.a2.getMeasuredHeight() / 2.0f) - am.M(3.0f)) + (iArr[1] - iArr2[1]);
                RecordCircle recordCircle2 = this.C2;
                float f17 = recordCircle2.K;
                float f18 = recordCircle2.L;
                float max = (Math.max(recordCircle2.M, am.M(10.0f)) * 1.5f) + am.M(6.0f);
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
                    int max2 = Math.max(1, Math.round(am.p * 0.75f));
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
                    int I0 = I0(jwb.Uf) | (-16777216);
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
                        iArr4[i13] = vo2.f(f21, I0, i8);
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
                    s3b s3bVar = this.L5;
                    if (s3bVar == null) {
                        s3bVar = new s3b(2400);
                        this.L5 = s3bVar;
                    }
                    s3bVar.a();
                    this.L5.e(false);
                    s3b s3bVar2 = this.L5;
                    s3bVar2.u = iArr4;
                    s3bVar2.t = true;
                    float f22 = 0.12f;
                    if (jwb.I.o()) {
                        f = 0.12f;
                    } else {
                        f = 0.0f;
                    }
                    s3bVar2.v = f;
                    float f23 = width;
                    this.L5.U = 0L;
                    float f24 = -am.M(2400.0f);
                    if (SystemClock.uptimeMillis() - this.I5 < 80) {
                        f2 = this.K5;
                        f3 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    float max3 = Math.max(f24, Math.min(f3, f2));
                    if (max3 < (-am.M(150.0f))) {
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
                    s3b s3bVar3 = this.L5;
                    s3bVar3.T = 0.0f;
                    s3bVar3.S = 0.0f;
                    float f25 = i10;
                    float min = Math.min(1.0f, 1400.0f / f25);
                    float f26 = am.p;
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
                                if (Q2(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f27) * min) {
                                    i7 = i23;
                                    f15 = f20;
                                    i25 = i31;
                                } else {
                                    float Q22 = Q2(i32 + 11);
                                    float Q23 = Q2(i32 + 12);
                                    float Q24 = Q2(i32 + 14);
                                    float f29 = i27 + f19;
                                    float f30 = Q22 - 0.5f;
                                    i6 = i27;
                                    float f31 = max2;
                                    float f32 = (f30 * f31) + f29;
                                    i7 = i23;
                                    float f33 = Q23 - 0.5f;
                                    float f34 = (f33 * f31) + i23 + f20;
                                    float f35 = this.R5;
                                    f12 = f18;
                                    f13 = f22;
                                    float i33 = Utilities.i((f32 - f35) / (this.S5 - f35), 1.0f, 0.0f);
                                    float f36 = (0.03f * Q24) + (i33 * f13) + 0.04f;
                                    float min2 = (Math.min(f36, 0.09f) * this.M5) + f32;
                                    f14 = f5;
                                    float x = j10.x(f33, 3.0f, f26, f14);
                                    float x2 = j10.x(f30, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        z2 = U2(min2, f34, x, x2, max3, Q2(i32 + 15));
                                        f15 = f20;
                                        f16 = f19;
                                        this.L5.k(min2, f34, kq1.i(Q22, 0.2f, 0.38f, min2 - x, x), Math.min(f34, measuredHeight) - (((Q24 * 10.0f) + 6.0f) * f26), x, x2, z2, f36, P2(iArr8, R2(i28)));
                                        s3b s3bVar4 = this.L5;
                                        float abs = (Math.abs(x - min2) * 1.35f) / z2;
                                        s3bVar4.f(Math.max(-abs, Math.min(abs, max3)));
                                    } else {
                                        f15 = f20;
                                        f16 = f19;
                                        z2 = gwb.z(i33, 0.16f, 0.92f, (Q2(i32 + 15) * 0.16f) + 0.5f);
                                        this.L5.k(min2, f34, kq1.i(Q22, 0.25f, f27, f14 - min2, min2), Math.min(f34, measuredHeight) - (((Q24 * 22.0f) + 8.0f) * f26), x, x2, z2, f36, P2(iArr8, R2(i28)));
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
                                if (Q2(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f41) {
                                    float Q25 = Q2(i40 + 6);
                                    float Q26 = Q2(i40 + 7);
                                    float Q27 = Q2(i40 + 8);
                                    i = i9;
                                    float f42 = Q25 - 0.5f;
                                    int i41 = i24;
                                    float f43 = max2;
                                    float f44 = (f42 * f43) + f40 + i37;
                                    i2 = i34;
                                    float f45 = Q26 - 0.5f;
                                    float f46 = (f43 * f45) + f37 + i34;
                                    float f47 = f44 - f38;
                                    float f48 = f46 - f39;
                                    i4 = max2;
                                    float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                                    if (sqrt < am.M(1.0f)) {
                                        double d = Q27 * 3.141592653589793d * 2.0d;
                                        float cos = (float) Math.cos(d);
                                        f8 = (float) Math.sin(d);
                                        f9 = cos;
                                    } else {
                                        f8 = f48 / sqrt;
                                        f9 = f47 / sqrt;
                                    }
                                    float Q28 = ((Q2(i40 + 9) * 13.0f) + 7.0f) * f26;
                                    if (z3) {
                                        f10 = 0.6f;
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    float f49 = Q28 * f10;
                                    float f50 = Q27 * 0.05f;
                                    float f51 = f9;
                                    float f52 = f8;
                                    float min4 = (Math.min(f50, 0.09f) * this.M5) + f44;
                                    float x3 = j10.x(f45, 3.0f, f26, f5);
                                    float x4 = j10.x(f42, 2.0f, f26, measuredHeight);
                                    if (z3) {
                                        f7 = max3;
                                        Q2 = U2(min4, f46, x3, x4, max3, Q2(i40 + 10)) * 1.08f;
                                        f11 = f50;
                                        i5 = i35;
                                        this.L5.k(min4, f46, kq1.i(Q25, 0.2f, 0.38f, min4 - x3, x3), Math.min(f46, measuredHeight) - (((Q26 * 10.0f) + 6.0f) * f26), x3, x4, Q2, f11, P2(iArr8, R2(i38)));
                                        s3b s3bVar5 = this.L5;
                                        float abs2 = (Math.abs(x3 - min4) * 1.35f) / Q2;
                                        s3bVar5.f(Math.max(-abs2, Math.min(abs2, f7)));
                                    } else {
                                        f11 = f50;
                                        i5 = i35;
                                        f7 = max3;
                                        Q2 = (Q2(i40 + 10) * 0.2f) + 0.56f;
                                        this.L5.k(min4, f46, kq1.i(Q25, 0.25f, 0.3f, f5 - min4, min4), Math.min(f46, measuredHeight) - (((Q26 * 22.0f) + 8.0f) * f26), x3, x4, Q2, f11, P2(iArr8, R2(i38)));
                                    }
                                    s3b s3bVar6 = this.L5;
                                    int i42 = s3bVar6.D;
                                    int i43 = ((i42 + s) - 1) % s3bVar6.c;
                                    s3bVar6.x[i43] = f51 * f49;
                                    s3bVar6.y[i43] = f52 * f49;
                                    i3 = i41 + 1;
                                    fArr2[i41] = (Q2 * 0.95f) + f11;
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
                    g02Var.s = am.U1(0.85f, 1.0f, f6) * am.M(5.0f);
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
                    ofFloat.addUpdateListener(new zw1(this, this.a2, am.M(3.0f) + am.M(12.0f), this.C2));
                    ofFloat.addListener(new wx1(this));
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
        hw1 hw1Var = this.E3;
        if (hw1Var != null && ve2.V(hw1Var.e)) {
            m41.b0(hw1Var).f(li7.s1(this.R).n4.r1.f(), new uw1(this, (byte) 14)).j();
        }
    }

    public final void f0() {
        l lVar = this.D2;
        bva bvaVar = this.b2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.D2 = lVar2;
            lVar2.setVisibility(8);
            bvaVar.addView(this.D2, b1f.e(-1, -2, 80));
        }
        if (this.C2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.C2 = recordCircle;
        recordCircle.setVisibility(8);
        bvaVar.addView(this.C2, b1f.e(-1, -2, 80));
    }

    public final void f1() {
        long j;
        float audioLeft;
        float audioRight;
        k(false);
        dwc dwcVar = this.r1;
        if (dwcVar != null) {
            dwcVar.i("destroy", true);
            gwc gwcVar = dwcVar.h;
            if (gwcVar != null) {
                am.E2(gwcVar);
                dwcVar.h = null;
            }
            uvc uvcVar = dwcVar.L;
            if (uvcVar != null) {
                am.E2(uvcVar);
                dwcVar.L = null;
            }
            this.r1 = null;
        }
        if (this.m1) {
            this.m1 = false;
            DictationAsr.e0(this.q1);
        }
        kp3 kp3Var = this.j1;
        if (kp3Var != null) {
            DictationAsr.e0(kp3Var.n0);
            kp3Var.o();
            qq3 qq3Var = kp3Var.F;
            if (qq3Var != null) {
                qq3Var.a();
            }
            wb2 wb2Var = kp3Var.b0;
            if (wb2Var != null) {
                wb2Var.f = null;
            }
            am.E2(kp3Var.s);
            am.E2(kp3Var.w);
            this.j1 = null;
        }
        sd9 sd9Var = this.i1;
        if (sd9Var != null) {
            sd9Var.T = true;
            tnc tncVar = sd9Var.n;
            if (tncVar != null) {
                tncVar.t0(false);
                sd9Var.n.l0();
                sd9Var.n = null;
            }
        }
        if (this.i1 != null && this.Q3 != null) {
            rx6 d0 = rx6.d0(this.R);
            long j2 = this.F3;
            hw1 hw1Var = this.E3;
            if (hw1Var != null && hw1Var.x4) {
                j = hw1Var.c();
            } else {
                j = 0;
            }
            sd9 sd9Var2 = this.i1;
            if (sd9Var2 == null) {
                audioLeft = 0.0f;
            } else {
                audioLeft = sd9Var2.getAudioLeft();
            }
            float f = audioLeft;
            sd9 sd9Var3 = this.i1;
            if (sd9Var3 == null) {
                audioRight = 1.0f;
            } else {
                audioRight = sd9Var3.getAudioRight();
            }
            d0.e2(j2, j, f, audioRight);
        }
        this.N2 = true;
        ru7.f(this.R).n(this, ru7.n2);
        ru7.f(this.R).n(this, ru7.q2);
        ru7.f(this.R).n(this, ru7.r2);
        ru7.f(this.R).n(this, ru7.o2);
        ru7.f(this.R).n(this, ru7.Z5);
        ru7.f(this.R).n(this, ru7.p2);
        ru7.f(this.R).n(this, ru7.m2);
        ru7.f(this.R).n(this, ru7.s);
        ru7.f(this.R).n(this, ru7.t2);
        ru7.f(this.R).n(this, ru7.v2);
        ru7.f(this.R).n(this, ru7.g2);
        ru7.f(this.R).n(this, ru7.B0);
        ru7.f(this.R).n(this, ru7.K);
        ru7.f(this.R).n(this, ru7.p1);
        ru7.f(this.R).n(this, ru7.u2);
        ru7.f(this.R).n(this, ru7.U2);
        ru7.f(this.R).n(this, ru7.b3);
        ru7.f(this.R).n(this, ru7.k5);
        ru7.f(this.R).n(this, ru7.T3);
        ru7.e().n(this, ru7.n4);
        tz1 tz1Var = this.V0;
        if (tz1Var != null) {
            tz1Var.A();
        }
        uw1 uw1Var = this.I0;
        if (uw1Var != null) {
            am.r(uw1Var);
            this.I0 = null;
        }
        PowerManager.WakeLock wakeLock = this.f3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.f3 = null;
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (this.l3 && !this.d1) {
            am.f3(new o9(this.D3, (byte) 1));
        }
        bva bvaVar = this.b2;
        if (bvaVar != null) {
            bvaVar.setDelegate(null);
        }
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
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
            this.n2.addView(this.e1, b1f.c(44.0f, -1));
            this.e1.setOnTouchListener(new r8((byte) 26));
            b6 b6Var2 = this.e1;
            SlideTextView slideTextView = new SlideTextView(getContext());
            this.Z1 = slideTextView;
            b6Var2.addView(slideTextView, b1f.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(0);
            this.d.setPadding(am.M(13.0f), 0, 0, 0);
            this.d.setFocusable(false);
            LinearLayout linearLayout2 = this.d;
            g02 g02Var = new g02(this, getContext());
            this.a2 = g02Var;
            linearLayout2.addView(g02Var, b1f.t(28, 28, 16, 0, 0, 0, 0));
            this.a2.d(k0());
            this.a2.setOnClickListener(new xw1(this, (byte) 0));
            LinearLayout linearLayout3 = this.d;
            l02 l02Var = new l02(this, getContext());
            this.Z0 = l02Var;
            linearLayout3.addView(l02Var, b1f.t(-1, -1, 16, 6, 0, 0, 0));
            this.e1.addView(this.d, b1f.e(-1, -1, 16));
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

    public lw1 getBotWebViewButton() {
        if (this.l0 == null) {
            lw1 lw1Var = new lw1(getContext());
            this.l0 = lw1Var;
            lw1Var.setVisibility(8);
            X();
            this.l0.setBotMenuButton(this.m0);
            this.n2.addView(this.l0, b1f.e(-1, -1, 80));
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
        return ((FrameLayout.LayoutParams) az1Var.getLayoutParams()).bottomMargin - am.M(1.5f);
    }

    @Override
    public Editable getEditText() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return null;
        }
        return az1Var.getText();
    }

    public ca7 getEditingMessageObject() {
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

    public y44 getEmojiView() {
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
        l02 l02Var = this.Z0;
        if (l02Var != null && l02Var.a) {
            return l02Var.d;
        }
        return 0L;
    }

    public ca7 getReplyingMessageObject() {
        return this.I3;
    }

    public int getRestingFieldHeight() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return am.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) az1Var.getLayoutParams();
        int paddingTop = this.F0.getPaddingTop();
        return Math.max(am.M(44.0f), this.F0.getLineHeight() + this.F0.getPaddingBottom() + paddingTop + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        az1 az1Var = this.F0;
        if (az1Var == null) {
            return 0;
        }
        try {
            return az1Var.getSelectionEnd() - this.F0.getSelectionStart();
        } catch (Exception e) {
            lf4.g(e, true);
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

    public pc7 getSendMessageSuggestionParams() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.y5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.k7();
        }
        return 0L;
    }

    public ufa getSenderSelectView() {
        return this.q0;
    }

    public bva getSizeNotifierLayout() {
        return this.b2;
    }

    public float getSlideToCancelProgress() {
        return this.X4;
    }

    public CharSequence getSlowModeTimer() {
        if (this.H0 > 0) {
            return ((kua) this.G0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.getMessagesController().M1(hw1Var.a());
        }
        return li7.s1(this.R).M1(this.F3);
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
        tL_textWithEntities.entities = rx6.d0(djc.t0).Y(charSequenceArr, true, true);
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

    public wdc getTrendingStickersAlert() {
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
            int i = jwb.Ll;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ewb ewbVar = this.K4;
            hxb.x(this, mutate, i, ewbVar, mode);
            hxb.x(this, mutate2, jwb.ag, ewbVar, mode);
            zo2 zo2Var = new zo2(mutate, mutate2);
            ky1 ky1Var = new ky1(this, getContext());
            this.y2 = ky1Var;
            ky1Var.setImageDrawable(zo2Var);
            this.y2.setVisibility(8);
            this.y2.setContentDescription(jh6.M0(2131745504, null));
            this.y2.setScaleType(ImageView.ScaleType.CENTER);
            ky1 ky1Var2 = this.y2;
            int i2 = jwb.i6;
            hxb.R(ky1Var2, jwb.f0(I0(i2), 1, -1), null, hxb.M(i2), ewbVar);
            this.n2.addView(this.y2, 2, b1f.e(44, 44, 85));
            this.y2.setOnClickListener(new xw1(this, (byte) 7));
            this.y2.setTranslationX(0.0f);
        }
    }

    public final void h1() {
        this.Y2 = true;
        dwc dwcVar = this.r1;
        if (dwcVar != null) {
            dwcVar.i("chat paused", true);
        }
        if (k0() && this.u3) {
            o0();
        }
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
        }
        if (this.o3) {
            this.a3 = true;
        }
        mx1 mx1Var = new mx1(this, (byte) 9);
        this.h7 = mx1Var;
        am.g3(mx1Var, 500L);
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
            po poVar = this.z4;
            ly1 ly1Var = this.M4;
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
                    li7.s1(this.R).a4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = viewGroup2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.U2 = i2;
                if (this.m3 <= 0) {
                    f = 200.0f;
                    this.m3 = li7.d1().getInt("kbd_height", am.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.n3;
                if (i5 <= 0) {
                    i5 = li7.d1().getInt("kbd_height_land3", am.M(f));
                    this.n3 = i5;
                }
                Point point = am.q;
                if (point.x <= point.y) {
                    i5 = this.m3;
                }
                hw1 hw1Var = this.E3;
                if (hw1Var != null && hw1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) hw1Var.getParentLayout()).t(false);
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
                if (!am.E) {
                    am.w1(this.F0);
                }
                bva bvaVar = this.b2;
                if (bvaVar != null) {
                    this.p3 = i5;
                    bvaVar.requestLayout();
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
                            am.g3(ly1Var, 50L);
                            poVar.d();
                        }
                        requestLayout();
                    }
                }
                pbd pbdVar = this.H7;
                if (pbdVar != null) {
                    ((tbd) pbdVar).h(i5);
                }
            } else {
                if (this.R0 != null) {
                    N1(false, true);
                }
                this.U2 = -1;
                tz1 tz1Var2 = this.V0;
                if (tz1Var2 != null) {
                    if (i == 2 && !am.D && !am.E) {
                        this.v4 = false;
                        e02 e02Var = this.O3;
                        if (e02Var != null) {
                            e02Var.m(0.0f);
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
                            pbd pbdVar2 = this.H7;
                            tz1 tz1Var3 = this.V0;
                            if (pbdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(tz1Var3.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(tz1Var3, property, tz1Var3.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            poVar.d();
                            this.W0.addListener(new v5(this, nx1Var, (byte) 14));
                        } else {
                            z3 = false;
                            this.x = nx1Var;
                        }
                        am.g3(ly1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    } else {
                        e02 e02Var2 = this.O3;
                        if (e02Var2 != null) {
                            e02Var2.m(0.0f);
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
                    if (i != 2 || am.D || am.E) {
                        if (this.X2 && !this.o3) {
                            if (this.Y0) {
                                this.d4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.W0 = animatorSet3;
                            pbd pbdVar3 = this.H7;
                            qz1 qz1Var4 = this.w2;
                            if (pbdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(qz1Var4.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(qz1Var4, property, qz1Var4.getMeasuredHeight()));
                            }
                            this.W0.setInterpolator(jb.w);
                            this.W0.setDuration(250L);
                            this.W0.addListener(new yz1(this, i, b));
                            poVar.d();
                            am.g3(ly1Var, 50L);
                            requestLayout();
                        } else if (!this.Z3) {
                            this.w2.setVisibility(8);
                        }
                    }
                    this.Y0 = false;
                }
                if (i2 == 1 && this.b3 != null) {
                    li7.s1(this.R).a4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.b3.f1()).apply();
                }
                r2(true);
                pbd pbdVar4 = this.H7;
                if (pbdVar4 != null) {
                    ((tbd) pbdVar4).i(z2);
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
            J();
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(TLRPC.Document document) {
        rx6.d0(this.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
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
            view.b = new zc0((ewb) null);
            view.d = new Paint(1);
            Paint paint = new Paint(1);
            view.e = paint;
            imageReceiver.q0(am.M(28.0f));
            paint.setStrokeWidth(am.M(2.0f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            view.updateColors();
            view.setContentDescription(jh6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
            this.q0 = view;
            view.setOnClickListener(new xw1(this, (byte) 2));
            this.q0.setVisibility(8);
            this.n2.addView(this.q0, b1f.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
        }
    }

    public final void i1() {
        az1 az1Var;
        this.Y2 = false;
        if (li7.e1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                am.g3(new mx1(this, (byte) 3), jArr[i]);
            }
        }
        mx1 mx1Var = this.h7;
        if (mx1Var != null) {
            am.r(mx1Var);
            this.h7 = null;
        }
        if (!J0() || !A()) {
            getVisibility();
            if (this.a3 && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
                this.a3 = false;
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.a1();
                }
                if (this.G2 == 0 && (az1Var = this.F0) != null) {
                    az1Var.requestFocus();
                }
                am.H3(this.F0);
                if (!am.D && !this.o3 && !am.E) {
                    this.Z3 = true;
                    ly1 ly1Var = this.g4;
                    am.r(ly1Var);
                    am.g3(ly1Var, 100L);
                }
            }
        }
    }

    public final void i2() {
        e02 e02Var = this.O3;
        if ((e02Var == null || !e02Var.e()) && fi3.y(this.F3)) {
            TLRPC.Chat M0 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
            m41 b0 = m41.b0(this.E3);
            StringBuilder sb = new StringBuilder();
            if (ve2.p(M0)) {
                sb.append(jh6.M0(2131745257, null));
            }
            if (ve2.u(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745254, null));
            }
            if (ve2.t(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745255, null));
            }
            if (ve2.o(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745258, null));
            }
            if (ve2.l(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745259, null));
            }
            if (ve2.v(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745253, null));
            }
            if (ve2.s(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745256, null));
            }
            if (ve2.m(M0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.M0(2131745260, null));
            }
            b0.G(2131624116, 3, jh6.a0("SendPlainTextRestrictionHint", null, 2131745242, sb.toString())).j();
        }
    }

    public final void j(TLRPC.Document document) {
        a0();
        tz1 tz1Var = this.V0;
        int i = tz1Var.d1;
        rx6.d0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = tz1Var.k1.isEmpty();
        tz1Var.k1 = rx6.d0(i).j0(0, true);
        q44 q44Var = tz1Var.z0;
        if (q44Var != null) {
            q44Var.f();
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
        hw1 hw1Var;
        kp3 kp3Var = this.j1;
        boolean z3 = true;
        if (kp3Var != null && kp3Var.q()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && ((this.s2 || z) && (hw1Var = this.E3) != null && !hw1Var.z() && this.O2 == null)) {
            li7.s1(this.R);
            boolean z4 = o21.a;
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
        ViewPropertyAnimator interpolator = scaleX.scaleY(f3).setInterpolator(r63.h);
        if (!z2 && !this.v6) {
            j = 420;
        } else {
            j = 150;
        }
        interpolator.setDuration(j).withEndAction(new dx1(this, z3, (byte) 2)).start();
    }

    public final void k(boolean z) {
        hw1 hw1Var;
        if (this.z6 >= 0) {
            ConnectionsManager.getInstance(this.R).cancelRequest(this.z6, true);
            this.z6 = -1;
        }
        ly1 ly1Var = this.C6;
        if (ly1Var != null) {
            am.r(ly1Var);
            this.C6 = null;
        }
        this.A6 = false;
        nc ncVar = this.x6;
        if (ncVar != null) {
            ncVar.e(false);
        }
        m();
        if (z && (hw1Var = this.E3) != null) {
            m41.b0(hw1Var).Q(2131624012, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
            e02Var.O1(height);
        }
        if (this.v2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + am.M(72.0f);
            boolean z = this.W3;
            on0 on0Var = this.K7;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.W3 = false;
                    if (this.V3) {
                        on0Var.a(false, false);
                    }
                }
            } else if (!z) {
                this.W3 = true;
                if (this.V3) {
                    on0Var.a(true, false);
                }
            }
        }
    }

    public final boolean k2() {
        ImageView imageView;
        if (this.O != null || (imageView = this.l2) == null || imageView.getVisibility() != 0 || li7.e1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        xl5 xl5Var = new xl5(getContext(), 3);
        this.O = xl5Var;
        xl5Var.r(13.0f);
        setHintGlass(this.O);
        this.O.q(true);
        this.O.u(jh6.a0(null, null, 2131743994, zr4.i(this.R, this.F3)));
        this.O.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        this.O.p(1.0f, -((getWidth() - am.M(12.0f)) - ((this.l2.getMeasuredWidth() / 2.0f) + (this.l2.getX() + (this.e2.getX() + this.n2.getX())))));
        addView(this.O, b1f.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        xl5 xl5Var2 = this.O;
        xl5Var2.r0 = new mx1(this, (byte) 2);
        xl5Var2.d = 8000L;
        xl5Var2.w();
        li7.e1().edit().putInt("channelsuggesthint2", li7.e1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final long l() {
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            return hw1Var.a();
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
        li7.e1().edit().putInt("aihintshown", 3).apply();
        li7.s1(this.R).Q1().b();
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            j = hw1Var.a();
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
            zx1 zx1Var = this.f1;
            if ((zx1Var == null || zx1Var.getVisibility() != 0) && !this.w3 && this.K3 == null && (this.c3 == null || this.O2 != null)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && z && z3 && !this.o3 && !T0()) {
                n1();
                mx1 mx1Var = this.W;
                if (mx1Var != null) {
                    am.r(mx1Var);
                }
                mx1 mx1Var2 = new mx1(this, (byte) 18);
                this.W = mx1Var2;
                am.g3(mx1Var2, 200L);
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
        zx1 zx1Var2 = this.f1;
        if ((zx1Var2 == null || zx1Var2.getVisibility() != 0) && !this.w3 && this.K3 == null && this.I3 == null) {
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

    public final void m1(CharSequence charSequence, xkc xkcVar) {
        long j;
        boolean z;
        if (this.F0 == null) {
            return;
        }
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            j = hw1Var.a();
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
        b1Var.a2 = new tx1(this, xkcVar, (byte) 0);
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
        ofFloat2.setInterpolator(r63.h);
        ofFloat2.setDuration(250L);
        boolean z = uma.a;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.Z1, "cancelToProgress", 1.0f));
        animatorSet.start();
        O2();
    }

    public final ValueAnimator n(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2.a, f);
        ofFloat.addUpdateListener(new yw1(this, (byte) 6));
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
            am.g3(new mx1(this, (byte) 17), 120L);
        } catch (Throwable th) {
            this.D1 = false;
            throw th;
        }
    }

    public void n1() {
        if ((!J0() || !A()) && !org.telegram.ui.ActionBar.e.hasSheets(this.E3)) {
            e02 e02Var = this.O3;
            if (e02Var != null) {
                e02Var.a1();
            }
            az1 az1Var = this.F0;
            if (az1Var != null && !am.H3(az1Var)) {
                this.F0.clearFocus();
                this.F0.requestFocus();
            }
        }
    }

    public final boolean n2() {
        TLRPC.EncryptedChat encryptedChat;
        hw1 hw1Var = this.E3;
        if (hw1Var != null) {
            encryptedChat = hw1Var.h;
        } else {
            encryptedChat = null;
        }
        if (encryptedChat != null && am.Y0(encryptedChat.layer) < 101) {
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof i02) && SystemClock.uptimeMillis() > this.H1) {
            i02 i02Var = (i02) getSendButtonInternal();
            i02Var.q0.e(true, 0.0f);
            i02Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i = ChatActivityEnterView.W7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(am.U1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(am.U1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(am.U1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void o0() {
        az1 az1Var;
        j0();
        kp3 kp3Var = this.j1;
        boolean z = true;
        if (kp3Var != null && kp3Var.p0 && kp3Var.r == 1) {
            kp3Var.w();
        }
        az1 az1Var2 = this.F0;
        if (az1Var2 != null && az1Var2.length() > 0) {
            yx1 yx1Var = this.N4;
            yx1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = yx1Var.b;
            float f = 1.0f;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.v2();
            if (this.B0) {
                f = 0.5f;
            }
            yx1 yx1Var2 = this.P4;
            yx1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = yx1Var2.b;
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
            by1 by1Var = this.R0;
            if (by1Var != null) {
                by1Var.invalidate();
            }
        } catch (Throwable th) {
            this.W6 = false;
            throw th;
        }
    }

    public final void o1() {
        int i;
        if (!J0() || !A()) {
            hw1 hw1Var = this.E3;
            if (!org.telegram.ui.ActionBar.e.hasSheets(hw1Var)) {
                if (!am.D && !am.E && ((hw1Var == null || !hw1Var.isInBubbleMode()) && !this.Y2)) {
                    i = 2;
                } else {
                    i = 0;
                }
                h2(i, 0, true, true);
                e02 e02Var = this.O3;
                if (e02Var != null) {
                    e02Var.a1();
                }
                az1 az1Var = this.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                }
                am.H3(this.F0);
                if (this.Y2) {
                    this.a3 = true;
                } else if (!am.D && !this.o3 && !am.E) {
                    if (hw1Var == null || !hw1Var.isInBubbleMode()) {
                        this.Z3 = true;
                        tz1 tz1Var = this.V0;
                        if (tz1Var != null) {
                            tz1Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
                        }
                        ly1 ly1Var = this.g4;
                        am.r(ly1Var);
                        am.g3(ly1Var, 100L);
                    }
                }
            }
        }
    }

    public final void o2() {
        boolean z;
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            if (pc.b(this.R, l()) != null) {
                z = true;
            } else {
                z = false;
            }
            nc ncVar = this.x6;
            if (ncVar == null) {
                if (z) {
                    ncVar = new nc(jy1Var);
                    this.x6 = ncVar;
                    jy1Var.h0 = ncVar;
                    jy1Var.j0 = this;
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
        qy1 qy1Var = this.r0;
        if (qy1Var != null) {
            qy1Var.e = false;
            qy1Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = am.Y(this, motionEvent.getX(), motionEvent.getY())) != this.M && Y != this.N) {
            L0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yy1 yy1Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.x7 != -1 && (yy1Var = this.n0) != null) {
            pa6 pa6Var = (pa6) yy1Var.c.getLayoutManager();
            if (pa6Var != null) {
                pa6Var.g1(this.x7, this.y7);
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
        zx1 zx1Var = this.o2;
        int measuredHeight = zx1Var.getMeasuredHeight();
        nq0 nq0Var = this.m0;
        ImageView imageView2 = this.S0;
        by1 by1Var = this.R0;
        if (nq0Var != null && nq0Var.getTag() != null) {
            this.m0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) by1Var.getLayoutParams();
            int M = am.M(10.0f);
            nq0 nq0Var2 = this.m0;
            if (nq0Var2 == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = nq0Var2.getMeasuredWidth();
            }
            marginLayoutParams.leftMargin = M + measuredWidth;
            if (imageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
                int M2 = am.M(10.0f);
                nq0 nq0Var3 = this.m0;
                if (nq0Var3 == null) {
                    measuredWidth4 = 0;
                } else {
                    measuredWidth4 = nq0Var3.getMeasuredWidth();
                }
                marginLayoutParams2.leftMargin = M2 + measuredWidth4;
            }
            az1 az1Var = this.F0;
            if (az1Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) az1Var.getLayoutParams();
                int M3 = am.M(57.0f);
                nq0 nq0Var4 = this.m0;
                if (nq0Var4 == null) {
                    measuredWidth3 = 0;
                } else {
                    measuredWidth3 = nq0Var4.getMeasuredWidth();
                }
                marginLayoutParams3.leftMargin = M3 + measuredWidth3;
            }
            mr9 mr9Var = this.r2;
            if (mr9Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) mr9Var.getLayoutParams();
                int M4 = am.M(57.0f);
                nq0 nq0Var5 = this.m0;
                if (nq0Var5 == null) {
                    measuredWidth2 = 0;
                } else {
                    measuredWidth2 = nq0Var5.getMeasuredWidth();
                }
                marginLayoutParams4.leftMargin = M4 + measuredWidth2;
            }
        } else {
            ufa ufaVar = this.q0;
            if (ufaVar != null && ufaVar.getVisibility() == 0) {
                int i3 = this.q0.getLayoutParams().width;
                this.q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.q0.getLayoutParams().height, 1073741824));
                ((ViewGroup.MarginLayoutParams) by1Var.getLayoutParams()).leftMargin = am.M(7.0f) + i3;
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = am.M(7.0f) + i3;
                }
                az1 az1Var2 = this.F0;
                if (az1Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var2.getLayoutParams()).leftMargin = am.M(54.0f) + i3;
                }
                mr9 mr9Var2 = this.r2;
                if (mr9Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) mr9Var2.getLayoutParams()).leftMargin = am.M(54.0f) + i3;
                }
            } else {
                ((ViewGroup.MarginLayoutParams) by1Var.getLayoutParams()).leftMargin = am.M(3.0f);
                if (imageView2 != null) {
                    ((ViewGroup.MarginLayoutParams) imageView2.getLayoutParams()).leftMargin = am.M(3.0f);
                }
                az1 az1Var3 = this.F0;
                if (az1Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) az1Var3.getLayoutParams()).leftMargin = am.M(50.0f);
                }
                mr9 mr9Var3 = this.r2;
                if (mr9Var3 != null) {
                    ((ViewGroup.MarginLayoutParams) mr9Var3.getLayoutParams()).leftMargin = am.M(50.0f);
                }
            }
        }
        s2();
        super.onMeasure(i, i2);
        lw1 lw1Var = this.l0;
        if (lw1Var != null) {
            nq0 nq0Var6 = this.m0;
            if (nq0Var6 != null) {
                lw1Var.setMeasuredButtonWidth(nq0Var6.getMeasuredWidth());
            }
            this.l0.getLayoutParams().height = getMeasuredHeight() - am.M(2.0f);
            measureChild(this.l0, i, i2);
        }
        S();
        T();
        if (measuredHeight > 0 && zx1Var.getMeasuredHeight() != measuredHeight) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (i4 == 0) {
                    imageView = this.i2;
                } else {
                    imageView = this.j2;
                }
                imageView.setTranslationY((imageView.getTranslationY() + zx1Var.getMeasuredHeight()) - measuredHeight);
                imageView.animate().translationY(0.0f).setInterpolator(r63.h).setDuration(420L).start();
            }
            xl5 xl5Var = this.N;
            if (xl5Var != null) {
                xl5Var.setTranslationY((xl5Var.getTranslationY() + zx1Var.getMeasuredHeight()) - measuredHeight);
                zr8.t(this.N.animate().translationY(0.0f), r63.h, 420L);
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
        zoc zocVar = this.g1;
        if (zocVar != null) {
            ArrayList arrayList = zocVar.w;
            if (zocVar.O.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            arrayList.clear();
            woc wocVar = zocVar.x;
            if (wocVar != null) {
                wocVar.cancel(true);
                zocVar.x = null;
            }
            zocVar.invalidate();
        }
    }

    public final void p() {
        float min;
        float i;
        ca9 ca9Var;
        ca9 ca9Var2;
        ca9 ca9Var3 = this.h1;
        if (ca9Var3 != null && ca9Var3.getAnimatedDrawable() == this.D5) {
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
                float M = am.M(12.0f);
                this.h1.setPivotX(ca9Var.getWidth() / 2.0f);
                this.h1.setPivotY((ca9Var2.getHeight() / 2.0f) + M);
                this.h1.setRotation(f4);
                if (this.i1 != null) {
                    double radians = Math.toRadians(f4);
                    float M2 = M + am.M(3.0f);
                    sd9 sd9Var = this.i1;
                    float sin = ((float) Math.sin(radians)) * M2;
                    float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                    s3b s3bVar = sd9Var.I0;
                    s3bVar.S = sin;
                    s3bVar.T = cos;
                    sd9Var.invalidate();
                }
            }
        }
    }

    public final void p0() {
        boolean z;
        if (this.k1 && !this.N2 && !this.u3) {
            kp3 kp3Var = this.j1;
            if (kp3Var == null || !kp3Var.q()) {
                if (this.A0 && !this.S7 && sre.a(getContext())) {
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
        dy1 dy1Var = this.g2;
        if (dy1Var == null) {
            return;
        }
        float f2 = this.E + this.y + this.B7;
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            f = jy1Var.getAlpha() * (-j10.d(56.0f, jy1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        dy1Var.setTranslationX(f2 + f);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        zx1 zx1Var;
        float f3 = 0.0f;
        if (i == 0) {
            mwc mwcVar = this.S1;
            if (mwcVar != null) {
                mwcVar.setVisibleHeight(f);
            }
            if (this.D2 != null) {
                if (this.J1 && this.a6 && (zx1Var = this.f1) != null && zx1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - am.M(44.0f));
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
                eca ecaVar = this.J0;
                ecaVar.setAlpha(f);
                ecaVar.setScaleX(am.U1(0.5f, 1.0f, f));
                ecaVar.setScaleY(am.U1(0.5f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 4;
                }
                ecaVar.setVisibility(i2);
            } else if (i == 3) {
                float U1 = am.U1(1.0f, 0.79f, f);
                zx1 zx1Var2 = this.p2;
                zx1Var2.setScaleX(U1);
                zx1Var2.setScaleY(am.U1(1.0f, 0.79f, f));
                float U12 = am.U1(0.79f, 1.0f, f);
                ImageView imageView = this.q2;
                imageView.setScaleX(U12);
                imageView.setScaleY(am.U1(0.79f, 1.0f, f));
                if (f <= 0.0f) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                imageView.setAlpha(f);
                jy1 jy1Var = this.K0;
                if (jy1Var != null) {
                    jy1Var.setSameWidthFactor(f);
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
        ofFloat.addUpdateListener(new yw1(this, (byte) 8));
        this.U6.setDuration(220L);
        this.U6.setInterpolator(r63.g);
        this.U6.start();
    }

    public final void q1(CharSequence charSequence, CharSequence charSequence2, String str) {
        hw1 hw1Var;
        if (this.F0 != null && (hw1Var = this.E3) != null) {
            li7.s1(this.R);
            boolean z = o21.a;
            ko9 ko9Var = new ko9(str);
            ko9Var.h = charSequence;
            ko9Var.n = charSequence2;
            ko9Var.setResourceProvider(this.K4);
            ko9Var.K = hw1Var;
            ko9Var.s = hw1Var.U;
            ko9Var.w = hw1Var.a0;
            ko9Var.M = new uw1(this, (byte) 18);
            ko9Var.L = new uw1(this, (byte) 19);
            hw1Var.presentFragment(ko9Var);
        }
    }

    public final void q2() {
        float f;
        int i;
        p2();
        xwb xwbVar = this.e2;
        if (xwbVar != null) {
            xwbVar.setTranslationX(this.E + this.y + this.B7);
            if (SystemClock.uptimeMillis() < this.A7) {
                f = 0.0f;
            } else {
                f = this.F * this.G;
            }
            xwbVar.setAlpha(f);
            if (xwbVar.getAlpha() > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            xwbVar.setVisibility(i);
            dy1 dy1Var = this.g2;
            if (dy1Var != null && this.k6) {
                dy1Var.setAlpha(this.k2 * this.G);
            }
        }
        ky1 ky1Var = this.y2;
        if (ky1Var != null) {
            ky1Var.setTranslationX(ky1Var.a);
        }
    }

    public final boolean r0() {
        kp3 kp3Var;
        az1 az1Var;
        if (!this.b7) {
            if (this.l1 && (kp3Var = this.j1) != null && kp3Var.r() && !this.u3) {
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
        uw1 uw1Var = new uw1(this, (byte) 3);
        if (!a8f.b(this.R, this.F3) && !li7.s1(this.R).V3.contains(Long.valueOf(this.F3))) {
            ck.n(this.E3, li7.s1(this.R).X1(Long.valueOf(this.F3)), new ek1(this, uw1Var, (byte) 25), new uw1(this, (byte) 4));
            return;
        }
        uw1Var.run();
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
        z99 z99Var;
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
                    am.r(ucVar);
                    am.g3(ucVar, 700L);
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = z2;
        this.i1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams.height = am.M(32.0f);
        int i4 = 83;
        if (z2) {
            i = 83;
        } else {
            i = 19;
        }
        layoutParams.gravity = i;
        if (z2) {
            i2 = am.M(6.0f);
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
        layoutParams.leftMargin = am.M(f);
        float f4 = 5.0f;
        if (z2) {
            f2 = 5.0f;
        } else {
            f2 = 4.0f;
        }
        layoutParams.rightMargin = am.M(f2);
        this.i1.setLayoutParams(layoutParams);
        zoc zocVar = this.g1;
        if (zocVar != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zocVar.getLayoutParams();
            if (!z2) {
                f3 = 56.0f;
            }
            layoutParams2.leftMargin = am.M(f3);
            if (!z2) {
                f4 = 8.0f;
            }
            layoutParams2.rightMargin = am.M(f4);
            this.g1.setLayoutParams(layoutParams2);
        }
        ca9 ca9Var = this.h1;
        if (ca9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ca9Var.getLayoutParams();
            if (!z2) {
                i4 = 51;
            }
            layoutParams3.gravity = i4;
            this.h1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.D5 == null) {
                    z99 z99Var2 = new z99(2131623977, am.M(28.0f), am.M(28.0f), false, null);
                    this.D5 = z99Var2;
                    z99Var2.F(true);
                }
                z99Var = this.D5;
            } else {
                z99Var = this.E5;
            }
            if (z99Var != null && this.h1.getAnimatedDrawable() != z99Var) {
                this.h1.setAnimation(z99Var);
                if (z99Var == this.D5) {
                    z3 = false;
                }
                z99Var.p0 = z3;
                C2();
                this.h1.setProgress(0.0f);
            }
        }
        this.f1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
        if (z2) {
            M = -2;
        } else {
            M = am.M(44.0f);
        }
        layoutParams4.height = M;
        this.f1.setLayoutParams(layoutParams4);
        zx1 zx1Var = this.f1;
        if (z2) {
            i3 = am.M(44.0f);
        } else {
            i3 = 0;
        }
        zx1Var.setMinimumHeight(i3);
        if (z2) {
            this.i1.setNewStyleDelegate(new ny1(this));
            if (this.S1 == null) {
                mwc mwcVar = new mwc(getContext(), this.K4, new oy1(this));
                this.S1 = mwcVar;
                this.f1.addView(mwcVar, b1f.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
            }
            b2(false, false);
            U1(z);
            am.r(ucVar);
            am.g3(ucVar, 700L);
            return;
        }
        U1(false);
        this.i1.setNewStyleDelegate(null);
        mwc mwcVar2 = this.S1;
        if (mwcVar2 != null) {
            this.f1.removeView(mwcVar2);
            this.S1 = null;
        }
    }

    public final void s0() {
        float f;
        wb2 F0;
        int[] iArr;
        int[] iArr2;
        if (this.D2 != null) {
            if (k0() && this.u3) {
                RectF rectF = this.G4;
                if (!rectF.isEmpty() && this.D2.getHeight() > 0 && (F0 = F0()) != null) {
                    this.D2.getLocationInWindow(this.Q7);
                    F0.getLocationInWindow(this.R7);
                    f = Math.min(0.0f, (((F0.getInputBubbleTop() + iArr2[1]) - am.M(8.0f)) - am.M(18.0f)) - (rectF.centerY() + (((iArr[1] - this.D2.getTranslationY()) + this.c6) + this.d6)));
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
        pa6 pa6Var;
        int K0;
        View m;
        float f;
        yy1 yy1Var = this.n0;
        if (yy1Var != null) {
            int childCount = yy1Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.n0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            bva bvaVar = this.b2;
            if (i > 0) {
                int measuredHeight = (bvaVar.getMeasuredHeight() - i) - am.M(8.0f);
                if (childCount > 4) {
                    f = 12.0f;
                } else {
                    f = 0.0f;
                }
                d = j10.d(f, measuredHeight, 0);
            } else if (this.o0.c.size() > 4) {
                d = j10.d(162.8f, bvaVar.getMeasuredHeight(), 0);
            } else {
                d = j10.d((Math.max(1, Math.min(4, this.o0.c.size())) * 36) + 8, bvaVar.getMeasuredHeight(), 0);
            }
            if (this.n0.c.getPaddingTop() != d) {
                this.n0.c.setTopGlowOffset(d);
                if (this.x7 == -1 && this.n0.getVisibility() == 0 && this.n0.c.getLayoutManager() != null && (K0 = (pa6Var = (pa6) this.n0.c.getLayoutManager()).K0()) >= 0 && (m = pa6Var.m(K0)) != null) {
                    this.x7 = K0;
                    this.y7 = m.getTop() - this.n0.c.getPaddingTop();
                }
                this.n0.c.setPadding(0, d, 0, am.M(8.0f));
            }
        }
    }

    public void setAdjustPanLayoutHelper(jb jbVar) {
        this.V = jbVar;
    }

    public void setAnimatedTop(int i) {
        this.I2 = i;
    }

    public void setBotInfo(vn6 vn6Var) {
        H1(vn6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.R0.setTranslationX(f);
        if (this.F0 != null) {
            this.H = f;
            z2();
        }
        this.g2.setTranslationX(this.E + this.y + f);
        this.c1.setTranslationX(f);
        dy1 dy1Var = this.m2;
        if (dy1Var != null) {
            dy1Var.setTranslationX(f);
        }
    }

    public void setButtons(ca7 ca7Var) {
        J1(ca7Var, true, true);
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
        j02 j02Var = this.G0;
        if (j02Var != null) {
            if (chatFull != null && chatFull.boosts_unrestrict > 0) {
                z = true;
            } else {
                z = false;
            }
            j02Var.b = z;
            j02Var.invalidate();
        }
        if (ve2.i0(chatFull)) {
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
            this.u2.setOnClickListener(new xw1(this, (byte) 8));
            TextPaint textPaint = null;
            this.u2.setContentDescription(jh6.M0(2131751313, null));
            this.u2.setVisibility(0);
            this.u2.setScaleX(0.1f);
            this.u2.setScaleY(0.1f);
            this.u2.setAlpha(0.0f);
            this.u2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).start();
            this.d0 = li7.s1(this.S.a).t1();
            az1 az1Var = this.F0;
            if (az1Var != null) {
                textPaint = az1Var.getPaint();
            }
            if (textPaint == null) {
                textPaint = new TextPaint();
                textPaint.setTextSize(am.M(18.0f));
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
            xwb xwbVar = this.e2;
            if (xwbVar != null) {
                xwbVar.setVisibility(8);
            }
            dy1 dy1Var = this.g2;
            if (dy1Var != null) {
                this.k2 = 0.0f;
                dy1Var.setAlpha(0.0f);
                dy1Var.setScaleX(0.5f);
                dy1Var.setScaleY(0.5f);
            }
            this.p2.setVisibility(8);
            ky1 ky1Var = this.y2;
            if (ky1Var != null) {
                ky1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.n7 = j;
        jy1 jy1Var = this.K0;
        if (jy1Var != null) {
            jy1Var.setEffect(j);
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
                    uw1 uw1Var = new uw1(this, (byte) 26);
                    this.H2 = uw1Var;
                    am.g3(uw1Var, 600L);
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

    public void setInAppInsetsController(pbd pbdVar) {
        this.H7 = pbdVar;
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
        li7.s1(this.R);
        boolean z = o21.a;
        this.t2 = richMessage;
        D2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.Y1 != z) {
            this.Y1 = z;
            l02 l02Var = this.Z0;
            if (l02Var != null) {
                l02Var.setExternalFrameClock(z);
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

    public void setSideButtonsForAttach(c12 c12Var) {
        xwb xwbVar;
        boolean z;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        c12 c12Var2 = this.I7;
        if (c12Var2 != c12Var) {
            if (c12Var2 != null) {
                c12Var2.e(0, false, true);
            }
            this.I7 = c12Var;
            dy1 dy1Var = this.g2;
            if (dy1Var != null && (xwbVar = this.e2) != null && xwbVar.getVisibility() != 0) {
                if (c12Var != null && R0()) {
                    z = true;
                } else {
                    z = false;
                }
                if (c12Var != null && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (c12Var != null) {
                    if (z && !M2()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c12Var.e(0, z3, true);
                }
                ViewPropertyAnimator viewPropertyAnimator = this.f2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                ViewPropertyAnimator animate = dy1Var.animate();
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
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setInterpolator(r63.h).setDuration(320L);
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
        az1 az1Var = this.F0;
        if (az1Var != null) {
            az1Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(mx6 mx6Var) {
        TL_stories.StoryItem storyItem;
        tca tcaVar;
        boolean z;
        long c2;
        File file;
        File file2;
        String str;
        String str2;
        if (mx6Var != null) {
            boolean z2 = mx6Var.c;
            this.P = z2;
            l lVar = this.D2;
            if (lVar != null) {
                lVar.E.f(1, z2, true);
            }
            e02 e02Var = this.O3;
            if (e02Var != null) {
                storyItem = e02Var.L0();
            } else {
                storyItem = null;
            }
            MediaController y = MediaController.y();
            int i = this.R;
            long j = this.F3;
            ca7 ca7Var = this.I3;
            ca7 threadMessage = getThreadMessage();
            int i2 = this.v3;
            hw1 hw1Var = this.E3;
            if (hw1Var != null) {
                tcaVar = hw1Var.Y6();
            } else {
                tcaVar = null;
            }
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            pc7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (y.y1) {
                mx6 mx6Var2 = y.C1;
                z = true;
                if (mx6Var2 != null && (str2 = mx6Var.a) != null && str2.equals(mx6Var2.a)) {
                    y.C1 = mx6Var;
                    y.f1 = i2;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = tcaVar;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    return;
                }
                b40 b40Var = y.w1;
                if (b40Var != null && b40Var.b() && y.e1 != null && (file2 = y.h1) != null && (str = mx6Var.a) != null && str.equals(file2.getAbsolutePath())) {
                    y.f1 = i2;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = tcaVar;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    ru7.f(y.g1).k(ru7.q2, new Object[0]);
                    ru7.f(y.g1).k(ru7.t2, Integer.valueOf(y.f1), y.e1, y.h1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(mx6Var.d), Float.valueOf(mx6Var.e));
                    return;
                } else if (!y.W()) {
                    return;
                }
            } else {
                z = true;
            }
            if (threadMessage == null) {
                c2 = 0;
            } else {
                c2 = ca7.c2(i, threadMessage.k, false, false);
            }
            if (mx6Var.a == null) {
                file = null;
            } else {
                file = new File(mx6Var.a);
            }
            if (file != null && file.isFile()) {
                File file3 = file;
                long j2 = mx6Var.b;
                if (j2 > 0) {
                    y.y1 = z;
                    y.z1 = false;
                    y.A1 = mx6Var.c;
                    y.C1 = mx6Var;
                    y.y0 = false;
                    y.s1 = (byte) 0;
                    y.g1 = i;
                    y.f1 = i2;
                    y.j1 = j;
                    long j3 = c2;
                    y.k1 = j3;
                    y.l1 = sendMonoForumPeerId;
                    y.m1 = sendMessageSuggestionParams;
                    y.n1 = ca7Var;
                    y.o1 = threadMessage;
                    y.p1 = storyItem;
                    y.q1 = tcaVar;
                    y.i1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    y.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = uma.p();
                    y.e1.user_id = djc.h(i).e();
                    y.e1.mime_type = "audio/ogg";
                    uma.x();
                    y.h1 = file3;
                    Set set = b80.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        b80.a.add(absolutePath);
                    }
                    try {
                        b40 b40Var2 = new b40(org.telegram.messenger.a.b, gf4.A(1), new ft6(y));
                        y.w1 = b40Var2;
                        if (b40Var2.c(mx6Var.b, file3)) {
                            return;
                        }
                        throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                    } catch (Exception e) {
                        lf4.e("AudioRecorderV2 draft restore failed", e);
                        rx6.d0(i).E1(j, j3, null);
                        b40 b40Var3 = y.w1;
                        if (b40Var3 != null) {
                            b40Var3.b.q();
                            b40Var3.h = true;
                            y.w1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            b80.a.remove(absolutePath2);
                        }
                        y.Y();
                        return;
                    }
                }
            }
            lf4.d("voice draft is unusable: path=" + mx6Var.a + ", durationMs=" + mx6Var.b);
            rx6.d0(i).E1(j, c2, null);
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
        this.n = T2(0.12f, 0.6f, f) * f2;
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = am.U1(0.55f, 1.0f, j10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        v2();
        this.R0.setRotation((1.0f - r63.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean t0() {
        if (DictationAsr.M() && this.E3 != null && this.F0 != null) {
            if ((!this.T2 || !this.d1) && this.z0 && !this.l1) {
                if (!vbf.a() || !li7.e1().getBoolean("design_voice_live_field", true)) {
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
        nq0 nq0Var = this.m0;
        if (nq0Var != null) {
            nq0Var.setWebView(J0());
        }
        r2(z);
    }

    public final void u(gfa gfaVar) {
        e02 e02Var = this.O3;
        if (e02Var != null) {
            gfaVar.H = e02Var.L0();
            gfaVar.J = this.O3.I();
        }
    }

    public final boolean u0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, ca7 ca7Var, ca7 ca7Var2, mr1 mr1Var) {
        hw1 hw1Var;
        int i;
        TLRPC.User X1;
        int i2 = 0;
        if (keyboardButtonProto != null && ca7Var2 != null && ((hw1Var = this.E3) == null || hw1Var.g4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) npb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            Boolean bool = null;
            tca tcaVar = null;
            if (tL_inlineButtonTypeCopy != null) {
                am.g(tL_inlineButtonTypeCopy.copy_text);
                m41.b0(hw1Var).i(jh6.a0(null, null, 2131750843, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    gfa b = gfa.b(tL_keyboardButton.text, this.F3, ca7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    if (hw1Var != null) {
                        tcaVar = hw1Var.Y6();
                    }
                    b.K = tcaVar;
                    b.O = this.n7;
                    this.n7 = 0L;
                    this.K0.setEffect(0L);
                    ifa.B(this.R).q0(b);
                    return true;
                }
            }
            Activity activity = this.D3;
            if (tL_inlineButtonTypeUrl != null) {
                if (v11.A(tL_inlineButtonTypeUrl.url)) {
                    v11.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, mr1Var);
                    return true;
                }
                ck.o0(this.E3, tL_inlineButtonTypeUrl.url, false, true, true, false, mr1Var, null, this.K4);
                return true;
            } else if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                hw1Var.Ub(2, ca7Var2);
                return true;
            } else if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) npb.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
                if ((tL_buttonTypeRequestPoll.flags & 1) != 0) {
                    bool = Boolean.valueOf(tL_buttonTypeRequestPoll.quiz);
                }
                hw1Var.na();
                o51 o51Var = hw1Var.Y1;
                if (o51Var != null) {
                    o51Var.b2 = false;
                    o51Var.B2.setVisibility(8);
                    o51Var.f1(false, bool);
                    return false;
                }
            } else if (npb.b(keyboardButtonProto)) {
                TLRPC.Message message = ca7Var2.k;
                long j = message.via_bot_id;
                if (j == 0) {
                    j = message.from_id.user_id;
                }
                long j2 = j;
                rz1 rz1Var = new rz1(this, ca7Var2, j2, keyboardButtonProto, ca7Var, li7.s1(this.R).X1(Long.valueOf(j)));
                if (!a8f.b(this.R, j2) && !li7.s1(this.R).V3.contains(Long.valueOf(j2))) {
                    ck.n(hw1Var, li7.s1(this.R).X1(Long.valueOf(this.F3)), new sg2(this, rz1Var, j2, (byte) 16), null);
                    return true;
                }
                rz1Var.run();
                return true;
            } else if (npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                String M0 = jh6.M0(2131745073, "ShareYouLocationTitle");
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745075, "ShareYouLocationInfo");
                alertDialog$Builder.j(jh6.M0(2131747489, "OK"), new bf(this, ca7Var2, keyboardButtonProto, (byte) 17));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                hw1Var.showDialog(ceVar);
                return true;
            } else if (!npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!hw1Var.Va(tL_inlineButtonTypeSwitchInline)) {
                        if (tL_inlineButtonTypeSwitchInline.same_peer) {
                            TLRPC.Message message2 = ca7Var2.k;
                            long j3 = message2.from_id.user_id;
                            long j4 = message2.via_bot_id;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            TLRPC.User X12 = li7.s1(this.S.a).X1(Long.valueOf(j3));
                            if (X12 != null) {
                                setFieldText("@" + rjc.p(X12) + " " + tL_inlineButtonTypeSwitchInline.query);
                                return true;
                            }
                        } else {
                            Bundle j5 = ah4.j(1, "onlySelect", "dialogsType", true);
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
                            am3 am3Var = new am3(j5);
                            am3Var.E2 = new bf(this, ca7Var2, tL_inlineButtonTypeSwitchInline, (byte) 18);
                            hw1Var.presentFragment(am3Var);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (li7.s1(this.R).X1(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        hw1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType != null && ca7Var2.k != null) {
                        if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                            if (getParentFragment() != null) {
                                X1 = getParentFragment().i();
                            } else {
                                X1 = li7.s1(this.R).X1(Long.valueOf(this.F3));
                            }
                            TLRPC.User user = X1;
                            if (user != null) {
                                y23.e(getContext(), this.R, user, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new tv0(this, ca7Var2, tL_buttonTypeRequestPeer, user), this.K4, null);
                                return false;
                            }
                        } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            Boolean bool2 = tL_requestPeerTypeUser.bot;
                            Boolean bool3 = tL_requestPeerTypeUser.premium;
                            ww1 ww1Var = new ww1(this, ca7Var2, tL_buttonTypeRequestPeer);
                            co7 co7Var = co7.l2;
                            org.telegram.ui.ActionBar.e Q = LaunchActivity.Q();
                            if (Q == null || co7.l2 != null) {
                                return false;
                            }
                            co7 co7Var2 = new co7(Q, i, bool2, bool3, ww1Var);
                            co7Var2.show();
                            co7.l2 = co7Var2;
                            return false;
                        } else {
                            Bundle j6 = ah4.j(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = ca7Var2.k;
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
                                lf4.g(e, true);
                            }
                            am3 am3Var2 = new am3(j6);
                            am3Var2.E2 = new ww1(this, ca7Var2, tL_buttonTypeRequestPeer);
                            hw1Var.presentFragment(am3Var2);
                            return false;
                        }
                    } else {
                        lf4.d("button.peer_type is null");
                    }
                }
                return true;
            } else {
                ifa.B(this.R).m0(true, ca7Var2, keyboardButtonProto, null, null, hw1Var);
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
        ewb ewbVar = this.K4;
        try {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                hxb.l(az1Var, 34, jwb.Me, ewbVar);
                hxb.v(this.F0, jwb.Ne, ewbVar);
                hxb.y(this.F0, jwb.mg, ewbVar);
            }
            Paint paint = this.F2;
            if (paint != null) {
                paint.setColor(I0(jwb.Sf));
            }
            j02 j02Var = this.G0;
            if (j02Var != null) {
                ((kua) j02Var.c).setTextColor(I0(jwb.Ll));
                j02Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.u4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(I0(jwb.Ll));
                animatedArrowDrawable.invalidateSelf();
            }
            jy1 jy1Var = this.K0;
            if (jy1Var != null && this.L0 != 0 && jy1Var.getBackground() != null) {
                if (this.H0 == Integer.MAX_VALUE && !Y0()) {
                    i2 = jwb.Ll;
                } else {
                    i2 = jwb.Pe;
                }
                int I0 = I0(i2);
                if (I0 != this.L0) {
                    this.L0 = I0;
                    jwb.H1(jy1Var.getBackground(), Color.argb(24, Color.red(I0), Color.green(I0), Color.blue(I0)), true);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        L();
        kp3 kp3Var = this.j1;
        if (kp3Var != null) {
            kp3Var.P();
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
        l02 l02Var = this.Z0;
        if (l02Var != null && (textPaint = l02Var.G) != null) {
            textPaint.setColor(l02Var.J.I0(jwb.G6));
        }
        zoc zocVar = this.g1;
        if (zocVar != null) {
            zocVar.e.setColor(jwb.x0(null, jwb.a7, false));
            zocVar.M = 0;
            xoc xocVar = zocVar.Q;
            if (xocVar != null) {
                xocVar.b();
            }
        }
        NumberTextView numberTextView = this.c0;
        if (numberTextView != null && this.F0 != null) {
            if (this.e0 - this.d0 < 0) {
                numberTextView.setTextColor(I0(jwb.p7));
            } else {
                numberTextView.setTextColor(I0(jwb.y6));
            }
        }
        I0(jwb.Tf);
        yy1 yy1Var = this.n0;
        if (yy1Var != null) {
            yy1Var.d.setColor(jwb.x0(null, jwb.xj, false));
            rm0 rm0Var = yy1Var.r;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            yy1Var.invalidate();
        }
        qz1 qz1Var = this.w2;
        if (qz1Var != null) {
            qz1Var.d();
        }
        if (this.b1) {
            i = I0(jwb.Ll);
        } else {
            i = -1;
        }
        hy1 hy1Var = this.c1;
        if (hy1Var != null && (!this.t7 || i != this.r7)) {
            this.t7 = true;
            this.r7 = i;
            hy1Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int I02 = I0(jwb.i6);
        if (!this.u7 || I02 != this.s7) {
            this.u7 = true;
            this.s7 = I02;
            by1 by1Var = this.R0;
            if (by1Var != null) {
                by1Var.setBackground(jwb.f0(I02, 1, -1));
            }
            ImageView imageView = this.S0;
            if (imageView != null) {
                int M = am.M(1.0f);
                int M2 = am.M(3.0f);
                imageView.setBackground(jwb.W(am.M(19.0f), I02, M, M2, M, M2));
            }
        }
    }

    public final void v(float f) {
        sd9 sd9Var;
        int i;
        this.U1 = f;
        sd9 sd9Var2 = this.i1;
        int i2 = 0;
        if (sd9Var2 != null) {
            sd9Var2.setNewContentAlpha(1.0f);
            this.i1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float U1 = am.U1(1.0f, 0.94f, f);
            this.i1.setPivotX(am.M(17.0f));
            this.i1.setPivotY(sd9Var.getHeight() / 2.0f);
            this.i1.setScaleX(U1);
            this.i1.setScaleY(U1);
            this.i1.setTranslationX((-am.M(20.0f)) * f);
            sd9 sd9Var3 = this.i1;
            if (f >= 1.0f) {
                i = 4;
            } else {
                i = 0;
            }
            sd9Var3.setVisibility(i);
        }
        mwc mwcVar = this.S1;
        if (mwcVar != null) {
            mwcVar.setModeProgress(f);
            mwc mwcVar2 = this.S1;
            if (f <= 0.0f) {
                i2 = 8;
            }
            mwcVar2.setVisibility(i2);
        }
    }

    public final void v0() {
        CharSequence textToUse;
        ga7 ga7Var;
        pc7 b;
        TLRPC.Chat chat;
        int i;
        pc7 b2;
        ca7 ca7Var = this.O2;
        if (ca7Var != null) {
            boolean r5 = ca7Var.r5();
            hw1 hw1Var = this.E3;
            if (r5 && !ve2.z(this.R, 24, ca7.B0(this.O2.k))) {
                if (hw1Var == null || (b2 = hw1Var.y5) == null) {
                    b2 = pc7.b(this.O2.k.suggested_post);
                }
                if (!o5b.R(this.R, b2.a)) {
                    if (hw1Var != null) {
                        hw1Var.yc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.d0 - this.e0 < 0) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    am.D3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (!li7.s1(this.R).N3() && li7.s1(this.R).n4.r1.f() > this.e0) {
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
                    am.g3(new uw1(this, (byte) 0), 200L);
                }
            }
            az1 az1Var = this.F0;
            if (az1Var == null) {
                textToUse = "";
            } else {
                textToUse = az1Var.getTextToUse();
            }
            ca7 ca7Var2 = this.O2;
            if (ca7Var2 == null || ca7Var2.D != 19) {
                textToUse = am.p1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.O2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    am.D3(-3.0f, this.F0, null);
                    gy0.APP_ERROR.a();
                    return;
                }
            }
            ArrayList Y = rx6.d0(this.R).Y(charSequenceArr, n2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.O2.v) || ((Y != null && !Y.isEmpty()) || !this.O2.k.entities.isEmpty() || (this.O2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                ca7 ca7Var3 = this.O2;
                ca7Var3.y1 = charSequenceArr[0];
                ca7Var3.z1 = Y;
                ca7Var3.A1 = this.N3;
                if (hw1Var != null && (chat = hw1Var.e) != null && (((i = ca7Var3.D) == 0 || i == 19) && !ve2.m(chat))) {
                    ca7 ca7Var4 = this.O2;
                    ca7Var4.A1 = false;
                    TLRPC.Message message = ca7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (hw1Var != null && (ga7Var = hw1Var.x5) != null) {
                    if (hw1Var.Y5 instanceof TLRPC.TL_webPagePending) {
                        ca7 ca7Var5 = this.O2;
                        ca7Var5.A1 = false;
                        int i2 = ca7Var5.D;
                        if (i2 == 0 || i2 == 19) {
                            ca7Var5.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.O2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = ga7Var.v;
                        ca7 ca7Var6 = this.O2;
                        if (webPage != null) {
                            ca7Var6.A1 = false;
                            TLRPC.Message message2 = ca7Var6.k;
                            message2.flags |= 512;
                            message2.media = new TLRPC.TL_messageMediaWebPage();
                            this.O2.k.media.webpage = hw1Var.x5.v;
                        } else {
                            ca7Var6.A1 = false;
                            int i3 = ca7Var6.D;
                            if (i3 == 0 || i3 == 19) {
                                TLRPC.Message message3 = ca7Var6.k;
                                message3.flags |= 512;
                                message3.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message4 = this.O2.k;
                    ga7 ga7Var2 = hw1Var.x5;
                    message4.invert_media = ga7Var2.r;
                    if (ga7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message4.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = ga7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                } else {
                    ca7 ca7Var7 = this.O2;
                    ca7Var7.A1 = false;
                    int i4 = ca7Var7.D;
                    if (i4 == 0 || i4 == 19) {
                        TLRPC.Message message5 = ca7Var7.k;
                        message5.flags |= 512;
                        message5.media = new TLRPC.TL_messageMediaEmpty();
                    }
                }
                if (this.O2.r5()) {
                    gfa a = gfa.a(ca7.B0(this.O2.k), this.O2.y1.toString());
                    if (hw1Var == null || (b = hw1Var.y5) == null) {
                        b = pc7.b(this.O2.k.suggested_post);
                    }
                    a.T = b;
                    a.R = fi3.n(this.O2.k.saved_peer_id);
                    a.G = this.O2.u2();
                    ca7 ca7Var8 = this.O2;
                    a.r = ca7Var8;
                    a.D = ca7Var8;
                    boolean z2 = ca7Var8.F0() instanceof TLRPC.TL_document;
                    ca7 ca7Var9 = this.O2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) ca7Var9.F0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = ca7Var9.k.media;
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
                    ifa.B(this.R).q0(a);
                } else {
                    ifa B = ifa.B(this.R);
                    ca7 ca7Var10 = this.O2;
                    B.s(ca7Var10, null, null, null, null, null, null, null, false, ca7Var10.u2(), null);
                }
            }
            M1(null, null, false);
        }
    }

    public final void v1(xl5 xl5Var) {
        Editable editable;
        int[] iArr;
        float f;
        jy1 jy1Var = this.K0;
        if (jy1Var != null && getWidth() != 0) {
            az1 az1Var = this.F0;
            if (az1Var != null) {
                editable = az1Var.getText();
            } else {
                editable = null;
            }
            if (editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                getLocationInWindow(this.H6);
                boolean z = jy1Var.getParent() instanceof View;
                int[] iArr2 = this.I6;
                if (z) {
                    ((View) jy1Var.getParent()).getLocationInWindow(iArr2);
                    iArr2[0] = jy1Var.getLeft() + iArr2[0];
                    iArr2[1] = jy1Var.getTop() + iArr2[1];
                } else {
                    jy1Var.getLocationInWindow(iArr2);
                }
                float width = jy1Var.getWidth() / 2.0f;
                RectF rectF = this.J6;
                jy1Var.d(rectF);
                if (rectF.width() > 0.0f) {
                    float f2 = rectF.top;
                    float centerX = rectF.centerX();
                    f = f2;
                    width = centerX;
                } else {
                    f = 0.0f;
                }
                RectF rectF2 = jy1Var.y0;
                if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
                    width = rectF2.centerX();
                }
                float f3 = (iArr2[0] - iArr[0]) + width;
                float M = ((iArr2[1] - iArr[1]) + f) - am.M(5.0f);
                int max = Math.max(0, Math.min(am.M(8.0f), (int) Math.floor((getWidth() - f3) - am.M(28.0f))));
                if (xl5Var.getPaddingRight() != max) {
                    xl5Var.setPadding(am.M(8.0f), 0, max, 0);
                }
                xl5Var.p(1.0f, -((getWidth() - max) - f3));
                float M2 = M - am.M(200.0f);
                if (Math.abs(xl5Var.getTranslationY() - M2) > 0.5f) {
                    xl5Var.setTranslationY(M2);
                }
            } else if (xl5Var.W) {
                xl5Var.f(true);
            }
        }
    }

    public final void v2() {
        float f;
        float f2 = (1.0f - this.A1) * this.y1;
        if (f2 > 0.0f) {
            f = am.U1(1.0f, 0.6f, f2);
        } else {
            f = 1.0f;
        }
        by1 by1Var = this.R0;
        by1Var.setScaleX(this.r * this.h * f);
        by1Var.setScaleY(this.r * this.h * f);
        by1Var.setAlpha((1.0f - f2) * this.s * this.n);
    }

    public boolean w() {
        return false;
    }

    public final void w0(Canvas canvas, boolean z) {
        if (!this.i6) {
            return;
        }
        int A = (int) ah4.A(1.0f, this.m6, jwb.i3.getIntrinsicHeight(), this.I2);
        View view = this.v2;
        if (view != null && view.getVisibility() == 0) {
            A = (int) (((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + A);
        }
        int intrinsicHeight = jwb.i3.getIntrinsicHeight() + A;
        if (z) {
            jwb.i3.setAlpha((int) (this.m6 * 255.0f));
            jwb.i3.setBounds(0, A, getMeasuredWidth(), intrinsicHeight);
            jwb.i3.draw(canvas);
        }
        int I0 = I0(jwb.Je);
        Paint paint = this.l6;
        paint.setColor(I0);
        canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
    }

    public final void w1() {
        boolean z;
        xwb xwbVar = this.e2;
        if (xwbVar != null) {
            if (this.F >= 0.05f && xwbVar.getVisibility() == 0 && xwbVar.getAlpha() >= 0.05f) {
                z = false;
            } else {
                z = true;
            }
            if (z && this.F >= 0.05f) {
                this.F = 0.0f;
                q2();
            }
            if (z && this.y > am.M(8.0f)) {
                this.y = am.M(8.0f);
                q2();
            }
            if (z) {
                xwbVar.setPivotX(xwbVar.getWidth());
                xwbVar.setPivotY(xwbVar.getHeight() / 2.0f);
                xwbVar.setScaleX(0.88f);
                xwbVar.setScaleY(0.88f);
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
        ca7 ca7Var;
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
                zv3 zv3Var = az1Var2.v0;
                if (zv3Var != null) {
                    if (!jh6.a0 && z) {
                        z6 = true;
                    }
                    zv3Var.t(str3, z6, true);
                }
            } else if (!this.A0 && !S0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(jh6.M0(2131746879, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new wo2(2131232253, 0), 1, 2, 0);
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
                hw1 hw1Var = this.E3;
                if (hw1Var != null && hw1Var.g4 == 8 && hw1Var.i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (hw1Var != null) {
                    j = hw1Var.getMessagesController().M1(hw1Var.a());
                } else {
                    j = 0;
                }
                if (j > 0) {
                    j *= getMessagesCount();
                }
                if (hw1Var != null) {
                    i = hw1Var.g4;
                } else {
                    i = -1;
                }
                if (i == 9) {
                    this.F0.setHintText(jh6.M0(2131742372, null));
                } else if (i == 5) {
                    if ("hello".equalsIgnoreCase(hw1Var.f4)) {
                        this.F0.setHintText(jh6.M0(2131752742, null));
                        return;
                    }
                    boolean equalsIgnoreCase = "away".equalsIgnoreCase(hw1Var.f4);
                    az1 az1Var3 = this.F0;
                    if (equalsIgnoreCase) {
                        az1Var3.setHintText(jh6.M0(2131752811, null));
                    } else {
                        az1Var3.setHintText(jh6.M0(2131752647, null));
                    }
                } else {
                    wo2[] wo2VarArr = this.i7;
                    if (z2) {
                        if (j > 0) {
                            a0 = t7b.U0(jh6.a0(null, null, 2131743975, jh6.E((int) j, ','), wo2VarArr));
                        } else {
                            a0 = jh6.a0(null, null, 2131743976, new Object[0]);
                        }
                        this.F0.setHintText(a0);
                        wo2 wo2Var = wo2VarArr[0];
                        if (wo2Var != null) {
                            wo2Var.H = 0.9f;
                        }
                    } else if (this.Q2 != null) {
                        this.F0.setHintText(jh6.M0(2131752681, null));
                    } else {
                        ca7 ca7Var2 = this.I3;
                        if (ca7Var2 != null && (replyMarkup2 = ca7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                            this.F0.s(this.I3.k.reply_markup.placeholder, z);
                        } else if (this.O2 != null) {
                            az1 az1Var4 = this.F0;
                            if (this.P2) {
                                M0 = jh6.M0(2131752536, null);
                            } else {
                                M0 = jh6.M0(2131743502, null);
                            }
                            az1Var4.setHintText(M0);
                        } else if (j > 0) {
                            this.F0.setHintText(t7b.a1(false, jh6.a0(null, null, 2131743500, jh6.E((int) j, ',')), wo2VarArr));
                            wo2 wo2Var2 = wo2VarArr[0];
                            if (wo2Var2 != null) {
                                wo2Var2.H = 0.9f;
                            }
                        } else if (this.Y0 && (ca7Var = this.b3) != null && (replyMarkup = ca7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                            this.F0.s(this.b3.k.reply_markup.placeholder, z);
                        } else if (hw1Var != null && hw1Var.V7()) {
                            ca7 ca7Var3 = this.J3;
                            if (ca7Var3 != null && (tL_forumTopic = ca7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                                this.F0.s(jh6.a0(null, null, 2131743499, str2), z);
                                return;
                            }
                            TLRPC.TL_forumTopic f = li7.s1(this.R).j4.f(hw1Var.e.id, 1L);
                            if (f != null && (str = f.title) != null) {
                                this.F0.s(jh6.a0(null, null, 2131743499, str), z);
                            } else {
                                this.F0.s(jh6.M0(2131743502, null), z);
                            }
                        } else {
                            if (fi3.y(this.F3)) {
                                TLRPC.Chat M02 = li7.s1(this.S.a).M0(Long.valueOf(-this.F3));
                                TLRPC.ChatFull N0 = li7.s1(this.S.a).N0(-this.F3);
                                z4 = ve2.V(M02);
                                if (!z4 && ve2.M(M02, N0, false) == (-this.F3)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } else {
                                z3 = false;
                                z4 = false;
                            }
                            if (z3) {
                                this.F0.setHintText(jh6.M0(2131745288, "SendAnonymously"));
                                return;
                            }
                            TLRPC.User X1 = li7.s1(this.S.a).X1(Long.valueOf(this.F3));
                            if (X1 != null && X1.bot_forum_view && !X1.bot_forum_can_manage_topics && hw1Var != null && !hw1Var.x4) {
                                this.F0.setHintText(jh6.M0(2131745283, null));
                            } else if (hw1Var != null && hw1Var.k8() && !hw1Var.x4) {
                                if (hw1Var.m4 == null || !hw1Var.v4) {
                                    z5 = false;
                                }
                                az1 az1Var5 = this.F0;
                                if (z5) {
                                    az1Var5.setHintText(jh6.M0(2131751964, null));
                                } else {
                                    az1Var5.setHintText(jh6.M0(2131745919, "Reply"));
                                }
                            } else if (z4) {
                                boolean z7 = this.V2;
                                az1 az1Var6 = this.F0;
                                if (z7) {
                                    az1Var6.s(jh6.M0(2131752251, "ChannelSilentBroadcast"), z);
                                } else {
                                    az1Var6.s(jh6.M0(2131752415, "ChannelBroadcast"), z);
                                }
                            } else {
                                this.F0.setHintText(jh6.M0(2131743502, null));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void x() {
        if (this.V0.getParent() == null) {
            pbd pbdVar = this.H7;
            ViewGroup viewGroup = this.c2;
            tz1 tz1Var = this.V0;
            if (pbdVar == null) {
                viewGroup.addView(tz1Var);
            } else {
                viewGroup.addView(tz1Var, b1f.c(-1.0f, -1));
            }
        }
    }

    public final boolean x0(Canvas canvas, pkc pkcVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float d = this.F7.d(this.F0.canScrollVertically(-1));
        float d2 = this.G7.d(this.F0.canScrollVertically(1));
        if (d <= 0.0f && d2 <= 0.0f) {
            return ((Boolean) pkcVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.F0.getX() + this.F0.getMeasuredWidth() + am.M(5.0f), this.F0.getY() + this.F0.getMeasuredHeight() + am.M(2.0f), 255, 31);
        boolean booleanValue = ((Boolean) pkcVar.run()).booleanValue();
        canvas.save();
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        LinearGradient linearGradient = this.D7;
        Paint paint = this.C7;
        Matrix matrix = this.E7;
        if (i > 0) {
            RectF rectF = am.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.F0.getX() - am.M(5.0f), (this.F0.getY() + this.I2) - 1.0f, this.F0.getX() + this.F0.getMeasuredWidth() + am.M(5.0f), this.F0.getY() + this.I2 + am.M(13.0f));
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
            RectF rectF2 = am.P;
            rectF2.set(this.F0.getX() - am.M(f2), (this.F0.getY() + this.F0.getMeasuredHeight()) - am.M(15.0f), this.F0.getX() + this.F0.getMeasuredWidth() + am.M(f2), this.F0.getY() + this.F0.getMeasuredHeight() + am.M(2.0f) + 1.0f);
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
                ay3.m(spannableStringBuilder, this.F0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.F0.setText(spannableStringBuilder);
            this.F0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void x2(int i) {
        ImageView imageView;
        ky1 ky1Var;
        int M;
        ky1 ky1Var2;
        dy1 dy1Var;
        kp3 kp3Var;
        View view;
        int M2;
        a aVar;
        int[] iArr;
        int[] iArr2;
        this.k7 = i;
        if (this.F0 != null) {
            ca7 ca7Var = this.O2;
            if (ca7Var == null || ca7Var.r5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.k6;
                jy1 jy1Var = this.K0;
                float f = 50.0f;
                int i3 = 0;
                if (z && this.S7) {
                    if (!this.m5) {
                        f = 2.0f;
                    }
                    layoutParams.rightMargin = Math.max(0, jy1Var.l() - am.M(44.0f)) + am.M(f);
                } else if ((i != 1 && i != 2) || (this.l1 && (kp3Var = this.j1) != null && kp3Var.r())) {
                    ky1 ky1Var3 = this.y2;
                    if (ky1Var3 != null && ky1Var3.getTag() != null) {
                        layoutParams.rightMargin = am.M(50.0f);
                    } else {
                        layoutParams.rightMargin = am.M(2.0f);
                    }
                } else {
                    dy1 dy1Var2 = this.m2;
                    if (dy1Var2 != null && dy1Var2.getVisibility() == 0 && (ky1Var2 = this.y2) != null && ky1Var2.getVisibility() == 0 && (dy1Var = this.g2) != null && dy1Var.getVisibility() == 0) {
                        M = am.M(146.0f);
                        layoutParams.rightMargin = M;
                    } else {
                        dy1 dy1Var3 = this.m2;
                        if ((dy1Var3 != null && dy1Var3.getVisibility() == 0) || (((imageView = this.x2) != null && imageView.getVisibility() == 0) || ((ky1Var = this.y2) != null && ky1Var.getTag() != null))) {
                            M = am.M(98.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = am.M(50.0f);
                            layoutParams.rightMargin = M;
                        }
                    }
                    if (this.m5) {
                        layoutParams.rightMargin = am.M(48.0f) + M;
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
                        zx1 zx1Var = this.p2;
                        if (zx1Var != null && zx1Var.getWidth() > 0 && view.getParent() == zx1Var.getParent() && aVar.getParent() == zx1Var) {
                            M2 = Math.max(am.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + zx1Var.getLeft())) - am.O(41.0f)) - am.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(am.M(2.0f), Math.round((view.getWidth() + iArr[0]) - ((((aVar.getWidth() / 2.0f) + (iArr2[0] - aVar.getTranslationX())) - am.O(41.0f)) - am.M(8.0f))));
                        } else {
                            M2 = am.M(28.0f);
                        }
                    } else {
                        M2 = am.M(28.0f);
                    }
                    layoutParams.rightMargin = M2;
                }
                layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, jy1Var.l() - am.M(44.0f)));
                jy1 jy1Var2 = this.u2;
                if (jy1Var2 != null && jy1Var2.getVisibility() == 0) {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.u2.l() - am.M(44.0f)));
                }
                if (i2 != layoutParams.rightMargin) {
                    this.F0.setLayoutParams(layoutParams);
                }
                zx1 zx1Var2 = this.f1;
                if (zx1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zx1Var2.getLayoutParams();
                    if (this.O2 == null) {
                        i3 = j10.d(44.0f, jy1Var.l(), 0);
                    }
                    layoutParams2.rightMargin = i3;
                    this.f1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final boolean y(boolean z) {
        if (SystemClock.uptimeMillis() >= this.A7 && !z && this.Q3 == null && !W0() && !M2()) {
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
        hy1 hy1Var = this.c1;
        if (hy1Var != null) {
            hy1Var.setVisibility(0);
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
        xwb xwbVar = this.e2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(xwbVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xwbVar, View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    public final void z0(boolean z) {
        dy1 dy1Var = this.g2;
        if (dy1Var != null) {
            dy1Var.invalidate();
        }
        xwb xwbVar = this.e2;
        if (xwbVar != null && !this.N2 && !this.u3 && !M2() && this.Q3 == null) {
            az1 az1Var = this.F0;
            if (az1Var == null || az1Var.length() <= 0) {
                this.A7 = 0L;
                if (z) {
                    this.F = 0.0f;
                    q2();
                }
                w1();
                this.y = 0.0f;
                this.B7 = am.M(8.0f);
                q2();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(am.M(8.0f), 0.0f);
                ofFloat.addUpdateListener(new yw1(this, (byte) 12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(ObjectAnimator.ofFloat(xwbVar, this.O4, 1.0f), ofFloat, z());
                if (dy1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.f2 = null;
                    }
                    if (z || dy1Var.getAlpha() < 0.05f) {
                        this.k2 = 0.0f;
                        dy1Var.setAlpha(0.0f);
                        dy1Var.setScaleX(0.88f);
                        dy1Var.setScaleY(0.88f);
                    }
                    this.k2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(dy1Var, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(dy1Var, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(dy1Var, View.SCALE_Y, 1.0f));
                }
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(r63.h);
                animatorSet.start();
            }
        }
    }

    public final void z1() {
        if (this.J1 || this.S1 != null) {
            am.r(this.W1);
            ValueAnimator valueAnimator = this.V1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V1 = null;
            }
            mwc mwcVar = this.S1;
            if (mwcVar != null) {
                if (mwcVar.c.hasFocus()) {
                    am.w1(this.S1.c);
                    this.S1.c.clearFocus();
                }
                this.S1.setCollapsing(true);
            }
            this.T1 = false;
            this.a6 = false;
            U1(false);
            v(0.0f);
            sd9 sd9Var = this.i1;
            if (sd9Var != null) {
                sd9Var.setVisibility(8);
            }
            ca9 ca9Var = this.h1;
            if (ca9Var != null) {
                ca9Var.setVisibility(0);
            }
            l lVar = this.D2;
            if (lVar != null) {
                this.c6 = 0.0f;
                lVar.setTranslationY(this.d6 + this.P7);
            }
            jy1 jy1Var = this.K0;
            if (jy1Var != null) {
                am.r(this.b6);
                jy1Var.setIconDimmed(false);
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
    public hw3 getEditField() {
        return this.F0;
    }

    @Override
    public hw1 getParentFragment() {
        return this.E3;
    }

    public void E0(Menu menu) {
    }

    public void X0() {
    }

    public void e1(float f) {
    }

    @Override
    public final void I(float f, int i) {
    }

    public void g1(int i, int i2) {
    }
}
