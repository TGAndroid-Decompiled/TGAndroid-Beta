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
public class PhotoViewer implements r18, k35, j35, df4 {
    public static Drawable[] i9;
    public static final Paint j9 = new Paint(2);
    public static final HashMap k9 = new HashMap();
    public static DecelerateInterpolator l9;
    public static Paint m9;
    public static final Property n9;
    public static volatile PhotoViewer o9;
    public static volatile PhotoViewer p9;
    public rk2 A0;
    public final boolean[] A1;
    public final rq8 A2;
    public ImageView A3;
    public vc8 A4;
    public ds8 A5;
    public float A6;
    public CharSequence A7;
    public long A8;
    public LinearLayout B0;
    public final float[] B1;
    public final xq8 B2;
    public final ImageView[] B3;
    public vc8 B4;
    public long B5;
    public float B6;
    public boolean B7;
    public long B8;
    public final ArrayList C0;
    public int C1;
    public nr8 C2;
    public boolean C3;
    public vc8 C4;
    public boolean C5;
    public float C6;
    public ValueAnimator C7;
    public long C8;
    public l8 D0;
    public iyc D1;
    public View D2;
    public final int[] D3;
    public ImageReceiver D4;
    public boolean D5;
    public float D6;
    public TLRPC.Document D7;
    public long D8;
    public s6 E0;
    public vfa E1;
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
    public tn8 G1;
    public SurfaceView G2;
    public Bitmap G3;
    public ak0 G4;
    public long G5;
    public float G6;
    public boolean G7;
    public float G8;
    public Activity H;
    public t7 H0;
    public final s73 H1;
    public boolean H2;
    public ImageView H3;
    public ak0 H4;
    public vk9 H5;
    public float H6;
    public defpackage.c H7;
    public as8 H8;
    public ContextThemeWrapper I;
    public t7 I0;
    public s73 I1;
    public ks8 I2;
    public boolean I3;
    public ak0 I4;
    public String I5;
    public float I6;
    public final float[] I7;
    public ug7 I8;
    public o30 J;
    public c8 J0;
    public s73 J1;
    public b0d J2;
    public byte J3;
    public boolean J4;
    public boolean J5;
    public float J6;
    public final float[] J7;
    public boolean J8;
    public ImageView K;
    public g30 K0;
    public h07 K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public long K5;
    public boolean K6;
    public ObjectAnimator K7;
    public boolean K8;
    public Drawable L;
    public y6c L0;
    public h07 L1;
    public Runnable L2;
    public boolean L3;
    public boolean L4;
    public int L5;
    public boolean L6;
    public byte L7;
    public boolean L8;
    public tm0 M;
    public y6c M0;
    public ko8 M1;
    public boolean M2;
    public boolean M3;
    public boolean M4;
    public int M5;
    public boolean M6;
    public zpa M7;
    public boolean M8;
    public boolean N;
    public qk2 N0;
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
    public k96 O1;
    public float O2;
    public boolean O3;
    public final Matrix O4;
    public boolean O5;
    public byte O6;
    public float O7;
    public final hn O8;
    public AnimatorSet P;
    public final BackgroundDrawable P0;
    public sr8 P1;
    public float P2;
    public boolean P3;
    public final Paint P4;
    public boolean P5;
    public byte P6;
    public final hp8 P7;
    public hn[] P8;
    public os8 Q;
    public final Paint Q0;
    public boolean Q1;
    public float Q2;
    public float Q3;
    public Bitmap Q4;
    public boolean Q5;
    public boolean Q6;
    private Path Q7;
    public RectF Q8;
    public ns8 R;
    public CheckBox R0;
    public rr8 R1;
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
    public iq0 T0;
    public ee T1;
    public boolean T2;
    public boolean T3;
    public boolean T4;
    public boolean T5;
    public boolean T6;
    public LinearGradient T7;
    public float[] T8;
    public tq8 U;
    public FrameLayout U0;
    public hs8 U1;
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
    public b0d V2;
    public long V3;
    public ug7 V4;
    public boolean V5;
    public byte V6;
    public Matrix V7;
    public RenderNode V8;
    public Paint W;
    public ln3 W0;
    public TextView W1;
    public SurfaceTexture W2;
    public View W3;
    public VideoAds W4;
    public boolean W5;
    public VelocityTracker W6;
    public Matrix W7;
    public final xwb W8;
    public int X;
    public tj5 X0;
    public tr8 X1;
    public boolean X2;
    public oq8 X3;
    public ArrayList X4;
    public boolean X5;
    public Scroller X6;
    public final int[] X7;
    public final cu6 X8;
    public int Y;
    public ud2 Y0;
    public yq8 Y1;
    public boolean Y2;
    public int Y3;
    public Uri Y4;
    public float Y5;
    public final ArrayList Y6;
    public rs8 Y7;
    public boolean Y8;
    public int Z;
    public TextView Z0;
    public zq8 Z1;
    public boolean Z2;
    public z04 Z3;
    public final is8 Z4;
    public float Z5;
    public final SparseArray[] Z6;
    public ud2 Z7;
    public zt8 Z8;
    public final fo0 a = new fo0(0, this, i83.h, 380, false);
    public float a0;
    public final uq8[] a1;
    public float a2;
    public boolean a3;
    public int a4;
    public TLRPC.BotInlineResult a5;
    public float a6;
    public final ArrayList a7;
    public RadialProgressView a8;
    public float a9;
    public final boolean b;
    public fq8 b0;
    public jk1 b1;
    public la6 b2;
    public boolean b3;
    public byte b4;
    public qy5 b5;
    public float b6;
    public final SparseArray[] b7;
    public FrameLayout b8;
    public boolean b9;
    public int c;
    public jn0 c0;
    public ImageView c1;
    public FrameLayout c2;
    public boolean c3;
    public boolean c4;
    public qy5 c5;
    public float c6;
    public final ArrayList c7;
    public vq8 c8;
    public boolean c9;
    public ps8 d;
    public oo9 d0;
    public ImageView d1;
    public FrameLayout d2;
    public float d3;
    public final se2 d4;
    public dfa d5;
    public float d6;
    public final ArrayList d7;
    public TextView d8;
    public final RectF d9;
    public boolean e;
    public oo9 e0;
    public ImageView e1;
    public d42 e2;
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
    public ae6 f2;
    public String f3;
    public final ir8 f4;
    public qs8 f5;
    public float f6;
    public final ArrayList f7;
    public long f8;
    public boolean f9;
    public xn0 g0;
    public ImageView g1;
    public int g2;
    public long g3;
    public final m30 g4;
    public String g5;
    public float g6;
    public final ArrayList g7;
    public long g8;
    public final hp8 g9;
    public int h;
    public WindowManager.LayoutParams h0;
    public iw7 h1;
    public boolean h2;
    public float h3;
    public String h4;
    public long h5;
    public float h6;
    public final ArrayList h7;
    public long h8;
    public final qq8 h9;
    public ls8 i0;
    public e7 i1;
    public boolean i2;
    public boolean i3;
    public boolean i4;
    public String i5;
    public float i6;
    public final ArrayList i7;
    public volatile int i8;
    public yr8 j0;
    public sl6 j1;
    public boolean j2;
    public long j3;
    public boolean j4;
    public boolean j5;
    public float j6;
    public AbstractList j7;
    public volatile int j8;
    public z k0;
    public wq8 k1;
    public boolean k2;
    public boolean k3;
    public final xq8 k4;
    public TL_iv.PageBlock k5;
    public float k6;
    public qy5 k7;
    public int k8;
    public ClippingImageView l0;
    public ArrayList l1;
    public boolean l2;
    public vs8 l3;
    public final xq8 l4;
    public sy5 l5;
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
    public ms8 m7;
    public volatile int m8;
    public boolean n;
    public View n0;
    public vxc n1;
    public gn n2;
    public ValueAnimator n3;
    public zw1 n4;
    public boolean n5;
    public float n6;
    public final Rect n7;
    public volatile int n8;
    public int o0;
    public pr5 o1;
    public boolean o2;
    public boolean o3;
    public org.telegram.ui.ActionBar.e o4;
    public boolean o5;
    public float o6;
    public d0d o7;
    public volatile int o8;
    public TextView p0;
    public ap5 p1;
    public boolean p2;
    public final int[] p3;
    public byte p4;
    public boolean p5;
    public long p6;
    public Uri p7;
    public volatile int p8;
    public TextView q0;
    public egc q1;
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
    public t3b r3;
    public Runnable r4;
    public dlb r5;
    public AnimatorSet r6;
    public final hp8 r7;
    public volatile int r8;
    public boolean s;
    public t7 s0;
    public us8 s1;
    public dz5 s2;
    public ImageView s3;
    public qs8 s4;
    public ws8 s5;
    public AnimatorSet s6;
    public c8 s7;
    public float s8;
    public t7 t0;
    public w92 t1;
    public boolean t2;
    public k0d t3;
    public qs8 t4;
    public ArrayList t5;
    public l35 t6;
    public sk6 t7;
    public int t8;
    public c8 u0;
    public ImageReceiver u1;
    public no7 u2;
    public wb u3;
    public boolean u4;
    public ar8 u5;
    public boolean u6;
    public final ro u7;
    public volatile boolean u8;
    public x7 v0;
    public boolean v1;
    public boolean v2;
    public jr8 v3;
    public boolean v4;
    public ds8 v5;
    public final DecelerateInterpolator v6;
    public ae6 v7;
    public volatile boolean v8;
    public int w;
    public c8 w0;
    public final hp8 w1;
    public final Rect w2;
    public AnimatorSet w3;
    public byte w4;
    public LinearLayout w5;
    public float w6;
    public w41 w7;
    public long w8;
    public AnimatorSet x;
    public c8 x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public final hp8 x4;
    public ds8 x5;
    public float x6;
    public int x7;
    public long x8;
    public final hp8 y;
    public l8 y0;
    public long y1;
    public boolean y2;
    public int y3;
    public byte y4;
    public ds8 y5;
    public float y6;
    public final y93 y7;
    public float y8;
    public c8 z0;
    public final GradientDrawable[] z1;
    public f6c z2;
    public au8 z3;
    public String z4;
    public ds8 z5;
    public float z6;
    public boolean z7;
    public float z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public ik8 d;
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
            ae6 ae6Var = photoViewer.v7;
            if (ae6Var != null) {
                ae6Var.b(!this.e);
            }
            ae6 ae6Var2 = photoViewer.f2;
            if (ae6Var2 != null) {
                ae6Var2.b(!this.e);
            }
            d42 d42Var = photoViewer.e2;
            if (d42Var != null) {
                boolean z2 = this.e;
                d42Var.K1.u();
                if (d42Var.w4 != z2) {
                    d42Var.w4 = z2;
                    r32 r32Var = d42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                    if (r32Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.K1) {
                        if (z2 && !d42Var.x4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.M && !chatAttachAlertPhotoLayout.j1) {
                            if (z) {
                                l82 l82Var = chatAttachAlertPhotoLayout.h0;
                                if (l82Var != null) {
                                    chatAttachAlertPhotoLayout.D0 = Boolean.valueOf(l82Var.isFrontface());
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
            ik8 ik8Var;
            qs8 qs8Var;
            Drawable[] drawableArr = PhotoViewer.i9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.p4 != 0 && !cm.R1() && (qs8Var = photoViewer.f5) != null && qs8Var.m != null) {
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
                    rectF.inset(cm.M(1.0f), cm.M(1.0f));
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
            if (getAlpha() != 0 && (ik8Var = this.d) != null) {
                cm.f3(ik8Var);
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
                    cm.g3(new Runnable() {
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
            textPaint.setTextSize(cm.M(15.0f));
            textPaint.setTypeface(cm.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(cm.M(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int M = cm.M(100.0f);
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
                so soVar = uo.b;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofInt(paint, soVar, 0), ObjectAnimator.ofInt(textPaint, soVar, 0));
                animatorSet.setInterpolator(new DecelerateInterpolator());
            } else {
                int i2 = this.h;
                if (i2 == 0) {
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f);
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, property2, 0.0f, 1.0f);
                    so soVar2 = uo.b;
                    animatorSet.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofInt(paint, soVar2, 0, 255), ObjectAnimator.ofInt(textPaint, soVar2, 0, 255));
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
            float M = cm.M(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(cm.M(1.0f), measuredHeight - cm.M(14.0f), getMeasuredWidth() - cm.M(1.0f), M);
            canvas.drawRoundRect(rectF, cm.M(15.0f), cm.M(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * cm.M(5.0f)) + cm.O(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int e = (int) le9.e(1.0f, this.n, cm.M(5.0f), (int) rectF.centerY());
                canvas.drawLine(cm.M(5.0f) + centerX, e - cm.M(5.0f), centerX - cm.M(5.0f), cm.M(5.0f) + e, paint);
                canvas.drawLine(centerX - cm.M(5.0f), e - cm.M(5.0f), cm.M(5.0f) + centerX, cm.M(5.0f) + e, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(on6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(20.0f) + this.d, cm.M(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), 1073741824));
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
            n9 = new eq8();
        } else {
            n9 = new uz1(Float.class, "progress", (byte) 2);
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
        this.y = new hp8(this, (byte) 20);
        this.N = true;
        this.S = true;
        this.T = false;
        this.d0 = new oo9(0, false);
        this.C0 = new ArrayList();
        this.O0 = new HashMap(3);
        this.P0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.Q0 = paint;
        this.a1 = new uq8[3];
        this.w1 = new hp8(this, (byte) 21);
        this.z1 = new GradientDrawable[2];
        this.A1 = new boolean[2];
        this.B1 = new float[2];
        this.H1 = new Object();
        this.I1 = new Object();
        this.J1 = new Object();
        this.a2 = -8.0f;
        this.w2 = new Rect();
        this.A2 = new rq8(this);
        this.B2 = new xq8(this, (byte) 0);
        this.o3 = true;
        this.p3 = new int[2];
        this.q3 = new int[2];
        this.B3 = new ImageView[3];
        this.D3 = new int[2];
        this.N3 = true;
        this.Y3 = -1;
        this.a4 = -10;
        this.d4 = new se2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.e4 = videoFramesRewinder;
        this.f4 = new ir8(this, videoFramesRewinder);
        this.g4 = new m30(this);
        this.k4 = new xq8(this, (byte) 1);
        this.l4 = new xq8(this, (byte) 2);
        this.m4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.x4 = new hp8(this, (byte) 22);
        this.D4 = new ImageReceiver(null);
        this.E4 = new im(this, (byte) 6);
        this.F4 = new ImageReceiver(null);
        this.G4 = new ak0(1, new hp8(this, (byte) 23));
        this.H4 = new ak0(1, new hp8(this, (byte) 23));
        this.I4 = new ak0(1, new hp8(this, (byte) 23));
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
        this.r7 = new hp8(this, (byte) 24);
        this.u7 = new ro(new int[]{v18.r, v18.s, v18.Y, v18.X, v18.h3});
        this.y7 = new y93();
        this.I7 = new float[]{1.0f};
        this.J7 = new float[]{1.0f};
        this.P7 = new hp8(this, (byte) 25);
        this.X7 = new int[2];
        this.f8 = -1L;
        this.g8 = -1L;
        this.h8 = -1L;
        this.j8 = -1;
        this.O8 = new hn(new hp8(this, (byte) 23), 180L, i83.g);
        this.W8 = new Object();
        this.X8 = new cu6();
        this.d9 = new RectF();
        this.g9 = new hp8(this, (byte) 26);
        this.h9 = new qq8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.E4.R(3);
    }

    public static boolean C0() {
        if (o9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap D(Bitmap bitmap, h07 h07Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = h07Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (h07Var.e * f), (int) (h07Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && h07Var.l) {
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
            matrix.postRotate(h07Var.d + i8);
            matrix.postTranslate(h07Var.a * f, h07Var.b * f2);
            float f3 = h07Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            pj4.g(th, true);
            return null;
        }
    }

    public static boolean N0(ug7 ug7Var) {
        if (o9 != null && !o9.E3 && o9.e && ug7Var != null && o9.V4 != null && o9.V4.f1() == ug7Var.f1() && ug7.B0(o9.V4.k) == ug7.B0(ug7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean O0(ug7 ug7Var) {
        if (p9 != null && ug7Var != null && p9.V4 != null && p9.V4.f1() == ug7Var.f1() && ug7.B0(p9.V4.k) == ug7.B0(ug7Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(ug7 ug7Var) {
        boolean z;
        if (o9 != null && !o9.E3 && o9.e && !o9.u4 && ug7Var != null) {
            ug7 ug7Var2 = o9.V4;
            if (ug7Var2 == null && o9.d != null) {
                ug7Var2 = o9.d.V();
            }
            if (ug7Var2 != null && ug7Var2.f1() == ug7Var.f1() && ug7.B0(ug7Var2.k) == ug7.B0(ug7Var.k)) {
                z = true;
                if (z && p9 != null) {
                    if (p9.e && !p9.u4 && ug7Var != null && p9.V4 != null && p9.V4.f1() == ug7Var.f1() && ug7.B0(p9.V4.k) == ug7.B0(ug7Var.k)) {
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
        if (o9 != null && o9.e && !o9.u4 && str != null && str.equals(o9.g5)) {
            return true;
        }
        return false;
    }

    public static boolean R0(TLRPC.BotInlineResult botInlineResult) {
        if (o9 != null && o9.e && !o9.u4 && botInlineResult != null && o9.a5 != null && botInlineResult.id == o9.a5.id) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.FileLocation fileLocation) {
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

    public static int T(i07 i07Var) {
        if (i07Var.d()) {
            return cm.a1(false);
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
        if (Build.VERSION.SDK_INT >= 31 && hwa.o() >= 2 && !cm.n0) {
            return true;
        }
        return false;
    }

    public static boolean a2(ug7 ug7Var) {
        if (ug7Var != null && ug7.Q4(ug7Var.k)) {
            if (ug7Var.z0 || ug7Var.y0 || ug7Var.I2(true) || (ug7Var.B() && hwa.w0)) {
                boolean z = hwa.a;
                if (fk6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String n0(qy5 qy5Var) {
        if (qy5Var != null && qy5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer q0() {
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

    public static CharSequence s1(ug7 ug7Var) {
        if (ug7Var.k == null) {
            return "";
        }
        Spannable H5 = ug7.H5(m14.m(new SpannableStringBuilder(ug7Var.k.translatedText.text), j6c.i2.getFontMetricsInt(), false, null, 0), ug7Var.k.translatedText.entities, j6c.i2.getFontMetricsInt(), false);
        if (ug7.M(H5)) {
            try {
                cm.c(H5, 5, false, true);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        ug7.h(ug7Var.T3(), H5, true, 0, 0, true);
        ug7.b(H5, ug7Var.k.translatedText.entities, ug7Var.T3(), true, true, true, 0);
        if (ug7.Q4(ug7Var.k)) {
            ug7.h(ug7Var.T3(), H5, true, 3, (int) ug7Var.M0(), false);
        } else if (ug7Var.N3() || ug7.W4(ug7Var.k)) {
            ug7.h(ug7Var.T3(), H5, true, 4, (int) ug7Var.M0(), false);
        }
        return H5;
    }

    public static String w0() {
        File A = kj4.A(4);
        return new File(A, hwa.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A(boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.A(boolean, boolean):void");
    }

    public final int A0() {
        int measuredHeight;
        int f0 = f0();
        ls8 ls8Var = this.i0;
        if (ls8Var != null && (measuredHeight = ls8Var.getMeasuredHeight()) > 0) {
            return Math.min(f0, measuredHeight);
        }
        return f0;
    }

    public final void A1() {
        if (!J0()) {
            ug7 ug7Var = this.V4;
            if (ug7Var == null || !ug7Var.v4()) {
                xq8 xq8Var = this.B2;
                cm.r(xq8Var);
                cm.g3(xq8Var, 3000L);
            }
        }
    }

    public final void A2(boolean z, boolean z2) {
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
                us8 us8Var = this.s1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(us8Var, property, f3));
                us8 us8Var2 = this.s1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -cm.M(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(us8Var2, property2, f4));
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
                    this.F1.addListener(new gr8(this, (byte) 4));
                }
                this.F1.setDuration(200L);
                this.F1.start();
                return;
            }
            us8 us8Var3 = this.s1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            us8Var3.setAlpha(f);
            us8 us8Var4 = this.s1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -cm.M(10.0f);
            }
            us8Var4.setTranslationY(f2);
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

    public final void B() {
        boolean z = this.H2;
        zt8 zt8Var = this.Z8;
        if (z) {
            zt8Var.a(new ao0((byte) 20));
            cm.f3(new hp8(this, (byte) 14));
            return;
        }
        zt8Var.a(new np8(this, (byte) 3));
    }

    public final boolean B0() {
        if (a0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void B1(long j) {
        bi9 x;
        is8 is8Var = this.Z4;
        ArrayList arrayList = is8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zxc zxcVar = (zxc) is8Var.e.get(i);
                if (zxcVar.a == 0 && (zxcVar.b & 1) != 0) {
                    View view = zxcVar.I;
                    if ((view instanceof xf0) && (x = ((xf0) view).getImageReceiver().x()) != null) {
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

    public final void B2() {
        boolean z;
        b0d b0dVar;
        b0d b0dVar2;
        if (this.J2 == null) {
            yr8 yr8Var = this.j0;
            if (yr8Var != null && yr8Var.y) {
                z = yr8Var.K;
            } else {
                return;
            }
        } else {
            z = this.S3;
        }
        m();
        cm.r(this.B2);
        if (z) {
            p1();
        } else {
            if (this.v1) {
                if (Math.abs(this.c8.getProgress() - this.c8.getRightProgress()) < 0.01f || ((b0dVar2 = this.J2) != null && b0dVar2.S() == this.J2.U())) {
                    D1(this.c8.getLeftProgress());
                }
            } else {
                if (Math.abs(this.t3.c() - this.c8.getRightProgress()) < 0.01f || ((b0dVar = this.J2) != null && b0dVar.S() == this.J2.U())) {
                    D1(0.0f);
                }
                A1();
            }
            r1();
        }
        this.i0.invalidate();
    }

    public final void C() {
        if (this.G1 != null) {
            return;
        }
        tn8 tn8Var = new tn8(this.I, this.z2);
        this.G1 = tn8Var;
        tn8Var.setVisibility(8);
        this.G1.a();
        this.i0.addView(this.G1, this.i0.indexOfChild(this.b8) - 1, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.G1.setDelegate(new dq8(this));
    }

    public final void C1(long j) {
        yr8 yr8Var = this.j0;
        if (yr8Var != null && yr8Var.y) {
            yr8Var.i(j);
        } else {
            b0d b0dVar = this.J2;
            if (b0dVar != null) {
                b0dVar.o0(j);
            }
        }
        Q2();
    }

    public final void C2() {
        View view = this.W3;
        if (view != null) {
            uq8 uq8Var = this.a1[0];
            int i = uq8Var.h;
            if (uq8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(on6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(on6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(on6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(on6.M0(2131754926, "AccActionPause"));
                }
                this.W3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    public final void D0() {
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

    public final void D1(float f) {
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            b0dVar.o0(f * ((float) b0dVar.U()));
            return;
        }
        yr8 yr8Var = this.j0;
        if (yr8Var != null) {
            yr8Var.i(f * yr8Var.getVideoDuration());
        }
    }

    public final void D2() {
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
                f = Math.max(f, cm.M(48.0f));
            }
            CounterView counterView = this.S0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, cm.M(100.0f));
            }
            os8 os8Var = this.Q;
            ValueAnimator valueAnimator = os8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                os8Var.n = null;
            }
            os8Var.r = f;
            os8Var.c[0].setRightPadding((int) f);
            os8Var.d.setRightPadding(f);
        }
    }

    public final void E() {
        h07 h07Var;
        int width;
        int width2;
        if (this.R1 != null) {
            return;
        }
        if (this.g2 == 1) {
            h07Var = new h07();
            h07Var.k = this.H1.i;
        } else {
            h07Var = this.Z4.c;
        }
        h07 h07Var2 = h07Var;
        int p = this.E4.p();
        int n = this.E4.n();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(p, n, config);
        dlb dlbVar = this.r5;
        if (dlbVar != null && dlbVar.getSourceBitmap() != null) {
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
            RectF rectF = cm.P;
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
            RectF rectF2 = cm.P;
            rectF2.set(((-m.getWidth()) / 2.0f) * f2, ((-m.getHeight()) / 2.0f) * f2, (m.getWidth() / 2.0f) * f2, (m.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(m, (Rect) null, rectF2, new Paint(3));
        }
        rr8 rr8Var = new rr8(this, this.H, this.X, createBitmap2, createBitmap, this.E4.Y, h07Var2);
        this.R1 = rr8Var;
        rr8Var.s.setOnClickListener(new ip8(this, (byte) 5));
        this.R1.w.setOnClickListener(new ip8(this, (byte) 6));
        this.R1.setEraser(this.Q1);
        int indexOfChild = this.i0.indexOfChild(this.w5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.i0.getChildCount();
        }
        this.i0.addView(this.R1, indexOfChild, zdf.c(-1.0f, -1));
        this.S1 = false;
    }

    public final void E0() {
        boolean[] zArr = this.A1;
        zArr[1] = false;
        zArr[0] = false;
        this.i0.invalidate();
    }

    public final int E1() {
        int i;
        if (this.E8 > 1048576000) {
            return this.j8 - 1;
        }
        SharedPreferences e1 = ep7.e1();
        int i2 = this.j8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = e1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        bw3 q = bw3.q(this.X);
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
        if (this.z7) {
            charSequence = this.A7;
        } else if (obj instanceof p07) {
            charSequence = ((p07) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof t07)) {
            charSequence = ((t07) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            c0().setText("");
        } else {
            c0().setText(cn.cloneSpans(charSequence, 3));
        }
        lz3 editText = c0().f.getEditText();
        zw1 zw1Var = this.n4;
        if (zw1Var != null && ((encryptedChat = zw1Var.h) == null || cm.Y0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void F() {
        int p;
        int n;
        h07 h07Var;
        Bitmap m;
        if (this.P1 == null) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                xxc xxcVar = (xxc) textureView;
                p = xxcVar.getVideoWidth();
                n = xxcVar.getVideoHeight();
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
            is8 is8Var = this.Z4;
            boolean z = true;
            if (i == 1) {
                h07Var = new h07();
                h07Var.k = this.H1.i;
            } else {
                h07Var = is8Var.c;
            }
            h07 h07Var2 = h07Var;
            k96 k96Var = new k96(this.k0, false, new np8(this, (byte) 2));
            k96Var.f = true;
            k96Var.g = true;
            this.O1 = k96Var;
            if (this.w4 == 3) {
                z = false;
            }
            k96Var.b(z);
            Activity activity = this.H;
            int i2 = this.X;
            if (this.v1) {
                m = null;
            } else {
                m = this.E4.m();
            }
            sr8 sr8Var = new sr8(this, activity, activity, i2, bitmap2, m, this.E4.Y, is8Var.e, h07Var2, new hp8(this, (byte) 11), this.z2);
            this.P1 = sr8Var;
            hn0 c = this.c0.c(sr8Var.G0, null, false);
            c.q(pfe.i(this.z2));
            sr8Var.setBlurredBackgroundDrawableForTools(c);
            this.i0.addView(this.P1.getView(), zdf.c(-1.0f, -1));
            this.P1.setOnDoneButtonClickedListener(new hp8(this, (byte) 12));
            this.P1.getCancelView().setOnClickListener(new ip8(this, (byte) 9));
            this.P1.p0(cm.M(126.0f));
            this.P1.setOffsetTranslationX(-cm.M(12.0f));
        }
    }

    public final void F0() {
        tn8 tn8Var = this.G1;
        if (tn8Var != null) {
            tn8Var.b(null, 0, false, false, null, null, null);
            if (this.g2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.G1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.G1.setVisibility(0);
            this.G1.setAlpha(1.0f);
            z73 z73Var = this.G1.b;
            z73Var.q();
            CropAreaView cropAreaView2 = z73Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.x2 = true;
        }
    }

    public final void F1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        byc bycVar;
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
        h07 h07Var;
        h07 h07Var2;
        TLRPC.Chat chat;
        int i3;
        zw1 zw1Var;
        dz5 dz5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!K0() && this.d != null && !this.y2) {
            if (this.g2 == 1) {
                if (!z4 && (dz5Var = this.s2) != null) {
                    TLObject tLObject = dz5Var.a;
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
                    int M = cm.M(8.0f);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.W0 = M;
                    Context context = this.i0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    ld0 ld0Var = new ld0((f6c) null);
                    view.e = new Path();
                    ld0Var.q(ztc.h(ztc.w0).f());
                    imageReceiver.T(ztc.h(ztc.w0).f(), ld0Var, null);
                    imageReceiver2.T(ztc.h(ztc.w0).f(), ld0Var, null);
                    Drawable drawable = context.getDrawable(2131232070);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.s2.a;
                    ls8 ls8Var = this.i0;
                    tn8 tn8Var = this.G1;
                    ld0Var.k(tLObject2);
                    imageReceiver.T(tLObject2, ld0Var, null);
                    view.c = ls8Var;
                    view.d = tn8Var;
                    eeVar.Z = view;
                    if (this.s2.c == 1) {
                        if (ztc.h(this.X).n == j) {
                            eeVar.X = cm.V2(on6.M0(2131745097, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            eeVar.X = cm.V2(on6.a0(null, null, 2131745098, str2, str2));
                        }
                        if (this.K4) {
                            M0 = on6.M0(2131745095, "SetVideo");
                        } else {
                            M0 = on6.M0(2131745117, "SetPhoto");
                        }
                    } else {
                        if (this.K4) {
                            eeVar.X = cm.V2(on6.a0(null, null, 2131743916, str2));
                        } else {
                            eeVar.X = cm.V2(on6.a0(null, null, 2131743927, str2));
                        }
                        M0 = on6.M0(2131743925, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), new ce8((byte) 10));
                    alertDialog$Builder.j(str4, new wd() {
                        @Override
                        public final void p(ee eeVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.i9;
                            PhotoViewer.this.F1(z, i, i2, z2, z3, true);
                        }
                    });
                    eeVar.M = j6c.Yg;
                    eeVar.U0 = true;
                    eeVar.k(lq2.o(-15461356, 204));
                    eeVar.show();
                    eeVar.p(j6c.v0(null, j6c.Wg, false));
                    eeVar.setOnDismissListener(new bl3(this, (byte) 1));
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
                            pj4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (zw1Var = this.n4) != null) {
                TLRPC.Chat chat2 = zw1Var.e;
                if (zw1Var.j() != null || ((dg2.T(chat2) && chat2.megagroup) || !dg2.T(chat2))) {
                    ep7.s1(this.X).c4.edit().putBoolean("silent_" + this.n4.a(), !z).commit();
                }
            }
            byc k0 = k0();
            if (!this.j7.isEmpty() && (i3 = this.R4) >= 0 && i3 < this.j7.size()) {
                Object obj = this.j7.get(this.R4);
                if (obj instanceof i07) {
                    ((i07) obj).s = k0;
                }
            }
            zw1 zw1Var2 = this.n4;
            if (zw1Var2 != null && (chat = zw1Var2.e) != null && this.g2 != 11) {
                if (!this.v1 && k0 == null) {
                    if (!dg2.p(chat)) {
                        cyb.v(null, 2131749244, new d51(this.i0, this.z2), null);
                        return;
                    }
                } else if (!dg2.u(chat)) {
                    cyb.v(null, 2131749240, new d51(this.i0, this.z2), null);
                    return;
                }
            }
            this.y2 = true;
            if (k0 != null) {
                long j3 = ((float) k0.q) * 0.9f;
                if ((j3 > 2097152000 && !ztc.h(this.X).p()) || j3 > 4194304000L) {
                    if (this.e2 != null) {
                        d42 d42Var = this.e2;
                        new ig6(6, ztc.w0, null, d42Var.b.getContext(), d42Var.n1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.g2 == 11) {
                    Object obj2 = this.j7.get(this.R4);
                    if (obj2 instanceof p07) {
                        p07 p07Var = (p07) obj2;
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
                        float M2 = h0 - cm.M(20.0f);
                        dlb dlbVar = this.r5;
                        if (dlbVar != null && dlbVar.m0 && dlbVar.getSourceBitmap() != null) {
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
                            this.A4.e = !B0();
                            this.A4.draw(canvas);
                            this.A4.e = true;
                            canvas.restore();
                        }
                        if (B0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f9 = M2 / 2.0f;
                            matrix.preTranslate(f9, f9);
                            if (this.r6 != null) {
                                f6 = cm.U1(0.0f, this.i6, this.n6);
                                f = 2.0f;
                                f2 = cm.U1(this.c6, this.g6, this.n6);
                                c = 5;
                                f3 = cm.U1(this.d6, this.h6, this.n6);
                                f4 = cm.U1(this.a6, this.f6, this.n6);
                                f5 = cm.U1(this.Z5, this.e6, this.n6);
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
                            s73 s73Var = this.H1;
                            int i4 = s73Var.i;
                            if (i4 == 90 || i4 == 270) {
                                n = p;
                                p = n;
                            }
                            float f12 = s73Var.j;
                            float f13 = s73Var.k;
                            float f14 = p;
                            float f15 = n;
                            float f16 = f10 / ((int) ((((1.0f - f12) * 0.0f) + f12) * f14));
                            float f17 = (int) ((((1.0f - f13) * 0.0f) + f13) * f15);
                            if (f16 * f17 > f11) {
                                f16 = f11 / f17;
                            }
                            int i5 = this.g2;
                            is8 is8Var = this.Z4;
                            if (i5 == 1 || s73Var.a) {
                                TextureView textureView2 = this.F2;
                                if (textureView2 != null) {
                                    h07 h07Var3 = is8Var.c;
                                    if (h07Var3 != null && h07Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    ks8 ks8Var = this.I2;
                                    if (ks8Var != null) {
                                        ks8Var.setScaleX(this.F2.getScaleX());
                                    }
                                }
                                h07 h07Var4 = is8Var.c;
                                if (h07Var4 != null) {
                                    f7 = h07Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float z6 = ((f16 / min) / nk4.z(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(s73Var.d * 1.0f, s73Var.e * 1.0f);
                                matrix.preScale(z6, z6);
                                matrix.preTranslate(cyb.C(s73Var.b, f14, min, 1.0f), cyb.C(s73Var.c, f15, min, 1.0f));
                                float f18 = s73Var.g + i4;
                                if (f18 > 180.0f) {
                                    f18 -= 360.0f;
                                }
                                matrix.preRotate(f18);
                            }
                            if (!this.j7.isEmpty() && (h07Var2 = is8Var.c) != null && h07Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, nk4.h(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.E4;
                            matrix.preTranslate((-imageReceiver4.Q0) / f, (-imageReceiver4.R0) / f);
                            ImageReceiver imageReceiver5 = this.E4;
                            matrix.preScale(imageReceiver5.Q0, imageReceiver5.R0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = p07Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                zxc a = ((zxc) obj3).a();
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
                                if (p07Var.w && (h07Var = p07Var.A) != null) {
                                    a.e = (float) (a.e - ((h07Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.d6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str6 == null) {
                                    str5 = ug7.V(document, null, null);
                                } else {
                                    str5 = str6;
                                }
                                arrayList2 = arrayList3;
                                M2 = f23;
                            }
                            byc bycVar2 = new byc();
                            bycVar2.J = true;
                            bycVar2.k = 512;
                            bycVar2.h = 512;
                            bycVar2.l = 512;
                            bycVar2.i = 512;
                            bycVar2.H = arrayList;
                            long k = Utilities.k(p07Var.t, 2999L, 800L);
                            bycVar2.r = k;
                            bycVar2.w = k;
                            bycVar2.m = 200000;
                            bycVar2.n = 30;
                            z5 = true;
                            bycVar2.O = true;
                            bycVar2.q = 262144L;
                            bycVar = bycVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            bycVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize W = py5.W(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        kj4.H(ztc.w0);
                        String file = kj4.L(W, "webp", z5, z5).toString();
                        if (bycVar != null) {
                            bycVar.o = file;
                        }
                        ArrayList arrayList4 = this.t5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.t5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str7 = this.r5.g0;
                            if (str7 != null && m14.g(str7) != null) {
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
                        n03 e = n03.e();
                        dlb dlbVar2 = this.r5;
                        ArrayList arrayList6 = this.t5;
                        cr8 cr8Var = new cr8(this, file, bycVar, p07Var, z, i, i2, z3);
                        j03 j03Var = e.U;
                        Activity X = cm.X(dlbVar2.getContext());
                        if (X != null) {
                            e.m(X);
                            e.l(cr8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = bycVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new y93(), 0);
                            cm.r(j03Var);
                            cm.g3(j03Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 5;
                this.d.L(this.R4, k0, z, i, i2, z3);
            } else {
                b = 5;
                this.d.c(k0);
            }
            if (this.S) {
                if (this.T) {
                    cm.g3(new xp8(this, b), 200L);
                } else {
                    A(false, false);
                }
            }
        }
    }

    public final void F2() {
        int i;
        ug7 ug7Var;
        TLRPC.Message message;
        ArrayList arrayList = this.a7;
        if (!arrayList.isEmpty() && (i = this.S4) >= 0 && i < arrayList.size() && (ug7Var = (ug7) arrayList.get(this.S4)) != null) {
            if (this.p5 && (message = ug7Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, rmc.C0())) {
                J1(ug7Var, s1(ug7Var), false, true);
            } else {
                J1(ug7Var, ug7Var.z, this.p5, true);
            }
        }
    }

    public final void G() {
        vs8 vs8Var = new vs8(this.i0.getContext(), this);
        this.l3 = vs8Var;
        this.i0.addView(vs8Var, zdf.e(-1, 48, 83));
        kf8 kf8Var = new kf8(this, (byte) 4);
        hr8 hr8Var = new hr8(this, kf8Var);
        wb wbVar = new wb((byte) 27, this.i0.getContext(), this);
        this.u3 = wbVar;
        wbVar.setAccessibilityDelegate(hr8Var);
        this.u3.setImportantForAccessibility(1);
        this.l3.addView(this.u3, zdf.c(-1.0f, -1));
        k0d k0dVar = new k0d(this.u3);
        this.t3 = k0dVar;
        k0dVar.z = cm.M(2.0f);
        k0d k0dVar2 = this.t3;
        k0dVar2.k = 872415231;
        k0dVar2.l = 872415231;
        k0dVar2.m = -1;
        k0dVar2.n = -1;
        k0dVar2.A = 1509949439;
        k0dVar2.j = kf8Var;
        jr8 jr8Var = new jr8(this, this.i0.getContext(), new op8(this));
        this.v3 = jr8Var;
        jr8Var.setAlpha(0.0f);
        this.i0.addView(this.v3, zdf.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        t3b t3bVar = new t3b(this.i0.getContext());
        this.r3 = t3bVar;
        t3bVar.setTextColor(-1);
        this.r3.setGravity(53);
        this.r3.setTextSize(14);
        this.r3.setImportantForAccessibility(2);
        this.l3.addView(this.r3, zdf.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.i0.getContext());
        this.s3 = imageView;
        imageView.setImageResource(2131232266);
        this.s3.setContentDescription(on6.M0(2131754719, "AccExitFullscreen"));
        this.s3.setScaleType(ImageView.ScaleType.CENTER);
        this.s3.setBackground(j6c.c0(1090519039, 1, -1));
        this.s3.setVisibility(4);
        this.l3.addView(this.s3, zdf.e(48, 48, 53));
        this.s3.setOnClickListener(new wp8(this, (byte) 6));
    }

    public final void G0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.G0(int):void");
    }

    public final void G1(dz5 dz5Var) {
        String str;
        int i;
        TLRPC.User user;
        this.s2 = dz5Var;
        if (this.g2 == 1) {
            if (T2()) {
                this.r0.setVisibility(0);
                this.W0.setVisibility(8);
            } else {
                this.W0.setVisibility(0);
                this.r0.setVisibility(8);
            }
            if (dz5Var != null && (user = dz5Var.b) != null && dz5Var.c == 1 && this.s2.d) {
                boolean z = dz5Var.e;
                tn8 tn8Var = this.G1;
                String str2 = user.first_name;
                if (z) {
                    tn8Var.setSubtitle(on6.a0(null, null, 2131745110, str2));
                } else {
                    tn8Var.setSubtitle(on6.a0(null, null, 2131745111, str2));
                }
            } else {
                this.G1.setSubtitle(null);
            }
        }
        if (dz5Var != null) {
            if (dz5Var.c == 2) {
                if (dz5Var.e) {
                    str = "SuggestVideo";
                    i = 2131743917;
                } else {
                    str = "SuggestPhoto";
                    i = 2131743928;
                }
                X1(on6.M0(i, str));
            }
            if (dz5Var.e) {
                this.d8.setText(on6.M0(2131745133, "SetCover"));
            }
            this.J.setBackground(null);
            this.J.setElevation(2.0f);
        }
    }

    public final void G2() {
        int i = j6c.ig;
        int x0 = x0(i);
        ln3 ln3Var = this.W0;
        if (ln3Var != null) {
            ln3Var.k();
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
        ud2 ud2Var = this.Y0;
        if (ud2Var != null) {
            ((TextView) ud2Var.b).setTextColor(x0);
        }
        ud2 ud2Var2 = this.Z7;
        if (ud2Var2 != null) {
            ((TextView) ud2Var2.b).setTextColor(x0);
        }
        sr8 sr8Var = this.P1;
        if (sr8Var != null) {
            sr8Var.updateColors();
        }
        ko8 ko8Var = this.M1;
        if (ko8Var != null) {
            ImageView imageView6 = ko8Var.F0;
            ImageView imageView7 = ko8Var.E0;
            ImageView imageView8 = ko8Var.D0;
            f6c f6cVar = ko8Var.M0;
            TextView textView = ko8Var.k0;
            if (textView != null) {
                textView.setTextColor(j6c.u0(i, f6cVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), mode));
            }
            ko8Var.e();
        }
        yq8 yq8Var = this.Y1;
        if (yq8Var != null) {
            yq8Var.H(this.z2);
        }
        zq8 zq8Var = this.Z1;
        if (zq8Var != null) {
            zq8Var.H(this.z2);
        }
        vq8 vq8Var = this.c8;
        if (vq8Var != null) {
            vq8Var.invalidate();
        }
        us8 us8Var = this.s1;
        if (us8Var != null) {
            int childCount = us8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.s1.getChildAt(i2);
                if (childAt instanceof xo8) {
                    ((xo8) childAt).c.b(j6c.Q9, j6c.R9, j6c.P9);
                }
            }
        }
        oq8 oq8Var = this.X3;
        if (oq8Var != null) {
            oq8Var.M0(true);
        }
    }

    public final void H(r07 r07Var) {
        yn0 yn0Var;
        if (this.F2 == null) {
            nr8 nr8Var = new nr8((byte) 0, this.H, this);
            this.C2 = nr8Var;
            nr8Var.setWillNotDraw(false);
            this.C2.setVisibility(4);
            this.i0.addView(this.C2, 0, zdf.e(-1, -1, 17));
            this.H2 = false;
            if (this.j7.isEmpty()) {
                if (this.b && this.W2 == null) {
                    this.G2 = new SurfaceView(this.H);
                    this.H2 = true;
                } else {
                    this.F2 = new TextureView(this.H);
                }
            } else {
                xxc xxcVar = new xxc(this.J2, this.H);
                this.f0.e();
                tn0 tn0Var = this.f0;
                xxcVar.s = tn0Var;
                gn4 gn4Var = xxcVar.b;
                if (gn4Var != null && (yn0Var = gn4Var.M) != null) {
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
                if (r07Var != null) {
                    xxcVar.setDelegate(new tp8(r07Var, (byte) 0));
                }
                this.F2 = xxcVar;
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
                this.C2.addView(this.F2, zdf.e(-1, -1, 17));
            } else {
                this.C2.addView(this.G2, zdf.e(-1, -1, 17));
            }
            ks8 ks8Var = new ks8(this.H, this);
            this.I2 = ks8Var;
            ks8Var.setPivotX(0.0f);
            this.I2.setPivotY(0.0f);
            this.I2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C2.addView(this.I2, zdf.e(-1, -1, 17));
            if (this.g2 == 1) {
                View view = new View(this.H);
                this.D2 = view;
                view.setBackgroundColor(-1);
                this.D2.setAlpha(0.0f);
                this.C2.addView(this.D2, zdf.e(-1, -1, 17));
            }
        }
    }

    public final void H0() {
        dlb dlbVar = this.r5;
        if (dlbVar == null || !dlbVar.c0) {
            oo9 oo9Var = this.d0;
            if (oo9Var != null) {
                Iterator it = oo9Var.iterator();
                while (it.hasNext()) {
                    fn0 fn0Var = ((hn0) it.next()).m0;
                    if (fn0Var != null) {
                        fn0Var.h = true;
                    }
                }
            }
            oo9 oo9Var2 = this.e0;
            if (oo9Var2 != null) {
                Iterator it2 = oo9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            yq8 yq8Var = this.Y1;
            if (yq8Var != null) {
                yq8Var.m();
            }
            zq8 zq8Var = this.Z1;
            if (zq8Var != null) {
                zq8Var.m();
            }
            ds8 ds8Var = this.v5;
            if (ds8Var != null) {
                ds8Var.invalidate();
            }
            ds8 ds8Var2 = this.x5;
            if (ds8Var2 != null) {
                ds8Var2.invalidate();
            }
            ds8 ds8Var3 = this.y5;
            if (ds8Var3 != null) {
                ds8Var3.invalidate();
            }
            ds8 ds8Var4 = this.z5;
            if (ds8Var4 != null) {
                ds8Var4.invalidate();
            }
            ds8 ds8Var5 = this.A5;
            if (ds8Var5 != null) {
                ds8Var5.invalidate();
            }
            vq8 vq8Var = this.c8;
            if (vq8Var != null && vq8Var.i0) {
                vq8Var.invalidate();
            }
            ls8 ls8Var = this.i0;
            if (ls8Var != null) {
                ls8Var.invalidate();
            }
        }
    }

    public final void H1(boolean z) {
        if (this.r2 != z) {
            this.r2 = z;
            this.U1.setLayerType(2, null);
            this.U1.getCurrentView().setLayerType(2, null);
            this.U1.getNextView().setLayerType(2, null);
        }
    }

    public final void H2(boolean z) {
        ls8 ls8Var;
        int i;
        if (this.g2 != 1 && (ls8Var = this.i0) != null) {
            if (!z) {
                if (ls8Var.getPaddingLeft() <= 0 && this.i0.getPaddingRight() <= 0) {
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

    public final boolean I() {
        boolean z = false;
        if (this.r6 != null || this.G1 == null) {
            return false;
        }
        this.i6 = 1.0f;
        this.p6 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, uo.g, 0.0f, 1.0f));
        this.r6.setDuration(250L);
        this.r6.setInterpolator(i83.f);
        this.r6.addListener(new gr8(this, (byte) 0));
        this.r6.start();
        x73 x73Var = this.G1.b.P;
        if (x73Var != null) {
            z = x73Var.j;
        }
        return !z;
    }

    public final void I0() {
        zt8 zt8Var = this.Z8;
        if (zt8Var != null) {
            zt8Var.e();
        }
    }

    public final void I1() {
        xxc xxcVar;
        xxc xxcVar2;
        if (!this.k2 && this.g2 == 1) {
            if (!this.v1 || ((xxcVar2 = (xxc) this.F2) != null && xxcVar2.getVideoWidth() > 0 && xxcVar2.getVideoHeight() > 0)) {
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
                    tn8 tn8Var = this.G1;
                    if (this.v1) {
                        xxcVar = (xxc) this.F2;
                    } else {
                        xxcVar = null;
                    }
                    tn8Var.b(bitmap, i2, false, false, this.H1, xxcVar, this.Z4.c);
                }
            }
        }
    }

    public final void I2(float f) {
        int h0;
        int f0;
        boolean z;
        View view;
        nr8 nr8Var = this.C2;
        if (nr8Var != null && nr8Var.getVisibility() == 0 && this.K3) {
            if (this.H2) {
                view = this.G2;
            } else {
                view = this.F2;
            }
            f *= Math.min(h0(this.w4) / view.getMeasuredWidth(), A0() / view.getMeasuredHeight());
        }
        ImageReceiver imageReceiver = this.E4;
        float f2 = imageReceiver.Q0;
        float f3 = imageReceiver.R0;
        h07 h07Var = this.Z4.c;
        if (h07Var != null) {
            f2 *= h07Var.e;
            f3 *= h07Var.f;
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
        sr8 sr8Var = this.P1;
        if (sr8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = sr8Var.b1;
            boolean z2 = !z;
            if (sr8Var.G1 != z2) {
                sr8Var.G1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                wz8.u(animate.alpha(f4), i83.h, 240L);
            }
        }
    }

    public final boolean J(float f, boolean z, Runnable runnable) {
        tn8 tn8Var;
        float f2;
        if (this.r6 == null && (tn8Var = this.G1) != null) {
            tn8Var.b.i();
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
                    h07 h07Var = this.Z4.c;
                    if (h07Var != null) {
                        p = (int) (p * h07Var.e);
                        n = (int) (n * h07Var.f);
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
                this.c6 = z1(false) * this.c6;
                this.g6 = z1(false) * this.g6;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new m02(this, f, this.G1.c.getRotation(), (byte) 7));
            this.r6.playTogether(ObjectAnimator.ofFloat(this, uo.g, 0.0f, 1.0f), ofFloat);
            this.r6.setDuration(250L);
            this.r6.setInterpolator(i83.f);
            this.r6.addListener(new es4(this, f, runnable, (byte) 3));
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
            pj4.g(e, true);
            return false;
        }
    }

    public final void J1(ug7 ug7Var, CharSequence charSequence, boolean z, boolean z2) {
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
        SpannableStringBuilder cloneSpans = cn.cloneSpans(charSequence, 3);
        f2(this.T4, z2);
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
                        this.T0.addView(this.U1, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.X1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.i0.getContext());
                        this.d2 = frameLayout2;
                        this.U1.setContainer(frameLayout2);
                        tr8 tr8Var = new tr8(this, this.i0.getContext(), this.U1, this.d2, (byte) 0);
                        this.X1 = tr8Var;
                        this.U1.setScrollView(tr8Var);
                        this.d2.setClipChildren(false);
                        this.X1.addView(this.d2, new ViewGroup.LayoutParams(-1, -2));
                        this.i0.addView(this.X1, zdf.e(-1, -1, 80));
                    }
                    if (this.U1.getParent() != this.d2) {
                        this.T0.removeView(this.U1);
                        this.U1.setMeasureAllChildren(true);
                        this.d2.addView(this.U1, -1, -2);
                        this.v3.bringToFront();
                    }
                    if (ug7Var != null && ug7Var.v4()) {
                        if (this.V1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.I);
                            this.V1 = frameLayout3;
                            frameLayout3.setBackground(j6c.W(620756991, 369098751, 8, 8));
                            nkf.b(this.V1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.I);
                            this.W1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.W1.setTextColor(-1);
                            this.W1.setTypeface(cm.o());
                            this.V1.addView(this.W1, zdf.e(-2, -2, 17));
                            this.V1.setOnClickListener(new ip8(this, (byte) 4));
                        }
                        cm.E2(this.V1);
                        this.W1.setText(ug7Var.Y0);
                        this.d2.addView(this.V1, zdf.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.U1.setPadding(0, 0, 0, cm.M(64.0f));
                        this.V1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.V1;
                        if (frameLayout4 != null) {
                            cm.E2(frameLayout4);
                            this.U1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.U1.getCurrentView().getText());
                hs8 hs8Var = this.U1;
                if (z2) {
                    currentView = hs8Var.getNextView();
                } else {
                    currentView = hs8Var.getCurrentView();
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
                        Point point = cm.q;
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
                        TransitionSet duration = new TransitionSet().addTransition(new ur8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new ur8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.X1.o0 = true;
                            duration.addTransition(new wr8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.U1);
                        }
                        TransitionManager.beginDelayedTransition(this.X1, duration);
                    }
                    z4 = true;
                } else {
                    this.U1.getCurrentView().setText((CharSequence) null);
                    tr8 tr8Var2 = this.X1;
                    if (tr8Var2 != null) {
                        tr8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    j6c.G(null, true);
                    if (ug7Var == null || !this.p5 || (message = ug7Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, rmc.C0())) {
                        if (ug7Var != null && !ug7Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            ug7Var.c(spannableString, true, false);
                            if (ug7.Q4(ug7Var.k)) {
                                ug7.h(ug7Var.T3(), spannableString, false, 3, (int) ug7Var.M0(), false);
                            }
                            cloneSpans = m14.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = m14.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (ug7Var != null && ug7Var.v4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(ug7Var.S0)) {
                            spannableStringBuilder.append((CharSequence) ug7Var.S0);
                            spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new bs8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.U1.setTag(cloneSpans);
                    try {
                        hs8 hs8Var2 = this.U1;
                        if (this.t2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        hs8Var2.a(cloneSpans, z2, z7);
                        tr8 tr8Var3 = this.X1;
                        if (tr8Var3 != null) {
                            tr8Var3.H(tr8Var3.getWidth(), tr8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.N && (!this.v1 || this.T0.getVisibility() == 0 || this.m7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hs8 hs8Var3 = this.U1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    hs8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.m2;
                    hs8 hs8Var4 = this.U1;
                    if (z10) {
                        hs8Var4.a(on6.M0(2131754447, "AddCaption"), z2, false);
                        this.U1.getCurrentView().setTextColor(-1291845633);
                        this.U1.setTag("empty");
                        this.U1.setVisibility(0);
                    } else {
                        hs8Var4.a(null, z2, false);
                        this.U1.getCurrentView().setTextColor(-1);
                        hs8 hs8Var5 = this.U1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        hs8Var5.b(4, z5);
                        this.U1.setTag(null);
                    }
                }
                if (this.U1.getCurrentView() instanceof gs8) {
                    ((gs8) this.U1.getCurrentView()).setLoading(z);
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

    public final void J2() {
        boolean z;
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            if (!hp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            b0dVar.s0(z);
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
                this.Q.a(on6.M0(2131744877, "SoundMuted"), true);
            }
            iw7 iw7Var = this.h1;
            iw7Var.e = true;
            iw7Var.invalidateSelf();
            if (this.n1.getTag() != null) {
                this.n1.setAlpha(0.5f);
                this.n1.setEnabled(false);
            }
            int i = this.g2;
            vq8 vq8Var = this.c8;
            if (i == 1) {
                vq8Var.setMaxProgressDiff(9600.0f / this.s8);
                this.c8.setMode(1);
                P2();
                return;
            }
            vq8Var.setMaxProgressDiff(1.0f);
            this.c8.setMode(0);
            return;
        }
        this.Q.a(this.N8, true);
        iw7 iw7Var2 = this.h1;
        iw7Var2.e = false;
        iw7Var2.invalidateSelf();
        if (this.n1.getTag() != null) {
            this.n1.setAlpha(1.0f);
            this.n1.setEnabled(true);
        }
        this.c8.setMaxProgressDiff(1.0f);
        this.c8.setMode(0);
    }

    public final void K() {
        if (this.H != null && this.k0 != null) {
            zt8 zt8Var = this.Z8;
            if (zt8Var != null) {
                this.Z8 = null;
                zt8Var.b();
            }
            zpa zpaVar = this.M7;
            if (zpaVar != null) {
                zpaVar.a();
                this.M7 = null;
            }
            ConnectionsManager.getInstance(this.X).cancelRequestsForGuid(this.c);
            w1(false);
            try {
                if (this.k0.getParent() != null) {
                    ((WindowManager) this.H.getSystemService("window")).removeViewImmediate(this.k0);
                    a1();
                }
                this.k0 = null;
            } catch (Exception e) {
                pj4.g(e, true);
            }
            sy5 sy5Var = this.l5;
            if (sy5Var != null) {
                sy5Var.a();
                this.l5 = null;
            }
            this.l0.setImageBitmap(null);
            if (this == p9) {
                p9 = null;
            } else {
                o9 = null;
            }
            a1();
        }
    }

    public final boolean K0() {
        yd1 c0 = c0();
        if (c0 != null) {
            if (c0.P.c() || c0.f.e) {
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
        boolean z = this.e9;
        RectF rectF = this.d9;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.e9 = true;
            if (this.Z8 != null && !this.f9) {
                this.f9 = true;
                cm.g3(this.g9, 150L);
            }
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.X0.setTranslationY(cm.M(36.0f) * f3);
            this.X0.setAlpha(f);
            tj5 tj5Var = this.X0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            tj5Var.setVisibility(i2);
            if (this.j2) {
                iq0 iq0Var = this.T0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                iq0Var.setVisibility(i3);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(cm.M(36.0f) * f);
                ln3 ln3Var = this.W0;
                if (i5 < 0) {
                    i4 = 0;
                }
                ln3Var.setVisibility(i4);
                this.W0.setAlpha(f3);
                this.W0.setTranslationY(cm.M(36.0f) * f);
            }
        }
    }

    public final boolean L0() {
        int i;
        if (this.k7 != null && (i = this.R4) >= 0) {
            ArrayList arrayList = this.h7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.R4);
                qy5 qy5Var = (qy5) this.c7.get(this.R4);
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
                } else if (qy5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = qy5Var.f;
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

    public final void L1(boolean r43, boolean r44, boolean r45, int r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.L1(boolean, boolean, boolean, int):void");
    }

    public final void L2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.L2():void");
    }

    public final void M() {
        if (this.E4.l() == null && !this.j7.isEmpty() && this.g2 != 1) {
            String str = this.E4.U;
            String str2 = this.z4;
            if (str2 == null || !str2.equals(str)) {
                this.y4 = (byte) 0;
                sy5 o = this.E4.o();
                int i = this.E4.Y;
                if (str != null && o != null && o.c != null) {
                    Utilities.e.b(new uf6(this, o, i, str, (byte) 21));
                }
            }
        }
    }

    public final boolean M0(ms8 ms8Var) {
        if (ms8Var != null) {
            Object g = ms8Var.g();
            if (g instanceof ug7) {
                ug7 ug7Var = (ug7) g;
                if (ug7Var.k != null) {
                    if (ep7.s1(this.X).E2(ug7.B0(ug7Var.k)) || ug7Var.k.noforwards || ug7Var.C2()) {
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
        if (this.p4 == 0) {
            N1(this.E4, this.R4, null);
            O1(this.R4, this.A4);
            N1(this.F4, this.R4 + 1, this.J1);
            O1(this.R4 + 1, this.C4);
            N1(this.D4, this.R4 - 1, this.I1);
            O1(this.R4 - 1, this.B4);
        }
    }

    public final void M2(int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.M2(int, boolean):void");
    }

    public final void N() {
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.j8)), this.i8);
        edit.commit();
        S2();
        P2();
    }

    public final void N1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.s73 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N1(org.telegram.messenger.ImageReceiver, int, s73):void");
    }

    public final void N2() {
        yzc yzcVar;
        yzc yzcVar2;
        int i;
        int i2;
        String str;
        yzc yzcVar3;
        yzc Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        ug7 ug7Var;
        b0d b0dVar;
        yzc yzcVar4;
        int i3;
        yzc yzcVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.p7 == null && this.Y4 == null && this.X4 != null) {
            L2();
        }
        b0d b0dVar2 = this.J2;
        String str12 = "";
        if (b0dVar2 != null && b0dVar2.Y() > 1) {
            this.x0.setRightIcon(2131232073);
            this.M0.setVisibility(8);
            this.B0.setVisibility(0);
            b0d b0dVar3 = this.J2;
            int T = b0dVar3.T();
            if (T >= 0 && T < b0dVar3.Y()) {
                yzcVar = b0dVar3.Z(T);
            } else {
                yzcVar = null;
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
                textView.setText(on6.M0(2131746059, null));
                textView.setTypeface(cm.o());
                textView.setPadding(cm.M(16.0f), cm.M(9.0f), cm.M(16.0f), cm.M(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.B0.addView(textView, zdf.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.J2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) on6.M0(2131746061, null));
                        if (i5 == this.J2.k0 && yzcVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (hwa.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(yzcVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(yzcVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(yzcVar.b())).append((CharSequence) "p");
                            }
                            yzcVar4 = yzcVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(j6c.p1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            yzcVar5 = yzcVar4;
                        } else {
                            yzcVar4 = yzcVar;
                            i3 = T2;
                            yzcVar5 = null;
                        }
                    } else {
                        yzcVar4 = yzcVar;
                        i3 = T2;
                        yzc Z2 = this.J2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746058, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746068, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746070, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746073, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746063, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746064, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746065, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746066, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) on6.M0(2131746071, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (hwa.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(j6c.p1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        yzcVar5 = Z2;
                    }
                    c8 c = t7.c(false, false, this.B0, 0, spannableStringBuilder, true, this.y7);
                    if (hwa.N0 && yzcVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = yzcVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            a0d a0dVar = (a0d) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(a0dVar.m)) {
                                sb.append(a0dVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(cm.j0(a0dVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(cm.j0((long) a0dVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (a0dVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (a0dVar.b()) {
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
                    if (i5 == this.J2.k0) {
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
                                    photoViewer.v(i10);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    photoViewer.v(i10);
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
                    yzcVar = yzcVar4;
                    i4 = -1;
                }
                yzcVar2 = yzcVar;
                i = T2;
                l8 l8Var = new l8(j6c.B8, this.z2, this.I);
                l8Var.setTag(2131296439, 1);
                l8Var.setColor(-15198184);
                this.B0.addView(l8Var, zdf.o(-1, 8));
            } else {
                yzcVar2 = yzcVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.J2.Y()) {
                    int i11 = i10 + 1;
                    c8 c8Var = (c8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) on6.M0(2131746061, null));
                        if (i10 == this.J2.k0 && yzcVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (hwa.N0) {
                                yzcVar3 = yzcVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(yzcVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(yzcVar3.c));
                            } else {
                                yzcVar3 = yzcVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(yzcVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(j6c.p1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = yzcVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            yzcVar3 = yzcVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        yzcVar3 = yzcVar2;
                        Z = this.J2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746058, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746068, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746070, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746073, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746063, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746064, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746065, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746066, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) on6.M0(2131746071, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (hwa.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(j6c.p1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    c8Var.setText(spannableStringBuilder2);
                    c8Var.setVisibility(0);
                    if (hwa.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            a0d a0dVar2 = (a0d) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(a0dVar2.m)) {
                                sb3.append(a0dVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(cm.j0(a0dVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(cm.j0((long) a0dVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (a0dVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (a0dVar2.b()) {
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
                    if (i10 == this.J2.k0) {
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
                                    photoViewer.v(i102);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    photoViewer.v(i102);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    yzcVar2 = yzcVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            yzc yzcVar6 = yzcVar2;
            if (yzcVar6 != null) {
                if (yzcVar6.b() >= 2000) {
                    str12 = on6.M0(2131746067, null);
                } else if (yzcVar6.b() >= 1000) {
                    str12 = on6.M0(2131746072, null);
                } else if (yzcVar6.b() >= 700) {
                    str12 = on6.M0(2131746062, null);
                } else {
                    str12 = yzcVar6.b() + "p";
                }
            }
            this.A0.g.t(str12, true, true);
            jr8 jr8Var = this.v3;
            if (jr8Var != null && (ug7Var = this.V4) != null && (b0dVar = this.J2) != null) {
                jr8Var.c(ug7Var, b0dVar);
            }
            if (this.x7 != i) {
                try {
                    hp.b(0);
                    if (yk2.A().I()) {
                        yk2.A().b0(j0());
                    }
                    b0d b0dVar4 = this.J2;
                    if (b0dVar4 != null) {
                        hp.z(b0dVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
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

    public final void O() {
        ae6 ae6Var = this.v7;
        if (ae6Var != null) {
            ae6Var.a();
            this.v7 = null;
        }
        ae6 ae6Var2 = this.f2;
        if (ae6Var2 != null) {
            ae6Var2.a();
            this.f2 = null;
        }
        try {
            if (this.k0.getParent() != null) {
                ((WindowManager) this.H.getSystemService("window")).removeView(this.k0);
                a1();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void O1(int i, vc8 vc8Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (vc8Var != null) {
            vc8Var.a();
            vc8Var.setVisibility(8);
            if (!this.j7.isEmpty() && i >= 0 && i < this.j7.size()) {
                Object obj = this.j7.get(i);
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    z = p07Var.b;
                    str = p07Var.j;
                    arrayList = p07Var.p;
                } else {
                    if (obj instanceof t07) {
                        t07 t07Var = (t07) obj;
                        str = t07Var.j;
                        arrayList = t07Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                vc8Var.setVisibility(0);
                if (this.g2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vc8Var.b(arrayList, z, false, z2);
                if (str != null) {
                    vc8Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(vc8Var.a);
                    vc8Var.d = bitmapDrawable;
                    vc8Var.setBackground(bitmapDrawable);
                    return;
                }
                vc8Var.a = null;
                vc8Var.d = null;
                vc8Var.setBackground(null);
            }
        }
    }

    public final void O2() {
        long j;
        int G;
        ug7 ug7Var;
        ps8 ps8Var = this.d;
        if (ps8Var != null) {
            int G2 = ps8Var.G();
            this.S0.a(G2);
            if (G2 == 0) {
                A2(false, true);
            }
            if (this.W0 != null) {
                ps8 ps8Var2 = this.d;
                long j2 = 0;
                if (ps8Var2 != null) {
                    j = ps8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (ug7Var = this.V4) != null) {
                    j = ug7.B0(ug7Var.k);
                }
                ln3 ln3Var = this.W0;
                ps8 ps8Var3 = this.d;
                if (ps8Var3 == null || !ps8Var3.p() || this.d.v()) {
                    j2 = ep7.s1(this.X).M1(j);
                }
                ps8 ps8Var4 = this.d;
                if (ps8Var4 == null) {
                    G = 1;
                } else {
                    G = ps8Var4.G();
                }
                ln3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void P(android.graphics.Canvas r50, defpackage.xn0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P(android.graphics.Canvas, xn0, int, int, boolean, boolean, boolean):void");
    }

    public final void P1(boolean r48, boolean r49, boolean r50, int r51) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P1(boolean, boolean, boolean, int):void");
    }

    public final void P2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P2():void");
    }

    public final void Q(android.graphics.Canvas r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Q(android.graphics.Canvas, float, float):void");
    }

    public final void Q1(float f, View view, boolean z, boolean z2) {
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new fp8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new w37(this, z, view, (byte) 13)).start();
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
        String W;
        String W2;
        int[] iArr = this.p3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.q3;
        Arrays.fill(iArr2, 0);
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            long max = Math.max(0L, b0dVar.S());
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
            yr8 yr8Var = this.j0;
            if (yr8Var != null && yr8Var.y) {
                long max3 = Math.max(0, yr8Var.getCurrentPosition());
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

    public final void R(Canvas canvas) {
        boolean z;
        float d;
        int i;
        if (this.U4) {
            if (!hwa.Y) {
                d = 1.0f;
            } else {
                byte b = this.p4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                d = this.O8.d(z);
            }
            if (d <= 0.0f) {
                return;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (cm.m * 1.5f));
            int height = this.T0.getHeight() + cm.n;
            if (this.Y1.getVisibility() == 0) {
                i = cm.M(20.0f) + (this.Y1.getEditTextHeightClosedKeyboard() / 2);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, this.i0.getWidth(), this.i0.getHeight() + cm.n, (int) (d * (this.P0.getAlpha() - 127) * 2.007874f), 31);
            this.Q7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.Q7.addRect(0.0f, 0.0f, this.i0.getWidth(), f, direction);
            this.Q7.addRect(0.0f, (this.i0.getHeight() + cm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + cm.n, direction);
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
            this.W7.postTranslate(0.0f, (this.i0.getHeight() - i2) + cm.n);
            this.U7.setLocalMatrix(this.W7);
            this.S7.setAlpha(187);
            canvas.drawRect(0.0f, (this.i0.getHeight() + cm.n) - i2, this.i0.getWidth(), this.i0.getHeight() + cm.n, this.S7);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void R1(View view, boolean z, boolean z2) {
        Q1(1.0f, view, z, z2);
    }

    public final void R2() {
        int i;
        k0d k0dVar = this.t3;
        if (k0dVar.f) {
            i = k0dVar.d;
        } else {
            i = k0dVar.b;
        }
        int M = (cm.M(2.0f) + ((k0d.S / 2) + i)) - (this.v3.getMeasuredWidth() / 2);
        int M2 = cm.M(10.0f);
        int measuredWidth = (this.l3.getMeasuredWidth() - cm.M(10.0f)) - (this.v3.getMeasuredWidth() / 2);
        jr8 jr8Var = this.v3;
        if (M < M2) {
            jr8Var.setPivotX(Utilities.i((jr8Var.getMeasuredWidth() / 2.0f) - (M2 - M), this.v3.getMeasuredWidth(), 0.0f));
            M = M2;
        } else if (M >= measuredWidth) {
            jr8Var.setPivotX(Utilities.i((jr8Var.getMeasuredWidth() / 2.0f) + (M - measuredWidth), this.v3.getMeasuredWidth(), 0.0f));
            M = measuredWidth;
        } else {
            jr8Var.setPivotX(jr8Var.getMeasuredWidth() / 2.0f);
        }
        this.v3.setTranslationX(M);
    }

    public final void S(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.S(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void S1(boolean z, boolean z2) {
        if (this.v0.getVisibility() != 0) {
            this.A0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.x1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.x1 - 1.0f) == 0.001f ? 0 : -1));
            rk2 rk2Var = this.A0;
            if (i < 0) {
                rk2Var.f.t("", z, true);
            } else {
                rk2Var.f.t(n6b.a(this.x1).concat("x"), z, true);
            }
        }
        this.v0.e(z, this.x1);
        y6c y6cVar = this.M0;
        float f = this.x1;
        c8[] c8VarArr = (c8[]) y6cVar.b;
        for (int i2 = 0; i2 < c8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                c8VarArr[i2].d(-9718023, -9718023);
            } else {
                c8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void S2() {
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

    public final boolean T0() {
        if (this.L4 && U0() && this.g2 != 1) {
            return true;
        }
        return false;
    }

    public final void T1(Activity activity, org.telegram.ui.ActionBar.e eVar, f6c f6cVar) {
        boolean z;
        ls8 ls8Var;
        ae6 ae6Var = this.v7;
        if (ae6Var != null) {
            ae6Var.a();
            this.v7 = null;
        }
        this.v7 = LaunchActivity.c0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        j6c.G(parentActivity, false);
        this.z2 = f6cVar;
        this.o4 = eVar;
        int i = ztc.w0;
        this.X = i;
        this.E4.d = i;
        this.D4.d = i;
        this.F4.d = i;
        yq8 yq8Var = this.Y1;
        if (yq8Var != null) {
            yq8Var.setAccount(i);
            this.Y1.f.m(false);
        }
        zq8 zq8Var = this.Z1;
        if (zq8Var != null) {
            zq8Var.setAccount(this.X);
            this.Z1.f.m(false);
        }
        dlb dlbVar = this.r5;
        if (dlbVar != null) {
            dlbVar.setCurrentAccount(this.X);
        }
        if (this.H != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.H = parentActivity;
            this.I = new ContextThemeWrapper(this.H, 2131755318);
            this.C1 = ViewConfiguration.get(this.H).getScaledTouchSlop();
            if (i9 == null) {
                i9 = new Drawable[]{this.H.getDrawable(2131231011), this.H.getDrawable(2131230934), this.H.getDrawable(2131231644)};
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
            this.k0.addView(clippingImageView, zdf.c(40.0f, 40));
            ls8 ls8Var2 = new ls8(this, parentActivity, parentActivity);
            this.i0 = ls8Var2;
            ls8Var2.setFocusable(false);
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
            this.b0 = new fq8(this);
            this.e0 = new oo9();
            this.d0 = new oo9();
            fq8 fq8Var = this.b0;
            jn0 jn0Var = new jn0(fq8Var, fq8Var, fq8Var);
            this.c0 = jn0Var;
            jn0Var.e(new s3d(this.i0), this.i0);
            this.c0.g = this.e0;
            this.g0 = new xn0(this.f0, this.i0);
            this.k0.addView(this.i0, zdf.e(-1, -1, 51));
            ls8 ls8Var3 = this.i0;
            op8 op8Var = new op8(this);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(ls8Var3, op8Var);
            this.i0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.h0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            cm.m(layoutParams);
            this.h0.flags = -2147286784;
            vc8 vc8Var = new vc8(this.H);
            this.A4 = vc8Var;
            vc8Var.setVideoPosition(new op8(this));
            this.i0.addView(this.A4, zdf.c(-2.0f, -2));
            vc8 vc8Var2 = new vc8(this.H);
            this.B4 = vc8Var2;
            this.i0.addView(vc8Var2, zdf.c(-2.0f, -2));
            vc8 vc8Var3 = new vc8(this.H);
            this.C4 = vc8Var3;
            this.i0.addView(vc8Var3, zdf.c(-2.0f, -2));
            o30 o30Var = new o30((byte) 2, parentActivity, this);
            this.J = o30Var;
            o30Var.setOverlayTitleAnimation(true);
            this.J.setTitleColor(-1);
            this.J.setSubtitleColor(-1);
            this.J.setBackgroundColor(2130706432);
            this.J.setOccupyStatusBar(!this.s);
            this.J.I(1090519039, false);
            this.J.J(-1, false);
            this.J.setBackButtonImage(2131231248);
            ImageView backButton = this.J.getBackButton();
            this.K = backButton;
            this.L = backButton.getBackground();
            this.M = null;
            os8 os8Var = new os8(parentActivity);
            this.Q = os8Var;
            this.J.addView(os8Var, zdf.e(-1, -1, 119));
            this.i0.addView(this.J, zdf.c(-2.0f, -1));
            ns8 ns8Var = new ns8(parentActivity);
            this.R = ns8Var;
            this.i0.addView(ns8Var, zdf.e(-1, -2, 55));
            this.J.setActionBarMenuOnItemClick(new pq8(this, f6cVar));
            s6 w = this.J.w();
            this.E0 = w;
            w.setOnLayoutListener(new hp8(this, (byte) 19));
            t7 a = this.E0.a(26, 2131231797);
            this.I0 = a;
            a.setContentDescription(on6.L0(2131751557));
            nkf.a(this.I0);
            R1(this.I0, false, false);
            t7 a2 = this.E0.a(11, 2131232231);
            this.H0 = a2;
            a2.setContentDescription(on6.L0(2131748361));
            t7 a3 = this.E0.a(18, 2131232194);
            this.G0 = a3;
            a3.setContentDescription(on6.L0(2131754805));
            t7 a4 = this.E0.a(4, 2131232195);
            this.F0 = a4;
            a4.setContentDescription(on6.L0(2131750541));
            s6 s6Var = this.E0;
            rk2 rk2Var = new rk2(this.I, 2131232836, new y93());
            this.A0 = rk2Var;
            t7 c = s6Var.c(1, rk2Var);
            this.t0 = c;
            this.A0.setCallback(c.getIconView());
            this.t0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.t0.getPopupLayout().c = true;
            this.t0.getPopupLayout().setFitItems(true);
            this.t0.setMenuXOffset(cm.M(3.0f));
            x7 x7Var = new x7(this.I, f6cVar);
            this.v0 = x7Var;
            x7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.v0.setMinimumWidth(cm.M(196.0f));
            this.v0.setDrawShadow(false);
            this.v0.setBackgroundColor(-14540254);
            this.v0.setTextColor(-1);
            this.v0.setLabel(on6.L0(2131743106));
            this.v0.setOnValueChange(new pp8(this, (byte) 1));
            this.t0.getPopupLayout().a(this.v0, zdf.o(-1, 44));
            l8 a5 = this.t0.a(-1);
            this.D0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.t0.getPopupLayout();
            y6c y6cVar = new y6c(this.I, new op8(this));
            this.M0 = y6cVar;
            popupLayout.addView(y6cVar);
            LinearLayout linearLayout = new LinearLayout(this.I);
            this.B0 = linearLayout;
            linearLayout.setOrientation(1);
            this.t0.getPopupLayout().addView(this.B0);
            c8 e = this.t0.e(22, 2131231925, on6.L0(2131743107));
            this.w0 = e;
            e.setSelectorColor(268435455);
            g30 g30Var = new g30(this, this.I, (byte) 1);
            this.K0 = g30Var;
            try {
                g30Var.setRouteSelector(nf1.c(this.I).a());
                z = true;
            } catch (Exception e2) {
                pj4.f(e2);
                z = false;
            }
            this.K0.setVisibility(4);
            if (z) {
                c8 e3 = this.t0.e(24, 2131231924, on6.L0(2131743111));
                this.J0 = e3;
                e3.g(false);
                this.J0.setSelectorColor(268435455);
                this.J0.addView(this.K0, 0, zdf.c(-1.0f, -1));
            }
            this.t0.I(-115203550);
            this.t0.setOnMenuDismiss(new np8(this, (byte) 9));
            t7 a6 = this.E0.a(0, 2131231761);
            this.s0 = a6;
            a6.setContentDescription(on6.L0(2131754834));
            this.s0.setOnClickListener(new wp8(this, (byte) 4));
            this.s0.setOnMenuDismiss(new np8(this, (byte) 10));
            this.s0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.s0.getPopupLayout().c = true;
            this.s0.getPopupLayout().setFitItems(true);
            this.N0 = new qk2(this.I, this.s0.getPopupLayout().getSwipeBack(), new op8(this));
            c8 i2 = this.s0.i(2131232181, null, on6.L0(2131745533), this.N0.a);
            i2.d(-328966, -328966);
            this.x0 = i2;
            i2.setOnClickListener(new wp8(this, (byte) 5));
            l8 a7 = this.s0.a(-1);
            this.y0 = a7;
            a7.setColor(-15198184);
            this.s0.e(10, 2131232279, on6.L0(2131747402)).d(-328966, -328966);
            c8 e4 = this.s0.e(6, 2131231926, on6.L0(2131746828));
            e4.d(-328966, -328966);
            this.z0 = e4;
            sk6 sk6Var = new sk6(false);
            this.t7 = sk6Var;
            c8 f = this.s0.f(sk6Var, on6.L0(2131743110), 126, true, 0);
            this.s7 = f;
            f.d(-328966, -328966);
            this.s7.setItemHeight(56);
            this.s7.setSelectorColor(268435455);
            this.s7.setRightIcon(2131232374);
            this.s7.setSubtext(on6.L0(2131743109));
            this.s7.getRightIcon().setBackground(j6c.b0(536870911, 1));
            int i3 = (on6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.s7.getRightIcon();
            boolean z2 = on6.a0;
            rightIcon.setLayoutParams(zdf.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.I);
            view.setBackgroundColor(536870911);
            boolean z3 = on6.a0;
            FrameLayout.LayoutParams d = zdf.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d.width = 1;
            view.setLayoutParams(d);
            this.s7.addView(view);
            View[] viewArr = {this.s7.getTextView(), this.s7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = on6.a0 ? cm.M(60.0f) : 0;
                    layoutParams2.rightMargin = on6.a0 ? 0 : cm.M(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.s7.getRightIcon().setContentDescription(on6.L0(2131744807));
            this.s7.getRightIcon().setOnClickListener(new wp8(this, (byte) 7));
            this.s0.u(126);
            c8 e5 = this.s0.e(3, 2131232233, on6.L0(2131744945));
            this.u0 = e5;
            e5.d(-328966, -328966);
            this.s0.e(12, 2131232184, on6.L0(2131745534)).d(-328966, -328966);
            this.s0.e(5, 2131232238, on6.L0(2131744940)).d(-328966, -328966);
            this.s0.e(25, 2131232396, on6.L0(2131751663)).d(-328966, -328966);
            this.s0.e(21, 2131231888, on6.L0(2131745867)).d(-328966, -328966);
            this.s0.e(23, 2131232347, on6.L0(2131745816)).d(-328966, -328966);
            this.s0.e(9, 2131232379, on6.L0(2131745057)).d(-328966, -328966);
            this.s0.e(13, 2131232396, on6.L0(2131744926)).d(-328966, -328966);
            this.s0.e(14, 2131232280, on6.L0(2131745140)).d(-328966, -328966);
            this.s0.e(19, 2131232422, on6.L0(2131743478)).d(-328966, -328966);
            this.s0.e(20, 2131232422, on6.L0(2131748989)).d(-328966, -328966);
            this.s0.e(7, 2131232122, on6.L0(2131751557)).d(-328966, -328966);
            this.s0.e(8, 2131232101, on6.L0(2131744363)).d(-328966, -328966);
            this.s0.I(-115203550);
            this.s0.u(19);
            this.s0.u(20);
            S1(false, true);
            this.s0.setPopupItemsSelectorColor(268435455);
            this.s0.setSubMenuDelegate(new qq8(this));
            b6 b6Var = new b6(this.I, (byte) 24);
            this.m0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.i0.addView(this.m0, zdf.e(-1, 48, 83));
            View view3 = new View(this.I);
            this.n0 = view3;
            view3.setBackgroundColor(this.g2 == 11 ? -16777216 : 2130706432);
            this.k0.addView(this.n0, zdf.a(-1.0f, this.o0 / cm.p, 87));
            this.z1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.z1[0].setShape(0);
            this.z1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.z1[1].setShape(0);
            ap5 ap5Var = new ap5(this.I, cm.M(10.0f));
            this.p1 = ap5Var;
            this.i0.addView(ap5Var, zdf.e(-1, 68, 83));
            this.p1.setDelegate(new sq8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.B3[i6] = new ImageView(this.H);
                this.B3[i6].setImageResource(2131232232);
                this.B3[i6].setContentDescription(on6.M0(2131754713, "AccSwitchToFullscreen"));
                this.B3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.B3[i6].setBackground(j6c.c0(1090519039, 1, -1));
                this.B3[i6].setVisibility(4);
                this.B3[i6].setAlpha(1.0f);
                this.i0.addView(this.B3[i6], zdf.c(48.0f, 48));
                this.B3[i6].setOnClickListener(new wp8(this, (byte) 8));
            }
            this.U = new tq8(null, new y93(), (byte) 0);
            hs8 hs8Var = new hs8(this.i0.getContext());
            this.U1 = hs8Var;
            hs8Var.setFactory(new wp3(this, (byte) 3));
            this.U1.setVisibility(4);
            H1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.a1[i7] = new uq8(this, this.i0);
                this.a1[i7].d(0, false, true);
                i7++;
            }
            jk1 jk1Var = new jk1(this, this.I, f6cVar);
            this.b1 = jk1Var;
            jk1Var.setUseSelfAlpha(true);
            this.b1.setProgressColor(-1);
            this.b1.setSize(cm.M(54.0f));
            this.b1.setBackgroundResource(2131231011);
            this.b1.setVisibility(4);
            this.b1.setAlpha(0.0f);
            this.i0.addView(this.b1, zdf.e(64, 64, 17));
            G();
            RadialProgressView radialProgressView = new RadialProgressView(this.H, f6cVar);
            this.a8 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.a8.setBackgroundResource(2131231011);
            this.a8.setVisibility(4);
            this.i0.addView(this.a8, zdf.e(54, 54, 17));
            ud2 ud2Var = new ud2(this.H, (byte) 3);
            this.Z7 = ud2Var;
            ud2Var.setBackgroundColor(2130706432);
            this.Z7.b();
            this.Z7.setTranslationY(cm.M(120.0f));
            ((TextView) this.Z7.b).setText(on6.M0(2131751313, "Done").toUpperCase());
            int i10 = j6c.ig;
            m7c.X((TextView) this.Z7.b, i10, f6cVar);
            this.i0.addView(this.Z7, zdf.e(-1, 48, 83));
            ((TextView) this.Z7.d).setOnClickListener(new ip8(this, (byte) 2));
            ((TextView) this.Z7.b).setOnClickListener(new ip8(this, (byte) 3));
            iyc iycVar = new iyc(false);
            this.D1 = iycVar;
            iycVar.n = new kn4(this);
            ls8 ls8Var4 = this.i0;
            Objects.requireNonNull(ls8Var4);
            this.E1 = new vfa(new p88(ls8Var4, (byte) 25), false);
            rs8 rs8Var = new rs8(this.H, this);
            this.Y7 = rs8Var;
            rs8Var.setTranslationY(cm.M(120.0f));
            this.Y7.setVisibility(4);
            this.Y7.setBackgroundColor(2130706432);
            this.i0.addView(this.Y7, zdf.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            iq0 iq0Var = new iq0(this, this.I);
            this.T0 = iq0Var;
            this.i0.addView(iq0Var, zdf.e(-1, -2, 83));
            TextView textView = new TextView(this.i0.getContext());
            this.p0 = textView;
            textView.setTextSize(1, 15.0f);
            this.p0.setTypeface(cm.o());
            this.p0.setSingleLine(true);
            this.p0.setMaxLines(1);
            TextView textView2 = this.p0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.p0.setTextColor(-1);
            this.p0.setGravity(3);
            this.T0.addView(this.p0, zdf.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.i0.getContext());
            this.q0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.q0.setSingleLine(true);
            this.q0.setMaxLines(1);
            this.q0.setEllipsize(truncateAt);
            this.q0.setTextColor(-1);
            this.q0.setGravity(3);
            this.T0.addView(this.q0, zdf.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.i0.getContext());
            this.r0 = textView4;
            int i11 = j6c.xi;
            m7c.R(textView4, b6c.e(x0(i11), 6.0f), m7c.M(i11), m7c.e(i11), f6cVar);
            TextView textView5 = this.r0;
            int i12 = j6c.Bi;
            m7c.X(textView5, i12, f6cVar);
            this.r0.setEllipsize(truncateAt);
            this.r0.setGravity(17);
            this.r0.setLines(1);
            this.r0.setSingleLine(true);
            this.r0.setText(on6.M0(2131745139, "SetAsMyPhoto"));
            this.r0.setTextSize(1, 15.0f);
            this.r0.setTypeface(cm.o());
            this.r0.setOnClickListener(new ip8(this, (byte) 7));
            this.r0.setVisibility(8);
            this.T0.addView(this.r0, zdf.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            vq8 vq8Var = new vq8(this.H, this);
            this.c8 = vq8Var;
            vq8Var.setDelegate(new s01(this));
            FrameLayout frameLayout = new FrameLayout(this.H);
            this.b8 = frameLayout;
            frameLayout.setClipChildren(false);
            this.b8.addView(this.c8, zdf.e(-1, 54, 83));
            m2(false, false);
            this.i0.addView(this.b8, zdf.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            t7 t7Var = this.I0;
            if (t7Var != null) {
                hn0 a8 = this.c0.a(t7Var);
                a8.q(pfe.i(f6cVar));
                a8.s(cm.M(20.0f));
                a8.r(cm.M(7.0f));
                t7Var.setBackground(um0.e(a8, cm.M(54.0f), cm.M(54.0f)));
            }
            ?? yy3Var = new yy3(this.H, on6.L0(2131751167));
            this.k1 = yy3Var;
            hn0 a9 = this.c0.a(yy3Var);
            a9.q(pfe.i(f6cVar));
            yy3Var.setBlurredBackgroundDrawable(a9);
            nkf.a(this.k1);
            this.k1.setOnClickListener(new ip8(this, (byte) 8));
            this.i0.addView(this.k1, zdf.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            ws8 ws8Var = new ws8(this.H, f6cVar, this.f0);
            this.s5 = ws8Var;
            yy3 yy3Var2 = ws8Var.c;
            hn0 a10 = this.c0.a(yy3Var2);
            a10.q(pfe.i(f6cVar));
            yy3Var2.setBlurredBackgroundDrawable(a10);
            nkf.a(this.s5.c);
            this.s5.setVisibility(8);
            this.s5.setAlpha(0.0f);
            this.s5.setOnClose(new hp8(this, (byte) 13));
            this.i0.addView(this.s5, zdf.e(-1, -1, 119));
            this.s5.b.setOnClickListener(new ip8(this, (byte) 10));
            this.s5.setOnGalleryImage(new np8(this, (byte) 4));
            e7 e7Var = new e7((byte) 3, this.H, this);
            this.i1 = e7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            e7Var.setScaleType(scaleType);
            e7 e7Var2 = this.i1;
            iw7 iw7Var = new iw7(this.H);
            this.h1 = iw7Var;
            e7Var2.setImageDrawable(iw7Var);
            this.i1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            e7 e7Var3 = this.i1;
            hn0 a11 = this.c0.a(e7Var3);
            a11.q(pfe.i(null));
            a11.r(cm.M(4.0f));
            a11.s(cm.M(16.0f));
            e7Var3.setBackground(a11);
            nkf.a(this.i1);
            this.i0.addView(this.i1, zdf.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.i1.setOnClickListener(new ip8(this, (byte) 11));
            sl6 sl6Var = new sl6(this.i0.getContext());
            this.j1 = sl6Var;
            sl6Var.setOnClickListener(new ip8(this, (byte) 12));
            this.i0.addView(this.j1, zdf.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.i0.getContext();
            z zVar2 = this.k0;
            ls8 ls8Var5 = this.i0;
            yq8 yq8Var2 = new yq8(this, context, zVar2, ls8Var5, ls8Var5, f6cVar, this.f0, new hp8(this, (byte) 18));
            this.Y1 = yq8Var2;
            yq8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Y1.setOnTimerChange(new np8(this, (byte) 5));
            this.Y1.setAccount(this.X);
            this.Y1.setOnHeightUpdate(new np8(this, (byte) 6));
            this.Y1.setOnAddPhotoClick(new ip8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.I;
            z zVar3 = this.k0;
            ls8 ls8Var6 = this.i0;
            zq8 zq8Var2 = new zq8(this, contextThemeWrapper, zVar3, ls8Var6, ls8Var6, f6cVar, this.f0, new hp8(this, (byte) 18));
            this.Z1 = zq8Var2;
            zq8Var2.setBlurredBackgroundDrawableForMentions(this.c0);
            this.Z1.D(true, false);
            this.Z1.setOnTimerChange(new np8(this, (byte) 7));
            this.Z1.setAccount(this.X);
            this.Z1.setOnHeightUpdate(new np8(this, (byte) 8));
            this.Z1.setOnAddPhotoClick(new ip8(this, (byte) 14));
            ar8 ar8Var = new ar8(this, this.I);
            this.u5 = ar8Var;
            ar8Var.setVisibility(8);
            this.i0.addView(this.u5, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            dlb dlbVar2 = new dlb(this.I, f6cVar);
            this.r5 = dlbVar2;
            dlbVar2.setCurrentAccount(this.X);
            this.i0.addView(this.r5, ls8Var.indexOfChild(this.J) - 1, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            ds8 ds8Var = new ds8(this);
            this.v5 = ds8Var;
            ds8Var.setRad(18);
            this.v5.l();
            this.r5.setStickerCutOutBtn(this.v5);
            this.v5.setOnClickListener(new ip8(this, (byte) 15));
            this.v5.setCutOutState(false);
            this.i0.addView(this.v5, zdf.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.H);
            this.w5 = linearLayout2;
            linearLayout2.setOrientation(0);
            ds8 ds8Var2 = new ds8(this);
            this.x5 = ds8Var2;
            ds8Var2.v0 = true;
            ds8Var2.setRad(18);
            this.x5.setEraseState(false);
            this.x5.setOnClickListener(new ip8(this, (byte) 16));
            this.w5.addView(this.x5, zdf.o(-2, 36));
            this.w5.addView(new Space(this.H), zdf.o(12, -1));
            ds8 ds8Var3 = new ds8(this);
            this.y5 = ds8Var3;
            ds8Var3.v0 = true;
            ds8Var3.setRad(18);
            this.y5.setRestoreState(false);
            this.y5.setOnClickListener(new ip8(this, (byte) 17));
            this.w5.addView(this.y5, zdf.o(-2, 36));
            this.i0.addView(this.w5, zdf.e(-2, 36, 17));
            ds8 ds8Var4 = new ds8(this);
            this.z5 = ds8Var4;
            ds8Var4.setUndoState(false);
            this.z5.setRad(18);
            ds8 ds8Var5 = this.z5;
            ds8Var5.v0 = true;
            ds8Var5.setOnClickListener(new ip8(this, (byte) 18));
            this.i0.addView(this.z5, zdf.e(-2, 36, 17));
            ds8 ds8Var6 = new ds8(this);
            this.A5 = ds8Var6;
            ds8Var6.setOutlineState(false);
            this.A5.setRad(18);
            ds8 ds8Var7 = this.A5;
            ds8Var7.v0 = true;
            ds8Var7.setOnClickListener(new ip8(this, (byte) 19));
            this.i0.addView(this.A5, zdf.e(-2, 36, 17));
            f2(false, false);
            k2(false, false);
            la6 la6Var = new la6((byte) 12, this.H, this);
            this.b2 = la6Var;
            la6Var.addView(this.Y1, zdf.e(-1, -1, 83));
            this.i0.addView(this.b2, zdf.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.H);
            this.c2 = frameLayout2;
            frameLayout2.addView(this.Z1, zdf.e(-1, -1, 51));
            this.i0.addView(this.c2, zdf.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.H);
            this.U0 = frameLayout3;
            this.i0.addView(frameLayout3, zdf.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.H);
            this.V0 = frameLayout4;
            this.i0.addView(frameLayout4, zdf.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.H);
            this.d8 = textView6;
            textView6.setSingleLine(true);
            this.d8.setVisibility(8);
            this.d8.setText(on6.M0(2131752092, "ChooseCover"));
            this.d8.setGravity(1);
            this.d8.setTextSize(1, 14.0f);
            this.d8.setTextColor(-7566196);
            this.i0.addView(this.d8, zdf.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            ln3 ln3Var = new ln3(this, this.H, f6cVar);
            this.W0 = ln3Var;
            int M = cm.M(52.0f);
            int M2 = cm.M(38.0f);
            ln3Var.O = M;
            ln3Var.P = M2;
            ln3 ln3Var2 = this.W0;
            ln3Var2.w0 = true;
            hn0 a12 = this.c0.a(ln3Var2);
            a12.q(pfe.i(f6cVar));
            ln3Var2.setBlurredBackgroundDrawable(a12);
            this.i0.addView(this.W0, zdf.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.W0.setContentDescription(on6.M0(2131745238, "Send"));
            nkf.a(this.W0);
            this.W0.setOnClickListener(new ip8(this, (byte) 20));
            this.W0.setOnLongClickListener(new au(this, (byte) 11));
            tj5 tj5Var = new tj5(this.H);
            this.X0 = tj5Var;
            LinearLayout linearLayout3 = tj5Var.b;
            hn0 a13 = this.c0.a(linearLayout3);
            a13.q(pfe.i(f6cVar));
            a13.s(cm.M(18.0f));
            a13.r(cm.M(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.X0.c;
            hn0 a14 = this.c0.a(linearLayout4);
            a14.q(pfe.i(f6cVar));
            a14.s(cm.M(18.0f));
            a14.r(cm.M(7.0f));
            linearLayout4.setBackground(a14);
            this.X0.setVisibility(8);
            this.X0.b.setOnClickListener(new ip8(this, (byte) 21));
            this.X0.c.setOnClickListener(new ip8(this, (byte) 22));
            this.i0.addView(this.X0, zdf.e(-1, 56, 80));
            y6c y6cVar2 = new y6c((byte) 9, this.H, this);
            this.L0 = y6cVar2;
            y6cVar2.setOrientation(0);
            this.L0.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
            y6c y6cVar3 = this.L0;
            hn0 a15 = this.c0.a(y6cVar3);
            a15.q(pfe.i(f6cVar));
            a15.r(cm.M(2.0f));
            a15.s(cm.M(22.0f));
            y6cVar3.setBackground(a15);
            this.T0.addView(this.L0, zdf.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.H);
            this.d1 = imageView;
            imageView.setScaleType(scaleType);
            this.d1.setImageResource(2131231741);
            ImageView imageView2 = this.d1;
            int M3 = cm.M(4.0f);
            int M4 = cm.M(6.0f);
            imageView2.setBackground(j6c.T(cm.M(22.0f), 285212671, M3, M4, M3, M4));
            this.L0.addView(this.d1, zdf.o(48, 48));
            this.d1.setOnClickListener(new ip8(this, (byte) 23));
            this.d1.setContentDescription(on6.M0(2131751657, "CropImage"));
            ImageView imageView3 = new ImageView(this.H);
            this.f1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.f1.setImageResource(2131232296);
            ImageView imageView4 = this.f1;
            int M5 = cm.M(4.0f);
            int M6 = cm.M(6.0f);
            imageView4.setBackground(j6c.T(cm.M(22.0f), 285212671, M5, M6, M5, M6));
            this.L0.addView(this.f1, zdf.o(48, 48));
            this.f1.setOnClickListener(new ip8(this, (byte) 24));
            this.f1.setContentDescription(on6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.H);
            this.e1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.e1.setImageResource(2131231754);
            ImageView imageView6 = this.e1;
            int M7 = cm.M(4.0f);
            int M8 = cm.M(6.0f);
            imageView6.setBackground(j6c.T(cm.M(22.0f), 285212671, M7, M8, M7, M8));
            this.L0.addView(this.e1, zdf.o(48, 48));
            this.e1.setOnClickListener(new ip8(this, (byte) 25));
            this.e1.setContentDescription(on6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.H);
            this.c1 = imageView7;
            imageView7.setScaleType(scaleType);
            this.c1.setImageResource(2131231751);
            ImageView imageView8 = this.c1;
            int M9 = cm.M(4.0f);
            int M10 = cm.M(6.0f);
            imageView8.setBackground(j6c.T(cm.M(22.0f), 285212671, M9, M10, M9, M10));
            this.L0.addView(this.c1, zdf.o(48, 48));
            this.c1.setOnClickListener(new ip8(this, (byte) 26));
            this.c1.setContentDescription(on6.M0(2131754805, "AccDescrPhotoEditor"));
            vxc vxcVar = new vxc(this.H);
            this.n1 = vxcVar;
            vxcVar.setTag(1);
            vxc vxcVar2 = this.n1;
            int M11 = cm.M(4.0f);
            int M12 = cm.M(6.0f);
            vxcVar2.setBackground(j6c.T(cm.M(22.0f), 285212671, M11, M12, M11, M12));
            this.i8 = E1();
            this.n1.a(Math.min(this.o8, this.p8), this.u8 && this.j8 > 1, this.r);
            this.n1.setContentDescription(on6.M0(2131754730, "AccDescrVideoQuality"));
            this.L0.addView(this.n1, zdf.o(48, 48));
            this.n1.setOnClickListener(new k36(this, parentActivity, (byte) 25));
            ImageView imageView9 = new ImageView(this.H);
            this.g1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.g1.setImageResource(2131231768);
            ImageView imageView10 = this.g1;
            int M13 = cm.M(4.0f);
            int M14 = cm.M(6.0f);
            imageView10.setBackground(j6c.T(cm.M(22.0f), 285212671, M13, M14, M13, M14));
            this.L0.addView(this.g1, zdf.o(48, 48));
            this.g1.setOnClickListener(new ip8(this, (byte) 27));
            this.g1.setContentDescription(on6.M0(2131754806, "AccDescrPhotoAdjust"));
            ud2 ud2Var2 = new ud2(this.I, (byte) 3);
            this.Y0 = ud2Var2;
            ud2Var2.setBackgroundColor(-872415232);
            this.Y0.b();
            this.Y0.setVisibility(8);
            this.i0.addView(this.Y0, zdf.e(-1, 48, 83));
            ((TextView) this.Y0.d).setOnClickListener(new ip8(this, (byte) 28));
            ((TextView) this.Y0.b).setOnClickListener(new ip8(this, (byte) 29));
            TextView textView7 = new TextView(this.I);
            this.Z0 = textView7;
            textView7.setClickable(false);
            this.Z0.setVisibility(8);
            this.Z0.setTextSize(1, 14.0f);
            this.Z0.setTextColor(-1);
            this.Z0.setGravity(17);
            this.Z0.setBackgroundDrawable(j6c.b0(-12763843, 0));
            this.Z0.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
            this.Z0.setText(on6.L0(2131751655).toUpperCase());
            this.Z0.setTypeface(cm.o());
            this.Y0.addView(this.Z0, zdf.e(-2, -1, 49));
            this.Z0.setOnClickListener(new wp8(this, (byte) 0));
            l35 l35Var = new l35(this.i0.getContext(), this);
            this.t6 = l35Var;
            l35Var.v = false;
            this.u6 = true;
            l35Var.h = this;
            op8 op8Var2 = new op8(this);
            this.E4.o0(this.i0);
            ImageReceiver imageReceiver = this.E4;
            imageReceiver.n1 = (byte) 2;
            imageReceiver.N0 = true;
            imageReceiver.k1 = op8Var2;
            this.D4.o0(this.i0);
            ImageReceiver imageReceiver2 = this.D4;
            imageReceiver2.n1 = (byte) 2;
            imageReceiver2.N0 = true;
            imageReceiver2.k1 = op8Var2;
            this.F4.o0(this.i0);
            ImageReceiver imageReceiver3 = this.F4;
            imageReceiver3.n1 = (byte) 2;
            imageReceiver3.N0 = true;
            imageReceiver3.k1 = op8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.i0.getContext(), 2131232722);
            this.R0 = checkBox;
            checkBox.setDrawBackground(true);
            this.R0.setHasBorder(true);
            this.R0.setSize(34);
            this.R0.setCheckOffset(cm.M(1.0f));
            this.R0.c(x0(i10), -1);
            this.R0.setVisibility(8);
            this.i0.addView(this.R0, zdf.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.R0.getLayoutParams()).topMargin += cm.m;
            }
            this.R0.setOnClickListener(new wp8(this, (byte) 1));
            CounterView counterView = new CounterView(this.H);
            this.S0 = counterView;
            this.i0.addView(counterView, zdf.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.S0.getLayoutParams()).topMargin += cm.m;
            }
            this.S0.setOnClickListener(new wp8(this, (byte) 2));
            us8 us8Var = new us8(this.H);
            this.s1 = us8Var;
            us8Var.setVisibility(8);
            this.s1.setAlpha(0.0f);
            this.s1.setLayoutManager(new zs((byte) 11, 0, true));
            us8 us8Var2 = this.s1;
            w92 w92Var = new w92(this, this.H, (byte) 12);
            this.t1 = w92Var;
            us8Var2.setAdapter(w92Var);
            this.i0.addView(this.s1, zdf.e(-1, 103, 51));
            this.s1.setOnItemClickListener(new qo4(this, (byte) 20));
            UndoView undoView = new UndoView(this.I, null, false, f6cVar);
            this.r1 = undoView;
            undoView.setAdditionalTranslationY(cm.M(112.0f));
            this.r1.h(-115203550, -1);
            this.i0.addView(this.r1, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (cm.D1()) {
                View view4 = new View(this.I);
                this.W3 = view4;
                view4.setContentDescription(on6.M0(2131754925, "AccActionPlay"));
                this.W3.setFocusable(true);
                this.W3.setOnClickListener(new wp8(this, (byte) 3));
                this.i0.addView(this.W3, zdf.e(64, 64, 17));
            }
            m7c.R(this.r0, b6c.e(x0(i11), 6.0f), m7c.M(i11), m7c.e(i11), f6cVar);
            m7c.X(this.r0, i12, f6cVar);
            tq8 tq8Var = this.U;
            tq8Var.j0 = true;
            tq8Var.h0 = false;
            v4c m = tq8Var.m(this.k0.getContext());
            cm.E2(m);
            this.i0.addView(m);
            this.U.Q(this.i0);
            this.U.P();
            this.a.a(false, false);
            return;
        }
        G2();
    }

    public final boolean T2() {
        dz5 dz5Var = this.s2;
        if (dz5Var != null && dz5Var.d && !dz5Var.e) {
            return true;
        }
        return false;
    }

    public final void U(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.c cVar) {
        float f;
        this.E7 = document;
        this.D7 = document2;
        this.F7 = z;
        this.G7 = false;
        this.H7 = cVar;
        this.d6 = 0.0f;
        this.h6 = 0.0f;
        if (this.r5 != null) {
            ds8 ds8Var = this.A5;
            if (ds8Var != null) {
                ds8Var.m(false, false);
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
                        TLRPC.TL_messages_stickerSet n0 = l47.d0(i).n0(documentAttribute.stickerset, true);
                        if (n0 != null && n0.packs != null) {
                            for (int i3 = 0; i3 < n0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = n0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && m14.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && m14.g(documentAttribute.alt) != null) {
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
        ds8 ds8Var2 = this.v5;
        if (ds8Var2 != null) {
            ds8Var2.setCutOutState(false);
        }
        k2(true, false);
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
        if (this.g2 != 11) {
            int i = this.R4;
            if (i >= 0 && i < this.j7.size()) {
                ps8 ps8Var = this.d;
                if (ps8Var != null && !ps8Var.O()) {
                    return true;
                }
                Object obj = this.j7.get(this.R4);
                if (obj instanceof p07) {
                    return ((p07) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void U1(d42 d42Var) {
        this.e2 = d42Var;
        ae6 ae6Var = this.f2;
        if (ae6Var != null) {
            ae6Var.a();
            this.f2 = null;
        }
        if (d42Var != null) {
            lwc lwcVar = d42Var.V;
            lwc lwcVar2 = lwcVar;
            if (lwcVar == null) {
                Window window = d42Var.getWindow();
                ?? obj = new Object();
                obj.c = new emd(new WeakReference(window), (byte) 1);
                d42Var.V = obj;
                lwcVar2 = obj;
            }
            this.f2 = new ae6(lwcVar2);
        }
    }

    public final void V() {
        zt8 zt8Var = this.Z8;
        if (zt8Var != null && zt8Var.f()) {
            return;
        }
        this.Z8 = vg3.c().h(this.h9);
    }

    public final boolean V0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void V1() {
        zw1 zw1Var;
        TLRPC.Chat chat;
        ps8 ps8Var = this.d;
        if (ps8Var != null) {
            if (ps8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.R4)) {
                if (this.n && (zw1Var = this.n4) != null && (chat = zw1Var.e) != null && !dg2.N(chat) && chat.slowmode_enabled) {
                    ek.K(this.H, on6.M0(2131744908, "Slowmode"), on6.M0(2131744901, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.R4, k0());
            boolean w = this.d.w(this.R4);
            this.R0.b(w, true);
            if (D >= 0) {
                w92 w92Var = this.t1;
                if (w) {
                    w92Var.i(D);
                    this.s1.E0(D);
                } else {
                    w92Var.s(D);
                    if (D == 0) {
                        this.t1.g(0);
                    }
                }
            }
            O2();
        }
    }

    public final void W0() {
        WindowManager.LayoutParams layoutParams = this.h0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        this.k0.setFocusable(true);
        this.i0.setFocusable(true);
    }

    public final void W1() {
        float p = this.E4.p();
        float n = this.E4.n();
        if (p != 0.0f && n != 0.0f) {
            float h0 = h0(this.w4);
            float f0 = f0();
            float min = Math.min(f0 / n, h0 / p);
            float max = Math.max(h0 / ((int) (p * min)), f0 / ((int) (n * min)));
            this.c6 = max;
            I2(max);
        }
    }

    public final void X0(String str, String str2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z) {
        boolean z2;
        int i;
        Bitmap.CompressFormat d0 = d0();
        if (bitmap == null) {
            try {
                bitmap = BitmapFactory.decodeFile(str2);
                z2 = true;
            } catch (Throwable th) {
                pj4.g(th, true);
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
        createBitmap.compress(d0, i, fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void X1(CharSequence charSequence) {
        os8 os8Var = this.Q;
        this.h4 = (String) charSequence;
        os8Var.c(charSequence);
        t2(true, false);
    }

    public final int Y(int i) {
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return 0;
                }
            } else if (i != 5 && i != 4 && i != 3) {
                return cm.M(14.0f);
            } else {
                return 0;
            }
        }
        return cm.M(16.0f);
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Y0(boolean):void");
    }

    public final void Y1(boolean z, boolean z2) {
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
                ofFloat.addUpdateListener(new fp8(this, (byte) 0));
                ofFloat.addListener(new or8(this, z, (byte) 0));
                this.n3 = ofFloat;
                ofFloat.start();
            } else {
                vs8 vs8Var = this.l3;
                if (!z) {
                    i = 8;
                }
                vs8Var.setVisibility(i);
                vs8 vs8Var2 = this.l3;
                if (z) {
                    f = 1.0f;
                }
                vs8Var2.setAlpha(f);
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

    public final int Z(int i) {
        int M;
        int i2 = 0;
        if (i >= 0) {
            if (i != 1 && (i != 0 || this.g2 != 1)) {
                if (i == 3 && this.P1 != null) {
                    int M2 = cm.M(8.0f);
                    if (!this.s) {
                        i2 = cm.m;
                    }
                    return this.P1.getAdditionalTop() + M2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    M = cm.M(14.0f);
                    if (!this.s) {
                        i2 = cm.m;
                    }
                }
            } else {
                M = cm.M(16.0f);
                if (!this.s) {
                    i2 = cm.m;
                }
            }
            return M + i2;
        }
        return 0;
    }

    public final void Z0(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(android.graphics.Canvas):void");
    }

    public final boolean Z1(int i) {
        ms8 ms8Var = this.m7;
        if (ms8Var != null) {
            if (ms8Var.a(i) || this.m7.e(i)) {
                boolean z = hwa.a;
                if (fk6.e(1024)) {
                    File b = this.m7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (hwa.w0 && (this.m7.d(i) instanceof TLRPC.Document)) {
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

    public final int a0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.a0(boolean):int");
    }

    public final void a1() {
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
            d42 d42Var = this.e2;
            if (d42Var != null) {
                jz jzVar = d42Var.b;
                jzVar.setScaleX(1.0f);
                jzVar.setScaleY(1.0f);
            }
        }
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
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, uo.g, 0.0f, 1.0f));
        this.r6.setInterpolator(this.v6);
        this.r6.setDuration(250L);
        this.r6.addListener(new gr8(this, (byte) 7));
        this.r6.start();
    }

    public final ClippingImageView[] b0(qs8 qs8Var) {
        int i;
        if (!cm.R1() && qs8Var != null && qs8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.l0;
        if (i != 0) {
            aya ayaVar = qs8Var.m;
            clippingImageViewArr[1] = ayaVar;
            ayaVar.setAdditionalTranslationY(qs8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void b1(ClickableSpan clickableSpan, TextView textView) {
        if (textView != null && (clickableSpan instanceof URLSpan)) {
            String url = ((URLSpan) clickableSpan).getURL();
            if (url.startsWith("video")) {
                if (this.J2 != null && this.V4 != null) {
                    int intValue = Utilities.z(url).intValue();
                    if (this.J2.U() == -9223372036854775807L) {
                        this.d3 = intValue / ((float) this.V4.M0());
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
                    bp3 bp3Var = new bp3(null);
                    bp3Var.s2 = url;
                    ((LaunchActivity) this.H).u0(bp3Var, false, true);
                    A(false, false);
                    return;
                }
                return;
            } else if (this.n4 != null && ((clickableSpan instanceof frc) || cm.G3(url))) {
                ek.n0(this.n4, url, true, true);
                return;
            } else {
                clickableSpan.onClick(textView);
                return;
            }
        }
        clickableSpan.onClick(textView);
    }

    public final void b2(AlertDialog$Builder alertDialog$Builder) {
        if (this.H != null) {
            try {
                ee eeVar = this.T1;
                if (eeVar != null) {
                    eeVar.dismiss();
                    this.T1 = null;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            try {
                ee o = alertDialog$Builder.o();
                this.T1 = o;
                o.setCanceledOnTouchOutside(true);
                this.T1.setOnDismissListener(new rp8(this, (byte) 0));
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void c() {
        int i;
        boolean z;
        TLRPC.EncryptedChat encryptedChat;
        if (V0() && this.d != null && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            CharSequence text = c0().getText();
            CharSequence[] charSequenceArr = {text};
            if (this.z7 && !TextUtils.equals(this.A7, text) && this.d.S(this.R4) != 0 && this.d.G() > 0) {
                this.z7 = false;
            }
            l47 d0 = l47.d0(this.X);
            zw1 zw1Var = this.n4;
            if (zw1Var != null && ((encryptedChat = zw1Var.h) == null || cm.Y0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Y = d0.Y(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.A7 = charSequence;
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                p07Var.a = charSequence;
                p07Var.n = Y;
            } else if (obj instanceof t07) {
                t07 t07Var = (t07) obj;
                t07Var.I = charSequence;
                t07Var.n = Y;
            }
            if (text.length() != 0 && !this.d.w(this.R4)) {
                V1();
            }
            ps8 ps8Var = this.d;
            if (ps8Var != null) {
                ps8Var.f(text);
            }
        }
    }

    public final yd1 c0() {
        ps8 ps8Var = this.d;
        if (ps8Var != null && ps8Var.z()) {
            return this.Z1;
        }
        return this.Y1;
    }

    public final void c1(qs8 qs8Var) {
        if (this.y2) {
            w1(true);
        }
        ug7 ug7Var = this.V4;
        if (ug7Var != null && !ug7Var.P) {
            kj4.H(this.X).g(this.V4.F0());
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
            Y1(false, false);
        }
        tr8 tr8Var = this.X1;
        if (tr8Var != null) {
            tr8Var.scrollTo(0, 0);
        }
        this.g2 = 0;
        this.h2 = false;
        this.i2 = false;
        this.j2 = false;
        this.l2 = false;
        sy5 sy5Var = this.l5;
        if (sy5Var != null) {
            sy5Var.a();
            this.l5 = null;
        }
        this.e2 = null;
        ae6 ae6Var = this.f2;
        if (ae6Var != null) {
            ae6Var.a();
            this.f2 = null;
        }
        gn gnVar = this.n2;
        if (gnVar != null) {
            gnVar.w(this.i0);
            this.n2 = null;
        }
        for (int i = 0; i < 3; i++) {
            uq8 uq8Var = this.a1[i];
            if (uq8Var != null) {
                uq8Var.d(-1, false, true);
            }
        }
        x1(0);
        vq8 vq8Var = this.c8;
        if (vq8Var != null) {
            vq8Var.a();
        }
        this.r1.d(0, false);
        this.E4.f0(null);
        this.H4.a();
        this.D4.f0(null);
        this.G4.a();
        this.F4.f0(null);
        this.I4.a();
        this.i0.post(new kp8(this, qs8Var, (byte) 0));
        ps8 ps8Var = this.d;
        if (ps8Var != null) {
            ps8Var.F();
        }
        ap5 ap5Var = this.p1;
        ap5Var.d.clear();
        ap5Var.e.clear();
        ap5Var.c.clear();
        ps8 ps8Var2 = this.d;
        if (ps8Var2 != null) {
            ps8Var2.C();
        }
        this.d = null;
        this.t1.f();
        this.m7 = null;
        this.u4 = false;
        this.y8 = 0.0f;
        this.z8 = 1.0f;
        if (qs8Var != null) {
            qs8Var.a.u0(true, true);
        }
        zw1 zw1Var = this.n4;
        if (zw1Var != null) {
            zw1Var.getFragmentView().invalidate();
        }
        Bitmap bitmap = this.Q4;
        if (bitmap != null) {
            bitmap.recycle();
            this.Q4 = null;
        }
    }

    public final boolean c2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.o4;
        if ((eVar instanceof zw1) && dg2.V(((zw1) eVar).e)) {
            w41 f = new d51(frameLayout, this.z2).f(ep7.s1(this.X).q4.r1.f(), new xp8(this, (byte) 3));
            f.w = new xp8(this, (byte) 4);
            this.w7 = f.j();
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.s73 r31, defpackage.h07 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, s73, h07):void");
    }

    public final Bitmap.CompressFormat d0() {
        if (this.g2 == 11) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public final void d1(defpackage.ug7 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.qy5 r24, defpackage.qy5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.qs8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d1(ug7, org.telegram.tgnet.TLRPC$FileLocation, qy5, qy5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, qs8):void");
    }

    public final void d2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.z2, this.H);
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, "OK"), null);
        ug7 ug7Var = this.V4;
        if (ug7Var != null && ug7.Q4(ug7Var.k) && kj4.H(this.V4.K1).U(this.e5[0])) {
            eeVar.X = on6.M0(2131746810, null);
        } else {
            eeVar.X = on6.M0(2131746824, null);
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

    public final int e0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (cm.n - this.w2.bottom) + cm.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.g2 != 1 && !z2) {
                measuredHeight += cm.m;
            }
        } else {
            measuredHeight = this.i0.getMeasuredHeight();
        }
        if ((i == 0 && this.g2 == 1) || i == 1) {
            additionalTop = cm.M(144.0f);
        } else if (i == 2) {
            additionalTop = cm.M(214.0f);
        } else if (i == 3) {
            additionalTop = this.P1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.P1.getAdditionalBottom() + cm.M(48.0f);
        } else {
            return measuredHeight;
        }
        return measuredHeight - additionalTop;
    }

    public final void e1() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        boolean z;
        if (this.H != null && this.o2) {
            try {
                ug7 ug7Var = this.V4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (ug7Var != null) {
                    boolean Q4 = ug7.Q4(ug7Var.k);
                    if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                        File file2 = new File(this.V4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        kj4.H(this.X);
                        file = kj4.O(this.V4.k, false, true);
                    }
                    z2 = Q4;
                } else if (this.c5 != null) {
                    kj4.H(this.X);
                    qy5 qy5Var = this.c5;
                    if (qy5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = qy5Var.f;
                    }
                    String n0 = n0(qy5Var);
                    if (this.B5 == 0 && !this.D5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File L = kj4.L(tL_fileLocationToBeDeprecated, n0, z, true);
                    if (L != null && L.exists()) {
                        file = L;
                    } else {
                        kj4.H(this.X);
                        qy5 qy5Var2 = this.c5;
                        if (qy5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = qy5Var2.f;
                        }
                        file = kj4.L(tL_fileLocationToBeDeprecated2, n0(qy5Var2), false, true);
                    }
                } else {
                    ms8 ms8Var = this.m7;
                    if (ms8Var != null) {
                        file = ms8Var.b(this.R4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(kj4.A(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        ug7 ug7Var2 = this.V4;
                        if (ug7Var2 != null) {
                            intent.setType(ug7Var2.u1());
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
                    this.H.startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, "ShareFile")), 500);
                    return;
                }
                d2();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void e2(final yd1 yd1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        ps8 ps8Var = this.d;
        if (ps8Var != null && ps8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float M = cm.M(f);
        float f3 = 1.0f;
        if (yd1Var == this.Z1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = M * f2;
        Integer num = null;
        if (!z2) {
            yd1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            yd1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            yd1Var.setTranslationY(f4);
            float alpha = this.T0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            yd1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (yd1Var.getTag() == null) {
                if (yd1Var.getVisibility() != 0) {
                    yd1Var.setVisibility(0);
                    yd1Var.setAlpha(this.T0.getAlpha());
                    yd1Var.setTranslationY(f4);
                }
                yd1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        yd1 yd1Var2 = yd1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.i9;
                                float alpha2 = photoViewer.T0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                yd1Var2.setAlpha(alpha2 * animatedFraction);
                                if (yd1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout = photoViewer.b8;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                float alpha3 = photoViewer.T0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                yd1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (yd1Var2 == photoViewer.Y1) {
                                    FrameLayout frameLayout2 = photoViewer.b8;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                    photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(i83.h).start();
            }
        } else if (yd1Var.getTag() != null) {
            yd1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    yd1 yd1Var2 = yd1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.i9;
                            float alpha2 = photoViewer.T0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            yd1Var2.setAlpha(alpha2 * animatedFraction);
                            if (yd1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout = photoViewer.b8;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            float alpha3 = photoViewer.T0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            yd1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (yd1Var2 == photoViewer.Y1) {
                                FrameLayout frameLayout2 = photoViewer.b8;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                }
                                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-y40.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(i83.h).withEndAction(new vd1(yd1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        yd1Var.setTag(num);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    public final int f0() {
        return e0(this.w4, false);
    }

    public final boolean f1(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f1(android.view.MotionEvent):boolean");
    }

    public final void f2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        ps8 ps8Var = this.d;
        boolean z5 = false;
        if (ps8Var != null && ps8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yq8 yq8Var = this.Y1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        e2(yq8Var, z4, z2, this.I7);
        zq8 zq8Var = this.Z1;
        if (z && z3) {
            z5 = true;
        }
        e2(zq8Var, z5, z2, this.J7);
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
        h07 h07Var;
        if (this.r6 != null) {
            f5 = cm.U1(0.0f, this.i6, this.n6);
            f = cm.U1(this.c6, this.g6, this.n6);
            f2 = cm.U1(this.d6, this.h6, this.n6);
            f3 = cm.U1(this.a6, this.f6, this.n6);
            f4 = cm.U1(this.Z5, this.e6, this.n6);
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
        s73 s73Var = this.H1;
        int i = s73Var.i;
        if (i == 90 || i == 270) {
            n = p;
            p = n;
        }
        float f16 = s73Var.j;
        float f17 = s73Var.k;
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
        is8 is8Var = this.Z4;
        if (i2 != 1 && ((this.w4 != 1 || this.q6 == 0) && is8Var.c != null)) {
            float f25 = f21 * f24;
            float f26 = f23 * f24;
            if (f12 * f14 > f13) {
                f12 = f15;
            }
            float z = nk4.z((f11 * f12) / f20, f25, 0.0f, f25);
            float z2 = nk4.z((f14 * f12) / f20, f26, 0.0f, f26);
            canvas.clipRect((-z) / 2.0f, (-z2) / 2.0f, z / 2.0f, z2 / 2.0f);
        }
        if (this.g2 == 1 || s73Var.a) {
            TextureView textureView = this.F2;
            if (textureView != null) {
                h07 h07Var2 = is8Var.c;
                if (h07Var2 != null && h07Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                ks8 ks8Var = this.I2;
                if (ks8Var != null) {
                    ks8Var.setScaleX(this.F2.getScaleX());
                }
            }
            h07 h07Var3 = is8Var.c;
            if (h07Var3 != null) {
                f6 = h07Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float z3 = ((f24 / min) / nk4.z(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(s73Var.d * f7, s73Var.e * f7);
            canvas.scale(z3, z3);
            canvas.translate(cyb.C(s73Var.b, f18, min, f7), cyb.C(s73Var.c, f19, min, f7));
            float f27 = s73Var.g + i;
            if (f27 > 180.0f) {
                f27 -= 360.0f;
            }
            canvas.rotate(f27);
        }
        if (!this.j7.isEmpty() && (h07Var = is8Var.c) != null && h07Var.l) {
            f9 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f9 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f9 - (2.0f * f5), f9);
            canvas.skew(0.0f, nk4.h(f9, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return h0(this.w4);
    }

    public final void g1() {
        Activity activity;
        if (!cm.I1(this.H)) {
            if (!cm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.H) == null || !activity.isInMultiWindowMode())) {
                if (this.J2 != null) {
                    if (!this.S3) {
                        return;
                    }
                } else {
                    yr8 yr8Var = this.j0;
                    if (yr8Var == null || !yr8Var.y || !yr8Var.K) {
                        return;
                    }
                }
                p1();
                return;
            }
            pj4.b("PhotoViewer: onStop in multi-window mode, keep playing");
        }
    }

    public final void g2(boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.g2(boolean, boolean):void");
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

    public final int h0(int i) {
        int M;
        int width = this.i0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.g2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                M = cm.M(28.0f);
                return width - M;
            } else {
                return width;
            }
        }
        M = cm.M(32.0f);
        return width - M;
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
            iq0 iq0Var = this.T0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.Y1.getEditTextHeight() + iq0Var.getHeight();
            if (this.v1) {
                i = cm.M(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(iq0Var, property, 0.0f, editTextHeight + i);
            iq0 iq0Var2 = this.T0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iq0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.W0, property, 0.0f, cm.M(158.0f));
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
            rs8 rs8Var = this.Y7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rs8Var, property3, 0.0f, cm.M(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.Z7, property3, 0.0f, cm.M(166.0f));
            View view4 = this.n0;
            Property property4 = View.ALPHA;
            if (this.U4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.e8.addListener(new or8(this, z, (byte) 3));
        this.e8.setDuration(200L);
        this.e8.setInterpolator(cm.G);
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

    public final boolean i(MotionEvent motionEvent) {
        boolean z;
        yr8 yr8Var;
        if (this.J2 != null || ((yr8Var = this.j0) != null && yr8Var.y)) {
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
            i = cm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.G1.getMeasuredHeight() - cm.M(64.0f);
        float min = Math.min(this.G1.getMeasuredWidth(), measuredHeight - i) - (cm.M(16.0f) << 1);
        return Math.max(min / p, min / n);
    }

    public final void i1() {
        final File file;
        final ug7 ug7Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!j()) {
            return;
        }
        ug7 ug7Var2 = this.V4;
        File file2 = null;
        if (ug7Var2 != null) {
            if (ug7Var2.t() && !this.V4.Z2()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.V4.T3()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean Q4 = ug7.Q4(this.V4.k);
            if (!TextUtils.isEmpty(this.V4.k.attachPath)) {
                File file3 = new File(this.V4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                kj4.H(this.X);
                file2 = kj4.O(this.V4.k, false, true);
            }
            ug7Var = ug7Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = Q4;
        } else {
            file = null;
            ug7Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.l7 = new a0(this, this.R4, new ArrayList(this.a7), this.d);
            cs8 cs8Var = new cs8();
            cs8Var.c = false;
            u2(false, true, cs8Var);
            cm.g3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    o30 o30Var;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair M0 = cm.M0(file4);
                    int i = photoViewer.Y3;
                    photoViewer.Y3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) M0.first).intValue();
                    }
                    p07 p07Var = new p07(i, absolutePath, intValue, z6, 0, 0);
                    p07Var.m(M0);
                    photoViewer.g2 = 2;
                    photoViewer.y2 = false;
                    photoViewer.d = new xr8(photoViewer, photoViewer.d, ug7Var, p07Var, z2, z3);
                    photoViewer.t1.f();
                    if (photoViewer.W6 == null) {
                        photoViewer.W6 = VelocityTracker.obtain();
                    }
                    photoViewer.L7 = (byte) 3;
                    photoViewer.A2(false, false);
                    photoViewer.t2(true, false);
                    zw1 zw1Var = photoViewer.n4;
                    if (zw1Var != null && zw1Var.d0 != null && zw1Var.b8()) {
                        photoViewer.n4.d0.V();
                    } else {
                        photoViewer.W0();
                    }
                    photoViewer.P0.setAlpha(255);
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.d1(null, null, null, null, null, null, Collections.singletonList(p07Var), 0, null);
                    iq0 iq0Var = photoViewer.T0;
                    float f3 = 96.0f;
                    if (photoViewer.v1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    iq0Var.setTranslationY(cm.M(f));
                    ln3 ln3Var = photoViewer.W0;
                    if (photoViewer.v1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    ln3Var.setTranslationY(cm.M(f2));
                    photoViewer.J.setTranslationY(-o30Var.getHeight());
                    hs8 hs8Var = photoViewer.U1;
                    if (photoViewer.v1) {
                        f3 = 154.0f;
                    }
                    hs8Var.setTranslationY(cm.M(f3));
                    photoViewer.F();
                    photoViewer.q2();
                    photoViewer.L7 = (byte) 0;
                }
            }, cs8Var.a);
            return;
        }
        d2();
    }

    public final void i2() {
        long a;
        if (this.H != null) {
            zw1 zw1Var = this.n4;
            if (zw1Var != null) {
                a = zw1Var.a();
            } else {
                ps8 ps8Var = this.d;
                if (ps8Var != null) {
                    a = ps8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            ek.H(this.H, j, -1L, 0, false, new op8(this), null, new bk(-1, -14342875, 520093695, -1, -115203550, 620756991, j6c.v0(null, j6c.Bi, false), j6c.v0(null, j6c.xi, false), j6c.v0(null, j6c.zi, false)), null);
        }
    }

    public final boolean j() {
        zw1 zw1Var = this.n4;
        if (zw1Var != null) {
            if (zw1Var.f == null) {
                TLRPC.Chat chat = zw1Var.e;
                if (chat != null && !dg2.r0(chat)) {
                    if (dg2.p(this.n4.e) || dg2.u(this.n4.e)) {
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

    public final defpackage.dl2 j0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.j0():dl2");
    }

    public final void j1(ArrayList arrayList, int i, mf8 mf8Var) {
        m1(null, null, null, null, null, arrayList, null, i, mf8Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void j2(ArrayList arrayList) {
        boolean z;
        Integer num;
        b0d b0dVar;
        ug7 ug7Var;
        boolean z2;
        ls8 ls8Var = this.i0;
        this.h0.softInputMode = 48;
        try {
            ((WindowManager) this.H.getSystemService("window")).updateViewLayout(this.k0, this.h0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        zw1 zw1Var = this.n4;
        if (zw1Var != null && zw1Var.d0 != null && zw1Var.getFragmentView() != null) {
            ot1 ot1Var = this.n4.d0;
            if (ot1Var.r3) {
                ot1Var.j2();
                z2 = true;
            } else {
                z2 = false;
            }
            cm.j3(this.n4.getParentActivity(), this.c);
            this.n4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (b0dVar = this.J2) != null && b0dVar.S() > 1500 && (ug7Var = this.V4) != null && ug7.Q4(ug7Var.k)) {
            num = Integer.valueOf((int) (this.J2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            ug7 ug7Var2 = (ug7) arrayList.get(0);
            String K = dg2.K(ep7.s1(this.X).M0(Long.valueOf(-ug7.B0(ug7Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                ny6.v(sb, ep7.s1(this.X).S2, "/", K, "/");
                sb.append(ug7Var2.f1());
                str = sb.toString();
            }
        }
        dr8 dr8Var = new dr8(this, this.H, this.n4, arrayList, str, num, ls8Var, z);
        dr8Var.q0(false);
        dr8Var.getWindow().setSoftInputMode(48);
        cm.g3(new ik8(this, dr8Var, (byte) 5), 250L);
        dr8Var.show();
    }

    public final void k() {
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
        tn8 tn8Var = this.G1;
        if (tn8Var != null && (animatorSet = tn8Var.s) != null) {
            animatorSet.cancel();
            tn8Var.s = null;
            tn8Var.f = false;
        }
    }

    public final defpackage.byc k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():byc");
    }

    public final void k1(TLRPC.FileLocation fileLocation, qy5 qy5Var, js8 js8Var) {
        m1(null, fileLocation, qy5Var, null, null, null, null, 0, js8Var, null, 0L, 0L, 0L, true, null, null);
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
        dlb dlbVar = this.r5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            dlbVar.animate().setListener(null).cancel();
            dlb dlbVar2 = this.r5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dlbVar2.setVisibility(i2);
            this.r5.setAlpha(this.T0.getAlpha());
            this.u5.animate().setListener(null).cancel();
            ar8 ar8Var = this.u5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ar8Var.setVisibility(i3);
            ar8 ar8Var2 = this.u5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ar8Var2.setAlpha(f3);
        } else if (z) {
            if (dlbVar.getTag() == null) {
                this.r5.animate().setListener(null).cancel();
                this.u5.animate().setListener(null).cancel();
                if (this.r5.getVisibility() != 0) {
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                    this.u5.setVisibility(0);
                    this.u5.animate().alpha(1.0f).start();
                }
            }
        } else if (dlbVar.getTag() != null) {
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new ro4(this.r5)).start();
            this.u5.animate().setListener(null).cancel();
            this.u5.animate().alpha(0.0f).setListener(new ro4(this.u5)).start();
        }
        dlb dlbVar3 = this.r5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        dlbVar3.setTag(num);
        if (z && this.v5.r0 != 1 && !this.F7) {
            z3 = true;
        } else {
            z3 = false;
        }
        ds8 ds8Var = this.v5;
        if (!z2) {
            ds8Var.animate().setListener(null).cancel();
            ds8 ds8Var2 = this.v5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            ds8Var2.setVisibility(i);
            ds8 ds8Var3 = this.v5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ds8Var3.setAlpha(f2);
        } else if (z3) {
            if (ds8Var.getTag() == null) {
                this.v5.animate().setListener(null).cancel();
                if (this.v5.getVisibility() != 0) {
                    this.v5.setVisibility(0);
                }
                this.v5.animate().alpha(1.0f).start();
            }
        } else if (ds8Var.getTag() != null) {
            this.v5.animate().setListener(null).cancel();
            this.v5.animate().alpha(0.0f).setListener(new ro4(this.v5)).start();
        }
        ds8 ds8Var4 = this.v5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        ds8Var4.setTag(num2);
        if (z && this.v5.r0 == 1 && !this.F7) {
            z4 = true;
        } else {
            z4 = false;
        }
        g2(z4, z2);
        dlb dlbVar4 = this.r5;
        if (z && this.v5.r0 == 1 && this.A5.x0 && !this.x5.x0 && !this.y5.x0) {
            z5 = true;
        } else {
            z5 = false;
        }
        dlbVar4.setOutlineVisible(z5);
        if (!z || this.v5.r0 != 1 || this.x5.x0 || this.y5.x0) {
            z6 = false;
        }
        ds8 ds8Var5 = this.A5;
        if (!z2) {
            ds8Var5.animate().setListener(null).cancel();
            ds8 ds8Var6 = this.A5;
            if (z6) {
                i4 = 0;
            }
            ds8Var6.setVisibility(i4);
            ds8 ds8Var7 = this.A5;
            if (z6) {
                f4 = 1.0f;
            }
            ds8Var7.setAlpha(f4);
            ds8 ds8Var8 = this.A5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            ds8Var8.setScaleX(f);
            ds8 ds8Var9 = this.A5;
            if (!z6) {
                f5 = 0.8f;
            }
            ds8Var9.setScaleY(f5);
        } else if (z6) {
            if (ds8Var5.getTag() == null) {
                this.A5.animate().setListener(null).cancel();
                if (this.A5.getVisibility() != 0) {
                    this.A5.setVisibility(0);
                }
                wz8.u(this.A5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), i83.h, 400L);
            }
        } else if (ds8Var5.getTag() != null) {
            this.A5.animate().setListener(null).cancel();
            wz8.u(this.A5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new ro4(this.A5)), i83.h, 400L);
        }
        ds8 ds8Var10 = this.A5;
        if (!z6) {
            num3 = null;
        }
        ds8Var10.setTag(num3);
    }

    public final void l() {
        if (this.g2 == 11) {
            ds8 ds8Var = this.v5;
            if (ds8Var.r0 == 2) {
                ds8Var.setCutOutState(true);
                g2(true, true);
                this.r5.g();
                this.i0.invalidate();
            }
        }
    }

    public final long l0() {
        yr8 yr8Var = this.j0;
        if (yr8Var != null && yr8Var.y) {
            return yr8Var.getCurrentPosition();
        }
        b0d b0dVar = this.J2;
        if (b0dVar == null) {
            return 0L;
        }
        return b0dVar.S();
    }

    public final boolean l1(ug7 ug7Var, zw1 zw1Var, long j, long j2, long j3, js8 js8Var) {
        return m1(ug7Var, null, null, null, null, null, null, 0, js8Var, zw1Var, j, j2, j3, true, null, null);
    }

    public final void l2(boolean z) {
        Integer num;
        float f;
        float f2;
        yr8 yr8Var;
        Object tag = this.v3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.v3.s && ((yr8Var = this.j0) == null || !yr8Var.y || yr8Var.w.isEmpty())) {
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
        jr8 jr8Var = this.v3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        jr8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w3 = animatorSet2;
        jr8 jr8Var2 = this.v3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jr8Var2, property, f);
        jr8 jr8Var3 = this.v3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jr8Var3, property2, f2);
        jr8 jr8Var4 = this.v3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(jr8Var4, property3, f4);
        jr8 jr8Var5 = this.v3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = cm.M(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(jr8Var5, property4, f3));
        this.w3.setDuration(380L);
        this.w3.setInterpolator(i83.h);
        this.w3.addListener(new gr8(this, (byte) 1));
        this.w3.start();
    }

    public final void m() {
        Runnable runnable = this.L2;
        if (runnable != null) {
            cm.r(runnable);
            this.L2 = null;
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
                jArr[0] = ((dfa) arrayList.get(i)).b.size;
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
            return ((qy5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.a7;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        ug7 ug7Var = (ug7) arrayList5.get(i);
        TLRPC.Message message = ug7Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize x = kj4.x(ug7Var.p0, cm.a1(false), false, null, false);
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
            TLRPC.MessageMedia messageMedia = ug7Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 90, false, null, false);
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
                    TLRPC.PhotoSize x3 = kj4.x(photo.sizes, cm.a1(false), false, null, true);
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
            } else if (((ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) && ug7.o1(ug7Var.k).photo != null) || ((ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(ug7Var.k).webpage != null)) {
                TLRPC.PhotoSize x4 = kj4.x(ug7Var.p0, cm.a1(true), false, null, true);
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
            } else if (ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) ug7.o1(ug7Var.k)).photo;
            } else {
                if (ug7Var.F0() != null && ug7.b3(ug7Var.F0())) {
                    TLRPC.PhotoSize x5 = kj4.x(ug7Var.F0().thumbs, 90, false, null, false);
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

    public final boolean m1(ug7 ug7Var, TLRPC.FileLocation fileLocation, qy5 qy5Var, qy5 qy5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, ps8 ps8Var, zw1 zw1Var, long j, long j2, long j3, boolean z, ms8 ms8Var, Integer num) {
        TLRPC.Message message;
        ps8 ps8Var2;
        iv1 iv1Var;
        iv1 iv1Var2;
        iv1 iv1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.H != null && !photoViewer.e && ((ps8Var != null || !photoViewer.p()) && (ug7Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || qy5Var != null || ms8Var != null))) {
            qs8 M = ps8Var.M(ug7Var, fileLocation, i, true, false);
            WindowManager windowManager = (WindowManager) photoViewer.H.getSystemService("window");
            if (photoViewer.U5) {
                try {
                    windowManager.removeView(photoViewer.k0);
                    photoViewer.a1();
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = photoViewer.h0;
                layoutParams.type = 99;
                layoutParams.flags = -2147286784;
                if ((zw1Var != null && zw1Var.h != null) || ((photoViewer.B5 != 0 && ep7.s1(photoViewer.X).E2(photoViewer.B5)) || ((ug7Var != null && (ep7.s1(photoViewer.X).E2(ug7.B0(ug7Var.k)) || ((message = ug7Var.k) != null && message.noforwards))) || ((ug7Var != null && ug7Var.C2()) || photoViewer.M0(ms8Var))))) {
                    photoViewer.h0.flags |= 8192;
                    cm.i2();
                } else {
                    photoViewer.h0.flags &= -8193;
                    cm.i2();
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
                    findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vp(photoViewer, (byte) 2));
                }
                photoViewer.z7 = false;
                photoViewer.y2 = false;
                photoViewer.S = true;
                photoViewer.T = false;
                photoViewer.C3 = true;
                photoViewer.H2 = false;
                photoViewer.n4 = zw1Var;
                photoViewer.v4 = num != null;
                wq8 wq8Var = photoViewer.k1;
                if (wq8Var != null) {
                    wq8Var.setImage((Bitmap) null);
                }
                photoViewer.Q.c("");
                photoViewer.Q.a("", false);
                ns8 ns8Var = photoViewer.R;
                if (ns8Var != null) {
                    ns8Var.b(0, 0, false);
                    photoViewer.R.d(false, false);
                }
                photoViewer.J.setTitleScrollNonFitText(false);
                zpa zpaVar = photoViewer.M7;
                if (zpaVar != null) {
                    zpaVar.a();
                    photoViewer.M7 = null;
                }
                zpa zpaVar2 = (zpa) new lw0(v18.f(photoViewer.X), photoViewer).b;
                zpaVar2.f(v18.n4);
                zpaVar2.c(v18.b2);
                zpaVar2.c(v18.a2);
                zpaVar2.c(v18.v3);
                zpaVar2.c(v18.Z1);
                zpaVar2.c(v18.Y);
                zpaVar2.c(v18.X);
                zpaVar2.c(v18.h3);
                zpaVar2.c(v18.v);
                zpaVar2.c(v18.e2);
                zpaVar2.c(v18.d2);
                zpaVar2.c(v18.o0);
                zpaVar2.c(v18.A1);
                photoViewer.M7 = zpaVar2;
                photoViewer.d = ps8Var;
                photoViewer.K5 = j2;
                photoViewer.G5 = j;
                photoViewer.H5 = (zw1Var == null || (iv1Var3 = zw1Var.G0) == null || !iv1Var3.R) ? null : zw1Var.I3;
                photoViewer.I5 = (zw1Var == null || (iv1Var2 = zw1Var.G0) == null || !iv1Var2.R) ? null : zw1Var.L3;
                photoViewer.J5 = (zw1Var == null || (iv1Var = zw1Var.G0) == null || !iv1Var.R) ? false : true;
                photoViewer.F5 = j3;
                photoViewer.t1.f();
                photoViewer.m7 = ms8Var;
                photoViewer.s2 = null;
                if (photoViewer.W6 == null) {
                    photoViewer.W6 = VelocityTracker.obtain();
                }
                photoViewer.e = true;
                photoViewer.f = true;
                photoViewer.A2(false, false);
                photoViewer.p2 = !z;
                if (!z) {
                    photoViewer.t2(false, false);
                } else if (photoViewer.g2 == 1) {
                    photoViewer.C();
                    photoViewer.t2(false, false);
                } else {
                    photoViewer.t2(true, false);
                }
                photoViewer.k0.setClipChildren(false);
                photoViewer.n0.setVisibility(0);
                photoViewer.h3 = 0.0f;
                photoViewer.Y2 = false;
                photoViewer.X2 = false;
                if (M != null) {
                    photoViewer.u4 = true;
                    photoViewer.p4 = (byte) 1;
                    if (ug7Var != null) {
                        int i2 = ug7Var.K1;
                        gn l = M.o ? M.a.l() : null;
                        photoViewer.n2 = l;
                        if (l != null) {
                            if (ug7.Q4(ug7Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.x0 = false;
                                imageReceiver.w0();
                                if (MediaController.x().H(ug7Var)) {
                                    photoViewer.h3 = ug7Var.b0;
                                }
                                photoViewer.Y2 = photoViewer.V2 == null && !kj4.H(i2).V(ug7Var.F0(), true) && (photoViewer.n2.s() || !kj4.H(i2).V(ug7Var.F0(), false));
                                photoViewer.n2 = null;
                            } else if (ug7Var.p2().size() > 1) {
                                photoViewer.n2 = null;
                            }
                        }
                    } else if (ms8Var != null) {
                        gn l2 = M.o ? M.a.l() : null;
                        photoViewer.n2 = l2;
                        if (l2 != null && ms8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.x0 = false;
                            imageReceiver2.w0();
                            TLObject d = ms8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.Y2 = photoViewer.V2 == null && document != null && !kj4.H(photoViewer.X).V(document, true) && (photoViewer.n2.s() || !kj4.H(photoViewer.X).V(document, false));
                            photoViewer.n2 = null;
                        }
                    }
                    photoViewer.d1(ug7Var, fileLocation, qy5Var, qy5Var2, arrayList, arrayList2, list, i, M);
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
                    gn l3 = imageReceiver3.l();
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
                    photoViewer.F0();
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
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new v(this, b0, layoutParams2, f, M, f2, ps8Var, list, num));
                } else {
                    if (list != null && photoViewer.g2 != 3 && ((ps8Var2 = photoViewer.d) == null || !ps8Var2.P())) {
                        photoViewer.W0();
                    }
                    photoViewer.i0.setAlpha(1.0f);
                    photoViewer.d1(ug7Var, fileLocation, qy5Var, qy5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.F0();
                    photoViewer.I1();
                    zw1 zw1Var2 = photoViewer.n4;
                    if (zw1Var2 != null) {
                        zw1Var2.o6();
                        UndoView undoView = zw1Var2.Q3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.n4.getFragmentView().invalidate();
                    }
                    photoViewer.k0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, ps8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.H.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(on6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return false;
    }

    public final void m2(boolean z, boolean z2) {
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
                    this.c8.setTranslationY(cm.M(58.0f));
                }
                ObjectAnimator objectAnimator = this.K7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.K7.cancel();
                }
                vq8 vq8Var = this.c8;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vq8Var, View.TRANSLATION_Y, vq8Var.getTranslationY(), 0.0f);
                this.K7 = ofFloat;
                ofFloat.setDuration(220L);
                this.K7.setInterpolator(i83.f);
                this.K7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.K7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.K7.cancel();
            }
            vq8 vq8Var2 = this.c8;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vq8Var2, View.TRANSLATION_Y, vq8Var2.getTranslationY(), cm.M(58.0f));
            this.K7 = ofFloat2;
            ofFloat2.addListener(new ro4(this.b8));
            this.K7.setDuration(220L);
            this.K7.setInterpolator(i83.f);
            this.K7.start();
        }
        FrameLayout frameLayout3 = this.b8;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.b8.setTranslationY(this.T0.getTranslationY() - (this.Y1.getAlpha() * y40.d(46.0f, this.Y1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.b8;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void n() {
        TextureView textureView;
        if (this.f8 != -1 && (textureView = this.F2) != null) {
            this.f8 = -1L;
            this.D2.animate().alpha(1.0f).setInterpolator(i83.j).setDuration(85L).setListener(new sf8(this, textureView.getBitmap(), (byte) 1)).start();
        }
    }

    public final boolean n1(ArrayList arrayList, int i, long j, long j2, long j3, ps8 ps8Var) {
        return m1((ug7) arrayList.get(i), null, null, null, arrayList, null, null, i, ps8Var, null, j, j2, j3, true, null, null);
    }

    public final void n2() {
        b0d b0dVar;
        if (this.v1 && (b0dVar = this.J2) != null && !b0dVar.c0() && !T0()) {
            if (!this.r || this.g2 == 1) {
                this.J2.B0(0.0f);
            }
            this.K2 = false;
            B2();
        }
    }

    public final void o() {
        float f;
        s6 s6Var = this.E0;
        if (s6Var != null) {
            if (this.j2) {
                f = -cm.M(4.0f);
            } else {
                f = 0.0f;
            }
            s6Var.setTranslationX(f);
        }
        t7 t7Var = this.I0;
        if (t7Var != null) {
            R1(t7Var, this.j2, false);
        }
        boolean z = this.i2;
        if (z && this.M == null) {
            hn0 c = this.c0.c(this.K, null, false);
            c.q(pfe.i(this.z2));
            c.s(cm.M(20.0f));
            c.r(cm.M(7.0f));
            int M = cm.M(54.0f);
            int M2 = cm.M(54.0f);
            Matrix matrix = um0.a;
            this.M = new tm0(M, M2, c);
        }
        ImageView imageView = this.K;
        if (z) {
            nkf.a(imageView);
            this.K.setBackground(this.M);
            return;
        }
        imageView.setStateListAnimator(null);
        this.K.setBackground(this.L);
    }

    public final String o0(int i) {
        TLRPC.WebDocument webDocument;
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    dfa dfaVar = (dfa) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(dfaVar.b.dc_id);
                    sb.append("_");
                    return ny6.p(sb, dfaVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.c7;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.a7;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.j7.isEmpty()) {
                        if (i < this.j7.size()) {
                            Object obj = this.j7.get(i);
                            if (obj instanceof t07) {
                                t07 t07Var = (t07) obj;
                                TLRPC.PhotoSize photoSize = t07Var.L;
                                if (photoSize != null) {
                                    return kj4.s(null, photoSize);
                                }
                                TLRPC.Document document = t07Var.J;
                                if (document != null) {
                                    return kj4.s(null, document);
                                }
                                return Utilities.a(t07Var.C) + "." + py5.x(t07Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return kj4.s(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return kj4.s(null, kj4.x(photo.sizes, cm.a1(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(py5.x(webDocument2.url, kj4.I(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        ms8 ms8Var = this.m7;
                        if (ms8Var != null) {
                            return ms8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        qy5 qy5Var = (qy5) arrayList2.get(i);
                        qy5 qy5Var2 = (qy5) this.d7.get(i);
                        if (qy5Var != null) {
                            if (qy5Var2 != null && qy5Var2 != qy5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(qy5Var2.f.volume_id);
                                sb3.append("_");
                                return cyb.h(sb3, qy5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(qy5Var.f.volume_id);
                            sb4.append("_");
                            return cyb.h(sb4, qy5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((ug7) arrayList3.get(i)).k;
                    Pattern pattern = kj4.M;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (x3 = kj4.x(arrayList4, cm.a1(false), false, null, false)) != null) {
                                    return kj4.s(null, x3);
                                }
                                return "";
                            }
                            return "";
                        } else if (ug7.o1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return kj4.s(null, ug7.o1(message).document);
                        } else {
                            if (ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = ug7.o1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (x2 = kj4.x(arrayList5, cm.a1(true), false, null, true)) != null) {
                                    return kj4.s(null, x2);
                                }
                                return "";
                            } else if (ug7.o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (ug7.o1(message).webpage.document != null) {
                                    return kj4.s(null, ug7.o1(message).webpage.document);
                                }
                                if (ug7.o1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = ug7.o1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (x = kj4.x(arrayList6, cm.a1(false), false, null, false)) != null) {
                                        return kj4.s(null, x);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((ug7.o1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) ug7.o1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + py5.x(webDocument.url, kj4.I(webDocument.mime_type));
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

    public final void o1(List list, int i, int i2, boolean z, ps8 ps8Var, zw1 zw1Var) {
        boolean z2;
        ko koVar;
        int i3 = i2;
        this.l2 = z;
        ln3 ln3Var = this.W0;
        int i4 = 0;
        if (ln3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ln3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.W0.setResourceId(2131232724);
                    layoutParams.bottomMargin = cm.M(1.0f);
                } else {
                    this.W0.setResourceId(2131231203);
                    this.W0.setPadding(0, cm.M(1.0f), 0, 0);
                    layoutParams.bottomMargin = cm.M(1.0f);
                }
            } else {
                this.W0.setResourceId(2131232724);
                layoutParams.bottomMargin = cm.M(1.0f);
            }
            this.W0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.r5 != null) {
            this.F7 = false;
            ImageView imageView = this.g1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            ds8 ds8Var = this.A5;
            if (ds8Var != null) {
                ds8Var.m(false, false);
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
            this.d = ps8Var;
            this.K5 = 0L;
            this.G5 = 0L;
            this.t1.f();
            this.m7 = null;
            if (this.W6 == null) {
                this.W6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            A2(false, false);
            this.p2 = false;
            C();
            t2(false, false);
            this.h3 = 0.0f;
            this.Y2 = false;
            this.X2 = false;
            W0();
            backgroundDrawable.setAlpha(255);
            this.i0.setAlpha(1.0f);
            d1(null, null, null, null, null, null, list, i, null);
            F0();
            I1();
        } else if (z3 && this.g2 != i3 && i3 == 11) {
            this.g2 = i3;
            this.y2 = false;
            this.Q.c("");
            this.Q.a("", false);
            this.d = ps8Var;
            this.K5 = 0L;
            this.G5 = 0L;
            this.t1.f();
            this.m7 = null;
            if (this.W6 == null) {
                this.W6 = VelocityTracker.obtain();
            }
            this.e = true;
            this.f = true;
            A2(false, false);
            this.h3 = 0.0f;
            this.Y2 = false;
            this.X2 = false;
            W0();
            backgroundDrawable.setAlpha(255);
            this.i0.setAlpha(1.0f);
            d1(null, null, null, null, null, null, list, i, null);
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
            os8 os8Var = this.Q;
            if (os8Var != null && (koVar = os8Var.d) != null) {
                if (this.i2) {
                    i4 = 8;
                }
                koVar.setVisibility(i4);
            }
            m1(null, null, null, null, null, null, list, i, ps8Var, zw1Var, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void o2(int r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.o2(int):void");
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

    public final boolean p() {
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

    public final qy5 p0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.g7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((dfa) arrayList.get(i)).b.size;
                    }
                    dfa dfaVar = (dfa) arrayList.get(i);
                    if (dfaVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = dfaVar;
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
                        return (qy5) this.d7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.a7;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        ug7 ug7Var = (ug7) arrayList4.get(i);
                        TLRPC.Message message = ug7Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize x = kj4.x(ug7Var.p0, cm.a1(false), false, null, false);
                                if (x != null) {
                                    if (jArr != null) {
                                        long j = x.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return qy5.f(x, ug7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = ug7Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return qy5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x2 = kj4.x(photo.sizes, cm.a1(false), false, null, true);
                                    if (x2 != null) {
                                        if (jArr != null) {
                                            long j2 = x2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return qy5.f(x2, ug7Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((ug7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) && ug7.o1(ug7Var.k).photo != null) || ((ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(ug7Var.k).webpage != null)) {
                                if (ug7.y3(ug7Var.k)) {
                                    return qy5.b(ug7Var.F0());
                                }
                                TLRPC.PhotoSize x3 = kj4.x(ug7Var.p0, cm.a1(true), false, null, true);
                                if (x3 != null) {
                                    if (jArr != null) {
                                        long j3 = x3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return qy5.f(x3, ug7Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return qy5.p(vid.c(((TLRPC.TL_messageMediaInvoice) ug7.o1(ug7Var.k)).webPhoto));
                            } else {
                                if (ug7Var.F0() != null) {
                                    TLRPC.Document F0 = ug7Var.F0();
                                    if (this.E5 == 5) {
                                        return qy5.b(F0);
                                    }
                                    if (ug7.b3(ug7Var.F0())) {
                                        TLRPC.PhotoSize x4 = kj4.x(F0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = x4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return qy5.c(x4, F0);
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

    public final void p1() {
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            b0dVar.f0();
            return;
        }
        yr8 yr8Var = this.j0;
        if (yr8Var != null) {
            yr8Var.e();
        }
    }

    public final void p2(int i, boolean z) {
        if (this.V4 != null) {
            w1(false);
            kj4.H(this.X).g(this.V4.F0());
        } else if (this.k5 != null) {
            TLObject d = this.m7.d(this.R4);
            if (d instanceof TLRPC.Document) {
                w1(false);
                kj4.H(this.X).g((TLRPC.Document) d);
            }
        }
        ap5 ap5Var = this.p1;
        if (ap5Var != null) {
            ap5Var.setAnimateBackground(true);
        }
        this.b3 = false;
        L1(z, true, false, this.R4 + i);
        if (a2(this.V4) || Z1(this.R4)) {
            this.b3 = true;
            Y0(true);
            u(0, true);
        }
        s();
        try {
            hp.b(0);
            if (yk2.A().I()) {
                yk2.A().b0(j0());
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void q(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            au8 au8Var = this.z3;
            if (au8Var != null) {
                au8Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 8));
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
            nr8 nr8Var = this.C2;
            if (nr8Var != null) {
                int[] iArr = this.D3;
                nr8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.i0.getTranslationY());
                ImageView imageView2 = this.A3;
                Rect rect = this.w2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.C2.getX());
                }
                ks8 ks8Var = this.I2;
                if (ks8Var != null) {
                    ks8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fp8(this, (byte) 5));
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
                arrayList.add(ObjectAnimator.ofInt(this.P0, uo.d, 255));
                ks8 ks8Var2 = this.I2;
                if (ks8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(ks8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.I2, property4, y));
                }
                t0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new gl(this, view, (byte) 21));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new fr8(this, view, (byte) 1));
                animatorSet.start();
                cs8 cs8Var = new cs8();
                cs8Var.c = false;
                cs8Var.d = false;
                cs8Var.a = (short) 250;
                cs8Var.b = decelerateInterpolator;
                u2(true, true, cs8Var);
                this.J3 = (byte) 0;
            }
        }
    }

    public final void q1(boolean z) {
        bi9 x;
        is8 is8Var = this.Z4;
        ArrayList arrayList = is8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zxc zxcVar = (zxc) is8Var.e.get(i);
                if (zxcVar.a == 0 && (zxcVar.b & 1) != 0) {
                    View view = zxcVar.I;
                    if ((view instanceof xf0) && (x = ((xf0) view).getImageReceiver().x()) != null) {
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

    public final void q2() {
        float f;
        boolean z;
        int i;
        sr8 sr8Var;
        int i2;
        sr8 sr8Var2;
        this.s6 = null;
        this.T0.setVisibility(8);
        this.W0.setVisibility(8);
        this.r0.setVisibility(8);
        this.i1.setVisibility(8);
        this.j1.setVisibility(8);
        this.k1.setVisibility(8);
        tn8 tn8Var = this.G1;
        if (tn8Var != null) {
            tn8Var.setVisibility(4);
        }
        this.s1.setVisibility(8);
        this.s1.setAlpha(0.0f);
        this.s1.setTranslationY(-cm.M(10.0f));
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
            D2();
        }
        f2(false, true);
        k2(false, true);
        Bitmap m = this.E4.m();
        float f2 = this.c6;
        if (this.g2 == 11) {
            this.k6 = this.a6;
            this.j6 = this.Z5;
            this.l6 = f2;
            this.m6 = this.d6;
            this.h6 = 0.0f;
        }
        is8 is8Var = this.Z4;
        if (m != null) {
            int p = this.E4.p();
            int n = this.E4.n();
            if (this.g2 == 1) {
                float M = cm.M(12.0f);
                this.f6 = M;
                f = 0.0f;
                if (this.P1 != null) {
                    this.f6 = (sr8Var2.getAdditionalTop() / 2.0f) + M;
                }
                int i4 = this.H1.i;
                if (i4 == 90 || i4 == 270) {
                    i2 = p;
                    p = n;
                    float f3 = p;
                    float f4 = i2;
                    this.g6 = z1(false) * (Math.min(h0(3) / f3, e0(3, false) / f4) / Math.min(h0(this.w4) / f3, f0() / f4));
                    Rect rect = this.w2;
                    this.e6 = (rect.left / 2) - (rect.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f32 = p;
                float f42 = i2;
                this.g6 = z1(false) * (Math.min(h0(3) / f32, e0(3, false) / f42) / Math.min(h0(this.w4) / f32, f0() / f42));
                Rect rect2 = this.w2;
                this.e6 = (rect2.left / 2) - (rect2.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            } else {
                f = 0.0f;
                int i5 = -cm.M(44.0f);
                if (!this.s) {
                    i = cm.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.f6 = f5;
                if (this.P1 != null) {
                    float additionalTop = (sr8Var.getAdditionalTop() / 2.0f) + f5;
                    this.f6 = additionalTop;
                    this.f6 = additionalTop - (this.P1.getAdditionalBottom() / 2.0f);
                }
                h07 h07Var = is8Var.c;
                if (h07Var != null) {
                    int i6 = h07Var.k;
                    if (i6 == 90 || i6 == 270) {
                        n = p;
                        p = n;
                    }
                    p = (int) (p * h07Var.e);
                    i2 = (int) (n * h07Var.f);
                    float f322 = p;
                    float f422 = i2;
                    this.g6 = z1(false) * (Math.min(h0(3) / f322, e0(3, false) / f422) / Math.min(h0(this.w4) / f322, f0() / f422));
                    Rect rect22 = this.w2;
                    this.e6 = (rect22.left / 2) - (rect22.right / 2);
                    this.p6 = System.currentTimeMillis();
                    this.T6 = true;
                }
                i2 = n;
                float f3222 = p;
                float f4222 = i2;
                this.g6 = z1(false) * (Math.min(h0(3) / f3222, e0(3, false) / f4222) / Math.min(h0(this.w4) / f3222, f0() / f4222));
                Rect rect222 = this.w2;
                this.e6 = (rect222.left / 2) - (rect222.right / 2);
                this.p6 = System.currentTimeMillis();
                this.T6 = true;
            }
        } else {
            f = 0.0f;
        }
        sr8 sr8Var3 = this.P1;
        if (sr8Var3 != null) {
            if (this.g2 == 11 && (is8Var == null || is8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            sr8Var3.setDrawShadow(z);
        }
        this.k0.setClipChildren(true);
        this.n0.setVisibility(4);
        this.r6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(cm.M(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-cm.M(12.0f), f);
        ofFloat.addUpdateListener(new fp8(this, (byte) 7));
        ofFloat2.addUpdateListener(new fp8(this, (byte) 8));
        this.r6.playTogether(ObjectAnimator.ofFloat(this, uo.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.P1.i0(true);
        this.r6.setDuration(200L);
        this.r6.addListener(new gr8(this, (byte) 3));
        this.r6.start();
    }

    public final void r() {
        qs8 qs8Var = this.f5;
        if (qs8Var != null) {
            qs8Var.a.u0(true, true);
        }
        ps8 ps8Var = this.d;
        qs8 qs8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (ps8Var != null) {
            ug7 ug7Var = this.V4;
            qy5 qy5Var = this.b5;
            if (qy5Var != null) {
                tL_fileLocationToBeDeprecated = qy5Var.f;
            }
            qs8Var2 = ps8Var.M(ug7Var, tL_fileLocationToBeDeprecated, this.R4, false, false);
        }
        this.f5 = qs8Var2;
        if (qs8Var2 != null && !qs8Var2.s) {
            qs8Var2.a.u0(false, true);
        }
    }

    public final int r0() {
        return this.w2.left;
    }

    public final void r1() {
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            b0dVar.g0();
            return;
        }
        yr8 yr8Var = this.j0;
        if (yr8Var != null) {
            yr8Var.f();
        }
    }

    public final void r2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.r2():void");
    }

    public final void s() {
        ug7 ug7Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        ug7 ug7Var2;
        ArrayList arrayList = this.a7;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.B3;
        if (!isEmpty && ((ug7Var = this.V4) == null || !ug7Var.v4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.R4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    ug7 ug7Var3 = (ug7) arrayList.get(i4);
                    if (!ug7.Q4(ug7Var3.k) && !ug7Var3.j5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (ug7Var3.j5() && (ug7Var2 = this.V4) != null && ug7Var2.f1() == ug7Var3.f1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = ug7Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.F2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = ug7Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.F2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document F0 = ug7Var3.F0();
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
                        Point point = cm.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.N) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.i0.getMeasuredHeight() + ((int) (i2 / (i / this.i0.getMeasuredWidth())))) / 2) - cm.M(48.0f);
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
                                f2 = (f - this.H6) + ((-point.x) - cm.M(15.0f));
                            } else {
                                float f3 = this.G6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - cm.M(48.0f));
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

    public final TLRPC.Document s0() {
        int i;
        if (this.Z5 == 0.0f && this.a6 == 0.0f && (i = this.R4) >= 0 && i < this.j7.size()) {
            Object obj = this.j7.get(this.R4);
            if (obj instanceof i07) {
                i07 i07Var = (i07) obj;
                if (!i07Var.v && !i07Var.w && !i07Var.u) {
                    return this.E7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void s2() {
        AtomicInteger atomicInteger;
        long a;
        boolean m;
        gc7 e;
        float f;
        int i;
        gc7 e2;
        gc7 e3;
        boolean z;
        if (!V0()) {
            return;
        }
        this.Y8 = true;
        b0d b0dVar = this.J2;
        if (b0dVar != null) {
            if (!hp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            b0dVar.s0(z);
        }
        if (this.J2 != null && hp.w() && ((atomicInteger = hp.b) == null || atomicInteger.get() <= 0)) {
            tp9 e4 = hp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.J2.S() - a) > 1000) {
                this.J2.o0(a);
            }
            tp9 e5 = hp.e();
            if (e5 == null) {
                m = false;
            } else if (!hp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            b0d b0dVar2 = this.J2;
            if (m) {
                b0dVar2.g0();
            } else {
                b0dVar2.f0();
            }
            if (this.I != null) {
                float g = hp.g();
                tp9 e6 = hp.e();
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
                    tp9 e7 = hp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            tp9 e8 = hp.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            w(true, false, f4);
        }
        rk2 rk2Var = this.A0;
        if (rk2Var != null) {
            rk2Var.a(hp.w());
        }
        this.Y8 = false;
    }

    public void setAnimationValue(float f) {
        this.n6 = f;
        this.i0.invalidate();
        H0();
    }

    public final void t(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.t(boolean):void");
    }

    public final yl9 t0(boolean z) {
        zt8 zt8Var;
        nt4 nt4Var;
        RectF rectF = new RectF();
        if (!z && (zt8Var = this.Z8) != null && (nt4Var = zt8Var.e) != null) {
            nt4Var.g(rectF);
        } else {
            qq8 qq8Var = this.h9;
            nt4.k(rectF, qq8Var.V(), qq8Var.i0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void t1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.r07 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.t1(java.util.ArrayList, android.net.Uri, boolean, boolean, r07, boolean, long):void");
    }

    public final void t2(boolean z, boolean z2) {
        u2(z, z2, cs8.e);
    }

    public final void u(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        kk8 kk8Var;
        final File file;
        final kk8 kk8Var2;
        boolean z6;
        boolean z7;
        File file2;
        File L;
        File L2;
        boolean z8;
        final boolean z9;
        File file3;
        kk8 kk8Var3;
        boolean z10;
        gn gnVar;
        int i3 = this.R4;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.e5[i] != null) {
            if (i == 0 && i3 == 0 && (gnVar = this.n2) != null) {
                z2 = gnVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.V4 != null) {
                if (i2 >= 0 && i2 < this.a7.size()) {
                    ?? r4 = (ug7) this.a7.get(i2);
                    z3 = a2(r4);
                    if (this.E5 == 1 && !r4.x()) {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                    if (!TextUtils.isEmpty(r4.k.attachPath)) {
                        file3 = new File(r4.k.attachPath);
                    } else {
                        file3 = null;
                    }
                    if ((ug7.o1(r4.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(r4.k).webpage != null && ug7.o1(r4.k).webpage.document == null) {
                        kk8Var3 = new kk8(this, m0(i2, null), (byte) 5);
                    } else {
                        kk8Var3 = new kk8(this, r4.k, (byte) 6);
                    }
                    if (ug7.Q4(r4.k)) {
                        if ((hwa.w0 && r4.B() && !gl3.B(ug7.B0(r4.k))) || r4.I2(true)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        kk8 kk8Var4 = kk8Var3;
                        z4 = z10;
                        kk8Var = r4;
                        file = null;
                        file4 = file3;
                        kk8Var2 = kk8Var4;
                        z5 = true;
                    } else {
                        z5 = false;
                        kk8Var = r4;
                        file = null;
                        file4 = file3;
                        kk8Var2 = kk8Var3;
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
                        if (!botInlineResult.type.equals("video") && !ug7.P4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file2 = new File(kj4.A(3), this.e5[i]);
                            } else if (botInlineResult.photo != null) {
                                file2 = new File(kj4.A(0), this.e5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                kj4.H(this.X);
                                file2 = kj4.K(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file2 = new File(kj4.A(4), Utilities.a(botInlineResult.content.url) + "." + py5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z3 = false;
                        z4 = false;
                        z5 = z8;
                        file = new File(kj4.A(4), this.e5[i]);
                    } else {
                        this.a1[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.b5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            qy5 qy5Var = (qy5) this.d7.get(i2);
                            if (qy5Var != null) {
                                kj4.H(this.X);
                                L = kj4.L(qy5Var.f, n0(qy5Var), false, true);
                                kj4.H(this.X);
                                L2 = kj4.L(qy5Var.f, n0(qy5Var), true, true);
                            } else {
                                L2 = null;
                                L = null;
                            }
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.d5 != null) {
                        if (i2 >= 0 && i2 < this.g7.size()) {
                            dfa dfaVar = (dfa) this.g7.get(i2);
                            kj4.H(this.X);
                            L = kj4.L(dfaVar, null, true, true);
                            kj4.H(this.X);
                            L2 = kj4.L(dfaVar, null, false, true);
                        } else {
                            this.a1[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.g5 != null) {
                        file2 = new File(kj4.A(3), this.e5[i]);
                        file = new File(kj4.A(4), this.e5[i]);
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    } else {
                        ms8 ms8Var = this.m7;
                        if (ms8Var != null) {
                            File b = ms8Var.b(i2);
                            if (!this.m7.a(i2) && !this.m7.e(i2)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6 && hwa.w0 && (this.m7.d(i2) instanceof TLRPC.Document)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z5 = z6;
                            z4 = z7;
                            kk8Var2 = null;
                            z3 = Z1(i2);
                            file4 = b;
                            kk8Var = null;
                            file = null;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            kk8Var = null;
                            file = null;
                            kk8Var2 = null;
                        }
                    }
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    kk8Var2 = null;
                    file4 = L;
                    file = L2;
                    kk8Var = kk8Var2;
                }
                kk8Var2 = null;
                file4 = file2;
                kk8Var = kk8Var2;
            }
            if ((i != 0 || !this.n5) && z3) {
                z9 = true;
            } else {
                z9 = false;
            }
            final File file5 = file4;
            final ?? r7 = kk8Var;
            final boolean z11 = z2;
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    ug7 ug7Var;
                    zw1 zw1Var;
                    TLRPC.Document F0;
                    Drawable[] drawableArr = PhotoViewer.i9;
                    boolean z12 = z11;
                    final File file6 = file5;
                    if (!z12 && file6 != null) {
                        z12 = file6.exists();
                    }
                    File file7 = file;
                    kk8 kk8Var5 = kk8Var2;
                    File file8 = null;
                    if (file7 == null && kk8Var5 != null) {
                        file7 = kk8Var5.d();
                    } else if (kk8Var5 != null) {
                        file8 = kk8Var5.d();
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
                    if (!z13 && i4 != 0 && (ug7Var = r7) != null && z14 && bw3.q(photoViewer.X).b(ug7Var.k) != 0 && (((zw1Var = photoViewer.n4) == null || zw1Var.h == null) && !ug7.Y5(ug7Var.k) && (F0 = ug7Var.F0()) != null)) {
                        kj4.H(photoViewer.X).Z(F0, ug7Var, 0, 10);
                    }
                    final boolean z15 = z5;
                    final boolean z16 = z9;
                    final boolean z17 = z;
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z18;
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.e5;
                            uq8[] uq8VarArr = photoViewer2.a1;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z19 = z15;
                            boolean z20 = z17;
                            boolean z21 = true;
                            if ((file10 == null && file9 == null) || (!(z18 = z13) && !z14)) {
                                if (z19) {
                                    if (!kj4.H(photoViewer2.X).U(strArr[i5])) {
                                        uq8VarArr[i5].d(2, false, true);
                                    } else {
                                        uq8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    uq8VarArr[i5].d(0, z20, true);
                                }
                                Float s = py5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                uq8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.S3) {
                                    if (z19 && (!z16 || (i5 == 0 && photoViewer2.a3))) {
                                        uq8VarArr[i5].d(3, z20, true);
                                    } else {
                                        uq8VarArr[i5].d(-1, z20, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.s0.y()) {
                                    if (!z18) {
                                        boolean U = kj4.H(photoViewer2.X).U(strArr[i5]);
                                        t7 t7Var = photoViewer2.s0;
                                        if (!U) {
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
                                if (photoViewer2.v4 || (photoViewer2.j7.isEmpty() && (strArr[0] == null || uq8VarArr[0].h == 0))) {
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
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (p07Var.b && (!p07Var.d() || (!p07Var.i() && this.g2 != 11))) {
                    this.a1[i].d(3, z, true);
                    return;
                }
            }
        }
        this.a1[i].d(-1, z, true);
    }

    public final RenderNode u0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.U8 == null) {
            renderNode = null;
        } else {
            renderNode = this.V8;
            if (renderNode == null) {
                bx1.l();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = jw3.a(cm.M(40.0f), 6.0f);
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
        xwb xwbVar = this.W8;
        xwbVar.a = 0L;
        xwbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            xwbVar.c(f);
        }
        xwbVar.a(0L);
        if (xwbVar.b) {
            j = -1;
        } else {
            j = xwbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.X8.f(j);
        if (renderNode2 == null) {
            bx1.l();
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

    public final void u1() {
        dlb dlbVar = this.r5;
        if (dlbVar != null && this.g2 == 11) {
            if (this.F7) {
                dlbVar.c();
            } else {
                dlbVar.m(this.E4.m(), this.E4.Y, h0(this.w4), f0(), new np8(this, (byte) 0));
            }
        }
    }

    public final void u2(boolean r17, boolean r18, defpackage.cs8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u2(boolean, boolean, cs8):void");
    }

    public final void v(int i) {
        yzc yzcVar;
        b0d b0dVar = this.J2;
        if (b0dVar != null && b0dVar.d != null && i != b0dVar.k0) {
            b0dVar.k0 = i;
            ArrayList arrayList = b0dVar.R;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                yzcVar = (yzc) b0dVar.R.get(i);
            } else {
                yzcVar = null;
            }
            b0dVar.v0(false, yzcVar);
        }
        if (i == -1) {
            b0d.n0(null, this.V4);
        } else {
            b0d b0dVar2 = this.J2;
            if (b0dVar2 != null) {
                b0d.n0(b0dVar2.Z(i), this.V4);
            }
        }
        N2();
        this.t0.U(null, null);
        try {
            hp.b(0);
            if (yk2.A().I()) {
                yk2.A().b0(j0());
            }
            b0d b0dVar3 = this.J2;
            if (b0dVar3 != null) {
                hp.z(b0dVar3.c0());
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final int v0() {
        return this.w2.right;
    }

    public final void v1(String str, long j, boolean z, float f, float f2, int i, long j2) {
        boolean z2;
        int parseInt;
        if (this.H8 != null) {
            Utilities.e.a(this.H8);
            this.H8 = null;
        }
        vq8 vq8Var = this.c8;
        vq8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        vq8Var.H = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vq8Var.x = z2;
        vq8Var.d = f;
        vq8Var.e = f2;
        float f3 = vq8Var.s;
        if (f3 < f) {
            vq8Var.s = f;
        } else if (f3 > f2) {
            vq8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                vq8Var.y = open;
                vq8Var.H.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = vq8Var.H.extractMetadata(9);
            if (extractMetadata != null) {
                vq8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = vq8Var.H.extractMetadata(18);
            if (extractMetadata2 != null) {
                vq8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = vq8Var.H.extractMetadata(19);
            if (extractMetadata3 != null) {
                vq8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = vq8Var.H.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = vq8Var.b;
                vq8Var.b = vq8Var.c;
                vq8Var.c = i3;
            }
            if (vq8Var.x) {
                vq8Var.f = (float) ((j2 / 1000.0d) / vq8Var.a);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        vq8Var.invalidate();
        this.I8 = null;
        if (!z && this.g2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.j8 = -1;
        this.l8 = 0;
        this.t8 = 25;
        this.E8 = new File(str).length();
        iu3 iu3Var = Utilities.e;
        as8 as8Var = new as8(this, str, j, i);
        this.H8 = as8Var;
        iu3Var.b(as8Var);
    }

    public final void v2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2():void");
    }

    public final void w(boolean z, boolean z2, float f) {
        if (f != this.x1) {
            this.x1 = f;
            if (this.V4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.x1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + ug7.B0(this.V4.k) + "_" + this.V4.f1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + ug7.B0(this.V4.k) + "_" + this.V4.f1(), this.x1).commit();
                }
            }
            b0d b0dVar = this.J2;
            if (b0dVar != null) {
                b0dVar.u0(this.x1);
            }
            yr8 yr8Var = this.j0;
            if (yr8Var != null) {
                yr8Var.setPlaybackSpeed(this.x1);
            }
        }
        S1(true, z);
        if (z2) {
            this.t0.U(null, null);
        }
    }

    public final void w1(boolean z) {
        this.p7 = null;
        cm.r(this.r7);
        d0d d0dVar = this.o7;
        if (d0dVar != null) {
            d0dVar.b(this.X, null, null);
        }
        D0();
        int i = 0;
        this.H2 = false;
        zt8 zt8Var = this.Z8;
        if (zt8Var != null && zt8Var.c == 0) {
            this.Z8 = null;
            zt8Var.h();
        }
        b0d b0dVar = this.J2;
        HashMap hashMap = k9;
        xq8 xq8Var = this.B2;
        if (b0dVar != null) {
            m();
            cm.r(this.A2);
            cm.r(xq8Var);
            if (this.f3 != null) {
                float S = ((float) this.J2.S()) / ((float) this.J2.U());
                String str = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new ss8(S));
                ug7 ug7Var = this.V4;
                if (ug7Var != null) {
                    ug7Var.p3 = Float.valueOf(S);
                }
            }
            this.J2.l0();
            this.J2 = null;
        } else {
            this.a3 = false;
        }
        if (this.j0 != null) {
            cm.r(xq8Var);
            if (this.f3 != null) {
                float l0 = ((float) l0()) / ((float) y0());
                String str2 = this.f3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new ss8(l0));
                ug7 ug7Var2 = this.V4;
                if (ug7Var2 != null) {
                    ug7Var2.p3 = Float.valueOf(l0);
                }
            }
        }
        z04 z04Var = this.Z3;
        if (z04Var != null) {
            z04Var.disable();
            this.Z3 = null;
        }
        this.v3.a();
        x2(false, false);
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
                pj4.g(e, true);
            }
        }
        nr8 nr8Var = this.C2;
        if (nr8Var != null) {
            try {
                this.i0.removeView(nr8Var);
            } catch (Throwable unused) {
            }
            this.C2 = null;
        }
        k();
        this.D2 = null;
        TextureView textureView = this.F2;
        if (textureView != null) {
            if (textureView instanceof xxc) {
                xxc xxcVar = (xxc) textureView;
                gn4 gn4Var = xxcVar.b;
                if (gn4Var != null) {
                    gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
                }
                xxcVar.a = null;
            }
            this.F2 = null;
        }
        this.f0.e();
        if (this.G2 != null) {
            this.G2 = null;
        }
        if (this.S3) {
            this.S3 = false;
            cm.r(this.k4);
        }
        if (!z && !this.L8 && !this.M8) {
            Y1(false, true);
        }
        uq8 uq8Var = this.a1[0];
        while (true) {
            float[] fArr = uq8Var.n;
            if (i < fArr.length) {
                uq8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                uq8Var.a();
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
        float O = cm.O(24.0f);
        iq0 iq0Var = this.T0;
        Property property = View.ALPHA;
        float f9 = 1.0f;
        float f10 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(iq0Var, property, f));
        iq0 iq0Var2 = this.T0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(iq0Var2, property2, f2));
        dlb dlbVar = this.r5;
        if (dlbVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(dlbVar, property, f8));
        }
        if (this.r5 != null) {
            ar8 ar8Var = this.u5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ar8Var, property, f7));
        }
        ln3 ln3Var = this.W0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(ln3Var, property, f3));
        ln3 ln3Var2 = this.W0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = O;
        }
        arrayList.add(ObjectAnimator.ofFloat(ln3Var2, property2, f4));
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
            od1 od1Var = this.Y1.f;
            if (od1Var.e) {
                od1Var.m(true);
            }
            od1 od1Var2 = this.Z1.f;
            if (od1Var2.e) {
                od1Var2.m(true);
            }
            this.Y1.f.l();
            this.Z1.f.l();
        }
    }

    @Override
    public final void x() {
        E0();
    }

    public final int x0(int i) {
        f6c f6cVar = this.z2;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    public final void x1(int i) {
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
                uq8 uq8Var = this.a1[0];
                if (uq8Var.h != 0 && uq8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                uq8Var.f(z3, 0.0f);
                this.a1[0].d(3, false, true);
                if (!z) {
                    t1(this.X4, this.Y4, false, false, this.Z4.d, false, 0L);
                    this.J2.o0(this.c8.getLeftProgress() * this.s8);
                } else {
                    this.K8 = true;
                }
            } else {
                w1(false);
                if (this.I8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new TLRPC.TL_messageActionEmpty();
                    tL_message.dialog_id = this.G5;
                    ug7 ug7Var = new ug7(ztc.w0, tL_message, false, false);
                    this.I8 = ug7Var;
                    ug7Var.k.attachPath = new File(kj4.A(4), "video_preview.mp4").getAbsolutePath();
                    this.I8.r0 = new byc();
                    byc bycVar = this.I8.r0;
                    bycVar.g = this.l8;
                    bycVar.h = this.m8;
                    this.I8.r0.i = this.n8;
                    byc bycVar2 = this.I8.r0;
                    bycVar2.n = this.t8;
                    Uri uri = this.Y4;
                    if (uri == null) {
                        bycVar2.o = uri.getPath();
                    } else {
                        bycVar2.o = uri.getPath();
                    }
                }
                byc bycVar3 = this.I8.r0;
                long j = this.w8;
                bycVar3.a = j;
                long j2 = this.x8;
                bycVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.s8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    bycVar3.b = j + 5000000;
                }
                bycVar3.m = this.q8;
                this.I8.r0.k = this.o8;
                this.I8.r0.l = this.p8;
                byc bycVar4 = this.I8.r0;
                bycVar4.Y = true;
                bycVar4.w = this.s8 * 1000.0f;
                if (!MediaController.x().e0(this.I8, true, true, true)) {
                    this.J8 = true;
                }
                this.M8 = true;
                uq8 uq8Var2 = this.a1[0];
                if (uq8Var2.h != 0 && uq8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                uq8Var2.f(z2, 0.0f);
                this.a1[0].d(0, false, true);
            }
        } else {
            this.J8 = false;
            this.a1[0].d(3, false, true);
            if (i == 2) {
                t1(this.X4, this.Y4, false, false, this.Z4.d, false, 0L);
                this.J2.o0(this.c8.getLeftProgress() * this.s8);
            }
        }
        this.i0.invalidate();
    }

    public final void x2(boolean z, boolean z2) {
        float f;
        hp8 hp8Var = this.y;
        cm.r(hp8Var);
        int i = 0;
        if (z2) {
            y2(z);
            AnimatorSet animatorSet = this.x;
            if (z) {
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.x = null;
                }
                if (this.U3) {
                    this.U3 = false;
                    y2(true);
                    return;
                }
                cm.g3(hp8Var, 500L);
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
        jk1 jk1Var = this.b1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        jk1Var.setAlpha(f);
        jk1 jk1Var2 = this.b1;
        if (!z) {
            i = 4;
        }
        jk1Var2.setVisibility(i);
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
        yr8 yr8Var = this.j0;
        if (yr8Var != null && yr8Var.y) {
            return yr8Var.getVideoDuration();
        }
        b0d b0dVar = this.J2;
        if (b0dVar == null) {
            return 0L;
        }
        return b0dVar.U();
    }

    public final float y1() {
        return z1(true);
    }

    public final void y2(boolean z) {
        float f;
        if (z) {
            this.b1.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.x = animatorSet;
        jk1 jk1Var = this.b1;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(jk1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new or8(this, z, (byte) 1));
        this.x.start();
    }

    public final void z() {
        sr8 sr8Var = this.P1;
        Activity activity = this.H;
        hp8 hp8Var = new hp8(this, (byte) 1);
        if (sr8Var.p1) {
            sr8Var.s0(false);
        } else if (sr8Var.O1) {
            sr8Var.c0(true);
        } else if (sr8Var.x0 && sr8Var.w0 != null) {
            sr8Var.n0(null, true);
        } else if (sr8Var.j0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sr8Var.u1, activity);
            String M0 = on6.M0(2131746884, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.X = M0;
            eeVar.V = on6.M0(2131751364, null);
            alertDialog$Builder.j(on6.M0(2131747186, null), new qa5(hp8Var, (byte) 17));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            b2(alertDialog$Builder);
        } else {
            hp8Var.run();
        }
    }

    public final float z1(boolean z) {
        int i;
        if (this.g2 == 11) {
            int h0 = h0(this.w4);
            if (h0 == 0) {
                h0 = cm.q.x;
            }
            float h = fr1.h(20.0f, h0, 1) / h0;
            if (z) {
                int p = this.E4.p();
                int n = this.E4.n();
                if ((p <= 1 || n <= 1) && (i = this.R4) >= 0 && i < this.j7.size()) {
                    Object obj = this.j7.get(this.R4);
                    if (obj instanceof p07) {
                        p07 p07Var = (p07) obj;
                        if ((p07Var.J / 90) % 2 != 0) {
                            p = p07Var.G;
                            n = p07Var.F;
                        } else {
                            p = p07Var.F;
                            n = p07Var.G;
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

    public final void z2(boolean z) {
        float f;
        float f2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float O = cm.O(24.0f);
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

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
