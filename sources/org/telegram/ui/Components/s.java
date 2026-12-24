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
public final class s extends y36 {
    public static final OvershootInterpolator M2 = new OvershootInterpolator(1.1f);
    public float A0;
    public final RectF A1;
    public boolean A2;
    public float B0;
    public final RectF B1;
    public float B2;
    public float C0;
    public final Matrix C1;
    public float C2;
    public float D0;
    public final Paint D1;
    public float D2;
    public int E0;
    public boolean E1;
    public float E2;
    public int F0;
    public boolean F1;
    public int F2;
    public boolean G0;
    public int G1;
    public final Paint G2;
    public final me H;
    public boolean H0;
    private final Path H1;
    public ValueAnimator H2;
    public final p36 I;
    public float I0;
    public float I1;
    public final View I2;
    public final q36 J;
    public int J0;
    public float J1;
    public io0 J2;
    public final z8c K;
    public long K0;
    public float K1;
    public ValueAnimator K2;
    public final lt4 L;
    public boolean L0;
    public boolean L1;
    public int L2;
    public final lt4 M;
    public boolean M0;
    public long M1;
    public final ImageView N;
    public final i36 N0;
    public long N1;
    public final int[] O;
    public boolean O0;
    public final z1d O1;
    public final Matrix P;
    public boolean P0;
    public float P1;
    public final float[] Q;
    public boolean Q0;
    public int Q1;
    public final Paint R;
    public boolean R0;
    public final float[] R1;
    public final int[] S;
    public final Rect S0;
    public final float[] S1;
    public final w1d T;
    public int T0;
    public boolean T1;
    public final w1d U;
    public final d71 U0;
    public boolean U1;
    public f7a V;
    public final s1d V0;
    public volatile float[] V1;
    public d7a W;
    public boolean W0;
    private final Path W1;
    public boolean X0;
    public long X1;
    public byte Y0;
    public final m36 Y1;
    public float Z0;
    public final f2d Z1;
    public e7a a0;
    public float a1;
    public float a2;
    public x6a b0;
    public float b1;
    public ValueAnimator b2;
    public p4c c0;
    public float c1;
    public final int[] c2;
    public n0d d0;
    public float d1;
    public final v1d d2;
    public s36 e0;
    public float e1;
    public final RectF e2;
    public final u36 f;
    public boolean f0;
    public float f1;
    public final RectF f2;
    public boolean g0;
    public boolean g1;
    public boolean g2;
    public final h8c h;
    public AnimatorSet h0;
    public boolean h1;
    public boolean h2;
    public ValueAnimator i0;
    public float i1;
    public boolean i2;
    public ValueAnimator j0;
    public float j1;
    public boolean j2;
    public boolean k0;
    public float k1;
    public float k2;
    public boolean l0;
    public float l1;
    public Bitmap l2;
    public boolean m0;
    public long m1;
    public long m2;
    public final int n;
    public boolean n0;
    public VelocityTracker n1;
    public float n2;
    public boolean o0;
    public boolean o1;
    public ValueAnimator o2;
    public int p0;
    public final m36 p1;
    public ValueAnimator p2;
    public int q0;
    public long q1;
    public boolean q2;
    public final int r;
    public boolean r0;
    public float r1;
    public boolean r2;
    public final boolean s;
    public boolean s0;
    public Bitmap s1;
    public float s2;
    public boolean t0;
    public long t1;
    public final int[] t2;
    public boolean u0;
    public float u1;
    public float u2;
    public boolean v0;
    public float v1;
    public final oo4 v2;
    public final View w;
    public long w0;
    public float w1;
    public float w2;
    public final r36 x;
    public int x0;
    public float x1;
    public ValueAnimator x2;
    public final i6a y;
    public Bitmap y0;
    public float y1;
    public GradientDrawable y2;
    public long z0;
    public float z1;
    public o36 z2;

