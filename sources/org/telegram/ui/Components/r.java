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
public final class r extends mx5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ex5 E;
    public boolean E0;
    public final dx5 F;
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
    public final bx5 L0;
    public final Matrix M;
    public final xl4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public gy9 Q;
    public ey9 R;
    public fy9 S;
    public yx9 T;
    public nub U;
    public zoc V;
    public gx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final ix5 f;
    public final eb9 f0;
    public eb9 g0;
    public final int h;
    public eb9 h0;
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
    public final fx5 w;
    public Bitmap w0;
    public final jx9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, ix5 ix5Var, ayb aybVar, boolean z) {
        super(context);
        float f;
        this.h = glc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new bx5(this, (byte) 0);
        this.M0 = new xl4(this, (byte) 11);
        this.f = ix5Var;
        this.n = ix5Var.getClassGuid();
        this.r = ix5Var.z();
        this.s = ix5Var.getFragmentView();
        setWillNotDraw(false);
        po4 po4Var = new po4(context, null, this, null);
        this.K = po4Var;
        po4Var.o = 0.5f;
        po4Var.n = po4.f(0.5f);
        po4Var.g();
        addView(po4Var.b, j3f.e(-1, -1, 119));
        fx5 fx5Var = new fx5(this, context);
        this.w = fx5Var;
        jx9 jx9Var = new jx9(context);
        this.x = jx9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ex5 ex5Var = new ex5((byte) 0, context, this);
        ex5Var.setOpaque(true);
        ex5Var.setClickable(true);
        ex5Var.setCameraDistance(bm.M(8000.0f));
        ex5Var.setOutlineProvider(new sj((byte) 6));
        ex5Var.setClipToOutline(true);
        this.E = ex5Var;
        frameLayout.addView(ex5Var, j3f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        dx5 dx5Var = new dx5(this, context, paint);
        this.F = dx5Var;
        dx5Var.setOutlineProvider(new sj((byte) 5));
        dx5Var.setClipToOutline(true);
        frameLayout.addView(dx5Var, j3f.e(-1, -1, 119));
        jx9Var.addView(frameLayout, j3f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        fx5Var.addView(jx9Var, j3f.e(-1, -1, 119));
        int i = bm.v;
        addView(fx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(po4Var.c, j3f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, j3f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ii6.M0(2131754747, null));
        linearLayout.addView((View) imageView, j3f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                fy9 fy9Var;
                yx9 yx9Var;
                fy9 fy9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        gy9 gy9Var = rVar.Q;
                        if (gy9Var != null && (fy9Var = rVar.S) != null && (yx9Var = rVar.T) != null && fy9Var.a == 3 && !fy9Var.f && !rVar.q0) {
                            zx9 zx9Var = yx9Var.a;
                            zx9 zx9Var2 = zx9.a;
                            if (zx9Var == zx9Var2) {
                                zx9Var2 = zx9.b;
                            }
                            gy9Var.getClass();
                            gy9.v();
                            int i3 = gy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (gy9Var.s != zx9Var2) {
                                    gy9Var.m.b("camera facing requested: " + gy9Var.s + " -> " + zx9Var2 + ", state=" + qs9.A(gy9Var.b0));
                                    gy9Var.s = zx9Var2;
                                    int i4 = gy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        gy9Var.e();
                                        nw9 nw9Var = gy9Var.l;
                                        nw9Var.E = zx9Var2;
                                        Handler handler = nw9Var.n;
                                        if (nw9Var.U && handler != null) {
                                            handler.post(new ek9(nw9Var, zx9Var2, (byte) 26));
                                        } else {
                                            z2 = false;
                                        }
                                        gy9Var.z = z2;
                                    }
                                    gy9Var.n();
                                    gy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gy9 gy9Var2 = rVar.Q;
                        if (gy9Var2 != null && (fy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !fy9Var2.g;
                            nw9 nw9Var2 = gy9Var2.l;
                            gy9.v();
                            if (gy9Var2.b0 == 3 && !gy9Var2.z && (i2 = gy9Var2.c0) != 1) {
                                gy9Var2.x = z3;
                                if (i2 == 3) {
                                    gy9Var2.w(z3);
                                    nw9Var2.T(false);
                                } else {
                                    gy9Var2.w(false);
                                    nw9Var2.T(z3);
                                }
                                gy9Var2.o();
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
        linearLayout.addView((View) imageView2, j3f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                fy9 fy9Var;
                yx9 yx9Var;
                fy9 fy9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        gy9 gy9Var = rVar.Q;
                        if (gy9Var != null && (fy9Var = rVar.S) != null && (yx9Var = rVar.T) != null && fy9Var.a == 3 && !fy9Var.f && !rVar.q0) {
                            zx9 zx9Var = yx9Var.a;
                            zx9 zx9Var2 = zx9.a;
                            if (zx9Var == zx9Var2) {
                                zx9Var2 = zx9.b;
                            }
                            gy9Var.getClass();
                            gy9.v();
                            int i3 = gy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (gy9Var.s != zx9Var2) {
                                    gy9Var.m.b("camera facing requested: " + gy9Var.s + " -> " + zx9Var2 + ", state=" + qs9.A(gy9Var.b0));
                                    gy9Var.s = zx9Var2;
                                    int i4 = gy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        gy9Var.e();
                                        nw9 nw9Var = gy9Var.l;
                                        nw9Var.E = zx9Var2;
                                        Handler handler = nw9Var.n;
                                        if (nw9Var.U && handler != null) {
                                            handler.post(new ek9(nw9Var, zx9Var2, (byte) 26));
                                        } else {
                                            z2 = false;
                                        }
                                        gy9Var.z = z2;
                                    }
                                    gy9Var.n();
                                    gy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gy9 gy9Var2 = rVar.Q;
                        if (gy9Var2 != null && (fy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !fy9Var2.g;
                            nw9 nw9Var2 = gy9Var2.l;
                            gy9.v();
                            if (gy9Var2.b0 == 3 && !gy9Var2.z && (i2 = gy9Var2.c0) != 1) {
                                gy9Var2.x = z3;
                                if (i2 == 3) {
                                    gy9Var2.w(z3);
                                    nw9Var2.T(false);
                                } else {
                                    gy9Var2.w(false);
                                    nw9Var2.T(z3);
                                }
                                gy9Var2.o();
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
        eb9 eb9Var = new eb9(2131624185, M, M);
        this.f0 = eb9Var;
        eb9Var.setCallback(imageView);
        eb9Var.I(eb9Var.e[0] - 1);
        imageView.setImageDrawable(eb9Var);
        A();
        if (!z) {
            po4Var.a(imageView);
            po4Var.a(imageView2);
        } else if (aybVar != null && !aybVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232830);
        imageView3.setAlpha(0.0f);
        addView(imageView3, j3f.e(48, 48, 17));
        ex5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        fy9 fy9Var;
        gy9 gy9Var = this.Q;
        if (gy9Var != null && (fy9Var = this.S) != null) {
            if (fy9Var.a == 3) {
                return gy9Var.j();
            }
            return fy9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            bx5 bx5Var = this.L0;
            if (z) {
                tj2.d().a(30, bx5Var);
            } else {
                tj2.d().g(bx5Var);
            }
            if (this.d != z) {
                this.d = z;
                kx5 kx5Var = this.c;
                if (kx5Var != null && (ws1Var = ((gw1) ((yi9) kx5Var).a).a0) != null) {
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
        fy9 fy9Var = this.S;
        int i = this.P;
        no4 no4Var = this.I;
        if (fy9Var != null && fy9Var.g) {
            if (this.h0 == null) {
                eb9 eb9Var = new eb9(2131624183, i, i);
                this.h0 = eb9Var;
                eb9Var.setCallback(no4Var);
            }
            no4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            eb9 eb9Var2 = new eb9(2131624184, i, i);
            this.g0 = eb9Var2;
            eb9Var2.setCallback(no4Var);
        }
        no4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ws1 ws1Var;
        fy9 fy9Var = this.S;
        if (fy9Var != null) {
            long j = fy9Var.d;
            if (fy9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + fy9Var.b) - fy9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                kx5 kx5Var = this.c;
                if (kx5Var != null && (ws1Var = ((gw1) ((yi9) kx5Var).a).a0) != null && ws1Var.Y1) {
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
        fy9 fy9Var;
        zoc zocVar;
        if (this.Q != null && (fy9Var = this.S) != null && (zocVar = this.V) != null) {
            long j = fy9Var.b;
            long max = Math.max(0L, zocVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            gy9 gy9Var = this.Q;
            gy9Var.getClass();
            gy9.v();
            if (gy9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(gy9Var.J, max));
                long max3 = Math.max(max2, Math.min(gy9Var.J, j));
                if (max3 - max2 >= Math.min(800L, gy9Var.J)) {
                    gy9Var.L = max2;
                    gy9Var.M = max3;
                    r94 r94Var = gy9Var.X;
                    if (r94Var != null) {
                        r94Var.k1(max2);
                    }
                    gy9Var.d.getClass();
                    gy9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ex5 ex5Var = this.E;
        if (ex5Var.getWidth() > 0 && ex5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ex5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ex5Var.getWidth();
                float height = bitmap.getHeight() / ex5Var.getHeight();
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
        gy9 gy9Var;
        int i;
        if (!p() && (gy9Var = this.Q) != null && gy9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            nub nubVar = this.U;
            if (nubVar != null) {
                nubVar.d(true);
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
    public jx5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        ex5 ex5Var = this.E;
        int[] iArr = this.L;
        ex5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], ex5Var.getWidth() + i, ex5Var.getHeight() + iArr[1]);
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
        fy9 fy9Var;
        if (this.Q != null && (fy9Var = this.S) != null && fy9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                gy9 gy9Var = this.Q;
                long j = f * ((float) this.S.b);
                gy9Var.getClass();
                gy9.v();
                if (gy9Var.b0 == 5 && gy9Var.X != null) {
                    long j2 = gy9Var.L;
                    gy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, gy9Var.M - 1), j)));
                    gy9Var.d.getClass();
                }
            }
        }
    }

    public final zoc i(File file, long j, mub mubVar) {
        long j2;
        byte b;
        short s;
        by9 by9Var;
        zoc zocVar = new zoc();
        zocVar.a = -1L;
        zocVar.b = -1L;
        zocVar.r = j;
        if (mubVar == null) {
            j2 = file.length();
        } else {
            j2 = mubVar.a;
        }
        zocVar.q = Math.max(1L, j2);
        zocVar.s = true;
        gy9 gy9Var = this.Q;
        if (gy9Var != null && (by9Var = gy9Var.v) != null) {
            b = by9Var.a;
        } else {
            b = 30;
        }
        zocVar.n = b;
        ey9 ey9Var = this.R;
        if (ey9Var == null) {
            s = 480;
        } else {
            s = ey9Var.a;
        }
        zocVar.h = s;
        zocVar.k = s;
        zocVar.i = s;
        zocVar.l = s;
        zocVar.o = file.getAbsolutePath();
        if (mubVar != null) {
            zocVar.w = mubVar.b;
            zocVar.x = mubVar.c;
            zocVar.y = mubVar.d;
            zocVar.z = mubVar.e;
        }
        return zocVar;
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
            gy9 gy9Var = this.Q;
            if (gy9Var != null) {
                gy9Var.s();
                this.Q = null;
            }
        }
        nub nubVar = this.U;
        if (nubVar != null && !this.b0) {
            nubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        fy9 fy9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (fy9Var = this.S) != null) {
            int i2 = fy9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            gy9 gy9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            gy9Var.getClass();
            gy9.v();
            int i3 = gy9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                gy9Var.m.b("finish requested: state=" + qs9.A(gy9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + gy9Var.j() + ", trim=" + gy9Var.L + ".." + gy9Var.M);
                gy9Var.C = z3;
                if (gy9Var.b0 == 3) {
                    gy9Var.J = gy9Var.j();
                    gy9Var.B = true;
                    gy9Var.e();
                    gy9Var.i.removeCallbacks(gy9Var.Y);
                    gy9Var.x(7);
                    boolean Y = gy9Var.l.Y();
                    gy9Var.F = Y;
                    if (!Y) {
                        gy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    gy9Var.t();
                    gy9Var.x(7);
                    if (!gy9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (gy9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    gy9Var.j.execute(new sx9(gy9Var, gy9Var.V, z, gy9Var.W, z3, i, gy9Var.U));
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
            this.d0.addUpdateListener(new ax5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        fx5 fx5Var = this.w;
        fx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        fx5Var.setTranslationY(0.0f + this.y0);
        fx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        dx5 dx5Var = this.F;
        dx5Var.animate().cancel();
        if (z) {
            dx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            dx5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        dx5 dx5Var = this.F;
        dx5Var.invalidate();
        dx5Var.animate().cancel();
        dx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            fx5 fx5Var = this.w;
            fx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            fx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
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
        gy9 gy9Var;
        fy9 fy9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (gy9Var = this.Q) != null && (fy9Var = this.S) != null) {
            if (fy9Var.a == 3) {
                r();
            } else if (fy9Var.e) {
                gy9Var.p();
            }
        }
    }

    public final boolean p() {
        gy9 gy9Var;
        if (this.W != null && this.a0 && (gy9Var = this.Q) != null) {
            gy9.v();
            int i = gy9Var.b0;
            new fy9(i, gy9Var.J, gy9Var.K, gy9Var.r, gy9Var.A, gy9Var.z, gy9Var.x);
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
        fy9 fy9Var;
        if (this.Q != null && (fy9Var = this.S) != null && fy9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        sv7.f(this.h).k(sv7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        fx5 fx5Var = this.w;
        fx5Var.setAlpha(0.0f);
        fx5Var.setScaleX(0.1f);
        fx5Var.setScaleY(0.1f);
        fx5Var.setTranslationX(0.0f);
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
        ex5 ex5Var = this.E;
        if (ex5Var.isAvailable() && (bitmap = ex5Var.getBitmap(180, 180)) != null) {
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
                    sv7.f(this.h).k(sv7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new gx5(i2, i3, j, j2, z);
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
        dx5 dx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                dx5Var.setImageBitmap(bitmap);
            } else {
                dx5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            dx5Var.animate().cancel();
            dx5Var.setAlpha(1.0f);
            dx5Var.invalidate();
        }
        this.U = new nub(this.h, this.r);
        this.R = (ey9) usd.b.a();
        xx9 xx9Var = new xx9(getContext(), this.E);
        xx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        xx9Var.d = (zx9) usd.g.a();
        xx9Var.e = this.R;
        xx9Var.h = usd.e.a();
        xx9Var.f = (ay9) usd.c.a();
        xx9Var.g = (by9) usd.d.a();
        xx9Var.i = usd.f.a();
        xx9Var.j = this.r;
        xl4 xl4Var = this.M0;
        xx9Var.k = xl4Var;
        nub nubVar = this.U;
        xx9Var.l = nubVar;
        xx9Var.m = new a65(this, (byte) 13);
        if (xx9Var.d != null) {
            if (xx9Var.e != null) {
                if (xx9Var.h > 0) {
                    if (xx9Var.f != null) {
                        if (xx9Var.g != null) {
                            if (xl4Var != null) {
                                if (nubVar != null) {
                                    this.Q = new gy9(xx9Var);
                                    MediaController.y().W(true);
                                    gy9 gy9Var = this.Q;
                                    gy9Var.getClass();
                                    gy9.v();
                                    if (gy9Var.b0 == 1) {
                                        try {
                                            gy9Var.m.b("start requested");
                                            gy9Var.c(true);
                                            gy9Var.x(2);
                                            gy9Var.l.X(gy9Var.V, 0L, gy9Var.s);
                                        } catch (Exception e) {
                                            gy9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                trb.b("Output listener is required");
                                return;
                            }
                            trb.b("Session listener is required");
                            return;
                        }
                        trb.b("Frame rate is required");
                        return;
                    }
                    trb.b("Camera resolution is required");
                    return;
                }
                trb.b("Video bitrate is required");
                return;
            }
            trb.b("Output resolution is required");
            return;
        }
        trb.b("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        hx5 hx5Var = this.a;
        if (hx5Var != null) {
            ((om1) hx5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        fx5 fx5Var = this.w;
        if (z && !this.n0) {
            fx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            fx5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new ax5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fx5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fx5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fx5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(fx5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new qx4(this, (byte) 12));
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
        sv7.e().k(sv7.m1, 512);
    }

    public final void y() {
        fy9 fy9Var;
        gy9 gy9Var = this.Q;
        if (gy9Var != null && (fy9Var = this.S) != null) {
            int i = fy9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                gy9.v();
                if (gy9Var.b0 == 5 && gy9Var.M - gy9Var.L < gy9Var.r) {
                    gy9Var.R++;
                    gy9Var.E = false;
                    gy9Var.m.b("resume requested: trim=" + gy9Var.L + ".." + gy9Var.M + ", sourceDurationMs=" + gy9Var.J);
                    gy9Var.t();
                    gy9Var.x(6);
                    gy9Var.j.execute(new jh7(gy9Var, gy9Var.l(), gy9Var.V, gy9Var.U, gy9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        yx9 yx9Var;
        fy9 fy9Var = this.S;
        boolean z2 = false;
        if (fy9Var != null && fy9Var.a == 3 && !fy9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (yx9Var = this.T) != null && yx9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
