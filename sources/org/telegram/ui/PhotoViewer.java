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
public class PhotoViewer implements r28, m45, l45, fg4 {
    public static Drawable[] i9;
    public static final Paint j9 = new Paint(2);
    public static final HashMap k9 = new HashMap();
    public static DecelerateInterpolator l9;
    public static Paint m9;
    public static final Property n9;
    public static volatile PhotoViewer o9;
    public static volatile PhotoViewer p9;
    public sl2 A0;
    public final boolean[] A1;
    public final fr8 A2;
    public ImageView A3;
    public kd8 A4;
    public qs8 A5;
    public float A6;
    public CharSequence A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final lr8 B2;
    public final ImageView[] B3;
    public kd8 B4;
    public long B5;
    public float B6;
    public boolean B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public bs8 C2;
    public boolean C3;
    public kd8 C4;
    public boolean C5;
    public float C6;
    public ValueAnimator C7;
    public long C8;
    public l8 D0;
    public hzc D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public TLRPC.Document D7;
    public long D8;
    public s6 E0;
    public lga E1;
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
    public fo8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public al0 G4;
    public long G5;
    public float G6;
    public boolean G7;
    public float G8;
    public Activity H;
    public t7 H0;
    public final u83 H1;
    public boolean H2;
    public ImageView H3;
    public al0 H4;
    public pl9 H5;
    public float H6;
    public defpackage.c H7;
    public ns8 H8;
    public ContextThemeWrapper I;
    public t7 I0;
    public u83 I1;
    public xs8 I2;
    public boolean I3;
    public al0 I4;
    public String I5;
    public float I6;
    public final float[] I7;
    public qh7 I8;
    public p40 J;
    public c8 J0;
    public u83 J1;
    public a1d J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public final float[] J7;
    public boolean J8;
    public ImageView K;
    public h40 K0;
    public d17 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public ObjectAnimator K7;
    public boolean K8;
    public Drawable L;
    public r7c L0;
    public d17 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public byte L7;
    public boolean L8;
    public tn0 M;
    public r7c M0;
    public xo8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public qqa M7;
    public boolean M8;
    public boolean N;
    public rl2 N0;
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
    public pa6 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public float O7;
    public final io O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public fs8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public final vp8 P7;
    public io[] P8;
    public bt8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    private Path Q7;
    public RectF Q8;
    public at8 R;
    public CheckBox R0;
    public es8 R1;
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
    public hr0 T0;
    public ef T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public LinearGradient T7;
    public float[] T8;
    public hr8 U;
    public FrameLayout U0;
    public us8 U1;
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
    public a1d V2;
    public long V3;
    public qh7 V4;
    public boolean V5;
    public byte V6;
    public Matrix V7;
    public RenderNode V8;
    public Paint W;
    public oo3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Matrix W7;
    public final txb W8;
    public int X;
    public xk5 X0;
    public gs8 X1;
    public boolean X2;
    public cr8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public final int[] X7;
    public final jv6 X8;
    public int Y;
    public ue2 Y0;
    public mr8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public et8 Y7;
    public boolean Y8;
    public int Z;
    public TextView Z0;
    public nr8 Z1;
    public boolean Z2;
    public f24 Z3;
    public final vs8 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public ue2 Z7;
    public lu8 Z8;
    public final ep0 a = new ep0(0, this, k93.h, 380, false);
    public float a0;
    public final ir8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public TLRPC.BotInlineResult a5;
    public float a6;
    public final ArrayList a7;
    public RadialProgressView a8;
    public float a9;
    public final boolean b;
    public tq8 b0;
    public gl1 b1;
    public ff6 b2;
    public boolean b3;
    public byte b4;
    public tz5 b5;
    public float b6;
    public final SparseArray[] b7;
    public FrameLayout b8;
    public boolean b9;
    public int c;
    public jo0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public tz5 c5;
    public float c6;
    public final ArrayList c7;
    public jr8 c8;
    public boolean c9;
    public ct8 d;
    public hp9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final uf2 d4;
    public ufa d5;
    public float d6;
    public final ArrayList d7;
    public TextView d8;
    public final RectF d9;
    public boolean e;
    public hp9 e0;
    public ImageView e1;
    public y42 e2;
    public String e3;
    public final VideoFramesRewinder e4;
    public final String[] e5;
    public float e6;
    public final ArrayList e7;
    public AnimatorSet e8;
    public boolean e9;
    public boolean f;
    public so0 f0;
    public ImageView f1;
    public gf6 f2;
    public String f3;
    public final wr8 f4;
    public dt8 f5;
    public float f6;
    public final ArrayList f7;
    public long f8;
    public boolean f9;
    public wo0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final n40 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public long g8;
    public final vp8 g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public fx7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public long h8;
    public final er8 h9;
    public ys8 i0;
    public e7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public volatile int i8;
    public ls8 j0;
    public ym6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public volatile int j8;
    public z k0;
    public kr8 k1;
    public boolean k2;
    public boolean k3;
    public final lr8 k4;
    public TL_iv.PageBlock k5;
    public float k6;
    public tz5 k7;
    public int k8;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public it8 l3;
    public final lr8 l4;
    public vz5 l5;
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
    public zs8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public vyc n1;
    public ho n2;
    public ValueAnimator n3;
    public wx1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public ss5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public c1d o7;
    public volatile int o8;
    public TextView p0;
    public dq5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public volatile int p8;
    public TextView q0;
    public ahc q1;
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
    public q4b r3;
    public Runnable r4;
    public cmb r5;
    public AnimatorSet r6;
    public final vp8 r7;
    public volatile int r8;
    public boolean s;
    public t7 s0;
    public ht8 s1;
    public g06 s2;
    public ImageView s3;
    public dt8 s4;
    public jt8 s5;
    public AnimatorSet s6;
    public c8 s7;
    public float s8;
    public t7 t0;
    public ra2 t1;
    public boolean t2;
    public i1d t3;
    public dt8 t4;
    public ArrayList t5;
    public n45 t6;
    public zl6 t7;
    public int t8;
    public c8 u0;
    public ImageReceiver u1;
    public lp7 u2;
    public wb u3;
    public boolean u4;
    public or8 u5;
    public boolean u6;
    public final rp u7;
    public volatile boolean u8;
    public x7 v0;
    public boolean v1;
    public boolean v2;
    public xr8 v3;
    public boolean v4;
    public qs8 v5;
    public final DecelerateInterpolator v6;
    public gf6 v7;
    public volatile boolean v8;
    public int w;
    public c8 w0;
    public final vp8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public u51 w7;
    public long w8;
    public AnimatorSet x;
    public c8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final vp8 x4;
    public qs8 x5;
    public float x6;
    public int x7;
    public long x8;
    public final vp8 y;
    public l8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public qs8 y5;
    public float y6;
    public final ab3 y7;
    public float y8;
    public c8 z0;
    public final GradientDrawable[] z1;
    public z6c z2;
    public mu8 z3;
    public String z4;
    public qs8 z5;
    public float z6;
    public boolean z7;
    public float z8;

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
            gf6 gf6Var = photoViewer.v7;
            if (gf6Var != null) {
                gf6Var.b(!this.e);
            }
            gf6 gf6Var2 = photoViewer.f2;
            if (gf6Var2 != null) {
                gf6Var2.b(!this.e);
            }
            y42 y42Var = photoViewer.e2;
            if (y42Var != null) {
                boolean z2 = this.e;
                y42Var.K1.u();
                if (y42Var.w4 != z2) {
                    y42Var.w4 = z2;
                    m42 m42Var = y42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                    if (m42Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !y42Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                g92 g92Var = chatAttachAlertPhotoLayout.h0;
                                if (g92Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(g92Var.isFrontface());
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
            dt8 dt8Var;
            Drawable[] drawableArr = PhotoViewer.i9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !cn.S1() && (dt8Var = photoViewer.f5) != null && dt8Var.m != null) {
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
            if (getAlpha() != 0 && (vk8Var = this.d) != null) {
                cn.g3(vk8Var);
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
                int d = (int) hd9.d(1.0f, this.n, cn.M(5.0f), (int) rectF.centerY());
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
                accessibilityNodeInfo.setContentDescription(uo6.G(i, "PhotosSelected", new Object[0]));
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
            n9 = new sq8();
        } else {
            n9 = new q02(Float.class, "progress", (byte) 2);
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
        this.y = new vp8(this, (byte) 20);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new hp9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new ir8[3];
        this.w1 = new vp8(this, (byte) 21);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new fr8(this);
        this.B2 = new lr8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new uf2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new wr8(this, videoFramesRewinder);
        this.g4 = new n40(this);
        this.k4 = new lr8(this, (byte) 1);
        this.l4 = new lr8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new vp8(this, (byte) 22);
        this.D4 = new ImageReceiver(null);
        this.E4 = new in(this, (byte) 5);
        this.F4 = new ImageReceiver(null);
        this.G4 = new al0(1, new vp8(this, (byte) 23));
        this.H4 = new al0(1, new vp8(this, (byte) 23));
        this.I4 = new al0(1, new vp8(this, (byte) 23));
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
        this.r7 = new vp8(this, (byte) 24);
        this.u7 = new rp(new int[]{v28.r, v28.s, v28.Y, v28.X, v28.k3});
        this.y7 = new ab3();
        this.I7 = new float[]{1.0f};
        this.J7 = new float[]{1.0f};
        this.P7 = new vp8(this, (byte) 25);
        this.X7 = new int[2];
        this.f8 = -1L;
        this.g8 = -1L;
        this.h8 = -1L;
        this.j8 = -1;
        this.O8 = new io(new vp8(this, (byte) 23), 180L, k93.g);
        this.W8 = new Object();
        this.X8 = new jv6();
        this.d9 = new RectF();
        this.g9 = new vp8(this, (byte) 26);
        this.h9 = new er8(this);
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

    public static Bitmap F(Bitmap bitmap, d17 d17Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = d17Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (d17Var.e * f), (int) (d17Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && d17Var.l) {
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
            matrix.postRotate(d17Var.d + i8);
            matrix.postTranslate(d17Var.a * f, d17Var.b * f2);
            float f3 = d17Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            rk4.g(th, true);
            return null;
        }
    }

    public static boolean O0(qh7 qh7Var) {
        if (o9 != null && !o9.E3 && o9.e && qh7Var != null && o9.V4 != null && o9.V4.i1() == qh7Var.i1() && qh7.E0(o9.V4.k) == qh7.E0(qh7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(qh7 qh7Var) {
        if (p9 != null && qh7Var != null && p9.V4 != null && p9.V4.i1() == qh7Var.i1() && qh7.E0(p9.V4.k) == qh7.E0(qh7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean Q0(qh7 qh7Var) {
        boolean z;
        if (o9 != null && !o9.E3 && o9.e && !o9.u4 && qh7Var != null) {
            qh7 qh7Var2 = o9.V4;
            if (qh7Var2 == null && o9.d != null) {
                qh7Var2 = o9.d.V();
            }
            if (qh7Var2 != null && qh7Var2.i1() == qh7Var.i1() && qh7.E0(qh7Var2.k) == qh7.E0(qh7Var.k)) {
                z = true;
                if (z && p9 != null) {
                    if (p9.e && !p9.u4 && qh7Var != null && p9.V4 != null && p9.V4.i1() == qh7Var.i1() && qh7.E0(p9.V4.k) == qh7.E0(qh7Var.k)) {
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

    public static int U(e17 e17Var) {
        if (e17Var.d()) {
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
        if (Build.VERSION.SDK_INT >= 31 && xwa.o() >= 2 && !cn.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(qh7 qh7Var) {
        if (qh7Var != null && qh7.X4(qh7Var.k)) {
            if (qh7Var.z0 || qh7Var.y0 || qh7Var.N2(true) || (qh7Var.B() && xwa.v0)) {
                boolean z = xwa.a;
                if (ml6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String o0(tz5 tz5Var) {
        if (tz5Var != null && tz5Var.p == 2) {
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

    public static CharSequence t1(qh7 qh7Var) {
        if (qh7Var.k == null) {
            return "";
        }
        Spannable O5 = qh7.O5(s24.m(new SpannableStringBuilder(qh7Var.k.translatedText.text), d7c.i2.getFontMetricsInt(), false, null, 0), qh7Var.k.translatedText.entities, d7c.i2.getFontMetricsInt(), false);
        if (qh7.N(O5)) {
            try {
                cn.c(O5, 5, false, true);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        qh7.h(qh7Var.a4(), O5, true, 0, 0, true);
        qh7.b(O5, qh7Var.k.translatedText.entities, qh7Var.a4(), true, true, true, 0);
        if (qh7.X4(qh7Var.k)) {
            qh7.h(qh7Var.a4(), O5, true, 3, (int) qh7Var.P0(), false);
        } else if (qh7Var.U3() || qh7.d5(qh7Var.k)) {
            qh7.h(qh7Var.a4(), O5, true, 4, (int) qh7Var.P0(), false);
        }
        return O5;
    }

    public static String y0() {
        File B = mk4.B(4);
        return new File(B, xwa.p() + "_temp.jpg").getAbsolutePath();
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
        ls8 ls8Var = this.j0;
        if (ls8Var != null && ls8Var.y) {
            return ls8Var.getVideoDuration();
        }
        a1d a1dVar = this.J2;
        if (a1dVar == null) {
            return 0L;
        }
        return a1dVar.U();
    }

    public final float A1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int i0 = i0(this.w4);
            if (i0 == 0) {
                i0 = cn.q.x;
            }
            float h = bs1.h(20.0f, i0, 1) / i0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof l17) {
                        l17 l17Var = (l17) obj;
                        if ((l17Var.J / 90) % 2 != 0) {
                            p = l17Var.G;
                            n = l17Var.F;
                        } else {
                            p = l17Var.F;
                            n = l17Var.G;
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
        fs8 fs8Var = this.P1;
        Activity activity = this.H;
        vp8 vp8Var = new vp8(this, (byte) 1);
        if (fs8Var.q1) {
            fs8Var.t0(false);
        } else if (fs8Var.P1) {
            fs8Var.d0(true);
        } else if (fs8Var.x0 && fs8Var.w0 != null) {
            fs8Var.o0(null, true);
        } else if (fs8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fs8Var.v1, activity);
            String M0 = uo6.M0(2131746843, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            efVar.V = uo6.M0(2131751328, null);
            alertDialog$Builder.j(uo6.M0(2131747145, null), new w55(vp8Var, (byte) 21));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            c2(alertDialog$Builder);
        } else {
            vp8Var.run();
        }
    }

    public final int B0() {
        int measuredHeight;
        int g0 = g0();
        ys8 ys8Var = this.i0;
        if (ys8Var != null && (measuredHeight = ys8Var.getMeasuredHeight()) > 0) {
            return Math.min(g0, measuredHeight);
        }
        return g0;
    }

    public final void B1() {
        if (!K0()) {
            qh7 qh7Var = this.V4;
            if (qh7Var == null || !qh7Var.C4()) {
                lr8 lr8Var = this.B2;
                cn.r(lr8Var);
                cn.h3(lr8Var, 3000L);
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
                ht8 ht8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(ht8Var, property, f3));
                ht8 ht8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -cn.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(ht8Var2, property2, f4));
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
                    this.F1.addListener(new ur8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            ht8 ht8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ht8Var3.setAlpha(f);
            ht8 ht8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -cn.M(10.0f);
            }
            ht8Var4.setTranslationY(f2);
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
        vi9 x;
        vs8 vs8Var = this.Z4;
        ArrayList arrayList = vs8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zyc zycVar = (zyc) vs8Var.e.get(i);
                if (zycVar.a == 0 && (zycVar.b & 1) != 0) {
                    View view = zycVar.I;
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
        a1d a1dVar;
        a1d a1dVar2;
        if (this.J2 == null) {
            ls8 ls8Var = this.j0;
            if (ls8Var != null && ls8Var.y) {
                z = ls8Var.K;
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
                if (Math.abs(this.c8.getProgress() - this.c8.getRightProgress()) < 0.01f || ((a1dVar2 = this.J2) != null && a1dVar2.S() == this.J2.U())) {
                    E1(this.c8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.c8.getRightProgress()) < 0.01f || ((a1dVar = this.J2) != null && a1dVar.S() == this.J2.U())) {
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
        lu8 lu8Var = this.Z8;
        if (z) {
            lu8Var.a(new zo0((byte) 20));
            cn.g3(new vp8(this, (byte) 14));
            return;
        }
        lu8Var.a(new bq8(this, (byte) 3));
    }

    public final void D1(long j) {
        ls8 ls8Var = this.j0;
        if (ls8Var != null && ls8Var.y) {
            ls8Var.i(j);
        } else {
            a1d a1dVar = this.J2;
            if (a1dVar != null) {
                a1dVar.o0(j);
            }
        }
        R2();
    }

    public final void D2() {
        View view = this.W3;
        if (view != null) {
            ir8 ir8Var = this.a1[0];
            int i = ir8Var.h;
            if (ir8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(uo6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(uo6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(uo6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(uo6.M0(2131754926, "AccActionPause"));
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
        fo8 fo8Var = new fo8(this.I, this.z2);
        this.G1 = fo8Var;
        fo8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.b8) - 1, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new rq8(this));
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
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            a1dVar.o0(f * ((float) a1dVar.U()));
            return;
        }
        ls8 ls8Var = this.j0;
        if (ls8Var != null) {
            ls8Var.i(f * ls8Var.getVideoDuration());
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
            bt8 bt8Var = this.Q;
            ValueAnimator valueAnimator = bt8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                bt8Var.n = null;
            }
            bt8Var.r = f;
            bt8Var.c[0].setRightPadding((int) f);
            bt8Var.d.setRightPadding(f);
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
        SharedPreferences g1 = cq7.g1();
        int i2 = this.j8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = g1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        gx3 q = gx3.q(this.X);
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
        } else if (obj instanceof l17) {
            charSequence = ((l17) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof p17)) {
            charSequence = ((p17) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(co.cloneSpans(charSequence, 3));
        }
        r04 editText = d0().f.getEditText();
        wx1 wx1Var = this.n4;
        if (wx1Var != null && ((encryptedChat = wx1Var.h) == null || cn.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void G() {
        d17 d17Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            d17Var = new d17();
            d17Var.k = this.H1.i;
        } else {
            d17Var = this.Z4.c;
        }
        d17 d17Var2 = d17Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        cmb cmbVar = this.r5;
        if (cmbVar != null && cmbVar.getSourceBitmap() != null) {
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
        es8 es8Var = new es8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, d17Var2);
        this.R1 = es8Var;
        es8Var.s.setOnClickListener(new wp8(this, (byte) 5));
        this.R1.w.setOnClickListener(new wp8(this, (byte) 6));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, eff.c(-1.0f, -1));
        this.S1 = false;
    }

    public final void G0() {
        fo8 fo8Var = this.G1;
        if (fo8Var != null) {
            fo8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            b93 b93Var = this.G1.b;
            b93Var.q();
            CropAreaView cropAreaView2 = b93Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        bzc bzcVar;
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
        d17 d17Var;
        d17 d17Var2;
        TLRPC.Chat chat;
        int i3;
        wx1 wx1Var;
        g06 g06Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!L0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (g06Var = this.s2) != null) {
                    TLObject tLObject = g06Var.a;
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
                    le0 le0Var = new le0((z6c) null);
                    view.e = new Path();
                    le0Var.q(yuc.h(yuc.w0).f());
                    imageReceiver.T(yuc.h(yuc.w0).f(), le0Var, null);
                    imageReceiver2.T(yuc.h(yuc.w0).f(), le0Var, null);
                    Drawable drawable = context.getDrawable(2131232071);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    ys8 ys8Var = this.i0;
                    fo8 fo8Var = this.G1;
                    le0Var.k(tLObject2);
                    imageReceiver.T(tLObject2, le0Var, null);
                    view.c = ys8Var;
                    view.d = fo8Var;
                    efVar.Z = view;
                    if (this.s2.c == 1) {
                        if (yuc.h(this.X).n == j) {
                            efVar.X = cn.W2(uo6.M0(2131745055, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            efVar.X = cn.W2(uo6.a0(null, null, 2131745056, str2, str2));
                        }
                        if (this.K4) {
                            M0 = uo6.M0(2131745053, "SetVideo");
                        } else {
                            M0 = uo6.M0(2131745075, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            efVar.X = cn.W2(uo6.a0(null, null, 2131743845, str2));
                        } else {
                            efVar.X = cn.W2(uo6.a0(null, null, 2131743856, str2));
                        }
                        M0 = uo6.M0(2131743854, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), new qe8((byte) 10));
                    alertDialog$Builder.j(str4, new we() {
                        @Override
                        public final void y(ef efVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.i9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    efVar.M = d7c.Yg;
                    efVar.U0 = true;
                    efVar.k(mr2.p(-15461356, 204));
                    efVar.show();
                    efVar.p(d7c.v0(null, d7c.Wg, false));
                    efVar.setOnDismissListener(new dm3(this, (byte) 1));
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
                            rk4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                f();
            }
            if (!z2 && (wx1Var = this.n4) != null) {
                TLRPC.Chat chat2 = wx1Var.e;
                if (wx1Var.j() != null || ((fh2.T(chat2) && chat2.megagroup) || !fh2.T(chat2))) {
                    cq7.w1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            bzc l0 = l0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof e17) {
                    ((e17) obj).s = l0;
                }
            }
            wx1 wx1Var2 = this.n4;
            if (wx1Var2 != null && (chat = wx1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && l0 == null) {
                    if (!fh2.p(chat)) {
                        bxb.v(null, 2131749201, new b61(this.i0, this.z2), null);
                        return;
                    }
                } else if (!fh2.u(chat)) {
                    bxb.v(null, 2131749197, new b61(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (l0 != null) {
                long j3 = ((float) l0.q) * 0.9f;
                if ((j3 > 2097152000 && !yuc.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        y42 y42Var = this.e2;
                        new ph6(6, yuc.w0, null, y42Var.b.getContext(), y42Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
                    if (obj2 instanceof l17) {
                        l17 l17Var = (l17) obj2;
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
                        cmb cmbVar = this.r5;
                        if (cmbVar != null && cmbVar.m0 && cmbVar.getSourceBitmap() != null) {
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
                            u83 u83Var = this.H1;
                            int i4 = u83Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = u83Var.j;
                            float f13 = u83Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            vs8 vs8Var = this.Z4;
                            if (i5 == 1 || u83Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    d17 d17Var3 = vs8Var.c;
                                    if (d17Var3 != null && d17Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    xs8 xs8Var = this.I2;
                                    if (xs8Var != null) {
                                        xs8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                d17 d17Var4 = vs8Var.c;
                                if (d17Var4 != null) {
                                    f7 = d17Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f16 / min) / pl4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(u83Var.d * 1.0f, u83Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(bxb.C(u83Var.b, f14, min, 1.0f), bxb.C(u83Var.c, f15, min, 1.0f));
                                float f18 = u83Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (d17Var2 = vs8Var.c) != null && d17Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, pl4.h(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = l17Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                zyc a = ((zyc) obj3).a();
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
                                if (l17Var.w && (d17Var = l17Var.A) != null) {
                                    a.e = (float) (a.e - ((d17Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = qh7.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            bzc bzcVar2 = new bzc();
                            bzcVar2.J = true;
                            bzcVar2.k = 512;
                            bzcVar2.h = 512;
                            bzcVar2.l = 512;
                            bzcVar2.i = 512;
                            bzcVar2.H = arrayList;
                            long k = Utilities.k(l17Var.t, 2999L, 800L);
                            bzcVar2.r = k;
                            bzcVar2.w = k;
                            bzcVar2.m = 200000;
                            bzcVar2.n = 30;
                            z5 = true;
                            bzcVar2.O = true;
                            bzcVar2.q = 262144L;
                            bzcVar = bzcVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            bzcVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = sz5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        mk4.I(yuc.w0);
                        String file = mk4.M(W, "webp", z5, z5).toString();
                        if (bzcVar != null) {
                            bzcVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && s24.g(str7) != null) {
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
                        n13 e = n13.e();
                        cmb cmbVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        qr8 qr8Var = new qr8(this, file, bzcVar, l17Var, z, i, i2, z3);
                        j13 j13Var = e.U;
                        Activity X = cn.X(cmbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(qr8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = bzcVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new ab3(), 0);
                            cn.r(j13Var);
                            cn.h3(j13Var, 16L);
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
                    cn.h3(new lq8(this, b), 200L);
                } else {
                    C(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        qh7 qh7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (qh7Var = (qh7) arrayList.get(this.S4)) != null) {
            if (this.p5 && (message = qh7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, onc.D0())) {
                K1(qh7Var, t1(qh7Var), false, true);
            } else {
                K1(qh7Var, qh7Var.z, this.p5, true);
            }
        }
    }

    public final void H() {
        int p;
        int n;
        d17 d17Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                xyc xycVar = (xyc) textureView;
                p = xycVar.getVideoWidth();
                n = xycVar.getVideoHeight();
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
            vs8 vs8Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                d17Var = new d17();
                d17Var.k = this.H1.i;
            } else {
                d17Var = vs8Var.c;
            }
            d17 d17Var2 = d17Var;
            pa6 pa6Var = new pa6(this.k0, false, new bq8(this, (byte) 2));
            pa6Var.f = true;
            pa6Var.g = true;
            this.O1 = pa6Var;
            if (this.w4 == 3) {
                z = false;
            }
            pa6Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            fs8 fs8Var = new fs8(this, activity, activity, i2, bitmap2, m, this.E4.Y, vs8Var.e, d17Var2, new vp8(this, (byte) 11), this.z2);
            this.P1 = fs8Var;
            ho0 c = this.c0.c(fs8Var.G0, null, false);
            c.q(che.i(this.z2));
            fs8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), eff.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new vp8(this, (byte) 12));
            this.P1.getCancelView().setOnClickListener(new wp8(this, (byte) 9));
            this.P1.q0(cn.M(126.0f));
            this.P1.setOffsetTranslationX(-cn.M(12.0f));
        }
    }

    public final void H0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.H0(int):void");
    }

    public final void H1(g06 g06Var) {
        String str;
        int i;
        TLRPC.User user;
        this.s2 = g06Var;
        if (this.g2 == 1) {
            if (U2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (g06Var != null && (user = g06Var.b) != null && g06Var.c == 1 && this.s2.d) {
                boolean z = g06Var.e;
                fo8 fo8Var = this.G1;
                String str2 = user.first_name;
                if (z) {
                    fo8Var.setSubtitle(uo6.a0(null, null, 2131745068, str2));
                } else {
                    fo8Var.setSubtitle(uo6.a0(null, null, 2131745069, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (g06Var != null) {
            if (g06Var.c == 2) {
                if (g06Var.e) {
                    str = "SuggestVideo";
                    i = 2131743846;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743857;
                }
                Y1(uo6.M0(i, str));
            }
            if (g06Var.e) {
                this.d8.setText(uo6.M0(2131745091, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = d7c.ig;
        int z0 = z0(i);
        oo3 oo3Var = this.W0;
        if (oo3Var != null) {
            oo3Var.k();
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
        ue2 ue2Var = this.Y0;
        if (ue2Var != null) {
            ((TextView) ue2Var.b).setTextColor(z0);
        }
        ue2 ue2Var2 = this.Z7;
        if (ue2Var2 != null) {
            ((TextView) ue2Var2.b).setTextColor(z0);
        }
        fs8 fs8Var = this.P1;
        if (fs8Var != null) {
            fs8Var.updateColors();
        }
        xo8 xo8Var = this.M1;
        if (xo8Var != null) {
            ImageView imageView6 = xo8Var.F0;
            ImageView imageView7 = xo8Var.E0;
            ImageView imageView8 = xo8Var.D0;
            z6c z6cVar = xo8Var.M0;
            TextView textView = xo8Var.k0;
            if (textView != null) {
                textView.setTextColor(d7c.u0(i, z6cVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, z6cVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, z6cVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, z6cVar), mode));
            }
            xo8Var.e();
        }
        mr8 mr8Var = this.Y1;
        if (mr8Var != null) {
            mr8Var.H(this.z2);
        }
        nr8 nr8Var = this.Z1;
        if (nr8Var != null) {
            nr8Var.H(this.z2);
        }
        jr8 jr8Var = this.c8;
        if (jr8Var != null) {
            jr8Var.invalidate();
        }
        ht8 ht8Var = this.s1;
        if (ht8Var != null) {
            int childCount = ht8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof lp8) {
                    ((lp8) childAt).c.b(d7c.Q9, d7c.R9, d7c.P9);
                }
            }
        }
        cr8 cr8Var = this.X3;
        if (cr8Var != null) {
            cr8Var.N0(true);
        }
    }

    public final void I() {
        it8 it8Var = new it8(this.i0.getContext(), this);
        this.l3 = it8Var;
        this.i0.addView(it8Var, eff.e(-1, 48, 83));
        ap8 ap8Var = new ap8(this, (byte) 2);
        vr8 vr8Var = new vr8(this, ap8Var);
        wb wbVar = new wb((byte) 27, this.i0.getContext(), this);
        this.u3 = wbVar;
        wbVar.setAccessibilityDelegate(vr8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, eff.c(-1.0f, -1));
        i1d i1dVar = new i1d(this.u3);
        this.t3 = i1dVar;
        i1dVar.z = cn.M(2.0f);
        i1d i1dVar2 = this.t3;
        i1dVar2.k = 872415231;
        i1dVar2.l = 872415231;
        i1dVar2.m = -1;
        i1dVar2.n = -1;
        i1dVar2.A = 1509949439;
        i1dVar2.j = ap8Var;
        xr8 xr8Var = new xr8(this, this.i0.getContext(), new cq8(this));
        this.v3 = xr8Var;
        xr8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, eff.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        q4b q4bVar = new q4b(this.i0.getContext());
        this.r3 = q4bVar;
        q4bVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, eff.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232267);
        this.s3.setContentDescription(uo6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(d7c.d0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, eff.e(48, 48, 53));
        this.s3.setOnClickListener(new kq8(this, (byte) 6));
    }

    public final void I0() {
        cmb cmbVar = this.r5;
        if (cmbVar == null || !cmbVar.c0) {
            hp9 hp9Var = this.d0;
            if (hp9Var != null) {
                Iterator it = hp9Var.iterator();
                while (it.hasNext()) {
                    fo0 fo0Var = ((ho0) it.next()).k0;
                    if (fo0Var != null) {
                        fo0Var.h = true;
                    }
                }
            }
            hp9 hp9Var2 = this.e0;
            if (hp9Var2 != null) {
                Iterator it2 = hp9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            mr8 mr8Var = this.Y1;
            if (mr8Var != null) {
                mr8Var.m();
            }
            nr8 nr8Var = this.Z1;
            if (nr8Var != null) {
                nr8Var.m();
            }
            qs8 qs8Var = this.v5;
            if (qs8Var != null) {
                qs8Var.invalidate();
            }
            qs8 qs8Var2 = this.x5;
            if (qs8Var2 != null) {
                qs8Var2.invalidate();
            }
            qs8 qs8Var3 = this.y5;
            if (qs8Var3 != null) {
                qs8Var3.invalidate();
            }
            qs8 qs8Var4 = this.z5;
            if (qs8Var4 != null) {
                qs8Var4.invalidate();
            }
            qs8 qs8Var5 = this.A5;
            if (qs8Var5 != null) {
                qs8Var5.invalidate();
            }
            jr8 jr8Var = this.c8;
            if (jr8Var != null && jr8Var.u0) {
                jr8Var.invalidate();
            }
            ys8 ys8Var = this.i0;
            if (ys8Var != null) {
                ys8Var.invalidate();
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
        ys8 ys8Var;
        int i;
        if (this.g2 != 1 && (ys8Var = this.i0) != null) {
            if (!z) {
                if (ys8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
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

    public final void J(n17 n17Var) {
        xo0 xo0Var;
        if (this.F2 == null) {
            bs8 bs8Var = new bs8((byte) 0, this.H, this);
            this.C2 = bs8Var;
            bs8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, eff.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                xyc xycVar = new xyc(this.J2, this.H);
                this.f0.e();
                so0 so0Var = this.f0;
                xycVar.s = so0Var;
                io4 io4Var = xycVar.b;
                if (io4Var != null && (xo0Var = io4Var.M) != null) {
                    so0 so0Var2 = xo0Var.t;
                    if (so0Var2 != null && so0Var2.m != null) {
                        so0Var2.m = null;
                    }
                    xo0Var.t = so0Var;
                    if (so0Var != null && so0Var.m != xo0Var) {
                        so0Var.m = xo0Var;
                        so0Var.d();
                    }
                }
                if (n17Var != null) {
                    xycVar.setDelegate(new hq8(n17Var, (byte) 0));
                }
                this.F2 = xycVar;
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
                this.C2.addView(this.F2, eff.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, eff.e(-1, -1, 17));
            }
            xs8 xs8Var = new xs8(this.H, this);
            this.I2 = xs8Var;
            xs8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, eff.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, eff.e(-1, -1, 17));
            }
        }
    }

    public final void J0() {
        lu8 lu8Var = this.Z8;
        if (lu8Var != null) {
            lu8Var.e();
        }
    }

    public final void J1() {
        xyc xycVar;
        xyc xycVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((xycVar2 = (xyc) this.F2) != null && xycVar2.getVideoWidth() > 0 && xycVar2.getVideoHeight() > 0)) {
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
                    fo8 fo8Var = this.G1;
                    if (this.v1) {
                        xycVar = (xyc) this.F2;
                    } else {
                        xycVar = null;
                    }
                    fo8Var.b(bitmap, i2, false, false, this.H1, xycVar, this.Z4.c);
                }
            }
        }
    }

    public final void J2(float f) {
        int i0;
        int g0;
        boolean z;
        View view;
        bs8 bs8Var = this.C2;
        if (bs8Var != null && bs8Var.getVisibility() == 0 && this.K3) {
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
        d17 d17Var = this.Z4.c;
        if (d17Var != null) {
            f2 *= d17Var.e;
            f3 *= d17Var.f;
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
        fs8 fs8Var = this.P1;
        if (fs8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = fs8Var.b1;
            boolean z2 = !z;
            if (fs8Var.H1 != z2) {
                fs8Var.H1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                k09.u(animate.alpha(f4), k93.h, 240L);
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
        this.r6.setInterpolator(k93.f);
        this.r6.addListener(new ur8(this, (byte) 0));
        this.r6.start();
        z83 z83Var = this.G1.b.P;
        if (z83Var != null) {
            z = z83Var.j;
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
            rk4.g(e, true);
            return false;
        }
    }

    public final void K1(qh7 qh7Var, CharSequence charSequence, boolean z, boolean z2) {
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
                        this.T0.addView(this.U1, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        gs8 gs8Var = new gs8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = gs8Var;
                        this.U1.setScrollView(gs8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, eff.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (qh7Var != null && qh7Var.C4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(d7c.X(620756991, 369098751, 8, 8));
                            slf.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(cn.o());
                            this.V1.addView(this.W1, eff.e(-2, -2, 17));
                            this.V1.setOnClickListener(new wp8(this, (byte) 4));
                        }
                        cn.F2(this.V1);
                        this.W1.setText(qh7Var.Y0);
                        this.d2.addView(this.V1, eff.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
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
                us8 us8Var = this.U1;
                if (z2) {
                    currentView = us8Var.getNextView();
                } else {
                    currentView = us8Var.getCurrentView();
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
                        TransitionSet duration = new TransitionSet().addTransition(new hs8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new hs8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new js8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    gs8 gs8Var2 = this.X1;
                    if (gs8Var2 != null) {
                        gs8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    d7c.H(null, true);
                    if (qh7Var == null || !this.p5 || (message = qh7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, onc.D0())) {
                        if (qh7Var != null && !qh7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            qh7Var.c(spannableString, true, false);
                            if (qh7.X4(qh7Var.k)) {
                                qh7.h(qh7Var.a4(), spannableString, false, 3, (int) qh7Var.P0(), false);
                            }
                            cloneSpans = s24.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = s24.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (qh7Var != null && qh7Var.C4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(qh7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) qh7Var.S0);
                            spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new os8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        us8 us8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        us8Var2.a(cloneSpans, z2, z7);
                        gs8 gs8Var3 = this.X1;
                        if (gs8Var3 != null) {
                            gs8Var3.H(gs8Var3.getWidth(), gs8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    us8 us8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    us8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    us8 us8Var4 = this.U1;
                    if (z10) {
                        us8Var4.a(uo6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        us8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        us8 us8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        us8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof ts8) {
                    ((ts8) this.U1.getCurrentView()).setLoading(z);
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
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            if (!hq.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            a1dVar.s0(z);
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
                this.Q.a(uo6.M0(2131744806, "SoundMuted"), true);
            }
            fx7 fx7Var = this.h1;
            fx7Var.e = true;
            fx7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            jr8 jr8Var = this.c8;
            if (i == 1) {
                jr8Var.setMaxProgressDiff(9600.0f / this.s8);
                this.c8.setMode(1);
                Q2();
                return;
            }
            jr8Var.setMaxProgressDiff(1.0f);
            this.c8.setMode(0);
            return;
        }
        this.Q.a(this.N8, true);
        fx7 fx7Var2 = this.h1;
        fx7Var2.e = false;
        fx7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.c8.setMaxProgressDiff(1.0f);
        this.c8.setMode(0);
    }

    public final boolean L(float f, boolean z, Runnable runnable) {
        fo8 fo8Var;
        float f2;
        if (this.r6 == null && (fo8Var = this.G1) != null) {
            fo8Var.b.i();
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
                    d17 d17Var = this.Z4.c;
                    if (d17Var != null) {
                        p = (int) (p * d17Var.e);
                        n = (int) (n * d17Var.f);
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
            ofFloat.addUpdateListener(new i12(this, f, this.G1.c.getRotation(), (byte) 6));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(k93.f);
            this.r6.addListener(new it4(this, f, runnable, (byte) 3));
            this.r6.start();
            if (Math.abs(this.G1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean L0() {
        ve1 d0 = d0();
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
            lu8 lu8Var = this.Z8;
            if (lu8Var != null) {
                this.Z8 = null;
                lu8Var.b();
            }
            qqa qqaVar = this.M7;
            if (qqaVar != null) {
                qqaVar.a();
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
                rk4.g(e, true);
            }
            vz5 vz5Var = this.l5;
            if (vz5Var != null) {
                vz5Var.a();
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
                tz5 tz5Var = (tz5) this.c7.get(this.R4);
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
                } else if (tz5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = tz5Var.f;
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
                vz5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new bh6(this, o, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean N0(zs8 zs8Var) {
        if (zs8Var != null) {
            Object g = zs8Var.g();
            if (g instanceof qh7) {
                qh7 qh7Var = (qh7) g;
                if (qh7Var.k != null) {
                    if (cq7.w1(this.X).I2(qh7.E0(qh7Var.k)) || qh7Var.k.noforwards || qh7Var.H2()) {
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
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.j8)), this.i8);
        edit.commit();
        T2();
        Q2();
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.u83 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, u83):void");
    }

    public final void O2() {
        x0d x0dVar;
        x0d x0dVar2;
        int i;
        int i2;
        String str;
        x0d x0dVar3;
        x0d Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        qh7 qh7Var;
        a1d a1dVar;
        x0d x0dVar4;
        int i3;
        x0d x0dVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            M2();
        }
        a1d a1dVar2 = this.J2;
        String str12 = "";
        if (a1dVar2 != null && a1dVar2.Y() > 1) {
            this.x0.setRightIcon(2131232074);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            a1d a1dVar3 = this.J2;
            int T = a1dVar3.T();
            if (T >= 0 && T < a1dVar3.Y()) {
                x0dVar = a1dVar3.Z(T);
            } else {
                x0dVar = null;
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
                textView.setText(uo6.M0(2131746017, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(16.0f), cn.M(9.0f), cn.M(16.0f), cn.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, eff.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) uo6.M0(2131746019, null));
                        if (i5 == this.J2.l0 && x0dVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (xwa.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(x0dVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(x0dVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(x0dVar.b())).append((CharSequence) "p");
                            }
                            x0dVar4 = x0dVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(d7c.q1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            x0dVar5 = x0dVar4;
                        } else {
                            x0dVar4 = x0dVar;
                            i3 = T2;
                            x0dVar5 = null;
                        }
                    } else {
                        x0dVar4 = x0dVar;
                        i3 = T2;
                        x0d Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746016, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746026, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746028, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746031, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746021, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746022, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746023, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746024, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) uo6.M0(2131746029, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (xwa.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(d7c.q1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        x0dVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.y7);
                    if (xwa.N0 && x0dVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = x0dVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            z0d z0dVar = (z0d) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(z0dVar.m)) {
                                sb.append(z0dVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(cn.j0(z0dVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(cn.j0((long) z0dVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (z0dVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (z0dVar.b()) {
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
                    x0dVar = x0dVar4;
                    i4 = -1;
                }
                x0dVar2 = x0dVar;
                i = T2;
                l8 l8Var = new l8(d7c.B8, this.z2, this.I);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.B0.addView(l8Var, eff.o(-1, 8));
            } else {
                x0dVar2 = x0dVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.J2.Y()) {
                    int i11 = i10 + 1;
                    c8 c8Var = (c8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) uo6.M0(2131746019, null));
                        if (i10 == this.J2.l0 && x0dVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (xwa.N0) {
                                x0dVar3 = x0dVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(x0dVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(x0dVar3.c));
                            } else {
                                x0dVar3 = x0dVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(x0dVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(d7c.q1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = x0dVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            x0dVar3 = x0dVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        x0dVar3 = x0dVar2;
                        Z = this.J2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746016, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746026, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746028, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746031, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746021, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746022, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746023, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746024, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) uo6.M0(2131746029, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (xwa.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(d7c.q1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (xwa.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            z0d z0dVar2 = (z0d) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(z0dVar2.m)) {
                                sb3.append(z0dVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(cn.j0(z0dVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(cn.j0((long) z0dVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (z0dVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (z0dVar2.b()) {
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
                    x0dVar2 = x0dVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            x0d x0dVar6 = x0dVar2;
            if (x0dVar6 != null) {
                if (x0dVar6.b() >= 2000) {
                    str12 = uo6.M0(2131746025, null);
                } else if (x0dVar6.b() >= 1000) {
                    str12 = uo6.M0(2131746030, null);
                } else if (x0dVar6.b() >= 700) {
                    str12 = uo6.M0(2131746020, null);
                } else {
                    str12 = x0dVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            xr8 xr8Var = this.v3;
            if (xr8Var != null && (qh7Var = this.V4) != null && (a1dVar = this.J2) != null) {
                xr8Var.c(qh7Var, a1dVar);
            }
            if (this.x7 != i) {
                try {
                    hq.b(0);
                    if (zl2.Q().U()) {
                        zl2.Q().a0(k0());
                    }
                    a1d a1dVar4 = this.J2;
                    if (a1dVar4 != null) {
                        hq.z(a1dVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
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
        gf6 gf6Var = this.v7;
        if (gf6Var != null) {
            gf6Var.a();
            this.v7 = null;
        }
        gf6 gf6Var2 = this.f2;
        if (gf6Var2 != null) {
            gf6Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                b1();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void P1(int i, kd8 kd8Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (kd8Var != null) {
            kd8Var.a();
            kd8Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    z = l17Var.b;
                    str = l17Var.j;
                    arrayList = l17Var.p;
                } else {
                    if (obj instanceof p17) {
                        p17 p17Var = (p17) obj;
                        str = p17Var.j;
                        arrayList = p17Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                kd8Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kd8Var.b(arrayList, z, false, z2);
                if (str != null) {
                    kd8Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(kd8Var.a);
                    kd8Var.d = bitmapDrawable;
                    kd8Var.setBackground(bitmapDrawable);
                    return;
                }
                kd8Var.a = null;
                kd8Var.d = null;
                kd8Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        long j;
        int G;
        qh7 qh7Var;
        ct8 ct8Var = this.d;
        if (ct8Var != null) {
            int G2 = ct8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.W0 != null) {
                ct8 ct8Var2 = this.d;
                long j2 = 0;
                if (ct8Var2 != null) {
                    j = ct8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (qh7Var = this.V4) != null) {
                    j = qh7.E0(qh7Var.k);
                }
                oo3 oo3Var = this.W0;
                ct8 ct8Var3 = this.d;
                if (ct8Var3 == null || !ct8Var3.p() || this.d.v()) {
                    j2 = cq7.w1(this.X).Q1(j);
                }
                ct8 ct8Var4 = this.d;
                if (ct8Var4 == null) {
                    G = 1;
                } else {
                    G = ct8Var4.G();
                }
                oo3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void Q(android.graphics.Canvas r50, defpackage.wo0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, wo0, int, int, boolean, boolean, boolean):void");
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new tp8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new r47(this, z, view, (byte) 13)).start();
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
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            long max = Math.max(0L, a1dVar.S());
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
            ls8 ls8Var = this.j0;
            if (ls8Var != null && ls8Var.y) {
                long max3 = Math.max(0, ls8Var.getCurrentPosition());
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
            if (!xwa.X) {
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
        i1d i1dVar = this.t3;
        if (i1dVar.f) {
            i = i1dVar.d;
        } else {
            i = i1dVar.b;
        }
        int M = (cn.M(2.0f) + ((i1d.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = cn.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - cn.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        xr8 xr8Var = this.v3;
        if (M < M2) {
            xr8Var.setPivotX(Utilities.i((xr8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            xr8Var.setPivotX(Utilities.i((xr8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            xr8Var.setPivotX(xr8Var.getMeasuredWidth() / 2.0f);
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
            sl2 sl2Var = this.A0;
            if (i < 0) {
                sl2Var.f.t("", z, true);
            } else {
                sl2Var.f.t(k7b.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        r7c r7cVar = this.M0;
        float f = this.x1;
        c8[] c8VarArr = (c8[]) r7cVar.b;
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

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, z6c z6cVar) {
        boolean z;
        gf6 gf6Var = this.v7;
        if (gf6Var != null) {
            gf6Var.a();
            this.v7 = null;
        }
        this.v7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        d7c.H(parentActivity, false);
        this.z2 = z6cVar;
        this.o4 = eVar;
        int i = yuc.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        mr8 mr8Var = this.Y1;
        if (mr8Var != null) {
            mr8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        nr8 nr8Var = this.Z1;
        if (nr8Var != null) {
            nr8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        cmb cmbVar = this.r5;
        if (cmbVar != null) {
            cmbVar.setCurrentAccount(this.X);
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
            this.k0.addView(clippingImageView, eff.c(40.0f, 40));
            ys8 ys8Var = new ys8(this, parentActivity, parentActivity);
            this.i0 = ys8Var;
            ys8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.e4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.i0);
            }
            this.i0.setClipChildren(true);
            this.i0.setClipToPadding(true);
            this.k0.setClipChildren(false);
            this.k0.setClipToPadding(false);
            so0 so0Var = new so0(this.i0);
            this.f0 = so0Var;
            so0Var.a = true;
            this.b0 = new tq8(this);
            this.e0 = new hp9();
            this.d0 = new hp9();
            tq8 tq8Var = this.b0;
            jo0 jo0Var = new jo0(tq8Var, tq8Var, tq8Var);
            this.c0 = jo0Var;
            jo0Var.e(new r4d(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new wo0(this.f0, this.i0);
            this.k0.addView(this.i0, eff.e(-1, -1, 51));
            ys8 ys8Var2 = this.i0;
            cq8 cq8Var = new cq8(this);
            WeakHashMap weakHashMap = b3d.a;
            t2d.i(ys8Var2, cq8Var);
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
            kd8 kd8Var = new kd8(this.H);
            this.A4 = kd8Var;
            kd8Var.setVideoPosition(new cq8(this));
            this.i0.addView(this.A4, eff.c(-2.0f, -2));
            kd8 kd8Var2 = new kd8(this.H);
            this.B4 = kd8Var2;
            this.i0.addView(kd8Var2, eff.c(-2.0f, -2));
            kd8 kd8Var3 = new kd8(this.H);
            this.C4 = kd8Var3;
            this.i0.addView(kd8Var3, eff.c(-2.0f, -2));
            p40 p40Var = new p40((byte) 2, parentActivity, this);
            this.J = p40Var;
            p40Var.setOverlayTitleAnimation(true);
            this.J.setTitleColor(-1);
            this.J.setSubtitleColor(-1);
            this.J.setBackgroundColor(2130706432);
            this.J.setOccupyStatusBar(!this.s);
            this.J.L(1090519039, false);
            this.J.M(-1, false);
            this.J.setBackButtonImage(2131231249);
            ImageView backButton = this.J.getBackButton();
            this.K = backButton;
            this.L = backButton.getBackground();
            this.M = null;
            bt8 bt8Var = new bt8(parentActivity);
            this.Q = bt8Var;
            this.J.addView(bt8Var, eff.e(-1, -1, 119));
            this.i0.addView(this.J, eff.c(-2.0f, -1));
            at8 at8Var = new at8(parentActivity);
            this.R = at8Var;
            this.i0.addView(at8Var, eff.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new dr8(this, z6cVar));
            s6 z2 = this.J.z();
            this.E0 = z2;
            z2.setOnLayoutListener(new vp8(this, (byte) 19));
            t7 a = this.E0.a(26, 2131231798);
            this.I0 = a;
            a.setContentDescription(uo6.L0(2131751521));
            slf.a(this.I0);
            S1(this.I0, false, false);
            t7 a2 = this.E0.a(11, 2131232232);
            this.H0 = a2;
            a2.setContentDescription(uo6.L0(2131748318));
            t7 a3 = this.E0.a(18, 2131232195);
            this.G0 = a3;
            a3.setContentDescription(uo6.L0(2131754805));
            t7 a4 = this.E0.a(4, 2131232196);
            this.F0 = a4;
            a4.setContentDescription(uo6.L0(2131750505));
            s6 s6Var = this.E0;
            sl2 sl2Var = new sl2(this.I, 2131232837, new ab3());
            this.A0 = sl2Var;
            t7 c = s6Var.c(1, sl2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(cn.M(3.0f));
            x7 x7Var = new x7(this.I, z6cVar);
            this.v0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(cn.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(uo6.L0(2131743033));
            this.v0.setOnValueChange(new dq8(this, (byte) 1));
            this.t0.getPopupLayout().a(this.v0, eff.o(-1, 44));
            l8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            r7c r7cVar = new r7c(this.I, new cq8(this));
            this.M0 = r7cVar;
            popupLayout.addView(r7cVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            c8 e = this.t0.e(22, 2131231926, uo6.L0(2131743034));
            this.w0 = e;
            e.setSelectorColor(268435455);
            h40 h40Var = new h40(this, this.I, (byte) 1);
            this.K0 = h40Var;
            try {
                h40Var.setRouteSelector(lg1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                rk4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                c8 e3 = this.t0.e(24, 2131231925, uo6.L0(2131743038));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, eff.c(-1.0f, -1));
            }
            this.t0.I(-115203550);
            this.t0.setOnMenuDismiss(new bq8(this, (byte) 9));
            t7 a6 = this.E0.a(0, 2131231762);
            this.s0 = a6;
            a6.setContentDescription(uo6.L0(2131754834));
            this.s0.setOnClickListener(new kq8(this, (byte) 4));
            this.s0.setOnMenuDismiss(new bq8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new rl2(this.I, this.s0.getPopupLayout().getSwipeBack(), new cq8(this));
            c8 i2 = this.s0.i(2131232182, null, uo6.L0(2131745491), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new kq8(this, (byte) 5));
            l8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            this.s0.e(10, 2131232280, uo6.L0(2131747361)).d(-328966, -328966);
            c8 e4 = this.s0.e(6, 2131231927, uo6.L0(2131746786));
            e4.d(-328966, -328966);
            this.z0 = e4;
            zl6 zl6Var = new zl6(false);
            this.t7 = zl6Var;
            c8 f = this.s0.f(zl6Var, uo6.L0(2131743037), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232375);
            this.s7.setSubtext(uo6.L0(2131743036));
            this.s7.getRightIcon().setBackground(d7c.c0(536870911, 1));
            int i3 = (uo6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z3 = uo6.a0;
            rightIcon.setLayoutParams(eff.d(40, 40.0f, i3, z3 ? 4.0f : 0.0f, 0.0f, z3 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z4 = uo6.a0;
            FrameLayout.LayoutParams d = eff.d(-1, 28.0f, i3, z4 ? 52.0f : 0.0f, 0.0f, z4 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = uo6.a0 ? cn.M(60.0f) : 0;
                    layoutParams2.rightMargin = uo6.a0 ? 0 : cn.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.s7.getRightIcon().setContentDescription(uo6.L0(2131744736));
            this.s7.getRightIcon().setOnClickListener(new kq8(this, (byte) 7));
            this.s0.u(126);
            c8 e5 = this.s0.e(3, 2131232234, uo6.L0(2131744903));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232185, uo6.L0(2131745492)).d(-328966, -328966);
            this.s0.e(5, 2131232239, uo6.L0(2131744898)).d(-328966, -328966);
            this.s0.e(25, 2131232397, uo6.L0(2131751627)).d(-328966, -328966);
            this.s0.e(21, 2131231889, uo6.L0(2131745825)).d(-328966, -328966);
            this.s0.e(127, 2131232131, uo6.L0(2131746826)).d(-328966, -328966);
            this.s0.e(23, 2131232348, uo6.L0(2131745774)).d(-328966, -328966);
            this.s0.e(9, 2131232380, uo6.L0(2131745015)).d(-328966, -328966);
            this.s0.e(13, 2131232397, uo6.L0(2131744884)).d(-328966, -328966);
            this.s0.e(14, 2131232281, uo6.L0(2131745098)).d(-328966, -328966);
            this.s0.e(19, 2131232423, uo6.L0(2131743405)).d(-328966, -328966);
            this.s0.e(20, 2131232423, uo6.L0(2131748946)).d(-328966, -328966);
            this.s0.e(7, 2131232123, uo6.L0(2131751521)).d(-328966, -328966);
            this.s0.e(8, 2131232102, uo6.L0(2131744292)).d(-328966, -328966);
            this.s0.I(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            T1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new er8(this));
            b6 b6Var = new b6(this.I, (byte) 24);
            this.m0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, eff.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, eff.a(-1.0f, this.o0 / cn.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            dq5 dq5Var = new dq5(this.I, cn.M(10.0f));
            this.p1 = dq5Var;
            this.i0.addView(dq5Var, eff.e(-1, 68, 83));
            this.p1.setDelegate(new gr8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232233);
                this.B3[i6].setContentDescription(uo6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(d7c.d0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], eff.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new kq8(this, (byte) 8));
            }
            this.U = new hr8(null, new ab3(), (byte) 0);
            us8 us8Var = new us8(this.i0.getContext());
            this.U1 = us8Var;
            us8Var.setFactory(new zq3(this, (byte) 3));
            this.U1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new ir8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            gl1 gl1Var = new gl1(this, this.I, z6cVar);
            this.b1 = gl1Var;
            gl1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(cn.M(54.0f));
            this.b1.setBackgroundResource(2131231012);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, eff.e(64, 64, 17));
            I();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, z6cVar);
            this.a8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.a8.setBackgroundResource(2131231012);
            this.a8.setVisibility(4);
            this.i0.addView(this.a8, eff.e(54, 54, 17));
            ue2 ue2Var = new ue2(this.H, (byte) 3);
            this.Z7 = ue2Var;
            ue2Var.setBackgroundColor(2130706432);
            this.Z7.b();
            this.Z7.setTranslationY(cn.M(120.0f));
            ((TextView) this.Z7.b).setText(uo6.M0(2131751277, "Done").toUpperCase());
            int i10 = d7c.ig;
            f8c.X((TextView) this.Z7.b, i10, z6cVar);
            this.i0.addView(this.Z7, eff.e(-1, 48, 83));
            ((TextView) this.Z7.d).setOnClickListener(new wp8(this, (byte) 2));
            ((TextView) this.Z7.b).setOnClickListener(new wp8(this, (byte) 3));
            hzc hzcVar = new hzc(false);
            this.D1 = hzcVar;
            hzcVar.n = new mo4(this, (byte) 27);
            ys8 ys8Var3 = this.i0;
            Objects.requireNonNull(ys8Var3);
            this.E1 = new lga(new uo8(ys8Var3, (byte) 3), false);
            et8 et8Var = new et8(this.H, this);
            this.Y7 = et8Var;
            et8Var.setTranslationY(cn.M(120.0f));
            this.Y7.setVisibility(4);
            this.Y7.setBackgroundColor(2130706432);
            this.i0.addView(this.Y7, eff.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            hr0 hr0Var = new hr0(this, this.I);
            this.T0 = hr0Var;
            this.i0.addView(hr0Var, eff.e(-1, -2, 83));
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
            this.T0.addView(this.p0, eff.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, eff.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i11 = d7c.xi;
            f8c.R(textView4, v6c.e(z0(i11), 6.0f), f8c.M(i11), f8c.e(i11), z6cVar);
            TextView textView5 = this.r0;
            int i12 = d7c.Bi;
            f8c.X(textView5, i12, z6cVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(uo6.M0(2131745097, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(cn.o());
            this.r0.setOnClickListener(new wp8(this, (byte) 7));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, eff.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            jr8 jr8Var = new jr8(this.H, this);
            this.c8 = jr8Var;
            jr8Var.setTimeHintContainer(this.i0);
            this.c8.setDelegate(new r11(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.b8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.b8.addView(this.c8, eff.e(-1, 54, 83));
            n2(false, false);
            this.i0.addView(this.b8, eff.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.I0;
            if (t7Var != null) {
                ho0 a8 = this.c0.a(t7Var);
                a8.q(che.i(z6cVar));
                a8.s(cn.M(20.0f));
                a8.r(cn.M(7.0f));
                t7Var.setBackground(un0.e(a8, cn.M(54.0f), cn.M(54.0f)));
            }
            ?? e04Var = new e04(this.H, uo6.L0(2131751131));
            this.k1 = e04Var;
            ho0 a9 = this.c0.a(e04Var);
            a9.q(che.i(z6cVar));
            e04Var.setBlurredBackgroundDrawable(a9);
            slf.a(this.k1);
            this.k1.setOnClickListener(new wp8(this, (byte) 8));
            this.i0.addView(this.k1, eff.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            jt8 jt8Var = new jt8(this.H, z6cVar, this.f0);
            this.s5 = jt8Var;
            e04 e04Var2 = jt8Var.c;
            ho0 a10 = this.c0.a(e04Var2);
            a10.q(che.i(z6cVar));
            e04Var2.setBlurredBackgroundDrawable(a10);
            slf.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new vp8(this, (byte) 13));
            this.i0.addView(this.s5, eff.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new wp8(this, (byte) 10));
            this.s5.setOnGalleryImage(new bq8(this, (byte) 4));
            e7 e7Var = new e7((byte) 3, this.H, this);
            this.i1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.i1;
            fx7 fx7Var = new fx7(this.H);
            this.h1 = fx7Var;
            e7Var2.setImageDrawable(fx7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.i1;
            ho0 a11 = this.c0.a(e7Var3);
            a11.q(che.i(null));
            a11.r(cn.M(4.0f));
            a11.s(cn.M(16.0f));
            e7Var3.setBackground(a11);
            slf.a(this.i1);
            this.i0.addView(this.i1, eff.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new wp8(this, (byte) 11));
            ym6 ym6Var = new ym6(this.i0.getContext());
            this.j1 = ym6Var;
            ym6Var.setOnClickListener(new wp8(this, (byte) 12));
            this.i0.addView(this.j1, eff.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            z zVar2 = this.k0;
            ys8 ys8Var4 = this.i0;
            mr8 mr8Var2 = new mr8(this, context, zVar2, ys8Var4, ys8Var4, z6cVar, this.f0, new vp8(this, (byte) 18));
            this.Y1 = mr8Var2;
            mr8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new bq8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new bq8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new wp8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.I;
            z zVar3 = this.k0;
            ys8 ys8Var5 = this.i0;
            nr8 nr8Var2 = new nr8(this, contextThemeWrapper, zVar3, ys8Var5, ys8Var5, z6cVar, this.f0, new vp8(this, (byte) 18));
            this.Z1 = nr8Var2;
            nr8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new bq8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new bq8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new wp8(this, (byte) 14));
            or8 or8Var = new or8(this, this.I);
            this.u5 = or8Var;
            or8Var.setVisibility(8);
            this.i0.addView(this.u5, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            cmb cmbVar2 = new cmb(this.I, z6cVar);
            this.r5 = cmbVar2;
            cmbVar2.setCurrentAccount(this.X);
            ys8 ys8Var6 = this.i0;
            ys8Var6.addView(this.r5, ys8Var6.indexOfChild(this.J) - 1, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            qs8 qs8Var = new qs8(this);
            this.v5 = qs8Var;
            qs8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new wp8(this, (byte) 15));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, eff.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            qs8 qs8Var2 = new qs8(this);
            this.x5 = qs8Var2;
            qs8Var2.v0 = true;
            qs8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new wp8(this, (byte) 16));
            this.w5.addView(this.x5, eff.o(-2, 36));
            this.w5.addView(new Space(this.H), eff.o(12, -1));
            qs8 qs8Var3 = new qs8(this);
            this.y5 = qs8Var3;
            qs8Var3.v0 = true;
            qs8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new wp8(this, (byte) 17));
            this.w5.addView(this.y5, eff.o(-2, 36));
            this.i0.addView(this.w5, eff.e(-2, 36, 17));
            qs8 qs8Var4 = new qs8(this);
            this.z5 = qs8Var4;
            qs8Var4.setUndoState(false);
            this.z5.setRad(18);
            qs8 qs8Var5 = this.z5;
            qs8Var5.v0 = true;
            qs8Var5.setOnClickListener(new wp8(this, (byte) 18));
            this.i0.addView(this.z5, eff.e(-2, 36, 17));
            qs8 qs8Var6 = new qs8(this);
            this.A5 = qs8Var6;
            qs8Var6.setOutlineState(false);
            this.A5.setRad(18);
            qs8 qs8Var7 = this.A5;
            qs8Var7.v0 = true;
            qs8Var7.setOnClickListener(new wp8(this, (byte) 19));
            this.i0.addView(this.A5, eff.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            ff6 ff6Var = new ff6((byte) 11, this.H, this);
            this.b2 = ff6Var;
            ff6Var.addView(this.Y1, eff.e(-1, -1, 83));
            this.i0.addView(this.b2, eff.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, eff.e(-1, -1, 51));
            this.i0.addView(this.c2, eff.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, eff.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, eff.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.d8 = textView6;
            textView6.setSingleLine(true);
            this.d8.setVisibility(8);
            this.d8.setText(uo6.M0(2131752056, "ChooseCover"));
            this.d8.setGravity(1);
            this.d8.setTextSize(1, 14.0f);
            this.d8.setTextColor(-7566196);
            this.i0.addView(this.d8, eff.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            oo3 oo3Var = new oo3(this, this.H, z6cVar);
            this.W0 = oo3Var;
            int M = cn.M(52.0f);
            int M2 = cn.M(38.0f);
            oo3Var.O = M;
            oo3Var.P = M2;
            oo3 oo3Var2 = this.W0;
            oo3Var2.w0 = true;
            ho0 a12 = this.c0.a(oo3Var2);
            a12.q(che.i(z6cVar));
            oo3Var2.setBlurredBackgroundDrawable(a12);
            this.i0.addView(this.W0, eff.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(uo6.M0(2131745196, "Send"));
            slf.a(this.W0);
            this.W0.setOnClickListener(new wp8(this, (byte) 20));
            this.W0.setOnLongClickListener(new av(this, (byte) 11));
            xk5 xk5Var = new xk5(this.H);
            this.X0 = xk5Var;
            LinearLayout linearLayout3 = xk5Var.b;
            ho0 a13 = this.c0.a(linearLayout3);
            a13.q(che.i(z6cVar));
            a13.s(cn.M(18.0f));
            a13.r(cn.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.X0.c;
            ho0 a14 = this.c0.a(linearLayout4);
            a14.q(che.i(z6cVar));
            a14.s(cn.M(18.0f));
            a14.r(cn.M(7.0f));
            linearLayout4.setBackground(a14);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new wp8(this, (byte) 21));
            this.X0.c.setOnClickListener(new wp8(this, (byte) 22));
            this.i0.addView(this.X0, eff.e(-1, 56, 80));
            r7c r7cVar2 = new r7c((byte) 9, this.H, this);
            this.L0 = r7cVar2;
            r7cVar2.setOrientation(0);
            this.L0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
            r7c r7cVar3 = this.L0;
            ho0 a15 = this.c0.a(r7cVar3);
            a15.q(che.i(z6cVar));
            a15.r(cn.M(2.0f));
            a15.s(cn.M(22.0f));
            r7cVar3.setBackground(a15);
            this.T0.addView(this.L0, eff.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231742);
            ImageView imageView2 = this.d1;
            int M3 = cn.M(4.0f);
            int M4 = cn.M(6.0f);
            imageView2.setBackground(d7c.U(cn.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, eff.o(48, 48));
            this.d1.setOnClickListener(new wp8(this, (byte) 23));
            this.d1.setContentDescription(uo6.M0(2131751621, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232297);
            ImageView imageView4 = this.f1;
            int M5 = cn.M(4.0f);
            int M6 = cn.M(6.0f);
            imageView4.setBackground(d7c.U(cn.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, eff.o(48, 48));
            this.f1.setOnClickListener(new wp8(this, (byte) 24));
            this.f1.setContentDescription(uo6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231755);
            ImageView imageView6 = this.e1;
            int M7 = cn.M(4.0f);
            int M8 = cn.M(6.0f);
            imageView6.setBackground(d7c.U(cn.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, eff.o(48, 48));
            this.e1.setOnClickListener(new wp8(this, (byte) 25));
            this.e1.setContentDescription(uo6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231752);
            ImageView imageView8 = this.c1;
            int M9 = cn.M(4.0f);
            int M10 = cn.M(6.0f);
            imageView8.setBackground(d7c.U(cn.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, eff.o(48, 48));
            this.c1.setOnClickListener(new wp8(this, (byte) 26));
            this.c1.setContentDescription(uo6.M0(2131754805, "AccDescrPhotoEditor"));
            vyc vycVar = new vyc(this.H);
            this.n1 = vycVar;
            vycVar.setTag(1);
            vyc vycVar2 = this.n1;
            int M11 = cn.M(4.0f);
            int M12 = cn.M(6.0f);
            vycVar2.setBackground(d7c.U(cn.M(22.0f), 285212671, M11, M12, M11, M12));
            this.i8 = F1();
            this.n1.a(Math.min(this.o8, this.p8), this.u8 && this.j8 > 1, this.r);
            this.n1.setContentDescription(uo6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, eff.o(48, 48));
            this.n1.setOnClickListener(new o46(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231769);
            ImageView imageView10 = this.g1;
            int M13 = cn.M(4.0f);
            int M14 = cn.M(6.0f);
            imageView10.setBackground(d7c.U(cn.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, eff.o(48, 48));
            this.g1.setOnClickListener(new wp8(this, (byte) 27));
            this.g1.setContentDescription(uo6.M0(2131754806, "AccDescrPhotoAdjust"));
            ue2 ue2Var2 = new ue2(this.I, (byte) 3);
            this.Y0 = ue2Var2;
            ue2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, eff.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new wp8(this, (byte) 28));
            ((TextView) this.Y0.b).setOnClickListener(new wp8(this, (byte) 29));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(d7c.c0(-12763843, 0));
            this.Z0.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
            this.Z0.setText(uo6.L0(2131751619).toUpperCase());
            this.Z0.setTypeface(cn.o());
            this.Y0.addView(this.Z0, eff.e(-2, -1, 49));
            this.Z0.setOnClickListener(new kq8(this, (byte) 0));
            n45 n45Var = new n45(this.i0.getContext(), this);
            this.t6 = n45Var;
            n45Var.v = false;
            this.u6 = true;
            n45Var.h = this;
            cq8 cq8Var2 = new cq8(this);
            this.E4.o0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = cq8Var2;
            this.D4.o0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = cq8Var2;
            this.F4.o0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = cq8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232723);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(cn.M(1.0f));
            this.R0.c(z0(i10), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, eff.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += cn.m;
            }
            this.R0.setOnClickListener(new kq8(this, (byte) 1));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, eff.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += cn.m;
            }
            this.S0.setOnClickListener(new kq8(this, (byte) 2));
            ht8 ht8Var = new ht8(this.H);
            this.s1 = ht8Var;
            ht8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new au((byte) 11, 0, true));
            ht8 ht8Var2 = this.s1;
            ra2 ra2Var = new ra2(this, this.H, (byte) 12);
            this.t1 = ra2Var;
            ht8Var2.setAdapter(ra2Var);
            this.i0.addView(this.s1, eff.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new cp4(this, (byte) 21));
            UndoView undoView = new UndoView(this.I, null, false, z6cVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(cn.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (cn.E1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(uo6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new kq8(this, (byte) 3));
                this.i0.addView(this.W3, eff.e(64, 64, 17));
            }
            f8c.R(this.r0, v6c.e(z0(i11), 6.0f), f8c.M(i11), f8c.e(i11), z6cVar);
            f8c.X(this.r0, i12, z6cVar);
            hr8 hr8Var = this.U;
            hr8Var.j0 = true;
            hr8Var.h0 = false;
            q5c m = hr8Var.m(this.k0.getContext());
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
        g06 g06Var = this.s2;
        if (g06Var != null && g06Var.d && !g06Var.e) {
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
            qs8 qs8Var = this.A5;
            if (qs8Var != null) {
                qs8Var.m(false, false);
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
                        TLRPC.TL_messages_stickerSet o0 = i57.e0(i).o0(documentAttribute.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = o0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && s24.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && s24.g(documentAttribute.alt) != null) {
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
        qs8 qs8Var2 = this.v5;
        if (qs8Var2 != null) {
            qs8Var2.setCutOutState(false);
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
                ct8 ct8Var = this.d;
                if (ct8Var != null && !ct8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof l17) {
                    return ((l17) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void V1(y42 y42Var) {
        this.e2 = y42Var;
        gf6 gf6Var = this.f2;
        if (gf6Var != null) {
            gf6Var.a();
            this.f2 = null;
        }
        if (y42Var != null) {
            pxc pxcVar = y42Var.V;
            pxc pxcVar2 = pxcVar;
            if (pxcVar == null) {
                Window window = y42Var.getWindow();
                ?? obj = new Object();
                obj.c = new bfd(new WeakReference(window), (byte) 7);
                y42Var.V = obj;
                pxcVar2 = obj;
            }
            this.f2 = new gf6(pxcVar2);
        }
    }

    public final void W() {
        lu8 lu8Var = this.Z8;
        if (lu8Var != null && lu8Var.f()) {
            return;
        }
        this.Z8 = xh3.c().h(this.h9);
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        wx1 wx1Var;
        TLRPC.Chat chat;
        ct8 ct8Var = this.d;
        if (ct8Var != null) {
            if (ct8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (wx1Var = this.n4) != null && (chat = wx1Var.e) != null && !fh2.N(chat) && chat.slowmode_enabled) {
                    el.K(this.H, uo6.M0(2131744837, "Slowmode"), uo6.M0(2131744830, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, l0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                ra2 ra2Var = this.t1;
                if (w) {
                    ra2Var.i(D);
                    this.s1.E0(D);
                } else {
                    ra2Var.s(D);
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
            rk4.g(e, true);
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
                rk4.g(th, true);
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
            rk4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        bt8 bt8Var = this.Q;
        this.h4 = (String) charSequence;
        bt8Var.c(charSequence);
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
                ofFloat.addUpdateListener(new tp8(this, (byte) 0));
                ofFloat.addListener(new cs8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                it8 it8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                it8Var.setVisibility(i);
                it8 it8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                it8Var2.setAlpha(f);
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

    public final void a1(android.graphics.Canvas r58) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        zs8 zs8Var = this.m7;
        if (zs8Var != null) {
            if (zs8Var.a(i) || this.m7.e(i)) {
                boolean z = xwa.a;
                if (ml6.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (xwa.v0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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
        this.r6.addListener(new ur8(this, (byte) 7));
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
            y42 y42Var = this.e2;
            if (y42Var != null) {
                l00 l00Var = y42Var.b;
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
            i57 e0 = i57.e0(this.X);
            wx1 wx1Var = this.n4;
            if (wx1Var != null && ((encryptedChat = wx1Var.h) == null || cn.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.A7 = charSequence;
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                l17Var.a = charSequence;
                l17Var.n = Z;
            } else if (obj instanceof p17) {
                p17 p17Var = (p17) obj;
                p17Var.I = charSequence;
                p17Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                W1();
            }
            ct8 ct8Var = this.d;
            if (ct8Var != null) {
                ct8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(dt8 dt8Var) {
        int i;
        if (!cn.S1() && dt8Var != null && dt8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            rya ryaVar = dt8Var.m;
            clippingImageViewArr[1] = ryaVar;
            ryaVar.setAdditionalTranslationY(dt8Var.n);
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
                    eq3 eq3Var = new eq3(null);
                    eq3Var.s2 = url;
                    ((LaunchActivity) this.H).v0(eq3Var, false, true);
                    C(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof esc) || cn.H3(url))) {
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
                rk4.g(e, true);
            }
            try {
                ef o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new fq8(this, (byte) 0));
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    @Override
    public final void d() {
        F0();
    }

    public final ve1 d0() {
        ct8 ct8Var = this.d;
        if (ct8Var != null && ct8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
    }

    public final void d1(dt8 dt8Var) {
        if (this.y2) {
            x1(true);
        }
        qh7 qh7Var = this.V4;
        if (qh7Var != null && !qh7Var.P) {
            mk4.I(this.X).g(this.V4.I0());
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
        gs8 gs8Var = this.X1;
        if (gs8Var != null) {
            gs8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        vz5 vz5Var = this.l5;
        if (vz5Var != null) {
            vz5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        gf6 gf6Var = this.f2;
        if (gf6Var != null) {
            gf6Var.a();
            this.f2 = null;
        }
        ho hoVar = this.n2;
        if (hoVar != null) {
            hoVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            ir8 ir8Var = this.a1[i];
            if (ir8Var != null) {
                ir8Var.d(-1, false, true);
            }
        }
        y1(0);
        jr8 jr8Var = this.c8;
        if (jr8Var != null) {
            jr8Var.a();
        }
        this.r1.d(0, false);
        this.E4.f0(null);
        this.H4.a();
        this.D4.f0(null);
        this.G4.a();
        this.F4.f0(null);
        this.I4.a();
        this.i0.post(new yp8(this, dt8Var, (byte) 0));
        ct8 ct8Var = this.d;
        if (ct8Var != null) {
            ct8Var.F();
        }
        dq5 dq5Var = this.p1;
        dq5Var.d.clear();
        dq5Var.e.clear();
        dq5Var.c.clear();
        ct8 ct8Var2 = this.d;
        if (ct8Var2 != null) {
            ct8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.y8 = 0.0f;
        this.z8 = 1.0f;
        if (dt8Var != null) {
            dt8Var.a.u0(true, true);
        }
        wx1 wx1Var = this.n4;
        if (wx1Var != null) {
            wx1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.Q4;
        if (bitmap != null) {
            bitmap.recycle();
            this.Q4 = null;
        }
    }

    public final boolean d2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if ((eVar instanceof wx1) && fh2.V(((wx1) eVar).e)) {
            u51 f = new b61(frameLayout, this.z2).f(cq7.w1(this.X).r4.w1.f(), new lq8(this, (byte) 3));
            f.w = new lq8(this, (byte) 4);
            this.w7 = f.j();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r23, int r24, java.lang.Object... r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.u83 r31, defpackage.d17 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e(android.graphics.Canvas, int, int, int, int, float, u83, d17):void");
    }

    public final Bitmap.CompressFormat e0() {
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void e1(defpackage.qh7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.tz5 r24, defpackage.tz5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.dt8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(qh7, org.telegram.tgnet.TLRPC$FileLocation, tz5, tz5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, dt8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = uo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131747396, "OK"), null);
        qh7 qh7Var = this.V4;
        if (qh7Var != null && qh7.X4(qh7Var.k) && mk4.I(this.V4.K1).V(this.e5[0])) {
            efVar.X = uo6.M0(2131746768, null);
        } else {
            efVar.X = uo6.M0(2131746782, null);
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
                qh7 qh7Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (qh7Var != null) {
                    boolean X4 = qh7.X4(qh7Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        mk4.I(this.X);
                        file = mk4.P(this.V4.k, false, true);
                    }
                    z2 = X4;
                } else if (this.c5 != null) {
                    mk4.I(this.X);
                    tz5 tz5Var = this.c5;
                    if (tz5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = tz5Var.f;
                    }
                    String o0 = o0(tz5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = mk4.M(tL_fileLocationToBeDeprecated, o0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        mk4.I(this.X);
                        tz5 tz5Var2 = this.c5;
                        if (tz5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = tz5Var2.f;
                        }
                        file = mk4.M(tL_fileLocationToBeDeprecated2, o0(tz5Var2), false, true);
                    }
                } else {
                    zs8 zs8Var = this.m7;
                    if (zs8Var != null) {
                        file = zs8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(mk4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        qh7 qh7Var2 = this.V4;
                        if (qh7Var2 != null) {
                            intent.setType(qh7Var2.x1());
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
                    this.H.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131745015, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void f2(final ve1 ve1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        ct8 ct8Var = this.d;
        if (ct8Var != null && ct8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = cn.M(f);
        float f3 = 1.0f;
        if (ve1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            ve1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            ve1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            ve1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            ve1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (ve1Var.getTag() == null) {
                if (ve1Var.getVisibility() != 0) {
                    ve1Var.setVisibility(0);
                    ve1Var.setAlpha(this.T0.getAlpha());
                    ve1Var.setTranslationY(f4);
                }
                ve1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        ve1 ve1Var2 = ve1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.i9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                ve1Var2.setAlpha(alpha2 * animatedFraction);
                                if (ve1Var2 == photoViewer.Y1) {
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
                                ve1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (ve1Var2 == photoViewer.Y1) {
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
                }).setDuration(420L).setInterpolator(k93.h).start();
            }
        } else if (ve1Var.getTag() != null) {
            ve1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    ve1 ve1Var2 = ve1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.i9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            ve1Var2.setAlpha(alpha2 * animatedFraction);
                            if (ve1Var2 == photoViewer.Y1) {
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
                            ve1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (ve1Var2 == photoViewer.Y1) {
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
            }).setDuration(420L).setInterpolator(k93.h).withEndAction(new se1(ve1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        ve1Var.setTag(num);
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
        ct8 ct8Var = this.d;
        boolean z5 = false;
        if (ct8Var != null && ct8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        mr8 mr8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(mr8Var, z4, z2, this.I7);
        nr8 nr8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        f2(nr8Var, z5, z2, this.J7);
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
        d17 d17Var;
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
        u83 u83Var = this.H1;
        int i = u83Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = u83Var.j;
        float f17 = u83Var.k;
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
        vs8 vs8Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && vs8Var.c != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float z = pl4.z((f11 * f12) / f20, f25, 0.0f, f25);
            float z2 = pl4.z((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.g2 == 1 || u83Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                d17 d17Var2 = vs8Var.c;
                if (d17Var2 != null && d17Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                xs8 xs8Var = this.I2;
                if (xs8Var != null) {
                    xs8Var.setScaleX(this.F2.getScaleX());
                }
            }
            d17 d17Var3 = vs8Var.c;
            if (d17Var3 != null) {
                f6 = d17Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f24 / min) / pl4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(u83Var.d * f7, u83Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(bxb.C(u83Var.b, f18, min, f7), bxb.C(u83Var.c, f19, min, f7));
            float f27 = u83Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (d17Var = vs8Var.c) != null && d17Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, pl4.h(f9, f5, 4.0f * f5, 0.25f));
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
                    ls8 ls8Var = this.j0;
                    if (ls8Var == null || !ls8Var.y || !ls8Var.K) {
                        return;
                    }
                }
                q1();
                return;
            }
            rk4.b("PhotoViewer: onStop in multi-window mode, keep playing");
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
            hr0 hr0Var = this.T0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.Y1.getEditTextHeight() + hr0Var.getHeight();
            if (this.v1) {
                i = cn.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hr0Var, property, 0.0f, editTextHeight + i);
            hr0 hr0Var2 = this.T0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hr0Var2, property2, 0.0f);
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
            et8 et8Var = this.Y7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(et8Var, property3, 0.0f, cn.M(166.0f));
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
        this.e8.addListener(new cs8(this, z, (byte) 3));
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
        ls8 ls8Var;
        if (this.J2 != null || ((ls8Var = this.j0) != null && ls8Var.y)) {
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
        final qh7 qh7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!l()) {
            return;
        }
        qh7 qh7Var2 = this.V4;
        File file2 = null;
        if (qh7Var2 != null) {
            if (qh7Var2.t() && !this.V4.g3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.a4()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean X4 = qh7.X4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                mk4.I(this.X);
                file2 = mk4.P(this.V4.k, false, true);
            }
            qh7Var = qh7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = X4;
        } else {
            file = null;
            qh7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new a0(this, this.R4, new ArrayList(this.a7), this.d);
            ps8 ps8Var = new ps8();
            ps8Var.c = false;
            v2(false, true, ps8Var);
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
                    l17 l17Var = new l17(i, absolutePath, intValue, z6, 0, 0);
                    l17Var.m(N0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new ks8(photoViewer, photoViewer.d, qh7Var, l17Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.L7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    wx1 wx1Var = photoViewer.n4;
                    if (wx1Var != null && wx1Var.e0 != null && wx1Var.d8()) {
                        photoViewer.n4.e0.W();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(l17Var), 0, null);
                    hr0 hr0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    hr0Var.setTranslationY(cn.M(f));
                    oo3 oo3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    oo3Var.setTranslationY(cn.M(f2));
                    photoViewer.J.setTranslationY(-p40Var.getHeight());
                    us8 us8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    us8Var.setTranslationY(cn.M(f3));
                    photoViewer.H();
                    photoViewer.r2();
                    photoViewer.L7 = (byte) 0;
                }
            }, ps8Var.a);
            return;
        }
        e2();
    }

    public final void j2() {
        long a;
        if (this.H != null) {
            wx1 wx1Var = this.n4;
            if (wx1Var != null) {
                a = wx1Var.a();
            } else {
                ct8 ct8Var = this.d;
                if (ct8Var != null) {
                    a = ct8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            el.H(this.H, j, -1L, 0, false, new cq8(this), null, new bl(-1, -14342875, 520093695, -1, -115203550, 620756991, d7c.v0(null, d7c.Bi, false), d7c.v0(null, d7c.xi, false), d7c.v0(null, d7c.zi, false)), null);
        }
    }

    public final boolean k(qh7 qh7Var) {
        TLRPC.Chat chat;
        if (qh7Var.k != null && qh7Var.i1() > 0 && this.w == 0 && qh7Var.T == 0 && !qh7Var.r1 && !qh7.m4(qh7Var.k) && !qh7Var.C4()) {
            wx1 wx1Var = this.n4;
            if (wx1Var == null || (!wx1Var.r8() && this.n4.k4 == 0)) {
                long E0 = qh7.E0(qh7Var.k);
                if (E0 < 0) {
                    chat = cq7.w1(this.X).O0(Long.valueOf(-E0));
                } else {
                    chat = null;
                }
                return qh7Var.u(chat);
            }
            return false;
        }
        return false;
    }

    public final defpackage.em2 k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():em2");
    }

    public final void k1(ArrayList arrayList, int i, zf8 zf8Var) {
        n1(null, null, null, null, null, arrayList, null, i, zf8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        a1d a1dVar;
        qh7 qh7Var;
        boolean z2;
        ys8 ys8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        wx1 wx1Var = this.n4;
        if (wx1Var != null && wx1Var.e0 != null && wx1Var.getFragmentView() != null) {
            ju1 ju1Var = this.n4.e0;
            if (ju1Var.r3) {
                ju1Var.n2();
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
        if (arrayList.size() == 1 && (a1dVar = this.J2) != null && a1dVar.S() > 1500 && (qh7Var = this.V4) != null && qh7.X4(qh7Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            qh7 qh7Var2 = (qh7) arrayList.get(0);
            String K = fh2.K(cq7.w1(this.X).O0(Long.valueOf(-qh7.E0(qh7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                jz6.w(sb, cq7.w1(this.X).S2, "/", K, "/");
                sb.append(qh7Var2.i1());
                str = sb.toString();
            }
        }
        rr8 rr8Var = new rr8(this, this.H, this.n4, arrayList, str, num, ys8Var, z);
        rr8Var.r0(false);
        rr8Var.getWindow().setSoftInputMode(48);
        cn.h3(new vk8(this, rr8Var, (byte) 5), 250L);
        rr8Var.show();
    }

    public final boolean l() {
        wx1 wx1Var = this.n4;
        if (wx1Var != null) {
            if (wx1Var.f == null) {
                TLRPC.Chat chat = wx1Var.e;
                if (chat != null && !fh2.r0(chat)) {
                    if (fh2.p(this.n4.e) || fh2.u(this.n4.e)) {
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

    public final defpackage.bzc l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():bzc");
    }

    public final void l1(TLRPC.FileLocation fileLocation, tz5 tz5Var, ws8 ws8Var) {
        n1(null, fileLocation, tz5Var, null, null, null, null, 0, ws8Var, null, 0L, 0L, 0L, true, null, null);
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
        cmb cmbVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            cmbVar.animate().setListener(null).cancel();
            cmb cmbVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            cmbVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            or8 or8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            or8Var.setVisibility(i3);
            or8 or8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            or8Var2.setAlpha(f3);
        } else if (z) {
            if (cmbVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (cmbVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new wp4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new wp4(this.u5)).start();
        }
        cmb cmbVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        cmbVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.F7) {
            z3 = true;
        } else {
            z3 = false;
        }
        qs8 qs8Var = this.v5;
        if (!z2) {
            qs8Var.animate().setListener(null).cancel();
            qs8 qs8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            qs8Var2.setVisibility(i);
            qs8 qs8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            qs8Var3.setAlpha(f2);
        } else if (z3) {
            if (qs8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (qs8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new wp4(this.v5)).start();
        }
        qs8 qs8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        qs8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.F7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        cmb cmbVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        cmbVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        qs8 qs8Var5 = this.A5;
        if (!z2) {
            qs8Var5.animate().setListener(null).cancel();
            qs8 qs8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            qs8Var6.setVisibility(i4);
            qs8 qs8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            qs8Var7.setAlpha(f4);
            qs8 qs8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            qs8Var8.setScaleX(f);
            qs8 qs8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            qs8Var9.setScaleY(f5);
        } else if (z6) {
            if (qs8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                k09.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), k93.h, 400L);
            }
        } else if (qs8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            k09.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new wp4(this.A5)), k93.h, 400L);
        }
        qs8 qs8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        qs8Var10.setTag(num3);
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
        fo8 fo8Var = this.G1;
        if (fo8Var != null && (animatorSet = fo8Var.s) != null) {
            animatorSet.cancel();
            fo8Var.s = null;
            fo8Var.f = false;
        }
    }

    public final long m0() {
        ls8 ls8Var = this.j0;
        if (ls8Var != null && ls8Var.y) {
            return ls8Var.getCurrentPosition();
        }
        a1d a1dVar = this.J2;
        if (a1dVar == null) {
            return 0L;
        }
        return a1dVar.S();
    }

    public final boolean m1(qh7 qh7Var, wx1 wx1Var, long j, long j2, long j3, ws8 ws8Var) {
        return n1(qh7Var, null, null, null, null, null, null, 0, ws8Var, wx1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        ls8 ls8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((ls8Var = this.j0) == null || !ls8Var.y || ls8Var.w.isEmpty())) {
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
        xr8 xr8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        xr8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        xr8 xr8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xr8Var2, property, f);
        xr8 xr8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xr8Var3, property2, f2);
        xr8 xr8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xr8Var4, property3, f4);
        xr8 xr8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = cn.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(xr8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(k93.h);
        this.w3.addListener(new ur8(this, (byte) 1));
        this.w3.start();
    }

    public final void n() {
        if (this.g2 == 11) {
            qs8 qs8Var = this.v5;
            if (qs8Var.r0 == 2) {
                qs8Var.setCutOutState(true);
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
                jArr[0] = ((ufa) arrayList.get(i)).b.size;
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
            return ((tz5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        qh7 qh7Var = (qh7) arrayList5.get(i);
        TLRPC.Message message = qh7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = mk4.y(qh7Var.p0, cn.b1(false), false, null, false);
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
            TLRPC.MessageMedia messageMedia = qh7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = mk4.y(document.thumbs, 90, false, null, false);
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
                    TLRPC.PhotoSize y3 = mk4.y(photo.sizes, cn.b1(false), false, null, true);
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
            } else if (((qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && qh7.r1(qh7Var.k).photo != null) || ((qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(qh7Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = mk4.y(qh7Var.p0, cn.b1(true), false, null, true);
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
            } else if (qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) qh7.r1(qh7Var.k)).photo;
            } else {
                if (qh7Var.I0() != null && qh7.i3(qh7Var.I0())) {
                    TLRPC.PhotoSize y5 = mk4.y(qh7Var.I0().thumbs, 90, false, null, false);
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

    public final boolean n1(qh7 qh7Var, TLRPC.FileLocation fileLocation, tz5 tz5Var, tz5 tz5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, ct8 ct8Var, wx1 wx1Var, long j, long j2, long j3, boolean z, zs8 zs8Var, Integer num) {
        TLRPC.Message message;
        ct8 ct8Var2;
        ew1 ew1Var;
        ew1 ew1Var2;
        ew1 ew1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((ct8Var != null || !photoViewer.r()) && (qh7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || tz5Var != null || zs8Var != null))) {
            dt8 M = ct8Var.M(qh7Var, fileLocation, i, true, false);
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
                if ((wx1Var != null && wx1Var.h != null) || ((photoViewer.B5 != 0 && cq7.w1(photoViewer.X).I2(photoViewer.B5)) || ((qh7Var != null && (cq7.w1(photoViewer.X).I2(qh7.E0(qh7Var.k)) || ((message = qh7Var.k) != null && message.noforwards))) || ((qh7Var != null && qh7Var.H2()) || photoViewer.N0(zs8Var))))) {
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
                photoViewer.n4 = wx1Var;
                photoViewer.v4 = num != null;
                kr8 kr8Var = photoViewer.k1;
                if (kr8Var != null) {
                    kr8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                at8 at8Var = photoViewer.R;
                if (at8Var != null) {
                    at8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                qqa qqaVar = photoViewer.M7;
                if (qqaVar != null) {
                    qqaVar.a();
                    photoViewer.M7 = null;
                }
                qqa qqaVar2 = (qqa) new jx0(v28.f(photoViewer.X), photoViewer).b;
                qqaVar2.d(v28.r4);
                qqaVar2.b(v28.b2);
                qqaVar2.b(v28.a2);
                qqaVar2.b(v28.y3);
                qqaVar2.b(v28.Z1);
                qqaVar2.b(v28.Y);
                qqaVar2.b(v28.X);
                qqaVar2.b(v28.k3);
                qqaVar2.b(v28.v);
                qqaVar2.b(v28.e2);
                qqaVar2.b(v28.d2);
                qqaVar2.b(v28.o0);
                qqaVar2.b(v28.A1);
                photoViewer.M7 = qqaVar2;
                photoViewer.d = ct8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (wx1Var == null || (ew1Var3 = wx1Var.H0) == null || !ew1Var3.R) ? null : wx1Var.J3;
                photoViewer.I5 = (wx1Var == null || (ew1Var2 = wx1Var.H0) == null || !ew1Var2.R) ? null : wx1Var.M3;
                photoViewer.J5 = (wx1Var == null || (ew1Var = wx1Var.H0) == null || !ew1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = zs8Var;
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
                    if (qh7Var != null) {
                        int i2 = qh7Var.K1;
                        ho l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (qh7.X4(qh7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.w0();
                                if (MediaController.x().H(qh7Var)) {
                                    photoViewer.h3 = qh7Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !mk4.I(i2).W(qh7Var.I0(), true) && (photoViewer.n2.s() || !mk4.I(i2).W(qh7Var.I0(), false));
                                photoViewer.n2 = null;
                            } else if (qh7Var.t2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (zs8Var != null) {
                        ho l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && zs8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.w0();
                            TLObject d = zs8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !mk4.I(photoViewer.X).W(document, true) && (photoViewer.n2.s() || !mk4.I(photoViewer.X).W(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.e1(qh7Var, fileLocation, tz5Var, tz5Var2, arrayList, arrayList2, list, i, M);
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
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new v(this, c0, layoutParams2, f, M, f2, ct8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((ct8Var2 = photoViewer.d) == null || !ct8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(qh7Var, fileLocation, tz5Var, tz5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.G0();
                    photoViewer.J1();
                    wx1 wx1Var2 = photoViewer.n4;
                    if (wx1Var2 != null) {
                        wx1Var2.o6();
                        UndoView undoView = wx1Var2.R3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.n4.getFragmentView().invalidate();
                    }
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, ct8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(uo6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                rk4.g(e, true);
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
                jr8 jr8Var = this.c8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jr8Var, View.TRANSLATION_Y, jr8Var.getTranslationY(), 0.0f);
                this.K7 = ofFloat;
                ofFloat.setDuration(220L);
                this.K7.setInterpolator(k93.f);
                this.K7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.K7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.K7.cancel();
            }
            jr8 jr8Var2 = this.c8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jr8Var2, View.TRANSLATION_Y, jr8Var2.getTranslationY(), cn.M(58.0f));
            this.K7 = ofFloat2;
            ofFloat2.addListener(new wp4(this.b8));
            this.K7.setDuration(220L);
            this.K7.setInterpolator(k93.f);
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

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, ct8 ct8Var) {
        return n1((qh7) arrayList.get(i), null, null, null, arrayList, null, null, i, ct8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        a1d a1dVar;
        if (this.v1 && (a1dVar = this.J2) != null && !a1dVar.c0() && !U0()) {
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
            this.D2.animate().alpha(1.0f).setInterpolator(k93.j).setDuration(85L).setListener(new fg8(this, textureView.getBitmap(), (byte) 1)).start();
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
                    ufa ufaVar = (ufa) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(ufaVar.b.dc_id);
                    sb.append("_");
                    return jz6.q(sb, ufaVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof p17) {
                                p17 p17Var = (p17) obj;
                                TLRPC.PhotoSize photoSize = p17Var.L;
                                if (photoSize != null) {
                                    return mk4.t(null, photoSize);
                                }
                                TLRPC.Document document = p17Var.J;
                                if (document != null) {
                                    return mk4.t(null, document);
                                }
                                return Utilities.a(p17Var.C) + "." + sz5.x(p17Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return mk4.t(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return mk4.t(null, mk4.y(photo.sizes, cn.b1(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(sz5.x(webDocument2.url, mk4.J(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        zs8 zs8Var = this.m7;
                        if (zs8Var != null) {
                            return zs8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        tz5 tz5Var = (tz5) arrayList2.get(i);
                        tz5 tz5Var2 = (tz5) this.d7.get(i);
                        if (tz5Var != null) {
                            if (tz5Var2 != null && tz5Var2 != tz5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(tz5Var2.f.volume_id);
                                sb3.append("_");
                                return bxb.j(sb3, tz5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(tz5Var.f.volume_id);
                            sb4.append("_");
                            return bxb.j(sb4, tz5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((qh7) arrayList3.get(i)).k;
                    Pattern pattern = mk4.M;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = mk4.y(arrayList4, cn.b1(false), false, null, false)) != null) {
                                    return mk4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (qh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return mk4.t(null, qh7.r1(message).document);
                        } else {
                            if (qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = qh7.r1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = mk4.y(arrayList5, cn.b1(true), false, null, true)) != null) {
                                    return mk4.t(null, y2);
                                }
                                return "";
                            } else if (qh7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (qh7.r1(message).webpage.document != null) {
                                    return mk4.t(null, qh7.r1(message).webpage.document);
                                }
                                if (qh7.r1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = qh7.r1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = mk4.y(arrayList6, cn.b1(false), false, null, false)) != null) {
                                        return mk4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((qh7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) qh7.r1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + sz5.x(webDocument.url, mk4.J(webDocument.mime_type));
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

    public final void p1(List list, int i, int i2, boolean z, ct8 ct8Var, wx1 wx1Var) {
        boolean z2;
        kp kpVar;
        int i3 = i2;
        this.l2 = z;
        oo3 oo3Var = this.W0;
        int i4 = 0;
        if (oo3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oo3Var.getLayoutParams();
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
            qs8 qs8Var = this.A5;
            if (qs8Var != null) {
                qs8Var.m(false, false);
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
            this.d = ct8Var;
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
            this.d = ct8Var;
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
            bt8 bt8Var = this.Q;
            if (bt8Var != null && (kpVar = bt8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                kpVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, ct8Var, wx1Var, 0L, 0L, 0L, true, null, null);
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
            ho0 c = this.c0.c(this.K, null, false);
            c.q(che.i(this.z2));
            c.s(cn.M(20.0f));
            c.r(cn.M(7.0f));
            int M = cn.M(54.0f);
            int M2 = cn.M(54.0f);
            Matrix matrix = un0.a;
            this.M = new tn0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            slf.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final tz5 q0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((ufa) arrayList.get(i)).b.size;
                    }
                    ufa ufaVar = (ufa) arrayList.get(i);
                    if (ufaVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = ufaVar;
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
                        return (tz5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        qh7 qh7Var = (qh7) arrayList4.get(i);
                        TLRPC.Message message = qh7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = mk4.y(qh7Var.p0, cn.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tz5.f(y, qh7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = qh7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return tz5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = mk4.y(photo.sizes, cn.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tz5.f(y2, qh7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((qh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) && qh7.r1(qh7Var.k).photo != null) || ((qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(qh7Var.k).webpage != null)) {
                                if (qh7.F3(qh7Var.k)) {
                                    return tz5.b(qh7Var.I0());
                                }
                                TLRPC.PhotoSize y3 = mk4.y(qh7Var.p0, cn.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tz5.f(y3, qh7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return tz5.p(bkd.c(((TLRPC.TL_messageMediaInvoice) qh7.r1(qh7Var.k)).webPhoto));
                            } else {
                                if (qh7Var.I0() != null) {
                                    TLRPC.Document I0 = qh7Var.I0();
                                    if (this.E5 == 5) {
                                        return tz5.b(I0);
                                    }
                                    if (qh7.i3(qh7Var.I0())) {
                                        TLRPC.PhotoSize y4 = mk4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tz5.c(y4, I0);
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
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            a1dVar.f0();
            return;
        }
        ls8 ls8Var = this.j0;
        if (ls8Var != null) {
            ls8Var.e();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.V4 != null) {
            x1(false);
            mk4.I(this.X).g(this.V4.I0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                mk4.I(this.X).g((TLRPC.Document) d);
            }
        }
        dq5 dq5Var = this.p1;
        if (dq5Var != null) {
            dq5Var.setAnimateBackground(true);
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
            if (zl2.Q().U()) {
                zl2.Q().a0(k0());
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        vi9 x;
        vs8 vs8Var = this.Z4;
        ArrayList arrayList = vs8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zyc zycVar = (zyc) vs8Var.e.get(i);
                if (zycVar.a == 0 && (zycVar.b & 1) != 0) {
                    View view = zycVar.I;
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
        fs8 fs8Var;
        int i2;
        fs8 fs8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        fo8 fo8Var = this.G1;
        if (fo8Var != null) {
            fo8Var.setVisibility(4);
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
        vs8 vs8Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = cn.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (fs8Var2.getAdditionalTop() / 2.0f) + M;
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
                    float additionalTop = (fs8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                d17 d17Var = vs8Var.c;
                if (d17Var != null) {
                    int i6 = d17Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * d17Var.e);
                    i2 = (int) (n * d17Var.f);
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
        fs8 fs8Var3 = this.P1;
        if (fs8Var3 != null) {
            if (this.g2 == 11 && (vs8Var == null || vs8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            fs8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(cn.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-cn.M(12.0f), f);
        ofFloat.addUpdateListener(new tp8(this, (byte) 7));
        ofFloat2.addUpdateListener(new tp8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, up.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.j0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new ur8(this, (byte) 3));
        this.r6.start();
    }

    public final void s(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            mu8 mu8Var = this.z3;
            if (mu8Var != null) {
                mu8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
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
            bs8 bs8Var = this.C2;
            if (bs8Var != null) {
                int[] iArr = this.D3;
                bs8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                xs8 xs8Var = this.I2;
                if (xs8Var != null) {
                    xs8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tp8(this, (byte) 5));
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
                xs8 xs8Var2 = this.I2;
                if (xs8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(xs8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property4, y));
                }
                v0(false);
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
                animatorSet.addListener(new tr8(this, view, (byte) 1));
                animatorSet.start();
                ps8 ps8Var = new ps8();
                ps8Var.c = false;
                ps8Var.d = false;
                ps8Var.a = (short) 250;
                ps8Var.b = decelerateInterpolator;
                v2(true, true, ps8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final int s0() {
        return this.w2.left;
    }

    public final void s1() {
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            a1dVar.g0();
            return;
        }
        ls8 ls8Var = this.j0;
        if (ls8Var != null) {
            ls8Var.f();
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
        dt8 dt8Var = this.f5;
        if (dt8Var != null) {
            dt8Var.a.u0(true, true);
        }
        ct8 ct8Var = this.d;
        dt8 dt8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (ct8Var != null) {
            qh7 qh7Var = this.V4;
            tz5 tz5Var = this.b5;
            if (tz5Var != null) {
                tL_fileLocationToBeDeprecated = tz5Var.f;
            }
            dt8Var2 = ct8Var.M(qh7Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = dt8Var2;
        if (dt8Var2 != null && !dt8Var2.s) {
            dt8Var2.a.u0(false, true);
        }
    }

    public final TLRPC.Document t0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof e17) {
                e17 e17Var = (e17) obj;
                if (!e17Var.v && !e17Var.w && !e17Var.u) {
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
        ed7 e;
        float f;
        int i;
        ed7 e2;
        ed7 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.Y8 = true;
        a1d a1dVar = this.J2;
        if (a1dVar != null) {
            if (!hq.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            a1dVar.s0(z);
        }
        if (this.J2 != null && hq.w() && ((atomicInteger = hq.b) == null || atomicInteger.get() <= 0)) {
            lq9 e4 = hq.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            lq9 e5 = hq.e();
            if (e5 == null) {
                m = false;
            } else if (!hq.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            a1d a1dVar2 = this.J2;
            if (m) {
                a1dVar2.g0();
            } else {
                a1dVar2.f0();
            }
            if (this.I != null) {
                float g = hq.g();
                lq9 e6 = hq.e();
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
                    lq9 e7 = hq.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            lq9 e8 = hq.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            z(true, false, f4);
        }
        sl2 sl2Var = this.A0;
        if (sl2Var != null) {
            sl2Var.a(hq.w());
        }
        this.Y8 = false;
    }

    public final void u() {
        qh7 qh7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        qh7 qh7Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((qh7Var = this.V4) == null || !qh7Var.C4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    qh7 qh7Var3 = (qh7) arrayList.get(i4);
                    if (!qh7.X4(qh7Var3.k) && !qh7Var3.q5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (qh7Var3.q5() && (qh7Var2 = this.V4) != null && qh7Var2.i1() == qh7Var3.i1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = qh7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = qh7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = qh7Var3.I0();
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

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.n17 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, n17, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, ps8.e);
    }

    public final void v(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v(boolean):void");
    }

    public final sm9 v0(boolean z) {
        lu8 lu8Var;
        qu4 qu4Var;
        RectF rectF = new RectF();
        if (!z && (lu8Var = this.Z8) != null && (qu4Var = lu8Var.e) != null) {
            qu4Var.g(rectF);
        } else {
            er8 er8Var = this.h9;
            qu4.k(rectF, er8Var.Y(), er8Var.q0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void v1() {
        cmb cmbVar = this.r5;
        if (cmbVar != null && this.g2 == 11) {
            if (this.F7) {
                cmbVar.c();
            } else {
                cmbVar.m(this.E4.m(), this.E4.Y, i0(this.w4), g0(), new bq8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.ps8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, ps8):void");
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(cn.M(36.0f) * f3);
            this.X0.setAlpha(f);
            xk5 xk5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xk5Var.setVisibility(i2);
            if (this.j2) {
                hr0 hr0Var = this.T0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                hr0Var.setVisibility(i3);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(cn.M(36.0f) * f);
                oo3 oo3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                oo3Var.setVisibility(i4);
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
                yx1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = ox3.a(cn.M(40.0f), 6.0f);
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
        txb txbVar = this.W8;
        txbVar.a = 0L;
        txbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            txbVar.c(f);
        }
        txbVar.a(0L);
        if (txbVar.b) {
            j = -1;
        } else {
            j = txbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.X8.f(j);
        if (renderNode2 == null) {
            yx1.l();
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
        jr8 jr8Var = this.c8;
        jr8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        jr8Var.T = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jr8Var.R = z2;
        jr8Var.K = str;
        jr8Var.L = j;
        jr8Var.d = f;
        jr8Var.e = f2;
        float f3 = jr8Var.s;
        if (f3 < f) {
            jr8Var.s = f;
        } else if (f3 > f2) {
            jr8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                jr8Var.S = open;
                jr8Var.T.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = jr8Var.T.extractMetadata(9);
            if (extractMetadata != null) {
                jr8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = jr8Var.T.extractMetadata(18);
            if (extractMetadata2 != null) {
                jr8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = jr8Var.T.extractMetadata(19);
            if (extractMetadata3 != null) {
                jr8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = jr8Var.T.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = jr8Var.b;
                jr8Var.b = jr8Var.c;
                jr8Var.c = i3;
            }
            if (jr8Var.R) {
                jr8Var.f = (float) ((j2 / 1000.0d) / jr8Var.a);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        jr8Var.invalidate();
        this.I8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.j8 = -1;
        this.l8 = 0;
        this.t8 = 25;
        this.E8 = new File(str).length();
        nv3 nv3Var = Utilities.e;
        ns8 ns8Var = new ns8(this, str, j, i);
        this.H8 = ns8Var;
        nv3Var.b(ns8Var);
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
        nk8 nk8Var;
        final File file;
        final nk8 nk8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        nk8 nk8Var3;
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
                    ?? r4 = (qh7) this.a7.get(i2);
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
                    if ((qh7.r1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(r4.k).webpage != null && qh7.r1(r4.k).webpage.document == null) {
                        nk8Var3 = new nk8(this, n0(i2, null), (byte) 6);
                    } else {
                        nk8Var3 = new nk8(this, r4.k, (byte) 7);
                    }
                    if (qh7.X4(r4.k)) {
                        if ((xwa.v0 && r4.B() && !im3.B(qh7.E0(r4.k))) || r4.N2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        nk8 nk8Var4 = nk8Var3;
                        z4 = z10;
                        nk8Var = r4;
                        file = null;
                        file4 = file3;
                        nk8Var2 = nk8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        nk8Var = r4;
                        file = null;
                        file4 = file3;
                        nk8Var2 = nk8Var3;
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
                        if (!botInlineResult.type.equals("video") && !qh7.W4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file2 = new File(mk4.B(3), this.e5[i]);
                            } else if (botInlineResult.photo != null) {
                                file2 = new File(mk4.B(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                mk4.I(this.X);
                                file2 = mk4.L(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file2 = new File(mk4.B(4), Utilities.a(botInlineResult.content.url) + "." + sz5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(mk4.B(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            tz5 tz5Var = (tz5) this.d7.get(i2);
                            if (tz5Var != null) {
                                mk4.I(this.X);
                                M = mk4.M(tz5Var.f, o0(tz5Var), false, true);
                                mk4.I(this.X);
                                M2 = mk4.M(tz5Var.f, o0(tz5Var), true, true);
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
                            ufa ufaVar = (ufa) this.g7.get(i2);
                            mk4.I(this.X);
                            M = mk4.M(ufaVar, null, true, true);
                            mk4.I(this.X);
                            M2 = mk4.M(ufaVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(mk4.B(3), this.e5[i]);
                        file = new File(mk4.B(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        zs8 zs8Var = this.m7;
                        if (zs8Var != null) {
                            File b = zs8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && xwa.v0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            nk8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            nk8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            nk8Var = null;
                            file = null;
                            nk8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    nk8Var2 = null;
                    file4 = M;
                    file = M2;
                    nk8Var = nk8Var2;
                }
                nk8Var2 = null;
                file4 = file2;
                nk8Var = nk8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = nk8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    qh7 qh7Var;
                    wx1 wx1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    nk8 nk8Var5 = nk8Var2;
                    File file8 = null;
                    if (file7 == null && nk8Var5 != null) {
                        file7 = nk8Var5.d();
                    } else if (nk8Var5 != null) {
                        file8 = nk8Var5.d();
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
                    if (!z13 && i4 != 0 && (qh7Var = r7) != null && z14 && gx3.q(photoViewer.X).b(qh7Var.k) != 0 && (((wx1Var = photoViewer.n4) == null || wx1Var.h == null) && !qh7.f6(qh7Var.k) && (I0 = qh7Var.I0()) != null)) {
                        mk4.I(photoViewer.X).a0(I0, qh7Var, 0, 10);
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
                            ir8[] ir8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!mk4.I(photoViewer2.X).V(strArr[i5])) {
                                        ir8VarArr[i5].d(2, false, true);
                                    } else {
                                        ir8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    ir8VarArr[i5].d(0, z20, true);
                                }
                                Float s = sz5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                ir8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        ir8VarArr[i5].d(3, z20, true);
                                    } else {
                                        ir8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.y()) {
                                    if (!z18) {
                                        boolean V = mk4.I(photoViewer2.X).V(strArr[i5]);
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
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || ir8VarArr[0].h == 0))) {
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
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                if (l17Var.b && (!l17Var.d() || (!l17Var.i() && this.g2 != 11))) {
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
        c1d c1dVar = this.o7;
        if (c1dVar != null) {
            c1dVar.f(this.X, null, null);
        }
        E0();
        int i = 0;
        this.H2 = false;
        lu8 lu8Var = this.Z8;
        if (lu8Var != null && lu8Var.c == 0) {
            this.Z8 = null;
            lu8Var.h();
        }
        a1d a1dVar = this.J2;
        HashMap hashMap = k9;
        lr8 lr8Var = this.B2;
        if (a1dVar != null) {
            o();
            cn.r(this.A2);
            cn.r(lr8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new ft8(S));
                qh7 qh7Var = this.V4;
                if (qh7Var != null) {
                    qh7Var.t3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            cn.r(lr8Var);
            if (this.f3 != null) {
                float m0 = ((float) m0()) / ((float) A0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new ft8(m0));
                qh7 qh7Var2 = this.V4;
                if (qh7Var2 != null) {
                    qh7Var2.t3 = Float.valueOf(m0);
                }
            }
        }
        f24 f24Var = this.Z3;
        if (f24Var != null) {
            f24Var.disable();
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
                rk4.g(e, true);
            }
        }
        bs8 bs8Var = this.C2;
        if (bs8Var != null) {
            try {
                this.i0.removeView(bs8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        m();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof xyc) {
                xyc xycVar = (xyc) textureView;
                io4 io4Var = xycVar.b;
                if (io4Var != null) {
                    io4Var.postRunnable(new go4(io4Var, (byte) 0));
                }
                xycVar.a = null;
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
        ir8 ir8Var = this.a1[0];
        while (true) {
            float[] fArr = ir8Var.n;
            if (i < fArr.length) {
                ir8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                ir8Var.a();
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
        hr0 hr0Var = this.T0;
        Property property = View.ALPHA;
        float f9 = 1.0f;
        float f10 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(hr0Var, property, f));
        hr0 hr0Var2 = this.T0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(hr0Var2, property2, f2));
        cmb cmbVar = this.r5;
        if (cmbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(cmbVar, property, f8));
        }
        if (this.r5 != null) {
            or8 or8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(or8Var, property, f7));
        }
        oo3 oo3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(oo3Var, property, f3));
        oo3 oo3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(oo3Var2, property2, f4));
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
            le1 le1Var = this.Y1.f;
            if (le1Var.e) {
                le1Var.m(true);
            }
            le1 le1Var2 = this.Z1.f;
            if (le1Var2.e) {
                le1Var2.m(true);
            }
            this.Y1.f.l();
            this.Z1.f.l();
        }
    }

    public final void y(int i) {
        x0d x0dVar;
        a1d a1dVar = this.J2;
        if (a1dVar != null && a1dVar.d != null && i != a1dVar.l0) {
            a1dVar.l0 = i;
            ArrayList arrayList = a1dVar.S;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                x0dVar = (x0d) a1dVar.S.get(i);
            } else {
                x0dVar = null;
            }
            a1dVar.v0(false, x0dVar);
        }
        if (i == -1) {
            a1d.n0(null, this.V4);
        } else {
            a1d a1dVar2 = this.J2;
            if (a1dVar2 != null) {
                a1d.n0(a1dVar2.Z(i), this.V4);
            }
        }
        O2();
        this.t0.U(null, null);
        try {
            hq.b(0);
            if (zl2.Q().U()) {
                zl2.Q().a0(k0());
            }
            a1d a1dVar3 = this.J2;
            if (a1dVar3 != null) {
                hq.z(a1dVar3.c0());
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
                ir8 ir8Var = this.a1[0];
                if (ir8Var.h != 0 && ir8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ir8Var.f(z3, 0.0f);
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
                    qh7 qh7Var = new qh7(yuc.w0, tL_message, false, false);
                    this.I8 = qh7Var;
                    qh7Var.k.attachPath = new File(mk4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.I8.r0 = new bzc();
                    bzc bzcVar = this.I8.r0;
                    bzcVar.g = this.l8;
                    bzcVar.h = this.m8;
                    this.I8.r0.i = this.n8;
                    bzc bzcVar2 = this.I8.r0;
                    bzcVar2.n = this.t8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        bzcVar2.o = uri.getPath();
                    } else {
                        bzcVar2.o = uri.getPath();
                    }
                }
                bzc bzcVar3 = this.I8.r0;
                long j = this.w8;
                bzcVar3.a = j;
                long j2 = this.x8;
                bzcVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.s8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    bzcVar3.b = j + 5000000;
                }
                bzcVar3.m = this.q8;
                this.I8.r0.k = this.o8;
                this.I8.r0.l = this.p8;
                this.I8.r0.Y = true;
                this.I8.r0.w = this.s8 * 1000.0f;
                if (!MediaController.x().e0(this.I8, true, true, true)) {
                    this.J8 = true;
                }
                this.M8 = true;
                ir8 ir8Var2 = this.a1[0];
                if (ir8Var2.h != 0 && ir8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ir8Var2.f(z2, 0.0f);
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
        vp8 vp8Var = this.y;
        cn.r(vp8Var);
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
                cn.h3(vp8Var, 500L);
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
        gl1 gl1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gl1Var.setAlpha(f);
        gl1 gl1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        gl1Var2.setVisibility(i);
    }

    public final void z(boolean z, boolean z2, float f) {
        if (f != this.x1) {
            this.x1 = f;
            if (this.V4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.x1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + qh7.E0(this.V4.k) + "_" + this.V4.i1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + qh7.E0(this.V4.k) + "_" + this.V4.i1(), this.x1).commit();
                }
            }
            a1d a1dVar = this.J2;
            if (a1dVar != null) {
                a1dVar.u0(this.x1);
            }
            ls8 ls8Var = this.j0;
            if (ls8Var != null) {
                ls8Var.setPlaybackSpeed(this.x1);
            }
        }
        T1(true, z);
        if (z2) {
            this.t0.U(null, null);
        }
    }

    public final int z0(int i) {
        z6c z6cVar = this.z2;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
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
        gl1 gl1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(gl1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new cs8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
