package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class s extends cy5 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final mk4 B2;
    public float C0;
    public float C1;
    public float C2;
    public float D0;
    public final RectF D1;
    public ValueAnimator D2;
    public int E0;
    public final RectF E1;
    public GradientDrawable E2;
    public int F0;
    public final Matrix F1;
    public qx5 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final sx5 H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final rx5 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final tx5 J;
    public int J0;
    public int J1;
    public float J2;
    public final oje K;
    public long K0;
    private final Path K1;
    public float K2;
    public final gp4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final gp4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final kx5 N0;
    public float N1;
    public ValueAnimator N2;
    public final int[] O;
    public boolean O0;
    public boolean O1;
    public final View O2;
    public final Matrix P;
    public boolean P0;
    public long P1;
    public in0 P2;
    public final float[] Q;
    public boolean Q0;
    public long Q1;
    public ValueAnimator Q2;
    public final Paint R;
    public boolean R0;
    public final pbf R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final mbf T;
    public boolean T0;
    public int T1;
    public final mbf U;
    public boolean U0;
    public final float[] U1;
    public ox9 V;
    public final Rect V0;
    public final float[] V1;
    public mx9 W;
    public int W0;
    public boolean W1;
    public final u51 X0;
    public boolean X1;
    public final ibf Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public nx9 a0;
    public boolean a1;
    public long a2;
    public hx9 b0;
    public byte b1;
    public final ox5 b2;
    public gfe c0;
    public float c1;
    public final vbf c2;
    public daf d0;
    public float d1;
    public float d2;
    public vx5 e0;
    public float e1;
    public ValueAnimator e2;
    public final yx5 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final lbf g2;
    public final wie h;
    public AnimatorSet h0;
    public float h1;
    public final RectF h2;
    public ValueAnimator i0;
    public float i1;
    public final RectF i2;
    public ValueAnimator j0;
    public boolean j1;
    public boolean j2;
    public boolean k0;
    public boolean k1;
    public boolean k2;
    public boolean l0;
    public float l1;
    public boolean l2;
    public boolean m0;
    public float m1;
    public boolean m2;
    public final int n;
    public boolean n0;
    public float n1;
    public float n2;
    public boolean o0;
    public float o1;
    public Bitmap o2;
    public int p0;
    public long p1;
    public long p2;
    public int q0;
    public VelocityTracker q1;
    public float q2;
    public final int r;
    public boolean r0;
    public boolean r1;
    public wx5 r2;
    public final boolean s;
    public boolean s0;
    public final ox5 s1;
    public float s2;
    public boolean t0;
    public long t1;
    public int t2;
    public boolean u0;
    public float u1;
    public ValueAnimator u2;
    public boolean v0;
    public Bitmap v1;
    public ValueAnimator v2;
    public final View w;
    public long w0;
    public long w1;
    public boolean w2;
    public final ux5 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final rw9 y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, yx5 yx5Var, wie wieVar, boolean z) {
        super(context);
        boolean z2;
        this.n = b6f.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        this.N0 = new kx5(this, (byte) 1);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new ox5(this, (byte) 1);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        this.b2 = new ox5(this, (byte) 0);
        this.d2 = 1.0f;
        this.f2 = new int[2];
        this.h2 = new RectF();
        this.i2 = new RectF();
        this.n2 = Float.NaN;
        this.q2 = Float.NaN;
        this.w2 = true;
        this.y2 = 1.0f;
        this.z2 = new int[2];
        this.A2 = 1.0f;
        this.B2 = new mk4(this);
        this.H2 = gj7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = yx5Var;
        this.h = wieVar;
        this.r = yx5Var.getClassGuid();
        this.s = yx5Var.C();
        this.w = yx5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, nqh.e(-1, -1, 119));
        ux5 ux5Var = new ux5(this, context);
        this.x = ux5Var;
        rw9 rw9Var = new rw9(context);
        this.y = rw9Var;
        sx5 sx5Var = new sx5((byte) 0, context, this);
        this.H = sx5Var;
        rx5 rx5Var = new rx5((byte) 0, context, this);
        rx5Var.setOpaque(false);
        rx5Var.setClickable(true);
        rx5Var.setCameraDistance(nm.M(8000.0f));
        this.I = rx5Var;
        sx5Var.addView(rx5Var, nqh.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        tx5 tx5Var = new tx5(this, context, paint, (byte) 0);
        this.J = tx5Var;
        tx5Var.setOutlineProvider(new cn0(this, (byte) 6));
        tx5Var.setClipToOutline(true);
        sx5Var.addView(tx5Var, nqh.e(-1, -1, 119));
        vbf vbfVar = new vbf(context);
        this.c2 = vbfVar;
        vbfVar.setListener(new lx5(this));
        sx5Var.addView(vbfVar, nqh.e(-1, -1, 119));
        rw9Var.addView(sx5Var, nqh.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        rw9Var.setArcInset(nm.M(32.0f));
        if (wieVar != null && wieVar.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        rw9Var.setDayTheme(z2);
        ux5Var.addView(rw9Var, nqh.e(-1, -1, 119));
        int i = nm.v;
        addView(ux5Var, new FrameLayout.LayoutParams(i, i, 49));
        lbf lbfVar = new lbf(context);
        this.g2 = lbfVar;
        lbfVar.a = new ix3(this, yx5Var, (byte) 12);
        addView(lbfVar, nqh.e(-1, -1, 119));
        oje ojeVar = new oje((byte) 9, context, this);
        this.K = ojeVar;
        ojeVar.setOrientation(0);
        ojeVar.setClipChildren(false);
        ojeVar.setClipToPadding(false);
        addView(ojeVar, nqh.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ki6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar = sVar.Y0;
                            if (ibfVar != null) {
                                ibfVar.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                return;
                            }
                            ew9 ew9Var = sVar.V.l.v;
                            if (ew9Var != null) {
                                ew9Var.O0 = true;
                                ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            ox9 ox9Var = sVar.V;
                            ox9Var.getClass();
                            ox9.E();
                            if (!ox9Var.r()) {
                                if (ox9Var.u != ix9Var2) {
                                    ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                    ox9Var.u = ix9Var2;
                                    int i6 = ox9Var.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = ox9Var.z;
                                        ox9Var.h();
                                        if (z6 && ox9Var.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ox9Var.A = z3;
                                        ov9 ov9Var = ox9Var.l;
                                        ov9Var.E = ix9Var2;
                                        Handler handler = ov9Var.n;
                                        if (ov9Var.V && handler != null) {
                                            handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                            z4 = true;
                                        }
                                        ox9Var.D = z4;
                                    }
                                    ox9Var.u();
                                    ox9Var.v();
                                }
                                mbf mbfVar2 = sVar.T;
                                mbfVar2.o = mbfVar2.n;
                                mbfVar2.p += 180.0f;
                                mbfVar2.q = SystemClock.uptimeMillis();
                                mbfVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        sVar.Y();
                        return;
                }
            }
        });
        ?? imageView2 = new ImageView(context);
        this.M = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar = sVar.Y0;
                            if (ibfVar != null) {
                                ibfVar.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                return;
                            }
                            ew9 ew9Var = sVar.V.l.v;
                            if (ew9Var != null) {
                                ew9Var.O0 = true;
                                ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            ox9 ox9Var = sVar.V;
                            ox9Var.getClass();
                            ox9.E();
                            if (!ox9Var.r()) {
                                if (ox9Var.u != ix9Var2) {
                                    ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                    ox9Var.u = ix9Var2;
                                    int i6 = ox9Var.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = ox9Var.z;
                                        ox9Var.h();
                                        if (z6 && ox9Var.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ox9Var.A = z3;
                                        ov9 ov9Var = ox9Var.l;
                                        ov9Var.E = ix9Var2;
                                        Handler handler = ov9Var.n;
                                        if (ov9Var.V && handler != null) {
                                            handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                            z4 = true;
                                        }
                                        ox9Var.D = z4;
                                    }
                                    ox9Var.u();
                                    ox9Var.v();
                                }
                                mbf mbfVar2 = sVar.T;
                                mbfVar2.o = mbfVar2.n;
                                mbfVar2.p += 180.0f;
                                mbfVar2.q = SystemClock.uptimeMillis();
                                mbfVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        sVar.Y();
                        return;
                }
            }
        });
        imageView2.setOnLongClickListener(new ku(this, (byte) 5));
        imageView2.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jx5.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        ojeVar.addView((View) imageView2, nqh.o(50, 50));
        ojeVar.addView((View) imageView, nqh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        cxh.b(imageView2, 0.08f, 1.4f);
        cxh.b(imageView, 0.08f, 1.4f);
        ibf ibfVar = new ibf();
        this.Y0 = ibfVar;
        ibfVar.s = nm.M(22.0f);
        if (wieVar != null && wieVar.a()) {
            ibfVar.i = -3092272;
            ibfVar.j = -13853712;
            ibfVar.invalidateSelf();
        }
        u51 u51Var = new u51(context, (byte) 3);
        this.X0 = u51Var;
        u51Var.setScaleType(scaleType);
        u51Var.setImageDrawable(ibfVar);
        u51Var.setContentDescription("Dual camera");
        L(false, false);
        u51Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar2 = sVar.Y0;
                            if (ibfVar2 != null) {
                                ibfVar2.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                return;
                            }
                            ew9 ew9Var = sVar.V.l.v;
                            if (ew9Var != null) {
                                ew9Var.O0 = true;
                                ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            ox9 ox9Var = sVar.V;
                            ox9Var.getClass();
                            ox9.E();
                            if (!ox9Var.r()) {
                                if (ox9Var.u != ix9Var2) {
                                    ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                    ox9Var.u = ix9Var2;
                                    int i6 = ox9Var.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = ox9Var.z;
                                        ox9Var.h();
                                        if (z6 && ox9Var.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ox9Var.A = z3;
                                        ov9 ov9Var = ox9Var.l;
                                        ov9Var.E = ix9Var2;
                                        Handler handler = ov9Var.n;
                                        if (ov9Var.V && handler != null) {
                                            handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                            z4 = true;
                                        }
                                        ox9Var.D = z4;
                                    }
                                    ox9Var.u();
                                    ox9Var.v();
                                }
                                mbf mbfVar2 = sVar.T;
                                mbfVar2.o = mbfVar2.n;
                                mbfVar2.p += 180.0f;
                                mbfVar2.q = SystemClock.uptimeMillis();
                                mbfVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        sVar.Y();
                        return;
                }
            }
        });
        ojeVar.addView(u51Var, nqh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        cxh.b(u51Var, 0.08f, 1.4f);
        pbf pbfVar = new pbf(context);
        this.R1 = pbfVar;
        if (wieVar != null && wieVar.a()) {
            pbfVar.w = -3092272;
            pbfVar.x = -855310;
        }
        int i2 = gj7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        pbfVar.setSelected(i2);
        pbfVar.setListener(new bf3(this, (byte) 14));
        addView(pbfVar, nqh.e(166, 50, 51));
        mbf mbfVar = new mbf(1);
        this.T = mbfVar;
        mbfVar.t = true;
        imageView.setImageDrawable(mbfVar);
        mbf mbfVar2 = new mbf(0);
        this.U = mbfVar2;
        mbfVar2.a(true, false);
        imageView2.setImageDrawable(mbfVar2);
        c0();
        if (z && wieVar != null && !wieVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.N = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, nqh.e(48, 48, 17));
        rx5Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jx5.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        super.setVisibility(4);
    }

    public static float J(float f, float f2, float f3) {
        float f4 = f3 - 0.02f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.02f)) * 0.02f) + f4;
        }
        float f5 = f2 + 0.02f;
        if (f < f5) {
            return f5 - (((float) Math.tanh((f5 - f) / 0.02f)) * 0.02f);
        }
        return f;
    }

    public static float[] P(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (float) (6.283185307179586d / f4);
        float f8 = ((((f3 - f) * (f7 * f7)) - (((f5 * 2.0f) * f7) * f2)) * f6) + f2;
        return new float[]{(f6 * f8) + f, f8};
    }

    public static long e(s sVar) {
        return sVar.getCameraFlipElapsedMs();
    }

    public long getCameraFlipElapsedMs() {
        if (this.w0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.w0);
    }

    private long getCurrentDurationMs() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var != null && (nx9Var = this.a0) != null) {
            if (nx9Var.a == 3) {
                return ox9Var.o();
            }
            return nx9Var.b;
        }
        return 0L;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.q2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.q2 = attributes.preferredRefreshRate;
                }
                if (attributes.preferredRefreshRate != 60.0f) {
                    attributes.preferredRefreshRate = 60.0f;
                } else {
                    return;
                }
            } else if (Float.isNaN(f)) {
                return;
            } else {
                attributes.preferredRefreshRate = this.q2;
                this.q2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.L0) {
            return;
        }
        this.L0 = z;
        this.K0 = 0L;
        kx5 kx5Var = this.N0;
        if (z) {
            dj2.e().a(30, kx5Var);
        } else {
            dj2.e().h(kx5Var);
        }
        a(z);
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.I0;
            if (z) {
                if (Float.isNaN(f)) {
                    this.I0 = attributes.screenBrightness;
                }
                float f2 = attributes.screenBrightness;
                if (f2 < 0.0f) {
                    f2 = 0.5f;
                }
                t(1.0f, f2, Math.max(0.1f, this.H2));
            } else if (!Float.isNaN(f)) {
                float f3 = this.I0;
                this.I0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f3);
            }
        }
    }

    public void setShapeMorphByView(boolean z) {
        sx5 sx5Var = this.H;
        if (this.O1 != z) {
            this.O1 = z;
            if (z) {
                ox9 ox9Var = this.V;
                if (ox9Var != null) {
                    ov9 ov9Var = ox9Var.l;
                    ov9Var.u1 = true;
                    ew9 ew9Var = ov9Var.v;
                    if (ew9Var != null) {
                        ew9Var.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                ox9 ox9Var2 = this.V;
                if (ox9Var2 != null) {
                    ov9 ov9Var2 = ox9Var2.l;
                    ov9Var2.u1 = false;
                    ew9 ew9Var2 = ov9Var2.v;
                    if (ew9Var2 != null) {
                        ew9Var2.a2 = false;
                    }
                }
                if (sx5Var != null) {
                    sx5Var.postInvalidateDelayed(166L);
                }
            }
            if (sx5Var != null) {
                sx5Var.invalidate();
            }
        }
    }

    public void setShownShape(float[] fArr) {
        boolean z;
        boolean z2;
        tx5 tx5Var;
        boolean z3 = false;
        if (this.Y1 == null) {
            z = true;
        } else {
            z = false;
        }
        if (fArr == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            z3 = true;
        }
        this.Y1 = fArr;
        if (z3 && (tx5Var = this.J) != null) {
            tx5Var.invalidateOutline();
        }
        sx5 sx5Var = this.H;
        if (sx5Var != null) {
            sx5Var.invalidate();
        }
        lbf lbfVar = this.g2;
        if (lbfVar != null) {
            lbfVar.setShape(fArr);
        }
        rw9 rw9Var = this.y;
        if (rw9Var != null) {
            rw9Var.setShapeRadii(fArr);
        }
        vbf vbfVar = this.c2;
        if (vbfVar != null) {
            vbfVar.setShape(fArr);
        }
    }

    public final boolean A() {
        ox9 ox9Var;
        if (this.e0 != null && this.f0 && (ox9Var = this.V) != null) {
            ox9.E();
            int i = ox9Var.l0;
            new nx9(i, ox9Var.N, ox9Var.O, ox9Var.t, ox9Var.E, ox9Var.D, ox9Var.z);
            if (i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            tg4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = nm.M(24.0f) + nm.m;
        int M2 = i2 - nm.M(250.0f);
        yx5 yx5Var = this.f;
        int[] iArr = this.S;
        boolean U = yx5Var.U(iArr);
        int i4 = 0;
        if (U) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (nm.M(44.0f) * 1.5f))) - nm.M(20.0f);
            i3 = (i5 - iArr[0]) - (nm.M(44.0f) / 2);
            i4 = (i6 - iArr[1]) - (nm.M(44.0f) / 2);
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M4 = M2 - nm.M(16.0f);
        int max = Math.max(nm.M(160.0f), Math.min(nm.M(370.0f), Math.min(i - nm.M(32.0f), M4 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M4 - max));
        if (U) {
            int M5 = (i4 - nm.M(16.0f)) - M;
            int min2 = Math.min(h50.z(32.0f, i, nm.M(370.0f)), Math.min(((i3 - nm.M(16.0f)) << 1) - i, M5));
            if (min2 > max) {
                min = vs8.h(M5, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        nx9 nx9Var;
        if (!this.Q0 && (nx9Var = this.a0) != null && nx9Var.a == 5) {
            if (z) {
                this.R0 = true;
            } else {
                this.S0 = true;
            }
            if (this.R0 && this.S0) {
                this.Q0 = true;
                this.H.invalidate();
            }
        }
    }

    public final void E() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var != null && (nx9Var = this.a0) != null) {
            int i = nx9Var.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (ox9Var.y()) {
                    H(2);
                }
            } else if (nx9Var.e) {
                ox9Var.w();
            }
        }
    }

    public final void F() {
        nx9 nx9Var;
        if (this.V != null && (nx9Var = this.a0) != null && nx9Var.a == 3) {
            H(2);
            this.V.x();
        }
    }

    public final void G() {
        int i;
        yx5 yx5Var = this.f;
        int[] iArr = this.S;
        boolean U = yx5Var.U(iArr);
        pbf pbfVar = this.R1;
        oje ojeVar = this.K;
        if (!U) {
            ojeVar.setTranslationX(nm.M(16.0f) - nm.M(3.0f));
            ojeVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - nm.M(87.0f));
            pbfVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - nm.M(25.0f);
        int M2 = nm.M(16.0f);
        float M3 = M2 - nm.M(3.0f);
        this.S1 = M3;
        if (pbfVar.h) {
            i = -(nm.M(160.0f) - nm.M(44.0f));
        } else {
            i = 0;
        }
        ojeVar.setTranslationX(M3 + i);
        ojeVar.setTranslationY(M);
        int M4 = (i2 - iArr[0]) - nm.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < ojeVar.getChildCount(); i5++) {
            if (ojeVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(nm.M(12.0f), ((M4 - M2) - (nm.M(44.0f) * i6)) / Math.max(1, i6));
        pbfVar.setTranslationX(nm.M(3.0f) + ((M4 - max) - pbfVar.getLayoutParams().width));
        pbfVar.setTranslationY(ojeVar.getTranslationY());
        for (int i7 = 1; i7 < ojeVar.getChildCount(); i7++) {
            View childAt = ojeVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - nm.M(6.0f)) {
                layoutParams.leftMargin = max - nm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        yv7.f(this.n).k(yv7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        boolean z;
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = lwh.b(0.3f, b);
            float c = lwh.c(0.3f, b);
            float z2 = rh4.z(this.e1, b2, max, b2);
            float z3 = rh4.z(this.f1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            int i = 0;
            if (max <= 0.001f && this.i1 <= 0.001f) {
                z = false;
            } else {
                z = true;
            }
            if (z && !this.H1) {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                sx5 sx5Var = this.H;
                if (sx5Var != null) {
                    sx5Var.postInvalidateDelayed(166L);
                }
            }
            this.H1 = z;
            ox9 ox9Var = this.V;
            float f2 = this.i1;
            ew9 ew9Var = ox9Var.l.v;
            if (ew9Var != null) {
                ew9Var.m0 = z2;
                ew9Var.n0 = z3;
                ew9Var.o0 = f;
                ew9Var.p0 = 1.0f;
                ew9Var.q0 = f2;
                ew9Var.l0 = z;
                if (z && (z2 != ew9Var.V1 || z3 != ew9Var.W1 || f != ew9Var.X1)) {
                    ew9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                ew9Var.V1 = z2;
                ew9Var.W1 = z3;
                ew9Var.X1 = f;
                Handler handler = ew9Var.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || ew9Var.Y1 > SystemClock.uptimeMillis()) && !ew9Var.D1)) {
                    ew9Var.D1 = true;
                    handler.post(ew9Var.K1);
                }
            }
            ox9 ox9Var2 = this.V;
            boolean z4 = this.Z0;
            boolean z5 = this.a1;
            tv9 tv9Var = ox9Var2.m;
            if (z5) {
                i = 2;
            }
            tv9Var.b = (z4 ? 1 : 0) | i;
            this.V.m.c = this.b1;
            ox9 ox9Var3 = this.V;
            boolean z6 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            ox9Var3.m.e = f3;
            ox9Var3.m.f = f4;
            ox9Var3.m.d = z6;
            this.L1 = z2;
            this.M1 = z3;
            this.N1 = f;
            sx5 sx5Var2 = this.H;
            if (sx5Var2 != null) {
                sx5Var2.invalidate();
            }
        }
    }

    public final void K(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.V != null && this.a0 != null) {
            if (i == 3) {
                F();
            } else if ((i == 1 || i == 4) && this.e0 == null) {
                long currentDurationMs = getCurrentDurationMs();
                if (currentDurationMs < 800) {
                    yv7.f(this.n).k(yv7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.a0.a == 3) {
                    H(5);
                }
                this.e0 = new vx5(i2, i3, j, j2, z);
                this.x2 = true;
                this.w2 = false;
                this.c2.setShown(false);
                oje ojeVar = this.K;
                ojeVar.animate().cancel();
                for (int i4 = 0; i4 < ojeVar.getChildCount(); i4++) {
                    View childAt = ojeVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(h63.h).start();
                }
                pbf pbfVar = this.R1;
                pbfVar.setOpen(false);
                pbfVar.animate().cancel();
                ViewPropertyAnimator duration = pbfVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ojeVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(h63Var);
                ofFloat.start();
                r();
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        int i;
        float f;
        boolean z3 = false;
        if (!this.s && !y()) {
            i = 0;
        } else {
            i = 8;
        }
        u51 u51Var = this.X0;
        u51Var.setVisibility(i);
        u51Var.setEnabled(z);
        u51Var.setClickable(z);
        u51Var.animate().cancel();
        float f2 = 0.0f;
        if (this.w2 && this.A2 > 0.0f) {
            z3 = true;
        }
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.45f;
        }
        if (z3) {
            f2 = 1.0f;
        }
        float f4 = f * f2;
        if (!z3) {
            f3 = 0.6f;
        }
        if (z2) {
            u51Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(h63.g).start();
            return;
        }
        u51Var.setAlpha(f4);
        u51Var.setScaleX(f3);
        u51Var.setScaleY(f3);
    }

    public final void M(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        h63 h63Var;
        float f2;
        TimeInterpolator timeInterpolator;
        float f3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.A2 != f) {
            this.A2 = f;
            if (this.w2) {
                oje ojeVar = this.K;
                int childCount = ojeVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = ojeVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    u51 u51Var = this.X0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != u51Var || u51Var.isEnabled()) ? 1.0f : 1.0f) * f);
                        if (z) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.6f;
                        }
                        childAt.setScaleX(f3);
                        if (z) {
                            f5 = 1.0f;
                        }
                        childAt.setScaleY(f5);
                    } else {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != u51Var || u51Var.isEnabled()) ? 1.0f : 1.0f) * f);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.6f;
                        }
                        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                        if (z) {
                            f5 = 1.0f;
                        }
                        ViewPropertyAnimator scaleY = scaleX.scaleY(f5);
                        if (z) {
                            j2 = (((childCount - 1) - i) * 22) + 72;
                        }
                        ViewPropertyAnimator startDelay = scaleY.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration = startDelay.setDuration(j);
                        if (z) {
                            timeInterpolator = S2;
                        } else {
                            timeInterpolator = h63.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                pbf pbfVar = this.R1;
                if (pbfVar.getVisibility() == 0) {
                    pbfVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = pbfVar.animate().alpha(ojeVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            h63Var = h63.g;
                        } else {
                            h63Var = h63.h;
                        }
                        duration2.setInterpolator(h63Var).start();
                        return;
                    }
                    pbfVar.setAlpha(ojeVar.getAlpha() * f);
                }
            }
        }
    }

    public final boolean N() {
        if (!this.Z0 && this.c1 <= 0.001f) {
            return true;
        }
        return false;
    }

    public final void O() {
        setDisplayRate(true);
        g0(true);
        int i = 8;
        if (this.V != null) {
            if (this.I1) {
                this.J1++;
                lbf lbfVar = this.g2;
                if (lbfVar != null) {
                    lbfVar.Q = false;
                    lbfVar.S = null;
                    lbfVar.W = null;
                    lbfVar.a0 = null;
                    lbfVar.b();
                    lbfVar.setVisibility(8);
                }
                AnimatorSet animatorSet = this.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.h0.cancel();
                }
                v();
                if (this.V != null) {
                    return;
                }
            } else {
                return;
            }
        }
        this.I1 = false;
        this.p0 = 0;
        this.k2 = false;
        this.n2 = Float.NaN;
        setVisibility(0);
        this.y.getPaint().setAlpha(255);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        tx5 tx5Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                tx5Var.setImageBitmap(bitmap);
            } else {
                tx5Var.setImageResource(2131231501);
            }
            this.r0 = true;
            tx5Var.animate().cancel();
            tx5Var.setAlpha(1.0f);
            tx5Var.invalidate();
        }
        this.c0 = new gfe(this.n, this.s);
        this.W = (mx9) kfg.b.a();
        gx9 gx9Var = new gx9(getContext(), this.I);
        gx9Var.c = og4.B(4);
        gx9Var.d = (ix9) kfg.g.a();
        gx9Var.e = this.W;
        gx9Var.h = kfg.e.a();
        gx9Var.f = (jx9) kfg.c.a();
        gx9Var.g = (kx9) kfg.d.a();
        gx9Var.i = kfg.f.a();
        boolean z = this.s;
        gx9Var.j = z;
        gx9Var.k = !z;
        mk4 mk4Var = this.B2;
        gx9Var.l = mk4Var;
        gfe gfeVar = this.c0;
        gx9Var.m = gfeVar;
        gx9Var.n = new lx5(this);
        if (gx9Var.d != null) {
            if (gx9Var.e != null) {
                if (gx9Var.h > 0) {
                    if (gx9Var.f != null) {
                        if (gx9Var.g != null) {
                            if (mk4Var != null) {
                                if (gfeVar != null) {
                                    this.V = new ox9(gx9Var);
                                    MediaController.x().W(true);
                                    ox9 ox9Var = this.V;
                                    ox9Var.getClass();
                                    ox9.E();
                                    zx4 zx4Var = ox9.n0;
                                    if (zx4Var != null) {
                                        zx4Var.run();
                                    }
                                    if (ox9Var.l0 == 1) {
                                        try {
                                            ox9Var.o.b("start requested");
                                            ox9Var.e(true);
                                            ox9Var.F(2);
                                            ox9Var.l.a0(ox9Var.c0, 0L, ox9Var.u);
                                        } catch (Exception e) {
                                            ox9Var.l(e);
                                        }
                                    }
                                    this.x.setRotation(0.0f);
                                    this.x.setTranslationZ(0.0f);
                                    this.x.setTranslationX(0.0f);
                                    this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    ibf ibfVar = this.Y0;
                                    this.Z0 = false;
                                    this.a1 = false;
                                    this.i1 = 0.0f;
                                    this.d1 = 0.0f;
                                    this.c1 = 0.0f;
                                    this.t1 = 0L;
                                    Bitmap bitmap2 = this.v1;
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                        this.v1 = null;
                                        this.G1.setShader(null);
                                    }
                                    this.R2 = -1;
                                    this.b1 = (byte) 0;
                                    this.e1 = lwh.b(0.44f, 0);
                                    this.f1 = lwh.c(0.44f, 0);
                                    this.h1 = 0.0f;
                                    this.g1 = 0.0f;
                                    this.k1 = false;
                                    this.j1 = false;
                                    if (ibfVar != null) {
                                        ibfVar.a(false);
                                        ibfVar.b(0);
                                    }
                                    if (this.X0 != null) {
                                        L(false, false);
                                    }
                                    this.d2 = 1.0f;
                                    this.c2.setShown(false);
                                    this.c2.setRatio(1.0f);
                                    if (this.s) {
                                        this.T1 = 0;
                                    }
                                    this.V.m.a = this.T1;
                                    pbf pbfVar = this.R1;
                                    if (!this.s) {
                                        i = 0;
                                    }
                                    pbfVar.setVisibility(i);
                                    this.R1.setOpen(false);
                                    this.R1.setSelected(this.T1);
                                    this.R1.animate().cancel();
                                    this.R1.setAlpha(1.0f);
                                    this.R1.setScaleX(1.0f);
                                    this.R1.setScaleY(1.0f);
                                    this.O1 = false;
                                    this.P1 = 0L;
                                    int i2 = this.T1;
                                    if (i2 != 0) {
                                        float[] fArr = rx9.c[i2];
                                        float[] fArr2 = this.U1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.V1, 0.0f);
                                        this.X1 = true;
                                        ox9 ox9Var2 = this.V;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        ov9 ov9Var = ox9Var2.l;
                                        ov9Var.t1 = fArr3;
                                        ew9 ew9Var = ov9Var.v;
                                        if (ew9Var != null) {
                                            ew9Var.j0 = fArr3;
                                        }
                                        setShownShape((float[]) fArr.clone());
                                        setShapeMorphByView(N());
                                    } else {
                                        setShownShape(null);
                                        Arrays.fill(this.U1, 1.0f);
                                        Arrays.fill(this.V1, 0.0f);
                                        this.X1 = true;
                                    }
                                    G();
                                    this.w2 = true;
                                    this.x2 = false;
                                    for (int i3 = 0; i3 < this.K.getChildCount(); i3++) {
                                        View childAt = this.K.getChildAt(i3);
                                        childAt.animate().cancel();
                                        childAt.setAlpha(1.0f);
                                        childAt.setScaleX(1.0f);
                                        childAt.setScaleY(1.0f);
                                        childAt.setTranslationX(0.0f);
                                        childAt.setTranslationY(0.0f);
                                        if (childAt instanceof ImageView) {
                                            ((ImageView) childAt).setImageAlpha(255);
                                        }
                                    }
                                    this.A2 = 1.0f;
                                    M(false, false);
                                    Q(true);
                                    return;
                                }
                                vce.b("Output listener is required");
                                return;
                            }
                            vce.b("Session listener is required");
                            return;
                        }
                        vce.b("Frame rate is required");
                        return;
                    }
                    vce.b("Camera resolution is required");
                    return;
                }
                vce.b("Video bitrate is required");
                return;
            }
            vce.b("Output resolution is required");
            return;
        }
        vce.b("Initial camera is required");
    }

    public final void Q(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        if (!z && this.l2) {
            postDelayed(new nx5(this, this.J1, (byte) 0), 260L);
        } else {
            xx5 xx5Var = this.a;
            if (xx5Var != null) {
                ((qm1) xx5Var).b.Md.a(z, true);
            }
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
        }
        MediaController.x().n0(z);
        if (R(z)) {
            return;
        }
        ux5 ux5Var = this.x;
        if (z && !this.o0) {
            ux5Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.z0) > 300) {
            f = nm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        } else {
            f = 0.0f;
        }
        if (z) {
            f3 = 1.0f;
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
            f3 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
        ofFloat.addUpdateListener(new mx5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        oje ojeVar = this.K;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ojeVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ux5Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ux5Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ux5Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ux5Var, View.TRANSLATION_X, f);
        if (this.m0 && z) {
            f8 = 1.0f;
        } else {
            f8 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.N, property, f8), ofFloat);
        this.h0.setDuration(180L);
        this.h0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.u2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.h0.addListener(new px5(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.v2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.y2 = 1.0f;
            rw9 rw9Var = this.y;
            rw9Var.setArcFade(1.0f);
            rw9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat7;
            ofFloat7.addUpdateListener(new mx5(this, (byte) 0));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(h63.h);
            this.u2.start();
            setTranslationX(0.0f);
        }
        this.h0.start();
    }

    public final boolean R(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.R(boolean):boolean");
    }

    public final void S() {
        if (!this.H0) {
            return;
        }
        this.H0 = false;
        yv7.e().k(yv7.m1, 512);
    }

    public final void T() {
        this.p1 = 0L;
        if (this.r1) {
            return;
        }
        this.r1 = true;
        postOnAnimation(this.s1);
    }

    public final void U() {
        float f;
        ix9 ix9Var;
        boolean z = this.a1;
        this.a1 = !z;
        ox9 ox9Var = this.V;
        if (ox9Var != null) {
            hx9 hx9Var = this.b0;
            ix9 ix9Var2 = null;
            if (hx9Var != null) {
                ix9Var = hx9Var.b;
            } else {
                ix9Var = null;
            }
            if (!z && ix9Var != null && ix9Var == (ix9Var2 = ix9.a)) {
                ix9Var2 = ix9.b;
            }
            ox9.E();
            if (ox9Var.B != ix9Var2) {
                ox9Var.B = ix9Var2;
                if (ox9Var.v != null) {
                    ox9Var.I();
                    ox9Var.u();
                    if (ox9Var.z && ox9Var.l0 == 3 && !ox9Var.D) {
                        if (ox9Var.m0 == 1) {
                            ox9Var.z = false;
                        }
                        ox9Var.a();
                        ox9Var.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        ox9 ox9Var2 = this.V;
        if (ox9Var2 != null) {
            float f2 = this.u1;
            if (this.a1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ew9 ew9Var = ox9Var2.l.v;
            if (ew9Var != null) {
                ew9Var.N1 = f2;
                ew9Var.O1 = f;
                ew9Var.M1 = currentAnimationTimeMillis;
                Handler handler = ew9Var.E;
                if (handler != null && !ew9Var.D1) {
                    ew9Var.D1 = true;
                    handler.post(ew9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        int i;
        sx5 sx5Var = this.H;
        if (sx5Var != null) {
            ox9 ox9Var = this.V;
            int i2 = 0;
            if (ox9Var != null && ox9Var.q()) {
                i = 1;
            } else {
                i = 0;
            }
            if (u()) {
                i2 = 2;
            }
            int i3 = i | i2;
            if (i3 != this.R2) {
                this.R2 = i3;
                sx5Var.invalidate();
            }
        }
    }

    public final void W() {
        boolean z;
        if (this.W1) {
            return;
        }
        if (this.Y1 != null && N()) {
            z = true;
        } else {
            z = false;
        }
        setShapeMorphByView(z);
    }

    public final boolean X() {
        nx9 nx9Var = this.a0;
        if (nx9Var != null) {
            int i = nx9Var.a;
            if (i != 5 || !this.Q0) {
                if (this.O0) {
                    if (i == 6 || i == 2) {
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

    public final void Y() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var != null && (nx9Var = this.a0) != null && this.b0 != null) {
            boolean z = !nx9Var.g;
            ox9.E();
            if (ox9Var.l0 == 3 && !ox9Var.D && ox9Var.m0 != 1) {
                ox9Var.z = z;
                ox9Var.a();
                ox9Var.v();
                c0();
            }
        }
    }

    public final void Z() {
        nx9 nx9Var;
        int min;
        Bitmap bitmap;
        ox9 ox9Var;
        rs1 rs1Var;
        ox9 ox9Var2 = this.V;
        if (ox9Var2 != null && (nx9Var = this.a0) != null) {
            int i = nx9Var.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (ox9Var2.y()) {
                    H(2);
                }
            } else if (i == 5) {
                if (this.I.isAvailable()) {
                    try {
                        min = Math.min(this.I.getWidth(), nm.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.I.getBitmap(min, min);
                        ox9Var = this.V;
                        ox9Var.getClass();
                        ox9.E();
                        if (ox9Var.l0 != 5 && ox9Var.T - ox9Var.S < ox9Var.t) {
                            ox9Var.Y++;
                            ox9Var.I = false;
                            ox9Var.o.b("resume requested: trim=" + ox9Var.S + ".." + ox9Var.T + ", sourceDurationMs=" + ox9Var.N);
                            ox9Var.B();
                            ox9Var.F(6);
                            ox9Var.j.execute(new gh7(ox9Var, ox9Var.s(), ox9Var.c0, ox9Var.b0, ox9Var.d0, (byte) 18));
                            if (bitmap != null) {
                                this.J.animate().cancel();
                                this.J.setImageBitmap(bitmap);
                                this.J.setAlpha(1.0f);
                                this.P0 = true;
                            }
                            this.d0 = null;
                            this.l0 = false;
                            this.O0 = true;
                            yv7.f(this.n).k(yv7.r2, new Object[0]);
                            a(true);
                            long j = this.a0.b;
                            ay5 ay5Var = this.c;
                            if (ay5Var != null && (rs1Var = ((yr1) ay5Var).a.e0) != null && rs1Var.b2) {
                                rs1Var.a2 = j;
                                h02 h02Var = rs1Var.c1;
                                if (h02Var != null && h02Var.r) {
                                    h02Var.h = j;
                                    h02Var.invalidate();
                                }
                                d02 d02Var = rs1Var.d2;
                                if (d02Var != null && d02Var.f) {
                                    if (!d02Var.e) {
                                        long j2 = d02Var.h;
                                        if (j2 >= 0) {
                                            if (!d02Var.c) {
                                                d02Var.a = d02.a(Math.max(0L, j - j2));
                                            }
                                            d02Var.invalidate();
                                        }
                                    }
                                    d02Var.h = j;
                                    d02Var.a = 1.0f;
                                    d02Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = rs1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                }
                                n nVar = rs1Var.U7;
                                if (nVar != null && nVar.d) {
                                    nVar.invalidate();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                bitmap = null;
                ox9Var = this.V;
                ox9Var.getClass();
                ox9.E();
                if (ox9Var.l0 != 5) {
                }
            }
        }
    }

    public final void a0() {
        boolean z;
        hx9 hx9Var;
        nx9 nx9Var = this.a0;
        boolean z2 = false;
        if (nx9Var != null && nx9Var.a() && !this.s0) {
            z = true;
        } else {
            z = false;
        }
        this.L.setEnabled(z);
        if (z && (hx9Var = this.b0) != null && hx9Var.c != 1) {
            z2 = true;
        }
        this.M.setEnabled(z2);
        c0();
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.b0():void");
    }

    public final void c0() {
        boolean z;
        boolean z2;
        float f;
        nx9 nx9Var = this.a0;
        if (nx9Var != null && nx9Var.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.C2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        gp4 gp4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                gp4Var.setForeground(new qd(this));
            }
            ValueAnimator valueAnimator = this.D2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.C2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.D2 = ofFloat;
            ofFloat.addUpdateListener(new mx5(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(h63.h);
            this.D2.start();
        }
        mbf mbfVar = this.U;
        mbfVar.a(!z, true);
        if (gp4Var.getDrawable() != mbfVar) {
            gp4Var.setImageDrawable(mbfVar);
        }
    }

    public final void d0() {
        rs1 rs1Var;
        nx9 nx9Var = this.a0;
        if (nx9Var != null) {
            long j = nx9Var.d;
            if (nx9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + nx9Var.b) - nx9Var.c);
                this.z0 = min;
                this.y.setProgress(((float) min) / ((float) j));
                if (this.A2 < 1.0f && this.f.A()) {
                    M(true, true);
                }
                ay5 ay5Var = this.c;
                if (ay5Var != null && (rs1Var = ((yr1) ay5Var).a.e0) != null && rs1Var.b2) {
                    rs1Var.a2 = min;
                    h02 h02Var = rs1Var.c1;
                    if (h02Var != null && h02Var.r) {
                        h02Var.h = min;
                        h02Var.invalidate();
                    }
                    d02 d02Var = rs1Var.d2;
                    if (d02Var != null && d02Var.f) {
                        if (!d02Var.e) {
                            long j2 = d02Var.h;
                            if (j2 >= 0) {
                                if (!d02Var.c) {
                                    d02Var.a = d02.a(Math.max(0L, min - j2));
                                }
                                d02Var.invalidate();
                            }
                        }
                        d02Var.h = min;
                        d02Var.a = 1.0f;
                        d02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = rs1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = rs1Var.U7;
                    if (nVar != null && nVar.d) {
                        nVar.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int left;
        int top;
        if (motionEvent.getActionMasked() == 0) {
            pbf pbfVar = this.R1;
            if (pbfVar.h) {
                Rect rect = this.V0;
                pbfVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (pbfVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) pbfVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (pbfVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) pbfVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    pbfVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    oje ojeVar = this.K;
                    if (ojeVar != null && ojeVar.getVisibility() == 0 && ojeVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - ojeVar.getLeft()) - ojeVar.getTranslationX();
                        float top2 = (y2 - ojeVar.getTop()) - ojeVar.getTranslationY();
                        for (int i = 0; i < ojeVar.getChildCount(); i++) {
                            View childAt = ojeVar.getChildAt(i);
                            if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f) {
                                if (left2 >= childAt.getTranslationX() + childAt.getLeft()) {
                                    if (left2 < childAt.getTranslationX() + childAt.getRight()) {
                                        if (top2 >= childAt.getTranslationY() + childAt.getTop()) {
                                            if (top2 >= childAt.getTranslationY() + childAt.getBottom()) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    this.U0 = true;
                    return true;
                }
            }
        }
        if (this.U0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            this.U0 = false;
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(int i) {
        boolean z;
        float f;
        long j;
        float f2;
        oje ojeVar;
        float f3;
        float f4;
        float f5;
        float f6;
        ox9 ox9Var;
        Bitmap bitmap;
        if (i != 1 && i != 2 && i != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!this.x2 && z != this.w2) {
            this.w2 = z;
            if (!z) {
                this.c2.setShown(false);
            }
            ValueAnimator valueAnimator = this.v2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.u2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f7 = this.y2;
            float f8 = 0.0f;
            float f9 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f);
            this.v2 = ofFloat;
            ofFloat.addUpdateListener(new mx5(this, (byte) 5));
            ValueAnimator valueAnimator3 = this.v2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.v2.setInterpolator(h63.h);
            this.v2.start();
            yx5 yx5Var = this.f;
            if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
                try {
                    yx5Var.v(Bitmap.createScaledBitmap(this.y0, nm.M(64.0f), nm.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (ox9Var = this.V) != null) {
                ArrayList n = ox9Var.n(Math.max(1L, getCurrentDurationMs()));
                if (!n.isEmpty()) {
                    yx5Var.b0(n);
                }
            }
            if (z) {
                f2 = this.A2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                ojeVar = this.K;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= ojeVar.getChildCount()) {
                    break;
                }
                View childAt = ojeVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                u51 u51Var = this.X0;
                if (childAt == u51Var && !u51Var.isEnabled()) {
                    f5 = 0.45f;
                } else {
                    f5 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5 * f2);
                if (z) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.6f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (z) {
                    f10 = 1.0f;
                }
                ViewPropertyAnimator startDelay = scaleX.scaleY(f10).setStartDelay(0L);
                if (z) {
                    j3 = 320;
                }
                startDelay.setDuration(j3).setInterpolator(h63.h).start();
                i2++;
                f8 = 0.0f;
            }
            pbf pbfVar = this.R1;
            if (pbfVar.getVisibility() == 0) {
                pbfVar.setOpen(false);
                pbfVar.animate().cancel();
                ViewPropertyAnimator animate2 = pbfVar.animate();
                if (z) {
                    f3 = ojeVar.getAlpha() * this.A2;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f3);
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.6f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (!z) {
                    f9 = 0.6f;
                }
                ViewPropertyAnimator startDelay2 = scaleX2.scaleY(f9).setStartDelay(0L);
                if (!z) {
                    j2 = 200;
                }
                startDelay2.setDuration(j2).setInterpolator(h63.h).start();
            }
        }
    }

    public final void f0() {
        this.x.setTranslationY(this.B0 + this.A0);
    }

    public final void g0(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.r2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                Activity parentActivity = this.f.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = nm.X(getContext());
                }
                if (parentActivity != null) {
                    if (z) {
                        this.s2 = 0.0f;
                        this.t2 = 0;
                        this.r2 = kj0.q(parentActivity.getWindow(), new en3(this, (byte) 21));
                        return;
                    }
                    kj0.p(parentActivity.getWindow(), this.r2);
                    this.r2 = null;
                }
            }
        }
    }

    @Override
    public View getButtonsLayout() {
        return this.K;
    }

    @Override
    public zx5 getCameraContainer() {
        return this.x;
    }

    @Override
    public RectF getCameraRect() {
        rx5 rx5Var = this.I;
        int[] iArr = this.O;
        rx5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], rx5Var.getWidth() + i, rx5Var.getHeight() + iArr[1]);
    }

    @Override
    public View getMuteImageView() {
        return this.N;
    }

    @Override
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override
    public TextureView getTextureView() {
        return this.I;
    }

    public final void i(float f) {
        long j;
        h63 h63Var;
        ValueAnimator valueAnimator = this.N2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I2, f);
        this.N2 = ofFloat;
        ofFloat.addUpdateListener(new mx5(this, (byte) 1));
        ValueAnimator valueAnimator2 = this.N2;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0) {
            j = 380;
        } else {
            j = 300;
        }
        valueAnimator2.setDuration(j);
        ValueAnimator valueAnimator3 = this.N2;
        if (i > 0) {
            h63Var = h63.k;
        } else {
            h63Var = h63.h;
        }
        valueAnimator3.setInterpolator(h63Var);
        this.N2.start();
    }

    public final void j() {
        nx9 nx9Var;
        daf dafVar;
        if (this.V != null && (nx9Var = this.a0) != null && (dafVar = this.d0) != null) {
            long j = nx9Var.b;
            long max = Math.max(0L, dafVar.a);
            long j2 = this.d0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            ox9 ox9Var = this.V;
            ox9Var.getClass();
            ox9.E();
            if (ox9Var.l0 == 5) {
                long max2 = Math.max(0L, Math.min(ox9Var.N, max));
                long max3 = Math.max(max2, Math.min(ox9Var.N, j));
                if (max3 - max2 >= Math.min(800L, ox9Var.N)) {
                    ox9Var.S = max2;
                    ox9Var.T = max3;
                    ea4 ea4Var = ox9Var.e0;
                    if (ea4Var != null) {
                        ea4Var.l1(max2);
                    }
                    ox9Var.d.getClass();
                    ox9Var.v();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        rx5 rx5Var = this.I;
        if (rx5Var.getWidth() > 0 && rx5Var.getHeight() > 0) {
            Matrix matrix = this.P;
            rx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / rx5Var.getWidth();
                float height = bitmap.getHeight() / rx5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.R);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void l(boolean z) {
        boolean z2;
        float f;
        int i;
        if (!A()) {
            boolean z3 = z();
            ox9 ox9Var = this.V;
            if (ox9Var != null && ox9Var.b()) {
                this.I1 = true;
                this.l2 = z3;
                if (z && !z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.m2 = z2;
                if (z2) {
                    f = Math.min(0.0f, this.f.g());
                } else {
                    f = Float.NaN;
                }
                this.n2 = f;
                this.e0 = null;
                if (z) {
                    i = 0;
                } else {
                    i = 6;
                }
                H(i);
                gfe gfeVar = this.c0;
                if (gfeVar != null) {
                    gfeVar.d(true);
                }
                this.c0 = null;
                MediaController.x().W(false);
                Q(false);
            }
        }
    }

    public final void m() {
        if (!this.s0 && this.j0 == null) {
            return;
        }
        this.x0++;
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.j0.cancel();
            this.j0 = null;
        }
        this.s0 = false;
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
    }

    public final void n(float f, int i) {
        nx9 nx9Var;
        if (this.V != null && (nx9Var = this.a0) != null && nx9Var.a == 5) {
            j();
            if (i == 0) {
                this.V.z();
            } else if (i == 1) {
                this.V.w();
            } else if (i == 2) {
                ox9 ox9Var = this.V;
                long j = f * ((float) this.a0.b);
                ox9Var.getClass();
                ox9.E();
                if (ox9Var.l0 == 5 && ox9Var.e0 != null) {
                    long j2 = ox9Var.S;
                    ox9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, ox9Var.T - 1), j)));
                    ox9Var.d.getClass();
                }
            }
        }
    }

    public final daf o(File file, long j, c90 c90Var) {
        long j2;
        byte b;
        short s;
        kx9 kx9Var;
        daf dafVar = new daf();
        dafVar.a = -1L;
        dafVar.b = -1L;
        dafVar.r = j;
        if (c90Var == null) {
            j2 = file.length();
        } else {
            j2 = c90Var.a;
        }
        dafVar.q = Math.max(1L, j2);
        dafVar.s = true;
        ox9 ox9Var = this.V;
        if (ox9Var != null && (kx9Var = ox9Var.x) != null) {
            b = kx9Var.a;
        } else {
            b = 30;
        }
        dafVar.n = b;
        mx9 mx9Var = this.W;
        if (mx9Var == null) {
            s = 480;
        } else {
            s = mx9Var.a;
        }
        dafVar.h = s;
        dafVar.k = s;
        dafVar.i = s;
        dafVar.l = s;
        dafVar.o = file.getAbsolutePath();
        if (c90Var != null) {
            dafVar.x = (p3c) c90Var.b;
            dafVar.y = (k3c) c90Var.c;
            dafVar.z = (byte[]) c90Var.d;
            dafVar.A = (byte[]) c90Var.e;
        }
        return dafVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setScreenFlashEnabled(false);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.O2.layout(0, 0, i3 - i, i4 - i2);
        G();
        if (this.j2) {
            this.j2 = false;
            post(new kx5(this, (byte) 0));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean U = this.f.U(this.S);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.W0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                C = i4;
            } else if (U) {
                this.p0 = C;
                this.q0 = i3;
            }
        }
        int M = nm.M(32.0f);
        ux5 ux5Var = this.x;
        ((FrameLayout.LayoutParams) ux5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - nm.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            ux5Var.getLayoutParams().width = i5;
            ux5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        nx9 nx9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.V != null && (nx9Var = this.a0) != null && nx9Var.a() && !this.Z0 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.T0 = z;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            vbf vbfVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                vbfVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked == 1 && (!vbfVar.K || !vbfVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                vbfVar.d(obtain2);
                obtain2.recycle();
            } else {
                vbfVar.d(motionEvent);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.T0 = false;
                return true;
            }
        }
        return true;
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            E();
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        float[] fArr = this.Y1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        rx9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = nm.X(getContext());
        if (X != null) {
            X.getWindow().clearFlags(128);
        }
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.e2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.V != null && A()) {
            this.g0 = true;
            this.V.A();
        } else {
            ox9 ox9Var = this.V;
            if (ox9Var != null) {
                ox9Var.A();
                this.V = null;
            }
        }
        gfe gfeVar = this.c0;
        if (gfeVar != null && !this.g0) {
            gfeVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        nx9 nx9Var;
        boolean z;
        int i;
        if (this.e0 != null && !this.f0 && this.V != null && (nx9Var = this.a0) != null) {
            int i2 = nx9Var.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            ox9 ox9Var = this.V;
            boolean z2 = this.m0;
            boolean z3 = !z2;
            ox9Var.getClass();
            ox9.E();
            int i3 = ox9Var.l0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                ox9Var.o.b("finish requested: state=" + g59.B(ox9Var.l0) + ", includeAudio=" + z3 + ", durationMs=" + ox9Var.o() + ", trim=" + ox9Var.S + ".." + ox9Var.T);
                ox9Var.G = z3;
                if (ox9Var.l0 == 3) {
                    ox9Var.N = ox9Var.o();
                    ox9Var.F = true;
                    ox9Var.h();
                    ox9Var.i.removeCallbacks(ox9Var.f0);
                    ox9Var.F(7);
                    boolean b0 = ox9Var.l.b0();
                    ox9Var.J = b0;
                    if (!b0) {
                        ox9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    ox9Var.C();
                    ox9Var.F(7);
                    if (!ox9Var.s() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (ox9Var.s()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    ox9Var.j.execute(new us7(ox9Var, ox9Var.c0, z, ox9Var.d0, z3, i, ox9Var.b0));
                }
                z4 = true;
            }
            this.f0 = z4;
        }
    }

    public final void s() {
        if (this.G0) {
            vbf vbfVar = this.c2;
            tbf tbfVar = vbfVar.M;
            if (vbfVar.x) {
                vbfVar.x = false;
                vbfVar.removeCallbacks(tbfVar);
                vbfVar.postDelayed(tbfVar, 2000L);
                vbfVar.invalidate();
            }
            this.G0 = false;
            this.E0 = -1;
            this.F0 = -1;
            if (this.V == null) {
                return;
            }
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 0.0f);
            this.i0 = ofFloat;
            ofFloat.setDuration(350L);
            this.i0.addUpdateListener(new mx5(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        oje ojeVar = this.K;
        ojeVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(ojeVar);
        ux5 ux5Var = this.x;
        ux5Var.setAlpha(0.0f);
        ux5Var.setScaleX(0.1f);
        ux5Var.setScaleY(0.1f);
        ux5Var.setTranslationX(0.0f);
        ImageView imageView = this.N;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.y.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.Q2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.O2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q2 = ofFloat;
        ofFloat.addUpdateListener(new gn(this, alpha, f, f3, f2, (byte) 3));
        this.Q2.setDuration(250L);
        this.Q2.setInterpolator(h63.h);
        this.Q2.start();
    }

    public final boolean u() {
        ox9 ox9Var;
        ew9 ew9Var;
        if (this.c1 > 0.001f || this.i1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.Q1 || ((ox9Var = this.V) != null && (ew9Var = ox9Var.l.v) != null && ew9Var.J1)) && !this.O1 && uptimeMillis >= this.P1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        q();
        ux5 ux5Var = this.x;
        ux5Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        ux5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.r0) {
            return;
        }
        this.r0 = false;
        tx5 tx5Var = this.J;
        tx5Var.invalidate();
        tx5Var.animate().cancel();
        tx5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(h63.j).start();
    }

    public final void x(boolean z) {
        if (!this.P0) {
            return;
        }
        this.P0 = false;
        tx5 tx5Var = this.J;
        tx5Var.animate().cancel();
        if (z) {
            tx5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(h63.j).start();
        } else {
            tx5Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        if (!ov9.G(getContext())) {
            ox9 ox9Var = this.V;
            if (ox9Var != null) {
                ov9 ov9Var = ox9Var.l;
                int i = ov9Var.s1;
                if (!ov9Var.m0 || ov9Var.o0) {
                    if (i == 0 || i > ov9Var.e) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean z() {
        nx9 nx9Var = this.a0;
        if (nx9Var != null) {
            int i = nx9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
