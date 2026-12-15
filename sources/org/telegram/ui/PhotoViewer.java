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
public class PhotoViewer implements ov7, hz4, gz4, qb4 {
    public static Drawable[] f9;
    public static final Paint g9 = new Paint(2);
    public static final HashMap h9 = new HashMap();
    public static DecelerateInterpolator i9;
    public static Paint j9;
    public static final Property k9;
    public static volatile PhotoViewer l9;
    public static volatile PhotoViewer m9;
    public l8 A0;
    public cpc A1;
    public View A2;
    public final int[] A3;
    public ImageReceiver A4;
    public boolean A5;
    public float A6;
    public TLRPC.Document A7;
    public long A8;
    public s6 B0;
    public b8a B1;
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
    public bh8 D1;
    public SurfaceView D2;
    public Bitmap D3;
    public pj0 D4;
    public long D5;
    public float D6;
    public boolean D7;
    public float D8;
    public Activity E;
    public t7 E0;
    public final p63 E1;
    public boolean E2;
    public ImageView E3;
    public pj0 E4;
    public yd9 E5;
    public float E6;
    public defpackage.c E7;
    public jl8 E8;
    public ContextThemeWrapper F;
    public t7 F0;
    public p63 F1;
    public tl8 F2;
    public boolean F3;
    public pj0 F4;
    public String F5;
    public float F6;
    public final float[] F7;
    public bb7 F8;
    public e30 G;
    public c8 G0;
    public p63 G1;
    public vpc G2;
    public byte G3;
    public boolean G4;
    public boolean G5;
    public float G6;
    public final float[] G7;
    public boolean G8;
    public ImageView H;
    public w20 H0;
    public lu6 H1;
    public boolean H2;
    public boolean H3;
    public boolean H4;
    public long H5;
    public boolean H6;
    public ObjectAnimator H7;
    public boolean H8;
    public Drawable I;
    public syb I0;
    public lu6 I1;
    public Runnable I2;
    public boolean I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public byte I7;
    public boolean I8;
    public dm0 J;
    public syb J0;
    public sh8 J1;
    public boolean J2;
    public boolean J3;
    public boolean J4;
    public int J5;
    public boolean J6;
    public q9d J7;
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
    public e46 L1;
    public float L2;
    public boolean L3;
    public final Matrix L4;
    public boolean L5;
    public byte L6;
    public float L7;
    public final gn L8;
    public AnimatorSet M;
    public final BackgroundDrawable M0;
    public zk8 M1;
    public float M2;
    public boolean M3;
    public final Paint M4;
    public boolean M5;
    public byte M6;
    public final pi8 M7;
    public gn[] M8;
    public xl8 N;
    public final Paint N0;
    public boolean N1;
    public float N2;
    public float N3;
    public Bitmap N4;
    public boolean N5;
    public boolean N6;
    private Path N7;
    public RectF N8;
    public wl8 O;
    public CheckBox O0;
    public yk8 O1;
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
    public sp0 Q0;
    public de Q1;
    public boolean Q2;
    public boolean Q3;
    public boolean Q4;
    public boolean Q5;
    public boolean Q6;
    public LinearGradient Q7;
    public float[] Q8;
    public bk8 R;
    public FrameLayout R0;
    public ql8 R1;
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
    public vpc S2;
    public long S3;
    public bb7 S4;
    public boolean S5;
    public byte S6;
    public Matrix S7;
    public RenderNode S8;
    public Paint T;
    public yk3 T0;
    public TextView T1;
    public SurfaceTexture T2;
    public View T3;
    public VideoAds T4;
    public boolean T5;
    public VelocityTracker T6;
    public Matrix T7;
    public final vob T8;
    public int U;
    public ye5 U0;
    public al8 U1;
    public boolean U2;
    public wj8 U3;
    public ArrayList U4;
    public boolean U5;
    public Scroller U6;
    public final int[] U7;
    public final uo6 U8;
    public int V;
    public rc2 V0;
    public gk8 V1;
    public boolean V2;
    public int V3;
    public Uri V4;
    public float V5;
    public final ArrayList V6;
    public am8 V7;
    public boolean V8;
    public int W;
    public TextView W0;
    public hk8 W1;
    public boolean W2;
    public ey3 W3;
    public final rl8 W4;
    public float W5;
    public final SparseArray[] W6;
    public rc2 W7;
    public hn8 W8;
    public float X;
    public final ck8[] X0;
    public float X1;
    public boolean X2;
    public int X3;
    public TLRPC.BotInlineResult X4;
    public float X5;
    public final ArrayList X6;
    public RadialProgressView X7;
    public float X8;
    public nj8 Y;
    public pj1 Y0;
    public t86 Y1;
    public boolean Y2;
    public byte Y3;
    public tt5 Y4;
    public float Y5;
    public final SparseArray[] Y6;
    public FrameLayout Y7;
    public boolean Y8;
    public tm0 Z;
    public ImageView Z0;
    public FrameLayout Z1;
    public boolean Z2;
    public boolean Z3;
    public tt5 Z4;
    public float Z5;
    public final ArrayList Z6;
    public dk8 Z7;
    public boolean Z8;
    public final on0 a = new on0(0, this, f73.h, 380, false);
    public rh9 a0;
    public ImageView a1;
    public FrameLayout a2;
    public float a3;
    public final pd2 a4;
    public l7a a5;
    public float a6;
    public final ArrayList a7;
    public TextView a8;
    public final RectF a9;
    public final boolean b;
    public rh9 b0;
    public ImageView b1;
    public b32 b2;
    public String b3;
    public final VideoFramesRewinder b4;
    public final String[] b5;
    public float b6;
    public final ArrayList b7;
    public AnimatorSet b8;
    public boolean b9;
    public int c;
    public cn0 c0;
    public ImageView c1;
    public u86 c2;
    public String c3;
    public final qk8 c4;
    public zl8 c5;
    public float c6;
    public final ArrayList c7;
    public long c8;
    public boolean c9;
    public yl8 d;
    public gn0 d0;
    public ImageView d1;
    public int d2;
    public long d3;
    public final c30 d4;
    public String d5;
    public float d6;
    public final ArrayList d7;
    public long d8;
    public final pi8 d9;
    public boolean e;
    public WindowManager.LayoutParams e0;
    public hq7 e1;
    public boolean e2;
    public float e3;
    public String e4;
    public long e5;
    public float e6;
    public final ArrayList e7;
    public long e8;
    public final yj8 e9;
    public boolean f;
    public ul8 f0;
    public e7 f1;
    public boolean f2;
    public boolean f3;
    public boolean f4;
    public String f5;
    public float f6;
    public final ArrayList f7;
    public volatile int f8;
    public gl8 g0;
    public mg6 g1;
    public boolean g2;
    public long g3;
    public boolean g4;
    public boolean g5;
    public float g6;
    public AbstractList g7;
    public volatile int g8;
    public int h;
    public z h0;
    public ek8 h1;
    public boolean h2;
    public boolean h3;
    public final fk8 h4;
    public TL_iv.PageBlock h5;
    public float h6;
    public tt5 h7;
    public int h8;
    public ClippingImageView i0;
    public ArrayList i1;
    public boolean i2;
    public em8 i3;
    public final fk8 i4;
    public wt5 i5;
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
    public vl8 j7;
    public volatile int j8;
    public View k0;
    public soc k1;
    public fn k2;
    public ValueAnimator k3;
    public gw1 k4;
    public boolean k5;
    public float k6;
    public final Rect k7;
    public volatile int k8;
    public int l0;
    public vm5 l1;
    public boolean l2;
    public boolean l3;
    public org.telegram.ui.ActionBar.e l4;
    public boolean l5;
    public float l6;
    public xpc l7;
    public volatile int l8;
    public TextView m0;
    public gk5 m1;
    public boolean m2;
    public final int[] m3;
    public byte m4;
    public boolean m5;
    public long m6;
    public Uri m7;
    public volatile int m8;
    public boolean n;
    public TextView n0;
    public v7c n1;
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
    public wva o3;
    public Runnable o4;
    public jdb o5;
    public AnimatorSet o6;
    public final pi8 o7;
    public volatile int o8;
    public t7 p0;
    public dm8 p1;
    public hu5 p2;
    public ImageView p3;
    public zl8 p4;
    public fm8 p5;
    public AnimatorSet p6;
    public c8 p7;
    public float p8;
    public t7 q0;
    public t82 q1;
    public boolean q2;
    public eqc q3;
    public zl8 q4;
    public ArrayList q5;
    public iz4 q6;
    public mf6 q7;
    public int q8;
    public boolean r;
    public c8 r0;
    public ImageReceiver r1;
    public ui7 r2;
    public wb r3;
    public boolean r4;
    public ik8 r5;
    public boolean r6;
    public final qo r7;
    public volatile boolean r8;
    public boolean s;
    public x7 s0;
    public boolean s1;
    public boolean s2;
    public rk8 s3;
    public boolean s4;
    public ml8 s5;
    public final DecelerateInterpolator s6;
    public u86 s7;
    public volatile boolean s8;
    public c8 t0;
    public final pi8 t1;
    public final Rect t2;
    public AnimatorSet t3;
    public byte t4;
    public LinearLayout t5;
    public float t6;
    public e41 t7;
    public long t8;
    public c8 u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    public final pi8 u4;
    public ml8 u5;
    public float u6;
    public int u7;
    public long u8;
    public l8 v0;
    public long v1;
    public boolean v2;
    public int v3;
    public byte v4;
    public ml8 v5;
    public float v6;
    public final s83 v7;
    public float v8;
    public int w;
    public c8 w0;
    public final GradientDrawable[] w1;
    public ayb w2;
    public in8 w3;
    public String w4;
    public ml8 w5;
    public float w6;
    public boolean w7;
    public float w8;
    public AnimatorSet x;
    public oj2 x0;
    public final boolean[] x1;
    public final zj8 x2;
    public ImageView x3;
    public f68 x4;
    public ml8 x5;
    public float x6;
    public CharSequence x7;
    public long x8;
    public final pi8 y;
    public LinearLayout y0;
    public final float[] y1;
    public final fk8 y2;
    public final ImageView[] y3;
    public f68 y4;
    public long y5;
    public float y6;
    public boolean y7;
    public long y8;
    public final ArrayList z0;
    public int z1;
    public vk8 z2;
    public boolean z3;
    public f68 z4;
    public boolean z5;
    public float z6;
    public ValueAnimator z7;
    public long z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public fl8 d;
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
            u86 u86Var = photoViewer.s7;
            if (u86Var != null) {
                u86Var.b(!this.e);
            }
            u86 u86Var2 = photoViewer.c2;
            if (u86Var2 != null) {
                u86Var2.b(!this.e);
            }
            b32 b32Var = photoViewer.b2;
            if (b32Var != null) {
                boolean z2 = this.e;
                b32Var.H1.v();
                if (b32Var.t4 != z2) {
                    b32Var.t4 = z2;
                    p22 p22Var = b32Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                    if (p22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.N1) {
                        if (z2 && !b32Var.u4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.J && !chatAttachAlertPhotoLayout.m1) {
                            if (z) {
                                i72 i72Var = chatAttachAlertPhotoLayout.e0;
                                if (i72Var != null) {
                                    chatAttachAlertPhotoLayout.A0 = Boolean.valueOf(i72Var.isFrontface());
                                    chatAttachAlertPhotoLayout.B0(true);
                                    return;
                                }
                                return;
                            }
                            chatAttachAlertPhotoLayout.S0();
                        }
                    }
                }
            }
        }

        @Override
        public final void draw(Canvas canvas) {
            fl8 fl8Var;
            zl8 zl8Var;
            Drawable[] drawableArr = PhotoViewer.f9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.m4 != 0 && !bm.R1() && (zl8Var = photoViewer.c5) != null && zl8Var.m != null) {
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
            if (getAlpha() != 0 && (fl8Var = this.d) != null) {
                bm.f3(fl8Var);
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
                    bm.g3(new Runnable() {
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
                int z = (int) e37.z(1.0f, this.n, bm.M(5.0f), (int) rectF.centerY());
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
                accessibilityNodeInfo.setContentDescription(ii6.G(i, "PhotosSelected", new Object[0]));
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
            k9 = new mj8();
        } else {
            k9 = new xy1(Float.class, "progress", (byte) 2);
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
        this.y = new pi8(this, (byte) 20);
        this.K = true;
        this.P = true;
        this.Q = false;
        this.a0 = new rh9(0, false);
        this.z0 = new ArrayList();
        this.L0 = new HashMap(3);
        this.M0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.N0 = paint;
        this.X0 = new ck8[3];
        this.t1 = new pi8(this, (byte) 21);
        this.w1 = new GradientDrawable[2];
        this.x1 = new boolean[2];
        this.y1 = new float[2];
        this.E1 = new Object();
        this.F1 = new Object();
        this.G1 = new Object();
        this.X1 = -8.0f;
        this.t2 = new Rect();
        this.x2 = new zj8(this);
        this.y2 = new fk8(this, (byte) 0);
        this.l3 = true;
        this.m3 = new int[2];
        this.n3 = new int[2];
        this.y3 = new ImageView[3];
        this.A3 = new int[2];
        this.K3 = true;
        this.V3 = -1;
        this.X3 = -10;
        this.a4 = new pd2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.b4 = videoFramesRewinder;
        this.c4 = new qk8(this, videoFramesRewinder);
        this.d4 = new c30(this);
        this.h4 = new fk8(this, (byte) 1);
        this.i4 = new fk8(this, (byte) 2);
        this.j4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.u4 = new pi8(this, (byte) 22);
        this.A4 = new ImageReceiver(null);
        this.B4 = new hm(this, (byte) 6);
        this.C4 = new ImageReceiver(null);
        this.D4 = new pj0(1, new pi8(this, (byte) 23));
        this.E4 = new pj0(1, new pi8(this, (byte) 23));
        this.F4 = new pj0(1, new pi8(this, (byte) 23));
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
        this.o7 = new pi8(this, (byte) 24);
        this.r7 = new qo(new int[]{sv7.r, sv7.s, sv7.Y, sv7.X, sv7.h3});
        this.v7 = new s83();
        this.F7 = new float[]{1.0f};
        this.G7 = new float[]{1.0f};
        this.M7 = new pi8(this, (byte) 25);
        this.U7 = new int[2];
        this.c8 = -1L;
        this.d8 = -1L;
        this.e8 = -1L;
        this.g8 = -1;
        this.L8 = new gn(new pi8(this, (byte) 23), 180L, f73.g);
        this.T8 = new Object();
        this.U8 = new uo6();
        this.a9 = new RectF();
        this.d9 = new pi8(this, (byte) 26);
        this.e9 = new yj8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.B4.T(3);
    }

    public static boolean C0() {
        if (l9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap F(Bitmap bitmap, lu6 lu6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = lu6Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (lu6Var.e * f), (int) (lu6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && lu6Var.l) {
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
            matrix.postRotate(lu6Var.d + i8);
            matrix.postTranslate(lu6Var.a * f, lu6Var.b * f2);
            float f3 = lu6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            cg4.g(th, true);
            return null;
        }
    }

    public static boolean N0(bb7 bb7Var) {
        if (l9 != null && !l9.B3 && l9.e && bb7Var != null && l9.S4 != null && l9.S4.f1() == bb7Var.f1() && bb7.B0(l9.S4.k) == bb7.B0(bb7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean O0(bb7 bb7Var) {
        if (m9 != null && bb7Var != null && m9.S4 != null && m9.S4.f1() == bb7Var.f1() && bb7.B0(m9.S4.k) == bb7.B0(bb7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(bb7 bb7Var) {
        boolean z;
        if (l9 != null && !l9.B3 && l9.e && !l9.r4 && bb7Var != null) {
            bb7 bb7Var2 = l9.S4;
            if (bb7Var2 == null && l9.d != null) {
                bb7Var2 = l9.d.V();
            }
            if (bb7Var2 != null && bb7Var2.f1() == bb7Var.f1() && bb7.B0(bb7Var2.k) == bb7.B0(bb7Var.k)) {
                z = true;
                if (z && m9 != null) {
                    if (m9.e && !m9.r4 && bb7Var != null && m9.S4 != null && m9.S4.f1() == bb7Var.f1() && bb7.B0(m9.S4.k) == bb7.B0(bb7Var.k)) {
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

    public static boolean Q0(String str) {
        if (l9 != null && l9.e && !l9.r4 && str != null && str.equals(l9.d5)) {
            return true;
        }
        return false;
    }

    public static boolean R0(TLRPC.BotInlineResult botInlineResult) {
        if (l9 != null && l9.e && !l9.r4 && botInlineResult != null && l9.X4 != null && botInlineResult.id == l9.X4.id) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.FileLocation fileLocation) {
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

    public static int U(mu6 mu6Var) {
        if (mu6Var.d()) {
            return bm.a1(false);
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
        if (Build.VERSION.SDK_INT >= 31 && hoa.o() >= 2 && !bm.n0) {
            return true;
        }
        return false;
    }

    public static boolean a2(bb7 bb7Var) {
        if (bb7Var != null && bb7.N4(bb7Var.k)) {
            if (bb7Var.z0 || bb7Var.y0 || bb7Var.F2(true) || (bb7Var.B() && hoa.w0)) {
                boolean z = hoa.a;
                if (ze6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String o0(tt5 tt5Var) {
        if (tt5Var != null && tt5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer r0() {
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

    public static CharSequence s1(bb7 bb7Var) {
        if (bb7Var.k == null) {
            return "";
        }
        Spannable E5 = bb7.E5(ry3.m(new SpannableStringBuilder(bb7Var.k.translatedText.text), eyb.i2.getFontMetricsInt(), false, null, 0), bb7Var.k.translatedText.entities, eyb.i2.getFontMetricsInt(), false);
        if (bb7.M(E5)) {
            try {
                bm.c(E5, 5, false, true);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        bb7.h(bb7Var.Q3(), E5, true, 0, 0, true);
        bb7.b(E5, bb7Var.k.translatedText.entities, bb7Var.Q3(), true, true, true, 0);
        if (bb7.N4(bb7Var.k)) {
            bb7.h(bb7Var.Q3(), E5, true, 3, (int) bb7Var.M0(), false);
        } else if (bb7Var.K3() || bb7.T4(bb7Var.k)) {
            bb7.h(bb7Var.Q3(), E5, true, 4, (int) bb7Var.M0(), false);
        }
        return E5;
    }

    public static String x0() {
        File A = xf4.A(4);
        return new File(A, hoa.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.A(boolean, boolean):void");
    }

    public final int A0() {
        int measuredHeight;
        int g0 = g0();
        ul8 ul8Var = this.f0;
        if (ul8Var != null && (measuredHeight = ul8Var.getMeasuredHeight()) > 0) {
            return Math.min(g0, measuredHeight);
        }
        return g0;
    }

    public final void A1() {
        if (!J0()) {
            bb7 bb7Var = this.S4;
            if (bb7Var == null || !bb7Var.s4()) {
                fk8 fk8Var = this.y2;
                bm.r(fk8Var);
                bm.g3(fk8Var, 3000L);
            }
        }
    }

    public final void A2(boolean z, boolean z2) {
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
                dm8 dm8Var = this.p1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(dm8Var, property, f3));
                dm8 dm8Var2 = this.p1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -bm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(dm8Var2, property2, f4));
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
                    this.C1.addListener(new ok8(this, (byte) 4));
                }
                this.C1.setDuration(200L);
                this.C1.start();
                return;
            }
            dm8 dm8Var3 = this.p1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dm8Var3.setAlpha(f);
            dm8 dm8Var4 = this.p1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -bm.M(10.0f);
            }
            dm8Var4.setTranslationY(f2);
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

    @Override
    public final void B() {
        E0();
    }

    public final boolean B0() {
        if (b0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void B1(long j) {
        eb9 y;
        rl8 rl8Var = this.W4;
        ArrayList arrayList = rl8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xoc xocVar = (xoc) rl8Var.e.get(i);
                if (xocVar.a == 0 && (xocVar.b & 1) != 0) {
                    View view = xocVar.I;
                    if ((view instanceof mf0) && (y = ((mf0) view).getImageReceiver().y()) != null) {
                        long j2 = this.t8;
                        long j3 = 0;
                        if (j2 > 0) {
                            j3 = j2 / 1000;
                        }
                        y.Q(j - j3);
                    }
                }
            }
        }
    }

    public final void B2() {
        boolean z;
        vpc vpcVar;
        vpc vpcVar2;
        if (this.G2 == null) {
            gl8 gl8Var = this.g0;
            if (gl8Var != null && gl8Var.y) {
                z = gl8Var.H;
            } else {
                return;
            }
        } else {
            z = this.P3;
        }
        m();
        bm.r(this.y2);
        if (z) {
            p1();
        } else {
            if (this.s1) {
                if (Math.abs(this.Z7.getProgress() - this.Z7.getRightProgress()) < 0.01f || ((vpcVar2 = this.G2) != null && vpcVar2.S() == this.G2.U())) {
                    D1(this.Z7.getLeftProgress());
                }
            } else {
                if (Math.abs(this.q3.c() - this.Z7.getRightProgress()) < 0.01f || ((vpcVar = this.G2) != null && vpcVar.S() == this.G2.U())) {
                    D1(0.0f);
                }
                A1();
            }
            r1();
        }
        this.f0.invalidate();
    }

    public final void C() {
        boolean z = this.E2;
        hn8 hn8Var = this.W8;
        if (z) {
            hn8Var.a(new jn0((byte) 20));
            bm.f3(new pi8(this, (byte) 14));
            return;
        }
        hn8Var.a(new vi8(this, (byte) 3));
    }

    public final void C1(long j) {
        gl8 gl8Var = this.g0;
        if (gl8Var != null && gl8Var.y) {
            gl8Var.i(j);
        } else {
            vpc vpcVar = this.G2;
            if (vpcVar != null) {
                vpcVar.o0(j);
            }
        }
        Q2();
    }

    public final void C2() {
        View view = this.T3;
        if (view != null) {
            ck8 ck8Var = this.X0[0];
            int i = ck8Var.h;
            if (ck8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(ii6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(ii6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(ii6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(ii6.M0(2131754926, "AccActionPause"));
                }
                this.T3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void D() {
        if (this.D1 != null) {
            return;
        }
        bh8 bh8Var = new bh8(this.F, this.w2);
        this.D1 = bh8Var;
        bh8Var.setVisibility(8);
        this.D1.a();
        this.f0.addView(this.D1, this.f0.indexOfChild(this.Y7) - 1, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.D1.setDelegate(new lj8(this));
    }

    public final void D0() {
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

    public final void D1(float f) {
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            vpcVar.o0(f * ((float) vpcVar.U()));
            return;
        }
        gl8 gl8Var = this.g0;
        if (gl8Var != null) {
            gl8Var.i(f * gl8Var.getVideoDuration());
        }
    }

    public final void D2() {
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
            xl8 xl8Var = this.N;
            ValueAnimator valueAnimator = xl8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                xl8Var.n = null;
            }
            xl8Var.r = f;
            xl8Var.c[0].setRightPadding((int) f);
            xl8Var.d.setRightPadding(f);
        }
    }

    public final void E0() {
        boolean[] zArr = this.x1;
        zArr[1] = false;
        zArr[0] = false;
        this.f0.invalidate();
    }

    public final int E1() {
        int i;
        if (this.B8 > 1048576000) {
            return this.g8 - 1;
        }
        SharedPreferences e1 = mj7.e1();
        int i2 = this.g8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = e1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        lt3 q = lt3.q(this.U);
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

    public final void E2(Object obj) {
        CharSequence charSequence;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (this.w7) {
            charSequence = this.x7;
        } else if (obj instanceof uu6) {
            charSequence = ((uu6) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof yu6)) {
            charSequence = ((yu6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(bn.cloneSpans(charSequence, 3));
        }
        yw3 editText = d0().f.getEditText();
        gw1 gw1Var = this.k4;
        if (gw1Var != null && ((encryptedChat = gw1Var.h) == null || bm.Y0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void F0() {
        bh8 bh8Var = this.D1;
        if (bh8Var != null) {
            bh8Var.b(null, 0, false, false, null, null, null);
            if (this.d2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.D1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.D1.setVisibility(0);
            this.D1.setAlpha(1.0f);
            w63 w63Var = this.D1.b;
            w63Var.q();
            CropAreaView cropAreaView2 = w63Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.u2 = true;
        }
    }

    public final void F1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        long j;
        boolean z5;
        String str;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        lu6 lu6Var;
        lu6 lu6Var2;
        TLRPC.Chat chat;
        int i3;
        gw1 gw1Var;
        hu5 hu5Var;
        String str2;
        long j2;
        String M0;
        TextureView textureView;
        if (!K0() && this.d != null && !this.v2) {
            zoc zocVar = null;
            if (this.d2 == 1) {
                if (!z4 && (hu5Var = this.p2) != null) {
                    TLObject tLObject = hu5Var.a;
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
                    ad0 ad0Var = new ad0((ayb) null);
                    view.e = new Path();
                    ad0Var.q(glc.h(glc.t0).f());
                    imageReceiver.U(glc.h(glc.t0).f(), ad0Var, null);
                    imageReceiver2.U(glc.h(glc.t0).f(), ad0Var, null);
                    Drawable drawable = context.getDrawable(2131232066);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.p2.a;
                    ul8 ul8Var = this.f0;
                    bh8 bh8Var = this.D1;
                    ad0Var.k(tLObject2);
                    imageReceiver.U(tLObject2, ad0Var, null);
                    view.c = ul8Var;
                    view.d = bh8Var;
                    deVar.W = view;
                    if (this.p2.c == 1) {
                        if (glc.h(this.U).n == j2) {
                            deVar.U = bm.V2(ii6.M0(2131745133, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            deVar.U = bm.V2(ii6.a0(null, null, 2131745134, str2, str2));
                        }
                        if (this.H4) {
                            M0 = ii6.M0(2131745131, "SetVideo");
                        } else {
                            M0 = ii6.M0(2131745153, "SetPhoto");
                        }
                    } else {
                        if (this.H4) {
                            deVar.U = bm.V2(ii6.a0(null, null, 2131743952, str2));
                        } else {
                            deVar.U = bm.V2(ii6.a0(null, null, 2131743963, str2));
                        }
                        M0 = ii6.M0(2131743961, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), new jd8((byte) 5));
                    alertDialog$Builder.j(str4, new vd() {
                        @Override
                        public final void o(de deVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.f9;
                            PhotoViewer.this.F1(z, i, i2, z2, z3, true);
                        }
                    });
                    deVar.J = eyb.Yg;
                    deVar.R0 = true;
                    deVar.k(hp2.o(-15461356, 204));
                    deVar.show();
                    deVar.p(eyb.v0(null, eyb.Wg, false));
                    deVar.setOnDismissListener(new ni3(this, (byte) 1));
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
                            cg4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (gw1Var = this.k4) != null) {
                TLRPC.Chat chat2 = gw1Var.e;
                if (gw1Var.h() != null || ((bf2.T(chat2) && chat2.megagroup) || !bf2.T(chat2))) {
                    mj7.s1(this.U).Z3.edit().putBoolean("silent_" + this.k4.a(), !z).commit();
                }
            }
            zoc l0 = l0();
            if (!this.g7.isEmpty() && (i3 = this.O4) >= 0 && i3 < this.g7.size()) {
                Object obj = this.g7.get(this.O4);
                if (obj instanceof mu6) {
                    ((mu6) obj).s = l0;
                }
            }
            gw1 gw1Var2 = this.k4;
            if (gw1Var2 != null && (chat = gw1Var2.e) != null && this.d2 != 11) {
                if (!this.s1 && l0 == null) {
                    if (!bf2.p(chat)) {
                        l4c.x(null, 2131749280, new m41(this.f0, this.w2), null);
                        return;
                    }
                } else if (!bf2.u(chat)) {
                    l4c.x(null, 2131749276, new m41(this.f0, this.w2), null);
                    return;
                }
            }
            this.v2 = true;
            if (l0 != null) {
                long j4 = ((float) l0.q) * 0.9f;
                if ((j4 > 2097152000 && !glc.h(this.U).p()) || j4 > 4194304000L) {
                    if (this.b2 != null) {
                        b32 b32Var = this.b2;
                        new cb6(6, glc.t0, null, b32Var.b.getContext(), b32Var.k1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.d2 == 11) {
                    Object obj2 = this.g7.get(this.O4);
                    if (obj2 instanceof uu6) {
                        uu6 uu6Var = (uu6) obj2;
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
                        jdb jdbVar = this.o5;
                        if (jdbVar != null && jdbVar.j0 && jdbVar.getSourceBitmap() != null) {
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
                            this.B4.h(canvas, null);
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
                            this.B4.h(canvas, null);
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
                            this.x4.e = !B0();
                            this.x4.draw(canvas);
                            this.x4.e = true;
                            canvas.restore();
                        } else {
                            j = 0;
                        }
                        if (B0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f10 = M2 / 2.0f;
                            matrix.preTranslate(f10, f10);
                            if (this.o6 != null) {
                                f6 = bm.U1(0.0f, this.f6, this.k6);
                                f2 = bm.U1(this.Z5, this.d6, this.k6);
                                f = 2.0f;
                                f3 = bm.U1(this.a6, this.e6, this.k6);
                                f4 = bm.U1(this.X5, this.c6, this.k6);
                                f5 = bm.U1(this.W5, this.b6, this.k6);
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
                            int q = this.B4.q();
                            int o = this.B4.o();
                            float f11 = i02;
                            float f12 = g0;
                            float min = Math.min(f11 / q, f12 / o);
                            p63 p63Var = this.E1;
                            int i4 = p63Var.i;
                            if (i4 == 90 || i4 == 270) {
                                o = q;
                                q = o;
                            }
                            float f13 = p63Var.j;
                            float f14 = p63Var.k;
                            float f15 = q;
                            float f16 = o;
                            float f17 = f11 / ((int) ((((1.0f - f13) * 0.0f) + f13) * f15));
                            float f18 = (int) ((((1.0f - f14) * 0.0f) + f14) * f16);
                            if (f17 * f18 > f12) {
                                f17 = f12 / f18;
                            }
                            int i5 = this.d2;
                            rl8 rl8Var = this.W4;
                            if (i5 == 1 || p63Var.a) {
                                TextureView textureView2 = this.C2;
                                if (textureView2 != null) {
                                    lu6 lu6Var3 = rl8Var.c;
                                    if (lu6Var3 != null && lu6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    tl8 tl8Var = this.F2;
                                    if (tl8Var != null) {
                                        tl8Var.setScaleX(this.C2.getScaleX());
                                    }
                                }
                                lu6 lu6Var4 = rl8Var.c;
                                if (lu6Var4 != null) {
                                    f7 = lu6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f17 / min) / jo4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(p63Var.d * 1.0f, p63Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(l4c.B(p63Var.b, f15, min, 1.0f), l4c.B(p63Var.c, f16, min, 1.0f));
                                float f19 = p63Var.g + i4;
                                if (f19 > 180.0f) {
                                    f19 -= 360.0f;
                                }
                                matrix.preRotate(f19);
                            }
                            if (!this.g7.isEmpty() && (lu6Var2 = rl8Var.c) != null && lu6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, jo4.y(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.B4;
                            matrix.preTranslate((-imageReceiver4.N0) / f, (-imageReceiver4.O0) / f);
                            ImageReceiver imageReceiver5 = this.B4;
                            matrix.preScale(imageReceiver5.N0, imageReceiver5.O0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = uu6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            str = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                int i7 = i6 + 1;
                                xoc a = ((xoc) obj3).a();
                                float f20 = a.c;
                                float f21 = a.d;
                                float f22 = a.f + f20;
                                float f23 = a.g + f21;
                                float f24 = M2;
                                float[] fArr = {f20, f21, f22, f21, f22, f23, f20, f23};
                                matrix.mapPoints(fArr);
                                Matrix matrix2 = matrix;
                                ArrayList arrayList3 = arrayList2;
                                a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / f24;
                                float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / f24;
                                a.g = sqrt;
                                a.c = (((fArr[0] + fArr[4]) / f) / f24) - (a.f / f);
                                a.d = (((fArr[1] + fArr[5]) / f) / f24) - (sqrt / f);
                                a.v = 1.0f;
                                a.A = true;
                                if (uu6Var.w && (lu6Var = uu6Var.A) != null) {
                                    a.e = (float) (a.e - ((lu6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.a6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str == null) {
                                    str = bb7.V(document, null, null);
                                }
                                M2 = f24;
                                matrix = matrix2;
                                i6 = i7;
                                arrayList2 = arrayList3;
                            }
                            zocVar = new zoc();
                            zocVar.I = true;
                            zocVar.k = 512;
                            zocVar.h = 512;
                            zocVar.l = 512;
                            zocVar.i = 512;
                            zocVar.G = arrayList;
                            long k = Utilities.k(uu6Var.t, 2999L, 800L);
                            zocVar.r = k;
                            zocVar.v = k;
                            zocVar.m = 200000;
                            zocVar.n = 30;
                            z5 = true;
                            zocVar.N = true;
                            zocVar.q = 262144L;
                        } else {
                            z5 = true;
                            str = null;
                        }
                        TLRPC.PhotoSize W = st5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        xf4.H(glc.t0);
                        String file = xf4.L(W, "webp", z5, z5).toString();
                        if (zocVar != null) {
                            zocVar.o = file;
                        }
                        ArrayList arrayList4 = this.q5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.q5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str5 = this.o5.d0;
                            if (str5 != null && ry3.g(str5) != null) {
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
                        iz2 e = iz2.e();
                        jdb jdbVar2 = this.o5;
                        ArrayList arrayList6 = this.q5;
                        zoc zocVar2 = zocVar;
                        kk8 kk8Var = new kk8(this, file, zocVar2, uu6Var, z, i, i2, z3);
                        ez2 ez2Var = e.U;
                        Activity X = bm.X(jdbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(kk8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = zocVar2;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new s83(), 0);
                            bm.r(ez2Var);
                            bm.g3(ez2Var, 16L);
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
                    bm.g3(new fj8(this, (byte) 5), 200L);
                } else {
                    A(false, false);
                }
            }
        }
    }

    public final void F2() {
        int i;
        bb7 bb7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.X6;
        if (!arrayList.isEmpty() && (i = this.P4) >= 0 && i < arrayList.size() && (bb7Var = (bb7) arrayList.get(this.P4)) != null) {
            if (this.m5 && (message = bb7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, zdc.C0())) {
                J1(bb7Var, s1(bb7Var), false, true);
            } else {
                J1(bb7Var, bb7Var.z, this.m5, true);
            }
        }
    }

    public final void G() {
        lu6 lu6Var;
        int width;
        int width2;
        if (this.O1 != null) {
            return;
        }
        if (this.d2 == 1) {
            lu6Var = new lu6();
            lu6Var.k = this.E1.i;
        } else {
            lu6Var = this.W4.c;
        }
        lu6 lu6Var2 = lu6Var;
        int q = this.B4.q();
        int o = this.B4.o();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(q, o, config);
        jdb jdbVar = this.o5;
        if (jdbVar != null && jdbVar.getSourceBitmap() != null) {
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
        Bitmap createBitmap2 = Bitmap.createBitmap(this.B4.q(), this.B4.o(), config);
        if (this.B4.n() != null) {
            Bitmap n = this.B4.n();
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            canvas2.rotate(this.B4.V);
            float width4 = createBitmap2.getWidth();
            if ((this.B4.V / 90) % 2 != 0) {
                width = n.getHeight();
            } else {
                width = n.getWidth();
            }
            float f2 = width4 / width;
            RectF rectF2 = bm.P;
            rectF2.set(((-n.getWidth()) / 2.0f) * f2, ((-n.getHeight()) / 2.0f) * f2, (n.getWidth() / 2.0f) * f2, (n.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(n, (Rect) null, rectF2, new Paint(3));
        }
        yk8 yk8Var = new yk8(this, this.E, this.U, createBitmap2, createBitmap, this.B4.V, lu6Var2);
        this.O1 = yk8Var;
        yk8Var.s.setOnClickListener(new qi8(this, (byte) 5));
        this.O1.w.setOnClickListener(new qi8(this, (byte) 6));
        this.O1.setEraser(this.N1);
        int indexOfChild = this.f0.indexOfChild(this.t5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.f0.getChildCount();
        }
        this.f0.addView(this.O1, indexOfChild, j3f.c(-1.0f, -1));
        this.P1 = false;
    }

    public final void G0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.G0(int):void");
    }

    public final void G1(hu5 hu5Var) {
        String str;
        int i;
        TLRPC.User user;
        this.p2 = hu5Var;
        if (this.d2 == 1) {
            if (T2()) {
                this.o0.setVisibility(0);
                this.T0.setVisibility(8);
            } else {
                this.T0.setVisibility(0);
                this.o0.setVisibility(8);
            }
            if (hu5Var != null && (user = hu5Var.b) != null && hu5Var.c == 1 && this.p2.d) {
                boolean z = hu5Var.e;
                bh8 bh8Var = this.D1;
                String str2 = user.first_name;
                if (z) {
                    bh8Var.setSubtitle(ii6.a0(null, null, 2131745146, str2));
                } else {
                    bh8Var.setSubtitle(ii6.a0(null, null, 2131745147, str2));
                }
            } else {
                this.D1.setSubtitle(null);
            }
        }
        if (hu5Var != null) {
            if (hu5Var.c == 2) {
                if (hu5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743953;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743964;
                }
                X1(ii6.M0(i, str));
            }
            if (hu5Var.e) {
                this.a8.setText(ii6.M0(2131745169, "SetCover"));
            }
            this.G.setBackground(null);
            this.G.setElevation(2.0f);
        }
    }

    public final void G2() {
        int i = eyb.ig;
        int y0 = y0(i);
        yk3 yk3Var = this.T0;
        if (yk3Var != null) {
            yk3Var.k();
            this.T0.invalidate();
        }
        CheckBox checkBox = this.O0;
        if (checkBox != null) {
            checkBox.c(y0(i), -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(y0, mode);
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
        rc2 rc2Var = this.V0;
        if (rc2Var != null) {
            ((TextView) rc2Var.b).setTextColor(y0);
        }
        rc2 rc2Var2 = this.W7;
        if (rc2Var2 != null) {
            ((TextView) rc2Var2.b).setTextColor(y0);
        }
        zk8 zk8Var = this.M1;
        if (zk8Var != null) {
            zk8Var.updateColors();
        }
        sh8 sh8Var = this.J1;
        if (sh8Var != null) {
            ImageView imageView6 = sh8Var.C0;
            ImageView imageView7 = sh8Var.B0;
            ImageView imageView8 = sh8Var.A0;
            ayb aybVar = sh8Var.J0;
            TextView textView = sh8Var.h0;
            if (textView != null) {
                textView.setTextColor(eyb.u0(i, aybVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), mode));
            }
            sh8Var.e();
        }
        gk8 gk8Var = this.V1;
        if (gk8Var != null) {
            gk8Var.H(this.w2);
        }
        hk8 hk8Var = this.W1;
        if (hk8Var != null) {
            hk8Var.H(this.w2);
        }
        dk8 dk8Var = this.Z7;
        if (dk8Var != null) {
            dk8Var.invalidate();
        }
        dm8 dm8Var = this.p1;
        if (dm8Var != null) {
            int childCount = dm8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.p1.getChildAt(i2);
                if (childAt instanceof fi8) {
                    ((fi8) childAt).c.b(eyb.Q9, eyb.R9, eyb.P9);
                }
            }
        }
        wj8 wj8Var = this.U3;
        if (wj8Var != null) {
            wj8Var.M0(true);
        }
    }

    public final void H() {
        int q;
        int o;
        lu6 lu6Var;
        Bitmap n;
        if (this.M1 == null) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                voc vocVar = (voc) textureView;
                q = vocVar.getVideoWidth();
                o = vocVar.getVideoHeight();
                while (true) {
                    if (q <= 1280 && o <= 1280) {
                        break;
                    }
                    q /= 2;
                    o /= 2;
                }
            } else {
                q = this.B4.q();
                o = this.B4.o();
            }
            Bitmap bitmap = this.x4.getBitmap();
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(q, o, Bitmap.Config.ARGB_8888);
            }
            Bitmap bitmap2 = bitmap;
            int i = this.d2;
            rl8 rl8Var = this.W4;
            boolean z = true;
            if (i == 1) {
                lu6Var = new lu6();
                lu6Var.k = this.E1.i;
            } else {
                lu6Var = rl8Var.c;
            }
            lu6 lu6Var2 = lu6Var;
            e46 e46Var = new e46(this.h0, false, new vi8(this, (byte) 2));
            e46Var.f = true;
            e46Var.g = true;
            this.L1 = e46Var;
            if (this.t4 == 3) {
                z = false;
            }
            e46Var.b(z);
            Activity activity = this.E;
            int i2 = this.U;
            if (this.s1) {
                n = null;
            } else {
                n = this.B4.n();
            }
            zk8 zk8Var = new zk8(this, activity, activity, i2, bitmap2, n, this.B4.V, rl8Var.e, lu6Var2, new pi8(this, (byte) 11), this.w2);
            this.M1 = zk8Var;
            rm0 c = this.Z.c(zk8Var.D0, null, false);
            c.q(s4e.i(this.w2));
            zk8Var.setBlurredBackgroundDrawableForTools(c);
            this.f0.addView(this.M1.getView(), j3f.c(-1.0f, -1));
            this.M1.setOnDoneButtonClickedListener(new pi8(this, (byte) 12));
            this.M1.getCancelView().setOnClickListener(new qi8(this, (byte) 9));
            this.M1.p0(bm.M(126.0f));
            this.M1.setOffsetTranslationX(-bm.M(12.0f));
        }
    }

    public final void H0() {
        jdb jdbVar = this.o5;
        if (jdbVar == null || !jdbVar.W) {
            rh9 rh9Var = this.a0;
            if (rh9Var != null) {
                Iterator it = rh9Var.iterator();
                while (it.hasNext()) {
                    pm0 pm0Var = ((rm0) it.next()).j0;
                    if (pm0Var != null) {
                        pm0Var.h = true;
                    }
                }
            }
            rh9 rh9Var2 = this.b0;
            if (rh9Var2 != null) {
                Iterator it2 = rh9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            gk8 gk8Var = this.V1;
            if (gk8Var != null) {
                gk8Var.m();
            }
            hk8 hk8Var = this.W1;
            if (hk8Var != null) {
                hk8Var.m();
            }
            ml8 ml8Var = this.s5;
            if (ml8Var != null) {
                ml8Var.invalidate();
            }
            ml8 ml8Var2 = this.u5;
            if (ml8Var2 != null) {
                ml8Var2.invalidate();
            }
            ml8 ml8Var3 = this.v5;
            if (ml8Var3 != null) {
                ml8Var3.invalidate();
            }
            ml8 ml8Var4 = this.w5;
            if (ml8Var4 != null) {
                ml8Var4.invalidate();
            }
            ml8 ml8Var5 = this.x5;
            if (ml8Var5 != null) {
                ml8Var5.invalidate();
            }
            dk8 dk8Var = this.Z7;
            if (dk8Var != null && dk8Var.f0) {
                dk8Var.invalidate();
            }
            ul8 ul8Var = this.f0;
            if (ul8Var != null) {
                ul8Var.invalidate();
            }
        }
    }

    public final void H1(boolean z) {
        if (this.o2 != z) {
            this.o2 = z;
            this.R1.setLayerType(2, null);
            this.R1.getCurrentView().setLayerType(2, null);
            this.R1.getNextView().setLayerType(2, null);
        }
    }

    public final void H2(boolean z) {
        ul8 ul8Var;
        int i;
        if (this.d2 != 1 && (ul8Var = this.f0) != null) {
            if (!z) {
                if (ul8Var.getPaddingLeft() <= 0 && this.f0.getPaddingRight() <= 0) {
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

    public final void I() {
        em8 em8Var = new em8(this.f0.getContext(), this);
        this.i3 = em8Var;
        this.f0.addView(em8Var, j3f.e(-1, 48, 83));
        yl4 yl4Var = new yl4(this, (byte) 27);
        pk8 pk8Var = new pk8(this, yl4Var);
        wb wbVar = new wb((byte) 27, this.f0.getContext(), this);
        this.r3 = wbVar;
        wbVar.setAccessibilityDelegate(pk8Var);
        this.r3.setImportantForAccessibility(1);
        this.i3.addView(this.r3, j3f.c(-1.0f, -1));
        eqc eqcVar = new eqc(this.r3);
        this.q3 = eqcVar;
        eqcVar.z = bm.M(2.0f);
        eqc eqcVar2 = this.q3;
        eqcVar2.k = 872415231;
        eqcVar2.l = 872415231;
        eqcVar2.m = -1;
        eqcVar2.n = -1;
        eqcVar2.A = 1509949439;
        eqcVar2.j = yl4Var;
        rk8 rk8Var = new rk8(this, this.f0.getContext(), new wi8(this));
        this.s3 = rk8Var;
        rk8Var.setAlpha(0.0f);
        this.f0.addView(this.s3, j3f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        wva wvaVar = new wva(this.f0.getContext());
        this.o3 = wvaVar;
        wvaVar.setTextColor(-1);
        this.o3.setGravity(53);
        this.o3.setTextSize(14);
        this.o3.setImportantForAccessibility(2);
        this.i3.addView(this.o3, j3f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.f0.getContext());
        this.p3 = imageView;
        imageView.setImageResource(2131232262);
        this.p3.setContentDescription(ii6.M0(2131754719, "AccExitFullscreen"));
        this.p3.setScaleType(ImageView.ScaleType.CENTER);
        this.p3.setBackground(eyb.c0(1090519039, 1, -1));
        this.p3.setVisibility(4);
        this.i3.addView(this.p3, j3f.e(48, 48, 53));
        this.p3.setOnClickListener(new ej8(this, (byte) 6));
    }

    public final void I0() {
        hn8 hn8Var = this.W8;
        if (hn8Var != null) {
            hn8Var.e();
        }
    }

    public final void I1() {
        voc vocVar;
        voc vocVar2;
        if (!this.h2 && this.d2 == 1) {
            if (!this.s1 || ((vocVar2 = (voc) this.C2) != null && vocVar2.getVideoWidth() > 0 && vocVar2.getVideoHeight() > 0)) {
                this.h2 = true;
                Bitmap n = this.B4.n();
                int i = this.B4.V;
                if (n == null) {
                    n = this.i0.getBitmap();
                    i = this.i0.getOrientation();
                }
                Bitmap bitmap = n;
                int i2 = i;
                if (bitmap != null || this.C2 != null) {
                    bh8 bh8Var = this.D1;
                    if (this.s1) {
                        vocVar = (voc) this.C2;
                    } else {
                        vocVar = null;
                    }
                    bh8Var.b(bitmap, i2, false, false, this.E1, vocVar, this.W4.c);
                }
            }
        }
    }

    public final void I2(float f) {
        int i0;
        int g0;
        boolean z;
        View view;
        vk8 vk8Var = this.z2;
        if (vk8Var != null && vk8Var.getVisibility() == 0 && this.H3) {
            if (this.E2) {
                view = this.D2;
            } else {
                view = this.C2;
            }
            f *= Math.min(i0(this.t4) / view.getMeasuredWidth(), A0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.B4;
        float f2 = imageReceiver.N0;
        float f3 = imageReceiver.O0;
        lu6 lu6Var = this.W4.c;
        if (lu6Var != null) {
            f2 *= lu6Var.e;
            f3 *= lu6Var.f;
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
        zk8 zk8Var = this.M1;
        if (zk8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = zk8Var.Y0;
            boolean z2 = !z;
            if (zk8Var.D1 != z2) {
                zk8Var.D1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                dt8.u(animate.alpha(f4), f73.h, 240L);
            }
        }
    }

    public final void J(wu6 wu6Var) {
        hn0 hn0Var;
        if (this.C2 == null) {
            vk8 vk8Var = new vk8((byte) 0, this.E, this);
            this.z2 = vk8Var;
            vk8Var.setWillNotDraw(false);
            this.z2.setVisibility(4);
            this.f0.addView(this.z2, 0, j3f.e(-1, -1, 17));
            this.E2 = false;
            if (this.g7.isEmpty()) {
                if (this.b && this.T2 == null) {
                    this.D2 = new SurfaceView(this.E);
                    this.E2 = true;
                } else {
                    this.C2 = new TextureView(this.E);
                }
            } else {
                voc vocVar = new voc(this.G2, this.E);
                this.c0.e();
                cn0 cn0Var = this.c0;
                vocVar.s = cn0Var;
                sj4 sj4Var = vocVar.b;
                if (sj4Var != null && (hn0Var = sj4Var.J) != null) {
                    cn0 cn0Var2 = hn0Var.t;
                    if (cn0Var2 != null && cn0Var2.m != null) {
                        cn0Var2.m = null;
                    }
                    hn0Var.t = cn0Var;
                    if (cn0Var != null && cn0Var.m != hn0Var) {
                        cn0Var.m = hn0Var;
                        cn0Var.d();
                    }
                }
                if (wu6Var != null) {
                    vocVar.setDelegate(new bj8(wu6Var, (byte) 0));
                }
                this.C2 = vocVar;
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
                this.z2.addView(this.C2, j3f.e(-1, -1, 17));
            } else {
                this.z2.addView(this.D2, j3f.e(-1, -1, 17));
            }
            tl8 tl8Var = new tl8(this.E, this);
            this.F2 = tl8Var;
            tl8Var.setPivotX(0.0f);
            this.F2.setPivotY(0.0f);
            this.F2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.z2.addView(this.F2, j3f.e(-1, -1, 17));
            if (this.d2 == 1) {
                View view = new View(this.E);
                this.A2 = view;
                view.setBackgroundColor(-1);
                this.A2.setAlpha(0.0f);
                this.z2.addView(this.A2, j3f.e(-1, -1, 17));
            }
        }
    }

    public final boolean J0() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.F.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
            return false;
        }
    }

    public final void J1(bb7 bb7Var, CharSequence charSequence, boolean z, boolean z2) {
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
        f2(this.Q4, z2);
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
                        this.Q0.addView(this.R1, j3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.U1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.f0.getContext());
                        this.a2 = frameLayout2;
                        this.R1.setContainer(frameLayout2);
                        al8 al8Var = new al8(this, this.f0.getContext(), this.R1, this.a2, (byte) 0);
                        this.U1 = al8Var;
                        this.R1.setScrollView(al8Var);
                        this.a2.setClipChildren(false);
                        this.U1.addView(this.a2, new ViewGroup.LayoutParams(-1, -2));
                        this.f0.addView(this.U1, j3f.e(-1, -1, 80));
                    }
                    if (this.R1.getParent() != this.a2) {
                        this.Q0.removeView(this.R1);
                        this.R1.setMeasureAllChildren(true);
                        this.a2.addView(this.R1, -1, -2);
                        this.s3.bringToFront();
                    }
                    if (bb7Var != null && bb7Var.s4()) {
                        if (this.S1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.F);
                            this.S1 = frameLayout3;
                            frameLayout3.setBackground(eyb.W(620756991, 369098751, 8, 8));
                            t9f.b(this.S1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.F);
                            this.T1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.T1.setTextColor(-1);
                            this.T1.setTypeface(bm.o());
                            this.S1.addView(this.T1, j3f.e(-2, -2, 17));
                            this.S1.setOnClickListener(new qi8(this, (byte) 4));
                        }
                        bm.E2(this.S1);
                        this.T1.setText(bb7Var.Y0);
                        this.a2.addView(this.S1, j3f.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.R1.setPadding(0, 0, 0, bm.M(64.0f));
                        this.S1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.S1;
                        if (frameLayout4 != null) {
                            bm.E2(frameLayout4);
                            this.R1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.R1.getCurrentView().getText());
                ql8 ql8Var = this.R1;
                if (z2) {
                    currentView = ql8Var.getNextView();
                } else {
                    currentView = ql8Var.getCurrentView();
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
                        TransitionSet duration = new TransitionSet().addTransition(new bl8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new bl8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.U1.l0 = true;
                            duration.addTransition(new dl8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.R1);
                        }
                        TransitionManager.beginDelayedTransition(this.U1, duration);
                    }
                    z4 = true;
                } else {
                    this.R1.getCurrentView().setText((CharSequence) null);
                    al8 al8Var2 = this.U1;
                    if (al8Var2 != null) {
                        al8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    eyb.G(null, true);
                    if (bb7Var == null || !this.m5 || (message = bb7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, zdc.C0())) {
                        if (bb7Var != null && !bb7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            bb7Var.c(spannableString, true, false);
                            if (bb7.N4(bb7Var.k)) {
                                bb7.h(bb7Var.Q3(), spannableString, false, 3, (int) bb7Var.M0(), false);
                            }
                            cloneSpans = ry3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = ry3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (bb7Var != null && bb7Var.s4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(bb7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) bb7Var.S0);
                            spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new kl8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.R1.setTag(cloneSpans);
                    try {
                        ql8 ql8Var2 = this.R1;
                        if (this.q2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ql8Var2.a(cloneSpans, z2, z7);
                        al8 al8Var3 = this.U1;
                        if (al8Var3 != null) {
                            al8Var3.H(al8Var3.getWidth(), al8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.K && (!this.s1 || this.Q0.getVisibility() == 0 || this.j7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ql8 ql8Var3 = this.R1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    ql8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.j2;
                    ql8 ql8Var4 = this.R1;
                    if (z10) {
                        ql8Var4.a(ii6.M0(2131754447, "AddCaption"), z2, false);
                        this.R1.getCurrentView().setTextColor(-1291845633);
                        this.R1.setTag("empty");
                        this.R1.setVisibility(0);
                    } else {
                        ql8Var4.a(null, z2, false);
                        this.R1.getCurrentView().setTextColor(-1);
                        ql8 ql8Var5 = this.R1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        ql8Var5.b(4, z5);
                        this.R1.setTag(null);
                    }
                }
                if (this.R1.getCurrentView() instanceof pl8) {
                    ((pl8) this.R1.getCurrentView()).setLoading(z);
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

    public final void J2() {
        boolean z;
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            vpcVar.s0(z);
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
                this.N.a(ii6.M0(2131744913, "SoundMuted"), true);
            }
            hq7 hq7Var = this.e1;
            hq7Var.e = true;
            hq7Var.invalidateSelf();
            if (this.k1.getTag() != null) {
                this.k1.setAlpha(0.5f);
                this.k1.setEnabled(false);
            }
            int i = this.d2;
            dk8 dk8Var = this.Z7;
            if (i == 1) {
                dk8Var.setMaxProgressDiff(9600.0f / this.p8);
                this.Z7.setMode(1);
                P2();
                return;
            }
            dk8Var.setMaxProgressDiff(1.0f);
            this.Z7.setMode(0);
            return;
        }
        this.N.a(this.K8, true);
        hq7 hq7Var2 = this.e1;
        hq7Var2.e = false;
        hq7Var2.invalidateSelf();
        if (this.k1.getTag() != null) {
            this.k1.setAlpha(1.0f);
            this.k1.setEnabled(true);
        }
        this.Z7.setMaxProgressDiff(1.0f);
        this.Z7.setMode(0);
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
        this.o6.setInterpolator(f73.f);
        this.o6.addListener(new ok8(this, (byte) 0));
        this.o6.start();
        u63 u63Var = this.D1.b.M;
        if (u63Var != null) {
            z = u63Var.j;
        }
        return !z;
    }

    public final boolean K0() {
        hd1 d0 = d0();
        if (d0 != null) {
            if (d0.M.c() || d0.f.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K1(int i) {
        L1(true, false, false, i);
    }

    public final void K2(float f, float f2, float f3, float f4) {
        float f5 = f - (f3 / 2.0f);
        float f6 = f2 - (f4 / 2.0f);
        boolean z = this.b9;
        RectF rectF = this.a9;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.b9 = true;
            if (this.W8 != null && !this.c9) {
                this.c9 = true;
                bm.g3(this.d9, 150L);
            }
        }
    }

    public final boolean L(float f, boolean z, Runnable runnable) {
        bh8 bh8Var;
        float f2;
        if (this.o6 == null && (bh8Var = this.D1) != null) {
            bh8Var.b.i();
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
                    int q = imageReceiver.q();
                    int o = this.B4.o();
                    if (Math.abs((((int) this.D1.b.getStateOrientation()) / 90) % 2) == 1) {
                        o = q;
                        q = o;
                    }
                    lu6 lu6Var = this.W4.c;
                    if (lu6Var != null) {
                        q = (int) (q * lu6Var.e);
                        o = (int) (o * lu6Var.f);
                    }
                    float f3 = q;
                    float f4 = o;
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
                this.Z5 = z1(false) * this.Z5;
                this.d6 = z1(false) * this.d6;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new nz1(this, f, this.D1.c.getRotation(), (byte) 6));
            this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat);
            this.o6.setDuration(250L);
            this.o6.setInterpolator(f73.f);
            this.o6.addListener(new mo4(this, f, runnable, (byte) 3));
            this.o6.start();
            if (Math.abs(this.D1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean L0() {
        int i;
        if (this.h7 != null && (i = this.O4) >= 0) {
            ArrayList arrayList = this.e7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.O4);
                tt5 tt5Var = (tt5) this.Z6.get(this.O4);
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
                } else if (tt5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = tt5Var.f;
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

    public final void L1(boolean r43, boolean r44, boolean r45, int r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.L1(boolean, boolean, boolean, int):void");
    }

    public final void L2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.L2():void");
    }

    public final void M() {
        if (this.E != null && this.h0 != null) {
            hn8 hn8Var = this.W8;
            if (hn8Var != null) {
                this.W8 = null;
                hn8Var.b();
            }
            q9d q9dVar = this.J7;
            if (q9dVar != null) {
                q9dVar.a();
                this.J7 = null;
            }
            ConnectionsManager.getInstance(this.U).cancelRequestsForGuid(this.c);
            w1(false);
            try {
                if (this.h0.getParent() != null) {
                    ((WindowManager) this.E.getSystemService("window")).removeViewImmediate(this.h0);
                    a1();
                }
                this.h0 = null;
            } catch (Exception e) {
                cg4.g(e, true);
            }
            wt5 wt5Var = this.i5;
            if (wt5Var != null) {
                wt5Var.a();
                this.i5 = null;
            }
            this.i0.setImageBitmap(null);
            if (this == m9) {
                m9 = null;
            } else {
                l9 = null;
            }
            a1();
        }
    }

    public final boolean M0(vl8 vl8Var) {
        if (vl8Var != null) {
            Object g = vl8Var.g();
            if (g instanceof bb7) {
                bb7 bb7Var = (bb7) g;
                if (bb7Var.k != null) {
                    if (mj7.s1(this.U).E2(bb7.B0(bb7Var.k)) || bb7Var.k.noforwards || bb7Var.z2()) {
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

    public final void M1() {
        if (this.m4 == 0) {
            N1(this.B4, this.O4, null);
            O1(this.O4, this.x4);
            N1(this.C4, this.O4 + 1, this.G1);
            O1(this.O4 + 1, this.z4);
            N1(this.A4, this.O4 - 1, this.F1);
            O1(this.O4 - 1, this.y4);
        }
    }

    public final void M2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.M2(int, boolean):void");
    }

    public final void N() {
        if (this.B4.m() == null && !this.g7.isEmpty() && this.d2 != 1) {
            String str = this.B4.R;
            String str2 = this.w4;
            if (str2 == null || !str2.equals(str)) {
                this.v4 = (byte) 0;
                wt5 p = this.B4.p();
                int i = this.B4.V;
                if (str != null && p != null && p.c != null) {
                    Utilities.e.b(new oa6(this, p, i, str, (byte) 21));
                }
            }
        }
    }

    public final void N1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.p63 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N1(org.telegram.messenger.ImageReceiver, int, p63):void");
    }

    public final void N2() {
        spc spcVar;
        spc spcVar2;
        int i;
        int i2;
        String str;
        spc spcVar3;
        spc Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        bb7 bb7Var;
        vpc vpcVar;
        spc spcVar4;
        int i3;
        spc spcVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.m7 == null && this.V4 == null && this.U4 != null) {
            L2();
        }
        vpc vpcVar2 = this.G2;
        String str12 = "";
        if (vpcVar2 != null && vpcVar2.Y() > 1) {
            this.u0.setRightIcon(2131232069);
            this.J0.setVisibility(8);
            this.y0.setVisibility(0);
            vpc vpcVar3 = this.G2;
            int T = vpcVar3.T();
            if (T >= 0 && T < vpcVar3.Y()) {
                spcVar = vpcVar3.Z(T);
            } else {
                spcVar = null;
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
                textView.setText(ii6.M0(2131746095, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(16.0f), bm.M(9.0f), bm.M(16.0f), bm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.y0.addView(textView, j3f.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.G2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) ii6.M0(2131746097, null));
                        if (i5 == this.G2.f0 && spcVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (hoa.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(spcVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(spcVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(spcVar.b())).append((CharSequence) "p");
                            }
                            spcVar4 = spcVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(eyb.p1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            spcVar5 = spcVar4;
                        } else {
                            spcVar4 = spcVar;
                            i3 = T2;
                            spcVar5 = null;
                        }
                    } else {
                        spcVar4 = spcVar;
                        i3 = T2;
                        spc Z2 = this.G2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746094, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746104, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746106, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746109, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746099, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746100, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746101, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746102, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) ii6.M0(2131746107, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (hoa.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(eyb.p1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        spcVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.y0, 0, spannableStringBuilder, true, this.v7);
                    if (hoa.N0 && spcVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = spcVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            upc upcVar = (upc) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(upcVar.m)) {
                                sb.append(upcVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(bm.j0(upcVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(bm.j0((long) upcVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (upcVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (upcVar.b()) {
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
                    if (i5 == this.G2.f0) {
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
                    spcVar = spcVar4;
                    i4 = -1;
                }
                spcVar2 = spcVar;
                i = T2;
                l8 l8Var = new l8(eyb.B8, this.w2, this.F);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.y0.addView(l8Var, j3f.o(-1, 8));
            } else {
                spcVar2 = spcVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.G2.Y()) {
                    int i11 = i10 + 1;
                    c8 c8Var = (c8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) ii6.M0(2131746097, null));
                        if (i10 == this.G2.f0 && spcVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (hoa.N0) {
                                spcVar3 = spcVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(spcVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(spcVar3.c));
                            } else {
                                spcVar3 = spcVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(spcVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(eyb.p1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = spcVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            spcVar3 = spcVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        spcVar3 = spcVar2;
                        Z = this.G2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746094, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746104, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746106, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746109, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746099, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746100, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746101, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746102, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) ii6.M0(2131746107, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (hoa.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(eyb.p1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (hoa.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            upc upcVar2 = (upc) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(upcVar2.m)) {
                                sb3.append(upcVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(bm.j0(upcVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(bm.j0((long) upcVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (upcVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (upcVar2.b()) {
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
                    if (i10 == this.G2.f0) {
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
                    spcVar2 = spcVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            spc spcVar6 = spcVar2;
            if (spcVar6 != null) {
                if (spcVar6.b() >= 2000) {
                    str12 = ii6.M0(2131746103, null);
                } else if (spcVar6.b() >= 1000) {
                    str12 = ii6.M0(2131746108, null);
                } else if (spcVar6.b() >= 700) {
                    str12 = ii6.M0(2131746098, null);
                } else {
                    str12 = spcVar6.b() + "p";
                }
            }
            this.x0.g.t(str12, true, true);
            rk8 rk8Var = this.s3;
            if (rk8Var != null && (bb7Var = this.S4) != null && (vpcVar = this.G2) != null) {
                rk8Var.c(bb7Var, vpcVar);
            }
            if (this.u7 != i) {
                try {
                    gp.b(0);
                    if (vj2.s().x()) {
                        vj2.s().M(k0());
                    }
                    vpc vpcVar4 = this.G2;
                    if (vpcVar4 != null) {
                        gp.z(vpcVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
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

    public final void O() {
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.g8)), this.f8);
        edit.commit();
        S2();
        P2();
    }

    public final void O1(int i, f68 f68Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (f68Var != null) {
            f68Var.a();
            f68Var.setVisibility(8);
            if (!this.g7.isEmpty() && i >= 0 && i < this.g7.size()) {
                Object obj = this.g7.get(i);
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    z = uu6Var.b;
                    str = uu6Var.j;
                    arrayList = uu6Var.p;
                } else {
                    if (obj instanceof yu6) {
                        yu6 yu6Var = (yu6) obj;
                        str = yu6Var.j;
                        arrayList = yu6Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                f68Var.setVisibility(0);
                if (this.d2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f68Var.b(arrayList, z, false, z2);
                if (str != null) {
                    f68Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(f68Var.a);
                    f68Var.d = bitmapDrawable;
                    f68Var.setBackground(bitmapDrawable);
                    return;
                }
                f68Var.a = null;
                f68Var.d = null;
                f68Var.setBackground(null);
            }
        }
    }

    public final void O2() {
        long j;
        int G;
        bb7 bb7Var;
        yl8 yl8Var = this.d;
        if (yl8Var != null) {
            int G2 = yl8Var.G();
            this.P0.a(G2);
            if (G2 == 0) {
                A2(false, true);
            }
            if (this.T0 != null) {
                yl8 yl8Var2 = this.d;
                long j2 = 0;
                if (yl8Var2 != null) {
                    j = yl8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (bb7Var = this.S4) != null) {
                    j = bb7.B0(bb7Var.k);
                }
                yk3 yk3Var = this.T0;
                yl8 yl8Var3 = this.d;
                if (yl8Var3 == null || !yl8Var3.p() || this.d.v()) {
                    j2 = mj7.s1(this.U).M1(j);
                }
                yl8 yl8Var4 = this.d;
                if (yl8Var4 == null) {
                    G = 1;
                } else {
                    G = yl8Var4.G();
                }
                yk3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void P() {
        u86 u86Var = this.s7;
        if (u86Var != null) {
            u86Var.a();
            this.s7 = null;
        }
        u86 u86Var2 = this.c2;
        if (u86Var2 != null) {
            u86Var2.a();
            this.c2 = null;
        }
        try {
            if (this.h0.getParent() != null) {
                ((WindowManager) this.E.getSystemService("window")).removeView(this.h0);
                a1();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void P1(boolean r48, boolean r49, boolean r50, int r51) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P1(boolean, boolean, boolean, int):void");
    }

    public final void P2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P2():void");
    }

    public final void Q(android.graphics.Canvas r50, defpackage.gn0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, gn0, int, int, boolean, boolean, boolean):void");
    }

    public final void Q1(float f, View view, boolean z, boolean z2) {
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new ni8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new iy6(this, z, view, (byte) 12)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        view.setAlpha(f3);
        D2();
    }

    public final void Q2() {
        String X;
        String X2;
        int[] iArr = this.m3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.n3;
        Arrays.fill(iArr2, 0);
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            long max = Math.max(0L, vpcVar.S());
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
            gl8 gl8Var = this.g0;
            if (gl8Var != null && gl8Var.y) {
                long max3 = Math.max(0, gl8Var.getCurrentPosition());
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

    public final void R(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.R(android.graphics.Canvas, float, float):void");
    }

    public final void R1(View view, boolean z, boolean z2) {
        Q1(1.0f, view, z, z2);
    }

    public final void R2() {
        int i;
        eqc eqcVar = this.q3;
        if (eqcVar.f) {
            i = eqcVar.d;
        } else {
            i = eqcVar.b;
        }
        int M = (bm.M(2.0f) + ((eqc.S / 2) + i)) - (this.s3.getMeasuredWidth() / 2);
        int M2 = bm.M(10.0f);
        int measuredWidth = (this.i3.getMeasuredWidth() - bm.M(10.0f)) - (this.s3.getMeasuredWidth() / 2);
        rk8 rk8Var = this.s3;
        if (M < M2) {
            rk8Var.setPivotX(Utilities.i((rk8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.s3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            rk8Var.setPivotX(Utilities.i((rk8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.s3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            rk8Var.setPivotX(rk8Var.getMeasuredWidth() / 2.0f);
        }
        this.s3.setTranslationX(M);
    }

    public final void S(Canvas canvas) {
        boolean z;
        float d;
        int i;
        if (this.R4) {
            if (!hoa.Y) {
                d = 1.0f;
            } else {
                byte b = this.m4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                d = this.L8.d(z);
            }
            if (d <= 0.0f) {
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
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f0.getWidth(), this.f0.getHeight() + bm.n, (int) (d * (this.M0.getAlpha() - 127) * 2.007874f), 31);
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

    public final void S1(boolean z, boolean z2) {
        if (this.s0.getVisibility() != 0) {
            this.x0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.u1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.u1 - 1.0f) == 0.001f ? 0 : -1));
            oj2 oj2Var = this.x0;
            if (i < 0) {
                oj2Var.f.t("", z, true);
            } else {
                oj2Var.f.t(pya.a(this.u1).concat("x"), z, true);
            }
        }
        this.s0.e(z, this.u1);
        syb sybVar = this.J0;
        float f = this.u1;
        c8[] c8VarArr = (c8[]) sybVar.b;
        for (int i2 = 0; i2 < c8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                c8VarArr[i2].d(-9718023, -9718023);
            } else {
                c8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void S2() {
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

    public final void T(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.T(float, float, float, float, android.graphics.Canvas):void");
    }

    public final boolean T0() {
        if (this.I4 && U0() && this.d2 != 1) {
            return true;
        }
        return false;
    }

    public final void T1(Activity activity, org.telegram.ui.ActionBar.e eVar, ayb aybVar) {
        boolean z;
        u86 u86Var = this.s7;
        if (u86Var != null) {
            u86Var.a();
            this.s7 = null;
        }
        this.s7 = LaunchActivity.c0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        eyb.G(parentActivity, false);
        this.w2 = aybVar;
        this.l4 = eVar;
        int i = glc.t0;
        this.U = i;
        this.B4.d = i;
        this.A4.d = i;
        this.C4.d = i;
        gk8 gk8Var = this.V1;
        if (gk8Var != null) {
            gk8Var.setAccount(i);
            this.V1.f.m(false);
        }
        hk8 hk8Var = this.W1;
        if (hk8Var != null) {
            hk8Var.setAccount(this.U);
            this.W1.f.m(false);
        }
        jdb jdbVar = this.o5;
        if (jdbVar != null) {
            jdbVar.setCurrentAccount(this.U);
        }
        if (this.E != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.E = parentActivity;
            this.F = new ContextThemeWrapper(this.E, 2131755318);
            this.z1 = ViewConfiguration.get(this.E).getScaledTouchSlop();
            if (f9 == null) {
                f9 = new Drawable[]{this.E.getDrawable(2131231011), this.E.getDrawable(2131230934), this.E.getDrawable(2131231642)};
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
            this.h0.addView(clippingImageView, j3f.c(40.0f, 40));
            ul8 ul8Var = new ul8(this, parentActivity, parentActivity);
            this.f0 = ul8Var;
            ul8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.b4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.f0);
            }
            this.f0.setClipChildren(true);
            this.f0.setClipToPadding(true);
            this.h0.setClipChildren(false);
            this.h0.setClipToPadding(false);
            cn0 cn0Var = new cn0(this.f0);
            this.c0 = cn0Var;
            cn0Var.a = true;
            this.Y = new nj8(this);
            this.b0 = new rh9();
            this.a0 = new rh9();
            nj8 nj8Var = this.Y;
            tm0 tm0Var = new tm0(nj8Var, nj8Var, nj8Var);
            this.Z = tm0Var;
            tm0Var.e(new itc(this.f0), this.f0);
            this.Z.g = this.b0;
            this.d0 = new gn0(this.c0, this.f0);
            this.h0.addView(this.f0, j3f.e(-1, -1, 51));
            ul8 ul8Var2 = this.f0;
            wi8 wi8Var = new wi8(this);
            WeakHashMap weakHashMap = trc.a;
            lrc.i(ul8Var2, wi8Var);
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
            f68 f68Var = new f68(this.E);
            this.x4 = f68Var;
            f68Var.setVideoPosition(new wi8(this));
            this.f0.addView(this.x4, j3f.c(-2.0f, -2));
            f68 f68Var2 = new f68(this.E);
            this.y4 = f68Var2;
            this.f0.addView(f68Var2, j3f.c(-2.0f, -2));
            f68 f68Var3 = new f68(this.E);
            this.z4 = f68Var3;
            this.f0.addView(f68Var3, j3f.c(-2.0f, -2));
            e30 e30Var = new e30((byte) 2, parentActivity, this);
            this.G = e30Var;
            e30Var.setOverlayTitleAnimation(true);
            this.G.setTitleColor(-1);
            this.G.setSubtitleColor(-1);
            this.G.setBackgroundColor(2130706432);
            this.G.setOccupyStatusBar(!this.s);
            this.G.K(1090519039, false);
            this.G.L(-1, false);
            this.G.setBackButtonImage(2131231246);
            ImageView backButton = this.G.getBackButton();
            this.H = backButton;
            this.I = backButton.getBackground();
            this.J = null;
            xl8 xl8Var = new xl8(parentActivity);
            this.N = xl8Var;
            this.G.addView(xl8Var, j3f.e(-1, -1, 119));
            this.f0.addView(this.G, j3f.c(-2.0f, -1));
            wl8 wl8Var = new wl8(parentActivity);
            this.O = wl8Var;
            this.f0.addView(wl8Var, j3f.e(-1, -2, 55));
            this.G.setActionBarMenuOnItemClick(new xj8(this, aybVar));
            s6 x = this.G.x();
            this.B0 = x;
            x.setOnLayoutListener(new pi8(this, (byte) 19));
            t7 a = this.B0.a(26, 2131231793);
            this.F0 = a;
            a.setContentDescription(ii6.L0(2131751557));
            t9f.a(this.F0);
            R1(this.F0, false, false);
            t7 a2 = this.B0.a(11, 2131232227);
            this.E0 = a2;
            a2.setContentDescription(ii6.L0(2131748397));
            t7 a3 = this.B0.a(18, 2131232190);
            this.D0 = a3;
            a3.setContentDescription(ii6.L0(2131754805));
            t7 a4 = this.B0.a(4, 2131232191);
            this.C0 = a4;
            a4.setContentDescription(ii6.L0(2131750541));
            s6 s6Var = this.B0;
            oj2 oj2Var = new oj2(this.F, 2131232832, new s83());
            this.x0 = oj2Var;
            t7 c = s6Var.c(1, oj2Var);
            this.q0 = c;
            this.x0.setCallback(c.getIconView());
            this.q0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.q0.getPopupLayout().c = true;
            this.q0.getPopupLayout().setFitItems(true);
            this.q0.setMenuXOffset(bm.M(3.0f));
            x7 x7Var = new x7(this.F, aybVar);
            this.s0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.s0.setMinimumWidth(bm.M(196.0f));
            this.s0.setDrawShadow(false);
            this.s0.setBackgroundColor(-14540254);
            this.s0.setTextColor(-1);
            this.s0.setLabel(ii6.L0(2131743142));
            this.s0.setOnValueChange(new xi8(this, (byte) 1));
            this.q0.getPopupLayout().a(this.s0, j3f.o(-1, 44));
            l8 a5 = this.q0.a(-1);
            this.A0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.q0.getPopupLayout();
            syb sybVar = new syb(this.F, new wi8(this));
            this.J0 = sybVar;
            popupLayout.addView(sybVar);
            LinearLayout linearLayout = new LinearLayout(this.F);
            this.y0 = linearLayout;
            linearLayout.setOrientation(1);
            this.q0.getPopupLayout().addView(this.y0);
            c8 e = this.q0.e(22, 2131231921, ii6.L0(2131743143));
            this.t0 = e;
            e.setSelectorColor(268435455);
            w20 w20Var = new w20(this, this.F, (byte) 1);
            this.H0 = w20Var;
            try {
                w20Var.setRouteSelector(we1.c(this.F).a());
                z = true;
            } catch (Exception e2) {
                cg4.f(e2);
                z = false;
            }
            this.H0.setVisibility(4);
            if (z) {
                c8 e3 = this.q0.e(24, 2131231920, ii6.L0(2131743147));
                this.G0 = e3;
                e3.g(false);
                this.G0.setSelectorColor(268435455);
                this.G0.addView(this.H0, 0, j3f.c(-1.0f, -1));
            }
            this.q0.I(-115203550);
            this.q0.setOnMenuDismiss(new vi8(this, (byte) 9));
            t7 a6 = this.B0.a(0, 2131231757);
            this.p0 = a6;
            a6.setContentDescription(ii6.L0(2131754834));
            this.p0.setOnClickListener(new ej8(this, (byte) 4));
            this.p0.setOnMenuDismiss(new vi8(this, (byte) 10));
            this.p0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.p0.getPopupLayout().c = true;
            this.p0.getPopupLayout().setFitItems(true);
            this.K0 = new nj2(this.F, this.p0.getPopupLayout().getSwipeBack(), new wi8(this));
            c8 i2 = this.p0.i(2131232177, null, ii6.L0(2131745569), this.K0.a);
            i2.d(-328966, -328966);
            this.u0 = i2;
            i2.setOnClickListener(new ej8(this, (byte) 5));
            l8 a7 = this.p0.a(-1);
            this.v0 = a7;
            a7.setColor(-15198184);
            this.p0.e(10, 2131232275, ii6.L0(2131747438)).d(-328966, -328966);
            c8 e4 = this.p0.e(6, 2131231922, ii6.L0(2131746864));
            e4.d(-328966, -328966);
            this.w0 = e4;
            mf6 mf6Var = new mf6(false);
            this.q7 = mf6Var;
            c8 f = this.p0.f(mf6Var, ii6.L0(2131743146), 126, true, 0);
            this.p7 = f;
            f.d(-328966, -328966);
            this.p7.setItemHeight(56);
            this.p7.setSelectorColor(268435455);
            this.p7.setRightIcon(2131232370);
            this.p7.setSubtext(ii6.L0(2131743145));
            this.p7.getRightIcon().setBackground(eyb.b0(536870911, 1));
            int i3 = (ii6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.p7.getRightIcon();
            boolean z2 = ii6.a0;
            rightIcon.setLayoutParams(j3f.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.F);
            view.setBackgroundColor(536870911);
            boolean z3 = ii6.a0;
            FrameLayout.LayoutParams d = j3f.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.p7.addView(view);
            View[] viewArr = {this.p7.getTextView(), this.p7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = ii6.a0 ? bm.M(60.0f) : 0;
                    layoutParams2.rightMargin = ii6.a0 ? 0 : bm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.p7.getRightIcon().setContentDescription(ii6.L0(2131744843));
            this.p7.getRightIcon().setOnClickListener(new ej8(this, (byte) 7));
            this.p0.u(126);
            c8 e5 = this.p0.e(3, 2131232229, ii6.L0(2131744981));
            this.r0 = e5;
            e5.d(-328966, -328966);
            this.p0.e(12, 2131232180, ii6.L0(2131745570)).d(-328966, -328966);
            this.p0.e(5, 2131232234, ii6.L0(2131744976)).d(-328966, -328966);
            this.p0.e(25, 2131232392, ii6.L0(2131751663)).d(-328966, -328966);
            this.p0.e(21, 2131231884, ii6.L0(2131745903)).d(-328966, -328966);
            this.p0.e(23, 2131232343, ii6.L0(2131745852)).d(-328966, -328966);
            this.p0.e(9, 2131232375, ii6.L0(2131745093)).d(-328966, -328966);
            this.p0.e(13, 2131232392, ii6.L0(2131744962)).d(-328966, -328966);
            this.p0.e(14, 2131232276, ii6.L0(2131745176)).d(-328966, -328966);
            this.p0.e(19, 2131232418, ii6.L0(2131743514)).d(-328966, -328966);
            this.p0.e(20, 2131232418, ii6.L0(2131749025)).d(-328966, -328966);
            this.p0.e(7, 2131232118, ii6.L0(2131751557)).d(-328966, -328966);
            this.p0.e(8, 2131232097, ii6.L0(2131744399)).d(-328966, -328966);
            this.p0.I(-115203550);
            this.p0.u(19);
            this.p0.u(20);
            S1(false, true);
            this.p0.setPopupItemsSelectorColor(268435455);
            this.p0.setSubMenuDelegate(new yj8(this));
            b6 b6Var = new b6(this.F, (byte) 24);
            this.j0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.f0.addView(this.j0, j3f.e(-1, 48, 83));
            View view3 = new View(this.F);
            this.k0 = view3;
            view3.setBackgroundColor(this.d2 == 11 ? -16777216 : 2130706432);
            this.h0.addView(this.k0, j3f.a(-1.0f, this.l0 / bm.p, 87));
            this.w1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.w1[0].setShape(0);
            this.w1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.w1[1].setShape(0);
            gk5 gk5Var = new gk5(this.F, bm.M(10.0f));
            this.m1 = gk5Var;
            this.f0.addView(gk5Var, j3f.e(-1, 68, 83));
            this.m1.setDelegate(new ak8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.y3[i6] = new ImageView(this.E);
                this.y3[i6].setImageResource(2131232228);
                this.y3[i6].setContentDescription(ii6.M0(2131754713, "AccSwitchToFullscreen"));
                this.y3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.y3[i6].setBackground(eyb.c0(1090519039, 1, -1));
                this.y3[i6].setVisibility(4);
                this.y3[i6].setAlpha(1.0f);
                this.f0.addView(this.y3[i6], j3f.c(48.0f, 48));
                this.y3[i6].setOnClickListener(new ej8(this, (byte) 8));
            }
            this.R = new bk8(null, new s83(), (byte) 0);
            ql8 ql8Var = new ql8(this.f0.getContext());
            this.R1 = ql8Var;
            ql8Var.setFactory(new in3(this, (byte) 3));
            this.R1.setVisibility(4);
            H1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.X0[i7] = new ck8(this, this.f0);
                this.X0[i7].d(0, false, true);
                i7++;
            }
            pj1 pj1Var = new pj1(this, this.F, aybVar);
            this.Y0 = pj1Var;
            pj1Var.setUseSelfAlpha(true);
            this.Y0.setProgressColor(-1);
            this.Y0.setSize(bm.M(54.0f));
            this.Y0.setBackgroundResource(2131231011);
            this.Y0.setVisibility(4);
            this.Y0.setAlpha(0.0f);
            this.f0.addView(this.Y0, j3f.e(64, 64, 17));
            I();
            RadialProgressView radialProgressView = new RadialProgressView(this.E, aybVar);
            this.X7 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.X7.setBackgroundResource(2131231011);
            this.X7.setVisibility(4);
            this.f0.addView(this.X7, j3f.e(54, 54, 17));
            rc2 rc2Var = new rc2(this.E, (byte) 3);
            this.W7 = rc2Var;
            rc2Var.setBackgroundColor(2130706432);
            this.W7.b();
            this.W7.setTranslationY(bm.M(120.0f));
            ((TextView) this.W7.b).setText(ii6.M0(2131751313, "Done").toUpperCase());
            int i10 = eyb.ig;
            gzb.X((TextView) this.W7.b, i10, aybVar);
            this.f0.addView(this.W7, j3f.e(-1, 48, 83));
            ((TextView) this.W7.d).setOnClickListener(new qi8(this, (byte) 2));
            ((TextView) this.W7.b).setOnClickListener(new qi8(this, (byte) 3));
            cpc cpcVar = new cpc(false);
            this.A1 = cpcVar;
            cpcVar.n = new xl4(this, (byte) 28);
            ul8 ul8Var3 = this.f0;
            Objects.requireNonNull(ul8Var3);
            this.B1 = new b8a(new j38(ul8Var3, (byte) 23), false);
            am8 am8Var = new am8(this.E, this);
            this.V7 = am8Var;
            am8Var.setTranslationY(bm.M(120.0f));
            this.V7.setVisibility(4);
            this.V7.setBackgroundColor(2130706432);
            this.f0.addView(this.V7, j3f.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            sp0 sp0Var = new sp0(this, this.F);
            this.Q0 = sp0Var;
            this.f0.addView(sp0Var, j3f.e(-1, -2, 83));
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
            this.Q0.addView(this.m0, j3f.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.f0.getContext());
            this.n0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.n0.setSingleLine(true);
            this.n0.setMaxLines(1);
            this.n0.setEllipsize(truncateAt);
            this.n0.setTextColor(-1);
            this.n0.setGravity(3);
            this.Q0.addView(this.n0, j3f.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.f0.getContext());
            this.o0 = textView4;
            int i11 = eyb.xi;
            gzb.R(textView4, wxb.e(y0(i11), 6.0f), gzb.M(i11), gzb.e(i11), aybVar);
            TextView textView5 = this.o0;
            int i12 = eyb.Bi;
            gzb.X(textView5, i12, aybVar);
            this.o0.setEllipsize(truncateAt);
            this.o0.setGravity(17);
            this.o0.setLines(1);
            this.o0.setSingleLine(true);
            this.o0.setText(ii6.M0(2131745175, "SetAsMyPhoto"));
            this.o0.setTextSize(1, 15.0f);
            this.o0.setTypeface(bm.o());
            this.o0.setOnClickListener(new qi8(this, (byte) 7));
            this.o0.setVisibility(8);
            this.Q0.addView(this.o0, j3f.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            dk8 dk8Var = new dk8(this.E, this);
            this.Z7 = dk8Var;
            dk8Var.setDelegate(new e01(this));
            FrameLayout frameLayout = new FrameLayout(this.E);
            this.Y7 = frameLayout;
            frameLayout.setClipChildren(false);
            this.Y7.addView(this.Z7, j3f.e(-1, 54, 83));
            m2(false, false);
            this.f0.addView(this.Y7, j3f.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.F0;
            if (t7Var != null) {
                rm0 a8 = this.Z.a(t7Var);
                a8.q(s4e.i(aybVar));
                a8.s(bm.M(20.0f));
                a8.r(bm.M(7.0f));
                t7Var.setBackground(em0.e(a8, bm.M(54.0f), bm.M(54.0f)));
            }
            ?? lw3Var = new lw3(this.E, ii6.L0(2131751167));
            this.h1 = lw3Var;
            rm0 a9 = this.Z.a(lw3Var);
            a9.q(s4e.i(aybVar));
            lw3Var.setBlurredBackgroundDrawable(a9);
            t9f.a(this.h1);
            this.h1.setOnClickListener(new qi8(this, (byte) 8));
            this.f0.addView(this.h1, j3f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            fm8 fm8Var = new fm8(this.E, aybVar, this.c0);
            this.p5 = fm8Var;
            lw3 lw3Var2 = fm8Var.c;
            rm0 a10 = this.Z.a(lw3Var2);
            a10.q(s4e.i(aybVar));
            lw3Var2.setBlurredBackgroundDrawable(a10);
            t9f.a(this.p5.c);
            this.p5.setVisibility(8);
            this.p5.setAlpha(0.0f);
            this.p5.setOnClose(new pi8(this, (byte) 13));
            this.f0.addView(this.p5, j3f.e(-1, -1, 119));
            this.p5.b.setOnClickListener(new qi8(this, (byte) 10));
            this.p5.setOnGalleryImage(new vi8(this, (byte) 4));
            e7 e7Var = new e7((byte) 3, this.E, this);
            this.f1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.f1;
            hq7 hq7Var = new hq7(this.E);
            this.e1 = hq7Var;
            e7Var2.setImageDrawable(hq7Var);
            this.f1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.f1;
            rm0 a11 = this.Z.a(e7Var3);
            a11.q(s4e.i(null));
            a11.r(bm.M(4.0f));
            a11.s(bm.M(16.0f));
            e7Var3.setBackground(a11);
            t9f.a(this.f1);
            this.f0.addView(this.f1, j3f.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.f1.setOnClickListener(new qi8(this, (byte) 11));
            mg6 mg6Var = new mg6(this.f0.getContext());
            this.g1 = mg6Var;
            mg6Var.setOnClickListener(new qi8(this, (byte) 12));
            this.f0.addView(this.g1, j3f.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.f0.getContext();
            z zVar2 = this.h0;
            ul8 ul8Var4 = this.f0;
            gk8 gk8Var2 = new gk8(this, context, zVar2, ul8Var4, ul8Var4, aybVar, this.c0, new pi8(this, (byte) 18));
            this.V1 = gk8Var2;
            gk8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.V1.setOnTimerChange(new vi8(this, (byte) 5));
            this.V1.setAccount(this.U);
            this.V1.setOnHeightUpdate(new vi8(this, (byte) 6));
            this.V1.setOnAddPhotoClick(new qi8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.F;
            z zVar3 = this.h0;
            ul8 ul8Var5 = this.f0;
            hk8 hk8Var2 = new hk8(this, contextThemeWrapper, zVar3, ul8Var5, ul8Var5, aybVar, this.c0, new pi8(this, (byte) 18));
            this.W1 = hk8Var2;
            hk8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.W1.D(true, false);
            this.W1.setOnTimerChange(new vi8(this, (byte) 7));
            this.W1.setAccount(this.U);
            this.W1.setOnHeightUpdate(new vi8(this, (byte) 8));
            this.W1.setOnAddPhotoClick(new qi8(this, (byte) 14));
            ik8 ik8Var = new ik8(this, this.F);
            this.r5 = ik8Var;
            ik8Var.setVisibility(8);
            this.f0.addView(this.r5, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            jdb jdbVar2 = new jdb(this.F, aybVar);
            this.o5 = jdbVar2;
            jdbVar2.setCurrentAccount(this.U);
            ul8 ul8Var6 = this.f0;
            ul8Var6.addView(this.o5, ul8Var6.indexOfChild(this.G) - 1, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            ml8 ml8Var = new ml8(this);
            this.s5 = ml8Var;
            ml8Var.setRad(18);
            this.s5.l();
            this.o5.setStickerCutOutBtn(this.s5);
            this.s5.setOnClickListener(new qi8(this, (byte) 15));
            this.s5.setCutOutState(false);
            this.f0.addView(this.s5, j3f.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.E);
            this.t5 = linearLayout2;
            linearLayout2.setOrientation(0);
            ml8 ml8Var2 = new ml8(this);
            this.u5 = ml8Var2;
            ml8Var2.s0 = true;
            ml8Var2.setRad(18);
            this.u5.setEraseState(false);
            this.u5.setOnClickListener(new qi8(this, (byte) 16));
            this.t5.addView(this.u5, j3f.o(-2, 36));
            this.t5.addView(new Space(this.E), j3f.o(12, -1));
            ml8 ml8Var3 = new ml8(this);
            this.v5 = ml8Var3;
            ml8Var3.s0 = true;
            ml8Var3.setRad(18);
            this.v5.setRestoreState(false);
            this.v5.setOnClickListener(new qi8(this, (byte) 17));
            this.t5.addView(this.v5, j3f.o(-2, 36));
            this.f0.addView(this.t5, j3f.e(-2, 36, 17));
            ml8 ml8Var4 = new ml8(this);
            this.w5 = ml8Var4;
            ml8Var4.setUndoState(false);
            this.w5.setRad(18);
            ml8 ml8Var5 = this.w5;
            ml8Var5.s0 = true;
            ml8Var5.setOnClickListener(new qi8(this, (byte) 18));
            this.f0.addView(this.w5, j3f.e(-2, 36, 17));
            ml8 ml8Var6 = new ml8(this);
            this.x5 = ml8Var6;
            ml8Var6.setOutlineState(false);
            this.x5.setRad(18);
            ml8 ml8Var7 = this.x5;
            ml8Var7.s0 = true;
            ml8Var7.setOnClickListener(new qi8(this, (byte) 19));
            this.f0.addView(this.x5, j3f.e(-2, 36, 17));
            f2(false, false);
            k2(false, false);
            t86 t86Var = new t86((byte) 11, this.E, this);
            this.Y1 = t86Var;
            t86Var.addView(this.V1, j3f.e(-1, -1, 83));
            this.f0.addView(this.Y1, j3f.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.E);
            this.Z1 = frameLayout2;
            frameLayout2.addView(this.W1, j3f.e(-1, -1, 51));
            this.f0.addView(this.Z1, j3f.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.E);
            this.R0 = frameLayout3;
            this.f0.addView(frameLayout3, j3f.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.E);
            this.S0 = frameLayout4;
            this.f0.addView(frameLayout4, j3f.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.E);
            this.a8 = textView6;
            textView6.setSingleLine(true);
            this.a8.setVisibility(8);
            this.a8.setText(ii6.M0(2131752092, "ChooseCover"));
            this.a8.setGravity(1);
            this.a8.setTextSize(1, 14.0f);
            this.a8.setTextColor(-7566196);
            this.f0.addView(this.a8, j3f.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            yk3 yk3Var = new yk3(this, this.E, aybVar);
            this.T0 = yk3Var;
            int M = bm.M(52.0f);
            int M2 = bm.M(38.0f);
            yk3Var.L = M;
            yk3Var.M = M2;
            yk3 yk3Var2 = this.T0;
            yk3Var2.t0 = true;
            rm0 a12 = this.Z.a(yk3Var2);
            a12.q(s4e.i(aybVar));
            yk3Var2.setBlurredBackgroundDrawable(a12);
            this.f0.addView(this.T0, j3f.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.T0.setContentDescription(ii6.M0(2131745274, "Send"));
            t9f.a(this.T0);
            this.T0.setOnClickListener(new qi8(this, (byte) 20));
            this.T0.setOnLongClickListener(new yt(this, (byte) 10));
            ye5 ye5Var = new ye5(this.E);
            this.U0 = ye5Var;
            LinearLayout linearLayout3 = ye5Var.b;
            rm0 a13 = this.Z.a(linearLayout3);
            a13.q(s4e.i(aybVar));
            a13.s(bm.M(18.0f));
            a13.r(bm.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.U0.c;
            rm0 a14 = this.Z.a(linearLayout4);
            a14.q(s4e.i(aybVar));
            a14.s(bm.M(18.0f));
            a14.r(bm.M(7.0f));
            linearLayout4.setBackground(a14);
            this.U0.setVisibility(8);
            this.U0.b.setOnClickListener(new qi8(this, (byte) 21));
            this.U0.c.setOnClickListener(new qi8(this, (byte) 22));
            this.f0.addView(this.U0, j3f.e(-1, 56, 80));
            syb sybVar2 = new syb((byte) 8, this.E, this);
            this.I0 = sybVar2;
            sybVar2.setOrientation(0);
            this.I0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            syb sybVar3 = this.I0;
            rm0 a15 = this.Z.a(sybVar3);
            a15.q(s4e.i(aybVar));
            a15.r(bm.M(2.0f));
            a15.s(bm.M(22.0f));
            sybVar3.setBackground(a15);
            this.Q0.addView(this.I0, j3f.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.E);
            this.a1 = imageView;
            imageView.setScaleType(scaleType);
            this.a1.setImageResource(2131231737);
            ImageView imageView2 = this.a1;
            int M3 = bm.M(4.0f);
            int M4 = bm.M(6.0f);
            imageView2.setBackground(eyb.T(bm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.I0.addView(this.a1, j3f.o(48, 48));
            this.a1.setOnClickListener(new qi8(this, (byte) 23));
            this.a1.setContentDescription(ii6.M0(2131751657, "CropImage"));
            ImageView imageView3 = new ImageView(this.E);
            this.c1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.c1.setImageResource(2131232292);
            ImageView imageView4 = this.c1;
            int M5 = bm.M(4.0f);
            int M6 = bm.M(6.0f);
            imageView4.setBackground(eyb.T(bm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.I0.addView(this.c1, j3f.o(48, 48));
            this.c1.setOnClickListener(new qi8(this, (byte) 24));
            this.c1.setContentDescription(ii6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.E);
            this.b1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.b1.setImageResource(2131231750);
            ImageView imageView6 = this.b1;
            int M7 = bm.M(4.0f);
            int M8 = bm.M(6.0f);
            imageView6.setBackground(eyb.T(bm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.I0.addView(this.b1, j3f.o(48, 48));
            this.b1.setOnClickListener(new qi8(this, (byte) 25));
            this.b1.setContentDescription(ii6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.E);
            this.Z0 = imageView7;
            imageView7.setScaleType(scaleType);
            this.Z0.setImageResource(2131231747);
            ImageView imageView8 = this.Z0;
            int M9 = bm.M(4.0f);
            int M10 = bm.M(6.0f);
            imageView8.setBackground(eyb.T(bm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.I0.addView(this.Z0, j3f.o(48, 48));
            this.Z0.setOnClickListener(new qi8(this, (byte) 26));
            this.Z0.setContentDescription(ii6.M0(2131754805, "AccDescrPhotoEditor"));
            soc socVar = new soc(this.E);
            this.k1 = socVar;
            socVar.setTag(1);
            soc socVar2 = this.k1;
            int M11 = bm.M(4.0f);
            int M12 = bm.M(6.0f);
            socVar2.setBackground(eyb.T(bm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.f8 = E1();
            this.k1.a(Math.min(this.l8, this.m8), this.r8 && this.g8 > 1, this.r);
            this.k1.setContentDescription(ii6.M0(2131754730, "AccDescrVideoQuality"));
            this.I0.addView(this.k1, j3f.o(48, 48));
            this.k1.setOnClickListener(new fy5(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.E);
            this.d1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.d1.setImageResource(2131231764);
            ImageView imageView10 = this.d1;
            int M13 = bm.M(4.0f);
            int M14 = bm.M(6.0f);
            imageView10.setBackground(eyb.T(bm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.I0.addView(this.d1, j3f.o(48, 48));
            this.d1.setOnClickListener(new qi8(this, (byte) 27));
            this.d1.setContentDescription(ii6.M0(2131754806, "AccDescrPhotoAdjust"));
            rc2 rc2Var2 = new rc2(this.F, (byte) 3);
            this.V0 = rc2Var2;
            rc2Var2.setBackgroundColor(-872415232);
            this.V0.b();
            this.V0.setVisibility(8);
            this.f0.addView(this.V0, j3f.e(-1, 48, 83));
            ((TextView) this.V0.d).setOnClickListener(new qi8(this, (byte) 28));
            ((TextView) this.V0.b).setOnClickListener(new qi8(this, (byte) 29));
            TextView textView7 = new TextView(this.F);
            this.W0 = textView7;
            textView7.setClickable(false);
            this.W0.setVisibility(8);
            this.W0.setTextSize(1, 14.0f);
            this.W0.setTextColor(-1);
            this.W0.setGravity(17);
            this.W0.setBackgroundDrawable(eyb.b0(-12763843, 0));
            this.W0.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
            this.W0.setText(ii6.L0(2131751655).toUpperCase());
            this.W0.setTypeface(bm.o());
            this.V0.addView(this.W0, j3f.e(-2, -1, 49));
            this.W0.setOnClickListener(new ej8(this, (byte) 0));
            iz4 iz4Var = new iz4(this.f0.getContext(), this);
            this.q6 = iz4Var;
            iz4Var.v = false;
            this.r6 = true;
            iz4Var.h = this;
            wi8 wi8Var2 = new wi8(this);
            this.B4.p0(this.f0);
            ImageReceiver imageReceiver = this.B4;
            imageReceiver.l1 = (byte) 2;
            imageReceiver.K0 = true;
            imageReceiver.h1 = wi8Var2;
            this.A4.p0(this.f0);
            ImageReceiver imageReceiver2 = this.A4;
            imageReceiver2.l1 = (byte) 2;
            imageReceiver2.K0 = true;
            imageReceiver2.h1 = wi8Var2;
            this.C4.p0(this.f0);
            ImageReceiver imageReceiver3 = this.C4;
            imageReceiver3.l1 = (byte) 2;
            imageReceiver3.K0 = true;
            imageReceiver3.h1 = wi8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.f0.getContext(), 2131232718);
            this.O0 = checkBox;
            checkBox.setDrawBackground(true);
            this.O0.setHasBorder(true);
            this.O0.setSize(34);
            this.O0.setCheckOffset(bm.M(1.0f));
            this.O0.c(y0(i10), -1);
            this.O0.setVisibility(8);
            this.f0.addView(this.O0, j3f.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.O0.getLayoutParams()).topMargin += bm.m;
            }
            this.O0.setOnClickListener(new ej8(this, (byte) 1));
            CounterView counterView = new CounterView(this.E);
            this.P0 = counterView;
            this.f0.addView(counterView, j3f.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.P0.getLayoutParams()).topMargin += bm.m;
            }
            this.P0.setOnClickListener(new ej8(this, (byte) 2));
            dm8 dm8Var = new dm8(this.E);
            this.p1 = dm8Var;
            dm8Var.setVisibility(8);
            this.p1.setAlpha(0.0f);
            this.p1.setLayoutManager(new ys((byte) 11, 0, true));
            dm8 dm8Var2 = this.p1;
            t82 t82Var = new t82(this, this.E, (byte) 12);
            this.q1 = t82Var;
            dm8Var2.setAdapter(t82Var);
            this.f0.addView(this.p1, j3f.e(-1, 103, 51));
            this.p1.setOnItemClickListener(new al4(this, (byte) 20));
            UndoView undoView = new UndoView(this.F, null, false, aybVar);
            this.o1 = undoView;
            undoView.setAdditionalTranslationY(bm.M(112.0f));
            this.o1.h(-115203550, -1);
            this.f0.addView(this.o1, j3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (bm.D1()) {
                View view4 = new View(this.F);
                this.T3 = view4;
                view4.setContentDescription(ii6.M0(2131754925, "AccActionPlay"));
                this.T3.setFocusable(true);
                this.T3.setOnClickListener(new ej8(this, (byte) 3));
                this.f0.addView(this.T3, j3f.e(64, 64, 17));
            }
            gzb.R(this.o0, wxb.e(y0(i11), 6.0f), gzb.M(i11), gzb.e(i11), aybVar);
            gzb.X(this.o0, i12, aybVar);
            bk8 bk8Var = this.R;
            bk8Var.j0 = true;
            bk8Var.h0 = false;
            swb m = bk8Var.m(this.h0.getContext());
            bm.E2(m);
            this.f0.addView(m);
            this.R.Q(this.f0);
            this.R.P();
            this.a.a(false, false);
            return;
        }
        G2();
    }

    public final boolean T2() {
        hu5 hu5Var = this.p2;
        if (hu5Var != null && hu5Var.d && !hu5Var.e) {
            return true;
        }
        return false;
    }

    public final boolean U0() {
        if (this.d2 != 11) {
            int i = this.O4;
            if (i >= 0 && i < this.g7.size()) {
                yl8 yl8Var = this.d;
                if (yl8Var != null && !yl8Var.O()) {
                    return true;
                }
                Object obj = this.g7.get(this.O4);
                if (obj instanceof uu6) {
                    return ((uu6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void U1(b32 b32Var) {
        this.b2 = b32Var;
        u86 u86Var = this.c2;
        if (u86Var != null) {
            u86Var.a();
            this.c2 = null;
        }
        if (b32Var != null) {
            mnc mncVar = b32Var.S;
            mnc mncVar2 = mncVar;
            if (mncVar == null) {
                Window window = b32Var.getWindow();
                ?? obj = new Object();
                obj.c = new f3c(new WeakReference(window), (byte) 25);
                b32Var.S = obj;
                mncVar2 = obj;
            }
            this.c2 = new u86(mncVar2);
        }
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
            ml8 ml8Var = this.x5;
            if (ml8Var != null) {
                ml8Var.m(false, false);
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
                        TLRPC.TL_messages_stickerSet n0 = qy6.d0(i).n0(documentAttribute.stickerset, true);
                        if (n0 != null && n0.packs != null) {
                            for (int i3 = 0; i3 < n0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = n0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && ry3.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && ry3.g(documentAttribute.alt) != null) {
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
        ml8 ml8Var2 = this.s5;
        if (ml8Var2 != null) {
            ml8Var2.setCutOutState(false);
        }
        k2(true, false);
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
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void V1() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        yl8 yl8Var = this.d;
        if (yl8Var != null) {
            if (yl8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.O4)) {
                if (this.n && (gw1Var = this.k4) != null && (chat = gw1Var.e) != null && !bf2.N(chat) && chat.slowmode_enabled) {
                    dk.K(this.E, ii6.M0(2131744944, "Slowmode"), ii6.M0(2131744937, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.O4, l0());
            boolean w = this.d.w(this.O4);
            this.O0.b(w, true);
            if (D >= 0) {
                t82 t82Var = this.q1;
                if (w) {
                    t82Var.i(D);
                    this.p1.D0(D);
                } else {
                    t82Var.s(D);
                    if (D == 0) {
                        this.q1.g(0);
                    }
                }
            }
            O2();
        }
    }

    public final void W() {
        hn8 hn8Var = this.W8;
        if (hn8Var != null && hn8Var.f()) {
            return;
        }
        this.W8 = bf3.c().k(this.e9);
    }

    public final void W0() {
        WindowManager.LayoutParams layoutParams = this.e0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        this.h0.setFocusable(true);
        this.f0.setFocusable(true);
    }

    public final void W1() {
        float q = this.B4.q();
        float o = this.B4.o();
        if (q != 0.0f && o != 0.0f) {
            float i0 = i0(this.t4);
            float g0 = g0();
            float min = Math.min(g0 / o, i0 / q);
            float max = Math.max(i0 / ((int) (q * min)), g0 / ((int) (o * min)));
            this.Z5 = max;
            I2(max);
        }
    }

    public final void X0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        int i;
        Bitmap.CompressFormat e0 = e0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                cg4.g(th, true);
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
            cg4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void X1(CharSequence charSequence) {
        xl8 xl8Var = this.N;
        this.e4 = (String) charSequence;
        xl8Var.c(charSequence);
        t2(true, false);
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Y0(boolean):void");
    }

    public final void Y1(boolean z, boolean z2) {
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
                ofFloat.addUpdateListener(new ni8(this, (byte) 0));
                ofFloat.addListener(new wk8(this, z, (byte) 0));
                this.k3 = ofFloat;
                ofFloat.start();
            } else {
                em8 em8Var = this.i3;
                if (!z) {
                    i = 8;
                }
                em8Var.setVisibility(i);
                em8 em8Var2 = this.i3;
                if (z) {
                    f = 1.0f;
                }
                em8Var2.setAlpha(f);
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

    public final void Z0(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(android.graphics.Canvas):void");
    }

    public final boolean Z1(int i) {
        vl8 vl8Var = this.j7;
        if (vl8Var != null) {
            if (vl8Var.a(i) || this.j7.e(i)) {
                boolean z = hoa.a;
                if (ze6.e(1024)) {
                    File b = this.j7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (hoa.w0 && (this.j7.d(i) instanceof TLRPC.Document)) {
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

    public final void a1() {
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
            b32 b32Var = this.b2;
            if (b32Var != null) {
                ez ezVar = b32Var.b;
                ezVar.setScaleX(1.0f);
                ezVar.setScaleY(1.0f);
            }
        }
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
        this.o6.addListener(new ok8(this, (byte) 7));
        this.o6.start();
    }

    public final int b0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.b0(boolean):int");
    }

    public final void b1(ClickableSpan clickableSpan, TextView textView) {
        if (textView != null && (clickableSpan instanceof URLSpan)) {
            String url = ((URLSpan) clickableSpan).getURL();
            if (url.startsWith("video")) {
                if (this.G2 != null && this.S4 != null) {
                    int intValue = Utilities.z(url).intValue();
                    if (this.G2.U() == -9223372036854775807L) {
                        this.a3 = intValue / ((float) this.S4.M0());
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
                    ((LaunchActivity) this.E).u0(om3Var, false, true);
                    A(false, false);
                    return;
                }
                return;
            } else if (this.k4 != null && ((clickableSpan instanceof oic) || bm.G3(url))) {
                dk.n0(this.k4, url, true, true);
                return;
            } else {
                clickableSpan.onClick(textView);
                return;
            }
        }
        clickableSpan.onClick(textView);
    }

    public final void b2(AlertDialog$Builder alertDialog$Builder) {
        if (this.E != null) {
            try {
                de deVar = this.Q1;
                if (deVar != null) {
                    deVar.dismiss();
                    this.Q1 = null;
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            try {
                de o = alertDialog$Builder.o();
                this.Q1 = o;
                o.setCanceledOnTouchOutside(true);
                this.Q1.setOnDismissListener(new zi8(this, (byte) 0));
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (V0() && this.d != null && (i = this.O4) >= 0 && i < this.g7.size()) {
            Object obj = this.g7.get(this.O4);
            CharSequence text = d0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.w7 && !TextUtils.equals(this.x7, text) && this.d.S(this.O4) != 0 && this.d.G() > 0) {
                this.w7 = false;
            }
            qy6 d0 = qy6.d0(this.U);
            gw1 gw1Var = this.k4;
            if (gw1Var != null && ((encryptedChat = gw1Var.h) == null || bm.Y0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Y = d0.Y(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.x7 = charSequence;
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                uu6Var.a = charSequence;
                uu6Var.n = Y;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                yu6Var.I = charSequence;
                yu6Var.n = Y;
            }
            if (text.length() != 0 && !this.d.w(this.O4)) {
                V1();
            }
            yl8 yl8Var = this.d;
            if (yl8Var != null) {
                yl8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(zl8 zl8Var) {
        int i;
        if (!bm.R1() && zl8Var != null && zl8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.i0;
        if (i != 0) {
            dqa dqaVar = zl8Var.m;
            clippingImageViewArr[1] = dqaVar;
            dqaVar.setAdditionalTranslationY(zl8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void c1(zl8 zl8Var) {
        if (this.v2) {
            w1(true);
        }
        bb7 bb7Var = this.S4;
        if (bb7Var != null && !bb7Var.P) {
            xf4.H(this.U).g(this.S4.F0());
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
            Y1(false, false);
        }
        al8 al8Var = this.U1;
        if (al8Var != null) {
            al8Var.scrollTo(0, 0);
        }
        this.d2 = 0;
        this.e2 = false;
        this.f2 = false;
        this.g2 = false;
        this.i2 = false;
        wt5 wt5Var = this.i5;
        if (wt5Var != null) {
            wt5Var.a();
            this.i5 = null;
        }
        this.b2 = null;
        u86 u86Var = this.c2;
        if (u86Var != null) {
            u86Var.a();
            this.c2 = null;
        }
        fn fnVar = this.k2;
        if (fnVar != null) {
            fnVar.w(this.f0);
            this.k2 = null;
        }
        for (int i = 0; i < 3; i++) {
            ck8 ck8Var = this.X0[i];
            if (ck8Var != null) {
                ck8Var.d(-1, false, true);
            }
        }
        x1(0);
        dk8 dk8Var = this.Z7;
        if (dk8Var != null) {
            dk8Var.a();
        }
        this.o1.d(0, false);
        this.B4.g0(null);
        this.E4.a();
        this.A4.g0(null);
        this.D4.a();
        this.C4.g0(null);
        this.F4.a();
        this.f0.post(new si8(this, zl8Var, (byte) 0));
        yl8 yl8Var = this.d;
        if (yl8Var != null) {
            yl8Var.F();
        }
        gk5 gk5Var = this.m1;
        gk5Var.d.clear();
        gk5Var.e.clear();
        gk5Var.c.clear();
        yl8 yl8Var2 = this.d;
        if (yl8Var2 != null) {
            yl8Var2.C();
        }
        this.d = null;
        this.q1.f();
        this.j7 = null;
        this.r4 = false;
        this.v8 = 0.0f;
        this.w8 = 1.0f;
        if (zl8Var != null) {
            zl8Var.a.v0(true, true);
        }
        gw1 gw1Var = this.k4;
        if (gw1Var != null) {
            gw1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.N4;
        if (bitmap != null) {
            bitmap.recycle();
            this.N4 = null;
        }
    }

    public final boolean c2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if ((eVar instanceof gw1) && bf2.V(((gw1) eVar).e)) {
            e41 f = new m41(frameLayout, this.w2).f(mj7.s1(this.U).n4.q1.f(), new fj8(this, (byte) 3));
            f.w = new fj8(this, (byte) 4);
            this.t7 = f.j();
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.p63 r31, defpackage.lu6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, p63, lu6):void");
    }

    public final hd1 d0() {
        yl8 yl8Var = this.d;
        if (yl8Var != null && yl8Var.z()) {
            return this.W1;
        }
        return this.V1;
    }

    public final void d1(defpackage.bb7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.tt5 r24, defpackage.tt5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.zl8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d1(bb7, org.telegram.tgnet.TLRPC$FileLocation, tt5, tt5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, zl8):void");
    }

    public final void d2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.w2, this.E);
        String M0 = ii6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(ii6.M0(2131747473, "OK"), null);
        bb7 bb7Var = this.S4;
        if (bb7Var != null && bb7.N4(bb7Var.k) && xf4.H(this.S4.K1).U(this.b5[0])) {
            deVar.U = ii6.M0(2131746846, null);
        } else {
            deVar.U = ii6.M0(2131746860, null);
        }
        b2(alertDialog$Builder);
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

    public final void e1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.E != null && this.l2) {
            try {
                bb7 bb7Var = this.S4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (bb7Var != null) {
                    boolean N4 = bb7.N4(bb7Var.k);
                    if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                        File file2 = new File(this.S4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        xf4.H(this.U);
                        file = xf4.O(this.S4.k, false, true);
                    }
                    z2 = N4;
                } else if (this.Z4 != null) {
                    xf4.H(this.U);
                    tt5 tt5Var = this.Z4;
                    if (tt5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = tt5Var.f;
                    }
                    String o0 = o0(tt5Var);
                    if (this.y5 == 0 && !this.A5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File L = xf4.L(tL_fileLocationToBeDeprecated, o0, z, true);
                    if (L != null && L.exists()) {
                        file = L;
                    } else {
                        xf4.H(this.U);
                        tt5 tt5Var2 = this.Z4;
                        if (tt5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = tt5Var2.f;
                        }
                        file = xf4.L(tL_fileLocationToBeDeprecated2, o0(tt5Var2), false, true);
                    }
                } else {
                    vl8 vl8Var = this.j7;
                    if (vl8Var != null) {
                        file = vl8Var.b(this.O4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(xf4.A(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        bb7 bb7Var2 = this.S4;
                        if (bb7Var2 != null) {
                            intent.setType(bb7Var2.u1());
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
                    this.E.startActivityForResult(Intent.createChooser(intent, ii6.M0(2131745093, "ShareFile")), 500);
                    return;
                }
                d2();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final void e2(final hd1 hd1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        yl8 yl8Var = this.d;
        if (yl8Var != null && yl8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = bm.M(f);
        float f3 = 1.0f;
        if (hd1Var == this.W1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            hd1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            hd1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            hd1Var.setTranslationY(f4);
            float alpha = this.Q0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            hd1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (hd1Var.getTag() == null) {
                if (hd1Var.getVisibility() != 0) {
                    hd1Var.setVisibility(0);
                    hd1Var.setAlpha(this.Q0.getAlpha());
                    hd1Var.setTranslationY(f4);
                }
                hd1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        hd1 hd1Var2 = hd1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.f9;
                                float alpha2 = photoViewer.Q0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                hd1Var2.setAlpha(alpha2 * animatedFraction);
                                if (hd1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout = photoViewer.Y7;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.f9;
                                float alpha3 = photoViewer.Q0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                hd1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (hd1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout2 = photoViewer.Y7;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(f73.h).start();
            }
        } else if (hd1Var.getTag() != null) {
            hd1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    hd1 hd1Var2 = hd1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.f9;
                            float alpha2 = photoViewer.Q0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            hd1Var2.setAlpha(alpha2 * animatedFraction);
                            if (hd1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout = photoViewer.Y7;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            float alpha3 = photoViewer.Q0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            hd1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (hd1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout2 = photoViewer.Y7;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-o40.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(f73.h).withEndAction(new ed1(hd1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        hd1Var.setTag(num);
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

    public final boolean f1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f1(android.view.MotionEvent):boolean");
    }

    public final void f2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        yl8 yl8Var = this.d;
        boolean z5 = false;
        if (yl8Var != null && yl8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        gk8 gk8Var = this.V1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        e2(gk8Var, z4, z2, this.F7);
        hk8 hk8Var = this.W1;
        if (z && z3) {
            z5 = true;
        }
        e2(hk8Var, z5, z2, this.G7);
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
        lu6 lu6Var;
        if (this.o6 != null) {
            f5 = bm.U1(0.0f, this.f6, this.k6);
            f = bm.U1(this.Z5, this.d6, this.k6);
            f2 = bm.U1(this.a6, this.e6, this.k6);
            f3 = bm.U1(this.X5, this.c6, this.k6);
            f4 = bm.U1(this.W5, this.b6, this.k6);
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
        int q = this.B4.q();
        int o = this.B4.o();
        float f11 = i0;
        float f12 = q;
        float f13 = f11 / f12;
        float f14 = g0;
        float f15 = o;
        float f16 = f14 / f15;
        float min = Math.min(f13, f16);
        p63 p63Var = this.E1;
        int i = p63Var.i;
        if (i == 90 || i == 270) {
            o = q;
            q = o;
        }
        float f17 = p63Var.j;
        float f18 = p63Var.k;
        float f19 = q;
        float f20 = o;
        float f21 = f;
        float f22 = (int) ((((1.0f - f17) * 0.0f) + f17) * f19);
        float f23 = f11 / f22;
        float f24 = (int) ((((1.0f - f18) * 0.0f) + f18) * f20);
        if (f23 * f24 > f14) {
            f23 = f14 / f24;
        }
        int i2 = this.d2;
        float f25 = f23;
        rl8 rl8Var = this.W4;
        if (i2 != 1 && ((this.t4 != 1 || this.n6 == 0) && rl8Var.c != null)) {
            float f26 = f22 * f25;
            float f27 = f24 * f25;
            if (f13 * f15 > f14) {
                f13 = f16;
            }
            float z = jo4.z((f12 * f13) / f21, f26, 0.0f, f26);
            float z2 = jo4.z((f15 * f13) / f21, f27, 0.0f, f27);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.d2 == 1 || p63Var.a) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                lu6 lu6Var2 = rl8Var.c;
                if (lu6Var2 != null && lu6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                tl8 tl8Var = this.F2;
                if (tl8Var != null) {
                    tl8Var.setScaleX(this.C2.getScaleX());
                }
            }
            lu6 lu6Var3 = rl8Var.c;
            if (lu6Var3 != null) {
                f6 = lu6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f25 / min) / jo4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(p63Var.d * f7, p63Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(l4c.B(p63Var.b, f19, min, f7), l4c.B(p63Var.c, f20, min, f7));
            float f28 = p63Var.g + i;
            if (f28 > 180.0f) {
                f28 -= 360.0f;
            }
            canvas.rotate(f28);
        }
        if (!this.g7.isEmpty() && (lu6Var = rl8Var.c) != null && lu6Var.l) {
            f10 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f10 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f10 - (2.0f * f5), f10);
            canvas.skew(0.0f, jo4.y(f10, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return f0(this.t4, false);
    }

    public final void g1() {
        Activity activity;
        if (!bm.I1(this.E)) {
            if (!bm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.E) == null || !activity.isInMultiWindowMode())) {
                if (this.G2 != null) {
                    if (!this.P3) {
                        return;
                    }
                } else {
                    gl8 gl8Var = this.g0;
                    if (gl8Var == null || !gl8Var.y || !gl8Var.H) {
                        return;
                    }
                }
                p1();
                return;
            }
            cg4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void g2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g2(boolean, boolean):void");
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

    public final boolean h1(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h1(android.view.MotionEvent):boolean");
    }

    public final void h2(boolean z) {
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
            sp0 sp0Var = this.Q0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.V1.getEditTextHeight() + sp0Var.getHeight();
            if (this.s1) {
                i = bm.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sp0Var, property, 0.0f, editTextHeight + i);
            sp0 sp0Var2 = this.Q0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sp0Var2, property2, 0.0f);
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
            am8 am8Var = this.V7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(am8Var, property3, 0.0f, bm.M(166.0f));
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
        this.b8.addListener(new wk8(this, z, (byte) 3));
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

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        gl8 gl8Var;
        if (this.G2 != null || ((gl8Var = this.g0) != null && gl8Var.y)) {
            if (motionEvent.getX() >= ((i0(this.t4) / 3) << 1)) {
                z = true;
            } else {
                z = false;
            }
            long m0 = m0();
            long z0 = z0();
            if (m0 != -9223372036854775807L && z0 > 15000 && (!z || z0 - m0 > 10000)) {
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

    public final void i1() {
        final File file;
        final bb7 bb7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!j()) {
            return;
        }
        bb7 bb7Var2 = this.S4;
        File file2 = null;
        if (bb7Var2 != null) {
            if (bb7Var2.t() && !this.S4.W2()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.S4.Q3()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean N4 = bb7.N4(this.S4.k);
            if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                File file3 = new File(this.S4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                xf4.H(this.U);
                file2 = xf4.O(this.S4.k, false, true);
            }
            bb7Var = bb7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = N4;
        } else {
            file = null;
            bb7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.i7 = new a0(this, this.O4, new ArrayList(this.X6), this.d);
            ll8 ll8Var = new ll8();
            ll8Var.c = false;
            u2(false, true, ll8Var);
            bm.g3(new Runnable() {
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
                    Pair M0 = bm.M0(file4);
                    int i = photoViewer.V3;
                    photoViewer.V3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) M0.first).intValue();
                    }
                    uu6 uu6Var = new uu6(i, absolutePath, intValue, z6, 0, 0);
                    uu6Var.m(M0);
                    photoViewer.d2 = 2;
                    photoViewer.v2 = false;
                    photoViewer.d = new el8(photoViewer, photoViewer.d, bb7Var, uu6Var, z2, z3);
                    photoViewer.q1.f();
                    if (photoViewer.T6 == null) {
                        photoViewer.T6 = VelocityTracker.obtain();
                    }
                    photoViewer.I7 = (byte) 3;
                    photoViewer.A2(false, false);
                    photoViewer.t2(true, false);
                    gw1 gw1Var = photoViewer.k4;
                    if (gw1Var != null && gw1Var.a0 != null && gw1Var.U7()) {
                        photoViewer.k4.a0.V();
                    } else {
                        photoViewer.W0();
                    }
                    photoViewer.M0.setAlpha(255);
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(null, null, null, null, null, null, Collections.singletonList(uu6Var), 0, null);
                    sp0 sp0Var = photoViewer.Q0;
                    float f3 = 96.0f;
                    if (photoViewer.s1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    sp0Var.setTranslationY(bm.M(f));
                    yk3 yk3Var = photoViewer.T0;
                    if (photoViewer.s1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    yk3Var.setTranslationY(bm.M(f2));
                    photoViewer.G.setTranslationY(-e30Var.getHeight());
                    ql8 ql8Var = photoViewer.R1;
                    if (photoViewer.s1) {
                        f3 = 154.0f;
                    }
                    ql8Var.setTranslationY(bm.M(f3));
                    photoViewer.H();
                    photoViewer.q2();
                    photoViewer.I7 = (byte) 0;
                }
            }, ll8Var.a);
            return;
        }
        d2();
    }

    public final void i2() {
        long a;
        if (this.E != null) {
            gw1 gw1Var = this.k4;
            if (gw1Var != null) {
                a = gw1Var.a();
            } else {
                yl8 yl8Var = this.d;
                if (yl8Var != null) {
                    a = yl8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            dk.H(this.E, j, -1L, 0, false, new wi8(this), null, new ak(-1, -14342875, 520093695, -1, -115203550, 620756991, eyb.v0(null, eyb.Bi, false), eyb.v0(null, eyb.xi, false), eyb.v0(null, eyb.zi, false)), null);
        }
    }

    public final boolean j() {
        gw1 gw1Var = this.k4;
        if (gw1Var != null) {
            if (gw1Var.f == null) {
                TLRPC.Chat chat = gw1Var.e;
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

    public final float j0(boolean z) {
        int q;
        int o;
        int i;
        ImageReceiver imageReceiver = this.B4;
        if (z) {
            q = imageReceiver.o();
            o = this.B4.q();
        } else {
            q = imageReceiver.q();
            o = this.B4.o();
        }
        if (!this.s) {
            i = bm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.D1.getMeasuredHeight() - bm.M(64.0f);
        float min = Math.min(this.D1.getMeasuredWidth(), measuredHeight - i) - (bm.M(16.0f) << 1);
        return Math.max(min / q, min / o);
    }

    public final void j1(ArrayList arrayList, int i, u88 u88Var) {
        m1(null, null, null, null, null, arrayList, null, i, u88Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void j2(ArrayList arrayList) {
        boolean z;
        Integer num;
        vpc vpcVar;
        bb7 bb7Var;
        boolean z2;
        ul8 ul8Var = this.f0;
        this.e0.softInputMode = 48;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        gw1 gw1Var = this.k4;
        if (gw1Var != null && gw1Var.a0 != null && gw1Var.getFragmentView() != null) {
            ws1 ws1Var = this.k4.a0;
            if (ws1Var.o3) {
                ws1Var.g2();
                z2 = true;
            } else {
                z2 = false;
            }
            bm.j3(this.k4.getParentActivity(), this.c);
            this.k4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (vpcVar = this.G2) != null && vpcVar.S() > 1500 && (bb7Var = this.S4) != null && bb7.N4(bb7Var.k)) {
            num = Integer.valueOf((int) (this.G2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            bb7 bb7Var2 = (bb7) arrayList.get(0);
            String K = bf2.K(mj7.s1(this.U).M0(Long.valueOf(-bb7.B0(bb7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                e37.u(sb, mj7.s1(this.U).P2, "/", K, "/");
                sb.append(bb7Var2.f1());
                str = sb.toString();
            }
        }
        lk8 lk8Var = new lk8(this, this.E, this.k4, arrayList, str, num, ul8Var, z);
        lk8Var.r0(false);
        lk8Var.getWindow().setSoftInputMode(48);
        bm.g3(new h28(this, lk8Var, (byte) 23), 250L);
        lk8Var.show();
    }

    public final void k() {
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
        bh8 bh8Var = this.D1;
        if (bh8Var != null && (animatorSet = bh8Var.s) != null) {
            animatorSet.cancel();
            bh8Var.s = null;
            bh8Var.f = false;
        }
    }

    public final defpackage.ak2 k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():ak2");
    }

    public final void k1(TLRPC.FileLocation fileLocation, tt5 tt5Var, sl8 sl8Var) {
        m1(null, fileLocation, tt5Var, null, null, null, null, 0, sl8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(boolean z, boolean z2) {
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
        jdb jdbVar = this.o5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            jdbVar.animate().setListener(null).cancel();
            jdb jdbVar2 = this.o5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jdbVar2.setVisibility(i2);
            this.o5.setAlpha(this.Q0.getAlpha());
            this.r5.animate().setListener(null).cancel();
            ik8 ik8Var = this.r5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ik8Var.setVisibility(i3);
            ik8 ik8Var2 = this.r5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ik8Var2.setAlpha(f3);
        } else if (z) {
            if (jdbVar.getTag() == null) {
                this.o5.animate().setListener(null).cancel();
                this.r5.animate().setListener(null).cancel();
                if (this.o5.getVisibility() != 0) {
                    this.o5.setVisibility(0);
                    this.o5.animate().alpha(1.0f).start();
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                }
            }
        } else if (jdbVar.getTag() != null) {
            this.o5.animate().setListener(null).cancel();
            this.o5.animate().alpha(0.0f).setListener(new gj4(this.o5)).start();
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new gj4(this.r5)).start();
        }
        jdb jdbVar3 = this.o5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        jdbVar3.setTag(num);
        if (z && this.s5.o0 != 1 && !this.C7) {
            z3 = true;
        } else {
            z3 = false;
        }
        ml8 ml8Var = this.s5;
        if (!z2) {
            ml8Var.animate().setListener(null).cancel();
            ml8 ml8Var2 = this.s5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            ml8Var2.setVisibility(i);
            ml8 ml8Var3 = this.s5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ml8Var3.setAlpha(f2);
        } else if (z3) {
            if (ml8Var.getTag() == null) {
                this.s5.animate().setListener(null).cancel();
                if (this.s5.getVisibility() != 0) {
                    this.s5.setVisibility(0);
                }
                this.s5.animate().alpha(1.0f).start();
            }
        } else if (ml8Var.getTag() != null) {
            this.s5.animate().setListener(null).cancel();
            this.s5.animate().alpha(0.0f).setListener(new gj4(this.s5)).start();
        }
        ml8 ml8Var4 = this.s5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        ml8Var4.setTag(num2);
        if (z && this.s5.o0 == 1 && !this.C7) {
            z4 = true;
        } else {
            z4 = false;
        }
        g2(z4, z2);
        jdb jdbVar4 = this.o5;
        if (z && this.s5.o0 == 1 && this.x5.u0 && !this.u5.u0 && !this.v5.u0) {
            z5 = true;
        } else {
            z5 = false;
        }
        jdbVar4.setOutlineVisible(z5);
        if (!z || this.s5.o0 != 1 || this.u5.u0 || this.v5.u0) {
            z6 = false;
        }
        ml8 ml8Var5 = this.x5;
        if (!z2) {
            ml8Var5.animate().setListener(null).cancel();
            ml8 ml8Var6 = this.x5;
            if (z6) {
                i4 = 0;
            }
            ml8Var6.setVisibility(i4);
            ml8 ml8Var7 = this.x5;
            if (z6) {
                f4 = 1.0f;
            }
            ml8Var7.setAlpha(f4);
            ml8 ml8Var8 = this.x5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            ml8Var8.setScaleX(f);
            ml8 ml8Var9 = this.x5;
            if (!z6) {
                f5 = 0.8f;
            }
            ml8Var9.setScaleY(f5);
        } else if (z6) {
            if (ml8Var5.getTag() == null) {
                this.x5.animate().setListener(null).cancel();
                if (this.x5.getVisibility() != 0) {
                    this.x5.setVisibility(0);
                }
                dt8.u(this.x5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), f73.h, 400L);
            }
        } else if (ml8Var5.getTag() != null) {
            this.x5.animate().setListener(null).cancel();
            dt8.u(this.x5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new gj4(this.x5)), f73.h, 400L);
        }
        ml8 ml8Var10 = this.x5;
        if (!z6) {
            num3 = null;
        }
        ml8Var10.setTag(num3);
    }

    public final void l() {
        if (this.d2 == 11) {
            ml8 ml8Var = this.s5;
            if (ml8Var.o0 == 2) {
                ml8Var.setCutOutState(true);
                g2(true, true);
                this.o5.g();
                this.f0.invalidate();
            }
        }
    }

    public final defpackage.zoc l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():zoc");
    }

    public final boolean l1(bb7 bb7Var, gw1 gw1Var, long j, long j2, long j3, sl8 sl8Var) {
        return m1(bb7Var, null, null, null, null, null, null, 0, sl8Var, gw1Var, j, j2, j3, true, null, null);
    }

    public final void l2(boolean z) {
        Integer num;
        float f;
        float f2;
        gl8 gl8Var;
        Object tag = this.s3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.s3.s && ((gl8Var = this.g0) == null || !gl8Var.y || gl8Var.w.isEmpty())) {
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
        rk8 rk8Var = this.s3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        rk8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.t3 = animatorSet2;
        rk8 rk8Var2 = this.s3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rk8Var2, property, f);
        rk8 rk8Var3 = this.s3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rk8Var3, property2, f2);
        rk8 rk8Var4 = this.s3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(rk8Var4, property3, f4);
        rk8 rk8Var5 = this.s3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = bm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(rk8Var5, property4, f3));
        this.t3.setDuration(380L);
        this.t3.setInterpolator(f73.h);
        this.t3.addListener(new ok8(this, (byte) 1));
        this.t3.start();
    }

    public final void m() {
        Runnable runnable = this.I2;
        if (runnable != null) {
            bm.r(runnable);
            this.I2 = null;
        }
    }

    public final long m0() {
        gl8 gl8Var = this.g0;
        if (gl8Var != null && gl8Var.y) {
            return gl8Var.getCurrentPosition();
        }
        vpc vpcVar = this.G2;
        if (vpcVar == null) {
            return 0L;
        }
        return vpcVar.S();
    }

    public final boolean m1(bb7 bb7Var, TLRPC.FileLocation fileLocation, tt5 tt5Var, tt5 tt5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, yl8 yl8Var, gw1 gw1Var, long j, long j2, long j3, boolean z, vl8 vl8Var, Integer num) {
        TLRPC.Message message;
        yl8 yl8Var2;
        pu1 pu1Var;
        pu1 pu1Var2;
        pu1 pu1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.E != null && !photoViewer.e && ((yl8Var != null || !photoViewer.p()) && (bb7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || tt5Var != null || vl8Var != null))) {
            zl8 M = yl8Var.M(bb7Var, fileLocation, i, true, false);
            WindowManager windowManager = (WindowManager) photoViewer.E.getSystemService("window");
            if (photoViewer.R5) {
                try {
                    windowManager.removeView(photoViewer.h0);
                    photoViewer.a1();
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = photoViewer.e0;
                layoutParams.type = 99;
                layoutParams.flags = -2147286784;
                if ((gw1Var != null && gw1Var.h != null) || ((photoViewer.y5 != 0 && mj7.s1(photoViewer.U).E2(photoViewer.y5)) || ((bb7Var != null && (mj7.s1(photoViewer.U).E2(bb7.B0(bb7Var.k)) || ((message = bb7Var.k) != null && message.noforwards))) || ((bb7Var != null && bb7Var.z2()) || photoViewer.M0(vl8Var))))) {
                    photoViewer.e0.flags |= 8192;
                    bm.i2();
                } else {
                    photoViewer.e0.flags &= -8193;
                    bm.i2();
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
                photoViewer.k4 = gw1Var;
                photoViewer.s4 = num != null;
                ek8 ek8Var = photoViewer.h1;
                if (ek8Var != null) {
                    ek8Var.setImage((Bitmap) null);
                }
                photoViewer.N.c("");
                photoViewer.N.a("", false);
                wl8 wl8Var = photoViewer.O;
                if (wl8Var != null) {
                    wl8Var.b(0, 0, false);
                    photoViewer.O.d(false, false);
                }
                photoViewer.G.setTitleScrollNonFitText(false);
                q9d q9dVar = photoViewer.J7;
                if (q9dVar != null) {
                    q9dVar.a();
                    photoViewer.J7 = null;
                }
                q9d q9dVar2 = (q9d) new xv0(sv7.f(photoViewer.U), photoViewer).b;
                q9dVar2.c(sv7.n4);
                q9dVar2.b(sv7.b2);
                q9dVar2.b(sv7.a2);
                q9dVar2.b(sv7.v3);
                q9dVar2.b(sv7.Z1);
                q9dVar2.b(sv7.Y);
                q9dVar2.b(sv7.X);
                q9dVar2.b(sv7.h3);
                q9dVar2.b(sv7.v);
                q9dVar2.b(sv7.e2);
                q9dVar2.b(sv7.d2);
                q9dVar2.b(sv7.o0);
                q9dVar2.b(sv7.A1);
                photoViewer.J7 = q9dVar2;
                photoViewer.d = yl8Var;
                photoViewer.H5 = j2;
                photoViewer.D5 = j;
                photoViewer.E5 = (gw1Var == null || (pu1Var3 = gw1Var.D0) == null || !pu1Var3.O) ? null : gw1Var.F3;
                photoViewer.F5 = (gw1Var == null || (pu1Var2 = gw1Var.D0) == null || !pu1Var2.O) ? null : gw1Var.I3;
                photoViewer.G5 = (gw1Var == null || (pu1Var = gw1Var.D0) == null || !pu1Var.O) ? false : true;
                photoViewer.C5 = j3;
                photoViewer.q1.f();
                photoViewer.j7 = vl8Var;
                photoViewer.p2 = null;
                if (photoViewer.T6 == null) {
                    photoViewer.T6 = VelocityTracker.obtain();
                }
                photoViewer.e = true;
                photoViewer.f = true;
                photoViewer.A2(false, false);
                photoViewer.m2 = !z;
                if (!z) {
                    photoViewer.t2(false, false);
                } else if (photoViewer.d2 == 1) {
                    photoViewer.D();
                    photoViewer.t2(false, false);
                } else {
                    photoViewer.t2(true, false);
                }
                photoViewer.h0.setClipChildren(false);
                photoViewer.k0.setVisibility(0);
                photoViewer.e3 = 0.0f;
                photoViewer.V2 = false;
                photoViewer.U2 = false;
                if (M != null) {
                    photoViewer.r4 = true;
                    photoViewer.m4 = (byte) 1;
                    if (bb7Var != null) {
                        int i2 = bb7Var.K1;
                        fn m = M.o ? M.a.m() : null;
                        photoViewer.k2 = m;
                        if (m != null) {
                            if (bb7.N4(bb7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.u0 = false;
                                imageReceiver.x0();
                                if (MediaController.y().H(bb7Var)) {
                                    photoViewer.e3 = bb7Var.b0;
                                }
                                photoViewer.V2 = photoViewer.S2 == null && !xf4.H(i2).V(bb7Var.F0(), true) && (photoViewer.k2.s() || !xf4.H(i2).V(bb7Var.F0(), false));
                                photoViewer.k2 = null;
                            } else if (bb7Var.m2().size() > 1) {
                                photoViewer.k2 = null;
                            }
                        }
                    } else if (vl8Var != null) {
                        fn m2 = M.o ? M.a.m() : null;
                        photoViewer.k2 = m2;
                        if (m2 != null && vl8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.u0 = false;
                            imageReceiver2.x0();
                            TLObject d = vl8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.V2 = photoViewer.S2 == null && document != null && !xf4.H(photoViewer.U).V(document, true) && (photoViewer.k2.s() || !xf4.H(photoViewer.U).V(document, false));
                            photoViewer.k2 = null;
                        }
                    }
                    photoViewer.d1(bb7Var, fileLocation, tt5Var, tt5Var2, arrayList, arrayList2, list, i, M);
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
                    fn m3 = imageReceiver3.m();
                    int i4 = m3 != null ? m3.d[2] : 0;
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
                    photoViewer.F0();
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
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new v(this, c0, layoutParams2, f, M, f2, yl8Var, list, num));
                } else {
                    if (list != null && photoViewer.d2 != 3 && ((yl8Var2 = photoViewer.d) == null || !yl8Var2.P())) {
                        photoViewer.W0();
                    }
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(bb7Var, fileLocation, tt5Var, tt5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.F0();
                    photoViewer.I1();
                    gw1 gw1Var2 = photoViewer.k4;
                    if (gw1Var2 != null) {
                        gw1Var2.h6();
                        UndoView undoView = gw1Var2.N3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.k4.getFragmentView().invalidate();
                    }
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, yl8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.E.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(ii6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return false;
    }

    public final void m2(boolean z, boolean z2) {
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
                dk8 dk8Var = this.Z7;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dk8Var, View.TRANSLATION_Y, dk8Var.getTranslationY(), 0.0f);
                this.H7 = ofFloat;
                ofFloat.setDuration(220L);
                this.H7.setInterpolator(f73.f);
                this.H7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.H7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.H7.cancel();
            }
            dk8 dk8Var2 = this.Z7;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(dk8Var2, View.TRANSLATION_Y, dk8Var2.getTranslationY(), bm.M(58.0f));
            this.H7 = ofFloat2;
            ofFloat2.addListener(new gj4(this.Y7));
            this.H7.setDuration(220L);
            this.H7.setInterpolator(f73.f);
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

    public final void n() {
        TextureView textureView;
        if (this.c8 != -1 && (textureView = this.C2) != null) {
            this.c8 = -1L;
            this.A2.animate().alpha(1.0f).setInterpolator(f73.j).setDuration(85L).setListener(new a98(this, textureView.getBitmap(), (byte) 1)).start();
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
                jArr[0] = ((l7a) arrayList.get(i)).b.size;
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
            return ((tt5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.X6;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        bb7 bb7Var = (bb7) arrayList5.get(i);
        TLRPC.Message message = bb7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize x = xf4.x(bb7Var.p0, bm.a1(false), false, null, false);
            if (x != null) {
                if (jArr != null) {
                    long j = x.size;
                    jArr[0] = j;
                    if (j == 0) {
                        jArr[0] = -1;
                    }
                }
                return x;
            } else if (jArr != null) {
                jArr[0] = -1;
            }
        } else {
            TLRPC.MessageMedia messageMedia = bb7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j2 = x2.size;
                        jArr[0] = j2;
                        if (j2 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x2;
                }
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x3 = xf4.x(photo.sizes, bm.a1(false), false, null, true);
                    if (x3 != null) {
                        if (jArr != null) {
                            long j3 = x3.size;
                            jArr[0] = j3;
                            if (j3 == 0) {
                                jArr[0] = -1;
                            }
                        }
                        return x3;
                    } else if (jArr != null) {
                        jArr[0] = -1;
                    }
                }
            } else if (((bb7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) && bb7.o1(bb7Var.k).photo != null) || ((bb7.o1(bb7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && bb7.o1(bb7Var.k).webpage != null)) {
                TLRPC.PhotoSize x4 = xf4.x(bb7Var.p0, bm.a1(true), false, null, true);
                if (x4 != null) {
                    if (jArr != null) {
                        long j4 = x4.size;
                        jArr[0] = j4;
                        if (j4 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x4;
                } else if (jArr != null) {
                    jArr[0] = -1;
                }
            } else if (bb7.o1(bb7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) bb7.o1(bb7Var.k)).photo;
            } else {
                if (bb7Var.F0() != null && bb7.Y2(bb7Var.F0())) {
                    TLRPC.PhotoSize x5 = xf4.x(bb7Var.F0().thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j5 = x5.size;
                        jArr[0] = j5;
                        if (j5 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return x5;
                }
            }
        }
        return null;
    }

    public final boolean n1(ArrayList arrayList, int i, long j, long j2, long j3, yl8 yl8Var) {
        return m1((bb7) arrayList.get(i), null, null, null, arrayList, null, null, i, yl8Var, null, j, j2, j3, true, null, null);
    }

    public final void n2() {
        vpc vpcVar;
        if (this.s1 && (vpcVar = this.G2) != null && !vpcVar.c0() && !T0()) {
            if (!this.r || this.d2 == 1) {
                this.G2.A0(0.0f);
            }
            this.H2 = false;
            B2();
        }
    }

    public final void o() {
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
            R1(t7Var, this.g2, false);
        }
        boolean z = this.f2;
        if (z && this.J == null) {
            rm0 c = this.Z.c(this.H, null, false);
            c.q(s4e.i(this.w2));
            c.s(bm.M(20.0f));
            c.r(bm.M(7.0f));
            int M = bm.M(54.0f);
            int M2 = bm.M(54.0f);
            Matrix matrix = em0.a;
            this.J = new dm0(M, M2, c);
        }
        ImageView imageView = this.H;
        if (z) {
            t9f.a(imageView);
            this.H.setBackground(this.J);
            return;
        }
        imageView.setStateListAnimator(null);
        this.H.setBackground(this.I);
    }

    public final void o1(List list, int i, int i2, boolean z, yl8 yl8Var, gw1 gw1Var) {
        boolean z2;
        jo joVar;
        int i3 = i2;
        this.i2 = z;
        yk3 yk3Var = this.T0;
        int i4 = 0;
        if (yk3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yk3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.T0.setResourceId(2131232720);
                    layoutParams.bottomMargin = bm.M(1.0f);
                } else {
                    this.T0.setResourceId(2131231201);
                    this.T0.setPadding(0, bm.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = bm.M(1.0f);
                }
            } else {
                this.T0.setResourceId(2131232720);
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
            ml8 ml8Var = this.x5;
            if (ml8Var != null) {
                ml8Var.m(false, false);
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
            this.d = yl8Var;
            this.H5 = 0L;
            this.D5 = 0L;
            this.q1.f();
            this.j7 = null;
            if (this.T6 == null) {
                this.T6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            A2(false, false);
            this.m2 = false;
            D();
            t2(false, false);
            this.e3 = 0.0f;
            this.V2 = false;
            this.U2 = false;
            W0();
            backgroundDrawable.setAlpha(255);
            this.f0.setAlpha(1.0f);
            d1(null, null, null, null, null, null, list, i, null);
            F0();
            I1();
        } else if (z3 && this.d2 != i3 && i3 == 11) {
            this.d2 = i3;
            this.v2 = false;
            this.N.c("");
            this.N.a("", false);
            this.d = yl8Var;
            this.H5 = 0L;
            this.D5 = 0L;
            this.q1.f();
            this.j7 = null;
            if (this.T6 == null) {
                this.T6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            A2(false, false);
            this.e3 = 0.0f;
            this.V2 = false;
            this.U2 = false;
            W0();
            backgroundDrawable.setAlpha(255);
            this.f0.setAlpha(1.0f);
            d1(null, null, null, null, null, null, list, i, null);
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
            xl8 xl8Var = this.N;
            if (xl8Var != null && (joVar = xl8Var.d) != null) {
                if (this.f2) {
                    i4 = 8;
                }
                joVar.setVisibility(i4);
            }
            m1(null, null, null, null, null, null, list, i, yl8Var, gw1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void o2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.o2(int):void");
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        if (!this.N6 && this.O0.getVisibility() != 0) {
            boolean[] zArr = this.x1;
            if (!zArr[0] && !zArr[1]) {
                float x = motionEvent.getX();
                int min = Math.min(135, this.f0.getMeasuredWidth() / 8);
                if (x < min) {
                    if (this.A4.D()) {
                        zArr[0] = true;
                        this.f0.invalidate();
                        return false;
                    }
                } else if (x > this.f0.getMeasuredWidth() - min && this.C4.D()) {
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

    public final boolean p() {
        if (this.m4 != 0) {
            H0();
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

    public final String p0(int i) {
        TLRPC.WebDocument webDocument;
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    l7a l7aVar = (l7a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(l7aVar.b.dc_id);
                    sb.append("_");
                    return e37.p(sb, l7aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.Z6;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.X6;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.g7.isEmpty()) {
                        if (i < this.g7.size()) {
                            Object obj = this.g7.get(i);
                            if (obj instanceof yu6) {
                                yu6 yu6Var = (yu6) obj;
                                TLRPC.PhotoSize photoSize = yu6Var.L;
                                if (photoSize != null) {
                                    return xf4.s(null, photoSize);
                                }
                                TLRPC.Document document = yu6Var.J;
                                if (document != null) {
                                    return xf4.s(null, document);
                                }
                                return Utilities.a(yu6Var.C) + "." + st5.x(yu6Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return xf4.s(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return xf4.s(null, xf4.x(photo.sizes, bm.a1(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(st5.x(webDocument2.url, xf4.I(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        vl8 vl8Var = this.j7;
                        if (vl8Var != null) {
                            return vl8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        tt5 tt5Var = (tt5) arrayList2.get(i);
                        tt5 tt5Var2 = (tt5) this.a7.get(i);
                        if (tt5Var != null) {
                            if (tt5Var2 != null && tt5Var2 != tt5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(tt5Var2.f.volume_id);
                                sb3.append("_");
                                return qs9.k(sb3, tt5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(tt5Var.f.volume_id);
                            sb4.append("_");
                            return qs9.k(sb4, tt5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((bb7) arrayList3.get(i)).k;
                    Pattern pattern = xf4.J;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (x3 = xf4.x(arrayList4, bm.a1(false), false, null, false)) != null) {
                                    return xf4.s(null, x3);
                                }
                                return "";
                            }
                            return "";
                        } else if (bb7.o1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return xf4.s(null, bb7.o1(message).document);
                        } else {
                            if (bb7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = bb7.o1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (x2 = xf4.x(arrayList5, bm.a1(true), false, null, true)) != null) {
                                    return xf4.s(null, x2);
                                }
                                return "";
                            } else if (bb7.o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (bb7.o1(message).webpage.document != null) {
                                    return xf4.s(null, bb7.o1(message).webpage.document);
                                }
                                if (bb7.o1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = bb7.o1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (x = xf4.x(arrayList6, bm.a1(false), false, null, false)) != null) {
                                        return xf4.s(null, x);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((bb7.o1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) bb7.o1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + st5.x(webDocument.url, xf4.I(webDocument.mime_type));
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

    public final void p1() {
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            vpcVar.f0();
            return;
        }
        gl8 gl8Var = this.g0;
        if (gl8Var != null) {
            gl8Var.e();
        }
    }

    public final void p2(int i, boolean z) {
        if (this.S4 != null) {
            w1(false);
            xf4.H(this.U).g(this.S4.F0());
        } else if (this.h5 != null) {
            TLObject d = this.j7.d(this.O4);
            if (d instanceof TLRPC.Document) {
                w1(false);
                xf4.H(this.U).g((TLRPC.Document) d);
            }
        }
        gk5 gk5Var = this.m1;
        if (gk5Var != null) {
            gk5Var.setAnimateBackground(true);
        }
        this.Y2 = false;
        L1(z, true, false, this.O4 + i);
        if (a2(this.S4) || Z1(this.O4)) {
            this.Y2 = true;
            Y0(true);
            v(0, true);
        }
        s();
        try {
            gp.b(0);
            if (vj2.s().x()) {
                vj2.s().M(k0());
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void q(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            in8 in8Var = this.w3;
            if (in8Var != null) {
                in8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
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
            vk8 vk8Var = this.z2;
            if (vk8Var != null) {
                int[] iArr = this.A3;
                vk8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.f0.getTranslationY());
                ImageView imageView2 = this.x3;
                Rect rect = this.t2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.z2.getX());
                }
                tl8 tl8Var = this.F2;
                if (tl8Var != null) {
                    tl8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ni8(this, (byte) 5));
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
                tl8 tl8Var2 = this.F2;
                if (tl8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(tl8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property4, y));
                }
                u0(false);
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
                animatorSet.addListener(new nk8(this, view, (byte) 1));
                animatorSet.start();
                ll8 ll8Var = new ll8();
                ll8Var.c = false;
                ll8Var.d = false;
                ll8Var.a = (short) 250;
                ll8Var.b = decelerateInterpolator;
                u2(true, true, ll8Var);
                this.G3 = (byte) 0;
            }
        }
    }

    public final tt5 q0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((l7a) arrayList.get(i)).b.size;
                    }
                    l7a l7aVar = (l7a) arrayList.get(i);
                    if (l7aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = l7aVar;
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
                        return (tt5) this.a7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.X6;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        bb7 bb7Var = (bb7) arrayList4.get(i);
                        TLRPC.Message message = bb7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize x = xf4.x(bb7Var.p0, bm.a1(false), false, null, false);
                                if (x != null) {
                                    if (jArr != null) {
                                        long j = x.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tt5.f(x, bb7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = bb7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return tt5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x2 = xf4.x(photo.sizes, bm.a1(false), false, null, true);
                                    if (x2 != null) {
                                        if (jArr != null) {
                                            long j2 = x2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tt5.f(x2, bb7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((bb7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) && bb7.o1(bb7Var.k).photo != null) || ((bb7.o1(bb7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && bb7.o1(bb7Var.k).webpage != null)) {
                                if (bb7.v3(bb7Var.k)) {
                                    return tt5.b(bb7Var.F0());
                                }
                                TLRPC.PhotoSize x3 = xf4.x(bb7Var.p0, bm.a1(true), false, null, true);
                                if (x3 != null) {
                                    if (jArr != null) {
                                        long j3 = x3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tt5.f(x3, bb7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (bb7.o1(bb7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return tt5.p(n8d.c(((TLRPC.TL_messageMediaInvoice) bb7.o1(bb7Var.k)).webPhoto));
                            } else {
                                if (bb7Var.F0() != null) {
                                    TLRPC.Document F0 = bb7Var.F0();
                                    if (this.B5 == 5) {
                                        return tt5.b(F0);
                                    }
                                    if (bb7.Y2(bb7Var.F0())) {
                                        TLRPC.PhotoSize x4 = xf4.x(F0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = x4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tt5.c(x4, F0);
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

    public final void q1(boolean z) {
        eb9 y;
        rl8 rl8Var = this.W4;
        ArrayList arrayList = rl8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xoc xocVar = (xoc) rl8Var.e.get(i);
                if (xocVar.a == 0 && (xocVar.b & 1) != 0) {
                    View view = xocVar.I;
                    if ((view instanceof mf0) && (y = ((mf0) view).getImageReceiver().y()) != null) {
                        if (z) {
                            y.start();
                        } else {
                            y.stop();
                        }
                    }
                }
            }
        }
    }

    public final void q2() {
        float f;
        boolean z;
        int i;
        zk8 zk8Var;
        int i2;
        zk8 zk8Var2;
        this.p6 = null;
        this.Q0.setVisibility(8);
        this.T0.setVisibility(8);
        this.o0.setVisibility(8);
        this.f1.setVisibility(8);
        this.g1.setVisibility(8);
        this.h1.setVisibility(8);
        bh8 bh8Var = this.D1;
        if (bh8Var != null) {
            bh8Var.setVisibility(4);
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
            D2();
        }
        f2(false, true);
        k2(false, true);
        Bitmap n = this.B4.n();
        float f2 = this.Z5;
        if (this.d2 == 11) {
            this.h6 = this.X5;
            this.g6 = this.W5;
            this.i6 = f2;
            this.j6 = this.a6;
            this.e6 = 0.0f;
        }
        rl8 rl8Var = this.W4;
        if (n != null) {
            int q = this.B4.q();
            int o = this.B4.o();
            if (this.d2 == 1) {
                float M = bm.M(12.0f);
                this.c6 = M;
                f = 0.0f;
                if (this.M1 != null) {
                    this.c6 = (zk8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.E1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = q;
                    q = o;
                    float f3 = q;
                    float f4 = i2;
                    this.d6 = z1(false) * (Math.min(i0(3) / f3, f0(3, false) / f4) / Math.min(i0(this.t4) / f3, g0() / f4));
                    Rect rect = this.t2;
                    this.b6 = (rect.left / 2) - (rect.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i2 = o;
                float f32 = q;
                float f42 = i2;
                this.d6 = z1(false) * (Math.min(i0(3) / f32, f0(3, false) / f42) / Math.min(i0(this.t4) / f32, g0() / f42));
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
                    float additionalTop = (zk8Var.getAdditionalTop() / 2.0f) + f5;
                    this.c6 = additionalTop;
                    this.c6 = additionalTop - (this.M1.getAdditionalBottom() / 2.0f);
                }
                lu6 lu6Var = rl8Var.c;
                if (lu6Var != null) {
                    int i6 = lu6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        o = q;
                        q = o;
                    }
                    q = (int) (q * lu6Var.e);
                    i2 = (int) (o * lu6Var.f);
                    float f322 = q;
                    float f422 = i2;
                    this.d6 = z1(false) * (Math.min(i0(3) / f322, f0(3, false) / f422) / Math.min(i0(this.t4) / f322, g0() / f422));
                    Rect rect22 = this.t2;
                    this.b6 = (rect22.left / 2) - (rect22.right / 2);
                    this.m6 = System.currentTimeMillis();
                    this.Q6 = true;
                }
                i2 = o;
                float f3222 = q;
                float f4222 = i2;
                this.d6 = z1(false) * (Math.min(i0(3) / f3222, f0(3, false) / f4222) / Math.min(i0(this.t4) / f3222, g0() / f4222));
                Rect rect222 = this.t2;
                this.b6 = (rect222.left / 2) - (rect222.right / 2);
                this.m6 = System.currentTimeMillis();
                this.Q6 = true;
            }
        } else {
            f = 0.0f;
        }
        zk8 zk8Var3 = this.M1;
        if (zk8Var3 != null) {
            if (this.d2 == 11 && (rl8Var == null || rl8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            zk8Var3.setDrawShadow(z);
        }
        this.h0.setClipChildren(true);
        this.k0.setVisibility(4);
        this.o6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(bm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-bm.M(12.0f), f);
        ofFloat.addUpdateListener(new ni8(this, (byte) 7));
        ofFloat2.addUpdateListener(new ni8(this, (byte) 8));
        this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.M1.i0(true);
        this.o6.setDuration(200L);
        this.o6.addListener(new ok8(this, (byte) 3));
        this.o6.start();
    }

    public final void r() {
        zl8 zl8Var = this.c5;
        if (zl8Var != null) {
            zl8Var.a.v0(true, true);
        }
        yl8 yl8Var = this.d;
        zl8 zl8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (yl8Var != null) {
            bb7 bb7Var = this.S4;
            tt5 tt5Var = this.Y4;
            if (tt5Var != null) {
                tL_fileLocationToBeDeprecated = tt5Var.f;
            }
            zl8Var2 = yl8Var.M(bb7Var, tL_fileLocationToBeDeprecated, this.O4, false, false);
        }
        this.c5 = zl8Var2;
        if (zl8Var2 != null && !zl8Var2.s) {
            zl8Var2.a.v0(false, true);
        }
    }

    public final void r1() {
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            vpcVar.g0();
            return;
        }
        gl8 gl8Var = this.g0;
        if (gl8Var != null) {
            gl8Var.f();
        }
    }

    public final void r2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.r2():void");
    }

    public final void s() {
        bb7 bb7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        bb7 bb7Var2;
        ArrayList arrayList = this.X6;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.y3;
        if (!isEmpty && ((bb7Var = this.S4) == null || !bb7Var.s4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.O4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    bb7 bb7Var3 = (bb7) arrayList.get(i4);
                    if (!bb7.N4(bb7Var3.k) && !bb7Var3.g5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (bb7Var3.g5() && (bb7Var2 = this.S4) != null && bb7Var2.f1() == bb7Var3.f1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = bb7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.C2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = bb7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.C2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document F0 = bb7Var3.F0();
                        if (F0 != null) {
                            int size = F0.attributes.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    break;
                                }
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i5);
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

    public final int s0() {
        return this.t2.left;
    }

    public final void s2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        o67 e;
        float f;
        int i;
        o67 e2;
        o67 e3;
        boolean z;
        if (!V0()) {
            return;
        }
        this.V8 = true;
        vpc vpcVar = this.G2;
        if (vpcVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            vpcVar.s0(z);
        }
        if (this.G2 != null && gp.w() && ((atomicInteger = gp.b) == null || atomicInteger.get() <= 0)) {
            vi9 e4 = gp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.G2.S() - a) > 1000) {
                this.G2.o0(a);
            }
            vi9 e5 = gp.e();
            if (e5 == null) {
                m = false;
            } else if (!gp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            vpc vpcVar2 = this.G2;
            if (m) {
                vpcVar2.g0();
            } else {
                vpcVar2.f0();
            }
            if (this.F != null) {
                float g = gp.g();
                vi9 e6 = gp.e();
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
                    vi9 e7 = gp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            vi9 e8 = gp.e();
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

    public void setAnimationValue(float f) {
        this.k6 = f;
        this.f0.invalidate();
        H0();
    }

    public final void t(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.t(boolean):void");
    }

    public final TLRPC.Document t0() {
        int i;
        if (this.W5 == 0.0f && this.X5 == 0.0f && (i = this.O4) >= 0 && i < this.g7.size()) {
            Object obj = this.g7.get(this.O4);
            if (obj instanceof mu6) {
                mu6 mu6Var = (mu6) obj;
                if (!mu6Var.v && !mu6Var.w && !mu6Var.u) {
                    return this.B7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void t1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.wu6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.t1(java.util.ArrayList, android.net.Uri, boolean, boolean, wu6, boolean, long):void");
    }

    public final void t2(boolean z, boolean z2) {
        u2(z, z2, ll8.e);
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.U0.setTranslationY(bm.M(36.0f) * f3);
            this.U0.setAlpha(f);
            ye5 ye5Var = this.U0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ye5Var.setVisibility(i2);
            if (this.g2) {
                sp0 sp0Var = this.Q0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                sp0Var.setVisibility(i3);
                this.Q0.setAlpha(f3);
                this.Q0.setTranslationY(bm.M(36.0f) * f);
                yk3 yk3Var = this.T0;
                if (i5 < 0) {
                    i4 = 0;
                }
                yk3Var.setVisibility(i4);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(bm.M(36.0f) * f);
            }
        }
    }

    public final bf9 u0(boolean z) {
        hn8 hn8Var;
        up4 up4Var;
        RectF rectF = new RectF();
        if (!z && (hn8Var = this.W8) != null && (up4Var = hn8Var.e) != null) {
            up4Var.g(rectF);
        } else {
            yj8 yj8Var = this.e9;
            up4.k(rectF, yj8Var.U0(), yj8Var.R1());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void u1() {
        jdb jdbVar = this.o5;
        if (jdbVar != null && this.d2 == 11) {
            if (this.C7) {
                jdbVar.c();
            } else {
                jdbVar.m(this.B4.n(), this.B4.V, i0(this.t4), g0(), new vi8(this, (byte) 0));
            }
        }
    }

    public final void u2(boolean r17, boolean r18, defpackage.ll8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u2(boolean, boolean, ll8):void");
    }

    public final void v(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        qe8 qe8Var;
        final File file;
        final qe8 qe8Var2;
        final boolean z6;
        final File file2;
        boolean z7;
        boolean z8;
        File L;
        File L2;
        File file3;
        boolean z9;
        File file4;
        qe8 qe8Var3;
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
            if (this.S4 != null) {
                if (i2 >= 0 && i2 < this.X6.size()) {
                    ?? r4 = (bb7) this.X6.get(i2);
                    z3 = a2(r4);
                    if (this.B5 == 1 && !r4.x()) {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                    if (!TextUtils.isEmpty(r4.k.attachPath)) {
                        file4 = new File(r4.k.attachPath);
                    } else {
                        file4 = null;
                    }
                    if ((bb7.o1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && bb7.o1(r4.k).webpage != null && bb7.o1(r4.k).webpage.document == null) {
                        qe8Var3 = new qe8(this, n0(i2, null), (byte) 4);
                    } else {
                        qe8Var3 = new qe8(this, r4.k, (byte) 5);
                    }
                    if (bb7.N4(r4.k)) {
                        if ((hoa.w0 && r4.B() && !si3.B(bb7.B0(r4.k))) || r4.F2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        qe8 qe8Var4 = qe8Var3;
                        z5 = false;
                        file2 = file4;
                        qe8Var2 = qe8Var4;
                        z4 = z10;
                        qe8Var = r4;
                        file = null;
                        z6 = true;
                    } else {
                        z4 = false;
                        qe8Var = r4;
                        file = null;
                        z6 = false;
                        file2 = file4;
                        qe8Var2 = qe8Var3;
                        z5 = false;
                    }
                } else {
                    this.X0[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.X4 != null) {
                    if (i2 >= 0 && i2 < this.g7.size()) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.g7.get(i2);
                        if (!botInlineResult.type.equals("video") && !bb7.M4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file3 = new File(xf4.A(3), this.b5[i]);
                            } else if (botInlineResult.photo != null) {
                                file3 = new File(xf4.A(0), this.b5[i]);
                            } else {
                                z9 = false;
                                file3 = null;
                            }
                            z9 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                xf4.H(this.U);
                                file3 = xf4.K(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file3 = new File(xf4.A(4), Utilities.a(botInlineResult.content.url) + "." + st5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file3 = null;
                            }
                            z9 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        file2 = file3;
                        qe8Var = null;
                        z6 = z9;
                        file = new File(xf4.A(4), this.b5[i]);
                    } else {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.Y4 != null) {
                        if (i2 >= 0 && i2 < this.a7.size()) {
                            tt5 tt5Var = (tt5) this.a7.get(i2);
                            if (tt5Var != null) {
                                xf4.H(this.U);
                                L = xf4.L(tt5Var.f, o0(tt5Var), false, true);
                                xf4.H(this.U);
                                L2 = xf4.L(tt5Var.f, o0(tt5Var), true, true);
                            } else {
                                L2 = null;
                                L = null;
                            }
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.a5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            l7a l7aVar = (l7a) this.d7.get(i2);
                            xf4.H(this.U);
                            L = xf4.L(l7aVar, null, true, true);
                            xf4.H(this.U);
                            L2 = xf4.L(l7aVar, null, false, true);
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.d5 != null) {
                        File file5 = new File(xf4.A(3), this.b5[i]);
                        file = new File(xf4.A(4), this.b5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        qe8Var2 = null;
                        file2 = file5;
                        z6 = false;
                        qe8Var = qe8Var2;
                    } else {
                        vl8 vl8Var = this.j7;
                        if (vl8Var != null) {
                            File b = vl8Var.b(i2);
                            if (!this.j7.a(i2) && !this.j7.e(i2)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7 && hoa.w0 && (this.j7.d(i2) instanceof TLRPC.Document)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z5 = false;
                            file2 = b;
                            z4 = z8;
                            file = null;
                            z3 = Z1(i2);
                            z6 = z7;
                            qe8Var = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            qe8Var = null;
                            file = null;
                            qe8Var2 = null;
                            z6 = false;
                            file2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    qe8Var2 = null;
                    z6 = false;
                    file2 = L;
                    file = L2;
                    qe8Var = qe8Var2;
                }
                qe8Var2 = qe8Var;
            }
            if ((i != 0 || !this.k5) && z3) {
                z5 = true;
            }
            final ?? r7 = qe8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    bb7 bb7Var;
                    gw1 gw1Var;
                    TLRPC.Document F0;
                    Drawable[] drawableArr = PhotoViewer.f9;
                    boolean z12 = z11;
                    final File file6 = file2;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    qe8 qe8Var5 = qe8Var2;
                    File file8 = null;
                    if (file7 == null && qe8Var5 != null) {
                        file7 = qe8Var5.d();
                    } else if (qe8Var5 != null) {
                        file8 = qe8Var5.d();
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
                    if (!z13 && i4 != 0 && (bb7Var = r7) != null && z14 && lt3.q(photoViewer.U).b(bb7Var.k) != 0 && (((gw1Var = photoViewer.k4) == null || gw1Var.h == null) && !bb7.V5(bb7Var.k) && (F0 = bb7Var.F0()) != null)) {
                        xf4.H(photoViewer.U).Z(F0, bb7Var, 0, 10);
                    }
                    final boolean z15 = z6;
                    final boolean z16 = z5;
                    final boolean z17 = z;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.f9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.b5;
                            ck8[] ck8VarArr = photoViewer2.X0;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!xf4.H(photoViewer2.U).U(strArr[i5])) {
                                        ck8VarArr[i5].d(2, false, true);
                                    } else {
                                        ck8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    ck8VarArr[i5].d(0, z20, true);
                                }
                                Float s = st5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                ck8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.P3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.X2))) {
                                        ck8VarArr[i5].d(3, z20, true);
                                    } else {
                                        ck8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.p0.y()) {
                                    if (!z18) {
                                        boolean U = xf4.H(photoViewer2.U).U(strArr[i5]);
                                        t7 t7Var = photoViewer2.p0;
                                        if (!U) {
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
                                if (photoViewer2.s4 || (photoViewer2.g7.isEmpty() && (strArr[0] == null || ck8VarArr[0].h == 0))) {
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
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (uu6Var.b && (!uu6Var.d() || (!uu6Var.i() && this.d2 != 11))) {
                    this.X0[i].d(3, z, true);
                    return;
                }
            }
        }
        this.X0[i].d(-1, z, true);
    }

    public final RenderNode v0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.R8 == null) {
            renderNode = null;
        } else {
            renderNode = this.S8;
            if (renderNode == null) {
                iw1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = tt3.a(bm.M(40.0f), 6.0f);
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
        vob vobVar = this.T8;
        vobVar.a = 0L;
        vobVar.b = false;
        for (float f : colorMatrix.getArray()) {
            vobVar.c(f);
        }
        vobVar.a(0L);
        if (vobVar.b) {
            j = -1;
        } else {
            j = vobVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.U8.f(j);
        if (renderNode2 == null) {
            iw1.l();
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

    public final void v1(String str, long j, boolean z, float f, float f2, int i, long j2) {
        boolean z2;
        int parseInt;
        if (this.E8 != null) {
            Utilities.e.a(this.E8);
            this.E8 = null;
        }
        dk8 dk8Var = this.Z7;
        dk8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        dk8Var.E = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dk8Var.x = z2;
        dk8Var.d = f;
        dk8Var.e = f2;
        float f3 = dk8Var.s;
        if (f3 < f) {
            dk8Var.s = f;
        } else if (f3 > f2) {
            dk8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                dk8Var.y = open;
                dk8Var.E.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = dk8Var.E.extractMetadata(9);
            if (extractMetadata != null) {
                dk8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = dk8Var.E.extractMetadata(18);
            if (extractMetadata2 != null) {
                dk8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = dk8Var.E.extractMetadata(19);
            if (extractMetadata3 != null) {
                dk8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = dk8Var.E.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = dk8Var.b;
                dk8Var.b = dk8Var.c;
                dk8Var.c = i3;
            }
            if (dk8Var.x) {
                dk8Var.f = (float) ((j2 / 1000.0d) / dk8Var.a);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        dk8Var.invalidate();
        this.F8 = null;
        if (!z && this.d2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.g8 = -1;
        this.i8 = 0;
        this.q8 = 25;
        this.B8 = new File(str).length();
        tr3 tr3Var = Utilities.e;
        jl8 jl8Var = new jl8(this, str, j, i);
        this.E8 = jl8Var;
        tr3Var.b(jl8Var);
    }

    public final void v2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2():void");
    }

    public final void w(int i) {
        spc spcVar;
        vpc vpcVar = this.G2;
        if (vpcVar != null && vpcVar.d != null && i != vpcVar.f0) {
            vpcVar.f0 = i;
            ArrayList arrayList = vpcVar.O;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                spcVar = (spc) vpcVar.O.get(i);
            } else {
                spcVar = null;
            }
            vpcVar.v0(false, spcVar);
        }
        if (i == -1) {
            vpc.n0(null, this.S4);
        } else {
            vpc vpcVar2 = this.G2;
            if (vpcVar2 != null) {
                vpc.n0(vpcVar2.Z(i), this.S4);
            }
        }
        N2();
        this.q0.U(null, null);
        try {
            gp.b(0);
            if (vj2.s().x()) {
                vj2.s().M(k0());
            }
            vpc vpcVar3 = this.G2;
            if (vpcVar3 != null) {
                gp.z(vpcVar3.c0());
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final int w0() {
        return this.t2.right;
    }

    public final void w1(boolean z) {
        this.m7 = null;
        bm.r(this.o7);
        xpc xpcVar = this.l7;
        if (xpcVar != null) {
            xpcVar.b(this.U, null, null);
        }
        D0();
        int i = 0;
        this.E2 = false;
        hn8 hn8Var = this.W8;
        if (hn8Var != null && hn8Var.c == 0) {
            this.W8 = null;
            hn8Var.h();
        }
        vpc vpcVar = this.G2;
        HashMap hashMap = h9;
        fk8 fk8Var = this.y2;
        if (vpcVar != null) {
            m();
            bm.r(this.x2);
            bm.r(fk8Var);
            if (this.c3 != null) {
                float S = ((float) this.G2.S()) / ((float) this.G2.U());
                String str = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new bm8(S));
                bb7 bb7Var = this.S4;
                if (bb7Var != null) {
                    bb7Var.m3 = Float.valueOf(S);
                }
            }
            this.G2.l0();
            this.G2 = null;
        } else {
            this.X2 = false;
        }
        if (this.g0 != null) {
            bm.r(fk8Var);
            if (this.c3 != null) {
                float m0 = ((float) m0()) / ((float) z0());
                String str2 = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new bm8(m0));
                bb7 bb7Var2 = this.S4;
                if (bb7Var2 != null) {
                    bb7Var2.m3 = Float.valueOf(m0);
                }
            }
        }
        ey3 ey3Var = this.W3;
        if (ey3Var != null) {
            ey3Var.disable();
            this.W3 = null;
        }
        this.s3.a();
        x2(false, false);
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
                cg4.g(e, true);
            }
        }
        vk8 vk8Var = this.z2;
        if (vk8Var != null) {
            try {
                this.f0.removeView(vk8Var);
            } catch (Throwable unused) {
            }
            this.z2 = null;
        }
        k();
        this.A2 = null;
        TextureView textureView = this.C2;
        if (textureView != null) {
            if (textureView instanceof voc) {
                voc vocVar = (voc) textureView;
                sj4 sj4Var = vocVar.b;
                if (sj4Var != null) {
                    sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
                }
                vocVar.a = null;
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
            Y1(false, true);
        }
        ck8 ck8Var = this.X0[0];
        while (true) {
            float[] fArr = ck8Var.n;
            if (i < fArr.length) {
                ck8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                ck8Var.a();
                return;
            }
        }
    }

    public final void w2(boolean z) {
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
        sp0 sp0Var = this.Q0;
        Property property = View.ALPHA;
        float f10 = 1.0f;
        float f11 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(sp0Var, property, f));
        sp0 sp0Var2 = this.Q0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(sp0Var2, property2, f2));
        jdb jdbVar = this.o5;
        if (jdbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(jdbVar, property, f8));
        }
        if (this.o5 != null) {
            ik8 ik8Var = this.r5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ik8Var, property, f7));
        }
        yk3 yk3Var = this.T0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(yk3Var, property, f3));
        yk3 yk3Var2 = this.T0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(yk3Var2, property2, f4));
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
        if (!z && K0()) {
            y(true);
            xc1 xc1Var = this.V1.f;
            if (xc1Var.e) {
                xc1Var.m(true);
            }
            xc1 xc1Var2 = this.W1.f;
            if (xc1Var2.e) {
                xc1Var2.m(true);
            }
            this.V1.f.l();
            this.W1.f.l();
        }
    }

    public final void x(boolean z, boolean z2, float f) {
        if (f != this.u1) {
            this.u1 = f;
            if (this.S4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.u1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + bb7.B0(this.S4.k) + "_" + this.S4.f1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + bb7.B0(this.S4.k) + "_" + this.S4.f1(), this.u1).commit();
                }
            }
            vpc vpcVar = this.G2;
            if (vpcVar != null) {
                vpcVar.u0(this.u1);
            }
            gl8 gl8Var = this.g0;
            if (gl8Var != null) {
                gl8Var.setPlaybackSpeed(this.u1);
            }
        }
        S1(true, z);
        if (z2) {
            this.q0.U(null, null);
        }
    }

    public final void x1(int i) {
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
                ck8 ck8Var = this.X0[0];
                if (ck8Var.h != 0 && ck8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ck8Var.f(z3, 0.0f);
                this.X0[0].d(3, false, true);
                if (!z) {
                    t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                    this.G2.o0(this.Z7.getLeftProgress() * this.p8);
                } else {
                    this.H8 = true;
                }
            } else {
                w1(false);
                if (this.F8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new TLRPC.TL_messageActionEmpty();
                    tL_message.dialog_id = this.D5;
                    bb7 bb7Var = new bb7(glc.t0, tL_message, false, false);
                    this.F8 = bb7Var;
                    bb7Var.k.attachPath = new File(xf4.A(4), "video_preview.mp4").getAbsolutePath();
                    this.F8.r0 = new zoc();
                    zoc zocVar = this.F8.r0;
                    zocVar.g = this.i8;
                    zocVar.h = this.j8;
                    this.F8.r0.i = this.k8;
                    zoc zocVar2 = this.F8.r0;
                    zocVar2.n = this.q8;
                    Uri uri = this.V4;
                    if (uri == null) {
                        zocVar2.o = uri.getPath();
                    } else {
                        zocVar2.o = uri.getPath();
                    }
                }
                zoc zocVar3 = this.F8.r0;
                long j = this.t8;
                zocVar3.a = j;
                long j2 = this.u8;
                zocVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.p8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    zocVar3.b = j + 5000000;
                }
                zocVar3.m = this.n8;
                this.F8.r0.k = this.l8;
                this.F8.r0.l = this.m8;
                zoc zocVar4 = this.F8.r0;
                zocVar4.X = true;
                zocVar4.v = this.p8 * 1000.0f;
                if (!MediaController.y().e0(this.F8, true, true, true)) {
                    this.G8 = true;
                }
                this.J8 = true;
                ck8 ck8Var2 = this.X0[0];
                if (ck8Var2.h != 0 && ck8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ck8Var2.f(z2, 0.0f);
                this.X0[0].d(0, false, true);
            }
        } else {
            this.G8 = false;
            this.X0[0].d(3, false, true);
            if (i == 2) {
                t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                this.G2.o0(this.Z7.getLeftProgress() * this.p8);
            }
        }
        this.f0.invalidate();
    }

    public final void x2(boolean z, boolean z2) {
        float f;
        pi8 pi8Var = this.y;
        bm.r(pi8Var);
        int i = 0;
        if (z2) {
            y2(z);
            AnimatorSet animatorSet = this.x;
            if (z) {
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.x = null;
                }
                if (this.R3) {
                    this.R3 = false;
                    y2(true);
                    return;
                }
                bm.g3(pi8Var, 500L);
                return;
            } else if (animatorSet != null) {
                animatorSet.cancel();
                y2(false);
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
        pj1 pj1Var = this.Y0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        pj1Var.setAlpha(f);
        pj1 pj1Var2 = this.Y0;
        if (!z) {
            i = 4;
        }
        pj1Var2.setVisibility(i);
    }

    public final void y(boolean z) {
        int i = this.O4;
        if (i >= 0 && i < this.g7.size() && K0()) {
            if (z) {
                c();
            }
            d0().p();
        }
    }

    public final int y0(int i) {
        ayb aybVar = this.w2;
        if (aybVar != null) {
            return aybVar.i(i);
        }
        return eyb.v0(null, i, false);
    }

    public final float y1() {
        return z1(true);
    }

    public final void y2(boolean z) {
        float f;
        if (z) {
            this.Y0.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.x = animatorSet;
        pj1 pj1Var = this.Y0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(pj1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new wk8(this, z, (byte) 1));
        this.x.start();
    }

    public final void z() {
        zk8 zk8Var = this.M1;
        Activity activity = this.E;
        pi8 pi8Var = new pi8(this, (byte) 1);
        if (zk8Var.m1) {
            zk8Var.s0(false);
        } else if (zk8Var.L1) {
            zk8Var.c0(true);
        } else if (zk8Var.u0 && zk8Var.t0 != null) {
            zk8Var.n0(null, true);
        } else if (zk8Var.g0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zk8Var.r1, activity);
            String M0 = ii6.M0(2131746920, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = ii6.M0(2131751364, null);
            alertDialog$Builder.j(ii6.M0(2131747222, null), new a65(pi8Var, (byte) 17));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            b2(alertDialog$Builder);
        } else {
            pi8Var.run();
        }
    }

    public final long z0() {
        gl8 gl8Var = this.g0;
        if (gl8Var != null && gl8Var.y) {
            return gl8Var.getVideoDuration();
        }
        vpc vpcVar = this.G2;
        if (vpcVar == null) {
            return 0L;
        }
        return vpcVar.U();
    }

    public final float z1(boolean z) {
        int i;
        if (this.d2 == 11) {
            int i0 = i0(this.t4);
            if (i0 == 0) {
                i0 = bm.q.x;
            }
            float k = ds1.k(20.0f, i0, 1) / i0;
            if (z) {
                int q = this.B4.q();
                int o = this.B4.o();
                if ((q <= 1 || o <= 1) && (i = this.O4) >= 0 && i < this.g7.size()) {
                    Object obj = this.g7.get(this.O4);
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        if ((uu6Var.J / 90) % 2 != 0) {
                            q = uu6Var.G;
                            o = uu6Var.F;
                        } else {
                            q = uu6Var.F;
                            o = uu6Var.G;
                        }
                    }
                }
                if (q > 1 && o > 1 && q > o) {
                    return (q / o) * k;
                }
            }
            return k;
        }
        return 1.0f;
    }

    public final void z2(boolean z) {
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

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
