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
public final class r extends wu5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ou5 E;
    public boolean E0;
    public final nu5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final gn4 H;
    public int H0;
    public final gn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final in4 K;
    public boolean K0;
    public final int[] L;
    public final lu5 L0;
    public final Matrix M;
    public final bo4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public su9 Q;
    public qu9 R;
    public ru9 S;
    public ku9 T;
    public eqb U;
    public okc V;
    public qu5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final su5 f;
    public final k79 f0;
    public k79 g0;
    public final int h;
    public k79 h0;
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
    public final pu5 w;
    public Bitmap w0;
    public final vt9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, su5 su5Var, rtb rtbVar, boolean z) {
        super(context);
        float f;
        this.h = xgc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new lu5(this, (byte) 0);
        this.M0 = new bo4(this, (byte) 9);
        this.f = su5Var;
        this.n = su5Var.getClassGuid();
        this.r = su5Var.y();
        this.s = su5Var.getFragmentView();
        setWillNotDraw(false);
        in4 in4Var = new in4(context, null, this, null);
        this.K = in4Var;
        in4Var.o = 0.5f;
        in4Var.n = in4.f(0.5f);
        in4Var.g();
        addView(in4Var.b, sye.e(-1, -1, 119));
        pu5 pu5Var = new pu5(this, context);
        this.w = pu5Var;
        vt9 vt9Var = new vt9(context);
        this.x = vt9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ou5 ou5Var = new ou5((byte) 0, context, this);
        ou5Var.setOpaque(true);
        ou5Var.setClickable(true);
        ou5Var.setCameraDistance(ol.M(8000.0f));
        ou5Var.setOutlineProvider(new fj((byte) 6));
        ou5Var.setClipToOutline(true);
        this.E = ou5Var;
        frameLayout.addView(ou5Var, sye.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        nu5 nu5Var = new nu5(this, context, paint);
        this.F = nu5Var;
        nu5Var.setOutlineProvider(new fj((byte) 5));
        nu5Var.setClipToOutline(true);
        frameLayout.addView(nu5Var, sye.e(-1, -1, 119));
        vt9Var.addView(frameLayout, sye.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        pu5Var.addView(vt9Var, sye.e(-1, -1, 119));
        int i = ol.v;
        addView(pu5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(in4Var.c, sye.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        addView(linearLayout, sye.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(of6.M0(2131754747, null));
        linearLayout.addView((View) imageView, sye.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ru9 ru9Var;
                ku9 ku9Var;
                ru9 ru9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        su9 su9Var = rVar.Q;
                        if (su9Var != null && (ru9Var = rVar.S) != null && (ku9Var = rVar.T) != null && ru9Var.a == 3 && !ru9Var.f && !rVar.q0) {
                            lu9 lu9Var = ku9Var.a;
                            lu9 lu9Var2 = lu9.a;
                            if (lu9Var == lu9Var2) {
                                lu9Var2 = lu9.b;
                            }
                            su9Var.getClass();
                            su9.v();
                            int i3 = su9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (su9Var.s != lu9Var2) {
                                    su9Var.m.b("camera facing requested: " + su9Var.s + " -> " + lu9Var2 + ", state=" + cn9.A(su9Var.b0));
                                    su9Var.s = lu9Var2;
                                    int i4 = su9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        su9Var.e();
                                        zs9 zs9Var = su9Var.l;
                                        zs9Var.E = lu9Var2;
                                        Handler handler = zs9Var.n;
                                        if (zs9Var.U && handler != null) {
                                            handler.post(new zo9(zs9Var, lu9Var2, (byte) 6));
                                        } else {
                                            z2 = false;
                                        }
                                        su9Var.z = z2;
                                    }
                                    su9Var.n();
                                    su9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        su9 su9Var2 = rVar.Q;
                        if (su9Var2 != null && (ru9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ru9Var2.g;
                            zs9 zs9Var2 = su9Var2.l;
                            su9.v();
                            if (su9Var2.b0 == 3 && !su9Var2.z && (i2 = su9Var2.c0) != 1) {
                                su9Var2.x = z3;
                                if (i2 == 3) {
                                    su9Var2.w(z3);
                                    zs9Var2.S(false);
                                } else {
                                    su9Var2.w(false);
                                    zs9Var2.S(z3);
                                }
                                su9Var2.o();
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
        linearLayout.addView((View) imageView2, sye.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ru9 ru9Var;
                ku9 ku9Var;
                ru9 ru9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        su9 su9Var = rVar.Q;
                        if (su9Var != null && (ru9Var = rVar.S) != null && (ku9Var = rVar.T) != null && ru9Var.a == 3 && !ru9Var.f && !rVar.q0) {
                            lu9 lu9Var = ku9Var.a;
                            lu9 lu9Var2 = lu9.a;
                            if (lu9Var == lu9Var2) {
                                lu9Var2 = lu9.b;
                            }
                            su9Var.getClass();
                            su9.v();
                            int i3 = su9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (su9Var.s != lu9Var2) {
                                    su9Var.m.b("camera facing requested: " + su9Var.s + " -> " + lu9Var2 + ", state=" + cn9.A(su9Var.b0));
                                    su9Var.s = lu9Var2;
                                    int i4 = su9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        su9Var.e();
                                        zs9 zs9Var = su9Var.l;
                                        zs9Var.E = lu9Var2;
                                        Handler handler = zs9Var.n;
                                        if (zs9Var.U && handler != null) {
                                            handler.post(new zo9(zs9Var, lu9Var2, (byte) 6));
                                        } else {
                                            z2 = false;
                                        }
                                        su9Var.z = z2;
                                    }
                                    su9Var.n();
                                    su9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        su9 su9Var2 = rVar.Q;
                        if (su9Var2 != null && (ru9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ru9Var2.g;
                            zs9 zs9Var2 = su9Var2.l;
                            su9.v();
                            if (su9Var2.b0 == 3 && !su9Var2.z && (i2 = su9Var2.c0) != 1) {
                                su9Var2.x = z3;
                                if (i2 == 3) {
                                    su9Var2.w(z3);
                                    zs9Var2.S(false);
                                } else {
                                    su9Var2.w(false);
                                    zs9Var2.S(z3);
                                }
                                su9Var2.o();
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
        int M = ol.M(f);
        this.P = M;
        k79 k79Var = new k79(2131624184, M, M);
        this.f0 = k79Var;
        k79Var.setCallback(imageView);
        k79Var.I(k79Var.e[0] - 1);
        imageView.setImageDrawable(k79Var);
        A();
        if (!z) {
            in4Var.a(imageView);
            in4Var.a(imageView2);
        } else if (rtbVar != null && !rtbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232823);
        imageView3.setAlpha(0.0f);
        addView(imageView3, sye.e(48, 48, 17));
        ou5Var.setOnTouchListener(new a7(this, (byte) 6));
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
        ru9 ru9Var;
        su9 su9Var = this.Q;
        if (su9Var != null && (ru9Var = this.S) != null) {
            if (ru9Var.a == 3) {
                return su9Var.j();
            }
            return ru9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            lu5 lu5Var = this.L0;
            if (z) {
                yi2.d().a(30, lu5Var);
            } else {
                yi2.d().g(lu5Var);
            }
            if (this.d != z) {
                this.d = z;
                uu5 uu5Var = this.c;
                if (uu5Var != null && (ns1Var = ((bw1) ((hf9) uu5Var).b).a0) != null) {
                    ns1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = ol.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        in4 in4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            in4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            in4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        ru9 ru9Var = this.S;
        int i = this.P;
        gn4 gn4Var = this.I;
        if (ru9Var != null && ru9Var.g) {
            if (this.h0 == null) {
                k79 k79Var = new k79(2131624182, i, i);
                this.h0 = k79Var;
                k79Var.setCallback(gn4Var);
            }
            gn4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            k79 k79Var2 = new k79(2131624183, i, i);
            this.g0 = k79Var2;
            k79Var2.setCallback(gn4Var);
        }
        gn4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ns1 ns1Var;
        ru9 ru9Var = this.S;
        if (ru9Var != null) {
            long j = ru9Var.d;
            if (ru9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + ru9Var.b) - ru9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                uu5 uu5Var = this.c;
                if (uu5Var != null && (ns1Var = ((bw1) ((hf9) uu5Var).b).a0) != null && ns1Var.Y1) {
                    ns1Var.X1 = min;
                    f02 f02Var = ns1Var.Z0;
                    if (f02Var != null && f02Var.r) {
                        f02Var.h = min;
                        f02Var.invalidate();
                    }
                    b02 b02Var = ns1Var.a2;
                    if (b02Var != null && b02Var.f) {
                        if (!b02Var.e) {
                            long j2 = b02Var.h;
                            if (j2 >= 0) {
                                if (!b02Var.c) {
                                    b02Var.a = b02.a(Math.max(0L, min - j2));
                                }
                                b02Var.invalidate();
                            }
                        }
                        b02Var.h = min;
                        b02Var.a = 1.0f;
                        b02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ns1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        ru9 ru9Var;
        okc okcVar;
        if (this.Q != null && (ru9Var = this.S) != null && (okcVar = this.V) != null) {
            long j = ru9Var.b;
            long max = Math.max(0L, okcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            su9 su9Var = this.Q;
            su9Var.getClass();
            su9.v();
            if (su9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(su9Var.J, max));
                long max3 = Math.max(max2, Math.min(su9Var.J, j));
                if (max3 - max2 >= Math.min(800L, su9Var.J)) {
                    su9Var.L = max2;
                    su9Var.M = max3;
                    t84 t84Var = su9Var.X;
                    if (t84Var != null) {
                        t84Var.k1(max2);
                    }
                    su9Var.d.getClass();
                    su9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ou5 ou5Var = this.E;
        if (ou5Var.getWidth() > 0 && ou5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ou5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ou5Var.getWidth();
                float height = bitmap.getHeight() / ou5Var.getHeight();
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
        su9 su9Var;
        int i;
        if (!p() && (su9Var = this.Q) != null && su9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            eqb eqbVar = this.U;
            if (eqbVar != null) {
                eqbVar.d(true);
            }
            this.U = null;
            MediaController.y().a0(false);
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
    public tu5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        ou5 ou5Var = this.E;
        int[] iArr = this.L;
        ou5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], ou5Var.getWidth() + i, ou5Var.getHeight() + iArr[1]);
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
        ru9 ru9Var;
        if (this.Q != null && (ru9Var = this.S) != null && ru9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                su9 su9Var = this.Q;
                long j = f * ((float) this.S.b);
                su9Var.getClass();
                su9.v();
                if (su9Var.b0 == 5 && su9Var.X != null) {
                    long j2 = su9Var.L;
                    su9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, su9Var.M - 1), j)));
                    su9Var.d.getClass();
                }
            }
        }
    }

    public final okc i(File file, long j, dqb dqbVar) {
        long j2;
        byte b;
        short s;
        nu9 nu9Var;
        okc okcVar = new okc();
        okcVar.a = -1L;
        okcVar.b = -1L;
        okcVar.r = j;
        if (dqbVar == null) {
            j2 = file.length();
        } else {
            j2 = dqbVar.a;
        }
        okcVar.q = Math.max(1L, j2);
        okcVar.s = true;
        su9 su9Var = this.Q;
        if (su9Var != null && (nu9Var = su9Var.v) != null) {
            b = nu9Var.a;
        } else {
            b = 30;
        }
        okcVar.n = b;
        qu9 qu9Var = this.R;
        if (qu9Var == null) {
            s = 480;
        } else {
            s = qu9Var.a;
        }
        okcVar.h = s;
        okcVar.k = s;
        okcVar.i = s;
        okcVar.l = s;
        okcVar.o = file.getAbsolutePath();
        if (dqbVar != null) {
            okcVar.w = dqbVar.b;
            okcVar.x = dqbVar.c;
            okcVar.y = dqbVar.d;
            okcVar.z = dqbVar.e;
        }
        return okcVar;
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
            su9 su9Var = this.Q;
            if (su9Var != null) {
                su9Var.s();
                this.Q = null;
            }
        }
        eqb eqbVar = this.U;
        if (eqbVar != null && !this.b0) {
            eqbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().a0(false);
        x();
    }

    public final void k() {
        ru9 ru9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (ru9Var = this.S) != null) {
            int i2 = ru9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            su9 su9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            su9Var.getClass();
            su9.v();
            int i3 = su9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                su9Var.m.b("finish requested: state=" + cn9.A(su9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + su9Var.j() + ", trim=" + su9Var.L + ".." + su9Var.M);
                su9Var.C = z3;
                if (su9Var.b0 == 3) {
                    su9Var.J = su9Var.j();
                    su9Var.B = true;
                    su9Var.e();
                    su9Var.i.removeCallbacks(su9Var.Y);
                    su9Var.x(7);
                    boolean W = su9Var.l.W();
                    su9Var.F = W;
                    if (!W) {
                        su9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    su9Var.t();
                    su9Var.x(7);
                    if (!su9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (su9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    su9Var.j.execute(new eu9(su9Var, su9Var.V, z, su9Var.W, z3, i, su9Var.U));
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
            this.d0.addUpdateListener(new ku5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        pu5 pu5Var = this.w;
        pu5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        pu5Var.setTranslationY(0.0f + this.y0);
        pu5Var.setImageReceiver(null);
        MediaController.y().d0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        nu5 nu5Var = this.F;
        nu5Var.animate().cancel();
        if (z) {
            nu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            nu5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        nu5 nu5Var = this.F;
        nu5Var.invalidate();
        nu5Var.animate().cancel();
        nu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = ol.v;
        } else {
            i3 = ol.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            pu5 pu5Var = this.w;
            pu5Var.getLayoutParams().width = ol.M(28.0f) + i3;
            pu5Var.getLayoutParams().height = ol.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - ol.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        in4 in4Var = this.K;
        in4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        in4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        su9 su9Var;
        ru9 ru9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (su9Var = this.Q) != null && (ru9Var = this.S) != null) {
            if (ru9Var.a == 3) {
                r();
            } else if (ru9Var.e) {
                su9Var.p();
            }
        }
    }

    public final boolean p() {
        su9 su9Var;
        if (this.W != null && this.a0 && (su9Var = this.Q) != null) {
            su9.v();
            int i = su9Var.b0;
            new ru9(i, su9Var.J, su9Var.K, su9Var.r, su9Var.A, su9Var.z, su9Var.x);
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
            ue4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        ru9 ru9Var;
        if (this.Q != null && (ru9Var = this.S) != null && ru9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        ds7.f(this.h).k(ds7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        pu5 pu5Var = this.w;
        pu5Var.setAlpha(0.0f);
        pu5Var.setScaleX(0.1f);
        pu5Var.setScaleY(0.1f);
        pu5Var.setTranslationX(0.0f);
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
            ue4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        ou5 ou5Var = this.E;
        if (ou5Var.isAvailable() && (bitmap = ou5Var.getBitmap(180, 180)) != null) {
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
                    ds7.f(this.h).k(ds7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new qu5(i2, i3, j, j2, z);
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
        nu5 nu5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                nu5Var.setImageBitmap(bitmap);
            } else {
                nu5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            nu5Var.animate().cancel();
            nu5Var.setAlpha(1.0f);
            nu5Var.invalidate();
        }
        this.U = new eqb(this.h, this.r);
        this.R = (qu9) kod.d.a();
        ju9 ju9Var = new ju9(getContext(), this.E);
        ju9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        ju9Var.d = (lu9) kod.i.a();
        ju9Var.e = this.R;
        ju9Var.h = kod.g.a();
        ju9Var.f = (mu9) kod.e.a();
        ju9Var.g = (nu9) kod.f.a();
        fn0 fn0Var = kod.h;
        fn0Var.a();
        ju9Var.i = fn0Var.d;
        ju9Var.j = this.r;
        bo4 bo4Var = this.M0;
        ju9Var.k = bo4Var;
        eqb eqbVar = this.U;
        ju9Var.l = eqbVar;
        ju9Var.m = new n35(this, (byte) 13);
        if (ju9Var.d != null) {
            if (ju9Var.e != null) {
                if (ju9Var.h > 0) {
                    if (ju9Var.f != null) {
                        if (ju9Var.g != null) {
                            if (bo4Var != null) {
                                if (eqbVar != null) {
                                    this.Q = new su9(ju9Var);
                                    MediaController.y().a0(true);
                                    su9 su9Var = this.Q;
                                    su9Var.getClass();
                                    su9.v();
                                    if (su9Var.b0 == 1) {
                                        try {
                                            su9Var.m.b("start requested");
                                            su9Var.c(true);
                                            su9Var.x(2);
                                            su9Var.l.V(su9Var.V, 0L, su9Var.s);
                                        } catch (Exception e) {
                                            su9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                jnb.g("Output listener is required");
                                return;
                            }
                            jnb.g("Session listener is required");
                            return;
                        }
                        jnb.g("Frame rate is required");
                        return;
                    }
                    jnb.g("Camera resolution is required");
                    return;
                }
                jnb.g("Video bitrate is required");
                return;
            }
            jnb.g("Output resolution is required");
            return;
        }
        jnb.g("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        ru5 ru5Var = this.a;
        if (ru5Var != null) {
            ((fm1) ru5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().q0(z);
        pu5 pu5Var = this.w;
        if (z && !this.n0) {
            pu5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            pu5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = ol.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new ku5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pu5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(pu5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(pu5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(pu5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new zd5(this, (byte) 5));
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
        ds7.e().k(ds7.k1, 512);
    }

    public final void y() {
        ru9 ru9Var;
        su9 su9Var = this.Q;
        if (su9Var != null && (ru9Var = this.S) != null) {
            int i = ru9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                su9.v();
                if (su9Var.b0 == 5 && su9Var.M - su9Var.L < su9Var.r) {
                    su9Var.R++;
                    su9Var.E = false;
                    su9Var.m.b("resume requested: trim=" + su9Var.L + ".." + su9Var.M + ", sourceDurationMs=" + su9Var.J);
                    su9Var.t();
                    su9Var.x(6);
                    su9Var.j.execute(new ye7(su9Var, su9Var.l(), su9Var.V, su9Var.U, su9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ku9 ku9Var;
        ru9 ru9Var = this.S;
        boolean z2 = false;
        if (ru9Var != null && ru9Var.a == 3 && !ru9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ku9Var = this.T) != null && ku9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
