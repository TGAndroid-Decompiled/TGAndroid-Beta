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
public final class s extends tu5 {
    public static final OvershootInterpolator T2 = new OvershootInterpolator(1.1f);
    public long A0;
    public float A1;
    public final int[] A2;
    public float B0;
    public float B1;
    public float B2;
    public float C0;
    public float C1;
    public final lh3 C2;
    public float D0;
    public float D1;
    public float D2;
    public float E0;
    public final RectF E1;
    public ValueAnimator E2;
    public int F0;
    public final RectF F1;
    public GradientDrawable F2;
    public int G0;
    public final Matrix G1;
    public hu5 G2;
    public final ms9 H;
    public boolean H0;
    public final Paint H1;
    public boolean H2;
    public final ju5 I;
    public boolean I0;
    public boolean I1;
    public float I2;
    public final iu5 J;
    public float J0;
    public boolean J1;
    public float J2;
    public final ku5 K;
    public int K0;
    public int K1;
    public float K2;
    public final nve L;
    public long L0;
    private final Path L1;
    public float L2;
    public final vm4 M;
    public boolean M0;
    public float M1;
    public int M2;
    public final vm4 N;
    public boolean N0;
    public float N1;
    public final Paint N2;
    public final ImageView O;
    public final bu5 O0;
    public float O1;
    public ValueAnimator O2;
    public final int[] P;
    public boolean P0;
    public boolean P1;
    public final View P2;
    public final Matrix Q;
    public boolean Q0;
    public long Q1;
    public cn0 Q2;
    public final float[] R;
    public boolean R0;
    public long R1;
    public ValueAnimator R2;
    public final Paint S;
    public boolean S0;
    public final onf S1;
    public int S2;
    public final int[] T;
    public boolean T0;
    public float T1;
    public final lnf U;
    public boolean U0;
    public int U1;
    public final lnf V;
    public boolean V0;
    public final float[] V1;
    public kt9 W;
    public final Rect W0;
    public final float[] W1;
    public int X0;
    public boolean X1;
    public final j51 Y0;
    public boolean Y1;
    public final hnf Z0;
    public volatile float[] Z1;
    public it9 a0;
    public boolean a1;
    private final Path a2;
    public jt9 b0;
    public boolean b1;
    public long b2;
    public dt9 c0;
    public byte c1;
    public final fu5 c2;
    public ere d0;
    public float d1;
    public final unf d2;
    public bmf e0;
    public float e1;
    public float e2;
    public final pu5 f;
    public mu5 f0;
    public float f1;
    public ValueAnimator f2;
    public boolean g0;
    public float g1;
    public final int[] g2;
    public final wue h;
    public boolean h0;
    public float h1;
    public final knf h2;
    public AnimatorSet i0;
    public float i1;
    public final RectF i2;
    public ValueAnimator j0;
    public float j1;
    public final RectF j2;
    public ValueAnimator k0;
    public boolean k1;
    public boolean k2;
    public boolean l0;
    public boolean l1;
    public boolean l2;
    public boolean m0;
    public float m1;
    public boolean m2;
    public final int n;
    public boolean n0;
    public float n1;
    public boolean n2;
    public boolean o0;
    public float o1;
    public float o2;
    public boolean p0;
    public float p1;
    public Bitmap p2;
    public int q0;
    public long q1;
    public long q2;
    public final int r;
    public int r0;
    public VelocityTracker r1;
    public float r2;
    public final boolean s;
    public boolean s0;
    public boolean s1;
    public nu5 s2;
    public boolean t0;
    public final fu5 t1;
    public float t2;
    public boolean u0;
    public long u1;
    public int u2;
    public boolean v0;
    public float v1;
    public ValueAnimator v2;
    public boolean w;
    public boolean w0;
    public Bitmap w1;
    public ValueAnimator w2;
    public final View x;
    public long x0;
    public long x1;
    public boolean x2;
    public final lu5 y;
    public int y0;
    public float y1;
    public boolean y2;
    public Bitmap z0;
    public float z1;
    public float z2;

