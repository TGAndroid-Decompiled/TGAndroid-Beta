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
public final class s extends q36 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final hk3 B2;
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
    public f36 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final me H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final g36 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final h36 J;
    public int J0;
    public int J1;
    public float J2;
    public final csd K;
    public long K0;
    private final Path K1;
    public float K2;
    public final et4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final et4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final z26 N0;
    public float N1;
    public ValueAnimator N2;
    public final int[] O;
    public boolean O0;
    public boolean O1;
    public final View O2;
    public final Matrix P;
    public boolean P0;
    public long P1;
    public eo0 P2;
    public final float[] Q;
    public boolean Q0;
    public long Q1;
    public ValueAnimator Q2;
    public final Paint R;
    public boolean R0;
    public final ele R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final ble T;
    public boolean T0;
    public int T1;
    public final ble U;
    public boolean U0;
    public final float[] U1;
    public y6a V;
    public final Rect V0;
    public final float[] V1;
    public w6a W;
    public int W0;
    public boolean W1;
    public final x61 X0;
    public boolean X1;
    public final xke Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public x6a a0;
    public boolean a1;
    public long a2;
    public q6a b0;
    public byte b1;
    public final d36 b2;
    public und c0;
    public float c1;
    public final kle c2;
    public sje d0;
    public float d1;
    public float d2;
    public j36 e0;
    public float e1;
    public ValueAnimator e2;
    public final m36 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final ale g2;
    public final krd h;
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
    public k36 r2;
    public final boolean s;
    public boolean s0;
    public final d36 s1;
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
    public final i36 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final z5a y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, m36 m36Var, krd krdVar, boolean z) {
        super(context);
        boolean z2;
        this.n = mfe.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        this.N0 = new z26(this, (byte) 1);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new d36(this, (byte) 1);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        this.b2 = new d36(this, (byte) 0);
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
        this.B2 = new hk3(this, (byte) 17);
        this.H2 = kq7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = m36Var;
        this.h = krdVar;
        this.r = m36Var.getClassGuid();
        this.s = m36Var.B();
        this.w = m36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, tzg.e(-1, -1, 119));
        i36 i36Var = new i36(this, context);
        this.x = i36Var;
        z5a z5aVar = new z5a(context);
        this.y = z5aVar;
        me meVar = new me((byte) 28, context, this);
        this.H = meVar;
        g36 g36Var = new g36((byte) 0, context, this);
        g36Var.setOpaque(false);
        g36Var.setClickable(true);
        g36Var.setCameraDistance(an.M(8000.0f));
        this.I = g36Var;
        meVar.addView(g36Var, tzg.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        h36 h36Var = new h36(this, context, paint);
        this.J = h36Var;
        h36Var.setOutlineProvider(new yn0(this, (byte) 6));
        h36Var.setClipToOutline(true);
        meVar.addView(h36Var, tzg.e(-1, -1, 119));
        kle kleVar = new kle(context);
        this.c2 = kleVar;
        kleVar.setListener(new a36(this));
        meVar.addView(kleVar, tzg.e(-1, -1, 119));
        z5aVar.addView(meVar, tzg.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        z5aVar.setArcInset(an.M(32.0f));
        if (krdVar != null && krdVar.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        z5aVar.setDayTheme(z2);
        i36Var.addView(z5aVar, tzg.e(-1, -1, 119));
        int i = an.v;
        addView(i36Var, new FrameLayout.LayoutParams(i, i, 49));
        ale aleVar = new ale(context);
        this.g2 = aleVar;
        aleVar.a = new j04(this, m36Var, (byte) 12);
        addView(aleVar, tzg.e(-1, -1, 119));
        csd csdVar = new csd((byte) 8, context, this);
        this.K = csdVar;
        csdVar.setOrientation(0);
        csdVar.setClipChildren(false);
        csdVar.setClipToPadding(false);
        addView(csdVar, tzg.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(qo6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                            xke xkeVar = sVar.Y0;
                            if (xkeVar != null) {
                                xkeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                return;
                            }
                            m5a m5aVar = sVar.V.l.v;
                            if (m5aVar != null) {
                                m5aVar.O0 = true;
                                m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            y6a y6aVar = sVar.V;
                            y6aVar.getClass();
                            y6a.E();
                            if (!y6aVar.r()) {
                                if (y6aVar.u != r6aVar2) {
                                    y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                    y6aVar.u = r6aVar2;
                                    int i6 = y6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = y6aVar.z;
                                        y6aVar.h();
                                        if (z6 && y6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        y6aVar.A = z3;
                                        w4a w4aVar = y6aVar.l;
                                        w4aVar.E = r6aVar2;
                                        Handler handler = w4aVar.n;
                                        if (w4aVar.V && handler != null) {
                                            handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                            z4 = true;
                                        }
                                        y6aVar.D = z4;
                                    }
                                    y6aVar.u();
                                    y6aVar.v();
                                }
                                ble bleVar2 = sVar.T;
                                bleVar2.o = bleVar2.n;
                                bleVar2.p += 180.0f;
                                bleVar2.q = SystemClock.uptimeMillis();
                                bleVar2.invalidateSelf();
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
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                            xke xkeVar = sVar.Y0;
                            if (xkeVar != null) {
                                xkeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                return;
                            }
                            m5a m5aVar = sVar.V.l.v;
                            if (m5aVar != null) {
                                m5aVar.O0 = true;
                                m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            y6a y6aVar = sVar.V;
                            y6aVar.getClass();
                            y6a.E();
                            if (!y6aVar.r()) {
                                if (y6aVar.u != r6aVar2) {
                                    y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                    y6aVar.u = r6aVar2;
                                    int i6 = y6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = y6aVar.z;
                                        y6aVar.h();
                                        if (z6 && y6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        y6aVar.A = z3;
                                        w4a w4aVar = y6aVar.l;
                                        w4aVar.E = r6aVar2;
                                        Handler handler = w4aVar.n;
                                        if (w4aVar.V && handler != null) {
                                            handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                            z4 = true;
                                        }
                                        y6aVar.D = z4;
                                    }
                                    y6aVar.u();
                                    y6aVar.v();
                                }
                                ble bleVar2 = sVar.T;
                                bleVar2.o = bleVar2.n;
                                bleVar2.p += 180.0f;
                                bleVar2.q = SystemClock.uptimeMillis();
                                bleVar2.invalidateSelf();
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
        imageView2.setOnLongClickListener(new yu(this, (byte) 5));
        imageView2.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.y26.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        csdVar.addView((View) imageView2, tzg.o(50, 50));
        csdVar.addView((View) imageView, tzg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        m6h.b(imageView2, 0.08f, 1.4f);
        m6h.b(imageView, 0.08f, 1.4f);
        xke xkeVar = new xke();
        this.Y0 = xkeVar;
        xkeVar.s = an.M(22.0f);
        if (krdVar != null && krdVar.a()) {
            xkeVar.i = -3092272;
            xkeVar.j = -13853712;
            xkeVar.invalidateSelf();
        }
        x61 x61Var = new x61(context, (byte) 3);
        this.X0 = x61Var;
        x61Var.setScaleType(scaleType);
        x61Var.setImageDrawable(xkeVar);
        x61Var.setContentDescription("Dual camera");
        L(false, false);
        x61Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                boolean z3;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z5 = sVar.Z0;
                            sVar.Z0 = !z5;
                            if (z5 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                            xke xkeVar2 = sVar.Y0;
                            if (xkeVar2 != null) {
                                xkeVar2.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                return;
                            }
                            m5a m5aVar = sVar.V.l.v;
                            if (m5aVar != null) {
                                m5aVar.O0 = true;
                                m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            y6a y6aVar = sVar.V;
                            y6aVar.getClass();
                            y6a.E();
                            if (!y6aVar.r()) {
                                if (y6aVar.u != r6aVar2) {
                                    y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                    y6aVar.u = r6aVar2;
                                    int i6 = y6aVar.l0;
                                    if (i6 == 3 || i6 == 2) {
                                        boolean z6 = y6aVar.z;
                                        y6aVar.h();
                                        if (z6 && y6aVar.l0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        y6aVar.A = z3;
                                        w4a w4aVar = y6aVar.l;
                                        w4aVar.E = r6aVar2;
                                        Handler handler = w4aVar.n;
                                        if (w4aVar.V && handler != null) {
                                            handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                            z4 = true;
                                        }
                                        y6aVar.D = z4;
                                    }
                                    y6aVar.u();
                                    y6aVar.v();
                                }
                                ble bleVar2 = sVar.T;
                                bleVar2.o = bleVar2.n;
                                bleVar2.p += 180.0f;
                                bleVar2.q = SystemClock.uptimeMillis();
                                bleVar2.invalidateSelf();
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
        csdVar.addView(x61Var, tzg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        m6h.b(x61Var, 0.08f, 1.4f);
        ele eleVar = new ele(context);
        this.R1 = eleVar;
        if (krdVar != null && krdVar.a()) {
            eleVar.w = -3092272;
            eleVar.x = -855310;
        }
        int i2 = kq7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        eleVar.setSelected(i2);
        eleVar.setListener(new bl3(this, (byte) 13));
        addView(eleVar, tzg.e(166, 50, 51));
        ble bleVar = new ble(1);
        this.T = bleVar;
        bleVar.t = true;
        imageView.setImageDrawable(bleVar);
        ble bleVar2 = new ble(0);
        this.U = bleVar2;
        bleVar2.a(true, false);
        imageView2.setImageDrawable(bleVar2);
        c0();
        if (z && krdVar != null && !krdVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.N = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, tzg.e(48, 48, 17));
        g36Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.y26.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar != null && (x6aVar = this.a0) != null) {
            if (x6aVar.a == 3) {
                return y6aVar.o();
            }
            return x6aVar.b;
        }
        return 0L;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = an.X(getContext());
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
        z26 z26Var = this.N0;
        if (z) {
            ql2.e().a(30, z26Var);
        } else {
            ql2.e().h(z26Var);
        }
        a(z);
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = an.X(getContext());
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
                y6a y6aVar = this.V;
                if (y6aVar != null) {
                    w4a w4aVar = y6aVar.l;
                    w4aVar.u1 = true;
                    m5a m5aVar = w4aVar.v;
                    if (m5aVar != null) {
                        m5aVar.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                y6a y6aVar2 = this.V;
                if (y6aVar2 != null) {
                    w4a w4aVar2 = y6aVar2.l;
                    w4aVar2.u1 = false;
                    m5a m5aVar2 = w4aVar2.v;
                    if (m5aVar2 != null) {
                        m5aVar2.a2 = false;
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
        h36 h36Var;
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
        if (z3 && (h36Var = this.J) != null) {
            h36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        ale aleVar = this.g2;
        if (aleVar != null) {
            aleVar.setShape(fArr);
        }
        z5a z5aVar = this.y;
        if (z5aVar != null) {
            z5aVar.setShapeRadii(fArr);
        }
        kle kleVar = this.c2;
        if (kleVar != null) {
            kleVar.setShape(fArr);
        }
    }

    public final boolean A() {
        y6a y6aVar;
        if (this.e0 != null && this.f0 && (y6aVar = this.V) != null) {
            y6a.E();
            int i = y6aVar.l0;
            new x6a(i, y6aVar.N, y6aVar.O, y6aVar.t, y6aVar.E, y6aVar.D, y6aVar.z);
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
            mk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = an.M(24.0f) + an.m;
        int M2 = i2 - an.M(250.0f);
        m36 m36Var = this.f;
        int[] iArr = this.S;
        boolean T = m36Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (an.M(44.0f) * 1.5f))) - an.M(20.0f);
            i3 = (i5 - iArr[0]) - (an.M(44.0f) / 2);
            i4 = (i6 - iArr[1]) - (an.M(44.0f) / 2);
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M4 = M2 - an.M(16.0f);
        int max = Math.max(an.M(160.0f), Math.min(an.M(370.0f), Math.min(i - an.M(32.0f), M4 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M4 - max));
        if (T) {
            int M5 = (i4 - an.M(16.0f)) - M;
            int min2 = Math.min(w50.z(32.0f, i, an.M(370.0f)), Math.min(((i3 - an.M(16.0f)) << 1) - i, M5));
            if (min2 > max) {
                min = g19.h(M5, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        x6a x6aVar;
        if (!this.Q0 && (x6aVar = this.a0) != null && x6aVar.a == 5) {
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
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar != null && (x6aVar = this.a0) != null) {
            int i = x6aVar.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (y6aVar.y()) {
                    H(2);
                }
            } else if (x6aVar.e) {
                y6aVar.w();
            }
        }
    }

    public final void F() {
        x6a x6aVar;
        if (this.V != null && (x6aVar = this.a0) != null && x6aVar.a == 3) {
            H(2);
            this.V.x();
        }
    }

    public final void G() {
        int i;
        m36 m36Var = this.f;
        int[] iArr = this.S;
        boolean T = m36Var.T(iArr);
        ele eleVar = this.R1;
        csd csdVar = this.K;
        if (!T) {
            csdVar.setTranslationX(an.M(16.0f) - an.M(3.0f));
            csdVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - an.M(87.0f));
            eleVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - an.M(25.0f);
        int M2 = an.M(16.0f);
        float M3 = M2 - an.M(3.0f);
        this.S1 = M3;
        if (eleVar.h) {
            i = -(an.M(160.0f) - an.M(44.0f));
        } else {
            i = 0;
        }
        csdVar.setTranslationX(M3 + i);
        csdVar.setTranslationY(M);
        int M4 = (i2 - iArr[0]) - an.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < csdVar.getChildCount(); i5++) {
            if (csdVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(an.M(12.0f), ((M4 - M2) - (an.M(44.0f) * i6)) / Math.max(1, i6));
        eleVar.setTranslationX(an.M(3.0f) + ((M4 - max) - eleVar.getLayoutParams().width));
        eleVar.setTranslationY(csdVar.getTranslationY());
        for (int i7 = 1; i7 < csdVar.getChildCount(); i7++) {
            View childAt = csdVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - an.M(6.0f)) {
                layoutParams.leftMargin = max - an.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        e38.f(this.n).k(e38.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        boolean z;
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = v5h.b(0.3f, b);
            float c = v5h.c(0.3f, b);
            float z2 = kl4.z(this.e1, b2, max, b2);
            float z3 = kl4.z(this.f1, c, max, c);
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
            y6a y6aVar = this.V;
            float f2 = this.i1;
            m5a m5aVar = y6aVar.l.v;
            if (m5aVar != null) {
                m5aVar.m0 = z2;
                m5aVar.n0 = z3;
                m5aVar.o0 = f;
                m5aVar.p0 = 1.0f;
                m5aVar.q0 = f2;
                m5aVar.l0 = z;
                if (z && (z2 != m5aVar.V1 || z3 != m5aVar.W1 || f != m5aVar.X1)) {
                    m5aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                m5aVar.V1 = z2;
                m5aVar.W1 = z3;
                m5aVar.X1 = f;
                Handler handler = m5aVar.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || m5aVar.Y1 > SystemClock.uptimeMillis()) && !m5aVar.D1)) {
                    m5aVar.D1 = true;
                    handler.post(m5aVar.K1);
                }
            }
            y6a y6aVar2 = this.V;
            boolean z4 = this.Z0;
            boolean z5 = this.a1;
            b5a b5aVar = y6aVar2.m;
            if (z5) {
                i = 2;
            }
            b5aVar.b = (z4 ? 1 : 0) | i;
            this.V.m.c = this.b1;
            y6a y6aVar3 = this.V;
            boolean z6 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            y6aVar3.m.e = f3;
            y6aVar3.m.f = f4;
            y6aVar3.m.d = z6;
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
                    e38.f(this.n).k(e38.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.a0.a == 3) {
                    H(5);
                }
                this.e0 = new j36(i2, i3, j, j2, z);
                this.x2 = true;
                this.w2 = false;
                this.c2.setShown(false);
                csd csdVar = this.K;
                csdVar.animate().cancel();
                for (int i4 = 0; i4 < csdVar.getChildCount(); i4++) {
                    View childAt = csdVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(d93.h).start();
                }
                ele eleVar = this.R1;
                eleVar.setOpen(false);
                eleVar.animate().cancel();
                ViewPropertyAnimator duration = eleVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(csdVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(d93Var);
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
        x61 x61Var = this.X0;
        x61Var.setVisibility(i);
        x61Var.setEnabled(z);
        x61Var.setClickable(z);
        x61Var.animate().cancel();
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
            x61Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(d93.g).start();
            return;
        }
        x61Var.setAlpha(f4);
        x61Var.setScaleX(f3);
        x61Var.setScaleY(f3);
    }

    public final void M(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        d93 d93Var;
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
                csd csdVar = this.K;
                int childCount = csdVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = csdVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    x61 x61Var = this.X0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != x61Var || x61Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != x61Var || x61Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                            timeInterpolator = d93.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                ele eleVar = this.R1;
                if (eleVar.getVisibility() == 0) {
                    eleVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = eleVar.animate().alpha(csdVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            d93Var = d93.g;
                        } else {
                            d93Var = d93.h;
                        }
                        duration2.setInterpolator(d93Var).start();
                        return;
                    }
                    eleVar.setAlpha(csdVar.getAlpha() * f);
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
                ale aleVar = this.g2;
                if (aleVar != null) {
                    aleVar.Q = false;
                    aleVar.S = null;
                    aleVar.W = null;
                    aleVar.a0 = null;
                    aleVar.b();
                    aleVar.setVisibility(8);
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
        h36 h36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                h36Var.setImageBitmap(bitmap);
            } else {
                h36Var.setImageResource(2131231501);
            }
            this.r0 = true;
            h36Var.animate().cancel();
            h36Var.setAlpha(1.0f);
            h36Var.invalidate();
        }
        this.c0 = new und(this.n, this.s);
        this.W = (w6a) dpf.b.a();
        p6a p6aVar = new p6a(getContext(), this.I);
        p6aVar.c = hk4.B(4);
        p6aVar.d = (r6a) dpf.g.a();
        p6aVar.e = this.W;
        p6aVar.h = dpf.e.a();
        p6aVar.f = (s6a) dpf.c.a();
        p6aVar.g = (t6a) dpf.d.a();
        p6aVar.i = dpf.f.a();
        boolean z = this.s;
        p6aVar.j = z;
        p6aVar.k = !z;
        hk3 hk3Var = this.B2;
        p6aVar.l = hk3Var;
        und undVar = this.c0;
        p6aVar.m = undVar;
        p6aVar.n = new a36(this);
        if (p6aVar.d != null) {
            if (p6aVar.e != null) {
                if (p6aVar.h > 0) {
                    if (p6aVar.f != null) {
                        if (p6aVar.g != null) {
                            if (hk3Var != null) {
                                if (undVar != null) {
                                    this.V = new y6a(p6aVar);
                                    MediaController.x().W(true);
                                    y6a y6aVar = this.V;
                                    y6aVar.getClass();
                                    y6a.E();
                                    z15 z15Var = y6a.n0;
                                    if (z15Var != null) {
                                        z15Var.run();
                                    }
                                    if (y6aVar.l0 == 1) {
                                        try {
                                            y6aVar.o.b("start requested");
                                            y6aVar.e(true);
                                            y6aVar.F(2);
                                            y6aVar.l.a0(y6aVar.c0, 0L, y6aVar.u);
                                        } catch (Exception e) {
                                            y6aVar.l(e);
                                        }
                                    }
                                    this.x.setRotation(0.0f);
                                    this.x.setTranslationZ(0.0f);
                                    this.x.setTranslationX(0.0f);
                                    this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    xke xkeVar = this.Y0;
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
                                    this.e1 = v5h.b(0.44f, 0);
                                    this.f1 = v5h.c(0.44f, 0);
                                    this.h1 = 0.0f;
                                    this.g1 = 0.0f;
                                    this.k1 = false;
                                    this.j1 = false;
                                    if (xkeVar != null) {
                                        xkeVar.a(false);
                                        xkeVar.b(0);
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
                                    ele eleVar = this.R1;
                                    if (!this.s) {
                                        i = 0;
                                    }
                                    eleVar.setVisibility(i);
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
                                        float[] fArr = b7a.c[i2];
                                        float[] fArr2 = this.U1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.V1, 0.0f);
                                        this.X1 = true;
                                        y6a y6aVar2 = this.V;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        w4a w4aVar = y6aVar2.l;
                                        w4aVar.t1 = fArr3;
                                        m5a m5aVar = w4aVar.v;
                                        if (m5aVar != null) {
                                            m5aVar.j0 = fArr3;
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
                                dld.b("Output listener is required");
                                return;
                            }
                            dld.b("Session listener is required");
                            return;
                        }
                        dld.b("Frame rate is required");
                        return;
                    }
                    dld.b("Camera resolution is required");
                    return;
                }
                dld.b("Video bitrate is required");
                return;
            }
            dld.b("Output resolution is required");
            return;
        }
        dld.b("Initial camera is required");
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
            postDelayed(new c36(this, this.J1, (byte) 0), 260L);
        } else {
            l36 l36Var = this.a;
            if (l36Var != null) {
                ((bo1) l36Var).b.Md.a(z, true);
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
        i36 i36Var = this.x;
        if (z && !this.o0) {
            i36Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.z0) > 300) {
            f = an.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new b36(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        csd csdVar = this.K;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(csdVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i36Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(i36Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(i36Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(i36Var, View.TRANSLATION_X, f);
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
            this.h0.addListener(new e36(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.v2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.y2 = 1.0f;
            z5a z5aVar = this.y;
            z5aVar.setArcFade(1.0f);
            z5aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat7;
            ofFloat7.addUpdateListener(new b36(this, (byte) 0));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(d93.h);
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
        e38.e().k(e38.m1, 512);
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
        r6a r6aVar;
        boolean z = this.a1;
        this.a1 = !z;
        y6a y6aVar = this.V;
        if (y6aVar != null) {
            q6a q6aVar = this.b0;
            r6a r6aVar2 = null;
            if (q6aVar != null) {
                r6aVar = q6aVar.b;
            } else {
                r6aVar = null;
            }
            if (!z && r6aVar != null && r6aVar == (r6aVar2 = r6a.a)) {
                r6aVar2 = r6a.b;
            }
            y6a.E();
            if (y6aVar.B != r6aVar2) {
                y6aVar.B = r6aVar2;
                if (y6aVar.v != null) {
                    y6aVar.I();
                    y6aVar.u();
                    if (y6aVar.z && y6aVar.l0 == 3 && !y6aVar.D) {
                        if (y6aVar.m0 == 1) {
                            y6aVar.z = false;
                        }
                        y6aVar.a();
                        y6aVar.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        y6a y6aVar2 = this.V;
        if (y6aVar2 != null) {
            float f2 = this.u1;
            if (this.a1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            m5a m5aVar = y6aVar2.l.v;
            if (m5aVar != null) {
                m5aVar.N1 = f2;
                m5aVar.O1 = f;
                m5aVar.M1 = currentAnimationTimeMillis;
                Handler handler = m5aVar.E;
                if (handler != null && !m5aVar.D1) {
                    m5aVar.D1 = true;
                    handler.post(m5aVar.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        int i;
        me meVar = this.H;
        if (meVar != null) {
            y6a y6aVar = this.V;
            int i2 = 0;
            if (y6aVar != null && y6aVar.q()) {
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
        x6a x6aVar = this.a0;
        if (x6aVar != null) {
            int i = x6aVar.a;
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
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar != null && (x6aVar = this.a0) != null && this.b0 != null) {
            boolean z = !x6aVar.g;
            y6a.E();
            if (y6aVar.l0 == 3 && !y6aVar.D && y6aVar.m0 != 1) {
                y6aVar.z = z;
                y6aVar.a();
                y6aVar.v();
                c0();
            }
        }
    }

    public final void Z() {
        x6a x6aVar;
        int min;
        Bitmap bitmap;
        y6a y6aVar;
        eu1 eu1Var;
        y6a y6aVar2 = this.V;
        if (y6aVar2 != null && (x6aVar = this.a0) != null) {
            int i = x6aVar.a;
            if (i == 3) {
                F();
            } else if (this.O0 && (i == 2 || i == 6)) {
                if (y6aVar2.y()) {
                    H(2);
                }
            } else if (i == 5) {
                if (this.I.isAvailable()) {
                    try {
                        min = Math.min(this.I.getWidth(), an.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.I.getBitmap(min, min);
                        y6aVar = this.V;
                        y6aVar.getClass();
                        y6a.E();
                        if (y6aVar.l0 != 5 && y6aVar.T - y6aVar.S < y6aVar.t) {
                            y6aVar.Y++;
                            y6aVar.I = false;
                            y6aVar.o.b("resume requested: trim=" + y6aVar.S + ".." + y6aVar.T + ", sourceDurationMs=" + y6aVar.N);
                            y6aVar.B();
                            y6aVar.F(6);
                            y6aVar.j.execute(new io7(y6aVar, y6aVar.s(), y6aVar.c0, y6aVar.b0, y6aVar.d0, (byte) 18));
                            if (bitmap != null) {
                                this.J.animate().cancel();
                                this.J.setImageBitmap(bitmap);
                                this.J.setAlpha(1.0f);
                                this.P0 = true;
                            }
                            this.d0 = null;
                            this.l0 = false;
                            this.O0 = true;
                            e38.f(this.n).k(e38.r2, new Object[0]);
                            a(true);
                            long j = this.a0.b;
                            o36 o36Var = this.c;
                            if (o36Var != null && (eu1Var = ((rx1) ((xv6) o36Var).a).e0) != null && eu1Var.b2) {
                                eu1Var.a2 = j;
                                c22 c22Var = eu1Var.c1;
                                if (c22Var != null && c22Var.r) {
                                    c22Var.h = j;
                                    c22Var.invalidate();
                                }
                                y12 y12Var = eu1Var.d2;
                                if (y12Var != null && y12Var.f) {
                                    if (!y12Var.e) {
                                        long j2 = y12Var.h;
                                        if (j2 >= 0) {
                                            if (!y12Var.c) {
                                                y12Var.a = y12.a(Math.max(0L, j - j2));
                                            }
                                            y12Var.invalidate();
                                        }
                                    }
                                    y12Var.h = j;
                                    y12Var.a = 1.0f;
                                    y12Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = eu1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                }
                                n nVar = eu1Var.U7;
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
                y6aVar = this.V;
                y6aVar.getClass();
                y6a.E();
                if (y6aVar.l0 != 5) {
                }
            }
        }
    }

    public final void a0() {
        boolean z;
        q6a q6aVar;
        x6a x6aVar = this.a0;
        boolean z2 = false;
        if (x6aVar != null && x6aVar.a() && !this.s0) {
            z = true;
        } else {
            z = false;
        }
        this.L.setEnabled(z);
        if (z && (q6aVar = this.b0) != null && q6aVar.c != 1) {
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
        x6a x6aVar = this.a0;
        if (x6aVar != null && x6aVar.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.C2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        et4 et4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                et4Var.setForeground(new ud(this));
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
            ofFloat.addUpdateListener(new b36(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(d93.h);
            this.D2.start();
        }
        ble bleVar = this.U;
        bleVar.a(!z, true);
        if (et4Var.getDrawable() != bleVar) {
            et4Var.setImageDrawable(bleVar);
        }
    }

    public final void d0() {
        eu1 eu1Var;
        x6a x6aVar = this.a0;
        if (x6aVar != null) {
            long j = x6aVar.d;
            if (x6aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + x6aVar.b) - x6aVar.c);
                this.z0 = min;
                this.y.setProgress(((float) min) / ((float) j));
                if (this.A2 < 1.0f && this.f.z()) {
                    M(true, true);
                }
                o36 o36Var = this.c;
                if (o36Var != null && (eu1Var = ((rx1) ((xv6) o36Var).a).e0) != null && eu1Var.b2) {
                    eu1Var.a2 = min;
                    c22 c22Var = eu1Var.c1;
                    if (c22Var != null && c22Var.r) {
                        c22Var.h = min;
                        c22Var.invalidate();
                    }
                    y12 y12Var = eu1Var.d2;
                    if (y12Var != null && y12Var.f) {
                        if (!y12Var.e) {
                            long j2 = y12Var.h;
                            if (j2 >= 0) {
                                if (!y12Var.c) {
                                    y12Var.a = y12.a(Math.max(0L, min - j2));
                                }
                                y12Var.invalidate();
                            }
                        }
                        y12Var.h = min;
                        y12Var.a = 1.0f;
                        y12Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = eu1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = eu1Var.U7;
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
            ele eleVar = this.R1;
            if (eleVar.h) {
                Rect rect = this.V0;
                eleVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (eleVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) eleVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (eleVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) eleVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    eleVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    csd csdVar = this.K;
                    if (csdVar != null && csdVar.getVisibility() == 0 && csdVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - csdVar.getLeft()) - csdVar.getTranslationX();
                        float top2 = (y2 - csdVar.getTop()) - csdVar.getTranslationY();
                        for (int i = 0; i < csdVar.getChildCount(); i++) {
                            View childAt = csdVar.getChildAt(i);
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
        csd csdVar;
        float f3;
        float f4;
        float f5;
        float f6;
        y6a y6aVar;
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
            ofFloat.addUpdateListener(new b36(this, (byte) 5));
            ValueAnimator valueAnimator3 = this.v2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.v2.setInterpolator(d93.h);
            this.v2.start();
            m36 m36Var = this.f;
            if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
                try {
                    m36Var.u(Bitmap.createScaledBitmap(this.y0, an.M(64.0f), an.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (y6aVar = this.V) != null) {
                ArrayList n = y6aVar.n(Math.max(1L, getCurrentDurationMs()));
                if (!n.isEmpty()) {
                    m36Var.Z(n);
                }
            }
            if (z) {
                f2 = this.A2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                csdVar = this.K;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= csdVar.getChildCount()) {
                    break;
                }
                View childAt = csdVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                x61 x61Var = this.X0;
                if (childAt == x61Var && !x61Var.isEnabled()) {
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
                startDelay.setDuration(j3).setInterpolator(d93.h).start();
                i2++;
                f8 = 0.0f;
            }
            ele eleVar = this.R1;
            if (eleVar.getVisibility() == 0) {
                eleVar.setOpen(false);
                eleVar.animate().cancel();
                ViewPropertyAnimator animate2 = eleVar.animate();
                if (z) {
                    f3 = csdVar.getAlpha() * this.A2;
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
                startDelay2.setDuration(j2).setInterpolator(d93.h).start();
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
                    parentActivity = an.X(getContext());
                }
                if (parentActivity != null) {
                    if (z) {
                        this.s2 = 0.0f;
                        this.t2 = 0;
                        this.r2 = dk0.q(parentActivity.getWindow(), new eq3(this, (byte) 21));
                        return;
                    }
                    dk0.p(parentActivity.getWindow(), this.r2);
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
    public n36 getCameraContainer() {
        return this.x;
    }

    @Override
    public RectF getCameraRect() {
        g36 g36Var = this.I;
        int[] iArr = this.O;
        g36Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], g36Var.getWidth() + i, g36Var.getHeight() + iArr[1]);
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
        d93 d93Var;
        ValueAnimator valueAnimator = this.N2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I2, f);
        this.N2 = ofFloat;
        ofFloat.addUpdateListener(new b36(this, (byte) 1));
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
            d93Var = d93.k;
        } else {
            d93Var = d93.h;
        }
        valueAnimator3.setInterpolator(d93Var);
        this.N2.start();
    }

    public final void j() {
        x6a x6aVar;
        sje sjeVar;
        if (this.V != null && (x6aVar = this.a0) != null && (sjeVar = this.d0) != null) {
            long j = x6aVar.b;
            long max = Math.max(0L, sjeVar.a);
            long j2 = this.d0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            y6a y6aVar = this.V;
            y6aVar.getClass();
            y6a.E();
            if (y6aVar.l0 == 5) {
                long max2 = Math.max(0L, Math.min(y6aVar.N, max));
                long max3 = Math.max(max2, Math.min(y6aVar.N, j));
                if (max3 - max2 >= Math.min(800L, y6aVar.N)) {
                    y6aVar.S = max2;
                    y6aVar.T = max3;
                    td4 td4Var = y6aVar.e0;
                    if (td4Var != null) {
                        td4Var.l1(max2);
                    }
                    y6aVar.d.getClass();
                    y6aVar.v();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        g36 g36Var = this.I;
        if (g36Var.getWidth() > 0 && g36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            g36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / g36Var.getWidth();
                float height = bitmap.getHeight() / g36Var.getHeight();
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
            y6a y6aVar = this.V;
            if (y6aVar != null && y6aVar.b()) {
                this.I1 = true;
                this.l2 = z3;
                if (z && !z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.m2 = z2;
                if (z2) {
                    f = Math.min(0.0f, this.f.f());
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
                und undVar = this.c0;
                if (undVar != null) {
                    undVar.d(true);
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
        x6a x6aVar;
        if (this.V != null && (x6aVar = this.a0) != null && x6aVar.a == 5) {
            j();
            if (i == 0) {
                this.V.z();
            } else if (i == 1) {
                this.V.w();
            } else if (i == 2) {
                y6a y6aVar = this.V;
                long j = f * ((float) this.a0.b);
                y6aVar.getClass();
                y6a.E();
                if (y6aVar.l0 == 5 && y6aVar.e0 != null) {
                    long j2 = y6aVar.S;
                    y6aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, y6aVar.T - 1), j)));
                    y6aVar.d.getClass();
                }
            }
        }
    }

    public final sje o(File file, long j, tnd tndVar) {
        long j2;
        byte b;
        short s;
        t6a t6aVar;
        sje sjeVar = new sje();
        sjeVar.a = -1L;
        sjeVar.b = -1L;
        sjeVar.r = j;
        if (tndVar == null) {
            j2 = file.length();
        } else {
            j2 = tndVar.a;
        }
        sjeVar.q = Math.max(1L, j2);
        sjeVar.s = true;
        y6a y6aVar = this.V;
        if (y6aVar != null && (t6aVar = y6aVar.x) != null) {
            b = t6aVar.a;
        } else {
            b = 30;
        }
        sjeVar.n = b;
        w6a w6aVar = this.W;
        if (w6aVar == null) {
            s = 480;
        } else {
            s = w6aVar.a;
        }
        sjeVar.h = s;
        sjeVar.k = s;
        sjeVar.i = s;
        sjeVar.l = s;
        sjeVar.o = file.getAbsolutePath();
        if (tndVar != null) {
            sjeVar.x = tndVar.b;
            sjeVar.y = tndVar.c;
            sjeVar.z = tndVar.d;
            sjeVar.A = tndVar.e;
        }
        return sjeVar;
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
            post(new z26(this, (byte) 0));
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
        int M = an.M(32.0f);
        i36 i36Var = this.x;
        ((FrameLayout.LayoutParams) i36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - an.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            i36Var.getLayoutParams().width = i5;
            i36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        x6a x6aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.V != null && (x6aVar = this.a0) != null && x6aVar.a() && !this.Z0 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.T0 = z;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            kle kleVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                kleVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked == 1 && (!kleVar.K || !kleVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                kleVar.d(obtain2);
                obtain2.recycle();
            } else {
                kleVar.d(motionEvent);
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
        b7a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = an.X(getContext());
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
            y6a y6aVar = this.V;
            if (y6aVar != null) {
                y6aVar.A();
                this.V = null;
            }
        }
        und undVar = this.c0;
        if (undVar != null && !this.g0) {
            undVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        x6a x6aVar;
        boolean z;
        int i;
        if (this.e0 != null && !this.f0 && this.V != null && (x6aVar = this.a0) != null) {
            int i2 = x6aVar.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            y6a y6aVar = this.V;
            boolean z2 = this.m0;
            boolean z3 = !z2;
            y6aVar.getClass();
            y6a.E();
            int i3 = y6aVar.l0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                y6aVar.o.b("finish requested: state=" + de9.B(y6aVar.l0) + ", includeAudio=" + z3 + ", durationMs=" + y6aVar.o() + ", trim=" + y6aVar.S + ".." + y6aVar.T);
                y6aVar.G = z3;
                if (y6aVar.l0 == 3) {
                    y6aVar.N = y6aVar.o();
                    y6aVar.F = true;
                    y6aVar.h();
                    y6aVar.i.removeCallbacks(y6aVar.f0);
                    y6aVar.F(7);
                    boolean b0 = y6aVar.l.b0();
                    y6aVar.J = b0;
                    if (!b0) {
                        y6aVar.l(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    y6aVar.C();
                    y6aVar.F(7);
                    if (!y6aVar.s() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (y6aVar.s()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    y6aVar.j.execute(new a08(y6aVar, y6aVar.c0, z, y6aVar.d0, z3, i, y6aVar.b0));
                }
                z4 = true;
            }
            this.f0 = z4;
        }
    }

    public final void s() {
        if (this.G0) {
            kle kleVar = this.c2;
            ile ileVar = kleVar.M;
            if (kleVar.x) {
                kleVar.x = false;
                kleVar.removeCallbacks(ileVar);
                kleVar.postDelayed(ileVar, 2000L);
                kleVar.invalidate();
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
            this.i0.addUpdateListener(new b36(this, (byte) 3));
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
        csd csdVar = this.K;
        csdVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(csdVar);
        i36 i36Var = this.x;
        i36Var.setAlpha(0.0f);
        i36Var.setScaleX(0.1f);
        i36Var.setScaleY(0.1f);
        i36Var.setTranslationX(0.0f);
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
            mk4.g(e, true);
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
        ofFloat.addUpdateListener(new tn(this, alpha, f, f3, f2, (byte) 3));
        this.Q2.setDuration(250L);
        this.Q2.setInterpolator(d93.h);
        this.Q2.start();
    }

    public final boolean u() {
        y6a y6aVar;
        m5a m5aVar;
        if (this.c1 > 0.001f || this.i1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.Q1 || ((y6aVar = this.V) != null && (m5aVar = y6aVar.l.v) != null && m5aVar.J1)) && !this.O1 && uptimeMillis >= this.P1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        q();
        i36 i36Var = this.x;
        i36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        i36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.r0) {
            return;
        }
        this.r0 = false;
        h36 h36Var = this.J;
        h36Var.invalidate();
        h36Var.animate().cancel();
        h36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(d93.j).start();
    }

    public final void x(boolean z) {
        if (!this.P0) {
            return;
        }
        this.P0 = false;
        h36 h36Var = this.J;
        h36Var.animate().cancel();
        if (z) {
            h36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(d93.j).start();
        } else {
            h36Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        if (!w4a.G(getContext())) {
            y6a y6aVar = this.V;
            if (y6aVar != null) {
                w4a w4aVar = y6aVar.l;
                int i = w4aVar.s1;
                if (!w4aVar.m0 || w4aVar.o0) {
                    if (i == 0 || i > w4aVar.e) {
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
        x6a x6aVar = this.a0;
        if (x6aVar != null) {
            int i = x6aVar.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
