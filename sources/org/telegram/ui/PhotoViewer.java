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
public class PhotoViewer implements kp7, iw4, hw4, v94 {
    public static Drawable[] e9;
    public static final Paint f9 = new Paint(2);
    public static final HashMap g9 = new HashMap();
    public static DecelerateInterpolator h9;
    public static Paint i9;
    public static final Property j9;
    public static volatile PhotoViewer k9;
    public static volatile PhotoViewer l9;
    public j8 A0;
    public thc A1;
    public View A2;
    public final int[] A3;
    public ImageReceiver A4;
    public boolean A5;
    public float A6;
    public TLRPC.Document A7;
    public long A8;
    public r6 B0;
    public v1a B1;
    public AnimatorSet B2;
    public boolean B3;
    public ImageReceiver B4;
    public byte B5;
    public float B6;
    public boolean B7;
    public long B8;
    public r7 C0;
    public AnimatorSet C1;
    public TextureView C2;
    public Bitmap C3;
    public ImageReceiver C4;
    public long C5;
    public float C6;
    public boolean C7;
    public float C8;
    public r7 D0;
    public ta8 D1;
    public SurfaceView D2;
    public Bitmap D3;
    public fj0 D4;
    public long D5;
    public float D6;
    public defpackage.c D7;
    public ze8 D8;
    public Activity E;
    public r7 E0;
    public final b53 E1;
    public boolean E2;
    public ImageView E3;
    public fj0 E4;
    public l79 E5;
    public float E6;
    public final float[] E7;
    public s67 E8;
    public ContextThemeWrapper F;
    public r7 F0;
    public b53 F1;
    public jf8 F2;
    public boolean F3;
    public fj0 F4;
    public String F5;
    public float F6;
    public final float[] F7;
    public boolean F8;
    public x20 G;
    public a8 G0;
    public b53 G1;
    public mic G2;
    public byte G3;
    public boolean G4;
    public boolean G5;
    public float G6;
    public ObjectAnimator G7;
    public boolean G8;
    public ImageView H;
    public o20 H0;
    public dq6 H1;
    public boolean H2;
    public boolean H3;
    public boolean H4;
    public long H5;
    public boolean H6;
    public byte H7;
    public boolean H8;
    public Drawable I;
    public qrb I0;
    public dq6 I1;
    public Runnable I2;
    public boolean I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public nba I7;
    public boolean I8;
    public tl0 J;
    public qrb J0;
    public kb8 J1;
    public boolean J2;
    public boolean J3;
    public boolean J4;
    public int J5;
    public boolean J6;
    public float J7;
    public String J8;
    public boolean K;
    public ki2 K0;
    public AnimatorSet K1;
    public float K2;
    public boolean K3;
    public boolean K4;
    public int K5;
    public boolean K6;
    public float K7;
    public final mn K8;
    public boolean L;
    public final HashMap L0;
    public nz5 L1;
    public float L2;
    public boolean L3;
    public final Matrix L4;
    public boolean L5;
    public byte L6;
    public final hc8 L7;
    public mn[] L8;
    public AnimatorSet M;
    public final BackgroundDrawable M0;
    public re8 M1;
    public float M2;
    public boolean M3;
    public final Paint M4;
    public boolean M5;
    public byte M6;
    private Path M7;
    public RectF M8;
    public nf8 N;
    public final Paint N0;
    public boolean N1;
    public float N2;
    public float N3;
    public Bitmap N4;
    public boolean N5;
    public boolean N6;
    public Paint N7;
    public RectF N8;
    public mf8 O;
    public CheckBox O0;
    public qe8 O1;
    public float O2;
    public long O3;
    public int O4;
    public final boolean[] O5;
    public boolean O6;
    public Paint O7;
    public Matrix O8;
    public boolean P;
    public CounterView P0;
    public boolean P1;
    public float P2;
    public boolean P3;
    public int P4;
    public boolean P5;
    public boolean P6;
    public LinearGradient P7;
    public float[] P8;
    public boolean Q;
    public jp0 Q0;
    public ie Q1;
    public boolean Q2;
    public boolean Q3;
    public boolean Q4;
    public boolean Q5;
    public boolean Q6;
    public LinearGradient Q7;
    public RenderNode Q8;
    public td8 R;
    public FrameLayout R0;
    public gf8 R1;
    public int R2;
    public boolean R3;
    public boolean R4;
    public boolean R5;
    public boolean R6;
    public Matrix R7;
    public RenderNode R8;
    public boolean S;
    public FrameLayout S0;
    public FrameLayout S1;
    public mic S2;
    public long S3;
    public s67 S4;
    public boolean S5;
    public byte S6;
    public Matrix S7;
    public final rhb S8;
    public Paint T;
    public kj3 T0;
    public TextView T1;
    public SurfaceTexture T2;
    public View T3;
    public VideoAds T4;
    public boolean T5;
    public VelocityTracker T6;
    public final int[] T7;
    public final zj6 T8;
    public int U;
    public fa5 U0;
    public se8 U1;
    public boolean U2;
    public od8 U3;
    public ArrayList U4;
    public boolean U5;
    public Scroller U6;
    public qf8 U7;
    public boolean U8;
    public int V;
    public tb2 V0;
    public yd8 V1;
    public boolean V2;
    public int V3;
    public Uri V4;
    public float V5;
    public final ArrayList V6;
    public tb2 V7;
    public xg8 V8;
    public int W;
    public TextView W0;
    public zd8 W1;
    public boolean W2;
    public hw3 W3;
    public final hf8 W4;
    public float W5;
    public final SparseArray[] W6;
    public RadialProgressView W7;
    public float W8;
    public float X;
    public final ud8[] X0;
    public float X1;
    public boolean X2;
    public int X3;
    public TLRPC.BotInlineResult X4;
    public float X5;
    public final ArrayList X6;
    public FrameLayout X7;
    public boolean X8;
    public fd8 Y;
    public ej1 Y0;
    public a46 Y1;
    public boolean Y2;
    public byte Y3;
    public ep5 Y4;
    public float Y5;
    public final SparseArray[] Y6;
    public vd8 Y7;
    public boolean Y8;
    public lm0 Z;
    public ImageView Z0;
    public FrameLayout Z1;
    public boolean Z2;
    public boolean Z3;
    public ep5 Z4;
    public float Z5;
    public final ArrayList Z6;
    public TextView Z7;
    public final RectF Z8;
    public final fn0 a = new fn0(0, this, r53.h, 380, false);
    public jb9 a0;
    public ImageView a1;
    public FrameLayout a2;
    public float a3;
    public final sc2 a4;
    public h1a a5;
    public float a6;
    public final ArrayList a7;
    public AnimatorSet a8;
    public boolean a9;
    public final boolean b;
    public jb9 b0;
    public ImageView b1;
    public o22 b2;
    public String b3;
    public final VideoFramesRewinder b4;
    public final String[] b5;
    public float b6;
    public final ArrayList b7;
    public long b8;
    public boolean b9;
    public int c;
    public tm0 c0;
    public ImageView c1;
    public b46 c2;
    public String c3;
    public final ie8 c4;
    public pf8 c5;
    public float c6;
    public final ArrayList c7;
    public long c8;
    public final hc8 c9;
    public of8 d;
    public xm0 d0;
    public ImageView d1;
    public int d2;
    public long d3;
    public final v20 d4;
    public String d5;
    public float d6;
    public final ArrayList d7;
    public long d8;
    public final qd8 d9;
    public boolean e;
    public WindowManager.LayoutParams e0;
    public zl7 e1;
    public boolean e2;
    public float e3;
    public String e4;
    public long e5;
    public float e6;
    public final ArrayList e7;
    public volatile int e8;
    public boolean f;
    public kf8 f0;
    public c7 f1;
    public boolean f2;
    public boolean f3;
    public boolean f4;
    public String f5;
    public float f6;
    public final ArrayList f7;
    public volatile int f8;
    public xe8 g0;
    public sb6 g1;
    public boolean g2;
    public long g3;
    public boolean g4;
    public boolean g5;
    public float g6;
    public AbstractList g7;
    public int g8;
    public int h;
    public z h0;
    public wd8 h1;
    public boolean h2;
    public boolean h3;
    public final xd8 h4;
    public TL_iv.PageBlock h5;
    public float h6;
    public ep5 h7;
    public int h8;
    public ClippingImageView i0;
    public ArrayList i1;
    public boolean i2;
    public uf8 i3;
    public final xd8 i4;
    public hp5 i5;
    public float i6;
    public a0 i7;
    public volatile int i8;
    public b6 j0;
    public ArrayList j1;
    public boolean j2;
    public String j3;
    public final float[][] j4;
    public boolean j5;
    public float j6;
    public lf8 j7;
    public volatile int j8;
    public View k0;
    public khc k1;
    public ln k2;
    public ValueAnimator k3;
    public zv1 k4;
    public boolean k5;
    public float k6;
    public final Rect k7;
    public volatile int k8;
    public int l0;
    public ei5 l1;
    public boolean l2;
    public boolean l3;
    public org.telegram.ui.ActionBar.e l4;
    public boolean l5;
    public float l6;
    public nic l7;
    public volatile int l8;
    public TextView m0;
    public pf5 m1;
    public boolean m2;
    public final int[] m3;
    public byte m4;
    public boolean m5;
    public long m6;
    public Uri m7;
    public volatile int m8;
    public boolean n;
    public TextView n0;
    public m0c n1;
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
    public yoa o3;
    public Runnable o4;
    public h6b o5;
    public AnimatorSet o6;
    public final hc8 o7;
    public float o8;
    public r7 p0;
    public tf8 p1;
    public sp5 p2;
    public ImageView p3;
    public pf8 p4;
    public vf8 p5;
    public AnimatorSet p6;
    public a8 p7;
    public int p8;
    public r7 q0;
    public s30 q1;
    public boolean q2;
    public uic q3;
    public pf8 q4;
    public ArrayList q5;
    public jw4 q6;
    public ta6 q7;
    public volatile boolean q8;
    public boolean r;
    public a8 r0;
    public ImageReceiver r1;
    public he7 r2;
    public tb r3;
    public boolean r4;
    public ae8 r5;
    public boolean r6;
    public final qo r7;
    public volatile boolean r8;
    public boolean s;
    public v7 s0;
    public boolean s1;
    public boolean s2;
    public je8 s3;
    public boolean s4;
    public cf8 s5;
    public final DecelerateInterpolator s6;
    public b46 s7;
    public long s8;
    public a8 t0;
    public final hc8 t1;
    public final Rect t2;
    public AnimatorSet t3;
    public byte t4;
    public LinearLayout t5;
    public float t6;
    public v31 t7;
    public long t8;
    public a8 u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    public final hc8 u4;
    public cf8 u5;
    public float u6;
    public int u7;
    public float u8;
    public j8 v0;
    public long v1;
    public boolean v2;
    public int v3;
    public byte v4;
    public cf8 v5;
    public float v6;
    public boolean v7;
    public float v8;
    public int w;
    public a8 w0;
    public final GradientDrawable[] w1;
    public wqb w2;
    public yg8 w3;
    public String w4;
    public cf8 w5;
    public float w6;
    public CharSequence w7;
    public long w8;
    public AnimatorSet x;
    public li2 x0;
    public final boolean[] x1;
    public final rd8 x2;
    public ImageView x3;
    public zz7 x4;
    public cf8 x5;
    public float x6;
    public boolean x7;
    public long x8;
    public final hc8 y;
    public LinearLayout y0;
    public final float[] y1;
    public final xd8 y2;
    public final ImageView[] y3;
    public zz7 y4;
    public long y5;
    public float y6;
    public ValueAnimator y7;
    public long y8;
    public final ArrayList z0;
    public int z1;
    public ne8 z2;
    public boolean z3;
    public zz7 z4;
    public boolean z5;
    public float z6;
    public TLRPC.Document z7;
    public long z8;

    public class BackgroundDrawable extends ColorDrawable {
        public static final int g = 0;
        public final RectF a;
        public final RectF b;
        public final Paint c;
        public h78 d;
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
            b46 b46Var = photoViewer.s7;
            if (b46Var != null) {
                b46Var.b(!this.e);
            }
            b46 b46Var2 = photoViewer.c2;
            if (b46Var2 != null) {
                b46Var2.b(!this.e);
            }
            o22 o22Var = photoViewer.b2;
            if (o22Var != null) {
                boolean z2 = this.e;
                o22Var.v2.m(o22Var.i4);
                if (o22Var.r4 != z2) {
                    o22Var.r4 = z2;
                    g22 g22Var = o22Var.v2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                    if (g22Var == chatAttachAlertPhotoLayout && chatAttachAlertPhotoLayout != null && !chatAttachAlertPhotoLayout.p1) {
                        if (z2 && !o22Var.s4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (chatAttachAlertPhotoLayout.n && !chatAttachAlertPhotoLayout.P0) {
                            if (z) {
                                t62 t62Var = chatAttachAlertPhotoLayout.Q;
                                if (t62Var != null) {
                                    chatAttachAlertPhotoLayout.p0 = Boolean.valueOf(t62Var.isFrontface());
                                    chatAttachAlertPhotoLayout.g0(true);
                                    return;
                                }
                                return;
                            }
                            chatAttachAlertPhotoLayout.w0();
                        }
                    }
                }
            }
        }

