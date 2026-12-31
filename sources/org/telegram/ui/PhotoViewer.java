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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public class PhotoViewer implements ss7, tx4, sx4, ka4 {
    public static Drawable[] m9;
    public static final Paint n9 = new Paint(2);
    public static final HashMap o9 = new HashMap();
    public static DecelerateInterpolator p9;
    public static Paint q9;
    public static final Property r9;
    public static volatile PhotoViewer s9;
    public static volatile PhotoViewer t9;
    public mh2 A0;
    public final boolean[] A1;
    public final og8 A2;
    public ImageView A3;
    public t38 A4;
    public zh8 A5;
    public float A6;
    public c41 A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final ug8 B2;
    public final ImageView[] B3;
    public t38 B4;
    public long B5;
    public float B6;
    public int B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public kh8 C2;
    public boolean C3;
    public t38 C4;
    public boolean C5;
    public float C6;
    public final j63 C7;
    public float C8;
    public l8 D0;
    public imf D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public boolean D7;
    public float D8;
    public t6 E0;
    public d3a E1;
    public AnimatorSet E2;
    public boolean E3;
    public ImageReceiver E4;
    public byte E5;
    public float E6;
    public CharSequence E7;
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
    public pd8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public yj0 G4;
    public long G5;
    public float G6;
    public ValueAnimator G7;
    public long G8;
    public Activity H;
    public t7 H0;
    public final d43 H1;
    public boolean H2;
    public ImageView H3;
    public yj0 H4;
    public p99 H5;
    public float H6;
    public TLRPC.Document H7;
    public long H8;
    public ContextThemeWrapper I;
    public t7 I0;
    public d43 I1;
    public fi8 I2;
    public boolean I3;
    public yj0 I4;
    public String I5;
    public float I6;
    public TLRPC.Document I7;
    public long I8;
    public t30 J;
    public c8 J0;
    public d43 J1;
    public bof J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public boolean J7;
    public long J8;
    public ImageView K;
    public l30 K0;
    public wr6 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public boolean K7;
    public float K8;
    public Drawable L;
    public nve L0;
    public wr6 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public defpackage.d L7;
    public wh8 L8;
    public om0 M;
    public nve M0;
    public ge8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public final float[] M7;
    public z77 M8;
    public boolean N;
    public lh2 N0;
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
    public d16 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public ObjectAnimator O7;
    public boolean O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public oh8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public byte P7;
    public boolean P8;
    public ji8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    public r7g Q7;
    public boolean Q8;
    public ii8 R;
    public CheckBox R0;
    public nh8 R1;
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
    public final un S8;
    public boolean T;
    public xp0 T0;
    public bf T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public final ef8 T7;
    public un[] T8;
    public qg8 U;
    public FrameLayout U0;
    public di8 U1;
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
    public bof V2;
    public long V3;
    public z77 V4;
    public boolean V5;
    public byte V6;
    public Paint V7;
    public RectF V8;
    public Paint W;
    public wj3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Paint W7;
    public Matrix W8;
    public int X;
    public xc5 X0;
    public ph8 X1;
    public boolean X2;
    public lg8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public LinearGradient X7;
    public float[] X8;
    public int Y;
    public ya2 Y0;
    public vg8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public LinearGradient Y7;
    public RenderNode Y8;
    public int Z;
    public TextView Z0;
    public wg8 Z1;
    public boolean Z2;
    public jx3 Z3;
    public final re2 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public Matrix Z7;
    public RenderNode Z8;
    public final zn0 a = new zn0(0, this, t43.h, 380, false);
    public float a0;
    public final rg8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public pmb a5;
    public float a6;
    public final ArrayList a7;
    public Matrix a8;
    public final thb a9;
    public final boolean b;
    public cg8 b0;
    public bj1 b1;
    public ju5 b2;
    public boolean b3;
    public byte b4;
    public tq5 b5;
    public float b6;
    public final SparseArray[] b7;
    public final int[] b8;
    public final bm6 b9;
    public int c;
    public en0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public tq5 c5;
    public float c6;
    public final ArrayList c7;
    public mi8 c8;
    public boolean c9;
    public ki8 d;
    public ed9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final yb2 d4;
    public m2a d5;
    public float d6;
    public final ArrayList d7;
    public ya2 d8;
    public vj8 d9;
    public boolean e;
    public ed9 e0;
    public ImageView e1;
    public s12 e2;
    public String e3;
    public final VideoFramesRewinder e4;
    public final String[] e5;
    public float e6;
    public final ArrayList e7;
    public RadialProgressView e8;
    public float e9;
    public boolean f;
    public nn0 f0;
    public ImageView f1;
    public s56 f2;
    public String f3;
    public final fh8 f4;
    public li8 f5;
    public float f6;
    public final ArrayList f7;
    public FrameLayout f8;
    public boolean f9;
    public rn0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final r30 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public sg8 g8;
    public boolean g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public ln7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public TextView h8;
    public final RectF h9;
    public gi8 i0;
    public e7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public AnimatorSet i8;
    public boolean i9;
    public uh8 j0;
    public ed6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public long j8;
    public boolean j9;
    public w k0;
    public tg8 k1;
    public boolean k2;
    public boolean k3;
    public final ug8 k4;
    public wjc k5;
    public float k6;
    public tq5 k7;
    public long k8;
    public final uf8 k9;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public qi8 l3;
    public final ug8 l4;
    public vq5 l5;
    public float l6;
    public x l7;
    public long l8;
    public final pg8 l9;
    public c6 m0;
    public ArrayList m1;
    public boolean m2;
    public String m3;
    public final float[][] m4;
    public boolean m5;
    public float m6;
    public hi8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public vlf n1;
    public tn n2;
    public ValueAnimator n3;
    public wu1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public wj5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public dof o7;
    public int o8;
    public TextView p0;
    public kh5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public int p8;
    public TextView q0;
    public k4f q1;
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
    public kpa r3;
    public Runnable r4;
    public e6b r5;
    public AnimatorSet r6;
    public final ef8 r7;
    public volatile int r8;
    public boolean s;
    public t7 s0;
    public pi8 s1;
    public fr5 s2;
    public ImageView s3;
    public li8 s4;
    public ri8 s5;
    public AnimatorSet s6;
    public c8 s7;
    public volatile int s8;
    public t7 t0;
    public st t1;
    public boolean t2;
    public kof t3;
    public li8 t4;
    public ArrayList t5;
    public ux4 t6;
    public fc6 t7;
    public volatile int t8;
    public c8 u0;
    public ImageReceiver u1;
    public pf7 u2;
    public wb u3;
    public boolean u4;
    public xg8 u5;
    public boolean u6;
    public c8 u7;
    public volatile int u8;
    public x7 v0;
    public boolean v1;
    public boolean v2;
    public gh8 v3;
    public boolean v4;
    public zh8 v5;
    public final DecelerateInterpolator v6;
    public rlf v7;
    public volatile int v8;
    public int w;
    public c8 w0;
    public final ef8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public l8 w7;
    public float w8;
    public AnimatorSet x;
    public c8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final ef8 x4;
    public zh8 x5;
    public float x6;
    public l8 x7;
    public int x8;
    public final ef8 y;
    public l8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public zh8 y5;
    public float y6;
    public final ep y7;
    public volatile boolean y8;
    public c8 z0;
    public final GradientDrawable[] z1;
    public wue z2;
    public wj8 z3;
    public String z4;
    public zh8 z5;
    public float z6;
    public s56 z7;
    public volatile boolean z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public y78 d;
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
            s56 s56Var = photoViewer.z7;
            if (s56Var != null) {
                s56Var.b(!this.e);
            }
            s56 s56Var2 = photoViewer.f2;
            if (s56Var2 != null) {
                s56Var2.b(!this.e);
            }
            s12 s12Var = photoViewer.e2;
            if (s12Var != null) {
                boolean z2 = this.e;
                s12Var.K1.u();
                if (s12Var.w4 != z2) {
                    s12Var.w4 = z2;
                    g12 g12Var = s12Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                    if (g12Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !s12Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                x52 x52Var = chatAttachAlertPhotoLayout.h0;
                                if (x52Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(x52Var.isFrontface());
                                    chatAttachAlertPhotoLayout.z0(true);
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
            y78 y78Var;
            li8 li8Var;
            Drawable[] drawableArr = PhotoViewer.m9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !pm.S1() && (li8Var = photoViewer.f5) != null && li8Var.m != null) {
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
                    rectF.inset(pm.M(1.0f), pm.M(1.0f));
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
            if (getAlpha() != 0 && (y78Var = this.d) != null) {
                pm.h3(y78Var);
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
                    pm.i3(new Runnable() {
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
            textPaint.setTextSize(pm.M(15.0f));
            textPaint.setTypeface(pm.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(pm.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = pm.M(100.0f);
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
                fp fpVar = hp.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, fpVar, 0), ObjectAnimator.ofInt(textPaint, fpVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, 0.0f, 1.0f);
                    fp fpVar2 = hp.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, fpVar2, 0, 255), ObjectAnimator.ofInt(textPaint, fpVar2, 0, 255));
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
            float M = pm.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(pm.M(1.0f), measuredHeight - pm.M(14.0f), getMeasuredWidth() - pm.M(1.0f), M);
            canvas.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * pm.M(5.0f)) + pm.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int u = (int) dd8.u(1.0f, this.n, pm.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(pm.M(5.0f) + centerX, u - pm.M(5.0f), centerX - pm.M(5.0f), pm.M(5.0f) + u, paint);
                canvas.drawLine(centerX - pm.M(5.0f), u - pm.M(5.0f), pm.M(5.0f) + centerX, pm.M(5.0f) + u, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(rf6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(20.0f) + this.d, pm.M(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), 1073741824));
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
            r9 = new bg8();
        } else {
            r9 = new qx1(Float.class, "progress", (byte) 2);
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
        this.y = new ef8(this, (byte) 24);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new ed9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new rg8[3];
        this.w1 = new ef8(this, (byte) 25);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new og8(this);
        this.B2 = new ug8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new yb2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new fh8(this, videoFramesRewinder);
        this.g4 = new r30(this);
        this.k4 = new ug8(this, (byte) 1);
        this.l4 = new ug8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new ef8(this, (byte) 26);
        this.D4 = new ImageReceiver(null);
        this.E4 = new vm(this, (byte) 5);
        this.F4 = new ImageReceiver(null);
        this.G4 = new yj0(1, new ef8(this, (byte) 27));
        this.H4 = new yj0(1, new ef8(this, (byte) 27));
        this.I4 = new yj0(1, new ef8(this, (byte) 27));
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
        this.r7 = new ef8(this, (byte) 28);
        this.y7 = new ep(new int[]{ws7.r, ws7.s, ws7.Y, ws7.X, ws7.k3});
        this.C7 = new j63();
        this.M7 = new float[]{1.0f};
        this.N7 = new float[]{1.0f};
        this.T7 = new ef8(this, (byte) 29);
        this.b8 = new int[2];
        this.j8 = -1L;
        this.k8 = -1L;
        this.l8 = -1L;
        this.n8 = -1;
        this.S8 = new un(new ef8(this, (byte) 27), 180L, t43.g);
        this.a9 = new Object();
        this.b9 = new bm6();
        this.h9 = new RectF();
        this.k9 = new uf8(this, (byte) 0);
        this.l9 = new pg8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.E4.R(3);
    }

    public static boolean B0() {
        if (s9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap D(Bitmap bitmap, wr6 wr6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = wr6Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (wr6Var.e * f), (int) (wr6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && wr6Var.l) {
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
            matrix.postRotate(wr6Var.d + i8);
            matrix.postTranslate(wr6Var.a * f, wr6Var.b * f2);
            float f3 = wr6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            qe4.g(th, true);
            return null;
        }
    }

    public static boolean N0(z77 z77Var) {
        if (s9 != null && !s9.E3 && s9.e && z77Var != null && s9.V4 != null && s9.V4.j1() == z77Var.j1() && z77.E0(s9.V4.k) == z77.E0(z77Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean O0(z77 z77Var) {
        if (t9 != null && z77Var != null && t9.V4 != null && t9.V4.j1() == z77Var.j1() && z77.E0(t9.V4.k) == z77.E0(z77Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(z77 z77Var) {
        boolean z;
        if (s9 != null && !s9.E3 && s9.e && !s9.u4 && z77Var != null) {
            z77 z77Var2 = s9.V4;
            if (z77Var2 == null && s9.d != null) {
                z77Var2 = s9.d.V();
            }
            if (z77Var2 != null && z77Var2.j1() == z77Var.j1() && z77.E0(z77Var2.k) == z77.E0(z77Var.k)) {
                z = true;
                if (z && t9 != null) {
                    if (t9.e && !t9.u4 && z77Var != null && t9.V4 != null && t9.V4.j1() == z77Var.j1() && z77.E0(t9.V4.k) == z77.E0(z77Var.k)) {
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

    public static boolean Q0(pmb pmbVar) {
        if (s9 != null && s9.e && !s9.u4 && pmbVar != null && s9.a5 != null && pmbVar.id == s9.a5.id) {
            return true;
        }
        return false;
    }

    public static boolean R0(String str) {
        if (s9 != null && s9.e && !s9.u4 && str != null && str.equals(s9.g5)) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.FileLocation fileLocation) {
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

    public static int T(xr6 xr6Var) {
        if (xr6Var.d()) {
            return pm.b1(false);
        }
        return 512;
    }

    public static String W(int i, int i2) {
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

    public static String X(int i, int i2, int i3) {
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
        if (Build.VERSION.SDK_INT >= 31 && oia.o() >= 2 && !pm.n0) {
            return true;
        }
        return false;
    }

    public static boolean b2(z77 z77Var) {
        if (z77Var != null && z77.Z4(z77Var.k)) {
            if (z77Var.z0 || z77Var.y0 || z77Var.P2(true) || (z77Var.B() && oia.v0)) {
                boolean z = oia.a;
                if (a3i.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String n0(tq5 tq5Var) {
        if (tq5Var != null && tq5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer q0() {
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

    public static CharSequence t1(z77 z77Var) {
        if (z77Var.k == null) {
            return "";
        }
        Spannable Q5 = z77.Q5(wx3.m(new SpannableStringBuilder(z77Var.k.translatedText.text), ave.i2.getFontMetricsInt(), false, null, 0), z77Var.k.translatedText.entities, ave.i2.getFontMetricsInt(), false);
        if (z77.N(Q5)) {
            try {
                pm.c(Q5, 5, false, true);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        z77.h(z77Var.c4(), Q5, true, 0, 0, true);
        z77.b(Q5, z77Var.k.translatedText.entities, z77Var.c4(), true, true, true, 0);
        if (z77.Z4(z77Var.k)) {
            z77.h(z77Var.c4(), Q5, true, 3, (int) z77Var.P0(), false);
        } else if (z77Var.W3() || z77.f5(z77Var.k)) {
            z77.h(z77Var.c4(), Q5, true, 4, (int) z77Var.P0(), false);
        }
        return Q5;
    }

    public static String w0() {
        File B = le4.B(4);
        return new File(B, oia.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.A(boolean, boolean):void");
    }

    public final boolean A0() {
        if (a0(true) != 0) {
            return true;
        }
        return false;
    }

    public final float A1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int h0 = h0(this.w4);
            if (h0 == 0) {
                h0 = pm.q.x;
            }
            float h = vp1.h(20.0f, h0, 1) / h0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof ds6) {
                        ds6 ds6Var = (ds6) obj;
                        if ((ds6Var.J / 90) % 2 != 0) {
                            p = ds6Var.G;
                            n = ds6Var.F;
                        } else {
                            p = ds6Var.F;
                            n = ds6Var.G;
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
        float O = pm.O(24.0f);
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
        vj8 vj8Var = this.d9;
        if (z) {
            vj8Var.a(new un0((byte) 21));
            pm.h3(new ef8(this, (byte) 17));
            return;
        }
        vj8Var.a(new kf8(this, (byte) 3));
    }

    public final void B1() {
        if (!J0()) {
            z77 z77Var = this.V4;
            if (z77Var == null || !z77Var.E4()) {
                ug8 ug8Var = this.B2;
                pm.r(ug8Var);
                pm.i3(ug8Var, 3000L);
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
                pi8 pi8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(pi8Var, property, f3));
                pi8 pi8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -pm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(pi8Var2, property2, f4));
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
                    this.F1.addListener(new dh8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            pi8 pi8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            pi8Var3.setAlpha(f);
            pi8 pi8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -pm.M(10.0f);
            }
            pi8Var4.setTranslationY(f2);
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
        pd8 pd8Var = new pd8(this.I, this.z2);
        this.G1 = pd8Var;
        pd8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.f8) - 1, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new ng8(this));
    }

    public final void C0() {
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

    public final void C1(long j) {
        a79 x;
        re2 re2Var = this.Z4;
        ArrayList arrayList = (ArrayList) re2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zlf zlfVar = (zlf) ((ArrayList) re2Var.f).get(i);
                if (zlfVar.a == 0 && (zlfVar.b & 1) != 0) {
                    View view = zlfVar.I;
                    if ((view instanceof wf0) && (x = ((wf0) view).getImageReceiver().x()) != null) {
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
        bof bofVar;
        bof bofVar2;
        if (this.J2 == null) {
            uh8 uh8Var = this.j0;
            if (uh8Var != null && uh8Var.y) {
                z = uh8Var.K;
            } else {
                return;
            }
        } else {
            z = this.S3;
        }
        n();
        pm.r(this.B2);
        if (z) {
            q1();
        } else {
            if (this.v1) {
                if (Math.abs(this.g8.getProgress() - this.g8.getRightProgress()) < 0.01f || ((bofVar2 = this.J2) != null && bofVar2.S() == this.J2.U())) {
                    E1(this.g8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.g8.getRightProgress()) < 0.01f || ((bofVar = this.J2) != null && bofVar.S() == this.J2.U())) {
                    E1(0.0f);
                }
                B1();
            }
            s1();
        }
        this.i0.invalidate();
    }

    public final void D0() {
        boolean[] zArr = this.A1;
        zArr[1] = false;
        zArr[0] = false;
        this.i0.invalidate();
    }

    public final void D1(long j) {
        uh8 uh8Var = this.j0;
        if (uh8Var != null && uh8Var.y) {
            uh8Var.h(j);
        } else {
            bof bofVar = this.J2;
            if (bofVar != null) {
                bofVar.o0(j);
            }
        }
        S2();
    }

    public final void D2() {
        View view = this.W3;
        if (view != null) {
            rg8 rg8Var = this.a1[0];
            int i = rg8Var.h;
            if (rg8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(rf6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(rf6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(rf6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(rf6.M0(2131754926, "AccActionPause"));
                }
                this.W3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void E() {
        wr6 wr6Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            wr6Var = new wr6();
            wr6Var.k = this.H1.i;
        } else {
            wr6Var = (wr6) this.Z4.d;
        }
        wr6 wr6Var2 = wr6Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        e6b e6bVar = this.r5;
        if (e6bVar != null && e6bVar.getSourceBitmap() != null) {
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
            RectF rectF = pm.P;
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
            RectF rectF2 = pm.P;
            rectF2.set(((-m.getWidth()) / 2.0f) * f2, ((-m.getHeight()) / 2.0f) * f2, (m.getWidth() / 2.0f) * f2, (m.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(m, (Rect) null, rectF2, new Paint(3));
        }
        nh8 nh8Var = new nh8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, wr6Var2);
        this.R1 = nh8Var;
        nh8Var.s.setOnClickListener(new df8(this, (byte) 6));
        this.R1.w.setOnClickListener(new df8(this, (byte) 7));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, g2i.c(-1.0f, -1));
        this.S1 = false;
    }

    public final void E0() {
        pd8 pd8Var = this.G1;
        if (pd8Var != null) {
            pd8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            k43 k43Var = this.G1.b;
            k43Var.q();
            CropAreaView cropAreaView2 = k43Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void E1(float f) {
        bof bofVar = this.J2;
        if (bofVar != null) {
            bofVar.o0(f * ((float) bofVar.U()));
            return;
        }
        uh8 uh8Var = this.j0;
        if (uh8Var != null) {
            uh8Var.h(f * uh8Var.getVideoDuration());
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
                f = Math.max(f, pm.M(48.0f));
            }
            CounterView counterView = this.S0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, pm.M(100.0f));
            }
            ji8 ji8Var = this.Q;
            ValueAnimator valueAnimator = ji8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ji8Var.n = null;
            }
            ji8Var.r = f;
            ji8Var.c[0].setRightPadding((int) f);
            ji8Var.d.setRightPadding(f);
        }
    }

    public final void F() {
        int p;
        int n;
        wr6 wr6Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                xlf xlfVar = (xlf) textureView;
                p = xlfVar.getVideoWidth();
                n = xlfVar.getVideoHeight();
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
            re2 re2Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                wr6Var = new wr6();
                wr6Var.k = this.H1.i;
            } else {
                wr6Var = (wr6) re2Var.d;
            }
            wr6 wr6Var2 = wr6Var;
            d16 d16Var = new d16(this.k0, false, new kf8(this, (byte) 2));
            d16Var.f = true;
            d16Var.g = true;
            this.O1 = d16Var;
            if (this.w4 == 3) {
                z = false;
            }
            d16Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            oh8 oh8Var = new oh8(this, activity, activity, i2, bitmap2, m, this.E4.Y, (ArrayList) re2Var.f, wr6Var2, new ef8(this, (byte) 15), this.z2);
            this.P1 = oh8Var;
            cn0 c = this.c0.c(oh8Var.G0, null, false);
            c.q(u3h.i(this.z2));
            oh8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), g2i.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new ef8(this, (byte) 16));
            this.P1.getCancelView().setOnClickListener(new df8(this, (byte) 10));
            this.P1.p0(pm.M(126.0f));
            this.P1.setOffsetTranslationX(-pm.M(12.0f));
        }
    }

    public final void F0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.F0(int):void");
    }

    public final int F1() {
        int i;
        if (this.I8 > 1048576000) {
            return this.n8 - 1;
        }
        SharedPreferences g1 = gg7.g1();
        int i2 = this.n8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = g1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        ls3 q = ls3.q(this.X);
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
        } else if (obj instanceof ds6) {
            charSequence = ((ds6) obj).a;
        } else if (!(obj instanceof pmb) && (obj instanceof hs6)) {
            charSequence = ((hs6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            c0().setText("");
        } else {
            c0().setText(pn.cloneSpans(charSequence, 3));
        }
        xv3 editText = c0().f.getEditText();
        wu1 wu1Var = this.n4;
        if (wu1Var != null && ((encryptedChat = wu1Var.h) == null || pm.Z0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void G() {
        qi8 qi8Var = new qi8(this.i0.getContext(), this);
        this.l3 = qi8Var;
        this.i0.addView(qi8Var, g2i.e(-1, 48, 83));
        ag8 ag8Var = new ag8(this);
        eh8 eh8Var = new eh8(this, ag8Var);
        wb wbVar = new wb((byte) 29, this.i0.getContext(), this);
        this.u3 = wbVar;
        wbVar.setAccessibilityDelegate(eh8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, g2i.c(-1.0f, -1));
        kof kofVar = new kof(this.u3);
        this.t3 = kofVar;
        kofVar.z = pm.M(2.0f);
        kof kofVar2 = this.t3;
        kofVar2.k = 872415231;
        kofVar2.l = 872415231;
        kofVar2.m = -1;
        kofVar2.n = -1;
        kofVar2.A = 1509949439;
        kofVar2.j = ag8Var;
        gh8 gh8Var = new gh8(this, this.i0.getContext(), new lf8(this));
        this.v3 = gh8Var;
        gh8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, g2i.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        kpa kpaVar = new kpa(this.i0.getContext());
        this.r3 = kpaVar;
        kpaVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, g2i.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232267);
        this.s3.setContentDescription(rf6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(ave.d0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, g2i.e(48, 48, 53));
        this.s3.setOnClickListener(new tf8(this, (byte) 8));
    }

    public final void G1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        bmf bmfVar;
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
        wr6 wr6Var;
        wr6 wr6Var2;
        iqb iqbVar;
        int i3;
        wu1 wu1Var;
        fr5 fr5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!K0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (fr5Var = this.s2) != null) {
                    TLObject tLObject = fr5Var.a;
                    if (tLObject instanceof s8d) {
                        s8d s8dVar = (s8d) tLObject;
                        String str3 = s8dVar.first_name;
                        long j2 = s8dVar.id;
                        str2 = str3;
                        j = j2;
                    } else {
                        str2 = "";
                        j = 0;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.i0.getContext());
                    int M = pm.M(8.0f);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.W0 = M;
                    Context context = this.i0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    nd0 nd0Var = new nd0((wue) null);
                    view.e = new Path();
                    nd0Var.p(zhf.h(zhf.w0).f());
                    imageReceiver.S(zhf.h(zhf.w0).f(), nd0Var, null);
                    imageReceiver2.S(zhf.h(zhf.w0).f(), nd0Var, null);
                    Drawable drawable = context.getDrawable(2131232071);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    gi8 gi8Var = this.i0;
                    pd8 pd8Var = this.G1;
                    nd0Var.n(tLObject2);
                    imageReceiver.S(tLObject2, nd0Var, null);
                    view.c = gi8Var;
                    view.d = pd8Var;
                    bfVar.Z = view;
                    if (this.s2.c == 1) {
                        if (zhf.h(this.X).n == j) {
                            bfVar.X = pm.X2(rf6.M0(2131745022, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            bfVar.X = pm.X2(rf6.a0(null, null, 2131745023, str2, str2));
                        }
                        if (this.K4) {
                            M0 = rf6.M0(2131745020, "SetVideo");
                        } else {
                            M0 = rf6.M0(2131745042, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            bfVar.X = pm.X2(rf6.a0(null, null, 2131743809, str2));
                        } else {
                            bfVar.X = pm.X2(rf6.a0(null, null, 2131743820, str2));
                        }
                        M0 = rf6.M0(2131743818, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), new h58((byte) 9));
                    alertDialog$Builder.j(str4, new te() {
                        @Override
                        public final void q(bf bfVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.m9;
                            PhotoViewer.this.G1(z, i, i2, z2, z3, true);
                        }
                    });
                    bfVar.M = ave.Yg;
                    bfVar.U0 = true;
                    bfVar.k(en2.p(-15461356, 204));
                    bfVar.show();
                    bfVar.p(ave.v0(null, ave.Wg, false));
                    bfVar.setOnDismissListener(new kh3(this, (byte) 1));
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
                            qe4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (wu1Var = this.n4) != null) {
                iqb iqbVar2 = wu1Var.e;
                if (wu1Var.h() != null || ((gd2.T(iqbVar2) && iqbVar2.megagroup) || !gd2.T(iqbVar2))) {
                    gg7.w1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            bmf k0 = k0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof xr6) {
                    ((xr6) obj).s = k0;
                }
            }
            wu1 wu1Var2 = this.n4;
            if (wu1Var2 != null && (iqbVar = wu1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && k0 == null) {
                    if (!gd2.p(iqbVar)) {
                        loa.v(null, 2131749201, new j41(this.i0, this.z2), null);
                        return;
                    }
                } else if (!gd2.u(iqbVar)) {
                    loa.v(null, 2131749197, new j41(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (k0 != null) {
                long j3 = ((float) k0.q) * 0.9f;
                if ((j3 > 2097152000 && !zhf.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        s12 s12Var = this.e2;
                        new z76(6, zhf.w0, null, s12Var.b.getContext(), s12Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
                    if (obj2 instanceof ds6) {
                        ds6 ds6Var = (ds6) obj2;
                        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Path path = new Path();
                        RectF rectF = new RectF();
                        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
                        float width = createBitmap.getWidth() / 8;
                        path.addRoundRect(rectF, width, width, Path.Direction.CW);
                        canvas.clipPath(path);
                        int h0 = h0(this.w4);
                        f0();
                        float M2 = h0 - pm.M(20.0f);
                        e6b e6bVar = this.r5;
                        if (e6bVar != null && e6bVar.m0 && e6bVar.getSourceBitmap() != null) {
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
                            this.A4.e = !A0();
                            this.A4.draw(canvas);
                            this.A4.e = true;
                            canvas.restore();
                        }
                        if (A0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f9 = M2 / 2.0f;
                            matrix.preTranslate(f9, f9);
                            if (this.r6 != null) {
                                f6 = pm.V1(0.0f, this.i6, this.n6);
                                f = 2.0f;
                                f2 = pm.V1(this.c6, this.g6, this.n6);
                                c = 4;
                                f3 = pm.V1(this.d6, this.h6, this.n6);
                                f4 = pm.V1(this.a6, this.f6, this.n6);
                                f5 = pm.V1(this.Z5, this.e6, this.n6);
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
                            int h02 = h0(this.w4);
                            int f0 = f0();
                            matrix.preTranslate(f5, f4 + 0.0f);
                            matrix.preScale(f2, f2);
                            matrix.preRotate(f3);
                            int p = this.E4.p();
                            int n = this.E4.n();
                            float f10 = h02;
                            float f11 = f0;
                            float min = Math.min(f10 / p, f11 / n);
                            d43 d43Var = this.H1;
                            int i4 = d43Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = d43Var.j;
                            float f13 = d43Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            re2 re2Var = this.Z4;
                            if (i5 == 1 || d43Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    wr6 wr6Var3 = (wr6) re2Var.d;
                                    if (wr6Var3 != null && wr6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    fi8 fi8Var = this.I2;
                                    if (fi8Var != null) {
                                        fi8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                wr6 wr6Var4 = (wr6) re2Var.d;
                                if (wr6Var4 != null) {
                                    f7 = wr6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float A = ((f16 / min) / of4.A(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(d43Var.d * 1.0f, d43Var.e * 1.0f);
                                matrix.preScale(A, A);
                                matrix.preTranslate(loa.C(d43Var.b, f14, min, 1.0f), loa.C(d43Var.c, f15, min, 1.0f));
                                float f18 = d43Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (wr6Var2 = (wr6) re2Var.d) != null && wr6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, of4.g(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = ds6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                zlf a = ((zlf) obj3).a();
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
                                if (ds6Var.w && (wr6Var = ds6Var.A) != null) {
                                    a.e = (float) (a.e - ((wr6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = z77.W(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            bmf bmfVar2 = new bmf();
                            bmfVar2.J = true;
                            bmfVar2.k = 512;
                            bmfVar2.h = 512;
                            bmfVar2.l = 512;
                            bmfVar2.i = 512;
                            bmfVar2.H = arrayList;
                            long k = Utilities.k(ds6Var.t, 2999L, 800L);
                            bmfVar2.r = k;
                            bmfVar2.w = k;
                            bmfVar2.m = 200000;
                            bmfVar2.n = 30;
                            z5 = true;
                            bmfVar2.O = true;
                            bmfVar2.q = 262144L;
                            bmfVar = bmfVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            bmfVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = sq5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        le4.I(zhf.w0);
                        String file = le4.M(W, "webp", z5, z5).toString();
                        if (bmfVar != null) {
                            bmfVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && wx3.g(str7) != null) {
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
                        zw2 e = zw2.e();
                        e6b e6bVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        zg8 zg8Var = new zg8(this, file, bmfVar, ds6Var, z, i, i2, z3);
                        ww2 ww2Var = e.U;
                        Activity X = pm.X(e6bVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(zg8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = bmfVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new j63(), 0);
                            pm.r(ww2Var);
                            pm.i3(ww2Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 4;
                this.d.L(this.R4, k0, z, i, i2, z3);
            } else {
                b = 4;
                this.d.c(k0);
            }
            if (this.S) {
                if (this.T) {
                    pm.i3(new uf8(this, b), 200L);
                } else {
                    A(false, false);
                }
            }
        }
    }

    public final void G2() {
        int i;
        z77 z77Var;
        fac facVar;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (z77Var = (z77) arrayList.get(this.S4)) != null) {
            if (this.p5 && (facVar = z77Var.k) != null && facVar.translatedText != null && TextUtils.equals(facVar.translatedToLanguage, paf.D0())) {
                K1(z77Var, t1(z77Var), false, true);
            } else {
                K1(z77Var, z77Var.z, this.p5, true);
            }
        }
    }

    public final void H(fs6 fs6Var) {
        sn0 sn0Var;
        if (this.F2 == null) {
            kh8 kh8Var = new kh8((byte) 0, this.H, this);
            this.C2 = kh8Var;
            kh8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, g2i.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                xlf xlfVar = new xlf(this.J2, this.H);
                this.f0.e();
                nn0 nn0Var = this.f0;
                xlfVar.s = nn0Var;
                ci4 ci4Var = xlfVar.b;
                if (ci4Var != null && (sn0Var = ci4Var.M) != null) {
                    nn0 nn0Var2 = sn0Var.t;
                    if (nn0Var2 != null && nn0Var2.m != null) {
                        nn0Var2.m = null;
                    }
                    sn0Var.t = nn0Var;
                    if (nn0Var != null && nn0Var.m != sn0Var) {
                        nn0Var.m = sn0Var;
                        nn0Var.d();
                    }
                }
                if (fs6Var != null) {
                    xlfVar.setDelegate(new qf8(fs6Var, (byte) 0));
                }
                this.F2 = xlfVar;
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
                this.C2.addView(this.F2, g2i.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, g2i.e(-1, -1, 17));
            }
            fi8 fi8Var = new fi8(this.H, this);
            this.I2 = fi8Var;
            fi8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, g2i.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, g2i.e(-1, -1, 17));
            }
        }
    }

    public final void H0() {
        e6b e6bVar = this.r5;
        if (e6bVar == null || !e6bVar.c0) {
            ed9 ed9Var = this.d0;
            if (ed9Var != null) {
                Iterator it = ed9Var.iterator();
                while (it.hasNext()) {
                    an0 an0Var = ((cn0) it.next()).k0;
                    if (an0Var != null) {
                        an0Var.h = true;
                    }
                }
            }
            ed9 ed9Var2 = this.e0;
            if (ed9Var2 != null) {
                Iterator it2 = ed9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            vg8 vg8Var = this.Y1;
            if (vg8Var != null) {
                vg8Var.m();
            }
            wg8 wg8Var = this.Z1;
            if (wg8Var != null) {
                wg8Var.m();
            }
            zh8 zh8Var = this.v5;
            if (zh8Var != null) {
                zh8Var.invalidate();
            }
            zh8 zh8Var2 = this.x5;
            if (zh8Var2 != null) {
                zh8Var2.invalidate();
            }
            zh8 zh8Var3 = this.y5;
            if (zh8Var3 != null) {
                zh8Var3.invalidate();
            }
            zh8 zh8Var4 = this.z5;
            if (zh8Var4 != null) {
                zh8Var4.invalidate();
            }
            zh8 zh8Var5 = this.A5;
            if (zh8Var5 != null) {
                zh8Var5.invalidate();
            }
            sg8 sg8Var = this.g8;
            if (sg8Var != null && sg8Var.u0) {
                sg8Var.invalidate();
            }
            gi8 gi8Var = this.i0;
            if (gi8Var != null) {
                gi8Var.invalidate();
            }
        }
    }

    public final void H1(fr5 fr5Var) {
        String str;
        int i;
        s8d s8dVar;
        this.s2 = fr5Var;
        if (this.g2 == 1) {
            if (V2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (fr5Var != null && (s8dVar = fr5Var.b) != null && fr5Var.c == 1 && this.s2.d) {
                boolean z = fr5Var.e;
                pd8 pd8Var = this.G1;
                String str2 = s8dVar.first_name;
                if (z) {
                    pd8Var.setSubtitle(rf6.a0(null, null, 2131745035, str2));
                } else {
                    pd8Var.setSubtitle(rf6.a0(null, null, 2131745036, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (fr5Var != null) {
            if (fr5Var.c == 2) {
                if (fr5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743810;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743821;
                }
                Y1(rf6.M0(i, str));
            }
            if (fr5Var.e) {
                this.h8.setText(rf6.M0(2131745058, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void H2() {
        int i = ave.ig;
        int x0 = x0(i);
        wj3 wj3Var = this.W0;
        if (wj3Var != null) {
            wj3Var.k();
            this.W0.invalidate();
        }
        CheckBox checkBox = this.R0;
        if (checkBox != null) {
            checkBox.c(x0(i), -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(x0, mode);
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
        ya2 ya2Var = this.Y0;
        if (ya2Var != null) {
            ((TextView) ya2Var.b).setTextColor(x0);
        }
        ya2 ya2Var2 = this.d8;
        if (ya2Var2 != null) {
            ((TextView) ya2Var2.b).setTextColor(x0);
        }
        oh8 oh8Var = this.P1;
        if (oh8Var != null) {
            oh8Var.updateColors();
        }
        ge8 ge8Var = this.M1;
        if (ge8Var != null) {
            ImageView imageView6 = ge8Var.F0;
            ImageView imageView7 = ge8Var.E0;
            ImageView imageView8 = ge8Var.D0;
            wue wueVar = ge8Var.M0;
            TextView textView = ge8Var.k0;
            if (textView != null) {
                textView.setTextColor(ave.u0(i, wueVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(ave.u0(i, wueVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(ave.u0(i, wueVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(ave.u0(i, wueVar), mode));
            }
            ge8Var.i();
        }
        vg8 vg8Var = this.Y1;
        if (vg8Var != null) {
            vg8Var.H(this.z2);
        }
        wg8 wg8Var = this.Z1;
        if (wg8Var != null) {
            wg8Var.H(this.z2);
        }
        sg8 sg8Var = this.g8;
        if (sg8Var != null) {
            sg8Var.invalidate();
        }
        pi8 pi8Var = this.s1;
        if (pi8Var != null) {
            int childCount = pi8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof ue8) {
                    ((ue8) childAt).c.b(ave.Q9, ave.R9, ave.P9);
                }
            }
        }
        lg8 lg8Var = this.X3;
        if (lg8Var != null) {
            lg8Var.N0(true);
        }
    }

    public final boolean I() {
        boolean z = false;
        if (this.r6 != null || this.G1 == null) {
            return false;
        }
        this.i6 = 1.0f;
        this.p6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, hp.g, 0.0f, 1.0f));
        this.r6.setDuration(250L);
        this.r6.setInterpolator(t43.f);
        this.r6.addListener(new dh8(this, (byte) 0));
        this.r6.start();
        i43 i43Var = this.G1.b.P;
        if (i43Var != null) {
            z = i43Var.j;
        }
        return !z;
    }

    public final void I0() {
        vj8 vj8Var = this.d9;
        if (vj8Var != null) {
            vj8Var.e();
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
        gi8 gi8Var;
        int i;
        if (this.g2 != 1 && (gi8Var = this.i0) != null) {
            if (!z) {
                if (gi8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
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

    public final boolean J(float f, boolean z, Runnable runnable) {
        pd8 pd8Var;
        float f2;
        if (this.r6 == null && (pd8Var = this.G1) != null) {
            pd8Var.b.i();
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
                    wr6 wr6Var = (wr6) this.Z4.d;
                    if (wr6Var != null) {
                        p = (int) (p * wr6Var.e);
                        n = (int) (n * wr6Var.f);
                    }
                    float f3 = p;
                    float f4 = n;
                    float min = Math.min(h0(1) / f3, e0(1, false) / f4);
                    if (Math.abs((f / 90.0f) % 2.0f) == 1.0f) {
                        f2 = Math.min(h0(1) / f4, e0(1, false) / f3);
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
            ofFloat.addUpdateListener(new hy1(this, f, this.G1.c.getRotation(), (byte) 7));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, hp.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(t43.f);
            this.r6.addListener(new um4(this, f, runnable, (byte) 3));
            this.r6.start();
            if (Math.abs(this.G1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean J0() {
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.I.getSystemService("accessibility");
            if (accessibilityManager.isEnabled()) {
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            qe4.g(e, true);
            return false;
        }
    }

    public final void J1() {
        xlf xlfVar;
        xlf xlfVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((xlfVar2 = (xlf) this.F2) != null && xlfVar2.getVideoWidth() > 0 && xlfVar2.getVideoHeight() > 0)) {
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
                    pd8 pd8Var = this.G1;
                    if (this.v1) {
                        xlfVar = (xlf) this.F2;
                    } else {
                        xlfVar = null;
                    }
                    pd8Var.b(bitmap, i2, false, false, this.H1, xlfVar, (wr6) this.Z4.d);
                }
            }
        }
    }

    public final void J2() {
        boolean z;
        boolean z2;
        boolean z3;
        l8 l8Var = this.w7;
        if (l8Var != null && (l8Var.getParent() instanceof ViewGroup)) {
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
                        z = !(childAt instanceof l8);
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
                        z2 = !(childAt2 instanceof l8);
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            t7 t7Var = this.s0;
            if (y && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            t7Var.R(127, z3);
            t7 t7Var2 = this.s0;
            if (!y || !z2) {
                z4 = false;
            }
            t7Var2.R(128, z4);
        }
    }

    public final void K() {
        if (this.H != null && this.k0 != null) {
            vj8 vj8Var = this.d9;
            if (vj8Var != null) {
                this.d9 = null;
                vj8Var.b();
            }
            r7g r7gVar = this.Q7;
            if (r7gVar != null) {
                r7gVar.a();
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
                qe4.g(e, true);
            }
            vq5 vq5Var = this.l5;
            if (vq5Var != null) {
                vq5Var.a();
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

    public final boolean K0() {
        uc1 c0 = c0();
        if (c0 != null) {
            if (c0.P.c() || c0.f.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K1(z77 z77Var, CharSequence charSequence, boolean z, boolean z2) {
        TextView currentView;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        fac facVar;
        ViewGroup viewGroup;
        SpannableStringBuilder cloneSpans = pn.cloneSpans(charSequence, 3);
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
                        this.T0.addView(this.U1, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        ph8 ph8Var = new ph8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = ph8Var;
                        this.U1.setScrollView(ph8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, g2i.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (z77Var != null && z77Var.E4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(ave.X(620756991, 369098751, 8, 8));
                            u8i.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(pm.o());
                            this.V1.addView(this.W1, g2i.e(-2, -2, 17));
                            this.V1.setOnClickListener(new df8(this, (byte) 4));
                        }
                        pm.F2(this.V1);
                        this.W1.setText(z77Var.Y0);
                        this.d2.addView(this.V1, g2i.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.U1.setPadding(0, 0, 0, pm.M(64.0f));
                        this.V1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.V1;
                        if (frameLayout4 != null) {
                            pm.F2(frameLayout4);
                            this.U1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.U1.getCurrentView().getText());
                di8 di8Var = this.U1;
                if (z2) {
                    currentView = di8Var.getNextView();
                } else {
                    currentView = di8Var.getCurrentView();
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
                        Point point = pm.q;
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
                        TransitionSet duration = new TransitionSet().addTransition(new qh8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new qh8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new sh8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    ph8 ph8Var2 = this.X1;
                    if (ph8Var2 != null) {
                        ph8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    ave.H(null, true);
                    if (z77Var == null || !this.p5 || (facVar = z77Var.k) == null || facVar.translatedText == null || !TextUtils.equals(facVar.translatedToLanguage, paf.D0())) {
                        if (z77Var != null && !z77Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            z77Var.c(spannableString, true, false);
                            if (z77.Z4(z77Var.k)) {
                                z77.h(z77Var.c4(), spannableString, false, 3, (int) z77Var.P0(), false);
                            }
                            cloneSpans = wx3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = wx3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (z77Var != null && z77Var.E4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(z77Var.S0)) {
                            spannableStringBuilder.append((CharSequence) z77Var.S0);
                            spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new xh8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        di8 di8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        di8Var2.a(cloneSpans, z2, z7);
                        ph8 ph8Var3 = this.X1;
                        if (ph8Var3 != null) {
                            ph8Var3.H(ph8Var3.getWidth(), ph8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    di8 di8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    di8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    di8 di8Var4 = this.U1;
                    if (z10) {
                        di8Var4.a(rf6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        di8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        di8 di8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        di8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof ci8) {
                    ((ci8) this.U1.getCurrentView()).setLoading(z);
                }
                if (isEmpty || !z) {
                    z8 = false;
                }
                this.t2 = z8;
                return;
            }
        }
        c0().setText(cloneSpans);
        this.U1.setVisibility(8);
    }

    public final void K2(float f) {
        int h0;
        int f0;
        boolean z;
        View view;
        kh8 kh8Var = this.C2;
        if (kh8Var != null && kh8Var.getVisibility() == 0 && this.K3) {
            if (this.H2) {
                view = this.G2;
            } else {
                view = this.F2;
            }
            f *= Math.min(h0(this.w4) / view.getMeasuredWidth(), z0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.E4;
        float f2 = imageReceiver.Q0;
        float f3 = imageReceiver.R0;
        wr6 wr6Var = (wr6) this.Z4.d;
        if (wr6Var != null) {
            f2 *= wr6Var.e;
            f3 *= wr6Var.f;
        }
        if (this.g2 == 11) {
            h0 = (int) (f2 * f);
        } else {
            h0 = ((int) ((f2 * f) - h0(this.w4))) / 2;
        }
        if (this.g2 == 11) {
            f0 = (int) (f3 * f);
        } else {
            f0 = ((int) ((f3 * f) - f0())) / 2;
        }
        float f4 = 0.0f;
        if (h0 > 0) {
            this.G6 = -h0;
            this.H6 = h0;
        } else {
            this.H6 = 0.0f;
            this.G6 = 0.0f;
        }
        if (f0 > 0) {
            this.I6 = -f0;
            this.J6 = f0;
        } else {
            this.J6 = 0.0f;
            this.I6 = 0.0f;
        }
        oh8 oh8Var = this.P1;
        if (oh8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = oh8Var.b1;
            boolean z2 = !z;
            if (oh8Var.H1 != z2) {
                oh8Var.H1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                qp8.u(animate.alpha(f4), t43.h, 240L);
            }
        }
    }

    public final void L() {
        if (this.E4.l() == null && !this.j7.isEmpty() && this.g2 != 1) {
            String str = this.E4.U;
            String str2 = this.z4;
            if (str2 == null || !str2.equals(str)) {
                this.y4 = (byte) 0;
                vq5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new l76(this, o, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean L0() {
        int i;
        if (this.k7 != null && (i = this.R4) >= 0) {
            ArrayList arrayList = this.h7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.R4);
                tq5 tq5Var = (tq5) this.c7.get(this.R4);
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
                } else if (tq5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = tq5Var.f;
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

    public final void L1(int i) {
        M1(true, false, false, i);
    }

    public final void L2() {
        boolean z;
        bof bofVar = this.J2;
        if (bofVar != null) {
            if (!up.x() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            bofVar.s0(z);
        }
        boolean z2 = this.y8;
        e7 e7Var = this.i1;
        if (!z2) {
            e7Var.setEnabled(false);
            this.i1.setClickable(false);
            this.i1.animate().alpha(0.5f).setDuration(180L).start();
            this.g8.setMode(0);
            return;
        }
        e7Var.setEnabled(true);
        this.i1.setClickable(true);
        this.i1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.h4 == null) {
                this.Q.a(rf6.M0(2131744771, "SoundMuted"), true);
            }
            ln7 ln7Var = this.h1;
            ln7Var.e = true;
            ln7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            sg8 sg8Var = this.g8;
            if (i == 1) {
                sg8Var.setMaxProgressDiff(9600.0f / this.w8);
                this.g8.setMode(1);
                R2();
                return;
            }
            sg8Var.setMaxProgressDiff(1.0f);
            this.g8.setMode(0);
            return;
        }
        this.Q.a(this.R8, true);
        ln7 ln7Var2 = this.h1;
        ln7Var2.e = false;
        ln7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.g8.setMaxProgressDiff(1.0f);
        this.g8.setMode(0);
    }

    public final void M() {
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.n8)), this.m8);
        edit.commit();
        U2();
        R2();
    }

    public final boolean M0(hi8 hi8Var) {
        if (hi8Var != null) {
            Object g = hi8Var.g();
            if (g instanceof z77) {
                z77 z77Var = (z77) g;
                if (z77Var.k != null) {
                    if (gg7.w1(this.X).I2(z77.E0(z77Var.k)) || z77Var.k.noforwards || z77Var.J2()) {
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
                pm.i3(this.k9, 150L);
            }
        }
    }

    public final void N() {
        s56 s56Var = this.z7;
        if (s56Var != null) {
            s56Var.a();
            this.z7 = null;
        }
        s56 s56Var2 = this.f2;
        if (s56Var2 != null) {
            s56Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                b1();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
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

    public final void O(android.graphics.Canvas r50, defpackage.rn0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O(android.graphics.Canvas, rn0, int, int, boolean, boolean, boolean):void");
    }

    public final void O1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.d43 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O1(org.telegram.messenger.ImageReceiver, int, d43):void");
    }

    public final void O2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.O2(int, boolean):void");
    }

    public final void P(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P(android.graphics.Canvas, float, float):void");
    }

    public final void P1(int i, t38 t38Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (t38Var != null) {
            t38Var.a();
            t38Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
                if (obj instanceof ds6) {
                    ds6 ds6Var = (ds6) obj;
                    z = ds6Var.b;
                    str = ds6Var.j;
                    arrayList = ds6Var.p;
                } else {
                    if (obj instanceof hs6) {
                        hs6 hs6Var = (hs6) obj;
                        str = hs6Var.j;
                        arrayList = hs6Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                t38Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t38Var.b(arrayList, z, false, z2);
                if (str != null) {
                    t38Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(t38Var.a);
                    t38Var.d = bitmapDrawable;
                    t38Var.setBackground(bitmapDrawable);
                    return;
                }
                t38Var.a = null;
                t38Var.d = null;
                t38Var.setBackground(null);
            }
        }
    }

    public final void P2() {
        ynf ynfVar;
        ynf ynfVar2;
        int i;
        int i2;
        String str;
        ynf ynfVar3;
        ynf Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        z77 z77Var;
        bof bofVar;
        ynf ynfVar4;
        int i3;
        ynf ynfVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            N2();
        }
        bof bofVar2 = this.J2;
        String str12 = "";
        if (bofVar2 != null && bofVar2.Y() > 1) {
            this.x0.setRightIcon(2131232074);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            bof bofVar3 = this.J2;
            int T = bofVar3.T();
            if (T >= 0 && T < bofVar3.Y()) {
                ynfVar = bofVar3.Z(T);
            } else {
                ynfVar = null;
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
                textView.setText(rf6.M0(2131745984, null));
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(16.0f), pm.M(9.0f), pm.M(16.0f), pm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, g2i.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) rf6.M0(2131745986, null));
                        if (i5 == this.J2.l0 && ynfVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (oia.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(ynfVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(ynfVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(ynfVar.b())).append((CharSequence) "p");
                            }
                            ynfVar4 = ynfVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(ave.q1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            ynfVar5 = ynfVar4;
                        } else {
                            ynfVar4 = ynfVar;
                            i3 = T2;
                            ynfVar5 = null;
                        }
                    } else {
                        ynfVar4 = ynfVar;
                        i3 = T2;
                        ynf Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745983, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745993, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745995, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745998, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745988, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745989, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745990, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745991, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) rf6.M0(2131745996, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (oia.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ave.q1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        ynfVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.C7);
                    if (oia.N0 && ynfVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = ynfVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            aof aofVar = (aof) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(aofVar.m)) {
                                sb.append(aofVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(pm.j0(aofVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(pm.j0((long) aofVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (aofVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (aofVar.b()) {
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
                    ynfVar = ynfVar4;
                    i4 = -1;
                }
                ynfVar2 = ynfVar;
                i = T2;
                l8 l8Var = new l8(ave.B8, this.z2, this.I);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.B0.addView(l8Var, g2i.o(-1, 8));
            } else {
                ynfVar2 = ynfVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i9 = -1;
                while (i9 < this.J2.Y()) {
                    int i10 = i9 + 1;
                    c8 c8Var = (c8) arrayList2.get(i10);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i9 == -1) {
                        spannableStringBuilder2.append((CharSequence) rf6.M0(2131745986, null));
                        if (i9 == this.J2.l0 && ynfVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (oia.N0) {
                                ynfVar3 = ynfVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(ynfVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(ynfVar3.c));
                            } else {
                                ynfVar3 = ynfVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(ynfVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i10;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(ave.q1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = ynfVar3;
                        } else {
                            i2 = i10;
                            str = str18;
                            ynfVar3 = ynfVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i10;
                        str = str18;
                        ynfVar3 = ynfVar2;
                        Z = this.J2.Z(i9);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745983, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745993, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745995, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745998, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745988, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745989, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745990, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745991, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) rf6.M0(2131745996, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (oia.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(ave.q1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (oia.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList5.get(i11);
                            int i12 = i11 + 1;
                            aof aofVar2 = (aof) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(aofVar2.m)) {
                                sb3.append(aofVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i13 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(pm.j0(aofVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(pm.j0((long) aofVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (aofVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (aofVar2.b()) {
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
                        c8Var.setSubtext(sb3.toString());
                    } else {
                        arrayList = arrayList2;
                        str3 = str;
                        str4 = str19;
                        c8Var.setSubtext("");
                    }
                    if (i9 == this.J2.l0) {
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
                    ynfVar2 = ynfVar3;
                    str18 = str3;
                    i9 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            ynf ynfVar6 = ynfVar2;
            if (ynfVar6 != null) {
                if (ynfVar6.b() >= 2000) {
                    str12 = rf6.M0(2131745992, null);
                } else if (ynfVar6.b() >= 1000) {
                    str12 = rf6.M0(2131745997, null);
                } else if (ynfVar6.b() >= 700) {
                    str12 = rf6.M0(2131745987, null);
                } else {
                    str12 = ynfVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            gh8 gh8Var = this.v3;
            if (gh8Var != null && (z77Var = this.V4) != null && (bofVar = this.J2) != null) {
                gh8Var.c(z77Var, bofVar);
            }
            if (this.B7 != i) {
                try {
                    up.b(0);
                    if (uh2.a0().c0()) {
                        uh2.a0().m0(j0());
                    }
                    bof bofVar4 = this.J2;
                    if (bofVar4 != null) {
                        up.B(bofVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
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

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(pm.M(36.0f) * f3);
            this.X0.setAlpha(f);
            xc5 xc5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xc5Var.setVisibility(i2);
            if (this.j2) {
                xp0 xp0Var = this.T0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                xp0Var.setVisibility(i3);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(pm.M(36.0f) * f);
                wj3 wj3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                wj3Var.setVisibility(i4);
                this.W0.setAlpha(f3);
                this.W0.setTranslationY(pm.M(36.0f) * f);
            }
        }
    }

    public final void Q1(boolean r50, boolean r51, boolean r52, int r53) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q1(boolean, boolean, boolean, int):void");
    }

    public final void Q2() {
        long j;
        int G;
        z77 z77Var;
        ki8 ki8Var = this.d;
        if (ki8Var != null) {
            int G2 = ki8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                B2(false, true);
            }
            if (this.W0 != null) {
                ki8 ki8Var2 = this.d;
                long j2 = 0;
                if (ki8Var2 != null) {
                    j = ki8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (z77Var = this.V4) != null) {
                    j = z77.E0(z77Var.k);
                }
                wj3 wj3Var = this.W0;
                ki8 ki8Var3 = this.d;
                if (ki8Var3 == null || !ki8Var3.p() || this.d.v()) {
                    j2 = gg7.w1(this.X).Q1(j);
                }
                ki8 ki8Var4 = this.d;
                if (ki8Var4 == null) {
                    G = 1;
                } else {
                    G = ki8Var4.G();
                }
                wj3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void R(Canvas canvas) {
        boolean z;
        float e;
        int i;
        if (this.U4) {
            if (!oia.X) {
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
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (pm.m * 1.5f));
            int height = this.T0.getHeight() + pm.n;
            if (this.Y1.getVisibility() == 0) {
                i = pm.M(20.0f) + (this.Y1.getEditTextHeightClosedKeyboard() / 2);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, this.i0.getWidth(), this.i0.getHeight() + pm.n, (int) (e * (this.P0.getAlpha() - 127) * 2.007874f), 31);
            this.U7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.U7.addRect(0.0f, 0.0f, this.i0.getWidth(), f, direction);
            this.U7.addRect(0.0f, (this.i0.getHeight() + pm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + pm.n, direction);
            canvas.clipPath(this.U7);
            canvas.drawColor(-16777216);
            O(canvas, this.g0, 0, 0, true, true, false);
            canvas.save();
            this.Z7.reset();
            this.Z7.postScale(1.0f, f / 16.0f);
            this.X7.setLocalMatrix(this.Z7);
            this.V7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.i0.getWidth(), f, this.V7);
            this.a8.reset();
            this.a8.postScale(1.0f, i2 / 16.0f);
            this.a8.postTranslate(0.0f, (this.i0.getHeight() - i2) + pm.n);
            this.Y7.setLocalMatrix(this.a8);
            this.W7.setAlpha(187);
            canvas.drawRect(0.0f, (this.i0.getHeight() + pm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + pm.n, this.W7);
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new cf8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new pv6(this, z, view, (byte) 13)).start();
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
        String W;
        String W2;
        int[] iArr = this.p3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.q3;
        Arrays.fill(iArr2, 0);
        bof bofVar = this.J2;
        if (bofVar != null) {
            long max = Math.max(0L, bofVar.S());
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
            uh8 uh8Var = this.j0;
            if (uh8Var != null && uh8Var.y) {
                long max3 = Math.max(0, uh8Var.getCurrentPosition());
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
            W = X(i / 60, i % 60, iArr[1]);
        } else {
            W = W(i, iArr[1]);
        }
        int i2 = iArr2[0];
        if (i2 >= 60) {
            W2 = X(i2 / 60, i2 % 60, iArr2[1]);
        } else {
            W2 = W(i2, iArr2[1]);
        }
        this.r3.l(W + " / " + W2, false);
        if (!Objects.equals(this.m3, W2)) {
            this.m3 = W2;
            this.l3.requestLayout();
        }
    }

    public final boolean T0() {
        if (this.L4 && U0() && this.g2 != 1) {
            return true;
        }
        return false;
    }

    public final void T1(boolean z, boolean z2) {
        if (this.v0.getVisibility() != 0) {
            this.A0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.x1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.x1 - 1.0f) == 0.001f ? 0 : -1));
            mh2 mh2Var = this.A0;
            if (i < 0) {
                mh2Var.f.t("", z, true);
            } else {
                mh2Var.f.t(dsa.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        nve nveVar = this.M0;
        float f = this.x1;
        c8[] c8VarArr = (c8[]) nveVar.b;
        for (int i2 = 0; i2 < c8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                c8VarArr[i2].d(-9718023, -9718023);
            } else {
                c8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void T2() {
        int i;
        kof kofVar = this.t3;
        if (kofVar.f) {
            i = kofVar.d;
        } else {
            i = kofVar.b;
        }
        int M = (pm.M(2.0f) + ((kof.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = pm.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - pm.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        gh8 gh8Var = this.v3;
        if (M < M2) {
            gh8Var.setPivotX(Utilities.i((gh8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            gh8Var.setPivotX(Utilities.i((gh8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            gh8Var.setPivotX(gh8Var.getMeasuredWidth() / 2.0f);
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
            zh8 zh8Var = this.A5;
            if (zh8Var != null) {
                zh8Var.m(false, false);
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
                    jvb jvbVar = document3.attributes.get(i2);
                    if ((jvbVar instanceof lvb) || (jvbVar instanceof pvb)) {
                        dpd o0 = cw6.e0(i).o0(jvbVar.stickerset, true);
                        if (o0 != null && o0.packs != null) {
                            for (int i3 = 0; i3 < o0.packs.size(); i3++) {
                                qzc qzcVar = o0.packs.get(i3);
                                if (qzcVar.documents.contains(Long.valueOf(document3.id)) && wx3.g(qzcVar.emoticon) != null) {
                                    arrayList4.add(qzcVar.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(jvbVar.alt) && wx3.g(jvbVar.alt) != null) {
                                arrayList4.add(jvbVar.alt);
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
        zh8 zh8Var2 = this.v5;
        if (zh8Var2 != null) {
            zh8Var2.setCutOutState(false);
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
        if (this.g2 != 11) {
            int i = this.R4;
            if (i >= 0 && i < this.j7.size()) {
                ki8 ki8Var = this.d;
                if (ki8Var != null && !ki8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof ds6) {
                    return ((ds6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void U1(Activity activity, org.telegram.ui.ActionBar.e eVar, wue wueVar) {
        boolean z;
        gi8 gi8Var;
        s56 s56Var = this.z7;
        if (s56Var != null) {
            s56Var.a();
            this.z7 = null;
        }
        this.z7 = LaunchActivity.d0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        ave.H(parentActivity, false);
        this.z2 = wueVar;
        this.o4 = eVar;
        int i = zhf.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        vg8 vg8Var = this.Y1;
        if (vg8Var != null) {
            vg8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        wg8 wg8Var = this.Z1;
        if (wg8Var != null) {
            wg8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        e6b e6bVar = this.r5;
        if (e6bVar != null) {
            e6bVar.setCurrentAccount(this.X);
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
            this.k0.addView(clippingImageView, g2i.c(40.0f, 40));
            gi8 gi8Var2 = new gi8(this, parentActivity, parentActivity);
            this.i0 = gi8Var2;
            gi8Var2.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.e4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.i0);
            }
            this.i0.setClipChildren(true);
            this.i0.setClipToPadding(true);
            this.k0.setClipChildren(false);
            this.k0.setClipToPadding(false);
            nn0 nn0Var = new nn0(this.i0);
            this.f0 = nn0Var;
            nn0Var.a = true;
            this.b0 = new cg8(this);
            this.e0 = new ed9();
            this.d0 = new ed9();
            cg8 cg8Var = this.b0;
            en0 en0Var = new en0(cg8Var, cg8Var, cg8Var);
            this.c0 = en0Var;
            en0Var.e(new xrf(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new rn0(this.f0, this.i0);
            this.k0.addView(this.i0, g2i.e(-1, -1, 51));
            gi8 gi8Var3 = this.i0;
            lf8 lf8Var = new lf8(this);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(gi8Var3, lf8Var);
            this.i0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.h0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            pm.m(layoutParams);
            this.h0.flags = -2147286784;
            t38 t38Var = new t38(this.H);
            this.A4 = t38Var;
            t38Var.setVideoPosition(new lf8(this));
            this.i0.addView(this.A4, g2i.c(-2.0f, -2));
            t38 t38Var2 = new t38(this.H);
            this.B4 = t38Var2;
            this.i0.addView(t38Var2, g2i.c(-2.0f, -2));
            t38 t38Var3 = new t38(this.H);
            this.C4 = t38Var3;
            this.i0.addView(t38Var3, g2i.c(-2.0f, -2));
            t30 t30Var = new t30((byte) 3, parentActivity, this);
            this.J = t30Var;
            t30Var.setOverlayTitleAnimation(true);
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
            ji8 ji8Var = new ji8(parentActivity);
            this.Q = ji8Var;
            this.J.addView(ji8Var, g2i.e(-1, -1, 119));
            this.i0.addView(this.J, g2i.c(-2.0f, -1));
            ii8 ii8Var = new ii8(parentActivity);
            this.R = ii8Var;
            this.i0.addView(ii8Var, g2i.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new mg8(this, wueVar));
            t6 y = this.J.y();
            this.E0 = y;
            y.setOnLayoutListener(new ef8(this, (byte) 23));
            t7 a = this.E0.a(26, 2131231798);
            this.I0 = a;
            a.setContentDescription(rf6.L0(2131751521));
            u8i.a(this.I0);
            S1(this.I0, false, false);
            t7 a2 = this.E0.a(11, 2131232232);
            this.H0 = a2;
            a2.setContentDescription(rf6.L0(2131748285));
            t7 a3 = this.E0.a(18, 2131232195);
            this.G0 = a3;
            a3.setContentDescription(rf6.L0(2131754805));
            t7 a4 = this.E0.a(4, 2131232196);
            this.F0 = a4;
            a4.setContentDescription(rf6.L0(2131750505));
            t6 t6Var = this.E0;
            mh2 mh2Var = new mh2(this.I, 2131232837, new j63());
            this.A0 = mh2Var;
            t7 c = t6Var.c(1, mh2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(pm.M(3.0f));
            x7 x7Var = new x7(this.I, wueVar);
            this.v0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(pm.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(rf6.L0(2131742996));
            this.v0.setOnValueChange(new sf8(this, (byte) 0));
            this.t0.getPopupLayout().a(this.v0, g2i.o(-1, 44));
            l8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            nve nveVar = new nve(this.I, new lf8(this));
            this.M0 = nveVar;
            popupLayout.addView(nveVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            c8 e = this.t0.e(22, 2131231926, rf6.L0(2131742997));
            this.w0 = e;
            e.setSelectorColor(268435455);
            l30 l30Var = new l30(this, this.I, (byte) 1);
            this.K0 = l30Var;
            try {
                l30Var.setRouteSelector(ke1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                qe4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                c8 e3 = this.t0.e(24, 2131231925, rf6.L0(2131743001));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, g2i.c(-1.0f, -1));
            }
            this.t0.J(-115203550);
            this.t0.setOnMenuDismiss(new kf8(this, (byte) 9));
            t7 a6 = this.E0.a(0, 2131231762);
            this.s0 = a6;
            a6.setContentDescription(rf6.L0(2131754834));
            this.s0.setOnClickListener(new tf8(this, (byte) 6));
            this.s0.setOnMenuDismiss(new kf8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new lh2(this.I, this.s0.getPopupLayout().getSwipeBack(), new lf8(this));
            c8 i2 = this.s0.i(2131232182, null, rf6.L0(2131745458), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new tf8(this, (byte) 7));
            l8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            l8 a8 = this.s0.a(127);
            this.w7 = a8;
            a8.setColor(-15198184);
            this.s0.u(127);
            fc6 fc6Var = new fc6(false);
            this.t7 = fc6Var;
            c8 f = this.s0.f(fc6Var, rf6.L0(2131743000), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232375);
            this.s7.setSubtext(rf6.L0(2131742999));
            this.s7.getRightIcon().setBackground(ave.c0(536870911, 1));
            int i3 = (rf6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z2 = rf6.a0;
            rightIcon.setLayoutParams(g2i.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z3 = rf6.a0;
            FrameLayout.LayoutParams d = g2i.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            for (int i4 = 0; i4 < 2; i4++) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = rf6.a0 ? pm.M(60.0f) : 0;
                    layoutParams2.rightMargin = rf6.a0 ? 0 : pm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
            }
            this.s7.getRightIcon().setContentDescription(rf6.L0(2131744701));
            this.s7.getRightIcon().setOnClickListener(new tf8(this, (byte) 9));
            this.s0.u(126);
            this.v7 = new rlf(this.I, this.s0.getPopupLayout().getSwipeBack(), new kf8(this, (byte) 11));
            c8 i5 = this.s0.i(2131232423, null, rf6.L0(2131743366), (ox5) this.v7.b);
            this.u7 = i5;
            i5.setTag(129);
            this.u7.d(-328966, -328966);
            this.u7.setSelectorColor(268435455);
            this.u7.setItemHeight(56);
            this.u7.getLayoutParams().height = pm.M(56.0f);
            this.u7.setSubtext(rf6.L0(2131742999));
            if (this.u7.getRightIcon() != null) {
                this.u7.getRightIcon().setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
            }
            this.u7.setOnClickListener(new df8(this, (byte) 2));
            this.s0.u(129);
            l8 a9 = this.s0.a(128);
            this.x7 = a9;
            a9.setColor(-15198184);
            this.s0.u(128);
            this.s0.e(10, 2131232280, rf6.L0(2131747328)).d(-328966, -328966);
            c8 e4 = this.s0.e(6, 2131231927, rf6.L0(2131746753));
            e4.d(-328966, -328966);
            this.z0 = e4;
            c8 e5 = this.s0.e(3, 2131232234, rf6.L0(2131744870));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232185, rf6.L0(2131745459)).d(-328966, -328966);
            this.s0.e(5, 2131232239, rf6.L0(2131744865)).d(-328966, -328966);
            this.s0.e(25, 2131232397, rf6.L0(2131751627)).d(-328966, -328966);
            this.s0.e(21, 2131231889, rf6.L0(2131745792)).d(-328966, -328966);
            this.s0.e(130, 2131232131, rf6.L0(2131746793)).d(-328966, -328966);
            this.s0.e(23, 2131232348, rf6.L0(2131745741)).d(-328966, -328966);
            this.s0.e(9, 2131232380, rf6.L0(2131744982)).d(-328966, -328966);
            this.s0.e(13, 2131232397, rf6.L0(2131744851)).d(-328966, -328966);
            this.s0.e(14, 2131232281, rf6.L0(2131745065)).d(-328966, -328966);
            this.s0.e(19, 2131232423, rf6.L0(2131743369)).d(-328966, -328966);
            this.s0.e(20, 2131232423, rf6.L0(2131748946)).d(-328966, -328966);
            this.s0.e(7, 2131232123, rf6.L0(2131751521)).d(-328966, -328966);
            this.s0.e(8, 2131232102, rf6.L0(2131744257)).d(-328966, -328966);
            this.s0.J(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            T1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new ng8(this));
            c6 c6Var = new c6(this.I, (byte) 28);
            this.m0 = c6Var;
            c6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, g2i.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, g2i.a(-1.0f, this.o0 / pm.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            kh5 kh5Var = new kh5(this.I, pm.M(10.0f));
            this.p1 = kh5Var;
            this.i0.addView(kh5Var, g2i.e(-1, 68, 83));
            this.p1.setDelegate(new pg8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232233);
                this.B3[i6].setContentDescription(rf6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(ave.d0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], g2i.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new df8(this, (byte) 3));
            }
            this.U = new qg8(null, new j63(), (byte) 0);
            di8 di8Var = new di8(this.i0.getContext());
            this.U1 = di8Var;
            di8Var.setFactory(new dm3(this, (byte) 3));
            this.U1.setVisibility(4);
            I1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new rg8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            bj1 bj1Var = new bj1(this, this.I, wueVar);
            this.b1 = bj1Var;
            bj1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(pm.M(54.0f));
            this.b1.setBackgroundResource(2131231012);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, g2i.e(64, 64, 17));
            G();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, wueVar);
            this.e8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.e8.setBackgroundResource(2131231012);
            this.e8.setVisibility(4);
            this.i0.addView(this.e8, g2i.e(54, 54, 17));
            ya2 ya2Var = new ya2(this.H, (byte) 5);
            this.d8 = ya2Var;
            ya2Var.setBackgroundColor(2130706432);
            this.d8.b();
            this.d8.setTranslationY(pm.M(120.0f));
            ((TextView) this.d8.b).setText(rf6.M0(2131751277, "Done").toUpperCase());
            int i9 = ave.ig;
            bwe.X((TextView) this.d8.b, i9, wueVar);
            this.i0.addView(this.d8, g2i.e(-1, 48, 83));
            ((TextView) this.d8.d).setOnClickListener(new df8(this, (byte) 5));
            ((TextView) this.d8.b).setOnClickListener(new df8(this, (byte) 8));
            imf imfVar = new imf(false);
            this.D1 = imfVar;
            imfVar.n = new g88(this, (byte) 5);
            gi8 gi8Var4 = this.i0;
            Objects.requireNonNull(gi8Var4);
            this.E1 = new d3a(new ke8(gi8Var4, (byte) 2), false);
            mi8 mi8Var = new mi8(this.H, this);
            this.c8 = mi8Var;
            mi8Var.setTranslationY(pm.M(120.0f));
            this.c8.setVisibility(4);
            this.c8.setBackgroundColor(2130706432);
            this.i0.addView(this.c8, g2i.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            xp0 xp0Var = new xp0(this, this.I);
            this.T0 = xp0Var;
            this.i0.addView(xp0Var, g2i.e(-1, -2, 83));
            TextView textView = new TextView(this.i0.getContext());
            this.p0 = textView;
            textView.setTextSize(1, 15.0f);
            this.p0.setTypeface(pm.o());
            this.p0.setSingleLine(true);
            this.p0.setMaxLines(1);
            TextView textView2 = this.p0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.p0.setTextColor(-1);
            this.p0.setGravity(3);
            this.T0.addView(this.p0, g2i.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, g2i.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i10 = ave.xi;
            bwe.R(textView4, sue.e(x0(i10), 6.0f), bwe.M(i10), bwe.e(i10), wueVar);
            TextView textView5 = this.r0;
            int i11 = ave.Bi;
            bwe.X(textView5, i11, wueVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(rf6.M0(2131745064, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(pm.o());
            this.r0.setOnClickListener(new df8(this, (byte) 9));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, g2i.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            sg8 sg8Var = new sg8(this.H, this);
            this.g8 = sg8Var;
            sg8Var.setTimeHintContainer(this.i0);
            this.g8.setDelegate(new a01(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.f8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.f8.addView(this.g8, g2i.e(-1, 54, 83));
            n2(false, false);
            this.i0.addView(this.f8, g2i.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.I0;
            if (t7Var != null) {
                cn0 a10 = this.c0.a(t7Var);
                a10.q(u3h.i(wueVar));
                a10.s(pm.M(20.0f));
                a10.r(pm.M(7.0f));
                t7Var.setBackground(pm0.e(a10, pm.M(54.0f), pm.M(54.0f)));
            }
            ?? kv3Var = new kv3(this.H, rf6.L0(2131751131));
            this.k1 = kv3Var;
            cn0 a11 = this.c0.a(kv3Var);
            a11.q(u3h.i(wueVar));
            kv3Var.setBlurredBackgroundDrawable(a11);
            u8i.a(this.k1);
            this.k1.setOnClickListener(new df8(this, (byte) 11));
            this.i0.addView(this.k1, g2i.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            ri8 ri8Var = new ri8(this.H, wueVar, this.f0);
            this.s5 = ri8Var;
            kv3 kv3Var2 = ri8Var.c;
            cn0 a12 = this.c0.a(kv3Var2);
            a12.q(u3h.i(wueVar));
            kv3Var2.setBlurredBackgroundDrawable(a12);
            u8i.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new ef8(this, (byte) 21));
            this.i0.addView(this.s5, g2i.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new df8(this, (byte) 12));
            this.s5.setOnGalleryImage(new kf8(this, (byte) 4));
            e7 e7Var = new e7((byte) 4, this.H, this);
            this.i1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.i1;
            ln7 ln7Var = new ln7(this.H);
            this.h1 = ln7Var;
            e7Var2.setImageDrawable(ln7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.i1;
            cn0 a13 = this.c0.a(e7Var3);
            a13.q(u3h.i(null));
            a13.r(pm.M(4.0f));
            a13.s(pm.M(16.0f));
            e7Var3.setBackground(a13);
            u8i.a(this.i1);
            this.i0.addView(this.i1, g2i.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new df8(this, (byte) 13));
            ed6 ed6Var = new ed6(this.i0.getContext());
            this.j1 = ed6Var;
            ed6Var.setOnClickListener(new df8(this, (byte) 14));
            this.i0.addView(this.j1, g2i.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            w wVar2 = this.k0;
            gi8 gi8Var5 = this.i0;
            vg8 vg8Var2 = new vg8(this, context, wVar2, gi8Var5, gi8Var5, wueVar, this.f0, new ef8(this, (byte) 22));
            this.Y1 = vg8Var2;
            vg8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new kf8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new kf8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new df8(this, (byte) 15));
            ContextThemeWrapper contextThemeWrapper = this.I;
            w wVar3 = this.k0;
            gi8 gi8Var6 = this.i0;
            wg8 wg8Var2 = new wg8(this, contextThemeWrapper, wVar3, gi8Var6, gi8Var6, wueVar, this.f0, new ef8(this, (byte) 22));
            this.Z1 = wg8Var2;
            wg8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new kf8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new kf8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new df8(this, (byte) 16));
            xg8 xg8Var = new xg8(this, this.I);
            this.u5 = xg8Var;
            xg8Var.setVisibility(8);
            this.i0.addView(this.u5, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            e6b e6bVar2 = new e6b(this.I, wueVar);
            this.r5 = e6bVar2;
            e6bVar2.setCurrentAccount(this.X);
            this.i0.addView(this.r5, gi8Var.indexOfChild(this.J) - 1, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            zh8 zh8Var = new zh8(this);
            this.v5 = zh8Var;
            zh8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new df8(this, (byte) 17));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, g2i.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            zh8 zh8Var2 = new zh8(this);
            this.x5 = zh8Var2;
            zh8Var2.v0 = true;
            zh8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new df8(this, (byte) 18));
            this.w5.addView(this.x5, g2i.o(-2, 36));
            this.w5.addView(new Space(this.H), g2i.o(12, -1));
            zh8 zh8Var3 = new zh8(this);
            this.y5 = zh8Var3;
            zh8Var3.v0 = true;
            zh8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new df8(this, (byte) 19));
            this.w5.addView(this.y5, g2i.o(-2, 36));
            this.i0.addView(this.w5, g2i.e(-2, 36, 17));
            zh8 zh8Var4 = new zh8(this);
            this.z5 = zh8Var4;
            zh8Var4.setUndoState(false);
            this.z5.setRad(18);
            zh8 zh8Var5 = this.z5;
            zh8Var5.v0 = true;
            zh8Var5.setOnClickListener(new df8(this, (byte) 20));
            this.i0.addView(this.z5, g2i.e(-2, 36, 17));
            zh8 zh8Var6 = new zh8(this);
            this.A5 = zh8Var6;
            zh8Var6.setOutlineState(false);
            this.A5.setRad(18);
            zh8 zh8Var7 = this.A5;
            zh8Var7.v0 = true;
            zh8Var7.setOnClickListener(new df8(this, (byte) 21));
            this.i0.addView(this.A5, g2i.e(-2, 36, 17));
            g2(false, false);
            l2(false, false);
            ju5 ju5Var = new ju5((byte) 14, this.H, this);
            this.b2 = ju5Var;
            ju5Var.addView(this.Y1, g2i.e(-1, -1, 83));
            this.i0.addView(this.b2, g2i.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, g2i.e(-1, -1, 51));
            this.i0.addView(this.c2, g2i.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, g2i.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, g2i.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.h8 = textView6;
            textView6.setSingleLine(true);
            this.h8.setVisibility(8);
            this.h8.setText(rf6.M0(2131752056, "ChooseCover"));
            this.h8.setGravity(1);
            this.h8.setTextSize(1, 14.0f);
            this.h8.setTextColor(-7566196);
            this.i0.addView(this.h8, g2i.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            wj3 wj3Var = new wj3(this, this.H, wueVar);
            this.W0 = wj3Var;
            int M = pm.M(52.0f);
            int M2 = pm.M(38.0f);
            wj3Var.O = M;
            wj3Var.P = M2;
            wj3 wj3Var2 = this.W0;
            wj3Var2.w0 = true;
            cn0 a14 = this.c0.a(wj3Var2);
            a14.q(u3h.i(wueVar));
            wj3Var2.setBlurredBackgroundDrawable(a14);
            this.i0.addView(this.W0, g2i.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(rf6.M0(2131745163, "Send"));
            u8i.a(this.W0);
            this.W0.setOnClickListener(new df8(this, (byte) 22));
            this.W0.setOnLongClickListener(new lu(this, (byte) 11));
            xc5 xc5Var = new xc5(this.H);
            this.X0 = xc5Var;
            LinearLayout linearLayout3 = xc5Var.b;
            cn0 a15 = this.c0.a(linearLayout3);
            a15.q(u3h.i(wueVar));
            a15.s(pm.M(18.0f));
            a15.r(pm.M(7.0f));
            linearLayout3.setBackground(a15);
            LinearLayout linearLayout4 = this.X0.c;
            cn0 a16 = this.c0.a(linearLayout4);
            a16.q(u3h.i(wueVar));
            a16.s(pm.M(18.0f));
            a16.r(pm.M(7.0f));
            linearLayout4.setBackground(a16);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new df8(this, (byte) 23));
            this.X0.c.setOnClickListener(new df8(this, (byte) 24));
            this.i0.addView(this.X0, g2i.e(-1, 56, 80));
            nve nveVar2 = new nve((byte) 10, this.H, this);
            this.L0 = nveVar2;
            nveVar2.setOrientation(0);
            this.L0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
            nve nveVar3 = this.L0;
            cn0 a17 = this.c0.a(nveVar3);
            a17.q(u3h.i(wueVar));
            a17.r(pm.M(2.0f));
            a17.s(pm.M(22.0f));
            nveVar3.setBackground(a17);
            this.T0.addView(this.L0, g2i.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231742);
            ImageView imageView2 = this.d1;
            int M3 = pm.M(4.0f);
            int M4 = pm.M(6.0f);
            imageView2.setBackground(ave.U(pm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, g2i.o(48, 48));
            this.d1.setOnClickListener(new df8(this, (byte) 25));
            this.d1.setContentDescription(rf6.M0(2131751621, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232297);
            ImageView imageView4 = this.f1;
            int M5 = pm.M(4.0f);
            int M6 = pm.M(6.0f);
            imageView4.setBackground(ave.U(pm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, g2i.o(48, 48));
            this.f1.setOnClickListener(new df8(this, (byte) 26));
            this.f1.setContentDescription(rf6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231755);
            ImageView imageView6 = this.e1;
            int M7 = pm.M(4.0f);
            int M8 = pm.M(6.0f);
            imageView6.setBackground(ave.U(pm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, g2i.o(48, 48));
            this.e1.setOnClickListener(new df8(this, (byte) 27));
            this.e1.setContentDescription(rf6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231752);
            ImageView imageView8 = this.c1;
            int M9 = pm.M(4.0f);
            int M10 = pm.M(6.0f);
            imageView8.setBackground(ave.U(pm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, g2i.o(48, 48));
            this.c1.setOnClickListener(new df8(this, (byte) 28));
            this.c1.setContentDescription(rf6.M0(2131754805, "AccDescrPhotoEditor"));
            vlf vlfVar = new vlf(this.H);
            this.n1 = vlfVar;
            vlfVar.setTag(1);
            vlf vlfVar2 = this.n1;
            int M11 = pm.M(4.0f);
            int M12 = pm.M(6.0f);
            vlfVar2.setBackground(ave.U(pm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.m8 = F1();
            this.n1.a(Math.min(this.s8, this.t8), this.y8 && this.n8 > 1, this.r);
            this.n1.setContentDescription(rf6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, g2i.o(48, 48));
            this.n1.setOnClickListener(new kx5(this, parentActivity, (byte) 24));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231769);
            ImageView imageView10 = this.g1;
            int M13 = pm.M(4.0f);
            int M14 = pm.M(6.0f);
            imageView10.setBackground(ave.U(pm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, g2i.o(48, 48));
            this.g1.setOnClickListener(new df8(this, (byte) 29));
            this.g1.setContentDescription(rf6.M0(2131754806, "AccDescrPhotoAdjust"));
            ya2 ya2Var2 = new ya2(this.I, (byte) 5);
            this.Y0 = ya2Var2;
            ya2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, g2i.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new tf8(this, (byte) 0));
            ((TextView) this.Y0.b).setOnClickListener(new tf8(this, (byte) 1));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(ave.c0(-12763843, 0));
            this.Z0.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
            this.Z0.setText(rf6.L0(2131751619).toUpperCase());
            this.Z0.setTypeface(pm.o());
            this.Y0.addView(this.Z0, g2i.e(-2, -1, 49));
            this.Z0.setOnClickListener(new tf8(this, (byte) 2));
            ux4 ux4Var = new ux4(this.i0.getContext(), this);
            this.t6 = ux4Var;
            ux4Var.v = false;
            this.u6 = true;
            ux4Var.h = this;
            lf8 lf8Var2 = new lf8(this);
            this.E4.n0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = lf8Var2;
            this.D4.n0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = lf8Var2;
            this.F4.n0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = lf8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232723);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(pm.M(1.0f));
            this.R0.c(x0(i9), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, g2i.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += pm.m;
            }
            this.R0.setOnClickListener(new tf8(this, (byte) 3));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, g2i.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += pm.m;
            }
            this.S0.setOnClickListener(new tf8(this, (byte) 4));
            pi8 pi8Var = new pi8(this.H);
            this.s1 = pi8Var;
            pi8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new nt((byte) 11, 0, true));
            pi8 pi8Var2 = this.s1;
            st stVar = new st((byte) 21, this.H, this);
            this.t1 = stVar;
            pi8Var2.setAdapter(stVar);
            this.i0.addView(this.s1, g2i.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new si4(this, (byte) 21));
            UndoView undoView = new UndoView(this.I, null, false, wueVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(pm.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (pm.E1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(rf6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new tf8(this, (byte) 5));
                this.i0.addView(this.W3, g2i.e(64, 64, 17));
            }
            bwe.R(this.r0, sue.e(x0(i10), 6.0f), bwe.M(i10), bwe.e(i10), wueVar);
            bwe.X(this.r0, i11, wueVar);
            qg8 qg8Var = this.U;
            qg8Var.j0 = true;
            qg8Var.h0 = false;
            lte m = qg8Var.m(this.k0.getContext());
            pm.F2(m);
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

    public final void V() {
        vj8 vj8Var = this.d9;
        if (vj8Var != null && vj8Var.f()) {
            return;
        }
        this.d9 = gd3.c().h(this.l9);
    }

    @Override
    public final void V0() {
        D0();
    }

    public final void V1(s12 s12Var) {
        this.e2 = s12Var;
        s56 s56Var = this.f2;
        if (s56Var != null) {
            s56Var.a();
            this.f2 = null;
        }
        if (s12Var != null) {
            lkf lkfVar = s12Var.V;
            lkf lkfVar2 = lkfVar;
            if (lkfVar == null) {
                Window window = s12Var.getWindow();
                ?? obj = new Object();
                obj.c = new gpf(new WeakReference(window), (byte) 13);
                s12Var.V = obj;
                lkfVar2 = obj;
            }
            this.f2 = new s56(lkfVar2);
        }
    }

    public final boolean V2() {
        fr5 fr5Var = this.s2;
        if (fr5Var != null && fr5Var.d && !fr5Var.e) {
            return true;
        }
        return false;
    }

    public final boolean W0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void W1() {
        wu1 wu1Var;
        iqb iqbVar;
        ki8 ki8Var = this.d;
        if (ki8Var != null) {
            if (ki8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (wu1Var = this.n4) != null && (iqbVar = wu1Var.e) != null && !gd2.N(iqbVar) && iqbVar.slowmode_enabled) {
                    sk.K(this.H, rf6.M0(2131744802, "Slowmode"), rf6.M0(2131744795, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, k0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                st stVar = this.t1;
                if (w) {
                    stVar.i(D);
                    this.s1.E0(D);
                } else {
                    stVar.s(D);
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
            qe4.g(e, true);
        }
        this.k0.setFocusable(true);
        this.i0.setFocusable(true);
    }

    public final void X1() {
        float p = this.E4.p();
        float n = this.E4.n();
        if (p != 0.0f && n != 0.0f) {
            float h0 = h0(this.w4);
            float f0 = f0();
            float min = Math.min(f0 / n, h0 / p);
            float max = Math.max(h0 / ((int) (p * min)), f0 / ((int) (n * min)));
            this.c6 = max;
            K2(max);
        }
    }

    public final int Y(int i) {
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return 0;
                }
            } else if (i != 5 && i != 4 && i != 3) {
                return pm.M(14.0f);
            } else {
                return 0;
            }
        }
        return pm.M(16.0f);
    }

    public final void Y0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        int i;
        Bitmap.CompressFormat d0 = d0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                qe4.g(th, true);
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
        createBitmap.compress(d0, i, fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void Y1(CharSequence charSequence) {
        ji8 ji8Var = this.Q;
        this.h4 = (String) charSequence;
        ji8Var.c(charSequence);
        u2(true, false);
    }

    public final int Z(int i) {
        int M;
        int i2 = 0;
        if (i >= 0) {
            if (i != 1 && (i != 0 || this.g2 != 1)) {
                if (i == 3 && this.P1 != null) {
                    int M2 = pm.M(8.0f);
                    if (!this.s) {
                        i2 = pm.m;
                    }
                    return this.P1.getAdditionalTop() + M2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    M = pm.M(14.0f);
                    if (!this.s) {
                        i2 = pm.m;
                    }
                }
            } else {
                M = pm.M(16.0f);
                if (!this.s) {
                    i2 = pm.m;
                }
            }
            return M + i2;
        }
        return 0;
    }

    public final void Z0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(boolean):void");
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.o3 != z) {
            c6 c6Var = this.m0;
            if (z) {
                c6Var.setTag(1);
            } else {
                c6Var.setTag(null);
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
                ofFloat.addUpdateListener(new cf8(this, (byte) 0));
                ofFloat.addListener(new lh8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                qi8 qi8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                qi8Var.setVisibility(i);
                qi8 qi8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                qi8Var2.setAlpha(f);
            }
            if (this.o2 && this.m7 == null) {
                t7 t7Var = this.s0;
                if (z) {
                    t7Var.T(9);
                } else {
                    t7Var.u(9);
                }
            }
        }
    }

    public final int a0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a0(boolean):int");
    }

    public final void a1(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a1(android.graphics.Canvas):void");
    }

    public final boolean a2(int i) {
        hi8 hi8Var = this.m7;
        if (hi8Var != null) {
            if (hi8Var.a(i) || this.m7.e(i)) {
                boolean z = oia.a;
                if (a3i.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (oia.v0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, hp.g, 0.0f, 1.0f));
        this.r6.setInterpolator(this.v6);
        this.r6.setDuration(250L);
        this.r6.addListener(new dh8(this, (byte) 7));
        this.r6.start();
    }

    public final ClippingImageView[] b0(li8 li8Var) {
        int i;
        if (!pm.S1() && li8Var != null && li8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            dka dkaVar = li8Var.m;
            clippingImageViewArr[1] = dkaVar;
            dkaVar.setAdditionalTranslationY(li8Var.n);
        }
        return clippingImageViewArr;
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
            s12 s12Var = this.e2;
            if (s12Var != null) {
                qz qzVar = s12Var.b;
                qzVar.setScaleX(1.0f);
                qzVar.setScaleY(1.0f);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (W0() && this.d != null && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            CharSequence text = c0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.D7 && !TextUtils.equals(this.E7, text) && this.d.S(this.R4) != 0 && this.d.G() > 0) {
                this.D7 = false;
            }
            cw6 e0 = cw6.e0(this.X);
            wu1 wu1Var = this.n4;
            if (wu1Var != null && ((encryptedChat = wu1Var.h) == null || pm.Z0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Z = e0.Z(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.E7 = charSequence;
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                ds6Var.a = charSequence;
                ds6Var.n = Z;
            } else if (obj instanceof hs6) {
                hs6 hs6Var = (hs6) obj;
                hs6Var.I = charSequence;
                hs6Var.n = Z;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                W1();
            }
            ki8 ki8Var = this.d;
            if (ki8Var != null) {
                ki8Var.f(text);
            }
        }
    }

    public final uc1 c0() {
        ki8 ki8Var = this.d;
        if (ki8Var != null && ki8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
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
                    jl3 jl3Var = new jl3(null);
                    jl3Var.s2 = url;
                    ((LaunchActivity) this.H).v0(jl3Var, false, true);
                    A(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof gff) || pm.I3(url))) {
                sk.n0(this.n4, url, true, true);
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
                bf bfVar = this.T1;
                if (bfVar != null) {
                    bfVar.dismiss();
                    this.T1 = null;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                bf o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new of8(this, (byte) 0));
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.d43 r31, defpackage.wr6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, d43, wr6):void");
    }

    public final Bitmap.CompressFormat d0() {
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void d1(li8 li8Var) {
        if (this.y2) {
            x1(true);
        }
        z77 z77Var = this.V4;
        if (z77Var != null && !z77Var.P) {
            le4.I(this.X).g(this.V4.I0());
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
        ph8 ph8Var = this.X1;
        if (ph8Var != null) {
            ph8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        vq5 vq5Var = this.l5;
        if (vq5Var != null) {
            vq5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        s56 s56Var = this.f2;
        if (s56Var != null) {
            s56Var.a();
            this.f2 = null;
        }
        tn tnVar = this.n2;
        if (tnVar != null) {
            tnVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            rg8 rg8Var = this.a1[i];
            if (rg8Var != null) {
                rg8Var.d(-1, false, true);
            }
        }
        y1(0);
        sg8 sg8Var = this.g8;
        if (sg8Var != null) {
            sg8Var.a();
        }
        this.r1.d(false, 0);
        this.E4.e0(null);
        this.H4.a();
        this.D4.e0(null);
        this.G4.a();
        this.F4.e0(null);
        this.I4.a();
        this.i0.post(new gf8(this, li8Var, (byte) 0));
        ki8 ki8Var = this.d;
        if (ki8Var != null) {
            ki8Var.F();
        }
        kh5 kh5Var = this.p1;
        kh5Var.d.clear();
        kh5Var.e.clear();
        kh5Var.c.clear();
        ki8 ki8Var2 = this.d;
        if (ki8Var2 != null) {
            ki8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.C8 = 0.0f;
        this.D8 = 1.0f;
        if (li8Var != null) {
            li8Var.a.t0(true, true);
        }
        wu1 wu1Var = this.n4;
        if (wu1Var != null) {
            wu1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.Q4;
        if (bitmap != null) {
            bitmap.recycle();
            this.Q4 = null;
        }
    }

    public final boolean d2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if ((eVar instanceof wu1) && gd2.V(((wu1) eVar).e)) {
            c41 f = new j41(frameLayout, this.z2).f(gg7.w1(this.X).r4.z1.f(), new uf8(this, (byte) 2));
            f.w = new uf8(this, (byte) 3);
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

    public final int e0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (pm.n - this.w2.bottom) + pm.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.g2 != 1 && !z2) {
                measuredHeight += pm.m;
            }
        } else {
            measuredHeight = this.i0.getMeasuredHeight();
        }
        if ((i == 0 && this.g2 == 1) || i == 1) {
            additionalTop = pm.M(144.0f);
        } else if (i == 2) {
            additionalTop = pm.M(214.0f);
        } else if (i == 3) {
            additionalTop = this.P1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.P1.getAdditionalBottom() + pm.M(48.0f);
        } else {
            return measuredHeight;
        }
        return measuredHeight - additionalTop;
    }

    public final void e1(defpackage.z77 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.tq5 r24, defpackage.tq5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.li8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.e1(z77, org.telegram.tgnet.TLRPC$FileLocation, tq5, tq5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, li8):void");
    }

    public final void e2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
        z77 z77Var = this.V4;
        if (z77Var != null && z77.Z4(z77Var.k) && le4.I(this.V4.K1).V(this.e5[0])) {
            bfVar.X = rf6.M0(2131746735, null);
        } else {
            bfVar.X = rf6.M0(2131746749, null);
        }
        c2(alertDialog$Builder);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    public final int f0() {
        return e0(this.w4, false);
    }

    public final void f1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.H != null && this.o2) {
            try {
                z77 z77Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (z77Var != null) {
                    boolean Z4 = z77.Z4(z77Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        le4.I(this.X);
                        file = le4.P(this.V4.k, false, true);
                    }
                    z2 = Z4;
                } else if (this.c5 != null) {
                    le4.I(this.X);
                    tq5 tq5Var = this.c5;
                    if (tq5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = tq5Var.f;
                    }
                    String n0 = n0(tq5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File M = le4.M(tL_fileLocationToBeDeprecated, n0, z, true);
                    if (M != null && M.exists()) {
                        file = M;
                    } else {
                        le4.I(this.X);
                        tq5 tq5Var2 = this.c5;
                        if (tq5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = tq5Var2.f;
                        }
                        file = le4.M(tL_fileLocationToBeDeprecated2, n0(tq5Var2), false, true);
                    }
                } else {
                    hi8 hi8Var = this.m7;
                    if (hi8Var != null) {
                        file = hi8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(le4.B(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        z77 z77Var2 = this.V4;
                        if (z77Var2 != null) {
                            intent.setType(z77Var2.y1());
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
                    this.H.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744982, "ShareFile")), 500);
                    return;
                }
                e2();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void f2(final uc1 uc1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        ki8 ki8Var = this.d;
        if (ki8Var != null && ki8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = pm.M(f);
        float f3 = 1.0f;
        if (uc1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            uc1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            uc1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            uc1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            uc1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (uc1Var.getTag() == null) {
                if (uc1Var.getVisibility() != 0) {
                    uc1Var.setVisibility(0);
                    uc1Var.setAlpha(this.T0.getAlpha());
                    uc1Var.setTranslationY(f4);
                }
                uc1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        uc1 uc1Var2 = uc1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.m9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                uc1Var2.setAlpha(alpha2 * animatedFraction);
                                if (uc1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout = photoViewer.f8;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.m9;
                                float alpha3 = photoViewer.T0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                uc1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (uc1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout2 = photoViewer.f8;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).start();
            }
        } else if (uc1Var.getTag() != null) {
            uc1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    uc1 uc1Var2 = uc1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.m9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            uc1Var2.setAlpha(alpha2 * animatedFraction);
                            if (uc1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout = photoViewer.f8;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.m9;
                            float alpha3 = photoViewer.T0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            uc1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (uc1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout2 = photoViewer.f8;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(t43.h).withEndAction(new rc1(uc1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        uc1Var.setTag(num);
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
        wr6 wr6Var;
        if (this.r6 != null) {
            f5 = pm.V1(0.0f, this.i6, this.n6);
            f = pm.V1(this.c6, this.g6, this.n6);
            f2 = pm.V1(this.d6, this.h6, this.n6);
            f3 = pm.V1(this.a6, this.f6, this.n6);
            f4 = pm.V1(this.Z5, this.e6, this.n6);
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
        int h0 = h0(this.w4);
        int f0 = f0();
        canvas.translate(Y(this.w4), Z(this.w4));
        canvas.translate(f4, f3 + 0.0f);
        canvas.scale(f, f);
        canvas.rotate(f2);
        int p = this.E4.p();
        int n = this.E4.n();
        float f10 = h0;
        float f11 = p;
        float f12 = f10 / f11;
        float f13 = f0;
        float f14 = n;
        float f15 = f13 / f14;
        float min = Math.min(f12, f15);
        d43 d43Var = this.H1;
        int i = d43Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = d43Var.j;
        float f17 = d43Var.k;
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
        re2 re2Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && ((wr6) re2Var.d) != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float A = of4.A((f11 * f12) / f20, f25, 0.0f, f25);
            float A2 = of4.A((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-A) / 2.0f, (-A2) / 2.0f, A / 2.0f, A2 / 2.0f);
        }
        if (this.g2 == 1 || d43Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                wr6 wr6Var2 = (wr6) re2Var.d;
                if (wr6Var2 != null && wr6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                fi8 fi8Var = this.I2;
                if (fi8Var != null) {
                    fi8Var.setScaleX(this.F2.getScaleX());
                }
            }
            wr6 wr6Var3 = (wr6) re2Var.d;
            if (wr6Var3 != null) {
                f6 = wr6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float A3 = ((f24 / min) / of4.A(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(d43Var.d * f7, d43Var.e * f7);
            canvas.scale(A3, A3);
            canvas.translate(loa.C(d43Var.b, f18, min, f7), loa.C(d43Var.c, f19, min, f7));
            float f27 = d43Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (wr6Var = (wr6) re2Var.d) != null && wr6Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, of4.g(f9, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return h0(this.w4);
    }

    public final boolean g1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g1(android.view.MotionEvent):boolean");
    }

    public final void g2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        ki8 ki8Var = this.d;
        boolean z5 = false;
        if (ki8Var != null && ki8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        vg8 vg8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f2(vg8Var, z4, z2, this.M7);
        wg8 wg8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        f2(wg8Var, z5, z2, this.N7);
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

    public final int h0(int i) {
        int M;
        int width = this.i0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                M = pm.M(28.0f);
                return width - M;
            } else {
                return width;
            }
        }
        M = pm.M(32.0f);
        return width - M;
    }

    public final void h1() {
        Activity activity;
        if (!pm.J1(this.H)) {
            if (!pm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.H) == null || !activity.isInMultiWindowMode())) {
                if (this.J2 != null) {
                    if (!this.S3) {
                        return;
                    }
                } else {
                    uh8 uh8Var = this.j0;
                    if (uh8Var == null || !uh8Var.y || !uh8Var.K) {
                        return;
                    }
                }
                q1();
                return;
            }
            qe4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void h2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.h2(boolean, boolean):void");
    }

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        uh8 uh8Var;
        if (this.J2 != null || ((uh8Var = this.j0) != null && uh8Var.y)) {
            if (motionEvent.getX() >= ((h0(this.w4) / 3) << 1)) {
                z = true;
            } else {
                z = false;
            }
            long l0 = l0();
            long y0 = y0();
            if (l0 != -9223372036854775807L && y0 > 15000 && (!z || y0 - l0 > 10000)) {
                return true;
            }
        }
        return false;
    }

    public final float i0(boolean z) {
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
            i = pm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.G1.getMeasuredHeight() - pm.M(64.0f);
        float min = Math.min(this.G1.getMeasuredWidth(), measuredHeight - i) - (pm.M(16.0f) << 1);
        return Math.max(min / p, min / n);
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
            xp0 xp0Var = this.T0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.Y1.getEditTextHeight() + xp0Var.getHeight();
            if (this.v1) {
                i = pm.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xp0Var, property, 0.0f, editTextHeight + i);
            xp0 xp0Var2 = this.T0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xp0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.W0, property, 0.0f, pm.M(158.0f));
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
            mi8 mi8Var = this.c8;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mi8Var, property3, 0.0f, pm.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.d8, property3, 0.0f, pm.M(166.0f));
            View view4 = this.n0;
            Property property4 = View.ALPHA;
            if (this.U4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.i8.addListener(new lh8(this, z, (byte) 3));
        this.i8.setDuration(200L);
        this.i8.setInterpolator(pm.G);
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

    public final boolean j(z77 z77Var) {
        iqb iqbVar;
        if (z77Var.k != null && z77Var.j1() > 0 && this.w == 0 && z77Var.T == 0 && !z77Var.r1 && !z77.o4(z77Var.k) && !z77Var.E4()) {
            wu1 wu1Var = this.n4;
            if (wu1Var == null || (!wu1Var.u8() && this.n4.k4 == 0)) {
                long E0 = z77.E0(z77Var.k);
                if (E0 < 0) {
                    iqbVar = gg7.w1(this.X).O0(Long.valueOf(-E0));
                } else {
                    iqbVar = null;
                }
                return z77Var.u(iqbVar);
            }
            return false;
        }
        return false;
    }

    public final defpackage.zh2 j0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.j0():zh2");
    }

    public final void j1() {
        final File file;
        final z77 z77Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!k()) {
            return;
        }
        z77 z77Var2 = this.V4;
        File file2 = null;
        if (z77Var2 != null) {
            if (z77Var2.t() && !this.V4.i3()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.c4()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean Z4 = z77.Z4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                le4.I(this.X);
                file2 = le4.P(this.V4.k, false, true);
            }
            z77Var = z77Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = Z4;
        } else {
            file = null;
            z77Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new x(this, this.R4, new ArrayList(this.a7), this.d);
            yh8 yh8Var = new yh8();
            yh8Var.c = false;
            v2(false, true, yh8Var);
            pm.i3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    t30 t30Var;
                    Drawable[] drawableArr = PhotoViewer.m9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair N0 = pm.N0(file4);
                    int i = photoViewer.Y3;
                    photoViewer.Y3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) N0.first).intValue();
                    }
                    ds6 ds6Var = new ds6(i, absolutePath, intValue, z6, 0, 0);
                    ds6Var.m(N0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new th8(photoViewer, photoViewer.d, z77Var, ds6Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.P7 = (byte) 3;
                    photoViewer.B2(false, false);
                    photoViewer.u2(true, false);
                    wu1 wu1Var = photoViewer.n4;
                    if (wu1Var != null && wu1Var.e0 != null && wu1Var.g8()) {
                        photoViewer.n4.e0.W();
                    } else {
                        photoViewer.X0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(null, null, null, null, null, null, Collections.singletonList(ds6Var), 0, null);
                    xp0 xp0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    xp0Var.setTranslationY(pm.M(f));
                    wj3 wj3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    wj3Var.setTranslationY(pm.M(f2));
                    photoViewer.J.setTranslationY(-t30Var.getHeight());
                    di8 di8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    di8Var.setTranslationY(pm.M(f3));
                    photoViewer.F();
                    photoViewer.r2();
                    photoViewer.P7 = (byte) 0;
                }
            }, yh8Var.a);
            return;
        }
        e2();
    }

    public final void j2() {
        long a;
        if (this.H != null) {
            wu1 wu1Var = this.n4;
            if (wu1Var != null) {
                a = wu1Var.a();
            } else {
                ki8 ki8Var = this.d;
                if (ki8Var != null) {
                    a = ki8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            sk.H(this.H, j, -1L, 0, false, new lf8(this), null, new pk(-1, -14342875, 520093695, -1, -115203550, 620756991, ave.v0(null, ave.Bi, false), ave.v0(null, ave.xi, false), ave.v0(null, ave.zi, false)), null);
        }
    }

    public final boolean k() {
        wu1 wu1Var = this.n4;
        if (wu1Var != null) {
            if (wu1Var.f == null) {
                iqb iqbVar = wu1Var.e;
                if (iqbVar != null && !gd2.r0(iqbVar)) {
                    if (gd2.p(this.n4.e) || gd2.u(this.n4.e)) {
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

    public final defpackage.bmf k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():bmf");
    }

    public final void k1(ArrayList arrayList, int i, e68 e68Var) {
        n1(null, null, null, null, null, arrayList, null, i, e68Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void k2(ArrayList arrayList) {
        boolean z;
        Integer num;
        bof bofVar;
        z77 z77Var;
        boolean z2;
        gi8 gi8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        wu1 wu1Var = this.n4;
        if (wu1Var != null && wu1Var.e0 != null && wu1Var.getFragmentView() != null) {
            xr1 xr1Var = this.n4.e0;
            if (xr1Var.r3) {
                xr1Var.o2();
                z2 = true;
            } else {
                z2 = false;
            }
            pm.l3(this.n4.getParentActivity(), this.c);
            this.n4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (bofVar = this.J2) != null && bofVar.S() > 1500 && (z77Var = this.V4) != null && z77.Z4(z77Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            z77 z77Var2 = (z77) arrayList.get(0);
            String K = gd2.K(false, gg7.w1(this.X).O0(Long.valueOf(-z77.E0(z77Var2.k))));
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                dd8.r(sb, gg7.w1(this.X).S2, "/", K, "/");
                sb.append(z77Var2.j1());
                str = sb.toString();
            }
        }
        ah8 ah8Var = new ah8(this, this.H, this.n4, arrayList, str, num, gi8Var, z);
        ah8Var.r0(false);
        ah8Var.getWindow().setSoftInputMode(48);
        pm.i3(new y78(this, ah8Var, (byte) 10), 250L);
        ah8Var.show();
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
        pd8 pd8Var = this.G1;
        if (pd8Var != null && (animatorSet = pd8Var.s) != null) {
            animatorSet.cancel();
            pd8Var.s = null;
            pd8Var.f = false;
        }
    }

    public final long l0() {
        uh8 uh8Var = this.j0;
        if (uh8Var != null && uh8Var.y) {
            return uh8Var.getCurrentPosition();
        }
        bof bofVar = this.J2;
        if (bofVar == null) {
            return 0L;
        }
        return bofVar.S();
    }

    public final void l1(TLRPC.FileLocation fileLocation, tq5 tq5Var, ei8 ei8Var) {
        n1(null, fileLocation, tq5Var, null, null, null, null, 0, ei8Var, null, 0L, 0L, 0L, true, null, null);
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
        e6b e6bVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            e6bVar.animate().setListener(null).cancel();
            e6b e6bVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            e6bVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            xg8 xg8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            xg8Var.setVisibility(i3);
            xg8 xg8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            xg8Var2.setAlpha(f3);
        } else if (z) {
            if (e6bVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (e6bVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new ij4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new ij4(this.u5)).start();
        }
        e6b e6bVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        e6bVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.J7) {
            z3 = true;
        } else {
            z3 = false;
        }
        zh8 zh8Var = this.v5;
        if (!z2) {
            zh8Var.animate().setListener(null).cancel();
            zh8 zh8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            zh8Var2.setVisibility(i);
            zh8 zh8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            zh8Var3.setAlpha(f2);
        } else if (z3) {
            if (zh8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (zh8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new ij4(this.v5)).start();
        }
        zh8 zh8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        zh8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.J7) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2(z4, z2);
        e6b e6bVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        e6bVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        zh8 zh8Var5 = this.A5;
        if (!z2) {
            zh8Var5.animate().setListener(null).cancel();
            zh8 zh8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            zh8Var6.setVisibility(i4);
            zh8 zh8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            zh8Var7.setAlpha(f4);
            zh8 zh8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            zh8Var8.setScaleX(f);
            zh8 zh8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            zh8Var9.setScaleY(f5);
        } else if (z6) {
            if (zh8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                qp8.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t43.h, 400L);
            }
        } else if (zh8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            qp8.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ij4(this.A5)), t43.h, 400L);
        }
        zh8 zh8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        zh8Var10.setTag(num3);
    }

    public final void m() {
        if (this.g2 == 11) {
            zh8 zh8Var = this.v5;
            if (zh8Var.r0 == 2) {
                zh8Var.setCutOutState(true);
                h2(true, true);
                this.r5.g();
                this.i0.invalidate();
            }
        }
    }

    public final TLObject m0(int i, long[] jArr) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.g7;
        if (!arrayList.isEmpty()) {
            if (i >= arrayList.size()) {
                return null;
            }
            if (jArr != null) {
                jArr[0] = ((m2a) arrayList.get(i)).b.size;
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
            return ((tq5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        z77 z77Var = (z77) arrayList5.get(i);
        fac facVar = z77Var.k;
        if (facVar instanceof whc) {
            gac gacVar = facVar.action;
            if (gacVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return gacVar.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize y = le4.y(z77Var.p0, pm.b1(false), false, null, false);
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
            mfc mfcVar = z77Var.a1;
            if (mfcVar != null) {
                TLRPC.Document document = mfcVar.document;
                if (document != null) {
                    TLRPC.PhotoSize y2 = le4.y(document.thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j2 = y2.size;
                        jArr[0] = j2;
                        if (j2 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return y2;
                }
                TLRPC.Photo photo = mfcVar.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y3 = le4.y(photo.sizes, pm.b1(false), false, null, true);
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
            } else if (((z77.s1(facVar) instanceof fgc) && z77.s1(z77Var.k).photo != null) || ((z77.s1(z77Var.k) instanceof ogc) && z77.s1(z77Var.k).webpage != null)) {
                TLRPC.PhotoSize y4 = le4.y(z77Var.p0, pm.b1(true), false, null, true);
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
            } else if (z77.s1(z77Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) z77.s1(z77Var.k)).photo;
            } else {
                if (z77Var.I0() != null && z77.k3(z77Var.I0())) {
                    TLRPC.PhotoSize y5 = le4.y(z77Var.I0().thumbs, 90, false, null, false);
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

    public final boolean m1(z77 z77Var, wu1 wu1Var, long j, long j2, long j3, ei8 ei8Var) {
        return n1(z77Var, null, null, null, null, null, null, 0, ei8Var, wu1Var, j, j2, j3, true, null, null);
    }

    public final void m2(boolean z) {
        Integer num;
        float f;
        float f2;
        uh8 uh8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((uh8Var = this.j0) == null || !uh8Var.y || uh8Var.w.isEmpty())) {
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
        gh8 gh8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        gh8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        gh8 gh8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gh8Var2, property, f);
        gh8 gh8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(gh8Var3, property2, f2);
        gh8 gh8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gh8Var4, property3, f4);
        gh8 gh8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = pm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(gh8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(t43.h);
        this.w3.addListener(new dh8(this, (byte) 1));
        this.w3.start();
    }

    public final void n() {
        Runnable runnable = this.L2;
        if (runnable != null) {
            pm.r(runnable);
            this.L2 = null;
        }
    }

    public final boolean n1(z77 z77Var, TLRPC.FileLocation fileLocation, tq5 tq5Var, tq5 tq5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, ki8 ki8Var, wu1 wu1Var, long j, long j2, long j3, boolean z, hi8 hi8Var, Integer num) {
        fac facVar;
        ki8 ki8Var2;
        nt1 nt1Var;
        nt1 nt1Var2;
        nt1 nt1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((ki8Var != null || !photoViewer.q()) && (z77Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || tq5Var != null || hi8Var != null))) {
            li8 M = ki8Var.M(z77Var, fileLocation, i, true, false);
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
                if ((wu1Var != null && wu1Var.h != null) || ((photoViewer.B5 != 0 && gg7.w1(photoViewer.X).I2(photoViewer.B5)) || ((z77Var != null && (gg7.w1(photoViewer.X).I2(z77.E0(z77Var.k)) || ((facVar = z77Var.k) != null && facVar.noforwards))) || ((z77Var != null && z77Var.J2()) || photoViewer.M0(hi8Var))))) {
                    photoViewer.h0.flags |= 8192;
                    pm.j2();
                } else {
                    photoViewer.h0.flags &= -8193;
                    pm.j2();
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
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(photoViewer, (byte) 2));
                }
                photoViewer.D7 = false;
                photoViewer.y2 = false;
                photoViewer.S = true;
                photoViewer.T = false;
                photoViewer.C3 = true;
                photoViewer.H2 = false;
                photoViewer.n4 = wu1Var;
                photoViewer.v4 = num != null;
                tg8 tg8Var = photoViewer.k1;
                if (tg8Var != null) {
                    tg8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                ii8 ii8Var = photoViewer.R;
                if (ii8Var != null) {
                    ii8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                r7g r7gVar = photoViewer.Q7;
                if (r7gVar != null) {
                    r7gVar.a();
                    photoViewer.Q7 = null;
                }
                r7g r7gVar2 = (r7g) new uv0(ws7.f(photoViewer.X), photoViewer).b;
                r7gVar2.d(ws7.r4);
                r7gVar2.b(ws7.b2);
                r7gVar2.b(ws7.a2);
                r7gVar2.b(ws7.y3);
                r7gVar2.b(ws7.Z1);
                r7gVar2.b(ws7.Y);
                r7gVar2.b(ws7.X);
                r7gVar2.b(ws7.k3);
                r7gVar2.b(ws7.v);
                r7gVar2.b(ws7.e2);
                r7gVar2.b(ws7.d2);
                r7gVar2.b(ws7.o0);
                r7gVar2.b(ws7.A1);
                photoViewer.Q7 = r7gVar2;
                photoViewer.d = ki8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (wu1Var == null || (nt1Var3 = wu1Var.H0) == null || !nt1Var3.R) ? null : wu1Var.J3;
                photoViewer.I5 = (wu1Var == null || (nt1Var2 = wu1Var.H0) == null || !nt1Var2.R) ? null : wu1Var.M3;
                photoViewer.J5 = (wu1Var == null || (nt1Var = wu1Var.H0) == null || !nt1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = hi8Var;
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
                    if (z77Var != null) {
                        int i2 = z77Var.K1;
                        tn l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (z77.Z4(z77Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.v0();
                                if (MediaController.x().H(z77Var)) {
                                    photoViewer.h3 = z77Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !le4.I(i2).W(z77Var.I0(), true) && (photoViewer.n2.s() || !le4.I(i2).W(z77Var.I0(), false));
                                photoViewer.n2 = null;
                            } else if (z77Var.v2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (hi8Var != null) {
                        tn l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && hi8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.v0();
                            TLObject d = hi8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !le4.I(photoViewer.X).W(document, true) && (photoViewer.n2.s() || !le4.I(photoViewer.X).W(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.e1(z77Var, fileLocation, tq5Var, tq5Var2, arrayList, arrayList2, list, i, M);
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
                    tn l3 = imageReceiver3.l();
                    int i4 = l3 != null ? l3.d[2] : 0;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    ClippingImageView[] b0 = photoViewer.b0(M);
                    photoViewer.o6 = 1.0f;
                    for (int i5 = 0; i5 < b0.length; i5++) {
                        ClippingImageView clippingImageView = b0[i5];
                        boolean z2 = M.r;
                        clippingImageView.R = photoViewer.m4;
                        clippingImageView.O = true;
                        clippingImageView.Q = z2;
                        clippingImageView.setVisibility(0);
                        b0[i5].setRadius(M.h);
                        ClippingImageView clippingImageView2 = b0[i5];
                        int i6 = M.a.Z;
                        clippingImageView2.e = i3;
                        clippingImageView2.f = i6;
                        clippingImageView2.setImageBitmap(M.e);
                    }
                    photoViewer.E0();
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
                    for (int i7 = 0; i7 < b0.length; i7++) {
                        if (b0.length <= 1 && !M.r) {
                            b0[i7].setAlpha(1.0f);
                        } else {
                            b0[i7].setAlpha(0.0f);
                        }
                        b0[i7].setPivotX(0.0f);
                        b0[i7].setPivotY(0.0f);
                        b0[i7].setScaleX(M.k);
                        b0[i7].setScaleY(M.k);
                        b0[i7].setTranslationX((rectF.left * M.k) + M.b);
                        b0[i7].setTranslationY((rectF.top * M.k) + M.c);
                        b0[i7].setLayoutParams(layoutParams2);
                    }
                    photoViewer = this;
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new s(this, b0, layoutParams2, f, M, f2, ki8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((ki8Var2 = photoViewer.d) == null || !ki8Var2.P())) {
                        photoViewer.X0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.e1(z77Var, fileLocation, tq5Var, tq5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.E0();
                    photoViewer.J1();
                    wu1 wu1Var2 = photoViewer.n4;
                    if (wu1Var2 != null) {
                        wu1Var2.o6();
                        UndoView undoView = wu1Var2.R3;
                        if (undoView != null) {
                            undoView.d(false, 1);
                        }
                        photoViewer.n4.getFragmentView().invalidate();
                    }
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new u(photoViewer, ki8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(rf6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                qe4.g(e, true);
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
                    this.g8.setTranslationY(pm.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.O7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.O7.cancel();
                }
                sg8 sg8Var = this.g8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sg8Var, View.TRANSLATION_Y, sg8Var.getTranslationY(), 0.0f);
                this.O7 = ofFloat;
                ofFloat.setDuration(220L);
                this.O7.setInterpolator(t43.f);
                this.O7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.O7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.O7.cancel();
            }
            sg8 sg8Var2 = this.g8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sg8Var2, View.TRANSLATION_Y, sg8Var2.getTranslationY(), pm.M(58.0f));
            this.O7 = ofFloat2;
            ofFloat2.addListener(new ij4(this.f8));
            this.O7.setDuration(220L);
            this.O7.setInterpolator(t43.f);
            this.O7.start();
        }
        FrameLayout frameLayout3 = this.f8;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.f8.setTranslationY(this.T0.getTranslationY() - (this.Y1.getAlpha() * c50.d(46.0f, this.Y1.getEditTextHeight(), 0)));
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
            this.D2.animate().alpha(1.0f).setInterpolator(t43.j).setDuration(85L).setListener(new j68(this, textureView.getBitmap(), (byte) 1)).start();
        }
    }

    public final String o0(int i) {
        ocd ocdVar;
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    m2a m2aVar = (m2a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2aVar.b.dc_id);
                    sb.append("_");
                    return zo6.r(sb, m2aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof hs6) {
                                hs6 hs6Var = (hs6) obj;
                                TLRPC.PhotoSize photoSize = hs6Var.L;
                                if (photoSize != null) {
                                    return le4.t(null, photoSize);
                                }
                                TLRPC.Document document = hs6Var.J;
                                if (document != null) {
                                    return le4.t(null, document);
                                }
                                return Utilities.a(hs6Var.C) + "." + sq5.x(hs6Var.C, "jpg");
                            } else if (obj instanceof pmb) {
                                pmb pmbVar = (pmb) obj;
                                TLRPC.Document document2 = pmbVar.document;
                                if (document2 != null) {
                                    return le4.t(null, document2);
                                }
                                TLRPC.Photo photo = pmbVar.photo;
                                if (photo != null) {
                                    return le4.t(null, le4.y(photo.sizes, pm.b1(false), false, null, false));
                                }
                                if (pmbVar.content instanceof pcd) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(pmbVar.content.url));
                                    sb2.append(".");
                                    ocd ocdVar2 = pmbVar.content;
                                    sb2.append(sq5.x(ocdVar2.url, le4.J(ocdVar2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        hi8 hi8Var = this.m7;
                        if (hi8Var != null) {
                            return hi8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        tq5 tq5Var = (tq5) arrayList2.get(i);
                        tq5 tq5Var2 = (tq5) this.d7.get(i);
                        if (tq5Var != null) {
                            if (tq5Var2 != null && tq5Var2 != tq5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(tq5Var2.f.volume_id);
                                sb3.append("_");
                                return loa.l(sb3, tq5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(tq5Var.f.volume_id);
                            sb4.append("_");
                            return loa.l(sb4, tq5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    fac facVar = ((z77) arrayList3.get(i)).k;
                    Pattern pattern = le4.M;
                    if (facVar != null) {
                        if (facVar instanceof whc) {
                            TLRPC.Photo photo2 = facVar.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (y3 = le4.y(arrayList4, pm.b1(false), false, null, false)) != null) {
                                    return le4.t(null, y3);
                                }
                                return "";
                            }
                            return "";
                        } else if (z77.s1(facVar) instanceof rfc) {
                            return le4.t(null, z77.s1(facVar).document);
                        } else {
                            if (z77.s1(facVar) instanceof fgc) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = z77.s1(facVar).photo.sizes;
                                if (arrayList5.size() > 0 && (y2 = le4.y(arrayList5, pm.b1(true), false, null, true)) != null) {
                                    return le4.t(null, y2);
                                }
                                return "";
                            } else if (z77.s1(facVar) instanceof ogc) {
                                if (z77.s1(facVar).webpage.document != null) {
                                    return le4.t(null, z77.s1(facVar).webpage.document);
                                }
                                if (z77.s1(facVar).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = z77.s1(facVar).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (y = le4.y(arrayList6, pm.b1(false), false, null, false)) != null) {
                                        return le4.t(null, y);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((z77.s1(facVar) instanceof TLRPC.TL_messageMediaInvoice) && (ocdVar = ((TLRPC.TL_messageMediaInvoice) z77.s1(facVar)).webPhoto) != null) {
                                return Utilities.a(ocdVar.url) + "." + sq5.x(ocdVar.url, le4.J(ocdVar.mime_type));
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

    public final boolean o1(ArrayList arrayList, int i, long j, long j2, long j3, ki8 ki8Var) {
        return n1((z77) arrayList.get(i), null, null, null, arrayList, null, null, i, ki8Var, null, j, j2, j3, true, null, null);
    }

    public final void o2() {
        bof bofVar;
        if (this.v1 && (bofVar = this.J2) != null && !bofVar.c0() && !T0()) {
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
        t6 t6Var = this.E0;
        if (t6Var != null) {
            if (this.j2) {
                f = -pm.M(4.0f);
            } else {
                f = 0.0f;
            }
            t6Var.setTranslationX(f);
        }
        t7 t7Var = this.I0;
        if (t7Var != null) {
            S1(t7Var, this.j2, false);
        }
        boolean z = this.i2;
        if (z && this.M == null) {
            cn0 c = this.c0.c(this.K, null, false);
            c.q(u3h.i(this.z2));
            c.s(pm.M(20.0f));
            c.r(pm.M(7.0f));
            int M = pm.M(54.0f);
            int M2 = pm.M(54.0f);
            Matrix matrix = pm0.a;
            this.M = new om0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            u8i.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final tq5 p0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((m2a) arrayList.get(i)).b.size;
                    }
                    m2a m2aVar = (m2a) arrayList.get(i);
                    if (m2aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = m2aVar;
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
                        return (tq5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        z77 z77Var = (z77) arrayList4.get(i);
                        fac facVar = z77Var.k;
                        if (facVar instanceof whc) {
                            if (!(facVar.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize y = le4.y(z77Var.p0, pm.b1(false), false, null, false);
                                if (y != null) {
                                    if (jArr != null) {
                                        long j = y.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tq5.f(y, z77Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            mfc mfcVar = z77Var.a1;
                            if (mfcVar != null) {
                                TLRPC.Document document = mfcVar.document;
                                if (document != null) {
                                    return tq5.c(document);
                                }
                                TLRPC.Photo photo = mfcVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y2 = le4.y(photo.sizes, pm.b1(false), false, null, true);
                                    if (y2 != null) {
                                        if (jArr != null) {
                                            long j2 = y2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tq5.f(y2, z77Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((z77.s1(facVar) instanceof fgc) && z77.s1(z77Var.k).photo != null) || ((z77.s1(z77Var.k) instanceof ogc) && z77.s1(z77Var.k).webpage != null)) {
                                if (z77.H3(z77Var.k)) {
                                    return tq5.c(z77Var.I0());
                                }
                                TLRPC.PhotoSize y3 = le4.y(z77Var.p0, pm.b1(true), false, null, true);
                                if (y3 != null) {
                                    if (jArr != null) {
                                        long j3 = y3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return tq5.f(y3, z77Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (z77.s1(z77Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return tq5.p(o6g.c(((TLRPC.TL_messageMediaInvoice) z77.s1(z77Var.k)).webPhoto));
                            } else {
                                if (z77Var.I0() != null) {
                                    TLRPC.Document I0 = z77Var.I0();
                                    if (this.E5 == 5) {
                                        return tq5.c(I0);
                                    }
                                    if (z77.k3(z77Var.I0())) {
                                        TLRPC.PhotoSize y4 = le4.y(I0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = y4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return tq5.d(y4, I0);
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

    public final void p1(List list, int i, int i2, boolean z, ki8 ki8Var, wu1 wu1Var) {
        boolean z2;
        xo xoVar;
        int i3 = i2;
        this.l2 = z;
        wj3 wj3Var = this.W0;
        int i4 = 0;
        if (wj3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wj3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.W0.setResourceId(2131232725);
                    layoutParams.bottomMargin = pm.M(1.0f);
                } else {
                    this.W0.setResourceId(2131231204);
                    this.W0.setPadding(0, pm.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = pm.M(1.0f);
                }
            } else {
                this.W0.setResourceId(2131232725);
                layoutParams.bottomMargin = pm.M(1.0f);
            }
            this.W0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.r5 != null) {
            this.J7 = false;
            ImageView imageView = this.g1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            zh8 zh8Var = this.A5;
            if (zh8Var != null) {
                zh8Var.m(false, false);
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
            this.d = ki8Var;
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
            E0();
            J1();
        } else if (z3 && this.g2 != i3 && i3 == 11) {
            this.g2 = i3;
            this.y2 = false;
            this.Q.c("");
            this.Q.a("", false);
            this.d = ki8Var;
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
            ji8 ji8Var = this.Q;
            if (ji8Var != null && (xoVar = ji8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                xoVar.setVisibility(i4);
            }
            n1(null, null, null, null, null, null, list, i, ki8Var, wu1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void p2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.p2(int):void");
    }

    public final boolean q() {
        if (this.p4 != 0) {
            H0();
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

    public final void q1() {
        bof bofVar = this.J2;
        if (bofVar != null) {
            bofVar.f0();
            return;
        }
        uh8 uh8Var = this.j0;
        if (uh8Var != null) {
            uh8Var.d();
        }
    }

    public final void q2(int i, boolean z) {
        if (this.V4 != null) {
            x1(false);
            le4.I(this.X).g(this.V4.I0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                x1(false);
                le4.I(this.X).g((TLRPC.Document) d);
            }
        }
        kh5 kh5Var = this.p1;
        if (kh5Var != null) {
            kh5Var.setAnimateBackground(true);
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
            up.b(0);
            if (uh2.a0().c0()) {
                uh2.a0().m0(j0());
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void r(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            wj8 wj8Var = this.z3;
            if (wj8Var != null) {
                wj8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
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
            kh8 kh8Var = this.C2;
            if (kh8Var != null) {
                int[] iArr = this.D3;
                kh8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                fi8 fi8Var = this.I2;
                if (fi8Var != null) {
                    fi8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new cf8(this, (byte) 5));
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
                arrayList.add(ObjectAnimator.ofInt(this.P0, hp.d, 255));
                fi8 fi8Var2 = this.I2;
                if (fi8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(fi8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property4, y));
                }
                t0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new tl(this, view, (byte) 21));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new ch8(this, view, (byte) 1));
                animatorSet.start();
                yh8 yh8Var = new yh8();
                yh8Var.c = false;
                yh8Var.d = false;
                yh8Var.a = (short) 250;
                yh8Var.b = decelerateInterpolator;
                v2(true, true, yh8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final int r0() {
        return this.w2.left;
    }

    public final void r1(boolean z) {
        a79 x;
        re2 re2Var = this.Z4;
        ArrayList arrayList = (ArrayList) re2Var.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zlf zlfVar = (zlf) ((ArrayList) re2Var.f).get(i);
                if (zlfVar.a == 0 && (zlfVar.b & 1) != 0) {
                    View view = zlfVar.I;
                    if ((view instanceof wf0) && (x = ((wf0) view).getImageReceiver().x()) != null) {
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
        oh8 oh8Var;
        int i2;
        oh8 oh8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        pd8 pd8Var = this.G1;
        if (pd8Var != null) {
            pd8Var.setVisibility(4);
        }
        this.s1.setVisibility(8);
        this.s1.setAlpha(0.0f);
        this.s1.setTranslationY(-pm.M(10.0f));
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
        re2 re2Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = pm.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (oh8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.H1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = p;
                    p = n;
                    float f3 = p;
                    float f4 = i2;
                    this.g6 = A1(false) * (Math.min(h0(3) / f3, e0(3, false) / f4) / Math.min(h0(this.w4) / f3, f0() / f4));
                    Rect rect = this.w2;
                    this.e6 = (rect.left / 2) - (rect.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f32 = p;
                float f42 = i2;
                this.g6 = A1(false) * (Math.min(h0(3) / f32, e0(3, false) / f42) / Math.min(h0(this.w4) / f32, f0() / f42));
                Rect rect2 = this.w2;
                this.e6 = (rect2.left / 2) - (rect2.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            } else {
                f = 0.0f;
                int i5 = -pm.M(44.0f);
                if (!this.s) {
                    i = pm.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.f6 = f5;
                if (this.P1 != null) {
                    float additionalTop = (oh8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                wr6 wr6Var = (wr6) re2Var.d;
                if (wr6Var != null) {
                    int i6 = wr6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * wr6Var.e);
                    i2 = (int) (n * wr6Var.f);
                    float f322 = p;
                    float f422 = i2;
                    this.g6 = A1(false) * (Math.min(h0(3) / f322, e0(3, false) / f422) / Math.min(h0(this.w4) / f322, f0() / f422));
                    Rect rect22 = this.w2;
                    this.e6 = (rect22.left / 2) - (rect22.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f3222 = p;
                float f4222 = i2;
                this.g6 = A1(false) * (Math.min(h0(3) / f3222, e0(3, false) / f4222) / Math.min(h0(this.w4) / f3222, f0() / f4222));
                Rect rect222 = this.w2;
                this.e6 = (rect222.left / 2) - (rect222.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            }
        } else {
            f = 0.0f;
        }
        oh8 oh8Var3 = this.P1;
        if (oh8Var3 != null) {
            if (this.g2 == 11 && (re2Var == null || ((wr6) re2Var.d) == null)) {
                z = true;
            } else {
                z = false;
            }
            oh8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(pm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-pm.M(12.0f), f);
        ofFloat.addUpdateListener(new cf8(this, (byte) 7));
        ofFloat2.addUpdateListener(new cf8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, hp.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.i0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new dh8(this, (byte) 3));
        this.r6.start();
    }

    public final void s() {
        li8 li8Var = this.f5;
        if (li8Var != null) {
            li8Var.a.t0(true, true);
        }
        ki8 ki8Var = this.d;
        li8 li8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (ki8Var != null) {
            z77 z77Var = this.V4;
            tq5 tq5Var = this.b5;
            if (tq5Var != null) {
                tL_fileLocationToBeDeprecated = tq5Var.f;
            }
            li8Var2 = ki8Var.M(z77Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = li8Var2;
        if (li8Var2 != null && !li8Var2.s) {
            li8Var2.a.t0(false, true);
        }
    }

    public final TLRPC.Document s0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof xr6) {
                xr6 xr6Var = (xr6) obj;
                if (!xr6Var.v && !xr6Var.w && !xr6Var.u) {
                    return this.I7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void s1() {
        bof bofVar = this.J2;
        if (bofVar != null) {
            bofVar.g0();
            return;
        }
        uh8 uh8Var = this.j0;
        if (uh8Var != null) {
            uh8Var.e();
        }
    }

    public final void s2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.s2():void");
    }

    public void setAnimationValue(float f) {
        this.n6 = f;
        this.i0.invalidate();
        H0();
    }

    public final void t() {
        z77 z77Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        z77 z77Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((z77Var = this.V4) == null || !z77Var.E4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    z77 z77Var3 = (z77) arrayList.get(i4);
                    if (!z77.Z4(z77Var3.k) && !z77Var3.s5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (z77Var3.s5() && (z77Var2 = this.V4) != null && z77Var2.j1() == z77Var3.j1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = z77Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = z77Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document I0 = z77Var3.I0();
                        if (I0 != null) {
                            int size = I0.attributes.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    break;
                                }
                                jvb jvbVar = I0.attributes.get(i5);
                                if (jvbVar instanceof qvb) {
                                    i = jvbVar.w;
                                    i2 = jvbVar.h;
                                    break;
                                }
                                i5++;
                            }
                        }
                        Point point = pm.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.N) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.i0.getMeasuredHeight() + ((int) (i2 / (i / this.i0.getMeasuredWidth())))) / 2) - pm.M(48.0f);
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
                                f2 = (f - this.H6) + ((-point.x) - pm.M(15.0f));
                            } else {
                                float f3 = this.G6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - pm.M(48.0f));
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

    public final pa9 t0(boolean z) {
        vj8 vj8Var;
        do4 do4Var;
        RectF rectF = new RectF();
        if (!z && (vj8Var = this.d9) != null && (do4Var = vj8Var.e) != null) {
            do4Var.g(rectF);
        } else {
            pg8 pg8Var = this.l9;
            do4.k(rectF, pg8Var.X(), pg8Var.m0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void t2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        y37 e;
        float f;
        int i;
        y37 e2;
        y37 e3;
        boolean z;
        if (!W0()) {
            return;
        }
        this.c9 = true;
        bof bofVar = this.J2;
        if (bofVar != null) {
            if (!up.x() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            bofVar.s0(z);
        }
        if (this.J2 != null && up.x() && ((atomicInteger = up.b) == null || atomicInteger.get() <= 0)) {
            ie9 f2 = up.f();
            if (f2 == null) {
                a = -1;
            } else {
                a = f2.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            ie9 f3 = up.f();
            if (f3 == null) {
                m = false;
            } else if (!up.a) {
                m = !f3.l();
            } else {
                m = f3.m();
            }
            bof bofVar2 = this.J2;
            if (m) {
                bofVar2.g0();
            } else {
                bofVar2.f0();
            }
            if (this.I != null) {
                float h = up.h();
                ie9 f4 = up.f();
                float f5 = 0.5f;
                if (f4 == null || (e3 = f4.e()) == null) {
                    f = 0.5f;
                } else {
                    f = (float) e3.r;
                }
                if (Math.abs(h - f) > 0.05f) {
                    AudioManager audioManager = (AudioManager) this.I.getSystemService("audio");
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = audioManager.getStreamMinVolume(3);
                    } else {
                        i = 0;
                    }
                    float f6 = streamMaxVolume - i;
                    ie9 f7 = up.f();
                    if (f7 != null && (e2 = f7.e()) != null) {
                        f5 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f5 * f6));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            ie9 f8 = up.f();
            float f9 = 1.0f;
            if (f8 != null && (e = f8.e()) != null) {
                f9 = (float) e.d;
            }
            x(true, false, f9);
        }
        mh2 mh2Var = this.A0;
        if (mh2Var != null) {
            mh2Var.a(up.x());
        }
        this.c9 = false;
    }

    public final void u(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u(boolean):void");
    }

    public final RenderNode u0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.Y8 == null) {
            renderNode = null;
        } else {
            renderNode = this.Z8;
            if (renderNode == null) {
                yu1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = ts3.a(pm.M(40.0f), 6.0f);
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
        thb thbVar = this.a9;
        thbVar.a = 0L;
        thbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            thbVar.c(f);
        }
        thbVar.a(0L);
        if (thbVar.b) {
            j = -1;
        } else {
            j = thbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.b9.f(j);
        if (renderNode2 == null) {
            yu1.l();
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

    public final void u1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.fs6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u1(java.util.ArrayList, android.net.Uri, boolean, boolean, fs6, boolean, long):void");
    }

    public final void u2(boolean z, boolean z2) {
        v2(z, z2, yh8.e);
    }

    public final void v(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        ga8 ga8Var;
        final File file;
        final ga8 ga8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File M;
        File M2;
        boolean z8;
        final boolean z9;
        File file3;
        ga8 ga8Var3;
        boolean z10;
        tn tnVar;
        int i3 = this.R4;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.e5[i] != null) {
            if (i == 0 && i3 == 0 && (tnVar = this.n2) != null) {
                z2 = tnVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.V4 != null) {
                if (i2 >= 0 && i2 < this.a7.size()) {
                    ?? r4 = (z77) this.a7.get(i2);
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
                    if ((z77.s1(r4.k) instanceof ogc) && z77.s1(r4.k).webpage != null && z77.s1(r4.k).webpage.document == null) {
                        ga8Var3 = new ga8(this, m0(i2, null), (byte) 7);
                    } else {
                        ga8Var3 = new ga8(this, r4.k, (byte) 8);
                    }
                    if (z77.Z4(r4.k)) {
                        if ((oia.v0 && r4.B() && !nth.B(z77.E0(r4.k))) || r4.P2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ga8 ga8Var4 = ga8Var3;
                        z4 = z10;
                        ga8Var = r4;
                        file = null;
                        file4 = file3;
                        ga8Var2 = ga8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        ga8Var = r4;
                        file = null;
                        file4 = file3;
                        ga8Var2 = ga8Var3;
                        z4 = false;
                    }
                } else {
                    this.a1[i].d(-1, z, true);
                    return;
                }
            } else {
                if (this.a5 != null) {
                    if (i2 >= 0 && i2 < this.j7.size()) {
                        pmb pmbVar = (pmb) this.j7.get(i2);
                        if (!pmbVar.type.equals("video") && !z77.Y4(pmbVar.document)) {
                            if (pmbVar.document != null) {
                                file2 = new File(le4.B(3), this.e5[i]);
                            } else if (pmbVar.photo != null) {
                                file2 = new File(le4.B(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (pmbVar.document != null) {
                                le4.I(this.X);
                                file2 = le4.L(pmbVar.document);
                            } else if (pmbVar.content instanceof pcd) {
                                file2 = new File(le4.B(4), Utilities.a(pmbVar.content.url) + "." + sq5.x(pmbVar.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(le4.B(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            tq5 tq5Var = (tq5) this.d7.get(i2);
                            if (tq5Var != null) {
                                le4.I(this.X);
                                M = le4.M(tq5Var.f, n0(tq5Var), false, true);
                                le4.I(this.X);
                                M2 = le4.M(tq5Var.f, n0(tq5Var), true, true);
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
                            m2a m2aVar = (m2a) this.g7.get(i2);
                            le4.I(this.X);
                            M = le4.M(m2aVar, null, true, true);
                            le4.I(this.X);
                            M2 = le4.M(m2aVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(le4.B(3), this.e5[i]);
                        file = new File(le4.B(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        hi8 hi8Var = this.m7;
                        if (hi8Var != null) {
                            File b = hi8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && oia.v0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            ga8Var2 = null;
                            z3 = a2(i2);
                            file4 = b;
                            ga8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            ga8Var = null;
                            file = null;
                            ga8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    ga8Var2 = null;
                    file4 = M;
                    file = M2;
                    ga8Var = ga8Var2;
                }
                ga8Var2 = null;
                file4 = file2;
                ga8Var = ga8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = ga8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    z77 z77Var;
                    wu1 wu1Var;
                    TLRPC.Document I0;
                    Drawable[] drawableArr = PhotoViewer.m9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    ga8 ga8Var5 = ga8Var2;
                    File file8 = null;
                    if (file7 == null && ga8Var5 != null) {
                        file7 = ga8Var5.f();
                    } else if (ga8Var5 != null) {
                        file8 = ga8Var5.f();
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
                    if (!z13 && i4 != 0 && (z77Var = r7) != null && z14 && ls3.q(photoViewer.X).b(z77Var.k) != 0 && (((wu1Var = photoViewer.n4) == null || wu1Var.h == null) && !z77.h6(z77Var.k) && (I0 = z77Var.I0()) != null)) {
                        le4.I(photoViewer.X).a0(I0, z77Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.m9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.e5;
                            rg8[] rg8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!le4.I(photoViewer2.X).V(strArr[i5])) {
                                        rg8VarArr[i5].d(2, false, true);
                                    } else {
                                        rg8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    rg8VarArr[i5].d(0, z20, true);
                                }
                                Float s = sq5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                rg8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        rg8VarArr[i5].d(3, z20, true);
                                    } else {
                                        rg8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.z()) {
                                    if (!z18) {
                                        boolean V = le4.I(photoViewer2.X).V(strArr[i5]);
                                        t7 t7Var = photoViewer2.s0;
                                        if (!V) {
                                            t7Var.u(8);
                                        } else {
                                            t7Var.T(8);
                                        }
                                    } else {
                                        photoViewer2.s0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || rg8VarArr[0].h == 0))) {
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
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                if (ds6Var.b && (!ds6Var.d() || (!ds6Var.i() && this.g2 != 11))) {
                    this.a1[i].d(3, z, true);
                    return;
                }
            }
        }
        this.a1[i].d(-1, z, true);
    }

    public final int v0() {
        return this.w2.right;
    }

    public final void v1() {
        e6b e6bVar = this.r5;
        if (e6bVar != null && this.g2 == 11) {
            if (this.J7) {
                e6bVar.c();
            } else {
                e6bVar.m(this.E4.m(), this.E4.Y, h0(this.w4), f0(), new kf8(this, (byte) 0));
            }
        }
    }

    public final void v2(boolean r17, boolean r18, defpackage.yh8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2(boolean, boolean, yh8):void");
    }

    public final void w(int i) {
        ynf ynfVar;
        bof bofVar = this.J2;
        if (bofVar != null && bofVar.d != null && i != bofVar.l0) {
            bofVar.l0 = i;
            ArrayList arrayList = bofVar.S;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                ynfVar = (ynf) bofVar.S.get(i);
            } else {
                ynfVar = null;
            }
            bofVar.v0(false, ynfVar);
        }
        if (i == -1) {
            bof.n0(null, this.V4);
        } else {
            bof bofVar2 = this.J2;
            if (bofVar2 != null) {
                bof.n0(bofVar2.Z(i), this.V4);
            }
        }
        P2();
        this.t0.V(null, null);
        try {
            up.b(0);
            if (uh2.a0().c0()) {
                uh2.a0().m0(j0());
            }
            bof bofVar3 = this.J2;
            if (bofVar3 != null) {
                up.B(bofVar3.c0());
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void w1(String str, long j, boolean z, float f, float f2, int i, long j2) {
        boolean z2;
        int parseInt;
        if (this.L8 != null) {
            Utilities.e.a(this.L8);
            this.L8 = null;
        }
        sg8 sg8Var = this.g8;
        sg8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        sg8Var.T = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sg8Var.R = z2;
        sg8Var.K = str;
        sg8Var.L = j;
        sg8Var.d = f;
        sg8Var.e = f2;
        float f3 = sg8Var.s;
        if (f3 < f) {
            sg8Var.s = f;
        } else if (f3 > f2) {
            sg8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                sg8Var.S = open;
                sg8Var.T.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = sg8Var.T.extractMetadata(9);
            if (extractMetadata != null) {
                sg8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = sg8Var.T.extractMetadata(18);
            if (extractMetadata2 != null) {
                sg8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = sg8Var.T.extractMetadata(19);
            if (extractMetadata3 != null) {
                sg8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = sg8Var.T.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = sg8Var.b;
                sg8Var.b = sg8Var.c;
                sg8Var.c = i3;
            }
            if (sg8Var.R) {
                sg8Var.f = (float) ((j2 / 1000.0d) / sg8Var.a);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        sg8Var.invalidate();
        this.M8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.n8 = -1;
        this.p8 = 0;
        this.x8 = 25;
        this.I8 = new File(str).length();
        tq3 tq3Var = Utilities.e;
        wh8 wh8Var = new wh8(this, str, j, i);
        this.L8 = wh8Var;
        tq3Var.b(wh8Var);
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
                    edit.remove("speed" + z77.E0(this.V4.k) + "_" + this.V4.j1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + z77.E0(this.V4.k) + "_" + this.V4.j1(), this.x1).commit();
                }
            }
            bof bofVar = this.J2;
            if (bofVar != null) {
                bofVar.u0(this.x1);
            }
            uh8 uh8Var = this.j0;
            if (uh8Var != null) {
                uh8Var.setPlaybackSpeed(this.x1);
            }
        }
        T1(true, z);
        if (z2) {
            this.t0.V(null, null);
        }
    }

    public final int x0(int i) {
        wue wueVar = this.z2;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    public final void x1(boolean z) {
        this.p7 = null;
        pm.r(this.r7);
        dof dofVar = this.o7;
        if (dofVar != null) {
            dofVar.j(this.X, null, null);
        }
        C0();
        int i = 0;
        this.H2 = false;
        vj8 vj8Var = this.d9;
        if (vj8Var != null && vj8Var.c == 0) {
            this.d9 = null;
            vj8Var.h();
        }
        bof bofVar = this.J2;
        HashMap hashMap = o9;
        ug8 ug8Var = this.B2;
        if (bofVar != null) {
            n();
            pm.r(this.A2);
            pm.r(ug8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new ni8(S));
                z77 z77Var = this.V4;
                if (z77Var != null) {
                    z77Var.u3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            pm.r(ug8Var);
            if (this.f3 != null) {
                float l0 = ((float) l0()) / ((float) y0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new ni8(l0));
                z77 z77Var2 = this.V4;
                if (z77Var2 != null) {
                    z77Var2.u3 = Float.valueOf(l0);
                }
            }
        }
        jx3 jx3Var = this.Z3;
        if (jx3Var != null) {
            jx3Var.disable();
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
                qe4.g(e, true);
            }
        }
        kh8 kh8Var = this.C2;
        if (kh8Var != null) {
            try {
                this.i0.removeView(kh8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        l();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof xlf) {
                xlf xlfVar = (xlf) textureView;
                ci4 ci4Var = xlfVar.b;
                if (ci4Var != null) {
                    ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
                }
                xlfVar.a = null;
            }
            this.F2 = null;
        }
        this.f0.e();
        if (this.G2 != null) {
            this.G2 = null;
        }
        if (this.S3) {
            this.S3 = false;
            pm.r(this.k4);
        }
        if (!z && !this.P8 && !this.Q8) {
            Z1(false, true);
        }
        rg8 rg8Var = this.a1[0];
        while (true) {
            float[] fArr = rg8Var.n;
            if (i < fArr.length) {
                rg8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                rg8Var.a();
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
        float O = pm.O(24.0f);
        xp0 xp0Var = this.T0;
        Property property = View.ALPHA;
        float f9 = 1.0f;
        float f10 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(xp0Var, property, f));
        xp0 xp0Var2 = this.T0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(xp0Var2, property2, f2));
        e6b e6bVar = this.r5;
        if (e6bVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(e6bVar, property, f8));
        }
        if (this.r5 != null) {
            xg8 xg8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(xg8Var, property, f7));
        }
        wj3 wj3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(wj3Var, property, f3));
        wj3 wj3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(wj3Var2, property2, f4));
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
        if (!z && K0()) {
            y(true);
            lc1 lc1Var = this.Y1.f;
            if (lc1Var.e) {
                lc1Var.m(true);
            }
            lc1 lc1Var2 = this.Z1.f;
            if (lc1Var2.e) {
                lc1Var2.m(true);
            }
            this.Y1.f.l();
            this.Z1.f.l();
        }
    }

    public final void y(boolean z) {
        int i = this.R4;
        if (i >= 0 && i < this.j7.size() && K0()) {
            if (z) {
                c();
            }
            c0().p();
        }
    }

    public final long y0() {
        uh8 uh8Var = this.j0;
        if (uh8Var != null && uh8Var.y) {
            return uh8Var.getVideoDuration();
        }
        bof bofVar = this.J2;
        if (bofVar == null) {
            return 0L;
        }
        return bofVar.U();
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
                rg8 rg8Var = this.a1[0];
                if (rg8Var.h != 0 && rg8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                rg8Var.f(z3, 0.0f);
                this.a1[0].d(3, false, true);
                if (!z) {
                    u1(this.X4, this.Y4, false, false, (fs6) this.Z4.e, false, 0L);
                    this.J2.o0(this.g8.getLeftProgress() * this.w8);
                } else {
                    this.O8 = true;
                }
            } else {
                x1(false);
                if (this.M8 == null) {
                    fac facVar = new fac();
                    facVar.id = 0;
                    facVar.message = "";
                    facVar.media = new mfc();
                    facVar.action = new gac();
                    facVar.dialog_id = this.G5;
                    z77 z77Var = new z77(zhf.w0, facVar, false, false);
                    this.M8 = z77Var;
                    z77Var.k.attachPath = new File(le4.B(4), "video_preview.mp4").getAbsolutePath();
                    this.M8.r0 = new bmf();
                    bmf bmfVar = this.M8.r0;
                    bmfVar.g = this.p8;
                    bmfVar.h = this.q8;
                    this.M8.r0.i = this.r8;
                    bmf bmfVar2 = this.M8.r0;
                    bmfVar2.n = this.x8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        bmfVar2.o = uri.getPath();
                    } else {
                        bmfVar2.o = uri.getPath();
                    }
                }
                bmf bmfVar3 = this.M8.r0;
                long j = this.A8;
                bmfVar3.a = j;
                long j2 = this.B8;
                bmfVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.w8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    bmfVar3.b = j + 5000000;
                }
                bmfVar3.m = this.u8;
                this.M8.r0.k = this.s8;
                this.M8.r0.l = this.t8;
                this.M8.r0.Y = true;
                this.M8.r0.w = this.w8 * 1000.0f;
                if (!MediaController.x().e0(this.M8, true, true, true)) {
                    this.N8 = true;
                }
                this.Q8 = true;
                rg8 rg8Var2 = this.a1[0];
                if (rg8Var2.h != 0 && rg8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                rg8Var2.f(z2, 0.0f);
                this.a1[0].d(0, false, true);
            }
        } else {
            this.N8 = false;
            this.a1[0].d(3, false, true);
            if (i == 2) {
                u1(this.X4, this.Y4, false, false, (fs6) this.Z4.e, false, 0L);
                this.J2.o0(this.g8.getLeftProgress() * this.w8);
            }
        }
        this.i0.invalidate();
    }

    public final void y2(boolean z, boolean z2) {
        float f;
        ef8 ef8Var = this.y;
        pm.r(ef8Var);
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
                pm.i3(ef8Var, 500L);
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
        bj1 bj1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        bj1Var.setAlpha(f);
        bj1 bj1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        bj1Var2.setVisibility(i);
    }

    public final void z() {
        oh8 oh8Var = this.P1;
        Activity activity = this.H;
        ef8 ef8Var = new ef8(this, (byte) 0);
        if (oh8Var.q1) {
            oh8Var.s0(false);
        } else if (oh8Var.P1) {
            oh8Var.c0(true);
        } else if (oh8Var.x0 && oh8Var.w0 != null) {
            oh8Var.n0(null, true);
        } else if (oh8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oh8Var.v1, activity);
            String M0 = rf6.M0(2131746810, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = M0;
            bfVar.V = rf6.M0(2131751328, null);
            alertDialog$Builder.j(rf6.M0(2131747112, null), new dz4(ef8Var, (byte) 21));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            c2(alertDialog$Builder);
        } else {
            ef8Var.run();
        }
    }

    public final int z0() {
        int measuredHeight;
        int f0 = f0();
        gi8 gi8Var = this.i0;
        if (gi8Var != null && (measuredHeight = gi8Var.getMeasuredHeight()) > 0) {
            return Math.min(f0, measuredHeight);
        }
        return f0;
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
        bj1 bj1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(bj1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new lh8(this, z, (byte) 1));
        this.x.start();
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
