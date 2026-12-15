package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;
public final class r extends ox5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final gx5 E;
    public boolean E0;
    public final fx5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final no4 H;
    public int H0;
    public final no4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final po4 K;
    public boolean K0;
    public final int[] L;
    public final dx5 L0;
    public final Matrix M;
    public final xl4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public iy9 Q;
    public gy9 R;
    public hy9 S;
    public ay9 T;
    public pub U;
    public bpc V;
    public ix5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final kx5 f;
    public final gb9 f0;
    public gb9 g0;
    public final int h;
    public gb9 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final boolean r;
    public boolean r0;
    public final View s;
    public boolean s0;
    public boolean t0;
    public long u0;
    public int v0;
    public final hx5 w;
    public Bitmap w0;
    public final lx9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, kx5 kx5Var, cyb cybVar, boolean z) {
        super(context);
        float f;
        this.h = ilc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new dx5(this, (byte) 0);
        this.M0 = new xl4(this, (byte) 11);
        this.f = kx5Var;
        this.n = kx5Var.getClassGuid();
        this.r = kx5Var.z();
        this.s = kx5Var.getFragmentView();
        setWillNotDraw(false);
        po4 po4Var = new po4(context, null, this, null);
        this.K = po4Var;
        po4Var.o = 0.5f;
        po4Var.n = po4.f(0.5f);
        po4Var.g();
        addView(po4Var.b, l3f.e(-1, -1, 119));
        hx5 hx5Var = new hx5(this, context);
        this.w = hx5Var;
        lx9 lx9Var = new lx9(context);
        this.x = lx9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        gx5 gx5Var = new gx5((byte) 0, context, this);
        gx5Var.setOpaque(true);
        gx5Var.setClickable(true);
        gx5Var.setCameraDistance(bm.M(8000.0f));
        gx5Var.setOutlineProvider(new sj((byte) 6));
        gx5Var.setClipToOutline(true);
        this.E = gx5Var;
        frameLayout.addView(gx5Var, l3f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        fx5 fx5Var = new fx5(this, context, paint);
        this.F = fx5Var;
        fx5Var.setOutlineProvider(new sj((byte) 5));
        fx5Var.setClipToOutline(true);
        frameLayout.addView(fx5Var, l3f.e(-1, -1, 119));
        lx9Var.addView(frameLayout, l3f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        hx5Var.addView(lx9Var, l3f.e(-1, -1, 119));
        int i = bm.v;
        addView(hx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(po4Var.c, l3f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, l3f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ki6.M0(2131754747, null));
        linearLayout.addView((View) imageView, l3f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hy9 hy9Var;
                ay9 ay9Var;
                hy9 hy9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        iy9 iy9Var = rVar.Q;
                        if (iy9Var != null && (hy9Var = rVar.S) != null && (ay9Var = rVar.T) != null && hy9Var.a == 3 && !hy9Var.f && !rVar.q0) {
                            by9 by9Var = ay9Var.a;
                            by9 by9Var2 = by9.a;
                            if (by9Var == by9Var2) {
                                by9Var2 = by9.b;
                            }
                            iy9Var.getClass();
                            iy9.v();
                            int i3 = iy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (iy9Var.s != by9Var2) {
                                    iy9Var.m.b("camera facing requested: " + iy9Var.s + " -> " + by9Var2 + ", state=" + ss9.A(iy9Var.b0));
                                    iy9Var.s = by9Var2;
                                    int i4 = iy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        iy9Var.e();
                                        pw9 pw9Var = iy9Var.l;
                                        pw9Var.E = by9Var2;
                                        Handler handler = pw9Var.n;
                                        if (pw9Var.U && handler != null) {
                                            handler.post(new gk9(pw9Var, by9Var2, (byte) 26));
                                        } else {
                                            z2 = false;
                                        }
                                        iy9Var.z = z2;
                                    }
                                    iy9Var.n();
                                    iy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        iy9 iy9Var2 = rVar.Q;
                        if (iy9Var2 != null && (hy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !hy9Var2.g;
                            pw9 pw9Var2 = iy9Var2.l;
                            iy9.v();
                            if (iy9Var2.b0 == 3 && !iy9Var2.z && (i2 = iy9Var2.c0) != 1) {
                                iy9Var2.x = z3;
                                if (i2 == 3) {
                                    iy9Var2.w(z3);
                                    pw9Var2.T(false);
                                } else {
                                    iy9Var2.w(false);
                                    pw9Var2.T(z3);
                                }
                                iy9Var2.o();
                                rVar.A();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ?? imageView2 = new ImageView(context);
        this.I = imageView2;
        imageView2.setScaleType(scaleType);
        linearLayout.addView((View) imageView2, l3f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                hy9 hy9Var;
                ay9 ay9Var;
                hy9 hy9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        iy9 iy9Var = rVar.Q;
                        if (iy9Var != null && (hy9Var = rVar.S) != null && (ay9Var = rVar.T) != null && hy9Var.a == 3 && !hy9Var.f && !rVar.q0) {
                            by9 by9Var = ay9Var.a;
                            by9 by9Var2 = by9.a;
                            if (by9Var == by9Var2) {
                                by9Var2 = by9.b;
                            }
                            iy9Var.getClass();
                            iy9.v();
                            int i3 = iy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (iy9Var.s != by9Var2) {
                                    iy9Var.m.b("camera facing requested: " + iy9Var.s + " -> " + by9Var2 + ", state=" + ss9.A(iy9Var.b0));
                                    iy9Var.s = by9Var2;
                                    int i4 = iy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        iy9Var.e();
                                        pw9 pw9Var = iy9Var.l;
                                        pw9Var.E = by9Var2;
                                        Handler handler = pw9Var.n;
                                        if (pw9Var.U && handler != null) {
                                            handler.post(new gk9(pw9Var, by9Var2, (byte) 26));
                                        } else {
                                            z2 = false;
                                        }
                                        iy9Var.z = z2;
                                    }
                                    iy9Var.n();
                                    iy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        iy9 iy9Var2 = rVar.Q;
                        if (iy9Var2 != null && (hy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !hy9Var2.g;
                            pw9 pw9Var2 = iy9Var2.l;
                            iy9.v();
                            if (iy9Var2.b0 == 3 && !iy9Var2.z && (i2 = iy9Var2.c0) != 1) {
                                iy9Var2.x = z3;
                                if (i2 == 3) {
                                    iy9Var2.w(z3);
                                    pw9Var2.T(false);
                                } else {
                                    iy9Var2.w(false);
                                    pw9Var2.T(z3);
                                }
                                iy9Var2.o();
                                rVar.A();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        this.P = M;
        gb9 gb9Var = new gb9(2131624185, M, M);
        this.f0 = gb9Var;
        gb9Var.setCallback(imageView);
        gb9Var.I(gb9Var.e[0] - 1);
        imageView.setImageDrawable(gb9Var);
        A();
        if (!z) {
            po4Var.a(imageView);
            po4Var.a(imageView2);
        } else if (cybVar != null && !cybVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232830);
        imageView3.setAlpha(0.0f);
        addView(imageView3, l3f.e(48, 48, 17));
        gx5Var.setOnTouchListener(new c7(this, (byte) 6));
        super.setVisibility(4);
    }

    public static long b(r rVar) {
        return rVar.getCameraFlipElapsedMs();
    }

    public long getCameraFlipElapsedMs() {
        if (this.u0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.u0);
    }

    private long getCurrentDurationMs() {
        hy9 hy9Var;
        iy9 iy9Var = this.Q;
        if (iy9Var != null && (hy9Var = this.S) != null) {
            if (hy9Var.a == 3) {
                return iy9Var.j();
            }
            return hy9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            dx5 dx5Var = this.L0;
            if (z) {
                tj2.d().a(30, dx5Var);
            } else {
                tj2.d().g(dx5Var);
            }
            if (this.d != z) {
                this.d = z;
                mx5 mx5Var = this.c;
                if (mx5Var != null && (ws1Var = ((gw1) ((aj9) mx5Var).a).a0) != null) {
                    ws1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = bm.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        po4 po4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            po4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            po4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        hy9 hy9Var = this.S;
        int i = this.P;
        no4 no4Var = this.I;
        if (hy9Var != null && hy9Var.g) {
            if (this.h0 == null) {
                gb9 gb9Var = new gb9(2131624183, i, i);
                this.h0 = gb9Var;
                gb9Var.setCallback(no4Var);
            }
            no4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            gb9 gb9Var2 = new gb9(2131624184, i, i);
            this.g0 = gb9Var2;
            gb9Var2.setCallback(no4Var);
        }
        no4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ws1 ws1Var;
        hy9 hy9Var = this.S;
        if (hy9Var != null) {
            long j = hy9Var.d;
            if (hy9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + hy9Var.b) - hy9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                mx5 mx5Var = this.c;
                if (mx5Var != null && (ws1Var = ((gw1) ((aj9) mx5Var).a).a0) != null && ws1Var.Y1) {
                    ws1Var.X1 = min;
                    l02 l02Var = ws1Var.Z0;
                    if (l02Var != null && l02Var.r) {
                        l02Var.h = min;
                        l02Var.invalidate();
                    }
                    g02 g02Var = ws1Var.a2;
                    if (g02Var != null && g02Var.f) {
                        if (!g02Var.e) {
                            long j2 = g02Var.h;
                            if (j2 >= 0) {
                                if (!g02Var.c) {
                                    g02Var.a = g02.a(Math.max(0L, min - j2));
                                }
                                g02Var.invalidate();
                            }
                        }
                        g02Var.h = min;
                        g02Var.a = 1.0f;
                        g02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ws1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        hy9 hy9Var;
        bpc bpcVar;
        if (this.Q != null && (hy9Var = this.S) != null && (bpcVar = this.V) != null) {
            long j = hy9Var.b;
            long max = Math.max(0L, bpcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            iy9 iy9Var = this.Q;
            iy9Var.getClass();
            iy9.v();
            if (iy9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(iy9Var.J, max));
                long max3 = Math.max(max2, Math.min(iy9Var.J, j));
                if (max3 - max2 >= Math.min(800L, iy9Var.J)) {
                    iy9Var.L = max2;
                    iy9Var.M = max3;
                    r94 r94Var = iy9Var.X;
                    if (r94Var != null) {
                        r94Var.k1(max2);
                    }
                    iy9Var.d.getClass();
                    iy9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        gx5 gx5Var = this.E;
        if (gx5Var.getWidth() > 0 && gx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            gx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / gx5Var.getWidth();
                float height = bitmap.getHeight() / gx5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.O);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void f(boolean z) {
        iy9 iy9Var;
        int i;
        if (!p() && (iy9Var = this.Q) != null && iy9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            pub pubVar = this.U;
            if (pubVar != null) {
                pubVar.d(true);
            }
            this.U = null;
            MediaController.y().W(false);
            w(false);
        }
    }

    public final void g() {
        if (!this.q0 && this.e0 == null) {
            return;
        }
        this.v0++;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e0.cancel();
            this.e0 = null;
        }
        FrameLayout frameLayout = this.y;
        frameLayout.animate().cancel();
        frameLayout.animate().setListener(null);
        frameLayout.setRotationY(0.0f);
        this.q0 = false;
        this.r0 = false;
        this.s0 = false;
        this.t0 = false;
        n(false);
    }

    @Override
    public View getButtonsLayout() {
        return this.G;
    }

    @Override
    public lx5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        gx5 gx5Var = this.E;
        int[] iArr = this.L;
        gx5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], gx5Var.getWidth() + i, gx5Var.getHeight() + iArr[1]);
    }

    @Override
    public View getMuteImageView() {
        return this.J;
    }

    @Override
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        hy9 hy9Var;
        if (this.Q != null && (hy9Var = this.S) != null && hy9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                iy9 iy9Var = this.Q;
                long j = f * ((float) this.S.b);
                iy9Var.getClass();
                iy9.v();
                if (iy9Var.b0 == 5 && iy9Var.X != null) {
                    long j2 = iy9Var.L;
                    iy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, iy9Var.M - 1), j)));
                    iy9Var.d.getClass();
                }
            }
        }
    }

    public final bpc i(File file, long j, oub oubVar) {
        long j2;
        byte b;
        short s;
        dy9 dy9Var;
        bpc bpcVar = new bpc();
        bpcVar.a = -1L;
        bpcVar.b = -1L;
        bpcVar.r = j;
        if (oubVar == null) {
            j2 = file.length();
        } else {
            j2 = oubVar.a;
        }
        bpcVar.q = Math.max(1L, j2);
        bpcVar.s = true;
        iy9 iy9Var = this.Q;
        if (iy9Var != null && (dy9Var = iy9Var.v) != null) {
            b = dy9Var.a;
        } else {
            b = 30;
        }
        bpcVar.n = b;
        gy9 gy9Var = this.R;
        if (gy9Var == null) {
            s = 480;
        } else {
            s = gy9Var.a;
        }
        bpcVar.h = s;
        bpcVar.k = s;
        bpcVar.i = s;
        bpcVar.l = s;
        bpcVar.o = file.getAbsolutePath();
        if (oubVar != null) {
            bpcVar.w = oubVar.b;
            bpcVar.x = oubVar.c;
            bpcVar.y = oubVar.d;
            bpcVar.z = oubVar.e;
        }
        return bpcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q != null && p()) {
            this.b0 = true;
            this.Q.s();
        } else {
            iy9 iy9Var = this.Q;
            if (iy9Var != null) {
                iy9Var.s();
                this.Q = null;
            }
        }
        pub pubVar = this.U;
        if (pubVar != null && !this.b0) {
            pubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        hy9 hy9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (hy9Var = this.S) != null) {
            int i2 = hy9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            iy9 iy9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            iy9Var.getClass();
            iy9.v();
            int i3 = iy9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                iy9Var.m.b("finish requested: state=" + ss9.A(iy9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + iy9Var.j() + ", trim=" + iy9Var.L + ".." + iy9Var.M);
                iy9Var.C = z3;
                if (iy9Var.b0 == 3) {
                    iy9Var.J = iy9Var.j();
                    iy9Var.B = true;
                    iy9Var.e();
                    iy9Var.i.removeCallbacks(iy9Var.Y);
                    iy9Var.x(7);
                    boolean Y = iy9Var.l.Y();
                    iy9Var.F = Y;
                    if (!Y) {
                        iy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    iy9Var.t();
                    iy9Var.x(7);
                    if (!iy9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (iy9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    iy9Var.j.execute(new ux9(iy9Var, iy9Var.V, z, iy9Var.W, z3, i, iy9Var.U));
                }
                z4 = true;
            }
            this.a0 = z4;
        }
    }

    public final void l() {
        if (this.E0) {
            this.E0 = false;
            this.C0 = -1;
            this.D0 = -1;
            if (this.Q == null) {
                return;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.d0 = ofFloat;
            ofFloat.setDuration(350L);
            this.d0.addUpdateListener(new cx5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        hx5 hx5Var = this.w;
        hx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        hx5Var.setTranslationY(0.0f + this.y0);
        hx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        fx5 fx5Var = this.F;
        fx5Var.animate().cancel();
        if (z) {
            fx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            fx5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        fx5 fx5Var = this.F;
        fx5Var.invalidate();
        fx5Var.animate().cancel();
        fx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
    public final void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getSize(i2) - getPaddingBottom() > View.MeasureSpec.getSize(i) * 1.3f) {
            i3 = bm.v;
        } else {
            i3 = bm.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            hx5 hx5Var = this.w;
            hx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            hx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        po4 po4Var = this.K;
        po4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        po4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        iy9 iy9Var;
        hy9 hy9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (iy9Var = this.Q) != null && (hy9Var = this.S) != null) {
            if (hy9Var.a == 3) {
                r();
            } else if (hy9Var.e) {
                iy9Var.p();
            }
        }
    }

    public final boolean p() {
        iy9 iy9Var;
        if (this.W != null && this.a0 && (iy9Var = this.Q) != null) {
            iy9.v();
            int i = iy9Var.b0;
            new hy9(i, iy9Var.J, iy9Var.K, iy9Var.r, iy9Var.A, iy9Var.z, iy9Var.x);
            if (i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            cg4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        hy9 hy9Var;
        if (this.Q != null && (hy9Var = this.S) != null && hy9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        uv7.f(this.h).k(uv7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        hx5 hx5Var = this.w;
        hx5Var.setAlpha(0.0f);
        hx5Var.setScaleX(0.1f);
        hx5Var.setScaleY(0.1f);
        hx5Var.setTranslationX(0.0f);
        ImageView imageView = this.J;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.x.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        gx5 gx5Var = this.E;
        if (gx5Var.isAvailable() && (bitmap = gx5Var.getBitmap(180, 180)) != null) {
            try {
                if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) != 0) {
                    bitmap = e(bitmap);
                    Utilities.stackBlurBitmap(bitmap, 15);
                    Bitmap bitmap2 = this.w0;
                    this.w0 = bitmap;
                    if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (z) {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "icthumb.jpg"));
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            fileOutputStream.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (bitmap != this.w0) {
                        bitmap.recycle();
                    }
                }
            } finally {
                if (bitmap != this.w0) {
                    bitmap.recycle();
                }
            }
        }
    }

    public final void u(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.Q != null && this.S != null) {
            if (i == 3) {
                r();
            } else if ((i == 1 || i == 4) && this.W == null) {
                long currentDurationMs = getCurrentDurationMs();
                if (currentDurationMs < 800) {
                    uv7.f(this.h).k(uv7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new ix5(i2, i3, j, j2, z);
                k();
            }
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(255);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        fx5 fx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                fx5Var.setImageBitmap(bitmap);
            } else {
                fx5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            fx5Var.animate().cancel();
            fx5Var.setAlpha(1.0f);
            fx5Var.invalidate();
        }
        this.U = new pub(this.h, this.r);
        this.R = (gy9) wsd.b.a();
        zx9 zx9Var = new zx9(getContext(), this.E);
        zx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        zx9Var.d = (by9) wsd.g.a();
        zx9Var.e = this.R;
        zx9Var.h = wsd.e.a();
        zx9Var.f = (cy9) wsd.c.a();
        zx9Var.g = (dy9) wsd.d.a();
        zx9Var.i = wsd.f.a();
        zx9Var.j = this.r;
        xl4 xl4Var = this.M0;
        zx9Var.k = xl4Var;
        pub pubVar = this.U;
        zx9Var.l = pubVar;
        zx9Var.m = new c65(this, (byte) 13);
        if (zx9Var.d != null) {
            if (zx9Var.e != null) {
                if (zx9Var.h > 0) {
                    if (zx9Var.f != null) {
                        if (zx9Var.g != null) {
                            if (xl4Var != null) {
                                if (pubVar != null) {
                                    this.Q = new iy9(zx9Var);
                                    MediaController.y().W(true);
                                    iy9 iy9Var = this.Q;
                                    iy9Var.getClass();
                                    iy9.v();
                                    if (iy9Var.b0 == 1) {
                                        try {
                                            iy9Var.m.b("start requested");
                                            iy9Var.c(true);
                                            iy9Var.x(2);
                                            iy9Var.l.X(iy9Var.V, 0L, iy9Var.s);
                                        } catch (Exception e) {
                                            iy9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                vrb.b("Output listener is required");
                                return;
                            }
                            vrb.b("Session listener is required");
                            return;
                        }
                        vrb.b("Frame rate is required");
                        return;
                    }
                    vrb.b("Camera resolution is required");
                    return;
                }
                vrb.b("Video bitrate is required");
                return;
            }
            vrb.b("Output resolution is required");
            return;
        }
        vrb.b("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        jx5 jx5Var = this.a;
        if (jx5Var != null) {
            ((om1) jx5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        hx5 hx5Var = this.w;
        if (z && !this.n0) {
            hx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            hx5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = bm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        } else {
            f = 0.0f;
        }
        if (z) {
            f3 = 0.0f;
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f3);
        ofFloat.addUpdateListener(new cx5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(linearLayout, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(hx5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(hx5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(hx5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(hx5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new sx4(this, (byte) 12));
        } else {
            setTranslationX(0.0f);
        }
        this.c0.start();
    }

    public final void x() {
        if (!this.F0) {
            return;
        }
        this.F0 = false;
        uv7.e().k(uv7.m1, 512);
    }

    public final void y() {
        hy9 hy9Var;
        iy9 iy9Var = this.Q;
        if (iy9Var != null && (hy9Var = this.S) != null) {
            int i = hy9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                iy9.v();
                if (iy9Var.b0 == 5 && iy9Var.M - iy9Var.L < iy9Var.r) {
                    iy9Var.R++;
                    iy9Var.E = false;
                    iy9Var.m.b("resume requested: trim=" + iy9Var.L + ".." + iy9Var.M + ", sourceDurationMs=" + iy9Var.J);
                    iy9Var.t();
                    iy9Var.x(6);
                    iy9Var.j.execute(new lh7(iy9Var, iy9Var.l(), iy9Var.V, iy9Var.U, iy9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ay9 ay9Var;
        hy9 hy9Var = this.S;
        boolean z2 = false;
        if (hy9Var != null && hy9Var.a == 3 && !hy9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ay9Var = this.T) != null && ay9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
