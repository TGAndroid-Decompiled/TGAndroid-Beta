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
public final class s extends dy5 {
    public static final OvershootInterpolator T2 = new OvershootInterpolator(1.1f);
    public long A0;
    public float A1;
    public final int[] A2;
    public float B0;
    public float B1;
    public float B2;
    public float C0;
    public float C1;
    public final nk4 C2;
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
    public rx5 G2;
    public final ly9 H;
    public boolean H0;
    public final Paint H1;
    public boolean H2;
    public final tx5 I;
    public boolean I0;
    public boolean I1;
    public float I2;
    public final sx5 J;
    public float J0;
    public boolean J1;
    public float J2;
    public final ux5 K;
    public int K0;
    public int K1;
    public float K2;
    public final mme L;
    public long L0;
    private final Path L1;
    public float L2;
    public final hp4 M;
    public boolean M0;
    public float M1;
    public int M2;
    public final hp4 N;
    public boolean N0;
    public float N1;
    public final Paint N2;
    public final ImageView O;
    public final lx5 O0;
    public float O1;
    public ValueAnimator O2;
    public final int[] P;
    public boolean P0;
    public boolean P1;
    public final View P2;
    public final Matrix Q;
    public boolean Q0;
    public long Q1;
    public in0 Q2;
    public final float[] R;
    public boolean R0;
    public long R1;
    public ValueAnimator R2;
    public final Paint S;
    public boolean S0;
    public final lff S1;
    public int S2;
    public final int[] T;
    public boolean T0;
    public float T1;
    public final iff U;
    public boolean U0;
    public int U1;
    public final iff V;
    public boolean V0;
    public final float[] V1;
    public iz9 W;
    public final Rect W0;
    public final float[] W1;
    public int X0;
    public boolean X1;
    public final v51 Y0;
    public boolean Y1;
    public final eff Z0;
    public volatile float[] Z1;
    public gz9 a0;
    public boolean a1;
    private final Path a2;
    public hz9 b0;
    public boolean b1;
    public long b2;
    public bz9 c0;
    public byte c1;
    public final px5 c2;
    public cie d0;
    public float d1;
    public final rff d2;
    public ydf e0;
    public float e1;
    public float e2;
    public final zx5 f;
    public wx5 f0;
    public float f1;
    public ValueAnimator f2;
    public boolean g0;
    public float g1;
    public final int[] g2;
    public final ule h;
    public boolean h0;
    public float h1;
    public final hff h2;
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
    public xx5 s2;
    public boolean t0;
    public final px5 t1;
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
    public final vx5 y;
    public int y0;
    public float y1;
    public boolean y2;
    public Bitmap z0;
    public float z1;
    public float z2;