    public s(Context context, pu5 pu5Var, wue wueVar, boolean z) {
        super(context);
        boolean z2;
        boolean z3;
        int i = zhf.w0;
        this.n = i;
        this.P = new int[2];
        this.Q = new Matrix();
        this.R = new float[9];
        this.S = new Paint(3);
        this.T = new int[2];
        this.F0 = -1;
        this.G0 = -1;
        this.J0 = Float.NaN;
        this.O0 = new bu5(this, (byte) 1);
        this.W0 = new Rect();
        this.f1 = 0.71f;
        this.g1 = 0.29f;
        this.t1 = new fu5(this, (byte) 1);
        this.E1 = new RectF();
        this.F1 = new RectF();
        this.G1 = new Matrix();
        this.H1 = new Paint(3);
        this.L1 = new Path();
        this.V1 = new float[512];
        this.W1 = new float[512];
        this.a2 = new Path();
        this.c2 = new fu5(this, (byte) 0);
        this.e2 = 1.0f;
        this.g2 = new int[2];
        this.i2 = new RectF();
        this.j2 = new RectF();
        this.o2 = Float.NaN;
        this.r2 = Float.NaN;
        this.x2 = true;
        this.z2 = 1.0f;
        this.A2 = new int[2];
        this.B2 = 1.0f;
        this.C2 = new lh3(this, (byte) 14);
        this.I2 = gg7.g1().getFloat("vm_flash_level", 1.0f);
        this.M2 = -1;
        this.N2 = new Paint(1);
        this.S2 = -1;
        this.f = pu5Var;
        this.h = wueVar;
        this.r = pu5Var.getClassGuid();
        boolean B = pu5Var.B();
        this.s = B;
        if (!B && gg7.w1(i).r4.N0.f) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.w = z2;
        this.x = pu5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.P2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, g2i.e(-1, -1, 119));
        lu5 lu5Var = new lu5(this, context);
        this.y = lu5Var;
        ms9 ms9Var = new ms9(context);
        this.H = ms9Var;
        ju5 ju5Var = new ju5((byte) 0, context, this);
        this.I = ju5Var;
        iu5 iu5Var = new iu5((byte) 0, context, this);
        iu5Var.setOpaque(false);
        iu5Var.setClickable(true);
        iu5Var.setCameraDistance(pm.M(8000.0f));
        this.J = iu5Var;
        ju5Var.addView(iu5Var, g2i.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ku5 ku5Var = new ku5(this, context, paint, (byte) 0);
        this.K = ku5Var;
        ku5Var.setOutlineProvider(new wm0(this, (byte) 6));
        ku5Var.setClipToOutline(true);
        ju5Var.addView(ku5Var, g2i.e(-1, -1, 119));
        unf unfVar = new unf(context);
        this.d2 = unfVar;
        unfVar.setListener(new cu5(this));
        ju5Var.addView(unfVar, g2i.e(-1, -1, 119));
        ms9Var.addView(ju5Var, g2i.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        ms9Var.setArcInset(pm.M(32.0f));
        if (wueVar != null && wueVar.a()) {
            z3 = false;
        } else {
            z3 = true;
        }
        ms9Var.setDayTheme(z3);
        lu5Var.addView(ms9Var, g2i.e(-1, -1, 119));
        int i2 = pm.v;
        addView(lu5Var, new FrameLayout.LayoutParams(i2, i2, 49));
        knf knfVar = new knf(context);
        this.h2 = knfVar;
        knfVar.a = new sv3(this, pu5Var, (byte) 12);
        addView(knfVar, g2i.e(-1, -1, 119));
        nve nveVar = new nve((byte) 9, context, this);
        this.L = nveVar;
        nveVar.setOrientation(0);
        nveVar.setClipChildren(false);
        nveVar.setClipToPadding(false);
        addView(nveVar, g2i.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.M = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(rf6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                jt9 jt9Var;
                int i3;
                jt9 jt9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (jt9Var = sVar.b0) != null && jt9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                iu5 iu5Var2 = sVar.J;
                                int width = iu5Var2.getWidth();
                                int height = iu5Var2.getHeight();
                                if (width > 0 && height > 0 && iu5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = iu5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i3 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ju5 ju5Var2 = sVar.I;
                                                if (ju5Var2 != null) {
                                                    ju5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            hnf hnfVar = sVar.Z0;
                            if (hnfVar != null) {
                                hnfVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.W != null && (jt9Var2 = sVar.b0) != null && sVar.c0 != null && jt9Var2.a() && !sVar.t0) {
                            et9 et9Var = sVar.c0.a;
                            et9 et9Var2 = et9.a;
                            if (et9Var == et9Var2) {
                                et9Var2 = et9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                lnf lnfVar = sVar.U;
                                lnfVar.o = lnfVar.n;
                                lnfVar.p += 180.0f;
                                lnfVar.q = SystemClock.uptimeMillis();
                                lnfVar.invalidateSelf();
                                return;
                            }
                            zr9 zr9Var = sVar.W.l.v;
                            if (zr9Var != null) {
                                zr9Var.O0 = true;
                                zr9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            kt9 kt9Var = sVar.W;
                            kt9Var.getClass();
                            kt9.E();
                            if (!kt9Var.r()) {
                                if (kt9Var.u != et9Var2) {
                                    kt9Var.o.b("camera facing requested: " + kt9Var.u + " -> " + et9Var2 + ", state=" + dd8.B(kt9Var.l0));
                                    kt9Var.u = et9Var2;
                                    int i7 = kt9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = kt9Var.z;
                                        kt9Var.h();
                                        if (z7 && kt9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        kt9Var.A = z4;
                                        jr9 jr9Var = kt9Var.l;
                                        jr9Var.E = et9Var2;
                                        Handler handler = jr9Var.n;
                                        if (jr9Var.V && handler != null) {
                                            handler.post(new cj9(jr9Var, et9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        kt9Var.D = z5;
                                    }
                                    kt9Var.u();
                                    kt9Var.v();
                                }
                                lnf lnfVar2 = sVar.U;
                                lnfVar2.o = lnfVar2.n;
                                lnfVar2.p += 180.0f;
                                lnfVar2.q = SystemClock.uptimeMillis();
                                lnfVar2.invalidateSelf();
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
        this.N = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                jt9 jt9Var;
                int i3;
                jt9 jt9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (jt9Var = sVar.b0) != null && jt9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                iu5 iu5Var2 = sVar.J;
                                int width = iu5Var2.getWidth();
                                int height = iu5Var2.getHeight();
                                if (width > 0 && height > 0 && iu5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = iu5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i3 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ju5 ju5Var2 = sVar.I;
                                                if (ju5Var2 != null) {
                                                    ju5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            hnf hnfVar = sVar.Z0;
                            if (hnfVar != null) {
                                hnfVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.W != null && (jt9Var2 = sVar.b0) != null && sVar.c0 != null && jt9Var2.a() && !sVar.t0) {
                            et9 et9Var = sVar.c0.a;
                            et9 et9Var2 = et9.a;
                            if (et9Var == et9Var2) {
                                et9Var2 = et9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                lnf lnfVar = sVar.U;
                                lnfVar.o = lnfVar.n;
                                lnfVar.p += 180.0f;
                                lnfVar.q = SystemClock.uptimeMillis();
                                lnfVar.invalidateSelf();
                                return;
                            }
                            zr9 zr9Var = sVar.W.l.v;
                            if (zr9Var != null) {
                                zr9Var.O0 = true;
                                zr9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            kt9 kt9Var = sVar.W;
                            kt9Var.getClass();
                            kt9.E();
                            if (!kt9Var.r()) {
                                if (kt9Var.u != et9Var2) {
                                    kt9Var.o.b("camera facing requested: " + kt9Var.u + " -> " + et9Var2 + ", state=" + dd8.B(kt9Var.l0));
                                    kt9Var.u = et9Var2;
                                    int i7 = kt9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = kt9Var.z;
                                        kt9Var.h();
                                        if (z7 && kt9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        kt9Var.A = z4;
                                        jr9 jr9Var = kt9Var.l;
                                        jr9Var.E = et9Var2;
                                        Handler handler = jr9Var.n;
                                        if (jr9Var.V && handler != null) {
                                            handler.post(new cj9(jr9Var, et9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        kt9Var.D = z5;
                                    }
                                    kt9Var.u();
                                    kt9Var.v();
                                }
                                lnf lnfVar2 = sVar.U;
                                lnfVar2.o = lnfVar2.n;
                                lnfVar2.p += 180.0f;
                                lnfVar2.q = SystemClock.uptimeMillis();
                                lnfVar2.invalidateSelf();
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
        imageView2.setOnLongClickListener(new lu(this, (byte) 5));
        imageView2.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        nveVar.addView((View) imageView2, g2i.o(50, 50));
        nveVar.addView((View) imageView, g2i.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u8i.b(imageView2, 0.08f, 1.4f);
        u8i.b(imageView, 0.08f, 1.4f);
        hnf hnfVar = new hnf();
        this.Z0 = hnfVar;
        hnfVar.s = pm.M(22.0f);
        if (wueVar != null && wueVar.a()) {
            hnfVar.i = -3092272;
            hnfVar.j = -13853712;
            hnfVar.invalidateSelf();
        }
        j51 j51Var = new j51(context, (byte) 3);
        this.Y0 = j51Var;
        j51Var.setScaleType(scaleType);
        j51Var.setImageDrawable(hnfVar);
        j51Var.setContentDescription("Dual camera");
        L(false, false);
        j51Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                jt9 jt9Var;
                int i3;
                jt9 jt9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (jt9Var = sVar.b0) != null && jt9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                iu5 iu5Var2 = sVar.J;
                                int width = iu5Var2.getWidth();
                                int height = iu5Var2.getHeight();
                                if (width > 0 && height > 0 && iu5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = iu5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i3 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ju5 ju5Var2 = sVar.I;
                                                if (ju5Var2 != null) {
                                                    ju5Var2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            hnf hnfVar2 = sVar.Z0;
                            if (hnfVar2 != null) {
                                hnfVar2.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            return;
                        }
                        return;
                    case 1:
                        if (sVar.W != null && (jt9Var2 = sVar.b0) != null && sVar.c0 != null && jt9Var2.a() && !sVar.t0) {
                            et9 et9Var = sVar.c0.a;
                            et9 et9Var2 = et9.a;
                            if (et9Var == et9Var2) {
                                et9Var2 = et9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                lnf lnfVar = sVar.U;
                                lnfVar.o = lnfVar.n;
                                lnfVar.p += 180.0f;
                                lnfVar.q = SystemClock.uptimeMillis();
                                lnfVar.invalidateSelf();
                                return;
                            }
                            zr9 zr9Var = sVar.W.l.v;
                            if (zr9Var != null) {
                                zr9Var.O0 = true;
                                zr9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            kt9 kt9Var = sVar.W;
                            kt9Var.getClass();
                            kt9.E();
                            if (!kt9Var.r()) {
                                if (kt9Var.u != et9Var2) {
                                    kt9Var.o.b("camera facing requested: " + kt9Var.u + " -> " + et9Var2 + ", state=" + dd8.B(kt9Var.l0));
                                    kt9Var.u = et9Var2;
                                    int i7 = kt9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = kt9Var.z;
                                        kt9Var.h();
                                        if (z7 && kt9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        kt9Var.A = z4;
                                        jr9 jr9Var = kt9Var.l;
                                        jr9Var.E = et9Var2;
                                        Handler handler = jr9Var.n;
                                        if (jr9Var.V && handler != null) {
                                            handler.post(new cj9(jr9Var, et9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        kt9Var.D = z5;
                                    }
                                    kt9Var.u();
                                    kt9Var.v();
                                }
                                lnf lnfVar2 = sVar.U;
                                lnfVar2.o = lnfVar2.n;
                                lnfVar2.p += 180.0f;
                                lnfVar2.q = SystemClock.uptimeMillis();
                                lnfVar2.invalidateSelf();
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
        nveVar.addView(j51Var, g2i.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u8i.b(j51Var, 0.08f, 1.4f);
        onf onfVar = new onf(context);
        this.S1 = onfVar;
        if (wueVar != null && wueVar.a()) {
            onfVar.w = -3092272;
            onfVar.x = -855310;
        }
        int i3 = gg7.g1().getInt("vm_last_shape", 0);
        this.U1 = i3;
        onfVar.setSelected(i3);
        onfVar.setListener(new b93(this));
        addView(onfVar, g2i.e(166, 50, 51));
        lnf lnfVar = new lnf(1);
        this.U = lnfVar;
        lnfVar.t = true;
        imageView.setImageDrawable(lnfVar);
        lnf lnfVar2 = new lnf(0);
        this.V = lnfVar2;
        lnfVar2.a(true, false);
        imageView2.setImageDrawable(lnfVar2);
        c0();
        if (z && wueVar != null && !wueVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.O = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, g2i.e(48, 48, 17));
        iu5Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.au5.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        if (this.x0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.x0);
    }

    private long getCurrentDurationMs() {
        jt9 jt9Var;
        kt9 kt9Var = this.W;
        if (kt9Var != null && (jt9Var = this.b0) != null) {
            if (jt9Var.a == 3) {
                return kt9Var.o();
            }
            return jt9Var.b;
        }
        return 0L;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = pm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.r2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.r2 = attributes.preferredRefreshRate;
                }
                if (attributes.preferredRefreshRate != 60.0f) {
                    attributes.preferredRefreshRate = 60.0f;
                } else {
                    return;
                }
            } else if (Float.isNaN(f)) {
                return;
            } else {
                attributes.preferredRefreshRate = this.r2;
                this.r2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.M0) {
            return;
        }
        this.M0 = z;
        this.L0 = 0L;
        bu5 bu5Var = this.O0;
        if (z) {
            sh2.e().a(30, bu5Var);
        } else {
            sh2.e().h(bu5Var);
        }
        a(z);
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = pm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.J0;
            if (z) {
                if (Float.isNaN(f)) {
                    this.J0 = attributes.screenBrightness;
                }
                float f2 = attributes.screenBrightness;
                if (f2 < 0.0f) {
                    f2 = 0.5f;
                }
                t(1.0f, f2, Math.max(0.1f, this.I2));
            } else if (!Float.isNaN(f)) {
                float f3 = this.J0;
                this.J0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f3);
            }
        }
    }

    public void setShapeMorphByView(boolean z) {
        ju5 ju5Var = this.I;
        if (this.P1 != z) {
            this.P1 = z;
            if (z) {
                kt9 kt9Var = this.W;
                if (kt9Var != null) {
                    jr9 jr9Var = kt9Var.l;
                    jr9Var.u1 = true;
                    zr9 zr9Var = jr9Var.v;
                    if (zr9Var != null) {
                        zr9Var.a2 = true;
                    }
                }
            } else {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                kt9 kt9Var2 = this.W;
                if (kt9Var2 != null) {
                    jr9 jr9Var2 = kt9Var2.l;
                    jr9Var2.u1 = false;
                    zr9 zr9Var2 = jr9Var2.v;
                    if (zr9Var2 != null) {
                        zr9Var2.a2 = false;
                    }
                }
                if (ju5Var != null) {
                    ju5Var.postInvalidateDelayed(166L);
                }
            }
            if (ju5Var != null) {
                ju5Var.invalidate();
            }
        }
    }

    public void setShownShape(float[] fArr) {
        boolean z;
        boolean z2;
        ku5 ku5Var;
        boolean z3 = false;
        if (this.Z1 == null) {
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
        this.Z1 = fArr;
        if (z3 && (ku5Var = this.K) != null) {
            ku5Var.invalidateOutline();
        }
        ju5 ju5Var = this.I;
        if (ju5Var != null) {
            ju5Var.invalidate();
        }
        knf knfVar = this.h2;
        if (knfVar != null) {
            knfVar.setShape(fArr);
        }
        ms9 ms9Var = this.H;
        if (ms9Var != null) {
            ms9Var.setShapeRadii(fArr);
        }
        unf unfVar = this.d2;
        if (unfVar != null) {
            unfVar.setShape(fArr);
        }
    }

    public final boolean A() {
        kt9 kt9Var;
        if (this.f0 != null && this.g0 && (kt9Var = this.W) != null) {
            kt9.E();
            int i = kt9Var.l0;
            new jt9(i, kt9Var.N, kt9Var.O, kt9Var.t, kt9Var.E, kt9Var.D, kt9Var.z);
            if (i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B() {
        if (this.t0 && this.w0 && this.u0 && this.v0) {
            this.t0 = false;
            qe4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = pm.M(24.0f) + pm.m;
        int M2 = i2 - pm.M(250.0f);
        pu5 pu5Var = this.f;
        int[] iArr = this.T;
        boolean U = pu5Var.U(iArr);
        int i4 = 0;
        if (U) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (pm.M(44.0f) * 1.5f))) - pm.M(20.0f);
            i3 = (i5 - iArr[0]) - (pm.M(44.0f) / 2);
            i4 = (i6 - iArr[1]) - (pm.M(44.0f) / 2);
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M4 = M2 - pm.M(16.0f);
        int max = Math.max(pm.M(160.0f), Math.min(pm.M(370.0f), Math.min(i - pm.M(32.0f), M4 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M4 - max));
        if (U) {
            int M5 = (i4 - pm.M(16.0f)) - M;
            int min2 = Math.min(c50.z(32.0f, i, pm.M(370.0f)), Math.min(((i3 - pm.M(16.0f)) << 1) - i, M5));
            if (min2 > max) {
                min = qp8.h(M5, min2, 2, M);
                max = min2;
            }
        }
        this.X0 = min;
        return max;
    }

    public final void D(boolean z) {
        jt9 jt9Var;
        if (!this.R0 && (jt9Var = this.b0) != null && jt9Var.a == 5) {
            if (z) {
                this.S0 = true;
            } else {
                this.T0 = true;
            }
            if (this.S0 && this.T0) {
                this.R0 = true;
                this.I.invalidate();
            }
        }
    }

    public final void E() {
        jt9 jt9Var;
        kt9 kt9Var = this.W;
        if (kt9Var != null && (jt9Var = this.b0) != null) {
            int i = jt9Var.a;
            if (i == 3) {
                F();
            } else if (this.P0 && (i == 2 || i == 6)) {
                if (kt9Var.y()) {
                    H(2);
                }
            } else if (jt9Var.e) {
                kt9Var.w();
            }
        }
    }

    public final void F() {
        jt9 jt9Var;
        if (this.W != null && (jt9Var = this.b0) != null && jt9Var.a == 3) {
            H(2);
            this.W.x();
        }
    }

    public final void G() {
        int i;
        pu5 pu5Var = this.f;
        int[] iArr = this.T;
        boolean U = pu5Var.U(iArr);
        onf onfVar = this.S1;
        nve nveVar = this.L;
        if (!U) {
            nveVar.setTranslationX(pm.M(16.0f) - pm.M(3.0f));
            nveVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - pm.M(87.0f));
            onfVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - pm.M(25.0f);
        int M2 = pm.M(16.0f);
        float M3 = M2 - pm.M(3.0f);
        this.T1 = M3;
        if (onfVar.h) {
            i = -(pm.M(160.0f) - pm.M(44.0f));
        } else {
            i = 0;
        }
        nveVar.setTranslationX(M3 + i);
        nveVar.setTranslationY(M);
        int M4 = (i2 - iArr[0]) - pm.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < nveVar.getChildCount(); i5++) {
            if (nveVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(pm.M(12.0f), ((M4 - M2) - (pm.M(44.0f) * i6)) / Math.max(1, i6));
        onfVar.setTranslationX(pm.M(3.0f) + ((M4 - max) - onfVar.getLayoutParams().width));
        onfVar.setTranslationY(nveVar.getTranslationY());
        for (int i7 = 1; i7 < nveVar.getChildCount(); i7++) {
            View childAt = nveVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - pm.M(6.0f)) {
                layoutParams.leftMargin = max - pm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.m0 && i == 2) {
            return;
        }
        this.m0 = true;
        ws7.f(this.n).k(ws7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        boolean z;
        if (this.W != null) {
            float max = Math.max(0.0f, this.d1);
            byte b = this.c1;
            float b2 = e8i.b(0.3f, b);
            float c = e8i.c(0.3f, b);
            float A = of4.A(this.f1, b2, max, b2);
            float A2 = of4.A(this.g1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            int i = 0;
            if (max <= 0.001f && this.j1 <= 0.001f) {
                z = false;
            } else {
                z = true;
            }
            if (z && !this.I1) {
                this.R1 = SystemClock.uptimeMillis() + 150;
                ju5 ju5Var = this.I;
                if (ju5Var != null) {
                    ju5Var.postInvalidateDelayed(166L);
                }
            }
            this.I1 = z;
            kt9 kt9Var = this.W;
            float f2 = this.j1;
            zr9 zr9Var = kt9Var.l.v;
            if (zr9Var != null) {
                zr9Var.m0 = A;
                zr9Var.n0 = A2;
                zr9Var.o0 = f;
                zr9Var.p0 = 1.0f;
                zr9Var.q0 = f2;
                zr9Var.l0 = z;
                if (z && (A != zr9Var.V1 || A2 != zr9Var.W1 || f != zr9Var.X1)) {
                    zr9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                zr9Var.V1 = A;
                zr9Var.W1 = A2;
                zr9Var.X1 = f;
                Handler handler = zr9Var.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || zr9Var.Y1 > SystemClock.uptimeMillis()) && !zr9Var.D1)) {
                    zr9Var.D1 = true;
                    handler.post(zr9Var.K1);
                }
            }
            kt9 kt9Var2 = this.W;
            boolean z2 = this.a1;
            boolean z3 = this.b1;
            or9 or9Var = kt9Var2.m;
            if (z3) {
                i = 2;
            }
            or9Var.b = (z2 ? 1 : 0) | i;
            this.W.m.c = this.c1;
            kt9 kt9Var3 = this.W;
            boolean z4 = this.k1;
            float f3 = this.f1;
            float f4 = this.g1;
            kt9Var3.m.e = f3;
            kt9Var3.m.f = f4;
            kt9Var3.m.d = z4;
            this.M1 = A;
            this.N1 = A2;
            this.O1 = f;
            ju5 ju5Var2 = this.I;
            if (ju5Var2 != null) {
                ju5Var2.invalidate();
            }
        }
    }

    public final void K(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.W != null && this.b0 != null) {
            if (i == 3) {
                F();
            } else if ((i == 1 || i == 4) && this.f0 == null) {
                long currentDurationMs = getCurrentDurationMs();
                if (currentDurationMs < 800) {
                    ws7.f(this.n).k(ws7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.b0.a == 3) {
                    H(5);
                }
                this.f0 = new mu5(i2, i3, j, j2, z);
                this.y2 = true;
                this.x2 = false;
                this.d2.setShown(false);
                nve nveVar = this.L;
                nveVar.animate().cancel();
                for (int i4 = 0; i4 < nveVar.getChildCount(); i4++) {
                    View childAt = nveVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(t43.h).start();
                }
                onf onfVar = this.S1;
                onfVar.setOpen(false);
                onfVar.animate().cancel();
                ViewPropertyAnimator duration = onfVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nveVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(t43Var);
                ofFloat.start();
                r();
            }
        }
    }

    public final void L(boolean z, boolean z2) {
        int i;
        float f;
        boolean z3 = false;
        if (!this.w && !y()) {
            i = 0;
        } else {
            i = 8;
        }
        j51 j51Var = this.Y0;
        j51Var.setVisibility(i);
        j51Var.setEnabled(z);
        j51Var.setClickable(z);
        j51Var.animate().cancel();
        float f2 = 0.0f;
        if (this.x2 && this.B2 > 0.0f) {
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
            j51Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(t43.g).start();
            return;
        }
        j51Var.setAlpha(f4);
        j51Var.setScaleX(f3);
        j51Var.setScaleY(f3);
    }

    public final void M(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        t43 t43Var;
        float f2;
        TimeInterpolator timeInterpolator;
        float f3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.B2 != f) {
            this.B2 = f;
            if (this.x2) {
                nve nveVar = this.L;
                int childCount = nveVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = nveVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    j51 j51Var = this.Y0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != j51Var || j51Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != j51Var || j51Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                            timeInterpolator = T2;
                        } else {
                            timeInterpolator = t43.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                onf onfVar = this.S1;
                if (onfVar.getVisibility() == 0) {
                    onfVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = onfVar.animate().alpha(nveVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            t43Var = t43.g;
                        } else {
                            t43Var = t43.h;
                        }
                        duration2.setInterpolator(t43Var).start();
                        return;
                    }
                    onfVar.setAlpha(nveVar.getAlpha() * f);
                }
            }
        }
    }

    public final boolean N() {
        if (!this.a1 && this.d1 <= 0.001f) {
            return true;
        }
        return false;
    }

    public final void O() {
        boolean z;
        setDisplayRate(true);
        g0(true);
        int i = 8;
        if (this.W != null) {
            if (this.J1) {
                this.K1++;
                knf knfVar = this.h2;
                if (knfVar != null) {
                    knfVar.Q = false;
                    knfVar.S = null;
                    knfVar.W = null;
                    knfVar.a0 = null;
                    knfVar.b();
                    knfVar.setVisibility(8);
                }
                AnimatorSet animatorSet = this.i0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.i0.cancel();
                }
                v();
                if (this.W != null) {
                    return;
                }
            } else {
                return;
            }
        }
        this.J1 = false;
        this.q0 = 0;
        this.l2 = false;
        this.o2 = Float.NaN;
        setVisibility(0);
        this.H.getPaint().setAlpha(255);
        this.o0 = false;
        this.n0 = false;
        this.f0 = null;
        this.g0 = false;
        this.l0 = false;
        this.m0 = false;
        this.A0 = 0L;
        this.H.setProgress(0.0f);
        ku5 ku5Var = this.K;
        if (!this.s0) {
            if (this.z0 == null) {
                try {
                    this.z0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.z0;
            if (bitmap != null) {
                ku5Var.setImageBitmap(bitmap);
            } else {
                ku5Var.setImageResource(2131231501);
            }
            this.s0 = true;
            ku5Var.animate().cancel();
            ku5Var.setAlpha(1.0f);
            ku5Var.invalidate();
        }
        if (!this.s && gg7.w1(this.n).r4.N0.f) {
            z = false;
        } else {
            z = true;
        }
        this.w = z;
        this.d0 = new ere(this.n, this.s);
        this.a0 = (it9) vqg.b.a();
        ct9 ct9Var = new ct9(getContext(), this.J);
        ct9Var.c = le4.B(4);
        ct9Var.d = (et9) vqg.g.a();
        ct9Var.e = this.a0;
        ct9Var.h = vqg.e.a();
        ct9Var.f = (ft9) vqg.c.a();
        ct9Var.g = (gt9) vqg.d.a();
        ct9Var.i = vqg.f.a();
        ct9Var.j = this.s;
        ct9Var.k = !this.w;
        lh3 lh3Var = this.C2;
        ct9Var.l = lh3Var;
        ere ereVar = this.d0;
        ct9Var.m = ereVar;
        ct9Var.n = new cu5(this);
        if (ct9Var.d != null) {
            if (ct9Var.e != null) {
                if (ct9Var.h > 0) {
                    if (ct9Var.f != null) {
                        if (ct9Var.g != null) {
                            if (lh3Var != null) {
                                if (ereVar != null) {
                                    this.W = new kt9(ct9Var);
                                    MediaController.x().W(true);
                                    kt9 kt9Var = this.W;
                                    kt9Var.getClass();
                                    kt9.E();
                                    kv4 kv4Var = kt9.n0;
                                    if (kv4Var != null) {
                                        kv4Var.run();
                                    }
                                    if (kt9Var.l0 == 1) {
                                        try {
                                            kt9Var.o.b("start requested");
                                            kt9Var.e(true);
                                            kt9Var.F(2);
                                            kt9Var.l.a0(kt9Var.c0, 0L, kt9Var.u);
                                        } catch (Exception e) {
                                            kt9Var.l(e);
                                        }
                                    }
                                    this.y.setRotation(0.0f);
                                    this.y.setTranslationZ(0.0f);
                                    this.y.setTranslationX(0.0f);
                                    this.y.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    hnf hnfVar = this.Z0;
                                    this.a1 = false;
                                    this.b1 = false;
                                    this.j1 = 0.0f;
                                    this.e1 = 0.0f;
                                    this.d1 = 0.0f;
                                    this.u1 = 0L;
                                    Bitmap bitmap2 = this.w1;
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                        this.w1 = null;
                                        this.H1.setShader(null);
                                    }
                                    this.S2 = -1;
                                    this.c1 = (byte) 0;
                                    this.f1 = e8i.b(0.44f, 0);
                                    this.g1 = e8i.c(0.44f, 0);
                                    this.i1 = 0.0f;
                                    this.h1 = 0.0f;
                                    this.l1 = false;
                                    this.k1 = false;
                                    if (hnfVar != null) {
                                        hnfVar.a(false);
                                        hnfVar.b(0);
                                    }
                                    if (this.Y0 != null) {
                                        L(false, false);
                                    }
                                    this.e2 = 1.0f;
                                    this.d2.setShown(false);
                                    this.d2.setRatio(1.0f);
                                    if (this.w) {
                                        this.U1 = 0;
                                    }
                                    this.W.m.a = this.U1;
                                    onf onfVar = this.S1;
                                    if (!this.w) {
                                        i = 0;
                                    }
                                    onfVar.setVisibility(i);
                                    this.S1.setOpen(false);
                                    this.S1.setSelected(this.U1);
                                    this.S1.animate().cancel();
                                    this.S1.setAlpha(1.0f);
                                    this.S1.setScaleX(1.0f);
                                    this.S1.setScaleY(1.0f);
                                    this.P1 = false;
                                    this.Q1 = 0L;
                                    int i2 = this.U1;
                                    if (i2 != 0) {
                                        float[] fArr = nt9.c[i2];
                                        float[] fArr2 = this.V1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.W1, 0.0f);
                                        this.Y1 = true;
                                        kt9 kt9Var2 = this.W;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        jr9 jr9Var = kt9Var2.l;
                                        jr9Var.t1 = fArr3;
                                        zr9 zr9Var = jr9Var.v;
                                        if (zr9Var != null) {
                                            zr9Var.j0 = fArr3;
                                        }
                                        setShownShape((float[]) fArr.clone());
                                        setShapeMorphByView(N());
                                    } else {
                                        setShownShape(null);
                                        Arrays.fill(this.V1, 1.0f);
                                        Arrays.fill(this.W1, 0.0f);
                                        this.Y1 = true;
                                    }
                                    G();
                                    this.x2 = true;
                                    this.y2 = false;
                                    for (int i3 = 0; i3 < this.L.getChildCount(); i3++) {
                                        View childAt = this.L.getChildAt(i3);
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
                                    this.B2 = 1.0f;
                                    M(false, false);
                                    Q(true);
                                    return;
                                }
                                une.b("Output listener is required");
                                return;
                            }
                            une.b("Session listener is required");
                            return;
                        }
                        une.b("Frame rate is required");
                        return;
                    }
                    une.b("Camera resolution is required");
                    return;
                }
                une.b("Video bitrate is required");
                return;
            }
            une.b("Output resolution is required");
            return;
        }
        une.b("Initial camera is required");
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
        if (!z && this.m2) {
            postDelayed(new eu5(this, this.K1, (byte) 0), 260L);
        } else {
            ou5 ou5Var = this.a;
            if (ou5Var != null) {
                ((xl1) ou5Var).b.Md.a(z, true);
            }
        }
        AnimatorSet animatorSet = this.i0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.i0.cancel();
        }
        MediaController.x().n0(z);
        if (R(z)) {
            return;
        }
        lu5 lu5Var = this.y;
        if (z && !this.p0) {
            lu5Var.setTranslationX(0.0f);
            this.C0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.p0 = z;
        View view = this.x;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.A0) > 300) {
            f = pm.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new du5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        nve nveVar = this.L;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nveVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lu5Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lu5Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(lu5Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(lu5Var, View.TRANSLATION_X, f);
        if (this.n0 && z) {
            f8 = 1.0f;
        } else {
            f8 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.O, property, f8), ofFloat);
        this.i0.setDuration(180L);
        this.i0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.i0.addListener(new gu5(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.w2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.z2 = 1.0f;
            ms9 ms9Var = this.H;
            ms9Var.setArcFade(1.0f);
            ms9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.v2 = ofFloat7;
            ofFloat7.addUpdateListener(new du5(this, (byte) 0));
            this.v2.setStartDelay(140L);
            this.v2.setDuration(380L);
            this.v2.setInterpolator(t43.h);
            this.v2.start();
            setTranslationX(0.0f);
        }
        this.i0.start();
    }

    public final boolean R(boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.R(boolean):boolean");
    }

    public final void S() {
        if (!this.I0) {
            return;
        }
        this.I0 = false;
        ws7.e().k(ws7.m1, 512);
    }

    public final void T() {
        this.q1 = 0L;
        if (this.s1) {
            return;
        }
        this.s1 = true;
        postOnAnimation(this.t1);
    }

    public final void U() {
        float f;
        et9 et9Var;
        boolean z = this.b1;
        this.b1 = !z;
        kt9 kt9Var = this.W;
        if (kt9Var != null) {
            dt9 dt9Var = this.c0;
            et9 et9Var2 = null;
            if (dt9Var != null) {
                et9Var = dt9Var.b;
            } else {
                et9Var = null;
            }
            if (!z && et9Var != null && et9Var == (et9Var2 = et9.a)) {
                et9Var2 = et9.b;
            }
            kt9.E();
            if (kt9Var.B != et9Var2) {
                kt9Var.B = et9Var2;
                if (kt9Var.v != null) {
                    kt9Var.I();
                    kt9Var.u();
                    if (kt9Var.z && kt9Var.l0 == 3 && !kt9Var.D) {
                        if (kt9Var.m0 == 1) {
                            kt9Var.z = false;
                        }
                        kt9Var.a();
                        kt9Var.v();
                    }
                }
            }
        }
        this.v1 = this.j1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.u1 = currentAnimationTimeMillis;
        kt9 kt9Var2 = this.W;
        if (kt9Var2 != null) {
            float f2 = this.v1;
            if (this.b1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            zr9 zr9Var = kt9Var2.l.v;
            if (zr9Var != null) {
                zr9Var.N1 = f2;
                zr9Var.O1 = f;
                zr9Var.M1 = currentAnimationTimeMillis;
                Handler handler = zr9Var.E;
                if (handler != null && !zr9Var.D1) {
                    zr9Var.D1 = true;
                    handler.post(zr9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        int i;
        ju5 ju5Var = this.I;
        if (ju5Var != null) {
            kt9 kt9Var = this.W;
            int i2 = 0;
            if (kt9Var != null && kt9Var.q()) {
                i = 1;
            } else {
                i = 0;
            }
            if (u()) {
                i2 = 2;
            }
            int i3 = i | i2;
            if (i3 != this.S2) {
                this.S2 = i3;
                ju5Var.invalidate();
            }
        }
    }

    public final void W() {
        boolean z;
        if (this.X1) {
            return;
        }
        if (this.Z1 != null && N()) {
            z = true;
        } else {
            z = false;
        }
        setShapeMorphByView(z);
    }

    public final boolean X() {
        jt9 jt9Var = this.b0;
        if (jt9Var != null) {
            int i = jt9Var.a;
            if (i != 5 || !this.R0) {
                if (this.P0) {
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
        jt9 jt9Var;
        kt9 kt9Var = this.W;
        if (kt9Var != null && (jt9Var = this.b0) != null && this.c0 != null) {
            boolean z = !jt9Var.g;
            kt9.E();
            if (kt9Var.l0 == 3 && !kt9Var.D && kt9Var.m0 != 1) {
                kt9Var.z = z;
                kt9Var.a();
                kt9Var.v();
                c0();
            }
        }
    }

    public final void Z() {
        jt9 jt9Var;
        int min;
        Bitmap bitmap;
        kt9 kt9Var;
        xr1 xr1Var;
        kt9 kt9Var2 = this.W;
        if (kt9Var2 != null && (jt9Var = this.b0) != null) {
            int i = jt9Var.a;
            if (i == 3) {
                F();
            } else if (this.P0 && (i == 2 || i == 6)) {
                if (kt9Var2.y()) {
                    H(2);
                }
            } else if (i == 5) {
                if (this.J.isAvailable()) {
                    try {
                        min = Math.min(this.J.getWidth(), pm.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.J.getBitmap(min, min);
                        kt9Var = this.W;
                        kt9Var.getClass();
                        kt9.E();
                        if (kt9Var.l0 != 5 && kt9Var.T - kt9Var.S < kt9Var.t) {
                            kt9Var.Y++;
                            kt9Var.I = false;
                            kt9Var.o.b("resume requested: trim=" + kt9Var.S + ".." + kt9Var.T + ", sourceDurationMs=" + kt9Var.N);
                            kt9Var.B();
                            kt9Var.F(6);
                            kt9Var.j.execute(new sd7(kt9Var, kt9Var.s(), kt9Var.c0, kt9Var.b0, kt9Var.d0, (byte) 18));
                            if (bitmap != null) {
                                this.K.animate().cancel();
                                this.K.setImageBitmap(bitmap);
                                this.K.setAlpha(1.0f);
                                this.Q0 = true;
                            }
                            this.e0 = null;
                            this.m0 = false;
                            this.P0 = true;
                            ws7.f(this.n).k(ws7.r2, new Object[0]);
                            a(true);
                            long j = this.b0.b;
                            ru5 ru5Var = this.c;
                            if (ru5Var != null && (xr1Var = ((dq1) ru5Var).b.e0) != null && xr1Var.b2) {
                                xr1Var.a2 = j;
                                ez1 ez1Var = xr1Var.c1;
                                if (ez1Var != null && ez1Var.r) {
                                    ez1Var.h = j;
                                    ez1Var.invalidate();
                                }
                                az1 az1Var = xr1Var.d2;
                                if (az1Var != null && az1Var.f) {
                                    if (!az1Var.e) {
                                        long j2 = az1Var.h;
                                        if (j2 >= 0) {
                                            if (!az1Var.c) {
                                                az1Var.a = az1.a(Math.max(0L, j - j2));
                                            }
                                            az1Var.invalidate();
                                        }
                                    }
                                    az1Var.h = j;
                                    az1Var.a = 1.0f;
                                    az1Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = xr1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                }
                                n nVar = xr1Var.U7;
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
                kt9Var = this.W;
                kt9Var.getClass();
                kt9.E();
                if (kt9Var.l0 != 5) {
                }
            }
        }
    }

    public final void a0() {
        boolean z;
        dt9 dt9Var;
        jt9 jt9Var = this.b0;
        boolean z2 = false;
        if (jt9Var != null && jt9Var.a() && !this.t0) {
            z = true;
        } else {
            z = false;
        }
        this.M.setEnabled(z);
        if (z && (dt9Var = this.c0) != null && dt9Var.c != 1) {
            z2 = true;
        }
        this.N.setEnabled(z2);
        c0();
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.b0():void");
    }

    public final void c0() {
        boolean z;
        boolean z2;
        float f;
        jt9 jt9Var = this.b0;
        if (jt9Var != null && jt9Var.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.D2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        vm4 vm4Var = this.N;
        if (z2 != z) {
            if (this.F2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.F2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.F2.setColor(-419441142);
                vm4Var.setForeground(new sd(this));
            }
            ValueAnimator valueAnimator = this.E2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.D2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.E2 = ofFloat;
            ofFloat.addUpdateListener(new du5(this, (byte) 2));
            this.E2.setDuration(220L);
            this.E2.setInterpolator(t43.h);
            this.E2.start();
        }
        lnf lnfVar = this.V;
        lnfVar.a(!z, true);
        if (vm4Var.getDrawable() != lnfVar) {
            vm4Var.setImageDrawable(lnfVar);
        }
    }

    public final void d0() {
        xr1 xr1Var;
        jt9 jt9Var = this.b0;
        if (jt9Var != null) {
            long j = jt9Var.d;
            if (jt9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + jt9Var.b) - jt9Var.c);
                this.A0 = min;
                this.H.setProgress(((float) min) / ((float) j));
                if (this.B2 < 1.0f && this.f.z()) {
                    M(true, true);
                }
                ru5 ru5Var = this.c;
                if (ru5Var != null && (xr1Var = ((dq1) ru5Var).b.e0) != null && xr1Var.b2) {
                    xr1Var.a2 = min;
                    ez1 ez1Var = xr1Var.c1;
                    if (ez1Var != null && ez1Var.r) {
                        ez1Var.h = min;
                        ez1Var.invalidate();
                    }
                    az1 az1Var = xr1Var.d2;
                    if (az1Var != null && az1Var.f) {
                        if (!az1Var.e) {
                            long j2 = az1Var.h;
                            if (j2 >= 0) {
                                if (!az1Var.c) {
                                    az1Var.a = az1.a(Math.max(0L, min - j2));
                                }
                                az1Var.invalidate();
                            }
                        }
                        az1Var.h = min;
                        az1Var.a = 1.0f;
                        az1Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = xr1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = xr1Var.U7;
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
            onf onfVar = this.S1;
            if (onfVar.h) {
                Rect rect = this.W0;
                onfVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (onfVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) onfVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (onfVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) onfVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    onfVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    nve nveVar = this.L;
                    if (nveVar != null && nveVar.getVisibility() == 0 && nveVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - nveVar.getLeft()) - nveVar.getTranslationX();
                        float top2 = (y2 - nveVar.getTop()) - nveVar.getTranslationY();
                        for (int i = 0; i < nveVar.getChildCount(); i++) {
                            View childAt = nveVar.getChildAt(i);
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
                    this.V0 = true;
                    return true;
                }
            }
        }
        if (this.V0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            this.V0 = false;
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(int i) {
        boolean z;
        float f;
        long j;
        float f2;
        nve nveVar;
        float f3;
        float f4;
        float f5;
        float f6;
        kt9 kt9Var;
        Bitmap bitmap;
        if (i != 1 && i != 2 && i != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!this.y2 && z != this.x2) {
            this.x2 = z;
            if (!z) {
                this.d2.setShown(false);
            }
            ValueAnimator valueAnimator = this.w2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.v2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f7 = this.z2;
            float f8 = 0.0f;
            float f9 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f);
            this.w2 = ofFloat;
            ofFloat.addUpdateListener(new du5(this, (byte) 5));
            ValueAnimator valueAnimator3 = this.w2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.w2.setInterpolator(t43.h);
            this.w2.start();
            pu5 pu5Var = this.f;
            if (!z && (bitmap = this.z0) != null && !bitmap.isRecycled()) {
                try {
                    pu5Var.u(Bitmap.createScaledBitmap(this.z0, pm.M(64.0f), pm.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (kt9Var = this.W) != null) {
                ArrayList n = kt9Var.n(Math.max(1L, getCurrentDurationMs()));
                if (!n.isEmpty()) {
                    pu5Var.a0(n);
                }
            }
            if (z) {
                f2 = this.B2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                nveVar = this.L;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= nveVar.getChildCount()) {
                    break;
                }
                View childAt = nveVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                j51 j51Var = this.Y0;
                if (childAt == j51Var && !j51Var.isEnabled()) {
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
                startDelay.setDuration(j3).setInterpolator(t43.h).start();
                i2++;
                f8 = 0.0f;
            }
            onf onfVar = this.S1;
            if (onfVar.getVisibility() == 0) {
                onfVar.setOpen(false);
                onfVar.animate().cancel();
                ViewPropertyAnimator animate2 = onfVar.animate();
                if (z) {
                    f3 = nveVar.getAlpha() * this.B2;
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
                startDelay2.setDuration(j2).setInterpolator(t43.h).start();
            }
        }
    }

    public final void f0() {
        this.y.setTranslationY(this.C0 + this.B0);
    }

    public final void g0(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.s2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                Activity parentActivity = this.f.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = pm.X(getContext());
                }
                if (parentActivity != null) {
                    if (z) {
                        this.t2 = 0.0f;
                        this.u2 = 0;
                        this.s2 = ej0.s(parentActivity.getWindow(), new ol3(this, (byte) 21));
                        return;
                    }
                    ej0.r(parentActivity.getWindow(), this.s2);
                    this.s2 = null;
                }
            }
        }
    }

    @Override
    public View getButtonsLayout() {
        return this.L;
    }

    @Override
    public qu5 getCameraContainer() {
        return this.y;
    }

    @Override
    public RectF getCameraRect() {
        iu5 iu5Var = this.J;
        int[] iArr = this.P;
        iu5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], iu5Var.getWidth() + i, iu5Var.getHeight() + iArr[1]);
    }

    @Override
    public View getMuteImageView() {
        return this.O;
    }

    @Override
    public Paint getPaint() {
        return this.H.getPaint();
    }

    @Override
    public TextureView getTextureView() {
        return this.J;
    }

    public final void i(float f) {
        long j;
        t43 t43Var;
        ValueAnimator valueAnimator = this.O2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J2, f);
        this.O2 = ofFloat;
        ofFloat.addUpdateListener(new du5(this, (byte) 1));
        ValueAnimator valueAnimator2 = this.O2;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0) {
            j = 380;
        } else {
            j = 300;
        }
        valueAnimator2.setDuration(j);
        ValueAnimator valueAnimator3 = this.O2;
        if (i > 0) {
            t43Var = t43.k;
        } else {
            t43Var = t43.h;
        }
        valueAnimator3.setInterpolator(t43Var);
        this.O2.start();
    }

    public final void j() {
        jt9 jt9Var;
        bmf bmfVar;
        if (this.W != null && (jt9Var = this.b0) != null && (bmfVar = this.e0) != null) {
            long j = jt9Var.b;
            long max = Math.max(0L, bmfVar.a);
            long j2 = this.e0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            kt9 kt9Var = this.W;
            kt9Var.getClass();
            kt9.E();
            if (kt9Var.l0 == 5) {
                long max2 = Math.max(0L, Math.min(kt9Var.N, max));
                long max3 = Math.max(max2, Math.min(kt9Var.N, j));
                if (max3 - max2 >= Math.min(800L, kt9Var.N)) {
                    kt9Var.S = max2;
                    kt9Var.T = max3;
                    e84 e84Var = kt9Var.e0;
                    if (e84Var != null) {
                        e84Var.l1(max2);
                    }
                    kt9Var.d.getClass();
                    kt9Var.v();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        iu5 iu5Var = this.J;
        if (iu5Var.getWidth() > 0 && iu5Var.getHeight() > 0) {
            Matrix matrix = this.Q;
            iu5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.R;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / iu5Var.getWidth();
                float height = bitmap.getHeight() / iu5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.S);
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
            kt9 kt9Var = this.W;
            if (kt9Var != null && kt9Var.b()) {
                this.J1 = true;
                this.m2 = z3;
                if (z && !z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.n2 = z2;
                if (z2) {
                    f = Math.min(0.0f, this.f.d());
                } else {
                    f = Float.NaN;
                }
                this.o2 = f;
                this.f0 = null;
                if (z) {
                    i = 0;
                } else {
                    i = 6;
                }
                H(i);
                ere ereVar = this.d0;
                if (ereVar != null) {
                    ereVar.d(true);
                }
                this.d0 = null;
                MediaController.x().W(false);
                Q(false);
            }
        }
    }

    public final void m() {
        if (!this.t0 && this.k0 == null) {
            return;
        }
        this.y0++;
        ValueAnimator valueAnimator = this.k0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.k0.cancel();
            this.k0 = null;
        }
        this.t0 = false;
        this.u0 = false;
        this.v0 = false;
        this.w0 = false;
    }

    public final void n(float f, int i) {
        jt9 jt9Var;
        if (this.W != null && (jt9Var = this.b0) != null && jt9Var.a == 5) {
            j();
            if (i == 0) {
                this.W.z();
            } else if (i == 1) {
                this.W.w();
            } else if (i == 2) {
                kt9 kt9Var = this.W;
                long j = f * ((float) this.b0.b);
                kt9Var.getClass();
                kt9.E();
                if (kt9Var.l0 == 5 && kt9Var.e0 != null) {
                    long j2 = kt9Var.S;
                    kt9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, kt9Var.T - 1), j)));
                    kt9Var.d.getClass();
                }
            }
        }
    }

    public final bmf o(File file, long j, x80 x80Var) {
        long j2;
        byte b;
        short s;
        gt9 gt9Var;
        bmf bmfVar = new bmf();
        bmfVar.a = -1L;
        bmfVar.b = -1L;
        bmfVar.r = j;
        if (x80Var == null) {
            j2 = file.length();
        } else {
            j2 = x80Var.a;
        }
        bmfVar.q = Math.max(1L, j2);
        bmfVar.s = true;
        kt9 kt9Var = this.W;
        if (kt9Var != null && (gt9Var = kt9Var.x) != null) {
            b = gt9Var.a;
        } else {
            b = 30;
        }
        bmfVar.n = b;
        it9 it9Var = this.a0;
        if (it9Var == null) {
            s = 480;
        } else {
            s = it9Var.a;
        }
        bmfVar.h = s;
        bmfVar.k = s;
        bmfVar.i = s;
        bmfVar.l = s;
        bmfVar.o = file.getAbsolutePath();
        if (x80Var != null) {
            bmfVar.x = (k1c) x80Var.b;
            bmfVar.y = (f1c) x80Var.c;
            bmfVar.z = (byte[]) x80Var.d;
            bmfVar.A = (byte[]) x80Var.e;
        }
        return bmfVar;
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
        this.P2.layout(0, 0, i3 - i, i4 - i2);
        G();
        if (this.k2) {
            this.k2 = false;
            post(new bu5(this, (byte) 0));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean U = this.f.U(this.T);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.X0;
        if (this.W == null) {
            this.q0 = 0;
        } else {
            int i4 = this.q0;
            if (i4 > 0) {
                i3 = this.r0;
                C = i4;
            } else if (U) {
                this.q0 = C;
                this.r0 = i3;
            }
        }
        int M = pm.M(32.0f);
        lu5 lu5Var = this.y;
        ((FrameLayout.LayoutParams) lu5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.O;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - pm.M(24.0f);
        if (this.K0 != C) {
            this.K0 = C;
            int i5 = C + (M << 1);
            lu5Var.getLayoutParams().width = i5;
            lu5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        jt9 jt9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.W != null && (jt9Var = this.b0) != null && jt9Var.a() && !this.a1 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.U0 = z;
        }
        if (this.U0) {
            int pointerCount = motionEvent.getPointerCount();
            unf unfVar = this.d2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                unfVar.d(obtain);
                obtain.recycle();
                this.U0 = false;
                return true;
            }
            if (actionMasked == 1 && (!unfVar.K || !unfVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                unfVar.d(obtain2);
                obtain2.recycle();
            } else {
                unfVar.d(motionEvent);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.U0 = false;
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
        float[] fArr = this.Z1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        nt9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = pm.X(getContext());
        if (X != null) {
            X.getWindow().clearFlags(128);
        }
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.W != null && A()) {
            this.h0 = true;
            this.W.A();
        } else {
            kt9 kt9Var = this.W;
            if (kt9Var != null) {
                kt9Var.A();
                this.W = null;
            }
        }
        ere ereVar = this.d0;
        if (ereVar != null && !this.h0) {
            ereVar.d(!this.o0);
            this.d0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        jt9 jt9Var;
        boolean z;
        int i;
        if (this.f0 != null && !this.g0 && this.W != null && (jt9Var = this.b0) != null) {
            int i2 = jt9Var.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            kt9 kt9Var = this.W;
            boolean z2 = this.n0;
            boolean z3 = !z2;
            kt9Var.getClass();
            kt9.E();
            int i3 = kt9Var.l0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                kt9Var.o.b("finish requested: state=" + dd8.B(kt9Var.l0) + ", includeAudio=" + z3 + ", durationMs=" + kt9Var.o() + ", trim=" + kt9Var.S + ".." + kt9Var.T);
                kt9Var.G = z3;
                if (kt9Var.l0 == 3) {
                    kt9Var.N = kt9Var.o();
                    kt9Var.F = true;
                    kt9Var.h();
                    kt9Var.i.removeCallbacks(kt9Var.f0);
                    kt9Var.F(7);
                    boolean b0 = kt9Var.l.b0();
                    kt9Var.J = b0;
                    if (!b0) {
                        kt9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    kt9Var.C();
                    kt9Var.F(7);
                    if (!kt9Var.s() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (kt9Var.s()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    kt9Var.j.execute(new vp7(kt9Var, kt9Var.c0, z, kt9Var.d0, z3, i, kt9Var.b0));
                }
                z4 = true;
            }
            this.g0 = z4;
        }
    }

    public final void s() {
        if (this.H0) {
            unf unfVar = this.d2;
            snf snfVar = unfVar.M;
            if (unfVar.x) {
                unfVar.x = false;
                unfVar.removeCallbacks(snfVar);
                unfVar.postDelayed(snfVar, 2000L);
                unfVar.invalidate();
            }
            this.H0 = false;
            this.F0 = -1;
            this.G0 = -1;
            if (this.W == null) {
                return;
            }
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.j0 = ofFloat;
            ofFloat.setDuration(350L);
            this.j0.addUpdateListener(new du5(this, (byte) 3));
            this.j0.start();
        }
    }

    @Override
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override
    public void setIsMessageTransition(boolean z) {
        this.y.getClass();
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        nve nveVar = this.L;
        nveVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(nveVar);
        lu5 lu5Var = this.y;
        lu5Var.setAlpha(0.0f);
        lu5Var.setScaleX(0.1f);
        lu5Var.setScaleY(0.1f);
        lu5Var.setTranslationX(0.0f);
        ImageView imageView = this.O;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.H.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.R2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.P2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R2 = ofFloat;
        ofFloat.addUpdateListener(new in(this, alpha, f, f3, f2, (byte) 3));
        this.R2.setDuration(250L);
        this.R2.setInterpolator(t43.h);
        this.R2.start();
    }

    public final boolean u() {
        kt9 kt9Var;
        zr9 zr9Var;
        if (this.d1 > 0.001f || this.j1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.R1 || ((kt9Var = this.W) != null && (zr9Var = kt9Var.l.v) != null && zr9Var.J1)) && !this.P1 && uptimeMillis >= this.Q1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        q();
        lu5 lu5Var = this.y;
        lu5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        lu5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.s0) {
            return;
        }
        this.s0 = false;
        ku5 ku5Var = this.K;
        ku5Var.invalidate();
        ku5Var.animate().cancel();
        ku5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(t43.j).start();
    }

    public final void x(boolean z) {
        if (!this.Q0) {
            return;
        }
        this.Q0 = false;
        ku5 ku5Var = this.K;
        ku5Var.animate().cancel();
        if (z) {
            ku5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(t43.j).start();
        } else {
            ku5Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        if (!jr9.G(getContext())) {
            kt9 kt9Var = this.W;
            if (kt9Var != null) {
                jr9 jr9Var = kt9Var.l;
                int i = jr9Var.s1;
                if (!jr9Var.m0 || jr9Var.o0) {
                    if (i == 0 || i > jr9Var.e) {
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
        jt9 jt9Var = this.b0;
        if (jt9Var != null) {
            int i = jt9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
