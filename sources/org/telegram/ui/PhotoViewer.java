package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.Size;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public class PhotoViewer implements tw7, nz4, mz4, nb4 {
    public static Drawable[] f9;
    public static final Paint g9 = new Paint(2);
    public static final HashMap h9 = new HashMap();
    public static DecelerateInterpolator i9;
    public static Paint j9;
    public static final Property k9;
    public static volatile PhotoViewer l9;
    public static volatile PhotoViewer m9;
    public l8 A0;
    public jsc A1;
    public View A2;
    public final int[] A3;
    public ImageReceiver A4;
    public boolean A5;
    public float A6;
    public TLRPC.Document A7;
    public long A8;
    public s6 B0;
    public y9a B1;
    public AnimatorSet B2;
    public boolean B3;
    public ImageReceiver B4;
    public byte B5;
    public float B6;
    public TLRPC.Document B7;
    public long B8;
    public t7 C0;
    public AnimatorSet C1;
    public TextureView C2;
    public Bitmap C3;
    public ImageReceiver C4;
    public long C5;
    public float C6;
    public boolean C7;
    public long C8;
    public t7 D0;
    public si8 D1;
    public SurfaceView D2;
    public Bitmap D3;
    public oj0 D4;
    public long D5;
    public float D6;
    public boolean D7;
    public float D8;
    public Activity E;
    public t7 E0;
    public final k63 E1;
    public boolean E2;
    public ImageView E3;
    public oj0 E4;
    public vf9 E5;
    public float E6;
    public defpackage.c E7;
    public bn8 E8;
    public ContextThemeWrapper F;
    public t7 F0;
    public k63 F1;
    public ln8 F2;
    public boolean F3;
    public oj0 F4;
    public String F5;
    public float F6;
    public final float[] F7;
    public fc7 F8;
    public e30 G;
    public c8 G0;
    public k63 G1;
    public ctc G2;
    public byte G3;
    public boolean G4;
    public boolean G5;
    public float G6;
    public final float[] G7;
    public boolean G8;
    public ImageView H;
    public w20 H0;
    public ov6 H1;
    public boolean H2;
    public boolean H3;
    public boolean H4;
    public long H5;
    public boolean H6;
    public ObjectAnimator H7;
    public boolean H8;
    public Drawable I;
    public d1c I0;
    public ov6 I1;
    public Runnable I2;
    public boolean I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public byte I7;
    public boolean I8;
    public cm0 J;
    public d1c J0;
    public jj8 J1;
    public boolean J2;
    public boolean J3;
    public boolean J4;
    public int J5;
    public boolean J6;
    public xcd J7;
    public boolean J8;
    public boolean K;
    public nj2 K0;
    public AnimatorSet K1;
    public float K2;
    public boolean K3;
    public boolean K4;
    public int K5;
    public boolean K6;
    public float K7;
    public String K8;
    public boolean L;
    public final HashMap L0;
    public r46 L1;
    public float L2;
    public boolean L3;
    public final Matrix L4;
    public boolean L5;
    public byte L6;
    public float L7;
    public final gn L8;
    public AnimatorSet M;
    public final BackgroundDrawable M0;
    public sm8 M1;
    public float M2;
    public boolean M3;
    public final Paint M4;
    public boolean M5;
    public byte M6;
    public final gk8 M7;
    public gn[] M8;
    public pn8 N;
    public final Paint N0;
    public boolean N1;
    public float N2;
    public float N3;
    public Bitmap N4;
    public boolean N5;
    public boolean N6;
    private Path N7;
    public RectF N8;
    public on8 O;
    public CheckBox O0;
    public rm8 O1;
    public float O2;
    public long O3;
    public int O4;
    public final boolean[] O5;
    public boolean O6;
    public Paint O7;
    public RectF O8;
    public boolean P;
    public CounterView P0;
    public boolean P1;
    public float P2;
    public boolean P3;
    public int P4;
    public boolean P5;
    public boolean P6;
    public Paint P7;
    public Matrix P8;
    public boolean Q;
    public qp0 Q0;
    public de Q1;
    public boolean Q2;
    public boolean Q3;
    public boolean Q4;
    public boolean Q5;
    public boolean Q6;
    public LinearGradient Q7;
    public float[] Q8;
    public tl8 R;
    public FrameLayout R0;
    public in8 R1;
    public int R2;
    public boolean R3;
    public boolean R4;
    public boolean R5;
    public boolean R6;
    public LinearGradient R7;
    public RenderNode R8;
    public boolean S;
    public FrameLayout S0;
    public FrameLayout S1;
    public ctc S2;
    public long S3;
    public fc7 S4;
    public boolean S5;
    public byte S6;
    public Matrix S7;
    public RenderNode S8;
    public Paint T;
    public xk3 T0;
    public TextView T1;
    public SurfaceTexture T2;
    public View T3;
    public VideoAds T4;
    public boolean T5;
    public VelocityTracker T6;
    public Matrix T7;
    public final erb T8;
    public int U;
    public lf5 U0;
    public tm8 U1;
    public boolean U2;
    public ol8 U3;
    public ArrayList U4;
    public boolean U5;
    public Scroller U6;
    public final int[] U7;
    public final kp6 U8;
    public int V;
    public qc2 V0;
    public yl8 V1;
    public boolean V2;
    public int V3;
    public Uri V4;
    public float V5;
    public final ArrayList V6;
    public sn8 V7;
    public boolean V8;
    public int W;
    public TextView W0;
    public zl8 W1;
    public boolean W2;
    public fy3 W3;
    public final jn8 W4;
    public float W5;
    public final SparseArray[] W6;
    public qc2 W7;
    public zo8 W8;
    public float X;
    public final ul8[] X0;
    public float X1;
    public boolean X2;
    public int X3;
    public TLRPC.BotInlineResult X4;
    public float X5;
    public final ArrayList X6;
    public RadialProgressView X7;
    public float X8;
    public fl8 Y;
    public mj1 Y0;
    public bm6 Y1;
    public boolean Y2;
    public byte Y3;
    public gu5 Y4;
    public float Y5;
    public final SparseArray[] Y6;
    public FrameLayout Y7;
    public boolean Y8;
    public sm0 Z;
    public ImageView Z0;
    public FrameLayout Z1;
    public boolean Z2;
    public boolean Z3;
    public gu5 Z4;
    public float Z5;
    public final ArrayList Z6;
    public vl8 Z7;
    public boolean Z8;
    public final mn0 a = new mn0(0, this, a73.h, 380, false);
    public oj9 a0;
    public ImageView a1;
    public FrameLayout a2;
    public float a3;
    public final od2 a4;
    public i9a a5;
    public float a6;
    public final ArrayList a7;
    public TextView a8;
    public final RectF a9;
    public final boolean b;
    public oj9 b0;
    public ImageView b1;
    public u22 b2;
    public String b3;
    public final VideoFramesRewinder b4;
    public final String[] b5;
    public float b6;
    public final ArrayList b7;
    public AnimatorSet b8;
    public boolean b9;
    public int c;
    public an0 c0;
    public ImageView c1;
    public i96 c2;
    public String c3;
    public final jm8 c4;
    public rn8 c5;
    public float c6;
    public final ArrayList c7;
    public long c8;
    public boolean c9;
    public qn8 d;
    public en0 d0;
    public ImageView d1;
    public int d2;
    public long d3;
    public final c30 d4;
    public String d5;
    public float d6;
    public final ArrayList d7;
    public long d8;
    public final gk8 d9;
    public boolean e;
    public WindowManager.LayoutParams e0;
    public lr7 e1;
    public boolean e2;
    public float e3;
    public String e4;
    public long e5;
    public float e6;
    public final ArrayList e7;
    public long e8;
    public final ql8 e9;
    public boolean f;
    public mn8 f0;
    public e7 f1;
    public boolean f2;
    public boolean f3;
    public boolean f4;
    public String f5;
    public float f6;
    public final ArrayList f7;
    public volatile int f8;
    public ym8 g0;
    public ah6 g1;
    public boolean g2;
    public long g3;
    public boolean g4;
    public boolean g5;
    public float g6;
    public AbstractList g7;
    public volatile int g8;
    public int h;
    public z h0;
    public wl8 h1;
    public boolean h2;
    public boolean h3;
    public final xl8 h4;
    public TL_iv.PageBlock h5;
    public float h6;
    public gu5 h7;
    public int h8;
    public ClippingImageView i0;
    public ArrayList i1;
    public boolean i2;
    public wn8 i3;
    public final xl8 i4;
    public iu5 i5;
    public float i6;
    public a0 i7;
    public int i8;
    public b6 j0;
    public ArrayList j1;
    public boolean j2;
    public String j3;
    public final float[][] j4;
    public boolean j5;
    public float j6;
    public nn8 j7;
    public volatile int j8;
    public View k0;
    public zrc k1;
    public fn k2;
    public ValueAnimator k3;
    public zv1 k4;
    public boolean k5;
    public float k6;
    public final Rect k7;
    public volatile int k8;
    public int l0;
    public in5 l1;
    public boolean l2;
    public boolean l3;
    public org.telegram.ui.ActionBar.e l4;
    public boolean l5;
    public float l6;
    public ftc l7;
    public volatile int l8;
    public TextView m0;
    public tk5 m1;
    public boolean m2;
    public final int[] m3;
    public byte m4;
    public boolean m5;
    public long m6;
    public Uri m7;
    public volatile int m8;
    public boolean n;
    public TextView n0;
    public mac n1;
    public boolean n2;
    public final int[] n3;
    public long n4;
    public String n5;
    public int n6;
    public long n7;
    public volatile int n8;
    public TextView o0;
    public UndoView o1;
    public boolean o2;
    public xxa o3;
    public Runnable o4;
    public gfb o5;
    public AnimatorSet o6;
    public final gk8 o7;
    public volatile int o8;
    public t7 p0;
    public vn8 p1;
    public tu5 p2;
    public ImageView p3;
    public rn8 p4;
    public xn8 p5;
    public AnimatorSet p6;
    public c8 p7;
    public float p8;
    public t7 q0;
    public o82 q1;
    public boolean q2;
    public mtc q3;
    public rn8 q4;
    public ArrayList q5;
    public oz4 q6;
    public ag6 q7;
    public int q8;
    public boolean r;
    public c8 r0;
    public ImageReceiver r1;
    public yj7 r2;
    public wb r3;
    public boolean r4;
    public am8 r5;
    public boolean r6;
    public final qo r7;
    public volatile boolean r8;
    public boolean s;
    public x7 s0;
    public boolean s1;
    public boolean s2;
    public km8 s3;
    public boolean s4;
    public en8 s5;
    public final DecelerateInterpolator s6;
    public i96 s7;
    public volatile boolean s8;
    public c8 t0;
    public final gk8 t1;
    public final Rect t2;
    public AnimatorSet t3;
    public byte t4;
    public LinearLayout t5;
    public float t6;
    public b41 t7;
    public long t8;
    public c8 u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    public final gk8 u4;
    public en8 u5;
    public float u6;
    public int u7;
    public long u8;
    public l8 v0;
    public long v1;
    public boolean v2;
    public int v3;
    public byte v4;
    public en8 v5;
    public float v6;
    public final n83 v7;
    public float v8;
    public int w;
    public c8 w0;
    public final GradientDrawable[] w1;
    public k0c w2;
    public ap8 w3;
    public String w4;
    public en8 w5;
    public float w6;
    public boolean w7;
    public float w8;
    public AnimatorSet x;
    public oj2 x0;
    public final boolean[] x1;
    public final rl8 x2;
    public ImageView x3;
    public y78 x4;
    public en8 x5;
    public float x6;
    public CharSequence x7;
    public long x8;
    public final gk8 y;
    public LinearLayout y0;
    public final float[] y1;
    public final xl8 y2;
    public final ImageView[] y3;
    public y78 y4;
    public long y5;
    public float y6;
    public boolean y7;
    public long y8;
    public final ArrayList z0;
    public int z1;
    public om8 z2;
    public boolean z3;
    public y78 z4;
    public boolean z5;
    public float z6;
    public ValueAnimator z7;
    public long z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public vk8 d;
        public boolean e;

        public BackgroundDrawable() {
            super(-16777216);
            this.a = new RectF();
            this.b = new RectF();
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-16777216);
        }

        public final void a() {
            boolean z;
            PhotoViewer photoViewer = PhotoViewer.this;
            i96 i96Var = photoViewer.s7;
            if (i96Var != null) {
                i96Var.b(!this.e);
            }
            i96 i96Var2 = photoViewer.c2;
            if (i96Var2 != null) {
                i96Var2.b(!this.e);
            }
            u22 u22Var = photoViewer.b2;
            if (u22Var != null) {
                boolean z2 = this.e;
                u22Var.H1.u();
                if (u22Var.t4 != z2) {
                    u22Var.t4 = z2;
                    i22 i22Var = u22Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                    if (i22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.H1) {
                        if (z2 && !u22Var.u4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.J && !chatAttachAlertPhotoLayout.g1) {
                            if (z) {
                                d72 d72Var = chatAttachAlertPhotoLayout.e0;
                                if (d72Var != null) {
                                    chatAttachAlertPhotoLayout.A0 = Boolean.valueOf(d72Var.isFrontface());
                                    chatAttachAlertPhotoLayout.A0(true);
                                    return;
                                }
                                return;
                            }
                            chatAttachAlertPhotoLayout.R0();
                        }
                    }
                }
            }
        }

        @Override
        public final void draw(Canvas canvas) {
            vk8 vk8Var;
            rn8 rn8Var;
            Drawable[] drawableArr = PhotoViewer.f9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.m4 != 0 && !bm.S1() && (rn8Var = photoViewer.c5) != null && rn8Var.m != null) {
                ClippingImageView clippingImageView = photoViewer.i0;
                float translationX = clippingImageView.getTranslationX();
                RectF rectF = this.b;
                rectF.left = translationX;
                rectF.top = clippingImageView.getTranslationY();
                rectF.right = (clippingImageView.getScaleX() * clippingImageView.getMeasuredWidth()) + rectF.left;
                float scaleY = (clippingImageView.getScaleY() * clippingImageView.getMeasuredHeight()) + rectF.top;
                rectF.left += clippingImageView.b;
                rectF.top += clippingImageView.d;
                rectF.right -= clippingImageView.c;
                rectF.bottom = scaleY - clippingImageView.a;
                if (!rectF.isEmpty()) {
                    rectF.inset(bm.M(1.0f), bm.M(1.0f));
                    Rect bounds = getBounds();
                    float f = bounds.right;
                    float f2 = bounds.bottom;
                    for (int i = 0; i < 4; i++) {
                        RectF rectF2 = this.a;
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        rectF2.set(0.0f, rectF.bottom, f, f2);
                                    }
                                } else {
                                    rectF2.set(rectF.right, rectF.top, f, rectF.bottom);
                                }
                            } else {
                                rectF2.set(0.0f, 0.0f, f, rectF.top);
                            }
                        } else {
                            rectF2.set(0.0f, rectF.top, rectF.left, rectF.bottom);
                        }
                        canvas.drawRect(rectF2, this.c);
                    }
                }
            } else {
                super.draw(canvas);
            }
            if (getAlpha() != 0 && (vk8Var = this.d) != null) {
                bm.g3(vk8Var);
                this.d = null;
            }
        }

        @Override
        public void setAlpha(int i) {
            boolean z;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.E instanceof LaunchActivity) {
                if (photoViewer.e && i == 255) {
                    z = false;
                } else {
                    z = true;
                }
                this.e = z;
                if (z) {
                    a();
                } else {
                    bm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            int i2 = PhotoViewer.BackgroundDrawable.g;
                            PhotoViewer.BackgroundDrawable.this.a();
                        }
                    }, 70L);
                }
            }
            super.setAlpha(i);
            this.c.setAlpha(i);
        }
    }

    public static class CounterView extends View {
        public StaticLayout a;
        public final TextPaint b;
        public final Paint c;
        public int d;
        public int e;
        public final RectF f;
        public int h;
        public float n;

        public CounterView(Context context) {
            super(context);
            this.h = 0;
            TextPaint textPaint = new TextPaint(1);
            this.b = textPaint;
            textPaint.setTextSize(bm.M(15.0f));
            textPaint.setTypeface(bm.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(bm.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = bm.M(100.0f);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            TextPaint textPaint = this.b;
            StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, M, alignment, 1.0f, 0.0f, false);
            this.a = staticLayout;
            this.d = (int) Math.ceil(staticLayout.getLineWidth(0));
            this.e = this.a.getLineBottom(0);
            AnimatorSet animatorSet = new AnimatorSet();
            Paint paint = this.c;
            Property property = View.SCALE_X;
            Property property2 = View.SCALE_Y;
            if (i == 0) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, property, 0.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, property2, 0.0f);
                ro roVar = to.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, roVar, 0), ObjectAnimator.ofInt(textPaint, roVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, 0.0f, 1.0f);
                    ro roVar2 = to.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, roVar2, 0, 255), ObjectAnimator.ofInt(textPaint, roVar2, 0, 255));
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else if (i < i2) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, property, 1.1f, 1.0f), ObjectAnimator.ofFloat(this, property2, 1.1f, 1.0f));
                    animatorSet.setInterpolator(new OvershootInterpolator());
                } else {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, property, 0.9f, 1.0f), ObjectAnimator.ofFloat(this, property2, 0.9f, 1.0f));
                    animatorSet.setInterpolator(new OvershootInterpolator());
                }
            }
            animatorSet.setDuration(180L);
            animatorSet.start();
            requestLayout();
            this.h = i;
        }

        @Override
        public final float getRotationX() {
            return this.n;
        }

        @Override
        public final void onDraw(Canvas canvas) {
            int measuredHeight = getMeasuredHeight() / 2;
            Paint paint = this.c;
            paint.setAlpha(255);
            float M = bm.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(bm.M(1.0f), measuredHeight - bm.M(14.0f), getMeasuredWidth() - bm.M(1.0f), M);
            canvas.drawRoundRect(rectF, bm.M(15.0f), bm.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * bm.M(5.0f)) + bm.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int z = (int) j47.z(1.0f, this.n, bm.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(bm.M(5.0f) + centerX, z - bm.M(5.0f), centerX - bm.M(5.0f), bm.M(5.0f) + z, paint);
                canvas.drawLine(centerX - bm.M(5.0f), z - bm.M(5.0f), bm.M(5.0f) + centerX, bm.M(5.0f) + z, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(wi6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(20.0f) + this.d, bm.M(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
        }

        @Override
        public void setRotationX(float f) {
            this.n = f;
            invalidate();
        }

        @Override
        public void setScaleX(float f) {
            super.setScaleX(f);
            invalidate();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 24) {
            k9 = new el8();
        } else {
            k9 = new qy1(Float.class, "progress", (byte) 2);
        }
        l9 = null;
        m9 = null;
    }

    public PhotoViewer() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        this.h = -1;
        this.n = true;
        this.y = new gk8(this, (byte) 20);
        this.K = true;
        this.P = true;
        this.Q = false;
        this.a0 = new oj9(0, false);
        this.z0 = new ArrayList();
        this.L0 = new HashMap(3);
        this.M0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.N0 = paint;
        this.X0 = new ul8[3];
        this.t1 = new gk8(this, (byte) 21);
        this.w1 = new GradientDrawable[2];
        this.x1 = new boolean[2];
        this.y1 = new float[2];
        this.E1 = new Object();
        this.F1 = new Object();
        this.G1 = new Object();
        this.X1 = -8.0f;
        this.t2 = new Rect();
        this.x2 = new rl8(this);
        this.y2 = new xl8(this, (byte) 0);
        this.l3 = true;
        this.m3 = new int[2];
        this.n3 = new int[2];
        this.y3 = new ImageView[3];
        this.A3 = new int[2];
        this.K3 = true;
        this.V3 = -1;
        this.X3 = -10;
        this.a4 = new od2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.b4 = videoFramesRewinder;
        this.c4 = new jm8(this, videoFramesRewinder);
        this.d4 = new c30(this);
        this.h4 = new xl8(this, (byte) 1);
        this.i4 = new xl8(this, (byte) 2);
        this.j4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.u4 = new gk8(this, (byte) 22);
        this.A4 = new ImageReceiver(null);
        this.B4 = new hm(this, (byte) 6);
        this.C4 = new ImageReceiver(null);
        this.D4 = new oj0(1, new gk8(this, (byte) 23));
        this.E4 = new oj0(1, new gk8(this, (byte) 23));
        this.F4 = new oj0(1, new gk8(this, (byte) 23));
        this.K4 = false;
        this.L4 = new Matrix();
        Paint paint2 = new Paint();
        this.M4 = paint2;
        this.N4 = null;
        this.W4 = new Object();
        this.b5 = new String[3];
        this.O5 = new boolean[]{false, true};
        this.Z5 = 1.0f;
        this.a6 = 0.0f;
        this.n6 = -1;
        this.s6 = new DecelerateInterpolator(1.5f);
        this.v6 = 1.0f;
        this.w6 = 0.0f;
        this.H6 = true;
        this.P6 = true;
        this.V6 = new ArrayList();
        this.W6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.X6 = new ArrayList();
        this.Y6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.Z6 = new ArrayList();
        this.a7 = new ArrayList();
        this.b7 = new ArrayList();
        this.c7 = new ArrayList();
        this.d7 = new ArrayList();
        this.e7 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f7 = arrayList;
        this.g7 = arrayList;
        this.h7 = null;
        this.i7 = null;
        this.k7 = new Rect();
        this.o7 = new gk8(this, (byte) 24);
        this.r7 = new qo(new int[]{xw7.r, xw7.s, xw7.Y, xw7.X, xw7.k3});
        this.v7 = new n83();
        this.F7 = new float[]{1.0f};
        this.G7 = new float[]{1.0f};
        this.M7 = new gk8(this, (byte) 25);
        this.U7 = new int[2];
        this.c8 = -1L;
        this.d8 = -1L;
        this.e8 = -1L;
        this.g8 = -1;
        this.L8 = new gn(new gk8(this, (byte) 23), 180L, a73.g);
        this.T8 = new Object();
        this.U8 = new kp6();
        this.a9 = new RectF();
        this.d9 = new gk8(this, (byte) 26);
        this.e9 = new ql8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.B4.R(3);
    }

    public static boolean D0() {
        if (l9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap F(Bitmap bitmap, ov6 ov6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = ov6Var.k;
            int i7 = 0;
            if (iArr != null) {
                i = iArr[0];
            } else {
                i = 0;
            }
            int i8 = (i6 + i) % 360;
            if (iArr != null && iArr.length > 1) {
                i7 = iArr[1];
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i8 != 90 && i8 != 270) {
                i3 = width;
                i2 = height;
            } else {
                i2 = width;
                i3 = height;
            }
            float f = i3;
            float f2 = i2;
            Bitmap createBitmap = Bitmap.createBitmap((int) (ov6Var.e * f), (int) (ov6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && ov6Var.l) {
                if (i8 != 90 && i8 != 270) {
                    matrix.postScale(-1.0f, 1.0f);
                } else {
                    matrix.postScale(1.0f, -1.0f);
                }
            }
            if (i7 == 1) {
                matrix.postScale(-1.0f, 1.0f);
            } else if (i7 == 2) {
                matrix.postScale(1.0f, -1.0f);
            }
            matrix.postRotate(ov6Var.d + i8);
            matrix.postTranslate(ov6Var.a * f, ov6Var.b * f2);
            float f3 = ov6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            zf4.g(th, true);
            return null;
        }
    }

    public static boolean O0(fc7 fc7Var) {
        if (l9 != null && !l9.B3 && l9.e && fc7Var != null && l9.S4 != null && l9.S4.i1() == fc7Var.i1() && fc7.E0(l9.S4.k) == fc7.E0(fc7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(fc7 fc7Var) {
        if (m9 != null && fc7Var != null && m9.S4 != null && m9.S4.i1() == fc7Var.i1() && fc7.E0(m9.S4.k) == fc7.E0(fc7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean Q0(fc7 fc7Var) {
        boolean z;
        if (l9 != null && !l9.B3 && l9.e && !l9.r4 && fc7Var != null) {
            fc7 fc7Var2 = l9.S4;
            if (fc7Var2 == null && l9.d != null) {
                fc7Var2 = l9.d.V();
            }
            if (fc7Var2 != null && fc7Var2.i1() == fc7Var.i1() && fc7.E0(fc7Var2.k) == fc7.E0(fc7Var.k)) {
                z = true;
                if (z && m9 != null) {
                    if (m9.e && !m9.r4 && fc7Var != null && m9.S4 != null && m9.S4.i1() == fc7Var.i1() && fc7.E0(m9.S4.k) == fc7.E0(fc7Var.k)) {
                        return true;
                    }
                    return false;
                }
                return z;
            }
        }
        z = false;
        if (z) {
        }
        return z;
    }

    public static boolean R0(String str) {
        if (l9 != null && l9.e && !l9.r4 && str != null && str.equals(l9.d5)) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.BotInlineResult botInlineResult) {
        if (l9 != null && l9.e && !l9.r4 && botInlineResult != null && l9.X4 != null && botInlineResult.id == l9.X4.id) {
            return true;
        }
        return false;
    }

    public static boolean T0(TLRPC.FileLocation fileLocation) {
        if (l9 != null && l9.e && !l9.r4 && fileLocation != null) {
            if (l9.Y4 == null || fileLocation.local_id != l9.Y4.f.local_id || fileLocation.volume_id != l9.Y4.f.volume_id || fileLocation.dc_id != l9.Y4.a) {
                if (l9.Z4 != null && fileLocation.local_id == l9.Z4.f.local_id && fileLocation.volume_id == l9.Z4.f.volume_id && fileLocation.dc_id == l9.Z4.a) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static int U(pv6 pv6Var) {
        if (pv6Var.d()) {
            return bm.b1(false);
        }
        return 512;
    }

    public static String X(int i, int i2) {
        int i3;
        int i4;
        if (i >= 100) {
            i3 = 99;
        } else {
            i3 = i;
        }
        char c = (char) ((i3 / 10) + 48);
        if (i >= 100) {
            i = 99;
        }
        char c2 = (char) ((i % 10) + 48);
        if (i2 >= 100) {
            i4 = 99;
        } else {
            i4 = i2;
        }
        char c3 = (char) ((i4 / 10) + 48);
        if (i2 >= 100) {
            i2 = 99;
        }
        return new String(new char[]{c, c2, ':', c3, (char) ((i2 % 10) + 48)});
    }

    public static String Y(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (i >= 100) {
            i4 = 99;
        } else {
            i4 = i;
        }
        char c = (char) ((i4 / 10) + 48);
        if (i >= 100) {
            i = 99;
        }
        char c2 = (char) ((i % 10) + 48);
        if (i2 >= 100) {
            i5 = 99;
        } else {
            i5 = i2;
        }
        char c3 = (char) ((i5 / 10) + 48);
        if (i2 >= 100) {
            i2 = 99;
        }
        char c4 = (char) ((i2 % 10) + 48);
        if (i3 >= 100) {
            i6 = 99;
        } else {
            i6 = i3;
        }
        char c5 = (char) ((i6 / 10) + 48);
        if (i3 >= 100) {
            i3 = 99;
        }
        return new String(new char[]{c, c2, ':', c3, c4, ':', c5, (char) ((i3 % 10) + 48)});
    }

    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 31 && hqa.o() >= 2 && !bm.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(fc7 fc7Var) {
        if (fc7Var != null && fc7.V4(fc7Var.k)) {
            if (fc7Var.z0 || fc7Var.y0 || fc7Var.J2(true) || (fc7Var.B() && hqa.v0)) {
                boolean z = hqa.a;
                if (nf6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String p0(gu5 gu5Var) {
        if (gu5Var != null && gu5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer s0() {
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2 = l9;
        if (photoViewer2 == null) {
            synchronized (PhotoViewer.class) {
                photoViewer = l9;
                if (photoViewer == null) {
                    photoViewer = new PhotoViewer();
                    l9 = photoViewer;
                }
            }
            return photoViewer;
        }
        return photoViewer2;
    }

    public static CharSequence t1(fc7 fc7Var) {
        if (fc7Var.k == null) {
            return "";
        }
        Spannable M5 = fc7.M5(sy3.m(new SpannableStringBuilder(fc7Var.k.translatedText.text), p0c.i2.getFontMetricsInt(), false, null, 0), fc7Var.k.translatedText.entities, p0c.i2.getFontMetricsInt(), false);
        if (fc7.N(M5)) {
            try {
                bm.c(M5, 5, false, true);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        fc7.h(fc7Var.Y3(), M5, true, 0, 0, true);
        fc7.b(M5, fc7Var.k.translatedText.entities, fc7Var.Y3(), true, true, true, 0);
        if (fc7.V4(fc7Var.k)) {
            fc7.h(fc7Var.Y3(), M5, true, 3, (int) fc7Var.P0(), false);
        } else if (fc7Var.S3() || fc7.b5(fc7Var.k)) {
            fc7.h(fc7Var.Y3(), M5, true, 4, (int) fc7Var.P0(), false);
        }
        return M5;
    }

    public static String y0() {
        File B = uf4.B(4);
        return new File(B, hqa.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean z) {
        int i = this.O4;
        if (i >= 0 && i < this.g7.size() && L0()) {
            if (z) {
                c();
            }
            d0().p();
        }
    }

    public final long A0() {
        ym8 ym8Var = this.g0;
        if (ym8Var != null && ym8Var.y) {
            return ym8Var.getVideoDuration();
        }
        ctc ctcVar = this.G2;
        if (ctcVar == null) {
            return 0L;
        }
        return ctcVar.U();
    }

    public final float A1(boolean z) {
        int i;
        if (this.d2 == 11) {
            int i0 = i0(this.t4);
            if (i0 == 0) {
                i0 = bm.q.x;
            }
            float k = xr1.k(20.0f, i0, 1) / i0;
            if (z) {
                int p = this.B4.p();
                int n = this.B4.n();
                if ((p <= 1 || n <= 1) && (i = this.O4) >= 0 && i < this.g7.size()) {
                    Object obj = this.g7.get(this.O4);
                    if (obj instanceof xv6) {
                        xv6 xv6Var = (xv6) obj;
                        if ((xv6Var.J / 90) % 2 != 0) {
                            p = xv6Var.G;
                            n = xv6Var.F;
                        } else {
                            p = xv6Var.F;
                            n = xv6Var.G;
                        }
                    }
                }
                if (p > 1 && n > 1 && p > n) {
                    return (p / n) * k;
                }
            }
            return k;
        }
        return 1.0f;
    }

    public final void A2(boolean z) {
        float f;
        float f2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = bm.O(24.0f);
        int i = this.d2;
        if (i == 0 || i == 4) {
            CheckBox checkBox = this.O0;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox, property, f));
            CheckBox checkBox2 = this.O0;
            Property property2 = View.TRANSLATION_Y;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f2));
            CounterView counterView = this.P0;
            if (!z) {
                f3 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f3));
            CounterView counterView2 = this.P0;
            if (!z) {
                f4 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView2, property2, f4));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    public final void B() {
        sm8 sm8Var = this.M1;
        Activity activity = this.E;
        gk8 gk8Var = new gk8(this, (byte) 1);
        if (sm8Var.n1) {
            sm8Var.t0(false);
        } else if (sm8Var.M1) {
            sm8Var.d0(true);
        } else if (sm8Var.u0 && sm8Var.t0 != null) {
            sm8Var.o0(null, true);
        } else if (sm8Var.g0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sm8Var.s1, activity);
            String M0 = wi6.M0(2131746871, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = wi6.M0(2131751361, null);
            alertDialog$Builder.j(wi6.M0(2131747173, null), new c45(gk8Var, (byte) 18));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            c2(alertDialog$Builder);
        } else {
            gk8Var.run();
        }
    }

    public final int B0() {
        int measuredHeight;
        int g0 = g0();
        mn8 mn8Var = this.f0;
        if (mn8Var != null && (measuredHeight = mn8Var.getMeasuredHeight()) > 0) {
            return Math.min(g0, measuredHeight);
        }
        return g0;
    }

    public final void B1() {
        if (!K0()) {
            fc7 fc7Var = this.S4;
            if (fc7Var == null || !fc7Var.A4()) {
                xl8 xl8Var = this.y2;
                bm.r(xl8Var);
                bm.h3(xl8Var, 3000L);
            }
        }
    }

    public final void B2(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        if (z != this.L) {
            if (z) {
                this.p1.setVisibility(0);
            }
            this.L = z;
            this.p1.setEnabled(z);
            float f5 = 1.0f;
            if (z2) {
                ArrayList arrayList = new ArrayList();
                vn8 vn8Var = this.p1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(vn8Var, property, f3));
                vn8 vn8Var2 = this.p1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -bm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(vn8Var2, property2, f4));
                CounterView counterView = this.P0;
                Property property3 = View.ROTATION_X;
                if (!z) {
                    f5 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(counterView, property3, f5));
                AnimatorSet animatorSet = new AnimatorSet();
                this.C1 = animatorSet;
                animatorSet.playTogether(arrayList);
                if (!z) {
                    this.C1.addListener(new gm8(this, (byte) 4));
                }
                this.C1.setDuration(200L);
                this.C1.start();
                return;
            }
            vn8 vn8Var3 = this.p1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            vn8Var3.setAlpha(f);
            vn8 vn8Var4 = this.p1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -bm.M(10.0f);
            }
            vn8Var4.setTranslationY(f2);
            CounterView counterView2 = this.P0;
            if (!z) {
                f5 = 0.0f;
            }
            counterView2.setRotationX(f5);
            if (!z) {
                this.p1.setVisibility(8);
            }
        }
    }

    public final void C(boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.C(boolean, boolean):void");
    }

    public final boolean C0() {
        if (b0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void C1(long j) {
        cd9 x;
        jn8 jn8Var = this.W4;
        ArrayList arrayList = jn8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                dsc dscVar = (dsc) jn8Var.e.get(i);
                if (dscVar.a == 0 && (dscVar.b & 1) != 0) {
                    View view = dscVar.I;
                    if ((view instanceof mf0) && (x = ((mf0) view).getImageReceiver().x()) != null) {
                        long j2 = this.t8;
                        long j3 = 0;
                        if (j2 > 0) {
                            j3 = j2 / 1000;
                        }
                        x.Q(j - j3);
                    }
                }
            }
        }
    }

    public final void C2() {
        boolean z;
        ctc ctcVar;
        ctc ctcVar2;
        if (this.G2 == null) {
            ym8 ym8Var = this.g0;
            if (ym8Var != null && ym8Var.y) {
                z = ym8Var.H;
            } else {
                return;
            }
        } else {
            z = this.P3;
        }
        n();
        bm.r(this.y2);
        if (z) {
            q1();
        } else {
            if (this.s1) {
                if (Math.abs(this.Z7.getProgress() - this.Z7.getRightProgress()) < 0.01f || ((ctcVar2 = this.G2) != null && ctcVar2.S() == this.G2.U())) {
                    E1(this.Z7.getLeftProgress());
                }
            } else {
                if (Math.abs(this.q3.c() - this.Z7.getRightProgress()) < 0.01f || ((ctcVar = this.G2) != null && ctcVar.S() == this.G2.U())) {
                    E1(0.0f);
                }
                B1();
            }
            s1();
        }
        this.f0.invalidate();
    }

    public final void D() {
        boolean z = this.E2;
        zo8 zo8Var = this.W8;
        if (z) {
            zo8Var.a(new hn0((byte) 20));
            bm.g3(new gk8(this, (byte) 14));
            return;
        }
        zo8Var.a(new mk8(this, (byte) 3));
    }

    public final void D1(long j) {
        ym8 ym8Var = this.g0;
        if (ym8Var != null && ym8Var.y) {
            ym8Var.i(j);
        } else {
            ctc ctcVar = this.G2;
            if (ctcVar != null) {
                ctcVar.o0(j);
            }
        }
        R2();
    }

    public final void D2() {
        View view = this.T3;
        if (view != null) {
            ul8 ul8Var = this.X0[0];
            int i = ul8Var.h;
            if (ul8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(wi6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(wi6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(wi6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(wi6.M0(2131754926, "AccActionPause"));
                }
                this.T3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void E() {
        if (this.D1 != null) {
            return;
        }
        si8 si8Var = new si8(this.F, this.w2);
        this.D1 = si8Var;
        si8Var.setVisibility(8);
        this.D1.a();
        this.f0.addView(this.D1, this.f0.indexOfChild(this.Y7) - 1, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.D1.setDelegate(new dl8(this));
    }

    public final void E0() {
        if (this.Z8) {
            this.Z8 = false;
            ImageView imageView = this.x3;
            if (imageView != null) {
                imageView.setVisibility(4);
                this.x3.setImageDrawable(null);
            }
            Bitmap bitmap = this.C3;
            if (bitmap != null) {
                bitmap.recycle();
                this.C3 = null;
            }
        }
    }

    public final void E1(float f) {
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            ctcVar.o0(f * ((float) ctcVar.U()));
            return;
        }
        ym8 ym8Var = this.g0;
        if (ym8Var != null) {
            ym8Var.i(f * ym8Var.getVideoDuration());
        }
    }

    public final void E2() {
        if (this.B0 != null && this.N != null) {
            float f = 0.0f;
            for (int i = 0; i < this.B0.getChildCount(); i++) {
                View childAt = this.B0.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    f = (Math.min(0.5f, childAt.getAlpha()) * 2.0f * childAt.getWidth()) + f;
                }
            }
            CheckBox checkBox = this.O0;
            if (checkBox != null && checkBox.getVisibility() == 0) {
                f = Math.max(f, bm.M(48.0f));
            }
            CounterView counterView = this.P0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, bm.M(100.0f));
            }
            pn8 pn8Var = this.N;
            ValueAnimator valueAnimator = pn8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                pn8Var.n = null;
            }
            pn8Var.r = f;
            pn8Var.c[0].setRightPadding((int) f);
            pn8Var.d.setRightPadding(f);
        }
    }

    public final void F0() {
        boolean[] zArr = this.x1;
        zArr[1] = false;
        zArr[0] = false;
        this.f0.invalidate();
    }

    public final int F1() {
        int i;
        if (this.B8 > 1048576000) {
            return this.g8 - 1;
        }
        SharedPreferences e1 = pk7.e1();
        int i2 = this.g8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = e1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        ot3 q = ot3.q(this.U);
        int e = org.telegram.messenger.a.e();
        if (e == 1) {
            i = q.p().h;
        } else if (e == 2) {
            i = q.o().h;
        } else {
            i = q.n().h;
        }
        return Math.min(2, Math.round(i / (100.0f / i2)) - 1);
    }

    public final void F2(Object obj) {
        CharSequence charSequence;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (this.w7) {
            charSequence = this.x7;
        } else if (obj instanceof xv6) {
            charSequence = ((xv6) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof bw6)) {
            charSequence = ((bw6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(bn.cloneSpans(charSequence, 3));
        }
        zw3 editText = d0().f.getEditText();
        zv1 zv1Var = this.k4;
        if (zv1Var != null && ((encryptedChat = zv1Var.h) == null || bm.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void G() {
        ov6 ov6Var;
        int width;
        int width2;
        if (this.O1 != null) {
            return;
        }
        if (this.d2 == 1) {
            ov6Var = new ov6();
            ov6Var.k = this.E1.i;
        } else {
            ov6Var = this.W4.c;
        }
        ov6 ov6Var2 = ov6Var;
        int p = this.B4.p();
        int n = this.B4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        gfb gfbVar = this.o5;
        if (gfbVar != null && gfbVar.getSourceBitmap() != null) {
            Bitmap sourceBitmap = this.o5.getSourceBitmap();
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
            canvas.rotate(this.o5.K);
            float width3 = createBitmap.getWidth();
            if ((this.o5.K / 90) % 2 != 0) {
                width2 = sourceBitmap.getHeight();
            } else {
                width2 = sourceBitmap.getWidth();
            }
            float f = width3 / width2;
            RectF rectF = bm.P;
            rectF.set(((-sourceBitmap.getWidth()) / 2.0f) * f, ((-sourceBitmap.getHeight()) / 2.0f) * f, (sourceBitmap.getWidth() / 2.0f) * f, (sourceBitmap.getHeight() / 2.0f) * f);
            canvas.drawBitmap(sourceBitmap, (Rect) null, rectF, new Paint(3));
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(this.B4.p(), this.B4.n(), config);
        if (this.B4.m() != null) {
            Bitmap m = this.B4.m();
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            canvas2.rotate(this.B4.V);
            float width4 = createBitmap2.getWidth();
            if ((this.B4.V / 90) % 2 != 0) {
                width = m.getHeight();
            } else {
                width = m.getWidth();
            }
            float f2 = width4 / width;
            RectF rectF2 = bm.P;
            rectF2.set(((-m.getWidth()) / 2.0f) * f2, ((-m.getHeight()) / 2.0f) * f2, (m.getWidth() / 2.0f) * f2, (m.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(m, (Rect) null, rectF2, new Paint(3));
        }
        rm8 rm8Var = new rm8(this, this.E, this.U, createBitmap2, createBitmap, this.B4.V, ov6Var2);
        this.O1 = rm8Var;
        rm8Var.s.setOnClickListener(new hk8(this, (byte) 5));
        this.O1.w.setOnClickListener(new hk8(this, (byte) 6));
        this.O1.setEraser(this.N1);
        int indexOfChild = this.f0.indexOfChild(this.t5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.f0.getChildCount();
        }
        this.f0.addView(this.O1, indexOfChild, n6f.c(-1.0f, -1));
        this.P1 = false;
    }

    public final void G0() {
        si8 si8Var = this.D1;
        if (si8Var != null) {
            si8Var.b(null, 0, false, false, null, null, null);
            if (this.d2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.D1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.D1.setVisibility(0);
            this.D1.setAlpha(1.0f);
            r63 r63Var = this.D1.b;
            r63Var.q();
            CropAreaView cropAreaView2 = r63Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.u2 = true;
        }
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        long j;
        String str;
        boolean z5;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        ov6 ov6Var;
        ov6 ov6Var2;
        TLRPC.Chat chat;
        int i3;
        zv1 zv1Var;
        tu5 tu5Var;
        String str2;
        long j2;
        String M0;
        TextureView textureView;
        if (!L0() && this.d != null && !this.v2) {
            fsc fscVar = null;
            if (this.d2 == 1) {
                if (!z4 && (tu5Var = this.p2) != null) {
                    TLObject tLObject = tu5Var.a;
                    if (tLObject instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        String str3 = user.first_name;
                        long j3 = user.id;
                        str2 = str3;
                        j2 = j3;
                    } else {
                        str2 = "";
                        j2 = 0;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f0.getContext());
                    int M = bm.M(8.0f);
                    de deVar = alertDialog$Builder.a;
                    deVar.T0 = M;
                    Context context = this.f0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    ad0 ad0Var = new ad0((k0c) null);
                    view.e = new Path();
                    ad0Var.q(znc.h(znc.t0).f());
                    imageReceiver.S(znc.h(znc.t0).f(), ad0Var, null);
                    imageReceiver2.S(znc.h(znc.t0).f(), ad0Var, null);
                    Drawable drawable = context.getDrawable(2131232070);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.p2.a;
                    mn8 mn8Var = this.f0;
                    si8 si8Var = this.D1;
                    ad0Var.k(tLObject2);
                    imageReceiver.S(tLObject2, ad0Var, null);
                    view.c = mn8Var;
                    view.d = si8Var;
                    deVar.W = view;
                    if (this.p2.c == 1) {
                        if (znc.h(this.U).n == j2) {
                            deVar.U = bm.W2(wi6.M0(2131745083, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            deVar.U = bm.W2(wi6.a0(null, null, 2131745084, str2, str2));
                        }
                        if (this.H4) {
                            M0 = wi6.M0(2131745081, "SetVideo");
                        } else {
                            M0 = wi6.M0(2131745103, "SetPhoto");
                        }
                    } else {
                        if (this.H4) {
                            deVar.U = bm.W2(wi6.a0(null, null, 2131743873, str2));
                        } else {
                            deVar.U = bm.W2(wi6.a0(null, null, 2131743884, str2));
                        }
                        M0 = wi6.M0(2131743882, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), new ze8((byte) 5));
                    alertDialog$Builder.j(str4, new vd() {
                        @Override
                        public final void u(de deVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.f9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    deVar.J = p0c.Yg;
                    deVar.R0 = true;
                    deVar.k(fp2.p(-15461356, 204));
                    deVar.show();
                    deVar.p(p0c.v0(null, p0c.Wg, false));
                    deVar.setOnDismissListener(new li3(this, (byte) 1));
                    if (this.s1 && (textureView = this.C2) != null) {
                        try {
                            this.D3 = textureView.getBitmap();
                            ImageView imageView = this.E3;
                            if (imageView != null) {
                                this.z2.removeView(imageView);
                                this.E3 = null;
                            }
                            ImageView imageView2 = new ImageView(this.C2.getContext());
                            this.E3 = imageView2;
                            imageView2.setBackground(new BitmapDrawable(this.D3));
                            this.z2.addView(this.E3);
                            return;
                        } catch (Throwable th) {
                            Bitmap bitmap = this.C3;
                            if (bitmap != null) {
                                bitmap.recycle();
                                this.C3 = null;
                            }
                            zf4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (zv1Var = this.k4) != null) {
                TLRPC.Chat chat2 = zv1Var.e;
                if (zv1Var.i() != null || ((bf2.T(chat2) && chat2.megagroup) || !bf2.T(chat2))) {
                    pk7.u1(this.U).Z3.edit().putBoolean("silent_" + this.k4.a(), !z).commit();
                }
            }
            fsc l0 = l0();
            if (!this.g7.isEmpty() && (i3 = this.O4) >= 0 && i3 < this.g7.size()) {
                Object obj = this.g7.get(this.O4);
                if (obj instanceof pv6) {
                    ((pv6) obj).s = l0;
                }
            }
            zv1 zv1Var2 = this.k4;
            if (zv1Var2 != null && (chat = zv1Var2.e) != null && this.d2 != 11) {
                if (!this.s1 && l0 == null) {
                    if (!bf2.p(chat)) {
                        m0c.x(null, 2131749231, new j41(this.f0, this.w2), null);
                        return;
                    }
                } else if (!bf2.u(chat)) {
                    m0c.x(null, 2131749227, new j41(this.f0, this.w2), null);
                    return;
                }
            }
            this.v2 = true;
            if (l0 != null) {
                long j4 = ((float) l0.q) * 0.9f;
                if ((j4 > 2097152000 && !znc.h(this.U).p()) || j4 > 4194304000L) {
                    if (this.b2 != null) {
                        u22 u22Var = this.b2;
                        new qb6(6, znc.t0, null, u22Var.b.getContext(), u22Var.k1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.d2 == 11) {
                    Object obj2 = this.g7.get(this.O4);
                    if (obj2 instanceof xv6) {
                        xv6 xv6Var = (xv6) obj2;
                        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Path path = new Path();
                        RectF rectF = new RectF();
                        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
                        float width = createBitmap.getWidth() / 8;
                        path.addRoundRect(rectF, width, width, Path.Direction.CW);
                        canvas.clipPath(path);
                        int i0 = i0(this.t4);
                        g0();
                        float M2 = i0 - bm.M(20.0f);
                        gfb gfbVar = this.o5;
                        if (gfbVar != null && gfbVar.j0 && gfbVar.getSourceBitmap() != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.o5.h(canvas, false, null, false);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.B4.g(canvas);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.o5.h(canvas, true, null, false);
                            canvas.restore();
                        } else {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.B4.g(canvas);
                            canvas.restore();
                        }
                        if (this.x4 != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            ImageReceiver imageReceiver3 = this.B4;
                            canvas.translate((-imageReceiver3.N0) / 2.0f, (-imageReceiver3.O0) / 2.0f);
                            j = 0;
                            canvas.scale(this.B4.N0 / this.x4.getMeasuredWidth(), this.B4.O0 / this.x4.getMeasuredHeight());
                            this.x4.e = !C0();
                            this.x4.draw(canvas);
                            this.x4.e = true;
                            canvas.restore();
                        } else {
                            j = 0;
                        }
                        if (C0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f10 = M2 / 2.0f;
                            matrix.preTranslate(f10, f10);
                            if (this.o6 != null) {
                                f6 = bm.V1(0.0f, this.f6, this.k6);
                                f2 = bm.V1(this.Z5, this.d6, this.k6);
                                f = 2.0f;
                                f3 = bm.V1(this.a6, this.e6, this.k6);
                                f4 = bm.V1(this.X5, this.c6, this.k6);
                                f5 = bm.V1(this.W5, this.b6, this.k6);
                            } else {
                                f = 2.0f;
                                f2 = this.Z5;
                                f3 = this.a6;
                                f4 = this.X5;
                                f5 = this.W5;
                                if (this.m6 != j) {
                                    f5 = this.b6;
                                    f4 = this.c6;
                                    f2 = this.d6;
                                }
                                f6 = 0.0f;
                            }
                            int i02 = i0(this.t4);
                            int g0 = g0();
                            matrix.preTranslate(f5, f4 + 0.0f);
                            matrix.preScale(f2, f2);
                            matrix.preRotate(f3);
                            int p = this.B4.p();
                            int n = this.B4.n();
                            float f11 = i02;
                            float f12 = g0;
                            float min = Math.min(f11 / p, f12 / n);
                            k63 k63Var = this.E1;
                            int i4 = k63Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f13 = k63Var.j;
                            float f14 = k63Var.k;
                            float f15 = p;
                            float f16 = n;
                            float f17 = f11 / ((int) ((((1.0f - f13) * 0.0f) + f13) * f15));
                            float f18 = (int) ((((1.0f - f14) * 0.0f) + f14) * f16);
                            if (f17 * f18 > f12) {
                                f17 = f12 / f18;
                            }
                            int i5 = this.d2;
                            jn8 jn8Var = this.W4;
                            if (i5 == 1 || k63Var.a) {
                                TextureView textureView2 = this.C2;
                                if (textureView2 != null) {
                                    ov6 ov6Var3 = jn8Var.c;
                                    if (ov6Var3 != null && ov6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    ln8 ln8Var = this.F2;
                                    if (ln8Var != null) {
                                        ln8Var.setScaleX(this.C2.getScaleX());
                                    }
                                }
                                ov6 ov6Var4 = jn8Var.c;
                                if (ov6Var4 != null) {
                                    f7 = ov6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f17 / min) / ho4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(k63Var.d * 1.0f, k63Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(m0c.C(k63Var.b, f15, min, 1.0f), m0c.C(k63Var.c, f16, min, 1.0f));
                                float f19 = k63Var.g + i4;
                                if (f19 > 180.0f) {
                                    f19 -= 360.0f;
                                }
                                matrix.preRotate(f19);
                            }
                            if (!this.g7.isEmpty() && (ov6Var2 = jn8Var.c) != null && ov6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, ho4.f(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.B4;
                            matrix.preTranslate((-imageReceiver4.N0) / f, (-imageReceiver4.O0) / f);
                            ImageReceiver imageReceiver5 = this.B4;
                            matrix.preScale(imageReceiver5.N0, imageReceiver5.O0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = xv6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                dsc a = ((dsc) obj3).a();
                                float f20 = a.c;
                                float f21 = a.d;
                                float f22 = a.f + f20;
                                float f23 = a.g + f21;
                                float f24 = M2;
                                float[] fArr = {f20, f21, f22, f21, f22, f23, f20, f23};
                                matrix.mapPoints(fArr);
                                String str6 = str5;
                                Matrix matrix2 = matrix;
                                ArrayList arrayList3 = arrayList2;
                                a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / f24;
                                float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / f24;
                                a.g = sqrt;
                                a.c = (((fArr[0] + fArr[4]) / f) / f24) - (a.f / f);
                                a.d = (((fArr[1] + fArr[5]) / f) / f24) - (sqrt / f);
                                a.v = 1.0f;
                                a.A = true;
                                if (xv6Var.w && (ov6Var = xv6Var.A) != null) {
                                    a.e = (float) (a.e - ((ov6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.a6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = fc7.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                M2 = f24;
                                matrix = matrix2;
                                arrayList2 = arrayList3;
                            }
                            fscVar = new fsc();
                            fscVar.I = true;
                            fscVar.k = 512;
                            fscVar.h = 512;
                            fscVar.l = 512;
                            fscVar.i = 512;
                            fscVar.G = arrayList;
                            long k = Utilities.k(xv6Var.t, 2999L, 800L);
                            fscVar.r = k;
                            fscVar.v = k;
                            fscVar.m = 200000;
                            fscVar.n = 30;
                            z5 = true;
                            fscVar.N = true;
                            fscVar.q = 262144L;
                            str = str5;
                        } else {
                            str = null;
                            z5 = true;
                        }
                        TLRPC.PhotoSize W = fu5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        uf4.I(znc.t0);
                        String file = uf4.M(W, "webp", z5, z5).toString();
                        if (fscVar != null) {
                            fscVar.o = file;
                        }
                        ArrayList arrayList4 = this.q5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.q5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.o5.d0;
                            if (str7 != null && sy3.g(str7) != null) {
                                this.q5.add(this.o5.d0);
                            } else {
                                ArrayList arrayList5 = this.q5;
                                if (str != null) {
                                    arrayList5.add(str);
                                } else {
                                    arrayList5.add("👍");
                                }
                            }
                        }
                        this.v2 = false;
                        fz2 e = fz2.e();
                        gfb gfbVar2 = this.o5;
                        ArrayList arrayList6 = this.q5;
                        fsc fscVar2 = fscVar;
                        cm8 cm8Var = new cm8(this, file, fscVar2, xv6Var, z, i, i2, z3);
                        bz2 bz2Var = e.U;
                        Activity X = bm.X(gfbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(cm8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = fscVar2;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new n83(), 0);
                            bm.r(bz2Var);
                            bm.h3(bz2Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                this.d.L(this.O4, l0, z, i, i2, z3);
            } else {
                this.d.c(l0);
            }
            if (this.P) {
                if (this.Q) {
                    bm.h3(new xk8(this, (byte) 5), 200L);
                } else {
                    C(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        fc7 fc7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.X6;
        if (!arrayList.isEmpty() && (i = this.P4) >= 0 && i < arrayList.size() && (fc7Var = (fc7) arrayList.get(this.P4)) != null) {
            if (this.m5 && (message = fc7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, qgc.D0())) {
                K1(fc7Var, t1(fc7Var), false, true);
            } else {
                K1(fc7Var, fc7Var.z, this.m5, true);
            }
        }
    }

    public final void H() {
        int p;
        int n;
        ov6 ov6Var;
        Bitmap m;
        if (this.M1 == null) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                bsc bscVar = (bsc) textureView;
                p = bscVar.getVideoWidth();
                n = bscVar.getVideoHeight();
                while (true) {
                    if (p <= 1280 && n <= 1280) {
                        break;
                    }
                    p /= 2;
                    n /= 2;
                }
            } else {
                p = this.B4.p();
                n = this.B4.n();
            }
            Bitmap bitmap = this.x4.getBitmap();
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(p, n, Bitmap.Config.ARGB_8888);
            }
            Bitmap bitmap2 = bitmap;
            int i = this.d2;
            jn8 jn8Var = this.W4;
            boolean z = true;
            if (i == 1) {
                ov6Var = new ov6();
                ov6Var.k = this.E1.i;
            } else {
                ov6Var = jn8Var.c;
            }
            ov6 ov6Var2 = ov6Var;
            r46 r46Var = new r46(this.h0, false, new mk8(this, (byte) 2));
            r46Var.f = true;
            r46Var.g = true;
            this.L1 = r46Var;
            if (this.t4 == 3) {
                z = false;
            }
            r46Var.b(z);
            Activity activity = this.E;
            int i2 = this.U;
            if (this.s1) {
                m = null;
            } else {
                m = this.B4.m();
            }
            sm8 sm8Var = new sm8(this, activity, activity, i2, bitmap2, m, this.B4.V, jn8Var.e, ov6Var2, new gk8(this, (byte) 11), this.w2);
            this.M1 = sm8Var;
            qm0 c = this.Z.c(sm8Var.D0, null, false);
            c.q(v7e.i(this.w2));
            sm8Var.setBlurredBackgroundDrawableForTools(c);
            this.f0.addView(this.M1.getView(), n6f.c(-1.0f, -1));
            this.M1.setOnDoneButtonClickedListener(new gk8(this, (byte) 12));
            this.M1.getCancelView().setOnClickListener(new hk8(this, (byte) 9));
            this.M1.q0(bm.M(126.0f));
            this.M1.setOffsetTranslationX(-bm.M(12.0f));
        }
    }

    public final void H0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.H0(int):void");
    }

    public final void H1(tu5 tu5Var) {
        String str;
        int i;
        TLRPC.User user;
        this.p2 = tu5Var;
        if (this.d2 == 1) {
            if (U2()) {
                this.o0.setVisibility(0);
                this.T0.setVisibility(8);
            } else {
                this.T0.setVisibility(0);
                this.o0.setVisibility(8);
            }
            if (tu5Var != null && (user = tu5Var.b) != null && tu5Var.c == 1 && this.p2.d) {
                boolean z = tu5Var.e;
                si8 si8Var = this.D1;
                String str2 = user.first_name;
                if (z) {
                    si8Var.setSubtitle(wi6.a0(null, null, 2131745096, str2));
                } else {
                    si8Var.setSubtitle(wi6.a0(null, null, 2131745097, str2));
                }
            } else {
                this.D1.setSubtitle(null);
            }
        }
        if (tu5Var != null) {
            if (tu5Var.c == 2) {
                if (tu5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743874;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743885;
                }
                Y1(wi6.M0(i, str));
            }
            if (tu5Var.e) {
                this.a8.setText(wi6.M0(2131745119, "SetCover"));
            }
            this.G.setBackground(null);
            this.G.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = p0c.ig;
        int z0 = z0(i);
        xk3 xk3Var = this.T0;
        if (xk3Var != null) {
            xk3Var.k();
            this.T0.invalidate();
        }
        CheckBox checkBox = this.O0;
        if (checkBox != null) {
            checkBox.c(z0(i), -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(z0, mode);
        ImageView imageView = this.Z0;
        if (imageView != null && imageView.getColorFilter() != null) {
            this.Z0.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView2 = this.a1;
        if (imageView2 != null && imageView2.getColorFilter() != null) {
            this.a1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView3 = this.d1;
        if (imageView3 != null && imageView3.getColorFilter() != null) {
            this.d1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView4 = this.c1;
        if (imageView4 != null && imageView4.getColorFilter() != null) {
            this.c1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView5 = this.b1;
        if (imageView5 != null && imageView5.getColorFilter() != null) {
            this.b1.setColorFilter(porterDuffColorFilter);
        }
        qc2 qc2Var = this.V0;
        if (qc2Var != null) {
            ((TextView) qc2Var.b).setTextColor(z0);
        }
        qc2 qc2Var2 = this.W7;
        if (qc2Var2 != null) {
            ((TextView) qc2Var2.b).setTextColor(z0);
        }
        sm8 sm8Var = this.M1;
        if (sm8Var != null) {
            sm8Var.updateColors();
        }
        jj8 jj8Var = this.J1;
        if (jj8Var != null) {
            ImageView imageView6 = jj8Var.C0;
            ImageView imageView7 = jj8Var.B0;
            ImageView imageView8 = jj8Var.A0;
            k0c k0cVar = jj8Var.J0;
            TextView textView = jj8Var.h0;
            if (textView != null) {
                textView.setTextColor(p0c.u0(i, k0cVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, k0cVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, k0cVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, k0cVar), mode));
            }
            jj8Var.e();
        }
        yl8 yl8Var = this.V1;
        if (yl8Var != null) {
            yl8Var.H(this.w2);
        }
        zl8 zl8Var = this.W1;
        if (zl8Var != null) {
            zl8Var.H(this.w2);
        }
        vl8 vl8Var = this.Z7;
        if (vl8Var != null) {
            vl8Var.invalidate();
        }
        vn8 vn8Var = this.p1;
        if (vn8Var != null) {
            int childCount = vn8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.p1.getChildAt(i2);
                if (childAt instanceof wj8) {
                    ((wj8) childAt).c.b(p0c.Q9, p0c.R9, p0c.P9);
                }
            }
        }
        ol8 ol8Var = this.U3;
        if (ol8Var != null) {
            ol8Var.N0(true);
        }
    }

    public final void I() {
        wn8 wn8Var = new wn8(this.f0.getContext(), this);
        this.i3 = wn8Var;
        this.f0.addView(wn8Var, n6f.e(-1, 48, 83));
        hm8 hm8Var = new hm8(this, (byte) 0);
        im8 im8Var = new im8(this, hm8Var);
        wb wbVar = new wb((byte) 27, this.f0.getContext(), this);
        this.r3 = wbVar;
        wbVar.setAccessibilityDelegate(im8Var);
        this.r3.setImportantForAccessibility(1);
        this.i3.addView(this.r3, n6f.c(-1.0f, -1));
        mtc mtcVar = new mtc(this.r3);
        this.q3 = mtcVar;
        mtcVar.z = bm.M(2.0f);
        mtc mtcVar2 = this.q3;
        mtcVar2.k = 872415231;
        mtcVar2.l = 872415231;
        mtcVar2.m = -1;
        mtcVar2.n = -1;
        mtcVar2.A = 1509949439;
        mtcVar2.j = hm8Var;
        km8 km8Var = new km8(this, this.f0.getContext(), new nk8(this));
        this.s3 = km8Var;
        km8Var.setAlpha(0.0f);
        this.f0.addView(this.s3, n6f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        xxa xxaVar = new xxa(this.f0.getContext());
        this.o3 = xxaVar;
        xxaVar.setTextColor(-1);
        this.o3.setGravity(53);
        this.o3.setTextSize(14);
        this.o3.setImportantForAccessibility(2);
        this.i3.addView(this.o3, n6f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.f0.getContext());
        this.p3 = imageView;
        imageView.setImageResource(2131232266);
        this.p3.setContentDescription(wi6.M0(2131754719, "AccExitFullscreen"));
        this.p3.setScaleType(ImageView.ScaleType.CENTER);
        this.p3.setBackground(p0c.d0(1090519039, 1, -1));
        this.p3.setVisibility(4);
        this.i3.addView(this.p3, n6f.e(48, 48, 53));
        this.p3.setOnClickListener(new wk8(this, (byte) 6));
    }

    public final void I0() {
        gfb gfbVar = this.o5;
        if (gfbVar == null || !gfbVar.W) {
            oj9 oj9Var = this.a0;
            if (oj9Var != null) {
                Iterator it = oj9Var.iterator();
                while (it.hasNext()) {
                    om0 om0Var = ((qm0) it.next()).h0;
                    if (om0Var != null) {
                        om0Var.h = true;
                    }
                }
            }
            oj9 oj9Var2 = this.b0;
            if (oj9Var2 != null) {
                Iterator it2 = oj9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            yl8 yl8Var = this.V1;
            if (yl8Var != null) {
                yl8Var.m();
            }
            zl8 zl8Var = this.W1;
            if (zl8Var != null) {
                zl8Var.m();
            }
            en8 en8Var = this.s5;
            if (en8Var != null) {
                en8Var.invalidate();
            }
            en8 en8Var2 = this.u5;
            if (en8Var2 != null) {
                en8Var2.invalidate();
            }
            en8 en8Var3 = this.v5;
            if (en8Var3 != null) {
                en8Var3.invalidate();
            }
            en8 en8Var4 = this.w5;
            if (en8Var4 != null) {
                en8Var4.invalidate();
            }
            en8 en8Var5 = this.x5;
            if (en8Var5 != null) {
                en8Var5.invalidate();
            }
            vl8 vl8Var = this.Z7;
            if (vl8Var != null && vl8Var.r0) {
                vl8Var.invalidate();
            }
            mn8 mn8Var = this.f0;
            if (mn8Var != null) {
                mn8Var.invalidate();
            }
        }
    }

    public final void I1(boolean z) {
        if (this.o2 != z) {
            this.o2 = z;
            this.R1.setLayerType(2, null);
            this.R1.getCurrentView().setLayerType(2, null);
            this.R1.getNextView().setLayerType(2, null);
        }
    }

    public final void I2(boolean z) {
        mn8 mn8Var;
        int i;
        if (this.d2 != 1 && (mn8Var = this.f0) != null) {
            if (!z) {
                if (mn8Var.getPaddingLeft() <= 0 && this.f0.getPaddingRight() <= 0) {
                    i = 1796;
                } else {
                    i = 5894;
                }
            } else {
                i = 1792;
            }
            this.f0.setSystemUiVisibility(i);
        }
    }

    public final void J(zv6 zv6Var) {
        fn0 fn0Var;
        if (this.C2 == null) {
            om8 om8Var = new om8((byte) 0, this.E, this);
            this.z2 = om8Var;
            om8Var.setWillNotDraw(false);
            this.z2.setVisibility(4);
            this.f0.addView(this.z2, 0, n6f.e(-1, -1, 17));
            this.E2 = false;
            if (this.g7.isEmpty()) {
                if (this.b && this.T2 == null) {
                    this.D2 = new SurfaceView(this.E);
                    this.E2 = true;
                } else {
                    this.C2 = new TextureView(this.E);
                }
            } else {
                bsc bscVar = new bsc(this.G2, this.E);
                this.c0.e();
                an0 an0Var = this.c0;
                bscVar.s = an0Var;
                oj4 oj4Var = bscVar.b;
                if (oj4Var != null && (fn0Var = oj4Var.J) != null) {
                    an0 an0Var2 = fn0Var.t;
                    if (an0Var2 != null && an0Var2.m != null) {
                        an0Var2.m = null;
                    }
                    fn0Var.t = an0Var;
                    if (an0Var != null && an0Var.m != fn0Var) {
                        an0Var.m = fn0Var;
                        an0Var.d();
                    }
                }
                if (zv6Var != null) {
                    bscVar.setDelegate(new sk8(zv6Var, (byte) 0));
                }
                this.C2 = bscVar;
            }
            SurfaceTexture surfaceTexture = this.T2;
            if (surfaceTexture != null) {
                this.C2.setSurfaceTexture(surfaceTexture);
                this.H3 = true;
                this.I3 = true;
                this.T2 = null;
            }
            TextureView textureView = this.C2;
            if (textureView != null) {
                textureView.setPivotX(0.0f);
                this.C2.setPivotY(0.0f);
                this.C2.setOpaque(false);
                this.z2.addView(this.C2, n6f.e(-1, -1, 17));
            } else {
                this.z2.addView(this.D2, n6f.e(-1, -1, 17));
            }
            ln8 ln8Var = new ln8(this.E, this);
            this.F2 = ln8Var;
            ln8Var.setPivotX(0.0f);
            this.F2.setPivotY(0.0f);
            this.F2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.z2.addView(this.F2, n6f.e(-1, -1, 17));
            if (this.d2 == 1) {
                View view = new View(this.E);
                this.A2 = view;
                view.setBackgroundColor(-1);
                this.A2.setAlpha(0.0f);
                this.z2.addView(this.A2, n6f.e(-1, -1, 17));
            }
        }
    }

    public final void J0() {
        zo8 zo8Var = this.W8;
        if (zo8Var != null) {
            zo8Var.e();
        }
    }

    public final void J1() {
        bsc bscVar;
        bsc bscVar2;
        if (!this.h2 && this.d2 == 1) {
            if (!this.s1 || ((bscVar2 = (bsc) this.C2) != null && bscVar2.getVideoWidth() > 0 && bscVar2.getVideoHeight() > 0)) {
                this.h2 = true;
                Bitmap m = this.B4.m();
                int i = this.B4.V;
                if (m == null) {
                    m = this.i0.getBitmap();
                    i = this.i0.getOrientation();
                }
                Bitmap bitmap = m;
                int i2 = i;
                if (bitmap != null || this.C2 != null) {
                    si8 si8Var = this.D1;
                    if (this.s1) {
                        bscVar = (bsc) this.C2;
                    } else {
                        bscVar = null;
                    }
                    si8Var.b(bitmap, i2, false, false, this.E1, bscVar, this.W4.c);
                }
            }
        }
    }

    public final void J2(float f) {
        int i0;
        int g0;
        boolean z;
        View view;
        om8 om8Var = this.z2;
        if (om8Var != null && om8Var.getVisibility() == 0 && this.H3) {
            if (this.E2) {
                view = this.D2;
            } else {
                view = this.C2;
            }
            f *= Math.min(i0(this.t4) / view.getMeasuredWidth(), B0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.B4;
        float f2 = imageReceiver.N0;
        float f3 = imageReceiver.O0;
        ov6 ov6Var = this.W4.c;
        if (ov6Var != null) {
            f2 *= ov6Var.e;
            f3 *= ov6Var.f;
        }
        if (this.d2 == 11) {
            i0 = (int) (f2 * f);
        } else {
            i0 = ((int) ((f2 * f) - i0(this.t4))) / 2;
        }
        if (this.d2 == 11) {
            g0 = (int) (f3 * f);
        } else {
            g0 = ((int) ((f3 * f) - g0())) / 2;
        }
        float f4 = 0.0f;
        if (i0 > 0) {
            this.D6 = -i0;
            this.E6 = i0;
        } else {
            this.E6 = 0.0f;
            this.D6 = 0.0f;
        }
        if (g0 > 0) {
            this.F6 = -g0;
            this.G6 = g0;
        } else {
            this.G6 = 0.0f;
            this.F6 = 0.0f;
        }
        sm8 sm8Var = this.M1;
        if (sm8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = sm8Var.Y0;
            boolean z2 = !z;
            if (sm8Var.E1 != z2) {
                sm8Var.E1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                vu8.u(animate.alpha(f4), a73.h, 240L);
            }
        }
    }

    public final boolean K() {
        boolean z = false;
        if (this.o6 != null || this.D1 == null) {
            return false;
        }
        this.f6 = 1.0f;
        this.m6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.o6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f));
        this.o6.setDuration(250L);
        this.o6.setInterpolator(a73.f);
        this.o6.addListener(new gm8(this, (byte) 0));
        this.o6.start();
        p63 p63Var = this.D1.b.M;
        if (p63Var != null) {
            z = p63Var.j;
        }
        return !z;
    }

    public final boolean K0() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.F.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            zf4.g(e, true);
            return false;
        }
    }

    public final void K1(fc7 fc7Var, CharSequence charSequence, boolean z, boolean z2) {
        TextView currentView;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        TLRPC.Message message;
        ViewGroup viewGroup;
        SpannableStringBuilder cloneSpans = bn.cloneSpans(charSequence, 3);
        g2(this.Q4, z2);
        if (!this.Q4) {
            boolean z8 = true;
            if (this.d2 != 1) {
                this.V1.setVisibility(8);
                this.W1.setVisibility(8);
                if (this.j2) {
                    if (this.R1.getParent() != this.Q0) {
                        FrameLayout frameLayout = this.a2;
                        if (frameLayout != null) {
                            frameLayout.removeView(this.R1);
                        }
                        this.R1.setMeasureAllChildren(false);
                        this.Q0.addView(this.R1, n6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.U1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.f0.getContext());
                        this.a2 = frameLayout2;
                        this.R1.setContainer(frameLayout2);
                        tm8 tm8Var = new tm8(this, this.f0.getContext(), this.R1, this.a2, (byte) 0);
                        this.U1 = tm8Var;
                        this.R1.setScrollView(tm8Var);
                        this.a2.setClipChildren(false);
                        this.U1.addView(this.a2, new ViewGroup.LayoutParams(-1, -2));
                        this.f0.addView(this.U1, n6f.e(-1, -1, 80));
                    }
                    if (this.R1.getParent() != this.a2) {
                        this.Q0.removeView(this.R1);
                        this.R1.setMeasureAllChildren(true);
                        this.a2.addView(this.R1, -1, -2);
                        this.s3.bringToFront();
                    }
                    if (fc7Var != null && fc7Var.A4()) {
                        if (this.S1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.F);
                            this.S1 = frameLayout3;
                            frameLayout3.setBackground(p0c.X(620756991, 369098751, 8, 8));
                            bdf.b(this.S1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.F);
                            this.T1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.T1.setTextColor(-1);
                            this.T1.setTypeface(bm.o());
                            this.S1.addView(this.T1, n6f.e(-2, -2, 17));
                            this.S1.setOnClickListener(new hk8(this, (byte) 4));
                        }
                        bm.F2(this.S1);
                        this.T1.setText(fc7Var.Y0);
                        this.a2.addView(this.S1, n6f.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.R1.setPadding(0, 0, 0, bm.M(64.0f));
                        this.S1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.S1;
                        if (frameLayout4 != null) {
                            bm.F2(frameLayout4);
                            this.R1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.R1.getCurrentView().getText());
                in8 in8Var = this.R1;
                if (z2) {
                    currentView = in8Var.getNextView();
                } else {
                    currentView = in8Var.getCurrentView();
                }
                if (this.s1) {
                    if (currentView.getMaxLines() != 1) {
                        this.R1.getCurrentView().setMaxLines(1);
                        this.R1.getNextView().setMaxLines(1);
                        this.R1.getCurrentView().setSingleLine(true);
                        this.R1.getNextView().setSingleLine(true);
                        TextView currentView2 = this.R1.getCurrentView();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        currentView2.setEllipsize(truncateAt);
                        this.R1.getNextView().setEllipsize(truncateAt);
                    }
                } else {
                    int maxLines = currentView.getMaxLines();
                    if (maxLines == 1) {
                        this.R1.getCurrentView().setSingleLine(false);
                        this.R1.getNextView().setSingleLine(false);
                    }
                    if (this.j2) {
                        Point point = bm.q;
                        if (point.x > point.y) {
                            i = 5;
                        } else {
                            i = 10;
                        }
                    } else {
                        i = Integer.MAX_VALUE;
                    }
                    if (maxLines != i) {
                        this.R1.getCurrentView().setMaxLines(i);
                        this.R1.getNextView().setMaxLines(i);
                        this.R1.getCurrentView().setEllipsize(null);
                        this.R1.getNextView().setEllipsize(null);
                    }
                }
                currentView.setScrollX(0);
                boolean z9 = this.j2;
                if (!z9 && z2 && isEmpty) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.n2 = z3;
                if (!z9) {
                    this.U1.l0 = false;
                }
                if (z2) {
                    if (z9) {
                        viewGroup = this.Q0;
                    } else {
                        viewGroup = this.U1;
                    }
                    TransitionManager.endTransitions(viewGroup);
                    if (this.j2) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        transitionSet.addTransition(new ChangeBounds());
                        transitionSet.addTransition(new Fade(2));
                        transitionSet.addTransition(new Fade(1));
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(this.Q0, transitionSet);
                    } else {
                        TransitionSet duration = new TransitionSet().addTransition(new um8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new um8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.U1.l0 = true;
                            duration.addTransition(new wm8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.R1);
                        }
                        TransitionManager.beginDelayedTransition(this.U1, duration);
                    }
                    z4 = true;
                } else {
                    this.R1.getCurrentView().setText((CharSequence) null);
                    tm8 tm8Var2 = this.U1;
                    if (tm8Var2 != null) {
                        tm8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    p0c.H(null, true);
                    if (fc7Var == null || !this.m5 || (message = fc7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, qgc.D0())) {
                        if (fc7Var != null && !fc7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            fc7Var.c(spannableString, true, false);
                            if (fc7.V4(fc7Var.k)) {
                                fc7.h(fc7Var.Y3(), spannableString, false, 3, (int) fc7Var.P0(), false);
                            }
                            cloneSpans = sy3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = sy3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (fc7Var != null && fc7Var.A4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(fc7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) fc7Var.S0);
                            spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new cn8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.R1.setTag(cloneSpans);
                    try {
                        in8 in8Var2 = this.R1;
                        if (this.q2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        in8Var2.a(cloneSpans, z2, z7);
                        tm8 tm8Var3 = this.U1;
                        if (tm8Var3 != null) {
                            tm8Var3.H(tm8Var3.getWidth(), tm8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.K && (!this.s1 || this.Q0.getVisibility() == 0 || this.j7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    in8 in8Var3 = this.R1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    in8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.j2;
                    in8 in8Var4 = this.R1;
                    if (z10) {
                        in8Var4.a(wi6.M0(2131754447, "AddCaption"), z2, false);
                        this.R1.getCurrentView().setTextColor(-1291845633);
                        this.R1.setTag("empty");
                        this.R1.setVisibility(0);
                    } else {
                        in8Var4.a(null, z2, false);
                        this.R1.getCurrentView().setTextColor(-1);
                        in8 in8Var5 = this.R1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        in8Var5.b(4, z5);
                        this.R1.setTag(null);
                    }
                }
                if (this.R1.getCurrentView() instanceof hn8) {
                    ((hn8) this.R1.getCurrentView()).setLoading(z);
                }
                if (isEmpty || !z) {
                    z8 = false;
                }
                this.q2 = z8;
                return;
            }
        }
        d0().setText(cloneSpans);
        this.R1.setVisibility(8);
    }

    public final void K2() {
        boolean z;
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            ctcVar.s0(z);
        }
        boolean z2 = this.r8;
        e7 e7Var = this.f1;
        if (!z2) {
            e7Var.setEnabled(false);
            this.f1.setClickable(false);
            this.f1.animate().alpha(0.5f).setDuration(180L).start();
            this.Z7.setMode(0);
            return;
        }
        e7Var.setEnabled(true);
        this.f1.setClickable(true);
        this.f1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.e4 == null) {
                this.N.a(wi6.M0(2131744834, "SoundMuted"), true);
            }
            lr7 lr7Var = this.e1;
            lr7Var.e = true;
            lr7Var.invalidateSelf();
            if (this.k1.getTag() != null) {
                this.k1.setAlpha(0.5f);
                this.k1.setEnabled(false);
            }
            int i = this.d2;
            vl8 vl8Var = this.Z7;
            if (i == 1) {
                vl8Var.setMaxProgressDiff(9600.0f / this.p8);
                this.Z7.setMode(1);
                Q2();
                return;
            }
            vl8Var.setMaxProgressDiff(1.0f);
            this.Z7.setMode(0);
            return;
        }
        this.N.a(this.K8, true);
        lr7 lr7Var2 = this.e1;
        lr7Var2.e = false;
        lr7Var2.invalidateSelf();
        if (this.k1.getTag() != null) {
            this.k1.setAlpha(1.0f);
            this.k1.setEnabled(true);
        }
        this.Z7.setMaxProgressDiff(1.0f);
        this.Z7.setMode(0);
    }

    public final boolean L(float f, boolean z, Runnable runnable) {
        si8 si8Var;
        float f2;
        if (this.o6 == null && (si8Var = this.D1) != null) {
            si8Var.b.i();
            this.a6 = 0.0f;
            this.e6 = 0.0f + f;
            if (z) {
                this.f6 = 1.0f;
            }
            this.m6 = System.currentTimeMillis();
            this.o6 = new AnimatorSet();
            if (this.d2 == 1) {
                this.d6 = 1.0f;
                this.Z5 = 1.0f;
            } else {
                ImageReceiver imageReceiver = this.B4;
                if (imageReceiver != null) {
                    int p = imageReceiver.p();
                    int n = this.B4.n();
                    if (Math.abs((((int) this.D1.b.getStateOrientation()) / 90) % 2) == 1) {
                        n = p;
                        p = n;
                    }
                    ov6 ov6Var = this.W4.c;
                    if (ov6Var != null) {
                        p = (int) (p * ov6Var.e);
                        n = (int) (n * ov6Var.f);
                    }
                    float f3 = p;
                    float f4 = n;
                    float min = Math.min(i0(1) / f3, f0(1, false) / f4);
                    if (Math.abs((f / 90.0f) % 2.0f) == 1.0f) {
                        f2 = Math.min(i0(1) / f4, f0(1, false) / f3);
                    } else {
                        f2 = min;
                    }
                    this.d6 = f2 / min;
                }
            }
            if (this.d2 == 11) {
                this.Z5 = A1(false) * this.Z5;
                this.d6 = A1(false) * this.d6;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new gz1(this, f, this.D1.c.getRotation(), (byte) 7));
            this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat);
            this.o6.setDuration(250L);
            this.o6.setInterpolator(a73.f);
            this.o6.addListener(new ko4(this, f, runnable, (byte) 3));
            this.o6.start();
            if (Math.abs(this.D1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean L0() {
        ed1 d0 = d0();
        if (d0 != null) {
            if (d0.M.c() || d0.f.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L1(int i) {
        M1(true, false, false, i);
    }

    public final void L2(float f, float f2, float f3, float f4) {
        float f5 = f - (f3 / 2.0f);
        float f6 = f2 - (f4 / 2.0f);
        boolean z = this.b9;
        RectF rectF = this.a9;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.b9 = true;
            if (this.W8 != null && !this.c9) {
                this.c9 = true;
                bm.h3(this.d9, 150L);
            }
        }
    }

    public final void M() {
        if (this.E != null && this.h0 != null) {
            zo8 zo8Var = this.W8;
            if (zo8Var != null) {
                this.W8 = null;
                zo8Var.b();
            }
            xcd xcdVar = this.J7;
            if (xcdVar != null) {
                xcdVar.a();
                this.J7 = null;
            }
            ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
            x1(false);
            try {
                if (this.h0.getParent() != null) {
                    ((WindowManager) this.E.getSystemService("window")).removeViewImmediate(this.h0);
                    b1();
                }
                this.h0 = null;
            } catch (Exception e) {
                zf4.g(e, true);
            }
            iu5 iu5Var = this.i5;
            if (iu5Var != null) {
                iu5Var.a();
                this.i5 = null;
            }
            this.i0.setImageBitmap(null);
            if (this == m9) {
                m9 = null;
            } else {
                l9 = null;
            }
            b1();
        }
    }

    public final boolean M0() {
        int i;
        if (this.h7 != null && (i = this.O4) >= 0) {
            ArrayList arrayList = this.e7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.O4);
                gu5 gu5Var = (gu5) this.Z6.get(this.O4);
                if (photo instanceof TLRPC.TL_photoEmpty) {
                    photo = null;
                }
                if (photo != null) {
                    int size = photo.sizes.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        TLRPC.FileLocation fileLocation = photo.sizes.get(i2).location;
                        if (fileLocation != null) {
                            int i3 = fileLocation.local_id;
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = this.h7.f;
                            if (i3 == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                return true;
                            }
                        }
                    }
                } else if (gu5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = gu5Var.f;
                    int i4 = tL_fileLocationToBeDeprecated2.local_id;
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = this.h7.f;
                    if (i4 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated2.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void M1(boolean r43, boolean r44, boolean r45, int r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.M1(boolean, boolean, boolean, int):void");
    }

    public final void M2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.M2():void");
    }

    public final void N() {
        if (this.B4.l() == null && !this.g7.isEmpty() && this.d2 != 1) {
            String str = this.B4.R;
            String str2 = this.w4;
            if (str2 == null || !str2.equals(str)) {
                this.v4 = (byte) 0;
                iu5 o = this.B4.o();
                int i = this.B4.V;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new cb6(this, o, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean N0(nn8 nn8Var) {
        if (nn8Var != null) {
            Object g = nn8Var.g();
            if (g instanceof fc7) {
                fc7 fc7Var = (fc7) g;
                if (fc7Var.k != null) {
                    if (pk7.u1(this.U).F2(fc7.E0(fc7Var.k)) || fc7Var.k.noforwards || fc7Var.D2()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void N1() {
        if (this.m4 == 0) {
            O1(this.B4, this.O4, null);
            P1(this.O4, this.x4);
            O1(this.C4, this.O4 + 1, this.G1);
            P1(this.O4 + 1, this.z4);
            O1(this.A4, this.O4 - 1, this.F1);
            P1(this.O4 - 1, this.y4);
        }
    }

    public final void N2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N2(int, boolean):void");
    }

    public final void O() {
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.g8)), this.f8);
        edit.commit();
        T2();
        Q2();
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.k63 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, k63):void");
    }

    public final void O2() {
        zsc zscVar;
        zsc zscVar2;
        int i;
        int i2;
        String str;
        zsc zscVar3;
        zsc Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        fc7 fc7Var;
        ctc ctcVar;
        zsc zscVar4;
        int i3;
        zsc zscVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.m7 == null && this.V4 == null && this.U4 != null) {
            M2();
        }
        ctc ctcVar2 = this.G2;
        String str12 = "";
        if (ctcVar2 != null && ctcVar2.Y() > 1) {
            this.u0.setRightIcon(2131232073);
            this.J0.setVisibility(8);
            this.y0.setVisibility(0);
            ctc ctcVar3 = this.G2;
            int T = ctcVar3.T();
            if (T >= 0 && T < ctcVar3.Y()) {
                zscVar = ctcVar3.Z(T);
            } else {
                zscVar = null;
            }
            int T2 = this.G2.T();
            int Y = this.G2.Y() + 1;
            ArrayList arrayList2 = this.z0;
            String str13 = ", ";
            String str14 = "\n";
            String str15 = "x";
            if (Y != arrayList2.size()) {
                this.y0.removeAllViews();
                arrayList2.clear();
                TextView textView = new TextView(this.F);
                textView.setText(wi6.M0(2131746045, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(16.0f), bm.M(9.0f), bm.M(16.0f), bm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.y0.addView(textView, n6f.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.G2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131746047, null));
                        if (i5 == this.G2.g0 && zscVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (hqa.O0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(zscVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(zscVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(zscVar.b())).append((CharSequence) "p");
                            }
                            zscVar4 = zscVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(p0c.p1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            zscVar5 = zscVar4;
                        } else {
                            zscVar4 = zscVar;
                            i3 = T2;
                            zscVar5 = null;
                        }
                    } else {
                        zscVar4 = zscVar;
                        i3 = T2;
                        zsc Z2 = this.G2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746044, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746054, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746056, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746059, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746049, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746050, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746051, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746052, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) wi6.M0(2131746057, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (hqa.O0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(p0c.p1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        zscVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.y0, 0, spannableStringBuilder, true, this.v7);
                    if (hqa.O0 && zscVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = zscVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            btc btcVar = (btc) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(btcVar.m)) {
                                sb.append(btcVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(bm.j0(btcVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(bm.j0((long) btcVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (btcVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (btcVar.b()) {
                                str11 = "!";
                            } else {
                                str11 = " ";
                            }
                            sb.append(str11);
                            str13 = str16;
                            arrayList3 = arrayList4;
                            i6 = i7;
                            size = i8;
                            str14 = str17;
                        }
                        str8 = str13;
                        str9 = str14;
                        c.setSubtext(sb.toString());
                    } else {
                        str8 = str13;
                        str9 = str14;
                        c.setSubtext("");
                    }
                    if (i5 == this.G2.g0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c.setChecked(z2);
                    c.d(-328966, -328966);
                    c.setVisibility(0);
                    c.setOnClickListener(new View.OnClickListener(this) {
                        public final PhotoViewer b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i10 = i5;
                            PhotoViewer photoViewer = this.b;
                            switch (b) {
                                case 0:
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    photoViewer.w(i10);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    photoViewer.w(i10);
                                    return;
                            }
                        }
                    });
                    c.setSelectorColor(268435455);
                    arrayList2.add(c);
                    i5++;
                    str13 = str8;
                    T2 = i3;
                    str14 = str9;
                    zscVar = zscVar4;
                    i4 = -1;
                }
                zscVar2 = zscVar;
                i = T2;
                l8 l8Var = new l8(p0c.B8, this.w2, this.F);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.y0.addView(l8Var, n6f.o(-1, 8));
            } else {
                zscVar2 = zscVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.G2.Y()) {
                    int i11 = i10 + 1;
                    c8 c8Var = (c8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) wi6.M0(2131746047, null));
                        if (i10 == this.G2.g0 && zscVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (hqa.O0) {
                                zscVar3 = zscVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(zscVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(zscVar3.c));
                            } else {
                                zscVar3 = zscVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(zscVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(p0c.p1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = zscVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            zscVar3 = zscVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        zscVar3 = zscVar2;
                        Z = this.G2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746044, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746054, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746056, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746059, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746049, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746050, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746051, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746052, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) wi6.M0(2131746057, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (hqa.O0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(p0c.p1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (hqa.O0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            btc btcVar2 = (btc) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(btcVar2.m)) {
                                sb3.append(btcVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(bm.j0(btcVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(bm.j0((long) btcVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (btcVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (btcVar2.b()) {
                                str7 = "!";
                            } else {
                                str7 = " ";
                            }
                            sb3.append(str7);
                            arrayList2 = arrayList7;
                            size2 = i14;
                            i12 = i13;
                            arrayList5 = arrayList6;
                            str19 = str20;
                            str = str5;
                        }
                        arrayList = arrayList2;
                        str3 = str;
                        str4 = str19;
                        c8Var.setSubtext(sb3.toString());
                    } else {
                        arrayList = arrayList2;
                        str3 = str;
                        str4 = str19;
                        c8Var.setSubtext("");
                    }
                    if (i10 == this.G2.g0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c8Var.setChecked(z);
                    c8Var.setOnClickListener(new View.OnClickListener(this) {
                        public final PhotoViewer b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r3;
                            int i102 = i10;
                            PhotoViewer photoViewer = this.b;
                            switch (b) {
                                case 0:
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    photoViewer.w(i102);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    photoViewer.w(i102);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    zscVar2 = zscVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            zsc zscVar6 = zscVar2;
            if (zscVar6 != null) {
                if (zscVar6.b() >= 2000) {
                    str12 = wi6.M0(2131746053, null);
                } else if (zscVar6.b() >= 1000) {
                    str12 = wi6.M0(2131746058, null);
                } else if (zscVar6.b() >= 700) {
                    str12 = wi6.M0(2131746048, null);
                } else {
                    str12 = zscVar6.b() + "p";
                }
            }
            this.x0.g.t(str12, true, true);
            km8 km8Var = this.s3;
            if (km8Var != null && (fc7Var = this.S4) != null && (ctcVar = this.G2) != null) {
                km8Var.c(fc7Var, ctcVar);
            }
            if (this.u7 != i) {
                try {
                    gp.b(0);
                    if (vj2.K().N()) {
                        vj2.K().a0(k0());
                    }
                    ctc ctcVar4 = this.G2;
                    if (ctcVar4 != null) {
                        gp.z(ctcVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            return;
        }
        this.y0.setVisibility(8);
        this.J0.setVisibility(0);
        this.u0.setRightIcon(0);
        this.x0.g.t("", true, true);
        this.u7 = -1;
    }

    public final void P() {
        i96 i96Var = this.s7;
        if (i96Var != null) {
            i96Var.a();
            this.s7 = null;
        }
        i96 i96Var2 = this.c2;
        if (i96Var2 != null) {
            i96Var2.a();
            this.c2 = null;
        }
        try {
            if (this.h0.getParent() != null) {
                ((WindowManager) this.E.getSystemService("window")).removeView(this.h0);
                b1();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void P1(int i, y78 y78Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (y78Var != null) {
            y78Var.a();
            y78Var.setVisibility(8);
            if (!this.g7.isEmpty() && i >= 0 && i < this.g7.size()) {
                Object obj = this.g7.get(i);
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    z = xv6Var.b;
                    str = xv6Var.j;
                    arrayList = xv6Var.p;
                } else {
                    if (obj instanceof bw6) {
                        bw6 bw6Var = (bw6) obj;
                        str = bw6Var.j;
                        arrayList = bw6Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                y78Var.setVisibility(0);
                if (this.d2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y78Var.b(arrayList, z, false, z2);
                if (str != null) {
                    y78Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(y78Var.a);
                    y78Var.d = bitmapDrawable;
                    y78Var.setBackground(bitmapDrawable);
                    return;
                }
                y78Var.a = null;
                y78Var.d = null;
                y78Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        long j;
        int G;
        fc7 fc7Var;
        qn8 qn8Var = this.d;
        if (qn8Var != null) {
            int G2 = qn8Var.G();
            this.P0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.T0 != null) {
                qn8 qn8Var2 = this.d;
                long j2 = 0;
                if (qn8Var2 != null) {
                    j = qn8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (fc7Var = this.S4) != null) {
                    j = fc7.E0(fc7Var.k);
                }
                xk3 xk3Var = this.T0;
                qn8 qn8Var3 = this.d;
                if (qn8Var3 == null || !qn8Var3.p() || this.d.v()) {
                    j2 = pk7.u1(this.U).O1(j);
                }
                qn8 qn8Var4 = this.d;
                if (qn8Var4 == null) {
                    G = 1;
                } else {
                    G = qn8Var4.G();
                }
                xk3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void Q(android.graphics.Canvas r50, defpackage.en0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, en0, int, int, boolean, boolean, boolean):void");
    }

    public final void Q1(boolean r50, boolean r51, boolean r52, int r53) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q1(boolean, boolean, boolean, int):void");
    }

    public final void Q2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q2():void");
    }

    public final void R(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.R(android.graphics.Canvas, float, float):void");
    }

    public final void R1(float f, View view, boolean z, boolean z2) {
        float f2;
        HashMap hashMap = this.L0;
        Boolean bool = (Boolean) hashMap.get(view);
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        hashMap.put(view, Boolean.valueOf(z));
        view.animate().cancel();
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float f3 = f2 * f;
        int i = 0;
        if (z2 && bool != null) {
            if (z) {
                view.setVisibility(0);
            }
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new ek8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new kz6(this, z, view, (byte) 12)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        view.setAlpha(f3);
        E2();
    }

    public final void R2() {
        String X;
        String X2;
        int[] iArr = this.m3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.n3;
        Arrays.fill(iArr2, 0);
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            long max = Math.max(0L, ctcVar.S());
            long max2 = Math.max(0L, this.G2.U());
            if (!this.I8 && this.Y7.getVisibility() == 0) {
                max2 = (this.Z7.getRightProgress() - this.Z7.getLeftProgress()) * ((float) max2);
                max = ((float) max) - (this.Z7.getLeftProgress() * ((float) max2));
                if (max > max2) {
                    max = max2;
                }
            }
            long j = max / 1000;
            long j2 = max2 / 1000;
            iArr[0] = (int) (j / 60);
            iArr[1] = (int) (j % 60);
            iArr2[0] = (int) (j2 / 60);
            iArr2[1] = (int) (j2 % 60);
        } else {
            ym8 ym8Var = this.g0;
            if (ym8Var != null && ym8Var.y) {
                long max3 = Math.max(0, ym8Var.getCurrentPosition());
                long max4 = Math.max(0, this.g0.getVideoDuration());
                if (!this.I8 && this.Y7.getVisibility() == 0) {
                    max4 = (this.Z7.getRightProgress() - this.Z7.getLeftProgress()) * ((float) max4);
                    max3 = ((float) max3) - (this.Z7.getLeftProgress() * ((float) max4));
                    if (max3 > max4) {
                        max3 = max4;
                    }
                }
                long j3 = max3 / 1000;
                long j4 = max4 / 1000;
                iArr[0] = (int) (j3 / 60);
                iArr[1] = (int) (j3 % 60);
                iArr2[0] = (int) (j4 / 60);
                iArr2[1] = (int) (j4 % 60);
            }
        }
        int i = iArr[0];
        if (i >= 60) {
            X = Y(i / 60, i % 60, iArr[1]);
        } else {
            X = X(i, iArr[1]);
        }
        int i2 = iArr2[0];
        if (i2 >= 60) {
            X2 = Y(i2 / 60, i2 % 60, iArr2[1]);
        } else {
            X2 = X(i2, iArr2[1]);
        }
        this.o3.l(X + " / " + X2, false);
        if (!Objects.equals(this.j3, X2)) {
            this.j3 = X2;
            this.i3.requestLayout();
        }
    }

    public final void S(Canvas canvas) {
        boolean z;
        float e;
        int i;
        if (this.R4) {
            if (!hqa.X) {
                e = 1.0f;
            } else {
                byte b = this.m4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                e = this.L8.e(z);
            }
            if (e <= 0.0f) {
                return;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (bm.m * 1.5f));
            int height = this.Q0.getHeight() + bm.n;
            if (this.V1.getVisibility() == 0) {
                i = bm.M(20.0f) + (this.V1.getEditTextHeightClosedKeyboard() / 2);
            } else {
                i = 0;
            }
            int i2 = height + i;
            if (this.N7 == null) {
                this.N7 = new Path();
                Paint paint = new Paint(1);
                this.O7 = paint;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint.setXfermode(new PorterDuffXfermode(mode));
                Paint paint2 = new Paint(1);
                this.P7 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(mode));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.Q7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
                this.R7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
                this.S7 = new Matrix();
                this.T7 = new Matrix();
                this.O7.setShader(this.Q7);
                this.P7.setShader(this.R7);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f0.getWidth(), this.f0.getHeight() + bm.n, (int) (e * (this.M0.getAlpha() - 127) * 2.007874f), 31);
            this.N7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.N7.addRect(0.0f, 0.0f, this.f0.getWidth(), f, direction);
            this.N7.addRect(0.0f, (this.f0.getHeight() + bm.n) - i2, this.f0.getWidth(), this.f0.getHeight() + bm.n, direction);
            canvas.clipPath(this.N7);
            canvas.drawColor(-16777216);
            Q(canvas, this.d0, 0, 0, true, true, false);
            canvas.save();
            this.S7.reset();
            this.S7.postScale(1.0f, f / 16.0f);
            this.Q7.setLocalMatrix(this.S7);
            this.O7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.f0.getWidth(), f, this.O7);
            this.T7.reset();
            this.T7.postScale(1.0f, i2 / 16.0f);
            this.T7.postTranslate(0.0f, (this.f0.getHeight() - i2) + bm.n);
            this.R7.setLocalMatrix(this.T7);
            this.P7.setAlpha(187);
            canvas.drawRect(0.0f, (this.f0.getHeight() + bm.n) - i2, this.f0.getWidth(), this.f0.getHeight() + bm.n, this.P7);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void S1(View view, boolean z, boolean z2) {
        R1(1.0f, view, z, z2);
    }

    public final void S2() {
        int i;
        mtc mtcVar = this.q3;
        if (mtcVar.f) {
            i = mtcVar.d;
        } else {
            i = mtcVar.b;
        }
        int M = (bm.M(2.0f) + ((mtc.S / 2) + i)) - (this.s3.getMeasuredWidth() / 2);
        int M2 = bm.M(10.0f);
        int measuredWidth = (this.i3.getMeasuredWidth() - bm.M(10.0f)) - (this.s3.getMeasuredWidth() / 2);
        km8 km8Var = this.s3;
        if (M < M2) {
            km8Var.setPivotX(Utilities.i((km8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.s3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            km8Var.setPivotX(Utilities.i((km8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.s3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            km8Var.setPivotX(km8Var.getMeasuredWidth() / 2.0f);
        }
        this.s3.setTranslationX(M);
    }

    public final void T(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.T(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void T1(boolean z, boolean z2) {
        if (this.s0.getVisibility() != 0) {
            this.x0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.u1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.u1 - 1.0f) == 0.001f ? 0 : -1));
            oj2 oj2Var = this.x0;
            if (i < 0) {
                oj2Var.f.t("", z, true);
            } else {
                oj2Var.f.t(p0b.a(this.u1).concat("x"), z, true);
            }
        }
        this.s0.e(z, this.u1);
        d1c d1cVar = this.J0;
        float f = this.u1;
        c8[] c8VarArr = (c8[]) d1cVar.b;
        for (int i2 = 0; i2 < c8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                c8VarArr[i2].d(-9718023, -9718023);
            } else {
                c8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void T2() {
        int r;
        if (this.g8 > 0) {
            if (this.f8 >= this.g8) {
                this.f8 = this.g8 - 1;
            }
            if (this.d2 == 1) {
                float max = Math.max(800.0f / this.j8, 800.0f / this.k8);
                this.l8 = Math.round((this.j8 * max) / 2.0f) << 1;
                this.m8 = Math.round((this.k8 * max) / 2.0f) << 1;
            } else {
                Size h = h();
                this.l8 = h.getWidth();
                this.m8 = h.getHeight();
            }
            if (this.n8 != 0) {
                if (this.d2 == 1) {
                    this.n8 = 1560000;
                    r = this.n8;
                } else if (this.l8 == this.j8 && this.m8 == this.k8) {
                    this.n8 = this.o8;
                    r = MediaController.r(this.l8, this.m8, this.n8, false);
                } else {
                    this.n8 = MediaController.O(this.k8, this.j8, this.o8, this.m8, this.l8);
                    r = MediaController.r(this.l8, this.m8, this.n8, false);
                }
                this.y8 = ((r / 8) * this.p8) / 1000.0f;
            }
        }
    }

    public final boolean U0() {
        if (this.I4 && V0() && this.d2 != 1) {
            return true;
        }
        return false;
    }

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, k0c k0cVar) {
        boolean z;
        i96 i96Var = this.s7;
        if (i96Var != null) {
            i96Var.a();
            this.s7 = null;
        }
        this.s7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        p0c.H(parentActivity, false);
        this.w2 = k0cVar;
        this.l4 = eVar;
        int i = znc.t0;
        this.U = i;
        this.B4.d = i;
        this.A4.d = i;
        this.C4.d = i;
        yl8 yl8Var = this.V1;
        if (yl8Var != null) {
            yl8Var.setAccount(i);
            this.V1.f.m(false);
        }
        zl8 zl8Var = this.W1;
        if (zl8Var != null) {
            zl8Var.setAccount(this.U);
            this.W1.f.m(false);
        }
        gfb gfbVar = this.o5;
        if (gfbVar != null) {
            gfbVar.setCurrentAccount(this.U);
        }
        if (this.E != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.E = parentActivity;
            this.F = new ContextThemeWrapper(this.E, 2131755318);
            this.z1 = ViewConfiguration.get(this.E).getScaledTouchSlop();
            if (f9 == null) {
                f9 = new Drawable[]{this.E.getDrawable(2131231011), this.E.getDrawable(2131230934), this.E.getDrawable(2131231644)};
            }
            this.U6 = new Scroller(parentActivity);
            z zVar = new z(this, parentActivity);
            this.h0 = zVar;
            zVar.setBackground(this.M0);
            this.h0.setFocusable(false);
            ClippingImageView clippingImageView = new ClippingImageView(parentActivity);
            this.i0 = clippingImageView;
            clippingImageView.O = this.j4;
            clippingImageView.L = false;
            clippingImageView.N = false;
            this.h0.addView(clippingImageView, n6f.c(40.0f, 40));
            mn8 mn8Var = new mn8(this, parentActivity, parentActivity);
            this.f0 = mn8Var;
            mn8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.b4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.f0);
            }
            this.f0.setClipChildren(true);
            this.f0.setClipToPadding(true);
            this.h0.setClipChildren(false);
            this.h0.setClipToPadding(false);
            an0 an0Var = new an0(this.f0);
            this.c0 = an0Var;
            an0Var.a = true;
            this.Y = new fl8(this);
            this.b0 = new oj9();
            this.a0 = new oj9();
            fl8 fl8Var = this.Y;
            sm0 sm0Var = new sm0(fl8Var, fl8Var, fl8Var);
            this.Z = sm0Var;
            sm0Var.e(new rwc(this.f0), this.f0);
            this.Z.g = this.b0;
            this.d0 = new en0(this.c0, this.f0);
            this.h0.addView(this.f0, n6f.e(-1, -1, 51));
            mn8 mn8Var2 = this.f0;
            nk8 nk8Var = new nk8(this);
            WeakHashMap weakHashMap = cvc.a;
            uuc.i(mn8Var2, nk8Var);
            this.f0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.e0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            bm.m(layoutParams);
            this.e0.flags = -2147286784;
            y78 y78Var = new y78(this.E);
            this.x4 = y78Var;
            y78Var.setVideoPosition(new nk8(this));
            this.f0.addView(this.x4, n6f.c(-2.0f, -2));
            y78 y78Var2 = new y78(this.E);
            this.y4 = y78Var2;
            this.f0.addView(y78Var2, n6f.c(-2.0f, -2));
            y78 y78Var3 = new y78(this.E);
            this.z4 = y78Var3;
            this.f0.addView(y78Var3, n6f.c(-2.0f, -2));
            e30 e30Var = new e30((byte) 2, parentActivity, this);
            this.G = e30Var;
            e30Var.setOverlayTitleAnimation(true);
            this.G.setTitleColor(-1);
            this.G.setSubtitleColor(-1);
            this.G.setBackgroundColor(2130706432);
            this.G.setOccupyStatusBar(!this.s);
            this.G.J(1090519039, false);
            this.G.K(-1, false);
            this.G.setBackButtonImage(2131231248);
            ImageView backButton = this.G.getBackButton();
            this.H = backButton;
            this.I = backButton.getBackground();
            this.J = null;
            pn8 pn8Var = new pn8(parentActivity);
            this.N = pn8Var;
            this.G.addView(pn8Var, n6f.e(-1, -1, 119));
            this.f0.addView(this.G, n6f.c(-2.0f, -1));
            on8 on8Var = new on8(parentActivity);
            this.O = on8Var;
            this.f0.addView(on8Var, n6f.e(-1, -2, 55));
            this.G.setActionBarMenuOnItemClick(new pl8(this, k0cVar));
            s6 w = this.G.w();
            this.B0 = w;
            w.setOnLayoutListener(new gk8(this, (byte) 19));
            t7 a = this.B0.a(26, 2131231797);
            this.F0 = a;
            a.setContentDescription(wi6.L0(2131751554));
            bdf.a(this.F0);
            S1(this.F0, false, false);
            t7 a2 = this.B0.a(11, 2131232231);
            this.E0 = a2;
            a2.setContentDescription(wi6.L0(2131748348));
            t7 a3 = this.B0.a(18, 2131232194);
            this.D0 = a3;
            a3.setContentDescription(wi6.L0(2131754805));
            t7 a4 = this.B0.a(4, 2131232195);
            this.C0 = a4;
            a4.setContentDescription(wi6.L0(2131750538));
            s6 s6Var = this.B0;
            oj2 oj2Var = new oj2(this.F, 2131232836, new n83());
            this.x0 = oj2Var;
            t7 c = s6Var.c(1, oj2Var);
            this.q0 = c;
            this.x0.setCallback(c.getIconView());
            this.q0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.q0.getPopupLayout().c = true;
            this.q0.getPopupLayout().setFitItems(true);
            this.q0.setMenuXOffset(bm.M(3.0f));
            x7 x7Var = new x7(this.F, k0cVar);
            this.s0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.s0.setMinimumWidth(bm.M(196.0f));
            this.s0.setDrawShadow(false);
            this.s0.setBackgroundColor(-14540254);
            this.s0.setTextColor(-1);
            this.s0.setLabel(wi6.L0(2131743061));
            this.s0.setOnValueChange(new ok8(this, (byte) 1));
            this.q0.getPopupLayout().a(this.s0, n6f.o(-1, 44));
            l8 a5 = this.q0.a(-1);
            this.A0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.q0.getPopupLayout();
            d1c d1cVar = new d1c(this.F, new nk8(this));
            this.J0 = d1cVar;
            popupLayout.addView(d1cVar);
            LinearLayout linearLayout = new LinearLayout(this.F);
            this.y0 = linearLayout;
            linearLayout.setOrientation(1);
            this.q0.getPopupLayout().addView(this.y0);
            c8 e = this.q0.e(22, 2131231925, wi6.L0(2131743062));
            this.t0 = e;
            e.setSelectorColor(268435455);
            w20 w20Var = new w20(this, this.F, (byte) 1);
            this.H0 = w20Var;
            try {
                w20Var.setRouteSelector(se1.c(this.F).a());
                z = true;
            } catch (Exception e2) {
                zf4.f(e2);
                z = false;
            }
            this.H0.setVisibility(4);
            if (z) {
                c8 e3 = this.q0.e(24, 2131231924, wi6.L0(2131743066));
                this.G0 = e3;
                e3.g(false);
                this.G0.setSelectorColor(268435455);
                this.G0.addView(this.H0, 0, n6f.c(-1.0f, -1));
            }
            this.q0.I(-115203550);
            this.q0.setOnMenuDismiss(new mk8(this, (byte) 9));
            t7 a6 = this.B0.a(0, 2131231761);
            this.p0 = a6;
            a6.setContentDescription(wi6.L0(2131754834));
            this.p0.setOnClickListener(new wk8(this, (byte) 4));
            this.p0.setOnMenuDismiss(new mk8(this, (byte) 10));
            this.p0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.p0.getPopupLayout().c = true;
            this.p0.getPopupLayout().setFitItems(true);
            this.K0 = new nj2(this.F, this.p0.getPopupLayout().getSwipeBack(), new nk8(this));
            c8 i2 = this.p0.i(2131232181, null, wi6.L0(2131745519), this.K0.a);
            i2.d(-328966, -328966);
            this.u0 = i2;
            i2.setOnClickListener(new wk8(this, (byte) 5));
            l8 a7 = this.p0.a(-1);
            this.v0 = a7;
            a7.setColor(-15198184);
            this.p0.e(10, 2131232279, wi6.L0(2131747389)).d(-328966, -328966);
            c8 e4 = this.p0.e(6, 2131231926, wi6.L0(2131746814));
            e4.d(-328966, -328966);
            this.w0 = e4;
            ag6 ag6Var = new ag6(false);
            this.q7 = ag6Var;
            c8 f = this.p0.f(ag6Var, wi6.L0(2131743065), 126, true, 0);
            this.p7 = f;
            f.d(-328966, -328966);
            this.p7.setItemHeight(56);
            this.p7.setSelectorColor(268435455);
            this.p7.setRightIcon(2131232374);
            this.p7.setSubtext(wi6.L0(2131743064));
            this.p7.getRightIcon().setBackground(p0c.c0(536870911, 1));
            int i3 = (wi6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.p7.getRightIcon();
            boolean z2 = wi6.a0;
            rightIcon.setLayoutParams(n6f.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.F);
            view.setBackgroundColor(536870911);
            boolean z3 = wi6.a0;
            FrameLayout.LayoutParams d = n6f.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.p7.addView(view);
            View[] viewArr = {this.p7.getTextView(), this.p7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = wi6.a0 ? bm.M(60.0f) : 0;
                    layoutParams2.rightMargin = wi6.a0 ? 0 : bm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.p7.getRightIcon().setContentDescription(wi6.L0(2131744764));
            this.p7.getRightIcon().setOnClickListener(new wk8(this, (byte) 7));
            this.p0.u(126);
            c8 e5 = this.p0.e(3, 2131232233, wi6.L0(2131744931));
            this.r0 = e5;
            e5.d(-328966, -328966);
            this.p0.e(12, 2131232184, wi6.L0(2131745520)).d(-328966, -328966);
            this.p0.e(5, 2131232238, wi6.L0(2131744926)).d(-328966, -328966);
            this.p0.e(25, 2131232396, wi6.L0(2131751660)).d(-328966, -328966);
            this.p0.e(21, 2131231888, wi6.L0(2131745853)).d(-328966, -328966);
            this.p0.e(127, 2131232130, wi6.L0(2131746854)).d(-328966, -328966);
            this.p0.e(23, 2131232347, wi6.L0(2131745802)).d(-328966, -328966);
            this.p0.e(9, 2131232379, wi6.L0(2131745043)).d(-328966, -328966);
            this.p0.e(13, 2131232396, wi6.L0(2131744912)).d(-328966, -328966);
            this.p0.e(14, 2131232280, wi6.L0(2131745126)).d(-328966, -328966);
            this.p0.e(19, 2131232422, wi6.L0(2131743433)).d(-328966, -328966);
            this.p0.e(20, 2131232422, wi6.L0(2131748976)).d(-328966, -328966);
            this.p0.e(7, 2131232122, wi6.L0(2131751554)).d(-328966, -328966);
            this.p0.e(8, 2131232101, wi6.L0(2131744320)).d(-328966, -328966);
            this.p0.I(-115203550);
            this.p0.u(19);
            this.p0.u(20);
            T1(false, true);
            this.p0.setPopupItemsSelectorColor(268435455);
            this.p0.setSubMenuDelegate(new ql8(this));
            b6 b6Var = new b6(this.F, (byte) 24);
            this.j0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.f0.addView(this.j0, n6f.e(-1, 48, 83));
            View view3 = new View(this.F);
            this.k0 = view3;
            view3.setBackgroundColor(this.d2 == 11 ? -16777216 : 2130706432);
            this.h0.addView(this.k0, n6f.a(-1.0f, this.l0 / bm.p, 87));
            this.w1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.w1[0].setShape(0);
            this.w1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.w1[1].setShape(0);
            tk5 tk5Var = new tk5(this.F, bm.M(10.0f));
            this.m1 = tk5Var;
            this.f0.addView(tk5Var, n6f.e(-1, 68, 83));
            this.m1.setDelegate(new sl8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.y3[i6] = new ImageView(this.E);
                this.y3[i6].setImageResource(2131232232);
                this.y3[i6].setContentDescription(wi6.M0(2131754713, "AccSwitchToFullscreen"));
                this.y3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.y3[i6].setBackground(p0c.d0(1090519039, 1, -1));
                this.y3[i6].setVisibility(4);
                this.y3[i6].setAlpha(1.0f);
                this.f0.addView(this.y3[i6], n6f.c(48.0f, 48));
                this.y3[i6].setOnClickListener(new wk8(this, (byte) 8));
            }
            this.R = new tl8(null, new n83(), (byte) 0);
            in8 in8Var = new in8(this.f0.getContext());
            this.R1 = in8Var;
            in8Var.setFactory(new in3(this, (byte) 3));
            this.R1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.X0[i7] = new ul8(this, this.f0);
                this.X0[i7].d(0, false, true);
                i7++;
            }
            mj1 mj1Var = new mj1(this, this.F, k0cVar);
            this.Y0 = mj1Var;
            mj1Var.setUseSelfAlpha(true);
            this.Y0.setProgressColor(-1);
            this.Y0.setSize(bm.M(54.0f));
            this.Y0.setBackgroundResource(2131231011);
            this.Y0.setVisibility(4);
            this.Y0.setAlpha(0.0f);
            this.f0.addView(this.Y0, n6f.e(64, 64, 17));
            I();
            RadialProgressView radialProgressView = new RadialProgressView(this.E, k0cVar);
            this.X7 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.X7.setBackgroundResource(2131231011);
            this.X7.setVisibility(4);
            this.f0.addView(this.X7, n6f.e(54, 54, 17));
            qc2 qc2Var = new qc2(this.E, (byte) 3);
            this.W7 = qc2Var;
            qc2Var.setBackgroundColor(2130706432);
            this.W7.b();
            this.W7.setTranslationY(bm.M(120.0f));
            ((TextView) this.W7.b).setText(wi6.M0(2131751310, "Done").toUpperCase());
            int i10 = p0c.ig;
            r1c.X((TextView) this.W7.b, i10, k0cVar);
            this.f0.addView(this.W7, n6f.e(-1, 48, 83));
            ((TextView) this.W7.d).setOnClickListener(new hk8(this, (byte) 2));
            ((TextView) this.W7.b).setOnClickListener(new hk8(this, (byte) 3));
            jsc jscVar = new jsc(false);
            this.A1 = jscVar;
            jscVar.n = new pr4(this, (byte) 26);
            mn8 mn8Var3 = this.f0;
            Objects.requireNonNull(mn8Var3);
            this.B1 = new y9a(new a58(mn8Var3, (byte) 23), false);
            sn8 sn8Var = new sn8(this.E, this);
            this.V7 = sn8Var;
            sn8Var.setTranslationY(bm.M(120.0f));
            this.V7.setVisibility(4);
            this.V7.setBackgroundColor(2130706432);
            this.f0.addView(this.V7, n6f.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            qp0 qp0Var = new qp0(this, this.F);
            this.Q0 = qp0Var;
            this.f0.addView(qp0Var, n6f.e(-1, -2, 83));
            TextView textView = new TextView(this.f0.getContext());
            this.m0 = textView;
            textView.setTextSize(1, 15.0f);
            this.m0.setTypeface(bm.o());
            this.m0.setSingleLine(true);
            this.m0.setMaxLines(1);
            TextView textView2 = this.m0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.m0.setTextColor(-1);
            this.m0.setGravity(3);
            this.Q0.addView(this.m0, n6f.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.f0.getContext());
            this.n0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.n0.setSingleLine(true);
            this.n0.setMaxLines(1);
            this.n0.setEllipsize(truncateAt);
            this.n0.setTextColor(-1);
            this.n0.setGravity(3);
            this.Q0.addView(this.n0, n6f.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.f0.getContext());
            this.o0 = textView4;
            int i11 = p0c.xi;
            r1c.R(textView4, g0c.e(z0(i11), 6.0f), r1c.M(i11), r1c.e(i11), k0cVar);
            TextView textView5 = this.o0;
            int i12 = p0c.Bi;
            r1c.X(textView5, i12, k0cVar);
            this.o0.setEllipsize(truncateAt);
            this.o0.setGravity(17);
            this.o0.setLines(1);
            this.o0.setSingleLine(true);
            this.o0.setText(wi6.M0(2131745125, "SetAsMyPhoto"));
            this.o0.setTextSize(1, 15.0f);
            this.o0.setTypeface(bm.o());
            this.o0.setOnClickListener(new hk8(this, (byte) 7));
            this.o0.setVisibility(8);
            this.Q0.addView(this.o0, n6f.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            vl8 vl8Var = new vl8(this.E, this);
            this.Z7 = vl8Var;
            vl8Var.setTimeHintContainer(this.f0);
            this.Z7.setDelegate(new a01(this));
            FrameLayout frameLayout = new FrameLayout(this.E);
            this.Y7 = frameLayout;
            frameLayout.setClipChildren(false);
            this.Y7.addView(this.Z7, n6f.e(-1, 54, 83));
            n2(false, false);
            this.f0.addView(this.Y7, n6f.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.F0;
            if (t7Var != null) {
                qm0 a8 = this.Z.a(t7Var);
                a8.q(v7e.i(k0cVar));
                a8.s(bm.M(20.0f));
                a8.r(bm.M(7.0f));
                t7Var.setBackground(dm0.e(a8, bm.M(54.0f), bm.M(54.0f)));
            }
            ?? mw3Var = new mw3(this.E, wi6.L0(2131751164));
            this.h1 = mw3Var;
            qm0 a9 = this.Z.a(mw3Var);
            a9.q(v7e.i(k0cVar));
            mw3Var.setBlurredBackgroundDrawable(a9);
            bdf.a(this.h1);
            this.h1.setOnClickListener(new hk8(this, (byte) 8));
            this.f0.addView(this.h1, n6f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            xn8 xn8Var = new xn8(this.E, k0cVar, this.c0);
            this.p5 = xn8Var;
            mw3 mw3Var2 = xn8Var.c;
            qm0 a10 = this.Z.a(mw3Var2);
            a10.q(v7e.i(k0cVar));
            mw3Var2.setBlurredBackgroundDrawable(a10);
            bdf.a(this.p5.c);
            this.p5.setVisibility(8);
            this.p5.setAlpha(0.0f);
            this.p5.setOnClose(new gk8(this, (byte) 13));
            this.f0.addView(this.p5, n6f.e(-1, -1, 119));
            this.p5.b.setOnClickListener(new hk8(this, (byte) 10));
            this.p5.setOnGalleryImage(new mk8(this, (byte) 4));
            e7 e7Var = new e7((byte) 3, this.E, this);
            this.f1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.f1;
            lr7 lr7Var = new lr7(this.E);
            this.e1 = lr7Var;
            e7Var2.setImageDrawable(lr7Var);
            this.f1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.f1;
            qm0 a11 = this.Z.a(e7Var3);
            a11.q(v7e.i(null));
            a11.r(bm.M(4.0f));
            a11.s(bm.M(16.0f));
            e7Var3.setBackground(a11);
            bdf.a(this.f1);
            this.f0.addView(this.f1, n6f.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.f1.setOnClickListener(new hk8(this, (byte) 11));
            ah6 ah6Var = new ah6(this.f0.getContext());
            this.g1 = ah6Var;
            ah6Var.setOnClickListener(new hk8(this, (byte) 12));
            this.f0.addView(this.g1, n6f.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.f0.getContext();
            z zVar2 = this.h0;
            mn8 mn8Var4 = this.f0;
            yl8 yl8Var2 = new yl8(this, context, zVar2, mn8Var4, mn8Var4, k0cVar, this.c0, new gk8(this, (byte) 18));
            this.V1 = yl8Var2;
            yl8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.V1.setOnTimerChange(new mk8(this, (byte) 5));
            this.V1.setAccount(this.U);
            this.V1.setOnHeightUpdate(new mk8(this, (byte) 6));
            this.V1.setOnAddPhotoClick(new hk8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.F;
            z zVar3 = this.h0;
            mn8 mn8Var5 = this.f0;
            zl8 zl8Var2 = new zl8(this, contextThemeWrapper, zVar3, mn8Var5, mn8Var5, k0cVar, this.c0, new gk8(this, (byte) 18));
            this.W1 = zl8Var2;
            zl8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.W1.D(true, false);
            this.W1.setOnTimerChange(new mk8(this, (byte) 7));
            this.W1.setAccount(this.U);
            this.W1.setOnHeightUpdate(new mk8(this, (byte) 8));
            this.W1.setOnAddPhotoClick(new hk8(this, (byte) 14));
            am8 am8Var = new am8(this, this.F);
            this.r5 = am8Var;
            am8Var.setVisibility(8);
            this.f0.addView(this.r5, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            gfb gfbVar2 = new gfb(this.F, k0cVar);
            this.o5 = gfbVar2;
            gfbVar2.setCurrentAccount(this.U);
            mn8 mn8Var6 = this.f0;
            mn8Var6.addView(this.o5, mn8Var6.indexOfChild(this.G) - 1, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            en8 en8Var = new en8(this);
            this.s5 = en8Var;
            en8Var.setRad(18);
            this.s5.l();
            this.o5.setStickerCutOutBtn(this.s5);
            this.s5.setOnClickListener(new hk8(this, (byte) 15));
            this.s5.setCutOutState(false);
            this.f0.addView(this.s5, n6f.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.E);
            this.t5 = linearLayout2;
            linearLayout2.setOrientation(0);
            en8 en8Var2 = new en8(this);
            this.u5 = en8Var2;
            en8Var2.s0 = true;
            en8Var2.setRad(18);
            this.u5.setEraseState(false);
            this.u5.setOnClickListener(new hk8(this, (byte) 16));
            this.t5.addView(this.u5, n6f.o(-2, 36));
            this.t5.addView(new Space(this.E), n6f.o(12, -1));
            en8 en8Var3 = new en8(this);
            this.v5 = en8Var3;
            en8Var3.s0 = true;
            en8Var3.setRad(18);
            this.v5.setRestoreState(false);
            this.v5.setOnClickListener(new hk8(this, (byte) 17));
            this.t5.addView(this.v5, n6f.o(-2, 36));
            this.f0.addView(this.t5, n6f.e(-2, 36, 17));
            en8 en8Var4 = new en8(this);
            this.w5 = en8Var4;
            en8Var4.setUndoState(false);
            this.w5.setRad(18);
            en8 en8Var5 = this.w5;
            en8Var5.s0 = true;
            en8Var5.setOnClickListener(new hk8(this, (byte) 18));
            this.f0.addView(this.w5, n6f.e(-2, 36, 17));
            en8 en8Var6 = new en8(this);
            this.x5 = en8Var6;
            en8Var6.setOutlineState(false);
            this.x5.setRad(18);
            en8 en8Var7 = this.x5;
            en8Var7.s0 = true;
            en8Var7.setOnClickListener(new hk8(this, (byte) 19));
            this.f0.addView(this.x5, n6f.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            bm6 bm6Var = new bm6((byte) 10, this.E, this);
            this.Y1 = bm6Var;
            bm6Var.addView(this.V1, n6f.e(-1, -1, 83));
            this.f0.addView(this.Y1, n6f.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.E);
            this.Z1 = frameLayout2;
            frameLayout2.addView(this.W1, n6f.e(-1, -1, 51));
            this.f0.addView(this.Z1, n6f.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.E);
            this.R0 = frameLayout3;
            this.f0.addView(frameLayout3, n6f.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.E);
            this.S0 = frameLayout4;
            this.f0.addView(frameLayout4, n6f.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.E);
            this.a8 = textView6;
            textView6.setSingleLine(true);
            this.a8.setVisibility(8);
            this.a8.setText(wi6.M0(2131752089, "ChooseCover"));
            this.a8.setGravity(1);
            this.a8.setTextSize(1, 14.0f);
            this.a8.setTextColor(-7566196);
            this.f0.addView(this.a8, n6f.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            xk3 xk3Var = new xk3(this, this.E, k0cVar);
            this.T0 = xk3Var;
            int M = bm.M(52.0f);
            int M2 = bm.M(38.0f);
            xk3Var.L = M;
            xk3Var.M = M2;
            xk3 xk3Var2 = this.T0;
            xk3Var2.t0 = true;
            qm0 a12 = this.Z.a(xk3Var2);
            a12.q(v7e.i(k0cVar));
            xk3Var2.setBlurredBackgroundDrawable(a12);
            this.f0.addView(this.T0, n6f.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.T0.setContentDescription(wi6.M0(2131745224, "Send"));
            bdf.a(this.T0);
            this.T0.setOnClickListener(new hk8(this, (byte) 20));
            this.T0.setOnLongClickListener(new yt(this, (byte) 10));
            lf5 lf5Var = new lf5(this.E);
            this.U0 = lf5Var;
            LinearLayout linearLayout3 = lf5Var.b;
            qm0 a13 = this.Z.a(linearLayout3);
            a13.q(v7e.i(k0cVar));
            a13.s(bm.M(18.0f));
            a13.r(bm.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.U0.c;
            qm0 a14 = this.Z.a(linearLayout4);
            a14.q(v7e.i(k0cVar));
            a14.s(bm.M(18.0f));
            a14.r(bm.M(7.0f));
            linearLayout4.setBackground(a14);
            this.U0.setVisibility(8);
            this.U0.b.setOnClickListener(new hk8(this, (byte) 21));
            this.U0.c.setOnClickListener(new hk8(this, (byte) 22));
            this.f0.addView(this.U0, n6f.e(-1, 56, 80));
            d1c d1cVar2 = new d1c((byte) 8, this.E, this);
            this.I0 = d1cVar2;
            d1cVar2.setOrientation(0);
            this.I0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            d1c d1cVar3 = this.I0;
            qm0 a15 = this.Z.a(d1cVar3);
            a15.q(v7e.i(k0cVar));
            a15.r(bm.M(2.0f));
            a15.s(bm.M(22.0f));
            d1cVar3.setBackground(a15);
            this.Q0.addView(this.I0, n6f.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.E);
            this.a1 = imageView;
            imageView.setScaleType(scaleType);
            this.a1.setImageResource(2131231741);
            ImageView imageView2 = this.a1;
            int M3 = bm.M(4.0f);
            int M4 = bm.M(6.0f);
            imageView2.setBackground(p0c.U(bm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.I0.addView(this.a1, n6f.o(48, 48));
            this.a1.setOnClickListener(new hk8(this, (byte) 23));
            this.a1.setContentDescription(wi6.M0(2131751654, "CropImage"));
            ImageView imageView3 = new ImageView(this.E);
            this.c1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.c1.setImageResource(2131232296);
            ImageView imageView4 = this.c1;
            int M5 = bm.M(4.0f);
            int M6 = bm.M(6.0f);
            imageView4.setBackground(p0c.U(bm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.I0.addView(this.c1, n6f.o(48, 48));
            this.c1.setOnClickListener(new hk8(this, (byte) 24));
            this.c1.setContentDescription(wi6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.E);
            this.b1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.b1.setImageResource(2131231754);
            ImageView imageView6 = this.b1;
            int M7 = bm.M(4.0f);
            int M8 = bm.M(6.0f);
            imageView6.setBackground(p0c.U(bm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.I0.addView(this.b1, n6f.o(48, 48));
            this.b1.setOnClickListener(new hk8(this, (byte) 25));
            this.b1.setContentDescription(wi6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.E);
            this.Z0 = imageView7;
            imageView7.setScaleType(scaleType);
            this.Z0.setImageResource(2131231751);
            ImageView imageView8 = this.Z0;
            int M9 = bm.M(4.0f);
            int M10 = bm.M(6.0f);
            imageView8.setBackground(p0c.U(bm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.I0.addView(this.Z0, n6f.o(48, 48));
            this.Z0.setOnClickListener(new hk8(this, (byte) 26));
            this.Z0.setContentDescription(wi6.M0(2131754805, "AccDescrPhotoEditor"));
            zrc zrcVar = new zrc(this.E);
            this.k1 = zrcVar;
            zrcVar.setTag(1);
            zrc zrcVar2 = this.k1;
            int M11 = bm.M(4.0f);
            int M12 = bm.M(6.0f);
            zrcVar2.setBackground(p0c.U(bm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.f8 = F1();
            this.k1.a(Math.min(this.l8, this.m8), this.r8 && this.g8 > 1, this.r);
            this.k1.setContentDescription(wi6.M0(2131754730, "AccDescrVideoQuality"));
            this.I0.addView(this.k1, n6f.o(48, 48));
            this.k1.setOnClickListener(new sy5(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.E);
            this.d1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.d1.setImageResource(2131231768);
            ImageView imageView10 = this.d1;
            int M13 = bm.M(4.0f);
            int M14 = bm.M(6.0f);
            imageView10.setBackground(p0c.U(bm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.I0.addView(this.d1, n6f.o(48, 48));
            this.d1.setOnClickListener(new hk8(this, (byte) 27));
            this.d1.setContentDescription(wi6.M0(2131754806, "AccDescrPhotoAdjust"));
            qc2 qc2Var2 = new qc2(this.F, (byte) 3);
            this.V0 = qc2Var2;
            qc2Var2.setBackgroundColor(-872415232);
            this.V0.b();
            this.V0.setVisibility(8);
            this.f0.addView(this.V0, n6f.e(-1, 48, 83));
            ((TextView) this.V0.d).setOnClickListener(new hk8(this, (byte) 28));
            ((TextView) this.V0.b).setOnClickListener(new hk8(this, (byte) 29));
            TextView textView7 = new TextView(this.F);
            this.W0 = textView7;
            textView7.setClickable(false);
            this.W0.setVisibility(8);
            this.W0.setTextSize(1, 14.0f);
            this.W0.setTextColor(-1);
            this.W0.setGravity(17);
            this.W0.setBackgroundDrawable(p0c.c0(-12763843, 0));
            this.W0.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
            this.W0.setText(wi6.L0(2131751652).toUpperCase());
            this.W0.setTypeface(bm.o());
            this.V0.addView(this.W0, n6f.e(-2, -1, 49));
            this.W0.setOnClickListener(new wk8(this, (byte) 0));
            oz4 oz4Var = new oz4(this.f0.getContext(), this);
            this.q6 = oz4Var;
            oz4Var.v = false;
            this.r6 = true;
            oz4Var.h = this;
            nk8 nk8Var2 = new nk8(this);
            this.B4.n0(this.f0);
            ImageReceiver imageReceiver = this.B4;
            imageReceiver.k1 = (byte) 2;
            imageReceiver.K0 = true;
            imageReceiver.h1 = nk8Var2;
            this.A4.n0(this.f0);
            ImageReceiver imageReceiver2 = this.A4;
            imageReceiver2.k1 = (byte) 2;
            imageReceiver2.K0 = true;
            imageReceiver2.h1 = nk8Var2;
            this.C4.n0(this.f0);
            ImageReceiver imageReceiver3 = this.C4;
            imageReceiver3.k1 = (byte) 2;
            imageReceiver3.K0 = true;
            imageReceiver3.h1 = nk8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.f0.getContext(), 2131232722);
            this.O0 = checkBox;
            checkBox.setDrawBackground(true);
            this.O0.setHasBorder(true);
            this.O0.setSize(34);
            this.O0.setCheckOffset(bm.M(1.0f));
            this.O0.c(z0(i10), -1);
            this.O0.setVisibility(8);
            this.f0.addView(this.O0, n6f.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.O0.getLayoutParams()).topMargin += bm.m;
            }
            this.O0.setOnClickListener(new wk8(this, (byte) 1));
            CounterView counterView = new CounterView(this.E);
            this.P0 = counterView;
            this.f0.addView(counterView, n6f.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.P0.getLayoutParams()).topMargin += bm.m;
            }
            this.P0.setOnClickListener(new wk8(this, (byte) 2));
            vn8 vn8Var = new vn8(this.E);
            this.p1 = vn8Var;
            vn8Var.setVisibility(8);
            this.p1.setAlpha(0.0f);
            this.p1.setLayoutManager(new ys((byte) 11, 0, true));
            vn8 vn8Var2 = this.p1;
            o82 o82Var = new o82(this, this.E, (byte) 12);
            this.q1 = o82Var;
            vn8Var2.setAdapter(o82Var);
            this.f0.addView(this.p1, n6f.e(-1, 103, 51));
            this.p1.setOnItemClickListener(new wk4(this, (byte) 20));
            UndoView undoView = new UndoView(this.F, null, false, k0cVar);
            this.o1 = undoView;
            undoView.setAdditionalTranslationY(bm.M(112.0f));
            this.o1.h(-115203550, -1);
            this.f0.addView(this.o1, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (bm.E1()) {
                View view4 = new View(this.F);
                this.T3 = view4;
                view4.setContentDescription(wi6.M0(2131754925, "AccActionPlay"));
                this.T3.setFocusable(true);
                this.T3.setOnClickListener(new wk8(this, (byte) 3));
                this.f0.addView(this.T3, n6f.e(64, 64, 17));
            }
            r1c.R(this.o0, g0c.e(z0(i11), 6.0f), r1c.M(i11), r1c.e(i11), k0cVar);
            r1c.X(this.o0, i12, k0cVar);
            tl8 tl8Var = this.R;
            tl8Var.j0 = true;
            tl8Var.h0 = false;
            bzb m = tl8Var.m(this.h0.getContext());
            bm.F2(m);
            this.f0.addView(m);
            this.R.Q(this.f0);
            this.R.P();
            this.a.a(false, false);
            return;
        }
        H2();
    }

    public final boolean U2() {
        tu5 tu5Var = this.p2;
        if (tu5Var != null && tu5Var.d && !tu5Var.e) {
            return true;
        }
        return false;
    }

    public final void V(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.c cVar) {
        float f;
        this.B7 = document;
        this.A7 = document2;
        this.C7 = z;
        this.D7 = false;
        this.E7 = cVar;
        this.a6 = 0.0f;
        this.e6 = 0.0f;
        if (this.o5 != null) {
            en8 en8Var = this.x5;
            if (en8Var != null) {
                en8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList = this.q5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        if (this.B7 != null) {
            ArrayList arrayList2 = this.q5;
            if (arrayList2 == null) {
                this.q5 = new ArrayList();
            } else {
                arrayList2.clear();
            }
            TLRPC.Document document3 = this.B7;
            int i = this.U;
            ArrayList arrayList3 = null;
            if (document3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size = document3.attributes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                        TLRPC.TL_messages_stickerSet o0 = uz6.e0(i).o0(documentAttribute.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = o0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && sy3.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && sy3.g(documentAttribute.alt) != null) {
                                arrayList4.add(documentAttribute.alt);
                            }
                        }
                        arrayList3 = arrayList4;
                        break;
                    }
                }
            }
            if (arrayList3 != null) {
                this.q5.addAll(arrayList3);
            }
        }
        en8 en8Var2 = this.s5;
        if (en8Var2 != null) {
            en8Var2.setCutOutState(false);
        }
        l2(true, false);
        ImageView imageView = this.d1;
        if (imageView != null) {
            if (this.C7) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            imageView.setAlpha(f);
        }
    }

    public final boolean V0() {
        if (this.d2 != 11) {
            int i = this.O4;
            if (i >= 0 && i < this.g7.size()) {
                qn8 qn8Var = this.d;
                if (qn8Var != null && !qn8Var.O()) {
                    return true;
                }
                Object obj = this.g7.get(this.O4);
                if (obj instanceof xv6) {
                    return ((xv6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void V1(u22 u22Var) {
        this.b2 = u22Var;
        i96 i96Var = this.c2;
        if (i96Var != null) {
            i96Var.a();
            this.c2 = null;
        }
        if (u22Var != null) {
            pqc pqcVar = u22Var.S;
            pqc pqcVar2 = pqcVar;
            if (pqcVar == null) {
                Window window = u22Var.getWindow();
                ?? obj = new Object();
                obj.c = new oed(new WeakReference(window), (byte) 3);
                u22Var.S = obj;
                pqcVar2 = obj;
            }
            this.c2 = new i96(pqcVar2);
        }
    }

    public final void W() {
        zo8 zo8Var = this.W8;
        if (zo8Var != null && zo8Var.f()) {
            return;
        }
        this.W8 = xe3.c().k(this.e9);
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        zv1 zv1Var;
        TLRPC.Chat chat;
        qn8 qn8Var = this.d;
        if (qn8Var != null) {
            if (qn8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.O4)) {
                if (this.n && (zv1Var = this.k4) != null && (chat = zv1Var.e) != null && !bf2.N(chat) && chat.slowmode_enabled) {
                    dk.K(this.E, wi6.M0(2131744865, "Slowmode"), wi6.M0(2131744858, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.O4, l0());
            boolean w = this.d.w(this.O4);
            this.O0.b(w, true);
            if (D >= 0) {
                o82 o82Var = this.q1;
                if (w) {
                    o82Var.i(D);
                    this.p1.E0(D);
                } else {
                    o82Var.s(D);
                    if (D == 0) {
                        this.q1.g(0);
                    }
                }
            }
            P2();
        }
    }

    public final void X0() {
        WindowManager.LayoutParams layoutParams = this.e0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        this.h0.setFocusable(true);
        this.f0.setFocusable(true);
    }

    public final void X1() {
        float p = this.B4.p();
        float n = this.B4.n();
        if (p != 0.0f && n != 0.0f) {
            float i0 = i0(this.t4);
            float g0 = g0();
            float min = Math.min(g0 / n, i0 / p);
            float max = Math.max(i0 / ((int) (p * min)), g0 / ((int) (n * min)));
            this.Z5 = max;
            J2(max);
        }
    }

    public final void Y0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        int i;
        Bitmap.CompressFormat e0 = e0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                zf4.g(th, true);
                return;
            }
        } else {
            z2 = false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = width;
        if (f2 > f || height > f) {
            float max = Math.max(width, height) / f;
            height = (int) (height / max);
            width = (int) (f2 / max);
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Rect rect = new Rect(0, 0, width, height);
        Paint paint = g9;
        if (z) {
            canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        if (f == 512.0f) {
            i = 83;
        } else {
            i = 87;
        }
        createBitmap.compress(e0, i, fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        pn8 pn8Var = this.N;
        this.e4 = (String) charSequence;
        pn8Var.c(charSequence);
        u2(true, false);
    }

    public final int Z(int i) {
        if (i != 1) {
            if (i == 0) {
                if (this.d2 != 1) {
                    return 0;
                }
            } else if (i != 5 && i != 4 && i != 3) {
                return bm.M(14.0f);
            } else {
                return 0;
            }
        }
        return bm.M(16.0f);
    }

    public final void Z0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(boolean):void");
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.l3 != z) {
            b6 b6Var = this.j0;
            if (z) {
                b6Var.setTag(1);
            } else {
                b6Var.setTag(null);
            }
            ValueAnimator valueAnimator = this.k3;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.l3 = z;
            float f = 0.0f;
            int i = 0;
            if (z2) {
                if (z) {
                    this.i3.setVisibility(0);
                }
                float alpha = this.i3.getAlpha();
                if (z) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
                ofFloat.setDuration(200L);
                ofFloat.addUpdateListener(new ek8(this, (byte) 0));
                ofFloat.addListener(new pm8(this, z, (byte) 0));
                this.k3 = ofFloat;
                ofFloat.start();
            } else {
                wn8 wn8Var = this.i3;
                if (!z) {
                    i = 8;
                }
                wn8Var.setVisibility(i);
                wn8 wn8Var2 = this.i3;
                if (z) {
                    f = 1.0f;
                }
                wn8Var2.setAlpha(f);
            }
            if (this.l2 && this.j7 == null) {
                t7 t7Var = this.p0;
                if (z) {
                    t7Var.S(9);
                } else {
                    t7Var.u(9);
                }
            }
        }
    }

    public final int a0(int i) {
        int M;
        int i2 = 0;
        if (i >= 0) {
            if (i != 1 && (i != 0 || this.d2 != 1)) {
                if (i == 3 && this.M1 != null) {
                    int M2 = bm.M(8.0f);
                    if (!this.s) {
                        i2 = bm.m;
                    }
                    return this.M1.getAdditionalTop() + M2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    M = bm.M(14.0f);
                    if (!this.s) {
                        i2 = bm.m;
                    }
                }
            } else {
                M = bm.M(16.0f);
                if (!this.s) {
                    i2 = bm.m;
                }
            }
            return M + i2;
        }
        return 0;
    }

    public final void a1(android.graphics.Canvas r58) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        nn8 nn8Var = this.j7;
        if (nn8Var != null) {
            if (nn8Var.a(i) || this.j7.e(i)) {
                boolean z = hqa.a;
                if (nf6.e(1024)) {
                    File b = this.j7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (hqa.v0 && (this.j7.d(i) instanceof TLRPC.Document)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void b(float f, float f2, float f3, boolean z) {
        if (this.Z5 == f && this.W5 == f2 && this.X5 == f3) {
            return;
        }
        this.Q6 = z;
        this.d6 = f;
        this.b6 = f2;
        this.c6 = f3;
        this.m6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.o6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f));
        this.o6.setInterpolator(this.s6);
        this.o6.setDuration(250L);
        this.o6.addListener(new gm8(this, (byte) 7));
        this.o6.start();
    }

    public final int b0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.b0(boolean):int");
    }

    public final void b1() {
        Activity activity = this.E;
        if (activity instanceof LaunchActivity) {
            ((LaunchActivity) activity).a1.remove(this.t1);
        }
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if (eVar != null && eVar.getFragmentView() != null) {
            this.l6 = 1.0f;
            View fragmentView = this.l4.getFragmentView();
            fragmentView.setScaleX(1.0f);
            fragmentView.setScaleY(1.0f);
            u22 u22Var = this.b2;
            if (u22Var != null) {
                ez ezVar = u22Var.b;
                ezVar.setScaleX(1.0f);
                ezVar.setScaleY(1.0f);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (W0() && this.d != null && (i = this.O4) >= 0 && i < this.g7.size()) {
            Object obj = this.g7.get(this.O4);
            CharSequence text = d0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.w7 && !TextUtils.equals(this.x7, text) && this.d.S(this.O4) != 0 && this.d.G() > 0) {
                this.w7 = false;
            }
            uz6 e0 = uz6.e0(this.U);
            zv1 zv1Var = this.k4;
            if (zv1Var != null && ((encryptedChat = zv1Var.h) == null || bm.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.x7 = charSequence;
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                xv6Var.a = charSequence;
                xv6Var.n = Z;
            } else if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                bw6Var.I = charSequence;
                bw6Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.O4)) {
                W1();
            }
            qn8 qn8Var = this.d;
            if (qn8Var != null) {
                qn8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(rn8 rn8Var) {
        int i;
        if (!bm.S1() && rn8Var != null && rn8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.i0;
        if (i != 0) {
            asa asaVar = rn8Var.m;
            clippingImageViewArr[1] = asaVar;
            asaVar.setAdditionalTranslationY(rn8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void c1(ClickableSpan clickableSpan, TextView textView) {
        if (textView != null && (clickableSpan instanceof URLSpan)) {
            String url = ((URLSpan) clickableSpan).getURL();
            if (url.startsWith("video")) {
                if (this.G2 != null && this.S4 != null) {
                    int intValue = Utilities.z(url).intValue();
                    if (this.G2.U() == -9223372036854775807L) {
                        this.a3 = intValue / ((float) this.S4.P0());
                        return;
                    }
                    long j = intValue * 1000;
                    this.G2.o0(j);
                    this.q3.h(true, ((float) j) / ((float) this.G2.U()));
                    this.r3.invalidate();
                    return;
                }
                return;
            } else if (url.startsWith("#")) {
                if (this.E instanceof LaunchActivity) {
                    om3 om3Var = new om3(null);
                    om3Var.p2 = url;
                    ((LaunchActivity) this.E).v0(om3Var, false, true);
                    C(false, false);
                    return;
                }
                return;
            } else if (this.k4 != null && ((clickableSpan instanceof elc) || bm.H3(url))) {
                dk.n0(this.k4, url, true, true);
                return;
            } else {
                clickableSpan.onClick(textView);
                return;
            }
        }
        clickableSpan.onClick(textView);
    }

    public final void c2(AlertDialog$Builder alertDialog$Builder) {
        if (this.E != null) {
            try {
                de deVar = this.Q1;
                if (deVar != null) {
                    deVar.dismiss();
                    this.Q1 = null;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                de o = alertDialog$Builder.o();
                this.Q1 = o;
                o.setCanceledOnTouchOutside(true);
                this.Q1.setOnDismissListener(new qk8(this, (byte) 0));
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.k63 r31, defpackage.ov6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, k63, ov6):void");
    }

    public final ed1 d0() {
        qn8 qn8Var = this.d;
        if (qn8Var != null && qn8Var.z()) {
            return this.W1;
        }
        return this.V1;
    }

    public final void d1(rn8 rn8Var) {
        if (this.v2) {
            x1(true);
        }
        fc7 fc7Var = this.S4;
        if (fc7Var != null && !fc7Var.P) {
            uf4.I(this.U).g(this.S4.I0());
        }
        this.e = false;
        this.f = false;
        this.h2 = false;
        this.r4 = true;
        this.S4 = null;
        this.X4 = null;
        this.Y4 = null;
        this.Z4 = null;
        this.a5 = null;
        this.h5 = null;
        this.d5 = null;
        this.r2 = null;
        VideoAds videoAds = this.T4;
        if (videoAds != null) {
            videoAds.stop();
            this.T4 = null;
        }
        if (this.i3 != null) {
            Z1(false, false);
        }
        tm8 tm8Var = this.U1;
        if (tm8Var != null) {
            tm8Var.scrollTo(0, 0);
        }
        this.d2 = 0;
        this.e2 = false;
        this.f2 = false;
        this.g2 = false;
        this.i2 = false;
        iu5 iu5Var = this.i5;
        if (iu5Var != null) {
            iu5Var.a();
            this.i5 = null;
        }
        this.b2 = null;
        i96 i96Var = this.c2;
        if (i96Var != null) {
            i96Var.a();
            this.c2 = null;
        }
        fn fnVar = this.k2;
        if (fnVar != null) {
            fnVar.w(this.f0);
            this.k2 = null;
        }
        for (int i = 0; i < 3; i++) {
            ul8 ul8Var = this.X0[i];
            if (ul8Var != null) {
                ul8Var.d(-1, false, true);
            }
        }
        y1(0);
        vl8 vl8Var = this.Z7;
        if (vl8Var != null) {
            vl8Var.a();
        }
        this.o1.d(0, false);
        this.B4.e0(null);
        this.E4.a();
        this.A4.e0(null);
        this.D4.a();
        this.C4.e0(null);
        this.F4.a();
        this.f0.post(new jk8(this, rn8Var, (byte) 0));
        qn8 qn8Var = this.d;
        if (qn8Var != null) {
            qn8Var.F();
        }
        tk5 tk5Var = this.m1;
        tk5Var.d.clear();
        tk5Var.e.clear();
        tk5Var.c.clear();
        qn8 qn8Var2 = this.d;
        if (qn8Var2 != null) {
            qn8Var2.C();
        }
        this.d = null;
        this.q1.f();
        this.j7 = null;
        this.r4 = false;
        this.v8 = 0.0f;
        this.w8 = 1.0f;
        if (rn8Var != null) {
            rn8Var.a.t0(true, true);
        }
        zv1 zv1Var = this.k4;
        if (zv1Var != null) {
            zv1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.N4;
        if (bitmap != null) {
            bitmap.recycle();
            this.N4 = null;
        }
    }

    public final boolean d2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if ((eVar instanceof zv1) && bf2.V(((zv1) eVar).e)) {
            b41 f = new j41(frameLayout, this.w2).f(pk7.u1(this.U).n4.w1.f(), new xk8(this, (byte) 3));
            f.w = new xk8(this, (byte) 4);
            this.t7 = f.j();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r23, int r24, java.lang.Object... r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e():void");
    }

    public final Bitmap.CompressFormat e0() {
        if (this.d2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void e1(defpackage.fc7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.gu5 r24, defpackage.gu5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.rn8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(fc7, org.telegram.tgnet.TLRPC$FileLocation, gu5, gu5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, rn8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.w2, this.E);
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), null);
        fc7 fc7Var = this.S4;
        if (fc7Var != null && fc7.V4(fc7Var.k) && uf4.I(this.S4.K1).V(this.b5[0])) {
            deVar.U = wi6.M0(2131746796, null);
        } else {
            deVar.U = wi6.M0(2131746810, null);
        }
        c2(alertDialog$Builder);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    public final int f0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (bm.n - this.t2.bottom) + bm.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.d2 != 1 && !z2) {
                measuredHeight += bm.m;
            }
        } else {
            measuredHeight = this.f0.getMeasuredHeight();
        }
        if ((i == 0 && this.d2 == 1) || i == 1) {
            additionalTop = bm.M(144.0f);
        } else if (i == 2) {
            additionalTop = bm.M(214.0f);
        } else if (i == 3) {
            additionalTop = this.M1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.M1.getAdditionalBottom() + bm.M(48.0f);
        } else {
            return measuredHeight;
        }
        return measuredHeight - additionalTop;
    }

    public final void f1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.E != null && this.l2) {
            try {
                fc7 fc7Var = this.S4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (fc7Var != null) {
                    boolean V4 = fc7.V4(fc7Var.k);
                    if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                        File file2 = new File(this.S4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        uf4.I(this.U);
                        file = uf4.P(this.S4.k, false, true);
                    }
                    z2 = V4;
                } else if (this.Z4 != null) {
                    uf4.I(this.U);
                    gu5 gu5Var = this.Z4;
                    if (gu5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = gu5Var.f;
                    }
                    String p0 = p0(gu5Var);
                    if (this.y5 == 0 && !this.A5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = uf4.M(tL_fileLocationToBeDeprecated, p0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        uf4.I(this.U);
                        gu5 gu5Var2 = this.Z4;
                        if (gu5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = gu5Var2.f;
                        }
                        file = uf4.M(tL_fileLocationToBeDeprecated2, p0(gu5Var2), false, true);
                    }
                } else {
                    nn8 nn8Var = this.j7;
                    if (nn8Var != null) {
                        file = nn8Var.b(this.O4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(uf4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        fc7 fc7Var2 = this.S4;
                        if (fc7Var2 != null) {
                            intent.setType(fc7Var2.x1());
                        } else {
                            intent.setType("image/jpeg");
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            Activity activity = this.E;
                            org.telegram.messenger.a.d();
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(activity, "org.telegram.messenger.beta.provider", file));
                            intent.setFlags(1);
                        } catch (Exception unused) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                    }
                    this.E.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void f2(final ed1 ed1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        qn8 qn8Var = this.d;
        if (qn8Var != null && qn8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = bm.M(f);
        float f3 = 1.0f;
        if (ed1Var == this.W1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            ed1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            ed1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            ed1Var.setTranslationY(f4);
            float alpha = this.Q0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            ed1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (ed1Var.getTag() == null) {
                if (ed1Var.getVisibility() != 0) {
                    ed1Var.setVisibility(0);
                    ed1Var.setAlpha(this.Q0.getAlpha());
                    ed1Var.setTranslationY(f4);
                }
                ed1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        ed1 ed1Var2 = ed1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.f9;
                                float alpha2 = photoViewer.Q0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                ed1Var2.setAlpha(alpha2 * animatedFraction);
                                if (ed1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout = photoViewer.Y7;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.f9;
                                float alpha3 = photoViewer.Q0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                ed1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (ed1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout2 = photoViewer.Y7;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(a73.h).start();
            }
        } else if (ed1Var.getTag() != null) {
            ed1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    ed1 ed1Var2 = ed1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.f9;
                            float alpha2 = photoViewer.Q0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            ed1Var2.setAlpha(alpha2 * animatedFraction);
                            if (ed1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout = photoViewer.Y7;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            float alpha3 = photoViewer.Q0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            ed1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (ed1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout2 = photoViewer.Y7;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(a73.h).withEndAction(new bd1(ed1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        ed1Var.setTag(num);
    }

    public final void g(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f10;
        ov6 ov6Var;
        if (this.o6 != null) {
            f5 = bm.V1(0.0f, this.f6, this.k6);
            f = bm.V1(this.Z5, this.d6, this.k6);
            f2 = bm.V1(this.a6, this.e6, this.k6);
            f3 = bm.V1(this.X5, this.c6, this.k6);
            f4 = bm.V1(this.W5, this.b6, this.k6);
        } else {
            f = this.Z5;
            f2 = this.a6;
            f3 = this.X5;
            f4 = this.W5;
            if (this.m6 != 0) {
                f4 = this.b6;
                f3 = this.c6;
                f = this.d6;
            }
            f5 = 0.0f;
        }
        int i0 = i0(this.t4);
        int g0 = g0();
        canvas.translate(Z(this.t4), a0(this.t4));
        canvas.translate(f4, f3 + 0.0f);
        canvas.scale(f, f);
        canvas.rotate(f2);
        int p = this.B4.p();
        int n = this.B4.n();
        float f11 = i0;
        float f12 = p;
        float f13 = f11 / f12;
        float f14 = g0;
        float f15 = n;
        float f16 = f14 / f15;
        float min = Math.min(f13, f16);
        k63 k63Var = this.E1;
        int i = k63Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f17 = k63Var.j;
        float f18 = k63Var.k;
        float f19 = p;
        float f20 = n;
        float f21 = f;
        float f22 = (int) ((((1.0f - f17) * 0.0f) + f17) * f19);
        float f23 = f11 / f22;
        float f24 = (int) ((((1.0f - f18) * 0.0f) + f18) * f20);
        if (f23 * f24 > f14) {
            f23 = f14 / f24;
        }
        int i2 = this.d2;
        float f25 = f23;
        jn8 jn8Var = this.W4;
        if (i2 != 1 && ((this.t4 != 1 || this.n6 == 0) && jn8Var.c != null)) {
            float f26 = f22 * f25;
            float f27 = f24 * f25;
            if (f13 * f15 > f14) {
                f13 = f16;
            }
            float z = ho4.z((f12 * f13) / f21, f26, 0.0f, f26);
            float z2 = ho4.z((f15 * f13) / f21, f27, 0.0f, f27);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.d2 == 1 || k63Var.a) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                ov6 ov6Var2 = jn8Var.c;
                if (ov6Var2 != null && ov6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                ln8 ln8Var = this.F2;
                if (ln8Var != null) {
                    ln8Var.setScaleX(this.C2.getScaleX());
                }
            }
            ov6 ov6Var3 = jn8Var.c;
            if (ov6Var3 != null) {
                f6 = ov6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f25 / min) / ho4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(k63Var.d * f7, k63Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(m0c.C(k63Var.b, f19, min, f7), m0c.C(k63Var.c, f20, min, f7));
            float f28 = k63Var.g + i;
            if (f28 > 180.0f) {
                f28 -= 360.0f;
            }
            canvas.rotate(f28);
        }
        if (!this.g7.isEmpty() && (ov6Var = jn8Var.c) != null && ov6Var.l) {
            f10 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f10 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f10 - (2.0f * f5), f10);
            canvas.skew(0.0f, ho4.f(f10, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return f0(this.t4, false);
    }

    public final boolean g1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g1(android.view.MotionEvent):boolean");
    }

    public final void g2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        qn8 qn8Var = this.d;
        boolean z5 = false;
        if (qn8Var != null && qn8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yl8 yl8Var = this.V1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(yl8Var, z4, z2, this.F7);
        zl8 zl8Var = this.W1;
        if (z && z3) {
            z5 = true;
        }
        f2(zl8Var, z5, z2, this.G7);
    }

    public float getAnimationValue() {
        return this.k6;
    }

    public final Size h() {
        float f;
        int i;
        int round;
        int round2;
        if (this.g8 == 1) {
            return new Size(this.j8, this.k8);
        }
        int i2 = this.f8;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    f = 1920.0f;
                } else {
                    f = 1280.0f;
                }
            } else {
                f = 854.0f;
            }
        } else {
            f = 480.0f;
        }
        if (this.j8 > this.k8) {
            i = this.j8;
        } else {
            i = this.k8;
        }
        float f2 = f / i;
        if (this.f8 == this.g8 - 1 && f2 >= 1.0f) {
            round2 = this.j8;
            round = this.k8;
        } else {
            round = Math.round((this.k8 * f2) / 2.0f) << 1;
            round2 = Math.round((this.j8 * f2) / 2.0f) << 1;
        }
        int i3 = round2 % 4;
        if (i3 != 0 || round % 4 != 0) {
            round2 = (round2 - i3) - (round % 4);
        }
        return new Size(round2, round);
    }

    public final int h0() {
        return i0(this.t4);
    }

    public final void h1() {
        Activity activity;
        if (!bm.J1(this.E)) {
            if (!bm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.E) == null || !activity.isInMultiWindowMode())) {
                if (this.G2 != null) {
                    if (!this.P3) {
                        return;
                    }
                } else {
                    ym8 ym8Var = this.g0;
                    if (ym8Var == null || !ym8Var.y || !ym8Var.H) {
                        return;
                    }
                }
                q1();
                return;
            }
            zf4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void h2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h2(boolean, boolean):void");
    }

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        ym8 ym8Var;
        if (this.G2 != null || ((ym8Var = this.g0) != null && ym8Var.y)) {
            if (motionEvent.getX() >= ((i0(this.t4) / 3) << 1)) {
                z = true;
            } else {
                z = false;
            }
            long m0 = m0();
            long A0 = A0();
            if (m0 != -9223372036854775807L && A0 > 15000 && (!z || A0 - m0 > 10000)) {
                return true;
            }
        }
        return false;
    }

    public final int i0(int i) {
        int M;
        int width = this.f0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.d2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                M = bm.M(28.0f);
                return width - M;
            } else {
                return width;
            }
        }
        M = bm.M(32.0f);
        return width - M;
    }

    public final boolean i1(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.i1(android.view.MotionEvent):boolean");
    }

    public final void i2(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i;
        float f10;
        float f11;
        int i2;
        TextureView textureView;
        if (z && this.H3 && this.I3 && !this.F3 && (textureView = this.C2) != null) {
            this.N4 = textureView.getBitmap();
        }
        if (z) {
            this.h8 = this.f8;
        }
        AnimatorSet animatorSet = this.b8;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.b8 = new AnimatorSet();
        float f12 = 0.0f;
        if (z) {
            if (this.R4) {
                this.k0.setVisibility(0);
                View view = this.k0;
                if (this.d2 == 11) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                view.setAlpha(f11);
                View view2 = this.k0;
                if (this.d2 == 11) {
                    i2 = 1711276032;
                } else {
                    i2 = 2130706432;
                }
                view2.setBackgroundColor(i2);
            }
            this.V7.setTag(1);
            AnimatorSet animatorSet2 = this.b8;
            qp0 qp0Var = this.Q0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.V1.getEditTextHeight() + qp0Var.getHeight();
            if (this.s1) {
                i = bm.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qp0Var, property, 0.0f, editTextHeight + i);
            qp0 qp0Var2 = this.Q0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qp0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.T0, property, 0.0f, bm.M(158.0f));
            View view3 = this.k0;
            if (this.R4) {
                f10 = 0.0f;
            } else {
                f10 = 1.0f;
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(view3, property2, f10, 1.0f));
        } else {
            this.V7.setTag(null);
            AnimatorSet animatorSet3 = this.b8;
            sn8 sn8Var = this.V7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(sn8Var, property3, 0.0f, bm.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.W7, property3, 0.0f, bm.M(166.0f));
            View view4 = this.k0;
            Property property4 = View.ALPHA;
            if (this.R4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.b8.addListener(new pm8(this, z, (byte) 3));
        this.b8.setDuration(200L);
        this.b8.setInterpolator(bm.G);
        this.b8.start();
        float f13 = 0.25f;
        if (this.f1.getVisibility() == 0) {
            ViewPropertyAnimator animate = this.f1.animate();
            if (z) {
                f6 = 0.25f;
            } else {
                f6 = 1.0f;
            }
            ViewPropertyAnimator scaleX = animate.scaleX(f6);
            if (z) {
                f7 = 0.25f;
            } else {
                f7 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f7);
            if (z) {
                f8 = 0.0f;
            } else {
                f8 = 1.0f;
            }
            scaleY.alpha(f8).setDuration(200L);
        }
        if (this.g1.getVisibility() == 0) {
            ViewPropertyAnimator animate2 = this.g1.animate();
            if (z) {
                f3 = 0.25f;
            } else {
                f3 = 1.0f;
            }
            ViewPropertyAnimator scaleX2 = animate2.scaleX(f3);
            if (z) {
                f4 = 0.25f;
            } else {
                f4 = 1.0f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f4);
            if (z) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            scaleY2.alpha(f5).setDuration(200L);
        }
        if (this.h1.getVisibility() == 0) {
            ViewPropertyAnimator animate3 = this.h1.animate();
            if (z) {
                f2 = 0.25f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX3 = animate3.scaleX(f2);
            if (!z) {
                f13 = 1.0f;
            }
            ViewPropertyAnimator scaleY3 = scaleX3.scaleY(f13);
            if (!z) {
                f12 = 1.0f;
            }
            scaleY3.alpha(f12).setDuration(200L);
        }
    }

    public final boolean j(fc7 fc7Var) {
        TLRPC.Chat chat;
        if (fc7Var.k != null && fc7Var.i1() > 0 && this.w == 0 && fc7Var.T == 0 && !fc7Var.r1 && !fc7.k4(fc7Var.k) && !fc7Var.A4()) {
            zv1 zv1Var = this.k4;
            if (zv1Var == null || (!zv1Var.i8() && this.k4.h4 == 0)) {
                long E0 = fc7.E0(fc7Var.k);
                if (E0 < 0) {
                    chat = pk7.u1(this.U).M0(Long.valueOf(-E0));
                } else {
                    chat = null;
                }
                return fc7Var.u(chat);
            }
            return false;
        }
        return false;
    }

    public final float j0(boolean z) {
        int p;
        int n;
        int i;
        ImageReceiver imageReceiver = this.B4;
        if (z) {
            p = imageReceiver.n();
            n = this.B4.p();
        } else {
            p = imageReceiver.p();
            n = this.B4.n();
        }
        if (!this.s) {
            i = bm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.D1.getMeasuredHeight() - bm.M(64.0f);
        float min = Math.min(this.D1.getMeasuredWidth(), measuredHeight - i) - (bm.M(16.0f) << 1);
        return Math.max(min / p, min / n);
    }

    public final void j1() {
        final File file;
        final fc7 fc7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!k()) {
            return;
        }
        fc7 fc7Var2 = this.S4;
        File file2 = null;
        if (fc7Var2 != null) {
            if (fc7Var2.t() && !this.S4.e3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.S4.Y3()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean V4 = fc7.V4(this.S4.k);
            if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                File file3 = new File(this.S4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                uf4.I(this.U);
                file2 = uf4.P(this.S4.k, false, true);
            }
            fc7Var = fc7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = V4;
        } else {
            file = null;
            fc7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.i7 = new a0(this, this.O4, new ArrayList(this.X6), this.d);
            dn8 dn8Var = new dn8();
            dn8Var.c = false;
            v2(false, true, dn8Var);
            bm.h3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    e30 e30Var;
                    Drawable[] drawableArr = PhotoViewer.f9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair N0 = bm.N0(file4);
                    int i = photoViewer.V3;
                    photoViewer.V3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) N0.first).intValue();
                    }
                    xv6 xv6Var = new xv6(i, absolutePath, intValue, z6, 0, 0);
                    xv6Var.m(N0);
                    photoViewer.d2 = 2;
                    photoViewer.v2 = false;
                    photoViewer.d = new xm8(photoViewer, photoViewer.d, fc7Var, xv6Var, z2, z3);
                    photoViewer.q1.f();
                    if (photoViewer.T6 == null) {
                        photoViewer.T6 = VelocityTracker.obtain();
                    }
                    photoViewer.I7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    zv1 zv1Var = photoViewer.k4;
                    if (zv1Var != null && zv1Var.b0 != null && zv1Var.V7()) {
                        photoViewer.k4.b0.V();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.M0.setAlpha(255);
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(xv6Var), 0, null);
                    qp0 qp0Var = photoViewer.Q0;
                    float f3 = 96.0f;
                    if (photoViewer.s1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    qp0Var.setTranslationY(bm.M(f));
                    xk3 xk3Var = photoViewer.T0;
                    if (photoViewer.s1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    xk3Var.setTranslationY(bm.M(f2));
                    photoViewer.G.setTranslationY(-e30Var.getHeight());
                    in8 in8Var = photoViewer.R1;
                    if (photoViewer.s1) {
                        f3 = 154.0f;
                    }
                    in8Var.setTranslationY(bm.M(f3));
                    photoViewer.H();
                    photoViewer.r2();
                    photoViewer.I7 = (byte) 0;
                }
            }, dn8Var.a);
            return;
        }
        e2();
    }

    public final void j2() {
        long a;
        if (this.E != null) {
            zv1 zv1Var = this.k4;
            if (zv1Var != null) {
                a = zv1Var.a();
            } else {
                qn8 qn8Var = this.d;
                if (qn8Var != null) {
                    a = qn8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            dk.H(this.E, j, -1L, 0, false, new nk8(this), null, new ak(-1, -14342875, 520093695, -1, -115203550, 620756991, p0c.v0(null, p0c.Bi, false), p0c.v0(null, p0c.xi, false), p0c.v0(null, p0c.zi, false)), null);
        }
    }

    public final boolean k() {
        zv1 zv1Var = this.k4;
        if (zv1Var != null) {
            if (zv1Var.f == null) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null && !bf2.r0(chat)) {
                    if (bf2.p(this.k4.e) || bf2.u(this.k4.e)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final defpackage.ak2 k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():ak2");
    }

    public final void k1(ArrayList arrayList, int i, ma8 ma8Var) {
        n1(null, null, null, null, null, arrayList, null, i, ma8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        ctc ctcVar;
        fc7 fc7Var;
        boolean z2;
        mn8 mn8Var = this.f0;
        this.e0.softInputMode = 48;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        zv1 zv1Var = this.k4;
        if (zv1Var != null && zv1Var.b0 != null && zv1Var.getFragmentView() != null) {
            ps1 ps1Var = this.k4.b0;
            if (ps1Var.o3) {
                ps1Var.h2();
                z2 = true;
            } else {
                z2 = false;
            }
            bm.k3(this.k4.getParentActivity(), this.c);
            this.k4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (ctcVar = this.G2) != null && ctcVar.S() > 1500 && (fc7Var = this.S4) != null && fc7.V4(fc7Var.k)) {
            num = Integer.valueOf((int) (this.G2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            fc7 fc7Var2 = (fc7) arrayList.get(0);
            String K = bf2.K(pk7.u1(this.U).M0(Long.valueOf(-fc7.E0(fc7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                j47.u(sb, pk7.u1(this.U).P2, "/", K, "/");
                sb.append(fc7Var2.i1());
                str = sb.toString();
            }
        }
        dm8 dm8Var = new dm8(this, this.E, this.k4, arrayList, str, num, mn8Var, z);
        dm8Var.s0(false);
        dm8Var.getWindow().setSoftInputMode(48);
        bm.h3(new b08(this, dm8Var, (byte) 28), 250L);
        dm8Var.show();
    }

    public final void l() {
        AnimatorSet animatorSet;
        View view = this.A2;
        if (view != null) {
            view.animate().setListener(null).cancel();
            this.A2.setAlpha(0.0f);
        }
        AnimatorSet animatorSet2 = this.B2;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.B2 = null;
        }
        si8 si8Var = this.D1;
        if (si8Var != null && (animatorSet = si8Var.s) != null) {
            animatorSet.cancel();
            si8Var.s = null;
            si8Var.f = false;
        }
    }

    public final defpackage.fsc l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():fsc");
    }

    public final void l1(TLRPC.FileLocation fileLocation, gu5 gu5Var, kn8 kn8Var) {
        n1(null, fileLocation, gu5Var, null, null, null, null, 0, kn8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void l2(boolean z, boolean z2) {
        Integer num;
        boolean z3;
        Integer num2;
        boolean z4;
        boolean z5;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        float f3;
        boolean z6 = true;
        Integer num3 = 1;
        gfb gfbVar = this.o5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            gfbVar.animate().setListener(null).cancel();
            gfb gfbVar2 = this.o5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            gfbVar2.setVisibility(i2);
            this.o5.setAlpha(this.Q0.getAlpha());
            this.r5.animate().setListener(null).cancel();
            am8 am8Var = this.r5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            am8Var.setVisibility(i3);
            am8 am8Var2 = this.r5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            am8Var2.setAlpha(f3);
        } else if (z) {
            if (gfbVar.getTag() == null) {
                this.o5.animate().setListener(null).cancel();
                this.r5.animate().setListener(null).cancel();
                if (this.o5.getVisibility() != 0) {
                    this.o5.setVisibility(0);
                    this.o5.animate().alpha(1.0f).start();
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                }
            }
        } else if (gfbVar.getTag() != null) {
            this.o5.animate().setListener(null).cancel();
            this.o5.animate().alpha(0.0f).setListener(new xk4(this.o5)).start();
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new xk4(this.r5)).start();
        }
        gfb gfbVar3 = this.o5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        gfbVar3.setTag(num);
        if (z && this.s5.o0 != 1 && !this.C7) {
            z3 = true;
        } else {
            z3 = false;
        }
        en8 en8Var = this.s5;
        if (!z2) {
            en8Var.animate().setListener(null).cancel();
            en8 en8Var2 = this.s5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            en8Var2.setVisibility(i);
            en8 en8Var3 = this.s5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            en8Var3.setAlpha(f2);
        } else if (z3) {
            if (en8Var.getTag() == null) {
                this.s5.animate().setListener(null).cancel();
                if (this.s5.getVisibility() != 0) {
                    this.s5.setVisibility(0);
                }
                this.s5.animate().alpha(1.0f).start();
            }
        } else if (en8Var.getTag() != null) {
            this.s5.animate().setListener(null).cancel();
            this.s5.animate().alpha(0.0f).setListener(new xk4(this.s5)).start();
        }
        en8 en8Var4 = this.s5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        en8Var4.setTag(num2);
        if (z && this.s5.o0 == 1 && !this.C7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        gfb gfbVar4 = this.o5;
        if (z && this.s5.o0 == 1 && this.x5.u0 && !this.u5.u0 && !this.v5.u0) {
            z5 = true;
        } else {
            z5 = false;
        }
        gfbVar4.setOutlineVisible(z5);
        if (!z || this.s5.o0 != 1 || this.u5.u0 || this.v5.u0) {
            z6 = false;
        }
        en8 en8Var5 = this.x5;
        if (!z2) {
            en8Var5.animate().setListener(null).cancel();
            en8 en8Var6 = this.x5;
            if (z6) {
                i4 = 0;
            }
            en8Var6.setVisibility(i4);
            en8 en8Var7 = this.x5;
            if (z6) {
                f4 = 1.0f;
            }
            en8Var7.setAlpha(f4);
            en8 en8Var8 = this.x5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            en8Var8.setScaleX(f);
            en8 en8Var9 = this.x5;
            if (!z6) {
                f5 = 0.8f;
            }
            en8Var9.setScaleY(f5);
        } else if (z6) {
            if (en8Var5.getTag() == null) {
                this.x5.animate().setListener(null).cancel();
                if (this.x5.getVisibility() != 0) {
                    this.x5.setVisibility(0);
                }
                vu8.u(this.x5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), a73.h, 400L);
            }
        } else if (en8Var5.getTag() != null) {
            this.x5.animate().setListener(null).cancel();
            vu8.u(this.x5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new xk4(this.x5)), a73.h, 400L);
        }
        en8 en8Var10 = this.x5;
        if (!z6) {
            num3 = null;
        }
        en8Var10.setTag(num3);
    }

    public final void m() {
        if (this.d2 == 11) {
            en8 en8Var = this.s5;
            if (en8Var.o0 == 2) {
                en8Var.setCutOutState(true);
                h2(true, true);
                this.o5.g();
                this.f0.invalidate();
            }
        }
    }

    public final long m0() {
        ym8 ym8Var = this.g0;
        if (ym8Var != null && ym8Var.y) {
            return ym8Var.getCurrentPosition();
        }
        ctc ctcVar = this.G2;
        if (ctcVar == null) {
            return 0L;
        }
        return ctcVar.S();
    }

    public final boolean m1(fc7 fc7Var, zv1 zv1Var, long j, long j2, long j3, kn8 kn8Var) {
        return n1(fc7Var, null, null, null, null, null, null, 0, kn8Var, zv1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        ym8 ym8Var;
        Object tag = this.s3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.s3.s && ((ym8Var = this.g0) == null || !ym8Var.y || ym8Var.w.isEmpty())) {
                    this.u3 = true;
                    return;
                }
            } else {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.t3;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        km8 km8Var = this.s3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        km8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.t3 = animatorSet2;
        km8 km8Var2 = this.s3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(km8Var2, property, f);
        km8 km8Var3 = this.s3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(km8Var3, property2, f2);
        km8 km8Var4 = this.s3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(km8Var4, property3, f4);
        km8 km8Var5 = this.s3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = bm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(km8Var5, property4, f3));
        this.t3.setDuration(380L);
        this.t3.setInterpolator(a73.h);
        this.t3.addListener(new gm8(this, (byte) 1));
        this.t3.start();
    }

    public final void n() {
        Runnable runnable = this.I2;
        if (runnable != null) {
            bm.r(runnable);
            this.I2 = null;
        }
    }

    public final TLObject n0(int i, long[] jArr) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.d7;
        if (!arrayList.isEmpty()) {
            if (i >= arrayList.size()) {
                return null;
            }
            if (jArr != null) {
                jArr[0] = ((i9a) arrayList.get(i)).b.size;
            }
            return (TLObject) arrayList.get(i);
        }
        ArrayList arrayList2 = this.Z6;
        if (!arrayList2.isEmpty()) {
            if (i >= arrayList2.size()) {
                return null;
            }
            if (jArr != null) {
                ArrayList arrayList3 = this.b7;
                if (arrayList3.get(i) != null) {
                    jArr[0] = ((Long) arrayList3.get(i)).longValue();
                }
            }
            ArrayList arrayList4 = this.a7;
            if (arrayList4.get(i) == null) {
                return null;
            }
            return ((gu5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.X6;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        fc7 fc7Var = (fc7) arrayList5.get(i);
        TLRPC.Message message = fc7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = uf4.y(fc7Var.p0, bm.b1(false), false, null, false);
            if (y != null) {
                if (jArr != null) {
                    long j = y.size;
                    jArr[0] = j;
                    if (j == 0) {
                        jArr[0] = -1;
                    }
                }
                return y;
            } else if (jArr != null) {
                jArr[0] = -1;
            }
        } else {
            TLRPC.MessageMedia messageMedia = fc7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = uf4.y(document.thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j2 = y2.size;
                        jArr[0] = j2;
                        if (j2 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return y2;
                }
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y3 = uf4.y(photo.sizes, bm.b1(false), false, null, true);
                    if (y3 != null) {
                        if (jArr != null) {
                            long j3 = y3.size;
                            jArr[0] = j3;
                            if (j3 == 0) {
                                jArr[0] = -1;
                            }
                        }
                        return y3;
                    } else if (jArr != null) {
                        jArr[0] = -1;
                    }
                }
            } else if (((fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && fc7.r1(fc7Var.k).photo != null) || ((fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(fc7Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = uf4.y(fc7Var.p0, bm.b1(true), false, null, true);
                if (y4 != null) {
                    if (jArr != null) {
                        long j4 = y4.size;
                        jArr[0] = j4;
                        if (j4 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return y4;
                } else if (jArr != null) {
                    jArr[0] = -1;
                }
            } else if (fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) fc7.r1(fc7Var.k)).photo;
            } else {
                if (fc7Var.I0() != null && fc7.g3(fc7Var.I0())) {
                    TLRPC.PhotoSize y5 = uf4.y(fc7Var.I0().thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j5 = y5.size;
                        jArr[0] = j5;
                        if (j5 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return y5;
                }
            }
        }
        return null;
    }

    public final boolean n1(fc7 fc7Var, TLRPC.FileLocation fileLocation, gu5 gu5Var, gu5 gu5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, qn8 qn8Var, zv1 zv1Var, long j, long j2, long j3, boolean z, nn8 nn8Var, Integer num) {
        TLRPC.Message message;
        qn8 qn8Var2;
        iu1 iu1Var;
        iu1 iu1Var2;
        iu1 iu1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.E != null && !photoViewer.e && ((qn8Var != null || !photoViewer.q()) && (fc7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || gu5Var != null || nn8Var != null))) {
            rn8 M = qn8Var.M(fc7Var, fileLocation, i, true, false);
            WindowManager windowManager = (WindowManager) photoViewer.E.getSystemService("window");
            if (photoViewer.R5) {
                try {
                    windowManager.removeView(photoViewer.h0);
                    photoViewer.b1();
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = photoViewer.e0;
                layoutParams.type = 99;
                layoutParams.flags = -2147286784;
                if ((zv1Var != null && zv1Var.h != null) || ((photoViewer.y5 != 0 && pk7.u1(photoViewer.U).F2(photoViewer.y5)) || ((fc7Var != null && (pk7.u1(photoViewer.U).F2(fc7.E0(fc7Var.k)) || ((message = fc7Var.k) != null && message.noforwards))) || ((fc7Var != null && fc7Var.D2()) || photoViewer.N0(nn8Var))))) {
                    photoViewer.e0.flags |= 8192;
                    bm.j2();
                } else {
                    photoViewer.e0.flags &= -8193;
                    bm.j2();
                }
                photoViewer.e0.softInputMode = 272;
                photoViewer.h0.setFocusable(false);
                photoViewer.f0.setFocusable(false);
                windowManager.addView(photoViewer.h0, photoViewer.e0);
                Activity activity = photoViewer.E;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).a1.add(photoViewer.t1);
                }
                if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = photoViewer.h0.findOnBackInvokedDispatcher()) != null) {
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(photoViewer, (byte) 2));
                }
                photoViewer.w7 = false;
                photoViewer.v2 = false;
                photoViewer.P = true;
                photoViewer.Q = false;
                photoViewer.z3 = true;
                photoViewer.E2 = false;
                photoViewer.k4 = zv1Var;
                photoViewer.s4 = num != null;
                wl8 wl8Var = photoViewer.h1;
                if (wl8Var != null) {
                    wl8Var.setImage((Bitmap) null);
                }
                photoViewer.N.c("");
                photoViewer.N.a("", false);
                on8 on8Var = photoViewer.O;
                if (on8Var != null) {
                    on8Var.b(0, 0, false);
                    photoViewer.O.d(false, false);
                }
                photoViewer.G.setTitleScrollNonFitText(false);
                xcd xcdVar = photoViewer.J7;
                if (xcdVar != null) {
                    xcdVar.a();
                    photoViewer.J7 = null;
                }
                xcd xcdVar2 = (xcd) new tv0(xw7.f(photoViewer.U), photoViewer).b;
                xcdVar2.c(xw7.q4);
                xcdVar2.b(xw7.b2);
                xcdVar2.b(xw7.a2);
                xcdVar2.b(xw7.y3);
                xcdVar2.b(xw7.Z1);
                xcdVar2.b(xw7.Y);
                xcdVar2.b(xw7.X);
                xcdVar2.b(xw7.k3);
                xcdVar2.b(xw7.v);
                xcdVar2.b(xw7.e2);
                xcdVar2.b(xw7.d2);
                xcdVar2.b(xw7.o0);
                xcdVar2.b(xw7.A1);
                photoViewer.J7 = xcdVar2;
                photoViewer.d = qn8Var;
                photoViewer.H5 = j2;
                photoViewer.D5 = j;
                photoViewer.E5 = (zv1Var == null || (iu1Var3 = zv1Var.E0) == null || !iu1Var3.O) ? null : zv1Var.G3;
                photoViewer.F5 = (zv1Var == null || (iu1Var2 = zv1Var.E0) == null || !iu1Var2.O) ? null : zv1Var.J3;
                photoViewer.G5 = (zv1Var == null || (iu1Var = zv1Var.E0) == null || !iu1Var.O) ? false : true;
                photoViewer.C5 = j3;
                photoViewer.q1.f();
                photoViewer.j7 = nn8Var;
                photoViewer.p2 = null;
                if (photoViewer.T6 == null) {
                    photoViewer.T6 = VelocityTracker.obtain();
                }
                photoViewer.e = true;
                photoViewer.f = true;
                photoViewer.B2(false, false);
                photoViewer.m2 = !z;
                if (!z) {
                    photoViewer.u2(false, false);
                } else if (photoViewer.d2 == 1) {
                    photoViewer.E();
                    photoViewer.u2(false, false);
                } else {
                    photoViewer.u2(true, false);
                }
                photoViewer.h0.setClipChildren(false);
                photoViewer.k0.setVisibility(0);
                photoViewer.e3 = 0.0f;
                photoViewer.V2 = false;
                photoViewer.U2 = false;
                if (M != null) {
                    photoViewer.r4 = true;
                    photoViewer.m4 = (byte) 1;
                    if (fc7Var != null) {
                        int i2 = fc7Var.K1;
                        fn l = M.o ? M.a.l() : null;
                        photoViewer.k2 = l;
                        if (l != null) {
                            if (fc7.V4(fc7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.u0 = false;
                                imageReceiver.v0();
                                if (MediaController.y().H(fc7Var)) {
                                    photoViewer.e3 = fc7Var.b0;
                                }
                                photoViewer.V2 = photoViewer.S2 == null && !uf4.I(i2).W(fc7Var.I0(), true) && (photoViewer.k2.s() || !uf4.I(i2).W(fc7Var.I0(), false));
                                photoViewer.k2 = null;
                            } else if (fc7Var.p2().size() > 1) {
                                photoViewer.k2 = null;
                            }
                        }
                    } else if (nn8Var != null) {
                        fn l2 = M.o ? M.a.l() : null;
                        photoViewer.k2 = l2;
                        if (l2 != null && nn8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.u0 = false;
                            imageReceiver2.v0();
                            TLObject d = nn8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.V2 = photoViewer.S2 == null && document != null && !uf4.I(photoViewer.U).W(document, true) && (photoViewer.k2.s() || !uf4.I(photoViewer.U).W(document, false));
                            photoViewer.k2 = null;
                        }
                    }
                    photoViewer.e1(fc7Var, fileLocation, gu5Var, gu5Var2, arrayList, arrayList2, list, i, M);
                    if (photoViewer.d2 == 1) {
                        photoViewer.D1.setVisibility(0);
                        photoViewer.D1.setAlpha(0.0f);
                        photoViewer.D1.setFreeform(false);
                    }
                    ImageReceiver imageReceiver3 = M.a;
                    RectF rectF = imageReceiver3.Q0;
                    float f = rectF.left;
                    float f2 = rectF.top;
                    int i3 = imageReceiver3.V;
                    fn l3 = imageReceiver3.l();
                    int i4 = l3 != null ? l3.d[2] : 0;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    ClippingImageView[] c0 = photoViewer.c0(M);
                    photoViewer.l6 = 1.0f;
                    for (int i5 = 0; i5 < c0.length; i5++) {
                        ClippingImageView clippingImageView = c0[i5];
                        boolean z2 = M.r;
                        clippingImageView.O = photoViewer.j4;
                        clippingImageView.L = true;
                        clippingImageView.N = z2;
                        clippingImageView.setVisibility(0);
                        c0[i5].setRadius(M.h);
                        ClippingImageView clippingImageView2 = c0[i5];
                        int i6 = M.a.W;
                        clippingImageView2.e = i3;
                        clippingImageView2.f = i6;
                        clippingImageView2.setImageBitmap(M.e);
                    }
                    photoViewer.G0();
                    if (photoViewer.d2 == 1) {
                        photoViewer.D1.setAspectRatio(1.0f);
                    }
                    ViewGroup.LayoutParams layoutParams2 = photoViewer.i0.getLayoutParams();
                    layoutParams2.width = (int) rectF.width();
                    int height = (int) rectF.height();
                    layoutParams2.height = height;
                    if (layoutParams2.width <= 0) {
                        layoutParams2.width = 100;
                    }
                    if (height <= 0) {
                        layoutParams2.height = 100;
                    }
                    for (int i7 = 0; i7 < c0.length; i7++) {
                        if (c0.length <= 1 && !M.r) {
                            c0[i7].setAlpha(1.0f);
                        } else {
                            c0[i7].setAlpha(0.0f);
                        }
                        c0[i7].setPivotX(0.0f);
                        c0[i7].setPivotY(0.0f);
                        c0[i7].setScaleX(M.k);
                        c0[i7].setScaleY(M.k);
                        c0[i7].setTranslationX((rectF.left * M.k) + M.b);
                        c0[i7].setTranslationY((rectF.top * M.k) + M.c);
                        c0[i7].setLayoutParams(layoutParams2);
                    }
                    photoViewer = this;
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new v(this, c0, layoutParams2, f, M, f2, qn8Var, list, num));
                } else {
                    if (list != null && photoViewer.d2 != 3 && ((qn8Var2 = photoViewer.d) == null || !qn8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.e1(fc7Var, fileLocation, gu5Var, gu5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.G0();
                    photoViewer.J1();
                    zv1 zv1Var2 = photoViewer.k4;
                    if (zv1Var2 != null) {
                        zv1Var2.h6();
                        UndoView undoView = zv1Var2.O3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.k4.getFragmentView().invalidate();
                    }
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, qn8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.E.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(wi6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return false;
    }

    public final void n2(boolean z, boolean z2) {
        int i;
        FrameLayout frameLayout = this.Y7;
        Integer num = null;
        if (!z2) {
            frameLayout.animate().setListener(null).cancel();
            FrameLayout frameLayout2 = this.Y7;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            this.Z7.setTranslationY(0.0f);
            this.Y7.setAlpha(this.Q0.getAlpha());
        } else if (z) {
            if (frameLayout.getTag() == null) {
                if (this.Y7.getVisibility() != 0) {
                    this.Y7.setVisibility(0);
                    this.Y7.setAlpha(this.Q0.getAlpha());
                    this.Z7.setTranslationY(bm.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.H7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.H7.cancel();
                }
                vl8 vl8Var = this.Z7;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vl8Var, View.TRANSLATION_Y, vl8Var.getTranslationY(), 0.0f);
                this.H7 = ofFloat;
                ofFloat.setDuration(220L);
                this.H7.setInterpolator(a73.f);
                this.H7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.H7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.H7.cancel();
            }
            vl8 vl8Var2 = this.Z7;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vl8Var2, View.TRANSLATION_Y, vl8Var2.getTranslationY(), bm.M(58.0f));
            this.H7 = ofFloat2;
            ofFloat2.addListener(new xk4(this.Y7));
            this.H7.setDuration(220L);
            this.H7.setInterpolator(a73.f);
            this.H7.start();
        }
        FrameLayout frameLayout3 = this.Y7;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.Y7.setTranslationY(this.Q0.getTranslationY() - (this.V1.getAlpha() * o40.d(46.0f, this.V1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.Y7;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void o() {
        TextureView textureView;
        if (this.c8 != -1 && (textureView = this.C2) != null) {
            this.c8 = -1L;
            this.A2.animate().alpha(1.0f).setInterpolator(a73.j).setDuration(85L).setListener(new sa8(this, textureView.getBitmap(), (byte) 1)).start();
        }
    }

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, qn8 qn8Var) {
        return n1((fc7) arrayList.get(i), null, null, null, arrayList, null, null, i, qn8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        ctc ctcVar;
        if (this.s1 && (ctcVar = this.G2) != null && !ctcVar.c0() && !U0()) {
            if (!this.r || this.d2 == 1) {
                this.G2.A0(0.0f);
            }
            this.H2 = false;
            C2();
        }
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        if (!this.N6 && this.O0.getVisibility() != 0) {
            boolean[] zArr = this.x1;
            if (!zArr[0] && !zArr[1]) {
                float x = motionEvent.getX();
                int min = Math.min(135, this.f0.getMeasuredWidth() / 8);
                if (x < min) {
                    if (this.A4.C()) {
                        zArr[0] = true;
                        this.f0.invalidate();
                        return false;
                    }
                } else if (x > this.f0.getMeasuredWidth() - min && this.C4.C()) {
                    zArr[1] = true;
                    this.f0.invalidate();
                }
            }
        }
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.Z5 != 1.0f && this.d2 != 11) {
            this.U6.abortAnimation();
            this.U6.fling(Math.round(this.W5), Math.round(this.X5), Math.round(f), Math.round(f2), (int) this.D6, (int) this.E6, (int) this.F6, (int) this.G6);
            this.f0.postInvalidate();
            return false;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.onSingleTapUp(android.view.MotionEvent):boolean");
    }

    public final void p() {
        float f;
        s6 s6Var = this.B0;
        if (s6Var != null) {
            if (this.g2) {
                f = -bm.M(4.0f);
            } else {
                f = 0.0f;
            }
            s6Var.setTranslationX(f);
        }
        t7 t7Var = this.F0;
        if (t7Var != null) {
            S1(t7Var, this.g2, false);
        }
        boolean z = this.f2;
        if (z && this.J == null) {
            qm0 c = this.Z.c(this.H, null, false);
            c.q(v7e.i(this.w2));
            c.s(bm.M(20.0f));
            c.r(bm.M(7.0f));
            int M = bm.M(54.0f);
            int M2 = bm.M(54.0f);
            Matrix matrix = dm0.a;
            this.J = new cm0(M, M2, c);
        }
        ImageView imageView = this.H;
        if (z) {
            bdf.a(imageView);
            this.H.setBackground(this.J);
            return;
        }
        imageView.setStateListAnimator(null);
        this.H.setBackground(this.I);
    }

    public final void p1(List list, int i, int i2, boolean z, qn8 qn8Var, zv1 zv1Var) {
        boolean z2;
        jo joVar;
        int i3 = i2;
        this.i2 = z;
        xk3 xk3Var = this.T0;
        int i4 = 0;
        if (xk3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xk3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.T0.setResourceId(2131232724);
                    layoutParams.bottomMargin = bm.M(1.0f);
                } else {
                    this.T0.setResourceId(2131231203);
                    this.T0.setPadding(0, bm.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = bm.M(1.0f);
                }
            } else {
                this.T0.setResourceId(2131232724);
                layoutParams.bottomMargin = bm.M(1.0f);
            }
            this.T0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.o5 != null) {
            this.C7 = false;
            ImageView imageView = this.d1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            en8 en8Var = this.x5;
            if (en8Var != null) {
                en8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList = this.q5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        boolean z3 = this.e;
        BackgroundDrawable backgroundDrawable = this.M0;
        if (z3 && this.d2 != i3 && i3 == 1) {
            this.d2 = i3;
            this.v2 = false;
            this.N.c("");
            this.N.a("", false);
            this.d = qn8Var;
            this.H5 = 0L;
            this.D5 = 0L;
            this.q1.f();
            this.j7 = null;
            if (this.T6 == null) {
                this.T6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            B2(false, false);
            this.m2 = false;
            E();
            u2(false, false);
            this.e3 = 0.0f;
            this.V2 = false;
            this.U2 = false;
            X0();
            backgroundDrawable.setAlpha(255);
            this.f0.setAlpha(1.0f);
            e1(null, null, null, null, null, null, list, i, null);
            G0();
            J1();
        } else if (z3 && this.d2 != i3 && i3 == 11) {
            this.d2 = i3;
            this.v2 = false;
            this.N.c("");
            this.N.a("", false);
            this.d = qn8Var;
            this.H5 = 0L;
            this.D5 = 0L;
            this.q1.f();
            this.j7 = null;
            if (this.T6 == null) {
                this.T6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            B2(false, false);
            this.e3 = 0.0f;
            this.V2 = false;
            this.U2 = false;
            X0();
            backgroundDrawable.setAlpha(255);
            this.f0.setAlpha(1.0f);
            e1(null, null, null, null, null, null, list, i, null);
        } else {
            this.d2 = i3;
            if (i3 == 12) {
                this.d2 = 0;
                this.e2 = true;
                i3 = 0;
            }
            if (i3 == 14) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.g2 = z2;
            if (i3 == 13 || z2) {
                this.d2 = 0;
                this.f2 = true;
            }
            this.a.a(z2, false);
            if (this.d2 == 11) {
                this.k0.setBackgroundColor(-16777216);
            }
            pn8 pn8Var = this.N;
            if (pn8Var != null && (joVar = pn8Var.d) != null) {
                if (this.f2) {
                    i4 = 8;
                }
                joVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, qn8Var, zv1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void p2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.p2(int):void");
    }

    public final boolean q() {
        if (this.m4 != 0) {
            I0();
            if (Math.abs(this.n4 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.o4;
                if (runnable != null) {
                    runnable.run();
                    this.o4 = null;
                }
                this.m4 = (byte) 0;
            }
        }
        if (this.m4 == 0) {
            return false;
        }
        return true;
    }

    public final String q0(int i) {
        TLRPC.WebDocument webDocument;
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    i9a i9aVar = (i9a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(i9aVar.b.dc_id);
                    sb.append("_");
                    return j47.p(sb, i9aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.Z6;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.X6;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.g7.isEmpty()) {
                        if (i < this.g7.size()) {
                            Object obj = this.g7.get(i);
                            if (obj instanceof bw6) {
                                bw6 bw6Var = (bw6) obj;
                                TLRPC.PhotoSize photoSize = bw6Var.L;
                                if (photoSize != null) {
                                    return uf4.t(null, photoSize);
                                }
                                TLRPC.Document document = bw6Var.J;
                                if (document != null) {
                                    return uf4.t(null, document);
                                }
                                return Utilities.a(bw6Var.C) + "." + fu5.x(bw6Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return uf4.t(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return uf4.t(null, uf4.y(photo.sizes, bm.b1(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(fu5.x(webDocument2.url, uf4.J(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        nn8 nn8Var = this.j7;
                        if (nn8Var != null) {
                            return nn8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        gu5 gu5Var = (gu5) arrayList2.get(i);
                        gu5 gu5Var2 = (gu5) this.a7.get(i);
                        if (gu5Var != null) {
                            if (gu5Var2 != null && gu5Var2 != gu5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(gu5Var2.f.volume_id);
                                sb3.append("_");
                                return nu9.l(sb3, gu5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(gu5Var.f.volume_id);
                            sb4.append("_");
                            return nu9.l(sb4, gu5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((fc7) arrayList3.get(i)).k;
                    Pattern pattern = uf4.J;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = uf4.y(arrayList4, bm.b1(false), false, null, false)) != null) {
                                    return uf4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (fc7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return uf4.t(null, fc7.r1(message).document);
                        } else {
                            if (fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = fc7.r1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = uf4.y(arrayList5, bm.b1(true), false, null, true)) != null) {
                                    return uf4.t(null, y2);
                                }
                                return "";
                            } else if (fc7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (fc7.r1(message).webpage.document != null) {
                                    return uf4.t(null, fc7.r1(message).webpage.document);
                                }
                                if (fc7.r1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = fc7.r1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = uf4.y(arrayList6, bm.b1(false), false, null, false)) != null) {
                                        return uf4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((fc7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) fc7.r1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + fu5.x(webDocument.url, uf4.J(webDocument.mime_type));
                            } else {
                                return "";
                            }
                        }
                    }
                    return "";
                }
            }
        }
        return null;
    }

    public final void q1() {
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            ctcVar.f0();
            return;
        }
        ym8 ym8Var = this.g0;
        if (ym8Var != null) {
            ym8Var.e();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.S4 != null) {
            x1(false);
            uf4.I(this.U).g(this.S4.I0());
        } else if (this.h5 != null) {
            TLObject d = this.j7.d(this.O4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                uf4.I(this.U).g((TLRPC.Document) d);
            }
        }
        tk5 tk5Var = this.m1;
        if (tk5Var != null) {
            tk5Var.setAnimateBackground(true);
        }
        this.Y2 = false;
        M1(z, true, false, this.O4 + i);
        if (b2(this.S4) || a2(this.O4)) {
            this.Y2 = true;
            Z0(true);
            v(0, true);
        }
        t();
        try {
            gp.b(0);
            if (vj2.K().N()) {
                vj2.K().a0(k0());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void r(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            ap8 ap8Var = this.w3;
            if (ap8Var != null) {
                ap8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
                this.w3.invalidate();
            }
        } else if (this.G3 == 2) {
            ImageView imageView = this.x3;
            if (imageView != null && !this.Z8) {
                imageView.setVisibility(4);
                this.x3.setImageDrawable(null);
                Bitmap bitmap = this.C3;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.C3 = null;
                }
            }
            this.L3 = false;
            if (this.E2) {
                view = this.D2;
            } else {
                view = this.C2;
            }
            om8 om8Var = this.z2;
            if (om8Var != null) {
                int[] iArr = this.A3;
                om8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.f0.getTranslationY());
                ImageView imageView2 = this.x3;
                Rect rect = this.t2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.z2.getX());
                }
                ln8 ln8Var = this.F2;
                if (ln8Var != null) {
                    ln8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ek8(this, (byte) 5));
                if (this.E2) {
                    x = 0.0f;
                } else {
                    x = iArr[0] - this.z2.getX();
                }
                if (this.E2) {
                    y = 0.0f;
                } else {
                    y = iArr[1] - this.z2.getY();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ofFloat);
                ImageView imageView3 = this.x3;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(imageView3, property, 1.0f));
                ImageView imageView4 = this.x3;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(imageView4, property2, 1.0f));
                ImageView imageView5 = this.x3;
                Property property3 = View.TRANSLATION_X;
                if (this.E2) {
                    f = 0.0f;
                } else {
                    f = iArr[0];
                }
                arrayList.add(ObjectAnimator.ofFloat(imageView5, property3, f));
                ImageView imageView6 = this.x3;
                Property property4 = View.TRANSLATION_Y;
                if (this.E2) {
                    f2 = 0.0f;
                } else {
                    f2 = iArr[1];
                }
                arrayList.add(ObjectAnimator.ofFloat(imageView6, property4, f2));
                arrayList.add(ObjectAnimator.ofFloat(view, property, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, property2, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, property3, x));
                arrayList.add(ObjectAnimator.ofFloat(view, property4, y));
                arrayList.add(ObjectAnimator.ofInt(this.M0, to.d, 255));
                ln8 ln8Var2 = this.F2;
                if (ln8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(ln8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property4, y));
                }
                v0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new fl(this, view, (byte) 21));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.D2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new fm8(this, view, (byte) 1));
                animatorSet.start();
                dn8 dn8Var = new dn8();
                dn8Var.c = false;
                dn8Var.d = false;
                dn8Var.a = (short) 250;
                dn8Var.b = decelerateInterpolator;
                v2(true, true, dn8Var);
                this.G3 = (byte) 0;
            }
        }
    }

    public final gu5 r0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((i9a) arrayList.get(i)).b.size;
                    }
                    i9a i9aVar = (i9a) arrayList.get(i);
                    if (i9aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = i9aVar;
                    return obj;
                }
            } else {
                ArrayList arrayList2 = this.Z6;
                if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        if (jArr != null) {
                            ArrayList arrayList3 = this.b7;
                            if (arrayList3.get(i) != null) {
                                jArr[0] = ((Long) arrayList3.get(i)).longValue();
                            }
                        }
                        return (gu5) this.a7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.X6;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        fc7 fc7Var = (fc7) arrayList4.get(i);
                        TLRPC.Message message = fc7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = uf4.y(fc7Var.p0, bm.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return gu5.f(y, fc7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = fc7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return gu5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = uf4.y(photo.sizes, bm.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return gu5.f(y2, fc7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && fc7.r1(fc7Var.k).photo != null) || ((fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(fc7Var.k).webpage != null)) {
                                if (fc7.D3(fc7Var.k)) {
                                    return gu5.b(fc7Var.I0());
                                }
                                TLRPC.PhotoSize y3 = uf4.y(fc7Var.p0, bm.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return gu5.f(y3, fc7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return gu5.p(vbd.c(((TLRPC.TL_messageMediaInvoice) fc7.r1(fc7Var.k)).webPhoto));
                            } else {
                                if (fc7Var.I0() != null) {
                                    TLRPC.Document I0 = fc7Var.I0();
                                    if (this.B5 == 5) {
                                        return gu5.b(I0);
                                    }
                                    if (fc7.g3(fc7Var.I0())) {
                                        TLRPC.PhotoSize y4 = uf4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return gu5.c(y4, I0);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void r1(boolean z) {
        cd9 x;
        jn8 jn8Var = this.W4;
        ArrayList arrayList = jn8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                dsc dscVar = (dsc) jn8Var.e.get(i);
                if (dscVar.a == 0 && (dscVar.b & 1) != 0) {
                    View view = dscVar.I;
                    if ((view instanceof mf0) && (x = ((mf0) view).getImageReceiver().x()) != null) {
                        if (z) {
                            x.start();
                        } else {
                            x.stop();
                        }
                    }
                }
            }
        }
    }

    public final void r2() {
        float f;
        boolean z;
        int i;
        sm8 sm8Var;
        int i2;
        sm8 sm8Var2;
        this.p6 = null;
        this.Q0.setVisibility(8);
        this.T0.setVisibility(8);
        this.o0.setVisibility(8);
        this.f1.setVisibility(8);
        this.g1.setVisibility(8);
        this.h1.setVisibility(8);
        si8 si8Var = this.D1;
        if (si8Var != null) {
            si8Var.setVisibility(4);
        }
        this.p1.setVisibility(8);
        this.p1.setAlpha(0.0f);
        this.p1.setTranslationY(-bm.M(10.0f));
        this.P0.setRotationX(0.0f);
        this.p1.setEnabled(false);
        this.L = false;
        if (this.j2) {
            this.R1.setVisibility(4);
        }
        int i3 = this.d2;
        if (i3 == 0 || i3 == 4 || ((i3 == 2 || i3 == 5) && this.g7.size() > 1)) {
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            E2();
        }
        g2(false, true);
        l2(false, true);
        Bitmap m = this.B4.m();
        float f2 = this.Z5;
        if (this.d2 == 11) {
            this.h6 = this.X5;
            this.g6 = this.W5;
            this.i6 = f2;
            this.j6 = this.a6;
            this.e6 = 0.0f;
        }
        jn8 jn8Var = this.W4;
        if (m != null) {
            int p = this.B4.p();
            int n = this.B4.n();
            if (this.d2 == 1) {
                float M = bm.M(12.0f);
                this.c6 = M;
                f = 0.0f;
                if (this.M1 != null) {
                    this.c6 = (sm8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.E1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = p;
                    p = n;
                    float f3 = p;
                    float f4 = i2;
                    this.d6 = A1(false) * (Math.min(i0(3) / f3, f0(3, false) / f4) / Math.min(i0(this.t4) / f3, g0() / f4));
                    Rect rect = this.t2;
                    this.b6 = (rect.left / 2) - (rect.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i2 = n;
                float f32 = p;
                float f42 = i2;
                this.d6 = A1(false) * (Math.min(i0(3) / f32, f0(3, false) / f42) / Math.min(i0(this.t4) / f32, g0() / f42));
                Rect rect2 = this.t2;
                this.b6 = (rect2.left / 2) - (rect2.right / 2);
                this.m6 = System.currentTimeMillis();
                this.Q6 = true;
            } else {
                f = 0.0f;
                int i5 = -bm.M(44.0f);
                if (!this.s) {
                    i = bm.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.c6 = f5;
                if (this.M1 != null) {
                    float additionalTop = (sm8Var.getAdditionalTop() / 2.0f) + f5;
                    this.c6 = additionalTop;
                    this.c6 = additionalTop - (this.M1.getAdditionalBottom() / 2.0f);
                }
                ov6 ov6Var = jn8Var.c;
                if (ov6Var != null) {
                    int i6 = ov6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * ov6Var.e);
                    i2 = (int) (n * ov6Var.f);
                    float f322 = p;
                    float f422 = i2;
                    this.d6 = A1(false) * (Math.min(i0(3) / f322, f0(3, false) / f422) / Math.min(i0(this.t4) / f322, g0() / f422));
                    Rect rect22 = this.t2;
                    this.b6 = (rect22.left / 2) - (rect22.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i2 = n;
                float f3222 = p;
                float f4222 = i2;
                this.d6 = A1(false) * (Math.min(i0(3) / f3222, f0(3, false) / f4222) / Math.min(i0(this.t4) / f3222, g0() / f4222));
                Rect rect222 = this.t2;
                this.b6 = (rect222.left / 2) - (rect222.right / 2);
                this.m6 = System.currentTimeMillis();
                this.Q6 = true;
            }
        } else {
            f = 0.0f;
        }
        sm8 sm8Var3 = this.M1;
        if (sm8Var3 != null) {
            if (this.d2 == 11 && (jn8Var == null || jn8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            sm8Var3.setDrawShadow(z);
        }
        this.h0.setClipChildren(true);
        this.k0.setVisibility(4);
        this.o6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(bm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-bm.M(12.0f), f);
        ofFloat.addUpdateListener(new ek8(this, (byte) 7));
        ofFloat2.addUpdateListener(new ek8(this, (byte) 8));
        this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.M1.j0(true);
        this.o6.setDuration(200L);
        this.o6.addListener(new gm8(this, (byte) 3));
        this.o6.start();
    }

    public final void s() {
        rn8 rn8Var = this.c5;
        if (rn8Var != null) {
            rn8Var.a.t0(true, true);
        }
        qn8 qn8Var = this.d;
        rn8 rn8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (qn8Var != null) {
            fc7 fc7Var = this.S4;
            gu5 gu5Var = this.Y4;
            if (gu5Var != null) {
                tL_fileLocationToBeDeprecated = gu5Var.f;
            }
            rn8Var2 = qn8Var.M(fc7Var, tL_fileLocationToBeDeprecated, this.O4, false, false);
        }
        this.c5 = rn8Var2;
        if (rn8Var2 != null && !rn8Var2.s) {
            rn8Var2.a.t0(false, true);
        }
    }

    public final void s1() {
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            ctcVar.g0();
            return;
        }
        ym8 ym8Var = this.g0;
        if (ym8Var != null) {
            ym8Var.f();
        }
    }

    public final void s2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.s2():void");
    }

    public void setAnimationValue(float f) {
        this.k6 = f;
        this.f0.invalidate();
        I0();
    }

    public final void t() {
        fc7 fc7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        fc7 fc7Var2;
        ArrayList arrayList = this.X6;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.y3;
        if (!isEmpty && ((fc7Var = this.S4) == null || !fc7Var.A4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.O4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    fc7 fc7Var3 = (fc7) arrayList.get(i4);
                    if (!fc7.V4(fc7Var3.k) && !fc7Var3.o5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (fc7Var3.o5() && (fc7Var2 = this.S4) != null && fc7Var2.i1() == fc7Var3.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = fc7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.C2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = fc7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.C2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = fc7Var3.I0();
                        if (I0 != null) {
                            int size = I0.attributes.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i5);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    i = documentAttribute.w;
                                    i2 = documentAttribute.h;
                                    break;
                                }
                                i5++;
                            }
                        }
                        Point point = bm.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.K) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.f0.getMeasuredHeight() + ((int) (i2 / (i / this.f0.getMeasuredWidth())))) / 2) - bm.M(48.0f);
                        } else if (imageViewArr[i3].getVisibility() != 4) {
                            imageViewArr[i3].setVisibility(4);
                        }
                        AnimatorSet animatorSet = this.o6;
                        float f = this.W5;
                        if (animatorSet != null) {
                            f += (this.b6 - f) * this.k6;
                        }
                        float f2 = 0.0f;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f2 = (f - this.E6) + ((-point.x) - bm.M(15.0f));
                            } else {
                                float f3 = this.D6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - bm.M(48.0f));
                    }
                } else {
                    imageViewArr[i3].setVisibility(4);
                }
            }
            return;
        }
        for (int i6 = 0; i6 < 3; i6++) {
            imageViewArr[i6].setVisibility(4);
        }
    }

    public final int t0() {
        return this.t2.left;
    }

    public final void t2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        t77 e;
        float f;
        int i;
        t77 e2;
        t77 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.V8 = true;
        ctc ctcVar = this.G2;
        if (ctcVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            ctcVar.s0(z);
        }
        if (this.G2 != null && gp.w() && ((atomicInteger = gp.b) == null || atomicInteger.get() <= 0)) {
            sk9 e4 = gp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.G2.S() - a) > 1000) {
                this.G2.o0(a);
            }
            sk9 e5 = gp.e();
            if (e5 == null) {
                m = false;
            } else if (!gp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            ctc ctcVar2 = this.G2;
            if (m) {
                ctcVar2.g0();
            } else {
                ctcVar2.f0();
            }
            if (this.F != null) {
                float g = gp.g();
                sk9 e6 = gp.e();
                float f2 = 0.5f;
                if (e6 == null || (e3 = e6.e()) == null) {
                    f = 0.5f;
                } else {
                    f = (float) e3.r;
                }
                if (Math.abs(g - f) > 0.05f) {
                    AudioManager audioManager = (AudioManager) this.F.getSystemService("audio");
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = audioManager.getStreamMinVolume(3);
                    } else {
                        i = 0;
                    }
                    float f3 = streamMaxVolume - i;
                    sk9 e7 = gp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            sk9 e8 = gp.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            x(true, false, f4);
        }
        oj2 oj2Var = this.x0;
        if (oj2Var != null) {
            oj2Var.a(gp.w());
        }
        this.V8 = false;
    }

    public final void u(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u(boolean):void");
    }

    public final TLRPC.Document u0() {
        int i;
        if (this.W5 == 0.0f && this.X5 == 0.0f && (i = this.O4) >= 0 && i < this.g7.size()) {
            Object obj = this.g7.get(this.O4);
            if (obj instanceof pv6) {
                pv6 pv6Var = (pv6) obj;
                if (!pv6Var.v && !pv6Var.w && !pv6Var.u) {
                    return this.B7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.zv6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, zv6, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, dn8.e);
    }

    public final void v(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        if8 if8Var;
        final File file;
        final if8 if8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        if8 if8Var3;
        boolean z10;
        fn fnVar;
        int i3 = this.O4;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.b5[i] != null) {
            if (i == 0 && i3 == 0 && (fnVar = this.k2) != null) {
                z2 = fnVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.S4 != null) {
                if (i2 >= 0 && i2 < this.X6.size()) {
                    ?? r4 = (fc7) this.X6.get(i2);
                    z3 = b2(r4);
                    if (this.B5 == 1 && !r4.x()) {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                    if (!TextUtils.isEmpty(r4.k.attachPath)) {
                        file3 = new File(r4.k.attachPath);
                    } else {
                        file3 = null;
                    }
                    if ((fc7.r1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(r4.k).webpage != null && fc7.r1(r4.k).webpage.document == null) {
                        if8Var3 = new if8(this, n0(i2, null), (byte) 5);
                    } else {
                        if8Var3 = new if8(this, r4.k, (byte) 6);
                    }
                    if (fc7.V4(r4.k)) {
                        if ((hqa.v0 && r4.B() && !qi3.B(fc7.E0(r4.k))) || r4.J2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if8 if8Var4 = if8Var3;
                        z4 = z10;
                        if8Var = r4;
                        file = null;
                        file4 = file3;
                        if8Var2 = if8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        if8Var = r4;
                        file = null;
                        file4 = file3;
                        if8Var2 = if8Var3;
                        z4 = false;
                    }
                } else {
                    this.X0[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.X4 != null) {
                    if (i2 >= 0 && i2 < this.g7.size()) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.g7.get(i2);
                        if (!botInlineResult.type.equals("video") && !fc7.U4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file2 = new File(uf4.B(3), this.b5[i]);
                            } else if (botInlineResult.photo != null) {
                                file2 = new File(uf4.B(0), this.b5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                uf4.I(this.U);
                                file2 = uf4.L(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file2 = new File(uf4.B(4), Utilities.a(botInlineResult.content.url) + "." + fu5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(uf4.B(4), this.b5[i]);
                    } else {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.Y4 != null) {
                        if (i2 >= 0 && i2 < this.a7.size()) {
                            gu5 gu5Var = (gu5) this.a7.get(i2);
                            if (gu5Var != null) {
                                uf4.I(this.U);
                                M = uf4.M(gu5Var.f, p0(gu5Var), false, true);
                                uf4.I(this.U);
                                M2 = uf4.M(gu5Var.f, p0(gu5Var), true, true);
                            } else {
                                M2 = null;
                                M = null;
                            }
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.a5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            i9a i9aVar = (i9a) this.d7.get(i2);
                            uf4.I(this.U);
                            M = uf4.M(i9aVar, null, true, true);
                            uf4.I(this.U);
                            M2 = uf4.M(i9aVar, null, false, true);
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.d5 != null) {
                        file2 = new File(uf4.B(3), this.b5[i]);
                        file = new File(uf4.B(4), this.b5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        nn8 nn8Var = this.j7;
                        if (nn8Var != null) {
                            File b = nn8Var.b(i2);
                            if (!this.j7.a(i2) && !this.j7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && hqa.v0 && (this.j7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            if8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            if8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            if8Var = null;
                            file = null;
                            if8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    if8Var2 = null;
                    file4 = M;
                    file = M2;
                    if8Var = if8Var2;
                }
                if8Var2 = null;
                file4 = file2;
                if8Var = if8Var2;
            }
            if ((i != 0 || !this.k5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = if8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    fc7 fc7Var;
                    zv1 zv1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.f9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    if8 if8Var5 = if8Var2;
                    File file8 = null;
                    if (file7 == null && if8Var5 != null) {
                        file7 = if8Var5.d();
                    } else if (if8Var5 != null) {
                        file8 = if8Var5.d();
                    }
                    final File file9 = file7;
                    if (!z12 && file9 != null) {
                        z12 = file9.exists();
                    }
                    if (!z12 && file8 != null) {
                        z12 = file8.exists();
                    }
                    final boolean z13 = z12;
                    final PhotoViewer photoViewer = PhotoViewer.this;
                    final int i4 = i;
                    final boolean z14 = z4;
                    if (!z13 && i4 != 0 && (fc7Var = r7) != null && z14 && ot3.q(photoViewer.U).b(fc7Var.k) != 0 && (((zv1Var = photoViewer.k4) == null || zv1Var.h == null) && !fc7.d6(fc7Var.k) && (I0 = fc7Var.I0()) != null)) {
                        uf4.I(photoViewer.U).a0(I0, fc7Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.b5;
                            ul8[] ul8VarArr = photoViewer2.X0;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!uf4.I(photoViewer2.U).V(strArr[i5])) {
                                        ul8VarArr[i5].d(2, false, true);
                                    } else {
                                        ul8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    ul8VarArr[i5].d(0, z20, true);
                                }
                                Float s = fu5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                ul8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.P3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.X2))) {
                                        ul8VarArr[i5].d(3, z20, true);
                                    } else {
                                        ul8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.p0.y()) {
                                    if (!z18) {
                                        boolean V = uf4.I(photoViewer2.U).V(strArr[i5]);
                                        t7 t7Var = photoViewer2.p0;
                                        if (!V) {
                                            t7Var.u(8);
                                        } else {
                                            t7Var.S(8);
                                        }
                                    } else {
                                        photoViewer2.p0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.s4 || (photoViewer2.g7.isEmpty() && (strArr[0] == null || ul8VarArr[0].h == 0))) {
                                    z21 = false;
                                }
                                photoViewer2.H6 = z21;
                            }
                        }
                    });
                }
            });
            return;
        }
        if (!this.g7.isEmpty() && i2 >= 0 && i2 < this.g7.size()) {
            Object obj = this.g7.get(i2);
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (xv6Var.b && (!xv6Var.d() || (!xv6Var.i() && this.d2 != 11))) {
                    this.X0[i].d(3, z, true);
                    return;
                }
            }
        }
        this.X0[i].d(-1, z, true);
    }

    public final yg9 v0(boolean z) {
        zo8 zo8Var;
        tp4 tp4Var;
        RectF rectF = new RectF();
        if (!z && (zo8Var = this.W8) != null && (tp4Var = zo8Var.e) != null) {
            tp4Var.g(rectF);
        } else {
            ql8 ql8Var = this.e9;
            tp4.k(rectF, ql8Var.X(), ql8Var.n0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void v1() {
        gfb gfbVar = this.o5;
        if (gfbVar != null && this.d2 == 11) {
            if (this.C7) {
                gfbVar.c();
            } else {
                gfbVar.m(this.B4.m(), this.B4.V, i0(this.t4), g0(), new mk8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.dn8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, dn8):void");
    }

    public final void w(int i) {
        zsc zscVar;
        ctc ctcVar = this.G2;
        if (ctcVar != null && ctcVar.d != null && i != ctcVar.g0) {
            ctcVar.g0 = i;
            ArrayList arrayList = ctcVar.P;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                zscVar = (zsc) ctcVar.P.get(i);
            } else {
                zscVar = null;
            }
            ctcVar.v0(false, zscVar);
        }
        if (i == -1) {
            ctc.n0(null, this.S4);
        } else {
            ctc ctcVar2 = this.G2;
            if (ctcVar2 != null) {
                ctc.n0(ctcVar2.Z(i), this.S4);
            }
        }
        O2();
        this.q0.U(null, null);
        try {
            gp.b(0);
            if (vj2.K().N()) {
                vj2.K().a0(k0());
            }
            ctc ctcVar3 = this.G2;
            if (ctcVar3 != null) {
                gp.z(ctcVar3.c0());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final RenderNode w0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.R8 == null) {
            renderNode = null;
        } else {
            renderNode = this.S8;
            if (renderNode == null) {
                bw1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = wt3.a(bm.M(40.0f), 6.0f);
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(a, a, Shader.TileMode.CLAMP));
                this.S8 = renderNode;
            }
            int ceil = (int) Math.ceil(this.R8.getWidth() / 6.0f);
            int ceil2 = (int) Math.ceil(this.R8.getHeight() / 6.0f);
            if ((!renderNode.hasDisplayList()) | renderNode.setPosition(0, 0, ceil, ceil2)) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.save();
                beginRecording.scale(ceil / this.R8.getWidth(), ceil2 / this.R8.getHeight());
                beginRecording.drawRenderNode(this.R8);
                beginRecording.restore();
                renderNode.endRecording();
            }
        }
        if (renderNode == null) {
            return null;
        }
        erb erbVar = this.T8;
        erbVar.a = 0L;
        erbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            erbVar.c(f);
        }
        erbVar.a(0L);
        if (erbVar.b) {
            j = -1;
        } else {
            j = erbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.U8.f(j);
        if (renderNode2 == null) {
            bw1.l();
            RenderNode renderNode3 = new RenderNode("pv_mat_" + j + "_false");
            renderNode3.setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix)));
            renderNode2 = renderNode3;
        }
        if ((!renderNode2.hasDisplayList()) | renderNode2.setPosition(0, 0, renderNode.getWidth(), renderNode.getHeight())) {
            renderNode2.beginRecording().drawRenderNode(renderNode);
            renderNode2.endRecording();
        }
        return renderNode2;
    }

    public final void w1(String str, long j, boolean z, float f, float f2, int i, long j2) {
        boolean z2;
        int parseInt;
        if (this.E8 != null) {
            Utilities.e.a(this.E8);
            this.E8 = null;
        }
        vl8 vl8Var = this.Z7;
        vl8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        vl8Var.Q = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vl8Var.O = z2;
        vl8Var.H = str;
        vl8Var.I = j;
        vl8Var.d = f;
        vl8Var.e = f2;
        float f3 = vl8Var.s;
        if (f3 < f) {
            vl8Var.s = f;
        } else if (f3 > f2) {
            vl8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                vl8Var.P = open;
                vl8Var.Q.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = vl8Var.Q.extractMetadata(9);
            if (extractMetadata != null) {
                vl8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = vl8Var.Q.extractMetadata(18);
            if (extractMetadata2 != null) {
                vl8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = vl8Var.Q.extractMetadata(19);
            if (extractMetadata3 != null) {
                vl8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = vl8Var.Q.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = vl8Var.b;
                vl8Var.b = vl8Var.c;
                vl8Var.c = i3;
            }
            if (vl8Var.O) {
                vl8Var.f = (float) ((j2 / 1000.0d) / vl8Var.a);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        vl8Var.invalidate();
        this.F8 = null;
        if (!z && this.d2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.g8 = -1;
        this.i8 = 0;
        this.q8 = 25;
        this.B8 = new File(str).length();
        wr3 wr3Var = Utilities.e;
        bn8 bn8Var = new bn8(this, str, j, i);
        this.E8 = bn8Var;
        wr3Var.b(bn8Var);
    }

    public final void w2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.w2():void");
    }

    public final void x(boolean z, boolean z2, float f) {
        if (f != this.u1) {
            this.u1 = f;
            if (this.S4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.u1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + fc7.E0(this.S4.k) + "_" + this.S4.i1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + fc7.E0(this.S4.k) + "_" + this.S4.i1(), this.u1).commit();
                }
            }
            ctc ctcVar = this.G2;
            if (ctcVar != null) {
                ctcVar.u0(this.u1);
            }
            ym8 ym8Var = this.g0;
            if (ym8Var != null) {
                ym8Var.setPlaybackSpeed(this.u1);
            }
        }
        T1(true, z);
        if (z2) {
            this.q0.U(null, null);
        }
    }

    public final int x0() {
        return this.t2.right;
    }

    public final void x1(boolean z) {
        this.m7 = null;
        bm.r(this.o7);
        ftc ftcVar = this.l7;
        if (ftcVar != null) {
            ftcVar.f(this.U, null, null);
        }
        E0();
        int i = 0;
        this.E2 = false;
        zo8 zo8Var = this.W8;
        if (zo8Var != null && zo8Var.c == 0) {
            this.W8 = null;
            zo8Var.h();
        }
        ctc ctcVar = this.G2;
        HashMap hashMap = h9;
        xl8 xl8Var = this.y2;
        if (ctcVar != null) {
            n();
            bm.r(this.x2);
            bm.r(xl8Var);
            if (this.c3 != null) {
                float S = ((float) this.G2.S()) / ((float) this.G2.U());
                String str = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new tn8(S));
                fc7 fc7Var = this.S4;
                if (fc7Var != null) {
                    fc7Var.s3 = Float.valueOf(S);
                }
            }
            this.G2.l0();
            this.G2 = null;
        } else {
            this.X2 = false;
        }
        if (this.g0 != null) {
            bm.r(xl8Var);
            if (this.c3 != null) {
                float m0 = ((float) m0()) / ((float) A0());
                String str2 = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new tn8(m0));
                fc7 fc7Var2 = this.S4;
                if (fc7Var2 != null) {
                    fc7Var2.s3 = Float.valueOf(m0);
                }
            }
        }
        fy3 fy3Var = this.W3;
        if (fy3Var != null) {
            fy3Var.disable();
            this.W3 = null;
        }
        this.s3.a();
        y2(false, false);
        this.s2 = false;
        this.U2 = false;
        if (this.w0.isEnabled()) {
            this.w0.setEnabled(false);
            this.w0.animate().alpha(0.5f).setDuration(175L).withEndAction(null).start();
        }
        if (this.h3) {
            try {
                this.E.getWindow().clearFlags(128);
                this.h3 = false;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        om8 om8Var = this.z2;
        if (om8Var != null) {
            try {
                this.f0.removeView(om8Var);
            } catch (Throwable unused) {
            }
            this.z2 = null;
        }
        l();
        this.A2 = null;
        TextureView textureView = this.C2;
        if (textureView != null) {
            if (textureView instanceof bsc) {
                bsc bscVar = (bsc) textureView;
                oj4 oj4Var = bscVar.b;
                if (oj4Var != null) {
                    oj4Var.postRunnable(new mj4(oj4Var, (byte) 0));
                }
                bscVar.a = null;
            }
            this.C2 = null;
        }
        this.c0.e();
        if (this.D2 != null) {
            this.D2 = null;
        }
        if (this.P3) {
            this.P3 = false;
            bm.r(this.h4);
        }
        if (!z && !this.I8 && !this.J8) {
            Z1(false, true);
        }
        ul8 ul8Var = this.X0[0];
        while (true) {
            float[] fArr = ul8Var.n;
            if (i < fArr.length) {
                ul8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                ul8Var.a();
                return;
            }
        }
    }

    public final void x2(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = bm.O(24.0f);
        qp0 qp0Var = this.Q0;
        Property property = View.ALPHA;
        float f10 = 1.0f;
        float f11 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qp0Var, property, f));
        qp0 qp0Var2 = this.Q0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(qp0Var2, property2, f2));
        gfb gfbVar = this.o5;
        if (gfbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(gfbVar, property, f8));
        }
        if (this.o5 != null) {
            am8 am8Var = this.r5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(am8Var, property, f7));
        }
        xk3 xk3Var = this.T0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xk3Var, property, f3));
        xk3 xk3Var2 = this.T0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(xk3Var2, property2, f4));
        int i = this.d2;
        if (i == 0 || i == 4) {
            CheckBox checkBox = this.O0;
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox, property, f5));
            CheckBox checkBox2 = this.O0;
            if (z) {
                f6 = 0.0f;
            } else {
                f6 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f6));
            CounterView counterView = this.P0;
            if (!z) {
                f10 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f10));
            CounterView counterView2 = this.P0;
            if (!z) {
                f11 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView2, property2, f11));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
        if (!z && L0()) {
            A(true);
            uc1 uc1Var = this.V1.f;
            if (uc1Var.e) {
                uc1Var.m(true);
            }
            uc1 uc1Var2 = this.W1.f;
            if (uc1Var2.e) {
                uc1Var2.m(true);
            }
            this.V1.f.l();
            this.W1.f.l();
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.U0.setTranslationY(bm.M(36.0f) * f3);
            this.U0.setAlpha(f);
            lf5 lf5Var = this.U0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lf5Var.setVisibility(i2);
            if (this.g2) {
                qp0 qp0Var = this.Q0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                qp0Var.setVisibility(i3);
                this.Q0.setAlpha(f3);
                this.Q0.setTranslationY(bm.M(36.0f) * f);
                xk3 xk3Var = this.T0;
                if (i5 < 0) {
                    i4 = 0;
                }
                xk3Var.setVisibility(i4);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(bm.M(36.0f) * f);
            }
        }
    }

    public final void y1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.F8 != null) {
            MediaController.y().c(this.F8);
        }
        if (this.J8 && !this.G8) {
            z = true;
        } else {
            z = false;
        }
        this.J8 = false;
        this.H8 = false;
        this.X7.setVisibility(4);
        if (i == 1) {
            if (this.m8 == this.k8 && this.l8 == this.j8) {
                this.G8 = false;
                ul8 ul8Var = this.X0[0];
                if (ul8Var.h != 0 && ul8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ul8Var.f(z3, 0.0f);
                this.X0[0].d(3, false, true);
                if (!z) {
                    u1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                    this.G2.o0(this.Z7.getLeftProgress() * this.p8);
                } else {
                    this.H8 = true;
                }
            } else {
                x1(false);
                if (this.F8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new TLRPC.TL_messageActionEmpty();
                    tL_message.dialog_id = this.D5;
                    fc7 fc7Var = new fc7(znc.t0, tL_message, false, false);
                    this.F8 = fc7Var;
                    fc7Var.k.attachPath = new File(uf4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.F8.r0 = new fsc();
                    fsc fscVar = this.F8.r0;
                    fscVar.g = this.i8;
                    fscVar.h = this.j8;
                    this.F8.r0.i = this.k8;
                    fsc fscVar2 = this.F8.r0;
                    fscVar2.n = this.q8;
                    Uri uri = this.V4;
                    if (uri == null) {
                        fscVar2.o = uri.getPath();
                    } else {
                        fscVar2.o = uri.getPath();
                    }
                }
                fsc fscVar3 = this.F8.r0;
                long j = this.t8;
                fscVar3.a = j;
                long j2 = this.u8;
                fscVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.p8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    fscVar3.b = j + 5000000;
                }
                fscVar3.m = this.n8;
                this.F8.r0.k = this.l8;
                this.F8.r0.l = this.m8;
                this.F8.r0.X = true;
                this.F8.r0.v = this.p8 * 1000.0f;
                if (!MediaController.y().e0(this.F8, true, true, true)) {
                    this.G8 = true;
                }
                this.J8 = true;
                ul8 ul8Var2 = this.X0[0];
                if (ul8Var2.h != 0 && ul8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ul8Var2.f(z2, 0.0f);
                this.X0[0].d(0, false, true);
            }
        } else {
            this.G8 = false;
            this.X0[0].d(3, false, true);
            if (i == 2) {
                u1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                this.G2.o0(this.Z7.getLeftProgress() * this.p8);
            }
        }
        this.f0.invalidate();
    }

    public final void y2(boolean z, boolean z2) {
        float f;
        gk8 gk8Var = this.y;
        bm.r(gk8Var);
        int i = 0;
        if (z2) {
            z2(z);
            AnimatorSet animatorSet = this.x;
            if (z) {
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.x = null;
                }
                if (this.R3) {
                    this.R3 = false;
                    z2(true);
                    return;
                }
                bm.h3(gk8Var, 500L);
                return;
            } else if (animatorSet != null) {
                animatorSet.cancel();
                z2(false);
                return;
            } else {
                return;
            }
        }
        AnimatorSet animatorSet2 = this.x;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.x = null;
        }
        mj1 mj1Var = this.Y0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mj1Var.setAlpha(f);
        mj1 mj1Var2 = this.Y0;
        if (!z) {
            i = 4;
        }
        mj1Var2.setVisibility(i);
    }

    @Override
    public final void z() {
        F0();
    }

    public final int z0(int i) {
        k0c k0cVar = this.w2;
        if (k0cVar != null) {
            return k0cVar.h(i);
        }
        return p0c.v0(null, i, false);
    }

    public final float z1() {
        return A1(true);
    }

    public final void z2(boolean z) {
        float f;
        if (z) {
            this.Y0.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.x = animatorSet;
        mj1 mj1Var = this.Y0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(mj1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new pm8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
