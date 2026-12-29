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
public class PhotoViewer implements ax7, j05, i05, lc4 {
    public static Drawable[] m9;
    public static final Paint n9 = new Paint(2);
    public static final HashMap o9 = new HashMap();
    public static DecelerateInterpolator p9;
    public static Paint q9;
    public static final Property r9;
    public static volatile PhotoViewer s9;
    public static volatile PhotoViewer t9;
    public zi2 A0;
    public final boolean[] A1;
    public final jl8 A2;
    public ImageView A3;
    public d88 A4;
    public um8 A5;
    public float A6;
    public o41 A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final pl8 B2;
    public final ImageView[] B3;
    public d88 B4;
    public long B5;
    public float B6;
    public int B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public fm8 C2;
    public boolean C3;
    public d88 C4;
    public boolean C5;
    public float C6;
    public final y73 C7;
    public float C8;
    public j8 D0;
    public fef D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public boolean D7;
    public float D8;
    public r6 E0;
    public e9a E1;
    public AnimatorSet E2;
    public boolean E3;
    public ImageReceiver E4;
    public byte E5;
    public float E6;
    public CharSequence E7;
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
    public li8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public ek0 G4;
    public long G5;
    public float G6;
    public ValueAnimator G7;
    public long G8;
    public Activity H;
    public r7 H0;
    public final s53 H1;
    public boolean H2;
    public ImageView H3;
    public ek0 H4;
    public af9 H5;
    public float H6;
    public TLRPC.Document H7;
    public long H8;
    public ContextThemeWrapper I;
    public r7 I0;
    public s53 I1;
    public an8 I2;
    public boolean I3;
    public ek0 I4;
    public String I5;
    public float I6;
    public TLRPC.Document I7;
    public long I8;
    public y30 J;
    public a8 J0;
    public s53 J1;
    public yff J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public boolean J7;
    public long J8;
    public ImageView K;
    public q30 K0;
    public tv6 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public boolean K7;
    public float K8;
    public Drawable L;
    public mme L0;
    public tv6 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public defpackage.d L7;
    public rm8 L8;
    public um0 M;
    public mme M0;
    public cj8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public final float[] M7;
    public dc7 M8;
    public boolean N;
    public yi2 N0;
    public AnimatorSet N1;
    public float N2;
    public boolean N3;
    public boolean N4;
    public int N5;
    public boolean N6;
    public final float[] N7;
    public boolean N8;
    public boolean O;
    public final HashMap O0;
    public o46 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public ObjectAnimator O7;
    public boolean O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public jm8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public byte P7;
    public boolean P8;
    public en8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    public zia Q7;
    public boolean Q8;
    public dn8 R;
    public CheckBox R0;
    public im8 R1;
    public float R2;
    public long R3;
    public int R4;
    public final boolean[] R5;
    public boolean R6;
    public float R7;
    public String R8;
    public boolean S;
    public CounterView S0;
    public boolean S1;
    public float S2;
    public boolean S3;
    public int S4;
    public boolean S5;
    public boolean S6;
    public float S7;
    public final sn S8;
    public boolean T;
    public fq0 T0;
    public ze T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public final zj8 T7;
    public sn[] T8;
    public ll8 U;
    public FrameLayout U0;
    public ym8 U1;
    public int U2;
    public boolean U3;
    public boolean U4;
    public boolean U5;
    public boolean U6;
    private Path U7;
    public RectF U8;
    public boolean V;
    public FrameLayout V0;
    public FrameLayout V1;
    public yff V2;
    public long V3;
    public dc7 V4;
    public boolean V5;
    public byte V6;
    public Paint V7;
    public RectF V8;
    public Paint W;
    public ml3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Paint W7;
    public Matrix W8;
    public int X;
    public uf5 X0;
    public km8 X1;
    public boolean X2;
    public gl8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public LinearGradient X7;
    public float[] X8;
    public int Y;
    public gc2 Y0;
    public ql8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public LinearGradient Y7;
    public RenderNode Y8;
    public int Z;
    public TextView Z0;
    public rl8 Z1;
    public boolean Z2;
    public bz3 Z3;
    public final bg2 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public Matrix Z7;
    public RenderNode Z8;
    public final fo0 a = new fo0(0, this, i63.h, 380, false);
    public float a0;
    public final ml8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public ntb a5;
    public float a6;
    public final ArrayList a7;
    public Matrix a8;
    public final epb a9;
    public final boolean b;
    public xk8 b0;
    public sj1 b1;
    public tx5 b2;
    public boolean b3;
    public byte b4;
    public au5 b5;
    public float b6;
    public final SparseArray[] b7;
    public final int[] b8;
    public final sp6 b9;
    public int c;
    public kn0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public au5 c5;
    public float c6;
    public final ArrayList c7;
    public hn8 c8;
    public boolean c9;
    public fn8 d;
    public oi9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final gd2 d4;
    public n8a d5;
    public float d6;
    public final ArrayList d7;
    public gc2 d8;
    public po8 d9;
    public boolean e;
    public oi9 e0;
    public ImageView e1;
    public w22 e2;
    public String e3;
    public final VideoFramesRewinder e4;
    public final String[] e5;
    public float e6;
    public final ArrayList e7;
    public RadialProgressView e8;
    public float e9;
    public boolean f;
    public tn0 f0;
    public ImageView f1;
    public d96 f2;
    public String f3;
    public final am8 f4;
    public gn8 f5;
    public float f6;
    public final ArrayList f7;
    public FrameLayout f8;
    public boolean f9;
    public xn0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final w30 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public nl8 g8;
    public boolean g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public qr7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public TextView h8;
    public final RectF h9;
    public bn8 i0;
    public c7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public AnimatorSet i8;
    public boolean i9;
    public pm8 j0;
    public sg6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public long j8;
    public boolean j9;
    public w k0;
    public ol8 k1;
    public boolean k2;
    public boolean k3;
    public final pl8 k4;
    public TL_iv.PageBlock k5;
    public float k6;
    public au5 k7;
    public long k8;
    public final pk8 k9;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public ln8 l3;
    public final pl8 l4;
    public cu5 l5;
    public float l6;
    public x l7;
    public long l8;
    public final il8 l9;
    public a6 m0;
    public ArrayList m1;
    public boolean m2;
    public String m3;
    public final float[][] m4;
    public boolean m5;
    public float m6;
    public cn8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public sdf n1;
    public rn n2;
    public ValueAnimator n3;
    public yv1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public an5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public bgf o7;
    public int o8;
    public TextView p0;
    public mk5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public int p8;
    public TextView q0;
    public ove q1;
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
    public bwa r3;
    public Runnable r4;
    public fdb r5;
    public AnimatorSet r6;
    public final zj8 r7;
    public volatile int r8;
    public boolean s;
    public r7 s0;
    public kn8 s1;
    public ou5 s2;
    public ImageView s3;
    public gn8 s4;
    public mn8 s5;
    public AnimatorSet s6;
    public a8 s7;
    public volatile int s8;
    public r7 t0;
    public n82 t1;
    public boolean t2;
    public igf t3;
    public gn8 t4;
    public ArrayList t5;
    public k05 t6;
    public tf6 t7;
    public volatile int t8;
    public a8 u0;
    public ImageReceiver u1;
    public vj7 u2;
    public ub u3;
    public boolean u4;
    public sl8 u5;
    public boolean u6;
    public a8 u7;
    public volatile int u8;
    public v7 v0;
    public boolean v1;
    public boolean v2;
    public bm8 v3;
    public boolean v4;
    public um8 v5;
    public final DecelerateInterpolator v6;
    public odf v7;
    public volatile int v8;
    public int w;
    public a8 w0;
    public final zj8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public j8 w7;
    public float w8;
    public AnimatorSet x;
    public a8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final zj8 x4;
    public um8 x5;
    public float x6;
    public j8 x7;
    public int x8;
    public final zj8 y;
    public j8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public um8 y5;
    public float y6;
    public final cp y7;
    public volatile boolean y8;
    public a8 z0;
    public final GradientDrawable[] z1;
    public ule z2;
    public qo8 z3;
    public String z4;
    public um8 z5;
    public float z6;
    public d96 z7;
    public volatile boolean z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public oc8 d;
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
            d96 d96Var = photoViewer.z7;
            if (d96Var != null) {
                d96Var.b(!this.e);
            }
            d96 d96Var2 = photoViewer.f2;
            if (d96Var2 != null) {
                d96Var2.b(!this.e);
            }
            w22 w22Var = photoViewer.e2;
            if (w22Var != null) {
                boolean z2 = this.e;
                w22Var.K1.u();
                if (w22Var.w4 != z2) {
                    w22Var.w4 = z2;
                    k22 k22Var = w22Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                    if (k22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !w22Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                c72 c72Var = chatAttachAlertPhotoLayout.h0;
                                if (c72Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(c72Var.isFrontface());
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
            oc8 oc8Var;
            gn8 gn8Var;
            Drawable[] drawableArr = PhotoViewer.m9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !nm.S1() && (gn8Var = photoViewer.f5) != null && gn8Var.m != null) {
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
            if (getAlpha() != 0 && (oc8Var = this.d) != null) {
                nm.h3(oc8Var);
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
                int d = (int) y69.d(1.0f, this.n, nm.M(5.0f), (int) rectF.centerY());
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
                accessibilityNodeInfo.setContentDescription(fj6.G(i, "PhotosSelected", new Object[0]));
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
            r9 = new wk8();
        } else {
            r9 = new ry1(Float.class, "progress", (byte) 2);
        }
        s9 = null;
        t9 = null;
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
        this.y = new zj8(this, (byte) 24);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new oi9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new ml8[3];
        this.w1 = new zj8(this, (byte) 25);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new jl8(this);
        this.B2 = new pl8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new gd2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new am8(this, videoFramesRewinder);
        this.g4 = new w30(this);
        this.k4 = new pl8(this, (byte) 1);
        this.l4 = new pl8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new zj8(this, (byte) 26);
        this.D4 = new ImageReceiver(null);
        this.E4 = new tm(this, (byte) 5);
        this.F4 = new ImageReceiver(null);
        this.G4 = new ek0(1, new zj8(this, (byte) 27));
        this.H4 = new ek0(1, new zj8(this, (byte) 27));
        this.I4 = new ek0(1, new zj8(this, (byte) 27));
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
        this.r7 = new zj8(this, (byte) 28);
        this.y7 = new cp(new int[]{ex7.r, ex7.s, ex7.Y, ex7.X, ex7.k3});
        this.C7 = new y73();
        this.M7 = new float[]{1.0f};
        this.N7 = new float[]{1.0f};
        this.T7 = new zj8(this, (byte) 29);
        this.b8 = new int[2];
        this.j8 = -1L;
        this.k8 = -1L;
        this.l8 = -1L;
        this.n8 = -1;
        this.S8 = new sn(new zj8(this, (byte) 27), 180L, i63.g);
        this.a9 = new Object();
        this.b9 = new sp6();
        this.h9 = new RectF();
        this.k9 = new pk8(this, (byte) 0);
        this.l9 = new il8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.E4.R(3);
    }

    public static Bitmap D(Bitmap bitmap, tv6 tv6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = tv6Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (tv6Var.e * f), (int) (tv6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && tv6Var.l) {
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
            matrix.postRotate(tv6Var.d + i8);
            matrix.postTranslate(tv6Var.a * f, tv6Var.b * f2);
            float f3 = tv6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            ug4.g(th, true);
            return null;
        }
    }

    public static boolean D0() {
        if (s9 != null) {
            return true;
        }
        return false;
    }

    public static boolean O0(dc7 dc7Var) {
        if (s9 != null && !s9.E3 && s9.e && dc7Var != null && s9.V4 != null && s9.V4.j1() == dc7Var.j1() && dc7.E0(s9.V4.k) == dc7.E0(dc7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(dc7 dc7Var) {
        if (t9 != null && dc7Var != null && t9.V4 != null && t9.V4.j1() == dc7Var.j1() && dc7.E0(t9.V4.k) == dc7.E0(dc7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean Q0(dc7 dc7Var) {
        boolean z;
        if (s9 != null && !s9.E3 && s9.e && !s9.u4 && dc7Var != null) {
            dc7 dc7Var2 = s9.V4;
            if (dc7Var2 == null && s9.d != null) {
                dc7Var2 = s9.d.V();
            }
            if (dc7Var2 != null && dc7Var2.j1() == dc7Var.j1() && dc7.E0(dc7Var2.k) == dc7.E0(dc7Var.k)) {
                z = true;
                if (z && t9 != null) {
                    if (t9.e && !t9.u4 && dc7Var != null && t9.V4 != null && t9.V4.j1() == dc7Var.j1() && dc7.E0(t9.V4.k) == dc7.E0(dc7Var.k)) {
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

    public static boolean R0(ntb ntbVar) {
        if (s9 != null && s9.e && !s9.u4 && ntbVar != null && s9.a5 != null && ntbVar.id == s9.a5.id) {
            return true;
        }
        return false;
    }

    public static boolean S0(String str) {
        if (s9 != null && s9.e && !s9.u4 && str != null && str.equals(s9.g5)) {
            return true;
        }
        return false;
    }

    public static int T(uv6 uv6Var) {
        if (uv6Var.d()) {
            return nm.b1(false);
        }
        return 512;
    }

    public static boolean T0(TLRPC.FileLocation fileLocation) {
        if (s9 != null && s9.e && !s9.u4 && fileLocation != null) {
            if (s9.b5 == null || fileLocation.local_id != s9.b5.f.local_id || fileLocation.volume_id != s9.b5.f.volume_id || fileLocation.dc_id != s9.b5.a) {
                if (s9.c5 != null && fileLocation.local_id == s9.c5.f.local_id && fileLocation.volume_id == s9.c5.f.volume_id && fileLocation.dc_id == s9.c5.a) {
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
        if (Build.VERSION.SDK_INT >= 31 && apa.o() >= 2 && !nm.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(dc7 dc7Var) {
        if (dc7Var != null && dc7.Z4(dc7Var.k)) {
            if (dc7Var.z0 || dc7Var.y0 || dc7Var.P2(true) || (dc7Var.B() && apa.v0)) {
                boolean z = apa.a;
                if (tuh.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String p0(au5 au5Var) {
        if (au5Var != null && au5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer s0() {
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2 = s9;
        if (photoViewer2 == null) {
            synchronized (PhotoViewer.class) {
                photoViewer = s9;
                if (photoViewer == null) {
                    photoViewer = new PhotoViewer();
                    s9 = photoViewer;
                }
            }
            return photoViewer;
        }
        return photoViewer2;
    }

    public static CharSequence t1(dc7 dc7Var) {
        if (dc7Var.k == null) {
            return "";
        }
        Spannable Q5 = dc7.Q5(oz3.m(new SpannableStringBuilder(dc7Var.k.translatedText.text), yle.i2.getFontMetricsInt(), false, null, 0), dc7Var.k.translatedText.entities, yle.i2.getFontMetricsInt(), false);
        if (dc7.N(Q5)) {
            try {
                nm.c(Q5, 5, false, true);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        dc7.h(dc7Var.c4(), Q5, true, 0, 0, true);
        dc7.b(Q5, dc7Var.k.translatedText.entities, dc7Var.c4(), true, true, true, 0);
        if (dc7.Z4(dc7Var.k)) {
            dc7.h(dc7Var.c4(), Q5, true, 3, (int) dc7Var.P0(), false);
        } else if (dc7Var.W3() || dc7.f5(dc7Var.k)) {
            dc7.h(dc7Var.c4(), Q5, true, 4, (int) dc7Var.P0(), false);
        }
        return Q5;
    }

    public static String y0() {
        File B = pg4.B(4);
        return new File(B, apa.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.A(boolean, boolean):void");
    }

    public final long A0() {
        pm8 pm8Var = this.j0;
        if (pm8Var != null && pm8Var.y) {
            return pm8Var.getVideoDuration();
        }
        yff yffVar = this.J2;
        if (yffVar == null) {
            return 0L;
        }
        return yffVar.U();
    }

    public final float A1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int j0 = j0(this.w4);
            if (j0 == 0) {
                j0 = nm.q.x;
            }
            float h = oq1.h(20.0f, j0, 1) / j0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof bw6) {
                        bw6 bw6Var = (bw6) obj;
                        if ((bw6Var.J / 90) % 2 != 0) {
                            p = bw6Var.G;
                            n = bw6Var.F;
                        } else {
                            p = bw6Var.F;
                            n = bw6Var.G;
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
        po8 po8Var = this.d9;
        if (z) {
            po8Var.a(new ao0((byte) 21));
            nm.h3(new zj8(this, (byte) 17));
            return;
        }
        po8Var.a(new fk8(this, (byte) 3));
    }

    public final int B0() {
        int measuredHeight;
        int h0 = h0();
        bn8 bn8Var = this.i0;
        if (bn8Var != null && (measuredHeight = bn8Var.getMeasuredHeight()) > 0) {
            return Math.min(h0, measuredHeight);
        }
        return h0;
    }

    public final void B1() {
        if (!K0()) {
            dc7 dc7Var = this.V4;
            if (dc7Var == null || !dc7Var.E4()) {
                pl8 pl8Var = this.B2;
                nm.r(pl8Var);
                nm.i3(pl8Var, 3000L);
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
                kn8 kn8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(kn8Var, property, f3));
                kn8 kn8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -nm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(kn8Var2, property2, f4));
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
                    this.F1.addListener(new yl8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            kn8 kn8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            kn8Var3.setAlpha(f);
            kn8 kn8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -nm.M(10.0f);
            }
            kn8Var4.setTranslationY(f2);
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
        li8 li8Var = new li8(this.I, this.z2);
        this.G1 = li8Var;
        li8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.f8) - 1, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new vk8(this));
    }

    public final boolean C0() {
        if (b0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void C1(long j) {
        ic9 x;
        bg2 bg2Var = this.Z4;
        ArrayList arrayList = (ArrayList) bg2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wdf wdfVar = (wdf) ((ArrayList) bg2Var.f).get(i);
                if (wdfVar.a == 0 && (wdfVar.b & 1) != 0) {
                    View view = wdfVar.I;
                    if ((view instanceof cg0) && (x = ((cg0) view).getImageReceiver().x()) != null) {
                        long j2 = this.A8;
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
        yff yffVar;
        yff yffVar2;
        if (this.J2 == null) {
            pm8 pm8Var = this.j0;
            if (pm8Var != null && pm8Var.y) {
                z = pm8Var.K;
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
                if (Math.abs(this.g8.getProgress() - this.g8.getRightProgress()) < 0.01f || ((yffVar2 = this.J2) != null && yffVar2.S() == this.J2.U())) {
                    E1(this.g8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.g8.getRightProgress()) < 0.01f || ((yffVar = this.J2) != null && yffVar.S() == this.J2.U())) {
                    E1(0.0f);
                }
                B1();
            }
            s1();
        }
        this.i0.invalidate();
    }

    public final void D1(long j) {
        pm8 pm8Var = this.j0;
        if (pm8Var != null && pm8Var.y) {
            pm8Var.h(j);
        } else {
            yff yffVar = this.J2;
            if (yffVar != null) {
                yffVar.o0(j);
            }
        }
        S2();
    }

    public final void D2() {
        View view = this.W3;
        if (view != null) {
            ml8 ml8Var = this.a1[0];
            int i = ml8Var.h;
            if (ml8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(fj6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(fj6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(fj6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(fj6.M0(2131754926, "AccActionPause"));
                }
                this.W3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void E() {
        tv6 tv6Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            tv6Var = new tv6();
            tv6Var.k = this.H1.i;
        } else {
            tv6Var = (tv6) this.Z4.d;
        }
        tv6 tv6Var2 = tv6Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        fdb fdbVar = this.r5;
        if (fdbVar != null && fdbVar.getSourceBitmap() != null) {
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
        im8 im8Var = new im8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, tv6Var2);
        this.R1 = im8Var;
        im8Var.s.setOnClickListener(new yj8(this, (byte) 6));
        this.R1.w.setOnClickListener(new yj8(this, (byte) 7));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, euh.c(-1.0f, -1));
        this.S1 = false;
    }

    public final void E0() {
        if (this.g9) {
            this.g9 = false;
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
        yff yffVar = this.J2;
        if (yffVar != null) {
            yffVar.o0(f * ((float) yffVar.U()));
            return;
        }
        pm8 pm8Var = this.j0;
        if (pm8Var != null) {
            pm8Var.h(f * pm8Var.getVideoDuration());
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
            en8 en8Var = this.Q;
            ValueAnimator valueAnimator = en8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                en8Var.n = null;
            }
            en8Var.r = f;
            en8Var.c[0].setRightPadding((int) f);
            en8Var.d.setRightPadding(f);
        }
    }

    public final void F() {
        int p;
        int n;
        tv6 tv6Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                udf udfVar = (udf) textureView;
                p = udfVar.getVideoWidth();
                n = udfVar.getVideoHeight();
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
            bg2 bg2Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                tv6Var = new tv6();
                tv6Var.k = this.H1.i;
            } else {
                tv6Var = (tv6) bg2Var.d;
            }
            tv6 tv6Var2 = tv6Var;
            o46 o46Var = new o46(this.k0, false, new fk8(this, (byte) 2));
            o46Var.f = true;
            o46Var.g = true;
            this.O1 = o46Var;
            if (this.w4 == 3) {
                z = false;
            }
            o46Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            jm8 jm8Var = new jm8(this, activity, activity, i2, bitmap2, m, this.E4.Y, (ArrayList) bg2Var.f, tv6Var2, new zj8(this, (byte) 15), this.z2);
            this.P1 = jm8Var;
            in0 c = this.c0.c(jm8Var.G0, null, false);
            c.q(awg.i(this.z2));
            jm8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), euh.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new zj8(this, (byte) 16));
            this.P1.getCancelView().setOnClickListener(new yj8(this, (byte) 10));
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
        if (this.I8 > 1048576000) {
            return this.n8 - 1;
        }
        SharedPreferences g1 = mk7.g1();
        int i2 = this.n8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = g1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        bu3 q = bu3.q(this.X);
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
        if (this.D7) {
            charSequence = this.E7;
        } else if (obj instanceof bw6) {
            charSequence = ((bw6) obj).a;
        } else if (!(obj instanceof ntb) && (obj instanceof fw6)) {
            charSequence = ((fw6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(nn.cloneSpans(charSequence, 3));
        }
        ox3 editText = d0().f.getEditText();
        yv1 yv1Var = this.n4;
        if (yv1Var != null && ((encryptedChat = yv1Var.h) == null || nm.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(nm.M(36.0f) * f3);
            this.X0.setAlpha(f);
            uf5 uf5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            uf5Var.setVisibility(i2);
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
                ml3 ml3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                ml3Var.setVisibility(i4);
                this.W0.setAlpha(f3);
                this.W0.setTranslationY(nm.M(36.0f) * f);
            }
        }
    }

    public final void G0() {
        li8 li8Var = this.G1;
        if (li8Var != null) {
            li8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            z53 z53Var = this.G1.b;
            z53Var.q();
            CropAreaView cropAreaView2 = z53Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        ydf ydfVar;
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
        tv6 tv6Var;
        tv6 tv6Var2;
        bxb bxbVar;
        int i3;
        yv1 yv1Var;
        ou5 ou5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!L0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (ou5Var = this.s2) != null) {
                    TLObject tLObject = ou5Var.a;
                    if (tLObject instanceof k2d) {
                        k2d k2dVar = (k2d) tLObject;
                        String str3 = k2dVar.first_name;
                        long j2 = k2dVar.id;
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
                    sd0 sd0Var = new sd0((ule) null);
                    view.e = new Path();
                    sd0Var.p(t9f.h(t9f.w0).f());
                    imageReceiver.S(t9f.h(t9f.w0).f(), sd0Var, null);
                    imageReceiver2.S(t9f.h(t9f.w0).f(), sd0Var, null);
                    Drawable drawable = context.getDrawable(2131232071);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    bn8 bn8Var = this.i0;
                    li8 li8Var = this.G1;
                    sd0Var.n(tLObject2);
                    imageReceiver.S(tLObject2, sd0Var, null);
                    view.c = bn8Var;
                    view.d = li8Var;
                    zeVar.Z = view;
                    if (this.s2.c == 1) {
                        if (t9f.h(this.X).n == j) {
                            zeVar.X = nm.X2(fj6.M0(2131745022, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            zeVar.X = nm.X2(fj6.a0(null, null, 2131745023, str2, str2));
                        }
                        if (this.K4) {
                            M0 = fj6.M0(2131745020, "SetVideo");
                        } else {
                            M0 = fj6.M0(2131745042, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            zeVar.X = nm.X2(fj6.a0(null, null, 2131743811, str2));
                        } else {
                            zeVar.X = nm.X2(fj6.a0(null, null, 2131743822, str2));
                        }
                        M0 = fj6.M0(2131743820, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), new s98((byte) 9));
                    alertDialog$Builder.j(str4, new re() {
                        @Override
                        public final void u(ze zeVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.m9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    zeVar.M = yle.Yg;
                    zeVar.U0 = true;
                    zeVar.k(so2.p(-15461356, 204));
                    zeVar.show();
                    zeVar.p(yle.v0(null, yle.Wg, false));
                    zeVar.setOnDismissListener(new bj3(this, (byte) 1));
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
                            ug4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (yv1Var = this.n4) != null) {
                bxb bxbVar2 = yv1Var.e;
                if (yv1Var.i() != null || ((qe2.T(bxbVar2) && bxbVar2.megagroup) || !qe2.T(bxbVar2))) {
                    mk7.w1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            ydf m0 = m0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof uv6) {
                    ((uv6) obj).s = m0;
                }
            }
            yv1 yv1Var2 = this.n4;
            if (yv1Var2 != null && (bxbVar = yv1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && m0 == null) {
                    if (!qe2.p(bxbVar)) {
                        mob.w(null, 2131749201, new v41(this.i0, this.z2), null);
                        return;
                    }
                } else if (!qe2.u(bxbVar)) {
                    mob.w(null, 2131749197, new v41(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (m0 != null) {
                long j3 = ((float) m0.q) * 0.9f;
                if ((j3 > 2097152000 && !t9f.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        w22 w22Var = this.e2;
                        new kb6(6, t9f.w0, null, w22Var.b.getContext(), w22Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
                    if (obj2 instanceof bw6) {
                        bw6 bw6Var = (bw6) obj2;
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
                        fdb fdbVar = this.r5;
                        if (fdbVar != null && fdbVar.m0 && fdbVar.getSourceBitmap() != null) {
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
                                c = 4;
                                f3 = nm.V1(this.d6, this.h6, this.n6);
                                f4 = nm.V1(this.a6, this.f6, this.n6);
                                f5 = nm.V1(this.Z5, this.e6, this.n6);
                            } else {
                                f = 2.0f;
                                c = 4;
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
                            s53 s53Var = this.H1;
                            int i4 = s53Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = s53Var.j;
                            float f13 = s53Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            bg2 bg2Var = this.Z4;
                            if (i5 == 1 || s53Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    tv6 tv6Var3 = (tv6) bg2Var.d;
                                    if (tv6Var3 != null && tv6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    an8 an8Var = this.I2;
                                    if (an8Var != null) {
                                        an8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                tv6 tv6Var4 = (tv6) bg2Var.d;
                                if (tv6Var4 != null) {
                                    f7 = tv6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f16 / min) / sh4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(s53Var.d * 1.0f, s53Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(mob.C(s53Var.b, f14, min, 1.0f), mob.C(s53Var.c, f15, min, 1.0f));
                                float f18 = s53Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (tv6Var2 = (tv6) bg2Var.d) != null && tv6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, sh4.h(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = bw6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                wdf a = ((wdf) obj3).a();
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
                                fArr[c] = f21;
                                fArr[5] = f22;
                                fArr[6] = f19;
                                fArr[7] = f22;
                                matrix.mapPoints(fArr);
                                String str6 = str5;
                                float f23 = M2;
                                a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / f23;
                                float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / f23;
                                a.g = sqrt;
                                a.c = (((fArr[0] + fArr[c]) / f) / f23) - (a.f / f);
                                a.d = (((fArr[1] + fArr[5]) / f) / f23) - (sqrt / f);
                                a.v = 1.0f;
                                a.A = true;
                                if (bw6Var.w && (tv6Var = bw6Var.A) != null) {
                                    a.e = (float) (a.e - ((tv6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = dc7.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            ydf ydfVar2 = new ydf();
                            ydfVar2.J = true;
                            ydfVar2.k = 512;
                            ydfVar2.h = 512;
                            ydfVar2.l = 512;
                            ydfVar2.i = 512;
                            ydfVar2.H = arrayList;
                            long k = Utilities.k(bw6Var.t, 2999L, 800L);
                            ydfVar2.r = k;
                            ydfVar2.w = k;
                            ydfVar2.m = 200000;
                            ydfVar2.n = 30;
                            z5 = true;
                            ydfVar2.O = true;
                            ydfVar2.q = 262144L;
                            ydfVar = ydfVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            ydfVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = zt5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        pg4.I(t9f.w0);
                        String file = pg4.M(W, "webp", z5, z5).toString();
                        if (ydfVar != null) {
                            ydfVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && oz3.g(str7) != null) {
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
                        oy2 e = oy2.e();
                        fdb fdbVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        ul8 ul8Var = new ul8(this, file, ydfVar, bw6Var, z, i, i2, z3);
                        ly2 ly2Var = e.U;
                        Activity X = nm.X(fdbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(ul8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = ydfVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new y73(), 0);
                            nm.r(ly2Var);
                            nm.i3(ly2Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 4;
                this.d.L(this.R4, m0, z, i, i2, z3);
            } else {
                b = 4;
                this.d.c(m0);
            }
            if (this.S) {
                if (this.T) {
                    nm.i3(new pk8(this, b), 200L);
                } else {
                    A(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        dc7 dc7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (dc7Var = (dc7) arrayList.get(this.S4)) != null) {
            if (this.p5 && (message = dc7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, h2f.E0())) {
                K1(dc7Var, t1(dc7Var), false, true);
            } else {
                K1(dc7Var, dc7Var.z, this.p5, true);
            }
        }
    }

    public final void H() {
        ln8 ln8Var = new ln8(this.i0.getContext(), this);
        this.l3 = ln8Var;
        this.i0.addView(ln8Var, euh.e(-1, 48, 83));
        nk4 nk4Var = new nk4(this);
        zl8 zl8Var = new zl8(this, nk4Var);
        ub ubVar = new ub((byte) 28, this.i0.getContext(), this);
        this.u3 = ubVar;
        ubVar.setAccessibilityDelegate(zl8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, euh.c(-1.0f, -1));
        igf igfVar = new igf(this.u3);
        this.t3 = igfVar;
        igfVar.z = nm.M(2.0f);
        igf igfVar2 = this.t3;
        igfVar2.k = 872415231;
        igfVar2.l = 872415231;
        igfVar2.m = -1;
        igfVar2.n = -1;
        igfVar2.A = 1509949439;
        igfVar2.j = nk4Var;
        bm8 bm8Var = new bm8(this, this.i0.getContext(), new gk8(this));
        this.v3 = bm8Var;
        bm8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, euh.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        bwa bwaVar = new bwa(this.i0.getContext());
        this.r3 = bwaVar;
        bwaVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, euh.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232267);
        this.s3.setContentDescription(fj6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(yle.d0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, euh.e(48, 48, 53));
        this.s3.setOnClickListener(new ok8(this, (byte) 8));
    }

    public final void H0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.H0(int):void");
    }

    public final void H1(ou5 ou5Var) {
        String str;
        int i;
        k2d k2dVar;
        this.s2 = ou5Var;
        if (this.g2 == 1) {
            if (V2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (ou5Var != null && (k2dVar = ou5Var.b) != null && ou5Var.c == 1 && this.s2.d) {
                boolean z = ou5Var.e;
                li8 li8Var = this.G1;
                String str2 = k2dVar.first_name;
                if (z) {
                    li8Var.setSubtitle(fj6.a0(null, null, 2131745035, str2));
                } else {
                    li8Var.setSubtitle(fj6.a0(null, null, 2131745036, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (ou5Var != null) {
            if (ou5Var.c == 2) {
                if (ou5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743812;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743823;
                }
                Y1(fj6.M0(i, str));
            }
            if (ou5Var.e) {
                this.h8.setText(fj6.M0(2131745058, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = yle.ig;
        int z0 = z0(i);
        ml3 ml3Var = this.W0;
        if (ml3Var != null) {
            ml3Var.k();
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
        gc2 gc2Var = this.Y0;
        if (gc2Var != null) {
            ((TextView) gc2Var.b).setTextColor(z0);
        }
        gc2 gc2Var2 = this.d8;
        if (gc2Var2 != null) {
            ((TextView) gc2Var2.b).setTextColor(z0);
        }
        jm8 jm8Var = this.P1;
        if (jm8Var != null) {
            jm8Var.updateColors();
        }
        cj8 cj8Var = this.M1;
        if (cj8Var != null) {
            ImageView imageView6 = cj8Var.F0;
            ImageView imageView7 = cj8Var.E0;
            ImageView imageView8 = cj8Var.D0;
            ule uleVar = cj8Var.M0;
            TextView textView = cj8Var.k0;
            if (textView != null) {
                textView.setTextColor(yle.u0(i, uleVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(yle.u0(i, uleVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(yle.u0(i, uleVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(yle.u0(i, uleVar), mode));
            }
            cj8Var.e();
        }
        ql8 ql8Var = this.Y1;
        if (ql8Var != null) {
            ql8Var.H(this.z2);
        }
        rl8 rl8Var = this.Z1;
        if (rl8Var != null) {
            rl8Var.H(this.z2);
        }
        nl8 nl8Var = this.g8;
        if (nl8Var != null) {
            nl8Var.invalidate();
        }
        kn8 kn8Var = this.s1;
        if (kn8Var != null) {
            int childCount = kn8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof pj8) {
                    ((pj8) childAt).c.b(yle.Q9, yle.R9, yle.P9);
                }
            }
        }
        gl8 gl8Var = this.X3;
        if (gl8Var != null) {
            gl8Var.N0(true);
        }
    }

    public final void I(dw6 dw6Var) {
        yn0 yn0Var;
        if (this.F2 == null) {
            fm8 fm8Var = new fm8((byte) 0, this.H, this);
            this.C2 = fm8Var;
            fm8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, euh.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                udf udfVar = new udf(this.J2, this.H);
                this.f0.e();
                tn0 tn0Var = this.f0;
                udfVar.s = tn0Var;
                mk4 mk4Var = udfVar.b;
                if (mk4Var != null && (yn0Var = mk4Var.M) != null) {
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
                if (dw6Var != null) {
                    udfVar.setDelegate(new lk8(dw6Var, (byte) 0));
                }
                this.F2 = udfVar;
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
                this.C2.addView(this.F2, euh.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, euh.e(-1, -1, 17));
            }
            an8 an8Var = new an8(this.H, this);
            this.I2 = an8Var;
            an8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, euh.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, euh.e(-1, -1, 17));
            }
        }
    }

    public final void I0() {
        fdb fdbVar = this.r5;
        if (fdbVar == null || !fdbVar.c0) {
            oi9 oi9Var = this.d0;
            if (oi9Var != null) {
                Iterator it = oi9Var.iterator();
                while (it.hasNext()) {
                    gn0 gn0Var = ((in0) it.next()).k0;
                    if (gn0Var != null) {
                        gn0Var.h = true;
                    }
                }
            }
            oi9 oi9Var2 = this.e0;
            if (oi9Var2 != null) {
                Iterator it2 = oi9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            ql8 ql8Var = this.Y1;
            if (ql8Var != null) {
                ql8Var.m();
            }
            rl8 rl8Var = this.Z1;
            if (rl8Var != null) {
                rl8Var.m();
            }
            um8 um8Var = this.v5;
            if (um8Var != null) {
                um8Var.invalidate();
            }
            um8 um8Var2 = this.x5;
            if (um8Var2 != null) {
                um8Var2.invalidate();
            }
            um8 um8Var3 = this.y5;
            if (um8Var3 != null) {
                um8Var3.invalidate();
            }
            um8 um8Var4 = this.z5;
            if (um8Var4 != null) {
                um8Var4.invalidate();
            }
            um8 um8Var5 = this.A5;
            if (um8Var5 != null) {
                um8Var5.invalidate();
            }
            nl8 nl8Var = this.g8;
            if (nl8Var != null && nl8Var.u0) {
                nl8Var.invalidate();
            }
            bn8 bn8Var = this.i0;
            if (bn8Var != null) {
                bn8Var.invalidate();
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
        bn8 bn8Var;
        int i;
        if (this.g2 != 1 && (bn8Var = this.i0) != null) {
            if (!z) {
                if (bn8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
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
        this.r6.setInterpolator(i63.f);
        this.r6.addListener(new yl8(this, (byte) 0));
        this.r6.start();
        x53 x53Var = this.G1.b.P;
        if (x53Var != null) {
            z = x53Var.j;
        }
        return !z;
    }

    public final void J0() {
        po8 po8Var = this.d9;
        if (po8Var != null) {
            po8Var.e();
        }
    }

    public final void J1() {
        udf udfVar;
        udf udfVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((udfVar2 = (udf) this.F2) != null && udfVar2.getVideoWidth() > 0 && udfVar2.getVideoHeight() > 0)) {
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
                    li8 li8Var = this.G1;
                    if (this.v1) {
                        udfVar = (udf) this.F2;
                    } else {
                        udfVar = null;
                    }
                    li8Var.b(bitmap, i2, false, false, this.H1, udfVar, (tv6) this.Z4.d);
                }
            }
        }
    }

    public final void J2() {
        boolean z;
        boolean z2;
        boolean z3;
        j8 j8Var = this.w7;
        if (j8Var != null && (j8Var.getParent() instanceof ViewGroup)) {
            boolean y = this.s0.y(126);
            ViewGroup viewGroup = (ViewGroup) this.w7.getParent();
            boolean z4 = true;
            int indexOfChild = viewGroup.indexOfChild(this.w7) - 1;
            while (true) {
                if (indexOfChild >= 0) {
                    View childAt = viewGroup.getChildAt(indexOfChild);
                    if (childAt.getVisibility() != 0) {
                        indexOfChild--;
                    } else {
                        z = !(childAt instanceof j8);
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            int indexOfChild2 = viewGroup.indexOfChild(this.x7) + 1;
            while (true) {
                if (indexOfChild2 < viewGroup.getChildCount()) {
                    View childAt2 = viewGroup.getChildAt(indexOfChild2);
                    if (childAt2.getVisibility() != 0) {
                        indexOfChild2++;
                    } else {
                        z2 = !(childAt2 instanceof j8);
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            r7 r7Var = this.s0;
            if (y && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            r7Var.R(127, z3);
            r7 r7Var2 = this.s0;
            if (!y || !z2) {
                z4 = false;
            }
            r7Var2.R(128, z4);
        }
    }

    public final boolean K(float f, boolean z, Runnable runnable) {
        li8 li8Var;
        float f2;
        if (this.r6 == null && (li8Var = this.G1) != null) {
            li8Var.b.i();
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
                    tv6 tv6Var = (tv6) this.Z4.d;
                    if (tv6Var != null) {
                        p = (int) (p * tv6Var.e);
                        n = (int) (n * tv6Var.f);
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
            ofFloat.addUpdateListener(new jz1(this, f, this.G1.c.getRotation(), (byte) 7));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(i63.f);
            this.r6.addListener(new gp4(this, f, runnable, (byte) 3));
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
            ug4.g(e, true);
            return false;
        }
    }

    public final void K1(dc7 dc7Var, CharSequence charSequence, boolean z, boolean z2) {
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
                        this.T0.addView(this.U1, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        km8 km8Var = new km8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = km8Var;
                        this.U1.setScrollView(km8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, euh.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (dc7Var != null && dc7Var.E4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(yle.X(620756991, 369098751, 8, 8));
                            u0i.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(nm.o());
                            this.V1.addView(this.W1, euh.e(-2, -2, 17));
                            this.V1.setOnClickListener(new yj8(this, (byte) 4));
                        }
                        nm.F2(this.V1);
                        this.W1.setText(dc7Var.Y0);
                        this.d2.addView(this.V1, euh.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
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
                ym8 ym8Var = this.U1;
                if (z2) {
                    currentView = ym8Var.getNextView();
                } else {
                    currentView = ym8Var.getCurrentView();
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
                        TransitionSet duration = new TransitionSet().addTransition(new lm8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new lm8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new nm8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    km8 km8Var2 = this.X1;
                    if (km8Var2 != null) {
                        km8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    yle.H(null, true);
                    if (dc7Var == null || !this.p5 || (message = dc7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, h2f.E0())) {
                        if (dc7Var != null && !dc7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            dc7Var.c(spannableString, true, false);
                            if (dc7.Z4(dc7Var.k)) {
                                dc7.h(dc7Var.c4(), spannableString, false, 3, (int) dc7Var.P0(), false);
                            }
                            cloneSpans = oz3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = oz3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (dc7Var != null && dc7Var.E4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(dc7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) dc7Var.S0);
                            spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new sm8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        ym8 ym8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ym8Var2.a(cloneSpans, z2, z7);
                        km8 km8Var3 = this.X1;
                        if (km8Var3 != null) {
                            km8Var3.H(km8Var3.getWidth(), km8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ym8 ym8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    ym8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    ym8 ym8Var4 = this.U1;
                    if (z10) {
                        ym8Var4.a(fj6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        ym8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        ym8 ym8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        ym8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof xm8) {
                    ((xm8) this.U1.getCurrentView()).setLoading(z);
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

    public final void K2(float f) {
        int j0;
        int h0;
        boolean z;
        View view;
        fm8 fm8Var = this.C2;
        if (fm8Var != null && fm8Var.getVisibility() == 0 && this.K3) {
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
        tv6 tv6Var = (tv6) this.Z4.d;
        if (tv6Var != null) {
            f2 *= tv6Var.e;
            f3 *= tv6Var.f;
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
        jm8 jm8Var = this.P1;
        if (jm8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = jm8Var.b1;
            boolean z2 = !z;
            if (jm8Var.H1 != z2) {
                jm8Var.H1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                nu8.u(animate.alpha(f4), i63.h, 240L);
            }
        }
    }

    public final void L() {
        if (this.H != null && this.k0 != null) {
            po8 po8Var = this.d9;
            if (po8Var != null) {
                this.d9 = null;
                po8Var.b();
            }
            zia ziaVar = this.Q7;
            if (ziaVar != null) {
                ziaVar.a();
                this.Q7 = null;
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
                ug4.g(e, true);
            }
            cu5 cu5Var = this.l5;
            if (cu5Var != null) {
                cu5Var.a();
                this.l5 = null;
            }
            this.l0.setImageBitmap(null);
            if (this == t9) {
                t9 = null;
            } else {
                s9 = null;
            }
            b1();
        }
    }

    public final boolean L0() {
        jd1 d0 = d0();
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

    public final void L2() {
        boolean z;
        yff yffVar = this.J2;
        if (yffVar != null) {
            if (!sp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            yffVar.s0(z);
        }
        boolean z2 = this.y8;
        c7 c7Var = this.i1;
        if (!z2) {
            c7Var.setEnabled(false);
            this.i1.setClickable(false);
            this.i1.animate().alpha(0.5f).setDuration(180L).start();
            this.g8.setMode(0);
            return;
        }
        c7Var.setEnabled(true);
        this.i1.setClickable(true);
        this.i1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.h4 == null) {
                this.Q.a(fj6.M0(2131744773, "SoundMuted"), true);
            }
            qr7 qr7Var = this.h1;
            qr7Var.e = true;
            qr7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            nl8 nl8Var = this.g8;
            if (i == 1) {
                nl8Var.setMaxProgressDiff(9600.0f / this.w8);
                this.g8.setMode(1);
                R2();
                return;
            }
            nl8Var.setMaxProgressDiff(1.0f);
            this.g8.setMode(0);
            return;
        }
        this.Q.a(this.R8, true);
        qr7 qr7Var2 = this.h1;
        qr7Var2.e = false;
        qr7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.g8.setMaxProgressDiff(1.0f);
        this.g8.setMode(0);
    }

    public final void M() {
        if (this.E4.l() == null && !this.j7.isEmpty() && this.g2 != 1) {
            String str = this.E4.U;
            String str2 = this.z4;
            if (str2 == null || !str2.equals(str)) {
                this.y4 = (byte) 0;
                cu5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new ya6(this, o, i, str, (byte) 19));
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
                au5 au5Var = (au5) this.c7.get(this.R4);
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
                } else if (au5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = au5Var.f;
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

    public final void M2(float f, float f2, float f3, float f4) {
        float f5 = f - (f3 / 2.0f);
        float f6 = f2 - (f4 / 2.0f);
        boolean z = this.i9;
        RectF rectF = this.h9;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.i9 = true;
            if (this.d9 != null && !this.j9) {
                this.j9 = true;
                nm.i3(this.k9, 150L);
            }
        }
    }

    public final void N() {
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.n8)), this.m8);
        edit.commit();
        U2();
        R2();
    }

    public final boolean N0(cn8 cn8Var) {
        if (cn8Var != null) {
            Object g = cn8Var.g();
            if (g instanceof dc7) {
                dc7 dc7Var = (dc7) g;
                if (dc7Var.k != null) {
                    if (mk7.w1(this.X).I2(dc7.E0(dc7Var.k)) || dc7Var.k.noforwards || dc7Var.J2()) {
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

    public final void N2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N2():void");
    }

    public final void O() {
        d96 d96Var = this.z7;
        if (d96Var != null) {
            d96Var.a();
            this.z7 = null;
        }
        d96 d96Var2 = this.f2;
        if (d96Var2 != null) {
            d96Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                b1();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.s53 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, s53):void");
    }

    public final void O2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O2(int, boolean):void");
    }

    public final void P(android.graphics.Canvas r50, defpackage.xn0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P(android.graphics.Canvas, xn0, int, int, boolean, boolean, boolean):void");
    }

    public final void P1(int i, d88 d88Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (d88Var != null) {
            d88Var.a();
            d88Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    z = bw6Var.b;
                    str = bw6Var.j;
                    arrayList = bw6Var.p;
                } else {
                    if (obj instanceof fw6) {
                        fw6 fw6Var = (fw6) obj;
                        str = fw6Var.j;
                        arrayList = fw6Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                d88Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d88Var.b(arrayList, z, false, z2);
                if (str != null) {
                    d88Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(d88Var.a);
                    d88Var.d = bitmapDrawable;
                    d88Var.setBackground(bitmapDrawable);
                    return;
                }
                d88Var.a = null;
                d88Var.d = null;
                d88Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        vff vffVar;
        vff vffVar2;
        int i;
        int i2;
        String str;
        vff vffVar3;
        vff Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        dc7 dc7Var;
        yff yffVar;
        vff vffVar4;
        int i3;
        vff vffVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            N2();
        }
        yff yffVar2 = this.J2;
        String str12 = "";
        if (yffVar2 != null && yffVar2.Y() > 1) {
            this.x0.setRightIcon(2131232074);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            yff yffVar3 = this.J2;
            int T = yffVar3.T();
            if (T >= 0 && T < yffVar3.Y()) {
                vffVar = yffVar3.Z(T);
            } else {
                vffVar = null;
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
                textView.setText(fj6.M0(2131745984, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(16.0f), nm.M(9.0f), nm.M(16.0f), nm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, euh.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131745986, null));
                        if (i5 == this.J2.l0 && vffVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (apa.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(vffVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(vffVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(vffVar.b())).append((CharSequence) "p");
                            }
                            vffVar4 = vffVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(yle.q1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            vffVar5 = vffVar4;
                        } else {
                            vffVar4 = vffVar;
                            i3 = T2;
                            vffVar5 = null;
                        }
                    } else {
                        vffVar4 = vffVar;
                        i3 = T2;
                        vff Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745983, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745993, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745995, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745998, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745988, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745989, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745990, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745991, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) fj6.M0(2131745996, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (apa.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(yle.q1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        vffVar5 = Z2;
                    }
                    a8 c = r7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.C7);
                    if (apa.N0 && vffVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = vffVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            xff xffVar = (xff) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(xffVar.m)) {
                                sb.append(xffVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(nm.j0(xffVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(nm.j0((long) xffVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (xffVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (xffVar.b()) {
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
                            int i9 = i5;
                            PhotoViewer photoViewer = this.b;
                            switch (b) {
                                case 0:
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    photoViewer.w(i9);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
                                    photoViewer.w(i9);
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
                    vffVar = vffVar4;
                    i4 = -1;
                }
                vffVar2 = vffVar;
                i = T2;
                j8 j8Var = new j8(yle.B8, this.z2, this.I);
                j8Var.setTag(2131296439, 1);
                j8Var.setColor(-15198184);
                this.B0.addView(j8Var, euh.o(-1, 8));
            } else {
                vffVar2 = vffVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i9 = -1;
                while (i9 < this.J2.Y()) {
                    int i10 = i9 + 1;
                    a8 a8Var = (a8) arrayList2.get(i10);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i9 == -1) {
                        spannableStringBuilder2.append((CharSequence) fj6.M0(2131745986, null));
                        if (i9 == this.J2.l0 && vffVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (apa.N0) {
                                vffVar3 = vffVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(vffVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(vffVar3.c));
                            } else {
                                vffVar3 = vffVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(vffVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i10;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.q1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = vffVar3;
                        } else {
                            i2 = i10;
                            str = str18;
                            vffVar3 = vffVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i10;
                        str = str18;
                        vffVar3 = vffVar2;
                        Z = this.J2.Z(i9);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745983, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745993, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745995, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745998, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745988, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745989, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745990, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745991, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) fj6.M0(2131745996, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (apa.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(yle.q1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    a8Var.setText(spannableStringBuilder2);
                    a8Var.setVisibility(0);
                    if (apa.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList5.get(i11);
                            int i12 = i11 + 1;
                            xff xffVar2 = (xff) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(xffVar2.m)) {
                                sb3.append(xffVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i13 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(nm.j0(xffVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(nm.j0((long) xffVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (xffVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (xffVar2.b()) {
                                str7 = "!";
                            } else {
                                str7 = " ";
                            }
                            sb3.append(str7);
                            arrayList2 = arrayList7;
                            size2 = i13;
                            i11 = i12;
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
                    if (i9 == this.J2.l0) {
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
                            int i92 = i9;
                            PhotoViewer photoViewer = this.b;
                            switch (b) {
                                case 0:
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    photoViewer.w(i92);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
                                    photoViewer.w(i92);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    vffVar2 = vffVar3;
                    str18 = str3;
                    i9 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            vff vffVar6 = vffVar2;
            if (vffVar6 != null) {
                if (vffVar6.b() >= 2000) {
                    str12 = fj6.M0(2131745992, null);
                } else if (vffVar6.b() >= 1000) {
                    str12 = fj6.M0(2131745997, null);
                } else if (vffVar6.b() >= 700) {
                    str12 = fj6.M0(2131745987, null);
                } else {
                    str12 = vffVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            bm8 bm8Var = this.v3;
            if (bm8Var != null && (dc7Var = this.V4) != null && (yffVar = this.J2) != null) {
                bm8Var.c(dc7Var, yffVar);
            }
            if (this.B7 != i) {
                try {
                    sp.b(0);
                    if (gj2.M().R()) {
                        gj2.M().i0(l0());
                    }
                    yff yffVar4 = this.J2;
                    if (yffVar4 != null) {
                        sp.z(yffVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            return;
        }
        this.B0.setVisibility(8);
        this.M0.setVisibility(0);
        this.x0.setRightIcon(0);
        this.A0.g.t("", true, true);
        this.B7 = -1;
    }

    public final void Q(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, float, float):void");
    }

    public final void Q1(boolean r50, boolean r51, boolean r52, int r53) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q1(boolean, boolean, boolean, int):void");
    }

    public final void Q2() {
        long j;
        int G;
        dc7 dc7Var;
        fn8 fn8Var = this.d;
        if (fn8Var != null) {
            int G2 = fn8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.W0 != null) {
                fn8 fn8Var2 = this.d;
                long j2 = 0;
                if (fn8Var2 != null) {
                    j = fn8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (dc7Var = this.V4) != null) {
                    j = dc7.E0(dc7Var.k);
                }
                ml3 ml3Var = this.W0;
                fn8 fn8Var3 = this.d;
                if (fn8Var3 == null || !fn8Var3.p() || this.d.v()) {
                    j2 = mk7.w1(this.X).Q1(j);
                }
                fn8 fn8Var4 = this.d;
                if (fn8Var4 == null) {
                    G = 1;
                } else {
                    G = fn8Var4.G();
                }
                ml3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void R(Canvas canvas) {
        boolean z;
        float e;
        int i;
        if (this.U4) {
            if (!apa.X) {
                e = 1.0f;
            } else {
                byte b = this.p4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                e = this.S8.e(z);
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
            if (this.U7 == null) {
                this.U7 = new Path();
                Paint paint = new Paint(1);
                this.V7 = paint;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint.setXfermode(new PorterDuffXfermode(mode));
                Paint paint2 = new Paint(1);
                this.W7 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(mode));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.X7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
                this.Y7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
                this.Z7 = new Matrix();
                this.a8 = new Matrix();
                this.V7.setShader(this.X7);
                this.W7.setShader(this.Y7);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, this.i0.getWidth(), this.i0.getHeight() + nm.n, (int) (e * (this.P0.getAlpha() - 127) * 2.007874f), 31);
            this.U7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.U7.addRect(0.0f, 0.0f, this.i0.getWidth(), f, direction);
            this.U7.addRect(0.0f, (this.i0.getHeight() + nm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + nm.n, direction);
            canvas.clipPath(this.U7);
            canvas.drawColor(-16777216);
            P(canvas, this.g0, 0, 0, true, true, false);
            canvas.save();
            this.Z7.reset();
            this.Z7.postScale(1.0f, f / 16.0f);
            this.X7.setLocalMatrix(this.Z7);
            this.V7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.i0.getWidth(), f, this.V7);
            this.a8.reset();
            this.a8.postScale(1.0f, i2 / 16.0f);
            this.a8.postTranslate(0.0f, (this.i0.getHeight() - i2) + nm.n);
            this.Y7.setLocalMatrix(this.a8);
            this.W7.setAlpha(187);
            canvas.drawRect(0.0f, (this.i0.getHeight() + nm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + nm.n, this.W7);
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new xj8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new kz6(this, z, view, (byte) 13)).start();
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
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.R2():void");
    }

    public final void S(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.S(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void S1(View view, boolean z, boolean z2) {
        R1(1.0f, view, z, z2);
    }

    public final void S2() {
        String X;
        String X2;
        int[] iArr = this.p3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.q3;
        Arrays.fill(iArr2, 0);
        yff yffVar = this.J2;
        if (yffVar != null) {
            long max = Math.max(0L, yffVar.S());
            long max2 = Math.max(0L, this.J2.U());
            if (!this.P8 && this.f8.getVisibility() == 0) {
                max2 = (this.g8.getRightProgress() - this.g8.getLeftProgress()) * ((float) max2);
                max = ((float) max) - (this.g8.getLeftProgress() * ((float) max2));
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
            pm8 pm8Var = this.j0;
            if (pm8Var != null && pm8Var.y) {
                long max3 = Math.max(0, pm8Var.getCurrentPosition());
                long max4 = Math.max(0, this.j0.getVideoDuration());
                if (!this.P8 && this.f8.getVisibility() == 0) {
                    max4 = (this.g8.getRightProgress() - this.g8.getLeftProgress()) * ((float) max4);
                    max3 = ((float) max3) - (this.g8.getLeftProgress() * ((float) max4));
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

    public final void T1(boolean z, boolean z2) {
        if (this.v0.getVisibility() != 0) {
            this.A0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.x1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.x1 - 1.0f) == 0.001f ? 0 : -1));
            zi2 zi2Var = this.A0;
            if (i < 0) {
                zi2Var.f.t("", z, true);
            } else {
                zi2Var.f.t(vya.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        mme mmeVar = this.M0;
        float f = this.x1;
        a8[] a8VarArr = (a8[]) mmeVar.b;
        for (int i2 = 0; i2 < a8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                a8VarArr[i2].d(-9718023, -9718023);
            } else {
                a8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void T2() {
        int i;
        igf igfVar = this.t3;
        if (igfVar.f) {
            i = igfVar.d;
        } else {
            i = igfVar.b;
        }
        int M = (nm.M(2.0f) + ((igf.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = nm.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - nm.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        bm8 bm8Var = this.v3;
        if (M < M2) {
            bm8Var.setPivotX(Utilities.i((bm8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            bm8Var.setPivotX(Utilities.i((bm8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            bm8Var.setPivotX(bm8Var.getMeasuredWidth() / 2.0f);
        }
        this.v3.setTranslationX(M);
    }

    public final void U(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.d dVar) {
        float f;
        this.I7 = document;
        this.H7 = document2;
        this.J7 = z;
        this.K7 = false;
        this.L7 = dVar;
        this.d6 = 0.0f;
        this.h6 = 0.0f;
        if (this.r5 != null) {
            um8 um8Var = this.A5;
            if (um8Var != null) {
                um8Var.m(false, false);
            }
            this.r5.c();
            ArrayList arrayList = this.t5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        if (this.I7 != null) {
            ArrayList arrayList2 = this.t5;
            if (arrayList2 == null) {
                this.t5 = new ArrayList();
            } else {
                arrayList2.clear();
            }
            TLRPC.Document document3 = this.I7;
            int i = this.X;
            ArrayList arrayList3 = null;
            if (document3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size = document3.attributes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    u0c u0cVar = document3.attributes.get(i2);
                    if ((u0cVar instanceof w0c) || (u0cVar instanceof a1c)) {
                        TLRPC.TL_messages_stickerSet o0 = zz6.e0(i).o0(u0cVar.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                iuc iucVar = o0.packs.get(i3);
                                if (iucVar.documents.contains(Long.valueOf(document3.id)) && oz3.g(iucVar.emoticon) != null) {
                                    arrayList4.add(iucVar.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(u0cVar.alt) && oz3.g(u0cVar.alt) != null) {
                                arrayList4.add(u0cVar.alt);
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
        um8 um8Var2 = this.v5;
        if (um8Var2 != null) {
            um8Var2.setCutOutState(false);
        }
        l2(true, false);
        ImageView imageView = this.g1;
        if (imageView != null) {
            if (this.J7) {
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

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, ule uleVar) {
        boolean z;
        bn8 bn8Var;
        d96 d96Var = this.z7;
        if (d96Var != null) {
            d96Var.a();
            this.z7 = null;
        }
        this.z7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        yle.H(parentActivity, false);
        this.z2 = uleVar;
        this.o4 = eVar;
        int i = t9f.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        ql8 ql8Var = this.Y1;
        if (ql8Var != null) {
            ql8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        rl8 rl8Var = this.Z1;
        if (rl8Var != null) {
            rl8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        fdb fdbVar = this.r5;
        if (fdbVar != null) {
            fdbVar.setCurrentAccount(this.X);
        }
        if (this.H != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.H = parentActivity;
            this.I = new ContextThemeWrapper(this.H, 2131755318);
            this.C1 = ViewConfiguration.get(this.H).getScaledTouchSlop();
            if (m9 == null) {
                m9 = new Drawable[]{this.H.getDrawable(2131231012), this.H.getDrawable(2131230935), this.H.getDrawable(2131231645)};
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
            this.k0.addView(clippingImageView, euh.c(40.0f, 40));
            bn8 bn8Var2 = new bn8(this, parentActivity, parentActivity);
            this.i0 = bn8Var2;
            bn8Var2.setFocusable(false);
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
            this.b0 = new xk8(this);
            this.e0 = new oi9();
            this.d0 = new oi9();
            xk8 xk8Var = this.b0;
            kn0 kn0Var = new kn0(xk8Var, xk8Var, xk8Var);
            this.c0 = kn0Var;
            kn0Var.e(new tjf(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new xn0(this.f0, this.i0);
            this.k0.addView(this.i0, euh.e(-1, -1, 51));
            bn8 bn8Var3 = this.i0;
            gk8 gk8Var = new gk8(this);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(bn8Var3, gk8Var);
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
            d88 d88Var = new d88(this.H);
            this.A4 = d88Var;
            d88Var.setVideoPosition(new gk8(this));
            this.i0.addView(this.A4, euh.c(-2.0f, -2));
            d88 d88Var2 = new d88(this.H);
            this.B4 = d88Var2;
            this.i0.addView(d88Var2, euh.c(-2.0f, -2));
            d88 d88Var3 = new d88(this.H);
            this.C4 = d88Var3;
            this.i0.addView(d88Var3, euh.c(-2.0f, -2));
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
            en8 en8Var = new en8(parentActivity);
            this.Q = en8Var;
            this.J.addView(en8Var, euh.e(-1, -1, 119));
            this.i0.addView(this.J, euh.c(-2.0f, -1));
            dn8 dn8Var = new dn8(parentActivity);
            this.R = dn8Var;
            this.i0.addView(dn8Var, euh.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new hl8(this, uleVar));
            r6 y = this.J.y();
            this.E0 = y;
            y.setOnLayoutListener(new zj8(this, (byte) 23));
            r7 a = this.E0.a(26, 2131231798);
            this.I0 = a;
            a.setContentDescription(fj6.L0(2131751521));
            u0i.a(this.I0);
            S1(this.I0, false, false);
            r7 a2 = this.E0.a(11, 2131232232);
            this.H0 = a2;
            a2.setContentDescription(fj6.L0(2131748285));
            r7 a3 = this.E0.a(18, 2131232195);
            this.G0 = a3;
            a3.setContentDescription(fj6.L0(2131754805));
            r7 a4 = this.E0.a(4, 2131232196);
            this.F0 = a4;
            a4.setContentDescription(fj6.L0(2131750505));
            r6 r6Var = this.E0;
            zi2 zi2Var = new zi2(this.I, 2131232837, new y73());
            this.A0 = zi2Var;
            r7 c = r6Var.c(1, zi2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(nm.M(3.0f));
            v7 v7Var = new v7(this.I, uleVar);
            this.v0 = v7Var;
            v7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(nm.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(fj6.L0(2131742998));
            this.v0.setOnValueChange(new nk8(this, (byte) 0));
            this.t0.getPopupLayout().a(this.v0, euh.o(-1, 44));
            j8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            mme mmeVar = new mme(this.I, new gk8(this));
            this.M0 = mmeVar;
            popupLayout.addView(mmeVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            a8 e = this.t0.e(22, 2131231926, fj6.L0(2131742999));
            this.w0 = e;
            e.setSelectorColor(268435455);
            q30 q30Var = new q30(this, this.I, (byte) 1);
            this.K0 = q30Var;
            try {
                q30Var.setRouteSelector(ze1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                ug4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                a8 e3 = this.t0.e(24, 2131231925, fj6.L0(2131743003));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, euh.c(-1.0f, -1));
            }
            this.t0.J(-115203550);
            this.t0.setOnMenuDismiss(new fk8(this, (byte) 9));
            r7 a6 = this.E0.a(0, 2131231762);
            this.s0 = a6;
            a6.setContentDescription(fj6.L0(2131754834));
            this.s0.setOnClickListener(new ok8(this, (byte) 6));
            this.s0.setOnMenuDismiss(new fk8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new yi2(this.I, this.s0.getPopupLayout().getSwipeBack(), new gk8(this));
            a8 i2 = this.s0.i(2131232182, null, fj6.L0(2131745458), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new ok8(this, (byte) 7));
            j8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            j8 a8 = this.s0.a(127);
            this.w7 = a8;
            a8.setColor(-15198184);
            this.s0.u(127);
            tf6 tf6Var = new tf6(false);
            this.t7 = tf6Var;
            a8 f = this.s0.f(tf6Var, fj6.L0(2131743002), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232375);
            this.s7.setSubtext(fj6.L0(2131743001));
            this.s7.getRightIcon().setBackground(yle.c0(536870911, 1));
            int i3 = (fj6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z2 = fj6.a0;
            rightIcon.setLayoutParams(euh.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z3 = fj6.a0;
            FrameLayout.LayoutParams d = euh.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            for (int i4 = 0; i4 < 2; i4++) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = fj6.a0 ? nm.M(60.0f) : 0;
                    layoutParams2.rightMargin = fj6.a0 ? 0 : nm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
            }
            this.s7.getRightIcon().setContentDescription(fj6.L0(2131744703));
            this.s7.getRightIcon().setOnClickListener(new ok8(this, (byte) 9));
            this.s0.u(126);
            this.v7 = new odf(this.I, this.s0.getPopupLayout().getSwipeBack(), new fk8(this, (byte) 11));
            a8 i5 = this.s0.i(2131232423, null, fj6.L0(2131743368), (z06) this.v7.b);
            this.u7 = i5;
            i5.setTag(129);
            this.u7.d(-328966, -328966);
            this.u7.setSelectorColor(268435455);
            this.u7.setItemHeight(56);
            this.u7.getLayoutParams().height = nm.M(56.0f);
            this.u7.setSubtext(fj6.L0(2131743001));
            if (this.u7.getRightIcon() != null) {
                this.u7.getRightIcon().setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
            }
            this.u7.setOnClickListener(new yj8(this, (byte) 2));
            this.s0.u(129);
            j8 a9 = this.s0.a(128);
            this.x7 = a9;
            a9.setColor(-15198184);
            this.s0.u(128);
            this.s0.e(10, 2131232280, fj6.L0(2131747328)).d(-328966, -328966);
            a8 e4 = this.s0.e(6, 2131231927, fj6.L0(2131746753));
            e4.d(-328966, -328966);
            this.z0 = e4;
            a8 e5 = this.s0.e(3, 2131232234, fj6.L0(2131744870));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232185, fj6.L0(2131745459)).d(-328966, -328966);
            this.s0.e(5, 2131232239, fj6.L0(2131744865)).d(-328966, -328966);
            this.s0.e(25, 2131232397, fj6.L0(2131751627)).d(-328966, -328966);
            this.s0.e(21, 2131231889, fj6.L0(2131745792)).d(-328966, -328966);
            this.s0.e(130, 2131232131, fj6.L0(2131746793)).d(-328966, -328966);
            this.s0.e(23, 2131232348, fj6.L0(2131745741)).d(-328966, -328966);
            this.s0.e(9, 2131232380, fj6.L0(2131744982)).d(-328966, -328966);
            this.s0.e(13, 2131232397, fj6.L0(2131744851)).d(-328966, -328966);
            this.s0.e(14, 2131232281, fj6.L0(2131745065)).d(-328966, -328966);
            this.s0.e(19, 2131232423, fj6.L0(2131743371)).d(-328966, -328966);
            this.s0.e(20, 2131232423, fj6.L0(2131748946)).d(-328966, -328966);
            this.s0.e(7, 2131232123, fj6.L0(2131751521)).d(-328966, -328966);
            this.s0.e(8, 2131232102, fj6.L0(2131744259)).d(-328966, -328966);
            this.s0.J(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            T1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new il8(this));
            a6 a6Var = new a6(this.I, (byte) 28);
            this.m0 = a6Var;
            a6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, euh.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, euh.a(-1.0f, this.o0 / nm.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            mk5 mk5Var = new mk5(this.I, nm.M(10.0f));
            this.p1 = mk5Var;
            this.i0.addView(mk5Var, euh.e(-1, 68, 83));
            this.p1.setDelegate(new kl8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232233);
                this.B3[i6].setContentDescription(fj6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(yle.d0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], euh.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new yj8(this, (byte) 3));
            }
            this.U = new ll8(null, new y73(), (byte) 0);
            ym8 ym8Var = new ym8(this.i0.getContext());
            this.U1 = ym8Var;
            ym8Var.setFactory(new vn3(this, (byte) 3));
            this.U1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new ml8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            sj1 sj1Var = new sj1(this, this.I, uleVar);
            this.b1 = sj1Var;
            sj1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(nm.M(54.0f));
            this.b1.setBackgroundResource(2131231012);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, euh.e(64, 64, 17));
            H();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, uleVar);
            this.e8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.e8.setBackgroundResource(2131231012);
            this.e8.setVisibility(4);
            this.i0.addView(this.e8, euh.e(54, 54, 17));
            gc2 gc2Var = new gc2(this.H, (byte) 5);
            this.d8 = gc2Var;
            gc2Var.setBackgroundColor(2130706432);
            this.d8.b();
            this.d8.setTranslationY(nm.M(120.0f));
            ((TextView) this.d8.b).setText(fj6.M0(2131751277, "Done").toUpperCase());
            int i9 = yle.ig;
            ane.X((TextView) this.d8.b, i9, uleVar);
            this.i0.addView(this.d8, euh.e(-1, 48, 83));
            ((TextView) this.d8.d).setOnClickListener(new yj8(this, (byte) 5));
            ((TextView) this.d8.b).setOnClickListener(new yj8(this, (byte) 8));
            fef fefVar = new fef(false);
            this.D1 = fefVar;
            fefVar.n = new xa8(this, (byte) 5);
            bn8 bn8Var4 = this.i0;
            Objects.requireNonNull(bn8Var4);
            this.E1 = new e9a(new zh8(bn8Var4, (byte) 5), false);
            hn8 hn8Var = new hn8(this.H, this);
            this.c8 = hn8Var;
            hn8Var.setTranslationY(nm.M(120.0f));
            this.c8.setVisibility(4);
            this.c8.setBackgroundColor(2130706432);
            this.i0.addView(this.c8, euh.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            fq0 fq0Var = new fq0(this, this.I);
            this.T0 = fq0Var;
            this.i0.addView(fq0Var, euh.e(-1, -2, 83));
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
            this.T0.addView(this.p0, euh.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, euh.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i10 = yle.xi;
            ane.R(textView4, qle.e(z0(i10), 6.0f), ane.M(i10), ane.e(i10), uleVar);
            TextView textView5 = this.r0;
            int i11 = yle.Bi;
            ane.X(textView5, i11, uleVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(fj6.M0(2131745064, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(nm.o());
            this.r0.setOnClickListener(new yj8(this, (byte) 9));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, euh.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            nl8 nl8Var = new nl8(this.H, this);
            this.g8 = nl8Var;
            nl8Var.setTimeHintContainer(this.i0);
            this.g8.setDelegate(new l01(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.f8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.f8.addView(this.g8, euh.e(-1, 54, 83));
            n2(false, false);
            this.i0.addView(this.f8, euh.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            r7 r7Var = this.I0;
            if (r7Var != null) {
                in0 a10 = this.c0.a(r7Var);
                a10.q(awg.i(uleVar));
                a10.s(nm.M(20.0f));
                a10.r(nm.M(7.0f));
                r7Var.setBackground(vm0.e(a10, nm.M(54.0f), nm.M(54.0f)));
            }
            ?? ax3Var = new ax3(this.H, fj6.L0(2131751131));
            this.k1 = ax3Var;
            in0 a11 = this.c0.a(ax3Var);
            a11.q(awg.i(uleVar));
            ax3Var.setBlurredBackgroundDrawable(a11);
            u0i.a(this.k1);
            this.k1.setOnClickListener(new yj8(this, (byte) 11));
            this.i0.addView(this.k1, euh.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            mn8 mn8Var = new mn8(this.H, uleVar, this.f0);
            this.s5 = mn8Var;
            ax3 ax3Var2 = mn8Var.c;
            in0 a12 = this.c0.a(ax3Var2);
            a12.q(awg.i(uleVar));
            ax3Var2.setBlurredBackgroundDrawable(a12);
            u0i.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new zj8(this, (byte) 21));
            this.i0.addView(this.s5, euh.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new yj8(this, (byte) 12));
            this.s5.setOnGalleryImage(new fk8(this, (byte) 4));
            c7 c7Var = new c7((byte) 4, this.H, this);
            this.i1 = c7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            c7Var.setScaleType(scaleType);
            c7 c7Var2 = this.i1;
            qr7 qr7Var = new qr7(this.H);
            this.h1 = qr7Var;
            c7Var2.setImageDrawable(qr7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            c7 c7Var3 = this.i1;
            in0 a13 = this.c0.a(c7Var3);
            a13.q(awg.i(null));
            a13.r(nm.M(4.0f));
            a13.s(nm.M(16.0f));
            c7Var3.setBackground(a13);
            u0i.a(this.i1);
            this.i0.addView(this.i1, euh.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new yj8(this, (byte) 13));
            sg6 sg6Var = new sg6(this.i0.getContext());
            this.j1 = sg6Var;
            sg6Var.setOnClickListener(new yj8(this, (byte) 14));
            this.i0.addView(this.j1, euh.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            w wVar2 = this.k0;
            bn8 bn8Var5 = this.i0;
            ql8 ql8Var2 = new ql8(this, context, wVar2, bn8Var5, bn8Var5, uleVar, this.f0, new zj8(this, (byte) 22));
            this.Y1 = ql8Var2;
            ql8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new fk8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new fk8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new yj8(this, (byte) 15));
            ContextThemeWrapper contextThemeWrapper = this.I;
            w wVar3 = this.k0;
            bn8 bn8Var6 = this.i0;
            rl8 rl8Var2 = new rl8(this, contextThemeWrapper, wVar3, bn8Var6, bn8Var6, uleVar, this.f0, new zj8(this, (byte) 22));
            this.Z1 = rl8Var2;
            rl8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new fk8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new fk8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new yj8(this, (byte) 16));
            sl8 sl8Var = new sl8(this, this.I);
            this.u5 = sl8Var;
            sl8Var.setVisibility(8);
            this.i0.addView(this.u5, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            fdb fdbVar2 = new fdb(this.I, uleVar);
            this.r5 = fdbVar2;
            fdbVar2.setCurrentAccount(this.X);
            this.i0.addView(this.r5, bn8Var.indexOfChild(this.J) - 1, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            um8 um8Var = new um8(this);
            this.v5 = um8Var;
            um8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new yj8(this, (byte) 17));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, euh.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            um8 um8Var2 = new um8(this);
            this.x5 = um8Var2;
            um8Var2.v0 = true;
            um8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new yj8(this, (byte) 18));
            this.w5.addView(this.x5, euh.o(-2, 36));
            this.w5.addView(new Space(this.H), euh.o(12, -1));
            um8 um8Var3 = new um8(this);
            this.y5 = um8Var3;
            um8Var3.v0 = true;
            um8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new yj8(this, (byte) 19));
            this.w5.addView(this.y5, euh.o(-2, 36));
            this.i0.addView(this.w5, euh.e(-2, 36, 17));
            um8 um8Var4 = new um8(this);
            this.z5 = um8Var4;
            um8Var4.setUndoState(false);
            this.z5.setRad(18);
            um8 um8Var5 = this.z5;
            um8Var5.v0 = true;
            um8Var5.setOnClickListener(new yj8(this, (byte) 20));
            this.i0.addView(this.z5, euh.e(-2, 36, 17));
            um8 um8Var6 = new um8(this);
            this.A5 = um8Var6;
            um8Var6.setOutlineState(false);
            this.A5.setRad(18);
            um8 um8Var7 = this.A5;
            um8Var7.v0 = true;
            um8Var7.setOnClickListener(new yj8(this, (byte) 21));
            this.i0.addView(this.A5, euh.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            tx5 tx5Var = new tx5((byte) 14, this.H, this);
            this.b2 = tx5Var;
            tx5Var.addView(this.Y1, euh.e(-1, -1, 83));
            this.i0.addView(this.b2, euh.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, euh.e(-1, -1, 51));
            this.i0.addView(this.c2, euh.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, euh.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, euh.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.h8 = textView6;
            textView6.setSingleLine(true);
            this.h8.setVisibility(8);
            this.h8.setText(fj6.M0(2131752056, "ChooseCover"));
            this.h8.setGravity(1);
            this.h8.setTextSize(1, 14.0f);
            this.h8.setTextColor(-7566196);
            this.i0.addView(this.h8, euh.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            ml3 ml3Var = new ml3(this, this.H, uleVar);
            this.W0 = ml3Var;
            int M = nm.M(52.0f);
            int M2 = nm.M(38.0f);
            ml3Var.O = M;
            ml3Var.P = M2;
            ml3 ml3Var2 = this.W0;
            ml3Var2.w0 = true;
            in0 a14 = this.c0.a(ml3Var2);
            a14.q(awg.i(uleVar));
            ml3Var2.setBlurredBackgroundDrawable(a14);
            this.i0.addView(this.W0, euh.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(fj6.M0(2131745163, "Send"));
            u0i.a(this.W0);
            this.W0.setOnClickListener(new yj8(this, (byte) 22));
            this.W0.setOnLongClickListener(new ku(this, (byte) 11));
            uf5 uf5Var = new uf5(this.H);
            this.X0 = uf5Var;
            LinearLayout linearLayout3 = uf5Var.b;
            in0 a15 = this.c0.a(linearLayout3);
            a15.q(awg.i(uleVar));
            a15.s(nm.M(18.0f));
            a15.r(nm.M(7.0f));
            linearLayout3.setBackground(a15);
            LinearLayout linearLayout4 = this.X0.c;
            in0 a16 = this.c0.a(linearLayout4);
            a16.q(awg.i(uleVar));
            a16.s(nm.M(18.0f));
            a16.r(nm.M(7.0f));
            linearLayout4.setBackground(a16);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new yj8(this, (byte) 23));
            this.X0.c.setOnClickListener(new yj8(this, (byte) 24));
            this.i0.addView(this.X0, euh.e(-1, 56, 80));
            mme mmeVar2 = new mme((byte) 10, this.H, this);
            this.L0 = mmeVar2;
            mmeVar2.setOrientation(0);
            this.L0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
            mme mmeVar3 = this.L0;
            in0 a17 = this.c0.a(mmeVar3);
            a17.q(awg.i(uleVar));
            a17.r(nm.M(2.0f));
            a17.s(nm.M(22.0f));
            mmeVar3.setBackground(a17);
            this.T0.addView(this.L0, euh.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231742);
            ImageView imageView2 = this.d1;
            int M3 = nm.M(4.0f);
            int M4 = nm.M(6.0f);
            imageView2.setBackground(yle.U(nm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, euh.o(48, 48));
            this.d1.setOnClickListener(new yj8(this, (byte) 25));
            this.d1.setContentDescription(fj6.M0(2131751621, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232297);
            ImageView imageView4 = this.f1;
            int M5 = nm.M(4.0f);
            int M6 = nm.M(6.0f);
            imageView4.setBackground(yle.U(nm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, euh.o(48, 48));
            this.f1.setOnClickListener(new yj8(this, (byte) 26));
            this.f1.setContentDescription(fj6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231755);
            ImageView imageView6 = this.e1;
            int M7 = nm.M(4.0f);
            int M8 = nm.M(6.0f);
            imageView6.setBackground(yle.U(nm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, euh.o(48, 48));
            this.e1.setOnClickListener(new yj8(this, (byte) 27));
            this.e1.setContentDescription(fj6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231752);
            ImageView imageView8 = this.c1;
            int M9 = nm.M(4.0f);
            int M10 = nm.M(6.0f);
            imageView8.setBackground(yle.U(nm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, euh.o(48, 48));
            this.c1.setOnClickListener(new yj8(this, (byte) 28));
            this.c1.setContentDescription(fj6.M0(2131754805, "AccDescrPhotoEditor"));
            sdf sdfVar = new sdf(this.H);
            this.n1 = sdfVar;
            sdfVar.setTag(1);
            sdf sdfVar2 = this.n1;
            int M11 = nm.M(4.0f);
            int M12 = nm.M(6.0f);
            sdfVar2.setBackground(yle.U(nm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.m8 = F1();
            this.n1.a(Math.min(this.s8, this.t8), this.y8 && this.n8 > 1, this.r);
            this.n1.setContentDescription(fj6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, euh.o(48, 48));
            this.n1.setOnClickListener(new wy5(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231769);
            ImageView imageView10 = this.g1;
            int M13 = nm.M(4.0f);
            int M14 = nm.M(6.0f);
            imageView10.setBackground(yle.U(nm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, euh.o(48, 48));
            this.g1.setOnClickListener(new yj8(this, (byte) 29));
            this.g1.setContentDescription(fj6.M0(2131754806, "AccDescrPhotoAdjust"));
            gc2 gc2Var2 = new gc2(this.I, (byte) 5);
            this.Y0 = gc2Var2;
            gc2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, euh.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new ok8(this, (byte) 0));
            ((TextView) this.Y0.b).setOnClickListener(new ok8(this, (byte) 1));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(yle.c0(-12763843, 0));
            this.Z0.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
            this.Z0.setText(fj6.L0(2131751619).toUpperCase());
            this.Z0.setTypeface(nm.o());
            this.Y0.addView(this.Z0, euh.e(-2, -1, 49));
            this.Z0.setOnClickListener(new ok8(this, (byte) 2));
            k05 k05Var = new k05(this.i0.getContext(), this);
            this.t6 = k05Var;
            k05Var.v = false;
            this.u6 = true;
            k05Var.h = this;
            gk8 gk8Var2 = new gk8(this);
            this.E4.n0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = gk8Var2;
            this.D4.n0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = gk8Var2;
            this.F4.n0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = gk8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232723);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(nm.M(1.0f));
            this.R0.c(z0(i9), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, euh.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += nm.m;
            }
            this.R0.setOnClickListener(new ok8(this, (byte) 3));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, euh.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += nm.m;
            }
            this.S0.setOnClickListener(new ok8(this, (byte) 4));
            kn8 kn8Var = new kn8(this.H);
            this.s1 = kn8Var;
            kn8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new lt((byte) 11, 0, true));
            kn8 kn8Var2 = this.s1;
            n82 n82Var = new n82(this, this.H, (byte) 17);
            this.t1 = n82Var;
            kn8Var2.setAdapter(n82Var);
            this.i0.addView(this.s1, euh.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new el4(this, (byte) 21));
            UndoView undoView = new UndoView(this.I, null, false, uleVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(nm.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (nm.E1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(fj6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new ok8(this, (byte) 5));
                this.i0.addView(this.W3, euh.e(64, 64, 17));
            }
            ane.R(this.r0, qle.e(z0(i10), 6.0f), ane.M(i10), ane.e(i10), uleVar);
            ane.X(this.r0, i11, uleVar);
            ll8 ll8Var = this.U;
            ll8Var.j0 = true;
            ll8Var.h0 = false;
            jke m = ll8Var.m(this.k0.getContext());
            nm.F2(m);
            this.i0.addView(m);
            this.U.Q(this.i0);
            this.U.P();
            this.a.a(false, false);
            return;
        }
        H2();
    }

    public final void U2() {
        int q;
        if (this.n8 > 0) {
            if (this.m8 >= this.n8) {
                this.m8 = this.n8 - 1;
            }
            if (this.g2 == 1) {
                float max = Math.max(800.0f / this.q8, 800.0f / this.r8);
                this.s8 = Math.round((this.q8 * max) / 2.0f) << 1;
                this.t8 = Math.round((this.r8 * max) / 2.0f) << 1;
            } else {
                Size h = h();
                this.s8 = h.getWidth();
                this.t8 = h.getHeight();
            }
            if (this.u8 != 0) {
                if (this.g2 == 1) {
                    this.u8 = 1560000;
                    q = this.u8;
                } else if (this.s8 == this.q8 && this.t8 == this.r8) {
                    this.u8 = this.v8;
                    q = MediaController.q(this.s8, this.t8, this.u8, false);
                } else {
                    this.u8 = MediaController.O(this.r8, this.q8, this.v8, this.t8, this.s8);
                    q = MediaController.q(this.s8, this.t8, this.u8, false);
                }
                this.F8 = ((q / 8) * this.w8) / 1000.0f;
            }
        }
    }

    public final boolean V0() {
        if (this.g2 != 11) {
            int i = this.R4;
            if (i >= 0 && i < this.j7.size()) {
                fn8 fn8Var = this.d;
                if (fn8Var != null && !fn8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof bw6) {
                    return ((bw6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void V1(w22 w22Var) {
        this.e2 = w22Var;
        d96 d96Var = this.f2;
        if (d96Var != null) {
            d96Var.a();
            this.f2 = null;
        }
        if (w22Var != null) {
            hcf hcfVar = w22Var.V;
            hcf hcfVar2 = hcfVar;
            if (hcfVar == null) {
                Window window = w22Var.getWindow();
                ?? obj = new Object();
                obj.c = new nhf(new WeakReference(window), (byte) 12);
                w22Var.V = obj;
                hcfVar2 = obj;
            }
            this.f2 = new d96(hcfVar2);
        }
    }

    public final boolean V2() {
        ou5 ou5Var = this.s2;
        if (ou5Var != null && ou5Var.d && !ou5Var.e) {
            return true;
        }
        return false;
    }

    public final void W() {
        po8 po8Var = this.d9;
        if (po8Var != null && po8Var.f()) {
            return;
        }
        this.d9 = xe3.b().h(this.l9);
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        yv1 yv1Var;
        bxb bxbVar;
        fn8 fn8Var = this.d;
        if (fn8Var != null) {
            if (fn8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (yv1Var = this.n4) != null && (bxbVar = yv1Var.e) != null && !qe2.N(bxbVar) && bxbVar.slowmode_enabled) {
                    qk.K(this.H, fj6.M0(2131744804, "Slowmode"), fj6.M0(2131744797, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, m0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                n82 n82Var = this.t1;
                if (w) {
                    n82Var.i(D);
                    this.s1.E0(D);
                } else {
                    n82Var.s(D);
                    if (D == 0) {
                        this.t1.g(0);
                    }
                }
            }
            Q2();
        }
    }

    public final void X0() {
        WindowManager.LayoutParams layoutParams = this.h0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            ug4.g(e, true);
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
            K2(max);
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
                ug4.g(th, true);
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
        Paint paint = n9;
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
            ug4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        en8 en8Var = this.Q;
        this.h4 = (String) charSequence;
        en8Var.c(charSequence);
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
                ofFloat.addUpdateListener(new xj8(this, (byte) 0));
                ofFloat.addListener(new gm8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                ln8 ln8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                ln8Var.setVisibility(i);
                ln8 ln8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                ln8Var2.setAlpha(f);
            }
            if (this.o2 && this.m7 == null) {
                r7 r7Var = this.s0;
                if (z) {
                    r7Var.T(9);
                } else {
                    r7Var.u(9);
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

    public final void a1(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        cn8 cn8Var = this.m7;
        if (cn8Var != null) {
            if (cn8Var.a(i) || this.m7.e(i)) {
                boolean z = apa.a;
                if (tuh.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (apa.v0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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
        this.r6.addListener(new yl8(this, (byte) 7));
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
            w22 w22Var = this.e2;
            if (w22Var != null) {
                uz uzVar = w22Var.b;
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
            CharSequence text = d0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.D7 && !TextUtils.equals(this.E7, text) && this.d.S(this.R4) != 0 && this.d.G() > 0) {
                this.D7 = false;
            }
            zz6 e0 = zz6.e0(this.X);
            yv1 yv1Var = this.n4;
            if (yv1Var != null && ((encryptedChat = yv1Var.h) == null || nm.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.E7 = charSequence;
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                bw6Var.a = charSequence;
                bw6Var.n = Z;
            } else if (obj instanceof fw6) {
                fw6 fw6Var = (fw6) obj;
                fw6Var.I = charSequence;
                fw6Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                W1();
            }
            fn8 fn8Var = this.d;
            if (fn8Var != null) {
                fn8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(gn8 gn8Var) {
        int i;
        if (!nm.S1() && gn8Var != null && gn8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            rqa rqaVar = gn8Var.m;
            clippingImageViewArr[1] = rqaVar;
            rqaVar.setAdditionalTranslationY(gn8Var.n);
        }
        return clippingImageViewArr;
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
                    an3 an3Var = new an3(null);
                    an3Var.s2 = url;
                    ((LaunchActivity) this.H).v0(an3Var, false, true);
                    A(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof b7f) || nm.I3(url))) {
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
                ug4.g(e, true);
            }
            try {
                ze o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new jk8(this, (byte) 0));
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.s53 r31, defpackage.tv6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, s53, tv6):void");
    }

    public final jd1 d0() {
        fn8 fn8Var = this.d;
        if (fn8Var != null && fn8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
    }

    public final void d1(gn8 gn8Var) {
        if (this.y2) {
            x1(true);
        }
        dc7 dc7Var = this.V4;
        if (dc7Var != null && !dc7Var.P) {
            pg4.I(this.X).g(this.V4.I0());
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
        km8 km8Var = this.X1;
        if (km8Var != null) {
            km8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        cu5 cu5Var = this.l5;
        if (cu5Var != null) {
            cu5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        d96 d96Var = this.f2;
        if (d96Var != null) {
            d96Var.a();
            this.f2 = null;
        }
        rn rnVar = this.n2;
        if (rnVar != null) {
            rnVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            ml8 ml8Var = this.a1[i];
            if (ml8Var != null) {
                ml8Var.d(-1, false, true);
            }
        }
        y1(0);
        nl8 nl8Var = this.g8;
        if (nl8Var != null) {
            nl8Var.a();
        }
        this.r1.d(0, false);
        this.E4.e0(null);
        this.H4.a();
        this.D4.e0(null);
        this.G4.a();
        this.F4.e0(null);
        this.I4.a();
        this.i0.post(new bk8(this, gn8Var, (byte) 0));
        fn8 fn8Var = this.d;
        if (fn8Var != null) {
            fn8Var.F();
        }
        mk5 mk5Var = this.p1;
        mk5Var.d.clear();
        mk5Var.e.clear();
        mk5Var.c.clear();
        fn8 fn8Var2 = this.d;
        if (fn8Var2 != null) {
            fn8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.C8 = 0.0f;
        this.D8 = 1.0f;
        if (gn8Var != null) {
            gn8Var.a.t0(true, true);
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
        if ((eVar instanceof yv1) && qe2.V(((yv1) eVar).e)) {
            o41 f = new v41(frameLayout, this.z2).f(mk7.w1(this.X).r4.z1.f(), new pk8(this, (byte) 2));
            f.w = new pk8(this, (byte) 3);
            this.A7 = f.j();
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
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void e1(defpackage.dc7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.au5 r24, defpackage.au5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.gn8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(dc7, org.telegram.tgnet.TLRPC$FileLocation, au5, au5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, gn8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
        dc7 dc7Var = this.V4;
        if (dc7Var != null && dc7.Z4(dc7Var.k) && pg4.I(this.V4.K1).V(this.e5[0])) {
            zeVar.X = fj6.M0(2131746735, null);
        } else {
            zeVar.X = fj6.M0(2131746749, null);
        }
        c2(alertDialog$Builder);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    @Override
    public final void f0() {
        F0();
    }

    public final void f1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.H != null && this.o2) {
            try {
                dc7 dc7Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (dc7Var != null) {
                    boolean Z4 = dc7.Z4(dc7Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        pg4.I(this.X);
                        file = pg4.P(this.V4.k, false, true);
                    }
                    z2 = Z4;
                } else if (this.c5 != null) {
                    pg4.I(this.X);
                    au5 au5Var = this.c5;
                    if (au5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = au5Var.f;
                    }
                    String p0 = p0(au5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = pg4.M(tL_fileLocationToBeDeprecated, p0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        pg4.I(this.X);
                        au5 au5Var2 = this.c5;
                        if (au5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = au5Var2.f;
                        }
                        file = pg4.M(tL_fileLocationToBeDeprecated2, p0(au5Var2), false, true);
                    }
                } else {
                    cn8 cn8Var = this.m7;
                    if (cn8Var != null) {
                        file = cn8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(pg4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        dc7 dc7Var2 = this.V4;
                        if (dc7Var2 != null) {
                            intent.setType(dc7Var2.y1());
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
                    this.H.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744982, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void f2(final jd1 jd1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        fn8 fn8Var = this.d;
        if (fn8Var != null && fn8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = nm.M(f);
        float f3 = 1.0f;
        if (jd1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            jd1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            jd1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            jd1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            jd1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (jd1Var.getTag() == null) {
                if (jd1Var.getVisibility() != 0) {
                    jd1Var.setVisibility(0);
                    jd1Var.setAlpha(this.T0.getAlpha());
                    jd1Var.setTranslationY(f4);
                }
                jd1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        jd1 jd1Var2 = jd1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.m9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                jd1Var2.setAlpha(alpha2 * animatedFraction);
                                if (jd1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout = photoViewer.f8;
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
                                Drawable[] drawableArr2 = PhotoViewer.m9;
                                float alpha3 = photoViewer.T0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                jd1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (jd1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout2 = photoViewer.f8;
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
                }).setDuration(420L).setInterpolator(i63.h).start();
            }
        } else if (jd1Var.getTag() != null) {
            jd1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    jd1 jd1Var2 = jd1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.m9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            jd1Var2.setAlpha(alpha2 * animatedFraction);
                            if (jd1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout = photoViewer.f8;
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
                            Drawable[] drawableArr2 = PhotoViewer.m9;
                            float alpha3 = photoViewer.T0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            jd1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (jd1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout2 = photoViewer.f8;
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
            }).setDuration(420L).setInterpolator(i63.h).withEndAction(new gd1(jd1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        jd1Var.setTag(num);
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
        tv6 tv6Var;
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
        canvas.translate(Z(this.w4), a0(this.w4));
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
        s53 s53Var = this.H1;
        int i = s53Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = s53Var.j;
        float f17 = s53Var.k;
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
        bg2 bg2Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && ((tv6) bg2Var.d) != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float z = sh4.z((f11 * f12) / f20, f25, 0.0f, f25);
            float z2 = sh4.z((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.g2 == 1 || s53Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                tv6 tv6Var2 = (tv6) bg2Var.d;
                if (tv6Var2 != null && tv6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                an8 an8Var = this.I2;
                if (an8Var != null) {
                    an8Var.setScaleX(this.F2.getScaleX());
                }
            }
            tv6 tv6Var3 = (tv6) bg2Var.d;
            if (tv6Var3 != null) {
                f6 = tv6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f24 / min) / sh4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(s53Var.d * f7, s53Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(mob.C(s53Var.b, f18, min, f7), mob.C(s53Var.c, f19, min, f7));
            float f27 = s53Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (tv6Var = (tv6) bg2Var.d) != null && tv6Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, sh4.h(f9, f5, 4.0f * f5, 0.25f));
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
        fn8 fn8Var = this.d;
        boolean z5 = false;
        if (fn8Var != null && fn8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        ql8 ql8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(ql8Var, z4, z2, this.M7);
        rl8 rl8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        f2(rl8Var, z5, z2, this.N7);
    }

    public float getAnimationValue() {
        return this.n6;
    }

    public final Size h() {
        float f;
        int i;
        int round;
        int round2;
        if (this.n8 == 1) {
            return new Size(this.q8, this.r8);
        }
        int i2 = this.m8;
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
        if (this.q8 > this.r8) {
            i = this.q8;
        } else {
            i = this.r8;
        }
        float f2 = f / i;
        if (this.m8 == this.n8 - 1 && f2 >= 1.0f) {
            round2 = this.q8;
            round = this.r8;
        } else {
            round = Math.round((this.r8 * f2) / 2.0f) << 1;
            round2 = Math.round((this.q8 * f2) / 2.0f) << 1;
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
                    pm8 pm8Var = this.j0;
                    if (pm8Var == null || !pm8Var.y || !pm8Var.K) {
                        return;
                    }
                }
                q1();
                return;
            }
            ug4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void h2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h2(boolean, boolean):void");
    }

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        pm8 pm8Var;
        if (this.J2 != null || ((pm8Var = this.j0) != null && pm8Var.y)) {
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
            this.o8 = this.m8;
        }
        AnimatorSet animatorSet = this.i8;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.i8 = new AnimatorSet();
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
            this.c8.setTag(1);
            AnimatorSet animatorSet2 = this.i8;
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
            this.c8.setTag(null);
            AnimatorSet animatorSet3 = this.i8;
            hn8 hn8Var = this.c8;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(hn8Var, property3, 0.0f, nm.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.d8, property3, 0.0f, nm.M(166.0f));
            View view4 = this.n0;
            Property property4 = View.ALPHA;
            if (this.U4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.i8.addListener(new gm8(this, z, (byte) 3));
        this.i8.setDuration(200L);
        this.i8.setInterpolator(nm.G);
        this.i8.start();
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

    public final boolean j(dc7 dc7Var) {
        bxb bxbVar;
        if (dc7Var.k != null && dc7Var.j1() > 0 && this.w == 0 && dc7Var.T == 0 && !dc7Var.r1 && !dc7.o4(dc7Var.k) && !dc7Var.E4()) {
            yv1 yv1Var = this.n4;
            if (yv1Var == null || (!yv1Var.u8() && this.n4.k4 == 0)) {
                long E0 = dc7.E0(dc7Var.k);
                if (E0 < 0) {
                    bxbVar = mk7.w1(this.X).O0(Long.valueOf(-E0));
                } else {
                    bxbVar = null;
                }
                return dc7Var.u(bxbVar);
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
        final dc7 dc7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!k()) {
            return;
        }
        dc7 dc7Var2 = this.V4;
        File file2 = null;
        if (dc7Var2 != null) {
            if (dc7Var2.t() && !this.V4.i3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.c4()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean Z4 = dc7.Z4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                pg4.I(this.X);
                file2 = pg4.P(this.V4.k, false, true);
            }
            dc7Var = dc7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = Z4;
        } else {
            file = null;
            dc7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new x(this, this.R4, new ArrayList(this.a7), this.d);
            tm8 tm8Var = new tm8();
            tm8Var.c = false;
            v2(false, true, tm8Var);
            nm.i3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    y30 y30Var;
                    Drawable[] drawableArr = PhotoViewer.m9;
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
                    bw6 bw6Var = new bw6(i, absolutePath, intValue, z6, 0, 0);
                    bw6Var.m(N0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new om8(photoViewer, photoViewer.d, dc7Var, bw6Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.P7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    yv1 yv1Var = photoViewer.n4;
                    if (yv1Var != null && yv1Var.e0 != null && yv1Var.g8()) {
                        photoViewer.n4.e0.X();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(bw6Var), 0, null);
                    fq0 fq0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    fq0Var.setTranslationY(nm.M(f));
                    ml3 ml3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    ml3Var.setTranslationY(nm.M(f2));
                    photoViewer.J.setTranslationY(-y30Var.getHeight());
                    ym8 ym8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    ym8Var.setTranslationY(nm.M(f3));
                    photoViewer.F();
                    photoViewer.r2();
                    photoViewer.P7 = (byte) 0;
                }
            }, tm8Var.a);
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
                fn8 fn8Var = this.d;
                if (fn8Var != null) {
                    a = fn8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            qk.H(this.H, j, -1L, 0, false, new gk8(this), null, new nk(-1, -14342875, 520093695, -1, -115203550, 620756991, yle.v0(null, yle.Bi, false), yle.v0(null, yle.xi, false), yle.v0(null, yle.zi, false)), null);
        }
    }

    public final boolean k() {
        yv1 yv1Var = this.n4;
        if (yv1Var != null) {
            if (yv1Var.f == null) {
                bxb bxbVar = yv1Var.e;
                if (bxbVar != null && !qe2.r0(bxbVar)) {
                    if (qe2.p(this.n4.e) || qe2.u(this.n4.e)) {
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

    public final void k1(ArrayList arrayList, int i, ra8 ra8Var) {
        n1(null, null, null, null, null, arrayList, null, i, ra8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        yff yffVar;
        dc7 dc7Var;
        boolean z2;
        bn8 bn8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        yv1 yv1Var = this.n4;
        if (yv1Var != null && yv1Var.e0 != null && yv1Var.getFragmentView() != null) {
            ts1 ts1Var = this.n4.e0;
            if (ts1Var.r3) {
                ts1Var.n2();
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
        if (arrayList.size() == 1 && (yffVar = this.J2) != null && yffVar.S() > 1500 && (dc7Var = this.V4) != null && dc7.Z4(dc7Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            dc7 dc7Var2 = (dc7) arrayList.get(0);
            String K = qe2.K(mk7.w1(this.X).O0(Long.valueOf(-dc7.E0(dc7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                zt6.x(sb, mk7.w1(this.X).S2, "/", K, "/");
                sb.append(dc7Var2.j1());
                str = sb.toString();
            }
        }
        vl8 vl8Var = new vl8(this, this.H, this.n4, arrayList, str, num, bn8Var, z);
        vl8Var.s0(false);
        vl8Var.getWindow().setSoftInputMode(48);
        nm.i3(new oc8(this, vl8Var, (byte) 10), 250L);
        vl8Var.show();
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
        li8 li8Var = this.G1;
        if (li8Var != null && (animatorSet = li8Var.s) != null) {
            animatorSet.cancel();
            li8Var.s = null;
            li8Var.f = false;
        }
    }

    public final defpackage.lj2 l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():lj2");
    }

    public final void l1(TLRPC.FileLocation fileLocation, au5 au5Var, zm8 zm8Var) {
        n1(null, fileLocation, au5Var, null, null, null, null, 0, zm8Var, null, 0L, 0L, 0L, true, null, null);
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
        fdb fdbVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            fdbVar.animate().setListener(null).cancel();
            fdb fdbVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fdbVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            sl8 sl8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            sl8Var.setVisibility(i3);
            sl8 sl8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            sl8Var2.setAlpha(f3);
        } else if (z) {
            if (fdbVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (fdbVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new wl4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new wl4(this.u5)).start();
        }
        fdb fdbVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        fdbVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.J7) {
            z3 = true;
        } else {
            z3 = false;
        }
        um8 um8Var = this.v5;
        if (!z2) {
            um8Var.animate().setListener(null).cancel();
            um8 um8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            um8Var2.setVisibility(i);
            um8 um8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            um8Var3.setAlpha(f2);
        } else if (z3) {
            if (um8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (um8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new wl4(this.v5)).start();
        }
        um8 um8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        um8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.J7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        fdb fdbVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        fdbVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        um8 um8Var5 = this.A5;
        if (!z2) {
            um8Var5.animate().setListener(null).cancel();
            um8 um8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            um8Var6.setVisibility(i4);
            um8 um8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            um8Var7.setAlpha(f4);
            um8 um8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            um8Var8.setScaleX(f);
            um8 um8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            um8Var9.setScaleY(f5);
        } else if (z6) {
            if (um8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                nu8.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), i63.h, 400L);
            }
        } else if (um8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            nu8.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new wl4(this.A5)), i63.h, 400L);
        }
        um8 um8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        um8Var10.setTag(num3);
    }

    public final void m() {
        if (this.g2 == 11) {
            um8 um8Var = this.v5;
            if (um8Var.r0 == 2) {
                um8Var.setCutOutState(true);
                h2(true, true);
                this.r5.g();
                this.i0.invalidate();
            }
        }
    }

    public final defpackage.ydf m0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.m0():ydf");
    }

    public final boolean m1(dc7 dc7Var, yv1 yv1Var, long j, long j2, long j3, zm8 zm8Var) {
        return n1(dc7Var, null, null, null, null, null, null, 0, zm8Var, yv1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        pm8 pm8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((pm8Var = this.j0) == null || !pm8Var.y || pm8Var.w.isEmpty())) {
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
        bm8 bm8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        bm8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        bm8 bm8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bm8Var2, property, f);
        bm8 bm8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bm8Var3, property2, f2);
        bm8 bm8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bm8Var4, property3, f4);
        bm8 bm8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = nm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(bm8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(i63.h);
        this.w3.addListener(new yl8(this, (byte) 1));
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
        pm8 pm8Var = this.j0;
        if (pm8Var != null && pm8Var.y) {
            return pm8Var.getCurrentPosition();
        }
        yff yffVar = this.J2;
        if (yffVar == null) {
            return 0L;
        }
        return yffVar.S();
    }

    public final boolean n1(dc7 dc7Var, TLRPC.FileLocation fileLocation, au5 au5Var, au5 au5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, fn8 fn8Var, yv1 yv1Var, long j, long j2, long j3, boolean z, cn8 cn8Var, Integer num) {
        TLRPC.Message message;
        fn8 fn8Var2;
        lu1 lu1Var;
        lu1 lu1Var2;
        lu1 lu1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((fn8Var != null || !photoViewer.q()) && (dc7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || au5Var != null || cn8Var != null))) {
            gn8 M = fn8Var.M(dc7Var, fileLocation, i, true, false);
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
                if ((yv1Var != null && yv1Var.h != null) || ((photoViewer.B5 != 0 && mk7.w1(photoViewer.X).I2(photoViewer.B5)) || ((dc7Var != null && (mk7.w1(photoViewer.X).I2(dc7.E0(dc7Var.k)) || ((message = dc7Var.k) != null && message.noforwards))) || ((dc7Var != null && dc7Var.J2()) || photoViewer.N0(cn8Var))))) {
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
                photoViewer.D7 = false;
                photoViewer.y2 = false;
                photoViewer.S = true;
                photoViewer.T = false;
                photoViewer.C3 = true;
                photoViewer.H2 = false;
                photoViewer.n4 = yv1Var;
                photoViewer.v4 = num != null;
                ol8 ol8Var = photoViewer.k1;
                if (ol8Var != null) {
                    ol8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                dn8 dn8Var = photoViewer.R;
                if (dn8Var != null) {
                    dn8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                zia ziaVar = photoViewer.Q7;
                if (ziaVar != null) {
                    ziaVar.a();
                    photoViewer.Q7 = null;
                }
                zia ziaVar2 = (zia) new fw0(ex7.f(photoViewer.X), photoViewer).b;
                ziaVar2.d(ex7.r4);
                ziaVar2.b(ex7.b2);
                ziaVar2.b(ex7.a2);
                ziaVar2.b(ex7.y3);
                ziaVar2.b(ex7.Z1);
                ziaVar2.b(ex7.Y);
                ziaVar2.b(ex7.X);
                ziaVar2.b(ex7.k3);
                ziaVar2.b(ex7.v);
                ziaVar2.b(ex7.e2);
                ziaVar2.b(ex7.d2);
                ziaVar2.b(ex7.o0);
                ziaVar2.b(ex7.A1);
                photoViewer.Q7 = ziaVar2;
                photoViewer.d = fn8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (yv1Var == null || (lu1Var3 = yv1Var.H0) == null || !lu1Var3.R) ? null : yv1Var.J3;
                photoViewer.I5 = (yv1Var == null || (lu1Var2 = yv1Var.H0) == null || !lu1Var2.R) ? null : yv1Var.M3;
                photoViewer.J5 = (yv1Var == null || (lu1Var = yv1Var.H0) == null || !lu1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = cn8Var;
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
                    if (dc7Var != null) {
                        int i2 = dc7Var.K1;
                        rn l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (dc7.Z4(dc7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.v0();
                                if (MediaController.x().H(dc7Var)) {
                                    photoViewer.h3 = dc7Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !pg4.I(i2).W(dc7Var.I0(), true) && (photoViewer.n2.s() || !pg4.I(i2).W(dc7Var.I0(), false));
                                photoViewer.n2 = null;
                            } else if (dc7Var.v2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (cn8Var != null) {
                        rn l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && cn8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.v0();
                            TLObject d = cn8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !pg4.I(photoViewer.X).W(document, true) && (photoViewer.n2.s() || !pg4.I(photoViewer.X).W(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.e1(dc7Var, fileLocation, au5Var, au5Var2, arrayList, arrayList2, list, i, M);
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
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new s(this, c0, layoutParams2, f, M, f2, fn8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((fn8Var2 = photoViewer.d) == null || !fn8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(dc7Var, fileLocation, au5Var, au5Var2, arrayList, arrayList2, list, i, M);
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
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new u(photoViewer, fn8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(fj6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return false;
    }

    public final void n2(boolean z, boolean z2) {
        int i;
        FrameLayout frameLayout = this.f8;
        Integer num = null;
        if (!z2) {
            frameLayout.animate().setListener(null).cancel();
            FrameLayout frameLayout2 = this.f8;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            this.g8.setTranslationY(0.0f);
            this.f8.setAlpha(this.T0.getAlpha());
        } else if (z) {
            if (frameLayout.getTag() == null) {
                if (this.f8.getVisibility() != 0) {
                    this.f8.setVisibility(0);
                    this.f8.setAlpha(this.T0.getAlpha());
                    this.g8.setTranslationY(nm.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.O7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.O7.cancel();
                }
                nl8 nl8Var = this.g8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nl8Var, View.TRANSLATION_Y, nl8Var.getTranslationY(), 0.0f);
                this.O7 = ofFloat;
                ofFloat.setDuration(220L);
                this.O7.setInterpolator(i63.f);
                this.O7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.O7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.O7.cancel();
            }
            nl8 nl8Var2 = this.g8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nl8Var2, View.TRANSLATION_Y, nl8Var2.getTranslationY(), nm.M(58.0f));
            this.O7 = ofFloat2;
            ofFloat2.addListener(new wl4(this.f8));
            this.O7.setDuration(220L);
            this.O7.setInterpolator(i63.f);
            this.O7.start();
        }
        FrameLayout frameLayout3 = this.f8;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.f8.setTranslationY(this.T0.getTranslationY() - (this.Y1.getAlpha() * h50.d(46.0f, this.Y1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.f8;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void o() {
        TextureView textureView;
        if (this.j8 != -1 && (textureView = this.F2) != null) {
            this.j8 = -1L;
            this.D2.animate().alpha(1.0f).setInterpolator(i63.j).setDuration(85L).setListener(new wa8(this, textureView.getBitmap(), (byte) 1)).start();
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
                jArr[0] = ((n8a) arrayList.get(i)).b.size;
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
            return ((au5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        dc7 dc7Var = (dc7) arrayList5.get(i);
        TLRPC.Message message = dc7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            aec aecVar = message.action;
            if (aecVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return aecVar.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = pg4.y(dc7Var.p0, nm.b1(false), false, null, false);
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
            TLRPC.MessageMedia messageMedia = dc7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = pg4.y(document.thumbs, 90, false, null, false);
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
                    TLRPC.PhotoSize y3 = pg4.y(photo.sizes, nm.b1(false), false, null, true);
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
            } else if (((dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) && dc7.s1(dc7Var.k).photo != null) || ((dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && dc7.s1(dc7Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = pg4.y(dc7Var.p0, nm.b1(true), false, null, true);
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
            } else if (dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) dc7.s1(dc7Var.k)).photo;
            } else {
                if (dc7Var.I0() != null && dc7.k3(dc7Var.I0())) {
                    TLRPC.PhotoSize y5 = pg4.y(dc7Var.I0().thumbs, 90, false, null, false);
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

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, fn8 fn8Var) {
        return n1((dc7) arrayList.get(i), null, null, null, arrayList, null, null, i, fn8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        yff yffVar;
        if (this.v1 && (yffVar = this.J2) != null && !yffVar.c0() && !U0()) {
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
            c.q(awg.i(this.z2));
            c.s(nm.M(20.0f));
            c.r(nm.M(7.0f));
            int M = nm.M(54.0f);
            int M2 = nm.M(54.0f);
            Matrix matrix = vm0.a;
            this.M = new um0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            u0i.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final void p1(List list, int i, int i2, boolean z, fn8 fn8Var, yv1 yv1Var) {
        boolean z2;
        vo voVar;
        int i3 = i2;
        this.l2 = z;
        ml3 ml3Var = this.W0;
        int i4 = 0;
        if (ml3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ml3Var.getLayoutParams();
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
            this.J7 = false;
            ImageView imageView = this.g1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            um8 um8Var = this.A5;
            if (um8Var != null) {
                um8Var.m(false, false);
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
            this.d = fn8Var;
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
            this.d = fn8Var;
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
            en8 en8Var = this.Q;
            if (en8Var != null && (voVar = en8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                voVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, fn8Var, yv1Var, 0L, 0L, 0L, true, null, null);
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
        z4d z4dVar;
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    n8a n8aVar = (n8a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(n8aVar.b.dc_id);
                    sb.append("_");
                    return zt6.r(sb, n8aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof fw6) {
                                fw6 fw6Var = (fw6) obj;
                                TLRPC.PhotoSize photoSize = fw6Var.L;
                                if (photoSize != null) {
                                    return pg4.t(null, photoSize);
                                }
                                TLRPC.Document document = fw6Var.J;
                                if (document != null) {
                                    return pg4.t(null, document);
                                }
                                return Utilities.a(fw6Var.C) + "." + zt5.x(fw6Var.C, "jpg");
                            } else if (obj instanceof ntb) {
                                ntb ntbVar = (ntb) obj;
                                TLRPC.Document document2 = ntbVar.document;
                                if (document2 != null) {
                                    return pg4.t(null, document2);
                                }
                                TLRPC.Photo photo = ntbVar.photo;
                                if (photo != null) {
                                    return pg4.t(null, pg4.y(photo.sizes, nm.b1(false), false, null, false));
                                }
                                if (ntbVar.content instanceof a5d) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(ntbVar.content.url));
                                    sb2.append(".");
                                    z4d z4dVar2 = ntbVar.content;
                                    sb2.append(zt5.x(z4dVar2.url, pg4.J(z4dVar2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        cn8 cn8Var = this.m7;
                        if (cn8Var != null) {
                            return cn8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        au5 au5Var = (au5) arrayList2.get(i);
                        au5 au5Var2 = (au5) this.d7.get(i);
                        if (au5Var != null) {
                            if (au5Var2 != null && au5Var2 != au5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(au5Var2.f.volume_id);
                                sb3.append("_");
                                return mob.k(sb3, au5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(au5Var.f.volume_id);
                            sb4.append("_");
                            return mob.k(sb4, au5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((dc7) arrayList3.get(i)).k;
                    Pattern pattern = pg4.M;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = pg4.y(arrayList4, nm.b1(false), false, null, false)) != null) {
                                    return pg4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return pg4.t(null, dc7.s1(message).document);
                        } else {
                            if (dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = dc7.s1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = pg4.y(arrayList5, nm.b1(true), false, null, true)) != null) {
                                    return pg4.t(null, y2);
                                }
                                return "";
                            } else if (dc7.s1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (dc7.s1(message).webpage.document != null) {
                                    return pg4.t(null, dc7.s1(message).webpage.document);
                                }
                                if (dc7.s1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = dc7.s1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = pg4.y(arrayList6, nm.b1(false), false, null, false)) != null) {
                                        return pg4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((dc7.s1(message) instanceof TLRPC.TL_messageMediaInvoice) && (z4dVar = ((TLRPC.TL_messageMediaInvoice) dc7.s1(message)).webPhoto) != null) {
                                return Utilities.a(z4dVar.url) + "." + zt5.x(z4dVar.url, pg4.J(z4dVar.mime_type));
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
        yff yffVar = this.J2;
        if (yffVar != null) {
            yffVar.f0();
            return;
        }
        pm8 pm8Var = this.j0;
        if (pm8Var != null) {
            pm8Var.d();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.V4 != null) {
            x1(false);
            pg4.I(this.X).g(this.V4.I0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                pg4.I(this.X).g((TLRPC.Document) d);
            }
        }
        mk5 mk5Var = this.p1;
        if (mk5Var != null) {
            mk5Var.setAnimateBackground(true);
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
            if (gj2.M().R()) {
                gj2.M().i0(l0());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void r(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            qo8 qo8Var = this.z3;
            if (qo8Var != null) {
                qo8Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 8));
                this.z3.invalidate();
            }
        } else if (this.J3 == 2) {
            ImageView imageView = this.A3;
            if (imageView != null && !this.g9) {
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
            fm8 fm8Var = this.C2;
            if (fm8Var != null) {
                int[] iArr = this.D3;
                fm8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                an8 an8Var = this.I2;
                if (an8Var != null) {
                    an8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xj8(this, (byte) 5));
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
                an8 an8Var2 = this.I2;
                if (an8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(an8Var2, property, 1.0f));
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
                animatorSet.addListener(new xl8(this, view, (byte) 1));
                animatorSet.start();
                tm8 tm8Var = new tm8();
                tm8Var.c = false;
                tm8Var.d = false;
                tm8Var.a = (short) 250;
                tm8Var.b = decelerateInterpolator;
                v2(true, true, tm8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final au5 r0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((n8a) arrayList.get(i)).b.size;
                    }
                    n8a n8aVar = (n8a) arrayList.get(i);
                    if (n8aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = n8aVar;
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
                        return (au5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        dc7 dc7Var = (dc7) arrayList4.get(i);
                        TLRPC.Message message = dc7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = pg4.y(dc7Var.p0, nm.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return au5.f(y, dc7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = dc7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return au5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = pg4.y(photo.sizes, nm.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return au5.f(y2, dc7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((dc7.s1(message) instanceof TLRPC.TL_messageMediaPhoto) && dc7.s1(dc7Var.k).photo != null) || ((dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && dc7.s1(dc7Var.k).webpage != null)) {
                                if (dc7.H3(dc7Var.k)) {
                                    return au5.b(dc7Var.I0());
                                }
                                TLRPC.PhotoSize y3 = pg4.y(dc7Var.p0, nm.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return au5.f(y3, dc7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return au5.p(wyf.c(((TLRPC.TL_messageMediaInvoice) dc7.s1(dc7Var.k)).webPhoto));
                            } else {
                                if (dc7Var.I0() != null) {
                                    TLRPC.Document I0 = dc7Var.I0();
                                    if (this.E5 == 5) {
                                        return au5.b(I0);
                                    }
                                    if (dc7.k3(dc7Var.I0())) {
                                        TLRPC.PhotoSize y4 = pg4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return au5.c(y4, I0);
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
        ic9 x;
        bg2 bg2Var = this.Z4;
        ArrayList arrayList = (ArrayList) bg2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wdf wdfVar = (wdf) ((ArrayList) bg2Var.f).get(i);
                if (wdfVar.a == 0 && (wdfVar.b & 1) != 0) {
                    View view = wdfVar.I;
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
        jm8 jm8Var;
        int i2;
        jm8 jm8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        li8 li8Var = this.G1;
        if (li8Var != null) {
            li8Var.setVisibility(4);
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
        bg2 bg2Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = nm.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (jm8Var2.getAdditionalTop() / 2.0f) + M;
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
                    float additionalTop = (jm8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                tv6 tv6Var = (tv6) bg2Var.d;
                if (tv6Var != null) {
                    int i6 = tv6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * tv6Var.e);
                    i2 = (int) (n * tv6Var.f);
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
        jm8 jm8Var3 = this.P1;
        if (jm8Var3 != null) {
            if (this.g2 == 11 && (bg2Var == null || ((tv6) bg2Var.d) == null)) {
                z = true;
            } else {
                z = false;
            }
            jm8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(nm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-nm.M(12.0f), f);
        ofFloat.addUpdateListener(new xj8(this, (byte) 7));
        ofFloat2.addUpdateListener(new xj8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, fp.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.i0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new yl8(this, (byte) 3));
        this.r6.start();
    }

    public final void s() {
        gn8 gn8Var = this.f5;
        if (gn8Var != null) {
            gn8Var.a.t0(true, true);
        }
        fn8 fn8Var = this.d;
        gn8 gn8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (fn8Var != null) {
            dc7 dc7Var = this.V4;
            au5 au5Var = this.b5;
            if (au5Var != null) {
                tL_fileLocationToBeDeprecated = au5Var.f;
            }
            gn8Var2 = fn8Var.M(dc7Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = gn8Var2;
        if (gn8Var2 != null && !gn8Var2.s) {
            gn8Var2.a.t0(false, true);
        }
    }

    public final void s1() {
        yff yffVar = this.J2;
        if (yffVar != null) {
            yffVar.g0();
            return;
        }
        pm8 pm8Var = this.j0;
        if (pm8Var != null) {
            pm8Var.e();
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
        dc7 dc7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        dc7 dc7Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((dc7Var = this.V4) == null || !dc7Var.E4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    dc7 dc7Var3 = (dc7) arrayList.get(i4);
                    if (!dc7.Z4(dc7Var3.k) && !dc7Var3.s5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (dc7Var3.s5() && (dc7Var2 = this.V4) != null && dc7Var2.j1() == dc7Var3.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = dc7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = dc7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = dc7Var3.I0();
                        if (I0 != null) {
                            int size = I0.attributes.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    break;
                                }
                                u0c u0cVar = I0.attributes.get(i5);
                                if (u0cVar instanceof b1c) {
                                    i = u0cVar.w;
                                    i2 = u0cVar.h;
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
        v77 e;
        float f;
        int i;
        v77 e2;
        v77 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.c9 = true;
        yff yffVar = this.J2;
        if (yffVar != null) {
            if (!sp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            yffVar.s0(z);
        }
        if (this.J2 != null && sp.w() && ((atomicInteger = sp.b) == null || atomicInteger.get() <= 0)) {
            sj9 e4 = sp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            sj9 e5 = sp.e();
            if (e5 == null) {
                m = false;
            } else if (!sp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            yff yffVar2 = this.J2;
            if (m) {
                yffVar2.g0();
            } else {
                yffVar2.f0();
            }
            if (this.I != null) {
                float g = sp.g();
                sj9 e6 = sp.e();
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
                    sj9 e7 = sp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            sj9 e8 = sp.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            x(true, false, f4);
        }
        zi2 zi2Var = this.A0;
        if (zi2Var != null) {
            zi2Var.a(sp.w());
        }
        this.c9 = false;
    }

    public final void u(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u(boolean):void");
    }

    public final TLRPC.Document u0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof uv6) {
                uv6 uv6Var = (uv6) obj;
                if (!uv6Var.v && !uv6Var.w && !uv6Var.u) {
                    return this.I7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.dw6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, dw6, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, tm8.e);
    }

    public final void v(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        ve8 ve8Var;
        final File file;
        final ve8 ve8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        ve8 ve8Var3;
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
                    ?? r4 = (dc7) this.a7.get(i2);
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
                    if ((dc7.s1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && dc7.s1(r4.k).webpage != null && dc7.s1(r4.k).webpage.document == null) {
                        ve8Var3 = new ve8(this, o0(i2, null), (byte) 8);
                    } else {
                        ve8Var3 = new ve8(this, r4.k, (byte) 9);
                    }
                    if (dc7.Z4(r4.k)) {
                        if ((apa.v0 && r4.B() && !gj3.B(dc7.E0(r4.k))) || r4.P2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ve8 ve8Var4 = ve8Var3;
                        z4 = z10;
                        ve8Var = r4;
                        file = null;
                        file4 = file3;
                        ve8Var2 = ve8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        ve8Var = r4;
                        file = null;
                        file4 = file3;
                        ve8Var2 = ve8Var3;
                        z4 = false;
                    }
                } else {
                    this.a1[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.a5 != null) {
                    if (i2 >= 0 && i2 < this.j7.size()) {
                        ntb ntbVar = (ntb) this.j7.get(i2);
                        if (!ntbVar.type.equals("video") && !dc7.Y4(ntbVar.document)) {
                            if (ntbVar.document != null) {
                                file2 = new File(pg4.B(3), this.e5[i]);
                            } else if (ntbVar.photo != null) {
                                file2 = new File(pg4.B(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (ntbVar.document != null) {
                                pg4.I(this.X);
                                file2 = pg4.L(ntbVar.document);
                            } else if (ntbVar.content instanceof a5d) {
                                file2 = new File(pg4.B(4), Utilities.a(ntbVar.content.url) + "." + zt5.x(ntbVar.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(pg4.B(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            au5 au5Var = (au5) this.d7.get(i2);
                            if (au5Var != null) {
                                pg4.I(this.X);
                                M = pg4.M(au5Var.f, p0(au5Var), false, true);
                                pg4.I(this.X);
                                M2 = pg4.M(au5Var.f, p0(au5Var), true, true);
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
                            n8a n8aVar = (n8a) this.g7.get(i2);
                            pg4.I(this.X);
                            M = pg4.M(n8aVar, null, true, true);
                            pg4.I(this.X);
                            M2 = pg4.M(n8aVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(pg4.B(3), this.e5[i]);
                        file = new File(pg4.B(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        cn8 cn8Var = this.m7;
                        if (cn8Var != null) {
                            File b = cn8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && apa.v0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            ve8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            ve8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            ve8Var = null;
                            file = null;
                            ve8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    ve8Var2 = null;
                    file4 = M;
                    file = M2;
                    ve8Var = ve8Var2;
                }
                ve8Var2 = null;
                file4 = file2;
                ve8Var = ve8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = ve8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    dc7 dc7Var;
                    yv1 yv1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.m9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    ve8 ve8Var5 = ve8Var2;
                    File file8 = null;
                    if (file7 == null && ve8Var5 != null) {
                        file7 = ve8Var5.d();
                    } else if (ve8Var5 != null) {
                        file8 = ve8Var5.d();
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
                    if (!z13 && i4 != 0 && (dc7Var = r7) != null && z14 && bu3.q(photoViewer.X).b(dc7Var.k) != 0 && (((yv1Var = photoViewer.n4) == null || yv1Var.h == null) && !dc7.h6(dc7Var.k) && (I0 = dc7Var.I0()) != null)) {
                        pg4.I(photoViewer.X).a0(I0, dc7Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.m9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.e5;
                            ml8[] ml8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!pg4.I(photoViewer2.X).V(strArr[i5])) {
                                        ml8VarArr[i5].d(2, false, true);
                                    } else {
                                        ml8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    ml8VarArr[i5].d(0, z20, true);
                                }
                                Float s = zt5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                ml8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        ml8VarArr[i5].d(3, z20, true);
                                    } else {
                                        ml8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.z()) {
                                    if (!z18) {
                                        boolean V = pg4.I(photoViewer2.X).V(strArr[i5]);
                                        r7 r7Var = photoViewer2.s0;
                                        if (!V) {
                                            r7Var.u(8);
                                        } else {
                                            r7Var.T(8);
                                        }
                                    } else {
                                        photoViewer2.s0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || ml8VarArr[0].h == 0))) {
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
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                if (bw6Var.b && (!bw6Var.d() || (!bw6Var.i() && this.g2 != 11))) {
                    this.a1[i].d(3, z, true);
                    return;
                }
            }
        }
        this.a1[i].d(-1, z, true);
    }

    public final ag9 v0(boolean z) {
        po8 po8Var;
        pq4 pq4Var;
        RectF rectF = new RectF();
        if (!z && (po8Var = this.d9) != null && (pq4Var = po8Var.e) != null) {
            pq4Var.g(rectF);
        } else {
            il8 il8Var = this.l9;
            pq4.k(rectF, il8Var.L(), il8Var.a0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void v1() {
        fdb fdbVar = this.r5;
        if (fdbVar != null && this.g2 == 11) {
            if (this.J7) {
                fdbVar.c();
            } else {
                fdbVar.m(this.E4.m(), this.E4.Y, j0(this.w4), h0(), new fk8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.tm8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, tm8):void");
    }

    public final void w(int i) {
        vff vffVar;
        yff yffVar = this.J2;
        if (yffVar != null && yffVar.d != null && i != yffVar.l0) {
            yffVar.l0 = i;
            ArrayList arrayList = yffVar.S;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                vffVar = (vff) yffVar.S.get(i);
            } else {
                vffVar = null;
            }
            yffVar.v0(false, vffVar);
        }
        if (i == -1) {
            yff.n0(null, this.V4);
        } else {
            yff yffVar2 = this.J2;
            if (yffVar2 != null) {
                yff.n0(yffVar2.Z(i), this.V4);
            }
        }
        P2();
        this.t0.V(null, null);
        try {
            sp.b(0);
            if (gj2.M().R()) {
                gj2.M().i0(l0());
            }
            yff yffVar3 = this.J2;
            if (yffVar3 != null) {
                sp.z(yffVar3.c0());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final RenderNode w0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.Y8 == null) {
            renderNode = null;
        } else {
            renderNode = this.Z8;
            if (renderNode == null) {
                aw1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = ju3.a(nm.M(40.0f), 6.0f);
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(a, a, Shader.TileMode.CLAMP));
                this.Z8 = renderNode;
            }
            int ceil = (int) Math.ceil(this.Y8.getWidth() / 6.0f);
            int ceil2 = (int) Math.ceil(this.Y8.getHeight() / 6.0f);
            if ((!renderNode.hasDisplayList()) | renderNode.setPosition(0, 0, ceil, ceil2)) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.save();
                beginRecording.scale(ceil / this.Y8.getWidth(), ceil2 / this.Y8.getHeight());
                beginRecording.drawRenderNode(this.Y8);
                beginRecording.restore();
                renderNode.endRecording();
            }
        }
        if (renderNode == null) {
            return null;
        }
        epb epbVar = this.a9;
        epbVar.a = 0L;
        epbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            epbVar.c(f);
        }
        epbVar.a(0L);
        if (epbVar.b) {
            j = -1;
        } else {
            j = epbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.b9.f(j);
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
        if (this.L8 != null) {
            Utilities.e.a(this.L8);
            this.L8 = null;
        }
        nl8 nl8Var = this.g8;
        nl8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        nl8Var.T = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nl8Var.R = z2;
        nl8Var.K = str;
        nl8Var.L = j;
        nl8Var.d = f;
        nl8Var.e = f2;
        float f3 = nl8Var.s;
        if (f3 < f) {
            nl8Var.s = f;
        } else if (f3 > f2) {
            nl8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                nl8Var.S = open;
                nl8Var.T.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = nl8Var.T.extractMetadata(9);
            if (extractMetadata != null) {
                nl8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = nl8Var.T.extractMetadata(18);
            if (extractMetadata2 != null) {
                nl8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = nl8Var.T.extractMetadata(19);
            if (extractMetadata3 != null) {
                nl8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = nl8Var.T.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = nl8Var.b;
                nl8Var.b = nl8Var.c;
                nl8Var.c = i3;
            }
            if (nl8Var.R) {
                nl8Var.f = (float) ((j2 / 1000.0d) / nl8Var.a);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        nl8Var.invalidate();
        this.M8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.n8 = -1;
        this.p8 = 0;
        this.x8 = 25;
        this.I8 = new File(str).length();
        js3 js3Var = Utilities.e;
        rm8 rm8Var = new rm8(this, str, j, i);
        this.L8 = rm8Var;
        js3Var.b(rm8Var);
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
                    edit.remove("speed" + dc7.E0(this.V4.k) + "_" + this.V4.j1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + dc7.E0(this.V4.k) + "_" + this.V4.j1(), this.x1).commit();
                }
            }
            yff yffVar = this.J2;
            if (yffVar != null) {
                yffVar.u0(this.x1);
            }
            pm8 pm8Var = this.j0;
            if (pm8Var != null) {
                pm8Var.setPlaybackSpeed(this.x1);
            }
        }
        T1(true, z);
        if (z2) {
            this.t0.V(null, null);
        }
    }

    public final int x0() {
        return this.w2.right;
    }

    public final void x1(boolean z) {
        this.p7 = null;
        nm.r(this.r7);
        bgf bgfVar = this.o7;
        if (bgfVar != null) {
            bgfVar.j(this.X, null, null);
        }
        E0();
        int i = 0;
        this.H2 = false;
        po8 po8Var = this.d9;
        if (po8Var != null && po8Var.c == 0) {
            this.d9 = null;
            po8Var.h();
        }
        yff yffVar = this.J2;
        HashMap hashMap = o9;
        pl8 pl8Var = this.B2;
        if (yffVar != null) {
            n();
            nm.r(this.A2);
            nm.r(pl8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new in8(S));
                dc7 dc7Var = this.V4;
                if (dc7Var != null) {
                    dc7Var.u3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            nm.r(pl8Var);
            if (this.f3 != null) {
                float n0 = ((float) n0()) / ((float) A0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new in8(n0));
                dc7 dc7Var2 = this.V4;
                if (dc7Var2 != null) {
                    dc7Var2.u3 = Float.valueOf(n0);
                }
            }
        }
        bz3 bz3Var = this.Z3;
        if (bz3Var != null) {
            bz3Var.disable();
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
                ug4.g(e, true);
            }
        }
        fm8 fm8Var = this.C2;
        if (fm8Var != null) {
            try {
                this.i0.removeView(fm8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        l();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof udf) {
                udf udfVar = (udf) textureView;
                mk4 mk4Var = udfVar.b;
                if (mk4Var != null) {
                    mk4Var.postRunnable(new kk4(mk4Var, (byte) 0));
                }
                udfVar.a = null;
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
        if (!z && !this.P8 && !this.Q8) {
            Z1(false, true);
        }
        ml8 ml8Var = this.a1[0];
        while (true) {
            float[] fArr = ml8Var.n;
            if (i < fArr.length) {
                ml8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                ml8Var.a();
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
        fdb fdbVar = this.r5;
        if (fdbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(fdbVar, property, f8));
        }
        if (this.r5 != null) {
            sl8 sl8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(sl8Var, property, f7));
        }
        ml3 ml3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ml3Var, property, f3));
        ml3 ml3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(ml3Var2, property2, f4));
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
            ad1 ad1Var = this.Y1.f;
            if (ad1Var.e) {
                ad1Var.m(true);
            }
            ad1 ad1Var2 = this.Z1.f;
            if (ad1Var2.e) {
                ad1Var2.m(true);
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
            d0().p();
        }
    }

    public final void y1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.M8 != null) {
            MediaController.x().c(this.M8);
        }
        if (this.Q8 && !this.N8) {
            z = true;
        } else {
            z = false;
        }
        this.Q8 = false;
        this.O8 = false;
        this.e8.setVisibility(4);
        if (i == 1) {
            if (this.t8 == this.r8 && this.s8 == this.q8) {
                this.N8 = false;
                ml8 ml8Var = this.a1[0];
                if (ml8Var.h != 0 && ml8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ml8Var.f(z3, 0.0f);
                this.a1[0].d(3, false, true);
                if (!z) {
                    u1(this.X4, this.Y4, false, false, (dw6) this.Z4.e, false, 0L);
                    this.J2.o0(this.g8.getLeftProgress() * this.w8);
                } else {
                    this.O8 = true;
                }
            } else {
                x1(false);
                if (this.M8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new aec();
                    tL_message.dialog_id = this.G5;
                    dc7 dc7Var = new dc7(t9f.w0, tL_message, false, false);
                    this.M8 = dc7Var;
                    dc7Var.k.attachPath = new File(pg4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.M8.r0 = new ydf();
                    ydf ydfVar = this.M8.r0;
                    ydfVar.g = this.p8;
                    ydfVar.h = this.q8;
                    this.M8.r0.i = this.r8;
                    ydf ydfVar2 = this.M8.r0;
                    ydfVar2.n = this.x8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        ydfVar2.o = uri.getPath();
                    } else {
                        ydfVar2.o = uri.getPath();
                    }
                }
                ydf ydfVar3 = this.M8.r0;
                long j = this.A8;
                ydfVar3.a = j;
                long j2 = this.B8;
                ydfVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.w8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    ydfVar3.b = j + 5000000;
                }
                ydfVar3.m = this.u8;
                this.M8.r0.k = this.s8;
                this.M8.r0.l = this.t8;
                this.M8.r0.Y = true;
                this.M8.r0.w = this.w8 * 1000.0f;
                if (!MediaController.x().e0(this.M8, true, true, true)) {
                    this.N8 = true;
                }
                this.Q8 = true;
                ml8 ml8Var2 = this.a1[0];
                if (ml8Var2.h != 0 && ml8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ml8Var2.f(z2, 0.0f);
                this.a1[0].d(0, false, true);
            }
        } else {
            this.N8 = false;
            this.a1[0].d(3, false, true);
            if (i == 2) {
                u1(this.X4, this.Y4, false, false, (dw6) this.Z4.e, false, 0L);
                this.J2.o0(this.g8.getLeftProgress() * this.w8);
            }
        }
        this.i0.invalidate();
    }

    public final void y2(boolean z, boolean z2) {
        float f;
        zj8 zj8Var = this.y;
        nm.r(zj8Var);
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
                nm.i3(zj8Var, 500L);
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
        sj1 sj1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sj1Var.setAlpha(f);
        sj1 sj1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        sj1Var2.setVisibility(i);
    }

    public final void z() {
        jm8 jm8Var = this.P1;
        Activity activity = this.H;
        zj8 zj8Var = new zj8(this, (byte) 0);
        if (jm8Var.q1) {
            jm8Var.s0(false);
        } else if (jm8Var.P1) {
            jm8Var.c0(true);
        } else if (jm8Var.x0 && jm8Var.w0 != null) {
            jm8Var.n0(null, true);
        } else if (jm8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jm8Var.v1, activity);
            String M0 = fj6.M0(2131746810, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            zeVar.V = fj6.M0(2131751328, null);
            alertDialog$Builder.j(fj6.M0(2131747112, null), new t15(zj8Var, (byte) 21));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            c2(alertDialog$Builder);
        } else {
            zj8Var.run();
        }
    }

    public final int z0(int i) {
        ule uleVar = this.z2;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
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
        sj1 sj1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(sj1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new gm8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