    public s(Context context, zx5 zx5Var, ule uleVar, boolean z) {
        super(context);
        boolean z2;
        boolean z3;
        int i = t9f.w0;
        this.n = i;
        this.P = new int[2];
        this.Q = new Matrix();
        this.R = new float[9];
        this.S = new Paint(3);
        this.T = new int[2];
        this.F0 = -1;
        this.G0 = -1;
        this.J0 = Float.NaN;
        this.O0 = new lx5(this, (byte) 1);
        this.W0 = new Rect();
        this.f1 = 0.71f;
        this.g1 = 0.29f;
        this.t1 = new px5(this, (byte) 1);
        this.E1 = new RectF();
        this.F1 = new RectF();
        this.G1 = new Matrix();
        this.H1 = new Paint(3);
        this.L1 = new Path();
        this.V1 = new float[512];
        this.W1 = new float[512];
        this.a2 = new Path();
        this.c2 = new px5(this, (byte) 0);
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
        this.C2 = new nk4(this);
        this.I2 = mk7.g1().getFloat("vm_flash_level", 1.0f);
        this.M2 = -1;
        this.N2 = new Paint(1);
        this.S2 = -1;
        this.f = zx5Var;
        this.h = uleVar;
        this.r = zx5Var.getClassGuid();
        boolean C = zx5Var.C();
        this.s = C;
        if (!C && mk7.w1(i).r4.N0.f) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.w = z2;
        this.x = zx5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.P2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, euh.e(-1, -1, 119));
        vx5 vx5Var = new vx5(this, context);
        this.y = vx5Var;
        ly9 ly9Var = new ly9(context);
        this.H = ly9Var;
        tx5 tx5Var = new tx5((byte) 0, context, this);
        this.I = tx5Var;
        sx5 sx5Var = new sx5((byte) 0, context, this);
        sx5Var.setOpaque(false);
        sx5Var.setClickable(true);
        sx5Var.setCameraDistance(nm.M(8000.0f));
        this.J = sx5Var;
        tx5Var.addView(sx5Var, euh.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ux5 ux5Var = new ux5(this, context, paint, (byte) 0);
        this.K = ux5Var;
        ux5Var.setOutlineProvider(new cn0(this, (byte) 6));
        ux5Var.setClipToOutline(true);
        tx5Var.addView(ux5Var, euh.e(-1, -1, 119));
        rff rffVar = new rff(context);
        this.d2 = rffVar;
        rffVar.setListener(new mx5(this));
        tx5Var.addView(rffVar, euh.e(-1, -1, 119));
        ly9Var.addView(tx5Var, euh.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        ly9Var.setArcInset(nm.M(32.0f));
        if (uleVar != null && uleVar.a()) {
            z3 = false;
        } else {
            z3 = true;
        }
        ly9Var.setDayTheme(z3);
        vx5Var.addView(ly9Var, euh.e(-1, -1, 119));
        int i2 = nm.v;
        addView(vx5Var, new FrameLayout.LayoutParams(i2, i2, 49));
        hff hffVar = new hff(context);
        this.h2 = hffVar;
        hffVar.a = new jx3(this, zx5Var, (byte) 12);
        addView(hffVar, euh.e(-1, -1, 119));
        mme mmeVar = new mme((byte) 9, context, this);
        this.L = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setClipChildren(false);
        mmeVar.setClipToPadding(false);
        addView(mmeVar, euh.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.M = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(fj6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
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
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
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
                            eff effVar = sVar.Z0;
                            if (effVar != null) {
                                effVar.a(sVar.a1);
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
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                return;
                            }
                            yx9 yx9Var = sVar.W.l.v;
                            if (yx9Var != null) {
                                yx9Var.O0 = true;
                                yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            iz9 iz9Var = sVar.W;
                            iz9Var.getClass();
                            iz9.E();
                            if (!iz9Var.r()) {
                                if (iz9Var.u != cz9Var2) {
                                    iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                    iz9Var.u = cz9Var2;
                                    int i7 = iz9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = iz9Var.z;
                                        iz9Var.h();
                                        if (z7 && iz9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        iz9Var.A = z4;
                                        ix9 ix9Var = iz9Var.l;
                                        ix9Var.E = cz9Var2;
                                        Handler handler = ix9Var.n;
                                        if (ix9Var.V && handler != null) {
                                            handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        iz9Var.D = z5;
                                    }
                                    iz9Var.u();
                                    iz9Var.v();
                                }
                                iff iffVar2 = sVar.U;
                                iffVar2.o = iffVar2.n;
                                iffVar2.p += 180.0f;
                                iffVar2.q = SystemClock.uptimeMillis();
                                iffVar2.invalidateSelf();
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
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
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
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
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
                            eff effVar = sVar.Z0;
                            if (effVar != null) {
                                effVar.a(sVar.a1);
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
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                return;
                            }
                            yx9 yx9Var = sVar.W.l.v;
                            if (yx9Var != null) {
                                yx9Var.O0 = true;
                                yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            iz9 iz9Var = sVar.W;
                            iz9Var.getClass();
                            iz9.E();
                            if (!iz9Var.r()) {
                                if (iz9Var.u != cz9Var2) {
                                    iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                    iz9Var.u = cz9Var2;
                                    int i7 = iz9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = iz9Var.z;
                                        iz9Var.h();
                                        if (z7 && iz9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        iz9Var.A = z4;
                                        ix9 ix9Var = iz9Var.l;
                                        ix9Var.E = cz9Var2;
                                        Handler handler = ix9Var.n;
                                        if (ix9Var.V && handler != null) {
                                            handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        iz9Var.D = z5;
                                    }
                                    iz9Var.u();
                                    iz9Var.v();
                                }
                                iff iffVar2 = sVar.U;
                                iffVar2.o = iffVar2.n;
                                iffVar2.p += 180.0f;
                                iffVar2.q = SystemClock.uptimeMillis();
                                iffVar2.invalidateSelf();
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.kx5.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        mmeVar.addView((View) imageView2, euh.o(50, 50));
        mmeVar.addView((View) imageView, euh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u0i.b(imageView2, 0.08f, 1.4f);
        u0i.b(imageView, 0.08f, 1.4f);
        eff effVar = new eff();
        this.Z0 = effVar;
        effVar.s = nm.M(22.0f);
        if (uleVar != null && uleVar.a()) {
            effVar.i = -3092272;
            effVar.j = -13853712;
            effVar.invalidateSelf();
        }
        v51 v51Var = new v51(context, (byte) 3);
        this.Y0 = v51Var;
        v51Var.setScaleType(scaleType);
        v51Var.setImageDrawable(effVar);
        v51Var.setContentDescription("Dual camera");
        L(false, false);
        v51Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                hz9 hz9Var;
                int i3;
                hz9 hz9Var2;
                boolean z4;
                byte b = r2;
                boolean z5 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.W != null && (hz9Var = sVar.b0) != null && hz9Var.a()) {
                            boolean z6 = sVar.a1;
                            sVar.a1 = !z6;
                            if (z6 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                sx5 sx5Var2 = sVar.J;
                                int width = sx5Var2.getWidth();
                                int height = sx5Var2.getHeight();
                                if (width > 0 && height > 0 && sx5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = sx5Var2.getBitmap(i4, i5);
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
                                                tx5 tx5Var2 = sVar.I;
                                                if (tx5Var2 != null) {
                                                    tx5Var2.invalidate();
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
                            eff effVar2 = sVar.Z0;
                            if (effVar2 != null) {
                                effVar2.a(sVar.a1);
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
                        if (sVar.W != null && (hz9Var2 = sVar.b0) != null && sVar.c0 != null && hz9Var2.a() && !sVar.t0) {
                            cz9 cz9Var = sVar.c0.a;
                            cz9 cz9Var2 = cz9.a;
                            if (cz9Var == cz9Var2) {
                                cz9Var2 = cz9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                iff iffVar = sVar.U;
                                iffVar.o = iffVar.n;
                                iffVar.p += 180.0f;
                                iffVar.q = SystemClock.uptimeMillis();
                                iffVar.invalidateSelf();
                                return;
                            }
                            yx9 yx9Var = sVar.W.l.v;
                            if (yx9Var != null) {
                                yx9Var.O0 = true;
                                yx9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            iz9 iz9Var = sVar.W;
                            iz9Var.getClass();
                            iz9.E();
                            if (!iz9Var.r()) {
                                if (iz9Var.u != cz9Var2) {
                                    iz9Var.o.b("camera facing requested: " + iz9Var.u + " -> " + cz9Var2 + ", state=" + y69.B(iz9Var.l0));
                                    iz9Var.u = cz9Var2;
                                    int i7 = iz9Var.l0;
                                    if (i7 == 3 || i7 == 2) {
                                        boolean z7 = iz9Var.z;
                                        iz9Var.h();
                                        if (z7 && iz9Var.l0 == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        iz9Var.A = z4;
                                        ix9 ix9Var = iz9Var.l;
                                        ix9Var.E = cz9Var2;
                                        Handler handler = ix9Var.n;
                                        if (ix9Var.V && handler != null) {
                                            handler.post(new po9(ix9Var, cz9Var2, (byte) 13));
                                            z5 = true;
                                        }
                                        iz9Var.D = z5;
                                    }
                                    iz9Var.u();
                                    iz9Var.v();
                                }
                                iff iffVar2 = sVar.U;
                                iffVar2.o = iffVar2.n;
                                iffVar2.p += 180.0f;
                                iffVar2.q = SystemClock.uptimeMillis();
                                iffVar2.invalidateSelf();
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
        mmeVar.addView(v51Var, euh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        u0i.b(v51Var, 0.08f, 1.4f);
        lff lffVar = new lff(context);
        this.S1 = lffVar;
        if (uleVar != null && uleVar.a()) {
            lffVar.w = -3092272;
            lffVar.x = -855310;
        }
        int i3 = mk7.g1().getInt("vm_last_shape", 0);
        this.U1 = i3;
        lffVar.setSelected(i3);
        lffVar.setListener(new cf3(this, (byte) 14));
        addView(lffVar, euh.e(166, 50, 51));
        iff iffVar = new iff(1);
        this.U = iffVar;
        iffVar.t = true;
        imageView.setImageDrawable(iffVar);
        iff iffVar2 = new iff(0);
        this.V = iffVar2;
        iffVar2.a(true, false);
        imageView2.setImageDrawable(iffVar2);
        c0();
        if (z && uleVar != null && !uleVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.O = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, euh.e(48, 48, 17));
        sx5Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.kx5.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var != null && (hz9Var = this.b0) != null) {
            if (hz9Var.a == 3) {
                return iz9Var.o();
            }
            return hz9Var.b;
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
        lx5 lx5Var = this.O0;
        if (z) {
            ej2.e().a(30, lx5Var);
        } else {
            ej2.e().h(lx5Var);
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
        tx5 tx5Var = this.I;
        if (this.P1 != z) {
            this.P1 = z;
            if (z) {
                iz9 iz9Var = this.W;
                if (iz9Var != null) {
                    ix9 ix9Var = iz9Var.l;
                    ix9Var.u1 = true;
                    yx9 yx9Var = ix9Var.v;
                    if (yx9Var != null) {
                        yx9Var.a2 = true;
                    }
                }
            } else {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                iz9 iz9Var2 = this.W;
                if (iz9Var2 != null) {
                    ix9 ix9Var2 = iz9Var2.l;
                    ix9Var2.u1 = false;
                    yx9 yx9Var2 = ix9Var2.v;
                    if (yx9Var2 != null) {
                        yx9Var2.a2 = false;
                    }
                }
                if (tx5Var != null) {
                    tx5Var.postInvalidateDelayed(166L);
                }
            }
            if (tx5Var != null) {
                tx5Var.invalidate();
            }
        }
    }

    public void setShownShape(float[] fArr) {
        boolean z;
        boolean z2;
        ux5 ux5Var;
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
        if (z3 && (ux5Var = this.K) != null) {
            ux5Var.invalidateOutline();
        }
        tx5 tx5Var = this.I;
        if (tx5Var != null) {
            tx5Var.invalidate();
        }
        hff hffVar = this.h2;
        if (hffVar != null) {
            hffVar.setShape(fArr);
        }
        ly9 ly9Var = this.H;
        if (ly9Var != null) {
            ly9Var.setShapeRadii(fArr);
        }
        rff rffVar = this.d2;
        if (rffVar != null) {
            rffVar.setShape(fArr);
        }
    }

    public final boolean A() {
        iz9 iz9Var;
        if (this.f0 != null && this.g0 && (iz9Var = this.W) != null) {
            iz9.E();
            int i = iz9Var.l0;
            new hz9(i, iz9Var.N, iz9Var.O, iz9Var.t, iz9Var.E, iz9Var.D, iz9Var.z);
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
            ug4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = nm.M(24.0f) + nm.m;
        int M2 = i2 - nm.M(250.0f);
        zx5 zx5Var = this.f;
        int[] iArr = this.T;
        boolean U = zx5Var.U(iArr);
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
                min = nu8.h(M5, min2, 2, M);
                max = min2;
            }
        }
        this.X0 = min;
        return max;
    }

    public final void D(boolean z) {
        hz9 hz9Var;
        if (!this.R0 && (hz9Var = this.b0) != null && hz9Var.a == 5) {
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
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var != null && (hz9Var = this.b0) != null) {
            int i = hz9Var.a;
            if (i == 3) {
                F();
            } else if (this.P0 && (i == 2 || i == 6)) {
                if (iz9Var.y()) {
                    H(2);
                }
            } else if (hz9Var.e) {
                iz9Var.w();
            }
        }
    }

    public final void F() {
        hz9 hz9Var;
        if (this.W != null && (hz9Var = this.b0) != null && hz9Var.a == 3) {
            H(2);
            this.W.x();
        }
    }

    public final void G() {
        int i;
        zx5 zx5Var = this.f;
        int[] iArr = this.T;
        boolean U = zx5Var.U(iArr);
        lff lffVar = this.S1;
        mme mmeVar = this.L;
        if (!U) {
            mmeVar.setTranslationX(nm.M(16.0f) - nm.M(3.0f));
            mmeVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - nm.M(87.0f));
            lffVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - nm.M(25.0f);
        int M2 = nm.M(16.0f);
        float M3 = M2 - nm.M(3.0f);
        this.T1 = M3;
        if (lffVar.h) {
            i = -(nm.M(160.0f) - nm.M(44.0f));
        } else {
            i = 0;
        }
        mmeVar.setTranslationX(M3 + i);
        mmeVar.setTranslationY(M);
        int M4 = (i2 - iArr[0]) - nm.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < mmeVar.getChildCount(); i5++) {
            if (mmeVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(nm.M(12.0f), ((M4 - M2) - (nm.M(44.0f) * i6)) / Math.max(1, i6));
        lffVar.setTranslationX(nm.M(3.0f) + ((M4 - max) - lffVar.getLayoutParams().width));
        lffVar.setTranslationY(mmeVar.getTranslationY());
        for (int i7 = 1; i7 < mmeVar.getChildCount(); i7++) {
            View childAt = mmeVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - nm.M(6.0f)) {
                layoutParams.leftMargin = max - nm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.m0 && i == 2) {
            return;
        }
        this.m0 = true;
        ex7.f(this.n).k(ex7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        boolean z;
        if (this.W != null) {
            float max = Math.max(0.0f, this.d1);
            byte b = this.c1;
            float b2 = d0i.b(0.3f, b);
            float c = d0i.c(0.3f, b);
            float z2 = sh4.z(this.f1, b2, max, b2);
            float z3 = sh4.z(this.g1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            int i = 0;
            if (max <= 0.001f && this.j1 <= 0.001f) {
                z = false;
            } else {
                z = true;
            }
            if (z && !this.I1) {
                this.R1 = SystemClock.uptimeMillis() + 150;
                tx5 tx5Var = this.I;
                if (tx5Var != null) {
                    tx5Var.postInvalidateDelayed(166L);
                }
            }
            this.I1 = z;
            iz9 iz9Var = this.W;
            float f2 = this.j1;
            yx9 yx9Var = iz9Var.l.v;
            if (yx9Var != null) {
                yx9Var.m0 = z2;
                yx9Var.n0 = z3;
                yx9Var.o0 = f;
                yx9Var.p0 = 1.0f;
                yx9Var.q0 = f2;
                yx9Var.l0 = z;
                if (z && (z2 != yx9Var.V1 || z3 != yx9Var.W1 || f != yx9Var.X1)) {
                    yx9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                yx9Var.V1 = z2;
                yx9Var.W1 = z3;
                yx9Var.X1 = f;
                Handler handler = yx9Var.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || yx9Var.Y1 > SystemClock.uptimeMillis()) && !yx9Var.D1)) {
                    yx9Var.D1 = true;
                    handler.post(yx9Var.K1);
                }
            }
            iz9 iz9Var2 = this.W;
            boolean z4 = this.a1;
            boolean z5 = this.b1;
            nx9 nx9Var = iz9Var2.m;
            if (z5) {
                i = 2;
            }
            nx9Var.b = (z4 ? 1 : 0) | i;
            this.W.m.c = this.c1;
            iz9 iz9Var3 = this.W;
            boolean z6 = this.k1;
            float f3 = this.f1;
            float f4 = this.g1;
            iz9Var3.m.e = f3;
            iz9Var3.m.f = f4;
            iz9Var3.m.d = z6;
            this.M1 = z2;
            this.N1 = z3;
            this.O1 = f;
            tx5 tx5Var2 = this.I;
            if (tx5Var2 != null) {
                tx5Var2.invalidate();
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
                    ex7.f(this.n).k(ex7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.b0.a == 3) {
                    H(5);
                }
                this.f0 = new wx5(i2, i3, j, j2, z);
                this.y2 = true;
                this.x2 = false;
                this.d2.setShown(false);
                mme mmeVar = this.L;
                mmeVar.animate().cancel();
                for (int i4 = 0; i4 < mmeVar.getChildCount(); i4++) {
                    View childAt = mmeVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(i63.h).start();
                }
                lff lffVar = this.S1;
                lffVar.setOpen(false);
                lffVar.animate().cancel();
                ViewPropertyAnimator duration = lffVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mmeVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(i63Var);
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
        v51 v51Var = this.Y0;
        v51Var.setVisibility(i);
        v51Var.setEnabled(z);
        v51Var.setClickable(z);
        v51Var.animate().cancel();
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
            v51Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(i63.g).start();
            return;
        }
        v51Var.setAlpha(f4);
        v51Var.setScaleX(f3);
        v51Var.setScaleY(f3);
    }

    public final void M(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        i63 i63Var;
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
                mme mmeVar = this.L;
                int childCount = mmeVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = mmeVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    v51 v51Var = this.Y0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != v51Var || v51Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != v51Var || v51Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                            timeInterpolator = i63.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                lff lffVar = this.S1;
                if (lffVar.getVisibility() == 0) {
                    lffVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = lffVar.animate().alpha(mmeVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            i63Var = i63.g;
                        } else {
                            i63Var = i63.h;
                        }
                        duration2.setInterpolator(i63Var).start();
                        return;
                    }
                    lffVar.setAlpha(mmeVar.getAlpha() * f);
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
                hff hffVar = this.h2;
                if (hffVar != null) {
                    hffVar.Q = false;
                    hffVar.S = null;
                    hffVar.W = null;
                    hffVar.a0 = null;
                    hffVar.b();
                    hffVar.setVisibility(8);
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
        ux5 ux5Var = this.K;
        if (!this.s0) {
            if (this.z0 == null) {
                try {
                    this.z0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.z0;
            if (bitmap != null) {
                ux5Var.setImageBitmap(bitmap);
            } else {
                ux5Var.setImageResource(2131231501);
            }
            this.s0 = true;
            ux5Var.animate().cancel();
            ux5Var.setAlpha(1.0f);
            ux5Var.invalidate();
        }
        if (!this.s && mk7.w1(this.n).r4.N0.f) {
            z = false;
        } else {
            z = true;
        }
        this.w = z;
        this.d0 = new cie(this.n, this.s);
        this.a0 = (gz9) djg.b.a();
        az9 az9Var = new az9(getContext(), this.J);
        az9Var.c = pg4.B(4);
        az9Var.d = (cz9) djg.g.a();
        az9Var.e = this.a0;
        az9Var.h = djg.e.a();
        az9Var.f = (dz9) djg.c.a();
        az9Var.g = (ez9) djg.d.a();
        az9Var.i = djg.f.a();
        az9Var.j = this.s;
        az9Var.k = !this.w;
        nk4 nk4Var = this.C2;
        az9Var.l = nk4Var;
        cie cieVar = this.d0;
        az9Var.m = cieVar;
        az9Var.n = new mx5(this);
        if (az9Var.d != null) {
            if (az9Var.e != null) {
                if (az9Var.h > 0) {
                    if (az9Var.f != null) {
                        if (az9Var.g != null) {
                            if (nk4Var != null) {
                                if (cieVar != null) {
                                    this.W = new iz9(az9Var);
                                    MediaController.x().W(true);
                                    iz9 iz9Var = this.W;
                                    iz9Var.getClass();
                                    iz9.E();
                                    ay4 ay4Var = iz9.n0;
                                    if (ay4Var != null) {
                                        ay4Var.run();
                                    }
                                    if (iz9Var.l0 == 1) {
                                        try {
                                            iz9Var.o.b("start requested");
                                            iz9Var.e(true);
                                            iz9Var.F(2);
                                            iz9Var.l.a0(iz9Var.c0, 0L, iz9Var.u);
                                        } catch (Exception e) {
                                            iz9Var.l(e);
                                        }
                                    }
                                    this.y.setRotation(0.0f);
                                    this.y.setTranslationZ(0.0f);
                                    this.y.setTranslationX(0.0f);
                                    this.y.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    eff effVar = this.Z0;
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
                                    this.f1 = d0i.b(0.44f, 0);
                                    this.g1 = d0i.c(0.44f, 0);
                                    this.i1 = 0.0f;
                                    this.h1 = 0.0f;
                                    this.l1 = false;
                                    this.k1 = false;
                                    if (effVar != null) {
                                        effVar.a(false);
                                        effVar.b(0);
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
                                    lff lffVar = this.S1;
                                    if (!this.w) {
                                        i = 0;
                                    }
                                    lffVar.setVisibility(i);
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
                                        float[] fArr = lz9.c[i2];
                                        float[] fArr2 = this.V1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.W1, 0.0f);
                                        this.Y1 = true;
                                        iz9 iz9Var2 = this.W;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        ix9 ix9Var = iz9Var2.l;
                                        ix9Var.t1 = fArr3;
                                        yx9 yx9Var = ix9Var.v;
                                        if (yx9Var != null) {
                                            yx9Var.j0 = fArr3;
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
                                rfe.b("Output listener is required");
                                return;
                            }
                            rfe.b("Session listener is required");
                            return;
                        }
                        rfe.b("Frame rate is required");
                        return;
                    }
                    rfe.b("Camera resolution is required");
                    return;
                }
                rfe.b("Video bitrate is required");
                return;
            }
            rfe.b("Output resolution is required");
            return;
        }
        rfe.b("Initial camera is required");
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
            postDelayed(new ox5(this, this.K1, (byte) 0), 260L);
        } else {
            yx5 yx5Var = this.a;
            if (yx5Var != null) {
                ((rm1) yx5Var).b.Md.a(z, true);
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
        vx5 vx5Var = this.y;
        if (z && !this.p0) {
            vx5Var.setTranslationX(0.0f);
            this.C0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.p0 = z;
        View view = this.x;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.A0) > 300) {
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
        ofFloat.addUpdateListener(new nx5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        mme mmeVar = this.L;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mmeVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vx5Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(vx5Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(vx5Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(vx5Var, View.TRANSLATION_X, f);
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
            this.i0.addListener(new qx5(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.w2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.z2 = 1.0f;
            ly9 ly9Var = this.H;
            ly9Var.setArcFade(1.0f);
            ly9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.v2 = ofFloat7;
            ofFloat7.addUpdateListener(new nx5(this, (byte) 0));
            this.v2.setStartDelay(140L);
            this.v2.setDuration(380L);
            this.v2.setInterpolator(i63.h);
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
        ex7.e().k(ex7.m1, 512);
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
        cz9 cz9Var;
        boolean z = this.b1;
        this.b1 = !z;
        iz9 iz9Var = this.W;
        if (iz9Var != null) {
            bz9 bz9Var = this.c0;
            cz9 cz9Var2 = null;
            if (bz9Var != null) {
                cz9Var = bz9Var.b;
            } else {
                cz9Var = null;
            }
            if (!z && cz9Var != null && cz9Var == (cz9Var2 = cz9.a)) {
                cz9Var2 = cz9.b;
            }
            iz9.E();
            if (iz9Var.B != cz9Var2) {
                iz9Var.B = cz9Var2;
                if (iz9Var.v != null) {
                    iz9Var.I();
                    iz9Var.u();
                    if (iz9Var.z && iz9Var.l0 == 3 && !iz9Var.D) {
                        if (iz9Var.m0 == 1) {
                            iz9Var.z = false;
                        }
                        iz9Var.a();
                        iz9Var.v();
                    }
                }
            }
        }
        this.v1 = this.j1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.u1 = currentAnimationTimeMillis;
        iz9 iz9Var2 = this.W;
        if (iz9Var2 != null) {
            float f2 = this.v1;
            if (this.b1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yx9 yx9Var = iz9Var2.l.v;
            if (yx9Var != null) {
                yx9Var.N1 = f2;
                yx9Var.O1 = f;
                yx9Var.M1 = currentAnimationTimeMillis;
                Handler handler = yx9Var.E;
                if (handler != null && !yx9Var.D1) {
                    yx9Var.D1 = true;
                    handler.post(yx9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        int i;
        tx5 tx5Var = this.I;
        if (tx5Var != null) {
            iz9 iz9Var = this.W;
            int i2 = 0;
            if (iz9Var != null && iz9Var.q()) {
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
                tx5Var.invalidate();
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
        hz9 hz9Var = this.b0;
        if (hz9Var != null) {
            int i = hz9Var.a;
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
        hz9 hz9Var;
        iz9 iz9Var = this.W;
        if (iz9Var != null && (hz9Var = this.b0) != null && this.c0 != null) {
            boolean z = !hz9Var.g;
            iz9.E();
            if (iz9Var.l0 == 3 && !iz9Var.D && iz9Var.m0 != 1) {
                iz9Var.z = z;
                iz9Var.a();
                iz9Var.v();
                c0();
            }
        }
    }

    public final void Z() {
        hz9 hz9Var;
        int min;
        Bitmap bitmap;
        iz9 iz9Var;
        ts1 ts1Var;
        iz9 iz9Var2 = this.W;
        if (iz9Var2 != null && (hz9Var = this.b0) != null) {
            int i = hz9Var.a;
            if (i == 3) {
                F();
            } else if (this.P0 && (i == 2 || i == 6)) {
                if (iz9Var2.y()) {
                    H(2);
                }
            } else if (i == 5) {
                if (this.J.isAvailable()) {
                    try {
                        min = Math.min(this.J.getWidth(), nm.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.J.getBitmap(min, min);
                        iz9Var = this.W;
                        iz9Var.getClass();
                        iz9.E();
                        if (iz9Var.l0 != 5 && iz9Var.T - iz9Var.S < iz9Var.t) {
                            iz9Var.Y++;
                            iz9Var.I = false;
                            iz9Var.o.b("resume requested: trim=" + iz9Var.S + ".." + iz9Var.T + ", sourceDurationMs=" + iz9Var.N);
                            iz9Var.B();
                            iz9Var.F(6);
                            iz9Var.j.execute(new li7(iz9Var, iz9Var.s(), iz9Var.c0, iz9Var.b0, iz9Var.d0, (byte) 18));
                            if (bitmap != null) {
                                this.K.animate().cancel();
                                this.K.setImageBitmap(bitmap);
                                this.K.setAlpha(1.0f);
                                this.Q0 = true;
                            }
                            this.e0 = null;
                            this.m0 = false;
                            this.P0 = true;
                            ex7.f(this.n).k(ex7.r2, new Object[0]);
                            a(true);
                            long j = this.b0.b;
                            by5 by5Var = this.c;
                            if (by5Var != null && (ts1Var = ((as1) by5Var).a.e0) != null && ts1Var.b2) {
                                ts1Var.a2 = j;
                                i02 i02Var = ts1Var.c1;
                                if (i02Var != null && i02Var.r) {
                                    i02Var.h = j;
                                    i02Var.invalidate();
                                }
                                e02 e02Var = ts1Var.d2;
                                if (e02Var != null && e02Var.f) {
                                    if (!e02Var.e) {
                                        long j2 = e02Var.h;
                                        if (j2 >= 0) {
                                            if (!e02Var.c) {
                                                e02Var.a = e02.a(Math.max(0L, j - j2));
                                            }
                                            e02Var.invalidate();
                                        }
                                    }
                                    e02Var.h = j;
                                    e02Var.a = 1.0f;
                                    e02Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = ts1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                }
                                n nVar = ts1Var.U7;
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
                iz9Var = this.W;
                iz9Var.getClass();
                iz9.E();
                if (iz9Var.l0 != 5) {
                }
            }
        }
    }

    public final void a0() {
        boolean z;
        bz9 bz9Var;
        hz9 hz9Var = this.b0;
        boolean z2 = false;
        if (hz9Var != null && hz9Var.a() && !this.t0) {
            z = true;
        } else {
            z = false;
        }
        this.M.setEnabled(z);
        if (z && (bz9Var = this.c0) != null && bz9Var.c != 1) {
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
        hz9 hz9Var = this.b0;
        if (hz9Var != null && hz9Var.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.D2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        hp4 hp4Var = this.N;
        if (z2 != z) {
            if (this.F2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.F2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.F2.setColor(-419441142);
                hp4Var.setForeground(new qd(this));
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
            ofFloat.addUpdateListener(new nx5(this, (byte) 2));
            this.E2.setDuration(220L);
            this.E2.setInterpolator(i63.h);
            this.E2.start();
        }
        iff iffVar = this.V;
        iffVar.a(!z, true);
        if (hp4Var.getDrawable() != iffVar) {
            hp4Var.setImageDrawable(iffVar);
        }
    }

    public final void d0() {
        ts1 ts1Var;
        hz9 hz9Var = this.b0;
        if (hz9Var != null) {
            long j = hz9Var.d;
            if (hz9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + hz9Var.b) - hz9Var.c);
                this.A0 = min;
                this.H.setProgress(((float) min) / ((float) j));
                if (this.B2 < 1.0f && this.f.A()) {
                    M(true, true);
                }
                by5 by5Var = this.c;
                if (by5Var != null && (ts1Var = ((as1) by5Var).a.e0) != null && ts1Var.b2) {
                    ts1Var.a2 = min;
                    i02 i02Var = ts1Var.c1;
                    if (i02Var != null && i02Var.r) {
                        i02Var.h = min;
                        i02Var.invalidate();
                    }
                    e02 e02Var = ts1Var.d2;
                    if (e02Var != null && e02Var.f) {
                        if (!e02Var.e) {
                            long j2 = e02Var.h;
                            if (j2 >= 0) {
                                if (!e02Var.c) {
                                    e02Var.a = e02.a(Math.max(0L, min - j2));
                                }
                                e02Var.invalidate();
                            }
                        }
                        e02Var.h = min;
                        e02Var.a = 1.0f;
                        e02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ts1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = ts1Var.U7;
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
            lff lffVar = this.S1;
            if (lffVar.h) {
                Rect rect = this.W0;
                lffVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (lffVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) lffVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (lffVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) lffVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    lffVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    mme mmeVar = this.L;
                    if (mmeVar != null && mmeVar.getVisibility() == 0 && mmeVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - mmeVar.getLeft()) - mmeVar.getTranslationX();
                        float top2 = (y2 - mmeVar.getTop()) - mmeVar.getTranslationY();
                        for (int i = 0; i < mmeVar.getChildCount(); i++) {
                            View childAt = mmeVar.getChildAt(i);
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
        mme mmeVar;
        float f3;
        float f4;
        float f5;
        float f6;
        iz9 iz9Var;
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
            ofFloat.addUpdateListener(new nx5(this, (byte) 5));
            ValueAnimator valueAnimator3 = this.w2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.w2.setInterpolator(i63.h);
            this.w2.start();
            zx5 zx5Var = this.f;
            if (!z && (bitmap = this.z0) != null && !bitmap.isRecycled()) {
                try {
                    zx5Var.v(Bitmap.createScaledBitmap(this.z0, nm.M(64.0f), nm.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (iz9Var = this.W) != null) {
                ArrayList n = iz9Var.n(Math.max(1L, getCurrentDurationMs()));
                if (!n.isEmpty()) {
                    zx5Var.b0(n);
                }
            }
            if (z) {
                f2 = this.B2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                mmeVar = this.L;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= mmeVar.getChildCount()) {
                    break;
                }
                View childAt = mmeVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                v51 v51Var = this.Y0;
                if (childAt == v51Var && !v51Var.isEnabled()) {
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
                startDelay.setDuration(j3).setInterpolator(i63.h).start();
                i2++;
                f8 = 0.0f;
            }
            lff lffVar = this.S1;
            if (lffVar.getVisibility() == 0) {
                lffVar.setOpen(false);
                lffVar.animate().cancel();
                ViewPropertyAnimator animate2 = lffVar.animate();
                if (z) {
                    f3 = mmeVar.getAlpha() * this.B2;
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
                startDelay2.setDuration(j2).setInterpolator(i63.h).start();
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
                    parentActivity = nm.X(getContext());
                }
                if (parentActivity != null) {
                    if (z) {
                        this.t2 = 0.0f;
                        this.u2 = 0;
                        this.s2 = kj0.q(parentActivity.getWindow(), new fn3(this, (byte) 21));
                        return;
                    }
                    kj0.p(parentActivity.getWindow(), this.s2);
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
    public ay5 getCameraContainer() {
        return this.y;
    }

    @Override
    public RectF getCameraRect() {
        sx5 sx5Var = this.J;
        int[] iArr = this.P;
        sx5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], sx5Var.getWidth() + i, sx5Var.getHeight() + iArr[1]);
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
        i63 i63Var;
        ValueAnimator valueAnimator = this.O2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J2, f);
        this.O2 = ofFloat;
        ofFloat.addUpdateListener(new nx5(this, (byte) 1));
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
            i63Var = i63.k;
        } else {
            i63Var = i63.h;
        }
        valueAnimator3.setInterpolator(i63Var);
        this.O2.start();
    }

    public final void j() {
        hz9 hz9Var;
        ydf ydfVar;
        if (this.W != null && (hz9Var = this.b0) != null && (ydfVar = this.e0) != null) {
            long j = hz9Var.b;
            long max = Math.max(0L, ydfVar.a);
            long j2 = this.e0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            iz9 iz9Var = this.W;
            iz9Var.getClass();
            iz9.E();
            if (iz9Var.l0 == 5) {
                long max2 = Math.max(0L, Math.min(iz9Var.N, max));
                long max3 = Math.max(max2, Math.min(iz9Var.N, j));
                if (max3 - max2 >= Math.min(800L, iz9Var.N)) {
                    iz9Var.S = max2;
                    iz9Var.T = max3;
                    fa4 fa4Var = iz9Var.e0;
                    if (fa4Var != null) {
                        fa4Var.l1(max2);
                    }
                    iz9Var.d.getClass();
                    iz9Var.v();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        sx5 sx5Var = this.J;
        if (sx5Var.getWidth() > 0 && sx5Var.getHeight() > 0) {
            Matrix matrix = this.Q;
            sx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.R;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / sx5Var.getWidth();
                float height = bitmap.getHeight() / sx5Var.getHeight();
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
            iz9 iz9Var = this.W;
            if (iz9Var != null && iz9Var.b()) {
                this.J1 = true;
                this.m2 = z3;
                if (z && !z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.n2 = z2;
                if (z2) {
                    f = Math.min(0.0f, this.f.g());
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
                cie cieVar = this.d0;
                if (cieVar != null) {
                    cieVar.d(true);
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
        hz9 hz9Var;
        if (this.W != null && (hz9Var = this.b0) != null && hz9Var.a == 5) {
            j();
            if (i == 0) {
                this.W.z();
            } else if (i == 1) {
                this.W.w();
            } else if (i == 2) {
                iz9 iz9Var = this.W;
                long j = f * ((float) this.b0.b);
                iz9Var.getClass();
                iz9.E();
                if (iz9Var.l0 == 5 && iz9Var.e0 != null) {
                    long j2 = iz9Var.S;
                    iz9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, iz9Var.T - 1), j)));
                    iz9Var.d.getClass();
                }
            }
        }
    }

    public final ydf o(File file, long j, c90 c90Var) {
        long j2;
        byte b;
        short s;
        ez9 ez9Var;
        ydf ydfVar = new ydf();
        ydfVar.a = -1L;
        ydfVar.b = -1L;
        ydfVar.r = j;
        if (c90Var == null) {
            j2 = file.length();
        } else {
            j2 = c90Var.a;
        }
        ydfVar.q = Math.max(1L, j2);
        ydfVar.s = true;
        iz9 iz9Var = this.W;
        if (iz9Var != null && (ez9Var = iz9Var.x) != null) {
            b = ez9Var.a;
        } else {
            b = 30;
        }
        ydfVar.n = b;
        gz9 gz9Var = this.a0;
        if (gz9Var == null) {
            s = 480;
        } else {
            s = gz9Var.a;
        }
        ydfVar.h = s;
        ydfVar.k = s;
        ydfVar.i = s;
        ydfVar.l = s;
        ydfVar.o = file.getAbsolutePath();
        if (c90Var != null) {
            ydfVar.x = (g6c) c90Var.b;
            ydfVar.y = (b6c) c90Var.c;
            ydfVar.z = (byte[]) c90Var.d;
            ydfVar.A = (byte[]) c90Var.e;
        }
        return ydfVar;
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
            post(new lx5(this, (byte) 0));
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
        int M = nm.M(32.0f);
        vx5 vx5Var = this.y;
        ((FrameLayout.LayoutParams) vx5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.O;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - nm.M(24.0f);
        if (this.K0 != C) {
            this.K0 = C;
            int i5 = C + (M << 1);
            vx5Var.getLayoutParams().width = i5;
            vx5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        hz9 hz9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.W != null && (hz9Var = this.b0) != null && hz9Var.a() && !this.a1 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.U0 = z;
        }
        if (this.U0) {
            int pointerCount = motionEvent.getPointerCount();
            rff rffVar = this.d2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                rffVar.d(obtain);
                obtain.recycle();
                this.U0 = false;
                return true;
            }
            if (actionMasked == 1 && (!rffVar.K || !rffVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                rffVar.d(obtain2);
                obtain2.recycle();
            } else {
                rffVar.d(motionEvent);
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
        lz9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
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
            iz9 iz9Var = this.W;
            if (iz9Var != null) {
                iz9Var.A();
                this.W = null;
            }
        }
        cie cieVar = this.d0;
        if (cieVar != null && !this.h0) {
            cieVar.d(!this.o0);
            this.d0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        hz9 hz9Var;
        boolean z;
        int i;
        if (this.f0 != null && !this.g0 && this.W != null && (hz9Var = this.b0) != null) {
            int i2 = hz9Var.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            iz9 iz9Var = this.W;
            boolean z2 = this.n0;
            boolean z3 = !z2;
            iz9Var.getClass();
            iz9.E();
            int i3 = iz9Var.l0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                iz9Var.o.b("finish requested: state=" + y69.B(iz9Var.l0) + ", includeAudio=" + z3 + ", durationMs=" + iz9Var.o() + ", trim=" + iz9Var.S + ".." + iz9Var.T);
                iz9Var.G = z3;
                if (iz9Var.l0 == 3) {
                    iz9Var.N = iz9Var.o();
                    iz9Var.F = true;
                    iz9Var.h();
                    iz9Var.i.removeCallbacks(iz9Var.f0);
                    iz9Var.F(7);
                    boolean b0 = iz9Var.l.b0();
                    iz9Var.J = b0;
                    if (!b0) {
                        iz9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    iz9Var.C();
                    iz9Var.F(7);
                    if (!iz9Var.s() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (iz9Var.s()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    iz9Var.j.execute(new zt7(iz9Var, iz9Var.c0, z, iz9Var.d0, z3, i, iz9Var.b0));
                }
                z4 = true;
            }
            this.g0 = z4;
        }
    }

    public final void s() {
        if (this.H0) {
            rff rffVar = this.d2;
            pff pffVar = rffVar.M;
            if (rffVar.x) {
                rffVar.x = false;
                rffVar.removeCallbacks(pffVar);
                rffVar.postDelayed(pffVar, 2000L);
                rffVar.invalidate();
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
            this.j0.addUpdateListener(new nx5(this, (byte) 3));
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
        mme mmeVar = this.L;
        mmeVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(mmeVar);
        vx5 vx5Var = this.y;
        vx5Var.setAlpha(0.0f);
        vx5Var.setScaleX(0.1f);
        vx5Var.setScaleY(0.1f);
        vx5Var.setTranslationX(0.0f);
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
            ug4.g(e, true);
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
        ofFloat.addUpdateListener(new gn(this, alpha, f, f3, f2, (byte) 3));
        this.R2.setDuration(250L);
        this.R2.setInterpolator(i63.h);
        this.R2.start();
    }

    public final boolean u() {
        iz9 iz9Var;
        yx9 yx9Var;
        if (this.d1 > 0.001f || this.j1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.R1 || ((iz9Var = this.W) != null && (yx9Var = iz9Var.l.v) != null && yx9Var.J1)) && !this.P1 && uptimeMillis >= this.Q1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        q();
        vx5 vx5Var = this.y;
        vx5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        vx5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.s0) {
            return;
        }
        this.s0 = false;
        ux5 ux5Var = this.K;
        ux5Var.invalidate();
        ux5Var.animate().cancel();
        ux5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(i63.j).start();
    }

    public final void x(boolean z) {
        if (!this.Q0) {
            return;
        }
        this.Q0 = false;
        ux5 ux5Var = this.K;
        ux5Var.animate().cancel();
        if (z) {
            ux5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(i63.j).start();
        } else {
            ux5Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        if (!ix9.G(getContext())) {
            iz9 iz9Var = this.W;
            if (iz9Var != null) {
                ix9 ix9Var = iz9Var.l;
                int i = ix9Var.s1;
                if (!ix9Var.m0 || ix9Var.o0) {
                    if (i == 0 || i > ix9Var.e) {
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
        hz9 hz9Var = this.b0;
        if (hz9Var != null) {
            int i = hz9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
