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
public class PhotoViewer implements f38, o45, n45, hg4 {
    public static Drawable[] i9;
    public static final Paint j9 = new Paint(2);
    public static final HashMap k9 = new HashMap();
    public static DecelerateInterpolator l9;
    public static Paint m9;
    public static final Property n9;
    public static volatile PhotoViewer o9;
    public static volatile PhotoViewer p9;
    public ul2 A0;
    public final boolean[] A1;
    public final fs8 A2;
    public ImageView A3;
    public ke8 A4;
    public qt8 A5;
    public float A6;
    public CharSequence A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final ls8 B2;
    public final ImageView[] B3;
    public ke8 B4;
    public long B5;
    public float B6;
    public boolean B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public bt8 C2;
    public boolean C3;
    public ke8 C4;
    public boolean C5;
    public float C6;
    public ValueAnimator C7;
    public long C8;
    public l8 D0;
    public t0d D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public TLRPC.Document D7;
    public long D8;
    public s6 E0;
    public lha E1;
    public AnimatorSet E2;
    public boolean E3;
    public ImageReceiver E4;
    public byte E5;
    public float E6;
    public TLRPC.Document E7;
    public long E8;
    public t7 F0;
    public AnimatorSet F1;
    public TextureView F2;
    public Bitmap F3;
    public ImageReceiver F4;
    public long F5;
    public float F6;
    public boolean F7;
    public long F8;
    public t7 G0;
    public fp8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public al0 G4;
    public long G5;
    public float G6;
    public boolean G7;
    public float G8;
    public Activity H;
    public t7 H0;
    public final w83 H1;
    public boolean H2;
    public ImageView H3;
    public al0 H4;
    public pm9 H5;
    public float H6;
    public defpackage.c H7;
    public nt8 H8;
    public ContextThemeWrapper I;
    public t7 I0;
    public w83 I1;
    public xt8 I2;
    public boolean I3;
    public al0 I4;
    public String I5;
    public float I6;
    public final float[] I7;
    public fi7 I8;
    public p40 J;
    public c8 J0;
    public w83 J1;
    public m2d J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public final float[] J7;
    public boolean J8;
    public ImageView K;
    public h40 K0;
    public s17 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public ObjectAnimator K7;
    public boolean K8;
    public Drawable L;
    public z8c L0;
    public s17 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public byte L7;
    public boolean L8;
    public un0 M;
    public z8c M0;
    public wp8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public qra M7;
    public boolean M8;
    public boolean N;
    public tl2 N0;
    public AnimatorSet N1;
    public float N2;
    public boolean N3;
    public boolean N4;
    public int N5;
    public boolean N6;
    public float N7;
    public String N8;
    public boolean O;
    public final HashMap O0;
    public sa6 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public float O7;
    public final io O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public ft8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public final vq8 P7;
    public io[] P8;
    public bu8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    private Path Q7;
    public RectF Q8;
    public au8 R;
    public CheckBox R0;
    public et8 R1;
    public float R2;
    public long R3;
    public int R4;
    public final boolean[] R5;
    public boolean R6;
    public Paint R7;
    public RectF R8;
    public boolean S;
    public CounterView S0;
    public boolean S1;
    public float S2;
    public boolean S3;
    public int S4;
    public boolean S5;
    public boolean S6;
    public Paint S7;
    public Matrix S8;
    public boolean T;
    public ir0 T0;
    public ef T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public LinearGradient T7;
    public float[] T8;
    public hs8 U;
    public FrameLayout U0;
    public ut8 U1;
    public int U2;
    public boolean U3;
    public boolean U4;
    public boolean U5;
    public boolean U6;
    public LinearGradient U7;
    public RenderNode U8;
    public boolean V;
    public FrameLayout V0;
    public FrameLayout V1;
    public m2d V2;
    public long V3;
    public fi7 V4;
    public boolean V5;
    public byte V6;
    public Matrix V7;
    public RenderNode V8;
    public Paint W;
    public qo3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Matrix W7;
    public final zyb W8;
    public int X;
    public bl5 X0;
    public gt8 X1;
    public boolean X2;
    public cs8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public final int[] X7;
    public final mv6 X8;
    public int Y;
    public ve2 Y0;
    public ms8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public eu8 Y7;
    public boolean Y8;
    public int Z;
    public TextView Z0;
    public ns8 Z1;
    public boolean Z2;
    public g24 Z3;
    public final vt8 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public ve2 Z7;
    public lv8 Z8;
    public final fp0 a = new fp0(0, this, m93.h, 380, false);
    public float a0;
    public final is8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public TLRPC.BotInlineResult a5;
    public float a6;
    public final ArrayList a7;
    public RadialProgressView a8;
    public float a9;
    public final boolean b;
    public tr8 b0;
    public il1 b1;
    public if6 b2;
    public boolean b3;
    public byte b4;
    public xz5 b5;
    public float b6;
    public final SparseArray[] b7;
    public FrameLayout b8;
    public boolean b9;
    public int c;
    public ko0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public xz5 c5;
    public float c6;
    public final ArrayList c7;
    public js8 c8;
    public boolean c9;
    public cu8 d;
    public hq9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final vf2 d4;
    public tga d5;
    public float d6;
    public final ArrayList d7;
    public TextView d8;
    public final RectF d9;
    public boolean e;
    public hq9 e0;
    public ImageView e1;
    public a52 e2;
    public String e3;
    public final VideoFramesRewinder e4;
    public final String[] e5;
    public float e6;
    public final ArrayList e7;
    public AnimatorSet e8;
    public boolean e9;
    public boolean f;
    public to0 f0;
    public ImageView f1;
    public jf6 f2;
    public String f3;
    public final ws8 f4;
    public du8 f5;
    public float f6;
    public final ArrayList f7;
    public long f8;
    public boolean f9;
    public xo0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final n40 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public long g8;
    public final vq8 g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public tx7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public long h8;
    public final es8 h9;
    public yt8 i0;
    public e7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public volatile int i8;
    public lt8 j0;
    public bn6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public volatile int j8;
    public z k0;
    public ks8 k1;
    public boolean k2;
    public boolean k3;
    public final ls8 k4;
    public TL_iv.PageBlock k5;
    public float k6;
    public xz5 k7;
    public int k8;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public iu8 l3;
    public final ls8 l4;
    public zz5 l5;
    public float l6;
    public a0 l7;
    public int l8;
    public b6 m0;
    public ArrayList m1;
    public boolean m2;
    public String m3;
    public final float[][] m4;
    public boolean m5;
    public float m6;
    public zt8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public h0d n1;
    public ho n2;
    public ValueAnimator n3;
    public yx1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public ws5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public o2d o7;
    public volatile int o8;
    public TextView p0;
    public hq5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public volatile int p8;
    public TextView q0;
    public kic q1;
    public boolean q2;
    public final int[] q3;
    public long q4;
    public String q5;
    public int q6;
    public long q7;
    public volatile int q8;
    public boolean r;
    public TextView r0;
    public UndoView r1;
    public boolean r2;
    public p5b r3;
    public Runnable r4;
    public bnb r5;
    public AnimatorSet r6;
    public final vq8 r7;
    public volatile int r8;
    public boolean s;
    public t7 s0;
    public hu8 s1;
    public k06 s2;
    public ImageView s3;
    public du8 s4;
    public ju8 s5;
    public AnimatorSet s6;
    public c8 s7;
    public float s8;
    public t7 t0;
    public ta2 t1;
    public boolean t2;
    public u2d t3;
    public du8 t4;
    public ArrayList t5;
    public p45 t6;
    public cm6 t7;
    public int t8;
    public c8 u0;
    public ImageReceiver u1;
    public yp7 u2;
    public wb u3;
    public boolean u4;
    public os8 u5;
    public boolean u6;
    public final rp u7;
    public volatile boolean u8;
    public x7 v0;
    public boolean v1;
    public boolean v2;
    public xs8 v3;
    public boolean v4;
    public qt8 v5;
    public final DecelerateInterpolator v6;
    public jf6 v7;
    public volatile boolean v8;
    public int w;
    public c8 w0;
    public final vq8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public w51 w7;
    public long w8;
    public AnimatorSet x;
    public c8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final vq8 x4;
    public qt8 x5;
    public float x6;
    public int x7;
    public long x8;
    public final vq8 y;
    public l8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public qt8 y5;
    public float y6;
    public final cb3 y7;
    public float y8;
    public c8 z0;
    public final GradientDrawable[] z1;
    public h8c z2;
    public mv8 z3;
    public String z4;
    public qt8 z5;
    public float z6;
    public boolean z7;
    public float z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public bj8 d;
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
            jf6 jf6Var = photoViewer.v7;
            if (jf6Var != null) {
                jf6Var.b(!this.e);
            }
            jf6 jf6Var2 = photoViewer.f2;
            if (jf6Var2 != null) {
                jf6Var2.b(!this.e);
            }
            a52 a52Var = photoViewer.e2;
            if (a52Var != null) {
                boolean z2 = this.e;
                a52Var.K1.u();
                if (a52Var.w4 != z2) {
                    a52Var.w4 = z2;
                    o42 o42Var = a52Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                    if (o42Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !a52Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                i92 i92Var = chatAttachAlertPhotoLayout.h0;
                                if (i92Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(i92Var.isFrontface());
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
            bj8 bj8Var;
            du8 du8Var;
            Drawable[] drawableArr = PhotoViewer.i9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !cn.S1() && (du8Var = photoViewer.f5) != null && du8Var.m != null) {
                ClippingImageView clippingImageView = photoViewer.l0;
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
                    rectF.inset(cn.M(1.0f), cn.M(1.0f));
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
            if (getAlpha() != 0 && (bj8Var = this.d) != null) {
                cn.g3(bj8Var);
                this.d = null;
            }
        }

        @Override
        public void setAlpha(int i) {
            boolean z;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.H instanceof LaunchActivity) {
                if (photoViewer.e && i == 255) {
                    z = false;
                } else {
                    z = true;
                }
                this.e = z;
                if (z) {
                    a();
                } else {
                    cn.h3(new Runnable() {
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
            textPaint.setTextSize(cn.M(15.0f));
            textPaint.setTypeface(cn.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(cn.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = cn.M(100.0f);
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
                sp spVar = up.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, spVar, 0), ObjectAnimator.ofInt(textPaint, spVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, 0.0f, 1.0f);
                    sp spVar2 = up.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, spVar2, 0, 255), ObjectAnimator.ofInt(textPaint, spVar2, 0, 255));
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
            float M = cn.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(cn.M(1.0f), measuredHeight - cn.M(14.0f), getMeasuredWidth() - cn.M(1.0f), M);
            canvas.drawRoundRect(rectF, cn.M(15.0f), cn.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * cn.M(5.0f)) + cn.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int d = (int) dg9.d(1.0f, this.n, cn.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(cn.M(5.0f) + centerX, d - cn.M(5.0f), centerX - cn.M(5.0f), cn.M(5.0f) + d, paint);
                canvas.drawLine(centerX - cn.M(5.0f), d - cn.M(5.0f), cn.M(5.0f) + centerX, cn.M(5.0f) + d, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(xo6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(20.0f) + this.d, cn.M(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), 1073741824));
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
            n9 = new sr8();
        } else {
            n9 = new s02(Float.class, "progress", (byte) 2);
        }
        o9 = null;
        p9 = null;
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
        this.y = new vq8(this, (byte) 20);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new hq9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new is8[3];
        this.w1 = new vq8(this, (byte) 21);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new fs8(this);
        this.B2 = new ls8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new vf2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new ws8(this, videoFramesRewinder);
        this.g4 = new n40(this);
        this.k4 = new ls8(this, (byte) 1);
        this.l4 = new ls8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new vq8(this, (byte) 22);
        this.D4 = new ImageReceiver(null);
        this.E4 = new in(this, (byte) 5);
        this.F4 = new ImageReceiver(null);
        this.G4 = new al0(1, new vq8(this, (byte) 23));
        this.H4 = new al0(1, new vq8(this, (byte) 23));
        this.I4 = new al0(1, new vq8(this, (byte) 23));
        this.N4 = false;
        this.O4 = new Matrix();
        Paint paint2 = new Paint();
        this.P4 = paint2;
        this.Q4 = null;
        this.Z4 = new Object();
        this.e5 = new String[3];
        this.R5 = new boolean[]{false, true};
        this.c6 = 1.0f;
        this.d6 = 0.0f;
        this.q6 = -1;
        this.v6 = new DecelerateInterpolator(1.5f);
        this.y6 = 1.0f;
        this.z6 = 0.0f;
        this.K6 = true;
        this.S6 = true;
        this.Y6 = new ArrayList();
        this.Z6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.a7 = new ArrayList();
        this.b7 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.c7 = new ArrayList();
        this.d7 = new ArrayList();
        this.e7 = new ArrayList();
        this.f7 = new ArrayList();
        this.g7 = new ArrayList();
        this.h7 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.i7 = arrayList;
        this.j7 = arrayList;
        this.k7 = null;
        this.l7 = null;
        this.n7 = new Rect();
        this.r7 = new vq8(this, (byte) 24);
        this.u7 = new rp(new int[]{j38.r, j38.s, j38.Y, j38.X, j38.k3});
        this.y7 = new cb3();
        this.I7 = new float[]{1.0f};
        this.J7 = new float[]{1.0f};
        this.P7 = new vq8(this, (byte) 25);
        this.X7 = new int[2];
        this.f8 = -1L;
        this.g8 = -1L;
        this.h8 = -1L;
        this.j8 = -1;
        this.O8 = new io(new vq8(this, (byte) 23), 180L, m93.g);
        this.W8 = new Object();
        this.X8 = new mv6();
        this.d9 = new RectF();
        this.g9 = new vq8(this, (byte) 26);
        this.h9 = new es8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.E4.R(3);
    }

    public static boolean D0() {
        if (o9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap F(Bitmap bitmap, s17 s17Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = s17Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (s17Var.e * f), (int) (s17Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && s17Var.l) {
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
            matrix.postRotate(s17Var.d + i8);
            matrix.postTranslate(s17Var.a * f, s17Var.b * f2);
            float f3 = s17Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            tk4.g(th, true);
            return null;
        }
    }

    public static boolean O0(fi7 fi7Var) {
        if (o9 != null && !o9.E3 && o9.e && fi7Var != null && o9.V4 != null && o9.V4.i1() == fi7Var.i1() && fi7.E0(o9.V4.k) == fi7.E0(fi7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(fi7 fi7Var) {
        if (p9 != null && fi7Var != null && p9.V4 != null && p9.V4.i1() == fi7Var.i1() && fi7.E0(p9.V4.k) == fi7.E0(fi7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean Q0(fi7 fi7Var) {
        boolean z;
        if (o9 != null && !o9.E3 && o9.e && !o9.u4 && fi7Var != null) {
            fi7 fi7Var2 = o9.V4;
            if (fi7Var2 == null && o9.d != null) {
                fi7Var2 = o9.d.V();
            }
            if (fi7Var2 != null && fi7Var2.i1() == fi7Var.i1() && fi7.E0(fi7Var2.k) == fi7.E0(fi7Var.k)) {
                z = true;
                if (z && p9 != null) {
                    if (p9.e && !p9.u4 && fi7Var != null && p9.V4 != null && p9.V4.i1() == fi7Var.i1() && fi7.E0(p9.V4.k) == fi7.E0(fi7Var.k)) {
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
        if (o9 != null && o9.e && !o9.u4 && str != null && str.equals(o9.g5)) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.BotInlineResult botInlineResult) {
        if (o9 != null && o9.e && !o9.u4 && botInlineResult != null && o9.a5 != null && botInlineResult.id == o9.a5.id) {
            return true;
        }
        return false;
    }

    public static boolean T0(TLRPC.FileLocation fileLocation) {
        if (o9 != null && o9.e && !o9.u4 && fileLocation != null) {
            if (o9.b5 == null || fileLocation.local_id != o9.b5.f.local_id || fileLocation.volume_id != o9.b5.f.volume_id || fileLocation.dc_id != o9.b5.a) {
                if (o9.c5 != null && fileLocation.local_id == o9.c5.f.local_id && fileLocation.volume_id == o9.c5.f.volume_id && fileLocation.dc_id == o9.c5.a) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static int U(t17 t17Var) {
        if (t17Var.d()) {
            return cn.b1(false);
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
        if (Build.VERSION.SDK_INT >= 31 && yxa.o() >= 2 && !cn.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(fi7 fi7Var) {
        if (fi7Var != null && fi7.X4(fi7Var.k)) {
            if (fi7Var.z0 || fi7Var.y0 || fi7Var.N2(true) || (fi7Var.B() && yxa.v0)) {
                boolean z = yxa.a;
                if (ol6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String o0(xz5 xz5Var) {
        if (xz5Var != null && xz5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer r0() {
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2 = o9;
        if (photoViewer2 == null) {
            synchronized (PhotoViewer.class) {
                photoViewer = o9;
                if (photoViewer == null) {
                    photoViewer = new PhotoViewer();
                    o9 = photoViewer;
                }
            }
            return photoViewer;
        }
        return photoViewer2;
    }

    public static CharSequence t1(fi7 fi7Var) {
        if (fi7Var.k == null) {
            return "";
        }
        Spannable O5 = fi7.O5(u24.m(new SpannableStringBuilder(fi7Var.k.translatedText.text), l8c.i2.getFontMetricsInt(), false, null, 0), fi7Var.k.translatedText.entities, l8c.i2.getFontMetricsInt(), false);
        if (fi7.N(O5)) {
            try {
                cn.c(O5, 5, false, true);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        fi7.h(fi7Var.a4(), O5, true, 0, 0, true);
        fi7.b(O5, fi7Var.k.translatedText.entities, fi7Var.a4(), true, true, true, 0);
        if (fi7.X4(fi7Var.k)) {
            fi7.h(fi7Var.a4(), O5, true, 3, (int) fi7Var.P0(), false);
        } else if (fi7Var.U3() || fi7.d5(fi7Var.k)) {
            fi7.h(fi7Var.a4(), O5, true, 4, (int) fi7Var.P0(), false);
        }
        return O5;
    }

    public static String y0() {
        File B = ok4.B(4);
        return new File(B, yxa.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean z) {
        int i = this.R4;
        if (i >= 0 && i < this.j7.size() && L0()) {
            if (z) {
                c();
            }
            d0().p();
        }
    }

    public final long A0() {
        lt8 lt8Var = this.j0;
        if (lt8Var != null && lt8Var.y) {
            return lt8Var.getVideoDuration();
        }
        m2d m2dVar = this.J2;
        if (m2dVar == null) {
            return 0L;
        }
        return m2dVar.U();
    }

    public final float A1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int i0 = i0(this.w4);
            if (i0 == 0) {
                i0 = cn.q.x;
            }
            float h = ds1.h(20.0f, i0, 1) / i0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof a27) {
                        a27 a27Var = (a27) obj;
                        if ((a27Var.J / 90) % 2 != 0) {
                            p = a27Var.G;
                            n = a27Var.F;
                        } else {
                            p = a27Var.F;
                            n = a27Var.G;
                        }
                    }
                }
                if (p > 1 && n > 1 && p > n) {
                    return (p / n) * h;
                }
            }
            return h;
        }
        return 1.0f;
    }

    public final void A2(boolean z) {
        float f;
        float f2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = cn.O(24.0f);
        int i = this.g2;
        if (i == 0 || i == 4) {
            CheckBox checkBox = this.R0;
            Property property = View.ALPHA;
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox, property, f));
            CheckBox checkBox2 = this.R0;
            Property property2 = View.TRANSLATION_Y;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f2));
            CounterView counterView = this.S0;
            if (!z) {
                f3 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f3));
            CounterView counterView2 = this.S0;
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
        ft8 ft8Var = this.P1;
        Activity activity = this.H;
        vq8 vq8Var = new vq8(this, (byte) 1);
        if (ft8Var.q1) {
            ft8Var.s0(false);
        } else if (ft8Var.P1) {
            ft8Var.c0(true);
        } else if (ft8Var.x0 && ft8Var.w0 != null) {
            ft8Var.n0(null, true);
        } else if (ft8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ft8Var.v1, activity);
            String M0 = xo6.M0(2131746840, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            efVar.V = xo6.M0(2131751328, null);
            alertDialog$Builder.j(xo6.M0(2131747142, null), new g75(vq8Var, (byte) 20));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            c2(alertDialog$Builder);
        } else {
            vq8Var.run();
        }
    }

    public final int B0() {
        int measuredHeight;
        int g0 = g0();
        yt8 yt8Var = this.i0;
        if (yt8Var != null && (measuredHeight = yt8Var.getMeasuredHeight()) > 0) {
            return Math.min(g0, measuredHeight);
        }
        return g0;
    }

    public final void B1() {
        if (!K0()) {
            fi7 fi7Var = this.V4;
            if (fi7Var == null || !fi7Var.C4()) {
                ls8 ls8Var = this.B2;
                cn.r(ls8Var);
                cn.h3(ls8Var, 3000L);
            }
        }
    }

    public final void B2(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        if (z != this.O) {
            if (z) {
                this.s1.setVisibility(0);
            }
            this.O = z;
            this.s1.setEnabled(z);
            float f5 = 1.0f;
            if (z2) {
                ArrayList arrayList = new ArrayList();
                hu8 hu8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(hu8Var, property, f3));
                hu8 hu8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -cn.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(hu8Var2, property2, f4));
                CounterView counterView = this.S0;
                Property property3 = View.ROTATION_X;
                if (!z) {
                    f5 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(counterView, property3, f5));
                AnimatorSet animatorSet = new AnimatorSet();
                this.F1 = animatorSet;
                animatorSet.playTogether(arrayList);
                if (!z) {
                    this.F1.addListener(new us8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            hu8 hu8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            hu8Var3.setAlpha(f);
            hu8 hu8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -cn.M(10.0f);
            }
            hu8Var4.setTranslationY(f2);
            CounterView counterView2 = this.S0;
            if (!z) {
                f5 = 0.0f;
            }
            counterView2.setRotationX(f5);
            if (!z) {
                this.s1.setVisibility(8);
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
        vj9 x;
        vt8 vt8Var = this.Z4;
        ArrayList arrayList = vt8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l0d l0dVar = (l0d) vt8Var.e.get(i);
                if (l0dVar.a == 0 && (l0dVar.b & 1) != 0) {
                    View view = l0dVar.I;
                    if ((view instanceof yg0) && (x = ((yg0) view).getImageReceiver().x()) != null) {
                        long j2 = this.w8;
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
        m2d m2dVar;
        m2d m2dVar2;
        if (this.J2 == null) {
            lt8 lt8Var = this.j0;
            if (lt8Var != null && lt8Var.y) {
                z = lt8Var.K;
            } else {
                return;
            }
        } else {
            z = this.S3;
        }
        o();
        cn.r(this.B2);
        if (z) {
            q1();
        } else {
            if (this.v1) {
                if (Math.abs(this.c8.getProgress() - this.c8.getRightProgress()) < 0.01f || ((m2dVar2 = this.J2) != null && m2dVar2.S() == this.J2.U())) {
                    E1(this.c8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.c8.getRightProgress()) < 0.01f || ((m2dVar = this.J2) != null && m2dVar.S() == this.J2.U())) {
                    E1(0.0f);
                }
                B1();
            }
            s1();
        }
        this.i0.invalidate();
    }

    public final void D() {
        boolean z = this.H2;
        lv8 lv8Var = this.Z8;
        if (z) {
            lv8Var.a(new ap0((byte) 20));
            cn.g3(new vq8(this, (byte) 14));
            return;
        }
        lv8Var.a(new br8(this, (byte) 3));
    }

    public final void D1(long j) {
        lt8 lt8Var = this.j0;
        if (lt8Var != null && lt8Var.y) {
            lt8Var.i(j);
        } else {
            m2d m2dVar = this.J2;
            if (m2dVar != null) {
                m2dVar.o0(j);
            }
        }
        R2();
    }

    public final void D2() {
        View view = this.W3;
        if (view != null) {
            is8 is8Var = this.a1[0];
            int i = is8Var.h;
            if (is8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(xo6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(xo6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(xo6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(xo6.M0(2131754926, "AccActionPause"));
                }
                this.W3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void E() {
        if (this.G1 != null) {
            return;
        }
        fp8 fp8Var = new fp8(this.I, this.z2);
        this.G1 = fp8Var;
        fp8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.b8) - 1, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new rr8(this));
    }

    public final void E0() {
        if (this.c9) {
            this.c9 = false;
            ImageView imageView = this.A3;
            if (imageView != null) {
                imageView.setVisibility(4);
                this.A3.setImageDrawable(null);
            }
            Bitmap bitmap = this.F3;
            if (bitmap != null) {
                bitmap.recycle();
                this.F3 = null;
            }
        }
    }

    public final void E1(float f) {
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            m2dVar.o0(f * ((float) m2dVar.U()));
            return;
        }
        lt8 lt8Var = this.j0;
        if (lt8Var != null) {
            lt8Var.i(f * lt8Var.getVideoDuration());
        }
    }

    public final void E2() {
        if (this.E0 != null && this.Q != null) {
            float f = 0.0f;
            for (int i = 0; i < this.E0.getChildCount(); i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    f = (Math.min(0.5f, childAt.getAlpha()) * 2.0f * childAt.getWidth()) + f;
                }
            }
            CheckBox checkBox = this.R0;
            if (checkBox != null && checkBox.getVisibility() == 0) {
                f = Math.max(f, cn.M(48.0f));
            }
            CounterView counterView = this.S0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, cn.M(100.0f));
            }
            bu8 bu8Var = this.Q;
            ValueAnimator valueAnimator = bu8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                bu8Var.n = null;
            }
            bu8Var.r = f;
            bu8Var.c[0].setRightPadding((int) f);
            bu8Var.d.setRightPadding(f);
        }
    }

    public final void F0() {
        boolean[] zArr = this.A1;
        zArr[1] = false;
        zArr[0] = false;
        this.i0.invalidate();
    }

    public final int F1() {
        int i;
        if (this.E8 > 1048576000) {
            return this.j8 - 1;
        }
        SharedPreferences f1 = pq7.f1();
        int i2 = this.j8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = f1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        ix3 q = ix3.q(this.X);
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
        if (this.z7) {
            charSequence = this.A7;
        } else if (obj instanceof a27) {
            charSequence = ((a27) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof e27)) {
            charSequence = ((e27) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(co.cloneSpans(charSequence, 3));
        }
        t04 editText = d0().f.getEditText();
        yx1 yx1Var = this.n4;
        if (yx1Var != null && ((encryptedChat = yx1Var.h) == null || cn.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void G() {
        s17 s17Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            s17Var = new s17();
            s17Var.k = this.H1.i;
        } else {
            s17Var = this.Z4.c;
        }
        s17 s17Var2 = s17Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        bnb bnbVar = this.r5;
        if (bnbVar != null && bnbVar.getSourceBitmap() != null) {
            Bitmap sourceBitmap = this.r5.getSourceBitmap();
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
            canvas.rotate(this.r5.N);
            float width3 = createBitmap.getWidth();
            if ((this.r5.N / 90) % 2 != 0) {
                width2 = sourceBitmap.getHeight();
            } else {
                width2 = sourceBitmap.getWidth();
            }
            float f = width3 / width2;
            RectF rectF = cn.P;
            rectF.set(((-sourceBitmap.getWidth()) / 2.0f) * f, ((-sourceBitmap.getHeight()) / 2.0f) * f, (sourceBitmap.getWidth() / 2.0f) * f, (sourceBitmap.getHeight() / 2.0f) * f);
            canvas.drawBitmap(sourceBitmap, (Rect) null, rectF, new Paint(3));
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(this.E4.p(), this.E4.n(), config);
        if (this.E4.m() != null) {
            Bitmap m = this.E4.m();
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            canvas2.rotate(this.E4.Y);
            float width4 = createBitmap2.getWidth();
            if ((this.E4.Y / 90) % 2 != 0) {
                width = m.getHeight();
            } else {
                width = m.getWidth();
            }
            float f2 = width4 / width;
            RectF rectF2 = cn.P;
            rectF2.set(((-m.getWidth()) / 2.0f) * f2, ((-m.getHeight()) / 2.0f) * f2, (m.getWidth() / 2.0f) * f2, (m.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(m, (Rect) null, rectF2, new Paint(3));
        }
        et8 et8Var = new et8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, s17Var2);
        this.R1 = et8Var;
        et8Var.s.setOnClickListener(new wq8(this, (byte) 5));
        this.R1.w.setOnClickListener(new wq8(this, (byte) 6));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, mgf.c(-1.0f, -1));
        this.S1 = false;
    }

    public final void G0() {
        fp8 fp8Var = this.G1;
        if (fp8Var != null) {
            fp8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            d93 d93Var = this.G1.b;
            d93Var.q();
            CropAreaView cropAreaView2 = d93Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        n0d n0dVar;
        String str;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        s17 s17Var;
        s17 s17Var2;
        TLRPC.Chat chat;
        int i3;
        yx1 yx1Var;
        k06 k06Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!L0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (k06Var = this.s2) != null) {
                    TLObject tLObject = k06Var.a;
                    if (tLObject instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        String str3 = user.first_name;
                        long j2 = user.id;
                        str2 = str3;
                        j = j2;
                    } else {
                        str2 = "";
                        j = 0;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.i0.getContext());
                    int M = cn.M(8.0f);
                    ef efVar = alertDialog$Builder.a;
                    efVar.W0 = M;
                    Context context = this.i0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    le0 le0Var = new le0((h8c) null);
                    view.e = new Path();
                    le0Var.q(hwc.h(hwc.w0).f());
                    imageReceiver.T(hwc.h(hwc.w0).f(), le0Var, null);
                    imageReceiver2.T(hwc.h(hwc.w0).f(), le0Var, null);
                    Drawable drawable = context.getDrawable(2131232071);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    yt8 yt8Var = this.i0;
                    fp8 fp8Var = this.G1;
                    le0Var.k(tLObject2);
                    imageReceiver.T(tLObject2, le0Var, null);
                    view.c = yt8Var;
                    view.d = fp8Var;
                    efVar.Z = view;
                    if (this.s2.c == 1) {
                        if (hwc.h(this.X).n == j) {
                            efVar.X = cn.W2(xo6.M0(2131745052, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            efVar.X = cn.W2(xo6.a0(null, null, 2131745053, str2, str2));
                        }
                        if (this.K4) {
                            M0 = xo6.M0(2131745050, "SetVideo");
                        } else {
                            M0 = xo6.M0(2131745072, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            efVar.X = cn.W2(xo6.a0(null, null, 2131743842, str2));
                        } else {
                            efVar.X = cn.W2(xo6.a0(null, null, 2131743853, str2));
                        }
                        M0 = xo6.M0(2131743851, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), new qf8((byte) 10));
                    alertDialog$Builder.j(str4, new we() {
                        @Override
                        public final void y(ef efVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.i9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    efVar.M = l8c.Yg;
                    efVar.U0 = true;
                    efVar.k(or2.p(-15461356, 204));
                    efVar.show();
                    efVar.p(l8c.v0(null, l8c.Wg, false));
                    efVar.setOnDismissListener(new fm3(this, (byte) 1));
                    if (this.v1 && (textureView = this.F2) != null) {
                        try {
                            this.G3 = textureView.getBitmap();
                            ImageView imageView = this.H3;
                            if (imageView != null) {
                                this.C2.removeView(imageView);
                                this.H3 = null;
                            }
                            ImageView imageView2 = new ImageView(this.F2.getContext());
                            this.H3 = imageView2;
                            imageView2.setBackground(new BitmapDrawable(this.G3));
                            this.C2.addView(this.H3);
                            return;
                        } catch (Throwable th) {
                            Bitmap bitmap = this.F3;
                            if (bitmap != null) {
                                bitmap.recycle();
                                this.F3 = null;
                            }
                            tk4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                f();
            }
            if (!z2 && (yx1Var = this.n4) != null) {
                TLRPC.Chat chat2 = yx1Var.e;
                if (yx1Var.j() != null || ((hh2.T(chat2) && chat2.megagroup) || !hh2.T(chat2))) {
                    pq7.v1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            n0d l0 = l0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof t17) {
                    ((t17) obj).s = l0;
                }
            }
            yx1 yx1Var2 = this.n4;
            if (yx1Var2 != null && (chat = yx1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && l0 == null) {
                    if (!hh2.p(chat)) {
                        xyb.v(null, 2131749198, new d61(this.i0, this.z2), null);
                        return;
                    }
                } else if (!hh2.u(chat)) {
                    xyb.v(null, 2131749194, new d61(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (l0 != null) {
                long j3 = ((float) l0.q) * 0.9f;
                if ((j3 > 2097152000 && !hwc.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        a52 a52Var = this.e2;
                        new rh6(6, hwc.w0, null, a52Var.b.getContext(), a52Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
                    if (obj2 instanceof a27) {
                        a27 a27Var = (a27) obj2;
                        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Path path = new Path();
                        RectF rectF = new RectF();
                        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
                        float width = createBitmap.getWidth() / 8;
                        path.addRoundRect(rectF, width, width, Path.Direction.CW);
                        canvas.clipPath(path);
                        int i0 = i0(this.w4);
                        g0();
                        float M2 = i0 - cn.M(20.0f);
                        bnb bnbVar = this.r5;
                        if (bnbVar != null && bnbVar.m0 && bnbVar.getSourceBitmap() != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            h(canvas);
                            this.r5.h(canvas, false, null, false);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            h(canvas);
                            this.E4.g(canvas);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            h(canvas);
                            this.r5.h(canvas, true, null, false);
                            canvas.restore();
                        } else {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            h(canvas);
                            this.E4.g(canvas);
                            canvas.restore();
                        }
                        if (this.A4 != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            h(canvas);
                            ImageReceiver imageReceiver3 = this.E4;
                            canvas.translate((-imageReceiver3.Q0) / 2.0f, (-imageReceiver3.R0) / 2.0f);
                            canvas.scale(this.E4.Q0 / this.A4.getMeasuredWidth(), this.E4.R0 / this.A4.getMeasuredHeight());
                            this.A4.e = !C0();
                            this.A4.draw(canvas);
                            this.A4.e = true;
                            canvas.restore();
                        }
                        if (C0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f9 = M2 / 2.0f;
                            matrix.preTranslate(f9, f9);
                            if (this.r6 != null) {
                                f6 = cn.V1(0.0f, this.i6, this.n6);
                                f = 2.0f;
                                f2 = cn.V1(this.c6, this.g6, this.n6);
                                c = 5;
                                f3 = cn.V1(this.d6, this.h6, this.n6);
                                f4 = cn.V1(this.a6, this.f6, this.n6);
                                f5 = cn.V1(this.Z5, this.e6, this.n6);
                            } else {
                                f = 2.0f;
                                c = 5;
                                f2 = this.c6;
                                f3 = this.d6;
                                f4 = this.a6;
                                f5 = this.Z5;
                                if (this.p6 != 0) {
                                    f5 = this.e6;
                                    f4 = this.f6;
                                    f2 = this.g6;
                                }
                                f6 = 0.0f;
                            }
                            int i02 = i0(this.w4);
                            int g0 = g0();
                            matrix.preTranslate(f5, f4 + 0.0f);
                            matrix.preScale(f2, f2);
                            matrix.preRotate(f3);
                            int p = this.E4.p();
                            int n = this.E4.n();
                            float f10 = i02;
                            float f11 = g0;
                            float min = Math.min(f10 / p, f11 / n);
                            w83 w83Var = this.H1;
                            int i4 = w83Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = w83Var.j;
                            float f13 = w83Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            vt8 vt8Var = this.Z4;
                            if (i5 == 1 || w83Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    s17 s17Var3 = vt8Var.c;
                                    if (s17Var3 != null && s17Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    xt8 xt8Var = this.I2;
                                    if (xt8Var != null) {
                                        xt8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                s17 s17Var4 = vt8Var.c;
                                if (s17Var4 != null) {
                                    f7 = s17Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f16 / min) / rl4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(w83Var.d * 1.0f, w83Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(xyb.C(w83Var.b, f14, min, 1.0f), xyb.C(w83Var.c, f15, min, 1.0f));
                                float f18 = w83Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (s17Var2 = vt8Var.c) != null && s17Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, rl4.h(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = a27Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                l0d a = ((l0d) obj3).a();
                                float f19 = a.c;
                                float f20 = a.d;
                                float f21 = a.f + f19;
                                float f22 = a.g + f20;
                                ArrayList arrayList3 = arrayList2;
                                float[] fArr = new float[8];
                                fArr[0] = f19;
                                fArr[1] = f20;
                                fArr[2] = f21;
                                fArr[3] = f20;
                                fArr[4] = f21;
                                fArr[c] = f22;
                                fArr[6] = f19;
                                fArr[7] = f22;
                                matrix.mapPoints(fArr);
                                String str6 = str5;
                                float f23 = M2;
                                a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / f23;
                                float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / f23;
                                a.g = sqrt;
                                a.c = (((fArr[0] + fArr[4]) / f) / f23) - (a.f / f);
                                a.d = (((fArr[1] + fArr[c]) / f) / f23) - (sqrt / f);
                                a.v = 1.0f;
                                a.A = true;
                                if (a27Var.w && (s17Var = a27Var.A) != null) {
                                    a.e = (float) (a.e - ((s17Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = fi7.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            n0d n0dVar2 = new n0d();
                            n0dVar2.J = true;
                            n0dVar2.k = 512;
                            n0dVar2.h = 512;
                            n0dVar2.l = 512;
                            n0dVar2.i = 512;
                            n0dVar2.H = arrayList;
                            long k = Utilities.k(a27Var.t, 2999L, 800L);
                            n0dVar2.r = k;
                            n0dVar2.w = k;
                            n0dVar2.m = 200000;
                            n0dVar2.n = 30;
                            z5 = true;
                            n0dVar2.O = true;
                            n0dVar2.q = 262144L;
                            n0dVar = n0dVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            n0dVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = wz5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        ok4.I(hwc.w0);
                        String file = ok4.M(W, "webp", z5, z5).toString();
                        if (n0dVar != null) {
                            n0dVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && u24.g(str7) != null) {
                                this.t5.add(this.r5.g0);
                            } else {
                                ArrayList arrayList5 = this.t5;
                                if (str != null) {
                                    arrayList5.add(str);
                                } else {
                                    arrayList5.add("👍");
                                }
                            }
                        }
                        this.y2 = false;
                        p13 e = p13.e();
                        bnb bnbVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        qs8 qs8Var = new qs8(this, file, n0dVar, a27Var, z, i, i2, z3);
                        l13 l13Var = e.U;
                        Activity X = cn.X(bnbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(qs8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = n0dVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new cb3(), 0);
                            cn.r(l13Var);
                            cn.h3(l13Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 5;
                this.d.L(this.R4, l0, z, i, i2, z3);
            } else {
                b = 5;
                this.d.c(l0);
            }
            if (this.S) {
                if (this.T) {
                    cn.h3(new lr8(this, b), 200L);
                } else {
                    C(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        fi7 fi7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (fi7Var = (fi7) arrayList.get(this.S4)) != null) {
            if (this.p5 && (message = fi7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, voc.D0())) {
                K1(fi7Var, t1(fi7Var), false, true);
            } else {
                K1(fi7Var, fi7Var.z, this.p5, true);
            }
        }
    }

    public final void H() {
        int p;
        int n;
        s17 s17Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                j0d j0dVar = (j0d) textureView;
                p = j0dVar.getVideoWidth();
                n = j0dVar.getVideoHeight();
                while (true) {
                    if (p <= 1280 && n <= 1280) {
                        break;
                    }
                    p /= 2;
                    n /= 2;
                }
            } else {
                p = this.E4.p();
                n = this.E4.n();
            }
            Bitmap bitmap = this.A4.getBitmap();
            if (bitmap == null) {
                bitmap = Bitmap.createBitmap(p, n, Bitmap.Config.ARGB_8888);
            }
            Bitmap bitmap2 = bitmap;
            int i = this.g2;
            vt8 vt8Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                s17Var = new s17();
                s17Var.k = this.H1.i;
            } else {
                s17Var = vt8Var.c;
            }
            s17 s17Var2 = s17Var;
            sa6 sa6Var = new sa6(this.k0, false, new br8(this, (byte) 2));
            sa6Var.f = true;
            sa6Var.g = true;
            this.O1 = sa6Var;
            if (this.w4 == 3) {
                z = false;
            }
            sa6Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            ft8 ft8Var = new ft8(this, activity, activity, i2, bitmap2, m, this.E4.Y, vt8Var.e, s17Var2, new vq8(this, (byte) 11), this.z2);
            this.P1 = ft8Var;
            io0 c = this.c0.c(ft8Var.G0, null, false);
            c.q(fie.i(this.z2));
            ft8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), mgf.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new vq8(this, (byte) 12));
            this.P1.getCancelView().setOnClickListener(new wq8(this, (byte) 9));
            this.P1.p0(cn.M(126.0f));
            this.P1.setOffsetTranslationX(-cn.M(12.0f));
        }
    }

    public final void H0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.H0(int):void");
    }

    public final void H1(k06 k06Var) {
        String str;
        int i;
        TLRPC.User user;
        this.s2 = k06Var;
        if (this.g2 == 1) {
            if (U2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (k06Var != null && (user = k06Var.b) != null && k06Var.c == 1 && this.s2.d) {
                boolean z = k06Var.e;
                fp8 fp8Var = this.G1;
                String str2 = user.first_name;
                if (z) {
                    fp8Var.setSubtitle(xo6.a0(null, null, 2131745065, str2));
                } else {
                    fp8Var.setSubtitle(xo6.a0(null, null, 2131745066, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (k06Var != null) {
            if (k06Var.c == 2) {
                if (k06Var.e) {
                    str = "SuggestVideo";
                    i = 2131743843;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743854;
                }
                Y1(xo6.M0(i, str));
            }
            if (k06Var.e) {
                this.d8.setText(xo6.M0(2131745088, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = l8c.ig;
        int z0 = z0(i);
        qo3 qo3Var = this.W0;
        if (qo3Var != null) {
            qo3Var.k();
            this.W0.invalidate();
        }
        CheckBox checkBox = this.R0;
        if (checkBox != null) {
            checkBox.c(z0(i), -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(z0, mode);
        ImageView imageView = this.c1;
        if (imageView != null && imageView.getColorFilter() != null) {
            this.c1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView2 = this.d1;
        if (imageView2 != null && imageView2.getColorFilter() != null) {
            this.d1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView3 = this.g1;
        if (imageView3 != null && imageView3.getColorFilter() != null) {
            this.g1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView4 = this.f1;
        if (imageView4 != null && imageView4.getColorFilter() != null) {
            this.f1.setColorFilter(porterDuffColorFilter);
        }
        ImageView imageView5 = this.e1;
        if (imageView5 != null && imageView5.getColorFilter() != null) {
            this.e1.setColorFilter(porterDuffColorFilter);
        }
        ve2 ve2Var = this.Y0;
        if (ve2Var != null) {
            ((TextView) ve2Var.b).setTextColor(z0);
        }
        ve2 ve2Var2 = this.Z7;
        if (ve2Var2 != null) {
            ((TextView) ve2Var2.b).setTextColor(z0);
        }
        ft8 ft8Var = this.P1;
        if (ft8Var != null) {
            ft8Var.updateColors();
        }
        wp8 wp8Var = this.M1;
        if (wp8Var != null) {
            ImageView imageView6 = wp8Var.F0;
            ImageView imageView7 = wp8Var.E0;
            ImageView imageView8 = wp8Var.D0;
            h8c h8cVar = wp8Var.M0;
            TextView textView = wp8Var.k0;
            if (textView != null) {
                textView.setTextColor(l8c.u0(i, h8cVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, h8cVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, h8cVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, h8cVar), mode));
            }
            wp8Var.e();
        }
        ms8 ms8Var = this.Y1;
        if (ms8Var != null) {
            ms8Var.H(this.z2);
        }
        ns8 ns8Var = this.Z1;
        if (ns8Var != null) {
            ns8Var.H(this.z2);
        }
        js8 js8Var = this.c8;
        if (js8Var != null) {
            js8Var.invalidate();
        }
        hu8 hu8Var = this.s1;
        if (hu8Var != null) {
            int childCount = hu8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof lq8) {
                    ((lq8) childAt).c.b(l8c.Q9, l8c.R9, l8c.P9);
                }
            }
        }
        cs8 cs8Var = this.X3;
        if (cs8Var != null) {
            cs8Var.N0(true);
        }
    }

    public final void I() {
        iu8 iu8Var = new iu8(this.i0.getContext(), this);
        this.l3 = iu8Var;
        this.i0.addView(iu8Var, mgf.e(-1, 48, 83));
        zp8 zp8Var = new zp8(this, (byte) 2);
        vs8 vs8Var = new vs8(this, zp8Var);
        wb wbVar = new wb((byte) 27, this.i0.getContext(), this);
        this.u3 = wbVar;
        wbVar.setAccessibilityDelegate(vs8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, mgf.c(-1.0f, -1));
        u2d u2dVar = new u2d(this.u3);
        this.t3 = u2dVar;
        u2dVar.z = cn.M(2.0f);
        u2d u2dVar2 = this.t3;
        u2dVar2.k = 872415231;
        u2dVar2.l = 872415231;
        u2dVar2.m = -1;
        u2dVar2.n = -1;
        u2dVar2.A = 1509949439;
        u2dVar2.j = zp8Var;
        xs8 xs8Var = new xs8(this, this.i0.getContext(), new cr8(this));
        this.v3 = xs8Var;
        xs8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, mgf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        p5b p5bVar = new p5b(this.i0.getContext());
        this.r3 = p5bVar;
        p5bVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, mgf.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232267);
        this.s3.setContentDescription(xo6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(l8c.d0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, mgf.e(48, 48, 53));
        this.s3.setOnClickListener(new kr8(this, (byte) 6));
    }

    public final void I0() {
        bnb bnbVar = this.r5;
        if (bnbVar == null || !bnbVar.c0) {
            hq9 hq9Var = this.d0;
            if (hq9Var != null) {
                Iterator it = hq9Var.iterator();
                while (it.hasNext()) {
                    go0 go0Var = ((io0) it.next()).k0;
                    if (go0Var != null) {
                        go0Var.h = true;
                    }
                }
            }
            hq9 hq9Var2 = this.e0;
            if (hq9Var2 != null) {
                Iterator it2 = hq9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            ms8 ms8Var = this.Y1;
            if (ms8Var != null) {
                ms8Var.m();
            }
            ns8 ns8Var = this.Z1;
            if (ns8Var != null) {
                ns8Var.m();
            }
            qt8 qt8Var = this.v5;
            if (qt8Var != null) {
                qt8Var.invalidate();
            }
            qt8 qt8Var2 = this.x5;
            if (qt8Var2 != null) {
                qt8Var2.invalidate();
            }
            qt8 qt8Var3 = this.y5;
            if (qt8Var3 != null) {
                qt8Var3.invalidate();
            }
            qt8 qt8Var4 = this.z5;
            if (qt8Var4 != null) {
                qt8Var4.invalidate();
            }
            qt8 qt8Var5 = this.A5;
            if (qt8Var5 != null) {
                qt8Var5.invalidate();
            }
            js8 js8Var = this.c8;
            if (js8Var != null && js8Var.u0) {
                js8Var.invalidate();
            }
            yt8 yt8Var = this.i0;
            if (yt8Var != null) {
                yt8Var.invalidate();
            }
        }
    }

    public final void I1(boolean z) {
        if (this.r2 != z) {
            this.r2 = z;
            this.U1.setLayerType(2, null);
            this.U1.getCurrentView().setLayerType(2, null);
            this.U1.getNextView().setLayerType(2, null);
        }
    }

    public final void I2(boolean z) {
        yt8 yt8Var;
        int i;
        if (this.g2 != 1 && (yt8Var = this.i0) != null) {
            if (!z) {
                if (yt8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
                    i = 1796;
                } else {
                    i = 5894;
                }
            } else {
                i = 1792;
            }
            this.i0.setSystemUiVisibility(i);
        }
    }

    public final void J(c27 c27Var) {
        yo0 yo0Var;
        if (this.F2 == null) {
            bt8 bt8Var = new bt8((byte) 0, this.H, this);
            this.C2 = bt8Var;
            bt8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, mgf.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                j0d j0dVar = new j0d(this.J2, this.H);
                this.f0.e();
                to0 to0Var = this.f0;
                j0dVar.s = to0Var;
                ko4 ko4Var = j0dVar.b;
                if (ko4Var != null && (yo0Var = ko4Var.M) != null) {
                    to0 to0Var2 = yo0Var.t;
                    if (to0Var2 != null && to0Var2.m != null) {
                        to0Var2.m = null;
                    }
                    yo0Var.t = to0Var;
                    if (to0Var != null && to0Var.m != yo0Var) {
                        to0Var.m = yo0Var;
                        to0Var.d();
                    }
                }
                if (c27Var != null) {
                    j0dVar.setDelegate(new hr8(c27Var, (byte) 0));
                }
                this.F2 = j0dVar;
            }
            SurfaceTexture surfaceTexture = this.W2;
            if (surfaceTexture != null) {
                this.F2.setSurfaceTexture(surfaceTexture);
                this.K3 = true;
                this.L3 = true;
                this.W2 = null;
            }
            TextureView textureView = this.F2;
            if (textureView != null) {
                textureView.setPivotX(0.0f);
                this.F2.setPivotY(0.0f);
                this.F2.setOpaque(false);
                this.C2.addView(this.F2, mgf.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, mgf.e(-1, -1, 17));
            }
            xt8 xt8Var = new xt8(this.H, this);
            this.I2 = xt8Var;
            xt8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, mgf.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, mgf.e(-1, -1, 17));
            }
        }
    }

    public final void J0() {
        lv8 lv8Var = this.Z8;
        if (lv8Var != null) {
            lv8Var.e();
        }
    }

    public final void J1() {
        j0d j0dVar;
        j0d j0dVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((j0dVar2 = (j0d) this.F2) != null && j0dVar2.getVideoWidth() > 0 && j0dVar2.getVideoHeight() > 0)) {
                this.k2 = true;
                Bitmap m = this.E4.m();
                int i = this.E4.Y;
                if (m == null) {
                    m = this.l0.getBitmap();
                    i = this.l0.getOrientation();
                }
                Bitmap bitmap = m;
                int i2 = i;
                if (bitmap != null || this.F2 != null) {
                    fp8 fp8Var = this.G1;
                    if (this.v1) {
                        j0dVar = (j0d) this.F2;
                    } else {
                        j0dVar = null;
                    }
                    fp8Var.b(bitmap, i2, false, false, this.H1, j0dVar, this.Z4.c);
                }
            }
        }
    }

    public final void J2(float f) {
        int i0;
        int g0;
        boolean z;
        View view;
        bt8 bt8Var = this.C2;
        if (bt8Var != null && bt8Var.getVisibility() == 0 && this.K3) {
            if (this.H2) {
                view = this.G2;
            } else {
                view = this.F2;
            }
            f *= Math.min(i0(this.w4) / view.getMeasuredWidth(), B0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.E4;
        float f2 = imageReceiver.Q0;
        float f3 = imageReceiver.R0;
        s17 s17Var = this.Z4.c;
        if (s17Var != null) {
            f2 *= s17Var.e;
            f3 *= s17Var.f;
        }
        if (this.g2 == 11) {
            i0 = (int) (f2 * f);
        } else {
            i0 = ((int) ((f2 * f) - i0(this.w4))) / 2;
        }
        if (this.g2 == 11) {
            g0 = (int) (f3 * f);
        } else {
            g0 = ((int) ((f3 * f) - g0())) / 2;
        }
        float f4 = 0.0f;
        if (i0 > 0) {
            this.G6 = -i0;
            this.H6 = i0;
        } else {
            this.H6 = 0.0f;
            this.G6 = 0.0f;
        }
        if (g0 > 0) {
            this.I6 = -g0;
            this.J6 = g0;
        } else {
            this.J6 = 0.0f;
            this.I6 = 0.0f;
        }
        ft8 ft8Var = this.P1;
        if (ft8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = ft8Var.b1;
            boolean z2 = !z;
            if (ft8Var.H1 != z2) {
                ft8Var.H1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                j19.u(animate.alpha(f4), m93.h, 240L);
            }
        }
    }

    public final boolean K() {
        boolean z = false;
        if (this.r6 != null || this.G1 == null) {
            return false;
        }
        this.i6 = 1.0f;
        this.p6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f));
        this.r6.setDuration(250L);
        this.r6.setInterpolator(m93.f);
        this.r6.addListener(new us8(this, (byte) 0));
        this.r6.start();
        b93 b93Var = this.G1.b.P;
        if (b93Var != null) {
            z = b93Var.j;
        }
        return !z;
    }

    public final boolean K0() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.I.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            tk4.g(e, true);
            return false;
        }
    }

    public final void K1(fi7 fi7Var, CharSequence charSequence, boolean z, boolean z2) {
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
        SpannableStringBuilder cloneSpans = co.cloneSpans(charSequence, 3);
        g2(this.T4, z2);
        if (!this.T4) {
            boolean z8 = true;
            if (this.g2 != 1) {
                this.Y1.setVisibility(8);
                this.Z1.setVisibility(8);
                if (this.m2) {
                    if (this.U1.getParent() != this.T0) {
                        FrameLayout frameLayout = this.d2;
                        if (frameLayout != null) {
                            frameLayout.removeView(this.U1);
                        }
                        this.U1.setMeasureAllChildren(false);
                        this.T0.addView(this.U1, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        gt8 gt8Var = new gt8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = gt8Var;
                        this.U1.setScrollView(gt8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, mgf.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (fi7Var != null && fi7Var.C4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(l8c.X(620756991, 369098751, 8, 8));
                            anf.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(cn.o());
                            this.V1.addView(this.W1, mgf.e(-2, -2, 17));
                            this.V1.setOnClickListener(new wq8(this, (byte) 4));
                        }
                        cn.F2(this.V1);
                        this.W1.setText(fi7Var.Y0);
                        this.d2.addView(this.V1, mgf.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.U1.setPadding(0, 0, 0, cn.M(64.0f));
                        this.V1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.V1;
                        if (frameLayout4 != null) {
                            cn.F2(frameLayout4);
                            this.U1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.U1.getCurrentView().getText());
                ut8 ut8Var = this.U1;
                if (z2) {
                    currentView = ut8Var.getNextView();
                } else {
                    currentView = ut8Var.getCurrentView();
                }
                if (this.v1) {
                    if (currentView.getMaxLines() != 1) {
                        this.U1.getCurrentView().setMaxLines(1);
                        this.U1.getNextView().setMaxLines(1);
                        this.U1.getCurrentView().setSingleLine(true);
                        this.U1.getNextView().setSingleLine(true);
                        TextView currentView2 = this.U1.getCurrentView();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        currentView2.setEllipsize(truncateAt);
                        this.U1.getNextView().setEllipsize(truncateAt);
                    }
                } else {
                    int maxLines = currentView.getMaxLines();
                    if (maxLines == 1) {
                        this.U1.getCurrentView().setSingleLine(false);
                        this.U1.getNextView().setSingleLine(false);
                    }
                    if (this.m2) {
                        Point point = cn.q;
                        if (point.x > point.y) {
                            i = 5;
                        } else {
                            i = 10;
                        }
                    } else {
                        i = Integer.MAX_VALUE;
                    }
                    if (maxLines != i) {
                        this.U1.getCurrentView().setMaxLines(i);
                        this.U1.getNextView().setMaxLines(i);
                        this.U1.getCurrentView().setEllipsize(null);
                        this.U1.getNextView().setEllipsize(null);
                    }
                }
                currentView.setScrollX(0);
                boolean z9 = this.m2;
                if (!z9 && z2 && isEmpty) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.q2 = z3;
                if (!z9) {
                    this.X1.o0 = false;
                }
                if (z2) {
                    if (z9) {
                        viewGroup = this.T0;
                    } else {
                        viewGroup = this.X1;
                    }
                    TransitionManager.endTransitions(viewGroup);
                    if (this.m2) {
                        TransitionSet transitionSet = new TransitionSet();
                        transitionSet.setOrdering(0);
                        transitionSet.addTransition(new ChangeBounds());
                        transitionSet.addTransition(new Fade(2));
                        transitionSet.addTransition(new Fade(1));
                        transitionSet.setDuration(200L);
                        TransitionManager.beginDelayedTransition(this.T0, transitionSet);
                    } else {
                        TransitionSet duration = new TransitionSet().addTransition(new ht8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new ht8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new jt8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    gt8 gt8Var2 = this.X1;
                    if (gt8Var2 != null) {
                        gt8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    l8c.H(null, true);
                    if (fi7Var == null || !this.p5 || (message = fi7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, voc.D0())) {
                        if (fi7Var != null && !fi7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            fi7Var.c(spannableString, true, false);
                            if (fi7.X4(fi7Var.k)) {
                                fi7.h(fi7Var.a4(), spannableString, false, 3, (int) fi7Var.P0(), false);
                            }
                            cloneSpans = u24.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = u24.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (fi7Var != null && fi7Var.C4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(fi7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) fi7Var.S0);
                            spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new ot8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        ut8 ut8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ut8Var2.a(cloneSpans, z2, z7);
                        gt8 gt8Var3 = this.X1;
                        if (gt8Var3 != null) {
                            gt8Var3.H(gt8Var3.getWidth(), gt8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ut8 ut8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    ut8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    ut8 ut8Var4 = this.U1;
                    if (z10) {
                        ut8Var4.a(xo6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        ut8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        ut8 ut8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        ut8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof tt8) {
                    ((tt8) this.U1.getCurrentView()).setLoading(z);
                }
                if (isEmpty || !z) {
                    z8 = false;
                }
                this.t2 = z8;
                return;
            }
        }
        d0().setText(cloneSpans);
        this.U1.setVisibility(8);
    }

    public final void K2() {
        boolean z;
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            if (!hq.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            m2dVar.s0(z);
        }
        boolean z2 = this.u8;
        e7 e7Var = this.i1;
        if (!z2) {
            e7Var.setEnabled(false);
            this.i1.setClickable(false);
            this.i1.animate().alpha(0.5f).setDuration(180L).start();
            this.c8.setMode(0);
            return;
        }
        e7Var.setEnabled(true);
        this.i1.setClickable(true);
        this.i1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.h4 == null) {
                this.Q.a(xo6.M0(2131744803, "SoundMuted"), true);
            }
            tx7 tx7Var = this.h1;
            tx7Var.e = true;
            tx7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            js8 js8Var = this.c8;
            if (i == 1) {
                js8Var.setMaxProgressDiff(9600.0f / this.s8);
                this.c8.setMode(1);
                Q2();
                return;
            }
            js8Var.setMaxProgressDiff(1.0f);
            this.c8.setMode(0);
            return;
        }
        this.Q.a(this.N8, true);
        tx7 tx7Var2 = this.h1;
        tx7Var2.e = false;
        tx7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.c8.setMaxProgressDiff(1.0f);
        this.c8.setMode(0);
    }

    public final boolean L(float f, boolean z, Runnable runnable) {
        fp8 fp8Var;
        float f2;
        if (this.r6 == null && (fp8Var = this.G1) != null) {
            fp8Var.b.i();
            this.d6 = 0.0f;
            this.h6 = 0.0f + f;
            if (z) {
                this.i6 = 1.0f;
            }
            this.p6 = System.currentTimeMillis();
            this.r6 = new AnimatorSet();
            if (this.g2 == 1) {
                this.g6 = 1.0f;
                this.c6 = 1.0f;
            } else {
                ImageReceiver imageReceiver = this.E4;
                if (imageReceiver != null) {
                    int p = imageReceiver.p();
                    int n = this.E4.n();
                    if (Math.abs((((int) this.G1.b.getStateOrientation()) / 90) % 2) == 1) {
                        n = p;
                        p = n;
                    }
                    s17 s17Var = this.Z4.c;
                    if (s17Var != null) {
                        p = (int) (p * s17Var.e);
                        n = (int) (n * s17Var.f);
                    }
                    float f3 = p;
                    float f4 = n;
                    float min = Math.min(i0(1) / f3, f0(1, false) / f4);
                    if (Math.abs((f / 90.0f) % 2.0f) == 1.0f) {
                        f2 = Math.min(i0(1) / f4, f0(1, false) / f3);
                    } else {
                        f2 = min;
                    }
                    this.g6 = f2 / min;
                }
            }
            if (this.g2 == 11) {
                this.c6 = A1(false) * this.c6;
                this.g6 = A1(false) * this.g6;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new k12(this, f, this.G1.c.getRotation(), (byte) 7));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(m93.f);
            this.r6.addListener(new kt4(this, f, runnable, (byte) 3));
            this.r6.start();
            if (Math.abs(this.G1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean L0() {
        xe1 d0 = d0();
        if (d0 != null) {
            if (d0.P.c() || d0.f.e) {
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
        boolean z = this.e9;
        RectF rectF = this.d9;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.e9 = true;
            if (this.Z8 != null && !this.f9) {
                this.f9 = true;
                cn.h3(this.g9, 150L);
            }
        }
    }

    public final void M() {
        if (this.H != null && this.k0 != null) {
            lv8 lv8Var = this.Z8;
            if (lv8Var != null) {
                this.Z8 = null;
                lv8Var.b();
            }
            qra qraVar = this.M7;
            if (qraVar != null) {
                qraVar.a();
                this.M7 = null;
            }
            ConnectionsManager.getInstance(this.X).cancelRequestsForGuid(this.c);
            x1(false);
            try {
                if (this.k0.getParent() != null) {
                    ((WindowManager) this.H.getSystemService("window")).removeViewImmediate(this.k0);
                    b1();
                }
                this.k0 = null;
            } catch (Exception e) {
                tk4.g(e, true);
            }
            zz5 zz5Var = this.l5;
            if (zz5Var != null) {
                zz5Var.a();
                this.l5 = null;
            }
            this.l0.setImageBitmap(null);
            if (this == p9) {
                p9 = null;
            } else {
                o9 = null;
            }
            b1();
        }
    }

    public final boolean M0() {
        int i;
        if (this.k7 != null && (i = this.R4) >= 0) {
            ArrayList arrayList = this.h7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.R4);
                xz5 xz5Var = (xz5) this.c7.get(this.R4);
                if (photo instanceof TLRPC.TL_photoEmpty) {
                    photo = null;
                }
                if (photo != null) {
                    int size = photo.sizes.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        TLRPC.FileLocation fileLocation = photo.sizes.get(i2).location;
                        if (fileLocation != null) {
                            int i3 = fileLocation.local_id;
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = this.k7.f;
                            if (i3 == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                return true;
                            }
                        }
                    }
                } else if (xz5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = xz5Var.f;
                    int i4 = tL_fileLocationToBeDeprecated2.local_id;
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = this.k7.f;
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
        if (this.E4.l() == null && !this.j7.isEmpty() && this.g2 != 1) {
            String str = this.E4.U;
            String str2 = this.z4;
            if (str2 == null || !str2.equals(str)) {
                this.y4 = (byte) 0;
                zz5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new dh6(this, o, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean N0(zt8 zt8Var) {
        if (zt8Var != null) {
            Object g = zt8Var.g();
            if (g instanceof fi7) {
                fi7 fi7Var = (fi7) g;
                if (fi7Var.k != null) {
                    if (pq7.v1(this.X).H2(fi7.E0(fi7Var.k)) || fi7Var.k.noforwards || fi7Var.H2()) {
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
        if (this.p4 == 0) {
            O1(this.E4, this.R4, null);
            P1(this.R4, this.A4);
            O1(this.F4, this.R4 + 1, this.J1);
            P1(this.R4 + 1, this.C4);
            O1(this.D4, this.R4 - 1, this.I1);
            P1(this.R4 - 1, this.B4);
        }
    }

    public final void N2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N2(int, boolean):void");
    }

    public final void O() {
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.j8)), this.i8);
        edit.commit();
        T2();
        Q2();
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.w83 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, w83):void");
    }

    public final void O2() {
        j2d j2dVar;
        j2d j2dVar2;
        int i;
        int i2;
        String str;
        j2d j2dVar3;
        j2d Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        fi7 fi7Var;
        m2d m2dVar;
        j2d j2dVar4;
        int i3;
        j2d j2dVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            M2();
        }
        m2d m2dVar2 = this.J2;
        String str12 = "";
        if (m2dVar2 != null && m2dVar2.Y() > 1) {
            this.x0.setRightIcon(2131232074);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            m2d m2dVar3 = this.J2;
            int T = m2dVar3.T();
            if (T >= 0 && T < m2dVar3.Y()) {
                j2dVar = m2dVar3.Z(T);
            } else {
                j2dVar = null;
            }
            int T2 = this.J2.T();
            int Y = this.J2.Y() + 1;
            ArrayList arrayList2 = this.C0;
            String str13 = ", ";
            String str14 = "\n";
            String str15 = "x";
            if (Y != arrayList2.size()) {
                this.B0.removeAllViews();
                arrayList2.clear();
                TextView textView = new TextView(this.I);
                textView.setText(xo6.M0(2131746014, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(16.0f), cn.M(9.0f), cn.M(16.0f), cn.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, mgf.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) xo6.M0(2131746016, null));
                        if (i5 == this.J2.l0 && j2dVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (yxa.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(j2dVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(j2dVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(j2dVar.b())).append((CharSequence) "p");
                            }
                            j2dVar4 = j2dVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(l8c.q1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            j2dVar5 = j2dVar4;
                        } else {
                            j2dVar4 = j2dVar;
                            i3 = T2;
                            j2dVar5 = null;
                        }
                    } else {
                        j2dVar4 = j2dVar;
                        i3 = T2;
                        j2d Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746013, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746023, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746025, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746028, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746018, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746019, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746020, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746021, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) xo6.M0(2131746026, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (yxa.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(l8c.q1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        j2dVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.y7);
                    if (yxa.N0 && j2dVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = j2dVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            l2d l2dVar = (l2d) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(l2dVar.m)) {
                                sb.append(l2dVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(cn.j0(l2dVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(cn.j0((long) l2dVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (l2dVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (l2dVar.b()) {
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
                    if (i5 == this.J2.l0) {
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
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    photoViewer.y(i10);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    photoViewer.y(i10);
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
                    j2dVar = j2dVar4;
                    i4 = -1;
                }
                j2dVar2 = j2dVar;
                i = T2;
                l8 l8Var = new l8(l8c.B8, this.z2, this.I);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.B0.addView(l8Var, mgf.o(-1, 8));
            } else {
                j2dVar2 = j2dVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.J2.Y()) {
                    int i11 = i10 + 1;
                    c8 c8Var = (c8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) xo6.M0(2131746016, null));
                        if (i10 == this.J2.l0 && j2dVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (yxa.N0) {
                                j2dVar3 = j2dVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(j2dVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(j2dVar3.c));
                            } else {
                                j2dVar3 = j2dVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(j2dVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.q1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = j2dVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            j2dVar3 = j2dVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        j2dVar3 = j2dVar2;
                        Z = this.J2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746013, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746023, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746025, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746028, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746018, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746019, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746020, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746021, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) xo6.M0(2131746026, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (yxa.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(l8c.q1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (yxa.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            l2d l2dVar2 = (l2d) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(l2dVar2.m)) {
                                sb3.append(l2dVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(cn.j0(l2dVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(cn.j0((long) l2dVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (l2dVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (l2dVar2.b()) {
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
                    if (i10 == this.J2.l0) {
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
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    photoViewer.y(i102);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    photoViewer.y(i102);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    j2dVar2 = j2dVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            j2d j2dVar6 = j2dVar2;
            if (j2dVar6 != null) {
                if (j2dVar6.b() >= 2000) {
                    str12 = xo6.M0(2131746022, null);
                } else if (j2dVar6.b() >= 1000) {
                    str12 = xo6.M0(2131746027, null);
                } else if (j2dVar6.b() >= 700) {
                    str12 = xo6.M0(2131746017, null);
                } else {
                    str12 = j2dVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            xs8 xs8Var = this.v3;
            if (xs8Var != null && (fi7Var = this.V4) != null && (m2dVar = this.J2) != null) {
                xs8Var.c(fi7Var, m2dVar);
            }
            if (this.x7 != i) {
                try {
                    hq.b(0);
                    if (bm2.Q().U()) {
                        bm2.Q().a0(k0());
                    }
                    m2d m2dVar4 = this.J2;
                    if (m2dVar4 != null) {
                        hq.z(m2dVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            return;
        }
        this.B0.setVisibility(8);
        this.M0.setVisibility(0);
        this.x0.setRightIcon(0);
        this.A0.g.t("", true, true);
        this.x7 = -1;
    }

    public final void P() {
        jf6 jf6Var = this.v7;
        if (jf6Var != null) {
            jf6Var.a();
            this.v7 = null;
        }
        jf6 jf6Var2 = this.f2;
        if (jf6Var2 != null) {
            jf6Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                b1();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void P1(int i, ke8 ke8Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (ke8Var != null) {
            ke8Var.a();
            ke8Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    z = a27Var.b;
                    str = a27Var.j;
                    arrayList = a27Var.p;
                } else {
                    if (obj instanceof e27) {
                        e27 e27Var = (e27) obj;
                        str = e27Var.j;
                        arrayList = e27Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                ke8Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ke8Var.b(arrayList, z, false, z2);
                if (str != null) {
                    ke8Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(ke8Var.a);
                    ke8Var.d = bitmapDrawable;
                    ke8Var.setBackground(bitmapDrawable);
                    return;
                }
                ke8Var.a = null;
                ke8Var.d = null;
                ke8Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        long j;
        int G;
        fi7 fi7Var;
        cu8 cu8Var = this.d;
        if (cu8Var != null) {
            int G2 = cu8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.W0 != null) {
                cu8 cu8Var2 = this.d;
                long j2 = 0;
                if (cu8Var2 != null) {
                    j = cu8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (fi7Var = this.V4) != null) {
                    j = fi7.E0(fi7Var.k);
                }
                qo3 qo3Var = this.W0;
                cu8 cu8Var3 = this.d;
                if (cu8Var3 == null || !cu8Var3.p() || this.d.v()) {
                    j2 = pq7.v1(this.X).P1(j);
                }
                cu8 cu8Var4 = this.d;
                if (cu8Var4 == null) {
                    G = 1;
                } else {
                    G = cu8Var4.G();
                }
                qo3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void Q(android.graphics.Canvas r50, defpackage.xo0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, xo0, int, int, boolean, boolean, boolean):void");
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
        HashMap hashMap = this.O0;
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new tq8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new f57(this, z, view, (byte) 13)).start();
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
        int[] iArr = this.p3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.q3;
        Arrays.fill(iArr2, 0);
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            long max = Math.max(0L, m2dVar.S());
            long max2 = Math.max(0L, this.J2.U());
            if (!this.L8 && this.b8.getVisibility() == 0) {
                max2 = (this.c8.getRightProgress() - this.c8.getLeftProgress()) * ((float) max2);
                max = ((float) max) - (this.c8.getLeftProgress() * ((float) max2));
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
            lt8 lt8Var = this.j0;
            if (lt8Var != null && lt8Var.y) {
                long max3 = Math.max(0, lt8Var.getCurrentPosition());
                long max4 = Math.max(0, this.j0.getVideoDuration());
                if (!this.L8 && this.b8.getVisibility() == 0) {
                    max4 = (this.c8.getRightProgress() - this.c8.getLeftProgress()) * ((float) max4);
                    max3 = ((float) max3) - (this.c8.getLeftProgress() * ((float) max4));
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
        this.r3.l(X + " / " + X2, false);
        if (!Objects.equals(this.m3, X2)) {
            this.m3 = X2;
            this.l3.requestLayout();
        }
    }

    public final void S(Canvas canvas) {
        boolean z;
        float e;
        int i;
        if (this.U4) {
            if (!yxa.X) {
                e = 1.0f;
            } else {
                byte b = this.p4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                e = this.O8.e(z);
            }
            if (e <= 0.0f) {
                return;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (cn.m * 1.5f));
            int height = this.T0.getHeight() + cn.n;
            if (this.Y1.getVisibility() == 0) {
                i = cn.M(20.0f) + (this.Y1.getEditTextHeightClosedKeyboard() / 2);
            } else {
                i = 0;
            }
            int i2 = height + i;
            if (this.Q7 == null) {
                this.Q7 = new Path();
                Paint paint = new Paint(1);
                this.R7 = paint;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint.setXfermode(new PorterDuffXfermode(mode));
                Paint paint2 = new Paint(1);
                this.S7 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(mode));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.T7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
                this.U7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
                this.V7 = new Matrix();
                this.W7 = new Matrix();
                this.R7.setShader(this.T7);
                this.S7.setShader(this.U7);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, this.i0.getWidth(), this.i0.getHeight() + cn.n, (int) (e * (this.P0.getAlpha() - 127) * 2.007874f), 31);
            this.Q7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.Q7.addRect(0.0f, 0.0f, this.i0.getWidth(), f, direction);
            this.Q7.addRect(0.0f, (this.i0.getHeight() + cn.n) - i2, this.i0.getWidth(), this.i0.getHeight() + cn.n, direction);
            canvas.clipPath(this.Q7);
            canvas.drawColor(-16777216);
            Q(canvas, this.g0, 0, 0, true, true, false);
            canvas.save();
            this.V7.reset();
            this.V7.postScale(1.0f, f / 16.0f);
            this.T7.setLocalMatrix(this.V7);
            this.R7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.i0.getWidth(), f, this.R7);
            this.W7.reset();
            this.W7.postScale(1.0f, i2 / 16.0f);
            this.W7.postTranslate(0.0f, (this.i0.getHeight() - i2) + cn.n);
            this.U7.setLocalMatrix(this.W7);
            this.S7.setAlpha(187);
            canvas.drawRect(0.0f, (this.i0.getHeight() + cn.n) - i2, this.i0.getWidth(), this.i0.getHeight() + cn.n, this.S7);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void S1(View view, boolean z, boolean z2) {
        R1(1.0f, view, z, z2);
    }

    public final void S2() {
        int i;
        u2d u2dVar = this.t3;
        if (u2dVar.f) {
            i = u2dVar.d;
        } else {
            i = u2dVar.b;
        }
        int M = (cn.M(2.0f) + ((u2d.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = cn.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - cn.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        xs8 xs8Var = this.v3;
        if (M < M2) {
            xs8Var.setPivotX(Utilities.i((xs8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            xs8Var.setPivotX(Utilities.i((xs8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            xs8Var.setPivotX(xs8Var.getMeasuredWidth() / 2.0f);
        }
        this.v3.setTranslationX(M);
    }

    public final void T(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.T(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void T1(boolean z, boolean z2) {
        if (this.v0.getVisibility() != 0) {
            this.A0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.x1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.x1 - 1.0f) == 0.001f ? 0 : -1));
            ul2 ul2Var = this.A0;
            if (i < 0) {
                ul2Var.f.t("", z, true);
            } else {
                ul2Var.f.t(j8b.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        z8c z8cVar = this.M0;
        float f = this.x1;
        c8[] c8VarArr = (c8[]) z8cVar.b;
        for (int i2 = 0; i2 < c8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                c8VarArr[i2].d(-9718023, -9718023);
            } else {
                c8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void T2() {
        int q;
        if (this.j8 > 0) {
            if (this.i8 >= this.j8) {
                this.i8 = this.j8 - 1;
            }
            if (this.g2 == 1) {
                float max = Math.max(800.0f / this.m8, 800.0f / this.n8);
                this.o8 = Math.round((this.m8 * max) / 2.0f) << 1;
                this.p8 = Math.round((this.n8 * max) / 2.0f) << 1;
            } else {
                Size i = i();
                this.o8 = i.getWidth();
                this.p8 = i.getHeight();
            }
            if (this.q8 != 0) {
                if (this.g2 == 1) {
                    this.q8 = 1560000;
                    q = this.q8;
                } else if (this.o8 == this.m8 && this.p8 == this.n8) {
                    this.q8 = this.r8;
                    q = MediaController.q(this.o8, this.p8, this.q8, false);
                } else {
                    this.q8 = MediaController.O(this.n8, this.m8, this.r8, this.p8, this.o8);
                    q = MediaController.q(this.o8, this.p8, this.q8, false);
                }
                this.B8 = ((q / 8) * this.s8) / 1000.0f;
            }
        }
    }

    public final boolean U0() {
        if (this.L4 && V0() && this.g2 != 1) {
            return true;
        }
        return false;
    }

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, h8c h8cVar) {
        boolean z;
        jf6 jf6Var = this.v7;
        if (jf6Var != null) {
            jf6Var.a();
            this.v7 = null;
        }
        this.v7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        l8c.H(parentActivity, false);
        this.z2 = h8cVar;
        this.o4 = eVar;
        int i = hwc.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        ms8 ms8Var = this.Y1;
        if (ms8Var != null) {
            ms8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        ns8 ns8Var = this.Z1;
        if (ns8Var != null) {
            ns8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        bnb bnbVar = this.r5;
        if (bnbVar != null) {
            bnbVar.setCurrentAccount(this.X);
        }
        if (this.H != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.H = parentActivity;
            this.I = new ContextThemeWrapper(this.H, 2131755318);
            this.C1 = ViewConfiguration.get(this.H).getScaledTouchSlop();
            if (i9 == null) {
                i9 = new Drawable[]{this.H.getDrawable(2131231012), this.H.getDrawable(2131230935), this.H.getDrawable(2131231645)};
            }
            this.X6 = new Scroller(parentActivity);
            z zVar = new z(this, parentActivity);
            this.k0 = zVar;
            zVar.setBackground(this.P0);
            this.k0.setFocusable(false);
            ClippingImageView clippingImageView = new ClippingImageView(parentActivity);
            this.l0 = clippingImageView;
            clippingImageView.R = this.m4;
            clippingImageView.O = false;
            clippingImageView.Q = false;
            this.k0.addView(clippingImageView, mgf.c(40.0f, 40));
            yt8 yt8Var = new yt8(this, parentActivity, parentActivity);
            this.i0 = yt8Var;
            yt8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.e4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.i0);
            }
            this.i0.setClipChildren(true);
            this.i0.setClipToPadding(true);
            this.k0.setClipChildren(false);
            this.k0.setClipToPadding(false);
            to0 to0Var = new to0(this.i0);
            this.f0 = to0Var;
            to0Var.a = true;
            this.b0 = new tr8(this);
            this.e0 = new hq9();
            this.d0 = new hq9();
            tr8 tr8Var = this.b0;
            ko0 ko0Var = new ko0(tr8Var, tr8Var, tr8Var);
            this.c0 = ko0Var;
            ko0Var.e(new c6d(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new xo0(this.f0, this.i0);
            this.k0.addView(this.i0, mgf.e(-1, -1, 51));
            yt8 yt8Var2 = this.i0;
            cr8 cr8Var = new cr8(this);
            WeakHashMap weakHashMap = m4d.a;
            e4d.i(yt8Var2, cr8Var);
            this.i0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.h0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            cn.m(layoutParams);
            this.h0.flags = -2147286784;
            ke8 ke8Var = new ke8(this.H);
            this.A4 = ke8Var;
            ke8Var.setVideoPosition(new cr8(this));
            this.i0.addView(this.A4, mgf.c(-2.0f, -2));
            ke8 ke8Var2 = new ke8(this.H);
            this.B4 = ke8Var2;
            this.i0.addView(ke8Var2, mgf.c(-2.0f, -2));
            ke8 ke8Var3 = new ke8(this.H);
            this.C4 = ke8Var3;
            this.i0.addView(ke8Var3, mgf.c(-2.0f, -2));
            p40 p40Var = new p40((byte) 2, parentActivity, this);
            this.J = p40Var;
            p40Var.setOverlayTitleAnimation(true);
            this.J.setTitleColor(-1);
            this.J.setSubtitleColor(-1);
            this.J.setBackgroundColor(2130706432);
            this.J.setOccupyStatusBar(!this.s);
            this.J.K(1090519039, false);
            this.J.L(-1, false);
            this.J.setBackButtonImage(2131231249);
            ImageView backButton = this.J.getBackButton();
            this.K = backButton;
            this.L = backButton.getBackground();
            this.M = null;
            bu8 bu8Var = new bu8(parentActivity);
            this.Q = bu8Var;
            this.J.addView(bu8Var, mgf.e(-1, -1, 119));
            this.i0.addView(this.J, mgf.c(-2.0f, -1));
            au8 au8Var = new au8(parentActivity);
            this.R = au8Var;
            this.i0.addView(au8Var, mgf.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new ds8(this, h8cVar));
            s6 y = this.J.y();
            this.E0 = y;
            y.setOnLayoutListener(new vq8(this, (byte) 19));
            t7 a = this.E0.a(26, 2131231798);
            this.I0 = a;
            a.setContentDescription(xo6.L0(2131751521));
            anf.a(this.I0);
            S1(this.I0, false, false);
            t7 a2 = this.E0.a(11, 2131232232);
            this.H0 = a2;
            a2.setContentDescription(xo6.L0(2131748315));
            t7 a3 = this.E0.a(18, 2131232195);
            this.G0 = a3;
            a3.setContentDescription(xo6.L0(2131754805));
            t7 a4 = this.E0.a(4, 2131232196);
            this.F0 = a4;
            a4.setContentDescription(xo6.L0(2131750505));
            s6 s6Var = this.E0;
            ul2 ul2Var = new ul2(this.I, 2131232837, new cb3());
            this.A0 = ul2Var;
            t7 c = s6Var.c(1, ul2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(cn.M(3.0f));
            x7 x7Var = new x7(this.I, h8cVar);
            this.v0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(cn.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(xo6.L0(2131743030));
            this.v0.setOnValueChange(new dr8(this, (byte) 1));
            this.t0.getPopupLayout().a(this.v0, mgf.o(-1, 44));
            l8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            z8c z8cVar = new z8c(this.I, new cr8(this));
            this.M0 = z8cVar;
            popupLayout.addView(z8cVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            c8 e = this.t0.e(22, 2131231926, xo6.L0(2131743031));
            this.w0 = e;
            e.setSelectorColor(268435455);
            h40 h40Var = new h40(this, this.I, (byte) 1);
            this.K0 = h40Var;
            try {
                h40Var.setRouteSelector(ng1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                tk4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                c8 e3 = this.t0.e(24, 2131231925, xo6.L0(2131743035));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, mgf.c(-1.0f, -1));
            }
            this.t0.I(-115203550);
            this.t0.setOnMenuDismiss(new br8(this, (byte) 9));
            t7 a6 = this.E0.a(0, 2131231762);
            this.s0 = a6;
            a6.setContentDescription(xo6.L0(2131754834));
            this.s0.setOnClickListener(new kr8(this, (byte) 4));
            this.s0.setOnMenuDismiss(new br8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new tl2(this.I, this.s0.getPopupLayout().getSwipeBack(), new cr8(this));
            c8 i2 = this.s0.i(2131232182, null, xo6.L0(2131745488), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new kr8(this, (byte) 5));
            l8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            this.s0.e(10, 2131232280, xo6.L0(2131747358)).d(-328966, -328966);
            c8 e4 = this.s0.e(6, 2131231927, xo6.L0(2131746783));
            e4.d(-328966, -328966);
            this.z0 = e4;
            cm6 cm6Var = new cm6(false);
            this.t7 = cm6Var;
            c8 f = this.s0.f(cm6Var, xo6.L0(2131743034), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232375);
            this.s7.setSubtext(xo6.L0(2131743033));
            this.s7.getRightIcon().setBackground(l8c.c0(536870911, 1));
            int i3 = (xo6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z2 = xo6.a0;
            rightIcon.setLayoutParams(mgf.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z3 = xo6.a0;
            FrameLayout.LayoutParams d = mgf.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = xo6.a0 ? cn.M(60.0f) : 0;
                    layoutParams2.rightMargin = xo6.a0 ? 0 : cn.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.s7.getRightIcon().setContentDescription(xo6.L0(2131744733));
            this.s7.getRightIcon().setOnClickListener(new kr8(this, (byte) 7));
            this.s0.u(126);
            c8 e5 = this.s0.e(3, 2131232234, xo6.L0(2131744900));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232185, xo6.L0(2131745489)).d(-328966, -328966);
            this.s0.e(5, 2131232239, xo6.L0(2131744895)).d(-328966, -328966);
            this.s0.e(25, 2131232397, xo6.L0(2131751627)).d(-328966, -328966);
            this.s0.e(21, 2131231889, xo6.L0(2131745822)).d(-328966, -328966);
            this.s0.e(127, 2131232131, xo6.L0(2131746823)).d(-328966, -328966);
            this.s0.e(23, 2131232348, xo6.L0(2131745771)).d(-328966, -328966);
            this.s0.e(9, 2131232380, xo6.L0(2131745012)).d(-328966, -328966);
            this.s0.e(13, 2131232397, xo6.L0(2131744881)).d(-328966, -328966);
            this.s0.e(14, 2131232281, xo6.L0(2131745095)).d(-328966, -328966);
            this.s0.e(19, 2131232423, xo6.L0(2131743402)).d(-328966, -328966);
            this.s0.e(20, 2131232423, xo6.L0(2131748943)).d(-328966, -328966);
            this.s0.e(7, 2131232123, xo6.L0(2131751521)).d(-328966, -328966);
            this.s0.e(8, 2131232102, xo6.L0(2131744289)).d(-328966, -328966);
            this.s0.I(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            T1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new es8(this));
            b6 b6Var = new b6(this.I, (byte) 24);
            this.m0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, mgf.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, mgf.a(-1.0f, this.o0 / cn.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            hq5 hq5Var = new hq5(this.I, cn.M(10.0f));
            this.p1 = hq5Var;
            this.i0.addView(hq5Var, mgf.e(-1, 68, 83));
            this.p1.setDelegate(new gs8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232233);
                this.B3[i6].setContentDescription(xo6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(l8c.d0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], mgf.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new kr8(this, (byte) 8));
            }
            this.U = new hs8(null, new cb3(), (byte) 0);
            ut8 ut8Var = new ut8(this.i0.getContext());
            this.U1 = ut8Var;
            ut8Var.setFactory(new br3(this, (byte) 3));
            this.U1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new is8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            il1 il1Var = new il1(this, this.I, h8cVar);
            this.b1 = il1Var;
            il1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(cn.M(54.0f));
            this.b1.setBackgroundResource(2131231012);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, mgf.e(64, 64, 17));
            I();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, h8cVar);
            this.a8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.a8.setBackgroundResource(2131231012);
            this.a8.setVisibility(4);
            this.i0.addView(this.a8, mgf.e(54, 54, 17));
            ve2 ve2Var = new ve2(this.H, (byte) 3);
            this.Z7 = ve2Var;
            ve2Var.setBackgroundColor(2130706432);
            this.Z7.b();
            this.Z7.setTranslationY(cn.M(120.0f));
            ((TextView) this.Z7.b).setText(xo6.M0(2131751277, "Done").toUpperCase());
            int i10 = l8c.ig;
            n9c.X((TextView) this.Z7.b, i10, h8cVar);
            this.i0.addView(this.Z7, mgf.e(-1, 48, 83));
            ((TextView) this.Z7.d).setOnClickListener(new wq8(this, (byte) 2));
            ((TextView) this.Z7.b).setOnClickListener(new wq8(this, (byte) 3));
            t0d t0dVar = new t0d(false);
            this.D1 = t0dVar;
            t0dVar.n = new oo4(this, (byte) 27);
            yt8 yt8Var3 = this.i0;
            Objects.requireNonNull(yt8Var3);
            this.E1 = new lha(new aq8(yt8Var3, (byte) 1), false);
            eu8 eu8Var = new eu8(this.H, this);
            this.Y7 = eu8Var;
            eu8Var.setTranslationY(cn.M(120.0f));
            this.Y7.setVisibility(4);
            this.Y7.setBackgroundColor(2130706432);
            this.i0.addView(this.Y7, mgf.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            ir0 ir0Var = new ir0(this, this.I);
            this.T0 = ir0Var;
            this.i0.addView(ir0Var, mgf.e(-1, -2, 83));
            TextView textView = new TextView(this.i0.getContext());
            this.p0 = textView;
            textView.setTextSize(1, 15.0f);
            this.p0.setTypeface(cn.o());
            this.p0.setSingleLine(true);
            this.p0.setMaxLines(1);
            TextView textView2 = this.p0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.p0.setTextColor(-1);
            this.p0.setGravity(3);
            this.T0.addView(this.p0, mgf.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, mgf.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i11 = l8c.xi;
            n9c.R(textView4, d8c.e(z0(i11), 6.0f), n9c.M(i11), n9c.e(i11), h8cVar);
            TextView textView5 = this.r0;
            int i12 = l8c.Bi;
            n9c.X(textView5, i12, h8cVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(xo6.M0(2131745094, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(cn.o());
            this.r0.setOnClickListener(new wq8(this, (byte) 7));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, mgf.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            js8 js8Var = new js8(this.H, this);
            this.c8 = js8Var;
            js8Var.setTimeHintContainer(this.i0);
            this.c8.setDelegate(new s11(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.b8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.b8.addView(this.c8, mgf.e(-1, 54, 83));
            n2(false, false);
            this.i0.addView(this.b8, mgf.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.I0;
            if (t7Var != null) {
                io0 a8 = this.c0.a(t7Var);
                a8.q(fie.i(h8cVar));
                a8.s(cn.M(20.0f));
                a8.r(cn.M(7.0f));
                t7Var.setBackground(vn0.e(a8, cn.M(54.0f), cn.M(54.0f)));
            }
            ?? g04Var = new g04(this.H, xo6.L0(2131751131));
            this.k1 = g04Var;
            io0 a9 = this.c0.a(g04Var);
            a9.q(fie.i(h8cVar));
            g04Var.setBlurredBackgroundDrawable(a9);
            anf.a(this.k1);
            this.k1.setOnClickListener(new wq8(this, (byte) 8));
            this.i0.addView(this.k1, mgf.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            ju8 ju8Var = new ju8(this.H, h8cVar, this.f0);
            this.s5 = ju8Var;
            g04 g04Var2 = ju8Var.c;
            io0 a10 = this.c0.a(g04Var2);
            a10.q(fie.i(h8cVar));
            g04Var2.setBlurredBackgroundDrawable(a10);
            anf.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new vq8(this, (byte) 13));
            this.i0.addView(this.s5, mgf.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new wq8(this, (byte) 10));
            this.s5.setOnGalleryImage(new br8(this, (byte) 4));
            e7 e7Var = new e7((byte) 3, this.H, this);
            this.i1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.i1;
            tx7 tx7Var = new tx7(this.H);
            this.h1 = tx7Var;
            e7Var2.setImageDrawable(tx7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.i1;
            io0 a11 = this.c0.a(e7Var3);
            a11.q(fie.i(null));
            a11.r(cn.M(4.0f));
            a11.s(cn.M(16.0f));
            e7Var3.setBackground(a11);
            anf.a(this.i1);
            this.i0.addView(this.i1, mgf.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new wq8(this, (byte) 11));
            bn6 bn6Var = new bn6(this.i0.getContext());
            this.j1 = bn6Var;
            bn6Var.setOnClickListener(new wq8(this, (byte) 12));
            this.i0.addView(this.j1, mgf.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            z zVar2 = this.k0;
            yt8 yt8Var4 = this.i0;
            ms8 ms8Var2 = new ms8(this, context, zVar2, yt8Var4, yt8Var4, h8cVar, this.f0, new vq8(this, (byte) 18));
            this.Y1 = ms8Var2;
            ms8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new br8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new br8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new wq8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.I;
            z zVar3 = this.k0;
            yt8 yt8Var5 = this.i0;
            ns8 ns8Var2 = new ns8(this, contextThemeWrapper, zVar3, yt8Var5, yt8Var5, h8cVar, this.f0, new vq8(this, (byte) 18));
            this.Z1 = ns8Var2;
            ns8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new br8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new br8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new wq8(this, (byte) 14));
            os8 os8Var = new os8(this, this.I);
            this.u5 = os8Var;
            os8Var.setVisibility(8);
            this.i0.addView(this.u5, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            bnb bnbVar2 = new bnb(this.I, h8cVar);
            this.r5 = bnbVar2;
            bnbVar2.setCurrentAccount(this.X);
            yt8 yt8Var6 = this.i0;
            yt8Var6.addView(this.r5, yt8Var6.indexOfChild(this.J) - 1, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            qt8 qt8Var = new qt8(this);
            this.v5 = qt8Var;
            qt8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new wq8(this, (byte) 15));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, mgf.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            qt8 qt8Var2 = new qt8(this);
            this.x5 = qt8Var2;
            qt8Var2.v0 = true;
            qt8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new wq8(this, (byte) 16));
            this.w5.addView(this.x5, mgf.o(-2, 36));
            this.w5.addView(new Space(this.H), mgf.o(12, -1));
            qt8 qt8Var3 = new qt8(this);
            this.y5 = qt8Var3;
            qt8Var3.v0 = true;
            qt8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new wq8(this, (byte) 17));
            this.w5.addView(this.y5, mgf.o(-2, 36));
            this.i0.addView(this.w5, mgf.e(-2, 36, 17));
            qt8 qt8Var4 = new qt8(this);
            this.z5 = qt8Var4;
            qt8Var4.setUndoState(false);
            this.z5.setRad(18);
            qt8 qt8Var5 = this.z5;
            qt8Var5.v0 = true;
            qt8Var5.setOnClickListener(new wq8(this, (byte) 18));
            this.i0.addView(this.z5, mgf.e(-2, 36, 17));
            qt8 qt8Var6 = new qt8(this);
            this.A5 = qt8Var6;
            qt8Var6.setOutlineState(false);
            this.A5.setRad(18);
            qt8 qt8Var7 = this.A5;
            qt8Var7.v0 = true;
            qt8Var7.setOnClickListener(new wq8(this, (byte) 19));
            this.i0.addView(this.A5, mgf.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            if6 if6Var = new if6((byte) 11, this.H, this);
            this.b2 = if6Var;
            if6Var.addView(this.Y1, mgf.e(-1, -1, 83));
            this.i0.addView(this.b2, mgf.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, mgf.e(-1, -1, 51));
            this.i0.addView(this.c2, mgf.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, mgf.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, mgf.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.d8 = textView6;
            textView6.setSingleLine(true);
            this.d8.setVisibility(8);
            this.d8.setText(xo6.M0(2131752056, "ChooseCover"));
            this.d8.setGravity(1);
            this.d8.setTextSize(1, 14.0f);
            this.d8.setTextColor(-7566196);
            this.i0.addView(this.d8, mgf.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            qo3 qo3Var = new qo3(this, this.H, h8cVar);
            this.W0 = qo3Var;
            int M = cn.M(52.0f);
            int M2 = cn.M(38.0f);
            qo3Var.O = M;
            qo3Var.P = M2;
            qo3 qo3Var2 = this.W0;
            qo3Var2.w0 = true;
            io0 a12 = this.c0.a(qo3Var2);
            a12.q(fie.i(h8cVar));
            qo3Var2.setBlurredBackgroundDrawable(a12);
            this.i0.addView(this.W0, mgf.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(xo6.M0(2131745193, "Send"));
            anf.a(this.W0);
            this.W0.setOnClickListener(new wq8(this, (byte) 20));
            this.W0.setOnLongClickListener(new av(this, (byte) 11));
            bl5 bl5Var = new bl5(this.H);
            this.X0 = bl5Var;
            LinearLayout linearLayout3 = bl5Var.b;
            io0 a13 = this.c0.a(linearLayout3);
            a13.q(fie.i(h8cVar));
            a13.s(cn.M(18.0f));
            a13.r(cn.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.X0.c;
            io0 a14 = this.c0.a(linearLayout4);
            a14.q(fie.i(h8cVar));
            a14.s(cn.M(18.0f));
            a14.r(cn.M(7.0f));
            linearLayout4.setBackground(a14);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new wq8(this, (byte) 21));
            this.X0.c.setOnClickListener(new wq8(this, (byte) 22));
            this.i0.addView(this.X0, mgf.e(-1, 56, 80));
            z8c z8cVar2 = new z8c((byte) 9, this.H, this);
            this.L0 = z8cVar2;
            z8cVar2.setOrientation(0);
            this.L0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
            z8c z8cVar3 = this.L0;
            io0 a15 = this.c0.a(z8cVar3);
            a15.q(fie.i(h8cVar));
            a15.r(cn.M(2.0f));
            a15.s(cn.M(22.0f));
            z8cVar3.setBackground(a15);
            this.T0.addView(this.L0, mgf.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231742);
            ImageView imageView2 = this.d1;
            int M3 = cn.M(4.0f);
            int M4 = cn.M(6.0f);
            imageView2.setBackground(l8c.U(cn.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, mgf.o(48, 48));
            this.d1.setOnClickListener(new wq8(this, (byte) 23));
            this.d1.setContentDescription(xo6.M0(2131751621, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232297);
            ImageView imageView4 = this.f1;
            int M5 = cn.M(4.0f);
            int M6 = cn.M(6.0f);
            imageView4.setBackground(l8c.U(cn.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, mgf.o(48, 48));
            this.f1.setOnClickListener(new wq8(this, (byte) 24));
            this.f1.setContentDescription(xo6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231755);
            ImageView imageView6 = this.e1;
            int M7 = cn.M(4.0f);
            int M8 = cn.M(6.0f);
            imageView6.setBackground(l8c.U(cn.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, mgf.o(48, 48));
            this.e1.setOnClickListener(new wq8(this, (byte) 25));
            this.e1.setContentDescription(xo6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231752);
            ImageView imageView8 = this.c1;
            int M9 = cn.M(4.0f);
            int M10 = cn.M(6.0f);
            imageView8.setBackground(l8c.U(cn.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, mgf.o(48, 48));
            this.c1.setOnClickListener(new wq8(this, (byte) 26));
            this.c1.setContentDescription(xo6.M0(2131754805, "AccDescrPhotoEditor"));
            h0d h0dVar = new h0d(this.H);
            this.n1 = h0dVar;
            h0dVar.setTag(1);
            h0d h0dVar2 = this.n1;
            int M11 = cn.M(4.0f);
            int M12 = cn.M(6.0f);
            h0dVar2.setBackground(l8c.U(cn.M(22.0f), 285212671, M11, M12, M11, M12));
            this.i8 = F1();
            this.n1.a(Math.min(this.o8, this.p8), this.u8 && this.j8 > 1, this.r);
            this.n1.setContentDescription(xo6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, mgf.o(48, 48));
            this.n1.setOnClickListener(new r46(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231769);
            ImageView imageView10 = this.g1;
            int M13 = cn.M(4.0f);
            int M14 = cn.M(6.0f);
            imageView10.setBackground(l8c.U(cn.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, mgf.o(48, 48));
            this.g1.setOnClickListener(new wq8(this, (byte) 27));
            this.g1.setContentDescription(xo6.M0(2131754806, "AccDescrPhotoAdjust"));
            ve2 ve2Var2 = new ve2(this.I, (byte) 3);
            this.Y0 = ve2Var2;
            ve2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, mgf.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new wq8(this, (byte) 28));
            ((TextView) this.Y0.b).setOnClickListener(new wq8(this, (byte) 29));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(l8c.c0(-12763843, 0));
            this.Z0.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
            this.Z0.setText(xo6.L0(2131751619).toUpperCase());
            this.Z0.setTypeface(cn.o());
            this.Y0.addView(this.Z0, mgf.e(-2, -1, 49));
            this.Z0.setOnClickListener(new kr8(this, (byte) 0));
            p45 p45Var = new p45(this.i0.getContext(), this);
            this.t6 = p45Var;
            p45Var.v = false;
            this.u6 = true;
            p45Var.h = this;
            cr8 cr8Var2 = new cr8(this);
            this.E4.o0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = cr8Var2;
            this.D4.o0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = cr8Var2;
            this.F4.o0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = cr8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232723);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(cn.M(1.0f));
            this.R0.c(z0(i10), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, mgf.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += cn.m;
            }
            this.R0.setOnClickListener(new kr8(this, (byte) 1));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, mgf.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += cn.m;
            }
            this.S0.setOnClickListener(new kr8(this, (byte) 2));
            hu8 hu8Var = new hu8(this.H);
            this.s1 = hu8Var;
            hu8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new au((byte) 11, 0, true));
            hu8 hu8Var2 = this.s1;
            ta2 ta2Var = new ta2(this, this.H, (byte) 12);
            this.t1 = ta2Var;
            hu8Var2.setAdapter(ta2Var);
            this.i0.addView(this.s1, mgf.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new ep4(this, (byte) 21));
            UndoView undoView = new UndoView(this.I, null, false, h8cVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(cn.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (cn.E1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(xo6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new kr8(this, (byte) 3));
                this.i0.addView(this.W3, mgf.e(64, 64, 17));
            }
            n9c.R(this.r0, d8c.e(z0(i11), 6.0f), n9c.M(i11), n9c.e(i11), h8cVar);
            n9c.X(this.r0, i12, h8cVar);
            hs8 hs8Var = this.U;
            hs8Var.j0 = true;
            hs8Var.h0 = false;
            x6c m = hs8Var.m(this.k0.getContext());
            cn.F2(m);
            this.i0.addView(m);
            this.U.Q(this.i0);
            this.U.P();
            this.a.a(false, false);
            return;
        }
        H2();
    }

    public final boolean U2() {
        k06 k06Var = this.s2;
        if (k06Var != null && k06Var.d && !k06Var.e) {
            return true;
        }
        return false;
    }

    public final void V(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.c cVar) {
        float f;
        this.E7 = document;
        this.D7 = document2;
        this.F7 = z;
        this.G7 = false;
        this.H7 = cVar;
        this.d6 = 0.0f;
        this.h6 = 0.0f;
        if (this.r5 != null) {
            qt8 qt8Var = this.A5;
            if (qt8Var != null) {
                qt8Var.m(false, false);
            }
            this.r5.c();
            ArrayList arrayList = this.t5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        if (this.E7 != null) {
            ArrayList arrayList2 = this.t5;
            if (arrayList2 == null) {
                this.t5 = new ArrayList();
            } else {
                arrayList2.clear();
            }
            TLRPC.Document document3 = this.E7;
            int i = this.X;
            ArrayList arrayList3 = null;
            if (document3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size = document3.attributes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                        TLRPC.TL_messages_stickerSet o0 = x57.e0(i).o0(documentAttribute.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = o0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && u24.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && u24.g(documentAttribute.alt) != null) {
                                arrayList4.add(documentAttribute.alt);
                            }
                        }
                        arrayList3 = arrayList4;
                        break;
                    }
                }
            }
            if (arrayList3 != null) {
                this.t5.addAll(arrayList3);
            }
        }
        qt8 qt8Var2 = this.v5;
        if (qt8Var2 != null) {
            qt8Var2.setCutOutState(false);
        }
        l2(true, false);
        ImageView imageView = this.g1;
        if (imageView != null) {
            if (this.F7) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            imageView.setAlpha(f);
        }
    }

    public final boolean V0() {
        if (this.g2 != 11) {
            int i = this.R4;
            if (i >= 0 && i < this.j7.size()) {
                cu8 cu8Var = this.d;
                if (cu8Var != null && !cu8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof a27) {
                    return ((a27) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void V1(a52 a52Var) {
        this.e2 = a52Var;
        jf6 jf6Var = this.f2;
        if (jf6Var != null) {
            jf6Var.a();
            this.f2 = null;
        }
        if (a52Var != null) {
            xyc xycVar = a52Var.V;
            xyc xycVar2 = xycVar;
            if (xycVar == null) {
                Window window = a52Var.getWindow();
                ?? obj = new Object();
                obj.c = new red(new WeakReference(window), (byte) 8);
                a52Var.V = obj;
                xycVar2 = obj;
            }
            this.f2 = new jf6(xycVar2);
        }
    }

    public final void W() {
        lv8 lv8Var = this.Z8;
        if (lv8Var != null && lv8Var.f()) {
            return;
        }
        this.Z8 = zh3.c().h(this.h9);
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        yx1 yx1Var;
        TLRPC.Chat chat;
        cu8 cu8Var = this.d;
        if (cu8Var != null) {
            if (cu8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (yx1Var = this.n4) != null && (chat = yx1Var.e) != null && !hh2.N(chat) && chat.slowmode_enabled) {
                    el.K(this.H, xo6.M0(2131744834, "Slowmode"), xo6.M0(2131744827, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, l0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                ta2 ta2Var = this.t1;
                if (w) {
                    ta2Var.i(D);
                    this.s1.E0(D);
                } else {
                    ta2Var.s(D);
                    if (D == 0) {
                        this.t1.g(0);
                    }
                }
            }
            P2();
        }
    }

    public final void X0() {
        WindowManager.LayoutParams layoutParams = this.h0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        this.k0.setFocusable(true);
        this.i0.setFocusable(true);
    }

    public final void X1() {
        float p = this.E4.p();
        float n = this.E4.n();
        if (p != 0.0f && n != 0.0f) {
            float i0 = i0(this.w4);
            float g0 = g0();
            float min = Math.min(g0 / n, i0 / p);
            float max = Math.max(i0 / ((int) (p * min)), g0 / ((int) (n * min)));
            this.c6 = max;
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
                tk4.g(th, true);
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
        Paint paint = j9;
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
            tk4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        bu8 bu8Var = this.Q;
        this.h4 = (String) charSequence;
        bu8Var.c(charSequence);
        u2(true, false);
    }

    public final int Z(int i) {
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return 0;
                }
            } else if (i != 5 && i != 4 && i != 3) {
                return cn.M(14.0f);
            } else {
                return 0;
            }
        }
        return cn.M(16.0f);
    }

    public final void Z0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(boolean):void");
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.o3 != z) {
            b6 b6Var = this.m0;
            if (z) {
                b6Var.setTag(1);
            } else {
                b6Var.setTag(null);
            }
            ValueAnimator valueAnimator = this.n3;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.o3 = z;
            float f = 0.0f;
            int i = 0;
            if (z2) {
                if (z) {
                    this.l3.setVisibility(0);
                }
                float alpha = this.l3.getAlpha();
                if (z) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
                ofFloat.setDuration(200L);
                ofFloat.addUpdateListener(new tq8(this, (byte) 0));
                ofFloat.addListener(new ct8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                iu8 iu8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                iu8Var.setVisibility(i);
                iu8 iu8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                iu8Var2.setAlpha(f);
            }
            if (this.o2 && this.m7 == null) {
                t7 t7Var = this.s0;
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
            if (i != 1 && (i != 0 || this.g2 != 1)) {
                if (i == 3 && this.P1 != null) {
                    int M2 = cn.M(8.0f);
                    if (!this.s) {
                        i2 = cn.m;
                    }
                    return this.P1.getAdditionalTop() + M2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    M = cn.M(14.0f);
                    if (!this.s) {
                        i2 = cn.m;
                    }
                }
            } else {
                M = cn.M(16.0f);
                if (!this.s) {
                    i2 = cn.m;
                }
            }
            return M + i2;
        }
        return 0;
    }

    public final void a1(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        zt8 zt8Var = this.m7;
        if (zt8Var != null) {
            if (zt8Var.a(i) || this.m7.e(i)) {
                boolean z = yxa.a;
                if (ol6.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (yxa.v0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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
        if (this.c6 == f && this.Z5 == f2 && this.a6 == f3) {
            return;
        }
        this.T6 = z;
        this.g6 = f;
        this.e6 = f2;
        this.f6 = f3;
        this.p6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f));
        this.r6.setInterpolator(this.v6);
        this.r6.setDuration(250L);
        this.r6.addListener(new us8(this, (byte) 7));
        this.r6.start();
    }

    public final int b0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.b0(boolean):int");
    }

    public final void b1() {
        Activity activity = this.H;
        if (activity instanceof LaunchActivity) {
            ((LaunchActivity) activity).d1.remove(this.w1);
        }
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if (eVar != null && eVar.getFragmentView() != null) {
            this.o6 = 1.0f;
            View fragmentView = this.o4.getFragmentView();
            fragmentView.setScaleX(1.0f);
            fragmentView.setScaleY(1.0f);
            a52 a52Var = this.e2;
            if (a52Var != null) {
                l00 l00Var = a52Var.b;
                l00Var.setScaleX(1.0f);
                l00Var.setScaleY(1.0f);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (W0() && this.d != null && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            CharSequence text = d0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.z7 && !TextUtils.equals(this.A7, text) && this.d.S(this.R4) != 0 && this.d.G() > 0) {
                this.z7 = false;
            }
            x57 e0 = x57.e0(this.X);
            yx1 yx1Var = this.n4;
            if (yx1Var != null && ((encryptedChat = yx1Var.h) == null || cn.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.A7 = charSequence;
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                a27Var.a = charSequence;
                a27Var.n = Z;
            } else if (obj instanceof e27) {
                e27 e27Var = (e27) obj;
                e27Var.I = charSequence;
                e27Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                W1();
            }
            cu8 cu8Var = this.d;
            if (cu8Var != null) {
                cu8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(du8 du8Var) {
        int i;
        if (!cn.S1() && du8Var != null && du8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            rza rzaVar = du8Var.m;
            clippingImageViewArr[1] = rzaVar;
            rzaVar.setAdditionalTranslationY(du8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void c1(ClickableSpan clickableSpan, TextView textView) {
        if (textView != null && (clickableSpan instanceof URLSpan)) {
            String url = ((URLSpan) clickableSpan).getURL();
            if (url.startsWith("video")) {
                if (this.J2 != null && this.V4 != null) {
                    int intValue = Utilities.z(url).intValue();
                    if (this.J2.U() == -9223372036854775807L) {
                        this.d3 = intValue / ((float) this.V4.P0());
                        return;
                    }
                    long j = intValue * 1000;
                    this.J2.o0(j);
                    this.t3.h(true, ((float) j) / ((float) this.J2.U()));
                    this.u3.invalidate();
                    return;
                }
                return;
            } else if (url.startsWith("#")) {
                if (this.H instanceof LaunchActivity) {
                    gq3 gq3Var = new gq3(null);
                    gq3Var.s2 = url;
                    ((LaunchActivity) this.H).v0(gq3Var, false, true);
                    C(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof ntc) || cn.H3(url))) {
                el.n0(this.n4, url, true, true);
                return;
            } else {
                clickableSpan.onClick(textView);
                return;
            }
        }
        clickableSpan.onClick(textView);
    }

    public final void c2(AlertDialog$Builder alertDialog$Builder) {
        if (this.H != null) {
            try {
                ef efVar = this.T1;
                if (efVar != null) {
                    efVar.dismiss();
                    this.T1 = null;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            try {
                ef o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new fr8(this, (byte) 0));
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
    }

    @Override
    public final void d() {
        F0();
    }

    public final xe1 d0() {
        cu8 cu8Var = this.d;
        if (cu8Var != null && cu8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
    }

    public final void d1(du8 du8Var) {
        if (this.y2) {
            x1(true);
        }
        fi7 fi7Var = this.V4;
        if (fi7Var != null && !fi7Var.P) {
            ok4.I(this.X).g(this.V4.I0());
        }
        this.e = false;
        this.f = false;
        this.k2 = false;
        this.u4 = true;
        this.V4 = null;
        this.a5 = null;
        this.b5 = null;
        this.c5 = null;
        this.d5 = null;
        this.k5 = null;
        this.g5 = null;
        this.u2 = null;
        VideoAds videoAds = this.W4;
        if (videoAds != null) {
            videoAds.stop();
            this.W4 = null;
        }
        if (this.l3 != null) {
            Z1(false, false);
        }
        gt8 gt8Var = this.X1;
        if (gt8Var != null) {
            gt8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        zz5 zz5Var = this.l5;
        if (zz5Var != null) {
            zz5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        jf6 jf6Var = this.f2;
        if (jf6Var != null) {
            jf6Var.a();
            this.f2 = null;
        }
        ho hoVar = this.n2;
        if (hoVar != null) {
            hoVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            is8 is8Var = this.a1[i];
            if (is8Var != null) {
                is8Var.d(-1, false, true);
            }
        }
        y1(0);
        js8 js8Var = this.c8;
        if (js8Var != null) {
            js8Var.a();
        }
        this.r1.d(0, false);
        this.E4.f0(null);
        this.H4.a();
        this.D4.f0(null);
        this.G4.a();
        this.F4.f0(null);
        this.I4.a();
        this.i0.post(new yq8(this, du8Var, (byte) 0));
        cu8 cu8Var = this.d;
        if (cu8Var != null) {
            cu8Var.F();
        }
        hq5 hq5Var = this.p1;
        hq5Var.d.clear();
        hq5Var.e.clear();
        hq5Var.c.clear();
        cu8 cu8Var2 = this.d;
        if (cu8Var2 != null) {
            cu8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.y8 = 0.0f;
        this.z8 = 1.0f;
        if (du8Var != null) {
            du8Var.a.u0(true, true);
        }
        yx1 yx1Var = this.n4;
        if (yx1Var != null) {
            yx1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.Q4;
        if (bitmap != null) {
            bitmap.recycle();
            this.Q4 = null;
        }
    }

    public final boolean d2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if ((eVar instanceof yx1) && hh2.V(((yx1) eVar).e)) {
            w51 f = new d61(frameLayout, this.z2).f(pq7.v1(this.X).r4.w1.f(), new lr8(this, (byte) 3));
            f.w = new lr8(this, (byte) 4);
            this.w7 = f.j();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r23, int r24, java.lang.Object... r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.w83 r31, defpackage.s17 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e(android.graphics.Canvas, int, int, int, int, float, w83, s17):void");
    }

    public final Bitmap.CompressFormat e0() {
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void e1(defpackage.fi7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.xz5 r24, defpackage.xz5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.du8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(fi7, org.telegram.tgnet.TLRPC$FileLocation, xz5, xz5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, du8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131747393, "OK"), null);
        fi7 fi7Var = this.V4;
        if (fi7Var != null && fi7.X4(fi7Var.k) && ok4.I(this.V4.K1).V(this.e5[0])) {
            efVar.X = xo6.M0(2131746765, null);
        } else {
            efVar.X = xo6.M0(2131746779, null);
        }
        c2(alertDialog$Builder);
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f():void");
    }

    public final int f0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (cn.n - this.w2.bottom) + cn.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.g2 != 1 && !z2) {
                measuredHeight += cn.m;
            }
        } else {
            measuredHeight = this.i0.getMeasuredHeight();
        }
        if ((i == 0 && this.g2 == 1) || i == 1) {
            additionalTop = cn.M(144.0f);
        } else if (i == 2) {
            additionalTop = cn.M(214.0f);
        } else if (i == 3) {
            additionalTop = this.P1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.P1.getAdditionalBottom() + cn.M(48.0f);
        } else {
            return measuredHeight;
        }
        return measuredHeight - additionalTop;
    }

    public final void f1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.H != null && this.o2) {
            try {
                fi7 fi7Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (fi7Var != null) {
                    boolean X4 = fi7.X4(fi7Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        ok4.I(this.X);
                        file = ok4.P(this.V4.k, false, true);
                    }
                    z2 = X4;
                } else if (this.c5 != null) {
                    ok4.I(this.X);
                    xz5 xz5Var = this.c5;
                    if (xz5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = xz5Var.f;
                    }
                    String o0 = o0(xz5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = ok4.M(tL_fileLocationToBeDeprecated, o0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        ok4.I(this.X);
                        xz5 xz5Var2 = this.c5;
                        if (xz5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = xz5Var2.f;
                        }
                        file = ok4.M(tL_fileLocationToBeDeprecated2, o0(xz5Var2), false, true);
                    }
                } else {
                    zt8 zt8Var = this.m7;
                    if (zt8Var != null) {
                        file = zt8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(ok4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        fi7 fi7Var2 = this.V4;
                        if (fi7Var2 != null) {
                            intent.setType(fi7Var2.x1());
                        } else {
                            intent.setType("image/jpeg");
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            Activity activity = this.H;
                            org.telegram.messenger.a.d();
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(activity, "org.telegram.messenger.beta.provider", file));
                            intent.setFlags(1);
                        } catch (Exception unused) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                    }
                    this.H.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void f2(final xe1 xe1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        cu8 cu8Var = this.d;
        if (cu8Var != null && cu8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = cn.M(f);
        float f3 = 1.0f;
        if (xe1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            xe1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            xe1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            xe1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            xe1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (xe1Var.getTag() == null) {
                if (xe1Var.getVisibility() != 0) {
                    xe1Var.setVisibility(0);
                    xe1Var.setAlpha(this.T0.getAlpha());
                    xe1Var.setTranslationY(f4);
                }
                xe1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        xe1 xe1Var2 = xe1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.i9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                xe1Var2.setAlpha(alpha2 * animatedFraction);
                                if (xe1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout = photoViewer.b8;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                float alpha3 = photoViewer.T0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                xe1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (xe1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout2 = photoViewer.b8;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(m93.h).start();
            }
        } else if (xe1Var.getTag() != null) {
            xe1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    xe1 xe1Var2 = xe1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.i9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            xe1Var2.setAlpha(alpha2 * animatedFraction);
                            if (xe1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout = photoViewer.b8;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            float alpha3 = photoViewer.T0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            xe1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (xe1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout2 = photoViewer.b8;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(m93.h).withEndAction(new ue1(xe1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        xe1Var.setTag(num);
    }

    public final void g(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g(android.graphics.Bitmap):void");
    }

    public final int g0() {
        return f0(this.w4, false);
    }

    public final boolean g1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g1(android.view.MotionEvent):boolean");
    }

    public final void g2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        cu8 cu8Var = this.d;
        boolean z5 = false;
        if (cu8Var != null && cu8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        ms8 ms8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(ms8Var, z4, z2, this.I7);
        ns8 ns8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        f2(ns8Var, z5, z2, this.J7);
    }

    public float getAnimationValue() {
        return this.n6;
    }

    public final void h(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        s17 s17Var;
        if (this.r6 != null) {
            f5 = cn.V1(0.0f, this.i6, this.n6);
            f = cn.V1(this.c6, this.g6, this.n6);
            f2 = cn.V1(this.d6, this.h6, this.n6);
            f3 = cn.V1(this.a6, this.f6, this.n6);
            f4 = cn.V1(this.Z5, this.e6, this.n6);
        } else {
            f = this.c6;
            f2 = this.d6;
            f3 = this.a6;
            f4 = this.Z5;
            if (this.p6 != 0) {
                f4 = this.e6;
                f3 = this.f6;
                f = this.g6;
            }
            f5 = 0.0f;
        }
        int i0 = i0(this.w4);
        int g0 = g0();
        canvas.translate(Z(this.w4), a0(this.w4));
        canvas.translate(f4, f3 + 0.0f);
        canvas.scale(f, f);
        canvas.rotate(f2);
        int p = this.E4.p();
        int n = this.E4.n();
        float f10 = i0;
        float f11 = p;
        float f12 = f10 / f11;
        float f13 = g0;
        float f14 = n;
        float f15 = f13 / f14;
        float min = Math.min(f12, f15);
        w83 w83Var = this.H1;
        int i = w83Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = w83Var.j;
        float f17 = w83Var.k;
        float f18 = p;
        float f19 = n;
        float f20 = f;
        float f21 = (int) ((((1.0f - f16) * 0.0f) + f16) * f18);
        float f22 = f10 / f21;
        float f23 = (int) ((((1.0f - f17) * 0.0f) + f17) * f19);
        if (f22 * f23 > f13) {
            f22 = f13 / f23;
        }
        int i2 = this.g2;
        float f24 = f22;
        vt8 vt8Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && vt8Var.c != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float z = rl4.z((f11 * f12) / f20, f25, 0.0f, f25);
            float z2 = rl4.z((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.g2 == 1 || w83Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                s17 s17Var2 = vt8Var.c;
                if (s17Var2 != null && s17Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                xt8 xt8Var = this.I2;
                if (xt8Var != null) {
                    xt8Var.setScaleX(this.F2.getScaleX());
                }
            }
            s17 s17Var3 = vt8Var.c;
            if (s17Var3 != null) {
                f6 = s17Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f24 / min) / rl4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(w83Var.d * f7, w83Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(xyb.C(w83Var.b, f18, min, f7), xyb.C(w83Var.c, f19, min, f7));
            float f27 = w83Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (s17Var = vt8Var.c) != null && s17Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, rl4.h(f9, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int h0() {
        return i0(this.w4);
    }

    public final void h1() {
        Activity activity;
        if (!cn.J1(this.H)) {
            if (!cn.E && (Build.VERSION.SDK_INT < 24 || (activity = this.H) == null || !activity.isInMultiWindowMode())) {
                if (this.J2 != null) {
                    if (!this.S3) {
                        return;
                    }
                } else {
                    lt8 lt8Var = this.j0;
                    if (lt8Var == null || !lt8Var.y || !lt8Var.K) {
                        return;
                    }
                }
                q1();
                return;
            }
            tk4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void h2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h2(boolean, boolean):void");
    }

    public final Size i() {
        float f;
        int i;
        int round;
        int round2;
        if (this.j8 == 1) {
            return new Size(this.m8, this.n8);
        }
        int i2 = this.i8;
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
        if (this.m8 > this.n8) {
            i = this.m8;
        } else {
            i = this.n8;
        }
        float f2 = f / i;
        if (this.i8 == this.j8 - 1 && f2 >= 1.0f) {
            round2 = this.m8;
            round = this.n8;
        } else {
            round = Math.round((this.n8 * f2) / 2.0f) << 1;
            round2 = Math.round((this.m8 * f2) / 2.0f) << 1;
        }
        int i3 = round2 % 4;
        if (i3 != 0 || round % 4 != 0) {
            round2 = (round2 - i3) - (round % 4);
        }
        return new Size(round2, round);
    }

    public final int i0(int i) {
        int M;
        int width = this.i0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                M = cn.M(28.0f);
                return width - M;
            } else {
                return width;
            }
        }
        M = cn.M(32.0f);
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
        float f9;
        float f10;
        int i2;
        TextureView textureView;
        if (z && this.K3 && this.L3 && !this.I3 && (textureView = this.F2) != null) {
            this.Q4 = textureView.getBitmap();
        }
        if (z) {
            this.k8 = this.i8;
        }
        AnimatorSet animatorSet = this.e8;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.e8 = new AnimatorSet();
        float f11 = 0.0f;
        if (z) {
            if (this.U4) {
                this.n0.setVisibility(0);
                View view = this.n0;
                if (this.g2 == 11) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                view.setAlpha(f10);
                View view2 = this.n0;
                if (this.g2 == 11) {
                    i2 = 1711276032;
                } else {
                    i2 = 2130706432;
                }
                view2.setBackgroundColor(i2);
            }
            this.Y7.setTag(1);
            AnimatorSet animatorSet2 = this.e8;
            ir0 ir0Var = this.T0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.Y1.getEditTextHeight() + ir0Var.getHeight();
            if (this.v1) {
                i = cn.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ir0Var, property, 0.0f, editTextHeight + i);
            ir0 ir0Var2 = this.T0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ir0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.W0, property, 0.0f, cn.M(158.0f));
            View view3 = this.n0;
            if (this.U4) {
                f9 = 0.0f;
            } else {
                f9 = 1.0f;
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(view3, property2, f9, 1.0f));
        } else {
            this.Y7.setTag(null);
            AnimatorSet animatorSet3 = this.e8;
            eu8 eu8Var = this.Y7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(eu8Var, property3, 0.0f, cn.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z7, property3, 0.0f, cn.M(166.0f));
            View view4 = this.n0;
            Property property4 = View.ALPHA;
            if (this.U4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.e8.addListener(new ct8(this, z, (byte) 3));
        this.e8.setDuration(200L);
        this.e8.setInterpolator(cn.G);
        this.e8.start();
        float f12 = 0.25f;
        if (this.i1.getVisibility() == 0) {
            ViewPropertyAnimator animate = this.i1.animate();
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
        if (this.j1.getVisibility() == 0) {
            ViewPropertyAnimator animate2 = this.j1.animate();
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
        if (this.k1.getVisibility() == 0) {
            ViewPropertyAnimator animate3 = this.k1.animate();
            if (z) {
                f2 = 0.25f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX3 = animate3.scaleX(f2);
            if (!z) {
                f12 = 1.0f;
            }
            ViewPropertyAnimator scaleY3 = scaleX3.scaleY(f12);
            if (!z) {
                f11 = 1.0f;
            }
            scaleY3.alpha(f11).setDuration(200L);
        }
    }

    public final boolean j(MotionEvent motionEvent) {
        boolean z;
        lt8 lt8Var;
        if (this.J2 != null || ((lt8Var = this.j0) != null && lt8Var.y)) {
            if (motionEvent.getX() >= ((i0(this.w4) / 3) << 1)) {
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

    public final float j0(boolean z) {
        int p;
        int n;
        int i;
        ImageReceiver imageReceiver = this.E4;
        if (z) {
            p = imageReceiver.n();
            n = this.E4.p();
        } else {
            p = imageReceiver.p();
            n = this.E4.n();
        }
        if (!this.s) {
            i = cn.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.G1.getMeasuredHeight() - cn.M(64.0f);
        float min = Math.min(this.G1.getMeasuredWidth(), measuredHeight - i) - (cn.M(16.0f) << 1);
        return Math.max(min / p, min / n);
    }

    public final void j1() {
        final File file;
        final fi7 fi7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!l()) {
            return;
        }
        fi7 fi7Var2 = this.V4;
        File file2 = null;
        if (fi7Var2 != null) {
            if (fi7Var2.t() && !this.V4.g3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.a4()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean X4 = fi7.X4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                ok4.I(this.X);
                file2 = ok4.P(this.V4.k, false, true);
            }
            fi7Var = fi7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = X4;
        } else {
            file = null;
            fi7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new a0(this, this.R4, new ArrayList(this.a7), this.d);
            pt8 pt8Var = new pt8();
            pt8Var.c = false;
            v2(false, true, pt8Var);
            cn.h3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    p40 p40Var;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair N0 = cn.N0(file4);
                    int i = photoViewer.Y3;
                    photoViewer.Y3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) N0.first).intValue();
                    }
                    a27 a27Var = new a27(i, absolutePath, intValue, z6, 0, 0);
                    a27Var.m(N0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new kt8(photoViewer, photoViewer.d, fi7Var, a27Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.L7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    yx1 yx1Var = photoViewer.n4;
                    if (yx1Var != null && yx1Var.e0 != null && yx1Var.c8()) {
                        photoViewer.n4.e0.W();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(a27Var), 0, null);
                    ir0 ir0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    ir0Var.setTranslationY(cn.M(f));
                    qo3 qo3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    qo3Var.setTranslationY(cn.M(f2));
                    photoViewer.J.setTranslationY(-p40Var.getHeight());
                    ut8 ut8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    ut8Var.setTranslationY(cn.M(f3));
                    photoViewer.H();
                    photoViewer.r2();
                    photoViewer.L7 = (byte) 0;
                }
            }, pt8Var.a);
            return;
        }
        e2();
    }

    public final void j2() {
        long a;
        if (this.H != null) {
            yx1 yx1Var = this.n4;
            if (yx1Var != null) {
                a = yx1Var.a();
            } else {
                cu8 cu8Var = this.d;
                if (cu8Var != null) {
                    a = cu8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            el.H(this.H, j, -1L, 0, false, new cr8(this), null, new bl(-1, -14342875, 520093695, -1, -115203550, 620756991, l8c.v0(null, l8c.Bi, false), l8c.v0(null, l8c.xi, false), l8c.v0(null, l8c.zi, false)), null);
        }
    }

    public final boolean k(fi7 fi7Var) {
        TLRPC.Chat chat;
        if (fi7Var.k != null && fi7Var.i1() > 0 && this.w == 0 && fi7Var.T == 0 && !fi7Var.r1 && !fi7.m4(fi7Var.k) && !fi7Var.C4()) {
            yx1 yx1Var = this.n4;
            if (yx1Var == null || (!yx1Var.q8() && this.n4.k4 == 0)) {
                long E0 = fi7.E0(fi7Var.k);
                if (E0 < 0) {
                    chat = pq7.v1(this.X).N0(Long.valueOf(-E0));
                } else {
                    chat = null;
                }
                return fi7Var.u(chat);
            }
            return false;
        }
        return false;
    }

    public final defpackage.gm2 k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():gm2");
    }

    public final void k1(ArrayList arrayList, int i, zg8 zg8Var) {
        n1(null, null, null, null, null, arrayList, null, i, zg8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        m2d m2dVar;
        fi7 fi7Var;
        boolean z2;
        yt8 yt8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        yx1 yx1Var = this.n4;
        if (yx1Var != null && yx1Var.e0 != null && yx1Var.getFragmentView() != null) {
            lu1 lu1Var = this.n4.e0;
            if (lu1Var.r3) {
                lu1Var.n2();
                z2 = true;
            } else {
                z2 = false;
            }
            cn.k3(this.n4.getParentActivity(), this.c);
            this.n4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (m2dVar = this.J2) != null && m2dVar.S() > 1500 && (fi7Var = this.V4) != null && fi7.X4(fi7Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            fi7 fi7Var2 = (fi7) arrayList.get(0);
            String K = hh2.K(pq7.v1(this.X).N0(Long.valueOf(-fi7.E0(fi7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                yz6.v(sb, pq7.v1(this.X).S2, "/", K, "/");
                sb.append(fi7Var2.i1());
                str = sb.toString();
            }
        }
        rs8 rs8Var = new rs8(this, this.H, this.n4, arrayList, str, num, yt8Var, z);
        rs8Var.r0(false);
        rs8Var.getWindow().setSoftInputMode(48);
        cn.h3(new bj8(this, rs8Var, (byte) 8), 250L);
        rs8Var.show();
    }

    public final boolean l() {
        yx1 yx1Var = this.n4;
        if (yx1Var != null) {
            if (yx1Var.f == null) {
                TLRPC.Chat chat = yx1Var.e;
                if (chat != null && !hh2.r0(chat)) {
                    if (hh2.p(this.n4.e) || hh2.u(this.n4.e)) {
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

    public final defpackage.n0d l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():n0d");
    }

    public final void l1(TLRPC.FileLocation fileLocation, xz5 xz5Var, wt8 wt8Var) {
        n1(null, fileLocation, xz5Var, null, null, null, null, 0, wt8Var, null, 0L, 0L, 0L, true, null, null);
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
        bnb bnbVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            bnbVar.animate().setListener(null).cancel();
            bnb bnbVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bnbVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            os8 os8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            os8Var.setVisibility(i3);
            os8 os8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            os8Var2.setAlpha(f3);
        } else if (z) {
            if (bnbVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (bnbVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new yp4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new yp4(this.u5)).start();
        }
        bnb bnbVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        bnbVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.F7) {
            z3 = true;
        } else {
            z3 = false;
        }
        qt8 qt8Var = this.v5;
        if (!z2) {
            qt8Var.animate().setListener(null).cancel();
            qt8 qt8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            qt8Var2.setVisibility(i);
            qt8 qt8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            qt8Var3.setAlpha(f2);
        } else if (z3) {
            if (qt8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (qt8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new yp4(this.v5)).start();
        }
        qt8 qt8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        qt8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.F7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        bnb bnbVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        bnbVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        qt8 qt8Var5 = this.A5;
        if (!z2) {
            qt8Var5.animate().setListener(null).cancel();
            qt8 qt8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            qt8Var6.setVisibility(i4);
            qt8 qt8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            qt8Var7.setAlpha(f4);
            qt8 qt8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            qt8Var8.setScaleX(f);
            qt8 qt8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            qt8Var9.setScaleY(f5);
        } else if (z6) {
            if (qt8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                j19.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), m93.h, 400L);
            }
        } else if (qt8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            j19.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new yp4(this.A5)), m93.h, 400L);
        }
        qt8 qt8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        qt8Var10.setTag(num3);
    }

    public final void m() {
        AnimatorSet animatorSet;
        View view = this.D2;
        if (view != null) {
            view.animate().setListener(null).cancel();
            this.D2.setAlpha(0.0f);
        }
        AnimatorSet animatorSet2 = this.E2;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.E2 = null;
        }
        fp8 fp8Var = this.G1;
        if (fp8Var != null && (animatorSet = fp8Var.s) != null) {
            animatorSet.cancel();
            fp8Var.s = null;
            fp8Var.f = false;
        }
    }

    public final long m0() {
        lt8 lt8Var = this.j0;
        if (lt8Var != null && lt8Var.y) {
            return lt8Var.getCurrentPosition();
        }
        m2d m2dVar = this.J2;
        if (m2dVar == null) {
            return 0L;
        }
        return m2dVar.S();
    }

    public final boolean m1(fi7 fi7Var, yx1 yx1Var, long j, long j2, long j3, wt8 wt8Var) {
        return n1(fi7Var, null, null, null, null, null, null, 0, wt8Var, yx1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        lt8 lt8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((lt8Var = this.j0) == null || !lt8Var.y || lt8Var.w.isEmpty())) {
                    this.x3 = true;
                    return;
                }
            } else {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.w3;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xs8 xs8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        xs8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        xs8 xs8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xs8Var2, property, f);
        xs8 xs8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xs8Var3, property2, f2);
        xs8 xs8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xs8Var4, property3, f4);
        xs8 xs8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = cn.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(xs8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(m93.h);
        this.w3.addListener(new us8(this, (byte) 1));
        this.w3.start();
    }

    public final void n() {
        if (this.g2 == 11) {
            qt8 qt8Var = this.v5;
            if (qt8Var.r0 == 2) {
                qt8Var.setCutOutState(true);
                h2(true, true);
                this.r5.g();
                this.i0.invalidate();
            }
        }
    }

    public final TLObject n0(int i, long[] jArr) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.g7;
        if (!arrayList.isEmpty()) {
            if (i >= arrayList.size()) {
                return null;
            }
            if (jArr != null) {
                jArr[0] = ((tga) arrayList.get(i)).b.size;
            }
            return (TLObject) arrayList.get(i);
        }
        ArrayList arrayList2 = this.c7;
        if (!arrayList2.isEmpty()) {
            if (i >= arrayList2.size()) {
                return null;
            }
            if (jArr != null) {
                ArrayList arrayList3 = this.e7;
                if (arrayList3.get(i) != null) {
                    jArr[0] = ((Long) arrayList3.get(i)).longValue();
                }
            }
            ArrayList arrayList4 = this.d7;
            if (arrayList4.get(i) == null) {
                return null;
            }
            return ((xz5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        fi7 fi7Var = (fi7) arrayList5.get(i);
        TLRPC.Message message = fi7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = ok4.y(fi7Var.p0, cn.b1(false), false, null, false);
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
            TLRPC.MessageMedia messageMedia = fi7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = ok4.y(document.thumbs, 90, false, null, false);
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
                    TLRPC.PhotoSize y3 = ok4.y(photo.sizes, cn.b1(false), false, null, true);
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
            } else if (((fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && fi7.r1(fi7Var.k).photo != null) || ((fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && fi7.r1(fi7Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = ok4.y(fi7Var.p0, cn.b1(true), false, null, true);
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
            } else if (fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) fi7.r1(fi7Var.k)).photo;
            } else {
                if (fi7Var.I0() != null && fi7.i3(fi7Var.I0())) {
                    TLRPC.PhotoSize y5 = ok4.y(fi7Var.I0().thumbs, 90, false, null, false);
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

    public final boolean n1(fi7 fi7Var, TLRPC.FileLocation fileLocation, xz5 xz5Var, xz5 xz5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, cu8 cu8Var, yx1 yx1Var, long j, long j2, long j3, boolean z, zt8 zt8Var, Integer num) {
        TLRPC.Message message;
        cu8 cu8Var2;
        gw1 gw1Var;
        gw1 gw1Var2;
        gw1 gw1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((cu8Var != null || !photoViewer.r()) && (fi7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || xz5Var != null || zt8Var != null))) {
            du8 M = cu8Var.M(fi7Var, fileLocation, i, true, false);
            WindowManager windowManager = (WindowManager) photoViewer.H.getSystemService("window");
            if (photoViewer.U5) {
                try {
                    windowManager.removeView(photoViewer.k0);
                    photoViewer.b1();
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = photoViewer.h0;
                layoutParams.type = 99;
                layoutParams.flags = -2147286784;
                if ((yx1Var != null && yx1Var.h != null) || ((photoViewer.B5 != 0 && pq7.v1(photoViewer.X).H2(photoViewer.B5)) || ((fi7Var != null && (pq7.v1(photoViewer.X).H2(fi7.E0(fi7Var.k)) || ((message = fi7Var.k) != null && message.noforwards))) || ((fi7Var != null && fi7Var.H2()) || photoViewer.N0(zt8Var))))) {
                    photoViewer.h0.flags |= 8192;
                    cn.j2();
                } else {
                    photoViewer.h0.flags &= -8193;
                    cn.j2();
                }
                photoViewer.h0.softInputMode = 272;
                photoViewer.k0.setFocusable(false);
                photoViewer.i0.setFocusable(false);
                windowManager.addView(photoViewer.k0, photoViewer.h0);
                Activity activity = photoViewer.H;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).d1.add(photoViewer.w1);
                }
                if (Build.VERSION.SDK_INT >= 33 && (findOnBackInvokedDispatcher = photoViewer.k0.findOnBackInvokedDispatcher()) != null) {
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vq(photoViewer, (byte) 2));
                }
                photoViewer.z7 = false;
                photoViewer.y2 = false;
                photoViewer.S = true;
                photoViewer.T = false;
                photoViewer.C3 = true;
                photoViewer.H2 = false;
                photoViewer.n4 = yx1Var;
                photoViewer.v4 = num != null;
                ks8 ks8Var = photoViewer.k1;
                if (ks8Var != null) {
                    ks8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                au8 au8Var = photoViewer.R;
                if (au8Var != null) {
                    au8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                qra qraVar = photoViewer.M7;
                if (qraVar != null) {
                    qraVar.a();
                    photoViewer.M7 = null;
                }
                qra qraVar2 = (qra) new kx0(j38.f(photoViewer.X), photoViewer).b;
                qraVar2.d(j38.r4);
                qraVar2.b(j38.b2);
                qraVar2.b(j38.a2);
                qraVar2.b(j38.y3);
                qraVar2.b(j38.Z1);
                qraVar2.b(j38.Y);
                qraVar2.b(j38.X);
                qraVar2.b(j38.k3);
                qraVar2.b(j38.v);
                qraVar2.b(j38.e2);
                qraVar2.b(j38.d2);
                qraVar2.b(j38.o0);
                qraVar2.b(j38.A1);
                photoViewer.M7 = qraVar2;
                photoViewer.d = cu8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (yx1Var == null || (gw1Var3 = yx1Var.H0) == null || !gw1Var3.R) ? null : yx1Var.J3;
                photoViewer.I5 = (yx1Var == null || (gw1Var2 = yx1Var.H0) == null || !gw1Var2.R) ? null : yx1Var.M3;
                photoViewer.J5 = (yx1Var == null || (gw1Var = yx1Var.H0) == null || !gw1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = zt8Var;
                photoViewer.s2 = null;
                if (photoViewer.W6 == null) {
                    photoViewer.W6 = VelocityTracker.obtain();
                }
                photoViewer.e = true;
                photoViewer.f = true;
                photoViewer.B2(false, false);
                photoViewer.p2 = !z;
                if (!z) {
                    photoViewer.u2(false, false);
                } else if (photoViewer.g2 == 1) {
                    photoViewer.E();
                    photoViewer.u2(false, false);
                } else {
                    photoViewer.u2(true, false);
                }
                photoViewer.k0.setClipChildren(false);
                photoViewer.n0.setVisibility(0);
                photoViewer.h3 = 0.0f;
                photoViewer.Y2 = false;
                photoViewer.X2 = false;
                if (M != null) {
                    photoViewer.u4 = true;
                    photoViewer.p4 = (byte) 1;
                    if (fi7Var != null) {
                        int i2 = fi7Var.K1;
                        ho l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (fi7.X4(fi7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.w0();
                                if (MediaController.x().H(fi7Var)) {
                                    photoViewer.h3 = fi7Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !ok4.I(i2).W(fi7Var.I0(), true) && (photoViewer.n2.s() || !ok4.I(i2).W(fi7Var.I0(), false));
                                photoViewer.n2 = null;
                            } else if (fi7Var.t2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (zt8Var != null) {
                        ho l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && zt8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.w0();
                            TLObject d = zt8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !ok4.I(photoViewer.X).W(document, true) && (photoViewer.n2.s() || !ok4.I(photoViewer.X).W(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.e1(fi7Var, fileLocation, xz5Var, xz5Var2, arrayList, arrayList2, list, i, M);
                    if (photoViewer.g2 == 1) {
                        photoViewer.G1.setVisibility(0);
                        photoViewer.G1.setAlpha(0.0f);
                        photoViewer.G1.setFreeform(false);
                    }
                    ImageReceiver imageReceiver3 = M.a;
                    RectF rectF = imageReceiver3.T0;
                    float f = rectF.left;
                    float f2 = rectF.top;
                    int i3 = imageReceiver3.Y;
                    ho l3 = imageReceiver3.l();
                    int i4 = l3 != null ? l3.d[2] : 0;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    ClippingImageView[] c0 = photoViewer.c0(M);
                    photoViewer.o6 = 1.0f;
                    for (int i5 = 0; i5 < c0.length; i5++) {
                        ClippingImageView clippingImageView = c0[i5];
                        boolean z2 = M.r;
                        clippingImageView.R = photoViewer.m4;
                        clippingImageView.O = true;
                        clippingImageView.Q = z2;
                        clippingImageView.setVisibility(0);
                        c0[i5].setRadius(M.h);
                        ClippingImageView clippingImageView2 = c0[i5];
                        int i6 = M.a.Z;
                        clippingImageView2.e = i3;
                        clippingImageView2.f = i6;
                        clippingImageView2.setImageBitmap(M.e);
                    }
                    photoViewer.G0();
                    if (photoViewer.g2 == 1) {
                        photoViewer.G1.setAspectRatio(1.0f);
                    }
                    ViewGroup.LayoutParams layoutParams2 = photoViewer.l0.getLayoutParams();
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
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new v(this, c0, layoutParams2, f, M, f2, cu8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((cu8Var2 = photoViewer.d) == null || !cu8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(fi7Var, fileLocation, xz5Var, xz5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.G0();
                    photoViewer.J1();
                    yx1 yx1Var2 = photoViewer.n4;
                    if (yx1Var2 != null) {
                        yx1Var2.o6();
                        UndoView undoView = yx1Var2.R3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.n4.getFragmentView().invalidate();
                    }
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, cu8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(xo6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return false;
    }

    public final void n2(boolean z, boolean z2) {
        int i;
        FrameLayout frameLayout = this.b8;
        Integer num = null;
        if (!z2) {
            frameLayout.animate().setListener(null).cancel();
            FrameLayout frameLayout2 = this.b8;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            this.c8.setTranslationY(0.0f);
            this.b8.setAlpha(this.T0.getAlpha());
        } else if (z) {
            if (frameLayout.getTag() == null) {
                if (this.b8.getVisibility() != 0) {
                    this.b8.setVisibility(0);
                    this.b8.setAlpha(this.T0.getAlpha());
                    this.c8.setTranslationY(cn.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.K7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.K7.cancel();
                }
                js8 js8Var = this.c8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(js8Var, View.TRANSLATION_Y, js8Var.getTranslationY(), 0.0f);
                this.K7 = ofFloat;
                ofFloat.setDuration(220L);
                this.K7.setInterpolator(m93.f);
                this.K7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.K7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.K7.cancel();
            }
            js8 js8Var2 = this.c8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(js8Var2, View.TRANSLATION_Y, js8Var2.getTranslationY(), cn.M(58.0f));
            this.K7 = ofFloat2;
            ofFloat2.addListener(new yp4(this.b8));
            this.K7.setDuration(220L);
            this.K7.setInterpolator(m93.f);
            this.K7.start();
        }
        FrameLayout frameLayout3 = this.b8;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.b8.setTranslationY(this.T0.getTranslationY() - (this.Y1.getAlpha() * y50.d(46.0f, this.Y1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.b8;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void o() {
        Runnable runnable = this.L2;
        if (runnable != null) {
            cn.r(runnable);
            this.L2 = null;
        }
    }

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, cu8 cu8Var) {
        return n1((fi7) arrayList.get(i), null, null, null, arrayList, null, null, i, cu8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        m2d m2dVar;
        if (this.v1 && (m2dVar = this.J2) != null && !m2dVar.c0() && !U0()) {
            if (!this.r || this.g2 == 1) {
                this.J2.B0(0.0f);
            }
            this.K2 = false;
            C2();
        }
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        if (!this.Q6 && this.R0.getVisibility() != 0) {
            boolean[] zArr = this.A1;
            if (!zArr[0] && !zArr[1]) {
                float x = motionEvent.getX();
                int min = Math.min(135, this.i0.getMeasuredWidth() / 8);
                if (x < min) {
                    if (this.D4.C()) {
                        zArr[0] = true;
                        this.i0.invalidate();
                        return false;
                    }
                } else if (x > this.i0.getMeasuredWidth() - min && this.F4.C()) {
                    zArr[1] = true;
                    this.i0.invalidate();
                }
            }
        }
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.c6 != 1.0f && this.g2 != 11) {
            this.X6.abortAnimation();
            this.X6.fling(Math.round(this.Z5), Math.round(this.a6), Math.round(f), Math.round(f2), (int) this.G6, (int) this.H6, (int) this.I6, (int) this.J6);
            this.i0.postInvalidate();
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
        TextureView textureView;
        if (this.f8 != -1 && (textureView = this.F2) != null) {
            this.f8 = -1L;
            this.D2.animate().alpha(1.0f).setInterpolator(m93.j).setDuration(85L).setListener(new fh8(this, textureView.getBitmap(), (byte) 1)).start();
        }
    }

    public final String p0(int i) {
        TLRPC.WebDocument webDocument;
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    tga tgaVar = (tga) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(tgaVar.b.dc_id);
                    sb.append("_");
                    return yz6.p(sb, tgaVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof e27) {
                                e27 e27Var = (e27) obj;
                                TLRPC.PhotoSize photoSize = e27Var.L;
                                if (photoSize != null) {
                                    return ok4.t(null, photoSize);
                                }
                                TLRPC.Document document = e27Var.J;
                                if (document != null) {
                                    return ok4.t(null, document);
                                }
                                return Utilities.a(e27Var.C) + "." + wz5.x(e27Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return ok4.t(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return ok4.t(null, ok4.y(photo.sizes, cn.b1(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(wz5.x(webDocument2.url, ok4.J(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        zt8 zt8Var = this.m7;
                        if (zt8Var != null) {
                            return zt8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        xz5 xz5Var = (xz5) arrayList2.get(i);
                        xz5 xz5Var2 = (xz5) this.d7.get(i);
                        if (xz5Var != null) {
                            if (xz5Var2 != null && xz5Var2 != xz5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(xz5Var2.f.volume_id);
                                sb3.append("_");
                                return xyb.i(sb3, xz5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(xz5Var.f.volume_id);
                            sb4.append("_");
                            return xyb.i(sb4, xz5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((fi7) arrayList3.get(i)).k;
                    Pattern pattern = ok4.M;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = ok4.y(arrayList4, cn.b1(false), false, null, false)) != null) {
                                    return ok4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (fi7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return ok4.t(null, fi7.r1(message).document);
                        } else {
                            if (fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = fi7.r1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = ok4.y(arrayList5, cn.b1(true), false, null, true)) != null) {
                                    return ok4.t(null, y2);
                                }
                                return "";
                            } else if (fi7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (fi7.r1(message).webpage.document != null) {
                                    return ok4.t(null, fi7.r1(message).webpage.document);
                                }
                                if (fi7.r1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = fi7.r1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = ok4.y(arrayList6, cn.b1(false), false, null, false)) != null) {
                                        return ok4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((fi7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) fi7.r1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + wz5.x(webDocument.url, ok4.J(webDocument.mime_type));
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

    public final void p1(List list, int i, int i2, boolean z, cu8 cu8Var, yx1 yx1Var) {
        boolean z2;
        kp kpVar;
        int i3 = i2;
        this.l2 = z;
        qo3 qo3Var = this.W0;
        int i4 = 0;
        if (qo3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qo3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.W0.setResourceId(2131232725);
                    layoutParams.bottomMargin = cn.M(1.0f);
                } else {
                    this.W0.setResourceId(2131231204);
                    this.W0.setPadding(0, cn.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = cn.M(1.0f);
                }
            } else {
                this.W0.setResourceId(2131232725);
                layoutParams.bottomMargin = cn.M(1.0f);
            }
            this.W0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.r5 != null) {
            this.F7 = false;
            ImageView imageView = this.g1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            qt8 qt8Var = this.A5;
            if (qt8Var != null) {
                qt8Var.m(false, false);
            }
            this.r5.c();
            ArrayList arrayList = this.t5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        boolean z3 = this.e;
        BackgroundDrawable backgroundDrawable = this.P0;
        if (z3 && this.g2 != i3 && i3 == 1) {
            this.g2 = i3;
            this.y2 = false;
            this.Q.c("");
            this.Q.a("", false);
            this.d = cu8Var;
            this.K5 = 0L;
            this.G5 = 0L;
            this.t1.f();
            this.m7 = null;
            if (this.W6 == null) {
                this.W6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            B2(false, false);
            this.p2 = false;
            E();
            u2(false, false);
            this.h3 = 0.0f;
            this.Y2 = false;
            this.X2 = false;
            X0();
            backgroundDrawable.setAlpha(255);
            this.i0.setAlpha(1.0f);
            e1(null, null, null, null, null, null, list, i, null);
            G0();
            J1();
        } else if (z3 && this.g2 != i3 && i3 == 11) {
            this.g2 = i3;
            this.y2 = false;
            this.Q.c("");
            this.Q.a("", false);
            this.d = cu8Var;
            this.K5 = 0L;
            this.G5 = 0L;
            this.t1.f();
            this.m7 = null;
            if (this.W6 == null) {
                this.W6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            B2(false, false);
            this.h3 = 0.0f;
            this.Y2 = false;
            this.X2 = false;
            X0();
            backgroundDrawable.setAlpha(255);
            this.i0.setAlpha(1.0f);
            e1(null, null, null, null, null, null, list, i, null);
        } else {
            this.g2 = i3;
            if (i3 == 12) {
                this.g2 = 0;
                this.h2 = true;
                i3 = 0;
            }
            if (i3 == 14) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.j2 = z2;
            if (i3 == 13 || z2) {
                this.g2 = 0;
                this.i2 = true;
            }
            this.a.a(z2, false);
            if (this.g2 == 11) {
                this.n0.setBackgroundColor(-16777216);
            }
            bu8 bu8Var = this.Q;
            if (bu8Var != null && (kpVar = bu8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                kpVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, cu8Var, yx1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void p2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.p2(int):void");
    }

    public final void q() {
        float f;
        s6 s6Var = this.E0;
        if (s6Var != null) {
            if (this.j2) {
                f = -cn.M(4.0f);
            } else {
                f = 0.0f;
            }
            s6Var.setTranslationX(f);
        }
        t7 t7Var = this.I0;
        if (t7Var != null) {
            S1(t7Var, this.j2, false);
        }
        boolean z = this.i2;
        if (z && this.M == null) {
            io0 c = this.c0.c(this.K, null, false);
            c.q(fie.i(this.z2));
            c.s(cn.M(20.0f));
            c.r(cn.M(7.0f));
            int M = cn.M(54.0f);
            int M2 = cn.M(54.0f);
            Matrix matrix = vn0.a;
            this.M = new un0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            anf.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final xz5 q0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((tga) arrayList.get(i)).b.size;
                    }
                    tga tgaVar = (tga) arrayList.get(i);
                    if (tgaVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = tgaVar;
                    return obj;
                }
            } else {
                ArrayList arrayList2 = this.c7;
                if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        if (jArr != null) {
                            ArrayList arrayList3 = this.e7;
                            if (arrayList3.get(i) != null) {
                                jArr[0] = ((Long) arrayList3.get(i)).longValue();
                            }
                        }
                        return (xz5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        fi7 fi7Var = (fi7) arrayList4.get(i);
                        TLRPC.Message message = fi7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = ok4.y(fi7Var.p0, cn.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return xz5.f(y, fi7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = fi7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return xz5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = ok4.y(photo.sizes, cn.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return xz5.f(y2, fi7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && fi7.r1(fi7Var.k).photo != null) || ((fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && fi7.r1(fi7Var.k).webpage != null)) {
                                if (fi7.F3(fi7Var.k)) {
                                    return xz5.b(fi7Var.I0());
                                }
                                TLRPC.PhotoSize y3 = ok4.y(fi7Var.p0, cn.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return xz5.f(y3, fi7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return xz5.p(kld.c(((TLRPC.TL_messageMediaInvoice) fi7.r1(fi7Var.k)).webPhoto));
                            } else {
                                if (fi7Var.I0() != null) {
                                    TLRPC.Document I0 = fi7Var.I0();
                                    if (this.E5 == 5) {
                                        return xz5.b(I0);
                                    }
                                    if (fi7.i3(fi7Var.I0())) {
                                        TLRPC.PhotoSize y4 = ok4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return xz5.c(y4, I0);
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

    public final void q1() {
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            m2dVar.f0();
            return;
        }
        lt8 lt8Var = this.j0;
        if (lt8Var != null) {
            lt8Var.e();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.V4 != null) {
            x1(false);
            ok4.I(this.X).g(this.V4.I0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                ok4.I(this.X).g((TLRPC.Document) d);
            }
        }
        hq5 hq5Var = this.p1;
        if (hq5Var != null) {
            hq5Var.setAnimateBackground(true);
        }
        this.b3 = false;
        M1(z, true, false, this.R4 + i);
        if (b2(this.V4) || a2(this.R4)) {
            this.b3 = true;
            Z0(true);
            x(0, true);
        }
        u();
        try {
            hq.b(0);
            if (bm2.Q().U()) {
                bm2.Q().a0(k0());
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final boolean r() {
        if (this.p4 != 0) {
            I0();
            if (Math.abs(this.q4 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.r4;
                if (runnable != null) {
                    runnable.run();
                    this.r4 = null;
                }
                this.p4 = (byte) 0;
            }
        }
        if (this.p4 == 0) {
            return false;
        }
        return true;
    }

    public final void r1(boolean z) {
        vj9 x;
        vt8 vt8Var = this.Z4;
        ArrayList arrayList = vt8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                l0d l0dVar = (l0d) vt8Var.e.get(i);
                if (l0dVar.a == 0 && (l0dVar.b & 1) != 0) {
                    View view = l0dVar.I;
                    if ((view instanceof yg0) && (x = ((yg0) view).getImageReceiver().x()) != null) {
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
        ft8 ft8Var;
        int i2;
        ft8 ft8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        fp8 fp8Var = this.G1;
        if (fp8Var != null) {
            fp8Var.setVisibility(4);
        }
        this.s1.setVisibility(8);
        this.s1.setAlpha(0.0f);
        this.s1.setTranslationY(-cn.M(10.0f));
        this.S0.setRotationX(0.0f);
        this.s1.setEnabled(false);
        this.O = false;
        if (this.m2) {
            this.U1.setVisibility(4);
        }
        int i3 = this.g2;
        if (i3 == 0 || i3 == 4 || ((i3 == 2 || i3 == 5) && this.j7.size() > 1)) {
            this.R0.setVisibility(8);
            this.S0.setVisibility(8);
            E2();
        }
        g2(false, true);
        l2(false, true);
        Bitmap m = this.E4.m();
        float f2 = this.c6;
        if (this.g2 == 11) {
            this.k6 = this.a6;
            this.j6 = this.Z5;
            this.l6 = f2;
            this.m6 = this.d6;
            this.h6 = 0.0f;
        }
        vt8 vt8Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = cn.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (ft8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.H1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = p;
                    p = n;
                    float f3 = p;
                    float f4 = i2;
                    this.g6 = A1(false) * (Math.min(i0(3) / f3, f0(3, false) / f4) / Math.min(i0(this.w4) / f3, g0() / f4));
                    Rect rect = this.w2;
                    this.e6 = (rect.left / 2) - (rect.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f32 = p;
                float f42 = i2;
                this.g6 = A1(false) * (Math.min(i0(3) / f32, f0(3, false) / f42) / Math.min(i0(this.w4) / f32, g0() / f42));
                Rect rect2 = this.w2;
                this.e6 = (rect2.left / 2) - (rect2.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            } else {
                f = 0.0f;
                int i5 = -cn.M(44.0f);
                if (!this.s) {
                    i = cn.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.f6 = f5;
                if (this.P1 != null) {
                    float additionalTop = (ft8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                s17 s17Var = vt8Var.c;
                if (s17Var != null) {
                    int i6 = s17Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * s17Var.e);
                    i2 = (int) (n * s17Var.f);
                    float f322 = p;
                    float f422 = i2;
                    this.g6 = A1(false) * (Math.min(i0(3) / f322, f0(3, false) / f422) / Math.min(i0(this.w4) / f322, g0() / f422));
                    Rect rect22 = this.w2;
                    this.e6 = (rect22.left / 2) - (rect22.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f3222 = p;
                float f4222 = i2;
                this.g6 = A1(false) * (Math.min(i0(3) / f3222, f0(3, false) / f4222) / Math.min(i0(this.w4) / f3222, g0() / f4222));
                Rect rect222 = this.w2;
                this.e6 = (rect222.left / 2) - (rect222.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            }
        } else {
            f = 0.0f;
        }
        ft8 ft8Var3 = this.P1;
        if (ft8Var3 != null) {
            if (this.g2 == 11 && (vt8Var == null || vt8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            ft8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(cn.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-cn.M(12.0f), f);
        ofFloat.addUpdateListener(new tq8(this, (byte) 7));
        ofFloat2.addUpdateListener(new tq8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.i0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new us8(this, (byte) 3));
        this.r6.start();
    }

    public final void s(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            mv8 mv8Var = this.z3;
            if (mv8Var != null) {
                mv8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
                this.z3.invalidate();
            }
        } else if (this.J3 == 2) {
            ImageView imageView = this.A3;
            if (imageView != null && !this.c9) {
                imageView.setVisibility(4);
                this.A3.setImageDrawable(null);
                Bitmap bitmap = this.F3;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.F3 = null;
                }
            }
            this.O3 = false;
            if (this.H2) {
                view = this.G2;
            } else {
                view = this.F2;
            }
            bt8 bt8Var = this.C2;
            if (bt8Var != null) {
                int[] iArr = this.D3;
                bt8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                xt8 xt8Var = this.I2;
                if (xt8Var != null) {
                    xt8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tq8(this, (byte) 5));
                if (this.H2) {
                    x = 0.0f;
                } else {
                    x = iArr[0] - this.C2.getX();
                }
                if (this.H2) {
                    y = 0.0f;
                } else {
                    y = iArr[1] - this.C2.getY();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ofFloat);
                ImageView imageView3 = this.A3;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(imageView3, property, 1.0f));
                ImageView imageView4 = this.A3;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(imageView4, property2, 1.0f));
                ImageView imageView5 = this.A3;
                Property property3 = View.TRANSLATION_X;
                if (this.H2) {
                    f = 0.0f;
                } else {
                    f = iArr[0];
                }
                arrayList.add(ObjectAnimator.ofFloat(imageView5, property3, f));
                ImageView imageView6 = this.A3;
                Property property4 = View.TRANSLATION_Y;
                if (this.H2) {
                    f2 = 0.0f;
                } else {
                    f2 = iArr[1];
                }
                arrayList.add(ObjectAnimator.ofFloat(imageView6, property4, f2));
                arrayList.add(ObjectAnimator.ofFloat(view, property, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, property2, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, property3, x));
                arrayList.add(ObjectAnimator.ofFloat(view, property4, y));
                arrayList.add(ObjectAnimator.ofInt(this.P0, up.d, 255));
                xt8 xt8Var2 = this.I2;
                if (xt8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(xt8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property4, y));
                }
                u0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new gm(this, view, (byte) 21));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new ts8(this, view, (byte) 1));
                animatorSet.start();
                pt8 pt8Var = new pt8();
                pt8Var.c = false;
                pt8Var.d = false;
                pt8Var.a = (short) 250;
                pt8Var.b = decelerateInterpolator;
                v2(true, true, pt8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final int s0() {
        return this.w2.left;
    }

    public final void s1() {
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            m2dVar.g0();
            return;
        }
        lt8 lt8Var = this.j0;
        if (lt8Var != null) {
            lt8Var.f();
        }
    }

    public final void s2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.s2():void");
    }

    public void setAnimationValue(float f) {
        this.n6 = f;
        this.i0.invalidate();
        I0();
    }

    public final void t() {
        du8 du8Var = this.f5;
        if (du8Var != null) {
            du8Var.a.u0(true, true);
        }
        cu8 cu8Var = this.d;
        du8 du8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (cu8Var != null) {
            fi7 fi7Var = this.V4;
            xz5 xz5Var = this.b5;
            if (xz5Var != null) {
                tL_fileLocationToBeDeprecated = xz5Var.f;
            }
            du8Var2 = cu8Var.M(fi7Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = du8Var2;
        if (du8Var2 != null && !du8Var2.s) {
            du8Var2.a.u0(false, true);
        }
    }

    public final TLRPC.Document t0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                if (!t17Var.v && !t17Var.w && !t17Var.u) {
                    return this.E7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void t2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        td7 e;
        float f;
        int i;
        td7 e2;
        td7 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.Y8 = true;
        m2d m2dVar = this.J2;
        if (m2dVar != null) {
            if (!hq.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            m2dVar.s0(z);
        }
        if (this.J2 != null && hq.w() && ((atomicInteger = hq.b) == null || atomicInteger.get() <= 0)) {
            lr9 e4 = hq.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            lr9 e5 = hq.e();
            if (e5 == null) {
                m = false;
            } else if (!hq.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            m2d m2dVar2 = this.J2;
            if (m) {
                m2dVar2.g0();
            } else {
                m2dVar2.f0();
            }
            if (this.I != null) {
                float g = hq.g();
                lr9 e6 = hq.e();
                float f2 = 0.5f;
                if (e6 == null || (e3 = e6.e()) == null) {
                    f = 0.5f;
                } else {
                    f = (float) e3.r;
                }
                if (Math.abs(g - f) > 0.05f) {
                    AudioManager audioManager = (AudioManager) this.I.getSystemService("audio");
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = audioManager.getStreamMinVolume(3);
                    } else {
                        i = 0;
                    }
                    float f3 = streamMaxVolume - i;
                    lr9 e7 = hq.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            lr9 e8 = hq.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            z(true, false, f4);
        }
        ul2 ul2Var = this.A0;
        if (ul2Var != null) {
            ul2Var.a(hq.w());
        }
        this.Y8 = false;
    }

    public final void u() {
        fi7 fi7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        fi7 fi7Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((fi7Var = this.V4) == null || !fi7Var.C4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    fi7 fi7Var3 = (fi7) arrayList.get(i4);
                    if (!fi7.X4(fi7Var3.k) && !fi7Var3.q5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (fi7Var3.q5() && (fi7Var2 = this.V4) != null && fi7Var2.i1() == fi7Var3.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = fi7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = fi7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = fi7Var3.I0();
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
                        Point point = cn.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.N) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.i0.getMeasuredHeight() + ((int) (i2 / (i / this.i0.getMeasuredWidth())))) / 2) - cn.M(48.0f);
                        } else if (imageViewArr[i3].getVisibility() != 4) {
                            imageViewArr[i3].setVisibility(4);
                        }
                        AnimatorSet animatorSet = this.r6;
                        float f = this.Z5;
                        if (animatorSet != null) {
                            f += (this.e6 - f) * this.n6;
                        }
                        float f2 = 0.0f;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f2 = (f - this.H6) + ((-point.x) - cn.M(15.0f));
                            } else {
                                float f3 = this.G6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - cn.M(48.0f));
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

    public final sn9 u0(boolean z) {
        lv8 lv8Var;
        su4 su4Var;
        RectF rectF = new RectF();
        if (!z && (lv8Var = this.Z8) != null && (su4Var = lv8Var.e) != null) {
            su4Var.g(rectF);
        } else {
            es8 es8Var = this.h9;
            su4.k(rectF, es8Var.Y(), es8Var.p0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.c27 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, c27, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, pt8.e);
    }

    public final void v(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v(boolean):void");
    }

    public final void v1() {
        bnb bnbVar = this.r5;
        if (bnbVar != null && this.g2 == 11) {
            if (this.F7) {
                bnbVar.c();
            } else {
                bnbVar.m(this.E4.m(), this.E4.Y, i0(this.w4), g0(), new br8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.pt8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, pt8):void");
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(cn.M(36.0f) * f3);
            this.X0.setAlpha(f);
            bl5 bl5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bl5Var.setVisibility(i2);
            if (this.j2) {
                ir0 ir0Var = this.T0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                ir0Var.setVisibility(i3);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(cn.M(36.0f) * f);
                qo3 qo3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                qo3Var.setVisibility(i4);
                this.W0.setAlpha(f3);
                this.W0.setTranslationY(cn.M(36.0f) * f);
            }
        }
    }

    public final RenderNode w0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.U8 == null) {
            renderNode = null;
        } else {
            renderNode = this.V8;
            if (renderNode == null) {
                ay1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = qx3.a(cn.M(40.0f), 6.0f);
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(a, a, Shader.TileMode.CLAMP));
                this.V8 = renderNode;
            }
            int ceil = (int) Math.ceil(this.U8.getWidth() / 6.0f);
            int ceil2 = (int) Math.ceil(this.U8.getHeight() / 6.0f);
            if ((!renderNode.hasDisplayList()) | renderNode.setPosition(0, 0, ceil, ceil2)) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.save();
                beginRecording.scale(ceil / this.U8.getWidth(), ceil2 / this.U8.getHeight());
                beginRecording.drawRenderNode(this.U8);
                beginRecording.restore();
                renderNode.endRecording();
            }
        }
        if (renderNode == null) {
            return null;
        }
        zyb zybVar = this.W8;
        zybVar.a = 0L;
        zybVar.b = false;
        for (float f : colorMatrix.getArray()) {
            zybVar.c(f);
        }
        zybVar.a(0L);
        if (zybVar.b) {
            j = -1;
        } else {
            j = zybVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.X8.f(j);
        if (renderNode2 == null) {
            ay1.l();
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
        if (this.H8 != null) {
            Utilities.e.a(this.H8);
            this.H8 = null;
        }
        js8 js8Var = this.c8;
        js8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        js8Var.T = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        js8Var.R = z2;
        js8Var.K = str;
        js8Var.L = j;
        js8Var.d = f;
        js8Var.e = f2;
        float f3 = js8Var.s;
        if (f3 < f) {
            js8Var.s = f;
        } else if (f3 > f2) {
            js8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                js8Var.S = open;
                js8Var.T.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = js8Var.T.extractMetadata(9);
            if (extractMetadata != null) {
                js8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = js8Var.T.extractMetadata(18);
            if (extractMetadata2 != null) {
                js8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = js8Var.T.extractMetadata(19);
            if (extractMetadata3 != null) {
                js8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = js8Var.T.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = js8Var.b;
                js8Var.b = js8Var.c;
                js8Var.c = i3;
            }
            if (js8Var.R) {
                js8Var.f = (float) ((j2 / 1000.0d) / js8Var.a);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        js8Var.invalidate();
        this.I8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.j8 = -1;
        this.l8 = 0;
        this.t8 = 25;
        this.E8 = new File(str).length();
        pv3 pv3Var = Utilities.e;
        nt8 nt8Var = new nt8(this, str, j, i);
        this.H8 = nt8Var;
        pv3Var.b(nt8Var);
    }

    public final void w2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.w2():void");
    }

    public final void x(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        ol8 ol8Var;
        final File file;
        final ol8 ol8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        ol8 ol8Var3;
        boolean z10;
        ho hoVar;
        int i3 = this.R4;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.e5[i] != null) {
            if (i == 0 && i3 == 0 && (hoVar = this.n2) != null) {
                z2 = hoVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.V4 != null) {
                if (i2 >= 0 && i2 < this.a7.size()) {
                    ?? r4 = (fi7) this.a7.get(i2);
                    z3 = b2(r4);
                    if (this.E5 == 1 && !r4.x()) {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                    if (!TextUtils.isEmpty(r4.k.attachPath)) {
                        file3 = new File(r4.k.attachPath);
                    } else {
                        file3 = null;
                    }
                    if ((fi7.r1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && fi7.r1(r4.k).webpage != null && fi7.r1(r4.k).webpage.document == null) {
                        ol8Var3 = new ol8(this, n0(i2, null), (byte) 6);
                    } else {
                        ol8Var3 = new ol8(this, r4.k, (byte) 7);
                    }
                    if (fi7.X4(r4.k)) {
                        if ((yxa.v0 && r4.B() && !km3.B(fi7.E0(r4.k))) || r4.N2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ol8 ol8Var4 = ol8Var3;
                        z4 = z10;
                        ol8Var = r4;
                        file = null;
                        file4 = file3;
                        ol8Var2 = ol8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        ol8Var = r4;
                        file = null;
                        file4 = file3;
                        ol8Var2 = ol8Var3;
                        z4 = false;
                    }
                } else {
                    this.a1[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.a5 != null) {
                    if (i2 >= 0 && i2 < this.j7.size()) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.j7.get(i2);
                        if (!botInlineResult.type.equals("video") && !fi7.W4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file2 = new File(ok4.B(3), this.e5[i]);
                            } else if (botInlineResult.photo != null) {
                                file2 = new File(ok4.B(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                ok4.I(this.X);
                                file2 = ok4.L(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file2 = new File(ok4.B(4), Utilities.a(botInlineResult.content.url) + "." + wz5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(ok4.B(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            xz5 xz5Var = (xz5) this.d7.get(i2);
                            if (xz5Var != null) {
                                ok4.I(this.X);
                                M = ok4.M(xz5Var.f, o0(xz5Var), false, true);
                                ok4.I(this.X);
                                M2 = ok4.M(xz5Var.f, o0(xz5Var), true, true);
                            } else {
                                M2 = null;
                                M = null;
                            }
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.d5 != null) {
                        if (i2 >= 0 && i2 < this.g7.size()) {
                            tga tgaVar = (tga) this.g7.get(i2);
                            ok4.I(this.X);
                            M = ok4.M(tgaVar, null, true, true);
                            ok4.I(this.X);
                            M2 = ok4.M(tgaVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(ok4.B(3), this.e5[i]);
                        file = new File(ok4.B(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        zt8 zt8Var = this.m7;
                        if (zt8Var != null) {
                            File b = zt8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && yxa.v0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            ol8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            ol8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            ol8Var = null;
                            file = null;
                            ol8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    ol8Var2 = null;
                    file4 = M;
                    file = M2;
                    ol8Var = ol8Var2;
                }
                ol8Var2 = null;
                file4 = file2;
                ol8Var = ol8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = ol8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    fi7 fi7Var;
                    yx1 yx1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    ol8 ol8Var5 = ol8Var2;
                    File file8 = null;
                    if (file7 == null && ol8Var5 != null) {
                        file7 = ol8Var5.d();
                    } else if (ol8Var5 != null) {
                        file8 = ol8Var5.d();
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
                    if (!z13 && i4 != 0 && (fi7Var = r7) != null && z14 && ix3.q(photoViewer.X).b(fi7Var.k) != 0 && (((yx1Var = photoViewer.n4) == null || yx1Var.h == null) && !fi7.f6(fi7Var.k) && (I0 = fi7Var.I0()) != null)) {
                        ok4.I(photoViewer.X).a0(I0, fi7Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.e5;
                            is8[] is8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!ok4.I(photoViewer2.X).V(strArr[i5])) {
                                        is8VarArr[i5].d(2, false, true);
                                    } else {
                                        is8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    is8VarArr[i5].d(0, z20, true);
                                }
                                Float s = wz5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                is8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        is8VarArr[i5].d(3, z20, true);
                                    } else {
                                        is8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.y()) {
                                    if (!z18) {
                                        boolean V = ok4.I(photoViewer2.X).V(strArr[i5]);
                                        t7 t7Var = photoViewer2.s0;
                                        if (!V) {
                                            t7Var.u(8);
                                        } else {
                                            t7Var.S(8);
                                        }
                                    } else {
                                        photoViewer2.s0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || is8VarArr[0].h == 0))) {
                                    z21 = false;
                                }
                                photoViewer2.K6 = z21;
                            }
                        }
                    });
                }
            });
            return;
        }
        if (!this.j7.isEmpty() && i2 >= 0 && i2 < this.j7.size()) {
            Object obj = this.j7.get(i2);
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (a27Var.b && (!a27Var.d() || (!a27Var.i() && this.g2 != 11))) {
                    this.a1[i].d(3, z, true);
                    return;
                }
            }
        }
        this.a1[i].d(-1, z, true);
    }

    public final int x0() {
        return this.w2.right;
    }

    public final void x1(boolean z) {
        this.p7 = null;
        cn.r(this.r7);
        o2d o2dVar = this.o7;
        if (o2dVar != null) {
            o2dVar.f(this.X, null, null);
        }
        E0();
        int i = 0;
        this.H2 = false;
        lv8 lv8Var = this.Z8;
        if (lv8Var != null && lv8Var.c == 0) {
            this.Z8 = null;
            lv8Var.h();
        }
        m2d m2dVar = this.J2;
        HashMap hashMap = k9;
        ls8 ls8Var = this.B2;
        if (m2dVar != null) {
            o();
            cn.r(this.A2);
            cn.r(ls8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new fu8(S));
                fi7 fi7Var = this.V4;
                if (fi7Var != null) {
                    fi7Var.t3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            cn.r(ls8Var);
            if (this.f3 != null) {
                float m0 = ((float) m0()) / ((float) A0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new fu8(m0));
                fi7 fi7Var2 = this.V4;
                if (fi7Var2 != null) {
                    fi7Var2.t3 = Float.valueOf(m0);
                }
            }
        }
        g24 g24Var = this.Z3;
        if (g24Var != null) {
            g24Var.disable();
            this.Z3 = null;
        }
        this.v3.a();
        y2(false, false);
        this.v2 = false;
        this.X2 = false;
        if (this.z0.isEnabled()) {
            this.z0.setEnabled(false);
            this.z0.animate().alpha(0.5f).setDuration(175L).withEndAction(null).start();
        }
        if (this.k3) {
            try {
                this.H.getWindow().clearFlags(128);
                this.k3 = false;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        bt8 bt8Var = this.C2;
        if (bt8Var != null) {
            try {
                this.i0.removeView(bt8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        m();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof j0d) {
                j0d j0dVar = (j0d) textureView;
                ko4 ko4Var = j0dVar.b;
                if (ko4Var != null) {
                    ko4Var.postRunnable(new io4(ko4Var, (byte) 0));
                }
                j0dVar.a = null;
            }
            this.F2 = null;
        }
        this.f0.e();
        if (this.G2 != null) {
            this.G2 = null;
        }
        if (this.S3) {
            this.S3 = false;
            cn.r(this.k4);
        }
        if (!z && !this.L8 && !this.M8) {
            Z1(false, true);
        }
        is8 is8Var = this.a1[0];
        while (true) {
            float[] fArr = is8Var.n;
            if (i < fArr.length) {
                is8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                is8Var.a();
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
        float O = cn.O(24.0f);
        ir0 ir0Var = this.T0;
        Property property = View.ALPHA;
        float f9 = 1.0f;
        float f10 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ir0Var, property, f));
        ir0 ir0Var2 = this.T0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(ir0Var2, property2, f2));
        bnb bnbVar = this.r5;
        if (bnbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(bnbVar, property, f8));
        }
        if (this.r5 != null) {
            os8 os8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(os8Var, property, f7));
        }
        qo3 qo3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(qo3Var, property, f3));
        qo3 qo3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(qo3Var2, property2, f4));
        int i = this.g2;
        if (i == 0 || i == 4) {
            CheckBox checkBox = this.R0;
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox, property, f5));
            CheckBox checkBox2 = this.R0;
            if (z) {
                f6 = 0.0f;
            } else {
                f6 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f6));
            CounterView counterView = this.S0;
            if (!z) {
                f9 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f9));
            CounterView counterView2 = this.S0;
            if (!z) {
                f10 = -O;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView2, property2, f10));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
        if (!z && L0()) {
            A(true);
            ne1 ne1Var = this.Y1.f;
            if (ne1Var.e) {
                ne1Var.m(true);
            }
            ne1 ne1Var2 = this.Z1.f;
            if (ne1Var2.e) {
                ne1Var2.m(true);
            }
            this.Y1.f.l();
            this.Z1.f.l();
        }
    }

    public final void y(int i) {
        j2d j2dVar;
        m2d m2dVar = this.J2;
        if (m2dVar != null && m2dVar.d != null && i != m2dVar.l0) {
            m2dVar.l0 = i;
            ArrayList arrayList = m2dVar.S;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                j2dVar = (j2d) m2dVar.S.get(i);
            } else {
                j2dVar = null;
            }
            m2dVar.v0(false, j2dVar);
        }
        if (i == -1) {
            m2d.n0(null, this.V4);
        } else {
            m2d m2dVar2 = this.J2;
            if (m2dVar2 != null) {
                m2d.n0(m2dVar2.Z(i), this.V4);
            }
        }
        O2();
        this.t0.U(null, null);
        try {
            hq.b(0);
            if (bm2.Q().U()) {
                bm2.Q().a0(k0());
            }
            m2d m2dVar3 = this.J2;
            if (m2dVar3 != null) {
                hq.z(m2dVar3.c0());
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void y1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.I8 != null) {
            MediaController.x().c(this.I8);
        }
        if (this.M8 && !this.J8) {
            z = true;
        } else {
            z = false;
        }
        this.M8 = false;
        this.K8 = false;
        this.a8.setVisibility(4);
        if (i == 1) {
            if (this.p8 == this.n8 && this.o8 == this.m8) {
                this.J8 = false;
                is8 is8Var = this.a1[0];
                if (is8Var.h != 0 && is8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                is8Var.f(z3, 0.0f);
                this.a1[0].d(3, false, true);
                if (!z) {
                    u1(this.X4, this.Y4, false, false, this.Z4.d, false, 0L);
                    this.J2.o0(this.c8.getLeftProgress() * this.s8);
                } else {
                    this.K8 = true;
                }
            } else {
                x1(false);
                if (this.I8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new TLRPC.TL_messageActionEmpty();
                    tL_message.dialog_id = this.G5;
                    fi7 fi7Var = new fi7(hwc.w0, tL_message, false, false);
                    this.I8 = fi7Var;
                    fi7Var.k.attachPath = new File(ok4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.I8.r0 = new n0d();
                    n0d n0dVar = this.I8.r0;
                    n0dVar.g = this.l8;
                    n0dVar.h = this.m8;
                    this.I8.r0.i = this.n8;
                    n0d n0dVar2 = this.I8.r0;
                    n0dVar2.n = this.t8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        n0dVar2.o = uri.getPath();
                    } else {
                        n0dVar2.o = uri.getPath();
                    }
                }
                n0d n0dVar3 = this.I8.r0;
                long j = this.w8;
                n0dVar3.a = j;
                long j2 = this.x8;
                n0dVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.s8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    n0dVar3.b = j + 5000000;
                }
                n0dVar3.m = this.q8;
                this.I8.r0.k = this.o8;
                this.I8.r0.l = this.p8;
                this.I8.r0.Y = true;
                this.I8.r0.w = this.s8 * 1000.0f;
                if (!MediaController.x().e0(this.I8, true, true, true)) {
                    this.J8 = true;
                }
                this.M8 = true;
                is8 is8Var2 = this.a1[0];
                if (is8Var2.h != 0 && is8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                is8Var2.f(z2, 0.0f);
                this.a1[0].d(0, false, true);
            }
        } else {
            this.J8 = false;
            this.a1[0].d(3, false, true);
            if (i == 2) {
                u1(this.X4, this.Y4, false, false, this.Z4.d, false, 0L);
                this.J2.o0(this.c8.getLeftProgress() * this.s8);
            }
        }
        this.i0.invalidate();
    }

    public final void y2(boolean z, boolean z2) {
        float f;
        vq8 vq8Var = this.y;
        cn.r(vq8Var);
        int i = 0;
        if (z2) {
            z2(z);
            AnimatorSet animatorSet = this.x;
            if (z) {
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.x = null;
                }
                if (this.U3) {
                    this.U3 = false;
                    z2(true);
                    return;
                }
                cn.h3(vq8Var, 500L);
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
        il1 il1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        il1Var.setAlpha(f);
        il1 il1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        il1Var2.setVisibility(i);
    }

    public final void z(boolean z, boolean z2, float f) {
        if (f != this.x1) {
            this.x1 = f;
            if (this.V4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.x1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + fi7.E0(this.V4.k) + "_" + this.V4.i1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + fi7.E0(this.V4.k) + "_" + this.V4.i1(), this.x1).commit();
                }
            }
            m2d m2dVar = this.J2;
            if (m2dVar != null) {
                m2dVar.u0(this.x1);
            }
            lt8 lt8Var = this.j0;
            if (lt8Var != null) {
                lt8Var.setPlaybackSpeed(this.x1);
            }
        }
        T1(true, z);
        if (z2) {
            this.t0.U(null, null);
        }
    }

    public final int z0(int i) {
        h8c h8cVar = this.z2;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    public final float z1() {
        return A1(true);
    }

    public final void z2(boolean z) {
        float f;
        if (z) {
            this.b1.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.x = animatorSet;
        il1 il1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(il1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new ct8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