    public s(Context context, u36 u36Var, h8c h8cVar, boolean z) {
        super(context);
        boolean z2;
        this.n = hwc.w0;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        this.N0 = new i36(this, (byte) 1);
        this.S0 = new Rect();
        this.b1 = 0.71f;
        this.c1 = 0.29f;
        this.p1 = new m36(this, (byte) 1);
        this.A1 = new RectF();
        this.B1 = new RectF();
        this.C1 = new Matrix();
        this.D1 = new Paint(3);
        this.H1 = new Path();
        this.R1 = new float[512];
        this.S1 = new float[512];
        this.W1 = new Path();
        this.Y1 = new m36(this, (byte) 0);
        this.a2 = 1.0f;
        this.c2 = new int[2];
        this.e2 = new RectF();
        this.f2 = new RectF();
        this.k2 = Float.NaN;
        this.n2 = Float.NaN;
        this.q2 = true;
        this.s2 = 1.0f;
        this.t2 = new int[2];
        this.u2 = 1.0f;
        this.v2 = new oo4(this, (byte) 11);
        this.B2 = pq7.f1().getFloat("vm_flash_level", 1.0f);
        this.F2 = -1;
        this.G2 = new Paint(1);
        this.L2 = -1;
        this.f = u36Var;
        this.h = h8cVar;
        this.r = u36Var.getClassGuid();
        this.s = u36Var.B();
        this.w = u36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.I2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, mgf.e(-1, -1, 119));
        r36 r36Var = new r36(this, context);
        this.x = r36Var;
        i6a i6aVar = new i6a(context);
        this.y = i6aVar;
        me meVar = new me((byte) 28, context, this);
        this.H = meVar;
        p36 p36Var = new p36((byte) 0, context, this);
        p36Var.setOpaque(false);
        p36Var.setClickable(true);
        p36Var.setCameraDistance(cn.M(8000.0f));
        this.I = p36Var;
        meVar.addView(p36Var, mgf.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        q36 q36Var = new q36(this, context, paint);
        this.J = q36Var;
        q36Var.setOutlineProvider(new co0(this, (byte) 6));
        q36Var.setClipToOutline(true);
        meVar.addView(q36Var, mgf.e(-1, -1, 119));
        f2d f2dVar = new f2d(context);
        this.Z1 = f2dVar;
        f2dVar.setListener(new j36(this));
        meVar.addView(f2dVar, mgf.e(-1, -1, 119));
        i6aVar.addView(meVar, mgf.d(-1, -1.0f, 119, 32.0f, 32.0f, 32.0f, 32.0f));
        i6aVar.setArcInset(cn.M(32.0f));
        if (h8cVar != null && h8cVar.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        i6aVar.setDayTheme(z2);
        r36Var.addView(i6aVar, mgf.e(-1, -1, 119));
        int i = cn.v;
        addView(r36Var, new FrameLayout.LayoutParams(i, i, 49));
        v1d v1dVar = new v1d(context);
        this.d2 = v1dVar;
        v1dVar.a = new x44(this, u36Var, (byte) 11);
        addView(v1dVar, mgf.e(-1, -1, 119));
        z8c z8cVar = new z8c((byte) 8, context, this);
        this.K = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setClipChildren(false);
        z8cVar.setClipToPadding(false);
        addView(z8cVar, mgf.e(-2, 50, 51));
        ?? imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(xo6.M0(2131754747, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                e7a e7aVar;
                boolean z3;
                e7a e7aVar2;
                int i2;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                return;
                            }
                            v5a v5aVar = sVar.V.l.v;
                            if (v5aVar != null) {
                                v5aVar.O0 = true;
                                v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f7a f7aVar = sVar.V;
                            f7aVar.getClass();
                            f7a.C();
                            if (!f7aVar.q()) {
                                if (f7aVar.u != y6aVar2) {
                                    f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                    f7aVar.u = y6aVar2;
                                    int i3 = f7aVar.k0;
                                    if (i3 == 3 || i3 == 2) {
                                        boolean z5 = f7aVar.z;
                                        f7aVar.g();
                                        if (z5 && f7aVar.k0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f7aVar.A = z3;
                                        d5a d5aVar = f7aVar.l;
                                        d5aVar.E = y6aVar2;
                                        Handler handler = d5aVar.n;
                                        if (d5aVar.V && handler != null) {
                                            handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                            z4 = true;
                                        }
                                        f7aVar.D = z4;
                                    }
                                    f7aVar.t();
                                    f7aVar.u();
                                }
                                w1d w1dVar2 = sVar.T;
                                w1dVar2.o = w1dVar2.n;
                                w1dVar2.p += 180.0f;
                                w1dVar2.q = SystemClock.uptimeMillis();
                                w1dVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sVar.V();
                        return;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z6 = sVar.W0;
                            sVar.W0 = !z6;
                            if (z6 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar = sVar.V0;
                            if (s1dVar != null) {
                                s1dVar.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            return;
                        }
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
                e7a e7aVar;
                boolean z3;
                e7a e7aVar2;
                int i2;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                return;
                            }
                            v5a v5aVar = sVar.V.l.v;
                            if (v5aVar != null) {
                                v5aVar.O0 = true;
                                v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f7a f7aVar = sVar.V;
                            f7aVar.getClass();
                            f7a.C();
                            if (!f7aVar.q()) {
                                if (f7aVar.u != y6aVar2) {
                                    f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                    f7aVar.u = y6aVar2;
                                    int i3 = f7aVar.k0;
                                    if (i3 == 3 || i3 == 2) {
                                        boolean z5 = f7aVar.z;
                                        f7aVar.g();
                                        if (z5 && f7aVar.k0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f7aVar.A = z3;
                                        d5a d5aVar = f7aVar.l;
                                        d5aVar.E = y6aVar2;
                                        Handler handler = d5aVar.n;
                                        if (d5aVar.V && handler != null) {
                                            handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                            z4 = true;
                                        }
                                        f7aVar.D = z4;
                                    }
                                    f7aVar.t();
                                    f7aVar.u();
                                }
                                w1d w1dVar2 = sVar.T;
                                w1dVar2.o = w1dVar2.n;
                                w1dVar2.p += 180.0f;
                                w1dVar2.q = SystemClock.uptimeMillis();
                                w1dVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sVar.V();
                        return;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z6 = sVar.W0;
                            sVar.W0 = !z6;
                            if (z6 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar = sVar.V0;
                            if (s1dVar != null) {
                                s1dVar.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            return;
                        }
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
                throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        z8cVar.addView((View) imageView2, mgf.o(50, 50));
        z8cVar.addView((View) imageView, mgf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        anf.b(imageView2, 0.08f, 1.4f);
        anf.b(imageView, 0.08f, 1.4f);
        s1d s1dVar = new s1d();
        this.V0 = s1dVar;
        s1dVar.s = cn.M(22.0f);
        if (h8cVar != null && h8cVar.a()) {
            s1dVar.i = -3092272;
            s1dVar.j = -13853712;
            s1dVar.invalidateSelf();
        }
        d71 d71Var = new d71(context, (byte) 3);
        this.U0 = d71Var;
        d71Var.setScaleType(scaleType);
        d71Var.setImageDrawable(s1dVar);
        d71Var.setContentDescription("Dual camera");
        I(false, false);
        d71Var.setOnClickListener(new View.OnClickListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                e7a e7aVar;
                boolean z3;
                e7a e7aVar2;
                int i2;
                byte b = r2;
                boolean z4 = false;
                s sVar = this.b;
                switch (b) {
                    case 0:
                        if (sVar.V != null && (e7aVar = sVar.a0) != null && sVar.b0 != null && e7aVar.a() && !sVar.s0) {
                            y6a y6aVar = sVar.b0.a;
                            y6a y6aVar2 = y6a.a;
                            if (y6aVar == y6aVar2) {
                                y6aVar2 = y6a.b;
                            }
                            if (sVar.W0 && sVar.Z0 > 0.95f) {
                                sVar.R();
                                w1d w1dVar = sVar.T;
                                w1dVar.o = w1dVar.n;
                                w1dVar.p += 180.0f;
                                w1dVar.q = SystemClock.uptimeMillis();
                                w1dVar.invalidateSelf();
                                return;
                            }
                            v5a v5aVar = sVar.V.l.v;
                            if (v5aVar != null) {
                                v5aVar.O0 = true;
                                v5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                            }
                            f7a f7aVar = sVar.V;
                            f7aVar.getClass();
                            f7a.C();
                            if (!f7aVar.q()) {
                                if (f7aVar.u != y6aVar2) {
                                    f7aVar.o.b("camera facing requested: " + f7aVar.u + " -> " + y6aVar2 + ", state=" + dg9.B(f7aVar.k0));
                                    f7aVar.u = y6aVar2;
                                    int i3 = f7aVar.k0;
                                    if (i3 == 3 || i3 == 2) {
                                        boolean z5 = f7aVar.z;
                                        f7aVar.g();
                                        if (z5 && f7aVar.k0 == 3) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        f7aVar.A = z3;
                                        d5a d5aVar = f7aVar.l;
                                        d5aVar.E = y6aVar2;
                                        Handler handler = d5aVar.n;
                                        if (d5aVar.V && handler != null) {
                                            handler.post(new hw9(d5aVar, y6aVar2, (byte) 13));
                                            z4 = true;
                                        }
                                        f7aVar.D = z4;
                                    }
                                    f7aVar.t();
                                    f7aVar.u();
                                }
                                w1d w1dVar2 = sVar.T;
                                w1dVar2.o = w1dVar2.n;
                                w1dVar2.p += 180.0f;
                                w1dVar2.q = SystemClock.uptimeMillis();
                                w1dVar2.invalidateSelf();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        sVar.V();
                        return;
                    default:
                        if (sVar.V != null && (e7aVar2 = sVar.a0) != null && e7aVar2.a()) {
                            boolean z6 = sVar.W0;
                            sVar.W0 = !z6;
                            if (z6 && !sVar.X0 && sVar.Z0 > 0.95f && sVar.f1 < 0.001f) {
                                p36 p36Var2 = sVar.I;
                                int width = p36Var2.getWidth();
                                int height = p36Var2.getHeight();
                                if (width > 0 && height > 0 && p36Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = p36Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.b1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.c1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.b1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.c1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 >= 4 && (i2 = min2 - max2) >= 4) {
                                                Bitmap bitmap2 = sVar.s1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.s1 = Bitmap.createBitmap(bitmap, max, max2, i6, i2);
                                                bitmap.recycle();
                                                sVar.A1.set(0.0f, 0.0f, sVar.s1.getWidth(), sVar.s1.getHeight());
                                                sVar.u1 = ((max + min) / 2.0f) / f;
                                                sVar.v1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.w1 = (i6 / 2.0f) / f;
                                                sVar.x1 = sVar.I1;
                                                sVar.y1 = sVar.J1;
                                                sVar.z1 = sVar.K1;
                                                Paint paint2 = sVar.D1;
                                                Bitmap bitmap3 = sVar.s1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.t1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.a1 = 0.0f;
                                                sVar.Z0 = 0.0f;
                                                sVar.F();
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
                                                }
                                            } else {
                                                bitmap.recycle();
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.s1 = null;
                                    }
                                }
                            }
                            if (!sVar.W0 && sVar.X0) {
                                sVar.R();
                            }
                            sVar.T();
                            s1d s1dVar2 = sVar.V0;
                            if (s1dVar2 != null) {
                                s1dVar2.a(sVar.W0);
                            }
                            try {
                                sVar.U0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.Q();
                            return;
                        }
                        return;
                }
            }
        });
        z8cVar.addView(d71Var, mgf.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        anf.b(d71Var, 0.08f, 1.4f);
        z1d z1dVar = new z1d(context);
        this.O1 = z1dVar;
        if (h8cVar != null && h8cVar.a()) {
            z1dVar.w = -3092272;
            z1dVar.x = -855310;
        }
        int i2 = pq7.f1().getInt("vm_last_shape", 0);
        this.Q1 = i2;
        z1dVar.setSelected(i2);
        z1dVar.setListener(new ei3(this));
        addView(z1dVar, mgf.e(166, 50, 51));
        w1d w1dVar = new w1d(1);
        this.T = w1dVar;
        imageView.setImageDrawable(w1dVar);
        w1d w1dVar2 = new w1d(0);
        this.U = w1dVar2;
        w1dVar2.a(true, false);
        imageView2.setImageDrawable(w1dVar2);
        Z();
        if (z && h8cVar != null && !h8cVar.a()) {
            imageView.setInvert(0.75f);
            imageView2.setInvert(0.75f);
        }
        ImageView imageView3 = new ImageView(context);
        this.N = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232835);
        imageView3.setAlpha(0.0f);
        addView(imageView3, mgf.e(48, 48, 17));
        p36Var.setOnTouchListener(new View.OnTouchListener(this) {
            public final s b;

            {
                this.b = this;
            }

            @Override
            public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        super.setVisibility(4);
    }

    public static float G(float f, float f2, float f3) {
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

    public static float[] M(float f, float f2, float f3, float f4, float f5, float f6) {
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
        e7a e7aVar;
        f7a f7aVar = this.V;
        if (f7aVar != null && (e7aVar = this.a0) != null) {
            if (e7aVar.a == 3) {
                return f7aVar.n();
            }
            return e7aVar.b;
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
            float f = this.n2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.n2 = attributes.preferredRefreshRate;
                }
                if (attributes.preferredRefreshRate != 60.0f) {
                    attributes.preferredRefreshRate = 60.0f;
                } else {
                    return;
                }
            } else if (Float.isNaN(f)) {
                return;
            } else {
                attributes.preferredRefreshRate = this.n2;
                this.n2 = Float.NaN;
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
        i36 i36Var = this.N0;
        if (z) {
            zl2.e().a(30, i36Var);
        } else {
            zl2.e().h(i36Var);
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
                t(1.0f, f2, Math.max(0.1f, this.B2));
            } else if (!Float.isNaN(f)) {
                float f3 = this.I0;
                this.I0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f3);
            }
        }
    }

    public void setShapeMorphByView(boolean z) {
        me meVar = this.H;
        if (this.L1 != z) {
            this.L1 = z;
            if (z) {
                f7a f7aVar = this.V;
                if (f7aVar != null) {
                    d5a d5aVar = f7aVar.l;
                    d5aVar.t1 = true;
                    v5a v5aVar = d5aVar.v;
                    if (v5aVar != null) {
                        v5aVar.Z1 = true;
                    }
                }
            } else {
                this.M1 = SystemClock.uptimeMillis() + 150;
                f7a f7aVar2 = this.V;
                if (f7aVar2 != null) {
                    d5a d5aVar2 = f7aVar2.l;
                    d5aVar2.t1 = false;
                    v5a v5aVar2 = d5aVar2.v;
                    if (v5aVar2 != null) {
                        v5aVar2.Z1 = false;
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
        q36 q36Var;
        boolean z3 = false;
        if (this.V1 == null) {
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
        this.V1 = fArr;
        if (z3 && (q36Var = this.J) != null) {
            q36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        v1d v1dVar = this.d2;
        if (v1dVar != null) {
            v1dVar.setShape(fArr);
        }
        i6a i6aVar = this.y;
        if (i6aVar != null) {
            i6aVar.setShapeRadii(fArr);
        }
        f2d f2dVar = this.Z1;
        if (f2dVar != null) {
            f2dVar.setShape(fArr);
        }
    }

    public final void A() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            tk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            X();
        }
    }

    public final int B(int i, int i2) {
        int i3;
        int M = cn.M(24.0f) + cn.m;
        int M3 = i2 - cn.M(250.0f);
        u36 u36Var = this.f;
        int[] iArr = this.S;
        boolean T = u36Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M4 = ((i6 - iArr[1]) - ((int) (cn.M(44.0f) * 1.5f))) - cn.M(20.0f);
            i3 = (i5 - iArr[0]) - (cn.M(44.0f) / 2);
            i4 = (i6 - iArr[1]) - (cn.M(44.0f) / 2);
            M3 = M4;
        } else {
            i3 = 0;
        }
        int M5 = M3 - cn.M(16.0f);
        int max = Math.max(cn.M(160.0f), Math.min(cn.M(370.0f), Math.min(i - cn.M(32.0f), M5 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M5 - max));
        if (T) {
            int M6 = (i4 - cn.M(16.0f)) - M;
            int min2 = Math.min(y50.z(32.0f, i, cn.M(370.0f)), Math.min(((i3 - cn.M(16.0f)) << 1) - i, M6));
            if (min2 > max) {
                min = j19.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.T0 = min;
        return max;
    }

    public final void C() {
        e7a e7aVar;
        if (this.V != null && (e7aVar = this.a0) != null && e7aVar.a == 3) {
            E(2);
            this.V.w();
        }
    }

    public final void D() {
        int i;
        u36 u36Var = this.f;
        int[] iArr = this.S;
        boolean T = u36Var.T(iArr);
        z1d z1dVar = this.O1;
        z8c z8cVar = this.K;
        if (!T) {
            z8cVar.setTranslationX(cn.M(16.0f) - cn.M(3.0f));
            z8cVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - cn.M(87.0f));
            z1dVar.setVisibility(8);
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i3 - iArr[1]) - cn.M(25.0f);
        int M3 = cn.M(16.0f);
        float M4 = M3 - cn.M(3.0f);
        this.P1 = M4;
        if (z1dVar.h) {
            i = -(cn.M(160.0f) - cn.M(44.0f));
        } else {
            i = 0;
        }
        z8cVar.setTranslationX(M4 + i);
        z8cVar.setTranslationY(M);
        int M5 = (i2 - iArr[0]) - cn.M(22.0f);
        int i4 = 0;
        for (int i5 = 0; i5 < z8cVar.getChildCount(); i5++) {
            if (z8cVar.getChildAt(i5).getVisibility() != 8) {
                i4++;
            }
        }
        int i6 = i4 + 1;
        int max = Math.max(cn.M(12.0f), ((M5 - M3) - (cn.M(44.0f) * i6)) / Math.max(1, i6));
        z1dVar.setTranslationX(cn.M(3.0f) + ((M5 - max) - z1dVar.getLayoutParams().width));
        z1dVar.setTranslationY(z8cVar.getTranslationY());
        for (int i7 = 1; i7 < z8cVar.getChildCount(); i7++) {
            View childAt = z8cVar.getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - cn.M(6.0f)) {
                layoutParams.leftMargin = max - cn.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void E(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        j38.f(this.n).k(j38.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void F() {
        boolean z;
        if (this.V != null) {
            float max = Math.max(0.0f, this.Z0);
            byte b = this.Y0;
            float b2 = omf.b(0.3f, b);
            float c = omf.c(0.3f, b);
            float z2 = rl4.z(this.b1, b2, max, b2);
            float z3 = rl4.z(this.c1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            int i = 0;
            if (max <= 0.001f && this.f1 <= 0.001f) {
                z = false;
            } else {
                z = true;
            }
            if (z && !this.E1) {
                this.N1 = SystemClock.uptimeMillis() + 150;
                me meVar = this.H;
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            this.E1 = z;
            f7a f7aVar = this.V;
            float f2 = this.f1;
            v5a v5aVar = f7aVar.l.v;
            if (v5aVar != null) {
                v5aVar.m0 = z2;
                v5aVar.n0 = z3;
                v5aVar.o0 = f;
                v5aVar.p0 = 1.0f;
                v5aVar.q0 = f2;
                v5aVar.l0 = z;
                if (z && (z2 != v5aVar.V1 || z3 != v5aVar.W1 || f != v5aVar.X1)) {
                    v5aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                v5aVar.V1 = z2;
                v5aVar.W1 = z3;
                v5aVar.X1 = f;
                Handler handler = v5aVar.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || v5aVar.Y1 > SystemClock.uptimeMillis()) && !v5aVar.D1)) {
                    v5aVar.D1 = true;
                    handler.post(v5aVar.K1);
                }
            }
            f7a f7aVar2 = this.V;
            boolean z4 = this.W0;
            boolean z5 = this.X0;
            j5a j5aVar = f7aVar2.m;
            if (z5) {
                i = 2;
            }
            j5aVar.b = (z4 ? 1 : 0) | i;
            this.V.m.c = this.Y0;
            f7a f7aVar3 = this.V;
            boolean z6 = this.g1;
            float f3 = this.b1;
            float f4 = this.c1;
            f7aVar3.m.e = f3;
            f7aVar3.m.f = f4;
            f7aVar3.m.d = z6;
            this.I1 = z2;
            this.J1 = z3;
            this.K1 = f;
            me meVar2 = this.H;
            if (meVar2 != null) {
                meVar2.invalidate();
            }
        }
    }

    public final void H(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.V != null && this.a0 != null) {
            if (i == 3) {
                C();
            } else if ((i == 1 || i == 4) && this.e0 == null) {
                long currentDurationMs = getCurrentDurationMs();
                if (currentDurationMs < 800) {
                    j38.f(this.n).k(j38.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    l(false);
                    return;
                }
                if (this.a0.a == 3) {
                    E(5);
                }
                this.e0 = new s36(i2, i3, j, j2, z);
                this.r2 = true;
                this.q2 = false;
                this.Z1.setShown(false);
                z8c z8cVar = this.K;
                z8cVar.animate().cancel();
                for (int i4 = 0; i4 < z8cVar.getChildCount(); i4++) {
                    View childAt = z8cVar.getChildAt(i4);
                    childAt.animate().cancel();
                    childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(m93.h).start();
                }
                z1d z1dVar = this.O1;
                z1dVar.setOpen(false);
                z1dVar.animate().cancel();
                ViewPropertyAnimator duration = z1dVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z8cVar, View.ALPHA, 0.0f);
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(m93Var);
                ofFloat.start();
                r();
            }
        }
    }

    public final void I(boolean z, boolean z2) {
        int i;
        float f;
        boolean z3 = false;
        if (this.s) {
            i = 8;
        } else {
            i = 0;
        }
        d71 d71Var = this.U0;
        d71Var.setVisibility(i);
        d71Var.setEnabled(z);
        d71Var.setClickable(z);
        d71Var.animate().cancel();
        float f2 = 0.0f;
        if (this.q2 && this.u2 > 0.0f) {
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
            d71Var.animate().alpha(f4).scaleX(f3).scaleY(f3).setStartDelay(0L).setDuration(220L).setInterpolator(m93.g).start();
            return;
        }
        d71Var.setAlpha(f4);
        d71Var.setScaleX(f3);
        d71Var.setScaleY(f3);
    }

    public final void J(boolean z, boolean z2) {
        float f;
        long j;
        long j2;
        m93 m93Var;
        float f2;
        TimeInterpolator timeInterpolator;
        float f3;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.u2 != f) {
            this.u2 = f;
            if (this.q2) {
                z8c z8cVar = this.K;
                int childCount = z8cVar.getChildCount();
                int i = 0;
                while (true) {
                    j = 160;
                    j2 = 0;
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = z8cVar.getChildAt(i);
                    childAt.animate().cancel();
                    float f4 = 0.45f;
                    d71 d71Var = this.U0;
                    float f5 = 0.6f;
                    if (!z2) {
                        childAt.setAlpha(((childAt != d71Var || d71Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                        ViewPropertyAnimator alpha = childAt.animate().alpha(((childAt != d71Var || d71Var.isEnabled()) ? 1.0f : 1.0f) * f);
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
                            timeInterpolator = M2;
                        } else {
                            timeInterpolator = m93.h;
                        }
                        duration.setInterpolator(timeInterpolator).start();
                    }
                    i++;
                }
                z1d z1dVar = this.O1;
                if (z1dVar.getVisibility() == 0) {
                    z1dVar.animate().cancel();
                    if (z2) {
                        ViewPropertyAnimator alpha2 = z1dVar.animate().alpha(z8cVar.getAlpha() * f);
                        if (z) {
                            j2 = 50;
                        }
                        ViewPropertyAnimator startDelay2 = alpha2.setStartDelay(j2);
                        if (z) {
                            j = 240;
                        }
                        ViewPropertyAnimator duration2 = startDelay2.setDuration(j);
                        if (z) {
                            m93Var = m93.g;
                        } else {
                            m93Var = m93.h;
                        }
                        duration2.setInterpolator(m93Var).start();
                        return;
                    }
                    z1dVar.setAlpha(z8cVar.getAlpha() * f);
                }
            }
        }
    }

    public final boolean K() {
        if (!this.W0 && this.Z0 <= 0.001f) {
            return true;
        }
        return false;
    }

    public final void L() {
        setDisplayRate(true);
        int i = 8;
        if (this.V != null) {
            if (this.F1) {
                this.G1++;
                v1d v1dVar = this.d2;
                if (v1dVar != null) {
                    v1dVar.Q = false;
                    v1dVar.S = null;
                    v1dVar.W = null;
                    v1dVar.a0 = null;
                    v1dVar.b();
                    v1dVar.setVisibility(8);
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
        this.F1 = false;
        this.p0 = 0;
        this.h2 = false;
        this.k2 = Float.NaN;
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
        q36 q36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                q36Var.setImageBitmap(bitmap);
            } else {
                q36Var.setImageResource(2131231501);
            }
            this.r0 = true;
            q36Var.animate().cancel();
            q36Var.setAlpha(1.0f);
            q36Var.invalidate();
        }
        this.c0 = new p4c(this.n, this.s);
        this.W = (d7a) s5e.b.a();
        w6a w6aVar = new w6a(getContext(), this.I);
        w6aVar.c = new File(org.telegram.messenger.a.h(), "cache");
        w6aVar.d = (y6a) s5e.g.a();
        w6aVar.e = this.W;
        w6aVar.h = s5e.e.a();
        w6aVar.f = (z6a) s5e.c.a();
        w6aVar.g = (a7a) s5e.d.a();
        w6aVar.i = s5e.f.a();
        boolean z = this.s;
        w6aVar.j = z;
        w6aVar.k = !z;
        oo4 oo4Var = this.v2;
        w6aVar.l = oo4Var;
        p4c p4cVar = this.c0;
        w6aVar.m = p4cVar;
        w6aVar.n = new j36(this);
        if (w6aVar.d != null) {
            if (w6aVar.e != null) {
                if (w6aVar.h > 0) {
                    if (w6aVar.f != null) {
                        if (w6aVar.g != null) {
                            if (oo4Var != null) {
                                if (p4cVar != null) {
                                    this.V = new f7a(w6aVar);
                                    MediaController.x().W(true);
                                    f7a f7aVar = this.V;
                                    f7aVar.getClass();
                                    f7a.C();
                                    f25 f25Var = f7a.m0;
                                    if (f25Var != null) {
                                        f25Var.run();
                                    }
                                    if (f7aVar.k0 == 1) {
                                        try {
                                            f7aVar.o.b("start requested");
                                            f7aVar.e(true);
                                            f7aVar.D(2);
                                            f7aVar.l.Y(f7aVar.c0, 0L, f7aVar.u);
                                        } catch (Exception e) {
                                            f7aVar.k(e);
                                        }
                                    }
                                    this.x.setRotation(0.0f);
                                    this.x.setTranslationZ(0.0f);
                                    this.x.setTranslationX(0.0f);
                                    this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                                    s1d s1dVar = this.V0;
                                    this.W0 = false;
                                    this.X0 = false;
                                    this.f1 = 0.0f;
                                    this.a1 = 0.0f;
                                    this.Z0 = 0.0f;
                                    this.q1 = 0L;
                                    Bitmap bitmap2 = this.s1;
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                        this.s1 = null;
                                        this.D1.setShader(null);
                                    }
                                    this.L2 = -1;
                                    this.Y0 = (byte) 0;
                                    this.b1 = omf.b(0.44f, 0);
                                    this.c1 = omf.c(0.44f, 0);
                                    this.e1 = 0.0f;
                                    this.d1 = 0.0f;
                                    this.h1 = false;
                                    this.g1 = false;
                                    if (s1dVar != null) {
                                        s1dVar.a(false);
                                        s1dVar.b(0);
                                    }
                                    if (this.U0 != null) {
                                        I(false, false);
                                    }
                                    this.a2 = 1.0f;
                                    this.Z1.setShown(false);
                                    this.Z1.setRatio(1.0f);
                                    if (this.s) {
                                        this.Q1 = 0;
                                    }
                                    this.V.m.a = this.Q1;
                                    z1d z1dVar = this.O1;
                                    if (!this.s) {
                                        i = 0;
                                    }
                                    z1dVar.setVisibility(i);
                                    this.O1.setOpen(false);
                                    this.O1.setSelected(this.Q1);
                                    this.O1.animate().cancel();
                                    this.O1.setAlpha(1.0f);
                                    this.O1.setScaleX(1.0f);
                                    this.O1.setScaleY(1.0f);
                                    this.L1 = false;
                                    this.M1 = 0L;
                                    int i2 = this.Q1;
                                    if (i2 != 0) {
                                        float[] fArr = i7a.c[i2];
                                        float[] fArr2 = this.R1;
                                        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                                        Arrays.fill(this.S1, 0.0f);
                                        this.U1 = true;
                                        f7a f7aVar2 = this.V;
                                        float[] fArr3 = (float[]) fArr.clone();
                                        d5a d5aVar = f7aVar2.l;
                                        d5aVar.s1 = fArr3;
                                        v5a v5aVar = d5aVar.v;
                                        if (v5aVar != null) {
                                            v5aVar.j0 = fArr3;
                                        }
                                        setShownShape((float[]) fArr.clone());
                                        setShapeMorphByView(K());
                                    } else {
                                        setShownShape(null);
                                        Arrays.fill(this.R1, 1.0f);
                                        Arrays.fill(this.S1, 0.0f);
                                        this.U1 = true;
                                    }
                                    D();
                                    this.q2 = true;
                                    this.r2 = false;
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
                                    this.u2 = 1.0f;
                                    J(false, false);
                                    N(true);
                                    return;
                                }
                                w5c.h("Output listener is required");
                                return;
                            }
                            w5c.h("Session listener is required");
                            return;
                        }
                        w5c.h("Frame rate is required");
                        return;
                    }
                    w5c.h("Camera resolution is required");
                    return;
                }
                w5c.h("Video bitrate is required");
                return;
            }
            w5c.h("Output resolution is required");
            return;
        }
        w5c.h("Initial camera is required");
    }

    public final void N(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        if (!z && this.i2) {
            postDelayed(new g36(this, this.G1, (byte) 0), 260L);
        } else {
            t36 t36Var = this.a;
            if (t36Var != null) {
                ((ho1) t36Var).b.Ld.a(z, true);
            }
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
        }
        MediaController.x().n0(z);
        if (O(z)) {
            return;
        }
        r36 r36Var = this.x;
        if (z && !this.o0) {
            r36Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            c0();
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
        ofFloat.addUpdateListener(new k36(this, (byte) 4));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        z8c z8cVar = this.K;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(z8cVar, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(r36Var, property, f5);
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(r36Var, View.SCALE_X, f6);
        if (z) {
            f7 = 1.0f;
        } else {
            f7 = 0.1f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(r36Var, View.SCALE_Y, f7);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(r36Var, View.TRANSLATION_X, f);
        if (this.m0 && z) {
            f8 = 1.0f;
        } else {
            f8 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.N, property, f8), ofFloat);
        this.h0.setDuration(180L);
        this.h0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.h0.addListener(new n36(this, (byte) 1));
        } else {
            ValueAnimator valueAnimator2 = this.p2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.s2 = 1.0f;
            i6a i6aVar = this.y;
            i6aVar.setArcFade(1.0f);
            i6aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o2 = ofFloat7;
            ofFloat7.addUpdateListener(new k36(this, (byte) 0));
            this.o2.setStartDelay(140L);
            this.o2.setDuration(380L);
            this.o2.setInterpolator(m93.h);
            this.o2.start();
            setTranslationX(0.0f);
        }
        this.h0.start();
    }

    public final boolean O(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.O(boolean):boolean");
    }

    public final void P() {
        if (!this.H0) {
            return;
        }
        this.H0 = false;
        j38.e().k(j38.m1, 512);
    }

    public final void Q() {
        this.m1 = 0L;
        if (this.o1) {
            return;
        }
        this.o1 = true;
        postOnAnimation(this.p1);
    }

    public final void R() {
        float f;
        y6a y6aVar;
        boolean z = this.X0;
        this.X0 = !z;
        f7a f7aVar = this.V;
        if (f7aVar != null) {
            x6a x6aVar = this.b0;
            y6a y6aVar2 = null;
            if (x6aVar != null) {
                y6aVar = x6aVar.b;
            } else {
                y6aVar = null;
            }
            if (!z && y6aVar != null && y6aVar == (y6aVar2 = y6a.a)) {
                y6aVar2 = y6a.b;
            }
            f7a.C();
            if (f7aVar.B != y6aVar2) {
                f7aVar.B = y6aVar2;
                if (f7aVar.v != null) {
                    f7aVar.G();
                    f7aVar.t();
                    if (f7aVar.z && f7aVar.k0 == 3 && !f7aVar.D) {
                        if (f7aVar.l0 == 1) {
                            f7aVar.z = false;
                        }
                        f7aVar.a();
                        f7aVar.u();
                    }
                }
            }
        }
        this.r1 = this.f1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.q1 = currentAnimationTimeMillis;
        f7a f7aVar2 = this.V;
        if (f7aVar2 != null) {
            float f2 = this.r1;
            if (this.X0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            v5a v5aVar = f7aVar2.l.v;
            if (v5aVar != null) {
                v5aVar.N1 = f2;
                v5aVar.O1 = f;
                v5aVar.M1 = currentAnimationTimeMillis;
                Handler handler = v5aVar.E;
                if (handler != null && !v5aVar.D1) {
                    v5aVar.D1 = true;
                    handler.post(v5aVar.K1);
                }
            }
        }
        Q();
    }

    public final void S() {
        int i;
        me meVar = this.H;
        if (meVar != null) {
            f7a f7aVar = this.V;
            int i2 = 0;
            if (f7aVar != null && f7aVar.p()) {
                i = 1;
            } else {
                i = 0;
            }
            if (u()) {
                i2 = 2;
            }
            int i3 = i | i2;
            if (i3 != this.L2) {
                this.L2 = i3;
                meVar.invalidate();
            }
        }
    }

    public final void T() {
        boolean z;
        if (this.T1) {
            return;
        }
        if (this.V1 != null && K()) {
            z = true;
        } else {
            z = false;
        }
        setShapeMorphByView(z);
    }

    public final boolean U() {
        e7a e7aVar = this.a0;
        if (e7aVar != null) {
            int i = e7aVar.a;
            if (i != 5) {
                if (this.O0) {
                    if (i != 6 && i != 2) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void V() {
        e7a e7aVar;
        f7a f7aVar = this.V;
        if (f7aVar != null && (e7aVar = this.a0) != null && this.b0 != null) {
            boolean z = !e7aVar.g;
            f7a.C();
            if (f7aVar.k0 == 3 && !f7aVar.D && f7aVar.l0 != 1) {
                f7aVar.z = z;
                f7aVar.a();
                f7aVar.u();
                Z();
            }
        }
    }

    public final void W() {
        e7a e7aVar;
        int min;
        Bitmap bitmap;
        f7a f7aVar;
        lu1 lu1Var;
        f7a f7aVar2 = this.V;
        if (f7aVar2 != null && (e7aVar = this.a0) != null) {
            int i = e7aVar.a;
            if (i == 3) {
                C();
            } else if (this.O0 && (i == 2 || i == 6)) {
                f7a.C();
                int i2 = f7aVar2.k0;
                if (i2 == 2 || i2 == 6) {
                    f7aVar2.o.b("pause requested while starting: state=".concat(dg9.B(f7aVar2.k0)));
                    f7aVar2.I = true;
                    E(2);
                }
            } else if (i == 5) {
                if (this.I.isAvailable()) {
                    try {
                        min = Math.min(this.I.getWidth(), cn.M(240.0f));
                    } catch (Throwable unused) {
                    }
                    if (min > 0) {
                        bitmap = this.I.getBitmap(min, min);
                        f7aVar = this.V;
                        f7aVar.getClass();
                        f7a.C();
                        if (f7aVar.k0 != 5 && f7aVar.T - f7aVar.S < f7aVar.t) {
                            f7aVar.Y++;
                            f7aVar.I = false;
                            f7aVar.o.b("resume requested: trim=" + f7aVar.S + ".." + f7aVar.T + ", sourceDurationMs=" + f7aVar.N);
                            f7aVar.z();
                            f7aVar.D(6);
                            f7aVar.j.execute(new oo7(f7aVar, f7aVar.r(), f7aVar.c0, f7aVar.b0, f7aVar.d0, (byte) 18));
                            if (bitmap != null) {
                                this.J.animate().cancel();
                                this.J.setImageBitmap(bitmap);
                                this.J.setAlpha(1.0f);
                                this.P0 = true;
                            }
                            this.d0 = null;
                            this.l0 = false;
                            this.O0 = true;
                            j38.f(this.n).k(j38.r2, new Object[0]);
                            a(true);
                            long j = this.a0.b;
                            w36 w36Var = this.c;
                            if (w36Var != null && (lu1Var = ((yx1) ((ew6) w36Var).a).e0) != null && lu1Var.b2) {
                                lu1Var.a2 = j;
                                j22 j22Var = lu1Var.c1;
                                if (j22Var != null && j22Var.r) {
                                    j22Var.h = j;
                                    j22Var.invalidate();
                                }
                                f22 f22Var = lu1Var.d2;
                                if (f22Var != null && f22Var.f) {
                                    if (!f22Var.e) {
                                        long j2 = f22Var.h;
                                        if (j2 >= 0) {
                                            if (!f22Var.c) {
                                                f22Var.a = f22.a(Math.max(0L, j - j2));
                                            }
                                            f22Var.invalidate();
                                        }
                                    }
                                    f22Var.h = j;
                                    f22Var.a = 1.0f;
                                    f22Var.invalidate();
                                }
                                ChatActivityEnterView.SlideTextView slideTextView = lu1Var.c2;
                                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                                    slideTextView.invalidate();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                bitmap = null;
                f7aVar = this.V;
                f7aVar.getClass();
                f7a.C();
                if (f7aVar.k0 != 5) {
                }
            }
        }
    }

    public final void X() {
        boolean z;
        x6a x6aVar;
        e7a e7aVar = this.a0;
        boolean z2 = false;
        if (e7aVar != null && e7aVar.a() && !this.s0) {
            z = true;
        } else {
            z = false;
        }
        this.L.setEnabled(z);
        if (z && (x6aVar = this.b0) != null && x6aVar.c != 1) {
            z2 = true;
        }
        this.M.setEnabled(z2);
        Z();
    }

    public final void Y() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.s.Y():void");
    }

    public final void Z() {
        boolean z;
        boolean z2;
        float f;
        e7a e7aVar = this.a0;
        if (e7aVar != null && e7aVar.g) {
            z = true;
        } else {
            z = false;
        }
        if (this.w2 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        lt4 lt4Var = this.M;
        if (z2 != z) {
            if (this.y2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.y2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.y2.setColor(-419441142);
                lt4Var.setForeground(new ud(this));
            }
            ValueAnimator valueAnimator = this.x2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.w2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x2 = ofFloat;
            ofFloat.addUpdateListener(new k36(this, (byte) 2));
            this.x2.setDuration(220L);
            this.x2.setInterpolator(m93.h);
            this.x2.start();
        }
        w1d w1dVar = this.U;
        w1dVar.a(!z, true);
        if (lt4Var.getDrawable() != w1dVar) {
            lt4Var.setImageDrawable(w1dVar);
        }
    }

    public final void a0() {
        lu1 lu1Var;
        e7a e7aVar = this.a0;
        if (e7aVar != null) {
            long j = e7aVar.d;
            if (e7aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + e7aVar.b) - e7aVar.c);
                this.z0 = min;
                this.y.setProgress(((float) min) / ((float) j));
                if (this.u2 < 1.0f && this.f.A()) {
                    J(true, true);
                }
                w36 w36Var = this.c;
                if (w36Var != null && (lu1Var = ((yx1) ((ew6) w36Var).a).e0) != null && lu1Var.b2) {
                    lu1Var.a2 = min;
                    j22 j22Var = lu1Var.c1;
                    if (j22Var != null && j22Var.r) {
                        j22Var.h = min;
                        j22Var.invalidate();
                    }
                    f22 f22Var = lu1Var.d2;
                    if (f22Var != null && f22Var.f) {
                        if (!f22Var.e) {
                            long j2 = f22Var.h;
                            if (j2 >= 0) {
                                if (!f22Var.c) {
                                    f22Var.a = f22.a(Math.max(0L, min - j2));
                                }
                                f22Var.invalidate();
                            }
                        }
                        f22Var.h = min;
                        f22Var.a = 1.0f;
                        f22Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = lu1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void b0(int i) {
        boolean z;
        float f;
        long j;
        float f2;
        z8c z8cVar;
        float f3;
        float f4;
        float f5;
        float f6;
        f7a f7aVar;
        Bitmap bitmap;
        if (i != 1 && i != 2 && i != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!this.r2 && z != this.q2) {
            this.q2 = z;
            if (!z) {
                this.Z1.setShown(false);
            }
            ValueAnimator valueAnimator = this.p2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.o2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f7 = this.s2;
            float f8 = 0.0f;
            float f9 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f);
            this.p2 = ofFloat;
            ofFloat.addUpdateListener(new k36(this, (byte) 6));
            ValueAnimator valueAnimator3 = this.p2;
            long j2 = 320;
            if (z) {
                j = 320;
            } else {
                j = 240;
            }
            valueAnimator3.setDuration(j);
            this.p2.setInterpolator(m93.h);
            this.p2.start();
            u36 u36Var = this.f;
            if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
                try {
                    u36Var.u(Bitmap.createScaledBitmap(this.y0, cn.M(64.0f), cn.M(64.0f), true));
                } catch (Throwable unused) {
                }
            }
            if (!z && (f7aVar = this.V) != null) {
                ArrayList m = f7aVar.m(Math.max(1L, getCurrentDurationMs()));
                if (!m.isEmpty()) {
                    u36Var.Z(m);
                }
            }
            if (z) {
                f2 = this.u2;
            } else {
                f2 = 0.0f;
            }
            int i2 = 0;
            while (true) {
                z8cVar = this.K;
                long j3 = 200;
                float f10 = 0.6f;
                if (i2 >= z8cVar.getChildCount()) {
                    break;
                }
                View childAt = z8cVar.getChildAt(i2);
                childAt.animate().cancel();
                childAt.setTranslationX(f8);
                childAt.setTranslationY(f8);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageAlpha(255);
                }
                ViewPropertyAnimator animate = childAt.animate();
                d71 d71Var = this.U0;
                if (childAt == d71Var && !d71Var.isEnabled()) {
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
                startDelay.setDuration(j3).setInterpolator(m93.h).start();
                i2++;
                f8 = 0.0f;
            }
            z1d z1dVar = this.O1;
            if (z1dVar.getVisibility() == 0) {
                z1dVar.setOpen(false);
                z1dVar.animate().cancel();
                ViewPropertyAnimator animate2 = z1dVar.animate();
                if (z) {
                    f3 = z8cVar.getAlpha() * this.u2;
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
                startDelay2.setDuration(j2).setInterpolator(m93.h).start();
            }
        }
    }

    public final void c0() {
        this.x.setTranslationY(this.B0 + this.A0);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int left;
        int top;
        if (motionEvent.getActionMasked() == 0) {
            z1d z1dVar = this.O1;
            if (z1dVar.h) {
                Rect rect = this.S0;
                z1dVar.getHitRect(rect);
                float x = motionEvent.getX();
                if (z1dVar.getParent() == this) {
                    left = 0;
                } else {
                    left = ((View) z1dVar.getParent()).getLeft();
                }
                float f = x - left;
                float y = motionEvent.getY();
                if (z1dVar.getParent() == this) {
                    top = 0;
                } else {
                    top = ((View) z1dVar.getParent()).getTop();
                }
                if (!rect.contains((int) f, (int) (y - top))) {
                    z1dVar.setOpen(false);
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    z8c z8cVar = this.K;
                    if (z8cVar != null && z8cVar.getVisibility() == 0 && z8cVar.getAlpha() > 0.01f) {
                        float left2 = (x2 - z8cVar.getLeft()) - z8cVar.getTranslationX();
                        float top2 = (y2 - z8cVar.getTop()) - z8cVar.getTranslationY();
                        for (int i = 0; i < z8cVar.getChildCount(); i++) {
                            View childAt = z8cVar.getChildAt(i);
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
                    this.R0 = true;
                    return true;
                }
            }
        }
        if (this.R0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            this.R0 = false;
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public View getButtonsLayout() {
        return this.K;
    }

    @Override
    public v36 getCameraContainer() {
        return this.x;
    }

    @Override
    public RectF getCameraRect() {
        p36 p36Var = this.I;
        int[] iArr = this.O;
        p36Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], p36Var.getWidth() + i, p36Var.getHeight() + iArr[1]);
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
        m93 m93Var;
        ValueAnimator valueAnimator = this.H2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C2, f);
        this.H2 = ofFloat;
        ofFloat.addUpdateListener(new k36(this, (byte) 1));
        ValueAnimator valueAnimator2 = this.H2;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0) {
            j = 380;
        } else {
            j = 300;
        }
        valueAnimator2.setDuration(j);
        ValueAnimator valueAnimator3 = this.H2;
        if (i > 0) {
            m93Var = m93.k;
        } else {
            m93Var = m93.h;
        }
        valueAnimator3.setInterpolator(m93Var);
        this.H2.start();
    }

    public final void j() {
        e7a e7aVar;
        n0d n0dVar;
        if (this.V != null && (e7aVar = this.a0) != null && (n0dVar = this.d0) != null) {
            long j = e7aVar.b;
            long max = Math.max(0L, n0dVar.a);
            long j2 = this.d0.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            f7a f7aVar = this.V;
            f7aVar.getClass();
            f7a.C();
            if (f7aVar.k0 == 5) {
                long max2 = Math.max(0L, Math.min(f7aVar.N, max));
                long max3 = Math.max(max2, Math.min(f7aVar.N, j));
                if (max3 - max2 >= Math.min(800L, f7aVar.N)) {
                    f7aVar.S = max2;
                    f7aVar.T = max3;
                    ae4 ae4Var = f7aVar.e0;
                    if (ae4Var != null) {
                        ae4Var.l1(max2);
                    }
                    f7aVar.d.getClass();
                    f7aVar.u();
                }
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        p36 p36Var = this.I;
        if (p36Var.getWidth() > 0 && p36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            p36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / p36Var.getWidth();
                float height = bitmap.getHeight() / p36Var.getHeight();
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
        if (!z()) {
            boolean y = y();
            f7a f7aVar = this.V;
            if (f7aVar != null && f7aVar.b()) {
                this.F1 = true;
                this.i2 = y;
                if (z && !y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.j2 = z2;
                if (z2) {
                    f = Math.min(0.0f, this.f.g());
                } else {
                    f = Float.NaN;
                }
                this.k2 = f;
                this.e0 = null;
                if (z) {
                    i = 0;
                } else {
                    i = 6;
                }
                E(i);
                p4c p4cVar = this.c0;
                if (p4cVar != null) {
                    p4cVar.d(true);
                }
                this.c0 = null;
                MediaController.x().W(false);
                N(false);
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
        e7a e7aVar;
        if (this.V != null && (e7aVar = this.a0) != null && e7aVar.a == 5) {
            j();
            if (i == 0) {
                this.V.x();
            } else if (i == 1) {
                this.V.v();
            } else if (i == 2) {
                f7a f7aVar = this.V;
                long j = f * ((float) this.a0.b);
                f7aVar.getClass();
                f7a.C();
                if (f7aVar.k0 == 5 && f7aVar.e0 != null) {
                    long j2 = f7aVar.S;
                    f7aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, f7aVar.T - 1), j)));
                    f7aVar.d.getClass();
                }
            }
        }
    }

    public final n0d o(File file, long j, o4c o4cVar) {
        long j2;
        byte b;
        short s;
        a7a a7aVar;
        n0d n0dVar = new n0d();
        n0dVar.a = -1L;
        n0dVar.b = -1L;
        n0dVar.r = j;
        if (o4cVar == null) {
            j2 = file.length();
        } else {
            j2 = o4cVar.a;
        }
        n0dVar.q = Math.max(1L, j2);
        n0dVar.s = true;
        f7a f7aVar = this.V;
        if (f7aVar != null && (a7aVar = f7aVar.x) != null) {
            b = a7aVar.a;
        } else {
            b = 30;
        }
        n0dVar.n = b;
        d7a d7aVar = this.W;
        if (d7aVar == null) {
            s = 480;
        } else {
            s = d7aVar.a;
        }
        n0dVar.h = s;
        n0dVar.k = s;
        n0dVar.i = s;
        n0dVar.l = s;
        n0dVar.o = file.getAbsolutePath();
        if (o4cVar != null) {
            n0dVar.x = o4cVar.b;
            n0dVar.y = o4cVar.c;
            n0dVar.z = o4cVar.d;
            n0dVar.A = o4cVar.e;
        }
        return n0dVar;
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
        this.I2.layout(0, 0, i3 - i, i4 - i2);
        D();
        if (this.g2) {
            this.g2 = false;
            post(new i36(this, (byte) 0));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean T = this.f.T(this.S);
        int B = B(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.T0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                B = i4;
            } else if (T) {
                this.p0 = B;
                this.q0 = i3;
            }
        }
        int M = cn.M(32.0f);
        r36 r36Var = this.x;
        ((FrameLayout.LayoutParams) r36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((B / 2) + i3) - cn.M(24.0f);
        if (this.J0 != B) {
            this.J0 = B;
            int i5 = B + (M << 1);
            r36Var.getLayoutParams().width = i5;
            r36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        e7a e7aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.V != null && (e7aVar = this.a0) != null && e7aVar.a() && !this.W0 && motionEvent.getPointerCount() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.Q0 = z;
        }
        if (this.Q0) {
            int pointerCount = motionEvent.getPointerCount();
            f2d f2dVar = this.Z1;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                f2dVar.d(obtain);
                obtain.recycle();
                this.Q0 = false;
                return true;
            }
            if (actionMasked == 1 && (!f2dVar.K || !f2dVar.L)) {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                f2dVar.d(obtain2);
                obtain2.recycle();
            } else {
                f2dVar.d(motionEvent);
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.Q0 = false;
                return true;
            }
        }
        return true;
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        f7a f7aVar;
        e7a e7aVar;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (f7aVar = this.V) != null && (e7aVar = this.a0) != null) {
            if (e7aVar.a == 3) {
                C();
            } else if (e7aVar.e) {
                f7aVar.v();
            }
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        float[] fArr = this.V1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        i7a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.V != null && z()) {
            this.g0 = true;
            this.V.y();
        } else {
            f7a f7aVar = this.V;
            if (f7aVar != null) {
                f7aVar.y();
                this.V = null;
            }
        }
        p4c p4cVar = this.c0;
        if (p4cVar != null && !this.g0) {
            p4cVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        P();
    }

    public final void r() {
        e7a e7aVar;
        boolean z;
        int i;
        if (this.e0 != null && !this.f0 && this.V != null && (e7aVar = this.a0) != null) {
            int i2 = e7aVar.a;
            if (i2 == 5) {
                j();
            } else if (i2 != 3) {
                return;
            }
            f7a f7aVar = this.V;
            boolean z2 = this.m0;
            boolean z3 = !z2;
            f7aVar.getClass();
            f7a.C();
            int i3 = f7aVar.k0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                f7aVar.o.b("finish requested: state=" + dg9.B(f7aVar.k0) + ", includeAudio=" + z3 + ", durationMs=" + f7aVar.n() + ", trim=" + f7aVar.S + ".." + f7aVar.T);
                f7aVar.G = z3;
                if (f7aVar.k0 == 3) {
                    f7aVar.N = f7aVar.n();
                    f7aVar.F = true;
                    f7aVar.g();
                    f7aVar.i.removeCallbacks(f7aVar.f0);
                    f7aVar.D(7);
                    boolean Z = f7aVar.l.Z();
                    f7aVar.J = Z;
                    if (!Z) {
                        f7aVar.k(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    f7aVar.A();
                    f7aVar.D(7);
                    if (!f7aVar.r() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (f7aVar.r()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    f7aVar.j.execute(new e08(f7aVar, f7aVar.c0, z, f7aVar.d0, z3, i, f7aVar.b0));
                }
                z4 = true;
            }
            this.f0 = z4;
        }
    }

    public final void s() {
        if (this.G0) {
            f2d f2dVar = this.Z1;
            d2d d2dVar = f2dVar.M;
            if (f2dVar.x) {
                f2dVar.x = false;
                f2dVar.removeCallbacks(d2dVar);
                f2dVar.postDelayed(d2dVar, 2000L);
                f2dVar.invalidate();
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
            this.i0.addUpdateListener(new k36(this, (byte) 3));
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
        z8c z8cVar = this.K;
        z8cVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(z8cVar);
        r36 r36Var = this.x;
        r36Var.setAlpha(0.0f);
        r36Var.setScaleX(0.1f);
        r36Var.setScaleY(0.1f);
        r36Var.setTranslationX(0.0f);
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
            tk4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.K2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.I2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K2 = ofFloat;
        ofFloat.addUpdateListener(new vn(this, alpha, f, f3, f2, (byte) 3));
        this.K2.setDuration(250L);
        this.K2.setInterpolator(m93.h);
        this.K2.start();
    }

    public final boolean u() {
        f7a f7aVar;
        v5a v5aVar;
        if (this.Z0 > 0.001f || this.f1 > 0.001f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if ((uptimeMillis >= this.N1 || ((f7aVar = this.V) != null && (v5aVar = f7aVar.l.v) != null && v5aVar.J1)) && !this.L1 && uptimeMillis >= this.M1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void v() {
        setDisplayRate(false);
        q();
        r36 r36Var = this.x;
        r36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        c0();
        r36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (!this.r0) {
            return;
        }
        this.r0 = false;
        q36 q36Var = this.J;
        q36Var.invalidate();
        q36Var.animate().cancel();
        q36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(m93.j).start();
    }

    public final void x(boolean z) {
        if (!this.P0) {
            return;
        }
        this.P0 = false;
        q36 q36Var = this.J;
        q36Var.animate().cancel();
        if (z) {
            q36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(m93.j).start();
        } else {
            q36Var.setAlpha(0.0f);
        }
    }

    public final boolean y() {
        e7a e7aVar = this.a0;
        if (e7aVar != null) {
            int i = e7aVar.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean z() {
        f7a f7aVar;
        if (this.e0 != null && this.f0 && (f7aVar = this.V) != null) {
            f7a.C();
            int i = f7aVar.k0;
            new e7a(i, f7aVar.N, f7aVar.O, f7aVar.t, f7aVar.E, f7aVar.D, f7aVar.z);
            if (i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }
}