        @Override
        public final void draw(Canvas canvas) {
            h78 h78Var;
            pf8 pf8Var;
            Drawable[] drawableArr = PhotoViewer.e9;
            PhotoViewer photoViewer = PhotoViewer.this;
            if (photoViewer.m4 != 0 && !hm.O1() && (pf8Var = photoViewer.c5) != null && pf8Var.m != null) {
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
                    rectF.inset(hm.L(1.0f), hm.L(1.0f));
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
            if (getAlpha() != 0 && (h78Var = this.d) != null) {
                hm.c3(h78Var);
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
                    hm.d3(new Runnable() {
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
            textPaint.setTextSize(hm.L(15.0f));
            textPaint.setTypeface(hm.o());
            textPaint.setColor(-1);
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(-1);
            paint.setStrokeWidth(hm.L(2.0f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            a(0);
        }

        public final void a(int i) {
            String valueOf = String.valueOf(Math.max(1, i));
            int L = hm.L(100.0f);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            TextPaint textPaint = this.b;
            StaticLayout staticLayout = new StaticLayout(valueOf, textPaint, L, alignment, 1.0f, 0.0f, false);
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
            float L = hm.L(14.0f) + measuredHeight;
            RectF rectF = this.f;
            rectF.set(hm.L(1.0f), measuredHeight - hm.L(14.0f), getMeasuredWidth() - hm.L(1.0f), L);
            canvas.drawRoundRect(rectF, hm.L(15.0f), hm.L(15.0f), paint);
            if (this.a != null) {
                this.b.setAlpha((int) ((1.0f - this.n) * 255.0f));
                canvas.save();
                canvas.translate((getMeasuredWidth() - this.d) / 2, (this.n * hm.L(5.0f)) + hm.N(0.2f) + ((getMeasuredHeight() - this.e) / 2));
                this.a.draw(canvas);
                canvas.restore();
                paint.setAlpha((int) (this.n * 255.0f));
                int centerX = (int) rectF.centerX();
                int B = (int) ow6.B(1.0f, this.n, hm.L(5.0f), (int) rectF.centerY());
                canvas.drawLine(hm.L(5.0f) + centerX, B - hm.L(5.0f), centerX - hm.L(5.0f), hm.L(5.0f) + B, paint);
                canvas.drawLine(centerX - hm.L(5.0f), B - hm.L(5.0f), hm.L(5.0f) + centerX, hm.L(5.0f) + B, paint);
            }
        }

        @Override
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            int i = this.h;
            if (i > 0) {
                accessibilityNodeInfo.setContentDescription(nd6.G(i, "PhotosSelected", new Object[0]));
            }
        }

        @Override
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(20.0f) + this.d, hm.L(30.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(40.0f), 1073741824));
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
            j9 = new ed8();
        } else {
            j9 = new qy1(Float.class, "progress", (byte) 2);
        }
        k9 = null;
        l9 = null;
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
        this.y = new hc8(this, (byte) 20);
        this.K = true;
        this.P = true;
        this.Q = false;
        this.a0 = new jb9(0, false);
        this.z0 = new ArrayList();
        this.L0 = new HashMap(3);
        this.M0 = new BackgroundDrawable();
        Paint paint = new Paint();
        this.N0 = paint;
        this.X0 = new ud8[3];
        this.t1 = new hc8(this, (byte) 21);
        this.w1 = new GradientDrawable[2];
        this.x1 = new boolean[2];
        this.y1 = new float[2];
        this.E1 = new Object();
        this.F1 = new Object();
        this.G1 = new Object();
        this.X1 = -8.0f;
        this.t2 = new Rect();
        this.x2 = new rd8(this);
        this.y2 = new xd8(this, (byte) 0);
        this.l3 = true;
        this.m3 = new int[2];
        this.n3 = new int[2];
        this.y3 = new ImageView[3];
        this.A3 = new int[2];
        this.K3 = true;
        this.V3 = -1;
        this.X3 = -10;
        this.a4 = new sc2(this, (byte) 1);
        VideoFramesRewinder videoFramesRewinder = new VideoFramesRewinder();
        this.b4 = videoFramesRewinder;
        this.c4 = new ie8(this, videoFramesRewinder);
        this.d4 = new v20(this);
        this.h4 = new xd8(this, (byte) 1);
        this.i4 = new xd8(this, (byte) 2);
        this.j4 = (float[][]) Array.newInstance(Float.TYPE, 2, 13);
        this.u4 = new hc8(this, (byte) 22);
        this.A4 = new ImageReceiver(null);
        this.B4 = new nm(this, (byte) 6);
        this.C4 = new ImageReceiver(null);
        this.D4 = new fj0(1, new hc8(this, (byte) 23));
        this.E4 = new fj0(1, new hc8(this, (byte) 23));
        this.F4 = new fj0(1, new hc8(this, (byte) 23));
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
        this.o7 = new hc8(this, (byte) 24);
        this.r7 = new qo(new int[]{op7.r, op7.s, op7.W, op7.V, op7.f3});
        this.E7 = new float[]{1.0f};
        this.F7 = new float[]{1.0f};
        this.L7 = new hc8(this, (byte) 25);
        this.T7 = new int[2];
        this.b8 = -1L;
        this.c8 = -1L;
        this.d8 = -1L;
        this.f8 = -1;
        this.K8 = new mn(new hc8(this, (byte) 23), 180L, r53.g);
        this.S8 = new Object();
        this.T8 = new zj6();
        this.Z8 = new RectF();
        this.c9 = new hc8(this, (byte) 26);
        this.d9 = new qd8(this);
        paint.setColor(-16777216);
        paint2.setColor(-1);
        this.B4.T(3);
    }

    public static boolean C0() {
        if (k9 != null) {
            return true;
        }
        return false;
    }

    public static Bitmap E(Bitmap bitmap, dq6 dq6Var, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int i6 = dq6Var.k;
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
            Bitmap createBitmap = Bitmap.createBitmap((int) (dq6Var.e * f), (int) (dq6Var.f * f2), Bitmap.Config.ARGB_8888);
            Matrix matrix = new Matrix();
            matrix.postTranslate((-width) / 2, (-height) / 2);
            if (z && dq6Var.l) {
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
            matrix.postRotate(dq6Var.d + i8);
            matrix.postTranslate(dq6Var.a * f, dq6Var.b * f2);
            float f3 = dq6Var.c;
            matrix.postScale(f3, f3);
            matrix.postTranslate(i4 / 2, i5 / 2);
            new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint(2));
            return createBitmap;
        } catch (Throwable th) {
            fd4.g(th, true);
            return null;
        }
    }

    public static boolean N0(s67 s67Var) {
        if (k9 != null && !k9.B3 && k9.e && s67Var != null && k9.S4 != null && k9.S4.e1() == s67Var.e1() && s67.B0(k9.S4.k) == s67.B0(s67Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean O0(s67 s67Var) {
        if (l9 != null && s67Var != null && l9.S4 != null && l9.S4.e1() == s67Var.e1() && s67.B0(l9.S4.k) == s67.B0(s67Var.k)) {
            return true;
        }
        return false;
    }

    public static boolean P0(s67 s67Var) {
        boolean z;
        if (k9 != null && !k9.B3 && k9.e && !k9.r4 && s67Var != null) {
            s67 s67Var2 = k9.S4;
            if (s67Var2 == null && k9.d != null) {
                s67Var2 = k9.d.V();
            }
            if (s67Var2 != null && s67Var2.e1() == s67Var.e1() && s67.B0(s67Var2.k) == s67.B0(s67Var.k)) {
                z = true;
                if (z && l9 != null) {
                    if (l9.e && !l9.r4 && s67Var != null && l9.S4 != null && l9.S4.e1() == s67Var.e1() && s67.B0(l9.S4.k) == s67.B0(s67Var.k)) {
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
        if (k9 != null && k9.e && !k9.r4 && str != null && str.equals(k9.d5)) {
            return true;
        }
        return false;
    }

    public static boolean R0(TLRPC.BotInlineResult botInlineResult) {
        if (k9 != null && k9.e && !k9.r4 && botInlineResult != null && k9.X4 != null && botInlineResult.id == k9.X4.id) {
            return true;
        }
        return false;
    }

    public static boolean S0(TLRPC.FileLocation fileLocation) {
        if (k9 != null && k9.e && !k9.r4 && fileLocation != null) {
            if (k9.Y4 == null || fileLocation.local_id != k9.Y4.f.local_id || fileLocation.volume_id != k9.Y4.f.volume_id || fileLocation.dc_id != k9.Y4.a) {
                if (k9.Z4 != null && fileLocation.local_id == k9.Z4.f.local_id && fileLocation.volume_id == k9.Z4.f.volume_id && fileLocation.dc_id == k9.Z4.a) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static int T(eq6 eq6Var) {
        if (eq6Var.d()) {
            return hm.Y0(false);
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
        if (Build.VERSION.SDK_INT >= 31 && rha.X && rha.o() >= 2 && !hm.m0) {
            return true;
        }
        return false;
    }

    public static boolean a2(s67 s67Var) {
        if (s67Var != null && s67.K4(s67Var.k)) {
            if (s67Var.z0 || s67Var.y0 || s67Var.D2(true) || (s67Var.B() && rha.x0)) {
                boolean z = rha.a;
                if (ga6.e(1024)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String o0(ep5 ep5Var) {
        if (ep5Var != null && ep5Var.p == 2) {
            return "mp4";
        }
        return null;
    }

    public static PhotoViewer r0() {
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2 = k9;
        if (photoViewer2 == null) {
            synchronized (PhotoViewer.class) {
                photoViewer = k9;
                if (photoViewer == null) {
                    photoViewer = new PhotoViewer();
                    k9 = photoViewer;
                }
            }
            return photoViewer;
        }
        return photoViewer2;
    }

    public static CharSequence s1(s67 s67Var) {
        if (s67Var.k == null) {
            return "";
        }
        Spannable A5 = s67.A5(uw3.m(new SpannableStringBuilder(s67Var.k.translatedText.text), brb.o2.getFontMetricsInt(), false, null, 0), s67Var.k.translatedText.entities, brb.o2.getFontMetricsInt(), false);
        if (s67.M(A5)) {
            try {
                hm.c(A5, 5, false, true);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        s67.h(s67Var.O3(), A5, true, 0, 0, true);
        s67.b(A5, s67Var.k.translatedText.entities, s67Var.O3(), true, true, true, 0);
        if (s67.K4(s67Var.k)) {
            s67.h(s67Var.O3(), A5, true, 3, (int) s67Var.L0(), false);
        } else if (s67Var.I3() || s67.Q4(s67Var.k)) {
            s67.h(s67Var.O3(), A5, true, 4, (int) s67Var.L0(), false);
        }
        return A5;
    }

    public static String x0() {
        File z = ad4.z(4);
        return new File(z, rha.p() + "_temp.jpg").getAbsolutePath();
    }

    public final void A() {
        boolean z = this.E2;
        xg8 xg8Var = this.V8;
        if (z) {
            xg8Var.a(new bn0((byte) 21));
            hm.c3(new hc8(this, (byte) 14));
            return;
        }
        xg8Var.a(new nc8(this, (byte) 3));
    }

    public final int A0() {
        int measuredHeight;
        int g0 = g0();
        kf8 kf8Var = this.f0;
        if (kf8Var != null && (measuredHeight = kf8Var.getMeasuredHeight()) > 0) {
            return Math.min(g0, measuredHeight);
        }
        return g0;
    }

    public final void A1() {
        if (!J0()) {
            s67 s67Var = this.S4;
            if (s67Var == null || !s67Var.q4()) {
                xd8 xd8Var = this.y2;
                hm.r(xd8Var);
                hm.d3(xd8Var, 3000L);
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
                tf8 tf8Var = this.p1;
                Property property = View.ALPHA;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(tf8Var, property, f3));
                tf8 tf8Var2 = this.p1;
                Property property2 = View.TRANSLATION_Y;
                if (z) {
                    f4 = 0.0f;
                } else {
                    f4 = -hm.L(10.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(tf8Var2, property2, f4));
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
                    this.C1.addListener(new ge8(this, (byte) 4));
                }
                this.C1.setDuration(200L);
                this.C1.start();
                return;
            }
            tf8 tf8Var3 = this.p1;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            tf8Var3.setAlpha(f);
            tf8 tf8Var4 = this.p1;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -hm.L(10.0f);
            }
            tf8Var4.setTranslationY(f2);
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
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        int i3;
        if (i == 0) {
            float f3 = 1.0f - f;
            this.U0.setTranslationY(hm.L(36.0f) * f3);
            this.U0.setAlpha(f);
            fa5 fa5Var = this.U0;
            int i4 = 8;
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fa5Var.setVisibility(i2);
            if (this.g2) {
                jp0 jp0Var = this.Q0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                jp0Var.setVisibility(i3);
                this.Q0.setAlpha(f3);
                this.Q0.setTranslationY(hm.L(36.0f) * f);
                kj3 kj3Var = this.T0;
                if (i5 < 0) {
                    i4 = 0;
                }
                kj3Var.setVisibility(i4);
                this.T0.setAlpha(f3);
                this.T0.setTranslationY(hm.L(36.0f) * f);
            }
        }
    }

    public final boolean B0() {
        if (b0(true) != 0) {
            return true;
        }
        return false;
    }

    public final void B1(long j) {
        q49 y;
        hf8 hf8Var = this.W4;
        ArrayList arrayList = hf8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ohc ohcVar = (ohc) hf8Var.e.get(i);
                if (ohcVar.a == 0 && (ohcVar.b & 1) != 0) {
                    View view = ohcVar.I;
                    if ((view instanceof df0) && (y = ((df0) view).getImageReceiver().y()) != null) {
                        long j2 = this.s8;
                        long j3 = 0;
                        if (j2 > 0) {
                            j3 = j2 / 1000;
                        }
                        y.P(j - j3);
                    }
                }
            }
        }
    }

    public final void B2() {
        boolean z;
        mic micVar;
        mic micVar2;
        if (this.G2 == null) {
            xe8 xe8Var = this.g0;
            if (xe8Var != null && xe8Var.y) {
                z = xe8Var.H;
            } else {
                return;
            }
        } else {
            z = this.P3;
        }
        m();
        hm.r(this.y2);
        if (z) {
            p1();
        } else {
            if (this.s1) {
                if (Math.abs(this.Y7.getProgress() - this.Y7.getRightProgress()) < 0.01f || ((micVar2 = this.G2) != null && micVar2.S() == this.G2.U())) {
                    D1(this.Y7.getLeftProgress());
                }
            } else {
                if (Math.abs(this.q3.c() - this.Y7.getRightProgress()) < 0.01f || ((micVar = this.G2) != null && micVar.S() == this.G2.U())) {
                    D1(0.0f);
                }
                A1();
            }
            r1();
        }
        this.f0.invalidate();
    }

    public final void C() {
        if (this.D1 != null) {
            return;
        }
        ta8 ta8Var = new ta8(this.F, this.w2);
        this.D1 = ta8Var;
        ta8Var.setVisibility(8);
        this.D1.a();
        this.f0.addView(this.D1, this.f0.indexOfChild(this.X7) - 1, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.D1.setDelegate(new dd8(this));
    }

    public final void C1(long j) {
        xe8 xe8Var = this.g0;
        if (xe8Var != null && xe8Var.y) {
            xe8Var.i(j);
        } else {
            mic micVar = this.G2;
            if (micVar != null) {
                micVar.o0(j);
            }
        }
        Q2();
    }

    public final void C2() {
        View view = this.T3;
        if (view != null) {
            ud8 ud8Var = this.X0[0];
            int i = ud8Var.h;
            if (ud8Var.p && (i == 3 || i == 4 || i == 2 || i == 1)) {
                if (i == 3) {
                    view.setContentDescription(nd6.M0(2131754925, "AccActionPlay"));
                } else if (i == 2) {
                    view.setContentDescription(nd6.M0(2131754934, "AccActionDownload"));
                } else if (i == 1) {
                    view.setContentDescription(nd6.M0(2131754937, "AccActionCancelDownload"));
                } else {
                    view.setContentDescription(nd6.M0(2131754926, "AccActionPause"));
                }
                this.T3.setVisibility(0);
                return;
            }
            view.setVisibility(4);
        }
    }

    @Override
    public final void D() {
        E0();
    }

    public final void D0() {
        if (this.Y8) {
            this.Y8 = false;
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
        mic micVar = this.G2;
        if (micVar != null) {
            micVar.o0(f * ((float) micVar.U()));
            return;
        }
        xe8 xe8Var = this.g0;
        if (xe8Var != null) {
            xe8Var.i(f * xe8Var.getVideoDuration());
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
                f = Math.max(f, hm.L(48.0f));
            }
            CounterView counterView = this.P0;
            if (counterView != null && counterView.getVisibility() == 0) {
                f = Math.max(f, hm.L(100.0f));
            }
            nf8 nf8Var = this.N;
            ValueAnimator valueAnimator = nf8Var.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                nf8Var.n = null;
            }
            nf8Var.r = f;
            nf8Var.c[0].setRightPadding((int) f);
            nf8Var.d.setRightPadding(f);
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
        if (this.A8 > 1048576000) {
            return this.f8 - 1;
        }
        SharedPreferences f1 = ye7.f1();
        int i2 = this.f8;
        while (i2 < 5) {
            Locale locale = Locale.US;
            int i3 = f1.getInt("compress_video_" + i2, -1);
            if (i3 >= 0) {
                return Math.min(i3, 2);
            }
            i2++;
        }
        sr3 q = sr3.q(this.U);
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
        if (this.v7) {
            charSequence = this.w7;
        } else if (obj instanceof lq6) {
            charSequence = ((lq6) obj).a;
        } else if (!(obj instanceof TLRPC.BotInlineResult) && (obj instanceof pq6)) {
            charSequence = ((pq6) obj).I;
        } else {
            charSequence = null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            d0().setText("");
        } else {
            d0().setText(hn.cloneSpans(charSequence, 3));
        }
        gv3 editText = d0().f.getEditText();
        zv1 zv1Var = this.k4;
        if (zv1Var != null && ((encryptedChat = zv1Var.h) == null || hm.W0(encryptedChat.layer) >= 101)) {
            z = true;
        } else {
            z = false;
        }
        editText.setAllowTextEntitiesIntersection(z);
    }

    public final void F() {
        dq6 dq6Var;
        int width;
        int width2;
        if (this.O1 != null) {
            return;
        }
        if (this.d2 == 1) {
            dq6Var = new dq6();
            dq6Var.k = this.E1.i;
        } else {
            dq6Var = this.W4.c;
        }
        dq6 dq6Var2 = dq6Var;
        int q = this.B4.q();
        int o = this.B4.o();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(q, o, config);
        h6b h6bVar = this.o5;
        if (h6bVar != null && h6bVar.getSourceBitmap() != null) {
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
            RectF rectF = hm.P;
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
            RectF rectF2 = hm.P;
            rectF2.set(((-n.getWidth()) / 2.0f) * f2, ((-n.getHeight()) / 2.0f) * f2, (n.getWidth() / 2.0f) * f2, (n.getHeight() / 2.0f) * f2);
            canvas2.drawBitmap(n, (Rect) null, rectF2, new Paint(3));
        }
        qe8 qe8Var = new qe8(this, this.E, this.U, createBitmap2, createBitmap, this.B4.V, dq6Var2);
        this.O1 = qe8Var;
        qe8Var.s.setOnClickListener(new ic8(this, (byte) 5));
        this.O1.w.setOnClickListener(new ic8(this, (byte) 6));
        this.O1.setEraser(this.N1);
        int indexOfChild = this.f0.indexOfChild(this.t5) - 1;
        if (indexOfChild < 0) {
            indexOfChild = this.f0.getChildCount();
        }
        this.f0.addView(this.O1, indexOfChild, dve.c(-1.0f, -1));
        this.P1 = false;
    }

    public final void F0() {
        ta8 ta8Var = this.D1;
        if (ta8Var != null) {
            ta8Var.b(null, 0, false, false, null, null, null);
            if (this.d2 != 1) {
                return;
            }
            CropAreaView cropAreaView = this.D1.b.a;
            cropAreaView.f(true, false);
            cropAreaView.setDimVisibility(true);
            cropAreaView.invalidate();
            this.D1.setVisibility(0);
            this.D1.setAlpha(1.0f);
            i53 i53Var = this.D1.b;
            i53Var.q();
            CropAreaView cropAreaView2 = i53Var.a;
            cropAreaView2.setDimVisibility(true);
            cropAreaView2.f(true, true);
            cropAreaView2.invalidate();
            this.u2 = true;
        }
    }

    public final void F1(final boolean z, final int i, final int i2, final boolean z2, final boolean z3, boolean z4) {
        byte b;
        boolean z5;
        qhc qhcVar;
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
        dq6 dq6Var;
        dq6 dq6Var2;
        TLRPC.Chat chat;
        int i3;
        zv1 zv1Var;
        sp5 sp5Var;
        String str2;
        long j;
        String M0;
        TextureView textureView;
        if (!K0() && this.d != null && !this.v2) {
            if (this.d2 == 1) {
                if (!z4 && (sp5Var = this.p2) != null) {
                    TLObject tLObject = sp5Var.a;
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
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f0.getContext());
                    int L = hm.L(8.0f);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.W0 = L;
                    Context context = this.f0.getContext();
                    ?? view = new View(context);
                    ImageReceiver imageReceiver = new ImageReceiver(view);
                    view.a = imageReceiver;
                    ImageReceiver imageReceiver2 = new ImageReceiver(view);
                    view.b = imageReceiver2;
                    rc0 rc0Var = new rc0((wqb) null);
                    view.e = new Path();
                    rc0Var.q(aec.h(aec.t0).f());
                    imageReceiver.U(aec.h(aec.t0).f(), rc0Var, null);
                    imageReceiver2.U(aec.h(aec.t0).f(), rc0Var, null);
                    Drawable drawable = context.getDrawable(2131232062);
                    view.f = drawable;
                    drawable.setAlpha(100);
                    TLObject tLObject2 = this.p2.a;
                    kf8 kf8Var = this.f0;
                    ta8 ta8Var = this.D1;
                    rc0Var.k(tLObject2);
                    imageReceiver.U(tLObject2, rc0Var, null);
                    view.c = kf8Var;
                    view.d = ta8Var;
                    ieVar.W = view;
                    if (this.p2.c == 1) {
                        if (aec.h(this.U).n == j) {
                            ieVar.U = hm.S2(nd6.M0(2131745195, "SetUserPhotoSelfAlertMessage"));
                        } else {
                            ieVar.U = hm.S2(nd6.a0(null, null, 2131745196, str2, str2));
                        }
                        if (this.H4) {
                            M0 = nd6.M0(2131745193, "SetVideo");
                        } else {
                            M0 = nd6.M0(2131745215, "SetPhoto");
                        }
                    } else {
                        if (this.H4) {
                            ieVar.U = hm.S2(nd6.a0(null, null, 2131744017, str2));
                        } else {
                            ieVar.U = hm.S2(nd6.a0(null, null, 2131744028, str2));
                        }
                        M0 = nd6.M0(2131744026, "SuggestPhotoShort");
                    }
                    String str4 = M0;
                    alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), new pw7((byte) 25));
                    alertDialog$Builder.j(str4, new fe() {
                        @Override
                        public final void v(ie ieVar2, int i4) {
                            Drawable[] drawableArr = PhotoViewer.e9;
                            PhotoViewer.this.F1(z, i, i2, z2, z3, true);
                        }
                    });
                    ieVar.J = brb.gh;
                    ieVar.U0 = true;
                    ieVar.j(co2.p(-15461356, 204));
                    ieVar.show();
                    ieVar.o(brb.w0(null, brb.eh, false));
                    ieVar.setOnDismissListener(new ah3(this, (byte) 1));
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
                            fd4.g(th, true);
                            return;
                        }
                    }
                    return;
                }
                e();
            }
            if (!z2 && (zv1Var = this.k4) != null) {
                TLRPC.Chat chat2 = zv1Var.e;
                if (zv1Var.i() != null || ((de2.T(chat2) && chat2.megagroup) || !de2.T(chat2))) {
                    ye7.t1(this.U).X3.edit().putBoolean("silent_" + this.k4.a(), !z).commit();
                }
            }
            qhc l0 = l0();
            if (!this.g7.isEmpty() && (i3 = this.O4) >= 0 && i3 < this.g7.size()) {
                Object obj = this.g7.get(this.O4);
                if (obj instanceof eq6) {
                    ((eq6) obj).s = l0;
                }
            }
            zv1 zv1Var2 = this.k4;
            if (zv1Var2 != null && (chat = zv1Var2.e) != null && this.d2 != 11) {
                if (!this.s1 && l0 == null) {
                    if (!de2.p(chat)) {
                        yqb.x(null, 2131749281, new d41(this.f0, this.w2), null);
                        return;
                    }
                } else if (!de2.u(chat)) {
                    yqb.x(null, 2131749277, new d41(this.f0, this.w2), null);
                    return;
                }
            }
            this.v2 = true;
            if (l0 != null) {
                long j3 = ((float) l0.q) * 0.9f;
                if ((j3 > 2097152000 && !aec.h(this.U).p()) || j3 > 4194304000L) {
                    if (this.b2 != null) {
                        o22 o22Var = this.b2;
                        new j66(6, aec.t0, null, o22Var.c.getContext(), o22Var.Z1).show();
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                if (this.d2 == 11) {
                    Object obj2 = this.g7.get(this.O4);
                    if (obj2 instanceof lq6) {
                        lq6 lq6Var = (lq6) obj2;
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
                        float L2 = i0 - hm.L(20.0f);
                        h6b h6bVar = this.o5;
                        if (h6bVar != null && h6bVar.j0 && h6bVar.getSourceBitmap() != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / L2, createBitmap.getHeight() / L2);
                            g(canvas);
                            this.o5.h(canvas, false, null, false);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / L2, createBitmap.getHeight() / L2);
                            g(canvas);
                            this.B4.h(canvas, null);
                            canvas.restore();
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / L2, createBitmap.getHeight() / L2);
                            g(canvas);
                            this.o5.h(canvas, true, null, false);
                            canvas.restore();
                        } else {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / L2, createBitmap.getHeight() / L2);
                            g(canvas);
                            this.B4.h(canvas, null);
                            canvas.restore();
                        }
                        if (this.x4 != null) {
                            canvas.save();
                            canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                            canvas.scale(createBitmap.getWidth() / L2, createBitmap.getHeight() / L2);
                            g(canvas);
                            ImageReceiver imageReceiver3 = this.B4;
                            canvas.translate((-imageReceiver3.N0) / 2.0f, (-imageReceiver3.O0) / 2.0f);
                            canvas.scale(this.B4.N0 / this.x4.getMeasuredWidth(), this.B4.O0 / this.x4.getMeasuredHeight());
                            this.x4.e = !B0();
                            this.x4.draw(canvas);
                            this.x4.e = true;
                            canvas.restore();
                        }
                        if (B0()) {
                            Matrix matrix = new Matrix();
                            matrix.reset();
                            float f10 = L2 / 2.0f;
                            matrix.preTranslate(f10, f10);
                            if (this.o6 != null) {
                                f6 = hm.R1(0.0f, this.f6, this.k6);
                                f = 2.0f;
                                f2 = hm.R1(this.Z5, this.d6, this.k6);
                                c = 5;
                                f3 = hm.R1(this.a6, this.e6, this.k6);
                                f4 = hm.R1(this.X5, this.c6, this.k6);
                                f5 = hm.R1(this.W5, this.b6, this.k6);
                            } else {
                                f = 2.0f;
                                c = 5;
                                f2 = this.Z5;
                                f3 = this.a6;
                                f4 = this.X5;
                                f5 = this.W5;
                                if (this.m6 != 0) {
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
                            b53 b53Var = this.E1;
                            int i4 = b53Var.i;
                            if (i4 == 90 || i4 == 270) {
                                o = q;
                                q = o;
                            }
                            float f13 = b53Var.j;
                            float f14 = b53Var.k;
                            float f15 = q;
                            float f16 = o;
                            float f17 = f11 / ((int) ((((1.0f - f13) * 0.0f) + f13) * f15));
                            float f18 = (int) ((((1.0f - f14) * 0.0f) + f14) * f16);
                            if (f17 * f18 > f12) {
                                f17 = f12 / f18;
                            }
                            int i5 = this.d2;
                            hf8 hf8Var = this.W4;
                            if (i5 == 1 || b53Var.a) {
                                TextureView textureView2 = this.C2;
                                if (textureView2 != null) {
                                    dq6 dq6Var3 = hf8Var.c;
                                    if (dq6Var3 != null && dq6Var3.l) {
                                        f8 = -1.0f;
                                    } else {
                                        f8 = 1.0f;
                                    }
                                    textureView2.setScaleX(f8);
                                    jf8 jf8Var = this.F2;
                                    if (jf8Var != null) {
                                        jf8Var.setScaleX(this.C2.getScaleX());
                                    }
                                }
                                dq6 dq6Var4 = hf8Var.c;
                                if (dq6Var4 != null) {
                                    f7 = dq6Var4.c;
                                } else {
                                    f7 = 1.0f;
                                }
                                float A = ((f17 / min) / te4.A(f7, 1.0f, 0.0f, 1.0f)) * f7;
                                matrix.preTranslate(b53Var.d * 1.0f, b53Var.e * 1.0f);
                                matrix.preScale(A, A);
                                matrix.preTranslate(yqb.C(b53Var.b, f15, min, 1.0f), yqb.C(b53Var.c, f16, min, 1.0f));
                                float f19 = b53Var.g + i4;
                                if (f19 > 180.0f) {
                                    f19 -= 360.0f;
                                }
                                matrix.preRotate(f19);
                            }
                            if (!this.g7.isEmpty() && (dq6Var2 = hf8Var.c) != null && dq6Var2.l) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (f6 > 0.0f) {
                                matrix.preScale(1.0f - (f6 * f), 1.0f);
                                matrix.preSkew(0.0f, te4.z(1.0f, f6, 4.0f * f6, 0.25f));
                            }
                            ImageReceiver imageReceiver4 = this.B4;
                            matrix.preTranslate((-imageReceiver4.N0) / f, (-imageReceiver4.O0) / f);
                            ImageReceiver imageReceiver5 = this.B4;
                            matrix.preScale(imageReceiver5.N0, imageReceiver5.O0);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = lq6Var.p;
                            int size = arrayList2.size();
                            int i6 = 0;
                            String str5 = null;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                int i7 = i6 + 1;
                                ohc a = ((ohc) obj3).a();
                                float f20 = a.c;
                                float f21 = a.d;
                                float f22 = a.f + f20;
                                float f23 = a.g + f21;
                                ArrayList arrayList3 = arrayList2;
                                float[] fArr = new float[8];
                                fArr[0] = f20;
                                fArr[1] = f21;
                                fArr[2] = f22;
                                fArr[3] = f21;
                                fArr[4] = f22;
                                fArr[c] = f23;
                                fArr[6] = f20;
                                fArr[7] = f23;
                                matrix.mapPoints(fArr);
                                float f24 = L2;
                                a.f = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d))) / f24;
                                float sqrt = ((float) Math.sqrt(Math.pow(fArr[1] - fArr[7], 2.0d) + Math.pow(fArr[0] - fArr[6], 2.0d))) / f24;
                                a.g = sqrt;
                                a.c = (((fArr[0] + fArr[4]) / f) / f24) - (a.f / f);
                                a.d = (((fArr[1] + fArr[c]) / f) / f24) - (sqrt / f);
                                a.v = 1.0f;
                                a.A = true;
                                if (lq6Var.w && (dq6Var = lq6Var.A) != null) {
                                    a.e = (float) (a.e - ((dq6Var.k / 180.0f) * 3.141592653589793d));
                                }
                                a.e = (float) (a.e - ((this.a6 / 180.0f) * 3.141592653589793d));
                                arrayList.add(a);
                                TLRPC.Document document = a.B;
                                if (document != null && str5 == null) {
                                    str5 = s67.V(document, null, null);
                                }
                                arrayList2 = arrayList3;
                                L2 = f24;
                                i6 = i7;
                            }
                            qhc qhcVar2 = new qhc();
                            qhcVar2.I = true;
                            qhcVar2.k = 512;
                            qhcVar2.h = 512;
                            qhcVar2.l = 512;
                            qhcVar2.i = 512;
                            qhcVar2.G = arrayList;
                            long k = Utilities.k(lq6Var.t, 2999L, 800L);
                            qhcVar2.r = k;
                            qhcVar2.v = k;
                            qhcVar2.m = 200000;
                            qhcVar2.n = 30;
                            z5 = true;
                            qhcVar2.N = true;
                            qhcVar2.q = 262144L;
                            qhcVar = qhcVar2;
                            str = str5;
                        } else {
                            z5 = true;
                            qhcVar = null;
                            str = null;
                        }
                        TLRPC.PhotoSize V = dp5.V(createBitmap, Bitmap.CompressFormat.WEBP, 512.0f, 512.0f, 100);
                        ad4.G(aec.t0);
                        String file = ad4.J(V, "webp", z5, z5).toString();
                        if (qhcVar != null) {
                            qhcVar.o = file;
                        }
                        ArrayList arrayList4 = this.q5;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.q5 = arrayList4;
                        }
                        if (arrayList4.isEmpty()) {
                            String str6 = this.o5.d0;
                            if (str6 != null && uw3.g(str6) != null) {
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
                        xx2 e = xx2.e();
                        h6b h6bVar2 = this.o5;
                        ArrayList arrayList6 = this.q5;
                        ce8 ce8Var = new ce8(this, file, qhcVar, lq6Var, z, i, i2, z3);
                        tx2 tx2Var = e.U;
                        Activity W = hm.W(h6bVar2.getContext());
                        if (W != null) {
                            e.m(W);
                            e.l(ce8Var);
                            ?? obj4 = new Object();
                            obj4.a = file;
                            obj4.g = qhcVar;
                            e.o = arrayList6;
                            e.j(null, obj4, null, null, null, 3, false, null, new f73(), 0);
                            hm.r(tx2Var);
                            hm.d3(tx2Var, 16L);
                            return;
                        }
                        return;
                    }
                }
                b = 5;
                this.d.L(this.O4, l0, z, i, i2, z3);
            } else {
                b = 5;
                this.d.c(l0);
            }
            if (this.P) {
                if (this.Q) {
                    hm.d3(new wc8(this, b), 200L);
                } else {
                    z(false, false);
                }
            }
        }
    }

    public final void F2() {
        int i;
        s67 s67Var;
        TLRPC.Message message;
        ArrayList arrayList = this.X6;
        if (!arrayList.isEmpty() && (i = this.P4) >= 0 && i < arrayList.size() && (s67Var = (s67) arrayList.get(this.P4)) != null) {
            if (this.m5 && (message = s67Var.k) != null && message.translatedText != null && TextUtils.equals(message.translatedToLanguage, s6c.H0())) {
                J1(s67Var, s1(s67Var), false, true);
            } else {
                J1(s67Var, s67Var.z, this.m5, true);
            }
        }
    }

    public final void G() {
        int q;
        int o;
        dq6 dq6Var;
        Bitmap n;
        if (this.M1 == null) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                mhc mhcVar = (mhc) textureView;
                q = mhcVar.getVideoWidth();
                o = mhcVar.getVideoHeight();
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
            hf8 hf8Var = this.W4;
            boolean z = true;
            if (i == 1) {
                dq6Var = new dq6();
                dq6Var.k = this.E1.i;
            } else {
                dq6Var = hf8Var.c;
            }
            dq6 dq6Var2 = dq6Var;
            nz5 nz5Var = new nz5(this.h0, false, new nc8(this, (byte) 2));
            nz5Var.f = true;
            nz5Var.g = true;
            this.L1 = nz5Var;
            if (this.t4 == 3) {
                z = false;
            }
            nz5Var.b(z);
            Activity activity = this.E;
            int i2 = this.U;
            if (this.s1) {
                n = null;
            } else {
                n = this.B4.n();
            }
            re8 re8Var = new re8(this, activity, activity, i2, bitmap2, n, this.B4.V, hf8Var.e, dq6Var2, new hc8(this, (byte) 11), this.w2);
            this.M1 = re8Var;
            jm0 c = this.Z.c(re8Var.S0, null, false);
            c.q(swd.i(this.w2));
            re8Var.setBlurredBackgroundDrawableForTools(c);
            this.f0.addView(this.M1.getView(), dve.c(-1.0f, -1));
            this.M1.setOnDoneButtonClickedListener(new hc8(this, (byte) 12));
            this.M1.getCancelView().setOnClickListener(new ic8(this, (byte) 9));
            this.M1.v0(hm.L(126.0f));
            this.M1.setOffsetTranslationX(-hm.L(12.0f));
        }
    }

    public final void G0(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.G0(int):void");
    }

    public final void G1(sp5 sp5Var) {
        String str;
        int i;
        TLRPC.User user;
        this.p2 = sp5Var;
        if (this.d2 == 1) {
            if (T2()) {
                this.o0.setVisibility(0);
                this.T0.setVisibility(8);
            } else {
                this.T0.setVisibility(0);
                this.o0.setVisibility(8);
            }
            if (sp5Var != null && (user = sp5Var.b) != null && sp5Var.c == 1 && this.p2.d) {
                boolean z = sp5Var.e;
                ta8 ta8Var = this.D1;
                String str2 = user.first_name;
                if (z) {
                    ta8Var.setSubtitle(nd6.a0(null, null, 2131745208, str2));
                } else {
                    ta8Var.setSubtitle(nd6.a0(null, null, 2131745209, str2));
                }
            } else {
                this.D1.setSubtitle(null);
            }
        }
        if (sp5Var != null) {
            if (sp5Var.c == 2) {
                if (sp5Var.e) {
                    str = "SuggestVideo";
                    i = 2131744018;
                } else {
                    str = "SuggestPhoto";
                    i = 2131744029;
                }
                X1(nd6.M0(i, str));
            }
            if (sp5Var.e) {
                this.Z7.setText(nd6.M0(2131745231, "SetCover"));
            }
            this.G.setBackground(null);
            this.G.setElevation(2.0f);
        }
    }

    public final void G2() {
        int i = brb.qg;
        int y0 = y0(i);
        kj3 kj3Var = this.T0;
        if (kj3Var != null) {
            kj3Var.k();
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
        tb2 tb2Var = this.V0;
        if (tb2Var != null) {
            ((TextView) tb2Var.b).setTextColor(y0);
        }
        tb2 tb2Var2 = this.V7;
        if (tb2Var2 != null) {
            ((TextView) tb2Var2.b).setTextColor(y0);
        }
        re8 re8Var = this.M1;
        if (re8Var != null) {
            re8Var.updateColors();
        }
        kb8 kb8Var = this.J1;
        if (kb8Var != null) {
            ImageView imageView6 = kb8Var.C0;
            ImageView imageView7 = kb8Var.B0;
            ImageView imageView8 = kb8Var.A0;
            wqb wqbVar = kb8Var.J0;
            TextView textView = kb8Var.h0;
            if (textView != null) {
                textView.setTextColor(brb.v0(i, wqbVar));
            }
            if (imageView8 != null && imageView8.getColorFilter() != null) {
                imageView8.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), mode));
            }
            if (imageView7 != null && imageView7.getColorFilter() != null) {
                imageView7.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), mode));
            }
            if (imageView6 != null && imageView6.getColorFilter() != null) {
                imageView6.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), mode));
            }
            kb8Var.f();
        }
        yd8 yd8Var = this.V1;
        if (yd8Var != null) {
            yd8Var.H(this.w2);
        }
        zd8 zd8Var = this.W1;
        if (zd8Var != null) {
            zd8Var.H(this.w2);
        }
        vd8 vd8Var = this.Y7;
        if (vd8Var != null) {
            vd8Var.invalidate();
        }
        tf8 tf8Var = this.p1;
        if (tf8Var != null) {
            int childCount = tf8Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.p1.getChildAt(i2);
                if (childAt instanceof xb8) {
                    ((xb8) childAt).c.b(brb.W9, brb.X9, brb.V9);
                }
            }
        }
        od8 od8Var = this.U3;
        if (od8Var != null) {
            od8Var.S0(true);
        }
    }

    public final void H() {
        uf8 uf8Var = new uf8(this.f0.getContext(), this);
        this.i3 = uf8Var;
        this.f0.addView(uf8Var, dve.e(-1, 48, 83));
        dj4 dj4Var = new dj4(this, (byte) 27);
        he8 he8Var = new he8(this, dj4Var);
        tb tbVar = new tb((byte) 26, this.f0.getContext(), this);
        this.r3 = tbVar;
        tbVar.setAccessibilityDelegate(he8Var);
        this.r3.setImportantForAccessibility(1);
        this.i3.addView(this.r3, dve.c(-1.0f, -1));
        uic uicVar = new uic(this.r3);
        this.q3 = uicVar;
        uicVar.z = hm.L(2.0f);
        uic uicVar2 = this.q3;
        uicVar2.k = 872415231;
        uicVar2.l = 872415231;
        uicVar2.m = -1;
        uicVar2.n = -1;
        uicVar2.A = 1509949439;
        uicVar2.j = dj4Var;
        je8 je8Var = new je8(this, this.f0.getContext(), new oc8(this));
        this.s3 = je8Var;
        je8Var.setAlpha(0.0f);
        this.f0.addView(this.s3, dve.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 58.0f));
        yoa yoaVar = new yoa(this.f0.getContext());
        this.o3 = yoaVar;
        yoaVar.setTextColor(-1);
        this.o3.setGravity(53);
        this.o3.setTextSize(14);
        this.o3.setImportantForAccessibility(2);
        this.i3.addView(this.o3, dve.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(this.f0.getContext());
        this.p3 = imageView;
        imageView.setImageResource(2131232258);
        this.p3.setContentDescription(nd6.M0(2131754719, "AccExitFullscreen"));
        this.p3.setScaleType(ImageView.ScaleType.CENTER);
        this.p3.setBackground(brb.f0(1090519039, 1, -1));
        this.p3.setVisibility(4);
        this.i3.addView(this.p3, dve.e(48, 48, 53));
        this.p3.setOnClickListener(new vc8(this, (byte) 6));
    }

    public final void H0() {
        h6b h6bVar = this.o5;
        if (h6bVar == null || !h6bVar.W) {
            jb9 jb9Var = this.a0;
            if (jb9Var != null) {
                Iterator it = jb9Var.iterator();
                while (it.hasNext()) {
                    hm0 hm0Var = ((jm0) it.next()).h0;
                    if (hm0Var != null) {
                        hm0Var.h = true;
                    }
                }
            }
            jb9 jb9Var2 = this.b0;
            if (jb9Var2 != null) {
                Iterator it2 = jb9Var2.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
            }
            yd8 yd8Var = this.V1;
            if (yd8Var != null) {
                yd8Var.m();
            }
            zd8 zd8Var = this.W1;
            if (zd8Var != null) {
                zd8Var.m();
            }
            cf8 cf8Var = this.s5;
            if (cf8Var != null) {
                cf8Var.invalidate();
            }
            cf8 cf8Var2 = this.u5;
            if (cf8Var2 != null) {
                cf8Var2.invalidate();
            }
            cf8 cf8Var3 = this.v5;
            if (cf8Var3 != null) {
                cf8Var3.invalidate();
            }
            cf8 cf8Var4 = this.w5;
            if (cf8Var4 != null) {
                cf8Var4.invalidate();
            }
            cf8 cf8Var5 = this.x5;
            if (cf8Var5 != null) {
                cf8Var5.invalidate();
            }
            vd8 vd8Var = this.Y7;
            if (vd8Var != null && vd8Var.f0) {
                vd8Var.invalidate();
            }
            kf8 kf8Var = this.f0;
            if (kf8Var != null) {
                kf8Var.invalidate();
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
        kf8 kf8Var;
        int i;
        if (this.d2 != 1 && (kf8Var = this.f0) != null) {
            if (!z) {
                if (kf8Var.getPaddingLeft() <= 0 && this.f0.getPaddingRight() <= 0) {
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

    public final void I(nq6 nq6Var) {
        ym0 ym0Var;
        if (this.C2 == null) {
            ne8 ne8Var = new ne8((byte) 0, this.E, this);
            this.z2 = ne8Var;
            ne8Var.setWillNotDraw(false);
            this.z2.setVisibility(4);
            this.f0.addView(this.z2, 0, dve.e(-1, -1, 17));
            this.E2 = false;
            if (this.g7.isEmpty()) {
                if (this.b && this.T2 == null) {
                    this.D2 = new SurfaceView(this.E);
                    this.E2 = true;
                } else {
                    this.C2 = new TextureView(this.E);
                }
            } else {
                mhc mhcVar = new mhc(this.G2, this.E);
                this.c0.e();
                tm0 tm0Var = this.c0;
                mhcVar.s = tm0Var;
                vg4 vg4Var = mhcVar.b;
                if (vg4Var != null && (ym0Var = vg4Var.J) != null) {
                    tm0 tm0Var2 = ym0Var.t;
                    if (tm0Var2 != null && tm0Var2.m != null) {
                        tm0Var2.m = null;
                    }
                    ym0Var.t = tm0Var;
                    if (tm0Var != null && tm0Var.m != ym0Var) {
                        tm0Var.m = ym0Var;
                        tm0Var.d();
                    }
                }
                if (nq6Var != null) {
                    mhcVar.setDelegate(new sc8(nq6Var, (byte) 0));
                }
                this.C2 = mhcVar;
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
                this.z2.addView(this.C2, dve.e(-1, -1, 17));
            } else {
                this.z2.addView(this.D2, dve.e(-1, -1, 17));
            }
            jf8 jf8Var = new jf8(this.E, this);
            this.F2 = jf8Var;
            jf8Var.setPivotX(0.0f);
            this.F2.setPivotY(0.0f);
            this.F2.setScaleType(ImageView.ScaleType.FIT_XY);
            this.z2.addView(this.F2, dve.e(-1, -1, 17));
            if (this.d2 == 1) {
                View view = new View(this.E);
                this.A2 = view;
                view.setBackgroundColor(-1);
                this.A2.setAlpha(0.0f);
                this.z2.addView(this.A2, dve.e(-1, -1, 17));
            }
        }
    }

    public final void I0() {
        xg8 xg8Var = this.V8;
        if (xg8Var != null) {
            xg8Var.e();
        }
    }

    public final void I1() {
        mhc mhcVar;
        mhc mhcVar2;
        if (!this.h2 && this.d2 == 1) {
            if (!this.s1 || ((mhcVar2 = (mhc) this.C2) != null && mhcVar2.getVideoWidth() > 0 && mhcVar2.getVideoHeight() > 0)) {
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
                    ta8 ta8Var = this.D1;
                    if (this.s1) {
                        mhcVar = (mhc) this.C2;
                    } else {
                        mhcVar = null;
                    }
                    ta8Var.b(bitmap, i2, false, false, this.E1, mhcVar, this.W4.c);
                }
            }
        }
    }

    public final void I2(float f) {
        int i0;
        int g0;
        boolean z;
        View view;
        ne8 ne8Var = this.z2;
        if (ne8Var != null && ne8Var.getVisibility() == 0 && this.H3) {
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
        dq6 dq6Var = this.W4.c;
        if (dq6Var != null) {
            f2 *= dq6Var.e;
            f3 *= dq6Var.f;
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
        re8 re8Var = this.M1;
        if (re8Var != null) {
            if (f <= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout = re8Var.n1;
            boolean z2 = !z;
            if (re8Var.S1 != z2) {
                re8Var.S1 = z2;
                linearLayout.animate().cancel();
                ViewPropertyAnimator animate = linearLayout.animate();
                if (!z) {
                    f4 = 1.0f;
                }
                um8.t(animate.alpha(f4), r53.h, 240L);
            }
        }
    }

    public final boolean J() {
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
        this.o6.setInterpolator(r53.f);
        this.o6.addListener(new ge8(this, (byte) 0));
        this.o6.start();
        g53 g53Var = this.D1.b.M;
        if (g53Var != null) {
            z = g53Var.j;
        }
        return !z;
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
            fd4.g(e, true);
            return false;
        }
    }

    public final void J1(s67 s67Var, CharSequence charSequence, boolean z, boolean z2) {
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
        SpannableStringBuilder cloneSpans = hn.cloneSpans(charSequence, 3);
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
                        this.Q0.addView(this.R1, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 76.0f, 48.0f));
                    }
                } else {
                    if (this.U1 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(this.f0.getContext());
                        this.a2 = frameLayout2;
                        this.R1.setContainer(frameLayout2);
                        se8 se8Var = new se8(this, this.f0.getContext(), this.R1, this.a2, (byte) 0);
                        this.U1 = se8Var;
                        this.R1.setScrollView(se8Var);
                        this.a2.setClipChildren(false);
                        this.U1.addView(this.a2, new ViewGroup.LayoutParams(-1, -2));
                        this.f0.addView(this.U1, dve.e(-1, -1, 80));
                    }
                    if (this.R1.getParent() != this.a2) {
                        this.Q0.removeView(this.R1);
                        this.R1.setMeasureAllChildren(true);
                        this.a2.addView(this.R1, -1, -2);
                        this.s3.bringToFront();
                    }
                    if (s67Var != null && s67Var.q4()) {
                        if (this.S1 == null) {
                            FrameLayout frameLayout3 = new FrameLayout(this.F);
                            this.S1 = frameLayout3;
                            frameLayout3.setBackground(brb.Z(620756991, 369098751, 8, 8));
                            s1f.b(this.S1, 0.05f, 1.25f);
                            TextView textView = new TextView(this.F);
                            this.T1 = textView;
                            textView.setTextSize(1, 14.0f);
                            this.T1.setTextColor(-1);
                            this.T1.setTypeface(hm.o());
                            this.S1.addView(this.T1, dve.e(-2, -2, 17));
                            this.S1.setOnClickListener(new ic8(this, (byte) 4));
                        }
                        hm.B2(this.S1);
                        this.T1.setText(s67Var.Y0);
                        this.a2.addView(this.S1, dve.d(-1, 44.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
                        this.R1.setPadding(0, 0, 0, hm.L(64.0f));
                        this.S1.bringToFront();
                    } else {
                        FrameLayout frameLayout4 = this.S1;
                        if (frameLayout4 != null) {
                            hm.B2(frameLayout4);
                            this.R1.setPadding(0, 0, 0, 0);
                        }
                    }
                }
                boolean isEmpty = TextUtils.isEmpty(cloneSpans);
                boolean isEmpty2 = TextUtils.isEmpty(this.R1.getCurrentView().getText());
                gf8 gf8Var = this.R1;
                if (z2) {
                    currentView = gf8Var.getNextView();
                } else {
                    currentView = gf8Var.getCurrentView();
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
                        Point point = hm.q;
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
                        TransitionSet duration = new TransitionSet().addTransition(new te8(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new te8(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
                        if (!isEmpty2) {
                            this.U1.l0 = true;
                            duration.addTransition(new ve8(this, (byte) 0));
                        } else if (!isEmpty) {
                            duration.addTarget((View) this.R1);
                        }
                        TransitionManager.beginDelayedTransition(this.U1, duration);
                    }
                    z4 = true;
                } else {
                    this.R1.getCurrentView().setText((CharSequence) null);
                    se8 se8Var2 = this.U1;
                    if (se8Var2 != null) {
                        se8Var2.scrollTo(0, 0);
                    }
                    z4 = false;
                }
                if (!isEmpty) {
                    brb.J(null, true);
                    if (s67Var == null || !this.m5 || (message = s67Var.k) == null || message.translatedText == null || !TextUtils.equals(message.translatedToLanguage, s6c.H0())) {
                        if (s67Var != null && !s67Var.k.entities.isEmpty()) {
                            SpannableString spannableString = new SpannableString(cloneSpans);
                            s67Var.c(spannableString, true, false);
                            if (s67.K4(s67Var.k)) {
                                s67.h(s67Var.O3(), spannableString, false, 3, (int) s67Var.L0(), false);
                            }
                            cloneSpans = uw3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        } else {
                            cloneSpans = uw3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                        }
                    }
                    if (s67Var != null && s67Var.q4()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        if (!TextUtils.isEmpty(s67Var.S0)) {
                            spannableStringBuilder.append((CharSequence) s67Var.S0);
                            spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.setSpan(new af8((byte) 0), 0, spannableStringBuilder.length(), 33);
                            spannableStringBuilder.append((CharSequence) "\n");
                        }
                        spannableStringBuilder.append(cloneSpans);
                        cloneSpans = spannableStringBuilder;
                    }
                    this.R1.setTag(cloneSpans);
                    try {
                        gf8 gf8Var2 = this.R1;
                        if (this.q2 != z) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        gf8Var2.a(cloneSpans, z2, z7);
                        se8 se8Var3 = this.U1;
                        if (se8Var3 != null) {
                            se8Var3.H(se8Var3.getWidth(), se8Var3.getHeight());
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    currentView.setScrollY(0);
                    currentView.setTextColor(-1);
                    if (this.K && (!this.s1 || this.Q0.getVisibility() == 0 || this.j7 != null)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    gf8 gf8Var3 = this.R1;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    gf8Var3.setVisibility(i2);
                } else {
                    boolean z10 = this.j2;
                    gf8 gf8Var4 = this.R1;
                    if (z10) {
                        gf8Var4.a(nd6.M0(2131754447, "AddCaption"), z2, false);
                        this.R1.getCurrentView().setTextColor(-1291845633);
                        this.R1.setTag("empty");
                        this.R1.setVisibility(0);
                    } else {
                        gf8Var4.a(null, z2, false);
                        this.R1.getCurrentView().setTextColor(-1);
                        gf8 gf8Var5 = this.R1;
                        if (z4 && !isEmpty2) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        gf8Var5.b(4, z5);
                        this.R1.setTag(null);
                    }
                }
                if (this.R1.getCurrentView() instanceof ff8) {
                    ((ff8) this.R1.getCurrentView()).setLoading(z);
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
        mic micVar = this.G2;
        if (micVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            micVar.s0(z);
        }
        boolean z2 = this.q8;
        c7 c7Var = this.f1;
        if (!z2) {
            c7Var.setEnabled(false);
            this.f1.setClickable(false);
            this.f1.animate().alpha(0.5f).setDuration(180L).start();
            this.Y7.setMode(0);
            return;
        }
        c7Var.setEnabled(true);
        this.f1.setClickable(true);
        this.f1.animate().alpha(1.0f).setDuration(180L).start();
        if (this.r) {
            if (this.e4 == null) {
                this.N.a(nd6.M0(2131744975, "SoundMuted"), true);
            }
            zl7 zl7Var = this.e1;
            zl7Var.e = true;
            zl7Var.invalidateSelf();
            if (this.k1.getTag() != null) {
                this.k1.setAlpha(0.5f);
                this.k1.setEnabled(false);
            }
            int i = this.d2;
            vd8 vd8Var = this.Y7;
            if (i == 1) {
                vd8Var.setMaxProgressDiff(9600.0f / this.o8);
                this.Y7.setMode(1);
                P2();
                return;
            }
            vd8Var.setMaxProgressDiff(1.0f);
            this.Y7.setMode(0);
            return;
        }
        this.N.a(this.J8, true);
        zl7 zl7Var2 = this.e1;
        zl7Var2.e = false;
        zl7Var2.invalidateSelf();
        if (this.k1.getTag() != null) {
            this.k1.setAlpha(1.0f);
            this.k1.setEnabled(true);
        }
        this.Y7.setMaxProgressDiff(1.0f);
        this.Y7.setMode(0);
    }

    public final boolean K(float f, boolean z, Runnable runnable) {
        ta8 ta8Var;
        float f2;
        if (this.o6 == null && (ta8Var = this.D1) != null) {
            ta8Var.b.i();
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
                    dq6 dq6Var = this.W4.c;
                    if (dq6Var != null) {
                        q = (int) (q * dq6Var.e);
                        o = (int) (o * dq6Var.f);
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
            ofFloat.addUpdateListener(new gz1(this, f, this.D1.c.getRotation(), (byte) 4));
            this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat);
            this.o6.setDuration(250L);
            this.o6.setInterpolator(r53.f);
            this.o6.addListener(new sl4(this, f, runnable, (byte) 3));
            this.o6.start();
            if (Math.abs(this.D1.b.getStateOrientation() + f) > 0.01f) {
                return true;
            }
        }
        return false;
    }

    public final boolean K0() {
        vc1 d0 = d0();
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
        boolean z = this.a9;
        RectF rectF = this.Z8;
        if (!z || Math.abs(rectF.left - f5) >= 1.0f || Math.abs(rectF.top - f6) >= 1.0f || Math.abs(rectF.width() - f3) >= 1.0f || Math.abs(rectF.height() - f4) >= 1.0f) {
            rectF.set(f5, f6, f3 + f5, f4 + f6);
            this.a9 = true;
            if (this.V8 != null && !this.b9) {
                this.b9 = true;
                hm.d3(this.c9, 150L);
            }
        }
    }

    public final void L() {
        if (this.E != null && this.h0 != null) {
            xg8 xg8Var = this.V8;
            if (xg8Var != null) {
                this.V8 = null;
                xg8Var.b();
            }
            nba nbaVar = this.I7;
            if (nbaVar != null) {
                nbaVar.a();
                this.I7 = null;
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
                fd4.g(e, true);
            }
            hp5 hp5Var = this.i5;
            if (hp5Var != null) {
                hp5Var.a();
                this.i5 = null;
            }
            this.i0.setImageBitmap(null);
            if (this == l9) {
                l9 = null;
            } else {
                k9 = null;
            }
            a1();
        }
    }

    public final boolean L0() {
        int i;
        if (this.h7 != null && (i = this.O4) >= 0) {
            ArrayList arrayList = this.e7;
            if (i < arrayList.size()) {
                TLRPC.Photo photo = (TLRPC.Photo) arrayList.get(this.O4);
                ep5 ep5Var = (ep5) this.Z6.get(this.O4);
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
                } else if (ep5Var != null) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = ep5Var.f;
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
        if (this.B4.m() == null && !this.g7.isEmpty() && this.d2 != 1) {
            String str = this.B4.R;
            String str2 = this.w4;
            if (str2 == null || !str2.equals(str)) {
                this.v4 = (byte) 0;
                hp5 p = this.B4.p();
                int i = this.B4.V;
                if (str != null && p != null && p.c != null) {
                    Utilities.e.c(new v56(this, p, i, str, (byte) 19));
                }
            }
        }
    }

    public final boolean M0(lf8 lf8Var) {
        if (lf8Var != null) {
            Object g = lf8Var.g();
            if (g instanceof s67) {
                s67 s67Var = (s67) g;
                if (s67Var.k != null) {
                    if (ye7.t1(this.U).F2(s67.B0(s67Var.k)) || s67Var.k.noforwards || s67Var.y2()) {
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
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt(String.format("compress_video_%d", Integer.valueOf(this.f8)), this.e8);
        edit.commit();
        S2();
        P2();
    }

    public final void N1(org.telegram.messenger.ImageReceiver r23, int r24, defpackage.b53 r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.N1(org.telegram.messenger.ImageReceiver, int, b53):void");
    }

    public final void N2() {
        jic jicVar;
        jic jicVar2;
        int i;
        int i2;
        String str;
        jic jicVar3;
        jic Z;
        String str2;
        ArrayList arrayList;
        String str3;
        String str4;
        boolean z;
        String str5;
        String str6;
        String str7;
        s67 s67Var;
        mic micVar;
        jic jicVar4;
        int i3;
        jic jicVar5;
        String str8;
        String str9;
        boolean z2;
        String str10;
        String str11;
        if (this.m7 == null && this.V4 == null && this.U4 != null) {
            L2();
        }
        mic micVar2 = this.G2;
        String str12 = "";
        if (micVar2 != null && micVar2.Y() > 1) {
            this.u0.setRightIcon(2131232065);
            this.J0.setVisibility(8);
            this.y0.setVisibility(0);
            mic micVar3 = this.G2;
            int T = micVar3.T();
            if (T >= 0 && T < micVar3.Y()) {
                jicVar = micVar3.Z(T);
            } else {
                jicVar = null;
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
                textView.setText(nd6.M0(2131746148, null));
                textView.setTypeface(hm.o());
                textView.setPadding(hm.L(16.0f), hm.L(9.0f), hm.L(16.0f), hm.L(8.0f));
                textView.setTextSize(1, 14.0f);
                int i4 = -1;
                textView.setTextColor(-1);
                this.y0.addView(textView, dve.o(-1, -2));
                final int i5 = -1;
                while (i5 < this.G2.Y()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i5 == i4) {
                        spannableStringBuilder.append((CharSequence) nd6.M0(2131746150, null));
                        if (i5 == this.G2.e0 && jicVar != null) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            if (rha.N0) {
                                spannableStringBuilder.append((CharSequence) Integer.toString(jicVar.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(jicVar.c));
                            } else {
                                spannableStringBuilder.append((CharSequence) String.valueOf(jicVar.b())).append((CharSequence) "p");
                            }
                            jicVar4 = jicVar;
                            i3 = T2;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(brb.p1(0.5f, -1)), length, spannableStringBuilder.length(), 33);
                            jicVar5 = jicVar4;
                        } else {
                            jicVar4 = jicVar;
                            i3 = T2;
                            jicVar5 = null;
                        }
                    } else {
                        jicVar4 = jicVar;
                        i3 = T2;
                        jic Z2 = this.G2.Z(i5);
                        if (Z2.a) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746147, null));
                        } else if (Z2.b() >= 2000) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746157, null));
                        } else if (Z2.b() >= 1400) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746159, null));
                        } else if (Z2.b() >= 1000) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746162, null));
                        } else if (Z2.b() >= 700) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746152, null));
                        } else if (Z2.b() >= 400) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746153, null));
                        } else if (Z2.b() >= 340) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746154, null));
                        } else if (Z2.b() >= 200) {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746155, null));
                        } else {
                            spannableStringBuilder.append((CharSequence) nd6.M0(2131746160, null));
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        int length2 = spannableStringBuilder.length();
                        if (rha.N0) {
                            spannableStringBuilder.append((CharSequence) Integer.toString(Z2.b)).append((CharSequence) "x").append((CharSequence) Integer.toString(Z2.c));
                        } else {
                            spannableStringBuilder.append((CharSequence) String.valueOf(Z2.b())).append((CharSequence) "p");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(brb.p1(0.5f, -1)), length2, spannableStringBuilder.length(), 33);
                        jicVar5 = Z2;
                    }
                    a8 c = r7.c(false, false, this.y0, 0, spannableStringBuilder, true, null);
                    if (rha.N0 && jicVar5 != null) {
                        StringBuilder sb = new StringBuilder();
                        ArrayList arrayList3 = jicVar5.d;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList3.get(i6);
                            int i7 = i6 + 1;
                            lic licVar = (lic) obj;
                            if (sb.length() > 0) {
                                sb.append(str14);
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!TextUtils.isEmpty(licVar.m)) {
                                sb.append(licVar.m);
                                sb.append(str13);
                            }
                            int i8 = size;
                            sb.append(hm.i0(licVar.k, false, false).replace(" ", ""));
                            sb.append("(");
                            StringBuilder sb2 = new StringBuilder();
                            String str16 = str13;
                            String str17 = str14;
                            sb2.append(hm.i0((long) licVar.l, false, false).replace(" ", ""));
                            sb2.append("/s)");
                            sb.append(sb2.toString());
                            if (licVar.c()) {
                                str10 = "!";
                            } else {
                                str10 = " ";
                            }
                            sb.append(str10);
                            if (licVar.b()) {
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
                    if (i5 == this.G2.e0) {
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
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    photoViewer.v(i10);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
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
                    jicVar = jicVar4;
                    i4 = -1;
                }
                jicVar2 = jicVar;
                i = T2;
                j8 j8Var = new j8(brb.H8, this.w2, this.F);
                j8Var.setTag(2131296439, 1);
                j8Var.setColor(-15198184);
                this.y0.addView(j8Var, dve.o(-1, 8));
            } else {
                jicVar2 = jicVar;
                i = T2;
                String str18 = ", ";
                String str19 = "\n";
                final int i10 = -1;
                while (i10 < this.G2.Y()) {
                    int i11 = i10 + 1;
                    a8 a8Var = (a8) arrayList2.get(i11);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (i10 == -1) {
                        spannableStringBuilder2.append((CharSequence) nd6.M0(2131746150, null));
                        if (i10 == this.G2.e0 && jicVar2 != null) {
                            spannableStringBuilder2.append((CharSequence) " ");
                            int length3 = spannableStringBuilder2.length();
                            if (rha.N0) {
                                jicVar3 = jicVar2;
                                spannableStringBuilder2.append((CharSequence) Integer.toString(jicVar3.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(jicVar3.c));
                            } else {
                                jicVar3 = jicVar2;
                                spannableStringBuilder2.append((CharSequence) String.valueOf(jicVar3.b())).append((CharSequence) "p");
                            }
                            i2 = i11;
                            str = str18;
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(brb.p1(0.5f, -1)), length3, spannableStringBuilder2.length(), 33);
                            str2 = str15;
                            Z = jicVar3;
                        } else {
                            i2 = i11;
                            str = str18;
                            jicVar3 = jicVar2;
                            str2 = str15;
                            Z = null;
                        }
                    } else {
                        i2 = i11;
                        str = str18;
                        jicVar3 = jicVar2;
                        Z = this.G2.Z(i10);
                        if (Z.a) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746147, null));
                        } else if (Z.b() >= 2000) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746157, null));
                        } else if (Z.b() >= 1400) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746159, null));
                        } else if (Z.b() >= 1000) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746162, null));
                        } else if (Z.b() >= 700) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746152, null));
                        } else if (Z.b() >= 400) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746153, null));
                        } else if (Z.b() >= 340) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746154, null));
                        } else if (Z.b() >= 200) {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746155, null));
                        } else {
                            spannableStringBuilder2.append((CharSequence) nd6.M0(2131746160, null));
                        }
                        spannableStringBuilder2.append((CharSequence) " ");
                        int length4 = spannableStringBuilder2.length();
                        if (rha.N0) {
                            spannableStringBuilder2.append((CharSequence) Integer.toString(Z.b)).append((CharSequence) str15).append((CharSequence) Integer.toString(Z.c));
                        } else {
                            spannableStringBuilder2.append((CharSequence) String.valueOf(Z.b())).append((CharSequence) "p");
                        }
                        str2 = str15;
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(brb.p1(0.5f, -1)), length4, spannableStringBuilder2.length(), 33);
                    }
                    a8Var.setText(spannableStringBuilder2);
                    a8Var.setVisibility(0);
                    if (rha.N0 && Z != null) {
                        StringBuilder sb3 = new StringBuilder();
                        ArrayList arrayList5 = Z.d;
                        int size2 = arrayList5.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList5.get(i12);
                            int i13 = i12 + 1;
                            lic licVar2 = (lic) obj2;
                            String str20 = str19;
                            if (sb3.length() > 0) {
                                sb3.append(str20);
                            }
                            if (!TextUtils.isEmpty(licVar2.m)) {
                                sb3.append(licVar2.m);
                                str5 = str;
                                sb3.append(str5);
                            } else {
                                str5 = str;
                            }
                            int i14 = size2;
                            ArrayList arrayList6 = arrayList5;
                            sb3.append(hm.i0(licVar2.k, false, false).replace(" ", ""));
                            sb3.append(" (");
                            StringBuilder sb4 = new StringBuilder();
                            ArrayList arrayList7 = arrayList2;
                            sb4.append(hm.i0((long) licVar2.l, false, false).replace(" ", ""));
                            sb4.append("/s)");
                            sb3.append(sb4.toString());
                            if (licVar2.c()) {
                                str6 = "!";
                            } else {
                                str6 = " ";
                            }
                            sb3.append(str6);
                            if (licVar2.b()) {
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
                    if (i10 == this.G2.e0) {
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
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    photoViewer.v(i102);
                                    return;
                                default:
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
                                    photoViewer.v(i102);
                                    return;
                            }
                        }
                    });
                    arrayList2 = arrayList;
                    jicVar2 = jicVar3;
                    str18 = str3;
                    i10 = i2;
                    str15 = str2;
                    str19 = str4;
                }
            }
            jic jicVar6 = jicVar2;
            if (jicVar6 != null) {
                if (jicVar6.b() >= 2000) {
                    str12 = nd6.M0(2131746156, null);
                } else if (jicVar6.b() >= 1000) {
                    str12 = nd6.M0(2131746161, null);
                } else if (jicVar6.b() >= 700) {
                    str12 = nd6.M0(2131746151, null);
                } else {
                    str12 = jicVar6.b() + "p";
                }
            }
            this.x0.g.t(str12, true, true);
            je8 je8Var = this.s3;
            if (je8Var != null && (s67Var = this.S4) != null && (micVar = this.G2) != null) {
                je8Var.c(s67Var, micVar);
            }
            if (this.u7 != i) {
                try {
                    gp.b(0);
                    if (si2.C().G()) {
                        si2.C().R(k0());
                    }
                    mic micVar4 = this.G2;
                    if (micVar4 != null) {
                        gp.z(micVar4.c0());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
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
        b46 b46Var = this.s7;
        if (b46Var != null) {
            b46Var.a();
            this.s7 = null;
        }
        b46 b46Var2 = this.c2;
        if (b46Var2 != null) {
            b46Var2.a();
            this.c2 = null;
        }
        try {
            if (this.h0.getParent() != null) {
                ((WindowManager) this.E.getSystemService("window")).removeView(this.h0);
                a1();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void O1(int i, zz7 zz7Var) {
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        if (zz7Var != null) {
            zz7Var.a();
            zz7Var.setVisibility(8);
            if (!this.g7.isEmpty() && i >= 0 && i < this.g7.size()) {
                Object obj = this.g7.get(i);
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    z = lq6Var.b;
                    str = lq6Var.j;
                    arrayList = lq6Var.p;
                } else {
                    if (obj instanceof pq6) {
                        pq6 pq6Var = (pq6) obj;
                        str = pq6Var.j;
                        arrayList = pq6Var.p;
                    } else {
                        arrayList = null;
                        str = null;
                    }
                    z = false;
                }
                zz7Var.setVisibility(0);
                if (this.d2 != 11) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zz7Var.b(arrayList, z, false, z2);
                if (str != null) {
                    zz7Var.a = BitmapFactory.decodeFile(str);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(zz7Var.a);
                    zz7Var.d = bitmapDrawable;
                    zz7Var.setBackground(bitmapDrawable);
                    return;
                }
                zz7Var.a = null;
                zz7Var.d = null;
                zz7Var.setBackground(null);
            }
        }
    }

    public final void O2() {
        long j;
        int G;
        s67 s67Var;
        of8 of8Var = this.d;
        if (of8Var != null) {
            int G2 = of8Var.G();
            this.P0.a(G2);
            if (G2 == 0) {
                A2(false, true);
            }
            if (this.T0 != null) {
                of8 of8Var2 = this.d;
                long j2 = 0;
                if (of8Var2 != null) {
                    j = of8Var2.a();
                } else {
                    j = 0;
                }
                if (j == 0 && (s67Var = this.S4) != null) {
                    j = s67.B0(s67Var.k);
                }
                kj3 kj3Var = this.T0;
                of8 of8Var3 = this.d;
                if (of8Var3 == null || !of8Var3.p() || this.d.v()) {
                    j2 = ye7.t1(this.U).N1(j);
                }
                of8 of8Var4 = this.d;
                if (of8Var4 == null) {
                    G = 1;
                } else {
                    G = of8Var4.G();
                }
                kj3Var.i(Math.max(1, G), j2, true);
            }
        }
    }

    public final void P(android.graphics.Canvas r50, defpackage.xm0 r51, int r52, int r53, boolean r54, boolean r55, boolean r56) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.P(android.graphics.Canvas, xm0, int, int, boolean, boolean, boolean):void");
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
            view.animate().alpha(f3).setDuration(100L).setUpdateListener(new fc8(this, (byte) 4)).setInterpolator(new LinearInterpolator()).withEndAction(new tt6(this, z, view, (byte) 12)).start();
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
        int[] iArr = this.m3;
        Arrays.fill(iArr, 0);
        int[] iArr2 = this.n3;
        Arrays.fill(iArr2, 0);
        mic micVar = this.G2;
        if (micVar != null) {
            long max = Math.max(0L, micVar.S());
            long max2 = Math.max(0L, this.G2.U());
            if (!this.H8 && this.X7.getVisibility() == 0) {
                max2 = (this.Y7.getRightProgress() - this.Y7.getLeftProgress()) * ((float) max2);
                max = ((float) max) - (this.Y7.getLeftProgress() * ((float) max2));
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
            xe8 xe8Var = this.g0;
            if (xe8Var != null && xe8Var.y) {
                long max3 = Math.max(0, xe8Var.getCurrentPosition());
                long max4 = Math.max(0, this.g0.getVideoDuration());
                if (!this.H8 && this.X7.getVisibility() == 0) {
                    max4 = (this.Y7.getRightProgress() - this.Y7.getLeftProgress()) * ((float) max4);
                    max3 = ((float) max3) - (this.Y7.getLeftProgress() * ((float) max4));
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
            W = Y(i / 60, i % 60, iArr[1]);
        } else {
            W = W(i, iArr[1]);
        }
        int i2 = iArr2[0];
        if (i2 >= 60) {
            W2 = Y(i2 / 60, i2 % 60, iArr2[1]);
        } else {
            W2 = W(i2, iArr2[1]);
        }
        this.o3.l(W + " / " + W2, false);
        if (!Objects.equals(this.j3, W2)) {
            this.j3 = W2;
            this.i3.requestLayout();
        }
    }

    public final void R(Canvas canvas) {
        boolean z;
        float d;
        int i;
        if (this.R4) {
            if (!rha.Z) {
                d = 1.0f;
            } else {
                byte b = this.m4;
                if (b != 0 && b != 2 && b != 3) {
                    z = false;
                } else {
                    z = true;
                }
                d = this.K8.d(z);
            }
            if (d <= 0.0f) {
                return;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((int) (hm.m * 1.5f));
            int height = this.Q0.getHeight() + hm.n;
            if (this.V1.getVisibility() == 0) {
                i = hm.L(20.0f) + (this.V1.getEditTextHeightClosedKeyboard() / 2);
            } else {
                i = 0;
            }
            int i2 = height + i;
            if (this.M7 == null) {
                this.M7 = new Path();
                Paint paint = new Paint(1);
                this.N7 = paint;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint.setXfermode(new PorterDuffXfermode(mode));
                Paint paint2 = new Paint(1);
                this.O7 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(mode));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.P7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
                this.Q7 = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
                this.R7 = new Matrix();
                this.S7 = new Matrix();
                this.N7.setShader(this.P7);
                this.O7.setShader(this.Q7);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f0.getWidth(), this.f0.getHeight() + hm.n, (int) (d * (this.M0.getAlpha() - 127) * 2.007874f), 31);
            this.M7.rewind();
            float f = currentActionBarHeight;
            Path.Direction direction = Path.Direction.CW;
            this.M7.addRect(0.0f, 0.0f, this.f0.getWidth(), f, direction);
            this.M7.addRect(0.0f, (this.f0.getHeight() + hm.n) - i2, this.f0.getWidth(), this.f0.getHeight() + hm.n, direction);
            canvas.clipPath(this.M7);
            canvas.drawColor(-16777216);
            P(canvas, this.d0, 0, 0, true, true, false);
            canvas.save();
            this.R7.reset();
            this.R7.postScale(1.0f, f / 16.0f);
            this.P7.setLocalMatrix(this.R7);
            this.N7.setAlpha(208);
            canvas.drawRect(0.0f, 0.0f, this.f0.getWidth(), f, this.N7);
            this.S7.reset();
            this.S7.postScale(1.0f, i2 / 16.0f);
            this.S7.postTranslate(0.0f, (this.f0.getHeight() - i2) + hm.n);
            this.Q7.setLocalMatrix(this.S7);
            this.O7.setAlpha(187);
            canvas.drawRect(0.0f, (this.f0.getHeight() + hm.n) - i2, this.f0.getWidth(), this.f0.getHeight() + hm.n, this.O7);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void R1(View view, boolean z, boolean z2) {
        Q1(1.0f, view, z, z2);
    }

    public final void R2() {
        int i;
        uic uicVar = this.q3;
        if (uicVar.f) {
            i = uicVar.d;
        } else {
            i = uicVar.b;
        }
        int L = (hm.L(2.0f) + ((uic.S / 2) + i)) - (this.s3.getMeasuredWidth() / 2);
        int L2 = hm.L(10.0f);
        int measuredWidth = (this.i3.getMeasuredWidth() - hm.L(10.0f)) - (this.s3.getMeasuredWidth() / 2);
        je8 je8Var = this.s3;
        if (L < L2) {
            je8Var.setPivotX(Utilities.i((je8Var.getMeasuredWidth() / 2.0f) - (L2 - L), this.s3.getMeasuredWidth(), 0.0f));
            L = L2;
        } else if (L >= measuredWidth) {
            je8Var.setPivotX(Utilities.i((je8Var.getMeasuredWidth() / 2.0f) + (L - measuredWidth), this.s3.getMeasuredWidth(), 0.0f));
            L = measuredWidth;
        } else {
            je8Var.setPivotX(je8Var.getMeasuredWidth() / 2.0f);
        }
        this.s3.setTranslationX(L);
    }

    public final void S(float r10, float r11, float r12, float r13, android.graphics.Canvas r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.S(float, float, float, float, android.graphics.Canvas):void");
    }

    public final void S1(boolean z, boolean z2) {
        if (this.s0.getVisibility() != 0) {
            this.x0.f.t("", z, true);
        } else {
            int i = (Math.abs(this.u1 - 1.0f) > 0.001f ? 1 : (Math.abs(this.u1 - 1.0f) == 0.001f ? 0 : -1));
            li2 li2Var = this.x0;
            if (i < 0) {
                li2Var.f.t("", z, true);
            } else {
                li2Var.f.t(ura.a(this.u1).concat("x"), z, true);
            }
        }
        this.s0.e(z, this.u1);
        qrb qrbVar = this.J0;
        float f = this.u1;
        a8[] a8VarArr = (a8[]) qrbVar.b;
        for (int i2 = 0; i2 < a8VarArr.length; i2++) {
            if (z2 && ((i2 == 0 && Math.abs(f - 0.2f) < 0.01f) || ((i2 == 1 && Math.abs(f - 0.5f) < 0.1f) || ((i2 == 2 && Math.abs(f - 1.0f) < 0.1f) || ((i2 == 3 && Math.abs(f - 1.5f) < 0.1f) || (i2 == 4 && Math.abs(f - 2.0f) < 0.1f)))))) {
                a8VarArr[i2].d(-9718023, -9718023);
            } else {
                a8VarArr[i2].d(-328966, -328966);
            }
        }
    }

    public final void S2() {
        int s;
        if (this.f8 > 0) {
            if (this.e8 >= this.f8) {
                this.e8 = this.f8 - 1;
            }
            if (this.d2 == 1) {
                float max = Math.max(800.0f / this.i8, 800.0f / this.j8);
                this.k8 = Math.round((this.i8 * max) / 2.0f) << 1;
                this.l8 = Math.round((this.j8 * max) / 2.0f) << 1;
            } else {
                Size h = h();
                this.k8 = h.getWidth();
                this.l8 = h.getHeight();
            }
            if (this.m8 != 0) {
                if (this.d2 == 1) {
                    this.m8 = 1560000;
                    s = this.m8;
                } else if (this.k8 == this.i8 && this.l8 == this.j8) {
                    this.m8 = this.n8;
                    s = MediaController.s(this.k8, this.l8, this.m8, false);
                } else {
                    this.m8 = MediaController.T(this.j8, this.i8, this.n8, this.l8, this.k8);
                    s = MediaController.s(this.k8, this.l8, this.m8, false);
                }
                this.x8 = ((s / 8) * this.o8) / 1000.0f;
            }
        }
    }

    public final boolean T0() {
        if (this.I4 && U0() && this.d2 != 1) {
            return true;
        }
        return false;
    }

    public final void T1(Activity activity, org.telegram.ui.ActionBar.e eVar, wqb wqbVar) {
        boolean z;
        b46 b46Var = this.s7;
        if (b46Var != null) {
            b46Var.a();
            this.s7 = null;
        }
        this.s7 = LaunchActivity.c0();
        Activity parentActivity = activity != null ? activity : eVar.getParentActivity();
        brb.J(parentActivity, false);
        this.w2 = wqbVar;
        this.l4 = eVar;
        int i = aec.t0;
        this.U = i;
        this.B4.d = i;
        this.A4.d = i;
        this.C4.d = i;
        yd8 yd8Var = this.V1;
        if (yd8Var != null) {
            yd8Var.setAccount(i);
            this.V1.f.k(false);
        }
        zd8 zd8Var = this.W1;
        if (zd8Var != null) {
            zd8Var.setAccount(this.U);
            this.W1.f.k(false);
        }
        h6b h6bVar = this.o5;
        if (h6bVar != null) {
            h6bVar.setCurrentAccount(this.U);
        }
        if (this.E != parentActivity && parentActivity != null) {
            this.s = parentActivity instanceof BubbleActivity;
            this.E = parentActivity;
            this.F = new ContextThemeWrapper(this.E, 2131755318);
            this.z1 = ViewConfiguration.get(this.E).getScaledTouchSlop();
            if (e9 == null) {
                e9 = new Drawable[]{this.E.getDrawable(2131231009), this.E.getDrawable(2131230932), this.E.getDrawable(2131231640)};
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
            this.h0.addView(clippingImageView, dve.c(40.0f, 40));
            kf8 kf8Var = new kf8(this, parentActivity, parentActivity);
            this.f0 = kf8Var;
            kf8Var.setFocusable(false);
            VideoFramesRewinder videoFramesRewinder = this.b4;
            if (videoFramesRewinder != null) {
                videoFramesRewinder.setParentView(this.f0);
            }
            this.f0.setClipChildren(true);
            this.f0.setClipToPadding(true);
            this.h0.setClipChildren(false);
            this.h0.setClipToPadding(false);
            tm0 tm0Var = new tm0(this.f0);
            this.c0 = tm0Var;
            tm0Var.a = true;
            this.Y = new fd8(this);
            this.b0 = new jb9();
            this.a0 = new jb9();
            fd8 fd8Var = this.Y;
            lm0 lm0Var = new lm0(fd8Var, fd8Var, fd8Var);
            this.Z = lm0Var;
            lm0Var.e(new amc(this.f0), this.f0);
            this.Z.g = this.b0;
            this.d0 = new xm0(this.c0, this.f0);
            this.h0.addView(this.f0, dve.e(-1, -1, 51));
            kf8 kf8Var2 = this.f0;
            oc8 oc8Var = new oc8(this);
            WeakHashMap weakHashMap = lkc.a;
            dkc.i(kf8Var2, oc8Var);
            this.f0.setSystemUiVisibility(1792);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.e0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 99;
            hm.m(layoutParams);
            this.e0.flags = -2147286784;
            zz7 zz7Var = new zz7(this.E);
            this.x4 = zz7Var;
            zz7Var.setVideoPosition(new oc8(this));
            this.f0.addView(this.x4, dve.c(-2.0f, -2));
            zz7 zz7Var2 = new zz7(this.E);
            this.y4 = zz7Var2;
            this.f0.addView(zz7Var2, dve.c(-2.0f, -2));
            zz7 zz7Var3 = new zz7(this.E);
            this.z4 = zz7Var3;
            this.f0.addView(zz7Var3, dve.c(-2.0f, -2));
            x20 x20Var = new x20((byte) 3, parentActivity, this);
            this.G = x20Var;
            x20Var.setOverlayTitleAnimation(true);
            this.G.setTitleColor(-1);
            this.G.setSubtitleColor(-1);
            this.G.setBackgroundColor(2130706432);
            this.G.setOccupyStatusBar(!this.s);
            this.G.H(1090519039, false);
            this.G.I(-1, false);
            this.G.setBackButtonImage(2131231244);
            ImageView backButton = this.G.getBackButton();
            this.H = backButton;
            this.I = backButton.getBackground();
            this.J = null;
            nf8 nf8Var = new nf8(parentActivity);
            this.N = nf8Var;
            this.G.addView(nf8Var, dve.e(-1, -1, 119));
            this.f0.addView(this.G, dve.c(-2.0f, -1));
            mf8 mf8Var = new mf8(parentActivity);
            this.O = mf8Var;
            this.f0.addView(mf8Var, dve.e(-1, -2, 55));
            this.G.setActionBarMenuOnItemClick(new pd8(this, wqbVar));
            r6 u = this.G.u();
            this.B0 = u;
            u.setOnLayoutListener(new hc8(this, (byte) 19));
            r7 a = this.B0.a(26, 2131231790);
            this.F0 = a;
            a.setContentDescription(nd6.L0(2131751531));
            s1f.a(this.F0);
            R1(this.F0, false, false);
            r7 a2 = this.B0.a(11, 2131232223);
            this.E0 = a2;
            a2.setContentDescription(nd6.L0(2131748401));
            r7 a3 = this.B0.a(18, 2131232186);
            this.D0 = a3;
            a3.setContentDescription(nd6.L0(2131754805));
            r7 a4 = this.B0.a(4, 2131232187);
            this.C0 = a4;
            a4.setContentDescription(nd6.L0(2131750515));
            r6 r6Var = this.B0;
            li2 li2Var = new li2(this.F, 2131232822, new f73());
            this.x0 = li2Var;
            r7 d = r6Var.d(1, li2Var);
            this.q0 = d;
            this.x0.setCallback(d.getIconView());
            this.q0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.q0.getPopupLayout().c = true;
            this.q0.getPopupLayout().setFitItems(true);
            this.q0.setMenuXOffset(hm.L(3.0f));
            v7 v7Var = new v7(this.F, wqbVar);
            this.s0 = v7Var;
            v7Var.setStops(new float[]{0.5f, 1.0f, 1.5f, 2.0f, 2.5f});
            this.s0.setMinimumWidth(hm.L(196.0f));
            this.s0.setDrawShadow(false);
            this.s0.setBackgroundColor(-14540254);
            this.s0.setTextColor(-1);
            this.s0.setLabel(nd6.L0(2131743207));
            this.s0.setOnValueChange(new pc8(this, (byte) 1));
            this.q0.getPopupLayout().a(this.s0, dve.o(-1, 44));
            j8 a5 = this.q0.a(-1);
            this.A0 = a5;
            a5.setColor(-15198184);
            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = this.q0.getPopupLayout();
            qrb qrbVar = new qrb(this.F, new oc8(this));
            this.J0 = qrbVar;
            popupLayout.addView(qrbVar);
            LinearLayout linearLayout = new LinearLayout(this.F);
            this.y0 = linearLayout;
            linearLayout.setOrientation(1);
            this.q0.getPopupLayout().addView(this.y0);
            a8 e = this.q0.e(22, 2131231918, nd6.L0(2131743208));
            this.t0 = e;
            e.setSelectorColor(268435455);
            o20 o20Var = new o20(this, this.F, (byte) 1);
            this.H0 = o20Var;
            try {
                o20Var.setRouteSelector(je1.c(this.F).a());
                z = true;
            } catch (Exception e2) {
                fd4.f(e2);
                z = false;
            }
            this.H0.setVisibility(4);
            if (z) {
                a8 e3 = this.q0.e(24, 2131231917, nd6.L0(2131743212));
                this.G0 = e3;
                e3.f(false);
                this.G0.setSelectorColor(268435455);
                this.G0.addView(this.H0, 0, dve.c(-1.0f, -1));
            }
            this.q0.I(-115203550);
            this.q0.setOnMenuDismiss(new nc8(this, (byte) 9));
            r7 a6 = this.B0.a(0, 2131231754);
            this.p0 = a6;
            a6.setContentDescription(nd6.L0(2131754834));
            this.p0.setOnClickListener(new vc8(this, (byte) 4));
            this.p0.setOnMenuDismiss(new nc8(this, (byte) 10));
            this.p0.getPopupLayout().setSwipeBackForegroundColor(-14540254);
            this.p0.getPopupLayout().c = true;
            this.p0.getPopupLayout().setFitItems(true);
            this.K0 = new ki2(this.F, this.p0.getPopupLayout().getSwipeBack(), new oc8(this));
            a8 i2 = this.p0.i(2131232173, null, nd6.L0(2131745625), this.K0.a);
            i2.d(-328966, -328966);
            this.u0 = i2;
            i2.setOnClickListener(new vc8(this, (byte) 5));
            j8 a7 = this.p0.a(-1);
            this.v0 = a7;
            a7.setColor(-15198184);
            this.p0.e(10, 2131232271, nd6.L0(2131747491)).d(-328966, -328966);
            a8 e4 = this.p0.e(6, 2131231919, nd6.L0(2131746917));
            e4.d(-328966, -328966);
            this.w0 = e4;
            ta6 ta6Var = new ta6(false);
            this.q7 = ta6Var;
            a8 f = this.p0.f(ta6Var, nd6.L0(2131743211), 126, true, 0);
            this.p7 = f;
            f.d(-328966, -328966);
            this.p7.setItemHeight(56);
            this.p7.setSelectorColor(268435455);
            this.p7.setRightIcon(2131232366);
            this.p7.setSubtext(nd6.L0(2131743210));
            this.p7.getRightIcon().setBackground(brb.e0(536870911, 1));
            int i3 = (nd6.a0 ? 3 : 5) | 16;
            ImageView rightIcon = this.p7.getRightIcon();
            boolean z2 = nd6.a0;
            rightIcon.setLayoutParams(dve.d(40, 40.0f, i3, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
            View view = new View(this.F);
            view.setBackgroundColor(536870911);
            boolean z3 = nd6.a0;
            FrameLayout.LayoutParams d2 = dve.d(-1, 28.0f, i3, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
            d2.width = 1;
            view.setLayoutParams(d2);
            this.p7.addView(view);
            View[] viewArr = {this.p7.getTextView(), this.p7.getSubtextView()};
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                View view2 = viewArr[i4];
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams2.leftMargin = nd6.a0 ? hm.L(60.0f) : 0;
                    layoutParams2.rightMargin = nd6.a0 ? 0 : hm.L(60.0f);
                    view2.setLayoutParams(layoutParams2);
                }
                i4++;
            }
            this.p7.getRightIcon().setContentDescription(nd6.L0(2131744908));
            this.p7.getRightIcon().setOnClickListener(new vc8(this, (byte) 7));
            this.p0.u(126);
            a8 e5 = this.p0.e(3, 2131232225, nd6.L0(2131745043));
            this.r0 = e5;
            e5.d(-328966, -328966);
            this.p0.e(12, 2131232176, nd6.L0(2131745626)).d(-328966, -328966);
            this.p0.e(5, 2131232230, nd6.L0(2131745038)).d(-328966, -328966);
            this.p0.e(25, 2131232388, nd6.L0(2131751637)).d(-328966, -328966);
            this.p0.e(21, 2131231881, nd6.L0(2131745958)).d(-328966, -328966);
            this.p0.e(23, 2131232339, nd6.L0(2131745907)).d(-328966, -328966);
            this.p0.e(9, 2131232371, nd6.L0(2131745155)).d(-328966, -328966);
            this.p0.e(13, 2131232388, nd6.L0(2131745024)).d(-328966, -328966);
            this.p0.e(14, 2131232272, nd6.L0(2131745238)).d(-328966, -328966);
            this.p0.e(19, 2131232414, nd6.L0(2131743579)).d(-328966, -328966);
            this.p0.e(20, 2131232414, nd6.L0(2131749026)).d(-328966, -328966);
            this.p0.e(7, 2131232114, nd6.L0(2131751531)).d(-328966, -328966);
            this.p0.e(8, 2131232093, nd6.L0(2131744464)).d(-328966, -328966);
            this.p0.I(-115203550);
            this.p0.u(19);
            this.p0.u(20);
            S1(false, true);
            this.p0.setPopupItemsSelectorColor(268435455);
            this.p0.setSubMenuDelegate(new qd8(this));
            b6 b6Var = new b6(this.F, (byte) 24);
            this.j0 = b6Var;
            b6Var.setBackgroundColor(2130706432);
            this.f0.addView(this.j0, dve.e(-1, 48, 83));
            View view3 = new View(this.F);
            this.k0 = view3;
            view3.setBackgroundColor(this.d2 == 11 ? -16777216 : 2130706432);
            this.h0.addView(this.k0, dve.a(-1.0f, this.l0 / hm.p, 87));
            this.w1[0] = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{838860800, 0});
            this.w1[0].setShape(0);
            this.w1[1] = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{838860800, 0});
            this.w1[1].setShape(0);
            pf5 pf5Var = new pf5(this.F, hm.L(10.0f));
            this.m1 = pf5Var;
            this.f0.addView(pf5Var, dve.e(-1, 68, 83));
            this.m1.setDelegate(new sd8(this));
            for (int i6 = 0; i6 < 3; i6++) {
                this.y3[i6] = new ImageView(this.E);
                this.y3[i6].setImageResource(2131232224);
                this.y3[i6].setContentDescription(nd6.M0(2131754713, "AccSwitchToFullscreen"));
                this.y3[i6].setScaleType(ImageView.ScaleType.CENTER);
                this.y3[i6].setBackground(brb.f0(1090519039, 1, -1));
                this.y3[i6].setVisibility(4);
                this.y3[i6].setAlpha(1.0f);
                this.f0.addView(this.y3[i6], dve.c(48.0f, 48));
                this.y3[i6].setOnClickListener(new vc8(this, (byte) 8));
            }
            this.R = new td8(null, new f73(), (byte) 0);
            gf8 gf8Var = new gf8(this.f0.getContext());
            this.R1 = gf8Var;
            gf8Var.setFactory(new wl3(this, (byte) 3));
            this.R1.setVisibility(4);
            H1(true);
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                this.X0[i7] = new ud8(this, this.f0);
                this.X0[i7].d(0, false, true);
                i7++;
            }
            ej1 ej1Var = new ej1(this, this.F, wqbVar);
            this.Y0 = ej1Var;
            ej1Var.setUseSelfAlpha(true);
            this.Y0.setProgressColor(-1);
            this.Y0.setSize(hm.L(54.0f));
            this.Y0.setBackgroundResource(2131231009);
            this.Y0.setVisibility(4);
            this.Y0.setAlpha(0.0f);
            this.f0.addView(this.Y0, dve.e(64, 64, 17));
            H();
            RadialProgressView radialProgressView = new RadialProgressView(this.E, wqbVar);
            this.W7 = radialProgressView;
            radialProgressView.setProgressColor(-1);
            this.W7.setBackgroundResource(2131231009);
            this.W7.setVisibility(4);
            this.f0.addView(this.W7, dve.e(54, 54, 17));
            tb2 tb2Var = new tb2(this.E, (byte) 3);
            this.V7 = tb2Var;
            tb2Var.setBackgroundColor(2130706432);
            this.V7.b();
            this.V7.setTranslationY(hm.L(120.0f));
            ((TextView) this.V7.b).setText(nd6.M0(2131751287, "Done").toUpperCase());
            int i10 = brb.qg;
            asb.X((TextView) this.V7.b, i10, wqbVar);
            this.f0.addView(this.V7, dve.e(-1, 48, 83));
            ((TextView) this.V7.d).setOnClickListener(new ic8(this, (byte) 2));
            ((TextView) this.V7.b).setOnClickListener(new ic8(this, (byte) 3));
            thc thcVar = new thc(false);
            this.A1 = thcVar;
            thcVar.n = new ci4(this, (byte) 25);
            kf8 kf8Var3 = this.f0;
            Objects.requireNonNull(kf8Var3);
            this.B1 = new v1a(new z48(kf8Var3, (byte) 12), false);
            qf8 qf8Var = new qf8(this.E, this);
            this.U7 = qf8Var;
            qf8Var.setTranslationY(hm.L(120.0f));
            this.U7.setVisibility(4);
            this.U7.setBackgroundColor(2130706432);
            this.f0.addView(this.U7, dve.d(-1, 70.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            new Paint().setColor(2130706432);
            jp0 jp0Var = new jp0(this, this.F);
            this.Q0 = jp0Var;
            this.f0.addView(jp0Var, dve.e(-1, -2, 83));
            TextView textView = new TextView(this.f0.getContext());
            this.m0 = textView;
            textView.setTextSize(1, 15.0f);
            this.m0.setTypeface(hm.o());
            this.m0.setSingleLine(true);
            this.m0.setMaxLines(1);
            TextView textView2 = this.m0;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.m0.setTextColor(-1);
            this.m0.setGravity(3);
            this.Q0.addView(this.m0, dve.d(-1, -2.0f, 51, 20.0f, 23.0f, 84.0f, 0.0f));
            TextView textView3 = new TextView(this.f0.getContext());
            this.n0 = textView3;
            textView3.setTextSize(1, 14.0f);
            this.n0.setSingleLine(true);
            this.n0.setMaxLines(1);
            this.n0.setEllipsize(truncateAt);
            this.n0.setTextColor(-1);
            this.n0.setGravity(3);
            this.Q0.addView(this.n0, dve.d(-1, -2.0f, 51, 20.0f, 46.0f, 84.0f, 0.0f));
            TextView textView4 = new TextView(this.f0.getContext());
            this.o0 = textView4;
            int i11 = brb.Fi;
            asb.R(textView4, sqb.e(y0(i11), 6.0f), asb.M(i11), asb.e(i11), wqbVar);
            TextView textView5 = this.o0;
            int i12 = brb.Ji;
            asb.X(textView5, i12, wqbVar);
            this.o0.setEllipsize(truncateAt);
            this.o0.setGravity(17);
            this.o0.setLines(1);
            this.o0.setSingleLine(true);
            this.o0.setText(nd6.M0(2131745237, "SetAsMyPhoto"));
            this.o0.setTextSize(1, 15.0f);
            this.o0.setTypeface(hm.o());
            this.o0.setOnClickListener(new ic8(this, (byte) 7));
            this.o0.setVisibility(8);
            this.Q0.addView(this.o0, dve.d(-1, 48.0f, 51, 20.0f, 0.0f, 20.0f, 64.0f));
            vd8 vd8Var = new vd8(this.E, this);
            this.Y7 = vd8Var;
            vd8Var.setDelegate(new vz0(this));
            FrameLayout frameLayout = new FrameLayout(this.E);
            this.X7 = frameLayout;
            frameLayout.setClipChildren(false);
            this.X7.addView(this.Y7, dve.e(-1, 54, 83));
            m2(false, false);
            this.f0.addView(this.X7, dve.d(-1, 54.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            r7 r7Var = this.F0;
            if (r7Var != null) {
                jm0 a8 = this.Z.a(r7Var);
                a8.q(swd.i(wqbVar));
                a8.s(hm.L(20.0f));
                a8.r(hm.L(7.0f));
                r7Var.setBackground(ul0.d(a8, hm.L(54.0f), hm.L(54.0f)));
            }
            ?? tu3Var = new tu3(this.E, nd6.L0(2131751141));
            this.h1 = tu3Var;
            jm0 a9 = this.Z.a(tu3Var);
            a9.q(swd.i(wqbVar));
            tu3Var.setBlurredBackgroundDrawable(a9);
            s1f.a(this.h1);
            this.h1.setOnClickListener(new ic8(this, (byte) 8));
            this.f0.addView(this.h1, dve.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 0.0f));
            vf8 vf8Var = new vf8(this.E, wqbVar, this.c0);
            this.p5 = vf8Var;
            tu3 tu3Var2 = vf8Var.c;
            jm0 a10 = this.Z.a(tu3Var2);
            a10.q(swd.i(wqbVar));
            tu3Var2.setBlurredBackgroundDrawable(a10);
            s1f.a(this.p5.c);
            this.p5.setVisibility(8);
            this.p5.setAlpha(0.0f);
            this.p5.setOnClose(new hc8(this, (byte) 13));
            this.f0.addView(this.p5, dve.e(-1, -1, 119));
            this.p5.b.setOnClickListener(new ic8(this, (byte) 10));
            this.p5.setOnGalleryImage(new nc8(this, (byte) 4));
            c7 c7Var = new c7((byte) 3, this.E, this);
            this.f1 = c7Var;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            c7Var.setScaleType(scaleType);
            c7 c7Var2 = this.f1;
            zl7 zl7Var = new zl7(this.E);
            this.e1 = zl7Var;
            c7Var2.setImageDrawable(zl7Var);
            this.f1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            c7 c7Var3 = this.f1;
            jm0 a11 = this.Z.a(c7Var3);
            a11.q(swd.i(null));
            a11.r(hm.L(4.0f));
            a11.s(hm.L(16.0f));
            c7Var3.setBackground(a11);
            s1f.a(this.f1);
            this.f0.addView(this.f1, dve.d(40, 40.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            this.f1.setOnClickListener(new ic8(this, (byte) 11));
            sb6 sb6Var = new sb6(this.f0.getContext());
            this.g1 = sb6Var;
            sb6Var.setOnClickListener(new ic8(this, (byte) 12));
            this.f0.addView(this.g1, dve.d(45, 45.0f, 83, 8.0f, 0.0f, 0.0f, -4.0f));
            Context context = this.f0.getContext();
            z zVar2 = this.h0;
            kf8 kf8Var4 = this.f0;
            yd8 yd8Var2 = new yd8(this, context, zVar2, kf8Var4, kf8Var4, wqbVar, this.c0, new hc8(this, (byte) 18));
            this.V1 = yd8Var2;
            yd8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.V1.setOnTimerChange(new nc8(this, (byte) 5));
            this.V1.setAccount(this.U);
            this.V1.setOnHeightUpdate(new nc8(this, (byte) 6));
            this.V1.setOnAddPhotoClick(new ic8(this, (byte) 13));
            ContextThemeWrapper contextThemeWrapper = this.F;
            z zVar3 = this.h0;
            kf8 kf8Var5 = this.f0;
            zd8 zd8Var2 = new zd8(this, contextThemeWrapper, zVar3, kf8Var5, kf8Var5, wqbVar, this.c0, new hc8(this, (byte) 18));
            this.W1 = zd8Var2;
            zd8Var2.setBlurredBackgroundDrawableForMentions(this.Z);
            this.W1.D(true, false);
            this.W1.setOnTimerChange(new nc8(this, (byte) 7));
            this.W1.setAccount(this.U);
            this.W1.setOnHeightUpdate(new nc8(this, (byte) 8));
            this.W1.setOnAddPhotoClick(new ic8(this, (byte) 14));
            ae8 ae8Var = new ae8(this, this.F);
            this.r5 = ae8Var;
            ae8Var.setVisibility(8);
            this.f0.addView(this.r5, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            h6b h6bVar2 = new h6b(this.F, wqbVar);
            this.o5 = h6bVar2;
            h6bVar2.setCurrentAccount(this.U);
            kf8 kf8Var6 = this.f0;
            kf8Var6.addView(this.o5, kf8Var6.indexOfChild(this.G) - 1, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            cf8 cf8Var = new cf8(this);
            this.s5 = cf8Var;
            cf8Var.setRad(18);
            this.s5.l();
            this.o5.setStickerCutOutBtn(this.s5);
            this.s5.setOnClickListener(new ic8(this, (byte) 15));
            this.s5.setCutOutState(false);
            this.f0.addView(this.s5, dve.e(-1, 36, 17));
            LinearLayout linearLayout2 = new LinearLayout(this.E);
            this.t5 = linearLayout2;
            linearLayout2.setOrientation(0);
            cf8 cf8Var2 = new cf8(this);
            this.u5 = cf8Var2;
            cf8Var2.s0 = true;
            cf8Var2.setRad(18);
            this.u5.setEraseState(false);
            this.u5.setOnClickListener(new ic8(this, (byte) 16));
            this.t5.addView(this.u5, dve.o(-2, 36));
            this.t5.addView(new Space(this.E), dve.o(12, -1));
            cf8 cf8Var3 = new cf8(this);
            this.v5 = cf8Var3;
            cf8Var3.s0 = true;
            cf8Var3.setRad(18);
            this.v5.setRestoreState(false);
            this.v5.setOnClickListener(new ic8(this, (byte) 17));
            this.t5.addView(this.v5, dve.o(-2, 36));
            this.f0.addView(this.t5, dve.e(-2, 36, 17));
            cf8 cf8Var4 = new cf8(this);
            this.w5 = cf8Var4;
            cf8Var4.setUndoState(false);
            this.w5.setRad(18);
            cf8 cf8Var5 = this.w5;
            cf8Var5.s0 = true;
            cf8Var5.setOnClickListener(new ic8(this, (byte) 18));
            this.f0.addView(this.w5, dve.e(-2, 36, 17));
            cf8 cf8Var6 = new cf8(this);
            this.x5 = cf8Var6;
            cf8Var6.setOutlineState(false);
            this.x5.setRad(18);
            cf8 cf8Var7 = this.x5;
            cf8Var7.s0 = true;
            cf8Var7.setOnClickListener(new ic8(this, (byte) 19));
            this.f0.addView(this.x5, dve.e(-2, 36, 17));
            f2(false, false);
            k2(false, false);
            a46 a46Var = new a46((byte) 11, this.E, this);
            this.Y1 = a46Var;
            a46Var.addView(this.V1, dve.e(-1, -1, 83));
            this.f0.addView(this.Y1, dve.d(-1, -1.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(this.E);
            this.Z1 = frameLayout2;
            frameLayout2.addView(this.W1, dve.e(-1, -1, 51));
            this.f0.addView(this.Z1, dve.d(-1, -1.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
            FrameLayout frameLayout3 = new FrameLayout(this.E);
            this.R0 = frameLayout3;
            this.f0.addView(frameLayout3, dve.d(-1, 120.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            FrameLayout frameLayout4 = new FrameLayout(this.E);
            this.S0 = frameLayout4;
            this.f0.addView(frameLayout4, dve.d(-1, 120.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView6 = new TextView(this.E);
            this.Z7 = textView6;
            textView6.setSingleLine(true);
            this.Z7.setVisibility(8);
            this.Z7.setText(nd6.M0(2131752066, "ChooseCover"));
            this.Z7.setGravity(1);
            this.Z7.setTextSize(1, 14.0f);
            this.Z7.setTextColor(-7566196);
            this.f0.addView(this.Z7, dve.d(-1, -2.0f, 83, 0.0f, 8.0f, 0.0f, 0.0f));
            kj3 kj3Var = new kj3(this, this.E, wqbVar);
            this.T0 = kj3Var;
            int L = hm.L(52.0f);
            int L2 = hm.L(38.0f);
            kj3Var.L = L;
            kj3Var.M = L2;
            kj3 kj3Var2 = this.T0;
            kj3Var2.t0 = true;
            jm0 a12 = this.Z.a(kj3Var2);
            a12.q(swd.i(wqbVar));
            kj3Var2.setBlurredBackgroundDrawable(a12);
            this.f0.addView(this.T0, dve.d(120, 120.0f, 85, 0.0f, 0.0f, 8.0f, 2.0f));
            this.T0.setContentDescription(nd6.M0(2131745336, "Send"));
            s1f.a(this.T0);
            this.T0.setOnClickListener(new ic8(this, (byte) 20));
            this.T0.setOnLongClickListener(new zt(this, (byte) 10));
            fa5 fa5Var = new fa5(this.E);
            this.U0 = fa5Var;
            LinearLayout linearLayout3 = fa5Var.b;
            jm0 a13 = this.Z.a(linearLayout3);
            a13.q(swd.i(wqbVar));
            a13.s(hm.L(18.0f));
            a13.r(hm.L(7.0f));
            linearLayout3.setBackground(a13);
            LinearLayout linearLayout4 = this.U0.c;
            jm0 a14 = this.Z.a(linearLayout4);
            a14.q(swd.i(wqbVar));
            a14.s(hm.L(18.0f));
            a14.r(hm.L(7.0f));
            linearLayout4.setBackground(a14);
            this.U0.setVisibility(8);
            this.U0.b.setOnClickListener(new ic8(this, (byte) 21));
            this.U0.c.setOnClickListener(new ic8(this, (byte) 22));
            this.f0.addView(this.U0, dve.e(-1, 56, 80));
            qrb qrbVar2 = new qrb((byte) 9, this.E, this);
            this.I0 = qrbVar2;
            qrbVar2.setOrientation(0);
            this.I0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
            qrb qrbVar3 = this.I0;
            jm0 a15 = this.Z.a(qrbVar3);
            a15.q(swd.i(wqbVar));
            a15.r(hm.L(2.0f));
            a15.s(hm.L(22.0f));
            qrbVar3.setBackground(a15);
            this.Q0.addView(this.I0, dve.d(-2, 48.0f, 81, 0.0f, 3.0f, 63.0f, 0.0f));
            ImageView imageView = new ImageView(this.E);
            this.a1 = imageView;
            imageView.setScaleType(scaleType);
            this.a1.setImageResource(2131231734);
            ImageView imageView2 = this.a1;
            int L3 = hm.L(4.0f);
            int L4 = hm.L(6.0f);
            imageView2.setBackground(brb.W(hm.L(22.0f), 285212671, L3, L4, L3, L4));
            this.I0.addView(this.a1, dve.o(48, 48));
            this.a1.setOnClickListener(new ic8(this, (byte) 23));
            this.a1.setContentDescription(nd6.M0(2131751631, "CropImage"));
            ImageView imageView3 = new ImageView(this.E);
            this.c1 = imageView3;
            imageView3.setScaleType(scaleType);
            this.c1.setImageResource(2131232288);
            ImageView imageView4 = this.c1;
            int L5 = hm.L(4.0f);
            int L6 = hm.L(6.0f);
            imageView4.setBackground(brb.W(hm.L(22.0f), 285212671, L5, L6, L5, L6));
            this.I0.addView(this.c1, dve.o(48, 48));
            this.c1.setOnClickListener(new ic8(this, (byte) 24));
            this.c1.setContentDescription(nd6.M0(2131754778, "AccDescrRotate"));
            ImageView imageView5 = new ImageView(this.E);
            this.b1 = imageView5;
            imageView5.setScaleType(scaleType);
            this.b1.setImageResource(2131231747);
            ImageView imageView6 = this.b1;
            int L7 = hm.L(4.0f);
            int L8 = hm.L(6.0f);
            imageView6.setBackground(brb.W(hm.L(22.0f), 285212671, L7, L8, L7, L8));
            this.I0.addView(this.b1, dve.o(48, 48));
            this.b1.setOnClickListener(new ic8(this, (byte) 25));
            this.b1.setContentDescription(nd6.M0(2131754835, "AccDescrMirror"));
            ImageView imageView7 = new ImageView(this.E);
            this.Z0 = imageView7;
            imageView7.setScaleType(scaleType);
            this.Z0.setImageResource(2131231744);
            ImageView imageView8 = this.Z0;
            int L9 = hm.L(4.0f);
            int L10 = hm.L(6.0f);
            imageView8.setBackground(brb.W(hm.L(22.0f), 285212671, L9, L10, L9, L10));
            this.I0.addView(this.Z0, dve.o(48, 48));
            this.Z0.setOnClickListener(new ic8(this, (byte) 26));
            this.Z0.setContentDescription(nd6.M0(2131754805, "AccDescrPhotoEditor"));
            khc khcVar = new khc(this.E);
            this.k1 = khcVar;
            khcVar.setTag(1);
            khc khcVar2 = this.k1;
            int L11 = hm.L(4.0f);
            int L12 = hm.L(6.0f);
            khcVar2.setBackground(brb.W(hm.L(22.0f), 285212671, L11, L12, L11, L12));
            this.e8 = E1();
            this.k1.a(Math.min(this.k8, this.l8), this.q8 && this.f8 > 1, this.r);
            this.k1.setContentDescription(nd6.M0(2131754730, "AccDescrVideoQuality"));
            this.I0.addView(this.k1, dve.o(48, 48));
            this.k1.setOnClickListener(new qx5(this, parentActivity, (byte) 21));
            ImageView imageView9 = new ImageView(this.E);
            this.d1 = imageView9;
            imageView9.setScaleType(scaleType);
            this.d1.setImageResource(2131231761);
            ImageView imageView10 = this.d1;
            int L13 = hm.L(4.0f);
            int L14 = hm.L(6.0f);
            imageView10.setBackground(brb.W(hm.L(22.0f), 285212671, L13, L14, L13, L14));
            this.I0.addView(this.d1, dve.o(48, 48));
            this.d1.setOnClickListener(new ic8(this, (byte) 27));
            this.d1.setContentDescription(nd6.M0(2131754806, "AccDescrPhotoAdjust"));
            tb2 tb2Var2 = new tb2(this.F, (byte) 3);
            this.V0 = tb2Var2;
            tb2Var2.setBackgroundColor(-872415232);
            this.V0.b();
            this.V0.setVisibility(8);
            this.f0.addView(this.V0, dve.e(-1, 48, 83));
            ((TextView) this.V0.d).setOnClickListener(new ic8(this, (byte) 28));
            ((TextView) this.V0.b).setOnClickListener(new ic8(this, (byte) 29));
            TextView textView7 = new TextView(this.F);
            this.W0 = textView7;
            textView7.setClickable(false);
            this.W0.setVisibility(8);
            this.W0.setTextSize(1, 14.0f);
            this.W0.setTextColor(-1);
            this.W0.setGravity(17);
            this.W0.setBackgroundDrawable(brb.e0(-12763843, 0));
            this.W0.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
            this.W0.setText(nd6.L0(2131751629).toUpperCase());
            this.W0.setTypeface(hm.o());
            this.V0.addView(this.W0, dve.e(-2, -1, 49));
            this.W0.setOnClickListener(new vc8(this, (byte) 0));
            jw4 jw4Var = new jw4(this.f0.getContext(), this);
            this.q6 = jw4Var;
            jw4Var.v = false;
            this.r6 = true;
            jw4Var.h = this;
            oc8 oc8Var2 = new oc8(this);
            this.B4.p0(this.f0);
            ImageReceiver imageReceiver = this.B4;
            imageReceiver.l1 = (byte) 2;
            imageReceiver.K0 = true;
            imageReceiver.h1 = oc8Var2;
            this.A4.p0(this.f0);
            ImageReceiver imageReceiver2 = this.A4;
            imageReceiver2.l1 = (byte) 2;
            imageReceiver2.K0 = true;
            imageReceiver2.h1 = oc8Var2;
            this.C4.p0(this.f0);
            ImageReceiver imageReceiver3 = this.C4;
            imageReceiver3.l1 = (byte) 2;
            imageReceiver3.K0 = true;
            imageReceiver3.h1 = oc8Var2;
            int rotation = ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
            CheckBox checkBox = new CheckBox(this.f0.getContext(), 2131232709);
            this.O0 = checkBox;
            checkBox.setDrawBackground(true);
            this.O0.setHasBorder(true);
            this.O0.setSize(34);
            this.O0.setCheckOffset(hm.L(1.0f));
            this.O0.c(y0(i10), -1);
            this.O0.setVisibility(8);
            this.f0.addView(this.O0, dve.d(34, 34.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 61.0f : 71.0f, 11.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.O0.getLayoutParams()).topMargin += hm.m;
            }
            this.O0.setOnClickListener(new vc8(this, (byte) 1));
            CounterView counterView = new CounterView(this.E);
            this.P0 = counterView;
            this.f0.addView(counterView, dve.d(40, 40.0f, 53, 0.0f, (rotation == 3 || rotation == 1) ? 58.0f : 68.0f, 64.0f, 0.0f));
            if (!this.s) {
                ((FrameLayout.LayoutParams) this.P0.getLayoutParams()).topMargin += hm.m;
            }
            this.P0.setOnClickListener(new vc8(this, (byte) 2));
            tf8 tf8Var = new tf8(this.E);
            this.p1 = tf8Var;
            tf8Var.setVisibility(8);
            this.p1.setAlpha(0.0f);
            this.p1.setLayoutManager(new zs((byte) 11, 0, true));
            tf8 tf8Var2 = this.p1;
            s30 s30Var = new s30(this, this.E, (byte) 13);
            this.q1 = s30Var;
            tf8Var2.setAdapter(s30Var);
            this.f0.addView(this.p1, dve.e(-1, 103, 51));
            this.p1.setOnItemClickListener(new mh4(this, (byte) 20));
            UndoView undoView = new UndoView(this.F, null, false, wqbVar);
            this.o1 = undoView;
            undoView.setAdditionalTranslationY(hm.L(112.0f));
            this.o1.h(-115203550, -1);
            this.f0.addView(this.o1, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            if (hm.A1()) {
                View view4 = new View(this.F);
                this.T3 = view4;
                view4.setContentDescription(nd6.M0(2131754925, "AccActionPlay"));
                this.T3.setFocusable(true);
                this.T3.setOnClickListener(new vc8(this, (byte) 3));
                this.f0.addView(this.T3, dve.e(64, 64, 17));
            }
            asb.R(this.o0, sqb.e(y0(i11), 6.0f), asb.M(i11), asb.e(i11), wqbVar);
            asb.X(this.o0, i12, wqbVar);
            td8 td8Var = this.R;
            td8Var.j0 = true;
            td8Var.h0 = false;
            npb m = td8Var.m(this.h0.getContext());
            hm.B2(m);
            this.f0.addView(m);
            this.R.Q(this.f0);
            this.R.P();
            this.a.a(false, false);
            return;
        }
        G2();
    }

    public final boolean T2() {
        sp5 sp5Var = this.p2;
        if (sp5Var != null && sp5Var.d && !sp5Var.e) {
            return true;
        }
        return false;
    }

    public final void U(TLRPC.Document document, TLRPC.Document document2, boolean z, defpackage.c cVar) {
        float f;
        this.A7 = document;
        this.z7 = document2;
        this.B7 = z;
        this.C7 = false;
        this.D7 = cVar;
        this.a6 = 0.0f;
        this.e6 = 0.0f;
        if (this.o5 != null) {
            cf8 cf8Var = this.x5;
            if (cf8Var != null) {
                cf8Var.m(false, false);
            }
            this.o5.c();
            ArrayList arrayList = this.q5;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        if (this.A7 != null) {
            ArrayList arrayList2 = this.q5;
            if (arrayList2 == null) {
                this.q5 = new ArrayList();
            } else {
                arrayList2.clear();
            }
            TLRPC.Document document3 = this.A7;
            int i = this.U;
            ArrayList arrayList3 = null;
            if (document3 != null) {
                ArrayList arrayList4 = new ArrayList();
                int size = document3.attributes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.DocumentAttribute documentAttribute = document3.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeSticker)) {
                        TLRPC.TL_messages_stickerSet n0 = iu6.d0(i).n0(documentAttribute.stickerset, true);
                        if (n0 != null && n0.packs != null) {
                            for (int i3 = 0; i3 < n0.packs.size(); i3++) {
                                TLRPC.TL_stickerPack tL_stickerPack = n0.packs.get(i3);
                                if (tL_stickerPack.documents.contains(Long.valueOf(document3.id)) && uw3.g(tL_stickerPack.emoticon) != null) {
                                    arrayList4.add(tL_stickerPack.emoticon);
                                }
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            if (!TextUtils.isEmpty(documentAttribute.alt) && uw3.g(documentAttribute.alt) != null) {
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
        cf8 cf8Var2 = this.s5;
        if (cf8Var2 != null) {
            cf8Var2.setCutOutState(false);
        }
        k2(true, false);
        ImageView imageView = this.d1;
        if (imageView != null) {
            if (this.B7) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            imageView.setAlpha(f);
        }
    }

    public final boolean U0() {
        if (this.d2 != 11) {
            int i = this.O4;
            if (i >= 0 && i < this.g7.size()) {
                of8 of8Var = this.d;
                if (of8Var != null && !of8Var.O()) {
                    return true;
                }
                Object obj = this.g7.get(this.O4);
                if (obj instanceof lq6) {
                    return ((lq6) obj).i();
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void U1(o22 o22Var) {
        this.b2 = o22Var;
        b46 b46Var = this.c2;
        if (b46Var != null) {
            b46Var.a();
            this.c2 = null;
        }
        if (o22Var != null) {
            egc egcVar = o22Var.j1;
            if (egcVar == null) {
                egcVar = new egc(o22Var.getWindow());
                o22Var.j1 = egcVar;
            }
            this.c2 = new b46(egcVar);
        }
    }

    public final void V() {
        xg8 xg8Var = this.V8;
        if (xg8Var != null && xg8Var.f()) {
            return;
        }
        this.V8 = nd3.b().k(this.d9);
    }

    public final boolean V0() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    public final void V1() {
        zv1 zv1Var;
        TLRPC.Chat chat;
        of8 of8Var = this.d;
        if (of8Var != null) {
            if (of8Var.u() != null && this.h > 0 && this.d.u().size() >= this.h && !this.d.w(this.O4)) {
                if (this.n && (zv1Var = this.k4) != null && (chat = zv1Var.e) != null && !de2.N(chat) && chat.slowmode_enabled) {
                    jk.K(this.E, nd6.M0(2131745006, "Slowmode"), nd6.M0(2131744999, "SlowmodeSelectSendError")).o();
                    return;
                }
                return;
            }
            int D = this.d.D(this.O4, l0());
            boolean w = this.d.w(this.O4);
            this.O0.b(w, true);
            if (D >= 0) {
                s30 s30Var = this.q1;
                if (w) {
                    s30Var.i(D);
                    this.p1.A0(D);
                } else {
                    s30Var.s(D);
                    if (D == 0) {
                        this.q1.g(0);
                    }
                }
            }
            O2();
        }
    }

    public final void W0() {
        WindowManager.LayoutParams layoutParams = this.e0;
        layoutParams.flags = -2147417856;
        layoutParams.softInputMode = 272;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            fd4.g(e, true);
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
                fd4.g(th, true);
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
        Paint paint = f9;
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
            fd4.g(e, true);
        }
        if (z2) {
            bitmap.recycle();
        }
        createBitmap.recycle();
    }

    public final void X1(CharSequence charSequence) {
        nf8 nf8Var = this.N;
        this.e4 = (String) charSequence;
        nf8Var.c(charSequence);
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
                ofFloat.addUpdateListener(new fc8(this, (byte) 0));
                ofFloat.addListener(new oe8(this, z, (byte) 0));
                this.k3 = ofFloat;
                ofFloat.start();
            } else {
                uf8 uf8Var = this.i3;
                if (!z) {
                    i = 8;
                }
                uf8Var.setVisibility(i);
                uf8 uf8Var2 = this.i3;
                if (z) {
                    f = 1.0f;
                }
                uf8Var2.setAlpha(f);
            }
            if (this.l2 && this.j7 == null) {
                r7 r7Var = this.p0;
                if (z) {
                    r7Var.S(9);
                } else {
                    r7Var.u(9);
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
                return hm.L(14.0f);
            } else {
                return 0;
            }
        }
        return hm.L(16.0f);
    }

    public final void Z0(android.graphics.Canvas r59) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.Z0(android.graphics.Canvas):void");
    }

    public final boolean Z1(int i) {
        lf8 lf8Var = this.j7;
        if (lf8Var != null) {
            if (lf8Var.a(i) || this.j7.e(i)) {
                boolean z = rha.a;
                if (ga6.e(1024)) {
                    File b = this.j7.b(i);
                    if (b != null && b.exists()) {
                        return true;
                    }
                    if (rha.x0 && (this.j7.d(i) instanceof TLRPC.Document)) {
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
        int L;
        int i2 = 0;
        if (i >= 0) {
            if (i != 1 && (i != 0 || this.d2 != 1)) {
                if (i == 3 && this.M1 != null) {
                    int L2 = hm.L(8.0f);
                    if (!this.s) {
                        i2 = hm.m;
                    }
                    return this.M1.getAdditionalTop() + L2 + i2;
                } else if (i != 0 && i != 4 && i != 5) {
                    L = hm.L(14.0f);
                    if (!this.s) {
                        i2 = hm.m;
                    }
                }
            } else {
                L = hm.L(16.0f);
                if (!this.s) {
                    i2 = hm.m;
                }
            }
            return L + i2;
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
            o22 o22Var = this.b2;
            if (o22Var != null) {
                dy0 dy0Var = o22Var.c;
                dy0Var.setScaleX(1.0f);
                dy0Var.setScaleY(1.0f);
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
        this.o6.addListener(new ge8(this, (byte) 7));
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
                        this.a3 = intValue / ((float) this.S4.L0());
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
                    bl3 bl3Var = new bl3(null);
                    bl3Var.p2 = url;
                    ((LaunchActivity) this.E).u0(bl3Var, false, true);
                    z(false, false);
                    return;
                }
                return;
            } else if (this.k4 != null && ((clickableSpan instanceof kbc) || hm.D3(url))) {
                jk.n0(this.k4, url, true, true);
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
                ie ieVar = this.Q1;
                if (ieVar != null) {
                    ieVar.dismiss();
                    this.Q1 = null;
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            try {
                ie o = alertDialog$Builder.o();
                this.Q1 = o;
                o.setCanceledOnTouchOutside(true);
                this.Q1.setOnDismissListener(new o1(this, (byte) 29));
            } catch (Exception e2) {
                fd4.g(e2, true);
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
            if (this.v7 && !TextUtils.equals(this.w7, text) && this.d.S(this.O4) != 0 && this.d.G() > 0) {
                this.v7 = false;
            }
            iu6 d0 = iu6.d0(this.U);
            zv1 zv1Var = this.k4;
            if (zv1Var != null && ((encryptedChat = zv1Var.h) == null || hm.W0(encryptedChat.layer) >= 101)) {
                z = true;
            } else {
                z = false;
            }
            ArrayList Y = d0.Y(charSequenceArr, z, true);
            CharSequence charSequence = charSequenceArr[0];
            this.w7 = charSequence;
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                lq6Var.a = charSequence;
                lq6Var.n = Y;
            } else if (obj instanceof pq6) {
                pq6 pq6Var = (pq6) obj;
                pq6Var.I = charSequence;
                pq6Var.n = Y;
            }
            if (text.length() != 0 && !this.d.w(this.O4)) {
                V1();
            }
            of8 of8Var = this.d;
            if (of8Var != null) {
                of8Var.f(text);
            }
        }
    }

    public final ClippingImageView[] c0(pf8 pf8Var) {
        int i;
        if (!hm.O1() && pf8Var != null && pf8Var.m != null) {
            i = 1;
        } else {
            i = 0;
        }
        ClippingImageView[] clippingImageViewArr = new ClippingImageView[i + 1];
        clippingImageViewArr[0] = this.i0;
        if (i != 0) {
            nja njaVar = pf8Var.m;
            clippingImageViewArr[1] = njaVar;
            njaVar.setAdditionalTranslationY(pf8Var.n);
        }
        return clippingImageViewArr;
    }

    public final void c1(pf8 pf8Var) {
        if (this.v2) {
            w1(true);
        }
        s67 s67Var = this.S4;
        if (s67Var != null && !s67Var.P) {
            ad4.G(this.U).f(this.S4.F0());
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
        se8 se8Var = this.U1;
        if (se8Var != null) {
            se8Var.scrollTo(0, 0);
        }
        this.d2 = 0;
        this.e2 = false;
        this.f2 = false;
        this.g2 = false;
        this.i2 = false;
        hp5 hp5Var = this.i5;
        if (hp5Var != null) {
            hp5Var.a();
            this.i5 = null;
        }
        this.b2 = null;
        b46 b46Var = this.c2;
        if (b46Var != null) {
            b46Var.a();
            this.c2 = null;
        }
        ln lnVar = this.k2;
        if (lnVar != null) {
            lnVar.w(this.f0);
            this.k2 = null;
        }
        for (int i = 0; i < 3; i++) {
            ud8 ud8Var = this.X0[i];
            if (ud8Var != null) {
                ud8Var.d(-1, false, true);
            }
        }
        x1(0);
        vd8 vd8Var = this.Y7;
        if (vd8Var != null) {
            vd8Var.a();
        }
        this.o1.d(0, false);
        this.B4.g0(null);
        this.E4.a();
        this.A4.g0(null);
        this.D4.a();
        this.C4.g0(null);
        this.F4.a();
        this.f0.post(new kc8(this, pf8Var, (byte) 0));
        of8 of8Var = this.d;
        if (of8Var != null) {
            of8Var.F();
        }
        pf5 pf5Var = this.m1;
        pf5Var.d.clear();
        pf5Var.e.clear();
        pf5Var.c.clear();
        of8 of8Var2 = this.d;
        if (of8Var2 != null) {
            of8Var2.C();
        }
        this.d = null;
        this.q1.f();
        this.j7 = null;
        this.r4 = false;
        this.u8 = 0.0f;
        this.v8 = 1.0f;
        if (pf8Var != null) {
            pf8Var.a.v0(true, true);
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

    public final boolean c2(FrameLayout frameLayout) {
        org.telegram.ui.ActionBar.e eVar = this.l4;
        if ((eVar instanceof zv1) && de2.V(((zv1) eVar).e)) {
            v31 f = new d41(frameLayout, this.w2).f(ye7.t1(this.U).m4.p1.f(), new wc8(this, (byte) 3));
            f.w = new wc8(this, (byte) 4);
            this.t7 = f.j();
            return true;
        }
        return false;
    }

    public final void d(android.graphics.Canvas r25, int r26, int r27, int r28, int r29, float r30, defpackage.b53 r31, defpackage.dq6 r32) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d(android.graphics.Canvas, int, int, int, int, float, b53, dq6):void");
    }

    public final vc1 d0() {
        of8 of8Var = this.d;
        if (of8Var != null && of8Var.z()) {
            return this.W1;
        }
        return this.V1;
    }

    public final void d1(defpackage.s67 r22, org.telegram.tgnet.TLRPC.FileLocation r23, defpackage.ep5 r24, defpackage.ep5 r25, java.util.ArrayList r26, java.util.ArrayList r27, java.util.List r28, int r29, defpackage.pf8 r30) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.d1(s67, org.telegram.tgnet.TLRPC$FileLocation, ep5, ep5, java.util.ArrayList, java.util.ArrayList, java.util.List, int, pf8):void");
    }

    public final void d2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.w2, this.E);
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, "OK"), null);
        s67 s67Var = this.S4;
        if (s67Var != null && s67.K4(s67Var.k) && ad4.G(this.S4.K1).S(this.b5[0])) {
            ieVar.U = nd6.M0(2131746899, null);
        } else {
            ieVar.U = nd6.M0(2131746913, null);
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
                s67 s67Var = this.S4;
                boolean z2 = false;
                File file = null;
                file = null;
                file = null;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = null;
                if (s67Var != null) {
                    boolean K4 = s67.K4(s67Var.k);
                    if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                        File file2 = new File(this.S4.k.attachPath);
                        if (file2.exists()) {
                            file = file2;
                        }
                    }
                    if (file == null) {
                        ad4.G(this.U);
                        file = ad4.M(this.S4.k, false, true);
                    }
                    z2 = K4;
                } else if (this.Z4 != null) {
                    ad4.G(this.U);
                    ep5 ep5Var = this.Z4;
                    if (ep5Var == null) {
                        tL_fileLocationToBeDeprecated = null;
                    } else {
                        tL_fileLocationToBeDeprecated = ep5Var.f;
                    }
                    String o0 = o0(ep5Var);
                    if (this.y5 == 0 && !this.A5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File J = ad4.J(tL_fileLocationToBeDeprecated, o0, z, true);
                    if (J != null && J.exists()) {
                        file = J;
                    } else {
                        ad4.G(this.U);
                        ep5 ep5Var2 = this.Z4;
                        if (ep5Var2 != null) {
                            tL_fileLocationToBeDeprecated2 = ep5Var2.f;
                        }
                        file = ad4.J(tL_fileLocationToBeDeprecated2, o0(ep5Var2), false, true);
                    }
                } else {
                    lf8 lf8Var = this.j7;
                    if (lf8Var != null) {
                        file = lf8Var.b(this.O4);
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(ad4.z(4), file.getName());
                }
                if (file != null && file.exists()) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    if (z2) {
                        intent.setType("video/mp4");
                    } else {
                        s67 s67Var2 = this.S4;
                        if (s67Var2 != null) {
                            intent.setType(s67Var2.t1());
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
                    this.E.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, "ShareFile")), 500);
                    return;
                }
                d2();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void e2(final vc1 vc1Var, boolean z, boolean z2, final float[] fArr) {
        float f;
        float f2;
        int i;
        of8 of8Var = this.d;
        if (of8Var != null && of8Var.l()) {
            f = 175.0f;
        } else {
            f = 58.0f;
        }
        float L = hm.L(f);
        float f3 = 1.0f;
        if (vc1Var == this.W1) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        float f4 = L * f2;
        Integer num = null;
        if (!z2) {
            vc1Var.animate().setListener(null).cancel();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            vc1Var.setVisibility(i);
            if (z) {
                f4 = 0.0f;
            }
            vc1Var.setTranslationY(f4);
            float alpha = this.Q0.getAlpha();
            if (!z) {
                f3 = 0.0f;
            }
            fArr[0] = f3;
            vc1Var.setAlpha(alpha * f3);
        } else if (z) {
            if (vc1Var.getTag() == null) {
                if (vc1Var.getVisibility() != 0) {
                    vc1Var.setVisibility(0);
                    vc1Var.setAlpha(this.Q0.getAlpha());
                    vc1Var.setTranslationY(f4);
                }
                vc1Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final PhotoViewer b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r4;
                        float[] fArr2 = fArr;
                        vc1 vc1Var2 = vc1Var;
                        PhotoViewer photoViewer = this.b;
                        switch (b) {
                            case 0:
                                Drawable[] drawableArr = PhotoViewer.e9;
                                float alpha2 = photoViewer.Q0.getAlpha();
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction;
                                vc1Var2.setAlpha(alpha2 * animatedFraction);
                                if (vc1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout = photoViewer.X7;
                                    if (frameLayout != null) {
                                        frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                            default:
                                Drawable[] drawableArr2 = PhotoViewer.e9;
                                float alpha3 = photoViewer.Q0.getAlpha();
                                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                                fArr2[0] = animatedFraction2;
                                vc1Var2.setAlpha(alpha3 * animatedFraction2);
                                if (vc1Var2 == photoViewer.V1) {
                                    FrameLayout frameLayout2 = photoViewer.X7;
                                    if (frameLayout2 != null) {
                                        frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    }
                                    photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                    photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.H0();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(r53.h).start();
            }
        } else if (vc1Var.getTag() != null) {
            vc1Var.animate().translationY(f4).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final PhotoViewer b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r4;
                    float[] fArr2 = fArr;
                    vc1 vc1Var2 = vc1Var;
                    PhotoViewer photoViewer = this.b;
                    switch (b) {
                        case 0:
                            Drawable[] drawableArr = PhotoViewer.e9;
                            float alpha2 = photoViewer.Q0.getAlpha();
                            float animatedFraction = valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction;
                            vc1Var2.setAlpha(alpha2 * animatedFraction);
                            if (vc1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout = photoViewer.X7;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                        default:
                            Drawable[] drawableArr2 = PhotoViewer.e9;
                            float alpha3 = photoViewer.Q0.getAlpha();
                            float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                            fArr2[0] = animatedFraction2;
                            vc1Var2.setAlpha(alpha3 * animatedFraction2);
                            if (vc1Var2 == photoViewer.V1) {
                                FrameLayout frameLayout2 = photoViewer.X7;
                                if (frameLayout2 != null) {
                                    frameLayout2.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                }
                                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-b10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                            }
                            photoViewer.H0();
                            return;
                    }
                }
            }).setDuration(420L).setInterpolator(r53.h).withEndAction(new sc1(vc1Var, (byte) 1)).start();
        }
        if (z) {
            num = 1;
        }
        vc1Var.setTag(num);
    }

    public final void f(android.graphics.Bitmap r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.f(android.graphics.Bitmap):void");
    }

    public final int f0(int i, boolean z) {
        int measuredHeight;
        int additionalTop;
        boolean z2;
        if (!z && !(z2 = this.s)) {
            measuredHeight = (hm.n - this.t2.bottom) + hm.q.y;
            if ((i == 0 || i == 4 || i == 5) && this.d2 != 1 && !z2) {
                measuredHeight += hm.m;
            }
        } else {
            measuredHeight = this.f0.getMeasuredHeight();
        }
        if ((i == 0 && this.d2 == 1) || i == 1) {
            additionalTop = hm.L(144.0f);
        } else if (i == 2) {
            additionalTop = hm.L(214.0f);
        } else if (i == 3) {
            additionalTop = this.M1.getAdditionalTop() + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.M1.getAdditionalBottom() + hm.L(48.0f);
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
        of8 of8Var = this.d;
        boolean z5 = false;
        if (of8Var != null && of8Var.z()) {
            z3 = true;
        } else {
            z3 = false;
        }
        yd8 yd8Var = this.V1;
        if (z && !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        e2(yd8Var, z4, z2, this.E7);
        zd8 zd8Var = this.W1;
        if (z && z3) {
            z5 = true;
        }
        e2(zd8Var, z5, z2, this.F7);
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
        dq6 dq6Var;
        if (this.o6 != null) {
            f5 = hm.R1(0.0f, this.f6, this.k6);
            f = hm.R1(this.Z5, this.d6, this.k6);
            f2 = hm.R1(this.a6, this.e6, this.k6);
            f3 = hm.R1(this.X5, this.c6, this.k6);
            f4 = hm.R1(this.W5, this.b6, this.k6);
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
        b53 b53Var = this.E1;
        int i = b53Var.i;
        if (i == 90 || i == 270) {
            o = q;
            q = o;
        }
        float f17 = b53Var.j;
        float f18 = b53Var.k;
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
        hf8 hf8Var = this.W4;
        if (i2 != 1 && ((this.t4 != 1 || this.n6 == 0) && hf8Var.c != null)) {
            float f26 = f22 * f25;
            float f27 = f24 * f25;
            if (f13 * f15 > f14) {
                f13 = f16;
            }
            float A = te4.A((f12 * f13) / f21, f26, 0.0f, f26);
            float A2 = te4.A((f15 * f13) / f21, f27, 0.0f, f27);
            canvas.clipRect((-A) / 2.0f, (-A2) / 2.0f, A / 2.0f, A2 / 2.0f);
        }
        if (this.d2 == 1 || b53Var.a) {
            TextureView textureView = this.C2;
            if (textureView != null) {
                dq6 dq6Var2 = hf8Var.c;
                if (dq6Var2 != null && dq6Var2.l) {
                    f8 = -1.0f;
                } else {
                    f8 = 1.0f;
                }
                textureView.setScaleX(f8);
                jf8 jf8Var = this.F2;
                if (jf8Var != null) {
                    jf8Var.setScaleX(this.C2.getScaleX());
                }
            }
            dq6 dq6Var3 = hf8Var.c;
            if (dq6Var3 != null) {
                f6 = dq6Var3.c;
                f7 = 1.0f;
            } else {
                f6 = 1.0f;
                f7 = 1.0f;
            }
            float A3 = ((f25 / min) / te4.A(f6, f7, 0.0f, f7)) * f6;
            canvas.translate(b53Var.d * f7, b53Var.e * f7);
            canvas.scale(A3, A3);
            canvas.translate(yqb.C(b53Var.b, f19, min, f7), yqb.C(b53Var.c, f20, min, f7));
            float f28 = b53Var.g + i;
            if (f28 > 180.0f) {
                f28 -= 360.0f;
            }
            canvas.rotate(f28);
        }
        if (!this.g7.isEmpty() && (dq6Var = hf8Var.c) != null && dq6Var.l) {
            f10 = 1.0f;
            canvas.scale(-1.0f, 1.0f);
        } else {
            f10 = 1.0f;
        }
        if (f5 > 0.0f) {
            canvas.scale(f10 - (2.0f * f5), f10);
            canvas.skew(0.0f, te4.z(f10, f5, 4.0f * f5, 0.25f));
        }
    }

    public final int g0() {
        return f0(this.t4, false);
    }

    public final void g1() {
        Activity activity;
        if (!hm.F1(this.E)) {
            if (!hm.E && (Build.VERSION.SDK_INT < 24 || (activity = this.E) == null || !activity.isInMultiWindowMode())) {
                if (this.G2 != null) {
                    if (!this.P3) {
                        return;
                    }
                } else {
                    xe8 xe8Var = this.g0;
                    if (xe8Var == null || !xe8Var.y || !xe8Var.H) {
                        return;
                    }
                }
                p1();
                return;
            }
            fd4.b("PhotoViewer: onStop in multi-window mode, keep playing");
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
        if (this.f8 == 1) {
            return new Size(this.i8, this.j8);
        }
        int i2 = this.e8;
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
        if (this.i8 > this.j8) {
            i = this.i8;
        } else {
            i = this.j8;
        }
        float f2 = f / i;
        if (this.e8 == this.f8 - 1 && f2 >= 1.0f) {
            round2 = this.i8;
            round = this.j8;
        } else {
            round = Math.round((this.j8 * f2) / 2.0f) << 1;
            round2 = Math.round((this.i8 * f2) / 2.0f) << 1;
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
            this.g8 = this.e8;
        }
        AnimatorSet animatorSet = this.a8;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.a8 = new AnimatorSet();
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
            this.U7.setTag(1);
            AnimatorSet animatorSet2 = this.a8;
            jp0 jp0Var = this.Q0;
            Property property = View.TRANSLATION_Y;
            int editTextHeight = this.V1.getEditTextHeight() + jp0Var.getHeight();
            if (this.s1) {
                i = hm.L(58.0f);
            } else {
                i = 0;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jp0Var, property, 0.0f, editTextHeight + i);
            jp0 jp0Var2 = this.Q0;
            Property property2 = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jp0Var2, property2, 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.T0, property, 0.0f, hm.L(158.0f));
            View view3 = this.k0;
            if (this.R4) {
                f10 = 0.0f;
            } else {
                f10 = 1.0f;
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(view3, property2, f10, 1.0f));
        } else {
            this.U7.setTag(null);
            AnimatorSet animatorSet3 = this.a8;
            qf8 qf8Var = this.U7;
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qf8Var, property3, 0.0f, hm.L(166.0f));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.V7, property3, 0.0f, hm.L(166.0f));
            View view4 = this.k0;
            Property property4 = View.ALPHA;
            if (this.R4) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatorSet3.playTogether(ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view4, property4, 1.0f, f));
        }
        this.a8.addListener(new oe8(this, z, (byte) 3));
        this.a8.setDuration(200L);
        this.a8.setInterpolator(hm.G);
        this.a8.start();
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
        xe8 xe8Var;
        if (this.G2 != null || ((xe8Var = this.g0) != null && xe8Var.y)) {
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
        int L;
        int width = this.f0.getWidth();
        if (i != 1) {
            if (i == 0) {
                if (this.d2 != 1) {
                    return width;
                }
            } else if (i != 4 && i != 5 && i != 3) {
                L = hm.L(28.0f);
                return width - L;
            } else {
                return width;
            }
        }
        L = hm.L(32.0f);
        return width - L;
    }

    public final void i1() {
        final File file;
        final s67 s67Var;
        final boolean z;
        final boolean z2;
        final boolean z3;
        boolean z4;
        boolean z5;
        if (!j()) {
            return;
        }
        s67 s67Var2 = this.S4;
        File file2 = null;
        if (s67Var2 != null) {
            if (s67Var2.t() && !this.S4.U2()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4 && this.S4.O3()) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean K4 = s67.K4(this.S4.k);
            if (!TextUtils.isEmpty(this.S4.k.attachPath)) {
                File file3 = new File(this.S4.k.attachPath);
                if (file3.exists()) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                ad4.G(this.U);
                file2 = ad4.M(this.S4.k, false, true);
            }
            s67Var = s67Var2;
            file = file2;
            z2 = z4;
            z3 = z5;
            z = K4;
        } else {
            file = null;
            s67Var = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if (file != null && file.exists()) {
            this.i7 = new a0(this, this.O4, new ArrayList(this.X6), this.d);
            bf8 bf8Var = new bf8();
            bf8Var.c = false;
            u2(false, true, bf8Var);
            hm.d3(new Runnable() {
                @Override
                public final void run() {
                    int intValue;
                    float f;
                    float f2;
                    x20 x20Var;
                    Drawable[] drawableArr = PhotoViewer.e9;
                    PhotoViewer photoViewer = PhotoViewer.this;
                    photoViewer.getClass();
                    File file4 = file;
                    Pair L0 = hm.L0(file4);
                    int i = photoViewer.V3;
                    photoViewer.V3 = i - 1;
                    String absolutePath = file4.getAbsolutePath();
                    boolean z6 = z;
                    if (z6) {
                        intValue = 0;
                    } else {
                        intValue = ((Integer) L0.first).intValue();
                    }
                    lq6 lq6Var = new lq6(i, absolutePath, intValue, z6, 0, 0);
                    lq6Var.m(L0);
                    photoViewer.d2 = 2;
                    photoViewer.v2 = false;
                    photoViewer.d = new we8(photoViewer, photoViewer.d, s67Var, lq6Var, z2, z3);
                    photoViewer.q1.f();
                    if (photoViewer.T6 == null) {
                        photoViewer.T6 = VelocityTracker.obtain();
                    }
                    photoViewer.H7 = (byte) 3;
                    photoViewer.A2(false, false);
                    photoViewer.t2(true, false);
                    zv1 zv1Var = photoViewer.k4;
                    if (zv1Var != null && zv1Var.a0 != null && zv1Var.Y7()) {
                        photoViewer.k4.a0.U();
                    } else {
                        photoViewer.W0();
                    }
                    photoViewer.M0.setAlpha(255);
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(null, null, null, null, null, null, Collections.singletonList(lq6Var), 0, null);
                    jp0 jp0Var = photoViewer.Q0;
                    float f3 = 96.0f;
                    if (photoViewer.s1) {
                        f = 154.0f;
                    } else {
                        f = 96.0f;
                    }
                    jp0Var.setTranslationY(hm.L(f));
                    kj3 kj3Var = photoViewer.T0;
                    if (photoViewer.s1) {
                        f2 = 154.0f;
                    } else {
                        f2 = 96.0f;
                    }
                    kj3Var.setTranslationY(hm.L(f2));
                    photoViewer.G.setTranslationY(-x20Var.getHeight());
                    gf8 gf8Var = photoViewer.R1;
                    if (photoViewer.s1) {
                        f3 = 154.0f;
                    }
                    gf8Var.setTranslationY(hm.L(f3));
                    photoViewer.G();
                    photoViewer.q2();
                    photoViewer.H7 = (byte) 0;
                }
            }, bf8Var.a);
            return;
        }
        d2();
    }

    public final void i2() {
        long a;
        if (this.E != null) {
            zv1 zv1Var = this.k4;
            if (zv1Var != null) {
                a = zv1Var.a();
            } else {
                of8 of8Var = this.d;
                if (of8Var != null) {
                    a = of8Var.a();
                } else {
                    return;
                }
            }
            long j = a;
            jk.H(this.E, j, -1L, 0, false, new oc8(this), null, new gk(-1, -14342875, 520093695, -1, -115203550, 620756991, brb.w0(null, brb.Ji, false), brb.w0(null, brb.Fi, false), brb.w0(null, brb.Hi, false)), null);
        }
    }

    public final boolean j() {
        zv1 zv1Var = this.k4;
        if (zv1Var != null) {
            if (zv1Var.f == null) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat != null && !de2.r0(chat)) {
                    if (de2.p(this.k4.e) || de2.u(this.k4.e)) {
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
            i = hm.m;
        } else {
            i = 0;
        }
        float measuredHeight = this.D1.getMeasuredHeight() - hm.L(64.0f);
        float min = Math.min(this.D1.getMeasuredWidth(), measuredHeight - i) - (hm.L(16.0f) << 1);
        return Math.max(min / q, min / o);
    }

    public final void j1(ArrayList arrayList, int i, n28 n28Var) {
        m1(null, null, null, null, null, arrayList, null, i, n28Var, null, 0L, 0L, 0L, true, null, null);
    }

    public final void j2(ArrayList arrayList) {
        boolean z;
        Integer num;
        mic micVar;
        s67 s67Var;
        boolean z2;
        kf8 kf8Var = this.f0;
        this.e0.softInputMode = 48;
        try {
            ((WindowManager) this.E.getSystemService("window")).updateViewLayout(this.h0, this.e0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        zv1 zv1Var = this.k4;
        if (zv1Var != null && zv1Var.a0 != null && zv1Var.getFragmentView() != null) {
            ns1 ns1Var = this.k4.a0;
            if (ns1Var.o3) {
                ns1Var.j2();
                z2 = true;
            } else {
                z2 = false;
            }
            hm.g3(this.k4.getParentActivity(), this.c);
            this.k4.getFragmentView().requestLayout();
            z = z2;
        } else {
            z = false;
        }
        String str = null;
        if (arrayList.size() == 1 && (micVar = this.G2) != null && micVar.S() > 1500 && (s67Var = this.S4) != null && s67.K4(s67Var.k)) {
            num = Integer.valueOf((int) (this.G2.S() / 1000));
        } else {
            num = null;
        }
        if (arrayList.size() == 1) {
            s67 s67Var2 = (s67) arrayList.get(0);
            String K = de2.K(ye7.t1(this.U).N0(Long.valueOf(-s67.B0(s67Var2.k))), false);
            if (!TextUtils.isEmpty(K)) {
                StringBuilder sb = new StringBuilder("https://");
                ow6.u(sb, ye7.t1(this.U).N2, "/", K, "/");
                sb.append(s67Var2.e1());
                str = sb.toString();
            }
        }
        de8 de8Var = new de8(this, this.E, this.k4, arrayList, str, num, kf8Var, z);
        de8Var.w0(false);
        de8Var.getWindow().setSoftInputMode(48);
        hm.d3(new h78(this, de8Var, (byte) 5), 250L);
        de8Var.show();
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
        ta8 ta8Var = this.D1;
        if (ta8Var != null && (animatorSet = ta8Var.s) != null) {
            animatorSet.cancel();
            ta8Var.s = null;
            ta8Var.f = false;
        }
    }

    public final defpackage.xi2 k0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.k0():xi2");
    }

    public final void k1(TLRPC.FileLocation fileLocation, ep5 ep5Var, if8 if8Var) {
        m1(null, fileLocation, ep5Var, null, null, null, null, 0, if8Var, null, 0L, 0L, 0L, true, null, null);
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
        h6b h6bVar = this.o5;
        int i4 = 8;
        float f4 = 0.0f;
        float f5 = 1.0f;
        if (!z2) {
            h6bVar.animate().setListener(null).cancel();
            h6b h6bVar2 = this.o5;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            h6bVar2.setVisibility(i2);
            this.o5.setAlpha(this.Q0.getAlpha());
            this.r5.animate().setListener(null).cancel();
            ae8 ae8Var = this.r5;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ae8Var.setVisibility(i3);
            ae8 ae8Var2 = this.r5;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ae8Var2.setAlpha(f3);
        } else if (z) {
            if (h6bVar.getTag() == null) {
                this.o5.animate().setListener(null).cancel();
                this.r5.animate().setListener(null).cancel();
                if (this.o5.getVisibility() != 0) {
                    this.o5.setVisibility(0);
                    this.o5.animate().alpha(1.0f).start();
                    this.r5.setVisibility(0);
                    this.r5.animate().alpha(1.0f).start();
                }
            }
        } else if (h6bVar.getTag() != null) {
            this.o5.animate().setListener(null).cancel();
            this.o5.animate().alpha(0.0f).setListener(new kg4(this.o5)).start();
            this.r5.animate().setListener(null).cancel();
            this.r5.animate().alpha(0.0f).setListener(new kg4(this.r5)).start();
        }
        h6b h6bVar3 = this.o5;
        if (z) {
            num = num3;
        } else {
            num = null;
        }
        h6bVar3.setTag(num);
        if (z && this.s5.o0 != 1 && !this.B7) {
            z3 = true;
        } else {
            z3 = false;
        }
        cf8 cf8Var = this.s5;
        if (!z2) {
            cf8Var.animate().setListener(null).cancel();
            cf8 cf8Var2 = this.s5;
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            cf8Var2.setVisibility(i);
            cf8 cf8Var3 = this.s5;
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            cf8Var3.setAlpha(f2);
        } else if (z3) {
            if (cf8Var.getTag() == null) {
                this.s5.animate().setListener(null).cancel();
                if (this.s5.getVisibility() != 0) {
                    this.s5.setVisibility(0);
                }
                this.s5.animate().alpha(1.0f).start();
            }
        } else if (cf8Var.getTag() != null) {
            this.s5.animate().setListener(null).cancel();
            this.s5.animate().alpha(0.0f).setListener(new kg4(this.s5)).start();
        }
        cf8 cf8Var4 = this.s5;
        if (z3) {
            num2 = num3;
        } else {
            num2 = null;
        }
        cf8Var4.setTag(num2);
        if (z && this.s5.o0 == 1 && !this.B7) {
            z4 = true;
        } else {
            z4 = false;
        }
        g2(z4, z2);
        h6b h6bVar4 = this.o5;
        if (z && this.s5.o0 == 1 && this.x5.u0 && !this.u5.u0 && !this.v5.u0) {
            z5 = true;
        } else {
            z5 = false;
        }
        h6bVar4.setOutlineVisible(z5);
        if (!z || this.s5.o0 != 1 || this.u5.u0 || this.v5.u0) {
            z6 = false;
        }
        cf8 cf8Var5 = this.x5;
        if (!z2) {
            cf8Var5.animate().setListener(null).cancel();
            cf8 cf8Var6 = this.x5;
            if (z6) {
                i4 = 0;
            }
            cf8Var6.setVisibility(i4);
            cf8 cf8Var7 = this.x5;
            if (z6) {
                f4 = 1.0f;
            }
            cf8Var7.setAlpha(f4);
            cf8 cf8Var8 = this.x5;
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            cf8Var8.setScaleX(f);
            cf8 cf8Var9 = this.x5;
            if (!z6) {
                f5 = 0.8f;
            }
            cf8Var9.setScaleY(f5);
        } else if (z6) {
            if (cf8Var5.getTag() == null) {
                this.x5.animate().setListener(null).cancel();
                if (this.x5.getVisibility() != 0) {
                    this.x5.setVisibility(0);
                }
                um8.t(this.x5.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), r53.h, 400L);
            }
        } else if (cf8Var5.getTag() != null) {
            this.x5.animate().setListener(null).cancel();
            um8.t(this.x5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new kg4(this.x5)), r53.h, 400L);
        }
        cf8 cf8Var10 = this.x5;
        if (!z6) {
            num3 = null;
        }
        cf8Var10.setTag(num3);
    }

    public final void l() {
        if (this.d2 == 11) {
            cf8 cf8Var = this.s5;
            if (cf8Var.o0 == 2) {
                cf8Var.setCutOutState(true);
                g2(true, true);
                this.o5.g();
                this.f0.invalidate();
            }
        }
    }

    public final defpackage.qhc l0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.l0():qhc");
    }

    public final boolean l1(s67 s67Var, zv1 zv1Var, long j, long j2, long j3, if8 if8Var) {
        return m1(s67Var, null, null, null, null, null, null, 0, if8Var, zv1Var, j, j2, j3, true, null, null);
    }

    public final void l2(boolean z) {
        Integer num;
        float f;
        float f2;
        xe8 xe8Var;
        Object tag = this.s3.getTag();
        if (z) {
            if (tag == null) {
                if (!this.s3.s && ((xe8Var = this.g0) == null || !xe8Var.y || xe8Var.w.isEmpty())) {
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
        je8 je8Var = this.s3;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        je8Var.setTag(num);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.t3 = animatorSet2;
        je8 je8Var2 = this.s3;
        Property property = View.ALPHA;
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(je8Var2, property, f);
        je8 je8Var3 = this.s3;
        Property property2 = View.SCALE_X;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(je8Var3, property2, f2);
        je8 je8Var4 = this.s3;
        Property property3 = View.SCALE_Y;
        if (!z) {
            f4 = 0.5f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(je8Var4, property3, f4);
        je8 je8Var5 = this.s3;
        Property property4 = View.TRANSLATION_Y;
        if (!z) {
            f3 = hm.L(12.0f);
        }
        animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(je8Var5, property4, f3));
        this.t3.setDuration(380L);
        this.t3.setInterpolator(r53.h);
        this.t3.addListener(new ge8(this, (byte) 1));
        this.t3.start();
    }

    public final void m() {
        Runnable runnable = this.I2;
        if (runnable != null) {
            hm.r(runnable);
            this.I2 = null;
        }
    }

    public final long m0() {
        xe8 xe8Var = this.g0;
        if (xe8Var != null && xe8Var.y) {
            return xe8Var.getCurrentPosition();
        }
        mic micVar = this.G2;
        if (micVar == null) {
            return 0L;
        }
        return micVar.S();
    }

    public final boolean m1(s67 s67Var, TLRPC.FileLocation fileLocation, ep5 ep5Var, ep5 ep5Var2, ArrayList arrayList, ArrayList arrayList2, List list, int i, of8 of8Var, zv1 zv1Var, long j, long j2, long j3, boolean z, lf8 lf8Var, Integer num) {
        TLRPC.Message message;
        of8 of8Var2;
        iu1 iu1Var;
        iu1 iu1Var2;
        iu1 iu1Var3;
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        PhotoViewer photoViewer = this;
        if (photoViewer.E != null && !photoViewer.e && ((of8Var != null || !photoViewer.p()) && (s67Var != null || fileLocation != null || arrayList != null || list != null || arrayList2 != null || ep5Var != null || lf8Var != null))) {
            pf8 M = of8Var.M(s67Var, fileLocation, i, true, false);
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
                if ((zv1Var != null && zv1Var.h != null) || ((photoViewer.y5 != 0 && ye7.t1(photoViewer.U).F2(photoViewer.y5)) || ((s67Var != null && (ye7.t1(photoViewer.U).F2(s67.B0(s67Var.k)) || ((message = s67Var.k) != null && message.noforwards))) || ((s67Var != null && s67Var.y2()) || photoViewer.M0(lf8Var))))) {
                    photoViewer.e0.flags |= 8192;
                    hm.f2();
                } else {
                    photoViewer.e0.flags &= -8193;
                    hm.f2();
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
                photoViewer.v7 = false;
                photoViewer.v2 = false;
                photoViewer.P = true;
                photoViewer.Q = false;
                photoViewer.z3 = true;
                photoViewer.E2 = false;
                photoViewer.k4 = zv1Var;
                photoViewer.s4 = num != null;
                wd8 wd8Var = photoViewer.h1;
                if (wd8Var != null) {
                    wd8Var.setImage((Bitmap) null);
                }
                photoViewer.N.c("");
                photoViewer.N.a("", false);
                mf8 mf8Var = photoViewer.O;
                if (mf8Var != null) {
                    mf8Var.b(0, 0, false);
                    photoViewer.O.d(false, false);
                }
                photoViewer.G.setTitleScrollNonFitText(false);
                nba nbaVar = photoViewer.I7;
                if (nbaVar != null) {
                    nbaVar.a();
                    photoViewer.I7 = null;
                }
                nba nbaVar2 = (nba) new ov0(op7.f(photoViewer.U), photoViewer).b;
                nbaVar2.e(op7.l4);
                nbaVar2.b(op7.Z1);
                nbaVar2.b(op7.Y1);
                nbaVar2.b(op7.t3);
                nbaVar2.b(op7.X1);
                nbaVar2.b(op7.W);
                nbaVar2.b(op7.V);
                nbaVar2.b(op7.f3);
                nbaVar2.b(op7.v);
                nbaVar2.b(op7.c2);
                nbaVar2.b(op7.b2);
                nbaVar2.b(op7.m0);
                nbaVar2.b(op7.y1);
                photoViewer.I7 = nbaVar2;
                photoViewer.d = of8Var;
                photoViewer.H5 = j2;
                photoViewer.D5 = j;
                photoViewer.E5 = (zv1Var == null || (iu1Var3 = zv1Var.D0) == null || !iu1Var3.O) ? null : zv1Var.F3;
                photoViewer.F5 = (zv1Var == null || (iu1Var2 = zv1Var.D0) == null || !iu1Var2.O) ? null : zv1Var.I3;
                photoViewer.G5 = (zv1Var == null || (iu1Var = zv1Var.D0) == null || !iu1Var.O) ? false : true;
                photoViewer.C5 = j3;
                photoViewer.q1.f();
                photoViewer.j7 = lf8Var;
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
                    photoViewer.C();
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
                    if (s67Var != null) {
                        int i2 = s67Var.K1;
                        ln m = M.o ? M.a.m() : null;
                        photoViewer.k2 = m;
                        if (m != null) {
                            if (s67.K4(s67Var.k)) {
                                ImageReceiver imageReceiver = M.a;
                                imageReceiver.u0 = false;
                                imageReceiver.x0();
                                if (MediaController.z().H(s67Var)) {
                                    photoViewer.e3 = s67Var.b0;
                                }
                                photoViewer.V2 = photoViewer.S2 == null && !ad4.G(i2).T(s67Var.F0(), true) && (photoViewer.k2.s() || !ad4.G(i2).T(s67Var.F0(), false));
                                photoViewer.k2 = null;
                            } else if (s67Var.l2().size() > 1) {
                                photoViewer.k2 = null;
                            }
                        }
                    } else if (lf8Var != null) {
                        ln m2 = M.o ? M.a.m() : null;
                        photoViewer.k2 = m2;
                        if (m2 != null && lf8Var.a(i)) {
                            ImageReceiver imageReceiver2 = M.a;
                            imageReceiver2.u0 = false;
                            imageReceiver2.x0();
                            TLObject d = lf8Var.d(i);
                            TLRPC.Document document = d instanceof TLRPC.Document ? (TLRPC.Document) d : null;
                            photoViewer.V2 = photoViewer.S2 == null && document != null && !ad4.G(photoViewer.U).T(document, true) && (photoViewer.k2.s() || !ad4.G(photoViewer.U).T(document, false));
                            photoViewer.k2 = null;
                        }
                    }
                    photoViewer.d1(s67Var, fileLocation, ep5Var, ep5Var2, arrayList, arrayList2, list, i, M);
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
                    ln m3 = imageReceiver3.m();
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
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new v(this, c0, layoutParams2, f, M, f2, of8Var, list, num));
                } else {
                    if (list != null && photoViewer.d2 != 3 && ((of8Var2 = photoViewer.d) == null || !of8Var2.P())) {
                        photoViewer.W0();
                    }
                    photoViewer.f0.setAlpha(1.0f);
                    photoViewer.d1(s67Var, fileLocation, ep5Var, ep5Var2, arrayList, arrayList2, list, i, M);
                    photoViewer.F0();
                    photoViewer.I1();
                    zv1 zv1Var2 = photoViewer.k4;
                    if (zv1Var2 != null) {
                        zv1Var2.i6();
                        UndoView undoView = zv1Var2.N3;
                        if (undoView != null) {
                            undoView.d(1, false);
                        }
                        photoViewer.k4.getFragmentView().invalidate();
                    }
                    photoViewer.h0.getViewTreeObserver().addOnPreDrawListener(new x(photoViewer, of8Var, num));
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) photoViewer.E.getSystemService("accessibility");
                if (accessibilityManager.isTouchExplorationEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(16384);
                    obtain.getText().add(nd6.M0(2131754804, "AccDescrPhotoViewer"));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                }
                return true;
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return false;
    }

    public final void m2(boolean z, boolean z2) {
        int i;
        FrameLayout frameLayout = this.X7;
        Integer num = null;
        if (!z2) {
            frameLayout.animate().setListener(null).cancel();
            FrameLayout frameLayout2 = this.X7;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            this.Y7.setTranslationY(0.0f);
            this.X7.setAlpha(this.Q0.getAlpha());
        } else if (z) {
            if (frameLayout.getTag() == null) {
                if (this.X7.getVisibility() != 0) {
                    this.X7.setVisibility(0);
                    this.X7.setAlpha(this.Q0.getAlpha());
                    this.Y7.setTranslationY(hm.L(58.0f));
                }
                ObjectAnimator objectAnimator = this.G7;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.G7.cancel();
                }
                vd8 vd8Var = this.Y7;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vd8Var, View.TRANSLATION_Y, vd8Var.getTranslationY(), 0.0f);
                this.G7 = ofFloat;
                ofFloat.setDuration(220L);
                this.G7.setInterpolator(r53.f);
                this.G7.start();
            }
        } else if (frameLayout.getTag() != null) {
            ObjectAnimator objectAnimator2 = this.G7;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                this.G7.cancel();
            }
            vd8 vd8Var2 = this.Y7;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vd8Var2, View.TRANSLATION_Y, vd8Var2.getTranslationY(), hm.L(58.0f));
            this.G7 = ofFloat2;
            ofFloat2.addListener(new kg4(this.X7));
            this.G7.setDuration(220L);
            this.G7.setInterpolator(r53.f);
            this.G7.start();
        }
        FrameLayout frameLayout3 = this.X7;
        if (frameLayout3 != null && frameLayout3.getVisibility() != 8) {
            this.X7.setTranslationY(this.Q0.getTranslationY() - (this.V1.getAlpha() * b10.d(46.0f, this.V1.getEditTextHeight(), 0)));
        }
        FrameLayout frameLayout4 = this.X7;
        if (z) {
            num = 1;
        }
        frameLayout4.setTag(num);
    }

    public final void n() {
        TextureView textureView;
        if (this.b8 != -1 && (textureView = this.C2) != null) {
            this.b8 = -1L;
            this.A2.animate().alpha(1.0f).setInterpolator(r53.j).setDuration(85L).setListener(new v5(this, textureView.getBitmap(), (byte) 29)).start();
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
                jArr[0] = ((h1a) arrayList.get(i)).b.size;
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
            return ((ep5) arrayList4.get(i)).f;
        }
        ArrayList arrayList5 = this.X6;
        if (arrayList5.isEmpty() || i >= arrayList5.size()) {
            return null;
        }
        s67 s67Var = (s67) arrayList5.get(i);
        TLRPC.Message message = s67Var.k;
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                return messageAction.newUserPhoto.photo_big;
            }
            TLRPC.PhotoSize w = ad4.w(s67Var.p0, hm.Y0(false), false, null, false);
            if (w != null) {
                if (jArr != null) {
                    long j = w.size;
                    jArr[0] = j;
                    if (j == 0) {
                        jArr[0] = -1;
                    }
                }
                return w;
            } else if (jArr != null) {
                jArr[0] = -1;
            }
        } else {
            TLRPC.MessageMedia messageMedia = s67Var.a1;
            if (messageMedia != null) {
                TLRPC.Document document = messageMedia.document;
                if (document != null) {
                    TLRPC.PhotoSize w2 = ad4.w(document.thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j2 = w2.size;
                        jArr[0] = j2;
                        if (j2 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return w2;
                }
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize w3 = ad4.w(photo.sizes, hm.Y0(false), false, null, true);
                    if (w3 != null) {
                        if (jArr != null) {
                            long j3 = w3.size;
                            jArr[0] = j3;
                            if (j3 == 0) {
                                jArr[0] = -1;
                            }
                        }
                        return w3;
                    } else if (jArr != null) {
                        jArr[0] = -1;
                    }
                }
            } else if (((s67.n1(message) instanceof TLRPC.TL_messageMediaPhoto) && s67.n1(s67Var.k).photo != null) || ((s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(s67Var.k).webpage != null)) {
                TLRPC.PhotoSize w4 = ad4.w(s67Var.p0, hm.Y0(true), false, null, true);
                if (w4 != null) {
                    if (jArr != null) {
                        long j4 = w4.size;
                        jArr[0] = j4;
                        if (j4 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return w4;
                } else if (jArr != null) {
                    jArr[0] = -1;
                }
            } else if (s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                return ((TLRPC.TL_messageMediaInvoice) s67.n1(s67Var.k)).photo;
            } else {
                if (s67Var.F0() != null && s67.W2(s67Var.F0())) {
                    TLRPC.PhotoSize w5 = ad4.w(s67Var.F0().thumbs, 90, false, null, false);
                    if (jArr != null) {
                        long j5 = w5.size;
                        jArr[0] = j5;
                        if (j5 == 0) {
                            jArr[0] = -1;
                        }
                    }
                    return w5;
                }
            }
        }
        return null;
    }

    public final boolean n1(ArrayList arrayList, int i, long j, long j2, long j3, of8 of8Var) {
        return m1((s67) arrayList.get(i), null, null, null, arrayList, null, null, i, of8Var, null, j, j2, j3, true, null, null);
    }

    public final void n2() {
        mic micVar;
        if (this.s1 && (micVar = this.G2) != null && !micVar.c0() && !T0()) {
            if (!this.r || this.d2 == 1) {
                this.G2.A0(0.0f);
            }
            this.H2 = false;
            B2();
        }
    }

    public final void o() {
        float f;
        r6 r6Var = this.B0;
        if (r6Var != null) {
            if (this.g2) {
                f = -hm.L(4.0f);
            } else {
                f = 0.0f;
            }
            r6Var.setTranslationX(f);
        }
        r7 r7Var = this.F0;
        if (r7Var != null) {
            R1(r7Var, this.g2, false);
        }
        boolean z = this.f2;
        if (z && this.J == null) {
            jm0 c = this.Z.c(this.H, null, false);
            c.q(swd.i(this.w2));
            c.s(hm.L(20.0f));
            c.r(hm.L(7.0f));
            int L = hm.L(54.0f);
            int L2 = hm.L(54.0f);
            Matrix matrix = ul0.a;
            this.J = new tl0(L, L2, c);
        }
        ImageView imageView = this.H;
        if (z) {
            s1f.a(imageView);
            this.H.setBackground(this.J);
            return;
        }
        imageView.setStateListAnimator(null);
        this.H.setBackground(this.I);
    }

    public final void o1(List list, int i, int i2, boolean z, of8 of8Var, zv1 zv1Var) {
        boolean z2;
        jo joVar;
        int i3 = i2;
        this.i2 = z;
        kj3 kj3Var = this.T0;
        int i4 = 0;
        if (kj3Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kj3Var.getLayoutParams();
            if (i3 != 4 && i3 != 5) {
                if (i3 != 13 && i3 != 14 && i3 != 1 && i3 != 3 && i3 != 10 && i3 != 11) {
                    this.T0.setResourceId(2131232711);
                    layoutParams.bottomMargin = hm.L(1.0f);
                } else {
                    this.T0.setResourceId(2131231199);
                    this.T0.setPadding(0, hm.L(1.0f), 0, 0);
                    layoutParams.bottomMargin = hm.L(1.0f);
                }
            } else {
                this.T0.setResourceId(2131232711);
                layoutParams.bottomMargin = hm.L(1.0f);
            }
            this.T0.setLayoutParams(layoutParams);
        }
        if (i3 != 11 && this.o5 != null) {
            this.B7 = false;
            ImageView imageView = this.d1;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            cf8 cf8Var = this.x5;
            if (cf8Var != null) {
                cf8Var.m(false, false);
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
            this.d = of8Var;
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
            C();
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
            this.d = of8Var;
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
            nf8 nf8Var = this.N;
            if (nf8Var != null && (joVar = nf8Var.d) != null) {
                if (this.f2) {
                    i4 = 8;
                }
                joVar.setVisibility(i4);
            }
            m1(null, null, null, null, null, null, list, i, of8Var, zv1Var, 0L, 0L, 0L, true, null, null);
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
        TLRPC.PhotoSize w;
        TLRPC.PhotoSize w2;
        TLRPC.PhotoSize w3;
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    h1a h1aVar = (h1a) arrayList.get(i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(h1aVar.b.dc_id);
                    sb.append("_");
                    return ow6.p(sb, h1aVar.b.id, ".jpg");
                }
            } else {
                ArrayList arrayList2 = this.Z6;
                boolean isEmpty = arrayList2.isEmpty();
                ArrayList arrayList3 = this.X6;
                if (isEmpty && arrayList3.isEmpty()) {
                    if (!this.g7.isEmpty()) {
                        if (i < this.g7.size()) {
                            Object obj = this.g7.get(i);
                            if (obj instanceof pq6) {
                                pq6 pq6Var = (pq6) obj;
                                TLRPC.PhotoSize photoSize = pq6Var.L;
                                if (photoSize != null) {
                                    return ad4.r(null, photoSize);
                                }
                                TLRPC.Document document = pq6Var.J;
                                if (document != null) {
                                    return ad4.r(null, document);
                                }
                                return Utilities.a(pq6Var.C) + "." + dp5.x(pq6Var.C, "jpg");
                            } else if (obj instanceof TLRPC.BotInlineResult) {
                                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj;
                                TLRPC.Document document2 = botInlineResult.document;
                                if (document2 != null) {
                                    return ad4.r(null, document2);
                                }
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    return ad4.r(null, ad4.w(photo.sizes, hm.Y0(false), false, null, false));
                                }
                                if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(Utilities.a(botInlineResult.content.url));
                                    sb2.append(".");
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    sb2.append(dp5.x(webDocument2.url, ad4.H(webDocument2.mime_type)));
                                    return sb2.toString();
                                }
                            }
                        }
                    } else {
                        lf8 lf8Var = this.j7;
                        if (lf8Var != null) {
                            return lf8Var.c(i);
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    if (i < arrayList2.size()) {
                        ep5 ep5Var = (ep5) arrayList2.get(i);
                        ep5 ep5Var2 = (ep5) this.a7.get(i);
                        if (ep5Var != null) {
                            if (ep5Var2 != null && ep5Var2 != ep5Var) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(ep5Var2.f.volume_id);
                                sb3.append("_");
                                return mk9.l(sb3, ep5Var2.f.local_id, ".mp4");
                            }
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(ep5Var.f.volume_id);
                            sb4.append("_");
                            return mk9.l(sb4, ep5Var.f.local_id, ".jpg");
                        }
                    }
                } else if (i < arrayList3.size()) {
                    TLRPC.Message message = ((s67) arrayList3.get(i)).k;
                    Pattern pattern = ad4.J;
                    if (message != null) {
                        if (message instanceof TLRPC.TL_messageService) {
                            TLRPC.Photo photo2 = message.action.photo;
                            if (photo2 != null) {
                                ArrayList<TLRPC.PhotoSize> arrayList4 = photo2.sizes;
                                if (arrayList4.size() > 0 && (w3 = ad4.w(arrayList4, hm.Y0(false), false, null, false)) != null) {
                                    return ad4.r(null, w3);
                                }
                                return "";
                            }
                            return "";
                        } else if (s67.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                            return ad4.r(null, s67.n1(message).document);
                        } else {
                            if (s67.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                                ArrayList<TLRPC.PhotoSize> arrayList5 = s67.n1(message).photo.sizes;
                                if (arrayList5.size() > 0 && (w2 = ad4.w(arrayList5, hm.Y0(true), false, null, true)) != null) {
                                    return ad4.r(null, w2);
                                }
                                return "";
                            } else if (s67.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                                if (s67.n1(message).webpage.document != null) {
                                    return ad4.r(null, s67.n1(message).webpage.document);
                                }
                                if (s67.n1(message).webpage.photo != null) {
                                    ArrayList<TLRPC.PhotoSize> arrayList6 = s67.n1(message).webpage.photo.sizes;
                                    if (arrayList6.size() > 0 && (w = ad4.w(arrayList6, hm.Y0(false), false, null, false)) != null) {
                                        return ad4.r(null, w);
                                    }
                                    return "";
                                }
                                return "";
                            } else if ((s67.n1(message) instanceof TLRPC.TL_messageMediaInvoice) && (webDocument = ((TLRPC.TL_messageMediaInvoice) s67.n1(message)).webPhoto) != null) {
                                return Utilities.a(webDocument.url) + "." + dp5.x(webDocument.url, ad4.H(webDocument.mime_type));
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
        mic micVar = this.G2;
        if (micVar != null) {
            micVar.f0();
            return;
        }
        xe8 xe8Var = this.g0;
        if (xe8Var != null) {
            xe8Var.e();
        }
    }

    public final void p2(int i, boolean z) {
        if (this.S4 != null) {
            w1(false);
            ad4.G(this.U).f(this.S4.F0());
        } else if (this.h5 != null) {
            TLObject d = this.j7.d(this.O4);
            if (d instanceof TLRPC.Document) {
                w1(false);
                ad4.G(this.U).f((TLRPC.Document) d);
            }
        }
        pf5 pf5Var = this.m1;
        if (pf5Var != null) {
            pf5Var.setAnimateBackground(true);
        }
        this.Y2 = false;
        L1(z, true, false, this.O4 + i);
        if (a2(this.S4) || Z1(this.O4)) {
            this.Y2 = true;
            Y0(true);
            u(0, true);
        }
        s();
        try {
            gp.b(0);
            if (si2.C().G()) {
                si2.C().R(k0());
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void q(boolean z) {
        View view;
        float x;
        float y;
        float f;
        float f2;
        if (z) {
            yg8 yg8Var = this.w3;
            if (yg8Var != null) {
                yg8Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 9));
                this.w3.invalidate();
            }
        } else if (this.G3 == 2) {
            ImageView imageView = this.x3;
            if (imageView != null && !this.Y8) {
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
            ne8 ne8Var = this.z2;
            if (ne8Var != null) {
                int[] iArr = this.A3;
                ne8Var.getLocationInWindow(iArr);
                iArr[1] = (int) (iArr[1] - this.f0.getTranslationY());
                ImageView imageView2 = this.x3;
                Rect rect = this.t2;
                if (imageView2 != null) {
                    imageView2.setTranslationX(imageView2.getTranslationX() + rect.left);
                }
                if (view != null) {
                    view.setTranslationX((view.getTranslationX() + rect.left) - this.z2.getX());
                }
                jf8 jf8Var = this.F2;
                if (jf8Var != null) {
                    jf8Var.setTranslationX(view.getTranslationX());
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fc8(this, (byte) 5));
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
                jf8 jf8Var2 = this.F2;
                if (jf8Var2 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(jf8Var2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property3, x));
                    arrayList.add(ObjectAnimator.ofFloat(this.F2, property4, y));
                }
                u0(false);
                view.getWidth();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new ll(this, view, (byte) 18));
                arrayList.add(ofFloat2);
                animatorSet.playTogether(arrayList);
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                animatorSet.setInterpolator(decelerateInterpolator);
                animatorSet.setDuration(250L);
                SurfaceView surfaceView = this.D2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                animatorSet.addListener(new fe8(this, view, (byte) 1));
                animatorSet.start();
                bf8 bf8Var = new bf8();
                bf8Var.c = false;
                bf8Var.d = false;
                bf8Var.a = (short) 250;
                bf8Var.b = decelerateInterpolator;
                u2(true, true, bf8Var);
                this.G3 = (byte) 0;
            }
        }
    }

    public final ep5 q0(int i, long[] jArr) {
        if (i >= 0) {
            ArrayList arrayList = this.d7;
            if (!arrayList.isEmpty()) {
                if (i < arrayList.size()) {
                    if (jArr != null) {
                        jArr[0] = ((h1a) arrayList.get(i)).b.size;
                    }
                    h1a h1aVar = (h1a) arrayList.get(i);
                    if (h1aVar == null) {
                        return null;
                    }
                    ?? obj = new Object();
                    obj.h = h1aVar;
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
                        return (ep5) this.a7.get(i);
                    }
                } else {
                    ArrayList arrayList4 = this.X6;
                    if (!arrayList4.isEmpty() && i < arrayList4.size()) {
                        s67 s67Var = (s67) arrayList4.get(i);
                        TLRPC.Message message = s67Var.k;
                        if (message instanceof TLRPC.TL_messageService) {
                            if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                TLRPC.PhotoSize w = ad4.w(s67Var.p0, hm.Y0(false), false, null, false);
                                if (w != null) {
                                    if (jArr != null) {
                                        long j = w.size;
                                        jArr[0] = j;
                                        if (j == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return ep5.f(w, s67Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            }
                        } else {
                            TLRPC.MessageMedia messageMedia = s67Var.a1;
                            if (messageMedia != null) {
                                TLRPC.Document document = messageMedia.document;
                                if (document != null) {
                                    return ep5.b(document);
                                }
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize w2 = ad4.w(photo.sizes, hm.Y0(false), false, null, true);
                                    if (w2 != null) {
                                        if (jArr != null) {
                                            long j2 = w2.size;
                                            jArr[0] = j2;
                                            if (j2 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return ep5.f(w2, s67Var.a1.photo);
                                    } else if (jArr != null) {
                                        jArr[0] = -1;
                                        return null;
                                    }
                                }
                            } else if (((s67.n1(message) instanceof TLRPC.TL_messageMediaPhoto) && s67.n1(s67Var.k).photo != null) || ((s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(s67Var.k).webpage != null)) {
                                if (s67.t3(s67Var.k)) {
                                    return ep5.b(s67Var.F0());
                                }
                                TLRPC.PhotoSize w3 = ad4.w(s67Var.p0, hm.Y0(true), false, null, true);
                                if (w3 != null) {
                                    if (jArr != null) {
                                        long j3 = w3.size;
                                        jArr[0] = j3;
                                        if (j3 == 0) {
                                            jArr[0] = -1;
                                        }
                                    }
                                    return ep5.f(w3, s67Var.n0);
                                } else if (jArr != null) {
                                    jArr[0] = -1;
                                    return null;
                                }
                            } else if (s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                return ep5.p(r0d.c(((TLRPC.TL_messageMediaInvoice) s67.n1(s67Var.k)).webPhoto));
                            } else {
                                if (s67Var.F0() != null) {
                                    TLRPC.Document F0 = s67Var.F0();
                                    if (this.B5 == 5) {
                                        return ep5.b(F0);
                                    }
                                    if (s67.W2(s67Var.F0())) {
                                        TLRPC.PhotoSize w4 = ad4.w(F0.thumbs, 90, false, null, false);
                                        if (jArr != null) {
                                            long j4 = w4.size;
                                            jArr[0] = j4;
                                            if (j4 == 0) {
                                                jArr[0] = -1;
                                            }
                                        }
                                        return ep5.c(w4, F0);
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
        q49 y;
        hf8 hf8Var = this.W4;
        ArrayList arrayList = hf8Var.e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ohc ohcVar = (ohc) hf8Var.e.get(i);
                if (ohcVar.a == 0 && (ohcVar.b & 1) != 0) {
                    View view = ohcVar.I;
                    if ((view instanceof df0) && (y = ((df0) view).getImageReceiver().y()) != null) {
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
        re8 re8Var;
        int i2;
        re8 re8Var2;
        this.p6 = null;
        this.Q0.setVisibility(8);
        this.T0.setVisibility(8);
        this.o0.setVisibility(8);
        this.f1.setVisibility(8);
        this.g1.setVisibility(8);
        this.h1.setVisibility(8);
        ta8 ta8Var = this.D1;
        if (ta8Var != null) {
            ta8Var.setVisibility(4);
        }
        this.p1.setVisibility(8);
        this.p1.setAlpha(0.0f);
        this.p1.setTranslationY(-hm.L(10.0f));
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
        hf8 hf8Var = this.W4;
        if (n != null) {
            int q = this.B4.q();
            int o = this.B4.o();
            if (this.d2 == 1) {
                float L = hm.L(12.0f);
                this.c6 = L;
                f = 0.0f;
                if (this.M1 != null) {
                    this.c6 = (re8Var2.getAdditionalTop() / 2.0f) + L;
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
                int i5 = -hm.L(44.0f);
                if (!this.s) {
                    i = hm.m / 2;
                } else {
                    i = 0;
                }
                float f5 = i5 + i;
                this.c6 = f5;
                if (this.M1 != null) {
                    float additionalTop = (re8Var.getAdditionalTop() / 2.0f) + f5;
                    this.c6 = additionalTop;
                    this.c6 = additionalTop - (this.M1.getAdditionalBottom() / 2.0f);
                }
                dq6 dq6Var = hf8Var.c;
                if (dq6Var != null) {
                    int i6 = dq6Var.k;
                    if (i6 == 90 || i6 == 270) {
                        o = q;
                        q = o;
                    }
                    q = (int) (q * dq6Var.e);
                    i2 = (int) (o * dq6Var.f);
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
        re8 re8Var3 = this.M1;
        if (re8Var3 != null) {
            if (this.d2 == 11 && (hf8Var == null || hf8Var.c == null)) {
                z = true;
            } else {
                z = false;
            }
            re8Var3.setDrawShadow(z);
        }
        this.h0.setClipChildren(true);
        this.k0.setVisibility(4);
        this.o6 = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(hm.L(126.0f), f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-hm.L(12.0f), f);
        ofFloat.addUpdateListener(new fc8(this, (byte) 7));
        ofFloat2.addUpdateListener(new fc8(this, (byte) 8));
        this.o6.playTogether(ObjectAnimator.ofFloat(this, to.g, 0.0f, 1.0f), ofFloat, ofFloat2);
        this.M1.o0(true);
        this.o6.setDuration(200L);
        this.o6.addListener(new ge8(this, (byte) 3));
        this.o6.start();
    }

    public final void r() {
        pf8 pf8Var = this.c5;
        if (pf8Var != null) {
            pf8Var.a.v0(true, true);
        }
        of8 of8Var = this.d;
        pf8 pf8Var2 = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = null;
        if (of8Var != null) {
            s67 s67Var = this.S4;
            ep5 ep5Var = this.Y4;
            if (ep5Var != null) {
                tL_fileLocationToBeDeprecated = ep5Var.f;
            }
            pf8Var2 = of8Var.M(s67Var, tL_fileLocationToBeDeprecated, this.O4, false, false);
        }
        this.c5 = pf8Var2;
        if (pf8Var2 != null && !pf8Var2.s) {
            pf8Var2.a.v0(false, true);
        }
    }

    public final void r1() {
        mic micVar = this.G2;
        if (micVar != null) {
            micVar.g0();
            return;
        }
        xe8 xe8Var = this.g0;
        if (xe8Var != null) {
            xe8Var.f();
        }
    }

    public final void r2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.r2():void");
    }

    public final void s() {
        s67 s67Var;
        boolean z;
        int i;
        TextureView textureView;
        int i2;
        TextureView textureView2;
        s67 s67Var2;
        ArrayList arrayList = this.X6;
        boolean isEmpty = arrayList.isEmpty();
        ImageView[] imageViewArr = this.y3;
        if (!isEmpty && ((s67Var = this.S4) == null || !s67Var.q4())) {
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = this.O4;
                if (i3 == 1) {
                    i4++;
                } else if (i3 == 2) {
                    i4--;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    s67 s67Var3 = (s67) arrayList.get(i4);
                    if (!s67.K4(s67Var3.k) && !s67Var3.d5()) {
                        imageViewArr[i3].setVisibility(4);
                    } else {
                        if (s67Var3.d5() && (s67Var2 = this.S4) != null && s67Var2.e1() == s67Var3.e1()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i = s67Var3.k.media.webpage.embed_width;
                        } else if (i3 == 0 && (textureView = this.C2) != null) {
                            i = textureView.getMeasuredWidth();
                        } else {
                            i = 0;
                        }
                        if (z) {
                            i2 = s67Var3.k.media.webpage.embed_height;
                        } else if (i3 == 0 && (textureView2 = this.C2) != null) {
                            i2 = textureView2.getMeasuredHeight();
                        } else {
                            i2 = 0;
                        }
                        TLRPC.Document F0 = s67Var3.F0();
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
                        Point point = hm.q;
                        if (point.y > point.x && i > i2) {
                            if (imageViewArr[i3].getVisibility() != 0) {
                                imageViewArr[i3].setVisibility(0);
                            }
                            if (this.K) {
                                imageViewArr[i3].setAlpha(1.0f);
                            }
                            ((FrameLayout.LayoutParams) imageViewArr[i3].getLayoutParams()).topMargin = ((this.f0.getMeasuredHeight() + ((int) (i2 / (i / this.f0.getMeasuredWidth())))) / 2) - hm.L(48.0f);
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
                                f2 = (f - this.E6) + ((-point.x) - hm.L(15.0f));
                            } else {
                                float f3 = this.D6;
                                if (f < f3) {
                                    f2 = f - f3;
                                }
                            }
                        }
                        imageViewArr[i3].setTranslationX((f2 + point.x) - hm.L(48.0f));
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
        g27 e;
        float f;
        int i;
        g27 e2;
        g27 e3;
        boolean z;
        if (!V0()) {
            return;
        }
        this.U8 = true;
        mic micVar = this.G2;
        if (micVar != null) {
            if (!gp.w() && !this.r) {
                z = false;
            } else {
                z = true;
            }
            micVar.s0(z);
        }
        if (this.G2 != null && gp.w() && ((atomicInteger = gp.b) == null || atomicInteger.get() <= 0)) {
            nc9 e4 = gp.e();
            if (e4 == null) {
                a = -1;
            } else {
                a = e4.a();
            }
            if (a >= 0 && Math.abs(this.G2.S() - a) > 1000) {
                this.G2.o0(a);
            }
            nc9 e5 = gp.e();
            if (e5 == null) {
                m = false;
            } else if (!gp.a) {
                m = !e5.l();
            } else {
                m = e5.m();
            }
            mic micVar2 = this.G2;
            if (m) {
                micVar2.g0();
            } else {
                micVar2.f0();
            }
            if (this.F != null) {
                float g = gp.g();
                nc9 e6 = gp.e();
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
                    nc9 e7 = gp.e();
                    if (e7 != null && (e2 = e7.e()) != null) {
                        f2 = (float) e2.r;
                    }
                    int i2 = i + ((int) (f2 * f3));
                    if (i2 != audioManager.getStreamVolume(3)) {
                        audioManager.setStreamVolume(3, i2, 1);
                    }
                }
            }
            nc9 e8 = gp.e();
            float f4 = 1.0f;
            if (e8 != null && (e = e8.e()) != null) {
                f4 = (float) e.d;
            }
            w(true, false, f4);
        }
        li2 li2Var = this.x0;
        if (li2Var != null) {
            li2Var.a(gp.w());
        }
        this.U8 = false;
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
            if (obj instanceof eq6) {
                eq6 eq6Var = (eq6) obj;
                if (!eq6Var.v && !eq6Var.w && !eq6Var.u) {
                    return this.A7;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void t1(java.util.ArrayList r18, android.net.Uri r19, boolean r20, boolean r21, defpackage.nq6 r22, boolean r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.t1(java.util.ArrayList, android.net.Uri, boolean, boolean, nq6, boolean, long):void");
    }

    public final void t2(boolean z, boolean z2) {
        u2(z, z2, bf8.e);
    }

    public final void u(final int i, final boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        boolean z6;
        final File file;
        final va8 va8Var;
        final s67 s67Var;
        boolean z7;
        va8 va8Var2;
        File file2;
        File J;
        File J2;
        boolean z8;
        File file3;
        va8 va8Var3;
        boolean z9;
        ln lnVar;
        int i3 = this.O4;
        boolean z10 = true;
        if (i == 1) {
            i2 = i3 + 1;
        } else if (i == 2) {
            i2 = i3 - 1;
        } else {
            i2 = i3;
        }
        if (this.b5[i] != null) {
            if (i == 0 && i3 == 0 && (lnVar = this.k2) != null) {
                z2 = lnVar.s();
            } else {
                z2 = false;
            }
            File file4 = null;
            if (this.S4 != null) {
                if (i2 >= 0 && i2 < this.X6.size()) {
                    s67 s67Var2 = (s67) this.X6.get(i2);
                    z6 = a2(s67Var2);
                    if (this.B5 == 1 && !s67Var2.x()) {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                    if (!TextUtils.isEmpty(s67Var2.k.attachPath)) {
                        file3 = new File(s67Var2.k.attachPath);
                    } else {
                        file3 = null;
                    }
                    if ((s67.n1(s67Var2.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(s67Var2.k).webpage != null && s67.n1(s67Var2.k).webpage.document == null) {
                        va8Var3 = new va8(this, n0(i2, null), (byte) 2);
                    } else {
                        va8Var3 = new va8(this, s67Var2.k, (byte) 3);
                    }
                    if (s67.K4(s67Var2.k)) {
                        if ((rha.x0 && s67Var2.B() && !fh3.B(s67.B0(s67Var2.k))) || s67Var2.D2(true)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        file = null;
                        file4 = file3;
                        z4 = z9;
                        z3 = false;
                        va8Var = va8Var3;
                        s67Var = s67Var2;
                        z5 = true;
                    } else {
                        z3 = false;
                        file = null;
                        va8Var = va8Var3;
                        file4 = file3;
                        s67Var = s67Var2;
                        z4 = false;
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
                        if (!botInlineResult.type.equals("video") && !s67.J4(botInlineResult.document)) {
                            if (botInlineResult.document != null) {
                                file2 = new File(ad4.z(3), this.b5[i]);
                            } else if (botInlineResult.photo != null) {
                                file2 = new File(ad4.z(0), this.b5[i]);
                            } else {
                                z8 = false;
                                file2 = null;
                            }
                            z8 = false;
                        } else {
                            if (botInlineResult.document != null) {
                                ad4.G(this.U);
                                file2 = ad4.I(botInlineResult.document);
                            } else if (botInlineResult.content instanceof TLRPC.TL_webDocument) {
                                file2 = new File(ad4.z(4), Utilities.a(botInlineResult.content.url) + "." + dp5.x(botInlineResult.content.url, "mp4"));
                            } else {
                                file2 = null;
                            }
                            z8 = true;
                        }
                        z5 = z8;
                        z4 = false;
                        z6 = false;
                        file = new File(ad4.z(4), this.b5[i]);
                    } else {
                        this.X0[i].d(-1, z, true);
                        return;
                    }
                } else {
                    if (this.Y4 != null) {
                        if (i2 >= 0 && i2 < this.a7.size()) {
                            ep5 ep5Var = (ep5) this.a7.get(i2);
                            if (ep5Var != null) {
                                ad4.G(this.U);
                                J = ad4.J(ep5Var.f, o0(ep5Var), false, true);
                                ad4.G(this.U);
                                J2 = ad4.J(ep5Var.f, o0(ep5Var), true, true);
                            } else {
                                J2 = null;
                                J = null;
                            }
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.a5 != null) {
                        if (i2 >= 0 && i2 < this.d7.size()) {
                            h1a h1aVar = (h1a) this.d7.get(i2);
                            ad4.G(this.U);
                            J = ad4.J(h1aVar, null, true, true);
                            ad4.G(this.U);
                            J2 = ad4.J(h1aVar, null, false, true);
                        } else {
                            this.X0[i].d(-1, z, true);
                            return;
                        }
                    } else if (this.d5 != null) {
                        file2 = new File(ad4.z(3), this.b5[i]);
                        file = new File(ad4.z(4), this.b5[i]);
                        z4 = false;
                        z5 = false;
                        z6 = false;
                    } else {
                        lf8 lf8Var = this.j7;
                        if (lf8Var != null) {
                            File b = lf8Var.b(i2);
                            if (!this.j7.a(i2) && !this.j7.e(i2)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7 && rha.x0 && (this.j7.d(i2) instanceof TLRPC.Document)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z6 = Z1(i2);
                            z5 = z7;
                            file = null;
                            va8Var2 = null;
                            file4 = b;
                            z3 = false;
                            va8Var = va8Var2;
                            s67Var = va8Var2;
                        } else {
                            z3 = false;
                            z4 = false;
                            z5 = false;
                            z6 = false;
                            file = null;
                            va8Var = null;
                            s67Var = null;
                        }
                    }
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    s67Var = null;
                    file4 = J;
                    va8Var = null;
                    file = J2;
                    z3 = false;
                }
                va8Var2 = null;
                file4 = file2;
                z3 = z6;
                va8Var = va8Var2;
                s67Var = va8Var2;
            }
            if ((i == 0 && this.k5) || !z6) {
                z10 = z3;
            }
            final boolean z11 = z2;
            final File file5 = file4;
            final boolean z12 = z10;
            Utilities.e.c(new Runnable() {
                @Override
                public final void run() {
                    s67 s67Var3;
                    zv1 zv1Var;
                    TLRPC.Document F0;
                    Drawable[] drawableArr = PhotoViewer.e9;
                    boolean z13 = z11;
                    final File file6 = file5;
                    if (!z13 && file6 != null) {
                        z13 = file6.exists();
                    }
                    File file7 = file;
                    va8 va8Var4 = va8Var;
                    File file8 = null;
                    if (file7 == null && va8Var4 != null) {
                        file7 = va8Var4.d();
                    } else if (va8Var4 != null) {
                        file8 = va8Var4.d();
                    }
                    final File file9 = file7;
                    if (!z13 && file9 != null) {
                        z13 = file9.exists();
                    }
                    if (!z13 && file8 != null) {
                        z13 = file8.exists();
                    }
                    final boolean z14 = z13;
                    final PhotoViewer photoViewer = PhotoViewer.this;
                    final int i4 = i;
                    final boolean z15 = z4;
                    if (!z14 && i4 != 0 && (s67Var3 = s67Var) != null && z15 && sr3.q(photoViewer.U).b(s67Var3.k) != 0 && (((zv1Var = photoViewer.k4) == null || zv1Var.h == null) && !s67.Q5(s67Var3.k) && (F0 = s67Var3.F0()) != null)) {
                        ad4.G(photoViewer.U).X(F0, s67Var3, 0, 10);
                    }
                    final boolean z16 = z5;
                    final boolean z17 = z12;
                    final boolean z18 = z;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            boolean z19;
                            Drawable[] drawableArr2 = PhotoViewer.e9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            String[] strArr = photoViewer2.b5;
                            ud8[] ud8VarArr = photoViewer2.X0;
                            int i5 = i4;
                            File file10 = file6;
                            boolean z20 = z16;
                            boolean z21 = z18;
                            boolean z22 = true;
                            if ((file10 == null && file9 == null) || (!(z19 = z14) && !z15)) {
                                if (z20) {
                                    if (!ad4.G(photoViewer2.U).S(strArr[i5])) {
                                        ud8VarArr[i5].d(2, false, true);
                                    } else {
                                        ud8VarArr[i5].d(1, false, true);
                                    }
                                } else {
                                    ud8VarArr[i5].d(0, z21, true);
                                }
                                Float s = dp5.z().s(strArr[i5]);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                ud8VarArr[i5].f(false, s.floatValue());
                            } else {
                                if (i5 != 0 || !photoViewer2.P3) {
                                    if (z20 && (!z17 || (i5 == 0 && photoViewer2.X2))) {
                                        ud8VarArr[i5].d(3, z21, true);
                                    } else {
                                        ud8VarArr[i5].d(-1, z21, true);
                                    }
                                }
                                if (i5 == 0 && !photoViewer2.p0.y()) {
                                    if (!z19) {
                                        boolean S = ad4.G(photoViewer2.U).S(strArr[i5]);
                                        r7 r7Var = photoViewer2.p0;
                                        if (!S) {
                                            r7Var.u(8);
                                        } else {
                                            r7Var.S(8);
                                        }
                                    } else {
                                        photoViewer2.p0.u(8);
                                    }
                                }
                            }
                            if (i5 == 0) {
                                if (photoViewer2.s4 || (photoViewer2.g7.isEmpty() && (strArr[0] == null || ud8VarArr[0].h == 0))) {
                                    z22 = false;
                                }
                                photoViewer2.H6 = z22;
                            }
                        }
                    });
                }
            });
            return;
        }
        if (!this.g7.isEmpty() && i2 >= 0 && i2 < this.g7.size()) {
            Object obj = this.g7.get(i2);
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                if (lq6Var.b && (!lq6Var.d() || (!lq6Var.i() && this.d2 != 11))) {
                    this.X0[i].d(3, z, true);
                    return;
                }
            }
        }
        this.X0[i].d(-1, z, true);
    }

    public final p89 u0(boolean z) {
        xg8 xg8Var;
        an4 an4Var;
        RectF rectF = new RectF();
        if (!z && (xg8Var = this.V8) != null && (an4Var = xg8Var.e) != null) {
            an4Var.g(rectF);
        } else {
            qd8 qd8Var = this.d9;
            an4.k(rectF, qd8Var.T(), qd8Var.o0());
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final void u1() {
        h6b h6bVar = this.o5;
        if (h6bVar != null && this.d2 == 11) {
            if (this.B7) {
                h6bVar.c();
            } else {
                h6bVar.m(this.B4.n(), this.B4.V, i0(this.t4), g0(), new nc8(this, (byte) 0));
            }
        }
    }

    public final void u2(boolean r17, boolean r18, defpackage.bf8 r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.u2(boolean, boolean, bf8):void");
    }

    public final void v(int i) {
        jic jicVar;
        mic micVar = this.G2;
        if (micVar != null && micVar.d != null && i != micVar.e0) {
            micVar.e0 = i;
            ArrayList arrayList = micVar.O;
            if (arrayList != null && i >= 0 && i < arrayList.size()) {
                jicVar = (jic) micVar.O.get(i);
            } else {
                jicVar = null;
            }
            micVar.v0(false, jicVar);
        }
        if (i == -1) {
            mic.n0(null, this.S4);
        } else {
            mic micVar2 = this.G2;
            if (micVar2 != null) {
                mic.n0(micVar2.Z(i), this.S4);
            }
        }
        N2();
        this.q0.U(null, null);
        try {
            gp.b(0);
            if (si2.C().G()) {
                si2.C().R(k0());
            }
            mic micVar3 = this.G2;
            if (micVar3 != null) {
                gp.z(micVar3.c0());
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final RenderNode v0(ColorMatrix colorMatrix) {
        RenderNode renderNode;
        long j;
        if (this.Q8 == null) {
            renderNode = null;
        } else {
            renderNode = this.R8;
            if (renderNode == null) {
                vl1.p();
                renderNode = new RenderNode("pv_s_blur_false");
                float a = as3.a(hm.L(40.0f), 6.0f);
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(a, a, Shader.TileMode.CLAMP));
                this.R8 = renderNode;
            }
            int ceil = (int) Math.ceil(this.Q8.getWidth() / 6.0f);
            int ceil2 = (int) Math.ceil(this.Q8.getHeight() / 6.0f);
            if ((!renderNode.hasDisplayList()) | renderNode.setPosition(0, 0, ceil, ceil2)) {
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.save();
                beginRecording.scale(ceil / this.Q8.getWidth(), ceil2 / this.Q8.getHeight());
                beginRecording.drawRenderNode(this.Q8);
                beginRecording.restore();
                renderNode.endRecording();
            }
        }
        if (renderNode == null) {
            return null;
        }
        rhb rhbVar = this.S8;
        rhbVar.a = 0L;
        rhbVar.b = false;
        for (float f : colorMatrix.getArray()) {
            rhbVar.c(f);
        }
        rhbVar.a(0L);
        if (rhbVar.b) {
            j = -1;
        } else {
            j = rhbVar.a;
        }
        RenderNode renderNode2 = (RenderNode) this.T8.f(j);
        if (renderNode2 == null) {
            vl1.p();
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
        if (this.D8 != null) {
            Utilities.e.a(this.D8);
            this.D8 = null;
        }
        vd8 vd8Var = this.Y7;
        vd8Var.a();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        vd8Var.E = mediaMetadataRetriever;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        boolean z3 = true;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vd8Var.x = z2;
        vd8Var.d = f;
        vd8Var.e = f2;
        float f3 = vd8Var.s;
        if (f3 < f) {
            vd8Var.s = f;
        } else if (f3 > f2) {
            vd8Var.s = f2;
        }
        try {
            if (i2 > 0) {
                File file = new File(str);
                ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
                vd8Var.y = open;
                vd8Var.E.setDataSource(open.getFileDescriptor(), j, file.length() - j);
            } else {
                mediaMetadataRetriever.setDataSource(str);
            }
            String extractMetadata = vd8Var.E.extractMetadata(9);
            if (extractMetadata != null) {
                vd8Var.a = Long.parseLong(extractMetadata);
            }
            String extractMetadata2 = vd8Var.E.extractMetadata(18);
            if (extractMetadata2 != null) {
                vd8Var.b = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = vd8Var.E.extractMetadata(19);
            if (extractMetadata3 != null) {
                vd8Var.c = Integer.parseInt(extractMetadata3);
            }
            String extractMetadata4 = vd8Var.E.extractMetadata(24);
            if (extractMetadata4 != null && ((parseInt = Integer.parseInt(extractMetadata4)) == 90 || parseInt == 270)) {
                int i3 = vd8Var.b;
                vd8Var.b = vd8Var.c;
                vd8Var.c = i3;
            }
            if (vd8Var.x) {
                vd8Var.f = (float) ((j2 / 1000.0d) / vd8Var.a);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        vd8Var.invalidate();
        this.E8 = null;
        if (!z && this.d2 != 1) {
            z3 = false;
        }
        this.r = z3;
        this.f8 = -1;
        this.h8 = 0;
        this.p8 = 25;
        this.A8 = new File(str).length();
        aq3 aq3Var = Utilities.e;
        ze8 ze8Var = new ze8(this, str, j, i);
        this.D8 = ze8Var;
        aq3Var.c(ze8Var);
    }

    public final void v2() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.v2():void");
    }

    public final void w(boolean z, boolean z2, float f) {
        if (f != this.u1) {
            this.u1 = f;
            if (this.S4 != null) {
                SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("playback_speed", 0);
                if (Math.abs(this.u1 - 1.0f) < 0.001f) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("speed" + s67.B0(this.S4.k) + "_" + this.S4.e1()).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putFloat("speed" + s67.B0(this.S4.k) + "_" + this.S4.e1(), this.u1).commit();
                }
            }
            mic micVar = this.G2;
            if (micVar != null) {
                micVar.u0(this.u1);
            }
            xe8 xe8Var = this.g0;
            if (xe8Var != null) {
                xe8Var.setPlaybackSpeed(this.u1);
            }
        }
        S1(true, z);
        if (z2) {
            this.q0.U(null, null);
        }
    }

    public final int w0() {
        return this.t2.right;
    }

    public final void w1(boolean z) {
        this.m7 = null;
        hm.r(this.o7);
        nic nicVar = this.l7;
        if (nicVar != null) {
            nicVar.a(this.U, null);
        }
        D0();
        int i = 0;
        this.E2 = false;
        xg8 xg8Var = this.V8;
        if (xg8Var != null && xg8Var.c == 0) {
            this.V8 = null;
            xg8Var.h();
        }
        mic micVar = this.G2;
        HashMap hashMap = g9;
        xd8 xd8Var = this.y2;
        if (micVar != null) {
            m();
            hm.r(this.x2);
            hm.r(xd8Var);
            if (this.c3 != null) {
                float S = ((float) this.G2.S()) / ((float) this.G2.U());
                String str = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str, new rf8(S));
                s67 s67Var = this.S4;
                if (s67Var != null) {
                    s67Var.l3 = Float.valueOf(S);
                }
            }
            this.G2.l0();
            this.G2 = null;
        } else {
            this.X2 = false;
        }
        if (this.g0 != null) {
            hm.r(xd8Var);
            if (this.c3 != null) {
                float m0 = ((float) m0()) / ((float) z0());
                String str2 = this.c3;
                SystemClock.elapsedRealtime();
                hashMap.put(str2, new rf8(m0));
                s67 s67Var2 = this.S4;
                if (s67Var2 != null) {
                    s67Var2.l3 = Float.valueOf(m0);
                }
            }
        }
        hw3 hw3Var = this.W3;
        if (hw3Var != null) {
            hw3Var.disable();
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
                fd4.g(e, true);
            }
        }
        ne8 ne8Var = this.z2;
        if (ne8Var != null) {
            try {
                this.f0.removeView(ne8Var);
            } catch (Throwable unused) {
            }
            this.z2 = null;
        }
        k();
        this.A2 = null;
        TextureView textureView = this.C2;
        if (textureView != null) {
            if (textureView instanceof mhc) {
                mhc mhcVar = (mhc) textureView;
                vg4 vg4Var = mhcVar.b;
                if (vg4Var != null) {
                    vg4Var.postRunnable(new tg4(vg4Var, (byte) 0));
                }
                mhcVar.a = null;
            }
            this.C2 = null;
        }
        this.c0.e();
        if (this.D2 != null) {
            this.D2 = null;
        }
        if (this.P3) {
            this.P3 = false;
            hm.r(this.h4);
        }
        if (!z && !this.H8 && !this.I8) {
            Y1(false, true);
        }
        ud8 ud8Var = this.X0[0];
        while (true) {
            float[] fArr = ud8Var.n;
            if (i < fArr.length) {
                ud8Var.m[i] = 1.0f;
                fArr[i] = 1.0f;
                i++;
            } else {
                ud8Var.a();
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
        float N = hm.N(24.0f);
        jp0 jp0Var = this.Q0;
        Property property = View.ALPHA;
        float f10 = 1.0f;
        float f11 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(jp0Var, property, f));
        jp0 jp0Var2 = this.Q0;
        Property property2 = View.TRANSLATION_Y;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = N;
        }
        arrayList.add(ObjectAnimator.ofFloat(jp0Var2, property2, f2));
        h6b h6bVar = this.o5;
        if (h6bVar != null) {
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(h6bVar, property, f8));
        }
        if (this.o5 != null) {
            ae8 ae8Var = this.r5;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ae8Var, property, f7));
        }
        kj3 kj3Var = this.T0;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        arrayList.add(ObjectAnimator.ofFloat(kj3Var, property, f3));
        kj3 kj3Var2 = this.T0;
        if (z) {
            f4 = 0.0f;
        } else {
            f4 = N;
        }
        arrayList.add(ObjectAnimator.ofFloat(kj3Var2, property2, f4));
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
                f6 = -N;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f6));
            CounterView counterView = this.P0;
            if (!z) {
                f10 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f10));
            CounterView counterView2 = this.P0;
            if (!z) {
                f11 = -N;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView2, property2, f11));
        }
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(200L);
        animatorSet.start();
        if (!z && K0()) {
            x(true);
            lc1 lc1Var = this.V1.f;
            if (lc1Var.e) {
                lc1Var.k(true);
            }
            lc1 lc1Var2 = this.W1.f;
            if (lc1Var2.e) {
                lc1Var2.k(true);
            }
            this.V1.f.d();
            this.W1.f.d();
        }
    }

    public final void x(boolean z) {
        int i = this.O4;
        if (i >= 0 && i < this.g7.size() && K0()) {
            if (z) {
                c();
            }
            d0().p();
        }
    }

    public final void x1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.E8 != null) {
            MediaController.z().d(this.E8);
        }
        if (this.I8 && !this.F8) {
            z = true;
        } else {
            z = false;
        }
        this.I8 = false;
        this.G8 = false;
        this.W7.setVisibility(4);
        if (i == 1) {
            if (this.l8 == this.j8 && this.k8 == this.i8) {
                this.F8 = false;
                ud8 ud8Var = this.X0[0];
                if (ud8Var.h != 0 && ud8Var.k != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ud8Var.f(z3, 0.0f);
                this.X0[0].d(3, false, true);
                if (!z) {
                    t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                    this.G2.o0(this.Y7.getLeftProgress() * this.o8);
                } else {
                    this.G8 = true;
                }
            } else {
                w1(false);
                if (this.E8 == null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.message = "";
                    tL_message.media = new TLRPC.TL_messageMediaEmpty();
                    tL_message.action = new TLRPC.TL_messageActionEmpty();
                    tL_message.dialog_id = this.D5;
                    s67 s67Var = new s67(aec.t0, tL_message, false, false);
                    this.E8 = s67Var;
                    s67Var.k.attachPath = new File(ad4.z(4), "video_preview.mp4").getAbsolutePath();
                    this.E8.r0 = new qhc();
                    qhc qhcVar = this.E8.r0;
                    qhcVar.g = this.h8;
                    qhcVar.h = this.i8;
                    this.E8.r0.i = this.j8;
                    qhc qhcVar2 = this.E8.r0;
                    qhcVar2.n = this.p8;
                    Uri uri = this.V4;
                    if (uri == null) {
                        qhcVar2.o = uri.getPath();
                    } else {
                        qhcVar2.o = uri.getPath();
                    }
                }
                qhc qhcVar3 = this.E8.r0;
                long j = this.s8;
                qhcVar3.a = j;
                long j2 = this.t8;
                qhcVar3.b = j2;
                if (j == -1) {
                    j = 0;
                }
                if (j2 == -1) {
                    j2 = this.o8 * 1000.0f;
                }
                if (j2 - j > 5000000) {
                    qhcVar3.b = j + 5000000;
                }
                qhcVar3.m = this.m8;
                this.E8.r0.k = this.k8;
                this.E8.r0.l = this.l8;
                qhc qhcVar4 = this.E8.r0;
                qhcVar4.X = true;
                qhcVar4.v = this.o8 * 1000.0f;
                if (!MediaController.z().j0(this.E8, true, true, true)) {
                    this.F8 = true;
                }
                this.I8 = true;
                ud8 ud8Var2 = this.X0[0];
                if (ud8Var2.h != 0 && ud8Var2.k != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ud8Var2.f(z2, 0.0f);
                this.X0[0].d(0, false, true);
            }
        } else {
            this.F8 = false;
            this.X0[0].d(3, false, true);
            if (i == 2) {
                t1(this.U4, this.V4, false, false, this.W4.d, false, 0L);
                this.G2.o0(this.Y7.getLeftProgress() * this.o8);
            }
        }
        this.f0.invalidate();
    }

    public final void x2(boolean z, boolean z2) {
        float f;
        hc8 hc8Var = this.y;
        hm.r(hc8Var);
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
                hm.d3(hc8Var, 500L);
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
        ej1 ej1Var = this.Y0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ej1Var.setAlpha(f);
        ej1 ej1Var2 = this.Y0;
        if (!z) {
            i = 4;
        }
        ej1Var2.setVisibility(i);
    }

    public final void y() {
        re8 re8Var = this.M1;
        Activity activity = this.E;
        hc8 hc8Var = new hc8(this, (byte) 1);
        if (re8Var.B1) {
            re8Var.y0(false);
        } else if (re8Var.a2) {
            re8Var.i0(true);
        } else if (re8Var.J0 && re8Var.I0 != null) {
            re8Var.t0(null, true);
        } else if (re8Var.v0.a()) {
            if (activity == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, re8Var.G1, activity);
            String M0 = nd6.M0(2131746973, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.U = M0;
            ieVar.S = nd6.M0(2131751338, null);
            alertDialog$Builder.j(nd6.M0(2131747275, null), new ux4(hc8Var, (byte) 20));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            b2(alertDialog$Builder);
        } else {
            hc8Var.run();
        }
    }

    public final int y0(int i) {
        wqb wqbVar = this.w2;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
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
        ej1 ej1Var = this.Y0;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(ej1Var, property, f));
        this.x.setDuration(200L);
        this.x.addListener(new oe8(this, z, (byte) 1));
        this.x.start();
    }

    public final void z(boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PhotoViewer.z(boolean, boolean):void");
    }

    public final long z0() {
        xe8 xe8Var = this.g0;
        if (xe8Var != null && xe8Var.y) {
            return xe8Var.getVideoDuration();
        }
        mic micVar = this.G2;
        if (micVar == null) {
            return 0L;
        }
        return micVar.U();
    }

    public final float z1(boolean z) {
        int i;
        if (this.d2 == 11) {
            int i0 = i0(this.t4);
            if (i0 == 0) {
                i0 = hm.q.x;
            }
            float A = b10.A(20.0f, i0, 1) / i0;
            if (z) {
                int q = this.B4.q();
                int o = this.B4.o();
                if ((q <= 1 || o <= 1) && (i = this.O4) >= 0 && i < this.g7.size()) {
                    Object obj = this.g7.get(this.O4);
                    if (obj instanceof lq6) {
                        lq6 lq6Var = (lq6) obj;
                        if ((lq6Var.J / 90) % 2 != 0) {
                            q = lq6Var.G;
                            o = lq6Var.F;
                        } else {
                            q = lq6Var.F;
                            o = lq6Var.G;
                        }
                    }
                }
                if (q > 1 && o > 1 && q > o) {
                    return (q / o) * A;
                }
            }
            return A;
        }
        return 1.0f;
    }

    public final void z2(boolean z) {
        float f;
        float f2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float N = hm.N(24.0f);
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
                f2 = -N;
            }
            arrayList.add(ObjectAnimator.ofFloat(checkBox2, property2, f2));
            CounterView counterView = this.P0;
            if (!z) {
                f3 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(counterView, property, f3));
            CounterView counterView2 = this.P0;
            if (!z) {
                f4 = -N;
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
    public final void X(float f, int i) {
    }
}
