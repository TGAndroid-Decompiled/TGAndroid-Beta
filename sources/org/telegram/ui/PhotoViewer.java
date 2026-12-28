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
public class PhotoViewer implements uv7, i05, h05, kc4 {
    public static Drawable[] i9;
    public static final Paint j9 = new Paint(2);
    public static final HashMap k9 = new HashMap();
    public static DecelerateInterpolator l9;
    public static Paint m9;
    public static final Property n9;
    public static volatile PhotoViewer o9;
    public static volatile PhotoViewer p9;
    public yi2 A0;
    public final boolean[] A1;
    public final rj8 A2;
    public ImageView A3;
    public l68 A4;
    public cl8 A5;
    public float A6;
    public CharSequence A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final xj8 B2;
    public final ImageView[] B3;
    public l68 B4;
    public long B5;
    public float B6;
    public boolean B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public nk8 C2;
    public boolean C3;
    public l68 C4;
    public boolean C5;
    public float C6;
    public ValueAnimator C7;
    public long C8;
    public j8 D0;
    public jaf D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public TLRPC.Document D7;
    public long D8;
    public r6 E0;
    public j7a E1;
    public AnimatorSet E2;
    public boolean E3;
    public ImageReceiver E4;
    public byte E5;
    public float E6;
    public TLRPC.Document E7;
    public long E8;
    public r7 F0;
    public AnimatorSet F1;
    public TextureView F2;
    public Bitmap F3;
    public ImageReceiver F4;
    public long F5;
    public float F6;
    public boolean F7;
    public long F8;
    public r7 G0;
    public sg8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public ek0 G4;
    public long G5;
    public float G6;
    public boolean G7;
    public float G8;
    public Activity H;
    public r7 H0;
    public final r53 H1;
    public boolean H2;
    public ImageView H3;
    public ek0 H4;
    public id9 H5;
    public float H6;
    public defpackage.d H7;
    public zk8 H8;
    public ContextThemeWrapper I;
    public r7 I0;
    public r53 I1;
    public il8 I2;
    public boolean I3;
    public ek0 I4;
    public String I5;
    public float I6;
    public final float[] I7;
    public xa7 I8;
    public y30 J;
    public a8 J0;
    public r53 J1;
    public ccf J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public final float[] J7;
    public boolean J8;
    public ImageView K;
    public q30 K0;
    public nu6 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public ObjectAnimator K7;
    public boolean K8;
    public Drawable L;
    public oje L0;
    public nu6 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public byte L7;
    public boolean L8;
    public um0 M;
    public oje M0;
    public kh8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public fha M7;
    public boolean M8;
    public boolean N;
    public xi2 N0;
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
    public n46 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public float O7;
    public final sn O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public rk8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public final hi8 P7;
    public sn[] P8;
    public ml8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    private Path Q7;
    public RectF Q8;
    public ll8 R;
    public CheckBox R0;
    public qk8 R1;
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
    public fq0 T0;
    public ze T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public LinearGradient T7;
    public float[] T8;
    public tj8 U;
    public FrameLayout U0;
    public gl8 U1;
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
    public ccf V2;
    public long V3;
    public xa7 V4;
    public boolean V5;
    public byte V6;
    public Matrix V7;
    public RenderNode V8;
    public Paint W;
    public ll3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Matrix W7;
    public final wmb W8;
    public int X;
    public sf5 X0;
    public sk8 X1;
    public boolean X2;
    public oj8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public final int[] X7;
    public final xo6 X8;
    public int Y;
    public fc2 Y0;
    public yj8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public pl8 Y7;
    public boolean Y8;
    public int Z;
    public TextView Z0;
    public zj8 Z1;
    public boolean Z2;
    public az3 Z3;
    public final ag2 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public fc2 Z7;
    public xm8 Z8;
    public final fo0 a = new fo0(0, this, h63.h, 380, false);
    public float a0;
    public final uj8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public frb a5;
    public float a6;
    public final ArrayList a7;
    public RadialProgressView a8;
    public float a9;
    public final boolean b;
    public fj8 b0;
    public rj1 b1;
    public sx5 b2;
    public boolean b3;
    public byte b4;
    public yt5 b5;
    public float b6;
    public final SparseArray[] b7;
    public FrameLayout b8;
    public boolean b9;
    public int c;
    public kn0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public yt5 c5;
    public float c6;
    public final ArrayList c7;
    public vj8 c8;
    public boolean c9;
    public nl8 d;
    public wg9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final fd2 d4;
    public r6a d5;
    public float d6;
    public final ArrayList d7;
    public TextView d8;
    public final RectF d9;
    public boolean e;
    public wg9 e0;
    public ImageView e1;
    public v22 e2;
    public String e3;
    public final VideoFramesRewinder e4;
    public final String[] e5;
    public float e6;
    public final ArrayList e7;
    public AnimatorSet e8;
    public boolean e9;
    public boolean f;
    public tn0 f0;
    public ImageView f1;
    public z86 f2;
    public String f3;
    public final ik8 f4;
    public ol8 f5;
    public float f6;
    public final ArrayList f7;
    public long f8;
    public boolean f9;
    public xn0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final w30 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public long g8;
    public final hi8 g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public lq7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public long h8;
    public final qj8 h9;
    public jl8 i0;
    public c7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public volatile int i8;
    public xk8 j0;
    public og6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public volatile int j8;
    public w k0;
    public wj8 k1;
    public boolean k2;
    public boolean k3;
    public final xj8 k4;
    public TL_iv.PageBlock k5;
    public float k6;
    public yt5 k7;
    public int k8;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public tl8 l3;
    public final xj8 l4;
    public au5 l5;
    public float l6;
    public x l7;
    public int l8;
    public a6 m0;
    public ArrayList m1;
    public boolean m2;
    public String m3;
    public final float[][] m4;
    public boolean m5;
    public float m6;
    public kl8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public x9f n1;
    public rn n2;
    public ValueAnimator n3;
    public yv1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public ym5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public ecf o7;
    public volatile int o8;
    public TextView p0;
    public kk5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public volatile int p8;
    public TextView q0;
    public nse q1;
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
    public hua r3;
    public Runnable r4;
    public mbb r5;
    public AnimatorSet r6;
    public final hi8 r7;
    public volatile int r8;
    public boolean s;
    public r7 s0;
    public sl8 s1;
    public mu5 s2;
    public ImageView s3;
    public ol8 s4;
    public ul8 s5;
    public AnimatorSet s6;
    public a8 s7;
    public float s8;
    public r7 t0;
    public m82 t1;
    public boolean t2;
    public lcf t3;
    public ol8 t4;
    public ArrayList t5;
    public j05 t6;
    public pf6 t7;
    public int t8;
    public a8 u0;
    public ImageReceiver u1;
    public qi7 u2;
    public ub u3;
    public boolean u4;
    public ak8 u5;
    public boolean u6;
    public final cp u7;
    public volatile boolean u8;
    public v7 v0;
    public boolean v1;
    public boolean v2;
    public jk8 v3;
    public boolean v4;
    public cl8 v5;
    public final DecelerateInterpolator v6;
    public z86 v7;
    public volatile boolean v8;
    public int w;
    public a8 w0;
    public final hi8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public n41 w7;
    public long w8;
    public AnimatorSet x;
    public a8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final hi8 x4;
    public cl8 x5;
    public float x6;
    public int x7;
    public long x8;
    public final hi8 y;
    public j8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public cl8 y5;
    public float y6;
    public final x73 y7;
    public float y8;
    public a8 z0;
    public final GradientDrawable[] z1;
    public wie z2;
    public ym8 z3;
    public String z4;
    public cl8 z5;
    public float z6;
    public boolean z7;
    public float z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public nd8 d;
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
            z86 z86Var = photoViewer.v7;
            if (z86Var != null) {
                z86Var.b(!this.e);
            }
            z86 z86Var2 = photoViewer.f2;
            if (z86Var2 != null) {
                z86Var2.b(!this.e);
            }
            v22 v22Var = photoViewer.e2;
            if (v22Var != null) {
                boolean z2 = this.e;
                v22Var.K1.u();
                if (v22Var.w4 != z2) {
                    v22Var.w4 = z2;
                    j22 j22Var = v22Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                    if (j22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !v22Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                b72 b72Var = chatAttachAlertPhotoLayout.h0;
                                if (b72Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(b72Var.isFrontface());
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
            nd8 nd8Var;
            ol8 ol8Var;
            Drawable[] drawableArr = PhotoViewer.i9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !nm.S1() && (ol8Var = photoViewer.f5) != null && ol8Var.m != null) {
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
                    rectF.inset(nm.M(1.0f), nm.M(1.0f));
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
            if (getAlpha() != 0 && (nd8Var = this.d) != null) {
                nm.h3(nd8Var);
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
                    nm.i3(new Runnable() {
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
            textPaint.setTextSize(nm.M(15.0f));
            textPaint.setTypeface(nm.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(nm.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = nm.M(100.0f);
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
                dp dpVar = fp.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, dpVar, 0), ObjectAnimator.ofInt(textPaint, dpVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, 0.0f, 1.0f);
                    dp dpVar2 = fp.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, dpVar2, 0, 255), ObjectAnimator.ofInt(textPaint, dpVar2, 0, 255));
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
            float M = nm.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(nm.M(1.0f), measuredHeight - nm.M(14.0f), getMeasuredWidth() - nm.M(1.0f), M);
            canvas.drawRoundRect(rectF, nm.M(15.0f), nm.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * nm.M(5.0f)) + nm.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int d = (int) g59.d(1.0f, this.n, nm.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(nm.M(5.0f) + centerX, d - nm.M(5.0f), centerX - nm.M(5.0f), nm.M(5.0f) + d, paint);
                canvas.drawLine(centerX - nm.M(5.0f), d - nm.M(5.0f), nm.M(5.0f) + centerX, nm.M(5.0f) + d, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(ki6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(20.0f) + this.d, nm.M(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), 1073741824));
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
            n9 = new ej8();
        } else {
            n9 = new qy1(Float.class, "progress", (byte) 2);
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
        this.y = new hi8(this, (byte) 20);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new wg9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new uj8[3];
        this.w1 = new hi8(this, (byte) 21);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new rj8(this);
        this.B2 = new xj8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new fd2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new ik8(this, videoFramesRewinder);
        this.g4 = new w30(this);
        this.k4 = new xj8(this, (byte) 1);
        this.l4 = new xj8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new hi8(this, (byte) 22);
        this.D4 = new ImageReceiver(null);
        this.E4 = new tm(this, (byte) 5);
        this.F4 = new ImageReceiver(null);
        this.G4 = new ek0(1, new hi8(this, (byte) 23));
        this.H4 = new ek0(1, new hi8(this, (byte) 23));
        this.I4 = new ek0(1, new hi8(this, (byte) 23));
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
        this.r7 = new hi8(this, (byte) 24);
        this.u7 = new cp(new int[]{yv7.r, yv7.s, yv7.Y, yv7.X, yv7.k3});
        this.y7 = new x73();
        this.I7 = new float[]{1.0f};
        this.J7 = new float[]{1.0f};
        this.P7 = new hi8(this, (byte) 25);
        this.X7 = new int[2];
        this.f8 = -1L;
        this.g8 = -1L;
        this.h8 = -1L;
        this.j8 = -1;
        this.O8 = new sn(new hi8(this, (byte) 23), 180L, h63.g);
        this.W8 = new Object();
        this.X8 = new xo6();
        this.d9 = new RectF();
        this.g9 = new hi8(this, (byte) 26);
        this.h9 = new qj8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.E4.R(3);
    }

    public static Bitmap D(Bitmap bitmap, nu6 nu6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = nu6Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (nu6Var.e * f), (int) (nu6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && nu6Var.l) {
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
            matrix.postRotate(nu6Var.d + i8);
            matrix.postTranslate(nu6Var.a * f, nu6Var.b * f2);
            float f3 = nu6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            tg4.g(th, true);
            return null;
        }
    }

    public static boolean D0() {
        if (o9 != null) {
            return true;
        }
        return false;
    }

    public static boolean O0(xa7 xa7Var) {
        if (o9 != null && !o9.E3 && o9.e && xa7Var != null && o9.V4 != null && o9.V4.j1() == xa7Var.j1() && xa7.E0(o9.V4.k) == xa7.E0(xa7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(xa7 xa7Var) {
        if (p9 != null && xa7Var != null && p9.V4 != null && p9.V4.j1() == xa7Var.j1() && xa7.E0(p9.V4.k) == xa7.E0(xa7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean Q0(xa7 xa7Var) {
        boolean z;
        if (o9 != null && !o9.E3 && o9.e && !o9.u4 && xa7Var != null) {
            xa7 xa7Var2 = o9.V4;
            if (xa7Var2 == null && o9.d != null) {
                xa7Var2 = o9.d.V();
            }
            if (xa7Var2 != null && xa7Var2.j1() == xa7Var.j1() && xa7.E0(xa7Var2.k) == xa7.E0(xa7Var.k)) {
                z = true;
                if (z && p9 != null) {
                    if (p9.e && !p9.u4 && xa7Var != null && p9.V4 != null && p9.V4.j1() == xa7Var.j1() && xa7.E0(p9.V4.k) == xa7.E0(xa7Var.k)) {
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

    public static boolean R0(frb frbVar) {
        if (o9 != null && o9.e && !o9.u4 && frbVar != null && o9.a5 != null && frbVar.id == o9.a5.id) {
            return true;
        }
        return false;
    }

    public static boolean S0(String str) {
        if (o9 != null && o9.e && !o9.u4 && str != null && str.equals(o9.g5)) {
            return true;
        }
        return false;
    }

    public static int T(ou6 ou6Var) {
        if (ou6Var.d()) {
            return nm.b1(false);
        }
        return 512;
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
        if (Build.VERSION.SDK_INT >= 31 && fna.o() >= 2 && !nm.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(xa7 xa7Var) {
        if (xa7Var != null && xa7.Y4(xa7Var.k)) {
            if (xa7Var.z0 || xa7Var.y0 || xa7Var.O2(true) || (xa7Var.B() && fna.v0)) {
                boolean z = fna.a;
                if (crh.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String p0(yt5 yt5Var) {
        if (yt5Var != null && yt5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer s0() {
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

    public static CharSequence t1(xa7 xa7Var) {
        if (xa7Var.k == null) {
            return "";
        }
        Spannable P5 = xa7.P5(nz3.m(new SpannableStringBuilder(xa7Var.k.translatedText.text), aje.i2.getFontMetricsInt(), false, null, 0), xa7Var.k.translatedText.entities, aje.i2.getFontMetricsInt(), false);
        if (xa7.N(P5)) {
            try {
                nm.c(P5, 5, false, true);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        xa7.h(xa7Var.b4(), P5, true, 0, 0, true);
        xa7.b(P5, xa7Var.k.translatedText.entities, xa7Var.b4(), true, true, true, 0);
        if (xa7.Y4(xa7Var.k)) {
            xa7.h(xa7Var.b4(), P5, true, 3, (int) xa7Var.P0(), false);
        } else if (xa7Var.V3() || xa7.e5(xa7Var.k)) {
            xa7.h(xa7Var.b4(), P5, true, 4, (int) xa7Var.P0(), false);
        }
        return P5;
    }

    public static String y0() {
        File B = og4.B(4);
        return new File(B, fna.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.A(boolean, boolean):void");
    }

    public final long A0() {
        xk8 xk8Var = this.j0;
        if (xk8Var != null && xk8Var.y) {
            return xk8Var.getVideoDuration();
        }
        ccf ccfVar = this.J2;
        if (ccfVar == null) {
            return 0L;
        }
        return ccfVar.U();
    }

    public final float A1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int j0 = j0(this.w4);
            if (j0 == 0) {
                j0 = nm.q.x;
            }
            float h = mq1.h(20.0f, j0, 1) / j0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        if ((uu6Var.J / 90) % 2 != 0) {
                            p = uu6Var.G;
                            n = uu6Var.F;
                        } else {
                            p = uu6Var.F;
                            n = uu6Var.G;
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
        float O = nm.O(24.0f);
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
        boolean z = this.H2;
        xm8 xm8Var = this.Z8;
        if (z) {
            xm8Var.a(new ao0((byte) 20));
            nm.h3(new hi8(this, (byte) 14));
            return;
        }
        xm8Var.a(new ni8(this, (byte) 3));
    }

    public final int B0() {
        int measuredHeight;
        int h0 = h0();
        jl8 jl8Var = this.i0;
        if (jl8Var != null && (measuredHeight = jl8Var.getMeasuredHeight()) > 0) {
            return Math.min(h0, measuredHeight);
        }
        return h0;
    }

    public final void B1() {
        if (!K0()) {
            xa7 xa7Var = this.V4;
            if (xa7Var == null || !xa7Var.D4()) {
                xj8 xj8Var = this.B2;
                nm.r(xj8Var);
                nm.i3(xj8Var, 3000L);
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
                sl8 sl8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(sl8Var, property, f3));
                sl8 sl8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -nm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(sl8Var2, property2, f4));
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
                    this.F1.addListener(new gk8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            sl8 sl8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            sl8Var3.setAlpha(f);
            sl8 sl8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -nm.M(10.0f);
            }
            sl8Var4.setTranslationY(f2);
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

    public final void C() {
        if (this.G1 != null) {
            return;
        }
        sg8 sg8Var = new sg8(this.I, this.z2);
        this.G1 = sg8Var;
        sg8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.b8) - 1, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new dj8(this));
    }

    public final boolean C0() {
        if (c0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void C1(long j) {
        pa9 x;
        ag2 ag2Var = this.Z4;
        ArrayList arrayList = (ArrayList) ag2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                baf bafVar = (baf) ((ArrayList) ag2Var.f).get(i);
                if (bafVar.a == 0 && (bafVar.b & 1) != 0) {
                    View view = bafVar.I;
                    if ((view instanceof cg0) && (x = ((cg0) view).getImageReceiver().x()) != null) {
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
        ccf ccfVar;
        ccf ccfVar2;
        if (this.J2 == null) {
            xk8 xk8Var = this.j0;
            if (xk8Var != null && xk8Var.y) {
                z = xk8Var.K;
            } else {
                return;
            }
        } else {
            z = this.S3;
        }
        n();
        nm.r(this.B2);
        if (z) {
            q1();
        } else {
            if (this.v1) {
                if (Math.abs(this.c8.getProgress() - this.c8.getRightProgress()) < 0.01f || ((ccfVar2 = this.J2) != null && ccfVar2.S() == this.J2.U())) {
                    E1(this.c8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.c8.getRightProgress()) < 0.01f || ((ccfVar = this.J2) != null && ccfVar.S() == this.J2.U())) {
                    E1(0.0f);
                }
                B1();
            }
            s1();
        }
        this.i0.invalidate();
    }

    public final void D1(long j) {
        xk8 xk8Var = this.j0;
        if (xk8Var != null && xk8Var.y) {
            xk8Var.h(j);
        } else {
            ccf ccfVar = this.J2;
            if (ccfVar != null) {
                ccfVar.o0(j);
            }
        }
        R2();
    }

    public final void D2() {
        View view = this.W3;
        if (view != null) {
            uj8 uj8Var = this.a1[0];
            int i = uj8Var.h;
            if (uj8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(ki6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(ki6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(ki6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(ki6.M0(2131754926, "AccActionPause"));
                }
                this.W3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void E() {
        nu6 nu6Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            nu6Var = new nu6();
            nu6Var.k = this.H1.i;
        } else {
            nu6Var = (nu6) this.Z4.d;
        }
        nu6 nu6Var2 = nu6Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        mbb mbbVar = this.r5;
        if (mbbVar != null && mbbVar.getSourceBitmap() != null) {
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
            RectF rectF = nm.P;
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
            RectF rectF2 = nm.P;
            rectF2.set(((-m.getWidth()) / 2.0f) * f2, ((-m.getHeight()) / 2.0f) * f2, (m.getWidth() / 2.0f) * f2, (m.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(m, (Rect) null, rectF2, new Paint(3));
        }
        qk8 qk8Var = new qk8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, nu6Var2);
        this.R1 = qk8Var;
        qk8Var.s.setOnClickListener(new ii8(this, (byte) 5));
        this.R1.w.setOnClickListener(new ii8(this, (byte) 6));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, nqh.c(-1.0f, -1));
        this.S1 = false;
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
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            ccfVar.o0(f * ((float) ccfVar.U()));
            return;
        }
        xk8 xk8Var = this.j0;
        if (xk8Var != null) {
            xk8Var.h(f * xk8Var.getVideoDuration());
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
                f = Math.max(f, nm.M(48.0f));
            }
            CounterView counterView = this.S0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, nm.M(100.0f));
            }
            ml8 ml8Var = this.Q;
            ValueAnimator valueAnimator = ml8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ml8Var.n = null;
            }
            ml8Var.r = f;
            ml8Var.c[0].setRightPadding((int) f);
            ml8Var.d.setRightPadding(f);
        }
    }

    public final void F() {
        int p;
        int n;
        nu6 nu6Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                z9f z9fVar = (z9f) textureView;
                p = z9fVar.getVideoWidth();
                n = z9fVar.getVideoHeight();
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
            ag2 ag2Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                nu6Var = new nu6();
                nu6Var.k = this.H1.i;
            } else {
                nu6Var = (nu6) ag2Var.d;
            }
            nu6 nu6Var2 = nu6Var;
            n46 n46Var = new n46(this.k0, false, new ni8(this, (byte) 2));
            n46Var.f = true;
            n46Var.g = true;
            this.O1 = n46Var;
            if (this.w4 == 3) {
                z = false;
            }
            n46Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            rk8 rk8Var = new rk8(this, activity, activity, i2, bitmap2, m, this.E4.Y, (ArrayList) ag2Var.f, nu6Var2, new hi8(this, (byte) 11), this.z2);
            this.P1 = rk8Var;
            in0 c = this.c0.c(rk8Var.G0, null, false);
            c.q(ksg.i(this.z2));
            rk8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), nqh.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new hi8(this, (byte) 12));
            this.P1.getCancelView().setOnClickListener(new ii8(this, (byte) 9));
            this.P1.p0(nm.M(126.0f));
            this.P1.setOffsetTranslationX(-nm.M(12.0f));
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
        SharedPreferences g1 = gj7.g1();
        int i2 = this.j8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = g1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        au3 q = au3.q(this.X);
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
        } else if (obj instanceof uu6) {
            charSequence = ((uu6) obj).a;
        } else if (!(obj instanceof frb) && (obj instanceof yu6)) {
            charSequence = ((yu6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            e0().setText("");
        } else {
            e0().setText(nn.cloneSpans(charSequence, 3));
        }
        nx3 editText = e0().f.getEditText();
        yv1 yv1Var = this.n4;
        if (yv1Var != null && ((encryptedChat = yv1Var.h) == null || nm.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(nm.M(36.0f) * f3);
            this.X0.setAlpha(f);
            sf5 sf5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            sf5Var.setVisibility(i2);
            if (this.j2) {
                fq0 fq0Var = this.T0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                fq0Var.setVisibility(i3);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(nm.M(36.0f) * f);
                ll3 ll3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                ll3Var.setVisibility(i4);
                this.W0.setAlpha(f3);
                this.W0.setTranslationY(nm.M(36.0f) * f);
            }
        }
    }

    public final void G0() {
        sg8 sg8Var = this.G1;
        if (sg8Var != null) {
            sg8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            y53 y53Var = this.G1.b;
            y53Var.q();
            CropAreaView cropAreaView2 = y53Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        daf dafVar;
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
        nu6 nu6Var;
        nu6 nu6Var2;
        tub tubVar;
        int i3;
        yv1 yv1Var;
        mu5 mu5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!L0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (mu5Var = this.s2) != null) {
                    TLObject tLObject = mu5Var.a;
                    if (tLObject instanceof qzc) {
                        qzc qzcVar = (qzc) tLObject;
                        String str3 = qzcVar.first_name;
                        long j2 = qzcVar.id;
                        str2 = str3;
                        j = j2;
                    } else {
                        str2 = "";
                        j = 0;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.i0.getContext());
                    int M = nm.M(8.0f);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.W0 = M;
                    Context context = this.i0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    sd0 sd0Var = new sd0((wie) null);
                    view.e = new Path();
                    sd0Var.p(b6f.h(b6f.w0).f());
                    imageReceiver.S(b6f.h(b6f.w0).f(), sd0Var, null);
                    imageReceiver2.S(b6f.h(b6f.w0).f(), sd0Var, null);
                    Drawable drawable = context.getDrawable(2131232071);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    jl8 jl8Var = this.i0;
                    sg8 sg8Var = this.G1;
                    sd0Var.n(tLObject2);
                    imageReceiver.S(tLObject2, sd0Var, null);
                    view.c = jl8Var;
                    view.d = sg8Var;
                    zeVar.Z = view;
                    if (this.s2.c == 1) {
                        if (b6f.h(this.X).n == j) {
                            zeVar.X = nm.X2(ki6.M0(2131745055, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            zeVar.X = nm.X2(ki6.a0(null, null, 2131745056, str2, str2));
                        }
                        if (this.K4) {
                            M0 = ki6.M0(2131745053, "SetVideo");
                        } else {
                            M0 = ki6.M0(2131745075, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            zeVar.X = nm.X2(ki6.a0(null, null, 2131743845, str2));
                        } else {
                            zeVar.X = nm.X2(ki6.a0(null, null, 2131743856, str2));
                        }
                        M0 = ki6.M0(2131743854, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), new q78((byte) 10));
                    alertDialog$Builder.j(str4, new re() {
                        @Override
                        public final void u(ze zeVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.i9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    zeVar.M = aje.Yg;
                    zeVar.U0 = true;
                    zeVar.k(ro2.p(-15461356, 204));
                    zeVar.show();
                    zeVar.p(aje.v0(null, aje.Wg, false));
                    zeVar.setOnDismissListener(new aj3(this, (byte) 1));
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
                            tg4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (yv1Var = this.n4) != null) {
                tub tubVar2 = yv1Var.e;
                if (yv1Var.i() != null || ((pe2.T(tubVar2) && tubVar2.megagroup) || !pe2.T(tubVar2))) {
                    gj7.w1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            daf m0 = m0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof ou6) {
                    ((ou6) obj).s = m0;
                }
            }
            yv1 yv1Var2 = this.n4;
            if (yv1Var2 != null && (tubVar = yv1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && m0 == null) {
                    if (!pe2.p(tubVar)) {
                        emb.w(null, 2131749201, new u41(this.i0, this.z2), null);
                        return;
                    }
                } else if (!pe2.u(tubVar)) {
                    emb.w(null, 2131749197, new u41(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (m0 != null) {
                long j3 = ((float) m0.q) * 0.9f;
                if ((j3 > 2097152000 && !b6f.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        v22 v22Var = this.e2;
                        new gb6(6, b6f.w0, null, v22Var.b.getContext(), v22Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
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
                        int j0 = j0(this.w4);
                        h0();
                        float M2 = j0 - nm.M(20.0f);
                        mbb mbbVar = this.r5;
                        if (mbbVar != null && mbbVar.m0 && mbbVar.getSourceBitmap() != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.r5.h(canvas, false, null, false);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.E4.g(canvas);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.r5.h(canvas, true, null, false);
                            canvas.restore();
                        } else {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
                            this.E4.g(canvas);
                            canvas.restore();
                        }
                        if (this.A4 != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / M2, createBitmap.getHeight() / M2);
                            g(canvas);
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
                                f6 = nm.V1(0.0f, this.i6, this.n6);
                                f = 2.0f;
                                f2 = nm.V1(this.c6, this.g6, this.n6);
                                c = 5;
                                f3 = nm.V1(this.d6, this.h6, this.n6);
                                f4 = nm.V1(this.a6, this.f6, this.n6);
                                f5 = nm.V1(this.Z5, this.e6, this.n6);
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
                            int j02 = j0(this.w4);
                            int h0 = h0();
                            matrix.preTranslate(f5, f4 + 0.0f);
                            matrix.preScale(f2, f2);
                            matrix.preRotate(f3);
                            int p = this.E4.p();
                            int n = this.E4.n();
                            float f10 = j02;
                            float f11 = h0;
                            float min = Math.min(f10 / p, f11 / n);
                            r53 r53Var = this.H1;
                            int i4 = r53Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = r53Var.j;
                            float f13 = r53Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            ag2 ag2Var = this.Z4;
                            if (i5 == 1 || r53Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    nu6 nu6Var3 = (nu6) ag2Var.d;
                                    if (nu6Var3 != null && nu6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    il8 il8Var = this.I2;
                                    if (il8Var != null) {
                                        il8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                nu6 nu6Var4 = (nu6) ag2Var.d;
                                if (nu6Var4 != null) {
                                    f7 = nu6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f16 / min) / rh4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(r53Var.d * 1.0f, r53Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(emb.C(r53Var.b, f14, min, 1.0f), emb.C(r53Var.c, f15, min, 1.0f));
                                float f18 = r53Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (nu6Var2 = (nu6) ag2Var.d) != null && nu6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, rh4.h(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = uu6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                baf a = ((baf) obj3).a();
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
                                if (uu6Var.w && (nu6Var = uu6Var.A) != null) {
                                    a.e = (float) (a.e - ((nu6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = xa7.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            daf dafVar2 = new daf();
                            dafVar2.J = true;
                            dafVar2.k = 512;
                            dafVar2.h = 512;
                            dafVar2.l = 512;
                            dafVar2.i = 512;
                            dafVar2.H = arrayList;
                            long k = Utilities.k(uu6Var.t, 2999L, 800L);
                            dafVar2.r = k;
                            dafVar2.w = k;
                            dafVar2.m = 200000;
                            dafVar2.n = 30;
                            z5 = true;
                            dafVar2.O = true;
                            dafVar2.q = 262144L;
                            dafVar = dafVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            dafVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = xt5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        og4.I(b6f.w0);
                        String file = og4.M(W, "webp", z5, z5).toString();
                        if (dafVar != null) {
                            dafVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && nz3.g(str7) != null) {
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
                        my2 e = my2.e();
                        mbb mbbVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        ck8 ck8Var = new ck8(this, file, dafVar, uu6Var, z, i, i2, z3);
                        jy2 jy2Var = e.U;
                        Activity X = nm.X(mbbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(ck8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = dafVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new x73(), 0);
                            nm.r(jy2Var);
                            nm.i3(jy2Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 5;
                this.d.L(this.R4, m0, z, i, i2, z3);
            } else {
                b = 5;
                this.d.c(m0);
            }
            if (this.S) {
                if (this.T) {
                    nm.i3(new xi8(this, b), 200L);
                } else {
                    A(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        xa7 xa7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (xa7Var = (xa7) arrayList.get(this.S4)) != null) {
            if (this.p5 && (message = xa7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, yye.D0())) {
                K1(xa7Var, t1(xa7Var), false, true);
            } else {
                K1(xa7Var, xa7Var.z, this.p5, true);
            }
        }
    }

    public final void H() {
        tl8 tl8Var = new tl8(this.i0.getContext(), this);
        this.l3 = tl8Var;
        this.i0.addView(tl8Var, nqh.e(-1, 48, 83));
        mk4 mk4Var = new mk4(this);
        hk8 hk8Var = new hk8(this, mk4Var);
        ub ubVar = new ub((byte) 28, this.i0.getContext(), this);
        this.u3 = ubVar;
        ubVar.setAccessibilityDelegate(hk8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, nqh.c(-1.0f, -1));
        lcf lcfVar = new lcf(this.u3);
        this.t3 = lcfVar;
        lcfVar.z = nm.M(2.0f);
        lcf lcfVar2 = this.t3;
        lcfVar2.k = 872415231;
        lcfVar2.l = 872415231;
        lcfVar2.m = -1;
        lcfVar2.n = -1;
        lcfVar2.A = 1509949439;
        lcfVar2.j = mk4Var;
        jk8 jk8Var = new jk8(this, this.i0.getContext(), new oi8(this));
        this.v3 = jk8Var;
        jk8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, nqh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        hua huaVar = new hua(this.i0.getContext());
        this.r3 = huaVar;
        huaVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, nqh.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232267);
        this.s3.setContentDescription(ki6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(aje.d0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, nqh.e(48, 48, 53));
        this.s3.setOnClickListener(new wi8(this, (byte) 6));
    }

    public final void H0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.H0(int):void");
    }

    public final void H1(mu5 mu5Var) {
        String str;
        int i;
        qzc qzcVar;
        this.s2 = mu5Var;
        if (this.g2 == 1) {
            if (U2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (mu5Var != null && (qzcVar = mu5Var.b) != null && mu5Var.c == 1 && this.s2.d) {
                boolean z = mu5Var.e;
                sg8 sg8Var = this.G1;
                String str2 = qzcVar.first_name;
                if (z) {
                    sg8Var.setSubtitle(ki6.a0(null, null, 2131745068, str2));
                } else {
                    sg8Var.setSubtitle(ki6.a0(null, null, 2131745069, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (mu5Var != null) {
            if (mu5Var.c == 2) {
                if (mu5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743846;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743857;
                }
                Y1(ki6.M0(i, str));
            }
            if (mu5Var.e) {
                this.d8.setText(ki6.M0(2131745091, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = aje.ig;
        int z0 = z0(i);
        ll3 ll3Var = this.W0;
        if (ll3Var != null) {
            ll3Var.k();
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
        fc2 fc2Var = this.Y0;
        if (fc2Var != null) {
            ((TextView) fc2Var.b).setTextColor(z0);
        }
        fc2 fc2Var2 = this.Z7;
        if (fc2Var2 != null) {
            ((TextView) fc2Var2.b).setTextColor(z0);
        }
        rk8 rk8Var = this.P1;
        if (rk8Var != null) {
            rk8Var.updateColors();
        }
        kh8 kh8Var = this.M1;
        if (kh8Var != null) {
            ImageView imageView6 = kh8Var.F0;
            ImageView imageView7 = kh8Var.E0;
            ImageView imageView8 = kh8Var.D0;
            wie wieVar = kh8Var.M0;
            TextView textView = kh8Var.k0;
            if (textView != null) {
                textView.setTextColor(aje.u0(i, wieVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(aje.u0(i, wieVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(aje.u0(i, wieVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(aje.u0(i, wieVar), mode));
            }
            kh8Var.e();
        }
        yj8 yj8Var = this.Y1;
        if (yj8Var != null) {
            yj8Var.H(this.z2);
        }
        zj8 zj8Var = this.Z1;
        if (zj8Var != null) {
            zj8Var.H(this.z2);
        }
        vj8 vj8Var = this.c8;
        if (vj8Var != null) {
            vj8Var.invalidate();
        }
        sl8 sl8Var = this.s1;
        if (sl8Var != null) {
            int childCount = sl8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof xh8) {
                    ((xh8) childAt).c.b(aje.Q9, aje.R9, aje.P9);
                }
            }
        }
        oj8 oj8Var = this.X3;
        if (oj8Var != null) {
            oj8Var.N0(true);
        }
    }

    public final void I(wu6 wu6Var) {
        yn0 yn0Var;
        if (this.F2 == null) {
            nk8 nk8Var = new nk8((byte) 0, this.H, this);
            this.C2 = nk8Var;
            nk8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, nqh.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                z9f z9fVar = new z9f(this.J2, this.H);
                this.f0.e();
                tn0 tn0Var = this.f0;
                z9fVar.s = tn0Var;
                lk4 lk4Var = z9fVar.b;
                if (lk4Var != null && (yn0Var = lk4Var.M) != null) {
                    tn0 tn0Var2 = yn0Var.t;
                    if (tn0Var2 != null && tn0Var2.m != null) {
                        tn0Var2.m = null;
                    }
                    yn0Var.t = tn0Var;
                    if (tn0Var != null && tn0Var.m != yn0Var) {
                        tn0Var.m = yn0Var;
                        tn0Var.d();
                    }
                }
                if (wu6Var != null) {
                    z9fVar.setDelegate(new ti8(wu6Var, (byte) 0));
                }
                this.F2 = z9fVar;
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
                this.C2.addView(this.F2, nqh.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, nqh.e(-1, -1, 17));
            }
            il8 il8Var = new il8(this.H, this);
            this.I2 = il8Var;
            il8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, nqh.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, nqh.e(-1, -1, 17));
            }
        }
    }

    public final void I0() {
        mbb mbbVar = this.r5;
        if (mbbVar == null || !mbbVar.c0) {
            wg9 wg9Var = this.d0;
            if (wg9Var != null) {
                Iterator it = wg9Var.iterator();
                while (it.hasNext()) {
                    gn0 gn0Var = ((in0) it.next()).k0;
                    if (gn0Var != null) {
                        gn0Var.h = true;
                    }
                }
            }
            wg9 wg9Var2 = this.e0;
            if (wg9Var2 != null) {
                Iterator it2 = wg9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            yj8 yj8Var = this.Y1;
            if (yj8Var != null) {
                yj8Var.m();
            }
            zj8 zj8Var = this.Z1;
            if (zj8Var != null) {
                zj8Var.m();
            }
            cl8 cl8Var = this.v5;
            if (cl8Var != null) {
                cl8Var.invalidate();
            }
            cl8 cl8Var2 = this.x5;
            if (cl8Var2 != null) {
                cl8Var2.invalidate();
            }
            cl8 cl8Var3 = this.y5;
            if (cl8Var3 != null) {
                cl8Var3.invalidate();
            }
            cl8 cl8Var4 = this.z5;
            if (cl8Var4 != null) {
                cl8Var4.invalidate();
            }
            cl8 cl8Var5 = this.A5;
            if (cl8Var5 != null) {
                cl8Var5.invalidate();
            }
            vj8 vj8Var = this.c8;
            if (vj8Var != null && vj8Var.u0) {
                vj8Var.invalidate();
            }
            jl8 jl8Var = this.i0;
            if (jl8Var != null) {
                jl8Var.invalidate();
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
        jl8 jl8Var;
        int i;
        if (this.g2 != 1 && (jl8Var = this.i0) != null) {
            if (!z) {
                if (jl8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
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

    public final boolean J() {
        boolean z = false;
        if (this.r6 != null || this.G1 == null) {
            return false;
        }
        this.i6 = 1.0f;
        this.p6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f));
        this.r6.setDuration(250L);
        this.r6.setInterpolator(h63.f);
        this.r6.addListener(new gk8(this, (byte) 0));
        this.r6.start();
        w53 w53Var = this.G1.b.P;
        if (w53Var != null) {
            z = w53Var.j;
        }
        return !z;
    }

    public final void J0() {
        xm8 xm8Var = this.Z8;
        if (xm8Var != null) {
            xm8Var.e();
        }
    }

    public final void J1() {
        z9f z9fVar;
        z9f z9fVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((z9fVar2 = (z9f) this.F2) != null && z9fVar2.getVideoWidth() > 0 && z9fVar2.getVideoHeight() > 0)) {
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
                    sg8 sg8Var = this.G1;
                    if (this.v1) {
                        z9fVar = (z9f) this.F2;
                    } else {
                        z9fVar = null;
                    }
                    sg8Var.b(bitmap, i2, false, false, this.H1, z9fVar, (nu6) this.Z4.d);
                }
            }
        }
    }

    public final void J2(float f) {
        int j0;
        int h0;
        boolean z;
        View view;
        nk8 nk8Var = this.C2;
        if (nk8Var != null && nk8Var.getVisibility() == 0 && this.K3) {
            if (this.H2) {
                view = this.G2;
            } else {
                view = this.F2;
            }
            f *= Math.min(j0(this.w4) / view.getMeasuredWidth(), B0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.E4;
        float f2 = imageReceiver.Q0;
        float f3 = imageReceiver.R0;
        nu6 nu6Var = (nu6) this.Z4.d;
        if (nu6Var != null) {
            f2 *= nu6Var.e;
            f3 *= nu6Var.f;
        }
        if (this.g2 == 11) {
            j0 = (int) (f2 * f);
        } else {
            j0 = ((int) ((f2 * f) - j0(this.w4))) / 2;
        }
        if (this.g2 == 11) {
            h0 = (int) (f3 * f);
        } else {
            h0 = ((int) ((f3 * f) - h0())) / 2;
        }
        float f4 = 0.0f;
        if (j0 > 0) {
            this.G6 = -j0;
            this.H6 = j0;
        } else {
            this.H6 = 0.0f;
            this.G6 = 0.0f;
        }
        if (h0 > 0) {
            this.I6 = -h0;
            this.J6 = h0;
        } else {
            this.J6 = 0.0f;
            this.I6 = 0.0f;
        }
        rk8 rk8Var = this.P1;
        if (rk8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = rk8Var.b1;
            boolean z2 = !z;
            if (rk8Var.H1 != z2) {
                rk8Var.H1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                vs8.u(animate.alpha(f4), h63.h, 240L);
            }
        }
    }

    public final boolean K(float f, boolean z, Runnable runnable) {
        sg8 sg8Var;
        float f2;
        if (this.r6 == null && (sg8Var = this.G1) != null) {
            sg8Var.b.i();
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
                    nu6 nu6Var = (nu6) this.Z4.d;
                    if (nu6Var != null) {
                        p = (int) (p * nu6Var.e);
                        n = (int) (n * nu6Var.f);
                    }
                    float f3 = p;
                    float f4 = n;
                    float min = Math.min(j0(1) / f3, g0(1, false) / f4);
                    if (Math.abs((f / 90.0f) % 2.0f) == 1.0f) {
                        f2 = Math.min(j0(1) / f4, g0(1, false) / f3);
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
            ofFloat.addUpdateListener(new iz1(this, f, this.G1.c.getRotation(), (byte) 6));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(h63.f);
            this.r6.addListener(new fp4(this, f, runnable, (byte) 3));
            this.r6.start();
            if (Math.abs(this.G1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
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
            tg4.g(e, true);
            return false;
        }
    }

    public final void K1(xa7 xa7Var, CharSequence charSequence, boolean z, boolean z2) {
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
        SpannableStringBuilder cloneSpans = nn.cloneSpans(charSequence, 3);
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
                        this.T0.addView(this.U1, nqh.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        sk8 sk8Var = new sk8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = sk8Var;
                        this.U1.setScrollView(sk8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, nqh.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (xa7Var != null && xa7Var.D4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(aje.X(620756991, 369098751, 8, 8));
                            cxh.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(nm.o());
                            this.V1.addView(this.W1, nqh.e(-2, -2, 17));
                            this.V1.setOnClickListener(new ii8(this, (byte) 4));
                        }
                        nm.F2(this.V1);
                        this.W1.setText(xa7Var.Y0);
                        this.d2.addView(this.V1, nqh.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.U1.setPadding(0, 0, 0, nm.M(64.0f));
                        this.V1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.V1;
                        if (frameLayout4 != null) {
                            nm.F2(frameLayout4);
                            this.U1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.U1.getCurrentView().getText());
                gl8 gl8Var = this.U1;
                if (z2) {
                    currentView = gl8Var.getNextView();
                } else {
                    currentView = gl8Var.getCurrentView();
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
                        Point point = nm.q;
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
                        TransitionSet duration = new TransitionSet().addTransition(new tk8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new tk8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new vk8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    sk8 sk8Var2 = this.X1;
                    if (sk8Var2 != null) {
                        sk8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    aje.H(null, true);
                    if (xa7Var == null || !this.p5 || (message = xa7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, yye.D0())) {
                        if (xa7Var != null && !xa7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            xa7Var.c(spannableString, true, false);
                            if (xa7.Y4(xa7Var.k)) {
                                xa7.h(xa7Var.b4(), spannableString, false, 3, (int) xa7Var.P0(), false);
                            }
                            cloneSpans = nz3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = nz3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (xa7Var != null && xa7Var.D4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(xa7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) xa7Var.S0);
                            spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new al8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        gl8 gl8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        gl8Var2.a(cloneSpans, z2, z7);
                        sk8 sk8Var3 = this.X1;
                        if (sk8Var3 != null) {
                            sk8Var3.H(sk8Var3.getWidth(), sk8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    gl8 gl8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    gl8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    gl8 gl8Var4 = this.U1;
                    if (z10) {
                        gl8Var4.a(ki6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        gl8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        gl8 gl8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        gl8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof fl8) {
                    ((fl8) this.U1.getCurrentView()).setLoading(z);
                }
                if (isEmpty || !z) {
                    z8 = false;
                }
                this.t2 = z8;
                return;
            }
        }
        e0().setText(cloneSpans);
        this.U1.setVisibility(8);
    }

    public final void K2() {
        boolean z;
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            if (!sp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            ccfVar.s0(z);
        }
        boolean z2 = this.u8;
        c7 c7Var = this.i1;
        if (!z2) {
            c7Var.setEnabled(false);
            this.i1.setClickable(false);
            this.i1.animate().alpha(0.5f).setDuration(180L).start();
            this.c8.setMode(0);
            return;
        }
        c7Var.setEnabled(true);
        this.i1.setClickable(true);
        this.i1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.h4 == null) {
                this.Q.a(ki6.M0(2131744806, "SoundMuted"), true);
            }
            lq7 lq7Var = this.h1;
            lq7Var.e = true;
            lq7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            vj8 vj8Var = this.c8;
            if (i == 1) {
                vj8Var.setMaxProgressDiff(9600.0f / this.s8);
                this.c8.setMode(1);
                Q2();
                return;
            }
            vj8Var.setMaxProgressDiff(1.0f);
            this.c8.setMode(0);
            return;
        }
        this.Q.a(this.N8, true);
        lq7 lq7Var2 = this.h1;
        lq7Var2.e = false;
        lq7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.c8.setMaxProgressDiff(1.0f);
        this.c8.setMode(0);
    }

    public final void L() {
        if (this.H != null && this.k0 != null) {
            xm8 xm8Var = this.Z8;
            if (xm8Var != null) {
                this.Z8 = null;
                xm8Var.b();
            }
            fha fhaVar = this.M7;
            if (fhaVar != null) {
                fhaVar.a();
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
                tg4.g(e, true);
            }
            au5 au5Var = this.l5;
            if (au5Var != null) {
                au5Var.a();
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

    public final boolean L0() {
        id1 e0 = e0();
        if (e0 != null) {
            if (e0.P.c() || e0.f.e) {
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
                nm.i3(this.g9, 150L);
            }
        }
    }

    public final void M() {
        if (this.E4.l() == null && !this.j7.isEmpty() && this.g2 != 1) {
            String str = this.E4.U;
            String str2 = this.z4;
            if (str2 == null || !str2.equals(str)) {
                this.y4 = (byte) 0;
                au5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new ua6(this, o, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean M0() {
        int i;
        if (this.k7 != null && (i = this.R4) >= 0) {
            ArrayList arrayList = this.h7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.R4);
                yt5 yt5Var = (yt5) this.c7.get(this.R4);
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
                } else if (yt5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = yt5Var.f;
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
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.j8)), this.i8);
        edit.commit();
        T2();
        Q2();
    }

    public final boolean N0(kl8 kl8Var) {
        if (kl8Var != null) {
            Object g = kl8Var.g();
            if (g instanceof xa7) {
                xa7 xa7Var = (xa7) g;
                if (xa7Var.k != null) {
                    if (gj7.w1(this.X).I2(xa7.E0(xa7Var.k)) || xa7Var.k.noforwards || xa7Var.I2()) {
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
        z86 z86Var = this.v7;
        if (z86Var != null) {
            z86Var.a();
            this.v7 = null;
        }
        z86 z86Var2 = this.f2;
        if (z86Var2 != null) {
            z86Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                b1();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.r53 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, r53):void");
    }

    public final void O2() {
        zbf zbfVar;
        zbf zbfVar2;
        int i;
        int i2;
        String str;
        zbf zbfVar3;
        zbf Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        xa7 xa7Var;
        ccf ccfVar;
        zbf zbfVar4;
        int i3;
        zbf zbfVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            M2();
        }
        ccf ccfVar2 = this.J2;
        String str12 = "";
        if (ccfVar2 != null && ccfVar2.Y() > 1) {
            this.x0.setRightIcon(2131232074);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            ccf ccfVar3 = this.J2;
            int T = ccfVar3.T();
            if (T >= 0 && T < ccfVar3.Y()) {
                zbfVar = ccfVar3.Z(T);
            } else {
                zbfVar = null;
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
                textView.setText(ki6.M0(2131746017, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(16.0f), nm.M(9.0f), nm.M(16.0f), nm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, nqh.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131746019, null));
                        if (i5 == this.J2.l0 && zbfVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (fna.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(zbfVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(zbfVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(zbfVar.b())).append((CharSequence) "p");
                            }
                            zbfVar4 = zbfVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(aje.q1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            zbfVar5 = zbfVar4;
                        } else {
                            zbfVar4 = zbfVar;
                            i3 = T2;
                            zbfVar5 = null;
                        }
                    } else {
                        zbfVar4 = zbfVar;
                        i3 = T2;
                        zbf Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746016, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746026, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746028, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746031, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746021, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746022, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746023, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746024, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) ki6.M0(2131746029, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (fna.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(aje.q1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        zbfVar5 = Z2;
                    }
                    a8 c = r7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.y7);
                    if (fna.N0 && zbfVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = zbfVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            bcf bcfVar = (bcf) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(bcfVar.m)) {
                                sb.append(bcfVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(nm.j0(bcfVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(nm.j0((long) bcfVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (bcfVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (bcfVar.b()) {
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
                                    photoViewer.w(i10);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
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
                    zbfVar = zbfVar4;
                    i4 = -1;
                }
                zbfVar2 = zbfVar;
                i = T2;
                j8 j8Var = new j8(aje.B8, this.z2, this.I);
                j8Var.setTag(2131296439, 1);
                j8Var.setColor(-15198184);
                this.B0.addView(j8Var, nqh.o(-1, 8));
            } else {
                zbfVar2 = zbfVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.J2.Y()) {
                    int i11 = i10 + 1;
                    a8 a8Var = (a8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) ki6.M0(2131746019, null));
                        if (i10 == this.J2.l0 && zbfVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (fna.N0) {
                                zbfVar3 = zbfVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(zbfVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(zbfVar3.c));
                            } else {
                                zbfVar3 = zbfVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(zbfVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.q1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = zbfVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            zbfVar3 = zbfVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        zbfVar3 = zbfVar2;
                        Z = this.J2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746016, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746026, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746028, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746031, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746021, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746022, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746023, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746024, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746029, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (fna.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(aje.q1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    a8Var.setText(spannableStringBuilder2);
                    a8Var.setVisibility(0);
                    if (fna.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            bcf bcfVar2 = (bcf) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(bcfVar2.m)) {
                                sb3.append(bcfVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(nm.j0(bcfVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(nm.j0((long) bcfVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (bcfVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (bcfVar2.b()) {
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
                        a8Var.setSubtext(sb3.toString());
                    } else {
                        arrayList = arrayList2;
                        str3 = str;
                        str4 = str19;
                        a8Var.setSubtext("");
                    }
                    if (i10 == this.J2.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a8Var.setChecked(z);
                    a8Var.setOnClickListener(new View.OnClickListener(this) {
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
                                    photoViewer.w(i102);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    photoViewer.w(i102);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    zbfVar2 = zbfVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            zbf zbfVar6 = zbfVar2;
            if (zbfVar6 != null) {
                if (zbfVar6.b() >= 2000) {
                    str12 = ki6.M0(2131746025, null);
                } else if (zbfVar6.b() >= 1000) {
                    str12 = ki6.M0(2131746030, null);
                } else if (zbfVar6.b() >= 700) {
                    str12 = ki6.M0(2131746020, null);
                } else {
                    str12 = zbfVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            jk8 jk8Var = this.v3;
            if (jk8Var != null && (xa7Var = this.V4) != null && (ccfVar = this.J2) != null) {
                jk8Var.c(xa7Var, ccfVar);
            }
            if (this.x7 != i) {
                try {
                    sp.b(0);
                    if (fj2.M().R()) {
                        fj2.M().j0(l0());
                    }
                    ccf ccfVar4 = this.J2;
                    if (ccfVar4 != null) {
                        sp.z(ccfVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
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

    public final void P(android.graphics.Canvas r50, defpackage.xn0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P(android.graphics.Canvas, xn0, int, int, boolean, boolean, boolean):void");
    }

    public final void P1(int i, l68 l68Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (l68Var != null) {
            l68Var.a();
            l68Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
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
                l68Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l68Var.b(arrayList, z, false, z2);
                if (str != null) {
                    l68Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(l68Var.a);
                    l68Var.d = bitmapDrawable;
                    l68Var.setBackground(bitmapDrawable);
                    return;
                }
                l68Var.a = null;
                l68Var.d = null;
                l68Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        long j;
        int G;
        xa7 xa7Var;
        nl8 nl8Var = this.d;
        if (nl8Var != null) {
            int G2 = nl8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.W0 != null) {
                nl8 nl8Var2 = this.d;
                long j2 = 0;
                if (nl8Var2 != null) {
                    j = nl8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (xa7Var = this.V4) != null) {
                    j = xa7.E0(xa7Var.k);
                }
                ll3 ll3Var = this.W0;
                nl8 nl8Var3 = this.d;
                if (nl8Var3 == null || !nl8Var3.p() || this.d.v()) {
                    j2 = gj7.w1(this.X).Q1(j);
                }
                nl8 nl8Var4 = this.d;
                if (nl8Var4 == null) {
                    G = 1;
                } else {
                    G = nl8Var4.G();
                }
                ll3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void Q(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, float, float):void");
    }

    public final void Q1(boolean r50, boolean r51, boolean r52, int r53) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q1(boolean, boolean, boolean, int):void");
    }

    public final void Q2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q2():void");
    }

    public final void R(Canvas canvas) {
        boolean z;
        float e;
        int i;
        if (this.U4) {
            if (!fna.X) {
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
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (nm.m * 1.5f));
            int height = this.T0.getHeight() + nm.n;
            if (this.Y1.getVisibility() == 0) {
                i = nm.M(20.0f) + (this.Y1.getEditTextHeightClosedKeyboard() / 2);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, this.i0.getWidth(), this.i0.getHeight() + nm.n, (int) (e * (this.P0.getAlpha() - 127) * 2.007874f), 31);
            this.Q7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.Q7.addRect(0.0f, 0.0f, this.i0.getWidth(), f, direction);
            this.Q7.addRect(0.0f, (this.i0.getHeight() + nm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + nm.n, direction);
            canvas.clipPath(this.Q7);
            canvas.drawColor(-16777216);
            P(canvas, this.g0, 0, 0, true, true, false);
            canvas.save();
            this.V7.reset();
            this.V7.postScale(1.0f, f / 16.0f);
            this.T7.setLocalMatrix(this.V7);
            this.R7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.i0.getWidth(), f, this.R7);
            this.W7.reset();
            this.W7.postScale(1.0f, i2 / 16.0f);
            this.W7.postTranslate(0.0f, (this.i0.getHeight() - i2) + nm.n);
            this.U7.setLocalMatrix(this.W7);
            this.S7.setAlpha(187);
            canvas.drawRect(0.0f, (this.i0.getHeight() + nm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + nm.n, this.S7);
            canvas.restore();
            canvas.restore();
        }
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new fi8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new dy6(this, z, view, (byte) 13)).start();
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
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            long max = Math.max(0L, ccfVar.S());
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
            xk8 xk8Var = this.j0;
            if (xk8Var != null && xk8Var.y) {
                long max3 = Math.max(0, xk8Var.getCurrentPosition());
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

    public final void S(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.S(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void S1(View view, boolean z, boolean z2) {
        R1(1.0f, view, z, z2);
    }

    public final void S2() {
        int i;
        lcf lcfVar = this.t3;
        if (lcfVar.f) {
            i = lcfVar.d;
        } else {
            i = lcfVar.b;
        }
        int M = (nm.M(2.0f) + ((lcf.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = nm.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - nm.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        jk8 jk8Var = this.v3;
        if (M < M2) {
            jk8Var.setPivotX(Utilities.i((jk8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            jk8Var.setPivotX(Utilities.i((jk8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            jk8Var.setPivotX(jk8Var.getMeasuredWidth() / 2.0f);
        }
        this.v3.setTranslationX(M);
    }

    public final void T1(boolean z, boolean z2) {
        if (this.v0.getVisibility() != 0) {
            this.A0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.x1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.x1 - 1.0f) == 0.001f ? 0 : -1));
            yi2 yi2Var = this.A0;
            if (i < 0) {
                yi2Var.f.t("", z, true);
            } else {
                yi2Var.f.t(axa.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        oje ojeVar = this.M0;
        float f = this.x1;
        a8[] a8VarArr = (a8[]) ojeVar.b;
        for (int i2 = 0; i2 < a8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                a8VarArr[i2].d(-9718023, -9718023);
            } else {
                a8VarArr[i2].d(-328966, -328966);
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
                Size h = h();
                this.o8 = h.getWidth();
                this.p8 = h.getHeight();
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

    public final void U(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.d dVar) {
        float f;
        this.E7 = document;
        this.D7 = document2;
        this.F7 = z;
        this.G7 = false;
        this.H7 = dVar;
        this.d6 = 0.0f;
        this.h6 = 0.0f;
        if (this.r5 != null) {
            cl8 cl8Var = this.A5;
            if (cl8Var != null) {
                cl8Var.m(false, false);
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
                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(i).o0(documentAttribute.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                qrc qrcVar = o0.packs.get(i3);
                                if (qrcVar.documents.contains(Long.valueOf(document3.id)) && nz3.g(qrcVar.emoticon) != null) {
                                    arrayList4.add(qrcVar.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && nz3.g(documentAttribute.alt) != null) {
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
        cl8 cl8Var2 = this.v5;
        if (cl8Var2 != null) {
            cl8Var2.setCutOutState(false);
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

    public final boolean U0() {
        if (this.L4 && V0() && this.g2 != 1) {
            return true;
        }
        return false;
    }

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, wie wieVar) {
        boolean z;
        z86 z86Var = this.v7;
        if (z86Var != null) {
            z86Var.a();
            this.v7 = null;
        }
        this.v7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        aje.H(parentActivity, false);
        this.z2 = wieVar;
        this.o4 = eVar;
        int i = b6f.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        yj8 yj8Var = this.Y1;
        if (yj8Var != null) {
            yj8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        zj8 zj8Var = this.Z1;
        if (zj8Var != null) {
            zj8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        mbb mbbVar = this.r5;
        if (mbbVar != null) {
            mbbVar.setCurrentAccount(this.X);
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
            w wVar = new w(this, parentActivity);
            this.k0 = wVar;
            wVar.setBackground(this.P0);
            this.k0.setFocusable(false);
            ClippingImageView clippingImageView = new ClippingImageView(parentActivity);
            this.l0 = clippingImageView;
            clippingImageView.R = this.m4;
            clippingImageView.O = false;
            clippingImageView.Q = false;
            this.k0.addView(clippingImageView, nqh.c(40.0f, 40));
            jl8 jl8Var = new jl8(this, parentActivity, parentActivity);
            this.i0 = jl8Var;
            jl8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.e4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.i0);
            }
            this.i0.setClipChildren(true);
            this.i0.setClipToPadding(true);
            this.k0.setClipChildren(false);
            this.k0.setClipToPadding(false);
            tn0 tn0Var = new tn0(this.i0);
            this.f0 = tn0Var;
            tn0Var.a = true;
            this.b0 = new fj8(this);
            this.e0 = new wg9();
            this.d0 = new wg9();
            fj8 fj8Var = this.b0;
            kn0 kn0Var = new kn0(fj8Var, fj8Var, fj8Var);
            this.c0 = kn0Var;
            kn0Var.e(new wff(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new xn0(this.f0, this.i0);
            this.k0.addView(this.i0, nqh.e(-1, -1, 51));
            jl8 jl8Var2 = this.i0;
            oi8 oi8Var = new oi8(this);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(jl8Var2, oi8Var);
            this.i0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.h0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            nm.m(layoutParams);
            this.h0.flags = -2147286784;
            l68 l68Var = new l68(this.H);
            this.A4 = l68Var;
            l68Var.setVideoPosition(new oi8(this));
            this.i0.addView(this.A4, nqh.c(-2.0f, -2));
            l68 l68Var2 = new l68(this.H);
            this.B4 = l68Var2;
            this.i0.addView(l68Var2, nqh.c(-2.0f, -2));
            l68 l68Var3 = new l68(this.H);
            this.C4 = l68Var3;
            this.i0.addView(l68Var3, nqh.c(-2.0f, -2));
            y30 y30Var = new y30((byte) 3, parentActivity, this);
            this.J = y30Var;
            y30Var.setOverlayTitleAnimation(true);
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
            ml8 ml8Var = new ml8(parentActivity);
            this.Q = ml8Var;
            this.J.addView(ml8Var, nqh.e(-1, -1, 119));
            this.i0.addView(this.J, nqh.c(-2.0f, -1));
            ll8 ll8Var = new ll8(parentActivity);
            this.R = ll8Var;
            this.i0.addView(ll8Var, nqh.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new pj8(this, wieVar));
            r6 y = this.J.y();
            this.E0 = y;
            y.setOnLayoutListener(new hi8(this, (byte) 19));
            r7 a = this.E0.a(26, 2131231798);
            this.I0 = a;
            a.setContentDescription(ki6.L0(2131751521));
            cxh.a(this.I0);
            S1(this.I0, false, false);
            r7 a2 = this.E0.a(11, 2131232232);
            this.H0 = a2;
            a2.setContentDescription(ki6.L0(2131748318));
            r7 a3 = this.E0.a(18, 2131232195);
            this.G0 = a3;
            a3.setContentDescription(ki6.L0(2131754805));
            r7 a4 = this.E0.a(4, 2131232196);
            this.F0 = a4;
            a4.setContentDescription(ki6.L0(2131750505));
            r6 r6Var = this.E0;
            yi2 yi2Var = new yi2(this.I, 2131232837, new x73());
            this.A0 = yi2Var;
            r7 c = r6Var.c(1, yi2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(nm.M(3.0f));
            v7 v7Var = new v7(this.I, wieVar);
            this.v0 = v7Var;
            v7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(nm.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(ki6.L0(2131743033));
            this.v0.setOnValueChange(new pi8(this, (byte) 1));
            this.t0.getPopupLayout().a(this.v0, nqh.o(-1, 44));
            j8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            oje ojeVar = new oje(this.I, new oi8(this));
            this.M0 = ojeVar;
            popupLayout.addView(ojeVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            a8 e = this.t0.e(22, 2131231926, ki6.L0(2131743034));
            this.w0 = e;
            e.setSelectorColor(268435455);
            q30 q30Var = new q30(this, this.I, (byte) 1);
            this.K0 = q30Var;
            try {
                q30Var.setRouteSelector(ye1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                tg4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                a8 e3 = this.t0.e(24, 2131231925, ki6.L0(2131743038));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, nqh.c(-1.0f, -1));
            }
            this.t0.I(-115203550);
            this.t0.setOnMenuDismiss(new ni8(this, (byte) 9));
            r7 a6 = this.E0.a(0, 2131231762);
            this.s0 = a6;
            a6.setContentDescription(ki6.L0(2131754834));
            this.s0.setOnClickListener(new wi8(this, (byte) 4));
            this.s0.setOnMenuDismiss(new ni8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new xi2(this.I, this.s0.getPopupLayout().getSwipeBack(), new oi8(this));
            a8 i2 = this.s0.i(2131232182, null, ki6.L0(2131745491), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new wi8(this, (byte) 5));
            j8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            this.s0.e(10, 2131232280, ki6.L0(2131747361)).d(-328966, -328966);
            a8 e4 = this.s0.e(6, 2131231927, ki6.L0(2131746786));
            e4.d(-328966, -328966);
            this.z0 = e4;
            pf6 pf6Var = new pf6(false);
            this.t7 = pf6Var;
            a8 f = this.s0.f(pf6Var, ki6.L0(2131743037), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232375);
            this.s7.setSubtext(ki6.L0(2131743036));
            this.s7.getRightIcon().setBackground(aje.c0(536870911, 1));
            int i3 = (ki6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z2 = ki6.a0;
            rightIcon.setLayoutParams(nqh.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z3 = ki6.a0;
            FrameLayout.LayoutParams d = nqh.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = ki6.a0 ? nm.M(60.0f) : 0;
                    layoutParams2.rightMargin = ki6.a0 ? 0 : nm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.s7.getRightIcon().setContentDescription(ki6.L0(2131744736));
            this.s7.getRightIcon().setOnClickListener(new wi8(this, (byte) 7));
            this.s0.u(126);
            a8 e5 = this.s0.e(3, 2131232234, ki6.L0(2131744903));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232185, ki6.L0(2131745492)).d(-328966, -328966);
            this.s0.e(5, 2131232239, ki6.L0(2131744898)).d(-328966, -328966);
            this.s0.e(25, 2131232397, ki6.L0(2131751627)).d(-328966, -328966);
            this.s0.e(21, 2131231889, ki6.L0(2131745825)).d(-328966, -328966);
            this.s0.e(127, 2131232131, ki6.L0(2131746826)).d(-328966, -328966);
            this.s0.e(23, 2131232348, ki6.L0(2131745774)).d(-328966, -328966);
            this.s0.e(9, 2131232380, ki6.L0(2131745015)).d(-328966, -328966);
            this.s0.e(13, 2131232397, ki6.L0(2131744884)).d(-328966, -328966);
            this.s0.e(14, 2131232281, ki6.L0(2131745098)).d(-328966, -328966);
            this.s0.e(19, 2131232423, ki6.L0(2131743405)).d(-328966, -328966);
            this.s0.e(20, 2131232423, ki6.L0(2131748946)).d(-328966, -328966);
            this.s0.e(7, 2131232123, ki6.L0(2131751521)).d(-328966, -328966);
            this.s0.e(8, 2131232102, ki6.L0(2131744292)).d(-328966, -328966);
            this.s0.I(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            T1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new qj8(this));
            a6 a6Var = new a6(this.I, (byte) 28);
            this.m0 = a6Var;
            a6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, nqh.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, nqh.a(-1.0f, this.o0 / nm.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            kk5 kk5Var = new kk5(this.I, nm.M(10.0f));
            this.p1 = kk5Var;
            this.i0.addView(kk5Var, nqh.e(-1, 68, 83));
            this.p1.setDelegate(new sj8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232233);
                this.B3[i6].setContentDescription(ki6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(aje.d0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], nqh.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new wi8(this, (byte) 8));
            }
            this.U = new tj8(null, new x73(), (byte) 0);
            gl8 gl8Var = new gl8(this.i0.getContext());
            this.U1 = gl8Var;
            gl8Var.setFactory(new un3(this, (byte) 3));
            this.U1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new uj8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            rj1 rj1Var = new rj1(this, this.I, wieVar);
            this.b1 = rj1Var;
            rj1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(nm.M(54.0f));
            this.b1.setBackgroundResource(2131231012);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, nqh.e(64, 64, 17));
            H();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, wieVar);
            this.a8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.a8.setBackgroundResource(2131231012);
            this.a8.setVisibility(4);
            this.i0.addView(this.a8, nqh.e(54, 54, 17));
            fc2 fc2Var = new fc2(this.H, (byte) 5);
            this.Z7 = fc2Var;
            fc2Var.setBackgroundColor(2130706432);
            this.Z7.b();
            this.Z7.setTranslationY(nm.M(120.0f));
            ((TextView) this.Z7.b).setText(ki6.M0(2131751277, "Done").toUpperCase());
            int i10 = aje.ig;
            cke.X((TextView) this.Z7.b, i10, wieVar);
            this.i0.addView(this.Z7, nqh.e(-1, 48, 83));
            ((TextView) this.Z7.d).setOnClickListener(new ii8(this, (byte) 2));
            ((TextView) this.Z7.b).setOnClickListener(new ii8(this, (byte) 3));
            jaf jafVar = new jaf(false);
            this.D1 = jafVar;
            jafVar.n = new f98(this, (byte) 5);
            jl8 jl8Var3 = this.i0;
            Objects.requireNonNull(jl8Var3);
            this.E1 = new j7a(new hh8(jl8Var3, (byte) 3), false);
            pl8 pl8Var = new pl8(this.H, this);
            this.Y7 = pl8Var;
            pl8Var.setTranslationY(nm.M(120.0f));
            this.Y7.setVisibility(4);
            this.Y7.setBackgroundColor(2130706432);
            this.i0.addView(this.Y7, nqh.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            fq0 fq0Var = new fq0(this, this.I);
            this.T0 = fq0Var;
            this.i0.addView(fq0Var, nqh.e(-1, -2, 83));
            TextView textView = new TextView(this.i0.getContext());
            this.p0 = textView;
            textView.setTextSize(1, 15.0f);
            this.p0.setTypeface(nm.o());
            this.p0.setSingleLine(true);
            this.p0.setMaxLines(1);
            TextView textView2 = this.p0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.p0.setTextColor(-1);
            this.p0.setGravity(3);
            this.T0.addView(this.p0, nqh.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, nqh.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i11 = aje.xi;
            cke.R(textView4, sie.e(z0(i11), 6.0f), cke.M(i11), cke.e(i11), wieVar);
            TextView textView5 = this.r0;
            int i12 = aje.Bi;
            cke.X(textView5, i12, wieVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(ki6.M0(2131745097, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(nm.o());
            this.r0.setOnClickListener(new ii8(this, (byte) 7));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, nqh.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            vj8 vj8Var = new vj8(this.H, this);
            this.c8 = vj8Var;
            vj8Var.setTimeHintContainer(this.i0);
            this.c8.setDelegate(new l01(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.b8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.b8.addView(this.c8, nqh.e(-1, 54, 83));
            n2(false, false);
            this.i0.addView(this.b8, nqh.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            r7 r7Var = this.I0;
            if (r7Var != null) {
                in0 a8 = this.c0.a(r7Var);
                a8.q(ksg.i(wieVar));
                a8.s(nm.M(20.0f));
                a8.r(nm.M(7.0f));
                r7Var.setBackground(vm0.e(a8, nm.M(54.0f), nm.M(54.0f)));
            }
            ?? zw3Var = new zw3(this.H, ki6.L0(2131751131));
            this.k1 = zw3Var;
            in0 a9 = this.c0.a(zw3Var);
            a9.q(ksg.i(wieVar));
            zw3Var.setBlurredBackgroundDrawable(a9);
            cxh.a(this.k1);
            this.k1.setOnClickListener(new ii8(this, (byte) 8));
            this.i0.addView(this.k1, nqh.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            ul8 ul8Var = new ul8(this.H, wieVar, this.f0);
            this.s5 = ul8Var;
            zw3 zw3Var2 = ul8Var.c;
            in0 a10 = this.c0.a(zw3Var2);
            a10.q(ksg.i(wieVar));
            zw3Var2.setBlurredBackgroundDrawable(a10);
            cxh.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new hi8(this, (byte) 13));
            this.i0.addView(this.s5, nqh.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new ii8(this, (byte) 10));
            this.s5.setOnGalleryImage(new ni8(this, (byte) 4));
            c7 c7Var = new c7((byte) 4, this.H, this);
            this.i1 = c7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            c7Var.setScaleType(scaleType);
            c7 c7Var2 = this.i1;
            lq7 lq7Var = new lq7(this.H);
            this.h1 = lq7Var;
            c7Var2.setImageDrawable(lq7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            c7 c7Var3 = this.i1;
            in0 a11 = this.c0.a(c7Var3);
            a11.q(ksg.i(null));
            a11.r(nm.M(4.0f));
            a11.s(nm.M(16.0f));
            c7Var3.setBackground(a11);
            cxh.a(this.i1);
            this.i0.addView(this.i1, nqh.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new ii8(this, (byte) 11));
            og6 og6Var = new og6(this.i0.getContext());
            this.j1 = og6Var;
            og6Var.setOnClickListener(new ii8(this, (byte) 12));
            this.i0.addView(this.j1, nqh.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            w wVar2 = this.k0;
            jl8 jl8Var4 = this.i0;
            yj8 yj8Var2 = new yj8(this, context, wVar2, jl8Var4, jl8Var4, wieVar, this.f0, new hi8(this, (byte) 18));
            this.Y1 = yj8Var2;
            yj8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new ni8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new ni8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new ii8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.I;
            w wVar3 = this.k0;
            jl8 jl8Var5 = this.i0;
            zj8 zj8Var2 = new zj8(this, contextThemeWrapper, wVar3, jl8Var5, jl8Var5, wieVar, this.f0, new hi8(this, (byte) 18));
            this.Z1 = zj8Var2;
            zj8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new ni8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new ni8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new ii8(this, (byte) 14));
            ak8 ak8Var = new ak8(this, this.I);
            this.u5 = ak8Var;
            ak8Var.setVisibility(8);
            this.i0.addView(this.u5, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            mbb mbbVar2 = new mbb(this.I, wieVar);
            this.r5 = mbbVar2;
            mbbVar2.setCurrentAccount(this.X);
            jl8 jl8Var6 = this.i0;
            jl8Var6.addView(this.r5, jl8Var6.indexOfChild(this.J) - 1, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            cl8 cl8Var = new cl8(this);
            this.v5 = cl8Var;
            cl8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new ii8(this, (byte) 15));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, nqh.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            cl8 cl8Var2 = new cl8(this);
            this.x5 = cl8Var2;
            cl8Var2.v0 = true;
            cl8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new ii8(this, (byte) 16));
            this.w5.addView(this.x5, nqh.o(-2, 36));
            this.w5.addView(new Space(this.H), nqh.o(12, -1));
            cl8 cl8Var3 = new cl8(this);
            this.y5 = cl8Var3;
            cl8Var3.v0 = true;
            cl8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new ii8(this, (byte) 17));
            this.w5.addView(this.y5, nqh.o(-2, 36));
            this.i0.addView(this.w5, nqh.e(-2, 36, 17));
            cl8 cl8Var4 = new cl8(this);
            this.z5 = cl8Var4;
            cl8Var4.setUndoState(false);
            this.z5.setRad(18);
            cl8 cl8Var5 = this.z5;
            cl8Var5.v0 = true;
            cl8Var5.setOnClickListener(new ii8(this, (byte) 18));
            this.i0.addView(this.z5, nqh.e(-2, 36, 17));
            cl8 cl8Var6 = new cl8(this);
            this.A5 = cl8Var6;
            cl8Var6.setOutlineState(false);
            this.A5.setRad(18);
            cl8 cl8Var7 = this.A5;
            cl8Var7.v0 = true;
            cl8Var7.setOnClickListener(new ii8(this, (byte) 19));
            this.i0.addView(this.A5, nqh.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            sx5 sx5Var = new sx5((byte) 14, this.H, this);
            this.b2 = sx5Var;
            sx5Var.addView(this.Y1, nqh.e(-1, -1, 83));
            this.i0.addView(this.b2, nqh.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, nqh.e(-1, -1, 51));
            this.i0.addView(this.c2, nqh.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, nqh.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, nqh.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.d8 = textView6;
            textView6.setSingleLine(true);
            this.d8.setVisibility(8);
            this.d8.setText(ki6.M0(2131752056, "ChooseCover"));
            this.d8.setGravity(1);
            this.d8.setTextSize(1, 14.0f);
            this.d8.setTextColor(-7566196);
            this.i0.addView(this.d8, nqh.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            ll3 ll3Var = new ll3(this, this.H, wieVar);
            this.W0 = ll3Var;
            int M = nm.M(52.0f);
            int M2 = nm.M(38.0f);
            ll3Var.O = M;
            ll3Var.P = M2;
            ll3 ll3Var2 = this.W0;
            ll3Var2.w0 = true;
            in0 a12 = this.c0.a(ll3Var2);
            a12.q(ksg.i(wieVar));
            ll3Var2.setBlurredBackgroundDrawable(a12);
            this.i0.addView(this.W0, nqh.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(ki6.M0(2131745196, "Send"));
            cxh.a(this.W0);
            this.W0.setOnClickListener(new ii8(this, (byte) 20));
            this.W0.setOnLongClickListener(new ku(this, (byte) 11));
            sf5 sf5Var = new sf5(this.H);
            this.X0 = sf5Var;
            LinearLayout linearLayout3 = sf5Var.b;
            in0 a13 = this.c0.a(linearLayout3);
            a13.q(ksg.i(wieVar));
            a13.s(nm.M(18.0f));
            a13.r(nm.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.X0.c;
            in0 a14 = this.c0.a(linearLayout4);
            a14.q(ksg.i(wieVar));
            a14.s(nm.M(18.0f));
            a14.r(nm.M(7.0f));
            linearLayout4.setBackground(a14);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new ii8(this, (byte) 21));
            this.X0.c.setOnClickListener(new ii8(this, (byte) 22));
            this.i0.addView(this.X0, nqh.e(-1, 56, 80));
            oje ojeVar2 = new oje((byte) 10, this.H, this);
            this.L0 = ojeVar2;
            ojeVar2.setOrientation(0);
            this.L0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
            oje ojeVar3 = this.L0;
            in0 a15 = this.c0.a(ojeVar3);
            a15.q(ksg.i(wieVar));
            a15.r(nm.M(2.0f));
            a15.s(nm.M(22.0f));
            ojeVar3.setBackground(a15);
            this.T0.addView(this.L0, nqh.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231742);
            ImageView imageView2 = this.d1;
            int M3 = nm.M(4.0f);
            int M4 = nm.M(6.0f);
            imageView2.setBackground(aje.U(nm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, nqh.o(48, 48));
            this.d1.setOnClickListener(new ii8(this, (byte) 23));
            this.d1.setContentDescription(ki6.M0(2131751621, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232297);
            ImageView imageView4 = this.f1;
            int M5 = nm.M(4.0f);
            int M6 = nm.M(6.0f);
            imageView4.setBackground(aje.U(nm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, nqh.o(48, 48));
            this.f1.setOnClickListener(new ii8(this, (byte) 24));
            this.f1.setContentDescription(ki6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231755);
            ImageView imageView6 = this.e1;
            int M7 = nm.M(4.0f);
            int M8 = nm.M(6.0f);
            imageView6.setBackground(aje.U(nm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, nqh.o(48, 48));
            this.e1.setOnClickListener(new ii8(this, (byte) 25));
            this.e1.setContentDescription(ki6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231752);
            ImageView imageView8 = this.c1;
            int M9 = nm.M(4.0f);
            int M10 = nm.M(6.0f);
            imageView8.setBackground(aje.U(nm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, nqh.o(48, 48));
            this.c1.setOnClickListener(new ii8(this, (byte) 26));
            this.c1.setContentDescription(ki6.M0(2131754805, "AccDescrPhotoEditor"));
            x9f x9fVar = new x9f(this.H);
            this.n1 = x9fVar;
            x9fVar.setTag(1);
            x9f x9fVar2 = this.n1;
            int M11 = nm.M(4.0f);
            int M12 = nm.M(6.0f);
            x9fVar2.setBackground(aje.U(nm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.i8 = F1();
            this.n1.a(Math.min(this.o8, this.p8), this.u8 && this.j8 > 1, this.r);
            this.n1.setContentDescription(ki6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, nqh.o(48, 48));
            this.n1.setOnClickListener(new vy5(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231769);
            ImageView imageView10 = this.g1;
            int M13 = nm.M(4.0f);
            int M14 = nm.M(6.0f);
            imageView10.setBackground(aje.U(nm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, nqh.o(48, 48));
            this.g1.setOnClickListener(new ii8(this, (byte) 27));
            this.g1.setContentDescription(ki6.M0(2131754806, "AccDescrPhotoAdjust"));
            fc2 fc2Var2 = new fc2(this.I, (byte) 5);
            this.Y0 = fc2Var2;
            fc2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, nqh.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new ii8(this, (byte) 28));
            ((TextView) this.Y0.b).setOnClickListener(new ii8(this, (byte) 29));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(aje.c0(-12763843, 0));
            this.Z0.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
            this.Z0.setText(ki6.L0(2131751619).toUpperCase());
            this.Z0.setTypeface(nm.o());
            this.Y0.addView(this.Z0, nqh.e(-2, -1, 49));
            this.Z0.setOnClickListener(new wi8(this, (byte) 0));
            j05 j05Var = new j05(this.i0.getContext(), this);
            this.t6 = j05Var;
            j05Var.v = false;
            this.u6 = true;
            j05Var.h = this;
            oi8 oi8Var2 = new oi8(this);
            this.E4.n0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = oi8Var2;
            this.D4.n0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = oi8Var2;
            this.F4.n0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = oi8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232723);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(nm.M(1.0f));
            this.R0.c(z0(i10), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, nqh.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += nm.m;
            }
            this.R0.setOnClickListener(new wi8(this, (byte) 1));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, nqh.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += nm.m;
            }
            this.S0.setOnClickListener(new wi8(this, (byte) 2));
            sl8 sl8Var = new sl8(this.H);
            this.s1 = sl8Var;
            sl8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new lt((byte) 11, 0, true));
            sl8 sl8Var2 = this.s1;
            m82 m82Var = new m82(this, this.H, (byte) 17);
            this.t1 = m82Var;
            sl8Var2.setAdapter(m82Var);
            this.i0.addView(this.s1, nqh.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new dl4(this, (byte) 21));
            UndoView undoView = new UndoView(this.I, null, false, wieVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(nm.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (nm.E1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(ki6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new wi8(this, (byte) 3));
                this.i0.addView(this.W3, nqh.e(64, 64, 17));
            }
            cke.R(this.r0, sie.e(z0(i11), 6.0f), cke.M(i11), cke.e(i11), wieVar);
            cke.X(this.r0, i12, wieVar);
            tj8 tj8Var = this.U;
            tj8Var.j0 = true;
            tj8Var.h0 = false;
            nhe m = tj8Var.m(this.k0.getContext());
            nm.F2(m);
            this.i0.addView(m);
            this.U.Q(this.i0);
            this.U.P();
            this.a.a(false, false);
            return;
        }
        H2();
    }

    public final boolean U2() {
        mu5 mu5Var = this.s2;
        if (mu5Var != null && mu5Var.d && !mu5Var.e) {
            return true;
        }
        return false;
    }

    public final void V() {
        xm8 xm8Var = this.Z8;
        if (xm8Var != null && xm8Var.f()) {
            return;
        }
        this.Z8 = we3.b().h(this.h9);
    }

    public final boolean V0() {
        if (this.g2 != 11) {
            int i = this.R4;
            if (i >= 0 && i < this.j7.size()) {
                nl8 nl8Var = this.d;
                if (nl8Var != null && !nl8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof uu6) {
                    return ((uu6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void V1(v22 v22Var) {
        this.e2 = v22Var;
        z86 z86Var = this.f2;
        if (z86Var != null) {
            z86Var.a();
            this.f2 = null;
        }
        if (v22Var != null) {
            q8f q8fVar = v22Var.V;
            q8f q8fVar2 = q8fVar;
            if (q8fVar == null) {
                Window window = v22Var.getWindow();
                ?? obj = new Object();
                obj.c = new fqf(new WeakReference(window), (byte) 7);
                v22Var.V = obj;
                q8fVar2 = obj;
            }
            this.f2 = new z86(q8fVar2);
        }
    }

    @Override
    public final void W() {
        F0();
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        yv1 yv1Var;
        tub tubVar;
        nl8 nl8Var = this.d;
        if (nl8Var != null) {
            if (nl8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (yv1Var = this.n4) != null && (tubVar = yv1Var.e) != null && !pe2.N(tubVar) && tubVar.slowmode_enabled) {
                    qk.K(this.H, ki6.M0(2131744837, "Slowmode"), ki6.M0(2131744830, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, m0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                m82 m82Var = this.t1;
                if (w) {
                    m82Var.i(D);
                    this.s1.E0(D);
                } else {
                    m82Var.s(D);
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
            tg4.g(e, true);
        }
        this.k0.setFocusable(true);
        this.i0.setFocusable(true);
    }

    public final void X1() {
        float p = this.E4.p();
        float n = this.E4.n();
        if (p != 0.0f && n != 0.0f) {
            float j0 = j0(this.w4);
            float h0 = h0();
            float min = Math.min(h0 / n, j0 / p);
            float max = Math.max(j0 / ((int) (p * min)), h0 / ((int) (n * min)));
            this.c6 = max;
            J2(max);
        }
    }

    public final void Y0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        int i;
        Bitmap.CompressFormat f0 = f0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                tg4.g(th, true);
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
        createBitmap.compress(f0, i, fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        ml8 ml8Var = this.Q;
        this.h4 = (String) charSequence;
        ml8Var.c(charSequence);
        u2(true, false);
    }

    public final int Z(int i) {
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return 0;
                }
            } else if (i != 5 && i != 4 && i != 3) {
                return nm.M(14.0f);
            } else {
                return 0;
            }
        }
        return nm.M(16.0f);
    }

    public final void Z0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(boolean):void");
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.o3 != z) {
            a6 a6Var = this.m0;
            if (z) {
                a6Var.setTag(1);
            } else {
                a6Var.setTag(null);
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
                ofFloat.addUpdateListener(new fi8(this, (byte) 0));
                ofFloat.addListener(new ok8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                tl8 tl8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                tl8Var.setVisibility(i);
                tl8 tl8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                tl8Var2.setAlpha(f);
            }
            if (this.o2 && this.m7 == null) {
                r7 r7Var = this.s0;
                if (z) {
                    r7Var.S(9);
                } else {
                    r7Var.u(9);
                }
            }
        }
    }

    public final void a1(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        kl8 kl8Var = this.m7;
        if (kl8Var != null) {
            if (kl8Var.a(i) || this.m7.e(i)) {
                boolean z = fna.a;
                if (crh.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (fna.v0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f));
        this.r6.setInterpolator(this.v6);
        this.r6.setDuration(250L);
        this.r6.addListener(new gk8(this, (byte) 7));
        this.r6.start();
    }

    public final int b0(int i) {
        int M;
        int i2 = 0;
        if (i >= 0) {
            if (i != 1 && (i != 0 || this.g2 != 1)) {
                if (i == 3 && this.P1 != null) {
                    int M2 = nm.M(8.0f);
                    if (!this.s) {
                        i2 = nm.m;
                    }
                    return this.P1.getAdditionalTop() + M2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    M = nm.M(14.0f);
                    if (!this.s) {
                        i2 = nm.m;
                    }
                }
            } else {
                M = nm.M(16.0f);
                if (!this.s) {
                    i2 = nm.m;
                }
            }
            return M + i2;
        }
        return 0;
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
            v22 v22Var = this.e2;
            if (v22Var != null) {
                uz uzVar = v22Var.b;
                uzVar.setScaleX(1.0f);
                uzVar.setScaleY(1.0f);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (W0() && this.d != null && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            CharSequence text = e0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.z7 && !TextUtils.equals(this.A7, text) && this.d.S(this.R4) != 0 && this.d.G() > 0) {
                this.z7 = false;
            }
            sy6 e0 = sy6.e0(this.X);
            yv1 yv1Var = this.n4;
            if (yv1Var != null && ((encryptedChat = yv1Var.h) == null || nm.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.A7 = charSequence;
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                uu6Var.a = charSequence;
                uu6Var.n = Z;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                yu6Var.I = charSequence;
                yu6Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                W1();
            }
            nl8 nl8Var = this.d;
            if (nl8Var != null) {
                nl8Var.f(text);
            }
        }
    }

    public final int c0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.c0(boolean):int");
    }

    public final void c1(ClickableSpan clickableSpan, TextView textView) {
        if (textView != null && (clickableSpan instanceof URLSpan)) {
            String url = ((URLSpan) clickableSpan).getURL();
            if (url.startsWith("video")) {
                if (this.J2 != null && this.V4 != null) {
                    int intValue = Utilities.A(url).intValue();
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
                    zm3 zm3Var = new zm3(null);
                    zm3Var.s2 = url;
                    ((LaunchActivity) this.H).v0(zm3Var, false, true);
                    A(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof j3f) || nm.I3(url))) {
                qk.n0(this.n4, url, true, true);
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
                ze zeVar = this.T1;
                if (zeVar != null) {
                    zeVar.dismiss();
                    this.T1 = null;
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                ze o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new ri8(this, (byte) 0));
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.r53 r31, defpackage.nu6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, r53, nu6):void");
    }

    public final ClippingImageView[] d0(ol8 ol8Var) {
        int i;
        if (!nm.S1() && ol8Var != null && ol8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            yoa yoaVar = ol8Var.m;
            clippingImageViewArr[1] = yoaVar;
            yoaVar.setAdditionalTranslationY(ol8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void d1(ol8 ol8Var) {
        if (this.y2) {
            x1(true);
        }
        xa7 xa7Var = this.V4;
        if (xa7Var != null && !xa7Var.P) {
            og4.I(this.X).g(this.V4.I0());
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
        sk8 sk8Var = this.X1;
        if (sk8Var != null) {
            sk8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        au5 au5Var = this.l5;
        if (au5Var != null) {
            au5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        z86 z86Var = this.f2;
        if (z86Var != null) {
            z86Var.a();
            this.f2 = null;
        }
        rn rnVar = this.n2;
        if (rnVar != null) {
            rnVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            uj8 uj8Var = this.a1[i];
            if (uj8Var != null) {
                uj8Var.d(-1, false, true);
            }
        }
        y1(0);
        vj8 vj8Var = this.c8;
        if (vj8Var != null) {
            vj8Var.a();
        }
        this.r1.d(0, false);
        this.E4.e0(null);
        this.H4.a();
        this.D4.e0(null);
        this.G4.a();
        this.F4.e0(null);
        this.I4.a();
        this.i0.post(new ki8(this, ol8Var, (byte) 0));
        nl8 nl8Var = this.d;
        if (nl8Var != null) {
            nl8Var.F();
        }
        kk5 kk5Var = this.p1;
        kk5Var.d.clear();
        kk5Var.e.clear();
        kk5Var.c.clear();
        nl8 nl8Var2 = this.d;
        if (nl8Var2 != null) {
            nl8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.y8 = 0.0f;
        this.z8 = 1.0f;
        if (ol8Var != null) {
            ol8Var.a.t0(true, true);
        }
        yv1 yv1Var = this.n4;
        if (yv1Var != null) {
            yv1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.Q4;
        if (bitmap != null) {
            bitmap.recycle();
            this.Q4 = null;
        }
    }

    public final boolean d2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if ((eVar instanceof yv1) && pe2.V(((yv1) eVar).e)) {
            n41 f = new u41(frameLayout, this.z2).f(gj7.w1(this.X).r4.x1.f(), new xi8(this, (byte) 3));
            f.w = new xi8(this, (byte) 4);
            this.w7 = f.j();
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

    public final id1 e0() {
        nl8 nl8Var = this.d;
        if (nl8Var != null && nl8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
    }

    public final void e1(defpackage.xa7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.yt5 r24, defpackage.yt5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.ol8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(xa7, org.telegram.tgnet.TLRPC$FileLocation, yt5, yt5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, ol8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
        xa7 xa7Var = this.V4;
        if (xa7Var != null && xa7.Y4(xa7Var.k) && og4.I(this.V4.K1).V(this.e5[0])) {
            zeVar.X = ki6.M0(2131746768, null);
        } else {
            zeVar.X = ki6.M0(2131746782, null);
        }
        c2(alertDialog$Builder);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    public final Bitmap.CompressFormat f0() {
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void f1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.H != null && this.o2) {
            try {
                xa7 xa7Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (xa7Var != null) {
                    boolean Y4 = xa7.Y4(xa7Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        og4.I(this.X);
                        file = og4.P(this.V4.k, false, true);
                    }
                    z2 = Y4;
                } else if (this.c5 != null) {
                    og4.I(this.X);
                    yt5 yt5Var = this.c5;
                    if (yt5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = yt5Var.f;
                    }
                    String p0 = p0(yt5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = og4.M(tL_fileLocationToBeDeprecated, p0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        og4.I(this.X);
                        yt5 yt5Var2 = this.c5;
                        if (yt5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = yt5Var2.f;
                        }
                        file = og4.M(tL_fileLocationToBeDeprecated2, p0(yt5Var2), false, true);
                    }
                } else {
                    kl8 kl8Var = this.m7;
                    if (kl8Var != null) {
                        file = kl8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(og4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        xa7 xa7Var2 = this.V4;
                        if (xa7Var2 != null) {
                            intent.setType(xa7Var2.y1());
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
                    this.H.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131745015, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void f2(final id1 id1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        nl8 nl8Var = this.d;
        if (nl8Var != null && nl8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = nm.M(f);
        float f3 = 1.0f;
        if (id1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            id1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            id1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            id1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            id1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (id1Var.getTag() == null) {
                if (id1Var.getVisibility() != 0) {
                    id1Var.setVisibility(0);
                    id1Var.setAlpha(this.T0.getAlpha());
                    id1Var.setTranslationY(f4);
                }
                id1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        id1 id1Var2 = id1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.i9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                id1Var2.setAlpha(alpha2 * animatedFraction);
                                if (id1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout = photoViewer.b8;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                float alpha3 = photoViewer.T0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                id1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (id1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout2 = photoViewer.b8;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.I0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(h63.h).start();
            }
        } else if (id1Var.getTag() != null) {
            id1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    id1 id1Var2 = id1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.i9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            id1Var2.setAlpha(alpha2 * animatedFraction);
                            if (id1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout = photoViewer.b8;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            float alpha3 = photoViewer.T0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            id1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (id1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout2 = photoViewer.b8;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-h50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.I0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(h63.h).withEndAction(new fd1(id1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        id1Var.setTag(num);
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
        float f9;
        nu6 nu6Var;
        if (this.r6 != null) {
            f5 = nm.V1(0.0f, this.i6, this.n6);
            f = nm.V1(this.c6, this.g6, this.n6);
            f2 = nm.V1(this.d6, this.h6, this.n6);
            f3 = nm.V1(this.a6, this.f6, this.n6);
            f4 = nm.V1(this.Z5, this.e6, this.n6);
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
        int j0 = j0(this.w4);
        int h0 = h0();
        canvas.translate(Z(this.w4), b0(this.w4));
        canvas.translate(f4, f3 + 0.0f);
        canvas.scale(f, f);
        canvas.rotate(f2);
        int p = this.E4.p();
        int n = this.E4.n();
        float f10 = j0;
        float f11 = p;
        float f12 = f10 / f11;
        float f13 = h0;
        float f14 = n;
        float f15 = f13 / f14;
        float min = Math.min(f12, f15);
        r53 r53Var = this.H1;
        int i = r53Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = r53Var.j;
        float f17 = r53Var.k;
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
        ag2 ag2Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && ((nu6) ag2Var.d) != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float z = rh4.z((f11 * f12) / f20, f25, 0.0f, f25);
            float z2 = rh4.z((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.g2 == 1 || r53Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                nu6 nu6Var2 = (nu6) ag2Var.d;
                if (nu6Var2 != null && nu6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                il8 il8Var = this.I2;
                if (il8Var != null) {
                    il8Var.setScaleX(this.F2.getScaleX());
                }
            }
            nu6 nu6Var3 = (nu6) ag2Var.d;
            if (nu6Var3 != null) {
                f6 = nu6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f24 / min) / rh4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(r53Var.d * f7, r53Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(emb.C(r53Var.b, f18, min, f7), emb.C(r53Var.c, f19, min, f7));
            float f27 = r53Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (nu6Var = (nu6) ag2Var.d) != null && nu6Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, rh4.h(f9, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (nm.n - this.w2.bottom) + nm.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.g2 != 1 && !z2) {
                measuredHeight += nm.m;
            }
        } else {
            measuredHeight = this.i0.getMeasuredHeight();
        }
        if ((i == 0 && this.g2 == 1) || i == 1) {
            additionalTop = nm.M(144.0f);
        } else if (i == 2) {
            additionalTop = nm.M(214.0f);
        } else if (i == 3) {
            additionalTop = this.P1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.P1.getAdditionalBottom() + nm.M(48.0f);
        } else {
            return measuredHeight;
        }
        return measuredHeight - additionalTop;
    }

    public final boolean g1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g1(android.view.MotionEvent):boolean");
    }

    public final void g2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        nl8 nl8Var = this.d;
        boolean z5 = false;
        if (nl8Var != null && nl8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yj8 yj8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(yj8Var, z4, z2, this.I7);
        zj8 zj8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        f2(zj8Var, z5, z2, this.J7);
    }

    public float getAnimationValue() {
        return this.n6;
    }

    public final Size h() {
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

    public final int h0() {
        return g0(this.w4, false);
    }

    public final void h1() {
        Activity activity;
        if (!nm.J1(this.H)) {
            if (!nm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.H) == null || !activity.isInMultiWindowMode())) {
                if (this.J2 != null) {
                    if (!this.S3) {
                        return;
                    }
                } else {
                    xk8 xk8Var = this.j0;
                    if (xk8Var == null || !xk8Var.y || !xk8Var.K) {
                        return;
                    }
                }
                q1();
                return;
            }
            tg4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void h2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h2(boolean, boolean):void");
    }

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        xk8 xk8Var;
        if (this.J2 != null || ((xk8Var = this.j0) != null && xk8Var.y)) {
            if (motionEvent.getX() >= ((j0(this.w4) / 3) << 1)) {
                z = true;
            } else {
                z = false;
            }
            long n0 = n0();
            long A0 = A0();
            if (n0 != -9223372036854775807L && A0 > 15000 && (!z || A0 - n0 > 10000)) {
                return true;
            }
        }
        return false;
    }

    public final int i0() {
        return j0(this.w4);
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
            fq0 fq0Var = this.T0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.Y1.getEditTextHeight() + fq0Var.getHeight();
            if (this.v1) {
                i = nm.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fq0Var, property, 0.0f, editTextHeight + i);
            fq0 fq0Var2 = this.T0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fq0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.W0, property, 0.0f, nm.M(158.0f));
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
            pl8 pl8Var = this.Y7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(pl8Var, property3, 0.0f, nm.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z7, property3, 0.0f, nm.M(166.0f));
            View view4 = this.n0;
            Property property4 = View.ALPHA;
            if (this.U4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.e8.addListener(new ok8(this, z, (byte) 3));
        this.e8.setDuration(200L);
        this.e8.setInterpolator(nm.G);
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

    public final boolean j(xa7 xa7Var) {
        tub tubVar;
        if (xa7Var.k != null && xa7Var.j1() > 0 && this.w == 0 && xa7Var.T == 0 && !xa7Var.r1 && !xa7.n4(xa7Var.k) && !xa7Var.D4()) {
            yv1 yv1Var = this.n4;
            if (yv1Var == null || (!yv1Var.u8() && this.n4.k4 == 0)) {
                long E0 = xa7.E0(xa7Var.k);
                if (E0 < 0) {
                    tubVar = gj7.w1(this.X).O0(Long.valueOf(-E0));
                } else {
                    tubVar = null;
                }
                return xa7Var.u(tubVar);
            }
            return false;
        }
        return false;
    }

    public final int j0(int i) {
        int M;
        int width = this.i0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                M = nm.M(28.0f);
                return width - M;
            } else {
                return width;
            }
        }
        M = nm.M(32.0f);
        return width - M;
    }

    public final void j1() {
        final File file;
        final xa7 xa7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!k()) {
            return;
        }
        xa7 xa7Var2 = this.V4;
        File file2 = null;
        if (xa7Var2 != null) {
            if (xa7Var2.t() && !this.V4.h3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.b4()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean Y4 = xa7.Y4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                og4.I(this.X);
                file2 = og4.P(this.V4.k, false, true);
            }
            xa7Var = xa7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = Y4;
        } else {
            file = null;
            xa7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new x(this, this.R4, new ArrayList(this.a7), this.d);
            bl8 bl8Var = new bl8();
            bl8Var.c = false;
            v2(false, true, bl8Var);
            nm.i3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    y30 y30Var;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair N0 = nm.N0(file4);
                    int i = photoViewer.Y3;
                    photoViewer.Y3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) N0.first).intValue();
                    }
                    uu6 uu6Var = new uu6(i, absolutePath, intValue, z6, 0, 0);
                    uu6Var.m(N0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new wk8(photoViewer, photoViewer.d, xa7Var, uu6Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.L7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    yv1 yv1Var = photoViewer.n4;
                    if (yv1Var != null && yv1Var.e0 != null && yv1Var.g8()) {
                        photoViewer.n4.e0.W();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(uu6Var), 0, null);
                    fq0 fq0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    fq0Var.setTranslationY(nm.M(f));
                    ll3 ll3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    ll3Var.setTranslationY(nm.M(f2));
                    photoViewer.J.setTranslationY(-y30Var.getHeight());
                    gl8 gl8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    gl8Var.setTranslationY(nm.M(f3));
                    photoViewer.F();
                    photoViewer.r2();
                    photoViewer.L7 = (byte) 0;
                }
            }, bl8Var.a);
            return;
        }
        e2();
    }

    public final void j2() {
        long a;
        if (this.H != null) {
            yv1 yv1Var = this.n4;
            if (yv1Var != null) {
                a = yv1Var.a();
            } else {
                nl8 nl8Var = this.d;
                if (nl8Var != null) {
                    a = nl8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            qk.H(this.H, j, -1L, 0, false, new oi8(this), null, new nk(-1, -14342875, 520093695, -1, -115203550, 620756991, aje.v0(null, aje.Bi, false), aje.v0(null, aje.xi, false), aje.v0(null, aje.zi, false)), null);
        }
    }

    public final boolean k() {
        yv1 yv1Var = this.n4;
        if (yv1Var != null) {
            if (yv1Var.f == null) {
                tub tubVar = yv1Var.e;
                if (tubVar != null && !pe2.r0(tubVar)) {
                    if (pe2.p(this.n4.e) || pe2.u(this.n4.e)) {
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

    public final float k0(boolean z) {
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
            i = nm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.G1.getMeasuredHeight() - nm.M(64.0f);
        float min = Math.min(this.G1.getMeasuredWidth(), measuredHeight - i) - (nm.M(16.0f) << 1);
        return Math.max(min / p, min / n);
    }

    public final void k1(ArrayList arrayList, int i, z88 z88Var) {
        n1(null, null, null, null, null, arrayList, null, i, z88Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        ccf ccfVar;
        xa7 xa7Var;
        boolean z2;
        jl8 jl8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        yv1 yv1Var = this.n4;
        if (yv1Var != null && yv1Var.e0 != null && yv1Var.getFragmentView() != null) {
            rs1 rs1Var = this.n4.e0;
            if (rs1Var.r3) {
                rs1Var.n2();
                z2 = true;
            } else {
                z2 = false;
            }
            nm.l3(this.n4.getParentActivity(), this.c);
            this.n4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (ccfVar = this.J2) != null && ccfVar.S() > 1500 && (xa7Var = this.V4) != null && xa7.Y4(xa7Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            xa7 xa7Var2 = (xa7) arrayList.get(0);
            String K = pe2.K(gj7.w1(this.X).O0(Long.valueOf(-xa7.E0(xa7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                ss6.x(sb, gj7.w1(this.X).S2, "/", K, "/");
                sb.append(xa7Var2.j1());
                str = sb.toString();
            }
        }
        dk8 dk8Var = new dk8(this, this.H, this.n4, arrayList, str, num, jl8Var, z);
        dk8Var.s0(false);
        dk8Var.getWindow().setSoftInputMode(48);
        nm.i3(new nd8(this, dk8Var, (byte) 5), 250L);
        dk8Var.show();
    }

    public final void l() {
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
        sg8 sg8Var = this.G1;
        if (sg8Var != null && (animatorSet = sg8Var.s) != null) {
            animatorSet.cancel();
            sg8Var.s = null;
            sg8Var.f = false;
        }
    }

    public final defpackage.kj2 l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():kj2");
    }

    public final void l1(TLRPC.FileLocation fileLocation, yt5 yt5Var, hl8 hl8Var) {
        n1(null, fileLocation, yt5Var, null, null, null, null, 0, hl8Var, null, 0L, 0L, 0L, true, null, null);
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
        mbb mbbVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            mbbVar.animate().setListener(null).cancel();
            mbb mbbVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            mbbVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            ak8 ak8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ak8Var.setVisibility(i3);
            ak8 ak8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ak8Var2.setAlpha(f3);
        } else if (z) {
            if (mbbVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (mbbVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new vl4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new vl4(this.u5)).start();
        }
        mbb mbbVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        mbbVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.F7) {
            z3 = true;
        } else {
            z3 = false;
        }
        cl8 cl8Var = this.v5;
        if (!z2) {
            cl8Var.animate().setListener(null).cancel();
            cl8 cl8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            cl8Var2.setVisibility(i);
            cl8 cl8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            cl8Var3.setAlpha(f2);
        } else if (z3) {
            if (cl8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (cl8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new vl4(this.v5)).start();
        }
        cl8 cl8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        cl8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.F7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        mbb mbbVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        mbbVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        cl8 cl8Var5 = this.A5;
        if (!z2) {
            cl8Var5.animate().setListener(null).cancel();
            cl8 cl8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            cl8Var6.setVisibility(i4);
            cl8 cl8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            cl8Var7.setAlpha(f4);
            cl8 cl8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            cl8Var8.setScaleX(f);
            cl8 cl8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            cl8Var9.setScaleY(f5);
        } else if (z6) {
            if (cl8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                vs8.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), h63.h, 400L);
            }
        } else if (cl8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            vs8.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new vl4(this.A5)), h63.h, 400L);
        }
        cl8 cl8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        cl8Var10.setTag(num3);
    }

    public final void m() {
        if (this.g2 == 11) {
            cl8 cl8Var = this.v5;
            if (cl8Var.r0 == 2) {
                cl8Var.setCutOutState(true);
                h2(true, true);
                this.r5.g();
                this.i0.invalidate();
            }
        }
    }

    public final defpackage.daf m0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.m0():daf");
    }

    public final boolean m1(xa7 xa7Var, yv1 yv1Var, long j, long j2, long j3, hl8 hl8Var) {
        return n1(xa7Var, null, null, null, null, null, null, 0, hl8Var, yv1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        xk8 xk8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((xk8Var = this.j0) == null || !xk8Var.y || xk8Var.w.isEmpty())) {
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
        jk8 jk8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        jk8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        jk8 jk8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jk8Var2, property, f);
        jk8 jk8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jk8Var3, property2, f2);
        jk8 jk8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(jk8Var4, property3, f4);
        jk8 jk8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = nm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(jk8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(h63.h);
        this.w3.addListener(new gk8(this, (byte) 1));
        this.w3.start();
    }

    public final void n() {
        Runnable runnable = this.L2;
        if (runnable != null) {
            nm.r(runnable);
            this.L2 = null;
        }
    }

    public final long n0() {
        xk8 xk8Var = this.j0;
        if (xk8Var != null && xk8Var.y) {
            return xk8Var.getCurrentPosition();
        }
        ccf ccfVar = this.J2;
        if (ccfVar == null) {
            return 0L;
        }
        return ccfVar.S();
    }

    public final boolean n1(xa7 xa7Var, TLRPC.FileLocation fileLocation, yt5 yt5Var, yt5 yt5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, nl8 nl8Var, yv1 yv1Var, long j, long j2, long j3, boolean z, kl8 kl8Var, Integer num) {
        TLRPC.Message message;
        nl8 nl8Var2;
        ku1 ku1Var;
        ku1 ku1Var2;
        ku1 ku1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((nl8Var != null || !photoViewer.q()) && (xa7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || yt5Var != null || kl8Var != null))) {
            ol8 M = nl8Var.M(xa7Var, fileLocation, i, true, false);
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
                if ((yv1Var != null && yv1Var.h != null) || ((photoViewer.B5 != 0 && gj7.w1(photoViewer.X).I2(photoViewer.B5)) || ((xa7Var != null && (gj7.w1(photoViewer.X).I2(xa7.E0(xa7Var.k)) || ((message = xa7Var.k) != null && message.noforwards))) || ((xa7Var != null && xa7Var.I2()) || photoViewer.N0(kl8Var))))) {
                    photoViewer.h0.flags |= 8192;
                    nm.j2();
                } else {
                    photoViewer.h0.flags &= -8193;
                    nm.j2();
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
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(photoViewer, (byte) 2));
                }
                photoViewer.z7 = false;
                photoViewer.y2 = false;
                photoViewer.S = true;
                photoViewer.T = false;
                photoViewer.C3 = true;
                photoViewer.H2 = false;
                photoViewer.n4 = yv1Var;
                photoViewer.v4 = num != null;
                wj8 wj8Var = photoViewer.k1;
                if (wj8Var != null) {
                    wj8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                ll8 ll8Var = photoViewer.R;
                if (ll8Var != null) {
                    ll8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                fha fhaVar = photoViewer.M7;
                if (fhaVar != null) {
                    fhaVar.a();
                    photoViewer.M7 = null;
                }
                fha fhaVar2 = (fha) new fw0(yv7.f(photoViewer.X), photoViewer).b;
                fhaVar2.d(yv7.r4);
                fhaVar2.b(yv7.b2);
                fhaVar2.b(yv7.a2);
                fhaVar2.b(yv7.y3);
                fhaVar2.b(yv7.Z1);
                fhaVar2.b(yv7.Y);
                fhaVar2.b(yv7.X);
                fhaVar2.b(yv7.k3);
                fhaVar2.b(yv7.v);
                fhaVar2.b(yv7.e2);
                fhaVar2.b(yv7.d2);
                fhaVar2.b(yv7.o0);
                fhaVar2.b(yv7.A1);
                photoViewer.M7 = fhaVar2;
                photoViewer.d = nl8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (yv1Var == null || (ku1Var3 = yv1Var.H0) == null || !ku1Var3.R) ? null : yv1Var.J3;
                photoViewer.I5 = (yv1Var == null || (ku1Var2 = yv1Var.H0) == null || !ku1Var2.R) ? null : yv1Var.M3;
                photoViewer.J5 = (yv1Var == null || (ku1Var = yv1Var.H0) == null || !ku1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = kl8Var;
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
                    photoViewer.C();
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
                    if (xa7Var != null) {
                        int i2 = xa7Var.K1;
                        rn l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (xa7.Y4(xa7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.v0();
                                if (MediaController.x().H(xa7Var)) {
                                    photoViewer.h3 = xa7Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !og4.I(i2).W(xa7Var.I0(), true) && (photoViewer.n2.s() || !og4.I(i2).W(xa7Var.I0(), false));
                                photoViewer.n2 = null;
                            } else if (xa7Var.u2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (kl8Var != null) {
                        rn l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && kl8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.v0();
                            TLObject d = kl8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !og4.I(photoViewer.X).W(document, true) && (photoViewer.n2.s() || !og4.I(photoViewer.X).W(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.e1(xa7Var, fileLocation, yt5Var, yt5Var2, arrayList, arrayList2, list, i, M);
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
                    rn l3 = imageReceiver3.l();
                    int i4 = l3 != null ? l3.d[2] : 0;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    ClippingImageView[] d0 = photoViewer.d0(M);
                    photoViewer.o6 = 1.0f;
                    for (int i5 = 0; i5 < d0.length; i5++) {
                        ClippingImageView clippingImageView = d0[i5];
                        boolean z2 = M.r;
                        clippingImageView.R = photoViewer.m4;
                        clippingImageView.O = true;
                        clippingImageView.Q = z2;
                        clippingImageView.setVisibility(0);
                        d0[i5].setRadius(M.h);
                        ClippingImageView clippingImageView2 = d0[i5];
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
                    for (int i7 = 0; i7 < d0.length; i7++) {
                        if (d0.length <= 1 && !M.r) {
                            d0[i7].setAlpha(1.0f);
                        } else {
                            d0[i7].setAlpha(0.0f);
                        }
                        d0[i7].setPivotX(0.0f);
                        d0[i7].setPivotY(0.0f);
                        d0[i7].setScaleX(M.k);
                        d0[i7].setScaleY(M.k);
                        d0[i7].setTranslationX((rectF.left * M.k) + M.b);
                        d0[i7].setTranslationY((rectF.top * M.k) + M.c);
                        d0[i7].setLayoutParams(layoutParams2);
                    }
                    photoViewer = this;
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new s(this, d0, layoutParams2, f, M, f2, nl8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((nl8Var2 = photoViewer.d) == null || !nl8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(xa7Var, fileLocation, yt5Var, yt5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.G0();
                    photoViewer.J1();
                    yv1 yv1Var2 = photoViewer.n4;
                    if (yv1Var2 != null) {
                        yv1Var2.o6();
                        UndoView undoView = yv1Var2.R3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.n4.getFragmentView().invalidate();
                    }
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new u(photoViewer, nl8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(ki6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                tg4.g(e, true);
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
                    this.c8.setTranslationY(nm.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.K7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.K7.cancel();
                }
                vj8 vj8Var = this.c8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vj8Var, View.TRANSLATION_Y, vj8Var.getTranslationY(), 0.0f);
                this.K7 = ofFloat;
                ofFloat.setDuration(220L);
                this.K7.setInterpolator(h63.f);
                this.K7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.K7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.K7.cancel();
            }
            vj8 vj8Var2 = this.c8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vj8Var2, View.TRANSLATION_Y, vj8Var2.getTranslationY(), nm.M(58.0f));
            this.K7 = ofFloat2;
            ofFloat2.addListener(new vl4(this.b8));
            this.K7.setDuration(220L);
            this.K7.setInterpolator(h63.f);
            this.K7.start();
        }
        FrameLayout frameLayout3 = this.b8;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.b8.setTranslationY(this.T0.getTranslationY() - (this.Y1.getAlpha() * h50.d(46.0f, this.Y1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.b8;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void o() {
        TextureView textureView;
        if (this.f8 != -1 && (textureView = this.F2) != null) {
            this.f8 = -1L;
            this.D2.animate().alpha(1.0f).setInterpolator(h63.j).setDuration(85L).setListener(new e98(this, textureView.getBitmap(), (byte) 1)).start();
        }
    }

    public final TLObject o0(int i, long[] jArr) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.g7;
        if (!arrayList.isEmpty()) {
            if (i >= arrayList.size()) {
                return null;
            }
            if (jArr != null) {
                jArr[0] = ((r6a) arrayList.get(i)).b.size;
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
            return ((yt5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        xa7 xa7Var = (xa7) arrayList5.get(i);
        TLRPC.Message message = xa7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            ibc ibcVar = message.action;
            if (ibcVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return ibcVar.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = og4.y(xa7Var.p0, nm.b1(false), false, null, false);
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
            TLRPC.MessageMedia messageMedia = xa7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = og4.y(document.thumbs, 90, false, null, false);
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
                    TLRPC.PhotoSize y3 = og4.y(photo.sizes, nm.b1(false), false, null, true);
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
            } else if (((xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) && xa7.s1(xa7Var.k).photo != null) || ((xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.s1(xa7Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = og4.y(xa7Var.p0, nm.b1(true), false, null, true);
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
            } else if (xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) xa7.s1(xa7Var.k)).photo;
            } else {
                if (xa7Var.I0() != null && xa7.j3(xa7Var.I0())) {
                    TLRPC.PhotoSize y5 = og4.y(xa7Var.I0().thumbs, 90, false, null, false);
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

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, nl8 nl8Var) {
        return n1((xa7) arrayList.get(i), null, null, null, arrayList, null, null, i, nl8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        ccf ccfVar;
        if (this.v1 && (ccfVar = this.J2) != null && !ccfVar.c0() && !U0()) {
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
        float f;
        r6 r6Var = this.E0;
        if (r6Var != null) {
            if (this.j2) {
                f = -nm.M(4.0f);
            } else {
                f = 0.0f;
            }
            r6Var.setTranslationX(f);
        }
        r7 r7Var = this.I0;
        if (r7Var != null) {
            S1(r7Var, this.j2, false);
        }
        boolean z = this.i2;
        if (z && this.M == null) {
            in0 c = this.c0.c(this.K, null, false);
            c.q(ksg.i(this.z2));
            c.s(nm.M(20.0f));
            c.r(nm.M(7.0f));
            int M = nm.M(54.0f);
            int M2 = nm.M(54.0f);
            Matrix matrix = vm0.a;
            this.M = new um0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            cxh.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final void p1(List list, int i, int i2, boolean z, nl8 nl8Var, yv1 yv1Var) {
        boolean z2;
        vo voVar;
        int i3 = i2;
        this.l2 = z;
        ll3 ll3Var = this.W0;
        int i4 = 0;
        if (ll3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ll3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.W0.setResourceId(2131232725);
                    layoutParams.bottomMargin = nm.M(1.0f);
                } else {
                    this.W0.setResourceId(2131231204);
                    this.W0.setPadding(0, nm.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = nm.M(1.0f);
                }
            } else {
                this.W0.setResourceId(2131232725);
                layoutParams.bottomMargin = nm.M(1.0f);
            }
            this.W0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.r5 != null) {
            this.F7 = false;
            ImageView imageView = this.g1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            cl8 cl8Var = this.A5;
            if (cl8Var != null) {
                cl8Var.m(false, false);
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
            this.d = nl8Var;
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
            C();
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
            this.d = nl8Var;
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
            ml8 ml8Var = this.Q;
            if (ml8Var != null && (voVar = ml8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                voVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, nl8Var, yv1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void p2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.p2(int):void");
    }

    public final boolean q() {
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

    public final String q0(int i) {
        f2d f2dVar;
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    r6a r6aVar = (r6a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(r6aVar.b.dc_id);
                    sb.append("_");
                    return ss6.r(sb, r6aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof yu6) {
                                yu6 yu6Var = (yu6) obj;
                                TLRPC.PhotoSize photoSize = yu6Var.L;
                                if (photoSize != null) {
                                    return og4.t(null, photoSize);
                                }
                                TLRPC.Document document = yu6Var.J;
                                if (document != null) {
                                    return og4.t(null, document);
                                }
                                return Utilities.a(yu6Var.C) + "." + xt5.x(yu6Var.C, "jpg");
                            } else if (obj instanceof frb) {
                                frb frbVar = (frb) obj;
                                TLRPC.Document document2 = frbVar.document;
                                if (document2 != null) {
                                    return og4.t(null, document2);
                                }
                                TLRPC.Photo photo = frbVar.photo;
                                if (photo != null) {
                                    return og4.t(null, og4.y(photo.sizes, nm.b1(false), false, null, false));
                                }
                                if (frbVar.content instanceof g2d) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(frbVar.content.url));
                                    sb2.append(".");
                                    f2d f2dVar2 = frbVar.content;
                                    sb2.append(xt5.x(f2dVar2.url, og4.J(f2dVar2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        kl8 kl8Var = this.m7;
                        if (kl8Var != null) {
                            return kl8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        yt5 yt5Var = (yt5) arrayList2.get(i);
                        yt5 yt5Var2 = (yt5) this.d7.get(i);
                        if (yt5Var != null) {
                            if (yt5Var2 != null && yt5Var2 != yt5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(yt5Var2.f.volume_id);
                                sb3.append("_");
                                return emb.k(sb3, yt5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(yt5Var.f.volume_id);
                            sb4.append("_");
                            return emb.k(sb4, yt5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((xa7) arrayList3.get(i)).k;
                    Pattern pattern = og4.M;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = og4.y(arrayList4, nm.b1(false), false, null, false)) != null) {
                                    return og4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (xa7.s1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return og4.t(null, xa7.s1(message).document);
                        } else {
                            if (xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = xa7.s1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = og4.y(arrayList5, nm.b1(true), false, null, true)) != null) {
                                    return og4.t(null, y2);
                                }
                                return "";
                            } else if (xa7.s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (xa7.s1(message).webpage.document != null) {
                                    return og4.t(null, xa7.s1(message).webpage.document);
                                }
                                if (xa7.s1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = xa7.s1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = og4.y(arrayList6, nm.b1(false), false, null, false)) != null) {
                                        return og4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((xa7.s1(message) instanceof TLRPC.TL_messageMediaInvoice) && (f2dVar = ((TLRPC.TL_messageMediaInvoice) xa7.s1(message)).webPhoto) != null) {
                                return Utilities.a(f2dVar.url) + "." + xt5.x(f2dVar.url, og4.J(f2dVar.mime_type));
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
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            ccfVar.f0();
            return;
        }
        xk8 xk8Var = this.j0;
        if (xk8Var != null) {
            xk8Var.d();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.V4 != null) {
            x1(false);
            og4.I(this.X).g(this.V4.I0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                og4.I(this.X).g((TLRPC.Document) d);
            }
        }
        kk5 kk5Var = this.p1;
        if (kk5Var != null) {
            kk5Var.setAnimateBackground(true);
        }
        this.b3 = false;
        M1(z, true, false, this.R4 + i);
        if (b2(this.V4) || a2(this.R4)) {
            this.b3 = true;
            Z0(true);
            v(0, true);
        }
        t();
        try {
            sp.b(0);
            if (fj2.M().R()) {
                fj2.M().j0(l0());
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void r(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            ym8 ym8Var = this.z3;
            if (ym8Var != null) {
                ym8Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 8));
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
            nk8 nk8Var = this.C2;
            if (nk8Var != null) {
                int[] iArr = this.D3;
                nk8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                il8 il8Var = this.I2;
                if (il8Var != null) {
                    il8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fi8(this, (byte) 5));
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
                arrayList.add(ObjectAnimator.ofInt(this.P0, fp.d, 255));
                il8 il8Var2 = this.I2;
                if (il8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(il8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property4, y));
                }
                v0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new rl(this, view, (byte) 21));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new fk8(this, view, (byte) 1));
                animatorSet.start();
                bl8 bl8Var = new bl8();
                bl8Var.c = false;
                bl8Var.d = false;
                bl8Var.a = (short) 250;
                bl8Var.b = decelerateInterpolator;
                v2(true, true, bl8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final yt5 r0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((r6a) arrayList.get(i)).b.size;
                    }
                    r6a r6aVar = (r6a) arrayList.get(i);
                    if (r6aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = r6aVar;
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
                        return (yt5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        xa7 xa7Var = (xa7) arrayList4.get(i);
                        TLRPC.Message message = xa7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = og4.y(xa7Var.p0, nm.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return yt5.f(y, xa7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = xa7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return yt5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = og4.y(photo.sizes, nm.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return yt5.f(y2, xa7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((xa7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) && xa7.s1(xa7Var.k).photo != null) || ((xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.s1(xa7Var.k).webpage != null)) {
                                if (xa7.G3(xa7Var.k)) {
                                    return yt5.b(xa7Var.I0());
                                }
                                TLRPC.PhotoSize y3 = og4.y(xa7Var.p0, nm.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return yt5.f(y3, xa7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return yt5.p(zuf.c(((TLRPC.TL_messageMediaInvoice) xa7.s1(xa7Var.k)).webPhoto));
                            } else {
                                if (xa7Var.I0() != null) {
                                    TLRPC.Document I0 = xa7Var.I0();
                                    if (this.E5 == 5) {
                                        return yt5.b(I0);
                                    }
                                    if (xa7.j3(xa7Var.I0())) {
                                        TLRPC.PhotoSize y4 = og4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return yt5.c(y4, I0);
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
        pa9 x;
        ag2 ag2Var = this.Z4;
        ArrayList arrayList = (ArrayList) ag2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                baf bafVar = (baf) ((ArrayList) ag2Var.f).get(i);
                if (bafVar.a == 0 && (bafVar.b & 1) != 0) {
                    View view = bafVar.I;
                    if ((view instanceof cg0) && (x = ((cg0) view).getImageReceiver().x()) != null) {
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
        rk8 rk8Var;
        int i2;
        rk8 rk8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        sg8 sg8Var = this.G1;
        if (sg8Var != null) {
            sg8Var.setVisibility(4);
        }
        this.s1.setVisibility(8);
        this.s1.setAlpha(0.0f);
        this.s1.setTranslationY(-nm.M(10.0f));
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
        ag2 ag2Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = nm.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (rk8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.H1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = p;
                    p = n;
                    float f3 = p;
                    float f4 = i2;
                    this.g6 = A1(false) * (Math.min(j0(3) / f3, g0(3, false) / f4) / Math.min(j0(this.w4) / f3, h0() / f4));
                    Rect rect = this.w2;
                    this.e6 = (rect.left / 2) - (rect.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f32 = p;
                float f42 = i2;
                this.g6 = A1(false) * (Math.min(j0(3) / f32, g0(3, false) / f42) / Math.min(j0(this.w4) / f32, h0() / f42));
                Rect rect2 = this.w2;
                this.e6 = (rect2.left / 2) - (rect2.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            } else {
                f = 0.0f;
                int i5 = -nm.M(44.0f);
                if (!this.s) {
                    i = nm.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.f6 = f5;
                if (this.P1 != null) {
                    float additionalTop = (rk8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                nu6 nu6Var = (nu6) ag2Var.d;
                if (nu6Var != null) {
                    int i6 = nu6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * nu6Var.e);
                    i2 = (int) (n * nu6Var.f);
                    float f322 = p;
                    float f422 = i2;
                    this.g6 = A1(false) * (Math.min(j0(3) / f322, g0(3, false) / f422) / Math.min(j0(this.w4) / f322, h0() / f422));
                    Rect rect22 = this.w2;
                    this.e6 = (rect22.left / 2) - (rect22.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f3222 = p;
                float f4222 = i2;
                this.g6 = A1(false) * (Math.min(j0(3) / f3222, g0(3, false) / f4222) / Math.min(j0(this.w4) / f3222, h0() / f4222));
                Rect rect222 = this.w2;
                this.e6 = (rect222.left / 2) - (rect222.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            }
        } else {
            f = 0.0f;
        }
        rk8 rk8Var3 = this.P1;
        if (rk8Var3 != null) {
            if (this.g2 == 11 && (ag2Var == null || ((nu6) ag2Var.d) == null)) {
                z = true;
            } else {
                z = false;
            }
            rk8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(nm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-nm.M(12.0f), f);
        ofFloat.addUpdateListener(new fi8(this, (byte) 7));
        ofFloat2.addUpdateListener(new fi8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.i0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new gk8(this, (byte) 3));
        this.r6.start();
    }

    public final void s() {
        ol8 ol8Var = this.f5;
        if (ol8Var != null) {
            ol8Var.a.t0(true, true);
        }
        nl8 nl8Var = this.d;
        ol8 ol8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (nl8Var != null) {
            xa7 xa7Var = this.V4;
            yt5 yt5Var = this.b5;
            if (yt5Var != null) {
                tL_fileLocationToBeDeprecated = yt5Var.f;
            }
            ol8Var2 = nl8Var.M(xa7Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = ol8Var2;
        if (ol8Var2 != null && !ol8Var2.s) {
            ol8Var2.a.t0(false, true);
        }
    }

    public final void s1() {
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            ccfVar.g0();
            return;
        }
        xk8 xk8Var = this.j0;
        if (xk8Var != null) {
            xk8Var.e();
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
        xa7 xa7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        xa7 xa7Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((xa7Var = this.V4) == null || !xa7Var.D4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    xa7 xa7Var3 = (xa7) arrayList.get(i4);
                    if (!xa7.Y4(xa7Var3.k) && !xa7Var3.r5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (xa7Var3.r5() && (xa7Var2 = this.V4) != null && xa7Var2.j1() == xa7Var3.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = xa7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = xa7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = xa7Var3.I0();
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
                        Point point = nm.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.N) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.i0.getMeasuredHeight() + ((int) (i2 / (i / this.i0.getMeasuredWidth())))) / 2) - nm.M(48.0f);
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
                                f2 = (f - this.H6) + ((-point.x) - nm.M(15.0f));
                            } else {
                                float f3 = this.G6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - nm.M(48.0f));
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
        return this.w2.left;
    }

    public final void t2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        o67 e;
        float f;
        int i;
        o67 e2;
        o67 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.Y8 = true;
        ccf ccfVar = this.J2;
        if (ccfVar != null) {
            if (!sp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            ccfVar.s0(z);
        }
        if (this.J2 != null && sp.w() && ((atomicInteger = sp.b) == null || atomicInteger.get() <= 0)) {
            ai9 e4 = sp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            ai9 e5 = sp.e();
            if (e5 == null) {
                m = false;
            } else if (!sp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            ccf ccfVar2 = this.J2;
            if (m) {
                ccfVar2.g0();
            } else {
                ccfVar2.f0();
            }
            if (this.I != null) {
                float g = sp.g();
                ai9 e6 = sp.e();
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
                    ai9 e7 = sp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            ai9 e8 = sp.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            x(true, false, f4);
        }
        yi2 yi2Var = this.A0;
        if (yi2Var != null) {
            yi2Var.a(sp.w());
        }
        this.Y8 = false;
    }

    public final void u(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u(boolean):void");
    }

    public final TLRPC.Document u0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof ou6) {
                ou6 ou6Var = (ou6) obj;
                if (!ou6Var.v && !ou6Var.w && !ou6Var.u) {
                    return this.E7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.wu6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, wu6, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, bl8.e);
    }

    public final void v(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        ed8 ed8Var;
        final File file;
        final ed8 ed8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        ed8 ed8Var3;
        boolean z10;
        rn rnVar;
        int i3 = this.R4;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.e5[i] != null) {
            if (i == 0 && i3 == 0 && (rnVar = this.n2) != null) {
                z2 = rnVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.V4 != null) {
                if (i2 >= 0 && i2 < this.a7.size()) {
                    ?? r4 = (xa7) this.a7.get(i2);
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
                    if ((xa7.s1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.s1(r4.k).webpage != null && xa7.s1(r4.k).webpage.document == null) {
                        ed8Var3 = new ed8(this, o0(i2, null), (byte) 7);
                    } else {
                        ed8Var3 = new ed8(this, r4.k, (byte) 8);
                    }
                    if (xa7.Y4(r4.k)) {
                        if ((fna.v0 && r4.B() && !fj3.B(xa7.E0(r4.k))) || r4.O2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ed8 ed8Var4 = ed8Var3;
                        z4 = z10;
                        ed8Var = r4;
                        file = null;
                        file4 = file3;
                        ed8Var2 = ed8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        ed8Var = r4;
                        file = null;
                        file4 = file3;
                        ed8Var2 = ed8Var3;
                        z4 = false;
                    }
                } else {
                    this.a1[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.a5 != null) {
                    if (i2 >= 0 && i2 < this.j7.size()) {
                        frb frbVar = (frb) this.j7.get(i2);
                        if (!frbVar.type.equals("video") && !xa7.X4(frbVar.document)) {
                            if (frbVar.document != null) {
                                file2 = new File(og4.B(3), this.e5[i]);
                            } else if (frbVar.photo != null) {
                                file2 = new File(og4.B(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (frbVar.document != null) {
                                og4.I(this.X);
                                file2 = og4.L(frbVar.document);
                            } else if (frbVar.content instanceof g2d) {
                                file2 = new File(og4.B(4), Utilities.a(frbVar.content.url) + "." + xt5.x(frbVar.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(og4.B(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            yt5 yt5Var = (yt5) this.d7.get(i2);
                            if (yt5Var != null) {
                                og4.I(this.X);
                                M = og4.M(yt5Var.f, p0(yt5Var), false, true);
                                og4.I(this.X);
                                M2 = og4.M(yt5Var.f, p0(yt5Var), true, true);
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
                            r6a r6aVar = (r6a) this.g7.get(i2);
                            og4.I(this.X);
                            M = og4.M(r6aVar, null, true, true);
                            og4.I(this.X);
                            M2 = og4.M(r6aVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(og4.B(3), this.e5[i]);
                        file = new File(og4.B(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        kl8 kl8Var = this.m7;
                        if (kl8Var != null) {
                            File b = kl8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && fna.v0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            ed8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            ed8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            ed8Var = null;
                            file = null;
                            ed8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    ed8Var2 = null;
                    file4 = M;
                    file = M2;
                    ed8Var = ed8Var2;
                }
                ed8Var2 = null;
                file4 = file2;
                ed8Var = ed8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = ed8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    xa7 xa7Var;
                    yv1 yv1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    ed8 ed8Var5 = ed8Var2;
                    File file8 = null;
                    if (file7 == null && ed8Var5 != null) {
                        file7 = ed8Var5.d();
                    } else if (ed8Var5 != null) {
                        file8 = ed8Var5.d();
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
                    if (!z13 && i4 != 0 && (xa7Var = r7) != null && z14 && au3.q(photoViewer.X).b(xa7Var.k) != 0 && (((yv1Var = photoViewer.n4) == null || yv1Var.h == null) && !xa7.g6(xa7Var.k) && (I0 = xa7Var.I0()) != null)) {
                        og4.I(photoViewer.X).a0(I0, xa7Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.e5;
                            uj8[] uj8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!og4.I(photoViewer2.X).V(strArr[i5])) {
                                        uj8VarArr[i5].d(2, false, true);
                                    } else {
                                        uj8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    uj8VarArr[i5].d(0, z20, true);
                                }
                                Float s = xt5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                uj8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        uj8VarArr[i5].d(3, z20, true);
                                    } else {
                                        uj8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.y()) {
                                    if (!z18) {
                                        boolean V = og4.I(photoViewer2.X).V(strArr[i5]);
                                        r7 r7Var = photoViewer2.s0;
                                        if (!V) {
                                            r7Var.u(8);
                                        } else {
                                            r7Var.S(8);
                                        }
                                    } else {
                                        photoViewer2.s0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || uj8VarArr[0].h == 0))) {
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
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (uu6Var.b && (!uu6Var.d() || (!uu6Var.i() && this.g2 != 11))) {
                    this.a1[i].d(3, z, true);
                    return;
                }
            }
        }
        this.a1[i].d(-1, z, true);
    }

    public final ie9 v0(boolean z) {
        xm8 xm8Var;
        oq4 oq4Var;
        RectF rectF = new RectF();
        if (!z && (xm8Var = this.Z8) != null && (oq4Var = xm8Var.e) != null) {
            oq4Var.g(rectF);
        } else {
            qj8 qj8Var = this.h9;
            oq4.k(rectF, qj8Var.L(), qj8Var.Z());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void v1() {
        mbb mbbVar = this.r5;
        if (mbbVar != null && this.g2 == 11) {
            if (this.F7) {
                mbbVar.c();
            } else {
                mbbVar.m(this.E4.m(), this.E4.Y, j0(this.w4), h0(), new ni8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.bl8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, bl8):void");
    }

    public final void w(int i) {
        zbf zbfVar;
        ccf ccfVar = this.J2;
        if (ccfVar != null && ccfVar.d != null && i != ccfVar.l0) {
            ccfVar.l0 = i;
            ArrayList arrayList = ccfVar.S;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                zbfVar = (zbf) ccfVar.S.get(i);
            } else {
                zbfVar = null;
            }
            ccfVar.v0(false, zbfVar);
        }
        if (i == -1) {
            ccf.n0(null, this.V4);
        } else {
            ccf ccfVar2 = this.J2;
            if (ccfVar2 != null) {
                ccf.n0(ccfVar2.Z(i), this.V4);
            }
        }
        O2();
        this.t0.U(null, null);
        try {
            sp.b(0);
            if (fj2.M().R()) {
                fj2.M().j0(l0());
            }
            ccf ccfVar3 = this.J2;
            if (ccfVar3 != null) {
                sp.z(ccfVar3.c0());
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
                aw1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = iu3.a(nm.M(40.0f), 6.0f);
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
        wmb wmbVar = this.W8;
        wmbVar.a = 0L;
        wmbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            wmbVar.c(f);
        }
        wmbVar.a(0L);
        if (wmbVar.b) {
            j = -1;
        } else {
            j = wmbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.X8.f(j);
        if (renderNode2 == null) {
            aw1.l();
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
        vj8 vj8Var = this.c8;
        vj8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        vj8Var.T = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vj8Var.R = z2;
        vj8Var.K = str;
        vj8Var.L = j;
        vj8Var.d = f;
        vj8Var.e = f2;
        float f3 = vj8Var.s;
        if (f3 < f) {
            vj8Var.s = f;
        } else if (f3 > f2) {
            vj8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                vj8Var.S = open;
                vj8Var.T.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = vj8Var.T.extractMetadata(9);
            if (extractMetadata != null) {
                vj8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = vj8Var.T.extractMetadata(18);
            if (extractMetadata2 != null) {
                vj8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = vj8Var.T.extractMetadata(19);
            if (extractMetadata3 != null) {
                vj8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = vj8Var.T.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = vj8Var.b;
                vj8Var.b = vj8Var.c;
                vj8Var.c = i3;
            }
            if (vj8Var.R) {
                vj8Var.f = (float) ((j2 / 1000.0d) / vj8Var.a);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        vj8Var.invalidate();
        this.I8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.j8 = -1;
        this.l8 = 0;
        this.t8 = 25;
        this.E8 = new File(str).length();
        is3 is3Var = Utilities.e;
        zk8 zk8Var = new zk8(this, str, j, i);
        this.H8 = zk8Var;
        is3Var.b(zk8Var);
    }

    public final void w2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.w2():void");
    }

    public final void x(boolean z, boolean z2, float f) {
        if (f != this.x1) {
            this.x1 = f;
            if (this.V4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.x1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + xa7.E0(this.V4.k) + "_" + this.V4.j1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + xa7.E0(this.V4.k) + "_" + this.V4.j1(), this.x1).commit();
                }
            }
            ccf ccfVar = this.J2;
            if (ccfVar != null) {
                ccfVar.u0(this.x1);
            }
            xk8 xk8Var = this.j0;
            if (xk8Var != null) {
                xk8Var.setPlaybackSpeed(this.x1);
            }
        }
        T1(true, z);
        if (z2) {
            this.t0.U(null, null);
        }
    }

    public final int x0() {
        return this.w2.right;
    }

    public final void x1(boolean z) {
        this.p7 = null;
        nm.r(this.r7);
        ecf ecfVar = this.o7;
        if (ecfVar != null) {
            ecfVar.f(this.X, null, null);
        }
        E0();
        int i = 0;
        this.H2 = false;
        xm8 xm8Var = this.Z8;
        if (xm8Var != null && xm8Var.c == 0) {
            this.Z8 = null;
            xm8Var.h();
        }
        ccf ccfVar = this.J2;
        HashMap hashMap = k9;
        xj8 xj8Var = this.B2;
        if (ccfVar != null) {
            n();
            nm.r(this.A2);
            nm.r(xj8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new ql8(S));
                xa7 xa7Var = this.V4;
                if (xa7Var != null) {
                    xa7Var.t3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            nm.r(xj8Var);
            if (this.f3 != null) {
                float n0 = ((float) n0()) / ((float) A0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new ql8(n0));
                xa7 xa7Var2 = this.V4;
                if (xa7Var2 != null) {
                    xa7Var2.t3 = Float.valueOf(n0);
                }
            }
        }
        az3 az3Var = this.Z3;
        if (az3Var != null) {
            az3Var.disable();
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
                tg4.g(e, true);
            }
        }
        nk8 nk8Var = this.C2;
        if (nk8Var != null) {
            try {
                this.i0.removeView(nk8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        l();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof z9f) {
                z9f z9fVar = (z9f) textureView;
                lk4 lk4Var = z9fVar.b;
                if (lk4Var != null) {
                    lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
                }
                z9fVar.a = null;
            }
            this.F2 = null;
        }
        this.f0.e();
        if (this.G2 != null) {
            this.G2 = null;
        }
        if (this.S3) {
            this.S3 = false;
            nm.r(this.k4);
        }
        if (!z && !this.L8 && !this.M8) {
            Z1(false, true);
        }
        uj8 uj8Var = this.a1[0];
        while (true) {
            float[] fArr = uj8Var.n;
            if (i < fArr.length) {
                uj8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                uj8Var.a();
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
        float O = nm.O(24.0f);
        fq0 fq0Var = this.T0;
        Property property = View.ALPHA;
        float f9 = 1.0f;
        float f10 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(fq0Var, property, f));
        fq0 fq0Var2 = this.T0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(fq0Var2, property2, f2));
        mbb mbbVar = this.r5;
        if (mbbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(mbbVar, property, f8));
        }
        if (this.r5 != null) {
            ak8 ak8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ak8Var, property, f7));
        }
        ll3 ll3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ll3Var, property, f3));
        ll3 ll3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(ll3Var2, property2, f4));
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
            y(true);
            zc1 zc1Var = this.Y1.f;
            if (zc1Var.e) {
                zc1Var.m(true);
            }
            zc1 zc1Var2 = this.Z1.f;
            if (zc1Var2.e) {
                zc1Var2.m(true);
            }
            this.Y1.f.l();
            this.Z1.f.l();
        }
    }

    public final void y(boolean z) {
        int i = this.R4;
        if (i >= 0 && i < this.j7.size() && L0()) {
            if (z) {
                c();
            }
            e0().p();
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
                uj8 uj8Var = this.a1[0];
                if (uj8Var.h != 0 && uj8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                uj8Var.f(z3, 0.0f);
                this.a1[0].d(3, false, true);
                if (!z) {
                    u1(this.X4, this.Y4, false, false, (wu6) this.Z4.e, false, 0L);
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
                    tL_message.action = new ibc();
                    tL_message.dialog_id = this.G5;
                    xa7 xa7Var = new xa7(b6f.w0, tL_message, false, false);
                    this.I8 = xa7Var;
                    xa7Var.k.attachPath = new File(og4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.I8.r0 = new daf();
                    daf dafVar = this.I8.r0;
                    dafVar.g = this.l8;
                    dafVar.h = this.m8;
                    this.I8.r0.i = this.n8;
                    daf dafVar2 = this.I8.r0;
                    dafVar2.n = this.t8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        dafVar2.o = uri.getPath();
                    } else {
                        dafVar2.o = uri.getPath();
                    }
                }
                daf dafVar3 = this.I8.r0;
                long j = this.w8;
                dafVar3.a = j;
                long j2 = this.x8;
                dafVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.s8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    dafVar3.b = j + 5000000;
                }
                dafVar3.m = this.q8;
                this.I8.r0.k = this.o8;
                this.I8.r0.l = this.p8;
                this.I8.r0.Y = true;
                this.I8.r0.w = this.s8 * 1000.0f;
                if (!MediaController.x().e0(this.I8, true, true, true)) {
                    this.J8 = true;
                }
                this.M8 = true;
                uj8 uj8Var2 = this.a1[0];
                if (uj8Var2.h != 0 && uj8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                uj8Var2.f(z2, 0.0f);
                this.a1[0].d(0, false, true);
            }
        } else {
            this.J8 = false;
            this.a1[0].d(3, false, true);
            if (i == 2) {
                u1(this.X4, this.Y4, false, false, (wu6) this.Z4.e, false, 0L);
                this.J2.o0(this.c8.getLeftProgress() * this.s8);
            }
        }
        this.i0.invalidate();
    }

    public final void y2(boolean z, boolean z2) {
        float f;
        hi8 hi8Var = this.y;
        nm.r(hi8Var);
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
                nm.i3(hi8Var, 500L);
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
        rj1 rj1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        rj1Var.setAlpha(f);
        rj1 rj1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        rj1Var2.setVisibility(i);
    }

    public final void z() {
        rk8 rk8Var = this.P1;
        Activity activity = this.H;
        hi8 hi8Var = new hi8(this, (byte) 1);
        if (rk8Var.q1) {
            rk8Var.s0(false);
        } else if (rk8Var.P1) {
            rk8Var.c0(true);
        } else if (rk8Var.x0 && rk8Var.w0 != null) {
            rk8Var.n0(null, true);
        } else if (rk8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rk8Var.v1, activity);
            String M0 = ki6.M0(2131746843, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            zeVar.V = ki6.M0(2131751328, null);
            alertDialog$Builder.j(ki6.M0(2131747145, null), new s15(hi8Var, (byte) 21));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            c2(alertDialog$Builder);
        } else {
            hi8Var.run();
        }
    }

    public final int z0(int i) {
        wie wieVar = this.z2;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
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
        rj1 rj1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(rj1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new ok8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
