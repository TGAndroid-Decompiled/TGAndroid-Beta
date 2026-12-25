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
public final class s extends v36 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final mo4 B2;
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
    public k36 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final me H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final l36 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final m36 J;
    public int J0;
    public int J1;
    public float J2;
    public final r7c K;
    public long K0;
    private final Path K1;
    public float K2;
    public final jt4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final jt4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final e36 N0;
    public float N1;
    public ValueAnimator N2;
    public final int[] O;
    public boolean O0;
    public boolean O1;
    public final View O2;
    public final Matrix P;
    public boolean P0;
    public long P1;
    public ho0 P2;
    public final float[] Q;
    public boolean Q0;
    public long Q1;
    public ValueAnimator Q2;
    public final Paint R;
    public boolean R0;
    public final n0d R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final k0d T;
    public boolean T0;
    public int T1;
    public final k0d U;
    public boolean U0;
    public final float[] U1;
    public f6a V;
    public final Rect V0;
    public final float[] V1;
    public d6a W;
    public int W0;
    public boolean W1;
    public final b71 X0;
    public boolean X1;
    public final g0d Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public e6a a0;
    public boolean a1;
    public long a2;
    public x5a b0;
    public byte b1;
    public final i36 b2;
    public j3c c0;
    public float c1;
    public final t0d c2;
    public bzc d0;
    public float d1;
    public float d2;
    public o36 e0;
    public float e1;
    public ValueAnimator e2;
    public final r36 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final j0d g2;
    public final z6c h;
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
    public p36 r2;
    public final boolean s;
    public boolean s0;
    public final i36 s1;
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
    public final n36 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final h5a y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, r36 r36Var, z6c z6cVar, boolean z) {
        super(context);
        boolean z2;
        this.n = yuc.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        this.N0 = new e36(this, (byte) 1);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new i36(this, (byte) 1);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        this.b2 = new i36(this, (byte) 0);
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
        this.B2 = new mo4(this, (byte) 11);
        this.H2 = cq7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = r36Var;
        this.h = z6cVar;
        this.r = r36Var.getClassGuid();
        this.s = r36Var.B();
        this.w = r36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, eff.e(-1, -1, 119));
        n36 n36Var = new n36(this, context);
        this.x = n36Var;
        h5a h5aVar = new h5a(context);
        this.y = h5aVar;
        me meVar = new me((byte) 28, context, this);
        this.H = meVar;
        l36 l36Var = new l36((byte) 0, context, this);
        l36Var.setOpaque(false);
        l36Var.setClickable(true);
        l36Var.setCameraDistance(cn.M(8000.0f));
        this.I = l36Var;
        meVar.addView(l36Var, eff.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        m36 m36Var = new m36(this, context, paint);
        this.J = m36Var;
        m36Var.setOutlineProvider(new bo0(this, (byte) 6));
        m36Var.setClipToOutline(true);
        meVar.addView(m36Var, eff.e(-1, -1, 119));
        t0d t0dVar = new t0d(context);
        this.c2 = t0dVar;
        t0dVar.setListener(new f36(this));
        meVar.addView(t0dVar, eff.e(-1, -1, 119));
        h5aVar.addView(meVar, eff.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        h5aVar.setArcInset(cn.M(32.0f));
        if (z6cVar != null && z6cVar.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        h5aVar.setDayTheme(z2);
        n36Var.addView(h5aVar, eff.e(-1, -1, 119));
        int i = cn.v;
        addView(n36Var, new FrameLayout.LayoutParams(i, i, 49));
        j0d j0dVar = new j0d(context);
        this.g2 = j0dVar;
        j0dVar.a = new v44(this, r36Var, (byte) 11);
        addView(j0dVar, eff.e(-1, -1, 119));
        r7c r7cVar = new r7c((byte) 8, context, this);
        this.K = r7cVar;
        r7cVar.setOrientation(0);
        r7cVar.setClipChildren(false);
        r7cVar.setClipToPadding(false);
        addView(r7cVar, eff.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(uo6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                e6a e6aVar;
                int i2;
                e6a e6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e6aVar = sVar.a0) != null && e6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                l36 l36Var2 = sVar.I;
                                int width = l36Var2.getWidth();
                                int height = l36Var2.getHeight();
                                if (width > 0 && height > 0 && l36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = l36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            g0d g0dVar = sVar.Y0;
                            if (g0dVar != null) {
                                g0dVar.a(sVar.Z0);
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
                        if (sVar.V != null && (e6aVar2 = sVar.a0) != null && sVar.b0 != null && e6aVar2.a() && !sVar.s0) {
                            y5a y5aVar = sVar.b0.a;
                            y5a y5aVar2 = y5a.a;
                            if (y5aVar == y5aVar2) {
                                y5aVar2 = y5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                k0d k0dVar = sVar.T;
                                k0dVar.o = k0dVar.n;
                                k0dVar.p += 180.0f;
                                k0dVar.q = SystemClock.uptimeMillis();
                                k0dVar.invalidateSelf();
                                return;
                            }
                            u4a u4aVar = sVar.V.l.v;
                            if (u4aVar != null) {
                                u4aVar.O0 = true;
                                u4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f6a f6aVar = sVar.V;
                            f6aVar.getClass();
                            f6a.E();
                            if (!f6aVar.r()) {
                                if (f6aVar.u != y5aVar2) {
                                    f6aVar.o.b("camera facing requested: " + f6aVar.u + " -> " + y5aVar2 + ", state=" + hd9.B(f6aVar.l0));
                                    f6aVar.u = y5aVar2;
                                    int i6 = f6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = f6aVar.z;
                                        f6aVar.h();
                                        if (z6 && f6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f6aVar.A = z3;
                                        c4a c4aVar = f6aVar.l;
                                        c4aVar.E = y5aVar2;
                                        Handler handler = c4aVar.n;
                                        if (c4aVar.V && handler != null) {
                                            handler.post(new qy9(c4aVar, y5aVar2, (byte) 9));
                                            z4 = true;
                                        }
                                        f6aVar.D = z4;
                                    }
                                    f6aVar.u();
                                    f6aVar.v();
                                }
                                k0d k0dVar2 = sVar.T;
                                k0dVar2.o = k0dVar2.n;
                                k0dVar2.p += 180.0f;
                                k0dVar2.q = SystemClock.uptimeMillis();
                                k0dVar2.invalidateSelf();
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
                e6a e6aVar;
                int i2;
                e6a e6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e6aVar = sVar.a0) != null && e6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                l36 l36Var2 = sVar.I;
                                int width = l36Var2.getWidth();
                                int height = l36Var2.getHeight();
                                if (width > 0 && height > 0 && l36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = l36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            g0d g0dVar = sVar.Y0;
                            if (g0dVar != null) {
                                g0dVar.a(sVar.Z0);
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
                        if (sVar.V != null && (e6aVar2 = sVar.a0) != null && sVar.b0 != null && e6aVar2.a() && !sVar.s0) {
                            y5a y5aVar = sVar.b0.a;
                            y5a y5aVar2 = y5a.a;
                            if (y5aVar == y5aVar2) {
                                y5aVar2 = y5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                k0d k0dVar = sVar.T;
                                k0dVar.o = k0dVar.n;
                                k0dVar.p += 180.0f;
                                k0dVar.q = SystemClock.uptimeMillis();
                                k0dVar.invalidateSelf();
                                return;
                            }
                            u4a u4aVar = sVar.V.l.v;
                            if (u4aVar != null) {
                                u4aVar.O0 = true;
                                u4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f6a f6aVar = sVar.V;
                            f6aVar.getClass();
                            f6a.E();
                            if (!f6aVar.r()) {
                                if (f6aVar.u != y5aVar2) {
                                    f6aVar.o.b("camera facing requested: " + f6aVar.u + " -> " + y5aVar2 + ", state=" + hd9.B(f6aVar.l0));
                                    f6aVar.u = y5aVar2;
                                    int i6 = f6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = f6aVar.z;
                                        f6aVar.h();
                                        if (z6 && f6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f6aVar.A = z3;
                                        c4a c4aVar = f6aVar.l;
                                        c4aVar.E = y5aVar2;
                                        Handler handler = c4aVar.n;
                                        if (c4aVar.V && handler != null) {
                                            handler.post(new qy9(c4aVar, y5aVar2, (byte) 9));
                                            z4 = true;
                                        }
                                        f6aVar.D = z4;
                                    }
                                    f6aVar.u();
                                    f6aVar.v();
                                }
                                k0d k0dVar2 = sVar.T;
                                k0dVar2.o = k0dVar2.n;
                                k0dVar2.p += 180.0f;
                                k0dVar2.q = SystemClock.uptimeMillis();
                                k0dVar2.invalidateSelf();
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
        imageView2.setOnLongClickListener(new av(this, (byte) 5));
        imageView2.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        r7cVar.addView((View) imageView2, eff.o(50, 50));
        r7cVar.addView((View) imageView, eff.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        slf.b(imageView2, 0.08f, 1.4f);
        slf.b(imageView, 0.08f, 1.4f);
        g0d g0dVar = new g0d();
        this.Y0 = g0dVar;
        g0dVar.s = cn.M(22.0f);
        if (z6cVar != null && z6cVar.a()) {
            g0dVar.i = -3092272;
            g0dVar.j = -13853712;
            g0dVar.invalidateSelf();
        }
        b71 b71Var = new b71(context, (byte) 3);
        this.X0 = b71Var;
        b71Var.setScaleType(scaleType);
        b71Var.setImageDrawable(g0dVar);
        b71Var.setContentDescription("Dual camera");
        L(false, false);
        b71Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                e6a e6aVar;
                int i2;
                e6a e6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e6aVar = sVar.a0) != null && e6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                l36 l36Var2 = sVar.I;
                                int width = l36Var2.getWidth();
                                int height = l36Var2.getHeight();
                                if (width > 0 && height > 0 && l36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = l36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            g0d g0dVar2 = sVar.Y0;
                            if (g0dVar2 != null) {
                                g0dVar2.a(sVar.Z0);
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
                        if (sVar.V != null && (e6aVar2 = sVar.a0) != null && sVar.b0 != null && e6aVar2.a() && !sVar.s0) {
                            y5a y5aVar = sVar.b0.a;
                            y5a y5aVar2 = y5a.a;
                            if (y5aVar == y5aVar2) {
                                y5aVar2 = y5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                k0d k0dVar = sVar.T;
                                k0dVar.o = k0dVar.n;
                                k0dVar.p += 180.0f;
                                k0dVar.q = SystemClock.uptimeMillis();
                                k0dVar.invalidateSelf();
                                return;
                            }
                            u4a u4aVar = sVar.V.l.v;
                            if (u4aVar != null) {
                                u4aVar.O0 = true;
                                u4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f6a f6aVar = sVar.V;
                            f6aVar.getClass();
                            f6a.E();
                            if (!f6aVar.r()) {
                                if (f6aVar.u != y5aVar2) {
                                    f6aVar.o.b("camera facing requested: " + f6aVar.u + " -> " + y5aVar2 + ", state=" + hd9.B(f6aVar.l0));
                                    f6aVar.u = y5aVar2;
                                    int i6 = f6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = f6aVar.z;
                                        f6aVar.h();
                                        if (z6 && f6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f6aVar.A = z3;
                                        c4a c4aVar = f6aVar.l;
                                        c4aVar.E = y5aVar2;
                                        Handler handler = c4aVar.n;
                                        if (c4aVar.V && handler != null) {
                                            handler.post(new qy9(c4aVar, y5aVar2, (byte) 9));
                                            z4 = true;
                                        }
                                        f6aVar.D = z4;
                                    }
                                    f6aVar.u();
                                    f6aVar.v();
                                }
                                k0d k0dVar2 = sVar.T;
                                k0dVar2.o = k0dVar2.n;
                                k0dVar2.p += 180.0f;
                                k0dVar2.q = SystemClock.uptimeMillis();
                                k0dVar2.invalidateSelf();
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
        r7cVar.addView(b71Var, eff.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        slf.b(b71Var, 0.08f, 1.4f);
        n0d n0dVar = new n0d(context);
        this.R1 = n0dVar;
        if (z6cVar != null && z6cVar.a()) {
            n0dVar.w = -3092272;
            n0dVar.x = -855310;
        }
        int i2 = cq7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        n0dVar.setSelected(i2);
        n0dVar.setListener(new ci3(this));
        addView(n0dVar, eff.e(166, 50, 51));
        k0d k0dVar = new k0d(1);
        this.T = k0dVar;
        k0dVar.t = true;
        imageView.setImageDrawable(k0dVar);
        k0d k0dVar2 = new k0d(0);
        this.U = k0dVar2;
        k0dVar2.a(true, false);
        imageView2.setImageDrawable(k0dVar2);
        c0();
        if (z && z6cVar != null && !z6cVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.N = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, eff.e(48, 48, 17));
        l36Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        e6a e6aVar;
        f6a f6aVar = this.V;
        if (f6aVar != null && (e6aVar = this.a0) != null) {
            if (e6aVar.a == 3) {
                return f6aVar.o();
            }
            return e6aVar.b;
        }
        return 0L;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cn.X(getContext());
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
        e36 e36Var = this.N0;
        if (z) {
            xl2.e().a(30, e36Var);
        } else {
            xl2.e().h(e36Var);
        }
        a(z);
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = cn.X(getContext());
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
        me meVar = this.H;
        if (this.O1 != z) {
            this.O1 = z;
            if (z) {
                f6a f6aVar = this.V;
                if (f6aVar != null) {
                    c4a c4aVar = f6aVar.l;
                    c4aVar.u1 = true;
                    u4a u4aVar = c4aVar.v;
                    if (u4aVar != null) {
                        u4aVar.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                f6a f6aVar2 = this.V;
                if (f6aVar2 != null) {
                    c4a c4aVar2 = f6aVar2.l;
                    c4aVar2.u1 = false;
                    u4a u4aVar2 = c4aVar2.v;
                    if (u4aVar2 != null) {
                        u4aVar2.a2 = false;
                    }
                }
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            if (meVar != null) {
                meVar.invalidate();
            }
        }
    }

    public void setShownShape(float[] fArr) {
        boolean z;
        boolean z2;
        m36 m36Var;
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
        if (z3 && (m36Var = this.J) != null) {
            m36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        j0d j0dVar = this.g2;
        if (j0dVar != null) {
            j0dVar.setShape(fArr);
        }
        h5a h5aVar = this.y;
        if (h5aVar != null) {
            h5aVar.setShapeRadii(fArr);
        }
        t0d t0dVar = this.c2;
        if (t0dVar != null) {
            t0dVar.setShape(fArr);
        }
    }

    public final boolean A() {
        f6a f6aVar;
        if (this.e0 != null && this.f0 && (f6aVar = this.V) != null) {
            f6a.E();
            int i = f6aVar.l0;
            new e6a(i, f6aVar.N, f6aVar.O, f6aVar.t, f6aVar.E, f6aVar.D, f6aVar.z);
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
            rk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = cn.M(24.0f) + cn.m;
        int M2 = i2 - cn.M(250.0f);
        r36 r36Var = this.f;
        int[] iArr = this.S;
        boolean T = r36Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (cn.M(44.0f) * 1.5f))) - cn.M(20.0f);
            i3 = (i5 - iArr[0]) - (cn.M(44.0f) / 2);
            i4 = (i6 - iArr[1]) - (cn.M(44.0f) / 2);
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M4 = M2 - cn.M(16.0f);
        int max = Math.max(cn.M(160.0f), Math.min(cn.M(370.0f), Math.min(i - cn.M(32.0f), M4 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M4 - max));
        if (T) {
            int M5 = (i4 - cn.M(16.0f)) - M;
            int min2 = Math.min(y50.z(32.0f, i, cn.M(370.0f)), Math.min(((i3 - cn.M(16.0f)) << 1) - i, M5));
            if (min2 > max) {
                min = k09.h(M5, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        e6a e6aVar;
        if (!this.Q0 && (e6aVar = this.a0) != null && e6aVar.a == 5) {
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
        e6a e6aVar;
        f6a f6aVar = this.V;
        if (f6aVar != null && (e6aVar = this.a0) != null) {
            int i = e6aVar.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (f6aVar.y()) {
                    H(2);
                }
            } else if (e6aVar.e) {
                f6aVar.w();
            }
        }
    }

    public final void F() {
        e6a e6aVar;
        if (this.V != null && (e6aVar = this.a0) != null && e6aVar.a == 3) {
            H(2);
            this.V.x();
        }
    }

    public final void G() {
        int i;
        r36 r36Var = this.f;
        int[] iArr = this.S;
        boolean T = r36Var.T(iArr);
        n0d n0dVar = this.R1;
        r7c r7cVar = this.K;
        if (!T) {
            r7cVar.setTranslationX(cn.M(16.0f) - cn.M(3.0f));
            r7cVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - cn.M(87.0f));
            n0dVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - cn.M(25.0f);
        int M2 = cn.M(16.0f);
        float M3 = M2 - cn.M(3.0f);
        this.S1 = M3;
        if (n0dVar.h) {
            i = -(cn.M(160.0f) - cn.M(44.0f));
        } else {
            i = 0;
        }
        r7cVar.setTranslationX(M3 + i);
        r7cVar.setTranslationY(M);
        int M4 = (i2 - iArr[0]) - cn.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < r7cVar.getChildCount(); i5++) {
            if (r7cVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(cn.M(12.0f), ((M4 - M2) - (cn.M(44.0f) * i6)) / Math.max(1, i6));
        n0dVar.setTranslationX(cn.M(3.0f) + ((M4 - max) - n0dVar.getLayoutParams().width));
        n0dVar.setTranslationY(r7cVar.getTranslationY());
        for (int i7 = 1; i7 < r7cVar.getChildCount(); i7++) {
            View childAt = r7cVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - cn.M(6.0f)) {
                layoutParams.leftMargin = max - cn.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        v28.f(this.n).k(v28.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        boolean z;
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = glf.b(0.3f, b);
            float c = glf.c(0.3f, b);
            float z2 = pl4.z(this.e1, b2, max, b2);
            float z3 = pl4.z(this.f1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            int i = 0;
            if (max <= 0.001f && this.i1 <= 0.001f) {
                z = false;
            } else {
                z = true;
            }
            if (z && !this.H1) {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                me meVar = this.H;
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            this.H1 = z;
            f6a f6aVar = this.V;
            float f2 = this.i1;
            u4a u4aVar = f6aVar.l.v;
            if (u4aVar != null) {
                u4aVar.m0 = z2;
                u4aVar.n0 = z3;
                u4aVar.o0 = f;
                u4aVar.p0 = 1.0f;
                u4aVar.q0 = f2;
                u4aVar.l0 = z;
                if (z && (z2 != u4aVar.V1 || z3 != u4aVar.W1 || f != u4aVar.X1)) {
                    u4aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                u4aVar.V1 = z2;
                u4aVar.W1 = z3;
                u4aVar.X1 = f;
                Handler handler = u4aVar.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || u4aVar.Y1 > SystemClock.uptimeMillis()) && !u4aVar.D1)) {
                    u4aVar.D1 = true;
                    handler.post(u4aVar.K1);
                }
            }
            f6a f6aVar2 = this.V;
            boolean z4 = this.Z0;
            boolean z5 = this.a1;
            i4a i4aVar = f6aVar2.m;
            if (z5) {
                i = 2;
            }
            i4aVar.b = (z4 ? 1 : 0) | i;
            this.V.m.c = this.b1;
            f6a f6aVar3 = this.V;
            boolean z6 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            f6aVar3.m.e = f3;
            f6aVar3.m.f = f4;
            f6aVar3.m.d = z6;
            this.L1 = z2;
            this.M1 = z3;
            this.N1 = f;
            me meVar2 = this.H;
            if (meVar2 != null) {
                meVar2.invalidate();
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
                    v28.f(this.n).k(v28.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.a0.a == 3) {
                    H(5);
                }
                this.e0 = new o36(i2, i3, j, j2, z);
                this.x2 = true;
                this.w2 = false;
                this.c2.setShown(false);
                r7c r7cVar = this.K;
                r7cVar.animate().cancel();
                for (int i4 = 0; i4 < r7cVar.getChildCount(); i4++) {
                    View childAt = r7cVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(k93.h).start();
                }
                n0d n0dVar = this.R1;
                n0dVar.setOpen(false);
                n0dVar.animate().cancel();
                ViewPropertyAnimator duration = n0dVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(r7cVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(k93Var);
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
        b71 b71Var = this.X0;
        b71Var.setVisibility(i);
        b71Var.setEnabled(z);
        b71Var.setClickable(z);
        b71Var.animate().cancel();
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
            b71Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(k93.g).start();
            return;
        }
        b71Var.setAlpha(f4);
        b71Var.setScaleX(f3);
        b71Var.setScaleY(f3);
    }

    public final void M(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        k93 k93Var;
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
                r7c r7cVar = this.K;
                int childCount = r7cVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = r7cVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    b71 b71Var = this.X0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != b71Var || b71Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != b71Var || b71Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                            timeInterpolator = k93.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                n0d n0dVar = this.R1;
                if (n0dVar.getVisibility() == 0) {
                    n0dVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = n0dVar.animate().alpha(r7cVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            k93Var = k93.g;
                        } else {
                            k93Var = k93.h;
                        }
                        duration2.setInterpolator(k93Var).start();
                        return;
                    }
                    n0dVar.setAlpha(r7cVar.getAlpha() * f);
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
                j0d j0dVar = this.g2;
                if (j0dVar != null) {
                    j0dVar.Q = false;
                    j0dVar.S = null;
                    j0dVar.W = null;
                    j0dVar.a0 = null;
                    j0dVar.b();
                    j0dVar.setVisibility(8);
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
        m36 m36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                m36Var.setImageBitmap(bitmap);
            } else {
                m36Var.setImageResource(2131231501);
            }
            this.r0 = true;
            m36Var.animate().cancel();
            m36Var.setAlpha(1.0f);
            m36Var.invalidate();
        }
        this.c0 = new j3c(this.n, this.s);
        this.W = (d6a) n4e.b.a();
        w5a w5aVar = new w5a(getContext(), this.I);
        w5aVar.c = mk4.B(4);
        w5aVar.d = (y5a) n4e.g.a();
        w5aVar.e = this.W;
        w5aVar.h = n4e.e.a();
        w5aVar.f = (z5a) n4e.c.a();
        w5aVar.g = (a6a) n4e.d.a();
        w5aVar.i = n4e.f.a();
        boolean z = this.s;
        w5aVar.j = z;
        w5aVar.k = !z;
        mo4 mo4Var = this.B2;
        w5aVar.l = mo4Var;
        j3c j3cVar = this.c0;
        w5aVar.m = j3cVar;
        w5aVar.n = new f36(this);
        if (w5aVar.d != null) {
            if (w5aVar.e != null) {
                if (w5aVar.h > 0) {
                    if (w5aVar.f != null) {
                        if (w5aVar.g != null) {
                            if (mo4Var != null) {
                                if (j3cVar != null) {
                                    this.V = new f6a(w5aVar);
                                    MediaController.x().W(true);
                                    f6a f6aVar = this.V;
                                    f6aVar.getClass();
                                    f6a.E();
                                    d25 d25Var = f6a.n0;
                                    if (d25Var != null) {
                                        d25Var.run();
                                    }
                                    if (f6aVar.l0 == 1) {
                                        try {
                                            f6aVar.o.b("start requested");
                                            f6aVar.e(true);
                                            f6aVar.F(2);
                                            f6aVar.l.a0(f6aVar.c0, 0L, f6aVar.u);
                                        } catch (Exception e) {
                                            f6aVar.l(e);
                                        }
                                    }
                                    this.x.setRotation(0.0f);
                                    this.x.setTranslationZ(0.0f);
                                    this.x.setTranslationX(0.0f);
                                    this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    g0d g0dVar = this.Y0;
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
                                    this.e1 = glf.b(0.44f, 0);
                                    this.f1 = glf.c(0.44f, 0);
                                    this.h1 = 0.0f;
                                    this.g1 = 0.0f;
                                    this.k1 = false;
                                    this.j1 = false;
                                    if (g0dVar != null) {
                                        g0dVar.a(false);
                                        g0dVar.b(0);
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
                                    n0d n0dVar = this.R1;
                                    if (!this.s) {
                                        i = 0;
                                    }
                                    n0dVar.setVisibility(i);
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
                                        float[] fArr = i6a.c[i2];
                                        float[] fArr2 = this.U1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.V1, 0.0f);
                                        this.X1 = true;
                                        f6a f6aVar2 = this.V;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        c4a c4aVar = f6aVar2.l;
                                        c4aVar.t1 = fArr3;
                                        u4a u4aVar = c4aVar.v;
                                        if (u4aVar != null) {
                                            u4aVar.j0 = fArr3;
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
                                qac.g("Output listener is required");
                                return;
                            }
                            qac.g("Session listener is required");
                            return;
                        }
                        qac.g("Frame rate is required");
                        return;
                    }
                    qac.g("Camera resolution is required");
                    return;
                }
                qac.g("Video bitrate is required");
                return;
            }
            qac.g("Output resolution is required");
            return;
        }
        qac.g("Initial camera is required");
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
            postDelayed(new h36(this, this.J1, (byte) 0), 260L);
        } else {
            q36 q36Var = this.a;
            if (q36Var != null) {
                ((fo1) q36Var).b.Ld.a(z, true);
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
        n36 n36Var = this.x;
        if (z && !this.o0) {
            n36Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.z0) > 300) {
            f = cn.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new g36(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        r7c r7cVar = this.K;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(r7cVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(n36Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(n36Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(n36Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(n36Var, View.TRANSLATION_X, f);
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
            this.h0.addListener(new j36(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.v2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.y2 = 1.0f;
            h5a h5aVar = this.y;
            h5aVar.setArcFade(1.0f);
            h5aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat7;
            ofFloat7.addUpdateListener(new g36(this, (byte) 0));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(k93.h);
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
        v28.e().k(v28.m1, 512);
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
        y5a y5aVar;
        boolean z = this.a1;
        this.a1 = !z;
        f6a f6aVar = this.V;
        if (f6aVar != null) {
            x5a x5aVar = this.b0;
            y5a y5aVar2 = null;
            if (x5aVar != null) {
                y5aVar = x5aVar.b;
            } else {
                y5aVar = null;
            }
            if (!z && y5aVar != null && y5aVar == (y5aVar2 = y5a.a)) {
                y5aVar2 = y5a.b;
            }
            f6a.E();
            if (f6aVar.B != y5aVar2) {
                f6aVar.B = y5aVar2;
                if (f6aVar.v != null) {
                    f6aVar.I();
                    f6aVar.u();
                    if (f6aVar.z && f6aVar.l0 == 3 && !f6aVar.D) {
                        if (f6aVar.m0 == 1) {
                            f6aVar.z = false;
                        }
                        f6aVar.a();
                        f6aVar.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        f6a f6aVar2 = this.V;
        if (f6aVar2 != null) {
            float f2 = this.u1;
            if (this.a1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            u4a u4aVar = f6aVar2.l.v;
            if (u4aVar != null) {
                u4aVar.N1 = f2;
                u4aVar.O1 = f;
                u4aVar.M1 = currentAnimationTimeMillis;
                Handler handler = u4aVar.E;
                if (handler != null && !u4aVar.D1) {
                    u4aVar.D1 = true;
                    handler.post(u4aVar.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        int i;
        me meVar = this.H;
        if (meVar != null) {
            f6a f6aVar = this.V;
            int i2 = 0;
            if (f6aVar != null && f6aVar.q()) {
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
                meVar.invalidate();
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
        e6a e6aVar = this.a0;
        if (e6aVar != null) {
            int i = e6aVar.a;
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
        e6a e6aVar;
        f6a f6aVar = this.V;
        if (f6aVar != null && (e6aVar = this.a0) != null && this.b0 != null) {
            boolean z = !e6aVar.g;
            f6a.E();
            if (f6aVar.l0 == 3 && !f6aVar.D && f6aVar.m0 != 1) {
                f6aVar.z = z;
                f6aVar.a();
                f6aVar.v();
                c0();
            }
        }
    }

    public final void Z() {
        e6a e6aVar;
        int min;
        Bitmap bitmap;
        f6a f6aVar;
        ju1 ju1Var;
        f6a f6aVar2 = this.V;
        if (f6aVar2 != null && (e6aVar = this.a0) != null) {
            int i = e6aVar.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (f6aVar2.y()) {
                    H(2);
                }
            } else if (i == 5) {
                if (this.I.isAvailable()) {
                    try {
                        min = Math.min(this.I.getWidth(), cn.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.I.getBitmap(min, min);
                        f6aVar = this.V;
                        f6aVar.getClass();
                        f6a.E();
                        if (f6aVar.l0 != 5 && f6aVar.T - f6aVar.S < f6aVar.t) {
                            f6aVar.Y++;
                            f6aVar.I = false;
                            f6aVar.o.b("resume requested: trim=" + f6aVar.S + ".." + f6aVar.T + ", sourceDurationMs=" + f6aVar.N);
                            f6aVar.B();
                            f6aVar.F(6);
                            f6aVar.j.execute(new bo7(f6aVar, f6aVar.s(), f6aVar.c0, f6aVar.b0, f6aVar.d0, (byte) 18));
                            if (bitmap != null) {
                                this.J.animate().cancel();
                                this.J.setImageBitmap(bitmap);
                                this.J.setAlpha(1.0f);
                                this.P0 = true;
                            }
                            this.d0 = null;
                            this.l0 = false;
                            this.O0 = true;
                            v28.f(this.n).k(v28.r2, new Object[0]);
                            a(true);
                            long j = this.a0.b;
                            t36 t36Var = this.c;
                            if (t36Var != null && (ju1Var = ((wx1) ((bw6) t36Var).a).e0) != null && ju1Var.b2) {
                                ju1Var.a2 = j;
                                h22 h22Var = ju1Var.c1;
                                if (h22Var != null && h22Var.r) {
                                    h22Var.h = j;
                                    h22Var.invalidate();
                                }
                                d22 d22Var = ju1Var.d2;
                                if (d22Var != null && d22Var.f) {
                                    if (!d22Var.e) {
                                        long j2 = d22Var.h;
                                        if (j2 >= 0) {
                                            if (!d22Var.c) {
                                                d22Var.a = d22.a(Math.max(0L, j - j2));
                                            }
                                            d22Var.invalidate();
                                        }
                                    }
                                    d22Var.h = j;
                                    d22Var.a = 1.0f;
                                    d22Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = ju1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                }
                                n nVar = ju1Var.U7;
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
                f6aVar = this.V;
                f6aVar.getClass();
                f6a.E();
                if (f6aVar.l0 != 5) {
                }
            }
        }
    }

    public final void a0() {
        boolean z;
        x5a x5aVar;
        e6a e6aVar = this.a0;
        boolean z2 = false;
        if (e6aVar != null && e6aVar.a() && !this.s0) {
            z = true;
        } else {
            z = false;
        }
        this.L.setEnabled(z);
        if (z && (x5aVar = this.b0) != null && x5aVar.c != 1) {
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
        e6a e6aVar = this.a0;
        if (e6aVar != null && e6aVar.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.C2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        jt4 jt4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                jt4Var.setForeground(new ud(this));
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
            ofFloat.addUpdateListener(new g36(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(k93.h);
            this.D2.start();
        }
        k0d k0dVar = this.U;
        k0dVar.a(!z, true);
        if (jt4Var.getDrawable() != k0dVar) {
            jt4Var.setImageDrawable(k0dVar);
        }
    }

    public final void d0() {
        ju1 ju1Var;
        e6a e6aVar = this.a0;
        if (e6aVar != null) {
            long j = e6aVar.d;
            if (e6aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + e6aVar.b) - e6aVar.c);
                this.z0 = min;
                this.y.setProgress(((float) min) / ((float) j));
                if (this.A2 < 1.0f && this.f.A()) {
                    M(true, true);
                }
                t36 t36Var = this.c;
                if (t36Var != null && (ju1Var = ((wx1) ((bw6) t36Var).a).e0) != null && ju1Var.b2) {
                    ju1Var.a2 = min;
                    h22 h22Var = ju1Var.c1;
                    if (h22Var != null && h22Var.r) {
                        h22Var.h = min;
                        h22Var.invalidate();
                    }
                    d22 d22Var = ju1Var.d2;
                    if (d22Var != null && d22Var.f) {
                        if (!d22Var.e) {
                            long j2 = d22Var.h;
                            if (j2 >= 0) {
                                if (!d22Var.c) {
                                    d22Var.a = d22.a(Math.max(0L, min - j2));
                                }
                                d22Var.invalidate();
                            }
                        }
                        d22Var.h = min;
                        d22Var.a = 1.0f;
                        d22Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ju1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = ju1Var.U7;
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
            n0d n0dVar = this.R1;
            if (n0dVar.h) {
                Rect rect = this.V0;
                n0dVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (n0dVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) n0dVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (n0dVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) n0dVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    n0dVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    r7c r7cVar = this.K;
                    if (r7cVar != null && r7cVar.getVisibility() == 0 && r7cVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - r7cVar.getLeft()) - r7cVar.getTranslationX();
                        float top2 = (y2 - r7cVar.getTop()) - r7cVar.getTranslationY();
                        for (int i = 0; i < r7cVar.getChildCount(); i++) {
                            View childAt = r7cVar.getChildAt(i);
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
        r7c r7cVar;
        float f3;
        float f4;
        float f5;
        float f6;
        f6a f6aVar;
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
            ofFloat.addUpdateListener(new g36(this, (byte) 5));
            ValueAnimator valueAnimator3 = this.v2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.v2.setInterpolator(k93.h);
            this.v2.start();
            r36 r36Var = this.f;
            if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
                try {
                    r36Var.u(Bitmap.createScaledBitmap(this.y0, cn.M(64.0f), cn.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (f6aVar = this.V) != null) {
                ArrayList n = f6aVar.n(Math.max(1L, getCurrentDurationMs()));
                if (!n.isEmpty()) {
                    r36Var.Z(n);
                }
            }
            if (z) {
                f2 = this.A2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                r7cVar = this.K;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= r7cVar.getChildCount()) {
                    break;
                }
                View childAt = r7cVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                b71 b71Var = this.X0;
                if (childAt == b71Var && !b71Var.isEnabled()) {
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
                startDelay.setDuration(j3).setInterpolator(k93.h).start();
                i2++;
                f8 = 0.0f;
            }
            n0d n0dVar = this.R1;
            if (n0dVar.getVisibility() == 0) {
                n0dVar.setOpen(false);
                n0dVar.animate().cancel();
                ViewPropertyAnimator animate2 = n0dVar.animate();
                if (z) {
                    f3 = r7cVar.getAlpha() * this.A2;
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
                startDelay2.setDuration(j2).setInterpolator(k93.h).start();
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
                    parentActivity = cn.X(getContext());
                }
                if (parentActivity != null) {
                    if (z) {
                        this.s2 = 0.0f;
                        this.t2 = 0;
                        this.r2 = gk0.q(parentActivity.getWindow(), new jq3(this, (byte) 21));
                        return;
                    }
                    gk0.p(parentActivity.getWindow(), this.r2);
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
    public s36 getCameraContainer() {
        return this.x;
    }

    @Override
    public RectF getCameraRect() {
        l36 l36Var = this.I;
        int[] iArr = this.O;
        l36Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], l36Var.getWidth() + i, l36Var.getHeight() + iArr[1]);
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
        k93 k93Var;
        ValueAnimator valueAnimator = this.N2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I2, f);
        this.N2 = ofFloat;
        ofFloat.addUpdateListener(new g36(this, (byte) 1));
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
            k93Var = k93.k;
        } else {
            k93Var = k93.h;
        }
        valueAnimator3.setInterpolator(k93Var);
        this.N2.start();
    }

    public final void j() {
        e6a e6aVar;
        bzc bzcVar;
        if (this.V != null && (e6aVar = this.a0) != null && (bzcVar = this.d0) != null) {
            long j = e6aVar.b;
            long max = Math.max(0L, bzcVar.a);
            long j2 = this.d0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            f6a f6aVar = this.V;
            f6aVar.getClass();
            f6a.E();
            if (f6aVar.l0 == 5) {
                long max2 = Math.max(0L, Math.min(f6aVar.N, max));
                long max3 = Math.max(max2, Math.min(f6aVar.N, j));
                if (max3 - max2 >= Math.min(800L, f6aVar.N)) {
                    f6aVar.S = max2;
                    f6aVar.T = max3;
                    yd4 yd4Var = f6aVar.e0;
                    if (yd4Var != null) {
                        yd4Var.l1(max2);
                    }
                    f6aVar.d.getClass();
                    f6aVar.v();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        l36 l36Var = this.I;
        if (l36Var.getWidth() > 0 && l36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            l36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / l36Var.getWidth();
                float height = bitmap.getHeight() / l36Var.getHeight();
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
            f6a f6aVar = this.V;
            if (f6aVar != null && f6aVar.b()) {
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
                j3c j3cVar = this.c0;
                if (j3cVar != null) {
                    j3cVar.d(true);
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
        e6a e6aVar;
        if (this.V != null && (e6aVar = this.a0) != null && e6aVar.a == 5) {
            j();
            if (i == 0) {
                this.V.z();
            } else if (i == 1) {
                this.V.w();
            } else if (i == 2) {
                f6a f6aVar = this.V;
                long j = f * ((float) this.a0.b);
                f6aVar.getClass();
                f6a.E();
                if (f6aVar.l0 == 5 && f6aVar.e0 != null) {
                    long j2 = f6aVar.S;
                    f6aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, f6aVar.T - 1), j)));
                    f6aVar.d.getClass();
                }
            }
        }
    }

    public final bzc o(File file, long j, i3c i3cVar) {
        long j2;
        byte b;
        short s;
        a6a a6aVar;
        bzc bzcVar = new bzc();
        bzcVar.a = -1L;
        bzcVar.b = -1L;
        bzcVar.r = j;
        if (i3cVar == null) {
            j2 = file.length();
        } else {
            j2 = i3cVar.a;
        }
        bzcVar.q = Math.max(1L, j2);
        bzcVar.s = true;
        f6a f6aVar = this.V;
        if (f6aVar != null && (a6aVar = f6aVar.x) != null) {
            b = a6aVar.a;
        } else {
            b = 30;
        }
        bzcVar.n = b;
        d6a d6aVar = this.W;
        if (d6aVar == null) {
            s = 480;
        } else {
            s = d6aVar.a;
        }
        bzcVar.h = s;
        bzcVar.k = s;
        bzcVar.i = s;
        bzcVar.l = s;
        bzcVar.o = file.getAbsolutePath();
        if (i3cVar != null) {
            bzcVar.x = i3cVar.b;
            bzcVar.y = i3cVar.c;
            bzcVar.z = i3cVar.d;
            bzcVar.A = i3cVar.e;
        }
        return bzcVar;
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
            post(new e36(this, (byte) 0));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean T = this.f.T(this.S);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.W0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                C = i4;
            } else if (T) {
                this.p0 = C;
                this.q0 = i3;
            }
        }
        int M = cn.M(32.0f);
        n36 n36Var = this.x;
        ((FrameLayout.LayoutParams) n36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - cn.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            n36Var.getLayoutParams().width = i5;
            n36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        e6a e6aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.V != null && (e6aVar = this.a0) != null && e6aVar.a() && !this.Z0 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.T0 = z;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            t0d t0dVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                t0dVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked == 1 && (!t0dVar.K || !t0dVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                t0dVar.d(obtain2);
                obtain2.recycle();
            } else {
                t0dVar.d(motionEvent);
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
        i6a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = cn.X(getContext());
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
            f6a f6aVar = this.V;
            if (f6aVar != null) {
                f6aVar.A();
                this.V = null;
            }
        }
        j3c j3cVar = this.c0;
        if (j3cVar != null && !this.g0) {
            j3cVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        e6a e6aVar;
        boolean z;
        int i;
        if (this.e0 != null && !this.f0 && this.V != null && (e6aVar = this.a0) != null) {
            int i2 = e6aVar.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            f6a f6aVar = this.V;
            boolean z2 = this.m0;
            boolean z3 = !z2;
            f6aVar.getClass();
            f6a.E();
            int i3 = f6aVar.l0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                f6aVar.o.b("finish requested: state=" + hd9.B(f6aVar.l0) + ", includeAudio=" + z3 + ", durationMs=" + f6aVar.o() + ", trim=" + f6aVar.S + ".." + f6aVar.T);
                f6aVar.G = z3;
                if (f6aVar.l0 == 3) {
                    f6aVar.N = f6aVar.o();
                    f6aVar.F = true;
                    f6aVar.h();
                    f6aVar.i.removeCallbacks(f6aVar.f0);
                    f6aVar.F(7);
                    boolean b0 = f6aVar.l.b0();
                    f6aVar.J = b0;
                    if (!b0) {
                        f6aVar.l(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    f6aVar.C();
                    f6aVar.F(7);
                    if (!f6aVar.s() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (f6aVar.s()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    f6aVar.j.execute(new qz7(f6aVar, f6aVar.c0, z, f6aVar.d0, z3, i, f6aVar.b0));
                }
                z4 = true;
            }
            this.f0 = z4;
        }
    }

    public final void s() {
        if (this.G0) {
            t0d t0dVar = this.c2;
            r0d r0dVar = t0dVar.M;
            if (t0dVar.x) {
                t0dVar.x = false;
                t0dVar.removeCallbacks(r0dVar);
                t0dVar.postDelayed(r0dVar, 2000L);
                t0dVar.invalidate();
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
            this.i0.addUpdateListener(new g36(this, (byte) 3));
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
        r7c r7cVar = this.K;
        r7cVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(r7cVar);
        n36 n36Var = this.x;
        n36Var.setAlpha(0.0f);
        n36Var.setScaleX(0.1f);
        n36Var.setScaleY(0.1f);
        n36Var.setTranslationX(0.0f);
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
            rk4.g(e, true);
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
        ofFloat.addUpdateListener(new vn(this, alpha, f, f3, f2, (byte) 3));
        this.Q2.setDuration(250L);
        this.Q2.setInterpolator(k93.h);
        this.Q2.start();
    }

    public final boolean u() {
        f6a f6aVar;
        u4a u4aVar;
        if (this.c1 > 0.001f || this.i1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.Q1 || ((f6aVar = this.V) != null && (u4aVar = f6aVar.l.v) != null && u4aVar.J1)) && !this.O1 && uptimeMillis >= this.P1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        q();
        n36 n36Var = this.x;
        n36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        n36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.r0) {
            return;
        }
        this.r0 = false;
        m36 m36Var = this.J;
        m36Var.invalidate();
        m36Var.animate().cancel();
        m36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(k93.j).start();
    }

    public final void x(boolean z) {
        if (!this.P0) {
            return;
        }
        this.P0 = false;
        m36 m36Var = this.J;
        m36Var.animate().cancel();
        if (z) {
            m36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(k93.j).start();
        } else {
            m36Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        if (!c4a.G(getContext())) {
            f6a f6aVar = this.V;
            if (f6aVar != null) {
                c4a c4aVar = f6aVar.l;
                int i = c4aVar.s1;
                if (!c4aVar.m0 || c4aVar.o0) {
                    if (i == 0 || i > c4aVar.e) {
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
        e6a e6aVar = this.a0;
        if (e6aVar != null) {
            int i = e6aVar.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
